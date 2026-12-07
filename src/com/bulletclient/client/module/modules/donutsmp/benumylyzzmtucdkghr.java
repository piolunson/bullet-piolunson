package com.bulletclient.client.module.modules.donutsmp;

import com.bulletclient.client.Client;
import com.bulletclient.client.module.modules.combat.bobwzwehhhdsnmvhjhg;
import com.bulletclient.client.module.modules.combat.btaomodwytqnozbssan;
import com.bulletclient.client.util.bapaeqawaqkrfczvifo;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bceidagvmxdbokscogo;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.becwcijvkntprarvpxs;
import com.bulletclient.client.util.bekhfizzszzowbgsven;
import com.bulletclient.client.util.bescfdgktljbzbmboxm;
import com.bulletclient.client.util.bfnovcydpakgdbvmmtz;
import com.bulletclient.client.util.bgzuybapmtnvyoriaaq;
import com.bulletclient.client.util.bidiszzbbfpxgtknvea;
import com.bulletclient.client.util.bixdjmcqmjqfaeqceiz;
import com.bulletclient.client.util.bjosjdfhwlnzargvjfx;
import com.bulletclient.client.util.bjsrnjlsuiuzuawrjxu;
import com.bulletclient.client.util.bjuxukgylcsbedognww;
import com.bulletclient.client.util.bldjdlxieogqyxwrpra;
import com.bulletclient.client.util.bllkcguuenhxypmoyyg;
import com.bulletclient.client.util.bmptaypabtwkqrzonfw;
import com.bulletclient.client.util.bmqmfqogakvudmvtccj;
import com.bulletclient.client.util.bmsiagvvqmtpsklemjm;
import com.bulletclient.client.util.bngkmnybykltjerwmep;
import com.bulletclient.client.util.boayzxcusktlahhgnck;
import com.bulletclient.client.util.bpvipqeywyzezvkpfch;
import com.bulletclient.client.util.bqdnwialmgazjchfykn;
import com.bulletclient.client.util.bqxnpeqcjtzsnnivdcq;
import com.bulletclient.client.util.briqjsvflebwnawlima;
import com.bulletclient.client.util.budzcmqzxpmvwvnqgqv;
import com.bulletclient.client.util.buugagngkenshvqmngx;
import com.bulletclient.client.util.bvzncaqippgtpxglfhg;
import com.bulletclient.client.util.bwtmjyoodldjlwlvais;
import com.bulletclient.client.util.bytteyvhngibwugnnoe;
import java.io.IOException;
import java.lang.System.Logger.Level;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import net.minecraft.class_10185;
import net.minecraft.class_1268;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2346;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_2769;
import net.minecraft.class_2960;
import net.minecraft.class_315;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_465;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class benumylyzzmtucdkghr extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan, bapaeqawaqkrfczvifo {
   private static com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr bidrwbbixzbsevuitwn;
   private static volatile boolean blgcsghveqbllaslcxc;
   private final bfnovcydpakgdbvmmtz bvmrpdymznfyuiijbjz = new bfnovcydpakgdbvmmtz();
   private Future<?> bdlebmwvzoqswtvlkvq;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bdkmkxrhthbvkxkvmoa = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Plan", "Platform", "Platform", "Walls", "Hollow Room", "Schematic")
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bgmphnnijbnuaeweaqk = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Conflicts", "Skip", "Skip", "Pause")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzjflfqyntvfhhjkzuh = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Width", 5.0, 1.0, 32.0, true),
      () -> !this.bdkmkxrhthbvkxkvmoa.bzasaihdbjxonxhsoky("Schematic")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bofbdhefeylwvocwkxb = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Depth", 5.0, 1.0, 32.0, true),
      () -> !this.bdkmkxrhthbvkxkvmoa.bzasaihdbjxonxhsoky("Schematic")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq baxlgvyoqygoyvjutkz = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Height", 4.0, 1.0, 16.0, true),
      () -> this.bdkmkxrhthbvkxkvmoa.bzasaihdbjxonxhsoky("Walls") || this.bdkmkxrhthbvkxkvmoa.bzasaihdbjxonxhsoky("Hollow Room")
   );
   private final com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr bgkyaiucboduaaquszu = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr("Schematic Path (.schem v2/v3 geometry; no entity NBT)", "", 1024),
      () -> this.bdkmkxrhthbvkxkvmoa.bzasaihdbjxonxhsoky("Schematic")
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzsqfshyizlaakqvawt = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Use Matching Hotbar Blocks", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bulkemrrldtjptecrqx = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Walk on Loaded Ground", true)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bdmkmxdjzjphkgekhjd = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Materials From", "All Sources", "All Sources", "Inventory", "Shulkers", "Chests")
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnofydwcflutjpwvnpb = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Eat At Hunger", 8.0, 0.0, 19.0, true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw btivfjfgywwigxejeqk = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Silent Placement", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzmyvnyzzedkjgliqmq = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Placement Delay (ms)", 100.0, 50.0, 1500.0, true, 50.0)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwbchjakuiyzbatwnnm = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Confirmation Timeout (ms)", 3000.0, 1000.0, 10000.0, true, 250.0)
   );
   private final Map<String, class_2680> bmgncnvypmphlhvgzdz = new HashMap();
   private final bidiszzbbfpxgtknvea.bkctflqpmnptkckehdv<class_2338, class_2680> bgmopctplylhdvcjhdo = new bidiszzbbfpxgtknvea.bkctflqpmnptkckehdv<>();
   private final boayzxcusktlahhgnck bzdhimcnrnbcvcprsfg = new boayzxcusktlahhgnck();
   private bngkmnybykltjerwmep bjahqemtebphpycgndu;
   private bngkmnybykltjerwmep bliignruazkpbwcqhlw;
   private bekhfizzszzowbgsven bvwgapraueprrqbgzsj;
   private bpvipqeywyzezvkpfch bqfbslksbzveuclccta;
   private final bwtmjyoodldjlwlvais btdknzfuvbhwxbsrbwt = new bwtmjyoodldjlwlvais();
   private final becwcijvkntprarvpxs baskiyfrmideriwcejf = new becwcijvkntprarvpxs();
   private class_315 butityndxxgtfllbzod;
   private bidiszzbbfpxgtknvea brmjteznrhfzzaxytfl;
   private class_746 bzovqxpfdeampmnceco;
   private class_638 bhycbvmsjclzqlyrmmk;
   private Object bssjifcbliuubueddkh;
   private class_2338 bqjzngwbwjgglucrnig;
   private com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv bmvkahozlzizduvauze;
   private com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr.benumylyzzmtucdkghr bxnxqivqskqgedelhmo;
   private bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw bhddlcpudporsauzkam;
   private boolean bzyxxmdhdcaamzvolqn;
   private boolean beloaqdwitadtrfxjvw;
   private boolean bnmqydwtmahqjfzicva;
   private boolean byxazfvcgwkhlzababt;
   private float babrycqdpczfdwfyifr;
   private float bfubihgrpqvdtdyfcge;
   private int bhyjbvmdbusyktsroac = -1;
   private int bdkcyvtfndylczspiqg;
   private int baxhfarslcjkmllqtja;
   private long beyikgbjezinfruipgi;
   private String bkrzonaqwatumezrnxj = "";
   private String bnfiksxhvqhbkefhdec = "Choose a schematic to place its hologram.";
   private String bdwluuhpzwtoqmbrdqb = "";
   private long bpujyvltvzyhvsbyuxc;
   private String bkrxmfrhlzcgwqdzprx = "";
   private boolean bfhbpayjuvmgkzleydy;
   private bngkmnybykltjerwmep.bkctflqpmnptkckehdv bzehtnrefydxfhxivkv;
   private bngkmnybykltjerwmep.bkctflqpmnptkckehdv bxxsaqyziyxndklgcel;
   private bngkmnybykltjerwmep.bkctflqpmnptkckehdv bpxsjgxmqpduyxdguuf;
   private String brhffxujankqyjlhaqn = "Skip";
   private final buugagngkenshvqmngx buygtoiumdbafqxvsey = new buugagngkenshvqmngx();
   private bjsrnjlsuiuzuawrjxu.bkctflqpmnptkckehdv bsrgfqiyjbastriptxo;
   private bescfdgktljbzbmboxm buywyixxnigzytwqtnp;
   private class_746 boixpkcllzqbepjvwdv;
   private class_638 brvczpysltasczkaroq;
   private Object boceaofyuujllsvhzud;
   private bllkcguuenhxypmoyyg bobwogfqiewlqejqyzv;
   private bqxnpeqcjtzsnnivdcq bbmvjnjjdwwofggbaoq;
   private boolean bhiahrlvtwgrsdaqyjc;
   private boolean blsetidmhflqshbcpwa;
   private int brrrsedipuqfskpkeis;
   private long bqccqliyaybkhxzszah;
   private List<class_2338> bchmyzlxhchwiibzsds = List.of();
   private long blcjliuyyvrntrhbmln;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bcvkfvobuwlnumpoihk = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Hologram Style", "Outline", "Outline", "Solid")
   );
   private boolean bwwqblqmrqfnasopitr;
   private float bzzcfjzzokagipkivxl;
   private float bgijgmyngbjfzpkkozx;
   private Object bxchfyqztplzykmetrz;
   private Object bpvjytgtyrgzhnesaor;
   private Object bfuzvvshpcpcxnhybqw;

   public benumylyzzmtucdkghr() {
      super(
         "AutoBuilder",
         "Choose a detected schematic and build its block layout with native placement",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.DONUTSMP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      bidrwbbixzbsevuitwn = this;
      btaomodwytqnozbssan.bkctflqpmnptkckehdv(this);
      bixdjmcqmjqfaeqceiz.bsxubcxqdnuuobulofm(com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr::bedybgbnrhdugmwapha);
   }

   @Override
   public boolean bbpoeicgalovptcdsup() {
      return this.btivfjfgywwigxejeqk.bmwcsftxhkayxvxszyk();
   }

   private boolean bpuqcrkliiltdtdjmvr() {
      return this.blnkycjhotsdbmeggss()
         && this.bqfbslksbzveuclccta != null
         && this.bqfbslksbzveuclccta.bjqlglmjxmipccyptea()
         && this.bqfbslksbzveuclccta.bnyczljgrgrtfjswnvo()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5765()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6128()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_5681()
         && bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(this)
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()
         && (this.bxlmatrogqhhngijwkl.method_1569() || bytiqqkkzskhbxwjkai());
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      return this.bwwqblqmrqfnasopitr
         && this.bbpoeicgalovptcdsup()
         && this.bpuqcrkliiltdtdjmvr()
         && this.bxchfyqztplzykmetrz == this.bxlmatrogqhhngijwkl.field_1724
         && this.bpvjytgtyrgzhnesaor == this.bxlmatrogqhhngijwkl.field_1687
         && this.bfuzvvshpcpcxnhybqw == this.bxlmatrogqhhngijwkl.method_1562().method_48296();
   }

   @Override
   public float bijbulkryqytymwnzzg() {
      return this.bzzcfjzzokagipkivxl;
   }

   @Override
   public float bbrhegaptrijiyhlren() {
      return this.bgijgmyngbjfzpkkozx;
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return 2;
   }

   @Override
   public boolean bkppqgcphdhhprnbave() {
      return bytiqqkkzskhbxwjkai() && this.bfnsuzvcsbyccduijpu();
   }

   @Override
   public void bjbuqboszjjecjhwvtr(float var1, float var2) {
      if (this.bbpoeicgalovptcdsup() && this.bpuqcrkliiltdtdjmvr() && Float.isFinite(var1) && Float.isFinite(var2)) {
         class_746 var3 = this.bxlmatrogqhhngijwkl.field_1724;
         class_634 var4 = this.bxlmatrogqhhngijwkl.method_1562();
         class_2535 var5 = var4.method_48296();
         bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var6 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
         boolean var7 = bqdnwialmgazjchfykn.benumylyzzmtucdkghr(
            var6, var5, var3, this.bxlmatrogqhhngijwkl.field_1687, var3.method_23317(), var3.method_23318(), var3.method_23321(), var3.method_5751()
         );
         float var8 = var7 ? var6.yaw() : (bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy() ? bdouxrpiozhfqfxdiem.bedcfyfrsffjtekvrji() : var3.method_36454());
         float var9 = var7 ? var6.pitch() : (bdouxrpiozhfqfxdiem.bpzpofhfppspqjnhzyy() ? bdouxrpiozhfqfxdiem.bkbywhjeernwrivvvnq() : var3.method_36455());
         this.bzzcfjzzokagipkivxl = var8 + class_3532.method_15363(class_3532.method_15393(var1 - var8), -35.0F, 35.0F);
         this.bgijgmyngbjfzpkkozx = class_3532.method_15363(var9 + class_3532.method_15363(var2 - var9, -25.0F, 25.0F), -90.0F, 90.0F);
         this.bxchfyqztplzykmetrz = var3;
         this.bpvjytgtyrgzhnesaor = this.bxlmatrogqhhngijwkl.field_1687;
         this.bfuzvvshpcpcxnhybqw = var5;
         this.bwwqblqmrqfnasopitr = true;
      } else {
         this.bnnlsesjyibrosxjvnj();
      }
   }

   private void bnnlsesjyibrosxjvnj() {
      this.bwwqblqmrqfnasopitr = false;
      this.bxchfyqztplzykmetrz = this.bpvjytgtyrgzhnesaor = this.bfuzvvshpcpcxnhybqw = null;
   }

   public static com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr bkofnggkjcwfvtdicfb() {
      return bidrwbbixzbsevuitwn;
   }

   public static boolean bytiqqkkzskhbxwjkai() {
      com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr var0 = bidrwbbixzbsevuitwn;
      return var0 != null
         && var0.blnkycjhotsdbmeggss()
         && !var0.bxlmatrogqhhngijwkl.method_1569()
         && !com.bulletclient.client.module.bsxubcxqdnuuobulofm.boycjgxlnfzamdvxzrj.blyqfgpztbefzixauic()
         && bldjdlxieogqyxwrpra.bmhamemlnzsgtvxwgsc()
         && var0.bxlmatrogqhhngijwkl.field_1724 != null
         && var0.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && var0.bxlmatrogqhhngijwkl.field_1687 != null
         && var0.bxlmatrogqhhngijwkl.method_1562() != null
         && var0.bxlmatrogqhhngijwkl.field_1761 != null
         && bmqmfqogakvudmvtccj.bcifyccxyqvmcodcekh(var0)
         && (
            var0.bqfbslksbzveuclccta != null
               ? var0.bqfbslksbzveuclccta.bjqlglmjxmipccyptea() && var0.bqfbslksbzveuclccta.bnyczljgrgrtfjswnvo()
               : var0.bzyxxmdhdcaamzvolqn && var0.bvwgapraueprrqbgzsj != null
         );
   }

   public static void bduixqxhqwyqnnluftg() {
      com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr var0 = bidrwbbixzbsevuitwn;
      if (var0 == null) {
         blgcsghveqbllaslcxc = false;
      } else {
         if (var0.bqfbslksbzveuclccta != null) {
            var0.bqfbslksbzveuclccta.bwbnaslleukhfdjuiun();
         }

         if (!bytiqqkkzskhbxwjkai() || var0.butityndxxgtfllbzod != null && var0.butityndxxgtfllbzod != var0.bxlmatrogqhhngijwkl.field_1690) {
            var0.bedhyilepocvdtbvvkp();
         }

         if (bytiqqkkzskhbxwjkai()) {
            blgcsghveqbllaslcxc = true;
            var0.butityndxxgtfllbzod = var0.bxlmatrogqhhngijwkl.field_1690;
            var0.butityndxxgtfllbzod.field_1837 = var0.baskiyfrmideriwcejf.bfxqezogxjgsojjjzvw(var0.butityndxxgtfllbzod, var0.butityndxxgtfllbzod.field_1837);
         }
      }
   }

   public static boolean birifopkrwahjqtmbqy() {
      return blgcsghveqbllaslcxc;
   }

   public static void bboqtaurjledlgftyad() {
      com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr var0 = bidrwbbixzbsevuitwn;
      if (var0 != null) {
         var0.bedhyilepocvdtbvvkp();
      } else {
         blgcsghveqbllaslcxc = false;
      }
   }

   private void bedhyilepocvdtbvvkp() {
      blgcsghveqbllaslcxc = false;
      if (this.butityndxxgtfllbzod != null) {
         this.butityndxxgtfllbzod.field_1837 = this.baskiyfrmideriwcejf.bvvjsfohvxmiundfxqx(this.butityndxxgtfllbzod, this.butityndxxgtfllbzod.field_1837);
         this.butityndxxgtfllbzod = null;
      }
   }

   public boolean bpqqekgcizmwugbjhgx() {
      return this.beloaqdwitadtrfxjvw || this.bzyxxmdhdcaamzvolqn;
   }

   public boolean bmeloikkjylijnazkbh() {
      return this.bqfbslksbzveuclccta != null ? !this.bqfbslksbzveuclccta.done() : this.bqjzngwbwjgglucrnig != null && this.brmjteznrhfzzaxytfl != null;
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bqfbslksbzveuclccta == null ? this.bnfiksxhvqhbkefhdec : this.bqfbslksbzveuclccta.status();
   }

   @Override
   public String bzmveneirjkmrmmpmil() {
      if (this.bqfbslksbzveuclccta != null) {
         return this.bqfbslksbzveuclccta.bjpwqccizzbjvugrljp()
            + "/"
            + this.bqfbslksbzveuclccta.buvqsrqvjrmjdcwnnxl()
            + (this.bqfbslksbzveuclccta.done() ? " complete" : (this.bqfbslksbzveuclccta.bjqlglmjxmipccyptea() ? " building" : " paused"));
      } else {
         return this.brmjteznrhfzzaxytfl == null
            ? "Paused"
            : this.brmjteznrhfzzaxytfl.completed()
               + " match + "
               + this.brmjteznrhfzzaxytfl.bixsehvcdddeevkxyqw()
               + " skip / "
               + this.brmjteznrhfzzaxytfl.size()
               + (this.beloaqdwitadtrfxjvw ? " building" : (this.byxazfvcgwkhlzababt ? " finished" : " paused"));
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bnfiksxhvqhbkefhdec = "Choose a schematic to place its hologram.";
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bndhrqvfmbbedtowrgh();
      this.bijaoccqrjulvgqezyh();
      if (this.bqfbslksbzveuclccta != null && !this.bqfbslksbzveuclccta.done()) {
         this.bagrdiehfoleyifnkvk("Stopped; Resume retains the full survival job");
      } else {
         this.bjsgadaoxdgypzjgjtj("Stopped");
      }
   }

   public void bmurecbhdfnchnhouej() {
      if (!this.bdtldvbxpuqqjoufuuy()) {
         if (this.bvmrpdymznfyuiijbjz.bkbppwnxumcqusamrqn().phase() == bfnovcydpakgdbvmmtz.bkctflqpmnptkckehdv.LOADING) {
            this.bnfiksxhvqhbkefhdec = "Loading the schematic. Please wait.";
         } else if (this.bdkmkxrhthbvkxkvmoa.bzasaihdbjxonxhsoky("Schematic") && this.bqfbslksbzveuclccta == null && !this.bmyoqgfpuzdogcubizh()) {
            this.bobqzplnccpedyxrvjk();
         } else if (!this.blnkycjhotsdbmeggss()) {
            this.bnfiksxhvqhbkefhdec = "Enable AutoBuilder before Start";
         } else if (this.bqfbslksbzveuclccta != null) {
            if (this.bqfbslksbzveuclccta.done()) {
               this.bnfiksxhvqhbkefhdec = "This job is complete; Reset before choosing a new origin";
            } else {
               this.bzyxxmdhdcaamzvolqn = true;
               this.byxazfvcgwkhlzababt = false;
               this.bnfiksxhvqhbkefhdec = "Resume armed; close the menu to continue";
            }
         } else {
            this.batcwjigdnxpflpsoqp();
            if (this.bgmopctplylhdvcjhdo.brvjtilqtjxmybizngz() != null) {
               this.bnfiksxhvqhbkefhdec = "Start blocked: waiting for the previous predicted placement to settle; Reset cannot bypass confirmation";
            } else if (this.brmjteznrhfzzaxytfl != null && this.brmjteznrhfzzaxytfl.bxawwhejgcxwudkgcbm()) {
               this.bnfiksxhvqhbkefhdec = "Reset after a rejected or unconfirmed placement";
            } else if (this.bliignruazkpbwcqhlw != null && !this.bkrzonaqwatumezrnxj.isEmpty() && !this.bkrzonaqwatumezrnxj.equals(this.bdnrfcwgtqrlwxamasr())) {
               this.bnfiksxhvqhbkefhdec = "Settings changed; Reset before starting the new plan";
            } else {
               this.bzyxxmdhdcaamzvolqn = true;
               this.byxazfvcgwkhlzababt = false;
               this.bnfiksxhvqhbkefhdec = "Start armed; close the menu to begin";
            }
         }
      }
   }

   public void bbcjzsqvhmuwyulqhpe() {
      this.bagrdiehfoleyifnkvk("Paused by user");
   }

   public void behrvpkqizzhuviibro() {
      this.bijaoccqrjulvgqezyh();
      if (this.bqfbslksbzveuclccta != null && !this.bqfbslksbzveuclccta.done() && this.bqfbslksbzveuclccta.bnyczljgrgrtfjswnvo()) {
         this.bqfbslksbzveuclccta.bqkygwxqiuclgvfqitn();
         this.bzyxxmdhdcaamzvolqn = true;
         this.beloaqdwitadtrfxjvw = false;
         this.bnfiksxhvqhbkefhdec = "Cleanup armed; close this menu to return supplies and remove temporary work";
      } else {
         this.bjsgadaoxdgypzjgjtj("Reset. Aim at the first support face, then Start.");
      }
   }

   public void bhajhbzmofsbqgyuiwa() {
      this.brjmflnnuwtobramjjj(false);
   }

   private void brjmflnnuwtobramjjj(boolean var1) {
      if (this.bqfbslksbzveuclccta != null && !this.bqfbslksbzveuclccta.done()) {
         this.bnfiksxhvqhbkefhdec = "Reset and finish automatic cleanup before choosing another schematic";
      } else {
         if (this.bdlebmwvzoqswtvlkvq != null) {
            this.bdlebmwvzoqswtvlkvq.cancel(true);
         }

         this.bjsgadaoxdgypzjgjtj("Loading schematic");
         this.bjahqemtebphpycgndu = null;
         this.bhiahrlvtwgrsdaqyjc = var1;

         bfnovcydpakgdbvmmtz.benumylyzzmtucdkghr var2;
         try {
            if (this.bgkyaiucboduaaquszu.bftnhtyrririhlmzfns().isBlank()) {
               throw new IllegalArgumentException("Choose a schematic from the file list.");
            }

            var2 = this.bvmrpdymznfyuiijbjz.btaomodwytqnozbssan(Path.of(this.bgkyaiucboduaaquszu.bftnhtyrririhlmzfns().trim()));
         } catch (RuntimeException var6) {
            this.bvmrpdymznfyuiijbjz.bltbyttwngqgzxowjpf(var6.getMessage());
            this.bnfiksxhvqhbkefhdec = "Import failed: " + var6.getMessage();
            return;
         }

         String var3 = this.bdnrfcwgtqrlwxamasr();
         this.bnfiksxhvqhbkefhdec = "Loading " + var2.path().getFileName() + "...";

         try {
            this.bdlebmwvzoqswtvlkvq = bjuxukgylcsbedognww.bowcxqfcmiqxuqqpbbc(() -> {
               try {
                  bjsrnjlsuiuzuawrjxu.bkctflqpmnptkckehdv var3x = bjsrnjlsuiuzuawrjxu.bobwzwehhhdsnmvhjhg(var2.path());
                  this.bxlmatrogqhhngijwkl.execute(() -> this.bkctflqpmnptkckehdv(var2, var3, var3x));
               } catch (RuntimeException | IOException var4) {
                  this.bxlmatrogqhhngijwkl.execute(() -> {
                     if (this.bvmrpdymznfyuiijbjz.benumylyzzmtucdkghr(var2, var4.getMessage())) {
                        this.bnfiksxhvqhbkefhdec = "Import failed: " + var4.getMessage();
                     }
                  });
               }
            });
         } catch (RuntimeException var5) {
            this.bvmrpdymznfyuiijbjz.benumylyzzmtucdkghr(var2, "File loading is busy. Try again in a moment.");
            this.bnfiksxhvqhbkefhdec = "File loading is busy. Try again in a moment.";
         }
      }
   }

   private void bkctflqpmnptkckehdv(bfnovcydpakgdbvmmtz.benumylyzzmtucdkghr var1, String var2, bjsrnjlsuiuzuawrjxu.bkctflqpmnptkckehdv var3) {
      if (this.bvmrpdymznfyuiijbjz.bkctflqpmnptkckehdv(var1)) {
         if (!var2.equals(this.bdnrfcwgtqrlwxamasr())) {
            this.bvmrpdymznfyuiijbjz.benumylyzzmtucdkghr(var1, "Settings changed while loading. Choose the file again.");
            this.bnfiksxhvqhbkefhdec = "Settings changed while loading. Choose the file again.";
         } else {
            try {
               HashMap var4 = new HashMap();

               for (bngkmnybykltjerwmep.bkctflqpmnptkckehdv var6 : var3.plan().cells()) {
                  var4.computeIfAbsent(var6.state(), com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr::bvghaodnnuvasfdzzux);
               }

               if (!this.bvmrpdymznfyuiijbjz.bkctflqpmnptkckehdv(var1, var3)) {
                  return;
               }

               this.bjahqemtebphpycgndu = var3.plan();
               this.bvwgapraueprrqbgzsj = var3.survival();
               this.bmgncnvypmphlhvgzdz.clear();
               this.bmgncnvypmphlhvgzdz.putAll(var4);
               this.bdkmkxrhthbvkxkvmoa.bxlrbwggitbjmynjyzm("Schematic");
               this.bkrxmfrhlzcgwqdzprx = this.bgkyaiucboduaaquszu.bftnhtyrririhlmzfns();
               this.bnfiksxhvqhbkefhdec = "Loaded "
                  + this.bjahqemtebphpycgndu.cells().size()
                  + " blocks. "
                  + (var3.manualSteps().isEmpty() ? "Place the hologram, confirm, then Start." : "Some operations are unsupported.");
               if (this.bhiahrlvtwgrsdaqyjc) {
                  this.bhiahrlvtwgrsdaqyjc = false;
                  this.bobqzplnccpedyxrvjk();
               }
            } catch (RuntimeException var7) {
               this.bvmrpdymznfyuiijbjz.benumylyzzmtucdkghr(var1, var7.getMessage());
               this.bnfiksxhvqhbkefhdec = "Import failed: " + var7.getMessage();
            }
         }
      }
   }

   public bfnovcydpakgdbvmmtz.bfxqezogxjgsojjjzvw bkggsyzgtnxuniwygyt() {
      return this.bvmrpdymznfyuiijbjz.bkbppwnxumcqusamrqn();
   }

   public void bqvfnbleutdmpguxhqn(Path var1) {
      this.bgkyaiucboduaaquszu.bxlrbwggitbjmynjyzm(var1.toAbsolutePath().normalize().toString());
      this.brjmflnnuwtobramjjj(true);
   }

   public boolean broqeaxsdxcpqkhryiv() {
      if (this.bvmrpdymznfyuiijbjz.bkbppwnxumcqusamrqn().phase() != bfnovcydpakgdbvmmtz.bkctflqpmnptkckehdv.READY) {
         return this.bixuykhuwvjsdcaxaeb("Choose a schematic first.");
      } else if (!this.bdkmkxrhthbvkxkvmoa.bzasaihdbjxonxhsoky("Schematic") || !this.bkrxmfrhlzcgwqdzprx.equals(this.bgkyaiucboduaaquszu.bftnhtyrririhlmzfns())
         )
       {
         return this.bixuykhuwvjsdcaxaeb("Choose the schematic again before starting.");
      } else if (this.bxlmatrogqhhngijwkl.field_1724 == null || this.bxlmatrogqhhngijwkl.field_1687 == null || this.bxlmatrogqhhngijwkl.method_1562() == null) {
         return this.bixuykhuwvjsdcaxaeb("Join a world before building.");
      } else if (this.bqfbslksbzveuclccta != null && this.bqfbslksbzveuclccta.done()) {
         this.bobqzplnccpedyxrvjk();
         return false;
      } else if (!this.bmyoqgfpuzdogcubizh()) {
         this.bobqzplnccpedyxrvjk();
         return false;
      } else if (this.bobwogfqiewlqejqyzv != null && this.bobwogfqiewlqejqyzv.active()) {
         return this.bixuykhuwvjsdcaxaeb("Finishing the nearby storage check.");
      } else {
         if (this.bobwogfqiewlqejqyzv != null) {
            this.bobwogfqiewlqejqyzv.bvndcteukjafoabmecx("Storage handed to construction");
            this.bobwogfqiewlqejqyzv = null;
         }

         if (!this.blnkycjhotsdbmeggss()) {
            this.setEnabled(true);
         }

         this.bmurecbhdfnchnhouej();
         if (this.bzyxxmdhdcaamzvolqn && this.bqjzngwbwjgglucrnig == null) {
            this.bfhbpayjuvmgkzleydy = true;
         }

         boolean var1 = this.bzyxxmdhdcaamzvolqn || this.beloaqdwitadtrfxjvw;
         this.busbuyzahblgicbusjp(var1 ? "Starting " + this.bvmrpdymznfyuiijbjz.bkbppwnxumcqusamrqn().name() + "." : this.bmvzrzkeketbzabjbig());
         return var1;
      }
   }

   private boolean bixuykhuwvjsdcaxaeb(String var1) {
      this.bnfiksxhvqhbkefhdec = var1;
      this.busbuyzahblgicbusjp(var1);
      return false;
   }

   private boolean bxfbzegbsucgsacjmbl() {
      return this.boixpkcllzqbepjvwdv != null
         && this.boixpkcllzqbepjvwdv == this.bxlmatrogqhhngijwkl.field_1724
         && this.boixpkcllzqbepjvwdv.method_5805()
         && this.brvczpysltasczkaroq == this.bxlmatrogqhhngijwkl.field_1687
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.method_1562().method_48296() == this.boceaofyuujllsvhzud;
   }

   public boolean bmyoqgfpuzdogcubizh() {
      return this.buygtoiumdbafqxvsey.confirmed() && this.bxfbzegbsucgsacjmbl()
         || this.bqfbslksbzveuclccta != null
            && !this.bqfbslksbzveuclccta.done()
            && this.bqfbslksbzveuclccta.bnyczljgrgrtfjswnvo()
            && this.bqjzngwbwjgglucrnig != null;
   }

   public boolean bmdubaclbjetkynvpjw() {
      return this.buygtoiumdbafqxvsey.bbfizldkxfrkllmtrpy() && this.bxfbzegbsucgsacjmbl();
   }

   public boolean bmnlazfyiniofvblrgj() {
      return this.bsrgfqiyjbastriptxo != null && this.buygtoiumdbafqxvsey.bwcgdxltujyouofwvgw() != null && this.bxfbzegbsucgsacjmbl();
   }

   public boolean blgxolzxbjjrlkdetxm() {
      return this.buygtoiumdbafqxvsey.valid();
   }

   public String bqxedammwhjmhbpqkrm() {
      return this.bcvkfvobuwlnumpoihk.bftnhtyrririhlmzfns();
   }

   public void bmthgmwfgwnulgfkqus(String var1) {
      this.bcvkfvobuwlnumpoihk.bxlrbwggitbjmynjyzm(var1);
      this.bqccqliyaybkhxzszah = 0L;
   }

   public boolean brpsijsrypgbhmxlzxa() {
      return this.bobwogfqiewlqejqyzv != null && this.bobwogfqiewlqejqyzv.active();
   }

   public class_2680 bkctflqpmnptkckehdv(bngkmnybykltjerwmep.bkctflqpmnptkckehdv var1) {
      return var1 != null && this.bxlmatrogqhhngijwkl.field_1687 != null
         ? (class_2680)this.bmgncnvypmphlhvgzdz
            .computeIfAbsent(var1.state(), com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr::bvghaodnnuvasfdzzux)
         : null;
   }

   public boolean benumylyzzmtucdkghr(bngkmnybykltjerwmep.bkctflqpmnptkckehdv var1) {
      class_2680 var2 = (class_2680)this.bmgncnvypmphlhvgzdz.get(var1.state());
      return var2 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bgzvrxfezketqqsmfir() != null
         && bmsiagvvqmtpsklemjm.bfxqezogxjgsojjjzvw(
            this.bxlmatrogqhhngijwkl.field_1687.method_8320(this.bgzvrxfezketqqsmfir().method_10069(var1.x(), var1.y(), var1.z())), var2
         );
   }

   public bngkmnybykltjerwmep bbyuxtrxsfyvpegpdtn() {
      return this.bsrgfqiyjbastriptxo == null ? null : this.bsrgfqiyjbastriptxo.plan();
   }

   public bescfdgktljbzbmboxm bqiqwgcwfiqfcqiznbm() {
      return this.buywyixxnigzytwqtnp;
   }

   public class_2338 bgzvrxfezketqqsmfir() {
      buugagngkenshvqmngx.benumylyzzmtucdkghr var1 = this.buygtoiumdbafqxvsey.bwcgdxltujyouofwvgw();
      return var1 == null ? null : new class_2338(var1.x(), var1.y(), var1.z());
   }

   public String bbetrdckynclfdnnmzd() {
      buugagngkenshvqmngx.benumylyzzmtucdkghr var1 = this.buygtoiumdbafqxvsey.bwcgdxltujyouofwvgw();
      return this.bmyoqgfpuzdogcubizh() && var1 != null
         ? "Position "
            + (var1.x() + this.buywyixxnigzytwqtnp.minX())
            + ", "
            + (var1.y() + this.buywyixxnigzytwqtnp.minY())
            + ", "
            + (var1.z() + this.buywyixxnigzytwqtnp.minZ())
            + " | Rotation "
            + var1.turns() * 90
            + " deg"
         : "Place and confirm the world hologram.";
   }

   public Map<String, Integer> bxpehjloldaahicoipb() {
      return this.bobwogfqiewlqejqyzv != null && this.bbmvjnjjdwwofggbaoq == this.bgeeqoxxjfvvcrwzxyq() ? this.bobwogfqiewlqejqyzv.counts() : Map.of();
   }

   public bqxnpeqcjtzsnnivdcq bgeeqoxxjfvvcrwzxyq() {
      return bqxnpeqcjtzsnnivdcq.baoaaiqfpbwpslyxaui(this.bdmkmxdjzjphkgekhjd.bftnhtyrririhlmzfns());
   }

   public int bvzypihpbqgulrvrqbe() {
      return this.bnofydwcflutjpwvnpb.bgchnprwtirmjdwzuhn();
   }

   public String bipurzrunktzutcncxy() {
      return this.bqfbslksbzveuclccta == null ? "Estimate after start" : this.btdknzfuvbhwxbsrbwt.label();
   }

   private void bmdhcnmvlgpxuetdhaz() {
      this.btdknzfuvbhwxbsrbwt
         .bkctflqpmnptkckehdv(
            this.bqfbslksbzveuclccta,
            System.nanoTime(),
            this.bqfbslksbzveuclccta != null && this.bqfbslksbzveuclccta.bjqlglmjxmipccyptea(),
            this.bqfbslksbzveuclccta == null ? 0 : this.bqfbslksbzveuclccta.bjpwqccizzbjvugrljp(),
            this.bqfbslksbzveuclccta == null ? 0 : this.bqfbslksbzveuclccta.buvqsrqvjrmjdcwnnxl(),
            this.bqfbslksbzveuclccta != null && this.bqfbslksbzveuclccta.done(),
            this.bqfbslksbzveuclccta != null && this.bqfbslksbzveuclccta.brkfyiwttwzmbldzkqm()
         );
   }

   public void bjxdqckuiesknxsfats(int var1) {
      this.bnofydwcflutjpwvnpb.bvgzgwrclrwtmyyzdmz(Math.max(0, Math.min(19, var1)));
   }

   public void bjiyifoxqitfnmmvpoz(String var1) {
      if (!this.beloaqdwitadtrfxjvw && !this.bzyxxmdhdcaamzvolqn && !this.brpsijsrypgbhmxlzxa() && !this.bmeloikkjylijnazkbh()) {
         this.bdmkmxdjzjphkgekhjd.bxlrbwggitbjmynjyzm(var1);
         if (this.bobwogfqiewlqejqyzv != null) {
            this.bobwogfqiewlqejqyzv.bvndcteukjafoabmecx("Material sources changed");
         }

         this.bobwogfqiewlqejqyzv = null;
         this.bbmvjnjjdwwofggbaoq = null;
      }
   }

   public String bszarbxuwbplvuicpex() {
      return this.bgeeqoxxjfvvcrwzxyq().label() + (this.bobwogfqiewlqejqyzv == null ? "" : " | " + this.bobwogfqiewlqejqyzv.status());
   }

   public void bobqzplnccpedyxrvjk() {
      if (this.bmdubaclbjetkynvpjw()) {
         this.bxlmatrogqhhngijwkl.method_1507(null);
      } else if (briqjsvflebwnawlima.active() || com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bluacvgjigfvupdhwhz()) {
         this.bixuykhuwvjsdcaxaeb("Finish the current item action before positioning.");
      } else if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.method_1562() != null) {
         if ((this.bqfbslksbzveuclccta == null || this.bqfbslksbzveuclccta.done()) && !this.beloaqdwitadtrfxjvw && !this.bzyxxmdhdcaamzvolqn) {
            bjsrnjlsuiuzuawrjxu.bkctflqpmnptkckehdv var1 = this.bvmrpdymznfyuiijbjz.bkbppwnxumcqusamrqn().loaded();
            if (var1 == null) {
               this.bixuykhuwvjsdcaxaeb("Choose a schematic first.");
            } else {
               if (this.bqfbslksbzveuclccta != null) {
                  this.bjsgadaoxdgypzjgjtj("Preparing another placement");
               }

               this.bndhrqvfmbbedtowrgh();
               if (!this.blnkycjhotsdbmeggss()) {
                  this.setEnabled(true);
               }

               this.boixpkcllzqbepjvwdv = this.bxlmatrogqhhngijwkl.field_1724;
               this.brvczpysltasczkaroq = this.bxlmatrogqhhngijwkl.field_1687;
               this.boceaofyuujllsvhzud = this.bxlmatrogqhhngijwkl.method_1562().method_48296();
               this.bsrgfqiyjbastriptxo = var1;
               this.buywyixxnigzytwqtnp = bescfdgktljbzbmboxm.of(var1.plan());
               this.bqjzngwbwjgglucrnig = null;
               this.buygtoiumdbafqxvsey.begin();
               this.bqccqliyaybkhxzszah = 0L;
               this.brpgbqkpkaszjubugkp();
               this.bxlmatrogqhhngijwkl.method_1507(null);
               this.busbuyzahblgicbusjp("R: rotate | RMB/Enter: confirm | V: style | Wheel: distance | Esc: cancel");
            }
         } else {
            this.bixuykhuwvjsdcaxaeb("Stop and Reset the current build before moving its hologram.");
         }
      } else {
         this.bixuykhuwvjsdcaxaeb("Join a world to place the hologram.");
      }
   }

   private void brpgbqkpkaszjubugkp() {
      if (this.bmdubaclbjetkynvpjw() && this.buywyixxnigzytwqtnp != null) {
         if (System.currentTimeMillis() >= this.blcjliuyyvrntrhbmln) {
            this.bjwirwqbezekgcvyzmn();
         }

         double var1 = Math.toRadians(this.bxlmatrogqhhngijwkl.field_1724.method_36454());
         this.buygtoiumdbafqxvsey
            .bkctflqpmnptkckehdv(
               var1,
               this.buywyixxnigzytwqtnp.maxX() - this.buywyixxnigzytwqtnp.minX() + 1,
               this.buywyixxnigzytwqtnp.maxZ() - this.buywyixxnigzytwqtnp.minZ() + 1
            );
         int var3 = (int)Math.floor(this.bxlmatrogqhhngijwkl.field_1724.method_23317() - Math.sin(var1) * this.buygtoiumdbafqxvsey.distance());
         int var4 = (int)Math.floor(this.bxlmatrogqhhngijwkl.field_1724.method_23321() + Math.cos(var1) * this.buygtoiumdbafqxvsey.distance());
         var3 -= (this.buywyixxnigzytwqtnp.maxX() - this.buywyixxnigzytwqtnp.minX()) / 2;
         var4 -= (this.buywyixxnigzytwqtnp.maxZ() - this.buywyixxnigzytwqtnp.minZ()) / 2;
         class_2338 var5 = null;

         for (int var6 = this.bxlmatrogqhhngijwkl.field_1724.method_24515().method_10264() + 4;
            var6 >= this.bxlmatrogqhhngijwkl.field_1724.method_24515().method_10264() - 16;
            var6--
         ) {
            class_2338 var7 = new class_2338(var3, var6, var4);
            if (!bgzuybapmtnvyoriaaq.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1687, var7)) {
               break;
            }

            class_2680 var8 = this.bxlmatrogqhhngijwkl.field_1687.method_8320(var7);
            if (!var8.method_26220(this.bxlmatrogqhhngijwkl.field_1687, var7).method_1110()) {
               var5 = var7.method_10084();
               break;
            }
         }

         int var16 = var5 == null ? this.bxlmatrogqhhngijwkl.field_1724.method_24515().method_10264() : var5.method_10264();
         class_2338 var17 = new class_2338(
            var3 - this.buywyixxnigzytwqtnp.minX(), var16 - this.buywyixxnigzytwqtnp.minY(), var4 - this.buywyixxnigzytwqtnp.minZ()
         );
         class_2338 var18 = var17.method_10069(this.buywyixxnigzytwqtnp.minX(), this.buywyixxnigzytwqtnp.minY(), this.buywyixxnigzytwqtnp.minZ());
         class_2338 var9 = var17.method_10069(this.buywyixxnigzytwqtnp.maxX(), this.buywyixxnigzytwqtnp.maxY(), this.buywyixxnigzytwqtnp.maxZ());
         boolean var10 = var5 != null
            && !this.bxlmatrogqhhngijwkl.field_1687.method_31606(var18)
            && !this.bxlmatrogqhhngijwkl.field_1687.method_31606(var9)
            && !new class_238(
                  var18.method_10263(), var18.method_10264(), var18.method_10260(), var9.method_10263() + 1, var9.method_10264() + 1, var9.method_10260() + 1
               )
               .method_994(this.bxlmatrogqhhngijwkl.field_1724.method_5829());

         for (int var11 = var18.method_10263() >> 4; var10 && var11 <= var9.method_10263() >> 4; var11++) {
            for (int var12 = var18.method_10260() >> 4; var10 && var12 <= var9.method_10260() >> 4; var12++) {
               var10 = bgzuybapmtnvyoriaaq.bvvjsfohvxmiundfxqx(
                  this.bxlmatrogqhhngijwkl.field_1687, new class_2338(var11 << 4, var18.method_10264(), var12 << 4)
               );
            }
         }

         boolean var19 = false;

         for (class_2338 var13 : this.bchmyzlxhchwiibzsds) {
            if (var13.method_10263() >= var18.method_10263()
               && var13.method_10263() <= var9.method_10263()
               && var13.method_10260() >= var18.method_10260()
               && var13.method_10260() <= var9.method_10260()) {
               var19 = true;
               var10 = false;
               break;
            }
         }

         this.buygtoiumdbafqxvsey.bfxqezogxjgsojjjzvw(var17.method_10263(), var17.method_10264(), var17.method_10260(), var10);
         this.bnfiksxhvqhbkefhdec = var10
            ? "Move to position | R rotate | RMB confirm"
            : (var19 ? "Move the hologram away from supply containers" : "Choose loaded ground away from the player");
      }
   }

   private void bjwirwqbezekgcvyzmn() {
      this.blcjliuyyvrntrhbmln = System.currentTimeMillis() + 1000L;
      ArrayList var1 = new ArrayList();
      class_2338 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_24515();

      for (class_2338 var4 : class_2338.method_10097(var2.method_10069(-12, -4, -12), var2.method_10069(12, 4, 12))) {
         if (bytteyvhngibwugnnoe.boqdqcsleionnxvtguc(var4) != null) {
            var1.add(var4.method_10062());
         }
      }

      this.bchmyzlxhchwiibzsds = List.copyOf(var1);
   }

   private void bzodrogkviwelnflhpo() {
      if (this.bmdubaclbjetkynvpjw()) {
         this.buygtoiumdbafqxvsey.bdyzlnzkomuloxndycq();
         this.bsrgfqiyjbastriptxo = bvzncaqippgtpxglfhg.bkctflqpmnptkckehdv(
            this.bvmrpdymznfyuiijbjz.bkbppwnxumcqusamrqn().loaded(), this.buygtoiumdbafqxvsey.turns()
         );
         this.buywyixxnigzytwqtnp = bescfdgktljbzbmboxm.of(this.bsrgfqiyjbastriptxo.plan());
         this.brpgbqkpkaszjubugkp();
      }
   }

   private void brgrfvgbqkfskwwcxpi() {
      this.bjwirwqbezekgcvyzmn();
      this.brpgbqkpkaszjubugkp();
      if (!this.buygtoiumdbafqxvsey.bfbwlnwqtzsqcatusxq()) {
         this.busbuyzahblgicbusjp("Choose a valid hologram position before confirming.");
      } else {
         this.bjahqemtebphpycgndu = this.bsrgfqiyjbastriptxo.plan();
         this.bvwgapraueprrqbgzsj = this.bsrgfqiyjbastriptxo.survival();
         this.bmgncnvypmphlhvgzdz.clear();

         for (bngkmnybykltjerwmep.bkctflqpmnptkckehdv var2 : this.bjahqemtebphpycgndu.cells()) {
            this.bmgncnvypmphlhvgzdz.computeIfAbsent(var2.state(), com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr::bvghaodnnuvasfdzzux);
         }

         this.bqjzngwbwjgglucrnig = this.bgzvrxfezketqqsmfir();
         this.bfhbpayjuvmgkzleydy = false;
         this.bnfiksxhvqhbkefhdec = "Position confirmed. Checking nearby storage.";
         this.bdspoxsdjpbossfqufv();
      }
   }

   public void bdspoxsdjpbossfqufv() {
      if (this.bmyoqgfpuzdogcubizh()
         && !this.beloaqdwitadtrfxjvw
         && !this.bzyxxmdhdcaamzvolqn
         && (this.bqfbslksbzveuclccta == null || this.bqfbslksbzveuclccta.done())) {
         if (this.bobwogfqiewlqejqyzv != null) {
            this.bobwogfqiewlqejqyzv.bvndcteukjafoabmecx("Starting another storage check");
         }

         class_2338 var1 = this.bqjzngwbwjgglucrnig
            .method_10069(this.buywyixxnigzytwqtnp.minX(), this.buywyixxnigzytwqtnp.minY(), this.buywyixxnigzytwqtnp.minZ());
         class_2338 var2 = this.bqjzngwbwjgglucrnig
            .method_10069(this.buywyixxnigzytwqtnp.maxX(), this.buywyixxnigzytwqtnp.maxY(), this.buywyixxnigzytwqtnp.maxZ());
         this.bbmvjnjjdwwofggbaoq = this.bgeeqoxxjfvvcrwzxyq();
         this.bobwogfqiewlqejqyzv = new bllkcguuenhxypmoyyg(
            var2x -> var2x.method_10263() < var1.method_10263()
               || var2x.method_10263() > var2.method_10263()
               || var2x.method_10260() < var1.method_10260()
               || var2x.method_10260() > var2.method_10260(),
            this.bbmvjnjjdwwofggbaoq
         );
         this.blsetidmhflqshbcpwa = true;
         this.bxlmatrogqhhngijwkl.method_1507(null);
      }
   }

   private void bndhrqvfmbbedtowrgh() {
      if (this.bobwogfqiewlqejqyzv != null) {
         this.bobwogfqiewlqejqyzv.bvndcteukjafoabmecx("Storage scan cancelled");
      }

      this.bobwogfqiewlqejqyzv = null;
      this.buygtoiumdbafqxvsey.bqkygwxqiuclgvfqitn();
      this.bsrgfqiyjbastriptxo = null;
      this.buywyixxnigzytwqtnp = null;
      this.bchmyzlxhchwiibzsds = List.of();
      this.blcjliuyyvrntrhbmln = 0L;
      this.boixpkcllzqbepjvwdv = null;
      this.brvczpysltasczkaroq = null;
      this.boceaofyuujllsvhzud = null;
      this.bhiahrlvtwgrsdaqyjc = this.blsetidmhflqshbcpwa = false;
   }

   private boolean bopsbluybfosrywxfqp() {
      if (this.buygtoiumdbafqxvsey.bvkxrucaxiusempgrwd() == buugagngkenshvqmngx.bkctflqpmnptkckehdv.IDLE) {
         return false;
      } else if (!this.bxfbzegbsucgsacjmbl()) {
         this.bndhrqvfmbbedtowrgh();
         return false;
      } else if (this.buygtoiumdbafqxvsey.bbfizldkxfrkllmtrpy()) {
         if (this.bxlmatrogqhhngijwkl.field_1755 == null && this.bxlmatrogqhhngijwkl.method_1569() && !this.bxlmatrogqhhngijwkl.method_1493()) {
            this.brpgbqkpkaszjubugkp();
            if (System.currentTimeMillis() >= this.bqccqliyaybkhxzszah) {
               this.bqccqliyaybkhxzszah = System.currentTimeMillis() + 900L;
               this.bxlmatrogqhhngijwkl
                  .field_1705
                  .method_1758(
                     class_2561.method_43470("R Rotate | RMB Confirm | V " + this.bcvkfvobuwlnumpoihk.bftnhtyrririhlmzfns() + " | Wheel Distance | Esc Cancel"),
                     false
                  );
            }
         }

         return true;
      } else if (this.bobwogfqiewlqejqyzv != null && this.bobwogfqiewlqejqyzv.active()) {
         this.bobwogfqiewlqejqyzv.tick();
         this.bnfiksxhvqhbkefhdec = this.bobwogfqiewlqejqyzv.status();
         return true;
      } else {
         if (this.blsetidmhflqshbcpwa
            && this.bxlmatrogqhhngijwkl.field_1755 == null
            && this.bxlmatrogqhhngijwkl.method_1569()
            && !this.bxlmatrogqhhngijwkl.method_1493()) {
            this.blsetidmhflqshbcpwa = false;
            this.bnfiksxhvqhbkefhdec = "Position confirmed. Press Start to build.";
            this.bxlmatrogqhhngijwkl.method_1507(new com.bulletclient.client.ui.bsxubcxqdnuuobulofm(this, null));
         }

         return false;
      }
   }

   public static boolean bzmjafghqhyoewxwcdt(int var0, int var1) {
      com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr var2 = bidrwbbixzbsevuitwn;
      if (var2 != null && var0 >= 0 && var0 <= 1) {
         int var3 = 1 << var0;
         if (var1 == 0 && (var2.brrrsedipuqfskpkeis & var3) != 0) {
            var2.brrrsedipuqfskpkeis &= ~var3;
            return true;
         } else if (var2.blnkycjhotsdbmeggss() && var2.bmdubaclbjetkynvpjw() && var2.bxlmatrogqhhngijwkl.field_1755 == null) {
            if (var1 == 1) {
               var2.brrrsedipuqfskpkeis |= var3;

               try {
                  if (var0 == 1) {
                     var2.brgrfvgbqkfskwwcxpi();
                  }
               } catch (RuntimeException var5) {
                  var2.bkctflqpmnptkckehdv(var5);
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean bszckwcugsbsuzhekpq(int var0, int var1) {
      com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr var2 = bidrwbbixzbsevuitwn;
      if (var2 == null || !var2.blnkycjhotsdbmeggss() || !var2.bmdubaclbjetkynvpjw() || var2.bxlmatrogqhhngijwkl.field_1755 != null) {
         return false;
      } else if (var0 != 82 && var0 != 86 && var0 != 257 && var0 != 256) {
         return false;
      } else {
         if (var1 == 1) {
            try {
               if (var0 == 82) {
                  var2.bzodrogkviwelnflhpo();
               } else if (var0 == 86) {
                  var2.bmthgmwfgwnulgfkqus(var2.bcvkfvobuwlnumpoihk.bzasaihdbjxonxhsoky("Outline") ? "Solid" : "Outline");
               } else if (var0 == 257) {
                  var2.brgrfvgbqkfskwwcxpi();
               } else {
                  var2.bndhrqvfmbbedtowrgh();
                  var2.bnfiksxhvqhbkefhdec = "Placement cancelled";
               }
            } catch (RuntimeException var4) {
               var2.bkctflqpmnptkckehdv(var4);
            }
         }

         return true;
      }
   }

   public static boolean bvgyrplesjrfikrnlan() {
      return bidrwbbixzbsevuitwn != null
         && bidrwbbixzbsevuitwn.blnkycjhotsdbmeggss()
         && bidrwbbixzbsevuitwn.bmdubaclbjetkynvpjw()
         && bidrwbbixzbsevuitwn.bxlmatrogqhhngijwkl.field_1755 == null;
   }

   public static boolean bedybgbnrhdugmwapha() {
      com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr var0 = bidrwbbixzbsevuitwn;
      return var0 != null
         && var0.blnkycjhotsdbmeggss()
         && var0.bxfbzegbsucgsacjmbl()
         && (var0.buygtoiumdbafqxvsey.bbfizldkxfrkllmtrpy() || var0.brpsijsrypgbhmxlzxa() || var0.blsetidmhflqshbcpwa);
   }

   public static boolean bxdqzobyltkxlokvcvp(double var0) {
      com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr var2 = bidrwbbixzbsevuitwn;
      if (var2 != null && var2.blnkycjhotsdbmeggss() && var2.bmdubaclbjetkynvpjw() && var2.bxlmatrogqhhngijwkl.field_1755 == null) {
         try {
            var2.buygtoiumdbafqxvsey.bcfpuxispeuznnnukaq(var0);
            var2.brpgbqkpkaszjubugkp();
         } catch (RuntimeException var4) {
            var2.bkctflqpmnptkckehdv(var4);
         }

         return true;
      } else {
         return false;
      }
   }

   private void bkctflqpmnptkckehdv(RuntimeException var1) {
      System.getLogger("BulletClient.AutoBuilder").log(Level.ERROR, "Placement setup stopped", var1);
      this.bndhrqvfmbbedtowrgh();
      this.bnfiksxhvqhbkefhdec = "Placement stopped: " + var1.getMessage();
      this.busbuyzahblgicbusjp(this.bnfiksxhvqhbkefhdec);
   }

   private void bijaoccqrjulvgqezyh() {
      if (this.bvmrpdymznfyuiijbjz.bkbppwnxumcqusamrqn().phase() == bfnovcydpakgdbvmmtz.bkctflqpmnptkckehdv.LOADING) {
         if (this.bdlebmwvzoqswtvlkvq != null) {
            this.bdlebmwvzoqswtvlkvq.cancel(true);
         }

         this.bvmrpdymznfyuiijbjz.bupjcdexpmkvgzzrtxp();
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      try {
         if (this.bopsbluybfosrywxfqp()) {
            return;
         }
      } catch (RuntimeException var9) {
         this.bkctflqpmnptkckehdv(var9);
         return;
      }

      this.batcwjigdnxpflpsoqp();
      if (this.bqfbslksbzveuclccta != null && !this.bqfbslksbzveuclccta.bnyczljgrgrtfjswnvo()) {
         this.bagrdiehfoleyifnkvk("World or connection changed; the survival job is retained without automatic actions");
      } else if (this.bzovqxpfdeampmnceco != null && !this.contextCurrent()) {
         this.bjsgadaoxdgypzjgjtj("Player, world or connection changed; Reset required");
      } else {
         this.bxwksxmldeehdeiuoec();
         if (this.bzyxxmdhdcaamzvolqn) {
            if (this.bxlmatrogqhhngijwkl.field_1724 == null
               || this.bxlmatrogqhhngijwkl.field_1687 == null
               || this.bxlmatrogqhhngijwkl.method_1562() == null
               || !this.bxlmatrogqhhngijwkl.field_1724.method_5805()) {
               this.bzyxxmdhdcaamzvolqn = false;
               this.bnfiksxhvqhbkefhdec = "A living player in a world is required";
               return;
            }

            if (this.bxlmatrogqhhngijwkl.field_1755 != null
               || !this.bxlmatrogqhhngijwkl.method_1569() && !bytiqqkkzskhbxwjkai()
               || this.bxlmatrogqhhngijwkl.method_1493()) {
               return;
            }

            if (!this.bkzktscbjeceothiigq()) {
               return;
            }
         }

         if (this.bqfbslksbzveuclccta != null) {
            this.bjjehyhptrloydscpmy();
         } else if (this.beloaqdwitadtrfxjvw) {
            if (!this.brhffxujankqyjlhaqn.equals(this.bgmphnnijbnuaeweaqk.bftnhtyrririhlmzfns())) {
               this.brmjteznrhfzzaxytfl.boyfoskzzdxiacfkxpt();
               this.bmvkahozlzizduvauze = null;
               this.bhddlcpudporsauzkam = null;
               this.bmsxppqrxfjnwzsoqva();
               this.brhffxujankqyjlhaqn = this.bgmphnnijbnuaeweaqk.bftnhtyrririhlmzfns();
            }

            if (!this.bkrzonaqwatumezrnxj.equals(this.bdnrfcwgtqrlwxamasr())) {
               this.bagrdiehfoleyifnkvk("Settings changed; Reset before using the new plan");
            } else if (this.bxlmatrogqhhngijwkl.field_1755 != null || !this.bxlmatrogqhhngijwkl.method_1569() || this.bxlmatrogqhhngijwkl.method_1493()) {
               this.bagrdiehfoleyifnkvk("Paused: screen opened or focus lost");
            } else if (this.bsnnduormvzdswzydlr() || this.bzovqxpfdeampmnceco.field_6235 > 0 || this.bweelrvybonrjjqqyod()) {
               this.bagrdiehfoleyifnkvk("Paused: manual input, damage or another interaction");
            } else if (this.bnmqydwtmahqjfzicva
                  && (
                     Math.abs(class_3532.method_15393(this.bzovqxpfdeampmnceco.method_36454() - this.babrycqdpczfdwfyifr)) > 0.5F
                        || Math.abs(this.bzovqxpfdeampmnceco.method_36455() - this.bfubihgrpqvdtdyfcge) > 0.5F
                  )
               || this.bhyjbvmdbusyktsroac >= 0 && this.bzovqxpfdeampmnceco.method_31548().method_67532() != this.bhyjbvmdbusyktsroac) {
               this.bagrdiehfoleyifnkvk("Paused: manual look or hotbar change");
            } else if (!bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(this)
               || bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() != null
               || bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() != null) {
               this.bagrdiehfoleyifnkvk("Paused: another module owns the action or rotation");
            } else if (this.bxnxqivqskqgedelhmo != null) {
               this.bhddlcpudporsauzkam = null;
            } else {
               if (this.bmvkahozlzizduvauze != null) {
                  if (this.brdmrfeixepxqautxdi(this.bmvkahozlzizduvauze.target())
                     && this.bhycbvmsjclzqlyrmmk.method_8320(this.bmvkahozlzizduvauze.target()).method_45474()) {
                     this.bupjcdexpmkvgzzrtxp(this.bmvkahozlzizduvauze.yaw(), this.bmvkahozlzizduvauze.pitch());
                     return;
                  }

                  this.bmvkahozlzizduvauze = null;
                  this.bmsxppqrxfjnwzsoqva();
               }

               if (this.bhddlcpudporsauzkam != null) {
                  if (!bmptaypabtwkqrzonfw.bkctflqpmnptkckehdv(this.bhddlcpudporsauzkam, this::bkctflqpmnptkckehdv)) {
                     this.bhddlcpudporsauzkam = null;
                     this.bagrdiehfoleyifnkvk("Paused: walking path changed");
                     return;
                  }

                  if (!(
                     this.bzovqxpfdeampmnceco
                           .method_73189()
                           .method_1025(new class_243(this.bhddlcpudporsauzkam.x() + 0.5, this.bhddlcpudporsauzkam.y(), this.bhddlcpudporsauzkam.z() + 0.5))
                        < 0.09
                  )) {
                     float var10 = this.bmxhdmsyyewusypwexs(
                        new class_243(this.bhddlcpudporsauzkam.x() + 0.5, this.bzovqxpfdeampmnceco.method_23320(), this.bhddlcpudporsauzkam.z() + 0.5)
                     )[0];
                     this.bupjcdexpmkvgzzrtxp(var10, this.bzovqxpfdeampmnceco.method_36455());
                     return;
                  }

                  this.bhddlcpudporsauzkam = null;
                  this.bmsxppqrxfjnwzsoqva();
               }

               int var1 = Math.min(64, this.baxhfarslcjkmllqtja);

               for (int var2 = 0; var2 < var1; var2++) {
                  int var3 = this.bdkcyvtfndylczspiqg++ % this.bliignruazkpbwcqhlw.cells().size();
                  this.baxhfarslcjkmllqtja--;
                  bngkmnybykltjerwmep.bkctflqpmnptkckehdv var4 = (bngkmnybykltjerwmep.bkctflqpmnptkckehdv)this.bliignruazkpbwcqhlw.cells().get(var3);
                  class_2338 var5 = this.bfxqezogxjgsojjjzvw(var4);
                  if (!this.brdmrfeixepxqautxdi(var5)) {
                     if (this.bxxsaqyziyxndklgcel == null) {
                        this.bxxsaqyziyxndklgcel = var4;
                     }
                  } else {
                     class_2680 var6 = (class_2680)this.bmgncnvypmphlhvgzdz.get(var4.state());
                     class_2680 var7 = this.bhycbvmsjclzqlyrmmk.method_8320(var5);
                     this.brmjteznrhfzzaxytfl.benumylyzzmtucdkghr(var3, var7.equals(var6), true);
                     if (!var7.equals(var6)) {
                        if (var7.method_45474() && var7.method_26227().method_15769()) {
                           if (this.bxdqzobyltkxlokvcvp(var6) < 0) {
                              if (this.bpxsjgxmqpduyxdguuf == null) {
                                 this.bpxsjgxmqpduyxdguuf = var4;
                              }
                           } else {
                              if (this.bzehtnrefydxfhxivkv == null
                                 || this.bzovqxpfdeampmnceco.method_5707(class_243.method_24953(var5))
                                    < this.bzovqxpfdeampmnceco.method_5707(class_243.method_24953(this.bfxqezogxjgsojjjzvw(this.bzehtnrefydxfhxivkv)))) {
                                 this.bzehtnrefydxfhxivkv = var4;
                              }

                              if (!(this.bzovqxpfdeampmnceco.method_5707(class_243.method_24953(var5)) > 36.0)) {
                                 com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var8 = this.bkctflqpmnptkckehdv(
                                    var3, var5, var6
                                 );
                                 if (var8 != null) {
                                    this.bmvkahozlzizduvauze = var8;
                                    this.bupjcdexpmkvgzzrtxp(var8.yaw(), var8.pitch());
                                    return;
                                 }
                              }
                           }
                        } else if (!this.bgmphnnijbnuaeweaqk.bzasaihdbjxonxhsoky("Skip")
                           || !this.brmjteznrhfzzaxytfl.bfxqezogxjgsojjjzvw(var3, !var7.method_45474(), !var7.method_26227().method_15769())) {
                           this.bagrdiehfoleyifnkvk(
                              "Conflict at "
                                 + var5.method_10263()
                                 + " "
                                 + var5.method_10264()
                                 + " "
                                 + var5.method_10260()
                                 + "; need "
                                 + var6
                                 + ", found "
                                 + var7
                                 + ". Existing blocks are never removed."
                           );
                           return;
                        }
                     }
                  }
               }

               if (this.baxhfarslcjkmllqtja > 0) {
                  this.bnfiksxhvqhbkefhdec = "Checking loaded plan: " + this.byuhitpslpervsdbyyv();
               } else if (this.brmjteznrhfzzaxytfl.bshxncvklhptpygrtvb() && this.bxxsaqyziyxndklgcel == null) {
                  this.byxazfvcgwkhlzababt = true;
                  this.bagrdiehfoleyifnkvk("Finished: " + this.byuhitpslpervsdbyyv());
               } else if (this.bulkemrrldtjptecrqx.bmwcsftxhkayxvxszyk()
                  && this.bzehtnrefydxfhxivkv != null
                  && this.bzujzkwqutjsgvveokp(this.bfxqezogxjgsojjjzvw(this.bzehtnrefydxfhxivkv))) {
                  this.bmsxppqrxfjnwzsoqva();
               } else if (this.bpxsjgxmqpduyxdguuf != null) {
                  String var11 = this.bpxsjgxmqpduyxdguuf.state().split("\\[", 2)[0];
                  boolean var12 = var11.equals("minecraft:water") || var11.equals("minecraft:lava") || var11.equals("minecraft:bubble_column");
                  this.bagrdiehfoleyifnkvk(
                     var12
                        ? "Manual step at "
                           + benumylyzzmtucdkghr(this.bfxqezogxjgsojjjzvw(this.bpxsjgxmqpduyxdguuf))
                           + ": place "
                           + var11.replace("minecraft:", "")
                           + " by hand, then Resume."
                        : "Missing material at "
                           + benumylyzzmtucdkghr(this.bfxqezogxjgsojjjzvw(this.bpxsjgxmqpduyxdguuf))
                           + "; need "
                           + this.bpxsjgxmqpduyxdguuf.state()
                           + ". Put the block in your hotbar, then Resume."
                  );
               } else if (this.bxxsaqyziyxndklgcel != null) {
                  this.bagrdiehfoleyifnkvk(
                     "Unloaded or out-of-bounds target at "
                        + benumylyzzmtucdkghr(this.bfxqezogxjgsojjjzvw(this.bxxsaqyziyxndklgcel))
                        + "; need "
                        + this.bxxsaqyziyxndklgcel.state()
                        + ". Load or access it normally, then Start."
                  );
               } else if (this.bzehtnrefydxfhxivkv != null) {
                  this.bagrdiehfoleyifnkvk(
                     "No reachable reproducible placement at "
                        + benumylyzzmtucdkghr(this.bfxqezogxjgsojjjzvw(this.bzehtnrefydxfhxivkv))
                        + "; need "
                        + this.bzehtnrefydxfhxivkv.state()
                        + ". Check normal reach, support and orientation, then Start."
                  );
               } else {
                  this.bagrdiehfoleyifnkvk(
                     "Paused: no reachable reproducible placement/material. Move or supply blocks, then Start; existing blocks are never removed."
                  );
               }
            }
         }
      }
   }

   private boolean bkzktscbjeceothiigq() {
      if (this.bdtldvbxpuqqjoufuuy()) {
         return false;
      } else if (!bmqmfqogakvudmvtccj.bqyxddazzmwxujpdztu(this)) {
         this.bagrdiehfoleyifnkvk("Another DonutSMP job is active");
         return false;
      } else if (this.bqfbslksbzveuclccta != null) {
         if (!this.bqfbslksbzveuclccta.bcrlepqvcpachrrnstx()) {
            this.bnfiksxhvqhbkefhdec = this.bqfbslksbzveuclccta.status();
            this.bzyxxmdhdcaamzvolqn = this.beloaqdwitadtrfxjvw = false;
            bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this);
            return false;
         } else {
            this.bzyxxmdhdcaamzvolqn = false;
            this.beloaqdwitadtrfxjvw = true;
            return true;
         }
      } else {
         this.bzovqxpfdeampmnceco = this.bxlmatrogqhhngijwkl.field_1724;
         this.bhycbvmsjclzqlyrmmk = this.bxlmatrogqhhngijwkl.field_1687;
         this.bssjifcbliuubueddkh = this.bxlmatrogqhhngijwkl.method_1562().method_48296();

         try {
            if (this.bliignruazkpbwcqhlw == null) {
               if (this.bdkmkxrhthbvkxkvmoa.bzasaihdbjxonxhsoky("Schematic")) {
                  if (this.bjahqemtebphpycgndu == null) {
                     throw new IllegalArgumentException("Choose a .schem or .litematic file first");
                  }

                  this.bliignruazkpbwcqhlw = this.bjahqemtebphpycgndu;
               } else {
                  class_2680 var1 = this.bzoxvxojdrvzztgdfho();
                  String var2 = class_7923.field_41175.method_10221(var1.method_26204()).toString();
                  this.bmgncnvypmphlhvgzdz.put(var2, var1);
                  bngkmnybykltjerwmep.bfxqezogxjgsojjjzvw var3 = this.bdkmkxrhthbvkxkvmoa.bzasaihdbjxonxhsoky("Walls")
                     ? bngkmnybykltjerwmep.bfxqezogxjgsojjjzvw.WALLS
                     : (
                        this.bdkmkxrhthbvkxkvmoa.bzasaihdbjxonxhsoky("Hollow Room")
                           ? bngkmnybykltjerwmep.bfxqezogxjgsojjjzvw.HOLLOW_ROOM
                           : bngkmnybykltjerwmep.bfxqezogxjgsojjjzvw.PLATFORM
                     );
                  this.bliignruazkpbwcqhlw = bngkmnybykltjerwmep.shape(
                     var3,
                     this.bzjflfqyntvfhhjkzuh.bgchnprwtirmjdwzuhn(),
                     this.bofbdhefeylwvocwkxb.bgchnprwtirmjdwzuhn(),
                     this.baxlgvyoqygoyvjutkz.bgchnprwtirmjdwzuhn(),
                     var2
                  );
               }

               this.brmjteznrhfzzaxytfl = new bidiszzbbfpxgtknvea(this.bliignruazkpbwcqhlw.cells().size());
               this.bkrzonaqwatumezrnxj = this.bdnrfcwgtqrlwxamasr();
            }

            if (this.bqjzngwbwjgglucrnig == null) {
               class_243 var6 = this.bzovqxpfdeampmnceco.method_33571();
               class_3965 var7 = this.bhycbvmsjclzqlyrmmk
                  .method_17742(
                     new class_3959(
                        var6,
                        var6.method_1019(this.bzovqxpfdeampmnceco.method_5720().method_1021(this.bkligjpjfgtkmmgqslp())),
                        class_3960.field_17558,
                        class_242.field_1348,
                        this.bzovqxpfdeampmnceco
                     )
                  );
               if (var7.method_17783() != class_240.field_1332 || var7.method_17781()) {
                  throw new IllegalArgumentException("Aim at a loaded support block face to set the origin");
               }

               this.bqjzngwbwjgglucrnig = (this.bfhbpayjuvmgkzleydy
                     ? var7.method_17777().method_10084()
                     : var7.method_17777().method_10093(var7.method_17780()))
                  .method_10062();
            }

            this.bfhbpayjuvmgkzleydy = false;
            if (!this.bdkmkxrhthbvkxkvmoa.bzasaihdbjxonxhsoky("Schematic") || this.bvwgapraueprrqbgzsj == null) {
               this.bkrzonaqwatumezrnxj = this.bdnrfcwgtqrlwxamasr();
               this.beloaqdwitadtrfxjvw = true;
               this.bzyxxmdhdcaamzvolqn = false;
               this.bnmqydwtmahqjfzicva = false;
               this.bhyjbvmdbusyktsroac = this.bzovqxpfdeampmnceco.method_31548().method_67532();
               this.bmsxppqrxfjnwzsoqva();
               this.bnfiksxhvqhbkefhdec = this.bliignruazkpbwcqhlw.description()
                  + "; origin "
                  + this.bqjzngwbwjgglucrnig.method_10263()
                  + " "
                  + this.bqjzngwbwjgglucrnig.method_10264()
                  + " "
                  + this.bqjzngwbwjgglucrnig.method_10260();
               return true;
            } else if (!this.bvwgapraueprrqbgzsj.supported()) {
               throw new IllegalArgumentException("Full survival build is unavailable: " + String.join("; ", this.bvwgapraueprrqbgzsj.unsupported()));
            } else {
               try {
                  this.bqfbslksbzveuclccta = new bpvipqeywyzezvkpfch(
                     this,
                     this.bvwgapraueprrqbgzsj,
                     this.bqjzngwbwjgglucrnig,
                     var1x -> this.bgmopctplylhdvcjhdo.brvjtilqtjxmybizngz() != null && this.bgmopctplylhdvcjhdo.brvjtilqtjxmybizngz().key().equals(var1x)
                  );
               } catch (IOException var4) {
                  throw new IllegalArgumentException(var4.getMessage(), var4);
               }

               this.bkrzonaqwatumezrnxj = this.bdnrfcwgtqrlwxamasr();
               this.bzyxxmdhdcaamzvolqn = false;
               this.beloaqdwitadtrfxjvw = true;
               this.bnmqydwtmahqjfzicva = false;
               return true;
            }
         } catch (IllegalArgumentException var5) {
            this.bagrdiehfoleyifnkvk(var5.getMessage());
            return false;
         }
      }
   }

   public boolean bzszyxyyfxuuqsfgisx() {
      if (this.bqfbslksbzveuclccta == null) {
         if (!this.blnkycjhotsdbmeggss()
            || !this.beloaqdwitadtrfxjvw
            || !this.contextCurrent()
            || this.bmvkahozlzizduvauze == null
            || this.bxnxqivqskqgedelhmo != null
            || !bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(this)) {
            return false;
         } else if (this.bxlmatrogqhhngijwkl.field_1755 != null
            || !this.bxlmatrogqhhngijwkl.method_1569()
            || this.bsnnduormvzdswzydlr()
            || this.bzovqxpfdeampmnceco.field_6235 > 0
            || this.bweelrvybonrjjqqyod()) {
            this.bagrdiehfoleyifnkvk("Paused: manual input or combat");
            return false;
         } else if (bbcajhubpjjjivgrnqs.bgrghgjujnnndswdext()
            && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null
            && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null
            && !bobwzwehhhdsnmvhjhg.benumylyzzmtucdkghr(this.bzovqxpfdeampmnceco, this.bhycbvmsjclzqlyrmmk)) {
            if (this.bzovqxpfdeampmnceco.method_31548().method_67532() != this.bhyjbvmdbusyktsroac) {
               this.bagrdiehfoleyifnkvk("Paused: hotbar changed");
               return false;
            } else if (this.bmvkahozlzizduvauze.slot() == this.bhyjbvmdbusyktsroac) {
               if (System.nanoTime() - this.beyikgbjezinfruipgi < (long)this.bzmyvnyzzedkjgliqmq.bhjfvyxsgudcgswdbor() * 1000000L) {
                  return false;
               } else {
                  bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var1 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
                  if (bqdnwialmgazjchfykn.benumylyzzmtucdkghr(
                        var1,
                        this.bssjifcbliuubueddkh,
                        this.bzovqxpfdeampmnceco,
                        this.bhycbvmsjclzqlyrmmk,
                        this.bzovqxpfdeampmnceco.method_23317(),
                        this.bzovqxpfdeampmnceco.method_23318(),
                        this.bzovqxpfdeampmnceco.method_23321(),
                        this.bzovqxpfdeampmnceco.method_5751()
                     )
                     && !(Math.abs(class_3532.method_15393(this.bzovqxpfdeampmnceco.method_36454() - var1.yaw())) > 0.01)
                     && !(Math.abs(this.bzovqxpfdeampmnceco.method_36455() - var1.pitch()) > 0.01)) {
                     class_243 var2 = new class_243(var1.x(), var1.y() + var1.eyeHeight(), var1.z());
                     class_3965 var3 = this.bhycbvmsjclzqlyrmmk
                        .method_17742(
                           new class_3959(
                              var2,
                              var2.method_1019(class_243.method_1030(var1.pitch(), var1.yaw()).method_1021(this.bkligjpjfgtkmmgqslp())),
                              class_3960.field_17558,
                              class_242.field_1348,
                              this.bzovqxpfdeampmnceco
                           )
                        );
                     if (var3.method_17783() == class_240.field_1332
                        && !var3.method_17781()
                        && var3.method_17777().equals(this.bmvkahozlzizduvauze.hit().method_17777())
                        && var3.method_17780() == this.bmvkahozlzizduvauze.hit().method_17780()
                        && this.bkctflqpmnptkckehdv(this.bmvkahozlzizduvauze, var3, false)) {
                        long var4 = System.nanoTime();
                        long var6 = bceidagvmxdbokscogo.bsxubcxqdnuuobulofm(this.bhycbvmsjclzqlyrmmk, this.bmvkahozlzizduvauze.target());
                        if (var6 < 0L) {
                           this.bagrdiehfoleyifnkvk("Unable to watch a placement receipt in the current world");
                           return false;
                        } else if (!this.brmjteznrhfzzaxytfl.bgwhwihbukxgcmfkmlw(this.bmvkahozlzizduvauze.index(), var4)) {
                           bceidagvmxdbokscogo.benumylyzzmtucdkghr(this.bhycbvmsjclzqlyrmmk, this.bmvkahozlzizduvauze.target(), var6);
                           return false;
                        } else {
                           this.bxnxqivqskqgedelhmo = new com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr.benumylyzzmtucdkghr(
                              this.bmvkahozlzizduvauze.target(), this.bmvkahozlzizduvauze.state(), var6
                           );
                           this.beyikgbjezinfruipgi = var4;
                           bobwzwehhhdsnmvhjhg.bxncoqjatpdqxpxgouc(this.bzovqxpfdeampmnceco);
                           if (this.bxlmatrogqhhngijwkl.field_1761.method_2896(this.bzovqxpfdeampmnceco, class_1268.field_5808, var3) instanceof class_9860 var9
                              && var9.comp_2909() == class_9861.field_52427) {
                              this.bzovqxpfdeampmnceco.method_6104(class_1268.field_5808);
                           }

                           this.bmvkahozlzizduvauze = null;
                           this.bhddlcpudporsauzkam = null;
                           this.bnfiksxhvqhbkefhdec = "Waiting for received block state (" + this.byuhitpslpervsdbyyv() + ")";
                           return true;
                        }
                     } else {
                        return false;
                     }
                  } else {
                     return false;
                  }
               }
            } else if (!bbcajhubpjjjivgrnqs.bvfoznfswbaccclwzyt()) {
               return false;
            } else {
               this.bzovqxpfdeampmnceco.method_31548().method_61496(this.bmvkahozlzizduvauze.slot());
               this.bhyjbvmdbusyktsroac = this.bmvkahozlzizduvauze.slot();
               return true;
            }
         } else {
            return false;
         }
      } else {
         return this.blnkycjhotsdbmeggss()
            && this.beloaqdwitadtrfxjvw
            && this.bqfbslksbzveuclccta.bjqlglmjxmipccyptea()
            && bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(this);
      }
   }

   private com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(
      int var1, class_2338 var2, class_2680 var3
   ) {
      int var4 = this.bxdqzobyltkxlokvcvp(var3);
      if (var4 < 0) {
         return null;
      } else {
         for (class_2350 var8 : class_2350.values()) {
            class_2338 var9 = var2.method_10093(var8);
            if (this.bqvdvpmbaqjnapcphxm(var9)) {
               class_2350 var10 = var8.method_10153();

               for (double var14 : new double[]{0.5, 0.25, 0.75}) {
                  class_243 var16 = new class_243(
                     var9.method_10263() + 0.5 + var10.method_10148() * 0.5,
                     var9.method_10264() + (var10.method_10166() == class_2351.field_11052 ? 0.5 + var10.method_10164() * 0.5 : var14),
                     var9.method_10260() + 0.5 + var10.method_10165() * 0.5
                  );
                  class_243 var17 = this.bzovqxpfdeampmnceco.method_33571();
                  if (!(var17.method_1025(var16) > this.bkligjpjfgtkmmgqslp() * this.bkligjpjfgtkmmgqslp())) {
                     class_3965 var18 = this.bhycbvmsjclzqlyrmmk
                        .method_17742(
                           new class_3959(
                              var17,
                              var16.method_1031(-var10.method_10148() * 0.001, -var10.method_10164() * 0.001, -var10.method_10165() * 0.001),
                              class_3960.field_17558,
                              class_242.field_1348,
                              this.bzovqxpfdeampmnceco
                           )
                        );
                     if (var18.method_17783() == class_240.field_1332
                        && !var18.method_17781()
                        && var18.method_17777().equals(var9)
                        && var18.method_17780() == var10) {
                        float[] var19 = this.bmxhdmsyyewusypwexs(var16);
                        com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var20 = new com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(
                           var1, var2, var3, var18, var4, var19[0], var19[1]
                        );
                        if (this.bkctflqpmnptkckehdv(var20, var18, true)) {
                           return var20;
                        }
                     }
                  }
               }
            }
         }

         return null;
      }
   }

   private boolean bkctflqpmnptkckehdv(
      com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv var1, class_3965 var2, boolean var3
   ) {
      if (this.brdmrfeixepxqautxdi(var1.target())
         && this.bhycbvmsjclzqlyrmmk.method_8320(var1.target()).method_45474()
         && this.bhycbvmsjclzqlyrmmk.method_8316(var1.target()).method_15769()
         && this.bqvdvpmbaqjnapcphxm(var2.method_17777())
         && var2.method_17777().method_10093(var2.method_17780()).equals(var1.target())
         && this.bzovqxpfdeampmnceco.method_56093(var2.method_17777(), -0.5)) {
         class_1799 var4 = this.bzovqxpfdeampmnceco.method_31548().method_5438(var1.slot());
         if (var4.method_7909() instanceof class_1747 var5
            && var5.getClass() == class_1747.class
            && var5.method_7711() == var1.state().method_26204()
            && !var4.method_7960()
            && var4.method_45435(this.bhycbvmsjclzqlyrmmk.method_45162())) {
            class_1750 var8 = var3
               ? this.bkctflqpmnptkckehdv(var4, var2, var1.yaw(), var1.pitch())
               : new class_1750(this.bzovqxpfdeampmnceco, class_1268.field_5808, var4, var2);
            var8 = var5.method_16356(var8);
            if (var8 != null && var8.method_7716() && var8.method_8037().equals(var1.target())) {
               class_2680 var7 = var5.method_7711().method_9605(var8);
               return var7 != null
                  && var7.equals(var1.state())
                  && var7.method_26227().method_15769()
                  && var7.method_26184(this.bhycbvmsjclzqlyrmmk, var1.target())
                  && this.bhycbvmsjclzqlyrmmk.method_8628(var7, var1.target(), class_3726.method_16194());
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private class_1750 bkctflqpmnptkckehdv(class_1799 var1, class_3965 var2, final float var3, final float var4) {
      class_243 var5 = class_243.method_1030(var4, var3);
      final class_2350[] var6 = (class_2350[])class_2350.values().clone();
      Arrays.sort(
         var6,
         Comparator.comparingDouble(
            var1x -> -(var1x.method_10148() * var5.field_1352 + var1x.method_10164() * var5.field_1351 + var1x.method_10165() * var5.field_1350)
         )
      );

      final class_2350 var7 = switch (class_3532.method_15357(var3 / 90.0F + 0.5) & 3) {
         case 0 -> class_2350.field_11035;
         case 1 -> class_2350.field_11039;
         case 2 -> class_2350.field_11043;
         default -> class_2350.field_11034;
      };
      return new class_1750(this.bzovqxpfdeampmnceco, class_1268.field_5808, var1, var2) {
         public class_2350 method_8042() {
            return var7;
         }

         public float method_8044() {
            return var3;
         }

         public class_2350 method_7715() {
            return var6[0];
         }

         public class_2350 method_32760() {
            return var4 >= 0.0F ? class_2350.field_11033 : class_2350.field_11036;
         }

         public class_2350[] method_7718() {
            return (class_2350[])var6.clone();
         }
      };
   }

   private void bxwksxmldeehdeiuoec() {
      if (this.bxnxqivqskqgedelhmo != null && this.brmjteznrhfzzaxytfl != null && this.contextCurrent()) {
         class_2680 var1 = bceidagvmxdbokscogo.bkctflqpmnptkckehdv(
            this.bhycbvmsjclzqlyrmmk, this.bxnxqivqskqgedelhmo.position(), this.bxnxqivqskqgedelhmo.token()
         );
         boolean var2 = var1 != null
            && var1.equals(this.bxnxqivqskqgedelhmo.expected())
            && this.brdmrfeixepxqautxdi(this.bxnxqivqskqgedelhmo.position())
            && this.bhycbvmsjclzqlyrmmk.method_8320(this.bxnxqivqskqgedelhmo.position()).equals(this.bxnxqivqskqgedelhmo.expected());
         bidiszzbbfpxgtknvea.benumylyzzmtucdkghr var3 = this.brmjteznrhfzzaxytfl
            .benumylyzzmtucdkghr(var1 != null, var2, System.nanoTime(), (long)this.bwbchjakuiyzbatwnnm.bhjfvyxsgudcgswdbor() * 1000000L);
         if (var3 != bidiszzbbfpxgtknvea.benumylyzzmtucdkghr.NONE) {
            if (var3 == bidiszzbbfpxgtknvea.benumylyzzmtucdkghr.CONFIRMED) {
               bceidagvmxdbokscogo.benumylyzzmtucdkghr(this.bhycbvmsjclzqlyrmmk, this.bxnxqivqskqgedelhmo.position(), this.bxnxqivqskqgedelhmo.token());
            } else {
               this.bgmopctplylhdvcjhdo
                  .bkctflqpmnptkckehdv(
                     this.bhycbvmsjclzqlyrmmk,
                     this.bzovqxpfdeampmnceco,
                     this.bssjifcbliuubueddkh,
                     this.bxnxqivqskqgedelhmo.position(),
                     this.bxnxqivqskqgedelhmo.expected(),
                     this.bxnxqivqskqgedelhmo.token()
                  );
            }

            this.bxnxqivqskqgedelhmo = null;
            this.bmsxppqrxfjnwzsoqva();
            this.batcwjigdnxpflpsoqp();
            if (var3 == bidiszzbbfpxgtknvea.benumylyzzmtucdkghr.CONFIRMED) {
               this.bnfiksxhvqhbkefhdec = "Received placement confirmation; " + this.byuhitpslpervsdbyyv();
            } else {
               this.bagrdiehfoleyifnkvk(
                  "Paused: "
                     + (var3 == bidiszzbbfpxgtknvea.benumylyzzmtucdkghr.REJECTED ? "server state differs" : "confirmation timed out")
                     + "; inspect and Reset"
               );
            }
         }
      }
   }

   private boolean bzujzkwqutjsgvveokp(class_2338 var1) {
      if (this.bzovqxpfdeampmnceco.method_24828()
         && !this.bzovqxpfdeampmnceco.method_5799()
         && !this.bzovqxpfdeampmnceco.method_6128()
         && !this.bzovqxpfdeampmnceco.method_5765()) {
         bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw var2 = bimobfjadcpavqmkrgb(this.bzovqxpfdeampmnceco.method_24515());
         bmptaypabtwkqrzonfw.bkctflqpmnptkckehdv var3 = new bmptaypabtwkqrzonfw.bkctflqpmnptkckehdv(
            var2.x() - 12, var2.y(), var2.z() - 12, var2.x() + 12, var2.y(), var2.z() + 12
         );
         bmptaypabtwkqrzonfw.bvvjsfohvxmiundfxqx var4 = bmptaypabtwkqrzonfw.bkctflqpmnptkckehdv(
            var2,
            var3,
            var2x -> {
               class_243 var3x = new class_243(var2x.x() + 0.5, var2x.y() + this.bzovqxpfdeampmnceco.method_5751(), var2x.z() + 0.5);
               return var3x.method_1025(class_243.method_24953(var1)) < 12.25
                  && (var2x.x() != var1.method_10263() || var2x.z() != var1.method_10260())
                  && this.bfxqezogxjgsojjjzvw(var3x, var1);
            },
            this::bkctflqpmnptkckehdv,
            1024,
            0
         );
         List var5 = var4.nodes();
         if (var4.reached() && var5.size() >= 2) {
            double var6 = Math.hypot(this.bzovqxpfdeampmnceco.method_23317() - var2.x() - 0.5, this.bzovqxpfdeampmnceco.method_23321() - var2.z() - 0.5);
            this.bhddlcpudporsauzkam = var6 > 0.15 ? var2 : (bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw)var5.get(1);
            this.bnfiksxhvqhbkefhdec = "Walking on loaded ground toward the next placement";
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static class_10185 bkctflqpmnptkckehdv(class_10185 var0) {
      com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr var1 = bidrwbbixzbsevuitwn;
      if (var1 != null && var1.blnkycjhotsdbmeggss() && var1.bqfbslksbzveuclccta != null) {
         var1.bqfbslksbzveuclccta.bgkkoujnzonbdqegmov();
         if (var1.bayqxhefwgronweqpto()) {
            return new class_10185(false, false, false, false, false, false, false);
         } else if (var1.bxlmatrogqhhngijwkl.field_1755 != null && var1.bqfbslksbzveuclccta.bjqlglmjxmipccyptea()) {
            var1.bnnlsesjyibrosxjvnj();
            var1.bqfbslksbzveuclccta.bnwovjmmxxavpslffpt();
            var1.beloaqdwitadtrfxjvw = var1.bqfbslksbzveuclccta.bjqlglmjxmipccyptea();
            var1.bnfiksxhvqhbkefhdec = var1.bqfbslksbzveuclccta.status();
            return new class_10185(false, false, false, false, false, false, false);
         } else {
            String var3 = var1.biwzzcptwarlwsbpttu(false);
            if (var3 != null) {
               if (var1.bqfbslksbzveuclccta.bjqlglmjxmipccyptea()) {
                  var1.bagrdiehfoleyifnkvk(var3);
               }

               return var0;
            } else {
               return var1.bqfbslksbzveuclccta.bfxqezogxjgsojjjzvw(var0);
            }
         }
      } else if (var1 == null
         || !var1.blnkycjhotsdbmeggss()
         || !var1.beloaqdwitadtrfxjvw
         || var1.bhddlcpudporsauzkam == null
         || !var1.contextCurrent()
         || !bmqmfqogakvudmvtccj.borvalxlozrjhuuxjgq(var1)) {
         return var0;
      } else if (!var1.bsnnduormvzdswzydlr() && var1.bzovqxpfdeampmnceco.field_6235 <= 0 && !var1.bweelrvybonrjjqqyod()) {
         if (var1.bxlmatrogqhhngijwkl.field_1755 == null
            && var1.bxlmatrogqhhngijwkl.method_1569()
            && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null
            && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null
            && var1.bzovqxpfdeampmnceco.method_24828()
            && bmptaypabtwkqrzonfw.bkctflqpmnptkckehdv(var1.bhddlcpudporsauzkam, var1::bkctflqpmnptkckehdv)) {
            float var2 = var1.bmxhdmsyyewusypwexs(
               new class_243(var1.bhddlcpudporsauzkam.x() + 0.5, var1.bzovqxpfdeampmnceco.method_23320(), var1.bhddlcpudporsauzkam.z() + 0.5)
            )[0];
            return Math.abs(class_3532.method_15393(var1.bzovqxpfdeampmnceco.method_36454() - var2)) > 8.0F
               ? var0
               : new class_10185(true, false, false, false, false, false, false);
         } else {
            return var0;
         }
      } else {
         var1.bagrdiehfoleyifnkvk("Paused: manual movement or combat");
         return var0;
      }
   }

   private boolean bfxqezogxjgsojjjzvw(class_243 var1, class_2338 var2) {
      for (class_2350 var6 : class_2350.values()) {
         class_2338 var7 = var2.method_10093(var6);
         if (this.bqvdvpmbaqjnapcphxm(var7)) {
            class_2350 var8 = var6.method_10153();
            class_243 var9 = class_243.method_24953(var7).method_1031(var8.method_10148() * 0.5, var8.method_10164() * 0.5, var8.method_10165() * 0.5);
            if (!(var1.method_1025(var9) > this.bkligjpjfgtkmmgqslp() * this.bkligjpjfgtkmmgqslp())) {
               class_3965 var10 = this.bhycbvmsjclzqlyrmmk
                  .method_17742(
                     new class_3959(
                        var1,
                        var9.method_1031(-var8.method_10148() * 0.001, -var8.method_10164() * 0.001, -var8.method_10165() * 0.001),
                        class_3960.field_17558,
                        class_242.field_1348,
                        this.bzovqxpfdeampmnceco
                     )
                  );
               if (var10.method_17783() == class_240.field_1332 && !var10.method_17781() && var10.method_17777().equals(var7) && var10.method_17780() == var8) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private bmptaypabtwkqrzonfw.benumylyzzmtucdkghr bkctflqpmnptkckehdv(bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw var1) {
      class_2338 var2 = new class_2338(var1.x(), var1.y(), var1.z());
      if (bgzuybapmtnvyoriaaq.bvvjsfohvxmiundfxqx(this.bhycbvmsjclzqlyrmmk, var2)
         && !this.bhycbvmsjclzqlyrmmk.method_31606(var2)
         && this.bhycbvmsjclzqlyrmmk.method_8621().method_11952(var2)) {
         class_2680 var3 = this.bhycbvmsjclzqlyrmmk.method_8320(var2);
         if (!var3.method_26227().method_15769()
            || var3.method_27852(class_2246.field_10036)
            || var3.method_27852(class_2246.field_22089)
            || var3.method_27852(class_2246.field_10029)
            || var3.method_27852(class_2246.field_10092)
            || var3.method_27852(class_2246.field_27879)
            || var3.method_27852(class_2246.field_16999)
            || var3.method_27852(class_2246.field_17350)
            || var3.method_27852(class_2246.field_23860)) {
            return bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.HAZARD;
         } else if (var3.method_26220(this.bhycbvmsjclzqlyrmmk, var2).method_1110()) {
            return bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.CLEAR;
         } else {
            return var3.method_26234(this.bhycbvmsjclzqlyrmmk, var2)
               ? bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.SUPPORT
               : bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.UNKNOWN;
         }
      } else {
         return bmptaypabtwkqrzonfw.benumylyzzmtucdkghr.UNKNOWN;
      }
   }

   private static bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw bimobfjadcpavqmkrgb(class_2338 var0) {
      return new bmptaypabtwkqrzonfw.bfxqezogxjgsojjjzvw(var0.method_10263(), var0.method_10264(), var0.method_10260());
   }

   private class_2338 bfxqezogxjgsojjjzvw(bngkmnybykltjerwmep.bkctflqpmnptkckehdv var1) {
      return this.bqjzngwbwjgglucrnig.method_10069(var1.x(), var1.y(), var1.z());
   }

   private boolean brdmrfeixepxqautxdi(class_2338 var1) {
      return bgzuybapmtnvyoriaaq.bvvjsfohvxmiundfxqx(this.bhycbvmsjclzqlyrmmk, var1)
         && !this.bhycbvmsjclzqlyrmmk.method_31606(var1)
         && this.bhycbvmsjclzqlyrmmk.method_8621().method_11952(var1);
   }

   private boolean bqvdvpmbaqjnapcphxm(class_2338 var1) {
      if (!this.brdmrfeixepxqautxdi(var1)) {
         return false;
      } else {
         class_2680 var2 = this.bhycbvmsjclzqlyrmmk.method_8320(var1);
         return var2.method_26216()
            && var2.method_26234(this.bhycbvmsjclzqlyrmmk, var1)
            && !var2.method_31709()
            && bngkmnybykltjerwmep.inertSupport(class_7923.field_41175.method_10221(var2.method_26204()).toString())
            && var2.method_26196(this.bhycbvmsjclzqlyrmmk, var1) == null;
      }
   }

   private class_2680 bzoxvxojdrvzztgdfho() {
      int var1 = this.bzovqxpfdeampmnceco.method_31548().method_67532();

      for (int var2 = 0; var2 < (this.bzsqfshyizlaakqvawt.bmwcsftxhkayxvxszyk() ? 9 : 1); var2++) {
         int var3 = var2 == 0 ? var1 : (var1 + var2) % 9;
         class_1799 var4 = this.bzovqxpfdeampmnceco.method_31548().method_5438(var3);
         if (!var4.method_7960()
            && var4.method_7909() instanceof class_1747 var5
            && var5.getClass() == class_1747.class
            && !(var5.method_7711() instanceof class_2346)) {
            class_2680 var7 = var5.method_7711().method_9564();
            if (var7.method_26227().method_15769() && var7.method_26234(this.bhycbvmsjclzqlyrmmk, this.bzovqxpfdeampmnceco.method_24515())) {
               return var7;
            }
         }
      }

      throw new IllegalArgumentException("A normal full block in the selected slot or allowed hotbar is required");
   }

   private int bxdqzobyltkxlokvcvp(class_2680 var1) {
      int var2 = this.bzovqxpfdeampmnceco.method_31548().method_67532();

      for (int var3 = 0; var3 < (this.bzsqfshyizlaakqvawt.bmwcsftxhkayxvxszyk() ? 9 : 1); var3++) {
         int var4 = var3 == 0 ? var2 : (var2 + var3) % 9;
         class_1799 var5 = this.bzovqxpfdeampmnceco.method_31548().method_5438(var4);
         if (!var5.method_7960()
            && var5.method_7909() instanceof class_1747 var6
            && var6.getClass() == class_1747.class
            && var6.method_7711() == var1.method_26204()) {
            return var4;
         }
      }

      return -1;
   }

   private float[] bmxhdmsyyewusypwexs(class_243 var1) {
      class_243 var2 = var1.method_1020(this.bzovqxpfdeampmnceco.method_33571());
      return new float[]{
         (float)Math.toDegrees(Math.atan2(var2.field_1350, var2.field_1352)) - 90.0F,
         (float)(-Math.toDegrees(Math.atan2(var2.field_1351, Math.hypot(var2.field_1352, var2.field_1350))))
      };
   }

   private void bupjcdexpmkvgzzrtxp(float var1, float var2) {
      this.bzovqxpfdeampmnceco
         .method_36456(
            this.bzovqxpfdeampmnceco.method_36454()
               + class_3532.method_15363(class_3532.method_15393(var1 - this.bzovqxpfdeampmnceco.method_36454()), -35.0F, 35.0F)
         );
      this.bzovqxpfdeampmnceco
         .method_36457(
            class_3532.method_15363(
               this.bzovqxpfdeampmnceco.method_36455() + class_3532.method_15363(var2 - this.bzovqxpfdeampmnceco.method_36455(), -25.0F, 25.0F), -90.0F, 90.0F
            )
         );
      this.babrycqdpczfdwfyifr = this.bzovqxpfdeampmnceco.method_36454();
      this.bfubihgrpqvdtdyfcge = this.bzovqxpfdeampmnceco.method_36455();
      this.bnmqydwtmahqjfzicva = true;
   }

   private double bkligjpjfgtkmmgqslp() {
      return Math.max(0.0, this.bzovqxpfdeampmnceco.method_55754() - 0.5);
   }

   private boolean bsnnduormvzdswzydlr() {
      return budzcmqzxpmvwvnqgqv.bfpqhgsnlhzdmbeofmw();
   }

   private boolean bweelrvybonrjjqqyod() {
      return this.bzovqxpfdeampmnceco == null
         || this.bzovqxpfdeampmnceco.method_6115() && (this.bqfbslksbzveuclccta == null || !this.bqfbslksbzveuclccta.bxhbjrmfndswbmaadmq())
         || briqjsvflebwnawlima.active()
         || briqjsvflebwnawlima.bgemblwshnypeptdttb()
         || com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bluacvgjigfvupdhwhz()
         || com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt() != null
            && com.bulletclient.client.module.modules.render.bzkstwxwvmfnbzwwxya.bxdfvtivpaltiqrlwzt().blnkycjhotsdbmeggss()
         || bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(this.bzovqxpfdeampmnceco, this.bhycbvmsjclzqlyrmmk, this.bzovqxpfdeampmnceco.field_6012)
         || bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(this.bzovqxpfdeampmnceco, this.bhycbvmsjclzqlyrmmk, this.bzovqxpfdeampmnceco.field_6012 - 1);
   }

   private boolean bayqxhefwgronweqpto() {
      return this.bqfbslksbzveuclccta != null
         && this.bzovqxpfdeampmnceco != null
         && this.bxlmatrogqhhngijwkl.field_1755 instanceof class_465 var1
         && var1.method_17577() == this.bzovqxpfdeampmnceco.field_7512
         && this.bqfbslksbzveuclccta.bhwezstzghzqtclxwdc();
   }

   private String biwzzcptwarlwsbpttu(boolean var1) {
      if (this.bzovqxpfdeampmnceco == null) {
         return "Paused: build player is unavailable";
      } else if (this.bxlmatrogqhhngijwkl.field_1755 != null && !var1) {
         return "Paused: another screen opened";
      } else if (this.bxlmatrogqhhngijwkl.method_1493()) {
         return "Paused: game is paused";
      } else if (this.bsnnduormvzdswzydlr()) {
         return "Paused: keyboard or mouse input";
      } else if (this.bzovqxpfdeampmnceco.field_6235 > 0) {
         return "Paused: player took damage";
      } else if (this.bweelrvybonrjjqqyod()) {
         return "Paused: another item or combat action";
      } else {
         return var1
               || (bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null || bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this)
                  && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null
            ? null
            : "Paused: another module controls aiming";
      }
   }

   private boolean contextCurrent() {
      return this.bzovqxpfdeampmnceco != null
         && this.bzovqxpfdeampmnceco == this.bxlmatrogqhhngijwkl.field_1724
         && this.bzovqxpfdeampmnceco.method_5805()
         && this.bhycbvmsjclzqlyrmmk == this.bxlmatrogqhhngijwkl.field_1687
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.method_1562().method_48296() == this.bssjifcbliuubueddkh
         && this.bxlmatrogqhhngijwkl.field_1761 != null;
   }

   private String bdnrfcwgtqrlwxamasr() {
      return this.bdkmkxrhthbvkxkvmoa.bftnhtyrririhlmzfns()
         + ":"
         + this.bzjflfqyntvfhhjkzuh.bgchnprwtirmjdwzuhn()
         + ":"
         + this.bofbdhefeylwvocwkxb.bgchnprwtirmjdwzuhn()
         + ":"
         + this.baxlgvyoqygoyvjutkz.bgchnprwtirmjdwzuhn()
         + ":"
         + this.bgkyaiucboduaaquszu.bftnhtyrririhlmzfns();
   }

   private void bmsxppqrxfjnwzsoqva() {
      this.bdkcyvtfndylczspiqg = 0;
      this.baxhfarslcjkmllqtja = this.bliignruazkpbwcqhlw == null ? 0 : this.bliignruazkpbwcqhlw.cells().size();
      this.bzehtnrefydxfhxivkv = this.bxxsaqyziyxndklgcel = this.bpxsjgxmqpduyxdguuf = null;
   }

   private String byuhitpslpervsdbyyv() {
      return this.brmjteznrhfzzaxytfl.completed()
         + " matching, "
         + this.brmjteznrhfzzaxytfl.bixsehvcdddeevkxyqw()
         + " conflicts skipped / "
         + this.brmjteznrhfzzaxytfl.size()
         + " planned";
   }

   private static String benumylyzzmtucdkghr(class_2338 var0) {
      return var0.method_10263() + " " + var0.method_10264() + " " + var0.method_10260();
   }

   private void bjjehyhptrloydscpmy() {
      if (this.bqfbslksbzveuclccta != null) {
         this.bqfbslksbzveuclccta.bufurxtobovjmmsizvo(this.bnofydwcflutjpwvnpb.bgchnprwtirmjdwzuhn());
         this.bmdhcnmvlgpxuetdhaz();
         this.bqfbslksbzveuclccta.benumylyzzmtucdkghr(this.bgeeqoxxjfvvcrwzxyq());
         this.bqfbslksbzveuclccta.bicmvmimifigihhqnyk().bmcrhxqphfgtfqrwrvy(this.bzmyvnyzzedkjgliqmq.bgchnprwtirmjdwzuhn());
         this.bqfbslksbzveuclccta.bicmvmimifigihhqnyk().btugstcvpxyabfnqala(this.bwbchjakuiyzbatwnnm.bgchnprwtirmjdwzuhn());
         this.bqfbslksbzveuclccta.bgkkoujnzonbdqegmov();
         boolean var1 = this.bayqxhefwgronweqpto();
         if (this.bqfbslksbzveuclccta.bjqlglmjxmipccyptea() && this.bxlmatrogqhhngijwkl.field_1755 != null && !var1) {
            this.bnnlsesjyibrosxjvnj();
            this.bqfbslksbzveuclccta.bnwovjmmxxavpslffpt();
            this.beloaqdwitadtrfxjvw = this.bqfbslksbzveuclccta.bjqlglmjxmipccyptea();
            this.bnfiksxhvqhbkefhdec = this.bqfbslksbzveuclccta.status();
         } else {
            String var2 = this.bqfbslksbzveuclccta.bjqlglmjxmipccyptea() ? this.biwzzcptwarlwsbpttu(var1) : null;
            if (var2 != null) {
               this.bagrdiehfoleyifnkvk(var2);
            } else {
               try {
                  this.bqfbslksbzveuclccta.tick();
               } catch (RuntimeException var5) {
                  System.getLogger("BulletClient.AutoBuilder").log(Level.ERROR, "Survival build stopped", var5);
                  this.bagrdiehfoleyifnkvk("Stopped: " + (var5.getMessage() == null ? var5.getClass().getSimpleName() : var5.getMessage()));
                  return;
               }

               boolean var3 = this.beloaqdwitadtrfxjvw;
               boolean var4 = this.bqfbslksbzveuclccta.bjqlglmjxmipccyptea();
               this.byxazfvcgwkhlzababt = this.bqfbslksbzveuclccta.done();
               this.bnfiksxhvqhbkefhdec = this.bqfbslksbzveuclccta.status();
               this.bmdhcnmvlgpxuetdhaz();
               if (var3 && !var4 && !this.byxazfvcgwkhlzababt) {
                  this.bagrdiehfoleyifnkvk(this.bnfiksxhvqhbkefhdec);
               } else {
                  this.beloaqdwitadtrfxjvw = var4;
               }

               if (!var4) {
                  this.bedhyilepocvdtbvvkp();
               }
            }
         }
      }
   }

   private void bagrdiehfoleyifnkvk(String var1) {
      this.bnnlsesjyibrosxjvnj();
      boolean var2 = this.beloaqdwitadtrfxjvw || this.bzyxxmdhdcaamzvolqn;
      if (this.bqfbslksbzveuclccta != null) {
         this.bqfbslksbzveuclccta.bagrdiehfoleyifnkvk(var1);
      }

      this.bmdhcnmvlgpxuetdhaz();
      this.bfhbpayjuvmgkzleydy = false;
      this.beloaqdwitadtrfxjvw = this.bzyxxmdhdcaamzvolqn = this.bnmqydwtmahqjfzicva = false;
      this.bmvkahozlzizduvauze = null;
      this.bhddlcpudporsauzkam = null;
      this.bedhyilepocvdtbvvkp();
      bmqmfqogakvudmvtccj.bxqegnymqbwnrqvpjqo(this);
      this.bnfiksxhvqhbkefhdec = var1;
      if (var2) {
         this.busbuyzahblgicbusjp(var1);
      }
   }

   private void busbuyzahblgicbusjp(String var1) {
      long var2 = System.currentTimeMillis();
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && (!var1.equals(this.bdwluuhpzwtoqmbrdqb) || var2 - this.bpujyvltvzyhvsbyuxc >= 5000L)) {
         this.bdwluuhpzwtoqmbrdqb = var1;
         this.bpujyvltvzyhvsbyuxc = var2;
         Client.chat("[AutoBuilder] " + var1);
      }
   }

   private void bjsgadaoxdgypzjgjtj(String var1) {
      this.bndhrqvfmbbedtowrgh();
      this.bagrdiehfoleyifnkvk(var1);
      if (this.bqfbslksbzveuclccta != null) {
         bpvipqeywyzezvkpfch var2 = this.bqfbslksbzveuclccta;
         if (var2.bicmvmimifigihhqnyk().bdzlinpedntgznmgypj()
            && !this.bzdhimcnrnbcvcprsfg
               .bkctflqpmnptkckehdv(
                  this.bhycbvmsjclzqlyrmmk,
                  this.bzovqxpfdeampmnceco,
                  this.bssjifcbliuubueddkh,
                  var2,
                  () -> var2.bicmvmimifigihhqnyk().bdzlinpedntgznmgypj(),
                  var2::bnajuncdednwkyrwmey
               )) {
            this.bnfiksxhvqhbkefhdec = "Reset blocked: the unresolved native use context is retained";
            return;
         }

         bmsiagvvqmtpsklemjm.bgwhwihbukxgcmfkmlw var3 = this.bqfbslksbzveuclccta.bxidaylhdvsgfidkuwv();
         if (var3 != null) {
            this.bgmopctplylhdvcjhdo.bkctflqpmnptkckehdv(var3.world(), var3.player(), var3.connection(), var3.position(), var3.expected(), var3.watermark());
         }

         this.bqfbslksbzveuclccta = null;
      }

      this.byxazfvcgwkhlzababt = false;
      if (this.bxnxqivqskqgedelhmo != null) {
         this.bgmopctplylhdvcjhdo
            .bkctflqpmnptkckehdv(
               this.bhycbvmsjclzqlyrmmk,
               this.bzovqxpfdeampmnceco,
               this.bssjifcbliuubueddkh,
               this.bxnxqivqskqgedelhmo.position(),
               this.bxnxqivqskqgedelhmo.expected(),
               this.bxnxqivqskqgedelhmo.token()
            );
      }

      this.bxnxqivqskqgedelhmo = null;
      this.bzovqxpfdeampmnceco = null;
      this.bhycbvmsjclzqlyrmmk = null;
      this.bssjifcbliuubueddkh = null;
      this.bqjzngwbwjgglucrnig = null;
      this.bliignruazkpbwcqhlw = null;
      this.brmjteznrhfzzaxytfl = null;
      this.bhyjbvmdbusyktsroac = -1;
      this.bmgncnvypmphlhvgzdz.clear();
      if (this.bjahqemtebphpycgndu != null) {
         for (bngkmnybykltjerwmep.bkctflqpmnptkckehdv var5 : this.bjahqemtebphpycgndu.cells()) {
            this.bmgncnvypmphlhvgzdz.computeIfAbsent(var5.state(), com.bulletclient.client.module.modules.donutsmp.benumylyzzmtucdkghr::bvghaodnnuvasfdzzux);
         }
      }

      this.batcwjigdnxpflpsoqp();
   }

   private void batcwjigdnxpflpsoqp() {
      class_2535 var1 = this.bxlmatrogqhhngijwkl.method_1562() == null ? null : this.bxlmatrogqhhngijwkl.method_1562().method_48296();
      this.bzdhimcnrnbcvcprsfg.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, var1);
      bidiszzbbfpxgtknvea.bkctflqpmnptkckehdv.benumylyzzmtucdkghr var2 = this.bgmopctplylhdvcjhdo.brvjtilqtjxmybizngz();
      if (var2 != null) {
         boolean var3 = this.bxlmatrogqhhngijwkl.field_1687 != null
            && this.bxlmatrogqhhngijwkl.field_1687 == var2.world()
            && bgzuybapmtnvyoriaaq.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1687, (class_2338)var2.key())
            && !this.bxlmatrogqhhngijwkl.field_1687.method_31606((class_2338)var2.key());
         class_2680 var4 = var3 ? this.bxlmatrogqhhngijwkl.field_1687.method_8320((class_2338)var2.key()) : null;
         class_2680 var5 = this.bxlmatrogqhhngijwkl.field_1687 == var2.world()
            ? bceidagvmxdbokscogo.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687, (class_2338)var2.key(), var2.watermark())
            : null;
         class_2535 var6 = this.bxlmatrogqhhngijwkl.method_1562() == null ? null : this.bxlmatrogqhhngijwkl.method_1562().method_48296();
         bidiszzbbfpxgtknvea.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var7 = this.bgmopctplylhdvcjhdo
            .bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, var6, var3, var4, var5);
         if (var7 != bidiszzbbfpxgtknvea.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv.WAITING) {
            bceidagvmxdbokscogo.benumylyzzmtucdkghr((class_638)var2.world(), (class_2338)var2.key(), var2.watermark());
            this.bgmopctplylhdvcjhdo.bupjcdexpmkvgzzrtxp();
         }
      }
   }

   private boolean bdtldvbxpuqqjoufuuy() {
      class_2535 var1 = this.bxlmatrogqhhngijwkl.method_1562() == null ? null : this.bxlmatrogqhhngijwkl.method_1562().method_48296();
      this.bzdhimcnrnbcvcprsfg.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724, var1);
      if (!this.bzdhimcnrnbcvcprsfg.btktsyzjpevueiiqpxe(this.bxlmatrogqhhngijwkl.field_1687, var1)) {
         return false;
      } else {
         this.bnfiksxhvqhbkefhdec = "Start blocked: waiting for the previous submitted native use to settle";
         this.bzyxxmdhdcaamzvolqn = this.beloaqdwitadtrfxjvw = false;
         return true;
      }
   }

   private static class_2680 bvghaodnnuvasfdzzux(String var0) {
      int var1 = var0.indexOf(91);
      String var2 = var1 < 0 ? var0 : var0.substring(0, var1);
      class_2960 var3 = class_2960.method_12829(var2);
      if (var3 != null && class_7923.field_41175.method_10250(var3)) {
         class_2248 var4 = (class_2248)class_7923.field_41175.method_63535(var3);
         class_2680 var5 = var4.method_9564();
         if (var1 >= 0) {
            if (!var0.endsWith("]")) {
               throw new IllegalArgumentException("Invalid state " + var0);
            }

            HashSet var6 = new HashSet();

            for (String var10 : var0.substring(var1 + 1, var0.length() - 1).split(",")) {
               String[] var11 = var10.split("=", -1);
               if (var11.length != 2 || !var6.add(var11[0])) {
                  throw new IllegalArgumentException("Invalid property " + var10);
               }

               class_2769 var12 = var4.method_9595().method_11663(var11[0]);
               if (var12 == null) {
                  throw new IllegalArgumentException("Unknown property " + var10 + " for " + var2);
               }

               var5 = bkctflqpmnptkckehdv(var5, var12, var11[1]);
            }
         }

         return var5;
      } else {
         throw new IllegalArgumentException("Unknown block " + var2);
      }
   }

   private static <T extends Comparable<T>> class_2680 bkctflqpmnptkckehdv(class_2680 var0, class_2769<T> var1, String var2) {
      Comparable var3 = (Comparable)var1.method_11900(var2).orElseThrow(() -> new IllegalArgumentException("Invalid " + var1.method_11899() + "=" + var2));
      return (class_2680)var0.method_11657(var1, var3);
   }

   private record benumylyzzmtucdkghr(class_2338 position, class_2680 expected, long token) {
   }

   private record bkctflqpmnptkckehdv(int index, class_2338 target, class_2680 state, class_3965 hit, int slot, float yaw, float pitch) {
   }
}
