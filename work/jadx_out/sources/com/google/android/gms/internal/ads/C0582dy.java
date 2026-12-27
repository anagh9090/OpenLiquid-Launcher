package com.google.android.gms.internal.ads;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.dy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0582dy {

    /* renamed from: a, reason: collision with root package name */
    public final Class f11927a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f11928b;

    public /* synthetic */ C0582dy(Class cls, Class cls2) {
        this.f11927a = cls;
        this.f11928b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0582dy)) {
            return false;
        }
        C0582dy c0582dy = (C0582dy) obj;
        if (!c0582dy.f11927a.equals(this.f11927a) || !c0582dy.f11928b.equals(this.f11928b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.f11927a, this.f11928b);
    }

    public final String toString() {
        return Up.o(this.f11927a.getSimpleName(), " with primitive type: ", this.f11928b.getSimpleName());
    }
}
