package x0;

import k0.AbstractC1854a;

/* renamed from: x0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2226f extends RuntimeException {

    /* renamed from: k, reason: collision with root package name */
    public final int f25001k;

    /* renamed from: l, reason: collision with root package name */
    public final Throwable f25002l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2226f(int i6, Throwable th) {
        super(th);
        AbstractC1854a.q(i6, "callbackName");
        this.f25001k = i6;
        this.f25002l = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f25002l;
    }
}
