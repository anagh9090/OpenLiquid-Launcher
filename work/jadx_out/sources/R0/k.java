package R0;

import androidx.work.impl.WorkDatabase;

/* loaded from: classes.dex */
public final class k implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final K0.m f2878k;

    /* renamed from: l, reason: collision with root package name */
    public final String f2879l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f2880m;

    static {
        J0.n.e("StopWorkRunnable");
    }

    public k(K0.m mVar, String str, boolean z5) {
        this.f2878k = mVar;
        this.f2879l = str;
        this.f2880m = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean containsKey;
        K0.m mVar = this.f2878k;
        WorkDatabase workDatabase = mVar.f1846m;
        K0.b bVar = mVar.f1849p;
        Q0.j t5 = workDatabase.t();
        workDatabase.c();
        try {
            String str = this.f2879l;
            synchronized (bVar.f1821u) {
                containsKey = bVar.f1816p.containsKey(str);
            }
            if (this.f2880m) {
                this.f2878k.f1849p.j(this.f2879l);
            } else {
                if (!containsKey && t5.e(this.f2879l) == 2) {
                    t5.l(1, this.f2879l);
                }
                this.f2878k.f1849p.k(this.f2879l);
            }
            J0.n.c().a(new Throwable[0]);
            workDatabase.m();
            workDatabase.j();
        } catch (Throwable th) {
            workDatabase.j();
            throw th;
        }
    }
}
