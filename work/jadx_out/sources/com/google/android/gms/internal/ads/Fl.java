package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class Fl implements Gi {

    /* renamed from: k, reason: collision with root package name */
    public final Bundle f8219k = new Bundle();

    @Override // com.google.android.gms.internal.ads.Gi
    public final synchronized void B(String str) {
        this.f8219k.putInt(str, 1);
    }

    @Override // com.google.android.gms.internal.ads.Gi
    public final synchronized void H(String str) {
        this.f8219k.putInt(str, 2);
    }

    @Override // com.google.android.gms.internal.ads.Gi
    public final void a() {
    }

    @Override // com.google.android.gms.internal.ads.Gi
    public final void c() {
    }

    @Override // com.google.android.gms.internal.ads.Gi
    public final void e(String str) {
    }

    @Override // com.google.android.gms.internal.ads.Gi
    public final synchronized void j(String str, String str2) {
        this.f8219k.putInt(str, 3);
    }
}
