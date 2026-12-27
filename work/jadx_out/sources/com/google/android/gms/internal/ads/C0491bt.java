package com.google.android.gms.internal.ads;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.ads.bt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0491bt extends Zs {

    /* renamed from: h, reason: collision with root package name */
    public static C0491bt f11527h;

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.bt, com.google.android.gms.internal.ads.Zs] */
    public static final C0491bt f(Context context) {
        C0491bt c0491bt;
        synchronized (C0491bt.class) {
            try {
                if (f11527h == null) {
                    f11527h = new Zs(context, "paidv1_id", "paidv1_creation_time", "PaidV1LifecycleImpl");
                }
                c0491bt = f11527h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0491bt;
    }

    public final void g() {
        synchronized (C0491bt.class) {
            d(false);
        }
    }
}
