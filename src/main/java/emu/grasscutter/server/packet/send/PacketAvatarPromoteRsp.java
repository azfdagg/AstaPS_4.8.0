package emu.grasscutter.server.packet.send;
import emu.grasscutter.net.proto.RetcodeOuterClass.Retcode;

import emu.grasscutter.game.avatar.Avatar;
import emu.grasscutter.net.packet.*;
import emu.grasscutter.net.proto.AvatarPromoteRspOuterClass.AvatarPromoteRsp;

public class PacketAvatarPromoteRsp extends BasePacket {

    public PacketAvatarPromoteRsp(Avatar avatar) {
        super(PacketOpcodes.AvatarPromoteRsp, 11);

        AvatarPromoteRsp proto = AvatarPromoteRsp.newBuilder().setGuid(avatar.getGuid()).build();

        this.setData(proto);
    }

    public PacketAvatarPromoteRsp(long guid, Retcode retcode) {
        super(emu.grasscutter.net.packet.PacketOpcodes.AvatarPromoteRsp);
        this.setData(emu.grasscutter.net.proto.AvatarPromoteRspOuterClass.AvatarPromoteRsp.newBuilder().setRetcode(retcode.getNumber()).build());
    }
}
