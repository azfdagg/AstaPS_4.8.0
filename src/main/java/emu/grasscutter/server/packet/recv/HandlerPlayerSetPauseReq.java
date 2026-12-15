package emu.grasscutter.server.packet.recv;

import emu.grasscutter.net.packet.*;
import emu.grasscutter.net.proto.PlayerSetPauseReqOuterClass.PlayerSetPauseReq;
import emu.grasscutter.net.proto.RetcodeOuterClass.Retcode;
import emu.grasscutter.server.game.GameSession;
import emu.grasscutter.server.packet.send.PacketPlayerSetPauseRsp;

@Opcodes(PacketOpcodes.PlayerSetPauseReq)
public class HandlerPlayerSetPauseReq extends PacketHandler {

    @Override
    public void handle(GameSession session, byte[] header, byte[] payload) throws Exception {
        PlayerSetPauseReq req = PlayerSetPauseReq.parseFrom(payload);
        var player = session.getPlayer();
        if (player != null && !player.isInMultiplayer()) {
            player.getWorld().setPaused(req.getIsPaused());
        }
        session.send(new PacketPlayerSetPauseRsp(Retcode.RET_SUCC));
    }
}