package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final class Rn implements Qv {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f10013k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Bq f10014l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C1539zq f10015m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f10016n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Mr f10017o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Eq f10018p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Tn f10019q;

    public Rn(Tn tn, long j6, Bq bq, C1539zq c1539zq, String str, Mr mr, Eq eq) {
        this.f10013k = j6;
        this.f10014l = bq;
        this.f10015m = c1539zq;
        this.f10016n = str;
        this.f10017o = mr;
        this.f10018p = eq;
        this.f10019q = tn;
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public final void mo6l(Object obj) {
        long j6;
        this.f10019q.f10331a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f10013k;
        synchronized (this.f10019q) {
            try {
                Tn tn = this.f10019q;
                if (tn.e) {
                    tn.f10332b.p(this.f10014l, this.f10015m, 0, null, elapsedRealtime);
                    j6 = elapsedRealtime;
                } else {
                    j6 = elapsedRealtime;
                }
                Tn tn2 = this.f10019q;
                if (tn2.g) {
                    return;
                }
                if (Tn.h(tn2, this.f10015m)) {
                    ((Sn) this.f10019q.f10334d.get(this.f10015m)).f10240d = j6;
                } else {
                    LinkedHashMap linkedHashMap = this.f10019q.f10334d;
                    C1539zq c1539zq = this.f10015m;
                    linkedHashMap.put(c1539zq, new Sn(this.f10016n, c1539zq.f0, 0, j6, null));
                }
                this.f10019q.f10335f.d(this.f10015m, j6, null, true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.Qv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(Throwable th) {
        Integer num;
        int i6;
        B1.A0 a02;
        long j6;
        int i7;
        B1.A0 a03;
        this.f10019q.f10331a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f10013k;
        C0790in c0790in = null;
        if (th instanceof TimeoutException) {
            i6 = 2;
        } else {
            if (th instanceof Kn) {
                num = null;
                i6 = 3;
            } else if (th instanceof CancellationException) {
                i6 = 4;
            } else if (th instanceof Kq) {
                i6 = 5;
            } else if (th instanceof Xl) {
                if (K.e(th).f289k == 3) {
                    i6 = 1;
                } else {
                    i6 = 6;
                }
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14666s1)).booleanValue() && (th instanceof C0790in) && (a02 = ((C0790in) th).f12539l) != null) {
                    num = Integer.valueOf(a02.f289k);
                }
            } else {
                num = null;
                i6 = 6;
            }
            synchronized (this.f10019q) {
                try {
                    Tn tn = this.f10019q;
                    if (tn.e) {
                        Qq qq = tn.f10332b;
                        Bq bq = this.f10014l;
                        C1539zq c1539zq = this.f10015m;
                        if (th instanceof C0790in) {
                            c0790in = (C0790in) th;
                        }
                        i7 = i6;
                        qq.p(bq, c1539zq, i7, c0790in, elapsedRealtime);
                        j6 = elapsedRealtime;
                    } else {
                        j6 = elapsedRealtime;
                        i7 = i6;
                    }
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.x7)).booleanValue()) {
                        Nr nr = this.f10019q.f10333c;
                        Mr mr = this.f10017o;
                        Eq eq = this.f10018p;
                        C1539zq c1539zq2 = this.f10015m;
                        nr.b(mr.a(eq, c1539zq2, c1539zq2.f15966n));
                    }
                    Tn tn2 = this.f10019q;
                    if (tn2.g) {
                        return;
                    }
                    LinkedHashMap linkedHashMap = tn2.f10334d;
                    C1539zq c1539zq3 = this.f10015m;
                    linkedHashMap.put(c1539zq3, new Sn(this.f10016n, c1539zq3.f0, i7, j6, num));
                    B1.A0 e = K.e(th);
                    int i8 = e.f289k;
                    if ((i8 == 3 || i8 == 0) && (a03 = e.f292n) != null && !a03.f291m.equals("com.google.android.gms.ads")) {
                        e = K.e(new C0790in(13, e.f292n));
                    }
                    this.f10019q.f10335f.d(this.f10015m, j6, e, false);
                    return;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        num = null;
        synchronized (this.f10019q) {
        }
    }
}
