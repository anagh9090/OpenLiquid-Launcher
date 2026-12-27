package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.g3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0676g3 implements InterfaceC0894l3 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0632f3 f12231a;

    /* renamed from: b, reason: collision with root package name */
    public final C0660fo f12232b = new C0660fo(32);

    /* renamed from: c, reason: collision with root package name */
    public int f12233c;

    /* renamed from: d, reason: collision with root package name */
    public int f12234d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f12235f;

    public C0676g3(InterfaceC0632f3 interfaceC0632f3) {
        this.f12231a = interfaceC0632f3;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0894l3
    public final void a(C1055op c1055op, H h6, C0850k3 c0850k3) {
        this.f12231a.a(c1055op, h6, c0850k3);
        this.f12235f = true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0894l3
    public final void b(int i6, C0660fo c0660fo) {
        int i7;
        boolean z5;
        int i8 = i6 & 1;
        if (i8 != 0) {
            i7 = c0660fo.f12172b + c0660fo.u();
        } else {
            i7 = -1;
        }
        if (this.f12235f) {
            if (i8 != 0) {
                this.f12235f = false;
                c0660fo.i(i7);
                this.f12234d = 0;
            } else {
                return;
            }
        }
        while (c0660fo.n() > 0) {
            int i9 = this.f12234d;
            C0660fo c0660fo2 = this.f12232b;
            if (i9 < 3) {
                if (i9 == 0) {
                    int u4 = c0660fo.u();
                    c0660fo.i(c0660fo.f12172b - 1);
                    if (u4 == 255) {
                        this.f12235f = true;
                        return;
                    }
                }
                int min = Math.min(c0660fo.n(), 3 - this.f12234d);
                c0660fo.e(c0660fo2.f12171a, this.f12234d, min);
                int i10 = this.f12234d + min;
                this.f12234d = i10;
                if (i10 == 3) {
                    c0660fo2.i(0);
                    c0660fo2.h(3);
                    c0660fo2.j(1);
                    int u5 = c0660fo2.u();
                    if ((u5 & 128) != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    int u6 = c0660fo2.u();
                    this.e = z5;
                    int i11 = (((u5 & 15) << 8) | u6) + 3;
                    this.f12233c = i11;
                    byte[] bArr = c0660fo2.f12171a;
                    if (bArr.length < i11) {
                        int length = bArr.length;
                        c0660fo2.d(Math.min(4098, Math.max(i11, length + length)));
                    }
                }
            } else {
                int min2 = Math.min(c0660fo.n(), this.f12233c - i9);
                c0660fo.e(c0660fo2.f12171a, this.f12234d, min2);
                int i12 = this.f12234d + min2;
                this.f12234d = i12;
                int i13 = this.f12233c;
                if (i12 != i13) {
                    continue;
                } else {
                    if (this.e) {
                        if (AbstractC1230sp.m(0, i13, -1, c0660fo2.f12171a) == 0) {
                            c0660fo2.h(this.f12233c - 4);
                        } else {
                            this.f12235f = true;
                            return;
                        }
                    } else {
                        c0660fo2.h(i13);
                    }
                    c0660fo2.i(0);
                    this.f12231a.c(c0660fo2);
                    this.f12234d = 0;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0894l3
    public final void f() {
        this.f12235f = true;
    }
}
