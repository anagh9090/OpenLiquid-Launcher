package androidx.work.impl;

import I4.d;
import K0.l;
import Q0.j;
import V0.b;
import android.content.Context;
import com.google.android.gms.ads.internal.util.p;
import g2.e;
import g2.g;
import java.util.HashMap;
import m2.h;
import m3.C1956d;
import s0.C2100b;
import s0.C2107i;
import w0.InterfaceC2175b;

/* loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f6595t = 0;

    /* renamed from: m, reason: collision with root package name */
    public volatile j f6596m;

    /* renamed from: n, reason: collision with root package name */
    public volatile h f6597n;

    /* renamed from: o, reason: collision with root package name */
    public volatile g f6598o;

    /* renamed from: p, reason: collision with root package name */
    public volatile e f6599p;

    /* renamed from: q, reason: collision with root package name */
    public volatile h f6600q;

    /* renamed from: r, reason: collision with root package name */
    public volatile C1956d f6601r;

    /* renamed from: s, reason: collision with root package name */
    public volatile g f6602s;

    @Override // s0.m
    public final C2107i d() {
        return new C2107i(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // s0.m
    public final InterfaceC2175b e(C2100b c2100b) {
        p pVar = new p(c2100b, new l(this), "c103703e120ae8cc73c9248622f3cd1e", "49f946663a8deb7054212b8adda248c6");
        Context context = c2100b.f23912a;
        d.e(context, "context");
        return c2100b.f23914c.j(new b(context, c2100b.f23913b, pVar, false));
    }

    @Override // androidx.work.impl.WorkDatabase
    public final h o() {
        h hVar;
        if (this.f6597n != null) {
            return this.f6597n;
        }
        synchronized (this) {
            try {
                if (this.f6597n == null) {
                    this.f6597n = new h(this, 6);
                }
                hVar = this.f6597n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final g p() {
        g gVar;
        if (this.f6602s != null) {
            return this.f6602s;
        }
        synchronized (this) {
            try {
                if (this.f6602s == null) {
                    this.f6602s = new g(this, 5);
                }
                gVar = this.f6602s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final e q() {
        e eVar;
        if (this.f6599p != null) {
            return this.f6599p;
        }
        synchronized (this) {
            try {
                if (this.f6599p == null) {
                    this.f6599p = new e(this);
                }
                eVar = this.f6599p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final h r() {
        h hVar;
        if (this.f6600q != null) {
            return this.f6600q;
        }
        synchronized (this) {
            try {
                if (this.f6600q == null) {
                    this.f6600q = new h(this, 7);
                }
                hVar = this.f6600q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final C1956d s() {
        C1956d c1956d;
        if (this.f6601r != null) {
            return this.f6601r;
        }
        synchronized (this) {
            try {
                if (this.f6601r == null) {
                    this.f6601r = new C1956d(this);
                }
                c1956d = this.f6601r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1956d;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final j t() {
        j jVar;
        if (this.f6596m != null) {
            return this.f6596m;
        }
        synchronized (this) {
            try {
                if (this.f6596m == null) {
                    this.f6596m = new j(this);
                }
                jVar = this.f6596m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final g u() {
        g gVar;
        if (this.f6598o != null) {
            return this.f6598o;
        }
        synchronized (this) {
            try {
                if (this.f6598o == null) {
                    this.f6598o = new g(this, 6);
                }
                gVar = this.f6598o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }
}
