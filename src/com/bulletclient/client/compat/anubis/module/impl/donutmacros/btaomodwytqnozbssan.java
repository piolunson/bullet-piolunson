package com.bulletclient.client.compat.anubis.module.impl.donutmacros;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2596;
import net.minecraft.class_310;
import net.minecraft.class_7439;
import net.minecraft.class_746;

@Environment(EnvType.CLIENT)
public final class btaomodwytqnozbssan extends com.bulletclient.client.compat.anubis.module.bkctflqpmnptkckehdv {
   private static final Pattern bfuisouscdsqjebgijf = Pattern.compile("^you need to wait another ([\\d.]+) seconds? to execute a command");
   private static final Pattern buwkfnpolylvnodmqxw = Pattern.compile("\\.?[A-Za-z0-9_]{1,16}");
   private final com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn bqbgeaeoacrfzjohqnm = this.bkctflqpmnptkckehdv(
      "command", new com.bulletclient.client.compat.anubis.module.setting.bqvfnbleutdmpguxhqn("Command", "tpa", "tpa", "tpahere")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi bvzdhihqccmybhekazd = this.bkctflqpmnptkckehdv(
      "player", new com.bulletclient.client.compat.anubis.module.setting.bdyoawrbljahdmcyqqi("Player", "").byfbkffefszbolnfgdo("Player name")
   );
   private final com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz bpegilxiikgifwcyfam = this.bkctflqpmnptkckehdv(
      "interval", new com.bulletclient.client.compat.anubis.module.setting.bvgzgwrclrwtmyyzdmz("Interval (s)", 1.0F, 0.25F, 60.0F).bvgzgwrclrwtmyyzdmz(0.25F)
   );
   private final bobwzwehhhdsnmvhjhg bhpkkcxfsqppbedaxcp = new bobwzwehhhdsnmvhjhg(this);
   private volatile long blpuvgkdqimucwhvzad;
   private long bbvhynglibkjccemvnd;
   private int bckiukythwjhnbwpjoh;

   public btaomodwytqnozbssan() {
      super(
         "tp-macro",
         "Tp Macro",
         "Sends /tpa or /tpahere to one player on a timer.",
         com.bulletclient.client.compat.anubis.module.bfxqezogxjgsojjjzvw.bcuesxoifukoikdxaqm
      );
      this.brxpnmzptdkxjeztnus();
      this.bvzdhihqccmybhekazd.bxjhfenqzeprzohqnlr();
   }

   @Override
   public boolean bhobugchdsaaunxcako() {
      return false;
   }

   @Override
   public void bjxdqckuiesknxsfats() {
      String var1 = this.bvzdhihqccmybhekazd.bftnhtyrririhlmzfns().trim();
      if (!buwkfnpolylvnodmqxw.matcher(var1).matches()) {
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
            this, com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya().bssjifcbliuubueddkh("Set a valid Player name first.")
         );
         this.blyosljivckuietwish();
      } else {
         this.bhpkkcxfsqppbedaxcp.bobwzwehhhdsnmvhjhg();
         this.blpuvgkdqimucwhvzad = 0L;
         this.bbvhynglibkjccemvnd = 0L;
         this.bckiukythwjhnbwpjoh = 0;
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
            this,
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .bgwhwihbukxgcmfkmlw("Sending ")
               .bgwhwihbukxgcmfkmlw("/" + this.bqbgeaeoacrfzjohqnm.bftnhtyrririhlmzfns() + " " + var1)
               .bgwhwihbukxgcmfkmlw(" every ")
               .bgwhwihbukxgcmfkmlw(this.bpegilxiikgifwcyfam.bplqzitsvjxtbyiqjgk() + "s")
               .bgwhwihbukxgcmfkmlw(".")
         );
      }
   }

   @Override
   public void bcebykedvxwksxbvczp() {
      this.bhpkkcxfsqppbedaxcp.bobwzwehhhdsnmvhjhg();
      this.blpuvgkdqimucwhvzad = 0L;
      this.bbvhynglibkjccemvnd = 0L;
      this.bckiukythwjhnbwpjoh = 0;
      bhchzcpptyvoksmewkr.bhchzcpptyvoksmewkr(this);
      if (this.blnkycjhotsdbmeggss()) {
         this.setEnabled(false);
      }
   }

   @Override
   public void bucesqkqtpivjgfahau() {
      if (this.bckiukythwjhnbwpjoh > 0) {
         com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(
            this,
            com.bulletclient.client.compat.anubis.chat.bkctflqpmnptkckehdv.bzkstwxwvmfnbzwwxya()
               .bgwhwihbukxgcmfkmlw("Sent ")
               .bgwhwihbukxgcmfkmlw(this.bckiukythwjhnbwpjoh)
               .bgwhwihbukxgcmfkmlw(this.bckiukythwjhnbwpjoh == 1 ? " request." : " requests.")
         );
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onPacket(com.bulletclient.client.compat.anubis.event.impl.bvgzgwrclrwtmyyzdmz var1) {
      class_2596 var3 = var1.bvnzeoacxveukyzsydh;
      class_7439 var2;
      if (var3 instanceof class_7439 && (var2 = (class_7439)var3).comp_763() != null) {
         Matcher var4 = bfuisouscdsqjebgijf.matcher(bduerghvnfxovuowvek.normalize(var2.comp_763().getString()));
         if (var4.find()) {
            try {
               this.blpuvgkdqimucwhvzad = System.currentTimeMillis() + (long)Math.ceil(Math.min(30.0, Double.parseDouble(var4.group(1))) * 1000.0) + 80L;
            } catch (NumberFormatException var6) {
            }
         }
      }
   }

   @com.bulletclient.client.compat.anubis.event.bsxubcxqdnuuobulofm
   public void onTick(com.bulletclient.client.compat.anubis.event.impl.bzkstwxwvmfnbzwwxya var1) {
      class_310 var2 = class_310.method_1551();
      class_746 var3 = var2.field_1724;
      if (var3 != null && var2.method_1562() != null && !var3.method_29504()) {
         this.bhpkkcxfsqppbedaxcp.bdyoawrbljahdmcyqqi(var2);
         long var4 = System.currentTimeMillis();
         if (var4 >= this.bbvhynglibkjccemvnd && var4 >= this.blpuvgkdqimucwhvzad) {
            com.bulletclient.client.compat.anubis.util.bduerghvnfxovuowvek.bkctflqpmnptkckehdv(
               this, var3.field_3944, this.bqbgeaeoacrfzjohqnm.bftnhtyrririhlmzfns() + " " + this.bvzdhihqccmybhekazd.bftnhtyrririhlmzfns().trim()
            );
            this.bhpkkcxfsqppbedaxcp.bftfkmpvfddwgqekpzz();
            this.bckiukythwjhnbwpjoh++;
            this.bbvhynglibkjccemvnd = var4 + (long)(this.bpegilxiikgifwcyfam.bxnuxyapljbjsoudumb() * 1000.0F);
         }
      }
   }
}
