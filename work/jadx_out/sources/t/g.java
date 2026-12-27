package t;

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
public abstract class g implements W2.a {

    /* renamed from: n, reason: collision with root package name */
    public static final boolean f24086n = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* renamed from: o, reason: collision with root package name */
    public static final Logger f24087o = Logger.getLogger(g.class.getName());

    /* renamed from: p, reason: collision with root package name */
    public static final c2.a f24088p;

    /* renamed from: q, reason: collision with root package name */
    public static final Object f24089q;

    /* renamed from: k, reason: collision with root package name */
    public volatile Object f24090k;

    /* renamed from: l, reason: collision with root package name */
    public volatile c f24091l;

    /* renamed from: m, reason: collision with root package name */
    public volatile f f24092m;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [c2.a] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    static {
        ?? r32;
        try {
            th = null;
            r32 = new d(AtomicReferenceFieldUpdater.newUpdater(f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(f.class, f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g.class, f.class, "m"), AtomicReferenceFieldUpdater.newUpdater(g.class, c.class, "l"), AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "k"));
        } catch (Throwable th) {
            th = th;
            r32 = new Object();
        }
        f24088p = r32;
        if (th != null) {
            f24087o.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f24089q = new Object();
    }

    public static void c(g gVar) {
        f fVar;
        c cVar;
        c cVar2;
        c cVar3;
        do {
            fVar = gVar.f24092m;
        } while (!f24088p.g(gVar, fVar, f.f24083c));
        while (true) {
            cVar = null;
            if (fVar == null) {
                break;
            }
            Thread thread = fVar.f24084a;
            if (thread != null) {
                fVar.f24084a = null;
                LockSupport.unpark(thread);
            }
            fVar = fVar.f24085b;
        }
        do {
            cVar2 = gVar.f24091l;
        } while (!f24088p.e(gVar, cVar2, c.f24074d));
        while (true) {
            cVar3 = cVar;
            cVar = cVar2;
            if (cVar == null) {
                break;
            }
            cVar2 = cVar.f24077c;
            cVar.f24077c = cVar3;
        }
        while (cVar3 != null) {
            c cVar4 = cVar3.f24077c;
            d(cVar3.f24075a, cVar3.f24076b);
            cVar3 = cVar4;
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            f24087o.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object e(Object obj) {
        if (!(obj instanceof C2120a)) {
            if (!(obj instanceof b)) {
                if (obj == f24089q) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((b) obj).f24073a);
        }
        CancellationException cancellationException = ((C2120a) obj).f24072a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public static Object f(g gVar) {
        Object obj;
        boolean z5 = false;
        while (true) {
            try {
                obj = gVar.get();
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
        c cVar = this.f24091l;
        c cVar2 = c.f24074d;
        if (cVar != cVar2) {
            c cVar3 = new c(runnable, executor);
            do {
                cVar3.f24077c = cVar;
                if (f24088p.e(this, cVar, cVar3)) {
                    return;
                } else {
                    cVar = this.f24091l;
                }
            } while (cVar != cVar2);
        }
        d(runnable, executor);
    }

    public final void b(StringBuilder sb) {
        String valueOf;
        try {
            Object f6 = f(this);
            sb.append("SUCCESS, result=[");
            if (f6 == this) {
                valueOf = "this future";
            } else {
                valueOf = String.valueOf(f6);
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
        C2120a c2120a;
        Object obj = this.f24090k;
        if (obj == null) {
            if (f24086n) {
                c2120a = new C2120a(z5, new CancellationException("Future.cancel() was called."));
            } else if (z5) {
                c2120a = C2120a.f24070b;
            } else {
                c2120a = C2120a.f24071c;
            }
            if (f24088p.f(this, obj, c2120a)) {
                c(this);
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String g() {
        if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j6, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j6);
        if (!Thread.interrupted()) {
            Object obj = this.f24090k;
            if (obj != null) {
                return e(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                f fVar = this.f24092m;
                f fVar2 = f.f24083c;
                if (fVar != fVar2) {
                    f fVar3 = new f();
                    do {
                        c2.a aVar = f24088p;
                        aVar.W(fVar3, fVar);
                        if (aVar.g(this, fVar, fVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f24090k;
                                    if (obj2 != null) {
                                        return e(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    h(fVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            h(fVar3);
                        } else {
                            fVar = this.f24092m;
                        }
                    } while (fVar != fVar2);
                }
                return e(this.f24090k);
            }
            while (nanos > 0) {
                Object obj3 = this.f24090k;
                if (obj3 != null) {
                    return e(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String gVar = toString();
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
            throw new TimeoutException(Up.o(str, " for ", gVar));
        }
        throw new InterruptedException();
    }

    public final void h(f fVar) {
        fVar.f24084a = null;
        while (true) {
            f fVar2 = this.f24092m;
            if (fVar2 != f.f24083c) {
                f fVar3 = null;
                while (fVar2 != null) {
                    f fVar4 = fVar2.f24085b;
                    if (fVar2.f24084a != null) {
                        fVar3 = fVar2;
                    } else if (fVar3 != null) {
                        fVar3.f24085b = fVar4;
                        if (fVar3.f24084a == null) {
                            break;
                        }
                    } else if (!f24088p.g(this, fVar2, fVar4)) {
                        break;
                    }
                    fVar2 = fVar4;
                }
                return;
            }
            return;
        }
    }

    public boolean i(Throwable th) {
        th.getClass();
        if (f24088p.f(this, null, new b(th))) {
            c(this);
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f24090k instanceof C2120a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        if (this.f24090k != null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.f24090k instanceof C2120a) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                str = g();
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
            Object obj2 = this.f24090k;
            if (obj2 != null) {
                return e(obj2);
            }
            f fVar = this.f24092m;
            f fVar2 = f.f24083c;
            if (fVar != fVar2) {
                f fVar3 = new f();
                do {
                    c2.a aVar = f24088p;
                    aVar.W(fVar3, fVar);
                    if (aVar.g(this, fVar, fVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f24090k;
                            } else {
                                h(fVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return e(obj);
                    }
                    fVar = this.f24092m;
                } while (fVar != fVar2);
            }
            return e(this.f24090k);
        }
        throw new InterruptedException();
    }
}
