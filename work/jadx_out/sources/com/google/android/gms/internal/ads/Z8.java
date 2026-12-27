package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class Z8 {

    /* renamed from: y, reason: collision with root package name */
    public static final Z8 f11111y = new Z8(new Object());

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f11112a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f11113b;

    /* renamed from: c, reason: collision with root package name */
    public final CharSequence f11114c;

    /* renamed from: d, reason: collision with root package name */
    public final CharSequence f11115d;
    public final CharSequence e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f11116f;
    public final Integer g;

    /* renamed from: h, reason: collision with root package name */
    public final Integer f11117h;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f11118i;

    /* renamed from: j, reason: collision with root package name */
    public final Integer f11119j;

    /* renamed from: k, reason: collision with root package name */
    public final Boolean f11120k;

    /* renamed from: l, reason: collision with root package name */
    public final Integer f11121l;

    /* renamed from: m, reason: collision with root package name */
    public final Integer f11122m;

    /* renamed from: n, reason: collision with root package name */
    public final Integer f11123n;

    /* renamed from: o, reason: collision with root package name */
    public final Integer f11124o;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f11125p;

    /* renamed from: q, reason: collision with root package name */
    public final Integer f11126q;

    /* renamed from: r, reason: collision with root package name */
    public final Integer f11127r;

    /* renamed from: s, reason: collision with root package name */
    public final CharSequence f11128s;

    /* renamed from: t, reason: collision with root package name */
    public final CharSequence f11129t;

    /* renamed from: u, reason: collision with root package name */
    public final CharSequence f11130u;

    /* renamed from: v, reason: collision with root package name */
    public final CharSequence f11131v;

    /* renamed from: w, reason: collision with root package name */
    public final CharSequence f11132w;

    /* renamed from: x, reason: collision with root package name */
    public final Integer f11133x;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.v8, java.lang.Object] */
    static {
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
        Integer.toString(14, 36);
        Integer.toString(15, 36);
        Integer.toString(16, 36);
        Integer.toString(17, 36);
        Integer.toString(18, 36);
        Integer.toString(19, 36);
        Integer.toString(20, 36);
        Integer.toString(21, 36);
        Integer.toString(22, 36);
        Integer.toString(23, 36);
        Integer.toString(24, 36);
        Integer.toString(25, 36);
        Integer.toString(26, 36);
        Integer.toString(27, 36);
        Integer.toString(28, 36);
        Integer.toString(29, 36);
        Integer.toString(30, 36);
        Integer.toString(31, 36);
        Integer.toString(32, 36);
        Integer.toString(33, 36);
        Integer.toString(1000, 36);
    }

    public Z8(C1338v8 c1338v8) {
        Boolean bool = c1338v8.f14952k;
        Integer num = c1338v8.f14951j;
        Integer num2 = c1338v8.f14964w;
        int i6 = 1;
        int i7 = 0;
        if (bool != null) {
            if (!bool.booleanValue()) {
                num = -1;
            } else if (num == null || num.intValue() == -1) {
                if (num2 != null) {
                    switch (num2.intValue()) {
                        case C0898l7.zzm /* 21 */:
                            i6 = 2;
                            break;
                        case 22:
                            i6 = 3;
                            break;
                        case 23:
                            i6 = 4;
                            break;
                        case 24:
                            i6 = 5;
                            break;
                        case 25:
                            i6 = 6;
                            break;
                    }
                    num = Integer.valueOf(i6);
                }
                i6 = 0;
                num = Integer.valueOf(i6);
            }
        } else if (num != null) {
            boolean z5 = num.intValue() != -1;
            bool = Boolean.valueOf(z5);
            if (z5 && num2 == null) {
                switch (num.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i7 = 21;
                        break;
                    case 3:
                        i7 = 22;
                        break;
                    case 4:
                        i7 = 23;
                        break;
                    case 5:
                        i7 = 24;
                        break;
                    case 6:
                        i7 = 25;
                        break;
                    default:
                        i7 = 20;
                        break;
                }
                num2 = Integer.valueOf(i7);
            }
        } else {
            num = null;
        }
        this.f11112a = c1338v8.f14944a;
        this.f11113b = c1338v8.f14945b;
        this.f11114c = c1338v8.f14946c;
        this.f11115d = c1338v8.f14947d;
        this.e = c1338v8.e;
        this.f11116f = c1338v8.f14948f;
        this.g = c1338v8.g;
        this.f11117h = c1338v8.f14949h;
        this.f11118i = c1338v8.f14950i;
        this.f11119j = num;
        this.f11120k = bool;
        Integer num3 = c1338v8.f14953l;
        this.f11121l = num3;
        this.f11122m = num3;
        this.f11123n = c1338v8.f14954m;
        this.f11124o = c1338v8.f14955n;
        this.f11125p = c1338v8.f14956o;
        this.f11126q = c1338v8.f14957p;
        this.f11127r = c1338v8.f14958q;
        this.f11128s = c1338v8.f14959r;
        this.f11129t = c1338v8.f14960s;
        this.f11130u = c1338v8.f14961t;
        this.f11131v = c1338v8.f14962u;
        this.f11132w = c1338v8.f14963v;
        this.f11133x = num2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.v8, java.lang.Object] */
    public final C1338v8 a() {
        ?? obj = new Object();
        obj.f14944a = this.f11112a;
        obj.f14945b = this.f11113b;
        obj.f14946c = this.f11114c;
        obj.f14947d = this.f11115d;
        obj.e = this.e;
        obj.f14948f = this.f11116f;
        obj.g = this.g;
        obj.f14949h = this.f11117h;
        obj.f14950i = this.f11118i;
        obj.f14951j = this.f11119j;
        obj.f14952k = this.f11120k;
        obj.f14953l = this.f11122m;
        obj.f14954m = this.f11123n;
        obj.f14955n = this.f11124o;
        obj.f14956o = this.f11125p;
        obj.f14957p = this.f11126q;
        obj.f14958q = this.f11127r;
        obj.f14959r = this.f11128s;
        obj.f14960s = this.f11129t;
        obj.f14961t = this.f11130u;
        obj.f14962u = this.f11131v;
        obj.f14963v = this.f11132w;
        obj.f14964w = this.f11133x;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Z8.class == obj.getClass()) {
            Z8 z8 = (Z8) obj;
            if (AbstractC1230sp.c(this.f11112a, z8.f11112a) && AbstractC1230sp.c(this.f11113b, z8.f11113b) && AbstractC1230sp.c(this.f11114c, z8.f11114c) && AbstractC1230sp.c(this.f11115d, z8.f11115d) && AbstractC1230sp.c(this.e, z8.e) && Arrays.equals(this.f11116f, z8.f11116f) && AbstractC1230sp.c(this.g, z8.g) && AbstractC1230sp.c(this.f11117h, z8.f11117h) && AbstractC1230sp.c(this.f11118i, z8.f11118i) && AbstractC1230sp.c(this.f11119j, z8.f11119j) && AbstractC1230sp.c(this.f11120k, z8.f11120k) && AbstractC1230sp.c(this.f11122m, z8.f11122m) && AbstractC1230sp.c(this.f11123n, z8.f11123n) && AbstractC1230sp.c(this.f11124o, z8.f11124o) && AbstractC1230sp.c(this.f11125p, z8.f11125p) && AbstractC1230sp.c(this.f11126q, z8.f11126q) && AbstractC1230sp.c(this.f11127r, z8.f11127r) && AbstractC1230sp.c(this.f11128s, z8.f11128s) && AbstractC1230sp.c(this.f11129t, z8.f11129t) && AbstractC1230sp.c(this.f11130u, z8.f11130u) && AbstractC1230sp.c(this.f11131v, z8.f11131v) && AbstractC1230sp.c(this.f11132w, z8.f11132w) && AbstractC1230sp.c(this.f11133x, z8.f11133x)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f11112a, this.f11113b, this.f11114c, this.f11115d, null, null, this.e, null, null, null, Integer.valueOf(Arrays.hashCode(this.f11116f)), this.g, null, this.f11117h, this.f11118i, this.f11119j, this.f11120k, null, this.f11122m, this.f11123n, this.f11124o, this.f11125p, this.f11126q, this.f11127r, this.f11128s, this.f11129t, this.f11130u, null, null, this.f11131v, null, this.f11132w, this.f11133x, Boolean.TRUE});
    }
}
