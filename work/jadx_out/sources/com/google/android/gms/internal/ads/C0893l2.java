package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* renamed from: com.google.android.gms.internal.ads.l2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0893l2 {

    /* renamed from: a, reason: collision with root package name */
    public int f12880a;

    /* renamed from: b, reason: collision with root package name */
    public int f12881b;

    /* renamed from: c, reason: collision with root package name */
    public int f12882c;

    /* renamed from: d, reason: collision with root package name */
    public int f12883d;
    public int e;

    /* JADX WARN: Type inference failed for: r12v6, types: [com.google.android.gms.internal.ads.l2, java.lang.Object] */
    public static C0893l2 b(String str) {
        char c6;
        K.M(str.startsWith("Format:"));
        String[] split = TextUtils.split(str.substring(7), ",");
        int i6 = 0;
        int i7 = -1;
        int i8 = -1;
        int i9 = -1;
        int i10 = -1;
        while (true) {
            int length = split.length;
            if (i6 < length) {
                String j6 = L.j(split[i6].trim());
                switch (j6.hashCode()) {
                    case 100571:
                        if (j6.equals("end")) {
                            c6 = 1;
                            break;
                        }
                        break;
                    case 3556653:
                        if (j6.equals("text")) {
                            c6 = 3;
                            break;
                        }
                        break;
                    case 109757538:
                        if (j6.equals("start")) {
                            c6 = 0;
                            break;
                        }
                        break;
                    case 109780401:
                        if (j6.equals("style")) {
                            c6 = 2;
                            break;
                        }
                        break;
                }
                c6 = 65535;
                if (c6 != 0) {
                    if (c6 != 1) {
                        if (c6 != 2) {
                            if (c6 == 3) {
                                i9 = i6;
                            }
                        } else {
                            i10 = i6;
                        }
                    } else {
                        i8 = i6;
                    }
                } else {
                    i7 = i6;
                }
                i6++;
            } else {
                if (i7 != -1 && i8 != -1 && i9 != -1) {
                    ?? obj = new Object();
                    obj.f12880a = i7;
                    obj.f12881b = i8;
                    obj.f12882c = i10;
                    obj.f12883d = i9;
                    obj.e = length;
                    return obj;
                }
                return null;
            }
        }
    }

    public boolean a() {
        int i6;
        int i7;
        int i8;
        int i9 = this.f12880a;
        int i10 = 2;
        if ((i9 & 7) != 0) {
            int i11 = this.f12883d;
            int i12 = this.f12881b;
            if (i11 > i12) {
                i8 = 1;
            } else if (i11 == i12) {
                i8 = 2;
            } else {
                i8 = 4;
            }
            if ((i8 & i9) == 0) {
                return false;
            }
        }
        if ((i9 & 112) != 0) {
            int i13 = this.f12883d;
            int i14 = this.f12882c;
            if (i13 > i14) {
                i7 = 1;
            } else if (i13 == i14) {
                i7 = 2;
            } else {
                i7 = 4;
            }
            if (((i7 << 4) & i9) == 0) {
                return false;
            }
        }
        if ((i9 & 1792) != 0) {
            int i15 = this.e;
            int i16 = this.f12881b;
            if (i15 > i16) {
                i6 = 1;
            } else if (i15 == i16) {
                i6 = 2;
            } else {
                i6 = 4;
            }
            if (((i6 << 8) & i9) == 0) {
                return false;
            }
        }
        if ((i9 & 28672) != 0) {
            int i17 = this.e;
            int i18 = this.f12882c;
            if (i17 > i18) {
                i10 = 1;
            } else if (i17 != i18) {
                i10 = 4;
            }
            if ((i9 & (i10 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }
}
