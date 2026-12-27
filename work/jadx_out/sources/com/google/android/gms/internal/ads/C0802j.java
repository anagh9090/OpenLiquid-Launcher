package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.Surface;

/* renamed from: com.google.android.gms.internal.ads.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0802j {

    /* renamed from: a, reason: collision with root package name */
    public final EG f12561a;

    /* renamed from: b, reason: collision with root package name */
    public final C0716h f12562b;

    /* renamed from: c, reason: collision with root package name */
    public final ChoreographerFrameCallbackC0760i f12563c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12564d;
    public Surface e;

    /* renamed from: f, reason: collision with root package name */
    public float f12565f;
    public float g;

    /* renamed from: h, reason: collision with root package name */
    public float f12566h;

    /* renamed from: i, reason: collision with root package name */
    public float f12567i;

    /* renamed from: j, reason: collision with root package name */
    public int f12568j;

    /* renamed from: k, reason: collision with root package name */
    public long f12569k;

    /* renamed from: l, reason: collision with root package name */
    public long f12570l;

    /* renamed from: m, reason: collision with root package name */
    public long f12571m;

    /* renamed from: n, reason: collision with root package name */
    public long f12572n;

    /* renamed from: o, reason: collision with root package name */
    public long f12573o;

    /* renamed from: p, reason: collision with root package name */
    public long f12574p;

    /* renamed from: q, reason: collision with root package name */
    public long f12575q;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.EG, java.lang.Object] */
    public C0802j(Context context) {
        DisplayManager displayManager;
        C0716h c0716h;
        ?? obj = new Object();
        obj.f7892a = new DG();
        obj.f7893b = new DG();
        obj.f7895d = -9223372036854775807L;
        this.f12561a = obj;
        if (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) {
            c0716h = null;
        } else {
            c0716h = new C0716h(this, displayManager);
        }
        this.f12562b = c0716h;
        this.f12563c = c0716h != null ? ChoreographerFrameCallbackC0760i.f12418o : null;
        this.f12569k = -9223372036854775807L;
        this.f12570l = -9223372036854775807L;
        this.f12565f = -1.0f;
        this.f12567i = 1.0f;
        this.f12568j = 0;
    }

    public static /* bridge */ /* synthetic */ void a(C0802j c0802j, Display display) {
        if (display != null) {
            long refreshRate = (long) (1.0E9d / display.getRefreshRate());
            c0802j.f12569k = refreshRate;
            c0802j.f12570l = (refreshRate * 80) / 100;
        } else {
            AbstractC0821jb.x("Unable to query display refresh rate");
            c0802j.f12569k = -9223372036854775807L;
            c0802j.f12570l = -9223372036854775807L;
        }
    }

    public final void b() {
        Surface surface;
        if (AbstractC1230sp.f14158a >= 30 && (surface = this.e) != null && this.f12568j != Integer.MIN_VALUE && this.f12566h != 0.0f) {
            this.f12566h = 0.0f;
            AbstractC0672g.a(surface, 0.0f);
        }
    }

    public final void c() {
        float f6;
        long j6;
        if (AbstractC1230sp.f14158a >= 30 && this.e != null) {
            EG eg = this.f12561a;
            if (eg.f7892a.c()) {
                if (eg.f7892a.c()) {
                    DG dg = eg.f7892a;
                    long j7 = dg.e;
                    long j8 = 0;
                    if (j7 != 0) {
                        j8 = dg.f7633f / j7;
                    }
                    f6 = (float) (1.0E9d / j8);
                } else {
                    f6 = -1.0f;
                }
            } else {
                f6 = this.f12565f;
            }
            float f7 = this.g;
            if (f6 != f7) {
                if (f6 != -1.0f && f7 != -1.0f) {
                    float f8 = 1.0f;
                    if (eg.f7892a.c()) {
                        if (eg.f7892a.c()) {
                            j6 = eg.f7892a.f7633f;
                        } else {
                            j6 = -9223372036854775807L;
                        }
                        if (j6 >= 5000000000L) {
                            f8 = 0.02f;
                        }
                    }
                    if (Math.abs(f6 - this.g) < f8) {
                        return;
                    }
                } else if (f6 == -1.0f && eg.e < 30) {
                    return;
                }
                this.g = f6;
                d(false);
            }
        }
    }

    public final void d(boolean z5) {
        Surface surface;
        if (AbstractC1230sp.f14158a >= 30 && (surface = this.e) != null && this.f12568j != Integer.MIN_VALUE) {
            float f6 = 0.0f;
            if (this.f12564d) {
                float f7 = this.g;
                if (f7 != -1.0f) {
                    f6 = this.f12567i * f7;
                }
            }
            if (z5 || this.f12566h != f6) {
                this.f12566h = f6;
                AbstractC0672g.a(surface, f6);
            }
        }
    }
}
