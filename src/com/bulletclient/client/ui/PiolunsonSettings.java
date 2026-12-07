package com.bulletclient.client.ui;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Module settings drawn inside the Window ClickGUI instead of a new screen.
 * Talks to Minecraft only through reflection so this class can be compiled alone.
 */
public final class PiolunsonSettings {
   private static final String MARK = "cracked & sourced by piolunson";
   private static final int MUTED = -5593681;
   private static final int ROW = 22;
   private static final int GAP = 4;
   private static final Object KEYBIND = new Object();

   private static Object module;
   private static int scroll;
   private static boolean captureKey;
   private static Object textFocus;

   private static int px;
   private static int py;
   private static int pw;
   private static int ph;
   private static int listX;
   private static int listY;
   private static int listW;
   private static int listH;
   private static int backX;
   private static int backY;
   private static int backW;
   private static int backH;
   private static int winX;
   private static int winY;
   private static int winW;
   private static int winH;

   private PiolunsonSettings() {
   }

   public static void open(Object mod) {
      module = mod;
      scroll = 0;
      captureKey = false;
      textFocus = null;
      clickSound(mod);
   }

   public static void close() {
      module = null;
      scroll = 0;
      captureKey = false;
      textFocus = null;
   }

   public static boolean consumeClick(Object screen, Object click) {
      try {
         if (module == null || screen == null || click == null) {
            return false;
         }
         int mx = logicalX(screen, num(call(click, "comp_4798")));
         int my = logicalY(screen, num(call(click, "comp_4799")));
         int button = (int)num(call(click, "method_74245"));
         layout(screen);
         if (inside(mx, my, winX + winW - 29, winY + 10, 16, 16)) {
            return false;
         }
         if (mx < winX + 112) {
            close();
            return false;
         }
         if (!inside(mx, my, winX, winY, winW, winH)) {
            return false;
         }
         if (button == 0 && inside(mx, my, backX, backY, backW, backH)) {
            close();
            clickSound(screen);
            return true;
         }
         List<Object> rows = rows();
         int hit = rowAt(mx, my, rows.size());
         if (hit < 0) {
            textFocus = null;
            captureKey = false;
            return true;
         }
         Object row = rows.get(hit);
         if (button == 1) {
            reset(row);
            return true;
         }
         if (button != 0) {
            return true;
         }
         activate(screen, row, mx);
         return true;
      } catch (Throwable ignored) {
         return false;
      }
   }

   public static boolean consumeScroll(Object screen, double dy) {
      try {
         if (module == null || dy == 0.0) {
            return module != null;
         }
         int step = dy > 0.0 ? -1 : 1;
         if (step == 0) {
            return true;
         }
         layout(screen);
         int max = Math.max(0, rows().size() - visible());
         scroll = Math.max(0, Math.min(max, scroll + step));
         return true;
      } catch (Throwable ignored) {
         return module != null;
      }
   }

   public static boolean consumeKey(Object screen, Object key) {
      try {
         if (module == null || key == null) {
            return false;
         }
         int code = (int)num(call(key, "comp_4795"));
         if (textFocus != null) {
            if (code == 256) {
               textFocus = null;
               return true;
            }
            if (code == 259 || code == 261) {
               String cur = str(call(textFocus, "bftnhtyrririhlmzfns"));
               if (!cur.isEmpty()) {
                  int cut = cur.offsetByCodePoints(cur.length(), -1);
                  call(textFocus, "bxlrbwggitbjmynjyzm", cur.substring(0, cut));
                  save();
               }
               return true;
            }
            return true;
         }
         if (captureKey) {
            if (code == 256) {
               captureKey = false;
               return true;
            }
            if (code == 259 || code == 261) {
               call(module, "bxlrbwggitbjmynjyzm", -1);
            } else {
               call(module, "bxlrbwggitbjmynjyzm", code);
            }
            captureKey = false;
            save();
            return true;
         }
         if (code == 256) {
            close();
            return true;
         }
         return true;
      } catch (Throwable ignored) {
         return module != null;
      }
   }

   public static boolean consumeChar(Object screen, Object input) {
      try {
         if (module == null || input == null) {
            return false;
         }
         if (textFocus == null) {
            return true;
         }
         String typed = str(call(input, "method_74226"));
         if (typed.isEmpty()) {
            return true;
         }
         int cp = typed.codePointAt(0);
         if (cp < 32) {
            return true;
         }
         String cur = str(call(textFocus, "bftnhtyrririhlmzfns"));
         int limit = 64;
         Object max = call(textFocus, "bfhbngzmpyblyxhetmu");
         if (max instanceof Integer n && n > 0) {
            limit = n;
         }
         if (cur.length() + typed.length() > limit) {
            return true;
         }
         call(textFocus, "bxlrbwggitbjmynjyzm", cur + typed);
         save();
         return true;
      } catch (Throwable ignored) {
         return module != null;
      }
   }

   public static void paint(Object screen, Object ctx, int mx, int my) {
      if (module == null || screen == null || ctx == null) {
         return;
      }
      boolean clipped = false;
      try {
         layout(screen);
         Object font = field(screen, "bemobrpepxvhshflchq");
         Object titleFont = field(screen, "bqpbvtemyxjkrfyiblb");
         if (titleFont == null) {
            titleFont = font;
         }
         if (font == null) {
            return;
         }
         int accent = accent();
         int text = textColor();
         int panel = mix(-16119282, themeBase() | 0xFF000000, 0.52F);
         int edge = mix(panel, accent, 0.22F);
         fill(ctx, px, py, pw, ph, 12, panel);
         stroke(ctx, px, py, pw, ph, 12, edge);
         String title = moduleName(module);
         text(ctx, titleFont, trim(titleFont, title, pw - backW - 28), px + 12, centerY(titleFont, py + 4, 24), text);
         boolean backHot = inside(mx, my, backX, backY, backW, backH);
         chip(ctx, backX, backY, backW, backH, backHot ? mix(panel, accent, 0.28F) : mix(panel, accent, 0.1F), edge);
         String back = "Back";
         int bw = width(font, back);
         text(ctx, font, back, backX + (backW - bw) / 2, centerY(font, backY, backH), backHot ? text : MUTED);
         line(ctx, px + 10, listY - 4, pw - 20, 1, edge);
         clip(ctx, listX, listY, listW, listH);
         clipped = true;
         List<Object> rows = rows();
         int stride = ROW + GAP;
         int shown = visible();
         for (int i = 0; i < shown + 1; i++) {
            int idx = scroll + i;
            if (idx < 0 || idx >= rows.size()) {
               break;
            }
            int ry = listY + i * stride;
            if (ry + ROW > listY + listH) {
               break;
            }
            Object row = rows.get(idx);
            boolean hot = inside(mx, my, listX, ry, listW, ROW);
            int fillC = hot ? mix(panel, accent, 0.16F) : mix(panel, 0xFF000000 | (text & 0xFFFFFF), 0.04F);
            chip(ctx, listX, ry, listW, ROW, fillC, hot ? mix(edge, accent, 0.45F) : edge);
            String name = rowName(row);
            String value = rowValue(row);
            int valueW = Math.min(listW / 2, width(font, value) + 8);
            text(ctx, font, trim(font, name, listW - valueW - 22), listX + 8, centerY(font, ry, ROW), text);
            int vx = listX + listW - 8 - width(font, value);
            text(ctx, font, value, vx, centerY(font, ry, ROW), valueColor(row, accent, text));
            drawBar(ctx, row, listX + 8, ry + ROW - 5, listW - 16, accent);
         }
      } catch (Throwable ignored) {
      } finally {
         if (clipped) {
            try {
               unclip(ctx);
            } catch (Throwable ignored) {
            }
         }
      }
      try {
         if (module == null) {
            return;
         }
         Object font = field(screen, "bemobrpepxvhshflchq");
         if (font == null) {
            return;
         }
         String hint = captureKey ? "press a key" : (textFocus != null ? "type  ·  ESC" : "left click  ·  right click resets");
         text(ctx, font, hint, px + 12, py + ph - 14, MUTED);
         int mw = width(font, MARK);
         text(ctx, font, MARK, px + pw - 12 - mw, py + ph - 14, accent());
      } catch (Throwable ignored) {
      }
   }

   private static void activate(Object screen, Object row, int mx) throws Exception {
      textFocus = null;
      captureKey = false;
      if (row == KEYBIND) {
         captureKey = true;
         clickSound(screen);
         return;
      }
      if (isA(row, ".setting.bkctflqpmnptkckehdv")) {
         call(row, "byymbvofsdiaiafxucy");
         clickSound(screen);
         return;
      }
      if (isA(row, ".setting.bfxqezogxjgsojjjzvw")) {
         call(row, "bcrjzecsrhrdfmjliwi");
         save();
         clickSound(screen);
         return;
      }
      if (isA(row, ".setting.brtrqdjaojhkiehriqq")) {
         setSlider(row, mx);
         save();
         return;
      }
      if (isA(row, ".setting.bvgzgwrclrwtmyyzdmz")) {
         setRange(row, mx);
         save();
         return;
      }
      if (isA(row, ".setting.bvvjsfohvxmiundfxqx")) {
         setColor(row, mx);
         save();
         return;
      }
      if (isA(row, ".setting.bhchzcpptyvoksmewkr")) {
         textFocus = row;
         clickSound(screen);
         return;
      }
      if (isA(row, ".setting.bgwhwihbukxgcmfkmlw")) {
         call(row, "bttayomqqdisfawluxa");
         save();
         clickSound(screen);
      }
   }

   private static void reset(Object row) throws Exception {
      textFocus = null;
      captureKey = false;
      if (row == KEYBIND) {
         call(module, "bxlrbwggitbjmynjyzm", -1);
         save();
         return;
      }
      call(row, "bobwzwehhhdsnmvhjhg");
      save();
   }

   private static void setSlider(Object row, int mx) throws Exception {
      double min = num(call(row, "bltbyttwngqgzxowjpf"));
      double max = num(call(row, "bytteyvhngibwugnnoe"));
      double t = track(mx);
      double value = min + (max - min) * t;
      call(row, "bvgzgwrclrwtmyyzdmz", value);
   }

   private static void setRange(Object row, int mx) throws Exception {
      double min = num(call(row, "bltbyttwngqgzxowjpf"));
      double max = num(call(row, "bytteyvhngibwugnnoe"));
      double low = num(call(row, "bssqwvmfvyzmqkwuelc"));
      double high = num(call(row, "bvxiifkhmtbttqinsio"));
      double t = track(mx);
      double value = min + (max - min) * t;
      double span = Math.max(1.0E-6, max - min);
      boolean highSide = Math.abs(value - high) < Math.abs(value - low);
      if (highSide) {
         call(row, "btaomodwytqnozbssan", value);
      } else {
         call(row, "bobwzwehhhdsnmvhjhg", value);
      }
      if (span <= 0.0) {
         call(row, "btaomodwytqnozbssan", max);
      }
   }

   private static void setColor(Object row, int mx) throws Exception {
      int local = mx - (listX + 8);
      int span = Math.max(1, listW - 16);
      int zone = Math.max(0, Math.min(2, local * 3 / span));
      float v = Math.max(0.0F, Math.min(1.0F, (local - zone * (span / 3.0F)) / Math.max(1.0F, span / 3.0F)));
      if (zone == 0) {
         call(row, "bsxubcxqdnuuobulofm", v);
      } else if (zone == 1) {
         call(row, "bgwhwihbukxgcmfkmlw", v);
      } else {
         call(row, "brtrqdjaojhkiehriqq", v);
      }
   }

   private static double track(int mx) {
      int span = Math.max(1, listW - 16);
      return Math.max(0.0, Math.min(1.0, (mx - (listX + 8)) / (double)span));
   }

   private static void drawBar(Object ctx, Object row, int x, int y, int w, int accent) throws Exception {
      if (isA(row, ".setting.brtrqdjaojhkiehriqq")) {
         double min = num(call(row, "bltbyttwngqgzxowjpf"));
         double max = num(call(row, "bytteyvhngibwugnnoe"));
         double value = num(call(row, "bhjfvyxsgudcgswdbor"));
         double t = max <= min ? 0.0 : (value - min) / (max - min);
         fill(ctx, x, y, w, 2, 1, 0x55FFFFFF);
         fill(ctx, x, y, Math.max(2, (int)Math.round(w * t)), 2, 1, accent);
      } else if (isA(row, ".setting.bvgzgwrclrwtmyyzdmz")) {
         double min = num(call(row, "bltbyttwngqgzxowjpf"));
         double max = num(call(row, "bytteyvhngibwugnnoe"));
         double low = num(call(row, "bssqwvmfvyzmqkwuelc"));
         double high = num(call(row, "bvxiifkhmtbttqinsio"));
         double span = Math.max(1.0E-6, max - min);
         int a = (int)Math.round(w * (low - min) / span);
         int b = (int)Math.round(w * (high - min) / span);
         fill(ctx, x, y, w, 2, 1, 0x55FFFFFF);
         fill(ctx, x + Math.max(0, a), y, Math.max(2, b - a), 2, 1, accent);
      }
   }

   private static List<Object> rows() throws Exception {
      List<Object> out = new ArrayList<>();
      out.add(KEYBIND);
      Object raw = call(module, "brunfjlqjtmxsooqzzx");
      if (raw instanceof List<?> list) {
         for (Object setting : list) {
            if (setting == null) {
               continue;
            }
            Object vis = call(setting, "byujcccqxqocacdifvs");
            if (vis instanceof Boolean b && !b) {
               continue;
            }
            out.add(setting);
         }
      }
      return out;
   }

   private static String rowName(Object row) throws Exception {
      if (row == KEYBIND) {
         return "Keybind";
      }
      return str(call(row, "bbmhjtpwzmcvrguvfwy"));
   }

   private static String rowValue(Object row) throws Exception {
      if (row == KEYBIND) {
         if (captureKey) {
            return "press a key";
         }
         int key = (int)num(call(module, "bfyoefwtzwryvbrwncu"));
         if (key < 0) {
            return "NONE";
         }
         String name = keyName(key);
         return name == null || name.isEmpty() ? Integer.toString(key) : name;
      }
      if (isA(row, ".setting.bfxqezogxjgsojjjzvw")) {
         return Boolean.TRUE.equals(call(row, "bmwcsftxhkayxvxszyk")) ? "On" : "Off";
      }
      if (isA(row, ".setting.brtrqdjaojhkiehriqq")) {
         return formatNum(num(call(row, "bhjfvyxsgudcgswdbor")), Boolean.TRUE.equals(call(row, "bkrdhceilmpkebderhj")));
      }
      if (isA(row, ".setting.bvgzgwrclrwtmyyzdmz")) {
         boolean whole = Boolean.TRUE.equals(call(row, "bkrdhceilmpkebderhj"));
         return formatNum(num(call(row, "bssqwvmfvyzmqkwuelc")), whole) + " - " + formatNum(num(call(row, "bvxiifkhmtbttqinsio")), whole);
      }
      if (isA(row, ".setting.bvvjsfohvxmiundfxqx")) {
         int r = Math.round(clamp01((float)num(call(row, "bpvqghyyqcbnbqxnzhb"))) * 255.0F);
         int g = Math.round(clamp01((float)num(call(row, "bdbvqfgrrnlykvtdejv"))) * 255.0F);
         int b = Math.round(clamp01((float)num(call(row, "bceshbgawqaxmizvrdy"))) * 255.0F);
         return r + " " + g + " " + b;
      }
      if (isA(row, ".setting.bhchzcpptyvoksmewkr")) {
         String value = str(call(row, "bftnhtyrririhlmzfns"));
         if (row == textFocus) {
            return value + "_";
         }
         return value.isEmpty() ? "..." : value;
      }
      if (isA(row, ".setting.bkctflqpmnptkckehdv")) {
         return str(call(row, "bkjoszxiendzkvgteks"));
      }
      if (isA(row, ".setting.benumylyzzmtucdkghr")) {
         Object picked = call(row, "bfiabldqeypceaupexb");
         int n = picked instanceof List<?> list ? list.size() : 0;
         return n + " selected";
      }
      if (isA(row, ".setting.bgwhwihbukxgcmfkmlw")) {
         return str(call(row, "bftnhtyrririhlmzfns"));
      }
      return "";
   }

   private static int valueColor(Object row, int accent, int text) throws Exception {
      if (row == KEYBIND) {
         return captureKey ? accent : MUTED;
      }
      if (isA(row, ".setting.bfxqezogxjgsojjjzvw") && Boolean.TRUE.equals(call(row, "bmwcsftxhkayxvxszyk"))) {
         return accent;
      }
      if (row == textFocus) {
         return accent;
      }
      return MUTED;
   }

   private static String moduleName(Object mod) throws Exception {
      String raw = str(call(mod, "bbmhjtpwzmcvrguvfwy"));
      try {
         Object pretty = callStatic(mod, "com.bulletclient.client.module.bgwhwihbukxgcmfkmlw", "bjjgvjuycdfylyejgkz", new Class<?>[]{String.class}, raw);
         if (pretty instanceof String s && !s.isEmpty()) {
            return s;
         }
      } catch (Throwable ignored) {
      }
      return raw;
   }

   private static String keyName(int key) {
      try {
         Object name = callStatic(module, "com.bulletclient.client.util.bdbvqfgrrnlykvtdejv", "baoaaiqfpbwpslyxaui", new Class<?>[]{int.class}, key);
         return name instanceof String s ? s : null;
      } catch (Throwable ignored) {
         return null;
      }
   }

   private static String formatNum(double value, boolean whole) {
      if (whole || Math.abs(value - Math.rint(value)) < 1.0E-4) {
         return Long.toString(Math.round(value));
      }
      return String.format(Locale.US, "%.2f", value);
   }

   private static float clamp01(float v) {
      return Math.max(0.0F, Math.min(1.0F, v));
   }

   private static int rowAt(int mx, int my, int count) {
      if (!inside(mx, my, listX, listY, listW, listH)) {
         return -1;
      }
      int stride = ROW + GAP;
      int local = my - listY;
      int slot = local / stride;
      if (local % stride > ROW) {
         return -1;
      }
      int idx = scroll + slot;
      if (idx < 0 || idx >= count) {
         return -1;
      }
      return idx;
   }

   private static int visible() {
      int stride = ROW + GAP;
      return Math.max(1, (listH + GAP) / stride);
   }

   private static void layout(Object screen) throws Exception {
      winX = (int)num(field(screen, "x"));
      winY = (int)num(field(screen, "y"));
      winW = (int)num(field(screen, "bwubobsbbfussgcskut"));
      winH = (int)num(field(screen, "bhfuvhyftwmtzjuykhj"));
      px = winX + 120;
      py = winY + 36;
      pw = Math.max(80, winW - 132);
      ph = Math.max(80, winH - 58);
      backW = 46;
      backH = 16;
      backX = px + pw - backW - 10;
      backY = py + 6;
      listX = px + 8;
      listY = py + 32;
      listW = pw - 16;
      listH = Math.max(ROW, ph - 50);
   }

   private static int logicalX(Object screen, double raw) throws Exception {
      return (int)num(call(screen, "bszckwcugsbsuzhekpq", raw));
   }

   private static int logicalY(Object screen, double raw) throws Exception {
      return (int)num(call(screen, "byjelzpbojcrbjcccwc", raw));
   }

   private static boolean inside(int mx, int my, int x, int y, int w, int h) {
      return mx >= x && my >= y && mx < x + w && my < y + h;
   }

   private static void save() {
      try {
         callStatic(module, "com.bulletclient.client.config.ConfigManager", "save", new Class<?>[0]);
      } catch (Throwable ignored) {
      }
   }

   private static void clickSound(Object anchor) {
      try {
         callStatic(anchor == null ? module : anchor, "com.bulletclient.client.ui.bmwotcneisoiblmrzis", "bbjjsjnzyqnsdeiobti", new Class<?>[0]);
      } catch (Throwable ignored) {
      }
   }

   private static int accent() throws Exception {
      Object v = callStatic(module, "com.bulletclient.client.ui.bxlrbwggitbjmynjyzm", "accent", new Class<?>[0]);
      return v instanceof Integer n ? n : 0xFFD6FF3F;
   }

   private static int textColor() {
      try {
         Object v = callStatic(module, "com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl", "bncrmdplrtlckzatdao", new Class<?>[0]);
         if (v instanceof Integer n) {
            return n;
         }
      } catch (Throwable ignored) {
      }
      return 0xFFECEAE4;
   }

   private static int themeBase() {
      try {
         Class<?> theme = Class.forName("com.bulletclient.client.ui.bxlrbwggitbjmynjyzm", false, module.getClass().getClassLoader());
         return theme.getField("bolrjnocnzxfxqddgpu").getInt(null);
      } catch (Throwable ignored) {
         return 0xFF10110E;
      }
   }

   private static int mix(int a, int b, float t) {
      try {
         Object v = callStatic(module, "com.bulletclient.client.ui.bxlrbwggitbjmynjyzm", "bfxqezogxjgsojjjzvw", new Class<?>[]{int.class, int.class, float.class}, a, b, t);
         if (v instanceof Integer n) {
            return n;
         }
      } catch (Throwable ignored) {
      }
      return a;
   }

   private static void fill(Object ctx, int x, int y, int w, int h, int r, int color) throws Exception {
      callStatic(ctx, "com.bulletclient.client.ui.bdluwaykotlusfilabl", "bgwhwihbukxgcmfkmlw", new Class<?>[]{ctx.getClass(), int.class, int.class, int.class, int.class, int.class, int.class}, ctx, x, y, w, h, r, color);
   }

   private static void stroke(Object ctx, int x, int y, int w, int h, int r, int color) throws Exception {
      callStatic(ctx, "com.bulletclient.client.ui.bdluwaykotlusfilabl", "bfxqezogxjgsojjjzvw", new Class<?>[]{ctx.getClass(), int.class, int.class, int.class, int.class, int.class, int.class}, ctx, x, y, w, h, r, color);
   }

   private static void chip(Object ctx, int x, int y, int w, int h, int fill, int edge) throws Exception {
      callStatic(ctx, "com.bulletclient.client.ui.bzmjafghqhyoewxwcdt", "bkctflqpmnptkckehdv", new Class<?>[]{ctx.getClass(), int.class, int.class, int.class, int.class, int.class, int.class, int.class}, ctx, x, y, w, h, 8, fill, edge);
   }

   private static void line(Object ctx, int x, int y, int w, int h, int color) throws Exception {
      callStatic(ctx, "com.bulletclient.client.ui.bdluwaykotlusfilabl", "bsxubcxqdnuuobulofm", new Class<?>[]{ctx.getClass(), int.class, int.class, int.class, int.class, int.class}, ctx, x, y, w, h, color);
   }

   private static void text(Object ctx, Object font, String value, int x, int y, int color) throws Exception {
      callStatic(ctx, "com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl", "bfxqezogxjgsojjjzvw", new Class<?>[]{ctx.getClass(), font.getClass(), String.class, int.class, int.class, int.class}, ctx, font, value, x, y, color);
   }

   private static int centerY(Object font, int y, int h) throws Exception {
      Object v = callStatic(font, "com.bulletclient.client.ui.bvkwmhzeisgjkjysjrl", "bfxqezogxjgsojjjzvw", new Class<?>[]{font.getClass(), int.class, int.class}, font, y, h);
      return v instanceof Integer n ? n : y + 6;
   }

   private static int width(Object font, String value) throws Exception {
      Object v = call(font, "method_1727", value);
      return v instanceof Integer n ? n : value.length() * 5;
   }

   private static String trim(Object font, String value, int max) throws Exception {
      if (value == null) {
         return "";
      }
      String out = value;
      while (out.length() > 1 && width(font, out) > max) {
         out = out.substring(0, out.length() - 1);
      }
      return out;
   }

   private static void clip(Object ctx, int x, int y, int w, int h) throws Exception {
      callStatic(ctx, "com.bulletclient.client.ui.bdluwaykotlusfilabl", "bvgzgwrclrwtmyyzdmz", new Class<?>[]{ctx.getClass(), int.class, int.class, int.class, int.class}, ctx, x, y, w, h);
   }

   private static void unclip(Object ctx) throws Exception {
      callStatic(ctx, "com.bulletclient.client.ui.bdluwaykotlusfilabl", "bhchzcpptyvoksmewkr", new Class<?>[]{ctx.getClass()}, ctx);
   }

   private static Object field(Object target, String name) throws Exception {
      Class<?> type = target.getClass();
      while (type != null) {
         try {
            var field = type.getDeclaredField(name);
            field.setAccessible(true);
            return field.get(target);
         } catch (NoSuchFieldException ignored) {
            type = type.getSuperclass();
         }
      }
      return null;
   }

   private static Object call(Object target, String name, Object... args) throws Exception {
      Class<?> type = target.getClass();
      while (type != null) {
         for (Method method : type.getDeclaredMethods()) {
            if (!method.getName().equals(name) || method.getParameterCount() != args.length) {
               continue;
            }
            if (!argsMatch(method.getParameterTypes(), args)) {
               continue;
            }
            method.setAccessible(true);
            return method.invoke(target, args);
         }
         type = type.getSuperclass();
      }
      throw new NoSuchMethodException(target.getClass().getName() + "." + name);
   }

   private static boolean isA(Object obj, String suffix) {
      if (obj == null || obj == KEYBIND) {
         return false;
      }
      for (Class<?> type = obj.getClass(); type != null && type != Object.class; type = type.getSuperclass()) {
         if (type.getName().endsWith(suffix)) {
            return true;
         }
      }
      return false;
   }

   private static Object callStatic(Object anchor, String owner, String name, Class<?>[] params, Object... args) throws Exception {
      Class<?> type = Class.forName(owner, false, anchor.getClass().getClassLoader());
      Method found = null;
      for (Method method : type.getDeclaredMethods()) {
         if (!method.getName().equals(name) || method.getParameterCount() != params.length) {
            continue;
         }
         if (!paramsLoosely(method.getParameterTypes(), params)) {
            continue;
         }
         found = method;
         break;
      }
      if (found == null) {
         throw new NoSuchMethodException(owner + "." + name);
      }
      found.setAccessible(true);
      return found.invoke(null, args);
   }

   private static boolean paramsLoosely(Class<?>[] actual, Class<?>[] wanted) {
      for (int i = 0; i < actual.length; i++) {
         if (actual[i].isPrimitive() || wanted[i].isPrimitive()) {
            if (actual[i] != wanted[i]) {
               return false;
            }
            continue;
         }
         if (actual[i] == String.class || wanted[i] == String.class) {
            if (actual[i] != String.class || wanted[i] != String.class) {
               return false;
            }
            continue;
         }
         if (!actual[i].isAssignableFrom(wanted[i]) && !wanted[i].isAssignableFrom(actual[i])) {
            return false;
         }
      }
      return true;
   }

   private static boolean argsMatch(Class<?>[] types, Object[] args) {
      for (int i = 0; i < types.length; i++) {
         if (args[i] == null) {
            if (types[i].isPrimitive()) {
               return false;
            }
            continue;
         }
         Class<?> got = args[i].getClass();
         if (types[i].isPrimitive()) {
            if (!wrap(types[i]).isInstance(args[i])) {
               return false;
            }
         } else if (!types[i].isInstance(args[i]) && !types[i].isAssignableFrom(got)) {
            return false;
         }
      }
      return true;
   }

   private static Class<?> wrap(Class<?> type) {
      if (type == int.class) return Integer.class;
      if (type == double.class) return Double.class;
      if (type == float.class) return Float.class;
      if (type == boolean.class) return Boolean.class;
      if (type == long.class) return Long.class;
      return type;
   }

   private static double num(Object value) {
      return value instanceof Number n ? n.doubleValue() : 0.0;
   }

   private static String str(Object value) {
      return value == null ? "" : String.valueOf(value);
   }
}
