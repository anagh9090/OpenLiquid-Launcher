package R0;

/* loaded from: classes.dex */
public final class t implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final u f2905k;

    /* renamed from: l, reason: collision with root package name */
    public final String f2906l;

    public t(u uVar, String str) {
        this.f2905k = uVar;
        this.f2906l = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f2905k.f2910d) {
            try {
                if (((t) this.f2905k.f2908b.remove(this.f2906l)) != null) {
                    s sVar = (s) this.f2905k.f2909c.remove(this.f2906l);
                    if (sVar != null) {
                        int i6 = androidx.work.impl.background.systemalarm.e.f6619t;
                        J0.n.c().a(new Throwable[0]);
                        ((androidx.work.impl.background.systemalarm.e) sVar).f();
                    }
                } else {
                    J0.n.c().a(new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
