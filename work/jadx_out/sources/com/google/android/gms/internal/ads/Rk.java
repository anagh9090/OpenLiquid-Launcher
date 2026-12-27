package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: classes.dex */
public final class Rk {

    /* renamed from: a, reason: collision with root package name */
    public final Context f9999a;

    /* renamed from: b, reason: collision with root package name */
    public final L4 f10000b;

    /* renamed from: c, reason: collision with root package name */
    public final F7 f10001c;

    /* renamed from: d, reason: collision with root package name */
    public final E1.a f10002d;
    public final m2.h e;

    /* renamed from: f, reason: collision with root package name */
    public final C1073p6 f10003f;
    public final C0742hi g;

    /* renamed from: h, reason: collision with root package name */
    public final Vm f10004h;

    /* renamed from: i, reason: collision with root package name */
    public final Jq f10005i;

    public Rk(Context context, L4 l42, F7 f7, E1.a aVar, m2.h hVar, C1073p6 c1073p6, C0742hi c0742hi, Vm vm, Jq jq) {
        this.f9999a = context;
        this.f10000b = l42;
        this.f10001c = f7;
        this.f10002d = aVar;
        this.e = hVar;
        this.f10003f = c1073p6;
        this.g = c0742hi;
        this.f10004h = vm;
        this.f10005i = jq;
    }

    public final C0354Qe a(B1.Y0 y02, C1539zq c1539zq, Bq bq) {
        I2.F a6 = I2.F.a(y02);
        Yi yi = new Yi(4, this);
        E1.a aVar = this.f10002d;
        m2.h hVar = this.e;
        Vm vm = this.f10004h;
        Jq jq = this.f10005i;
        Context context = this.f9999a;
        String str = y02.f363k;
        return C0515ca.f(aVar, a6, context, this.f10000b, this.f10003f, this.f10001c, yi, vm, c1539zq, bq, jq, str, hVar, false, false);
    }
}
