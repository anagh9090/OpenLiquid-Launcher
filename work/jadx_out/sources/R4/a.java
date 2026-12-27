package R4;

import B1.C0016f0;
import P4.AbstractC0108p;
import P4.AbstractC0111t;
import P4.C0102j;
import P4.C0109q;
import P4.E;
import P4.M;
import P4.V;
import P4.a0;
import P4.b0;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import k0.AbstractC1854a;
import w4.C2209f;
import y4.InterfaceC2257c;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0016f0 f2965a = new C0016f0("NO_DECISION");

    /* renamed from: b, reason: collision with root package name */
    public static final C0016f0 f2966b = new C0016f0("UNDEFINED");

    /* renamed from: c, reason: collision with root package name */
    public static final C0016f0 f2967c = new C0016f0("REUSABLE_CLAIMED");

    /* renamed from: d, reason: collision with root package name */
    public static final C0016f0 f2968d = new C0016f0("CONDITION_FALSE");
    public static final C0016f0 e = new C0016f0("NO_THREAD_ELEMENTS");

    public static final void a(y4.h hVar, Throwable th) {
        Throwable runtimeException;
        Iterator it = d.f2971a.iterator();
        while (it.hasNext()) {
            try {
                ((Q4.b) it.next()).c(th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    com.bumptech.glide.d.a(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            com.bumptech.glide.d.a(th, new e(hVar));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    public static final void b(y4.h hVar, Object obj) {
        if (obj != e) {
            if (obj instanceof u) {
                u uVar = (u) obj;
                a0[] a0VarArr = uVar.f3009b;
                int length = a0VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                a0 a0Var = a0VarArr[length];
                I4.d.b(null);
                Object obj2 = uVar.f3008a[length];
                throw null;
            }
            Object l2 = hVar.l(null, s.f3004n);
            I4.d.c(l2, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            AbstractC1854a.s(l2);
            throw null;
        }
    }

    public static final void c(Object obj, InterfaceC2257c interfaceC2257c) {
        Object c0102j;
        if (interfaceC2257c instanceof f) {
            f fVar = (f) interfaceC2257c;
            Throwable a6 = v4.d.a(obj);
            if (a6 == null) {
                c0102j = obj;
            } else {
                c0102j = new C0102j(a6, false);
            }
            AbstractC0108p abstractC0108p = fVar.f2974n;
            A4.c cVar = fVar.f2975o;
            cVar.getContext();
            boolean y5 = abstractC0108p.y();
            y4.h hVar = cVar.f166l;
            if (y5) {
                fVar.f2976p = c0102j;
                fVar.f2656m = 1;
                I4.d.b(hVar);
                fVar.f2974n.c(hVar, fVar);
                return;
            }
            E a7 = b0.a();
            if (a7.f2592m >= 4294967296L) {
                fVar.f2976p = c0102j;
                fVar.f2656m = 1;
                C2209f c2209f = a7.f2594o;
                if (c2209f == null) {
                    c2209f = new C2209f();
                    a7.f2594o = c2209f;
                }
                c2209f.addLast(fVar);
                return;
            }
            a7.B(true);
            try {
                I4.d.b(hVar);
                M m5 = (M) hVar.j(C0109q.f2646l);
                if (m5 != null && !m5.a()) {
                    CancellationException o5 = ((V) m5).o();
                    fVar.a(c0102j, o5);
                    fVar.d(com.bumptech.glide.e.s(o5));
                } else {
                    Object obj2 = fVar.f2977q;
                    I4.d.b(hVar);
                    Object g = g(hVar, obj2);
                    if (g != e) {
                        AbstractC0111t.h(cVar, hVar);
                    }
                    try {
                        cVar.d(obj);
                    } finally {
                        b(hVar, g);
                    }
                }
                do {
                } while (a7.C());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        interfaceC2257c.d(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(String str, long j6, long j7, long j8) {
        String str2;
        Long l2;
        char c6;
        boolean z5;
        int i6;
        int i7;
        int i8 = r.f3002a;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j6;
        }
        int length = str2.length();
        if (length != 0) {
            int i9 = 0;
            char charAt = str2.charAt(0);
            if (charAt < '0') {
                c6 = 65535;
            } else if (charAt == '0') {
                c6 = 0;
            } else {
                c6 = 1;
            }
            long j9 = -9223372036854775807L;
            if (c6 < 0) {
                if (length != 1) {
                    if (charAt != '+') {
                        if (charAt == '-') {
                            j9 = Long.MIN_VALUE;
                            i9 = 1;
                            z5 = true;
                            long j10 = 0;
                            long j11 = -256204778801521550L;
                            while (i9 < length) {
                                int digit = Character.digit((int) str2.charAt(i9), 10);
                                if (digit >= 0) {
                                    if (j10 < j11) {
                                        if (j11 == -256204778801521550L) {
                                            i6 = length;
                                            i7 = i9;
                                            j11 = j9 / 10;
                                            if (j10 < j11) {
                                            }
                                        }
                                    } else {
                                        i6 = length;
                                        i7 = i9;
                                    }
                                    long j12 = j10 * 10;
                                    long j13 = digit;
                                    if (j12 >= j9 + j13) {
                                        j10 = j12 - j13;
                                        i9 = i7 + 1;
                                        length = i6;
                                    }
                                }
                            }
                            if (!z5) {
                                j10 = -j10;
                            }
                            l2 = Long.valueOf(j10);
                            if (l2 != null) {
                                long longValue = l2.longValue();
                                if (j7 <= longValue && longValue <= j8) {
                                    return longValue;
                                }
                                throw new IllegalStateException(("System property '" + str + "' should be in range " + j7 + ".." + j8 + ", but is '" + longValue + '\'').toString());
                            }
                            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
                        }
                    } else {
                        i9 = 1;
                    }
                }
            }
            z5 = false;
            long j102 = 0;
            long j112 = -256204778801521550L;
            while (i9 < length) {
            }
            if (!z5) {
            }
            l2 = Long.valueOf(j102);
            if (l2 != null) {
            }
        }
        l2 = null;
        if (l2 != null) {
        }
    }

    public static int e(String str, int i6, int i7) {
        int i8;
        if ((i7 & 8) != 0) {
            i8 = Integer.MAX_VALUE;
        } else {
            i8 = 2097150;
        }
        return (int) d(str, i6, 1, i8);
    }

    public static final Object f(y4.h hVar) {
        Object l2 = hVar.l(0, s.f3003m);
        I4.d.b(l2);
        return l2;
    }

    public static final Object g(y4.h hVar, Object obj) {
        if (obj == null) {
            obj = f(hVar);
        }
        if (obj == 0) {
            return e;
        }
        if (obj instanceof Integer) {
            return hVar.l(new u(hVar, ((Number) obj).intValue()), s.f3005o);
        }
        AbstractC1854a.s(obj);
        throw null;
    }
}
