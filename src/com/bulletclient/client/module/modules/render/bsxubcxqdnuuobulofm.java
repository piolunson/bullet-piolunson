package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.bdluwaykotlusfilabl;
import com.bulletclient.client.ui.bxlrbwggitbjmynjyzm;
import com.bulletclient.client.util.bcebykedvxwksxbvczp;
import com.bulletclient.client.util.bcowusaehrwlnnsyvyr;
import com.bulletclient.client.util.bcrjzecsrhrdfmjliwi;
import com.bulletclient.client.util.bfxgrfjpqthfzwfmwxj;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bgjteigzdwujuwlzuto;
import com.bulletclient.client.util.bjqyaidicnmfcmgbrib;
import com.bulletclient.client.util.boaaprbgylwfknkioeb;
import com.bulletclient.client.util.bpcylktsnloejmpukwm;
import com.bulletclient.client.util.bpsbszsfilaibrjmqxe;
import com.bulletclient.client.util.bqfdzjdbqrgtldncdbv;
import com.bulletclient.client.util.bskzrjfcvtzugwlbewp;
import com.bulletclient.client.util.buphptjzjlldxmodtra;
import com.bulletclient.client.util.bxwlybysczeylusiyzo;
import com.bulletclient.client.util.byudropmznhzihcmxjt;
import com.bulletclient.client.util.byujcccqxqocacdifvs;
import com.bulletclient.client.util.bzabxccfmtvhlygaguo;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_2680;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_332;
import net.minecraft.class_3481;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_9779;
import net.minecraft.class_2902.class_2903;
import net.minecraft.class_4597.class_4598;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class bsxubcxqdnuuobulofm extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm burlmvmvcispwkncpta;
   private final ArrayList<byujcccqxqocacdifvs.benumylyzzmtucdkghr> buflvxtlvkryefwsxjt = new ArrayList(2);
   private long bkpjdfxuafmbqjbjshb;
   private static final int bjymcgfmzkkxeyplkso = 8192;
   private static final int bvpobeyyndhzmyjviyu = 256;
   private static final int bhnflxnxeedkylqznfo = 2;
   private static final int bijfbynwienisttzsfb = 32;
   private static final int bhdapgpxyraezxtjxxw = 12159477;
   private static final int bybiyfhrtojyoridsvp = 16760169;
   private static final int btqvvxaajldkfgdbbbf = 7981276;
   private static final int bkkzafhnxzhemxifgkt = 6;
   private static final int bmrvtjsqyxzhymghdnc = 12118123;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxehoxuhsgofyfpysah = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Sensitivity", 3.0, 1.0, 5.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bwemcflmpqpugecgcdg = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scan Distance", "simulation_distance", 12.0, 1.0, 32.0, true, 0.0)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhhufqizjiajavlcfyp = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Grown Amethyst", "amethyst_geodes", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bisvawkcknacezqzekd = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Underground Utilities", "possible_player_structures", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bqvbnsvrnvdryfzlcgq = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bflerajaylvxzxndgvd = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ignore Later Growth", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgdfshwptnqqnihgfdq = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Candidate List", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw busaxrxnvtyqapfhjyp = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Underground Stashes", true)
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bjcdsjtcxjeexyoiusc = this.add(
      new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Notifications", "Map Only", "Map Only", "Chat Summary")
   );
   private final bpsbszsfilaibrjmqxe bvgaygiusmrfuvpgpuz = new bpsbszsfilaibrjmqxe();
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bixsymnkinfujrxosao = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Minimum Storage (0 = Auto)", 0.0, 0.0, 128.0, true),
      this.busaxrxnvtyqapfhjyp::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxheixnqzlpzmotgofy = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Storage Advanced", false), this.busaxrxnvtyqapfhjyp::bmwcsftxhkayxvxszyk
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bwlukckwshysumzpmtl = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Chests", true), () -> this.busaxrxnvtyqapfhjyp.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbtumgtlklmigkgnxnu = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Barrels", true), () -> this.busaxrxnvtyqapfhjyp.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw biyipmyazjpgzlsxytx = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Shulkers", true), () -> this.busaxrxnvtyqapfhjyp.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhfftawjcqmfsuvmiif = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Merge Neighbor Chunks", false), () -> this.busaxrxnvtyqapfhjyp.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bsvrjocseyefxeeqpik = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Skip Natural Loot", true), () -> this.busaxrxnvtyqapfhjyp.bmwcsftxhkayxvxszyk()
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdjzekfnaygkavemtdj = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Live Underground Players", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bludyzqvhjuspbxlqtv = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Farm Blocks", true)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bouayzisnyvfxyhvwss = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Evidence Boxes", false)
   );
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdlmrtohfskihqcgtrf = this.add(
      new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Hover Details", true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bhtorkjhorvertipqxz = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Minimum Score", 16.0, 8.0, 80.0, true)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq beuatzzzgreqruhznpk = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("HUD Scale", 1.0, 0.6, 1.4, false, 0.05)
   );
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbsnthpmqwuiktwqvpc = this.add(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("HUD Rows", 3.0, 1.0, 5.0, true)
   );
   private final Map<Long, com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw> bqfvlqurywlitunwgor = new HashMap();
   private final Map<Long, com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw> bdfuoixnjrzlubaeajt = new HashMap();
   private final Map<Long, bqfdzjdbqrgtldncdbv> bdmhciciybhjloemzdt = new HashMap();
   private final ArrayDeque<Long> brjqoebddddbafpifyo = new ArrayDeque();
   private final Set<Long> btxrwnbyylvpdgyaecq = new HashSet();
   private com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bvvjsfohvxmiundfxqx bcgbivjzewubgeqnshg;
   private final com.bulletclient.client.util.bqvdvpmbaqjnapcphxm btzrahqdvpqgpcyzxcb = new com.bulletclient.client.util.bqvdvpmbaqjnapcphxm();
   private final Map<UUID, com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw> bbmaytzvrykjcjrprzj = new HashMap();
   private final ArrayDeque<Long> bjputxutfzubbptopgw = new ArrayDeque();
   private Set<Long> bdoimnegvehmnrcvubd = Set.of();
   private class_638 bsyfbbcmziiejvzepzp;
   private Object bpfdysrlgmrpdcgzcvo;
   private Object bxstkybfvwfkymbjzcv;
   private com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv bhxonetwzbvabwnfmmr;
   private int bmtjcmxztboapohlvow;
   private int bokbsutehimtthhlrvg;
   private boolean bqvxkuoibrflowsfmwa;
   private boolean bgqylemzaespsvrxiae;
   private boolean bezeyplbvjwwkgrogat;
   private boolean bjrxjnlsqckgssmhaft;
   private int bimvjgzdehcivxttayv;
   private boolean bkgtbxkkpsinsstqtzz;
   private boolean bryjeveoowkuwqjhxzr;
   private boolean btcetvyunlgeqhwfija;
   private boolean buintpjaoubiqhhltkr;
   private boolean bculhtyohsmgsaziwqi;
   private bcrjzecsrhrdfmjliwi.benumylyzzmtucdkghr byvmobzvrnkqnxeuqgx = new bcrjzecsrhrdfmjliwi.benumylyzzmtucdkghr(true, true, true, 0, false);
   private boolean bolfwjtdyxwxmpgfknu;
   private boolean budeagbykcetyjcvibf;
   private int bhqbssakrosjmawgvga;
   private int brsscgfakuaavfclqov;
   private int bbredfhjblzrdtccetv;
   private int bnngbpdqpnayjyxiyhk;
   private long boqvqhkjuydforzprlp;
   private int biyewicbisfqnqbxuko;
   private int buinfmhiewutypdxdrf;
   private long bnqlevxlyuxyktugsji = Long.MIN_VALUE;

   public bsxubcxqdnuuobulofm() {
      super(
         "BaseFinder",
         "Ranks underground activity; aim at a marker to inspect the observed clues",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.ESP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      bxwlybysczeylusiyzo.initialize();
      bcowusaehrwlnnsyvyr.initialize();
      burlmvmvcispwkncpta = this;
   }

   @Override
   public String bdfnjbzvbabjyfsolbg() {
      return "Chunk Finder";
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bobwzwehhhdsnmvhjhg();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bobwzwehhhdsnmvhjhg();
   }

   public void bahraerkqpwqtvjctou() {
      if (!this.blnkycjhotsdbmeggss()
         || this.bxlmatrogqhhngijwkl.field_1687 != this.bsyfbbcmziiejvzepzp
         || this.bxlmatrogqhhngijwkl.method_1562() != this.bpfdysrlgmrpdcgzcvo
         || this.bxlmatrogqhhngijwkl.field_1724 != this.bxstkybfvwfkymbjzcv) {
         this.bobwzwehhhdsnmvhjhg();
      }
   }

   private void bobwzwehhhdsnmvhjhg() {
      this.bvgaygiusmrfuvpgpuz.bobwzwehhhdsnmvhjhg();
      this.buflvxtlvkryefwsxjt.clear();
      this.bkpjdfxuafmbqjbjshb = 0L;
      this.bvdnqwqadwnzoqfzyjr();
      this.btzrahqdvpqgpcyzxcb.bupjcdexpmkvgzzrtxp();
      this.bbmaytzvrykjcjrprzj.clear();
      this.boqvqhkjuydforzprlp = 0L;
      this.biyewicbisfqnqbxuko = 0;
      this.bnqlevxlyuxyktugsji = Long.MIN_VALUE;
      this.bsyfbbcmziiejvzepzp = null;
      this.bpfdysrlgmrpdcgzcvo = null;
      this.bxstkybfvwfkymbjzcv = null;
   }

   private void bvdnqwqadwnzoqfzyjr() {
      this.bvgaygiusmrfuvpgpuz.budptlfctyjckemwucn();
      this.bqfvlqurywlitunwgor.clear();
      this.bdfuoixnjrzlubaeajt.clear();
      this.bdmhciciybhjloemzdt.clear();
      this.brjqoebddddbafpifyo.clear();
      this.btxrwnbyylvpdgyaecq.clear();
      this.bcgbivjzewubgeqnshg = null;
      this.bbmaytzvrykjcjrprzj.clear();
      this.bjputxutfzubbptopgw.clear();
      this.bdoimnegvehmnrcvubd = Set.of();
      this.bhxonetwzbvabwnfmmr = null;
      this.bnngbpdqpnayjyxiyhk = 0;
   }

   private boolean bbnxurtveroiwteomzp() {
      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null && this.bxlmatrogqhhngijwkl.method_1562() != null) {
         if (this.bxlmatrogqhhngijwkl.field_1687 != this.bsyfbbcmziiejvzepzp
            || this.bxlmatrogqhhngijwkl.method_1562() != this.bpfdysrlgmrpdcgzcvo
            || this.bxlmatrogqhhngijwkl.field_1724 != this.bxstkybfvwfkymbjzcv) {
            this.bobwzwehhhdsnmvhjhg();
            this.bsyfbbcmziiejvzepzp = this.bxlmatrogqhhngijwkl.field_1687;
            this.bpfdysrlgmrpdcgzcvo = this.bxlmatrogqhhngijwkl.method_1562();
            this.bxstkybfvwfkymbjzcv = this.bxlmatrogqhhngijwkl.field_1724;
         }

         if (this.bmtjcmxztboapohlvow != this.bxehoxuhsgofyfpysah.bgchnprwtirmjdwzuhn()
            || this.bokbsutehimtthhlrvg != this.bwemcflmpqpugecgcdg.bgchnprwtirmjdwzuhn()
            || this.bqvxkuoibrflowsfmwa != this.bhhufqizjiajavlcfyp.bmwcsftxhkayxvxszyk()
            || this.bgqylemzaespsvrxiae != this.bisvawkcknacezqzekd.bmwcsftxhkayxvxszyk()
            || this.bezeyplbvjwwkgrogat != this.bflerajaylvxzxndgvd.bmwcsftxhkayxvxszyk()
            || this.bjrxjnlsqckgssmhaft != this.busaxrxnvtyqapfhjyp.bmwcsftxhkayxvxszyk()
            || this.bolfwjtdyxwxmpgfknu != this.bludyzqvhjuspbxlqtv.bmwcsftxhkayxvxszyk()
            || this.budeagbykcetyjcvibf != this.bdjzekfnaygkavemtdj.bmwcsftxhkayxvxszyk()
            || this.bimvjgzdehcivxttayv != this.bixsymnkinfujrxosao.bgchnprwtirmjdwzuhn()
            || this.bkgtbxkkpsinsstqtzz != this.bwlukckwshysumzpmtl.bmwcsftxhkayxvxszyk()
            || this.bryjeveoowkuwqjhxzr != this.bbtumgtlklmigkgnxnu.bmwcsftxhkayxvxszyk()
            || this.btcetvyunlgeqhwfija != this.biyipmyazjpgzlsxytx.bmwcsftxhkayxvxszyk()
            || this.buintpjaoubiqhhltkr != this.bhfftawjcqmfsuvmiif.bmwcsftxhkayxvxszyk()
            || this.bculhtyohsmgsaziwqi != this.bsvrjocseyefxeeqpik.bmwcsftxhkayxvxszyk()
            || this.bhqbssakrosjmawgvga != this.bhtorkjhorvertipqxz.bgchnprwtirmjdwzuhn()) {
            this.bvdnqwqadwnzoqfzyjr();
            this.bmtjcmxztboapohlvow = this.bxehoxuhsgofyfpysah.bgchnprwtirmjdwzuhn();
            this.bokbsutehimtthhlrvg = this.bwemcflmpqpugecgcdg.bgchnprwtirmjdwzuhn();
            this.bqvxkuoibrflowsfmwa = this.bhhufqizjiajavlcfyp.bmwcsftxhkayxvxszyk();
            this.bgqylemzaespsvrxiae = this.bisvawkcknacezqzekd.bmwcsftxhkayxvxszyk();
            this.bezeyplbvjwwkgrogat = this.bflerajaylvxzxndgvd.bmwcsftxhkayxvxszyk();
            this.bjrxjnlsqckgssmhaft = this.busaxrxnvtyqapfhjyp.bmwcsftxhkayxvxszyk();
            this.bimvjgzdehcivxttayv = this.bixsymnkinfujrxosao.bgchnprwtirmjdwzuhn();
            this.bkgtbxkkpsinsstqtzz = this.bwlukckwshysumzpmtl.bmwcsftxhkayxvxszyk();
            this.bryjeveoowkuwqjhxzr = this.bbtumgtlklmigkgnxnu.bmwcsftxhkayxvxszyk();
            this.btcetvyunlgeqhwfija = this.biyipmyazjpgzlsxytx.bmwcsftxhkayxvxszyk();
            this.buintpjaoubiqhhltkr = this.bhfftawjcqmfsuvmiif.bmwcsftxhkayxvxszyk();
            this.bculhtyohsmgsaziwqi = this.bsvrjocseyefxeeqpik.bmwcsftxhkayxvxszyk();
            this.byvmobzvrnkqnxeuqgx = new bcrjzecsrhrdfmjliwi.benumylyzzmtucdkghr(
               this.bkgtbxkkpsinsstqtzz, this.bryjeveoowkuwqjhxzr, this.btcetvyunlgeqhwfija, this.bimvjgzdehcivxttayv, this.buintpjaoubiqhhltkr
            );
            this.bolfwjtdyxwxmpgfknu = this.bludyzqvhjuspbxlqtv.bmwcsftxhkayxvxszyk();
            this.budeagbykcetyjcvibf = this.bdjzekfnaygkavemtdj.bmwcsftxhkayxvxszyk();
            this.bhqbssakrosjmawgvga = this.bhtorkjhorvertipqxz.bgchnprwtirmjdwzuhn();
         }

         return true;
      } else {
         this.bobwzwehhhdsnmvhjhg();
         return false;
      }
   }

   @Override
   public void btxykcrfqkgyotvisbe() {
      if (this.bbnxurtveroiwteomzp()) {
         long var1 = com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.buadwjxovchybftqykm();
         if (this.bnqlevxlyuxyktugsji != var1) {
            this.bvgaygiusmrfuvpgpuz.bobwzwehhhdsnmvhjhg();
            this.bvdnqwqadwnzoqfzyjr();
            this.buinfmhiewutypdxdrf = 0;
            this.bnqlevxlyuxyktugsji = var1;
         }

         this.boqvqhkjuydforzprlp++;
         if (this.boqvqhkjuydforzprlp % 20L == 0L) {
            this.bzpgksvhbquotikblym();
         }

         if (this.bqvxkuoibrflowsfmwa || this.bgqylemzaespsvrxiae || this.bjrxjnlsqckgssmhaft || this.bolfwjtdyxwxmpgfknu || this.budeagbykcetyjcvibf) {
            class_2338 var3 = this.bxlmatrogqhhngijwkl.field_1724.method_24515();
            int var4 = var3.method_10263() >> 4;
            int var5 = var3.method_10260() >> 4;
            if (--this.bnngbpdqpnayjyxiyhk <= 0 || var4 != this.brsscgfakuaavfclqov || var5 != this.bbredfhjblzrdtccetv) {
               this.brsscgfakuaavfclqov = var4;
               this.bbredfhjblzrdtccetv = var5;
               this.bssmaxbydtuitdoydhg();
               this.bnngbpdqpnayjyxiyhk = 2;
            }

            for (long var7 : bcowusaehrwlnnsyvyr.bxxahpbipmllcftmlok(this.bsyfbbcmziiejvzepzp)) {
               this.baujssbvnzajnkdgfwt(var7);
            }

            this.bkmmzepuxmyrrxkhvvj();
            bgjteigzdwujuwlzuto var22 = new bgjteigzdwujuwlzuto(8192);
            this.benumylyzzmtucdkghr(var22);
            this.bkctflqpmnptkckehdv(var22);
            int var23 = 256;

            while (var22.byviptctimltojxntnq() >= 64 && var23 > 0) {
               if (this.bhxonetwzbvabwnfmmr == null) {
                  Long var8 = (Long)this.bjputxutfzubbptopgw.pollFirst();
                  if (var8 == null) {
                     break;
                  }

                  class_2818 var9 = this.bxhalziuoxdqhqptgba(var8);
                  if (var9 == null || !this.bibtpzeosqcslbgzcnv(var8)) {
                     this.bqfvlqurywlitunwgor.remove(var8);
                     continue;
                  }

                  this.bhxonetwzbvabwnfmmr = new com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(var8, var9);
               }

               if (this.bxhalziuoxdqhqptgba(this.bhxonetwzbvabwnfmmr.bjocqhmzcwsqnsilaua) == this.bhxonetwzbvabwnfmmr.bbohkzcqfmeslddlvbb
                  && this.bibtpzeosqcslbgzcnv(this.bhxonetwzbvabwnfmmr.bjocqhmzcwsqnsilaua)) {
                  class_2826[] var24 = this.bhxonetwzbvabwnfmmr.bbohkzcqfmeslddlvbb.method_12006();
                  if (this.bhxonetwzbvabwnfmmr.bnrmbxvsjmwczxbptgu >= var24.length) {
                     com.bulletclient.client.util.brdmrfeixepxqautxdi.benumylyzzmtucdkghr var26 = this.bhxonetwzbvabwnfmmr
                        .brwiuomasxawmluwhmc
                        .byxblxuzurqlocfijtg();
                     com.bulletclient.client.util.brdmrfeixepxqautxdi.bkctflqpmnptkckehdv var27 = var26.result(this.bmtjcmxztboapohlvow);
                     if (this.bqvxkuoibrflowsfmwa) {
                        com.bulletclient.client.util.brdmrfeixepxqautxdi.benumylyzzmtucdkghr var28 = this.btzrahqdvpqgpcyzxcb
                           .bkctflqpmnptkckehdv(
                              this.bhxonetwzbvabwnfmmr.bjocqhmzcwsqnsilaua,
                              var26,
                              !this.bhxonetwzbvabwnfmmr.bqrvipgkivdmslzcxyi && !this.bhxonetwzbvabwnfmmr.biihnvrfmjktwefywng
                           );
                        if (this.bezeyplbvjwwkgrogat) {
                           var26 = var28;
                        }
                     }

                     com.bulletclient.client.util.brdmrfeixepxqautxdi.bkctflqpmnptkckehdv var29 = var26.result(this.bmtjcmxztboapohlvow);
                     bqfdzjdbqrgtldncdbv var30 = this.bhxonetwzbvabwnfmmr.bkawydhhgeidawynlqn.bjfcyobjrxsgxxdwxfu();
                     var30.bkctflqpmnptkckehdv((bqfdzjdbqrgtldncdbv)this.bdmhciciybhjloemzdt.get(this.bhxonetwzbvabwnfmmr.bjocqhmzcwsqnsilaua));
                     var30.bhchzcpptyvoksmewkr(this.bdmhciciybhjloemzdt.containsKey(this.bhxonetwzbvabwnfmmr.bjocqhmzcwsqnsilaua), false);
                     bqfdzjdbqrgtldncdbv.benumylyzzmtucdkghr var31 = var30.bkctflqpmnptkckehdv(
                        this.bmtjcmxztboapohlvow, this.byvmobzvrnkqnxeuqgx, this.bculhtyohsmgsaziwqi
                     );
                     bjqyaidicnmfcmgbrib.bvvjsfohvxmiundfxqx var32 = new bjqyaidicnmfcmgbrib.bvvjsfohvxmiundfxqx(
                        this.bqvxkuoibrflowsfmwa && var29.bounds() != null ? var27.bounds() : null, var31.bounds()
                     );
                     bfxgrfjpqthfzwfmwxj.bgwhwihbukxgcmfkmlw var33 = new bfxgrfjpqthfzwfmwxj().btaomodwytqnozbssan(this.bmtjcmxztboapohlvow, false);
                     bzabxccfmtvhlygaguo.bsxubcxqdnuuobulofm var34 = bzabxccfmtvhlygaguo.bsxubcxqdnuuobulofm.EMPTY;
                     boolean var35 = var32.geode() != null || var32.structures() != null || !var33.features().isEmpty() || var34.bounds() != null;
                     int var36 = Math.min(100, (var32.geode() == null ? 0 : var29.points()) + var31.points() + var33.points() + var34.points());
                     if (!var35) {
                        this.bqfvlqurywlitunwgor.remove(this.bhxonetwzbvabwnfmmr.bjocqhmzcwsqnsilaua);
                     } else {
                        this.bqfvlqurywlitunwgor
                           .put(
                              this.bhxonetwzbvabwnfmmr.bjocqhmzcwsqnsilaua,
                              new com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw(
                                 this.bhxonetwzbvabwnfmmr.bbohkzcqfmeslddlvbb, var32, var29, var36, var33, var31.reasons(), var34, Map.of()
                              )
                           );
                     }

                     this.bkctflqpmnptkckehdv(var31, this.bhxonetwzbvabwnfmmr.bjocqhmzcwsqnsilaua, true);
                     if (var32.geode() != null) {
                        this.bkctflqpmnptkckehdv(
                           com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.AMETHYST,
                           var32.geode(),
                           1,
                           "Heuristic grown-amethyst evidence in received underground terrain",
                           this.bhxonetwzbvabwnfmmr.bjocqhmzcwsqnsilaua,
                           true
                        );
                     }

                     this.bhxonetwzbvabwnfmmr = null;
                  } else {
                     class_2826 var25 = var24[this.bhxonetwzbvabwnfmmr.bnrmbxvsjmwczxbptgu];
                     if (this.bhxonetwzbvabwnfmmr.beocepxoeidmgwyhzwo == 0) {
                        var23--;
                        if (var25 == null || var25.method_38292() || !var25.method_19523(this::bobwzwehhhdsnmvhjhg)) {
                           this.bhxonetwzbvabwnfmmr.bnrmbxvsjmwczxbptgu++;
                           continue;
                        }
                     }

                     int var10 = buphptjzjlldxmodtra.buugagngkenshvqmngx(this.bhxonetwzbvabwnfmmr.bjocqhmzcwsqnsilaua) << 4;
                     int var11 = buphptjzjlldxmodtra.bngkmnybykltjerwmep(this.bhxonetwzbvabwnfmmr.bjocqhmzcwsqnsilaua) << 4;
                     int var12 = this.bsyfbbcmziiejvzepzp.method_31604(this.bhxonetwzbvabwnfmmr.bnrmbxvsjmwczxbptgu) << 4;

                     while (this.bhxonetwzbvabwnfmmr.beocepxoeidmgwyhzwo < 4096 && var22.byviptctimltojxntnq() >= 64) {
                        int var13 = this.bhxonetwzbvabwnfmmr.beocepxoeidmgwyhzwo;
                        int var14 = var13 & 15;
                        int var15 = var13 >> 4 & 15;
                        int var16 = var13 >> 8 & 15;
                        var22.bjqebmtiszaxvmkawpg();
                        class_2680 var17 = var25.method_12254(var14, var16, var15);
                        if (!this.bobwzwehhhdsnmvhjhg(var17)) {
                           this.bhxonetwzbvabwnfmmr.beocepxoeidmgwyhzwo++;
                        } else {
                           int var18 = var10 + var14;
                           int var19 = var12 + var16;
                           int var20 = var11 + var15;
                           com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.brtrqdjaojhkiehriqq var21 = new com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.brtrqdjaojhkiehriqq(
                              var22
                           );
                           var21.bwaobbdudogqvbrethl.put(new class_2338(var18, var19, var20), var17);
                           if (this.bobwzwehhhdsnmvhjhg(var17) && var21.brdmrfeixepxqautxdi(var18, var19, var20)) {
                              if (var22.exhausted()) {
                                 return;
                              }

                              this.bhxonetwzbvabwnfmmr.bkawydhhgeidawynlqn.bkctflqpmnptkckehdv(this.btaomodwytqnozbssan(var17), var18, var19, var20);
                              if (this.bqvxkuoibrflowsfmwa && var17.method_27852(class_2246.field_27160)) {
                                 if (var22.byviptctimltojxntnq() < 6) {
                                    return;
                                 }

                                 this.bkctflqpmnptkckehdv(var18, var19, var20, var21);
                              }
                           }

                           if (var22.exhausted()) {
                              return;
                           }

                           this.bhxonetwzbvabwnfmmr.beocepxoeidmgwyhzwo++;
                        }
                     }

                     if (this.bhxonetwzbvabwnfmmr.beocepxoeidmgwyhzwo == 4096) {
                        this.bhxonetwzbvabwnfmmr.beocepxoeidmgwyhzwo = 0;
                        this.bhxonetwzbvabwnfmmr.bnrmbxvsjmwczxbptgu++;
                     }
                  }
               } else {
                  this.bqfvlqurywlitunwgor.remove(this.bhxonetwzbvabwnfmmr.bjocqhmzcwsqnsilaua);
                  this.bhxonetwzbvabwnfmmr = null;
               }
            }
         }
      }
   }

   private void bssmaxbydtuitdoydhg() {
      HashSet var1 = new HashSet();

      for (long var4 : bxwlybysczeylusiyzo.botfyukitwjxupepajb(this.bsyfbbcmziiejvzepzp)) {
         if (this.bibtpzeosqcslbgzcnv(var4)) {
            var1.add(var4);
         }
      }

      this.bqfvlqurywlitunwgor.keySet().removeIf(var1x -> !var1.contains(var1x));
      this.bdfuoixnjrzlubaeajt.keySet().removeIf(var1x -> !var1.contains(var1x));
      this.bdmhciciybhjloemzdt.keySet().removeIf(var1x -> !var1.contains(var1x));
      this.brjqoebddddbafpifyo.removeIf(var1x -> !var1.contains(var1x));
      this.btxrwnbyylvpdgyaecq.retainAll(var1);
      if (this.bcgbivjzewubgeqnshg != null && !var1.contains(this.bcgbivjzewubgeqnshg.bwxzvxrvwmfdiaurwrb)) {
         this.bcgbivjzewubgeqnshg = null;
      }

      this.bjputxutfzubbptopgw.removeIf(var1x -> !var1.contains(var1x));
      if (this.bhxonetwzbvabwnfmmr != null && !var1.contains(this.bhxonetwzbvabwnfmmr.bjocqhmzcwsqnsilaua)) {
         this.bhxonetwzbvabwnfmmr = null;
      }

      HashSet var6 = new HashSet(var1);
      var6.removeAll(this.bdoimnegvehmnrcvubd);
      this.bsxubcxqdnuuobulofm(var6);
      this.bvvjsfohvxmiundfxqx(var6);
      this.bdoimnegvehmnrcvubd = var1;
   }

   private void bvvjsfohvxmiundfxqx(Set<Long> var1) {
      ArrayList var2 = new ArrayList(var1);
      var2.sort(Comparator.comparingLong(this::bdibcdiylgblhqvgqrd));
      this.bjputxutfzubbptopgw.addAll(var2);
   }

   private void bsxubcxqdnuuobulofm(Set<Long> var1) {
      ArrayList var2 = new ArrayList(var1);
      var2.sort(Comparator.comparingLong(this::bdibcdiylgblhqvgqrd).reversed());

      for (long var4 : var2) {
         if (this.btxrwnbyylvpdgyaecq.add(var4)) {
            this.brjqoebddddbafpifyo.addFirst(var4);
         }
      }
   }

   private void baujssbvnzajnkdgfwt(long var1) {
      int var3 = buphptjzjlldxmodtra.buugagngkenshvqmngx(var1);
      int var4 = buphptjzjlldxmodtra.bngkmnybykltjerwmep(var1);
      HashSet var5 = new HashSet();

      for (int var6 = -1; var6 <= 1; var6++) {
         for (int var7 = -1; var7 <= 1; var7++) {
            long var8 = buphptjzjlldxmodtra.bhchzcpptyvoksmewkr(var3 + var6, var4 + var7);
            this.bqfvlqurywlitunwgor.remove(var8);
            this.bdfuoixnjrzlubaeajt.remove(var8);
            this.bdmhciciybhjloemzdt.remove(var8);
            if (this.bhxonetwzbvabwnfmmr != null && this.bhxonetwzbvabwnfmmr.bjocqhmzcwsqnsilaua == var8) {
               if (this.bxhalziuoxdqhqptgba(var8) == this.bhxonetwzbvabwnfmmr.bbohkzcqfmeslddlvbb) {
                  this.bhxonetwzbvabwnfmmr = new com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bkctflqpmnptkckehdv(
                     var8, this.bhxonetwzbvabwnfmmr.bbohkzcqfmeslddlvbb
                  );
                  this.bhxonetwzbvabwnfmmr.biihnvrfmjktwefywng = true;
               } else {
                  this.bhxonetwzbvabwnfmmr = null;
               }
            }

            if (this.bcgbivjzewubgeqnshg != null && this.bcgbivjzewubgeqnshg.bwxzvxrvwmfdiaurwrb == var8) {
               this.bcgbivjzewubgeqnshg = null;
               this.btxrwnbyylvpdgyaecq.remove(var8);
            }

            if (this.bibtpzeosqcslbgzcnv(var8) && this.bxhalziuoxdqhqptgba(var8) != null) {
               var5.add(var8);
            }
         }
      }

      this.bjputxutfzubbptopgw.removeIf(var5::contains);
      ArrayList var10 = new ArrayList(var5);
      var10.sort(Comparator.comparingLong(this::bdibcdiylgblhqvgqrd).reversed());

      for (long var12 : var10) {
         this.bjputxutfzubbptopgw.addFirst(var12);
      }

      this.brjqoebddddbafpifyo.removeIf(var5::contains);
      this.btxrwnbyylvpdgyaecq.removeAll(var5);
      this.bsxubcxqdnuuobulofm(var5);
   }

   private void bkctflqpmnptkckehdv(bgjteigzdwujuwlzuto var1) {
      if (this.bgqylemzaespsvrxiae || this.bjrxjnlsqckgssmhaft) {
         int var2 = 32;
         long var3 = System.nanoTime() + 2000000L;

         while (var2-- > 0 && var1.byviptctimltojxntnq() >= 128) {
            if (System.nanoTime() > var3) {
               return;
            }

            if (this.bcgbivjzewubgeqnshg == null) {
               Long var5 = (Long)this.brjqoebddddbafpifyo.pollFirst();
               if (var5 == null) {
                  return;
               }

               this.btxrwnbyylvpdgyaecq.remove(var5);
               class_2818 var6 = this.bxhalziuoxdqhqptgba(var5);
               if (var6 == null || !this.bibtpzeosqcslbgzcnv(var5)) {
                  continue;
               }

               this.bcgbivjzewubgeqnshg = new com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bvvjsfohvxmiundfxqx(var5, var6);
            }

            com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bvvjsfohvxmiundfxqx var10 = this.bcgbivjzewubgeqnshg;
            if (this.bibtpzeosqcslbgzcnv(var10.bwxzvxrvwmfdiaurwrb) && this.bxhalziuoxdqhqptgba(var10.bwxzvxrvwmfdiaurwrb) == var10.brdibtefxgzhknsourh) {
               for (com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.brtrqdjaojhkiehriqq var11 = new com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.brtrqdjaojhkiehriqq(
                     var1, var10.bwxzvxrvwmfdiaurwrb, var10.brdibtefxgzhknsourh, var10.bdhyapixxrylynpzgll
                  );
                  var10.bdkcyvtfndylczspiqg < var10.bqjrfmgjglhvepogjkf.size();
                  var10.bdkcyvtfndylczspiqg++
               ) {
                  if (var1.byviptctimltojxntnq() < 128) {
                     this.bkctflqpmnptkckehdv(var10);
                     return;
                  }

                  class_2338 var7 = (class_2338)var10.bqjrfmgjglhvepogjkf.get(var10.bdkcyvtfndylczspiqg);
                  class_2680 var8 = var11.bygcbzhhqfasvdhrspw(var7);
                  bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw var9 = var8 == null ? null : this.btaomodwytqnozbssan(var8);
                  if (var9 != null
                     && (
                        var9.kind() == bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.NATURAL_LOOT
                           || var11.brdmrfeixepxqautxdi(var7.method_10263(), var7.method_10264(), var7.method_10260())
                     )) {
                     if (var1.exhausted()) {
                        this.bkctflqpmnptkckehdv(var10);
                        return;
                     }

                     var10.bxiiepltabivxqusiqo.bkctflqpmnptkckehdv(var9, var7.method_10263(), var7.method_10264(), var7.method_10260());
                  }

                  if (var1.exhausted()) {
                     this.bkctflqpmnptkckehdv(var10);
                     return;
                  }
               }

               this.bdmhciciybhjloemzdt.put(var10.bwxzvxrvwmfdiaurwrb, var10.bxiiepltabivxqusiqo);
               this.bkctflqpmnptkckehdv(var10);
               this.bcgbivjzewubgeqnshg = null;
            } else {
               this.bcgbivjzewubgeqnshg = null;
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bvvjsfohvxmiundfxqx var1) {
      bqfdzjdbqrgtldncdbv.benumylyzzmtucdkghr var2 = var1.bxiiepltabivxqusiqo
         .bkctflqpmnptkckehdv(this.bmtjcmxztboapohlvow, this.byvmobzvrnkqnxeuqgx, this.bculhtyohsmgsaziwqi);
      if (var2.bounds() == null) {
         this.bdfuoixnjrzlubaeajt.remove(var1.bwxzvxrvwmfdiaurwrb);
      } else {
         this.bdfuoixnjrzlubaeajt
            .put(
               var1.bwxzvxrvwmfdiaurwrb,
               new com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw(
                  var1.brdibtefxgzhknsourh,
                  new bjqyaidicnmfcmgbrib.bvvjsfohvxmiundfxqx(null, var2.bounds()),
                  new com.bulletclient.client.util.brdmrfeixepxqautxdi().byxblxuzurqlocfijtg().result(this.bmtjcmxztboapohlvow),
                  var2.points(),
                  new bfxgrfjpqthfzwfmwxj().btaomodwytqnozbssan(this.bmtjcmxztboapohlvow, false),
                  var2.reasons(),
                  bzabxccfmtvhlygaguo.bsxubcxqdnuuobulofm.EMPTY,
                  Map.of()
               )
            );
         if (var1.bdkcyvtfndylczspiqg >= var1.bqjrfmgjglhvepogjkf.size()) {
            this.bkctflqpmnptkckehdv(var2, var1.bwxzvxrvwmfdiaurwrb, true);
         }
      }
   }

   private void bkctflqpmnptkckehdv(bqfdzjdbqrgtldncdbv.benumylyzzmtucdkghr var1, long var2, boolean var4) {
      if (var1.bounds() != null && var1.points() >= this.bhqbssakrosjmawgvga) {
         int var5 = (Integer)var1.reasons().getOrDefault("Chests", 0)
            + (Integer)var1.reasons().getOrDefault("Barrels", 0)
            + (Integer)var1.reasons().getOrDefault("Shulker boxes", 0);
         boolean var6 = var5 > 0
            && var1.reasons().keySet().stream().allMatch(var0 -> var0.equals("Chests") || var0.equals("Barrels") || var0.equals("Shulker boxes"));
         String var7 = "Heuristic buried activity: "
            + (String)var1.reasons()
               .entrySet()
               .stream()
               .sorted(Entry.comparingByKey())
               .map(var0 -> (String)var0.getKey() + "=" + var0.getValue())
               .collect(Collectors.joining(", "));
         this.bkctflqpmnptkckehdv(
            var6
               ? com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.STASH
               : com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.BASE,
            var1.bounds(),
            var6 ? var5 : var1.reasons().values().stream().mapToInt(Integer::intValue).sum(),
            var7,
            var2,
            var4
         );
      }
   }

   private void bzpgksvhbquotikblym() {
      if (com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.bzczwtgioeqvyxrgpkr()) {
         ArrayList var1 = new ArrayList(this.bdfuoixnjrzlubaeajt.entrySet());
         var1.addAll(this.bqfvlqurywlitunwgor.entrySet());
         if (var1.isEmpty()) {
            this.buinfmhiewutypdxdrf = 0;
         } else {
            for (int var2 = 0; var2 < Math.min(4, var1.size()); var2++) {
               if (this.buinfmhiewutypdxdrf >= var1.size()) {
                  this.buinfmhiewutypdxdrf = 0;
               }

               Entry var3 = (Entry)var1.get(this.buinfmhiewutypdxdrf++);
               com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw var4 = (com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw)var3.getValue();
               if (this.bibtpzeosqcslbgzcnv((Long)var3.getKey()) && this.bxhalziuoxdqhqptgba((Long)var3.getKey()) == var4.chunk) {
                  if (var4.result.structures() != null) {
                     this.bkctflqpmnptkckehdv(
                        new bqfdzjdbqrgtldncdbv.benumylyzzmtucdkghr(var4.result.structures(), var4.points, var4.crafted), (Long)var3.getKey(), false
                     );
                  }

                  if (var4.result.geode() != null) {
                     this.bkctflqpmnptkckehdv(
                        com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr.AMETHYST,
                        var4.result.geode(),
                        1,
                        "Heuristic grown-amethyst evidence in received underground terrain",
                        (Long)var3.getKey(),
                        false
                     );
                  }
               }
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(
      com.bulletclient.client.util.exploration.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var1,
      bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv var2,
      int var3,
      String var4,
      long var5,
      boolean var7
   ) {
      if (var7) {
         bpsbszsfilaibrjmqxe.benumylyzzmtucdkghr var8 = switch (var1) {
            case BASE -> bpsbszsfilaibrjmqxe.benumylyzzmtucdkghr.BASE;
            case STASH -> bpsbszsfilaibrjmqxe.benumylyzzmtucdkghr.STASH;
            case AMETHYST -> bpsbszsfilaibrjmqxe.benumylyzzmtucdkghr.AMETHYST;
            default -> null;
         };
         this.bvgaygiusmrfuvpgpuz.bkctflqpmnptkckehdv(var8, var5, this.bfrugnukmsjewbzvphg(), btomtpssbdfyhbqqxih());
      }

      if (com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.bzczwtgioeqvyxrgpkr()
         && this.bnqlevxlyuxyktugsji == com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.buadwjxovchybftqykm()) {
         com.bulletclient.client.util.exploration.bvvjsfohvxmiundfxqx.bkctflqpmnptkckehdv(
            var1,
            var2.minX() + (var2.maxX() - var2.minX()) / 2,
            var2.minY() + (var2.maxY() - var2.minY()) / 2,
            var2.minZ() + (var2.maxZ() - var2.minZ()) / 2,
            Math.max(1, var3),
            var4
         );
      }
   }

   private boolean bfrugnukmsjewbzvphg() {
      return "Chat Summary".equals(this.bjcdsjtcxjeexyoiusc.bftnhtyrririhlmzfns());
   }

   private static long btomtpssbdfyhbqqxih() {
      return System.nanoTime() / 1000000L;
   }

   private void bkmmzepuxmyrrxkhvvj() {
      bpsbszsfilaibrjmqxe.bfxqezogxjgsojjjzvw var1 = this.bvgaygiusmrfuvpgpuz
         .bkctflqpmnptkckehdv(
            this.bfrugnukmsjewbzvphg(),
            btomtpssbdfyhbqqxih(),
            var1x -> this.bkctflqpmnptkckehdv(
                  (com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw)this.bdfuoixnjrzlubaeajt.get(var1x.sourceChunk()),
                  var1x
               )
               || this.bkctflqpmnptkckehdv(
                  (com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw)this.bqfvlqurywlitunwgor.get(var1x.sourceChunk()),
                  var1x
               )
         );
      if (var1 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         ArrayList var2 = new ArrayList();

         for (Entry var4 : var1.counts().entrySet()) {
            String var5 = switch ((bpsbszsfilaibrjmqxe.benumylyzzmtucdkghr)var4.getKey()) {
               case BASE -> "activity";
               case STASH -> "storage";
               case AMETHYST -> "amethyst";
            };
            var2.add(var4.getValue() + " " + var5);
         }

         this.bxlmatrogqhhngijwkl
            .field_1705
            .method_1743()
            .method_1812(class_2561.method_43470("[BaseFinder] New candidate observations: " + String.join(", ", var2) + ". Details in the map."));
      }
   }

   private boolean bkctflqpmnptkckehdv(
      com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw var1, bpsbszsfilaibrjmqxe.bkctflqpmnptkckehdv var2
   ) {
      if (var1 == null || !this.bibtpzeosqcslbgzcnv(var2.sourceChunk()) || this.bxhalziuoxdqhqptgba(var2.sourceChunk()) != var1.chunk) {
         return false;
      } else if (var2.kind() == bpsbszsfilaibrjmqxe.benumylyzzmtucdkghr.AMETHYST) {
         return var1.result.geode() != null;
      } else if (var1.result.structures() != null && var1.points >= this.bhqbssakrosjmawgvga) {
         boolean var3 = !var1.crafted.isEmpty()
            && var1.crafted.keySet().stream().allMatch(var0 -> var0.equals("Chests") || var0.equals("Barrels") || var0.equals("Shulker boxes"));
         return var2.kind() == bpsbszsfilaibrjmqxe.benumylyzzmtucdkghr.STASH == var3;
      } else {
         return false;
      }
   }

   private long bdibcdiylgblhqvgqrd(long var1) {
      long var3 = (long)buphptjzjlldxmodtra.buugagngkenshvqmngx(var1) - this.brsscgfakuaavfclqov;
      long var5 = (long)buphptjzjlldxmodtra.bngkmnybykltjerwmep(var1) - this.bbredfhjblzrdtccetv;
      return var3 * var3 + var5 * var5;
   }

   private boolean bibtpzeosqcslbgzcnv(long var1) {
      return bjqyaidicnmfcmgbrib.bvgzgwrclrwtmyyzdmz(
         buphptjzjlldxmodtra.buugagngkenshvqmngx(var1),
         buphptjzjlldxmodtra.bngkmnybykltjerwmep(var1),
         this.brsscgfakuaavfclqov,
         this.bbredfhjblzrdtccetv,
         this.bokbsutehimtthhlrvg
      );
   }

   private class_2818 bxhalziuoxdqhqptgba(long var1) {
      return this.bsyfbbcmziiejvzepzp
         .method_2935()
         .method_2857(buphptjzjlldxmodtra.buugagngkenshvqmngx(var1), buphptjzjlldxmodtra.bngkmnybykltjerwmep(var1), class_2806.field_12803, false);
   }

   private boolean bobwzwehhhdsnmvhjhg(class_2680 var1) {
      return this.bqvxkuoibrflowsfmwa && var1.method_27852(class_2246.field_27160) || this.btaomodwytqnozbssan(var1) != null;
   }

   private bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw btaomodwytqnozbssan(class_2680 var1) {
      bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw var2 = bqfdzjdbqrgtldncdbv.bzujzkwqutjsgvveokp(var1);
      if (var2 == null) {
         return null;
      } else {
         return switch (var2.kind()) {
            case FARM, CROP -> this.bolfwjtdyxwxmpgfknu ? var2 : null;
            case CHEST -> this.bjrxjnlsqckgssmhaft && this.bkgtbxkkpsinsstqtzz ? var2 : null;
            case BARREL -> this.bjrxjnlsqckgssmhaft && this.bryjeveoowkuwqjhxzr ? var2 : null;
            case SHULKER -> this.bjrxjnlsqckgssmhaft && this.btcetvyunlgeqhwfija ? var2 : null;
            case NATURAL_LOOT -> this.bjrxjnlsqckgssmhaft ? var2 : null;
            default -> this.bgqylemzaespsvrxiae ? var2 : null;
         };
      }
   }

   private static boolean bowcxqfcmiqxuqqpbbc(class_2680 var0) {
      return var0.method_27852(class_2246.field_10260) || var0.method_27852(class_2246.field_47336) || var0.method_27852(class_2246.field_48851);
   }

   private static boolean befdkyxdvwlsgqbwruu(class_2680 var0) {
      return var0.method_26164(class_3481.field_25806)
         || var0.method_26164(class_3481.field_25807)
         || var0.method_26164(class_3481.field_29822)
         || var0.method_26164(class_3481.field_15466)
         || var0.method_27852(class_2246.field_10340)
         || var0.method_27852(class_2246.field_28888)
         || var0.method_27852(class_2246.field_27165)
         || var0.method_27852(class_2246.field_10255)
         || var0.method_27852(class_2246.field_10219)
         || var0.method_27852(class_2246.field_10566)
         || var0.method_27852(class_2246.field_10460)
         || var0.method_27852(class_2246.field_9979)
         || var0.method_27852(class_2246.field_10344)
         || var0.method_27852(class_2246.field_28049)
         || var0.method_27852(class_2246.field_10515)
         || var0.method_27852(class_2246.field_22091)
         || var0.method_27852(class_2246.field_23869)
         || var0.method_27852(class_2246.field_10471);
   }

   private void benumylyzzmtucdkghr(bgjteigzdwujuwlzuto var1) {
      if (!this.budeagbykcetyjcvibf) {
         this.bbmaytzvrykjcjrprzj.clear();
      } else {
         List var2 = this.bsyfbbcmziiejvzepzp.method_18456();
         HashSet var3 = new HashSet();

         for (class_742 var5 : var2) {
            if (var5 != this.bxlmatrogqhhngijwkl.field_1724 && var5.method_5805() && !var5.method_7325() && !var5.method_31481()) {
               var3.add(var5.method_5667());
            }
         }

         this.bbmaytzvrykjcjrprzj
            .entrySet()
            .removeIf(
               var2x -> !var3.contains(var2x.getKey())
                  || this.boqvqhkjuydforzprlp - ((com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw)var2x.getValue()).tick
                     > 20L
            );
         int var13 = 0;
         int var14 = 0;

         while (!var2.isEmpty() && var14 < var2.size() && var13 < 12 && var1.byviptctimltojxntnq() >= 4400) {
            class_742 var6 = (class_742)var2.get(Math.floorMod(this.biyewicbisfqnqbxuko++, var2.size()));
            var14++;
            if (var3.contains(var6.method_5667())) {
               var13++;
               class_2338 var7 = var6.method_24515();
               long var8 = buphptjzjlldxmodtra.bhchzcpptyvoksmewkr(var7.method_10263() >> 4, var7.method_10260() >> 4);
               class_2818 var10 = this.bxhalziuoxdqhqptgba(var8);
               com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.brtrqdjaojhkiehriqq var11 = new com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.brtrqdjaojhkiehriqq(
                  var1, var8, var10, new HashMap()
               );
               int var12 = (int)Math.ceil(var6.method_5829().field_1325);
               if (var10 != null
                  && this.bibtpzeosqcslbgzcnv(var8)
                  && var11.brdmrfeixepxqautxdi(var7.method_10263(), var12, var7.method_10260())
                  && !var1.exhausted()) {
                  this.bbmaytzvrykjcjrprzj
                     .put(
                        var6.method_5667(),
                        new com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw(
                           var6, var10, var7.method_10062(), this.boqvqhkjuydforzprlp
                        )
                     );
               } else {
                  this.bbmaytzvrykjcjrprzj.remove(var6.method_5667());
               }
            }
         }
      }
   }

   private ArrayList<com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr> brsjzngeujcouooegos() {
      HashMap var1 = new HashMap();
      this.bbmaytzvrykjcjrprzj
         .values()
         .forEach(
            var2x -> {
               long var3x = buphptjzjlldxmodtra.bhchzcpptyvoksmewkr(var2x.checked.method_10263() >> 4, var2x.checked.method_10260() >> 4);
               if (this.budeagbykcetyjcvibf
                  && var2x.valid(this.boqvqhkjuydforzprlp)
                  && this.bibtpzeosqcslbgzcnv(var3x)
                  && this.bxhalziuoxdqhqptgba(var3x) == var2x.chunk) {
                  ((List)var1.computeIfAbsent(var3x, var0 -> new ArrayList())).add(var2x);
               }
            }
         );
      HashSet var2 = new HashSet(this.bqfvlqurywlitunwgor.keySet());
      var2.addAll(this.bdfuoixnjrzlubaeajt.keySet());
      var2.addAll(var1.keySet());
      ArrayList var3 = new ArrayList();

      for (long var5 : var2) {
         if (this.bibtpzeosqcslbgzcnv(var5)) {
            com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw var7 = (com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw)this.bqfvlqurywlitunwgor
               .get(var5);
            com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw var8 = (com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw)this.bdfuoixnjrzlubaeajt
               .get(var5);
            if (var8 != null && (var7 == null || var8.points > var7.points)) {
               var7 = var8;
            }

            if (var7 != null && this.bxhalziuoxdqhqptgba(var5) != var7.chunk) {
               var7 = null;
            }

            List var9 = (List)var1.getOrDefault(var5, List.of());
            if ((var7 != null || !var9.isEmpty()) && (!var9.isEmpty() || bkctflqpmnptkckehdv(var7))) {
               int var10 = var7 != null && !bkctflqpmnptkckehdv(var7) && !var9.isEmpty()
                  ? Math.min(
                     12, var7.weak.values().stream().mapToInt(Integer::intValue).sum() + var7.crafted.values().stream().mapToInt(Integer::intValue).sum()
                  )
                  : 0;
               int var11 = Math.min(100, (var7 == null ? 0 : var7.points) + var10 + (var9.isEmpty() ? 0 : 60 + Math.min(15, (var9.size() - 1) * 5)));
               if (var11 >= this.bhqbssakrosjmawgvga) {
                  bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv var12;
                  if (!var9.isEmpty()) {
                     class_2338 var13 = ((com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw)var9.getFirst()).checked;
                     var12 = new bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv(
                        var13.method_10263(),
                        var13.method_10264(),
                        var13.method_10260(),
                        var13.method_10263() + 1,
                        var13.method_10264() + 2,
                        var13.method_10260() + 1
                     );
                  } else {
                     var12 = bvvjsfohvxmiundfxqx(var7);
                  }

                  var3.add(
                     new com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr(var5, var7, List.copyOf(var9), var12, var11)
                  );
               }
            }
         }
      }

      var3.sort(
         Comparator.comparingInt(com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr::points)
            .reversed()
            .thenComparingDouble(var0 -> bkctflqpmnptkckehdv(var0).method_1022(bgcwxjkavapwgrndxbe.bmhjhibygxraoufyqjg()))
            .thenComparingLong(com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr::key)
      );
      return var3;
   }

   private static class_243 bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var0) {
      return new class_243(
         var0.anchor.minX() * 0.5 + var0.anchor.maxX() * 0.5,
         var0.anchor.minY() * 0.5 + var0.anchor.maxY() * 0.5,
         var0.anchor.minZ() * 0.5 + var0.anchor.maxZ() * 0.5
      );
   }

   private static boolean bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw var0) {
      return var0 != null
         && (var0.result.geode() != null || var0.result.structures() != null || var0.additional.bounds() != null || !var0.underground.features().isEmpty());
   }

   private com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr bowcxqfcmiqxuqqpbbc(
      List<com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr> var1
   ) {
      class_4184 var2 = this.bxlmatrogqhhngijwkl.field_1773.method_19418();
      class_243 var3 = class_243.method_1030(var2.method_19329(), var2.method_19330());
      com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var4 = null;
      double var5 = Double.POSITIVE_INFINITY;

      for (com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var8 : var1) {
         class_243 var9 = bkctflqpmnptkckehdv(var8).method_1020(var2.method_71156());
         double var10 = bskzrjfcvtzugwlbewp.bvvjsfohvxmiundfxqx(
            var9.field_1352, var9.field_1351, var9.field_1350, var3.field_1352, var3.field_1351, var3.field_1350
         );
         if (var10 < var5) {
            var5 = var10;
            var4 = var8;
         }
      }

      return var4;
   }

   private void bkctflqpmnptkckehdv(int var1, int var2, int var3, com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.brtrqdjaojhkiehriqq var4) {
      class_2338 var5 = new class_2338(var1, var2, var3);
      int[] var6 = com.bulletclient.client.util.bimobfjadcpavqmkrgb.bkctflqpmnptkckehdv(var5, var4::bygcbzhhqfasvdhrspw);

      for (int var10 : var6) {
         if (var10 < 0 && !var4.btpadjabqvyvoployzu.exhausted()) {
            this.bhxonetwzbvabwnfmmr.bqrvipgkivdmslzcxyi = true;
         }
      }

      this.bhxonetwzbvabwnfmmr.brwiuomasxawmluwhmc.bkctflqpmnptkckehdv(var1, var2, var3, var6);
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      if (this.bbnxurtveroiwteomzp()) {
         bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.bqvbnsvrnvdryfzlcgq.bmwcsftxhkayxvxszyk());
         bgcwxjkavapwgrndxbe.bztadlqujknlfqntywz(false);
         ArrayList var2 = this.brsjzngeujcouooegos();
         com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var3 = this.bowcxqfcmiqxuqqpbbc(var2);

         for (com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var5 : var2) {
            int var6 = benumylyzzmtucdkghr(var5);
            double var7 = buphptjzjlldxmodtra.buugagngkenshvqmngx(var5.key) * 16L;
            double var9 = buphptjzjlldxmodtra.bngkmnybykltjerwmep(var5.key) * 16L;
            double var11 = var5.anchor.minY() - 0.12;
            class_238 var13 = new class_238(var7, var11, var9, var7 + 16.0, var11 + 0.03, var9 + 16.0);
            if (bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var13)) {
               bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                  var1.matrices(), (class_4598)var1.consumers(), var13, (var5 == var3 ? -536870912 : Integer.MIN_VALUE) | var6, var5 == var3 ? 1.7F : 1.0F
               );
            }

            this.bkctflqpmnptkckehdv(var1, bkctflqpmnptkckehdv(var5), var6, var5 == var3);

            for (com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw var15 : var5.players) {
               class_238 var16 = var15.player.method_5829();
               if (bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var16)) {
                  bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var1.matrices(), (class_4598)var1.consumers(), var16, -1061623701, 1.3F);
               }
            }

            if (this.bouayzisnyvfxyhvwss.bmwcsftxhkayxvxszyk() && var5.terrain != null) {
               com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw var17 = var5.terrain;
               this.bkctflqpmnptkckehdv(var1, var17.result.geode(), 12159477);
               this.bkctflqpmnptkckehdv(var1, var17.result.structures(), 16760169);
               this.bkctflqpmnptkckehdv(var1, var17.additional.bounds(), 12159477);

               for (bfxgrfjpqthfzwfmwxj.bfxqezogxjgsojjjzvw var19 : var17.underground.features()) {
                  this.bkctflqpmnptkckehdv(var1, var19.bounds(), var19.kind() == bfxgrfjpqthfzwfmwxj.bvvjsfohvxmiundfxqx.STASH ? 16760169 : 7981276);
               }
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(WorldRenderContext var1, class_243 var2, int var3, boolean var4) {
      double var5 = Math.max(0.05, var2.method_1022(bgcwxjkavapwgrndxbe.bmhjhibygxraoufyqjg()) * 0.006) * (var4 ? 1.35 : 1.0);
      if (bgcwxjkavapwgrndxbe.brtrqdjaojhkiehriqq(var2, var5)) {
         Quaternionf var7 = this.bxlmatrogqhhngijwkl.field_1773.method_19418().method_23767();
         Vector3f var8 = new Vector3f(1.0F, 0.0F, 0.0F).rotate(var7);
         Vector3f var9 = new Vector3f(0.0F, 1.0F, 0.0F).rotate(var7);
         class_243 var10 = new class_243(var8.x(), var8.y(), var8.z()).method_1021(var5);
         class_243 var11 = new class_243(var9.x(), var9.y(), var9.z()).method_1021(var5);
         int var12 = -301989888 | var3;
         bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
            var1.matrices(), (class_4598)var1.consumers(), List.of(var2.method_1020(var10), var2.method_1019(var10)), var12, 2.0F
         );
         bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
            var1.matrices(), (class_4598)var1.consumers(), List.of(var2.method_1020(var11), var2.method_1019(var11)), var12, 2.0F
         );
      }
   }

   private static int benumylyzzmtucdkghr(com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var0) {
      if (!var0.players.isEmpty()) {
         return 12118123;
      } else if (var0.terrain.result.geode() == null && var0.terrain.additional.bounds() == null) {
         return var0.terrain.underground.features().isEmpty() ? 16760169 : 7981276;
      } else {
         return 12159477;
      }
   }

   private void bkctflqpmnptkckehdv(WorldRenderContext var1, bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv var2, int var3) {
      if (var2 != null) {
         class_238 var4 = new class_238(var2.minX(), var2.minY(), var2.minZ(), var2.maxX(), var2.maxY(), var2.maxZ());
         if (bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var4)) {
            bgcwxjkavapwgrndxbe.benumylyzzmtucdkghr(var1.matrices(), (class_4598)var1.consumers(), var4, 536870912 | var3);
            bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var1.matrices(), (class_4598)var1.consumers(), var4, -654311424 | var3, 1.5F);
         }
      }
   }

   @Override
   public void benumylyzzmtucdkghr(class_332 var1, class_9779 var2) {
      this.buflvxtlvkryefwsxjt.clear();
      this.bkpjdfxuafmbqjbjshb = 0L;
      if (this.bbnxurtveroiwteomzp() && this.bxlmatrogqhhngijwkl.field_1772 != null) {
         this.bkpjdfxuafmbqjbjshb = System.nanoTime();
         ArrayList var3 = this.brsjzngeujcouooegos();
         if (this.bgdfshwptnqqnihgfdq.bmwcsftxhkayxvxszyk()) {
            this.bkctflqpmnptkckehdv(var1, var3);
         }

         com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var4 = this.bdlmrtohfskihqcgtrf.bmwcsftxhkayxvxszyk()
               && !bpcylktsnloejmpukwm.bxwbeinnouzmmqpryqu()
            ? this.bowcxqfcmiqxuqqpbbc(var3)
            : null;
         if (var4 != null) {
            this.bkctflqpmnptkckehdv(var1, var4);
         }
      }
   }

   public static List<byujcccqxqocacdifvs.benumylyzzmtucdkghr> bscnexyoapxnwhjtcif() {
      com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm var0 = burlmvmvcispwkncpta;
      long var1 = System.nanoTime();
      return var0 != null
            && var0.blnkycjhotsdbmeggss()
            && var0.bxlmatrogqhhngijwkl.field_1687 == var0.bsyfbbcmziiejvzepzp
            && var0.bxlmatrogqhhngijwkl.field_1724 == var0.bxstkybfvwfkymbjzcv
            && var0.bxlmatrogqhhngijwkl.method_1562() == var0.bpfdysrlgmrpdcgzcvo
            && var1 >= var0.bkpjdfxuafmbqjbjshb
            && var1 - var0.bkpjdfxuafmbqjbjshb <= 500000000L
         ? List.copyOf(var0.buflvxtlvkryefwsxjt)
         : List.of();
   }

   private void bkctflqpmnptkckehdv(double var1, double var3, double var5, double var7, double var9) {
      byujcccqxqocacdifvs.benumylyzzmtucdkghr var11 = byujcccqxqocacdifvs.bkctflqpmnptkckehdv(
         var1, var3, var5, var7, var9 * this.bxlmatrogqhhngijwkl.method_22683().method_4495(), 2
      );
      if (var11 != null) {
         this.buflvxtlvkryefwsxjt.add(var11);
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, ArrayList<com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr> var2) {
      int var3 = Math.min(this.bbsnthpmqwuiktwqvpc.bgchnprwtirmjdwzuhn(), var2.size());
      int[] var4 = new int[var3];
      Arrays.fill(var4, 9 * 3 + 8);
      boaaprbgylwfknkioeb.bkctflqpmnptkckehdv var5 = com.bulletclient.client.util.boaaprbgylwfknkioeb.bkctflqpmnptkckehdv(
         this.bxlmatrogqhhngijwkl.method_22683().method_4489(),
         this.bxlmatrogqhhngijwkl.method_22683().method_4506(),
         this.bxlmatrogqhhngijwkl.method_22683().method_4495(),
         this.beuatzzzgreqruhznpk.bhjfvyxsgudcgswdbor(),
         9,
         this.bbsnthpmqwuiktwqvpc.bgchnprwtirmjdwzuhn(),
         var4
      );
      if (var5 != null) {
         int var6 = var5.x();
         int var7 = var5.y();
         int var8 = var5.width();
         int var9 = var5.height();
         this.bkctflqpmnptkckehdv(var6, var7, var8, var9, var5.scale());
         var1.method_51448().pushMatrix();
         var1.method_51448().scale(var5.scale(), var5.scale());
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var6, var7, var8, var9, 3, -1173352428);
         bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var6 + 4, var7 + 4, 2, 9, bxlrbwggitbjmynjyzm.accent());
         bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var1, this.bxlmatrogqhhngijwkl.field_1772, "BaseFinder", var6 + 10, var7 + 4, bxlrbwggitbjmynjyzm.accent());
         bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
            var1, this.bxlmatrogqhhngijwkl.field_1772, var2.size() + " nearby", var6 + var8 - 6, var7 + 4, bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify
         );
         int var10 = var7 + var5.header();

         for (int var11 = 0; var11 < var5.rows(); var11++) {
            com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var12 = (com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr)var2.get(
               var11
            );
            this.bkctflqpmnptkckehdv(var1, var11 + 1 + "  " + bvvjsfohvxmiundfxqx(var12), var6 + 6, var10, 0xFF000000 | benumylyzzmtucdkghr(var12), var8 - 55);
            bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
               var1, this.bxlmatrogqhhngijwkl.field_1772, var12.points + " pts", var6 + var8 - 6, var10, bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify
            );
            this.bkctflqpmnptkckehdv(
               var1,
               this.bfxqezogxjgsojjjzvw(var12)
                  + " | Y "
                  + var12.anchor.minY()
                  + " | "
                  + (var12.points >= 60 ? "High" : (var12.points >= 30 ? "Medium" : "Low"))
                  + " clues",
               var6 + 6,
               var10 + 9 + 1,
               bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify,
               var8 - 12
            );
            this.bkctflqpmnptkckehdv(
               var1, String.join(" / ", bsxubcxqdnuuobulofm(var12)), var6 + 6, var10 + 9 * 2 + 2, bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify, var8 - 12
            );
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(var1, var6 + 6, var10 + var4[var11] - 3, var8 - 12, 1, -13355972);
            bdluwaykotlusfilabl.bsxubcxqdnuuobulofm(
               var1, var6 + 6, var10 + var4[var11] - 3, Math.round((var8 - 12) * var12.points / 100.0F), 1, 0xFF000000 | benumylyzzmtucdkghr(var12)
            );
            var10 += var4[var11];
         }

         this.bkctflqpmnptkckehdv(
            var1,
            var2.isEmpty() ? "Scanning underground..." : "Aim at a dot for reasons / " + var5.rows() + " shown",
            var6 + 6,
            var7 + var9 - 9 - 3,
            bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify,
            var8 - 12
         );
         var1.method_51448().popMatrix();
      }
   }

   private String bfxqezogxjgsojjjzvw(com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var1) {
      class_243 var2 = bkctflqpmnptkckehdv(var1).method_1020(this.bxlmatrogqhhngijwkl.field_1724.method_73189());
      double var3 = Math.toDegrees(Math.atan2(var2.field_1352, -var2.field_1350));
      String[] var5 = new String[]{"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
      int var6 = Math.floorMod((int)Math.round(var3 / 45.0), var5.length);
      return var5[var6] + " " + Math.round(Math.hypot(var2.field_1352, var2.field_1350)) + "m";
   }

   private void bkctflqpmnptkckehdv(class_332 var1, com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var2) {
      List var3 = bgwhwihbukxgcmfkmlw(var2);
      bcebykedvxwksxbvczp.bkctflqpmnptkckehdv var4 = bcebykedvxwksxbvczp.bkctflqpmnptkckehdv(
         this.bxlmatrogqhhngijwkl.method_22683().method_4489(),
         this.bxlmatrogqhhngijwkl.method_22683().method_4506(),
         this.bxlmatrogqhhngijwkl.method_22683().method_4495(),
         9,
         var3.size(),
         this.beuatzzzgreqruhznpk.bhjfvyxsgudcgswdbor()
      );
      if (var4 != null) {
         int var5 = var4.x();
         int var6 = var4.y();
         int var7 = var4.width();
         this.bkctflqpmnptkckehdv(var5, var6, var7, var4.height(), var4.scale());
         var1.method_51448().pushMatrix();
         var1.method_51448().scale(var4.scale(), var4.scale());
         bdluwaykotlusfilabl.benumylyzzmtucdkghr(var1, var5, var6, var7, var4.height(), 3, -552595436);
         this.bkctflqpmnptkckehdv(var1, bvvjsfohvxmiundfxqx(var2), var5 + 6, var6 + 5, 0xFF000000 | benumylyzzmtucdkghr(var2), var7 - 65);
         bdluwaykotlusfilabl.bgwhwihbukxgcmfkmlw(
            var1, this.bxlmatrogqhhngijwkl.field_1772, var2.points + " pts", var5 + var7 - 6, var6 + 5, bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify
         );
         this.bkctflqpmnptkckehdv(
            var1,
            "X " + var2.anchor.minX() + " / Y " + var2.anchor.minY() + " / Z " + var2.anchor.minZ(),
            var5 + 6,
            var6 + 6 + 9,
            bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify,
            var7 - 12
         );
         this.bkctflqpmnptkckehdv(
            var1,
            this.bfxqezogxjgsojjjzvw(var2)
               + " / chunk "
               + buphptjzjlldxmodtra.buugagngkenshvqmngx(var2.key)
               + ", "
               + buphptjzjlldxmodtra.bngkmnybykltjerwmep(var2.key),
            var5 + 6,
            var6 + 7 + 9 * 2,
            bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify,
            var7 - 12
         );
         int var8 = var6 + 11 + 9 * 3;

         for (String var10 : var3.stream().limit(24L).toList()) {
            this.bkctflqpmnptkckehdv(var1, "+ " + var10, var5 + 6, var8, bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify, var7 - 12);
            var8 += 9;
         }

         this.bkctflqpmnptkckehdv(
            var1, "Evidence score / base unconfirmed", var5 + 6, var6 + var4.height() - 9 - 3, bxlrbwggitbjmynjyzm.brahufqvhrvyjjxwify, var7 - 12
         );
         var1.method_51448().popMatrix();
      }
   }

   private static String bvvjsfohvxmiundfxqx(com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var0) {
      if (!var0.players.isEmpty()) {
         return "Live underground player";
      } else {
         return var0.terrain.additional.bounds() != null && var0.terrain.result.geode() == null ? "Underground growth" : benumylyzzmtucdkghr(var0.terrain);
      }
   }

   private static List<String> bsxubcxqdnuuobulofm(com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var0) {
      ArrayList var1 = new ArrayList();
      if (!var0.players.isEmpty()) {
         var1.add("players x" + var0.players.size());
      }

      if (var0.terrain != null) {
         if (var0.terrain.result.geode() != null) {
            var1.add("amethyst");
         }

         for (bfxgrfjpqthfzwfmwxj.bvvjsfohvxmiundfxqx var5 : bfxgrfjpqthfzwfmwxj.bvvjsfohvxmiundfxqx.values()) {
            if (var0.terrain.underground.features().stream().anyMatch(var1x -> var1x.kind() == var5)) {
               var1.add(var5.name().toLowerCase(Locale.ROOT));
            }
         }

         if (var0.terrain.additional.matureKelp() > 0) {
            var1.add("mature kelp");
         }

         for (bzabxccfmtvhlygaguo.benumylyzzmtucdkghr var9 : bzabxccfmtvhlygaguo.benumylyzzmtucdkghr.values()) {
            if (var0.terrain.additional.changes().containsKey(var9)) {
               var1.add(var9.name().toLowerCase(Locale.ROOT) + " growth");
            }
         }

         var1.addAll(var0.terrain.crafted.keySet().stream().sorted().toList());
         var1.addAll(var0.terrain.weak.keySet().stream().sorted().toList());
      }

      return List.copyOf(var1);
   }

   private static List<String> bgwhwihbukxgcmfkmlw(com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.benumylyzzmtucdkghr var0) {
      ArrayList var1 = new ArrayList();
      if (!var0.players.isEmpty()) {
         var1.add("Received players: " + var0.players.size());
         var1.add((String)var0.players.stream().map(var0x -> var0x.player.method_5477().getString()).sorted().limit(3L).collect(Collectors.joining(" / ")));
      }

      if (var0.terrain != null) {
         var1.addAll(bfxqezogxjgsojjjzvw(var0.terrain));
      }

      return List.copyOf(var1);
   }

   private void bkctflqpmnptkckehdv(class_332 var1, String var2, int var3, int var4, int var5, int var6) {
      String var7 = this.bxlmatrogqhhngijwkl.field_1772.method_1727(var2) <= var6
         ? var2
         : this.bxlmatrogqhhngijwkl.field_1772.method_27523(var2, Math.max(0, var6 - this.bxlmatrogqhhngijwkl.field_1772.method_1727("..."))) + "...";
      bdluwaykotlusfilabl.bfxqezogxjgsojjjzvw(var1, this.bxlmatrogqhhngijwkl.field_1772, var7, var3, var4, var5);
   }

   private static String benumylyzzmtucdkghr(com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw var0) {
      if (var0.crafted.containsKey("Shulker boxes")) {
         return "Shulker stash";
      } else if (var0.crafted.containsKey("Hoppers")) {
         return "Hopper collection";
      } else if (var0.crafted.keySet().stream().anyMatch(var0x -> var0x.contains("farm blocks"))) {
         return "Underground farm";
      } else if (!var0.crafted.containsKey("Chests") && !var0.crafted.containsKey("Barrels")) {
         return var0.result.geode() != null ? "Amethyst growth" : "Underground utilities";
      } else {
         return "Storage cluster";
      }
   }

   private static List<String> bfxqezogxjgsojjjzvw(com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw var0) {
      ArrayList var1 = new ArrayList();
      if (var0.result.geode() != null) {
         var1.add("Amethyst: " + var0.growth.grownFaces() + " mature / " + var0.growth.grownSources() + " sources");
      }

      for (bfxgrfjpqthfzwfmwxj.bvvjsfohvxmiundfxqx var5 : bfxgrfjpqthfzwfmwxj.bvvjsfohvxmiundfxqx.values()) {
         bfxgrfjpqthfzwfmwxj.bfxqezogxjgsojjjzvw var6 = null;
         int var7 = 0;
         int var8 = 0;
         int var9 = 0;
         int var10 = 0;

         for (bfxgrfjpqthfzwfmwxj.bfxqezogxjgsojjjzvw var12 : var0.underground.features()) {
            if (var12.kind() == var5) {
               var7++;
               var8 += var12.chests();
               var9 += var12.barrels();
               var10 += var12.shulkers();
               if (var6 == null || var12.length() > var6.length()) {
                  var6 = var12;
               }
            }
         }

         if (var6 != null) {
            if (var5 == bfxgrfjpqthfzwfmwxj.bvvjsfohvxmiundfxqx.STASH) {
               var1.add("Stash: " + var8 + " chests / " + var9 + " barrels / " + var10 + " shulkers");
            } else {
               int var18 = var6.axis() == 0 ? var6.bounds().maxZ() - var6.bounds().minZ() : var6.bounds().maxX() - var6.bounds().minX();
               var1.add(
                  (var5 == bfxgrfjpqthfzwfmwxj.bvvjsfohvxmiundfxqx.SHAFT ? "Shaft: " : "Tunnel: ")
                     + var18
                     + "x"
                     + (var5 == bfxgrfjpqthfzwfmwxj.bvvjsfohvxmiundfxqx.SHAFT ? var18 : 2)
                     + " / "
                     + var6.length()
                     + "m"
                     + (var7 > 1 ? " (" + var7 + ")" : "")
               );
            }
         }
      }

      if (var0.additional.matureKelp() > 0) {
         var1.add("Mature kelp tips: " + var0.additional.matureKelp());
      }

      for (bzabxccfmtvhlygaguo.benumylyzzmtucdkghr var16 : bzabxccfmtvhlygaguo.benumylyzzmtucdkghr.values()) {
         Integer var17 = (Integer)var0.additional.changes().get(var16);
         if (var17 != null) {
            var1.add("Observed " + var16.name().toLowerCase(Locale.ROOT) + " growth: " + var17);
         }
      }

      if (!var0.crafted.isEmpty()) {
         var0.crafted.entrySet().stream().sorted(Entry.comparingByKey()).forEach(var1x -> var1.add((String)var1x.getKey() + " x" + var1x.getValue()));
      }

      var0.weak
         .entrySet()
         .stream()
         .sorted(Entry.comparingByKey())
         .forEach(var1x -> var1.add((String)var1x.getKey() + " x" + var1x.getValue() + " (weak clue)"));
      return List.copyOf(var1);
   }

   private static bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv bvvjsfohvxmiundfxqx(
      com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw var0
   ) {
      if (var0.result.geode() != null) {
         return var0.result.geode();
      } else if (var0.result.structures() != null) {
         return var0.result.structures();
      } else {
         return var0.additional.bounds() != null
            ? var0.additional.bounds()
            : ((bfxgrfjpqthfzwfmwxj.bfxqezogxjgsojjjzvw)var0.underground.features().getFirst()).bounds();
      }
   }

   private double bkctflqpmnptkckehdv(com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw var1, class_2338 var2) {
      bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv var3 = bvvjsfohvxmiundfxqx(var1);
      double var4 = ((double)var3.minX() + var3.maxX()) * 0.5 - var2.method_10263();
      double var6 = ((double)var3.minZ() + var3.maxZ()) * 0.5 - var2.method_10260();
      return Math.sqrt(var4 * var4 + var6 * var6);
   }

   private record benumylyzzmtucdkghr(
      long key,
      com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bfxqezogxjgsojjjzvw terrain,
      List<com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bgwhwihbukxgcmfkmlw> players,
      bjqyaidicnmfcmgbrib.bkctflqpmnptkckehdv anchor,
      int points
   ) {
   }

   private record bfxqezogxjgsojjjzvw(
      class_2818 chunk,
      bjqyaidicnmfcmgbrib.bvvjsfohvxmiundfxqx result,
      com.bulletclient.client.util.brdmrfeixepxqautxdi.bkctflqpmnptkckehdv growth,
      int points,
      bfxgrfjpqthfzwfmwxj.bgwhwihbukxgcmfkmlw underground,
      Map<String, Integer> crafted,
      bzabxccfmtvhlygaguo.bsxubcxqdnuuobulofm additional,
      Map<String, Integer> weak
   ) {
   }

   private record bgwhwihbukxgcmfkmlw(class_742 player, class_2818 chunk, class_2338 checked, long tick) {
      boolean valid(long var1) {
         return this.player.method_5805()
            && !this.player.method_31481()
            && !this.player.method_7325()
            && this.player.method_24515().equals(this.checked)
            && var1 >= this.tick
            && var1 - this.tick <= 20L;
      }
   }

   private static final class bkctflqpmnptkckehdv {
      final long bjocqhmzcwsqnsilaua;
      final class_2818 bbohkzcqfmeslddlvbb;
      final bqfdzjdbqrgtldncdbv bkawydhhgeidawynlqn = new bqfdzjdbqrgtldncdbv();
      final com.bulletclient.client.util.brdmrfeixepxqautxdi brwiuomasxawmluwhmc = new com.bulletclient.client.util.brdmrfeixepxqautxdi();
      final Map<Long, com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm> bkwlryafysvamjjrluo = new HashMap();
      boolean bqrvipgkivdmslzcxyi;
      boolean biihnvrfmjktwefywng;
      int bnrmbxvsjmwczxbptgu;
      int beocepxoeidmgwyhzwo;

      bkctflqpmnptkckehdv(long var1, class_2818 var3) {
         this.bjocqhmzcwsqnsilaua = var1;
         this.bbohkzcqfmeslddlvbb = var3;
      }
   }

   private final class brtrqdjaojhkiehriqq implements bfxgrfjpqthfzwfmwxj.bqvfnbleutdmpguxhqn, byudropmznhzihcmxjt.bkctflqpmnptkckehdv {
      private final bgjteigzdwujuwlzuto btpadjabqvyvoployzu;
      private final Map<class_2338, class_2680> bwaobbdudogqvbrethl = new HashMap();
      private final long byexwtpxiwyvlagvxkl;
      private final class_2818 bxbnzqndksfqtqhegpd;
      private final Map<Long, com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm> bauuwtinhdpokeileyk;

      brtrqdjaojhkiehriqq(bgjteigzdwujuwlzuto var2) {
         this(
            var2,
            bsxubcxqdnuuobulofm.this.bhxonetwzbvabwnfmmr.bjocqhmzcwsqnsilaua,
            bsxubcxqdnuuobulofm.this.bhxonetwzbvabwnfmmr.bbohkzcqfmeslddlvbb,
            bsxubcxqdnuuobulofm.this.bhxonetwzbvabwnfmmr.bkwlryafysvamjjrluo
         );
      }

      brtrqdjaojhkiehriqq(
         bgjteigzdwujuwlzuto var2,
         long var3,
         class_2818 var5,
         Map<Long, com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm> var6
      ) {
         this.btpadjabqvyvoployzu = var2;
         this.byexwtpxiwyvlagvxkl = var3;
         this.bxbnzqndksfqtqhegpd = var5;
         this.bauuwtinhdpokeileyk = var6;
      }

      class_2680 bygcbzhhqfasvdhrspw(class_2338 var1) {
         if (this.bwaobbdudogqvbrethl.containsKey(var1)) {
            return (class_2680)this.bwaobbdudogqvbrethl.get(var1);
         } else {
            long var2 = buphptjzjlldxmodtra.bhchzcpptyvoksmewkr(var1.method_10263() >> 4, var1.method_10260() >> 4);
            class_2818 var4 = var2 == this.byexwtpxiwyvlagvxkl ? this.bxbnzqndksfqtqhegpd : bsxubcxqdnuuobulofm.this.bxhalziuoxdqhqptgba(var2);
            if (var4 != null && this.btpadjabqvyvoployzu.bjqebmtiszaxvmkawpg()) {
               class_2680 var5 = var4.method_8320(var1);
               this.bwaobbdudogqvbrethl.put(var1.method_10062(), var5);
               return var5;
            } else {
               return null;
            }
         }
      }

      @Override
      public int bekojfbgwtaepmklxhk(int var1, int var2) {
         long var3 = buphptjzjlldxmodtra.bhchzcpptyvoksmewkr(var1 >> 4, var2 >> 4);
         class_2818 var5 = var3 == this.byexwtpxiwyvlagvxkl ? this.bxbnzqndksfqtqhegpd : bsxubcxqdnuuobulofm.this.bxhalziuoxdqhqptgba(var3);
         if (var5 == null) {
            return Integer.MIN_VALUE;
         } else {
            for (class_2903 var9 : new class_2903[]{class_2903.field_13203, class_2903.field_13197, class_2903.field_13202}) {
               if (var5.method_39295(var9)) {
                  return var5.method_12005(var9, var1 & 15, var2 & 15);
               }
            }

            return Integer.MIN_VALUE;
         }
      }

      @Override
      public bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv bimobfjadcpavqmkrgb(int var1, int var2, int var3) {
         class_2680 var4 = this.bygcbzhhqfasvdhrspw(new class_2338(var1, var2, var3));
         if (var4 == null) {
            return bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.UNKNOWN;
         } else {
            return var4.method_26215()
               ? bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.AIR
               : (
                  com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.befdkyxdvwlsgqbwruu(var4)
                     ? bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.NATURAL
                     : bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.OTHER
               );
         }
      }

      private int bhlnjkjecynkkuuajfo(int var1, int var2) {
         long var3 = buphptjzjlldxmodtra.bhchzcpptyvoksmewkr(var1, var2);
         class_2818 var5 = bsxubcxqdnuuobulofm.this.bxhalziuoxdqhqptgba(buphptjzjlldxmodtra.bhchzcpptyvoksmewkr(var1 >> 4, var2 >> 4));
         if (var5 == null) {
            return Integer.MIN_VALUE;
         } else {
            com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm var6 = (com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm)this.bauuwtinhdpokeileyk
               .get(var3);
            if (var6 == null || var6.chunk != var5) {
               int var7 = byudropmznhzihcmxjt.bkctflqpmnptkckehdv(this, var1, var2);
               if (this.btpadjabqvyvoployzu.exhausted()) {
                  return Integer.MIN_VALUE;
               }

               var6 = new com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm(var5, var7);
               this.bauuwtinhdpokeileyk.put(var3, var6);
            }

            return var6.ground;
         }
      }

      boolean brdmrfeixepxqautxdi(int var1, int var2, int var3) {
         int var4 = byudropmznhzihcmxjt.bkctflqpmnptkckehdv(this::bhlnjkjecynkkuuajfo, var1, var3);
         class_2680 var5 = (class_2680)this.bwaobbdudogqvbrethl.get(new class_2338(var1, var2, var3));
         if (var4 == Integer.MIN_VALUE
            && !this.btpadjabqvyvoployzu.exhausted()
            && bsxubcxqdnuuobulofm.this.bhxonetwzbvabwnfmmr != null
            && bsxubcxqdnuuobulofm.this.bhxonetwzbvabwnfmmr.bjocqhmzcwsqnsilaua == this.byexwtpxiwyvlagvxkl
            && var5 != null
            && var5.method_27852(class_2246.field_27160)) {
            bsxubcxqdnuuobulofm.this.bhxonetwzbvabwnfmmr.bqrvipgkivdmslzcxyi = true;
         }

         return byudropmznhzihcmxjt.brdmrfeixepxqautxdi(var2, var4, 6);
      }

      @Override
      public bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv bqvdvpmbaqjnapcphxm(int var1, int var2, int var3) {
         return this.brdmrfeixepxqautxdi(var1, var2, var3) ? this.bimobfjadcpavqmkrgb(var1, var2, var3) : bfxgrfjpqthfzwfmwxj.bkctflqpmnptkckehdv.OTHER;
      }
   }

   private record bsxubcxqdnuuobulofm(class_2818 chunk, int ground) {
   }

   private final class bvvjsfohvxmiundfxqx {
      final long bwxzvxrvwmfdiaurwrb;
      final class_2818 brdibtefxgzhknsourh;
      final ArrayList<class_2338> bqjrfmgjglhvepogjkf = new ArrayList();
      final Map<Long, com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bsxubcxqdnuuobulofm> bdhyapixxrylynpzgll = new HashMap();
      final bqfdzjdbqrgtldncdbv bxiiepltabivxqusiqo = new bqfdzjdbqrgtldncdbv();
      int bdkcyvtfndylczspiqg;

      bvvjsfohvxmiundfxqx(long var2, class_2818 var4) {
         this.bwxzvxrvwmfdiaurwrb = var2;
         this.brdibtefxgzhknsourh = var4;
         int var5 = 0;

         for (Entry var7 : var4.method_12214().entrySet()) {
            if (++var5 > 2048) {
               this.bxiiepltabivxqusiqo.bhchzcpptyvoksmewkr(false, false);
               break;
            }

            if (bsxubcxqdnuuobulofm.this.btaomodwytqnozbssan(((class_2586)var7.getValue()).method_11010()) != null) {
               this.bqjrfmgjglhvepogjkf.add(((class_2338)var7.getKey()).method_10062());
            }
         }

         int var17 = buphptjzjlldxmodtra.buugagngkenshvqmngx(var2);
         int var18 = buphptjzjlldxmodtra.bngkmnybykltjerwmep(var2);
         int var8 = 0;

         for (int var9 = -1; var9 <= 1; var9++) {
            for (int var10 = -1; var10 <= 1; var10++) {
               class_2818 var11 = bsxubcxqdnuuobulofm.this.bxhalziuoxdqhqptgba(buphptjzjlldxmodtra.bhchzcpptyvoksmewkr(var17 + var9, var18 + var10));
               if (var11 == null) {
                  this.bxiiepltabivxqusiqo.bhchzcpptyvoksmewkr(false, false);
               } else {
                  for (Entry var13 : var11.method_12214().entrySet()) {
                     if (++var8 > 4096) {
                        this.bxiiepltabivxqusiqo.bhchzcpptyvoksmewkr(false, false);
                        return;
                     }

                     class_2680 var14 = ((class_2586)var13.getValue()).method_11010();
                     if (com.bulletclient.client.module.modules.render.bsxubcxqdnuuobulofm.bowcxqfcmiqxuqqpbbc(var14)) {
                        this.bxiiepltabivxqusiqo.bhchzcpptyvoksmewkr(true, true);
                     }

                     if (bsxubcxqdnuuobulofm.this.buintpjaoubiqhhltkr && (var9 != 0 || var10 != 0)) {
                        bqfdzjdbqrgtldncdbv.bfxqezogxjgsojjjzvw var15 = bsxubcxqdnuuobulofm.this.btaomodwytqnozbssan(var14);
                        if (var15 != null
                           && (
                              var15.kind() == bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.CHEST
                                 || var15.kind() == bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.BARREL
                                 || var15.kind() == bqfdzjdbqrgtldncdbv.bkctflqpmnptkckehdv.SHULKER
                           )) {
                           class_2338 var16 = ((class_2338)var13.getKey()).method_10062();
                           if (this.bqjrfmgjglhvepogjkf.size() < 512
                              && bsxubcxqdnuuobulofm.this.bibtpzeosqcslbgzcnv(
                                 buphptjzjlldxmodtra.bhchzcpptyvoksmewkr(var16.method_10263() >> 4, var16.method_10260() >> 4)
                              )) {
                              this.bqjrfmgjglhvepogjkf.add(var16);
                           } else if (this.bqjrfmgjglhvepogjkf.size() >= 512) {
                              this.bxiiepltabivxqusiqo.bhchzcpptyvoksmewkr(false, false);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
