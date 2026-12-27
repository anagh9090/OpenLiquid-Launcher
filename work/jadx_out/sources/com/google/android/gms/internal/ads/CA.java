package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class CA {

    /* renamed from: a, reason: collision with root package name */
    public static volatile CA f7448a;

    /* renamed from: b, reason: collision with root package name */
    public static final CA f7449b;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, com.google.android.gms.internal.ads.CA] */
    static {
        ?? obj = new Object();
        Map map = Collections.EMPTY_MAP;
        f7449b = obj;
    }

    public static CA a() {
        C0772iB c0772iB = C0772iB.f12463c;
        return f7449b;
    }

    public static CA b() {
        CA ca = f7448a;
        if (ca != null) {
            return ca;
        }
        synchronized (CA.class) {
            try {
                CA ca2 = f7448a;
                if (ca2 != null) {
                    return ca2;
                }
                C0772iB c0772iB = C0772iB.f12463c;
                CA b2 = GA.b();
                f7448a = b2;
                return b2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
