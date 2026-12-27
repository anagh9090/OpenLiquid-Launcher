package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class Wp {

    /* renamed from: a, reason: collision with root package name */
    public final Context f10860a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f10861b;

    /* renamed from: c, reason: collision with root package name */
    public final C1308uf f10862c;

    /* renamed from: d, reason: collision with root package name */
    public final Vp f10863d;
    public final InterfaceC0880kq e;

    /* renamed from: f, reason: collision with root package name */
    public final E1.a f10864f;
    public final FrameLayout g;

    /* renamed from: h, reason: collision with root package name */
    public final RunnableC1540zr f10865h;

    /* renamed from: i, reason: collision with root package name */
    public final Hq f10866i;

    /* renamed from: j, reason: collision with root package name */
    public W2.a f10867j;

    public Wp(Context context, Executor executor, C1308uf c1308uf, InterfaceC0880kq interfaceC0880kq, Vp vp, Hq hq, E1.a aVar) {
        this.f10860a = context;
        this.f10861b = executor;
        this.f10862c = c1308uf;
        this.e = interfaceC0880kq;
        this.f10863d = vp;
        this.f10866i = hq;
        this.f10864f = aVar;
        this.g = new FrameLayout(context);
        this.f10865h = c1308uf.A();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004b A[Catch: all -> 0x0027, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0027, blocks: (B:39:0x0011, B:11:0x004b, B:22:0x0073, B:24:0x007b, B:27:0x00ab, B:29:0x00af), top: B:38:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d A[Catch: all -> 0x013d, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x013d, blocks: (B:4:0x0003, B:7:0x002c, B:15:0x005d, B:19:0x0063, B:25:0x0094, B:30:0x00bc, B:37:0x0044), top: B:3:0x0003 }] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object, com.google.android.gms.internal.ads.Sp] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean a(B1.V0 v02, String str, K k5, Fo fo) {
        Throwable th;
        boolean z5;
        int i6;
        C1161r7 c1161r7;
        B1.r rVar;
        RunnableC1496yr runnableC1496yr;
        try {
            try {
                if (((Boolean) T7.f10282d.t()).booleanValue()) {
                    try {
                        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.ia)).booleanValue()) {
                            z5 = true;
                            i6 = this.f10864f.f1052m;
                            c1161r7 = AbstractC1293u7.ja;
                            rVar = B1.r.f441d;
                            if (i6 >= ((Integer) rVar.f444c.a(c1161r7)).intValue() || !z5) {
                                W1.w.b("loadAd must be called on the main UI thread.");
                            }
                            if (str != null) {
                                E1.k.e("Ad unit ID should not be null for app open ad.");
                                this.f10861b.execute(new RunnableC0746hm(6, this));
                                return false;
                            }
                            if (this.f10867j != null) {
                                return false;
                            }
                            if (((Boolean) O7.f9566c.t()).booleanValue()) {
                                InterfaceC0880kq interfaceC0880kq = this.e;
                                if (interfaceC0880kq.j() != null) {
                                    runnableC1496yr = ((C1440xf) interfaceC0880kq.j()).g();
                                    runnableC1496yr.i(7);
                                    runnableC1496yr.b(v02.f361z);
                                    runnableC1496yr.f(v02.f358w);
                                    L.o(this.f10860a, v02.f351p);
                                    if (((Boolean) rVar.f444c.a(AbstractC1293u7.Y7)).booleanValue() && v02.f351p) {
                                        ((Pl) this.f10862c.f14858v.e()).e(true);
                                    }
                                    Pair pair = new Pair("api-call", Long.valueOf(v02.f345J));
                                    A1.r.f67A.f75j.getClass();
                                    Bundle g = L.g(pair, new Pair("dynamite-enter", Long.valueOf(System.currentTimeMillis())));
                                    Hq hq = this.f10866i;
                                    hq.f8647c = str;
                                    hq.f8646b = B1.Y0.b();
                                    hq.f8645a = v02;
                                    hq.f8662t = g;
                                    Context context = this.f10860a;
                                    Iq a6 = hq.a();
                                    InterfaceC1320ur u4 = K.u(context, L.c0(a6), 7, v02);
                                    ?? obj = new Object();
                                    obj.f10242a = a6;
                                    W2.a g5 = this.e.g(new C0339Ob(obj, null, 27, false), new Yi(18, this));
                                    this.f10867j = g5;
                                    g5.a(new Rv(0, g5, new C0031n(this, fo, runnableC1496yr, u4, obj, 10, false)), this.f10861b);
                                    return true;
                                }
                            }
                            runnableC1496yr = null;
                            L.o(this.f10860a, v02.f351p);
                            if (((Boolean) rVar.f444c.a(AbstractC1293u7.Y7)).booleanValue()) {
                                ((Pl) this.f10862c.f14858v.e()).e(true);
                            }
                            Pair pair2 = new Pair("api-call", Long.valueOf(v02.f345J));
                            A1.r.f67A.f75j.getClass();
                            Bundle g6 = L.g(pair2, new Pair("dynamite-enter", Long.valueOf(System.currentTimeMillis())));
                            Hq hq2 = this.f10866i;
                            hq2.f8647c = str;
                            hq2.f8646b = B1.Y0.b();
                            hq2.f8645a = v02;
                            hq2.f8662t = g6;
                            Context context2 = this.f10860a;
                            Iq a62 = hq2.a();
                            InterfaceC1320ur u42 = K.u(context2, L.c0(a62), 7, v02);
                            ?? obj2 = new Object();
                            obj2.f10242a = a62;
                            W2.a g52 = this.e.g(new C0339Ob(obj2, null, 27, false), new Yi(18, this));
                            this.f10867j = g52;
                            g52.a(new Rv(0, g52, new C0031n(this, fo, runnableC1496yr, u42, obj2, 10, false)), this.f10861b);
                            return true;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                z5 = false;
                i6 = this.f10864f.f1052m;
                c1161r7 = AbstractC1293u7.ja;
                rVar = B1.r.f441d;
                if (i6 >= ((Integer) rVar.f444c.a(c1161r7)).intValue()) {
                }
                W1.w.b("loadAd must be called on the main UI thread.");
                if (str != null) {
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, com.google.android.gms.internal.ads.zh] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, com.google.android.gms.internal.ads.zh] */
    public final synchronized C1396wf b(InterfaceC0836jq interfaceC0836jq) {
        Sp sp = (Sp) interfaceC0836jq;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.o7)).booleanValue()) {
            ?? obj = new Object();
            obj.f15890a = this.f10860a;
            obj.f15891b = sp.f10242a;
            C1530zh c1530zh = new C1530zh(obj);
            Ai ai = new Ai();
            ai.f7198l.add(new Oi(this.f10863d, this.f10861b));
            ai.d(this.f10863d, this.f10861b);
            Bi bi = new Bi(ai);
            C1396wf c1396wf = new C1396wf(this.f10862c.f14827b, 0);
            c1396wf.f15188f = c1530zh;
            c1396wf.e = bi;
            return c1396wf;
        }
        Vp vp = this.f10863d;
        Vp vp2 = new Vp(vp.f10726k);
        vp2.f10733r = vp;
        Ai ai2 = new Ai();
        ai2.a(vp2, this.f10861b);
        ai2.g.add(new Oi(vp2, this.f10861b));
        ai2.f7200n.add(new Oi(vp2, this.f10861b));
        ai2.f7199m.add(new Oi(vp2, this.f10861b));
        ai2.f7198l.add(new Oi(vp2, this.f10861b));
        ai2.d(vp2, this.f10861b);
        ai2.f7201o = vp2;
        ?? obj2 = new Object();
        obj2.f15890a = this.f10860a;
        obj2.f15891b = sp.f10242a;
        C1530zh c1530zh2 = new C1530zh(obj2);
        Bi bi2 = new Bi(ai2);
        C1396wf c1396wf2 = new C1396wf(this.f10862c.f14827b, 0);
        c1396wf2.f15188f = c1530zh2;
        c1396wf2.e = bi2;
        return c1396wf2;
    }
}
