package emu.grasscutter.server.packet.recv;

import emu.grasscutter.game.player.Player.SceneLoadState;
import emu.grasscutter.net.packet.*;
import emu.grasscutter.server.game.GameSession;
import emu.grasscutter.server.packet.send.*;

@Opcodes(PacketOpcodes.SceneInitFinishReq)
public class HandlerSceneInitFinishReq extends PacketHandler {

    @Override
    public void handle(GameSession session, byte[] header, byte[] payload) throws Exception {
        sendSceneInitPackets(session, "SceneInitFinishReq");
    }

    public static void sendSceneInitPackets(GameSession session, String source) {
        var player = session.getPlayer();
        if (player == null) return;

        emu.grasscutter.Grasscutter.getLogger()
                .info(
                        "[AB-TRACE] === sceneInitBegin source={} sceneLoadState={} sceneId={} token={}",
                        source,
                        player.getSceneLoadState(),
                        player.getSceneId(),
                        player.getEnterSceneToken());

        session.send(new PacketServerTimeNotify());
        session.send(new PacketWorldPlayerInfoNotify(player.getWorld()));
        session.send(new PacketWorldDataNotify(player.getWorld()));
        session.send(new PacketPlayerWorldSceneInfoListNotify(player));
        session.send(new PacketHostPlayerNotify(player.getWorld()));
        session.send(new PacketSceneDataNotify(player));
        session.send(new PacketSceneTimeNotify(player));
        session.send(new PacketPlayerGameTimeNotify(player));
        session.send(new PacketSceneAreaWeatherNotify(player));
        session.send(new PacketScenePlayerInfoNotify(player.getWorld()));
        session.send(new PacketSyncTeamEntityNotify(player));
        session.send(new PacketSceneTeamUpdateNotify(player));
        session.send(new PacketPlayerEnterSceneInfoNotify(player));

        // Done Packet
        session.send(new PacketSceneInitFinishRsp(player));

        player.setSceneLoadState(SceneLoadState.INIT);
        player.getScene().playerSceneInitialized(player);

        emu.grasscutter.Grasscutter.getLogger()
                .info("[AB-TRACE] === sceneInitEnd source={} ===", source);
    }
}