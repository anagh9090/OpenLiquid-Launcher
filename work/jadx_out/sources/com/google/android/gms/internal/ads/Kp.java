package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Build;
import android.util.DisplayMetrics;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract /* synthetic */ class Kp {
    public static /* bridge */ /* synthetic */ int a() {
        return DisplayMetrics.DENSITY_DEVICE_STABLE;
    }

    public static /* synthetic */ MediaCodec.CryptoInfo.Pattern f() {
        return new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public static /* synthetic */ MediaCodec.CryptoInfo.Pattern g(int i6, int i7) {
        return new MediaCodec.CryptoInfo.Pattern(i6, i7);
    }

    public static /* synthetic */ void m() {
    }

    public static /* synthetic */ void u(C0250Ad c0250Ad) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || c0250Ad != ForkJoinPool.commonPool()) && !(isTerminated = c0250Ad.isTerminated())) {
            c0250Ad.shutdown();
            boolean z5 = false;
            while (!isTerminated) {
                try {
                    isTerminated = c0250Ad.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z5) {
                        c0250Ad.shutdownNow();
                        z5 = true;
                    }
                }
            }
            if (z5) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void v(ScheduledExecutorServiceC0450aw scheduledExecutorServiceC0450aw) {
        ExecutorService executorService;
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || scheduledExecutorServiceC0450aw != ForkJoinPool.commonPool()) && !(isTerminated = (executorService = (ExecutorService) scheduledExecutorServiceC0450aw.f7176l).isTerminated())) {
            scheduledExecutorServiceC0450aw.shutdown();
            boolean z5 = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z5) {
                        scheduledExecutorServiceC0450aw.shutdownNow();
                        z5 = true;
                    }
                }
            }
            if (z5) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void z(com.luutinhit.launcher6.H2 h22) {
        if (Build.VERSION.SDK_INT <= 23 || h22 != ForkJoinPool.commonPool()) {
            h22.shutdown();
            throw null;
        }
    }
}
