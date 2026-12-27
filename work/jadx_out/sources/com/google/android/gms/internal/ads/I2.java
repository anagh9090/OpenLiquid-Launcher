package com.google.android.gms.internal.ads;

import java.util.List;

/* loaded from: classes.dex */
public final class I2 implements F {

    /* renamed from: c, reason: collision with root package name */
    public final C0660fo f8686c;

    /* renamed from: d, reason: collision with root package name */
    public final C0542d0 f8687d;
    public H e;

    /* renamed from: f, reason: collision with root package name */
    public long f8688f;

    /* renamed from: h, reason: collision with root package name */
    public boolean f8689h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f8690i;

    /* renamed from: a, reason: collision with root package name */
    public final J2 f8684a = new J2(0, null, true);

    /* renamed from: b, reason: collision with root package name */
    public final C0660fo f8685b = new C0660fo(2048);
    public long g = -1;

    public I2() {
        C0660fo c0660fo = new C0660fo(10);
        this.f8686c = c0660fo;
        byte[] bArr = c0660fo.f12171a;
        this.f8687d = new C0542d0(bArr.length, bArr);
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void e(long j6, long j7) {
        this.f8689h = false;
        this.f8684a.a();
        this.f8688f = j7;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ F f() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final int h(G g, J j6) {
        K.w(this.e);
        C0660fo c0660fo = this.f8685b;
        int e = ((B) g).e(c0660fo.f12171a, 0, 2048);
        if (!this.f8690i) {
            this.e.t(new M(-9223372036854775807L, 0L));
            this.f8690i = true;
        }
        if (e == -1) {
            return -1;
        }
        c0660fo.i(0);
        c0660fo.h(e);
        boolean z5 = this.f8689h;
        J2 j22 = this.f8684a;
        if (!z5) {
            j22.f8830t = this.f8688f;
            this.f8689h = true;
        }
        j22.c(c0660fo);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        this.e = h6;
        this.f8684a.e(h6, new C0850k3(Integer.MIN_VALUE, 0, 1));
        h6.q();
    }

    @Override // com.google.android.gms.internal.ads.F
    public final List j() {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        return Iu.f8795o;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final boolean k(G g) {
        C0660fo c0660fo;
        B b2;
        int i6 = 0;
        while (true) {
            c0660fo = this.f8686c;
            b2 = (B) g;
            b2.D(c0660fo.f12171a, 0, 10, false);
            c0660fo.i(0);
            if (c0660fo.w() != 4801587) {
                break;
            }
            c0660fo.j(3);
            int t5 = c0660fo.t();
            i6 += t5 + 10;
            b2.g(t5, false);
        }
        B b6 = (B) g;
        b6.f7259p = 0;
        b2.g(i6, false);
        if (this.g == -1) {
            this.g = i6;
        }
        int i7 = i6;
        int i8 = 0;
        int i9 = 0;
        do {
            b2.D(c0660fo.f12171a, 0, 2, false);
            c0660fo.i(0);
            if ((c0660fo.y() & 65526) == 65520) {
                i8++;
                if (i8 >= 4 && i9 > 188) {
                    return true;
                }
                b2.D(c0660fo.f12171a, 0, 4, false);
                C0542d0 c0542d0 = this.f8687d;
                c0542d0.r(14);
                int f6 = c0542d0.f(13);
                if (f6 <= 6) {
                    i7++;
                    b6.f7259p = 0;
                    b2.g(i7, false);
                } else {
                    b2.g(f6 - 6, false);
                    i9 += f6;
                }
            } else {
                i7++;
                b6.f7259p = 0;
                b2.g(i7, false);
            }
            i8 = 0;
            i9 = 0;
        } while (i7 - i6 < 8192);
        return false;
    }
}
