package com.google.android.gms.internal.ads;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.x2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1420x2 implements Y1 {

    /* renamed from: k, reason: collision with root package name */
    public final C0660fo f15259k = new C0660fo();

    /* renamed from: l, reason: collision with root package name */
    public final boolean f15260l;

    /* renamed from: m, reason: collision with root package name */
    public final int f15261m;

    /* renamed from: n, reason: collision with root package name */
    public final int f15262n;

    /* renamed from: o, reason: collision with root package name */
    public final String f15263o;

    /* renamed from: p, reason: collision with root package name */
    public final float f15264p;

    /* renamed from: q, reason: collision with root package name */
    public final int f15265q;

    public C1420x2(List list) {
        if (list.size() == 1 && (((byte[]) list.get(0)).length == 48 || ((byte[]) list.get(0)).length == 53)) {
            byte[] bArr = (byte[]) list.get(0);
            this.f15261m = bArr[24];
            this.f15262n = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
            this.f15263o = true == "Serif".equals(new String(bArr, 43, bArr.length + (-43), AbstractC1498yt.f15670c)) ? "serif" : "sans-serif";
            int i6 = bArr[25] * 20;
            this.f15265q = i6;
            boolean z5 = (bArr[0] & 32) != 0;
            this.f15260l = z5;
            if (z5) {
                this.f15264p = Math.max(0.0f, Math.min(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i6, 0.95f));
                return;
            } else {
                this.f15264p = 0.85f;
                return;
            }
        }
        this.f15261m = 0;
        this.f15262n = -1;
        this.f15263o = "sans-serif";
        this.f15260l = false;
        this.f15264p = 0.85f;
        this.f15265q = -1;
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, int i6, int i7, int i8, int i9, int i10) {
        if (i6 != i7) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i6 >>> 8) | ((i6 & 255) << 24)), i8, i9, i10 | 33);
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, int i6, int i7, int i8, int i9, int i10) {
        if (i6 != i7) {
            int i11 = i10 | 33;
            int i12 = i6 & 1;
            int i13 = i6 & 2;
            boolean z5 = true;
            if (i12 != 0) {
                if (i13 != 0) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i8, i9, i11);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i8, i9, i11);
                    z5 = false;
                }
            } else {
                if (i13 != 0) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), i8, i9, i11);
                }
                z5 = false;
            }
            if ((i6 & 4) == 0) {
                if (i12 == 0 && !z5) {
                    spannableStringBuilder.setSpan(new StyleSpan(0), i8, i9, i11);
                    return;
                }
                return;
            }
            spannableStringBuilder.setSpan(new UnderlineSpan(), i8, i9, i11);
        }
    }

    @Override // com.google.android.gms.internal.ads.Y1
    public final void c(int i6, int i7, C0413a2 c0413a2, byte[] bArr) {
        boolean z5;
        String a6;
        boolean z6;
        boolean z7;
        boolean z8;
        int i8;
        C0660fo c0660fo = this.f15259k;
        c0660fo.g(i6 + i7, bArr);
        c0660fo.i(i6);
        int i9 = 1;
        int i10 = 2;
        if (c0660fo.n() >= 2) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        int y5 = c0660fo.y();
        if (y5 == 0) {
            a6 = "";
        } else {
            int i11 = c0660fo.f12172b;
            Charset b2 = c0660fo.b();
            int i12 = c0660fo.f12172b - i11;
            if (b2 == null) {
                b2 = AbstractC1498yt.f15670c;
            }
            a6 = c0660fo.a(y5 - i12, b2);
        }
        if (a6.isEmpty()) {
            C1104pu c1104pu = AbstractC1191ru.f14031l;
            c0413a2.mo1k(new T1(Iu.f8795o, -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a6);
        b(spannableStringBuilder, this.f15261m, 0, 0, spannableStringBuilder.length(), 16711680);
        a(spannableStringBuilder, this.f15262n, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str = this.f15263o;
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float f6 = this.f15264p;
        while (c0660fo.n() >= 8) {
            int i13 = c0660fo.f12172b;
            int p5 = c0660fo.p();
            int p6 = c0660fo.p();
            if (p6 == 1937013100) {
                if (c0660fo.n() >= i10) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                K.M(z7);
                int y6 = c0660fo.y();
                int i14 = 0;
                while (i14 < y6) {
                    if (c0660fo.n() >= 12) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    K.M(z8);
                    int y7 = c0660fo.y();
                    int y8 = c0660fo.y();
                    c0660fo.j(i10);
                    int i15 = i14;
                    int u4 = c0660fo.u();
                    c0660fo.j(i9);
                    int p7 = c0660fo.p();
                    if (y8 > spannableStringBuilder.length()) {
                        AbstractC0821jb.x("Truncating styl end (" + y8 + ") to cueText.length() (" + spannableStringBuilder.length() + ").");
                        y8 = spannableStringBuilder.length();
                    }
                    if (y7 >= y8) {
                        AbstractC0821jb.x("Ignoring styl with start (" + y7 + ") >= end (" + y8 + ").");
                        i8 = i15;
                    } else {
                        i8 = i15;
                        int i16 = y8;
                        b(spannableStringBuilder, u4, this.f15261m, y7, i16, 0);
                        a(spannableStringBuilder, p7, this.f15262n, y7, i16, 0);
                    }
                    i14 = i8 + 1;
                    i9 = 1;
                    i10 = 2;
                }
            } else if (p6 == 1952608120 && this.f15260l) {
                if (c0660fo.n() >= 2) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                K.M(z6);
                f6 = Math.max(0.0f, Math.min(c0660fo.y() / this.f15265q, 0.95f));
                c0660fo.i(i13 + p5);
                i9 = 1;
                i10 = 2;
            }
            c0660fo.i(i13 + p5);
            i9 = 1;
            i10 = 2;
        }
        c0413a2.mo1k(new T1(AbstractC1191ru.o(new C0916li(spannableStringBuilder, null, null, null, f6, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, 0.0f)), -9223372036854775807L, -9223372036854775807L));
    }

    @Override // com.google.android.gms.internal.ads.Y1
    /* renamed from: e */
    public final /* synthetic */ void mo9e() {
    }
}
