package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.mixin.LivingEntityAccessor;
import com.bulletclient.client.mixin.LocalPlayerSentStateAccessor;
import com.bulletclient.client.mixin.MinecraftAttackInvoker;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bbddbjsdejmpxqyokhn;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bcbazzibbyehjggodax;
import com.bulletclient.client.util.bcelrbgusqneyedjyxk;
import com.bulletclient.client.util.bcfuqhvojngbaaesxre;
import com.bulletclient.client.util.bdbvqfgrrnlykvtdejv;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bdtapkohozqndhtcbog;
import com.bulletclient.client.util.bevhdrdxcaanqqemhim;
import com.bulletclient.client.util.beysvrqjyqeyqylkdbq;
import com.bulletclient.client.util.bfnsuzvcsbyccduijpu;
import com.bulletclient.client.util.bhapaoucoksdlnuxexu;
import com.bulletclient.client.util.bhlbjwbsffigvldrbic;
import com.bulletclient.client.util.bhlykzwhukwxffliqda;
import com.bulletclient.client.util.bhlyshbexvcyigjdcjy;
import com.bulletclient.client.util.bijbulkryqytymwnzzg;
import com.bulletclient.client.util.bixdjmcqmjqfaeqceiz;
import com.bulletclient.client.util.bjosjdfhwlnzargvjfx;
import com.bulletclient.client.util.bkhrarxwflnakigjrqi;
import com.bulletclient.client.util.bmuyqnbkrmiyvevygup;
import com.bulletclient.client.util.bmvzrzkeketbzabjbig;
import com.bulletclient.client.util.bmwraxgyuiwnbsjnghv;
import com.bulletclient.client.util.bniiwtlszdssyzwzrjg;
import com.bulletclient.client.util.bnmjftcrgjwclpvhfyc;
import com.bulletclient.client.util.bnmlgijgupuufsboknr;
import com.bulletclient.client.util.bohghbawvtoqsfyvaxk;
import com.bulletclient.client.util.bpzyyauqciiiyumfkiv;
import com.bulletclient.client.util.bqphhqtohbryyowmcak;
import com.bulletclient.client.util.bqyxddazzmwxujpdztu;
import com.bulletclient.client.util.briqjsvflebwnawlima;
import com.bulletclient.client.util.brunfjlqjtmxsooqzzx;
import com.bulletclient.client.util.bryrhwnrjyciyljqfqb;
import com.bulletclient.client.util.bscesnbzsvqjaftmpal;
import com.bulletclient.client.util.bsnlfwozbpxcxqkwyuu;
import com.bulletclient.client.util.btbcbyfsotqsqmllqba;
import com.bulletclient.client.util.btlkvmwzbwvofsdamlm;
import com.bulletclient.client.util.bvdixwcecgjwapagaoh;
import com.bulletclient.client.util.bwaomrzvmchinwelbft;
import com.bulletclient.client.util.bwhuwxwhsasuqeukpdj;
import com.bulletclient.client.util.bwtxdlnjqpwawhegmmd;
import com.bulletclient.client.util.bwuobihozjoggitclih;
import com.bulletclient.client.util.bxinoqzkznlxrsfwpll;
import com.bulletclient.client.util.byqbuwazhmkfvahakzg;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import com.bulletclient.client.util.bznjkhxptcwqfojfnmk;
import com.google.gson.JsonPrimitive;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BooleanSupplier;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_10707;
import net.minecraft.class_12392;
import net.minecraft.class_1268;
import net.minecraft.class_1282;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_3489;
import net.minecraft.class_3675;
import net.minecraft.class_3966;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;
import org.lwjgl.glfw.GLFW;

public class bpzotoruksazpirqayu extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx implements btaomodwytqnozbssan {
   private static volatile bpzotoruksazpirqayu bcjpkzbsnpqjwkuhxcm;
   private static bpzotoruksazpirqayu bwibtsktyobnkoamuhi;
   private static bpzotoruksazpirqayu bigbordzpfiwwczcmcn;
   private static volatile bpzotoruksazpirqayu[] bqdthhucafeblsbxloq = new bpzotoruksazpirqayu[0];
   private static final bryrhwnrjyciyljqfqb brifkeaauvhsxkhujla = new bryrhwnrjyciyljqfqb();
   private final boolean buglsnfvmvizvyupqlh;
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bzbvbvajjojxfhlmsrb;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw btuxgawigjsnrjwakdj;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bnxepvvufopclgvxzmt;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bssgudqaoabhgdtxkru;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bxpynumiwmylfrvckww;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bfqvdxdgfqzmrutoxqa;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bmwmpijfsidifmbjamg;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bxpcsgrcyocpcsyotup;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bswgubffznlcdrwypdb;
   private bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv bmlfladadtawunakcbe;
   private bcbazzibbyehjggodax.bfxqezogxjgsojjjzvw bgkljgjwmgpxdesxvvf = bapdfkjhvuxglpzjdfj();
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bznelyspitjzxugqyjj;
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bpcfqvumodznhwdgyvk;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bblrzwsxllrjzlnrund;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bosboglebdlkoqeshkw;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bfwcwudelfhlvtnwpyj;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bzeuwloxykhywgwjdja;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bufxybkfzscaklwieac;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bwhlmqkjpgqacghpitd;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bvpcopgzpwkizuzvoas;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw btebahzrcpkgswprurq;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw byuamacprgsipuregxd;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhnodnlrssghiqlsvdp;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbwbyxpmxqjhxduouvn;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfxdxwufpkksrgzsmhv;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwkhepgiusreffeicdh;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmroazzggrhixifmgft;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxfxldphdzmlrpwvfed;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhowzovkvhaeagjybed;
   private final com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz bkjbsckakekylewxpjo;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bbrqivxabtsiwxjfajz;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bzptkfjwafhpisbyfys;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgzwpwimxusuvmjovjd;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw blhuevvfjfnsmwlchyc;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxchlvesglfodmlciwr;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbmnnyciettonydedyd;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzhftzykbzntixaoael;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw boiusdzaueuqbbvxnxx;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfwhzdilnjinpwnddor;
   private final com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr brbcasqpxerkefhcpkr;
   private final com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr bqimhmrmbaagfmmekkl;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw binfjojtmhnjowfvwhw;
   private final com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr bhmzrzjjfjbaykivplo;
   private final com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm bgshapvnsqzplhpqykh;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw braneewkckhymywdgcy;
   private final com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm binkblbfluvredivucy;
   private String bknsuhuanfzvibzlzod;
   private Set<String> bjnubdqeuxomddhaexr = Set.of();
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bghukgbltbduoroamlm;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bkpraqgvsrdjwysjsfg;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw becspcphkmoswknhvfg;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvenrgkfybnkbgeovdx;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bbwhuvopuxuqpfsmbxt;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpawchnhnvhxjyvpjvs;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bmncowyveyhbyskfzhc;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw byytqmsjyvfhrypfytb;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bngjnncnapziabgdyaa;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzbysopmxjaggacdvwi;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw butvfcicrikvcxglaxm;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvkfekabifnlijfvcbm;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bcivmtxhdxrghensimt;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbmdylmsjaqwhtrenso;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bucltkmycddczzbzyhh;
   private final bohghbawvtoqsfyvaxk balpspaazajqmivvnfg = new bohghbawvtoqsfyvaxk(true);
   private final bqyxddazzmwxujpdztu biexhtqdppmmuglsmfq = new bqyxddazzmwxujpdztu();
   private final bevhdrdxcaanqqemhim btlqeovodnojolrsvmm = new bevhdrdxcaanqqemhim();
   private volatile bwtxdlnjqpwawhegmmd bttdbmolmrzypkhophj = new bwtxdlnjqpwawhegmmd();
   private final ArrayDeque<byulykeufmoxkldhaiw.bkctflqpmnptkckehdv> betjlfdmnyuvfacflia = new ArrayDeque();
   private bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw bzpztstyuvajibmpvsz;
   private bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw botorqbzagxzripngmc;
   private long bojuurxbfauyvrrurmu;
   private boolean bomooblbfbzgwnvqosx;
   private double bchbnvzqnupeavtjahj = 1.0;
   private String bwzocjtvgziysgunwog;
   private String biaheggsomjbyjmyekd = "no owned native action observed";
   private String bnxifrygryndchbxwtz = "UNCLASSIFIED_NATIVE_PATH";
   private String bjpyybhfxqkilxaupuy;
   private String bokclikvedffnravrvf = "";
   private boolean bxovbqeozhfmickfavd;
   private Thread bdltgmfyskfnyggukfo;
   private class_1297 bodugzkevszqxdydqww;
   private final Random bsfkbbqiiuxyyvmwmaw = new Random();
   private class_1297 bufysqiezvyqmecnljb = null;
   private class_243 bktrkqfspbnjviexmij = null;
   private class_243 bbilaosqgfbykvlzmaj = class_243.field_1353;
   private class_1297 blsmxadaqskanbkvfif;
   private final bxinoqzkznlxrsfwpll bunowbjfbjwwtlhzanj = new bxinoqzkznlxrsfwpll();
   private bpzotoruksazpirqayu.bsxubcxqdnuuobulofm btwidyfqzselxyxgtfn;
   private bpzotoruksazpirqayu.bsxubcxqdnuuobulofm bviowqjsccdjawwvbvu;
   private bpzotoruksazpirqayu.bsxubcxqdnuuobulofm bqomsjdirbaythhttrx;
   private final bwuobihozjoggitclih btzhobfxxckzhridple = new bwuobihozjoggitclih();
   private bpzotoruksazpirqayu.bqvfnbleutdmpguxhqn blgwfranzubwxppecdv;
   private bpzotoruksazpirqayu.brtrqdjaojhkiehriqq bvihsvzmaaiialcllmj;
   private long babvexmsyxbbwdseadz = -1L;
   private bpzotoruksazpirqayu.bvvjsfohvxmiundfxqx bxwglmrrticahbsyjda;
   private final ArrayDeque<bpzotoruksazpirqayu.bfxqezogxjgsojjjzvw> bjwwrcrkvntbnfqxjwq = new ArrayDeque();
   private class_1297 bqywxhrtkhmggbgfhke;
   private class_1799 bxjgyayasxbwhapctvt;
   private String bddtskrxdfnyxtnuzxh = "Waiting for target";
   private final bqphhqtohbryyowmcak brqbgwbitbzowdfvjsi = new bqphhqtohbryyowmcak();
   private bpzotoruksazpirqayu.bvgzgwrclrwtmyyzdmz brtkxmyiuixvxayfain;
   private String bbalqkzsoxwcmjhaynp = "";
   private boolean baruqwatbuqxjyurkrd;
   private class_1297 bqmrezalezvbsvtdgql;
   private bpzyyauqciiiyumfkiv baridssymhbdhcodlif = new bpzyyauqciiiyumfkiv();
   private final bniiwtlszdssyzwzrjg bhrjjycbedqpfjctvhm = new bniiwtlszdssyzwzrjg();
   private Object bqaqgeklsnqvypzkcwd;
   private Object bncjlsyplsqgkkvxesg;
   private boolean bxoajybkwqqurpyavcl;
   private long bjayoejobigqlxuokfi;
   private int bhpfiiabmmosuupayyl = 0;
   private static final Path bfeoilrlzwqkzdutroi = FabricLoader.getInstance().getConfigDir().resolve("bclient/triggerbot-debug.txt");
   private static final double bnmbtncgskswnjwmapk = 3.0;
   private static final double blhajufrdmuxlzbcpsu = 0.05;
   private static final float bngekgoryosocruzooe = 0.0F;

   @Override
   public String bzmveneirjkmrmmpmil() {
      return this.bzbysopmxjaggacdvwi.bmwcsftxhkayxvxszyk() ? "Silent Aim" : "";
   }

   private boolean bnvjxzbsyhkgcutjvlp() {
      com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var1 = com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh.bjxjvvxrqxexzuzjucd();
      return this.blnkycjhotsdbmeggss() && var1 != null && var1.blnkycjhotsdbmeggss();
   }

   public static bpzotoruksazpirqayu.benumylyzzmtucdkghr bkctflqpmnptkckehdv(class_1297 var0, class_1799 var1) {
      bpzotoruksazpirqayu var2 = bcjpkzbsnpqjwkuhxcm;
      if (var2 != null && var2.bxlmatrogqhhngijwkl.field_1724 != null && var2.bxlmatrogqhhngijwkl.field_1687 != null && var2.bnvjxzbsyhkgcutjvlp()) {
         bqphhqtohbryyowmcak.bkctflqpmnptkckehdv var3 = var2.bnqmigfmvvhqcdajlfe();
         return var2.boulvkgndwoncbxgemx() || var3 != null && !var2.brqbgwbitbzowdfvjsi.bkctflqpmnptkckehdv(var3)
            ? new bpzotoruksazpirqayu.benumylyzzmtucdkghr(var2, var0, var1)
            : null;
      } else {
         return null;
      }
   }

   public bpzotoruksazpirqayu() {
      this("TriggerBot", false);
   }

   protected bpzotoruksazpirqayu(String var1, boolean var2) {
      super(
         var1,
         var2 ? "Automatically attacks with silent target aiming" : "Automatically attacks the crosshair target",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.COMBAT,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      this.buglsnfvmvizvyupqlh = var2;
      this.bxlrbwggitbjmynjyzm(var2 ? -1 : 75);
      this.bblrzwsxllrjzlnrund = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Advanced", false));
      this.bnxepvvufopclgvxzmt = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
            "Settings Page",
            "All",
            var2
               ? new String[]{"All", "Targeting", "Aiming", "Weapons", "Timing", "Diagnostics"}
               : new String[]{"All", "Targeting", "Weapons", "Timing", "Diagnostics"}
         ),
         () -> true
      );
      this.bzbysopmxjaggacdvwi = new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Silent Aim", var2);
      this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Trigger Split Revision", "trigger_mode_revision", 1.0, 0.0, 1.0, true, 1.0),
         () -> false
      );
      this.bvkfekabifnlijfvcbm = this.benumylyzzmtucdkghr(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Aim FOV", 360.0, 1.0, 360.0, true),
         () -> this.bmsiagvvqmtpsklemjm("Aiming") && this.bzbysopmxjaggacdvwi.bmwcsftxhkayxvxszyk()
      );
      this.bucltkmycddczzbzyhh = this.benumylyzzmtucdkghr(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Aim Motion", "Blatant", "Natural", "Smooth", "Blatant"),
         () -> this.bmsiagvvqmtpsklemjm("Aiming") && this.bzbysopmxjaggacdvwi.bmwcsftxhkayxvxszyk()
      );
      this.bcivmtxhdxrghensimt = this.benumylyzzmtucdkghr(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Horizontal Aim Speed", 10.0, 0.1, 10.0, false, 0.1),
         () -> this.bmsiagvvqmtpsklemjm("Aiming") && this.bzbysopmxjaggacdvwi.bmwcsftxhkayxvxszyk()
      );
      this.bbmdylmsjaqwhtrenso = this.benumylyzzmtucdkghr(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Vertical Aim Speed", 10.0, 0.1, 10.0, false, 0.1),
         () -> this.bmsiagvvqmtpsklemjm("Aiming") && this.bzbysopmxjaggacdvwi.bmwcsftxhkayxvxszyk()
      );
      this.butvfcicrikvcxglaxm = this.benumylyzzmtucdkghr(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Keep Aim Target", true),
         () -> this.bmsiagvvqmtpsklemjm("Aiming") && this.bzbysopmxjaggacdvwi.bmwcsftxhkayxvxszyk()
      );
      this.btuxgawigjsnrjwakdj = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Range Mode", "Expand", "Expand", "Simulate"),
         () -> this.bxrvlhdblkyivcucihw("Targeting")
      );
      this.bzbvbvajjojxfhlmsrb = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Range", 3.0, 3.0, 1.5, 3.0, false, 0.01),
         () -> this.bxrvlhdblkyivcucihw("Targeting") && this.btuxgawigjsnrjwakdj.bzasaihdbjxonxhsoky("Expand")
      );
      this.bmwmpijfsidifmbjamg = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Activation", "Automatic", "Automatic", "Hold Attack"),
         () -> this.bxrvlhdblkyivcucihw("Targeting")
      );
      this.binfjojtmhnjowfvwhw = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("When Holding", false), () -> this.bmsiagvvqmtpsklemjm("Targeting")
      );
      this.bhmzrzjjfjbaykivplo = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr("Hold Key", "MOUSE1", 24),
         () -> this.bmsiagvvqmtpsklemjm("Targeting") && this.binfjojtmhnjowfvwhw.bmwcsftxhkayxvxszyk()
      );
      this.bosboglebdlkoqeshkw = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Weapon Profiles", false), () -> this.bxrvlhdblkyivcucihw("Targeting")
      );
      this.bfwcwudelfhlvtnwpyj = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
            "Sword Activation", "Global", "Global", "Automatic", "Hold Attack", "Hold Use", "Either Button"
         ),
         () -> this.bxrvlhdblkyivcucihw("Targeting") && this.bosboglebdlkoqeshkw.bmwcsftxhkayxvxszyk()
      );
      this.bzeuwloxykhywgwjdja = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
            "Axe Activation", "Global", "Global", "Automatic", "Hold Attack", "Hold Use", "Either Button"
         ),
         () -> this.bxrvlhdblkyivcucihw("Targeting") && this.bosboglebdlkoqeshkw.bmwcsftxhkayxvxszyk()
      );
      this.bufxybkfzscaklwieac = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
            "Mace Activation", "Global", "Global", "Automatic", "Hold Attack", "Hold Use", "Either Button"
         ),
         () -> this.bxrvlhdblkyivcucihw("Targeting") && this.bosboglebdlkoqeshkw.bmwcsftxhkayxvxszyk()
      );
      this.bwhlmqkjpgqacghpitd = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Against Shield", "Normal", "Normal", "Wait"),
         () -> this.bxrvlhdblkyivcucihw("Targeting")
      );
      this.bvpcopgzpwkizuzvoas = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Sword Crits", "Don't Wait", "Inherit", "Don't Wait", "Smart Wait"),
         () -> this.bmsiagvvqmtpsklemjm("Weapons")
      );
      this.btebahzrcpkgswprurq = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Axe Crits", "Don't Wait", "Inherit", "Don't Wait", "Smart Wait"),
         () -> this.bmsiagvvqmtpsklemjm("Weapons")
      );
      this.byuamacprgsipuregxd = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Mace Crits", "Inherit", "Inherit", "Don't Wait", "Smart Wait"),
         () -> this.bmsiagvvqmtpsklemjm("Weapons")
      );
      this.bswgubffznlcdrwypdb = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Critical Mode", "None", "None", "Prioritize Crits", "Only Crits"),
         () -> this.bmsiagvvqmtpsklemjm("Timing")
      );
      this.bbwhuvopuxuqpfsmbxt = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Targets", "Players", "Players", "Mobs", "All", "Custom"),
         () -> this.bxrvlhdblkyivcucihw("Targeting")
      );
      this.brbcasqpxerkefhcpkr = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr("Target IDs", "minecraft:player", 4096),
         () -> this.bxrvlhdblkyivcucihw("Targeting") && this.bbwhuvopuxuqpfsmbxt.bzasaihdbjxonxhsoky("Custom")
      );
      this.bssgudqaoabhgdtxkru = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Reach Safety", "Native", "Native", "Adaptive", "Fixed"),
         () -> this.bmsiagvvqmtpsklemjm("Targeting")
      );
      this.bhnodnlrssghiqlsvdp = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Reach Margin", 0.05, 0.0, 0.4, false, 0.01),
         () -> this.bmsiagvvqmtpsklemjm("Targeting") && this.bssgudqaoabhgdtxkru.bzasaihdbjxonxhsoky("Fixed")
      );
      this.blhuevvfjfnsmwlchyc = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ignore Friends", false), () -> this.bmsiagvvqmtpsklemjm("Targeting")
      );
      this.bxchlvesglfodmlciwr = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ignore Naked", false), () -> this.bmsiagvvqmtpsklemjm("Targeting")
      );
      this.bbmnnyciettonydedyd = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ignore When Shielding", false), () -> this.bmsiagvvqmtpsklemjm("Targeting")
      );
      this.bzhftzykbzntixaoael = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Cancel In Screens", true), () -> this.bmsiagvvqmtpsklemjm("Targeting")
      );
      this.boiusdzaueuqbbvxnxx = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("UpperCut", false), () -> this.bmsiagvvqmtpsklemjm("Timing")
      );
      this.bfwhzdilnjinpwnddor = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Simulate Mouse (Native)", false), () -> this.bmsiagvvqmtpsklemjm("Timing")
      );
      this.bghukgbltbduoroamlm = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ignore Teammates", false), () -> this.bmsiagvvqmtpsklemjm("Targeting")
      );
      this.bkpraqgvsrdjwysjsfg = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ignore Invisible", false), () -> this.bmsiagvvqmtpsklemjm("Targeting")
      );
      this.becspcphkmoswknhvfg = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Skip Hurt Targets", false), () -> this.bmsiagvvqmtpsklemjm("Targeting")
      );
      this.bxpynumiwmylfrvckww = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw(
            "Attack Only With", "Any", new String[]{"Any", "Weapons", "Specified Slots", "Specified Items", "Sword", "Axe", "Mace", "Spear"}, "held_item"
         ),
         () -> this.bxrvlhdblkyivcucihw("Weapons")
      );
      this.bqimhmrmbaagfmmekkl = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bhchzcpptyvoksmewkr("Hotbar Slots (1-9)", "", 32),
         () -> this.bxrvlhdblkyivcucihw("Weapons") && this.bxpynumiwmylfrvckww.bzasaihdbjxonxhsoky("Specified Slots")
      );
      this.bgshapvnsqzplhpqykh = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm("Held Items"),
         () -> this.bxrvlhdblkyivcucihw("Weapons") && this.bxpynumiwmylfrvckww.bzasaihdbjxonxhsoky("Specified Items")
      );
      this.bwkhepgiusreffeicdh = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Charge Reserve ticks", 0.0, 0.0, 3.0, true), () -> this.bmsiagvvqmtpsklemjm("Weapons")
      );
      this.bmroazzggrhixifmgft = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Mace Reserve ticks", 0.0, 0.0, 3.0, true), () -> this.bmsiagvvqmtpsklemjm("Weapons")
      );
      this.bpawchnhnvhxjyvpjvs = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Pause While Using", true), () -> this.bmsiagvvqmtpsklemjm("Weapons")
      );
      this.braneewkckhymywdgcy = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Cancel On Use", "All Items", "All Items", "Allow Shielding", "Specific Items"),
         () -> this.bmsiagvvqmtpsklemjm("Weapons") && this.bpawchnhnvhxjyvpjvs.bmwcsftxhkayxvxszyk()
      );
      this.binkblbfluvredivucy = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm("Items That Cancel Attack"),
         () -> this.bmsiagvvqmtpsklemjm("Weapons")
            && this.bpawchnhnvhxjyvpjvs.bmwcsftxhkayxvxszyk()
            && this.braneewkckhymywdgcy.bzasaihdbjxonxhsoky("Specific Items")
      );
      this.bmncowyveyhbyskfzhc = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Shield Between Hits", false), () -> this.bxrvlhdblkyivcucihw("Weapons")
      );
      this.bvenrgkfybnkbgeovdx = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Pause While Mining", true), () -> this.bmsiagvvqmtpsklemjm("Weapons")
      );
      this.bxpcsgrcyocpcsyotup = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Hit Delay Mode", "Item Cooldown", "Item Cooldown", "Timer"), () -> false
      );
      this.bznelyspitjzxugqyjj = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Cooldown", 0.9, 0.9, 0.0, 1.0, false, 0.01), () -> false
      );
      this.bpcfqvumodznhwdgyvk = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Timer ms", 600.0, 600.0, 0.0, 1000.0, true, 1.0), () -> false
      );
      this.bxfxldphdzmlrpwvfed = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Action Delay (ms)", "action_delay_ms", 25.0, 0.0, 2000.0, true, 1.0), () -> false
      );
      this.bxfxldphdzmlrpwvfed.bsyfbbcmziiejvzepzp(true);
      this.bhowzovkvhaeagjybed = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Randomize Action Delay", true), () -> false
      );
      this.bhowzovkvhaeagjybed.bsyfbbcmziiejvzepzp(true);
      this.bkjbsckakekylewxpjo = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz("Action Delay Range (ms)", 5.0, 15.0, 0.0, 75.0, true, 1.0), () -> false
      );
      this.bkjbsckakekylewxpjo.bsyfbbcmziiejvzepzp(true);
      this.bbrqivxabtsiwxjfajz = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Action Delay", "Randomize", "Randomize", "Off"),
         () -> this.bxrvlhdblkyivcucihw("Timing")
      );
      this.bbrqivxabtsiwxjfajz.bsyfbbcmziiejvzepzp(true);
      this.bzptkfjwafhpisbyfys = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Action Delay Min ms", 0.1, 0.0, 100.0, false, 0.1),
         () -> this.bxrvlhdblkyivcucihw("Timing") && this.bbrqivxabtsiwxjfajz.bzasaihdbjxonxhsoky("Randomize")
      );
      this.bzptkfjwafhpisbyfys.bsyfbbcmziiejvzepzp(true);
      this.bgzwpwimxusuvmjovjd = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Action Delay Max ms", 0.8, 0.0, 100.0, false, 0.1),
         () -> this.bxrvlhdblkyivcucihw("Timing") && this.bbrqivxabtsiwxjfajz.bzasaihdbjxonxhsoky("Randomize")
      );
      this.bgzwpwimxusuvmjovjd.bsyfbbcmziiejvzepzp(true);
      this.bfqvdxdgfqzmrutoxqa = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Response", "Instant", "Instant", "Custom"), () -> this.bmsiagvvqmtpsklemjm("Timing")
      );
      this.bbwbyxpmxqjhxduouvn = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Reaction Delay ticks", 0.0, 0.0, 10.0, true),
         () -> this.bmsiagvvqmtpsklemjm("Timing") && this.bfqvdxdgfqzmrutoxqa.bzasaihdbjxonxhsoky("Custom")
      );
      this.byytqmsjyvfhrypfytb = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Randomize Timing", "randomize_timing_v1", true),
         () -> this.bmsiagvvqmtpsklemjm("Timing") && this.bfqvdxdgfqzmrutoxqa.bzasaihdbjxonxhsoky("Custom")
      );
      this.bfxdxwufpkksrgzsmhv = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Timing Variation ticks", 1.0, 0.0, 5.0, true),
         () -> this.bmsiagvvqmtpsklemjm("Timing") && this.bfqvdxdgfqzmrutoxqa.bzasaihdbjxonxhsoky("Custom") && this.byytqmsjyvfhrypfytb.bmwcsftxhkayxvxszyk()
      );
      this.bngjnncnapziabgdyaa = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Chat Debug", "debug_hud", false), () -> this.bmsiagvvqmtpsklemjm("Diagnostics")
      );
      bfxqezogxjgsojjjzvw(this);
      btaomodwytqnozbssan.bkctflqpmnptkckehdv(this);
   }

   private <T extends com.bulletclient.client.module.setting.bssjifcbliuubueddkh> T benumylyzzmtucdkghr(T var1, BooleanSupplier var2) {
      return (T)(this.buglsnfvmvizvyupqlh ? this.bkctflqpmnptkckehdv((T)var1, var2) : var1);
   }

   private static synchronized void bfxqezogxjgsojjjzvw(bpzotoruksazpirqayu var0) {
      if (var0.buglsnfvmvizvyupqlh) {
         bigbordzpfiwwczcmcn = var0;
      } else {
         bwibtsktyobnkoamuhi = var0;
      }

      bqdthhucafeblsbxloq = bwibtsktyobnkoamuhi == null
         ? new bpzotoruksazpirqayu[]{bigbordzpfiwwczcmcn}
         : (bigbordzpfiwwczcmcn == null ? new bpzotoruksazpirqayu[]{bwibtsktyobnkoamuhi} : new bpzotoruksazpirqayu[]{bwibtsktyobnkoamuhi, bigbordzpfiwwczcmcn});
      if (bcjpkzbsnpqjwkuhxcm == null || !bcjpkzbsnpqjwkuhxcm.bxinoqzkznlxrsfwpll()) {
         bcjpkzbsnpqjwkuhxcm = var0.buglsnfvmvizvyupqlh && bwibtsktyobnkoamuhi != null ? bwibtsktyobnkoamuhi : var0;
      }
   }

   public static void biwcrmnbjavgtmkswoh() {
      for (bpzotoruksazpirqayu var3 : bqdthhucafeblsbxloq) {
         bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw var4 = var3.bzpztstyuvajibmpvsz;
         bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw var5 = var3.blcmgviorwfczoxhlgz();
         class_2535 var6 = var3.bxlmatrogqhhngijwkl.method_1562() == null ? null : var3.bxlmatrogqhhngijwkl.method_1562().method_48296();
         var3.bkctflqpmnptkckehdv(var5, var6);
         boolean var7 = var4 != null
            && (
               var4.actor() != var3.bxlmatrogqhhngijwkl.field_1724
                  || var4.world() != var3.bxlmatrogqhhngijwkl.field_1687
                  || var4.connection() != var6
                  || var5 != null && var4.epoch() != var5.epoch()
            );
         if (var7) {
            var3.bttdbmolmrzypkhophj = new bwtxdlnjqpwawhegmmd();
            var3.bzpztstyuvajibmpvsz = null;
            var3.bomooblbfbzgwnvqosx = false;
            var3.bodugzkevszqxdydqww = null;
            var3.brtkxmyiuixvxayfain = null;
            var3.bzcuxzbxrtqnqiaaxuy();
            var3.bfinvegnpxcymchwdfe();
            var3.bwzefemdquyjiilvedr();
         } else if (var5 != null) {
            var3.bdzzifkzehmkysnkruc();
         }
      }
   }

   private void bkctflqpmnptkckehdv(bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw var1, Object var2) {
      boolean var3 = var1 != null
         && var1.valid()
         && var1.connection() == var2
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && !this.bypothxftuinbqebmvp()
         && this.bxlmatrogqhhngijwkl.method_18506() == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && !this.bxlmatrogqhhngijwkl.method_1493()
         && this.blnkycjhotsdbmeggss();
      if (!var3 || !var1.same(this.botorqbzagxzripngmc)) {
         this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
         this.botorqbzagxzripngmc = var3 ? var1 : null;
      }
   }

   private boolean bptjsgwbzgjijqwdzwu() {
      for (bpzotoruksazpirqayu var4 : bqdthhucafeblsbxloq) {
         if (var4 != this && var4.bttdbmolmrzypkhophj.busy()) {
            return true;
         }
      }

      return false;
   }

   private boolean byyyytxqwqdsulftoqs() {
      bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw var1 = this.blcmgviorwfczoxhlgz();
      int var2 = this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.field_6012;

      for (bpzotoruksazpirqayu var6 : bqdthhucafeblsbxloq) {
         if (var6 != this) {
            bwtxdlnjqpwawhegmmd var7 = var6.bttdbmolmrzypkhophj;
            if (var7.busy() || !var7.benumylyzzmtucdkghr(var1, var2)) {
               return false;
            }
         }
      }

      return true;
   }

   private boolean bmsiagvvqmtpsklemjm(String var1) {
      return true;
   }

   private boolean bxrvlhdblkyivcucihw(String var1) {
      return true;
   }

   private bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv bklhalfijrbwsyykygq() {
      if (!this.bosboglebdlkoqeshkw.bmwcsftxhkayxvxszyk() || !this.bswgubffznlcdrwypdb.bzasaihdbjxonxhsoky("None")) {
         return bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv.DONT_WAIT;
      } else if (this.bxlmatrogqhhngijwkl.field_1724 == null) {
         return bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv.INHERIT;
      } else {
         class_1799 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
         String var2 = var1.method_31573(class_3489.field_42611)
            ? this.bvpcopgzpwkizuzvoas.bftnhtyrririhlmzfns()
            : (
               var1.method_31573(class_3489.field_42612)
                  ? this.btebahzrcpkgswprurq.bftnhtyrririhlmzfns()
                  : (var1.method_31574(class_1802.field_49814) ? this.byuamacprgsipuregxd.bftnhtyrririhlmzfns() : "Inherit")
            );
         return bvdixwcecgjwapagaoh.bybgkqyjmjokooclfrn(var2);
      }
   }

   private bpzotoruksazpirqayu.bsxubcxqdnuuobulofm bdfnjbzvbabjyfsolbg(class_1297 var1) {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
            && this.bxlmatrogqhhngijwkl.field_1687 != null
            && this.bxlmatrogqhhngijwkl.method_1562() != null
            && var1 != null
         ? new bpzotoruksazpirqayu.bsxubcxqdnuuobulofm(
            var1,
            this.bxlmatrogqhhngijwkl.field_1724,
            this.bxlmatrogqhhngijwkl.field_1687,
            this.bxlmatrogqhhngijwkl.method_1562().method_48296(),
            this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(),
            this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7972(),
            this.bklhalfijrbwsyykygq(),
            this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )
         : null;
   }

   private boolean bkctflqpmnptkckehdv(bpzotoruksazpirqayu.bsxubcxqdnuuobulofm var1) {
      return var1 != null
         && this.bxlmatrogqhhngijwkl.field_1724 == var1.actor()
         && this.bxlmatrogqhhngijwkl.field_1687 == var1.world()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.method_1562().method_48296() == var1.connection()
         && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() == var1.slot()
         && class_1799.method_7973(this.bxlmatrogqhhngijwkl.field_1724.method_6047(), var1.weapon())
         && this.bklhalfijrbwsyykygq() == var1.policy()
         && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.target().method_5628()) == var1.target();
   }

   private boolean benumylyzzmtucdkghr(bpzotoruksazpirqayu.bsxubcxqdnuuobulofm var1) {
      return this.bxlmatrogqhhngijwkl.field_1724 == null
         || bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv(var1.policy(), var1.tick(), this.bxlmatrogqhhngijwkl.field_1724.field_6012, 7);
   }

   private void bovapexocuscfleywbb() {
      if (this.bqomsjdirbaythhttrx != null
         && (
            !this.bieemftbmvlqfamqjkv()
               || !this.bkctflqpmnptkckehdv(this.bqomsjdirbaythhttrx)
               || this.bqomsjdirbaythhttrx.target() != this.bwnpoxctbnxgysbjrgb()
         )) {
         this.bqomsjdirbaythhttrx = null;
      }

      if (this.bviowqjsccdjawwvbvu != null && (!this.bkctflqpmnptkckehdv(this.bviowqjsccdjawwvbvu) || this.benumylyzzmtucdkghr(this.bviowqjsccdjawwvbvu))) {
         this.bviowqjsccdjawwvbvu = null;
      }

      if (this.btwidyfqzselxyxgtfn != null) {
         boolean var1 = this.bkctflqpmnptkckehdv(this.btwidyfqzselxyxgtfn) && !this.bieemftbmvlqfamqjkv();
         boolean var2 = var1 && this.benumylyzzmtucdkghr(this.btwidyfqzselxyxgtfn);
         if (!var1 || var2) {
            bpzotoruksazpirqayu.bsxubcxqdnuuobulofm var3 = var2 ? this.bdfnjbzvbabjyfsolbg(this.btwidyfqzselxyxgtfn.target()) : null;
            com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw var4 = com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw.bvoaxlyklarcevjsybq();
            if (var4 != null) {
               var4.benumylyzzmtucdkghr(this);
            }

            this.bwzefemdquyjiilvedr();
            this.bviowqjsccdjawwvbvu = var3;
            this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw var1, class_1297 var2) {
      if (var1 == null || !var1.blnkycjhotsdbmeggss()) {
         return false;
      } else if (this.bieemftbmvlqfamqjkv()) {
         return false;
      } else if (this.bviowqjsccdjawwvbvu != null && this.bviowqjsccdjawwvbvu.target() == var2 && this.bkctflqpmnptkckehdv(this.bviowqjsccdjawwvbvu)) {
         return false;
      } else {
         bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv var3 = this.bklhalfijrbwsyykygq();
         return bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv(
            var3, true, var3 == bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv.SMART_WAIT && var1.bfxqezogxjgsojjjzvw(var2, this)
         );
      }
   }

   public static boolean beheuaxlkpyhciqcmqx(class_1297 var0) {
      bpzotoruksazpirqayu var1 = bcjpkzbsnpqjwkuhxcm;
      if (var1 != null
         && var1.blnkycjhotsdbmeggss()
         && var1.bomooblbfbzgwnvqosx
         && var1.bxovbqeozhfmickfavd
         && var1.bdltgmfyskfnyggukfo == Thread.currentThread()
         && var1.bodugzkevszqxdydqww == var0
         && var1.bxlmatrogqhhngijwkl.field_1724 != null
         && var1.bxlmatrogqhhngijwkl.field_1687 != null
         && var1.bxlmatrogqhhngijwkl.method_1562() != null) {
         bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw var2 = var1.blcmgviorwfczoxhlgz();
         return var2 != null
            && var1.bunowbjfbjwwtlhzanj
               .benumylyzzmtucdkghr(
                  var1.bxlmatrogqhhngijwkl.field_1724,
                  var1.bxlmatrogqhhngijwkl.field_1687,
                  var1.bxlmatrogqhhngijwkl.method_1562().method_48296(),
                  var2.epoch(),
                  var1.bojuurxbfauyvrrurmu,
                  var0,
                  Thread.currentThread(),
                  byulykeufmoxkldhaiw.owner()
               );
      } else {
         return false;
      }
   }

   private boolean bieemftbmvlqfamqjkv() {
      if (this.bmncowyveyhbyskfzhc.bmwcsftxhkayxvxszyk()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
         && this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && this.bxlmatrogqhhngijwkl.field_1724.method_6058() == class_1268.field_5810
         && this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_31574(class_1802.field_8255)
         && class_1799.method_7973(this.bxlmatrogqhhngijwkl.field_1724.method_6030(), this.bxlmatrogqhhngijwkl.field_1724.method_6079())) {
         class_1799 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
         return var1.method_31573(class_3489.field_42611) || var1.method_31573(class_3489.field_42612) || var1.method_31574(class_1802.field_49814);
      } else {
         return false;
      }
   }

   private boolean bkctflqpmnptkckehdv(class_1297 var1, boolean var2, bpzotoruksazpirqayu.bgwhwihbukxgcmfkmlw var3) {
      if (!this.bomooblbfbzgwnvqosx
         || !this.bxovbqeozhfmickfavd
         || this.bdltgmfyskfnyggukfo != Thread.currentThread()
         || this.bodugzkevszqxdydqww != var1
         || !bwtxdlnjqpwawhegmmd.bygcbzhhqfasvdhrspw(this.bwzocjtvgziysgunwog, byulykeufmoxkldhaiw.owner())
         || this.bksnfhlgmeeedglocrw() != null
         || !this.bucesqkqtpivjgfahau(var1)
         || !this.bzkstwxwvmfnbzwwxya(var1)
         || !bzabxccfmtvhlygaguo(var1)
         || !this.bcowusaehrwlnnsyvyr(var1)
         || !this.bfxqezogxjgsojjjzvw(var1, 0)
         || !this.bnajuncdednwkyrwmey(var1)
         || !this.bztadlqujknlfqntywz(var1)
         || !bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
         || bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )) {
         return false;
      } else if (var3 != null) {
         return this.bkctflqpmnptkckehdv(var3, var1);
      } else if (var2) {
         return this.bympmmfejkiupmgcybq(var1);
      } else if (this.beloaqdwitadtrfxjvw() == var1) {
         return this.bqfdzjdbqrgtldncdbv(var1);
      } else {
         barmyywqevseuzkmjfd var4 = barmyywqevseuzkmjfd.btymdqxjkevqtrjoquf();
         return var4 != null && var4.bvvjsfohvxmiundfxqx(var1, this.bgpglwpfuqryfwhmwcz(var1));
      }
   }

   private boolean bztadlqujknlfqntywz(class_1297 var1) {
      if (!this.bieemftbmvlqfamqjkv()) {
         this.bqomsjdirbaythhttrx = null;
         return true;
      } else {
         com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw var2 = com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw.bvoaxlyklarcevjsybq();
         bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv var3 = this.bklhalfijrbwsyykygq();
         if (var2 == null || !var2.blnkycjhotsdbmeggss() || var3 == bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv.DONT_WAIT || var2.bxdqzobyltkxlokvcvp(var1)) {
            this.bqomsjdirbaythhttrx = null;
            return true;
         } else if (var3 == bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv.INHERIT) {
            return false;
         } else if (!var2.bfxqezogxjgsojjjzvw(var1, this)) {
            this.bqomsjdirbaythhttrx = null;
            return true;
         } else {
            if (this.bqomsjdirbaythhttrx == null || this.bqomsjdirbaythhttrx.target() != var1 || !this.bkctflqpmnptkckehdv(this.bqomsjdirbaythhttrx)) {
               this.bqomsjdirbaythhttrx = this.bdfnjbzvbabjyfsolbg(var1);
            }

            return this.bqomsjdirbaythhttrx != null && this.benumylyzzmtucdkghr(this.bqomsjdirbaythhttrx);
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(bpzotoruksazpirqayu.bqvfnbleutdmpguxhqn var1, boolean var2) {
      if (bixdjmcqmjqfaeqceiz.owned()) {
         return false;
      } else if (var1 != null
         && this.blnkycjhotsdbmeggss()
         && this.bmncowyveyhbyskfzhc.bmwcsftxhkayxvxszyk()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bxlmatrogqhhngijwkl.method_18854()
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
         && !this.bbrazjwzcniwuysuimq()
         && !this.bmsaahsbezanwrqkofp()
         && !this.bhczedlmkgkevqmefeu()
         && !this.baovtbzsecfmlrgrgcm()
         && !com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.bfjaiivbrgrehccgryb()) {
         bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw var3 = this.blcmgviorwfczoxhlgz();
         return this.bxlmatrogqhhngijwkl.field_1724 == var1.actor()
            && this.bxlmatrogqhhngijwkl.field_1687 == var1.world()
            && this.bxlmatrogqhhngijwkl.method_1562().method_48296() == var1.connection()
            && var3 != null
            && var3.epoch() == var1.epoch()
            && this.bojuurxbfauyvrrurmu == var1.generation()
            && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() == var1.slot()
            && class_1799.method_7973(this.bxlmatrogqhhngijwkl.field_1724.method_6047(), var1.weapon())
            && class_1799.method_7973(this.bxlmatrogqhhngijwkl.field_1724.method_6079(), var1.shield())
            && this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_31574(class_1802.field_8255)
            && var1.target().method_5805()
            && !var1.target().method_31481()
            && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.target().method_5628()) == var1.target()
            && this.bwnpoxctbnxgysbjrgb() == var1.target()
            && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == var1.rotationOwner()
            && !bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr()
            && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()
            && (!var2 || bwtxdlnjqpwawhegmmd.bygcbzhhqfasvdhrspw(var1.owner(), byulykeufmoxkldhaiw.owner()));
      } else {
         return false;
      }
   }

   private boolean benumylyzzmtucdkghr(class_1297 var1, boolean var2, bpzotoruksazpirqayu.bgwhwihbukxgcmfkmlw var3) {
      if (!this.bieemftbmvlqfamqjkv()) {
         return true;
      } else if (!this.bkctflqpmnptkckehdv(var1, var2, var3)) {
         return false;
      } else {
         bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw var4 = this.blcmgviorwfczoxhlgz();
         if (var4 == null) {
            return false;
         } else {
            bpzotoruksazpirqayu.bqvfnbleutdmpguxhqn var5 = new bpzotoruksazpirqayu.bqvfnbleutdmpguxhqn(
               var1,
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1687,
               this.bxlmatrogqhhngijwkl.method_1562().method_48296(),
               var4.epoch(),
               this.bojuurxbfauyvrrurmu,
               this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(),
               this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7972(),
               this.bxlmatrogqhhngijwkl.field_1724.method_6079().method_7972(),
               bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp(),
               byulykeufmoxkldhaiw.owner()
            );
            this.bxlmatrogqhhngijwkl.field_1761.method_2897(this.bxlmatrogqhhngijwkl.field_1724);
            if (this.bkctflqpmnptkckehdv(var5, true) && !this.bxlmatrogqhhngijwkl.field_1724.method_6115() && this.bkctflqpmnptkckehdv(var1, var2, var3)) {
               this.blgwfranzubwxppecdv = var5;
               this.btzhobfxxckzhridple.bhoxsfmfzgalrtsyaxx(this.bxlmatrogqhhngijwkl.field_1724.field_6012);
               return true;
            } else {
               this.bfinvegnpxcymchwdfe();
               return false;
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(bwtxdlnjqpwawhegmmd.bkctflqpmnptkckehdv var1) {
      if (this.blgwfranzubwxppecdv != null) {
         boolean var2 = var1.outcome() == bwtxdlnjqpwawhegmmd.benumylyzzmtucdkghr.ADMITTED
            && var1.mayCommit(this.blcmgviorwfczoxhlgz(), this.bojuurxbfauyvrrurmu);
         this.btzhobfxxckzhridple.bfohbwvyecykoggyrai(var2);
         if (!var2) {
            this.bfinvegnpxcymchwdfe();
         }
      }
   }

   private boolean bnklxchiuusglubicik() {
      if (this.blgwfranzubwxppecdv == null || !this.btzhobfxxckzhridple.active()) {
         this.bfinvegnpxcymchwdfe();
         return false;
      } else if (!this.bkctflqpmnptkckehdv(this.blgwfranzubwxppecdv, true)
         || this.btzhobfxxckzhridple.bbommqicrrgcgiwqodo(this.bxlmatrogqhhngijwkl.field_1724.field_6012)) {
         this.bfinvegnpxcymchwdfe();
         return false;
      } else if (this.bxlmatrogqhhngijwkl.field_1724.method_6115()) {
         this.bfinvegnpxcymchwdfe();
         return false;
      } else if (this.btzhobfxxckzhridple.bobwzwehhhdsnmvhjhg(this.bxlmatrogqhhngijwkl.field_1724.field_6012, this.bttdbmolmrzypkhophj.busy())
         && bbcajhubpjjjivgrnqs.bgrghgjujnnndswdext()
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )) {
         try {
            if (this.bkctflqpmnptkckehdv(this.blgwfranzubwxppecdv, true) && this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()) {
               this.bxlmatrogqhhngijwkl.field_1761.method_2919(this.bxlmatrogqhhngijwkl.field_1724, class_1268.field_5810);
            }
         } finally {
            this.bfinvegnpxcymchwdfe();
         }

         return true;
      } else {
         return true;
      }
   }

   private void bfinvegnpxcymchwdfe() {
      this.blgwfranzubwxppecdv = null;
      this.btzhobfxxckzhridple.bupjcdexpmkvgzzrtxp();
   }

   private String btlhcjzxdnbpwqbbdkr() {
      class_1799 var1 = this.bxlmatrogqhhngijwkl.field_1724 == null ? class_1799.field_8037 : this.bxlmatrogqhhngijwkl.field_1724.method_6047();
      bdtapkohozqndhtcbog.bkctflqpmnptkckehdv var2 = var1.method_31574(class_1802.field_49814)
         ? bdtapkohozqndhtcbog.bkctflqpmnptkckehdv.MACE
         : (
            var1.method_31573(class_3489.field_42612)
               ? bdtapkohozqndhtcbog.bkctflqpmnptkckehdv.AXE
               : (var1.method_31573(class_3489.field_42611) ? bdtapkohozqndhtcbog.bkctflqpmnptkckehdv.SWORD : bdtapkohozqndhtcbog.bkctflqpmnptkckehdv.OTHER)
         );
      return bdtapkohozqndhtcbog.bkctflqpmnptkckehdv(
         this.bosboglebdlkoqeshkw.bmwcsftxhkayxvxszyk(),
         this.bmwmpijfsidifmbjamg.bftnhtyrririhlmzfns(),
         var2,
         this.bfwcwudelfhlvtnwpyj.bftnhtyrririhlmzfns(),
         this.bzeuwloxykhywgwjdja.bftnhtyrririhlmzfns(),
         this.bufxybkfzscaklwieac.bftnhtyrririhlmzfns()
      );
   }

   private boolean bgdorralwgbdluuppim() {
      if (this.bxlmatrogqhhngijwkl.field_1724 == null || this.bwhbqelghtvtnujmslr()) {
         return false;
      } else {
         return this.binfjojtmhnjowfvwhw.bmwcsftxhkayxvxszyk()
            ? this.blldqicsngeyxbuesvv()
            : bdtapkohozqndhtcbog.benumylyzzmtucdkghr(
               this.btlhcjzxdnbpwqbbdkr(),
               this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434(),
               this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
            );
      }
   }

   private boolean blldqicsngeyxbuesvv() {
      int var1 = bdbvqfgrrnlykvtdejv.bxhvplmueeyximfgwwl(this.bhmzrzjjfjbaykivplo.bftnhtyrririhlmzfns().trim());
      if (var1 < 0) {
         return false;
      } else if (bdbvqfgrrnlykvtdejv.bjderaggywsykvvhajg(var1)) {
         int var2 = bdbvqfgrrnlykvtdejv.btwockaufchpbzjhfrp(var1);
         return GLFW.glfwGetMouseButton(this.bxlmatrogqhhngijwkl.method_22683().method_4490(), var2) == 1;
      } else {
         return class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), var1);
      }
   }

   private boolean bwhbqelghtvtnujmslr() {
      if (this.bpawchnhnvhxjyvpjvs.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1724.method_6115() && !this.bieemftbmvlqfamqjkv()) {
         class_1799 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_6030();
         if (this.braneewkckhymywdgcy.bzasaihdbjxonxhsoky("Allow Shielding")) {
            return !var1.method_31574(class_1802.field_8255);
         } else {
            return this.braneewkckhymywdgcy.bzasaihdbjxonxhsoky("Specific Items") ? bkctflqpmnptkckehdv(this.binkblbfluvredivucy, var1) : true;
         }
      } else {
         return false;
      }
   }

   private String byfbkffefszbolnfgdo(class_1297 var1) {
      if (this.bbmnnyciettonydedyd.bmwcsftxhkayxvxszyk()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && var1 instanceof class_1309 var2
         && bmxhdmsyyewusypwexs(var2)) {
         class_243 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_73189().method_1020(var2.method_73189()).method_18805(1.0, 0.0, 1.0).method_1029();
         class_243 var4 = class_243.method_1030(0.0F, var2.method_5791());
         if (var4.method_1026(var3) > 0.0) {
            return "Excluded: facing us with a shield";
         }
      }

      if (this.bwhlmqkjpgqacghpitd.bzasaihdbjxonxhsoky("Wait") && this.bxlmatrogqhhngijwkl.field_1724 != null && var1 instanceof class_1309 var14) {
         class_1799 var15 = var14.method_62821();
         boolean var16 = var15 != null;
         boolean var5 = !var16
            && com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.btaomodwytqnozbssan(var14).state()
               == bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.RECOVERED_READY;
         if (!var16 && !var5) {
            return null;
         } else {
            if (!var16) {
               var15 = var14.method_5998(var14.method_6058());
            }

            class_10707 var6 = (class_10707)var15.method_58694(class_9334.field_56396);
            if (var6 == null) {
               return null;
            } else {
               class_1282 var7 = var14.method_48923().method_48802(this.bxlmatrogqhhngijwkl.field_1724);
               boolean var8 = (Boolean)var6.comp_3637().map(var7::method_48789).orElse(false);
               class_243 var9 = this.bxlmatrogqhhngijwkl.field_1724.method_73189().method_1020(var14.method_73189());
               class_243 var10 = var14.method_5631(0.0F, var14.method_5791());
               double var11 = bdtapkohozqndhtcbog.btaomodwytqnozbssan(var9.field_1352, var9.field_1350, var10.field_1352, var10.field_1350);
               float var13 = var6.method_67202(var7, 1.0F, var11);
               return bdtapkohozqndhtcbog.bkctflqpmnptkckehdv(this.bwhlmqkjpgqacghpitd.bftnhtyrririhlmzfns(), var16 || var5, true, var8, var13)
                  ? "Waiting for shield opening"
                  : null;
            }
         }
      } else {
         return null;
      }
   }

   private static boolean bmxhdmsyyewusypwexs(class_1309 var0) {
      boolean var1 = var0.method_6047().method_31574(class_1802.field_8255);
      boolean var2 = var0.method_6079().method_31574(class_1802.field_8255);
      if (!var1 && !var2) {
         return false;
      } else if (var0.method_6039()) {
         return true;
      } else if (!var0.method_6115()) {
         return false;
      } else {
         class_1799 var3 = var0.method_6030();
         class_10707 var4 = (class_10707)var3.method_58694(class_9334.field_56396);
         return var4 != null && var3.method_7935(var0) - var0.method_6014() >= var4.method_67197()
            ? var3.method_31574(class_1802.field_8255) || (var0.method_6058() == class_1268.field_5808 ? var1 : var2)
            : false;
      }
   }

   private bwaomrzvmchinwelbft.bkctflqpmnptkckehdv bhlcbfgogttisosgulq() {
      return bwaomrzvmchinwelbft.bkctflqpmnptkckehdv(
         this.bfqvdxdgfqzmrutoxqa.bzasaihdbjxonxhsoky("Instant"),
         this.bbwbyxpmxqjhxduouvn.bgchnprwtirmjdwzuhn(),
         this.byytqmsjyvfhrypfytb.bmwcsftxhkayxvxszyk(),
         this.bfxdxwufpkksrgzsmhv.bgchnprwtirmjdwzuhn()
      );
   }

   public double bywufflmuwxxmkxldan() {
      if (this.btuxgawigjsnrjwakdj.bzasaihdbjxonxhsoky("Simulate")) {
         return this.bxlmatrogqhhngijwkl.field_1724 == null ? 3.0 : this.bxlmatrogqhhngijwkl.field_1724.method_55755();
      } else {
         return this.bxlmatrogqhhngijwkl.method_18854() ? this.bkctflqpmnptkckehdv(this.bzbvbvajjojxfhlmsrb) : this.bzbvbvajjojxfhlmsrb.bssqwvmfvyzmqkwuelc();
      }
   }

   public void bxncoqjatpdqxpxgouc(double var1) {
      if (Double.isFinite(var1)) {
         this.bzbvbvajjojxfhlmsrb.benumylyzzmtucdkghr(new JsonPrimitive(var1));
      }
   }

   public double buolvyqctzmwfhigmfj() {
      return bcfuqhvojngbaaesxre.byjelzpbojcrbjcccwc(
         this.bywufflmuwxxmkxldan(), this.bxlmatrogqhhngijwkl.field_1724 == null ? 3.0 : this.bxlmatrogqhhngijwkl.field_1724.method_55755(), 0.0
      );
   }

   private double bgpglwpfuqryfwhmwcz(class_1297 var1) {
      return bcfuqhvojngbaaesxre.byjelzpbojcrbjcccwc(this.buolvyqctzmwfhigmfj(), 3.0, this.bogltrkimytylbnqqve(var1));
   }

   public static bpzotoruksazpirqayu bnxrmoqujmckcqrgirl() {
      return bcjpkzbsnpqjwkuhxcm;
   }

   public boolean balpwbirdtcjsyomfzp(class_1297 var1) {
      return this.bjxdqckuiesknxsfats(var1)
         && (var1 == this.bxlmatrogqhhngijwkl.field_1692 || var1 == this.beloaqdwitadtrfxjvw())
         && this.bzkstwxwvmfnbzwwxya(var1)
         && this.bxlmatrogqhhngijwkl.field_1724.method_6057(var1)
         && bcfuqhvojngbaaesxre.bvophianfmxfommakaa(this.bvnzeoacxveukyzsydh(var1), this.bgpglwpfuqryfwhmwcz(var1));
   }

   public boolean bepdoysokkaokjgcnpg(class_1297 var1) {
      return this.bjxdqckuiesknxsfats(var1) && this.bzkstwxwvmfnbzwwxya(var1) && this.bxlmatrogqhhngijwkl.field_1724.method_6057(var1);
   }

   public void bhgyawpfqicykyedihl() {
      if (this.bxlmatrogqhhngijwkl.field_1755 == null) {
         this.bovvydzdrudebdcifwj();
      }
   }

   public static void bxpfzznfdvoekkbyhhs() {
      for (bpzotoruksazpirqayu var3 : bqdthhucafeblsbxloq) {
         if (var3.blnkycjhotsdbmeggss()
            && !var3.bzhftzykbzntixaoael.bmwcsftxhkayxvxszyk()
            && var3.bxlmatrogqhhngijwkl.field_1755 != null
            && !var3.bxlmatrogqhhngijwkl.method_1493()
            && var3.bxlmatrogqhhngijwkl.method_18506() == null) {
            com.bulletclient.client.module.bvvjsfohvxmiundfxqx var4 = briqjsvflebwnawlima.owner();
            if (var4 != null) {
               var3.bcyeaqzclempixplgps(var4.bbmhjtpwzmcvrguvfwy());
            } else {
               try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var5 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg(var3.bbmhjtpwzmcvrguvfwy())) {
                  var3.bovvydzdrudebdcifwj();
               }
            }
         }
      }
   }

   private void bovvydzdrudebdcifwj() {
      this.bsvqgjxahhsekrjhvze();
      if (this.bqpfbckzyvvhvphhoze()) {
         this.bdzzifkzehmkysnkruc();
      } else {
         this.bovapexocuscfleywbb();
         this.bbalqkzsoxwcmjhaynp = "";
         this.baruqwatbuqxjyurkrd = false;
         this.bqmrezalezvbsvtdgql = null;

         try {
            this.bdzzifkzehmkysnkruc();
            if (!this.bnklxchiuusglubicik()) {
               this.brifsejzijfvphmqmrw();
            }
         } finally {
            this.baruqwatbuqxjyurkrd = false;
            this.bqmrezalezvbsvtdgql = null;
            this.bdzzifkzehmkysnkruc();
            this.bpeufyekvnqkcgpmvlq();
            this.baridssymhbdhcodlif
               .bxdqzobyltkxlokvcvp(
                  this.bddtskrxdfnyxtnuzxh + " | Native: " + this.biaheggsomjbyjmyekd + this.bbalqkzsoxwcmjhaynp,
                  this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.field_6012
               );
            this.baridssymhbdhcodlif.bkctflqpmnptkckehdv(bfeoilrlzwqkzdutroi, System.nanoTime(), false);
            this.bbkndunrxgbvhsniccb();
         }
      }
   }

   public void bcyeaqzclempixplgps(String var1) {
      this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
      this.bfinvegnpxcymchwdfe();
      this.bsvqgjxahhsekrjhvze();
      this.bdzzifkzehmkysnkruc();
      this.bddtskrxdfnyxtnuzxh = "Paused: native action phase owned by " + var1;
      this.baridssymhbdhcodlif
         .bxdqzobyltkxlokvcvp(this.bddtskrxdfnyxtnuzxh, this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.field_6012);
      this.baridssymhbdhcodlif.bkctflqpmnptkckehdv(bfeoilrlzwqkzdutroi, System.nanoTime(), false);
      this.bbkndunrxgbvhsniccb();
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      this.bgatwbmvxecocnlgwed();
      this.bnqmigfmvvhqcdajlfe();
      if (!this.bqpfbckzyvvhvphhoze()) {
         if (this.blgwfranzubwxppecdv != null
            && (
               !this.bkctflqpmnptkckehdv(this.blgwfranzubwxppecdv, false)
                  || this.btzhobfxxckzhridple.bbommqicrrgcgiwqodo(this.bxlmatrogqhhngijwkl.field_1724.field_6012)
            )) {
            this.bfinvegnpxcymchwdfe();
         }

         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         class_1297 var2 = var1 == null ? null : var1.bclnnmbcbzmwjqosnrj();
         boolean var3 = var2 != null;
         if ((!this.bhczedlmkgkevqmefeu() || var3)
            && this.bzbysopmxjaggacdvwi.bmwcsftxhkayxvxszyk()
            && this.bylqppvrivjcegolaag(var3) == null
            && !this.boulvkgndwoncbxgemx()
            && !this.bttdbmolmrzypkhophj.busy()
            && !this.bptjsgwbzgjijqwdzwu()
            && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()) {
            btaomodwytqnozbssan var4 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
            if (!bmwraxgyuiwnbsjnghv.bkctflqpmnptkckehdv(
               bdouxrpiozhfqfxdiem.bilhuhlpvucukmbxdgr(), var4 != null, var4 == this, var4 == null ? 0 : var4.bpgdohrmawfvejvhjpy(), this.bpgdohrmawfvejvhjpy()
            )) {
               this.bzcuxzbxrtqnqiaaxuy();
            } else {
               class_243 var5 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F);
               class_243 var6 = var3 ? null : this.brdmrfeixepxqautxdi(var5);
               class_1297 var7 = var3 ? null : this.btynytynuekzdyrekfv();
               if (var7 != null && !this.bkctflqpmnptkckehdv(var7, false, var6)) {
                  this.bzcuxzbxrtqnqiaaxuy();
               } else {
                  class_1297 var8 = var7 != null
                     ? var7
                     : (
                        this.butvfcicrikvcxglaxm.bmwcsftxhkayxvxszyk() && this.bkctflqpmnptkckehdv(this.balpspaazajqmivvnfg.target(), false, var6)
                           ? this.balpspaazajqmivvnfg.target()
                           : null
                     );
                  class_1297 var9 = var3 ? var2 : (var7 != null ? var7 : (var8 != null && this.bcychykbhkvhpabaqdh(var8) ? var8 : null));
                  if (var3 && !this.benumylyzzmtucdkghr(var9, true)) {
                     this.bzcuxzbxrtqnqiaaxuy();
                  } else {
                     if (var9 == null) {
                        double var10 = Double.POSITIVE_INFINITY;
                        boolean var12 = false;
                        boolean var13 = false;
                        class_238 var14 = this.bxlmatrogqhhngijwkl.field_1724.method_5829();
                        if (var6 != null) {
                           var14 = var14.method_18804(var6.method_1020(var5));
                        }

                        for (class_1297 var16 : this.bxlmatrogqhhngijwkl
                           .field_1687
                           .method_8333(this.bxlmatrogqhhngijwkl.field_1724, var14.method_1014(this.buolvyqctzmwfhigmfj() + 1.0), this::bzkstwxwvmfnbzwwxya)) {
                           if (this.bkctflqpmnptkckehdv(var16, false, var6)) {
                              class_243 var17 = var16.method_5829().method_1005().method_1020(this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F));
                              double var18 = Math.toDegrees(Math.atan2(var17.field_1350, var17.field_1352)) - 90.0;
                              double var20 = -Math.toDegrees(Math.atan2(var17.field_1351, Math.hypot(var17.field_1352, var17.field_1350)));
                              double var22 = bmwraxgyuiwnbsjnghv.bgqurtxjxahwllrsdlj(this.physicalYaw(), this.bxlvoogdfotthcfybyp(), var18, var20);
                              boolean var24 = this.bcychykbhkvhpabaqdh(var16);
                              boolean var25 = !var24 && this.bfxqezogxjgsojjjzvw(var16, var6);
                              if (var9 == null
                                 || (
                                    var24 != var12
                                       ? var24
                                       : (
                                          var25 != var13
                                             ? var25
                                             : bmwraxgyuiwnbsjnghv.bkctflqpmnptkckehdv(var12, var10, var9.method_5628(), var24, var22, var16.method_5628())
                                       )
                                 )) {
                                 var9 = var16;
                                 var10 = var22;
                                 var12 = var24;
                                 var13 = var25;
                              }
                           }
                        }

                        if (bfnsuzvcsbyccduijpu.bkctflqpmnptkckehdv(
                           this.butvfcicrikvcxglaxm.bmwcsftxhkayxvxszyk(),
                           var8 != null,
                           var8 == null ? -1 : (this.bcychykbhkvhpabaqdh(var8) ? 0 : (this.bfxqezogxjgsojjjzvw(var8, var6) ? 1 : 2)),
                           var12 ? 0 : (var13 ? 1 : 2)
                        )) {
                           var9 = var8;
                        }
                     }

                     if (var9 == null) {
                        this.bzcuxzbxrtqnqiaaxuy();
                     } else {
                        if (var9 != this.balpspaazajqmivvnfg.target() || !this.balpspaazajqmivvnfg.active()) {
                           this.biexhtqdppmmuglsmfq.bobwzwehhhdsnmvhjhg();
                        }

                        bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var26 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
                        if (var26 == null
                           || var26.player() != this.bxlmatrogqhhngijwkl.field_1724
                           || var26.level() != this.bxlmatrogqhhngijwkl.field_1687
                           || var26.connection() != this.bxlmatrogqhhngijwkl.method_1562().method_48296()) {
                           this.bzcuxzbxrtqnqiaaxuy();
                        } else if (var9 == this.balpspaazajqmivvnfg.target() && this.bcychykbhkvhpabaqdh(var9) && this.bqfdzjdbqrgtldncdbv(var9)) {
                           this.biexhtqdppmmuglsmfq.bobwzwehhhdsnmvhjhg();
                           this.balpspaazajqmivvnfg.benumylyzzmtucdkghr(var9, var26.yaw(), var26.pitch());
                        } else {
                           double var11 = bmwraxgyuiwnbsjnghv.bibtpzeosqcslbgzcnv(this.bgpglwpfuqryfwhmwcz(var9));
                           bhlyshbexvcyigjdcjy.bfxqezogxjgsojjjzvw var27 = this.bfxqezogxjgsojjjzvw(var9, var6)
                              ? bhlyshbexvcyigjdcjy.bkctflqpmnptkckehdv(
                                 var9.method_5829(),
                                 var6,
                                 this.bgpglwpfuqryfwhmwcz(var9),
                                 bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq(),
                                 var26.yaw(),
                                 var26.pitch(),
                                 this.physicalYaw(),
                                 this.bxlvoogdfotthcfybyp(),
                                 this.bvkfekabifnlijfvcbm.bhjfvyxsgudcgswdbor()
                              )
                              : null;
                           if (var27 == null) {
                              var27 = this.bcychykbhkvhpabaqdh(var9)
                                 ? bhlyshbexvcyigjdcjy.benumylyzzmtucdkghr(
                                    var9.method_5829(),
                                    this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F),
                                    var9.method_23320(),
                                    this.bxlmatrogqhhngijwkl.field_1724.field_6012,
                                    var9.method_5628(),
                                    this.bgpglwpfuqryfwhmwcz(var9),
                                    bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq(),
                                    var26.yaw(),
                                    var26.pitch(),
                                    this.physicalYaw(),
                                    this.bxlvoogdfotthcfybyp()
                                 )
                                 : bhlyshbexvcyigjdcjy.bkctflqpmnptkckehdv(
                                    var9.method_5829(),
                                    this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F),
                                    var11,
                                    bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq(),
                                    var26.yaw(),
                                    var26.pitch()
                                 );
                           }

                           if (var27 == null) {
                              this.bzcuxzbxrtqnqiaaxuy();
                           } else {
                              bqyxddazzmwxujpdztu.benumylyzzmtucdkghr var28 = this.biexhtqdppmmuglsmfq
                                 .bkctflqpmnptkckehdv(
                                    var26.yaw(),
                                    var26.pitch(),
                                    var27.yaw(),
                                    var27.pitch(),
                                    this.bcivmtxhdxrghensimt.bhjfvyxsgudcgswdbor(),
                                    this.bbmdylmsjaqwhtrenso.bhjfvyxsgudcgswdbor(),
                                    bdouxrpiozhfqfxdiem.bkyvbvsrcgqutuatnyq(),
                                    this.bucltkmycddczzbzyhh.bftnhtyrririhlmzfns()
                                 );
                              this.balpspaazajqmivvnfg.benumylyzzmtucdkghr(var9, (float)var28.yaw(), (float)var28.pitch());
                           }
                        }
                     }
                  }
               }
            }
         } else {
            this.bzcuxzbxrtqnqiaaxuy();
         }
      }
   }

   private boolean bcychykbhkvhpabaqdh(class_1297 var1) {
      double var2 = this.bgpglwpfuqryfwhmwcz(var1);
      return bcfuqhvojngbaaesxre.bvophianfmxfommakaa(this.bvnzeoacxveukyzsydh(var1), var2)
         && bcfuqhvojngbaaesxre.bvophianfmxfommakaa(this.bhobugchdsaaunxcako(var1), var2);
   }

   private double bhobugchdsaaunxcako(class_1297 var1) {
      class_243 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F);
      class_238 var3 = var1.method_5829();
      return var2.method_1022(
         new class_243(
            Math.max(var3.field_1323, Math.min(var2.field_1352, var3.field_1320)),
            Math.max(var3.field_1322, Math.min(var2.field_1351, var3.field_1325)),
            Math.max(var3.field_1321, Math.min(var2.field_1350, var3.field_1324))
         )
      );
   }

   private float physicalYaw() {
      return beysvrqjyqeyqylkdbq.yaw();
   }

   private float bxlvoogdfotthcfybyp() {
      return beysvrqjyqeyqylkdbq.pitch();
   }

   private boolean bduerghvnfxovuowvek(class_1297 var1) {
      class_243 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F);
      class_243 var3 = var1.method_5829().method_1005();
      beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var4 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
      return bscesnbzsvqjaftmpal.bkctflqpmnptkckehdv(
         var4.yaw(),
         var4.pitch(),
         var2.field_1352,
         var2.field_1351,
         var2.field_1350,
         var3.field_1352,
         var3.field_1351,
         var3.field_1350,
         this.bvkfekabifnlijfvcbm.bhjfvyxsgudcgswdbor()
      );
   }

   private boolean bxwubizsxerxvvgyccx(class_1297 var1) {
      return this.bkctflqpmnptkckehdv(var1, false, null);
   }

   private boolean benumylyzzmtucdkghr(class_1297 var1, boolean var2) {
      return this.bkctflqpmnptkckehdv(var1, var2, null);
   }

   private boolean bkctflqpmnptkckehdv(class_1297 var1, boolean var2, class_243 var3) {
      if (var1 == null) {
         return false;
      } else {
         double var4 = var2 ? this.bgpglwpfuqryfwhmwcz(var1) : bmwraxgyuiwnbsjnghv.bibtpzeosqcslbgzcnv(this.bgpglwpfuqryfwhmwcz(var1));
         if (this.bzkstwxwvmfnbzwwxya(var1)
            && !var1.method_31481()
            && var1.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
            && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.method_5628()) == var1
            && (var2 || this.bvvjsfohvxmiundfxqx(var1, var3))) {
            return bcfuqhvojngbaaesxre.bvophianfmxfommakaa(this.bvnzeoacxveukyzsydh(var1), var4)
                     && bcfuqhvojngbaaesxre.bvophianfmxfommakaa(this.bhobugchdsaaunxcako(var1), var4)
                  || !var2 && this.bfxqezogxjgsojjjzvw(var1, var3)
               ? this.bduerghvnfxovuowvek(var1) && this.bxlmatrogqhhngijwkl.field_1724.method_6057(var1)
               : false;
         } else {
            return false;
         }
      }
   }

   private class_243 brdmrfeixepxqautxdi(class_243 var1) {
      return bijbulkryqytymwnzzg.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl, var1);
   }

   private boolean bfxqezogxjgsojjjzvw(class_1297 var1, class_243 var2) {
      return bijbulkryqytymwnzzg.benumylyzzmtucdkghr(var1, var2, this.bgpglwpfuqryfwhmwcz(var1));
   }

   private void bzcuxzbxrtqnqiaaxuy() {
      this.balpspaazajqmivvnfg.bupjcdexpmkvgzzrtxp();
      this.biexhtqdppmmuglsmfq.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public boolean bfnsuzvcsbyccduijpu() {
      return bixdjmcqmjqfaeqceiz.owned()
         ? false
         : this.bzbysopmxjaggacdvwi.bmwcsftxhkayxvxszyk()
            && this.blnkycjhotsdbmeggss()
            && this.balpspaazajqmivvnfg.active()
            && !this.boulvkgndwoncbxgemx()
            && !this.bwhbqelghtvtnujmslr()
            && (!this.bvenrgkfybnkbgeovdx.bmwcsftxhkayxvxszyk() || !this.bxlmatrogqhhngijwkl.field_1761.method_2923())
            && this.bgdorralwgbdluuppim();
   }

   @Override
   public float bijbulkryqytymwnzzg() {
      return this.balpspaazajqmivvnfg.yaw();
   }

   @Override
   public float bbrhegaptrijiyhlren() {
      return this.balpspaazajqmivvnfg.pitch();
   }

   @Override
   public boolean boywyniczxrvimydlrx() {
      return true;
   }

   @Override
   public int bpgdohrmawfvejvhjpy() {
      return 1;
   }

   public class_1297 beloaqdwitadtrfxjvw() {
      btaomodwytqnozbssan var1 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
      if (var1 == this && this.bfnsuzvcsbyccduijpu()) {
         return this.balpspaazajqmivvnfg.target();
      } else if (var1 instanceof bmxhdmsyyewusypwexs var4) {
         return var4.bdjcnpfhswrxpzaoxmo();
      } else if (var1 instanceof com.bulletclient.client.module.modules.combat.benumylyzzmtucdkghr var3) {
         return var3.beloaqdwitadtrfxjvw();
      } else {
         return var1 instanceof com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv var2 ? var2.bdjcnpfhswrxpzaoxmo() : null;
      }
   }

   public boolean bcelhfldkdfsqcoxrsm(class_1297 var1) {
      return this.blnkycjhotsdbmeggss() && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this && this.bqfdzjdbqrgtldncdbv(var1);
   }

   public boolean bxgooclidzwohpzvqfu(class_1297 var1) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var2 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      boolean var3 = var2 != null && var2.bclnnmbcbzmwjqosnrj() == var1;
      return this.blnkycjhotsdbmeggss() && this.bfxqezogxjgsojjjzvw(var1, var3);
   }

   public boolean bmvlfcyjcrtiihjzwwk() {
      return this.blnkycjhotsdbmeggss()
         && this.bzbysopmxjaggacdvwi.bmwcsftxhkayxvxszyk()
         && this.bylqppvrivjcegolaag(true) == null
         && this.bgdorralwgbdluuppim();
   }

   private boolean bqfdzjdbqrgtldncdbv(class_1297 var1) {
      return this.bfxqezogxjgsojjjzvw(var1, false);
   }

   private boolean bfxqezogxjgsojjjzvw(class_1297 var1, boolean var2) {
      if (var1 == null
         || var1 != this.beloaqdwitadtrfxjvw()
         || !this.bzkstwxwvmfnbzwwxya(var1)
         || !var2 && !this.bucesqkqtpivjgfahau(var1)
         || !this.bxlmatrogqhhngijwkl.field_1724.method_6057(var1)) {
         return false;
      } else if (!this.bcowusaehrwlnnsyvyr(var1)) {
         return false;
      } else if (!this.bduerghvnfxovuowvek(var1)) {
         return false;
      } else {
         bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var3 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
         beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var4 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
         return bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
               var3,
               this.bxlmatrogqhhngijwkl.method_1562().method_48296(),
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1687,
               this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
               this.bxlmatrogqhhngijwkl.field_1724.method_23318(),
               this.bxlmatrogqhhngijwkl.field_1724.method_23321(),
               this.bxlmatrogqhhngijwkl.field_1724.method_5751()
            )
            && bscesnbzsvqjaftmpal.bhchzcpptyvoksmewkr(var4.yaw(), var4.pitch(), var3.yaw(), var3.pitch(), this.bvkfekabifnlijfvcbm.bhjfvyxsgudcgswdbor())
            && bhlykzwhukwxffliqda.benumylyzzmtucdkghr(var1, var3.yaw(), var3.pitch(), this.bgpglwpfuqryfwhmwcz(var1));
      }
   }

   private boolean bcowusaehrwlnnsyvyr(class_1297 var1) {
      return !(
         bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() instanceof com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv var3
            && var3.bdjcnpfhswrxpzaoxmo() == var1
            && (this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434() || var3.bzjtgsqmhfsoakmwffy(var1))
      );
   }

   private bpzotoruksazpirqayu.bvvjsfohvxmiundfxqx bcebykedvxwksxbvczp(class_1297 var1) {
      btaomodwytqnozbssan var2 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
      class_634 var3 = this.bxlmatrogqhhngijwkl.method_1562();
      return var2 instanceof com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv var4
            && var1 != null
            && var4.bdjcnpfhswrxpzaoxmo() == var1
            && var3 != null
         ? new bpzotoruksazpirqayu.bvvjsfohvxmiundfxqx(
            var1, this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var3.method_48296(), this.bojuurxbfauyvrrurmu
         )
         : null;
   }

   private boolean bkctflqpmnptkckehdv(bpzotoruksazpirqayu.bvvjsfohvxmiundfxqx var1, class_1297 var2) {
      class_634 var3 = this.bxlmatrogqhhngijwkl.method_1562();
      return var1 != null
         && var1.target() == var2
         && var1.actor() == this.bxlmatrogqhhngijwkl.field_1724
         && var1.world() == this.bxlmatrogqhhngijwkl.field_1687
         && var3 != null
         && var1.connection() == var3.method_48296()
         && var1.activation() == this.bojuurxbfauyvrrurmu;
   }

   private void bkctflqpmnptkckehdv(class_1297 var1, bpzotoruksazpirqayu.bvvjsfohvxmiundfxqx var2) {
      this.blsmxadaqskanbkvfif = var1;
      this.btwidyfqzselxyxgtfn = this.bdfnjbzvbabjyfsolbg(var1);
      this.bxwglmrrticahbsyjda = var2;
   }

   private void bwzefemdquyjiilvedr() {
      this.blsmxadaqskanbkvfif = null;
      this.btwidyfqzselxyxgtfn = null;
      this.bxwglmrrticahbsyjda = null;
   }

   public static boolean bzabxccfmtvhlygaguo(class_1297 var0) {
      bpzotoruksazpirqayu var1 = bcjpkzbsnpqjwkuhxcm;
      if (var1 == null) {
         return true;
      } else {
         for (bpzotoruksazpirqayu.bfxqezogxjgsojjjzvw var3 : var1.bjwwrcrkvntbnfqxjwq) {
            if (var3.armed() && var3.thread() == Thread.currentThread() && bwtxdlnjqpwawhegmmd.bygcbzhhqfasvdhrspw(var3.owner(), byulykeufmoxkldhaiw.owner())) {
               if (var1.bgdorralwgbdluuppim() && var1.byfbkffefszbolnfgdo(var0) == null) {
                  com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv var4 = com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv.bfcdnmjvbnbkzilyjxm();
                  if (var4 != null && var4.bzjtgsqmhfsoakmwffy(var0)) {
                     return false;
                  }

                  if (var3.request() == null
                     || var1.bkctflqpmnptkckehdv(var3.request(), var0)
                        && (!var3.deferred() || var3.request() == var1.bxwglmrrticahbsyjda && var0 == var1.blsmxadaqskanbkvfif)
                        && !var1.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()) {
                     continue;
                  }

                  return false;
               }

               return false;
            }
         }

         return true;
      }
   }

   private void brifsejzijfvphmqmrw() {
      String var1 = this.bkicxhicjpqbhoxdrxf();
      if (var1 != null) {
         if (!this.bkbpqntxdpwqeeamyio(var1)) {
            this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
         }

         com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw var27 = com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw.bvoaxlyklarcevjsybq();
         if (var27 != null && this.blsmxadaqskanbkvfif != null) {
            var27.benumylyzzmtucdkghr(this);
         }

         this.bwzefemdquyjiilvedr();
         this.bddtskrxdfnyxtnuzxh = var1;
      } else {
         com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw var2 = com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw.bvoaxlyklarcevjsybq();
         boolean var3 = var2 != null && var2.bkctflqpmnptkckehdv(this);
         if (!var3) {
            if (this.blsmxadaqskanbkvfif != null) {
               this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
            }

            this.bwzefemdquyjiilvedr();
         }

         barmyywqevseuzkmjfd var4 = barmyywqevseuzkmjfd.btymdqxjkevqtrjoquf();
         class_1297 var5 = var4 == null ? null : var4.bstjnesibdytmyqvbvf();
         boolean var6 = false;
         if (var5 == null && !this.boulvkgndwoncbxgemx()) {
            var5 = this.bzmpzmxqjvibwrtdjuw();
            var6 = var5 != null;
         }

         boolean var7 = false;
         if (var5 == null && !this.boulvkgndwoncbxgemx()) {
            var5 = this.beloaqdwitadtrfxjvw();
            var7 = var5 != null;
         }

         if (var3 || var5 != null || this.boulvkgndwoncbxgemx()) {
            this.buuuwxrkhcvqfgqfdsm(var3 ? this.blsmxadaqskanbkvfif : (var5 != null ? var5 : this.bxlmatrogqhhngijwkl.field_1692));
         }

         if (var3) {
            this.bvvjsfohvxmiundfxqx(this.blsmxadaqskanbkvfif, this.bixdjmcqmjqfaeqceiz(this.blsmxadaqskanbkvfif));
            this.bddtskrxdfnyxtnuzxh = "Waiting for critical hit: " + this.bnrixwrapfitbahpkvn(this.blsmxadaqskanbkvfif);
         } else {
            if ((var5 != null || this.boulvkgndwoncbxgemx())
               && var2 != null
               && var2.blnkycjhotsdbmeggss()
               && this.bklhalfijrbwsyykygq() != bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv.DONT_WAIT
               && (var5 != null || this.bxlmatrogqhhngijwkl.field_1765 != null && this.bxlmatrogqhhngijwkl.field_1765.method_17783() == class_240.field_1331)
               && this.bzkstwxwvmfnbzwwxya(var5 != null ? var5 : this.bxlmatrogqhhngijwkl.field_1692)) {
               var2.benumylyzzmtucdkghr(var5 != null ? var5 : this.bxlmatrogqhhngijwkl.field_1692, this);
            }

            btaomodwytqnozbssan var8 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
            if (!this.boulvkgndwoncbxgemx() || !this.bohsiphwieilwmkdmyu()) {
               if (var8 != null && var5 == null) {
                  this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
                  this.bddtskrxdfnyxtnuzxh = "Blocked: competing rotation controller ("
                     + (var8 instanceof com.bulletclient.client.module.bvvjsfohvxmiundfxqx var28 ? var28.bbmhjtpwzmcvrguvfwy() : "unknown")
                     + "; no confirmed target)";
               } else if (this.boulvkgndwoncbxgemx()) {
                  this.brsebncddcrwucluazt();
               } else {
                  bpzotoruksazpirqayu.bgwhwihbukxgcmfkmlw var9 = var5 == null ? this.bxjtyxdcnwcamizzgls() : null;
                  if (var5 != null || var9 != null && this.bkctflqpmnptkckehdv(var9)) {
                     class_239 var10 = var9 == null ? this.bxlmatrogqhhngijwkl.field_1765 : var9.hit();
                     class_1297 var11 = var5 != null ? var5 : (class_1297)var9.proof().target();
                     if (var5 == null) {
                        this.baruqwatbuqxjyurkrd = true;
                        this.bqmrezalezvbsvtdgql = var11;
                        this.buuuwxrkhcvqfgqfdsm(var11);
                        this.benumylyzzmtucdkghr(var9);
                        if (var2 != null && var2.blnkycjhotsdbmeggss() && this.bzkstwxwvmfnbzwwxya(var11)) {
                           var2.benumylyzzmtucdkghr(var11, this);
                        }
                     }

                     if (!this.bucesqkqtpivjgfahau(var11)) {
                        this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
                        this.bddtskrxdfnyxtnuzxh = "Blocked: held item filter";
                     } else if (var5 != null || var10 != null && var10.method_17783() == class_240.field_1331) {
                        class_1297 var12 = var11;
                        String var13 = this.bwtmjyoodldjlwlvais(var11);
                        if (var13 == null && (var9 != null || this.bxlmatrogqhhngijwkl.field_1724.method_6057(var11))) {
                           double var14 = this.bgpglwpfuqryfwhmwcz(var11);
                           if (!bcfuqhvojngbaaesxre.bvophianfmxfommakaa(this.bvnzeoacxveukyzsydh(var11), var14)) {
                              this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
                              this.bddtskrxdfnyxtnuzxh = "Target out of range";
                           } else if (var9 != null && !var9.proof().nativePointInRange()) {
                              this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
                              this.bddtskrxdfnyxtnuzxh = "Held: native contact is outside current weapon range (forecast only)";
                           } else if (var9 != null && !this.bkctflqpmnptkckehdv(var9, var11)) {
                              this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
                              this.bddtskrxdfnyxtnuzxh = "Held: native contact point exceeds configured range or context changed";
                           } else if (bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
                              this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
                           )) {
                              this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
                              this.bddtskrxdfnyxtnuzxh = "Attack already sent";
                           } else if (var7
                              && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this
                              && this.bunsbqrjerpffpbsjyq(var11)
                              && com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()) {
                              this.bddtskrxdfnyxtnuzxh = "Waiting for ordered silent combat handoff";
                           } else if (var7 && !this.bqfdzjdbqrgtldncdbv(var11)) {
                              this.bddtskrxdfnyxtnuzxh = "Held: awaiting silent native aim dispatch";
                           } else {
                              this.bvvjsfohvxmiundfxqx(var11, this.bfxqezogxjgsojjjzvw(var11, 0));
                              bpzotoruksazpirqayu.bvvjsfohvxmiundfxqx var16 = this.bcebykedvxwksxbvczp(var11);
                              if (this.bkctflqpmnptkckehdv(var2, var11) && var2.bfxqezogxjgsojjjzvw(var11, this) && var2.bkctflqpmnptkckehdv(var11, this)) {
                                 this.bkctflqpmnptkckehdv(var11, var16);
                                 com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw.bsxbmuiesuzzynliroy();
                                 this.bddtskrxdfnyxtnuzxh = "Waiting for critical hit";
                              } else if (!this.bfxqezogxjgsojjjzvw(var11, 0)) {
                                 this.bddtskrxdfnyxtnuzxh = this.bckkgzckssokflycpoy(var11);
                              } else if (!this.bnajuncdednwkyrwmey(var11)) {
                                 this.bddtskrxdfnyxtnuzxh = "Waiting for attack timing";
                              } else if (var5 == null
                                 || (
                                    var7
                                       ? this.bqfdzjdbqrgtldncdbv(var11)
                                       : (var6 ? this.bympmmfejkiupmgcybq(var11) : var4.bvvjsfohvxmiundfxqx(var11, this.bgpglwpfuqryfwhmwcz(var11)))
                                 )) {
                                 if (!this.bztadlqujknlfqntywz(var11)) {
                                    this.bddtskrxdfnyxtnuzxh = "Holding shield: waiting for configured critical opportunity";
                                 } else {
                                    if (var9 != null && this.bkbpqntxdpwqeeamyio(null)) {
                                       if (com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()) {
                                          this.bddtskrxdfnyxtnuzxh = "Waiting for ordered native combat handoff";
                                          return;
                                       }

                                       var1 = this.bkicxhicjpqbhoxdrxf();
                                       if (var1 != null) {
                                          this.bddtskrxdfnyxtnuzxh = var1;
                                          return;
                                       }

                                       var9 = this.bxjtyxdcnwcamizzgls();
                                       if (var9 == null || var9.proof().target() != var11 || !this.bkctflqpmnptkckehdv(var9, var11)) {
                                          this.bddtskrxdfnyxtnuzxh = "Held: current native contact changed after queue handoff";
                                          return;
                                       }
                                    }

                                    com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var17 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
                                    boolean var18 = var7
                                       && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this
                                       && this.bfnsuzvcsbyccduijpu()
                                       && var11 == this.balpspaazajqmivvnfg.target();
                                    boolean var19 = !var6
                                       && (
                                          var9 != null && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null && !bdouxrpiozhfqfxdiem.bmriehnbbztlerikfyq()
                                             || var18
                                       )
                                       && !this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31574(class_1802.field_49814)
                                       && this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_58694(class_9334.field_63631) == null
                                       && (var17 == null || !var17.bbctmugrvnvtazigpzn())
                                       && (var2 == null || !var2.bkctflqpmnptkckehdv(this))
                                       && !this.bkctflqpmnptkckehdv(var2, var11);

                                    try (com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw var20 = var19
                                          ? com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.boltgrtfmhydqwfvunm()
                                          : null) {
                                       label338:
                                       if (var20 != null) {
                                          if (!var20.ready()) {
                                             this.bddtskrxdfnyxtnuzxh = "Waiting for ordered native combat handoff";
                                             return;
                                          }

                                          var1 = this.bkicxhicjpqbhoxdrxf();
                                          if (var1 != null) {
                                             this.bddtskrxdfnyxtnuzxh = var1;
                                             return;
                                          }

                                          if (this.bvvjsfohvxmiundfxqx(var12, 0) && this.bnajuncdednwkyrwmey(var12) && this.bztadlqujknlfqntywz(var12)) {
                                             if (var18) {
                                                if (bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this
                                                   && this.bfnsuzvcsbyccduijpu()
                                                   && var12 == this.balpspaazajqmivvnfg.target()
                                                   && this.bqfdzjdbqrgtldncdbv(var12)) {
                                                   break label338;
                                                }

                                                this.bddtskrxdfnyxtnuzxh = "Held: awaiting silent native aim dispatch";
                                                return;
                                             }

                                             var9 = this.bxjtyxdcnwcamizzgls();
                                             if (var9 != null && var9.proof().target() == var12 && this.bkctflqpmnptkckehdv(var9, var12)) {
                                                break label338;
                                             }

                                             this.bddtskrxdfnyxtnuzxh = "Held: current native contact changed after queue handoff";
                                             return;
                                          }

                                          this.bddtskrxdfnyxtnuzxh = "Held: native attack readiness changed during queue handoff";
                                          return;
                                       }

                                       if (!this.bfxqezogxjgsojjjzvw(var12, var6, var9)) {
                                          this.bddtskrxdfnyxtnuzxh = "Held: native attack cancelled or no owned packet observed";
                                          return;
                                       }

                                       this.bddtskrxdfnyxtnuzxh = this.bttdbmolmrzypkhophj.bbwfveiccignqpgaccn()
                                          ? "Waiting for exact native packet admission"
                                          : "Native action generated";
                                    }
                                 }
                              } else {
                                 this.bddtskrxdfnyxtnuzxh = "Held: awaiting aim dispatch";
                              }
                           }
                        } else {
                           this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
                           this.bddtskrxdfnyxtnuzxh = var13 != null ? var13 : "Blocked: no line of sight";
                        }
                     } else {
                        this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
                        this.bddtskrxdfnyxtnuzxh = "No entity in current native weapon contact";
                     }
                  } else {
                     this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
                     this.bddtskrxdfnyxtnuzxh = "Held: current native contact context changed";
                  }
               }
            }
         }
      }
   }

   private boolean bkbpqntxdpwqeeamyio(String var1) {
      if ((var1 == null || "Blocked: waiting for native attack phase".equals(var1))
         && com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
         && this.bxlmatrogqhhngijwkl.method_18854()
         && this.bksnfhlgmeeedglocrw() == null) {
         if (bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this && this.bfnsuzvcsbyccduijpu()) {
            return this.bunsbqrjerpffpbsjyq(this.balpspaazajqmivvnfg.target());
         } else {
            class_746 var2 = this.bxlmatrogqhhngijwkl.field_1724;
            com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var3 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
            if (bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null
               && !bdouxrpiozhfqfxdiem.bmriehnbbztlerikfyq()
               && !var2.method_6047().method_31574(class_1802.field_49814)
               && var2.method_6047().method_58694(class_9334.field_63631) == null
               && (var3 == null || !var3.bbctmugrvnvtazigpzn())
               && this.bttdbmolmrzypkhophj.benumylyzzmtucdkghr(this.blcmgviorwfczoxhlgz(), var2.field_6012)
               && this.byyyytxqwqdsulftoqs()) {
               bpzotoruksazpirqayu.bgwhwihbukxgcmfkmlw var4 = this.bxjtyxdcnwcamizzgls();
               if (var4 != null
                  && var4.proof().target() instanceof class_1297 var5
                  && this.bwtmjyoodldjlwlvais(var5) == null
                  && this.bucesqkqtpivjgfahau(var5)
                  && var4.proof().nativePointInRange()
                  && this.bkctflqpmnptkckehdv(var4, var5)
                  && bcfuqhvojngbaaesxre.bvophianfmxfommakaa(this.bvnzeoacxveukyzsydh(var5), this.bgpglwpfuqryfwhmwcz(var5))
                  && bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var2, var2.method_6047()).method_76735(var2, bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var5), 0.0)) {
                  com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw var7 = com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw.bvoaxlyklarcevjsybq();
                  if ((var7 == null || !var7.bkctflqpmnptkckehdv(this))
                     && !this.bkctflqpmnptkckehdv(var7, var5)
                     && this.bvvjsfohvxmiundfxqx(var5, 0)
                     && this.bztadlqujknlfqntywz(var5)
                     && this.byfbkffefszbolnfgdo(var5) == null
                     && this.bapaeqawaqkrfczvifo(var5)
                     && this.bcowusaehrwlnnsyvyr(var5)
                     && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(var2, this.bxlmatrogqhhngijwkl.field_1687, var2.field_6012)) {
                     this.bvvjsfohvxmiundfxqx(var5, true);
                     if (!this.bkctflqpmnptkckehdv(var4)) {
                        return false;
                     } else {
                        if (this.bnajuncdednwkyrwmey(var5)) {
                           com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bdczushvavjjdrchmom();
                        }

                        return true;
                     }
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
      } else {
         return false;
      }
   }

   private boolean bunsbqrjerpffpbsjyq(class_1297 var1) {
      if (this.bxlmatrogqhhngijwkl.method_18854()
         && com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
         && this.bksnfhlgmeeedglocrw() == null
         && !this.bttdbmolmrzypkhophj.busy()
         && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this
         && this.bfnsuzvcsbyccduijpu()
         && !bdouxrpiozhfqfxdiem.bqsabigczruudfkyggs()
         && var1 != null
         && var1 == this.balpspaazajqmivvnfg.target()) {
         class_746 var2 = this.bxlmatrogqhhngijwkl.field_1724;
         bmvzrzkeketbzabjbig.benumylyzzmtucdkghr var3 = this.brjupmtfpudffstwklw();
         class_1799 var4 = var2.method_6047().method_7972();
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var5 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw var6 = com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw.bvoaxlyklarcevjsybq();
         if (var3 != null
            && this.bwtmjyoodldjlwlvais(var1) == null
            && this.bucesqkqtpivjgfahau(var1)
            && !var4.method_31574(class_1802.field_49814)
            && var4.method_58694(class_9334.field_63631) == null
            && (var5 == null || !var5.bbctmugrvnvtazigpzn())
            && (var6 == null || !var6.bkctflqpmnptkckehdv(this))
            && !this.bkctflqpmnptkckehdv(var6, var1)
            && this.bttdbmolmrzypkhophj.benumylyzzmtucdkghr(this.blcmgviorwfczoxhlgz(), var2.field_6012)
            && this.byyyytxqwqdsulftoqs()
            && this.bvvjsfohvxmiundfxqx(var1, 0)
            && this.bztadlqujknlfqntywz(var1)
            && this.byfbkffefszbolnfgdo(var1) == null
            && this.bapaeqawaqkrfczvifo(var1)
            && this.bcowusaehrwlnnsyvyr(var1)
            && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(var2, this.bxlmatrogqhhngijwkl.field_1687, var2.field_6012)
            && this.bcychykbhkvhpabaqdh(var1)
            && this.bduerghvnfxovuowvek(var1)
            && var2.method_6057(var1)
            && bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var2, var4).method_76735(var2, bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var1), 0.0)) {
            float var7 = this.balpspaazajqmivvnfg.yaw();
            float var8 = this.balpspaazajqmivvnfg.pitch();
            beysvrqjyqeyqylkdbq.benumylyzzmtucdkghr var9 = beysvrqjyqeyqylkdbq.bmawvqpwdozbvrnreai();
            if (bscesnbzsvqjaftmpal.bhchzcpptyvoksmewkr(var9.yaw(), var9.pitch(), var7, var8, this.bvkfekabifnlijfvcbm.bhjfvyxsgudcgswdbor())
               && bhlykzwhukwxffliqda.bfxqezogxjgsojjjzvw(var1, var7, var8, this.bgpglwpfuqryfwhmwcz(var1))) {
               this.bvvjsfohvxmiundfxqx(var1, true);
               if (bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this
                  && this.bfnsuzvcsbyccduijpu()
                  && var1 == this.balpspaazajqmivvnfg.target()
                  && Float.compare(var7, this.balpspaazajqmivvnfg.yaw()) == 0
                  && Float.compare(var8, this.balpspaazajqmivvnfg.pitch()) == 0
                  && bmvzrzkeketbzabjbig.bkctflqpmnptkckehdv(var3, this.brjupmtfpudffstwklw(), class_1799.method_7973(var4, var2.method_6047()))) {
                  if (this.bnajuncdednwkyrwmey(var1)) {
                     com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bdczushvavjjdrchmom();
                  }

                  return true;
               } else {
                  return false;
               }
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

   private boolean boulvkgndwoncbxgemx() {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31573(class_3489.field_63257)
         && this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_58694(class_9334.field_63631) != null;
   }

   private bmvzrzkeketbzabjbig.benumylyzzmtucdkghr brjupmtfpudffstwklw() {
      class_746 var1 = this.bxlmatrogqhhngijwkl.field_1724;
      class_634 var2 = this.bxlmatrogqhhngijwkl.method_1562();
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var3 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
      return var1 != null && this.bxlmatrogqhhngijwkl.field_1687 != null && var2 != null && var3 != null && var3.connection() == var2.method_48296()
         ? new bmvzrzkeketbzabjbig.benumylyzzmtucdkghr(
            var1,
            this.bxlmatrogqhhngijwkl.field_1687,
            var3.connection(),
            var3.epoch(),
            var3.generatedSequence(),
            var3.admittedAttackSerial(),
            var1.field_6012,
            var1.method_31548().method_67532(),
            var1.method_6047().method_7909(),
            var1.method_23317(),
            var1.method_23318(),
            var1.method_23321(),
            var1.method_5751(),
            var1.method_36454(),
            var1.method_36455(),
            var1.method_5791()
         )
         : null;
   }

   private bpzotoruksazpirqayu.bgwhwihbukxgcmfkmlw bxjtyxdcnwcamizzgls() {
      class_746 var1 = this.bxlmatrogqhhngijwkl.field_1724;
      bmvzrzkeketbzabjbig.benumylyzzmtucdkghr var2 = this.brjupmtfpudffstwklw();
      if (this.bxlmatrogqhhngijwkl.method_18854()
         && var1 != null
         && var2 != null
         && var2.player() == var1
         && bmvzrzkeketbzabjbig.bkctflqpmnptkckehdv(var2, var2, true)) {
         class_1799 var3 = var1.method_6047().method_7972();
         class_12392 var4 = bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var1, var3);

         class_239 var5;
         class_1297 var6;
         class_238 var7;
         try (bhapaoucoksdlnuxexu var8 = bhapaoucoksdlnuxexu.bqzfakbbmxmobqdhbtk()) {
            var5 = var1.method_76762(1.0F, var1);
            var6 = var5 instanceof class_3966 var9 ? var9.method_17782() : null;
            var7 = var6 == null ? null : var6.method_5829();
         }

         double var13 = var5 == null ? Double.NaN : var5.method_17784().method_1022(var1.method_33571());
         boolean var10 = var6 != null && var4.method_76736(var1, var5.method_17784());
         return new bpzotoruksazpirqayu.bgwhwihbukxgcmfkmlw(
            new bmvzrzkeketbzabjbig.bkctflqpmnptkckehdv(var2, var6, var7, var13, var10), var3, var5, (double)(var4.method_76739(var1) + var4.comp_5262())
         );
      } else {
         return null;
      }
   }

   private boolean bkctflqpmnptkckehdv(bpzotoruksazpirqayu.bgwhwihbukxgcmfkmlw var1) {
      return var1 != null
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null
         && !bdouxrpiozhfqfxdiem.bmriehnbbztlerikfyq()
         && bmvzrzkeketbzabjbig.bkctflqpmnptkckehdv(
            var1.proof().stamp(), this.brjupmtfpudffstwklw(), class_1799.method_7973(var1.stack(), this.bxlmatrogqhhngijwkl.field_1724.method_6047())
         );
   }

   private boolean bkctflqpmnptkckehdv(bpzotoruksazpirqayu.bgwhwihbukxgcmfkmlw var1, class_1297 var2) {
      if (this.bkctflqpmnptkckehdv(var1)
         && var2 != null
         && !var2.method_31481()
         && var2.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
         && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var2.method_5628()) == var2) {
         boolean var4;
         try (bhapaoucoksdlnuxexu var3 = bhapaoucoksdlnuxexu.bqzfakbbmxmobqdhbtk()) {
            var4 = bmvzrzkeketbzabjbig.bkctflqpmnptkckehdv(
                  var1.proof(),
                  this.brjupmtfpudffstwklw(),
                  var2,
                  var2.method_5829(),
                  class_1799.method_7973(var1.stack(), this.bxlmatrogqhhngijwkl.field_1724.method_6047()),
                  this.bgpglwpfuqryfwhmwcz(var2)
               )
               && bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_6047())
                  .method_76736(this.bxlmatrogqhhngijwkl.field_1724, var1.hit().method_17784());
         }

         return var4;
      } else {
         return false;
      }
   }

   private void benumylyzzmtucdkghr(bpzotoruksazpirqayu.bgwhwihbukxgcmfkmlw var1) {
      class_1297 var2 = this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var3 ? var3.method_17782() : null;
      class_1297 var9 = (class_1297)var1.proof().target();
      String var10 = this.bxlmatrogqhhngijwkl.field_1765 == null ? "none" : this.bxlmatrogqhhngijwkl.field_1765.method_17783().toString();
      String var5 = var1.hit() == null ? "none" : var1.hit().method_17783().toString();
      double var6 = this.bxlmatrogqhhngijwkl.field_1724.method_18798().field_1351;
      if (!(var6 > -0.5) || var2 != var9 || !var10.equals(var5)) {
         class_243 var8 = this.bxlmatrogqhhngijwkl.field_1724.method_33571();
         this.bbalqkzsoxwcmjhaynp = String.format(
            Locale.ROOT,
            " | Contact cached=%s/%d pick=%d current=%s/%d point=%.3f nativeOk=%s cap=%.2f/native=%.2f weapon=%s slot=%d chargeGate=%.3f chargeHalf=%.3f eye=%.2f,%.2f,%.2f vy=%.2f knownDot=%.2f head=%.1f,%.1f body=%.1f",
            var10,
            var2 == null ? -1 : var2.method_5628(),
            this.bxlmatrogqhhngijwkl.field_1692 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1692.method_5628(),
            var5,
            var9 == null ? -1 : var9.method_5628(),
            var1.proof().pointDistance(),
            var1.proof().nativePointInRange(),
            var9 == null ? this.buolvyqctzmwfhigmfj() : this.bgpglwpfuqryfwhmwcz(var9),
            var1.nativeMax(),
            this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909(),
            this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(),
            this.bxlmatrogqhhngijwkl.field_1724.method_7261(0.0F - this.bnnvtkkpgrwsqxyoqjp()),
            this.bxlmatrogqhhngijwkl.field_1724.method_7261(0.5F),
            var8.field_1352,
            var8.field_1351,
            var8.field_1350,
            var6,
            this.bxlmatrogqhhngijwkl.field_1724.method_60478().method_1026(this.bxlmatrogqhhngijwkl.field_1724.method_75117()),
            this.bxlmatrogqhhngijwkl.field_1724.method_5791(),
            this.bxlmatrogqhhngijwkl.field_1724.method_36455(),
            this.bxlmatrogqhhngijwkl.field_1724.method_36454()
         );
      }
   }

   private void brsebncddcrwucluazt() {
      if (!bhlbjwbsffigvldrbic.bqhcxaslpblamfqumtx(this.bxpynumiwmylfrvckww.bftnhtyrririhlmzfns())) {
         this.bddtskrxdfnyxtnuzxh = "Blocked: held item filter";
      } else {
         bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv var1 = bcelrbgusqneyedjyxk.bgwhwihbukxgcmfkmlw(this::bzkstwxwvmfnbzwwxya);
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var2 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         if (var1 == null) {
            this.bddtskrxdfnyxtnuzxh = "No permitted native piercing contact";
         } else {
            double var3 = var2 == null ? 0.0 : var2.bhlnjkjecynkkuuajfo(var1.target());
            boolean var5 = var3 > 0.0;
            if (!bhlbjwbsffigvldrbic.bkctflqpmnptkckehdv(
               var1.distance(),
               this.bywufflmuwxxmkxldan(),
               var5,
               var1.bmkjojrxqfjodecysbm(),
               var5 ? Math.min(var1.bpeyalvsrmqboupfsby(), var3) : var1.bpeyalvsrmqboupfsby()
            )) {
               this.bddtskrxdfnyxtnuzxh = "Native spear contact outside configured range";
            } else {
               boolean var6 = bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv(var1);
               boolean var7 = var6 && this.bvvjsfohvxmiundfxqx(var1.target(), 0);
               this.bvvjsfohvxmiundfxqx(var1.target(), var7);
               if (!var6) {
                  this.bddtskrxdfnyxtnuzxh = "Waiting for actual selected spear minimum charge/ray";
               } else if (!var7) {
                  this.bddtskrxdfnyxtnuzxh = this.bckkgzckssokflycpoy(var1.target());
               } else if (!this.bnajuncdednwkyrwmey(var1.target())) {
                  this.bddtskrxdfnyxtnuzxh = "Waiting for attack timing";
               } else {
                  this.bpsbszsfilaibrjmqxe(var1.target());
               }
            }
         }
      }
   }

   private boolean bohsiphwieilwmkdmyu() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      if (var1 == null || !var1.bkrodexqtfkvzxafeen()) {
         return false;
      } else if (!bhlbjwbsffigvldrbic.brietsrkfcnhivepayz(this.bxpynumiwmylfrvckww.bftnhtyrririhlmzfns())) {
         this.bddtskrxdfnyxtnuzxh = "Held: Spear Reach item filter blocks the swap; no spear jab";
         return true;
      } else {
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr var2 = var1.bkctflqpmnptkckehdv(
            this::bzkstwxwvmfnbzwwxya, this::bzmjafghqhyoewxwcdt
         );
         if (var2 == null) {
            this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
            this.bddtskrxdfnyxtnuzxh = "Held: no ready Spear Reach sword or mace contact; no spear jab";
            return true;
         } else {
            class_1799 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var2.slot());
            if (bhlbjwbsffigvldrbic.bfxqezogxjgsojjjzvw(
                  this.bxpynumiwmylfrvckww.bftnhtyrririhlmzfns(), var3.method_31573(class_3489.field_42611), var3.method_31574(class_1802.field_49814)
               )
               && this.byjelzpbojcrbjcccwc(var3)) {
               String var4 = this.byfbkffefszbolnfgdo(var2.target());
               if (var4 != null) {
                  this.bddtskrxdfnyxtnuzxh = var4;
                  return true;
               } else if (!this.benumylyzzmtucdkghr(var2.target(), var3)) {
                  this.bddtskrxdfnyxtnuzxh = "Waiting for damage weapon attack timing";
                  return true;
               } else if (!this.bzmjafghqhyoewxwcdt(var3)) {
                  this.bddtskrxdfnyxtnuzxh = "Waiting for damage weapon cooldown";
                  return true;
               } else if (!var1.bkctflqpmnptkckehdv(var2, this::bzkstwxwvmfnbzwwxya)) {
                  this.bddtskrxdfnyxtnuzxh = "Held: spear target, weapon or native action boundary changed";
                  return true;
               } else {
                  this.bskzrjfcvtzugwlbewp(var2.target());
                  return true;
               }
            } else {
               this.bddtskrxdfnyxtnuzxh = "Held: Spear Reach damage weapon profile or input blocks the swap";
               return true;
            }
         }
      }
   }

   private boolean bzmjafghqhyoewxwcdt(class_1799 var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null
         && var1 != null
         && !var1.method_7960()
         && bhlbjwbsffigvldrbic.bfxqezogxjgsojjjzvw(
            this.bxpynumiwmylfrvckww.bftnhtyrririhlmzfns(), var1.method_31573(class_3489.field_42611), var1.method_31574(class_1802.field_49814)
         )
         && this.byjelzpbojcrbjcccwc(var1)) {
         int var2 = ((LivingEntityAccessor)this.bxlmatrogqhhngijwkl.field_1724).bullet$getAttackStrengthTicker();
         int var3 = Math.max(
            this.bwkhepgiusreffeicdh.bgchnprwtirmjdwzuhn(), var1.method_31574(class_1802.field_49814) ? this.bmroazzggrhixifmgft.bgchnprwtirmjdwzuhn() : 0
         );
         float var4 = this.bxlmatrogqhhngijwkl.field_1724.method_7279();
         float var5 = bwhuwxwhsasuqeukpdj.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, var1);
         float var6 = (Float)var1.method_58695(class_9334.field_63635, 0.0F);
         if (!bmuyqnbkrmiyvevygup.bfxqezogxjgsojjjzvw(var2, var4, var6) || !bmuyqnbkrmiyvevygup.bfxqezogxjgsojjjzvw(var2, var5, var6)) {
            return false;
         } else if (bmuyqnbkrmiyvevygup.bhxqotgssmnhsolyerz(var2 - var3, var4) && bmuyqnbkrmiyvevygup.bhxqotgssmnhsolyerz(var2 - var3, var5)) {
            return true;
         } else {
            com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var7 = com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh.bjxjvvxrqxexzuzjucd();
            return var3 == 0
               && var7 != null
               && var7.blnkycjhotsdbmeggss()
               && !var7.bpxpyaaxhsgcpnceswg()
               && this.bszckwcugsbsuzhekpq(var1)
               && this.brqbgwbitbzowdfvjsi.bkctflqpmnptkckehdv(this.bnqmigfmvvhqcdajlfe());
         }
      } else {
         return false;
      }
   }

   private boolean bszckwcugsbsuzhekpq(class_1799 var1) {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && var1 != null
         && var1.method_31574(class_1802.field_49814)
         && !this.bxlmatrogqhhngijwkl.field_1724.method_24828()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6128()
         && this.bxlmatrogqhhngijwkl.field_1724.field_6017 > 1.5
         && bznjkhxptcwqfojfnmk.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724.field_6017, this.bxlmatrogqhhngijwkl.field_1724.method_6128(), 0) > 0.0;
   }

   private bqphhqtohbryyowmcak.bkctflqpmnptkckehdv bnqmigfmvvhqcdajlfe() {
      return this.brqbgwbitbzowdfvjsi
         .bkctflqpmnptkckehdv(
            this.bxlmatrogqhhngijwkl.field_1724,
            this.bxlmatrogqhhngijwkl.field_1687,
            this.bxlmatrogqhhngijwkl.method_1562() == null ? null : this.bxlmatrogqhhngijwkl.method_1562().method_48296(),
            this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1724.method_24828(),
            this.bxlmatrogqhhngijwkl.field_1724 == null ? Double.NaN : this.bxlmatrogqhhngijwkl.field_1724.field_6017
         );
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void bskzrjfcvtzugwlbewp(class_1297 var1) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var2 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      if (this.bkctflqpmnptkckehdv(var1, this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909())
         && this.bcrjzecsrhrdfmjliwi(var1)
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )
         && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
         && var2 != null
         && var2.brjmflnnuwtobramjjj(var1)
         && !this.bxlmatrogqhhngijwkl.field_1724.method_75202(this.bxlmatrogqhhngijwkl.field_1724.method_6047(), 0)) {
         int var3 = this.bkctflqpmnptkckehdv(false, var1);
         boolean var4 = false;

         boolean var5;
         try {
            if (this.bomooblbfbzgwnvqosx) {
               this.brtkxmyiuixvxayfain = this.bszckwcugsbsuzhekpq(this.bxlmatrogqhhngijwkl.field_1724.method_6047())
                  ? new bpzotoruksazpirqayu.bvgzgwrclrwtmyyzdmz(this.bnqmigfmvvhqcdajlfe(), var1, this.bzpztstyuvajibmpvsz, this.bojuurxbfauyvrrurmu)
                  : null;
               ((MinecraftAttackInvoker)this.bxlmatrogqhhngijwkl).bullet$invokeStartAttack();
               var4 = true;
            } else if (var2 != null) {
               var2.boqnikmeyawofemsnxu();
            }
         } finally {
            var5 = this.bbcnwnsagshdshpfueg(var3);
         }

         this.bzmjafghqhyoewxwcdt(var4 && var5_2 != false);
         this.bddtskrxdfnyxtnuzxh = this.bttdbmolmrzypkhophj.bbwfveiccignqpgaccn()
            ? "Waiting for exact native reach-swap ATTACK admission"
            : (this.bttdbmolmrzypkhophj.brciwjpkokinnvlqgkr() ? "Native spear-to-weapon action generated" : "Held: reach swap rejected/cancelled");
      } else {
         if (var2 != null) {
            var2.boqnikmeyawofemsnxu();
         }

         this.bddtskrxdfnyxtnuzxh = "Held: actual weapon charge or native action budget";
      }
   }

   private boolean benumylyzzmtucdkghr(class_1297 var1, class_1799 var2) {
      bwaomrzvmchinwelbft.bkctflqpmnptkckehdv var3 = this.bhlcbfgogttisosgulq();
      this.btlqeovodnojolrsvmm
         .bkctflqpmnptkckehdv(
            var1,
            var2.method_7909(),
            this.bxlmatrogqhhngijwkl.field_1724.field_6012,
            true,
            var3.randomized(),
            var3.delayTicks(),
            var3.variationTicks(),
            this.bsfkbbqiiuxyyvmwmaw
         );
      return this.btlqeovodnojolrsvmm
            .bkctflqpmnptkckehdv(
               var1, var2.method_7909(), this.bxlmatrogqhhngijwkl.field_1724.field_6012, var3.randomized(), var3.delayTicks(), var3.variationTicks()
            )
         && this.btlqeovodnojolrsvmm
            .benumylyzzmtucdkghr(
               var1,
               var2.method_7909(),
               this.bbrqivxabtsiwxjfajz.bzasaihdbjxonxhsoky("Randomize"),
               this.bzptkfjwafhpisbyfys.bhjfvyxsgudcgswdbor(),
               this.bgzwpwimxusuvmjovjd.bhjfvyxsgudcgswdbor(),
               System.nanoTime(),
               this.bsfkbbqiiuxyyvmwmaw
            );
   }

   private boolean byjelzpbojcrbjcccwc(class_1799 var1) {
      bdtapkohozqndhtcbog.bkctflqpmnptkckehdv var2 = var1.method_31574(class_1802.field_49814)
         ? bdtapkohozqndhtcbog.bkctflqpmnptkckehdv.MACE
         : bdtapkohozqndhtcbog.bkctflqpmnptkckehdv.SWORD;
      String var3 = bdtapkohozqndhtcbog.bkctflqpmnptkckehdv(
         this.bosboglebdlkoqeshkw.bmwcsftxhkayxvxszyk(),
         this.bmwmpijfsidifmbjamg.bftnhtyrririhlmzfns(),
         var2,
         this.bfwcwudelfhlvtnwpyj.bftnhtyrririhlmzfns(),
         this.bzeuwloxykhywgwjdja.bftnhtyrririhlmzfns(),
         this.bufxybkfzscaklwieac.bftnhtyrririhlmzfns()
      );
      return bdtapkohozqndhtcbog.bfxqezogxjgsojjjzvw(
         var3,
         this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434(),
         this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434(),
         this.bpawchnhnvhxjyvpjvs.bmwcsftxhkayxvxszyk(),
         this.bxlmatrogqhhngijwkl.field_1724.method_6115() && !this.bieemftbmvlqfamqjkv()
      );
   }

   private boolean bcfsoxsfpdjoiipgiyi() {
      return com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz.bsgjhcgcrotdlheiueq()
         || this.boulvkgndwoncbxgemx() && (this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434() || this.bxlmatrogqhhngijwkl.field_1724.method_6115());
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void bpsbszsfilaibrjmqxe(class_1297 var1) {
      if (this.bkctflqpmnptkckehdv(var1, this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909())
         && this.bcrjzecsrhrdfmjliwi(var1)
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )
         && bcelrbgusqneyedjyxk.bucoluonrhhcgfjnzzy(this.bxlmatrogqhhngijwkl.field_1724)) {
         int var2 = this.bkctflqpmnptkckehdv(false, var1);
         boolean var3 = false;

         boolean var4;
         try {
            if (this.bomooblbfbzgwnvqosx) {
               ((MinecraftAttackInvoker)this.bxlmatrogqhhngijwkl).bullet$invokeStartAttack();
               var3 = true;
            }
         } finally {
            var4 = this.bbcnwnsagshdshpfueg(var2);
         }

         this.bzmjafghqhyoewxwcdt(var3 && var4_2 != false);
         this.bddtskrxdfnyxtnuzxh = this.bttdbmolmrzypkhophj.bbwfveiccignqpgaccn()
            ? "Waiting for exact native STAB admission"
            : (this.bttdbmolmrzypkhophj.brciwjpkokinnvlqgkr() ? "Native spear action generated" : "Held: native spear rejected/cancelled");
      } else {
         this.bddtskrxdfnyxtnuzxh = "Held: actual spear charge or current attack budget";
      }
   }

   private boolean belcsrcukharqegblub() {
      return this.bfxqezogxjgsojjjzvw(this.blsmxadaqskanbkvfif != null ? this.blsmxadaqskanbkvfif : this.bxlmatrogqhhngijwkl.field_1692, 0);
   }

   private boolean bfxqezogxjgsojjjzvw(class_1297 var1, int var2) {
      if (var2 <= 0 && !this.bcrjzecsrhrdfmjliwi(var1)) {
         return false;
      } else {
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var3 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         return this.bvvjsfohvxmiundfxqx(var1, var2) || var2 == 0 && var3 != null && var3.brdmrfeixepxqautxdi(var1);
      }
   }

   private static bcbazzibbyehjggodax.bfxqezogxjgsojjjzvw bapdfkjhvuxglpzjdfj() {
      return new bcbazzibbyehjggodax.bfxqezogxjgsojjjzvw(Double.NaN, 0.0, false);
   }

   private void bgatwbmvxecocnlgwed() {
      class_634 var1 = this.bxlmatrogqhhngijwkl.method_1562();
      class_746 var2 = this.bxlmatrogqhhngijwkl.field_1724;
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var3 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
      if (var2 != null
         && var1 != null
         && var3 != null
         && var3.player() == var2
         && var3.level() == this.bxlmatrogqhhngijwkl.field_1687
         && var3.connection() == var1.method_48296()) {
         if (this.bmlfladadtawunakcbe == null
            || this.bmlfladadtawunakcbe.player() != var3.player()
            || this.bmlfladadtawunakcbe.level() != var3.level()
            || this.bmlfladadtawunakcbe.connection() != var3.connection()) {
            this.bgkljgjwmgpxdesxvvf = bapdfkjhvuxglpzjdfj();
         }

         boolean var4 = ((LocalPlayerSentStateAccessor)var2).bullet$getLastOnGround();
         if (var3 != this.bmlfladadtawunakcbe || this.bgkljgjwmgpxdesxvvf.onGround() != var4) {
            this.bgkljgjwmgpxdesxvvf = bcbazzibbyehjggodax.bkctflqpmnptkckehdv(this.bgkljgjwmgpxdesxvvf, var3.y(), var4, var2.method_5799());
         }

         this.bmlfladadtawunakcbe = var3;
      } else {
         this.bmlfladadtawunakcbe = null;
         this.bgkljgjwmgpxdesxvvf = bapdfkjhvuxglpzjdfj();
      }
   }

   private bcbazzibbyehjggodax.bgwhwihbukxgcmfkmlw bjsceqmzflobbzujxir() {
      class_746 var1 = this.bxlmatrogqhhngijwkl.field_1724;
      if (!var1.method_31549().field_7479 && !var1.method_6059(class_1294.field_5902) && !var1.method_6059(class_1294.field_5906)) {
         class_238 var2 = var1.method_5829();

         for (class_2338 var4 : class_2338.method_10097(
            class_2338.method_49637(var2.field_1323, var2.field_1322, var2.field_1321),
            class_2338.method_49637(var2.field_1320, var2.field_1325, var2.field_1324)
         )) {
            class_2680 var5 = this.bxlmatrogqhhngijwkl.field_1687.method_8320(var4);
            if (var5.method_27852(class_2246.field_10343) || var5.method_27852(class_2246.field_27879) || var5.method_27852(class_2246.field_16999)) {
               return new bcbazzibbyehjggodax.bgwhwihbukxgcmfkmlw(false, false, false, true);
            }
         }

         return new bcbazzibbyehjggodax.bgwhwihbukxgcmfkmlw(false, false, false, false);
      } else {
         return new bcbazzibbyehjggodax.bgwhwihbukxgcmfkmlw(
            var1.method_31549().field_7479, var1.method_6059(class_1294.field_5902), var1.method_6059(class_1294.field_5906), false
         );
      }
   }

   private boolean bcrjzecsrhrdfmjliwi(class_1297 var1) {
      if (!this.bswgubffznlcdrwypdb.bzasaihdbjxonxhsoky("None")
         && (!this.boiusdzaueuqbbvxnxx.bmwcsftxhkayxvxszyk() || !this.bswgubffznlcdrwypdb.bzasaihdbjxonxhsoky("Prioritize Crits"))) {
         class_746 var2 = this.bxlmatrogqhhngijwkl.field_1724;
         if (!this.bxlmatrogqhhngijwkl.method_18854() || var2 == null || this.bxlmatrogqhhngijwkl.field_1687 == null || var1 == null) {
            return false;
         } else if (!(var1 instanceof class_1309)) {
            return this.bswgubffznlcdrwypdb.bzasaihdbjxonxhsoky("Prioritize Crits");
         } else {
            this.bgatwbmvxecocnlgwed();
            LocalPlayerSentStateAccessor var3 = (LocalPlayerSentStateAccessor)var2;
            bcbazzibbyehjggodax.bkctflqpmnptkckehdv var4 = new bcbazzibbyehjggodax.bkctflqpmnptkckehdv(
               var2.method_6101(), var2.method_5799(), var2.method_74025(), var2.method_5765(), true, var2.method_5624() || var3.bullet$getWasSprinting()
            );
            bcbazzibbyehjggodax.bvvjsfohvxmiundfxqx var5 = new bcbazzibbyehjggodax.bvvjsfohvxmiundfxqx(
               var2.method_23318(), var2.field_6017, var2.method_24828(), var2.method_7261(0.5F), var4
            );
            bcbazzibbyehjggodax.bgwhwihbukxgcmfkmlw var6 = this.bjsceqmzflobbzujxir();
            if (this.bswgubffznlcdrwypdb.bzasaihdbjxonxhsoky("Only Crits")) {
               return bcbazzibbyehjggodax.bkctflqpmnptkckehdv(var5, this.bgkljgjwmgpxdesxvvf, var6);
            } else if (!bcbazzibbyehjggodax.bkctflqpmnptkckehdv(
               var5, this.bgkljgjwmgpxdesxvvf, var6, this.bxlmatrogqhhngijwkl.field_1690.field_1903.method_1434()
            )) {
               return true;
            } else {
               btbcbyfsotqsqmllqba.bkctflqpmnptkckehdv var7 = var2.method_24828()
                  ? btbcbyfsotqsqmllqba.bmmkgxmjvlxlvmqsszn(((LivingEntityAccessor)var2).bullet$getJumpPower(), var2.method_56989())
                  : btbcbyfsotqsqmllqba.bygcbzhhqfasvdhrspw(var2.method_18798().field_1351, var2.method_56989());
               float var8 = var2.method_7279();
               int var9 = ((LivingEntityAccessor)var2).bullet$getAttackStrengthTicker();
               int var10 = bryrhwnrjyciyljqfqb.benumylyzzmtucdkghr(var9, var8, 0.9F);
               int var11 = this.bxpcsgrcyocpcsyotup.bzasaihdbjxonxhsoky("Timer")
                  ? bryrhwnrjyciyljqfqb.bkctflqpmnptkckehdv(
                     brifkeaauvhsxkhujla.bbmcqzmcnkdjquxjuuo(System.currentTimeMillis()), this.bfwtfpzqwwylnxoqkua(), this.bazsxlcholqyqnzmdva()
                  )
                  : bryrhwnrjyciyljqfqb.benumylyzzmtucdkghr(var9, var8, this.bsqafeoeuhmxsjskyty());
               int var12 = bcbazzibbyehjggodax.bqfdzjdbqrgtldncdbv(var11, bryrhwnrjyciyljqfqb.benumylyzzmtucdkghr(0, var8, 0.9F));
               bcbazzibbyehjggodax.bsxubcxqdnuuobulofm var13 = new bcbazzibbyehjggodax.bsxubcxqdnuuobulofm(
                  var7.known() ? var7.ticks() : -1, this.bvnzeoacxveukyzsydh(var1), (float)this.bgpglwpfuqryfwhmwcz(var1)
               );
               boolean var14 = bcbazzibbyehjggodax.bkctflqpmnptkckehdv(
                  var5, this.bgkljgjwmgpxdesxvvf, var6, this.bxlmatrogqhhngijwkl.field_1690.field_1903.method_1434(), var13, var10, var12
               );
               return bcbazzibbyehjggodax.bkctflqpmnptkckehdv(bcbazzibbyehjggodax.benumylyzzmtucdkghr.PRIORITIZE_CRITS, false, var14, false);
            }
         }
      } else {
         return true;
      }
   }

   private boolean bvvjsfohvxmiundfxqx(class_1297 var1, int var2) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var3 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      boolean var4 = var3 != null && var3.bimobfjadcpavqmkrgb(var1);
      if (var4) {
         return bnmjftcrgjwclpvhfyc.benumylyzzmtucdkghr(
            this.bxlmatrogqhhngijwkl.field_1724.method_7261(0.0F - this.bnnvtkkpgrwsqxyoqjp() + var2),
            this.bxlmatrogqhhngijwkl.field_1724.method_7261(0.5F + var2),
            true
         );
      } else if (this.bxpcsgrcyocpcsyotup.bzasaihdbjxonxhsoky("Timer")) {
         long var5 = System.currentTimeMillis();
         int var7 = this.bfwtfpzqwwylnxoqkua();
         return var2 <= 0
            ? brifkeaauvhsxkhujla.brtrqdjaojhkiehriqq(var5, var7)
            : bryrhwnrjyciyljqfqb.bkctflqpmnptkckehdv(brifkeaauvhsxkhujla.bbmcqzmcnkdjquxjuuo(var5), var7, this.bazsxlcholqyqnzmdva()) <= var2;
      } else {
         return bryrhwnrjyciyljqfqb.bmxhdmsyyewusypwexs(
            this.bxlmatrogqhhngijwkl.field_1724.method_7261(0.5F - this.bnnvtkkpgrwsqxyoqjp() + var2), this.bsqafeoeuhmxsjskyty()
         );
      }
   }

   private double bkctflqpmnptkckehdv(com.bulletclient.client.module.setting.bvgzgwrclrwtmyyzdmz var1) {
      return brifkeaauvhsxkhujla.bkctflqpmnptkckehdv(var1, () -> {
         double var1x = var1.bssqwvmfvyzmqkwuelc();
         double var3 = var1.bvxiifkhmtbttqinsio();
         return var3 <= var1x ? var1x : ThreadLocalRandom.current().nextDouble() * (var3 - var1x) + var1x;
      });
   }

   private float bsqafeoeuhmxsjskyty() {
      return (float)this.bkctflqpmnptkckehdv(this.bznelyspitjzxugqyjj);
   }

   private int bfwtfpzqwwylnxoqkua() {
      return (int)this.bkctflqpmnptkckehdv(this.bpcfqvumodznhwdgyvk);
   }

   private double bazsxlcholqyqnzmdva() {
      return this.bxlmatrogqhhngijwkl.field_1687 == null ? 20.0 : this.bxlmatrogqhhngijwkl.field_1687.method_54719().method_54748();
   }

   private double bbjgobfpasslrdnzxnz(class_1297 var1) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var2 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      if (var2 == null || !var2.bimobfjadcpavqmkrgb(var1) && !var2.brdmrfeixepxqautxdi(var1)) {
         float var3 = this.bxlmatrogqhhngijwkl.field_1724.method_7279();
         int var4 = this.bxpcsgrcyocpcsyotup.bzasaihdbjxonxhsoky("Timer")
            ? bryrhwnrjyciyljqfqb.bkctflqpmnptkckehdv(0L, this.bfwtfpzqwwylnxoqkua(), this.bazsxlcholqyqnzmdva())
            : bryrhwnrjyciyljqfqb.benumylyzzmtucdkghr(-this.bnnvtkkpgrwsqxyoqjp(), var3, this.bsqafeoeuhmxsjskyty());
         return bryrhwnrjyciyljqfqb.bdyoawrbljahdmcyqqi(var4, var3);
      } else {
         return 1.0;
      }
   }

   public static boolean bgfnbmapexybopiwsny(class_1297 var0) {
      return bcjpkzbsnpqjwkuhxcm != null && var0 != null && bcjpkzbsnpqjwkuhxcm.bqywxhrtkhmggbgfhke == var0;
   }

   public static void blyosljivckuietwish(class_1297 var0) {
      if (bgfnbmapexybopiwsny(var0) && bcjpkzbsnpqjwkuhxcm.bxlmatrogqhhngijwkl.field_1724 != null) {
         bcjpkzbsnpqjwkuhxcm.bxjgyayasxbwhapctvt = bcjpkzbsnpqjwkuhxcm.bxlmatrogqhhngijwkl.field_1724.method_6047();
      }
   }

   public static boolean bbcnwnsagshdshpfueg(class_1297 var0) {
      return bgfnbmapexybopiwsny(var0)
         && bcjpkzbsnpqjwkuhxcm.bxlmatrogqhhngijwkl.field_1724 != null
         && bcjpkzbsnpqjwkuhxcm.bxjgyayasxbwhapctvt != null
         && bcjpkzbsnpqjwkuhxcm.bxlmatrogqhhngijwkl.field_1724.method_6047() == bcjpkzbsnpqjwkuhxcm.bxjgyayasxbwhapctvt
         && bcjpkzbsnpqjwkuhxcm.bxjgyayasxbwhapctvt.method_31574(class_1802.field_49814);
   }

   private String bckkgzckssokflycpoy(class_1297 var1) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var2 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      if (var2 != null && var2.bimobfjadcpavqmkrgb(var1)) {
         return "Waiting for AttributeSwap mace charge";
      } else {
         return this.bxpcsgrcyocpcsyotup.bzasaihdbjxonxhsoky("Timer") ? "Waiting for attack timer" : "Waiting for weapon cooldown";
      }
   }

   private int bnnvtkkpgrwsqxyoqjp() {
      return Math.max(
         this.bwkhepgiusreffeicdh.bgchnprwtirmjdwzuhn(),
         this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31574(class_1802.field_49814) ? this.bmroazzggrhixifmgft.bgchnprwtirmjdwzuhn() : 0
      );
   }

   private void bvvjsfohvxmiundfxqx(class_1297 var1, boolean var2) {
      bwaomrzvmchinwelbft.bkctflqpmnptkckehdv var3 = this.bhlcbfgogttisosgulq();
      this.btlqeovodnojolrsvmm
         .bkctflqpmnptkckehdv(
            var1,
            this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909(),
            this.bxlmatrogqhhngijwkl.field_1724.field_6012,
            var2,
            var3.randomized(),
            var3.delayTicks(),
            var3.variationTicks(),
            this.bsfkbbqiiuxyyvmwmaw
         );
   }

   private boolean bnajuncdednwkyrwmey(class_1297 var1) {
      bwaomrzvmchinwelbft.bkctflqpmnptkckehdv var2 = this.bhlcbfgogttisosgulq();
      return this.btlqeovodnojolrsvmm
            .bkctflqpmnptkckehdv(
               var1,
               this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909(),
               this.bxlmatrogqhhngijwkl.field_1724.field_6012,
               var2.randomized(),
               var2.delayTicks(),
               var2.variationTicks()
            )
         && this.btlqeovodnojolrsvmm
            .benumylyzzmtucdkghr(
               var1,
               this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909(),
               this.bbrqivxabtsiwxjfajz.bzasaihdbjxonxhsoky("Randomize"),
               this.bzptkfjwafhpisbyfys.bhjfvyxsgudcgswdbor(),
               this.bgzwpwimxusuvmjovjd.bhjfvyxsgudcgswdbor(),
               System.nanoTime(),
               this.bsfkbbqiiuxyyvmwmaw
            );
   }

   boolean bxbnogimqepjhflxfya() {
      if (this.bxlmatrogqhhngijwkl.field_1724 == null) {
         return false;
      } else {
         class_1297 var1 = this.blsmxadaqskanbkvfif != null ? this.blsmxadaqskanbkvfif : this.bwnpoxctbnxgysbjrgb();
         return this.bkctflqpmnptkckehdv(var1, this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909());
      }
   }

   private boolean bkctflqpmnptkckehdv(class_1297 var1, Object var2) {
      return this.btlqeovodnojolrsvmm
         .benumylyzzmtucdkghr(
            var1,
            var2,
            this.bbrqivxabtsiwxjfajz.bzasaihdbjxonxhsoky("Randomize"),
            this.bzptkfjwafhpisbyfys.bhjfvyxsgudcgswdbor(),
            this.bgzwpwimxusuvmjovjd.bhjfvyxsgudcgswdbor(),
            System.nanoTime()
         );
   }

   private boolean bazocfconrpuzngevyy(class_1297 var1) {
      bwaomrzvmchinwelbft.bkctflqpmnptkckehdv var2 = this.bhlcbfgogttisosgulq();
      return this.btlqeovodnojolrsvmm
            .bkctflqpmnptkckehdv(
               var1,
               this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909(),
               this.bxlmatrogqhhngijwkl.field_1724.field_6012,
               var2.randomized(),
               var2.delayTicks(),
               var2.variationTicks()
            )
         && this.bkctflqpmnptkckehdv(var1, this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909());
   }

   private double bvnzeoacxveukyzsydh(class_1297 var1) {
      class_243 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F);
      class_238 var3 = bkhrarxwflnakigjrqi.bgjteigzdwujuwlzuto(var1);
      double var4 = Math.max(var3.field_1323, Math.min(var2.field_1352, var3.field_1320));
      double var6 = Math.max(var3.field_1322, Math.min(var2.field_1351, var3.field_1325));
      double var8 = Math.max(var3.field_1321, Math.min(var2.field_1350, var3.field_1324));
      return var2.method_1022(new class_243(var4, var6, var8));
   }

   private void buuuwxrkhcvqfgqfdsm(class_1297 var1) {
      if (var1 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         class_243 var2 = bkhrarxwflnakigjrqi.boaaprbgylwfknkioeb(var1);
         if (var1 == this.bufysqiezvyqmecnljb && this.bktrkqfspbnjviexmij != null) {
            class_243 var3 = var2.method_1020(this.bktrkqfspbnjviexmij);
            this.bbilaosqgfbykvlzmaj = var3.method_1027() > 1.0E-6 ? var3 : this.bbilaosqgfbykvlzmaj.method_1021(0.6);
         } else {
            this.bbilaosqgfbykvlzmaj = class_243.field_1353;
         }

         this.bufysqiezvyqmecnljb = var1;
         this.bktrkqfspbnjviexmij = var2;
      } else {
         this.bufysqiezvyqmecnljb = null;
         this.bktrkqfspbnjviexmij = null;
         this.bbilaosqgfbykvlzmaj = class_243.field_1353;
      }
   }

   private double bogltrkimytylbnqqve(class_1297 var1) {
      if (this.bssgudqaoabhgdtxkru.bzasaihdbjxonxhsoky("Native")) {
         return 0.0;
      } else if (this.bssgudqaoabhgdtxkru.bzasaihdbjxonxhsoky("Fixed")) {
         return this.bhnodnlrssghiqlsvdp.bhjfvyxsgudcgswdbor();
      } else if (var1 != this.bufysqiezvyqmecnljb) {
         return 0.05;
      } else {
         class_243 var2 = bkhrarxwflnakigjrqi.boaaprbgylwfknkioeb(var1).method_1020(this.bxlmatrogqhhngijwkl.field_1724.method_5836(1.0F));
         double var3 = var2.method_1033();
         if (var3 < 1.0E-4) {
            return 0.05;
         } else {
            double var5 = Math.max(0.0, this.bbilaosqgfbykvlzmaj.method_1026(var2.method_1021(1.0 / var3)));
            return bcfuqhvojngbaaesxre.bcudvbdttacvnqiwvuu(var5, this.bcapuiisspcdqzbopkq());
         }
      }
   }

   private double bcapuiisspcdqzbopkq() {
      class_634 var1 = this.bxlmatrogqhhngijwkl.field_1724.field_3944;
      class_640 var2 = var1 == null ? null : var1.method_2871(this.bxlmatrogqhhngijwkl.field_1724.method_5667());
      return var2 == null ? 0.0 : Math.max(0, var2.method_2959());
   }

   private boolean bzkstwxwvmfnbzwwxya(class_1297 var1) {
      return this.bwtmjyoodldjlwlvais(var1) == null;
   }

   private String bwtmjyoodldjlwlvais(class_1297 var1) {
      if (var1 == null) {
         return "No entity under crosshair";
      } else if (var1 == this.bxlmatrogqhhngijwkl.field_1724) {
         return "Excluded: self";
      } else if (var1.method_5805() && !var1.method_7325()) {
         if (this.becspcphkmoswknhvfg.bmwcsftxhkayxvxszyk() && var1 instanceof class_1309 var2 && var2.field_6235 > 0) {
            return "Excluded: hurt animation active";
         } else {
            String var3 = this.bfohbwvyecykoggyrai(var1);
            if (var3 != null) {
               return var3;
            } else if (this.bghukgbltbduoroamlm.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1724.method_5722(var1)) {
               return "Excluded: teammate";
            } else if (this.bkpraqgvsrdjwysjsfg.bmwcsftxhkayxvxszyk() && var1.method_5767()) {
               return "Excluded: invisible";
            } else {
               return this.bmltgtyahuzmwdhcvsh(var1) ? this.byfbkffefszbolnfgdo(var1) : "Excluded: target type";
            }
         }
      } else {
         return "Excluded: dead or spectator";
      }
   }

   private boolean bmltgtyahuzmwdhcvsh(class_1297 var1) {
      if (!(var1 instanceof class_1309)) {
         return false;
      } else {
         String var2 = this.bbwhuvopuxuqpfsmbxt.bftnhtyrririhlmzfns();

         return switch (var2) {
            case "Players" -> var1 instanceof class_1657;
            case "Mobs" -> var1 instanceof class_1308;
            case "All" -> true;
            case "Custom" -> {
               String var4 = this.brbcasqpxerkefhcpkr.bftnhtyrririhlmzfns();
               if (!var4.equals(this.bknsuhuanfzvibzlzod)) {
                  HashSet var5 = new HashSet();

                  for (String var9 : var4.split("[,\\s]+")) {
                     if (!var9.isEmpty()) {
                        var5.add(var9.indexOf(58) < 0 ? "minecraft:" + var9 : var9);
                     }
                  }

                  this.bjnubdqeuxomddhaexr = Set.copyOf(var5);
                  this.bknsuhuanfzvibzlzod = var4;
               }

               class_2960 var10 = class_7923.field_41177.method_10221(var1.method_5864());
               yield var10 != null && this.bjnubdqeuxomddhaexr.contains(var10.toString());
            }
            default -> false;
         };
      }
   }

   private String bfohbwvyecykoggyrai(class_1297 var1) {
      if (var1 instanceof class_1657 var2) {
         if (this.blhuevvfjfnsmwlchyc.bmwcsftxhkayxvxszyk() && com.bulletclient.client.module.modules.misc.bgwhwihbukxgcmfkmlw.bguzchkgaerlcaaekld(var2)) {
            return "Excluded: friend";
         } else {
            return this.bxchlvesglfodmlciwr.bmwcsftxhkayxvxszyk()
                  && var2.method_6118(class_1304.field_6169).method_7960()
                  && var2.method_6118(class_1304.field_6174).method_7960()
                  && var2.method_6118(class_1304.field_6172).method_7960()
                  && var2.method_6118(class_1304.field_6166).method_7960()
               ? "Excluded: empty armor slots"
               : null;
         }
      } else {
         return null;
      }
   }

   private boolean bkhbvphxajnabtyylvk() {
      return this.bwpyyldnppshkyshxko() == null;
   }

   private boolean bjxdqckuiesknxsfats(class_1297 var1) {
      return this.becwcijvkntprarvpxs(var1) == null;
   }

   private boolean bucesqkqtpivjgfahau(class_1297 var1) {
      class_1799 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
      if (this.bxpynumiwmylfrvckww.bzasaihdbjxonxhsoky("Weapons")) {
         return var2.method_31573(class_3489.field_42611) || var2.method_31573(class_3489.field_42612) || var2.method_31574(class_1802.field_49814);
      } else if (this.bxpynumiwmylfrvckww.bzasaihdbjxonxhsoky("Specified Items")) {
         return bkctflqpmnptkckehdv(this.bgshapvnsqzplhpqykh, var2);
      } else if (this.bxpynumiwmylfrvckww.bzasaihdbjxonxhsoky("Specified Slots")) {
         String var8 = Integer.toString(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() + 1);

         for (String var7 : this.bqimhmrmbaagfmmekkl.bftnhtyrririhlmzfns().split("[,\\s]+")) {
            if (var7.equals(var8)) {
               return true;
            }
         }

         return false;
      } else {
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var3 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         boolean var4 = var3 != null && this.bxpynumiwmylfrvckww.bzasaihdbjxonxhsoky("Mace") && var3.bzmjafghqhyoewxwcdt(var1);
         return brunfjlqjtmxsooqzzx.benumylyzzmtucdkghr(
            this.bxpynumiwmylfrvckww.bftnhtyrririhlmzfns(),
            var2.method_31573(class_3489.field_42611),
            var2.method_31573(class_3489.field_42612),
            var2.method_31574(class_1802.field_49814),
            this.boulvkgndwoncbxgemx(),
            var4
         );
      }
   }

   private static boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.setting.bsxubcxqdnuuobulofm var0, class_1799 var1) {
      class_2960 var2 = class_7923.field_41178.method_10221(var1.method_7909());
      return var2 != null && var0.bxchgglfuquhpchhwhf(var2.toString());
   }

   private boolean bvvjsfohvxmiundfxqx(class_1297 var1, class_243 var2) {
      if (this.bucesqkqtpivjgfahau(var1)) {
         return true;
      } else if (var1 instanceof class_1309 var3
         && brunfjlqjtmxsooqzzx.bkctflqpmnptkckehdv(
            this.bxpynumiwmylfrvckww.bftnhtyrririhlmzfns(),
            this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31574(class_1802.field_49098),
            true,
            this.bfxqezogxjgsojjjzvw(var1, var2)
         )) {
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var4 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         return var4 != null && var4.brtrqdjaojhkiehriqq(var3);
      } else {
         return false;
      }
   }

   private boolean bbrazjwzcniwuysuimq() {
      bsnsgoscledcgljnroo var1 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
      return var1 != null && var1.blnkycjhotsdbmeggss() && (var1.buwzispvqkjblldhina() || var1.bokmuatvkkcujorshaq());
   }

   private boolean bmsaahsbezanwrqkofp() {
      com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv var1 = com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv.bowsysslbojelijzbkj();
      return var1 != null && var1.bokmuatvkkcujorshaq();
   }

   private boolean bhczedlmkgkevqmefeu() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      return var1 != null && var1.bwxbdufrcrtxbotjxpi();
   }

   private boolean baovtbzsecfmlrgrgcm() {
      bylqppvrivjcegolaag var1 = bylqppvrivjcegolaag.buotqjgwwzmqrrvmudm();
      return var1 != null && var1.bfatqxrsgwaxcpapxre();
   }

   private String bwpyyldnppshkyshxko() {
      return this.becwcijvkntprarvpxs(this.blsmxadaqskanbkvfif != null ? this.blsmxadaqskanbkvfif : this.bwnpoxctbnxgysbjrgb());
   }

   private String becwcijvkntprarvpxs(class_1297 var1) {
      String var2 = this.bkicxhicjpqbhoxdrxf();
      return var2 != null ? var2 : (this.bucesqkqtpivjgfahau(var1) ? null : "Blocked: held item filter");
   }

   private String bkicxhicjpqbhoxdrxf() {
      if (this.bjfhthkhfnnavpxxdea() != null) {
         return "Paused for ShieldBreak combo";
      } else if (this.bcfsoxsfpdjoiipgiyi()) {
         return "Paused for manual spear use or owned D-tap follow-up";
      } else if (this.bttdbmolmrzypkhophj.bbwfveiccignqpgaccn()) {
         return this.bttdbmolmrzypkhophj.bwnzotlxpegscacpajl()
            ? "Waiting for exact queued native attack admission/drop"
            : "Blocked: generated attack lacks verified origin/phase evidence";
      } else if (this.bttdbmolmrzypkhophj.busy()) {
         return "Waiting for native attack receipt processing";
      } else if (this.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && !bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()) {
         return "Blocked: waiting for native attack phase";
      } else {
         String var1 = this.bksnfhlgmeeedglocrw();
         if (var1 != null) {
            return var1;
         } else {
            return this.bttdbmolmrzypkhophj.benumylyzzmtucdkghr(this.blcmgviorwfczoxhlgz(), this.bxlmatrogqhhngijwkl.field_1724.field_6012)
                  && this.byyyytxqwqdsulftoqs()
               ? null
               : "Waiting for captured attack admission recovery";
         }
      }
   }

   private String bksnfhlgmeeedglocrw() {
      return this.bylqppvrivjcegolaag(false);
   }

   private String bylqppvrivjcegolaag(boolean var1) {
      if (bixdjmcqmjqfaeqceiz.owned()) {
         return "Paused: AutoBuilder setup";
      } else if (!this.blnkycjhotsdbmeggss()) {
         return "Disabled or license not verified";
      } else if (this.bxlmatrogqhhngijwkl.field_1724 == null
         || this.bxlmatrogqhhngijwkl.field_1687 == null
         || this.bxlmatrogqhhngijwkl.field_1761 == null
         || this.bxlmatrogqhhngijwkl.method_1562() == null) {
         return "No active world";
      } else if (this.bypothxftuinbqebmvp()) {
         return "Paused: menu open";
      } else if (!this.bxlmatrogqhhngijwkl.method_1569()) {
         return "Paused: game unfocused";
      } else if (!this.bxlmatrogqhhngijwkl.field_1724.method_5805() || this.bxlmatrogqhhngijwkl.field_1724.method_7325()) {
         return "Paused: dead or spectator";
      } else if (this.boiusdzaueuqbbvxnxx.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1724.field_6017 != 0.0) {
         return "UpperCut waits for zero fall distance";
      } else if (this.bbrazjwzcniwuysuimq()) {
         return "Paused for AutoPot";
      } else if (this.bmsaahsbezanwrqkofp()) {
         return "Paused for AutoMLG clutch";
      } else if (this.bhczedlmkgkevqmefeu() && !var1) {
         return "Paused for AttributeSwap follow-up";
      } else if (this.baovtbzsecfmlrgrgcm()) {
         return "Paused for PearlIntercept";
      } else if (this.bwhbqelghtvtnujmslr()) {
         return "Paused while using item";
      } else if (this.bvenrgkfybnkbgeovdx.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1761.method_2923()) {
         return "Paused while mining";
      } else if (!this.bgdorralwgbdluuppim()) {
         return bdtapkohozqndhtcbog.btdchorvxtjshyevxqm(this.btlhcjzxdnbpwqbbdkr());
      } else {
         return barmyywqevseuzkmjfd.bzkstwxwvmfnbzwwxya(this.bxlmatrogqhhngijwkl.field_1724) ? "Blocked: DiveSwap equipment transition" : null;
      }
   }

   private boolean bypothxftuinbqebmvp() {
      return this.bzhftzykbzntixaoael.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1755 != null;
   }

   private String bnrixwrapfitbahpkvn(class_1297 var1) {
      if (this.bbrazjwzcniwuysuimq()) {
         return "Paused for AutoPot";
      } else if (this.bmsaahsbezanwrqkofp()) {
         return "Paused for AutoMLG clutch";
      } else if (this.bhczedlmkgkevqmefeu()) {
         return "Paused for AttributeSwap follow-up";
      } else if (this.baovtbzsecfmlrgrgcm()) {
         return "Paused for PearlIntercept";
      } else {
         String var2 = this.bwtmjyoodldjlwlvais(var1);
         if (var2 != null) {
            return var2;
         } else if (barmyywqevseuzkmjfd.bzkstwxwvmfnbzwwxya(this.bxlmatrogqhhngijwkl.field_1724)) {
            return "Blocked: DiveSwap equipment transition";
         } else if (!this.bucesqkqtpivjgfahau(var1)) {
            return "Blocked: held item filter";
         } else if (!this.bxlmatrogqhhngijwkl.field_1724.method_6057(var1)) {
            return "no line of sight";
         } else if (!bcfuqhvojngbaaesxre.bvophianfmxfommakaa(this.bvnzeoacxveukyzsydh(var1), this.bgpglwpfuqryfwhmwcz(var1))) {
            return "outside effective range";
         } else if (bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )) {
            return "attack already sent";
         } else if (!this.bfxqezogxjgsojjjzvw(var1, 0)) {
            return this.bckkgzckssokflycpoy(var1);
         } else {
            return this.bnajuncdednwkyrwmey(var1) ? "hop pending" : "reaction timing";
         }
      }
   }

   public boolean bgfnbmapexybopiwsny(int var1) {
      int var2 = this.blyosljivckuietwish(var1);
      return var2 != Integer.MAX_VALUE && var2 <= var1;
   }

   public int blyosljivckuietwish(int var1) {
      if (this.bkhbvphxajnabtyylvk() && var1 >= 0) {
         class_1297 var2 = this.blsmxadaqskanbkvfif != null ? this.blsmxadaqskanbkvfif : this.bwnpoxctbnxgysbjrgb();
         int var3 = this.btlqeovodnojolrsvmm
            .benumylyzzmtucdkghr(
               var2,
               this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909(),
               this.bbrqivxabtsiwxjfajz.bzasaihdbjxonxhsoky("Randomize"),
               this.bzptkfjwafhpisbyfys.bhjfvyxsgudcgswdbor(),
               this.bgzwpwimxusuvmjovjd.bhjfvyxsgudcgswdbor(),
               System.nanoTime(),
               this.bazsxlcholqyqnzmdva()
            );
         if (var3 > var1) {
            return Integer.MAX_VALUE;
         } else {
            int var4;
            for (var4 = var3; !this.bfxqezogxjgsojjjzvw(var2, var4) || !(this.bxlmatrogqhhngijwkl.field_1724.method_7261(0.5F + var4) > 0.9F); var4++) {
               if (var4 == var1) {
                  return Integer.MAX_VALUE;
               }
            }

            bwaomrzvmchinwelbft.bkctflqpmnptkckehdv var5 = this.bhlcbfgogttisosgulq();
            int var6 = this.btlqeovodnojolrsvmm
               .benumylyzzmtucdkghr(
                  var2,
                  this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909(),
                  this.bxlmatrogqhhngijwkl.field_1724.field_6012 + var4,
                  var5.randomized(),
                  var5.delayTicks(),
                  var5.variationTicks()
               );
            return var6 <= var1 - var4 ? var4 + var6 : Integer.MAX_VALUE;
         }
      } else {
         return Integer.MAX_VALUE;
      }
   }

   public boolean bgvhmxwsciufdwwectb(class_1297 var1) {
      return this.bixdjmcqmjqfaeqceiz(var1) && this.bnajuncdednwkyrwmey(var1);
   }

   public boolean bcrzzofeumkoltukdab(class_1297 var1) {
      return this.bixdjmcqmjqfaeqceiz(var1) && this.buqnhhqfbobpqigaewe(var1);
   }

   public boolean bnbqfcpktwqdkzhybea() {
      return this.buqnhhqfbobpqigaewe(this.blsmxadaqskanbkvfif != null ? this.blsmxadaqskanbkvfif : this.bwnpoxctbnxgysbjrgb());
   }

   private boolean buqnhhqfbobpqigaewe(class_1297 var1) {
      return this.bjxdqckuiesknxsfats(var1)
         && this.bfxqezogxjgsojjjzvw(var1, 0)
         && this.bazocfconrpuzngevyy(var1)
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         );
   }

   private boolean bixdjmcqmjqfaeqceiz(class_1297 var1) {
      if (this.btwidyfqzselxyxgtfn == null
         || this.bkctflqpmnptkckehdv(this.btwidyfqzselxyxgtfn) && !this.benumylyzzmtucdkghr(this.btwidyfqzselxyxgtfn) && !this.bieemftbmvlqfamqjkv()) {
         if (this.bxwglmrrticahbsyjda == null
            || this.bkctflqpmnptkckehdv(this.bxwglmrrticahbsyjda, var1) && !this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()) {
            if (!this.bjxdqckuiesknxsfats(var1) || !this.bzkstwxwvmfnbzwwxya(var1)) {
               return false;
            } else if (!this.bxlmatrogqhhngijwkl.field_1724.method_6057(var1)) {
               return false;
            } else if (bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
               this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
            )) {
               return false;
            } else {
               return !this.bfxqezogxjgsojjjzvw(var1, 0)
                  ? false
                  : bcfuqhvojngbaaesxre.bvophianfmxfommakaa(this.bvnzeoacxveukyzsydh(var1), this.bgpglwpfuqryfwhmwcz(var1));
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private class_1297 bzmpzmxqjvibwrtdjuw() {
      batqmzqcbmuzfjtbnmu var1 = batqmzqcbmuzfjtbnmu.bcejjiplxbpcduyoewo();
      class_1297 var2 = var1 == null ? null : var1.bsudpblprsedsrqrfym();
      return this.bympmmfejkiupmgcybq(var2) ? var2 : null;
   }

   private boolean bympmmfejkiupmgcybq(class_1297 var1) {
      boolean var3;
      try (btlkvmwzbwvofsdamlm var2 = btlkvmwzbwvofsdamlm.bmwlpdkoghfgobfipdi(var1)) {
         var3 = var2.boionfdodfyjnvjyaid();
      }

      return var3;
   }

   private boolean bfxqezogxjgsojjjzvw(class_1297 var1, boolean var2, bpzotoruksazpirqayu.bgwhwihbukxgcmfkmlw var3) {
      if (this.bkctflqpmnptkckehdv(var1, this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7909()) && this.bcrjzecsrhrdfmjliwi(var1)) {
         boolean var4 = this.bfwhzdilnjinpwnddor.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1755 == null;
         if (var4 && this.bxlmatrogqhhngijwkl.field_1771 > 0) {
            return false;
         } else if (!this.bapaeqawaqkrfczvifo(var1)) {
            return false;
         } else if (!this.bcowusaehrwlnnsyvyr(var1)) {
            return false;
         } else if (this.bttdbmolmrzypkhophj.busy()
            || !this.bttdbmolmrzypkhophj.benumylyzzmtucdkghr(this.blcmgviorwfczoxhlgz(), this.bxlmatrogqhhngijwkl.field_1724.field_6012)
            || !this.byyyytxqwqdsulftoqs()) {
            return false;
         } else if (bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )) {
            return false;
         } else {
            boolean var5 = !this.bvvjsfohvxmiundfxqx(var1, 0);
            com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var6 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
            if (!var5 || var6 != null && var6.brdmrfeixepxqautxdi(var1)) {
               com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw var7 = com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw.bvoaxlyklarcevjsybq();
               boolean var8 = var7 != null && var7.blnkycjhotsdbmeggss();
               bpzotoruksazpirqayu.bvvjsfohvxmiundfxqx var9 = this.bcebykedvxwksxbvczp(var1);
               if (this.bkctflqpmnptkckehdv(var7, var1) && var7.bkctflqpmnptkckehdv(var1, this)) {
                  this.bkctflqpmnptkckehdv(var1, var9);
                  com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw.bsxbmuiesuzzynliroy();
                  return false;
               } else {
                  int var10 = this.bhpfiiabmmosuupayyl;

                  try {
                     this.bqywxhrtkhmggbgfhke = var5 ? var1 : null;
                     this.bxjgyayasxbwhapctvt = null;
                     var10 = this.bkctflqpmnptkckehdv(false, var1);
                     boolean var12 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == this && this.bfnsuzvcsbyccduijpu();

                     try (btlkvmwzbwvofsdamlm var13 = !this.bomooblbfbzgwnvqosx
                           ? null
                           : (var2 ? btlkvmwzbwvofsdamlm.bmwlpdkoghfgobfipdi(var1) : (var12 ? btlkvmwzbwvofsdamlm.bhzjqmuuyhkwsalolld(var1) : null))) {
                        if (!this.bomooblbfbzgwnvqosx) {
                           this.bnfiksxhvqhbkefhdec("ATTEMPT_NOT_ARMED");
                        } else if ((var2 || var12) && !var13.boionfdodfyjnvjyaid()) {
                           this.bnfiksxhvqhbkefhdec("INPUT_NOT_BORROWED");
                        } else if (var3 != null && !this.bkctflqpmnptkckehdv(var3, var1)) {
                           this.bnfiksxhvqhbkefhdec("PHYSICAL_CONTACT_CHANGED");
                        } else {
                           this.bnxifrygryndchbxwtz = "NATIVE_CALL_INVOKED";
                           this.bjpyybhfxqkilxaupuy = null;
                           this.bokclikvedffnravrvf = "";
                           this.bodugzkevszqxdydqww = var1;
                           this.bdltgmfyskfnyggukfo = Thread.currentThread();
                           this.bxovbqeozhfmickfavd = true;

                           try (bxinoqzkznlxrsfwpll.bkctflqpmnptkckehdv var14 = !var8
                                 ? null
                                 : this.bunowbjfbjwwtlhzanj
                                    .bkctflqpmnptkckehdv(
                                       this.bxlmatrogqhhngijwkl.field_1724,
                                       this.bxlmatrogqhhngijwkl.field_1687,
                                       this.bxlmatrogqhhngijwkl.method_1562().method_48296(),
                                       this.bzpztstyuvajibmpvsz == null ? -1L : this.bzpztstyuvajibmpvsz.epoch(),
                                       this.bojuurxbfauyvrrurmu,
                                       var1,
                                       Thread.currentThread(),
                                       this.bwzocjtvgziysgunwog
                                    )) {
                              if (var8 && !var14.active()) {
                                 this.bnfiksxhvqhbkefhdec("CRIT_PASS_CONTEXT_CHANGED");
                              } else if (!this.benumylyzzmtucdkghr(var1, var2, var3)) {
                                 this.bnfiksxhvqhbkefhdec("OWN_SHIELD_CONTACT_CHANGED");
                              } else if (!this.bapaeqawaqkrfczvifo(var1)) {
                                 this.bnfiksxhvqhbkefhdec("SHIELD_BREAK_OWNS_ATTACK");
                              } else if (var4) {
                                 this.bkctflqpmnptkckehdv(var1, var3);
                              } else {
                                 this.bxlmatrogqhhngijwkl.field_1761.method_2918(this.bxlmatrogqhhngijwkl.field_1724, var1);
                              }
                           } catch (Error | RuntimeException var36) {
                              this.bfinvegnpxcymchwdfe();
                              throw var36;
                           } finally {
                              this.bxovbqeozhfmickfavd = false;
                              this.bdltgmfyskfnyggukfo = null;
                              this.bodugzkevszqxdydqww = null;
                              if (this.bokclikvedffnravrvf.isEmpty() && !this.bttdbmolmrzypkhophj.brciwjpkokinnvlqgkr()) {
                                 this.bokclikvedffnravrvf = this.bcjqmlgblwazaqbbzlr();
                              }
                           }
                        }
                     }
                  } finally {
                     this.bqywxhrtkhmggbgfhke = null;
                     this.bxjgyayasxbwhapctvt = null;
                     boolean var11 = this.bbcnwnsagshdshpfueg(var10);
                  }

                  if (com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw.bsxbmuiesuzzynliroy()) {
                     return false;
                  } else if (!this.bttdbmolmrzypkhophj.brciwjpkokinnvlqgkr()) {
                     return false;
                  } else {
                     boolean var40;
                     boolean var41;
                     return var4
                        ? this.bzmjafghqhyoewxwcdt(var40)
                        : this.bkctflqpmnptkckehdv(var41, (Runnable)(() -> this.bxlmatrogqhhngijwkl.field_1724.method_6104(class_1268.field_5808)));
                  }
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private void bkctflqpmnptkckehdv(class_1297 var1, bpzotoruksazpirqayu.bgwhwihbukxgcmfkmlw var2) {
      class_239 var3 = var2 == null ? this.bxlmatrogqhhngijwkl.field_1765 : var2.hit();
      if (var3 instanceof class_3966 var4 && var4.method_17782() == var1) {
         class_239 var5 = this.bxlmatrogqhhngijwkl.field_1765;
         class_1297 var6 = this.bxlmatrogqhhngijwkl.field_1692;
         this.bxlmatrogqhhngijwkl.field_1765 = var3;
         this.bxlmatrogqhhngijwkl.field_1692 = var1;

         try {
            ((MinecraftAttackInvoker)this.bxlmatrogqhhngijwkl).bullet$invokeStartAttack();
         } finally {
            if (this.bxlmatrogqhhngijwkl.field_1765 == var3) {
               this.bxlmatrogqhhngijwkl.field_1765 = var5;
            }

            if (this.bxlmatrogqhhngijwkl.field_1692 == var1) {
               this.bxlmatrogqhhngijwkl.field_1692 = var6;
            }
         }
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      for (bpzotoruksazpirqayu var4 : bqdthhucafeblsbxloq) {
         if (var4 != this && var4.bxinoqzkznlxrsfwpll()) {
            var4.setEnabled(false);
         }
      }

      bcjpkzbsnpqjwkuhxcm = this;
      this.bvihsvzmaaiialcllmj = null;
      this.bqomsjdirbaythhttrx = null;
      this.bfinvegnpxcymchwdfe();
      this.bviowqjsccdjawwvbvu = null;
      this.bzcuxzbxrtqnqiaaxuy();
      if (this.bojuurxbfauyvrrurmu < Long.MAX_VALUE) {
         this.bojuurxbfauyvrrurmu++;
      }

      this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
      this.botorqbzagxzripngmc = this.blcmgviorwfczoxhlgz();
      this.bxoajybkwqqurpyavcl = false;
      this.bddtskrxdfnyxtnuzxh = "Waiting for target";
      this.bwzefemdquyjiilvedr();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bmlfladadtawunakcbe = null;
      this.bgkljgjwmgpxdesxvvf = bapdfkjhvuxglpzjdfj();
      this.bvihsvzmaaiialcllmj = null;
      this.bqomsjdirbaythhttrx = null;
      this.bfinvegnpxcymchwdfe();
      this.bviowqjsccdjawwvbvu = null;
      this.bzcuxzbxrtqnqiaaxuy();
      if (this.bojuurxbfauyvrrurmu < Long.MAX_VALUE) {
         this.bojuurxbfauyvrrurmu++;
      }

      this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
      this.botorqbzagxzripngmc = null;
      com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw var1 = com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw.bvoaxlyklarcevjsybq();
      if (var1 != null) {
         var1.benumylyzzmtucdkghr(this);
      }

      this.bwzefemdquyjiilvedr();
      this.bddtskrxdfnyxtnuzxh = "Disabled";
      if (this.bngjnncnapziabgdyaa.bmwcsftxhkayxvxszyk()) {
         this.baridssymhbdhcodlif
            .bxdqzobyltkxlokvcvp(this.bddtskrxdfnyxtnuzxh, this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.field_6012);
         this.baridssymhbdhcodlif.bkctflqpmnptkckehdv(bfeoilrlzwqkzdutroi, System.nanoTime(), true);
      }

      this.bhrjjycbedqpfjctvhm.bobwzwehhhdsnmvhjhg();
      if (bcjpkzbsnpqjwkuhxcm == this) {
         bcjpkzbsnpqjwkuhxcm = bwibtsktyobnkoamuhi != null ? bwibtsktyobnkoamuhi : this;
      }
   }

   public class_1297 bwnpoxctbnxgysbjrgb() {
      class_1297 var1 = this.bjfhthkhfnnavpxxdea();
      if (var1 != null) {
         return var1;
      } else if (this.baruqwatbuqxjyurkrd) {
         return this.bqmrezalezvbsvtdgql;
      } else if (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         class_1297 var2 = this.beloaqdwitadtrfxjvw();
         return var2 != null ? var2 : this.bxlmatrogqhhngijwkl.field_1692;
      } else {
         return this.bxlmatrogqhhngijwkl.field_1692;
      }
   }

   private class_1297 bjfhthkhfnnavpxxdea() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      return var1 == null ? null : var1.betslunmbmxythiarvs();
   }

   public class_1297 beqrbmiqlnonhochjrt() {
      com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var1 = com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu();
      if (this.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && var1 != null
         && var1.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && this.bgdorralwgbdluuppim()) {
         class_1297 var2 = this.btynytynuekzdyrekfv();
         if (var2 != null) {
            return var2;
         } else {
            class_1297 var3 = this.bjfhthkhfnnavpxxdea();
            if (var3 != null) {
               return var3;
            } else {
               class_1297 var4 = this.baruqwatbuqxjyurkrd
                  ? this.bqmrezalezvbsvtdgql
                  : (
                     this.blsmxadaqskanbkvfif != null && this.bkctflqpmnptkckehdv(this.btwidyfqzselxyxgtfn)
                        ? this.blsmxadaqskanbkvfif
                        : this.beloaqdwitadtrfxjvw()
                  );
               if (var4 == null) {
                  var4 = this.bxlmatrogqhhngijwkl.field_1692;
               }

               if (!this.bgzuybapmtnvyoriaaq(var4)) {
                  return null;
               } else {
                  byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var5 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
                  if (var5 != null && var5.connection() == this.bxlmatrogqhhngijwkl.method_1562().method_48296() && var5.epoch() > 0L) {
                     btaomodwytqnozbssan var6 = var4 == this.beloaqdwitadtrfxjvw() ? bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() : null;
                     this.bvihsvzmaaiialcllmj = new bpzotoruksazpirqayu.brtrqdjaojhkiehriqq(
                        var4,
                        this.bxlmatrogqhhngijwkl.field_1724,
                        this.bxlmatrogqhhngijwkl.field_1687,
                        var5.connection(),
                        var5.epoch(),
                        this.bojuurxbfauyvrrurmu,
                        this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(),
                        this.bxlmatrogqhhngijwkl.field_1724.field_6012,
                        var6,
                        var1,
                        var1.bbixakrnafnymyfwsat()
                     );
                     this.babvexmsyxbbwdseadz = this.bxlmatrogqhhngijwkl.field_1724.field_6012 + 2L;
                     return var4;
                  } else {
                     return null;
                  }
               }
            }
         }
      } else {
         this.bvihsvzmaaiialcllmj = null;
         return null;
      }
   }

   private boolean bgzuybapmtnvyoriaaq(class_1297 var1) {
      return var1 != null
         && var1 != this.bxlmatrogqhhngijwkl.field_1724
         && var1.method_5805()
         && !var1.method_31481()
         && !var1.method_7325()
         && var1.method_5863()
         && var1.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
         && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.method_5628()) == var1
         && this.bfohbwvyecykoggyrai(var1) == null
         && (!this.bghukgbltbduoroamlm.bmwcsftxhkayxvxszyk() || !this.bxlmatrogqhhngijwkl.field_1724.method_5722(var1))
         && (!this.bkpraqgvsrdjwysjsfg.bmwcsftxhkayxvxszyk() || !var1.method_5767())
         && this.bmltgtyahuzmwdhcvsh(var1)
         && this.bxlmatrogqhhngijwkl.field_1724.method_6057(var1)
         && bcfuqhvojngbaaesxre.bvophianfmxfommakaa(this.bvnzeoacxveukyzsydh(var1), this.bgpglwpfuqryfwhmwcz(var1));
   }

   private class_1297 btynytynuekzdyrekfv() {
      bpzotoruksazpirqayu.brtrqdjaojhkiehriqq var1 = this.bvihsvzmaaiialcllmj;
      if (var1 == null) {
         return null;
      } else if (this.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.field_1724 == var1.actor()
         && this.bxlmatrogqhhngijwkl.field_1687 == var1.world()
         && this.bxlmatrogqhhngijwkl.method_1562().method_48296() == var1.connection()) {
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var2 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         if (var2 != null && var2.connection() == var1.connection() && var2.epoch() == var1.epoch()) {
            class_1297 var3 = this.bjfhthkhfnnavpxxdea();
            btaomodwytqnozbssan var4 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
            class_1297 var5 = this.beloaqdwitadtrfxjvw();
            if (var3 == var1.target() && this.bxlmatrogqhhngijwkl.field_1724 != null) {
               this.babvexmsyxbbwdseadz = this.bxlmatrogqhhngijwkl.field_1724.field_6012 + 2L;
            }

            boolean var6 = var4 == var1.controller() && var5 == var1.target();
            boolean var7 = var1.controller() != null
               && var1.controller() != this
               && !var6
               && (
                  var4 == var1.controller()
                     || var5 != null && var5 != var1.target()
                     || this.bxlmatrogqhhngijwkl.field_1724 == null
                     || this.bxlmatrogqhhngijwkl.field_1724.field_6012 > this.babvexmsyxbbwdseadz
               );
            if (this.blnkycjhotsdbmeggss()
               && this.bxlmatrogqhhngijwkl.field_1724 != null
               && this.bxlmatrogqhhngijwkl.field_1687 != null
               && this.bxlmatrogqhhngijwkl.method_1562() != null
               && com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu() == var1.owner()
               && var1.owner().blnkycjhotsdbmeggss()
               && var1.owner().bbixakrnafnymyfwsat().equals(var1.settings())
               && this.bxlmatrogqhhngijwkl.field_1724 == var1.actor()
               && this.bxlmatrogqhhngijwkl.field_1687 == var1.world()
               && this.bxlmatrogqhhngijwkl.method_1562().method_48296() == var1.connection()
               && var2 != null
               && var2.connection() == var1.connection()
               && var2.epoch() == var1.epoch()
               && this.bxlmatrogqhhngijwkl.field_1724.field_6012 >= var1.createdTick()
               && this.bojuurxbfauyvrrurmu == var1.activation()
               && this.bxlmatrogqhhngijwkl.field_1755 == null
               && this.bxlmatrogqhhngijwkl.method_1569()
               && this.bgzuybapmtnvyoriaaq(var1.target())
               && (
                  var3 == var1.target()
                     || this.bgdorralwgbdluuppim()
                        && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() == var1.sourceSlot()
                        && !var7
                        && (
                           var1.controller() == null
                              ? this.bxlmatrogqhhngijwkl.field_1692 == var1.target()
                              : (
                                 var1.controller() == this
                                    ? this.bzbysopmxjaggacdvwi.bmwcsftxhkayxvxszyk() && this.bduerghvnfxovuowvek(var1.target())
                                    : var1.controller() instanceof com.bulletclient.client.module.bvvjsfohvxmiundfxqx var8 && var8.blnkycjhotsdbmeggss()
                              )
                        )
               )) {
               return var1.target();
            } else {
               this.bvihsvzmaaiialcllmj = null;
               return null;
            }
         } else {
            this.bvihsvzmaaiialcllmj = null;
            return null;
         }
      } else {
         this.bvihsvzmaaiialcllmj = null;
         return null;
      }
   }

   private boolean bapaeqawaqkrfczvifo(class_1297 var1) {
      if (this.bjfhthkhfnnavpxxdea() != null) {
         return false;
      } else {
         class_1297 var2 = this.btynytynuekzdyrekfv();
         return var2 == null || var2 == var1;
      }
   }

   private boolean bqpfbckzyvvhvphhoze() {
      class_1297 var1 = this.bjfhthkhfnnavpxxdea();
      if (var1 == null) {
         return false;
      } else {
         if (this.bvihsvzmaaiialcllmj != null && this.bvihsvzmaaiialcllmj.target() == var1 && this.bxlmatrogqhhngijwkl.field_1724 != null) {
            this.babvexmsyxbbwdseadz = this.bxlmatrogqhhngijwkl.field_1724.field_6012 + 2L;
         }

         com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw var2 = com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw.bvoaxlyklarcevjsybq();
         if (var2 != null) {
            var2.benumylyzzmtucdkghr(this);
         }

         this.bwzefemdquyjiilvedr();
         this.bqomsjdirbaythhttrx = null;
         this.bviowqjsccdjawwvbvu = null;
         this.bfinvegnpxcymchwdfe();
         this.bzcuxzbxrtqnqiaaxuy();
         this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
         this.bddtskrxdfnyxtnuzxh = "Paused for ShieldBreak combo";
         return true;
      }
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.blnkycjhotsdbmeggss() ? this.bddtskrxdfnyxtnuzxh : "Disabled";
   }

   private void bsvqgjxahhsekrjhvze() {
      if (!this.bxoajybkwqqurpyavcl
         || this.bqaqgeklsnqvypzkcwd != this.bxlmatrogqhhngijwkl.field_1724
         || this.bncjlsyplsqgkkvxesg != this.bxlmatrogqhhngijwkl.field_1687) {
         this.baridssymhbdhcodlif = new bpzyyauqciiiyumfkiv();
         this.bhrjjycbedqpfjctvhm.bobwzwehhhdsnmvhjhg();
         this.bqaqgeklsnqvypzkcwd = this.bxlmatrogqhhngijwkl.field_1724;
         this.bncjlsyplsqgkkvxesg = this.bxlmatrogqhhngijwkl.field_1687;
         this.bjayoejobigqlxuokfi = this.btlqeovodnojolrsvmm.bjyyzigdjujxcsbfgzx();
         this.bxoajybkwqqurpyavcl = true;
      }
   }

   private void bpeufyekvnqkcgpmvlq() {
      long var1 = this.btlqeovodnojolrsvmm.bjyyzigdjujxcsbfgzx();
      if (var1 != this.bjayoejobigqlxuokfi) {
         this.bjayoejobigqlxuokfi = var1;
         this.baridssymhbdhcodlif
            .bnajuncdednwkyrwmey(
               this.btlqeovodnojolrsvmm.breusmtteqmjxzfnnqp(),
               this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.field_6012
            );
      }
   }

   public int bkctflqpmnptkckehdv(boolean var1, class_1297 var2) {
      int var3 = this.bhpfiiabmmosuupayyl;
      bpzotoruksazpirqayu.bvvjsfohvxmiundfxqx var4 = var1 ? this.bxwglmrrticahbsyjda : this.bcebykedvxwksxbvczp(var2);
      this.bxovbqeozhfmickfavd = false;
      this.bdltgmfyskfnyggukfo = null;
      this.bodugzkevszqxdydqww = null;
      this.bhpfiiabmmosuupayyl = var1 ? 2 : 1;
      this.betjlfdmnyuvfacflia.push(byulykeufmoxkldhaiw.bjderaggywsykvvhajg("TriggerBot"));
      this.bwzocjtvgziysgunwog = byulykeufmoxkldhaiw.owner();
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var5 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
      this.bzpztstyuvajibmpvsz = this.bkctflqpmnptkckehdv(var5);
      this.bomooblbfbzgwnvqosx = var2 != null
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && var5 != null
         && this.byyyytxqwqdsulftoqs()
         && this.bttdbmolmrzypkhophj
            .bkctflqpmnptkckehdv(
               this.bzpztstyuvajibmpvsz,
               this.bojuurxbfauyvrrurmu,
               var2,
               var5.generatedSequence(),
               var5.admittedAttackSerial(),
               this.bxlmatrogqhhngijwkl.field_1724.field_6012,
               Thread.currentThread()
            );
      this.bjwwrcrkvntbnfqxjwq
         .push(new bpzotoruksazpirqayu.bfxqezogxjgsojjjzvw(var4, var1, Thread.currentThread(), this.bwzocjtvgziysgunwog, this.bomooblbfbzgwnvqosx));
      if (this.bomooblbfbzgwnvqosx) {
         this.bchbnvzqnupeavtjahj = this.bbjgobfpasslrdnzxnz(var2);
         this.bnxifrygryndchbxwtz = "UNCLASSIFIED_NATIVE_PATH";
         this.bjpyybhfxqkilxaupuy = null;
         this.bokclikvedffnravrvf = "";
      }

      this.bsvqgjxahhsekrjhvze();
      if (var2 != null) {
         this.bpeufyekvnqkcgpmvlq();
         this.baridssymhbdhcodlif
            .bsxpjigvdpogcwoeawd(
               this.bhpfiiabmmosuupayyl, this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.field_6012, var2.method_5628()
            );
      }

      return var3;
   }

   public boolean bbcnwnsagshdshpfueg(int var1) {
      this.bttdbmolmrzypkhophj.bpoprtrqzpqessmnhjs(Thread.currentThread());
      boolean var2 = this.bomooblbfbzgwnvqosx
         && this.bttdbmolmrzypkhophj.brciwjpkokinnvlqgkr()
         && this.bxlmatrogqhhngijwkl.method_18854()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         );
      if (!this.bjwwrcrkvntbnfqxjwq.isEmpty()) {
         this.bjwwrcrkvntbnfqxjwq.pop();
      }

      if (this.bomooblbfbzgwnvqosx && this.bokclikvedffnravrvf.isEmpty() && !this.bttdbmolmrzypkhophj.brciwjpkokinnvlqgkr()) {
         this.bokclikvedffnravrvf = this.bcjqmlgblwazaqbbzlr();
      }

      this.bxovbqeozhfmickfavd = false;
      this.bdltgmfyskfnyggukfo = null;
      this.bodugzkevszqxdydqww = null;
      this.bomooblbfbzgwnvqosx = false;
      this.bchbnvzqnupeavtjahj = 1.0;
      if (!this.betjlfdmnyuvfacflia.isEmpty()) {
         ((byulykeufmoxkldhaiw.bkctflqpmnptkckehdv)this.betjlfdmnyuvfacflia.pop()).close();
      }

      this.bhpfiiabmmosuupayyl = var1;
      return var2;
   }

   public boolean bzmjafghqhyoewxwcdt(boolean var1) {
      return this.bkctflqpmnptkckehdv(var1, (Runnable)(() -> {}));
   }

   private boolean bkctflqpmnptkckehdv(boolean var1, Runnable var2) {
      boolean var3 = brifkeaauvhsxkhujla.bkctflqpmnptkckehdv(var1, var2, System::currentTimeMillis);
      if (var3) {
         for (bpzotoruksazpirqayu var7 : bqdthhucafeblsbxloq) {
            var7.btlqeovodnojolrsvmm.bdbcwkoyqwogptlxgna();
         }
      }

      return var3;
   }

   private void bnfiksxhvqhbkefhdec(String var1) {
      if (!this.bomooblbfbzgwnvqosx) {
         this.baridssymhbdhcodlif
            .bxdqzobyltkxlokvcvp(
               "Native attempt not invoked [stage=" + var1 + "] | " + this.bcjqmlgblwazaqbbzlr(),
               this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.field_6012
            );
      } else {
         this.bnxifrygryndchbxwtz = var1;
         this.bokclikvedffnravrvf = this.bcjqmlgblwazaqbbzlr();
      }
   }

   private String bcjqmlgblwazaqbbzlr() {
      if (this.bxlmatrogqhhngijwkl.field_1724 == null) {
         return "player=none";
      } else {
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
         return var1 == null
            ? "owner=none ground="
               + this.bxlmatrogqhhngijwkl.field_1724.method_24828()
               + " slot="
               + (this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() + 1)
            : var1.bxfoncmmuqyowybzhtl();
      }
   }

   public static void bkctflqpmnptkckehdv(class_1297 var0, String var1) {
      bpzotoruksazpirqayu var2 = bcjpkzbsnpqjwkuhxcm;
      if (var2 != null
         && var2.bomooblbfbzgwnvqosx
         && var2.bxovbqeozhfmickfavd
         && var2.bdltgmfyskfnyggukfo == Thread.currentThread()
         && var2.bxlmatrogqhhngijwkl.method_18854()
         && var2.bodugzkevszqxdydqww == var0
         && var2.bjpyybhfxqkilxaupuy == null
         && var1 != null
         && !var1.isBlank()) {
         var2.bjpyybhfxqkilxaupuy = var1;
         var2.bokclikvedffnravrvf = var2.bcjqmlgblwazaqbbzlr();
      }
   }

   private bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw bkctflqpmnptkckehdv(byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var1) {
      return var1 == null
         ? null
         : new bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1.connection(), var1.epoch()
         );
   }

   private bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw blcmgviorwfczoxhlgz() {
      return this.bkctflqpmnptkckehdv(bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg());
   }

   private void bdzzifkzehmkysnkruc() {
      bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw var1 = this.blcmgviorwfczoxhlgz();
      if (var1 != null) {
         bwtxdlnjqpwawhegmmd.bkctflqpmnptkckehdv var2 = this.bttdbmolmrzypkhophj
            .bkctflqpmnptkckehdv(var1, this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.field_6012);
         if (var2 != null) {
            bpzotoruksazpirqayu.bvgzgwrclrwtmyyzdmz var3 = this.brtkxmyiuixvxayfain;
            this.brtkxmyiuixvxayfain = null;
            if (var3 != null
               && this.blnkycjhotsdbmeggss()
               && var2.outcome() == bwtxdlnjqpwawhegmmd.benumylyzzmtucdkghr.ADMITTED
               && var2.mayCommit(this.blcmgviorwfczoxhlgz(), this.bojuurxbfauyvrrurmu)
               && var2.target() == var3.target()
               && var2.activation() == var3.activation()
               && var2.session() != null
               && var2.session().same(var3.session())) {
               this.brqbgwbitbzowdfvjsi.benumylyzzmtucdkghr(var3.fall());
            }

            this.bkctflqpmnptkckehdv(var2);

            this.biaheggsomjbyjmyekd = switch (var2.outcome()) {
               case ADMITTED -> "exact owned packet locally admitted";
               case DROPPED -> "exact owned packet permanently dropped";
               case NO_PACKET -> "owned attempt produced no observed attack packet [stage="
                  + this.bnxifrygryndchbxwtz
                  + (this.bjpyybhfxqkilxaupuy == null ? "" : " veto=" + this.bjpyybhfxqkilxaupuy)
                  + "]"
                  + (this.bokclikvedffnravrvf.isEmpty() ? "" : " | " + this.bokclikvedffnravrvf);
            };
            if (this.blnkycjhotsdbmeggss() && var2.mayCommit(this.blcmgviorwfczoxhlgz(), this.bojuurxbfauyvrrurmu)) {
               this.btlqeovodnojolrsvmm.bobwzwehhhdsnmvhjhg();
            }

            this.baridssymhbdhcodlif.bxdqzobyltkxlokvcvp("Native outcome: " + this.biaheggsomjbyjmyekd, var2.tick());
         }
      }
   }

   public static void bkctflqpmnptkckehdv(class_2535 var0, class_2596<?> var1) {
      for (bpzotoruksazpirqayu var5 : bqdthhucafeblsbxloq) {
         bkctflqpmnptkckehdv(var5, var0, var1);
      }
   }

   private static void bkctflqpmnptkckehdv(bpzotoruksazpirqayu var0, class_2535 var1, class_2596<?> var2) {
      if (var0 != null
         && var0.bttdbmolmrzypkhophj.bzujzkwqutjsgvveokp(Thread.currentThread(), var1)
         && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bqsnigicpxetdqmcice()
         && bwtxdlnjqpwawhegmmd.bygcbzhhqfasvdhrspw(var0.bwzocjtvgziysgunwog, byulykeufmoxkldhaiw.owner())
         && var0.bxlmatrogqhhngijwkl.field_1724 != null
         && var0.bxlmatrogqhhngijwkl.field_1687 != null
         && var0.bzpztstyuvajibmpvsz != null
         && var0.bxlmatrogqhhngijwkl.method_1562() != null
         && var0.bxlmatrogqhhngijwkl.method_1562().method_48296() == var1) {
         class_746 var3 = var0.bxlmatrogqhhngijwkl.field_1724;
         class_1799 var4 = var3.method_6047();
         double var5 = ((Float)var4.method_58695(class_9334.field_63635, 0.0F)).floatValue();
         double var7 = var4.method_31573(class_3489.field_63257) && var4.method_58694(class_9334.field_63631) != null
            ? var5
            : Math.max(var0.bchbnvzqnupeavtjahj, var5);
         bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw var9 = new bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw(
            var3, var0.bxlmatrogqhhngijwkl.field_1687, var1, var0.bzpztstyuvajibmpvsz.epoch()
         );
         var0.bttdbmolmrzypkhophj
            .bkctflqpmnptkckehdv(
               var9,
               Thread.currentThread(),
               var2,
               var3.field_6012,
               bwtxdlnjqpwawhegmmd.bygcbzhhqfasvdhrspw(var0.bwzocjtvgziysgunwog, byulykeufmoxkldhaiw.owner()),
               false,
               var3.method_7279(),
               var7
            );
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, Object var1, Object var2, Object var3, long var4, long var6, String var8, int var9) {
      for (bpzotoruksazpirqayu var13 : bqdthhucafeblsbxloq) {
         var13.bttdbmolmrzypkhophj
            .bkctflqpmnptkckehdv(
               new bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw(var0, var1, var2, var4),
               Thread.currentThread(),
               var3,
               var6,
               var9,
               bwtxdlnjqpwawhegmmd.bygcbzhhqfasvdhrspw(var13.bwzocjtvgziysgunwog, var8)
            );
      }
   }

   public static void bfxqezogxjgsojjjzvw(Object var0, Object var1) {
      for (bpzotoruksazpirqayu var5 : bqdthhucafeblsbxloq) {
         var5.bttdbmolmrzypkhophj.bimobfjadcpavqmkrgb(var0, var1);
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, Object var1, Object var2, Object var3, long var4, long var6, long var8, int var10) {
      for (bpzotoruksazpirqayu var14 : bqdthhucafeblsbxloq) {
         var14.bttdbmolmrzypkhophj.bkctflqpmnptkckehdv(new bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw(var0, var1, var2, var4), var3, var6, var8, var10);
      }
   }

   public static void bfxqezogxjgsojjjzvw(Object var0, Object var1, int var2) {
      for (bpzotoruksazpirqayu var6 : bqdthhucafeblsbxloq) {
         var6.bttdbmolmrzypkhophj.bjbuqboszjjecjhwvtr(var0, var1, var2);
      }
   }

   public static boolean bobwzwehhhdsnmvhjhg(Object var0) {
      for (bpzotoruksazpirqayu var4 : bqdthhucafeblsbxloq) {
         if (var4.bttdbmolmrzypkhophj.bdfnjbzvbabjyfsolbg(var0)) {
            return true;
         }
      }

      return false;
   }

   public void bttayomqqdisfawluxa(class_1297 var1) {
      this.bsvqgjxahhsekrjhvze();
      if (this.blnkycjhotsdbmeggss() && this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         this.bpeufyekvnqkcgpmvlq();
         this.baridssymhbdhcodlif
            .benumylyzzmtucdkghr(this.bhpfiiabmmosuupayyl, this.bxlmatrogqhhngijwkl.field_1724.field_6012, var1.method_5628(), System.nanoTime());
         this.baridssymhbdhcodlif.bkctflqpmnptkckehdv(bfeoilrlzwqkzdutroi, System.nanoTime(), true);
      }
   }

   private void bbkndunrxgbvhsniccb() {
      if (this.bngjnncnapziabgdyaa.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1687 != null) {
         long var1 = System.nanoTime();
         this.bhrjjycbedqpfjctvhm
            .bkctflqpmnptkckehdv(
               this.bddtskrxdfnyxtnuzxh + " | Last native: " + this.biaheggsomjbyjmyekd,
               this.bxlmatrogqhhngijwkl.field_1724.field_6012,
               var1,
               this::bfzynmvthrtswypuwyo
            );
         String var3 = this.bhrjjycbedqpfjctvhm.byqzdheuyjzuyzckwpi(var1);
         if (var3 != null) {
            this.bxlmatrogqhhngijwkl.field_1705.method_1743().method_1812(class_2561.method_43470("[TriggerBot] " + var3));
         }
      } else {
         this.bhrjjycbedqpfjctvhm.bobwzwehhhdsnmvhjhg();
      }
   }

   private String bfzynmvthrtswypuwyo() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1 = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bouyontlmnjoxlxdzrq();
      int var2 = Math.round(this.bxlmatrogqhhngijwkl.field_1724.method_7261(0.0F - this.bnnvtkkpgrwsqxyoqjp()) * 100.0F);
      int var3 = Math.round(this.bxlmatrogqhhngijwkl.field_1724.method_7261(0.5F) * 100.0F);
      return (var1 == null ? "owner=none" : var1.bxfoncmmuqyowybzhtl())
         + " | charge="
         + var2
         + "% indicator="
         + var3
         + "% using="
         + this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         + " hand="
         + this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7964().getString();
   }

   public static final class benumylyzzmtucdkghr {
      private final bpzotoruksazpirqayu bfojtrodjbbwraanbta;
      private final class_1297 bdnmpewpawwubklrogv;
      private final class_1799 bhakcpctwofyjfvhshm;
      private final Object bjusblpmrpgggbdmrzy;
      private final Object bxhvpqhfzrfggfnmszi;
      private final Object bfgdgmhhkcwyaeunmkx;
      private final bqphhqtohbryyowmcak.bkctflqpmnptkckehdv bgpixnerflubedrcuks;
      private final float bgrkglckjhlpwiicfij;
      private final float bvnzxnrttgtcuiychth;

      private benumylyzzmtucdkghr(bpzotoruksazpirqayu var1, class_1297 var2, class_1799 var3) {
         this.bfojtrodjbbwraanbta = var1;
         this.bdnmpewpawwubklrogv = var2;
         this.bhakcpctwofyjfvhshm = var3;
         this.bjusblpmrpgggbdmrzy = var1.bxlmatrogqhhngijwkl.field_1724;
         this.bxhvpqhfzrfggfnmszi = var1.bxlmatrogqhhngijwkl.field_1687;
         this.bfgdgmhhkcwyaeunmkx = var1.bxlmatrogqhhngijwkl.method_1562() == null ? null : var1.bxlmatrogqhhngijwkl.method_1562().method_48296();
         this.bgpixnerflubedrcuks = var1.bnqmigfmvvhqcdajlfe();
         this.bgrkglckjhlpwiicfij = var1.bxlmatrogqhhngijwkl.field_1724.method_7279();
         this.bvnzxnrttgtcuiychth = var3 != null && !var3.method_7960() && var3.method_31574(class_1802.field_49814)
            ? bwhuwxwhsasuqeukpdj.bvvjsfohvxmiundfxqx(var1.bxlmatrogqhhngijwkl.field_1724, var3)
            : Float.NaN;
      }

      private benumylyzzmtucdkghr(bpzotoruksazpirqayu.benumylyzzmtucdkghr var1, class_1799 var2) {
         this.bfojtrodjbbwraanbta = var1.bfojtrodjbbwraanbta;
         this.bdnmpewpawwubklrogv = var1.bdnmpewpawwubklrogv;
         this.bjusblpmrpgggbdmrzy = var1.bjusblpmrpgggbdmrzy;
         this.bxhvpqhfzrfggfnmszi = var1.bxhvpqhfzrfggfnmszi;
         this.bfgdgmhhkcwyaeunmkx = var1.bfgdgmhhkcwyaeunmkx;
         this.bgpixnerflubedrcuks = var1.bgpixnerflubedrcuks;
         this.bgrkglckjhlpwiicfij = var1.bgrkglckjhlpwiicfij;
         this.bhakcpctwofyjfvhshm = var2;
         this.bvnzxnrttgtcuiychth = var1.bnyczljgrgrtfjswnvo() && var2 != null && !var2.method_7960() && var2.method_31574(class_1802.field_49814)
            ? bwhuwxwhsasuqeukpdj.bvvjsfohvxmiundfxqx(this.bfojtrodjbbwraanbta.bxlmatrogqhhngijwkl.field_1724, var2)
            : Float.NaN;
      }

      public bpzotoruksazpirqayu.benumylyzzmtucdkghr bygcbzhhqfasvdhrspw(class_1799 var1) {
         return new bpzotoruksazpirqayu.benumylyzzmtucdkghr(this, var1);
      }

      private boolean bnyczljgrgrtfjswnvo() {
         return this.bjusblpmrpgggbdmrzy == this.bfojtrodjbbwraanbta.bxlmatrogqhhngijwkl.field_1724
            && this.bxhvpqhfzrfggfnmszi == this.bfojtrodjbbwraanbta.bxlmatrogqhhngijwkl.field_1687
            && this.bfojtrodjbbwraanbta.bxlmatrogqhhngijwkl.method_1562() != null
            && this.bfgdgmhhkcwyaeunmkx == this.bfojtrodjbbwraanbta.bxlmatrogqhhngijwkl.method_1562().method_48296()
            && this.bgpixnerflubedrcuks != null
            && this.bgpixnerflubedrcuks == this.bfojtrodjbbwraanbta.bnqmigfmvvhqcdajlfe();
      }

      public boolean bmmkgxmjvlxlvmqsszn(class_1799 var1) {
         if (!this.bnyczljgrgrtfjswnvo()
            || this.bdnmpewpawwubklrogv == null
            || this.bhakcpctwofyjfvhshm == null
            || this.bhakcpctwofyjfvhshm.method_7960()
            || !this.bhakcpctwofyjfvhshm.method_31574(class_1802.field_49814)
            || var1 != this.bhakcpctwofyjfvhshm) {
            return false;
         } else if (this.bfojtrodjbbwraanbta.bnvjxzbsyhkgcutjvlp()
            && this.bfojtrodjbbwraanbta.bszckwcugsbsuzhekpq(this.bhakcpctwofyjfvhshm)
            && !this.bfojtrodjbbwraanbta.brqbgwbitbzowdfvjsi.bkctflqpmnptkckehdv(this.bgpixnerflubedrcuks)) {
            int var2 = ((LivingEntityAccessor)this.bfojtrodjbbwraanbta.bxlmatrogqhhngijwkl.field_1724).bullet$getAttackStrengthTicker();
            return bmuyqnbkrmiyvevygup.bhxqotgssmnhsolyerz(var2, this.bgrkglckjhlpwiicfij)
               && bmuyqnbkrmiyvevygup.bhxqotgssmnhsolyerz(var2, this.bfojtrodjbbwraanbta.bxlmatrogqhhngijwkl.field_1724.method_7279())
               && bmuyqnbkrmiyvevygup.bhxqotgssmnhsolyerz(var2, this.bvnzxnrttgtcuiychth);
         } else {
            return true;
         }
      }

      public bpzotoruksazpirqayu.bkctflqpmnptkckehdv bfxqezogxjgsojjjzvw(class_1297 var1, class_1799 var2) {
         if (var1 == this.bdnmpewpawwubklrogv
            && var2 == this.bhakcpctwofyjfvhshm
            && this.bmmkgxmjvlxlvmqsszn(var2)
            && this.bfojtrodjbbwraanbta.bxlmatrogqhhngijwkl.field_1724.method_6047() == var2) {
            byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var3 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
            return var3 == null ? null : new bpzotoruksazpirqayu.bkctflqpmnptkckehdv(this, var3, this.bfojtrodjbbwraanbta.bszckwcugsbsuzhekpq(var2));
         } else {
            return null;
         }
      }
   }

   private record bfxqezogxjgsojjjzvw(bpzotoruksazpirqayu.bvvjsfohvxmiundfxqx request, boolean deferred, Object thread, String owner, boolean armed) {
   }

   private record bgwhwihbukxgcmfkmlw(bmvzrzkeketbzabjbig.bkctflqpmnptkckehdv proof, class_1799 stack, class_239 hit, double nativeMax) {
   }

   public static final class bkctflqpmnptkckehdv {
      private final bpzotoruksazpirqayu.benumylyzzmtucdkghr bjmekjpltnauadewrbs;
      private final byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv biljkkveaaswipldzps;
      private final boolean bojtpwbqkwbawaztqsp;

      private bkctflqpmnptkckehdv(bpzotoruksazpirqayu.benumylyzzmtucdkghr var1, byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var2, boolean var3) {
         this.bjmekjpltnauadewrbs = var1;
         this.biljkkveaaswipldzps = var2;
         this.bojtpwbqkwbawaztqsp = var3;
      }

      public void commit() {
         if (this.bojtpwbqkwbawaztqsp && this.bjmekjpltnauadewrbs.bnyczljgrgrtfjswnvo() && bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr(this.biljkkveaaswipldzps)) {
            this.bjmekjpltnauadewrbs.bfojtrodjbbwraanbta.brqbgwbitbzowdfvjsi.benumylyzzmtucdkghr(this.bjmekjpltnauadewrbs.bgpixnerflubedrcuks);
         }
      }
   }

   private record bqvfnbleutdmpguxhqn(
      class_1297 target,
      Object actor,
      Object world,
      Object connection,
      long epoch,
      long generation,
      int slot,
      class_1799 weapon,
      class_1799 shield,
      Object rotationOwner,
      String owner
   ) {
   }

   private record brtrqdjaojhkiehriqq(
      class_1297 target,
      Object actor,
      Object world,
      Object connection,
      long epoch,
      long activation,
      int sourceSlot,
      int createdTick,
      btaomodwytqnozbssan controller,
      com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw owner,
      String settings
   ) {
   }

   private record bsxubcxqdnuuobulofm(
      class_1297 target, Object actor, Object world, Object connection, int slot, class_1799 weapon, bvdixwcecgjwapagaoh.bkctflqpmnptkckehdv policy, int tick
   ) {
   }

   private record bvgzgwrclrwtmyyzdmz(
      bqphhqtohbryyowmcak.bkctflqpmnptkckehdv fall, class_1297 target, bwtxdlnjqpwawhegmmd.bfxqezogxjgsojjjzvw session, long activation
   ) {
   }

   private record bvvjsfohvxmiundfxqx(class_1297 target, Object actor, Object world, Object connection, long activation) {
   }
}
