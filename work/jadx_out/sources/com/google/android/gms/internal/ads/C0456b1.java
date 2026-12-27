package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;

/* renamed from: com.google.android.gms.internal.ads.b1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0456b1 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f11403a = new byte[8];

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f11404b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    public final C0586e1 f11405c = new C0586e1(0);

    /* renamed from: d, reason: collision with root package name */
    public C0922lo f11406d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f11407f;
    public long g;

    public final long a(B b2, int i6) {
        b2.C(this.f11403a, 0, i6, false);
        long j6 = 0;
        for (int i7 = 0; i7 < i6; i7++) {
            j6 = (j6 << 8) | (r0[i7] & 255);
        }
        return j6;
    }
}
