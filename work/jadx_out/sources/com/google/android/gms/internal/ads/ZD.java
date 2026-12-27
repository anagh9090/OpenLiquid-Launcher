package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class ZD {

    /* renamed from: d, reason: collision with root package name */
    public static final ZD f11186d = new Object().b();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f11187a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f11188b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f11189c;

    public /* synthetic */ ZD(Z0.h hVar) {
        this.f11187a = hVar.f4221a;
        this.f11188b = hVar.f4222b;
        this.f11189c = hVar.f4223c;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ZD.class == obj.getClass()) {
                ZD zd = (ZD) obj;
                if (this.f11187a == zd.f11187a && this.f11188b == zd.f11188b && this.f11189c == zd.f11189c) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i6 = (this.f11187a ? 1 : 0) << 2;
        boolean z5 = this.f11188b;
        return (z5 ? 1 : 0) + (z5 ? 1 : 0) + i6 + (this.f11189c ? 1 : 0);
    }
}
