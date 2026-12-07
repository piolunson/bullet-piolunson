package com.bulletclient.client.mixin;

import com.bulletclient.client.util.bmcblrgjpntwwfbjydt;
import com.bulletclient.client.util.bobizisocmaoizclpec;
import com.bulletclient.client.util.busbuyzahblgicbusjp;
import net.minecraft.class_10017;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({class_10017.class})
public class EntityRenderStateMixin implements bobizisocmaoizclpec {
   @Unique
   private busbuyzahblgicbusjp.bkctflqpmnptkckehdv bullet$chamsAppearance;
   @Unique
   private bmcblrgjpntwwfbjydt bullet$chamsRenderSnapshot;
   @Unique
   private int bullet$chamsColor;
   @Unique
   private int bullet$ghostColor;
   @Unique
   private int bullet$rimColor;
   @Unique
   private boolean bullet$rimSolid;
   @Unique
   private float bullet$rimScale = 1.06F;
   @Unique
   private boolean bullet$ghostStamp;
   @Unique
   private boolean bullet$ghostSolid;
   @Unique
   private float bullet$ghostOccluded = 1.0F;
   @Unique
   private int bullet$haloColor;
   @Unique
   private int bullet$haloLayers;
   @Unique
   private float bullet$haloScale = 1.12F;

   @Override
   public busbuyzahblgicbusjp.bkctflqpmnptkckehdv bullet$getChamsAppearance() {
      return this.bullet$chamsAppearance;
   }

   @Override
   public void bullet$setChamsAppearance(busbuyzahblgicbusjp.bkctflqpmnptkckehdv value) {
      this.bullet$chamsAppearance = value;
   }

   @Override
   public bmcblrgjpntwwfbjydt bullet$getChamsRenderSnapshot() {
      return this.bullet$chamsRenderSnapshot;
   }

   @Override
   public void bullet$setChamsRenderSnapshot(bmcblrgjpntwwfbjydt value) {
      this.bullet$chamsRenderSnapshot = value;
   }

   @Override
   public int bullet$getChamsColor() {
      return this.bullet$chamsColor;
   }

   @Override
   public void bullet$setChamsColor(int argb) {
      this.bullet$chamsColor = argb;
   }

   @Override
   public int bullet$getGhostColor() {
      return this.bullet$ghostColor;
   }

   @Override
   public void bullet$setGhostColor(int argb) {
      this.bullet$ghostColor = argb;
   }

   @Override
   public int bullet$getRimColor() {
      return this.bullet$rimColor;
   }

   @Override
   public void bullet$setRimColor(int argb) {
      this.bullet$rimColor = argb;
   }

   @Override
   public boolean bullet$isRimSolid() {
      return this.bullet$rimSolid;
   }

   @Override
   public void bullet$setRimSolid(boolean solid) {
      this.bullet$rimSolid = solid;
   }

   @Override
   public float bullet$getRimScale() {
      return this.bullet$rimScale;
   }

   @Override
   public void bullet$setRimScale(float scale) {
      this.bullet$rimScale = scale;
   }

   @Override
   public boolean bullet$isGhostStamp() {
      return this.bullet$ghostStamp;
   }

   @Override
   public void bullet$setGhostStamp(boolean stamp) {
      this.bullet$ghostStamp = stamp;
   }

   @Override
   public boolean bullet$isGhostSolid() {
      return this.bullet$ghostSolid;
   }

   @Override
   public void bullet$setGhostSolid(boolean solid) {
      this.bullet$ghostSolid = solid;
   }

   @Override
   public float bullet$getGhostOccluded() {
      return this.bullet$ghostOccluded;
   }

   @Override
   public void bullet$setGhostOccluded(float factor) {
      this.bullet$ghostOccluded = factor;
   }

   @Override
   public int bullet$getHaloColor() {
      return this.bullet$haloColor;
   }

   @Override
   public void bullet$setHaloColor(int argb) {
      this.bullet$haloColor = argb;
   }

   @Override
   public int bullet$getHaloLayers() {
      return this.bullet$haloLayers;
   }

   @Override
   public void bullet$setHaloLayers(int layers) {
      this.bullet$haloLayers = layers;
   }

   @Override
   public float bullet$getHaloScale() {
      return this.bullet$haloScale;
   }

   @Override
   public void bullet$setHaloScale(float scale) {
      this.bullet$haloScale = scale;
   }
}
