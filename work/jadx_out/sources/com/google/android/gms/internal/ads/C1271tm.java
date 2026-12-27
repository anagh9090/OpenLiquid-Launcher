package com.google.android.gms.internal.ads;

import W1.AbstractC0140e;
import W1.InterfaceC0137b;
import W1.InterfaceC0138c;
import android.content.Context;
import android.os.Binder;
import android.os.Looper;
import android.os.RemoteException;
import java.util.Locale;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: com.google.android.gms.internal.ads.tm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1271tm implements InterfaceC0137b, InterfaceC0138c {

    /* renamed from: k, reason: collision with root package name */
    public final C0264Cd f14333k = new C0264Cd();

    /* renamed from: l, reason: collision with root package name */
    public boolean f14334l = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14335m = false;

    /* renamed from: n, reason: collision with root package name */
    public C0387Wb f14336n;

    /* renamed from: o, reason: collision with root package name */
    public Context f14337o;

    /* renamed from: p, reason: collision with root package name */
    public Looper f14338p;

    /* renamed from: q, reason: collision with root package name */
    public ScheduledExecutorService f14339q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f14340r;

    /* renamed from: s, reason: collision with root package name */
    public X1.a f14341s;

    public C1271tm(int i6) {
        this.f14340r = i6;
    }

    private final synchronized void a() {
        if (!this.f14335m) {
            this.f14335m = true;
            try {
                ((InterfaceC0604ec) this.f14336n.u()).v1((C0405Zb) this.f14341s, new BinderC1315um(this));
            } catch (RemoteException unused) {
                this.f14333k.c(new Xl(1));
            } catch (Throwable th) {
                A1.r.f67A.g.i("RemoteAdsServiceProxyClientTask.onConnected", th);
                this.f14333k.c(th);
            }
        }
    }

    private final synchronized void b() {
        if (!this.f14335m) {
            this.f14335m = true;
            try {
                ((InterfaceC0604ec) this.f14336n.u()).o0((C0393Xb) this.f14341s, new BinderC1315um(this));
            } catch (RemoteException unused) {
                this.f14333k.c(new Xl(1));
            } catch (Throwable th) {
                A1.r.f67A.g.i("RemoteAdsServiceSignalClientTask.onConnected", th);
                this.f14333k.c(th);
            }
        }
    }

    @Override // W1.InterfaceC0137b
    public void O(int i6) {
        switch (this.f14340r) {
            case 1:
                Locale locale = Locale.US;
                String str = "Remote ad service connection suspended, cause: " + i6 + ".";
                E1.k.d(str);
                this.f14333k.c(new Xl(1, str));
                return;
            default:
                Locale locale2 = Locale.US;
                String str2 = "Remote ad service connection suspended, cause: " + i6 + ".";
                E1.k.d(str2);
                this.f14333k.c(new Xl(1, str2));
                return;
        }
    }

    @Override // W1.InterfaceC0137b
    public final synchronized void Q() {
        switch (this.f14340r) {
            case 0:
                a();
                return;
            default:
                b();
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [W1.e, com.google.android.gms.internal.ads.Wb] */
    public final synchronized void c() {
        C1271tm c1271tm;
        Context context;
        try {
            try {
                if (this.f14336n == null) {
                    Context context2 = this.f14337o;
                    Looper looper = this.f14338p;
                    Context applicationContext = context2.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    } else {
                        context = context2;
                    }
                    c1271tm = this;
                    c1271tm.f14336n = new AbstractC0140e(8, c1271tm, this, context, looper);
                } else {
                    c1271tm = this;
                }
                c1271tm.f14336n.n();
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final synchronized void d() {
        try {
            this.f14335m = true;
            C0387Wb c0387Wb = this.f14336n;
            if (c0387Wb == null) {
                return;
            }
            if (!c0387Wb.a()) {
                if (this.f14336n.f()) {
                }
                Binder.flushPendingCommands();
            }
            this.f14336n.k();
            Binder.flushPendingCommands();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // W1.InterfaceC0138c
    public final void f0(T1.b bVar) {
        Locale locale = Locale.US;
        String str = "Remote ad service connection failed, cause: " + bVar.f3177l + ".";
        E1.k.d(str);
        this.f14333k.c(new Xl(1, str));
    }
}
