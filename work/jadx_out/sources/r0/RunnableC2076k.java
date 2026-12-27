package r0;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import r.C2041g;

/* renamed from: r0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC2076k implements Runnable {

    /* renamed from: o, reason: collision with root package name */
    public static final ThreadLocal f23764o = new ThreadLocal();

    /* renamed from: p, reason: collision with root package name */
    public static final B.j f23765p = new B.j(9);

    /* renamed from: k, reason: collision with root package name */
    public ArrayList f23766k;

    /* renamed from: l, reason: collision with root package name */
    public long f23767l;

    /* renamed from: m, reason: collision with root package name */
    public long f23768m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f23769n;

    public static e0 c(RecyclerView recyclerView, int i6, long j6) {
        int k5 = recyclerView.f6453p.k();
        for (int i7 = 0; i7 < k5; i7++) {
            e0 S5 = RecyclerView.S(recyclerView.f6453p.j(i7));
            if (S5.f23683m == i6 && !S5.u()) {
                return null;
            }
        }
        C2065U c2065u = recyclerView.f6447m;
        try {
            recyclerView.b0();
            e0 k6 = c2065u.k(i6, j6);
            if (k6 != null) {
                if (k6.t() && !k6.u()) {
                    c2065u.h(k6.f23681k);
                } else {
                    c2065u.a(k6, false);
                }
            }
            recyclerView.c0(false);
            return k6;
        } catch (Throwable th) {
            recyclerView.c0(false);
            throw th;
        }
    }

    public final void a(RecyclerView recyclerView, int i6, int i7) {
        if (recyclerView.f6405C) {
            if (RecyclerView.f6391K0 && !this.f23766k.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.f23767l == 0) {
                this.f23767l = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        C2041g c2041g = recyclerView.f6456q0;
        c2041g.f23563a = i6;
        c2041g.f23564b = i7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(long j6) {
        C2075j c2075j;
        RecyclerView recyclerView;
        long j7;
        RecyclerView recyclerView2;
        C2075j c2075j2;
        boolean z5;
        ArrayList arrayList = this.f23766k;
        int size = arrayList.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList.get(i7);
            if (recyclerView3.getWindowVisibility() == 0) {
                C2041g c2041g = recyclerView3.f6456q0;
                c2041g.c(recyclerView3, false);
                i6 += c2041g.f23566d;
            }
        }
        ArrayList arrayList2 = this.f23769n;
        arrayList2.ensureCapacity(i6);
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList.get(i9);
            if (recyclerView4.getWindowVisibility() == 0) {
                C2041g c2041g2 = recyclerView4.f6456q0;
                int abs = Math.abs(c2041g2.f23564b) + Math.abs(c2041g2.f23563a);
                for (int i10 = 0; i10 < c2041g2.f23566d * 2; i10 += 2) {
                    if (i8 >= arrayList2.size()) {
                        Object obj = new Object();
                        arrayList2.add(obj);
                        c2075j2 = obj;
                    } else {
                        c2075j2 = (C2075j) arrayList2.get(i8);
                    }
                    int[] iArr = c2041g2.f23565c;
                    int i11 = iArr[i10 + 1];
                    if (i11 <= abs) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    c2075j2.f23759a = z5;
                    c2075j2.f23760b = abs;
                    c2075j2.f23761c = i11;
                    c2075j2.f23762d = recyclerView4;
                    c2075j2.e = iArr[i10];
                    i8++;
                }
            }
        }
        Collections.sort(arrayList2, f23765p);
        for (int i12 = 0; i12 < arrayList2.size() && (recyclerView = (c2075j = (C2075j) arrayList2.get(i12)).f23762d) != null; i12++) {
            if (c2075j.f23759a) {
                j7 = Long.MAX_VALUE;
            } else {
                j7 = j6;
            }
            e0 c6 = c(recyclerView, c2075j.e, j7);
            if (c6 != null && c6.f23682l != null && c6.t() && !c6.u() && (recyclerView2 = (RecyclerView) c6.f23682l.get()) != null) {
                if (recyclerView2.f6424N && recyclerView2.f6453p.k() != 0) {
                    AbstractC2054I abstractC2054I = recyclerView2.f6433W;
                    if (abstractC2054I != null) {
                        abstractC2054I.e();
                    }
                    AbstractC2057L abstractC2057L = recyclerView2.f6469x;
                    C2065U c2065u = recyclerView2.f6447m;
                    if (abstractC2057L != null) {
                        abstractC2057L.j0(c2065u);
                        recyclerView2.f6469x.k0(c2065u);
                    }
                    c2065u.f23622a.clear();
                    c2065u.f();
                }
                C2041g c2041g3 = recyclerView2.f6456q0;
                c2041g3.c(recyclerView2, true);
                if (c2041g3.f23566d != 0) {
                    try {
                        int i13 = K.i.f1809a;
                        Trace.beginSection("RV Nested Prefetch");
                        a0 a0Var = recyclerView2.f6458r0;
                        AbstractC2049D abstractC2049D = recyclerView2.f6467w;
                        a0Var.f23642d = 1;
                        a0Var.e = abstractC2049D.c();
                        a0Var.g = false;
                        a0Var.f23644h = false;
                        a0Var.f23645i = false;
                        for (int i14 = 0; i14 < c2041g3.f23566d * 2; i14 += 2) {
                            c(recyclerView2, c2041g3.f23565c[i14], j6);
                        }
                        Trace.endSection();
                        c2075j.f23759a = false;
                        c2075j.f23760b = 0;
                        c2075j.f23761c = 0;
                        c2075j.f23762d = null;
                        c2075j.e = 0;
                    } catch (Throwable th) {
                        int i15 = K.i.f1809a;
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            c2075j.f23759a = false;
            c2075j.f23760b = 0;
            c2075j.f23761c = 0;
            c2075j.f23762d = null;
            c2075j.e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i6 = K.i.f1809a;
            Trace.beginSection("RV Prefetch");
            ArrayList arrayList = this.f23766k;
            if (arrayList.isEmpty()) {
                this.f23767l = 0L;
                Trace.endSection();
                return;
            }
            int size = arrayList.size();
            long j6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i7);
                if (recyclerView.getWindowVisibility() == 0) {
                    j6 = Math.max(recyclerView.getDrawingTime(), j6);
                }
            }
            if (j6 == 0) {
                this.f23767l = 0L;
                Trace.endSection();
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(j6) + this.f23768m);
                this.f23767l = 0L;
                Trace.endSection();
            }
        } catch (Throwable th) {
            this.f23767l = 0L;
            int i8 = K.i.f1809a;
            Trace.endSection();
            throw th;
        }
    }
}
