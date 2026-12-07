package com.bulletclient.client.mixin;

import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.minecraft.UserApiService.UserProperties;
import com.mojang.authlib.yggdrasil.ProfileResult;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_5520;
import net.minecraft.class_6628;
import net.minecraft.class_7574;
import net.minecraft.class_7578;
import net.minecraft.class_7853;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_310.class})
public interface MinecraftAccountAccessor {
   @Accessor("field_45899")
   CompletableFuture<ProfileResult> bullet$accountProfile();

   @Accessor("field_26902")
   UserApiService bullet$accountApi();

   @Accessor("field_47680")
   CompletableFuture<UserProperties> bullet$accountProperties();

   @Accessor("field_26842")
   class_5520 bullet$accountSocial();

   @Accessor("field_39068")
   class_7853 bullet$accountKeys();

   @Accessor("field_39492")
   class_7574 bullet$accountReporting();

   @Accessor("field_39718")
   class_7578 bullet$accountRealms();

   @Mutable
   @Accessor("field_1726")
   void bullet$accountUser(class_320 var1);

   @Mutable
   @Accessor("field_45899")
   void bullet$accountProfile(CompletableFuture<ProfileResult> var1);

   @Mutable
   @Accessor("field_26902")
   void bullet$accountApi(UserApiService var1);

   @Mutable
   @Accessor("field_47680")
   void bullet$accountProperties(CompletableFuture<UserProperties> var1);

   @Mutable
   @Accessor("field_26842")
   void bullet$accountSocial(class_5520 var1);

   @Mutable
   @Accessor("field_39068")
   void bullet$accountKeys(class_7853 var1);

   @Accessor("field_39492")
   void bullet$accountReporting(class_7574 var1);

   @Accessor("field_41331")
   class_6628 bullet$accountTelemetry();

   @Mutable
   @Accessor("field_41331")
   void bullet$accountTelemetry(class_6628 var1);

   @Mutable
   @Accessor("field_39718")
   void bullet$accountRealms(class_7578 var1);
}
