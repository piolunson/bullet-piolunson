package com.bulletclient.client.util;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.BiFunction;

public final class bblkobqyldmotsdsxjm {
   private bblkobqyldmotsdsxjm() {
   }

   public static bjsrnjlsuiuzuawrjxu.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      bjsrnjlsuiuzuawrjxu.bkctflqpmnptkckehdv var0, int var1, BiFunction<String, Integer, String> var2
   ) {
      int var3 = Math.floorMod(var1, 4);
      if (var3 == 0) {
         return var0;
      } else {
         HashMap var4 = new HashMap();
         ArrayList var5 = new ArrayList(var0.plan().cells().size());

         for (bngkmnybykltjerwmep.bkctflqpmnptkckehdv var7 : var0.plan().cells()) {
            String var8 = (String)var4.computeIfAbsent(var7.state(), var2x -> (String)var2.apply(var2x, var3));
            var5.add(
               new bngkmnybykltjerwmep.bkctflqpmnptkckehdv(
                  buugagngkenshvqmngx.bpzotoruksazpirqayu(var7.x(), var7.z(), var3),
                  var7.y(),
                  buugagngkenshvqmngx.bucoluonrhhcgfjnzzy(var7.x(), var7.z(), var3),
                  var8
               )
            );
         }

         bngkmnybykltjerwmep var14 = new bngkmnybykltjerwmep(var5, var0.plan().description());
         bekhfizzszzowbgsven var15 = var0.survival();
         if (var15 != null) {
            ArrayList var16 = new ArrayList();

            for (bekhfizzszzowbgsven.benumylyzzmtucdkghr var10 : var15.containers()) {
               var16.add(
                  new bekhfizzszzowbgsven.benumylyzzmtucdkghr(bkctflqpmnptkckehdv(var10.position(), var3), var10.kind(), var10.contents(), var10.disabled())
               );
            }

            ArrayList var17 = new ArrayList();

            for (bekhfizzszzowbgsven.bkctflqpmnptkckehdv var11 : var15.carts()) {
               var17.add(
                  new bekhfizzszzowbgsven.bkctflqpmnptkckehdv(
                     bkctflqpmnptkckehdv(var11.position(), var3),
                     buugagngkenshvqmngx.benumylyzzmtucdkghr(var11.x(), var11.z(), var3),
                     var11.y(),
                     buugagngkenshvqmngx.bfxqezogxjgsojjjzvw(var11.x(), var11.z(), var3),
                     var11.contents(),
                     var11.sandCover()
                  )
               );
            }

            ArrayList var19 = new ArrayList();

            for (bekhfizzszzowbgsven.bgwhwihbukxgcmfkmlw var12 : var15.water()) {
               var19.add(new bekhfizzszzowbgsven.bgwhwihbukxgcmfkmlw(bkctflqpmnptkckehdv(var12.position(), var3), var12.kind()));
            }

            var15 = new bekhfizzszzowbgsven(var14, var16, var17, var19, var15.materials(), var15.unsupported());
            if (var15.supported()) {
               try {
                  new bkgwuqebbzuwlhwckma(var15);
               } catch (IOException var13) {
                  throw new IllegalArgumentException("Rotated schematic cannot be scheduled: " + var13.getMessage(), var13);
               }
            }
         }

         return new bjsrnjlsuiuzuawrjxu.bkctflqpmnptkckehdv(var14, var0.name(), var0.materials(), var0.manualSteps(), var15);
      }
   }

   private static bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx var0, int var1) {
      return new bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx(
         buugagngkenshvqmngx.bpzotoruksazpirqayu(var0.x(), var0.z(), var1), var0.y(), buugagngkenshvqmngx.bucoluonrhhcgfjnzzy(var0.x(), var0.z(), var1)
      );
   }
}
