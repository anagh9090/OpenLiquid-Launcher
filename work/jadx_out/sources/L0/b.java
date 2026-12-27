package L0;

import A1.d;
import J0.n;
import K0.c;
import K0.m;
import Q0.i;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import f5.h;
import g2.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class b implements c, N0.b, K0.a {

    /* renamed from: k, reason: collision with root package name */
    public final Context f2047k;

    /* renamed from: l, reason: collision with root package name */
    public final m f2048l;

    /* renamed from: m, reason: collision with root package name */
    public final N0.c f2049m;

    /* renamed from: o, reason: collision with root package name */
    public final a f2051o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2052p;

    /* renamed from: r, reason: collision with root package name */
    public Boolean f2054r;

    /* renamed from: n, reason: collision with root package name */
    public final HashSet f2050n = new HashSet();

    /* renamed from: q, reason: collision with root package name */
    public final Object f2053q = new Object();

    static {
        n.e("GreedyScheduler");
    }

    public b(Context context, J0.b bVar, e eVar, m mVar) {
        this.f2047k = context;
        this.f2048l = mVar;
        this.f2049m = new N0.c(context, eVar, this);
        this.f2051o = new a(this, bVar.e);
    }

    @Override // K0.a
    public final void a(String str, boolean z5) {
        synchronized (this.f2053q) {
            try {
                Iterator it = this.f2050n.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    i iVar = (i) it.next();
                    if (iVar.f2676a.equals(str)) {
                        n.c().a(new Throwable[0]);
                        this.f2050n.remove(iVar);
                        this.f2049m.c(this.f2050n);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // K0.c
    public final void b(String str) {
        Runnable runnable;
        Boolean bool = this.f2054r;
        m mVar = this.f2048l;
        if (bool == null) {
            this.f2054r = Boolean.valueOf(R0.i.a(this.f2047k, mVar.f1845l));
        }
        if (!this.f2054r.booleanValue()) {
            n.c().d(new Throwable[0]);
            return;
        }
        if (!this.f2052p) {
            mVar.f1849p.b(this);
            this.f2052p = true;
        }
        n.c().a(new Throwable[0]);
        a aVar = this.f2051o;
        if (aVar != null && (runnable = (Runnable) aVar.f2046c.remove(str)) != null) {
            ((Handler) aVar.f2045b.f21401l).removeCallbacks(runnable);
        }
        mVar.e0(str);
    }

    @Override // K0.c
    public final void c(i... iVarArr) {
        if (this.f2054r == null) {
            this.f2054r = Boolean.valueOf(R0.i.a(this.f2047k, this.f2048l.f1845l));
        }
        if (!this.f2054r.booleanValue()) {
            n.c().d(new Throwable[0]);
            return;
        }
        if (!this.f2052p) {
            this.f2048l.f1849p.b(this);
            this.f2052p = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (i iVar : iVarArr) {
            long a6 = iVar.a();
            long currentTimeMillis = System.currentTimeMillis();
            if (iVar.f2677b == 1) {
                if (currentTimeMillis < a6) {
                    a aVar = this.f2051o;
                    if (aVar != null) {
                        HashMap hashMap = aVar.f2046c;
                        Runnable runnable = (Runnable) hashMap.remove(iVar.f2676a);
                        h hVar = aVar.f2045b;
                        if (runnable != null) {
                            ((Handler) hVar.f21401l).removeCallbacks(runnable);
                        }
                        d dVar = new d(aVar, iVar, 11, false);
                        hashMap.put(iVar.f2676a, dVar);
                        ((Handler) hVar.f21401l).postDelayed(dVar, iVar.a() - System.currentTimeMillis());
                    }
                } else if (iVar.b()) {
                    int i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 23 && iVar.f2683j.f1754c) {
                        n c6 = n.c();
                        iVar.toString();
                        c6.a(new Throwable[0]);
                    } else if (i6 >= 24 && iVar.f2683j.f1757h.f1760a.size() > 0) {
                        n c7 = n.c();
                        iVar.toString();
                        c7.a(new Throwable[0]);
                    } else {
                        hashSet.add(iVar);
                        hashSet2.add(iVar.f2676a);
                    }
                } else {
                    n.c().a(new Throwable[0]);
                    this.f2048l.d0(iVar.f2676a, null);
                }
            }
        }
        synchronized (this.f2053q) {
            try {
                if (!hashSet.isEmpty()) {
                    n c8 = n.c();
                    TextUtils.join(",", hashSet2);
                    c8.a(new Throwable[0]);
                    this.f2050n.addAll(hashSet);
                    this.f2049m.c(this.f2050n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // N0.b
    public final void d(ArrayList arrayList) {
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            n.c().a(new Throwable[0]);
            this.f2048l.e0((String) obj);
        }
    }

    @Override // N0.b
    public final void e(List list) {
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            n.c().a(new Throwable[0]);
            this.f2048l.d0((String) obj, null);
        }
    }

    @Override // K0.c
    public final boolean f() {
        return false;
    }
}
