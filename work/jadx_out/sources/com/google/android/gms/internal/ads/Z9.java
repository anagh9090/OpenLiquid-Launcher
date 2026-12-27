package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class Z9 implements InterfaceC0944m9 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f11134k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0690ga f11135l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ V9 f11136m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ W4.h f11137n;

    public Z9(W4.h hVar, long j6, C0690ga c0690ga, V9 v9) {
        this.f11134k = j6;
        this.f11135l = c0690ga;
        this.f11136m = v9;
        this.f11137n = hVar;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
    public final void f(Object obj, Map map) {
        A1.r.f67A.f75j.getClass();
        com.google.android.gms.ads.internal.util.E.k("onGmsg /jsLoaded. JsLoaded latency is " + (System.currentTimeMillis() - this.f11134k) + " ms.");
        com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > /jsLoaded handler: Trying to acquire lock");
        synchronized (this.f11137n.f3981b) {
            com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > /jsLoaded handler: Lock acquired");
            if (((AtomicInteger) this.f11135l.f6136l).get() != -1 && ((AtomicInteger) this.f11135l.f6136l).get() != 1) {
                this.f11137n.f3980a = 0;
                V9 v9 = this.f11136m;
                v9.k("/log", AbstractC0900l9.g);
                v9.k("/result", AbstractC0900l9.f12904o);
                ((C0264Cd) this.f11135l.f6135k).b(this.f11136m);
                this.f11137n.g = this.f11135l;
                com.google.android.gms.ads.internal.util.E.k("Successfully loaded JS Engine.");
                com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > /jsLoaded handler: Lock released");
                return;
            }
            com.google.android.gms.ads.internal.util.E.k("loadJavascriptEngine > /jsLoaded handler: Lock released, the promise is already settled");
        }
    }
}
