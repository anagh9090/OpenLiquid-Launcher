package com.google.android.gms.internal.ads;

import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.fu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0666fu extends AbstractC0448au {

    /* renamed from: k, reason: collision with root package name */
    public final Object f12191k;

    /* renamed from: l, reason: collision with root package name */
    public int f12192l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0710gu f12193m;

    public C0666fu(C0710gu c0710gu, int i6) {
        this.f12193m = c0710gu;
        Object obj = C0710gu.f12300t;
        this.f12191k = c0710gu.b()[i6];
        this.f12192l = i6;
    }

    public final void a() {
        int i6 = this.f12192l;
        Object obj = this.f12191k;
        C0710gu c0710gu = this.f12193m;
        if (i6 != -1 && i6 < c0710gu.size()) {
            if (Ct.u(obj, c0710gu.b()[this.f12192l])) {
                return;
            }
        }
        Object obj2 = C0710gu.f12300t;
        this.f12192l = c0710gu.h(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f12191k;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C0710gu c0710gu = this.f12193m;
        Map d6 = c0710gu.d();
        if (d6 != null) {
            return d6.get(this.f12191k);
        }
        a();
        int i6 = this.f12192l;
        if (i6 == -1) {
            return null;
        }
        return c0710gu.c()[i6];
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C0710gu c0710gu = this.f12193m;
        Map d6 = c0710gu.d();
        Object obj2 = this.f12191k;
        if (d6 != null) {
            return d6.put(obj2, obj);
        }
        a();
        int i6 = this.f12192l;
        if (i6 == -1) {
            c0710gu.put(obj2, obj);
            return null;
        }
        Object obj3 = c0710gu.c()[i6];
        c0710gu.c()[this.f12192l] = obj;
        return obj3;
    }
}
