package f5;

import P4.C0104l;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* loaded from: classes.dex */
public final class f extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final g2.g f21396a;

    /* renamed from: b, reason: collision with root package name */
    public final int f21397b;

    /* renamed from: c, reason: collision with root package name */
    public final d f21398c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f21399d;

    public f(d dVar, Looper looper) {
        super(looper);
        this.f21398c = dVar;
        this.f21397b = 10;
        this.f21396a = new g2.g(20);
    }

    public final void a(n nVar, Object obj) {
        i a6 = i.a(nVar, obj);
        synchronized (this) {
            try {
                this.f21396a.B(a6);
                if (!this.f21399d) {
                    this.f21399d = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new C0104l("Could not send handler message", 8);
                    }
                }
            } finally {
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            long uptimeMillis = SystemClock.uptimeMillis();
            do {
                i Q5 = this.f21396a.Q();
                if (Q5 == null) {
                    synchronized (this) {
                        Q5 = this.f21396a.Q();
                        if (Q5 == null) {
                            this.f21399d = false;
                            return;
                        }
                    }
                }
                this.f21398c.c(Q5);
            } while (SystemClock.uptimeMillis() - uptimeMillis < this.f21397b);
            if (sendMessage(obtainMessage())) {
                this.f21399d = true;
                return;
            }
            throw new C0104l("Could not send handler message", 8);
        } catch (Throwable th) {
            this.f21399d = false;
            throw th;
        }
    }
}
