package com.inf.carpetaddition;

import com.inf.carpetaddition.sit.SitEntity;
import com.mojang.authlib.GameProfile;
import io.netty.channel.embedded.EmbeddedChannel;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.server.level.ChunkTrackingView;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.permissions.PermissionSet;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.phys.Vec3;

import java.util.List;
import java.util.UUID;

public class InfGameTest {
    // GameTestHelper's mock player always reports Creative, even after a mode change.
    private static ServerPlayer join(GameTestHelper test, String name) {
        var level = test.getLevel();
        var server = level.getServer();
        var cookie = CommonListenerCookie.createInitial(new GameProfile(UUID.randomUUID(), name), false);
        var player = new ServerPlayer(server, level, cookie.gameProfile(), cookie.clientInformation());
        player.setPos(test.absoluteVec(new Vec3(1.5, 1, 1.5)));
        var connection = new Connection(PacketFlow.SERVERBOUND);
        new EmbeddedChannel(connection);
        server.getPlayerList().placeNewPlayer(connection, player, cookie);
        player.setGameMode(GameType.SURVIVAL);
        return player;
    }

    private static void run(CommandSourceStack source, String command) {
        source.getServer().getCommands().performPrefixedCommand(source, command);
    }

    private static CommandSourceStack operator(ServerPlayer player) {
        return player.createCommandSourceStack().withPermission(LevelBasedPermissionSet.OWNER);
    }

    private static CommandSourceStack regular(ServerPlayer player) {
        return player.createCommandSourceStack().withPermission(PermissionSet.NO_PERMISSIONS);
    }

    @GameTest
    public void scale(GameTestHelper test) {
        var player = join(test, "InfScale");
        var scale = player.getAttribute(Attributes.SCALE);
        run(regular(player), "big");
        test.assertValueEqual(scale.getBaseValue(), 1.0, "Default scale permissions");
        String[] commands = {"big", "big pro", "big pro max", "small", "small pro", "small pro max", "normal"};
        double[] values = {1.5, 2.0, 3.0, 0.3, 0.2, 0.1, 1.0};
        for (int i = 0; i < commands.length; i++) {
            run(operator(player), commands[i]);
            test.assertValueEqual(scale.getBaseValue(), values[i], commands[i]);
        }
        run(operator(player), "carpet commandScale true");
        run(regular(player), "small");
        test.assertValueEqual(scale.getBaseValue(), 0.3, "Enabled for all");
        run(operator(player), "carpet commandScale false");
        run(operator(player), "normal");
        test.assertValueEqual(scale.getBaseValue(), 0.3, "Disabled even for operators");
        run(operator(player), "carpet commandScale ops");
        run(operator(player), "normal");
        test.assertValueEqual(scale.getBaseValue(), 1.0, "Restored ops");
        test.succeed();
    }

    @GameTest
    public void hat(GameTestHelper test) {
        var player = join(test, "InfHat");
        var inventory = player.getInventory();
        var source = operator(player);
        player.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.IRON_HELMET));
        inventory.setSelectedItem(new ItemStack(Items.STONE, 3));
        run(regular(player), "hat");
        test.assertTrue(player.getItemBySlot(EquipmentSlot.HEAD).is(Items.IRON_HELMET), "Only ops by default");
        run(source, "carpet commandHat true");
        run(regular(player), "hat");
        run(source, "carpet commandHat ops");
        var hat = player.getItemBySlot(EquipmentSlot.HEAD);
        test.assertTrue(hat.is(Items.STONE) && hat.getCount() == 1, "One item on head");
        test.assertValueEqual(player.getMainHandItem().getCount(), 2, "Remaining stack");
        test.assertTrue(inventory.contains(s -> s.is(Items.IRON_HELMET)), "Returned helmet");

        inventory.setSelectedItem(new ItemStack(Items.TOTEM_OF_UNDYING));
        run(source, "hat");
        test.assertTrue(player.getItemBySlot(EquipmentSlot.HEAD).is(Items.STONE), "Rejected totem");
        var box = new ItemStack(Items.SHULKER_BOX);
        box.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(List.of(new ItemStack(Items.APPLE))));
        inventory.setSelectedItem(box);
        run(source, "hat");
        test.assertTrue(player.getItemBySlot(EquipmentSlot.HEAD).is(Items.STONE), "Rejected filled box");
        inventory.setSelectedItem(new ItemStack(Items.SHULKER_BOX));
        run(source, "hat");
        test.assertTrue(player.getItemBySlot(EquipmentSlot.HEAD).is(Items.SHULKER_BOX), "Accepted empty box");

        var cursed = new ItemStack(Items.DIAMOND_HELMET);
        cursed.enchant(player.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                .getOrThrow(Enchantments.BINDING_CURSE), 1);
        player.setItemSlot(EquipmentSlot.HEAD, cursed);
        inventory.setSelectedItem(new ItemStack(Items.APPLE, 3));
        run(source, "hat");
        test.assertTrue(player.getItemBySlot(EquipmentSlot.HEAD).is(Items.DIAMOND_HELMET), "Binding curse");
        player.setItemSlot(EquipmentSlot.HEAD, ItemStack.EMPTY);
        player.setGameMode(GameType.SPECTATOR);
        run(source, "hat");
        test.assertTrue(player.getItemBySlot(EquipmentSlot.HEAD).isEmpty(), "Spectators cannot use hat");
        player.setGameMode(GameType.CREATIVE);
        run(source, "hat");
        test.assertTrue(player.getItemBySlot(EquipmentSlot.HEAD).is(Items.APPLE), "Creative hat");
        test.assertValueEqual(player.getMainHandItem().getCount(), 3, "Creative stack unchanged");
        test.succeed();
    }

    @GameTest
    public void hatFullInventory(GameTestHelper test) {
        var player = join(test, "InfFull");
        player.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.GOLDEN_HELMET));
        player.getInventory().getNonEquipmentItems().replaceAll(stack -> new ItemStack(Items.STONE, 64));
        run(operator(player), "hat");
        var dropped = player.level().getEntitiesOfClass(ItemEntity.class, player.getBoundingBox().inflate(2),
                item -> item.getItem().is(Items.GOLDEN_HELMET));
        test.assertValueEqual(dropped.size(), 1, "Dropped the previous helmet once");
        test.assertValueEqual(player.getMainHandItem().getCount(), 63, "One item consumed");
        test.succeed();
    }

    @GameTest
    public void sit(GameTestHelper test) {
        var player = join(test, "InfSit");
        player.setOnGround(false);
        run(operator(player), "sit");
        test.assertFalse(player.isPassenger(), "Cannot sit in mid-air");
        player.setOnGround(true);
        run(regular(player), "sit");
        test.assertFalse(player.isPassenger(), "Only ops by default");
        run(operator(player), "carpet commandSit true");
        run(regular(player), "sit");
        run(operator(player), "carpet commandSit ops");
        test.assertTrue(player.getVehicle() instanceof ArmorStand, "Mounted stand");
        var seat = (ArmorStand) player.getVehicle();
        test.assertTrue(seat.isMarker() && seat.isInvisible(), "Invisible marker");
        var output = TagValueOutput.createWithContext(ProblemReporter.DISCARDING, player.registryAccess());
        seat.saveWithoutId(output);
        var restored = new ArmorStand(player.level(), 0, 0, 0);
        restored.load(TagValueInput.create(ProblemReporter.DISCARDING, player.registryAccess(), output.buildResult()));
        test.assertTrue(((SitEntity) restored).carpetInf$isSitEntity(), "Seat persists through save/load");
        player.stopRiding();
        test.assertTrue(seat.isRemoved(), "Dismount cleans up seat");
        test.succeed();
    }

    @GameTest
    public void visibleSpectators(GameTestHelper test) {
        var viewer = join(test, "InfViewer");
        var player = join(test, "InfSpec");
        var source = operator(viewer);
        var tracking = player.level().getChunkSource().chunkMap;
        // Simulate the initial chunk delivery without moving either player.
        viewer.setChunkTrackingView(ChunkTrackingView.of(player.chunkPosition(), 2));
        viewer.connection.chunkSender.sendNextChunks(viewer);
        player.setGameMode(GameType.SPECTATOR);
        test.assertFalse(player.broadcastToPlayer(viewer), "Hidden by default");
        test.assertTrue(player.isInvisible(), "Vanilla invisibility");
        run(source, "carpet visibleSpectators true");
        test.assertTrue(player.broadcastToPlayer(viewer) && !player.isInvisible(), "Visible on toggle");
        test.assertTrue(tracking.isTrackedByAnyPlayer(player), "Started tracking without movement");
        player.setGameMode(GameType.SURVIVAL);
        player.setGameMode(GameType.SPECTATOR);
        test.assertTrue(player.broadcastToPlayer(viewer) && !player.isInvisible(), "Visible on mode change");
        run(source, "carpet visibleSpectators false");
        test.assertTrue(!player.broadcastToPlayer(viewer) && player.isInvisible(), "Hidden on toggle");
        test.assertFalse(tracking.isTrackedByAnyPlayer(player), "Stopped tracking without movement");
        player.setGameMode(GameType.SURVIVAL);
        test.assertTrue(player.broadcastToPlayer(viewer) && !player.isInvisible(), "Normal after leaving spectator");
        test.assertTrue(tracking.isTrackedByAnyPlayer(player), "Resumed tracking on mode change");
        test.succeed();
    }
}
