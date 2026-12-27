package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class Ox {

    /* renamed from: b, reason: collision with root package name */
    public static final Ox f9677b = new Ox();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f9678a = new HashMap();

    public final synchronized void a(Dw dw, Class cls) {
        try {
            Dw dw2 = (Dw) this.f9678a.get(cls);
            if (dw2 != null && !dw2.equals(dw)) {
                throw new GeneralSecurityException("Different key creator for parameters class already inserted");
            }
            this.f9678a.put(cls, dw);
        } catch (Throwable th) {
            throw th;
        }
    }
}
