package com.bulletclient.client.util;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public final class bkgwuqebbzuwlhwckma {
   private static final int[][] bqfilidwwrlczrnhqvb = new int[][]{{1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1}, {0, -1, 0}};
   private final bekhfizzszzowbgsven bqlvtuonitsvvkgqovx;
   private final Map<bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx, String> bjgarbhwfxqysxpiktq;
   private final List<bkgwuqebbzuwlhwckma.bvvjsfohvxmiundfxqx> bvllshlzyuxthucbukq;
   private final List<bkgwuqebbzuwlhwckma.bkctflqpmnptkckehdv> bpvxxwynmxumkepptrf;

   public bkgwuqebbzuwlhwckma(bekhfizzszzowbgsven var1) throws IOException {
      if (!var1.supported()) {
         throw new IOException(String.join("; ", var1.unsupported()));
      } else {
         this.bqlvtuonitsvvkgqovx = var1;
         HashMap var2 = new HashMap();

         for (bngkmnybykltjerwmep.bkctflqpmnptkckehdv var4 : var1.geometry().cells()) {
            var2.put(new bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx(var4.x(), var4.y(), var4.z()), var4.state());
         }

         this.bjgarbhwfxqysxpiktq = Collections.unmodifiableMap(var2);
         this.bpvxxwynmxumkepptrf = bkctflqpmnptkckehdv(var1.containers(), this.bjgarbhwfxqysxpiktq);
         if ((long)this.bpvxxwynmxumkepptrf.size() * Math.max(1, this.bjgarbhwfxqysxpiktq.size()) <= 250000L && var1.carts().size() <= 128) {
            HashMap var18 = new HashMap();
            HashMap var19 = new HashMap();
            HashMap var5 = new HashMap();

            for (int var6 = 0; var6 < var1.carts().size(); var6++) {
               bekhfizzszzowbgsven.bkctflqpmnptkckehdv var7 = (bekhfizzszzowbgsven.bkctflqpmnptkckehdv)var1.carts().get(var6);
               var19.put(var7.position(), var6);
               if (var7.sandCover()) {
                  var18.put(var7.position(), btzynjtrztptxqdxcdo(var6));
               }
            }

            for (int var20 = 0; var20 < var1.water().size(); var20++) {
               var5.put(((bekhfizzszzowbgsven.bgwhwihbukxgcmfkmlw)var1.water().get(var20)).position(), var20);
            }

            for (Entry var23 : this.bjgarbhwfxqysxpiktq.entrySet()) {
               if (!bxlyeezbsydcuukqdck((String)var23.getValue())
                  && (
                     !var19.containsKey(var23.getKey())
                        || !((bekhfizzszzowbgsven.bkctflqpmnptkckehdv)var1.carts().get((Integer)var19.get(var23.getKey()))).sandCover()
                  )) {
                  bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx var8 = bagcqakzyzyuhkdqlkv((String)var23.getValue())
                     ? ((bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx)var23.getKey()).offset(0, -1, 0)
                     : (bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx)var23.getKey();
                  var18.put((bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx)var23.getKey(), benumylyzzmtucdkghr(var8));
               }
            }

            LinkedHashMap var22 = new LinkedHashMap();

            for (bngkmnybykltjerwmep.bkctflqpmnptkckehdv var28 : var1.geometry().cells()) {
               bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx var9 = new bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx(var28.x(), var28.y(), var28.z());
               if (!bxlyeezbsydcuukqdck(var28.state())
                  && !bagcqakzyzyuhkdqlkv(var28.state())
                  && (!var19.containsKey(var9) || !((bekhfizzszzowbgsven.bkctflqpmnptkckehdv)var1.carts().get((Integer)var19.get(var9))).sandCover())) {
                  boolean var10 = bisctjrvekexcwnromw(var28.state());
                  bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw var11 = new bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw(
                     benumylyzzmtucdkghr(var9),
                     var10 ? bkgwuqebbzuwlhwckma.benumylyzzmtucdkghr.ACTIVATE : bkgwuqebbzuwlhwckma.benumylyzzmtucdkghr.BLOCK,
                     var9,
                     var28.state(),
                     -1
                  );
                  Integer var12 = (Integer)var5.get(var9);
                  if (var12 != null
                     && ((bekhfizzszzowbgsven.bgwhwihbukxgcmfkmlw)var1.water().get(var12)).kind() == bekhfizzszzowbgsven.brtrqdjaojhkiehriqq.WATERLOGGED) {
                     var11.bdzydcreyvkkdbsjpnj(blqnxlzmljxnpwphjcs(var12));
                  }

                  if (bldjdlxieogqyxwrpra(var28.state())) {
                     var11.bdzydcreyvkkdbsjpnj((String)var18.get(var9.offset(0, -1, 0)));
                  }

                  if (bekhfizzszzowbgsven.blockId(var28.state()).endsWith("_wall_sign")
                     || bekhfizzszzowbgsven.blockId(var28.state()).equals("minecraft:redstone_wall_torch")) {
                     int[] var13 = bucehmglgsczgfdltwa(bekhfizzszzowbgsven.property(var28.state(), "facing"));
                     var11.bdzydcreyvkkdbsjpnj((String)var18.get(var9.offset(-var13[0], -var13[1], -var13[2])));
                  }

                  if (bafluthstrmsbqamxgj(var28.state())) {
                     Integer var61 = null;

                     for (int[] var17 : new int[][]{{0, -1, 0}, {1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1}, {0, 1, 0}}) {
                        var61 = (Integer)var5.get(var9.offset(var17[0], var17[1], var17[2]));
                        if (var61 != null) {
                           break;
                        }
                     }

                     if (var61 == null) {
                        throw new IOException("Live coral has no reproducible water supply at " + var9);
                     }

                     var11.bdzydcreyvkkdbsjpnj(
                        ((bekhfizzszzowbgsven.bgwhwihbukxgcmfkmlw)var1.water().get(var61)).kind() == bekhfizzszzowbgsven.brtrqdjaojhkiehriqq.WATERLOGGED
                           ? blqnxlzmljxnpwphjcs(var61)
                           : brrfswgehnjyvsidgjf(var61)
                     );
                  }

                  var22.put(var11.bmvqqsozzsuiadnvylb, var11);
               }
            }

            for (int var25 = 0; var25 < var1.carts().size(); var25++) {
               bekhfizzszzowbgsven.bkctflqpmnptkckehdv var29 = (bekhfizzszzowbgsven.bkctflqpmnptkckehdv)var1.carts().get(var25);
               bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw var33 = new bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw(
                  btzynjtrztptxqdxcdo(var25),
                  bkgwuqebbzuwlhwckma.benumylyzzmtucdkghr.CART_AND_SAND,
                  var29.position(),
                  (String)this.bjgarbhwfxqysxpiktq.getOrDefault(var29.position(), "minecraft:air"),
                  var25
               );
               var33.bdzydcreyvkkdbsjpnj((String)var18.get(var29.position().offset(0, -1, 0)));
               var22.put(var33.bmvqqsozzsuiadnvylb, var33);
               if (var29.sandCover()) {
                  bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw var39 = (bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw)var22.get(
                     var18.get(var29.position().offset(0, 1, 0))
                  );
                  if (var39 != null) {
                     var39.bdzydcreyvkkdbsjpnj(var33.bmvqqsozzsuiadnvylb);
                  }
               }
            }

            for (int var26 = 0; var26 < var1.water().size(); var26++) {
               bekhfizzszzowbgsven.bgwhwihbukxgcmfkmlw var30 = (bekhfizzszzowbgsven.bgwhwihbukxgcmfkmlw)var1.water().get(var26);
               bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw var34 = new bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw(
                  brrfswgehnjyvsidgjf(var26),
                  bkgwuqebbzuwlhwckma.benumylyzzmtucdkghr.WATER,
                  var30.position(),
                  (String)this.bjgarbhwfxqysxpiktq.get(var30.position()),
                  var26
               );
               if (var30.kind() != bekhfizzszzowbgsven.brtrqdjaojhkiehriqq.WATERLOGGED) {
                  for (int[] var63 : bqfilidwwrlczrnhqvb) {
                     bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx var68 = var30.position().offset(var63[0], var63[1], var63[2]);
                     String var72 = (String)this.bjgarbhwfxqysxpiktq.get(var68);
                     if (var72 != null
                        && !bafluthstrmsbqamxgj(var72)
                        && !bisctjrvekexcwnromw(var72)
                        && !bekhfizzszzowbgsven.property(var72, "waterlogged").equals("true")) {
                        var34.bdzydcreyvkkdbsjpnj((String)var18.get(var68));
                     }
                  }
               } else {
                  bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw var40 = new bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw(
                     blqnxlzmljxnpwphjcs(var26), bkgwuqebbzuwlhwckma.benumylyzzmtucdkghr.PREWET, var30.position(), "minecraft:water[level=0]", var26
                  );

                  for (int[] var67 : bqfilidwwrlczrnhqvb) {
                     bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx var71 = var30.position().offset(var67[0], var67[1], var67[2]);
                     String var73 = (String)this.bjgarbhwfxqysxpiktq.get(var71);
                     if (var73 != null
                        && !bafluthstrmsbqamxgj(var73)
                        && !bisctjrvekexcwnromw(var73)
                        && !bekhfizzszzowbgsven.property(var73, "waterlogged").equals("true")) {
                        var40.bdzydcreyvkkdbsjpnj((String)var18.get(var71));
                     }
                  }

                  var22.put(var40.bmvqqsozzsuiadnvylb, var40);
                  var34.bdzydcreyvkkdbsjpnj((String)var18.get(var30.position()));
               }

               if (var30.kind() == bekhfizzszzowbgsven.brtrqdjaojhkiehriqq.BUBBLE_COLUMN) {
                  Integer var42 = (Integer)var5.get(var30.position().offset(0, -1, 0));
                  if (var42 != null) {
                     var34.bdzydcreyvkkdbsjpnj(brrfswgehnjyvsidgjf(var42));
                  }
               }

               var22.put(var34.bmvqqsozzsuiadnvylb, var34);
            }

            LinkedHashSet var27 = new LinkedHashSet();

            for (bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw var35 : var22.values()) {
               if (var35.bqkxycyrikdzsocbxiu != bkgwuqebbzuwlhwckma.benumylyzzmtucdkghr.ACTIVATE) {
                  var27.add(var35.bmvqqsozzsuiadnvylb);
               }
            }

            HashMap var32 = new HashMap();

            for (int var36 = 0; var36 < this.bpvxxwynmxumkepptrf.size(); var36++) {
               for (bekhfizzszzowbgsven.benumylyzzmtucdkghr var50 : ((bkgwuqebbzuwlhwckma.bkctflqpmnptkckehdv)this.bpvxxwynmxumkepptrf.get(var36)).members()) {
                  var32.put(var50.position(), biszmqypuacoyxkfxkb(var36));
               }
            }

            for (int var37 = 0; var37 < this.bpvxxwynmxumkepptrf.size(); var37++) {
               bkgwuqebbzuwlhwckma.bkctflqpmnptkckehdv var44 = (bkgwuqebbzuwlhwckma.bkctflqpmnptkckehdv)this.bpvxxwynmxumkepptrf.get(var37);
               bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw var51 = new bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw(
                  biszmqypuacoyxkfxkb(var37), bkgwuqebbzuwlhwckma.benumylyzzmtucdkghr.CONTAINER, var44.position(), "", var37
               );
               var51.bazoceyamfbwuawdskg.addAll(var27);
               if (!var44.contents().isEmpty()) {
                  for (bekhfizzszzowbgsven.benumylyzzmtucdkghr var64 : var44.members()) {
                     if (var64.kind() == bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw.HOPPER) {
                        int[] var69 = bucehmglgsczgfdltwa(bekhfizzszzowbgsven.property((String)this.bjgarbhwfxqysxpiktq.get(var64.position()), "facing"));
                        var51.bdzydcreyvkkdbsjpnj((String)var32.get(var64.position().offset(var69[0], var69[1], var69[2])));
                     }

                     if (var64.kind() == bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw.CHEST) {
                        var51.bdzydcreyvkkdbsjpnj((String)var32.get(var64.position().offset(0, -1, 0)));
                     }
                  }
               }

               var51.bazoceyamfbwuawdskg.remove(var51.bmvqqsozzsuiadnvylb);
               var22.put(var51.bmvqqsozzsuiadnvylb, var51);
            }

            LinkedHashSet var38 = new LinkedHashSet();

            for (bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw var52 : var22.values()) {
               if (var52.bqkxycyrikdzsocbxiu != bkgwuqebbzuwlhwckma.benumylyzzmtucdkghr.ACTIVATE) {
                  var38.add(var52.bmvqqsozzsuiadnvylb);
               }
            }

            for (bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw var53 : var22.values()) {
               if (var53.bqkxycyrikdzsocbxiu == bkgwuqebbzuwlhwckma.benumylyzzmtucdkghr.ACTIVATE) {
                  var53.bazoceyamfbwuawdskg.addAll(var38);
               }
            }

            bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw var47 = new bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw(
               "verify", bkgwuqebbzuwlhwckma.benumylyzzmtucdkghr.VERIFY, new bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx(0, 0, 0), "", -1
            );
            var47.bazoceyamfbwuawdskg.addAll(var22.keySet());
            var22.put(var47.bmvqqsozzsuiadnvylb, var47);

            for (bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw var59 : var22.values()) {
               for (String var70 : var59.bazoceyamfbwuawdskg) {
                  if (!var22.containsKey(var70)) {
                     throw new IOException("Missing construction dependency " + var70);
                  }
               }
            }

            ArrayList var55 = new ArrayList();

            for (bkgwuqebbzuwlhwckma.bfxqezogxjgsojjjzvw var66 : var22.values()) {
               var55.add(
                  new bkgwuqebbzuwlhwckma.bvvjsfohvxmiundfxqx(
                     var66.bmvqqsozzsuiadnvylb,
                     var66.bqkxycyrikdzsocbxiu,
                     var66.bctthklygivcwetylyb,
                     var66.bozqjxngrfeojmcjkzk,
                     var66.bgzwlmouvugqmltcsqw,
                     var66.bazoceyamfbwuawdskg
                  )
               );
            }

            var55.sort(
               Comparator.comparingInt(var0 -> var0.position().y())
                  .thenComparingInt(var0 -> bkctflqpmnptkckehdv(var0.kind()))
                  .thenComparing(bkgwuqebbzuwlhwckma.bvvjsfohvxmiundfxqx::id)
            );
            this.bvllshlzyuxthucbukq = List.copyOf(var55);
            this.blgjpfqxnvloppxrcnh();
         } else {
            throw new IOException("Survival action graph is too complex; split this schematic into smaller builds");
         }
      }
   }

   public bekhfizzszzowbgsven bjkwdtvdtospucxqaol() {
      return this.bqlvtuonitsvvkgqovx;
   }

   public List<bkgwuqebbzuwlhwckma.bvvjsfohvxmiundfxqx> bbekixwyvnlgbdnhkoi() {
      return this.bvllshlzyuxthucbukq;
   }

   public List<bkgwuqebbzuwlhwckma.bkctflqpmnptkckehdv> containers() {
      return this.bpvxxwynmxumkepptrf;
   }

   public Map<bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx, String> bscltemywvgotemlctz() {
      return this.bjgarbhwfxqysxpiktq;
   }

   public List<bkgwuqebbzuwlhwckma.bvvjsfohvxmiundfxqx> brtrqdjaojhkiehriqq(Set<String> var1) {
      return this.bvllshlzyuxthucbukq.stream().filter(var1x -> var1x.ready(var1)).toList();
   }

   private void blgjpfqxnvloppxrcnh() throws IOException {
      HashSet var1 = new HashSet();

      while (var1.size() < this.bvllshlzyuxthucbukq.size()) {
         int var2 = var1.size();

         for (bkgwuqebbzuwlhwckma.bvvjsfohvxmiundfxqx var4 : this.bvllshlzyuxthucbukq) {
            if (var4.ready(var1)) {
               var1.add(var4.id());
            }
         }

         if (var2 == var1.size()) {
            throw new IOException(
               "Construction dependency cycle: "
                  + this.bvllshlzyuxthucbukq
                     .stream()
                     .filter(var1x -> var1x.kind() != bkgwuqebbzuwlhwckma.benumylyzzmtucdkghr.VERIFY && !var1.contains(var1x.id()))
                     .limit(8L)
                     .map(var1x -> var1x.id() + " <- " + var1x.dependencies().stream().filter(var1xx -> !var1.contains(var1xx)).limit(8L).toList())
                     .toList()
            );
         }
      }
   }

   private static List<bkgwuqebbzuwlhwckma.bkctflqpmnptkckehdv> bkctflqpmnptkckehdv(
      List<bekhfizzszzowbgsven.benumylyzzmtucdkghr> var0, Map<bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx, String> var1
   ) throws IOException {
      HashMap var2 = new HashMap();

      for (bekhfizzszzowbgsven.benumylyzzmtucdkghr var4 : var0) {
         var2.put(var4.position(), var4);
      }

      HashSet var18 = new HashSet();
      ArrayList var19 = new ArrayList();

      for (bekhfizzszzowbgsven.benumylyzzmtucdkghr var6 : var0) {
         if (var18.add(var6.position())) {
            ArrayList var7 = new ArrayList();
            var7.add(var6);
            String var8 = (String)var1.get(var6.position());
            String var9 = bekhfizzszzowbgsven.property(var8, "type");
            if (var6.kind() == bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw.CHEST && !var9.equals("single") && !var9.isEmpty()) {
               int[] var10 = bucehmglgsczgfdltwa(bekhfizzszzowbgsven.property(var8, "facing"));
               bekhfizzszzowbgsven.benumylyzzmtucdkghr var11 = null;

               for (int var15 : new int[]{-1, 1}) {
                  bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx var16 = var6.position().offset(var10[2] * var15, 0, -var10[0] * var15);
                  bekhfizzszzowbgsven.benumylyzzmtucdkghr var17 = (bekhfizzszzowbgsven.benumylyzzmtucdkghr)var2.get(var16);
                  if (var17 != null
                     && var17.kind() == bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw.CHEST
                     && bekhfizzszzowbgsven.property((String)var1.get(var16), "facing").equals(bekhfizzszzowbgsven.property(var8, "facing"))
                     && !bekhfizzszzowbgsven.property((String)var1.get(var16), "type").equals(var9)) {
                     var11 = var17;
                  }
               }

               if (var11 == null || !var18.add(var11.position())) {
                  throw new IOException("Invalid double-chest configuration");
               }

               var7.add(var11);
               var7.sort(Comparator.comparingInt(var1x -> bekhfizzszzowbgsven.property((String)var1.get(var1x.position()), "type").equals("right") ? 0 : 1));
            }

            LinkedHashMap var20 = new LinkedHashMap();

            for (int var21 = 0; var21 < var7.size(); var21++) {
               int var22 = var21 * var6.kind().slots;

               for (Entry var24 : ((bekhfizzszzowbgsven.benumylyzzmtucdkghr)var7.get(var21)).contents().entrySet()) {
                  var20.put(var22 + (Integer)var24.getKey(), (bekhfizzszzowbgsven.bsxubcxqdnuuobulofm)var24.getValue());
               }
            }

            var19.add(new bkgwuqebbzuwlhwckma.bkctflqpmnptkckehdv(var7, var20, var6.kind().slots * var7.size()));
         }
      }

      return List.copyOf(var19);
   }

   private static boolean bxlyeezbsydcuukqdck(String var0) {
      String var1 = bekhfizzszzowbgsven.blockId(var0);
      return var1.equals("minecraft:water") || var1.equals("minecraft:bubble_column");
   }

   private static boolean bagcqakzyzyuhkdqlkv(String var0) {
      return bekhfizzszzowbgsven.property(var0, "half").equals("upper");
   }

   private static boolean bafluthstrmsbqamxgj(String var0) {
      String var1 = bekhfizzszzowbgsven.blockId(var0);
      return var1.endsWith("_coral_block") && !var1.contains("dead_");
   }

   private static boolean bisctjrvekexcwnromw(String var0) {
      String var1 = bekhfizzszzowbgsven.blockId(var0);
      return var1.equals("minecraft:redstone_wire")
         || var1.equals("minecraft:redstone_wall_torch")
         || var1.equals("minecraft:redstone_torch")
         || var1.equals("minecraft:repeater");
   }

   private static boolean bldjdlxieogqyxwrpra(String var0) {
      String var1 = bekhfizzszzowbgsven.blockId(var0);
      return var1.equals("minecraft:cactus")
         || var1.equals("minecraft:sea_pickle")
         || var1.endsWith("rail")
         || var1.equals("minecraft:scaffolding")
         || var1.equals("minecraft:redstone_wire")
         || var1.equals("minecraft:repeater");
   }

   private static int bkctflqpmnptkckehdv(bkgwuqebbzuwlhwckma.benumylyzzmtucdkghr var0) {
      return switch (var0) {
         case BLOCK -> 2;
         case CART_AND_SAND -> 0;
         case PREWET, WATER -> 1;
         case CONTAINER -> 3;
         case ACTIVATE -> 4;
         case VERIFY -> 5;
      };
   }

   private static int[] bucehmglgsczgfdltwa(String var0) {
      return switch (var0) {
         case "north" -> new int[]{0, 0, -1};
         case "south" -> new int[]{0, 0, 1};
         case "west" -> new int[]{-1, 0, 0};
         case "east" -> new int[]{1, 0, 0};
         case "up" -> new int[]{0, 1, 0};
         default -> new int[]{0, -1, 0};
      };
   }

   private static String benumylyzzmtucdkghr(bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx var0) {
      return "block:" + var0.x() + "," + var0.y() + "," + var0.z();
   }

   private static String btzynjtrztptxqdxcdo(int var0) {
      return "cart:" + var0;
   }

   private static String brrfswgehnjyvsidgjf(int var0) {
      return "water:" + var0;
   }

   private static String blqnxlzmljxnpwphjcs(int var0) {
      return "prewet:" + var0;
   }

   private static String biszmqypuacoyxkfxkb(int var0) {
      return "container:" + var0;
   }

   public static enum benumylyzzmtucdkghr {
      BLOCK,
      CART_AND_SAND,
      PREWET,
      WATER,
      CONTAINER,
      ACTIVATE,
      VERIFY;
   }

   private static final class bfxqezogxjgsojjjzvw {
      final String bmvqqsozzsuiadnvylb;
      final bkgwuqebbzuwlhwckma.benumylyzzmtucdkghr bqkxycyrikdzsocbxiu;
      final bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx bctthklygivcwetylyb;
      final String bozqjxngrfeojmcjkzk;
      final int bgzwlmouvugqmltcsqw;
      final Set<String> bazoceyamfbwuawdskg = new LinkedHashSet();

      bfxqezogxjgsojjjzvw(String var1, bkgwuqebbzuwlhwckma.benumylyzzmtucdkghr var2, bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx var3, String var4, int var5) {
         this.bmvqqsozzsuiadnvylb = var1;
         this.bqkxycyrikdzsocbxiu = var2;
         this.bctthklygivcwetylyb = var3;
         this.bozqjxngrfeojmcjkzk = var4;
         this.bgzwlmouvugqmltcsqw = var5;
      }

      void bdzydcreyvkkdbsjpnj(String var1) {
         if (var1 != null && !var1.equals(this.bmvqqsozzsuiadnvylb)) {
            this.bazoceyamfbwuawdskg.add(var1);
         }
      }
   }

   public record bkctflqpmnptkckehdv(
      List<bekhfizzszzowbgsven.benumylyzzmtucdkghr> members, Map<Integer, bekhfizzszzowbgsven.bsxubcxqdnuuobulofm> contents, int inputSlots
   ) {
      public bkctflqpmnptkckehdv(
         List<bekhfizzszzowbgsven.benumylyzzmtucdkghr> members, Map<Integer, bekhfizzszzowbgsven.bsxubcxqdnuuobulofm> contents, int inputSlots
      ) {
         members = List.copyOf(members);
         contents = Map.copyOf(contents);
         this.members = members;
         this.contents = contents;
         this.inputSlots = inputSlots;
      }

      public bekhfizzszzowbgsven.bfxqezogxjgsojjjzvw kind() {
         return ((bekhfizzszzowbgsven.benumylyzzmtucdkghr)this.members.getFirst()).kind();
      }

      public bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx position() {
         return ((bekhfizzszzowbgsven.benumylyzzmtucdkghr)this.members.getFirst()).position();
      }
   }

   public record bvvjsfohvxmiundfxqx(
      String id,
      bkgwuqebbzuwlhwckma.benumylyzzmtucdkghr kind,
      bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx position,
      String state,
      int index,
      Set<String> dependencies
   ) {
      public bvvjsfohvxmiundfxqx(
         String id,
         bkgwuqebbzuwlhwckma.benumylyzzmtucdkghr kind,
         bekhfizzszzowbgsven.bvvjsfohvxmiundfxqx position,
         String state,
         int index,
         Set<String> dependencies
      ) {
         dependencies = Set.copyOf(dependencies);
         this.id = id;
         this.kind = kind;
         this.position = position;
         this.state = state;
         this.index = index;
         this.dependencies = dependencies;
      }

      public boolean ready(Set<String> var1) {
         return !var1.contains(this.id) && var1.containsAll(this.dependencies);
      }
   }
}
