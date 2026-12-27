package y1;

import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: y1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2251c extends Thread {

    /* renamed from: k, reason: collision with root package name */
    public final WeakReference f25122k;

    /* renamed from: l, reason: collision with root package name */
    public final long f25123l;

    /* renamed from: m, reason: collision with root package name */
    public final CountDownLatch f25124m = new CountDownLatch(1);

    /* renamed from: n, reason: collision with root package name */
    public boolean f25125n = false;

    public C2251c(C2250b c2250b, long j6) {
        this.f25122k = new WeakReference(c2250b);
        this.f25123l = j6;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        C2250b c2250b;
        WeakReference weakReference = this.f25122k;
        try {
            if (!this.f25124m.await(this.f25123l, TimeUnit.MILLISECONDS) && (c2250b = (C2250b) weakReference.get()) != null) {
                c2250b.c();
                this.f25125n = true;
            }
        } catch (InterruptedException unused) {
            C2250b c2250b2 = (C2250b) weakReference.get();
            if (c2250b2 != null) {
                c2250b2.c();
                this.f25125n = true;
            }
        }
    }
}
