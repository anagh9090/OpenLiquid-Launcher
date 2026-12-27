package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final /* synthetic */ class X9 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10915k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0690ga f10916l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ V9 f10917m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ ArrayList f10918n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f10919o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ W4.h f10920p;

    public /* synthetic */ X9(W4.h hVar, C0690ga c0690ga, V9 v9, ArrayList arrayList, long j6, int i6) {
        this.f10915k = i6;
        this.f10920p = hVar;
        this.f10916l = c0690ga;
        this.f10917m = v9;
        this.f10918n = arrayList;
        this.f10919o = j6;
    }

    private final void a() {
        W4.h hVar = this.f10920p;
        C0690ga c0690ga = this.f10916l;
        V9 v9 = this.f10917m;
        ArrayList arrayList = this.f10918n;
        long j6 = this.f10919o;
        hVar.getClass();
        com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Trying to acquire lock");
        synchronized (hVar.f3981b) {
            try {
                com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock acquired");
                if (((AtomicInteger) c0690ga.f6136l).get() != -1 && ((AtomicInteger) c0690ga.f6136l).get() != 1) {
                    C1161r7 c1161r7 = AbstractC1293u7.S6;
                    B1.r rVar = B1.r.f441d;
                    if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                        c0690ga.j("SdkJavascriptFactory.loadJavascriptEngine.setLoadedListener", new TimeoutException("Unable to receive /jsLoaded GMSG."));
                    } else {
                        c0690ga.i();
                    }
                    AbstractC0257Bd.e.execute(new Y9(v9, 0));
                    String valueOf = String.valueOf(rVar.f444c.a(AbstractC1293u7.f14564b));
                    int i6 = ((AtomicInteger) c0690ga.f6136l).get();
                    int i7 = hVar.f3980a;
                    String valueOf2 = String.valueOf(arrayList.get(0));
                    A1.r.f67A.f75j.getClass();
                    com.google.android.gms.ads.internal.util.E.k("Could not receive /jsLoaded in " + valueOf + " ms. JS engine session reference status(onEngLoadedTimeout) is " + i6 + ". Update status(onEngLoadedTimeout) is " + i7 + ". LoadNewJavascriptEngine(onEngLoadedTimeout) latency is " + valueOf2 + " ms. Total latency(onEngLoadedTimeout) is " + (System.currentTimeMillis() - j6) + " ms. Rejecting.");
                    com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock released");
                    return;
                }
                com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock released, the promise is already settled");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        String concat;
        switch (this.f10915k) {
            case 0:
                a();
                return;
            default:
                com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Trying to acquire lock");
                synchronized (this.f10920p.f3981b) {
                    try {
                        com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock acquired");
                        if (((AtomicInteger) this.f10916l.f6136l).get() != -1 && ((AtomicInteger) this.f10916l.f6136l).get() != 1) {
                            C1161r7 c1161r7 = AbstractC1293u7.S6;
                            B1.r rVar = B1.r.f441d;
                            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                                this.f10916l.j("SdkJavascriptFactory.loadJavascriptEngine.Runnable", new TimeoutException("Unable to fully load JS engine."));
                            } else {
                                this.f10916l.i();
                            }
                            AbstractC0257Bd.e.execute(new Y9(this.f10917m, 1));
                            String valueOf = String.valueOf(rVar.f444c.a(AbstractC1293u7.f14570c));
                            int i6 = ((AtomicInteger) this.f10916l.f6136l).get();
                            int i7 = this.f10920p.f3980a;
                            if (this.f10918n.isEmpty()) {
                                concat = ". Still waiting for the engine to be loaded";
                            } else {
                                concat = ". While waiting for the /jsLoaded gmsg, observed the loadNewJavascriptEngine latency is ".concat(String.valueOf(this.f10918n.get(0)));
                            }
                            A1.r.f67A.f75j.getClass();
                            com.google.android.gms.ads.internal.util.E.k("Could not finish the full JS engine loading in " + valueOf + " ms. JS engine session reference status(fullLoadTimeout) is " + i6 + ". Update status(fullLoadTimeout) is " + i7 + concat + " ms. Total latency(fullLoadTimeout) is " + (System.currentTimeMillis() - this.f10919o) + " ms at timeout. Rejecting.");
                            com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released");
                            return;
                        }
                        com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released, the promise is already settled");
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
