package q4;

import h4.C1794a;
import h4.InterfaceC1795b;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes.dex */
public final class m extends AtomicReferenceArray implements Runnable, Callable, InterfaceC1795b {

    /* renamed from: l, reason: collision with root package name */
    public static final Object f23530l = new Object();

    /* renamed from: m, reason: collision with root package name */
    public static final Object f23531m = new Object();

    /* renamed from: n, reason: collision with root package name */
    public static final Object f23532n = new Object();

    /* renamed from: o, reason: collision with root package name */
    public static final Object f23533o = new Object();

    /* renamed from: k, reason: collision with root package name */
    public final Object f23534k;

    public m(Runnable runnable, C1794a c1794a) {
        super(3);
        this.f23534k = runnable;
        lazySet(0, c1794a);
    }

    public final void a(Future future) {
        Object obj;
        do {
            obj = get(1);
            if (obj != f23533o) {
                if (obj == f23531m) {
                    future.cancel(false);
                    return;
                } else if (obj == f23532n) {
                    future.cancel(true);
                    return;
                }
            } else {
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // h4.InterfaceC1795b
    public final void b() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        boolean z5;
        while (true) {
            Object obj6 = get(1);
            obj = f23533o;
            if (obj6 == obj || obj6 == (obj4 = f23531m) || obj6 == (obj5 = f23532n)) {
                break;
            }
            if (get(2) != Thread.currentThread()) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                obj4 = obj5;
            }
            if (compareAndSet(1, obj6, obj4)) {
                if (obj6 != null) {
                    ((Future) obj6).cancel(z5);
                }
            }
        }
        do {
            obj2 = get(0);
            if (obj2 == obj || obj2 == (obj3 = f23530l) || obj2 == null) {
                return;
            }
        } while (!compareAndSet(0, obj2, obj3));
        ((C1794a) obj2).f(this);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        run();
        return null;
    }

    @Override // h4.InterfaceC1795b
    public final boolean e() {
        Object obj = get(0);
        if (obj != f23530l && obj != f23533o) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, java.lang.Runnable] */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        boolean compareAndSet;
        Object obj2;
        Object obj3;
        Object obj4 = f23532n;
        Object obj5 = f23531m;
        Object obj6 = f23530l;
        Object obj7 = f23533o;
        lazySet(2, Thread.currentThread());
        try {
            this.f23534k.run();
        } finally {
            try {
                lazySet(2, null);
                obj2 = get(0);
                if (obj2 != obj6) {
                    ((C1794a) obj2).f(this);
                }
                do {
                    obj3 = get(1);
                    if (obj3 != obj5) {
                        return;
                    } else {
                        return;
                    }
                } while (!compareAndSet(1, obj3, obj7));
            } catch (Throwable th) {
                do {
                    if (obj == obj5 || obj == obj4) {
                        break;
                    }
                } while (!compareAndSet);
            }
        }
        lazySet(2, null);
        obj2 = get(0);
        if (obj2 != obj6 && compareAndSet(0, obj2, obj7) && obj2 != null) {
            ((C1794a) obj2).f(this);
        }
        do {
            obj3 = get(1);
            if (obj3 != obj5 || obj3 == obj4) {
                return;
            }
        } while (!compareAndSet(1, obj3, obj7));
    }
}
