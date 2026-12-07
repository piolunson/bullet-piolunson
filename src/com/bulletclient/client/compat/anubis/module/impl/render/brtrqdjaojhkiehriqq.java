package com.bulletclient.client.compat.anubis.module.impl.render;

import com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya;
import com.bulletclient.client.compat.anubis.gui.bhchzcpptyvoksmewkr;
import com.bulletclient.client.compat.anubis.gui.bssjifcbliuubueddkh;
import com.bulletclient.client.compat.anubis.gui.btewvctgzwuxdhjclwb;
import com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn;
import com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz;
import com.bulletclient.client.compat.anubis.util.bobwzwehhhdsnmvhjhg;
import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bcyeaqzclempixplgps;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import com.bulletclient.client.util.bndngovepvzafusnezu;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3726;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4604;
import net.minecraft.class_5218;
import net.minecraft.class_5321;
import net.minecraft.class_642;
import net.minecraft.class_746;
import net.minecraft.class_7924;
import org.joml.Matrix3x2fStack;
import org.joml.Vector3fc;

public final class brtrqdjaojhkiehriqq extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static brtrqdjaojhkiehriqq bfxwwnaoabrmcjrawdw;
   private static final DateTimeFormatter bqyjloykbbcjodhwipf = DateTimeFormatter.ofPattern("HH:mm");
   private static final long bypjpzdmvbaqxbqiigq = 6000000000L;
   private static final int bstoslxjkczgkbdfwtq = 8;
   private static final int bwkbdovgdihcydpctbp = 16;
   private static final int byhzqiokxcfipcvrzfs = 32;
   private static final long bozqslkttztmtnnudzc = 50000000L;
   private static final Comparator<brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw> bnaitjurctymebcgwlt = Comparator.comparingDouble(
      brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw::distance
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bkctflqpmnptkckehdv broybyisgborsmrizcr = this.bkctflqpmnptkckehdv(
      "private-book", new com.bulletclient.client.compat.anubis.module.setting.bkctflqpmnptkckehdv("Manage Waypoints", this::blqnxlzmljxnpwphjcs)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.brtrqdjaojhkiehriqq btxiwhmrtxpvkpvyiqy = this.bkctflqpmnptkckehdv(
      "add-key", new com.bulletclient.client.compat.anubis.module.setting.brtrqdjaojhkiehriqq("Add Waypoint Key", -1)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bkctflqpmnptkckehdv bpefetpjqlhoziwncan = this.bkctflqpmnptkckehdv(
      "add-here", new com.bulletclient.client.compat.anubis.module.setting.bkctflqpmnptkckehdv("Add Waypoint Here", this::bacfhdstxyiqhxfsfqv)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bogseelnkinvlilfomw = this.bkctflqpmnptkckehdv(
      "deaths", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Death Waypoints", true)
   );
   private final bvgzgwrclrwtmyyzdmz bwovtzpbrsxuwycxmfp = this.bkctflqpmnptkckehdv(
      "death-memory", new bvgzgwrclrwtmyyzdmz("Death Memory", 3.0F, 1.0F, 10.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx blkiutnytucegmqumyt = this.bkctflqpmnptkckehdv(
      "other-dimension", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Other Dimensions", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx buqegusfhdrohahxtua = this.bkctflqpmnptkckehdv(
      "show-friend-waypoints", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Friends' Waypoints", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bmuldcubxcgraziidor = this.bkctflqpmnptkckehdv(
      "show-distance", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Show Distance", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bityksshptkwuqrmxhu = this.bkctflqpmnptkckehdv(
      "show-coordinates", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Show Coordinates", false)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx btoaouktnpbxtjiradu = this.bkctflqpmnptkckehdv(
      "world-beacon", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("World Beacon", true)
   );
   private final bvgzgwrclrwtmyyzdmz bzglranoehlkxfhcudg = this.bkctflqpmnptkckehdv(
      "max-distance", new bvgzgwrclrwtmyyzdmz("Range (0 = All)", 0.0F, 0.0F, 30000.0F).bvgzgwrclrwtmyyzdmz(100.0F)
   );
   private final bvgzgwrclrwtmyyzdmz buppfnhwehxvcvpwlnx = this.bkctflqpmnptkckehdv(
      "hide-within", new bvgzgwrclrwtmyyzdmz("Hide Nearby (m)", 0.0F, 0.0F, 32.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final bvgzgwrclrwtmyyzdmz bpbnevvdzfiycsxdwmf = this.bkctflqpmnptkckehdv(
      "scale", new bvgzgwrclrwtmyyzdmz("Marker Size", 1.0F, 0.5F, 2.0F).bvgzgwrclrwtmyyzdmz(0.1F)
   );
   private final bqvfnbleutdmpguxhqn bfnrlsvzumdotbqbusq = this.bkctflqpmnptkckehdv(
      "marker-colors", new bqvfnbleutdmpguxhqn("Marker Colors", "Theme", "Theme", "Custom")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm bwjbdppjxfqtkveswod = this.bkctflqpmnptkckehdv(
      "color", new com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm("Marker Color", -15548417)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm baxdhoxeeulpdilmjtf = this.bkctflqpmnptkckehdv(
      "death-color", new com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm("Death Color", -49604)
   );
   private final bqvfnbleutdmpguxhqn bpxpyaaxhsgcpnceswg = this.bkctflqpmnptkckehdv(
      "coordinate-storage", new bqvfnbleutdmpguxhqn("Coordinate Storage", "Automatic", "Automatic", "Verified Coordinates", "Session Only")
   );
   private bobwzwehhhdsnmvhjhg bmxytgchcxksfotxlzq;
   private Object bsjygvjffimfursajzt;
   private bndngovepvzafusnezu.benumylyzzmtucdkghr botveuuasytuxfjhbuf;
   private List<brtrqdjaojhkiehriqq.benumylyzzmtucdkghr> bhhtlwtwkeuklpczgam;
   private List<brtrqdjaojhkiehriqq.benumylyzzmtucdkghr> bdrebluevybfffespqj = List.of();
   private Object budssjecsqamqsqczhh;
   private long bwynslzddyzdxspldtl;
   private bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv bpxzxyryyxvwvqnsrqz;
   private long bkbywhjeernwrivvvnq;
   private int byvdscgpsajwlqwbmry;
   private boolean bnugayxdmraxexqdpoh;
   private String byfdwthrpsuhuvafppd = "";

   public brtrqdjaojhkiehriqq() {
      super(
         "waypoints",
         "Waypoints",
         "Mark a block under your crosshair or save coordinates in the waypoint book.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bbztbqkxiecxvuoigeg
      );
      bfxwwnaoabrmcjrawdw = this;
      this.bwovtzpbrsxuwycxmfp.bkctflqpmnptkckehdv(this.bogseelnkinvlilfomw::bmwcsftxhkayxvxszyk);
      this.bwjbdppjxfqtkveswod.bkctflqpmnptkckehdv(() -> this.bfnrlsvzumdotbqbusq.bzasaihdbjxonxhsoky("Custom"));
      this.baxdhoxeeulpdilmjtf
         .bkctflqpmnptkckehdv(() -> this.bogseelnkinvlilfomw.bmwcsftxhkayxvxszyk() && this.bfnrlsvzumdotbqbusq.bzasaihdbjxonxhsoky("Custom"));
      this.broybyisgborsmrizcr.bxjhfenqzeprzohqnlr().bnzpilorxuyhpycqmrk();
      this.bkctflqpmnptkckehdv("soft-beacon-palette", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Soft Beacon Palette", true))
         .bkctflqpmnptkckehdv(() -> false);
      this.btxiwhmrtxpvkpvyiqy.bkctflqpmnptkckehdv(() -> false);
   }

   private bobwzwehhhdsnmvhjhg bkorconfpjkjvhhvzwi() {
      if (this.bmxytgchcxksfotxlzq == null) {
         this.bmxytgchcxksfotxlzq = new bobwzwehhhdsnmvhjhg(FabricLoader.getInstance().getConfigDir().resolve("bullet").resolve("Donutmaps-pins.json"));
      }

      return this.bmxytgchcxksfotxlzq;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bnugayxdmraxexqdpoh = false;
      this.scope();
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      if (this.bmxytgchcxksfotxlzq != null) {
         this.bmxytgchcxksfotxlzq.btewvctgzwuxdhjclwb();
      }

      this.bsjygvjffimfursajzt = null;
      this.botveuuasytuxfjhbuf = null;
      this.bhhtlwtwkeuklpczgam = null;
      this.bpxzxyryyxvwvqnsrqz = null;
      this.bnugayxdmraxexqdpoh = false;
      this.byvdscgpsajwlqwbmry = 0;
      this.bdrebluevybfffespqj = List.of();
      this.budssjecsqamqsqczhh = null;
      this.bwynslzddyzdxspldtl = 0L;
   }

   public bndngovepvzafusnezu.benumylyzzmtucdkghr scope() {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1687 == null || var1.field_1724 == null) {
         return null;
      } else if (this.bsjygvjffimfursajzt == var1.field_1687 && this.botveuuasytuxfjhbuf != null) {
         return this.botveuuasytuxfjhbuf;
      } else {
         class_642 var3 = var1.method_1558();
         String var2;
         if (var3 != null && var3.field_3761 != null && !var3.field_3761.isBlank()) {
            var2 = "server:" + var3.field_3761.trim().toLowerCase(Locale.ROOT);
         } else {
            if (var1.method_1576() == null) {
               return null;
            }

            var2 = "local:" + var1.method_1576().method_27050(class_5218.field_24188).toAbsolutePath().normalize();
         }

         bndngovepvzafusnezu.benumylyzzmtucdkghr var4 = new bndngovepvzafusnezu.benumylyzzmtucdkghr(
            bndngovepvzafusnezu.bcrjzecsrhrdfmjliwi(var2), var1.field_1687.method_27983().method_29177().toString()
         );
         if (this.bsjygvjffimfursajzt != var1.field_1687 || !var4.equals(this.botveuuasytuxfjhbuf)) {
            if (this.bmxytgchcxksfotxlzq != null) {
               this.bmxytgchcxksfotxlzq.btewvctgzwuxdhjclwb();
            }

            this.bsjygvjffimfursajzt = var1.field_1687;
            this.botveuuasytuxfjhbuf = var4;
            this.bhhtlwtwkeuklpczgam = null;
            this.bpxzxyryyxvwvqnsrqz = null;
            this.byvdscgpsajwlqwbmry = 0;
            this.bnugayxdmraxexqdpoh = false;
            this.bdrebluevybfffespqj = List.of();
            this.budssjecsqamqsqczhh = null;
            this.bwynslzddyzdxspldtl = 0L;
         }

         return var4;
      }
   }

   private boolean bbommqicrrgcgiwqodo() {
      class_642 var1 = class_310.method_1551().method_1558();
      if (var1 != null && var1.field_3761 != null) {
         String var2 = var1.field_3761.strip().toLowerCase(Locale.ROOT).replaceFirst(":\\d+$", "");
         return var2.equals("donutsmp.net") || var2.endsWith(".donutsmp.net") || var2.equals("donutsmp.com") || var2.endsWith(".donutsmp.com");
      } else {
         return false;
      }
   }

   public boolean bwxijxppfvdbiqososj() {
      return this.bpxpyaaxhsgcpnceswg.bzasaihdbjxonxhsoky("Verified Coordinates")
         || this.bpxpyaaxhsgcpnceswg.bzasaihdbjxonxhsoky("Automatic") && !this.bbommqicrrgcgiwqodo();
   }

   public String bzxzbctpbvwkebephnx() {
      return this.bwxijxppfvdbiqososj() ? "Waypoints are saved locally. Share points individually." : "New waypoints are temporary in this world.";
   }

   public String birkdwfmnwcvxwshjft() {
      return this.byfdwthrpsuhuvafppd;
   }

   public boolean btzynjtrztptxqdxcdo() {
      boolean var1 = this.bkorconfpjkjvhhvzwi().bsjkwhcsboophojdsub();
      this.byfdwthrpsuhuvafppd = var1 ? "" : this.bkorconfpjkjvhhvzwi().bjszblmzmulbxoczrns();
      this.bhhtlwtwkeuklpczgam = null;
      return var1;
   }

   public List<bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv> brrfswgehnjyvsidgjf() {
      bndngovepvzafusnezu.benumylyzzmtucdkghr var1 = this.scope();
      return var1 == null ? List.of() : this.bkorconfpjkjvhhvzwi().bqfdzjdbqrgtldncdbv(var1.server());
   }

   public static List<bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv> bkctflqpmnptkckehdv(bndngovepvzafusnezu.benumylyzzmtucdkghr var0) {
      brtrqdjaojhkiehriqq var1 = bfxwwnaoabrmcjrawdw;
      return var1 != null && var1.bwxijxppfvdbiqososj()
         ? var1.bkorconfpjkjvhhvzwi().bqfdzjdbqrgtldncdbv(var0.server()).stream().filter(var1x -> var0.equals(var1x.scope())).toList()
         : List.of();
   }

   public void blqnxlzmljxnpwphjcs() {
      class_310 var1 = class_310.method_1551();
      this.btzynjtrztptxqdxcdo();
      var1.method_1507(new btewvctgzwuxdhjclwb(var1.field_1755, this));
   }

   public List<bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv> biszmqypuacoyxkfxkb() {
      bndngovepvzafusnezu.benumylyzzmtucdkghr var1 = this.scope();
      return var1 == null ? this.bkorconfpjkjvhhvzwi().bdpykvmljmmlycimotc() : this.bkorconfpjkjvhhvzwi().bqfdzjdbqrgtldncdbv(var1.server());
   }

   public boolean bkctflqpmnptkckehdv(String var1, int var2, int var3, int var4, String var5) {
      bndngovepvzafusnezu.benumylyzzmtucdkghr var6 = this.scope();
      if (var6 == null) {
         this.byfdwthrpsuhuvafppd = "Join a world before saving waypoints";
         return false;
      } else {
         boolean var7 = this.bwxijxppfvdbiqososj();
         if (!var7 && !var6.dimension().equals(var5)) {
            this.byfdwthrpsuhuvafppd = "Temporary waypoints belong to the current dimension";
            return false;
         } else {
            try {
               bndngovepvzafusnezu.benumylyzzmtucdkghr var8 = new bndngovepvzafusnezu.benumylyzzmtucdkghr(var6.server(), var5);
               bndngovepvzafusnezu.bkctflqpmnptkckehdv var9 = new bndngovepvzafusnezu.bkctflqpmnptkckehdv(
                  var2, var3, var4, var1.strip(), Math.max(0L, System.currentTimeMillis())
               );
               boolean var10 = this.bkorconfpjkjvhhvzwi().bkctflqpmnptkckehdv(var8, var9, var7);
               this.byfdwthrpsuhuvafppd = var10
                  ? (var7 ? "Waypoint saved" : "Waypoint added for this session")
                  : this.bkorconfpjkjvhhvzwi().bjszblmzmulbxoczrns();
               if (var10) {
                  this.bhhtlwtwkeuklpczgam = null;
                  this.btktsyzjpevueiiqpxe(new bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv(var8, var9, var7));
               }

               return var10;
            } catch (IllegalArgumentException var11) {
               this.byfdwthrpsuhuvafppd = "Use valid coordinates, a dimension ID and a name of 1 to 48 characters";
               return false;
            }
         }
      }
   }

   public boolean bkctflqpmnptkckehdv(bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var1, String var2) {
      if (!this.bhchzcpptyvoksmewkr(var1)) {
         return false;
      } else {
         boolean var3 = this.bkorconfpjkjvhhvzwi().benumylyzzmtucdkghr(var1, var2.strip());
         if (var3) {
            this.bhhtlwtwkeuklpczgam = null;
         }

         this.byfdwthrpsuhuvafppd = var3 ? "Waypoint renamed" : this.bkorconfpjkjvhhvzwi().bjszblmzmulbxoczrns();
         return var3;
      }
   }

   public boolean bqvfnbleutdmpguxhqn(bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var1) {
      if (!this.bhchzcpptyvoksmewkr(var1)) {
         return false;
      } else {
         boolean var2 = this.bkorconfpjkjvhhvzwi().btewvctgzwuxdhjclwb(var1);
         if (var2) {
            this.bhhtlwtwkeuklpczgam = null;
         }

         this.byfdwthrpsuhuvafppd = var2 ? "Waypoint deleted" : this.bkorconfpjkjvhhvzwi().bjszblmzmulbxoczrns();
         return var2;
      }
   }

   public boolean bvgzgwrclrwtmyyzdmz(bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var1) {
      if (!this.bhchzcpptyvoksmewkr(var1)) {
         return false;
      } else {
         boolean var2 = this.bkorconfpjkjvhhvzwi().bkctflqpmnptkckehdv(var1.scope(), var1.pin(), var1.persistent());
         if (var2) {
            this.bhhtlwtwkeuklpczgam = null;
         }

         this.byfdwthrpsuhuvafppd = var2 ? "Waypoint restored" : this.bkorconfpjkjvhhvzwi().bjszblmzmulbxoczrns();
         return var2;
      }
   }

   public boolean bssjifcbliuubueddkh(bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var1) {
      if (!this.bhchzcpptyvoksmewkr(var1)) {
         return false;
      } else if (!this.bwxijxppfvdbiqososj()) {
         this.byfdwthrpsuhuvafppd = "Choose Verified Coordinates only after verifying the server coordinate setting";
         return false;
      } else {
         boolean var2 = this.bkorconfpjkjvhhvzwi().bdyoawrbljahdmcyqqi(var1);
         if (var2) {
            this.bhhtlwtwkeuklpczgam = null;
         }

         this.byfdwthrpsuhuvafppd = var2 ? "Kept in the private file" : this.bkorconfpjkjvhhvzwi().bjszblmzmulbxoczrns();
         return var2;
      }
   }

   private boolean bhchzcpptyvoksmewkr(bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var1) {
      bndngovepvzafusnezu.benumylyzzmtucdkghr var2 = this.scope();
      if (var1 != null && (var2 == null ? var1.persistent() : var2.server().equals(var1.scope().server()))) {
         return true;
      } else {
         this.byfdwthrpsuhuvafppd = "This waypoint belongs to another server or session";
         return false;
      }
   }

   public String bufurxtobovjmmsizvo() {
      List var1 = this.brrfswgehnjyvsidgjf();
      int var2 = var1.size() + 1;

      while (true) {
         String var3 = "Waypoint " + var2;
         if (var1.stream().noneMatch(var1x -> var1x.pin().label().equalsIgnoreCase(var3))) {
            return var3;
         }

         var2++;
      }
   }

   public void bacfhdstxyiqhxfsfqv() {
      class_746 var1 = class_310.method_1551().field_1724;
      this.bsxubcxqdnuuobulofm(var1 == null ? null : var1.method_24515());
   }

   private void batqmzqcbmuzfjtbnmu(class_310 var1) {
      class_4184 var2 = var1.field_1773.method_19418();
      if (var2 != null && var2.method_19332()) {
         Vector3fc var3 = var2.method_19335();
         class_2338 var4 = bssjifcbliuubueddkh.bkctflqpmnptkckehdv(
            var1.field_1687,
            var2.method_71156(),
            new class_243(var3.x(), var3.y(), var3.z()),
            var1.field_1690.method_38521(),
            class_3726.method_16195(var1.field_1724)
         );
         if (var4 == null) {
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
               this,
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bssjifcbliuubueddkh("Aim at a visible block to add a waypoint")
            );
         } else {
            this.bsxubcxqdnuuobulofm(var4);
         }
      }
   }

   private void bsxubcxqdnuuobulofm(class_2338 var1) {
      bndngovepvzafusnezu.benumylyzzmtucdkghr var2 = this.scope();
      if (var2 != null && var1 != null) {
         int var3 = var1.method_10263();
         int var4 = var1.method_10264();
         int var5 = var1.method_10260();
         boolean var6 = this.bwxijxppfvdbiqososj();

         for (bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var8 : this.brrfswgehnjyvsidgjf()) {
            bndngovepvzafusnezu.bkctflqpmnptkckehdv var9 = var8.pin();
            if (var8.persistent() == var6 && var2.equals(var8.scope()) && var9.x() == var3 && var9.y() == var4 && var9.z() == var5) {
               this.btktsyzjpevueiiqpxe(var8);
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                  this,
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bvgzgwrclrwtmyyzdmz("Waypoint already exists here")
               );
               return;
            }
         }

         boolean var10 = this.bkctflqpmnptkckehdv(this.bufurxtobovjmmsizvo(), var3, var4, var5, var2.dimension());
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
            this,
            var10
               ? com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bvgzgwrclrwtmyyzdmz(this.byfdwthrpsuhuvafppd)
               : com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh(this.byfdwthrpsuhuvafppd)
         );
      } else {
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
            this,
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("Join a world before adding a waypoint")
         );
      }
   }

   private void btktsyzjpevueiiqpxe(bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var1) {
      this.bpxzxyryyxvwvqnsrqz = var1;
      this.bkbywhjeernwrivvvnq = System.nanoTime() + 6000000000L;
      if (!this.bxinoqzkznlxrsfwpll()) {
         this.setEnabled(true);
      }
   }

   public int bvzgyzjmcuzfmfsvxpr() {
      return this.btxiwhmrtxpvkpvyiqy.value();
   }

   public void bszckwcugsbsuzhekpq(int var1) {
      this.btxiwhmrtxpvkpvyiqy.bucoluonrhhcgfjnzzy(var1);
   }

   public boolean byjelzpbojcrbjcccwc(int var1) {
      return var1 != -1 && var1 == this.btxiwhmrtxpvkpvyiqy.value();
   }

   public boolean bygcbzhhqfasvdhrspw(int var1) {
      if (this.byjelzpbojcrbjcccwc(var1)
         && !this.bzasaihdbjxonxhsoky(var1)
         && com.bulletclient.client.module.bsxubcxqdnuuobulofm.bppcmjrmxvophcgjrur(var1)
         && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()) {
         class_310 var2 = class_310.method_1551();
         if (var2.field_1755 == null && var2.field_1724 != null && var2.field_1687 != null && var2.method_1569() && !var2.method_1493()) {
            this.batqmzqcbmuzfjtbnmu(var2);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onTick(bzkstwxwvmfnbzwwxya var1) {
      class_310 var2 = class_310.method_1551();
      bndngovepvzafusnezu.benumylyzzmtucdkghr var3 = this.scope();
      if (var3 != null && var2.field_1724 != null) {
         if (++this.byvdscgpsajwlqwbmry >= 20) {
            this.byvdscgpsajwlqwbmry = 0;
            this.btzynjtrztptxqdxcdo();
         }

         boolean var4 = var2.field_1724.method_29504();
         if (var4 && !this.bnugayxdmraxexqdpoh && this.bogseelnkinvlilfomw.bmwcsftxhkayxvxszyk()) {
            bndngovepvzafusnezu.bkctflqpmnptkckehdv var5 = new bndngovepvzafusnezu.bkctflqpmnptkckehdv(
               var2.field_1724.method_31477(),
               var2.field_1724.method_31478(),
               var2.field_1724.method_31479(),
               "Death " + LocalTime.now().format(bqyjloykbbcjodhwipf),
               Math.max(0L, System.currentTimeMillis())
            );
            boolean var6 = this.bkorconfpjkjvhhvzwi()
               .bkctflqpmnptkckehdv(var3, var5, this.bwxijxppfvdbiqososj(), this.bwovtzpbrsxuwycxmfp.bgchnprwtirmjdwzuhn());
            this.bhhtlwtwkeuklpczgam = null;
            if (!var6) {
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                  this,
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                     .bssjifcbliuubueddkh(this.bkorconfpjkjvhhvzwi().bjszblmzmulbxoczrns())
               );
            }
         }

         this.bnugayxdmraxexqdpoh = var4;
      } else {
         this.bnugayxdmraxexqdpoh = false;
      }
   }

   private List<brtrqdjaojhkiehriqq.benumylyzzmtucdkghr> bytimnvlaavncqdpmdv() {
      if (this.scope() == null) {
         return List.of();
      } else if (this.bhhtlwtwkeuklpczgam != null) {
         return this.bhhtlwtwkeuklpczgam;
      } else {
         ArrayList var1 = new ArrayList();

         for (bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var3 : this.brrfswgehnjyvsidgjf()) {
            bndngovepvzafusnezu.bkctflqpmnptkckehdv var4 = var3.pin();
            class_5321 var5 = class_5321.method_29179(class_7924.field_41223, class_2960.method_60654(var3.scope().dimension()));
            var1.add(
               new brtrqdjaojhkiehriqq.benumylyzzmtucdkghr(
                  var4.label(), var4.x(), var4.y(), var4.z(), var5, bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv(var4), var3
               )
            );
         }

         this.bhhtlwtwkeuklpczgam = List.copyOf(var1);
         return this.bhhtlwtwkeuklpczgam;
      }
   }

   private List<brtrqdjaojhkiehriqq.benumylyzzmtucdkghr> boorjxxdnozvezwwcah() {
      class_310 var1 = class_310.method_1551();
      if (this.buqegusfhdrohahxtua.bmwcsftxhkayxvxszyk() && var1.field_1687 != null) {
         long var2 = System.nanoTime();
         if (this.budssjecsqamqsqczhh == var1.field_1687 && var2 - this.bwynslzddyzdxspldtl < 0L) {
            return this.bdrebluevybfffespqj;
         } else {
            List var4 = bcyeaqzclempixplgps.btxlipnyfdzbosbhnxn();
            ArrayList var5 = new ArrayList(var4.size());

            for (bcyeaqzclempixplgps.benumylyzzmtucdkghr var7 : var4) {
               var5.add(
                  new brtrqdjaojhkiehriqq.benumylyzzmtucdkghr(
                     var7.name() + " · " + var7.author(), var7.x(), var7.y(), var7.z(), var1.field_1687.method_27983(), false, null
                  )
               );
            }

            this.bdrebluevybfffespqj = List.copyOf(var5);
            this.budssjecsqamqsqczhh = var1.field_1687;
            this.bwynslzddyzdxspldtl = var2 + 50000000L;
            return this.bdrebluevybfffespqj;
         }
      } else {
         return List.of();
      }
   }

   public static void benumylyzzmtucdkghr(class_332 var0) {
      brtrqdjaojhkiehriqq var1 = bfxwwnaoabrmcjrawdw;
      if (var1 != null && !var1.blnkycjhotsdbmeggss()) {
         List var2 = var1.boorjxxdnozvezwwcah();
         if (!var2.isEmpty()) {
            var1.bkctflqpmnptkckehdv(var0, List.of(), var2);
         }
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onRender2D(com.bulletclient.client.compat.anubis.event.impl.btewvctgzwuxdhjclwb var1) {
      this.bkctflqpmnptkckehdv(var1.becwcijvkntprarvpxs, this.bytimnvlaavncqdpmdv(), this.boorjxxdnozvezwwcah());
   }

   public static void bkctflqpmnptkckehdv(WorldRenderContext var0, class_4604 var1) {
      brtrqdjaojhkiehriqq var2 = bfxwwnaoabrmcjrawdw;
      if (var2 != null && var2.blnkycjhotsdbmeggss() && var2.btoaouktnpbxtjiradu.bmwcsftxhkayxvxszyk()) {
         var2.benumylyzzmtucdkghr(var0, var1);
      }
   }

   private void benumylyzzmtucdkghr(WorldRenderContext var1, class_4604 var2) {
      class_310 var3 = class_310.method_1551();
      if (var3.field_1687 != null && var3.field_1724 != null && !var3.field_1690.field_1842) {
         class_4184 var4 = var3.field_1773.method_19418();
         if (var4 != null && var4.method_19332()) {
            class_4587 var5 = var1.matrices();
            class_4597 var6 = var1.consumers();
            if (var5 != null && var6 != null) {
               List var7 = this.bkctflqpmnptkckehdv(
                  this.bytimnvlaavncqdpmdv(), this.boorjxxdnozvezwwcah(), var3.field_1687.method_27983(), var4.method_71156(), true
               );
               if (!var7.isEmpty()) {
                  var7.sort(bnaitjurctymebcgwlt);
                  int var8 = 0;

                  for (brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var10 : var7) {
                     bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv var11 = bhchzcpptyvoksmewkr.bfxqezogxjgsojjjzvw(var10.distance());
                     if (var2 == null || var2.method_23093(bkctflqpmnptkckehdv(var10.at(), var11))) {
                        class_2338 var12 = class_2338.method_49638(var10.at()).method_10074();
                        float var13 = var3.field_1687.method_8320(var12).method_26206(var3.field_1687, var12, class_2350.field_11036)
                           ? var11.groundRadius()
                           : 0.0F;
                        bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                           var5,
                           var6,
                           var10.at(),
                           var11.height(),
                           var11.halfWidth(),
                           var13,
                           bfxqezogxjgsojjjzvw(this.bkctflqpmnptkckehdv(var10.point()), var10.alpha())
                        );
                        if (++var8 >= 8) {
                           break;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static class_238 bkctflqpmnptkckehdv(class_243 var0, bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv var1) {
      double var2 = Math.max(var1.halfWidth(), var1.groundRadius());
      return new class_238(
         var0.field_1352 - var2, var0.field_1351, var0.field_1350 - var2, var0.field_1352 + var2, var0.field_1351 + var1.height(), var0.field_1350 + var2
      );
   }

   private void bkctflqpmnptkckehdv(class_332 var1, List<brtrqdjaojhkiehriqq.benumylyzzmtucdkghr> var2, List<brtrqdjaojhkiehriqq.benumylyzzmtucdkghr> var3) {
      class_310 var4 = class_310.method_1551();
      if (var4.field_1687 != null && var4.field_1724 != null && !var4.field_1690.field_1842) {
         class_4184 var5 = var4.field_1773.method_19418();
         if (var5 != null && var5.method_19332()) {
            class_243 var6 = var5.method_71156();
            List var7 = this.bkctflqpmnptkckehdv(var2, var3, var4.field_1687.method_27983(), var6, false);
            if (!var7.isEmpty()) {
               var7.sort(bnaitjurctymebcgwlt);
               int var8 = var1.method_51421();
               int var9 = var1.method_51443();
               class_327 var10 = bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv(9.0F, Math.max(2.0F, var4.method_22683().method_4495()), var4.field_1772);
               int var11 = Math.min(32, var7.size());
               ArrayList var12 = new ArrayList(var11);
               ArrayList var13 = new ArrayList(var11);
               ArrayList var14 = new ArrayList(var11);

               for (int var15 = 0; var15 < var11; var15++) {
                  brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var16 = this.bkctflqpmnptkckehdv(
                     var4, var5, var6, (brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw)var7.get(var15), var10, var8, var9
                  );
                  var12.add(var16);
                  var13.add(var16.bounds());
                  com.bulletclient.client.compat.anubis.gui.bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr var17 = var16.bounds();
                  float var18 = (float)Math.min(48.0, 2200.0 / Math.max(1.0, var16.shown().distance() + 16.0));
                  var14.add(
                     new com.bulletclient.client.compat.anubis.gui.bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr(
                        var17.left(), var17.top() - var18, var17.right(), var17.bottom()
                     )
                  );
               }

               boolean[] var19 = com.bulletclient.client.compat.anubis.gui.bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(var13, var14, var8 * 0.5F, var9 * 0.5F);
               int var20 = 0;

               for (int var21 = 0; var21 < var11; var21++) {
                  if (var19[var21]) {
                     if (++var20 > 16) {
                        var19[var21] = false;
                     }
                  }
               }

               for (int var22 = var11 - 1; var22 >= 0; var22--) {
                  if (var19[var22]) {
                     this.bkctflqpmnptkckehdv(var1, var10, (brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv)var12.get(var22));
                  }
               }
            }
         }
      }
   }

   private List<brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw> bkctflqpmnptkckehdv(
      List<brtrqdjaojhkiehriqq.benumylyzzmtucdkghr> var1,
      List<brtrqdjaojhkiehriqq.benumylyzzmtucdkghr> var2,
      class_5321<class_1937> var3,
      class_243 var4,
      boolean var5
   ) {
      boolean var6 = var1.isEmpty() || !this.bbommqicrrgcgiwqodo() || this.bwxijxppfvdbiqososj();
      boolean var7 = this.bogseelnkinvlilfomw.bmwcsftxhkayxvxszyk();
      if (this.bpxzxyryyxvwvqnsrqz != null && System.nanoTime() - this.bkbywhjeernwrivvvnq >= 0L) {
         this.bpxzxyryyxvwvqnsrqz = null;
      }

      float var8 = this.bzglranoehlkxfhcudg.bxnuxyapljbjsoudumb();
      float var9 = this.buppfnhwehxvcvpwlnx.bxnuxyapljbjsoudumb();
      ArrayList var10 = new ArrayList();

      for (brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var12 : var1) {
         if ((!var5 || var12.dimension().equals(var3)) && (var6 || !var12.local().persistent())) {
            boolean var13 = var12.local().equals(this.bpxzxyryyxvwvqnsrqz);
            if (var7 || !var12.death() || var13) {
               brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var14 = this.bkctflqpmnptkckehdv(var12, var3, var4, var9, var8, var13);
               if (var14 != null) {
                  var10.add(var14);
               }
            }
         }
      }

      for (brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var16 : var2) {
         if (!var5 || var16.dimension().equals(var3)) {
            brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var17 = this.bkctflqpmnptkckehdv(var16, var3, var4, var9, var8, false);
            if (var17 != null) {
               var10.add(var17);
            }
         }
      }

      return var10;
   }

   private brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(
      brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var1, class_5321<class_1937> var2, class_243 var3, float var4, float var5, boolean var6
   ) {
      double var7 = var1.x() + 0.5;
      double var9 = var1.z() + 0.5;
      boolean var11 = false;
      if (var1.dimension() != var2) {
         if (!this.blkiutnytucegmqumyt.bmwcsftxhkayxvxszyk()) {
            return null;
         }

         if (var1.dimension() == class_1937.field_25179 && var2 == class_1937.field_25180) {
            var7 /= 8.0;
            var9 /= 8.0;
         } else {
            if (var1.dimension() != class_1937.field_25180 || var2 != class_1937.field_25179) {
               return null;
            }

            var7 *= 8.0;
            var9 *= 8.0;
         }

         var11 = true;
      }

      class_243 var12 = new class_243(var7, var11 ? var3.field_1351 : var1.y() + 0.015, var9);
      double var13 = var12.method_1022(var3);
      if (var5 > 0.0F && var13 > var5) {
         return null;
      } else {
         float var15 = com.bulletclient.client.compat.anubis.gui.bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(var13, var4, var6);
         return var15 > 0.02F ? new brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw(var1, var12, var13, var11, var15) : null;
      }
   }

   private brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      class_310 var1, class_4184 var2, class_243 var3, brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var4, class_327 var5, int var6, int var7
   ) {
      class_243 var8 = var4.at().method_1020(var3);
      boolean var9 = bkctflqpmnptkckehdv(var8, var2.method_19335()) > 0.05;
      float var10 = Float.NaN;
      float var11 = Float.NaN;
      if (var9) {
         class_243 var12 = var4.distance() > 64.0 ? var3.method_1019(var8.method_1021(64.0 / var4.distance())) : var4.at();
         class_243 var13 = var1.field_1773.method_70778(var12);
         var10 = (float)((var13.field_1352 + 1.0) * var6 * 0.5);
         var11 = (float)((1.0 - var13.field_1351) * var7 * 0.5);
      }

      if (!Float.isFinite(var10) || !Float.isFinite(var11)) {
         com.bulletclient.client.compat.anubis.gui.bqvfnbleutdmpguxhqn.bvvjsfohvxmiundfxqx var23 = com.bulletclient.client.compat.anubis.gui.bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
            bkctflqpmnptkckehdv(var8, var2.method_35689()), bkctflqpmnptkckehdv(var8, var2.method_19336()), var6, var7
         );
         var10 = var23.x();
         var11 = var23.y();
         var9 = false;
      }

      brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var24 = var4.point();
      String var25 = var5.method_1727(var24.name()) <= 148 ? var24.name() : var5.method_27523(var24.name(), 140) + "…";
      String var14 = this.bmuldcubxcgraziidor.bmwcsftxhkayxvxszyk() ? brtrqdjaojhkiehriqq(var4.distance()) : null;
      if (var4.converted()) {
         String var15 = benumylyzzmtucdkghr(var24.dimension());
         var14 = var14 == null ? var15 : var14 + "  ·  " + var15;
      }

      float var26 = var10 - var6 * 0.5F;
      float var16 = var11 - var7 * 0.5F;
      boolean var17 = var9 && var10 >= 0.0F && var10 <= var6 && var11 >= 0.0F && var11 <= var7;
      String var18 = !this.bityksshptkwuqrmxhu.bmwcsftxhkayxvxszyk() || !var17 || !(var4.distance() <= 24.0) && !(var26 * var26 + var16 * var16 <= 1600.0F)
         ? null
         : var24.x() + " " + var24.y() + " " + var24.z();
      byte var19 = 8;
      com.bulletclient.client.compat.anubis.gui.bqvfnbleutdmpguxhqn.bfxqezogxjgsojjjzvw var20 = com.bulletclient.client.compat.anubis.gui.bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr(
         var5.method_1727(var25) + var19, var14 == null ? -1 : var5.method_1727(var14) + var19, var18 == null ? -1 : var5.method_1727(var18) + var19
      );
      float var21 = com.bulletclient.client.compat.anubis.gui.bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
         var4.distance(), this.bpbnevvdzfiycsxdwmf.bxnuxyapljbjsoudumb(), var6, var7, var20
      );
      com.bulletclient.client.compat.anubis.gui.bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var22 = com.bulletclient.client.compat.anubis.gui.bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(
         var10, var11, var9, var6, var7, var20, var21
      );
      return new brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(
         var4, var25, var14, var18, var20, var22, var21, com.bulletclient.client.compat.anubis.gui.bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv(var22, var20, var21)
      );
   }

   private void bkctflqpmnptkckehdv(class_332 var1, class_327 var2, brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var3) {
      brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var4 = var3.shown();
      brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var5 = var4.point();
      float var6 = var4.alpha();
      com.bulletclient.client.compat.anubis.gui.bqvfnbleutdmpguxhqn.bfxqezogxjgsojjjzvw var7 = var3.label();
      com.bulletclient.client.compat.anubis.gui.bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv var8 = var3.anchor();
      float var9 = var3.zoom();
      Matrix3x2fStack var10 = var1.method_51448();
      var10.pushMatrix();

      try {
         var10.translate(var8.x(), var8.y());
         var10.scale(var9, var9);
         if (var8.edge()) {
            var10.pushMatrix();

            try {
               var10.rotate(var8.direction());
               int var11 = bfxqezogxjgsojjjzvw(this.bkctflqpmnptkckehdv(var5), var6);

               for (int var12 = 0; var12 < 4; var12++) {
                  var1.method_25294(4 + var12, -4 + var12, 5 + var12, 5 - var12, var11);
               }
            } finally {
               var10.popMatrix();
            }
         }

         int var21 = -var7.width() / 2;
         byte var22 = 2;
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var21, var22, var7.width(), var7.bottom() - var22, 3, bfxqezogxjgsojjjzvw(-435483116, var6 * 0.94F));
         int var13 = var21 + 8;
         bkctflqpmnptkckehdv(var1, var2, var3.title(), var13, var22, bfxqezogxjgsojjjzvw(bvkwmhzeisgjkjysjrl.bncrmdplrtlckzatdao(), var6));
         if (var3.detail() != null) {
            var22 += 11;
            bkctflqpmnptkckehdv(var1, var2, var3.detail(), var13, var22, bfxqezogxjgsojjjzvw(this.bkctflqpmnptkckehdv(var5), var6 * 0.86F));
         }

         if (var3.coords() != null) {
            bkctflqpmnptkckehdv(var1, var2, var3.coords(), var13, var22 + 11, bfxqezogxjgsojjjzvw(bvkwmhzeisgjkjysjrl.bxryywwofbdhwcudvqo(), var6));
         }
      } finally {
         var10.popMatrix();
      }
   }

   private static double bkctflqpmnptkckehdv(class_243 var0, Vector3fc var1) {
      return var0.field_1352 * var1.x() + var0.field_1351 * var1.y() + var0.field_1350 * var1.z();
   }

   private int bkctflqpmnptkckehdv(brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var1) {
      return this.btewvctgzwuxdhjclwb(var1.death());
   }

   public int btewvctgzwuxdhjclwb(boolean var1) {
      if (this.bfnrlsvzumdotbqbusq.bzasaihdbjxonxhsoky("Theme")) {
         return var1 ? bxlrbwggitbjmynjyzm.bnungskndhxbughpxnk() : bxlrbwggitbjmynjyzm.accent();
      } else {
         return var1 ? this.baxdhoxeeulpdilmjtf.bvvnfqgeosrpuksupcb() : this.bwjbdppjxfqtkveswod.bvvnfqgeosrpuksupcb();
      }
   }

   private static void bkctflqpmnptkckehdv(class_332 var0, class_327 var1, String var2, int var3, int var4, int var5) {
      bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var0, var1, var2, var3, bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1, var4, 11), var5);
   }

   private static int bfxqezogxjgsojjjzvw(int var0, float var1) {
      return Math.round((var0 >>> 24) * Math.max(0.0F, Math.min(1.0F, var1))) << 24 | var0 & 16777215;
   }

   private static String brtrqdjaojhkiehriqq(double var0) {
      if (var0 >= 1000.0) {
         return bqvfnbleutdmpguxhqn(var0 / 1000.0) + " km";
      } else {
         return var0 < 100.0 ? bqvfnbleutdmpguxhqn(var0) + " m" : Math.round(var0) + " m";
      }
   }

   private static String bqvfnbleutdmpguxhqn(double var0) {
      long var2 = Math.round(var0 * 10.0);
      return var2 / 10L + "." + var2 % 10L;
   }

   private static String benumylyzzmtucdkghr(class_5321<class_1937> var0) {
      return var0 == class_1937.field_25180 ? "Nether" : (var0 == class_1937.field_25181 ? "End" : "Overworld");
   }

   private record benumylyzzmtucdkghr(
      String name, int x, int y, int z, class_5321<class_1937> dimension, boolean death, bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv local
   ) {
   }

   private record bfxqezogxjgsojjjzvw(brtrqdjaojhkiehriqq.benumylyzzmtucdkghr point, class_243 at, double distance, boolean converted, float alpha) {
   }

   private record bkctflqpmnptkckehdv(
      brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw shown,
      String title,
      String detail,
      String coords,
      com.bulletclient.client.compat.anubis.gui.bqvfnbleutdmpguxhqn.bfxqezogxjgsojjjzvw label,
      com.bulletclient.client.compat.anubis.gui.bqvfnbleutdmpguxhqn.bkctflqpmnptkckehdv anchor,
      float zoom,
      com.bulletclient.client.compat.anubis.gui.bqvfnbleutdmpguxhqn.benumylyzzmtucdkghr bounds
   ) {
   }
}
