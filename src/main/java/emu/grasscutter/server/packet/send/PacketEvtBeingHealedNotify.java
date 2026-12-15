package emu.grasscutter.server.packet.send;

import emu.grasscutter.game.entity.GameEntity;
import emu.grasscutter.game.systems.CombatSequence;
import emu.grasscutter.net.packet.BasePacket;
import emu.grasscutter.net.packet.PacketOpcodes;
import emu.grasscutter.net.proto.CombatInvocationsNotifyOuterClass.CombatInvocationsNotify;
import emu.grasscutter.net.proto.CombatInvokeEntryOuterClass.CombatInvokeEntry;
import emu.grasscutter.net.proto.CombatTypeArgumentOuterClass.CombatTypeArgument;
import emu.grasscutter.net.proto.EvtBeingHealedNotifyOuterClass.EvtBeingHealedNotify;
import emu.grasscutter.net.proto.ForwardTypeOuterClass.ForwardType;

public class PacketEvtBeingHealedNotify extends BasePacket {
    public PacketEvtBeingHealedNotify(
            GameEntity source, GameEntity target, float healAmount, float realHealAmount) { super(1); 
    }

    public PacketEvtBeingHealedNotify(
            GameEntity source,
            GameEntity target,
            float healAmount,
            float realHealAmount,
            String healTag) { super(1); 
    }
}
