package q4;

import c1.C0227a;
import com.google.android.gms.internal.ads.Up;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class k extends AtomicLong implements ThreadFactory {

    /* renamed from: k, reason: collision with root package name */
    public final String f23523k;

    /* renamed from: l, reason: collision with root package name */
    public final int f23524l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f23525m;

    public k(String str) {
        this(5, str, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread;
        String str = this.f23523k + '-' + incrementAndGet();
        if (this.f23525m) {
            thread = new C0227a(runnable, str);
        } else {
            thread = new Thread(runnable, str);
        }
        thread.setPriority(this.f23524l);
        thread.setDaemon(true);
        return thread;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        return Up.q(new StringBuilder("RxThreadFactory["), this.f23523k, "]");
    }

    public k(int i6, String str, boolean z5) {
        this.f23523k = str;
        this.f23524l = i6;
        this.f23525m = z5;
    }
}
