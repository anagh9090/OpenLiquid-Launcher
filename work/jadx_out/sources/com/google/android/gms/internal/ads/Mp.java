package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class Mp implements Gp {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.H f9369a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f9370b;

    /* renamed from: c, reason: collision with root package name */
    public final C0250Ad f9371c;

    /* renamed from: d, reason: collision with root package name */
    public final ScheduledExecutorService f9372d;
    public final C0533cs e;

    /* renamed from: f, reason: collision with root package name */
    public final Iq f9373f;
    public final E1.a g;

    public Mp(com.google.android.gms.ads.internal.util.H h6, Context context, C0250Ad c0250Ad, ScheduledExecutorService scheduledExecutorService, C0533cs c0533cs, Iq iq, E1.a aVar) {
        this.f9369a = h6;
        this.f9370b = context;
        this.f9371c = c0250Ad;
        this.f9372d = scheduledExecutorService;
        this.e = c0533cs;
        this.f9373f = iq;
        this.g = aVar;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        return 56;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00c0, code lost:
    
        if (java.util.Arrays.asList(r0.split(",")).contains(r9.f9370b.getPackageName()) == false) goto L48;
     */
    @Override // com.google.android.gms.internal.ads.Gp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final W2.a e() {
        boolean z5;
        W2.a N5;
        C1161r7 c1161r7 = AbstractC1293u7.w9;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            com.google.android.gms.ads.internal.util.H h6 = this.f9369a;
            h6.s();
            synchronized (h6.f6970a) {
                try {
                    SharedPreferences sharedPreferences = h6.f6974f;
                    if (sharedPreferences != null) {
                        if (sharedPreferences.getLong("topics_consent_expiry_time_ms", 0L) >= System.currentTimeMillis()) {
                            if (h6.f6974f.getBoolean("is_topics_ad_personalization_allowed", false) && !h6.f6978k) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                        }
                    }
                    z5 = false;
                } finally {
                }
            }
            if (z5) {
                if (!((Boolean) rVar.f444c.a(AbstractC1293u7.A9)).booleanValue() || this.f9373f.f8777d.f344I != 2) {
                    if (this.g.f1052m >= ((Integer) rVar.f444c.a(AbstractC1293u7.u9)).intValue()) {
                        if (Build.VERSION.SDK_INT >= ((Integer) rVar.f444c.a(AbstractC1293u7.v9)).intValue()) {
                            if (((Boolean) rVar.f444c.a(AbstractC1293u7.s9)).booleanValue()) {
                                String str = (String) rVar.f444c.a(AbstractC1293u7.t9);
                                if (!TextUtils.isEmpty(str)) {
                                }
                            }
                            try {
                                N5 = At.a0(this.e.a(false), ((Integer) rVar.f444c.a(AbstractC1293u7.y9)).intValue(), TimeUnit.MILLISECONDS, this.f9372d);
                            } catch (Exception e) {
                                N5 = At.N(e);
                            }
                            return At.a0(At.L(At.Z(Ov.r(N5), new C0373Tf(19), this.f9371c), Throwable.class, new D9(16, this), this.f9371c), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.y9)).intValue(), TimeUnit.MILLISECONDS, this.f9372d);
                        }
                    }
                }
            }
        }
        return At.Q(new C0573dp("", -1, 1));
    }
}
