package emu.grasscutter.server.packet.send;

import emu.grasscutter.game.player.Player;
import emu.grasscutter.game.world.World;
import emu.grasscutter.net.packet.BasePacket;
import emu.grasscutter.net.packet.PacketOpcodes;
import emu.grasscutter.net.proto.ScenePlayerInfoNotifyOuterClass.ScenePlayerInfoNotify;
import emu.grasscutter.net.proto.ScenePlayerInfoOuterClass.ScenePlayerInfo;

public class PacketScenePlayerInfoNotify extends BasePacket {

    public PacketScenePlayerInfoNotify(World world) {
        super(PacketOpcodes.ScenePlayerInfoNotify, 11);

        ScenePlayerInfoNotify.Builder proto = ScenePlayerInfoNotify.newBuilder();

        for (int i = 0; i < world.getPlayers().size(); i++) {
            Player p = world.getPlayers().get(i);

            ScenePlayerInfo pInfo =
                    ScenePlayerInfo.newBuilder()
                            .setUid(p.getUid())
                            .setPeerId(p.getPeerId())
                            .setName(p.getNickname())
                            .setSceneId(p.getSceneId())
                            .setOnlinePlayerInfo(p.getOnlinePlayerInfo())
                            .build();

            proto.addPlayerInfoList(pInfo);
        }

        var built = proto.build();
        emu.grasscutter.Grasscutter.getLogger()
                .info(
                        "[AB-TRACE] ScenePlayerInfoNotify hex={} count={}",
                        emu.grasscutter.utils.Utils.bytesToHex(built.toByteArray()),
                        built.getPlayerInfoListCount());

        this.setData(built);
    }
}
