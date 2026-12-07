package com.bulletclient.client.util;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import java.util.Optional;

public final class bpbmvyjjasllmwxqosu {
   private bpbmvyjjasllmwxqosu() {
   }

   public static Snippet benumylyzzmtucdkghr(RenderPipeline var0) {
      return new Snippet(
         Optional.ofNullable(var0.getVertexShader()),
         Optional.ofNullable(var0.getFragmentShader()),
         Optional.ofNullable(var0.getShaderDefines()),
         Optional.ofNullable(var0.getSamplers()),
         Optional.ofNullable(var0.getUniforms()),
         var0.getBlendFunction(),
         Optional.ofNullable(var0.getDepthTestFunction()),
         Optional.ofNullable(var0.getPolygonMode()),
         Optional.of(var0.isCull()),
         Optional.of(var0.isWriteColor()),
         Optional.of(var0.isWriteAlpha()),
         Optional.of(var0.isWriteDepth()),
         Optional.ofNullable(var0.getColorLogic()),
         Optional.ofNullable(var0.getVertexFormat()),
         Optional.ofNullable(var0.getVertexFormatMode())
      );
   }
}
