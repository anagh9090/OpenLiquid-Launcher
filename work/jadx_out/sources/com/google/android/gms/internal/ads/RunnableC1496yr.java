package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import q3.C2030b;

/* renamed from: com.google.android.gms.internal.ads.yr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1496yr implements Runnable {

    /* renamed from: l, reason: collision with root package name */
    public final RunnableC1540zr f15653l;

    /* renamed from: m, reason: collision with root package name */
    public String f15654m;

    /* renamed from: o, reason: collision with root package name */
    public String f15656o;

    /* renamed from: p, reason: collision with root package name */
    public C2030b f15657p;

    /* renamed from: q, reason: collision with root package name */
    public B1.A0 f15658q;

    /* renamed from: r, reason: collision with root package name */
    public ScheduledFuture f15659r;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f15652k = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public int f15660s = 2;

    /* renamed from: n, reason: collision with root package name */
    public int f15655n = 2;

    public RunnableC1496yr(RunnableC1540zr runnableC1540zr) {
        this.f15653l = runnableC1540zr;
    }

    public final synchronized void a(InterfaceC1320ur interfaceC1320ur) {
        try {
            if (((Boolean) O7.f9566c.t()).booleanValue()) {
                ArrayList arrayList = this.f15652k;
                interfaceC1320ur.i();
                arrayList.add(interfaceC1320ur);
                ScheduledFuture scheduledFuture = this.f15659r;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.f15659r = AbstractC0257Bd.f7312d.schedule(this, ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.R7)).intValue(), TimeUnit.MILLISECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(String str) {
        boolean matches;
        if (((Boolean) O7.f9566c.t()).booleanValue()) {
            if (TextUtils.isEmpty(str)) {
                matches = false;
            } else {
                matches = Pattern.matches((String) B1.r.f441d.f444c.a(AbstractC1293u7.S7), str);
            }
            if (matches) {
                this.f15654m = str;
            }
        }
    }

    public final synchronized void c(B1.A0 a02) {
        if (((Boolean) O7.f9566c.t()).booleanValue()) {
            this.f15658q = a02;
        }
    }

    public final synchronized void d(ArrayList arrayList) {
        try {
            if (((Boolean) O7.f9566c.t()).booleanValue()) {
                if (!arrayList.contains("banner") && !arrayList.contains("BANNER")) {
                    if (!arrayList.contains("interstitial") && !arrayList.contains("INTERSTITIAL")) {
                        if (!arrayList.contains("native") && !arrayList.contains("NATIVE")) {
                            if (!arrayList.contains("rewarded") && !arrayList.contains("REWARDED")) {
                                if (arrayList.contains("app_open_ad")) {
                                    this.f15660s = 7;
                                } else if (arrayList.contains("rewarded_interstitial") || arrayList.contains("REWARDED_INTERSTITIAL")) {
                                    this.f15660s = 6;
                                }
                            }
                            this.f15660s = 5;
                        }
                        this.f15660s = 8;
                    }
                    this.f15660s = 4;
                }
                this.f15660s = 3;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e(String str) {
        if (((Boolean) O7.f9566c.t()).booleanValue()) {
            this.f15656o = str;
        }
    }

    public final synchronized void f(Bundle bundle) {
        if (((Boolean) O7.f9566c.t()).booleanValue()) {
            this.f15655n = com.bumptech.glide.d.k0(bundle);
        }
    }

    public final synchronized void g(C2030b c2030b) {
        if (((Boolean) O7.f9566c.t()).booleanValue()) {
            this.f15657p = c2030b;
        }
    }

    public final synchronized void h() {
        try {
            if (!((Boolean) O7.f9566c.t()).booleanValue()) {
                return;
            }
            ScheduledFuture scheduledFuture = this.f15659r;
            int i6 = 0;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            ArrayList arrayList = this.f15652k;
            int size = arrayList.size();
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                InterfaceC1320ur interfaceC1320ur = (InterfaceC1320ur) obj;
                int i7 = this.f15660s;
                if (i7 != 2) {
                    interfaceC1320ur.c(i7);
                }
                if (!TextUtils.isEmpty(this.f15654m)) {
                    interfaceC1320ur.a0(this.f15654m);
                }
                if (!TextUtils.isEmpty(this.f15656o) && !interfaceC1320ur.l()) {
                    interfaceC1320ur.H(this.f15656o);
                }
                C2030b c2030b = this.f15657p;
                if (c2030b != null) {
                    interfaceC1320ur.e(c2030b);
                } else {
                    B1.A0 a02 = this.f15658q;
                    if (a02 != null) {
                        interfaceC1320ur.p(a02);
                    }
                }
                interfaceC1320ur.a(this.f15655n);
                this.f15653l.b(interfaceC1320ur.o());
            }
            this.f15652k.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void i(int i6) {
        if (((Boolean) O7.f9566c.t()).booleanValue()) {
            this.f15660s = i6;
        }
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        h();
    }
}
