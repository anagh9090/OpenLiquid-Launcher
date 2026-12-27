package com.google.android.gms.internal.ads;

import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.google.android.gms.internal.ads.dF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0557dF {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f11823a = new ArrayList(1);

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f11824b = new HashSet(1);

    /* renamed from: c, reason: collision with root package name */
    public final C1064oy f11825c = new C1064oy(new CopyOnWriteArrayList(), (Object) null);

    /* renamed from: d, reason: collision with root package name */
    public final C0620es f11826d = new C0620es(new CopyOnWriteArrayList(), (C1389wF) null);
    public Looper e;

    /* renamed from: f, reason: collision with root package name */
    public AbstractC0519ce f11827f;
    public OD g;

    public abstract void a(InterfaceC1345vF interfaceC1345vF);

    public abstract InterfaceC1345vF b(C1389wF c1389wF, Im im, long j6);

    public abstract C1337v7 c();

    public final void e(InterfaceC1433xF interfaceC1433xF) {
        HashSet hashSet = this.f11824b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(interfaceC1433xF);
        if (!isEmpty && hashSet.isEmpty()) {
            f();
        }
    }

    public void f() {
    }

    public final void g(InterfaceC1433xF interfaceC1433xF) {
        this.e.getClass();
        HashSet hashSet = this.f11824b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(interfaceC1433xF);
        if (isEmpty) {
            h();
        }
    }

    public void h() {
    }

    public final void i(InterfaceC1433xF interfaceC1433xF, C1258tG c1258tG, OD od) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.e;
        boolean z5 = true;
        if (looper != null && looper != myLooper) {
            z5 = false;
        }
        K.M(z5);
        this.g = od;
        AbstractC0519ce abstractC0519ce = this.f11827f;
        this.f11823a.add(interfaceC1433xF);
        if (this.e == null) {
            this.e = myLooper;
            this.f11824b.add(interfaceC1433xF);
            j(c1258tG);
        } else if (abstractC0519ce != null) {
            g(interfaceC1433xF);
            interfaceC1433xF.a(this, abstractC0519ce);
        }
    }

    public abstract void j(C1258tG c1258tG);

    public final void k(AbstractC0519ce abstractC0519ce) {
        this.f11827f = abstractC0519ce;
        ArrayList arrayList = this.f11823a;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((InterfaceC1433xF) arrayList.get(i6)).a(this, abstractC0519ce);
        }
    }

    public final void l(InterfaceC1433xF interfaceC1433xF) {
        ArrayList arrayList = this.f11823a;
        arrayList.remove(interfaceC1433xF);
        if (arrayList.isEmpty()) {
            this.e = null;
            this.f11827f = null;
            this.g = null;
            this.f11824b.clear();
            m();
            return;
        }
        e(interfaceC1433xF);
    }

    public abstract void m();

    public final void n(CE ce) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f11826d.f12062l;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            BE be = (BE) it.next();
            if (be.f7298a == ce) {
                copyOnWriteArrayList.remove(be);
            }
        }
    }

    public final void o(AF af) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f11825c.f13484l;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C1521zF c1521zF = (C1521zF) it.next();
            if (c1521zF.f15770b == af) {
                copyOnWriteArrayList.remove(c1521zF);
            }
        }
    }

    public abstract void p(C1337v7 c1337v7);

    public abstract void r();

    public void d() {
    }

    public void q() {
    }
}
