package com.google.android.gms.internal.ads;

import java.io.Serializable;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class Mt implements Serializable, Lt {

    /* renamed from: k, reason: collision with root package name */
    public final Lt f9384k;

    /* renamed from: l, reason: collision with root package name */
    public volatile transient boolean f9385l;

    /* renamed from: m, reason: collision with root package name */
    public transient Object f9386m;

    public Mt(Lt lt) {
        this.f9384k = lt;
    }

    @Override // com.google.android.gms.internal.ads.Lt
    /* renamed from: b */
    public final Object mo5b() {
        if (!this.f9385l) {
            synchronized (this) {
                try {
                    if (!this.f9385l) {
                        Object mo5b = this.f9384k.mo5b();
                        this.f9386m = mo5b;
                        this.f9385l = true;
                        return mo5b;
                    }
                } finally {
                }
            }
        }
        return this.f9386m;
    }

    public final String toString() {
        Object obj;
        if (this.f9385l) {
            obj = AbstractC1854a.o("<supplier that returned ", String.valueOf(this.f9386m), ">");
        } else {
            obj = this.f9384k;
        }
        return AbstractC1854a.o("Suppliers.memoize(", obj.toString(), ")");
    }
}
