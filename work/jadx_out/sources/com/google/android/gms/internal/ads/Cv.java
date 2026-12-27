package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class Cv extends Ct {

    /* renamed from: l, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f7564l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicIntegerFieldUpdater f7565m;

    public Cv(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        super(9);
        this.f7564l = atomicReferenceFieldUpdater;
        this.f7565m = atomicIntegerFieldUpdater;
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final void B(Bv bv, Set set) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = this.f7564l;
            if (!atomicReferenceFieldUpdater.compareAndSet(bv, null, set)) {
                if (atomicReferenceFieldUpdater.get(bv) != null && atomicReferenceFieldUpdater.get(bv) != null) {
                    return;
                }
            } else {
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final int c(Bv bv) {
        return this.f7565m.decrementAndGet(bv);
    }
}
