package emu.grasscutter.server.packet.send;

import static emu.grasscutter.config.Configuration.*;

import emu.grasscutter.Grasscutter;
import emu.grasscutter.Grasscutter.ServerRunMode;
import emu.grasscutter.net.packet.*;
import emu.grasscutter.net.proto.RegionInfoOuterClass.RegionInfo;
import emu.grasscutter.server.game.GameSession;
import emu.grasscutter.server.http.dispatch.RegionHandler;


public class PacketPlayerLoginRsp extends BasePacket {

    public PacketPlayerLoginRsp(GameSession session) {
        super(PacketOpcodes.PlayerLoginRsp, 11);
        this.setUseDispatchKey(false);

        var builder =
            emu.grasscutter.net.proto.PlayerLoginRspOuterClass.PlayerLoginRsp.newBuilder()
                .setRetcode(0)
                .setIsNewPlayer(GAME_OPTIONS.questing.enabled && session.getPlayer().getAvatars().getAvatarCount() == 0)
                .setTargetUid(session.getPlayer().getUid())
                .setGameBiz("hk4e_global")
                .setCountryCode("US");


        if (Grasscutter.getRunMode() != ServerRunMode.GAME_ONLY
            && RegionHandler.getCurrentRegion() != null) {
            RegionInfo info = RegionHandler.getCurrentRegion().getRegionInfo();
            if (info != null && info.hasResVersionConfig()) {
                builder.setResVersionConfig(info.getResVersionConfig());
                builder.setNextResVersionConfig(info.getResVersionConfig());
            }
        }

        this.setData(builder);

    }
}
