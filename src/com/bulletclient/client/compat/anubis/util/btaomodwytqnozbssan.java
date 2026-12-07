package com.bulletclient.client.compat.anubis.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

public final class btaomodwytqnozbssan {
   public static final int bkorovqxmhhcqhbzquo = 4096;
   public static final int bqsnigicpxetdqmcice = 131072;
   public static final int bbuekdlitqsxplvbkrd = 2097152;
   private final LinkedHashMap<btaomodwytqnozbssan.bfxqezogxjgsojjjzvw, btaomodwytqnozbssan.benumylyzzmtucdkghr> bdmedlwbebenfzwonpa = new LinkedHashMap();
   private Object bqvfnbleutdmpguxhqn;
   private btaomodwytqnozbssan.bsxubcxqdnuuobulofm boltgrtfmhydqwfvunm;
   private long bplvcsrhljnbrdcrqen;
   private long revision;
   private int bdczushvavjjdrchmom;
   private int bshvzgwbkbaojwqaaza;
   private int brasoysvqxzxjcknkbc;
   private int bufeyknpsbpyigasfcc;

   public btaomodwytqnozbssan() {
      this(4096, 131072, 2097152);
   }

   public btaomodwytqnozbssan(int var1, int var2, int var3) {
      this.brtrqdjaojhkiehriqq(var1, var2, var3);
   }

   public synchronized long bkctflqpmnptkckehdv(Object var1, btaomodwytqnozbssan.bsxubcxqdnuuobulofm var2) {
      Objects.requireNonNull(var1, "activeWorld");
      Objects.requireNonNull(var2, "activeScope");
      if (this.bqvfnbleutdmpguxhqn != var1 || !var2.equals(this.boltgrtfmhydqwfvunm)) {
         this.bytouiyweukmstghybp();
         this.bqvfnbleutdmpguxhqn = var1;
         this.boltgrtfmhydqwfvunm = var2;
         this.bplvcsrhljnbrdcrqen++;
      }

      return this.bplvcsrhljnbrdcrqen;
   }

   public synchronized void bobwzwehhhdsnmvhjhg() {
      this.bytouiyweukmstghybp();
      this.bqvfnbleutdmpguxhqn = null;
      this.boltgrtfmhydqwfvunm = null;
      this.bplvcsrhljnbrdcrqen++;
   }

   public synchronized long epoch() {
      return this.bplvcsrhljnbrdcrqen;
   }

   public synchronized btaomodwytqnozbssan.bsxubcxqdnuuobulofm bcghzchfpqjssqbocoz() {
      return this.boltgrtfmhydqwfvunm;
   }

   public synchronized int size() {
      return this.bdmedlwbebenfzwonpa.size();
   }

   public synchronized int biqutwtcazklehpuavf() {
      return this.bdczushvavjjdrchmom;
   }

   public synchronized btaomodwytqnozbssan.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      Object var1, long var2, btaomodwytqnozbssan.bfxqezogxjgsojjjzvw var4, String var5, String var6, long var7
   ) {
      if (this.bqvfnbleutdmpguxhqn != null && this.bqvfnbleutdmpguxhqn == var1 && this.bplvcsrhljnbrdcrqen == var2) {
         Objects.requireNonNull(var4, "position");
         Objects.requireNonNull(var5, "typeId");
         Objects.requireNonNull(var6, "snbt");
         if (!var5.isBlank() && var5.length() <= 256) {
            boolean var9 = var6.length() <= this.brasoysvqxzxjcknkbc && var6.length() <= this.bufeyknpsbpyigasfcc;
            String var10 = var9 ? var6 : "";
            btaomodwytqnozbssan.benumylyzzmtucdkghr var11 = (btaomodwytqnozbssan.benumylyzzmtucdkghr)this.bdmedlwbebenfzwonpa.remove(var4);
            if (var11 != null) {
               this.bdczushvavjjdrchmom = this.bdczushvavjjdrchmom - var11.snbt().length();
            }

            boolean var12 = var11 != null && var11.typeId().equals(var5) && var11.fullTagRetained() == var9 && var11.snbt().equals(var10);
            btaomodwytqnozbssan.benumylyzzmtucdkghr var13 = new btaomodwytqnozbssan.benumylyzzmtucdkghr(
               var4, var5, var10, var9, var12 ? var11.revision() : ++this.revision, var7
            );
            this.bdmedlwbebenfzwonpa.put(var4, var13);
            this.bdczushvavjjdrchmom = this.bdczushvavjjdrchmom + var10.length();
            this.bxmdowyeecwedtuyzil();
            return new btaomodwytqnozbssan.bkctflqpmnptkckehdv(
               var12
                  ? btaomodwytqnozbssan.bvvjsfohvxmiundfxqx.UNCHANGED
                  : (var11 == null ? btaomodwytqnozbssan.bvvjsfohvxmiundfxqx.NEW : btaomodwytqnozbssan.bvvjsfohvxmiundfxqx.CHANGED),
               var13
            );
         } else {
            throw new IllegalArgumentException("Invalid received block-entity type identifier");
         }
      } else {
         return new btaomodwytqnozbssan.bkctflqpmnptkckehdv(btaomodwytqnozbssan.bvvjsfohvxmiundfxqx.STALE_WORLD, null);
      }
   }

   public synchronized btaomodwytqnozbssan.benumylyzzmtucdkghr bkctflqpmnptkckehdv(btaomodwytqnozbssan.bfxqezogxjgsojjjzvw var1) {
      return (btaomodwytqnozbssan.benumylyzzmtucdkghr)this.bdmedlwbebenfzwonpa.get(var1);
   }

   public synchronized List<btaomodwytqnozbssan.benumylyzzmtucdkghr> bgqtryiycsrotboqiyi() {
      return List.copyOf(this.bdmedlwbebenfzwonpa.values());
   }

   public synchronized void bqvfnbleutdmpguxhqn(int var1, int var2) {
      Iterator var3 = this.bdmedlwbebenfzwonpa.values().iterator();

      while (var3.hasNext()) {
         btaomodwytqnozbssan.benumylyzzmtucdkghr var4 = (btaomodwytqnozbssan.benumylyzzmtucdkghr)var3.next();
         if (Math.floorDiv(var4.position().x(), 16) == var1 && Math.floorDiv(var4.position().z(), 16) == var2) {
            this.bdczushvavjjdrchmom = this.bdczushvavjjdrchmom - var4.snbt().length();
            var3.remove();
         }
      }
   }

   public synchronized void benumylyzzmtucdkghr(btaomodwytqnozbssan.bfxqezogxjgsojjjzvw var1) {
      btaomodwytqnozbssan.benumylyzzmtucdkghr var2 = (btaomodwytqnozbssan.benumylyzzmtucdkghr)this.bdmedlwbebenfzwonpa.remove(var1);
      if (var2 != null) {
         this.bdczushvavjjdrchmom = this.bdczushvavjjdrchmom - var2.snbt().length();
      }
   }

   public synchronized void brtrqdjaojhkiehriqq(int var1, int var2, int var3) {
      if (var1 >= 1 && var1 <= 65536 && var2 >= 1 && var2 <= 8388608 && var3 >= 1 && var3 <= 33554432) {
         this.bshvzgwbkbaojwqaaza = var1;
         this.brasoysvqxzxjcknkbc = var2;
         this.bufeyknpsbpyigasfcc = var3;

         for (btaomodwytqnozbssan.benumylyzzmtucdkghr var5 : new ArrayList(this.bdmedlwbebenfzwonpa.values())) {
            if (var5.snbt().length() > var2 || var5.snbt().length() > var3) {
               this.bdczushvavjjdrchmom = this.bdczushvavjjdrchmom - var5.snbt().length();
               this.bdmedlwbebenfzwonpa
                  .put(
                     var5.position(),
                     new btaomodwytqnozbssan.benumylyzzmtucdkghr(var5.position(), var5.typeId(), "", false, ++this.revision, var5.receivedNanos())
                  );
            }
         }

         this.bxmdowyeecwedtuyzil();
      } else {
         throw new IllegalArgumentException("Received block-entity cache limits are out of range");
      }
   }

   private void bxmdowyeecwedtuyzil() {
      Iterator var1 = this.bdmedlwbebenfzwonpa.values().iterator();

      while ((this.bdmedlwbebenfzwonpa.size() > this.bshvzgwbkbaojwqaaza || this.bdczushvavjjdrchmom > this.bufeyknpsbpyigasfcc) && var1.hasNext()) {
         this.bdczushvavjjdrchmom = this.bdczushvavjjdrchmom - ((btaomodwytqnozbssan.benumylyzzmtucdkghr)var1.next()).snbt().length();
         var1.remove();
      }
   }

   private void bytouiyweukmstghybp() {
      this.bdmedlwbebenfzwonpa.clear();
      this.bdczushvavjjdrchmom = 0;
      this.revision++;
   }

   public record benumylyzzmtucdkghr(
      btaomodwytqnozbssan.bfxqezogxjgsojjjzvw position, String typeId, String snbt, boolean fullTagRetained, long revision, long receivedNanos
   ) {
   }

   public record bfxqezogxjgsojjjzvw(int x, int y, int z) {
   }

   public record bkctflqpmnptkckehdv(btaomodwytqnozbssan.bvvjsfohvxmiundfxqx result, btaomodwytqnozbssan.benumylyzzmtucdkghr entry) {
   }

   public record bsxubcxqdnuuobulofm(String server, String dimension) {
      public bsxubcxqdnuuobulofm(String server, String dimension) {
         Objects.requireNonNull(server, "server");
         Objects.requireNonNull(dimension, "dimension");
         this.server = server;
         this.dimension = dimension;
      }
   }

   public static enum bvvjsfohvxmiundfxqx {
      NEW,
      CHANGED,
      UNCHANGED,
      STALE_WORLD;
   }
}
