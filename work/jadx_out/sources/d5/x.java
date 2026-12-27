package d5;

import com.google.android.gms.internal.ads.Up;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class x {

    /* renamed from: d, reason: collision with root package name */
    public static final w f21256d = new Object();

    /* renamed from: a, reason: collision with root package name */
    public boolean f21257a;

    /* renamed from: b, reason: collision with root package name */
    public long f21258b;

    /* renamed from: c, reason: collision with root package name */
    public long f21259c;

    public x a() {
        this.f21257a = false;
        return this;
    }

    public x b() {
        this.f21259c = 0L;
        return this;
    }

    public long c() {
        if (this.f21257a) {
            return this.f21258b;
        }
        throw new IllegalStateException("No deadline");
    }

    public x d(long j6) {
        this.f21257a = true;
        this.f21258b = j6;
        return this;
    }

    public boolean e() {
        return this.f21257a;
    }

    public void f() {
        if (!Thread.interrupted()) {
            if (this.f21257a && this.f21258b - System.nanoTime() <= 0) {
                throw new InterruptedIOException("deadline reached");
            }
            return;
        }
        Thread.currentThread().interrupt();
        throw new InterruptedIOException("interrupted");
    }

    public x g(long j6) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (j6 >= 0) {
            if (timeUnit != null) {
                this.f21259c = timeUnit.toNanos(j6);
                return this;
            }
            throw new IllegalArgumentException("unit == null");
        }
        throw new IllegalArgumentException(Up.m("timeout < 0: ", j6));
    }
}
