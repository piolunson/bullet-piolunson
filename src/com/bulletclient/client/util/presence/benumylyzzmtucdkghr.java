package com.bulletclient.client.util.presence;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.Locale;
import java.util.UUID;
import java.util.logging.Logger;

public final class benumylyzzmtucdkghr {
   private static final Logger befgaahgqvpdawvaqkf = Logger.getLogger("BulletClient.Discord");
   private volatile boolean bueesckadbatsjeyhru;
   private volatile bvvjsfohvxmiundfxqx bokifyzvahipagalhww;
   private volatile Thread btscrllywmtuiyionwn;
   private final long bxcbvlwwcgwltrdyshd = System.currentTimeMillis() / 1000L;
   private volatile String bnfiksxhvqhbkefhdec = "Disabled";
   private String beznqnazqryfzzyakhr = "";
   private long bpfpqlvapedwfxsnnjc;

   public String status() {
      return this.bnfiksxhvqhbkefhdec;
   }

   public synchronized void bvvyqgfjbqncfbsiakk() {
      if (this.btscrllywmtuiyionwn == null || !this.btscrllywmtuiyionwn.isAlive()) {
         if (!System.getProperty("os.name", "").toLowerCase(Locale.ROOT).startsWith("windows")) {
            this.bnfiksxhvqhbkefhdec = "Unavailable on this platform";
         } else {
            this.bueesckadbatsjeyhru = false;
            this.btscrllywmtuiyionwn = new Thread(this::run, "Bullet-Discord-presence");
            this.btscrllywmtuiyionwn.setDaemon(true);
            this.btscrllywmtuiyionwn.start();
         }
      }
   }

   private void run() {
      while (!this.bueesckadbatsjeyhru) {
         try {
            this.bpgdndbyyponrgxylnc("Connecting to Discord…");
            this.bokifyzvahipagalhww = bvvjsfohvxmiundfxqx.bbhewjcqwexkjjtkywo();
            this.bokifyzvahipagalhww.bkctflqpmnptkckehdv(bkctflqpmnptkckehdv.bwccyheiyvscbilsqcr(), 1500);
            String var1 = UUID.randomUUID().toString();
            bfxqezogxjgsojjjzvw var24 = new bfxqezogxjgsojjjzvw(var1, System.nanoTime());

            while (!this.bueesckadbatsjeyhru) {
               var24.bympmmfejkiupmgcybq(System.nanoTime());

               bkctflqpmnptkckehdv.bkctflqpmnptkckehdv var25;
               try {
                  var25 = this.bokifyzvahipagalhww.bceshbgawqaxmizvrdy(500);
               } catch (SocketTimeoutException var21) {
                  continue;
               }

               if (this.bueesckadbatsjeyhru) {
                  break;
               }

               var24.bympmmfejkiupmgcybq(System.nanoTime());
               if (var25.opcode() == 3) {
                  this.bokifyzvahipagalhww.bkctflqpmnptkckehdv(bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(4, var25.payload()), 1000);
               } else {
                  if (var25.opcode() == 2) {
                     throw new IOException("Discord closed local RPC.");
                  }

                  if (var25.opcode() == 1) {
                     var24.bhxqotgssmnhsolyerz(var25.payload());
                     if (var24.bwltvzlcbkywglzfrne() == bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.READY) {
                        if (!this.bzkstwxwvmfnbzwwxya(
                           bkctflqpmnptkckehdv.bkctflqpmnptkckehdv(ProcessHandle.current().pid(), this.bxcbvlwwcgwltrdyshd, false, var1)
                        )) {
                           break;
                        }

                        var24.bivazkwfytyexhhjgyc(System.nanoTime());
                        this.bpgdndbyyponrgxylnc("Waiting for activity confirmation…");
                     } else if (var24.bwltvzlcbkywglzfrne() == bfxqezogxjgsojjjzvw.bkctflqpmnptkckehdv.ACTIVE) {
                        this.bpgdndbyyponrgxylnc("Connected · activity accepted");
                     }
                  }
               }
            }
         } catch (LinkageError | Exception var22) {
            if (!this.bueesckadbatsjeyhru) {
               String var2 = var22 instanceof IOException ? var22.getMessage() : "Local Discord connection unavailable.";
               this.bpgdndbyyponrgxylnc(var2 == null ? "Local Discord connection unavailable." : var2);
               long var3 = System.nanoTime();
               if (!this.bnfiksxhvqhbkefhdec.equals(this.beznqnazqryfzzyakhr) || var3 - this.bpfpqlvapedwfxsnnjc >= 60000000000L) {
                  befgaahgqvpdawvaqkf.warning(this.bnfiksxhvqhbkefhdec);
                  this.beznqnazqryfzzyakhr = this.bnfiksxhvqhbkefhdec;
                  this.bpfpqlvapedwfxsnnjc = var3;
               }
            }
         } finally {
            Thread.interrupted();
            bvvjsfohvxmiundfxqx var6 = this.bokifyzvahipagalhww;
            if (var6 != null) {
               try {
                  var6.bkctflqpmnptkckehdv(bkctflqpmnptkckehdv.benumylyzzmtucdkghr(ProcessHandle.current().pid(), this.bxcbvlwwcgwltrdyshd, true), 200);
               } catch (LinkageError | Exception var19) {
               }

               try {
                  var6.close();
               } catch (LinkageError var18) {
               }

               this.bokifyzvahipagalhww = null;
            }
         }

         if (!this.bueesckadbatsjeyhru) {
            try {
               Thread.sleep(15000L);
            } catch (InterruptedException var20) {
               Thread.currentThread().interrupt();
               break;
            }
         }
      }
   }

   private void bpgdndbyyponrgxylnc(String var1) {
      if (!this.bueesckadbatsjeyhru) {
         this.bnfiksxhvqhbkefhdec = var1;
      }
   }

   private synchronized boolean bzkstwxwvmfnbzwwxya(byte[] var1) throws IOException {
      if (this.bueesckadbatsjeyhru) {
         return false;
      } else {
         this.bokifyzvahipagalhww.bkctflqpmnptkckehdv(var1, 250);
         return true;
      }
   }

   public Thread bzsoqexgqwqlwadzbyz() {
      this.bueesckadbatsjeyhru = true;
      this.bnfiksxhvqhbkefhdec = "Disabled";
      Thread var1 = this.btscrllywmtuiyionwn;
      if (var1 != null) {
         var1.interrupt();
      }

      bvvjsfohvxmiundfxqx var2 = this.bokifyzvahipagalhww;
      if (var2 != null) {
         try {
            var2.bqkygwxqiuclgvfqitn();
         } catch (LinkageError var6) {
         }
      }

      synchronized (this) {
         return var1;
      }
   }
}
