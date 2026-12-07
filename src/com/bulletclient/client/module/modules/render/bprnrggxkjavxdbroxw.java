package com.bulletclient.client.module.modules.render;

import com.bulletclient.client.ui.StreamProofOverlay;
import com.bulletclient.client.ui.bcudvbdttacvnqiwvuu;
import com.bulletclient.client.ui.bzymntlblsnqldtneim;
import com.bulletclient.client.util.bgcwxjkavapwgrndxbe;
import com.bulletclient.client.util.bkdxymtukwmadcugxhg;
import com.bulletclient.client.util.blzwjbidsahzvdrmsfc;
import com.bulletclient.client.util.bsmtgtulcwfvyfyzmlv;
import com.bulletclient.client.util.buwpkpwkomhfqyhgzns;
import com.bulletclient.client.util.bvirssefzjundvfevqr;
import com.bulletclient.client.util.bxmdowyeecwedtuyzil;
import com.bulletclient.client.util.bxrvlhdblkyivcucihw;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1041;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1796;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3959;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4604;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_742;
import net.minecraft.class_9848;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class bprnrggxkjavxdbroxw extends com.bulletclient.client.module.bvvjsfohvxmiundfxqx {
   private static bprnrggxkjavxdbroxw beqtiewpthjakkotddt;
   private static final double bpdwnjoigecijkqtmer = 2.0;
   private static final List<class_1304> brzgtyqpgqqahilnxgo = List.of(
      class_1304.field_6169, class_1304.field_6174, class_1304.field_6172, class_1304.field_6166
   );
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bbbzysyrfkukkswyuip;
   private final bxmdowyeecwedtuyzil byepkhcsmmxqruwnadf;
   private final bsmtgtulcwfvyfyzmlv bijshccpeeokgcyrfjs = new bsmtgtulcwfvyfyzmlv(256);
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw banyqpqrkffqqqdsdoe;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw boqziqnfbybylsaqdvh;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bhmjljbptkqzdgkckss;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgyhxqbpwaaqllxlmmg;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bevoxeqqozekzdsgwpo;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bdrqmkldolyckwvryci;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpeyqicsadcjbodyxqj;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw burizezqgneqanfycow;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bzdqjppfvugwvvtkeye;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bmkqjdvoiipdhokzycj;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw balzwkzymgwmuvhvghm;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brjyovvbjffsuxmosrq;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bsumkkapfiijgjxwwdm;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw brapdvejxyfiqjieeua;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bdyuxhmylvhmfuoyaej;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bvixfvnucfyroyhawmj;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq blkwevglzzichoiuszs;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bnaznriijqbvunodald;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq byfouqfheovgzvsrtha;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bgypsdabxkddgmixipy;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bfkfdzpgzcccqllllno;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq boftlcbyxqvywlvlsut;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bwrhraxgeqjcxqjofag;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bnwrxhijixvhskvryyo;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bfrfmjblurqissmhoua;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdugihewbnhtcwhymny;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bndzofnmicgbojauimc;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bivnyzkvznapmfgeikj;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq byzeebwqkkrxfumhxtd;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bxbayqyrtnltwpxuowe;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bdfolyumizyximfthka;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bybttyqtxkjydixnfsh;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw batgunqwixwgpbvaoyf;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbqzqlmtcdormreqkhd;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bakhsqopmlsyqbncbxv;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bpyuptjmnyhozjbhqyv;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bxgemcymqtatcaeleuh;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq butixyrwiieqchawhye;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bomdxtspzsncvbugbbo;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bbplbgvttkqmxbamvhl;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq btldjiefvrdywqfqgkt;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bekgbmwktjvzquiyqnb;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bjlcwfpnocwvrulogem;
   private final com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx bpcxheziqshkoxnlwhi;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bssscwsxzxaergynhka;
   private final com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw bzbykzurtijrkacycay;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bjeztfpnimttjpahdcg;
   private final com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bxguapkiqtxrmdfbpnd;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bgegfplhdrthxofencc;
   private final com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq bpldijnslsysqwvoelg = this.bkctflqpmnptkckehdv(
      new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Player Info Revision", 2.0, 0.0, 2.147483647E9, true, 1.0), () -> false
   );
   private final Map<UUID, bprnrggxkjavxdbroxw.bvvjsfohvxmiundfxqx> bnhrhajtvgomydkgxut = new HashMap();
   private final Map<UUID, bprnrggxkjavxdbroxw.benumylyzzmtucdkghr> bfbjobicfirljdjhhvu = new HashMap();
   private final Map<UUID, buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr> bvowxgalpthbmwaatfh = new HashMap();
   private bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv bpehjlhspalspfkgjes;
   private Object bpcvdvpnwlsonbpafmj;
   private Object blygfcnjpbsypetzsrz;
   private final Map<UUID, bprnrggxkjavxdbroxw.bfxqezogxjgsojjjzvw> bkkveyncpvqqgglgvtb = new HashMap();
   private long bmeloikkjylijnazkbh;
   private WeakReference<class_638> bxfcbmztqpyuyjtlchi = new WeakReference(null);

   public bprnrggxkjavxdbroxw() {
      super(
         "PlayerESP",
         "Player outlines, health bars, held items and offscreen trackers",
         com.bulletclient.client.module.bkctflqpmnptkckehdv.ESP,
         com.bulletclient.client.module.brtrqdjaojhkiehriqq.T0_CLIENT
      );
      beqtiewpthjakkotddt = this;
      this.bxlrbwggitbjmynjyzm(71);
      this.bbbzysyrfkukkswyuip = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Appearance", "Minimal", "Minimal", "Custom"), () -> false
      );
      this.bbbzysyrfkukkswyuip.bsyfbbcmziiejvzepzp(true);
      this.bkctflqpmnptkckehdv(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Unified Layout", "esp_unified_layout", true), () -> false);
      this.byepkhcsmmxqruwnadf = new bxmdowyeecwedtuyzil((var1, var2) -> this.bkctflqpmnptkckehdv(var1, var2));
      this.bpeyqicsadcjbodyxqj = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Box", true));
      this.burizezqgneqanfycow = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Box Style", "Square", "Square", "Squircle"),
         this.bpeyqicsadcjbodyxqj::bmwcsftxhkayxvxszyk
      );
      this.bzdqjppfvugwvvtkeye = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Gradient", "box_gradient", true), this.bpeyqicsadcjbodyxqj::bmwcsftxhkayxvxszyk
      );
      this.bmkqjdvoiipdhokzycj = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx(
            "Gradient Color",
            "gradient_color",
            class_9848.method_61327(-3003590) / 255.0F,
            class_9848.method_61329(-3003590) / 255.0F,
            class_9848.method_61331(-3003590) / 255.0F
         ),
         this::bsltpkbesimljnqssit
      );
      this.bssscwsxzxaergynhka = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Show Name", true));
      this.bzbykzurtijrkacycay = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Health Bar", "Left", "Off", "Bottom", "Left"), this::bufeiiffgzvxmliqgms
      );
      this.bevoxeqqozekzdsgwpo = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Show Health", true), this::bsnderprpvqjrgdatwc
      );
      this.bevoxeqqozekzdsgwpo.bsyfbbcmziiejvzepzp(true);
      this.bdrqmkldolyckwvryci = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Health Position", "Left", "Left", "Bottom"),
         () -> this.bsnderprpvqjrgdatwc() && this.bevoxeqqozekzdsgwpo.bmwcsftxhkayxvxszyk()
      );
      this.bdrqmkldolyckwvryci.bsyfbbcmziiejvzepzp(true);
      this.bjeztfpnimttjpahdcg = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Show Held Item", true), this::bufeiiffgzvxmliqgms
      );
      this.banyqpqrkffqqqdsdoe = this.bbcajhubpjjjivgrnqs("Main Hand");
      this.boqziqnfbybylsaqdvh = this.bbcajhubpjjjivgrnqs("Offhand");
      this.bhmjljbptkqzdgkckss = this.bbcajhubpjjjivgrnqs("Armor");
      this.bgyhxqbpwaaqllxlmmg = this.bbcajhubpjjjivgrnqs("Distance");
      this.bxguapkiqtxrmdfbpnd = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Health Text", false),
         () -> this.bufeiiffgzvxmliqgms() && !this.bzbykzurtijrkacycay.bzasaihdbjxonxhsoky("Off")
      );
      this.bgegfplhdrthxofencc = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Info Scale", 1.0, 0.75, 1.75, false, 0.05));
      this.bsumkkapfiijgjxwwdm = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Corner Length", 0.25, 0.05, 0.49, false, 0.01),
         () -> this.bufeiiffgzvxmliqgms()
            && this.bpeyqicsadcjbodyxqj.bmwcsftxhkayxvxszyk()
            && (this.burizezqgneqanfycow.bzasaihdbjxonxhsoky("Corners") || this.burizezqgneqanfycow.bzasaihdbjxonxhsoky("2D Corners"))
      );
      this.brjyovvbjffsuxmosrq = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Neon", false),
         () -> this.bpeyqicsadcjbodyxqj.bmwcsftxhkayxvxszyk() && !this.bwyhhlsrdzkmlsrmhws() && !this.bsltpkbesimljnqssit()
      );
      this.balzwkzymgwmuvhvghm = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Outline", true),
         () -> this.bpeyqicsadcjbodyxqj.bmwcsftxhkayxvxszyk()
            && !this.bwyhhlsrdzkmlsrmhws()
            && !this.bsltpkbesimljnqssit()
            && !this.brjyovvbjffsuxmosrq.bmwcsftxhkayxvxszyk()
      );
      this.brapdvejxyfiqjieeua = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Filled", false), () -> this.bufeiiffgzvxmliqgms() && !this.bsltpkbesimljnqssit()
      );
      this.bdyuxhmylvhmfuoyaej = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Highlight", false), () -> this.bufeiiffgzvxmliqgms() && !this.bsltpkbesimljnqssit()
      );
      this.bjlcwfpnocwvrulogem = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Fill Opacity", 0.18, 0.0, 1.0, false, 0.05),
         () -> this.bufeiiffgzvxmliqgms()
            && !this.bsltpkbesimljnqssit()
            && (
               this.brapdvejxyfiqjieeua.bmwcsftxhkayxvxszyk()
                  || this.bdyuxhmylvhmfuoyaej.bmwcsftxhkayxvxszyk()
                  || this.bpeyqicsadcjbodyxqj.bmwcsftxhkayxvxszyk() && this.burizezqgneqanfycow.bzasaihdbjxonxhsoky("2D Filled")
            )
      );
      this.bvixfvnucfyroyhawmj = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Scan Ring", false), this::bufeiiffgzvxmliqgms
      );
      this.blkwevglzzichoiuszs = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scan Speed", 0.5, 0.1, 2.0, false, 0.05),
         () -> this.bufeiiffgzvxmliqgms()
            && (this.bvixfvnucfyroyhawmj.bmwcsftxhkayxvxszyk() || !this.bsltpkbesimljnqssit() && this.bdyuxhmylvhmfuoyaej.bmwcsftxhkayxvxszyk())
      );
      this.bnaznriijqbvunodald = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scan Trail", 3.0, 1.0, 8.0, true, 1.0),
         () -> this.bufeiiffgzvxmliqgms() && this.bvixfvnucfyroyhawmj.bmwcsftxhkayxvxszyk()
      );
      this.byfouqfheovgzvsrtha = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Scan Radius", 1.3, 0.5, 3.0, false, 0.1),
         () -> this.bufeiiffgzvxmliqgms() && this.bvixfvnucfyroyhawmj.bmwcsftxhkayxvxszyk()
      );
      this.bgypsdabxkddgmixipy = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Tracer", true));
      this.bfkfdzpgzcccqllllno = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Tracer Gradient", false), this.bgypsdabxkddgmixipy::bmwcsftxhkayxvxszyk
      );
      this.boftlcbyxqvywlvlsut = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Tracer Width", 1.5, 0.5, 4.0, false, 0.1),
         this.bgypsdabxkddgmixipy::bmwcsftxhkayxvxszyk
      );
      this.bwrhraxgeqjcxqjofag = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Tracker", "Arrow HUD", "Off", "Arrow HUD", "Arrow 3D", "Both"),
         this::bufeiiffgzvxmliqgms
      );
      this.bnwrxhijixvhskvryyo = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Offscreen Only", true),
         () -> this.bufeiiffgzvxmliqgms() && !this.bwrhraxgeqjcxqjofag.bzasaihdbjxonxhsoky("Off")
      );
      this.bfrfmjblurqissmhoua = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("HUD Margin", 18.0, 6.0, 80.0, true, 1.0), this::bejswvnklbtwrlekiiv
      );
      this.bdugihewbnhtcwhymny = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("HUD Size", 8.0, 3.0, 20.0, true, 1.0), this::bejswvnklbtwrlekiiv
      );
      this.bndzofnmicgbojauimc = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("HUD Thickness", 2.0, 1.0, 4.0, true, 1.0), this::bejswvnklbtwrlekiiv
      );
      this.bivnyzkvznapmfgeikj = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("3D Distance", 0.45, 0.05, 1.5, false, 0.01), this::bpxyjtngrsdxkqaybec
      );
      this.byzeebwqkkrxfumhxtd = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("3D Size", 0.18, 0.02, 0.6, false, 0.01), this::bpxyjtngrsdxkqaybec
      );
      this.bxbayqyrtnltwpxuowe = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bgwhwihbukxgcmfkmlw("Distance Colors", "Tracer + Tracker", "Off", "Tracker", "Tracer + Tracker", "All ESP"),
         this::bufeiiffgzvxmliqgms
      );
      this.bdfolyumizyximfthka = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Near Range", 12.0, 1.0, 100.0, true, 1.0),
         () -> this.bufeiiffgzvxmliqgms() && !this.bxbayqyrtnltwpxuowe.bzasaihdbjxonxhsoky("Off")
      );
      this.bybttyqtxkjydixnfsh = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Far Range", 60.0, 5.0, 300.0, true, 5.0),
         () -> this.bufeiiffgzvxmliqgms() && !this.bxbayqyrtnltwpxuowe.bzasaihdbjxonxhsoky("Off")
      );
      this.bpyuptjmnyhozjbhqyv = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Fade", true));
      this.bxgemcymqtatcaeleuh = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Fade Speed", 6.0, 1.0, 20.0, false, 0.5),
         this.bpyuptjmnyhozjbhqyv::bmwcsftxhkayxvxszyk
      );
      this.butixyrwiieqchawhye = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Near Fade", 3.0, 0.0, 10.0, false, 0.5),
         () -> this.bpyuptjmnyhozjbhqyv.bmwcsftxhkayxvxszyk() && this.bufeiiffgzvxmliqgms()
      );
      this.batgunqwixwgpbvaoyf = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Ignore Team", true));
      this.bakhsqopmlsyqbncbxv = this.add(new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Through Walls", true));
      this.bbplbgvttkqmxbamvhl = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Max Distance", 128.0, 0.0, 256.0, true));
      this.btldjiefvrdywqfqgkt = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Line Width", 1.5, 0.5, 5.0, false, 0.1), this::bufeiiffgzvxmliqgms
      );
      this.bekgbmwktjvzquiyqnb = this.add(new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Alpha", 0.85, 0.0, 1.0, false, 0.05));
      this.bbqzqlmtcdormreqkhd = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw("Rainbow", false),
         () -> this.bufeiiffgzvxmliqgms() && !this.bxbayqyrtnltwpxuowe.bzasaihdbjxonxhsoky("All ESP")
      );
      this.bomdxtspzsncvbugbbo = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.brtrqdjaojhkiehriqq("Rainbow Speed", 1.0, 0.1, 10.0, false, 0.1),
         () -> this.bufeiiffgzvxmliqgms() && this.bbqzqlmtcdormreqkhd.bmwcsftxhkayxvxszyk() && !this.bxbayqyrtnltwpxuowe.bzasaihdbjxonxhsoky("All ESP")
      );
      this.bpcxheziqshkoxnlwhi = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bvvjsfohvxmiundfxqx("Box Color", "color", 1.0F, 0.0F, 0.0F),
         () -> !this.bufeiiffgzvxmliqgms() || !this.bbqzqlmtcdormreqkhd.bmwcsftxhkayxvxszyk() && !this.bxbayqyrtnltwpxuowe.bzasaihdbjxonxhsoky("All ESP")
      );
   }

   private com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw bbcajhubpjjjivgrnqs(String var1) {
      com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw var2 = this.bkctflqpmnptkckehdv(
         new com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw(var1, false), this::bsnderprpvqjrgdatwc
      );
      var2.bsyfbbcmziiejvzepzp(true);
      return var2;
   }

   @Override
   public void bvvjsfohvxmiundfxqx(WorldRenderContext var1) {
      StreamProofOverlay.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl, (class_4598)var1.consumers(), var2 -> this.bkctflqpmnptkckehdv(var1, var2));
   }

   private void bkctflqpmnptkckehdv(WorldRenderContext var1, class_4598 var2) {
      if (this.bxfcbmztqpyuyjtlchi.get() != this.bxlmatrogqhhngijwkl.field_1687
         || this.bpcvdvpnwlsonbpafmj != this.bxlmatrogqhhngijwkl.method_1562()
         || this.blygfcnjpbsypetzsrz != this.bxlmatrogqhhngijwkl.field_1724) {
         this.bocqeeqjkauaaqevnhc();
         this.bxfcbmztqpyuyjtlchi = new WeakReference(this.bxlmatrogqhhngijwkl.field_1687);
         this.bpcvdvpnwlsonbpafmj = this.bxlmatrogqhhngijwkl.method_1562();
         this.blygfcnjpbsypetzsrz = this.bxlmatrogqhhngijwkl.field_1724;
      }

      if (this.bxlmatrogqhhngijwkl.field_1687 != null && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         this.bpehjlhspalspfkgjes = bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv(var1.worldState().field_63082);
         this.bnhrhajtvgomydkgxut.clear();
         this.bfbjobicfirljdjhhvu.clear();
         bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.bakhsqopmlsyqbncbxv.bmwcsftxhkayxvxszyk());
         class_4587 var3 = var1.matrices();
         float var4 = this.bxlmatrogqhhngijwkl.method_61966().method_60637(false);
         class_243 var5 = bgcwxjkavapwgrndxbe.bmhjhibygxraoufyqjg();
         bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv var6 = this.bokpsualpwyfjcxbdyk();
         double var7 = this.bbplbgvttkqmxbamvhl.bhjfvyxsgudcgswdbor();
         float var9 = (float)this.bekgbmwktjvzquiyqnb.bhjfvyxsgudcgswdbor();
         boolean var10 = this.bsnderprpvqjrgdatwc() || this.bwyhhlsrdzkmlsrmhws();
         float var11 = (float)this.bjlcwfpnocwvrulogem.bhjfvyxsgudcgswdbor();
         long var12 = System.nanoTime();
         float var14 = this.bmeloikkjylijnazkbh == 0L ? 0.0F : (float)(var12 - this.bmeloikkjylijnazkbh) / 1.0E9F;
         this.bmeloikkjylijnazkbh = var12;
         float var15 = Math.min(1.0F, var14 * (float)this.bxgemcymqtatcaeleuh.bhjfvyxsgudcgswdbor());
         double var16 = var12 / 1.0E9 * this.blkwevglzzichoiuszs.bhjfvyxsgudcgswdbor();
         float var18 = 0.45F + 0.55F * (float)((1.0 - Math.cos(var16 * Math.PI * 2.0)) * 0.5);
         boolean var20 = this.brapdvejxyfiqjieeua.bmwcsftxhkayxvxszyk()
            || this.bpeyqicsadcjbodyxqj.bmwcsftxhkayxvxszyk() && this.burizezqgneqanfycow.bzasaihdbjxonxhsoky("2D Filled");
         float var19;
         if (!this.bufeiiffgzvxmliqgms()) {
            var19 = 0.0F;
         } else if (var20 && this.bdyuxhmylvhmfuoyaej.bmwcsftxhkayxvxszyk()) {
            var19 = var11 * (0.65F + 0.35F * var18);
         } else if (var20) {
            var19 = var11;
         } else {
            var19 = this.bdyuxhmylvhmfuoyaej.bmwcsftxhkayxvxszyk() ? var11 * var18 : 0.0F;
         }

         boolean var21 = this.bpyuptjmnyhozjbhqyv.bmwcsftxhkayxvxszyk();
         float var22 = var21 && this.bufeiiffgzvxmliqgms() ? (float)this.butixyrwiieqchawhye.bhjfvyxsgudcgswdbor() : 0.0F;
         if (!var21) {
            this.bkkveyncpvqqgglgvtb.clear();
         }

         for (bprnrggxkjavxdbroxw.bfxqezogxjgsojjjzvw var24 : this.bkkveyncpvqqgglgvtb.values()) {
            var24.bwvuvqhpijcomhccswm = false;
         }

         for (class_742 var67 : this.bxlmatrogqhhngijwkl.field_1687.method_18456()) {
            if (!this.bowcxqfcmiqxuqqpbbc(var67)) {
               this.bkkveyncpvqqgglgvtb.remove(var67.method_5667());
            } else {
               class_243 var25 = var67.method_30950(var4);
               float var26 = var67.method_17681() / 2.0F;
               float var27 = var67.method_17682();
               class_243 var28 = var25.method_1031(0.0, var27 / 2.0F, 0.0);
               double var29 = var5.method_1022(var28);
               if (var7 > 0.0 && var29 > var7) {
                  this.bkkveyncpvqqgglgvtb.remove(var67.method_5667());
               } else {
                  class_238 var31 = new class_238(
                     var25.field_1352 - var26,
                     var25.field_1351,
                     var25.field_1350 - var26,
                     var25.field_1352 + var26,
                     var25.field_1351 + var27,
                     var25.field_1350 + var26
                  );
                  float var32 = 1.0F;
                  if (var21) {
                     bprnrggxkjavxdbroxw.bfxqezogxjgsojjjzvw var33 = (bprnrggxkjavxdbroxw.bfxqezogxjgsojjjzvw)this.bkkveyncpvqqgglgvtb
                        .computeIfAbsent(var67.method_5667(), var0 -> new bprnrggxkjavxdbroxw.bfxqezogxjgsojjjzvw());
                     var33.bhyygzucztmwmmojtge = Math.min(1.0F, var33.bhyygzucztmwmmojtge + var15);
                     var33.bufyguxjkwppsmafrkq = var31;
                     var33.center = var28;
                     var33.bwvuvqhpijcomhccswm = true;
                     var32 = var33.bhyygzucztmwmmojtge;
                  }

                  var32 = bvirssefzjundvfevqr.bkctflqpmnptkckehdv(1.0F, var32, var29, var22);
                  if (var10 || !(var32 <= 0.0F)) {
                     boolean var34 = var32 > 0.0F;
                     int var35 = var67.method_5667().hashCode();
                     float var36 = var10 ? 1.0F : var32;
                     int var37 = this.bfxqezogxjgsojjjzvw(var35, var29, var9 * var36);
                     int var38 = this.bfxqezogxjgsojjjzvw(var35, var29, var19 * var36);
                     int var39 = this.benumylyzzmtucdkghr(var35, var29, var9 * var32);
                     bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw var40 = this.byrvqokxuminwmkfmqs(var67);
                     boolean var41 = this.bufeiiffgzvxmliqgms()
                        ? !this.bzbykzurtijrkacycay.bzasaihdbjxonxhsoky("Off")
                        : this.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.HEALTH, var40);
                     float var42 = var41 ? bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv(this.bxlmatrogqhhngijwkl.field_1687.method_8428(), var67) : -1.0F;
                     if (var41 && var42 < 0.0F) {
                        var42 = bszckwcugsbsuzhekpq.bkctflqpmnptkckehdv(var67, true);
                     }

                     boolean var43 = bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var31);
                     boolean var44 = this.bkctflqpmnptkckehdv(var31, var6);
                     boolean var45 = var28.method_1020(var5).method_1026(var6.forward()) > 0.02;
                     boolean var46 = this.bfxqezogxjgsojjjzvw(var40)
                        && var45
                        && var44
                        && (this.bakhsqopmlsyqbncbxv.bmwcsftxhkayxvxszyk() || this.brtrqdjaojhkiehriqq(var5, var28));
                     String var47 = "";
                     if (var46
                        && (
                           this.bufeiiffgzvxmliqgms()
                              ? this.bssscwsxzxaergynhka.bmwcsftxhkayxvxszyk()
                              : this.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.NAME, var40)
                        )) {
                        brdmrfeixepxqautxdi var48 = brdmrfeixepxqautxdi.bhngdqnrfdocvdcxepc();
                        if (var48 == null || !var48.bobwzwehhhdsnmvhjhg(var67)) {
                           var47 = var67.method_5477().getString();
                        }
                     }

                     bprnrggxkjavxdbroxw.bvvjsfohvxmiundfxqx var82 = new bprnrggxkjavxdbroxw.bvvjsfohvxmiundfxqx(
                        var67.method_5667(),
                        var31,
                        var28,
                        var29,
                        var10 ? 1.0F : var9 * var32,
                        var9 * var36,
                        var37,
                        var38,
                        this.bkctflqpmnptkckehdv(var67, var47, var29, var42, var40, var46),
                        var46
                     );
                     this.bnhrhajtvgomydkgxut.put(var67.method_5667(), var82);
                     if (var21) {
                        ((bprnrggxkjavxdbroxw.bfxqezogxjgsojjjzvw)this.bkkveyncpvqqgglgvtb.get(var67.method_5667())).btcfroxcogeljwxails = var82;
                     }

                     if (var34) {
                        this.bkctflqpmnptkckehdv(var3, var2, var31, var28, var37, var38, var39, var43, var45);
                        if (this.bpxyjtngrsdxkqaybec() && (!this.bnwrxhijixvhskvryyo.bmwcsftxhkayxvxszyk() || !var44)) {
                           bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(true);

                           try {
                              this.bkctflqpmnptkckehdv(var3, var2, var5, var28, this.bkctflqpmnptkckehdv(var35, var29, var9 * var32), var6, var67.method_5667());
                           } finally {
                              bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.bakhsqopmlsyqbncbxv.bmwcsftxhkayxvxszyk());
                           }
                        }

                        if (var43 && this.bufeiiffgzvxmliqgms() && this.bvixfvnucfyroyhawmj.bmwcsftxhkayxvxszyk()) {
                           int var49 = (int)this.bnaznriijqbvunodald.bhjfvyxsgudcgswdbor();
                           double var50 = var26 * this.byfouqfheovgzvsrtha.bhjfvyxsgudcgswdbor();
                           float var52 = (float)this.btldjiefvrdywqfqgkt.bhjfvyxsgudcgswdbor();
                           int var53 = var29 > 64.0 ? 12 : (var29 > 32.0 ? 18 : 24);

                           for (int var54 = 0; var54 < var49; var54++) {
                              double var55 = (1.0 - Math.cos((var16 - var54 * 0.035) * Math.PI * 2.0)) * 0.5;
                              float var57 = var9 * var32 * (1.0F - (float)var54 / var49);
                              if (!(var57 <= 0.01F)) {
                                 bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
                                    var3,
                                    var2,
                                    new class_243(var25.field_1352, var25.field_1351 + var55 * var27, var25.field_1350),
                                    var50,
                                    this.bfxqezogxjgsojjjzvw(var35, var29, var57),
                                    var52,
                                    var53
                                 );
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         if (var21) {
            Iterator var66 = this.bkkveyncpvqqgglgvtb.entrySet().iterator();

            while (var66.hasNext()) {
               Entry var68 = (Entry)var66.next();
               bprnrggxkjavxdbroxw.bfxqezogxjgsojjjzvw var69 = (bprnrggxkjavxdbroxw.bfxqezogxjgsojjjzvw)var68.getValue();
               if (!var69.bwvuvqhpijcomhccswm) {
                  var69.bhyygzucztmwmmojtge -= var15;
                  if (!(var69.bhyygzucztmwmmojtge <= 0.0F) && var69.bufyguxjkwppsmafrkq != null) {
                     int var70 = ((UUID)var68.getKey()).hashCode();
                     double var71 = (1.0F - var69.bhyygzucztmwmmojtge) * 0.04;
                     class_238 var72 = var69.bufyguxjkwppsmafrkq
                        .method_1009(
                           var69.bufyguxjkwppsmafrkq.method_17939() * var71,
                           var69.bufyguxjkwppsmafrkq.method_17940() * var71,
                           var69.bufyguxjkwppsmafrkq.method_17941() * var71
                        );
                     double var30 = var5.method_1022(var69.center);
                     float var74 = var69.bhyygzucztmwmmojtge;
                     float var76 = bvirssefzjundvfevqr.bkctflqpmnptkckehdv(1.0F, var74, var30, var22);
                     boolean var77 = bgcwxjkavapwgrndxbe.btewvctgzwuxdhjclwb(var72);
                     boolean var78 = var69.center.method_1020(var5).method_1026(var6.forward()) > 0.02;
                     if (var69.btcfroxcogeljwxails != null) {
                        bprnrggxkjavxdbroxw.bvvjsfohvxmiundfxqx var79 = var69.btcfroxcogeljwxails;
                        boolean var80 = this.bfxqezogxjgsojjjzvw(var79.detail.group())
                           && var78
                           && this.bkctflqpmnptkckehdv(var72, var6)
                           && (this.bakhsqopmlsyqbncbxv.bmwcsftxhkayxvxszyk() || this.brtrqdjaojhkiehriqq(var5, var69.center));
                        float var81 = var10 ? var74 : var76;
                        this.bnhrhajtvgomydkgxut
                           .put(
                              (UUID)var68.getKey(),
                              new bprnrggxkjavxdbroxw.bvvjsfohvxmiundfxqx(
                                 (UUID)var68.getKey(),
                                 var72,
                                 var69.center,
                                 var30,
                                 var10 ? 0.0F : var9 * var74,
                                 var9 * var81,
                                 this.bfxqezogxjgsojjjzvw(var70, var30, var9 * var81),
                                 this.bfxqezogxjgsojjjzvw(var70, var30, var19 * var81),
                                 var79.detail.faded(var30),
                                 var80
                              )
                           );
                     }

                     if (!(var76 <= 0.0F)) {
                        this.bkctflqpmnptkckehdv(
                           var3,
                           var2,
                           var72,
                           var69.center,
                           this.bfxqezogxjgsojjjzvw(var70, var30, var9 * var76),
                           this.bfxqezogxjgsojjjzvw(var70, var30, var19 * var76),
                           this.benumylyzzmtucdkghr(var70, var30, var9 * var76),
                           var77,
                           var78
                        );
                        if (this.bpxyjtngrsdxkqaybec()
                           && (!this.bnwrxhijixvhskvryyo.bmwcsftxhkayxvxszyk() || !this.bkctflqpmnptkckehdv(var69.bufyguxjkwppsmafrkq, var6))) {
                           bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(true);

                           try {
                              this.bkctflqpmnptkckehdv(
                                 var3, var2, var5, var69.center, this.bkctflqpmnptkckehdv(var70, var30, var9 * var76), var6, (UUID)var68.getKey()
                              );
                           } finally {
                              bgcwxjkavapwgrndxbe.beheuaxlkpyhciqcmqx(this.bakhsqopmlsyqbncbxv.bmwcsftxhkayxvxszyk());
                           }
                        }
                     }
                  } else {
                     var66.remove();
                  }
               }
            }
         }

         this.bvowxgalpthbmwaatfh.keySet().retainAll(this.bnhrhajtvgomydkgxut.keySet());
      }
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      this.bocqeeqjkauaaqevnhc();
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      this.bocqeeqjkauaaqevnhc();
      this.bijshccpeeokgcyrfjs.bupjcdexpmkvgzzrtxp();
   }

   private void bocqeeqjkauaaqevnhc() {
      this.bkkveyncpvqqgglgvtb.clear();
      this.bnhrhajtvgomydkgxut.clear();
      this.bfbjobicfirljdjhhvu.clear();
      this.bvowxgalpthbmwaatfh.clear();
      this.bpehjlhspalspfkgjes = null;
      this.bpcvdvpnwlsonbpafmj = null;
      this.blygfcnjpbsypetzsrz = null;
      this.bmeloikkjylijnazkbh = 0L;
      this.bxfcbmztqpyuyjtlchi.clear();
   }

   private int bkctflqpmnptkckehdv(int var1, double var2, float var4) {
      return this.bxbayqyrtnltwpxuowe.bzasaihdbjxonxhsoky("Off") ? this.bkctflqpmnptkckehdv(var4, var1) : this.bkctflqpmnptkckehdv(var2, var4);
   }

   private int benumylyzzmtucdkghr(int var1, double var2, float var4) {
      return !this.bxbayqyrtnltwpxuowe.bzasaihdbjxonxhsoky("Tracer + Tracker") && !this.bxbayqyrtnltwpxuowe.bzasaihdbjxonxhsoky("All ESP")
         ? this.bkctflqpmnptkckehdv(var4, var1)
         : this.bkctflqpmnptkckehdv(var2, var4);
   }

   private int bfxqezogxjgsojjjzvw(int var1, double var2, float var4) {
      return this.bxbayqyrtnltwpxuowe.bzasaihdbjxonxhsoky("All ESP") ? this.bkctflqpmnptkckehdv(var2, var4) : this.bkctflqpmnptkckehdv(var4, var1);
   }

   private int bkctflqpmnptkckehdv(double var1, float var3) {
      double var4 = this.bdfolyumizyximfthka.bhjfvyxsgudcgswdbor();
      double var6 = Math.max(var4 + 1.0, this.bybttyqtxkjydixnfsh.bhjfvyxsgudcgswdbor());
      float var8 = (float)Math.min(1.0, Math.max(0.0, (var1 - var4) / (var6 - var4)));
      var8 = var8 * var8 * (3.0F - 2.0F * var8);
      float var9;
      float var10;
      float var11;
      if (var8 < 0.5F) {
         float var12 = var8 * 2.0F;
         var9 = 1.0F;
         var10 = 0.15F + 0.45000002F * var12;
         var11 = 0.15F * (1.0F - var12);
      } else {
         float var14 = (var8 - 0.5F) * 2.0F;
         var9 = 1.0F - 0.8F * var14;
         var10 = 0.6F + 0.4F * var14;
         var11 = 0.2F * var14;
      }

      return bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(var9, var10, var11, var3);
   }

   private boolean bejswvnklbtwrlekiiv() {
      return this.bufeiiffgzvxmliqgms() && (this.bwrhraxgeqjcxqjofag.bzasaihdbjxonxhsoky("Arrow HUD") || this.bwrhraxgeqjcxqjofag.bzasaihdbjxonxhsoky("Both"));
   }

   private boolean bpxyjtngrsdxkqaybec() {
      return this.bufeiiffgzvxmliqgms() && (this.bwrhraxgeqjcxqjofag.bzasaihdbjxonxhsoky("Arrow 3D") || this.bwrhraxgeqjcxqjofag.bzasaihdbjxonxhsoky("Both"));
   }

   private boolean bfcpjdticdtmctwnpnu() {
      bkdxymtukwmadcugxhg.bkctflqpmnptkckehdv var1 = bkdxymtukwmadcugxhg.bjbqqgycqyetyhngvrt();
      return this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bpehjlhspalspfkgjes != null
         && var1 != null
         && this.bpehjlhspalspfkgjes.level() == this.bxlmatrogqhhngijwkl.field_1687
         && this.bpehjlhspalspfkgjes.connection() == this.bxlmatrogqhhngijwkl.method_1562()
         && this.bpehjlhspalspfkgjes.player() == this.bxlmatrogqhhngijwkl.field_1724
         && this.bpehjlhspalspfkgjes.capturedAt() == var1.capturedAt();
   }

   public void bfxqezogxjgsojjjzvw(class_332 var1) {
      if (this.blnkycjhotsdbmeggss() && this.bfcpjdticdtmctwnpnu()) {
         int var2 = this.bxlmatrogqhhngijwkl.method_22683().method_4486();
         int var3 = this.bxlmatrogqhhngijwkl.method_22683().method_4502();
         var1.method_71048();
         boolean var4 = this.bsnderprpvqjrgdatwc() || this.bwyhhlsrdzkmlsrmhws();
         this.benumylyzzmtucdkghr(var1, var2, var3);
         if (!this.bsnderprpvqjrgdatwc() && this.bejswvnklbtwrlekiiv()) {
            bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv var5 = this.bokpsualpwyfjcxbdyk();

            for (bprnrggxkjavxdbroxw.bvvjsfohvxmiundfxqx var7 : this.bnhrhajtvgomydkgxut.values()) {
               if (!this.bnwrxhijixvhskvryyo.bmwcsftxhkayxvxszyk() || (!var4 || !var7.decorations) && !this.bkctflqpmnptkckehdv(var7.box, var5)) {
                  buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr var8 = this.bkctflqpmnptkckehdv(this.bpehjlhspalspfkgjes.camera(), var7.center, var5, var7.id);
                  int var9 = (int)this.bndzofnmicgbojauimc.bhjfvyxsgudcgswdbor();
                  buwpkpwkomhfqyhgzns.bkctflqpmnptkckehdv var10 = buwpkpwkomhfqyhgzns.bkctflqpmnptkckehdv(
                     var8, var2, var3, this.bfrfmjblurqissmhoua.bhjfvyxsgudcgswdbor(), this.bdugihewbnhtcwhymny.bhjfvyxsgudcgswdbor(), var9 + 2
                  );
                  if (var10 != null) {
                     double var11 = var2 * 0.5;
                     double var13 = var3 * 0.5;
                     int var15 = this.bkctflqpmnptkckehdv(var7.id.hashCode(), var7.distance, var4 ? var7.frameOpacity : var7.opacity);
                     int var16 = class_9848.method_61324(Math.min(210, class_9848.method_61320(var15)), 0, 0, 0);

                     for (int var20 : new int[]{var9 + 2, var9}) {
                        int var21 = var20 == var9 ? var15 : var16;
                        benumylyzzmtucdkghr(
                           var1, var11 + var10.left().x(), var13 - var10.left().y(), var11 + var10.tip().x(), var13 - var10.tip().y(), var20, var21
                        );
                        benumylyzzmtucdkghr(
                           var1, var11 + var10.right().x(), var13 - var10.right().y(), var11 + var10.tip().x(), var13 - var10.tip().y(), var20, var21
                        );
                     }
                  }
               }
            }
         }
      }
   }

   public bvirssefzjundvfevqr.bsxubcxqdnuuobulofm buyqnnfipfccvsmjvwp(int var1, int var2) {
      class_1041 var3 = this.bxlmatrogqhhngijwkl.method_22683();
      double var4 = bzymntlblsnqldtneim.bhvdvppnlbjgaonttre(0.5) * var3.method_4495();
      return new bvirssefzjundvfevqr.bsxubcxqdnuuobulofm(var1, var2, var3.method_4489(), var3.method_4506(), var4);
   }

   public bvirssefzjundvfevqr.bkctflqpmnptkckehdv bdyoawrbljahdmcyqqi(UUID var1) {
      bprnrggxkjavxdbroxw.benumylyzzmtucdkghr var2 = this.bfcpjdticdtmctwnpnu()
         ? (bprnrggxkjavxdbroxw.benumylyzzmtucdkghr)this.bfbjobicfirljdjhhvu.get(var1)
         : null;
      return var2 != null ? var2.name() : null;
   }

   public bvirssefzjundvfevqr.bfxqezogxjgsojjjzvw bzkstwxwvmfnbzwwxya(UUID var1) {
      bprnrggxkjavxdbroxw.benumylyzzmtucdkghr var2 = this.bfcpjdticdtmctwnpnu()
         ? (bprnrggxkjavxdbroxw.benumylyzzmtucdkghr)this.bfbjobicfirljdjhhvu.get(var1)
         : null;
      return var2 != null ? var2.placement() : null;
   }

   private bvirssefzjundvfevqr.bvvjsfohvxmiundfxqx bkctflqpmnptkckehdv(bvirssefzjundvfevqr.bsxubcxqdnuuobulofm var1) {
      class_4184 var2 = this.bxlmatrogqhhngijwkl.field_1773.method_19418();
      return new bvirssefzjundvfevqr.bvvjsfohvxmiundfxqx(
         var1,
         this.bpehjlhspalspfkgjes.matrix(),
         this.bpehjlhspalspfkgjes.camera(),
         var2.method_19330(),
         var2.method_19329(),
         (Integer)this.bxlmatrogqhhngijwkl.field_1690.method_41808().method_41753(),
         this.bxlmatrogqhhngijwkl.field_1690.method_31044()
      );
   }

   private void benumylyzzmtucdkghr(class_332 var1, int var2, int var3) {
      if (!this.bnhrhajtvgomydkgxut.isEmpty()) {
         bvirssefzjundvfevqr.bsxubcxqdnuuobulofm var4 = this.buyqnnfipfccvsmjvwp(var2, var3);
         bvirssefzjundvfevqr.bvvjsfohvxmiundfxqx var5 = this.bkctflqpmnptkckehdv(var4);
         boolean var6 = this.bsnderprpvqjrgdatwc();
         ArrayList var7 = new ArrayList();

         for (bprnrggxkjavxdbroxw.bvvjsfohvxmiundfxqx var9 : this.bnhrhajtvgomydkgxut.values()) {
            if (var9.decorations) {
               bvirssefzjundvfevqr.bfxqezogxjgsojjjzvw var10 = var4.follow(var5.projection(), var9.box, var5.camera());
               if (var10 != null) {
                  var7.add(new bprnrggxkjavxdbroxw.bsxubcxqdnuuobulofm(var9, var10));
               }
            }
         }

         if (!var7.isEmpty()) {
            var7.sort(
               Comparator.comparingInt(var0 -> var0.target().opacity > 0.0F ? 0 : 1)
                  .thenComparingDouble(var0 -> var0.target().distance)
                  .thenComparing(var0 -> var0.target().id)
            );
            class_327 var19 = var6 ? bxrvlhdblkyivcucihw.buildzptucejjuytrjl(18.0F) : null;
            class_327 var20 = var19 != null ? var19 : this.bxlmatrogqhhngijwkl.field_1772;
            Matrix3x2fStack var21 = var1.method_51448();

            for (int var11 = var7.size() - 1; var11 >= 0; var11--) {
               bprnrggxkjavxdbroxw.bsxubcxqdnuuobulofm var12 = (bprnrggxkjavxdbroxw.bsxubcxqdnuuobulofm)var7.get(var11);
               bprnrggxkjavxdbroxw.bvvjsfohvxmiundfxqx var13 = var12.target();
               bvirssefzjundvfevqr.bfxqezogxjgsojjjzvw var14 = var12.placement();
               var21.pushMatrix();

               try {
                  var21.translate(var14.x(), var14.y());
                  var21.scale(var14.scaleX(), var14.scaleY());
                  bvirssefzjundvfevqr.bkctflqpmnptkckehdv var15 = null;
                  if (var6) {
                     var15 = bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv(
                        var1, var20, this, var14.body(), var13.detail, var13.opacity, var13.frameOpacity, null, var14.canvas()
                     );
                  } else {
                     this.bkctflqpmnptkckehdv(var1, var13, var14.body(), false);
                  }

                  if (var13.opacity > 0.0F) {
                     this.bfbjobicfirljdjhhvu.put(var13.id, new bprnrggxkjavxdbroxw.benumylyzzmtucdkghr(var14, var15 != null ? var14.toGui(var15) : null));
                  }
               } finally {
                  var21.popMatrix();
               }
            }
         }
      }
   }

   private void bkctflqpmnptkckehdv(class_332 var1, bprnrggxkjavxdbroxw.bvvjsfohvxmiundfxqx var2, bvirssefzjundvfevqr.bkctflqpmnptkckehdv var3, boolean var4) {
      bxmdowyeecwedtuyzil.benumylyzzmtucdkghr var5 = var2.detail;
      bcudvbdttacvnqiwvuu.bkctflqpmnptkckehdv(
         var1,
         this.bxlmatrogqhhngijwkl.field_1772,
         this,
         var3,
         var5.name(),
         var5.mainHand(),
         var5.health(),
         var5.maximum(),
         var2.opacity,
         var2.boxColor,
         var2.fillColor,
         var4,
         false
      );
   }

   private boolean brtrqdjaojhkiehriqq(class_243 var1, class_243 var2) {
      return this.bxlmatrogqhhngijwkl
            .field_1687
            .method_17742(new class_3959(var1, var2, class_3960.field_23142, class_242.field_1348, this.bxlmatrogqhhngijwkl.field_1724))
            .method_17783()
         == class_240.field_1333;
   }

   private void bkctflqpmnptkckehdv(
      class_4587 var1, class_4597 var2, class_243 var3, class_243 var4, int var5, bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv var6, UUID var7
   ) {
      buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr var8 = this.bkctflqpmnptkckehdv(var3, var4, var6, var7);
      double var9 = this.bivnyzkvznapmfgeikj.bhjfvyxsgudcgswdbor() * 2.0;
      double var11 = this.byzeebwqkkrxfumhxtd.bhjfvyxsgudcgswdbor() * 2.0;
      buwpkpwkomhfqyhgzns.bkctflqpmnptkckehdv var13 = buwpkpwkomhfqyhgzns.bkctflqpmnptkckehdv(
         var8, var9, var11, var6.halfWidth() * 0.9, var6.halfHeight() * 0.9
      );
      if (var13 != null) {
         class_243 var14 = var3.method_1019(var6.forward().method_1021(2.0));
         class_243 var15 = bkctflqpmnptkckehdv(var14, var6.right(), var6.up(), var13.tip().x(), var13.tip().y());
         class_243 var16 = bkctflqpmnptkckehdv(var14, var6.right(), var6.up(), var13.left().x(), var13.left().y());
         class_243 var17 = bkctflqpmnptkckehdv(var14, var6.right(), var6.up(), var13.right().x(), var13.right().y());
         bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(
            var1, var2, List.of(var16, var15, var17), var5, Math.max(2.0F, (float)this.btldjiefvrdywqfqgkt.bhjfvyxsgudcgswdbor())
         );
      }
   }

   private buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr bkctflqpmnptkckehdv(class_243 var1, class_243 var2, bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv var3, UUID var4) {
      class_243 var5 = var2.method_1020(var1);
      buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr var6 = buwpkpwkomhfqyhgzns.bkctflqpmnptkckehdv(
         var5.method_1026(var3.right()),
         var5.method_1026(var3.up()),
         var5.method_1026(var3.forward()),
         (buwpkpwkomhfqyhgzns.benumylyzzmtucdkghr)this.bvowxgalpthbmwaatfh.get(var4)
      );
      if (var6 != null) {
         this.bvowxgalpthbmwaatfh.put(var4, var6);
      }

      return var6;
   }

   private boolean bkctflqpmnptkckehdv(class_238 var1, bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv var2) {
      return var2.frustum().method_23093(var1);
   }

   private bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv bokpsualpwyfjcxbdyk() {
      class_243 var1 = this.bsxubcxqdnuuobulofm(0.0F, 0.0F, -1.0F);
      class_243 var2 = this.bsxubcxqdnuuobulofm(0.0F, 1.0F, 0.0F);
      class_243 var3 = this.bsxubcxqdnuuobulofm(1.0F, 0.0F, 0.0F);
      class_243 var4 = this.bxlmatrogqhhngijwkl.field_1773.method_19418().method_71156();
      Matrix4f var5 = this.bpehjlhspalspfkgjes != null ? new Matrix4f(this.bpehjlhspalspfkgjes.matrix()) : blzwjbidsahzvdrmsfc.bkxuwhhzqafbbdtxsec();
      class_4604 var6 = new class_4604(new Matrix4f(), var5);
      var6.method_23088(var4.field_1352, var4.field_1351, var4.field_1350);
      Matrix4f var7 = new Matrix4f(var5).mul(blzwjbidsahzvdrmsfc.bouleepqclkwuvrubig().invert());
      double var8 = -2.0 * var7.m23() + var7.m33();
      double var10 = (var8 - Math.abs(-2.0 * var7.m20() + var7.m30())) / Math.abs(var7.m00());
      double var12 = (var8 - Math.abs(-2.0 * var7.m21() + var7.m31())) / Math.abs(var7.m11());
      return new bprnrggxkjavxdbroxw.bkctflqpmnptkckehdv(var1, var2, var3, var6, var10, var12);
   }

   private class_243 bsxubcxqdnuuobulofm(float var1, float var2, float var3) {
      Vector3f var4 = this.bxlmatrogqhhngijwkl.field_1773.method_19418().method_23767().transform(new Vector3f(var1, var2, var3));
      return new class_243(var4.x, var4.y, var4.z);
   }

   private static class_243 bkctflqpmnptkckehdv(class_243 var0, class_243 var1, class_243 var2, double var3, double var5) {
      return var0.method_1019(var1.method_1021(var3)).method_1019(var2.method_1021(var5));
   }

   private static void benumylyzzmtucdkghr(class_332 var0, double var1, double var3, double var5, double var7, int var9, int var10) {
      double var11 = var5 - var1;
      double var13 = var7 - var3;
      double var15 = Math.hypot(var11, var13);
      if (!(var15 <= 0.0)) {
         int var17 = Math.max(1, var9);
         Matrix3x2fStack var18 = var0.method_51448();
         var18.pushMatrix();

         try {
            var18.translate((float)var1, (float)var3);
            var18.rotate((float)Math.atan2(var13, var11));
            var18.translate(0.0F, -var17 / 2.0F);
            var18.scale((float)var15, 1.0F);
            var0.method_25294(0, 0, 1, var17, var10);
         } finally {
            var18.popMatrix();
         }
      }
   }

   private int bkctflqpmnptkckehdv(float var1, int var2) {
      int var3 = bgcwxjkavapwgrndxbe.bvgzgwrclrwtmyyzdmz(
         this.bpcxheziqshkoxnlwhi.bpvqghyyqcbnbqxnzhb(), this.bpcxheziqshkoxnlwhi.bdbvqfgrrnlykvtdejv(), this.bpcxheziqshkoxnlwhi.bceshbgawqaxmizvrdy(), var1
      );
      return this.bbqzqlmtcdormreqkhd.bmwcsftxhkayxvxszyk()
         ? bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var3, Math.floorMod(var2, 12) * 15.0, this.bomdxtspzsncvbugbbo.bhjfvyxsgudcgswdbor(), var1)
         : var3;
   }

   private void bkctflqpmnptkckehdv(class_4587 var1, class_4597 var2, class_238 var3, class_243 var4, int var5, int var6, int var7, boolean var8, boolean var9) {
      if (this.bgypsdabxkddgmixipy.bmwcsftxhkayxvxszyk() && var9) {
         this.bkctflqpmnptkckehdv(var1, var2, var4, var7);
      }
   }

   private void bkctflqpmnptkckehdv(class_4587 var1, class_4597 var2, class_243 var3, int var4) {
      float var5 = class_9848.method_61320(var4) / 255.0F;
      int var6 = this.bfkfdzpgzcccqllllno.bmwcsftxhkayxvxszyk() ? bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var4, var5 * 0.08F) : var4;
      bgcwxjkavapwgrndxbe.bkctflqpmnptkckehdv(var1, var2, var3, var6, var4, (float)this.boftlcbyxqvywlvlsut.bhjfvyxsgudcgswdbor());
   }

   public boolean bkkwfcquxgundvotqpx() {
      return this.bpeyqicsadcjbodyxqj.bmwcsftxhkayxvxszyk();
   }

   public static bprnrggxkjavxdbroxw bvazrrsbjmxoignupan() {
      return beqtiewpthjakkotddt;
   }

   private boolean bufeiiffgzvxmliqgms() {
      return this.bbbzysyrfkukkswyuip.bzasaihdbjxonxhsoky("Custom");
   }

   public boolean bsnderprpvqjrgdatwc() {
      return !this.bufeiiffgzvxmliqgms();
   }

   public void btduwmbnwoezimthojt() {
      this.bbbzysyrfkukkswyuip.bxlrbwggitbjmynjyzm("Minimal");
   }

   public bxmdowyeecwedtuyzil bdaglgwmuxvjbbxzfsk() {
      return this.byepkhcsmmxqruwnadf;
   }

   public boolean bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx var1, bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw var2) {
      if (var2 == bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw.FRIENDS) {
         return this.byepkhcsmmxqruwnadf.bsxubcxqdnuuobulofm(var2).bfxqezogxjgsojjjzvw(var1);
      } else {
         return switch (var1) {
            case FRAME -> this.bpeyqicsadcjbodyxqj.bmwcsftxhkayxvxszyk();
            case NAME -> this.bssscwsxzxaergynhka.bmwcsftxhkayxvxszyk();
            case HEALTH -> this.bevoxeqqozekzdsgwpo.bmwcsftxhkayxvxszyk();
            case MAIN_HAND -> this.banyqpqrkffqqqdsdoe.bmwcsftxhkayxvxszyk();
            case OFFHAND -> this.boqziqnfbybylsaqdvh.bmwcsftxhkayxvxszyk();
            case ARMOR -> this.bhmjljbptkqzdgkckss.bmwcsftxhkayxvxszyk();
            case DISTANCE -> this.bgyhxqbpwaaqllxlmmg.bmwcsftxhkayxvxszyk();
            case PING, SHIFTING, POP_COUNTER, COOLDOWNS -> this.byepkhcsmmxqruwnadf.bsxubcxqdnuuobulofm(var2).bfxqezogxjgsojjjzvw(var1);
         };
      }
   }

   public void benumylyzzmtucdkghr(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx var1, bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw var2) {
      if (var2 == bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw.FRIENDS) {
         this.byepkhcsmmxqruwnadf.bsxubcxqdnuuobulofm(var2).bvvjsfohvxmiundfxqx(var1);
      } else {
         switch (var1) {
            case FRAME:
               this.bpeyqicsadcjbodyxqj.bcrjzecsrhrdfmjliwi();
               break;
            case NAME:
               this.bssscwsxzxaergynhka.bcrjzecsrhrdfmjliwi();
               break;
            case HEALTH:
               this.bevoxeqqozekzdsgwpo.bcrjzecsrhrdfmjliwi();
               break;
            case MAIN_HAND:
               this.banyqpqrkffqqqdsdoe.bcrjzecsrhrdfmjliwi();
               break;
            case OFFHAND:
               this.boqziqnfbybylsaqdvh.bcrjzecsrhrdfmjliwi();
               break;
            case ARMOR:
               this.bhmjljbptkqzdgkckss.bcrjzecsrhrdfmjliwi();
               break;
            case DISTANCE:
               this.bgyhxqbpwaaqllxlmmg.bcrjzecsrhrdfmjliwi();
               break;
            case PING:
            case SHIFTING:
            case POP_COUNTER:
            case COOLDOWNS:
               this.byepkhcsmmxqruwnadf.bsxubcxqdnuuobulofm(var2).bvvjsfohvxmiundfxqx(var1);
         }
      }
   }

   public String bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw var1) {
      return var1 == bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw.FRIENDS
         ? this.byepkhcsmmxqruwnadf.bsxubcxqdnuuobulofm(var1).bgurehwjjikptklrpwb()
         : this.bdrqmkldolyckwvryci.bftnhtyrririhlmzfns();
   }

   public void benumylyzzmtucdkghr(bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw var1) {
      if (var1 == bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw.FRIENDS) {
         this.byepkhcsmmxqruwnadf.bsxubcxqdnuuobulofm(var1).bwhlpqkksquimlmqtfy();
      } else {
         this.bdrqmkldolyckwvryci.bttayomqqdisfawluxa();
      }
   }

   private bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw byrvqokxuminwmkfmqs(class_1297 var1) {
      return this.bsnderprpvqjrgdatwc() && com.bulletclient.client.module.modules.misc.bgwhwihbukxgcmfkmlw.bguzchkgaerlcaaekld(var1)
         ? bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw.FRIENDS
         : bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw.ENEMIES;
   }

   public void bsxubcxqdnuuobulofm(class_1297 var1, int var2) {
      if (this.blnkycjhotsdbmeggss()
         && var1 instanceof class_1657 var3
         && var3 != this.bxlmatrogqhhngijwkl.field_1724
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bijshccpeeokgcyrfjs.batqmzqcbmuzfjtbnmu(this.bxlmatrogqhhngijwkl.method_1562(), this.bxlmatrogqhhngijwkl.field_1687)) {
         bsmtgtulcwfvyfyzmlv.bsxubcxqdnuuobulofm var4 = new bsmtgtulcwfvyfyzmlv.bsxubcxqdnuuobulofm(
            var3.method_5667(), var3.method_5628(), var3.method_5477().getString(), bsmtgtulcwfvyfyzmlv.bvvjsfohvxmiundfxqx.PLAYER, false
         );
         this.bijshccpeeokgcyrfjs.bkctflqpmnptkckehdv(var2, var4, false, false);
      }
   }

   public bxmdowyeecwedtuyzil.benumylyzzmtucdkghr bkctflqpmnptkckehdv(class_742 var1, String var2, double var3, double var5) {
      return this.bkctflqpmnptkckehdv(var1, var2, var3, var5, this.byrvqokxuminwmkfmqs(var1), true);
   }

   private bxmdowyeecwedtuyzil.benumylyzzmtucdkghr bkctflqpmnptkckehdv(
      class_742 var1, String var2, double var3, double var5, bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw var7, boolean var8
   ) {
      boolean var9 = this.bsnderprpvqjrgdatwc();
      class_634 var10 = this.bxlmatrogqhhngijwkl.method_1562();
      int var11 = var9
            && this.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.POP_COUNTER, var7)
            && this.bijshccpeeokgcyrfjs.batqmzqcbmuzfjtbnmu(var10, this.bxlmatrogqhhngijwkl.field_1687)
         ? this.bijshccpeeokgcyrfjs.bupjcdexpmkvgzzrtxp(var1.method_5667())
         : 0;
      if (!var8) {
         return new bxmdowyeecwedtuyzil.benumylyzzmtucdkghr(
            "", "", "", List.of(), var3, var5, var1.method_6063(), var7, "", "", var11, List.of(), null, class_1799.field_8037, class_1799.field_8037
         );
      } else {
         boolean var12 = var9
            ? this.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.MAIN_HAND, var7)
            : this.bjeztfpnimttjpahdcg.bmwcsftxhkayxvxszyk();
         class_1799 var13 = var12 ? var1.method_6047() : class_1799.field_8037;
         class_1799 var14 = var9 && this.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.OFFHAND, var7)
            ? var1.method_6079()
            : class_1799.field_8037;
         String var15 = bsyfbbcmziiejvzepzp(var13);
         String var16 = bsyfbbcmziiejvzepzp(var14);
         Object var17 = List.of();
         if (var9 && this.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.ARMOR, var7)) {
            var17 = new ArrayList(brzgtyqpgqqahilnxgo.size());

            for (class_1304 var19 : brzgtyqpgqqahilnxgo) {
               class_1799 var20 = var1.method_6118(var19);
               if (!var20.method_7960()) {
                  int var21 = var20.method_7936();
                  String var22 = var21 > 0 ? Math.round(100.0 * Math.max(0.0, 1.0 - (double)var20.method_7919() / var21)) + "%" : "-";
                  var17.add(new bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv(var20, var22));
               }
            }
         }

         class_640 var23 = var9 && this.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.PING, var7) && var10 != null
            ? var10.method_2871(var1.method_5667())
            : null;
         String var24 = var23 != null && var23.method_2959() >= 0 ? var23.method_2959() + " ms" : "";
         String var25 = var9 && this.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.SHIFTING, var7)
            ? (var1.method_18276() ? "Sneaking" : "Standing")
            : "";
         class_2960 var26 = var9 && this.byepkhcsmmxqruwnadf.bsxubcxqdnuuobulofm(var7).biitcyrefznlujeymqq() && !var2.isEmpty()
            ? var1.method_52814().comp_1626().comp_3627()
            : null;
         List var27 = var9 && this.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.COOLDOWNS, var7) ? this.bqvfnbleutdmpguxhqn(var1) : List.of();
         return new bxmdowyeecwedtuyzil.benumylyzzmtucdkghr(
            var2,
            var15,
            var16,
            (List<bxmdowyeecwedtuyzil.bkctflqpmnptkckehdv>)var17,
            var3,
            var5,
            var1.method_6063(),
            var7,
            var24,
            var25,
            var11,
            var27,
            var26,
            var13,
            var14
         );
      }
   }

   private List<String> bqvfnbleutdmpguxhqn(class_742 var1) {
      if (var1 == this.bxlmatrogqhhngijwkl.field_1724 && this.bxlmatrogqhhngijwkl.field_1724 != null) {
         class_1796 var2 = this.bxlmatrogqhhngijwkl.field_1724.method_7357();
         ArrayList var3 = new ArrayList(2);

         for (class_1799 var5 : List.of(var1.method_6047(), var1.method_6079())) {
            if (!var5.method_7960() && var2.method_7904(var5)) {
               int var6 = Math.round(100.0F * var2.method_7905(var5, 0.0F));
               String var7 = var5.method_7964().getString() + " " + var6 + "%";
               if (!var3.contains(var7)) {
                  var3.add(var7);
               }
            }
         }

         return var3;
      } else {
         return List.of();
      }
   }

   private static String bsyfbbcmziiejvzepzp(class_1799 var0) {
      return var0.method_7960() ? "" : var0.method_7964().getString();
   }

   public boolean bwyhhlsrdzkmlsrmhws() {
      return true;
   }

   public boolean bsltpkbesimljnqssit() {
      return this.bpeyqicsadcjbodyxqj.bmwcsftxhkayxvxszyk() && this.bzdqjppfvugwvvtkeye.bmwcsftxhkayxvxszyk();
   }

   public boolean bkvffscfwyrozdqbsko() {
      return this.bzdqjppfvugwvvtkeye.bmwcsftxhkayxvxszyk();
   }

   public int bylqppvrivjcegolaag(float var1) {
      return class_9848.method_61324(
         Math.round(Math.clamp(var1, 0.0F, 1.0F) * 255.0F),
         Math.round(this.bmkqjdvoiipdhokzycj.bpvqghyyqcbnbqxnzhb() * 255.0F),
         Math.round(this.bmkqjdvoiipdhokzycj.bdbvqfgrrnlykvtdejv() * 255.0F),
         Math.round(this.bmkqjdvoiipdhokzycj.bceshbgawqaxmizvrdy() * 255.0F)
      );
   }

   public String btejupasbixlvxxuvxs() {
      return this.burizezqgneqanfycow.bftnhtyrririhlmzfns();
   }

   public void bnsscseeihlhsaogcxy(String var1) {
      this.burizezqgneqanfycow.bxlrbwggitbjmynjyzm(var1);
   }

   public void bhystmpyjlfkuxhafng() {
      this.burizezqgneqanfycow.bttayomqqdisfawluxa();
   }

   public double btfyiecfgjdmfqbdyuh() {
      return this.bsumkkapfiijgjxwwdm.bhjfvyxsgudcgswdbor();
   }

   public double bbqhavhgzxkiexfmrsu() {
      return this.bufeiiffgzvxmliqgms()
         ? this.btldjiefvrdywqfqgkt.bhjfvyxsgudcgswdbor()
         : this.byepkhcsmmxqruwnadf.bsxubcxqdnuuobulofm(bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw.ENEMIES).bewcandxznpbobtmfqm();
   }

   public boolean bzsjisbkxakgrrfnqwh() {
      return this.bssscwsxzxaergynhka.bmwcsftxhkayxvxszyk();
   }

   public boolean bsufvdfcyjejpqksfne() {
      return this.bufeiiffgzvxmliqgms() ? this.bjeztfpnimttjpahdcg.bmwcsftxhkayxvxszyk() : this.banyqpqrkffqqqdsdoe.bmwcsftxhkayxvxszyk();
   }

   public boolean bxupjwhopfmoljflmka() {
      return this.bxguapkiqtxrmdfbpnd.bmwcsftxhkayxvxszyk();
   }

   public String buqzxenrpjauuayggxs() {
      return this.bufeiiffgzvxmliqgms()
         ? this.bzbykzurtijrkacycay.bftnhtyrririhlmzfns()
         : (this.bevoxeqqozekzdsgwpo.bmwcsftxhkayxvxszyk() ? this.bdrqmkldolyckwvryci.bftnhtyrririhlmzfns() : "Off");
   }

   public float bbnwpmemyqficfxgmer() {
      return (float)this.bgegfplhdrthxofencc.bhjfvyxsgudcgswdbor() * (this.bufeiiffgzvxmliqgms() ? 1.0F : 0.95F);
   }

   private boolean bfxqezogxjgsojjjzvw(bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw var1) {
      if (!this.bufeiiffgzvxmliqgms()) {
         for (bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx var5 : bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.values()) {
            if (this.bkctflqpmnptkckehdv(var5, var1)) {
               return true;
            }
         }

         return false;
      } else {
         return this.bssscwsxzxaergynhka.bmwcsftxhkayxvxszyk()
            || this.bjeztfpnimttjpahdcg.bmwcsftxhkayxvxszyk()
            || !this.bzbykzurtijrkacycay.bzasaihdbjxonxhsoky("Off")
            || this.bpeyqicsadcjbodyxqj.bmwcsftxhkayxvxszyk() && this.bwyhhlsrdzkmlsrmhws();
      }
   }

   private boolean bowcxqfcmiqxuqqpbbc(class_1657 var1) {
      return var1 != this.bxlmatrogqhhngijwkl.field_1724
         && var1.method_5805()
         && !var1.method_5767()
         && !var1.method_7325()
         && (!this.batgunqwixwgpbvaoyf.bmwcsftxhkayxvxszyk() || this.bxlmatrogqhhngijwkl.field_1724.method_7256(var1));
   }

   public boolean befdkyxdvwlsgqbwruu(class_1657 var1) {
      if (this.blnkycjhotsdbmeggss()
         && this.bxlmatrogqhhngijwkl.field_1687 != null
         && this.bxlmatrogqhhngijwkl.field_1724 != null
         && this.bxlmatrogqhhngijwkl.field_1755 == null
         && !this.bxlmatrogqhhngijwkl.field_1690.field_1842
         && this.bowcxqfcmiqxuqqpbbc(var1)) {
         bxmdowyeecwedtuyzil.bfxqezogxjgsojjjzvw var2 = this.byrvqokxuminwmkfmqs(var1);
         if (this.bsnderprpvqjrgdatwc()) {
            bxmdowyeecwedtuyzil.bsxubcxqdnuuobulofm var3 = this.byepkhcsmmxqruwnadf.bsxubcxqdnuuobulofm(var2);
            if (!this.bkctflqpmnptkckehdv(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.NAME, var2)
               || !var3.bfxdbajhgtvowinbjtr()
               || var3.benumylyzzmtucdkghr(bxmdowyeecwedtuyzil.bvvjsfohvxmiundfxqx.NAME).opacity().bhjfvyxsgudcgswdbor() <= 0.0) {
               return false;
            }
         } else if (!this.bssscwsxzxaergynhka.bmwcsftxhkayxvxszyk()) {
            return false;
         }

         brdmrfeixepxqautxdi var19 = brdmrfeixepxqautxdi.bhngdqnrfdocvdcxepc();
         if (var19 != null && var19.bobwzwehhhdsnmvhjhg(var1)) {
            return false;
         } else {
            class_243 var4 = var1.method_30950(this.bxlmatrogqhhngijwkl.method_61966().method_60637(false));
            double var5 = var1.method_17681() * 0.5;
            double var7 = var1.method_17682();
            class_243 var9 = var4.method_1031(0.0, var7 * 0.5, 0.0);
            class_243 var10 = this.bxlmatrogqhhngijwkl.field_1773.method_19418().method_71156();
            double var11 = var10.method_1022(var9);
            boolean var13 = this.bsnderprpvqjrgdatwc() || this.bwyhhlsrdzkmlsrmhws();
            if ((!(this.bbplbgvttkqmxbamvhl.bhjfvyxsgudcgswdbor() > 0.0) || !(var11 > this.bbplbgvttkqmxbamvhl.bhjfvyxsgudcgswdbor()))
               && (var13 || !(this.bekgbmwktjvzquiyqnb.bhjfvyxsgudcgswdbor() <= 0.0))) {
               class_238 var14 = new class_238(
                  var4.field_1352 - var5, var4.field_1351, var4.field_1350 - var5, var4.field_1352 + var5, var4.field_1351 + var7, var4.field_1350 + var5
               );
               Matrix4f var15 = blzwjbidsahzvdrmsfc.bkxuwhhzqafbbdtxsec();
               int var16 = this.bxlmatrogqhhngijwkl.method_22683().method_4486();
               int var17 = this.bxlmatrogqhhngijwkl.method_22683().method_4502();
               boolean var18 = bvirssefzjundvfevqr.bkctflqpmnptkckehdv(var15, var14, var10, var16, var17) != null;
               return !var18 ? false : this.bakhsqopmlsyqbncbxv.bmwcsftxhkayxvxszyk() || this.brtrqdjaojhkiehriqq(var10, var9);
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public void bvophianfmxfommakaa(boolean var1) {
      this.bpeyqicsadcjbodyxqj.bdyoawrbljahdmcyqqi(var1);
   }

   public boolean bzjrjullzniqtnqjcgm() {
      return this.bgypsdabxkddgmixipy.bmwcsftxhkayxvxszyk();
   }

   public void bxqegnymqbwnrqvpjqo(boolean var1) {
      this.bgypsdabxkddgmixipy.bdyoawrbljahdmcyqqi(var1);
   }

   public boolean bsiuraufwfeptxipayk() {
      return this.bfkfdzpgzcccqllllno.bmwcsftxhkayxvxszyk();
   }

   public double bsspbyrqvskpdcelmuf() {
      return this.boftlcbyxqvywlvlsut.bhjfvyxsgudcgswdbor();
   }

   public float bpvqghyyqcbnbqxnzhb() {
      return this.bpcxheziqshkoxnlwhi.bpvqghyyqcbnbqxnzhb();
   }

   public float bdbvqfgrrnlykvtdejv() {
      return this.bpcxheziqshkoxnlwhi.bdbvqfgrrnlykvtdejv();
   }

   public float bceshbgawqaxmizvrdy() {
      return this.bpcxheziqshkoxnlwhi.bceshbgawqaxmizvrdy();
   }

   public float brtixwuugpeqffqgnkg() {
      return (float)this.bekgbmwktjvzquiyqnb.bhjfvyxsgudcgswdbor();
   }

   public int bkctflqpmnptkckehdv(double var1, float var3, String var4) {
      return switch (var4) {
         case "Tracer" -> this.benumylyzzmtucdkghr(0, var1, var3);
         case "Tracker" -> this.bkctflqpmnptkckehdv(0, var1, var3);
         default -> this.bfxqezogxjgsojjjzvw(0, var1, var3);
      };
   }

   public void bgwhwihbukxgcmfkmlw(float var1, float var2, float var3) {
      this.bpcxheziqshkoxnlwhi.bsxubcxqdnuuobulofm(var1);
      this.bpcxheziqshkoxnlwhi.bgwhwihbukxgcmfkmlw(var2);
      this.bpcxheziqshkoxnlwhi.brtrqdjaojhkiehriqq(var3);
   }

   private record benumylyzzmtucdkghr(bvirssefzjundvfevqr.bfxqezogxjgsojjjzvw placement, bvirssefzjundvfevqr.bkctflqpmnptkckehdv name) {
   }

   private static final class bfxqezogxjgsojjjzvw {
      float bhyygzucztmwmmojtge;
      class_238 bufyguxjkwppsmafrkq;
      class_243 center;
      boolean bwvuvqhpijcomhccswm;
      bprnrggxkjavxdbroxw.bvvjsfohvxmiundfxqx btcfroxcogeljwxails;
   }

   private record bkctflqpmnptkckehdv(class_243 forward, class_243 up, class_243 right, class_4604 frustum, double halfWidth, double halfHeight) {
   }

   private record bsxubcxqdnuuobulofm(bprnrggxkjavxdbroxw.bvvjsfohvxmiundfxqx target, bvirssefzjundvfevqr.bfxqezogxjgsojjjzvw placement) {
   }

   private record bvvjsfohvxmiundfxqx(
      UUID id,
      class_238 box,
      class_243 center,
      double distance,
      float opacity,
      float frameOpacity,
      int boxColor,
      int fillColor,
      bxmdowyeecwedtuyzil.benumylyzzmtucdkghr detail,
      boolean decorations
   ) {
   }
}
