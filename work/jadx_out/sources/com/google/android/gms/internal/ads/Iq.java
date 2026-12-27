package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import java.util.ArrayList;
import x1.C2231a;

/* loaded from: classes.dex */
public final class Iq {

    /* renamed from: a, reason: collision with root package name */
    public final B1.S0 f8774a;

    /* renamed from: b, reason: collision with root package name */
    public final L9 f8775b;

    /* renamed from: c, reason: collision with root package name */
    public final Ao f8776c;

    /* renamed from: d, reason: collision with root package name */
    public final B1.V0 f8777d;
    public final B1.Y0 e;

    /* renamed from: f, reason: collision with root package name */
    public final String f8778f;
    public final ArrayList g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f8779h;

    /* renamed from: i, reason: collision with root package name */
    public final C1119q8 f8780i;

    /* renamed from: j, reason: collision with root package name */
    public final B1.b1 f8781j;

    /* renamed from: k, reason: collision with root package name */
    public final int f8782k;

    /* renamed from: l, reason: collision with root package name */
    public final C2231a f8783l;

    /* renamed from: m, reason: collision with root package name */
    public final x1.d f8784m;

    /* renamed from: n, reason: collision with root package name */
    public final B1.O f8785n;

    /* renamed from: o, reason: collision with root package name */
    public final J0.n f8786o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f8787p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f8788q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f8789r;

    /* renamed from: s, reason: collision with root package name */
    public final Bundle f8790s;

    /* renamed from: t, reason: collision with root package name */
    public final B1.S f8791t;

    public Iq(Hq hq) {
        boolean z5;
        this.e = hq.f8646b;
        this.f8778f = hq.f8647c;
        this.f8791t = hq.f8663u;
        B1.V0 v02 = hq.f8645a;
        int i6 = v02.f346k;
        if (v02.f353r || hq.e) {
            z5 = true;
        } else {
            z5 = false;
        }
        int t5 = com.google.android.gms.ads.internal.util.J.t(v02.f342G);
        B1.V0 v03 = hq.f8645a;
        this.f8777d = new B1.V0(i6, v02.f347l, v02.f348m, v02.f349n, v02.f350o, v02.f351p, v02.f352q, z5, v02.f354s, v02.f355t, v02.f356u, v02.f357v, v02.f358w, v02.f359x, v02.f360y, v02.f361z, v02.f336A, v02.f337B, v02.f338C, v02.f339D, v02.f340E, v02.f341F, t5, v03.f343H, v03.f344I, v03.f345J);
        B1.S0 s02 = hq.f8648d;
        C1119q8 c1119q8 = null;
        if (s02 == null) {
            C1119q8 c1119q82 = hq.f8650h;
            if (c1119q82 != null) {
                s02 = c1119q82.f13777p;
            } else {
                s02 = null;
            }
        }
        this.f8774a = s02;
        ArrayList arrayList = hq.f8649f;
        this.g = arrayList;
        this.f8779h = hq.g;
        if (arrayList != null && (c1119q8 = hq.f8650h) == null) {
            c1119q8 = new C1119q8(new x1.c(new x1.c()));
        }
        this.f8780i = c1119q8;
        this.f8781j = hq.f8651i;
        this.f8782k = hq.f8655m;
        this.f8783l = hq.f8652j;
        this.f8784m = hq.f8653k;
        this.f8785n = hq.f8654l;
        this.f8775b = hq.f8656n;
        this.f8786o = new J0.n(hq.f8657o);
        this.f8787p = hq.f8658p;
        this.f8788q = hq.f8659q;
        this.f8776c = hq.f8660r;
        this.f8789r = hq.f8661s;
        this.f8790s = hq.f8662t;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [com.google.android.gms.internal.ads.W8, com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.google.android.gms.internal.ads.W8, com.google.android.gms.internal.ads.w5] */
    public final W8 a() {
        C2231a c2231a = this.f8783l;
        x1.d dVar = this.f8784m;
        if (dVar != null || c2231a != null) {
            if (dVar != null) {
                IBinder iBinder = dVar.f25027m;
                if (iBinder != null) {
                    int i6 = V8.f10525k;
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IShouldDelayBannerRenderingListener");
                    if (queryLocalInterface instanceof W8) {
                        return (W8) queryLocalInterface;
                    }
                    return new AbstractC1379w5(iBinder, "com.google.android.gms.ads.internal.formats.client.IShouldDelayBannerRenderingListener", 0);
                }
                return null;
            }
            IBinder iBinder2 = c2231a.f25019l;
            if (iBinder2 == null) {
                return null;
            }
            int i7 = V8.f10525k;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IShouldDelayBannerRenderingListener");
            if (queryLocalInterface2 instanceof W8) {
                return (W8) queryLocalInterface2;
            }
            return new AbstractC1379w5(iBinder2, "com.google.android.gms.ads.internal.formats.client.IShouldDelayBannerRenderingListener", 0);
        }
        return null;
    }

    public final boolean b() {
        return this.f8778f.matches((String) B1.r.f441d.f444c.a(AbstractC1293u7.f14497P2));
    }
}
