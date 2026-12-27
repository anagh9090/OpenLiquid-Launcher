package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0673g0 implements F {

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f12207k = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f12208l;

    /* renamed from: m, reason: collision with root package name */
    public static final byte[] f12209m;

    /* renamed from: n, reason: collision with root package name */
    public static final byte[] f12210n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f12211o;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12213b;

    /* renamed from: c, reason: collision with root package name */
    public long f12214c;

    /* renamed from: d, reason: collision with root package name */
    public int f12215d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f12216f;

    /* renamed from: h, reason: collision with root package name */
    public H f12217h;

    /* renamed from: i, reason: collision with root package name */
    public InterfaceC0455b0 f12218i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f12219j;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f12212a = new byte[1];
    public int g = -1;

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f12208l = iArr;
        int i6 = AbstractC1230sp.f14158a;
        Charset charset = AbstractC1498yt.f15670c;
        f12209m = "#!AMR\n".getBytes(charset);
        f12210n = "#!AMR-WB\n".getBytes(charset);
        f12211o = iArr[8];
    }

    public final boolean a(B b2) {
        b2.f7259p = 0;
        byte[] bArr = f12209m;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        b2.D(bArr2, 0, length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.f12213b = false;
            b2.h(bArr.length);
            return true;
        }
        b2.f7259p = 0;
        byte[] bArr3 = f12210n;
        int length2 = bArr3.length;
        byte[] bArr4 = new byte[length2];
        b2.D(bArr4, 0, length2, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.f12213b = true;
        b2.h(bArr3.length);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void c() {
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void e(long j6, long j7) {
        this.f12214c = 0L;
        this.f12215d = 0;
        this.e = 0;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final /* synthetic */ F f() {
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0109 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0095 A[Catch: EOFException -> 0x009b, TryCatch #0 {EOFException -> 0x009b, blocks: (B:32:0x0066, B:34:0x0077, B:42:0x0095, B:44:0x00a2, B:48:0x009d, B:58:0x00db, B:59:0x00f3, B:60:0x00f4, B:61:0x0104), top: B:31:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009d A[Catch: EOFException -> 0x009b, TryCatch #0 {EOFException -> 0x009b, blocks: (B:32:0x0066, B:34:0x0077, B:42:0x0095, B:44:0x00a2, B:48:0x009d, B:58:0x00db, B:59:0x00f3, B:60:0x00f4, B:61:0x0104), top: B:31:0x0066 }] */
    @Override // com.google.android.gms.internal.ads.F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(G g, J j6) {
        int i6;
        String str;
        int i7;
        K.w(this.f12218i);
        int i8 = AbstractC1230sp.f14158a;
        if (((B) g).f7257n == 0 && !a((B) g)) {
            throw C1303ua.a(null, "Could not find AMR header.");
        }
        if (!this.f12219j) {
            this.f12219j = true;
            boolean z5 = this.f12213b;
            if (true != z5) {
                str = "audio/3gpp";
            } else {
                str = "audio/amr-wb";
            }
            if (true != z5) {
                i7 = 8000;
            } else {
                i7 = 16000;
            }
            InterfaceC0455b0 interfaceC0455b0 = this.f12218i;
            S s4 = new S();
            s4.b(str);
            s4.f10053m = f12211o;
            s4.f10065y = 1;
            s4.f10066z = i7;
            interfaceC0455b0.c(new A0(s4));
        }
        byte[] bArr = this.f12212a;
        int i9 = this.e;
        int i10 = 0;
        if (i9 == 0) {
            try {
                ((B) g).f7259p = 0;
                ((B) g).D(bArr, 0, 1, false);
                byte b2 = bArr[0];
                if ((b2 & 131) <= 0) {
                    boolean z6 = this.f12213b;
                    int i11 = (b2 >> 3) & 15;
                    if (z6) {
                        if (i11 >= 10) {
                            if (i11 > 13) {
                            }
                        }
                        if (!z6) {
                            i6 = f12208l[i11];
                        } else {
                            i6 = f12207k[i11];
                        }
                        i9 = i6;
                        this.f12215d = i9;
                        this.e = i9;
                        if (this.g == -1) {
                            this.g = i9;
                        }
                    }
                    if (!z6) {
                        if (i11 >= 12 && i11 <= 14) {
                        }
                        if (!z6) {
                        }
                        i9 = i6;
                        this.f12215d = i9;
                        this.e = i9;
                        if (this.g == -1) {
                        }
                    }
                    String str2 = "WB";
                    if (true != z6) {
                        str2 = "NB";
                    }
                    throw C1303ua.a(null, "Illegal AMR " + str2 + " frame type " + i11);
                }
                throw C1303ua.a(null, "Invalid padding bits for frame header " + ((int) b2));
            } catch (EOFException unused) {
            }
        }
        int d6 = this.f12218i.d(g, i9, true);
        if (d6 != -1) {
            int i12 = this.e - d6;
            this.e = i12;
            if (i12 <= 0) {
                this.f12218i.e(this.f12214c, 1, this.f12215d, 0, null);
                this.f12214c += 20000;
            }
            if (!this.f12216f) {
                return i10;
            }
            this.f12217h.t(new M(-9223372036854775807L, 0L));
            this.f12216f = true;
            return i10;
        }
        i10 = -1;
        if (!this.f12216f) {
        }
    }

    @Override // com.google.android.gms.internal.ads.F
    public final void i(H h6) {
        this.f12217h = h6;
        this.f12218i = h6.r(0, 1);
        h6.q();
    }

    @Override // com.google.android.gms.internal.ads.F
    public final List j() {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        return Iu.f8795o;
    }

    @Override // com.google.android.gms.internal.ads.F
    public final boolean k(G g) {
        return a((B) g);
    }
}
