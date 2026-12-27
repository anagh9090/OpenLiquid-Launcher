package com.google.android.gms.internal.ads;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.my, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0976my {

    /* renamed from: a, reason: collision with root package name */
    public final Class f13207a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f13208b;

    public /* synthetic */ C0976my(Class cls, Class cls2) {
        this.f13207a = cls;
        this.f13208b = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0976my)) {
            return false;
        }
        C0976my c0976my = (C0976my) obj;
        if (!c0976my.f13207a.equals(this.f13207a) || !c0976my.f13208b.equals(this.f13208b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.f13207a, this.f13208b);
    }

    public final String toString() {
        return Up.o(this.f13207a.getSimpleName(), " with serialization type: ", this.f13208b.getSimpleName());
    }
}
