package emu.grasscutter.server.packet.send;
import emu.grasscutter.net.proto.RetcodeOuterClass.Retcode;

import emu.grasscutter.game.player.Player;
import emu.grasscutter.net.packet.*;
import emu.grasscutter.net.proto.DelMailRspOuterClass.DelMailRsp;
import java.util.List;

public class PacketDelMailRsp extends BasePacket {

    public PacketDelMailRsp(Player player, List<Integer> toDeleteIds) {
        super(PacketOpcodes.DelMailRsp, 11);

        DelMailRsp proto = DelMailRsp.newBuilder().addAllMailIdList(toDeleteIds).build();

        this.setData(proto);
    }

    public PacketDelMailRsp(emu.grasscutter.game.player.Player player, java.util.List<Integer> ids, Retcode retcode) {
        this(player, ids);
    }
}
