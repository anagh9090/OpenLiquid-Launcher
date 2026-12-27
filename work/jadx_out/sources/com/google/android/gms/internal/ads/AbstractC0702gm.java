package com.google.android.gms.internal.ads;

import W1.InterfaceC0137b;
import W1.InterfaceC0138c;
import android.content.Context;
import android.os.Binder;

/* renamed from: com.google.android.gms.internal.ads.gm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0702gm implements InterfaceC0137b, InterfaceC0138c {

    /* renamed from: k, reason: collision with root package name */
    public final C0264Cd f12280k = new C0264Cd();

    /* renamed from: l, reason: collision with root package name */
    public final Object f12281l = new Object();

    /* renamed from: m, reason: collision with root package name */
    public boolean f12282m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f12283n = false;

    /* renamed from: o, reason: collision with root package name */
    public C0910lc f12284o;

    /* renamed from: p, reason: collision with root package name */
    public C0767i6 f12285p;

    public static void b(Context context, C0264Cd c0264Cd, Wv wv) {
        if (!((Boolean) N7.f9446j.t()).booleanValue() && !((Boolean) N7.f9444h.t()).booleanValue()) {
            return;
        }
        c0264Cd.a(new Rv(0, c0264Cd, new C0533cs(context, 5)), wv);
    }

    @Override // W1.InterfaceC0137b
    public final void O(int i6) {
        E1.k.d("Cannot connect to remote service, fallback to local instance.");
    }

    public final void a() {
        synchronized (this.f12281l) {
            try {
                this.f12283n = true;
                if (!this.f12285p.a()) {
                    if (this.f12285p.f()) {
                    }
                    Binder.flushPendingCommands();
                }
                this.f12285p.k();
                Binder.flushPendingCommands();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f0(T1.b bVar) {
        E1.k.d("Disconnected from remote ad request service.");
        this.f12280k.c(new Xl(1));
    }
}
