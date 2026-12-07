package com.bulletclient.client.util;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;
import javax.imageio.ImageIO;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import javax.imageio.metadata.IIOMetadataNode;
import javax.imageio.stream.MemoryCacheImageInputStream;
import org.w3c.dom.Node;

public final class balpwbirdtcjsyomfzp {
   public static final int bvdsjjwncnkgcdplovu = 8388608;
   public static final int bybdmdfztzwijzzblib = 4096;
   public static final int bxmogpaxcoexlbfqmno = 180;
   public static final int brmiypjuzuxlxyanurt = 128;
   private static final int bnzguelszowbsdzymgj = 512;
   private static final long blipkmnqbppwbmaepvp = 12582912L;

   private balpwbirdtcjsyomfzp() {
   }

   public static balpwbirdtcjsyomfzp.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(byte[] var0, long var1) throws IOException {
      bympmmfejkiupmgcybq(var1);
      if (var0 != null && var0.length >= 8 && var0.length <= 8388608) {
         try {
            MemoryCacheImageInputStream var3 = new MemoryCacheImageInputStream(new ByteArrayInputStream(var0));

            balpwbirdtcjsyomfzp.bkctflqpmnptkckehdv var24;
            label101: {
               balpwbirdtcjsyomfzp.bkctflqpmnptkckehdv var14;
               try {
                  Iterator var4 = ImageIO.getImageReaders(var3);
                  if (!var4.hasNext()) {
                     throw new IOException("Choose a PNG, JPG or GIF image");
                  }

                  ImageReader var5 = (ImageReader)var4.next();

                  try {
                     var5.setInput(var3, false, false);
                     String var6 = var5.getFormatName().toLowerCase(Locale.ROOT);
                     if (var6.equals("gif")) {
                        var24 = bkctflqpmnptkckehdv(var5, var1);
                        break label101;
                     }

                     if (!var6.equals("png") && !var6.equals("jpeg") && !var6.equals("jpg")) {
                        throw new IOException("Choose a PNG, JPG or GIF image");
                     }

                     int var7 = var5.getWidth(0);
                     int var8 = var5.getHeight(0);
                     beheuaxlkpyhciqcmqx(var7, var8);
                     int var9 = Math.min(var7, var8);
                     int var10 = Math.min(128, var9);
                     ImageReadParam var11 = var5.getDefaultReadParam();
                     var11.setSourceRegion(new Rectangle((var7 - var9) / 2, (var8 - var9) / 2, var9, var9));
                     int var12 = Math.max(1, (var9 + 512 - 1) / 512);
                     var11.setSourceSubsampling(var12, var12, 0, 0);
                     BufferedImage var13 = var5.read(0, var11);
                     bympmmfejkiupmgcybq(var1);
                     var14 = new balpwbirdtcjsyomfzp.bkctflqpmnptkckehdv(var10, new int[][]{bkctflqpmnptkckehdv(var13, var10)}, new long[]{100L}, -1);
                  } finally {
                     var5.dispose();
                  }
               } catch (Throwable var22) {
                  try {
                     var3.close();
                  } catch (Throwable var20) {
                     var22.addSuppressed(var20);
                  }

                  throw var22;
               }

               var3.close();
               return var14;
            }

            var3.close();
            return var24;
         } catch (RuntimeException var23) {
            throw new IOException("Avatar image is invalid", var23);
         }
      } else {
         throw new IOException("Avatar file exceeds the byte limit or is incomplete");
      }
   }

   private static balpwbirdtcjsyomfzp.bkctflqpmnptkckehdv bkctflqpmnptkckehdv(ImageReader var0, long var1) throws IOException {
      Node var3 = var0.getStreamMetadata().getAsTree("javax_imageio_gif_stream_1.0");
      Node var4 = bkctflqpmnptkckehdv(var3, "LogicalScreenDescriptor");
      int var5 = bfxqezogxjgsojjjzvw(var4, "logicalScreenWidth");
      int var6 = bfxqezogxjgsojjjzvw(var4, "logicalScreenHeight");
      beheuaxlkpyhciqcmqx(var5, var6);
      int var7 = var0.getNumImages(true);
      bympmmfejkiupmgcybq(var1);
      int var8 = Math.min(128, Math.min(var5, var6));
      if (var7 >= 1 && var7 <= 180 && (long)var7 * var8 * var8 * 4L <= 12582912L) {
         int var9 = Math.max(1, (Math.max(var5, var6) + 512 - 1) / 512);
         int var10 = (var5 + var9 - 1) / var9;
         int var11 = (var6 + var9 - 1) / var9;
         double var12 = (double)var10 / var5;
         double var14 = (double)var11 / var6;
         BufferedImage var16 = new BufferedImage(var10, var11, 2);
         int[][] var17 = new int[var7][];
         long[] var18 = new long[var7];
         int var19 = -1;
         int var20 = -1;
         int var21 = 0;
         Node var22 = bkctflqpmnptkckehdv(var3, "GlobalColorTable");
         if (var22 != null) {
            var20 = bfxqezogxjgsojjjzvw(var22, "backgroundColorIndex");

            for (Node var23 = var22.getFirstChild(); var23 != null; var23 = var23.getNextSibling()) {
               if (bfxqezogxjgsojjjzvw(var23, "index") == var20) {
                  var21 = 0xFF000000 | bfxqezogxjgsojjjzvw(var23, "red") << 16 | bfxqezogxjgsojjjzvw(var23, "green") << 8 | bfxqezogxjgsojjjzvw(var23, "blue");
               }
            }
         }

         int var43 = 0;

         while (var43 < var7) {
            bympmmfejkiupmgcybq(var1);
            Node var24 = var0.getImageMetadata(var43).getAsTree("javax_imageio_gif_image_1.0");
            Node var25 = bkctflqpmnptkckehdv(var24, "ImageDescriptor");
            Node var26 = bkctflqpmnptkckehdv(var24, "GraphicControlExtension");
            int var27 = bfxqezogxjgsojjjzvw(var25, "imageLeftPosition");
            int var28 = bfxqezogxjgsojjjzvw(var25, "imageTopPosition");
            int var29 = bfxqezogxjgsojjjzvw(var25, "imageWidth");
            int var30 = bfxqezogxjgsojjjzvw(var25, "imageHeight");
            if (var27 >= 0 && var28 >= 0 && var29 >= 1 && var30 >= 1 && (long)var27 + var29 <= var5 && (long)var28 + var30 <= var6) {
               String var31 = var26 == null ? "none" : benumylyzzmtucdkghr(var26, "disposalMethod");
               if (!var31.equals("none") && !var31.equals("doNotDispose") && !var31.equals("restoreToBackgroundColor") && !var31.equals("restoreToPrevious")) {
                  throw new IOException("Unsupported GIF disposal method");
               }

               int var32 = var26 == null ? 0 : bfxqezogxjgsojjjzvw(var26, "delayTime");
               if (var32 >= 0 && var32 <= 65535) {
                  if (var26 != null && var32 == 0 && benumylyzzmtucdkghr(var26, "userInputFlag").equalsIgnoreCase("TRUE")) {
                     throw new IOException("Interactive GIF images are not supported");
                  }

                  var18[var43] = var32 == 0 ? 100L : var32 * 10L;
                  int var33 = var26 != null
                        && benumylyzzmtucdkghr(var26, "transparentColorFlag").equalsIgnoreCase("TRUE")
                        && bfxqezogxjgsojjjzvw(var26, "transparentColorIndex") == var20
                     ? 0
                     : var21;
                  if (var43 == 0) {
                     bkctflqpmnptkckehdv(var16, 0, 0, var10, var11, var33);
                  }

                  int var34 = bkctflqpmnptkckehdv(var24);
                  if (var34 >= 0) {
                     if (var19 >= 0 && var19 != var34) {
                        throw new IOException("Conflicting GIF loop extensions");
                     }

                     var19 = var34;
                  }

                  BufferedImage var35 = var31.equals("restoreToPrevious") ? bkctflqpmnptkckehdv(var16) : null;
                  ImageReadParam var36 = var0.getDefaultReadParam();
                  var36.setSourceSubsampling(var9, var9, 0, 0);
                  BufferedImage var37 = var0.read(var43, var36);
                  Graphics2D var38 = var16.createGraphics();

                  try {
                     var38.setComposite(AlphaComposite.SrcOver);
                     var38.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                     AffineTransform var39 = AffineTransform.getTranslateInstance(var27 * var12, var28 * var14);
                     var39.scale(var29 * var12 / var37.getWidth(), var30 * var14 / var37.getHeight());
                     var38.drawImage(var37, var39, null);
                  } finally {
                     var38.dispose();
                  }

                  var17[var43] = bkctflqpmnptkckehdv(var16, var8);
                  if (var35 != null) {
                     var16 = var35;
                  } else if (var31.equals("restoreToBackgroundColor")) {
                     int var44 = (int)Math.floor(var27 * var12);
                     int var40 = (int)Math.floor(var28 * var14);
                     bkctflqpmnptkckehdv(
                        var16, var44, var40, (int)Math.ceil((var27 + var29) * var12) - var44, (int)Math.ceil((var28 + var30) * var14) - var40, var33
                     );
                  }

                  var43++;
                  continue;
               }

               throw new IOException("Invalid GIF frame delay");
            }

            throw new IOException("GIF frame is outside its logical screen");
         }

         bympmmfejkiupmgcybq(var1);
         return new balpwbirdtcjsyomfzp.bkctflqpmnptkckehdv(var8, var17, var18, var19);
      } else {
         throw new IOException("GIF exceeds the frame or decoded memory limit");
      }
   }

   private static int bkctflqpmnptkckehdv(Node var0) throws IOException {
      Node var1 = bkctflqpmnptkckehdv(var0, "ApplicationExtensions");
      if (var1 == null) {
         return -1;
      } else {
         for (Node var2 = var1.getFirstChild(); var2 != null; var2 = var2.getNextSibling()) {
            String var3 = benumylyzzmtucdkghr(var2, "applicationID");
            String var4 = benumylyzzmtucdkghr(var2, "authenticationCode");
            if (var3.equals("NETSCAPE") && var4.equals("2.0") || var3.equals("ANIMEXTS") && var4.equals("1.0")) {
               if (((IIOMetadataNode)var2).getUserObject() instanceof byte[] var6 && var6.length >= 3 && var6[0] == 1) {
                  return var6[1] & 0xFF | (var6[2] & 0xFF) << 8;
               } else {
                  throw new IOException("Invalid GIF loop extension");
               }
            }
         }

         return -1;
      }
   }

   private static int[] bkctflqpmnptkckehdv(BufferedImage var0, int var1) {
      int var2 = Math.min(var0.getWidth(), var0.getHeight());
      int var3 = (var0.getWidth() - var2) / 2;
      int var4 = (var0.getHeight() - var2) / 2;
      BufferedImage var5 = new BufferedImage(var1, var1, 2);
      Graphics2D var6 = var5.createGraphics();

      try {
         var6.setComposite(AlphaComposite.Src);
         var6.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
         var6.drawImage(var0, 0, 0, var1, var1, var3, var4, var3 + var2, var4 + var2, null);
      } finally {
         var6.dispose();
      }

      return var5.getRGB(0, 0, var1, var1, null, 0, var1);
   }

   private static BufferedImage bkctflqpmnptkckehdv(BufferedImage var0) {
      BufferedImage var1 = new BufferedImage(var0.getWidth(), var0.getHeight(), 2);
      Graphics2D var2 = var1.createGraphics();

      try {
         var2.setComposite(AlphaComposite.Src);
         var2.drawImage(var0, 0, 0, null);
      } finally {
         var2.dispose();
      }

      return var1;
   }

   private static void bkctflqpmnptkckehdv(BufferedImage var0, int var1, int var2, int var3, int var4, int var5) {
      Graphics2D var6 = var0.createGraphics();

      try {
         var6.setComposite(AlphaComposite.Src);
         var6.setColor(new Color(var5, true));
         var6.fillRect(var1, var2, var3, var4);
      } finally {
         var6.dispose();
      }
   }

   private static Node bkctflqpmnptkckehdv(Node var0, String var1) {
      if (var0 == null) {
         return null;
      } else {
         for (Node var2 = var0.getFirstChild(); var2 != null; var2 = var2.getNextSibling()) {
            if (var2.getNodeName().equals(var1)) {
               return var2;
            }
         }

         return null;
      }
   }

   private static String benumylyzzmtucdkghr(Node var0, String var1) throws IOException {
      if (var0 != null && var0.getAttributes() != null && var0.getAttributes().getNamedItem(var1) != null) {
         return var0.getAttributes().getNamedItem(var1).getNodeValue();
      } else {
         throw new IOException("Incomplete GIF metadata");
      }
   }

   private static int bfxqezogxjgsojjjzvw(Node var0, String var1) throws IOException {
      return Integer.parseInt(benumylyzzmtucdkghr(var0, var1));
   }

   private static void beheuaxlkpyhciqcmqx(int var0, int var1) throws IOException {
      if (var0 < 1 || var1 < 1 || var0 > 4096 || var1 > 4096) {
         throw new IOException("Avatar dimensions must be at most 4096 pixels");
      }
   }

   private static void bympmmfejkiupmgcybq(long var0) throws IOException {
      if (Thread.currentThread().isInterrupted() || System.nanoTime() - var0 >= 0L) {
         throw new IOException("Avatar decoding timed out");
      }
   }

   public static final class benumylyzzmtucdkghr {
      private final long[] blxvxerzjvjynhbwfxa;
      private final int bvdvnwhbnjjkruvjqez;

      private benumylyzzmtucdkghr(long[] var1, int var2) {
         this.blxvxerzjvjynhbwfxa = new long[var1.length];
         long var3 = 0L;

         for (int var5 = 0; var5 < var1.length; var5++) {
            this.blxvxerzjvjynhbwfxa[var5] = var3 += var1[var5];
         }

         this.bvdvnwhbnjjkruvjqez = var2;
      }

      public int bvmwphbvcceimsitqjh() {
         return this.blxvxerzjvjynhbwfxa.length;
      }

      public int bcbrbzkzsjndmdchxxy() {
         return this.bvdvnwhbnjjkruvjqez;
      }

      public long bitjjyqwkvwrmqanhyo(int var1) {
         return this.blxvxerzjvjynhbwfxa[var1] - (var1 == 0 ? 0L : this.blxvxerzjvjynhbwfxa[var1 - 1]);
      }

      public int bgzuybapmtnvyoriaaq(long var1) {
         if (this.blxvxerzjvjynhbwfxa.length != 1 && var1 > 0L) {
            long var3 = this.blxvxerzjvjynhbwfxa[this.blxvxerzjvjynhbwfxa.length - 1];
            long var5 = this.bvdvnwhbnjjkruvjqez < 0 ? 1L : this.bvdvnwhbnjjkruvjqez + 1L;
            if (this.bvdvnwhbnjjkruvjqez != 0 && var1 / var3 >= var5) {
               return this.blxvxerzjvjynhbwfxa.length - 1;
            } else {
               long var7 = var1 % var3;
               int var9 = 0;
               int var10 = this.blxvxerzjvjynhbwfxa.length - 1;

               while (var9 < var10) {
                  int var11 = var9 + var10 >>> 1;
                  if (var7 < this.blxvxerzjvjynhbwfxa[var11]) {
                     var10 = var11;
                  } else {
                     var9 = var11 + 1;
                  }
               }

               return var9;
            }
         } else {
            return 0;
         }
      }
   }

   public static final class bkctflqpmnptkckehdv {
      private final int bqpdcwepnteudjfgsvk;
      private final int[][] bdkixjxlpyeghiupesz;
      private final balpwbirdtcjsyomfzp.benumylyzzmtucdkghr bdqeomxgnisaxhsjtes;

      private bkctflqpmnptkckehdv(int var1, int[][] var2, long[] var3, int var4) {
         this.bqpdcwepnteudjfgsvk = var1;
         this.bdkixjxlpyeghiupesz = var2;
         this.bdqeomxgnisaxhsjtes = new balpwbirdtcjsyomfzp.benumylyzzmtucdkghr(var3, var4);
      }

      public int size() {
         return this.bqpdcwepnteudjfgsvk;
      }

      public balpwbirdtcjsyomfzp.benumylyzzmtucdkghr timeline() {
         return this.bdqeomxgnisaxhsjtes;
      }

      public int biwzzcptwarlwsbpttu(int var1, int var2, int var3) {
         return this.bdkixjxlpyeghiupesz[var1][var3 * this.bqpdcwepnteudjfgsvk + var2];
      }
   }
}
