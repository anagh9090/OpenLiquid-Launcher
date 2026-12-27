package P4;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class T implements H {

    /* renamed from: l, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f2608l = AtomicIntegerFieldUpdater.newUpdater(T.class, "_isCompleting");

    /* renamed from: m, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2609m = AtomicReferenceFieldUpdater.newUpdater(T.class, Object.class, "_rootCause");

    /* renamed from: n, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2610n = AtomicReferenceFieldUpdater.newUpdater(T.class, Object.class, "_exceptionsHolder");
    private volatile Object _exceptionsHolder;
    private volatile int _isCompleting = 0;
    private volatile Object _rootCause;

    /* renamed from: k, reason: collision with root package name */
    public final W f2611k;

    public T(W w5, Throwable th) {
        this.f2611k = w5;
        this._rootCause = th;
    }

    @Override // P4.H
    public final boolean a() {
        if (c() == null) {
            return true;
        }
        return false;
    }

    public final void b(Throwable th) {
        Throwable c6 = c();
        if (c6 == null) {
            f2609m.set(this, th);
            return;
        }
        if (th != c6) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2610n;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                atomicReferenceFieldUpdater.set(this, th);
                return;
            }
            if (obj instanceof Throwable) {
                if (th == obj) {
                    return;
                }
                ArrayList arrayList = new ArrayList(4);
                arrayList.add(obj);
                arrayList.add(th);
                atomicReferenceFieldUpdater.set(this, arrayList);
                return;
            }
            if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th);
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
        }
    }

    public final Throwable c() {
        return (Throwable) f2609m.get(this);
    }

    public final boolean d() {
        if (c() != null) {
            return true;
        }
        return false;
    }

    @Override // P4.H
    public final W e() {
        return this.f2611k;
    }

    public final boolean f() {
        if (f2608l.get(this) != 0) {
            return true;
        }
        return false;
    }

    public final ArrayList g(Throwable th) {
        ArrayList arrayList;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2610n;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            arrayList = new ArrayList(4);
        } else if (obj instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(obj);
            arrayList = arrayList2;
        } else if (obj instanceof ArrayList) {
            arrayList = (ArrayList) obj;
        } else {
            throw new IllegalStateException(("State is " + obj).toString());
        }
        Throwable c6 = c();
        if (c6 != null) {
            arrayList.add(0, c6);
        }
        if (th != null && !th.equals(c6)) {
            arrayList.add(th);
        }
        atomicReferenceFieldUpdater.set(this, AbstractC0111t.f2651f);
        return arrayList;
    }

    public final String toString() {
        return "Finishing[cancelling=" + d() + ", completing=" + f() + ", rootCause=" + c() + ", exceptions=" + f2610n.get(this) + ", list=" + this.f2611k + ']';
    }
}
