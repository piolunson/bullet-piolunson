package com.bulletclient.client.util;

import java.nio.file.Path;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadPoolExecutor.AbortPolicy;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.class_10185;
import net.minecraft.class_1297;
import net.minecraft.class_2535;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2793;
import net.minecraft.class_2813;
import net.minecraft.class_2824;
import net.minecraft.class_2828;
import net.minecraft.class_2846;
import net.minecraft.class_2848;
import net.minecraft.class_2851;
import net.minecraft.class_2868;
import net.minecraft.class_2879;
import net.minecraft.class_2885;
import net.minecraft.class_2886;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_7923;
import net.minecraft.class_9836;
import net.minecraft.class_2846.class_2847;

public final class bbcajhubpjjjivgrnqs {
   private static final Object bjgjtdravwclrmhkdpq = new Object();
   private static final bpcaafykuvdwwxmcvcg blxjrcewtcibqhyuunx = new bpcaafykuvdwwxmcvcg();
   private static final bctkatfrdasskhdpzai belducuddeehszdxnfy = new bctkatfrdasskhdpzai();
   private static long bokzuoupblmdbojzoip;
   private static bnsscseeihlhsaogcxy bzlmodmnezhjdekfdff = new bnsscseeihlhsaogcxy(1024);
   private static final IdentityHashMap<class_2596<?>, bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr> bspgfkwxhbdnftwgmqz = new IdentityHashMap();
   private static final ArrayDeque<bbcajhubpjjjivgrnqs.bkctflqpmnptkckehdv> bcqwvmrqlfkmjsdyoin = new ArrayDeque();
   private static final ArrayDeque<String> bcgiwvbqywspznquudu = new ArrayDeque();
   private static final ArrayDeque<String> bbzwpesrngxfkrbsoyo = new ArrayDeque();
   private static final brrqeujfpkkgwonkash bsvvbzglinwrcpxtkcd = new brrqeujfpkkgwonkash();
   private static int bigmxxxerpovqzffkhy = Integer.MIN_VALUE;
   private static boolean bvbzffmetvefbuehoxm;
   private static boolean bhmadtgpxusluewpdim;
   private static final ThreadPoolExecutor bbgqmpjmffovorzebkv = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(2), var0 -> {
      Thread var1 = new Thread(var0, "Bullet combat reports");
      var1.setDaemon(true);
      return var1;
   }, new AbortPolicy());
   private static final Path bhsinkfxxohggdbrajd = Path.of(System.getProperty("user.home"), ".bullet-client", "diagnostics");
   private static final List<String> bdjqzsynrxgsvxismlv = List.of(
      "DiveSwap",
      "HitHolo",
      "TriggerBot",
      "AttributeSwap",
      "Auto Mace",
      "Mace Swap",
      "Shield Break",
      "Lunge Swap",
      "Spear Reach",
      "AlwaysCrit",
      "AutoCart",
      "AutoCrystal",
      "CrystalAura",
      "CrystalOptimizer",
      "AnchorMacro",
      "SafeAnchor",
      "FakeLag",
      "FastPlace",
      "Scaffold",
      "AutoClicker"
   );
   private static final List<String> bzyvikkojbtqordhbvn = List.of("Auto Mace", "Mace Swap", "Shield Break", "Lunge Swap", "Spear Reach");
   private static class_2535 connection;
   private static Object brtrqdjaojhkiehriqq;
   private static Object bqvfnbleutdmpguxhqn;
   private static boolean bjmtkjckoohepynldxo;
   private static boolean btxvwrfmglozjxmubsl;
   private static class_2596<?> boqnukzywjjhwlrogmq;
   private static long bplvcsrhljnbrdcrqen;
   private static long besudeemaatrifilgof;
   private static long bwsrdwzjxrviuppbsoa;
   private static long bshmzsaktvysiuenefx = -1L;
   private static long bzloxcpsfqtbmkcpdvh;
   private static int bwifmgrvlwuvclayism;
   private static int bzmtdwzvegumadwqnht = Integer.MIN_VALUE;
   private static String beqbxiwitvyawiflfrs = "";
   private static String bkgufxuqwhybmuazioj = "unavailable";
   private static String bxzshxmhngwxxrqfdxj = "unavailable";
   private static String byzlparpucppwgmkfbe = "none";
   private static String bbcajulmsunqebuvxvc = "none";
   private static String bnemvqzniepbrdilfdp = "none";
   private static volatile String bmijsyxxzwdidtcyqbv = "none";
   private static final AtomicLong bqnjerbqzeaixmxbtnp = new AtomicLong();
   private static final IdentityHashMap<class_2596<?>, bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr> bqslkwkmsbqrtegujjv = new IdentityHashMap();

   private bbcajhubpjjjivgrnqs() {
   }

   public static void btktsyzjpevueiiqpxe() {
      class_310 var0 = class_310.method_1551();
      class_2535 var1 = var0.method_1562() == null ? null : var0.method_1562().method_48296();
      synchronized (bjgjtdravwclrmhkdpq) {
         if (connection != var1 || brtrqdjaojhkiehriqq != var0.field_1724 || bqvfnbleutdmpguxhqn != var0.field_1687) {
            connection = var1;
            brtrqdjaojhkiehriqq = var0.field_1724;
            bqvfnbleutdmpguxhqn = var0.field_1687;
            bplvcsrhljnbrdcrqen++;
            bspgfkwxhbdnftwgmqz.clear();
            bqslkwkmsbqrtegujjv.clear();
            bcqwvmrqlfkmjsdyoin.clear();
            bcgiwvbqywspznquudu.clear();
            bbzwpesrngxfkrbsoyo.clear();
            bsvvbzglinwrcpxtkcd.bupjcdexpmkvgzzrtxp();
            bigmxxxerpovqzffkhy = Integer.MIN_VALUE;
            bhmadtgpxusluewpdim = false;
            bvbzffmetvefbuehoxm = false;
            blxjrcewtcibqhyuunx.bupjcdexpmkvgzzrtxp();
            belducuddeehszdxnfy.bfxqezogxjgsojjjzvw(connection, bplvcsrhljnbrdcrqen);
            bokzuoupblmdbojzoip = 0L;
            bzlmodmnezhjdekfdff = new bnsscseeihlhsaogcxy(1024);
            bzmtdwzvegumadwqnht = Integer.MIN_VALUE;
            btxvwrfmglozjxmubsl = false;
            boqnukzywjjhwlrogmq = null;
            bwsrdwzjxrviuppbsoa = 0L;
            bshmzsaktvysiuenefx = -1L;
            byhxajrnqieltrhpigt();
            byulykeufmoxkldhaiw.betqbtmzvvdkgfeyvpn();
            bzlmodmnezhjdekfdff.bqvdvpmbaqjnapcphxm("session", "epoch=" + bplvcsrhljnbrdcrqen + " connection=" + (var1 != null));
         }

         bwifmgrvlwuvclayism = var0.field_1724 == null ? 0 : var0.field_1724.field_6012;
         beqbxiwitvyawiflfrs = var0.field_1724 == null ? "" : var0.field_1724.method_5477().getString();
         com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd var3 = com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd.btymdqxjkevqtrjoquf();
         boolean var4 = var3 != null
            && var3.bajxpencdtmlmbbkhge()
            && com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj != null
            && com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
               .bzcgqmklwfcuxwwhrfq()
               .stream()
               .anyMatch(var0x -> var0x.blnkycjhotsdbmeggss() && bdjqzsynrxgsvxismlv.contains(var0x.bbmhjtpwzmcvrguvfwy()));
         if (var4 != bjmtkjckoohepynldxo) {
            bsvvbzglinwrcpxtkcd.bupjcdexpmkvgzzrtxp();
         }

         bjmtkjckoohepynldxo = var4;
         if (bjmtkjckoohepynldxo) {
            if (bzmtdwzvegumadwqnht == Integer.MIN_VALUE || bwifmgrvlwuvclayism - bzmtdwzvegumadwqnht >= 10 || bwifmgrvlwuvclayism < bzmtdwzvegumadwqnht) {
               bkgufxuqwhybmuazioj = bgiqrddudlmsxhtjoxx();
               bzmtdwzvegumadwqnht = bwifmgrvlwuvclayism;
            }

            bxzshxmhngwxxrqfdxj = var0.field_1724 == null
               ? "no player"
               : "tick="
                  + bwifmgrvlwuvclayism
                  + " gliding="
                  + var0.field_1724.method_6128()
                  + " grounded="
                  + var0.field_1724.method_24828()
                  + " slot="
                  + var0.field_1724.method_31548().method_67532()
                  + " main="
                  + var0.field_1724.method_6047().method_7909()
                  + " offhand="
                  + var0.field_1724.method_6079().method_7909()
                  + " pos="
                  + var0.field_1724.method_73189();
            bzlmodmnezhjdekfdff.bqvdvpmbaqjnapcphxm(
               "client-tick", "epoch=" + bplvcsrhljnbrdcrqen + " tick=" + bwifmgrvlwuvclayism + " order=" + blxjrcewtcibqhyuunx.bcxkvnskxeouykfwkxs()
            );
         }
      }

      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bejnpfjcwmdtbantmfv();
   }

   public static boolean bvfoznfswbaccclwzyt() {
      synchronized (bjgjtdravwclrmhkdpq) {
         return connection != null && blxjrcewtcibqhyuunx.bexdktivhsvouzjagxk();
      }
   }

   public static boolean bsxubcxqdnuuobulofm(Object var0, Object var1, Object var2) {
      synchronized (bjgjtdravwclrmhkdpq) {
         return var2 != null
            && var2 == connection
            && var0 == brtrqdjaojhkiehriqq
            && var1 == bqvfnbleutdmpguxhqn
            && belducuddeehszdxnfy.bvvjsfohvxmiundfxqx(var2, bplvcsrhljnbrdcrqen)
            && blxjrcewtcibqhyuunx.bexdktivhsvouzjagxk();
      }
   }

   public static boolean bvylopsoacxxgevsmur() {
      synchronized (bjgjtdravwclrmhkdpq) {
         return connection != null && blxjrcewtcibqhyuunx.bpaxhucotbnkhtddyrm();
      }
   }

   public static boolean bgrghgjujnnndswdext() {
      synchronized (bjgjtdravwclrmhkdpq) {
         return connection != null && blxjrcewtcibqhyuunx.bpaxhucotbnkhtddyrm();
      }
   }

   public static bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv bizoxthmgsbrftvbqjg() {
      synchronized (bjgjtdravwclrmhkdpq) {
         return connection == null
            ? null
            : new bhvdvppnlbjgaonttre.bkctflqpmnptkckehdv(
               brtrqdjaojhkiehriqq, bqvfnbleutdmpguxhqn, connection, bplvcsrhljnbrdcrqen, besudeemaatrifilgof, bwifmgrvlwuvclayism
            );
      }
   }

   public static byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv bexxcvalmimaonibfwg() {
      synchronized (bjgjtdravwclrmhkdpq) {
         return connection == null
            ? null
            : new byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv(connection, bplvcsrhljnbrdcrqen, besudeemaatrifilgof, bwsrdwzjxrviuppbsoa);
      }
   }

   public static boolean benumylyzzmtucdkghr(byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var0) {
      synchronized (bjgjtdravwclrmhkdpq) {
         return byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv(var0, connection, bplvcsrhljnbrdcrqen, bshmzsaktvysiuenefx, bwsrdwzjxrviuppbsoa);
      }
   }

   public static void bfxqezogxjgsojjjzvw(class_2535 var0, class_2596<?> var1) {
      if (var1 != null && bgqurtxjxahwllrsdlj(var1) == bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.ATTACK) {
         com.bulletclient.client.module.modules.combat.bpzotoruksazpirqayu.bkctflqpmnptkckehdv(var0, var1);
      }

      if (var1 != null) {
         boolean var2 = false;
         synchronized (bjgjtdravwclrmhkdpq) {
            if (var0 != connection) {
               return;
            }

            bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr var4 = (bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr)bspgfkwxhbdnftwgmqz.get(var1);
            bnnsuicjspczfbvvgfu();
            if (var1 instanceof class_9836) {
               bkctflqpmnptkckehdv(
                  "generated",
                  var1,
                  new bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr(
                     bplvcsrhljnbrdcrqen,
                     ++besudeemaatrifilgof,
                     bwifmgrvlwuvclayism,
                     byulykeufmoxkldhaiw.owner(),
                     "singleton boundary; queued origin not matched"
                  ),
                  ""
               );
               return;
            }

            if (var4 == null) {
               var2 = true;
               String var5 = var1 instanceof class_2868 var6
                  ? byulykeufmoxkldhaiw.bssjifcbliuubueddkh(brtrqdjaojhkiehriqq, bqvfnbleutdmpguxhqn, var6.method_12442())
                  : "none";
               var4 = new bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr(
                  bplvcsrhljnbrdcrqen, ++besudeemaatrifilgof, bwifmgrvlwuvclayism, byulykeufmoxkldhaiw.owner(), var5
               );
               bspgfkwxhbdnftwgmqz.put(var1, var4);
               bcqwvmrqlfkmjsdyoin.addLast(new bbcajhubpjjjivgrnqs.bkctflqpmnptkckehdv(var1, var4));
               if (bgqurtxjxahwllrsdlj(var1) == bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.ATTACK) {
                  com.bulletclient.client.module.modules.combat.bpzotoruksazpirqayu.bkctflqpmnptkckehdv(
                     brtrqdjaojhkiehriqq, bqvfnbleutdmpguxhqn, var0, var1, bplvcsrhljnbrdcrqen, var4.id(), var4.owner(), bwifmgrvlwuvclayism
                  );
               }

               if (bgqurtxjxahwllrsdlj(var1) == bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.ATTACK) {
                  com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(var0, var1, bplvcsrhljnbrdcrqen, var4.id());
               }

               com.bulletclient.client.module.modules.combat.mace.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(
                  brtrqdjaojhkiehriqq, bqvfnbleutdmpguxhqn, var0, var1, bplvcsrhljnbrdcrqen, var4.id(), bwifmgrvlwuvclayism
               );

               while (bcqwvmrqlfkmjsdyoin.size() > 2048) {
                  bbcajhubpjjjivgrnqs.bkctflqpmnptkckehdv var9 = (bbcajhubpjjjivgrnqs.bkctflqpmnptkckehdv)bcqwvmrqlfkmjsdyoin.removeFirst();
                  if (bspgfkwxhbdnftwgmqz.get(var9.packet()) == var9.origin()) {
                     if (bxdqzobyltkxlokvcvp(var9.packet())) {
                        bqslkwkmsbqrtegujjv.put(var9.packet(), var9.origin());
                     } else {
                        bspgfkwxhbdnftwgmqz.remove(var9.packet());
                     }
                  }
               }
            }

            if (var1 instanceof class_2886) {
               com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd.bkctflqpmnptkckehdv(var0, var1, var4.owner());
            }

            bkctflqpmnptkckehdv("generated", var1, var4, "");
         }

         if (var2) {
            com.bulletclient.client.module.modules.combat.bupjcdexpmkvgzzrtxp.bkctflqpmnptkckehdv(var0, var1);
         }
      }
   }

   public static void bvvjsfohvxmiundfxqx(class_2535 var0, class_2596<?> var1) {
      com.bulletclient.client.module.modules.combat.mace.bvvjsfohvxmiundfxqx.bvvjsfohvxmiundfxqx(var0, var1);
      com.bulletclient.client.module.modules.combat.bpzotoruksazpirqayu.bfxqezogxjgsojjjzvw(var0, var1);
      synchronized (bjgjtdravwclrmhkdpq) {
         if (var0 == connection) {
            bkctflqpmnptkckehdv("captured", var1, (bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr)bspgfkwxhbdnftwgmqz.get(var1), "FakeLag held locally");
         }
      }
   }

   public static void bsxubcxqdnuuobulofm(class_2535 var0, class_2596<?> var1) {
      Object var2;
      Object var3;
      long var4;
      long var6;
      bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr var8;
      synchronized (bjgjtdravwclrmhkdpq) {
         if (var0 != connection || var1 == null) {
            return;
         }

         bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr var10 = (bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr)bspgfkwxhbdnftwgmqz.get(var1);
         if (var10 != null && var10.epoch() != bplvcsrhljnbrdcrqen) {
            var10 = null;
         }

         var2 = brtrqdjaojhkiehriqq;
         var3 = bqvfnbleutdmpguxhqn;
         var4 = bplvcsrhljnbrdcrqen;
         var6 = bwifmgrvlwuvclayism;
         var8 = var10;
         String var11 = var10 == null ? "Unrecorded / unknown" : var10.owner();
         bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv var12 = bgqurtxjxahwllrsdlj(var1);
         if (var10 != null && var1 instanceof class_2885 var13) {
            com.bulletclient.client.module.modules.combat.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
               brtrqdjaojhkiehriqq, bqvfnbleutdmpguxhqn, var0, bplvcsrhljnbrdcrqen, var10.id(), var10.tick(), bwifmgrvlwuvclayism, var13
            );
         }

         long var20 = ++bokzuoupblmdbojzoip;
         if (var20 <= 0L) {
            belducuddeehszdxnfy.bfxqezogxjgsojjjzvw(connection, bplvcsrhljnbrdcrqen);
         } else {
            belducuddeehszdxnfy.bkctflqpmnptkckehdv(
               var0,
               bplvcsrhljnbrdcrqen,
               var12 == bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.ATTACK
                  ? bctkatfrdasskhdpzai.bkctflqpmnptkckehdv.ATTACK
                  : (
                     var12 == bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.INTERACT
                        ? bctkatfrdasskhdpzai.bkctflqpmnptkckehdv.ENTITY_INTERACTION
                        : (
                           var1 instanceof class_2885
                              ? bctkatfrdasskhdpzai.bkctflqpmnptkckehdv.PLACE
                              : (
                                 var12 == bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.TICK_END
                                    ? bctkatfrdasskhdpzai.bkctflqpmnptkckehdv.TICK_END
                                    : bctkatfrdasskhdpzai.bkctflqpmnptkckehdv.OTHER
                              )
                        )
                  )
            );
         }

         if (var1 instanceof class_2793) {
            btxvwrfmglozjxmubsl = true;
         }

         boolean var15 = var12 == bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.MOVE && !btxvwrfmglozjxmubsl && var1 != boqnukzywjjhwlrogmq;
         if (var12 == bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.MOVE) {
            boqnukzywjjhwlrogmq = var1;
            btxvwrfmglozjxmubsl = false;
         }

         String var16 = blxjrcewtcibqhyuunx.bkctflqpmnptkckehdv(var12, var15);
         if (blxjrcewtcibqhyuunx.bexdktivhsvouzjagxk()) {
            byhxajrnqieltrhpigt();
         }

         switch (var12) {
            case USE:
            case INTERACT:
               byzlparpucppwgmkfbe = var11;
               break;
            case ATTACK:
               bbcajulmsunqebuvxvc = var11;
               bwsrdwzjxrviuppbsoa++;
               bshmzsaktvysiuenefx = var10 == null ? -1L : var10.id();
               com.bulletclient.client.module.modules.combat.bpzotoruksazpirqayu.bkctflqpmnptkckehdv(
                  brtrqdjaojhkiehriqq, bqvfnbleutdmpguxhqn, var0, var1, bplvcsrhljnbrdcrqen, bshmzsaktvysiuenefx, bwsrdwzjxrviuppbsoa, bwifmgrvlwuvclayism
               );
               com.bulletclient.client.module.modules.combat.mace.bvvjsfohvxmiundfxqx.benumylyzzmtucdkghr(
                  brtrqdjaojhkiehriqq, bqvfnbleutdmpguxhqn, var0, var1, bplvcsrhljnbrdcrqen, bshmzsaktvysiuenefx, bwsrdwzjxrviuppbsoa, bwifmgrvlwuvclayism
               );
               break;
            case COMMAND:
               bnemvqzniepbrdilfdp = var11;
         }

         if (!var16.isEmpty()) {
            String var17 = bnsscseeihlhsaogcxy.btewvctgzwuxdhjclwb(
               "tick="
                  + bwifmgrvlwuvclayism
                  + " slotOwner="
                  + var11
                  + " slotIntent="
                  + (var10 == null ? "unknown" : var10.slotIntent())
                  + " prior="
                  + var16
                  + " rightClickOwner="
                  + byzlparpucppwgmkfbe
                  + " attackOwner="
                  + bbcajulmsunqebuvxvc
                  + " commandOwner="
                  + bnemvqzniepbrdilfdp,
               600
            );
            bcgiwvbqywspznquudu.addLast(var17);

            while (bcgiwvbqywspznquudu.size() > 10) {
               bcgiwvbqywspznquudu.removeFirst();
            }

            bzlmodmnezhjdekfdff.bqvdvpmbaqjnapcphxm("order-candidate", var17);
         }

         bkctflqpmnptkckehdv(
            "admitted",
            var1,
            var10,
            "order=" + blxjrcewtcibqhyuunx.bcxkvnskxeouykfwkxs() + (var12 == bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.MOVE ? " credibleReset=" + var15 : "")
         );
         if (var1 instanceof class_2886) {
            com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd.bkctflqpmnptkckehdv(var0, var1);
         }

         if (var12 == bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.TICK_END) {
            com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd.bkctflqpmnptkckehdv(var0, blxjrcewtcibqhyuunx.bexdktivhsvouzjagxk());
         }

         if (var20 > 0L && (var12 == bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.ATTACK || var12 == bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.TICK_END)) {
            com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv(
               var0,
               var1,
               bplvcsrhljnbrdcrqen,
               var10 == null ? -1L : var10.id(),
               var20,
               var12 == bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.ATTACK,
               var12 == bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.TICK_END
            );
         }
      }

      com.bulletclient.client.module.modules.combat.bupjcdexpmkvgzzrtxp.benumylyzzmtucdkghr(var0, var1);
      if (var8 != null && var1 instanceof class_2885) {
         com.bulletclient.client.module.modules.combat.befdkyxdvwlsgqbwruu.bkctflqpmnptkckehdv(var2, var3, var0, var4, var8.id(), var8.tick(), var6, var1);
         com.bulletclient.client.module.modules.player.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr(var2, var3, var0, var4, var8.id(), var8.tick(), var6, var1);
      }

      brrfswgehnjyvsidgjf.bduerghvnfxovuowvek(var0, var1);
   }

   public static void bzujzkwqutjsgvveokp(String var0, String var1) {
      synchronized (bjgjtdravwclrmhkdpq) {
         if (bjmtkjckoohepynldxo) {
            bzlmodmnezhjdekfdff.bqvdvpmbaqjnapcphxm(var0, var1);
         }
      }
   }

   public static void bgwhwihbukxgcmfkmlw(class_2535 var0, class_2596<?> var1) {
      if (var0 != null && var1 != null) {
         synchronized (bjgjtdravwclrmhkdpq) {
            bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr var3 = (bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr)bspgfkwxhbdnftwgmqz.get(var1);
            com.bulletclient.client.module.modules.combat.bpzotoruksazpirqayu.bfxqezogxjgsojjjzvw(var0, var1, bwifmgrvlwuvclayism);
            com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.benumylyzzmtucdkghr(
               var0, var1, var3 == null ? -1L : var3.id(), var3 == null ? -1L : var3.epoch()
            );
            com.bulletclient.client.module.modules.combat.mace.bvvjsfohvxmiundfxqx.bfxqezogxjgsojjjzvw(
               var0, var1, var3 == null ? -1L : var3.epoch(), var3 == null ? -1L : var3.id()
            );
            if (var0 == connection) {
               bkctflqpmnptkckehdv("dropped", var1, var3, "permanently removed from local queue; not an admission");
            }

            bnnsuicjspczfbvvgfu();
         }
      }
   }

   private static boolean bxdqzobyltkxlokvcvp(class_2596<?> var0) {
      return com.bulletclient.client.module.modules.combat.bpzotoruksazpirqayu.bobwzwehhhdsnmvhjhg(var0)
         || com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bupjcdexpmkvgzzrtxp(var0);
   }

   private static void bnnsuicjspczfbvvgfu() {
      Iterator var0 = bqslkwkmsbqrtegujjv.entrySet().iterator();

      while (var0.hasNext()) {
         Entry var1 = (Entry)var0.next();
         if (!bxdqzobyltkxlokvcvp((class_2596<?>)var1.getKey())) {
            if (bspgfkwxhbdnftwgmqz.get(var1.getKey()) == var1.getValue()) {
               bspgfkwxhbdnftwgmqz.remove(var1.getKey());
            }

            var0.remove();
         }
      }
   }

   public static void bhxqotgssmnhsolyerz(class_2561 var0) {
      if (var0 != null) {
         String var1;
         String var2;
         synchronized (bjgjtdravwclrmhkdpq) {
            String var4 = bnsscseeihlhsaogcxy.bdmvtagzavpyabgrtov(var0.getString(), beqbxiwitvyawiflfrs);
            if (var4 == null || !bjmtkjckoohepynldxo) {
               return;
            }

            bzlmodmnezhjdekfdff.bqvdvpmbaqjnapcphxm("own-anticheat-flag", var4);
            var2 = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSSSSSSSS").withZone(ZoneOffset.UTC).format(Instant.now())
               + String.format("_%020d", ++besudeemaatrifilgof);
            var1 = bimobfjadcpavqmkrgb(var2, var4);
         }

         try {
            bbgqmpjmffovorzebkv.execute(() -> {
               try {
                  bpzotoruksazpirqayu.bkctflqpmnptkckehdv(bhsinkfxxohggdbrajd, var2, var1);
                  bmijsyxxzwdidtcyqbv = "none";
                  bcbazzibbyehjggodax("[Bullet] Anticheat report saved for automatic Codex review.");
               } catch (Exception var3) {
                  bmijsyxxzwdidtcyqbv = bnsscseeihlhsaogcxy.btewvctgzwuxdhjclwb(var3.getClass().getSimpleName() + ": " + var3.getMessage(), 180);
                  bcbazzibbyehjggodax("[Bullet] Combat report could not be saved: " + bmijsyxxzwdidtcyqbv);
               }
            });
         } catch (RejectedExecutionException var6) {
            bmijsyxxzwdidtcyqbv = "Report queue full; capture " + var2 + " could not be saved";
            bcbazzibbyehjggodax("[Bullet] " + bmijsyxxzwdidtcyqbv);
         }
      }
   }

   private static void bcbazzibbyehjggodax(String var0) {
      long var1 = System.nanoTime();
      long var3 = bqnjerbqzeaixmxbtnp.get();
      if ((var3 == 0L || var1 - var3 >= 30000000000L) && bqnjerbqzeaixmxbtnp.compareAndSet(var3, var1)) {
         class_310 var5 = class_310.method_1551();
         var5.execute(() -> {
            if (var5.field_1724 != null) {
               var5.field_1705.method_1743().method_1812(class_2561.method_43470(var0));
            }
         });
      }
   }

   private static String bimobfjadcpavqmkrgb(String var0, String var1) {
      com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd var2 = com.bulletclient.client.module.modules.combat.barmyywqevseuzkmjfd.btymdqxjkevqtrjoquf();
      if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj != null) {
         bkgufxuqwhybmuazioj = bgiqrddudlmsxhtjoxx();
      }

      StringBuilder var3 = new StringBuilder("Bullet combat diagnostic report v1\n");
      var3.append("captureId=").append(var0).append('\n');
      var3.append("capturedUtc=").append(Instant.now()).append('\n');
      var3.append("minecraft=").append(buuuwxrkhcvqfgqfdsm.bjihiaqmruypcxsgtcj()).append("; Grim version/configuration=unknown\n");
      var3.append("Evidence: generated/captured/local pre-channel admission; no wire timing or server ACK.\n");
      var3.append("Attribution: module scopes and deferred selection intent, not proof of a server violation.\n");
      var3.append("Boundary model: conservative current public Grim; teleport/duplicate handling is uncertain.\n");
      var3.append("flag=").append(bnsscseeihlhsaogcxy.btewvctgzwuxdhjclwb(var1, 800)).append('\n');
      var3.append("stateAtClientTick=").append(bnsscseeihlhsaogcxy.btewvctgzwuxdhjclwb(bxzshxmhngwxxrqfdxj, 800)).append('\n');
      var3.append("equipmentAtFlag=").append(var2 == null ? "absent" : var2.bpqukrznsehyzebyjft()).append('\n');
      var3.append("macePvPEnabled=").append(bdnavkswbrnwaximhdg()).append('\n');
      var3.append("writerPreviousError=").append(bmijsyxxzwdidtcyqbv).append('\n');
      com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv var4 = com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv.bfcdnmjvbnbkzilyjxm();
      var3.append("autoMaceGateDecisions=")
         .append(var4 == null ? "absent" : bnsscseeihlhsaogcxy.btewvctgzwuxdhjclwb(var4.bwovtzpbrsxuwycxmfp(), 1800))
         .append('\n');
      var3.append("scaffoldState=").append(bbwuwqtbyllaynalkzi()).append('\n');
      var3.append("enabledModulesAndSettings=").append(bnsscseeihlhsaogcxy.btewvctgzwuxdhjclwb(bkgufxuqwhybmuazioj, 5000)).append('\n');
      var3.append("macePvPModulesAndSettings=").append(bebvbgmuxhztwibmxke()).append('\n');
      List var5 = bzlmodmnezhjdekfdff.bgqtryiycsrotboqiyi();
      return bckipyeezrozxhdqzvm.bkctflqpmnptkckehdv(
         var3.toString(),
         List.copyOf(bbzwpesrngxfkrbsoyo),
         var5.subList(Math.max(0, var5.size() - 36), var5.size()),
         List.copyOf(bcgiwvbqywspznquudu),
         bsvvbzglinwrcpxtkcd.bczknovkvnazmiycigh(),
         bsvvbzglinwrcpxtkcd.bxfvsutojykcbbsytkx()
      );
   }

   private static String bgiqrddudlmsxhtjoxx() {
      StringBuilder var0 = new StringBuilder();

      for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
         .bzcgqmklwfcuxwwhrfq()) {
         if (var2.blnkycjhotsdbmeggss() && bdjqzsynrxgsvxismlv.contains(var2.bbmhjtpwzmcvrguvfwy())) {
            var0.append(var2.bbmhjtpwzmcvrguvfwy()).append('{');

            for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var4 : var2.brunfjlqjtmxsooqzzx()) {
               var0.append(var4.id()).append('=').append(var4.brlqdiqbzxptcpxnwgb()).append(';');
            }

            var0.append("} ");
         }
      }

      return bnsscseeihlhsaogcxy.btewvctgzwuxdhjclwb(var0.toString(), 5000);
   }

   private static void bkctflqpmnptkckehdv(String var0, class_2596<?> var1, bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr var2, String var3) {
      if (bjmtkjckoohepynldxo
         && (
            bgqurtxjxahwllrsdlj(var1) != bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.OTHER
               || var1 instanceof class_2793
               || var1 instanceof class_2879
               || var1 instanceof class_2851
               || var1 instanceof class_2846 var4 && var4.method_12363() == class_2847.field_63165
         )) {
         String var8 = "event="
            + ++bzloxcpsfqtbmkcpdvh
            + " epoch="
            + bplvcsrhljnbrdcrqen
            + " generatedId="
            + String.valueOf(var2 == null ? "unlinked" : var2.id())
            + " generatedTick="
            + String.valueOf(var2 == null ? "unknown" : var2.tick())
            + " localTick="
            + bwifmgrvlwuvclayism
            + " packet="
            + var1.getClass().getSimpleName()
            + (var1 instanceof class_2846 var5 ? "." + var5.method_12363() : "")
            + " owner="
            + (var2 == null ? "Unrecorded / unknown" : var2.owner())
            + " intent="
            + (var2 == null ? "unknown" : var2.slotIntent())
            + " "
            + var3;
         bzlmodmnezhjdekfdff.bqvdvpmbaqjnapcphxm(var0, var8);
         String var9 = bduerghvnfxovuowvek(var1);
         if (!var9.isEmpty()) {
            bzlmodmnezhjdekfdff.bqvdvpmbaqjnapcphxm(
               var0 + "-pose", "event=" + bzloxcpsfqtbmkcpdvh + " " + var9 + " owner=" + (var2 == null ? "Unrecorded / unknown" : var2.owner())
            );
         }

         String var6 = barmyywqevseuzkmjfd(var1);
         if (!var6.isEmpty()) {
            bzlmodmnezhjdekfdff.bqvdvpmbaqjnapcphxm(var0 + "-geometry", "event=" + bzloxcpsfqtbmkcpdvh + " " + var6);
         }

         if (var0.equals("admitted")) {
            bkctflqpmnptkckehdv(var1, var0 + " " + var8 + " " + var9 + " " + var6);
         }

         if (var0.equals("admitted")) {
            if (var1 instanceof class_2828 var7) {
               bsvvbzglinwrcpxtkcd.bkctflqpmnptkckehdv(var7.method_36172(), var7.method_12271(Float.NaN), var7.method_12270(Float.NaN));
            } else if (var1 instanceof class_2851) {
               bsvvbzglinwrcpxtkcd.bwsrtfwoupxrakocijp("tick=" + bwifmgrvlwuvclayism + " " + var9);
            } else if (var1 instanceof class_2885) {
               bsvvbzglinwrcpxtkcd.bsxubcxqdnuuobulofm(var8, var9, bbwuwqtbyllaynalkzi());
            }
         }
      }
   }

   private static String bdnavkswbrnwaximhdg() {
      if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj == null) {
         return "unavailable";
      } else {
         StringBuilder var0 = new StringBuilder();

         for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
            .bzcgqmklwfcuxwwhrfq()) {
            if (bzyvikkojbtqordhbvn.contains(var2.bbmhjtpwzmcvrguvfwy())) {
               var0.append(var2.bbmhjtpwzmcvrguvfwy()).append('=').append(var2.blnkycjhotsdbmeggss()).append(';');
            }
         }

         return var0.toString();
      }
   }

   private static String bebvbgmuxhztwibmxke() {
      if (com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj == null) {
         return "unavailable";
      } else {
         StringBuilder var0 = new StringBuilder();

         for (com.bulletclient.client.module.bvvjsfohvxmiundfxqx var2 : com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj
            .bzcgqmklwfcuxwwhrfq()) {
            if (bzyvikkojbtqordhbvn.contains(var2.bbmhjtpwzmcvrguvfwy())) {
               var0.append(var2.bbmhjtpwzmcvrguvfwy()).append("{enabled=").append(var2.blnkycjhotsdbmeggss()).append(';');

               for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var4 : var2.brunfjlqjtmxsooqzzx()) {
                  var0.append(var4.id()).append('=').append(var4.brlqdiqbzxptcpxnwgb()).append(';');
               }

               var0.append("} ");
            }
         }

         return bnsscseeihlhsaogcxy.btewvctgzwuxdhjclwb(var0.toString(), 8000);
      }
   }

   private static void bkctflqpmnptkckehdv(class_2596<?> var0, String var1) {
      bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv var2 = bgqurtxjxahwllrsdlj(var0);
      boolean var3 = var2 != bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.MOVE
            && var2 != bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.TICK_END
            && var2 != bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.OTHER
         || var0 instanceof class_2879;
      if (var3) {
         bigmxxxerpovqzffkhy = bwifmgrvlwuvclayism;
         bhmadtgpxusluewpdim = true;
         bvbzffmetvefbuehoxm = true;
      } else {
         boolean var4 = bwifmgrvlwuvclayism >= bigmxxxerpovqzffkhy && (long)bwifmgrvlwuvclayism - bigmxxxerpovqzffkhy <= 2L;
         if (var2 == bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.MOVE && bvbzffmetvefbuehoxm && var4) {
            bvbzffmetvefbuehoxm = false;
         } else {
            if (var2 != bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.TICK_END || !bhmadtgpxusluewpdim || !var4) {
               return;
            }

            bhmadtgpxusluewpdim = false;
         }
      }

      if (bbzwpesrngxfkrbsoyo.size() == 64) {
         bbzwpesrngxfkrbsoyo.removeFirst();
      }

      bbzwpesrngxfkrbsoyo.addLast(bnsscseeihlhsaogcxy.btewvctgzwuxdhjclwb(var1, 1400));
   }

   private static String bbwuwqtbyllaynalkzi() {
      com.bulletclient.client.module.modules.movement.bvvjsfohvxmiundfxqx var0 = com.bulletclient.client.module.modules.movement.bvvjsfohvxmiundfxqx.bnfzgyepmwkfytncqnv();
      return var0 == null ? "unavailable" : bnsscseeihlhsaogcxy.btewvctgzwuxdhjclwb(var0.bmvzrzkeketbzabjbig(), 600);
   }

   private static String bduerghvnfxovuowvek(class_2596<?> var0) {
      if (var0 instanceof class_2851 var13) {
         class_10185 var14 = var13.comp_3139();
         return "input="
            + var14.comp_3159()
            + ","
            + var14.comp_3160()
            + ","
            + var14.comp_3161()
            + ","
            + var14.comp_3162()
            + " jump="
            + var14.comp_3163()
            + " shift="
            + var14.comp_3164()
            + " sprint="
            + var14.comp_3165();
      } else {
         bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv var1 = bgqurtxjxahwllrsdlj(var0);
         if (var1 != bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.MOVE
            && var1 != bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.USE
            && var1 != bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.ATTACK) {
            return "";
         } else {
            String var2 = var0 instanceof class_2828 var4
               ? "packetLook="
                  + var4.method_12271(Float.NaN)
                  + ","
                  + var4.method_12270(Float.NaN)
                  + " hasPos="
                  + var4.method_36171()
                  + " hasRot="
                  + var4.method_36172()
                  + " ground="
                  + var4.method_12273()
                  + " collision="
                  + var4.method_61225()
               : (var0 instanceof class_2886 var3 ? "packetLook=" + var3.method_60586() + "," + var3.method_60587() : "packetLook=absent");
            Integer var15 = bimjbuciowzntxemaum.btaomodwytqnozbssan(var0);
            class_310 var16 = class_310.method_1551();
            if (var16.method_18854()
               && var16.field_1724 != null
               && var16.field_1687 != null
               && var16.field_1724 == brtrqdjaojhkiehriqq
               && var16.field_1687 == bqvfnbleutdmpguxhqn
               && var16.method_1562() != null
               && var16.method_1562().method_48296() == connection) {
               bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var5 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
               boolean var6 = bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy();
               com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv var7 = com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv.bfcdnmjvbnbkzilyjxm();
               String var8 = var5 == null ? "incomplete" : var5.yaw() + "," + var5.pitch();
               String var9 = var6
                  ? bdouxrpiozhfqfxdiem.bedcfyfrsffjtekvrji() + "," + bdouxrpiozhfqfxdiem.bkbywhjeernwrivvvnq()
                  : var16.field_1724.method_36454() + "," + var16.field_1724.method_36455();
               String var10 = var16.field_1765 instanceof class_3966 var11
                  ? var11.method_17782().method_5628() + ":" + class_7923.field_41177.method_10221(var11.method_17782().method_5864())
                  : "none";
               String var17 = "absent";
               if (var15 != null) {
                  class_1297 var18 = var16.field_1687.method_8469(var15);
                  var17 = var15 + ":" + (var18 == null ? "unavailable" : class_7923.field_41177.method_10221(var18.method_5864()));
               }

               return var2
                  + " dispatchedLook="
                  + var8
                  + " playerLook="
                  + var16.field_1724.method_36454()
                  + ","
                  + var16.field_1724.method_36455()
                  + ","
                  + var16.field_1724.method_5791()
                  + " cameraReferenceLook="
                  + var9
                  + " cameraReferenceSource="
                  + (var6 ? "basisCapture" : "currentPlayerFields")
                  + " slot="
                  + var16.field_1724.method_31548().method_67532()
                  + " held="
                  + class_7923.field_41178.method_10221(var16.field_1724.method_6047().method_7909())
                  + " basis="
                  + var6
                  + ":"
                  + bdouxrpiozhfqfxdiem.bmwnpivzwziobrkmugp()
                  + ","
                  + bdouxrpiozhfqfxdiem.bxqfvzmycmxrbmljegc()
                  + " autoMace="
                  + bnsscseeihlhsaogcxy.btewvctgzwuxdhjclwb(var7 == null ? "absent" : var7.bmvzrzkeketbzabjbig(), 100)
                  + " dispatchedEye="
                  + (var5 == null ? "incomplete" : var5.x() + "," + (var5.y() + var5.eyeHeight()) + "," + var5.z())
                  + " currentHitResult="
                  + var10
                  + " packetTarget="
                  + var17;
            } else {
               return var2 + (var15 != null ? " packetTargetId=" + var15 : "") + " liveSample=unavailable";
            }
         }
      }
   }

   private static String barmyywqevseuzkmjfd(class_2596<?> var0) {
      Integer var1 = bimjbuciowzntxemaum.btaomodwytqnozbssan(var0);
      if (var1 == null) {
         return "";
      } else {
         class_310 var2 = class_310.method_1551();
         if (var2.method_18854()
            && var2.field_1724 != null
            && var2.field_1687 != null
            && var2.field_1724 == brtrqdjaojhkiehriqq
            && var2.field_1687 == bqvfnbleutdmpguxhqn
            && var2.method_1562() != null
            && var2.method_1562().method_48296() == connection) {
            class_1297 var3 = var2.field_1687.method_8469(var1);
            if (var3 == null) {
               return "target=" + var1 + " geometry=unavailable";
            } else {
               String var4 = var2.field_1765 instanceof class_3966 var5 && var5.method_17782() == var3 ? var5.method_17784().toString() : "unavailable";
               return "target="
                  + var1
                  + " position="
                  + var3.method_73189()
                  + " aabb="
                  + var3.method_5829()
                  + " liveEye="
                  + var2.field_1724.method_33571()
                  + " nativeSelectedRange="
                  + bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var2.field_1724, var2.field_1724.method_6047()).method_76739(var2.field_1724)
                  + " currentHitVec="
                  + var4;
            }
         } else {
            return "";
         }
      }
   }

   private static bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv bgqurtxjxahwllrsdlj(class_2596<?> var0) {
      if (var0 instanceof class_2886 || var0 instanceof class_2885) {
         return bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.USE;
      } else if (bimjbuciowzntxemaum.bobwzwehhhdsnmvhjhg(var0)) {
         return bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.ATTACK;
      } else if (var0 instanceof class_2846 var1 && var1.method_12363() == class_2847.field_63165) {
         return bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.ATTACK;
      } else if (var0 instanceof class_2824) {
         return bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.INTERACT;
      } else if (var0 instanceof class_2868) {
         return bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.SLOT;
      } else if (var0 instanceof class_2828) {
         return bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.MOVE;
      } else if (var0 instanceof class_9836) {
         return bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.TICK_END;
      } else if (var0 instanceof class_2848) {
         return bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.COMMAND;
      } else if (var0 instanceof class_2846 var2 && var2.method_12363() == class_2847.field_12974) {
         return bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.RELEASE;
      } else {
         return var0 instanceof class_2813 ? bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.INVENTORY : bpcaafykuvdwwxmcvcg.bkctflqpmnptkckehdv.OTHER;
      }
   }

   private static void byhxajrnqieltrhpigt() {
      bnemvqzniepbrdilfdp = "none";
      bbcajulmsunqebuvxvc = "none";
      byzlparpucppwgmkfbe = "none";
   }

   private record benumylyzzmtucdkghr(long epoch, long id, int tick, String owner, String slotIntent) {
   }

   private record bkctflqpmnptkckehdv(class_2596<?> packet, bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr origin) {
   }
}
