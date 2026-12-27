package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class Bx {

    /* renamed from: c, reason: collision with root package name */
    public static final Logger f7428c = Logger.getLogger(Bx.class.getName());

    /* renamed from: d, reason: collision with root package name */
    public static final Bx f7429d = new Bx();

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f7430a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f7431b = new ConcurrentHashMap();

    public final synchronized void a(Hx hx) {
        b(hx, 1);
    }

    public final synchronized void b(Hx hx, int i6) {
        if (At.j(i6)) {
            d(hx);
        } else {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
    }

    public final synchronized Hx c(String str) {
        if (this.f7430a.containsKey(str)) {
        } else {
            throw new GeneralSecurityException("No key manager found for key type ".concat(String.valueOf(str)));
        }
        return (Hx) this.f7430a.get(str);
    }

    public final synchronized void d(Hx hx) {
        try {
            String str = hx.f8674a;
            if (this.f7431b.containsKey(str) && !((Boolean) this.f7431b.get(str)).booleanValue()) {
                throw new GeneralSecurityException("New keys are already disallowed for key type ".concat(str));
            }
            if (((Hx) this.f7430a.get(str)) != null && !Hx.class.equals(Hx.class)) {
                f7428c.logp(Level.WARNING, "com.google.crypto.tink.internal.KeyManagerRegistry", "insertKeyManager", "Attempted overwrite of a registered key manager for key type ".concat(str));
                throw new GeneralSecurityException("typeUrl (" + str + ") is already registered with " + Hx.class.getName() + ", cannot be re-registered with " + Hx.class.getName());
            }
            this.f7430a.putIfAbsent(str, hx);
            this.f7431b.put(str, Boolean.TRUE);
        } catch (Throwable th) {
            throw th;
        }
    }
}
