package emu.grasscutter.server.packet.send;
import emu.grasscutter.net.proto.RetcodeOuterClass.Retcode;

import emu.grasscutter.net.packet.*;
import emu.grasscutter.net.proto.DealAddFriendResultTypeOuterClass.DealAddFriendResultType;
import emu.grasscutter.net.proto.DealAddFriendRspOuterClass.DealAddFriendRsp;

public class PacketDealAddFriendRsp extends BasePacket {

    public PacketDealAddFriendRsp(int targetUid, DealAddFriendResultType result) {
        super(PacketOpcodes.DealAddFriendRsp, 11);

        DealAddFriendRsp proto =
                DealAddFriendRsp.newBuilder()
                        .setTargetUid(targetUid)
                        .setDealAddFriendResult(result)
                        .build();

        this.setData(proto);
    }

    public PacketDealAddFriendRsp(int targetUid, emu.grasscutter.net.proto.DealAddFriendResultTypeOuterClass.DealAddFriendResultType result, Retcode retcode) {
        this(targetUid, result);
    }
}
