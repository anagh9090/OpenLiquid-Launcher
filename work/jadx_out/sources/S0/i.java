package S0;

import com.google.android.gms.internal.ads.Up;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class i implements W2.a {

    /* renamed from: n, reason: collision with root package name */
    public static final boolean f3036n = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: o, reason: collision with root package name */
    public static final Logger f3037o = Logger.getLogger(i.class.getName());

    /* renamed from: p, reason: collision with root package name */
    public static final com.bumptech.glide.e f3038p;

    /* renamed from: q, reason: collision with root package name */
    public static final Object f3039q;

    /* renamed from: k, reason: collision with root package name */
    public volatile Object f3040k;

    /* renamed from: l, reason: collision with root package name */
    public volatile d f3041l;

    /* renamed from: m, reason: collision with root package name */
    public volatile h f3042m;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.bumptech.glide.e] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    static {
        ?? r32;
        try {
            th = null;
            r32 = new e(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(i.class, h.class, "m"), AtomicReferenceFieldUpdater.newUpdater(i.class, d.class, "l"), AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "k"));
        } catch (Throwable th) {
            th = th;
            r32 = new Object();
        }
        f3038p = r32;
        if (th != null) {
            f3037o.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f3039q = new Object();
    }

    public static void c(i iVar) {
        d dVar;
        d dVar2;
        d dVar3 = null;
        while (true) {
            h hVar = iVar.f3042m;
            if (f3038p.d(iVar, hVar, h.f3033c)) {
                while (hVar != null) {
                    Thread thread = hVar.f3034a;
                    if (thread != null) {
                        hVar.f3034a = null;
                        LockSupport.unpark(thread);
                    }
                    hVar = hVar.f3035b;
                }
                do {
                    dVar = iVar.f3041l;
                } while (!f3038p.b(iVar, dVar, d.f3024d));
                while (true) {
                    dVar2 = dVar3;
                    dVar3 = dVar;
                    if (dVar3 == null) {
                        break;
                    }
                    dVar = dVar3.f3027c;
                    dVar3.f3027c = dVar2;
                }
                while (dVar2 != null) {
                    dVar3 = dVar2.f3027c;
                    Runnable runnable = dVar2.f3025a;
                    if (runnable instanceof f) {
                        f fVar = (f) runnable;
                        iVar = fVar.f3031k;
                        if (iVar.f3040k == fVar) {
                            if (f3038p.c(iVar, fVar, f(fVar.f3032l))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        d(runnable, dVar2.f3026b);
                    }
                    dVar2 = dVar3;
                }
                return;
            }
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            f3037o.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object e(Object obj) {
        if (!(obj instanceof a)) {
            if (!(obj instanceof c)) {
                if (obj == f3039q) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((c) obj).f3023a);
        }
        CancellationException cancellationException = ((a) obj).f3020b;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public static Object f(W2.a aVar) {
        if (aVar instanceof i) {
            Object obj = ((i) aVar).f3040k;
            if (obj instanceof a) {
                a aVar2 = (a) obj;
                if (aVar2.f3019a) {
                    if (aVar2.f3020b != null) {
                        return new a(false, aVar2.f3020b);
                    }
                    return a.f3018d;
                }
                return obj;
            }
            return obj;
        }
        boolean isCancelled = aVar.isCancelled();
        if ((!f3036n) & isCancelled) {
            return a.f3018d;
        }
        try {
            Object g = g(aVar);
            if (g == null) {
                return f3039q;
            }
            return g;
        } catch (CancellationException e) {
            if (!isCancelled) {
                return new c(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + aVar, e));
            }
            return new a(false, e);
        } catch (ExecutionException e4) {
            return new c(e4.getCause());
        } catch (Throwable th) {
            return new c(th);
        }
    }

    public static Object g(W2.a aVar) {
        Object obj;
        boolean z5 = false;
        while (true) {
            try {
                obj = aVar.get();
                break;
            } catch (InterruptedException unused) {
                z5 = true;
            } catch (Throwable th) {
                if (z5) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    @Override // W2.a
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        d dVar = this.f3041l;
        d dVar2 = d.f3024d;
        if (dVar != dVar2) {
            d dVar3 = new d(runnable, executor);
            do {
                dVar3.f3027c = dVar;
                if (f3038p.b(this, dVar, dVar3)) {
                    return;
                } else {
                    dVar = this.f3041l;
                }
            } while (dVar != dVar2);
        }
        d(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        String valueOf;
        try {
            Object g = g(this);
            sb.append("SUCCESS, result=[");
            if (g == this) {
                valueOf = "this future";
            } else {
                valueOf = String.valueOf(g);
            }
            sb.append(valueOf);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e4) {
            sb.append("FAILURE, cause=[");
            sb.append(e4.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        boolean z6;
        a aVar;
        boolean z7;
        Object obj = this.f3040k;
        if (obj == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!(z6 | (obj instanceof f))) {
            return false;
        }
        if (f3036n) {
            aVar = new a(z5, new CancellationException("Future.cancel() was called."));
        } else if (z5) {
            aVar = a.f3017c;
        } else {
            aVar = a.f3018d;
        }
        boolean z8 = false;
        i iVar = this;
        while (true) {
            if (f3038p.c(iVar, obj, aVar)) {
                c(iVar);
                if (!(obj instanceof f)) {
                    break;
                }
                W2.a aVar2 = ((f) obj).f3032l;
                if (aVar2 instanceof i) {
                    iVar = (i) aVar2;
                    obj = iVar.f3040k;
                    if (obj == null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (!z7 && !(obj instanceof f)) {
                        break;
                    }
                    z8 = true;
                } else {
                    aVar2.cancel(z5);
                    break;
                }
            } else {
                obj = iVar.f3040k;
                if (!(obj instanceof f)) {
                    return z8;
                }
            }
        }
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j6, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j6);
        if (!Thread.interrupted()) {
            Object obj = this.f3040k;
            if ((obj != null) & (!(obj instanceof f))) {
                return e(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                h hVar = this.f3042m;
                h hVar2 = h.f3033c;
                if (hVar != hVar2) {
                    h hVar3 = new h();
                    do {
                        com.bumptech.glide.e eVar = f3038p;
                        eVar.O(hVar3, hVar);
                        if (eVar.d(this, hVar, hVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f3040k;
                                    if ((obj2 != null) & (!(obj2 instanceof f))) {
                                        return e(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    i(hVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            i(hVar3);
                        } else {
                            hVar = this.f3042m;
                        }
                    } while (hVar != hVar2);
                }
                return e(this.f3040k);
            }
            while (nanos > 0) {
                Object obj3 = this.f3040k;
                if ((obj3 != null) & (!(obj3 instanceof f))) {
                    return e(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String iVar = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j6 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String n2 = Up.n(str, " (plus ");
                long j7 = -nanos;
                long convert = timeUnit.convert(j7, TimeUnit.NANOSECONDS);
                long nanos2 = j7 - timeUnit.toNanos(convert);
                boolean z5 = convert == 0 || nanos2 > 1000;
                if (convert > 0) {
                    String str2 = n2 + convert + " " + lowerCase;
                    if (z5) {
                        str2 = Up.n(str2, ",");
                    }
                    n2 = Up.n(str2, " ");
                }
                if (z5) {
                    n2 = n2 + nanos2 + " nanoseconds ";
                }
                str = Up.n(n2, "delay)");
            }
            if (isDone()) {
                throw new TimeoutException(Up.n(str, " but future completed as timeout expired"));
            }
            throw new TimeoutException(Up.o(str, " for ", iVar));
        }
        throw new InterruptedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String h() {
        String valueOf;
        Object obj = this.f3040k;
        if (obj instanceof f) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            W2.a aVar = ((f) obj).f3032l;
            if (aVar == this) {
                valueOf = "this future";
            } else {
                valueOf = String.valueOf(aVar);
            }
            return Up.q(sb, valueOf, "]");
        }
        if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
        return null;
    }

    public final void i(h hVar) {
        hVar.f3034a = null;
        while (true) {
            h hVar2 = this.f3042m;
            if (hVar2 != h.f3033c) {
                h hVar3 = null;
                while (hVar2 != null) {
                    h hVar4 = hVar2.f3035b;
                    if (hVar2.f3034a != null) {
                        hVar3 = hVar2;
                    } else if (hVar3 != null) {
                        hVar3.f3035b = hVar4;
                        if (hVar3.f3034a == null) {
                            break;
                        }
                    } else if (!f3038p.d(this, hVar2, hVar4)) {
                        break;
                    }
                    hVar2 = hVar4;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f3040k instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        boolean z5;
        if (this.f3040k != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        return (!(r0 instanceof f)) & z5;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f3040k instanceof a) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                str = h();
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(str);
                sb.append("]");
            } else if (isDone()) {
                b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f3040k;
            if ((obj2 != null) & (!(obj2 instanceof f))) {
                return e(obj2);
            }
            h hVar = this.f3042m;
            h hVar2 = h.f3033c;
            if (hVar != hVar2) {
                h hVar3 = new h();
                do {
                    com.bumptech.glide.e eVar = f3038p;
                    eVar.O(hVar3, hVar);
                    if (eVar.d(this, hVar, hVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f3040k;
                            } else {
                                i(hVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f))));
                        return e(obj);
                    }
                    hVar = this.f3042m;
                } while (hVar != hVar2);
            }
            return e(this.f3040k);
        }
        throw new InterruptedException();
    }
}
