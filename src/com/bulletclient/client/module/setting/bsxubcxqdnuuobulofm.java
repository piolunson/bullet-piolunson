package com.bulletclient.client.module.setting;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

public class bsxubcxqdnuuobulofm extends benumylyzzmtucdkghr {
   public bsxubcxqdnuuobulofm(String var1, String... var2) {
      super(var1, var2);
   }

   @Override
   public List<benumylyzzmtucdkghr.bkctflqpmnptkckehdv> brxghkzndjjjpgykaws() {
      ArrayList var1 = new ArrayList();
      class_7923.field_41178.forEach(var1x -> {
         class_2960 var2 = class_7923.field_41178.method_10221(var1x);
         if (var2 != null && !var2.method_12832().isEmpty()) {
            class_1799 var3 = new class_1799(var1x);
            var1.add(new benumylyzzmtucdkghr.bkctflqpmnptkckehdv(var2.method_12832(), var3.method_7964().getString(), var3));
         }
      });
      var1.sort((var0, var1x) -> String.CASE_INSENSITIVE_ORDER.compare(var0.path(), var1x.path()));
      return var1;
   }

   @Override
   public String brsscgfakuaavfclqov() {
      return "Select Items";
   }

   @Override
   public boolean bfbtwnsojrgvexfblol() {
      return false;
   }
}
