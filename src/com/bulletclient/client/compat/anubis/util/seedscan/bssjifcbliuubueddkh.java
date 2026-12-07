package com.bulletclient.client.compat.anubis.util.seedscan;

import com.mojang.serialization.Lifecycle;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_11897;
import net.minecraft.class_1923;
import net.minecraft.class_1936;
import net.minecraft.class_1959;
import net.minecraft.class_1972;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2359;
import net.minecraft.class_2370;
import net.minecraft.class_2806;
import net.minecraft.class_2839;
import net.minecraft.class_2843;
import net.minecraft.class_2919;
import net.minecraft.class_2922;
import net.minecraft.class_3754;
import net.minecraft.class_4543;
import net.minecraft.class_4766;
import net.minecraft.class_5138;
import net.minecraft.class_5284;
import net.minecraft.class_5285;
import net.minecraft.class_5321;
import net.minecraft.class_5455;
import net.minecraft.class_5463;
import net.minecraft.class_5469;
import net.minecraft.class_5485;
import net.minecraft.class_5504;
import net.minecraft.class_5539;
import net.minecraft.class_5742;
import net.minecraft.class_5820;
import net.minecraft.class_5868;
import net.minecraft.class_5873;
import net.minecraft.class_6350;
import net.minecraft.class_6563;
import net.minecraft.class_6568;
import net.minecraft.class_6643;
import net.minecraft.class_6673;
import net.minecraft.class_6736;
import net.minecraft.class_6748;
import net.minecraft.class_6796;
import net.minecraft.class_6803;
import net.minecraft.class_6817;
import net.minecraft.class_6880;
import net.minecraft.class_6954;
import net.minecraft.class_7138;
import net.minecraft.class_7510;
import net.minecraft.class_7877;
import net.minecraft.class_7923;
import net.minecraft.class_7924;
import net.minecraft.class_8198;
import net.minecraft.class_5455.class_6891;
import net.minecraft.class_6880.class_6883;
import net.minecraft.class_7225.class_7874;

@Environment(EnvType.CLIENT)
public final class bssjifcbliuubueddkh {
   public static final int bveqewouumgwhktgftm = -64;
   public static final int bpynqxlvyvsuylgrqtg = 384;
   public static final int bajhojjupvjvtwzyjgk = 319;
   public final long bnmugwrmwwmtfezmlwr;
   final class_3754 byzttzryaixpynfvoaw;
   final class_7138 brcmfrimauqlgbnixiq;
   final class_4766 buhoaxcefdjfjlgsgbl;
   final class_5284 beraontcezowsqduihb;
   private final List<bqvfnbleutdmpguxhqn> bdcslyecsecfoqvxjmr;
   private final class_11897 bdhbdiyttktovztnsxy;
   private final class_5138 bwrrgqeiolesxyhqmbo;
   private final class_5539 bctvzwamwaggfowengz = class_5539.method_39034(-64, 384);
   private final long bgpbqknzszxnduyibqn;
   private final Map<Long, class_5485> blwkuxudwrzvwhnanhu = new ConcurrentHashMap();
   private final Map<Long, short[]> bkjoszxiendzkvgteks = new ConcurrentHashMap();
   private final List<class_6880<class_1959>> byymbvofsdiaiafxucy;
   private final Map<class_6880<class_1959>, Integer> bfiabldqeypceaupexb = new IdentityHashMap();
   private static final int brxghkzndjjjpgykaws = -16;
   private static final int bogstckmapadcvtxgfy = 96;
   private static final int bfbtwnsojrgvexfblol = 4096;
   private static final int benxovnpbqungdcgcek = 65536;
   private final class_4543 bldegecbxudljpwtbpk;
   private static final class_5455 bjjylyijyqshkklahws = new class_6891(List.of(new class_2370(class_7924.field_41236, Lifecycle.stable()).method_40276()));
   private static final Set<class_5321<class_1959>> buufdndaboyulpemplk = Set.of(
      class_1972.field_9417, class_1972.field_9440, class_1972.field_35118, class_1972.field_35119, class_1972.field_35113, class_1972.field_38748
   );

   private bssjifcbliuubueddkh(long var1) {
      this.bnmugwrmwwmtfezmlwr = var1;
      class_7874 var3 = new class_7877()
         .method_46777(class_7924.field_41238, class_5463::method_46843)
         .method_46777(class_7924.field_41247, class_5469::method_46846)
         .method_46777(class_7924.field_41239, class_6803::method_39702)
         .method_46777(class_7924.field_41245, class_6817::method_39735)
         .method_46777(class_7924.field_41236, class_5504::method_40363)
         .method_46777(class_7924.field_43089, class_8198::method_49522)
         .method_46777(class_7924.field_41244, class_6736::method_39216)
         .method_46777(class_7924.field_41240, class_6954::method_41100)
         .method_46777(class_7924.field_41243, class_5284::method_31111)
         .method_46780(class_5455.method_40302(class_7923.field_41167));
      class_6883 var4 = var3.method_46762(class_7924.field_41243).method_46747(class_5284.field_26355);
      this.beraontcezowsqduihb = (class_5284)var4.comp_349();
      this.brcmfrimauqlgbnixiq = class_7138.method_41556(this.beraontcezowsqduihb, var3.method_46762(class_7924.field_41244), var1);
      class_6883 var5 = var3.method_46762(class_7924.field_43089).method_46747(class_8198.field_42992);
      this.buhoaxcefdjfjlgsgbl = class_4766.method_49503(var5);
      this.byzttzryaixpynfvoaw = new class_3754(this.buhoaxcefdjfjlgsgbl, var4);
      List var6 = List.copyOf(this.buhoaxcefdjfjlgsgbl.method_28443());
      List var7 = class_7510.method_44210(var6, var1x -> this.byzttzryaixpynfvoaw.method_44216(var1x).method_30983(), true);
      IdentityHashMap var8 = new IdentityHashMap();
      var3.method_46762(class_7924.field_41245)
         .method_42017()
         .forEach(var1x -> var8.put((class_6796)var1x.comp_349(), var1x.method_40237().method_29177().method_12832()));
      this.bdcslyecsecfoqvxjmr = bqvfnbleutdmpguxhqn.derive(var7, var6, this.byzttzryaixpynfvoaw, var1x -> (String)var8.getOrDefault(var1x, "?"), -64, 319);
      class_6883 var9 = var3.method_46762(class_7924.field_41236).method_46747(class_1972.field_9451);
      ArrayList var10 = new ArrayList(var6);
      if (!var10.contains(var9)) {
         var10.add(var9);
      }

      this.byymbvofsdiaiafxucy = List.copyOf(var10);

      for (int var11 = 0; var11 < this.byymbvofsdiaiafxucy.size(); var11++) {
         this.bfiabldqeypceaupexb.put((class_6880)this.byymbvofsdiaiafxucy.get(var11), var11);
      }

      this.bdhbdiyttktovztnsxy = new class_11897(
         class_6563.method_74162(class_2248.field_10651),
         class_2246.field_10124.method_9564(),
         null,
         class_6563.method_74165(barmyywqevseuzkmjfd(var10)),
         var9,
         null
      );
      this.bwrrgqeiolesxyhqmbo = new class_5138(
         bkctflqpmnptkckehdv(this.bdhbdiyttktovztnsxy, this.bctvzwamwaggfowengz), new class_5285(var1, false, false), null
      );
      this.bgpbqknzszxnduyibqn = class_4543.method_27984(var1);
      this.bldegecbxudljpwtbpk = new class_4543(this::bgqurtxjxahwllrsdlj, this.bgpbqknzszxnduyibqn);
   }

   public static bssjifcbliuubueddkh bdratrbhkavtflktchi(long var0) {
      return new bssjifcbliuubueddkh(var0);
   }

   public List<bqvfnbleutdmpguxhqn> blktsufochzcejrakav() {
      return this.bdcslyecsecfoqvxjmr;
   }

   public int bowcxqfcmiqxuqqpbbc(int var1, int var2) {
      for (int var3 = -1; var3 <= 1; var3++) {
         for (int var4 = -1; var4 <= 1; var4++) {
            int var5 = (var1 + var3 << 4) + 8;
            int var6 = (var2 + var4 << 4) + 8;

            for (byte var7 = 60; var7 <= 130; var7 += 10) {
               if (this.barmyywqevseuzkmjfd(var5, var7, var6).method_40230().filter(buufdndaboyulpemplk::contains).isPresent()) {
                  return bsxubcxqdnuuobulofm.bglxoulzjaojpypyppb;
               }
            }
         }
      }

      return bsxubcxqdnuuobulofm.boyhumaqcjyxgrrifqi;
   }

   public class_6880<class_1959> barmyywqevseuzkmjfd(int var1, int var2, int var3) {
      return this.bldegecbxudljpwtbpk.method_22393(new class_2338(var1, var2, var3));
   }

   class_6880<class_1959> bgqurtxjxahwllrsdlj(int var1, int var2, int var3) {
      int var4 = Math.max(-16, Math.min(var2, 79));
      short[] var5 = this.befdkyxdvwlsgqbwruu(class_5742.method_33103(var1), class_5742.method_33103(var3));
      return (class_6880<class_1959>)this.byymbvofsdiaiafxucy.get(var5[((var4 - -16) * 4 + (var3 & 3)) * 4 + (var1 & 3)]);
   }

   private short[] befdkyxdvwlsgqbwruu(int var1, int var2) {
      long var3 = com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1, var2);
      short[] var5 = (short[])this.bkjoszxiendzkvgteks.get(var3);
      if (var5 != null) {
         return var5;
      } else {
         class_2839 var6 = new class_2839(new class_1923(var1, var2), class_2843.field_12950, this.bctvzwamwaggfowengz, this.bdhbdiyttktovztnsxy, null);
         return this.bkctflqpmnptkckehdv(var6);
      }
   }

   private short[] bkctflqpmnptkckehdv(class_2839 var1) {
      this.byzttzryaixpynfvoaw.method_38275(this.brcmfrimauqlgbnixiq, class_6748.method_39336(), this.bwrrgqeiolesxyhqmbo, var1).join();
      var1.method_12308(class_2806.field_12794);
      int var2 = class_5742.method_33100(var1.method_12004().method_8326());
      int var3 = class_5742.method_33100(var1.method_12004().method_8328());
      short[] var4 = new short[1536];

      for (int var5 = 0; var5 < 96; var5++) {
         for (int var6 = 0; var6 < 4; var6++) {
            for (int var7 = 0; var7 < 4; var7++) {
               Integer var8 = (Integer)this.bfiabldqeypceaupexb.get(var1.method_16359(var2 + var7, -16 + var5, var3 + var6));
               var4[(var5 * 4 + var6) * 4 + var7] = (short)(var8 == null ? 0 : var8);
            }
         }
      }

      if (this.bkjoszxiendzkvgteks.size() > 4096) {
         this.bkjoszxiendzkvgteks.clear();
      }

      this.bkjoszxiendzkvgteks.put(com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var1.method_12004()), var4);
      return var4;
   }

   public class_2839 batqmzqcbmuzfjtbnmu(int var1, int var2) {
      class_2839 var3 = new class_2839(new class_1923(var1, var2), class_2843.field_12950, this.bctvzwamwaggfowengz, this.bdhbdiyttktovztnsxy, null);
      this.bkctflqpmnptkckehdv(var3);
      this.byzttzryaixpynfvoaw.method_12088(class_6748.method_39336(), this.brcmfrimauqlgbnixiq, this.bwrrgqeiolesxyhqmbo, var3).join();
      var3.method_12308(class_2806.field_12804);
      this.byzttzryaixpynfvoaw
         .method_41538(
            var3,
            new class_5868(this.byzttzryaixpynfvoaw, var3),
            this.brcmfrimauqlgbnixiq,
            this.bwrrgqeiolesxyhqmbo,
            this.bldegecbxudljpwtbpk,
            null,
            class_6748.method_39336()
         );
      var3.method_12308(class_2806.field_12796);
      this.benumylyzzmtucdkghr(var3);
      var3.method_12308(class_2806.field_12801);
      return var3;
   }

   public btktsyzjpevueiiqpxe terrain(int var1, int var2) {
      return btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(this.batqmzqcbmuzfjtbnmu(var1, var2));
   }

   void benumylyzzmtucdkghr(class_2839 var1) {
      if (this.blwkuxudwrzvwhnanhu.size() > 65536) {
         this.blwkuxudwrzvwhnanhu.clear();
      }

      class_4543 var2 = new class_4543(
         (var1x, var2x, var3x) -> this.buhoaxcefdjfjlgsgbl.method_38109(var1x, var2x, var3x, this.brcmfrimauqlgbnixiq.method_42371()), this.bgpbqknzszxnduyibqn
      );
      class_2919 var3 = new class_2919(new class_5820(class_6673.method_39001()));
      class_1923 var4 = var1.method_12004();
      class_6568 var5 = var1.method_38255(var0 -> {
         throw new IllegalStateException("carving before the noise fill");
      });
      class_6350 var6 = var5.method_38354();
      class_5873 var7 = new class_5873(
         this.byzttzryaixpynfvoaw, bjjylyijyqshkklahws, var1.method_39460(), var5, this.brcmfrimauqlgbnixiq, this.beraontcezowsqduihb.comp_478()
      );
      class_6643 var8 = var1.method_28510();

      for (int var9 = -8; var9 <= 8; var9++) {
         for (int var10 = -8; var10 <= 8; var10++) {
            class_1923 var11 = new class_1923(
               com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var4) + var9,
               com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var4) + var10
            );
            class_5485 var12 = (class_5485)this.blwkuxudwrzvwhnanhu
               .computeIfAbsent(
                  com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bkctflqpmnptkckehdv(var11),
                  var2x -> this.byzttzryaixpynfvoaw
                     .method_44216(
                        this.buhoaxcefdjfjlgsgbl
                           .method_38109(
                              class_5742.method_33100(var11.method_8326()),
                              0,
                              class_5742.method_33100(var11.method_8328()),
                              this.brcmfrimauqlgbnixiq.method_42371()
                           )
                     )
               );
            int var13 = 0;

            for (class_6880 var15 : var12.method_30976()) {
               var3.method_12663(
                  this.bnmugwrmwwmtfezmlwr + var13,
                  com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.benumylyzzmtucdkghr(var11),
                  com.bulletclient.client.compat.anubis.util.btktsyzjpevueiiqpxe.bfxqezogxjgsojjjzvw(var11)
               );
               if (((class_2922)var15.comp_349()).method_12669(var3)) {
                  ((class_2922)var15.comp_349()).method_12668(var7, var1, var1x -> var2.method_22393(var1x), var3, var6, var11, var8);
               }

               var13++;
            }
         }
      }
   }

   private static class_2359<class_6880<class_1959>> barmyywqevseuzkmjfd(final List<class_6880<class_1959>> var0) {
      final IdentityHashMap var1 = new IdentityHashMap();

      for (int var2 = 0; var2 < var0.size(); var2++) {
         var1.put((class_6880)var0.get(var2), var2);
      }

      return new class_2359<class_6880<class_1959>>() {
         public int bvvjsfohvxmiundfxqx(class_6880<class_1959> var1x) {
            Integer var2 = (Integer)var1.get(var1x);
            return var2 == null ? -1 : var2;
         }

         public class_6880<class_1959> bgwhohbsujpuiemlvcw(int var1x) {
            return var1x >= 0 && var1x < var0.size() ? (class_6880)var0.get(var1x) : null;
         }

         public int method_10204() {
            return var0.size();
         }

         public Iterator<class_6880<class_1959>> iterator() {
            return var0.iterator();
         }
      };
   }

   private static class_1936 bkctflqpmnptkckehdv(class_11897 var0, class_5539 var1) {
      class_2839 var2 = new class_2839(new class_1923(0, 0), class_2843.field_12950, var1, var0, null);
      InvocationHandler var3 = (var1x, var2x, var3x) -> {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: invalid constant type: Ljava/lang/Object; with value SeedWorldgen.emptyLevel
         //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:356)
         //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:152)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1014)
         //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:86)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:891)
         //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:91)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:829)
         //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:829)
         //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.toJava(IfStatement.java:238)
         //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
         //   at org.jetbrains.java.decompiler.main.ClassWriter.methodLambdaToJava(ClassWriter.java:971)
         //
         // Bytecode:
         // 00: aload 2
         // 01: invokevirtual java/lang/reflect/Method.getDeclaringClass ()Ljava/lang/Class;
         // 04: ldc java/lang/Object
         // 06: if_acmpne 8c
         // 09: aload 2
         // 0a: invokevirtual java/lang/reflect/Method.getName ()Ljava/lang/String;
         // 0d: astore 4
         // 0f: bipush -1
         // 10: istore 5
         // 12: aload 4
         // 14: invokevirtual java/lang/String.hashCode ()I
         // 17: lookupswitch 56 2 -1295482945 25 147696667 42
         // 30: aload 4
         // 32: ldc_w "equals"
         // 35: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // 38: ifeq 4f
         // 3b: bipush 0
         // 3c: istore 5
         // 3e: goto 4f
         // 41: aload 4
         // 43: ldc_w "hashCode"
         // 46: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
         // 49: ifeq 4f
         // 4c: bipush 1
         // 4d: istore 5
         // 4f: iload 5
         // 51: lookupswitch 55 2 0 27 1 45
         // 6c: aload 1
         // 6d: aload 3
         // 6e: bipush 0
         // 6f: aaload
         // 70: if_acmpne 77
         // 73: bipush 1
         // 74: goto 78
         // 77: bipush 0
         // 78: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
         // 7b: goto 8b
         // 7e: aload 1
         // 7f: invokestatic java/lang/System.identityHashCode (Ljava/lang/Object;)I
         // 82: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
         // 85: goto 8b
         // 88: ldc_w "SeedWorldgen.emptyLevel"
         // 8b: areturn
         // 8c: ldc_w net/minecraft/class_2791
         // 8f: aload 2
         // 90: invokevirtual java/lang/reflect/Method.getReturnType ()Ljava/lang/Class;
         // 93: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
         // 96: ifeq a3
         // 99: aload 2
         // 9a: invokevirtual java/lang/reflect/Method.getParameterCount ()I
         // 9d: bipush 4
         // 9e: if_icmpne a3
         // a1: aload 0
         // a2: areturn
         // a3: aload 2
         // a4: invokevirtual java/lang/reflect/Method.isDefault ()Z
         // a7: ifeq b1
         // aa: aload 1
         // ab: aload 2
         // ac: aload 3
         // ad: invokestatic java/lang/reflect/InvocationHandler.invokeDefault (Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
         // b0: areturn
         // b1: new java/lang/UnsupportedOperationException
         // b4: dup
         // b5: aload 2
         // b6: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
         // b9: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "structure-free level: \u0001" ]
         // be: invokespecial java/lang/UnsupportedOperationException.<init> (Ljava/lang/String;)V
         // c1: athrow
      };
      return (class_1936)Proxy.newProxyInstance(class_1936.class.getClassLoader(), new Class[]{class_1936.class}, var3);
   }
}
