package com.google.android.gms.internal.ads;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.ads.vv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1368vv extends AbstractC0712gw implements W2.a {

    /* renamed from: n, reason: collision with root package name */
    public static final boolean f15076n;

    /* renamed from: o, reason: collision with root package name */
    public static final Z0.l f15077o;

    /* renamed from: p, reason: collision with root package name */
    public static final Ct f15078p;

    /* renamed from: q, reason: collision with root package name */
    public static final Object f15079q;

    /* renamed from: k, reason: collision with root package name */
    public volatile Object f15080k;

    /* renamed from: l, reason: collision with root package name */
    public volatile C0973mv f15081l;

    /* renamed from: m, reason: collision with root package name */
    public volatile C1324uv f15082m;

    static {
        boolean z5;
        Ct ct;
        Throwable th;
        Throwable th2;
        int i6 = 8;
        try {
            z5 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z5 = false;
        }
        f15076n = z5;
        f15077o = new Z0.l(AbstractC1368vv.class);
        try {
            ct = new Ct(i6);
            th = null;
            th2 = null;
        } catch (Error | Exception e) {
            try {
                th2 = e;
                ct = new C1017nv(AtomicReferenceFieldUpdater.newUpdater(C1324uv.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(C1324uv.class, C1324uv.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1368vv.class, C1324uv.class, "m"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1368vv.class, C0973mv.class, "l"), AtomicReferenceFieldUpdater.newUpdater(AbstractC1368vv.class, Object.class, "k"));
                th = null;
            } catch (Error | Exception e4) {
                ct = new Ct(i6);
                th = e4;
                th2 = e;
            }
        }
        f15078p = ct;
        if (th != null) {
            Z0.l lVar = f15077o;
            Logger b2 = lVar.b();
            Level level = Level.SEVERE;
            b2.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            lVar.b().logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        f15079q = new Object();
    }

    public static final Object c(Object obj) {
        if (!(obj instanceof C0885kv)) {
            if (!(obj instanceof C0929lv)) {
                if (obj == f15079q) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((C0929lv) obj).f13050a);
        }
        RuntimeException runtimeException = ((C0885kv) obj).f12858b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object h(W2.a aVar) {
        Throwable b2;
        if (aVar instanceof InterfaceC1149qv) {
            Object obj = ((AbstractC1368vv) aVar).f15080k;
            if (obj instanceof C0885kv) {
                C0885kv c0885kv = (C0885kv) obj;
                if (c0885kv.f12857a) {
                    RuntimeException runtimeException = c0885kv.f12858b;
                    obj = runtimeException != null ? new C0885kv(false, runtimeException) : C0885kv.f12856d;
                }
            }
            Objects.requireNonNull(obj);
            return obj;
        }
        if ((aVar instanceof AbstractC0712gw) && (b2 = ((AbstractC0712gw) aVar).b()) != null) {
            return new C0929lv(b2);
        }
        boolean isCancelled = aVar.isCancelled();
        if ((!f15076n) & isCancelled) {
            C0885kv c0885kv2 = C0885kv.f12856d;
            Objects.requireNonNull(c0885kv2);
            return c0885kv2;
        }
        try {
            try {
                try {
                    Object i6 = i(aVar);
                    if (isCancelled) {
                        return new C0885kv(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(aVar))));
                    }
                    if (i6 == null) {
                        return f15079q;
                    }
                    return i6;
                } catch (Error | Exception e) {
                    e = e;
                    return new C0929lv(e);
                }
            } catch (Error e4) {
                e = e4;
                return new C0929lv(e);
            }
        } catch (CancellationException e6) {
            if (!isCancelled) {
                return new C0929lv(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(aVar)), e6));
            }
            return new C0885kv(false, e6);
        } catch (ExecutionException e7) {
            if (isCancelled) {
                return new C0885kv(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(aVar)), e7));
            }
            return new C0929lv(e7.getCause());
        }
    }

    public static Object i(W2.a aVar) {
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

    public static void o(AbstractC1368vv abstractC1368vv, boolean z5) {
        C0973mv c0973mv = null;
        while (true) {
            for (C1324uv x2 = f15078p.x(abstractC1368vv); x2 != null; x2 = x2.f14912b) {
                Thread thread = x2.f14911a;
                if (thread != null) {
                    x2.f14911a = null;
                    LockSupport.unpark(thread);
                }
            }
            if (z5) {
                abstractC1368vv.j();
            }
            abstractC1368vv.e();
            C0973mv c0973mv2 = c0973mv;
            C0973mv e = f15078p.e(abstractC1368vv);
            C0973mv c0973mv3 = c0973mv2;
            while (e != null) {
                C0973mv c0973mv4 = e.f13179c;
                e.f13179c = c0973mv3;
                c0973mv3 = e;
                e = c0973mv4;
            }
            while (c0973mv3 != null) {
                c0973mv = c0973mv3.f13179c;
                Runnable runnable = c0973mv3.f13177a;
                Objects.requireNonNull(runnable);
                if (runnable instanceof RunnableC1061ov) {
                    RunnableC1061ov runnableC1061ov = (RunnableC1061ov) runnable;
                    abstractC1368vv = runnableC1061ov.f13476k;
                    if (abstractC1368vv.f15080k == runnableC1061ov) {
                        if (f15078p.R(abstractC1368vv, runnableC1061ov, h(runnableC1061ov.f13477l))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = c0973mv3.f13178b;
                    Objects.requireNonNull(executor);
                    p(runnable, executor);
                }
                c0973mv3 = c0973mv;
            }
            return;
            z5 = false;
        }
    }

    public static void p(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            f15077o.b().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e);
        }
    }

    public void a(Runnable runnable, Executor executor) {
        C0973mv c0973mv;
        C0973mv c0973mv2;
        Ct.K(runnable, "Runnable was null.");
        Ct.K(executor, "Executor was null.");
        if (!isDone() && (c0973mv = this.f15081l) != (c0973mv2 = C0973mv.f13176d)) {
            C0973mv c0973mv3 = new C0973mv(runnable, executor);
            do {
                c0973mv3.f13179c = c0973mv;
                if (f15078p.P(this, c0973mv, c0973mv3)) {
                    return;
                } else {
                    c0973mv = this.f15081l;
                }
            } while (c0973mv != c0973mv2);
        }
        p(runnable, executor);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0712gw
    public final Throwable b() {
        if (this instanceof InterfaceC1149qv) {
            Object obj = this.f15080k;
            if (obj instanceof C0929lv) {
                return ((C0929lv) obj).f13050a;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean cancel(boolean z5) {
        boolean z6;
        C0885kv c0885kv;
        boolean z7;
        Object obj = this.f15080k;
        boolean z8 = obj instanceof RunnableC1061ov;
        if (obj == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!(z8 | z6)) {
            return false;
        }
        if (f15076n) {
            c0885kv = new C0885kv(z5, new CancellationException("Future.cancel() was called."));
        } else {
            if (z5) {
                c0885kv = C0885kv.f12855c;
            } else {
                c0885kv = C0885kv.f12856d;
            }
            Objects.requireNonNull(c0885kv);
        }
        boolean z9 = false;
        AbstractC1368vv abstractC1368vv = this;
        while (true) {
            if (f15078p.R(abstractC1368vv, obj, c0885kv)) {
                o(abstractC1368vv, z5);
                if (!(obj instanceof RunnableC1061ov)) {
                    break;
                }
                W2.a aVar = ((RunnableC1061ov) obj).f13477l;
                if (aVar instanceof InterfaceC1149qv) {
                    abstractC1368vv = (AbstractC1368vv) aVar;
                    obj = abstractC1368vv.f15080k;
                    if (obj == null) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (!z7 && !(obj instanceof RunnableC1061ov)) {
                        break;
                    }
                    z9 = true;
                } else {
                    aVar.cancel(z5);
                    break;
                }
            } else {
                obj = abstractC1368vv.f15080k;
                if (!(obj instanceof RunnableC1061ov)) {
                    return z9;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String d() {
        if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        }
        return null;
    }

    public void e() {
    }

    public boolean f(Object obj) {
        if (obj == null) {
            obj = f15079q;
        }
        if (!f15078p.R(this, null, obj)) {
            return false;
        }
        o(this, false);
        return true;
    }

    public boolean g(Throwable th) {
        th.getClass();
        if (!f15078p.R(this, null, new C0929lv(th))) {
            return false;
        }
        o(this, false);
        return true;
    }

    public Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f15080k;
            if ((obj2 != null) & (!(obj2 instanceof RunnableC1061ov))) {
                return c(obj2);
            }
            C1324uv c1324uv = this.f15082m;
            C1324uv c1324uv2 = C1324uv.f14910c;
            if (c1324uv != c1324uv2) {
                C1324uv c1324uv3 = new C1324uv();
                do {
                    Ct ct = f15078p;
                    ct.I(c1324uv3, c1324uv);
                    if (ct.U(this, c1324uv, c1324uv3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f15080k;
                            } else {
                                q(c1324uv3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof RunnableC1061ov))));
                        return c(obj);
                    }
                    c1324uv = this.f15082m;
                } while (c1324uv != c1324uv2);
            }
            Object obj3 = this.f15080k;
            Objects.requireNonNull(obj3);
            return c(obj3);
        }
        throw new InterruptedException();
    }

    public boolean isCancelled() {
        return this.f15080k instanceof C0885kv;
    }

    public boolean isDone() {
        return (this.f15080k != null) & (!(r0 instanceof RunnableC1061ov));
    }

    public void j() {
    }

    public final void k(Future future) {
        boolean z5;
        if (future != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 & (this.f15080k instanceof C0885kv)) {
            future.cancel(m());
        }
    }

    public final void l(W2.a aVar) {
        C0929lv c0929lv;
        aVar.getClass();
        Object obj = this.f15080k;
        if (obj == null) {
            if (aVar.isDone()) {
                if (f15078p.R(this, null, h(aVar))) {
                    o(this, false);
                    return;
                }
                return;
            }
            RunnableC1061ov runnableC1061ov = new RunnableC1061ov(this, aVar);
            if (f15078p.R(this, null, runnableC1061ov)) {
                try {
                    aVar.a(runnableC1061ov, Lv.f9260k);
                    return;
                } catch (Throwable th) {
                    try {
                        c0929lv = new C0929lv(th);
                    } catch (Error | Exception unused) {
                        c0929lv = C0929lv.f13049b;
                    }
                    f15078p.R(this, runnableC1061ov, c0929lv);
                    return;
                }
            }
            obj = this.f15080k;
        }
        if (obj instanceof C0885kv) {
            aVar.cancel(((C0885kv) obj).f12857a);
        }
    }

    public final boolean m() {
        Object obj = this.f15080k;
        if ((obj instanceof C0885kv) && ((C0885kv) obj).f12857a) {
            return true;
        }
        return false;
    }

    public final void n(StringBuilder sb) {
        try {
            Object i6 = i(this);
            sb.append("SUCCESS, result=[");
            if (i6 == null) {
                sb.append("null");
            } else if (i6 == this) {
                sb.append("this future");
            } else {
                sb.append(i6.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(i6)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e) {
            sb.append("FAILURE, cause=[");
            sb.append(e.getCause());
            sb.append("]");
        } catch (Exception e4) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e4.getClass());
            sb.append(" thrown from get()]");
        }
    }

    public final void q(C1324uv c1324uv) {
        c1324uv.f14911a = null;
        while (true) {
            C1324uv c1324uv2 = this.f15082m;
            if (c1324uv2 != C1324uv.f14910c) {
                C1324uv c1324uv3 = null;
                while (c1324uv2 != null) {
                    C1324uv c1324uv4 = c1324uv2.f14912b;
                    if (c1324uv2.f14911a != null) {
                        c1324uv3 = c1324uv2;
                    } else if (c1324uv3 != null) {
                        c1324uv3.f14912b = c1324uv4;
                        if (c1324uv3.f14911a == null) {
                            break;
                        }
                    } else if (!f15078p.U(this, c1324uv2, c1324uv4)) {
                        break;
                    }
                    c1324uv2 = c1324uv4;
                }
                return;
            }
            return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String concat;
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            n(sb);
        } else {
            int length = sb.length();
            sb.append("PENDING");
            Object obj = this.f15080k;
            if (obj instanceof RunnableC1061ov) {
                sb.append(", setFuture=[");
                W2.a aVar = ((RunnableC1061ov) obj).f13477l;
                try {
                    if (aVar == this) {
                        sb.append("this future");
                    } else {
                        sb.append(aVar);
                    }
                } catch (Exception e) {
                    e = e;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                    sb.append("]");
                    if (isDone()) {
                    }
                    sb.append("]");
                    return sb.toString();
                } catch (StackOverflowError e4) {
                    e = e4;
                    sb.append("Exception thrown from implementation: ");
                    sb.append(e.getClass());
                    sb.append("]");
                    if (isDone()) {
                    }
                    sb.append("]");
                    return sb.toString();
                }
                sb.append("]");
            } else {
                try {
                    concat = d();
                    if (At.k(concat)) {
                        concat = null;
                    }
                } catch (Exception | StackOverflowError e6) {
                    concat = "Exception thrown from implementation: ".concat(String.valueOf(e6.getClass()));
                }
                if (concat != null) {
                    sb.append(", info=[");
                    sb.append(concat);
                    sb.append("]");
                }
            }
            if (isDone()) {
                sb.delete(length, sb.length());
                n(sb);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public Object get(long j6, TimeUnit timeUnit) {
        long j7;
        boolean z5;
        long nanos = timeUnit.toNanos(j6);
        if (!Thread.interrupted()) {
            Object obj = this.f15080k;
            if ((obj != null) & (!(obj instanceof RunnableC1061ov))) {
                return c(obj);
            }
            long j8 = 0;
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                C1324uv c1324uv = this.f15082m;
                C1324uv c1324uv2 = C1324uv.f14910c;
                if (c1324uv != c1324uv2) {
                    C1324uv c1324uv3 = new C1324uv();
                    z5 = true;
                    while (true) {
                        Ct ct = f15078p;
                        ct.I(c1324uv3, c1324uv);
                        if (ct.U(this, c1324uv, c1324uv3)) {
                            j7 = j8;
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f15080k;
                                    if ((obj2 != null) & (!(obj2 instanceof RunnableC1061ov))) {
                                        return c(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    q(c1324uv3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            q(c1324uv3);
                        } else {
                            long j9 = j8;
                            c1324uv = this.f15082m;
                            if (c1324uv == c1324uv2) {
                                break;
                            }
                            j8 = j9;
                        }
                    }
                }
                Object obj3 = this.f15080k;
                Objects.requireNonNull(obj3);
                return c(obj3);
            }
            j7 = 0;
            z5 = true;
            while (nanos > j7) {
                Object obj4 = this.f15080k;
                if ((obj4 != null) & (!(obj4 instanceof RunnableC1061ov))) {
                    return c(obj4);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String abstractC1368vv = toString();
            String obj5 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj5.toLowerCase(locale);
            String str = "Waited " + j6 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < j7) {
                String concat = str.concat(" (plus ");
                long j10 = -nanos;
                long convert = timeUnit.convert(j10, TimeUnit.NANOSECONDS);
                long nanos2 = j10 - timeUnit.toNanos(convert);
                if (convert != j7 && nanos2 <= 1000) {
                    z5 = false;
                }
                if (convert > j7) {
                    String str2 = concat + convert + " " + lowerCase;
                    if (z5) {
                        str2 = str2.concat(",");
                    }
                    concat = str2.concat(" ");
                }
                if (z5) {
                    concat = concat + nanos2 + " nanoseconds ";
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(Up.o(str, " for ", abstractC1368vv));
        }
        throw new InterruptedException();
    }
}
