package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.fp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0661fp implements Gp {

    /* renamed from: k, reason: collision with root package name */
    public static final Object f12174k = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Context f12175a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12176b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12177c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12178d;
    public final C0697gh e;

    /* renamed from: f, reason: collision with root package name */
    public final Tq f12179f;
    public final Iq g;

    /* renamed from: h, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.H f12180h = A1.r.f67A.g.d();

    /* renamed from: i, reason: collision with root package name */
    public final C0788il f12181i;

    /* renamed from: j, reason: collision with root package name */
    public final C0959mh f12182j;

    public C0661fp(Context context, String str, String str2, C0697gh c0697gh, Tq tq, Iq iq, C0788il c0788il, C0959mh c0959mh, long j6) {
        this.f12175a = context;
        this.f12176b = str;
        this.f12177c = str2;
        this.e = c0697gh;
        this.f12179f = tq;
        this.g = iq;
        this.f12181i = c0788il;
        this.f12182j = c0959mh;
        this.f12178d = j6;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final int b() {
        return 12;
    }

    @Override // com.google.android.gms.internal.ads.Gp
    public final W2.a e() {
        String str;
        Bundle bundle = new Bundle();
        C0788il c0788il = this.f12181i;
        c0788il.f12534a.put("seq_num", this.f12176b);
        C1161r7 c1161r7 = AbstractC1293u7.f14513S1;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            A1.r.f67A.f75j.getClass();
            c0788il.a("tsacc", String.valueOf(System.currentTimeMillis() - this.f12178d));
            if (true != com.google.android.gms.ads.internal.util.J.e(this.f12175a)) {
                str = "1";
            } else {
                str = "0";
            }
            c0788il.a("foreground", str);
        }
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14544X4)).booleanValue()) {
            this.e.e(this.g.f8777d);
            bundle.putAll(this.f12179f.a());
        }
        return At.Q(new C0617ep(0, this, bundle));
    }
}
