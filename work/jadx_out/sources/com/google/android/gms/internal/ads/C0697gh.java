package com.google.android.gms.internal.ads;

import B1.InterfaceC0005a;
import a2.C0162a;
import android.os.SystemClock;

/* renamed from: com.google.android.gms.internal.ads.gh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0697gh implements Vh, InterfaceC0005a, InterfaceC0828ji, Oh, Eh, InterfaceC1399wi {

    /* renamed from: k, reason: collision with root package name */
    public final C0162a f12268k;

    /* renamed from: l, reason: collision with root package name */
    public final C1174rd f12269l;

    public C0697gh(C0162a c0162a, C1174rd c1174rd) {
        this.f12268k = c0162a;
        this.f12269l = c1174rd;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1399wi
    public final void U(T6 t6) {
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void a() {
    }

    @Override // com.google.android.gms.internal.ads.Vh
    public final void a0() {
        C1174rd c1174rd = this.f12269l;
        synchronized (c1174rd.f13962d) {
            try {
                if (c1174rd.f13967k != -1) {
                    c1174rd.f13959a.getClass();
                    c1174rd.f13964h = SystemClock.elapsedRealtime();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void c() {
    }

    public final void e(B1.V0 v02) {
        C1174rd c1174rd = this.f12269l;
        synchronized (c1174rd.f13962d) {
            c1174rd.f13959a.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            c1174rd.f13966j = elapsedRealtime;
            c1174rd.f13960b.f(v02, elapsedRealtime);
        }
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void f() {
        C1174rd c1174rd = this.f12269l;
        synchronized (c1174rd.f13962d) {
            try {
                if (c1174rd.f13967k != -1 && !c1174rd.f13961c.isEmpty()) {
                    C1131qd c1131qd = (C1131qd) c1174rd.f13961c.getLast();
                    if (c1131qd.f13834b == -1) {
                        c1131qd.f13835c.f13959a.getClass();
                        c1131qd.f13834b = SystemClock.elapsedRealtime();
                        c1174rd.f13960b.a(c1174rd);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1399wi
    public final void g() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k(Eq eq) {
        C0162a c0162a = this.f12268k;
        C1174rd c1174rd = this.f12269l;
        c0162a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (c1174rd.f13962d) {
            try {
                c1174rd.f13967k = elapsedRealtime;
                if (elapsedRealtime != -1) {
                    c1174rd.f13960b.a(c1174rd);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0828ji
    public final void k0(C0910lc c0910lc) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1399wi
    public final void l(boolean z5) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1399wi
    public final void n0(boolean z5) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1399wi
    public final void r0(T6 t6) {
        C1174rd c1174rd = this.f12269l;
        synchronized (c1174rd.f13962d) {
            c1174rd.f13960b.e();
        }
    }

    @Override // com.google.android.gms.internal.ads.Oh
    public final void s() {
        C1174rd c1174rd = this.f12269l;
        synchronized (c1174rd.f13962d) {
            try {
                if (c1174rd.f13967k != -1 && c1174rd.g == -1) {
                    c1174rd.f13959a.getClass();
                    c1174rd.g = SystemClock.elapsedRealtime();
                    c1174rd.f13960b.a(c1174rd);
                }
                c1174rd.f13960b.c();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1399wi
    public final void s0(T6 t6) {
        C1174rd c1174rd = this.f12269l;
        synchronized (c1174rd.f13962d) {
            c1174rd.f13960b.d();
        }
    }

    @Override // B1.InterfaceC0005a
    public final void y() {
        C1174rd c1174rd = this.f12269l;
        synchronized (c1174rd.f13962d) {
            try {
                if (c1174rd.f13967k != -1) {
                    C1131qd c1131qd = new C1131qd(c1174rd);
                    c1174rd.f13959a.getClass();
                    c1131qd.f13833a = SystemClock.elapsedRealtime();
                    c1174rd.f13961c.add(c1131qd);
                    c1174rd.f13965i++;
                    c1174rd.f13960b.b();
                    c1174rd.f13960b.a(c1174rd);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void b() {
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void r() {
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void j(BinderC1130qc binderC1130qc, String str, String str2) {
    }
}
