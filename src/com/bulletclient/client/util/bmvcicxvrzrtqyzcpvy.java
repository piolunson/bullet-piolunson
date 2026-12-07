package com.bulletclient.client.util;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

public record bmvcicxvrzrtqyzcpvy(int key, bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv mode) {
   public static final int MAX_BINDINGS = 10;

   public bmvcicxvrzrtqyzcpvy(int key, bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv mode) {
      Objects.requireNonNull(mode, "mode");
      this.key = key;
      this.mode = mode;
   }

   public static List<bmvcicxvrzrtqyzcpvy> normalize(List<bmvcicxvrzrtqyzcpvy> var0) {
      Objects.requireNonNull(var0, "bindings");
      if (var0.size() > 10) {
         throw new IllegalArgumentException("At most ten module bindings are supported");
      } else {
         LinkedHashMap var1 = new LinkedHashMap();

         for (int var2 = 0; var2 < var0.size(); var2++) {
            bmvcicxvrzrtqyzcpvy var3 = (bmvcicxvrzrtqyzcpvy)var0.get(var2);
            Objects.requireNonNull(var3, "binding");
            if (var2 <= 0 || var3.key() != -1) {
               var1.putIfAbsent(var3.key(), var3);
            }
         }

         return var1.isEmpty() ? List.of(new bmvcicxvrzrtqyzcpvy(-1, bmvcicxvrzrtqyzcpvy.bkctflqpmnptkckehdv.LEGACY)) : List.copyOf(var1.values());
      }
   }

   public static enum bkctflqpmnptkckehdv {
      LEGACY,
      TOGGLE,
      HOLD;
   }
}
