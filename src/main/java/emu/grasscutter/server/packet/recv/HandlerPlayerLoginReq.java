package emu.grasscutter.server.packet.recv;

import static emu.grasscutter.config.Configuration.*;

import emu.grasscutter.GameConstants;
import emu.grasscutter.data.GameData;
import emu.grasscutter.game.avatar.Avatar;
import emu.grasscutter.game.player.Player;
import emu.grasscutter.net.packet.*;
import emu.grasscutter.net.proto.PlayerLoginReqOuterClass.PlayerLoginReq;
import emu.grasscutter.server.game.GameSession;
import emu.grasscutter.server.game.GameSession.SessionState;
import emu.grasscutter.server.packet.send.PacketPlayerLoginRsp;

@Opcodes(PacketOpcodes.PlayerLoginReq) // Sends initial data packets
public class HandlerPlayerLoginReq extends PacketHandler {

    @Override
    public void handle(GameSession session, byte[] header, byte[] payload) throws Exception {
        // Check
        if (session.getAccount() == null) {
            session.close();
            return;
        }

        // Parse request
        PlayerLoginReq req = PlayerLoginReq.parseFrom(payload);

        // Authenticate session
        if (!req.getToken().equals(session.getAccount().getToken())) {
            session.close();
            return;
        }

        // Load character from db
        Player player = session.getPlayer();

        // Show opening cutscene only if questing is enabled and player has no avatars
        if (player.getAvatars().getAvatarCount() == 0) {
            if (GAME_OPTIONS.questing.enabled) {
                session.setState(SessionState.PICKING_CHARACTER);
                session.send(new BasePacket(PacketOpcodes.DoSetPlayerBornDataNotify, 11));
            } else {
                int avatarId = GameConstants.MAIN_CHARACTER_FEMALE;
                int depotId = 704;
                Avatar mainCharacter = new Avatar(avatarId);
                mainCharacter.setSkillDepotData(GameData.getAvatarSkillDepotDataMap().get(depotId));

                player.addAvatar(mainCharacter, false);
                player.setMainCharacterId(avatarId);
                player.setHeadImage(avatarId);
                player.getTeamManager().getCurrentSinglePlayerTeamInfo().getAvatars().add(avatarId);
                player.save();

                session.setState(SessionState.ACTIVE);
                player.onLogin();
            }
        } else {
            // Login done
            session.setState(SessionState.ACTIVE);
            player.onLogin();
        }

        // Final packet to tell client logging in is done
        session.send(new PacketPlayerLoginRsp(session));
    }
}
