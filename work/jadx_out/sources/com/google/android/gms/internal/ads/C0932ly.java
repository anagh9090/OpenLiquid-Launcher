package com.google.android.gms.internal.ads;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.ly, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0932ly {

    /* renamed from: a, reason: collision with root package name */
    public final Class f13053a;

    /* renamed from: b, reason: collision with root package name */
    public final C0857kA f13054b;

    public /* synthetic */ C0932ly(Class cls, C0857kA c0857kA) {
        this.f13053a = cls;
        this.f13054b = c0857kA;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0932ly)) {
            return false;
        }
        C0932ly c0932ly = (C0932ly) obj;
        if (!c0932ly.f13053a.equals(this.f13053a) || !c0932ly.f13054b.equals(this.f13054b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.f13053a, this.f13054b);
    }

    public final String toString() {
        return Up.o(this.f13053a.getSimpleName(), ", object identifier: ", String.valueOf(this.f13054b));
    }
}
