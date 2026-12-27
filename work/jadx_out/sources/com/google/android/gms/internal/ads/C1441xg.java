package com.google.android.gms.internal.ads;

import B1.InterfaceC0045u0;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.xg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1441xg extends AbstractC1397wg {

    /* renamed from: j, reason: collision with root package name */
    public final Context f15428j;

    /* renamed from: k, reason: collision with root package name */
    public final View f15429k;

    /* renamed from: l, reason: collision with root package name */
    public final C0354Qe f15430l;

    /* renamed from: m, reason: collision with root package name */
    public final Aq f15431m;

    /* renamed from: n, reason: collision with root package name */
    public final Rg f15432n;

    /* renamed from: o, reason: collision with root package name */
    public final Kj f15433o;

    /* renamed from: p, reason: collision with root package name */
    public final Ti f15434p;

    /* renamed from: q, reason: collision with root package name */
    public final InterfaceC1342vC f15435q;

    /* renamed from: r, reason: collision with root package name */
    public final Executor f15436r;

    /* renamed from: s, reason: collision with root package name */
    public B1.Y0 f15437s;

    public C1441xg(Q0.j jVar, Context context, Aq aq, View view, C0354Qe c0354Qe, Rg rg, Kj kj, Ti ti, InterfaceC1342vC interfaceC1342vC, Executor executor) {
        super(jVar);
        this.f15428j = context;
        this.f15429k = view;
        this.f15430l = c0354Qe;
        this.f15431m = aq;
        this.f15432n = rg;
        this.f15433o = kj;
        this.f15434p = ti;
        this.f15435q = interfaceC1342vC;
        this.f15436r = executor;
    }

    @Override // com.google.android.gms.internal.ads.Sg
    public final void a() {
        this.f15436r.execute(new G4(19, this));
        super.a();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1397wg
    public final int b() {
        return ((Bq) this.f10203a.f7933b.f23488l).f7400d;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1397wg
    public final int c() {
        C1161r7 c1161r7 = AbstractC1293u7.Z6;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && this.f10204b.f15953g0) {
            if (!((Boolean) rVar.f444c.a(AbstractC1293u7.a7)).booleanValue()) {
                return 0;
            }
        }
        return ((Bq) this.f10203a.f7933b.f23488l).f7399c;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1397wg
    public final View d() {
        return this.f15429k;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1397wg
    public final InterfaceC0045u0 e() {
        try {
            return this.f15432n.b();
        } catch (Kq unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1397wg
    public final Aq f() {
        B1.Y0 y02 = this.f15437s;
        if (y02 != null) {
            if (y02.f371s) {
                return new Aq(-3, 0, true);
            }
            return new Aq(y02.f367o, y02.f364l, false);
        }
        C1539zq c1539zq = this.f10204b;
        if (c1539zq.f15948c0) {
            for (String str : c1539zq.f15943a) {
                if (str == null || !str.contains("FirstParty")) {
                }
            }
            View view = this.f15429k;
            return new Aq(view.getWidth(), view.getHeight(), false);
        }
        return (Aq) c1539zq.f15974r.get(0);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1397wg
    public final Aq g() {
        return this.f15431m;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1397wg
    public final void h() {
        this.f15434p.f();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1397wg
    public final void i(FrameLayout frameLayout, B1.Y0 y02) {
        C0354Qe c0354Qe;
        if (frameLayout != null && (c0354Qe = this.f15430l) != null) {
            c0354Qe.P0(I2.F.a(y02));
            frameLayout.setMinimumHeight(y02.f365m);
            frameLayout.setMinimumWidth(y02.f368p);
            this.f15437s = y02;
        }
    }
}
