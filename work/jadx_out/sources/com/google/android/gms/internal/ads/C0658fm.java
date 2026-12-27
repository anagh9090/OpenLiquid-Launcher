package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.fm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0658fm {

    /* renamed from: a, reason: collision with root package name */
    public final Object f12163a;

    /* renamed from: b, reason: collision with root package name */
    public M.f f12164b = new M.f(4);

    /* renamed from: c, reason: collision with root package name */
    public boolean f12165c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12166d;

    public C0658fm(Object obj) {
        this.f12163a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0658fm.class == obj.getClass()) {
            return this.f12163a.equals(((C0658fm) obj).f12163a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12163a.hashCode();
    }
}
