package k2;

import android.os.SystemClock;

/* loaded from: classes.dex */
public abstract class o implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final long f22039k;

    /* renamed from: l, reason: collision with root package name */
    public final long f22040l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f22041m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ r f22042n;

    public o(r rVar, boolean z5) {
        this.f22042n = rVar;
        rVar.f22049b.getClass();
        this.f22039k = System.currentTimeMillis();
        rVar.f22049b.getClass();
        this.f22040l = SystemClock.elapsedRealtime();
        this.f22041m = z5;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        r rVar = this.f22042n;
        if (rVar.f22052f) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e) {
            rVar.a(e, false, this.f22041m);
            b();
        }
    }

    public void b() {
    }
}
