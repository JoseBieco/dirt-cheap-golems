package com.josebieco.dirtcheapgolems.gametest;

import com.mojang.authlib.GameProfile;
import io.netty.channel.embedded.EmbeddedChannel;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestAssertException;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.Connection;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.game.GameProtocols;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Objects;
import java.util.UUID;
import java.util.function.Supplier;

/**
 * The GameTestHelper extras the tests used from Forge ({@code IForgeGameTestHelper}), rewritten on vanilla
 * so the same tests run on Forge, NeoForge and Fabric. Same messages and behavior as Forge's.
 */
public final class Check {
    private Check() {}

    public static void assertTrue(GameTestHelper helper, boolean value, String message) {
        if (!value) throw fail(helper, message);
    }

    public static void assertTrue(GameTestHelper helper, boolean value, Supplier<String> message) {
        if (!value) throw fail(helper, message.get());
    }

    public static void assertFalse(GameTestHelper helper, boolean value, String message) {
        if (value) throw fail(helper, message);
    }

    public static void assertFalse(GameTestHelper helper, boolean value, Supplier<String> message) {
        if (value) throw fail(helper, message.get());
    }

    public static <N> void assertValueEqual(GameTestHelper helper, N expected, N actual, String name, String message) {
        if (!Objects.equals(expected, actual))
            throw fail(helper, "%s -- Expected %s to be %s, but was %s".formatted(message, name, expected, actual));
    }

    /** Fills the air of layer {@code height} (relative) of the test area with {@code block}. */
    public static void makeFloor(GameTestHelper helper, Block block, int height) {
        var bounds = helper.getBounds();
        var pos = new BlockPos.MutableBlockPos();
        for (int x = 0; x < (int) bounds.getXsize(); x++) {
            for (int z = 0; z < (int) bounds.getZsize(); z++) {
                pos.set(x, height, z);
                if (helper.getBlockState(pos).is(Blocks.AIR)) helper.setBlock(pos, block);
            }
        }
    }

    /** A server player with a working (embedded) connection, not added to the level. */
    public static ServerPlayer makeMockServerPlayerFull(GameTestHelper helper, GameType type) {
        var level = helper.getLevel();
        var server = level.getServer();
        var cookie = CommonListenerCookie.createInitial(new GameProfile(UUID.randomUUID(), "test-mock-player"), false);
        var player = new ServerPlayer(server, level, cookie.gameProfile(), cookie.clientInformation());
        var connection = new Connection(PacketFlow.SERVERBOUND);
        @SuppressWarnings("unused") // the constructor wires the connection to the channel
        var channel = new EmbeddedChannel(connection);
        var listener = new ServerGamePacketListenerImpl(server, connection, player, cookie);
        var info = GameProtocols.SERVERBOUND_TEMPLATE.bind(RegistryFriendlyByteBuf.decorator(server.registryAccess()), listener);
        connection.setupInboundProtocol(info, listener);
        player.setGameMode(type);
        return player;
    }

    private static GameTestAssertException fail(GameTestHelper helper, String message) {
        return new GameTestAssertException(Component.literal(message), (int) helper.getTick());
    }
}
