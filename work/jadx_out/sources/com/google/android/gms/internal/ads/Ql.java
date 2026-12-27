package com.google.android.gms.internal.ads;

import B1.InterfaceC0024j0;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;

/* loaded from: classes.dex */
public final class Ql implements D1.j, InterfaceC0402Ye {

    /* renamed from: k, reason: collision with root package name */
    public final Context f9874k;

    /* renamed from: l, reason: collision with root package name */
    public final E1.a f9875l;

    /* renamed from: m, reason: collision with root package name */
    public Pl f9876m;

    /* renamed from: n, reason: collision with root package name */
    public C0354Qe f9877n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f9878o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f9879p;

    /* renamed from: q, reason: collision with root package name */
    public long f9880q;

    /* renamed from: r, reason: collision with root package name */
    public InterfaceC0024j0 f9881r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f9882s;

    public Ql(Context context, E1.a aVar) {
        this.f9874k = context;
        this.f9875l = aVar;
    }

    @Override // D1.j
    public final void O() {
    }

    @Override // D1.j
    public final synchronized void U2(int i6) {
        this.f9877n.destroy();
        if (!this.f9882s) {
            com.google.android.gms.ads.internal.util.E.k("Inspector closed.");
            InterfaceC0024j0 interfaceC0024j0 = this.f9881r;
            if (interfaceC0024j0 != null) {
                try {
                    interfaceC0024j0.c3(null);
                } catch (RemoteException unused) {
                }
            }
        }
        this.f9879p = false;
        this.f9878o = false;
        this.f9880q = 0L;
        this.f9882s = false;
        this.f9881r = null;
    }

    public final synchronized void a(InterfaceC0024j0 interfaceC0024j0, C0988n9 c0988n9, C0594e9 c0594e9, C0988n9 c0988n92) {
        if (!c(interfaceC0024j0)) {
            return;
        }
        try {
            A1.r rVar = A1.r.f67A;
            C0515ca c0515ca = rVar.f71d;
            C0354Qe f6 = C0515ca.f(this.f9875l, new I2.F(0, 0, 0), this.f9874k, null, new C1073p6(), null, null, null, null, null, null, "", null, false, false);
            this.f9877n = f6;
            C0390We c0390We = f6.f9850k.f10198x;
            if (c0390We == null) {
                E1.k.h("Failed to obtain a web view for the ad inspector");
                try {
                    rVar.g.i("InspectorUi.openInspector 2", new NullPointerException("Failed to obtain a web view for the ad inspector"));
                    interfaceC0024j0.c3(K.G(17, "Failed to obtain a web view for the ad inspector", null));
                    return;
                } catch (RemoteException e) {
                    A1.r.f67A.g.i("InspectorUi.openInspector 3", e);
                    return;
                }
            }
            this.f9881r = interfaceC0024j0;
            c0390We.r(null, null, null, null, null, false, null, null, null, null, null, null, null, c0988n9, null, new C0594e9(5, this.f9874k), c0594e9, c0988n92, null);
            c0390We.f10826q = this;
            C0354Qe c0354Qe = this.f9877n;
            c0354Qe.f9850k.loadUrl((String) B1.r.f441d.f444c.a(AbstractC1293u7.Z7));
            P2.e.l(this.f9874k, new AdOverlayInfoParcel(this, this.f9877n, this.f9875l), true);
            rVar.f75j.getClass();
            this.f9880q = System.currentTimeMillis();
        } catch (C0336Ne e4) {
            E1.k.j(5);
            try {
                A1.r.f67A.g.i("InspectorUi.openInspector 0", e4);
                interfaceC0024j0.c3(K.G(17, "Failed to obtain a web view for the ad inspector", null));
            } catch (RemoteException e6) {
                A1.r.f67A.g.i("InspectorUi.openInspector 1", e6);
            }
        }
    }

    public final synchronized void b(String str) {
        if (this.f9878o && this.f9879p) {
            AbstractC0257Bd.e.execute(new Rv(29, this, str));
        }
    }

    public final synchronized boolean c(InterfaceC0024j0 interfaceC0024j0) {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Y7)).booleanValue()) {
            E1.k.h("Ad inspector had an internal error.");
            try {
                interfaceC0024j0.c3(K.G(16, null, null));
            } catch (RemoteException unused) {
            }
            return false;
        }
        if (this.f9876m == null) {
            E1.k.h("Ad inspector had an internal error.");
            try {
                A1.r.f67A.g.i("InspectorUi.shouldOpenUi", new NullPointerException("InspectorManager null"));
                interfaceC0024j0.c3(K.G(16, null, null));
            } catch (RemoteException unused2) {
            }
            return false;
        }
        if (!this.f9878o && !this.f9879p) {
            A1.r.f67A.f75j.getClass();
            if (System.currentTimeMillis() >= this.f9880q + ((Integer) r1.f444c.a(AbstractC1293u7.b8)).intValue()) {
                return true;
            }
        }
        E1.k.h("Ad inspector cannot be opened because it is already open.");
        try {
            interfaceC0024j0.c3(K.G(19, null, null));
        } catch (RemoteException unused3) {
        }
        return false;
    }

    @Override // D1.j
    public final void d3() {
    }

    @Override // D1.j
    public final synchronized void f0() {
        this.f9879p = true;
        b("");
    }

    @Override // D1.j
    public final void v2() {
    }

    @Override // D1.j
    public final void w3() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0402Ye
    public final synchronized void y(String str, int i6, String str2, boolean z5) {
        if (z5) {
            com.google.android.gms.ads.internal.util.E.k("Ad inspector loaded.");
            this.f9878o = true;
            b("");
            return;
        }
        E1.k.h("Ad inspector failed to load.");
        try {
            A1.r.f67A.g.i("InspectorUi.onAdWebViewFinishedLoading 0", new Exception("Failed to load UI. Error code: " + i6 + ", Description: " + str + ", Failing URL: " + str2));
            InterfaceC0024j0 interfaceC0024j0 = this.f9881r;
            if (interfaceC0024j0 != null) {
                interfaceC0024j0.c3(K.G(17, null, null));
            }
        } catch (RemoteException e) {
            A1.r.f67A.g.i("InspectorUi.onAdWebViewFinishedLoading 1", e);
        }
        this.f9882s = true;
        this.f9877n.destroy();
    }
}
