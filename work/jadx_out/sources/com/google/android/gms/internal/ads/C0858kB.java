package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.kB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0858kB {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0901lA f12762a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12763b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f12764c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12765d;

    public C0858kB(AbstractC0901lA abstractC0901lA, String str, Object[] objArr) {
        this.f12762a = abstractC0901lA;
        this.f12763b = str;
        this.f12764c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f12765d = charAt;
            return;
        }
        int i6 = charAt & 8191;
        int i7 = 13;
        int i8 = 1;
        while (true) {
            int i9 = i8 + 1;
            char charAt2 = str.charAt(i8);
            if (charAt2 >= 55296) {
                i6 |= (charAt2 & 8191) << i7;
                i7 += 13;
                i8 = i9;
            } else {
                this.f12765d = i6 | (charAt2 << i7);
                return;
            }
        }
    }

    public final int a() {
        int i6 = this.f12765d;
        if ((i6 & 1) != 0) {
            return 1;
        }
        return (i6 & 4) == 4 ? 3 : 2;
    }
}
