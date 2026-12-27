package androidx.fragment.app;

import androidx.lifecycle.EnumC0209l;
import androidx.lifecycle.InterfaceC0205h;
import d0.C1698a;
import v0.InterfaceC2166d;

/* loaded from: classes.dex */
public final class J implements InterfaceC0205h, InterfaceC2166d, androidx.lifecycle.N {

    /* renamed from: k, reason: collision with root package name */
    public final androidx.lifecycle.M f6081k;

    /* renamed from: l, reason: collision with root package name */
    public androidx.lifecycle.t f6082l = null;

    /* renamed from: m, reason: collision with root package name */
    public com.bumptech.glide.manager.w f6083m = null;

    public J(androidx.lifecycle.M m5) {
        this.f6081k = m5;
    }

    @Override // v0.InterfaceC2166d
    public final com.google.android.gms.ads.internal.util.D a() {
        c();
        return (com.google.android.gms.ads.internal.util.D) this.f6083m.f6886l;
    }

    public final void b(EnumC0209l enumC0209l) {
        this.f6082l.d(enumC0209l);
    }

    public final void c() {
        if (this.f6082l == null) {
            this.f6082l = new androidx.lifecycle.t(this);
            this.f6083m = new com.bumptech.glide.manager.w(this);
        }
    }

    @Override // androidx.lifecycle.InterfaceC0205h
    public final D.u s() {
        return C1698a.f21040l;
    }

    @Override // androidx.lifecycle.N
    public final androidx.lifecycle.M t() {
        c();
        return this.f6081k;
    }

    @Override // androidx.lifecycle.r
    public final androidx.lifecycle.t u() {
        c();
        return this.f6082l;
    }
}
