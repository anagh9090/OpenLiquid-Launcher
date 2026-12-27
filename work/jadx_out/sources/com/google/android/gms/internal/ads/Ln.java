package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import q3.C2030b;

/* loaded from: classes.dex */
public final class Ln {

    /* renamed from: c, reason: collision with root package name */
    public final C0494bw f9231c;

    /* renamed from: f, reason: collision with root package name */
    public Un f9233f;

    /* renamed from: h, reason: collision with root package name */
    public final String f9234h;

    /* renamed from: i, reason: collision with root package name */
    public final int f9235i;

    /* renamed from: j, reason: collision with root package name */
    public final Tn f9236j;

    /* renamed from: k, reason: collision with root package name */
    public C1539zq f9237k;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f9229a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f9230b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f9232d = new ArrayList();
    public final HashSet e = new HashSet();
    public int g = Integer.MAX_VALUE;

    /* renamed from: l, reason: collision with root package name */
    public boolean f9238l = false;

    public Ln(Eq eq, Tn tn, C0494bw c0494bw) {
        int i6 = 0;
        this.f9235i = ((Bq) eq.f7933b.f23488l).f7412r;
        this.f9236j = tn;
        this.f9231c = c0494bw;
        this.f9234h = Xn.a(eq);
        C2030b c2030b = eq.f7933b;
        while (true) {
            List list = (List) c2030b.f23487k;
            if (i6 < list.size()) {
                this.f9229a.put((C1539zq) list.get(i6), Integer.valueOf(i6));
                i6++;
            } else {
                this.f9230b.addAll(list);
                return;
            }
        }
    }

    public final synchronized C1539zq a() {
        try {
            if (i()) {
                for (int i6 = 0; i6 < this.f9230b.size(); i6++) {
                    C1539zq c1539zq = (C1539zq) this.f9230b.get(i6);
                    String str = c1539zq.f15979t0;
                    if (!this.e.contains(str)) {
                        if (c1539zq.f15983v0) {
                            this.f9238l = true;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            this.e.add(str);
                        }
                        this.f9232d.add(c1539zq);
                        return (C1539zq) this.f9230b.remove(i6);
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(C1539zq c1539zq) {
        this.f9238l = false;
        this.f9232d.remove(c1539zq);
        this.e.remove(c1539zq.f15979t0);
        if (!d() && !h()) {
            e();
        }
    }

    public final synchronized void c(Un un, C1539zq c1539zq) {
        int i6;
        this.f9238l = false;
        this.f9232d.remove(c1539zq);
        if (d()) {
            un.s();
            return;
        }
        Integer num = (Integer) this.f9229a.get(c1539zq);
        if (num != null) {
            i6 = num.intValue();
        } else {
            i6 = Integer.MAX_VALUE;
        }
        if (i6 > this.g) {
            this.f9236j.g(c1539zq);
            return;
        }
        if (this.f9233f != null) {
            this.f9236j.g(this.f9237k);
        }
        this.g = i6;
        this.f9233f = un;
        this.f9237k = c1539zq;
        if (!h()) {
            e();
        }
    }

    public final synchronized boolean d() {
        return this.f9231c.isDone();
    }

    public final synchronized void e() {
        this.f9236j.d(this.f9237k);
        Un un = this.f9233f;
        if (un != null) {
            this.f9231c.f(un);
        } else {
            this.f9231c.g(new Xl(3, this.f9234h));
        }
    }

    public final synchronized boolean f(boolean z5) {
        int i6;
        try {
            ArrayList arrayList = this.f9230b;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                C1539zq c1539zq = (C1539zq) obj;
                Integer num = (Integer) this.f9229a.get(c1539zq);
                if (num != null) {
                    i6 = num.intValue();
                } else {
                    i6 = Integer.MAX_VALUE;
                }
                if (z5 || !this.e.contains(c1539zq.f15979t0)) {
                    int i8 = this.g;
                    if (i6 < i8) {
                        return true;
                    }
                    if (i6 > i8) {
                        break;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean g() {
        int i6;
        try {
            ArrayList arrayList = this.f9232d;
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                Integer num = (Integer) this.f9229a.get((C1539zq) obj);
                if (num != null) {
                    i6 = num.intValue();
                } else {
                    i6 = Integer.MAX_VALUE;
                }
                if (i6 < this.g) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean h() {
        if (!f(true)) {
            if (!g()) {
                return false;
            }
        }
        return true;
    }

    public final synchronized boolean i() {
        if (this.f9238l) {
            return false;
        }
        if (!this.f9230b.isEmpty() && ((C1539zq) this.f9230b.get(0)).f15983v0 && !this.f9232d.isEmpty()) {
            return false;
        }
        if (!d()) {
            ArrayList arrayList = this.f9232d;
            if (arrayList.size() < this.f9235i) {
                if (f(false)) {
                    return true;
                }
            }
        }
        return false;
    }
}
