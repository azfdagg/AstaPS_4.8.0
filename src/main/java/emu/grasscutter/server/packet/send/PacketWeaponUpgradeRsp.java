package emu.grasscutter.server.packet.send;
import emu.grasscutter.net.proto.RetcodeOuterClass.Retcode;

import emu.grasscutter.game.inventory.GameItem;
import emu.grasscutter.net.packet.*;
import emu.grasscutter.net.proto.ItemParamOuterClass.ItemParam;
import emu.grasscutter.net.proto.WeaponUpgradeRspOuterClass.WeaponUpgradeRsp;
import java.util.List;

public class PacketWeaponUpgradeRsp extends BasePacket {

    public PacketWeaponUpgradeRsp(GameItem item, int oldLevel, List<ItemParam> leftoverOres) {
        super(PacketOpcodes.WeaponUpgradeRsp, 11);

        WeaponUpgradeRsp proto =
                WeaponUpgradeRsp.newBuilder()
                        .setTargetWeaponGuid(item.getGuid())
                        .setCurLevel(item.getLevel())
                        .setOldLevel(oldLevel)
                        .addAllItemParamList(leftoverOres)
                        .build();

        this.setData(proto);
    }

    public PacketWeaponUpgradeRsp(long guid, Retcode retcode) {
        super(emu.grasscutter.net.packet.PacketOpcodes.WeaponUpgradeRsp);
        this.setData(emu.grasscutter.net.proto.WeaponUpgradeRspOuterClass.WeaponUpgradeRsp.newBuilder().setRetcode(retcode.getNumber()).build());
    }
}
