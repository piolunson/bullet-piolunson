package com.bulletclient.client.util.exploration;

import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_5218;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_642;
import net.minecraft.class_2902.class_2903;

public final class bvvjsfohvxmiundfxqx {
   private static final int beemdzuistcnwxytvtt = 128;
   private static final int blmuwhwuiaahcvommyj = 10;
   private static final bsxubcxqdnuuobulofm basgcxavudtuuwkmyul = new bsxubcxqdnuuobulofm();
   private static final Path befbaawywirnffemgpl = FabricLoader.getInstance()
      .getConfigDir()
      .resolve("bclient")
      .resolve("private-exploration")
      .resolve("exploration-v1.bin");
   private static final ExecutorService bsktdjaomiriqulzdmp = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "Bullet exploration storage");
      var1.setDaemon(true);
      return var1;
   });
   private static final List<int[]> bmdckunellekuiwpxjl = bdpnuwsrmeyfkhwdtnp();
   private static volatile boolean btvrwoatcobuqfvjbvg;
   private static volatile boolean bqrbpzhqpsnyfeojuyd = true;
   private static volatile String bsziambeqcqecxyjfaw = "";
   private static volatile long bwtthuehvtospujpehr = -1L;
   private static final Object bwlntsyurwlmogjjzix = new Object();
   private static Future<?> bopmsnnldwajpjxrmai;
   private static boolean byxpcxtrfrrehwardle;
   private static FileChannel bjnxdfkdxhtwxxhrjmn;
   private static FileLock bpfhxnfzflraztoyxqq;
   private static Object bqvfnbleutdmpguxhqn;
   private static Object bssjifcbliuubueddkh;
   private static bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm byovhzctytgjeutqban;
   private static String baaetrwartxesdioonj;
   private static String bitmppscezlvbqtazve = UUID.randomUUID().toString();
   private static boolean bbyqkpbgykuxfyclqxa;
   private static boolean bueesckadbatsjeyhru;
   private static boolean berstdnrwyacxttvuhe;
   private static long bykmeqjnauduyuzxuiq;
   private static double bxxkpkayzulcntystie;
   private static double bkywfhgvjsedtqzyueu;
   private static int brsscgfakuaavfclqov;
   private static int bbredfhjblzrdtccetv;
   private static int bytlzlhifndfgnfrcvb;
   private static int bujdxdzcbjmbjqnopdv;
   private static int bycfvazthprawrgvodk;
   private static int blihwoxbasonkouvipc;
   private static int column;
   private static ArrayList<Integer> bipvmagefadsdwscqeq;
   private static bsxubcxqdnuuobulofm.bqvfnbleutdmpguxhqn bafaqqlkflrmxylegxj = new bsxubcxqdnuuobulofm.bqvfnbleutdmpguxhqn(
      null, List.of(), List.of(), "Exploration is disabled", -1L
   );

   private bvvjsfohvxmiundfxqx() {
   }

   public static void bkzaaigvhunbaetmviq() {
      class_310 var0 = class_310.method_1551();
      class_638 var1 = var0.field_1687;
      class_634 var2 = var0.method_1562();
      if ((var1 != bqvfnbleutdmpguxhqn || var2 != bssjifcbliuubueddkh || var0.field_1724 == null)
         && (bqvfnbleutdmpguxhqn != var1 || bssjifcbliuubueddkh != var2 || byovhzctytgjeutqban != null)) {
         bqvfnbleutdmpguxhqn = var1;
         bssjifcbliuubueddkh = var2;
         byovhzctytgjeutqban = null;
         baaetrwartxesdioonj = null;
         bbyqkpbgykuxfyclqxa = false;
         bykmeqjnauduyuzxuiq++;
         bitmppscezlvbqtazve = UUID.randomUUID().toString();
         berstdnrwyacxttvuhe = false;
         bcrjrclwthbmiqehchn();
         basgcxavudtuuwkmyul.boehnzhbdzcprgkxumw();
         bucesqkqtpivjgfahau(true);
      }
   }

   public static void bjxdqckuiesknxsfats(boolean var0) {
      bkzaaigvhunbaetmviq();
      if (btvrwoatcobuqfvjbvg && !bueesckadbatsjeyhru) {
         class_310 var1 = class_310.method_1551();
         if (var1.field_1687 != null && var1.field_1724 != null && bqvfnbleutdmpguxhqn == var1.field_1687) {
            if (baaetrwartxesdioonj == null) {
               baaetrwartxesdioonj = borvalxlozrjhuuxjgq(var1);
            }

            if (baaetrwartxesdioonj != null) {
               double var2 = var1.field_1724.method_23317();
               double var4 = var1.field_1724.method_23321();
               if (!bfxqezogxjgsojjjzvw.boqdqcsleionnxvtguc(var2, var4)) {
                  bhuxhnxxrbwerwqeisb();
               } else {
                  if (bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr(var0, berstdnrwyacxttvuhe, bxxkpkayzulcntystie, bkywfhgvjsedtqzyueu, var2, var4)) {
                     bitmppscezlvbqtazve = UUID.randomUUID().toString();
                     basgcxavudtuuwkmyul.boehnzhbdzcprgkxumw();
                     byovhzctytgjeutqban = null;
                     bcrjrclwthbmiqehchn();
                  }

                  bxxkpkayzulcntystie = var2;
                  bkywfhgvjsedtqzyueu = var4;
                  berstdnrwyacxttvuhe = true;
                  bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm var6 = new bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm(
                     bsxubcxqdnuuobulofm.bsnowosthidiawgedkk(baaetrwartxesdioonj),
                     var1.field_1687.method_27983().method_29177().toString(),
                     var0 ? "verified-v1" : bitmppscezlvbqtazve,
                     var0 ? bsxubcxqdnuuobulofm.brtrqdjaojhkiehriqq.VERIFIED : bsxubcxqdnuuobulofm.brtrqdjaojhkiehriqq.NATIVE_ESTIMATED
                  );
                  if (!var6.equals(byovhzctytgjeutqban)) {
                     byovhzctytgjeutqban = var6;
                     bykmeqjnauduyuzxuiq++;
                     bcrjrclwthbmiqehchn();
                  }

                  bbyqkpbgykuxfyclqxa = true;
                  int var7 = var1.field_1724.method_24515().method_10263() >> 4;
                  int var8 = var1.field_1724.method_24515().method_10260() >> 4;
                  if (var7 != brsscgfakuaavfclqov || var8 != bbredfhjblzrdtccetv) {
                     brsscgfakuaavfclqov = var7;
                     bbredfhjblzrdtccetv = var8;
                     bytlzlhifndfgnfrcvb = 0;
                     bipvmagefadsdwscqeq = null;
                  }
               }
            }
         }
      }
   }

   public static void baujssbvnzajnkdgfwt(boolean var0) {
      bjxdqckuiesknxsfats(var0);
      if (bzczwtgioeqvyxrgpkr()) {
         class_310 var1 = class_310.method_1551();
         bdluwaykotlusfilabl(var1);
         if (++bujdxdzcbjmbjqnopdv % 100 == 0) {
            bucesqkqtpivjgfahau(false);
         }
      }
   }

   public static boolean bzczwtgioeqvyxrgpkr() {
      class_310 var0 = class_310.method_1551();
      return bbyqkpbgykuxfyclqxa
         && btvrwoatcobuqfvjbvg
         && !bueesckadbatsjeyhru
         && byovhzctytgjeutqban != null
         && bqvfnbleutdmpguxhqn == var0.field_1687
         && bssjifcbliuubueddkh == var0.method_1562()
         && var0.field_1724 != null;
   }

   public static bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm bcaciaxuxqlupiekfmk() {
      return bzczwtgioeqvyxrgpkr() ? byovhzctytgjeutqban : null;
   }

   public static long buadwjxovchybftqykm() {
      return bykmeqjnauduyuzxuiq;
   }

   public static boolean bkctflqpmnptkckehdv(bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var0, int var1, int var2, int var3, int var4, String var5) {
      return bkctflqpmnptkckehdv(var0, var1, var2, var3, var4, var5, System.currentTimeMillis());
   }

   public static boolean bkctflqpmnptkckehdv(bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var0, int var1, int var2, int var3, int var4, String var5, long var6) {
      if (!bzczwtgioeqvyxrgpkr() || var0 == null || var0 == bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.WAYPOINT) {
         return false;
      } else if (var6 <= 0L) {
         return false;
      } else {
         try {
            return basgcxavudtuuwkmyul.bkctflqpmnptkckehdv(
               byovhzctytgjeutqban, var0, var1, var2, var3, Math.max(1, Math.min(1000000, var4)), bduerghvnfxovuowvek(var5, 240), "", var6
            );
         } catch (IllegalArgumentException var9) {
            return false;
         }
      }
   }

   public static boolean bkctflqpmnptkckehdv(bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var0, List<bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw> var1) {
      if (!bzczwtgioeqvyxrgpkr()) {
         return false;
      } else {
         try {
            return basgcxavudtuuwkmyul.bkctflqpmnptkckehdv(byovhzctytgjeutqban, var0, var1);
         } catch (IllegalArgumentException var3) {
            return false;
         }
      }
   }

   public static boolean benumylyzzmtucdkghr(int var0, int var1, int var2, String var3) {
      if (!bzczwtgioeqvyxrgpkr()) {
         return false;
      } else {
         try {
            boolean var4 = basgcxavudtuuwkmyul.bkctflqpmnptkckehdv(
               byovhzctytgjeutqban,
               bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.WAYPOINT,
               var0,
               var1,
               var2,
               1,
               byovhzctytgjeutqban.persistent() ? "Manual private waypoint" : "Manual unverified waypoint; current session only",
               bduerghvnfxovuowvek(var3 != null && !var3.isBlank() ? var3 : "Waypoint", 64),
               System.currentTimeMillis()
            );
            bucesqkqtpivjgfahau(true);
            return var4;
         } catch (IllegalArgumentException var5) {
            return false;
         }
      }
   }

   public static boolean bzapuqxvybvksvnahhy() {
      if (!bzczwtgioeqvyxrgpkr()) {
         return false;
      } else {
         boolean var0 = basgcxavudtuuwkmyul.bkctflqpmnptkckehdv(byovhzctytgjeutqban);
         bykmeqjnauduyuzxuiq++;
         bcrjrclwthbmiqehchn();
         bucesqkqtpivjgfahau(true);
         return var0;
      }
   }

   public static bsxubcxqdnuuobulofm.bqvfnbleutdmpguxhqn buhxkzawoxbsnmuqejs() {
      String var0 = !btvrwoatcobuqfvjbvg
         ? "Loading private exploration data"
         : (
            !bzczwtgioeqvyxrgpkr()
               ? "Exploration is disabled"
               : (byovhzctytgjeutqban.persistent() ? "Verified coordinates / private storage" : "Unverified coordinates / current session only")
         );
      if (!bsziambeqcqecxyjfaw.isEmpty()) {
         var0 = var0 + " | " + bsziambeqcqecxyjfaw;
      }

      bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm var1 = bzczwtgioeqvyxrgpkr() ? byovhzctytgjeutqban : null;
      if (bafaqqlkflrmxylegxj.revision() != basgcxavudtuuwkmyul.revision()
         || !Objects.equals(bafaqqlkflrmxylegxj.scope(), var1)
         || !bafaqqlkflrmxylegxj.status().equals(var0)) {
         bafaqqlkflrmxylegxj = basgcxavudtuuwkmyul.bkctflqpmnptkckehdv(var1, var0);
      }

      return bafaqqlkflrmxylegxj;
   }

   public static void bhuxhnxxrbwerwqeisb() {
      boolean var0 = bbyqkpbgykuxfyclqxa;
      if (var0) {
         bykmeqjnauduyuzxuiq++;
      }

      bbyqkpbgykuxfyclqxa = false;
      bipvmagefadsdwscqeq = null;
      if (var0) {
         bucesqkqtpivjgfahau(true);
      }
   }

   public static void shutdown() {
      if (!bueesckadbatsjeyhru) {
         bhuxhnxxrbwerwqeisb();
         bueesckadbatsjeyhru = true;
         bucesqkqtpivjgfahau(true);
         bsktdjaomiriqulzdmp.submit(bvvjsfohvxmiundfxqx::bdtabngyerrsiponjos);
         bsktdjaomiriqulzdmp.shutdown();

         try {
            bsktdjaomiriqulzdmp.awaitTermination(3L, TimeUnit.SECONDS);
         } catch (InterruptedException var1) {
            Thread.currentThread().interrupt();
         }
      }
   }

   private static void bdluwaykotlusfilabl(class_310 var0) {
      int var1 = 0;

      while (bipvmagefadsdwscqeq == null && var1++ < 12) {
         int[] var2 = (int[])bmdckunellekuiwpxjl.get(bytlzlhifndfgnfrcvb++ % bmdckunellekuiwpxjl.size());
         int var3 = brsscgfakuaavfclqov + var2[0];
         int var4 = bbredfhjblzrdtccetv + var2[1];
         class_2818 var5 = var0.field_1687.method_2935().method_2857(var3, var4, class_2806.field_12803, false);
         if (var5 != null) {
            bycfvazthprawrgvodk = var3;
            blihwoxbasonkouvipc = var4;
            column = 0;
            bipvmagefadsdwscqeq = new ArrayList(Collections.nCopies(256, 0));
         }
      }

      if (bipvmagefadsdwscqeq != null) {
         class_2818 var10 = var0.field_1687.method_2935().method_2857(bycfvazthprawrgvodk, blihwoxbasonkouvipc, class_2806.field_12803, false);
         if (var10 == null) {
            bipvmagefadsdwscqeq = null;
         } else {
            class_2903 var11 = null;

            for (class_2903 var7 : new class_2903[]{class_2903.field_13203, class_2903.field_13197, class_2903.field_13202}) {
               if (var10.method_39295(var7)) {
                  var11 = var7;
                  break;
               }
            }

            if (var11 == null) {
               bipvmagefadsdwscqeq = null;
            } else {
               for (int var13 = Math.min(256, column + 128); column < var13; column++) {
                  int var15 = column & 15;
                  int var16 = column >> 4;
                  int var17 = var10.method_12005(var11, var15, var16);
                  if (var17 >= var0.field_1687.method_31607() && var17 <= var0.field_1687.method_31600()) {
                     class_2338 var8 = new class_2338((bycfvazthprawrgvodk << 4) + var15, var17, (blihwoxbasonkouvipc << 4) + var16);
                     class_2680 var9 = var10.method_8320(var8);
                     if (!var9.method_26215()) {
                        bipvmagefadsdwscqeq.set(column, 0xFF000000 | var9.method_26205(var0.field_1687, var8).field_16011);
                     }
                  }
               }

               if (column == 256) {
                  basgcxavudtuuwkmyul.bkctflqpmnptkckehdv(
                     byovhzctytgjeutqban,
                     new bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw(bycfvazthprawrgvodk, blihwoxbasonkouvipc, bipvmagefadsdwscqeq, System.currentTimeMillis())
                  );
                  bipvmagefadsdwscqeq = null;
               }
            }
         }
      }
   }

   private static void bucesqkqtpivjgfahau(boolean var0) {
      if (btvrwoatcobuqfvjbvg && bqrbpzhqpsnyfeojuyd && !bsktdjaomiriqulzdmp.isShutdown() && bwtthuehvtospujpehr != basgcxavudtuuwkmyul.revision()) {
         synchronized (bwlntsyurwlmogjjzix) {
            if (bopmsnnldwajpjxrmai != null) {
               byxpcxtrfrrehwardle |= var0;
            } else {
               bopmsnnldwajpjxrmai = bsktdjaomiriqulzdmp.submit(bvvjsfohvxmiundfxqx::blghhjdawfyltecjuvo);
            }
         }
      }
   }

   private static void blghhjdawfyltecjuvo() {
      while (true) {
         try {
            bsxubcxqdnuuobulofm.bvvjsfohvxmiundfxqx var0 = basgcxavudtuuwkmyul.bgosdzblmidwprhdzhg();
            long var1 = var0.revision();
            byte[] var3 = var0.bggfwwpmecellhdysiw();
            if (bwtthuehvtospujpehr != var1 && basgcxavudtuuwkmyul.bkctflqpmnptkckehdv(befbaawywirnffemgpl, var3, var1)) {
               bwtthuehvtospujpehr = var1;
               bsziambeqcqecxyjfaw = "";
            }
         } catch (RuntimeException | IOException var6) {
            bsziambeqcqecxyjfaw = "Private exploration save failed";
         }

         synchronized (bwlntsyurwlmogjjzix) {
            if (!byxpcxtrfrrehwardle) {
               bopmsnnldwajpjxrmai = null;
               return;
            }

            byxpcxtrfrrehwardle = false;
         }
      }
   }

   private static void bepbctuqdxpfitoyixb() throws IOException {
      Path var0 = befbaawywirnffemgpl.getParent();
      if (Files.exists(var0, new LinkOption[]{LinkOption.NOFOLLOW_LINKS}) && !Files.isDirectory(var0, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
         throw new IOException("Private exploration directory is unsafe");
      } else {
         Files.createDirectories(var0);
         Path var1 = var0.resolve("exploration.lock");
         bjnxdfkdxhtwxxhrjmn = FileChannel.open(var1, StandardOpenOption.CREATE, StandardOpenOption.WRITE, LinkOption.NOFOLLOW_LINKS);

         try {
            bpfhxnfzflraztoyxqq = bjnxdfkdxhtwxxhrjmn.tryLock();
         } catch (OverlappingFileLockException var3) {
            bpfhxnfzflraztoyxqq = null;
         }

         if (bpfhxnfzflraztoyxqq == null) {
            bjnxdfkdxhtwxxhrjmn.close();
            bjnxdfkdxhtwxxhrjmn = null;
            bqrbpzhqpsnyfeojuyd = false;
            bsziambeqcqecxyjfaw = "Private storage is in use; changes stay in this session";
         }
      }
   }

   private static void bdtabngyerrsiponjos() {
      try {
         if (bpfhxnfzflraztoyxqq != null) {
            bpfhxnfzflraztoyxqq.close();
         }
      } catch (IOException var2) {
      }

      try {
         if (bjnxdfkdxhtwxxhrjmn != null) {
            bjnxdfkdxhtwxxhrjmn.close();
         }
      } catch (IOException var1) {
      }
   }

   private static String borvalxlozrjhuuxjgq(class_310 var0) {
      class_642 var1 = var0.method_1558();
      if (var1 != null && var1.field_3761 != null && !var1.field_3761.isBlank()) {
         return "server:" + var1.field_3761.trim().toLowerCase(Locale.ROOT);
      } else {
         return var0.method_1576() != null ? "local:" + var0.method_1576().method_27050(class_5218.field_24188).toAbsolutePath().normalize() : null;
      }
   }

   private static String bduerghvnfxovuowvek(String var0, int var1) {
      if (var0 == null) {
         return "";
      } else {
         StringBuilder var2 = new StringBuilder();
         var0.codePoints().filter(var0x -> !Character.isISOControl(var0x)).limit(var1).forEach(var2::appendCodePoint);
         return var2.length() <= var1 ? var2.toString() : var2.substring(0, var1);
      }
   }

   private static void bcrjrclwthbmiqehchn() {
      bipvmagefadsdwscqeq = null;
      column = 0;
      bytlzlhifndfgnfrcvb = 0;
   }

   private static List<int[]> bdpnuwsrmeyfkhwdtnp() {
      ArrayList var0 = new ArrayList();

      for (int var1 = 0; var1 <= 10; var1++) {
         for (int var2 = -var1; var2 <= var1; var2++) {
            for (int var3 = -var1; var3 <= var1; var3++) {
               if (Math.max(Math.abs(var3), Math.abs(var2)) == var1) {
                  var0.add(new int[]{var3, var2});
               }
            }
         }
      }

      return List.copyOf(var0);
   }

   static {
      bsktdjaomiriqulzdmp.submit(() -> {
         try {
            bepbctuqdxpfitoyixb();
            bwtthuehvtospujpehr = basgcxavudtuuwkmyul.brdmrfeixepxqautxdi(befbaawywirnffemgpl);
         } catch (RuntimeException | IOException var4) {
            bqrbpzhqpsnyfeojuyd = false;
            bsziambeqcqecxyjfaw = "Private file could not be read; persistent writes disabled";
         } finally {
            btvrwoatcobuqfvjbvg = true;
         }
      });
   }
}
