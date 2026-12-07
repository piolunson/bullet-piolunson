package com.bulletclient.client.module.modules.misc;

import com.bulletclient.client.config.ConfigManager;
import com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_3966;
import org.lwjgl.glfw.GLFW;

public class bgwhwihbukxgcmfkmlw extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bgwhwihbukxgcmfkmlw bbtjtolpbamrjkbadhb;
   private final bhchzcpptyvoksmewkr borxbibqklukuzwuwfk;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bkljrvhwimkkqzcbbip;
   private Set<String> bwkzgrckdtzrmmdoked = Set.of();
   private String bybyfbyijxbfutgcxzs = null;
   private boolean bfgvkhkotdpqsutynqd;

   public bgwhwihbukxgcmfkmlw() {
      super(
         "Friends",
         "Combat modules never target players on this list (middle-click to add)",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.CLIENT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      this.boaaprbgylwfknkioeb = true;
      this.bxlrbwggitbjmynjyzm(-1);
      this.borxbibqklukuzwuwfk = this.add(new bhchzcpptyvoksmewkr("Names", "", 1024));
      this.bkljrvhwimkkqzcbbip = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Middle Click", true));
      bbtjtolpbamrjkbadhb = this;
   }

   public static boolean bguzchkgaerlcaaekld(class_1297 var0) {
      bgwhwihbukxgcmfkmlw var1 = bbtjtolpbamrjkbadhb;
      return var1 != null && var1.blnkycjhotsdbmeggss() && var0 instanceof class_1657 var2
         ? var1.byccgrhwuyaqftaafpf().contains(var2.method_7334().name().toLowerCase(Locale.ROOT))
         : false;
   }

   public static List<String> bippcvssdavjupdwtoi() {
      bgwhwihbukxgcmfkmlw var0 = bbtjtolpbamrjkbadhb;
      return var0 == null ? List.of() : var0.byccgrhwuyaqftaafpf().stream().filter(var0x -> var0x.matches("[a-z0-9_]{1,16}")).limit(64L).toList();
   }

   private Set<String> byccgrhwuyaqftaafpf() {
      String var1 = this.borxbibqklukuzwuwfk.bftnhtyrririhlmzfns();
      if (!var1.equals(this.bybyfbyijxbfutgcxzs)) {
         LinkedHashSet var2 = new LinkedHashSet();

         for (String var6 : var1.split("[,\\s]+")) {
            if (!var6.isEmpty()) {
               var2.add(var6.toLowerCase(Locale.ROOT));
            }
         }

         this.bwkzgrckdtzrmmdoked = var2;
         this.bybyfbyijxbfutgcxzs = var1;
      }

      return this.bwkzgrckdtzrmmdoked;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bkljrvhwimkkqzcbbip.bmwcsftxhkayxvxszyk()) {
         boolean var1 = this.bxlmatrogqhhngijwkl.field_1755 == null && GLFW.glfwGetMouseButton(this.bxlmatrogqhhngijwkl.method_22683().method_4490(), 2) == 1;
         boolean var2 = var1 && !this.bfgvkhkotdpqsutynqd;
         this.bfgvkhkotdpqsutynqd = var1;
         if (var2) {
            if (this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var4 && var4.method_17782() instanceof class_1657 var5) {
               this.bizabzxhlulkifglzyv(var5.method_7334().name());
            }
         }
      }
   }

   private void bizabzxhlulkifglzyv(String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      LinkedHashSet var3 = new LinkedHashSet(this.byccgrhwuyaqftaafpf());
      boolean var4 = var3.add(var2);
      if (!var4) {
         var3.remove(var2);
      }

      this.borxbibqklukuzwuwfk.bxlrbwggitbjmynjyzm(String.join(", ", var3));
      ConfigManager.save();
      this.bxlmatrogqhhngijwkl
         .field_1705
         .method_1743()
         .method_1812(
            class_2561.method_43470(var4 ? "§7[Bullet Client] §a" + var1 + " §fadded to friends" : "§7[Bullet Client] §c" + var1 + " §fremoved from friends")
         );
   }
}
