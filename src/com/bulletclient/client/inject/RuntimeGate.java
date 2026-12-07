package com.bulletclient.client.inject;

public final class RuntimeGate {
   private static volatile boolean cold;
   private static volatile boolean ready;
   private static volatile boolean hooks;
   private static volatile boolean resourceHooks;
   private static volatile boolean panicSuspended;
   private static volatile Thread initializationOwner;

   private RuntimeGate() {
   }

   public static synchronized void begin() {
      if (cold) {
         throw new IllegalStateException("A cold runtime has already been requested.");
      } else {
         cold = true;
         ready = false;
         hooks = false;
         resourceHooks = false;
         panicSuspended = false;
      }
   }

   public static boolean hooksEnabled() {
      return !cold || ready || hooks && Thread.currentThread() == initializationOwner;
   }

   public static boolean callbacksEnabled() {
      return !cold || ready;
   }

   public static boolean resourceHooksEnabled() {
      return !cold || ready || resourceHooks;
   }

   public static boolean canPersist() {
      return !cold || ready;
   }

   public static boolean isCold() {
      return cold;
   }

   public static boolean isPanicSuspended() {
      return cold && panicSuspended;
   }

   public static synchronized boolean isInjectedReady() {
      return cold && ready && resourceHooks && !panicSuspended;
   }

   public static void resources(boolean var0) {
      resourceHooks = var0;
   }

   public static void prepareHooks() {
      initializationOwner = Thread.currentThread();
      hooks = true;
   }

   public static synchronized void commit() {
      ready = true;
      hooks = false;
      panicSuspended = false;
      initializationOwner = null;
   }

   public static synchronized void suspendForPanic() {
      if (cold && ready) {
         ready = false;
         hooks = false;
         resourceHooks = false;
         panicSuspended = true;
         initializationOwner = null;
      }
   }

   public static synchronized void resumeAfterPanic() {
      if (cold && panicSuspended && !ready) {
         ready = true;
         resourceHooks = true;
         panicSuspended = false;
      } else {
         throw new IllegalStateException("No injected Panic session to resume.");
      }
   }

   public static synchronized void fail() {
      ready = false;
      hooks = false;
      resourceHooks = false;
      panicSuspended = false;
      initializationOwner = null;
   }
}
