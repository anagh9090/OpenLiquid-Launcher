package com.google.android.gms.internal.ads;

import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class Nt implements Lt {

    /* renamed from: m, reason: collision with root package name */
    public static final C1189rs f9513m = new C1189rs(5);

    /* renamed from: k, reason: collision with root package name */
    public volatile Lt f9514k;

    /* renamed from: l, reason: collision with root package name */
    public Object f9515l;

    @Override // com.google.android.gms.internal.ads.Lt
    /* renamed from: b */
    public final Object mo5b() {
        Lt lt = this.f9514k;
        C1189rs c1189rs = f9513m;
        if (lt != c1189rs) {
            synchronized (this) {
                try {
                    if (this.f9514k != c1189rs) {
                        Object mo5b = this.f9514k.mo5b();
                        this.f9515l = mo5b;
                        this.f9514k = c1189rs;
                        return mo5b;
                    }
                } finally {
                }
            }
        }
        return this.f9515l;
    }

    public final String toString() {
        Object obj = this.f9514k;
        if (obj == f9513m) {
            obj = AbstractC1854a.o("<supplier that returned ", String.valueOf(this.f9515l), ">");
        }
        return AbstractC1854a.o("Suppliers.memoize(", String.valueOf(obj), ")");
    }
}
