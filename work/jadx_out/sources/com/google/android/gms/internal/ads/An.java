package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.ads.mediation.admob.AdMobAdapter;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class An implements InterfaceC0615en {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7220a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7221b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f7222c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f7223d;
    public final Object e;

    public An(Context context, Executor executor, C0273Df c0273Df, C1495yq c1495yq) {
        this.f7221b = context;
        this.f7222c = c0273Df;
        this.f7223d = executor;
        this.e = c1495yq;
    }

    /* JADX WARN: Type inference failed for: r5v20, types: [com.google.android.gms.internal.ads.no, A1.f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.google.android.gms.internal.ads.Th, com.google.android.gms.internal.ads.x5] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0615en
    public final W2.a a(Eq eq, C1539zq c1539zq) {
        String str;
        C0747hn c0747hn;
        switch (this.f7220a) {
            case 0:
                Uri uri = null;
                try {
                    str = c1539zq.f15982v.getString("tab_url");
                } catch (Exception unused) {
                    str = null;
                }
                if (str != null) {
                    uri = Uri.parse(str);
                }
                return At.Z(Tv.f10353l, new A1.c(this, uri, eq, c1539zq, 4), (Executor) this.f7223d);
            case 1:
                Iterator it = c1539zq.f15978t.iterator();
                while (true) {
                    if (it.hasNext()) {
                        try {
                            c0747hn = ((InterfaceC0703gn) this.f7221b).a((String) it.next(), c1539zq.f15982v);
                        } catch (Kq unused2) {
                        }
                    } else {
                        c0747hn = null;
                    }
                }
                if (c0747hn == null) {
                    return At.N(new Xl(3, "Unable to instantiate mediation adapter class."));
                }
                C0264Cd c0264Cd = new C0264Cd();
                c0747hn.f12394c.A2(new com.bumptech.glide.manager.w(c0747hn, c0264Cd));
                if (c1539zq.f15929M) {
                    Bundle bundle = ((Iq) eq.f7932a.f11062l).f8777d.f358w;
                    Bundle bundle2 = bundle.getBundle(AdMobAdapter.class.getName());
                    if (bundle2 == null) {
                        bundle2 = new Bundle();
                        bundle.putBundle(AdMobAdapter.class.getName(), bundle2);
                    }
                    bundle2.putBoolean("render_test_ad_label", true);
                }
                EnumC1057or enumC1057or = EnumC1057or.f13470z;
                CallableC0969mr callableC0969mr = new CallableC0969mr(0, new androidx.work.impl.constraints.trackers.h(this, eq, c1539zq, c0747hn));
                Tv tv = C1188rr.f14022d;
                List list = Collections.EMPTY_LIST;
                W2.a c6 = ((C0250Ad) ((Wv) this.e)).c(callableC0969mr);
                C1188rr c1188rr = (C1188rr) this.f7223d;
                C0679g6 b2 = c1188rr.b(new C0679g6(c1188rr, enumC1057or, null, tv, list, c6).a(), EnumC1057or.f13445A);
                C1500yv Z5 = At.Z((W2.a) b2.f12242o, new C1347va(c0264Cd, 1), AbstractC0257Bd.f7313f);
                W2.a aVar = (W2.a) b2.f12239l;
                List list2 = (List) b2.f12241n;
                C1188rr c1188rr2 = (C1188rr) b2.f12243p;
                return c1188rr2.b(new C0679g6(c1188rr2, b2.f12240m, (String) b2.f12238k, aVar, list2, Z5).a(), EnumC1057or.f13446B).m(new C0431ad(this, eq, c1539zq, c0747hn, 8)).a();
            default:
                C0264Cd c0264Cd2 = new C0264Cd();
                ?? obj = new Object();
                C0031n c0031n = new C0031n(this, c0264Cd2, eq, c1539zq, obj, 8, false);
                synchronized (obj) {
                    obj.f13299k = c0031n;
                }
                Cq cq = c1539zq.f15976s;
                A7 a7 = new A7(obj, cq.f7560b, cq.f7559a);
                EnumC1057or enumC1057or2 = EnumC1057or.f13447C;
                C0339Ob c0339Ob = new C0339Ob(26, this, a7);
                C1188rr c1188rr3 = (C1188rr) this.f7223d;
                C0679g6 b6 = c1188rr3.b(new C0679g6(c1188rr3, enumC1057or2, null, C1188rr.f14022d, Collections.EMPTY_LIST, ((C0250Ad) ((Wv) this.f7222c)).c(new CallableC0969mr(0, c0339Ob))).a(), EnumC1057or.f13448D);
                return new C0679g6((C1188rr) b6.f12243p, b6.f12240m, (String) b6.f12238k, (W2.a) b6.f12239l, (List) b6.f12241n, At.Z((W2.a) b6.f12242o, new C1347va(c0264Cd2, 1), AbstractC0257Bd.f7313f)).a();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0615en
    public final boolean b(Eq eq, C1539zq c1539zq) {
        String str;
        Cq cq;
        switch (this.f7220a) {
            case 0:
                Context context = (Context) this.f7221b;
                if ((context instanceof Activity) && C7.a(context)) {
                    try {
                        str = c1539zq.f15982v.getString("tab_url");
                    } catch (Exception unused) {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        return true;
                    }
                }
                return false;
            case 1:
                return !c1539zq.f15978t.isEmpty();
            default:
                if (((B7) this.f7221b) != null && (cq = c1539zq.f15976s) != null && cq.f7559a != null) {
                    return true;
                }
                return false;
        }
    }

    public An(C1188rr c1188rr, Wv wv, B7 b7, Cl cl) {
        this.f7223d = c1188rr;
        this.f7222c = wv;
        this.f7221b = b7;
        this.e = cl;
    }

    public An(C1188rr c1188rr, Wv wv, InterfaceC0703gn interfaceC0703gn, InterfaceC0877kn interfaceC0877kn) {
        this.f7223d = c1188rr;
        this.e = wv;
        this.f7222c = interfaceC0877kn;
        this.f7221b = interfaceC0703gn;
    }
}
