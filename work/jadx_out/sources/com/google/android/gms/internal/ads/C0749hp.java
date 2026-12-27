package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.hp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0749hp implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final int f12396a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f12397b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f12398c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12399d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f12400f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final int f12401h;

    /* renamed from: i, reason: collision with root package name */
    public final float f12402i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f12403j;

    public C0749hp(int i6, boolean z5, boolean z6, int i7, int i8, int i9, int i10, int i11, float f6, boolean z7) {
        this.f12396a = i6;
        this.f12397b = z5;
        this.f12398c = z6;
        this.f12399d = i7;
        this.e = i8;
        this.f12400f = i9;
        this.g = i10;
        this.f12401h = i11;
        this.f12402i = f6;
        this.f12403j = z7;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        bundle.putInt("am", this.f12396a);
        bundle.putBoolean("ma", this.f12397b);
        bundle.putBoolean("sp", this.f12398c);
        bundle.putInt("muv", this.f12399d);
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.X9)).booleanValue()) {
            bundle.putInt("muv_min", this.e);
            bundle.putInt("muv_max", this.f12400f);
        }
        bundle.putInt("rm", this.g);
        bundle.putInt("riv", this.f12401h);
        bundle.putFloat("android_app_volume", this.f12402i);
        bundle.putBoolean("android_app_muted", this.f12403j);
    }
}
