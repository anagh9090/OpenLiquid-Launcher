package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.xd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1438xd {
    public final String g;

    /* renamed from: h, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.H f15309h;

    /* renamed from: a, reason: collision with root package name */
    public long f15304a = -1;

    /* renamed from: b, reason: collision with root package name */
    public long f15305b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f15306c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f15307d = -1;
    public long e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final Object f15308f = new Object();

    /* renamed from: i, reason: collision with root package name */
    public int f15310i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f15311j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f15312k = 0;

    public C1438xd(String str, com.google.android.gms.ads.internal.util.H h6) {
        this.g = str;
        this.f15309h = h6;
    }

    public final int a() {
        int i6;
        synchronized (this.f15308f) {
            i6 = this.f15312k;
        }
        return i6;
    }

    public final Bundle b(Context context, String str) {
        Bundle bundle;
        synchronized (this.f15308f) {
            try {
                bundle = new Bundle();
                if (!this.f15309h.r()) {
                    bundle.putString("session_id", this.g);
                }
                bundle.putLong("basets", this.f15305b);
                bundle.putLong("currts", this.f15304a);
                bundle.putString("seq_num", str);
                bundle.putInt("preqs", this.f15306c);
                bundle.putInt("preqs_in_session", this.f15307d);
                bundle.putLong("time_in_session", this.e);
                bundle.putInt("pclick", this.f15310i);
                bundle.putInt("pimp", this.f15311j);
                int i6 = AbstractC1173rc.f13958a;
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                int identifier = context.getResources().getIdentifier("Theme.Translucent", "style", "android");
                boolean z5 = false;
                if (identifier == 0) {
                    E1.k.g("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                } else {
                    try {
                        if (identifier == context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), "com.google.android.gms.ads.AdActivity"), 0).theme) {
                            z5 = true;
                        } else {
                            E1.k.g("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        E1.k.h("Fail to fetch AdActivity theme");
                        E1.k.g("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                    }
                }
                bundle.putBoolean("support_transparent_background", z5);
                bundle.putInt("consent_form_action_identifier", a());
            } catch (Throwable th) {
                throw th;
            }
        }
        return bundle;
    }

    public final void c() {
        synchronized (this.f15308f) {
            this.f15310i++;
        }
    }

    public final void d() {
        synchronized (this.f15308f) {
            this.f15311j++;
        }
    }

    public final void e(B1.V0 v02, long j6) {
        Bundle bundle;
        synchronized (this.f15308f) {
            try {
                long v5 = this.f15309h.v();
                A1.r.f67A.f75j.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (this.f15305b == -1) {
                    if (currentTimeMillis - v5 > ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.f14467K0)).longValue()) {
                        this.f15307d = -1;
                    } else {
                        this.f15307d = this.f15309h.u();
                    }
                    this.f15305b = j6;
                    this.f15304a = j6;
                } else {
                    this.f15304a = j6;
                }
                if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14616j3)).booleanValue() && (bundle = v02.f348m) != null && bundle.getInt("gw", 2) == 1) {
                    return;
                }
                this.f15306c++;
                int i6 = this.f15307d + 1;
                this.f15307d = i6;
                if (i6 == 0) {
                    this.e = 0L;
                    this.f15309h.d(currentTimeMillis);
                } else {
                    this.e = currentTimeMillis - this.f15309h.w();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f() {
        synchronized (this.f15308f) {
            this.f15312k++;
        }
    }

    public final void g() {
        if (((Boolean) AbstractC0506c8.f11604a.t()).booleanValue()) {
            synchronized (this.f15308f) {
                this.f15306c--;
                this.f15307d--;
            }
        }
    }
}
