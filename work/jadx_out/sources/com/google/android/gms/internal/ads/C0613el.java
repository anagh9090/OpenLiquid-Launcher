package com.google.android.gms.internal.ads;

import B1.InterfaceC0005a;
import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.google.android.gms.internal.ads.el, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0613el implements InterfaceC1136qi, InterfaceC0005a, Oh, Ih {

    /* renamed from: k, reason: collision with root package name */
    public final Context f12040k;

    /* renamed from: l, reason: collision with root package name */
    public final Nq f12041l;

    /* renamed from: m, reason: collision with root package name */
    public final C0875kl f12042m;

    /* renamed from: n, reason: collision with root package name */
    public final Eq f12043n;

    /* renamed from: o, reason: collision with root package name */
    public final C1539zq f12044o;

    /* renamed from: p, reason: collision with root package name */
    public final Qm f12045p;

    /* renamed from: q, reason: collision with root package name */
    public final String f12046q;

    /* renamed from: r, reason: collision with root package name */
    public Boolean f12047r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f12048s = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.g6)).booleanValue();

    public C0613el(Context context, Nq nq, C0875kl c0875kl, Eq eq, C1539zq c1539zq, Qm qm, String str) {
        this.f12040k = context;
        this.f12041l = nq;
        this.f12042m = c0875kl;
        this.f12043n = eq;
        this.f12044o = c1539zq;
        this.f12045p = qm;
        this.f12046q = str;
    }

    public final C1049oj a(String str) {
        String str2;
        C1049oj a6 = this.f12042m.a();
        Eq eq = this.f12043n;
        a6.p("gqi", ((Bq) eq.f7933b.f23488l).f7398b);
        C1539zq c1539zq = this.f12044o;
        a6.p("aai", c1539zq.f15984w);
        a6.p("request_id", c1539zq.f15967n0);
        a6.p("ad_format", C1539zq.a(c1539zq.f15945b));
        a6.p("action", str);
        a6.p("ad_format", this.f12046q.toUpperCase(Locale.ROOT));
        List list = c1539zq.f15978t;
        boolean z5 = false;
        if (!list.isEmpty()) {
            a6.p("ancn", (String) list.get(0));
        }
        if (c1539zq.f15957i0) {
            A1.r rVar = A1.r.f67A;
            if (true != rVar.g.a(this.f12040k)) {
                str2 = "offline";
            } else {
                str2 = "online";
            }
            a6.p("device_connectivity", str2);
            rVar.f75j.getClass();
            a6.p("event_timestamp", String.valueOf(System.currentTimeMillis()));
            a6.p("offline_ad", "1");
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.o6)).booleanValue()) {
            Yi yi = eq.f7932a;
            if (com.bumptech.glide.d.p0((Iq) yi.f11062l) != 1) {
                z5 = true;
            }
            a6.p("scar", String.valueOf(z5));
            if (z5) {
                B1.V0 v02 = ((Iq) yi.f11062l).f8777d;
                a6.p("ragent", v02.f361z);
                a6.p("rtype", com.bumptech.glide.d.m0(com.bumptech.glide.d.n0(v02)));
            }
        }
        return a6;
    }

    @Override // com.google.android.gms.internal.ads.Ih
    public final void b() {
        if (!this.f12048s) {
            return;
        }
        C1049oj a6 = a("ifts");
        a6.p("reason", "blocked");
        a6.q();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1136qi
    public final void d() {
        if (!f()) {
            return;
        }
        a("adapter_shown").q();
    }

    public final void e(C1049oj c1049oj) {
        if (this.f12044o.f15957i0) {
            C1007nl c1007nl = ((C0875kl) c1049oj.f13420m).f12833a;
            String a6 = c1007nl.f13293f.a((ConcurrentHashMap) c1049oj.f13419l);
            A1.r.f67A.f75j.getClass();
            P3.h hVar = new P3.h(System.currentTimeMillis(), ((Bq) this.f12043n.f7933b.f23488l).f7398b, a6, 2);
            Qm qm = this.f12045p;
            qm.getClass();
            qm.c(new C0339Ob(24, qm, hVar));
            return;
        }
        c1049oj.q();
    }

    public final boolean f() {
        String str;
        if (this.f12047r == null) {
            synchronized (this) {
                if (this.f12047r == null) {
                    String str2 = (String) B1.r.f441d.f444c.a(AbstractC1293u7.j1);
                    com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                    try {
                        str = com.google.android.gms.ads.internal.util.J.E(this.f12040k);
                    } catch (RemoteException unused) {
                        str = null;
                    }
                    boolean z5 = false;
                    if (str2 != null && str != null) {
                        try {
                            z5 = Pattern.matches(str2, str);
                        } catch (RuntimeException e) {
                            A1.r.f67A.g.i("CsiActionsListener.isPatternMatched", e);
                        }
                    }
                    this.f12047r = Boolean.valueOf(z5);
                }
            }
        }
        return this.f12047r.booleanValue();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1136qi
    public final void i() {
        if (!f()) {
            return;
        }
        a("adapter_impression").q();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    @Override // com.google.android.gms.internal.ads.Ih
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(B1.A0 a02) {
        String str;
        B1.A0 a03;
        if (!this.f12048s) {
            return;
        }
        C1049oj a6 = a("ifts");
        a6.p("reason", "adapter");
        int i6 = a02.f289k;
        if (a02.f291m.equals("com.google.android.gms.ads") && (a03 = a02.f292n) != null && !a03.f291m.equals("com.google.android.gms.ads")) {
            a02 = a02.f292n;
            i6 = a02.f289k;
        }
        String str2 = a02.f290l;
        if (i6 >= 0) {
            a6.p("arec", String.valueOf(i6));
        }
        Pattern pattern = this.f12041l.f9502a;
        if (pattern != null && str2 != null) {
            Matcher matcher = pattern.matcher(str2);
            if (matcher.find()) {
                str = matcher.group();
                if (str != null) {
                    a6.p("areec", str);
                }
                a6.q();
            }
        }
        str = null;
        if (str != null) {
        }
        a6.q();
    }

    @Override // com.google.android.gms.internal.ads.Ih
    public final void q0(C0743hj c0743hj) {
        if (!this.f12048s) {
            return;
        }
        C1049oj a6 = a("ifts");
        a6.p("reason", "exception");
        if (!TextUtils.isEmpty(c0743hj.getMessage())) {
            a6.p("msg", c0743hj.getMessage());
        }
        a6.q();
    }

    @Override // com.google.android.gms.internal.ads.Oh
    public final void s() {
        if (!f() && !this.f12044o.f15957i0) {
            return;
        }
        e(a("impression"));
    }

    @Override // B1.InterfaceC0005a
    public final void y() {
        if (!this.f12044o.f15957i0) {
            return;
        }
        e(a("click"));
    }
}
