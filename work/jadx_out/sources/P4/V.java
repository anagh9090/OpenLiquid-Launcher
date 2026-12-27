package P4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import y4.InterfaceC2260f;
import y4.InterfaceC2261g;

/* loaded from: classes.dex */
public class V implements M, Z {

    /* renamed from: k, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2615k = AtomicReferenceFieldUpdater.newUpdater(V.class, Object.class, "_state");

    /* renamed from: l, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2616l = AtomicReferenceFieldUpdater.newUpdater(V.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    public V(boolean z5) {
        B b2;
        if (z5) {
            b2 = AbstractC0111t.f2652h;
        } else {
            b2 = AbstractC0111t.g;
        }
        this._state = b2;
    }

    public static String B(Object obj) {
        if (obj instanceof T) {
            T t5 = (T) obj;
            if (t5.d()) {
                return "Cancelling";
            }
            if (t5.f()) {
                return "Completing";
            }
            return "Active";
        }
        if (obj instanceof H) {
            if (((H) obj).a()) {
                return "Active";
            }
            return "New";
        }
        if (obj instanceof C0102j) {
            return "Cancelled";
        }
        return "Completed";
    }

    public static C0100h w(R4.i iVar) {
        while (iVar.j()) {
            R4.i f6 = iVar.f();
            if (f6 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = R4.i.f2991l;
                Object obj = atomicReferenceFieldUpdater.get(iVar);
                while (true) {
                    iVar = (R4.i) obj;
                    if (!iVar.j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(iVar);
                }
            } else {
                iVar = f6;
            }
        }
        while (true) {
            iVar = iVar.i();
            if (!iVar.j()) {
                if (iVar instanceof C0100h) {
                    return (C0100h) iVar;
                }
                if (iVar instanceof W) {
                    return null;
                }
            }
        }
    }

    public final void A(Q q5) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        R4.i iVar = new R4.i();
        q5.getClass();
        R4.i.f2991l.lazySet(iVar, q5);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = R4.i.f2990k;
        atomicReferenceFieldUpdater2.lazySet(iVar, q5);
        loop0: while (true) {
            if (q5.h() != q5) {
                break;
            }
            while (!atomicReferenceFieldUpdater2.compareAndSet(q5, q5, iVar)) {
                if (atomicReferenceFieldUpdater2.get(q5) != q5) {
                    break;
                }
            }
            iVar.g(q5);
        }
        R4.i i6 = q5.i();
        do {
            atomicReferenceFieldUpdater = f2615k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, q5, i6)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == q5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00be, code lost:
    
        if (r2 != null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00cd, code lost:
    
        if (P4.AbstractC0111t.e(r2.f2631o, new P4.S(r6, r1, r2, r8), 1) == P4.X.f2617k) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00d2, code lost:
    
        r2 = w(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d6, code lost:
    
        if (r2 != null) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d1, code lost:
    
        return P4.AbstractC0111t.f2649c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00dc, code lost:
    
        return n(r1, r8);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object C(Object obj, Object obj2) {
        Object obj3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        T t5;
        C0102j c0102j;
        C0100h c0100h;
        if (!(obj instanceof H)) {
            return AbstractC0111t.f2648b;
        }
        if (((obj instanceof B) || (obj instanceof Q)) && !(obj instanceof C0100h) && !(obj2 instanceof C0102j)) {
            H h6 = (H) obj;
            if (obj2 instanceof H) {
                obj3 = new I((H) obj2);
            } else {
                obj3 = obj2;
            }
            do {
                atomicReferenceFieldUpdater = f2615k;
                if (atomicReferenceFieldUpdater.compareAndSet(this, h6, obj3)) {
                    y(obj2);
                    k(h6, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == h6);
            return AbstractC0111t.f2650d;
        }
        H h7 = (H) obj;
        W r5 = r(h7);
        if (r5 == null) {
            return AbstractC0111t.f2650d;
        }
        C0100h c0100h2 = null;
        if (h7 instanceof T) {
            t5 = (T) h7;
        } else {
            t5 = null;
        }
        if (t5 == null) {
            t5 = new T(r5, null);
        }
        synchronized (t5) {
            if (t5.f()) {
                return AbstractC0111t.f2648b;
            }
            T.f2608l.set(t5, 1);
            if (t5 != h7) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2615k;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, h7, t5)) {
                    if (atomicReferenceFieldUpdater2.get(this) != h7) {
                        return AbstractC0111t.f2650d;
                    }
                }
            }
            boolean d6 = t5.d();
            if (obj2 instanceof C0102j) {
                c0102j = (C0102j) obj2;
            } else {
                c0102j = null;
            }
            if (c0102j != null) {
                t5.b(c0102j.f2637a);
            }
            Throwable c6 = t5.c();
            if (d6) {
                c6 = null;
            }
            if (c6 != null) {
                x(r5, c6);
            }
            if (h7 instanceof C0100h) {
                c0100h = (C0100h) h7;
            } else {
                c0100h = null;
            }
            if (c0100h == null) {
                W e = h7.e();
                if (e != null) {
                    c0100h2 = w(e);
                }
            } else {
                c0100h2 = c0100h;
            }
        }
    }

    @Override // P4.M
    public boolean a() {
        Object s4 = s();
        if ((s4 instanceof H) && ((H) s4).a()) {
            return true;
        }
        return false;
    }

    public final boolean b(H h6, W w5, Q q5) {
        char c6;
        U u4 = new U(q5, this, h6);
        do {
            R4.i f6 = w5.f();
            if (f6 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = R4.i.f2991l;
                Object obj = atomicReferenceFieldUpdater.get(w5);
                while (true) {
                    f6 = (R4.i) obj;
                    if (!f6.j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(f6);
                }
            }
            R4.i.f2991l.lazySet(q5, f6);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = R4.i.f2990k;
            atomicReferenceFieldUpdater2.lazySet(q5, w5);
            u4.f2613c = w5;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(f6, w5, u4)) {
                    if (u4.a(f6) == null) {
                        c6 = 1;
                    } else {
                        c6 = 2;
                    }
                } else if (atomicReferenceFieldUpdater2.get(f6) != w5) {
                    c6 = 0;
                    break;
                }
            }
            if (c6 == 1) {
                return true;
            }
        } while (c6 != 2);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0030, code lost:
    
        r0 = P4.AbstractC0111t.f2648b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r0 != P4.AbstractC0111t.f2649c) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00fe, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001e, code lost:
    
        r0 = C(r0, new P4.C0102j(m(r10), false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r0 == P4.AbstractC0111t.f2650d) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003a, code lost:
    
        if (r0 != P4.AbstractC0111t.f2648b) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003c, code lost:
    
        r0 = null;
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
    
        r4 = s();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        if ((r4 instanceof P4.T) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0093, code lost:
    
        if ((r4 instanceof P4.H) == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        if (r1 != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0097, code lost:
    
        r1 = m(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009b, code lost:
    
        r5 = (P4.H) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0006, code lost:
    
        if ((r9 instanceof P4.P) != false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a2, code lost:
    
        if (r5.a() == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c6, code lost:
    
        r5 = C(r4, new P4.C0102j(r1, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d1, code lost:
    
        if (r5 == P4.AbstractC0111t.f2648b) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d5, code lost:
    
        if (r5 == P4.AbstractC0111t.f2650d) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d7, code lost:
    
        r0 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x0008, code lost:
    
        r0 = s();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f0, code lost:
    
        throw new java.lang.IllegalStateException(("Cannot happen in " + r4).toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a4, code lost:
    
        r6 = r(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a8, code lost:
    
        if (r6 != null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ab, code lost:
    
        r7 = new P4.T(r6, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b0, code lost:
    
        r4 = P4.V.f2615k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b6, code lost:
    
        if (r4.compareAndSet(r9, r5, r7) == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if ((r0 instanceof P4.H) == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c2, code lost:
    
        if (r4.get(r9) == r5) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b8, code lost:
    
        x(r6, r1);
        r10 = P4.AbstractC0111t.f2648b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x005f, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f1, code lost:
    
        r10 = P4.AbstractC0111t.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0046, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0047, code lost:
    
        r5 = (P4.T) r4;
        r5.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0055, code lost:
    
        if (P4.T.f2610n.get(r5) != P4.AbstractC0111t.f2651f) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0057, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x005a, code lost:
    
        if (r5 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x005c, code lost:
    
        r10 = P4.AbstractC0111t.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x005e, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0062, code lost:
    
        r5 = ((P4.T) r4).d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
    
        if ((r0 instanceof P4.T) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0069, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x006b, code lost:
    
        r1 = m(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0072, code lost:
    
        ((P4.T) r4).b(r1);
        r10 = ((P4.T) r4).c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x007f, code lost:
    
        if (r5 != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0081, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0082, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0083, code lost:
    
        if (r0 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0085, code lost:
    
        x(((P4.T) r4).f2611k, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x008c, code lost:
    
        r10 = P4.AbstractC0111t.f2648b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0059, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0070, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0090, code lost:
    
        throw r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00f7, code lost:
    
        if (r0 != P4.AbstractC0111t.f2648b) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00fc, code lost:
    
        if (r0 != P4.AbstractC0111t.f2649c) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0101, code lost:
    
        if (r0 != P4.AbstractC0111t.e) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0103, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (((P4.T) r0).f() == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0104, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(Object obj) {
        Object obj2 = AbstractC0111t.f2648b;
    }

    @Override // y4.h
    public final y4.h g(y4.h hVar) {
        return c2.a.U(this, hVar);
    }

    @Override // y4.InterfaceC2260f
    public final InterfaceC2261g getKey() {
        return C0109q.f2646l;
    }

    public final boolean h(Throwable th) {
        if (this instanceof R4.q) {
            return true;
        }
        boolean z5 = th instanceof CancellationException;
        InterfaceC0099g interfaceC0099g = (InterfaceC0099g) f2616l.get(this);
        if (interfaceC0099g != null && interfaceC0099g != X.f2617k) {
            if (interfaceC0099g.d(th) || z5) {
                return true;
            }
            return false;
        }
        return z5;
    }

    public String i() {
        return "Job was cancelled";
    }

    @Override // y4.h
    public final InterfaceC2260f j(InterfaceC2261g interfaceC2261g) {
        I4.d.e(interfaceC2261g, "key");
        if (I4.d.a(C0109q.f2646l, interfaceC2261g)) {
            return this;
        }
        return null;
    }

    public final void k(H h6, Object obj) {
        C0102j c0102j;
        Throwable th;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2616l;
        InterfaceC0099g interfaceC0099g = (InterfaceC0099g) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0099g != null) {
            interfaceC0099g.b();
            atomicReferenceFieldUpdater.set(this, X.f2617k);
        }
        C0104l c0104l = null;
        if (obj instanceof C0102j) {
            c0102j = (C0102j) obj;
        } else {
            c0102j = null;
        }
        if (c0102j != null) {
            th = c0102j.f2637a;
        } else {
            th = null;
        }
        if (h6 instanceof Q) {
            try {
                ((Q) h6).l(th);
                return;
            } catch (Throwable th2) {
                t(new C0104l(0, "Exception in completion handler " + h6 + " for " + this, th2));
                return;
            }
        }
        W e = h6.e();
        if (e != null) {
            Object h7 = e.h();
            I4.d.c(h7, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (R4.i iVar = (R4.i) h7; !iVar.equals(e); iVar = iVar.i()) {
                if (iVar instanceof Q) {
                    Q q5 = (Q) iVar;
                    try {
                        q5.l(th);
                    } catch (Throwable th3) {
                        if (c0104l != null) {
                            com.bumptech.glide.d.a(c0104l, th3);
                        } else {
                            c0104l = new C0104l(0, "Exception in completion handler " + q5 + " for " + this, th3);
                        }
                    }
                }
            }
            if (c0104l != null) {
                t(c0104l);
            }
        }
    }

    @Override // y4.h
    public final Object l(Object obj, H4.p pVar) {
        return pVar.e(obj, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    public final Throwable m(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        V v5 = (V) ((Z) obj);
        Object s4 = v5.s();
        CancellationException cancellationException2 = null;
        if (s4 instanceof T) {
            cancellationException = ((T) s4).c();
        } else if (s4 instanceof C0102j) {
            cancellationException = ((C0102j) s4).f2637a;
        } else if (!(s4 instanceof H)) {
            cancellationException = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + s4).toString());
        }
        if (cancellationException instanceof CancellationException) {
            cancellationException2 = cancellationException;
        }
        if (cancellationException2 == null) {
            return new N("Parent job is ".concat(B(s4)), cancellationException, v5);
        }
        return cancellationException2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object n(T t5, Object obj) {
        C0102j c0102j;
        Throwable th;
        Object obj2;
        Throwable th2 = null;
        if (obj instanceof C0102j) {
            c0102j = (C0102j) obj;
        } else {
            c0102j = null;
        }
        if (c0102j != null) {
            th = c0102j.f2637a;
        } else {
            th = null;
        }
        synchronized (t5) {
            t5.d();
            ArrayList g = t5.g(th);
            if (g.isEmpty()) {
                if (t5.d()) {
                    th2 = new N(i(), null, this);
                }
            } else {
                int size = g.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        break;
                    }
                    Object obj3 = g.get(i6);
                    i6++;
                    if (!(((Throwable) obj3) instanceof CancellationException)) {
                        th2 = obj3;
                        break;
                    }
                }
                th2 = th2;
                if (th2 == null) {
                    th2 = (Throwable) g.get(0);
                }
            }
            if (th2 != null && g.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(g.size()));
                int size2 = g.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj4 = g.get(i7);
                    i7++;
                    Throwable th3 = (Throwable) obj4;
                    if (th3 != th2 && th3 != th2 && !(th3 instanceof CancellationException) && newSetFromMap.add(th3)) {
                        com.bumptech.glide.d.a(th2, th3);
                    }
                }
            }
        }
        if (th2 != null && th2 != th) {
            obj = new C0102j(th2, false);
        }
        if (th2 != null && h(th2)) {
            I4.d.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C0102j.f2636b.compareAndSet((C0102j) obj, 0, 1);
        }
        y(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2615k;
        if (obj instanceof H) {
            obj2 = new I((H) obj);
        } else {
            obj2 = obj;
        }
        while (!atomicReferenceFieldUpdater.compareAndSet(this, t5, obj2) && atomicReferenceFieldUpdater.get(this) == t5) {
        }
        k(t5, obj);
        return obj;
    }

    public final CancellationException o() {
        Object s4 = s();
        CancellationException cancellationException = null;
        if (s4 instanceof T) {
            Throwable c6 = ((T) s4).c();
            if (c6 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (c6 instanceof CancellationException) {
                    cancellationException = (CancellationException) c6;
                }
                if (cancellationException == null) {
                    if (concat == null) {
                        concat = i();
                    }
                    cancellationException = new N(concat, c6, this);
                }
                return cancellationException;
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (!(s4 instanceof H)) {
            if (s4 instanceof C0102j) {
                Throwable th = ((C0102j) s4).f2637a;
                if (th instanceof CancellationException) {
                    cancellationException = (CancellationException) th;
                }
                if (cancellationException == null) {
                    return new N(i(), th, this);
                }
                return cancellationException;
            }
            return new N(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @Override // y4.h
    public final y4.h p(InterfaceC2261g interfaceC2261g) {
        return c2.a.R(this, interfaceC2261g);
    }

    public boolean q() {
        return true;
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [P4.W, R4.i] */
    public final W r(H h6) {
        W e = h6.e();
        if (e == null) {
            if (h6 instanceof B) {
                return new R4.i();
            }
            if (h6 instanceof Q) {
                A((Q) h6);
                return null;
            }
            throw new IllegalStateException(("State should have list: " + h6).toString());
        }
        return e;
    }

    public final Object s() {
        while (true) {
            Object obj = f2615k.get(this);
            if (!(obj instanceof R4.n)) {
                return obj;
            }
            ((R4.n) obj).a(this);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + B(s()) + '}');
        sb.append('@');
        sb.append(AbstractC0111t.c(this));
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0052 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055 A[EDGE_INSN: B:31:0x0055->B:25:0x0055 BREAK  A[LOOP:0: B:7:0x000c->B:30:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(M m5) {
        char c6;
        X x2 = X.f2617k;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2616l;
        if (m5 == null) {
            atomicReferenceFieldUpdater.set(this, x2);
            return;
        }
        V v5 = (V) m5;
        do {
            Object s4 = v5.s();
            boolean z5 = s4 instanceof B;
            c6 = 0;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2615k;
            if (z5) {
                if (!((B) s4).f2588k) {
                    B b2 = AbstractC0111t.f2652h;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(v5, s4, b2)) {
                        if (atomicReferenceFieldUpdater2.get(v5) != s4) {
                            c6 = 65535;
                            break;
                        }
                    }
                    v5.getClass();
                    c6 = 1;
                }
                if (c6 != 0) {
                    break;
                }
            } else {
                if (s4 instanceof G) {
                    W w5 = ((G) s4).f2595k;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(v5, s4, w5)) {
                        if (atomicReferenceFieldUpdater2.get(v5) != s4) {
                            c6 = 65535;
                            break;
                        }
                    }
                    v5.getClass();
                    c6 = 1;
                }
                if (c6 != 0) {
                }
            }
        } while (c6 != 1);
        InterfaceC0099g interfaceC0099g = (InterfaceC0099g) AbstractC0111t.e(v5, new C0100h(this), 2);
        atomicReferenceFieldUpdater.set(this, interfaceC0099g);
        if (!(s() instanceof H)) {
            interfaceC0099g.b();
            atomicReferenceFieldUpdater.set(this, x2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c7, code lost:
    
        return r1;
     */
    /* JADX WARN: Type inference failed for: r2v1, types: [P4.W, R4.i] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final A v(boolean z5, boolean z6, H4.l lVar) {
        Q q5;
        G g;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C0102j c0102j;
        Throwable th;
        Throwable th2 = null;
        if (z5) {
            if (lVar instanceof O) {
                q5 = (O) lVar;
            } else {
                q5 = null;
            }
            if (q5 == null) {
                q5 = new K(lVar);
            }
        } else {
            if (lVar instanceof Q) {
                q5 = (Q) lVar;
            } else {
                q5 = null;
            }
            if (q5 == null) {
                q5 = new L(lVar);
            }
        }
        q5.f2603n = this;
        loop0: while (true) {
            Object s4 = s();
            if (s4 instanceof B) {
                B b2 = (B) s4;
                if (b2.f2588k) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2615k;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, s4, q5)) {
                        if (atomicReferenceFieldUpdater2.get(this) != s4) {
                            break;
                        }
                    }
                    break loop0;
                }
                ?? iVar = new R4.i();
                if (b2.f2588k) {
                    g = iVar;
                } else {
                    g = new G(iVar);
                }
                do {
                    atomicReferenceFieldUpdater = f2615k;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, b2, g)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == b2);
            } else if (s4 instanceof H) {
                W e = ((H) s4).e();
                if (e == null) {
                    I4.d.c(s4, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    A((Q) s4);
                } else {
                    A a6 = X.f2617k;
                    if (z5 && (s4 instanceof T)) {
                        synchronized (s4) {
                            try {
                                th = ((T) s4).c();
                                if (th != null) {
                                    if ((lVar instanceof C0100h) && !((T) s4).f()) {
                                    }
                                }
                                if (b((H) s4, e, q5)) {
                                    if (th == null) {
                                        return q5;
                                    }
                                    a6 = q5;
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    } else {
                        th = null;
                    }
                    if (th != null) {
                        if (z6) {
                            lVar.c(th);
                        }
                        return a6;
                    }
                    if (b((H) s4, e, q5)) {
                        break;
                    }
                }
            } else {
                if (z6) {
                    if (s4 instanceof C0102j) {
                        c0102j = (C0102j) s4;
                    } else {
                        c0102j = null;
                    }
                    if (c0102j != null) {
                        th2 = c0102j.f2637a;
                    }
                    lVar.c(th2);
                }
                return X.f2617k;
            }
        }
    }

    public final void x(W w5, Throwable th) {
        Object h6 = w5.h();
        I4.d.c(h6, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        C0104l c0104l = null;
        for (R4.i iVar = (R4.i) h6; !iVar.equals(w5); iVar = iVar.i()) {
            if (iVar instanceof O) {
                Q q5 = (Q) iVar;
                try {
                    q5.l(th);
                } catch (Throwable th2) {
                    if (c0104l != null) {
                        com.bumptech.glide.d.a(c0104l, th2);
                    } else {
                        c0104l = new C0104l(0, "Exception in completion handler " + q5 + " for " + this, th2);
                    }
                }
            }
        }
        if (c0104l != null) {
            t(c0104l);
        }
        h(th);
    }

    public void z() {
    }

    public void e(Object obj) {
    }

    public void t(C0104l c0104l) {
        throw c0104l;
    }

    public void y(Object obj) {
    }
}
