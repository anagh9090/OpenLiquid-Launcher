package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class Q1 extends R1 {

    /* renamed from: o, reason: collision with root package name */
    public static final byte[] f9811o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: p, reason: collision with root package name */
    public static final byte[] f9812p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* renamed from: n, reason: collision with root package name */
    public boolean f9813n;

    public static boolean e(C0660fo c0660fo, byte[] bArr) {
        if (c0660fo.n() < 8) {
            return false;
        }
        int i6 = c0660fo.f12172b;
        byte[] bArr2 = new byte[8];
        c0660fo.e(bArr2, 0, 8);
        c0660fo.i(i6);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.google.android.gms.internal.ads.R1
    public final long a(C0660fo c0660fo) {
        byte[] bArr = c0660fo.f12171a;
        byte b2 = 0;
        byte b6 = bArr[0];
        if (bArr.length > 1) {
            b2 = bArr[1];
        }
        return (this.f9935i * K.X(b6, b2)) / 1000000;
    }

    @Override // com.google.android.gms.internal.ads.R1
    public final void b(boolean z5) {
        super.b(z5);
        if (z5) {
            this.f9813n = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.R1
    public final boolean c(C0660fo c0660fo, long j6, C0339Ob c0339Ob) {
        if (e(c0660fo, f9811o)) {
            byte[] copyOf = Arrays.copyOf(c0660fo.f12171a, c0660fo.f12173c);
            int i6 = copyOf[9] & 255;
            ArrayList P5 = K.P(copyOf);
            if (((A0) c0339Ob.f9613l) == null) {
                S s4 = new S();
                s4.b("audio/opus");
                s4.f10065y = i6;
                s4.f10066z = 48000;
                s4.f10054n = P5;
                c0339Ob.f9613l = new A0(s4);
                return true;
            }
        } else if (e(c0660fo, f9812p)) {
            K.w((A0) c0339Ob.f9613l);
            if (!this.f9813n) {
                this.f9813n = true;
                c0660fo.j(8);
                C1471y9 B5 = L.B(AbstractC1191ru.n((String[]) L.N(c0660fo, false, false).f13024l));
                if (B5 != null) {
                    A0 a02 = (A0) c0339Ob.f9613l;
                    a02.getClass();
                    S s5 = new S(a02);
                    s5.f10050j = B5.c(((A0) c0339Ob.f9613l).f7128k);
                    c0339Ob.f9613l = new A0(s5);
                }
            }
        } else {
            K.w((A0) c0339Ob.f9613l);
            return false;
        }
        return true;
    }
}
