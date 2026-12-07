package com.bulletclient.client.util.accounts;

import com.bulletclient.client.mixin.MinecraftAccountAccessor;
import com.bulletclient.client.mixin.RealmsAccountAccessor;
import com.bulletclient.client.mixin.RealmsAvailabilityAccountAccessor;
import com.bulletclient.client.module.bsxubcxqdnuuobulofm;
import com.bulletclient.client.util.bmyfemfxfasanleibfs;
import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.minecraft.UserApiService.UserProperties;
import com.mojang.authlib.yggdrasil.ProfileResult;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_4341;
import net.minecraft.class_5520;
import net.minecraft.class_6628;
import net.minecraft.class_7569;
import net.minecraft.class_7574;
import net.minecraft.class_7578;
import net.minecraft.class_7853;

public final class bkctflqpmnptkckehdv {
   private bkctflqpmnptkckehdv() {
   }

   public static void bkctflqpmnptkckehdv(class_310 var0, com.bulletclient.client.util.accounts.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var1) {
      if (var0.method_18854()
         && var0.field_1687 == null
         && var0.field_1724 == null
         && var0.method_1562() == null
         && !bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
         MinecraftAccountAccessor var2 = (MinecraftAccountAccessor)var0;
         class_5520 var3 = new class_5520(var0, var1.api());
         class_7853 var4 = var1.offline() ? class_7853.field_40800 : class_7853.method_46532(var1.api(), var1.user(), var0.field_1697.toPath());
         class_7574 var5 = class_7574.method_44599(class_7569.method_44586(), var1.api());
         class_6628 var6 = new class_6628(var0, var1.api(), var1.user());
         class_320 var7 = var0.method_1548();
         CompletableFuture var8 = var2.bullet$accountProfile();
         UserApiService var9 = var2.bullet$accountApi();
         CompletableFuture var10 = var2.bullet$accountProperties();
         class_5520 var11 = var2.bullet$accountSocial();
         class_7853 var12 = var2.bullet$accountKeys();
         class_7574 var13 = var2.bullet$accountReporting();
         class_6628 var14 = var2.bullet$accountTelemetry();
         class_7578 var15 = var2.bullet$accountRealms();
         synchronized (class_4341.class) {
            class_4341 var17 = RealmsAccountAccessor.bullet$accountCurrent();
            CompletableFuture var18 = RealmsAvailabilityAccountAccessor.bullet$accountCurrent();

            try {
               var2.bullet$accountUser(var1.user());
               var2.bullet$accountProfile(CompletableFuture.completedFuture(var1.profile()));
               var2.bullet$accountApi(var1.api());
               var2.bullet$accountProperties(CompletableFuture.completedFuture(var1.properties()));
               var2.bullet$accountSocial(var3);
               var2.bullet$accountKeys(var4);
               var2.bullet$accountReporting(var5);
               var2.bullet$accountTelemetry(var6);
               RealmsAccountAccessor.bullet$accountReset(null);
               RealmsAvailabilityAccountAccessor.bullet$accountReset(null);
               var2.bullet$accountRealms(new class_7578(class_4341.method_20989(var0)));
            } catch (LinkageError | RuntimeException var22) {
               var2.bullet$accountUser(var7);
               var2.bullet$accountProfile(var8);
               var2.bullet$accountApi(var9);
               var2.bullet$accountProperties(var10);
               var2.bullet$accountSocial(var11);
               var2.bullet$accountKeys(var12);
               var2.bullet$accountReporting(var13);
               var2.bullet$accountTelemetry(var14);
               var2.bullet$accountRealms(var15);
               RealmsAccountAccessor.bullet$accountReset(var17);
               RealmsAvailabilityAccountAccessor.bullet$accountReset(var18);
               var6.close();
               throw var22;
            }
         }

         try {
            var14.close();
         } catch (RuntimeException var21) {
            bmyfemfxfasanleibfs.bufurxtobovjmmsizvo("Previous account telemetry could not finish closing.");
         }
      } else {
         throw new IllegalStateException("Accounts can only change in the disconnected client menu.");
      }
   }

   public record bkctflqpmnptkckehdv(class_320 user, UserApiService api, ProfileResult profile, UserProperties properties, boolean offline) {
   }
}
