package com.bulletclient.client.util;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import net.minecraft.class_1268;
import net.minecraft.class_1703;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3917;
import net.minecraft.class_3965;
import net.minecraft.class_465;
import net.minecraft.class_490;
import net.minecraft.class_746;
import net.minecraft.class_9334;

public final class brrfswgehnjyvsidgjf {
   private static final Object bvlvpvucdospknueugt = new Object();
   private static volatile brrfswgehnjyvsidgjf.benumylyzzmtucdkghr bkxvuactyvgkxahzuus;
   private static volatile brrfswgehnjyvsidgjf.bfxqezogxjgsojjjzvw bnhusjkzxkalsreyfwx;
   private static volatile long bidnibdzmdfzzmillru;
   private static long bpnqpsdioeapuxhkycb;
   private static final ArrayDeque<brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv> burtiaxljjedmttqkjo = new ArrayDeque();
   private static final btzynjtrztptxqdxcdo bvvpevcpobhbeyodxoq = new btzynjtrztptxqdxcdo();
   private static volatile biszmqypuacoyxkfxkb bcfieymbgrjjniwxzqa;
   private static volatile BooleanSupplier bibphngweoscavzskua = () -> false;
   private static volatile Predicate<com.bulletclient.client.module.bvvjsfohvxmiundfxqx> bjulvqwobqxxximilut = var0 -> false;
   private static btzynjtrztptxqdxcdo.bkctflqpmnptkckehdv bficsrjxybtgwvnehtv;
   private static bcqpcjqaynpybhuwhwc byjrxjzcjsmbgtyehor;
   private static int bpmzgaaaihfykplgxms;
   private static boolean boggifetgyntopbnzpu;
   private static boolean banqnnzcvmgdspbiwpa;
   private static long bscvarrrchylanjuqln;
   private static long blxxoepzrjtucoukggv;
   private static long baqykxxfkmfaldyemrv = Long.MIN_VALUE;
   private static long bodxflojmoicuhusicp;
   private static long blrpxvuprecexyeadhi;
   private static long bxsfmjputnihvzsenns = Long.MIN_VALUE;
   private static long bfordhlaerviapwitxw;
   private static Object brtrqdjaojhkiehriqq;
   private static Object bqvfnbleutdmpguxhqn;
   private static Object bvgzgwrclrwtmyyzdmz;
   private static final Map<com.bulletclient.client.module.bvvjsfohvxmiundfxqx, String> bltqghklqzgtiepnzyk = new HashMap();
   private static final Map<com.bulletclient.client.module.bvvjsfohvxmiundfxqx, Integer> bdszquoxucwfbxjieey = new HashMap();
   private static final ArrayDeque<brrfswgehnjyvsidgjf.bvvjsfohvxmiundfxqx> blayoxzsotidvrweulm = new ArrayDeque();
   private static Object bdjxvwyrihrnxdlhplj;
   private static Object bopvjgevdribzcxhlil;
   private static Object bstbsexuxdrltptzuvu;
   private static Object bpfcgpleeqcdpzcpcvd;
   private static class_2338 blxzyyvirkfqqeiaktd;
   private static long bsfgdteilnovnzzcdus;
   private static boolean bpmolyhowpfdafvsfup;
   private static long bhzvzgbsiqnobesynvm;

   private brrfswgehnjyvsidgjf() {
   }

   private static class_310 byrvqokxuminwmkfmqs() {
      return class_310.method_1551();
   }

   private static long bbddbjsdejmpxqyokhn() {
      return System.nanoTime() / 1000000L;
   }

   public static void bduerghvnfxovuowvek(Object var0, Object var1) {
      barmyywqevseuzkmjfd(var0, var1);
      brrfswgehnjyvsidgjf.benumylyzzmtucdkghr var2 = bkxvuactyvgkxahzuus;
      if (var2 != null && var0 == var2.connection()) {
         birkdwfmnwcvxwshjft.benumylyzzmtucdkghr var3 = birkdwfmnwcvxwshjft.bdratrbhkavtflktchi(var1);
         if (var3 != null
            && var3.action().equals(var2.action())
            && var3.container() == var2.container()
            && var3.state() == var2.state()
            && var3.slot() == var2.slot()
            && var3.button() == var2.button()) {
            synchronized (bvlvpvucdospknueugt) {
               if (bkxvuactyvgkxahzuus == var2) {
                  if (burtiaxljjedmttqkjo.size() == 8) {
                     burtiaxljjedmttqkjo.removeFirst();
                  }

                  burtiaxljjedmttqkjo.addLast(new brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv(var2.token()));
                  bkxvuactyvgkxahzuus = null;
               }
            }
         }
      }
   }

   private static void barmyywqevseuzkmjfd(Object var0, Object var1) {
      brrfswgehnjyvsidgjf.bfxqezogxjgsojjjzvw var2 = bnhusjkzxkalsreyfwx;
      if (var2 != null && var0 == var2.connection()) {
         birkdwfmnwcvxwshjft.bkctflqpmnptkckehdv var3 = birkdwfmnwcvxwshjft.bmwotcneisoiblmrzis(var1);
         if (var3 != null && var3.position() == var2.position() && var3.face() == var2.face() && var3.hand() == var2.hand()) {
            synchronized (bvlvpvucdospknueugt) {
               if (bnhusjkzxkalsreyfwx == var2) {
                  bidnibdzmdfzzmillru = var2.token();
                  bnhusjkzxkalsreyfwx = null;
               }
            }
         }
      }
   }

   public static void tick() {
      class_310 var0 = byrvqokxuminwmkfmqs();
      if (var0.method_18854()) {
         if (bezwsnbookdsrpmluqu()) {
            long var1 = var0.field_1724.field_6012;
            if (baqykxxfkmfaldyemrv == var1) {
               bxnkvxifdrrhhyxntfa();
            } else {
               baqykxxfkmfaldyemrv = var1;
               bxnkvxifdrrhhyxntfa();
               if (blxzyyvirkfqqeiaktd != null && bbddbjsdejmpxqyokhn() > bsfgdteilnovnzzcdus && bpfcgpleeqcdpzcpcvd == null) {
                  bcwxwcemsvrwqjpmhvr();
               }

               Iterator var3 = blayoxzsotidvrweulm.iterator();

               while (var3.hasNext()) {
                  brrfswgehnjyvsidgjf.bvvjsfohvxmiundfxqx var4 = (brrfswgehnjyvsidgjf.bvvjsfohvxmiundfxqx)var3.next();
                  if (var4.menu() == var0.field_1724.field_7512 && bbddbjsdejmpxqyokhn() <= var4.expires()) {
                     if (bvvpevcpobhbeyodxoq.bkctflqpmnptkckehdv(var4.mark(), var4.plan())) {
                        bltqghklqzgtiepnzyk.put(var4.owner(), "Received inventory correction; toggle to retry");
                        bdszquoxucwfbxjieey.put(var4.owner(), var4.plan().after().hashCode());
                        benumylyzzmtucdkghr(var4.owner(), "Received inventory correction; automation paused");
                        var3.remove();
                     } else if (bvvpevcpobhbeyodxoq.bkctflqpmnptkckehdv(
                        var4.mark(), var4.plan().after(), var4.plan().changedSlots(), var4.plan().changedOffhand()
                     )) {
                        bltqghklqzgtiepnzyk.put(var4.owner(), "Received inventory result");
                        var3.remove();
                     }
                  } else {
                     var3.remove();
                  }
               }

               bsfnvtuvbxcgnmppgge();
            }
         }
      }
   }

   private static boolean bezwsnbookdsrpmluqu() {
      class_310 var0 = byrvqokxuminwmkfmqs();
      if (!var0.method_18854() || var0.field_1724 == null || var0.field_1687 == null || var0.method_1562() == null) {
         btewvctgzwuxdhjclwb();
         return false;
      } else if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()) {
         boaaprbgylwfknkioeb();
         return false;
      } else {
         if (brtrqdjaojhkiehriqq != var0.field_1724 || bqvfnbleutdmpguxhqn != var0.field_1687 || bvgzgwrclrwtmyyzdmz != var0.method_1562()) {
            if (bvvpevcpobhbeyodxoq.bhchzcpptyvoksmewkr(var0.field_1724, var0.field_1687, var0.method_1562())) {
               boaaprbgylwfknkioeb();
            } else {
               btewvctgzwuxdhjclwb();
            }

            brtrqdjaojhkiehriqq = var0.field_1724;
            bqvfnbleutdmpguxhqn = var0.field_1687;
            bvgzgwrclrwtmyyzdmz = var0.method_1562();
         }

         blzgqqrlvphilzmqdaf();
         return true;
      }
   }

   private static void blzgqqrlvphilzmqdaf() {
      class_310 var0 = byrvqokxuminwmkfmqs();
      class_1703 var1 = var0.field_1724.field_7512;
      if (var1 != null && !var1.field_7761.isEmpty() && var1.field_7761.size() <= 128) {
         bvvpevcpobhbeyodxoq.bkctflqpmnptkckehdv(var0.field_1724, var0.field_1687, var0.method_1562(), var1, var1.field_7763, var1.field_7761.size());
      }
   }

   private static biszmqypuacoyxkfxkb.bkctflqpmnptkckehdv bhutnwxorenfsbvvtql() {
      class_310 var0 = byrvqokxuminwmkfmqs();
      return var0.field_1724 != null && var0.field_1687 != null && var0.method_1562() != null && var0.field_1724.field_7512 != null
         ? new biszmqypuacoyxkfxkb.bkctflqpmnptkckehdv(
            var0.field_1724,
            var0.field_1687,
            var0.method_1562(),
            var0.field_1724.field_7512,
            var0.field_1755,
            var0.field_1724.field_7512.field_7763,
            var0.field_1724.method_31548().method_67532()
         )
         : null;
   }

   public static bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx busrxtosthsmjhzrmoj() {
      tick();
      class_310 var0 = byrvqokxuminwmkfmqs();
      return var0.field_1724 == null ? null : blqnxlzmljxnpwphjcs.btktsyzjpevueiiqpxe(var0.field_1724.field_7512);
   }

   public static boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0, bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw var1, long var2) {
      return bkctflqpmnptkckehdv(var0, var1, var2, true);
   }

   public static boolean bkctflqpmnptkckehdv(
      com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0, bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw var1, long var2, boolean var4
   ) {
      tick();
      if (var0 != null && var1 != null && var0.blnkycjhotsdbmeggss() && bcfieymbgrjjniwxzqa == null) {
         try {
            if (bibphngweoscavzskua.getAsBoolean() || bjulvqwobqxxximilut.test(var0)) {
               bltqghklqzgtiepnzyk.put(var0, "Waiting: another native utility is active");
               return false;
            }
         } catch (RuntimeException var6) {
            bltqghklqzgtiepnzyk.put(var0, "Waiting: native utility ownership unavailable");
            return false;
         }

         String var5 = bhvdvppnlbjgaonttre(var0);
         if (var5 != null) {
            bltqghklqzgtiepnzyk.put(var0, "Waiting: " + var5);
            return false;
         } else if (bdszquoxucwfbxjieey.containsKey(var0)) {
            bltqghklqzgtiepnzyk.put(var0, "Paused after interrupted input; toggle to retry");
            return false;
         } else if (!blqnxlzmljxnpwphjcs.btktsyzjpevueiiqpxe(byrvqokxuminwmkfmqs().field_1724.field_7512).equals(var1.before())) {
            bltqghklqzgtiepnzyk.put(var0, "Inventory changed before planning");
            return false;
         } else {
            bficsrjxybtgwvnehtv = bvvpevcpobhbeyodxoq.mark();
            boggifetgyntopbnzpu = var4;
            bodxflojmoicuhusicp = Math.max(0L, var2);
            bcfieymbgrjjniwxzqa = new biszmqypuacoyxkfxkb(bhutnwxorenfsbvvtql(), var0, var1, ++bscvarrrchylanjuqln, bbddbjsdejmpxqyokhn(), Math.max(0L, var2));
            bltqghklqzgtiepnzyk.put(var0, var1.label());
            bsfnvtuvbxcgnmppgge();
            return true;
         }
      } else {
         return false;
      }
   }

   private static void bxnkvxifdrrhhyxntfa() {
      List var0;
      synchronized (bvlvpvucdospknueugt) {
         var0 = List.copyOf(burtiaxljjedmttqkjo);
         burtiaxljjedmttqkjo.clear();
      }

      for (brrfswgehnjyvsidgjf.bkctflqpmnptkckehdv var2 : var0) {
         if (bcfieymbgrjjniwxzqa != null && var2.token() == blxxoepzrjtucoukggv && bcfieymbgrjjniwxzqa.bxrvlhdblkyivcucihw(bcfieymbgrjjniwxzqa.token())) {
            blrpxvuprecexyeadhi = bbddbjsdejmpxqyokhn() + bodxflojmoicuhusicp;
            bxsfmjputnihvzsenns = byrvqokxuminwmkfmqs().field_1724 == null ? Long.MIN_VALUE : byrvqokxuminwmkfmqs().field_1724.field_6012;
         }
      }
   }

   private static void bsfnvtuvbxcgnmppgge() {
      if (bcfieymbgrjjniwxzqa != null) {
         class_310 var0 = byrvqokxuminwmkfmqs();
         com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1 = (com.bulletclient.client.module.bvvjsfohvxmiundfxqx)bcfieymbgrjjniwxzqa.owner();
         if (!var1.blnkycjhotsdbmeggss() || var0.field_1724 == null || !bcfieymbgrjjniwxzqa.bhutnwxorenfsbvvtql().same(bhutnwxorenfsbvvtql())) {
            btktsyzjpevueiiqpxe("Inventory context changed", false);
         } else if (boggifetgyntopbnzpu && !buzmzbritlakcjijnsv()) {
            btktsyzjpevueiiqpxe("Movement interrupted inventory automation", true);
         } else if (bvvpevcpobhbeyodxoq.bkctflqpmnptkckehdv(bficsrjxybtgwvnehtv, bcfieymbgrjjniwxzqa.plan())) {
            btktsyzjpevueiiqpxe("Received inventory correction", true);
         } else {
            String var2 = bhvdvppnlbjgaonttre(var1);
            if (var2 != null) {
               if (!var0.field_1724.field_7512.method_34255().method_7960()) {
                  btktsyzjpevueiiqpxe("Priority changed: " + var2, true);
               } else {
                  if (bcfieymbgrjjniwxzqa.bpsxlclqvopdquqblhi() == biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.READY) {
                     bltqghklqzgtiepnzyk.put(var1, "Waiting: " + var2);
                  }

                  if (bcfieymbgrjjniwxzqa.bobwzwehhhdsnmvhjhg(bbddbjsdejmpxqyokhn(), 5000L)) {
                     btktsyzjpevueiiqpxe("Native click was not admitted; toggle to retry", true);
                  }
               }
            } else if (byjrxjzcjsmbgtyehor != null && byjrxjzcjsmbgtyehor.batqmzqcbmuzfjtbnmu()) {
               btktsyzjpevueiiqpxe("Deferred inventory click cancelled", true);
            } else if (bcfieymbgrjjniwxzqa.bobwzwehhhdsnmvhjhg(bbddbjsdejmpxqyokhn(), 5000L)) {
               btktsyzjpevueiiqpxe("Native admission timeout; no automatic retry", true);
            } else {
               bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var3;
               try {
                  var3 = blqnxlzmljxnpwphjcs.btktsyzjpevueiiqpxe(var0.field_1724.field_7512);
               } catch (RuntimeException var19) {
                  btktsyzjpevueiiqpxe("Unsupported inventory components", true);
                  return;
               }

               bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw var4 = bcfieymbgrjjniwxzqa.bkctflqpmnptkckehdv(bhutnwxorenfsbvvtql(), var3, bbddbjsdejmpxqyokhn());
               if (bcfieymbgrjjniwxzqa.bpsxlclqvopdquqblhi() == biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.ABORTED) {
                  btktsyzjpevueiiqpxe(bcfieymbgrjjniwxzqa.reason(), true);
               } else if (bcfieymbgrjjniwxzqa.bpsxlclqvopdquqblhi() == biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.SUBMITTED) {
                  if (blayoxzsotidvrweulm.size() == 8) {
                     blayoxzsotidvrweulm.removeFirst();
                  }

                  blayoxzsotidvrweulm.addLast(
                     new brrfswgehnjyvsidgjf.bvvjsfohvxmiundfxqx(
                        var1, var0.field_1724.field_7512, bficsrjxybtgwvnehtv, bcfieymbgrjjniwxzqa.plan(), bbddbjsdejmpxqyokhn() + 10000L
                     )
                  );
                  bltqghklqzgtiepnzyk.put(var1, "Submitted; watching received corrections");
                  bcfieymbgrjjniwxzqa.bupjcdexpmkvgzzrtxp();
                  bcfieymbgrjjniwxzqa = null;
                  bficsrjxybtgwvnehtv = null;
                  byjrxjzcjsmbgtyehor = null;
                  bwxlpjadyuiegcacrvc();
               } else if (var4 != null && bcfieymbgrjjniwxzqa.bpsxlclqvopdquqblhi() == biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.READY) {
                  if (bbddbjsdejmpxqyokhn() >= blrpxvuprecexyeadhi && bxsfmjputnihvzsenns != var0.field_1724.field_6012) {
                     int var5 = var0.field_1724.field_7512.method_37421();
                     if (!bkctflqpmnptkckehdv(var4)) {
                        btktsyzjpevueiiqpxe("The native slot rejects this inventory action", true);
                     } else {
                        biszmqypuacoyxkfxkb var6 = bcfieymbgrjjniwxzqa;
                        long var7 = ++bscvarrrchylanjuqln;
                        blxxoepzrjtucoukggv = var7;
                        byjrxjzcjsmbgtyehor = new bcqpcjqaynpybhuwhwc(
                           () -> {
                              boolean var7x = bcfieymbgrjjniwxzqa == var6
                                 && var6.active()
                                 && var1.blnkycjhotsdbmeggss()
                                 && var6.bhutnwxorenfsbvvtql().same(bhutnwxorenfsbvvtql())
                                 && var0.field_1724.field_7512.method_37421() == var5
                                 && bhvdvppnlbjgaonttre(var1) == null
                                 && blqnxlzmljxnpwphjcs.btktsyzjpevueiiqpxe(var0.field_1724.field_7512).equals(var4.before())
                                 && bkctflqpmnptkckehdv(var4);
                              if (var7x) {
                                 banqnnzcvmgdspbiwpa = true;
                                 bkctflqpmnptkckehdv(var6, var4, var5, var7);
                              }

                              return var7x;
                           }
                        );
                        var6.bmsiagvvqmtpsklemjm(bbddbjsdejmpxqyokhn());
                        bkctflqpmnptkckehdv(var6, var4, var5, var7);
                        bxsfmjputnihvzsenns = var0.field_1724.field_6012;
                        bpmzgaaaihfykplgxms++;

                        label186: {
                           try (bcqpcjqaynpybhuwhwc.bkctflqpmnptkckehdv var9 = bcqpcjqaynpybhuwhwc.bkctflqpmnptkckehdv(byjrxjzcjsmbgtyehor)) {
                              birkdwfmnwcvxwshjft.bkctflqpmnptkckehdv(var0.field_1724.field_7512.field_7763, var4.slot(), var4.button(), var4.action());
                              break label186;
                           } catch (RuntimeException var21) {
                              btktsyzjpevueiiqpxe("Native inventory action failed", true);
                           } finally {
                              bpmzgaaaihfykplgxms--;
                           }

                           return;
                        }

                        bxnkvxifdrrhhyxntfa();
                        if (bcfieymbgrjjniwxzqa == var6 && var6.bpsxlclqvopdquqblhi() == biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.WAIT_PREDICTION) {
                           var6.bkctflqpmnptkckehdv(
                              bhutnwxorenfsbvvtql(), blqnxlzmljxnpwphjcs.btktsyzjpevueiiqpxe(var0.field_1724.field_7512), bbddbjsdejmpxqyokhn()
                           );
                           if (var6.bpsxlclqvopdquqblhi() == biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.ABORTED) {
                              btktsyzjpevueiiqpxe(var6.reason(), true);
                           } else if (var6.bpsxlclqvopdquqblhi() == biszmqypuacoyxkfxkb.benumylyzzmtucdkghr.SUBMITTED) {
                              if (blayoxzsotidvrweulm.size() == 8) {
                                 blayoxzsotidvrweulm.removeFirst();
                              }

                              blayoxzsotidvrweulm.addLast(
                                 new brrfswgehnjyvsidgjf.bvvjsfohvxmiundfxqx(
                                    var1, var0.field_1724.field_7512, bficsrjxybtgwvnehtv, var6.plan(), bbddbjsdejmpxqyokhn() + 10000L
                                 )
                              );
                              bltqghklqzgtiepnzyk.put(var1, "Submitted; watching received corrections");
                              var6.bupjcdexpmkvgzzrtxp();
                              bcfieymbgrjjniwxzqa = null;
                              bficsrjxybtgwvnehtv = null;
                              byjrxjzcjsmbgtyehor = null;
                              bwxlpjadyuiegcacrvc();
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void bkctflqpmnptkckehdv(biszmqypuacoyxkfxkb var0, bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw var1, int var2, long var3) {
      if (bcfieymbgrjjniwxzqa == var0) {
         synchronized (bvlvpvucdospknueugt) {
            bkxvuactyvgkxahzuus = new brrfswgehnjyvsidgjf.benumylyzzmtucdkghr(
               byrvqokxuminwmkfmqs().method_1562().method_48296(),
               var0.bhutnwxorenfsbvvtql().containerId(),
               var2,
               var1.slot(),
               var1.button(),
               var1.action().name(),
               var3
            );
         }
      }
   }

   private static boolean bkctflqpmnptkckehdv(bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw var0) {
      class_310 var1 = byrvqokxuminwmkfmqs();
      class_1703 var2 = var1.field_1724.field_7512;
      if (var0.slot() >= 0 && var0.slot() < var2.field_7761.size()) {
         class_1735 var3 = var2.method_7611(var0.slot());
         class_1799 var4 = var2.method_34255();
         if (var3.method_7677().method_57826(class_9334.field_49650) || var4.method_57826(class_9334.field_49650)) {
            return false;
         } else if (var0.action() == bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv.THROW) {
            return var4.method_7960() && !var3.method_7677().method_7960() && var3.method_7674(var1.field_1724);
         } else if (var0.action() != bdqicpzorlqgkkhgbee.bkctflqpmnptkckehdv.SWAP) {
            return var4.method_7960() ? var3.method_7674(var1.field_1724) : var3.method_7680(var4);
         } else if (!var4.method_7960() || !var3.method_7674(var1.field_1724)) {
            return false;
         } else if (var0.button() == 40) {
            return var1.field_1724.method_6079().method_7960() || var3.method_7680(var1.field_1724.method_6079());
         } else if (var0.button() >= 0 && var0.button() <= 8 && var0.swapTarget() >= 0 && var0.swapTarget() < var2.field_7761.size()) {
            class_1735 var5 = var2.method_7611(var0.swapTarget());
            return var5.field_7871 == var1.field_1724.method_31548()
               && var5.method_34266() == var0.button()
               && var5.method_7677().method_7960()
               && var5.method_7680(var3.method_7677());
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static String bhvdvppnlbjgaonttre(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0) {
      class_310 var1 = byrvqokxuminwmkfmqs();
      if (var1.field_1724 == null || var1.field_1687 == null || var1.method_1562() == null || var1.field_1761 == null) {
         return "join a world";
      } else if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic() || !var0.blnkycjhotsdbmeggss()) {
         return "module disabled";
      } else if (com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()
         || briqjsvflebwnawlima.bgemblwshnypeptdttb()
         || com.bulletclient.client.module.modules.player.brtrqdjaojhkiehriqq.bfjaiivbrgrehccgryb()) {
         return "totem/inventory priority";
      } else if (briqjsvflebwnawlima.active()
         || briqjsvflebwnawlima.bwpafkljuwyhygpojzm()
         || com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bluacvgjigfvupdhwhz()
         || com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd.bsqmmbcjctbuskzmnlp()) {
         return "combat/equipment owner";
      } else if (!bmqmfqogakvudmvtccj.bdluwaykotlusfilabl(null)) {
         return "another DonutSMP job";
      } else if (!bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(var1.field_1724, var1.field_1687, var1.method_1562().method_48296())) {
         return "native slot boundary";
      } else if (com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()) {
         return "buffered native actions";
      } else if (var1.field_1724.method_6115() || var1.field_1690.field_1886.method_1434() || var1.field_1690.field_1904.method_1434()) {
         return "held native action";
      } else if (bcfieymbgrjjniwxzqa == null && !var1.field_1724.field_7512.method_34255().method_7960()) {
         return "empty the cursor";
      } else {
         if (var1.field_1755 instanceof class_490) {
            for (String var5 : new String[]{"InventorySorter", "PotRefill", "ChestSteal"}) {
               com.bulletclient.client.module.bvvjsfohvxmiundfxqx var6 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
                  .bxdxhihvtwqgjhczqsu(var5);
               if (var6 != null && var6 != var0 && var6.blnkycjhotsdbmeggss()) {
                  return var5 + " owns inventory priority";
               }
            }
         }

         if (var1.field_1755 instanceof class_465 && !(var1.field_1755 instanceof class_490)) {
            com.bulletclient.client.module.bvvjsfohvxmiundfxqx var7 = com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
               .bxdxhihvtwqgjhczqsu("ChestSteal");
            if (var7 != null && var7 != var0 && var7.blnkycjhotsdbmeggss()) {
               return "ChestSteal owns container priority";
            }
         }

         return null;
      }
   }

   public static String bylqppvrivjcegolaag(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0) {
      return bkctflqpmnptkckehdv(var0, true);
   }

   public static String bzmjafghqhyoewxwcdt(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0) {
      return bkctflqpmnptkckehdv(var0, false);
   }

   public static String bszckwcugsbsuzhekpq(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0) {
      class_310 var1 = byrvqokxuminwmkfmqs();
      if (var1.field_1724 == null || var1.field_1687 == null || var1.method_1562() == null || var1.field_1761 == null) {
         return "join a world";
      } else if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         || com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bkdporegnfjkznfmbuu()
         || !bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()) {
         return "module disabled";
      } else if (com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()
         || briqjsvflebwnawlima.bgemblwshnypeptdttb()
         || com.bulletclient.client.module.modules.player.brtrqdjaojhkiehriqq.bfjaiivbrgrehccgryb()) {
         return "totem/inventory priority";
      } else if (briqjsvflebwnawlima.active()
         || com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bluacvgjigfvupdhwhz()
         || com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd.bsqmmbcjctbuskzmnlp()) {
         return "combat/equipment owner";
      } else if (!bmqmfqogakvudmvtccj.bdluwaykotlusfilabl(var0)) {
         return "another DonutSMP job";
      } else if (!bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(var1.field_1724, var1.field_1687, var1.method_1562().method_48296())) {
         return "native slot boundary";
      } else {
         return !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd() && bcfieymbgrjjniwxzqa == null
            ? null
            : "pending native inventory action";
      }
   }

   private static String bkctflqpmnptkckehdv(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0, boolean var1) {
      class_310 var2 = byrvqokxuminwmkfmqs();
      if (var2.field_1724 != null && var2.field_1687 != null && var2.method_1562() != null && var2.field_1761 != null) {
         if (!com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
            && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.bkdporegnfjkznfmbuu()
            && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()
            && (!var1 || var0.blnkycjhotsdbmeggss())) {
            if (com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()
               || briqjsvflebwnawlima.bgemblwshnypeptdttb()
               || com.bulletclient.client.module.modules.player.brtrqdjaojhkiehriqq.bfjaiivbrgrehccgryb()) {
               return "totem/inventory priority";
            } else if (briqjsvflebwnawlima.active()
               || briqjsvflebwnawlima.bwpafkljuwyhygpojzm()
               || com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bluacvgjigfvupdhwhz()
               || com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd.bsqmmbcjctbuskzmnlp()) {
               return "combat/equipment owner";
            } else if (!bmqmfqogakvudmvtccj.bdluwaykotlusfilabl(var0)) {
               return "another DonutSMP job";
            } else if (!bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(var2.field_1724, var2.field_1687, var2.method_1562().method_48296())) {
               return "native slot boundary";
            } else {
               return !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd() && bcfieymbgrjjniwxzqa == null
                  ? null
                  : "pending native inventory action";
            }
         } else {
            return "module disabled";
         }
      } else {
         return "join a world";
      }
   }

   public static boolean bobizisocmaoizclpec() {
      return bcfieymbgrjjniwxzqa != null;
   }

   public static void brtrqdjaojhkiehriqq(BooleanSupplier var0) {
      bibphngweoscavzskua = (BooleanSupplier)Objects.requireNonNull(var0);
   }

   public static void bsxubcxqdnuuobulofm(Predicate<com.bulletclient.client.module.bvvjsfohvxmiundfxqx> var0) {
      bjulvqwobqxxximilut = (Predicate<com.bulletclient.client.module.bvvjsfohvxmiundfxqx>)Objects.requireNonNull(var0);
   }

   public static long bzbprfrbqpvywvyrkfz() {
      return bfordhlaerviapwitxw;
   }

   public static boolean buzmzbritlakcjijnsv() {
      class_310 var0 = byrvqokxuminwmkfmqs();
      if (var0.field_1724 != null
         && !var0.field_1724.method_5624()
         && !var0.field_1690.field_1894.method_1434()
         && !var0.field_1690.field_1881.method_1434()
         && !var0.field_1690.field_1913.method_1434()
         && !var0.field_1690.field_1849.method_1434()
         && !var0.field_1690.field_1903.method_1434()) {
         class_243 var1 = var0.field_1724.method_60478();
         return var1.field_1352 * var1.field_1352 + var1.field_1350 * var1.field_1350 <= 4.0E-4;
      } else {
         return false;
      }
   }

   public static boolean byjelzpbojcrbjcccwc(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0) {
      return bcfieymbgrjjniwxzqa != null && bcfieymbgrjjniwxzqa.owner() == var0;
   }

   public static boolean bygcbzhhqfasvdhrspw(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0) {
      return bdszquoxucwfbxjieey.containsKey(var0);
   }

   public static boolean bkctflqpmnptkckehdv(int var0, bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx var1) {
      return var1 != null
         && var0 >= 0
         && var0 < var1.slots().size()
         && bvvpevcpobhbeyodxoq.benumylyzzmtucdkghr(var0, (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var1.slots().get(var0))
         && bvvpevcpobhbeyodxoq.bfxqezogxjgsojjjzvw(var1.offhand());
   }

   public static String bmmkgxmjvlxlvmqsszn(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0) {
      return (String)bltqghklqzgtiepnzyk.getOrDefault(var0, "Ready");
   }

   public static void bkctflqpmnptkckehdv(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0, String var1) {
      bltqghklqzgtiepnzyk.put(var0, var1);
   }

   public static void bekojfbgwtaepmklxhk(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0) {
      if (bcfieymbgrjjniwxzqa != null && bcfieymbgrjjniwxzqa.owner() == var0) {
         btktsyzjpevueiiqpxe("Stopped", false);
      }

      blayoxzsotidvrweulm.removeIf(var1 -> var1.owner() == var0);
      bltqghklqzgtiepnzyk.remove(var0);
      bdszquoxucwfbxjieey.remove(var0);
   }

   public static void boaaprbgylwfknkioeb() {
      if (bcfieymbgrjjniwxzqa != null) {
         btktsyzjpevueiiqpxe("Session reset", false);
      }

      bcfieymbgrjjniwxzqa = null;
      bficsrjxybtgwvnehtv = null;
      byjrxjzcjsmbgtyehor = null;
      banqnnzcvmgdspbiwpa = false;
      bwxlpjadyuiegcacrvc();
      blayoxzsotidvrweulm.clear();
      bltqghklqzgtiepnzyk.clear();
      bdszquoxucwfbxjieey.clear();
      bbpbiajtyhhsivpmbji();
      blqnxlzmljxnpwphjcs.bobwzwehhhdsnmvhjhg();
      bvgzgwrclrwtmyyzdmz = null;
      bqvfnbleutdmpguxhqn = null;
      brtrqdjaojhkiehriqq = null;
      baqykxxfkmfaldyemrv = Long.MIN_VALUE;
      bcwxwcemsvrwqjpmhvr();
      bodxflojmoicuhusicp = 0L;
      blrpxvuprecexyeadhi = 0L;
      bxsfmjputnihvzsenns = Long.MIN_VALUE;
   }

   public static void btewvctgzwuxdhjclwb() {
      boaaprbgylwfknkioeb();
      bvvpevcpobhbeyodxoq.bobwzwehhhdsnmvhjhg();
   }

   private static void bbpbiajtyhhsivpmbji() {
      class_310 var0 = byrvqokxuminwmkfmqs();
      if (var0.method_18854()
         && var0.field_1724 != null
         && var0.field_1687 != null
         && var0.method_1562() != null
         && var0.field_1724.field_7512 != null
         && !var0.field_1724.field_7512.field_7761.isEmpty()
         && var0.field_1724.field_7512.field_7761.size() <= 128) {
         class_1703 var1 = var0.field_1724.field_7512;
         bvvpevcpobhbeyodxoq.benumylyzzmtucdkghr(var0.field_1724, var0.field_1687, var0.method_1562(), var1, var1.field_7763, var1.field_7761.size());
      } else {
         bvvpevcpobhbeyodxoq.bobwzwehhhdsnmvhjhg();
      }
   }

   private static void btktsyzjpevueiiqpxe(String var0, boolean var1) {
      if (bcfieymbgrjjniwxzqa != null) {
         com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2 = (com.bulletclient.client.module.bvvjsfohvxmiundfxqx)bcfieymbgrjjniwxzqa.owner();
         if (byjrxjzcjsmbgtyehor != null) {
            byjrxjzcjsmbgtyehor.bcnsuxxpugkajjdfvrp();
         }

         if (var1) {
            bdszquoxucwfbxjieey.put(var2, bcfieymbgrjjniwxzqa.plan().before().hashCode());
         }

         bltqghklqzgtiepnzyk.put(var2, var0);
         if (byrvqokxuminwmkfmqs().field_1724 != null && !byrvqokxuminwmkfmqs().field_1724.field_7512.method_34255().method_7960()) {
            benumylyzzmtucdkghr(var2, var0 + "; finish the held item manually");
         }

         bcfieymbgrjjniwxzqa.bupjcdexpmkvgzzrtxp();
         bcfieymbgrjjniwxzqa = null;
         bficsrjxybtgwvnehtv = null;
         byjrxjzcjsmbgtyehor = null;
         banqnnzcvmgdspbiwpa = false;
         bwxlpjadyuiegcacrvc();
      }
   }

   private static void bwxlpjadyuiegcacrvc() {
      synchronized (bvlvpvucdospknueugt) {
         bkxvuactyvgkxahzuus = null;
         burtiaxljjedmttqkjo.clear();
      }
   }

   private static void benumylyzzmtucdkghr(com.bulletclient.client.module.bvvjsfohvxmiundfxqx var0, String var1) {
      if (byrvqokxuminwmkfmqs().field_1724 != null && bbddbjsdejmpxqyokhn() - bhzvzgbsiqnobesynvm > 2000L) {
         bhzvzgbsiqnobesynvm = bbddbjsdejmpxqyokhn();
         byrvqokxuminwmkfmqs().field_1724.method_7353(class_2561.method_43470("[Bullet] " + var0.bbmhjtpwzmcvrguvfwy() + ": " + var1), false);
      }
   }

   public static void bkctflqpmnptkckehdv(int var0, int var1, int var2, String var3) {
      if (bcfieymbgrjjniwxzqa == null) {
         bfordhlaerviapwitxw++;
         bcwxwcemsvrwqjpmhvr();
         blayoxzsotidvrweulm.clear();
      } else {
         bdqicpzorlqgkkhgbee.bgwhwihbukxgcmfkmlw var4 = bcfieymbgrjjniwxzqa.bfkclptrpfnxsrgryap();
         boolean var5 = (bpmzgaaaihfykplgxms > 0 || banqnnzcvmgdspbiwpa)
            && var4 != null
            && var4.action().name().equals(var3)
            && var0 == bcfieymbgrjjniwxzqa.bhutnwxorenfsbvvtql().containerId()
            && var1 == var4.slot()
            && var2 == var4.button();
         banqnnzcvmgdspbiwpa = false;
         if (!var5) {
            bfordhlaerviapwitxw++;
            bcwxwcemsvrwqjpmhvr();
            btktsyzjpevueiiqpxe("Manual or foreign inventory input; toggle to retry", true);
            blayoxzsotidvrweulm.clear();
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_3965 var0, class_1268 var1) {
      if (bezwsnbookdsrpmluqu()) {
         bcwxwcemsvrwqjpmhvr();
         if (bcfieymbgrjjniwxzqa != null && bpmzgaaaihfykplgxms == 0) {
            btktsyzjpevueiiqpxe("World interaction interrupted inventory automation", true);
         }

         class_310 var2 = byrvqokxuminwmkfmqs();
         if (var0 != null && var1 != null && var2.field_1724 != null && var2.field_1687 != null && var2.method_1562() != null) {
            class_2338 var3 = var0.method_17777();
            if (var2.field_1687.method_22340(var3)
               && var2.field_1687.method_8320(var3).method_27852(class_2246.field_10443)
               && var2.field_1724.method_56093(var3, 0.0)) {
               bopvjgevdribzcxhlil = var2.field_1724;
               bdjxvwyrihrnxdlhplj = var2.field_1687;
               bstbsexuxdrltptzuvu = var2.method_1562();
               blxzyyvirkfqqeiaktd = var3.method_10062();
               bsfgdteilnovnzzcdus = bbddbjsdejmpxqyokhn() + 4000L;
               bpnqpsdioeapuxhkycb = ++bscvarrrchylanjuqln;
               synchronized (bvlvpvucdospknueugt) {
                  bnhusjkzxkalsreyfwx = new brrfswgehnjyvsidgjf.bfxqezogxjgsojjjzvw(
                     var2.method_1562().method_48296(), var3.method_10063(), var0.method_17780().ordinal(), var1.ordinal(), bpnqpsdioeapuxhkycb
                  );
               }
            }
         }
      }
   }

   public static void bqqbhchtoracerogkaj() {
      bcwxwcemsvrwqjpmhvr();
      if (bcfieymbgrjjniwxzqa != null && bpmzgaaaihfykplgxms == 0) {
         btktsyzjpevueiiqpxe("Foreign use interrupted inventory automation", true);
      }
   }

   private static void bcwxwcemsvrwqjpmhvr() {
      bpfcgpleeqcdpzcpcvd = null;
      bstbsexuxdrltptzuvu = null;
      bdjxvwyrihrnxdlhplj = null;
      bopvjgevdribzcxhlil = null;
      blxzyyvirkfqqeiaktd = null;
      bpnqpsdioeapuxhkycb = 0L;
      bsfgdteilnovnzzcdus = 0L;
      bpmolyhowpfdafvsfup = false;
      synchronized (bvlvpvucdospknueugt) {
         bnhusjkzxkalsreyfwx = null;
         bidnibdzmdfzzmillru = 0L;
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, int var1, Object var2) {
      if (bezwsnbookdsrpmluqu()) {
         class_310 var3 = byrvqokxuminwmkfmqs();
         boolean var4 = var3.field_1724 != null
            && var3.field_1687 == bdjxvwyrihrnxdlhplj
            && var3.field_1724 == bopvjgevdribzcxhlil
            && var0 == bstbsexuxdrltptzuvu
            && var0 == var3.method_1562()
            && bbddbjsdejmpxqyokhn() <= bsfgdteilnovnzzcdus
            && blxzyyvirkfqqeiaktd != null
            && var2 == class_3917.field_17326
            && bpnqpsdioeapuxhkycb > 0L
            && bidnibdzmdfzzmillru == bpnqpsdioeapuxhkycb
            && var3.field_1724.field_7512.field_7763 == var1
            && var3.field_1687.method_22340(blxzyyvirkfqqeiaktd)
            && var3.field_1687.method_8320(blxzyyvirkfqqeiaktd).method_27852(class_2246.field_10443);
         class_1703 var5 = var4 ? var3.field_1724.field_7512 : null;
         bcwxwcemsvrwqjpmhvr();
         if (bcfieymbgrjjniwxzqa != null) {
            btktsyzjpevueiiqpxe("A different container opened", true);
         }

         bxdxajmsfkjpujdopoo(var0);
         bpfcgpleeqcdpzcpcvd = var5;
      }
   }

   public static boolean bzhdjvdgoygypogyfil() {
      tick();
      class_310 var0 = byrvqokxuminwmkfmqs();
      return bpfcgpleeqcdpzcpcvd != null
         && var0.field_1724 != null
         && var0.field_1724.field_7512 == bpfcgpleeqcdpzcpcvd
         && bpmolyhowpfdafvsfup
         && var0.field_1755 instanceof class_465 var1
         && var1.method_17577() == bpfcgpleeqcdpzcpcvd;
   }

   public static void bsuhueidnuktzayauev() {
      bcwxwcemsvrwqjpmhvr();
      if (bcfieymbgrjjniwxzqa != null) {
         btktsyzjpevueiiqpxe("Container closed", true);
      }

      blayoxzsotidvrweulm.clear();
   }

   private static boolean bxdxajmsfkjpujdopoo(Object var0) {
      class_310 var1 = byrvqokxuminwmkfmqs();
      return var1.field_1724 != null && var1.field_1687 != null && var0 == var1.method_1562() ? bezwsnbookdsrpmluqu() : false;
   }

   public static void bkctflqpmnptkckehdv(Object var0, int var1, List<class_1799> var2, class_1799 var3) {
      if (bxdxajmsfkjpujdopoo(var0)) {
         class_1703 var4 = byrvqokxuminwmkfmqs().field_1724.field_7512;
         if (var4.field_7763 == var1 && var2.size() == var4.field_7761.size()) {
            List var7 = var2.stream().map(blqnxlzmljxnpwphjcs::bdratrbhkavtflktchi).toList();
            int var8 = blqnxlzmljxnpwphjcs.btewvctgzwuxdhjclwb(var4);
            bvvpevcpobhbeyodxoq.bkctflqpmnptkckehdv(
               new bdqicpzorlqgkkhgbee.bvvjsfohvxmiundfxqx(
                  var7,
                  blqnxlzmljxnpwphjcs.bdratrbhkavtflktchi(var3),
                  var8 < 0 ? bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm.EMPTY : (bdqicpzorlqgkkhgbee.bsxubcxqdnuuobulofm)var7.get(var8),
                  var8
               ),
               var8 >= 0
            );
            if (var4 == bpfcgpleeqcdpzcpcvd) {
               bpmolyhowpfdafvsfup = true;
            }
         } else {
            if (var1 == 0 && var2.size() == 46) {
               bvvpevcpobhbeyodxoq.benumylyzzmtucdkghr(blqnxlzmljxnpwphjcs.bdratrbhkavtflktchi((class_1799)var2.get(45)));

               for (int var5 = 5; var5 < 46; var5++) {
                  class_1735 var6 = byrvqokxuminwmkfmqs().field_1724.field_7498.method_7611(var5);
                  if (var6.field_7871 == byrvqokxuminwmkfmqs().field_1724.method_31548()) {
                     bkctflqpmnptkckehdv(var0, var6.method_34266(), (class_1799)var2.get(var5));
                  }
               }
            }
         }
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, int var1, int var2, int var3, class_1799 var4) {
      if (bxdxajmsfkjpujdopoo(var0)) {
         class_1703 var5 = byrvqokxuminwmkfmqs().field_1724.field_7512;
         if (var5.field_7763 == var1) {
            bvvpevcpobhbeyodxoq.bkctflqpmnptkckehdv(var3, blqnxlzmljxnpwphjcs.bdratrbhkavtflktchi(var4));
            if (var3 == blqnxlzmljxnpwphjcs.btewvctgzwuxdhjclwb(var5)) {
               bvvpevcpobhbeyodxoq.benumylyzzmtucdkghr(blqnxlzmljxnpwphjcs.bdratrbhkavtflktchi(var4));
            }
         } else if (var1 == 0 && var3 == 45) {
            bvvpevcpobhbeyodxoq.benumylyzzmtucdkghr(blqnxlzmljxnpwphjcs.bdratrbhkavtflktchi(var4));
         }
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, class_1799 var1) {
      if (bxdxajmsfkjpujdopoo(var0)) {
         bvvpevcpobhbeyodxoq.bkctflqpmnptkckehdv(blqnxlzmljxnpwphjcs.bdratrbhkavtflktchi(var1));
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, int var1, class_1799 var2) {
      if (bxdxajmsfkjpujdopoo(var0)) {
         class_746 var3 = byrvqokxuminwmkfmqs().field_1724;
         if (var1 == 40) {
            bvvpevcpobhbeyodxoq.benumylyzzmtucdkghr(blqnxlzmljxnpwphjcs.bdratrbhkavtflktchi(var2));
         }

         for (int var4 = 0; var4 < var3.field_7512.field_7761.size(); var4++) {
            class_1735 var5 = var3.field_7512.method_7611(var4);
            if (var5.field_7871 == var3.method_31548() && var5.method_34266() == var1) {
               bvvpevcpobhbeyodxoq.bkctflqpmnptkckehdv(var4, blqnxlzmljxnpwphjcs.bdratrbhkavtflktchi(var2));
            }
         }
      }
   }

   private record benumylyzzmtucdkghr(Object connection, int container, int state, int slot, int button, String action, long token) {
   }

   private record bfxqezogxjgsojjjzvw(Object connection, long position, int face, int hand, long token) {
   }

   private record bkctflqpmnptkckehdv(long token) {
   }

   private record bvvjsfohvxmiundfxqx(
      com.bulletclient.client.module.bvvjsfohvxmiundfxqx owner,
      Object menu,
      btzynjtrztptxqdxcdo.bkctflqpmnptkckehdv mark,
      bdqicpzorlqgkkhgbee.bfxqezogxjgsojjjzvw plan,
      long expires
   ) {
   }
}
