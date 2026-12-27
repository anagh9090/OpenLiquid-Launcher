package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.pp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1099pp implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13703a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f13704b;

    public /* synthetic */ C1099pp(Boolean bool, int i6) {
        this.f13703a = i6;
        this.f13704b = bool;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        switch (this.f13703a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                Boolean bool = this.f13704b;
                if (bool != null) {
                    bundle.putBoolean("hw_accel", bool.booleanValue());
                    return;
                }
                return;
            default:
                Bundle bundle2 = (Bundle) obj;
                Boolean bool2 = this.f13704b;
                if (bool2 == null) {
                    bundle2.putInt("lft", -1);
                    return;
                } else if (bool2.booleanValue()) {
                    bundle2.putInt("lft", 1);
                    return;
                } else {
                    bundle2.putInt("lft", 0);
                    return;
                }
        }
    }
}
