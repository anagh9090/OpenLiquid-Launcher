package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: com.google.android.gms.internal.ads.cg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0521cg {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11623a;

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.H f11624b;

    /* renamed from: c, reason: collision with root package name */
    public final C0572dn f11625c;

    /* renamed from: d, reason: collision with root package name */
    public final Uk f11626d;
    public final C0250Ad e;

    /* renamed from: f, reason: collision with root package name */
    public final Wv f11627f;
    public final ScheduledExecutorService g;

    /* renamed from: h, reason: collision with root package name */
    public InterfaceC0369Tb f11628h;

    /* renamed from: i, reason: collision with root package name */
    public InterfaceC0369Tb f11629i;

    public C0521cg(Context context, com.google.android.gms.ads.internal.util.H h6, C0572dn c0572dn, Uk uk, C0250Ad c0250Ad, Wv wv, ScheduledExecutorService scheduledExecutorService) {
        this.f11623a = context;
        this.f11624b = h6;
        this.f11625c = c0572dn;
        this.f11626d = uk;
        this.e = c0250Ad;
        this.f11627f = wv;
        this.g = scheduledExecutorService;
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains((CharSequence) B1.r.f441d.f444c.a(AbstractC1293u7.k9));
    }

    public final W2.a a(String str, Random random) {
        if (TextUtils.isEmpty(str)) {
            return At.Q(str);
        }
        return At.L(c(str, this.f11626d.f10463a, random), Throwable.class, new C0856k9(this, str, 1), this.e);
    }

    public final W2.a c(String str, MotionEvent motionEvent, Random random) {
        Exception exc;
        try {
            C1161r7 c1161r7 = AbstractC1293u7.k9;
            B1.r rVar = B1.r.f441d;
            SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
            SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t72 = rVar.f444c;
            try {
                if (str.contains((CharSequence) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r7)) && !this.f11624b.r()) {
                    Uri.Builder buildUpon = Uri.parse(str).buildUpon();
                    buildUpon.appendQueryParameter((String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t72.a(AbstractC1293u7.l9), String.valueOf(random.nextInt(Integer.MAX_VALUE)));
                    if (motionEvent == null) {
                        try {
                            buildUpon.appendQueryParameter((String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t72.a(AbstractC1293u7.m9), "11");
                            return At.Q(buildUpon.toString());
                        } catch (Exception e) {
                            exc = e;
                            return At.N(exc);
                        }
                    }
                    return At.L(At.Z(Ov.r(this.f11625c.a()), new A1.c(this, buildUpon, str, motionEvent, 2), this.f11627f), Throwable.class, new C1215sa(2, this, buildUpon), this.e);
                }
                return At.Q(str);
            } catch (Exception e4) {
                e = e4;
                exc = e;
                return At.N(exc);
            }
        } catch (Exception e6) {
            e = e6;
        }
    }
}
