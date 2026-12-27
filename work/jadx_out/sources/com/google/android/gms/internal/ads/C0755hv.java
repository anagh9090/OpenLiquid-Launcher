package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.hv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0755hv extends AbstractRunnableC0841jv {
    @Override // com.google.android.gms.internal.ads.AbstractRunnableC0841jv
    public final Object s(Object obj, Throwable th) {
        Gv gv = (Gv) obj;
        W2.a k5 = gv.k(th);
        if (k5 != null) {
            return k5;
        }
        throw new NullPointerException(At.v("AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", gv));
    }

    @Override // com.google.android.gms.internal.ads.AbstractRunnableC0841jv
    public final /* synthetic */ void t(Object obj) {
        l((W2.a) obj);
    }
}
