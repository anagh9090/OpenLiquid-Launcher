package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.google.android.gms.internal.ads.wu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1411wu implements Iterator {

    /* renamed from: k, reason: collision with root package name */
    public static final EnumC1411wu f15241k;

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ EnumC1411wu[] f15242l;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Enum, com.google.android.gms.internal.ads.wu] */
    static {
        ?? r12 = new Enum("INSTANCE", 0);
        f15241k = r12;
        f15242l = new EnumC1411wu[]{r12};
    }

    public static EnumC1411wu[] values() {
        return (EnumC1411wu[]) f15242l.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        Ct.W("no calls to next() since the last call to remove()", false);
    }
}
