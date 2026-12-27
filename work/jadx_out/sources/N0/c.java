package N0;

import J0.n;
import android.content.Context;
import androidx.work.impl.constraints.trackers.f;
import androidx.work.impl.constraints.trackers.g;
import androidx.work.impl.constraints.trackers.h;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f2173d = 0;

    /* renamed from: a, reason: collision with root package name */
    public final b f2174a;

    /* renamed from: b, reason: collision with root package name */
    public final O0.b[] f2175b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f2176c;

    static {
        n.e("WorkConstraintsTracker");
    }

    public c(Context context, T0.a aVar, b bVar) {
        Context applicationContext = context.getApplicationContext();
        this.f2174a = bVar;
        this.f2175b = new O0.b[]{new O0.a((androidx.work.impl.constraints.trackers.a) h.m(applicationContext, aVar).f6658k, 0), new O0.a((androidx.work.impl.constraints.trackers.b) h.m(applicationContext, aVar).f6659l, 1), new O0.a((g) h.m(applicationContext, aVar).f6661n, 4), new O0.a((f) h.m(applicationContext, aVar).f6660m, 2), new O0.a((f) h.m(applicationContext, aVar).f6660m, 3), new O0.b((f) h.m(applicationContext, aVar).f6660m), new O0.b((f) h.m(applicationContext, aVar).f6660m)};
        this.f2176c = new Object();
    }

    public final boolean a(String str) {
        synchronized (this.f2176c) {
            try {
                for (O0.b bVar : this.f2175b) {
                    Object obj = bVar.f2297b;
                    if (obj != null && bVar.b(obj) && bVar.f2296a.contains(str)) {
                        n.c().a(new Throwable[0]);
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(ArrayList arrayList) {
        synchronized (this.f2176c) {
            b bVar = this.f2174a;
            if (bVar != null) {
                bVar.d(arrayList);
            }
        }
    }

    public final void c(Collection collection) {
        synchronized (this.f2176c) {
            try {
                for (O0.b bVar : this.f2175b) {
                    if (bVar.f2299d != null) {
                        bVar.f2299d = null;
                        bVar.d(null, bVar.f2297b);
                    }
                }
                for (O0.b bVar2 : this.f2175b) {
                    bVar2.c(collection);
                }
                for (O0.b bVar3 : this.f2175b) {
                    if (bVar3.f2299d != this) {
                        bVar3.f2299d = this;
                        bVar3.d(this, bVar3.f2297b);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.f2176c) {
            try {
                for (O0.b bVar : this.f2175b) {
                    ArrayList arrayList = bVar.f2296a;
                    if (!arrayList.isEmpty()) {
                        arrayList.clear();
                        bVar.f2298c.b(bVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
