package emu.grasscutter.server.packet.send;

import emu.grasscutter.net.packet.BasePacket;

public final class PacketGetParentQuestVideoKeyRsp extends BasePacket {
    public PacketGetParentQuestVideoKeyRsp(int parentQuestId) {
        super(1);
    }
}