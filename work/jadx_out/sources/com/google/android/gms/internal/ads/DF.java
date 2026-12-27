package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class DF extends AbstractC0776iF {

    /* renamed from: q, reason: collision with root package name */
    public static final C1337v7 f7622q;

    /* renamed from: k, reason: collision with root package name */
    public final AbstractC0557dF[] f7623k;

    /* renamed from: l, reason: collision with root package name */
    public final AbstractC0519ce[] f7624l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f7625m;

    /* renamed from: n, reason: collision with root package name */
    public int f7626n = -1;

    /* renamed from: o, reason: collision with root package name */
    public long[][] f7627o = new long[0];

    /* renamed from: p, reason: collision with root package name */
    public X0.c f7628p;

    /* JADX WARN: Type inference failed for: r3v0, types: [com.google.android.gms.internal.ads.a4, com.google.android.gms.internal.ads.C3] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.google.android.gms.internal.ads.R4, java.lang.Object] */
    static {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        Iu iu = Iu.f8795o;
        List list = Collections.EMPTY_LIST;
        P5 p5 = P5.f9694a;
        f7622q = new C1337v7("MergingMediaSource", new C3(), null, new Object(), Z8.f11111y);
    }

    public DF(C0512cE c0512cE, AbstractC0557dF... abstractC0557dFArr) {
        this.f7623k = abstractC0557dFArr;
        this.f7625m = new ArrayList(Arrays.asList(abstractC0557dFArr));
        this.f7624l = new AbstractC0519ce[abstractC0557dFArr.length];
        new HashMap();
        if (new C0710gu().isEmpty()) {
        } else {
            throw new IllegalArgumentException();
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final void a(InterfaceC1345vF interfaceC1345vF) {
        CF cf = (CF) interfaceC1345vF;
        int i6 = 0;
        while (true) {
            AbstractC0557dF[] abstractC0557dFArr = this.f7623k;
            if (i6 < abstractC0557dFArr.length) {
                AbstractC0557dF abstractC0557dF = abstractC0557dFArr[i6];
                InterfaceC1345vF interfaceC1345vF2 = cf.f7454k[i6];
                if (interfaceC1345vF2 instanceof UF) {
                    interfaceC1345vF2 = ((UF) interfaceC1345vF2).f10409k;
                }
                abstractC0557dF.a(interfaceC1345vF2);
                i6++;
            } else {
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final InterfaceC1345vF b(C1389wF c1389wF, Im im, long j6) {
        AbstractC0557dF[] abstractC0557dFArr = this.f7623k;
        int length = abstractC0557dFArr.length;
        InterfaceC1345vF[] interfaceC1345vFArr = new InterfaceC1345vF[length];
        AbstractC0519ce[] abstractC0519ceArr = this.f7624l;
        int a6 = abstractC0519ceArr[0].a(c1389wF.f15144a);
        for (int i6 = 0; i6 < length; i6++) {
            interfaceC1345vFArr[i6] = abstractC0557dFArr[i6].b(c1389wF.a(abstractC0519ceArr[i6].f(a6)), im, j6 - this.f7627o[a6][i6]);
        }
        return new CF(this.f7627o[a6], interfaceC1345vFArr);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final C1337v7 c() {
        AbstractC0557dF[] abstractC0557dFArr = this.f7623k;
        if (abstractC0557dFArr.length > 0) {
            return abstractC0557dFArr[0].c();
        }
        return f7622q;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final void j(C1258tG c1258tG) {
        this.f12501j = c1258tG;
        int i6 = AbstractC1230sp.f14158a;
        Looper myLooper = Looper.myLooper();
        K.w(myLooper);
        this.f12500i = new Handler(myLooper, null);
        int i7 = 0;
        while (true) {
            AbstractC0557dF[] abstractC0557dFArr = this.f7623k;
            if (i7 < abstractC0557dFArr.length) {
                t(Integer.valueOf(i7), abstractC0557dFArr[i7]);
                i7++;
            } else {
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0776iF, com.google.android.gms.internal.ads.AbstractC0557dF
    public final void m() {
        super.m();
        Arrays.fill(this.f7624l, (Object) null);
        this.f7626n = -1;
        this.f7628p = null;
        ArrayList arrayList = this.f7625m;
        arrayList.clear();
        Collections.addAll(arrayList, this.f7623k);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final void p(C1337v7 c1337v7) {
        this.f7623k[0].p(c1337v7);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0557dF
    public final void r() {
        X0.c cVar = this.f7628p;
        if (cVar == null) {
            Iterator it = this.f12499h.values().iterator();
            while (it.hasNext()) {
                ((C0732hF) it.next()).f12362a.r();
            }
            return;
        }
        throw cVar;
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [X0.c, java.io.IOException] */
    @Override // com.google.android.gms.internal.ads.AbstractC0776iF
    public final void s(Integer num, AbstractC0557dF abstractC0557dF, AbstractC0519ce abstractC0519ce) {
        int i6;
        if (this.f7628p == null) {
            if (this.f7626n == -1) {
                i6 = abstractC0519ce.b();
                this.f7626n = i6;
            } else {
                int b2 = abstractC0519ce.b();
                int i7 = this.f7626n;
                if (b2 != i7) {
                    this.f7628p = new IOException();
                    return;
                }
                i6 = i7;
            }
            int length = this.f7627o.length;
            AbstractC0519ce[] abstractC0519ceArr = this.f7624l;
            if (length == 0) {
                this.f7627o = (long[][]) Array.newInstance((Class<?>) Long.TYPE, i6, abstractC0519ceArr.length);
            }
            ArrayList arrayList = this.f7625m;
            arrayList.remove(abstractC0557dF);
            abstractC0519ceArr[num.intValue()] = abstractC0519ce;
            if (arrayList.isEmpty()) {
                k(abstractC0519ceArr[0]);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0776iF
    public final /* bridge */ /* synthetic */ C1389wF w(Integer num, C1389wF c1389wF) {
        if (num.intValue() == 0) {
            return c1389wF;
        }
        return null;
    }
}
