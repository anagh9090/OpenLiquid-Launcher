package com.google.android.gms.internal.ads;

import android.app.AppOpsManager;

/* renamed from: com.google.android.gms.internal.ads.c5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0503c5 implements AppOpsManager.OnOpActiveChangedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0547d5 f11603a;

    public C0503c5(C0547d5 c0547d5) {
        this.f11603a = c0547d5;
    }

    @Override // android.app.AppOpsManager.OnOpActiveChangedListener
    public final void onOpActiveChanged(String str, int i6, String str2, boolean z5) {
        if (z5) {
            this.f11603a.f11752a = System.currentTimeMillis();
            this.f11603a.f11755d = true;
            return;
        }
        C0547d5 c0547d5 = this.f11603a;
        long currentTimeMillis = System.currentTimeMillis();
        if (c0547d5.f11753b > 0) {
            C0547d5 c0547d52 = this.f11603a;
            long j6 = c0547d52.f11753b;
            if (currentTimeMillis >= j6) {
                c0547d52.f11754c = currentTimeMillis - j6;
            }
        }
        this.f11603a.f11755d = false;
    }
}
