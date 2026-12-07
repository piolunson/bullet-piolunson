package com.bulletclient.client.module.modules.combat;

import com.bulletclient.client.mixin.KeyMappingAccessor;
import com.bulletclient.client.mixin.LivingEntityAccessor;
import com.bulletclient.client.mixin.LocalPlayerSentStateAccessor;
import com.bulletclient.client.mixin.MinecraftAttackInvoker;
import com.bulletclient.client.mixin.MultiPlayerGameModeAccessor;
import com.bulletclient.client.util.barwsbvjfritxjbzkuk;
import com.bulletclient.client.util.bazocfconrpuzngevyy;
import com.bulletclient.client.util.bbcajhubpjjjivgrnqs;
import com.bulletclient.client.util.bbddbjsdejmpxqyokhn;
import com.bulletclient.client.util.bbjludtzcdgsktxphxe;
import com.bulletclient.client.util.bbrhegaptrijiyhlren;
import com.bulletclient.client.util.bbyqkpbgykuxfyclqxa;
import com.bulletclient.client.util.bcelrbgusqneyedjyxk;
import com.bulletclient.client.util.bclvscjiupdqljjgubw;
import com.bulletclient.client.util.bdbogxrrtsmjzecmpcg;
import com.bulletclient.client.util.bdouxrpiozhfqfxdiem;
import com.bulletclient.client.util.bhlykzwhukwxffliqda;
import com.bulletclient.client.util.bixdjmcqmjqfaeqceiz;
import com.bulletclient.client.util.bjikswzugyxptuioqxe;
import com.bulletclient.client.util.bjosjdfhwlnzargvjfx;
import com.bulletclient.client.util.bmuyqnbkrmiyvevygup;
import com.bulletclient.client.util.bnajuncdednwkyrwmey;
import com.bulletclient.client.util.bnmjftcrgjwclpvhfyc;
import com.bulletclient.client.util.bnmlgijgupuufsboknr;
import com.bulletclient.client.util.borvalxlozrjhuuxjgq;
import com.bulletclient.client.util.bpfwyuydxovvnitmeci;
import com.bulletclient.client.util.brunfjlqjtmxsooqzzx;
import com.bulletclient.client.util.bscbsoeskdkygfawxam;
import com.bulletclient.client.util.bshxgnxuijttnwgyqct;
import com.bulletclient.client.util.bsnlfwozbpxcxqkwyuu;
import com.bulletclient.client.util.bsyjzzrshnzueruampu;
import com.bulletclient.client.util.btaykxshdwqketntxcm;
import com.bulletclient.client.util.btdhuxcmuxpnhrtwtix;
import com.bulletclient.client.util.btgijiflcyrzuvtlifg;
import com.bulletclient.client.util.bujndhomzbyysvfroeu;
import com.bulletclient.client.util.bukivcxuiijvocurgwn;
import com.bulletclient.client.util.buyqnnfipfccvsmjvwp;
import com.bulletclient.client.util.bwhuwxwhsasuqeukpdj;
import com.bulletclient.client.util.bwyxqucrouvbvtureoc;
import com.bulletclient.client.util.byfnjfmkbleuhqaqkar;
import com.bulletclient.client.util.bygpzahkczefkkmewur;
import com.bulletclient.client.util.bynbjgzgcihkvggelze;
import com.bulletclient.client.util.byqbuwazhmkfvahakzg;
import com.bulletclient.client.util.byqzdheuyjzuyzckwpi;
import com.bulletclient.client.util.byulykeufmoxkldhaiw;
import com.bulletclient.client.util.bznjkhxptcwqfojfnmk;
import java.lang.StackWalker.Option;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_10590;
import net.minecraft.class_10707;
import net.minecraft.class_1268;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1301;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_3675;
import net.minecraft.class_3966;
import net.minecraft.class_5134;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;

public class brtrqdjaojhkiehriqq extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static volatile com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq btystfolxyfyyzdrucb;
   private boolean bknejqrozkauvshcipp;
   private boolean bzjupyapamtwdjoxqmt;
   private com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr brrfufjxytmazlcnbkf;
   private String bfmvaiexzsudhmktckr;
   private int bbizuvaoziosfaebcjt = 1;
   private boolean bjwailypctxfslnlmwe = true;
   private boolean bhpqzyswpydtdayuslt;
   private com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn baytvqdxrtcfgbqamry;
   private com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq bjfcyobjrxsgxxdwxfu;
   private com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn bmkyorubdoyguahntqi;
   private long byxsnvxzzabedwrmjyz = -1L;
   private final bscbsoeskdkygfawxam.benumylyzzmtucdkghr bcrzjeqtguemcbrrcae = new bscbsoeskdkygfawxam.benumylyzzmtucdkghr();
   private boolean budptlfctyjckemwucn;
   private boolean bauzavxipnyofeelicg;
   private boolean bnxnjdpqlnvnoiouarg;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgoytqpbkasfbykycjs = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Mace Smash", "mace_smash", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bomqnplrbgyopqvplke = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Shield Break", "shield_break", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bcxgxndhhbbcxcyrlrd = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Mace Follow-Up", "mace_follow_up", true), this.bomqnplrbgyopqvplke::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bjihiaqmruypcxsgtcj = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Stun Slam", "stun_slam", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bghrlbplzwllepqahlr = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Breach", "breach", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhwezstzghzqtclxwdc = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Lunge", "lunge", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bplhdgtyugdracryfgw = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Spear Reach", "spear_reach", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxxgsmyvidevkkoxpxf = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Only Players", true), this::byflkqqorkrhwpqblmm
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bsvspdxglrmujqvuqjm = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Chance", 100.0, 0.0, 100.0, true),
      () -> this.bomqnplrbgyopqvplke.bmwcsftxhkayxvxszyk() || this.bjihiaqmruypcxsgtcj.bmwcsftxhkayxvxszyk() || this.bghrlbplzwllepqahlr.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brszgogrfkdvvsyjsux = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Swap Back", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhxfjocroftmzrcwwgm = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Back Delay", 1.0, 0.0, 5.0, true), this.brszgogrfkdvvsyjsux::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfieodanhmxyuwsrexl = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Charged Only", false),
      () -> this.bomqnplrbgyopqvplke.bmwcsftxhkayxvxszyk() || this.bghrlbplzwllepqahlr.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfrijkxejzlqbghxutl = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Debug", false)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmyoyechgyhzlbequgs = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Smash Fall Dist", 1.5, 1.5, 10.0, false), this.bgoytqpbkasfbykycjs::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brlplmeuayjeynjrmdu = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Require Full Charge", true), this.bgoytqpbkasfbykycjs::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsemswldebkwupzvpdr = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Smart Mace", false),
      () -> this.bgoytqpbkasfbykycjs.bmwcsftxhkayxvxszyk() || this.bbwqsiwnfkiprbdeoza()
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhmnywfvieyhrsboasr = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Lunge Only Air", true), this.bhwezstzghzqtclxwdc::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bicmvmimifigihhqnyk = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Sword Only", true), this.bghrlbplzwllepqahlr::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw baypesftwifvnntguqi = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Damage Check", true), this.bghrlbplzwllepqahlr::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmrgsgeivkjvbsxydty = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Min Gain Percent", 0.0, 0.0, 100.0, false, 1.0),
      () -> this.bghrlbplzwllepqahlr.bmwcsftxhkayxvxszyk() && this.baypesftwifvnntguqi.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwcyxsaxujttkmlwzrh = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Min Breach Level", 0.0, 0.0, 4.0, true), this.bghrlbplzwllepqahlr::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bmnkkttjkjpzhtjvsoq = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Combo Activation", "Always", "Always", "Hold Key"),
      this.bjihiaqmruypcxsgtcj::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq baumerloqnyeukzqsva = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Axe Hold Delay", 4.0, 0.0, 20.0, true), this.bjihiaqmruypcxsgtcj::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpckdcsyoutkkqvnhom = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Prefer Breach", true),
      () -> this.bbwqsiwnfkiprbdeoza() && !this.bsemswldebkwupzvpdr.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdyeattmkgyryhwvgak = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Breach Min Armor", 8.0, 0.0, 30.0, true),
      () -> this.bbwqsiwnfkiprbdeoza() && this.bpckdcsyoutkkqvnhom.bmwcsftxhkayxvxszyk() && !this.bsemswldebkwupzvpdr.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bvpbavapeyrjuwbhusa = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Combo Range", 3.0, 1.0, 6.0, false, 0.25), this::bbwqsiwnfkiprbdeoza
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bmqlibehzqxezwdxufh = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Combo Timeout", 60.0, 5.0, 120.0, true), this::bbwqsiwnfkiprbdeoza
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdcagoekbyiabhuvder = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Combo Charged Only", false), this::bbwqsiwnfkiprbdeoza
   );
   private final bshxgnxuijttnwgyqct blmxiusrvxqabqbxzwm = new bshxgnxuijttnwgyqct();
   private final barwsbvjfritxjbzkuk bvvnvkpzbxfjzdzomix = new barwsbvjfritxjbzkuk();
   private static final StackWalker bzhdekovhqvcoaonnqb = StackWalker.getInstance(Option.RETAIN_CLASS_REFERENCE);
   private static final String bynteyvwwqyblwoeokh = FabricLoader.getInstance()
      .getMappingResolver()
      .mapMethodName("intermediary", "net.minecraft.class_310", "method_1536", "()Z");
   private static final String bluuiquyrxnbqhimaxv = FabricLoader.getInstance()
      .getMappingResolver()
      .mapMethodName("intermediary", "net.minecraft.class_636", "method_2918", "(Lnet/minecraft/class_1657;Lnet/minecraft/class_1297;)V");
   private static final String bqqhzikoresoirpuiav = FabricLoader.getInstance()
      .getMappingResolver()
      .mapMethodName("intermediary", "net.minecraft.class_636", "method_75407", "(Lnet/minecraft/class_12125;)V");
   private final btaykxshdwqketntxcm bmavouzbqhuahgghffg = new btaykxshdwqketntxcm();
   private final buyqnnfipfccvsmjvwp bjpheldrdrcfamecawf = new buyqnnfipfccvsmjvwp();
   private final bpfwyuydxovvnitmeci becvrsyrjjifqodwoha = new bpfwyuydxovvnitmeci();
   private class_1799 byfceqoildjgtrmqfmy;
   private class_1799 bvtghxhpbjalandofex;
   private byfnjfmkbleuhqaqkar.bkctflqpmnptkckehdv bbjnwdahqhdvwexwyhz;
   private int boinvkweauyqhdjqlpb;
   private Object brrtufkqopvfwrapssa;
   private Object bcsayptmquteobpkgqc;
   private Object bbqswxpldesafimdtsg;
   private long bgwtbmopfafpjwvplus;
   private boolean bczpvsylohyyzbgkwja;
   private boolean bhsncswcavjqkbcbwxz;
   private int bdakcdhjudotxrnrirj = -1;
   private int bobkvzzyhqobtygjdzm = -1;
   private int bdgdfcevnutbjmrbxdt = -1;
   private long bjlbfxenoyyrqvntozr = -1L;
   private long bjbptqiykpwbauuykcl = -1L;
   private long bfpqhgsnlhzdmbeofmw = -1L;
   private byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv bvkxrucaxiusempgrwd;
   private long bbfizldkxfrkllmtrpy;
   private com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv bwcgdxltujyouofwvgw = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE;
   private long bdyzlnzkomuloxndycq;
   private com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr bfbwlnwqtzsqcatusxq;
   private boolean bkzxqcjxwjxcpbuqssa;
   private Predicate<class_1297> bfvqymumxlcjqbnnfzv;
   private com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx boyfoskzzdxiacfkxpt;
   private boolean bixsehvcdddeevkxyqw;
   private boolean bshxncvklhptpygrtvb;
   private String bxawwhejgcxwudkgcbm = "";
   private long brvjtilqtjxmybizngz;
   private String bomijnsrvtfkzknfpmb = "waiting for a native source action";
   private final bygpzahkczefkkmewur<class_239, class_1297> blexinjddqglgswxvmc = new bygpzahkczefkkmewur<>();
   private boolean bbjbyhekikdpcefxmtw;
   private boolean bjazigfnzznkhkuqpgd;
   private com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.benumylyzzmtucdkghr bivhsjbfkzvhssohrcq;
   private com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.benumylyzzmtucdkghr bipvuizsyjqyokkkfax;
   private com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.benumylyzzmtucdkghr bdgijpuwaicbzdkdkjd;
   private byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv bbjkkoyihbwasrviumr;
   private bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv bfogcorciqittywcpiy;
   private boolean bzihjlvrtzcsqzpemmx;
   private boolean bwqgxehyrdjrhkamybu;
   private boolean buxyvdqgzmmvsortrmb;
   private boolean bqhaocwarfngeiqvync;
   private boolean bivpuapkyrystanmcvu;
   private static final int bwgiplhgaoaqujklbgg = 40;
   private final IdentityHashMap<class_1309, com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bvgzgwrclrwtmyyzdmz> bacsfgoqwscrczyandd = new IdentityHashMap();
   private Object bnlrqetptyvxsyxilvg;
   private Object bzfhrpufbcuhgxsonha;
   private Object bnanaqgclbkmwmfpsql;
   private long bzfultalqfnpzjtnvlc = -1L;
   private boolean bkfcceabaftbllavteo;
   private boolean bwfrvjveospprothkxt;
   private bpzotoruksazpirqayu.benumylyzzmtucdkghr bxbghiqqdgmulgswwjg;
   private bpzotoruksazpirqayu.bkctflqpmnptkckehdv bpopunmxzqbtvbuzjmx;
   private bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv bnoeirjvbmpcxsouvmh;
   private byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv byjtitamkwqlzdecxtx;
   private String bubxsitratdojyuppqh = "";

   public boolean bbctmugrvnvtazigpzn() {
      return this.bfbwlnwqtzsqcatusxq != null
         || this.bhsncswcavjqkbcbwxz
         || this.bbjbyhekikdpcefxmtw
         || this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.COMBO_AXE;
   }

   public brtrqdjaojhkiehriqq() {
      super(
         "AttributeSwap",
         "Selectable mace, shield, breach, and lunge swaps",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.MACE,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T4_STAT
      );
      btystfolxyfyyzdrucb = this;
   }

   public static com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq bouyontlmnjoxlxdzrq() {
      return btystfolxyfyyzdrucb;
   }

   public static boolean bluacvgjigfvupdhwhz() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var0 = btystfolxyfyyzdrucb;
      return var0 != null
         && (
            var0.bobkvzzyhqobtygjdzm >= 0
               || var0.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
               || var0.bjpheldrdrcfamecawf.bbwfveiccignqpgaccn()
               || var0.bvvnvkpzbxfjzdzomix.bbwfveiccignqpgaccn()
               || var0.bwcgdxltujyouofwvgw != com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
               || var0.boyfoskzzdxiacfkxpt != null
               || var0.bivhsjbfkzvhssohrcq != null
               || var0.bhsncswcavjqkbcbwxz
         );
   }

   public int benumylyzzmtucdkghr(class_1309 var1) {
      this.bymtwfrwuwowjlksjqw();
      com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var2 = com.bulletclient.client.module.modules.combat.mace.bvvjsfohvxmiundfxqx.byvdscgpsajwlqwbmry();
      return this.sameContext()
            && this.bkfknygqovicqjpszfg()
            && this.benumylyzzmtucdkghr(var2, var1)
            && var2.bxkezxdhmutukskxzjk()
            && this.bobkvzzyhqobtygjdzm < 0
            && !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
            && !this.bbjbyhekikdpcefxmtw
            && this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
            && this.bdyoawrbljahdmcyqqi(var1)
            && this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31573(class_3489.field_63257)
            && !this.bxlmatrogqhhngijwkl.field_1724.method_6128()
            && !(this.bxlmatrogqhhngijwkl.field_1724.field_6017 <= Math.max(1.5, var2.fallDistance()))
         ? this.bkctflqpmnptkckehdv(var1, var2)
         : -1;
   }

   public boolean bqxdouncygwwpxwknrt() {
      return this.bknejqrozkauvshcipp
         && this.sameContext()
         && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj
         && this.bkfknygqovicqjpszfg()
         && !bvyofmnwozeeismxipk()
         && this.bobkvzzyhqobtygjdzm < 0
         && !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
         && !this.bbjbyhekikdpcefxmtw
         && this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
         && !this.bcemvkesfeamijzwbec();
   }

   public boolean bkctflqpmnptkckehdv(class_1309 var1, boolean var2) {
      if (btfompmldbwcphupwbq()) {
         return false;
      } else {
         this.bauzavxipnyofeelicg = false;
         int var3 = this.benumylyzzmtucdkghr(var1);
         com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var4 = com.bulletclient.client.module.modules.combat.mace.bvvjsfohvxmiundfxqx.byvdscgpsajwlqwbmry();
         if (var3 >= 0 && this.bkctflqpmnptkckehdv(var4, var1)) {
            boolean var5 = var4 instanceof com.bulletclient.client.module.modules.combat.mace.bqvfnbleutdmpguxhqn
               ? this.bkctflqpmnptkckehdv(var3, var1, var2)
               : this.benumylyzzmtucdkghr(var3, var1, var2);
            if (!var5) {
               return false;
            } else {
               this.bhpqzyswpydtdayuslt = true;
               return true;
            }
         } else {
            return false;
         }
      }
   }

   public boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.mace.bqvfnbleutdmpguxhqn var1, class_1309 var2, int var3) {
      if (var1 != null
         && var1.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && (
            !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
               || this.bxlmatrogqhhngijwkl.field_1724.method_6058() == class_1268.field_5808
                  && this.bxlmatrogqhhngijwkl.field_1724.method_6030().method_31573(class_3489.field_63257)
         )) {
         this.bkzxqcjxwjxcpbuqssa = true;

         boolean var4;
         try {
            this.bymtwfrwuwowjlksjqw();
            if (!this.bbckjzoanbzkqyxkbne()
               || !this.sameContext()
               || !this.bkfknygqovicqjpszfg()
               || btfompmldbwcphupwbq()
               || this.bobkvzzyhqobtygjdzm >= 0
               || this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
               || this.bwcgdxltujyouofwvgw != com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
               || this.bbjbyhekikdpcefxmtw
               || var3 < 0
               || var3 > 8
               || !this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var3).method_31574(class_1802.field_49814)
               || !this.bdyoawrbljahdmcyqqi(var2)
               || !this.benumylyzzmtucdkghr(var1, var2)
               || !bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
               || bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
                  this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
               )) {
               return false;
            }

            this.bauzavxipnyofeelicg = false;
            if (this.bkctflqpmnptkckehdv(var1, var2) && this.bkctflqpmnptkckehdv(var3, var2, false)) {
               this.bhpqzyswpydtdayuslt = true;
               return true;
            }

            var4 = false;
         } finally {
            this.bkzxqcjxwjxcpbuqssa = false;
         }

         return var4;
      } else {
         return false;
      }
   }

   public boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.mace.bqvfnbleutdmpguxhqn var1) {
      return var1 != null
         && this.brrfufjxytmazlcnbkf == var1
         && this.sameContext()
         && (
            this.bobkvzzyhqobtygjdzm >= 0
               || this.bwcgdxltujyouofwvgw != com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
               || this.bvvnvkpzbxfjzdzomix.bbwfveiccignqpgaccn()
         );
   }

   public boolean benumylyzzmtucdkghr(com.bulletclient.client.module.modules.combat.mace.bqvfnbleutdmpguxhqn var1, class_1309 var2, int var3) {
      return this.bkctflqpmnptkckehdv(var1)
         && var1.blnkycjhotsdbmeggss()
         && this.bkfknygqovicqjpszfg()
         && this.bytuwlonxondifmypnq()
         && this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NORMAL
         && this.bfpqhgsnlhzdmbeofmw == this.bxlmatrogqhhngijwkl.field_1724.field_6012
         && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() == var3
         && this.benumylyzzmtucdkghr(var1, var2)
         && this.bdyoawrbljahdmcyqqi(var2)
         && !this.bxlmatrogqhhngijwkl.field_1724.method_75202(this.bxlmatrogqhhngijwkl.field_1724.method_6047(), 0);
   }

   public void benumylyzzmtucdkghr(com.bulletclient.client.module.modules.combat.mace.bqvfnbleutdmpguxhqn var1) {
      if (this.bkctflqpmnptkckehdv(var1)) {
         this.bgmygpftnorwjdxczsq();
      }
   }

   public void bfxqezogxjgsojjjzvw(com.bulletclient.client.module.modules.combat.mace.bqvfnbleutdmpguxhqn var1) {
      if (this.bkctflqpmnptkckehdv(var1)) {
         this.bgnwxtktobqxbadfiuo();
      }
   }

   public void bvvjsfohvxmiundfxqx(com.bulletclient.client.module.modules.combat.mace.bqvfnbleutdmpguxhqn var1) {
      if (var1 != null && this.brrfufjxytmazlcnbkf == var1) {
         this.bhmorngzhhqvjntkfsb();
      }
   }

   private boolean bkctflqpmnptkckehdv(int var1, class_1297 var2, boolean var3) {
      if (!this.bauzavxipnyofeelicg && this.bkctflqpmnptkckehdv(var2, var1)) {
         if ((!var3 || this.bgvblluejcxckkeiogr())
            && !this.bxlmatrogqhhngijwkl.field_1724.method_75202(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1), 0)) {
            if (!this.bdmvtagzavpyabgrtov(var1, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532())) {
               return false;
            } else if ((!var3 || this.bgvblluejcxckkeiogr())
               && !this.bxlmatrogqhhngijwkl.field_1724.method_75202(this.bxlmatrogqhhngijwkl.field_1724.method_6047(), 0)) {
               this.bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NORMAL);
               return true;
            } else {
               bpzotoruksazpirqayu.bkctflqpmnptkckehdv(var2, "PREPARED_WEAPON_CHARGE_DENIED");
               this.bhmorngzhhqvjntkfsb();
               this.bauzavxipnyofeelicg = true;
               return false;
            }
         } else {
            bpzotoruksazpirqayu.bkctflqpmnptkckehdv(var2, "PREPARED_WEAPON_CHARGE_DENIED");
            this.bauzavxipnyofeelicg = true;
            return false;
         }
      } else {
         return false;
      }
   }

   public int bfxqezogxjgsojjjzvw(class_1309 var1) {
      this.bymtwfrwuwowjlksjqw();
      return this.bszckwcugsbsuzhekpq(var1) ? this.bupjcdexpmkvgzzrtxp(var1) : -1;
   }

   public boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var1, class_1309 var2) {
      return this.befdkyxdvwlsgqbwruu(true)
         && !this.btjsmlzrohbeodfjfxb()
         && this.bdyoawrbljahdmcyqqi(var2)
         && this.benumylyzzmtucdkghr((com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr)var1, var2)
         && var1.bwjbdppjxfqtkveswod() > 0
         && (!var1.bthchkftfhxwsqnvxzs() || this.bgvblluejcxckkeiogr())
         && buyqnnfipfccvsmjvwp(var2)
         && this.bsxubcxqdnuuobulofm(var1, var2) >= 0;
   }

   public com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn bvvjsfohvxmiundfxqx(class_1309 var1) {
      com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var2 = com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu();
      if (!this.btjsmlzrohbeodfjfxb()
         && this.bkfknygqovicqjpszfg()
         && var1 != null
         && this.bdyoawrbljahdmcyqqi(var1)
         && this.benumylyzzmtucdkghr((com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr)var2, var1)
         && var2.bwjbdppjxfqtkveswod() > 0
         && (!var2.bthchkftfhxwsqnvxzs() || this.bgvblluejcxckkeiogr())) {
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bssjifcbliuubueddkh var3 = btaomodwytqnozbssan(var1);
         int var4;
         if (var3.state() != bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.NATIVE_READY && var3.state() != bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.RECOVERED_READY) {
            if (!var2.bkwmerqirijgrmxzqen() || var3.state() != bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.WARMUP || !var3.intent()) {
               return null;
            }

            class_1799 var5 = var1.method_5998(var1.method_6058());
            class_10707 var6 = (class_10707)var5.method_58694(class_9334.field_56396);
            if (var6 == null || var3.useTicks() != var6.method_67197() - 1) {
               return null;
            }

            bpzotoruksazpirqayu var7 = bpzotoruksazpirqayu.bnxrmoqujmckcqrgirl();
            if (var7 != null && var7.beqrbmiqlnonhochjrt() != null || this.benumylyzzmtucdkghr(var2, var1)) {
               return null;
            }

            class_1661 var8 = this.bxlmatrogqhhngijwkl.field_1724.method_31548();
            var4 = bscbsoeskdkygfawxam.bkctflqpmnptkckehdv(
               var2::bogltrkimytylbnqqve,
               var1x -> bduerghvnfxovuowvek(var8.method_5438(var1x)),
               var4x -> {
                  class_1799 var5x = var8.method_5438(var4x);
                  return this.bkctflqpmnptkckehdv((class_1297)var1, var4x)
                     && this.bkctflqpmnptkckehdv(var1, var5x, bjikswzugyxptuioqxe.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, var1, var5x), var5);
               }
            );
         } else {
            var4 = this.bsxubcxqdnuuobulofm(var2, var1);
         }

         if (var4 >= 0 && !this.bxlmatrogqhhngijwkl.field_1724.method_75202(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var4), 0)) {
            int var9 = bscbsoeskdkygfawxam.bkqwgsrictoqtiazwbn(
               bwhuwxwhsasuqeukpdj.bvvjsfohvxmiundfxqx(
                  this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var4)
               )
            );
            return var9 == 0 ? null : new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn(this, var1, var2, var4, var9);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private boolean benumylyzzmtucdkghr(com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var1, class_1309 var2) {
      double var3 = var1.bwjxhtlgaikmdypbegd();
      class_243 var5 = this.bxlmatrogqhhngijwkl.field_1724.method_33571();

      for (class_1309 var7 : this.bxlmatrogqhhngijwkl
         .field_1687
         .method_8390(
            class_1309.class,
            this.bxlmatrogqhhngijwkl.field_1724.method_5829().method_1014(var3 + 1.0),
            var6 -> var6 != this.bxlmatrogqhhngijwkl.field_1724
               && var6 != var2
               && var6.method_5863()
               && !var6.method_7325()
               && this.bdyoawrbljahdmcyqqi(var6)
               && this.benumylyzzmtucdkghr((com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr)var1, var6)
               && bkctflqpmnptkckehdv(var6, var5) <= var3
               && buyqnnfipfccvsmjvwp(var6)
         )) {
         int var8 = this.bsxubcxqdnuuobulofm(var1, var7);
         if (var8 >= 0) {
            class_1799 var9 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var8);
            if (!this.bxlmatrogqhhngijwkl.field_1724.method_75202(var9, 0)
               && bscbsoeskdkygfawxam.bkqwgsrictoqtiazwbn(bwhuwxwhsasuqeukpdj.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, var9)) > 0) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean btjsmlzrohbeodfjfxb() {
      return !this.bknejqrozkauvshcipp
         || !this.sameContext()
         || this.bnxnjdpqlnvnoiouarg
         || this.bjfcyobjrxsgxxdwxfu != null
         || this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
         || this.bjpheldrdrcfamecawf.bbwfveiccignqpgaccn()
         || this.bobkvzzyhqobtygjdzm >= 0
         || this.bwcgdxltujyouofwvgw != com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
         || this.bhpqzyswpydtdayuslt
         || this.bfbwlnwqtzsqcatusxq != null
         || this.bvvnvkpzbxfjzdzomix.bbwfveiccignqpgaccn();
   }

   public boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var1) {
      if (var1 != null && !var1.bavjubswhwkvrtoarqs.bngkmnybykltjerwmep(var1.btfuypalpzppewnxgjf)) {
         return false;
      } else {
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var2 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         if (var1 != null
            && this.bknejqrozkauvshcipp
            && this.sameContext()
            && this.bkfknygqovicqjpszfg()
            && this.bxlmatrogqhhngijwkl.field_1724 == var1.bvgiwhrerqzljtcsgsq
            && this.bxlmatrogqhhngijwkl.field_1687 == var1.brbgbtrqazsyjkmkcwg
            && this.bqbgafjgupihxcwndql() == var1.bkoxpeidcfbfwfytfcf
            && var2 != null
            && var2.connection() == var1.bkoxpeidcfbfwfytfcf
            && var1.bvnraghhgskxdajaoen > 0L
            && var2.epoch() == var1.bvnraghhgskxdajaoen
            && this.bxlmatrogqhhngijwkl.field_1724.field_6012 >= var1.bdwjxhkfzawxsysdhfa
            && (long)this.bxlmatrogqhhngijwkl.field_1724.field_6012 - var1.bdwjxhkfzawxsysdhfa < var1.bavjubswhwkvrtoarqs.brejshsjzbwxgakxwpo()
            && var1.bavjubswhwkvrtoarqs == com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu()
            && var1.bavjubswhwkvrtoarqs.blnkycjhotsdbmeggss()
            && var1.birpqleqprxcibweadv.equals(var1.bavjubswhwkvrtoarqs.bbixakrnafnymyfwsat())
            && var1.bdzlinpedntgznmgypj == this.byqnzqztrfgouhsheil()
            && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj
            && this.bdyoawrbljahdmcyqqi(var1.btfuypalpzppewnxgjf)
            && var1.bavjubswhwkvrtoarqs.bdweqfedteebsuatzjt(var1.bejdqdqtqbybbfrkvpz)
            && var1.bavjubswhwkvrtoarqs.bogltrkimytylbnqqve(var1.bxidaylhdvsgfidkuwv)
            && var1.bavjubswhwkvrtoarqs.bogltrkimytylbnqqve(var1.bhwvtekvdmjkjwhymxp)
            && class_1799.method_7973(var1.bejdqdqtqbybbfrkvpz, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1.bxidaylhdvsgfidkuwv))
            && class_1799.method_7973(var1.bvwxwlpibjkzzvrftrd, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1.bhwvtekvdmjkjwhymxp))) {
            int var3 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
            return this.bjfcyobjrxsgxxdwxfu != null && this.bjfcyobjrxsgxxdwxfu.byfyugtmsdjjoyqmaab == var1 && this.bobkvzzyhqobtygjdzm >= 0
               ? var3 == var1.bhwvtekvdmjkjwhymxp && this.bytuwlonxondifmypnq()
               : var3 == var1.bxidaylhdvsgfidkuwv;
         } else {
            return false;
         }
      }
   }

   public int benumylyzzmtucdkghr(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var1) {
      return var1 == null ? 0 : var1.bbzuccjtabrvekwfxlx;
   }

   private boolean bbqqajzkiogkadylwav() {
      return this.bmkyorubdoyguahntqi != null
         && this.bmkyorubdoyguahntqi.bavjubswhwkvrtoarqs.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bcrzjeqtguemcbrrcae
            .bfxqezogxjgsojjjzvw(
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1687,
               this.bqbgafjgupihxcwndql(),
               this.bxlmatrogqhhngijwkl.field_1724.field_6012
            );
   }

   private void bkctflqpmnptkckehdv(
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var1, bscbsoeskdkygfawxam.bkctflqpmnptkckehdv var2
   ) {
      if (var1 != null && this.bmkyorubdoyguahntqi == var1 && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.bcrzjeqtguemcbrrcae
            .bkctflqpmnptkckehdv(
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1687,
               this.bqbgafjgupihxcwndql(),
               this.bxlmatrogqhhngijwkl.field_1724.field_6012,
               var1.bbzuccjtabrvekwfxlx,
               var2
            );
      }
   }

   private com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw bsxubcxqdnuuobulofm(class_1309 var1) {
      com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var2 = com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu();
      if (!this.bomqnplrbgyopqvplke.bmwcsftxhkayxvxszyk()
         || var2 == null
         || !var2.buugagngkenshvqmngx(var1)
         || !this.benumylyzzmtucdkghr((com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr)var2, var1)
         || !btaykxshdwqketntxcm(var1)) {
         return com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw.PASS;
      } else if (this.bbqqajzkiogkadylwav()) {
         return com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw.DENY;
      } else if (buyqnnfipfccvsmjvwp(var1) && (!var2.bthchkftfhxwsqnvxzs() || this.bgvblluejcxckkeiogr())) {
         int var3 = this.bsxubcxqdnuuobulofm(var2, var1);
         if (var3 < 0) {
            int var6 = bscbsoeskdkygfawxam.bkctflqpmnptkckehdv(
               var2::bogltrkimytylbnqqve,
               var1x -> bduerghvnfxovuowvek(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1x)),
               var2x -> this.bkctflqpmnptkckehdv((class_1297)var1, var2x)
            );
            return var6 >= 0
                  && bscbsoeskdkygfawxam.bkqwgsrictoqtiazwbn(
                        bwhuwxwhsasuqeukpdj.bvvjsfohvxmiundfxqx(
                           this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var6)
                        )
                     )
                     == 0
               ? com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw.DENY
               : com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw.PASS;
         } else {
            int var4 = bscbsoeskdkygfawxam.bkqwgsrictoqtiazwbn(
               bwhuwxwhsasuqeukpdj.bvvjsfohvxmiundfxqx(
                  this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var3)
               )
            );
            if (var4 != 0
               && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
               && !this.bxlmatrogqhhngijwkl.field_1724.method_75202(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var3), 0)) {
               byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var5 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
               if (var5 != null && var5.connection() == this.bqbgafjgupihxcwndql() && var5.epoch() > 0L) {
                  this.bmkyorubdoyguahntqi = new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn(
                     this, var1, var2, var3, var4
                  );
                  this.bcrzjeqtguemcbrrcae
                     .benumylyzzmtucdkghr(
                        this.bxlmatrogqhhngijwkl.field_1724,
                        this.bxlmatrogqhhngijwkl.field_1687,
                        this.bqbgafjgupihxcwndql(),
                        this.bxlmatrogqhhngijwkl.field_1724.field_6012
                     );
                  return com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw.RESERVED;
               } else {
                  return com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw.DENY;
               }
            } else {
               return com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw.DENY;
            }
         }
      } else {
         return com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw.DENY;
      }
   }

   public boolean bfxqezogxjgsojjjzvw(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var1) {
      return this.bkctflqpmnptkckehdv(var1, true);
   }

   public boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var1, boolean var2) {
      if (this.bkctflqpmnptkckehdv(var1) && !this.btjsmlzrohbeodfjfxb()) {
         this.baytvqdxrtcfgbqamry = var1;
         return true;
      } else {
         return false;
      }
   }

   public void bklevxlrjkclxvbiyso() {
      this.baytvqdxrtcfgbqamry = null;
      if (this.bmkyorubdoyguahntqi != null
         && (
            this.bxlmatrogqhhngijwkl.field_1724 != this.bmkyorubdoyguahntqi.bvgiwhrerqzljtcsgsq
               || this.bxlmatrogqhhngijwkl.field_1687 != this.bmkyorubdoyguahntqi.brbgbtrqazsyjkmkcwg
               || this.bqbgafjgupihxcwndql() != this.bmkyorubdoyguahntqi.bkoxpeidcfbfwfytfcf
         )) {
         this.bmkyorubdoyguahntqi = null;
      }
   }

   public class_1309 betslunmbmxythiarvs() {
      com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var1 = com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu();
      if (var1 != null && var1.blnkycjhotsdbmeggss() && this.bknejqrozkauvshcipp && this.sameContext() && !this.bnxnjdpqlnvnoiouarg) {
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var2 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         if (this.bmavouzbqhuahgghffg.bhoqwnnkycojqgpyllx()
            && this.brrfufjxytmazlcnbkf == var1
            && this.bmavouzbqhuahgghffg.target() instanceof class_1309 var3
            && !this.bmavouzbqhuahgghffg.bckkgzckssokflycpoy(this.bxlmatrogqhhngijwkl.field_1724.field_6012)
            && this.bzkstwxwvmfnbzwwxya(var3)
            && this.bytuwlonxondifmypnq()
            && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj
            && var1.bbixakrnafnymyfwsat().equals(this.bfmvaiexzsudhmktckr)
            && this.bguajfubwodfyosechy()
            && var2 != null
            && var2.connection() == this.bqbgafjgupihxcwndql()
            && this.byxsnvxzzabedwrmjyz > 0L
            && var2.epoch() == this.byxsnvxzzabedwrmjyz) {
            return var3;
         } else {
            com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var5 = this.bjfcyobjrxsgxxdwxfu != null
               ? this.bjfcyobjrxsgxxdwxfu.byfyugtmsdjjoyqmaab
               : this.baytvqdxrtcfgbqamry;
            return var5 != null && (this.bjfcyobjrxsgxxdwxfu != null || !this.btjsmlzrohbeodfjfxb()) && this.bkctflqpmnptkckehdv(var5)
               ? var5.btfuypalpzppewnxgjf
               : null;
         }
      } else {
         return null;
      }
   }

   public com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm bkmhripepxectcnxltn() {
      class_1309 var1 = null;
      com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var2 = com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu();
      if (var2 != null
         && var2.blnkycjhotsdbmeggss()
         && var2.bmvlfcyjcrtiihjzwwk()
         && this.brrfufjxytmazlcnbkf == var2
         && this.becvrsyrjjifqodwoha.bvzhpeiolzhtmzacwbc() == var2) {
         var1 = this.boljjsjvovrnvdobsdl();
      }

      if (var1 == null && this.bjfcyobjrxsgxxdwxfu != null && this.bkctflqpmnptkckehdv(this.bjfcyobjrxsgxxdwxfu.byfyugtmsdjjoyqmaab)) {
         var1 = this.bjfcyobjrxsgxxdwxfu.byfyugtmsdjjoyqmaab.btfuypalpzppewnxgjf;
      }

      if (var1 == null && this.baytvqdxrtcfgbqamry != null && this.bkctflqpmnptkckehdv(this.baytvqdxrtcfgbqamry)) {
         var1 = this.baytvqdxrtcfgbqamry.btfuypalpzppewnxgjf;
      }

      if (var1 != null && var2 != null && var2.bngkmnybykltjerwmep(var1)) {
         class_243 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_33571();
         class_243 var4 = var1.method_5829().method_1005();
         double var5 = var4.field_1352 - var3.field_1352;
         double var7 = var4.field_1351 - var3.field_1351;
         double var9 = var4.field_1350 - var3.field_1350;
         float var11 = (float)(Math.toDegrees(Math.atan2(var9, var5)) - 90.0);
         float var12 = (float)(-Math.toDegrees(Math.atan2(var7, Math.hypot(var5, var9))));
         return Float.isFinite(var11) && Float.isFinite(var12)
            ? new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bsxubcxqdnuuobulofm(var1, var11, var12)
            : null;
      } else {
         return null;
      }
   }

   public boolean bvvjsfohvxmiundfxqx(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var1) {
      return this.benumylyzzmtucdkghr(var1, true);
   }

   public boolean benumylyzzmtucdkghr(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var1, boolean var2) {
      if (!this.bkctflqpmnptkckehdv(var1)
         || !this.benumylyzzmtucdkghr(var1.btfuypalpzppewnxgjf, var1.bvwxwlpibjkzzvrftrd)
         || !this.bkctflqpmnptkckehdv((class_1297)var1.btfuypalpzppewnxgjf, var1.bhwvtekvdmjkjwhymxp)) {
         return false;
      } else if (!var2) {
         return bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null
            && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null
            && this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var5
            && var5.method_17782() == var1.btfuypalpzppewnxgjf
            && bhlykzwhukwxffliqda.bfxqezogxjgsojjjzvw(
               var1.btfuypalpzppewnxgjf,
               var1.bvgiwhrerqzljtcsgsq.method_36454(),
               var1.bvgiwhrerqzljtcsgsq.method_36455(),
               bfxqezogxjgsojjjzvw(var1.bvgiwhrerqzljtcsgsq, var1.bvwxwlpibjkzzvrftrd)
            );
      } else {
         bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var3 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
         return bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
                  var3,
                  var1.bkoxpeidcfbfwfytfcf,
                  var1.bvgiwhrerqzljtcsgsq,
                  var1.brbgbtrqazsyjkmkcwg,
                  var1.bvgiwhrerqzljtcsgsq.method_23317(),
                  var1.bvgiwhrerqzljtcsgsq.method_23318(),
                  var1.bvgiwhrerqzljtcsgsq.method_23321(),
                  var1.bvgiwhrerqzljtcsgsq.method_5751()
               )
               && bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == var1.bavjubswhwkvrtoarqs
               && (bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null || bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == var1.bavjubswhwkvrtoarqs)
            ? var1.bavjubswhwkvrtoarqs.brtrqdjaojhkiehriqq(var3.yaw(), var3.pitch())
               && bhlykzwhukwxffliqda.benumylyzzmtucdkghr(
                  var1.btfuypalpzppewnxgjf, var3.yaw(), var3.pitch(), bfxqezogxjgsojjjzvw(var1.bvgiwhrerqzljtcsgsq, var1.bvwxwlpibjkzzvrftrd)
               )
            : false;
      }
   }

   public com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq bsxubcxqdnuuobulofm(
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var1
   ) {
      return this.bfxqezogxjgsojjjzvw(var1, true);
   }

   public com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bgwhwihbukxgcmfkmlw bgwhwihbukxgcmfkmlw(
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var1
   ) {
      return this.bvvjsfohvxmiundfxqx(var1, true);
   }

   public com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq bfxqezogxjgsojjjzvw(
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var1, boolean var2
   ) {
      return this.bvvjsfohvxmiundfxqx(var1, var2).dispatch();
   }

   public com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bgwhwihbukxgcmfkmlw bvvjsfohvxmiundfxqx(
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var1, boolean var2
   ) {
      if (!this.btjsmlzrohbeodfjfxb() && !this.bbqqajzkiogkadylwav() && this.benumylyzzmtucdkghr(var1, var2) && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()) {
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var3 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         if (var3 != null && var3.connection() == var1.bkoxpeidcfbfwfytfcf && var3.epoch() == var1.bvnraghhgskxdajaoen && var3.epoch() > 0L) {
            this.bmkyorubdoyguahntqi = var1;
            this.bcrzjeqtguemcbrrcae
               .benumylyzzmtucdkghr(
                  this.bxlmatrogqhhngijwkl.field_1724,
                  this.bxlmatrogqhhngijwkl.field_1687,
                  this.bqbgafjgupihxcwndql(),
                  this.bxlmatrogqhhngijwkl.field_1724.field_6012
               );
            boolean var4 = var1.bavjubswhwkvrtoarqs.bwjbdppjxfqtkveswod() >= 100
               || ThreadLocalRandom.current().nextInt(100) < var1.bavjubswhwkvrtoarqs.bwjbdppjxfqtkveswod();
            if (!var4) {
               this.bkctflqpmnptkckehdv(var1, bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.CHANCE_DENIED);
               return new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bgwhwihbukxgcmfkmlw(
                  bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.CHANCE_DENIED, null
               );
            } else {
               float var5 = bjikswzugyxptuioqxe.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, var1.btfuypalpzppewnxgjf, var1.bvwxwlpibjkzzvrftrd);
               if (!this.bkctflqpmnptkckehdv(var1.btfuypalpzppewnxgjf, var1.bvwxwlpibjkzzvrftrd, var5)) {
                  return new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bgwhwihbukxgcmfkmlw(
                     bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.ABORTED, null
                  );
               } else {
                  com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq var6 = new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq(
                     var1, var2 ? bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs() : null, var3, var5, var2
                  );
                  this.bjfcyobjrxsgxxdwxfu = var6;
                  this.bauzavxipnyofeelicg = false;
                  if (this.bygcbzhhqfasvdhrspw(var1.btfuypalpzppewnxgjf)
                     && !this.bauzavxipnyofeelicg
                     && this.bwcgdxltujyouofwvgw != com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
                     && this.bytuwlonxondifmypnq()
                     && this.bobkvzzyhqobtygjdzm == var1.bhwvtekvdmjkjwhymxp) {
                     this.bhpqzyswpydtdayuslt = true;
                     return new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bgwhwihbukxgcmfkmlw(
                        bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.PREPARED, var6
                     );
                  } else {
                     var6.close();
                     return new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bgwhwihbukxgcmfkmlw(var6.outcome(), null);
                  }
               }
            }
         } else {
            return new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bgwhwihbukxgcmfkmlw(bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.WAIT, null);
         }
      } else {
         return new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bgwhwihbukxgcmfkmlw(bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.WAIT, null);
      }
   }

   public bclvscjiupdqljjgubw bgwhwihbukxgcmfkmlw(class_1309 var1) {
      if (this.bknejqrozkauvshcipp
         && this.sameContext()
         && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj
         && this.bkfknygqovicqjpszfg()
         && this.bdyoawrbljahdmcyqqi(var1)
         && !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
         && !this.bjpheldrdrcfamecawf.bbwfveiccignqpgaccn()
         && this.bobkvzzyhqobtygjdzm < 0) {
         com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var2 = com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu();
         if (!this.bbqqajzkiogkadylwav()
            && this.bomqnplrbgyopqvplke.bmwcsftxhkayxvxszyk()
            && this.bcxgxndhhbbcxcyrlrd.bmwcsftxhkayxvxszyk()
            && this.benumylyzzmtucdkghr((com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr)var2, var1)
            && var2.bwjbdppjxfqtkveswod() > 0
            && (!var2.bthchkftfhxwsqnvxzs() || this.bgvblluejcxckkeiogr())
            && buyqnnfipfccvsmjvwp(var1)) {
            int var3 = this.bsxubcxqdnuuobulofm(var2, var1);
            if (var3 >= 0
               && bbjludtzcdgsktxphxe.bkctflqpmnptkckehdv(var2::bogltrkimytylbnqqve, var1x -> this.bvkwmhzeisgjkjysjrl(var1x))
               && !this.bxlmatrogqhhngijwkl.field_1724.method_75202(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var3), 0)) {
               return bclvscjiupdqljjgubw.shieldAxe(var3);
            }
         }

         com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var7 = com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql();
         if (this.benumylyzzmtucdkghr(var7, var1)
            && var7.bgqtknigguqbujogbbt()
            && this.bsshknuyotiunbabrqe(var7.brzjxuychbnpwrifnvi())
            && (!var7.bpxpyaaxhsgcpnceswg() || this.bgvblluejcxckkeiogr())
            && buyqnnfipfccvsmjvwp(var1)) {
            int var4 = this.bsxubcxqdnuuobulofm(var7, var1);
            double var5 = Math.min(var7.beaceonhclwilzqadjh(), this.bxlmatrogqhhngijwkl.field_1724.method_45325(class_5134.field_47759));
            if (var4 >= 0
               && bkctflqpmnptkckehdv(var1, this.bxlmatrogqhhngijwkl.field_1724.method_33571()) <= var5
               && this.bvkwmhzeisgjkjysjrl(this.bxncoqjatpdqxpxgouc(var1))
               && !this.bxlmatrogqhhngijwkl.field_1724.method_75202(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var4), 0)) {
               return bclvscjiupdqljjgubw.stunAxe(var4);
            }
         }

         return this.bszckwcugsbsuzhekpq(var1) ? bclvscjiupdqljjgubw.mace(this.bupjcdexpmkvgzzrtxp(var1)) : null;
      } else {
         return null;
      }
   }

   public boolean brtrqdjaojhkiehriqq(class_1309 var1) {
      if (this.bcemvkesfeamijzwbec()) {
         return false;
      } else if (!this.sameContext()
         || this.byqnzqztrfgouhsheil() != this.bdakcdhjudotxrnrirj
         || !this.bkfknygqovicqjpszfg()
         || !this.bdyoawrbljahdmcyqqi(var1)) {
         return false;
      } else if (this.bobwzwehhhdsnmvhjhg((class_1297)var1)) {
         return true;
      } else {
         com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var2 = com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql();
         boolean var3 = this.bgoytqpbkasfbykycjs.bmwcsftxhkayxvxszyk() && this.benumylyzzmtucdkghr(var2, var1);
         boolean var4 = false;
         if (var3) {
            for (int var5 = 0; var5 < 9; var5++) {
               class_1799 var6 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var5);
               if (var2.bvnzeoacxveukyzsydh(var5) && !bxdqzobyltkxlokvcvp(var6) && bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, var6) > 0.0) {
                  var4 = true;
                  break;
               }
            }
         }

         return borvalxlozrjhuuxjgq.bkctflqpmnptkckehdv(
            new borvalxlozrjhuuxjgq.bkctflqpmnptkckehdv(
               this.bknejqrozkauvshcipp,
               var3,
               var4,
               !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu() && !this.bjpheldrdrcfamecawf.bbwfveiccignqpgaccn() && this.bobkvzzyhqobtygjdzm < 0
            )
         );
      }
   }

   public boolean bqvfnbleutdmpguxhqn(class_1309 var1) {
      if (this.bknejqrozkauvshcipp
         && this.sameContext()
         && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj
         && this.bptsyfmuldenrdukvkp()
         && !this.bnxnjdpqlnvnoiouarg
         && this.bdyoawrbljahdmcyqqi(var1)
         && this.bivhsjbfkzvhssohrcq == null) {
         com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv var2 = com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv.bfcdnmjvbnbkzilyjxm();
         if (this.bwfrvjveospprothkxt && var2 != null && var2.bmuldcubxcgraziidor() && this.boljjsjvovrnvdobsdl() == var1) {
            return true;
         } else {
            com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var3 = com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql();
            boolean var4 = this.bgoytqpbkasfbykycjs.bmwcsftxhkayxvxszyk() && this.bfxqezogxjgsojjjzvw(var3, var1);
            boolean var5 = var4 && this.benumylyzzmtucdkghr(var3);
            return borvalxlozrjhuuxjgq.bkctflqpmnptkckehdv(
               new borvalxlozrjhuuxjgq.bkctflqpmnptkckehdv(
                  this.bknejqrozkauvshcipp,
                  var4,
                  var5,
                  !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu() && !this.bjpheldrdrcfamecawf.bbwfveiccignqpgaccn() && this.bobkvzzyhqobtygjdzm < 0
               )
            );
         }
      } else {
         return false;
      }
   }

   public boolean bobwzwehhhdsnmvhjhg(class_1297 var1) {
      com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv var2 = com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv.bfcdnmjvbnbkzilyjxm();
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var3 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
      barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var4 = this.bvvnvkpzbxfjzdzomix.bxfvjcwzqazlivkurfm();
      return this.bwfrvjveospprothkxt
         && var2 != null
         && var2.bmuldcubxcgraziidor()
         && this.sameContext()
         && this.bkfknygqovicqjpszfg()
         && this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
         && this.bmavouzbqhuahgghffg.target() == var1
         && !this.bmavouzbqhuahgghffg.bckkgzckssokflycpoy(this.bxlmatrogqhhngijwkl.field_1724.field_6012)
         && this.bguajfubwodfyosechy()
         && this.bytuwlonxondifmypnq()
         && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj
         && this.brrfufjxytmazlcnbkf != null
         && this.brrfufjxytmazlcnbkf.blnkycjhotsdbmeggss()
         && this.brrfufjxytmazlcnbkf.bbixakrnafnymyfwsat().equals(this.bfmvaiexzsudhmktckr)
         && var3 != null
         && var4 != null
         && var3.connection() == this.bqbgafjgupihxcwndql()
         && var3.epoch() == var4.epoch();
   }

   public boolean bgrqwfubfiviudzpilp() {
      return this.bwfrvjveospprothkxt && this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu();
   }

   public class_1309 bqdpqeohaaxcstlgneo() {
      return this.bmavouzbqhuahgghffg.target() instanceof class_1309 var1 && this.bobwzwehhhdsnmvhjhg((class_1297)var1) ? var1 : null;
   }

   public class_1309 boljjsjvovrnvdobsdl() {
      if (this.bknejqrozkauvshcipp
         && this.sameContext()
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
         && !this.bmavouzbqhuahgghffg.bckkgzckssokflycpoy(this.bxlmatrogqhhngijwkl.field_1724.field_6012)
         && this.bmavouzbqhuahgghffg.target() instanceof class_1309 var1
         && this.bdyoawrbljahdmcyqqi(var1)
         && this.bytuwlonxondifmypnq()
         && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj
         && this.brrfufjxytmazlcnbkf != null
         && this.brrfufjxytmazlcnbkf.blnkycjhotsdbmeggss()
         && this.brrfufjxytmazlcnbkf.bbixakrnafnymyfwsat().equals(this.bfmvaiexzsudhmktckr)
         && this.bmavouzbqhuahgghffg
            .bkctflqpmnptkckehdv(
               this.bomqnplrbgyopqvplke.bmwcsftxhkayxvxszyk(),
               this.bcxgxndhhbbcxcyrlrd.bmwcsftxhkayxvxszyk(),
               this.bjihiaqmruypcxsgtcj.bmwcsftxhkayxvxszyk(),
               this.bmavouzbqhuahgghffg.bhoqwnnkycojqgpyllx() || this.bhrjhaignfswvtycwuq()
            )) {
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var4 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var3 = this.bvvnvkpzbxfjzdzomix.bxfvjcwzqazlivkurfm();
         return var4 != null && var3 != null && var4.connection() == this.bqbgafjgupihxcwndql() && var4.epoch() == var3.epoch() ? var1 : null;
      } else {
         return null;
      }
   }

   public boolean btaomodwytqnozbssan(class_1297 var1) {
      return this.betslunmbmxythiarvs() != null && byulykeufmoxkldhaiw.batqmzqcbmuzfjtbnmu(byulykeufmoxkldhaiw.owner(), "TriggerBot")
         ? true
         : bdbogxrrtsmjzecmpcg.bkctflqpmnptkckehdv(this.boljjsjvovrnvdobsdl(), var1, var1 instanceof class_1309, byulykeufmoxkldhaiw.owner());
   }

   public boolean bvgzgwrclrwtmyyzdmz(class_1309 var1) {
      if (btfompmldbwcphupwbq()) {
         return false;
      } else {
         this.bauzavxipnyofeelicg = false;
         if (this.bgwhwihbukxgcmfkmlw(var1) != null
            && this.bygcbzhhqfasvdhrspw(var1)
            && !this.bauzavxipnyofeelicg
            && this.bwcgdxltujyouofwvgw != com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
            && this.bobkvzzyhqobtygjdzm >= 0) {
            this.bwfrvjveospprothkxt = this.bwcgdxltujyouofwvgw
                  == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.COMBO_AXE
               && this.bmavouzbqhuahgghffg.target() == var1;
            this.bhpqzyswpydtdayuslt = true;
            return true;
         } else {
            return false;
         }
      }
   }

   public void bkctflqpmnptkckehdv(bpzotoruksazpirqayu.benumylyzzmtucdkghr var1) {
      this.bxbghiqqdgmulgswwjg = this.bwfrvjveospprothkxt ? var1 : null;
      this.bpopunmxzqbtvbuzjmx = null;
   }

   private boolean bupjcdexpmkvgzzrtxp(class_1799 var1) {
      if (this.bxbghiqqdgmulgswwjg == null) {
         return true;
      } else {
         bpzotoruksazpirqayu.benumylyzzmtucdkghr var2 = this.bxbghiqqdgmulgswwjg.bygcbzhhqfasvdhrspw(var1);
         if (var2 != null && var2.bmmkgxmjvlxlvmqsszn(var1)) {
            this.bxbghiqqdgmulgswwjg = var2;
            return true;
         } else {
            return false;
         }
      }
   }

   private boolean bxncoqjatpdqxpxgouc(class_1799 var1) {
      return this.bxbghiqqdgmulgswwjg == null || this.bxbghiqqdgmulgswwjg.bmmkgxmjvlxlvmqsszn(var1);
   }

   public boolean bowcxqfcmiqxuqqpbbc(class_1297 var1) {
      return this.sameContext()
            && this.bknejqrozkauvshcipp
            && this.bhpqzyswpydtdayuslt
            && this.bfpqhgsnlhzdmbeofmw == this.bxlmatrogqhhngijwkl.field_1724.field_6012
            && this.bytuwlonxondifmypnq()
            && this.brrfufjxytmazlcnbkf != null
            && this.brrfufjxytmazlcnbkf.blnkycjhotsdbmeggss()
            && this.brrfufjxytmazlcnbkf.bbixakrnafnymyfwsat().equals(this.bfmvaiexzsudhmktckr)
            && bduerghvnfxovuowvek(this.bxlmatrogqhhngijwkl.field_1724.method_6047())
         ? this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.COMBO_AXE
               && this.bmavouzbqhuahgghffg.target() == var1
            || this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NORMAL
               && this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw
               && btaykxshdwqketntxcm(var1)
         : false;
   }

   public static void betkwelajfreizblmcx() {
      if (btystfolxyfyyzdrucb == null) {
         new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq();
      } else {
         btystfolxyfyyzdrucb.bucesqkqtpivjgfahau();
      }

      btystfolxyfyyzdrucb.bknejqrozkauvshcipp = false;
   }

   public static void brgxaqvuhsmygaheubw() {
      if (btystfolxyfyyzdrucb != null) {
         btystfolxyfyyzdrucb.bymtwfrwuwowjlksjqw();
      }
   }

   public static void bhckqojyhxidraerpml() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var0 = btystfolxyfyyzdrucb;
      if (var0 != null) {
         var0.bymtwfrwuwowjlksjqw();
         if (var0.bnxnjdpqlnvnoiouarg && var0.bbckjzoanbzkqyxkbne()) {
            try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var1 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("AttributeSwap")) {
               var0.restore();
            }
         }

         if (var0.bknejqrozkauvshcipp && !var0.bnxnjdpqlnvnoiouarg) {
            try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var8 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("AttributeSwap")) {
               var0.btxykcrfqkgyotvisbe();
            }
         }
      }
   }

   public static boolean btfompmldbwcphupwbq() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var0 = btystfolxyfyyzdrucb;
      if (var0 == null) {
         return false;
      } else {
         var0.bymtwfrwuwowjlksjqw();
         return var0.bnxnjdpqlnvnoiouarg && var0.sameContext();
      }
   }

   public static boolean bvyofmnwozeeismxipk() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var0 = btystfolxyfyyzdrucb;
      return var0 != null && var0.bnxnjdpqlnvnoiouarg && var0.sameContext();
   }

   public boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr var1) {
      return var1 != null
         && this.brrfufjxytmazlcnbkf == var1
         && this.sameContext()
         && (
            this.bobkvzzyhqobtygjdzm >= 0
               || this.bwcgdxltujyouofwvgw != com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
               || this.bvvnvkpzbxfjzdzomix.bbwfveiccignqpgaccn()
         );
   }

   @Override
   public boolean blnkycjhotsdbmeggss() {
      this.bymtwfrwuwowjlksjqw();
      return this.bknejqrozkauvshcipp;
   }

   private void bymtwfrwuwowjlksjqw() {
      if (!this.bzjupyapamtwdjoxqmt && this.bxlmatrogqhhngijwkl.method_18854()) {
         this.bzjupyapamtwdjoxqmt = true;

         try {
            com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var1 = com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql();
            com.bulletclient.client.module.modules.combat.mace.benumylyzzmtucdkghr var2 = com.bulletclient.client.module.modules.combat.mace.benumylyzzmtucdkghr.bpbnevvdzfiycsxdwmf();
            com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var3 = com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu();
            com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw var4 = com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw.botveuuasytuxfjhbuf();
            com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var5 = com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh.bjxjvvxrqxexzuzjucd();
            com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var6 = com.bulletclient.client.module.modules.combat.mace.bvvjsfohvxmiundfxqx.byvdscgpsajwlqwbmry();
            boolean var7 = var1 != null && var1.blnkycjhotsdbmeggss();
            boolean var8 = var2 != null && var2.blnkycjhotsdbmeggss();
            boolean var9 = var3 != null && var3.blnkycjhotsdbmeggss();
            boolean var10 = var4 != null && var4.blnkycjhotsdbmeggss();
            boolean var11 = var5 != null && var5.blnkycjhotsdbmeggss();
            boolean var12 = var6 != null && var6.blnkycjhotsdbmeggss() && var6.bxkezxdhmutukskxzjk();
            this.bgoytqpbkasfbykycjs.bdyoawrbljahdmcyqqi(var7 && var1.bnnqzoemtrankgstles());
            this.bghrlbplzwllepqahlr.bdyoawrbljahdmcyqqi(var7 && var1.bqbsjhynbzmaqvuhiwo() || var8);
            this.bjihiaqmruypcxsgtcj.bdyoawrbljahdmcyqqi(var7 && var1.bgqtknigguqbujogbbt());
            this.bomqnplrbgyopqvplke.bdyoawrbljahdmcyqqi(var9);
            this.bcxgxndhhbbcxcyrlrd.bdyoawrbljahdmcyqqi(var9 && var3.blrbvfjeocpajmgwemo());
            this.bhwezstzghzqtclxwdc.bdyoawrbljahdmcyqqi(var10);
            this.bplhdgtyugdracryfgw.bdyoawrbljahdmcyqqi(var11);
            if (var1 != null) {
               this.bmyoyechgyhzlbequgs.bvgzgwrclrwtmyyzdmz(var1.fallDistance());
               this.brlplmeuayjeynjrmdu.bdyoawrbljahdmcyqqi(var1.bpxpyaaxhsgcpnceswg());
               this.bsemswldebkwupzvpdr.bdyoawrbljahdmcyqqi(var1.bfeuzemtatdwqquimch());
               this.bicmvmimifigihhqnyk.bdyoawrbljahdmcyqqi(var1.bwmsvfwryczaqksmlcv());
               this.baypesftwifvnntguqi.bdyoawrbljahdmcyqqi(var1.bfhffzjvcsvzflnafqy());
               this.bmrgsgeivkjvbsxydty.bvgzgwrclrwtmyyzdmz(var1.bvakszlpnphvgrqhyel());
               this.bwcyxsaxujttkmlwzrh.bvgzgwrclrwtmyyzdmz(var1.baxdhoxeeulpdilmjtf());
            }

            if (var4 != null) {
               this.bhmnywfvieyhrsboasr.bdyoawrbljahdmcyqqi(var4.bhhtlwtwkeuklpczgam());
            }

            this.bxxgsmyvidevkkoxpxf
               .bdyoawrbljahdmcyqqi(
                  (!var7 || var1.bmxytgchcxksfotxlzq())
                     && (!var9 || var3.bmxytgchcxksfotxlzq())
                     && (!var11 || var5.bmxytgchcxksfotxlzq())
                     && (!var8 || var2.bmxytgchcxksfotxlzq())
                     && (!var12 || var6.bmxytgchcxksfotxlzq())
               );
            if (var3 != null) {
               this.bsvspdxglrmujqvuqjm.bvgzgwrclrwtmyyzdmz(var9 ? var3.bwjbdppjxfqtkveswod() : 100.0);
               this.bfieodanhmxyuwsrexl.bdyoawrbljahdmcyqqi(var9 && var3.bthchkftfhxwsqnvxzs());
            }

            boolean var13 = var7 || var8 || var9 || var10 || var11 || var12;
            if (var13 != this.bknejqrozkauvshcipp) {
               this.bknejqrozkauvshcipp = var13;
               if (var13) {
                  this.bjxdqckuiesknxsfats();
               } else {
                  this.bucesqkqtpivjgfahau();
               }
            } else if (this.brrfufjxytmazlcnbkf != null
               && (!this.brrfufjxytmazlcnbkf.blnkycjhotsdbmeggss() || !this.brrfufjxytmazlcnbkf.bbixakrnafnymyfwsat().equals(this.bfmvaiexzsudhmktckr))) {
               this.bhmorngzhhqvjntkfsb();
            }
         } finally {
            this.bzjupyapamtwdjoxqmt = false;
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr var1, class_1309 var2) {
      if (!this.benumylyzzmtucdkghr(var1, var2)) {
         return false;
      } else {
         this.brrfufjxytmazlcnbkf = var1;
         this.bfmvaiexzsudhmktckr = var1.bbixakrnafnymyfwsat();
         if (var1 instanceof com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var3) {
            this.bmnkkttjkjpzhtjvsoq.bxlrbwggitbjmynjyzm(var3.brzjxuychbnpwrifnvi());
            this.bvpbavapeyrjuwbhusa.bvgzgwrclrwtmyyzdmz(var3.beaceonhclwilzqadjh());
            this.bmqlibehzqxezwdxufh.bvgzgwrclrwtmyyzdmz(var3.bohrrxodadhqnyicseu());
            this.baumerloqnyeukzqsva.bvgzgwrclrwtmyyzdmz(var3.bdeeowxfcuhbqhxkxul());
         } else if (var1 instanceof com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var4) {
            this.bvpbavapeyrjuwbhusa.bvgzgwrclrwtmyyzdmz(var4.bliwybyhpmmouxogwfy());
            this.bmqlibehzqxezwdxufh.bvgzgwrclrwtmyyzdmz(var4.brejshsjzbwxgakxwpo());
         }

         return true;
      }
   }

   private boolean benumylyzzmtucdkghr(com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr var1, class_1309 var2) {
      return var1 instanceof com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var3 && !var3.bngkmnybykltjerwmep(var2)
         ? false
         : this.bfxqezogxjgsojjjzvw(var1, var2);
   }

   private boolean bfxqezogxjgsojjjzvw(com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr var1, class_1309 var2) {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
            && var1 != null
            && var1.blnkycjhotsdbmeggss()
            && var1.bdweqfedteebsuatzjt(this.bxlmatrogqhhngijwkl.field_1724.method_6047())
            && var1.bogltrkimytylbnqqve(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532())
         ? var2 == null
            || var2 instanceof class_1657
            || !(var1 instanceof com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var3 && var3.bmxytgchcxksfotxlzq())
               && !(var1 instanceof com.bulletclient.client.module.modules.combat.mace.benumylyzzmtucdkghr var4 && var4.bmxytgchcxksfotxlzq())
               && !(var1 instanceof com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var5 && var5.bmxytgchcxksfotxlzq())
               && !(var1 instanceof com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var6 && var6.bmxytgchcxksfotxlzq())
         : false;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bhmorngzhhqvjntkfsb();
      this.brrtufkqopvfwrapssa = this.bxlmatrogqhhngijwkl.field_1724;
      this.bcsayptmquteobpkgqc = this.bxlmatrogqhhngijwkl.field_1687;
      this.bbqswxpldesafimdtsg = this.bqbgafjgupihxcwndql();
      this.bdakcdhjudotxrnrirj = this.byqnzqztrfgouhsheil();
      this.bubxsitratdojyuppqh = "";
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      bujndhomzbyysvfroeu.bimobfjadcpavqmkrgb("controller-disabled");
      this.bhmorngzhhqvjntkfsb();
      if (!this.bvvnvkpzbxfjzdzomix.bbwfveiccignqpgaccn()) {
         this.brrtufkqopvfwrapssa = null;
         this.bcsayptmquteobpkgqc = null;
         this.bbqswxpldesafimdtsg = null;
      }

      this.bdakcdhjudotxrnrirj = -1;
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      bujndhomzbyysvfroeu.bszckwcugsbsuzhekpq("controller-tick", byulykeufmoxkldhaiw.owner());
      if (this.bbckjzoanbzkqyxkbne()) {
         if (this.boyfoskzzdxiacfkxpt != null && !this.bkctflqpmnptkckehdv(this.boyfoskzzdxiacfkxpt)) {
            this.boyfoskzzdxiacfkxpt = null;
         }

         this.bpegilxiikgifwcyfam();
         long var1 = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
         long var3 = bqbzgavkvbetmivgtsf();
         if (this.bobkvzzyhqobtygjdzm >= 0 && !this.bytuwlonxondifmypnq()) {
            this.bhmorngzhhqvjntkfsb();
            this.boayzxcusktlahhgnck("manual selection changed");
         } else if (this.bwcgdxltujyouofwvgw != com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
            && var1 > this.bfpqhgsnlhzdmbeofmw) {
            this.bhmorngzhhqvjntkfsb();
            this.boayzxcusktlahhgnck("unfinished attack cancelled");
         } else {
            if (this.bvvnvkpzbxfjzdzomix.bwpafkljuwyhygpojzm()) {
               this.restore();
            }

            if (!this.bkfknygqovicqjpszfg()) {
               if (this.bobkvzzyhqobtygjdzm >= 0 || this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()) {
                  this.bhmorngzhhqvjntkfsb();
               }
            } else if (this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()) {
               if (!this.bguajfubwodfyosechy() || this.bmavouzbqhuahgghffg.bckkgzckssokflycpoy(var1)) {
                  this.bhmorngzhhqvjntkfsb();
                  this.boayzxcusktlahhgnck("combo ended");
               } else if (!this.bmavouzbqhuahgghffg.bfsplpozvpdpryttges()) {
                  if (this.bmavouzbqhuahgghffg.bforhmpjcdvcsgmrdro() == btaykxshdwqketntxcm.benumylyzzmtucdkghr.MACE_ATTACK) {
                     if (!this.bjpheldrdrcfamecawf.bbwfveiccignqpgaccn()
                        || !(
                           this.bmavouzbqhuahgghffg.target() instanceof class_1309 var7
                              && this.bzkstwxwvmfnbzwwxya(var7)
                              && this.bytuwlonxondifmypnq()
                              && this.bobkvzzyhqobtygjdzm == this.bdgdfcevnutbjmrbxdt
                              && this.bvkwmhzeisgjkjysjrl(this.bdgdfcevnutbjmrbxdt)
                        )) {
                        this.bhmorngzhhqvjntkfsb();
                        this.boayzxcusktlahhgnck("queued mace follow-up lost its target or selection");
                     }
                  } else if (!(
                     this.bmavouzbqhuahgghffg.target() instanceof class_1309 var5
                        && this.bzkstwxwvmfnbzwwxya(var5)
                        && this.bytuwlonxondifmypnq()
                        && (
                           this.bmavouzbqhuahgghffg.bowbyjwdlahookjtrcy(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532())
                              || bduerghvnfxovuowvek(this.bxlmatrogqhhngijwkl.field_1724.method_6047())
                        )
                  )) {
                     this.bhmorngzhhqvjntkfsb();
                     this.boayzxcusktlahhgnck("combo target or weapon changed");
                  } else if (this.bmavouzbqhuahgghffg.bbcnwnsagshdshpfueg(var1) && var3 >= this.bbfizldkxfrkllmtrpy) {
                     int var8 = this.bjbuqboszjjecjhwvtr(var5);
                     if (!this.bvkwmhzeisgjkjysjrl(var8)) {
                        if (this.bvzdhihqccmybhekazd()) {
                           this.boayzxcusktlahhgnck("waiting for mace selection conditions");
                        } else {
                           this.bhmorngzhhqvjntkfsb();
                           this.boayzxcusktlahhgnck("no mace for follow-up");
                        }
                     } else if (this.benumylyzzmtucdkghr(var5, var8) != bscbsoeskdkygfawxam.bfxqezogxjgsojjjzvw.READY) {
                        this.boayzxcusktlahhgnck("waiting for configured native mace contact");
                     } else if (!this.bupjcdexpmkvgzzrtxp(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var8))) {
                        this.boayzxcusktlahhgnck("waiting for the shared spear-to-mace fall opportunity");
                     } else {
                        this.bdgdfcevnutbjmrbxdt = var8;
                        if (this.bmavouzbqhuahgghffg.bkctflqpmnptkckehdv(var5, var1)) {
                           if (!this.bdmvtagzavpyabgrtov(var8, this.bmavouzbqhuahgghffg.originalSlot())
                              || !this.bytuwlonxondifmypnq()
                              || !this.bvkwmhzeisgjkjysjrl(var8)) {
                              this.bhmorngzhhqvjntkfsb();
                              this.boayzxcusktlahhgnck("mace selection was not acquired");
                           } else if (!this.bjpheldrdrcfamecawf
                              .bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var5, var8, var1)) {
                              this.bhmorngzhhqvjntkfsb();
                           } else {
                              this.boayzxcusktlahhgnck("mace selected; waiting for native cooldown and movement before follow-up");
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public boolean bzszyxyyfxuuqsfgisx() {
      if (this.boyfoskzzdxiacfkxpt != null) {
         return this.bfuisouscdsqjebgijf();
      } else if (!this.bjpheldrdrcfamecawf.bbwfveiccignqpgaccn() && this.bivhsjbfkzvhssohrcq != null) {
         return this.bidxgygrcolpktsmenl();
      } else if (!this.bjpheldrdrcfamecawf.bbwfveiccignqpgaccn()) {
         return false;
      } else {
         class_1309 var1 = this.bmavouzbqhuahgghffg.target() instanceof class_1309 var2 ? var2 : null;
         long var20 = this.bxlmatrogqhhngijwkl.field_1724 == null ? -1L : this.bxlmatrogqhhngijwkl.field_1724.field_6012;
         int var4 = this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
         boolean var5 = this.blnkycjhotsdbmeggss()
            && this.sameContext()
            && this.bkfknygqovicqjpszfg()
            && this.bguajfubwodfyosechy()
            && this.bmavouzbqhuahgghffg.bforhmpjcdvcsgmrdro() == btaykxshdwqketntxcm.benumylyzzmtucdkghr.MACE_ATTACK
            && !this.bmavouzbqhuahgghffg.bckkgzckssokflycpoy(var20)
            && var1 != null
            && this.bzkstwxwvmfnbzwwxya(var1)
            && this.bytuwlonxondifmypnq()
            && this.bobkvzzyhqobtygjdzm == this.bdgdfcevnutbjmrbxdt
            && this.bvkwmhzeisgjkjysjrl(this.bdgdfcevnutbjmrbxdt);
         boolean var6 = var5 && this.benumylyzzmtucdkghr(var1, this.bdgdfcevnutbjmrbxdt) == bscbsoeskdkygfawxam.bfxqezogxjgsojjjzvw.READY;
         boolean var7 = var5
            && this.bmavouzbqhuahgghffg.bclvscjiupdqljjgubw(btaykxshdwqketntxcm(var1))
            && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
            && this.bzdujaauewyolitlmvv()
            && this.bxncoqjatpdqxpxgouc(this.bxlmatrogqhhngijwkl.field_1724.method_6047());
         boolean var8 = var6 && this.batqmzqcbmuzfjtbnmu(var1);
         buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv var9 = this.bjpheldrdrcfamecawf
            .bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1, var4, var20, var5, var6, var7, var8);
         if (var9 == buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv.CANCEL) {
            this.bhmorngzhhqvjntkfsb();
            this.boayzxcusktlahhgnck("queued mace follow-up interrupted");
            return false;
         } else if (var9 != buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv.SUBMIT) {
            return false;
         } else {
            double var10 = Math.min(
               this.bvpbavapeyrjuwbhusa.bhjfvyxsgudcgswdbor(),
               bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_6047())
            );
            boolean var12 = this.bkctflqpmnptkckehdv(var1, var10);
            this.bnoeirjvbmpcxsouvmh = var12 ? bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs() : null;
            this.byjtitamkwqlzdecxtx = this.bnoeirjvbmpcxsouvmh == null ? null : bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
            class_746 var13 = this.bxlmatrogqhhngijwkl.field_1724;
            float var14 = var13.method_36454();
            float var15 = var13.method_36455();
            float var16 = var13.method_5791();
            this.bkfcceabaftbllavteo = false;
            this.bjazigfnzznkhkuqpgd = false;
            this.bbjbyhekikdpcefxmtw = true;

            try {
               if (this.bnoeirjvbmpcxsouvmh != null) {
                  var13.method_36456(this.bnoeirjvbmpcxsouvmh.yaw());
                  var13.method_36457(this.bnoeirjvbmpcxsouvmh.pitch());
                  var13.method_5847(this.bnoeirjvbmpcxsouvmh.yaw());
               }

               this.bxlmatrogqhhngijwkl.field_1761.method_2918(var13, var1);
            } finally {
               this.bbjbyhekikdpcefxmtw = false;
               var13.method_36456(var14);
               var13.method_36457(var15);
               var13.method_5847(var16);
               this.bnoeirjvbmpcxsouvmh = null;
               this.byjtitamkwqlzdecxtx = null;
               if (!this.bkfcceabaftbllavteo) {
                  if (this.bjazigfnzznkhkuqpgd && this.bhsncswcavjqkbcbwxz) {
                     this.bvvnvkpzbxfjzdzomix.benumylyzzmtucdkghr(this.bnggrthtqlqmjyqzaxp());
                  }

                  this.bhmorngzhhqvjntkfsb();
               }

               this.bjazigfnzznkhkuqpgd = false;
            }

            if (this.bkfcceabaftbllavteo && this.sameContext()) {
               this.bxlmatrogqhhngijwkl.field_1724.method_6104(class_1268.field_5808);
            } else {
               this.boayzxcusktlahhgnck("follow-up was not submitted");
            }

            return this.bkfcceabaftbllavteo;
         }
      }
   }

   public void boqnikmeyawofemsnxu() {
      this.bhmorngzhhqvjntkfsb();
   }

   public boolean bwxbdufrcrtxbotjxpi() {
      return this.blnkycjhotsdbmeggss() && this.sameContext() && (this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu() || this.bcemvkesfeamijzwbec());
   }

   public boolean bcemvkesfeamijzwbec() {
      return this.bivhsjbfkzvhssohrcq != null
         && this.bkctflqpmnptkckehdv(this.bivhsjbfkzvhssohrcq, false)
         && this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var1
         && var1.method_17782() == this.bivhsjbfkzvhssohrcq.bdxhuqqfhatyujzyvbx;
   }

   public class_1297 bclnnmbcbzmwjqosnrj() {
      if (this.bcemvkesfeamijzwbec()) {
         return this.bivhsjbfkzvhssohrcq.bdxhuqqfhatyujzyvbx;
      } else if (this.blnkycjhotsdbmeggss()
         && this.bknejqrozkauvshcipp
         && this.sameContext()
         && this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
         && this.bmavouzbqhuahgghffg.target() instanceof class_1309 var1
         && this.bzkstwxwvmfnbzwwxya(var1)
         && this.bytuwlonxondifmypnq()
         && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj
         && !this.bmavouzbqhuahgghffg.bckkgzckssokflycpoy(this.bxlmatrogqhhngijwkl.field_1724.field_6012)) {
         return this.becvrsyrjjifqodwoha
                  .bkctflqpmnptkckehdv(
                     this.befdkyxdvwlsgqbwruu((class_1297)var1), this.bwyjfrhhwazhggcfjhb(), this.bkcjafdbmztwzrqonsx(), this.bzymfstipaveficjkmz()
                  )
               == var1
            ? var1
            : null;
      } else {
         return null;
      }
   }

   private bpfwyuydxovvnitmeci.bkctflqpmnptkckehdv befdkyxdvwlsgqbwruu(class_1297 var1) {
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var2 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
      return this.sameContext()
            && var2 != null
            && var2.connection() == this.bqbgafjgupihxcwndql()
            && this.brrfufjxytmazlcnbkf != null
            && this.brrfufjxytmazlcnbkf.blnkycjhotsdbmeggss()
         ? new bpfwyuydxovvnitmeci.bkctflqpmnptkckehdv(
            this.bxlmatrogqhhngijwkl.field_1724,
            this.bxlmatrogqhhngijwkl.field_1687,
            this.bqbgafjgupihxcwndql(),
            var2.epoch(),
            var1,
            this.brrfufjxytmazlcnbkf,
            this.brrfufjxytmazlcnbkf.bbixakrnafnymyfwsat(),
            this.byqnzqztrfgouhsheil(),
            this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )
         : null;
   }

   private bpfwyuydxovvnitmeci.benumylyzzmtucdkghr bwyjfrhhwazhggcfjhb() {
      return new bpfwyuydxovvnitmeci.benumylyzzmtucdkghr(
         this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(), this.bytuwlonxondifmypnq(), this.bhwywlvcruyzpydeqwf()
      );
   }

   private boolean bhwywlvcruyzpydeqwf() {
      if (this.byfceqoildjgtrmqfmy == null) {
         return false;
      } else {
         class_1799 var1 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
         if (class_1799.method_7973(this.byfceqoildjgtrmqfmy, var1)) {
            return true;
         } else if (this.bbjnwdahqhdvwexwyhz != null
            && this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
            && this.bmavouzbqhuahgghffg.target() instanceof class_1297 var2
            && this.becvrsyrjjifqodwoha
                  .bkctflqpmnptkckehdv(
                     this.befdkyxdvwlsgqbwruu(var2),
                     new bpfwyuydxovvnitmeci.benumylyzzmtucdkghr(
                        this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(), this.bytuwlonxondifmypnq(), true
                     ),
                     this.bkcjafdbmztwzrqonsx(),
                     this.bzymfstipaveficjkmz()
                  )
               == var2) {
            class_1799 var5 = var1.method_7972();
            Integer var4 = (Integer)this.byfceqoildjgtrmqfmy.method_58694(class_9334.field_49629);
            if (var4 == null) {
               var5.method_57381(class_9334.field_49629);
            } else {
               var5.method_57379(class_9334.field_49629, var4);
            }

            return byfnjfmkbleuhqaqkar.bkctflqpmnptkckehdv(this.bbjnwdahqhdvwexwyhz, var1.method_7919(), class_1799.method_7973(this.byfceqoildjgtrmqfmy, var5));
         } else {
            return false;
         }
      }
   }

   private String bkcjafdbmztwzrqonsx() {
      if (!(this.becvrsyrjjifqodwoha.bvzhpeiolzhtmzacwbc() instanceof com.bulletclient.client.module.bvvjsfohvxmiundfxqx var1)) {
         return null;
      } else {
         StringBuilder var5 = new StringBuilder();

         for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var4 : var1.brunfjlqjtmxsooqzzx()) {
            var5.append(var4.id()).append('=').append(var4.brlqdiqbzxptcpxnwgb()).append(';');
         }

         return var5.toString();
      }
   }

   private boolean bzymfstipaveficjkmz() {
      Object var1 = this.becvrsyrjjifqodwoha.bvzhpeiolzhtmzacwbc();
      return var1 == com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu()
            && var1 instanceof com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var4
            && var4.bmvlfcyjcrtiihjzwwk()
         || var1 == bpzotoruksazpirqayu.bnxrmoqujmckcqrgirl() && var1 instanceof bpzotoruksazpirqayu var3 && var3.bmvlfcyjcrtiihjzwwk()
         || var1 == com.bulletclient.client.module.modules.combat.benumylyzzmtucdkghr.blepuqwyfdsicahylvr()
            && var1 instanceof com.bulletclient.client.module.modules.combat.benumylyzzmtucdkghr var2
            && var2.bmvlfcyjcrtiihjzwwk();
   }

   private void bxvwuxubsiybgqlsfpb() {
      this.becvrsyrjjifqodwoha.bupjcdexpmkvgzzrtxp();
      this.byfceqoildjgtrmqfmy = null;
      this.bvtghxhpbjalandofex = null;
      this.bbjnwdahqhdvwexwyhz = null;
      this.boinvkweauyqhdjqlpb = 0;
   }

   private void bkctflqpmnptkckehdv(class_1309 var1, int var2) {
      this.bxvwuxubsiybgqlsfpb();
      btaomodwytqnozbssan var3 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
      bwyxqucrouvbvtureoc var4 = bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb();
      if ((
            var3 instanceof bpzotoruksazpirqayu
               || var3 instanceof com.bulletclient.client.module.modules.combat.benumylyzzmtucdkghr
               || var3 instanceof com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw
         )
         && (var4 == null || var4 == var3)) {
         double var5 = Math.min(
            this.bvpbavapeyrjuwbhusa.bhjfvyxsgudcgswdbor(),
            bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_6047())
         );
         if (var3 instanceof com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var7) {
            int var8 = this.bsxubcxqdnuuobulofm(var7, var1);
            if (var8 < 0) {
               return;
            }

            var5 = bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var8));
         }

         if (this.bkctflqpmnptkckehdv(var1, var5)) {
            StringBuilder var10 = new StringBuilder();

            for (com.bulletclient.client.module.setting.bssjifcbliuubueddkh var9 : ((com.bulletclient.client.module.bvvjsfohvxmiundfxqx)var3)
               .brunfjlqjtmxsooqzzx()) {
               var10.append(var9.id()).append('=').append(var9.brlqdiqbzxptcpxnwgb()).append(';');
            }

            if (this.becvrsyrjjifqodwoha
               .bkctflqpmnptkckehdv(
                  this.befdkyxdvwlsgqbwruu((class_1297)var1), var3, var10.toString(), var2, this.bmqlibehzqxezwdxufh.bgchnprwtirmjdwzuhn(), true
               )) {
               this.byfceqoildjgtrmqfmy = this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7972();
               this.bvtghxhpbjalandofex = this.byfceqoildjgtrmqfmy.method_7972();
            }
         }
      }
   }

   private boolean bkctflqpmnptkckehdv(class_1297 var1, double var2) {
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var4 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
      if (this.sameContext()
         && var1 != null
         && Double.isFinite(var2)
         && !(var2 <= 0.0)
         && bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
            var4,
            this.bqbgafjgupihxcwndql(),
            this.bxlmatrogqhhngijwkl.field_1724,
            this.bxlmatrogqhhngijwkl.field_1687,
            this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
            this.bxlmatrogqhhngijwkl.field_1724.method_23318(),
            this.bxlmatrogqhhngijwkl.field_1724.method_23321(),
            this.bxlmatrogqhhngijwkl.field_1724.method_5751()
         )
         && bhlykzwhukwxffliqda.benumylyzzmtucdkghr(var1, var4.yaw(), var4.pitch(), var2)
         && this.btktsyzjpevueiiqpxe(var4.yaw(), var4.pitch())) {
         com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var5 = com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu();
         if (var5 == null
            || !var5.bmvlfcyjcrtiihjzwwk()
            || !var5.bngkmnybykltjerwmep(var1)
            || !var5.brtrqdjaojhkiehriqq(var4.yaw(), var4.pitch())
            || bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() != var5
            || (this.baytvqdxrtcfgbqamry == null || this.baytvqdxrtcfgbqamry.btfuypalpzppewnxgjf != var1)
               && (this.bjfcyobjrxsgxxdwxfu == null || this.bjfcyobjrxsgxxdwxfu.byfyugtmsdjjoyqmaab.btfuypalpzppewnxgjf != var1)
               && (this.brrfufjxytmazlcnbkf != var5 || this.bmavouzbqhuahgghffg.target() != var1 || this.becvrsyrjjifqodwoha.bvzhpeiolzhtmzacwbc() != var5)) {
            com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv var6 = com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv.bfcdnmjvbnbkzilyjxm();
            if (var6 != null && var6.bkctflqpmnptkckehdv(var1, var2)) {
               return true;
            } else {
               barmyywqevseuzkmjfd var7 = barmyywqevseuzkmjfd.btymdqxjkevqtrjoquf();
               if (var7 != null && var7.bvvjsfohvxmiundfxqx(var1, var2)) {
                  return true;
               } else {
                  bpzotoruksazpirqayu var8 = bpzotoruksazpirqayu.bnxrmoqujmckcqrgirl();
                  if (var8 != null && var8.bxgooclidzwohpzvqfu(var1)) {
                     return true;
                  } else {
                     btaomodwytqnozbssan var9 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
                     return var9 instanceof com.bulletclient.client.module.modules.combat.benumylyzzmtucdkghr var10
                           && var10.beloaqdwitadtrfxjvw() == var1
                           && var10.brtrqdjaojhkiehriqq(var4.yaw(), var4.pitch())
                        ? true
                        : this.bclnnmbcbzmwjqosnrj() == var1
                           && this.becvrsyrjjifqodwoha
                              .bkctflqpmnptkckehdv(
                                 this.befdkyxdvwlsgqbwruu(var1),
                                 this.bwyjfrhhwazhggcfjhb(),
                                 this.bkcjafdbmztwzrqonsx(),
                                 this.bzymfstipaveficjkmz(),
                                 var9,
                                 bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb()
                              );
                  }
               }
            }
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private boolean batqmzqcbmuzfjtbnmu(class_1297 var1) {
      double var2 = Math.min(
         this.bvpbavapeyrjuwbhusa.bhjfvyxsgudcgswdbor(),
         bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_6047())
      );
      if (this.bkctflqpmnptkckehdv(var1, var2)) {
         return true;
      } else {
         barmyywqevseuzkmjfd var4 = barmyywqevseuzkmjfd.btymdqxjkevqtrjoquf();
         return !this.bwfrvjveospprothkxt && (var4 == null || !var4.bpskbznkvmhcbkdfnsl(var1))
            ? bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null
               && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null
               && bhlykzwhukwxffliqda.bkctflqpmnptkckehdv(
                  var1, this.bxlmatrogqhhngijwkl.field_1724.method_36454(), this.bxlmatrogqhhngijwkl.field_1724.method_36455(), var2
               )
            : false;
      }
   }

   private boolean btktsyzjpevueiiqpxe(float var1, float var2) {
      if (!(this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw)
         && !this.bmavouzbqhuahgghffg.bhoqwnnkycojqgpyllx()) {
         return true;
      } else {
         com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var3 = com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu();
         return var3 != null && var3.brtrqdjaojhkiehriqq(var1, var2);
      }
   }

   private boolean bzujzkwqutjsgvveokp(class_1297 var1) {
      if (this.bnoeirjvbmpcxsouvmh == null) {
         return true;
      } else {
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var2 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         return this.byjtitamkwqlzdecxtx != null
            && var2 != null
            && var2.connection() == this.byjtitamkwqlzdecxtx.connection()
            && var2.epoch() == this.byjtitamkwqlzdecxtx.epoch()
            && var2.admittedAttackSerial() == this.byjtitamkwqlzdecxtx.admittedAttackSerial()
            && bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs() == this.bnoeirjvbmpcxsouvmh
            && this.btktsyzjpevueiiqpxe(this.bnoeirjvbmpcxsouvmh.yaw(), this.bnoeirjvbmpcxsouvmh.pitch())
            && this.bnoeirjvbmpcxsouvmh.connection() == this.bqbgafjgupihxcwndql()
            && this.bnoeirjvbmpcxsouvmh.player() == this.bxlmatrogqhhngijwkl.field_1724
            && this.bnoeirjvbmpcxsouvmh.level() == this.bxlmatrogqhhngijwkl.field_1687
            && buyqnnfipfccvsmjvwp.bkctflqpmnptkckehdv(
               this.bnoeirjvbmpcxsouvmh,
               this.bxlmatrogqhhngijwkl.field_1724.method_5791(),
               this.bxlmatrogqhhngijwkl.field_1724.method_36455(),
               this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
               this.bxlmatrogqhhngijwkl.field_1724.method_23318(),
               this.bxlmatrogqhhngijwkl.field_1724.method_23321(),
               this.bxlmatrogqhhngijwkl.field_1724.method_5751()
            )
            && bhlykzwhukwxffliqda.benumylyzzmtucdkghr(
               var1,
               this.bnoeirjvbmpcxsouvmh.yaw(),
               this.bnoeirjvbmpcxsouvmh.pitch(),
               Math.min(
                  this.bvpbavapeyrjuwbhusa.bhjfvyxsgudcgswdbor(),
                  bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_6047())
               )
            );
      }
   }

   public double bafzmeqxbklvhojtnvx() {
      return this.bgoytqpbkasfbykycjs.bmwcsftxhkayxvxszyk() ? Math.max(1.5, this.bmyoyechgyhzlbequgs.bhjfvyxsgudcgswdbor()) : 1.5;
   }

   public boolean bimobfjadcpavqmkrgb(class_1297 var1) {
      return this.brlplmeuayjeynjrmdu.bmwcsftxhkayxvxszyk()
         && bnmjftcrgjwclpvhfyc.bssjifcbliuubueddkh(this.bgoytqpbkasfbykycjs.bmwcsftxhkayxvxszyk(), true, this.bszckwcugsbsuzhekpq(var1));
   }

   public boolean brdmrfeixepxqautxdi(class_1297 var1) {
      if (barmyywqevseuzkmjfd.bclvscjiupdqljjgubw(var1)
         && (barmyywqevseuzkmjfd.bziigdqomabhegwdmdh(var1) || bsyjzzrshnzueruampu.bkctflqpmnptkckehdv(barmyywqevseuzkmjfd.bdratrbhkavtflktchi(var1)))
         && this.bszckwcugsbsuzhekpq(var1)
         && var1 instanceof class_1309 var2
         && !btaykxshdwqketntxcm(var2)) {
         int var3 = this.bupjcdexpmkvgzzrtxp(var2);
         return var3 >= 0
            && bwhuwxwhsasuqeukpdj.benumylyzzmtucdkghr(
               this.bxlmatrogqhhngijwkl.field_1724, var2, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var3)
            );
      } else {
         return false;
      }
   }

   public boolean bqvdvpmbaqjnapcphxm(class_1297 var1) {
      return this.bszckwcugsbsuzhekpq(var1) && this.sameContext() && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj;
   }

   public boolean bmxhdmsyyewusypwexs(class_1297 var1) {
      if (!this.bprnrggxkjavxdbroxw(var1)) {
         return false;
      } else {
         barmyywqevseuzkmjfd var2 = barmyywqevseuzkmjfd.btymdqxjkevqtrjoquf();
         bwyxqucrouvbvtureoc var3 = bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb();
         btaomodwytqnozbssan var4 = bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp();
         return var2 != null && (var3 == null || var3 == var2) && (var4 == null || var4 == var2) && (var3 == null || var4 == null);
      }
   }

   public boolean bprnrggxkjavxdbroxw(class_1297 var1) {
      return bsyjzzrshnzueruampu.bkctflqpmnptkckehdv(this.bhvdvppnlbjgaonttre(var1));
   }

   public boolean bdmvtagzavpyabgrtov(class_1297 var1) {
      return Double.isFinite(this.bvdpwmeksstpuskuqac(var1));
   }

   public double bvdpwmeksstpuskuqac(class_1297 var1) {
      return this.bfxqezogxjgsojjjzvw(var1, Double.NaN);
   }

   public double benumylyzzmtucdkghr(class_1297 var1, double var2) {
      return Double.isFinite(var2) && !(var2 < 0.0) ? this.bfxqezogxjgsojjjzvw(var1, var2) : Double.NaN;
   }

   private double bfxqezogxjgsojjjzvw(class_1297 var1, double var2) {
      if (var1 instanceof class_1309 var4
         && this.bknejqrozkauvshcipp
         && this.sameContext()
         && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj
         && this.bdyoawrbljahdmcyqqi(var4)) {
         double var5 = this.bafzmeqxbklvhojtnvx();
         com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv var7 = com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv.bfcdnmjvbnbkzilyjxm();
         if (var7 != null && var7.bmuldcubxcgraziidor()) {
            var5 = Math.max(var5, var7.bfxwwnaoabrmcjrawdw());
         }

         boolean var8 = Double.isNaN(var2) || var2 > var5;
         if (this.boljjsjvovrnvdobsdl() == var4) {
            return var8 ? this.bkctflqpmnptkckehdv(this.brrfufjxytmazlcnbkf, var2) : Double.NaN;
         } else if (!this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
            && !this.bjpheldrdrcfamecawf.bbwfveiccignqpgaccn()
            && this.bobkvzzyhqobtygjdzm < 0
            && this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
            && !this.bbjbyhekikdpcefxmtw) {
            com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var9 = com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql();
            double var10 = var8 && this.bgoytqpbkasfbykycjs.bmwcsftxhkayxvxszyk() && this.bfxqezogxjgsojjjzvw(var9, var4)
               ? this.bkctflqpmnptkckehdv(var9, var2)
               : Double.NaN;
            com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var12 = com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu();
            if (this.bomqnplrbgyopqvplke.bmwcsftxhkayxvxszyk()
               && this.benumylyzzmtucdkghr((com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr)var12, var4)
               && var12.bwjbdppjxfqtkveswod() > 0) {
               double var13 = this.bvvjsfohvxmiundfxqx(var12, var4);
               if (Double.isFinite(var13)) {
                  return var13;
               }
            }

            return var10;
         } else {
            return Double.NaN;
         }
      } else {
         return Double.NaN;
      }
   }

   private boolean benumylyzzmtucdkghr(com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr var1) {
      return Double.isFinite(this.bfxqezogxjgsojjjzvw(var1));
   }

   private double bfxqezogxjgsojjjzvw(com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr var1) {
      return this.bkctflqpmnptkckehdv(var1, Double.NaN);
   }

   private double bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr var1, double var2) {
      if (var1 != null && var1.blnkycjhotsdbmeggss() && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         double var4 = Double.NaN;

         for (int var6 = 0; var6 < 9; var6++) {
            class_1799 var7 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var6);
            boolean var8 = var1 instanceof com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var9
               ? (Double.isNaN(var2) ? var9.bvnzeoacxveukyzsydh(var6) : var9.benumylyzzmtucdkghr(var6, var2) != Integer.MAX_VALUE)
               : var1.bogltrkimytylbnqqve(var6);
            if (var8 && !var7.method_7960() && var7.method_31574(class_1802.field_49814) && !bxdqzobyltkxlokvcvp(var7)) {
               double var11 = bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, var7);
               if (Double.isFinite(var11) && var11 > 0.0) {
                  var4 = Double.isFinite(var4) ? Math.max(var4, var11) : var11;
               }
            }
         }

         return Double.isFinite(var4) ? var4 : Double.NaN;
      } else {
         return Double.NaN;
      }
   }

   private double bvvjsfohvxmiundfxqx(com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr var1, class_1309 var2) {
      class_10707 var3 = var2.method_6115() ? (class_10707)var2.method_5998(var2.method_6058()).method_58694(class_9334.field_56396) : null;
      if (var1 != null && var1.blnkycjhotsdbmeggss() && this.bxlmatrogqhhngijwkl.field_1724 != null && var3 != null) {
         double var4 = Double.NaN;

         for (int var6 = 0; var6 < 9; var6++) {
            class_1799 var7 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var6);
            class_10590 var8 = (class_10590)var7.method_58694(class_9334.field_55878);
            if (var1.bogltrkimytylbnqqve(var6)
               && bduerghvnfxovuowvek(var7)
               && !bxdqzobyltkxlokvcvp(var7)
               && var8 != null
               && bscbsoeskdkygfawxam.bylqppvrivjcegolaag(var8.comp_3602(), var3.comp_3587())) {
               double var9 = bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, var7);
               if (Double.isFinite(var9) && var9 > 0.0) {
                  var4 = Double.isFinite(var4) ? Math.max(var4, var9) : var9;
               }
            }
         }

         return Double.isFinite(var4) ? var4 : Double.NaN;
      } else {
         return Double.NaN;
      }
   }

   private bsyjzzrshnzueruampu.bkctflqpmnptkckehdv bhvdvppnlbjgaonttre(class_1297 var1) {
      if (var1 instanceof class_1309 var2 && this.sameContext()) {
         com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var3 = com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql();
         if (!this.benumylyzzmtucdkghr(var3, var2)) {
            return null;
         } else {
            barmyywqevseuzkmjfd var4 = barmyywqevseuzkmjfd.btymdqxjkevqtrjoquf();
            boolean var5 = this.benumylyzzmtucdkghr(var3);
            return new bsyjzzrshnzueruampu.bkctflqpmnptkckehdv(
               this.blnkycjhotsdbmeggss(),
               this.bgoytqpbkasfbykycjs.bmwcsftxhkayxvxszyk(),
               this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj,
               this.bkfknygqovicqjpszfg(),
               var4 != null && var4.bgwhohbsujpuiemlvcw(var2) && this.bdyoawrbljahdmcyqqi(var2),
               !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
                  && !this.bjpheldrdrcfamecawf.bbwfveiccignqpgaccn()
                  && this.bobkvzzyhqobtygjdzm < 0
                  && this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
                  && !this.bbjbyhekikdpcefxmtw,
               var5,
               false
            );
         }
      } else {
         return null;
      }
   }

   public boolean bylqppvrivjcegolaag(class_1297 var1) {
      if (this.blnkycjhotsdbmeggss()
         && this.sameContext()
         && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj
         && this.bkfknygqovicqjpszfg()
         && var1 instanceof class_1309 var2
         && this.bdyoawrbljahdmcyqqi(var2)
         && this.bfpqhgsnlhzdmbeofmw == this.bxlmatrogqhhngijwkl.field_1724.field_6012
         && this.bwcgdxltujyouofwvgw != com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
         && this.bwcgdxltujyouofwvgw != com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.LUNGE
         && this.bytuwlonxondifmypnq()) {
         class_1799 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
         return !var3.method_7960()
            && !bxdqzobyltkxlokvcvp(var3)
            && (var3.method_31574(class_1802.field_49814) || var3.method_31573(class_3489.field_42611) || var3.method_31573(class_3489.field_42612))
            && this.bkctflqpmnptkckehdv((class_1297)var2, this.bobkvzzyhqobtygjdzm);
      } else {
         return false;
      }
   }

   public boolean bzmjafghqhyoewxwcdt(class_1297 var1) {
      if (var1 instanceof class_1309 var2 && this.bqvdvpmbaqjnapcphxm(var1)) {
         boolean var3 = false;
         boolean var4 = false;
         if (btaykxshdwqketntxcm(var2)) {
            com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var5 = com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql();
            com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var6 = com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu();
            if (this.benumylyzzmtucdkghr(var5, var2) && var5.bgqtknigguqbujogbbt() && (!var5.bpxpyaaxhsgcpnceswg() || this.bgvblluejcxckkeiogr())) {
               int var7 = this.bsxubcxqdnuuobulofm(var5, var2);
               boolean var8 = "Always".equals(var5.brzjxuychbnpwrifnvi()) || this.bxlmatrogqhhngijwkl.field_1690.field_1886.method_1434();
               var3 = this.bkctflqpmnptkckehdv((class_1297)var2, var7)
                  && var8
                  && this.bdyoawrbljahdmcyqqi(var2)
                  && this.bxlmatrogqhhngijwkl.field_1724.method_5739(var2) <= var5.beaceonhclwilzqadjh()
                  && this.bvkwmhzeisgjkjysjrl(this.bxncoqjatpdqxpxgouc(var2));
            }

            if (this.benumylyzzmtucdkghr((com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr)var6, var2)
               && var6.bwjbdppjxfqtkveswod() > 0
               && (!var6.bthchkftfhxwsqnvxzs() || this.bgvblluejcxckkeiogr())) {
               var4 = this.bkctflqpmnptkckehdv((class_1297)var2, this.bsxubcxqdnuuobulofm(var6, var2));
            }
         }

         return brunfjlqjtmxsooqzzx.bkctflqpmnptkckehdv(true, 100, var3, var4);
      } else {
         return false;
      }
   }

   private int bsxubcxqdnuuobulofm(com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr var1, class_1309 var2) {
      return bscbsoeskdkygfawxam.bkctflqpmnptkckehdv(
         var1::bogltrkimytylbnqqve,
         var1x -> bduerghvnfxovuowvek(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1x)),
         var2x -> this.bkctflqpmnptkckehdv((class_1297)var2, var2x)
            && this.benumylyzzmtucdkghr(var2, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var2x))
      );
   }

   private static boolean bqvfnbleutdmpguxhqn(class_1657 var0) {
      return var0 != null && var0.method_7261(0.0F) >= 1.0F;
   }

   private boolean bgvblluejcxckkeiogr() {
      return bqvfnbleutdmpguxhqn(this.bxlmatrogqhhngijwkl.field_1724);
   }

   private boolean bzxsqyoqyczubwrbsly() {
      if (this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.benumylyzzmtucdkghr var5) {
         return var5.bpxpyaaxhsgcpnceswg();
      } else if (this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var4) {
         return var4.bpxpyaaxhsgcpnceswg();
      } else if (this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var3) {
         return var3.bcclkgfgyxynmwjzgvk();
      } else {
         return this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var1
            ? var1.bpxpyaaxhsgcpnceswg()
            : this.brrfufjxytmazlcnbkf == null;
      }
   }

   private boolean bzdujaauewyolitlmvv() {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && !this.bxlmatrogqhhngijwkl.field_1724.method_75202(this.bxlmatrogqhhngijwkl.field_1724.method_6047(), 0)
         && (
            !this.bzxsqyoqyczubwrbsly()
               || this.bmavouzbqhuahgghffg.bnajuncdednwkyrwmey(this.bxlmatrogqhhngijwkl.field_1724.field_6012) && this.bgvblluejcxckkeiogr()
         );
   }

   private boolean bszckwcugsbsuzhekpq(class_1297 var1) {
      if (!(
         var1 instanceof class_1309 var2
            && this.benumylyzzmtucdkghr(com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql(), var2)
      )) {
         return false;
      } else if (!this.blnkycjhotsdbmeggss()
         || !this.bgoytqpbkasfbykycjs.bmwcsftxhkayxvxszyk()
         || !(this.bkfknygqovicqjpszfg() && var1 instanceof class_1309 var3)
         || !this.bdyoawrbljahdmcyqqi(var3)
         || this.bxlmatrogqhhngijwkl.field_1724.method_6128()
         || this.bxlmatrogqhhngijwkl.field_1724.field_6017 <= this.bmyoyechgyhzlbequgs.bhjfvyxsgudcgswdbor()) {
         return false;
      } else if (!this.sameContext()
         || this.byqnzqztrfgouhsheil() != this.bdakcdhjudotxrnrirj
         || !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu() && this.bobkvzzyhqobtygjdzm < 0) {
         int var4 = this.bupjcdexpmkvgzzrtxp(var3);
         if (var4 < 0) {
            return false;
         } else {
            class_1799 var5 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var4);
            return !bxdqzobyltkxlokvcvp(var5)
               && bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, var5) > 0.0
               && bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, var5)
                  .method_76735(this.bxlmatrogqhhngijwkl.field_1724, var3.method_5829(), 0.0)
               && this.bxlmatrogqhhngijwkl.field_1724.method_6057(var3);
         }
      } else {
         return false;
      }
   }

   public boolean byjelzpbojcrbjcccwc(class_1297 var1) {
      bujndhomzbyysvfroeu.bzujzkwqutjsgvveokp("entity-attack-attempt", byulykeufmoxkldhaiw.owner());
      if (btfompmldbwcphupwbq()) {
         bpzotoruksazpirqayu.bkctflqpmnptkckehdv(var1, "CANCELLED_SELECTION_FENCE");
         return false;
      } else {
         this.bqhaocwarfngeiqvync = false;
         this.bauzavxipnyofeelicg = false;
         boolean var2 = this.bygcbzhhqfasvdhrspw(var1);
         if (this.bauzavxipnyofeelicg) {
            bpzotoruksazpirqayu.bkctflqpmnptkckehdv(var1, "PREPARED_WEAPON_REJECTED");
            this.bhmorngzhhqvjntkfsb();
            var2 = false;
         }

         if (this.bobkvzzyhqobtygjdzm < 0 && !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()) {
            this.brrfufjxytmazlcnbkf = null;
            this.bfmvaiexzsudhmktckr = null;
         }

         if (var2) {
            this.bgmygpftnorwjdxczsq();
         }

         return var2;
      }
   }

   private boolean bygcbzhhqfasvdhrspw(class_1297 var1) {
      this.bymtwfrwuwowjlksjqw();
      if (this.bnxnjdpqlnvnoiouarg && this.sameContext()) {
         return false;
      } else if (this.bfbwlnwqtzsqcatusxq != null) {
         if (!this.bsnsgoscledcgljnroo(var1)) {
            this.bhmorngzhhqvjntkfsb();
            return false;
         } else {
            this.bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NORMAL);
            return true;
         }
      } else {
         boolean var2 = this.bbjbyhekikdpcefxmtw;
         boolean var3 = this.bbckjzoanbzkqyxkbne();
         if (this.bnxnjdpqlnvnoiouarg && this.sameContext()) {
            return false;
         } else if (this.bzihjlvrtzcsqzpemmx) {
            return this.bucoluonrhhcgfjnzzy(var1);
         } else if (var3
            && this.bobkvzzyhqobtygjdzm >= 0
            && this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.benumylyzzmtucdkghr
            && this.bytuwlonxondifmypnq()) {
            bpzotoruksazpirqayu.bkctflqpmnptkckehdv(var1, "BREACH_SELECTION_PENDING_RESTORE");
            return false;
         } else {
            if (this.bivhsjbfkzvhssohrcq != null) {
               if (this.bkctflqpmnptkckehdv(this.bivhsjbfkzvhssohrcq, false) && this.bivhsjbfkzvhssohrcq.bdxhuqqfhatyujzyvbx == var1) {
                  if (!var2 && this.bjfcyobjrxsgxxdwxfu == null) {
                     this.bqhaocwarfngeiqvync = true;
                     this.buxyvdqgzmmvsortrmb = this.bivpuapkyrystanmcvu;
                     return false;
                  }
               } else {
                  this.bsnsjdockkqsbxwhjkb();
               }
            }

            if (var3 && this.bkfknygqovicqjpszfg()) {
               if (!(var1 instanceof class_1309 var4 && this.bdyoawrbljahdmcyqqi(var4))) {
                  return !var2 && this.bjfcyobjrxsgxxdwxfu == null;
               } else if (this.bjfcyobjrxsgxxdwxfu != null && !var2) {
                  com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var11 = this.bjfcyobjrxsgxxdwxfu.byfyugtmsdjjoyqmaab;
                  if (var4 != var11.btfuypalpzppewnxgjf
                     || !this.bkctflqpmnptkckehdv(var11)
                     || !this.bkctflqpmnptkckehdv(var4, var11.bvwxwlpibjkzzvrftrd, this.bjfcyobjrxsgxxdwxfu.bnwxdhieebmjcbqlteb)
                     || this.bxlmatrogqhhngijwkl.field_1724.method_75202(var11.bvwxwlpibjkzzvrftrd, 0)
                     || !this.bjfcyobjrxsgxxdwxfu.biifrrjunnyqhwwxhrp()) {
                     return false;
                  } else if (this.bhpqzyswpydtdayuslt
                     && this.bfpqhgsnlhzdmbeofmw == this.bxlmatrogqhhngijwkl.field_1724.field_6012
                     && this.bytuwlonxondifmypnq()
                     && this.bobkvzzyhqobtygjdzm == var11.bhwvtekvdmjkjwhymxp
                     && this.bwcgdxltujyouofwvgw != com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE) {
                     return true;
                  } else if (!this.bkctflqpmnptkckehdv((com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr)var11.bavjubswhwkvrtoarqs, var4)
                     )
                   {
                     return false;
                  } else {
                     return this.bcxgxndhhbbcxcyrlrd.bmwcsftxhkayxvxszyk()
                           && this.bkctflqpmnptkckehdv(var4, btaykxshdwqketntxcm.bkctflqpmnptkckehdv.SHIELD_BREAK)
                        ? true
                        : this.benumylyzzmtucdkghr(var11.bhwvtekvdmjkjwhymxp, var4, var11.bavjubswhwkvrtoarqs.bthchkftfhxwsqnvxzs());
                  }
               } else {
                  boolean var5 = false;
                  boolean var6 = this.bhpqzyswpydtdayuslt
                     && this.bfpqhgsnlhzdmbeofmw == this.bxlmatrogqhhngijwkl.field_1724.field_6012
                     && this.bytuwlonxondifmypnq()
                     && this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw
                     && (
                        this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.COMBO_AXE
                              && this.bmavouzbqhuahgghffg.target() == var4
                           || this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NORMAL
                              && this.bmkyorubdoyguahntqi != null
                              && this.bmkyorubdoyguahntqi.btfuypalpzppewnxgjf == var4
                     );
                  boolean var7 = bscbsoeskdkygfawxam.bkctflqpmnptkckehdv(true, var2, byulykeufmoxkldhaiw.owner());
                  if (var6
                     || !var7
                     || !(this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw)
                     || !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu() && !this.bjpheldrdrcfamecawf.bbwfveiccignqpgaccn()) {
                     if (!var6 && var7) {
                        com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw var8 = this.bsxubcxqdnuuobulofm(var4);
                        if (var8 == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw.DENY) {
                           return false;
                        }

                        var5 = var8 == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw.RESERVED;
                     }

                     if (bpzotoruksazpirqayu.bgfnbmapexybopiwsny(var4)) {
                        if (var2 || this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu() || this.bobkvzzyhqobtygjdzm >= 0 || !this.brdmrfeixepxqautxdi(var4)) {
                           return false;
                        } else if (!this.bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql(), var4)
                           )
                         {
                           return false;
                        } else if (!this.bkctflqpmnptkckehdv(this.bupjcdexpmkvgzzrtxp(var4), var4)) {
                           return false;
                        } else {
                           bpzotoruksazpirqayu.blyosljivckuietwish(var4);
                           return true;
                        }
                     } else if (var2) {
                        if (this.bguajfubwodfyosechy()
                           && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
                           && this.bzujzkwqutjsgvveokp(var4)
                           && this.bzdujaauewyolitlmvv()
                           && this.bmavouzbqhuahgghffg.bclvscjiupdqljjgubw(btaykxshdwqketntxcm(var4))
                           && this.bmavouzbqhuahgghffg.bforhmpjcdvcsgmrdro() == btaykxshdwqketntxcm.benumylyzzmtucdkghr.MACE_ATTACK
                           && var4 == this.bmavouzbqhuahgghffg.target()
                           && this.bhxqotgssmnhsolyerz(var4)
                           && this.bytuwlonxondifmypnq()
                           && this.bobkvzzyhqobtygjdzm == this.bdgdfcevnutbjmrbxdt
                           && this.bvkwmhzeisgjkjysjrl(this.bdgdfcevnutbjmrbxdt)
                           && this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31574(class_1802.field_49814)
                           && this.bkctflqpmnptkckehdv((class_1297)var4, this.bdgdfcevnutbjmrbxdt)) {
                           this.bpopunmxzqbtvbuzjmx = null;
                           if (!this.bxncoqjatpdqxpxgouc(this.bxlmatrogqhhngijwkl.field_1724.method_6047())) {
                              return false;
                           } else {
                              if (this.bxbghiqqdgmulgswwjg != null) {
                                 this.bpopunmxzqbtvbuzjmx = this.bxbghiqqdgmulgswwjg
                                    .bfxqezogxjgsojjjzvw(var4, this.bxlmatrogqhhngijwkl.field_1724.method_6047());
                                 if (this.bpopunmxzqbtvbuzjmx == null) {
                                    return false;
                                 }
                              }

                              this.bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.COMBO_MACE);
                              return true;
                           }
                        } else {
                           this.bhmorngzhhqvjntkfsb();
                           return false;
                        }
                     } else {
                        if (this.bmavouzbqhuahgghffg.bowbyjwdlahookjtrcy(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532())) {
                           this.bhmorngzhhqvjntkfsb();
                        }

                        if (this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()) {
                           if (var4 != this.bmavouzbqhuahgghffg.target()) {
                              this.bhmorngzhhqvjntkfsb();
                           } else if (this.bjpheldrdrcfamecawf.bbwfveiccignqpgaccn()) {
                              this.bjpheldrdrcfamecawf.bupjcdexpmkvgzzrtxp();
                              this.bmavouzbqhuahgghffg.bupjcdexpmkvgzzrtxp();
                              this.bwfrvjveospprothkxt = false;
                              this.bxbghiqqdgmulgswwjg = null;
                              this.bpopunmxzqbtvbuzjmx = null;
                              this.bdgdfcevnutbjmrbxdt = -1;
                              this.bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NORMAL);
                           }

                           return true;
                        } else if (this.bobkvzzyhqobtygjdzm >= 0) {
                           if (this.bytuwlonxondifmypnq()) {
                              this.bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NORMAL);
                           }

                           return true;
                        } else {
                           boolean var12 = !this.bomqnplrbgyopqvplke.bmwcsftxhkayxvxszyk() || this.buwkfnpolylvnodmqxw();
                           if (var5 && !var12) {
                              this.bkctflqpmnptkckehdv(this.bmkyorubdoyguahntqi, bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.CHANCE_DENIED);
                              return false;
                           } else if (this.bomqnplrbgyopqvplke.bmwcsftxhkayxvxszyk()
                              && this.bcxgxndhhbbcxcyrlrd.bmwcsftxhkayxvxszyk()
                              && var12
                              && this.bidrdodlezthjxueijk()
                              && this.bkctflqpmnptkckehdv(
                                 (com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr)com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu(),
                                 var4
                              )
                              && this.bkctflqpmnptkckehdv(var4, btaykxshdwqketntxcm.bkctflqpmnptkckehdv.SHIELD_BREAK)) {
                              return true;
                           } else if (this.bjihiaqmruypcxsgtcj.bmwcsftxhkayxvxszyk()
                              && this.bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql(), var4)
                              && this.btewvctgzwuxdhjclwb(var4)) {
                              return true;
                           } else {
                              com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var9 = com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu();
                              if (this.bomqnplrbgyopqvplke.bmwcsftxhkayxvxszyk()
                                 && var9 != null
                                 && var9.bkctflqpmnptkckehdv(byulykeufmoxkldhaiw.btwockaufchpbzjhfrp("AttributeSwap"), var4)
                                 && var12
                                 && this.bidrdodlezthjxueijk()
                                 && buyqnnfipfccvsmjvwp(var4)
                                 && this.bkctflqpmnptkckehdv((com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr)var9, var4)
                                 && this.bkctflqpmnptkckehdv(bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, var4), var4)) {
                                 return true;
                              } else if (this.bhchzcpptyvoksmewkr(var4)) {
                                 return true;
                              } else if (this.bqhaocwarfngeiqvync) {
                                 return false;
                              } else if (this.bgoytqpbkasfbykycjs.bmwcsftxhkayxvxszyk()
                                 && (this.bqbgeaeoacrfzjohqnm() || this.brdmrfeixepxqautxdi(var4))
                                 && this.bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql(), var4)
                                 && this.bkctflqpmnptkckehdv(this.bupjcdexpmkvgzzrtxp(var4), var4)) {
                                 return true;
                              } else if (this.bghrlbplzwllepqahlr.bmwcsftxhkayxvxszyk()
                                 && com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql() != null
                                 && com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql().bqbsjhynbzmaqvuhiwo()
                                 && this.bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql(), var4)
                                 && this.btktsyzjpevueiiqpxe(var4)) {
                                 return true;
                              } else {
                                 if (this.bxdqzobyltkxlokvcvp(var4)) {
                                    if (!this.bkctflqpmnptkckehdv(
                                       com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql(), var4
                                    )) {
                                       return true;
                                    }

                                    int var10 = this.bduerghvnfxovuowvek(var4);
                                    if (var10 >= 0 && var10 != this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()) {
                                       this.bkctflqpmnptkckehdv(var10, var4);
                                    }
                                 }

                                 return true;
                              }
                           }
                        }
                     }
                  } else {
                     return false;
                  }
               }
            } else {
               return !var2 && this.bjfcyobjrxsgxxdwxfu == null;
            }
         }
      }
   }

   private boolean bnmlsnwdgcuuxyicwlz() {
      return this.bbjbyhekikdpcefxmtw
         && this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.COMBO_MACE
         && !this.bmavouzbqhuahgghffg.bhoqwnnkycojqgpyllx()
         && this.bxlmatrogqhhngijwkl.method_18854();
   }

   public void bmmkgxmjvlxlvmqsszn(class_1297 var1) {
      if (this.bnmlsnwdgcuuxyicwlz() && this.bmavouzbqhuahgghffg.target() == var1) {
         this.bjazigfnzznkhkuqpgd = true;
         if (this.bhsncswcavjqkbcbwxz && this.bytuwlonxondifmypnq()) {
            this.bvvnvkpzbxfjzdzomix.bkctflqpmnptkckehdv(this.bnggrthtqlqmjyqzaxp(), Thread.currentThread(), true);
         }
      }
   }

   public void bekojfbgwtaepmklxhk(class_1297 var1) {
      if (!this.bnmlsnwdgcuuxyicwlz() || this.bmavouzbqhuahgghffg.target() == var1 && this.bjazigfnzznkhkuqpgd) {
         this.bxgvbciobrmehilaocd();
      }
   }

   public void bxgvbciobrmehilaocd() {
      if (this.bhsncswcavjqkbcbwxz) {
         this.bvvnvkpzbxfjzdzomix.benumylyzzmtucdkghr(this.bnggrthtqlqmjyqzaxp());
      }

      this.bhsncswcavjqkbcbwxz = false;
      this.bvvnvkpzbxfjzdzomix.bpmsogbcdjhleerrnsb();
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var1 = this.bwcgdxltujyouofwvgw;
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var2 = this.bvkxrucaxiusempgrwd;
      this.bvkxrucaxiusempgrwd = null;
      if (var1 != com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
         && var1 != com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.LUNGE) {
         this.bwcgdxltujyouofwvgw = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE;
         if (this.sameContext() && this.bytuwlonxondifmypnq()) {
            this.bkctflqpmnptkckehdv(var1, var2);
            if ((
                  var1 == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.COMBO_AXE
                     || var1 == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.COMBO_MACE
               )
               && !bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr(var2)) {
               this.bhmorngzhhqvjntkfsb();
               this.boayzxcusktlahhgnck("combo attack packet was not admitted");
            } else {
               if (var1 == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.COMBO_MACE && this.bpopunmxzqbtvbuzjmx != null
                  )
                {
                  this.bpopunmxzqbtvbuzjmx.commit();
                  this.bpopunmxzqbtvbuzjmx = null;
               }

               if (this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw
                  && (
                     var1 == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.COMBO_AXE
                        || var1 == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NORMAL
                  )
                  && bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr(var2)) {
                  this.bkctflqpmnptkckehdv(this.bmkyorubdoyguahntqi, bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.SUBMITTED);
               }

               if (var1 == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.COMBO_AXE) {
                  if (this.byfceqoildjgtrmqfmy != null
                     && this.bmavouzbqhuahgghffg.target() instanceof class_1297 var3
                     && this.becvrsyrjjifqodwoha
                           .bkctflqpmnptkckehdv(
                              this.befdkyxdvwlsgqbwruu(var3),
                              new bpfwyuydxovvnitmeci.benumylyzzmtucdkghr(
                                 this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(), this.bytuwlonxondifmypnq(), true
                              ),
                              this.bkcjafdbmztwzrqonsx(),
                              this.bzymfstipaveficjkmz()
                           )
                        == var3) {
                     this.bbjnwdahqhdvwexwyhz = byfnjfmkbleuhqaqkar.benumylyzzmtucdkghr(this.byfceqoildjgtrmqfmy.method_7919(), this.boinvkweauyqhdjqlpb, true);
                  }

                  int var5 = this.bmavouzbqhuahgghffg.bhoqwnnkycojqgpyllx() ? 0 : this.baumerloqnyeukzqsva.bgchnprwtirmjdwzuhn();
                  this.bmavouzbqhuahgghffg.benumylyzzmtucdkghr(this.bxlmatrogqhhngijwkl.field_1724.field_6012, var5);
                  this.bbfizldkxfrkllmtrpy = bqbzgavkvbetmivgtsf() + Math.max(0L, var5) * 50L;
                  if (this.bmavouzbqhuahgghffg.bfsplpozvpdpryttges()) {
                     this.bninedywgyvfiqdkajd();
                  }

                  this.boayzxcusktlahhgnck("axe attack submitted; waiting for mace");
               } else {
                  this.bninedywgyvfiqdkajd();
                  if (var1 == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.COMBO_MACE) {
                     this.bkfcceabaftbllavteo = this.bbjbyhekikdpcefxmtw;
                     this.bxvwuxubsiybgqlsfpb();
                     this.bmavouzbqhuahgghffg.bupjcdexpmkvgzzrtxp();
                     this.bwfrvjveospprothkxt = false;
                     this.bxbghiqqdgmulgswwjg = null;
                     this.bpopunmxzqbtvbuzjmx = null;
                     this.bdgdfcevnutbjmrbxdt = -1;
                     this.boayzxcusktlahhgnck("mace follow-up submitted");
                  }
               }
            }
         } else {
            this.bhmorngzhhqvjntkfsb();
         }
      }
   }

   public boolean bkrodexqtfkvzxafeen() {
      return this.blnkycjhotsdbmeggss() && this.bplhdgtyugdracryfgw.bmwcsftxhkayxvxszyk();
   }

   public double bhlnjkjecynkkuuajfo(class_1297 var1) {
      com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var2 = com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh.bjxjvvxrqxexzuzjucd();
      return this.bkrodexqtfkvzxafeen()
            && this.sameContext()
            && this.bkfknygqovicqjpszfg()
            && var1 instanceof class_1309 var3
            && this.bdyoawrbljahdmcyqqi(var3)
            && this.benumylyzzmtucdkghr(var2, var3)
            && bcelrbgusqneyedjyxk.bghnyqmsipbfbcztnyh(this.bxlmatrogqhhngijwkl.field_1724.method_6047())
         ? Math.min(
            var2.bpeyalvsrmqboupfsby(),
            bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_6047())
               .method_76739(this.bxlmatrogqhhngijwkl.field_1724)
         )
         : 0.0;
   }

   public com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr benumylyzzmtucdkghr(Predicate<class_1297> var1) {
      return this.bkctflqpmnptkckehdv(var1, false);
   }

   public com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr bfxqezogxjgsojjjzvw(Predicate<class_1297> var1) {
      return this.bkctflqpmnptkckehdv(var1, true);
   }

   public com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr bkctflqpmnptkckehdv(
      Predicate<class_1297> var1, Predicate<class_1799> var2
   ) {
      return this.bkctflqpmnptkckehdv(var1, true, var2);
   }

   private com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr bkctflqpmnptkckehdv(Predicate<class_1297> var1, boolean var2) {
      return this.bkctflqpmnptkckehdv(var1, var2, var0 -> true);
   }

   private com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr bkctflqpmnptkckehdv(
      Predicate<class_1297> var1, boolean var2, Predicate<class_1799> var3
   ) {
      com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var4 = com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh.bjxjvvxrqxexzuzjucd();
      if (var4 != null && var4.bubpbptbxpphopdakev()) {
         return this.benumylyzzmtucdkghr(var1, var2, var3);
      } else {
         this.bomijnsrvtfkzknfpmb = "another action owns the weapon or the native packet phase is not ready";
         if (!var2 || this.bkctflqpmnptkckehdv(var4) && this.boyfoskzzdxiacfkxpt == null) {
            if (this.bkrodexqtfkvzxafeen()
               && this.sameContext()
               && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj
               && this.bkfknygqovicqjpszfg()
               && var1 != null
               && var3 != null
               && this.bobkvzzyhqobtygjdzm < 0
               && !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
               && this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
               && !this.bbjbyhekikdpcefxmtw
               && this.bfbwlnwqtzsqcatusxq == null
               && (this.boyfoskzzdxiacfkxpt == null || this.bixsehvcdddeevkxyqw)
               && this.benumylyzzmtucdkghr(var4, null)
               && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
               && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
                  this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
               )) {
               Predicate var5 = var3x -> var3x instanceof class_1309 var4x
                  && this.bdyoawrbljahdmcyqqi(var4x)
                  && this.benumylyzzmtucdkghr(var4, var4x)
                  && var1.test(var3x);
               bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv var6 = bcelrbgusqneyedjyxk.benumylyzzmtucdkghr(
                  this.bxlmatrogqhhngijwkl.field_1724,
                  this.bxlmatrogqhhngijwkl.field_1724.method_6047(),
                  this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(),
                  var5
               );
               if (var6 == null) {
                  this.bomijnsrvtfkzknfpmb = "no permitted current spear contact or sent rotation";
                  this.boayzxcusktlahhgnck(
                     bcelrbgusqneyedjyxk.bghnyqmsipbfbcztnyh(this.bxlmatrogqhhngijwkl.field_1724.method_6047())
                        ? "Spear Reach needs a permitted native spear contact"
                        : "Spear Reach needs a held spear"
                  );
                  return null;
               } else if (!(
                  bcelrbgusqneyedjyxk.bqvfnbleutdmpguxhqn(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_6047()) instanceof class_3966 var8
                     && var8.method_17782() == var6.target()
               )) {
                  return null;
               } else if (!this.bpzotoruksazpirqayu(var6.target())) {
                  this.bomijnsrvtfkzknfpmb = "AlwaysCrit is waiting for a permitted critical attack";
                  return null;
               } else {
                  boolean var9 = "Best Damage".equals(var4.bclwdrvtplzlvhqsiyh());
                  boolean var10 = true;
                  ArrayList var11 = new ArrayList();
                  String var12 = null;
                  int var13 = 0;
                  int var14 = -1;

                  for (int var15 = 0; var15 < 9; var15++) {
                     class_1799 var16 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var15);
                     if (var4.bogltrkimytylbnqqve(var15)
                        && var4.bucoluonrhhcgfjnzzy(var16)
                        && !bxdqzobyltkxlokvcvp(var16)
                        && var16.method_58694(class_9334.field_64680) == null) {
                        var13++;
                        if (var2 ? !this.bkctflqpmnptkckehdv(var4, var6, var15, var16) : !this.benumylyzzmtucdkghr(var4, var6, var15, var16)) {
                           if (var12 == null) {
                              var12 = "damage slot "
                                 + (var15 + 1)
                                 + ": raw="
                                 + ((LivingEntityAccessor)this.bxlmatrogqhhngijwkl.field_1724).bullet$getAttackStrengthTicker()
                                 + ", nativeDelay="
                                 + this.bxlmatrogqhhngijwkl.field_1724.method_7279()
                                 + ", min="
                                 + Math.max(var4.bpxpyaaxhsgcpnceswg() ? 1.0F : 0.0F, (Float)var16.method_58695(class_9334.field_63635, 0.0F))
                                 + ", nativeDenied="
                                 + this.bxlmatrogqhhngijwkl.field_1724.method_75202(var16, 0)
                                 + ", contact="
                                 + this.bfxqezogxjgsojjjzvw(var4, var6, var15, var16);
                           }
                        } else if (!var3.test(var16)) {
                           if (var12 == null) {
                              var12 = "damage slot " + (var15 + 1) + ": waiting for automatic attack conditions";
                           }
                        } else {
                           if (var14 < 0) {
                              var14 = var15;
                           }

                           double var17 = var9
                              ? bjikswzugyxptuioqxe.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, var6.target(), var16)
                              : this.bkctflqpmnptkckehdv(var6.target(), var16);
                           if (var9 && !Double.isFinite(var17)) {
                              var10 = false;
                           }

                           var11.add(new bukivcxuiijvocurgwn.bkctflqpmnptkckehdv(var15, var17));
                        }
                     }
                  }

                  int var19 = var10 ? bukivcxuiijvocurgwn.biwzzcptwarlwsbpttu(var11) : -1;
                  if (var19 < 0 && !var9) {
                     var19 = var14;
                  }

                  if (var19 >= 0) {
                     class_1799 var20 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var19);
                     float var21 = this.bkctflqpmnptkckehdv(var4, var20, var2);
                     return !this.bkctflqpmnptkckehdv(var4, var20, var21, var2)
                        ? null
                        : new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr(
                           var6,
                           this.bdyzlnzkomuloxndycq,
                           this.bdakcdhjudotxrnrirj,
                           var19,
                           var20,
                           var4.bbixakrnafnymyfwsat(),
                           this.bkctflqpmnptkckehdv(var4, var6),
                           var8,
                           var2,
                           var21
                        );
                  } else {
                     this.bomijnsrvtfkzknfpmb = var13 == 0
                        ? "no allowed hotbar sword or mace"
                        : (
                           !var10
                              ? "waiting for a complete damage comparison of the allowed weapons"
                              : (var14 < 0 && var12 != null ? var12 : "no positive damage estimate for the allowed weapons")
                        );
                     this.boayzxcusktlahhgnck("Spear Reach: no ready hotbar sword or mace for this spear contact");
                     return null;
                  }
               }
            } else {
               return null;
            }
         } else {
            return null;
         }
      }
   }

   private com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr benumylyzzmtucdkghr(
      Predicate<class_1297> var1, boolean var2, Predicate<class_1799> var3
   ) {
      com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var4 = com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh.bjxjvvxrqxexzuzjucd();
      if (var4 != null
         && var4.bubpbptbxpphopdakev()
         && this.bkrodexqtfkvzxafeen()
         && this.sameContext()
         && this.bkfknygqovicqjpszfg()
         && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj
         && var1 != null
         && var3 != null
         && this.bobkvzzyhqobtygjdzm < 0
         && !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
         && this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
         && !this.bbjbyhekikdpcefxmtw
         && this.bfbwlnwqtzsqcatusxq == null
         && this.boyfoskzzdxiacfkxpt == null
         && this.benumylyzzmtucdkghr(var4, null)
         && (!var2 || this.bkctflqpmnptkckehdv(var4))
         && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )) {
         Predicate var5 = var3x -> var3x instanceof class_1309 var4x
            && this.bdyoawrbljahdmcyqqi(var4x)
            && (!var4.bmxytgchcxksfotxlzq() || var4x instanceof class_1657)
            && this.benumylyzzmtucdkghr(var4, var4x)
            && var1.test(var3x)
            && this.bpzotoruksazpirqayu(var3x);
         com.bulletclient.client.util.spear.bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr var6 = com.bulletclient.client.util.spear.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(
            var4, var5, var3, var2
         );
         if (var6 == null) {
            return null;
         } else {
            com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr var7 = new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr(
               var6.contact(),
               this.bdyzlnzkomuloxndycq,
               this.bdakcdhjudotxrnrirj,
               var6.candidate().slot(),
               var6.candidate().stack(),
               var4.bbixakrnafnymyfwsat(),
               Math.min(var4.bpeyalvsrmqboupfsby(), var6.contact().bpeyalvsrmqboupfsby()),
               var6.hit(),
               var2,
               0.0F
            );
            var7.bdlmfpxmojepvhqfios = var6;
            return var7;
         }
      } else {
         return null;
      }
   }

   private float bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var1, class_1799 var2, boolean var3) {
      if (!var1.bpxpyaaxhsgcpnceswg() && (Float)var2.method_58695(class_9334.field_63635, 0.0F) <= 0.0F) {
         return 0.0F;
      } else {
         float var4 = bwhuwxwhsasuqeukpdj.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, var2);
         return var1.bpxpyaaxhsgcpnceswg() ? Math.max(var4, this.bxlmatrogqhhngijwkl.field_1724.method_7279()) : var4;
      }
   }

   private boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var1, class_1799 var2, float var3, boolean var4) {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && (!var1.bpxpyaaxhsgcpnceswg() || this.barmyywqevseuzkmjfd(var3) && this.barmyywqevseuzkmjfd(this.bxlmatrogqhhngijwkl.field_1724.method_7279()))
         && bmuyqnbkrmiyvevygup.bfxqezogxjgsojjjzvw(
            ((LivingEntityAccessor)this.bxlmatrogqhhngijwkl.field_1724).bullet$getAttackStrengthTicker(),
            var3,
            (Float)var2.method_58695(class_9334.field_63635, 0.0F)
         );
   }

   private boolean barmyywqevseuzkmjfd(float var1) {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && bmuyqnbkrmiyvevygup.bhxqotgssmnhsolyerz(((LivingEntityAccessor)this.bxlmatrogqhhngijwkl.field_1724).bullet$getAttackStrengthTicker(), var1);
   }

   private boolean bkctflqpmnptkckehdv(
      com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var1, bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv var2, int var3, class_1799 var4
   ) {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && !var4.method_7960()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_75202(var4, 0)
         && this.bkctflqpmnptkckehdv(var1, var4, this.bkctflqpmnptkckehdv(var1, var4, true), true)
         && this.bfxqezogxjgsojjjzvw(var1, var2, var3, var4);
   }

   public boolean brjmflnnuwtobramjjj(class_1297 var1) {
      return this.bfbwlnwqtzsqcatusxq != null && this.bfbwlnwqtzsqcatusxq.bkakisadahjhdshjzfk && this.bsnsgoscledcgljnroo(var1);
   }

   private double bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var1, bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv var2) {
      return bukivcxuiijvocurgwn.bhvdvppnlbjgaonttre(var2.bmkjojrxqfjodecysbm(), var2.bpeyalvsrmqboupfsby(), var1.bpeyalvsrmqboupfsby());
   }

   private boolean benumylyzzmtucdkghr(
      com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var1, bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv var2, int var3, class_1799 var4
   ) {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && !var4.method_7960()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_75202(var4, 0)
         && this.bkctflqpmnptkckehdv(var1, var4, this.bkctflqpmnptkckehdv(var1, var4, false), false)
         && this.bfxqezogxjgsojjjzvw(var1, var2, var3, var4);
   }

   private boolean bfxqezogxjgsojjjzvw(
      com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var1, bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv var2, int var3, class_1799 var4
   ) {
      if (var1.bogltrkimytylbnqqve(var3) && var1.bucoluonrhhcgfjnzzy(var4) && !bxdqzobyltkxlokvcvp(var4) && var4.method_58694(class_9334.field_64680) == null) {
         double var5 = this.bkctflqpmnptkckehdv(var1, var2);
         return bukivcxuiijvocurgwn.bylqppvrivjcegolaag(var2.distance(), var2.bmkjojrxqfjodecysbm(), var5)
            && bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, var4)
               .method_76735(this.bxlmatrogqhhngijwkl.field_1724, var2.target().method_5829(), 3.0)
            && (
               bnmlgijgupuufsboknr.barmyywqevseuzkmjfd(bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() != null, bdouxrpiozhfqfxdiem.bmriehnbbztlerikfyq())
                  ? bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv(
                     this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var2.slot()), var2.target(), var5
                  )
                  : this.bkctflqpmnptkckehdv(var2, var5)
            );
      } else {
         return false;
      }
   }

   private boolean bkctflqpmnptkckehdv(bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv var1, double var2) {
      return bcelrbgusqneyedjyxk.benumylyzzmtucdkghr(
         this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1.slot()), var1.target(), var2
      );
   }

   public boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr var1, Predicate<class_1297> var2) {
      if (var1 != null && var1.bdlmfpxmojepvhqfios != null) {
         return this.benumylyzzmtucdkghr(var1, var2);
      } else {
         com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var3 = com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh.bjxjvvxrqxexzuzjucd();
         if (var1 != null
            && var2 != null
            && this.bkrodexqtfkvzxafeen()
            && this.sameContext()
            && (!var1.bkakisadahjhdshjzfk || this.bkctflqpmnptkckehdv(var3) && this.boyfoskzzdxiacfkxpt == null)
            && var1.bhrwbpjcqocvfnxaczv == this.bdyzlnzkomuloxndycq
            && var1.boahdrivfpaqbotcsjl == this.bdakcdhjudotxrnrirj
            && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj
            && this.bkfknygqovicqjpszfg()
            && this.bobkvzzyhqobtygjdzm < 0
            && !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
            && this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
            && !this.bbjbyhekikdpcefxmtw
            && this.bfbwlnwqtzsqcatusxq == null
            && this.benumylyzzmtucdkghr(var3, var1.target())
            && var3.bbixakrnafnymyfwsat().equals(var1.btxlipnyfdzbosbhnxn)
            && this.bpzotoruksazpirqayu(var1.target())
            && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
            && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
               this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
            )
            && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() == var1.bpjyhqmxuwhpknzvwte.slot()) {
            Predicate var4 = var3x -> var3x instanceof class_1309 var4x
               && this.bdyoawrbljahdmcyqqi(var4x)
               && (!var3.bmxytgchcxksfotxlzq() || var4x instanceof class_1657)
               && var2.test(var3x);
            bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv var5 = bcelrbgusqneyedjyxk.benumylyzzmtucdkghr(
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1724.method_6047(),
               this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(),
               var4
            );
            if (bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv(var1.bpjyhqmxuwhpknzvwte, var5)
               && class_1799.method_7973(var1.bnvipmayhcuzcgtnmgu, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1.bniaszbmxwshxmsafcx))
               && (
                  var1.bkakisadahjhdshjzfk
                     ? this.bkctflqpmnptkckehdv(var3, var5, var1.bniaszbmxwshxmsafcx, var1.bnvipmayhcuzcgtnmgu)
                     : this.benumylyzzmtucdkghr(var3, var5, var1.bniaszbmxwshxmsafcx, var1.bnvipmayhcuzcgtnmgu)
               )
               && this.bkctflqpmnptkckehdv(var3, var1.target())
               && this.bdmvtagzavpyabgrtov(var1.bniaszbmxwshxmsafcx, var1.bpjyhqmxuwhpknzvwte.slot())) {
               this.bfbwlnwqtzsqcatusxq = var1;
               this.bfvqymumxlcjqbnnfzv = var4;
               if (!this.bsnsgoscledcgljnroo(var1.target())) {
                  this.budptlfctyjckemwucn = true;
                  this.bhmorngzhhqvjntkfsb();
                  return false;
               } else {
                  this.bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NORMAL);
                  this.bhpqzyswpydtdayuslt = true;
                  if (!this.blexinjddqglgswxvmc
                     .bkctflqpmnptkckehdv(
                        var1.blvtzcqqrnstujqjnnf,
                        this.bxlmatrogqhhngijwkl.field_1765,
                        this.bxlmatrogqhhngijwkl.field_1692,
                        var1.bjmgdewlwmelijbjdhk,
                        var1.target()
                     )) {
                     this.budptlfctyjckemwucn = true;
                     this.bhmorngzhhqvjntkfsb();
                     return false;
                  } else {
                     this.bxlmatrogqhhngijwkl.field_1765 = var1.bjmgdewlwmelijbjdhk;
                     this.bxlmatrogqhhngijwkl.field_1692 = var1.target();
                     return true;
                  }
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }

   private boolean benumylyzzmtucdkghr(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr var1, Predicate<class_1297> var2) {
      com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var3 = com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh.bjxjvvxrqxexzuzjucd();
      com.bulletclient.client.util.spear.bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr var4 = var1.bdlmfpxmojepvhqfios;
      if (var3 != null
         && var3.bubpbptbxpphopdakev()
         && this.bkrodexqtfkvzxafeen()
         && this.sameContext()
         && this.bkfknygqovicqjpszfg()
         && var2 != null
         && var4 != null
         && var1.bhrwbpjcqocvfnxaczv == this.bdyzlnzkomuloxndycq
         && var1.boahdrivfpaqbotcsjl == this.bdakcdhjudotxrnrirj
         && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj
         && this.bobkvzzyhqobtygjdzm < 0
         && !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
         && this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
         && !this.bbjbyhekikdpcefxmtw
         && this.bfbwlnwqtzsqcatusxq == null
         && var3.bbixakrnafnymyfwsat().equals(var1.btxlipnyfdzbosbhnxn)
         && this.benumylyzzmtucdkghr(var3, var1.target())
         && this.bpzotoruksazpirqayu(var1.target())
         && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )
         && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() == var4.originalSlot()
         && (!var1.bkakisadahjhdshjzfk || this.bkctflqpmnptkckehdv(var3))) {
         Predicate var5 = var3x -> var3x instanceof class_1309 var4x
            && this.bdyoawrbljahdmcyqqi(var4x)
            && (!var3.bmxytgchcxksfotxlzq() || var4x instanceof class_1657)
            && var2.test(var3x);
         com.bulletclient.client.util.spear.bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr var6 = com.bulletclient.client.util.spear.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(
            var3, var5, var0 -> true, var1.bkakisadahjhdshjzfk
         );
         if (var6 != null
            && var6.candidate().slot() == var4.candidate().slot()
            && var6.contact().target() == var1.target()
            && bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv(var4.contact(), var6.contact())
            && class_1799.method_31577(var4.originalStack(), var6.originalStack())
            && this.bkctflqpmnptkckehdv(var3, var1.target())
            && this.bdmvtagzavpyabgrtov(var4.candidate().slot(), var4.originalSlot())) {
            this.bfbwlnwqtzsqcatusxq = var1;
            this.bfvqymumxlcjqbnnfzv = var5;
            if (!this.biwzzcptwarlwsbpttu(var1.target())) {
               this.budptlfctyjckemwucn = true;
               this.bhmorngzhhqvjntkfsb();
               return false;
            } else {
               this.bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NORMAL);
               this.bhpqzyswpydtdayuslt = true;
               if (!this.blexinjddqglgswxvmc
                  .bkctflqpmnptkckehdv(
                     var1.blvtzcqqrnstujqjnnf,
                     this.bxlmatrogqhhngijwkl.field_1765,
                     this.bxlmatrogqhhngijwkl.field_1692,
                     var1.bjmgdewlwmelijbjdhk,
                     var1.target()
                  )) {
                  this.budptlfctyjckemwucn = true;
                  this.bhmorngzhhqvjntkfsb();
                  return false;
               } else {
                  this.bxlmatrogqhhngijwkl.field_1765 = var1.bjmgdewlwmelijbjdhk;
                  this.bxlmatrogqhhngijwkl.field_1692 = var1.target();
                  return true;
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean biwzzcptwarlwsbpttu(class_1297 var1) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr var2 = this.bfbwlnwqtzsqcatusxq;
      com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var3 = com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh.bjxjvvxrqxexzuzjucd();
      return var2 != null
         && var2.bdlmfpxmojepvhqfios != null
         && var3 != null
         && var3.blnkycjhotsdbmeggss()
         && this.sameContext()
         && this.bkfknygqovicqjpszfg()
         && this.brrfufjxytmazlcnbkf == var3
         && this.bytuwlonxondifmypnq()
         && var1 == var2.target()
         && var2.bhrwbpjcqocvfnxaczv == this.bdyzlnzkomuloxndycq
         && var2.boahdrivfpaqbotcsjl == this.bdakcdhjudotxrnrirj
         && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj
         && var3.bbixakrnafnymyfwsat().equals(var2.btxlipnyfdzbosbhnxn)
         && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
         && this.bfvqymumxlcjqbnnfzv != null
         && this.bfvqymumxlcjqbnnfzv.test(var1)
         && this.bpzotoruksazpirqayu(var1)
         && (
            !var2.bkakisadahjhdshjzfk
               || !this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
                  && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
                  && !com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz.bsgjhcgcrotdlheiueq()
         )
         && !this.bxlmatrogqhhngijwkl.field_1724.method_75202(this.bxlmatrogqhhngijwkl.field_1724.method_6047(), 0)
         && com.bulletclient.client.util.spear.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var3, var2.bdlmfpxmojepvhqfios, this.bfvqymumxlcjqbnnfzv);
   }

   private boolean bsnsgoscledcgljnroo(class_1297 var1) {
      if (this.bfbwlnwqtzsqcatusxq != null && this.bfbwlnwqtzsqcatusxq.bdlmfpxmojepvhqfios != null) {
         return this.biwzzcptwarlwsbpttu(var1);
      } else {
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr var2 = this.bfbwlnwqtzsqcatusxq;
         com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var3 = com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh.bjxjvvxrqxexzuzjucd();
         if (var2 != null
            && var3 != null
            && var3.blnkycjhotsdbmeggss()
            && this.sameContext()
            && this.bkfknygqovicqjpszfg()
            && this.brrfufjxytmazlcnbkf == var3
            && this.bytuwlonxondifmypnq()
            && var1 == var2.target()
            && var2.bhrwbpjcqocvfnxaczv == this.bdyzlnzkomuloxndycq
            && var2.boahdrivfpaqbotcsjl == this.bdakcdhjudotxrnrirj
            && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj
            && var3.bbixakrnafnymyfwsat().equals(var2.btxlipnyfdzbosbhnxn)
            && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
            && this.bfvqymumxlcjqbnnfzv != null
            && this.bpzotoruksazpirqayu(var1)
            && this.bfvqymumxlcjqbnnfzv.test(var1)
            && var3.bogltrkimytylbnqqve(var2.bpjyhqmxuwhpknzvwte.slot())
            && var3.bdweqfedteebsuatzjt(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var2.bpjyhqmxuwhpknzvwte.slot()))
            && class_1799.method_7973(var2.bnvipmayhcuzcgtnmgu, this.bxlmatrogqhhngijwkl.field_1724.method_6047())
            && (
               !var2.bkakisadahjhdshjzfk
                  || !this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
                     && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
                     && this.boyfoskzzdxiacfkxpt == null
                     && !com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz.bsgjhcgcrotdlheiueq()
            )
            && this.bkctflqpmnptkckehdv(var3, var2.bnvipmayhcuzcgtnmgu, var2.bdvuvgxhypowytissee, var2.bkakisadahjhdshjzfk)
            && !this.bxlmatrogqhhngijwkl.field_1724.method_75202(this.bxlmatrogqhhngijwkl.field_1724.method_6047(), 0)) {
            bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv var4 = bcelrbgusqneyedjyxk.benumylyzzmtucdkghr(
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var2.bpjyhqmxuwhpknzvwte.slot()),
               var2.bpjyhqmxuwhpknzvwte.slot(),
               this.bfvqymumxlcjqbnnfzv
            );
            return bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv(var2.bpjyhqmxuwhpknzvwte, var4)
               && bcelrbgusqneyedjyxk.bqvfnbleutdmpguxhqn(
                  this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var2.bpjyhqmxuwhpknzvwte.slot())
               ) instanceof class_3966 var6
               && var6.method_17782() == var1
               && this.bfxqezogxjgsojjjzvw(var3, var4, var2.bniaszbmxwshxmsafcx, this.bxlmatrogqhhngijwkl.field_1724.method_6047());
         } else {
            return false;
         }
      }
   }

   public class_239 bkctflqpmnptkckehdv(class_1297 var1, Supplier<class_239> var2) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr var3 = this.bfbwlnwqtzsqcatusxq;
      if (var3 == null) {
         return (class_239)var2.get();
      } else if (this.bsnsgoscledcgljnroo(var1)
         && this.bxlmatrogqhhngijwkl.field_1765 == var3.bjmgdewlwmelijbjdhk
         && this.bxlmatrogqhhngijwkl.field_1692 == var1) {
         class_1799 var4 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var3.bpjyhqmxuwhpknzvwte.slot());
         class_239 var5 = bcelrbgusqneyedjyxk.bqvfnbleutdmpguxhqn(this.bxlmatrogqhhngijwkl.field_1724, var4);
         return var5 instanceof class_3966 var6 && var6.method_17782() == var1 ? var5 : null;
      } else {
         return null;
      }
   }

   private void bgkhsgaytxnbwekskke() {
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var1 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
      bygpzahkczefkkmewur.benumylyzzmtucdkghr var2 = new bygpzahkczefkkmewur.benumylyzzmtucdkghr(
         this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1 == null ? null : var1.connection(), var1 == null ? 0L : var1.epoch()
      );
      bygpzahkczefkkmewur.bkctflqpmnptkckehdv var3 = this.blexinjddqglgswxvmc
         .bkctflqpmnptkckehdv(var2, this.bxlmatrogqhhngijwkl.field_1765, this.bxlmatrogqhhngijwkl.field_1692);
      this.bxlmatrogqhhngijwkl.field_1765 = (class_239)var3.hit();
      this.bxlmatrogqhhngijwkl.field_1692 = (class_1297)var3.entity();
      this.bfbwlnwqtzsqcatusxq = null;
      this.bfvqymumxlcjqbnnfzv = null;
   }

   private boolean bpzotoruksazpirqayu(class_1297 var1) {
      com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw var2 = com.bulletclient.client.module.modules.combat.bfxqezogxjgsojjjzvw.bvoaxlyklarcevjsybq();
      return var2 == null || var2.bxdqzobyltkxlokvcvp(var1);
   }

   public boolean btllzxrhzhtszfurptc() {
      if (!this.bshxncvklhptpygrtvb && this.bbckjzoanbzkqyxkbne() && this.bpqidalbolyofeornni() >= 0) {
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var1 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         this.bshxncvklhptpygrtvb = true;

         try (byulykeufmoxkldhaiw.bkctflqpmnptkckehdv var2 = byulykeufmoxkldhaiw.bjderaggywsykvvhajg("Lunge Swap")) {
            try {
               ((MinecraftAttackInvoker)this.bxlmatrogqhhngijwkl).bullet$invokeStartAttack();
            } finally {
               this.bgnwxtktobqxbadfiuo();
            }
         } finally {
            this.bshxncvklhptpygrtvb = false;
         }

         return bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr(var1) || this.bvvnvkpzbxfjzdzomix.bbwfveiccignqpgaccn() && this.bytuwlonxondifmypnq();
      } else {
         return false;
      }
   }

   private int bpqidalbolyofeornni() {
      com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw var1 = com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw.botveuuasytuxfjhbuf();
      if (var1 != null
         && var1.bpxzxyryyxvwvqnsrqz()
         && this.blnkycjhotsdbmeggss()
         && this.bhwezstzghzqtclxwdc.bmwcsftxhkayxvxszyk()
         && this.bkfknygqovicqjpszfg()
         && this.bobkvzzyhqobtygjdzm < 0
         && !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
         && !this.bjpheldrdrcfamecawf.bbwfveiccignqpgaccn()
         && !this.bvvnvkpzbxfjzdzomix.bbwfveiccignqpgaccn()
         && this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
         && !this.bhpqzyswpydtdayuslt
         && this.bfbwlnwqtzsqcatusxq == null
         && !this.bhsncswcavjqkbcbwxz
         && this.boyfoskzzdxiacfkxpt == null
         && !this.bixsehvcdddeevkxyqw
         && !this.bbjbyhekikdpcefxmtw
         && !this.bcemvkesfeamijzwbec()
         && this.bxlmatrogqhhngijwkl.field_1771 <= 0
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
         && !com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz.bsgjhcgcrotdlheiueq()
         && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()) {
         class_746 var2 = this.bxlmatrogqhhngijwkl.field_1724;
         if (var2 != null && (!this.bhmnywfvieyhrsboasr.bmwcsftxhkayxvxszyk() || !var2.method_24828()) && bjbuqboszjjecjhwvtr(var2)) {
            int var3 = bupjcdexpmkvgzzrtxp(var2);
            if (var3 < 0) {
               return -1;
            } else {
               class_1661 var4 = var2.method_31548();
               int var5 = var4.method_67532();
               if (var3 != var5 && var1.bogltrkimytylbnqqve(var5) && class_1799.method_31577(var4.method_5438(var3), var2.method_6047())) {
                  var3 = var5;
               }

               class_1799 var6 = var4.method_5438(var3);
               if (var2.method_75202(var6, 0)) {
                  return -1;
               } else {
                  class_239 var7 = bcelrbgusqneyedjyxk.bqvfnbleutdmpguxhqn(var2, var6);
                  return var7 != null && var7.method_17783() == class_240.field_1333 ? var3 : -1;
               }
            }
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   private boolean btaomodwytqnozbssan(boolean var1) {
      if (!var1) {
         return false;
      } else {
         int var2 = this.bpqidalbolyofeornni();
         if (var2 < 0) {
            return false;
         } else {
            class_746 var3 = this.bxlmatrogqhhngijwkl.field_1724;
            class_1799 var4 = var3.method_31548().method_5438(var2);
            com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw var5 = com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw.botveuuasytuxfjhbuf();
            if (!this.bkctflqpmnptkckehdv(var5, null)) {
               return false;
            } else {
               boolean var6 = var2 != var3.method_31548().method_67532();
               if (var6 && !this.bdmvtagzavpyabgrtov(var2, var3.method_31548().method_67532())) {
                  return false;
               } else {
                  class_239 var7 = bcelrbgusqneyedjyxk.bqvfnbleutdmpguxhqn(var3, var3.method_6047());
                  if (var5.bpxzxyryyxvwvqnsrqz()
                     && class_1799.method_31577(var4, var3.method_6047())
                     && bcelrbgusqneyedjyxk.bucoluonrhhcgfjnzzy(var3)
                     && var7 != null
                     && var7.method_17783() == class_240.field_1333
                     && bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv(var3, var0 -> false)) {
                     if (var6) {
                        this.bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.LUNGE);
                     }

                     return true;
                  } else {
                     if (var6) {
                        this.bhmorngzhhqvjntkfsb();
                     }

                     return false;
                  }
               }
            }
         }
      }
   }

   public boolean bxnxhaoyagjvjddwaik() {
      bujndhomzbyysvfroeu.bslpuyiphvidqjaiefw(byulykeufmoxkldhaiw.owner());
      if (btfompmldbwcphupwbq()) {
         return false;
      } else {
         this.bivpuapkyrystanmcvu = true;
         this.bdgijpuwaicbzdkdkjd = null;
         this.bauzavxipnyofeelicg = false;
         boolean var1 = this.bjzrkbstusptafneuve();
         if (this.bauzavxipnyofeelicg) {
            this.bhmorngzhhqvjntkfsb();
            var1 = false;
         }

         if (this.bobkvzzyhqobtygjdzm < 0 && !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()) {
            this.brrfufjxytmazlcnbkf = null;
            this.bfmvaiexzsudhmktckr = null;
         }

         if (var1) {
            this.bgmygpftnorwjdxczsq();
         }

         return var1;
      }
   }

   private boolean bswmlrwhbwtbesoqxli() {
      com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw var1 = com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw.botveuuasytuxfjhbuf();
      if (var1 != null
         && var1.blnkycjhotsdbmeggss()
         && var1.bdrebluevybfffespqj()
         && this.bhwezstzghzqtclxwdc.bmwcsftxhkayxvxszyk()
         && !this.bixsehvcdddeevkxyqw
         && !this.budptlfctyjckemwucn
         && !this.bauzavxipnyofeelicg
         && "Vanilla / unknown".equals(byulykeufmoxkldhaiw.owner())
         && this.benumylyzzmtucdkghr(var1, null)) {
         class_746 var2 = this.bxlmatrogqhhngijwkl.field_1724;
         if (var2 != null && (!this.bhmnywfvieyhrsboasr.bmwcsftxhkayxvxszyk() || !var2.method_24828()) && bjbuqboszjjecjhwvtr(var2)) {
            class_239 var3 = bcelrbgusqneyedjyxk.bqvfnbleutdmpguxhqn(var2, var2.method_6047());
            return var3 != null && var3.method_17783() == class_240.field_1333 && bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv(var2, this::bdweqfedteebsuatzjt);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean bjzrkbstusptafneuve() {
      this.bymtwfrwuwowjlksjqw();
      if (this.bnxnjdpqlnvnoiouarg && this.sameContext()) {
         return false;
      } else {
         boolean var1 = this.bbckjzoanbzkqyxkbne();
         if (this.bnxnjdpqlnvnoiouarg && this.sameContext()) {
            return false;
         } else if (this.bshxncvklhptpygrtvb) {
            return this.btaomodwytqnozbssan(var1);
         } else if (var1
            && this.bobkvzzyhqobtygjdzm >= 0
            && this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.benumylyzzmtucdkghr
            && this.bytuwlonxondifmypnq()) {
            return false;
         } else if (this.bfbwlnwqtzsqcatusxq != null) {
            if (this.bsnsgoscledcgljnroo(this.bfbwlnwqtzsqcatusxq.target())) {
               return true;
            } else {
               this.bhmorngzhhqvjntkfsb();
               return false;
            }
         } else {
            this.budptlfctyjckemwucn = false;
            if (var1 && this.bndghavihxlhlubllxp()) {
               return false;
            } else {
               com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var2 = com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh.bjxjvvxrqxexzuzjucd();
               if (var1
                  && var2 != null
                  && var2.bubpbptbxpphopdakev()
                  && this.bplhdgtyugdracryfgw.bmwcsftxhkayxvxszyk()
                  && this.bobkvzzyhqobtygjdzm < 0
                  && !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
                  && "Vanilla / unknown".equals(byulykeufmoxkldhaiw.owner())
                  && var2.bpzotoruksazpirqayu(this.bxlmatrogqhhngijwkl.field_1724.method_6047())) {
                  com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr var3 = this.benumylyzzmtucdkghr(
                     this::bdweqfedteebsuatzjt, false, var0 -> true
                  );
                  if (var3 != null && this.benumylyzzmtucdkghr(var3, this::bdweqfedteebsuatzjt)) {
                     return true;
                  }
               }

               if ((var2 == null || !var2.bubpbptbxpphopdakev())
                  && this.bplhdgtyugdracryfgw.bmwcsftxhkayxvxszyk()
                  && this.bxlmatrogqhhngijwkl.field_1724 != null
                  && this.bobkvzzyhqobtygjdzm < 0
                  && !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
                  && (this.bixsehvcdddeevkxyqw || "Vanilla / unknown".equals(byulykeufmoxkldhaiw.owner()))
                  && this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31573(class_3489.field_63257)) {
                  if (this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
                     || com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz.bsgjhcgcrotdlheiueq()) {
                     if (!this.bixsehvcdddeevkxyqw && "Vanilla / unknown".equals(byulykeufmoxkldhaiw.owner())) {
                        this.bidrlttswdcdyftowfe("Spear charge or D-tap owns the weapon; Reach waits for item use to finish");
                     }

                     return false;
                  }

                  if (!var1 || !this.bkfknygqovicqjpszfg() || !this.bswmlrwhbwtbesoqxli()) {
                     if (var1 && this.bkfknygqovicqjpszfg()) {
                        if (!this.bixsehvcdddeevkxyqw) {
                           this.boyfoskzzdxiacfkxpt = null;
                        }

                        if (this.bhfgwdctxcsnfbtdwxw()) {
                           this.boyfoskzzdxiacfkxpt = null;
                           return true;
                        }

                        if (!this.bixsehvcdddeevkxyqw && this.bekcbkvfqyhwcdobybf()) {
                           return false;
                        }
                     }

                     if (!this.bixsehvcdddeevkxyqw && this.bcnawrjixxbezfzwdiw()) {
                        this.bidrlttswdcdyftowfe("No sword or mace swap available; using your normal spear click");
                        return true;
                     } else {
                        if (!this.bixsehvcdddeevkxyqw && "Vanilla / unknown".equals(byulykeufmoxkldhaiw.owner())) {
                           this.bidrlttswdcdyftowfe("Click held: no permitted ready contact or another action owns the weapon");
                        }

                        return false;
                     }
                  }

                  this.boyfoskzzdxiacfkxpt = null;
               }

               if (this.budptlfctyjckemwucn || this.bauzavxipnyofeelicg) {
                  return false;
               } else if (var1 && this.bkfknygqovicqjpszfg() && this.bhwezstzghzqtclxwdc.bmwcsftxhkayxvxszyk() && this.bobkvzzyhqobtygjdzm < 0) {
                  com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw var7 = com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw.botveuuasytuxfjhbuf();
                  if (var7 == null || !var7.bdrebluevybfffespqj()) {
                     return true;
                  } else if (this.byflkqqorkrhwpqblmm() && this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966) {
                     return true;
                  } else {
                     class_746 var4 = this.bxlmatrogqhhngijwkl.field_1724;
                     if ((!this.bhmnywfvieyhrsboasr.bmwcsftxhkayxvxszyk() || !var4.method_24828()) && bjbuqboszjjecjhwvtr(var4)) {
                        class_1799 var5 = var4.method_6047();
                        if (bynbjgzgcihkvggelze.bkctflqpmnptkckehdv(
                           var5.method_31573(class_3489.field_63257),
                           bxdqzobyltkxlokvcvp(var5),
                           byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var5, class_1893.field_63420, var4.method_73183())
                        )) {
                           return true;
                        } else {
                           int var6 = bupjcdexpmkvgzzrtxp(var4);
                           if (var6 < 0 || var6 == var4.method_31548().method_67532()) {
                              return true;
                           } else if (!this.bkctflqpmnptkckehdv(var7, null)) {
                              return true;
                           } else if (var4.method_75202(var4.method_31548().method_5438(var6), 0)) {
                              return true;
                           } else {
                              if (var6 >= 0 && this.bdmvtagzavpyabgrtov(var6, var4.method_31548().method_67532())) {
                                 if (!bcelrbgusqneyedjyxk.bucoluonrhhcgfjnzzy(var4)) {
                                    this.bhmorngzhhqvjntkfsb();
                                    return false;
                                 }

                                 this.bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.LUNGE);
                              }

                              return true;
                           }
                        }
                     } else {
                        return true;
                     }
                  }
               } else {
                  return true;
               }
            }
         }
      }
   }

   public void bgnwxtktobqxbadfiuo() {
      this.bivpuapkyrystanmcvu = false;
      this.buxyvdqgzmmvsortrmb = false;
      this.bdgijpuwaicbzdkdkjd = null;
      this.bgkhsgaytxnbwekskke();
      if (this.bhpqzyswpydtdayuslt) {
         this.bhpqzyswpydtdayuslt = false;
         if (this.bwcgdxltujyouofwvgw != com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
            && this.bwcgdxltujyouofwvgw != com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.LUNGE) {
            this.bhmorngzhhqvjntkfsb();
         }
      }

      if (this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.LUNGE) {
         if (this.bhsncswcavjqkbcbwxz) {
            this.bvvnvkpzbxfjzdzomix.benumylyzzmtucdkghr(this.bnggrthtqlqmjyqzaxp());
         }

         this.bhsncswcavjqkbcbwxz = false;
         this.bvvnvkpzbxfjzdzomix.bpmsogbcdjhleerrnsb();
         this.bwcgdxltujyouofwvgw = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE;
         if (this.sameContext() && this.bytuwlonxondifmypnq()) {
            this.bninedywgyvfiqdkajd();
         } else {
            this.bhmorngzhhqvjntkfsb();
         }
      }
   }

   private com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.benumylyzzmtucdkghr bssjifcbliuubueddkh(class_1309 var1) {
      com.bulletclient.client.module.modules.combat.mace.benumylyzzmtucdkghr var2 = com.bulletclient.client.module.modules.combat.mace.benumylyzzmtucdkghr.bpbnevvdzfiycsxdwmf();
      if (this.sameContext()
         && this.bkfknygqovicqjpszfg()
         && this.bdyoawrbljahdmcyqqi(var1)
         && this.benumylyzzmtucdkghr(var2, var1)
         && var2.bwjbdppjxfqtkveswod() > 0
         && this.bobkvzzyhqobtygjdzm < 0
         && !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
         && !this.bjpheldrdrcfamecawf.bbwfveiccignqpgaccn()
         && this.bjfcyobjrxsgxxdwxfu == null
         && this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
         && this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_31573(class_3489.field_42611)
         && this.bvvjsfohvxmiundfxqx(var1) == null) {
         com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var3 = com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql();
         if (this.bgoytqpbkasfbykycjs.bmwcsftxhkayxvxszyk()
            && (this.bqbgeaeoacrfzjohqnm() || this.brdmrfeixepxqautxdi(var1))
            && this.benumylyzzmtucdkghr(var3, var1)
            && (!var3.bpxpyaaxhsgcpnceswg() || this.bgvblluejcxckkeiogr())) {
            int var4 = this.bupjcdexpmkvgzzrtxp(var1);
            if (this.bvkwmhzeisgjkjysjrl(var4)
               && this.bkctflqpmnptkckehdv((class_1297)var1, var4)
               && !this.bxlmatrogqhhngijwkl.field_1724.method_75202(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var4), 0)) {
               return null;
            }
         }

         ArrayList var8 = new ArrayList();

         for (int var5 = 0; var5 < 9; var5++) {
            class_1799 var6 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var5);
            if (var2.bogltrkimytylbnqqve(var5) && var6.method_31574(class_1802.field_49814) && this.bkctflqpmnptkckehdv((class_1297)var1, var5)) {
               int var7 = byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var6, class_1893.field_50158, this.bxlmatrogqhhngijwkl.field_1687);
               var8.add(new bazocfconrpuzngevyy.bkctflqpmnptkckehdv(var5, var7));
            }
         }

         int var9 = bazocfconrpuzngevyy.bkctflqpmnptkckehdv(
            true, true, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(), var2.baxdhoxeeulpdilmjtf(), var8
         );
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var10 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         return this.bvkwmhzeisgjkjysjrl(var9) && var10 != null && var10.connection() == this.bqbgafjgupihxcwndql()
            ? new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.benumylyzzmtucdkghr(
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1687,
               this.bqbgafjgupihxcwndql(),
               var1,
               var2,
               this.byqnzqztrfgouhsheil(),
               this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(),
               var9,
               this.bxlmatrogqhhngijwkl.field_1724.method_6047(),
               this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var9),
               var10,
               this.bxlmatrogqhhngijwkl.field_1724.field_6012 + 40L
            )
            : null;
      } else {
         return null;
      }
   }

   private boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var1, boolean var2) {
      if (var1 != null
         && this.blnkycjhotsdbmeggss()
         && this.sameContext()
         && this.bkfknygqovicqjpszfg()
         && var1.bnmuebmdosmqgucpioe == this.bxlmatrogqhhngijwkl.field_1724
         && var1.bhlirdpwiycwfdxdtar == this.bxlmatrogqhhngijwkl.field_1687
         && var1.bmpluqqbwnqktkkdmaj == this.bqbgafjgupihxcwndql()
         && var1.bfgozbriowcctdnzwts == com.bulletclient.client.module.modules.combat.mace.benumylyzzmtucdkghr.bpbnevvdzfiycsxdwmf()
         && var1.bfgozbriowcctdnzwts.blnkycjhotsdbmeggss()
         && var1.bkgufxuqwhybmuazioj.equals(var1.bfgozbriowcctdnzwts.bbixakrnafnymyfwsat())
         && var1.bwzhpsltasskbpnvaad == this.byqnzqztrfgouhsheil()
         && this.bxlmatrogqhhngijwkl.field_1724.field_6012 < var1.btymvqlshteuqoojcgx
         && this.bdyoawrbljahdmcyqqi(var1.bdxhuqqfhatyujzyvbx)
         && var1.bfgozbriowcctdnzwts.bdweqfedteebsuatzjt(var1.bolbrxnhqeecbvbbrnh)
         && var1.bfgozbriowcctdnzwts.bogltrkimytylbnqqve(var1.bcnvrcngmtgkbwouewg)
         && var1.bfgozbriowcctdnzwts.bogltrkimytylbnqqve(var1.baxziryilwncofnfaut)
         && (!var1.bfgozbriowcctdnzwts.bmxytgchcxksfotxlzq() || var1.bdxhuqqfhatyujzyvbx instanceof class_1657)
         && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() == (var2 ? var1.baxziryilwncofnfaut : var1.bcnvrcngmtgkbwouewg)
         && class_1799.method_7973(var1.bolbrxnhqeecbvbbrnh, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1.bcnvrcngmtgkbwouewg))
         && class_1799.method_7973(var1.bjspksumclcxmrzhuqb, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1.baxziryilwncofnfaut))) {
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var3 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         return var3 != null && var3.connection() == var1.bmpluqqbwnqktkkdmaj && var3.epoch() == var1.bfblxrlrhyzmcxnvtix.epoch();
      } else {
         return false;
      }
   }

   private bnajuncdednwkyrwmey.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var1
   ) {
      class_746 var2 = this.bxlmatrogqhhngijwkl.field_1724;
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var3 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var4 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
      boolean var5 = this.sameContext()
         && var4 != null
         && var4.connection() == this.bqbgafjgupihxcwndql()
         && var4.epoch() == var1.bfblxrlrhyzmcxnvtix.epoch()
         && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
         && bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
            var3,
            this.bqbgafjgupihxcwndql(),
            var2,
            this.bxlmatrogqhhngijwkl.field_1687,
            var2.method_23317(),
            var2.method_23318(),
            var2.method_23321(),
            var2.method_5751()
         )
         && Float.compare(var3.yaw(), var2.method_36454()) == 0
         && Float.compare(var3.pitch(), var2.method_36455()) == 0;
      LocalPlayerSentStateAccessor var6 = (LocalPlayerSentStateAccessor)var2;
      boolean var7 = !var2.method_75202(var1.bolbrxnhqeecbvbbrnh, 0)
         && !var2.method_75202(var1.bjspksumclcxmrzhuqb, 0)
         && (!var1.bfgozbriowcctdnzwts.bpxpyaaxhsgcpnceswg() || this.bgvblluejcxckkeiogr());
      bnajuncdednwkyrwmey.bkctflqpmnptkckehdv var8 = var1.bfgozbriowcctdnzwts.bfnrlsvzumdotbqbusq();
      if (var8 == bnajuncdednwkyrwmey.bkctflqpmnptkckehdv.JUMP_CRIT && var2.method_6128() && !var2.method_5765() && !var2.method_5681()) {
         var8 = bnajuncdednwkyrwmey.bkctflqpmnptkckehdv.NORMAL;
      }

      return bnajuncdednwkyrwmey.bkctflqpmnptkckehdv(
         var8,
         new bnajuncdednwkyrwmey.bfxqezogxjgsojjjzvw(
            var2.method_24828(),
            var2.field_6017,
            var2.method_6101(),
            var2.method_5799(),
            var2.method_74025(),
            var2.method_5765(),
            var2.method_5624(),
            var5,
            var6.bullet$getLastOnGround(),
            var6.bullet$getWasSprinting(),
            var2.method_7261(0.5F),
            var7
         )
      );
   }

   private bnajuncdednwkyrwmey.benumylyzzmtucdkghr benumylyzzmtucdkghr(
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var1
   ) {
      class_746 var2 = this.bxlmatrogqhhngijwkl.field_1724;
      bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var3 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
      if (!bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
         var3,
         this.bqbgafjgupihxcwndql(),
         var2,
         this.bxlmatrogqhhngijwkl.field_1687,
         var2.method_23317(),
         var2.method_23318(),
         var2.method_23321(),
         var2.method_5751()
      )) {
         return this.bkctflqpmnptkckehdv(var1);
      } else {
         float var4 = var2.method_36454();
         float var5 = var2.method_36455();
         float var6 = var2.method_5791();
         if (Float.isFinite(var4) && Float.isFinite(var5)) {
            bnajuncdednwkyrwmey.benumylyzzmtucdkghr var7;
            try {
               var2.method_36456(var3.yaw());
               var2.method_36457(var3.pitch());
               var2.method_5847(var3.yaw());
               var7 = this.bkctflqpmnptkckehdv(var1);
            } finally {
               var2.method_36456(var4);
               var2.method_36457(var5);
               var2.method_5847(var6);
            }

            return var7;
         } else {
            return this.bkctflqpmnptkckehdv(var1);
         }
      }
   }

   private boolean bndghavihxlhlubllxp() {
      if (this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var1 && var1.method_17782() instanceof class_1309 var2) {
         if (this.bivhsjbfkzvhssohrcq != null) {
            if (this.bivhsjbfkzvhssohrcq.bdxhuqqfhatyujzyvbx == var2 && this.bkctflqpmnptkckehdv(this.bivhsjbfkzvhssohrcq, false)) {
               return true;
            }

            this.bsnsjdockkqsbxwhjkb();
         }

         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var5 = this.bssjifcbliuubueddkh(var2);
         if (var5 == null || this.bkctflqpmnptkckehdv(var5) != bnajuncdednwkyrwmey.benumylyzzmtucdkghr.WAIT) {
            return false;
         } else if (!var5.bfgozbriowcctdnzwts.buwkfnpolylvnodmqxw()) {
            this.bdgijpuwaicbzdkdkjd = var5;
            return false;
         } else {
            this.bivhsjbfkzvhssohrcq = var5;
            this.boayzxcusktlahhgnck("Breach attack waiting for a natural critical");
            return true;
         }
      } else {
         this.bsnsjdockkqsbxwhjkb();
         return false;
      }
   }

   private boolean bhchzcpptyvoksmewkr(class_1309 var1) {
      if (this.bdgijpuwaicbzdkdkjd != null) {
         boolean var2 = this.bdgijpuwaicbzdkdkjd.bdxhuqqfhatyujzyvbx == var1 && this.bkctflqpmnptkckehdv(this.bdgijpuwaicbzdkdkjd, false);
         this.bdgijpuwaicbzdkdkjd = null;
         if (var2) {
            return false;
         }
      }

      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var4 = this.bssjifcbliuubueddkh(var1);
      if (var4 == null) {
         return false;
      } else {
         bnajuncdednwkyrwmey.benumylyzzmtucdkghr var3 = this.bkctflqpmnptkckehdv(var4);
         if (var3 == bnajuncdednwkyrwmey.benumylyzzmtucdkghr.INVALID || !var4.bfgozbriowcctdnzwts.buwkfnpolylvnodmqxw()) {
            return false;
         } else if (var3 == bnajuncdednwkyrwmey.benumylyzzmtucdkghr.WAIT) {
            this.bivhsjbfkzvhssohrcq = var4;
            this.bqhaocwarfngeiqvync = true;
            this.buxyvdqgzmmvsortrmb = this.bivpuapkyrystanmcvu;
            return false;
         } else {
            return this.bfxqezogxjgsojjjzvw(var4);
         }
      }
   }

   private boolean bfxqezogxjgsojjjzvw(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var1) {
      if (this.bkctflqpmnptkckehdv(var1, false)
         && this.bkctflqpmnptkckehdv(var1.bfgozbriowcctdnzwts, var1.bdxhuqqfhatyujzyvbx)
         && this.benumylyzzmtucdkghr(var1.baxziryilwncofnfaut, var1.bdxhuqqfhatyujzyvbx, var1.bfgozbriowcctdnzwts.bpxpyaaxhsgcpnceswg())) {
         class_1799 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
         int var3 = byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var2, class_1893.field_50158, this.bxlmatrogqhhngijwkl.field_1687);
         if (class_1799.method_7973(var1.bjspksumclcxmrzhuqb, var2)
            && var2.method_31574(class_1802.field_49814)
            && var3 >= var1.bfgozbriowcctdnzwts.baxdhoxeeulpdilmjtf()
            && var3 <= 255) {
            return true;
         } else {
            this.bhmorngzhhqvjntkfsb();
            this.bauzavxipnyofeelicg = true;
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean bucoluonrhhcgfjnzzy(class_1297 var1) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var2 = this.bipvuizsyjqyokkkfax;
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var3 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
      if (var2 != null
         && var1 == var2.bdxhuqqfhatyujzyvbx
         && this.bkctflqpmnptkckehdv(var2, true)
         && this.brrfufjxytmazlcnbkf == var2.bfgozbriowcctdnzwts
         && this.bytuwlonxondifmypnq()
         && this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NORMAL
         && var3 != null
         && this.bbjkkoyihbwasrviumr != null
         && var3.connection() == this.bbjkkoyihbwasrviumr.connection()
         && var3.epoch() == this.bbjkkoyihbwasrviumr.epoch()
         && var3.admittedAttackSerial() == this.bbjkkoyihbwasrviumr.admittedAttackSerial()
         && bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs() == this.bfogcorciqittywcpiy) {
         bnajuncdednwkyrwmey.benumylyzzmtucdkghr var4 = this.bkctflqpmnptkckehdv(var2);
         return var4 != bnajuncdednwkyrwmey.benumylyzzmtucdkghr.WAIT
            && var4 != bnajuncdednwkyrwmey.benumylyzzmtucdkghr.INVALID
            && this.bkctflqpmnptkckehdv(var1, var2.baxziryilwncofnfaut);
      } else {
         return false;
      }
   }

   private boolean bidxgygrcolpktsmenl() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.benumylyzzmtucdkghr var1 = this.bivhsjbfkzvhssohrcq;
      if (this.bkctflqpmnptkckehdv(var1, false)
         && !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
         && this.bjfcyobjrxsgxxdwxfu == null
         && this.bobkvzzyhqobtygjdzm < 0
         && this.bvvjsfohvxmiundfxqx(var1.bdxhuqqfhatyujzyvbx) == null
         && this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var2
         && var2.method_17782() == var1.bdxhuqqfhatyujzyvbx) {
         bnajuncdednwkyrwmey.benumylyzzmtucdkghr var15 = this.benumylyzzmtucdkghr(var1);
         if (var15 == bnajuncdednwkyrwmey.benumylyzzmtucdkghr.INVALID) {
            this.bsnsjdockkqsbxwhjkb();
            return false;
         } else if (var15 != bnajuncdednwkyrwmey.benumylyzzmtucdkghr.WAIT
            && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
            && this.bkctflqpmnptkckehdv((class_1297)var1.bdxhuqqfhatyujzyvbx, var1.baxziryilwncofnfaut)) {
            bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var4 = bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs();
            if (!bnmlgijgupuufsboknr.bkctflqpmnptkckehdv(
               var4,
               this.bqbgafjgupihxcwndql(),
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1687,
               this.bxlmatrogqhhngijwkl.field_1724.method_23317(),
               this.bxlmatrogqhhngijwkl.field_1724.method_23318(),
               this.bxlmatrogqhhngijwkl.field_1724.method_23321(),
               this.bxlmatrogqhhngijwkl.field_1724.method_5751()
            )) {
               return false;
            } else {
               class_746 var5 = this.bxlmatrogqhhngijwkl.field_1724;
               float var6 = var5.method_36454();
               float var7 = var5.method_36455();
               float var8 = var5.method_5791();
               this.bivhsjbfkzvhssohrcq = null;
               this.bipvuizsyjqyokkkfax = var1;
               this.bfogcorciqittywcpiy = var4;
               this.bbjkkoyihbwasrviumr = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
               this.bwqgxehyrdjrhkamybu = false;
               this.bzihjlvrtzcsqzpemmx = true;

               try {
                  if (!this.bfxqezogxjgsojjjzvw(var1)) {
                     return false;
                  }

                  var5.method_36456(var4.yaw());
                  var5.method_36457(var4.pitch());
                  var5.method_5847(var4.yaw());
                  if (!(
                     bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var5, var5.method_6047()).method_76733(var5, 1.0F, class_1301.field_52443) instanceof class_3966 var10
                        && var10.method_17782() == var1.bdxhuqqfhatyujzyvbx
                        && this.bucoluonrhhcgfjnzzy(var1.bdxhuqqfhatyujzyvbx)
                  )) {
                     return false;
                  }

                  this.bxlmatrogqhhngijwkl.field_1761.method_2918(var5, var1.bdxhuqqfhatyujzyvbx);
               } finally {
                  this.bzihjlvrtzcsqzpemmx = false;
                  this.bipvuizsyjqyokkkfax = null;
                  this.bbjkkoyihbwasrviumr = null;
                  this.bfogcorciqittywcpiy = null;
                  var5.method_36456(var6);
                  var5.method_36457(var7);
                  var5.method_5847(var8);
                  if (!this.bwqgxehyrdjrhkamybu) {
                     this.bhmorngzhhqvjntkfsb();
                  }
               }

               if (this.bwqgxehyrdjrhkamybu && this.sameContext()) {
                  var5.method_6104(class_1268.field_5808);
               }

               return this.bwqgxehyrdjrhkamybu;
            }
         } else {
            return false;
         }
      } else {
         this.bsnsjdockkqsbxwhjkb();
         return false;
      }
   }

   private void bkctflqpmnptkckehdv(
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var1, byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var2
   ) {
      if (this.bzihjlvrtzcsqzpemmx
         && this.bipvuizsyjqyokkkfax != null
         && var1 == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NORMAL
         && this.brrfufjxytmazlcnbkf == this.bipvuizsyjqyokkkfax.bfgozbriowcctdnzwts
         && this.sameContext()
         && this.bytuwlonxondifmypnq()
         && var2 != null
         && this.bbjkkoyihbwasrviumr != null
         && var2.connection() == this.bbjkkoyihbwasrviumr.connection()
         && var2.epoch() == this.bbjkkoyihbwasrviumr.epoch()
         && var2.admittedAttackSerial() == this.bbjkkoyihbwasrviumr.admittedAttackSerial()
         && bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr(var2)) {
         this.bwqgxehyrdjrhkamybu = true;
      }
   }

   private void bsnsjdockkqsbxwhjkb() {
      this.bivhsjbfkzvhssohrcq = null;
      this.bdgijpuwaicbzdkdkjd = null;
   }

   public boolean bolssaliyilmnwgkebm() {
      boolean var1 = this.buxyvdqgzmmvsortrmb;
      this.buxyvdqgzmmvsortrmb = false;
      return var1;
   }

   private boolean btktsyzjpevueiiqpxe(class_1309 var1) {
      class_1799 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_6047();
      if (this.bidrdodlezthjxueijk() && (!this.bicmvmimifigihhqnyk.bmwcsftxhkayxvxszyk() || var2.method_31573(class_3489.field_42611))) {
         double var3 = this.bkctflqpmnptkckehdv(var1, var2);
         com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var5 = com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql();
         if (var5 == null) {
            return false;
         } else {
            List var6 = this.bgqurtxjxahwllrsdlj(var1);

            for (int var7 = 0; var7 < 4; var7++) {
               int var8 = var7;
               List var9 = var6.stream().filter(var2x -> var5.buuuwxrkhcvqfgqfdsm(var2x.slot()) == var8).toList();
               int var10 = com.bulletclient.client.util.bdweqfedteebsuatzjt.bkctflqpmnptkckehdv(
                  this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(),
                  var3,
                  this.baypesftwifvnntguqi.bmwcsftxhkayxvxszyk(),
                  this.bmrgsgeivkjvbsxydty.bhjfvyxsgudcgswdbor(),
                  this.bwcyxsaxujttkmlwzrh.bgchnprwtirmjdwzuhn(),
                  var9
               );
               if (this.bvkwmhzeisgjkjysjrl(var10)) {
                  return this.bkctflqpmnptkckehdv(var10, var1);
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private boolean btewvctgzwuxdhjclwb(class_1309 var1) {
      return this.bkctflqpmnptkckehdv(var1, btaykxshdwqketntxcm.bkctflqpmnptkckehdv.STUN_SLAM);
   }

   private boolean bkctflqpmnptkckehdv(class_1309 var1, btaykxshdwqketntxcm.bkctflqpmnptkckehdv var2) {
      if (bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
         && buyqnnfipfccvsmjvwp(var1)
         && (var2 != btaykxshdwqketntxcm.bkctflqpmnptkckehdv.STUN_SLAM || this.bhrjhaignfswvtycwuq())
         && (var2 == btaykxshdwqketntxcm.bkctflqpmnptkckehdv.SHIELD_BREAK ? this.bzkstwxwvmfnbzwwxya(var1) : this.bhxqotgssmnhsolyerz(var1))) {
         int var3 = bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, var1);
         if (var3 >= 0 && this.bvkwmhzeisgjkjysjrl(this.bjbuqboszjjecjhwvtr(var1)) && this.bkctflqpmnptkckehdv((class_1297)var1, var3)) {
            int var4 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
            byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var5 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
            if (var2 != btaykxshdwqketntxcm.bkctflqpmnptkckehdv.SHIELD_BREAK
               || var5 != null && var5.connection() == this.bqbgafjgupihxcwndql() && var5.epoch() > 0L) {
               if (!this.bmavouzbqhuahgghffg
                  .bkctflqpmnptkckehdv(var1, var4, this.bxlmatrogqhhngijwkl.field_1724.field_6012, this.bmqlibehzqxezwdxufh.bgchnprwtirmjdwzuhn(), var2)) {
                  return false;
               } else {
                  this.byxsnvxzzabedwrmjyz = var2 == btaykxshdwqketntxcm.bkctflqpmnptkckehdv.SHIELD_BREAK ? var5.epoch() : -1L;
                  this.bkctflqpmnptkckehdv(var1, var4);
                  if (!this.bdmvtagzavpyabgrtov(var3, var4)) {
                     this.bxvwuxubsiybgqlsfpb();
                     this.bmavouzbqhuahgghffg.bupjcdexpmkvgzzrtxp();
                     return false;
                  } else {
                     this.bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.COMBO_AXE);
                     return true;
                  }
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

   private boolean bkctflqpmnptkckehdv(class_1297 var1, int var2) {
      if (this.sameContext() && var1 != null && var2 >= 0 && var2 <= 8) {
         class_1799 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var2);
         return !var3.method_7960() && !bxdqzobyltkxlokvcvp(var3) && !(bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, var3) <= 0.0)
            ? bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, var3)
                  .method_76735(this.bxlmatrogqhhngijwkl.field_1724, var1.method_5829(), 0.0)
               && this.bxlmatrogqhhngijwkl.field_1724.method_6057(var1)
            : false;
      } else {
         return false;
      }
   }

   private boolean bkctflqpmnptkckehdv(int var1, class_1297 var2) {
      return this.benumylyzzmtucdkghr(var1, var2, this.bzxsqyoqyczubwrbsly());
   }

   private boolean benumylyzzmtucdkghr(int var1, class_1297 var2, boolean var3) {
      if (this.bauzavxipnyofeelicg) {
         return false;
      } else if (!this.bkctflqpmnptkckehdv(var2, var1)) {
         return false;
      } else if (!this.benumylyzzmtucdkghr(var1, var3)) {
         bpzotoruksazpirqayu.bkctflqpmnptkckehdv(var2, "PREPARED_WEAPON_CHARGE_DENIED");
         this.bauzavxipnyofeelicg = true;
         return false;
      } else if (!this.bdmvtagzavpyabgrtov(var1, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532())) {
         return false;
      } else if ((!var3 || this.bgvblluejcxckkeiogr())
         && !this.bxlmatrogqhhngijwkl.field_1724.method_75202(this.bxlmatrogqhhngijwkl.field_1724.method_6047(), 0)) {
         this.bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NORMAL);
         return true;
      } else {
         bpzotoruksazpirqayu.bkctflqpmnptkckehdv(var2, "PREPARED_WEAPON_CHARGE_DENIED");
         this.bhmorngzhhqvjntkfsb();
         this.bauzavxipnyofeelicg = true;
         return false;
      }
   }

   private boolean benumylyzzmtucdkghr(int var1, boolean var2) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && var1 >= 0 && var1 <= 8) {
         class_1799 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1);
         if (!var3.method_7960() && !this.bxlmatrogqhhngijwkl.field_1724.method_75202(var3, 0) && (!var2 || this.bgvblluejcxckkeiogr())) {
            int var4 = ((LivingEntityAccessor)this.bxlmatrogqhhngijwkl.field_1724).bullet$getAttackStrengthTicker();
            float var5 = Math.max(var2 ? 1.0F : 0.0F, (Float)var3.method_58695(class_9334.field_63635, 0.0F));
            return bynbjgzgcihkvggelze.bvvjsfohvxmiundfxqx(var4, bwhuwxwhsasuqeukpdj.bvvjsfohvxmiundfxqx(this.bxlmatrogqhhngijwkl.field_1724, var3), var5);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv var1) {
      if (var1 == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.COMBO_AXE) {
         this.bbjnwdahqhdvwexwyhz = null;
         this.boinvkweauyqhdjqlpb = 0;
         if (this.becvrsyrjjifqodwoha.captured() && this.bhwywlvcruyzpydeqwf()) {
            this.byfceqoildjgtrmqfmy = this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7972();
            class_10590 var2 = (class_10590)this.byfceqoildjgtrmqfmy.method_58694(class_9334.field_55878);
            this.boinvkweauyqhdjqlpb = var2 == null ? 0 : var2.comp_3481();
         }
      }

      this.bvkxrucaxiusempgrwd = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
      this.bhsncswcavjqkbcbwxz = this.bczpvsylohyyzbgkwja && this.bkctflqpmnptkckehdv(this.bobkvzzyhqobtygjdzm, this.bvkxrucaxiusempgrwd);
      this.bwcgdxltujyouofwvgw = var1;
      this.bfpqhgsnlhzdmbeofmw = this.bxlmatrogqhhngijwkl.field_1724.field_6012;
      this.bjlbfxenoyyrqvntozr = this.bjbptqiykpwbauuykcl = -1L;
   }

   private void bgmygpftnorwjdxczsq() {
      if (this.bhsncswcavjqkbcbwxz) {
         barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var1 = this.bnggrthtqlqmjyqzaxp();
         boolean var2 = this.bxlmatrogqhhngijwkl.method_18854()
            && this.bczpvsylohyyzbgkwja
            && this.bytuwlonxondifmypnq()
            && this.bfpqhgsnlhzdmbeofmw == this.bxlmatrogqhhngijwkl.field_1724.field_6012
            && (Boolean)bzhdekovhqvcoaonnqb.walk(
               var0 -> var0.anyMatch(
                  var0x -> var0x.getDeclaringClass() == class_310.class && var0x.getMethodName().equals(bynteyvwwqyblwoeokh)
                     || var0x.getDeclaringClass() == class_636.class
                        && (var0x.getMethodName().equals(bluuiquyrxnbqhimaxv) || var0x.getMethodName().equals(bqqhzikoresoirpuiav))
               )
            );
         this.bvvnvkpzbxfjzdzomix.bkctflqpmnptkckehdv(var1, Thread.currentThread(), var2);
      }
   }

   private boolean bdmvtagzavpyabgrtov(int var1, int var2) {
      if (!this.sameContext() || var1 < 0 || var1 > 8 || var2 < 0 || var2 > 8 || !this.bkfknygqovicqjpszfg()) {
         return false;
      } else if (this.brrfufjxytmazlcnbkf != null && this.brrfufjxytmazlcnbkf.blnkycjhotsdbmeggss() && this.brrfufjxytmazlcnbkf.bogltrkimytylbnqqve(var1)) {
         class_1661 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_31548();
         if (var3.method_5438(var1).method_7960()) {
            return false;
         } else if (this.bobkvzzyhqobtygjdzm >= 0 && !this.bytuwlonxondifmypnq()) {
            return false;
         } else {
            int var4 = this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm
               ? com.bulletclient.client.module.modules.combat.mace.bvvjsfohvxmiundfxqx.bazocfconrpuzngevyy(var2)
               : var2;
            if (var4 < 0) {
               return false;
            } else {
               boolean var5 = var3.method_67532() != var1;
               if (!var5
                  || bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(
                        this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bqbgafjgupihxcwndql()
                     )
                     && this.bkctflqpmnptkckehdv(var1, bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg())) {
                  boolean var6 = this.bobkvzzyhqobtygjdzm < 0;
                  int var7 = var3.method_67532();
                  boolean var8 = this.bhwywlvcruyzpydeqwf();
                  this.blmxiusrvxqabqbxzwm
                     .bfxqezogxjgsojjjzvw(
                        this.bxlmatrogqhhngijwkl.field_1724,
                        this.bxlmatrogqhhngijwkl.field_1687,
                        var6 ? this.brrfufjxytmazlcnbkf.bwtmjyoodldjlwlvais(var4) : var2,
                        var1
                     );
                  if (var6) {
                     this.bbizuvaoziosfaebcjt = this.brrfufjxytmazlcnbkf.bbxilequnpgufkjwlvr();
                     this.bjwailypctxfslnlmwe = this.brrfufjxytmazlcnbkf.bmiryougixkeffkptzj();
                  }

                  this.bobkvzzyhqobtygjdzm = var1;
                  this.bczpvsylohyyzbgkwja |= var5;
                  if (var5) {
                     var3.method_61496(var1);
                     this.bckiukythwjhnbwpjoh();
                  }

                  if (this.becvrsyrjjifqodwoha.captured()) {
                     class_1297 var9 = this.bmavouzbqhuahgghffg.target() instanceof class_1297 var10 ? var10 : null;
                     if (this.becvrsyrjjifqodwoha.bkctflqpmnptkckehdv(this.befdkyxdvwlsgqbwruu(var9), var7, var1, var8, this.bytuwlonxondifmypnq())) {
                        this.bbjnwdahqhdvwexwyhz = null;
                        this.boinvkweauyqhdjqlpb = 0;
                        this.byfceqoildjgtrmqfmy = this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7972();
                     } else {
                        this.bxvwuxubsiybgqlsfpb();
                     }
                  }

                  return this.bytuwlonxondifmypnq();
               } else {
                  return false;
               }
            }
         }
      } else {
         return false;
      }
   }

   private void bninedywgyvfiqdkajd() {
      this.bwcgdxltujyouofwvgw = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE;
      this.bfpqhgsnlhzdmbeofmw = -1L;
      if (!this.bjwailypctxfslnlmwe) {
         this.bzenjegggrsvkorpunm();
      } else {
         int var1 = this.bbizuvaoziosfaebcjt;
         this.bjlbfxenoyyrqvntozr = (long)this.bxlmatrogqhhngijwkl.field_1724.field_6012 + var1;
         this.bjbptqiykpwbauuykcl = bqbzgavkvbetmivgtsf() + var1 * 50L;
         this.bvvnvkpzbxfjzdzomix
            .bkctflqpmnptkckehdv(this.bnggrthtqlqmjyqzaxp(), this.bxlmatrogqhhngijwkl.field_1724.field_6012, System.nanoTime(), var1, false);
         this.restore();
      }
   }

   private void restore() {
      this.bvkxrucaxiusempgrwd = null;
      this.bhsncswcavjqkbcbwxz = false;
      this.bvvnvkpzbxfjzdzomix.bpmsogbcdjhleerrnsb();
      if (this.bxlmatrogqhhngijwkl.method_18854()) {
         int var1 = this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
         boolean var2 = this.sameContext();
         if (var2 && this.blmxiusrvxqabqbxzwm.btktsyzjpevueiiqpxe(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1)) {
            if (this.bnxnjdpqlnvnoiouarg || !this.bmavouzbqhuahgghffg.bowbyjwdlahookjtrcy(var1)) {
               if (this.bczpvsylohyyzbgkwja) {
                  barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var3 = this.bnggrthtqlqmjyqzaxp();
                  if (var3 == null || !this.bvvnvkpzbxfjzdzomix.matches(var3)) {
                     return;
                  }

                  byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var4 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
                  boolean var5 = var4 != null && var4.connection() == var3.connection() && var4.epoch() == var3.epoch();
                  if (!var5 && !this.bnxnjdpqlnvnoiouarg) {
                     this.bzenjegggrsvkorpunm();
                     return;
                  }

                  this.bvvnvkpzbxfjzdzomix.bkctflqpmnptkckehdv(var3, this.bxlmatrogqhhngijwkl.field_1724.field_6012, System.nanoTime(), 0, true);
                  if (var5) {
                     if (!this.bvvnvkpzbxfjzdzomix
                        .bkctflqpmnptkckehdv(
                           var3,
                           var1,
                           this.bxlmatrogqhhngijwkl.field_1724.field_6012,
                           System.nanoTime(),
                           bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(
                              this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bqbgafjgupihxcwndql()
                           ),
                           true
                        )) {
                        return;
                     }
                  } else if (!bbcajhubpjjjivgrnqs.bsxubcxqdnuuobulofm(
                     this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bqbgafjgupihxcwndql()
                  )) {
                     return;
                  }
               }

               boolean var11 = !this.bnxnjdpqlnvnoiouarg && this.bmavouzbqhuahgghffg.bfsplpozvpdpryttges();
               class_1309 var12 = this.bmavouzbqhuahgghffg.target() instanceof class_1309 var13 && this.bzkstwxwvmfnbzwwxya(var13) ? var13 : null;
               boolean var14 = var11 && this.bhwywlvcruyzpydeqwf();
               boolean var15 = var11
                  && this.bvtghxhpbjalandofex != null
                  && (
                     class_1799.method_7973(
                           this.bvtghxhpbjalandofex, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(this.bmavouzbqhuahgghffg.originalSlot())
                        )
                        || var1 == this.bmavouzbqhuahgghffg.originalSlot()
                           && var14
                           && class_1799.method_7973(this.bvtghxhpbjalandofex, this.byfceqoildjgtrmqfmy)
                  );
               boolean var7 = var14
                  && var12 != null
                  && var15
                  && this.becvrsyrjjifqodwoha
                        .bkctflqpmnptkckehdv(
                           this.befdkyxdvwlsgqbwruu((class_1297)var12),
                           new bpfwyuydxovvnitmeci.benumylyzzmtucdkghr(var1, this.bytuwlonxondifmypnq(), var14),
                           this.bkcjafdbmztwzrqonsx(),
                           this.bzymfstipaveficjkmz()
                        )
                     == var12;
               class_1799 var8 = var7
                  ? this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(this.bmavouzbqhuahgghffg.originalSlot()).method_7972()
                  : null;
               int var9 = this.blmxiusrvxqabqbxzwm.btewvctgzwuxdhjclwb(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var1);
               if (var9 >= 0 && var9 != var1 && this.sameContext()) {
                  byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(
                     this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var9, "AttributeSwap restore"
                  );
                  this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_61496(var9);
                  if (this.bnxnjdpqlnvnoiouarg && this.sameContext()) {
                     int var10 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532();
                     if (var10 == var1) {
                        byulykeufmoxkldhaiw.bkctflqpmnptkckehdv(
                           this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, -1, "AttributeSwap restore"
                        );
                        this.blmxiusrvxqabqbxzwm.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var9, var1);
                        return;
                     }

                     if (var10 == var9) {
                        this.boayzxcusktlahhgnck("cancelled swap restored the previous slot");
                     }
                  }
               }

               if (var11 && this.bmavouzbqhuahgghffg.bhtrpfetwbyhcyfogrv(var9)) {
                  this.blmxiusrvxqabqbxzwm.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var9, var9);
                  this.bobkvzzyhqobtygjdzm = var9;
                  this.bczpvsylohyyzbgkwja = false;
                  this.bwcgdxltujyouofwvgw = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE;
                  this.bfpqhgsnlhzdmbeofmw = this.bjlbfxenoyyrqvntozr = this.bjbptqiykpwbauuykcl = -1L;
                  if (this.becvrsyrjjifqodwoha.captured()) {
                     if (var7
                        && this.sameContext()
                        && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() == var9
                        && class_1799.method_7973(var8, this.bxlmatrogqhhngijwkl.field_1724.method_6047())
                        && this.becvrsyrjjifqodwoha
                           .bkctflqpmnptkckehdv(this.befdkyxdvwlsgqbwruu((class_1297)var12), var1, var9, var14, this.bytuwlonxondifmypnq())) {
                        this.byfceqoildjgtrmqfmy = this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7972();
                        this.bbjnwdahqhdvwexwyhz = null;
                        this.boinvkweauyqhdjqlpb = 0;
                     } else {
                        this.bxvwuxubsiybgqlsfpb();
                     }
                  }
               } else {
                  this.bzenjegggrsvkorpunm();
               }
            }
         } else {
            if (var2 && this.bnxnjdpqlnvnoiouarg) {
               this.boayzxcusktlahhgnck("cancelled swap kept the selected slot");
            }

            this.bzenjegggrsvkorpunm();
         }
      }
   }

   private void bzenjegggrsvkorpunm() {
      this.bxvwuxubsiybgqlsfpb();
      this.bnxnjdpqlnvnoiouarg = false;
      this.bwfrvjveospprothkxt = false;
      this.bxbghiqqdgmulgswwjg = null;
      this.bpopunmxzqbtvbuzjmx = null;
      this.brrfufjxytmazlcnbkf = null;
      this.bfmvaiexzsudhmktckr = null;
      this.bgkhsgaytxnbwekskke();
      this.blmxiusrvxqabqbxzwm.bupjcdexpmkvgzzrtxp();
      this.bvvnvkpzbxfjzdzomix.bldznyoxogfwmrkmgfu();
      this.bczpvsylohyyzbgkwja = this.bhsncswcavjqkbcbwxz = false;
      this.bvkxrucaxiusempgrwd = null;
      this.bobkvzzyhqobtygjdzm = -1;
      this.bjlbfxenoyyrqvntozr = this.bjbptqiykpwbauuykcl = -1L;
      this.bfpqhgsnlhzdmbeofmw = -1L;
      this.bwcgdxltujyouofwvgw = com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE;
   }

   private void bowcxqfcmiqxuqqpbbc(boolean var1) {
      if (this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh
         || this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm) {
         com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var2 = com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh.bjxjvvxrqxexzuzjucd();
         if (var2 != null) {
            var2.bfxqezogxjgsojjjzvw(this.brrfufjxytmazlcnbkf.bbmhjtpwzmcvrguvfwy(), var1);
         }
      }
   }

   private void bhmorngzhhqvjntkfsb() {
      this.boyfoskzzdxiacfkxpt = null;
      this.byxsnvxzzabedwrmjyz = -1L;
      this.bsnsjdockkqsbxwhjkb();
      this.buxyvdqgzmmvsortrmb = false;
      this.bbvhynglibkjccemvnd();
      this.bxvwuxubsiybgqlsfpb();
      this.bwfrvjveospprothkxt = false;
      this.bxbghiqqdgmulgswwjg = null;
      this.bpopunmxzqbtvbuzjmx = null;
      this.bnoeirjvbmpcxsouvmh = null;
      this.byjtitamkwqlzdecxtx = null;
      if (this.bobkvzzyhqobtygjdzm >= 0) {
         this.bnxnjdpqlnvnoiouarg = true;
      }

      this.bdyzlnzkomuloxndycq++;
      this.bgkhsgaytxnbwekskke();
      this.bvkxrucaxiusempgrwd = null;
      this.bjpheldrdrcfamecawf.bupjcdexpmkvgzzrtxp();
      this.restore();
      this.bmavouzbqhuahgghffg.bupjcdexpmkvgzzrtxp();
      this.bdgdfcevnutbjmrbxdt = -1;
      this.bbfizldkxfrkllmtrpy = 0L;
   }

   private boolean bbckjzoanbzkqyxkbne() {
      this.bymtwfrwuwowjlksjqw();
      if (!this.sameContext() || this.byqnzqztrfgouhsheil() != this.bdakcdhjudotxrnrirj) {
         this.bhmorngzhhqvjntkfsb();
         this.brrtufkqopvfwrapssa = this.bxlmatrogqhhngijwkl.field_1724;
         this.bcsayptmquteobpkgqc = this.bxlmatrogqhhngijwkl.field_1687;
         this.bbqswxpldesafimdtsg = this.bqbgafjgupihxcwndql();
         this.bdakcdhjudotxrnrirj = this.byqnzqztrfgouhsheil();
      }

      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null;
   }

   private boolean sameContext() {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1724 == this.brrtufkqopvfwrapssa
         && this.bxlmatrogqhhngijwkl.field_1687 == this.bcsayptmquteobpkgqc
         && this.bqbgafjgupihxcwndql() != null
         && this.bqbgafjgupihxcwndql() == this.bbqswxpldesafimdtsg;
   }

   private Object bqbgafjgupihxcwndql() {
      return this.bxlmatrogqhhngijwkl.method_1562() == null ? null : this.bxlmatrogqhhngijwkl.method_1562().method_48296();
   }

   private barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv bnggrthtqlqmjyqzaxp() {
      barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var1 = this.bvvnvkpzbxfjzdzomix.bxfvjcwzqazlivkurfm();
      return var1 != null && this.sameContext()
         ? new barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bqbgafjgupihxcwndql(), var1.epoch(), this.bgwtbmopfafpjwvplus
         )
         : null;
   }

   private boolean bkctflqpmnptkckehdv(int var1, byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var2) {
      return this.sameContext() && var2 != null && var2.connection() == this.bqbgafjgupihxcwndql() && this.bgwtbmopfafpjwvplus != Long.MAX_VALUE
         ? this.bvvnvkpzbxfjzdzomix
            .bkctflqpmnptkckehdv(
               new barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv(
                  this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, var2.connection(), var2.epoch(), ++this.bgwtbmopfafpjwvplus
               ),
               var1,
               var2.generatedSequence()
            )
         : false;
   }

   public static void bkctflqpmnptkckehdv(Object var0, Object var1, long var2, long var4) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var6 = btystfolxyfyyzdrucb;
      if (var6 != null) {
         var6.bvvnvkpzbxfjzdzomix.bkctflqpmnptkckehdv(var0, var1, var2, var4, Thread.currentThread());
      }
   }

   public static boolean bupjcdexpmkvgzzrtxp(Object var0) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1 = btystfolxyfyyzdrucb;
      return var1 != null && var1.bvvnvkpzbxfjzdzomix.bzasaihdbjxonxhsoky(var0);
   }

   public static void benumylyzzmtucdkghr(Object var0, Object var1, long var2, long var4) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var6 = btystfolxyfyyzdrucb;
      if (var6 != null) {
         barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var7 = var6.bvvnvkpzbxfjzdzomix.bxfvjcwzqazlivkurfm();
         if (var7 != null && var7.connection() == var0 && var7.epoch() == var4) {
            var6.bvvnvkpzbxfjzdzomix.benumylyzzmtucdkghr(var7, var1, var2);
         }
      }
   }

   public static void bkctflqpmnptkckehdv(Object var0, Object var1, long var2, long var4, long var6, boolean var8, boolean var9) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var10 = btystfolxyfyyzdrucb;
      if (var10 != null) {
         barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var11 = var10.bvvnvkpzbxfjzdzomix.bxfvjcwzqazlivkurfm();
         if (var11 != null && var11.connection() == var0 && var11.epoch() == var2) {
            if (var8) {
               var10.bvvnvkpzbxfjzdzomix.bkctflqpmnptkckehdv(var11, var1, var4, var6);
            }

            if (var9) {
               var10.bvvnvkpzbxfjzdzomix.bkctflqpmnptkckehdv(var11, var6);
            }
         }
      }
   }

   public static void bejnpfjcwmdtbantmfv() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var0 = btystfolxyfyyzdrucb;
      if (var0 != null && var0.bxlmatrogqhhngijwkl.method_18854() && var0.bvvnvkpzbxfjzdzomix.bbwfveiccignqpgaccn()) {
         if (var0.bnxnjdpqlnvnoiouarg) {
            var0.restore();
         } else if (var0.sameContext() && var0.bytuwlonxondifmypnq()) {
            barwsbvjfritxjbzkuk.bkctflqpmnptkckehdv var1 = var0.bnggrthtqlqmjyqzaxp();
            byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var2 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
            if (var1 != null
               && var0.bvvnvkpzbxfjzdzomix.matches(var1)
               && var2 != null
               && var2.connection() == var1.connection()
               && var2.epoch() == var1.epoch()) {
               if (var0.bvvnvkpzbxfjzdzomix.bwpafkljuwyhygpojzm()) {
                  var0.restore();
               }
            } else {
               var0.bzenjegggrsvkorpunm();
            }
         } else {
            var0.bzenjegggrsvkorpunm();
         }
      }
   }

   private boolean bytuwlonxondifmypnq() {
      return this.sameContext()
         && this.bobkvzzyhqobtygjdzm >= 0
         && this.blmxiusrvxqabqbxzwm
            .btktsyzjpevueiiqpxe(
               this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532()
            );
   }

   private boolean bkfknygqovicqjpszfg() {
      return this.befdkyxdvwlsgqbwruu(false);
   }

   private boolean befdkyxdvwlsgqbwruu(boolean var1) {
      if (bixdjmcqmjqfaeqceiz.owned()) {
         return false;
      } else if (com.bulletclient.client.module.modules.combat.bhchzcpptyvoksmewkr.bfjaiivbrgrehccgryb()) {
         return false;
      } else if (!this.bknejqrozkauvshcipp
         || this.bxlmatrogqhhngijwkl.field_1724 == null
         || this.bxlmatrogqhhngijwkl.field_1687 == null
         || this.bxlmatrogqhhngijwkl.field_1761 == null
         || this.bxlmatrogqhhngijwkl.method_1562() == null
         || !this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         || this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         || this.bxlmatrogqhhngijwkl.field_1755 != null
         || !this.bxlmatrogqhhngijwkl.method_1569()
         || this.bxlmatrogqhhngijwkl.field_1724.method_6115() && !var1 && !this.bkzxqcjxwjxcpbuqssa
         || com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()) {
         return false;
      } else if (barmyywqevseuzkmjfd.btsodkwiuaumjqekjgx()) {
         return false;
      } else {
         bdmvtagzavpyabgrtov var2 = bdmvtagzavpyabgrtov.bwoysuxljpxjqwwflmq();
         if (var2 != null && var2.bagwytfhleawkxnkliu()) {
            return false;
         } else {
            bylqppvrivjcegolaag var3 = bylqppvrivjcegolaag.buotqjgwwzmqrrvmudm();
            if (var3 != null && var3.bfatqxrsgwaxcpapxre()) {
               return false;
            } else {
               com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv var4 = com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv.bowsysslbojelijzbkj();
               if (var4 != null && var4.bokmuatvkkcujorshaq()) {
                  return false;
               } else {
                  bsnsgoscledcgljnroo var5 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
                  if (var5 != null && var5.blnkycjhotsdbmeggss() && var5.buwzispvqkjblldhina()) {
                     return false;
                  } else {
                     com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var6 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
                     return var6 == null || !var6.bagwytfhleawkxnkliu();
                  }
               }
            }
         }
      }
   }

   private boolean bptsyfmuldenrdukvkp() {
      if (bixdjmcqmjqfaeqceiz.owned()) {
         return false;
      } else if (com.bulletclient.client.module.modules.combat.bhchzcpptyvoksmewkr.bfjaiivbrgrehccgryb()) {
         return false;
      } else if (this.bknejqrozkauvshcipp
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1761 != null
         && this.bxlmatrogqhhngijwkl.method_1562() != null
         && this.bxlmatrogqhhngijwkl.field_1724.method_5805()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_7325()
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && this.bxlmatrogqhhngijwkl.method_1569()
         && !this.bxlmatrogqhhngijwkl.field_1724.method_6115()
         && !com.bulletclient.client.module.modules.misc.bsxubcxqdnuuobulofm.bbuekdlitqsxplvbkrd()
         && !barmyywqevseuzkmjfd.bsqmmbcjctbuskzmnlp()) {
         bdmvtagzavpyabgrtov var1 = bdmvtagzavpyabgrtov.bwoysuxljpxjqwwflmq();
         if (var1 != null && var1.bagwytfhleawkxnkliu()) {
            return false;
         } else {
            bylqppvrivjcegolaag var2 = bylqppvrivjcegolaag.buotqjgwwzmqrrvmudm();
            if (var2 != null && var2.bfatqxrsgwaxcpapxre()) {
               return false;
            } else {
               com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv var3 = com.bulletclient.client.module.modules.player.bkctflqpmnptkckehdv.bowsysslbojelijzbkj();
               if (var3 != null && var3.bokmuatvkkcujorshaq()) {
                  return false;
               } else {
                  bsnsgoscledcgljnroo var4 = bsnsgoscledcgljnroo.bfnhdqfxtnbwlvjlhyz();
                  if (var4 != null && var4.blnkycjhotsdbmeggss() && var4.buwzispvqkjblldhina()) {
                     return false;
                  } else {
                     com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx var5 = com.bulletclient.client.module.modules.player.bvvjsfohvxmiundfxqx.blzmpndmmeqfuweqxec();
                     return var5 == null || !var5.bykvcgbspnnsftomkng();
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   private boolean bdyoawrbljahdmcyqqi(class_1309 var1) {
      return var1 != null
         && var1 != this.bxlmatrogqhhngijwkl.field_1724
         && var1.method_5805()
         && (!this.bxxgsmyvidevkkoxpxf.bmwcsftxhkayxvxszyk() || var1 instanceof class_1657)
         && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.method_5628()) == var1;
   }

   private boolean bzkstwxwvmfnbzwwxya(class_1309 var1) {
      if (!this.bkfknygqovicqjpszfg() || !this.bdyoawrbljahdmcyqqi(var1)) {
         return false;
      } else if (!(this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw)
         && !this.bmavouzbqhuahgghffg.bhoqwnnkycojqgpyllx()) {
         return true;
      } else {
         com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var2 = com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu();
         return var2 != null
            && var2.blnkycjhotsdbmeggss()
            && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var1)
            && !var1.method_31481()
            && var1.method_5863()
            && !var1.method_7325()
            && var2.bngkmnybykltjerwmep(var1);
      }
   }

   private bscbsoeskdkygfawxam.bfxqezogxjgsojjjzvw benumylyzzmtucdkghr(class_1309 var1, int var2) {
      if (this.sameContext() && this.bxlmatrogqhhngijwkl.field_1724 != null && var2 >= 0 && var2 <= 8) {
         double var3 = Math.min(
            this.bvpbavapeyrjuwbhusa.bhjfvyxsgudcgswdbor(),
            bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var2))
         );
         return bscbsoeskdkygfawxam.bqvfnbleutdmpguxhqn(
            this.bzkstwxwvmfnbzwwxya(var1),
            bkctflqpmnptkckehdv(var1, this.bxlmatrogqhhngijwkl.field_1724.method_33571()) <= var3,
            this.bkctflqpmnptkckehdv((class_1297)var1, var2)
         );
      } else {
         return bscbsoeskdkygfawxam.bfxqezogxjgsojjjzvw.CANCEL;
      }
   }

   private boolean bhxqotgssmnhsolyerz(class_1309 var1) {
      if (!this.bzkstwxwvmfnbzwwxya(var1)) {
         return false;
      } else {
         double var2 = Math.min(this.bvpbavapeyrjuwbhusa.bhjfvyxsgudcgswdbor(), this.bxlmatrogqhhngijwkl.field_1724.method_45325(class_5134.field_47759));
         boolean var4 = this.bkctflqpmnptkckehdv(var1, var2);
         if (var4 || bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null) {
            return var4 || this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var5 && var5.method_17782() == var1
               ? bkctflqpmnptkckehdv(var1, this.bxlmatrogqhhngijwkl.field_1724.method_33571()) <= var2 && this.bxlmatrogqhhngijwkl.field_1724.method_6057(var1)
               : false;
         } else {
            return false;
         }
      }
   }

   private boolean bbwqsiwnfkiprbdeoza() {
      return this.bjihiaqmruypcxsgtcj.bmwcsftxhkayxvxszyk() || this.bomqnplrbgyopqvplke.bmwcsftxhkayxvxszyk() && this.bcxgxndhhbbcxcyrlrd.bmwcsftxhkayxvxszyk();
   }

   private boolean bguajfubwodfyosechy() {
      com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv var1 = com.bulletclient.client.module.modules.combat.mace.bkctflqpmnptkckehdv.bfcdnmjvbnbkzilyjxm();
      if (!this.bwfrvjveospprothkxt || var1 != null && var1.bmuldcubxcgraziidor()) {
         if (this.bmavouzbqhuahgghffg.bhoqwnnkycojqgpyllx()) {
            com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var2 = com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu();
            byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var3 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
            if (this.brrfufjxytmazlcnbkf != var2
               || var2 == null
               || !var2.blnkycjhotsdbmeggss()
               || !var2.bbixakrnafnymyfwsat().equals(this.bfmvaiexzsudhmktckr)
               || var3 == null
               || var3.connection() != this.bqbgafjgupihxcwndql()
               || var3.epoch() != this.byxsnvxzzabedwrmjyz) {
               return false;
            }
         }

         return this.bmavouzbqhuahgghffg
            .bkctflqpmnptkckehdv(
               this.bomqnplrbgyopqvplke.bmwcsftxhkayxvxszyk(),
               this.bcxgxndhhbbcxcyrlrd.bmwcsftxhkayxvxszyk(),
               this.bjihiaqmruypcxsgtcj.bmwcsftxhkayxvxszyk(),
               this.bmavouzbqhuahgghffg.bhoqwnnkycojqgpyllx() || this.bhrjhaignfswvtycwuq()
            );
      } else {
         return false;
      }
   }

   private boolean bhrjhaignfswvtycwuq() {
      return this.bsshknuyotiunbabrqe(this.bmnkkttjkjpzhtjvsoq.bftnhtyrririhlmzfns());
   }

   private boolean bsshknuyotiunbabrqe(String var1) {
      if (!"Hold Key".equals(var1)) {
         return true;
      } else {
         class_306 var2 = ((KeyMappingAccessor)this.bxlmatrogqhhngijwkl.field_1690.field_1886).getKey();
         if (var2.method_1442() == class_307.field_1672) {
            int var3 = var2.method_1444();
            return var3 >= 0 && var3 <= 7 && GLFW.glfwGetMouseButton(this.bxlmatrogqhhngijwkl.method_22683().method_4490(), var3) == 1;
         } else {
            return var2.method_1442() == class_307.field_1668
               && var2.method_1444() >= 0
               && class_3675.method_15987(this.bxlmatrogqhhngijwkl.method_22683(), var2.method_1444());
         }
      }
   }

   private boolean bidrdodlezthjxueijk() {
      return this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var1
         ? !var1.bpxpyaaxhsgcpnceswg() || this.bgvblluejcxckkeiogr()
         : !this.bfieodanhmxyuwsrexl.bmwcsftxhkayxvxszyk() || this.bgvblluejcxckkeiogr();
   }

   private boolean bhfgwdctxcsnfbtdwxw() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr var1 = this.benumylyzzmtucdkghr(this::bdweqfedteebsuatzjt);
      if (var1 == null) {
         return false;
      } else {
         if (!this.bixsehvcdddeevkxyqw && "Vanilla / unknown".equals(byulykeufmoxkldhaiw.owner())) {
            bujndhomzbyysvfroeu.bvfdkggjqddsjbfwtoe("physical-contact");
         }

         return this.bkctflqpmnptkckehdv(var1, this::bdweqfedteebsuatzjt);
      }
   }

   private boolean bdweqfedteebsuatzjt(class_1297 var1) {
      return var1 instanceof class_1309 var2
         && this.bdyoawrbljahdmcyqqi(var2)
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var2)
         && var2.method_5863()
         && !var2.method_7325();
   }

   private boolean bekcbkvfqyhwcdobybf() {
      this.boyfoskzzdxiacfkxpt = null;
      if (!this.budptlfctyjckemwucn && !this.bauzavxipnyofeelicg && !this.bnxnjdpqlnvnoiouarg) {
         com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var1 = com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh.bjxjvvxrqxexzuzjucd();
         if ("Vanilla / unknown".equals(byulykeufmoxkldhaiw.owner()) && this.bkctflqpmnptkckehdv(var1)) {
            bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv var2 = bcelrbgusqneyedjyxk.bfxqezogxjgsojjjzvw(
               this.bxlmatrogqhhngijwkl.field_1724,
               this.bxlmatrogqhhngijwkl.field_1724.method_6047(),
               this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(),
               this::bdweqfedteebsuatzjt
            );
            if (var2 != null && this.benumylyzzmtucdkghr(var1)) {
               byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var3 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
               if (var3 == null) {
                  return false;
               } else {
                  this.boyfoskzzdxiacfkxpt = new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx(
                     this.bxlmatrogqhhngijwkl.field_1724,
                     this.bxlmatrogqhhngijwkl.field_1687,
                     this.bqbgafjgupihxcwndql(),
                     var3.epoch(),
                     var2.slot(),
                     this.bxlmatrogqhhngijwkl.field_1724.method_6047().method_7972(),
                     var2.target(),
                     var1,
                     var1.bbixakrnafnymyfwsat(),
                     this.bdakcdhjudotxrnrirj,
                     this.bdyzlnzkomuloxndycq,
                     this.bxlmatrogqhhngijwkl.field_1724.field_6012,
                     System.nanoTime()
                  );
                  bujndhomzbyysvfroeu.bvfdkggjqddsjbfwtoe("queued-contact");
                  this.bidrlttswdcdyftowfe("Click queued: " + this.bomijnsrvtfkzknfpmb);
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

   private boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var1) {
      return var1 != null
         && var1.blnkycjhotsdbmeggss()
         && this.bplhdgtyugdracryfgw.bmwcsftxhkayxvxszyk()
         && this.sameContext()
         && this.bkfknygqovicqjpszfg()
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1904.method_1434()
         && this.bobkvzzyhqobtygjdzm < 0
         && !this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu()
         && !this.bjpheldrdrcfamecawf.bbwfveiccignqpgaccn()
         && !com.bulletclient.client.module.modules.combat.mace.bvgzgwrclrwtmyyzdmz.bsgjhcgcrotdlheiueq()
         && this.bivhsjbfkzvhssohrcq == null
         && this.bjfcyobjrxsgxxdwxfu == null
         && this.bwcgdxltujyouofwvgw == com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bkctflqpmnptkckehdv.NONE
         && this.bfbwlnwqtzsqcatusxq == null
         && !this.bvvnvkpzbxfjzdzomix.bbwfveiccignqpgaccn()
         && !this.bbjbyhekikdpcefxmtw
         && this.benumylyzzmtucdkghr(var1, null)
         && bcelrbgusqneyedjyxk.bghnyqmsipbfbcztnyh(this.bxlmatrogqhhngijwkl.field_1724.method_6047());
   }

   private boolean bcnawrjixxbezfzwdiw() {
      return !this.budptlfctyjckemwucn
         && !this.bauzavxipnyofeelicg
         && !this.bnxnjdpqlnvnoiouarg
         && "Vanilla / unknown".equals(byulykeufmoxkldhaiw.owner())
         && this.bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh.bjxjvvxrqxexzuzjucd())
         && bbcajhubpjjjivgrnqs.bvylopsoacxxgevsmur()
         && !bbyqkpbgykuxfyclqxa.bqvfnbleutdmpguxhqn(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1687, this.bxlmatrogqhhngijwkl.field_1724.field_6012
         )
         && bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, this::bdweqfedteebsuatzjt);
   }

   private void bidrlttswdcdyftowfe(String var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null) {
         long var2 = System.nanoTime();
         long var4 = var2 - this.brvjtilqtjxmybizngz;
         if (var4 < 0L || var4 >= 250000000L && (!var1.equals(this.bxawwhejgcxwudkgcbm) || var4 >= 2000000000L)) {
            this.bxawwhejgcxwudkgcbm = var1;
            this.brvjtilqtjxmybizngz = var2;
            this.bxlmatrogqhhngijwkl.field_1724.method_7353(class_2561.method_43470("[Spear Reach] " + var1), false);
         }
      }
   }

   private boolean benumylyzzmtucdkghr(com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         class_1799 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var2);
         if (var1.bogltrkimytylbnqqve(var2)
            && var1.bucoluonrhhcgfjnzzy(var3)
            && !bxdqzobyltkxlokvcvp(var3)
            && var3.method_58694(class_9334.field_64680) == null) {
            return true;
         }
      }

      return false;
   }

   private boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx var1) {
      if (var1 != null
         && this.bkctflqpmnptkckehdv(var1.owner())
         && var1.owner() == com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh.bjxjvvxrqxexzuzjucd()
         && var1.player() == this.bxlmatrogqhhngijwkl.field_1724
         && var1.world() == this.bxlmatrogqhhngijwkl.field_1687
         && var1.connection() == this.bqbgafjgupihxcwndql()
         && var1.generation() == this.bdyzlnzkomuloxndycq
         && var1.functions() == this.bdakcdhjudotxrnrirj
         && this.byqnzqztrfgouhsheil() == this.bdakcdhjudotxrnrirj
         && var1.settings().equals(var1.owner().bbixakrnafnymyfwsat())
         && this.bxlmatrogqhhngijwkl.field_1724.field_6012 >= var1.tick()
         && this.bxlmatrogqhhngijwkl.field_1724.field_6012 - var1.tick() <= 40
         && System.nanoTime() - var1.nanos() <= 3000000000L
         && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532() == var1.slot()
         && class_1799.method_7973(var1.stack(), this.bxlmatrogqhhngijwkl.field_1724.method_6047())
         && this.bdweqfedteebsuatzjt(var1.target())
         && this.benumylyzzmtucdkghr(var1.owner(), var1.target())) {
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var2 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv var3 = bcelrbgusqneyedjyxk.bfxqezogxjgsojjjzvw(
            this.bxlmatrogqhhngijwkl.field_1724, this.bxlmatrogqhhngijwkl.field_1724.method_6047(), var1.slot(), this::bdweqfedteebsuatzjt
         );
         return var2 != null && var2.epoch() == var1.epoch() && var3 != null && var3.target() == var1.target();
      } else {
         return false;
      }
   }

   private boolean bfuisouscdsqjebgijf() {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bvvjsfohvxmiundfxqx var1 = this.boyfoskzzdxiacfkxpt;
      if (!this.bkctflqpmnptkckehdv(var1)) {
         this.boyfoskzzdxiacfkxpt = null;
         return false;
      } else {
         this.bixsehvcdddeevkxyqw = true;

         boolean var3;
         try {
            com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bhchzcpptyvoksmewkr var2 = this.benumylyzzmtucdkghr(this::bdweqfedteebsuatzjt);
            if (var2 == null) {
               this.bidrlttswdcdyftowfe("Waiting: " + this.bomijnsrvtfkzknfpmb);
               return true;
            }

            this.boyfoskzzdxiacfkxpt = null;
            if (var2.target() == var1.target()) {
               try {
                  if (this.bkctflqpmnptkckehdv(var2, this::bdweqfedteebsuatzjt)) {
                     ((MinecraftAttackInvoker)this.bxlmatrogqhhngijwkl).bullet$invokeStartAttack();
                  }

                  return true;
               } finally {
                  this.bgnwxtktobqxbadfiuo();
               }
            }

            var3 = true;
         } finally {
            this.bixsehvcdddeevkxyqw = false;
         }

         return var3;
      }
   }

   private boolean buwkfnpolylvnodmqxw() {
      int var1 = this.bsvspdxglrmujqvuqjm.bgchnprwtirmjdwzuhn();
      return var1 >= 100 || var1 > 0 && ThreadLocalRandom.current().nextInt(100) < var1;
   }

   private boolean bqbgeaeoacrfzjohqnm() {
      class_746 var1 = this.bxlmatrogqhhngijwkl.field_1724;
      return var1 != null
         && !var1.method_6128()
         && var1.field_6017 > this.bmyoyechgyhzlbequgs.bhjfvyxsgudcgswdbor()
         && (!this.brlplmeuayjeynjrmdu.bmwcsftxhkayxvxszyk() || bqvfnbleutdmpguxhqn(var1));
   }

   private int bjbuqboszjjecjhwvtr(class_1309 var1) {
      if (this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var4) {
         return this.bkctflqpmnptkckehdv(var1, var4);
      } else if (this.bsemswldebkwupzvpdr.bmwcsftxhkayxvxszyk()) {
         return this.barmyywqevseuzkmjfd(var1);
      } else {
         if (this.bpckdcsyoutkkqvnhom.bmwcsftxhkayxvxszyk() && byqzdheuyjzuyzckwpi.bhvdvppnlbjgaonttre(var1) >= this.bdyeattmkgyryhwvgak.bhjfvyxsgudcgswdbor()) {
            int var2 = com.bulletclient.client.util.bdweqfedteebsuatzjt.bkctflqpmnptkckehdv(
               this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(), 0.0, false, 0.0, 1, this.bgqurtxjxahwllrsdlj(var1)
            );
            if (this.bvkwmhzeisgjkjysjrl(var2)) {
               return var2;
            }
         }

         return bxncoqjatpdqxpxgouc(this.bxlmatrogqhhngijwkl.field_1724);
      }
   }

   private boolean bvzdhihqccmybhekazd() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (this.bvkwmhzeisgjkjysjrl(var1)) {
            return true;
         }
      }

      return false;
   }

   private int bupjcdexpmkvgzzrtxp(class_1309 var1) {
      return this.bxncoqjatpdqxpxgouc(var1);
   }

   private int bxncoqjatpdqxpxgouc(class_1309 var1) {
      return this.bkctflqpmnptkckehdv(var1, com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql());
   }

   private int bkctflqpmnptkckehdv(class_1309 var1, com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var2) {
      if (var2 != null && var2.blnkycjhotsdbmeggss() && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         int var3 = -1;
         int var4 = Integer.MAX_VALUE;
         double var5 = -1.0;

         for (int var7 = 0; var7 < 9; var7++) {
            int var8 = var2.buuuwxrkhcvqfgqfdsm(var7);
            if (var8 != Integer.MAX_VALUE && this.bkctflqpmnptkckehdv((class_1297)var1, var7)) {
               double var9 = this.bkctflqpmnptkckehdv(var1, this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var7));
               if (var8 < var4 || var8 == var4 && (var3 < 0 || var2.bfeuzemtatdwqquimch() && var9 > var5 + 0.08)) {
                  var3 = var7;
                  var4 = var8;
                  var5 = var9;
               }
            }
         }

         return var3;
      } else {
         return -1;
      }
   }

   private boolean bxdqzobyltkxlokvcvp(class_1309 var1) {
      com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var2 = com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql();
      if (var2 != null && var2.blnkycjhotsdbmeggss()) {
         boolean var3 = barmyywqevseuzkmjfd.bcbqlqxprgilaoyqcgq(var1);
         if (!var3) {
            return false;
         } else {
            barmyywqevseuzkmjfd var4 = barmyywqevseuzkmjfd.btymdqxjkevqtrjoquf();
            return btgijiflcyrzuvtlifg.bkctflqpmnptkckehdv(
               var3,
               bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb(),
               bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp(),
               var4,
               var4 != null && var4.bstjnesibdytmyqvbvf() == var1
            );
         }
      } else {
         return false;
      }
   }

   private int bduerghvnfxovuowvek(class_1309 var1) {
      com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var2 = com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql();
      int var3 = Integer.MAX_VALUE;
      if (var2 != null) {
         for (int var4 = 0; var4 < 9; var4++) {
            if (this.brxpnmzptdkxjeztnus(var4) && this.bkctflqpmnptkckehdv((class_1297)var1, var4)) {
               var3 = Math.min(var3, var2.buuuwxrkhcvqfgqfdsm(var4));
            }
         }
      }

      ArrayList var7 = new ArrayList();

      for (int var5 = 0; var5 < 9; var5++) {
         if (this.brxpnmzptdkxjeztnus(var5)) {
            class_1799 var6 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var5);
            if (this.bkctflqpmnptkckehdv((class_1297)var1, var5)
               && (var6.method_31574(class_1802.field_49814) || var6.method_31573(class_3489.field_42611) || var6.method_31573(class_3489.field_42612))
               && (!var6.method_31574(class_1802.field_49814) || var2 != null && var3 != Integer.MAX_VALUE && var2.buuuwxrkhcvqfgqfdsm(var5) == var3)) {
               var7.add(new bznjkhxptcwqfojfnmk.bkctflqpmnptkckehdv(var5, this.bkctflqpmnptkckehdv(var1, var6)));
            }
         }
      }

      return bznjkhxptcwqfojfnmk.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(), var7, 0.08);
   }

   private int barmyywqevseuzkmjfd(class_1309 var1) {
      if (this.bxlmatrogqhhngijwkl.field_1724 != null && var1 != null) {
         ArrayList var2 = new ArrayList();

         for (int var3 = 0; var3 < 9; var3++) {
            if (this.brxpnmzptdkxjeztnus(var3)) {
               class_1799 var4 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var3);
               if (var4.method_31574(class_1802.field_49814) && this.bkctflqpmnptkckehdv((class_1297)var1, var3)) {
                  var2.add(new bbrhegaptrijiyhlren.bkctflqpmnptkckehdv(var3, this.bkctflqpmnptkckehdv(var1, var4)));
               }
            }
         }

         return bbrhegaptrijiyhlren.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532(), var2);
      } else {
         return -1;
      }
   }

   private List<com.bulletclient.client.util.bdweqfedteebsuatzjt.bkctflqpmnptkckehdv> bgqurtxjxahwllrsdlj(class_1309 var1) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < 9; var3++) {
         if (this.brxpnmzptdkxjeztnus(var3)) {
            class_1799 var4 = this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var3);
            if (var4.method_31574(class_1802.field_49814)
               && !(
                  this.brrfufjxytmazlcnbkf instanceof com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var5
                     && var5.buuuwxrkhcvqfgqfdsm(var3) == Integer.MAX_VALUE
               )) {
               var2.add(
                  new com.bulletclient.client.util.bdweqfedteebsuatzjt.bkctflqpmnptkckehdv(
                     var3,
                     byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var4, class_1893.field_50158, this.bxlmatrogqhhngijwkl.field_1687),
                     this.bkctflqpmnptkckehdv(var1, var4)
                  )
               );
            }
         }
      }

      return var2;
   }

   private float bkctflqpmnptkckehdv(class_1309 var1, class_1799 var2) {
      return bwhuwxwhsasuqeukpdj.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1724, var1, var2);
   }

   private boolean bvkwmhzeisgjkjysjrl(int var1) {
      return this.bxlmatrogqhhngijwkl.field_1724 != null
         && var1 >= 0
         && var1 < 9
         && this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_5438(var1).method_31574(class_1802.field_49814);
   }

   private static boolean bjbuqboszjjecjhwvtr(class_746 var0) {
      return !var0.method_5765() && !var0.method_6128() && !var0.method_5799() && (var0.method_31549().field_7477 || var0.method_7344().method_7586() >= 7);
   }

   private static boolean bxdqzobyltkxlokvcvp(class_1799 var0) {
      return !var0.method_7960() && var0.method_58694(class_9334.field_63631) != null;
   }

   private static int bupjcdexpmkvgzzrtxp(class_746 var0) {
      int var1 = -1;
      double var2 = -1.0;

      for (int var4 = 0; var4 < 9; var4++) {
         com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw var5 = com.bulletclient.client.module.modules.combat.mace.bfxqezogxjgsojjjzvw.botveuuasytuxfjhbuf();
         if (var5 != null && var5.blnkycjhotsdbmeggss() && var5.bogltrkimytylbnqqve(var4)) {
            class_1799 var6 = var0.method_31548().method_5438(var4);
            if (bynbjgzgcihkvggelze.bkctflqpmnptkckehdv(
               var6.method_31573(class_3489.field_63257),
               bxdqzobyltkxlokvcvp(var6),
               byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var6, class_1893.field_63420, var0.method_73183())
            )) {
               double var7 = barmyywqevseuzkmjfd(var6);
               if (var7 > var2) {
                  var2 = var7;
                  var1 = var4;
               }
            }
         }
      }

      return var1;
   }

   private static int bxncoqjatpdqxpxgouc(class_746 var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         if ((btystfolxyfyyzdrucb == null || btystfolxyfyyzdrucb.brxpnmzptdkxjeztnus(var1))
            && var0.method_31548().method_5438(var1).method_31574(class_1802.field_49814)) {
            return var1;
         }
      }

      return -1;
   }

   private static boolean bduerghvnfxovuowvek(class_1799 var0) {
      class_10590 var1 = (class_10590)var0.method_58694(class_9334.field_55878);
      return var1 != null && var1.comp_3602() > 0.0F;
   }

   private static int bfxqezogxjgsojjjzvw(class_746 var0, class_1297 var1) {
      return btystfolxyfyyzdrucb != null && var1 instanceof class_1309 var2
         ? bscbsoeskdkygfawxam.bkctflqpmnptkckehdv(
            btystfolxyfyyzdrucb::brxpnmzptdkxjeztnus,
            var1x -> bduerghvnfxovuowvek(var0.method_31548().method_5438(var1x)),
            var3 -> btystfolxyfyyzdrucb.bkctflqpmnptkckehdv(var1, var3) && btystfolxyfyyzdrucb.benumylyzzmtucdkghr(var2, var0.method_31548().method_5438(var3))
         )
         : -1;
   }

   public static boolean buyqnnfipfccvsmjvwp(class_1297 var0) {
      if (!(var0 instanceof class_1309 var1)) {
         return false;
      } else {
         bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx var2 = btaomodwytqnozbssan(var1).state();
         return var2 == bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.NATIVE_READY || var2 == bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.RECOVERED_READY;
      }
   }

   private boolean benumylyzzmtucdkghr(class_1309 var1, class_1799 var2) {
      return this.bkctflqpmnptkckehdv(var1, var2, bjikswzugyxptuioqxe.bfxqezogxjgsojjjzvw(this.bxlmatrogqhhngijwkl.field_1724, var1, var2));
   }

   private boolean bkctflqpmnptkckehdv(class_1309 var1, class_1799 var2, float var3) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bssjifcbliuubueddkh var4 = btaomodwytqnozbssan(var1);
      if (var4.state() != bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.NATIVE_READY && var4.state() != bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.RECOVERED_READY) {
         return false;
      } else {
         class_1799 var5 = var4.state() == bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.NATIVE_READY ? var1.method_62821() : var1.method_5998(var1.method_6058());
         return this.bkctflqpmnptkckehdv(var1, var2, var3, var5);
      }
   }

   private boolean bkctflqpmnptkckehdv(class_1309 var1, class_1799 var2, float var3, class_1799 var4) {
      class_10707 var5 = var4 == null ? null : (class_10707)var4.method_58694(class_9334.field_56396);
      if (var5 != null && bduerghvnfxovuowvek(var2)) {
         if (!bscbsoeskdkygfawxam.bylqppvrivjcegolaag(((class_10590)var2.method_58694(class_9334.field_55878)).comp_3602(), var5.comp_3587())) {
            return false;
         } else {
            class_1282 var6 = var1.method_48923().method_48802(this.bxlmatrogqhhngijwkl.field_1724);
            if ((Boolean)var5.comp_3637().map(var6::method_48789).orElse(false)) {
               return false;
            } else {
               class_243 var7 = var6.method_5510();
               double var8 = (float) Math.PI;
               if (var7 != null) {
                  class_243 var10 = var7.method_1020(var1.method_73189());
                  var10 = new class_243(var10.field_1352, 0.0, var10.field_1350).method_1029();
                  var8 = Math.acos(var10.method_1026(var1.method_5631(0.0F, var1.method_5791())));
               }

               return bscbsoeskdkygfawxam.bkctflqpmnptkckehdv(true, var5.method_67202(var6, var3, var8));
            }
         }
      } else {
         return false;
      }
   }

   private static boolean btaykxshdwqketntxcm(class_1297 var0) {
      return var0 instanceof class_1309 var1 ? btaomodwytqnozbssan(var1).intent() : false;
   }

   private void bpegilxiikgifwcyfam() {
      com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var1 = com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql();
      com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var2 = com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu();
      if (this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && var1 != null
         && var1.blnkycjhotsdbmeggss()
         && var1.bgqtknigguqbujogbbt()
         && (var2 == null || !var2.blnkycjhotsdbmeggss())) {
         if (this.bhpkkcxfsqppbedaxcp()) {
            class_238 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_5829().method_1014(48.0);
            boolean var4 = var1.bmxytgchcxksfotxlzq();
            if (var4) {
               List var5 = this.bxlmatrogqhhngijwkl.field_1687.method_18456();
               if (var5.size() <= 32 && this.bacsfgoqwscrczyandd.size() + var5.size() < 64) {
                  for (class_1657 var10 : var5) {
                     if (var10.method_5829().method_994(var3) && this.bobwzwehhhdsnmvhjhg(var10)) {
                        this.befdkyxdvwlsgqbwruu(var10);
                     }
                  }

                  return;
               }
            }

            Class<class_1657> var8 = var4 ? class_1657.class : class_1309.class;

            for (class_1309 var7 : this.bxlmatrogqhhngijwkl.field_1687.method_8390(var8, var3, this::bobwzwehhhdsnmvhjhg)) {
               this.befdkyxdvwlsgqbwruu(var7);
            }
         }
      }
   }

   private boolean bobwzwehhhdsnmvhjhg(class_1309 var1) {
      return var1 != this.bxlmatrogqhhngijwkl.field_1724
         && var1.method_5805()
         && !var1.method_31481()
         && !var1.method_7325()
         && var1.method_5863()
         && !btdhuxcmuxpnhrtwtix.bdleevxvshvexibubff(var1);
   }

   public static com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bssjifcbliuubueddkh btaomodwytqnozbssan(class_1309 var0) {
      com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1 = bouyontlmnjoxlxdzrq();
      return var1 != null && var0 != null
         ? var1.bowcxqfcmiqxuqqpbbc(var0)
         : new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bssjifcbliuubueddkh(bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.UNKNOWN, 0, false);
   }

   private com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bssjifcbliuubueddkh bowcxqfcmiqxuqqpbbc(class_1309 var1) {
      return this.bhpkkcxfsqppbedaxcp()
         ? this.befdkyxdvwlsgqbwruu(var1)
         : new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bssjifcbliuubueddkh(bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.UNKNOWN, 0, false);
   }

   private boolean bhpkkcxfsqppbedaxcp() {
      byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var1 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
      boolean var2 = this.sameContext() && var1 != null && var1.connection() == this.bqbgafjgupihxcwndql();
      if (!var2) {
         this.bbvhynglibkjccemvnd();
         return false;
      } else {
         if (this.bnlrqetptyvxsyxilvg != this.bxlmatrogqhhngijwkl.field_1724
            || this.bzfhrpufbcuhgxsonha != this.bxlmatrogqhhngijwkl.field_1687
            || this.bnanaqgclbkmwmfpsql != var1.connection()
            || this.bzfultalqfnpzjtnvlc != var1.epoch()) {
            this.bbvhynglibkjccemvnd();
            this.bnlrqetptyvxsyxilvg = this.bxlmatrogqhhngijwkl.field_1724;
            this.bzfhrpufbcuhgxsonha = this.bxlmatrogqhhngijwkl.field_1687;
            this.bnanaqgclbkmwmfpsql = var1.connection();
            this.bzfultalqfnpzjtnvlc = var1.epoch();
         }

         return true;
      }
   }

   private com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bssjifcbliuubueddkh befdkyxdvwlsgqbwruu(class_1309 var1) {
      if (var1.method_73183() == this.bxlmatrogqhhngijwkl.field_1687
         && var1.method_5805()
         && !var1.method_31481()
         && this.bxlmatrogqhhngijwkl.field_1687.method_8469(var1.method_5628()) == var1) {
         boolean var2 = var1.method_6115();
         class_1268 var3 = var1.method_6058();
         class_1799 var4 = var1.method_5998(var3);
         class_10707 var5 = (class_10707)var4.method_58694(class_9334.field_56396);
         boolean var6 = var2 && !var4.method_7960() && var5 != null;
         if (!var6) {
            this.bacsfgoqwscrczyandd.remove(var1);
            return new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bssjifcbliuubueddkh(
               var2 ? bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.NOT_BLOCKING : bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.NOT_USING, 0, false
            );
         } else {
            class_1799 var7 = var1.method_6030();
            bbddbjsdejmpxqyokhn.bkctflqpmnptkckehdv var8 = var7.method_7960()
               ? bbddbjsdejmpxqyokhn.bkctflqpmnptkckehdv.EMPTY
               : (bfxqezogxjgsojjjzvw(var4, var7) ? bbddbjsdejmpxqyokhn.bkctflqpmnptkckehdv.MATCHING : bbddbjsdejmpxqyokhn.bkctflqpmnptkckehdv.STALE);
            long var9 = Integer.toUnsignedLong(this.bxlmatrogqhhngijwkl.field_1724.field_6012);
            int var11 = var1.method_6048();
            com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bvgzgwrclrwtmyyzdmz var12 = (com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bvgzgwrclrwtmyyzdmz)this.bacsfgoqwscrczyandd
               .get(var1);
            boolean var13 = var12 != null && var8 == bbddbjsdejmpxqyokhn.bkctflqpmnptkckehdv.MATCHING && var11 < var12.bmvlrepeqnjgchbmvma;
            if (var12 == null
               || var12.bffjuyiqivhzshjhmez != var3
               || !bfxqezogxjgsojjjzvw(var4, var12.bfpwxuviwarixrrqafp)
               || var9 < var12.bvenaeqfhxhgykdonsx
               || var9 - var12.bvenaeqfhxhgykdonsx > 1L
               || var13) {
               if (this.bacsfgoqwscrczyandd.size() >= 64) {
                  this.bacsfgoqwscrczyandd.clear();
               }

               var12 = new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bvgzgwrclrwtmyyzdmz(var3, var4, var9, Math.max(0, var11), var8);
               this.bacsfgoqwscrczyandd.put(var1, var12);
            }

            int var14 = (int)Math.min(2147483647L, Math.max(0L, var9 - var12.bsjnupasnwedysqzhah));
            var12.bvenaeqfhxhgykdonsx = var9;
            if (var8 == bbddbjsdejmpxqyokhn.bkctflqpmnptkckehdv.MATCHING) {
               var12.bmvlrepeqnjgchbmvma = var11;
            }

            var12.btgspsvssbwrfiqpkle = var8;
            bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx var15 = bbddbjsdejmpxqyokhn.bkctflqpmnptkckehdv(
               new bbddbjsdejmpxqyokhn.bfxqezogxjgsojjjzvw(
                  true, true, true, var8, var1.method_62821() != null, var11, var5.method_67197(), new bbddbjsdejmpxqyokhn.benumylyzzmtucdkghr(true, var14, 0)
               )
            );
            if (var15 == bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.RECOVERED_READY
               && this.bmavouzbqhuahgghffg.bhoqwnnkycojqgpyllx()
               && this.bmavouzbqhuahgghffg.target() == var1
               && this.bmavouzbqhuahgghffg.bforhmpjcdvcsgmrdro() != btaykxshdwqketntxcm.benumylyzzmtucdkghr.AXE_ATTACK) {
               var15 = bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.UNKNOWN;
            }

            if (var15 == bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.RECOVERED_READY) {
               this.boayzxcusktlahhgnck("shield cache mismatch; using observed active hand");
            }

            if (var15 == bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.UNKNOWN && var8 != bbddbjsdejmpxqyokhn.bkctflqpmnptkckehdv.MATCHING) {
               this.boayzxcusktlahhgnck("shield use not confirmed; waiting for received use state");
            }

            return new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bssjifcbliuubueddkh(
               var15, var8 == bbddbjsdejmpxqyokhn.bkctflqpmnptkckehdv.MATCHING ? Math.max(0, var11) : var14, true
            );
         }
      } else {
         this.bacsfgoqwscrczyandd.remove(var1);
         return new com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bssjifcbliuubueddkh(
            bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx.UNKNOWN, 0, false
         );
      }
   }

   private static boolean bfxqezogxjgsojjjzvw(class_1799 var0, class_1799 var1) {
      class_1799 var2 = var0.method_7972();
      class_1799 var3 = var1.method_7972();
      var2.method_57381(class_9334.field_49629);
      var3.method_57381(class_9334.field_49629);
      return class_1799.method_7973(var2, var3);
   }

   private void bbvhynglibkjccemvnd() {
      this.bacsfgoqwscrczyandd.clear();
      this.bnlrqetptyvxsyxilvg = this.bzfhrpufbcuhgxsonha = this.bnanaqgclbkmwmfpsql = null;
      this.bzfultalqfnpzjtnvlc = -1L;
   }

   private boolean brxpnmzptdkxjeztnus(int var1) {
      if (this.brrfufjxytmazlcnbkf != null) {
         return this.brrfufjxytmazlcnbkf.blnkycjhotsdbmeggss() && this.brrfufjxytmazlcnbkf.bogltrkimytylbnqqve(var1);
      } else {
         com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var2 = com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm.bawxmgrqubsieqapiql();
         com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var3 = com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw.bkxokeqfhhuxzpimswu();
         return var2 != null && var2.blnkycjhotsdbmeggss() && var2.bogltrkimytylbnqqve(var1)
            || var3 != null && var3.blnkycjhotsdbmeggss() && var3.bogltrkimytylbnqqve(var1);
      }
   }

   private void bckiukythwjhnbwpjoh() {
      if (this.bxlmatrogqhhngijwkl.field_1761 != null) {
         ((MultiPlayerGameModeAccessor)this.bxlmatrogqhhngijwkl.field_1761).bullet$ensureHasSentCarriedItem();
      }
   }

   private static double barmyywqevseuzkmjfd(class_1799 var0) {
      return byqzdheuyjzuyzckwpi.bkctflqpmnptkckehdv(var0, class_1304.field_6173, class_5134.field_47759);
   }

   private static double bfxqezogxjgsojjjzvw(class_746 var0, class_1799 var1) {
      double var2 = bsnlfwozbpxcxqkwyuu.bvvjsfohvxmiundfxqx(var0, var1).method_76739(var0);
      return Double.isFinite(var2) && var2 > 0.0 ? var2 : 0.0;
   }

   private static double bkctflqpmnptkckehdv(class_1297 var0, class_243 var1) {
      class_238 var2 = var0.method_5829();
      double var3 = Math.max(var2.field_1323, Math.min(var2.field_1320, var1.field_1352));
      double var5 = Math.max(var2.field_1322, Math.min(var2.field_1325, var1.field_1351));
      double var7 = Math.max(var2.field_1321, Math.min(var2.field_1324, var1.field_1350));
      return var1.method_1022(new class_243(var3, var5, var7));
   }

   private static long bqbzgavkvbetmivgtsf() {
      return System.nanoTime() / 1000000L;
   }

   private int byqnzqztrfgouhsheil() {
      com.bulletclient.client.module.modules.combat.mace.bsxubcxqdnuuobulofm var1 = com.bulletclient.client.module.modules.combat.mace.bvvjsfohvxmiundfxqx.byvdscgpsajwlqwbmry();
      return (this.bgoytqpbkasfbykycjs.bmwcsftxhkayxvxszyk() ? 2 : 0)
         | (this.bomqnplrbgyopqvplke.bmwcsftxhkayxvxszyk() ? 4 : 0)
         | (this.bjihiaqmruypcxsgtcj.bmwcsftxhkayxvxszyk() ? 8 : 0)
         | (this.bghrlbplzwllepqahlr.bmwcsftxhkayxvxszyk() ? 16 : 0)
         | (this.bhwezstzghzqtclxwdc.bmwcsftxhkayxvxszyk() ? 32 : 0)
         | (this.bplhdgtyugdracryfgw.bmwcsftxhkayxvxszyk() ? 64 : 0)
         | (var1 != null && var1.blnkycjhotsdbmeggss() && var1.bxkezxdhmutukskxzjk() ? 128 : 0);
   }

   private boolean byflkqqorkrhwpqblmm() {
      return (this.byqnzqztrfgouhsheil() & 95) != 0;
   }

   private String bvjyobwbbbhzyoxdyiu() {
      int var1 = this.byqnzqztrfgouhsheil();

      return switch (var1) {
         case 0 -> "No functions";
         case 2 -> "Mace Smash";
         case 4 -> "Shield Break";
         case 8 -> "Stun Slam";
         case 16 -> "Breach";
         case 32 -> "Lunge";
         case 64 -> "Spear Reach";
         case 128 -> "Spear D-tap";
         default -> Integer.bitCount(var1) + " functions";
      };
   }

   private void boayzxcusktlahhgnck(String var1) {
      if ("cancelled swap kept the selected slot".equals(var1)) {
         this.bowcxqfcmiqxuqqpbbc(false);
      } else if ("cancelled swap restored the previous slot".equals(var1)) {
         this.bowcxqfcmiqxuqqpbbc(true);
      }

      if (!var1.equals(this.bubxsitratdojyuppqh)) {
         this.bubxsitratdojyuppqh = var1;
         if (this.bfrijkxejzlqbghxutl.bmwcsftxhkayxvxszyk() && this.bxlmatrogqhhngijwkl.field_1724 != null) {
            this.bxlmatrogqhhngijwkl
               .field_1705
               .method_1743()
               .method_1812(class_2561.method_43470("[AttributeSwap] " + this.bvjyobwbbbhzyoxdyiu() + ": " + var1));
         }
      }
   }

   public String bxfoncmmuqyowybzhtl() {
      com.bulletclient.client.module.modules.combat.mace.bhchzcpptyvoksmewkr var1 = this.brrfufjxytmazlcnbkf;
      return "owner="
         + (var1 == null ? "none" : var1.bbmhjtpwzmcvrguvfwy())
         + " selectedSlot="
         + (this.bxlmatrogqhhngijwkl.field_1724 == null ? -1 : this.bxlmatrogqhhngijwkl.field_1724.method_31548().method_67532())
         + " reservedSlot="
         + this.bobkvzzyhqobtygjdzm
         + " ground="
         + (this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.field_1724.method_24828())
         + " prepared="
         + this.bwcgdxltujyouofwvgw.name()
         + " reject="
         + this.bauzavxipnyofeelicg
         + " breachQueued="
         + (this.bivhsjbfkzvhssohrcq != null)
         + " phase="
         + this.bmavouzbqhuahgghffg.bforhmpjcdvcsgmrdro().name()
         + " followup="
         + this.bjpheldrdrcfamecawf.bbwfveiccignqpgaccn()
         + " restore="
         + this.bvvnvkpzbxfjzdzomix.bbwfveiccignqpgaccn()
         + "/"
         + this.bvvnvkpzbxfjzdzomix.bwpafkljuwyhygpojzm()
         + " cancelled="
         + this.bnxnjdpqlnvnoiouarg
         + " autoMaceCombo="
         + this.bwfrvjveospprothkxt;
   }

   @Override
   public String bmvzrzkeketbzabjbig() {
      return this.bvjyobwbbbhzyoxdyiu()
         + (this.bmavouzbqhuahgghffg.bgsmzwijcvevbsosoiu() ? " | " + this.bmavouzbqhuahgghffg.bforhmpjcdvcsgmrdro().name() : "")
         + (this.bfrijkxejzlqbghxutl.bmwcsftxhkayxvxszyk() && !this.bubxsitratdojyuppqh.isEmpty() ? " | " + this.bubxsitratdojyuppqh : "");
   }

   private static final class benumylyzzmtucdkghr {
      final Object bnmuebmdosmqgucpioe;
      final Object bhlirdpwiycwfdxdtar;
      final Object bmpluqqbwnqktkkdmaj;
      final class_1309 bdxhuqqfhatyujzyvbx;
      final com.bulletclient.client.module.modules.combat.mace.benumylyzzmtucdkghr bfgozbriowcctdnzwts;
      final String bkgufxuqwhybmuazioj;
      final int bwzhpsltasskbpnvaad;
      final int bcnvrcngmtgkbwouewg;
      final int baxziryilwncofnfaut;
      final class_1799 bolbrxnhqeecbvbbrnh;
      final class_1799 bjspksumclcxmrzhuqb;
      final byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv bfblxrlrhyzmcxnvtix;
      final long btymvqlshteuqoojcgx;

      benumylyzzmtucdkghr(
         Object var1,
         Object var2,
         Object var3,
         class_1309 var4,
         com.bulletclient.client.module.modules.combat.mace.benumylyzzmtucdkghr var5,
         int var6,
         int var7,
         int var8,
         class_1799 var9,
         class_1799 var10,
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var11,
         long var12
      ) {
         this.bnmuebmdosmqgucpioe = var1;
         this.bhlirdpwiycwfdxdtar = var2;
         this.bmpluqqbwnqktkkdmaj = var3;
         this.bdxhuqqfhatyujzyvbx = var4;
         this.bfgozbriowcctdnzwts = var5;
         this.bkgufxuqwhybmuazioj = var5.bbixakrnafnymyfwsat();
         this.bwzhpsltasskbpnvaad = var6;
         this.bcnvrcngmtgkbwouewg = var7;
         this.baxziryilwncofnfaut = var8;
         this.bolbrxnhqeecbvbbrnh = var9.method_7972();
         this.bjspksumclcxmrzhuqb = var10.method_7972();
         this.bfblxrlrhyzmcxnvtix = var11;
         this.btymvqlshteuqoojcgx = var12;
      }
   }

   private static enum bfxqezogxjgsojjjzvw {
      PASS,
      DENY,
      RESERVED;
   }

   public record bgwhwihbukxgcmfkmlw(
      bscbsoeskdkygfawxam.bkctflqpmnptkckehdv outcome, com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.brtrqdjaojhkiehriqq dispatch
   ) {
   }

   public static final class bhchzcpptyvoksmewkr {
      private com.bulletclient.client.util.spear.bfxqezogxjgsojjjzvw.benumylyzzmtucdkghr bdlmfpxmojepvhqfios;
      private final bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv bpjyhqmxuwhpknzvwte;
      private final long bhrwbpjcqocvfnxaczv;
      private final int boahdrivfpaqbotcsjl;
      private final int bniaszbmxwshxmsafcx;
      private final class_1799 bnvipmayhcuzcgtnmgu;
      private final String btxlipnyfdzbosbhnxn;
      private final double bnkhmijcavjlfkggxif;
      private final class_3966 bjmgdewlwmelijbjdhk;
      private final bygpzahkczefkkmewur.benumylyzzmtucdkghr blvtzcqqrnstujqjnnf;
      private final boolean bkakisadahjhdshjzfk;
      private final float bdvuvgxhypowytissee;

      private bhchzcpptyvoksmewkr(
         bcelrbgusqneyedjyxk.bkctflqpmnptkckehdv var1,
         long var2,
         int var4,
         int var5,
         class_1799 var6,
         String var7,
         double var8,
         class_3966 var10,
         boolean var11,
         float var12
      ) {
         this.bpjyhqmxuwhpknzvwte = var1;
         this.bhrwbpjcqocvfnxaczv = var2;
         this.boahdrivfpaqbotcsjl = var4;
         this.bniaszbmxwshxmsafcx = var5;
         this.bnvipmayhcuzcgtnmgu = var6.method_7972();
         this.btxlipnyfdzbosbhnxn = var7;
         this.bnkhmijcavjlfkggxif = var8;
         this.bjmgdewlwmelijbjdhk = var10;
         this.bkakisadahjhdshjzfk = var11;
         this.bdvuvgxhypowytissee = var12;
         class_310 var13 = class_310.method_1551();
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var14 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         this.blvtzcqqrnstujqjnnf = new bygpzahkczefkkmewur.benumylyzzmtucdkghr(
            var13.field_1724, var13.field_1687, var14 == null ? null : var14.connection(), var14 == null ? 0L : var14.epoch()
         );
      }

      public class_1309 target() {
         return this.bpjyhqmxuwhpknzvwte.target();
      }

      public int slot() {
         return this.bniaszbmxwshxmsafcx;
      }

      public double bmkjojrxqfjodecysbm() {
         return this.bpjyhqmxuwhpknzvwte.bmkjojrxqfjodecysbm();
      }

      public double bpeyalvsrmqboupfsby() {
         return this.bnkhmijcavjlfkggxif;
      }

      public double distance() {
         return this.bpjyhqmxuwhpknzvwte.distance();
      }
   }

   private static enum bkctflqpmnptkckehdv {
      NONE,
      NORMAL,
      LUNGE,
      COMBO_AXE,
      COMBO_MACE;
   }

   public static final class bqvfnbleutdmpguxhqn {
      private final class_746 bvgiwhrerqzljtcsgsq;
      private final class_638 brbgbtrqazsyjkmkcwg;
      private final Object bkoxpeidcfbfwfytfcf;
      private final class_1309 btfuypalpzppewnxgjf;
      private final com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw bavjubswhwkvrtoarqs;
      private final int bxidaylhdvsgfidkuwv;
      private final int bhwvtekvdmjkjwhymxp;
      private final int bdzlinpedntgznmgypj;
      private final int bbzuccjtabrvekwfxlx;
      private final int bdwjxhkfzawxsysdhfa;
      private final long bvnraghhgskxdajaoen;
      private final class_1799 bejdqdqtqbybbfrkvpz;
      private final class_1799 bvwxwlpibjkzzvrftrd;
      private final String birpqleqprxcibweadv;

      private bqvfnbleutdmpguxhqn(
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq var1,
         class_1309 var2,
         com.bulletclient.client.module.modules.combat.mace.bgwhwihbukxgcmfkmlw var3,
         int var4,
         int var5
      ) {
         this.bvgiwhrerqzljtcsgsq = var1.bxlmatrogqhhngijwkl.field_1724;
         this.brbgbtrqazsyjkmkcwg = var1.bxlmatrogqhhngijwkl.field_1687;
         this.bkoxpeidcfbfwfytfcf = var1.bqbgafjgupihxcwndql();
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var6 = bbcajhubpjjjivgrnqs.bexxcvalmimaonibfwg();
         this.bvnraghhgskxdajaoen = var6 == null ? -1L : var6.epoch();
         this.bdwjxhkfzawxsysdhfa = this.bvgiwhrerqzljtcsgsq.field_6012;
         this.btfuypalpzppewnxgjf = var2;
         this.bavjubswhwkvrtoarqs = var3;
         this.bxidaylhdvsgfidkuwv = this.bvgiwhrerqzljtcsgsq.method_31548().method_67532();
         this.bhwvtekvdmjkjwhymxp = var4;
         this.bdzlinpedntgznmgypj = var1.byqnzqztrfgouhsheil();
         this.bbzuccjtabrvekwfxlx = var5;
         this.bejdqdqtqbybbfrkvpz = this.bvgiwhrerqzljtcsgsq.method_6047().method_7972();
         this.bvwxwlpibjkzzvrftrd = this.bvgiwhrerqzljtcsgsq.method_31548().method_5438(var4).method_7972();
         this.birpqleqprxcibweadv = var3.bbixakrnafnymyfwsat();
      }

      public class_746 player() {
         return this.bvgiwhrerqzljtcsgsq;
      }

      public class_638 level() {
         return this.brbgbtrqazsyjkmkcwg;
      }

      public class_1309 target() {
         return this.btfuypalpzppewnxgjf;
      }

      public int sourceSlot() {
         return this.bxidaylhdvsgfidkuwv;
      }

      public int bujdxdzcbjmbjqnopdv() {
         return this.bhwvtekvdmjkjwhymxp;
      }

      public class_1799 bborzzlpddnfyziubvo() {
         return this.bvwxwlpibjkzzvrftrd.method_7972();
      }

      public String stamp() {
         return this.birpqleqprxcibweadv;
      }
   }

   public final class brtrqdjaojhkiehriqq implements AutoCloseable {
      private final com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn byfyugtmsdjjoyqmaab;
      private final bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv bhiiufubnaisfirnsyq;
      private final byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv bgreeboyfxwzbvmvnck;
      private final float bnwxdhieebmjcbqlteb;
      private final boolean bgjrdqytnzmqvctmqjs;
      private boolean bcfrhaceimsewmwuilb;
      private boolean bxperqmxpuazxoqwocj;

      private brtrqdjaojhkiehriqq(
         com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bqvfnbleutdmpguxhqn var2,
         bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv var3,
         byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv var4,
         float var5,
         boolean var6
      ) {
         this.byfyugtmsdjjoyqmaab = var2;
         this.bhiiufubnaisfirnsyq = var3;
         this.bgreeboyfxwzbvmvnck = var4;
         this.bnwxdhieebmjcbqlteb = var5;
         this.bgjrdqytnzmqvctmqjs = var6;
      }

      public bjosjdfhwlnzargvjfx.bkctflqpmnptkckehdv pose() {
         return this.bhiiufubnaisfirnsyq;
      }

      public boolean bjpfiygqpbibfgnfubw() {
         return this.bgjrdqytnzmqvctmqjs;
      }

      public boolean biifrrjunnyqhwwxhrp() {
         if (brtrqdjaojhkiehriqq.this.bxlmatrogqhhngijwkl.field_1724 != this.byfyugtmsdjjoyqmaab.bvgiwhrerqzljtcsgsq
            || brtrqdjaojhkiehriqq.this.bxlmatrogqhhngijwkl.field_1687 != this.byfyugtmsdjjoyqmaab.brbgbtrqazsyjkmkcwg
            || brtrqdjaojhkiehriqq.this.bqbgafjgupihxcwndql() != this.byfyugtmsdjjoyqmaab.bkoxpeidcfbfwfytfcf) {
            return false;
         } else {
            return this.bgjrdqytnzmqvctmqjs
               ? this.bhiiufubnaisfirnsyq != null && bdouxrpiozhfqfxdiem.boyvuksbgwhdrviylgs() == this.bhiiufubnaisfirnsyq
               : bdouxrpiozhfqfxdiem.buyfhcegrwiqlwlmmmp() == null
                  && bdouxrpiozhfqfxdiem.bxyfecmdmizmnnkxycb() == null
                  && brtrqdjaojhkiehriqq.this.bxlmatrogqhhngijwkl.field_1765 instanceof class_3966 var1
                  && var1.method_17782() == this.byfyugtmsdjjoyqmaab.btfuypalpzppewnxgjf
                  && bhlykzwhukwxffliqda.bfxqezogxjgsojjjzvw(
                     this.byfyugtmsdjjoyqmaab.btfuypalpzppewnxgjf,
                     this.byfyugtmsdjjoyqmaab.bvgiwhrerqzljtcsgsq.method_36454(),
                     this.byfyugtmsdjjoyqmaab.bvgiwhrerqzljtcsgsq.method_36455(),
                     com.bulletclient.client.module.modules.combat.brtrqdjaojhkiehriqq.bfxqezogxjgsojjjzvw(
                        this.byfyugtmsdjjoyqmaab.bvgiwhrerqzljtcsgsq, this.byfyugtmsdjjoyqmaab.bvwxwlpibjkzzvrftrd
                     )
                  );
         }
      }

      public byqbuwazhmkfvahakzg.bkctflqpmnptkckehdv bzyxxmdhdcaamzvolqn() {
         return this.bgreeboyfxwzbvmvnck;
      }

      public boolean admitted() {
         return this.bcfrhaceimsewmwuilb
            ? this.bxperqmxpuazxoqwocj
            : this.bxperqmxpuazxoqwocj
               || brtrqdjaojhkiehriqq.this.bxlmatrogqhhngijwkl.field_1724 == this.byfyugtmsdjjoyqmaab.bvgiwhrerqzljtcsgsq
                  && brtrqdjaojhkiehriqq.this.bxlmatrogqhhngijwkl.field_1687 == this.byfyugtmsdjjoyqmaab.brbgbtrqazsyjkmkcwg
                  && brtrqdjaojhkiehriqq.this.bqbgafjgupihxcwndql() == this.byfyugtmsdjjoyqmaab.bkoxpeidcfbfwfytfcf
                  && bbcajhubpjjjivgrnqs.benumylyzzmtucdkghr(this.bgreeboyfxwzbvmvnck);
      }

      public bscbsoeskdkygfawxam.bkctflqpmnptkckehdv outcome() {
         return this.admitted()
            ? bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.SUBMITTED
            : (this.bcfrhaceimsewmwuilb ? bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.ABORTED : bscbsoeskdkygfawxam.bkctflqpmnptkckehdv.PREPARED);
      }

      public void close() {
         if (!this.bcfrhaceimsewmwuilb) {
            this.bxperqmxpuazxoqwocj = this.admitted();
            this.bcfrhaceimsewmwuilb = true;
            brtrqdjaojhkiehriqq.this.bkctflqpmnptkckehdv(this.byfyugtmsdjjoyqmaab, this.outcome());
            if (brtrqdjaojhkiehriqq.this.bjfcyobjrxsgxxdwxfu == this) {
               brtrqdjaojhkiehriqq.this.bjfcyobjrxsgxxdwxfu = null;
               brtrqdjaojhkiehriqq.this.bhpqzyswpydtdayuslt = false;
               if (!this.bxperqmxpuazxoqwocj && brtrqdjaojhkiehriqq.this.sameContext()) {
                  brtrqdjaojhkiehriqq.this.bhmorngzhhqvjntkfsb();
               }
            }

            brtrqdjaojhkiehriqq.this.bklevxlrjkclxvbiyso();
         }
      }
   }

   public record bssjifcbliuubueddkh(bbddbjsdejmpxqyokhn.bvvjsfohvxmiundfxqx state, int useTicks, boolean intent) {
   }

   public record bsxubcxqdnuuobulofm(class_1309 target, float yaw, float pitch) {
   }

   private static final class bvgzgwrclrwtmyyzdmz {
      final class_1268 bffjuyiqivhzshjhmez;
      final class_1799 bfpwxuviwarixrrqafp;
      long bsjnupasnwedysqzhah;
      long bvenaeqfhxhgykdonsx;
      int bmvlrepeqnjgchbmvma;
      bbddbjsdejmpxqyokhn.bkctflqpmnptkckehdv btgspsvssbwrfiqpkle;

      bvgzgwrclrwtmyyzdmz(class_1268 var1, class_1799 var2, long var3, int var5, bbddbjsdejmpxqyokhn.bkctflqpmnptkckehdv var6) {
         this.bffjuyiqivhzshjhmez = var1;
         this.bfpwxuviwarixrrqafp = var2.method_7972();
         this.bvenaeqfhxhgykdonsx = var3;
         this.bmvlrepeqnjgchbmvma = var5;
         this.btgspsvssbwrfiqpkle = var6;
         this.bsjnupasnwedysqzhah = var3 - (var6 == bbddbjsdejmpxqyokhn.bkctflqpmnptkckehdv.MATCHING ? var5 : 0);
      }
   }

   private record bvvjsfohvxmiundfxqx(
      class_746 player,
      Object world,
      Object connection,
      long epoch,
      int slot,
      class_1799 stack,
      class_1309 target,
      com.bulletclient.client.module.modules.combat.mace.bssjifcbliuubueddkh owner,
      String settings,
      int functions,
      long generation,
      int tick,
      long nanos
   ) {
   }
}
