package srpmixins.network;

import com.dhanantry.scapeandrunparasites.SRPMain;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import java.util.ArrayList;
import java.util.List;

public class SRPMixinsPacketBiomeChange implements IMessage {
    private final List<BlockPos> blockPos = new ArrayList<>();

    private final List<Integer> blockTypes = new ArrayList<>();
    public void addBlockPos(BlockPos pos, int type) {  // ← 新增 type 参数
        this.blockPos.add(pos);
        this.blockTypes.add(type);
    }
    private boolean convertToParasite;

    public SRPMixinsPacketBiomeChange() {}

    public SRPMixinsPacketBiomeChange(boolean convert) {
        this.convertToParasite = convert;
    }

    public void addBlockPos(BlockPos pos){
        this.blockPos.add(pos);
    }

    @Override
    public void fromBytes(ByteBuf byteBuf) {
        this.convertToParasite = byteBuf.readBoolean();
        int nPos = byteBuf.readInt();
        for(int i = 0; i < nPos; i++) {
            this.blockPos.add(new BlockPos(byteBuf.readInt(), 0, byteBuf.readInt()));
            this.blockTypes.add(byteBuf.readInt());
        }
    }

    @Override
    public void toBytes(ByteBuf byteBuf) {
        byteBuf.writeBoolean(this.convertToParasite);
        byteBuf.writeInt(this.blockPos.size());
        for(int i = 0; i < this.blockPos.size(); i++) {
            BlockPos pos = this.blockPos.get(i);
            byteBuf.writeInt(pos.getX());
            byteBuf.writeInt(pos.getZ());
            byteBuf.writeInt(this.blockTypes.get(i));  // ← 新增
        }
    }

    public static class Handler implements IMessageHandler<SRPMixinsPacketBiomeChange, IMessage> {
        @Override
        public IMessage onMessage(SRPMixinsPacketBiomeChange message, MessageContext ctx) {
            FMLCommonHandler.instance().getWorldThread(ctx.netHandler).addScheduledTask(() -> handle(message, ctx));
            return null;
        }

        private void handle(SRPMixinsPacketBiomeChange message, MessageContext ctx) {
            for(int i = 0; i < message.blockPos.size(); i++) {
                BlockPos pos = message.blockPos.get(i);
                int type = message.blockTypes.get(i);
                SRPMain.proxy.spreadBiome(pos, message.convertToParasite, type);
            }
        }
    }
}