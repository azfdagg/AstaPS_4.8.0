package emu.grasscutter.server.packet.recv;

import static emu.grasscutter.config.Configuration.*;

import emu.grasscutter.Grasscutter.ServerDebugMode;
import emu.grasscutter.net.packet.*;
import emu.grasscutter.net.proto.UnionCmdNotifyOuterClass.UnionCmdNotify;
import emu.grasscutter.net.proto.UnionCmdOuterClass.UnionCmd;
import emu.grasscutter.server.game.GameSession;

@Opcodes(PacketOpcodes.UnionCmdNotify)
public class HandlerUnionCmdNotify extends PacketHandler {
    @Override
    public void handle(GameSession session, byte[] header, byte[] payload) throws Exception {
        UnionCmdNotify req = UnionCmdNotify.parseFrom(payload);
        for (UnionCmd cmd : req.getCmdListList()) { emu.grasscutter.Grasscutter.getLogger().info("[UNION-TICK] msgId={} len={}", cmd.getMessageId(), cmd.getBody().size());
            if (GAME_INFO.logPackets == ServerDebugMode.WHITELIST

                && SERVER.debugWhitelist.contains(cmd.getMessageId())) {
                // 4.8: skip union logPacket
            } else if (GAME_INFO.logPackets == ServerDebugMode.BLACKLIST
                && !SERVER.debugBlacklist.contains(cmd.getMessageId())) {
                // 4.8: skip union logPacket
            }
            // debugLevel ALL ignores UnionCmdNotify, so we will also ignore the contained opcodes
            if (cmd.getMessageId() != PacketOpcodes.CombatInvocationsNotify && cmd.getMessageId() != PacketOpcodes.AbilityInvocationsNotify) {
                emu.grasscutter.Grasscutter.getLogger().info("[4.8 UNION] msgId={} ({}) len={}", cmd.getMessageId(), PacketOpcodesUtils.getOpcodeName(cmd.getMessageId()), cmd.getBody().size());
            }
            session.getServer().getPacketHandler().handle(session, cmd.getMessageId(), EMPTY_BYTE_ARRAY, cmd.getBody().toByteArray());
        }

        // Update
        session.getPlayer().getCombatInvokeHandler().update(session.getPlayer());
        session.getPlayer().getAbilityInvokeHandler().update(session.getPlayer());

        // Handle attack results last
        while (!session.getPlayer().getAttackResults().isEmpty()) {
            session.getPlayer().getScene().handleAttack(session.getPlayer().getAttackResults().poll());
        }
    }
}
