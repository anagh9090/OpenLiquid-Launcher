package com.google.android.gms.internal.ads;

import B1.C0031n;
import android.content.Context;
import android.os.Bundle;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import m3.C1956d;

/* loaded from: classes.dex */
public final class Ps {

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f9791f = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final Context f9792a;

    /* renamed from: b, reason: collision with root package name */
    public final U3.e f9793b;

    /* renamed from: c, reason: collision with root package name */
    public final V0.b f9794c;

    /* renamed from: d, reason: collision with root package name */
    public C1956d f9795d;
    public final Object e = new Object();

    public Ps(Context context, U3.e eVar, V0.b bVar, C1110q c1110q) {
        this.f9792a = context;
        this.f9793b = eVar;
        this.f9794c = bVar;
    }

    public final C1956d a() {
        C1956d c1956d;
        synchronized (this.e) {
            c1956d = this.f9795d;
        }
        return c1956d;
    }

    public final C0031n b() {
        synchronized (this.e) {
            try {
                C1956d c1956d = this.f9795d;
                if (c1956d != null) {
                    return (C0031n) c1956d.f22833m;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c(C0031n c0031n) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            try {
                C1956d c1956d = new C1956d(d(c0031n).getDeclaredConstructor(Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE).newInstance(this.f9792a, "msa-r", c0031n.F(), null, new Bundle(), 2), c0031n, this.f9793b, this.f9794c, 9, false);
                if (c1956d.o()) {
                    int m5 = c1956d.m();
                    if (m5 == 0) {
                        synchronized (this.e) {
                            C1956d c1956d2 = this.f9795d;
                            if (c1956d2 != null) {
                                try {
                                    c1956d2.n();
                                } catch (Os e) {
                                    this.f9794c.g(e.f9663k, -1L, e);
                                }
                            }
                            this.f9795d = c1956d;
                        }
                        this.f9794c.h(3000, System.currentTimeMillis() - currentTimeMillis);
                        return true;
                    }
                    throw new Os(4001, "ci: " + m5);
                }
                throw new Os(4000, "init failed");
            } catch (Exception e4) {
                throw new Os(2004, e4);
            }
        } catch (Os e6) {
            this.f9794c.g(e6.f9663k, System.currentTimeMillis() - currentTimeMillis, e6);
            return false;
        } catch (Exception e7) {
            this.f9794c.g(4010, System.currentTimeMillis() - currentTimeMillis, e7);
            return false;
        }
    }

    public final synchronized Class d(C0031n c0031n) {
        try {
            String F4 = ((C1335v5) c0031n.f429l).F();
            HashMap hashMap = f9791f;
            Class cls = (Class) hashMap.get(F4);
            if (cls != null) {
                return cls;
            }
            try {
                if (C1110q.o((File) c0031n.f430m)) {
                    try {
                        File file = (File) c0031n.f431n;
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        Class<?> loadClass = new DexClassLoader(((File) c0031n.f430m).getAbsolutePath(), file.getAbsolutePath(), null, this.f9792a.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");
                        hashMap.put(F4, loadClass);
                        return loadClass;
                    } catch (ClassNotFoundException e) {
                        e = e;
                        throw new Os(2008, e);
                    } catch (IllegalArgumentException e4) {
                        e = e4;
                        throw new Os(2008, e);
                    } catch (SecurityException e6) {
                        e = e6;
                        throw new Os(2008, e);
                    }
                }
                throw new Os(2026, "VM did not pass signature verification");
            } catch (GeneralSecurityException e7) {
                throw new Os(2026, e7);
            }
        } finally {
        }
    }
}
