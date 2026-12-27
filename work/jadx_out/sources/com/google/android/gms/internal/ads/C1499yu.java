package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.ads.yu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1499yu extends Wu {

    /* renamed from: l, reason: collision with root package name */
    public final Object f15673l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f15674m;

    public C1499yu(Object obj) {
        super(0);
        this.f15673l = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f15674m;
    }

    @Override // com.google.android.gms.internal.ads.Wu, java.util.Iterator
    public final Object next() {
        if (!this.f15674m) {
            this.f15674m = true;
            return this.f15673l;
        }
        throw new NoSuchElementException();
    }
}
