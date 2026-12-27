package P4;

import B1.C0016f0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k0.AbstractC1854a;
import w4.C2209f;
import y4.InterfaceC2257c;
import z4.EnumC2273a;

/* renamed from: P4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0096d extends AbstractC0116y implements InterfaceC2257c, A4.d {

    /* renamed from: p, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f2623p = AtomicIntegerFieldUpdater.newUpdater(C0096d.class, "_decisionAndIndex");

    /* renamed from: q, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2624q = AtomicReferenceFieldUpdater.newUpdater(C0096d.class, Object.class, "_state");

    /* renamed from: r, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2625r = AtomicReferenceFieldUpdater.newUpdater(C0096d.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* renamed from: n, reason: collision with root package name */
    public final InterfaceC2257c f2626n;

    /* renamed from: o, reason: collision with root package name */
    public final y4.h f2627o;

    public C0096d(InterfaceC2257c interfaceC2257c) {
        super(1);
        this.f2626n = interfaceC2257c;
        this.f2627o = interfaceC2257c.getContext();
        this._decisionAndIndex = 536870911;
        this._state = C0094b.f2619k;
    }

    public static void q(J j6, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + j6 + ", already has " + obj).toString());
    }

    @Override // P4.AbstractC0116y
    public final void a(Object obj, CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2624q;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof Y)) {
                if (!(obj2 instanceof C0102j)) {
                    if (obj2 instanceof C0101i) {
                        C0101i c0101i = (C0101i) obj2;
                        if (c0101i.e == null) {
                            C0101i a6 = C0101i.a(c0101i, null, cancellationException, 15);
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, a6)) {
                                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                                    break;
                                }
                            }
                            J j6 = c0101i.f2633b;
                            if (j6 != null) {
                                i(j6, cancellationException);
                            }
                            H4.l lVar = c0101i.f2634c;
                            if (lVar != null) {
                                try {
                                    lVar.c(cancellationException);
                                    return;
                                } catch (Throwable th) {
                                    AbstractC0111t.d(this.f2627o, new C0104l(0, "Exception in resume onCancellation handler for " + this, th));
                                    return;
                                }
                            }
                            return;
                        }
                        throw new IllegalStateException("Must be called at most once");
                    }
                    C0101i c0101i2 = new C0101i(obj2, null, cancellationException, 14);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0101i2)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    return;
                }
                return;
            }
            throw new IllegalStateException("Not completed");
        }
    }

    @Override // P4.AbstractC0116y
    public final InterfaceC2257c b() {
        return this.f2626n;
    }

    @Override // A4.d
    public final A4.d c() {
        InterfaceC2257c interfaceC2257c = this.f2626n;
        if (interfaceC2257c instanceof A4.d) {
            return (A4.d) interfaceC2257c;
        }
        return null;
    }

    @Override // y4.InterfaceC2257c
    public final void d(Object obj) {
        J j6;
        Object c0101i;
        Throwable a6 = v4.d.a(obj);
        if (a6 != null) {
            obj = new C0102j(a6, false);
        }
        int i6 = this.f2656m;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2624q;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof Y) {
                Y y5 = (Y) obj2;
                if ((obj instanceof C0102j) || ((i6 != 1 && i6 != 2) || !(y5 instanceof J))) {
                    c0101i = obj;
                } else {
                    if (AbstractC1854a.v(y5)) {
                        j6 = (J) y5;
                    } else {
                        j6 = null;
                    }
                    c0101i = new C0101i(obj, j6, null, 16);
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0101i)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!p()) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2625r;
                    A a7 = (A) atomicReferenceFieldUpdater2.get(this);
                    if (a7 != null) {
                        a7.b();
                        atomicReferenceFieldUpdater2.set(this, X.f2617k);
                    }
                }
                k(i6);
                return;
            }
            if (obj2 instanceof C0097e) {
                C0097e c0097e = (C0097e) obj2;
                c0097e.getClass();
                if (C0097e.f2629c.compareAndSet(c0097e, 0, 1)) {
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    @Override // P4.AbstractC0116y
    public final Throwable e(Object obj) {
        Throwable e = super.e(obj);
        if (e != null) {
            return e;
        }
        return null;
    }

    @Override // P4.AbstractC0116y
    public final Object f(Object obj) {
        if (obj instanceof C0101i) {
            return ((C0101i) obj).f2632a;
        }
        return obj;
    }

    @Override // y4.InterfaceC2257c
    public final y4.h getContext() {
        return this.f2627o;
    }

    @Override // P4.AbstractC0116y
    public final Object h() {
        return f2624q.get(this);
    }

    public final void i(J j6, Throwable th) {
        try {
            j6.a(th);
        } catch (Throwable th2) {
            AbstractC0111t.d(this.f2627o, new C0104l(0, "Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void j(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2624q;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof Y)) {
                return;
            }
            C0097e c0097e = new C0097e(this, th, obj instanceof J);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0097e)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            if (((Y) obj) instanceof J) {
                i((J) obj, th);
            }
            if (!p()) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2625r;
                A a6 = (A) atomicReferenceFieldUpdater2.get(this);
                if (a6 != null) {
                    a6.b();
                    atomicReferenceFieldUpdater2.set(this, X.f2617k);
                }
            }
            k(this.f2656m);
            return;
        }
    }

    public final void k(int i6) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i7;
        boolean z5;
        boolean z6;
        do {
            atomicIntegerFieldUpdater = f2623p;
            i7 = atomicIntegerFieldUpdater.get(this);
            int i8 = i7 >> 29;
            if (i8 != 0) {
                if (i8 == 1) {
                    boolean z7 = false;
                    if (i6 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    InterfaceC2257c interfaceC2257c = this.f2626n;
                    if (!z5 && (interfaceC2257c instanceof R4.f)) {
                        if (i6 != 1 && i6 != 2) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        int i9 = this.f2656m;
                        if (i9 == 1 || i9 == 2) {
                            z7 = true;
                        }
                        if (z6 == z7) {
                            AbstractC0108p abstractC0108p = ((R4.f) interfaceC2257c).f2974n;
                            y4.h hVar = ((R4.f) interfaceC2257c).f2975o.f166l;
                            I4.d.b(hVar);
                            if (abstractC0108p.y()) {
                                abstractC0108p.c(hVar, this);
                                return;
                            }
                            E a6 = b0.a();
                            if (a6.f2592m >= 4294967296L) {
                                C2209f c2209f = a6.f2594o;
                                if (c2209f == null) {
                                    c2209f = new C2209f();
                                    a6.f2594o = c2209f;
                                }
                                c2209f.addLast(this);
                                return;
                            }
                            a6.B(true);
                            try {
                                AbstractC0111t.f(this, interfaceC2257c, true);
                                do {
                                } while (a6.C());
                            } finally {
                                try {
                                    return;
                                } finally {
                                }
                            }
                            return;
                        }
                    }
                    AbstractC0111t.f(this, interfaceC2257c, z5);
                    return;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i7, 1073741824 + (536870911 & i7)));
    }

    public final Object l() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i6;
        boolean p5 = p();
        do {
            atomicIntegerFieldUpdater = f2623p;
            i6 = atomicIntegerFieldUpdater.get(this);
            int i7 = i6 >> 29;
            if (i7 != 0) {
                if (i7 == 2) {
                    if (p5) {
                        r();
                    }
                    Object obj = f2624q.get(this);
                    if (!(obj instanceof C0102j)) {
                        int i8 = this.f2656m;
                        if (i8 == 1 || i8 == 2) {
                            M m5 = (M) this.f2627o.j(C0109q.f2646l);
                            if (m5 != null && !m5.a()) {
                                CancellationException o5 = ((V) m5).o();
                                a(obj, o5);
                                throw o5;
                            }
                        }
                        return f(obj);
                    }
                    throw ((C0102j) obj).f2637a;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i6, 536870912 + (536870911 & i6)));
        if (((A) f2625r.get(this)) == null) {
            n();
        }
        if (p5) {
            r();
        }
        return EnumC2273a.f25177k;
    }

    public final void m() {
        A n2 = n();
        if (n2 != null && !(f2624q.get(this) instanceof Y)) {
            n2.b();
            f2625r.set(this, X.f2617k);
        }
    }

    public final A n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        M m5 = (M) this.f2627o.j(C0109q.f2646l);
        if (m5 == null) {
            return null;
        }
        A e = AbstractC0111t.e(m5, new C0098f(this), 2);
        do {
            atomicReferenceFieldUpdater = f2625r;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, e)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return e;
    }

    public final void o(H4.l lVar) {
        J j6;
        if (lVar instanceof J) {
            j6 = (J) lVar;
        } else {
            j6 = new J(lVar);
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2624q;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0094b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, j6)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            Throwable th = null;
            if (!(obj instanceof J)) {
                if (obj instanceof C0102j) {
                    C0102j c0102j = (C0102j) obj;
                    c0102j.getClass();
                    if (C0102j.f2636b.compareAndSet(c0102j, 0, 1)) {
                        if (obj instanceof C0097e) {
                            if (((C0102j) obj) == null) {
                                c0102j = null;
                            }
                            if (c0102j != null) {
                                th = c0102j.f2637a;
                            }
                            i(j6, th);
                            return;
                        }
                        return;
                    }
                    q(j6, obj);
                    throw null;
                }
                if (obj instanceof C0101i) {
                    C0101i c0101i = (C0101i) obj;
                    if (c0101i.f2633b == null) {
                        Throwable th2 = c0101i.e;
                        if (th2 != null) {
                            i(j6, th2);
                            return;
                        }
                        C0101i a6 = C0101i.a(c0101i, j6, null, 29);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a6)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        return;
                    }
                    q(j6, obj);
                    throw null;
                }
                C0101i c0101i2 = new C0101i(obj, j6, null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0101i2)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            q(j6, obj);
            throw null;
        }
    }

    public final boolean p() {
        if (this.f2656m == 2) {
            InterfaceC2257c interfaceC2257c = this.f2626n;
            I4.d.c(interfaceC2257c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (R4.f.f2973r.get((R4.f) interfaceC2257c) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void r() {
        R4.f fVar;
        InterfaceC2257c interfaceC2257c = this.f2626n;
        Throwable th = null;
        if (interfaceC2257c instanceof R4.f) {
            fVar = (R4.f) interfaceC2257c;
        } else {
            fVar = null;
        }
        if (fVar == null) {
            return;
        }
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = R4.f.f2973r;
            Object obj = atomicReferenceFieldUpdater.get(fVar);
            C0016f0 c0016f0 = R4.a.f2967c;
            if (obj != c0016f0) {
                if (!(obj instanceof Throwable)) {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(fVar, obj, null)) {
                    if (atomicReferenceFieldUpdater.get(fVar) != obj) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                }
                th = (Throwable) obj;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(fVar, c0016f0, this)) {
                if (atomicReferenceFieldUpdater.get(fVar) != c0016f0) {
                    break;
                }
            }
        }
        if (th != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2625r;
            A a6 = (A) atomicReferenceFieldUpdater2.get(this);
            if (a6 != null) {
                a6.b();
                atomicReferenceFieldUpdater2.set(this, X.f2617k);
            }
            j(th);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CancellableContinuation(");
        sb.append(AbstractC0111t.g(this.f2626n));
        sb.append("){");
        Object obj = f2624q.get(this);
        if (obj instanceof Y) {
            str = "Active";
        } else if (obj instanceof C0097e) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(AbstractC0111t.c(this));
        return sb.toString();
    }
}
