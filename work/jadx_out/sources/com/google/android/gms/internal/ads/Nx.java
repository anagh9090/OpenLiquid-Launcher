package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class Nx {

    /* renamed from: b, reason: collision with root package name */
    public static final Nx f9528b;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f9529a = new HashMap();

    static {
        Ew ew = new Ew(8);
        Nx nx = new Nx();
        try {
            nx.b(ew, Kx.class);
            f9528b = nx;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("unexpected error.", e);
        }
    }

    public final At a(AbstractC1193rw abstractC1193rw, Integer num) {
        At a6;
        synchronized (this) {
            Ew ew = (Ew) this.f9529a.get(abstractC1193rw.getClass());
            if (ew != null) {
                a6 = ew.a(abstractC1193rw, num);
            } else {
                throw new GeneralSecurityException("Cannot create a new key for parameters " + abstractC1193rw.toString() + ": no key creator for this class was registered.");
            }
        }
        return a6;
    }

    public final synchronized void b(Ew ew, Class cls) {
        try {
            Ew ew2 = (Ew) this.f9529a.get(cls);
            if (ew2 != null && !ew2.equals(ew)) {
                throw new GeneralSecurityException("Different key creator for parameters class " + cls.toString() + " already inserted");
            }
            this.f9529a.put(cls, ew);
        } catch (Throwable th) {
            throw th;
        }
    }
}
