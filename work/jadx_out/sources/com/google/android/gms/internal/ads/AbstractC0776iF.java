package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.google.android.gms.internal.ads.iF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0776iF extends AbstractC0557dF {

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f12499h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public Handler f12500i;

    /* renamed from: j, reason: collision with root package name */
    public C1258tG f12501j;

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final void f() {
        for (C0732hF c0732hF : this.f12499h.values()) {
            c0732hF.f12362a.e(c0732hF.f12363b);
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final void h() {
        for (C0732hF c0732hF : this.f12499h.values()) {
            c0732hF.f12362a.g(c0732hF.f12363b);
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public void m() {
        HashMap hashMap = this.f12499h;
        for (C0732hF c0732hF : hashMap.values()) {
            c0732hF.f12362a.l(c0732hF.f12363b);
            androidx.work.impl.constraints.trackers.h hVar = c0732hF.f12364c;
            AbstractC0557dF abstractC0557dF = c0732hF.f12362a;
            abstractC0557dF.o(hVar);
            abstractC0557dF.n(hVar);
        }
        hashMap.clear();
    }

    public abstract void s(Integer num, AbstractC0557dF abstractC0557dF, AbstractC0519ce abstractC0519ce);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.gms.internal.ads.gF, com.google.android.gms.internal.ads.xF] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.gms.internal.ads.AF, androidx.work.impl.constraints.trackers.h, com.google.android.gms.internal.ads.CE, java.lang.Object] */
    public final void t(final Integer num, AbstractC0557dF abstractC0557dF) {
        HashMap hashMap = this.f12499h;
        K.M(!hashMap.containsKey(num));
        ?? r12 = new InterfaceC1433xF() { // from class: com.google.android.gms.internal.ads.gF
            @Override // com.google.android.gms.internal.ads.InterfaceC1433xF
            public final void a(AbstractC0557dF abstractC0557dF2, AbstractC0519ce abstractC0519ce) {
                AbstractC0776iF.this.s(num, abstractC0557dF2, abstractC0519ce);
            }
        };
        ?? obj = new Object();
        obj.f6661n = this;
        obj.f6659l = new C1064oy((CopyOnWriteArrayList) this.f11825c.f13484l, (Object) null);
        obj.f6660m = new C0620es((CopyOnWriteArrayList) this.f11826d.f12062l, (C1389wF) null);
        obj.f6658k = num;
        hashMap.put(num, new C0732hF(abstractC0557dF, r12, obj));
        Handler handler = this.f12500i;
        handler.getClass();
        C1064oy c1064oy = abstractC0557dF.f11825c;
        c1064oy.getClass();
        ((CopyOnWriteArrayList) c1064oy.f13484l).add(new C1521zF(handler, obj));
        this.f12500i.getClass();
        C0620es c0620es = abstractC0557dF.f11826d;
        c0620es.getClass();
        ((CopyOnWriteArrayList) c0620es.f12062l).add(new BE(obj));
        C1258tG c1258tG = this.f12501j;
        OD od = this.g;
        K.w(od);
        abstractC0557dF.i(r12, c1258tG, od);
        if (this.f11824b.isEmpty()) {
            abstractC0557dF.e(r12);
        }
    }

    public abstract C1389wF w(Integer num, C1389wF c1389wF);

    public void u(Integer num) {
    }

    public void v(Integer num, long j6) {
    }
}
