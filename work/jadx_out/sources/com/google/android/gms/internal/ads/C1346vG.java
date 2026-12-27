package com.google.android.gms.internal.ads;

import java.io.IOException;
import k0.AbstractC1854a;

/* renamed from: com.google.android.gms.internal.ads.vG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1346vG extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1346vG(Throwable th) {
        super(AbstractC1854a.o("Unexpected ", r0, r1), th);
        String str;
        String simpleName = th.getClass().getSimpleName();
        if (th.getMessage() != null) {
            str = ": ".concat(String.valueOf(th.getMessage()));
        } else {
            str = "";
        }
    }
}
