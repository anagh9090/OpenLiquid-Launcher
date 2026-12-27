package R4;

import P4.AbstractC0111t;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public class i {

    /* renamed from: k, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2990k = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_next");

    /* renamed from: l, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2991l = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_prev");

    /* renamed from: m, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f2992m = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "_removedRef");
    private volatile Object _next = this;
    private volatile Object _prev = this;
    private volatile Object _removedRef;

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
    
        r6 = ((R4.o) r6).f3001a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        if (r5.compareAndSet(r4, r3, r6) == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        if (r5.get(r4) == r3) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final i f() {
        i iVar;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2991l;
            i iVar2 = (i) atomicReferenceFieldUpdater.get(this);
            iVar = iVar2;
            while (true) {
                i iVar3 = null;
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2990k;
                    Object obj = atomicReferenceFieldUpdater2.get(iVar);
                    if (obj == this) {
                        if (iVar2 == iVar) {
                            break;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, iVar2, iVar)) {
                            if (atomicReferenceFieldUpdater.get(this) != iVar2) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    if (j()) {
                        return null;
                    }
                    if (obj == null) {
                        break loop0;
                    }
                    if (obj instanceof n) {
                        ((n) obj).a(iVar);
                        break;
                    }
                    if (obj instanceof o) {
                        if (iVar3 != null) {
                            break;
                        }
                        iVar = (i) atomicReferenceFieldUpdater.get(iVar);
                    } else {
                        I4.d.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        iVar3 = iVar;
                        iVar = (i) obj;
                    }
                }
                iVar = iVar3;
            }
        }
        return iVar;
    }

    public final void g(i iVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2991l;
            i iVar2 = (i) atomicReferenceFieldUpdater.get(iVar);
            if (h() != iVar) {
                return;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(iVar, iVar2, this)) {
                if (atomicReferenceFieldUpdater.get(iVar) != iVar2) {
                    break;
                }
            }
            if (j()) {
                iVar.f();
                return;
            }
            return;
        }
    }

    public final Object h() {
        while (true) {
            Object obj = f2990k.get(this);
            if (!(obj instanceof n)) {
                return obj;
            }
            ((n) obj).a(this);
        }
    }

    public final i i() {
        o oVar;
        i iVar;
        Object h6 = h();
        if (h6 instanceof o) {
            oVar = (o) h6;
        } else {
            oVar = null;
        }
        if (oVar != null && (iVar = oVar.f3001a) != null) {
            return iVar;
        }
        I4.d.c(h6, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (i) h6;
    }

    public boolean j() {
        return h() instanceof o;
    }

    public String toString() {
        return new h(this) + '@' + AbstractC0111t.c(this);
    }
}
