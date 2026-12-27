package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class Pi extends AbstractC1429xB implements E5 {

    /* renamed from: m, reason: collision with root package name */
    public final WeakHashMap f9737m;

    /* renamed from: n, reason: collision with root package name */
    public final Context f9738n;

    /* renamed from: o, reason: collision with root package name */
    public final C1539zq f9739o;

    public Pi(Context context, Set set, C1539zq c1539zq) {
        super(set);
        this.f9737m = new WeakHashMap(1);
        this.f9738n = context;
        this.f9739o = c1539zq;
    }

    @Override // com.google.android.gms.internal.ads.E5
    public final synchronized void C0(D5 d52) {
        g1(new O4(29, d52));
    }

    public final synchronized void i1(View view) {
        try {
            F5 f52 = (F5) this.f9737m.get(view);
            if (f52 == null) {
                F5 f53 = new F5(this.f9738n, view);
                f53.f8147v.add(this);
                f53.c(3);
                this.f9737m.put(view, f53);
                f52 = f53;
            }
            if (this.f9739o.f15940X) {
                C1161r7 c1161r7 = AbstractC1293u7.f14590f1;
                B1.r rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    f52.f8144s.h(((Long) rVar.f444c.a(AbstractC1293u7.f14585e1)).longValue());
                    return;
                }
            }
            f52.f8144s.h(F5.f8134y);
        } catch (Throwable th) {
            throw th;
        }
    }
}
