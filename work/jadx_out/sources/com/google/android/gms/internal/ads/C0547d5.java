package com.google.android.gms.internal.ads;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.d5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0547d5 {
    public static final String[] e = {"android:establish_vpn_service", "android:establish_vpn_manager"};

    /* renamed from: a, reason: collision with root package name */
    public long f11752a;

    /* renamed from: b, reason: collision with root package name */
    public long f11753b;

    /* renamed from: c, reason: collision with root package name */
    public long f11754c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11755d;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.internal.ads.d5, java.lang.Object] */
    public static C0547d5 a(Context context, Executor executor) {
        String[] strArr = e;
        ?? obj = new Object();
        obj.f11752a = 0L;
        obj.f11753b = 0L;
        obj.f11754c = -1L;
        obj.f11755d = false;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                I3.s.k((AppOpsManager) context.getSystemService("appops"), strArr, executor, new C0503c5(obj));
            } catch (IllegalArgumentException | NoSuchMethodError unused) {
            }
        }
        return obj;
    }
}
