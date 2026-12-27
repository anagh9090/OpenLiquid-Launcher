package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class Xn implements Gv {

    /* renamed from: a, reason: collision with root package name */
    public final C1188rr f10952a;

    /* renamed from: b, reason: collision with root package name */
    public final Gh f10953b;

    /* renamed from: c, reason: collision with root package name */
    public final Mr f10954c;

    /* renamed from: d, reason: collision with root package name */
    public final Nr f10955d;
    public final Wv e;

    /* renamed from: f, reason: collision with root package name */
    public final ScheduledExecutorService f10956f;
    public final Ug g;

    /* renamed from: h, reason: collision with root package name */
    public final Tn f10957h;

    /* renamed from: i, reason: collision with root package name */
    public final C0833jn f10958i;

    /* renamed from: j, reason: collision with root package name */
    public final Context f10959j;

    /* renamed from: k, reason: collision with root package name */
    public final RunnableC1496yr f10960k;

    /* renamed from: l, reason: collision with root package name */
    public final Q0.j f10961l;

    /* renamed from: m, reason: collision with root package name */
    public final C0788il f10962m;

    public Xn(Context context, C1188rr c1188rr, Tn tn, Gh gh, Mr mr, Nr nr, Ug ug, Wv wv, ScheduledExecutorService scheduledExecutorService, C0833jn c0833jn, RunnableC1496yr runnableC1496yr, Q0.j jVar, C0788il c0788il) {
        this.f10959j = context;
        this.f10952a = c1188rr;
        this.f10957h = tn;
        this.f10953b = gh;
        this.f10954c = mr;
        this.f10955d = nr;
        this.g = ug;
        this.e = wv;
        this.f10956f = scheduledExecutorService;
        this.f10958i = c0833jn;
        this.f10960k = runnableC1496yr;
        this.f10961l = jVar;
        this.f10962m = c0788il;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        if (((java.lang.Boolean) r1.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14510R4)).booleanValue() == false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(Eq eq) {
        String str;
        Gw gw;
        C1161r7 c1161r7 = AbstractC1293u7.f14516S4;
        B1.r rVar = B1.r.f441d;
        String str2 = "No fill.";
        if (true == ((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            str = "No fill.";
        } else {
            str = "No ad config.";
        }
        int i6 = ((Bq) eq.f7933b.f23488l).f7401f;
        if (i6 != 0) {
            if (i6 >= 200 && i6 < 300) {
            } else if (i6 >= 300 && i6 < 400) {
                str2 = "No location header to follow redirect or too many redirects.";
            } else {
                str2 = Up.j(i6, "Received error HTTP response code: ");
            }
            gw = ((Bq) eq.f7933b.f23488l).f7404j;
            if (gw == null) {
                return gw.f8498l;
            }
            return str2;
        }
        str2 = str;
        gw = ((Bq) eq.f7933b.f23488l).f7404j;
        if (gw == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x014c  */
    @Override // com.google.android.gms.internal.ads.Gv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final W2.a k(Object obj) {
        int i6;
        C0910lc c0910lc;
        Bundle bundle;
        Eq eq = (Eq) obj;
        C1161r7 c1161r7 = AbstractC1293u7.f14513S1;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && (c0910lc = (C0910lc) eq.f7933b.f23490n) != null && (bundle = c0910lc.f12942w) != null) {
            this.f10962m.f12536c.putAll(bundle);
        }
        String a6 = a(eq);
        this.f10958i.f12709d = (Bq) eq.f7933b.f23488l;
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.v7)).booleanValue() && (i6 = ((Bq) eq.f7933b.f23488l).f7401f) != 0 && (i6 < 200 || i6 >= 300)) {
            return At.N(new Xl(3, a6));
        }
        Bq bq = (Bq) eq.f7933b.f23488l;
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14610i3)).booleanValue()) {
            String str = bq.f7411q;
            if (!TextUtils.isEmpty(str)) {
                C0833jn c0833jn = this.f10958i;
                List list = (List) eq.f7933b.f23487k;
                synchronized (c0833jn) {
                    if (c0833jn.f12707b.containsKey(str)) {
                        int indexOf = c0833jn.f12706a.indexOf((B1.a1) c0833jn.f12707b.get(str));
                        try {
                            c0833jn.f12706a.remove(indexOf);
                        } catch (IndexOutOfBoundsException e) {
                            A1.r.f67A.g.i("AdapterResponseInfoCollector.replaceAdapterResponseInfoEntry", e);
                        }
                        c0833jn.f12707b.remove(str);
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            c0833jn.c((C1539zq) it.next(), indexOf);
                            indexOf++;
                        }
                    }
                }
                this.f10953b.f1(new C0652fg(eq, this.f10955d, this.f10954c), this.e);
                if (((Bq) eq.f7933b.f23488l).f7412r <= 1) {
                    return this.f10961l.m(eq);
                }
                C0925lr a7 = new C0679g6(this.f10952a, EnumC1057or.f13468x, null, C1188rr.f14022d, Collections.EMPTY_LIST, At.N(new Xl(3, a(eq)))).a();
                this.f10957h.f();
                int i7 = 0;
                for (C1539zq c1539zq : (List) eq.f7933b.f23487k) {
                    Iterator it2 = c1539zq.f15943a.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        String str2 = (String) it2.next();
                        InterfaceC0615en a8 = this.g.a(c1539zq.f15945b, str2);
                        if (a8 != null && a8.b(eq, c1539zq)) {
                            C0679g6 b2 = this.f10952a.b(a7, EnumC1057or.f13469y);
                            C1188rr c1188rr = (C1188rr) b2.f12243p;
                            a7 = new C0679g6(c1188rr, b2.f12240m, "render-config-" + i7 + "-" + str2, (W2.a) b2.f12239l, (List) b2.f12241n, At.L((W2.a) b2.f12242o, Throwable.class, new A1.c(this, c1539zq, eq, a8, 5), c1188rr.f14023a)).a();
                            break;
                        }
                    }
                    i7++;
                }
                Tn tn = this.f10957h;
                Objects.requireNonNull(tn);
                a7.a(new RunnableC0746hm(3, tn), this.e);
                return a7;
            }
        }
        for (C1539zq c1539zq2 : (List) eq.f7933b.f23487k) {
            C0833jn c0833jn2 = this.f10958i;
            c0833jn2.c(c1539zq2, c0833jn2.f12706a.size());
            Iterator it3 = c1539zq2.f15943a.iterator();
            while (true) {
                if (it3.hasNext()) {
                    InterfaceC0615en a9 = this.g.a(c1539zq2.f15945b, (String) it3.next());
                    if (a9 == null || !a9.b(eq, c1539zq2)) {
                    }
                } else {
                    this.f10958i.d(c1539zq2, 0L, K.G(1, null, null), false);
                    break;
                }
            }
        }
        this.f10953b.f1(new C0652fg(eq, this.f10955d, this.f10954c), this.e);
        if (((Bq) eq.f7933b.f23488l).f7412r <= 1) {
        }
    }
}
