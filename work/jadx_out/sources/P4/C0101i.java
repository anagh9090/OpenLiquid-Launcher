package P4;

import java.util.concurrent.CancellationException;

/* renamed from: P4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0101i {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2632a;

    /* renamed from: b, reason: collision with root package name */
    public final J f2633b;

    /* renamed from: c, reason: collision with root package name */
    public final H4.l f2634c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f2635d;
    public final Throwable e;

    public C0101i(Object obj, J j6, H4.l lVar, Object obj2, Throwable th) {
        this.f2632a = obj;
        this.f2633b = j6;
        this.f2634c = lVar;
        this.f2635d = obj2;
        this.e = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Throwable] */
    public static C0101i a(C0101i c0101i, J j6, CancellationException cancellationException, int i6) {
        Object obj = c0101i.f2632a;
        if ((i6 & 2) != 0) {
            j6 = c0101i.f2633b;
        }
        J j7 = j6;
        H4.l lVar = c0101i.f2634c;
        Object obj2 = c0101i.f2635d;
        CancellationException cancellationException2 = cancellationException;
        if ((i6 & 16) != 0) {
            cancellationException2 = c0101i.e;
        }
        c0101i.getClass();
        return new C0101i(obj, j7, lVar, obj2, cancellationException2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0101i)) {
            return false;
        }
        C0101i c0101i = (C0101i) obj;
        if (I4.d.a(this.f2632a, c0101i.f2632a) && I4.d.a(this.f2633b, c0101i.f2633b) && I4.d.a(this.f2634c, c0101i.f2634c) && I4.d.a(this.f2635d, c0101i.f2635d) && I4.d.a(this.e, c0101i.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i6 = 0;
        Object obj = this.f2632a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i7 = hashCode * 31;
        J j6 = this.f2633b;
        if (j6 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = j6.hashCode();
        }
        int i8 = (i7 + hashCode2) * 31;
        H4.l lVar = this.f2634c;
        if (lVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = lVar.hashCode();
        }
        int i9 = (i8 + hashCode3) * 31;
        Object obj2 = this.f2635d;
        if (obj2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = obj2.hashCode();
        }
        int i10 = (i9 + hashCode4) * 31;
        Throwable th = this.e;
        if (th != null) {
            i6 = th.hashCode();
        }
        return i10 + i6;
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f2632a + ", cancelHandler=" + this.f2633b + ", onCancellation=" + this.f2634c + ", idempotentResume=" + this.f2635d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ C0101i(Object obj, J j6, CancellationException cancellationException, int i6) {
        this(obj, (i6 & 2) != 0 ? null : j6, null, null, (i6 & 16) != 0 ? null : cancellationException);
    }
}
