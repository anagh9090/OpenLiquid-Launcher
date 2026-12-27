package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class Rx {

    /* renamed from: b, reason: collision with root package name */
    public static final Rx f10035b = new Rx();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f10036a = new HashMap();

    public final synchronized AbstractC1193rw a() {
        if (this.f10036a.containsKey("AES128_GCM")) {
        } else {
            throw new GeneralSecurityException("Name AES128_GCM does not exist");
        }
        return (AbstractC1193rw) this.f10036a.get("AES128_GCM");
    }

    public final synchronized void b(String str, AbstractC1193rw abstractC1193rw) {
        try {
            if (this.f10036a.containsKey(str)) {
                if (((AbstractC1193rw) this.f10036a.get(str)).equals(abstractC1193rw)) {
                    return;
                }
                throw new GeneralSecurityException("Parameters object with name " + str + " already exists (" + String.valueOf(this.f10036a.get(str)) + "), cannot insert " + String.valueOf(abstractC1193rw));
            }
            this.f10036a.put(str, abstractC1193rw);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            b((String) entry.getKey(), (AbstractC1193rw) entry.getValue());
        }
    }
}
