package com.bulletclient.client.compat.anubis.module.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import java.util.ArrayList;
import java.util.List;

public final class benumylyzzmtucdkghr {
   private benumylyzzmtucdkghr() {
   }

   public static List<com.bulletclient.client.module.setting.bssjifcbliuubueddkh> bvvjsfohvxmiundfxqx(bssjifcbliuubueddkh var0) {
      ArrayList var1 = new ArrayList(2);
      var1.add(bsxubcxqdnuuobulofm(var0));
      if (var0 instanceof com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm var2) {
         var1.add(new com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.benumylyzzmtucdkghr(var2));
      }

      return List.copyOf(var1);
   }

   public static com.bulletclient.client.module.setting.bssjifcbliuubueddkh bsxubcxqdnuuobulofm(bssjifcbliuubueddkh var0) {
      if (var0 instanceof com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx var5) {
         return new com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bfxqezogxjgsojjjzvw(var5);
      } else if (var0 instanceof com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz var4) {
         return new com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bqvfnbleutdmpguxhqn(var4);
      } else if (var0 instanceof com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn var3) {
         return new com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.brtrqdjaojhkiehriqq(var3);
      } else if (var0 instanceof com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm var2) {
         return new com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bsxubcxqdnuuobulofm(var2);
      } else if (var0 instanceof com.bulletclient.client.compat.anubis.module.setting.bkctflqpmnptkckehdv var1) {
         return new com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(var1);
      } else if (var0 instanceof com.bulletclient.client.compat.anubis.module.setting.bfxqezogxjgsojjjzvw
         || var0 instanceof com.bulletclient.client.compat.anubis.module.setting.bgwhwihbukxgcmfkmlw) {
         return new com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bvvjsfohvxmiundfxqx(var0);
      } else if (!(var0 instanceof bdyoawrbljahdmcyqqi)
         && !(var0 instanceof btewvctgzwuxdhjclwb)
         && !(var0 instanceof com.bulletclient.client.compat.anubis.module.setting.brtrqdjaojhkiehriqq)) {
         throw new IllegalArgumentException("Unsupported imported setting: " + var0.getClass().getSimpleName());
      } else {
         return new com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bvgzgwrclrwtmyyzdmz(var0);
      }
   }

   public static String bkctflqpmnptkckehdv(com.bulletclient.client.module.setting.bssjifcbliuubueddkh var0) {
      return var0 instanceof com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bvgzgwrclrwtmyyzdmz var1 ? var1.brzjxuychbnpwrifnvi : "";
   }

   private static JsonElement bgwhwihbukxgcmfkmlw(bssjifcbliuubueddkh var0) {
      return (JsonElement)(var0.bimjbuciowzntxemaum() ? JsonNull.INSTANCE : var0.bzolbsywmzgaajpixvz());
   }

   private static void bkctflqpmnptkckehdv(bssjifcbliuubueddkh var0, JsonElement var1) {
      if (!var0.bimjbuciowzntxemaum()) {
         var0.brtrqdjaojhkiehriqq(var1);
      }
   }

   private static final class benumylyzzmtucdkghr
      extends com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq
      implements com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw {
      private final com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm bijgtactqblfcbiqjcl;
      private final int bwsbktswdslnqxlhrrw;

      benumylyzzmtucdkghr(com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm var1) {
         super(var1.bjzqsejjujtkgvjsxha() + " Alpha", var1.bbqzlhkrjgxbleusvui() + ".alpha", var1.bvvnfqgeosrpuksupcb() >>> 24, 0.0, 255.0, true, 1.0);
         this.bijgtactqblfcbiqjcl = var1;
         this.bwsbktswdslnqxlhrrw = var1.bvvnfqgeosrpuksupcb() >>> 24;
      }

      @Override
      public bssjifcbliuubueddkh bwsrtfwoupxrakocijp() {
         return this.bijgtactqblfcbiqjcl;
      }

      @Override
      public String id() {
         return this.bijgtactqblfcbiqjcl.bbqzlhkrjgxbleusvui() + ".alpha";
      }

      @Override
      public boolean byujcccqxqocacdifvs() {
         return super.byujcccqxqocacdifvs() && this.bijgtactqblfcbiqjcl.bbhaafvaaqrleyetyrg();
      }

      @Override
      public boolean bhnyobjszccctklbxfm() {
         return true;
      }

      @Override
      public boolean balwrixlgbbrjfkglna() {
         return true;
      }

      @Override
      public double bhjfvyxsgudcgswdbor() {
         return this.bijgtactqblfcbiqjcl.bvvnfqgeosrpuksupcb() >>> 24;
      }

      @Override
      public int bgchnprwtirmjdwzuhn() {
         return this.bijgtactqblfcbiqjcl.bvvnfqgeosrpuksupcb() >>> 24;
      }

      @Override
      public void bvgzgwrclrwtmyyzdmz(double var1) {
         if (this.bijgtactqblfcbiqjcl == null) {
            super.bvgzgwrclrwtmyyzdmz(var1);
         } else if (Double.isFinite(var1)) {
            int var3 = (int)Math.max(0L, Math.min(255L, Math.round(var1)));
            this.bijgtactqblfcbiqjcl.bhlnjkjecynkkuuajfo(this.bijgtactqblfcbiqjcl.bvvnfqgeosrpuksupcb() & 16777215 | var3 << 24);
         }
      }

      @Override
      public void bobwzwehhhdsnmvhjhg() {
         this.bvgzgwrclrwtmyyzdmz(this.bwsbktswdslnqxlhrrw);
      }

      @Override
      public JsonElement brlqdiqbzxptcpxnwgb() {
         return JsonNull.INSTANCE;
      }

      @Override
      public void benumylyzzmtucdkghr(JsonElement var1) {
      }
   }

   private static final class bfxqezogxjgsojjjzvw
      extends com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw
      implements com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw {
      private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bewnthzowwvrolpijaa;

      bfxqezogxjgsojjjzvw(com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx var1) {
         super(var1.bjzqsejjujtkgvjsxha(), var1.bbqzlhkrjgxbleusvui(), var1.bmwcsftxhkayxvxszyk());
         this.bewnthzowwvrolpijaa = var1;
      }

      @Override
      public bssjifcbliuubueddkh bwsrtfwoupxrakocijp() {
         return this.bewnthzowwvrolpijaa;
      }

      @Override
      public String id() {
         return this.bewnthzowwvrolpijaa.bbqzlhkrjgxbleusvui();
      }

      @Override
      public boolean byujcccqxqocacdifvs() {
         return super.byujcccqxqocacdifvs() && this.bewnthzowwvrolpijaa.bbhaafvaaqrleyetyrg();
      }

      @Override
      public boolean bhnyobjszccctklbxfm() {
         return super.bhnyobjszccctklbxfm() || this.bewnthzowwvrolpijaa.byqbuwazhmkfvahakzg();
      }

      @Override
      public boolean balwrixlgbbrjfkglna() {
         return super.balwrixlgbbrjfkglna() || this.bewnthzowwvrolpijaa.bimjbuciowzntxemaum();
      }

      @Override
      public boolean bmwcsftxhkayxvxszyk() {
         return this.bewnthzowwvrolpijaa.bmwcsftxhkayxvxszyk();
      }

      @Override
      public void bdyoawrbljahdmcyqqi(boolean var1) {
         this.bewnthzowwvrolpijaa.bdyoawrbljahdmcyqqi(var1);
      }

      @Override
      public void bcrjzecsrhrdfmjliwi() {
         this.bewnthzowwvrolpijaa.bdyoawrbljahdmcyqqi(!this.bewnthzowwvrolpijaa.bmwcsftxhkayxvxszyk());
      }

      @Override
      public void bobwzwehhhdsnmvhjhg() {
         this.bewnthzowwvrolpijaa.banxurrmxrbopijymph();
      }

      @Override
      public JsonElement brlqdiqbzxptcpxnwgb() {
         return com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw(this.bewnthzowwvrolpijaa);
      }

      @Override
      public void benumylyzzmtucdkghr(JsonElement var1) {
         com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this.bewnthzowwvrolpijaa, var1);
      }
   }

   public interface bgwhwihbukxgcmfkmlw {
      bssjifcbliuubueddkh bwsrtfwoupxrakocijp();
   }

   private static final class bkctflqpmnptkckehdv
      extends com.bulletclient.client.module.setting.bkctflqpmnptkckehdv
      implements com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw {
      private final com.bulletclient.client.compat.anubis.module.setting.bkctflqpmnptkckehdv bxwbptxjgnwcgxynedi;

      bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.module.setting.bkctflqpmnptkckehdv var1) {
         super(var1.bjzqsejjujtkgvjsxha(), var1.bjzqsejjujtkgvjsxha(), var1::run);
         this.bxwbptxjgnwcgxynedi = var1;
      }

      @Override
      public bssjifcbliuubueddkh bwsrtfwoupxrakocijp() {
         return this.bxwbptxjgnwcgxynedi;
      }

      @Override
      public String id() {
         return this.bxwbptxjgnwcgxynedi.bbqzlhkrjgxbleusvui();
      }

      @Override
      public boolean byujcccqxqocacdifvs() {
         return super.byujcccqxqocacdifvs() && this.bxwbptxjgnwcgxynedi.bbhaafvaaqrleyetyrg();
      }

      @Override
      public boolean bhnyobjszccctklbxfm() {
         return super.bhnyobjszccctklbxfm() || this.bxwbptxjgnwcgxynedi.byqbuwazhmkfvahakzg();
      }

      @Override
      public boolean balwrixlgbbrjfkglna() {
         return super.balwrixlgbbrjfkglna() || this.bxwbptxjgnwcgxynedi.bimjbuciowzntxemaum();
      }

      @Override
      public void bobwzwehhhdsnmvhjhg() {
      }

      @Override
      public JsonElement brlqdiqbzxptcpxnwgb() {
         return JsonNull.INSTANCE;
      }

      @Override
      public void benumylyzzmtucdkghr(JsonElement var1) {
      }
   }

   private static final class bqvfnbleutdmpguxhqn
      extends com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq
      implements com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw {
      private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bnnqzoemtrankgstles;

      bqvfnbleutdmpguxhqn(com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz var1) {
         super(
            var1.bjzqsejjujtkgvjsxha(),
            var1.bbqzlhkrjgxbleusvui(),
            var1.bxnuxyapljbjsoudumb(),
            var1.bmvcicxvrzrtqyzcpvy(),
            var1.bfrjxfpdxdlqrpnzfum(),
            var1.bwssdshpmgxymetfwqn() == 0,
            var1.bpgdndbyyponrgxylnc()
         );
         this.bnnqzoemtrankgstles = var1;
      }

      @Override
      public bssjifcbliuubueddkh bwsrtfwoupxrakocijp() {
         return this.bnnqzoemtrankgstles;
      }

      @Override
      public String id() {
         return this.bnnqzoemtrankgstles.bbqzlhkrjgxbleusvui();
      }

      @Override
      public boolean byujcccqxqocacdifvs() {
         return super.byujcccqxqocacdifvs() && this.bnnqzoemtrankgstles.bbhaafvaaqrleyetyrg();
      }

      @Override
      public boolean bhnyobjszccctklbxfm() {
         return super.bhnyobjszccctklbxfm() || this.bnnqzoemtrankgstles.byqbuwazhmkfvahakzg();
      }

      @Override
      public boolean balwrixlgbbrjfkglna() {
         return super.balwrixlgbbrjfkglna() || this.bnnqzoemtrankgstles.bimjbuciowzntxemaum();
      }

      @Override
      public double bhjfvyxsgudcgswdbor() {
         return this.bnnqzoemtrankgstles.bxnuxyapljbjsoudumb();
      }

      @Override
      public int bgchnprwtirmjdwzuhn() {
         return this.bnnqzoemtrankgstles.bgchnprwtirmjdwzuhn();
      }

      @Override
      public void bvgzgwrclrwtmyyzdmz(double var1) {
         if (this.bnnqzoemtrankgstles == null) {
            super.bvgzgwrclrwtmyyzdmz(var1);
         } else {
            if (Double.isFinite(var1)) {
               this.bnnqzoemtrankgstles.bssjifcbliuubueddkh((float)var1);
            }
         }
      }

      @Override
      public double bltbyttwngqgzxowjpf() {
         return this.bnnqzoemtrankgstles.bmvcicxvrzrtqyzcpvy();
      }

      @Override
      public double bytteyvhngibwugnnoe() {
         return this.bnnqzoemtrankgstles.bfrjxfpdxdlqrpnzfum();
      }

      @Override
      public boolean bkrdhceilmpkebderhj() {
         return this.bnnqzoemtrankgstles.bwssdshpmgxymetfwqn() == 0;
      }

      @Override
      public double bvfdkggjqddsjbfwtoe() {
         return this.bnnqzoemtrankgstles.bpgdndbyyponrgxylnc();
      }

      @Override
      public void bobwzwehhhdsnmvhjhg() {
         this.bnnqzoemtrankgstles.banxurrmxrbopijymph();
      }

      @Override
      public JsonElement brlqdiqbzxptcpxnwgb() {
         return com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw(this.bnnqzoemtrankgstles);
      }

      @Override
      public void benumylyzzmtucdkghr(JsonElement var1) {
         com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this.bnnqzoemtrankgstles, var1);
      }
   }

   private static final class brtrqdjaojhkiehriqq
      extends com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw
      implements com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw {
      private final com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn bjmogugjfkzfyodhscr;

      brtrqdjaojhkiehriqq(com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn var1) {
         super(var1.bjzqsejjujtkgvjsxha(), var1.value(), (String[])var1.bdsikyimwwdrxflwzsl().toArray(String[]::new), var1.bbqzlhkrjgxbleusvui());
         this.bjmogugjfkzfyodhscr = var1;
      }

      @Override
      public bssjifcbliuubueddkh bwsrtfwoupxrakocijp() {
         return this.bjmogugjfkzfyodhscr;
      }

      @Override
      public String id() {
         return this.bjmogugjfkzfyodhscr.bbqzlhkrjgxbleusvui();
      }

      @Override
      public boolean byujcccqxqocacdifvs() {
         return super.byujcccqxqocacdifvs() && this.bjmogugjfkzfyodhscr.bbhaafvaaqrleyetyrg();
      }

      @Override
      public boolean bhnyobjszccctklbxfm() {
         return super.bhnyobjszccctklbxfm() || this.bjmogugjfkzfyodhscr.byqbuwazhmkfvahakzg();
      }

      @Override
      public boolean balwrixlgbbrjfkglna() {
         return super.balwrixlgbbrjfkglna() || this.bjmogugjfkzfyodhscr.bimjbuciowzntxemaum();
      }

      @Override
      public String bftnhtyrririhlmzfns() {
         return this.bjmogugjfkzfyodhscr.value();
      }

      @Override
      public String[] bvgkcivcsphmfabycgo() {
         return (String[])this.bjmogugjfkzfyodhscr.bdsikyimwwdrxflwzsl().toArray(String[]::new);
      }

      @Override
      public boolean bzasaihdbjxonxhsoky(String var1) {
         return this.bjmogugjfkzfyodhscr.bzasaihdbjxonxhsoky(var1);
      }

      @Override
      public void bxlrbwggitbjmynjyzm(String var1) {
         this.bjmogugjfkzfyodhscr.bxlrbwggitbjmynjyzm(var1);
      }

      @Override
      public void bttayomqqdisfawluxa() {
         this.bjmogugjfkzfyodhscr.bsnowosthidiawgedkk();
      }

      @Override
      public void bobwzwehhhdsnmvhjhg() {
         this.bjmogugjfkzfyodhscr.banxurrmxrbopijymph();
      }

      @Override
      public JsonElement brlqdiqbzxptcpxnwgb() {
         return com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw(this.bjmogugjfkzfyodhscr);
      }

      @Override
      public void benumylyzzmtucdkghr(JsonElement var1) {
         com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this.bjmogugjfkzfyodhscr, var1);
      }
   }

   private static final class bsxubcxqdnuuobulofm
      extends com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx
      implements com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw {
      private final com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm bawxmgrqubsieqapiql;

      bsxubcxqdnuuobulofm(com.bulletclient.client.compat.anubis.module.setting.bsxubcxqdnuuobulofm var1) {
         super(
            var1.bjzqsejjujtkgvjsxha(), var1.bbqzlhkrjgxbleusvui(), var1.bcvjlemkkbiiycfguep()[0], var1.bcvjlemkkbiiycfguep()[1], var1.bcvjlemkkbiiycfguep()[2]
         );
         this.bawxmgrqubsieqapiql = var1;
      }

      @Override
      public bssjifcbliuubueddkh bwsrtfwoupxrakocijp() {
         return this.bawxmgrqubsieqapiql;
      }

      @Override
      public String id() {
         return this.bawxmgrqubsieqapiql.bbqzlhkrjgxbleusvui();
      }

      @Override
      public boolean byujcccqxqocacdifvs() {
         return super.byujcccqxqocacdifvs() && this.bawxmgrqubsieqapiql.bbhaafvaaqrleyetyrg();
      }

      @Override
      public boolean bhnyobjszccctklbxfm() {
         return super.bhnyobjszccctklbxfm() || this.bawxmgrqubsieqapiql.byqbuwazhmkfvahakzg();
      }

      @Override
      public boolean balwrixlgbbrjfkglna() {
         return super.balwrixlgbbrjfkglna() || this.bawxmgrqubsieqapiql.bimjbuciowzntxemaum();
      }

      @Override
      public float bpvqghyyqcbnbqxnzhb() {
         return this.bawxmgrqubsieqapiql.bcvjlemkkbiiycfguep()[0];
      }

      @Override
      public float bdbvqfgrrnlykvtdejv() {
         return this.bawxmgrqubsieqapiql.bcvjlemkkbiiycfguep()[1];
      }

      @Override
      public float bceshbgawqaxmizvrdy() {
         return this.bawxmgrqubsieqapiql.bcvjlemkkbiiycfguep()[2];
      }

      private void bvvjsfohvxmiundfxqx(int var1, float var2) {
         if (Float.isFinite(var2)) {
            int var3 = Math.round(Math.max(0.0F, Math.min(1.0F, var2)) * 255.0F);
            this.bawxmgrqubsieqapiql.bhlnjkjecynkkuuajfo(this.bawxmgrqubsieqapiql.bvvnfqgeosrpuksupcb() & ~(255 << var1) | var3 << var1);
         }
      }

      @Override
      public void bsxubcxqdnuuobulofm(float var1) {
         this.bvvjsfohvxmiundfxqx(16, var1);
      }

      @Override
      public void bgwhwihbukxgcmfkmlw(float var1) {
         this.bvvjsfohvxmiundfxqx(8, var1);
      }

      @Override
      public void brtrqdjaojhkiehriqq(float var1) {
         this.bvvjsfohvxmiundfxqx(0, var1);
      }

      @Override
      public void bobwzwehhhdsnmvhjhg() {
         this.bawxmgrqubsieqapiql.banxurrmxrbopijymph();
      }

      @Override
      public JsonElement brlqdiqbzxptcpxnwgb() {
         return com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw(this.bawxmgrqubsieqapiql);
      }

      @Override
      public void benumylyzzmtucdkghr(JsonElement var1) {
         com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this.bawxmgrqubsieqapiql, var1);
      }
   }

   private static final class bvgzgwrclrwtmyyzdmz
      extends com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr
      implements com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw {
      private final bssjifcbliuubueddkh bqbsjhynbzmaqvuhiwo;
      private long bfeuzemtatdwqquimch;
      private String bgqtknigguqbujogbbt;
      private String brzjxuychbnpwrifnvi = "";

      bvgzgwrclrwtmyyzdmz(bssjifcbliuubueddkh var1) {
         super(var1.bjzqsejjujtkgvjsxha(), bqvfnbleutdmpguxhqn(var1), 4096);
         this.bqbsjhynbzmaqvuhiwo = var1;
         this.bgqtknigguqbujogbbt = bqvfnbleutdmpguxhqn(var1);
         this.bfeuzemtatdwqquimch = var1.bsuarjermwysahufyfd();
      }

      private static String bqvfnbleutdmpguxhqn(bssjifcbliuubueddkh var0) {
         if (var0 instanceof bdyoawrbljahdmcyqqi var3) {
            return var3.bftnhtyrririhlmzfns();
         } else if (var0 instanceof btewvctgzwuxdhjclwb var2) {
            return bhchzcpptyvoksmewkr.bhxqotgssmnhsolyerz(var2.bkaofnzgxkgroplfqym());
         } else if (var0 instanceof com.bulletclient.client.compat.anubis.module.setting.brtrqdjaojhkiehriqq var1) {
            return btktsyzjpevueiiqpxe.btaykxshdwqketntxcm(var1.value());
         } else {
            throw new IllegalArgumentException("Unsupported text setting");
         }
      }

      @Override
      public bssjifcbliuubueddkh bwsrtfwoupxrakocijp() {
         return this.bqbsjhynbzmaqvuhiwo;
      }

      @Override
      public String id() {
         return this.bqbsjhynbzmaqvuhiwo.bbqzlhkrjgxbleusvui();
      }

      @Override
      public boolean byujcccqxqocacdifvs() {
         return super.byujcccqxqocacdifvs() && this.bqbsjhynbzmaqvuhiwo.bbhaafvaaqrleyetyrg();
      }

      @Override
      public boolean bhnyobjszccctklbxfm() {
         return super.bhnyobjszccctklbxfm() || this.bqbsjhynbzmaqvuhiwo.byqbuwazhmkfvahakzg();
      }

      @Override
      public boolean balwrixlgbbrjfkglna() {
         return super.balwrixlgbbrjfkglna() || this.bqbsjhynbzmaqvuhiwo.bimjbuciowzntxemaum();
      }

      @Override
      public String bftnhtyrririhlmzfns() {
         if (this.bfeuzemtatdwqquimch != this.bqbsjhynbzmaqvuhiwo.bsuarjermwysahufyfd()) {
            this.bslpuyiphvidqjaiefw();
         }

         return this.bgqtknigguqbujogbbt;
      }

      @Override
      public void bxlrbwggitbjmynjyzm(String var1) {
         this.bgqtknigguqbujogbbt = var1 == null ? "" : var1;

         try {
            if (this.bqbsjhynbzmaqvuhiwo instanceof bdyoawrbljahdmcyqqi var2) {
               var2.bxlrbwggitbjmynjyzm(this.bgqtknigguqbujogbbt);
            } else if (this.bqbsjhynbzmaqvuhiwo instanceof com.bulletclient.client.compat.anubis.module.setting.brtrqdjaojhkiehriqq var3) {
               int var12 = btktsyzjpevueiiqpxe.bpoprtrqzpqessmnhjs(this.bgqtknigguqbujogbbt);
               if (var12 != -1 && !com.bulletclient.client.compat.anubis.input.bkctflqpmnptkckehdv.bssjifcbliuubueddkh(var12)) {
                  throw new IllegalArgumentException("This key is not bindable");
               }

               var3.bucoluonrhhcgfjnzzy(var12);
            } else if (this.bqbsjhynbzmaqvuhiwo instanceof btewvctgzwuxdhjclwb var4) {
               JsonArray var11 = new JsonArray();

               for (String var7 : bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv(this.bgqtknigguqbujogbbt, 64, 4096)) {
                  var11.add(var7);
               }

               var4.brtrqdjaojhkiehriqq(var11);
            }

            this.brzjxuychbnpwrifnvi = "";
         } catch (IllegalArgumentException var8) {
            this.brzjxuychbnpwrifnvi = var8.getMessage() == null ? "Complete this value to apply it" : var8.getMessage();
         }

         this.bfeuzemtatdwqquimch = this.bqbsjhynbzmaqvuhiwo.bsuarjermwysahufyfd();
      }

      private void bslpuyiphvidqjaiefw() {
         this.bgqtknigguqbujogbbt = bqvfnbleutdmpguxhqn(this.bqbsjhynbzmaqvuhiwo);
         this.bfeuzemtatdwqquimch = this.bqbsjhynbzmaqvuhiwo.bsuarjermwysahufyfd();
         this.brzjxuychbnpwrifnvi = "";
      }

      @Override
      public void bobwzwehhhdsnmvhjhg() {
         this.bqbsjhynbzmaqvuhiwo.banxurrmxrbopijymph();
         this.bslpuyiphvidqjaiefw();
      }

      @Override
      public JsonElement brlqdiqbzxptcpxnwgb() {
         return com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw(this.bqbsjhynbzmaqvuhiwo);
      }

      @Override
      public void benumylyzzmtucdkghr(JsonElement var1) {
         com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this.bqbsjhynbzmaqvuhiwo, var1);
         this.bslpuyiphvidqjaiefw();
      }
   }

   private static final class bvvjsfohvxmiundfxqx
      extends com.bulletclient.client.module.setting.bkctflqpmnptkckehdv
      implements com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw {
      private final bssjifcbliuubueddkh bztixpxygvynbbvbnwf;

      bvvjsfohvxmiundfxqx(bssjifcbliuubueddkh var1) {
         super(
            var1.bjzqsejjujtkgvjsxha(),
            var1 instanceof com.bulletclient.client.compat.anubis.module.setting.bfxqezogxjgsojjjzvw ? "Edit Blocks" : "Edit Items",
            () -> com.bulletclient.client.compat.anubis.gui.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(var1)
         );
         this.bztixpxygvynbbvbnwf = var1;
         this.bzymntlblsnqldtneim(false);
         this.bxqaqxbggecehklvviz(var1.byqbuwazhmkfvahakzg());
      }

      @Override
      public bssjifcbliuubueddkh bwsrtfwoupxrakocijp() {
         return this.bztixpxygvynbbvbnwf;
      }

      @Override
      public String id() {
         return this.bztixpxygvynbbvbnwf.bbqzlhkrjgxbleusvui();
      }

      @Override
      public boolean byujcccqxqocacdifvs() {
         return super.byujcccqxqocacdifvs() && this.bztixpxygvynbbvbnwf.bbhaafvaaqrleyetyrg();
      }

      @Override
      public boolean bhnyobjszccctklbxfm() {
         return super.bhnyobjszccctklbxfm() || this.bztixpxygvynbbvbnwf.byqbuwazhmkfvahakzg();
      }

      @Override
      public boolean balwrixlgbbrjfkglna() {
         return super.balwrixlgbbrjfkglna() || this.bztixpxygvynbbvbnwf.bimjbuciowzntxemaum();
      }

      @Override
      public void bobwzwehhhdsnmvhjhg() {
         this.bztixpxygvynbbvbnwf.banxurrmxrbopijymph();
      }

      @Override
      public JsonElement brlqdiqbzxptcpxnwgb() {
         return com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bgwhwihbukxgcmfkmlw(this.bztixpxygvynbbvbnwf);
      }

      @Override
      public void benumylyzzmtucdkghr(JsonElement var1) {
         com.bulletclient.client.compat.anubis.module.setting.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(this.bztixpxygvynbbvbnwf, var1);
      }
   }
}
