package com.google.android.gms.internal.ads;

import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.LauncherModel;

/* renamed from: com.google.android.gms.internal.ads.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0978n implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13209k = 2;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f13210l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f13211m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f13212n;

    public /* synthetic */ RunnableC0978n(C1066p c1066p, Object obj, long j6) {
        this.f13211m = c1066p;
        this.f13212n = obj;
        this.f13210l = j6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13209k) {
            case 0:
                C1066p c1066p = (C1066p) this.f13211m;
                c1066p.getClass();
                int i6 = AbstractC1230sp.f14158a;
                ZC zc = c1066p.f13486b.f10780k;
                HD hd = zc.f11141A;
                DD l2 = hd.l();
                long j6 = this.f13210l;
                Object obj = this.f13212n;
                hd.i(l2, 26, new Cl(l2, obj, j6));
                if (zc.f11157Q == obj) {
                    Gy gy = new Gy(22);
                    C1140qm c1140qm = zc.f11181v;
                    c1140qm.c(26, gy);
                    c1140qm.b();
                    return;
                }
                return;
            case 1:
                I3 i32 = (I3) this.f13212n;
                i32.f8691k.a((String) this.f13211m, this.f13210l);
                i32.f8691k.b(i32.toString());
                return;
            default:
                synchronized (LauncherModel.f17123E) {
                    LauncherModel.e(this.f13210l, (AbstractC1584i1) this.f13211m, (StackTraceElement[]) this.f13212n);
                }
                return;
        }
    }

    public RunnableC0978n(I3 i32, String str, long j6) {
        this.f13211m = str;
        this.f13210l = j6;
        this.f13212n = i32;
    }

    public RunnableC0978n(long j6, AbstractC1584i1 abstractC1584i1, StackTraceElement[] stackTraceElementArr) {
        this.f13210l = j6;
        this.f13211m = abstractC1584i1;
        this.f13212n = stackTraceElementArr;
    }
}
