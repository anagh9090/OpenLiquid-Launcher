package com.luutinhit.launcher6;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;

/* renamed from: com.luutinhit.launcher6.x2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1669x2 {

    /* renamed from: A, reason: collision with root package name */
    public static final float f19597A;

    /* renamed from: B, reason: collision with root package name */
    public static final float f19598B;

    /* renamed from: x, reason: collision with root package name */
    public static final float f19599x = (float) (Math.log(0.78d) / Math.log(0.9d));

    /* renamed from: y, reason: collision with root package name */
    public static final float[] f19600y = new float[101];

    /* renamed from: z, reason: collision with root package name */
    public static final float[] f19601z = new float[101];

    /* renamed from: a, reason: collision with root package name */
    public int f19602a;

    /* renamed from: b, reason: collision with root package name */
    public int f19603b;

    /* renamed from: c, reason: collision with root package name */
    public int f19604c;

    /* renamed from: d, reason: collision with root package name */
    public int f19605d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f19606f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f19607h;

    /* renamed from: i, reason: collision with root package name */
    public int f19608i;

    /* renamed from: j, reason: collision with root package name */
    public long f19609j;

    /* renamed from: k, reason: collision with root package name */
    public int f19610k;

    /* renamed from: l, reason: collision with root package name */
    public float f19611l;

    /* renamed from: m, reason: collision with root package name */
    public float f19612m;

    /* renamed from: n, reason: collision with root package name */
    public float f19613n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f19614o;

    /* renamed from: p, reason: collision with root package name */
    public TimeInterpolator f19615p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f19616q;

    /* renamed from: r, reason: collision with root package name */
    public float f19617r;

    /* renamed from: s, reason: collision with root package name */
    public float f19618s;

    /* renamed from: t, reason: collision with root package name */
    public int f19619t;

    /* renamed from: u, reason: collision with root package name */
    public final float f19620u;

    /* renamed from: v, reason: collision with root package name */
    public final float f19621v;

    /* renamed from: w, reason: collision with root package name */
    public final float f19622w;

    static {
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15 = 0.0f;
        float f16 = 0.0f;
        int i6 = 0;
        while (true) {
            float f17 = 1.0f;
            if (i6 < 100) {
                float f18 = i6 / 100.0f;
                float f19 = 1.0f;
                while (true) {
                    f6 = ((f19 - f15) / 2.0f) + f15;
                    f7 = f17 - f6;
                    f8 = f6 * 3.0f * f7;
                    f9 = f6 * f6 * f6;
                    float f20 = (((f6 * 0.35000002f) + (f7 * 0.175f)) * f8) + f9;
                    f10 = f18;
                    if (Math.abs(f20 - f18) < 1.0E-5d) {
                        break;
                    }
                    if (f20 > f10) {
                        f19 = f6;
                    } else {
                        f15 = f6;
                    }
                    f18 = f10;
                    f17 = 1.0f;
                }
                f19600y[i6] = (((f7 * 0.5f) + f6) * f8) + f9;
                float f21 = 1.0f;
                while (true) {
                    f11 = ((f21 - f16) / 2.0f) + f16;
                    f12 = 1.0f - f11;
                    f13 = f11 * 3.0f * f12;
                    f14 = f11 * f11 * f11;
                    float f22 = (((f12 * 0.5f) + f11) * f13) + f14;
                    if (Math.abs(f22 - f10) < 1.0E-5d) {
                        break;
                    } else if (f22 > f10) {
                        f21 = f11;
                    } else {
                        f16 = f11;
                    }
                }
                f19601z[i6] = (((f11 * 0.35000002f) + (f12 * 0.175f)) * f13) + f14;
                i6++;
            } else {
                float[] fArr = f19600y;
                f19601z[100] = 1.0f;
                fArr[100] = 1.0f;
                f19597A = 8.0f;
                f19598B = 1.0f;
                f19598B = 1.0f / b(1.0f);
                return;
            }
        }
    }

    public C1669x2(Context context) {
        boolean z5;
        if (context.getApplicationInfo().targetSdkVersion >= 11) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f19620u = ViewConfiguration.getScrollFriction();
        this.f19614o = true;
        this.f19615p = null;
        float f6 = context.getResources().getDisplayMetrics().density * 160.0f;
        this.f19621v = f6 * 386.0878f * ViewConfiguration.getScrollFriction();
        this.f19616q = z5;
        this.f19622w = f6 * 386.0878f * 0.84f;
    }

    public static float b(float f6) {
        float a6;
        float f7 = f6 * f19597A;
        if (f7 < 1.0f) {
            a6 = f7 - (1.0f - ((float) Math.exp(-f7)));
        } else {
            a6 = w3.a0.a(1.0f, (float) Math.exp(1.0f - f7), 0.63212055f, 0.36787945f);
        }
        return a6 * f19598B;
    }

    public final void a(int i6, int i7, int i8) {
        this.f19602a = 0;
        this.f19614o = false;
        this.f19610k = i8;
        this.f19609j = AnimationUtils.currentAnimationTimeMillis();
        this.f19603b = i6;
        this.f19604c = 0;
        this.f19605d = i6 + i7;
        this.e = 0;
        this.f19612m = i7;
        this.f19613n = 0;
        this.f19611l = 1.0f / this.f19610k;
    }
}
