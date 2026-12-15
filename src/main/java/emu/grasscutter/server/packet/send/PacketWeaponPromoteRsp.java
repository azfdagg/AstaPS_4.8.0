package emu.grasscutter.server.packet.send;
import emu.grasscutter.net.proto.RetcodeOuterClass.Retcode;

import emu.grasscutter.game.inventory.GameItem;
import emu.grasscutter.net.packet.*;
import emu.grasscutter.net.proto.WeaponPromoteRspOuterClass.WeaponPromoteRsp;

public class PacketWeaponPromoteRsp extends BasePacket {

    public PacketWeaponPromoteRsp(GameItem item, int oldPromoteLevel) {
        super(PacketOpcodes.WeaponPromoteRsp, 11);

        WeaponPromoteRsp proto =
                WeaponPromoteRsp.newBuilder()
                        .setTargetWeaponGuid(item.getGuid())
                        .setCurPromoteLevel(item.getPromoteLevel())
                        .setOldPromoteLevel(oldPromoteLevel)
                        .build();

        this.setData(proto);
    }

    public PacketWeaponPromoteRsp(long guid, Retcode retcode) {
        super(emu.grasscutter.net.packet.PacketOpcodes.WeaponPromoteRsp);
        this.setData(emu.grasscutter.net.proto.WeaponPromoteRspOuterClass.WeaponPromoteRsp.newBuilder().setRetcode(retcode.getNumber()).build());
    }
}
