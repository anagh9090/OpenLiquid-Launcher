package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.Nf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0337Nf {

    /* renamed from: a, reason: collision with root package name */
    public final Map f9461a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f9462b;

    public /* synthetic */ C0337Nf(Map map, Map map2) {
        this.f9461a = map;
        this.f9462b = map2;
    }

    public Enum a(Object obj) {
        Enum r02 = (Enum) this.f9462b.get(obj);
        if (r02 != null) {
            return r02;
        }
        throw new GeneralSecurityException("Unable to convert object enum: ".concat(String.valueOf(obj)));
    }

    public Object b(Enum r32) {
        Object obj = this.f9461a.get(r32);
        if (obj != null) {
            return obj;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: ".concat(String.valueOf(r32)));
    }
}
