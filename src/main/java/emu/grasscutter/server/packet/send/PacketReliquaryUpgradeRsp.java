package emu.grasscutter.server.packet.send;
import emu.grasscutter.net.proto.RetcodeOuterClass.Retcode;

import emu.grasscutter.game.inventory.GameItem;
import emu.grasscutter.net.packet.*;
import emu.grasscutter.net.proto.ReliquaryUpgradeRspOuterClass.ReliquaryUpgradeRsp;
import java.util.List;

public class PacketReliquaryUpgradeRsp extends BasePacket {

    public PacketReliquaryUpgradeRsp(
            GameItem relic, int rate, int oldLevel, List<Integer> oldAppendPropIdList) {
        super(PacketOpcodes.ReliquaryUpgradeRsp, 11);

        ReliquaryUpgradeRsp proto =
                ReliquaryUpgradeRsp.newBuilder()
                        .setTargetReliquaryGuid(relic.getGuid())
                        .setOldLevel(oldLevel)
                        .setCurLevel(relic.getLevel())
                        .setPowerUpRate(rate)
                        .addAllOldAppendPropList(oldAppendPropIdList)
                        .addAllCurAppendPropList(relic.getAppendPropIdList())
                        .build();

        this.setData(proto);
    }

    public PacketReliquaryUpgradeRsp(long guid, Retcode retcode) {
        super(emu.grasscutter.net.packet.PacketOpcodes.ReliquaryUpgradeRsp);
        this.setData(emu.grasscutter.net.proto.ReliquaryUpgradeRspOuterClass.ReliquaryUpgradeRsp.newBuilder().setRetcode(retcode.getNumber()).build());
    }
}
