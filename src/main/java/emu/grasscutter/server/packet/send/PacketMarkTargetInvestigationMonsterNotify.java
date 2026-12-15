package emu.grasscutter.server.packet.send;

import emu.grasscutter.net.packet.BasePacket;
import emu.grasscutter.net.proto.InvestigationMonsterOuterClass;

public class PacketMarkTargetInvestigationMonsterNotify extends BasePacket {
    public PacketMarkTargetInvestigationMonsterNotify(
            InvestigationMonsterOuterClass.InvestigationMonster investigationMonster) {
        super(1);
    }
}