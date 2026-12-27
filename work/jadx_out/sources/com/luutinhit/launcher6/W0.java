package com.luutinhit.launcher6;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.pm.PackageInfo;
import android.os.SystemClock;
import com.google.android.gms.internal.ads.Im;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Stack;

/* loaded from: classes.dex */
public final class W0 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final long f17418k;

    /* renamed from: l, reason: collision with root package name */
    public final String f17419l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap f17420m;

    /* renamed from: n, reason: collision with root package name */
    public final Stack f17421n;

    /* renamed from: o, reason: collision with root package name */
    public final Stack f17422o;

    /* renamed from: p, reason: collision with root package name */
    public final HashSet f17423p = new HashSet();

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ X0 f17424q;

    public W0(X0 x02, long j6, HashMap hashMap, Stack stack, Stack stack2) {
        this.f17424q = x02;
        this.f17418k = j6;
        this.f17419l = Long.toString(j6);
        this.f17420m = hashMap;
        this.f17421n = stack;
        this.f17422o = stack2;
    }

    public final void a() {
        this.f17424q.f17516d.postAtTime(this, X0.f17512w, SystemClock.uptimeMillis() + 1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Im im = null;
        boolean z5 = false;
        if (!this.f17422o.isEmpty()) {
            ArrayList arrayList = new ArrayList(15);
            ArrayList arrayList2 = new ArrayList(15);
            ArrayList arrayList3 = new ArrayList(15);
            synchronized (this.f17424q) {
                int i6 = 0;
                while (!this.f17422o.isEmpty() && i6 < 15) {
                    try {
                        com.luutinhit.launcher6.compat.f fVar = (com.luutinhit.launcher6.compat.f) this.f17422o.pop();
                        if (fVar != null && fVar.b() != null) {
                            ComponentName b2 = fVar.b();
                            String flattenToString = b2.flattenToString();
                            ContentValues T5 = this.f17424q.T(fVar, z5, im);
                            PackageInfo packageInfo = (PackageInfo) this.f17420m.get(b2.getPackageName());
                            if (packageInfo != null && T5.get("label") != null) {
                                this.f17424q.L(T5, b2, packageInfo, this.f17418k);
                                arrayList.add(T5);
                                this.f17424q.getClass();
                                arrayList2.add(X0.g());
                                arrayList3.add(new String[]{flattenToString, this.f17419l});
                            }
                            this.f17423p.add(b2.getPackageName());
                            i6++;
                        }
                        im = null;
                        z5 = false;
                    } finally {
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.f17424q.f17515c.l(arrayList, arrayList2, arrayList3);
                }
            }
            if (this.f17422o.isEmpty() && !this.f17423p.isEmpty()) {
                T1.b().f17365a.v(this.f17423p, this.f17424q.f17514b.h(this.f17418k));
                this.f17424q.f17513a.execute(new D3.j(2));
            }
            if (!this.f17422o.isEmpty() || !this.f17421n.isEmpty()) {
                a();
                return;
            }
            return;
        }
        if (!this.f17421n.isEmpty()) {
            ArrayList arrayList4 = new ArrayList(15);
            ArrayList arrayList5 = new ArrayList(15);
            ArrayList arrayList6 = new ArrayList(15);
            synchronized (this.f17424q) {
                int i7 = 0;
                while (!this.f17421n.isEmpty() && i7 < 15) {
                    try {
                        com.luutinhit.launcher6.compat.f fVar2 = (com.luutinhit.launcher6.compat.f) this.f17421n.pop();
                        if (fVar2 != null && fVar2.b() != null) {
                            ComponentName b6 = fVar2.b();
                            PackageInfo packageInfo2 = (PackageInfo) this.f17420m.get(b6.getPackageName());
                            if (packageInfo2 != null) {
                                ContentValues T6 = this.f17424q.T(fVar2, false, null);
                                if (T6.get("label") != null) {
                                    this.f17424q.L(T6, b6, packageInfo2, this.f17418k);
                                    arrayList4.add(T6);
                                    this.f17424q.getClass();
                                    arrayList5.add(X0.g());
                                    arrayList6.add(new String[]{b6.flattenToString(), this.f17419l});
                                    i7++;
                                }
                            }
                            i7++;
                        }
                    } finally {
                    }
                }
                if (!arrayList4.isEmpty()) {
                    this.f17424q.f17515c.l(arrayList4, arrayList5, arrayList6);
                }
            }
            if (!this.f17421n.isEmpty()) {
                a();
            }
        }
    }
}
