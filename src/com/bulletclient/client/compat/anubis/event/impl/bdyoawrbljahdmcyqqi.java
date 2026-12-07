package com.bulletclient.client.compat.anubis.event.impl;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_4604;

@Environment(EnvType.CLIENT)
public final class bdyoawrbljahdmcyqqi extends com.bulletclient.client.compat.anubis.event.bfxqezogxjgsojjjzvw {
   public static final com.bulletclient.client.compat.anubis.event.bvgzgwrclrwtmyyzdmz<bdyoawrbljahdmcyqqi> TYPE = new com.bulletclient.client.compat.anubis.event.bvgzgwrclrwtmyyzdmz<>(
      "Render3DEvent"
   );
   public float bnrixwrapfitbahpkvn;
   public class_4604 bcrzzofeumkoltukdab;
   private static final bdyoawrbljahdmcyqqi buqnhhqfbobpqigaewe = new bdyoawrbljahdmcyqqi();
   private static boolean bixdjmcqmjqfaeqceiz;
   private static long bympmmfejkiupmgcybq;
   private static long bgzuybapmtnvyoriaaq;

   private bdyoawrbljahdmcyqqi() {
   }

   public static void bfxqezogxjgsojjjzvw(float var0) {
      bkctflqpmnptkckehdv(var0, null);
   }

   public static void bkctflqpmnptkckehdv(float var0, class_4604 var1) {
      if (!TYPE.bylqppvrivjcegolaag()) {
         bgzuybapmtnvyoriaaq = 0L;
      } else if (bixdjmcqmjqfaeqceiz) {
         throw new IllegalStateException("Render3DEvent cannot be nested");
      } else {
         bixdjmcqmjqfaeqceiz = true;
         long var2 = System.nanoTime();
         buqnhhqfbobpqigaewe.bnrixwrapfitbahpkvn = var0;
         buqnhhqfbobpqigaewe.bcrzzofeumkoltukdab = var1;

         try {
            TYPE.benumylyzzmtucdkghr(buqnhhqfbobpqigaewe);
            TYPE.bkctflqpmnptkckehdv(buqnhhqfbobpqigaewe);
         } finally {
            buqnhhqfbobpqigaewe.bcrzzofeumkoltukdab = null;
            bgzuybapmtnvyoriaaq = System.nanoTime() - var2;
            bympmmfejkiupmgcybq++;
            bixdjmcqmjqfaeqceiz = false;
         }
      }
   }

   public static long frame() {
      return bympmmfejkiupmgcybq;
   }

   public static long bhlnjkjecynkkuuajfo() {
      return bgzuybapmtnvyoriaaq;
   }
}
