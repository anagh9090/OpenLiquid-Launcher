package com.google.android.gms.internal.ads;

import B1.C0035p;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class Lq {

    /* renamed from: a, reason: collision with root package name */
    public final C1539zq f9249a;

    /* renamed from: b, reason: collision with root package name */
    public final Bq f9250b;

    /* renamed from: c, reason: collision with root package name */
    public final Qm f9251c;

    /* renamed from: d, reason: collision with root package name */
    public final Nr f9252d;
    public final RunnableC1496yr e;

    /* renamed from: f, reason: collision with root package name */
    public final C0521cg f9253f;

    public Lq(Qm qm, Nr nr, C1539zq c1539zq, Bq bq, C0521cg c0521cg, RunnableC1496yr runnableC1496yr) {
        this.f9249a = c1539zq;
        this.f9250b = bq;
        this.f9251c = qm;
        this.f9252d = nr;
        this.f9253f = c0521cg;
        this.e = runnableC1496yr;
    }

    public final void a(ArrayList arrayList) {
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            b(2, (String) obj);
        }
    }

    public final void b(int i6, String str) {
        if (!this.f9249a.f15957i0) {
            this.f9252d.a(str, this.e);
            return;
        }
        A1.r.f67A.f75j.getClass();
        P3.h hVar = new P3.h(System.currentTimeMillis(), this.f9250b.f7398b, str, i6);
        Qm qm = this.f9251c;
        qm.getClass();
        qm.c(new C0339Ob(24, qm, hVar));
    }

    public final void c(int i6, ArrayList arrayList) {
        W2.a Q5;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            String str = (String) obj;
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.d9)).booleanValue() && C0521cg.b(str)) {
                Q5 = this.f9253f.a(str, C0035p.f435f.e);
            } else {
                Q5 = At.Q(str);
            }
            E1.h hVar = new E1.h(i6, this);
            Q5.a(new Rv(0, Q5, hVar), AbstractC0257Bd.f7309a);
        }
    }
}
