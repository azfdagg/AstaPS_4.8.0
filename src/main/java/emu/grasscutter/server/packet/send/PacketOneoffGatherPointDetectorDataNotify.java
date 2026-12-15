package emu.grasscutter.server.packet.send;

import emu.grasscutter.game.world.Position;
import emu.grasscutter.net.packet.BasePacket;
import java.util.List;

public class PacketOneoffGatherPointDetectorDataNotify extends BasePacket {
    public PacketOneoffGatherPointDetectorDataNotify(int materialId, List<Position> points) {
        super(1);
    }
}