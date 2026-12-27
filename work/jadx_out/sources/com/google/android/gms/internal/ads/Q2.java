package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class Q2 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0455b0 f9814a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9815b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9816c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9817d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f9818f;
    public long g;

    /* renamed from: h, reason: collision with root package name */
    public long f9819h;

    public Q2(InterfaceC0455b0 interfaceC0455b0) {
        this.f9814a = interfaceC0455b0;
    }

    public final void a(byte[] bArr, int i6, int i7) {
        boolean z5;
        if (this.f9816c) {
            int i8 = this.f9818f;
            int i9 = (i6 + 1) - i8;
            if (i9 < i7) {
                if (((bArr[i9] & 192) >> 6) == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.f9817d = z5;
                this.f9816c = false;
                return;
            }
            this.f9818f = (i7 - i6) + i8;
        }
    }

    public final void b(int i6, long j6, boolean z5) {
        boolean z6;
        if (this.f9819h != -9223372036854775807L) {
            z6 = true;
        } else {
            z6 = false;
        }
        K.W(z6);
        if (this.e == 182 && z5 && this.f9815b) {
            long j7 = j6 - this.g;
            boolean z7 = this.f9817d;
            this.f9814a.e(this.f9819h, z7 ? 1 : 0, (int) j7, i6, null);
        }
        if (this.e != 179) {
            this.g = j6;
        }
    }
}
