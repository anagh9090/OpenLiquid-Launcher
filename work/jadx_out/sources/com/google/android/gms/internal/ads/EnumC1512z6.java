package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.z6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC1512z6 implements LA {
    UNSPECIFIED(0),
    CONNECTING(1),
    CONNECTED(2),
    DISCONNECTING(3),
    DISCONNECTED(4),
    SUSPENDED(5);


    /* renamed from: k, reason: collision with root package name */
    public final int f15743k;

    EnumC1512z6(int i6) {
        this.f15743k = i6;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.f15743k);
    }
}
