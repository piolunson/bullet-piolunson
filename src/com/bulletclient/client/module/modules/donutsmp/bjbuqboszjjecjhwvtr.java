package com.bulletclient.client.module.modules.donutsmp;

import com.bulletclient.client.util.bbepndfioukcunxadjq;
import com.bulletclient.client.util.bnodjjmkijhlnichxfc;
import com.bulletclient.client.util.bqaczkelxcmkfzsfgvu;
import java.io.IOException;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_2535;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_3675;

public final class bjbuqboszjjecjhwvtr extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static volatile bjbuqboszjjecjhwvtr bzvcwaizwjuphqhyjsm;
   private final bnodjjmkijhlnichxfc bzmnkhskmmdeygqlhzs = new bnodjjmkijhlnichxfc();
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw btngtjvnbgxsjryjncr = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Save Key", "F8", "F8", "F9", "F10", "F12", "Unbound")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhcqnysrnxxxeaxbbvd = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Save On Disconnect", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxqcuelgumiggwzewkq = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Buffered Metadata", 2048.0, 256.0, 8192.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bpgblbyujygcftkxqeb = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Saved Log History", 16.0, 2.0, 64.0, true)
   );
   private volatile bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv bkmsrbdmniezrbnmwic;
   private volatile long bnipoknexcdrvjkxhgy;
   private long bhchzcpptyvoksmewkr;
   private boolean bmwxnrnirrfrtpixyku;
   private String bgwypwhtjtuxdpavoro = "No saved log";
   private final Path bgocsiehzsqfvybmhlz = FabricLoader.getInstance().getConfigDir().resolve("bclient").resolve("packet-logs");

   public bjbuqboszjjecjhwvtr() {
      super(
         "PacketLog",
         "Records bounded GAME packet class metadata locally; never packet contents",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.DONUTSMP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bzvcwaizwjuphqhyjsm = this;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bsnsgoscledcgljnroo(false);
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bsnsgoscledcgljnroo(false);
   }

   public static void bkctflqpmnptkckehdv(boolean var0) {
      bjbuqboszjjecjhwvtr var1 = bzvcwaizwjuphqhyjsm;
      if (var1 != null) {
         var1.bsnsgoscledcgljnroo(var0 && var1.bhcqnysrnxxxeaxbbvd.bmwcsftxhkayxvxszyk());
      }
   }

   private void bsnsgoscledcgljnroo(boolean var1) {
      this.bkmsrbdmniezrbnmwic = null;
      if (var1) {
         this.bjribsytoelitunvykw("disconnect");
      }

      this.bzmnkhskmmdeygqlhzs.bupjcdexpmkvgzzrtxp();
      this.bnipoknexcdrvjkxhgy = 0L;
      this.bmwxnrnirrfrtpixyku = false;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      class_2535 var1 = this.bxlmatrogqhhngijwkl.method_1562() == null ? null : this.bxlmatrogqhhngijwkl.method_1562().method_48296();
      bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv var2 = this.bkmsrbdmniezrbnmwic;
      if (var2 != null && (var2.connection != var1 || var2.world != this.bxlmatrogqhhngijwkl.field_1687 || var2.player != this.bxlmatrogqhhngijwkl.field_1724)) {
         this.bsnsgoscledcgljnroo(this.bhcqnysrnxxxeaxbbvd.bmwcsftxhkayxvxszyk());
         var2 = null;
      }

      if (var1 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         if (var2 == null) {
            this.bzmnkhskmmdeygqlhzs.bkctflqpmnptkckehdv(++this.bhchzcpptyvoksmewkr, System.nanoTime(), this.bxqcuelgumiggwzewkq.bgchnprwtirmjdwzuhn());
            this.bkmsrbdmniezrbnmwic = new bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv(
               var1, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, this.bhchzcpptyvoksmewkr
            );
         }

         this.bnipoknexcdrvjkxhgy++;
         this.bzmnkhskmmdeygqlhzs.bxipsbvuiciyrsepwcy(this.bxqcuelgumiggwzewkq.bgchnprwtirmjdwzuhn());
         String var4 = this.btngtjvnbgxsjryjncr.bftnhtyrririhlmzfns();

         short var3 = switch (var4) {
            case "F9" -> 298;
            case "F10" -> 299;
            case "F12" -> 301;
            case "F8" -> 297;
            default -> -1;
         };
         boolean var6 = var3 >= 0 && class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), var3);
         boolean var7 = class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), 341)
            || class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), 345)
            || class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), 340)
            || class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), 344)
            || class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), 342)
            || class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), 346)
            || class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), 343)
            || class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), 347);
         if (var6 && !this.bmwxnrnirrfrtpixyku && this.bxlmatrogqhhngijwkl.field_1755 == null && !var7) {
            this.bjribsytoelitunvykw("manual");
         }

         this.bmwxnrnirrfrtpixyku = var6;
      }
   }

   public static void bkctflqpmnptkckehdv(class_2535 var0, class_2596<?> var1, boolean var2) {
      bjbuqboszjjecjhwvtr var3 = bzvcwaizwjuphqhyjsm;
      if (var3 != null && var1 != null) {
         bjbuqboszjjecjhwvtr.bkctflqpmnptkckehdv var4 = var3.bkmsrbdmniezrbnmwic;
         if (var4 != null && var4.connection == var0) {
            String var5 = bqaczkelxcmkfzsfgvu.byujcccqxqocacdifvs(var1.getClass().getName());
            if (var5 != null) {
               var3.bzmnkhskmmdeygqlhzs
                  .bkctflqpmnptkckehdv(
                     var4.generation,
                     System.nanoTime(),
                     var3.bnipoknexcdrvjkxhgy,
                     var2 ? bnodjjmkijhlnichxfc.bkctflqpmnptkckehdv.INBOUND_RECEIVED : bnodjjmkijhlnichxfc.bkctflqpmnptkckehdv.OUTBOUND_ATTEMPT,
                     var5
                  );
            }
         }
      }
   }

   private void bjribsytoelitunvykw(String var1) {
      try {
         Path var2 = bbepndfioukcunxadjq.bkctflqpmnptkckehdv(
            this.bgocsiehzsqfvybmhlz, this.bzmnkhskmmdeygqlhzs.bdhtvgxfhdhlsyqlnuu(), var1, this.bpgblbyujygcftkxqeb.bgchnprwtirmjdwzuhn()
         );
         if (var2 != null) {
            this.bgwypwhtjtuxdpavoro = var2.getFileName().toString();
            this.bjvqnojiszkxaonlyjy("Saved " + this.bgwypwhtjtuxdpavoro);
         } else if ("manual".equals(var1)) {
            this.bjvqnojiszkxaonlyjy("No GAME metadata to save");
         }
      } catch (IOException var3) {
         this.bgwypwhtjtuxdpavoro = "Save failed";
         this.bjvqnojiszkxaonlyjy("Could not save local metadata log; check the packet-logs directory");
      }
   }

   private void bjvqnojiszkxaonlyjy(String var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.bxlmatrogqhhngijwkl.field_1724.method_7353(class_2561.method_43470("[PacketLog] " + var1), false);
      }
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bzmnkhskmmdeygqlhzs.size() + " metadata entries; " + this.bgwypwhtjtuxdpavoro;
   }

   private record bkctflqpmnptkckehdv(class_2535 connection, Object world, Object player, long generation) {
   }
}
