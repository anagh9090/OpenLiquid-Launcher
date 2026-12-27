package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.tq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1275tq {

    /* renamed from: a, reason: collision with root package name */
    public final Context f14349a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f14350b;

    /* renamed from: c, reason: collision with root package name */
    public final C1308uf f14351c;

    /* renamed from: d, reason: collision with root package name */
    public final C1187rq f14352d;
    public final InterfaceC0880kq e;

    /* renamed from: f, reason: collision with root package name */
    public final Fq f14353f;
    public final RunnableC1540zr g;

    /* renamed from: h, reason: collision with root package name */
    public final Hq f14354h;

    /* renamed from: i, reason: collision with root package name */
    public W2.a f14355i;

    public C1275tq(Context context, Executor executor, C1308uf c1308uf, InterfaceC0880kq interfaceC0880kq, C1187rq c1187rq, Hq hq, Fq fq) {
        this.f14349a = context;
        this.f14350b = executor;
        this.f14351c = c1308uf;
        this.e = interfaceC0880kq;
        this.f14352d = c1187rq;
        this.f14354h = hq;
        this.f14353f = fq;
        this.g = c1308uf.A();
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, com.google.android.gms.internal.ads.sq] */
    public final boolean a(B1.V0 v02, String str, K k5, Fo fo) {
        RunnableC1496yr runnableC1496yr;
        Executor executor = this.f14350b;
        if (str == null) {
            E1.k.e("Ad unit ID should not be null for rewarded video ad.");
            executor.execute(new RunnableC0746hm(9, this));
            return false;
        }
        W2.a aVar = this.f14355i;
        if (aVar != null && !aVar.isDone()) {
            return false;
        }
        boolean booleanValue = ((Boolean) O7.f9566c.t()).booleanValue();
        InterfaceC0880kq interfaceC0880kq = this.e;
        if (booleanValue && interfaceC0880kq.j() != null) {
            runnableC1496yr = ((C0294Gf) interfaceC0880kq.j()).g();
            runnableC1496yr.i(5);
            runnableC1496yr.b(v02.f361z);
            runnableC1496yr.f(v02.f358w);
        } else {
            runnableC1496yr = null;
        }
        boolean z5 = v02.f351p;
        Context context = this.f14349a;
        L.o(context, z5);
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Y7)).booleanValue() && v02.f351p) {
            ((Pl) this.f14351c.f14858v.e()).e(true);
        }
        Pair pair = new Pair("api-call", Long.valueOf(v02.f345J));
        A1.r.f67A.f75j.getClass();
        Bundle g = L.g(pair, new Pair("dynamite-enter", Long.valueOf(System.currentTimeMillis())));
        Hq hq = this.f14354h;
        hq.f8647c = str;
        hq.f8646b = new B1.Y0("reward_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false);
        hq.f8645a = v02;
        hq.f8662t = g;
        Iq a6 = hq.a();
        InterfaceC1320ur u4 = K.u(context, L.c0(a6), 5, v02);
        ?? obj = new Object();
        obj.f14169a = a6;
        W2.a g5 = interfaceC0880kq.g(new C0339Ob(obj, null, 27, false), new Yi(21, this));
        this.f14355i = g5;
        g5.a(new Rv(0, g5, new C0031n(this, fo, runnableC1496yr, u4, obj, 12, false)), executor);
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, com.google.android.gms.internal.ads.zh] */
    public final C1396wf b(InterfaceC0836jq interfaceC0836jq) {
        C1396wf c1396wf = new C1396wf(this.f14351c.f14827b, 1);
        ?? obj = new Object();
        obj.f15890a = this.f14349a;
        obj.f15891b = ((C1231sq) interfaceC0836jq).f14169a;
        obj.f15893d = this.f14353f;
        c1396wf.f15188f = new C1530zh(obj);
        c1396wf.e = new Bi(new Ai());
        return c1396wf;
    }
}
