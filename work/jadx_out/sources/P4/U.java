package P4;

import B1.C0016f0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class U extends R4.b {

    /* renamed from: b, reason: collision with root package name */
    public final Q f2612b;

    /* renamed from: c, reason: collision with root package name */
    public W f2613c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ V f2614d;
    public final /* synthetic */ H e;

    public U(Q q5, V v5, H h6) {
        this.f2614d = v5;
        this.e = h6;
        this.f2612b = q5;
    }

    @Override // R4.b
    public final void b(Object obj, Object obj2) {
        boolean z5;
        Object obj3;
        R4.i iVar = (R4.i) obj;
        if (obj2 == null) {
            z5 = true;
        } else {
            z5 = false;
        }
        Q q5 = this.f2612b;
        if (z5) {
            obj3 = q5;
        } else {
            obj3 = this.f2613c;
        }
        if (obj3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = R4.i.f2990k;
            while (!atomicReferenceFieldUpdater.compareAndSet(iVar, this, obj3)) {
                if (atomicReferenceFieldUpdater.get(iVar) != this) {
                    return;
                }
            }
            if (z5) {
                W w5 = this.f2613c;
                I4.d.b(w5);
                q5.g(w5);
            }
        }
    }

    @Override // R4.b
    public final C0016f0 c(Object obj) {
        if (this.f2614d.s() == this.e) {
            return null;
        }
        return R4.a.f2968d;
    }
}
