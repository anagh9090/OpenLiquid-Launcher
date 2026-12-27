package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

/* renamed from: com.google.android.gms.internal.ads.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1373w {

    /* renamed from: a, reason: collision with root package name */
    public long f15085a = -1;

    /* renamed from: b, reason: collision with root package name */
    public long f15086b = -1;

    /* renamed from: c, reason: collision with root package name */
    public long f15087c = -1;

    /* renamed from: d, reason: collision with root package name */
    public long f15088d = -1;
    public long e = -1;

    /* renamed from: f, reason: collision with root package name */
    public long f15089f = -1;
    public long g = -1;

    /* renamed from: h, reason: collision with root package name */
    public long f15090h = -1;

    public static long a(long j6, long j7, long j8, long j9, long j10, long j11) {
        if (j9 + 1 < j10 && 1 + j7 < j8) {
            long j12 = (((float) (j10 - j9)) / ((float) (j8 - j7))) * ((float) (j6 - j7));
            return Math.max(j9, Math.min(((j9 + j12) - j11) - (j12 / 20), (-1) + j10));
        }
        return j9;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00bd, code lost:
    
        if (r9.contains("REWARDED") != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(Context context, View view) {
        this.f15088d = this.f15087c;
        this.f15087c = SystemClock.uptimeMillis();
        long j6 = this.e;
        if (j6 != -1) {
            this.f15089f = j6;
        }
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            defaultDisplay.getRealMetrics(displayMetrics);
        } catch (NoSuchMethodError unused) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        int i6 = displayMetrics.widthPixels * displayMetrics.heightPixels;
        if (view != null) {
            int min = Math.min(view.getHeight(), displayMetrics.heightPixels) * Math.min(view.getWidth(), displayMetrics.widthPixels);
            if (min + min < i6) {
                if (min == 0) {
                    try {
                        if (view.getClass().getName().contains("DebugGestureViewWrapper")) {
                            view = ((ViewGroup) view).getChildAt(0);
                        }
                        Object invoke = view.getClass().getMethod("getAdConfiguration", null).invoke(view, null);
                        Integer num = (Integer) invoke.getClass().getField("adType").get(invoke);
                        num.intValue();
                        String str = (String) invoke.getClass().getMethod("adTypeToString", Integer.TYPE).invoke(null, num);
                        if (!str.contains("INTERSTITIAL") && !str.contains("APP_OPEN")) {
                        }
                    } catch (ReflectiveOperationException | SecurityException unused2) {
                    }
                }
            }
            this.e = this.f15087c;
            return;
        }
        this.e = -1L;
    }
}
