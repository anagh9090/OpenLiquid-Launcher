package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0498c0 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f11538a = new byte[10];

    /* renamed from: b, reason: collision with root package name */
    public boolean f11539b;

    /* renamed from: c, reason: collision with root package name */
    public int f11540c;

    /* renamed from: d, reason: collision with root package name */
    public long f11541d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f11542f;
    public int g;

    public final void a(InterfaceC0455b0 interfaceC0455b0, C0411a0 c0411a0) {
        if (this.f11540c > 0) {
            interfaceC0455b0.e(this.f11541d, this.e, this.f11542f, this.g, c0411a0);
            this.f11540c = 0;
        }
    }

    public final void b(InterfaceC0455b0 interfaceC0455b0, long j6, int i6, int i7, int i8, C0411a0 c0411a0) {
        boolean z5;
        if (this.g <= i7 + i8) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            if (this.f11539b) {
                int i9 = this.f11540c;
                int i10 = i9 + 1;
                this.f11540c = i10;
                if (i9 == 0) {
                    this.f11541d = j6;
                    this.e = i6;
                    this.f11542f = 0;
                }
                this.f11542f += i7;
                this.g = i8;
                if (i10 >= 16) {
                    a(interfaceC0455b0, c0411a0);
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("TrueHD chunk samples must be contiguous in the sample queue.");
    }

    public final void c(G g) {
        if (!this.f11539b) {
            byte[] bArr = this.f11538a;
            g.B(bArr, 0, 10);
            g.i();
            if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111 && (bArr[7] & 254) == 186) {
                this.f11539b = true;
            }
        }
    }
}
