package com.bulletclient.client.compat.anubis.util;

import com.bulletclient.client.util.bndngovepvzafusnezu;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

public final class bobwzwehhhdsnmvhjhg {
   private static final Pattern buumwhulkuevzvybuto = Pattern.compile("Death \\d{2}:\\d{2}");
   private final Path bjbfqhshbqlvdlvvusl;
   private bndngovepvzafusnezu bbfokwozuipleybboqy;
   private final Map<bndngovepvzafusnezu.benumylyzzmtucdkghr, List<bndngovepvzafusnezu.bkctflqpmnptkckehdv>> bndfncoypfrxebrbwvm = new LinkedHashMap();
   private String blixfxrsmmxtnmlyqdc = "";

   public bobwzwehhhdsnmvhjhg(Path var1) {
      this.bjbfqhshbqlvdlvvusl = var1.toAbsolutePath().normalize();
   }

   private bndngovepvzafusnezu bjvoniwwlmsgwheisag() {
      if (this.bbfokwozuipleybboqy == null) {
         this.bbfokwozuipleybboqy = new bndngovepvzafusnezu(this.bjbfqhshbqlvdlvvusl);
      }

      return this.bbfokwozuipleybboqy;
   }

   public String bjszblmzmulbxoczrns() {
      return this.blixfxrsmmxtnmlyqdc;
   }

   public boolean bsjkwhcsboophojdsub() {
      boolean var1 = this.bjvoniwwlmsgwheisag().bnefrfcpjhlhtcszefs();
      this.blixfxrsmmxtnmlyqdc = var1 ? "" : this.bjvoniwwlmsgwheisag().bjszblmzmulbxoczrns();
      return var1;
   }

   public List<bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv> bqfdzjdbqrgtldncdbv(String var1) {
      List var2 = this.bxdqzobyltkxlokvcvp(this.bjvoniwwlmsgwheisag().blsagclgmzaezhezdfp(var1));
      this.bndfncoypfrxebrbwvm.forEach((var2x, var3) -> {
         if (var2x.server().equals(var1)) {
            for (bndngovepvzafusnezu.bkctflqpmnptkckehdv var5 : var3) {
               var2.add(new bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv(var2x, var5, false));
            }
         }
      });
      return List.copyOf(var2);
   }

   public List<bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv> bdpykvmljmmlycimotc() {
      return List.copyOf(this.bxdqzobyltkxlokvcvp(this.bjvoniwwlmsgwheisag().bfmwopwbmlfbwoxmdjm()));
   }

   private List<bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv> bxdqzobyltkxlokvcvp(List<bndngovepvzafusnezu.benumylyzzmtucdkghr> var1) {
      ArrayList var2 = new ArrayList();

      for (bndngovepvzafusnezu.benumylyzzmtucdkghr var4 : var1) {
         for (bndngovepvzafusnezu.bkctflqpmnptkckehdv var6 : this.bjvoniwwlmsgwheisag().benumylyzzmtucdkghr(var4)) {
            var2.add(new bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv(var4, var6, true));
         }
      }

      return var2;
   }

   public boolean bkctflqpmnptkckehdv(bndngovepvzafusnezu.benumylyzzmtucdkghr var1, bndngovepvzafusnezu.bkctflqpmnptkckehdv var2, boolean var3) {
      Objects.requireNonNull(var1);
      Objects.requireNonNull(var2);
      if (var3) {
         if (bkctflqpmnptkckehdv(this.bjvoniwwlmsgwheisag().benumylyzzmtucdkghr(var1), var2) != null) {
            this.blixfxrsmmxtnmlyqdc = "This private position is already saved; select it to rename";
            return false;
         } else {
            boolean var5 = this.bjvoniwwlmsgwheisag().bkctflqpmnptkckehdv(var1, var2);
            this.blixfxrsmmxtnmlyqdc = var5 ? "" : this.bjvoniwwlmsgwheisag().bjszblmzmulbxoczrns();
            return var5;
         }
      } else if (!this.bndfncoypfrxebrbwvm.containsKey(var1) && this.bndfncoypfrxebrbwvm.size() >= 32) {
         this.blixfxrsmmxtnmlyqdc = "Session waypoint world limit reached";
         return false;
      } else {
         ArrayList var4 = new ArrayList((Collection)this.bndfncoypfrxebrbwvm.getOrDefault(var1, List.of()));
         if (bkctflqpmnptkckehdv(var4, var2) != null) {
            this.blixfxrsmmxtnmlyqdc = "This session position is already saved; select it to rename";
            return false;
         } else if (var4.size() >= 128) {
            this.blixfxrsmmxtnmlyqdc = "Session waypoint limit reached";
            return false;
         } else {
            var4.add(var2);
            this.bndfncoypfrxebrbwvm.put(var1, List.copyOf(var4));
            this.blixfxrsmmxtnmlyqdc = "";
            return true;
         }
      }
   }

   public boolean benumylyzzmtucdkghr(bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var1, String var2) {
      if (var1.persistent()) {
         boolean var8 = this.bjvoniwwlmsgwheisag().bkctflqpmnptkckehdv(var1.scope(), var1.pin(), var2);
         this.blixfxrsmmxtnmlyqdc = var8 ? "" : this.bjvoniwwlmsgwheisag().bjszblmzmulbxoczrns();
         return var8;
      } else {
         try {
            bndngovepvzafusnezu.bkctflqpmnptkckehdv var3 = var1.pin();
            bndngovepvzafusnezu.bkctflqpmnptkckehdv var4 = new bndngovepvzafusnezu.bkctflqpmnptkckehdv(var3.x(), var3.y(), var3.z(), var2, var3.created());
            ArrayList var5 = new ArrayList((Collection)this.bndfncoypfrxebrbwvm.getOrDefault(var1.scope(), List.of()));
            int var6 = var5.indexOf(var3);
            if (var6 < 0) {
               this.blixfxrsmmxtnmlyqdc = "Session point changed; refresh the book";
               return false;
            } else {
               var5.set(var6, var4);
               this.bndfncoypfrxebrbwvm.put(var1.scope(), List.copyOf(var5));
               this.blixfxrsmmxtnmlyqdc = "";
               return true;
            }
         } catch (IllegalArgumentException var7) {
            this.blixfxrsmmxtnmlyqdc = "Use a name of 1 to 48 characters without formatting or control characters";
            return false;
         }
      }
   }

   public boolean btewvctgzwuxdhjclwb(bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var1) {
      if (var1.persistent()) {
         boolean var3 = this.bjvoniwwlmsgwheisag().bfxqezogxjgsojjjzvw(var1.scope(), var1.pin());
         this.blixfxrsmmxtnmlyqdc = var3 ? "" : this.bjvoniwwlmsgwheisag().bjszblmzmulbxoczrns();
         return var3;
      } else {
         ArrayList var2 = new ArrayList((Collection)this.bndfncoypfrxebrbwvm.getOrDefault(var1.scope(), List.of()));
         if (!var2.remove(var1.pin())) {
            this.blixfxrsmmxtnmlyqdc = "This session waypoint is no longer available";
            return false;
         } else {
            if (var2.isEmpty()) {
               this.bndfncoypfrxebrbwvm.remove(var1.scope());
            } else {
               this.bndfncoypfrxebrbwvm.put(var1.scope(), List.copyOf(var2));
            }

            this.blixfxrsmmxtnmlyqdc = "";
            return true;
         }
      }
   }

   public boolean bdyoawrbljahdmcyqqi(bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv var1) {
      if (var1.persistent()) {
         return true;
      } else if (!((List)this.bndfncoypfrxebrbwvm.getOrDefault(var1.scope(), List.of())).contains(var1.pin())) {
         this.blixfxrsmmxtnmlyqdc = "This session point expired; refresh the book";
         return false;
      } else {
         return !this.bkctflqpmnptkckehdv(var1.scope(), var1.pin(), true) ? false : this.btewvctgzwuxdhjclwb(var1);
      }
   }

   public boolean bkctflqpmnptkckehdv(bndngovepvzafusnezu.benumylyzzmtucdkghr var1, bndngovepvzafusnezu.bkctflqpmnptkckehdv var2, boolean var3, int var4) {
      if (!this.bkctflqpmnptkckehdv(var1, var2, var3)) {
         return false;
      } else {
         List var5 = this.bqfdzjdbqrgtldncdbv(var1.server())
            .stream()
            .filter(var0 -> bkctflqpmnptkckehdv(var0.pin()))
            .sorted(Comparator.comparingLong(var0 -> var0.pin().created()))
            .toList();
         int var6 = Math.max(0, var5.size() - Math.max(1, var4));

         for (int var7 = 0; var7 < var6; var7++) {
            if (!this.btewvctgzwuxdhjclwb((bobwzwehhhdsnmvhjhg.bkctflqpmnptkckehdv)var5.get(var7))) {
               return false;
            }
         }

         return true;
      }
   }

   public static boolean bkctflqpmnptkckehdv(bndngovepvzafusnezu.bkctflqpmnptkckehdv var0) {
      return buumwhulkuevzvybuto.matcher(var0.label()).matches();
   }

   public void btewvctgzwuxdhjclwb() {
      this.bndfncoypfrxebrbwvm.clear();
      this.bbfokwozuipleybboqy = null;
      this.blixfxrsmmxtnmlyqdc = "";
   }

   private static bndngovepvzafusnezu.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      List<bndngovepvzafusnezu.bkctflqpmnptkckehdv> var0, bndngovepvzafusnezu.bkctflqpmnptkckehdv var1
   ) {
      for (bndngovepvzafusnezu.bkctflqpmnptkckehdv var3 : var0) {
         if (var3.x() == var1.x() && var3.y() == var1.y() && var3.z() == var1.z()) {
            return var3;
         }
      }

      return null;
   }

   public record bkctflqpmnptkckehdv(bndngovepvzafusnezu.benumylyzzmtucdkghr scope, bndngovepvzafusnezu.bkctflqpmnptkckehdv pin, boolean persistent) {
   }
}
