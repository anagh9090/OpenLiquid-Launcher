package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.yv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1500yv extends Av {
    @Override // com.google.android.gms.internal.ads.Av
    public final Object s(Object obj, Object obj2) {
        Gv gv = (Gv) obj;
        W2.a k5 = gv.k(obj2);
        if (k5 != null) {
            return k5;
        }
        throw new NullPointerException(At.v("AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", gv));
    }

    @Override // com.google.android.gms.internal.ads.Av
    public final /* synthetic */ void t(Object obj) {
        l((W2.a) obj);
    }
}
