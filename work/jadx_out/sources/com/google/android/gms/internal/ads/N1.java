package com.google.android.gms.internal.ads;

import java.io.EOFException;

/* loaded from: classes.dex */
public final class N1 {

    /* renamed from: a, reason: collision with root package name */
    public final O1 f9410a = new O1();

    /* renamed from: b, reason: collision with root package name */
    public final C0660fo f9411b = new C0660fo(0, new byte[65025]);

    /* renamed from: c, reason: collision with root package name */
    public int f9412c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f9413d;
    public boolean e;

    public final boolean a(B b2) {
        int i6;
        boolean z5 = this.e;
        C0660fo c0660fo = this.f9411b;
        if (z5) {
            this.e = false;
            c0660fo.f(0);
        }
        while (true) {
            boolean z6 = true;
            if (this.e) {
                return true;
            }
            int i7 = this.f9412c;
            O1 o12 = this.f9410a;
            if (i7 < 0) {
                if (!o12.b(b2, -1L) || !o12.a(b2, true)) {
                    break;
                }
                int i8 = o12.f9535d;
                if ((o12.f9532a & 1) == 1 && c0660fo.f12173c == 0) {
                    i8 += b(0);
                    i6 = this.f9413d;
                } else {
                    i6 = 0;
                }
                try {
                    b2.h(i8);
                    this.f9412c = i6;
                    i7 = i6;
                } catch (EOFException unused) {
                }
            }
            int b6 = b(i7);
            int i9 = this.f9412c + this.f9413d;
            if (b6 > 0) {
                c0660fo.d(c0660fo.f12173c + b6);
                b2.C(c0660fo.f12171a, c0660fo.f12173c, b6, false);
                c0660fo.h(c0660fo.f12173c + b6);
                if (o12.f9536f[i9 - 1] == 255) {
                    z6 = false;
                }
                this.e = z6;
            }
            if (i9 == o12.f9534c) {
                i9 = -1;
            }
            this.f9412c = i9;
        }
        return false;
    }

    public final int b(int i6) {
        int i7;
        int i8 = 0;
        this.f9413d = 0;
        do {
            int i9 = this.f9413d;
            int i10 = i6 + i9;
            O1 o12 = this.f9410a;
            if (i10 >= o12.f9534c) {
                break;
            }
            this.f9413d = i9 + 1;
            i7 = o12.f9536f[i10];
            i8 += i7;
        } while (i7 == 255);
        return i8;
    }
}
