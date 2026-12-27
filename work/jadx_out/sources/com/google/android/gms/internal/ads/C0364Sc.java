package com.google.android.gms.internal.ads;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.Sc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0364Sc implements InterfaceC0376Uc {

    /* renamed from: l, reason: collision with root package name */
    public static final List f10138l = Collections.synchronizedList(new ArrayList());

    /* renamed from: a, reason: collision with root package name */
    public final IB f10139a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f10140b;
    public final Context e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f10143f;
    public final C0370Tc g;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f10141c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f10142d = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final Object f10144h = new Object();

    /* renamed from: i, reason: collision with root package name */
    public final HashSet f10145i = new HashSet();

    /* renamed from: j, reason: collision with root package name */
    public boolean f10146j = false;

    /* renamed from: k, reason: collision with root package name */
    public boolean f10147k = false;

    public C0364Sc(Context context, E1.a aVar, C0370Tc c0370Tc, String str) {
        this.e = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.f10140b = new LinkedHashMap();
        this.g = c0370Tc;
        Iterator it = c0370Tc.f10306o.iterator();
        while (it.hasNext()) {
            this.f10145i.add(((String) it.next()).toLowerCase(Locale.ENGLISH));
        }
        this.f10145i.remove("cookie".toLowerCase(Locale.ENGLISH));
        IB x2 = C0903lC.x();
        x2.e();
        C0903lC.L((C0903lC) x2.f8546l, 9);
        x2.e();
        C0903lC.B((C0903lC) x2.f8546l, str);
        x2.e();
        C0903lC.C((C0903lC) x2.f8546l, str);
        KB x5 = LB.x();
        String str2 = this.g.f10302k;
        if (str2 != null) {
            x5.e();
            LB.y((LB) x5.f8546l, str2);
        }
        LB lb = (LB) x5.b();
        x2.e();
        C0903lC.D((C0903lC) x2.f8546l, lb);
        C0729hC x6 = C0773iC.x();
        boolean f6 = c2.b.a(this.e).f();
        x6.e();
        C0773iC.A((C0773iC) x6.f8546l, f6);
        String str3 = aVar.f1050k;
        if (str3 != null) {
            x6.e();
            C0773iC.y((C0773iC) x6.f8546l, str3);
        }
        T1.f fVar = T1.f.f3189b;
        Context context2 = this.e;
        fVar.getClass();
        long a6 = T1.f.a(context2);
        if (a6 > 0) {
            x6.e();
            C0773iC.z((C0773iC) x6.f8546l, a6);
        }
        C0773iC c0773iC = (C0773iC) x6.b();
        x2.e();
        C0903lC.I((C0903lC) x2.f8546l, c0773iC);
        this.f10139a = x2;
    }

    public final void a(String str, Map map, int i6) {
        String str2;
        String str3;
        synchronized (this.f10144h) {
            int i7 = 1;
            if (i6 == 3) {
                try {
                    this.f10147k = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f10140b.containsKey(str)) {
                if (i6 == 3) {
                    C0641fC c0641fC = (C0641fC) this.f10140b.get(str);
                    c0641fC.e();
                    C0685gC.E((C0685gC) c0641fC.f8546l, 4);
                }
                return;
            }
            C0641fC y5 = C0685gC.y();
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            i7 = 0;
                        } else {
                            i7 = 4;
                        }
                    } else {
                        i7 = 3;
                    }
                } else {
                    i7 = 2;
                }
            }
            if (i7 != 0) {
                y5.e();
                C0685gC.E((C0685gC) y5.f8546l, i7);
            }
            int size = this.f10140b.size();
            y5.e();
            C0685gC.A((C0685gC) y5.f8546l, size);
            y5.e();
            C0685gC.B((C0685gC) y5.f8546l, str);
            RB x2 = TB.x();
            if (!this.f10145i.isEmpty() && map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    if (entry.getKey() != null) {
                        str2 = (String) entry.getKey();
                    } else {
                        str2 = "";
                    }
                    if (entry.getValue() != null) {
                        str3 = (String) entry.getValue();
                    } else {
                        str3 = "";
                    }
                    if (this.f10145i.contains(str2.toLowerCase(Locale.ENGLISH))) {
                        PB x5 = QB.x();
                        Charset charset = RA.f9955a;
                        C1208sA c1208sA = new C1208sA(str2.getBytes(charset));
                        x5.e();
                        QB.y((QB) x5.f8546l, c1208sA);
                        C1208sA c1208sA2 = new C1208sA(str3.getBytes(charset));
                        x5.e();
                        QB.z((QB) x5.f8546l, c1208sA2);
                        QB qb = (QB) x5.b();
                        x2.e();
                        TB.y((TB) x2.f8546l, qb);
                    }
                }
            }
            TB tb = (TB) x2.b();
            y5.e();
            C0685gC.C((C0685gC) y5.f8546l, tb);
            this.f10140b.put(str, y5);
        }
    }

    public final void b() {
        synchronized (this.f10144h) {
            this.f10140b.keySet();
            Tv Q5 = At.Q(Collections.EMPTY_MAP);
            D9 d9 = new D9(1, this);
            C0250Ad c0250Ad = AbstractC0257Bd.f7313f;
            C1500yv Z5 = At.Z(Q5, d9, c0250Ad);
            W2.a a02 = At.a0(Z5, 10L, TimeUnit.SECONDS, AbstractC0257Bd.f7312d);
            Z5.a(new Rv(0, Z5, new O4(20, a02)), c0250Ad);
            f10138l.add(a02);
        }
    }

    public final void c(String str) {
        synchronized (this.f10144h) {
            try {
                if (str == null) {
                    IB ib = this.f10139a;
                    ib.e();
                    C0903lC.G((C0903lC) ib.f8546l);
                } else {
                    IB ib2 = this.f10139a;
                    ib2.e();
                    C0903lC.F((C0903lC) ib2.f8546l, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
