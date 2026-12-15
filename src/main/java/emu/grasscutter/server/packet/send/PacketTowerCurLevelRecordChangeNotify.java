package emu.grasscutter.server.packet.send;

import emu.grasscutter.net.packet.*;
import emu.grasscutter.net.proto.TowerCurLevelRecordChangeNotifyOuterClass.TowerCurLevelRecordChangeNotify;
import emu.grasscutter.net.proto.TowerCurLevelRecordOuterClass.TowerCurLevelRecord;

public class PacketTowerCurLevelRecordChangeNotify extends BasePacket {

    public PacketTowerCurLevelRecordChangeNotify(int curFloorId, int curLevelIndex) {
        super(PacketOpcodes.TowerCurLevelRecordChangeNotify, 11);

        TowerCurLevelRecordChangeNotify proto =
                TowerCurLevelRecordChangeNotify.newBuilder()
                        .setCurLevelRecord(
                                TowerCurLevelRecord.newBuilder()
                                        .setCurFloorId(curFloorId)
                                        .setCurLevelIndex(curLevelIndex)
                                        // TODO team info
                                        .build())
                        .build();

        this.setData(proto);
    }

    public PacketTowerCurLevelRecordChangeNotify(int floor, int level, boolean flag, emu.grasscutter.game.player.Player p) { this(floor, level); }
    public static PacketTowerCurLevelRecordChangeNotify empty() { return new PacketTowerCurLevelRecordChangeNotify(0, 0); }
}
