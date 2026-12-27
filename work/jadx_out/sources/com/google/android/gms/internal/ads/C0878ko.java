package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import m3.C1956d;

/* renamed from: com.google.android.gms.internal.ads.ko, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0878ko implements InterfaceC0615en {

    /* renamed from: a, reason: collision with root package name */
    public final Context f12838a;

    /* renamed from: b, reason: collision with root package name */
    public final C1528zf f12839b;

    /* renamed from: c, reason: collision with root package name */
    public final B7 f12840c;

    /* renamed from: d, reason: collision with root package name */
    public final Wv f12841d;
    public final C1188rr e;

    public C0878ko(Context context, C1528zf c1528zf, C1188rr c1188rr, Wv wv, B7 b7) {
        this.f12838a = context;
        this.f12839b = c1528zf;
        this.e = c1188rr;
        this.f12841d = wv;
        this.f12840c = b7;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [A1.f, com.google.android.gms.internal.ads.g6, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0615en
    public final W2.a a(Eq eq, C1539zq c1539zq) {
        C1956d c1956d = new C1956d(new View(this.f12838a), null, new Si(17, (byte) 0), (Aq) c1539zq.f15980u.get(0));
        Qq qq = new Qq(eq, c1539zq, (String) null);
        C1528zf c1528zf = this.f12839b;
        C1484yf c1484yf = new C1484yf(c1528zf.f15837d, c1528zf.e, qq, c1956d);
        Ch ch = (Ch) c1484yf.f15591v.e();
        Nh nh = (Nh) c1484yf.f15594y.e();
        Ti ti = (Ti) c1484yf.f15562A.e();
        Pi pi = (Pi) c1484yf.f15571J.e();
        C1046og c1046og = (C1046og) c1484yf.f15578i.e();
        ?? obj = new Object();
        obj.f12243p = new AtomicBoolean(false);
        obj.f12238k = ch;
        obj.f12239l = nh;
        obj.f12240m = ti;
        obj.f12241n = pi;
        obj.f12242o = c1046og;
        Cq cq = c1539zq.f15976s;
        A7 a7 = new A7(obj, cq.f7560b, cq.f7559a);
        EnumC1057or enumC1057or = EnumC1057or.f13447C;
        CallableC0969mr callableC0969mr = new CallableC0969mr(0, new C1049oj(24, this, a7));
        Tv tv = C1188rr.f14022d;
        List list = Collections.EMPTY_LIST;
        W2.a c6 = ((C0250Ad) this.f12841d).c(callableC0969mr);
        C1188rr c1188rr = this.e;
        C0679g6 c0679g6 = new C0679g6(c1188rr, enumC1057or, null, tv, list, c6);
        C0679g6 b2 = c1188rr.b(c0679g6.a(), EnumC1057or.f13448D);
        C1500yv Z5 = At.Z((W2.a) b2.f12242o, new C1347va(At.Q(c1484yf.f0()), 1), AbstractC0257Bd.f7313f);
        return new C0679g6((C1188rr) b2.f12243p, b2.f12240m, (String) b2.f12238k, (W2.a) b2.f12239l, (List) b2.f12241n, Z5).a();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0615en
    public final boolean b(Eq eq, C1539zq c1539zq) {
        Cq cq;
        if (this.f12840c != null && (cq = c1539zq.f15976s) != null && cq.f7559a != null) {
            return true;
        }
        return false;
    }
}
