package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.google.android.gms.internal.ads.iA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0771iA extends ThreadLocal {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Mn f12462a;

    public C0771iA(Mn mn) {
        this.f12462a = mn;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        Mn mn = this.f12462a;
        try {
            C0639fA c0639fA = C0639fA.f12102c;
            Mac mac = (Mac) c0639fA.f12103a.e((String) mn.f9363m);
            mac.init((SecretKeySpec) mn.f9364n);
            return mac;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
