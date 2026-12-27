package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: com.google.android.gms.internal.ads.ct, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0534ct extends Zs {

    /* renamed from: h, reason: collision with root package name */
    public static C0534ct f11668h;

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.ct, com.google.android.gms.internal.ads.Zs] */
    public static final C0534ct g(Context context) {
        C0534ct c0534ct;
        synchronized (C0534ct.class) {
            try {
                if (f11668h == null) {
                    f11668h = new Zs(context, "paidv2_id", "paidv2_creation_time", "PaidV2LifecycleImpl");
                }
                c0534ct = f11668h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0534ct;
    }

    public final A1.e f(long j6, boolean z5) {
        synchronized (C0534ct.class) {
            try {
                if (!((SharedPreferences) this.f11263f.f12062l).getBoolean("paidv2_publisher_option", true)) {
                    return new A1.e(6);
                }
                return a(null, null, j6, z5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h() {
        synchronized (C0534ct.class) {
            try {
                if (((SharedPreferences) this.f11263f.f12062l).contains(this.f11259a)) {
                    d(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
