package com.google.android.gms.internal.ads;

import B1.InterfaceC0024j0;
import a2.C0162a;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.C0240i;
import d2.InterfaceC1722a;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.Kf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0319Kf extends B1.Z {

    /* renamed from: k, reason: collision with root package name */
    public final Context f9067k;

    /* renamed from: l, reason: collision with root package name */
    public final E1.a f9068l;

    /* renamed from: m, reason: collision with root package name */
    public final Yk f9069m;

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC0703gn f9070n;

    /* renamed from: o, reason: collision with root package name */
    public final C1185ro f9071o;

    /* renamed from: p, reason: collision with root package name */
    public final El f9072p;

    /* renamed from: q, reason: collision with root package name */
    public final C0562dd f9073q;

    /* renamed from: r, reason: collision with root package name */
    public final C0439al f9074r;

    /* renamed from: s, reason: collision with root package name */
    public final Pl f9075s;

    /* renamed from: t, reason: collision with root package name */
    public final C0533cs f9076t;

    /* renamed from: u, reason: collision with root package name */
    public final RunnableC1540zr f9077u;

    /* renamed from: v, reason: collision with root package name */
    public final Qq f9078v;

    /* renamed from: w, reason: collision with root package name */
    public final C1047oh f9079w;

    /* renamed from: x, reason: collision with root package name */
    public final C0875kl f9080x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f9081y = false;

    /* renamed from: z, reason: collision with root package name */
    public final Long f9082z;

    public BinderC0319Kf(Context context, E1.a aVar, Yk yk, InterfaceC0703gn interfaceC0703gn, C1185ro c1185ro, El el, C0562dd c0562dd, C0439al c0439al, Pl pl, C0533cs c0533cs, RunnableC1540zr runnableC1540zr, Qq qq, C1047oh c1047oh, C0875kl c0875kl) {
        this.f9067k = context;
        this.f9068l = aVar;
        this.f9069m = yk;
        this.f9070n = interfaceC0703gn;
        this.f9071o = c1185ro;
        this.f9072p = el;
        this.f9073q = c0562dd;
        this.f9074r = c0439al;
        this.f9075s = pl;
        this.f9076t = c0533cs;
        this.f9077u = runnableC1540zr;
        this.f9078v = qq;
        this.f9079w = c1047oh;
        this.f9080x = c0875kl;
        A1.r.f67A.f75j.getClass();
        this.f9082z = Long.valueOf(SystemClock.elapsedRealtime());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    @Override // B1.InterfaceC0006a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0(InterfaceC1722a interfaceC1722a, String str) {
        String E5;
        String str2;
        RunnableC0313Jf runnableC0313Jf;
        Context context = this.f9067k;
        AbstractC1293u7.a(context);
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14459I3)).booleanValue()) {
            try {
                com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                E5 = com.google.android.gms.ads.internal.util.J.E(context);
            } catch (RemoteException | RuntimeException e) {
                A1.r.f67A.g.i("NonagonMobileAdsSettingManager_AppId", e);
            }
            boolean z5 = true;
            if (true != TextUtils.isEmpty(E5)) {
                str2 = str;
            } else {
                str2 = E5;
            }
            if (TextUtils.isEmpty(str2)) {
                C1161r7 c1161r7 = AbstractC1293u7.f14425C3;
                B1.r rVar = B1.r.f441d;
                boolean booleanValue = ((Boolean) rVar.f444c.a(c1161r7)).booleanValue();
                C1161r7 c1161r72 = AbstractC1293u7.f14450H0;
                SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
                boolean booleanValue2 = booleanValue | ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue();
                if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue()) {
                    runnableC0313Jf = new RunnableC0313Jf(this, (Runnable) d2.b.U2(interfaceC1722a), 0);
                } else {
                    runnableC0313Jf = null;
                    z5 = booleanValue2;
                }
                if (z5) {
                    A1.r.f67A.f76k.u(this.f9067k, this.f9068l, true, null, str2, null, runnableC0313Jf, this.f9077u, this.f9080x, this.f9082z);
                    return;
                }
                return;
            }
            return;
        }
        E5 = "";
        boolean z52 = true;
        if (true != TextUtils.isEmpty(E5)) {
        }
        if (TextUtils.isEmpty(str2)) {
        }
    }

    @Override // B1.InterfaceC0006a0
    public final void H0(String str) {
        this.f9071o.d(str);
    }

    @Override // B1.InterfaceC0006a0
    public final void V(boolean z5) {
        try {
            C0534ct g = C0534ct.g(this.f9067k);
            g.f11263f.c(Boolean.valueOf(z5), "paidv2_publisher_option");
            if (!z5) {
                g.h();
            }
        } catch (IOException e) {
            throw new RemoteException(e.getMessage());
        }
    }

    @Override // B1.InterfaceC0006a0
    public final synchronized void W1(String str) {
        AbstractC1293u7.a(this.f9067k);
        if (!TextUtils.isEmpty(str)) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14425C3)).booleanValue()) {
                A1.r.f67A.f76k.u(this.f9067k, this.f9068l, true, null, str, null, null, this.f9077u, null, null);
            }
        }
    }

    @Override // B1.InterfaceC0006a0
    public final synchronized float a() {
        return A1.r.f67A.f73h.a();
    }

    @Override // B1.InterfaceC0006a0
    public final String c() {
        return this.f9068l.f1050k;
    }

    @Override // B1.InterfaceC0006a0
    public final void d() {
        this.f9072p.f7922q = false;
    }

    @Override // B1.InterfaceC0006a0
    public final List h() {
        return this.f9072p.a();
    }

    @Override // B1.InterfaceC0006a0
    public final void i2(InterfaceC1722a interfaceC1722a, String str) {
        if (interfaceC1722a == null) {
            E1.k.e("Wrapped context is null. Failed to open debug menu.");
            return;
        }
        Context context = (Context) d2.b.U2(interfaceC1722a);
        if (context == null) {
            E1.k.e("Context is null. Failed to open debug menu.");
            return;
        }
        C0240i c0240i = new C0240i(context);
        c0240i.f7033d = str;
        c0240i.e = this.f9068l.f1050k;
        c0240i.b();
    }

    @Override // B1.InterfaceC0006a0
    public final synchronized void k() {
        if (this.f9081y) {
            E1.k.h("Mobile ads is initialized already.");
            return;
        }
        AbstractC1293u7.a(this.f9067k);
        Context context = this.f9067k;
        E1.a aVar = this.f9068l;
        A1.r rVar = A1.r.f67A;
        rVar.g.g(context, aVar);
        this.f9079w.c();
        rVar.f74i.v(this.f9067k);
        this.f9081y = true;
        this.f9072p.b();
        C1185ro c1185ro = this.f9071o;
        c1185ro.getClass();
        com.google.android.gms.ads.internal.util.H d6 = rVar.g.d();
        d6.f6972c.add(new RunnableC1142qo(c1185ro, 1));
        c1185ro.f14013f.execute(new RunnableC1142qo(c1185ro, 0));
        C1161r7 c1161r7 = AbstractC1293u7.f14437E3;
        B1.r rVar2 = B1.r.f441d;
        if (((Boolean) rVar2.f444c.a(c1161r7)).booleanValue()) {
            C0439al c0439al = this.f9074r;
            c0439al.getClass();
            com.google.android.gms.ads.internal.util.H d7 = rVar.g.d();
            d7.f6972c.add(new Zk(c0439al, 0));
            c0439al.f11352c.execute(new Zk(c0439al, 1));
        }
        this.f9075s.c();
        if (((Boolean) rVar2.f444c.a(AbstractC1293u7.n8)).booleanValue()) {
            final int i6 = 0;
            AbstractC0257Bd.f7309a.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.If

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ BinderC0319Kf f8737l;

                {
                    this.f8737l = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    AbstractC1379w5 abstractC1379w5;
                    switch (i6) {
                        case 0:
                            BinderC0319Kf binderC0319Kf = this.f8737l;
                            binderC0319Kf.getClass();
                            A1.r rVar3 = A1.r.f67A;
                            if (rVar3.g.d().q()) {
                                com.google.android.gms.ads.internal.util.H d8 = rVar3.g.d();
                                d8.s();
                                synchronized (d8.f6970a) {
                                    str = d8.f6993z;
                                }
                                if (!rVar3.f78m.i(binderC0319Kf.f9067k, str, binderC0319Kf.f9068l.f1050k)) {
                                    rVar3.g.d().b(false);
                                    rVar3.g.d().a("");
                                    return;
                                }
                                return;
                            }
                            return;
                        case 1:
                            AbstractC0821jb.k(this.f8737l.f9067k, true);
                            return;
                        default:
                            BinderC0319Kf binderC0319Kf2 = this.f8737l;
                            binderC0319Kf2.getClass();
                            AbstractBinderC1423x5 abstractBinderC1423x5 = new AbstractBinderC1423x5("com.google.android.gms.ads.internal.report.IDynamiteErrorEventListener");
                            C0533cs c0533cs = binderC0319Kf2.f9076t;
                            c0533cs.getClass();
                            try {
                                try {
                                    IBinder b2 = E1.k.b(c0533cs.f11667l).b("com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy");
                                    if (b2 == null) {
                                        abstractC1379w5 = null;
                                    } else {
                                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
                                        if (queryLocalInterface instanceof C0899l8) {
                                            abstractC1379w5 = (C0899l8) queryLocalInterface;
                                        } else {
                                            abstractC1379w5 = new AbstractC1379w5(b2, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy", 0);
                                        }
                                    }
                                    Parcel Q5 = abstractC1379w5.Q();
                                    AbstractC1467y5.e(Q5, abstractBinderC1423x5);
                                    abstractC1379w5.s2(Q5, 1);
                                    return;
                                } catch (Exception e) {
                                    throw new Exception(e);
                                }
                            } catch (E1.l e4) {
                                E1.k.h("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e4.getMessage())));
                                return;
                            } catch (RemoteException e6) {
                                E1.k.h("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e6.getMessage())));
                                return;
                            }
                    }
                }
            });
        }
        if (((Boolean) rVar2.f444c.a(AbstractC1293u7.V9)).booleanValue()) {
            final int i7 = 2;
            AbstractC0257Bd.f7309a.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.If

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ BinderC0319Kf f8737l;

                {
                    this.f8737l = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    AbstractC1379w5 abstractC1379w5;
                    switch (i7) {
                        case 0:
                            BinderC0319Kf binderC0319Kf = this.f8737l;
                            binderC0319Kf.getClass();
                            A1.r rVar3 = A1.r.f67A;
                            if (rVar3.g.d().q()) {
                                com.google.android.gms.ads.internal.util.H d8 = rVar3.g.d();
                                d8.s();
                                synchronized (d8.f6970a) {
                                    str = d8.f6993z;
                                }
                                if (!rVar3.f78m.i(binderC0319Kf.f9067k, str, binderC0319Kf.f9068l.f1050k)) {
                                    rVar3.g.d().b(false);
                                    rVar3.g.d().a("");
                                    return;
                                }
                                return;
                            }
                            return;
                        case 1:
                            AbstractC0821jb.k(this.f8737l.f9067k, true);
                            return;
                        default:
                            BinderC0319Kf binderC0319Kf2 = this.f8737l;
                            binderC0319Kf2.getClass();
                            AbstractBinderC1423x5 abstractBinderC1423x5 = new AbstractBinderC1423x5("com.google.android.gms.ads.internal.report.IDynamiteErrorEventListener");
                            C0533cs c0533cs = binderC0319Kf2.f9076t;
                            c0533cs.getClass();
                            try {
                                try {
                                    IBinder b2 = E1.k.b(c0533cs.f11667l).b("com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy");
                                    if (b2 == null) {
                                        abstractC1379w5 = null;
                                    } else {
                                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
                                        if (queryLocalInterface instanceof C0899l8) {
                                            abstractC1379w5 = (C0899l8) queryLocalInterface;
                                        } else {
                                            abstractC1379w5 = new AbstractC1379w5(b2, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy", 0);
                                        }
                                    }
                                    Parcel Q5 = abstractC1379w5.Q();
                                    AbstractC1467y5.e(Q5, abstractBinderC1423x5);
                                    abstractC1379w5.s2(Q5, 1);
                                    return;
                                } catch (Exception e) {
                                    throw new Exception(e);
                                }
                            } catch (E1.l e4) {
                                E1.k.h("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e4.getMessage())));
                                return;
                            } catch (RemoteException e6) {
                                E1.k.h("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e6.getMessage())));
                                return;
                            }
                    }
                }
            });
        }
        if (((Boolean) rVar2.f444c.a(AbstractC1293u7.f14413A2)).booleanValue()) {
            final int i8 = 1;
            AbstractC0257Bd.f7309a.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.If

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ BinderC0319Kf f8737l;

                {
                    this.f8737l = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    AbstractC1379w5 abstractC1379w5;
                    switch (i8) {
                        case 0:
                            BinderC0319Kf binderC0319Kf = this.f8737l;
                            binderC0319Kf.getClass();
                            A1.r rVar3 = A1.r.f67A;
                            if (rVar3.g.d().q()) {
                                com.google.android.gms.ads.internal.util.H d8 = rVar3.g.d();
                                d8.s();
                                synchronized (d8.f6970a) {
                                    str = d8.f6993z;
                                }
                                if (!rVar3.f78m.i(binderC0319Kf.f9067k, str, binderC0319Kf.f9068l.f1050k)) {
                                    rVar3.g.d().b(false);
                                    rVar3.g.d().a("");
                                    return;
                                }
                                return;
                            }
                            return;
                        case 1:
                            AbstractC0821jb.k(this.f8737l.f9067k, true);
                            return;
                        default:
                            BinderC0319Kf binderC0319Kf2 = this.f8737l;
                            binderC0319Kf2.getClass();
                            AbstractBinderC1423x5 abstractBinderC1423x5 = new AbstractBinderC1423x5("com.google.android.gms.ads.internal.report.IDynamiteErrorEventListener");
                            C0533cs c0533cs = binderC0319Kf2.f9076t;
                            c0533cs.getClass();
                            try {
                                try {
                                    IBinder b2 = E1.k.b(c0533cs.f11667l).b("com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy");
                                    if (b2 == null) {
                                        abstractC1379w5 = null;
                                    } else {
                                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
                                        if (queryLocalInterface instanceof C0899l8) {
                                            abstractC1379w5 = (C0899l8) queryLocalInterface;
                                        } else {
                                            abstractC1379w5 = new AbstractC1379w5(b2, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy", 0);
                                        }
                                    }
                                    Parcel Q5 = abstractC1379w5.Q();
                                    AbstractC1467y5.e(Q5, abstractBinderC1423x5);
                                    abstractC1379w5.s2(Q5, 1);
                                    return;
                                } catch (Exception e) {
                                    throw new Exception(e);
                                }
                            } catch (E1.l e4) {
                                E1.k.h("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e4.getMessage())));
                                return;
                            } catch (RemoteException e6) {
                                E1.k.h("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e6.getMessage())));
                                return;
                            }
                    }
                }
            });
        }
    }

    @Override // B1.InterfaceC0006a0
    public final void k0(B1.Q0 q02) {
        C0562dd c0562dd = this.f9073q;
        Context context = this.f9067k;
        c0562dd.getClass();
        C0431ad f6 = C0431ad.f(context);
        C0394Xc c0394Xc = (C0394Xc) ((C1430xC) f6.f11334n).e();
        ((C0162a) f6.f11332l).getClass();
        c0394Xc.a(-1, System.currentTimeMillis());
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14601h0)).booleanValue() && c0562dd.g(context) && C0562dd.h(context)) {
            synchronized (c0562dd.f11845i) {
            }
        }
    }

    @Override // B1.InterfaceC0006a0
    public final void o3(InterfaceC0024j0 interfaceC0024j0) {
        this.f9075s.d(interfaceC0024j0, Ol.f9635l);
    }

    @Override // B1.InterfaceC0006a0
    public final synchronized void s0(float f6) {
        A1.r.f67A.f73h.c(f6);
    }

    @Override // B1.InterfaceC0006a0
    public final void v0(String str) {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.y8)).booleanValue()) {
            A1.r.f67A.g.g = str;
        }
    }

    @Override // B1.InterfaceC0006a0
    public final synchronized boolean x() {
        return A1.r.f67A.f73h.d();
    }

    @Override // B1.InterfaceC0006a0
    public final synchronized void x3(boolean z5) {
        A1.r.f67A.f73h.b(z5);
    }

    @Override // B1.InterfaceC0006a0
    public final void y2(InterfaceC0247Aa interfaceC0247Aa) {
        this.f9078v.H(interfaceC0247Aa);
    }

    @Override // B1.InterfaceC0006a0
    public final void y3(J9 j9) {
        El el = this.f9072p;
        el.getClass();
        el.e.f7474k.a(new Rv(27, el, j9), el.f7915j);
    }
}
