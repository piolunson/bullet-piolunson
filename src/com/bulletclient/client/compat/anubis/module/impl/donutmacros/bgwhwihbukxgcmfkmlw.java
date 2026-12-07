package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import net.minecraft.class_418;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_742;
import net.minecraft.class_7439;
import net.minecraft.class_746;
import net.minecraft.class_7923;

@Environment(EnvType.CLIENT)
public final class bgwhwihbukxgcmfkmlw extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final String bhwsyceedqtibhozykq = "A to Z";
   private static final String bdsikyimwwdrxflwzsl = "Z to A";
   private static final String bsnowosthidiawgedkk = "Random";
   private static final String bpgdndbyyponrgxylnc = "0123456789_";
   private static final String bxnuxyapljbjsoudumb = "abcdefghijklmnopqrstuvwxyz0123456789_";
   private static final Pattern bwssdshpmgxymetfwqn = Pattern.compile("[A-Za-z0-9._]{1,32}");
   private static final Pattern bplqzitsvjxtbyiqjgk = Pattern.compile("§.");
   private static final Pattern bmvcicxvrzrtqyzcpvy = Pattern.compile("^you need to wait another ([\\d.]+) seconds? to execute a command");
   private static final Pattern bfrjxfpdxdlqrpnzfum = Pattern.compile("(that|this) (user|player) is not online|player is not online");
   private static final Pattern bbqzlhkrjgxbleusvui = Pattern.compile("^you sent (\\S+) (a )?teleport( here)? request");
   private static final int bsuarjermwysahufyfd = 990;
   private static final long bjzqsejjujtkgvjsxha = 5000L;
   private static final long balanpoilkqqzfqcwkg = 5000L;
   private static final long bbhaafvaaqrleyetyrg = 3000L;
   private static final long bxjhfenqzeprzohqnlr = 4000L;
   private static final int byqbuwazhmkfvahakzg = 6;
   private static final long bnzpilorxuyhpycqmrk = 700L;
   private static final long bimjbuciowzntxemaum = 100L;
   private static final long bsnlfwozbpxcxqkwyuu = 4000L;
   private static final int btlkvmwzbwvofsdamlm = 25;
   private static final long bohqxmhvlhlnfocyfpo = 2500L;
   private static final long banxurrmxrbopijymph = 3600000L;
   private static final long bnmlgijgupuufsboknr = 200L;
   private static final long brrqeujfpkkgwonkash = 45000L;
   private static final int bicktmiqaqzukdmzrxk = 4;
   private static final int bkaofnzgxkgroplfqym = 300;
   private static final long bctkatfrdasskhdpzai = 180000L;
   private static final long barwsbvjfritxjbzkuk = 700L;
   private static final long bcelrbgusqneyedjyxk = 600L;
   private static final int bytazxxurefodcpzjkt = 20;
   private static final int buxwgylesshlhtekqng = 40;
   private static final long bvvvguzjwffplwwtmfd = 60000L;
   private static final int bbirpmnjcmqtprpnzfd = 256;
   private static final long bfztmnecqncltoyqths = 400L;
   private static final String[] bhhxczeugahgdlcesjx = new String[]{"netherite", "diamond", "iron", "stone", "golden", "wooden"};
   private final com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn bpfwyuydxovvnitmeci = this.bkctflqpmnptkckehdv(
      "command", new com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn("Command", "tpahere", "tpahere", "tpa")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn byfnjfmkbleuhqaqkar = this.bkctflqpmnptkckehdv(
      "order", new com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn("Order", "A to Z", "A to Z", "Z to A", "Random")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi bpcaafykuvdwwxmcvcg = this.bkctflqpmnptkckehdv(
      "letters",
      new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Letters", "").byfbkffefszbolnfgdo("All letters, or e.g. abc or k-m")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi bnodjjmkijhlnichxfc = this.bkctflqpmnptkckehdv(
      "start-letter",
      new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Start Letter", "").byfbkffefszbolnfgdo("First letter in the order")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bqaczkelxcmkfzsfgvu = this.bkctflqpmnptkckehdv(
      "numbers", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Include 0-9 and _", false)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bbepndfioukcunxadjq = this.bkctflqpmnptkckehdv(
      "bedrock", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Bedrock Players Only", false)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bsamtmpwrguqsegwtkw = this.bkctflqpmnptkckehdv(
      "repeat", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Repeat Forever", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bcjvirxqexlbxrxpcub = this.bkctflqpmnptkckehdv(
      "delay", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Delay (s)", 1.0F, 0.25F, 30.0F).bvgzgwrclrwtmyyzdmz(0.25F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bmgwuanjoyyjunrgrbg = this.bkctflqpmnptkckehdv(
      "skip-offline", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Skip Offline Players", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bftvfpnltsoprdkybff = this.bkctflqpmnptkckehdv(
      "joiners-first", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("New Players First", false)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.btewvctgzwuxdhjclwb buehxemqrdvcwjveuhr = this.bkctflqpmnptkckehdv(
      "never-request", new com.bulletclient.client.compat.anubis.module.setting.btewvctgzwuxdhjclwb("Never Request")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bgpmlwqntghglkrgros = this.bkctflqpmnptkckehdv(
      "send-minutes",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Send For (min, 0 = always)", 0.0F, 0.0F, 240.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz brvxeocqafgvnnsoels = this.bkctflqpmnptkckehdv(
      "rest-minutes",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Then Rest (min)", 0.0F, 0.0F, 240.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bgouqhcggbvykbsyhaa = this.bkctflqpmnptkckehdv(
      "pause-radius", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Pause Radius", 6.0F, 1.0F, 64.0F).bvgzgwrclrwtmyyzdmz(0.5F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz btbwiqazehzzdrdmufi = this.bkctflqpmnptkckehdv(
      "resume-after",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Resume After (s)", 2.5F, 0.0F, 60.0F).bvgzgwrclrwtmyyzdmz(0.5F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bofhgapduicxdmdbfro = this.bkctflqpmnptkckehdv(
      "attack", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Attack", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz brswtwdswihnxfbljbn = this.bkctflqpmnptkckehdv(
      "attack-radius",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Attack Radius", 1.5F, 0.5F, 6.0F).bvgzgwrclrwtmyyzdmz(0.1F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bygchxdgjprclvmnxil = this.bkctflqpmnptkckehdv(
      "sword-slot",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Sword Slot (0 = auto)", 0.0F, 0.0F, 9.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bsuyzaoqwgswiuksfin = this.bkctflqpmnptkckehdv(
      "eat-below",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Eat Below (hearts, 0 = never)", 5.0F, 0.0F, 10.0F)
         .bvgzgwrclrwtmyyzdmz(0.5F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz brdgezmvynkdlztcttg = this.bkctflqpmnptkckehdv(
      "apple-slot",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Apple Slot (0 = auto)", 0.0F, 0.0F, 9.0F).bvgzgwrclrwtmyyzdmz(1.0F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bmhjqmrllvgcwemakxc = this.bkctflqpmnptkckehdv(
      "eat-cooldown",
      new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Eat Cooldown (s)", 2.5F, 0.5F, 30.0F).bvgzgwrclrwtmyyzdmz(0.5F)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bgyaegmefovrwsyzqoh = this.bkctflqpmnptkckehdv(
      "enchanted-first", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Enchanted Apples First", false)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx byeoiltwvdecfekynhv = this.bkctflqpmnptkckehdv(
      "auto-respawn", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Auto Respawn", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi blszfmtbgdcevnfoakn = this.bkctflqpmnptkckehdv(
      "respawn-command", new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Respawn Command", "").byfbkffefszbolnfgdo("e.g. /home")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx bvqwdtlzzeraxzqbvov = this.bkctflqpmnptkckehdv(
      "auto-sell", new com.bulletclient.client.compat.anubis.module.setting.bvvjsfohvxmiundfxqx("Auto Sell", true)
   );
   private final com.bulletclient.client.compat.anubis.module.setting.btewvctgzwuxdhjclwb btpkmxecjrciiqegmmu = this.bkctflqpmnptkckehdv(
      "never-sell",
      new com.bulletclient.client.compat.anubis.module.setting.btewvctgzwuxdhjclwb("Never Sell", "diamond_sword", "golden_apple", "totem_of_undying")
         .brrqeujfpkkgwonkash()
   );
   private final bxdqzobyltkxlokvcvp byckjcnhyxpvfixgjdo = new bxdqzobyltkxlokvcvp(
      this, this.btpkmxecjrciiqegmmu, this::bkctflqpmnptkckehdv, this::bfagnvyzusedcvvwpho
   );
   private final bobwzwehhhdsnmvhjhg bpblymqmeyxppliwbpb = new bobwzwehhhdsnmvhjhg(this);
   private final com.bulletclient.client.compat.anubis.module.impl.donutmacros.brtrqdjaojhkiehriqq bbbylbfvrflvrtjouze = new com.bulletclient.client.compat.anubis.module.impl.donutmacros.brtrqdjaojhkiehriqq();
   private final Queue<String> bhnasapdcgqujnbpzuy = new ConcurrentLinkedQueue();
   private boolean bnytkrackcmtpdcpful = true;
   private String bgtrrkxcduceepwytlp = "";
   private final Set<String> bltvwyjyoacovhekmeu = new HashSet();
   private final Map<String, Long> bmkidlfjcznggslzmyx = new HashMap();
   private final Map<String, Long> bjvoniwwlmsgwheisag = new HashMap();
   private final Set<String> bjszblmzmulbxoczrns = new HashSet();
   private final ArrayDeque<String> bsjkwhcsboophojdsub = new ArrayDeque();
   private com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw bdpykvmljmmlycimotc = com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw.DETECT;
   private int bcghzchfpqjssqbocoz = -1;
   private int biqutwtcazklehpuavf = -1;
   private long bgqtryiycsrotboqiyi;
   private com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr bxmdowyeecwedtuyzil;
   private List<String> bytouiyweukmstghybp = List.of();
   private int bmjkoqbxfhimbhwmopz;
   private com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw bkqkjfzysxwecattyzd;
   private final Map<String, com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv> bhyeeaavizbasbzhvqg = new HashMap();
   private String bvirssefzjundvfevqr = "";
   private boolean bvesegsnsqleihxuqrb;
   private List<String> bmxdhxivyrbvwxcfvtr = List.of();
   private List<String> bofwfygqxkdsquvedti = List.of();
   private int brktlxcunnwfrfvxsef;
   private final List<com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx> btgijiflcyrzuvtlifg = new ArrayList();
   private long bleocrwnmszqkxrrgdp;
   private int biqmuhnvkioxrlpgymu;
   private long bqihhpxgwvpsqfgfjiw;
   private final Map<String, Set<String>> bboeiojkcfzgqgycngt = new HashMap();
   private final ArrayDeque<String> brmwbtgvauhmldeasbp = new ArrayDeque();
   private final Set<String> bbawrqlcjharerstnpe = new HashSet();
   private String bjyedcqanizftwwfnec = "";
   private boolean bvhjllzgioxfpsmuskk;
   private int brbnsbyvapqtnkejmiz;
   private long bnrfgepuetatihovpgs;
   private long baxjewxvdqenxvdizle;
   private String bfffzjbzjdwjdfmymxy = "";
   private long bcpyxyuobgyvcxqhceh;
   private boolean bcrfqhiwqlvqswsbxnm = true;
   private long bhvesgebhwtjecmylww;
   private final List<com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm> brlhurpufknvxxtnlng = new ArrayList();
   private long barhzyuezaudmtvsglg;
   private boolean bfqspasvqkyjpaivmkp;
   private long bdaxlbxapexizofoygi;
   private boolean bclmflwrosfgtfuflej;
   private boolean bpbmvyjjasllmwxqosu;
   private int byqfkdlgslelonqrlay;
   private boolean btxykcrfqkgyotvisbe;
   private float bdouxrpiozhfqfxdiem;
   private long bmbgtfexqjmlowzobzx;
   private boolean bykurqvtgscargricvr;
   private boolean btbapyohvwquerlxebq;
   private boolean bnugayxdmraxexqdpoh;
   private long bpzszimlumznoslvvnq;
   private long bqwdeoxubxaiktiqyrn;
   private int bdfzwhievrfwaznlkmt;
   private int bqdnwialmgazjchfykn;
   private int bxkkmvajnhrtruecana;
   private int bqhugqakrgdlophkxjs;
   private int bjsrnjlsuiuzuawrjxu;
   private int bfnovcydpakgdbvmmtz;
   private int bjuxukgylcsbedognww;
   private int bygpzahkczefkkmewur;
   private int bjosjdfhwlnzargvjfx;

   public bgwhwihbukxgcmfkmlw() {
      super(
         "auto-tpahere",
         "Tpahere Kill Bot",
         "Sends tpahere requests to online players one by one, pauses when someone arrives and fights them. Servers can detect this.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bcuesxoifukoikdxaqm
      );
      this.brxpnmzptdkxjeztnus();
      this.bpcaafykuvdwwxmcvcg.bqvfnbleutdmpguxhqn(this::bllkcguuenhxypmoyyg);
      this.bnodjjmkijhlnichxfc.bqvfnbleutdmpguxhqn(this::bllkcguuenhxypmoyyg);
      this.byfnjfmkbleuhqaqkar.bqvfnbleutdmpguxhqn(this::bllkcguuenhxypmoyyg);
      this.bqaczkelxcmkfzsfgvu.bqvfnbleutdmpguxhqn(this::bllkcguuenhxypmoyyg);
      this.bbepndfioukcunxadjq.bqvfnbleutdmpguxhqn(this::bllkcguuenhxypmoyyg);
      this.bnodjjmkijhlnichxfc.bkctflqpmnptkckehdv(() -> !this.byfnjfmkbleuhqaqkar.bzasaihdbjxonxhsoky("Random"));
      this.brvxeocqafgvnnsoels.bkctflqpmnptkckehdv(() -> this.bgpmlwqntghglkrgros.bxnuxyapljbjsoudumb() > 0.0F);
      this.brswtwdswihnxfbljbn.bkctflqpmnptkckehdv(this.bofhgapduicxdmdbfro::bmwcsftxhkayxvxszyk);
      this.bygchxdgjprclvmnxil.bkctflqpmnptkckehdv(this.bofhgapduicxdmdbfro::bmwcsftxhkayxvxszyk);

      for (com.bulletclient.client.compat.anubis.module.setting.bssjifcbliuubueddkh var5 : new com.bulletclient.client.compat.anubis.module.setting.bssjifcbliuubueddkh[]{
         this.brdgezmvynkdlztcttg, this.bmhjqmrllvgcwemakxc, this.bgyaegmefovrwsyzqoh
      }) {
         var5.bkctflqpmnptkckehdv(() -> this.bsuyzaoqwgswiuksfin.bxnuxyapljbjsoudumb() > 0.0F);
      }

      this.blszfmtbgdcevnfoakn.bkctflqpmnptkckehdv(this.byeoiltwvdecfekynhv::bmwcsftxhkayxvxszyk);
      this.btpkmxecjrciiqegmmu.bkctflqpmnptkckehdv(this.bvqwdtlzzeraxzqbvov::bmwcsftxhkayxvxszyk);
      this.bvqwdtlzzeraxzqbvov.bqvfnbleutdmpguxhqn(() -> {
         if (!this.bvqwdtlzzeraxzqbvov.bmwcsftxhkayxvxszyk()) {
            this.byckjcnhyxpvfixgjdo.btewvctgzwuxdhjclwb(class_310.method_1551());
         }
      });
      this.buehxemqrdvcwjveuhr.bxjhfenqzeprzohqnlr();
      this.blszfmtbgdcevnfoakn.bxjhfenqzeprzohqnlr();
   }

   @Override
   public boolean bhobugchdsaaunxcako() {
      return false;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.babahzfpygqcotfqyis();
      if (this.bnytkrackcmtpdcpful || !this.bmsiagvvqmtpsklemjm().contains(this.bgtrrkxcduceepwytlp)) {
         this.bgtrrkxcduceepwytlp = this.bxrvlhdblkyivcucihw();
         this.bltvwyjyoacovhekmeu.clear();
         this.bnytkrackcmtpdcpful = false;
      }

      this.bkctflqpmnptkckehdv(
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
            .bgwhwihbukxgcmfkmlw("Started ")
            .bgwhwihbukxgcmfkmlw("/" + this.bpfwyuydxovvnitmeci.bftnhtyrririhlmzfns())
            .bgwhwihbukxgcmfkmlw(", ")
            .bgwhwihbukxgcmfkmlw(this.bcyeaqzclempixplgps())
            .bgwhwihbukxgcmfkmlw(this.byfnjfmkbleuhqaqkar.bzasaihdbjxonxhsoky("Random") ? "" : " from " + this.bgtrrkxcduceepwytlp.toUpperCase(Locale.ROOT))
            .bgwhwihbukxgcmfkmlw(", every ")
            .bgwhwihbukxgcmfkmlw(bhxqotgssmnhsolyerz(this.delayMs()))
            .bgwhwihbukxgcmfkmlw(this.bofhgapduicxdmdbfro.bmwcsftxhkayxvxszyk() ? ", attacking" : "")
      );
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.bdyoawrbljahdmcyqqi(this);
      com.bulletclient.client.compat.anubis.util.bhchzcpptyvoksmewkr.bokasixbejnklqzddai.bhxqotgssmnhsolyerz(this);
      this.babahzfpygqcotfqyis();
      com.bulletclient.client.compat.anubis.util.pvp.bfxqezogxjgsojjjzvw.btewvctgzwuxdhjclwb();
      bhchzcpptyvoksmewkr.bhchzcpptyvoksmewkr(this);
      if (this.blnkycjhotsdbmeggss()) {
         this.setEnabled(false);
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.byckjcnhyxpvfixgjdo.btewvctgzwuxdhjclwb(class_310.method_1551());
      this.bvgzgwrclrwtmyyzdmz(class_310.method_1551());
      this.bbbylbfvrflvrtjouze.bupjcdexpmkvgzzrtxp();
      this.bhnasapdcgqujnbpzuy.clear();
      this.bkqkjfzysxwecattyzd = null;
      this.bxmdowyeecwedtuyzil = null;
      if (this.bqdnwialmgazjchfykn > 0 || this.bfnovcydpakgdbvmmtz > 0) {
         this.bkctflqpmnptkckehdv(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bgwhwihbukxgcmfkmlw(this.bkbpqntxdpwqeeamyio())
         );
      }
   }

   private void bllkcguuenhxypmoyyg() {
      this.bnytkrackcmtpdcpful = true;
      if (this.blnkycjhotsdbmeggss()) {
         this.babahzfpygqcotfqyis();
         this.bgtrrkxcduceepwytlp = this.bxrvlhdblkyivcucihw();
         this.bltvwyjyoacovhekmeu.clear();
         this.bnytkrackcmtpdcpful = false;
      }
   }

   private void babahzfpygqcotfqyis() {
      long var1 = System.currentTimeMillis();
      this.bbbylbfvrflvrtjouze.bupjcdexpmkvgzzrtxp();
      this.bhnasapdcgqujnbpzuy.clear();
      this.bmkidlfjcznggslzmyx.clear();
      this.bjvoniwwlmsgwheisag.clear();
      this.bjszblmzmulbxoczrns.clear();
      this.bsjkwhcsboophojdsub.clear();
      this.bdpykvmljmmlycimotc = com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw.DETECT;
      this.bcghzchfpqjssqbocoz = -1;
      this.biqutwtcazklehpuavf = -1;
      this.bxmdowyeecwedtuyzil = null;
      this.bytouiyweukmstghybp = List.of();
      this.bmjkoqbxfhimbhwmopz = 0;
      this.bkqkjfzysxwecattyzd = null;
      this.bhyeeaavizbasbzhvqg.clear();
      this.bvirssefzjundvfevqr = "";
      this.bvesegsnsqleihxuqrb = false;
      this.btgijiflcyrzuvtlifg.clear();
      this.bofwfygqxkdsquvedti = List.of();
      this.brktlxcunnwfrfvxsef = 0;
      this.biqmuhnvkioxrlpgymu = 0;
      this.bboeiojkcfzgqgycngt.clear();
      this.brmwbtgvauhmldeasbp.clear();
      this.bbawrqlcjharerstnpe.clear();
      class_310 var3 = class_310.method_1551();
      this.bjyedcqanizftwwfnec = var3.method_1548() == null ? "" : bzmjafghqhyoewxwcdt(var3.method_1548().method_1676());
      this.bvhjllzgioxfpsmuskk = false;
      this.brbnsbyvapqtnkejmiz = 0;
      this.bnrfgepuetatihovpgs = 0L;
      this.baxjewxvdqenxvdizle = 0L;
      this.bfffzjbzjdwjdfmymxy = "";
      this.bcrfqhiwqlvqswsbxnm = true;
      this.bhvesgebhwtjecmylww = var1;
      this.brlhurpufknvxxtnlng.clear();
      this.barhzyuezaudmtvsglg = 0L;
      this.bfqspasvqkyjpaivmkp = false;
      this.bdaxlbxapexizofoygi = var1;
      this.bclmflwrosfgtfuflej = false;
      this.bpbmvyjjasllmwxqosu = false;
      this.bmbgtfexqjmlowzobzx = 0L;
      this.bykurqvtgscargricvr = false;
      this.btbapyohvwquerlxebq = false;
      this.bnugayxdmraxexqdpoh = false;
      this.bdfzwhievrfwaznlkmt = 0;
      this.byckjcnhyxpvfixgjdo.bobwzwehhhdsnmvhjhg();
      this.bpblymqmeyxppliwbpb.bobwzwehhhdsnmvhjhg();
      this.bjsrnjlsuiuzuawrjxu = 0;
      this.bqhugqakrgdlophkxjs = 0;
      this.bxkkmvajnhrtruecana = 0;
      this.bqdnwialmgazjchfykn = 0;
      this.bjosjdfhwlnzargvjfx = 0;
      this.bygpzahkczefkkmewur = 0;
      this.bjuxukgylcsbedognww = 0;
      this.bfnovcydpakgdbvmmtz = 0;
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onPacket(com.bulletclient.client.compat.anubis.event.impl.bvgzgwrclrwtmyyzdmz var1) {
      class_2596 var3 = var1.bvnzeoacxveukyzsydh;
      class_7439 var2;
      if (var3 instanceof class_7439 && (var2 = (class_7439)var3).comp_763() != null && this.bhnasapdcgqujnbpzuy.size() < 256) {
         this.bhnasapdcgqujnbpzuy.offer(var2.comp_763().getString());
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onTick(com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya var1) {
      class_310 var2 = class_310.method_1551();
      class_746 var3 = var2.field_1724;
      class_634 var4 = var2.method_1562();
      if (var3 != null && var2.field_1687 != null && var4 != null && var2.field_1761 != null) {
         this.bpblymqmeyxppliwbpb.bdyoawrbljahdmcyqqi(var2);
         long var5 = System.currentTimeMillis();
         this.bhchzcpptyvoksmewkr(var5);
         if (var5 - this.bhvesgebhwtjecmylww > 60000L) {
            this.btewvctgzwuxdhjclwb(var5);
         }

         if (this.bkctflqpmnptkckehdv(var2, var3, var5)) {
            this.byckjcnhyxpvfixgjdo.btewvctgzwuxdhjclwb(var2);
            this.bqxnpeqcjtzsnnivdcq();
         } else {
            this.bkctflqpmnptkckehdv(var4);
            this.bkctflqpmnptkckehdv(var2, var3);
            if (this.byckjcnhyxpvfixgjdo.active() && (!this.brlhurpufknvxxtnlng.isEmpty() || this.bkctflqpmnptkckehdv(var3, var5))) {
               this.byckjcnhyxpvfixgjdo.btewvctgzwuxdhjclwb(var2);
            }

            if (!this.bfxqezogxjgsojjjzvw(var2, var3, var5) && !this.benumylyzzmtucdkghr(var2, var3, var5)) {
               this.benumylyzzmtucdkghr(var2, var3);
               this.bssjifcbliuubueddkh(var5);
               if (this.bdyoawrbljahdmcyqqi(var5)) {
                  this.bqxnpeqcjtzsnnivdcq();
               } else if (this.bvqwdtlzzeraxzqbvov.bmwcsftxhkayxvxszyk()
                  && this.byckjcnhyxpvfixgjdo
                     .bkctflqpmnptkckehdv(var2, var3, var4, var5, var5 >= this.baxjewxvdqenxvdizle && var5 - this.bnrfgepuetatihovpgs >= 400L)) {
                  this.bqxnpeqcjtzsnnivdcq();
               } else if (!this.bzkstwxwvmfnbzwwxya(var5) && var5 >= this.baxjewxvdqenxvdizle) {
                  this.bkctflqpmnptkckehdv(var4, var5);
               }
            } else {
               this.bqxnpeqcjtzsnnivdcq();
            }
         }
      } else {
         this.byckjcnhyxpvfixgjdo.btewvctgzwuxdhjclwb(var2);
         this.bvgzgwrclrwtmyyzdmz(var2);
         this.bqxnpeqcjtzsnnivdcq();
      }
   }

   private void bqxnpeqcjtzsnnivdcq() {
      if (this.bkqkjfzysxwecattyzd != null) {
         this.bkqkjfzysxwecattyzd.bbrhegaptrijiyhlren = true;
      }
   }

   private void bkctflqpmnptkckehdv(class_634 var1, long var2) {
      switch (this.bdpykvmljmmlycimotc) {
         case DETECT:
            this.bvgzgwrclrwtmyyzdmz(var2);
            break;
         case COLLECT:
            this.benumylyzzmtucdkghr(var1, var2);
            break;
         case SEND:
            this.bfxqezogxjgsojjjzvw(var1, var2);
            break;
         case PICK:
            this.bvvjsfohvxmiundfxqx(var1, var2);
      }
   }

   private void bvgzgwrclrwtmyyzdmz(long var1) {
      String var3 = this.byfnjfmkbleuhqaqkar.bzasaihdbjxonxhsoky("Random") ? "a" : this.bgtrrkxcduceepwytlp;
      if (this.bcghzchfpqjssqbocoz < 0 && this.biqutwtcazklehpuavf < 0) {
         this.bcghzchfpqjssqbocoz = this.bbbylbfvrflvrtjouze
            .bkctflqpmnptkckehdv(this.bmxhdmsyyewusypwexs(var3), com.bulletclient.client.compat.anubis.util.bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.SLASH);
         this.biqutwtcazklehpuavf = this.bbbylbfvrflvrtjouze
            .bkctflqpmnptkckehdv(this.bmxhdmsyyewusypwexs(var3), com.bulletclient.client.compat.anubis.util.bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.BARE);
         this.bgqtryiycsrotboqiyi = var1 + 5000L;
      } else {
         if (this.bbbylbfvrflvrtjouze.bxncoqjatpdqxpxgouc(this.bcghzchfpqjssqbocoz) != null) {
            this.bbbylbfvrflvrtjouze.bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.SLASH);
         } else if (this.bbbylbfvrflvrtjouze.bxncoqjatpdqxpxgouc(this.biqutwtcazklehpuavf) != null) {
            this.bbbylbfvrflvrtjouze.bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.util.bhchzcpptyvoksmewkr.bkctflqpmnptkckehdv.BARE);
         } else if (var1 < this.bgqtryiycsrotboqiyi) {
            return;
         }

         this.bbbylbfvrflvrtjouze.bxdqzobyltkxlokvcvp(this.bcghzchfpqjssqbocoz);
         this.bbbylbfvrflvrtjouze.bxdqzobyltkxlokvcvp(this.biqutwtcazklehpuavf);
         if (this.bftvfpnltsoprdkybff.bmwcsftxhkayxvxszyk()) {
            this.bbmcqzmcnkdjquxjuuo();
         }

         if (this.byfnjfmkbleuhqaqkar.bzasaihdbjxonxhsoky("Random")) {
            this.bkctflqpmnptkckehdv(
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bgwhwihbukxgcmfkmlw("Random order, letters ")
                  .bgwhwihbukxgcmfkmlw(String.join("", this.bmsiagvvqmtpsklemjm()).toUpperCase(Locale.ROOT))
            );
            this.bdpykvmljmmlycimotc = com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw.PICK;
         } else {
            this.bvadtgpruvqrxlsqmkd();
         }
      }
   }

   private void bvadtgpruvqrxlsqmkd() {
      this.bxmdowyeecwedtuyzil = new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr(
         this.bgtrrkxcduceepwytlp
      );
      this.bdpykvmljmmlycimotc = com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw.COLLECT;
   }

   private void benumylyzzmtucdkghr(class_634 var1, long var2) {
      if (this.bxmdowyeecwedtuyzil.bsxubcxqdnuuobulofm(var1, var2)) {
         com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr var4 = this.bxmdowyeecwedtuyzil;
         this.bxmdowyeecwedtuyzil = null;
         if (this.byfnjfmkbleuhqaqkar.bzasaihdbjxonxhsoky("Random")) {
            com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var5 = this.bzujzkwqutjsgvveokp(
               var4.bxwyxoqcyrutjkuwgju
            );
            var5.bazvxmnmahfyotnzltp = true;
            var5.brqxymwzqqbcxguwrbl = var2;
            var5.bkhrarxwflnakigjrqi = var4.bkhrarxwflnakigjrqi;
            var5.bybdmbyuaazegriicty = this.brtrqdjaojhkiehriqq(var4.bkhrarxwflnakigjrqi);
            if (var4.bkhrarxwflnakigjrqi.isEmpty()) {
               this.bkctflqpmnptkckehdv(
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                     .bgwhwihbukxgcmfkmlw(var4.beyzjmqvivnzbhleogc ? "No answer for " : "No names for ")
                     .bgwhwihbukxgcmfkmlw(var4.bxwyxoqcyrutjkuwgju.toUpperCase(Locale.ROOT))
               );
            }

            this.bdpykvmljmmlycimotc = com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw.PICK;
         } else {
            this.bytouiyweukmstghybp = this.brtrqdjaojhkiehriqq(var4.bkhrarxwflnakigjrqi);
            this.bmjkoqbxfhimbhwmopz = 0;
            if (this.bytouiyweukmstghybp.isEmpty()) {
               this.bkctflqpmnptkckehdv(
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                     .bgwhwihbukxgcmfkmlw(var4.beyzjmqvivnzbhleogc ? "No answer for " : "No new names for ")
                     .bgwhwihbukxgcmfkmlw(var4.bxwyxoqcyrutjkuwgju.toUpperCase(Locale.ROOT))
                     .bgwhwihbukxgcmfkmlw(var4.beyzjmqvivnzbhleogc ? ", next letter" : "")
               );
            } else {
               this.bkctflqpmnptkckehdv(
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                     .bgwhwihbukxgcmfkmlw(bhvdvppnlbjgaonttre(var4.bxwyxoqcyrutjkuwgju) ? "Letter " : "Prefix ")
                     .bgwhwihbukxgcmfkmlw(var4.bxwyxoqcyrutjkuwgju.toUpperCase(Locale.ROOT))
                     .bgwhwihbukxgcmfkmlw(": ")
                     .bgwhwihbukxgcmfkmlw(this.bytouiyweukmstghybp.size())
                     .bgwhwihbukxgcmfkmlw(this.bytouiyweukmstghybp.size() == 1 ? " player" : " players")
                     .bgwhwihbukxgcmfkmlw(var4.brnzslnirpznmwvrbev ? " (past the 1000 cap)" : "")
               );
            }

            this.bdpykvmljmmlycimotc = com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw.SEND;
         }
      }
   }

   private void bfxqezogxjgsojjjzvw(class_634 var1, long var2) {
      if (this.bkqkjfzysxwecattyzd == null) {
         this.bkqkjfzysxwecattyzd = this.bnpljpcmjbfqvzuxwpm();
      }

      while (this.bkqkjfzysxwecattyzd == null && this.bmjkoqbxfhimbhwmopz < this.bytouiyweukmstghybp.size()) {
         String var4;
         String var5;
         if (!this.bltvwyjyoacovhekmeu.contains(var5 = bszckwcugsbsuzhekpq(var4 = (String)this.bytouiyweukmstghybp.get(this.bmjkoqbxfhimbhwmopz++)))
            && !this.bfxqezogxjgsojjjzvw(var5, var2)
            && !this.bmmkgxmjvlxlvmqsszn(var4)) {
            this.bkqkjfzysxwecattyzd = new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw(var4, false);
         }
      }

      if (this.bkqkjfzysxwecattyzd == null) {
         this.bxlraztmllphwtpnrkh();
      } else {
         if (this.bkqkjfzysxwecattyzd.bgwhwihbukxgcmfkmlw(var1, var2)
            != com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.brtrqdjaojhkiehriqq.WAIT) {
            this.bkqkjfzysxwecattyzd = null;
         }
      }
   }

   private void bvvjsfohvxmiundfxqx(class_634 var1, long var2) {
      if (this.bkqkjfzysxwecattyzd == null) {
         this.bkqkjfzysxwecattyzd = this.bnpljpcmjbfqvzuxwpm();
      }

      if (this.bkqkjfzysxwecattyzd == null) {
         List var4 = this.bmsiagvvqmtpsklemjm();

         for (int var5 = 0; var5 < var4.size() + 4 && this.bkqkjfzysxwecattyzd == null; var5++) {
            String var6 = this.bkctflqpmnptkckehdv(var4, var2);
            if (var6 == null) {
               if (!this.bsamtmpwrguqsegwtkw.bmwcsftxhkayxvxszyk()) {
                  this.bimobfjadcpavqmkrgb("Finished the random pass.");
                  return;
               }

               this.bgwhwihbukxgcmfkmlw(var4);
               var6 = this.bkctflqpmnptkckehdv(var4, var2);
               if (var6 == null) {
                  this.bimobfjadcpavqmkrgb("No names found for these letters.");
                  return;
               }

               this.bkctflqpmnptkckehdv(
                  com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bgwhwihbukxgcmfkmlw("Random pass done, starting over.")
               );
            }

            com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var7 = this.bzujzkwqutjsgvveokp(var6);
            if (!var7.bazvxmnmahfyotnzltp || bkctflqpmnptkckehdv(var7, var2)) {
               this.bxmdowyeecwedtuyzil = new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.benumylyzzmtucdkghr(var6);
               this.bdpykvmljmmlycimotc = com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bgwhwihbukxgcmfkmlw.COLLECT;
               return;
            }

            if (!var7.bybdmbyuaazegriicty.isEmpty()) {
               List var8 = var7.bybdmbyuaazegriicty;
               int var9 = ThreadLocalRandom.current().nextInt(var8.size());
               String var10 = (String)var8.get(var9);
               var8.set(var9, (String)var8.get(var8.size() - 1));
               var8.remove(var8.size() - 1);
               this.bvirssefzjundvfevqr = var6;
               if (!this.bmmkgxmjvlxlvmqsszn(var10) && !this.bltvwyjyoacovhekmeu.contains(bszckwcugsbsuzhekpq(var10))) {
                  this.bkqkjfzysxwecattyzd = new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw(
                     var10, false
                  );
               }
            }
         }

         if (this.bkqkjfzysxwecattyzd == null) {
            return;
         }
      }

      if (this.bkqkjfzysxwecattyzd.bgwhwihbukxgcmfkmlw(var1, var2)
         != com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.brtrqdjaojhkiehriqq.WAIT) {
         this.bkqkjfzysxwecattyzd = null;
      }
   }

   private String bkctflqpmnptkckehdv(List<String> var1, long var2) {
      ArrayList var4 = new ArrayList();

      for (String var6 : var1) {
         com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var7 = (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv)this.bhyeeaavizbasbzhvqg
            .get(var6);
         if (var7 == null
            || !var7.bazvxmnmahfyotnzltp
            || !var7.bybdmbyuaazegriicty.isEmpty()
            || this.bsamtmpwrguqsegwtkw.bmwcsftxhkayxvxszyk() && bkctflqpmnptkckehdv(var7, var2)) {
            var4.add(var6);
         }
      }

      if (var4.size() > 1 && !this.bvirssefzjundvfevqr.isEmpty()) {
         ArrayList var8 = new ArrayList(var4);
         var8.remove(this.bvirssefzjundvfevqr);
         if (!var8.isEmpty()) {
            var4 = var8;
         }
      }

      return var4.isEmpty() ? null : (String)var4.get(ThreadLocalRandom.current().nextInt(var4.size()));
   }

   private void bgwhwihbukxgcmfkmlw(List<String> var1) {
      this.bltvwyjyoacovhekmeu.clear();

      for (String var3 : var1) {
         com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var4 = (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv)this.bhyeeaavizbasbzhvqg
            .get(var3);
         if (var4 != null && var4.bazvxmnmahfyotnzltp) {
            var4.bybdmbyuaazegriicty = this.brtrqdjaojhkiehriqq(var4.bkhrarxwflnakigjrqi);
         }
      }
   }

   private com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv bzujzkwqutjsgvveokp(String var1) {
      return (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv)this.bhyeeaavizbasbzhvqg
         .computeIfAbsent(var1, var0 -> new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv());
   }

   private static boolean bkctflqpmnptkckehdv(
      com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bkctflqpmnptkckehdv var0, long var1
   ) {
      return var1 - var0.brqxymwzqqbcxguwrbl > 180000L;
   }

   private void bxlraztmllphwtpnrkh() {
      List var1 = this.bmsiagvvqmtpsklemjm();
      int var2 = var1.indexOf(this.bgtrrkxcduceepwytlp);
      boolean var3 = var2 >= 0 && var2 >= var1.size() - 1;
      this.bgtrrkxcduceepwytlp = var2 >= 0 && !var3 ? (String)var1.get(var2 + 1) : (String)var1.get(0);
      this.bltvwyjyoacovhekmeu.clear();
      if (var3 && !this.bsamtmpwrguqsegwtkw.bmwcsftxhkayxvxszyk()) {
         this.bnytkrackcmtpdcpful = true;
         this.bimobfjadcpavqmkrgb("Finished " + this.bcyeaqzclempixplgps() + ".");
      } else {
         this.bvadtgpruvqrxlsqmkd();
      }
   }

   private void bimobfjadcpavqmkrgb(String var1) {
      this.bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bgwhwihbukxgcmfkmlw(var1));
      this.blyosljivckuietwish();
   }

   private com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw bnpljpcmjbfqvzuxwpm() {
      while (!this.bsjkwhcsboophojdsub.isEmpty()) {
         String var4 = (String)this.bsjkwhcsboophojdsub.poll();
         if (!this.bmmkgxmjvlxlvmqsszn(var4)) {
            return new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw(var4, false);
         }
      }

      if (!this.bvesegsnsqleihxuqrb) {
         return null;
      } else {
         long var1 = System.currentTimeMillis();

         while (!this.brmwbtgvauhmldeasbp.isEmpty()) {
            String var3 = (String)this.brmwbtgvauhmldeasbp.poll();
            this.bbawrqlcjharerstnpe.remove(bszckwcugsbsuzhekpq(var3));
            if (this.benumylyzzmtucdkghr(var3, var1)) {
               return new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bfxqezogxjgsojjjzvw(var3, true);
            }
         }

         return null;
      }
   }

   private void bkctflqpmnptkckehdv(class_634 var1, String var2, boolean var3, long var4) {
      this.bfffzjbzjdwjdfmymxy = var2;
      this.bcpyxyuobgyvcxqhceh = var4;
      this.bcrfqhiwqlvqswsbxnm = false;
      com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
         this, var1, this.bpfwyuydxovvnitmeci.bftnhtyrririhlmzfns() + " " + var2
      );
      this.bpblymqmeyxppliwbpb.bftfkmpvfddwgqekpzz();
      this.bnrfgepuetatihovpgs = var4;
      this.bqdnwialmgazjchfykn++;
      if (var3) {
         this.bjsrnjlsuiuzuawrjxu++;
      }

      String var6 = bszckwcugsbsuzhekpq(var2);
      this.bmkidlfjcznggslzmyx.put(var6, var4);
      if (var3) {
         this.bjvoniwwlmsgwheisag.put(var6, var4);
      }

      this.bltvwyjyoacovhekmeu.add(var6);
   }

   private Boolean bkctflqpmnptkckehdv(List<String> var1, String var2) {
      if (var1 == null) {
         return null;
      } else {
         for (String var4 : var1) {
            if (bfxqezogxjgsojjjzvw(this.bprnrggxkjavxdbroxw(var4), var2)) {
               return Boolean.TRUE;
            }
         }

         return Boolean.FALSE;
      }
   }

   private void bkctflqpmnptkckehdv(Boolean var1) {
      if (!Boolean.FALSE.equals(var1)) {
         this.brbnsbyvapqtnkejmiz = 0;
      } else {
         if (++this.brbnsbyvapqtnkejmiz >= 25 && !this.bvhjllzgioxfpsmuskk) {
            this.bvhjllzgioxfpsmuskk = true;
            this.bkctflqpmnptkckehdv(
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bssjifcbliuubueddkh("Online check off")
                  .bgwhwihbukxgcmfkmlw(": 25 players in a row looked offline, the server may not confirm names.")
            );
         }
      }
   }

   private List<String> bkctflqpmnptkckehdv(class_634 var1, String var2) {
      ArrayList var3 = new ArrayList();

      for (class_640 var5 : var1.method_2880()) {
         String var6 = var5.method_2966() == null ? null : var5.method_2966().name();
         if (var6 != null && bvdpwmeksstpuskuqac(var6) && this.benumylyzzmtucdkghr(var6, var2)) {
            var3.add(var6);
         }
      }

      return var3;
   }

   private void bbmcqzmcnkdjquxjuuo() {
      this.bmxdhxivyrbvwxcfvtr = this.bmsiagvvqmtpsklemjm();
      this.bofwfygqxkdsquvedti = List.of();
      this.brktlxcunnwfrfvxsef = 0;
      this.biqmuhnvkioxrlpgymu = 0;
      this.btgijiflcyrzuvtlifg.clear();
      this.bvesegsnsqleihxuqrb = !this.bmxdhxivyrbvwxcfvtr.isEmpty();
   }

   private void bssjifcbliuubueddkh(long var1) {
      if (this.bvesegsnsqleihxuqrb) {
         this.btgijiflcyrzuvtlifg.removeIf(var3x -> {
            List var4 = this.bbbylbfvrflvrtjouze.bxncoqjatpdqxpxgouc(var3x.id());
            if (var4 != null) {
               this.bkctflqpmnptkckehdv(var3x.prefix(), var4, var1);
            } else if (var1 - var3x.at() <= 4000L) {
               return false;
            }

            this.bbbylbfvrflvrtjouze.bxdqzobyltkxlokvcvp(var3x.id());
            return true;
         });
         if (this.btgijiflcyrzuvtlifg.size() < 4 && var1 - this.bleocrwnmszqkxrrgdp >= 200L) {
            if (this.brktlxcunnwfrfvxsef >= this.bofwfygqxkdsquvedti.size()) {
               if (this.biqmuhnvkioxrlpgymu > 0 && var1 - this.bqihhpxgwvpsqfgfjiw < 45000L) {
                  return;
               }

               ArrayList var3 = new ArrayList();

               for (String var5 : this.bmxdhxivyrbvwxcfvtr) {
                  if (this.bjszblmzmulbxoczrns.contains(var5)) {
                     var3.addAll(bqvdvpmbaqjnapcphxm(var5));
                  } else {
                     var3.add(var5);
                  }
               }

               this.bofwfygqxkdsquvedti = var3;
               this.brktlxcunnwfrfvxsef = 0;
               this.biqmuhnvkioxrlpgymu++;
               this.bqihhpxgwvpsqfgfjiw = var1;
            }

            if (!this.bofwfygqxkdsquvedti.isEmpty()) {
               String var6 = (String)this.bofwfygqxkdsquvedti.get(this.brktlxcunnwfrfvxsef++);
               int var7 = this.bbbylbfvrflvrtjouze.bhlnjkjecynkkuuajfo(this.bmxhdmsyyewusypwexs(var6));
               this.bleocrwnmszqkxrrgdp = var1;
               if (var7 >= 0) {
                  this.btgijiflcyrzuvtlifg
                     .add(new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx(var7, var6, var1));
               }
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(String var1, List<String> var2, long var3) {
      String var5 = var1.substring(0, 1);
      if (var2.size() >= 990) {
         if (var1.length() == 1 && this.bjszblmzmulbxoczrns.add(var5)) {
            this.bboeiojkcfzgqgycngt.remove(var1);
         }
      } else {
         HashMap var6 = new HashMap();

         for (String var8 : this.benumylyzzmtucdkghr(var2, var1)) {
            String var9 = bdmvtagzavpyabgrtov(this.bprnrggxkjavxdbroxw(var8));
            if (bvdpwmeksstpuskuqac(var9)) {
               var6.put(bszckwcugsbsuzhekpq(var9), var9);
            }
         }

         Set var11 = (Set)this.bboeiojkcfzgqgycngt.get(var1);
         if (var11 == null || var11.isEmpty() || !var6.isEmpty()) {
            this.bboeiojkcfzgqgycngt.put(var1, new HashSet(var6.keySet()));
            if (var11 != null) {
               ArrayList var12 = new ArrayList();

               for (Entry var10 : var6.entrySet()) {
                  if (!var11.contains(var10.getKey())) {
                     var12.add((String)var10.getValue());
                  }
               }

               if (var12.size() <= 15 || !(var12.size() > var11.size() * 0.3)) {
                  for (String var15 : var12) {
                     this.bkctflqpmnptkckehdv(var15, var3);
                  }
               }
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(String var1, long var2) {
      String var4 = bszckwcugsbsuzhekpq(var1);
      if (!var4.isEmpty() && !this.bbawrqlcjharerstnpe.contains(var4) && this.benumylyzzmtucdkghr(var1, var2)) {
         if (this.brmwbtgvauhmldeasbp.size() >= 300) {
            this.bbawrqlcjharerstnpe.remove(bszckwcugsbsuzhekpq((String)this.brmwbtgvauhmldeasbp.poll()));
         }

         this.brmwbtgvauhmldeasbp.add(var1);
         this.bbawrqlcjharerstnpe.add(var4);
      }
   }

   private boolean benumylyzzmtucdkghr(String var1, long var2) {
      String var4 = bszckwcugsbsuzhekpq(var1);
      if (!var4.isEmpty() && !this.bmmkgxmjvlxlvmqsszn(var1) && !this.bltvwyjyoacovhekmeu.contains(var4)) {
         Long var5 = (Long)this.bmkidlfjcznggslzmyx.get(var4);
         return var5 == null || var2 - var5 >= 3600000L;
      } else {
         return false;
      }
   }

   private boolean bfxqezogxjgsojjjzvw(String var1, long var2) {
      Long var4 = (Long)this.bjvoniwwlmsgwheisag.get(var1);
      return var4 != null && var2 - var4 < 3600000L;
   }

   private List<String> brtrqdjaojhkiehriqq(List<String> var1) {
      long var2 = System.currentTimeMillis();
      ArrayList var4 = new ArrayList();

      for (String var6 : var1) {
         String var7 = bszckwcugsbsuzhekpq(var6);
         if (!var7.isEmpty() && !this.bmmkgxmjvlxlvmqsszn(var6) && !this.bltvwyjyoacovhekmeu.contains(var7) && !this.bfxqezogxjgsojjjzvw(var7, var2)) {
            var4.add(var6);
         }
      }

      return var4;
   }

   private void bhchzcpptyvoksmewkr(long var1) {
      String var3;
      while ((var3 = (String)this.bhnasapdcgqujnbpzuy.poll()) != null) {
         String var4 = bplqzitsvjxtbyiqjgk.matcher(var3).replaceAll("").trim().toLowerCase(Locale.ROOT);
         if (!var4.isEmpty()) {
            if (var4.contains("disabled tpahere")) {
               if (this.btktsyzjpevueiiqpxe(var1)) {
                  this.bqhugqakrgdlophkxjs++;
               }
            } else if (bfrjxfpdxdlqrpnzfum.matcher(var4).find()) {
               if (this.btktsyzjpevueiiqpxe(var1)) {
                  this.bxkkmvajnhrtruecana++;
               }
            } else {
               Matcher var5 = bmvcicxvrzrtqyzcpvy.matcher(var4);
               if (var5.find()) {
                  try {
                     this.baxjewxvdqenxvdizle = var1 + (long)Math.ceil(Math.min(30.0, Double.parseDouble(var5.group(1))) * 1000.0) + 80L;
                  } catch (NumberFormatException var7) {
                  }

                  this.byckjcnhyxpvfixgjdo.bgqurtxjxahwllrsdlj(this.baxjewxvdqenxvdizle);
                  if (this.btktsyzjpevueiiqpxe(var1)) {
                     this.bqdnwialmgazjchfykn = Math.max(0, this.bqdnwialmgazjchfykn - 1);
                     if (!this.bsjkwhcsboophojdsub.contains(this.bfffzjbzjdwjdfmymxy)) {
                        this.bsjkwhcsboophojdsub.add(this.bfffzjbzjdwjdfmymxy);
                     }
                  }
               } else {
                  Matcher var6 = bbqzlhkrjgxbleusvui.matcher(var4);
                  if (var6.find() && bfxqezogxjgsojjjzvw(this.bfffzjbzjdwjdfmymxy, var6.group(1))) {
                     this.bcrfqhiwqlvqswsbxnm = true;
                  }
               }
            }
         }
      }
   }

   private boolean btktsyzjpevueiiqpxe(long var1) {
      if (!this.bfffzjbzjdwjdfmymxy.isEmpty() && !this.bcrfqhiwqlvqswsbxnm && var1 - this.bcpyxyuobgyvcxqhceh <= 2500L) {
         this.bcrfqhiwqlvqswsbxnm = true;
         return true;
      } else {
         return false;
      }
   }

   private void btewvctgzwuxdhjclwb(long var1) {
      this.bhvesgebhwtjecmylww = var1;
      this.bmkidlfjcznggslzmyx.values().removeIf(var2 -> var1 - var2 > 3600000L);
      this.bjvoniwwlmsgwheisag.values().removeIf(var2 -> var1 - var2 > 3600000L);
      this.bbbylbfvrflvrtjouze.btewvctgzwuxdhjclwb(var1);
   }

   private boolean bkctflqpmnptkckehdv(class_310 var1, class_746 var2, long var3) {
      if (var2.method_29504()) {
         if (!this.bnugayxdmraxexqdpoh) {
            this.bnugayxdmraxexqdpoh = true;
            this.bpzszimlumznoslvvnq = var3;
            this.bqwdeoxubxaiktiqyrn = 0L;
            this.bjosjdfhwlnzargvjfx++;
            this.bvgzgwrclrwtmyyzdmz(var1);
            this.bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bqvfnbleutdmpguxhqn("You died."));
         }

         if (this.byeoiltwvdecfekynhv.bmwcsftxhkayxvxszyk() && var3 - this.bpzszimlumznoslvvnq >= 700L && var3 - this.bqwdeoxubxaiktiqyrn >= 600L) {
            this.bqwdeoxubxaiktiqyrn = var3;
            var2.method_7331();
         }

         return true;
      } else {
         if (this.bnugayxdmraxexqdpoh) {
            this.bnugayxdmraxexqdpoh = false;
            this.brlhurpufknvxxtnlng.clear();
            this.barhzyuezaudmtvsglg = 0L;
            if (var1.field_1755 instanceof class_418) {
               var1.method_1507(null);
            }

            this.bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bvgzgwrclrwtmyyzdmz("Respawned."));
            if (!this.blszfmtbgdcevnfoakn.bftnhtyrririhlmzfns().isBlank()) {
               this.bdfzwhievrfwaznlkmt = 20;
            }
         }

         return false;
      }
   }

   private void bkctflqpmnptkckehdv(class_634 var1) {
      if (this.bdfzwhievrfwaznlkmt > 0 && --this.bdfzwhievrfwaznlkmt <= 0) {
         String var2 = this.blszfmtbgdcevnfoakn.bftnhtyrririhlmzfns().trim();

         while (var2.startsWith("/")) {
            var2 = var2.substring(1);
         }

         if (!var2.isEmpty()) {
            com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.bkctflqpmnptkckehdv(this, var1, var2);
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_310 var1, class_746 var2) {
      this.brlhurpufknvxxtnlng.clear();
      double var3 = this.bgouqhcggbvykbsyhaa.bxnuxyapljbjsoudumb();

      for (class_742 var6 : var1.field_1687.method_18456()) {
         double var7;
         String var9;
         if (var6 != var2
            && !var6.method_5667().equals(var2.method_5667())
            && (var9 = var6.method_7334().name()) != null
            && !this.byjelzpbojcrbjcccwc(var9)
            && !bhchzcpptyvoksmewkr(var9)
            && (var7 = var2.method_73189().method_1022(var6.method_73189())) <= var3) {
            this.brlhurpufknvxxtnlng
               .add(new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm(var6, var9, var7));
         }
      }

      this.brlhurpufknvxxtnlng.sort((var0, var1x) -> Double.compare(var0.distance(), var1x.distance()));
   }

   private boolean bdyoawrbljahdmcyqqi(long var1) {
      if (!this.brlhurpufknvxxtnlng.isEmpty()) {
         this.barhzyuezaudmtvsglg = var1;
      }

      boolean var3 = !this.brlhurpufknvxxtnlng.isEmpty()
         || this.barhzyuezaudmtvsglg > 0L && var1 - this.barhzyuezaudmtvsglg < (long)(this.btbwiqazehzzdrdmufi.bxnuxyapljbjsoudumb() * 1000.0F);
      if (var3 && !this.bfqspasvqkyjpaivmkp && !this.brlhurpufknvxxtnlng.isEmpty()) {
         com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm var5 = (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm)this.brlhurpufknvxxtnlng
            .get(0);
         this.bfnovcydpakgdbvmmtz++;
         this.bkctflqpmnptkckehdv(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .brtrqdjaojhkiehriqq(var5.name())
               .bgwhwihbukxgcmfkmlw(" is here (")
               .bgwhwihbukxgcmfkmlw(String.format(Locale.ROOT, "%.1f", var5.distance()))
               .bgwhwihbukxgcmfkmlw(" blocks). Requests paused.")
         );
      } else if (!var3 && this.bfqspasvqkyjpaivmkp) {
         this.bkctflqpmnptkckehdv(
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bgwhwihbukxgcmfkmlw("Alone again, resuming.")
         );
      }

      this.bfqspasvqkyjpaivmkp = var3;
      return var3;
   }

   private boolean bzkstwxwvmfnbzwwxya(long var1) {
      long var4 = (long)(this.bgpmlwqntghglkrgros.bxnuxyapljbjsoudumb() * 60000.0F);
      long var6 = (long)(this.brvxeocqafgvnnsoels.bxnuxyapljbjsoudumb() * 60000.0F);
      boolean var3 = var4 > 0L && var6 > 0L && (var1 - this.bdaxlbxapexizofoygi) % (var4 + var6) >= var4;
      if (var3 != this.bclmflwrosfgtfuflej) {
         this.bclmflwrosfgtfuflej = var3;
         this.bkctflqpmnptkckehdv(
            var3
               ? com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bgwhwihbukxgcmfkmlw("Resting for ")
                  .bgwhwihbukxgcmfkmlw(this.brvxeocqafgvnnsoels.bgchnprwtirmjdwzuhn() + " min")
               : com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bgwhwihbukxgcmfkmlw("Rest over, sending again.")
         );
      }

      return var3;
   }

   private void benumylyzzmtucdkghr(class_310 var1, class_746 var2) {
      if (this.bofhgapduicxdmdbfro.bmwcsftxhkayxvxszyk() && !this.bpbmvyjjasllmwxqosu && bfxqezogxjgsojjjzvw(var1, var2)) {
         class_742 var4 = null;

         for (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bsxubcxqdnuuobulofm var6 : this.brlhurpufknvxxtnlng) {
            if (var6.distance() > this.brswtwdswihnxfbljbn.bxnuxyapljbjsoudumb()) {
               break;
            }

            if (com.bulletclient.client.compat.anubis.module.impl.combat.melee.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(var2, var6.player())) {
               var4 = var6.player();
               break;
            }
         }

         if (var4 != null) {
            if (!this.benumylyzzmtucdkghr(var2)) {
               class_243 var9 = var2.method_33571();
               class_238 var10 = var4.method_5829();
               com.bulletclient.client.compat.anubis.util.pvp.bkctflqpmnptkckehdv var7 = com.bulletclient.client.compat.anubis.util.pvp.benumylyzzmtucdkghr.bkctflqpmnptkckehdv(
                  var9, var10.method_1005()
               );
               if (com.bulletclient.client.compat.anubis.module.impl.combat.melee.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(var2) < 1.0F) {
                  if (com.bulletclient.client.compat.anubis.module.impl.combat.melee.bkctflqpmnptkckehdv.benumylyzzmtucdkghr(var2) <= 1) {
                     com.bulletclient.client.compat.anubis.util.pvp.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var7);
                  }
               } else {
                  com.bulletclient.client.compat.anubis.util.pvp.bkctflqpmnptkckehdv var8 = com.bulletclient.client.compat.anubis.util.pvp.bfxqezogxjgsojjjzvw.bmwraxgyuiwnbsjnghv();
                  if (var8 == null) {
                     var8 = com.bulletclient.client.compat.anubis.util.pvp.benumylyzzmtucdkghr.bvgzgwrclrwtmyyzdmz(var2);
                  }

                  class_243 var3;
                  if ((var3 = bkctflqpmnptkckehdv(var2, var9, var10, var8)) == null) {
                     com.bulletclient.client.compat.anubis.util.pvp.bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv(var7);
                  } else {
                     if (com.bulletclient.client.compat.anubis.module.impl.combat.melee.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
                        var1, new class_3966(var4, var3)
                     )) {
                        com.bulletclient.client.compat.anubis.module.impl.combat.melee.bkctflqpmnptkckehdv.bqvfnbleutdmpguxhqn(var1);
                        this.bjuxukgylcsbedognww++;
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean bfxqezogxjgsojjjzvw(class_310 var0, class_746 var1) {
      return var0.field_1687 != null
         && var0.field_1761 != null
         && !var1.method_7325()
         && var1.field_7512 == var1.field_7498
         && !com.bulletclient.client.compat.anubis.module.impl.misc.bsxubcxqdnuuobulofm.bcuesxoifukoikdxaqm();
   }

   private static class_243 bkctflqpmnptkckehdv(
      class_746 var0, class_243 var1, class_238 var2, com.bulletclient.client.compat.anubis.util.pvp.bkctflqpmnptkckehdv var3
   ) {
      double var4 = var0.method_55755();
      class_243 var6 = class_243.method_1030(var3.pitch(), var3.yaw());
      class_243 var7 = (class_243)var2.method_992(var1, var1.method_1019(var6.method_1021(var4))).orElse(var2.method_1006(var1) ? var1 : null);
      return var7 != null
            && var1.method_1022(var7) <= var4
            && com.bulletclient.client.compat.anubis.module.impl.combat.melee.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(var0, var1, var7)
         ? var7
         : null;
   }

   private boolean benumylyzzmtucdkghr(class_746 var1) {
      class_1661 var2 = var1.method_31548();
      int var3 = this.benumylyzzmtucdkghr(var2);
      if (var3 < 0) {
         if (!this.bykurqvtgscargricvr) {
            this.bykurqvtgscargricvr = true;
            this.bkctflqpmnptkckehdv(
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bssjifcbliuubueddkh("No sword in the hotbar")
                  .bgwhwihbukxgcmfkmlw(", attacking with the held item.")
            );
         }

         return false;
      } else if (var2.method_67532() == var3) {
         return false;
      } else {
         com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.bfxqezogxjgsojjjzvw(this, var3);
         return true;
      }
   }

   private int benumylyzzmtucdkghr(class_1661 var1) {
      if (this.bygchxdgjprclvmnxil.bgchnprwtirmjdwzuhn() >= 1) {
         return this.bygchxdgjprclvmnxil.bgchnprwtirmjdwzuhn() - 1;
      } else {
         int var2 = -1;
         int var3 = Integer.MAX_VALUE;

         for (int var4 = 0; var4 < class_1661.method_7368(); var4++) {
            String var5 = benumylyzzmtucdkghr(var1.method_5438(var4));
            if (var5.endsWith("_sword")) {
               int var6 = bhhxczeugahgdlcesjx.length;

               for (int var7 = 0; var7 < bhhxczeugahgdlcesjx.length; var7++) {
                  if (var5.startsWith(bhhxczeugahgdlcesjx[var7])) {
                     var6 = var7;
                     break;
                  }
               }

               if (var6 < var3) {
                  var3 = var6;
                  var2 = var4;
               }
            }
         }

         return var2;
      }
   }

   private int bfxqezogxjgsojjjzvw(class_1661 var1) {
      int var3 = this.brdgezmvynkdlztcttg.bgchnprwtirmjdwzuhn() - 1;
      class_1799 var2;
      if (var3 < 0
         || var3 >= class_1661.method_7368()
         || !(var2 = var1.method_5438(var3)).method_31574(class_1802.field_8463) && !var2.method_31574(class_1802.field_8367)) {
         int var4 = -1;
         int var5 = -1;

         for (int var6 = 0; var6 < class_1661.method_7368(); var6++) {
            class_1799 var7 = var1.method_5438(var6);
            if (var7.method_31574(class_1802.field_8367) && var5 < 0) {
               var5 = var6;
            } else if (var7.method_31574(class_1802.field_8463) && var4 < 0) {
               var4 = var6;
            }
         }

         if (this.bgyaegmefovrwsyzqoh.bmwcsftxhkayxvxszyk()) {
            return var5 >= 0 ? var5 : var4;
         } else {
            return var4 >= 0 ? var4 : var5;
         }
      } else {
         return var3;
      }
   }

   private static String benumylyzzmtucdkghr(class_1799 var0) {
      return var0.method_7960() ? "" : class_7923.field_41178.method_10221(var0.method_7909()).method_12832();
   }

   private boolean bkctflqpmnptkckehdv(class_746 var1, long var2) {
      float var4 = var1.method_6032();
      return this.bsuyzaoqwgswiuksfin.bxnuxyapljbjsoudumb() > 0.0F
         && var4 > 0.0F
         && var4 < this.bsuyzaoqwgswiuksfin.bxnuxyapljbjsoudumb() * 2.0F
         && var2 - this.bmbgtfexqjmlowzobzx >= (long)(this.bmhjqmrllvgcwemakxc.bxnuxyapljbjsoudumb() * 1000.0F)
         && this.bfxqezogxjgsojjjzvw(var1.method_31548()) >= 0;
   }

   private boolean bkctflqpmnptkckehdv(int var1, class_1799 var2) {
      class_746 var3 = class_310.method_1551().field_1724;
      return this.bofhgapduicxdmdbfro.bmwcsftxhkayxvxszyk() && var3 != null && var1 == this.benumylyzzmtucdkghr(var3.method_31548())
         ? true
         : this.bsuyzaoqwgswiuksfin.bxnuxyapljbjsoudumb() > 0.0F && (var2.method_31574(class_1802.field_8463) || var2.method_31574(class_1802.field_8367));
   }

   private void bfagnvyzusedcvvwpho() {
      this.bnrfgepuetatihovpgs = System.currentTimeMillis();
      this.bcrfqhiwqlvqswsbxnm = true;
   }

   private boolean benumylyzzmtucdkghr(class_310 var1, class_746 var2, long var3) {
      if (!this.bpbmvyjjasllmwxqosu && !(this.bsuyzaoqwgswiuksfin.bxnuxyapljbjsoudumb() <= 0.0F) && var1.field_1755 == null) {
         float var5 = var2.method_6032();
         if (!(var5 <= 0.0F)
            && !(var5 >= this.bsuyzaoqwgswiuksfin.bxnuxyapljbjsoudumb() * 2.0F)
            && var3 - this.bmbgtfexqjmlowzobzx >= (long)(this.bmhjqmrllvgcwemakxc.bxnuxyapljbjsoudumb() * 1000.0F)) {
            this.bmbgtfexqjmlowzobzx = var3;
            int var6 = this.bfxqezogxjgsojjjzvw(var2.method_31548());
            if (var6 < 0) {
               if (!this.btbapyohvwquerlxebq) {
                  this.btbapyohvwquerlxebq = true;
                  this.bkctflqpmnptkckehdv(
                     com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                        .bssjifcbliuubueddkh("Low health but no golden apple in the hotbar.")
                  );
               }

               return false;
            } else {
               com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.bfxqezogxjgsojjjzvw(this, var6);
               this.bpbmvyjjasllmwxqosu = true;
               this.byqfkdlgslelonqrlay = 0;
               this.btxykcrfqkgyotvisbe = false;
               this.bdouxrpiozhfqfxdiem = var5;
               com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
                  this, var1.field_1690.field_1904, true, bssjifcbliuubueddkh.bkctflqpmnptkckehdv.USE
               );
               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean bfxqezogxjgsojjjzvw(class_310 var1, class_746 var2, long var3) {
      if (!this.bpbmvyjjasllmwxqosu) {
         return false;
      } else {
         this.byqfkdlgslelonqrlay++;
         if (var2.method_6115()) {
            this.btxykcrfqkgyotvisbe = true;
            if (this.byqfkdlgslelonqrlay < 40) {
               com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
                  this, var1.field_1690.field_1904, true, bssjifcbliuubueddkh.bkctflqpmnptkckehdv.USE
               );
               return true;
            }
         } else if (!this.btxykcrfqkgyotvisbe && this.byqfkdlgslelonqrlay < 40) {
            com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
               this, var1.field_1690.field_1904, true, bssjifcbliuubueddkh.bkctflqpmnptkckehdv.USE
            );
            return true;
         }

         this.bvgzgwrclrwtmyyzdmz(var1);
         this.bmbgtfexqjmlowzobzx = var3;
         if (this.btxykcrfqkgyotvisbe) {
            this.bygpzahkczefkkmewur++;
            this.bkctflqpmnptkckehdv(
               com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
                  .bgwhwihbukxgcmfkmlw("Ate a golden apple (")
                  .bgwhwihbukxgcmfkmlw(String.format(Locale.ROOT, "%.1f", this.bdouxrpiozhfqfxdiem / 2.0F))
                  .bgwhwihbukxgcmfkmlw(" -> ")
                  .bgwhwihbukxgcmfkmlw(String.format(Locale.ROOT, "%.1f", var2.method_6032() / 2.0F))
                  .bgwhwihbukxgcmfkmlw(" hearts).")
            );
         }

         if (this.bofhgapduicxdmdbfro.bmwcsftxhkayxvxszyk()) {
            this.benumylyzzmtucdkghr(var2);
         }

         return false;
      }
   }

   private void bvgzgwrclrwtmyyzdmz(class_310 var1) {
      if (this.bpbmvyjjasllmwxqosu) {
         this.bpbmvyjjasllmwxqosu = false;
         com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.bdyoawrbljahdmcyqqi(this);
      }
   }

   private List<String> bmsiagvvqmtpsklemjm() {
      List var1 = brdmrfeixepxqautxdi(this.bpcaafykuvdwwxmcvcg.bftnhtyrririhlmzfns());
      if (this.byfnjfmkbleuhqaqkar.bzasaihdbjxonxhsoky("Z to A")) {
         Collections.reverse(var1);
      }

      if (!this.bqaczkelxcmkfzsfgvu.bmwcsftxhkayxvxszyk()) {
         return var1;
      } else {
         ArrayList var2 = new ArrayList();

         for (int var3 = 0; var3 < "0123456789_".length(); var3++) {
            var2.add(String.valueOf("0123456789_".charAt(var3)));
         }

         var2.addAll(var1);
         return var2;
      }
   }

   static List<String> brdmrfeixepxqautxdi(String var0) {
      String var1 = var0 == null ? "" : var0.toLowerCase(Locale.ROOT).replaceAll("\\s+", "");
      LinkedHashSet var2 = new LinkedHashSet();

      for (String var6 : var1.split(",")) {
         if (var6.length() == 3 && var6.charAt(1) == '-' && bkctflqpmnptkckehdv(var6.charAt(0)) && bkctflqpmnptkckehdv(var6.charAt(2))) {
            char var8 = var6.charAt(0);
            char var12;
            int var9 = var8 <= (var12 = var6.charAt(2)) ? 1 : -1;

            for (char var10 = var8; var10 != var12 + var9; var10 = (char)(var10 + var9)) {
               var2.add(String.valueOf(var10));
            }
         } else {
            for (int var7 = 0; var7 < var6.length(); var7++) {
               if (bkctflqpmnptkckehdv(var6.charAt(var7))) {
                  var2.add(String.valueOf(var6.charAt(var7)));
               }
            }
         }
      }

      if (var2.isEmpty()) {
         for (char var11 = 'a'; var11 <= 'z'; var11++) {
            var2.add(String.valueOf(var11));
         }
      }

      return new ArrayList(var2);
   }

   private static boolean bkctflqpmnptkckehdv(char var0) {
      return var0 >= 'a' && var0 <= 'z';
   }

   private String bxrvlhdblkyivcucihw() {
      List var2 = this.bmsiagvvqmtpsklemjm();
      String var3 = this.bnodjjmkijhlnichxfc.bftnhtyrririhlmzfns().trim().toLowerCase(Locale.ROOT);
      String var1;
      return !var3.isEmpty() && var2.contains(var1 = var3.substring(0, 1)) ? var1 : (String)var2.get(0);
   }

   private static List<String> bqvdvpmbaqjnapcphxm(String var0) {
      ArrayList var1 = new ArrayList("abcdefghijklmnopqrstuvwxyz0123456789_".length());

      for (int var2 = 0; var2 < "abcdefghijklmnopqrstuvwxyz0123456789_".length(); var2++) {
         var1.add(var0 + "abcdefghijklmnopqrstuvwxyz0123456789_".charAt(var2));
      }

      return var1;
   }

   private String bmxhdmsyyewusypwexs(String var1) {
      return this.bpfwyuydxovvnitmeci.bftnhtyrririhlmzfns() + " " + (this.bbepndfioukcunxadjq.bmwcsftxhkayxvxszyk() ? "." : "") + var1;
   }

   private List<String> benumylyzzmtucdkghr(List<String> var1, String var2) {
      String var3 = bylqppvrivjcegolaag(var2).toLowerCase(Locale.ROOT);
      ArrayList var4 = new ArrayList();

      for (String var6 : var1) {
         String var7 = bdmvtagzavpyabgrtov(this.bprnrggxkjavxdbroxw(var6));
         if (bvdpwmeksstpuskuqac(var7) && bylqppvrivjcegolaag(var7).toLowerCase(Locale.ROOT).startsWith(var3)) {
            var4.add(var7);
         }
      }

      return var4;
   }

   private boolean benumylyzzmtucdkghr(String var1, String var2) {
      String var3 = this.bbepndfioukcunxadjq.bmwcsftxhkayxvxszyk() ? bylqppvrivjcegolaag(var1) : var1;
      return this.bbepndfioukcunxadjq.bmwcsftxhkayxvxszyk() && var3.length() == var1.length()
         ? false
         : !var3.isEmpty() && var3.toLowerCase(Locale.ROOT).startsWith(var2.toLowerCase(Locale.ROOT));
   }

   private String bprnrggxkjavxdbroxw(String var1) {
      String var3 = var1 == null ? "" : var1.trim();
      String var4 = var3.toLowerCase(Locale.ROOT);
      String var5 = this.bpfwyuydxovvnitmeci.bftnhtyrririhlmzfns();

      for (String var9 : new String[]{"/" + var5 + " ", var5 + " ", "/tpahere ", "tpahere ", "/tpa ", "tpa "}) {
         if (var4.startsWith(var9)) {
            var3 = var3.substring(var9.length()).trim();
            break;
         }
      }

      int var2;
      if ((var2 = var3.indexOf(32)) > 0) {
         var3 = var3.substring(0, var2);
      }

      return var3.replaceAll("^[\"']|[\"']$", "");
   }

   private static String bdmvtagzavpyabgrtov(String var0) {
      return bplqzitsvjxtbyiqjgk.matcher(var0 == null ? "" : var0).replaceAll("").trim();
   }

   private static boolean bvdpwmeksstpuskuqac(String var0) {
      return var0 != null && bwssdshpmgxymetfwqn.matcher(var0).matches() && !bylqppvrivjcegolaag(var0).isEmpty();
   }

   private static boolean bhvdvppnlbjgaonttre(String var0) {
      return !var0.isEmpty() && bkctflqpmnptkckehdv(var0.charAt(0));
   }

   private static String bylqppvrivjcegolaag(String var0) {
      int var1 = 0;

      while (var1 < var0.length() && var0.charAt(var1) == '.') {
         var1++;
      }

      return var0.substring(var1);
   }

   private static String bzmjafghqhyoewxwcdt(String var0) {
      return var0 == null ? "" : bylqppvrivjcegolaag(bdmvtagzavpyabgrtov(var0)).toLowerCase(Locale.ROOT);
   }

   private static String bszckwcugsbsuzhekpq(String var0) {
      return var0 == null ? "" : var0.trim().toLowerCase(Locale.ROOT);
   }

   private static boolean bfxqezogxjgsojjjzvw(String var0, String var1) {
      String var2 = bzmjafghqhyoewxwcdt(var0);
      return !var2.isEmpty() && var2.equals(bzmjafghqhyoewxwcdt(var1));
   }

   private boolean byjelzpbojcrbjcccwc(String var1) {
      return !this.bjyedcqanizftwwfnec.isEmpty() && this.bjyedcqanizftwwfnec.equals(bzmjafghqhyoewxwcdt(var1));
   }

   private static boolean bhchzcpptyvoksmewkr(String var0) {
      com.bulletclient.client.compat.anubis.config.bkctflqpmnptkckehdv var1 = com.bulletclient.client.compat.anubis.config.bkctflqpmnptkckehdv.bjbuqboszjjecjhwvtr();
      return var1.bhchzcpptyvoksmewkr(var0) || var1.bhchzcpptyvoksmewkr(bylqppvrivjcegolaag(var0)) || var1.bhchzcpptyvoksmewkr("." + bylqppvrivjcegolaag(var0));
   }

   private boolean bygcbzhhqfasvdhrspw(String var1) {
      String var2 = bzmjafghqhyoewxwcdt(var1);
      if (var2.isEmpty()) {
         return false;
      } else {
         for (String var4 : this.buehxemqrdvcwjveuhr.bkaofnzgxkgroplfqym()) {
            if (var2.equals(bzmjafghqhyoewxwcdt(var4))) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean bmmkgxmjvlxlvmqsszn(String var1) {
      return var1 == null || this.byjelzpbojcrbjcccwc(var1) || bhchzcpptyvoksmewkr(var1) || this.bygcbzhhqfasvdhrspw(var1);
   }

   private long delayMs() {
      return (long)(this.bcjvirxqexlbxrxpcub.bxnuxyapljbjsoudumb() * 1000.0F);
   }

   private String bcyeaqzclempixplgps() {
      List var2 = brdmrfeixepxqautxdi(this.bpcaafykuvdwwxmcvcg.bftnhtyrririhlmzfns());
      String var1 = this.bqaczkelxcmkfzsfgvu.bmwcsftxhkayxvxszyk() ? "0-9_ " : "";
      if (this.byfnjfmkbleuhqaqkar.bzasaihdbjxonxhsoky("Random")) {
         return "random " + var1 + (var2.size() < 26 ? String.join("", var2).toUpperCase(Locale.ROOT) : "A-Z");
      } else if (var2.size() < 26) {
         if (this.byfnjfmkbleuhqaqkar.bzasaihdbjxonxhsoky("Z to A")) {
            Collections.reverse(var2);
         }

         return var1 + String.join("", var2).toUpperCase(Locale.ROOT);
      } else {
         return var1 + (this.byfnjfmkbleuhqaqkar.bzasaihdbjxonxhsoky("Z to A") ? "Z to A" : "A to Z");
      }
   }

   private static String bhxqotgssmnhsolyerz(long var0) {
      return var0 % 1000L == 0L ? var0 / 1000L + "s" : String.format(Locale.ROOT, "%.2fs", var0 / 1000.0);
   }

   private String bkbpqntxdpwqeeamyio() {
      StringBuilder var1 = new StringBuilder("Sent ")
         .append(this.bqdnwialmgazjchfykn)
         .append(", offline ")
         .append(this.bxkkmvajnhrtruecana)
         .append(", disabled ")
         .append(this.bqhugqakrgdlophkxjs);
      if (this.bjsrnjlsuiuzuawrjxu > 0) {
         var1.append(", new players ").append(this.bjsrnjlsuiuzuawrjxu);
      }

      if (this.bfnovcydpakgdbvmmtz > 0) {
         var1.append(", arrivals ").append(this.bfnovcydpakgdbvmmtz);
      }

      if (this.bjuxukgylcsbedognww > 0) {
         var1.append(", hits ").append(this.bjuxukgylcsbedognww);
      }

      if (this.bygpzahkczefkkmewur > 0) {
         var1.append(", apples ").append(this.bygpzahkczefkkmewur);
      }

      if (this.bjosjdfhwlnzargvjfx > 0) {
         var1.append(", deaths ").append(this.bjosjdfhwlnzargvjfx);
      }

      return var1.append('.').toString();
   }

   private void bkctflqpmnptkckehdv(com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var1) {
      com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(this, var1);
   }

   @Environment(EnvType.CLIENT)
   private final class benumylyzzmtucdkghr {
      final String bxwyxoqcyrutjkuwgju;
      boolean brnzslnirpznmwvrbev;
      boolean beyzjmqvivnzbhleogc;
      List<String> bkhrarxwflnakigjrqi = List.of();
      private boolean bbddbjsdejmpxqyokhn;
      private int bdqzlcmwkbbevfmrztw = -1;
      private long bscbsoeskdkygfawxam;
      private final List<String> bbjludtzcdgsktxphxe = new ArrayList();
      private List<String> beysvrqjyqeyqylkdbq;
      private int bscesnbzsvqjaftmpal;
      private final List<com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx> bohghbawvtoqsfyvaxk = new ArrayList();

      benumylyzzmtucdkghr(String var2) {
         this.bxwyxoqcyrutjkuwgju = var2;
      }

      boolean bsxubcxqdnuuobulofm(class_634 var1, long var2) {
         if (!this.bbddbjsdejmpxqyokhn) {
            this.bbddbjsdejmpxqyokhn = true;
            this.brnzslnirpznmwvrbev = bgwhwihbukxgcmfkmlw.this.bjszblmzmulbxoczrns.contains(this.bxwyxoqcyrutjkuwgju);
            if (!this.brnzslnirpznmwvrbev) {
               this.bdqzlcmwkbbevfmrztw = bgwhwihbukxgcmfkmlw.this.bbbylbfvrflvrtjouze
                  .bhlnjkjecynkkuuajfo(bgwhwihbukxgcmfkmlw.this.bmxhdmsyyewusypwexs(this.bxwyxoqcyrutjkuwgju));
               this.bscbsoeskdkygfawxam = var2 + (bgwhwihbukxgcmfkmlw.this.bkctflqpmnptkckehdv(var1, this.bxwyxoqcyrutjkuwgju).isEmpty() ? 5000L : 3000L);
               if (this.bdqzlcmwkbbevfmrztw < 0) {
                  this.beyzjmqvivnzbhleogc = true;
               }
            }
         }

         if (this.bdqzlcmwkbbevfmrztw >= 0) {
            List var4 = bgwhwihbukxgcmfkmlw.this.bbbylbfvrflvrtjouze.bxncoqjatpdqxpxgouc(this.bdqzlcmwkbbevfmrztw);
            if (var4 == null && var2 < this.bscbsoeskdkygfawxam) {
               return false;
            }

            bgwhwihbukxgcmfkmlw.this.bbbylbfvrflvrtjouze.bxdqzobyltkxlokvcvp(this.bdqzlcmwkbbevfmrztw);
            this.bdqzlcmwkbbevfmrztw = -1;
            if (var4 == null) {
               this.beyzjmqvivnzbhleogc = true;
            } else {
               this.bbjludtzcdgsktxphxe.addAll(bgwhwihbukxgcmfkmlw.this.benumylyzzmtucdkghr(var4, this.bxwyxoqcyrutjkuwgju));
               if (var4.size() >= 990) {
                  this.brnzslnirpznmwvrbev = true;
                  bgwhwihbukxgcmfkmlw.this.bjszblmzmulbxoczrns.add(this.bxwyxoqcyrutjkuwgju);
               }
            }
         }

         if (this.brnzslnirpznmwvrbev) {
            if (this.beysvrqjyqeyqylkdbq == null) {
               this.beysvrqjyqeyqylkdbq = com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bqvdvpmbaqjnapcphxm(
                  this.bxwyxoqcyrutjkuwgju
               );
            }

            if (!this.bjbuqboszjjecjhwvtr(var2)) {
               return false;
            }

            this.beyzjmqvivnzbhleogc = this.beyzjmqvivnzbhleogc && this.bbjludtzcdgsktxphxe.isEmpty();
         }

         this.bbjludtzcdgsktxphxe.addAll(bgwhwihbukxgcmfkmlw.this.bkctflqpmnptkckehdv(var1, this.bxwyxoqcyrutjkuwgju));
         HashSet var9 = new HashSet();
         ArrayList var5 = new ArrayList();

         for (String var7 : this.bbjludtzcdgsktxphxe) {
            String var8 = com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bdmvtagzavpyabgrtov(
               bgwhwihbukxgcmfkmlw.this.bprnrggxkjavxdbroxw(var7)
            );
            if (com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bvdpwmeksstpuskuqac(var8)
               && bgwhwihbukxgcmfkmlw.this.benumylyzzmtucdkghr(var8, this.bxwyxoqcyrutjkuwgju)
               && var9.add(com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bszckwcugsbsuzhekpq(var8))) {
               var5.add(var8);
            }
         }

         this.bkhrarxwflnakigjrqi = var5;
         return true;
      }

      private boolean bjbuqboszjjecjhwvtr(long var1) {
         while (this.bscesnbzsvqjaftmpal < this.beysvrqjyqeyqylkdbq.size() && this.bohghbawvtoqsfyvaxk.size() < 6) {
            String var3;
            int var4;
            if ((
                  var4 = bgwhwihbukxgcmfkmlw.this.bbbylbfvrflvrtjouze
                     .bhlnjkjecynkkuuajfo(bgwhwihbukxgcmfkmlw.this.bmxhdmsyyewusypwexs(var3 = (String)this.beysvrqjyqeyqylkdbq.get(this.bscesnbzsvqjaftmpal++)))
               )
               >= 0) {
               this.bohghbawvtoqsfyvaxk
                  .add(new com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.bvvjsfohvxmiundfxqx(var4, var3, var1));
            }
         }

         this.bohghbawvtoqsfyvaxk.removeIf(var3x -> {
            List var4x = bgwhwihbukxgcmfkmlw.this.bbbylbfvrflvrtjouze.bxncoqjatpdqxpxgouc(var3x.id());
            if (var4x != null) {
               this.bbjludtzcdgsktxphxe.addAll(bgwhwihbukxgcmfkmlw.this.benumylyzzmtucdkghr(var4x, var3x.prefix()));
            } else if (var1 - var3x.at() <= 4000L) {
               return false;
            }

            bgwhwihbukxgcmfkmlw.this.bbbylbfvrflvrtjouze.bxdqzobyltkxlokvcvp(var3x.id());
            return true;
         });
         return this.bscesnbzsvqjaftmpal >= this.beysvrqjyqeyqylkdbq.size() && this.bohghbawvtoqsfyvaxk.isEmpty();
      }
   }

   @Environment(EnvType.CLIENT)
   private final class bfxqezogxjgsojjjzvw {
      final String bfnsuzvcsbyccduijpu;
      final boolean bijbulkryqytymwnzzg;
      boolean bbrhegaptrijiyhlren;
      int bpgdohrmawfvejvhjpy = -1;
      long bydgkcmyyijnvwtrcmc;
      boolean bkykmegfinelitlbczf;
      long bwteieiqooxorhjaqkp;

      bfxqezogxjgsojjjzvw(String var2, boolean var3) {
         this.bfnsuzvcsbyccduijpu = var2;
         this.bijbulkryqytymwnzzg = var3;
      }

      com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.brtrqdjaojhkiehriqq bgwhwihbukxgcmfkmlw(class_634 var1, long var2) {
         if (this.bbrhegaptrijiyhlren) {
            this.bbrhegaptrijiyhlren = false;
            bgwhwihbukxgcmfkmlw.this.bbbylbfvrflvrtjouze.bxdqzobyltkxlokvcvp(this.bpgdohrmawfvejvhjpy);
            this.bpgdohrmawfvejvhjpy = -1;
            this.bkykmegfinelitlbczf = false;
         }

         if (bgwhwihbukxgcmfkmlw.this.bmmkgxmjvlxlvmqsszn(this.bfnsuzvcsbyccduijpu)) {
            return com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.brtrqdjaojhkiehriqq.SKIPPED;
         } else {
            if (bgwhwihbukxgcmfkmlw.this.bmgwuanjoyyjunrgrbg.bmwcsftxhkayxvxszyk()
               && !bgwhwihbukxgcmfkmlw.this.bvhjllzgioxfpsmuskk
               && this.bpgdohrmawfvejvhjpy < 0
               && !this.bkykmegfinelitlbczf) {
               this.bpgdohrmawfvejvhjpy = bgwhwihbukxgcmfkmlw.this.bbbylbfvrflvrtjouze
                  .bhlnjkjecynkkuuajfo(bgwhwihbukxgcmfkmlw.this.bpfwyuydxovvnitmeci.bftnhtyrririhlmzfns() + " " + this.bfnsuzvcsbyccduijpu);
               this.bydgkcmyyijnvwtrcmc = var2;
            }

            if (var2 < bgwhwihbukxgcmfkmlw.this.bnrfgepuetatihovpgs + bgwhwihbukxgcmfkmlw.this.delayMs()) {
               if (this.bpgdohrmawfvejvhjpy >= 0
                  && Boolean.FALSE
                     .equals(
                        bgwhwihbukxgcmfkmlw.this.bkctflqpmnptkckehdv(
                           bgwhwihbukxgcmfkmlw.this.bbbylbfvrflvrtjouze.bxncoqjatpdqxpxgouc(this.bpgdohrmawfvejvhjpy), this.bfnsuzvcsbyccduijpu
                        )
                     )) {
                  bgwhwihbukxgcmfkmlw.this.bbbylbfvrflvrtjouze.bxdqzobyltkxlokvcvp(this.bpgdohrmawfvejvhjpy);
                  bgwhwihbukxgcmfkmlw.this.bxkkmvajnhrtruecana++;
                  bgwhwihbukxgcmfkmlw.this.bkctflqpmnptkckehdv(false);
                  return com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.brtrqdjaojhkiehriqq.SKIPPED;
               } else {
                  return com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.brtrqdjaojhkiehriqq.WAIT;
               }
            } else {
               if (this.bpgdohrmawfvejvhjpy >= 0) {
                  if (!this.bkykmegfinelitlbczf) {
                     this.bkykmegfinelitlbczf = true;
                     if (var2 - this.bydgkcmyyijnvwtrcmc > 4000L) {
                        bgwhwihbukxgcmfkmlw.this.bbbylbfvrflvrtjouze.bxdqzobyltkxlokvcvp(this.bpgdohrmawfvejvhjpy);
                        this.bpgdohrmawfvejvhjpy = bgwhwihbukxgcmfkmlw.this.bbbylbfvrflvrtjouze
                           .bhlnjkjecynkkuuajfo(bgwhwihbukxgcmfkmlw.this.bpfwyuydxovvnitmeci.bftnhtyrririhlmzfns() + " " + this.bfnsuzvcsbyccduijpu);
                        this.bydgkcmyyijnvwtrcmc = var2;
                        this.bwteieiqooxorhjaqkp = var2 + 700L;
                     } else {
                        this.bwteieiqooxorhjaqkp = var2 + Math.max(100L, 700L - (var2 - this.bydgkcmyyijnvwtrcmc));
                     }
                  }

                  List var4;
                  if ((var4 = bgwhwihbukxgcmfkmlw.this.bbbylbfvrflvrtjouze.bxncoqjatpdqxpxgouc(this.bpgdohrmawfvejvhjpy)) == null
                     && var2 < this.bwteieiqooxorhjaqkp) {
                     return com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.brtrqdjaojhkiehriqq.WAIT;
                  }

                  bgwhwihbukxgcmfkmlw.this.bbbylbfvrflvrtjouze.bxdqzobyltkxlokvcvp(this.bpgdohrmawfvejvhjpy);
                  this.bpgdohrmawfvejvhjpy = -1;
                  Boolean var5 = bgwhwihbukxgcmfkmlw.this.bkctflqpmnptkckehdv(var4, this.bfnsuzvcsbyccduijpu);
                  bgwhwihbukxgcmfkmlw.this.bkctflqpmnptkckehdv(var5);
                  if (Boolean.FALSE.equals(var5)) {
                     bgwhwihbukxgcmfkmlw.this.bxkkmvajnhrtruecana++;
                     return com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.brtrqdjaojhkiehriqq.SKIPPED;
                  }
               }

               bgwhwihbukxgcmfkmlw.this.bkctflqpmnptkckehdv(var1, this.bfnsuzvcsbyccduijpu, this.bijbulkryqytymwnzzg, var2);
               return com.bulletclient.client.compat.anubis.module.impl.donutmacros.bgwhwihbukxgcmfkmlw.brtrqdjaojhkiehriqq.SENT;
            }
         }
      }
   }

   @Environment(EnvType.CLIENT)
   private static enum bgwhwihbukxgcmfkmlw {
      DETECT,
      COLLECT,
      SEND,
      PICK;
   }

   @Environment(EnvType.CLIENT)
   private static final class bkctflqpmnptkckehdv {
      List<String> bkhrarxwflnakigjrqi = List.of();
      List<String> bybdmbyuaazegriicty = new ArrayList();
      boolean bazvxmnmahfyotnzltp;
      long brqxymwzqqbcxguwrbl;
   }

   @Environment(EnvType.CLIENT)
   private static enum brtrqdjaojhkiehriqq {
      WAIT,
      SENT,
      SKIPPED;
   }

   @Environment(EnvType.CLIENT)
   private record bsxubcxqdnuuobulofm(class_742 player, String name, double distance) {
   }

   @Environment(EnvType.CLIENT)
   private record bvvjsfohvxmiundfxqx(int id, String prefix, long at) {
   }
}
