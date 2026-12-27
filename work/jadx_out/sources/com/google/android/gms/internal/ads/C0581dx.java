package com.google.android.gms.internal.ads;

import java.util.Objects;

/* renamed from: com.google.android.gms.internal.ads.dx, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0581dx extends AbstractC1545zw {

    /* renamed from: a, reason: collision with root package name */
    public final Gw f11923a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11924b;

    /* renamed from: c, reason: collision with root package name */
    public final C0974mw f11925c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC1545zw f11926d;

    public C0581dx(Gw gw, String str, C0974mw c0974mw, AbstractC1545zw abstractC1545zw) {
        this.f11923a = gw;
        this.f11924b = str;
        this.f11925c = c0974mw;
        this.f11926d = abstractC1545zw;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1193rw
    public final boolean a() {
        return this.f11923a != Gw.f8478A;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0581dx)) {
            return false;
        }
        C0581dx c0581dx = (C0581dx) obj;
        if (!c0581dx.f11925c.equals(this.f11925c) || !c0581dx.f11926d.equals(this.f11926d) || !c0581dx.f11924b.equals(this.f11924b) || !c0581dx.f11923a.equals(this.f11923a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(C0581dx.class, this.f11924b, this.f11925c, this.f11926d, this.f11923a);
    }

    public final String toString() {
        return "LegacyKmsEnvelopeAead Parameters (kekUri: " + this.f11924b + ", dekParsingStrategy: " + String.valueOf(this.f11925c) + ", dekParametersForNewKeys: " + String.valueOf(this.f11926d) + ", variant: " + String.valueOf(this.f11923a) + ")";
    }
}
