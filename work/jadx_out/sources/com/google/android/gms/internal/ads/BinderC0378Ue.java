package com.google.android.gms.internal.ads;

import B1.AbstractBinderC0043t0;
import B1.C0047v0;
import android.os.RemoteException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import r.C2044j;

/* renamed from: com.google.android.gms.internal.ads.Ue, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0378Ue extends AbstractBinderC0043t0 {

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC0306Ie f10440k;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f10442m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f10443n;

    /* renamed from: o, reason: collision with root package name */
    public int f10444o;

    /* renamed from: p, reason: collision with root package name */
    public C0047v0 f10445p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f10446q;

    /* renamed from: s, reason: collision with root package name */
    public float f10448s;

    /* renamed from: t, reason: collision with root package name */
    public float f10449t;

    /* renamed from: u, reason: collision with root package name */
    public float f10450u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f10451v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f10452w;

    /* renamed from: x, reason: collision with root package name */
    public Q8 f10453x;

    /* renamed from: l, reason: collision with root package name */
    public final Object f10441l = new Object();

    /* renamed from: r, reason: collision with root package name */
    public boolean f10447r = true;

    public BinderC0378Ue(InterfaceC0306Ie interfaceC0306Ie, float f6, boolean z5, boolean z6) {
        this.f10440k = interfaceC0306Ie;
        this.f10448s = f6;
        this.f10442m = z5;
        this.f10443n = z6;
    }

    public final void H3(float f6, float f7, int i6, boolean z5, float f8) {
        boolean z6;
        boolean z7;
        int i7;
        synchronized (this.f10441l) {
            try {
                z6 = true;
                if (f7 == this.f10448s && f8 == this.f10450u) {
                    z6 = false;
                }
                this.f10448s = f7;
                if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Mb)).booleanValue()) {
                    this.f10449t = f6;
                }
                z7 = this.f10447r;
                this.f10447r = z5;
                i7 = this.f10444o;
                this.f10444o = i6;
                float f9 = this.f10450u;
                this.f10450u = f8;
                if (Math.abs(f8 - f9) > 1.0E-4f) {
                    this.f10440k.L().invalidate();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            try {
                Q8 q8 = this.f10453x;
                if (q8 != null) {
                    q8.s2(q8.Q(), 2);
                }
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            }
        }
        AbstractC0257Bd.e.execute(new RunnableC0372Te(this, i7, i6, z7, z5));
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.Map, r.j] */
    public final void I3(B1.S0 s02) {
        String str;
        String str2;
        String str3;
        Object obj = this.f10441l;
        boolean z5 = s02.f330k;
        boolean z6 = s02.f331l;
        boolean z7 = s02.f332m;
        synchronized (obj) {
            this.f10451v = z6;
            this.f10452w = z7;
        }
        if (true != z5) {
            str = "0";
        } else {
            str = "1";
        }
        if (true != z6) {
            str2 = "0";
        } else {
            str2 = "1";
        }
        if (true != z7) {
            str3 = "0";
        } else {
            str3 = "1";
        }
        ?? c2044j = new C2044j(3);
        c2044j.put("muteStart", str);
        c2044j.put("customControlsRequested", str2);
        c2044j.put("clickToExpandRequested", str3);
        J3("initialState", Collections.unmodifiableMap(c2044j));
    }

    public final void J3(String str, Map map) {
        HashMap hashMap;
        if (map == null) {
            hashMap = new HashMap();
        } else {
            hashMap = new HashMap(map);
        }
        hashMap.put("action", str);
        AbstractC0257Bd.e.execute(new Rv(17, this, hashMap));
    }

    @Override // B1.InterfaceC0045u0
    public final void V(boolean z5) {
        String str;
        if (true != z5) {
            str = "unmute";
        } else {
            str = "mute";
        }
        J3(str, null);
    }

    @Override // B1.InterfaceC0045u0
    public final float a() {
        float f6;
        synchronized (this.f10441l) {
            f6 = this.f10450u;
        }
        return f6;
    }

    @Override // B1.InterfaceC0045u0
    public final float c() {
        float f6;
        synchronized (this.f10441l) {
            f6 = this.f10449t;
        }
        return f6;
    }

    @Override // B1.InterfaceC0045u0
    public final C0047v0 d() {
        C0047v0 c0047v0;
        synchronized (this.f10441l) {
            c0047v0 = this.f10445p;
        }
        return c0047v0;
    }

    @Override // B1.InterfaceC0045u0
    public final int g() {
        int i6;
        synchronized (this.f10441l) {
            i6 = this.f10444o;
        }
        return i6;
    }

    @Override // B1.InterfaceC0045u0
    public final float h() {
        float f6;
        synchronized (this.f10441l) {
            f6 = this.f10448s;
        }
        return f6;
    }

    @Override // B1.InterfaceC0045u0
    public final void k() {
        J3("pause", null);
    }

    @Override // B1.InterfaceC0045u0
    public final void l() {
        J3("play", null);
    }

    @Override // B1.InterfaceC0045u0
    public final void m() {
        J3("stop", null);
    }

    @Override // B1.InterfaceC0045u0
    public final boolean n() {
        boolean z5;
        Object obj = this.f10441l;
        boolean p5 = p();
        synchronized (obj) {
            z5 = false;
            if (!p5) {
                try {
                    if (this.f10452w && this.f10443n) {
                        z5 = true;
                    }
                } finally {
                }
            }
        }
        return z5;
    }

    @Override // B1.InterfaceC0045u0
    public final boolean p() {
        boolean z5;
        synchronized (this.f10441l) {
            try {
                z5 = false;
                if (this.f10442m && this.f10451v) {
                    z5 = true;
                }
            } finally {
            }
        }
        return z5;
    }

    @Override // B1.InterfaceC0045u0
    public final void r3(C0047v0 c0047v0) {
        synchronized (this.f10441l) {
            this.f10445p = c0047v0;
        }
    }

    public final void t() {
        boolean z5;
        int i6;
        int i7;
        synchronized (this.f10441l) {
            z5 = this.f10447r;
            i6 = this.f10444o;
            i7 = 3;
            this.f10444o = 3;
        }
        AbstractC0257Bd.e.execute(new RunnableC0372Te(this, i6, i7, z5, z5));
    }

    @Override // B1.InterfaceC0045u0
    public final boolean u() {
        boolean z5;
        synchronized (this.f10441l) {
            z5 = this.f10447r;
        }
        return z5;
    }
}
