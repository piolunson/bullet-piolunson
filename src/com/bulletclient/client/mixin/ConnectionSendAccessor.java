package com.bulletclient.client.mixin;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_2535.class})
public interface ConnectionSendAccessor {
   @Accessor("field_11651")
   Channel bullet$getChannel();

   @Invoker("method_10764")
   void bullet$sendPacket(class_2596<?> var1, ChannelFutureListener var2, boolean var3);
}
