package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import r.C2044j;

/* renamed from: com.google.android.gms.internal.ads.j2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0805j2 implements Y1, Fv {

    /* renamed from: r, reason: collision with root package name */
    public static final byte[] f12579r = {0, 7, 8, 15};

    /* renamed from: s, reason: collision with root package name */
    public static final byte[] f12580s = {0, 119, -120, -1};

    /* renamed from: t, reason: collision with root package name */
    public static final byte[] f12581t = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: k, reason: collision with root package name */
    public Object f12582k;

    /* renamed from: l, reason: collision with root package name */
    public Object f12583l;

    /* renamed from: m, reason: collision with root package name */
    public Object f12584m;

    /* renamed from: n, reason: collision with root package name */
    public Object f12585n;

    /* renamed from: o, reason: collision with root package name */
    public Object f12586o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f12587p;

    /* renamed from: q, reason: collision with root package name */
    public Object f12588q;

    public /* synthetic */ C0805j2(Context context, L4 l42, E1.a aVar, m2.h hVar, Vm vm, Jq jq, String str) {
        this.f12582k = context;
        this.f12583l = l42;
        this.f12584m = aVar;
        this.f12585n = hVar;
        this.f12586o = vm;
        this.f12587p = jq;
        this.f12588q = str;
    }

    public static int a(int i6, int i7, int i8, int i9) {
        return (i6 << 24) | (i7 << 16) | (i8 << 8) | i9;
    }

    public static C0500c2 d(C0542d0 c0542d0, int i6) {
        int[] iArr;
        int f6;
        int f7;
        int i7;
        int i8;
        int i9 = 8;
        int f8 = c0542d0.f(8);
        c0542d0.t(8);
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] i10 = i();
        int[] j6 = j();
        int i11 = i6 - 2;
        while (i11 > 0) {
            int f9 = c0542d0.f(i9);
            int f10 = c0542d0.f(i9);
            if ((f10 & 128) != 0) {
                iArr = iArr2;
            } else if ((f10 & 64) != 0) {
                iArr = i10;
            } else {
                iArr = j6;
            }
            if ((f10 & 1) != 0) {
                i7 = c0542d0.f(i9);
                i8 = c0542d0.f(i9);
                f6 = c0542d0.f(i9);
                f7 = c0542d0.f(i9);
                i11 -= 6;
            } else {
                int f11 = c0542d0.f(6) << 2;
                int f12 = c0542d0.f(4) << 4;
                i11 -= 4;
                f6 = c0542d0.f(4) << 4;
                f7 = c0542d0.f(2) << 6;
                i7 = f11;
                i8 = f12;
            }
            if (i7 == 0) {
                f7 = 255;
            }
            if (i7 == 0) {
                f6 = 0;
            }
            if (i7 == 0) {
                i8 = 0;
            }
            double d6 = i7;
            double d7 = i8 - 128;
            double d8 = f6 - 128;
            iArr[f9] = a((byte) (255 - (f7 & 255)), Math.max(0, Math.min((int) ((1.402d * d7) + d6), 255)), Math.max(0, Math.min((int) ((d6 - (0.34414d * d8)) - (d7 * 0.71414d)), 255)), Math.max(0, Math.min((int) ((d8 * 1.772d) + d6), 255)));
            f8 = f8;
            j6 = j6;
            i9 = 8;
        }
        return new C0500c2(f8, iArr2, i10, j6);
    }

    public static C0587e2 f(C0542d0 c0542d0) {
        byte[] bArr;
        boolean z5;
        int f6 = c0542d0.f(16);
        c0542d0.t(4);
        int f7 = c0542d0.f(2);
        boolean v5 = c0542d0.v();
        boolean z6 = true;
        c0542d0.t(1);
        byte[] bArr2 = AbstractC1230sp.f14162f;
        if (f7 == 1) {
            c0542d0.t(c0542d0.f(8) * 16);
        } else if (f7 == 0) {
            int f8 = c0542d0.f(16);
            int f9 = c0542d0.f(16);
            if (f8 > 0) {
                bArr2 = new byte[f8];
                if (c0542d0.f11682d == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                K.W(z5);
                System.arraycopy(c0542d0.f11680b, c0542d0.f11681c, bArr2, 0, f8);
                c0542d0.f11681c += f8;
                c0542d0.w();
            }
            if (f9 > 0) {
                bArr = new byte[f9];
                if (c0542d0.f11682d != 0) {
                    z6 = false;
                }
                K.W(z6);
                System.arraycopy(c0542d0.f11680b, c0542d0.f11681c, bArr, 0, f9);
                c0542d0.f11681c += f9;
                c0542d0.w();
                return new C0587e2(f6, v5, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new C0587e2(f6, v5, bArr2, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0110 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013c A[LOOP:2: B:35:0x00a2->B:47:0x013c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f2 A[LOOP:3: B:82:0x015c->B:94:0x01f2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01eb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void g(byte[] bArr, int[] iArr, int i6, int i7, int i8, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        boolean z5;
        int f6;
        int i9;
        boolean z6;
        int i10;
        int f7;
        int i11;
        byte[] bArr4;
        boolean z7;
        int i12;
        int f8;
        int f9;
        int i13;
        boolean z8;
        int f10;
        Paint paint2 = paint;
        C0542d0 c0542d0 = new C0542d0(bArr.length, bArr);
        int i14 = i7;
        int i15 = i8;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        byte[] bArr7 = null;
        while (c0542d0.a() != 0) {
            int f11 = c0542d0.f(8);
            if (f11 != 240) {
                int i16 = 3;
                int i17 = 4;
                switch (f11) {
                    case 16:
                        if (i6 == 3) {
                            if (bArr5 == null) {
                                bArr3 = f12580s;
                                bArr2 = bArr3;
                                z5 = false;
                                while (true) {
                                    f6 = c0542d0.f(2);
                                    if (f6 != 0) {
                                        z6 = z5;
                                        i9 = f6;
                                    } else {
                                        if (c0542d0.v()) {
                                            f7 = c0542d0.f(3) + 3;
                                            i9 = c0542d0.f(2);
                                        } else if (c0542d0.v()) {
                                            z6 = z5;
                                            i9 = 0;
                                        } else {
                                            int f12 = c0542d0.f(2);
                                            if (f12 != 0) {
                                                if (f12 != 1) {
                                                    if (f12 != 2) {
                                                        if (f12 != 3) {
                                                            z6 = z5;
                                                            i9 = 0;
                                                        } else {
                                                            f7 = c0542d0.f(8) + 29;
                                                            i9 = c0542d0.f(2);
                                                        }
                                                    } else {
                                                        z6 = z5;
                                                        i10 = c0542d0.f(4) + 12;
                                                        i9 = c0542d0.f(2);
                                                    }
                                                } else {
                                                    z6 = z5;
                                                    i9 = 0;
                                                    i10 = 2;
                                                }
                                                if (i10 == 0 && paint2 != null) {
                                                    int i18 = i15 + 1;
                                                    float f13 = i15;
                                                    if (bArr2 != 0) {
                                                        i9 = bArr2[i9];
                                                    }
                                                    paint2.setColor(iArr[i9]);
                                                    i11 = i14;
                                                    canvas.drawRect(i14, f13, i14 + i10, i18, paint2);
                                                } else {
                                                    i11 = i14;
                                                }
                                                i14 = i11 + i10;
                                                if (!z6) {
                                                    c0542d0.k();
                                                    break;
                                                } else {
                                                    paint2 = paint;
                                                    z5 = z6;
                                                }
                                            } else {
                                                i9 = 0;
                                                z6 = true;
                                            }
                                            i10 = 0;
                                            if (i10 == 0) {
                                            }
                                            i11 = i14;
                                            i14 = i11 + i10;
                                            if (!z6) {
                                            }
                                        }
                                        z6 = z5;
                                        i10 = f7;
                                        if (i10 == 0) {
                                        }
                                        i11 = i14;
                                        i14 = i11 + i10;
                                        if (!z6) {
                                        }
                                    }
                                    i10 = 1;
                                    if (i10 == 0) {
                                    }
                                    i11 = i14;
                                    i14 = i11 + i10;
                                    if (!z6) {
                                    }
                                }
                            } else {
                                bArr2 = bArr5;
                                z5 = false;
                                while (true) {
                                    f6 = c0542d0.f(2);
                                    if (f6 != 0) {
                                    }
                                    i10 = 1;
                                    if (i10 == 0) {
                                    }
                                    i11 = i14;
                                    i14 = i11 + i10;
                                    if (!z6) {
                                    }
                                    paint2 = paint;
                                    z5 = z6;
                                }
                            }
                        } else {
                            if (i6 == 2) {
                                if (bArr7 == null) {
                                    bArr3 = f12579r;
                                    bArr2 = bArr3;
                                } else {
                                    bArr2 = bArr7;
                                }
                            } else {
                                bArr2 = null;
                            }
                            z5 = false;
                            while (true) {
                                f6 = c0542d0.f(2);
                                if (f6 != 0) {
                                }
                                i10 = 1;
                                if (i10 == 0) {
                                }
                                i11 = i14;
                                i14 = i11 + i10;
                                if (!z6) {
                                }
                                paint2 = paint;
                                z5 = z6;
                            }
                        }
                    case 17:
                        if (i6 == 3) {
                            if (bArr6 == null) {
                                bArr4 = f12581t;
                            } else {
                                bArr4 = bArr6;
                            }
                        } else {
                            bArr4 = null;
                        }
                        boolean z9 = false;
                        while (true) {
                            int f14 = c0542d0.f(i17);
                            if (f14 != 0) {
                                z7 = z9;
                            } else if (!c0542d0.v()) {
                                int f15 = c0542d0.f(i16);
                                if (f15 != 0) {
                                    z7 = z9;
                                    i12 = f15 + 2;
                                    f14 = 0;
                                    if (i12 == 0 && paint2 != null) {
                                        int i19 = i15 + 1;
                                        float f16 = i15;
                                        if (bArr4 != 0) {
                                            f14 = bArr4[f14];
                                        }
                                        paint2.setColor(iArr[f14]);
                                        i13 = i14;
                                        canvas.drawRect(i14, f16, i14 + i12, i19, paint2);
                                    } else {
                                        i13 = i14;
                                    }
                                    i14 = i13 + i12;
                                    if (!z7) {
                                        c0542d0.k();
                                        continue;
                                    } else {
                                        z9 = z7;
                                        i16 = 3;
                                        i17 = 4;
                                    }
                                } else {
                                    f14 = 0;
                                    z7 = true;
                                    i12 = 0;
                                    if (i12 == 0) {
                                    }
                                    i13 = i14;
                                    i14 = i13 + i12;
                                    if (!z7) {
                                    }
                                }
                            } else {
                                if (!c0542d0.v()) {
                                    f8 = c0542d0.f(2) + i17;
                                    f9 = c0542d0.f(i17);
                                } else {
                                    int f17 = c0542d0.f(2);
                                    if (f17 != 0) {
                                        if (f17 != 1) {
                                            if (f17 != 2) {
                                                if (f17 != i16) {
                                                    z7 = z9;
                                                    f14 = 0;
                                                    i12 = 0;
                                                    if (i12 == 0) {
                                                    }
                                                    i13 = i14;
                                                    i14 = i13 + i12;
                                                    if (!z7) {
                                                    }
                                                } else {
                                                    f8 = c0542d0.f(8) + 25;
                                                    f9 = c0542d0.f(i17);
                                                }
                                            } else {
                                                f8 = c0542d0.f(i17) + 9;
                                                f9 = c0542d0.f(i17);
                                            }
                                        } else {
                                            z7 = z9;
                                            f14 = 0;
                                            i12 = 2;
                                            if (i12 == 0) {
                                            }
                                            i13 = i14;
                                            i14 = i13 + i12;
                                            if (!z7) {
                                            }
                                        }
                                    } else {
                                        z7 = z9;
                                        f14 = 0;
                                    }
                                }
                                i12 = f8;
                                f14 = f9;
                                z7 = z9;
                                if (i12 == 0) {
                                }
                                i13 = i14;
                                i14 = i13 + i12;
                                if (!z7) {
                                }
                            }
                            i12 = 1;
                            if (i12 == 0) {
                            }
                            i13 = i14;
                            i14 = i13 + i12;
                            if (!z7) {
                            }
                        }
                    case 18:
                        int i20 = i14;
                        boolean z10 = false;
                        while (true) {
                            int f18 = c0542d0.f(8);
                            if (f18 != 0) {
                                z8 = z10;
                                f10 = 1;
                            } else if (!c0542d0.v()) {
                                int f19 = c0542d0.f(7);
                                if (f19 != 0) {
                                    z8 = z10;
                                    f10 = f19;
                                    f18 = 0;
                                } else {
                                    f18 = 0;
                                    z8 = true;
                                    f10 = 0;
                                }
                            } else {
                                z8 = z10;
                                f10 = c0542d0.f(7);
                                f18 = c0542d0.f(8);
                            }
                            if (f10 != 0 && paint2 != null) {
                                paint2.setColor(iArr[f18]);
                                canvas.drawRect(i20, i15, i20 + f10, i15 + 1, paint2);
                            }
                            i20 += f10;
                            if (!z8) {
                                z10 = z8;
                            } else {
                                i14 = i20;
                                continue;
                            }
                        }
                    default:
                        switch (f11) {
                            case 32:
                                bArr7 = h(4, 4, c0542d0);
                                break;
                            case 33:
                                bArr5 = h(4, 8, c0542d0);
                                break;
                            case 34:
                                bArr6 = h(16, 8, c0542d0);
                                break;
                            default:
                                continue;
                        }
                }
            } else {
                i15 += 2;
                i14 = i7;
            }
            paint2 = paint;
        }
    }

    public static byte[] h(int i6, int i7, C0542d0 c0542d0) {
        byte[] bArr = new byte[i6];
        for (int i8 = 0; i8 < i6; i8++) {
            bArr[i8] = (byte) c0542d0.f(i7);
        }
        return bArr;
    }

    public static int[] i() {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i11 = 1; i11 < 16; i11++) {
            int i12 = i11 & 4;
            int i13 = i11 & 2;
            int i14 = i11 & 1;
            if (i11 < 8) {
                if (1 != i14) {
                    i8 = 0;
                } else {
                    i8 = 255;
                }
                if (i13 != 0) {
                    i9 = 255;
                } else {
                    i9 = 0;
                }
                if (i12 != 0) {
                    i10 = 255;
                } else {
                    i10 = 0;
                }
                iArr[i11] = a(255, i8, i9, i10);
            } else {
                int i15 = 127;
                if (1 != i14) {
                    i6 = 0;
                } else {
                    i6 = 127;
                }
                if (i13 != 0) {
                    i7 = 127;
                } else {
                    i7 = 0;
                }
                if (i12 == 0) {
                    i15 = 0;
                }
                iArr[i11] = a(255, i6, i7, i15);
            }
        }
        return iArr;
    }

    public static int[] j() {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i24 = 0; i24 < 256; i24++) {
            int i25 = 255;
            if (i24 < 8) {
                int i26 = i24 & 2;
                int i27 = i24 & 4;
                if (1 != (i24 & 1)) {
                    i22 = 0;
                } else {
                    i22 = 255;
                }
                if (i26 != 0) {
                    i23 = 255;
                } else {
                    i23 = 0;
                }
                if (i27 == 0) {
                    i25 = 0;
                }
                iArr[i24] = a(63, i22, i23, i25);
            } else {
                int i28 = i24 & 136;
                int i29 = 170;
                int i30 = 85;
                if (i28 != 0) {
                    if (i28 != 8) {
                        int i31 = 43;
                        if (i28 != 128) {
                            if (i28 == 136) {
                                int i32 = i24 & 16;
                                int i33 = i24 & 32;
                                int i34 = i24 & 2;
                                int i35 = i24 & 64;
                                int i36 = i24 & 4;
                                if (1 != (i24 & 1)) {
                                    i18 = 0;
                                } else {
                                    i18 = 43;
                                }
                                if (i32 != 0) {
                                    i19 = 85;
                                } else {
                                    i19 = 0;
                                }
                                if (i34 != 0) {
                                    i20 = 43;
                                } else {
                                    i20 = 0;
                                }
                                if (i33 != 0) {
                                    i21 = 85;
                                } else {
                                    i21 = 0;
                                }
                                if (i36 == 0) {
                                    i31 = 0;
                                }
                                if (i35 == 0) {
                                    i30 = 0;
                                }
                                iArr[i24] = a(255, i18 + i19, i20 + i21, i31 + i30);
                            }
                        } else {
                            int i37 = i24 & 16;
                            int i38 = i24 & 32;
                            int i39 = i24 & 2;
                            int i40 = i24 & 64;
                            int i41 = i24 & 4;
                            if (1 != (i24 & 1)) {
                                i14 = 0;
                            } else {
                                i14 = 43;
                            }
                            int i42 = i14 + 127;
                            if (i37 != 0) {
                                i15 = 85;
                            } else {
                                i15 = 0;
                            }
                            if (i39 != 0) {
                                i16 = 43;
                            } else {
                                i16 = 0;
                            }
                            int i43 = i16 + 127;
                            if (i38 != 0) {
                                i17 = 85;
                            } else {
                                i17 = 0;
                            }
                            if (i41 == 0) {
                                i31 = 0;
                            }
                            int i44 = i31 + 127;
                            if (i40 == 0) {
                                i30 = 0;
                            }
                            iArr[i24] = a(255, i42 + i15, i43 + i17, i44 + i30);
                        }
                    } else {
                        int i45 = i24 & 16;
                        int i46 = i24 & 32;
                        int i47 = i24 & 2;
                        int i48 = i24 & 64;
                        int i49 = i24 & 4;
                        if (1 != (i24 & 1)) {
                            i10 = 0;
                        } else {
                            i10 = 85;
                        }
                        if (i45 != 0) {
                            i11 = 170;
                        } else {
                            i11 = 0;
                        }
                        if (i47 != 0) {
                            i12 = 85;
                        } else {
                            i12 = 0;
                        }
                        if (i46 != 0) {
                            i13 = 170;
                        } else {
                            i13 = 0;
                        }
                        if (i49 == 0) {
                            i30 = 0;
                        }
                        if (i48 == 0) {
                            i29 = 0;
                        }
                        int i50 = i10 + i11;
                        iArr[i24] = a(127, i50, i12 + i13, i30 + i29);
                    }
                } else {
                    int i51 = i24 & 16;
                    int i52 = i24 & 32;
                    int i53 = i24 & 2;
                    int i54 = i24 & 64;
                    int i55 = i24 & 4;
                    if (1 != (i24 & 1)) {
                        i6 = 0;
                    } else {
                        i6 = 85;
                    }
                    if (i51 != 0) {
                        i7 = 170;
                    } else {
                        i7 = 0;
                    }
                    if (i53 != 0) {
                        i8 = 85;
                    } else {
                        i8 = 0;
                    }
                    if (i52 != 0) {
                        i9 = 170;
                    } else {
                        i9 = 0;
                    }
                    if (i55 == 0) {
                        i30 = 0;
                    }
                    if (i54 == 0) {
                        i29 = 0;
                    }
                    int i56 = i6 + i7;
                    iArr[i24] = a(255, i56, i8 + i9, i30 + i29);
                }
            }
        }
        return iArr;
    }

    @Override // com.google.android.gms.internal.ads.Fv, com.google.android.gms.internal.ads.Lt
    /* renamed from: b */
    public W2.a mo5b() {
        C0515ca c0515ca = A1.r.f67A.f71d;
        I2.F f6 = new I2.F(0, 0, 0);
        C1073p6 c1073p6 = new C1073p6();
        Context context = (Context) this.f12582k;
        E1.a aVar = (E1.a) this.f12584m;
        m2.h hVar = (m2.h) this.f12585n;
        C0354Qe f7 = C0515ca.f(aVar, f6, context, (L4) this.f12583l, c1073p6, null, null, (Vm) this.f12586o, null, null, (Jq) this.f12587p, "", hVar, false, false);
        C0897l6 c0897l6 = new C0897l6(f7);
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = f7.f9850k;
        viewTreeObserverOnGlobalLayoutListenerC0366Se.f10198x.f10826q = new C0330Me(c0897l6, 0);
        viewTreeObserverOnGlobalLayoutListenerC0366Se.loadUrl((String) this.f12588q);
        return c0897l6;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01e9, code lost:
    
        r5.u(r12 - r5.c());
     */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object, com.google.android.gms.internal.ads.e1] */
    @Override // com.google.android.gms.internal.ads.Y1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(int i6, int i7, C0413a2 c0413a2, byte[] bArr) {
        C0763i2 c0763i2;
        T1 t12;
        int i8;
        int i9;
        int i10;
        C0763i2 c0763i22;
        Canvas canvas;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        Paint paint;
        int[] iArr;
        C0675g2 c0675g2;
        int i16;
        int i17;
        int i18;
        int i19;
        C0542d0 c0542d0 = new C0542d0(i6 + i7, bArr);
        c0542d0.r(i6);
        while (true) {
            int a6 = c0542d0.a();
            c0763i2 = (C0763i2) this.f12587p;
            if (a6 >= 48 && c0542d0.f(8) == 15) {
                int f6 = c0542d0.f(8);
                int f7 = c0542d0.f(16);
                int f8 = c0542d0.f(16);
                int c6 = c0542d0.c() + f8;
                if (f8 * 8 > c0542d0.a()) {
                    AbstractC0821jb.x("Data field length exceeds limit");
                    c0542d0.t(c0542d0.a());
                } else {
                    switch (f6) {
                        case 16:
                            if (f7 == c0763i2.f12437a) {
                                C0586e1 c0586e1 = c0763i2.f12443i;
                                c0542d0.f(8);
                                int f9 = c0542d0.f(4);
                                int f10 = c0542d0.f(2);
                                c0542d0.t(2);
                                SparseArray sparseArray = new SparseArray();
                                for (int i20 = f8 - 2; i20 > 0; i20 -= 6) {
                                    int f11 = c0542d0.f(8);
                                    c0542d0.t(8);
                                    sparseArray.put(f11, new C0631f2(c0542d0.f(16), c0542d0.f(16)));
                                }
                                ?? obj = new Object();
                                obj.f11936k = f9;
                                obj.f11937l = f10;
                                obj.f11938m = sparseArray;
                                if (f10 != 0) {
                                    c0763i2.f12443i = obj;
                                    c0763i2.f12439c.clear();
                                    c0763i2.f12440d.clear();
                                    c0763i2.e.clear();
                                    break;
                                } else if (c0586e1 != null && c0586e1.f11936k != f9) {
                                    c0763i2.f12443i = obj;
                                    break;
                                }
                            }
                            break;
                        case 17:
                            C0586e1 c0586e12 = c0763i2.f12443i;
                            if (f7 == c0763i2.f12437a && c0586e12 != null) {
                                int f12 = c0542d0.f(8);
                                c0542d0.t(4);
                                boolean v5 = c0542d0.v();
                                c0542d0.t(3);
                                int f13 = c0542d0.f(16);
                                int f14 = c0542d0.f(16);
                                c0542d0.f(3);
                                int f15 = c0542d0.f(3);
                                c0542d0.t(2);
                                int f16 = c0542d0.f(8);
                                int f17 = c0542d0.f(8);
                                int f18 = c0542d0.f(4);
                                int f19 = c0542d0.f(2);
                                c0542d0.t(2);
                                int i21 = f8 - 10;
                                SparseArray sparseArray2 = new SparseArray();
                                while (i21 > 0) {
                                    int f20 = c0542d0.f(16);
                                    int f21 = c0542d0.f(2);
                                    c0542d0.f(2);
                                    int f22 = c0542d0.f(12);
                                    c0542d0.t(4);
                                    int f23 = c0542d0.f(12);
                                    int i22 = i21 - 6;
                                    if (f21 != 1 && f21 != 2) {
                                        i21 = i22;
                                    } else {
                                        c0542d0.f(8);
                                        c0542d0.f(8);
                                        i21 -= 8;
                                    }
                                    sparseArray2.put(f20, new C0719h2(f22, f23));
                                }
                                C0675g2 c0675g22 = new C0675g2(f12, v5, f13, f14, f15, f16, f17, f18, f19, sparseArray2);
                                SparseArray sparseArray3 = c0763i2.f12439c;
                                if (c0586e12.f11937l == 0 && (c0675g2 = (C0675g2) sparseArray3.get(f12)) != null) {
                                    int i23 = 0;
                                    while (true) {
                                        SparseArray sparseArray4 = c0675g2.f12230j;
                                        if (i23 < sparseArray4.size()) {
                                            c0675g22.f12230j.put(sparseArray4.keyAt(i23), (C0719h2) sparseArray4.valueAt(i23));
                                            i23++;
                                        }
                                    }
                                }
                                sparseArray3.put(c0675g22.f12223a, c0675g22);
                                break;
                            }
                            break;
                        case 18:
                            if (f7 == c0763i2.f12437a) {
                                C0500c2 d6 = d(c0542d0, f8);
                                c0763i2.f12440d.put(d6.f11593a, d6);
                                break;
                            } else if (f7 == c0763i2.f12438b) {
                                C0500c2 d7 = d(c0542d0, f8);
                                c0763i2.f12441f.put(d7.f11593a, d7);
                                break;
                            }
                            break;
                        case 19:
                            if (f7 == c0763i2.f12437a) {
                                C0587e2 f24 = f(c0542d0);
                                c0763i2.e.put(f24.f11939a, f24);
                                break;
                            } else if (f7 == c0763i2.f12438b) {
                                C0587e2 f25 = f(c0542d0);
                                c0763i2.g.put(f25.f11939a, f25);
                                break;
                            }
                            break;
                        case 20:
                            if (f7 == c0763i2.f12437a) {
                                c0542d0.t(4);
                                boolean v6 = c0542d0.v();
                                c0542d0.t(3);
                                int f26 = c0542d0.f(16);
                                int f27 = c0542d0.f(16);
                                if (v6) {
                                    int f28 = c0542d0.f(16);
                                    int f29 = c0542d0.f(16);
                                    int f30 = c0542d0.f(16);
                                    i16 = f29;
                                    i17 = c0542d0.f(16);
                                    i19 = f30;
                                    i18 = f28;
                                } else {
                                    i16 = f26;
                                    i17 = f27;
                                    i18 = 0;
                                    i19 = 0;
                                }
                                c0763i2.f12442h = new C0544d2(f26, f27, i18, i16, i19, i17);
                                break;
                            }
                            break;
                    }
                }
            }
        }
        C0586e1 c0586e13 = c0763i2.f12443i;
        if (c0586e13 == null) {
            C1104pu c1104pu = AbstractC1191ru.f14031l;
            t12 = new T1(Iu.f8795o, -9223372036854775807L, -9223372036854775807L);
        } else {
            C0544d2 c0544d2 = c0763i2.f12442h;
            if (c0544d2 == null) {
                c0544d2 = (C0544d2) this.f12585n;
            }
            Bitmap bitmap = (Bitmap) this.f12588q;
            Canvas canvas2 = (Canvas) this.f12584m;
            if (bitmap == null || c0544d2.f11742a + 1 != bitmap.getWidth() || c0544d2.f11743b + 1 != ((Bitmap) this.f12588q).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(c0544d2.f11742a + 1, c0544d2.f11743b + 1, Bitmap.Config.ARGB_8888);
                this.f12588q = createBitmap;
                canvas2.setBitmap(createBitmap);
            }
            ArrayList arrayList = new ArrayList();
            int i24 = 0;
            while (true) {
                SparseArray sparseArray5 = (SparseArray) c0586e13.f11938m;
                if (i24 < sparseArray5.size()) {
                    canvas2.save();
                    C0631f2 c0631f2 = (C0631f2) sparseArray5.valueAt(i24);
                    C0675g2 c0675g23 = (C0675g2) c0763i2.f12439c.get(sparseArray5.keyAt(i24));
                    int i25 = c0631f2.f12095a + c0544d2.f11744c;
                    int i26 = c0631f2.f12096b + c0544d2.e;
                    int min = Math.min(c0675g23.f12225c + i25, c0544d2.f11745d);
                    int i27 = c0675g23.f12226d;
                    int i28 = i26 + i27;
                    canvas2.clipRect(i25, i26, min, Math.min(i28, c0544d2.f11746f));
                    SparseArray sparseArray6 = c0763i2.f12440d;
                    int i29 = c0675g23.f12227f;
                    C0500c2 c0500c2 = (C0500c2) sparseArray6.get(i29);
                    if (c0500c2 == null && (c0500c2 = (C0500c2) c0763i2.f12441f.get(i29)) == null) {
                        c0500c2 = (C0500c2) this.f12586o;
                    }
                    int i30 = 0;
                    while (true) {
                        SparseArray sparseArray7 = c0675g23.f12230j;
                        if (i30 < sparseArray7.size()) {
                            int keyAt = sparseArray7.keyAt(i30);
                            C0719h2 c0719h2 = (C0719h2) sparseArray7.valueAt(i30);
                            C0586e1 c0586e14 = c0586e13;
                            C0587e2 c0587e2 = (C0587e2) c0763i2.e.get(keyAt);
                            if (c0587e2 == null) {
                                c0587e2 = (C0587e2) c0763i2.g.get(keyAt);
                            }
                            if (c0587e2 != null) {
                                if (c0587e2.f11940b) {
                                    paint = null;
                                } else {
                                    paint = (Paint) this.f12582k;
                                }
                                i10 = i24;
                                int i31 = c0719h2.f12329a + i25;
                                int i32 = c0719h2.f12330b + i26;
                                int i33 = i25;
                                int i34 = c0675g23.e;
                                if (i34 == 3) {
                                    iArr = c0500c2.f11596d;
                                } else if (i34 == 2) {
                                    iArr = c0500c2.f11595c;
                                } else {
                                    iArr = c0500c2.f11594b;
                                }
                                canvas = canvas2;
                                int i35 = i26;
                                int[] iArr2 = iArr;
                                i12 = i33;
                                i13 = i30;
                                c0763i22 = c0763i2;
                                i15 = i28;
                                Paint paint2 = paint;
                                i11 = i35;
                                i14 = i27;
                                g(c0587e2.f11941c, iArr2, i34, i31, i32, paint2, canvas);
                                g(c0587e2.f11942d, iArr2, i34, i31, i32 + 1, paint2, canvas);
                            } else {
                                i10 = i24;
                                c0763i22 = c0763i2;
                                canvas = canvas2;
                                i11 = i26;
                                i12 = i25;
                                i13 = i30;
                                i14 = i27;
                                i15 = i28;
                            }
                            i30 = i13 + 1;
                            i25 = i12;
                            i26 = i11;
                            i28 = i15;
                            i27 = i14;
                            canvas2 = canvas;
                            c0586e13 = c0586e14;
                            i24 = i10;
                            c0763i2 = c0763i22;
                        } else {
                            C0586e1 c0586e15 = c0586e13;
                            int i36 = i24;
                            C0763i2 c0763i23 = c0763i2;
                            Canvas canvas3 = canvas2;
                            int i37 = i26;
                            int i38 = i25;
                            int i39 = i27;
                            int i40 = i28;
                            float f31 = i37;
                            float f32 = i38;
                            boolean z5 = c0675g23.f12224b;
                            int i41 = c0675g23.f12225c;
                            if (z5) {
                                int i42 = c0675g23.e;
                                if (i42 == 3) {
                                    i9 = c0500c2.f11596d[c0675g23.g];
                                } else if (i42 == 2) {
                                    i9 = c0500c2.f11595c[c0675g23.f12228h];
                                } else {
                                    i9 = c0500c2.f11594b[c0675g23.f12229i];
                                }
                                Paint paint3 = (Paint) this.f12583l;
                                paint3.setColor(i9);
                                float f33 = i38 + i41;
                                float f34 = i40;
                                i8 = i41;
                                canvas2 = canvas3;
                                canvas2.drawRect(f32, f31, f33, f34, paint3);
                            } else {
                                i8 = i41;
                                canvas2 = canvas3;
                            }
                            Bitmap createBitmap2 = Bitmap.createBitmap((Bitmap) this.f12588q, i38, i37, i8, i39);
                            float f35 = c0544d2.f11742a;
                            float f36 = c0544d2.f11743b;
                            arrayList.add(new C0916li(null, null, null, createBitmap2, f31 / f36, 0, 0, f32 / f35, 0, Integer.MIN_VALUE, -3.4028235E38f, i8 / f35, i39 / f36, Integer.MIN_VALUE, 0.0f));
                            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                            canvas2.restore();
                            i24 = i36 + 1;
                            c0586e13 = c0586e15;
                            c0763i2 = c0763i23;
                        }
                    }
                } else {
                    t12 = new T1(arrayList, -9223372036854775807L, -9223372036854775807L);
                }
            }
        }
        c0413a2.mo1k(t12);
    }

    @Override // com.google.android.gms.internal.ads.Y1
    /* renamed from: e */
    public void mo9e() {
        C0763i2 c0763i2 = (C0763i2) this.f12587p;
        c0763i2.f12439c.clear();
        c0763i2.f12440d.clear();
        c0763i2.e.clear();
        c0763i2.f12441f.clear();
        c0763i2.g.clear();
        c0763i2.f12442h = null;
        c0763i2.f12443i = null;
    }

    public C0805j2() {
        this.f12587p = new C2044j(0);
        this.f12588q = new C2044j(0);
    }

    public C0805j2(Ei ei, WebView webView, String str, String str2, Or or) {
        this.f12584m = new ArrayList();
        this.f12585n = new HashMap();
        this.f12582k = ei;
        this.f12583l = webView;
        this.f12588q = or;
        this.f12587p = str;
        this.f12586o = str2;
    }

    public C0805j2(List list) {
        C0660fo c0660fo = new C0660fo((byte[]) list.get(0));
        int y5 = c0660fo.y();
        int y6 = c0660fo.y();
        Paint paint = new Paint();
        this.f12582k = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f12583l = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f12584m = new Canvas();
        this.f12585n = new C0544d2(719, 575, 0, 719, 0, 575);
        this.f12586o = new C0500c2(0, new int[]{0, -1, -16777216, -8421505}, i(), j());
        this.f12587p = new C0763i2(y5, y6);
    }
}
