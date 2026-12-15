package emu.grasscutter.server.packet.recv;

import emu.grasscutter.net.packet.PacketHandler;
import emu.grasscutter.server.game.GameSession;

public class HandlerAddQuestContentProgressBatchReq extends PacketHandler {
    @Override
    public void handle(GameSession session, byte[] header, byte[] payload) throws Exception {
        // 4.8.0: unsupported 7.x packet
    }
}