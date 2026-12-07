package com.bulletclient.client.compat.anubis.module.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class btewvctgzwuxdhjclwb extends bssjifcbliuubueddkh {
   public static final int bgilktnbqxbldbtfukt = 64;
   private static final int bdjeelbvkcmzzabkecz = 256;
   private static final char bykwaaidribnuacprev = '|';
   private final List<com.bulletclient.client.compat.anubis.support.bsxubcxqdnuuobulofm> bpskagqoudlwhfnmvmm = new ArrayList();
   private List<String> bdqicpzorlqgkkhgbee;
   private boolean bamlyporgcrlsldxtee;

   public btewvctgzwuxdhjclwb(String var1, String... var2) {
      super(var1);

      for (String var6 : var2) {
         this.bpskagqoudlwhfnmvmm.add(new com.bulletclient.client.compat.anubis.support.bsxubcxqdnuuobulofm(var6, 256));
      }
   }

   public btewvctgzwuxdhjclwb brrqeujfpkkgwonkash() {
      this.bamlyporgcrlsldxtee = true;
      return this;
   }

   public boolean bicktmiqaqzukdmzrxk() {
      return this.bamlyporgcrlsldxtee;
   }

   public boolean bdfnjbzvbabjyfsolbg(String var1) {
      if (this.bctkatfrdasskhdpzai() && var1 != null && !var1.isBlank()) {
         this.bpskagqoudlwhfnmvmm.add(new com.bulletclient.client.compat.anubis.support.bsxubcxqdnuuobulofm(var1, 256));
         this.bucoluonrhhcgfjnzzy();
         return true;
      } else {
         return false;
      }
   }

   public boolean beheuaxlkpyhciqcmqx(String var1) {
      for (int var2 = 0; var2 < this.bpskagqoudlwhfnmvmm.size(); var2++) {
         if (((com.bulletclient.client.compat.anubis.support.bsxubcxqdnuuobulofm)this.bpskagqoudlwhfnmvmm.get(var2))
            .bftnhtyrririhlmzfns()
            .trim()
            .equalsIgnoreCase(var1)) {
            this.bpskagqoudlwhfnmvmm.remove(var2);
            this.bucoluonrhhcgfjnzzy();
            return true;
         }
      }

      return false;
   }

   public void bupjcdexpmkvgzzrtxp() {
      if (!this.bpskagqoudlwhfnmvmm.isEmpty()) {
         this.bpskagqoudlwhfnmvmm.clear();
         this.bucoluonrhhcgfjnzzy();
      }
   }

   public List<String> bkaofnzgxkgroplfqym() {
      if (this.bdqicpzorlqgkkhgbee == null) {
         ArrayList var1 = new ArrayList(this.bpskagqoudlwhfnmvmm.size());

         for (com.bulletclient.client.compat.anubis.support.bsxubcxqdnuuobulofm var3 : this.bpskagqoudlwhfnmvmm) {
            String var4 = var3.bftnhtyrririhlmzfns().trim();
            if (!var4.isEmpty()) {
               var1.add(var4);
            }
         }

         this.bdqicpzorlqgkkhgbee = List.copyOf(var1);
      }

      return this.bdqicpzorlqgkkhgbee;
   }

   public int size() {
      return this.bpskagqoudlwhfnmvmm.size();
   }

   public com.bulletclient.client.compat.anubis.support.bsxubcxqdnuuobulofm boywqhgueiwfaisthrc(int var1) {
      return (com.bulletclient.client.compat.anubis.support.bsxubcxqdnuuobulofm)this.bpskagqoudlwhfnmvmm.get(var1);
   }

   public boolean bctkatfrdasskhdpzai() {
      return this.bpskagqoudlwhfnmvmm.size() < 64;
   }

   public void barwsbvjfritxjbzkuk() {
      if (this.bctkatfrdasskhdpzai()) {
         this.bpskagqoudlwhfnmvmm.add(new com.bulletclient.client.compat.anubis.support.bsxubcxqdnuuobulofm("", 256));
         this.bucoluonrhhcgfjnzzy();
      }
   }

   public void buildzptucejjuytrjl(int var1) {
      if (var1 >= 0 && var1 < this.bpskagqoudlwhfnmvmm.size()) {
         this.bpskagqoudlwhfnmvmm.remove(var1);
         this.bucoluonrhhcgfjnzzy();
      }
   }

   public void bcelrbgusqneyedjyxk() {
      this.bucoluonrhhcgfjnzzy();
   }

   private void bucoluonrhhcgfjnzzy() {
      this.bdqicpzorlqgkkhgbee = null;
      this.balanpoilkqqzfqcwkg();
   }

   @Override
   public JsonElement bzolbsywmzgaajpixvz() {
      JsonArray var1 = new JsonArray();

      for (com.bulletclient.client.compat.anubis.support.bsxubcxqdnuuobulofm var3 : this.bpskagqoudlwhfnmvmm) {
         var1.add(var3.bftnhtyrririhlmzfns());
      }

      return var1;
   }

   @Override
   protected void bkctflqpmnptkckehdv(JsonElement var1) {
      if (var1 != null) {
         Object var2;
         if (var1.isJsonArray()) {
            var2 = new ArrayList();

            for (JsonElement var4 : var1.getAsJsonArray()) {
               if (var4 != null && var4.isJsonPrimitive()) {
                  var2.add(var4.getAsString());
               }
            }
         } else {
            if (!var1.isJsonPrimitive()) {
               return;
            }

            var2 = bztadlqujknlfqntywz(var1.getAsString());
         }

         this.bpskagqoudlwhfnmvmm.clear();

         for (int var5 = 0; var5 < var2.size() && var5 < 64; var5++) {
            this.bpskagqoudlwhfnmvmm.add(new com.bulletclient.client.compat.anubis.support.bsxubcxqdnuuobulofm((String)var2.get(var5), 256));
         }

         this.bdqicpzorlqgkkhgbee = null;
      }
   }

   private static List<String> bztadlqujknlfqntywz(String var0) {
      ArrayList var1 = new ArrayList();
      StringBuilder var2 = new StringBuilder();

      for (int var3 = 0; var3 < var0.length(); var3++) {
         char var4 = var0.charAt(var3);
         if (var4 == '\\' && var3 + 1 < var0.length() && var0.charAt(var3 + 1) == '|') {
            var2.append('|');
            var3++;
         } else if (var4 == '|') {
            bkctflqpmnptkckehdv(var1, var2);
            var2.setLength(0);
         } else {
            var2.append(var4);
         }
      }

      bkctflqpmnptkckehdv(var1, var2);
      return var1;
   }

   private static void bkctflqpmnptkckehdv(List<String> var0, CharSequence var1) {
      String var2 = var1.toString().trim();
      if (!var2.isEmpty()) {
         var0.add(var2);
      }
   }
}
