package com.bulletclient.client.compat.anubis.module;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bfxqezogxjgsojjjzvw {
   private static final List<bfxqezogxjgsojjjzvw> bceidagvmxdbokscogo = new ArrayList();
   private static volatile List<bfxqezogxjgsojjjzvw> bdqicpzorlqgkkhgbee = List.of();
   public static final bfxqezogxjgsojjjzvw bfeqxhnzoekzwzpzbhj = bkctflqpmnptkckehdv("COMBAT", "Combat", bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.CROSSHAIR);
   public static final bfxqezogxjgsojjjzvw bndngovepvzafusnezu = bkctflqpmnptkckehdv("MISC", "Misc", bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.GRID);
   public static final bfxqezogxjgsojjjzvw bmptaypabtwkqrzonfw = bkctflqpmnptkckehdv("DONUT", "Donut", bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.RING);
   public static final bfxqezogxjgsojjjzvw bbztbqkxiecxvuoigeg = bkctflqpmnptkckehdv("RENDER", "Render", bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.EYE);
   public static final bfxqezogxjgsojjjzvw bbwrtuxlrckdvsnvxoq = bkctflqpmnptkckehdv("CLIENT", "Anubis Client", bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.ANKH);
   public static final bfxqezogxjgsojjjzvw bqnvbbhbajjolugjfmr = bkctflqpmnptkckehdv("MOVEMENT", "Movement", bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.MOVE);
   public static final bfxqezogxjgsojjjzvw bfbtcioyyxfaftizqqf = bkctflqpmnptkckehdv("BASE_RAID", "Base Finding", bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.HOUSE);
   public static final bfxqezogxjgsojjjzvw bhwfqjppgafybrdswnz = bkctflqpmnptkckehdv("VISUALS", "Visuals", bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.MONITOR);
   public static final bfxqezogxjgsojjjzvw bcuesxoifukoikdxaqm = bkctflqpmnptkckehdv("DONUT_MACROS", "Macro", bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.PAPYRUS);
   private final String bxmfywrhvajwuvhcljx;
   private final String bgcwxjkavapwgrndxbe;
   private final bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv bspfiunjeqnhgfxjgaj;

   private bfxqezogxjgsojjjzvw(String var1, String var2, bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var3) {
      this.bxmfywrhvajwuvhcljx = var1;
      this.bgcwxjkavapwgrndxbe = var2;
      this.bspfiunjeqnhgfxjgaj = var3;
   }

   public static synchronized bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(String var0, String var1, bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var2) {
      if (!barmyywqevseuzkmjfd(var0)) {
         throw new IllegalArgumentException("Category id must be upper-case letters, digits and '_': " + var0);
      } else {
         for (bfxqezogxjgsojjjzvw var4 : bceidagvmxdbokscogo) {
            if (var4.bxmfywrhvajwuvhcljx.equals(var0)) {
               throw new IllegalArgumentException("Duplicate category id: " + var0);
            }
         }

         bfxqezogxjgsojjjzvw var5 = new bfxqezogxjgsojjjzvw(
            var0, (String)Objects.requireNonNull(var1, "displayName"), (bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv)Objects.requireNonNull(var2, "icon")
         );
         bceidagvmxdbokscogo.add(var5);
         bdqicpzorlqgkkhgbee = List.copyOf(bceidagvmxdbokscogo);
         return var5;
      }
   }

   private static boolean barmyywqevseuzkmjfd(String var0) {
      if (var0 != null && !var0.isEmpty() && var0.charAt(0) >= 'A' && var0.charAt(0) <= 'Z') {
         for (int var1 = 1; var1 < var0.length(); var1++) {
            char var2 = var0.charAt(var1);
            if ((var2 < 'A' || var2 > 'Z') && (var2 < '0' || var2 > '9') && var2 != '_') {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(String var0, String var1) {
      return bkctflqpmnptkckehdv(var0, var1, bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.ANKH);
   }

   public static List<bfxqezogxjgsojjjzvw> bckkgzckssokflycpoy() {
      return bdqicpzorlqgkkhgbee;
   }

   public String name() {
      return this.bxmfywrhvajwuvhcljx;
   }

   public String displayName() {
      return this.bgcwxjkavapwgrndxbe;
   }

   public bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv bnajuncdednwkyrwmey() {
      return this.bspfiunjeqnhgfxjgaj;
   }

   public String toString() {
      return this.bxmfywrhvajwuvhcljx;
   }

   @Environment(EnvType.CLIENT)
   public static enum bkctflqpmnptkckehdv {
      CROSSHAIR,
      CHEVRON,
      GRID,
      RING,
      EYE,
      MONITOR,
      HOUSE,
      PAPYRUS,
      MOVE,
      ANKH;
   }
}
