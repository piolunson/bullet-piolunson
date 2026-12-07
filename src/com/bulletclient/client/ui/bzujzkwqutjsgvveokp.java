package com.bulletclient.client.ui;

public final class bzujzkwqutjsgvveokp {
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btnzbzunlprvhlosemw;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxluehadmamsmsvupns;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjhccplcieyfjiaojzx;
   public boolean bemlzyvwkqlkwzispbo;
   private int x;
   private int y;
   private int bwubobsbbfussgcskut;
   private int bhfuvhyftwmtzjuykhj;
   private float bvdimysdmjkrhcnqlzs;
   private float bjtochlnvvxhbvtgnnv;
   private float bgiroyrtuahuodcyrwl;
   private float bcjygnuwziabjxpvhsj;
   private float btqflpmjgaugxbdjfrc = 0.5F;
   private float bgpuuzcdjiyckhrtzni = 0.5F;
   private double bzmxwdytcbssdpxtoms = Double.NaN;
   private double brgzmiganashagnibdh = Double.POSITIVE_INFINITY;
   private double bdtnokyqbitrxtaadtf = 1.0;
   private double bmttxfnwnvonluqkriv;
   private double bygcurmsnaixzewnqph;

   public bzujzkwqutjsgvveokp(
      com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var1,
      com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var2,
      com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq var3
   ) {
      this.btnzbzunlprvhlosemw = var1;
      this.bxluehadmamsmsvupns = var2;
      this.bjhccplcieyfjiaojzx = var3;
   }

   public void brtrqdjaojhkiehriqq(int var1, int var2, int var3, int var4) {
      this.bfxqezogxjgsojjjzvw(var1, var2, var3, var4);
   }

   public void bfxqezogxjgsojjjzvw(float var1, float var2, float var3, float var4) {
      this.bvdimysdmjkrhcnqlzs = var1;
      this.bjtochlnvvxhbvtgnnv = var2;
      this.bgiroyrtuahuodcyrwl = Math.max(0.0F, var3);
      this.bcjygnuwziabjxpvhsj = Math.max(0.0F, var4);
      this.x = Math.round(var1);
      this.y = Math.round(var2);
      this.bwubobsbbfussgcskut = Math.round(this.bgiroyrtuahuodcyrwl);
      this.bhfuvhyftwmtzjuykhj = Math.round(this.bcjygnuwziabjxpvhsj);
   }

   public bzujzkwqutjsgvveokp bduerghvnfxovuowvek(float var1, float var2) {
      this.btqflpmjgaugxbdjfrc = Float.isFinite(var1) ? Math.max(0.0F, Math.min(1.0F, var1)) : 0.5F;
      this.bgpuuzcdjiyckhrtzni = Float.isFinite(var2) ? Math.max(0.0F, Math.min(1.0F, var2)) : 0.5F;
      return this;
   }

   public double left() {
      return this.bvdimysdmjkrhcnqlzs;
   }

   public double top() {
      return this.bjtochlnvvxhbvtgnnv;
   }

   public double width() {
      return this.bgiroyrtuahuodcyrwl;
   }

   public double height() {
      return this.bcjygnuwziabjxpvhsj;
   }

   public double blcdnazqijgptysmyjc() {
      return this.btqflpmjgaugxbdjfrc;
   }

   public double bqlhexzqipjmuhrqnno() {
      return this.bgpuuzcdjiyckhrtzni;
   }

   public void bdmvtagzavpyabgrtov(double var1) {
      this.bzmxwdytcbssdpxtoms = var1;
   }

   public void bzkstwxwvmfnbzwwxya(double var1, double var3) {
      this.bzmxwdytcbssdpxtoms = var1;
      this.brgzmiganashagnibdh = var3;
   }

   public double beudaxpyczsocfpnjxf() {
      return Double.isFinite(this.bzmxwdytcbssdpxtoms) ? this.bzmxwdytcbssdpxtoms : this.bjhccplcieyfjiaojzx.bhjfvyxsgudcgswdbor();
   }

   public double bsjqcqrmdmavayhoczn() {
      return this.brgzmiganashagnibdh;
   }

   public void bvdpwmeksstpuskuqac(double var1) {
      this.bdtnokyqbitrxtaadtf = Math.max(1.0E-6, var1);
   }

   public double bbjzseetjklyxvgadtu() {
      return this.bdtnokyqbitrxtaadtf;
   }

   public void bhxqotgssmnhsolyerz(double var1, double var3) {
      this.bmttxfnwnvonluqkriv = var1;
      this.bygcurmsnaixzewnqph = var3;
   }

   public void bevezzlhuekzhmrigpm() {
      if (Double.isFinite(this.bmttxfnwnvonluqkriv) && this.bmttxfnwnvonluqkriv != 0.0) {
         this.btnzbzunlprvhlosemw.bvgzgwrclrwtmyyzdmz(this.btnzbzunlprvhlosemw.bhjfvyxsgudcgswdbor() + this.bmttxfnwnvonluqkriv / this.bdtnokyqbitrxtaadtf);
      }

      if (Double.isFinite(this.bygcurmsnaixzewnqph) && this.bygcurmsnaixzewnqph != 0.0) {
         this.bxluehadmamsmsvupns.bvgzgwrclrwtmyyzdmz(this.bxluehadmamsmsvupns.bhjfvyxsgudcgswdbor() + this.bygcurmsnaixzewnqph / this.bdtnokyqbitrxtaadtf);
      }

      this.bmttxfnwnvonluqkriv = this.bygcurmsnaixzewnqph = 0.0;
   }

   public int x() {
      return this.x;
   }

   public int y() {
      return this.y;
   }

   public int w() {
      return this.bwubobsbbfussgcskut;
   }

   public int h() {
      return this.bhfuvhyftwmtzjuykhj;
   }

   public com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bsqbgeizkuvoqfzjyux() {
      return this.btnzbzunlprvhlosemw;
   }

   public com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmmtzkufvdnzvngjkau() {
      return this.bxluehadmamsmsvupns;
   }

   public com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmdswfdromwxdmjjigo() {
      return this.bjhccplcieyfjiaojzx;
   }
}
