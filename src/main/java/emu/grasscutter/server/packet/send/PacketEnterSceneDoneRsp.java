package emu.grasscutter.server.packet.send;

import emu.grasscutter.game.player.Player;
import emu.grasscutter.net.packet.BasePacket;
import emu.grasscutter.net.packet.PacketOpcodes;
import emu.grasscutter.net.proto.EnterSceneDoneRspOuterClass.EnterSceneDoneRsp;

public class PacketEnterSceneDoneRsp extends BasePacket {

    public PacketEnterSceneDoneRsp(Player player) {
        super(PacketOpcodes.EnterSceneDoneRsp, 11);

        var built = EnterSceneDoneRsp.newBuilder()
                .setEnterSceneToken(player.getEnterSceneToken())
                .build();

        emu.grasscutter.Grasscutter.getLogger()
                .info(
                        "[AB-TRACE] EnterSceneDoneRsp hex={} token={}",
                        emu.grasscutter.utils.Utils.bytesToHex(built.toByteArray()),
                        built.getEnterSceneToken());

        this.setData(built);
    }
}
