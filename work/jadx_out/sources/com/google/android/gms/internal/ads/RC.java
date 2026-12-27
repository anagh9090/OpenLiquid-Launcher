package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;

/* loaded from: classes.dex */
public final class RC {

    /* renamed from: a, reason: collision with root package name */
    public final Context f9958a;

    /* renamed from: b, reason: collision with root package name */
    public final C1537zo f9959b;

    /* renamed from: c, reason: collision with root package name */
    public final C1103pt f9960c;

    /* renamed from: d, reason: collision with root package name */
    public final C0533cs f9961d;
    public Lt e;

    /* renamed from: f, reason: collision with root package name */
    public Lt f9962f;
    public final C0533cs g;

    /* renamed from: h, reason: collision with root package name */
    public final Looper f9963h;

    /* renamed from: i, reason: collision with root package name */
    public final int f9964i;

    /* renamed from: j, reason: collision with root package name */
    public final C0946mB f9965j;

    /* renamed from: k, reason: collision with root package name */
    public final int f9966k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f9967l;

    /* renamed from: m, reason: collision with root package name */
    public final AD f9968m;

    /* renamed from: n, reason: collision with root package name */
    public final long f9969n;

    /* renamed from: o, reason: collision with root package name */
    public final long f9970o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f9971p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f9972q;

    /* renamed from: r, reason: collision with root package name */
    public final String f9973r;

    /* renamed from: s, reason: collision with root package name */
    public final MC f9974s;

    public RC(Context context, O4 o42) {
        C1103pt c1103pt = new C1103pt(7, o42);
        C0533cs c0533cs = new C0533cs(context, 7);
        C0441an c0441an = new C0441an(context, 3);
        Gy gy = new Gy(14);
        C0533cs c0533cs2 = new C0533cs(context, 8);
        context.getClass();
        this.f9958a = context;
        this.f9960c = c1103pt;
        this.f9961d = c0533cs;
        this.e = c0441an;
        this.f9962f = gy;
        this.g = c0533cs2;
        int i6 = AbstractC1230sp.f14158a;
        Looper myLooper = Looper.myLooper();
        this.f9963h = myLooper == null ? Looper.getMainLooper() : myLooper;
        this.f9965j = C0946mB.f13096b;
        this.f9966k = 1;
        this.f9967l = true;
        this.f9968m = AD.f7170c;
        this.f9974s = new MC(AbstractC1230sp.u(20L), AbstractC1230sp.u(500L));
        this.f9959b = C1537zo.f15910a;
        this.f9969n = 500L;
        this.f9970o = 2000L;
        this.f9971p = true;
        this.f9973r = "";
        this.f9964i = -1000;
    }
}
