package com.bulletclient.client.compat.anubis.esp;

import com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn;
import com.bulletclient.client.compat.anubis.module.setting.bssjifcbliuubueddkh;
import com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz;
import com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class bfxqezogxjgsojjjzvw {
   public static final String bgwhohbsujpuiemlvcw = "Outline";
   public static final String bcbqlqxprgilaoyqcgq = "Boxes";
   public final bqvfnbleutdmpguxhqn bwhkeubfxxvlrrnioru;
   public final bvgzgwrclrwtmyyzdmz bdratrbhkavtflktchi;
   public final bvgzgwrclrwtmyyzdmz bmwotcneisoiblmrzis;
   public final bvgzgwrclrwtmyyzdmz bxdxajmsfkjpujdopoo;
   public final bvvjsfohvxmiundfxqx bclvscjiupdqljjgubw;
   public final bvvjsfohvxmiundfxqx bziigdqomabhegwdmdh;
   public final bvvjsfohvxmiundfxqx botfyukitwjxupepajb;
   public final bvgzgwrclrwtmyyzdmz bxjhsnyjtpyjapqaewa;

   public bfxqezogxjgsojjjzvw(bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv var1, String var2, float var3, float var4) {
      this.bwhkeubfxxvlrrnioru = var1.add("shape", new bqvfnbleutdmpguxhqn("Shape", var2, "Outline", "Boxes"));
      this.bdratrbhkavtflktchi = var1.add("box-size", new bvgzgwrclrwtmyyzdmz("Box Size", 1.0F, 0.1F, 2.0F).bvgzgwrclrwtmyyzdmz(0.1F));
      this.bmwotcneisoiblmrzis = var1.add("fill-alpha", new bvgzgwrclrwtmyyzdmz("Fill Alpha", var3, 0.0F, 1.0F).bvgzgwrclrwtmyyzdmz(0.05F));
      this.bxdxajmsfkjpujdopoo = var1.add("line-width", new bvgzgwrclrwtmyyzdmz("Line Width", 1.5F, 0.5F, 5.0F).bvgzgwrclrwtmyyzdmz(0.5F));
      this.bclvscjiupdqljjgubw = var1.add("glow", new bvvjsfohvxmiundfxqx("Glow", true));
      this.bziigdqomabhegwdmdh = var1.add("distance-fade", new bvvjsfohvxmiundfxqx("Distance Fade", true));
      this.botfyukitwjxupepajb = var1.add("reveal", new bvvjsfohvxmiundfxqx("Reveal Animation", true));
      this.bxjhsnyjtpyjapqaewa = var1.add("range", new bvgzgwrclrwtmyyzdmz("Range", var4, 16.0F, 2048.0F).bvgzgwrclrwtmyyzdmz(1.0F));
      this.bdratrbhkavtflktchi.bkctflqpmnptkckehdv(() -> this.bwhkeubfxxvlrrnioru.bzasaihdbjxonxhsoky("Boxes"));
   }

   public boolean outline() {
      return this.bwhkeubfxxvlrrnioru.bzasaihdbjxonxhsoky("Outline");
   }

   @Environment(EnvType.CLIENT)
   public interface bkctflqpmnptkckehdv {
      <S extends bssjifcbliuubueddkh> S add(String var1, S var2);
   }
}
