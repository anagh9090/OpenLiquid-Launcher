package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.nu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1016nu extends AbstractC0448au implements Serializable {

    /* renamed from: k, reason: collision with root package name */
    public final Object f13306k;

    /* renamed from: l, reason: collision with root package name */
    public final List f13307l;

    public C1016nu(Object obj, List list) {
        this.f13306k = obj;
        this.f13307l = list;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f13306k;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f13307l;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
