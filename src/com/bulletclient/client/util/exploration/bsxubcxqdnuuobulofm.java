package com.bulletclient.client.util.exploration;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.zip.CRC32;

public final class bsxubcxqdnuuobulofm {
   public static final int baolkiyqrkgrlzjxsqb = 8;
   public static final int beolmapwlpvoyriolvn = 1024;
   public static final int bpfazznpwyrzssjwnnu = 512;
   public static final int bscsfsevvbikunietoy = 25165824;
   public static final int bxbnmajcuhxfascfgtf = 30000000;
   private static final int bhqkwmfqpbzkzkthyzb = 1113083953;
   private static final int bwrgtkogofbumequgsn = 1;
   private final LinkedHashMap<com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm, com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz> bcedetrplwayncortlo = new LinkedHashMap();
   private long revision;
   private long bysdlqccjjhenjupees;
   private long bnuxxtwdwsyvolpoqby = -1L;
   private Set<com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm> bqmhsckaogxayjmkrnz;
   private Set<com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm> bnnqwjqxnomwwxsquna;

   public static String bsnowosthidiawgedkk(String var0) {
      if (var0 != null && !var0.isBlank() && var0.length() <= 4096) {
         try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var0.getBytes(StandardCharsets.UTF_8)));
         } catch (NoSuchAlgorithmException var2) {
            throw new IllegalStateException(var2);
         }
      } else {
         throw new IllegalArgumentException("Invalid exploration identity");
      }
   }

   public synchronized com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bqvfnbleutdmpguxhqn bkctflqpmnptkckehdv(
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm var1, String var2
   ) {
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz var3 = (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz)this.bcedetrplwayncortlo
         .get(var1);
      return new com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bqvfnbleutdmpguxhqn(
         var1,
         (List<com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw>)(var3 == null
            ? List.of()
            : new ArrayList(var3.bstytnenmkgyetyonak.values())),
         (List<com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv>)(var3 == null
            ? List.of()
            : new ArrayList(var3.btukumrfrfgwdcutdlt.values())),
         var2,
         this.revision
      );
   }

   public static String bkctflqpmnptkckehdv(com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var0, int var1, int var2, int var3) {
      return var0 == com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.WAYPOINT
         ? "WAYPOINT:" + var1 + ":" + var2 + ":" + var3
         : var0.name() + ":" + Math.floorDiv(var1, 8) + ":" + Math.floorDiv(var2, 8) + ":" + Math.floorDiv(var3, 8);
   }

   public synchronized boolean bkctflqpmnptkckehdv(
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm var1,
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var2,
      List<com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw> var3
   ) {
      if (var2 != com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.CLUSTER
         && var2 != com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.LIGHT
         && var2 != com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.LIGHT_ANOMALY) {
         throw new IllegalArgumentException("Only live discovery kinds may be replaced");
      } else {
         HashSet var4 = new HashSet();
         boolean var5 = false;

         for (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw var7 : var3) {
            if (var7.observedAt() > 0L) {
               var4.add(bkctflqpmnptkckehdv(var2, var7.x(), var7.y(), var7.z()));
               var5 |= this.bkctflqpmnptkckehdv(var1, var2, var7.x(), var7.y(), var7.z(), var7.count(), var7.evidence(), "", var7.observedAt());
            }
         }

         com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz var8 = (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz)this.bcedetrplwayncortlo
            .get(var1);
         if (var8 != null && var8.btukumrfrfgwdcutdlt.values().removeIf(var2x -> var2x.kind() == var2 && !var4.contains(var2x.id()))) {
            this.bfxqezogxjgsojjjzvw(var1);
            this.revision++;
            var5 = true;
         }

         return var5;
      }
   }

   public synchronized boolean bkctflqpmnptkckehdv(
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm var1,
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var2,
      int var3,
      int var4,
      int var5,
      int var6,
      String var7,
      String var8,
      long var9
   ) {
      Objects.requireNonNull(var1);
      Objects.requireNonNull(var2);
      String var11 = bkctflqpmnptkckehdv(var2, var3, var4, var5);
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz var12 = (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz)this.bcedetrplwayncortlo
         .get(var1);
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var13 = var12 == null
         ? null
         : (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv)var12.btukumrfrfgwdcutdlt.get(var11);
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var14 = new com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
         var11, var2, var3, var4, var5, var6, var7, var8, var13 == null ? var9 : var13.firstSeen(), Math.max(var9, var13 == null ? var9 : var13.lastSeen())
      );
      if (var13 != null && var13.equals(var14)) {
         return false;
      } else {
         com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz var15 = this.benumylyzzmtucdkghr(var1);
         var15.btukumrfrfgwdcutdlt.remove(var11);
         var15.btukumrfrfgwdcutdlt.put(var11, var14);
         bkctflqpmnptkckehdv(var15.btukumrfrfgwdcutdlt, 512);
         this.revision++;
         return true;
      }
   }

   public synchronized void bkctflqpmnptkckehdv(
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm var1,
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var2
   ) {
      Objects.requireNonNull(var1);
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz var3 = this.benumylyzzmtucdkghr(var1);
      long var4 = bkctflqpmnptkckehdv(var2.chunkX(), var2.chunkZ());
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var6 = (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw)var3.bstytnenmkgyetyonak
         .get(var4);
      if (var6 == null || !var6.colors().equals(var2.colors())) {
         var3.bstytnenmkgyetyonak.remove(var4);
         var3.bstytnenmkgyetyonak.put(var4, var2);
         bkctflqpmnptkckehdv(var3.bstytnenmkgyetyonak, 1024);
         this.revision++;
      }
   }

   public synchronized boolean bkctflqpmnptkckehdv(com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm var1) {
      if (var1 == null) {
         return false;
      } else {
         this.bvvjsfohvxmiundfxqx(var1);
         this.bcedetrplwayncortlo.remove(var1);
         this.revision++;
         this.bysdlqccjjhenjupees = this.revision;
         return true;
      }
   }

   public synchronized void boehnzhbdzcprgkxumw() {
      if (this.bcedetrplwayncortlo.keySet().removeIf(var1 -> {
         if (var1.persistent()) {
            return false;
         } else {
            this.bvvjsfohvxmiundfxqx(var1);
            return true;
         }
      })) {
         this.bysdlqccjjhenjupees = ++this.revision;
      }
   }

   public synchronized long revision() {
      return this.revision;
   }

   private com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz benumylyzzmtucdkghr(
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm var1
   ) {
      this.bfxqezogxjgsojjjzvw(var1);
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz var2 = (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz)this.bcedetrplwayncortlo
         .remove(var1);
      if (var2 == null) {
         var2 = new com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz();
      }

      this.bcedetrplwayncortlo.put(var1, var2);

      while (this.bcedetrplwayncortlo.size() > 8) {
         com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm var3 = (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm)this.bcedetrplwayncortlo
            .keySet()
            .iterator()
            .next();
         this.bvvjsfohvxmiundfxqx(var3);
         this.bcedetrplwayncortlo.remove(var3);
      }

      return var2;
   }

   private void bfxqezogxjgsojjjzvw(com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm var1) {
      if (this.bqmhsckaogxayjmkrnz != null) {
         this.bqmhsckaogxayjmkrnz.add(var1);
      }
   }

   private void bvvjsfohvxmiundfxqx(com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm var1) {
      this.bfxqezogxjgsojjjzvw(var1);
      if (this.bnnqwjqxnomwwxsquna != null) {
         this.bnnqwjqxnomwwxsquna.add(var1);
      }
   }

   public static long bkctflqpmnptkckehdv(int var0, int var1) {
      return (long)var1 << 32 | var0 & 4294967295L;
   }

   public long brdmrfeixepxqautxdi(Path var1) throws IOException {
      synchronized (this) {
         if (this.bqmhsckaogxayjmkrnz != null) {
            throw new IOException("Private exploration load already active");
         }

         this.bqmhsckaogxayjmkrnz = new HashSet();
         this.bnnqwjqxnomwwxsquna = new HashSet();
      }

      long var32;
      try {
         if (!Files.exists(var1, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
            synchronized (this) {
               return this.bcedetrplwayncortlo.isEmpty() ? this.revision : -1L;
            }
         }

         if (!Files.isRegularFile(var1, new LinkOption[]{LinkOption.NOFOLLOW_LINKS}) || Files.size(var1) > 25165824L) {
            throw new IOException("Private exploration file is unsafe or oversized");
         }

         InputStream var3 = Files.newInputStream(var1);

         byte[] var2;
         try {
            var2 = var3.readNBytes(25165825);
         } catch (Throwable var25) {
            if (var3 != null) {
               try {
                  var3.close();
               } catch (Throwable var23) {
                  var25.addSuppressed(var23);
               }
            }

            throw var25;
         }

         if (var3 != null) {
            var3.close();
         }

         LinkedHashMap var29 = bdyoawrbljahdmcyqqi(var2);
         synchronized (this) {
            for (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm var6 : this.bnnqwjqxnomwwxsquna) {
               var29.remove(var6);
            }

            for (Entry var33 : this.bcedetrplwayncortlo.entrySet()) {
               if (this.bqmhsckaogxayjmkrnz.contains(var33.getKey())) {
                  com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz var7 = (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz)var29.remove(
                     var33.getKey()
                  );
                  if (var7 == null) {
                     var7 = (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz)var33.getValue();
                  } else {
                     bkctflqpmnptkckehdv(var7, (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz)var33.getValue());
                  }

                  var29.put((com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm)var33.getKey(), var7);
               }
            }

            bkctflqpmnptkckehdv(var29, 8);
            this.bcedetrplwayncortlo.clear();
            this.bcedetrplwayncortlo.putAll(var29);
            this.bysdlqccjjhenjupees = ++this.revision;
            var32 = this.bqmhsckaogxayjmkrnz.isEmpty() ? this.revision : -1L;
         }
      } finally {
         synchronized (this) {
            this.bqmhsckaogxayjmkrnz = null;
            this.bnnqwjqxnomwwxsquna = null;
         }
      }

      return var32;
   }

   private static void bkctflqpmnptkckehdv(
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz var0,
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz var1
   ) {
      for (Entry var3 : var1.bstytnenmkgyetyonak.entrySet()) {
         var0.bstytnenmkgyetyonak.remove(var3.getKey());
         var0.bstytnenmkgyetyonak.put((Long)var3.getKey(), (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw)var3.getValue());
      }

      for (Entry var7 : var1.btukumrfrfgwdcutdlt.entrySet()) {
         com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var4 = (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv)var7.getValue();
         com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var5 = (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv)var0.btukumrfrfgwdcutdlt
            .remove(var7.getKey());
         if (var5 != null) {
            var4 = new com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
               var4.id(),
               var4.kind(),
               var4.x(),
               var4.y(),
               var4.z(),
               var4.count(),
               var4.evidence(),
               var4.label(),
               Math.min(var5.firstSeen(), var4.firstSeen()),
               Math.max(var5.lastSeen(), var4.lastSeen())
            );
         }

         var0.btukumrfrfgwdcutdlt.put((String)var7.getKey(), var4);
      }

      bkctflqpmnptkckehdv(var0.bstytnenmkgyetyonak, 1024);
      bkctflqpmnptkckehdv(var0.btukumrfrfgwdcutdlt, 512);
   }

   public synchronized com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvvjsfohvxmiundfxqx bgosdzblmidwprhdzhg() {
      ArrayList var1 = new ArrayList();

      for (Entry var3 : this.bcedetrplwayncortlo.entrySet()) {
         if (((com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm)var3.getKey()).persistent()) {
            com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz var4 = (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz)var3.getValue();
            var1.add(
               new com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bssjifcbliuubueddkh(
                  (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm)var3.getKey(),
                  List.copyOf(var4.bstytnenmkgyetyonak.values()),
                  List.copyOf(var4.btukumrfrfgwdcutdlt.values())
               )
            );
         }
      }

      return new com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvvjsfohvxmiundfxqx(this.revision, var1);
   }

   public byte[] bggfwwpmecellhdysiw() throws IOException {
      return this.bgosdzblmidwprhdzhg().bggfwwpmecellhdysiw();
   }

   private static byte[] bpzotoruksazpirqayu(List<com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bssjifcbliuubueddkh> var0) throws IOException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      DataOutputStream var2 = new DataOutputStream(var1);

      try {
         var2.writeInt(1113083953);
         var2.writeInt(1);
         var2.writeInt(var0.size());

         for (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bssjifcbliuubueddkh var4 : var0) {
            com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm var5 = var4.scope();
            var2.writeUTF(var5.serverHash());
            var2.writeUTF(var5.dimension());
            var2.writeInt(var4.tiles.size());

            for (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var7 : var4.tiles) {
               var2.writeInt(var7.chunkX());
               var2.writeInt(var7.chunkZ());
               var2.writeLong(var7.updated());

               for (int var9 : var7.colors()) {
                  var2.writeInt(var9);
               }
            }

            var2.writeInt(var4.findings.size());

            for (com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var18 : var4.findings) {
               var2.writeUTF(var18.id());
               var2.writeUTF(var18.kind().name());
               var2.writeInt(var18.x());
               var2.writeInt(var18.y());
               var2.writeInt(var18.z());
               var2.writeInt(var18.count());
               var2.writeUTF(var18.evidence());
               var2.writeUTF(var18.label());
               var2.writeLong(var18.firstSeen());
               var2.writeLong(var18.lastSeen());
            }
         }
      } catch (Throwable var13) {
         try {
            var2.close();
         } catch (Throwable var11) {
            var13.addSuppressed(var11);
         }

         throw var13;
      }

      var2.close();
      byte[] var14 = var1.toByteArray();
      if (var14.length > 25165816) {
         throw new IOException("Private exploration capacity exceeded");
      } else {
         CRC32 var15 = new CRC32();
         var15.update(var14);
         DataOutputStream var16 = new DataOutputStream(var1);

         try {
            var16.writeLong(var15.getValue());
         } catch (Throwable var12) {
            try {
               var16.close();
            } catch (Throwable var10) {
               var12.addSuppressed(var10);
            }

            throw var12;
         }

         var16.close();
         return var1.toByteArray();
      }
   }

   public boolean bkctflqpmnptkckehdv(Path var1, byte[] var2, long var3) throws IOException {
      if (var2.length > 25165824) {
         throw new IOException("Private exploration snapshot too large");
      } else {
         Path var5 = var1.toAbsolutePath().normalize().getParent();
         Files.createDirectories(var5);
         if (Files.exists(var1, new LinkOption[]{LinkOption.NOFOLLOW_LINKS}) && !Files.isRegularFile(var1, new LinkOption[]{LinkOption.NOFOLLOW_LINKS})) {
            throw new IOException("Private exploration destination is unsafe");
         } else {
            Path var6 = Files.createTempFile(var5, "exploration-", ".tmp");

            try {
               Files.write(var6, var2, new OpenOption[0]);
               synchronized (this) {
                  if (var3 < this.bysdlqccjjhenjupees || var3 < this.bnuxxtwdwsyvolpoqby || var3 > this.revision) {
                     return false;
                  }

                  Files.move(var6, var1, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                  this.bnuxxtwdwsyvolpoqby = var3;
               }

               return true;
            } finally {
               Files.deleteIfExists(var6);
            }
         }
      }
   }

   private static LinkedHashMap<com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm, com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz> bdyoawrbljahdmcyqqi(
      byte[] var0
   ) throws IOException {
      if (var0.length >= 20 && var0.length <= 25165824) {
         CRC32 var1 = new CRC32();
         var1.update(var0, 0, var0.length - 8);
         DataInputStream var2 = new DataInputStream(new ByteArrayInputStream(var0, var0.length - 8, 8));

         try {
            if (var2.readLong() != var1.getValue()) {
               throw new IOException("Exploration checksum mismatch");
            }
         } catch (Throwable var20) {
            try {
               var2.close();
            } catch (Throwable var17) {
               var20.addSuppressed(var17);
            }

            throw var20;
         }

         var2.close();
         LinkedHashMap var21 = new LinkedHashMap();

         try {
            DataInputStream var3 = new DataInputStream(new ByteArrayInputStream(var0, 0, var0.length - 8));

            try {
               if (var3.readInt() != 1113083953 || var3.readInt() != 1) {
                  throw new IOException("Unknown exploration format");
               }

               int var4 = bazocfconrpuzngevyy(var3.readInt(), 8);

               for (int var5 = 0; var5 < var4; var5++) {
                  com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm var6 = new com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm(
                     var3.readUTF(), var3.readUTF(), "verified-v1", com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.brtrqdjaojhkiehriqq.VERIFIED
                  );
                  if (var21.containsKey(var6)) {
                     throw new IOException("Duplicate exploration scope");
                  }

                  com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz var7 = new com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bvgzgwrclrwtmyyzdmz();
                  int var8 = bazocfconrpuzngevyy(var3.readInt(), 1024);

                  for (int var9 = 0; var9 < var8; var9++) {
                     int var10 = var3.readInt();
                     int var11 = var3.readInt();
                     long var12 = var3.readLong();
                     ArrayList var14 = new ArrayList(256);

                     for (int var15 = 0; var15 < 256; var15++) {
                        var14.add(var3.readInt());
                     }

                     com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var26 = new com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw(
                        var10, var11, var14, var12
                     );
                     if (var7.bstytnenmkgyetyonak.put(bkctflqpmnptkckehdv(var10, var11), var26) != null) {
                        throw new IOException("Duplicate terrain tile");
                     }
                  }

                  int var22 = bazocfconrpuzngevyy(var3.readInt(), 512);

                  for (int var23 = 0; var23 < var22; var23++) {
                     com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv var24 = new com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
                        var3.readUTF(),
                        com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.valueOf(var3.readUTF()),
                        var3.readInt(),
                        var3.readInt(),
                        var3.readInt(),
                        var3.readInt(),
                        var3.readUTF(),
                        var3.readUTF(),
                        var3.readLong(),
                        var3.readLong()
                     );
                     String var25 = var24.kind() == com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.WAYPOINT
                        ? "WAYPOINT:" + var24.x() + ":" + var24.y() + ":" + var24.z()
                        : var24.kind().name() + ":" + Math.floorDiv(var24.x(), 8) + ":" + Math.floorDiv(var24.y(), 8) + ":" + Math.floorDiv(var24.z(), 8);
                     if (!var24.id().equals(var25) || var7.btukumrfrfgwdcutdlt.put(var24.id(), var24) != null) {
                        throw new IOException("Invalid or duplicate finding identity");
                     }
                  }

                  var21.put(var6, var7);
               }

               if (var3.available() != 0) {
                  throw new IOException("Trailing exploration payload");
               }
            } catch (Throwable var18) {
               try {
                  var3.close();
               } catch (Throwable var16) {
                  var18.addSuppressed(var16);
               }

               throw var18;
            }

            var3.close();
            return var21;
         } catch (NullPointerException | IllegalArgumentException var19) {
            throw new IOException("Malformed private exploration record", var19);
         }
      } else {
         throw new IOException("Invalid exploration file size");
      }
   }

   private static int bazocfconrpuzngevyy(int var0, int var1) throws IOException {
      if (var0 >= 0 && var0 <= var1) {
         return var0;
      } else {
         throw new IOException("Invalid exploration record count");
      }
   }

   private static <K, V> void bkctflqpmnptkckehdv(LinkedHashMap<K, V> var0, int var1) {
      while (var0.size() > var1) {
         var0.remove(var0.keySet().iterator().next());
      }
   }

   private static void bzymntlblsnqldtneim(int var0, int var1, int var2) {
      if (Math.abs(var0) > 30000000L || Math.abs(var2) > 30000000L || var1 < -4096 || var1 > 4096) {
         throw new IllegalArgumentException("Position outside exploration limits");
      }
   }

   private static String barmyywqevseuzkmjfd(String var0, int var1) {
      if (var0 != null && var0.length() <= var1 && !var0.codePoints().anyMatch(var0x -> Character.isISOControl(var0x))) {
         return var0;
      } else {
         throw new IllegalArgumentException("Invalid exploration text");
      }
   }

   public static enum benumylyzzmtucdkghr {
      BASE,
      STASH,
      STORAGE,
      CLUSTER,
      LIGHT,
      LIGHT_ANOMALY,
      AMETHYST,
      PLAYER,
      SOUND,
      WAYPOINT;
   }

   public record bfxqezogxjgsojjjzvw(int x, int y, int z, int count, String evidence, long observedAt) {
   }

   public record bgwhwihbukxgcmfkmlw(int chunkX, int chunkZ, List<Integer> colors, long updated) {
      public bgwhwihbukxgcmfkmlw(int chunkX, int chunkZ, List<Integer> colors, long updated) {
         if (Math.abs(chunkX) <= 1875000L && Math.abs(chunkZ) <= 1875000L && colors != null && colors.size() == 256 && updated >= 0L) {
            colors = List.copyOf(colors);

            for (int var7 : colors) {
               if (var7 != 0 && var7 >>> 24 != 255) {
                  throw new IllegalArgumentException("Invalid terrain color");
               }
            }

            this.chunkX = chunkX;
            this.chunkZ = chunkZ;
            this.colors = colors;
            this.updated = updated;
         } else {
            throw new IllegalArgumentException("Invalid terrain tile");
         }
      }
   }

   public record bkctflqpmnptkckehdv(
      String id,
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr kind,
      int x,
      int y,
      int z,
      int count,
      String evidence,
      String label,
      long firstSeen,
      long lastSeen
   ) {
      public bkctflqpmnptkckehdv(
         String id,
         com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr kind,
         int x,
         int y,
         int z,
         int count,
         String evidence,
         String label,
         long firstSeen,
         long lastSeen
      ) {
         Objects.requireNonNull(kind);
         com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bzymntlblsnqldtneim(x, y, z);
         if (id != null && id.matches("[A-Z0-9_:/-]{1,120}") && count >= 1 && count <= 1000000 && firstSeen >= 0L && lastSeen >= firstSeen) {
            evidence = com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.barmyywqevseuzkmjfd(evidence, 240);
            label = com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.barmyywqevseuzkmjfd(label, 64);
            this.id = id;
            this.kind = kind;
            this.x = x;
            this.y = y;
            this.z = z;
            this.count = count;
            this.evidence = evidence;
            this.label = label;
            this.firstSeen = firstSeen;
            this.lastSeen = lastSeen;
         } else {
            throw new IllegalArgumentException("Invalid exploration finding");
         }
      }
   }

   public record bqvfnbleutdmpguxhqn(
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm scope,
      List<com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw> tiles,
      List<com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv> findings,
      String status,
      long revision
   ) {
      public bqvfnbleutdmpguxhqn(
         com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm scope,
         List<com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw> tiles,
         List<com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv> findings,
         String status,
         long revision
      ) {
         tiles = List.copyOf(tiles);
         findings = List.copyOf(findings);
         this.scope = scope;
         this.tiles = tiles;
         this.findings = findings;
         this.status = status;
         this.revision = revision;
      }
   }

   public static enum brtrqdjaojhkiehriqq {
      NATIVE_ESTIMATED,
      VERIFIED;
   }

   private record bssjifcbliuubueddkh(
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm scope,
      List<com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw> tiles,
      List<com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv> findings
   ) {
   }

   public record bsxubcxqdnuuobulofm(
      String serverHash, String dimension, String coordinateSpace, com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.brtrqdjaojhkiehriqq trust
   ) {
      public bsxubcxqdnuuobulofm(
         String serverHash, String dimension, String coordinateSpace, com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.brtrqdjaojhkiehriqq trust
      ) {
         Objects.requireNonNull(trust);
         if (serverHash != null
            && serverHash.matches("[0-9a-f]{64}")
            && dimension != null
            && dimension.length() <= 160
            && dimension.matches("[a-z0-9_.-]+:[a-z0-9_./-]+")
            && coordinateSpace != null
            && coordinateSpace.matches("[a-zA-Z0-9-]{1,80}")
            && (trust != com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.brtrqdjaojhkiehriqq.VERIFIED || coordinateSpace.equals("verified-v1"))) {
            this.serverHash = serverHash;
            this.dimension = dimension;
            this.coordinateSpace = coordinateSpace;
            this.trust = trust;
         } else {
            throw new IllegalArgumentException("Invalid private exploration scope");
         }
      }

      public boolean persistent() {
         return this.trust == com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.brtrqdjaojhkiehriqq.VERIFIED;
      }
   }

   private static final class bvgzgwrclrwtmyyzdmz {
      final LinkedHashMap<Long, com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw> bstytnenmkgyetyonak = new LinkedHashMap();
      final LinkedHashMap<String, com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv> btukumrfrfgwdcutdlt = new LinkedHashMap();
   }

   public static final class bvvjsfohvxmiundfxqx {
      private final long byqcyuogatjaztfzehh;
      private final List<com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bssjifcbliuubueddkh> biomtyfhaceusmnjnzx;

      private bvvjsfohvxmiundfxqx(long var1, List<com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bssjifcbliuubueddkh> var3) {
         this.byqcyuogatjaztfzehh = var1;
         this.biomtyfhaceusmnjnzx = List.copyOf(var3);
      }

      public long revision() {
         return this.byqcyuogatjaztfzehh;
      }

      public byte[] bggfwwpmecellhdysiw() throws IOException {
         return com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.bpzotoruksazpirqayu(this.biomtyfhaceusmnjnzx);
      }
   }
}
