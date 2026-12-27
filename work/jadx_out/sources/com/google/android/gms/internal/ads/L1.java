package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class L1 extends R1 {

    /* renamed from: n, reason: collision with root package name */
    public N f9134n;

    /* renamed from: o, reason: collision with root package name */
    public C1112q1 f9135o;

    @Override // com.google.android.gms.internal.ads.R1
    public final long a(C0660fo c0660fo) {
        byte[] bArr = c0660fo.f12171a;
        if (bArr[0] == -1) {
            int i6 = (bArr[2] & 255) >> 4;
            if (i6 != 6) {
                if (i6 == 7) {
                    i6 = 7;
                }
                int b2 = K.b(i6, c0660fo);
                c0660fo.i(0);
                return b2;
            }
            c0660fo.j(4);
            c0660fo.E();
            int b22 = K.b(i6, c0660fo);
            c0660fo.i(0);
            return b22;
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.R1
    public final void b(boolean z5) {
        super.b(z5);
        if (z5) {
            this.f9134n = null;
            this.f9135o = null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.android.gms.internal.ads.q1, java.lang.Object] */
    @Override // com.google.android.gms.internal.ads.R1
    public final boolean c(C0660fo c0660fo, long j6, C0339Ob c0339Ob) {
        byte[] bArr = c0660fo.f12171a;
        N n2 = this.f9134n;
        if (n2 == null) {
            N n5 = new N(17, bArr);
            this.f9134n = n5;
            c0339Ob.f9613l = n5.b(Arrays.copyOfRange(bArr, 9, c0660fo.f12173c), null);
            return true;
        }
        byte b2 = bArr[0];
        if ((b2 & Byte.MAX_VALUE) == 3) {
            C0339Ob C2 = L.C(c0660fo);
            N n6 = new N(n2.f9397a, n2.f9398b, n2.f9399c, n2.f9400d, n2.e, n2.g, n2.f9402h, n2.f9404j, C2, n2.f9406l);
            this.f9134n = n6;
            ?? obj = new Object();
            obj.f13743m = n6;
            obj.f13744n = C2;
            obj.f13741k = -1L;
            obj.f13742l = -1L;
            this.f9135o = obj;
            return true;
        }
        if (b2 != -1) {
            return true;
        }
        C1112q1 c1112q1 = this.f9135o;
        if (c1112q1 != null) {
            c1112q1.f13741k = j6;
            c0339Ob.f9614m = c1112q1;
        }
        ((A0) c0339Ob.f9613l).getClass();
        return false;
    }
}
