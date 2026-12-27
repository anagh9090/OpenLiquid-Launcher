package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.pq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1100pq {

    /* renamed from: a, reason: collision with root package name */
    public final Context f13705a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f13706b;

    /* renamed from: c, reason: collision with root package name */
    public final C1308uf f13707c;

    /* renamed from: d, reason: collision with root package name */
    public final Ao f13708d;
    public final C1187rq e;

    /* renamed from: f, reason: collision with root package name */
    public B7 f13709f;
    public final RunnableC1540zr g;

    /* renamed from: h, reason: collision with root package name */
    public final Hq f13710h;

    /* renamed from: i, reason: collision with root package name */
    public C0925lr f13711i;

    public C1100pq(Context context, Executor executor, C1308uf c1308uf, Ao ao, C1187rq c1187rq, Hq hq) {
        this.f13705a = context;
        this.f13706b = executor;
        this.f13707c = c1308uf;
        this.f13708d = ao;
        this.f13710h = hq;
        this.e = c1187rq;
        this.g = c1308uf.A();
    }

    public final boolean a() {
        C0925lr c0925lr = this.f13711i;
        if (c0925lr != null && !c0925lr.f13031m.isDone()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Object, com.google.android.gms.internal.ads.zh] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object, com.google.android.gms.internal.ads.zh] */
    public final boolean b(B1.V0 v02, String str, K k5, Fo fo) {
        C0273Df c0273Df;
        RunnableC1496yr runnableC1496yr;
        Executor executor = this.f13706b;
        if (str == null) {
            E1.k.e("Ad unit ID should not be null for interstitial ad.");
            executor.execute(new RunnableC0746hm(8, this));
            return false;
        }
        if (a()) {
            return false;
        }
        C1161r7 c1161r7 = AbstractC1293u7.Y7;
        B1.r rVar = B1.r.f441d;
        boolean booleanValue = ((Boolean) rVar.f444c.a(c1161r7)).booleanValue();
        C1308uf c1308uf = this.f13707c;
        if (booleanValue && v02.f351p) {
            ((Pl) c1308uf.f14858v.e()).e(true);
        }
        Pair pair = new Pair("api-call", Long.valueOf(v02.f345J));
        A1.r.f67A.f75j.getClass();
        Bundle g = L.g(pair, new Pair("dynamite-enter", Long.valueOf(System.currentTimeMillis())));
        Hq hq = this.f13710h;
        hq.f8647c = str;
        hq.f8646b = ((C0968mq) k5).f13168b;
        hq.f8645a = v02;
        hq.f8662t = g;
        Iq a6 = hq.a();
        int c02 = L.c0(a6);
        Context context = this.f13705a;
        InterfaceC1320ur u4 = K.u(context, c02, 4, v02);
        boolean booleanValue2 = ((Boolean) rVar.f444c.a(AbstractC1293u7.p7)).booleanValue();
        Ao ao = this.f13708d;
        if (booleanValue2) {
            C1308uf c1308uf2 = c1308uf.f14827b;
            ?? obj = new Object();
            obj.f15890a = context;
            obj.f15891b = a6;
            C1530zh c1530zh = new C1530zh(obj);
            Ai ai = new Ai();
            ai.b(ao, executor);
            ai.c(ao, executor);
            c0273Df = new C0273Df(c1308uf2, new Bi(ai), c1530zh, new Yi(), new C0922lo(0, this.f13709f), null, null);
        } else {
            Ai ai2 = new Ai();
            HashSet hashSet = ai2.f7194h;
            HashSet hashSet2 = ai2.e;
            C1187rq c1187rq = this.e;
            if (c1187rq != null) {
                hashSet2.add(new Oi(c1187rq, executor));
                hashSet.add(new Oi(c1187rq, executor));
                ai2.a(c1187rq, executor);
            }
            C1308uf c1308uf3 = c1308uf.f14827b;
            ?? obj2 = new Object();
            obj2.f15890a = context;
            obj2.f15891b = a6;
            C1530zh c1530zh2 = new C1530zh(obj2);
            ai2.b(ao, executor);
            hashSet2.add(new Oi(ao, executor));
            hashSet.add(new Oi(ao, executor));
            ai2.a(ao, executor);
            ai2.f7191c.add(new Oi(ao, executor));
            ai2.d(ao, executor);
            ai2.c(ao, executor);
            ai2.f7199m.add(new Oi(ao, executor));
            ai2.f7198l.add(new Oi(ao, executor));
            c0273Df = new C0273Df(c1308uf3, new Bi(ai2), c1530zh2, new Yi(), new C0922lo(0, this.f13709f), null, null);
        }
        if (((Boolean) O7.f9566c.t()).booleanValue()) {
            runnableC1496yr = (RunnableC1496yr) c0273Df.f7750r0.e();
            runnableC1496yr.i(4);
            runnableC1496yr.b(v02.f361z);
            runnableC1496yr.f(v02.f358w);
        } else {
            runnableC1496yr = null;
        }
        C0653fh c0653fh = (C0653fh) c0273Df.f7672J0.e();
        C0925lr a7 = c0653fh.a(c0653fh.b());
        this.f13711i = a7;
        a7.a(new Rv(0, a7, new C0031n(this, fo, runnableC1496yr, u4, c0273Df, 11, false)), executor);
        return true;
    }
}
