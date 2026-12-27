package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.Qd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0353Qd {

    /* renamed from: m, reason: collision with root package name */
    public static final Object f9838m = new Object();

    /* renamed from: n, reason: collision with root package name */
    public static final C1337v7 f9839n;

    /* renamed from: a, reason: collision with root package name */
    public Object f9840a = f9838m;

    /* renamed from: b, reason: collision with root package name */
    public C1337v7 f9841b = f9839n;

    /* renamed from: c, reason: collision with root package name */
    public long f9842c;

    /* renamed from: d, reason: collision with root package name */
    public long f9843d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9844f;
    public boolean g;

    /* renamed from: h, reason: collision with root package name */
    public R4 f9845h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f9846i;

    /* renamed from: j, reason: collision with root package name */
    public long f9847j;

    /* renamed from: k, reason: collision with root package name */
    public int f9848k;

    /* renamed from: l, reason: collision with root package name */
    public int f9849l;

    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.android.gms.internal.ads.a4, com.google.android.gms.internal.ads.C3] */
    /* JADX WARN: Type inference failed for: r7v0, types: [com.google.android.gms.internal.ads.R4, java.lang.Object] */
    static {
        C1072p5 c1072p5;
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        Iu iu = Iu.f8795o;
        List list = Collections.EMPTY_LIST;
        Iu iu2 = Iu.f8795o;
        P5 p5 = P5.f9694a;
        Uri uri = Uri.EMPTY;
        if (uri != null) {
            c1072p5 = new C1072p5(uri, iu2);
        } else {
            c1072p5 = null;
        }
        f9839n = new C1337v7("androidx.media3.common.Timeline", new C3(), c1072p5, new Object(), Z8.f11111y);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
    }

    public final void a(C1337v7 c1337v7, boolean z5, boolean z6, R4 r42, long j6) {
        this.f9840a = f9838m;
        if (c1337v7 == null) {
            c1337v7 = f9839n;
        }
        this.f9841b = c1337v7;
        this.f9842c = -9223372036854775807L;
        this.f9843d = -9223372036854775807L;
        this.e = -9223372036854775807L;
        this.f9844f = z5;
        this.g = z6;
        this.f9845h = r42;
        this.f9847j = j6;
        this.f9848k = 0;
        this.f9849l = 0;
        this.f9846i = false;
    }

    public final boolean b() {
        return this.f9845h != null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C0353Qd.class.equals(obj.getClass())) {
                C0353Qd c0353Qd = (C0353Qd) obj;
                if (AbstractC1230sp.c(this.f9840a, c0353Qd.f9840a) && AbstractC1230sp.c(this.f9841b, c0353Qd.f9841b) && AbstractC1230sp.c(this.f9845h, c0353Qd.f9845h) && this.f9842c == c0353Qd.f9842c && this.f9843d == c0353Qd.f9843d && this.e == c0353Qd.e && this.f9844f == c0353Qd.f9844f && this.g == c0353Qd.g && this.f9846i == c0353Qd.f9846i && this.f9847j == c0353Qd.f9847j && this.f9848k == c0353Qd.f9848k && this.f9849l == c0353Qd.f9849l) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = ((this.f9840a.hashCode() + 217) * 31) + this.f9841b.hashCode();
        R4 r42 = this.f9845h;
        if (r42 == null) {
            hashCode = 0;
        } else {
            hashCode = r42.hashCode();
        }
        int i6 = ((hashCode2 * 961) + hashCode) * 31;
        long j6 = this.f9842c;
        int i7 = (i6 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.f9843d;
        int i8 = (i7 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.e;
        int i9 = ((((((i8 + ((int) (j8 ^ (j8 >>> 32)))) * 31) + (this.f9844f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.f9846i ? 1 : 0);
        long j9 = this.f9847j;
        return ((((((i9 * 961) + ((int) (j9 ^ (j9 >>> 32)))) * 31) + this.f9848k) * 31) + this.f9849l) * 31;
    }
}
