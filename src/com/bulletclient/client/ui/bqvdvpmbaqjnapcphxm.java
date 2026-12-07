package com.bulletclient.client.ui;

public record bqvdvpmbaqjnapcphxm(
   String id,
   String title,
   String detail,
   com.bulletclient.client.module.bvvjsfohvxmiundfxqx owner,
   com.bulletclient.client.module.setting.bfxqezogxjgsojjjzvw toggle,
   bzujzkwqutjsgvveokp placement
) {
   public boolean enabled() {
      return this.owner instanceof com.bulletclient.client.module.modules.render.barmyywqevseuzkmjfd var1
         ? this.owner.bxinoqzkznlxrsfwpll() && var1.bbavkrqgdspgwpuplyz(this.id)
         : this.owner.bxinoqzkznlxrsfwpll() && (this.toggle == null || this.toggle.bmwcsftxhkayxvxszyk());
   }

   public void setEnabled(boolean var1) {
      if (this.owner instanceof com.bulletclient.client.module.modules.render.barmyywqevseuzkmjfd var2) {
         var2.bvvjsfohvxmiundfxqx(this.id, var1);
      } else {
         if (this.toggle == null) {
            this.owner.setEnabled(var1);
         } else {
            if (var1) {
               this.owner.setEnabled(true);
            }

            this.toggle.bdyoawrbljahdmcyqqi(var1);
         }
      }
   }
}
