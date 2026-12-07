package com.bulletclient.client.compat.anubis.event;

import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class bvgzgwrclrwtmyyzdmz<E extends bfxqezogxjgsojjjzvw> {
   protected final bdyoawrbljahdmcyqqi<E> bvkwmhzeisgjkjysjrl = new bdyoawrbljahdmcyqqi<>();
   private final String brxpnmzptdkxjeztnus;

   public bvgzgwrclrwtmyyzdmz() {
      this("unnamed");
   }

   public bvgzgwrclrwtmyyzdmz(String var1) {
      this.brxpnmzptdkxjeztnus = var1;
   }

   public final String name() {
      return this.brxpnmzptdkxjeztnus;
   }

   public void benumylyzzmtucdkghr(btewvctgzwuxdhjclwb<E> var1) {
      this.bvkwmhzeisgjkjysjrl.benumylyzzmtucdkghr(var1);
   }

   public void bfxqezogxjgsojjjzvw(btewvctgzwuxdhjclwb<E> var1) {
      this.bvkwmhzeisgjkjysjrl.bfxqezogxjgsojjjzvw(var1);
   }

   public btewvctgzwuxdhjclwb<E> bkctflqpmnptkckehdv(Object var1, Consumer<E> var2) {
      return this.bkctflqpmnptkckehdv(var1, bjbuqboszjjecjhwvtr.PRE, bqvfnbleutdmpguxhqn.NORMAL, var2);
   }

   public btewvctgzwuxdhjclwb<E> bkctflqpmnptkckehdv(Object var1, bqvfnbleutdmpguxhqn var2, Consumer<E> var3) {
      return this.bkctflqpmnptkckehdv(var1, bjbuqboszjjecjhwvtr.PRE, var2, var3);
   }

   public btewvctgzwuxdhjclwb<E> bkctflqpmnptkckehdv(Object var1, bjbuqboszjjecjhwvtr var2, bqvfnbleutdmpguxhqn var3, Consumer<E> var4) {
      btewvctgzwuxdhjclwb var5 = new btewvctgzwuxdhjclwb<>(this, var2, var3, var1, var4);
      this.benumylyzzmtucdkghr(var5);
      return var5;
   }

   public boolean bvdpwmeksstpuskuqac() {
      return this.bvkwmhzeisgjkjysjrl.bzmjafghqhyoewxwcdt().length != 0;
   }

   public boolean bhvdvppnlbjgaonttre() {
      return this.bvkwmhzeisgjkjysjrl.bszckwcugsbsuzhekpq().length != 0;
   }

   public boolean bylqppvrivjcegolaag() {
      return this.bvdpwmeksstpuskuqac() || this.bhvdvppnlbjgaonttre();
   }

   public final void bvvjsfohvxmiundfxqx(E var1) {
      this.benumylyzzmtucdkghr((E)var1);
   }

   public void benumylyzzmtucdkghr(E var1) {
      this.bvkwmhzeisgjkjysjrl.benumylyzzmtucdkghr((E)var1);
   }

   public void bkctflqpmnptkckehdv(E var1) {
      this.bvkwmhzeisgjkjysjrl.bkctflqpmnptkckehdv((E)var1);
   }
}
