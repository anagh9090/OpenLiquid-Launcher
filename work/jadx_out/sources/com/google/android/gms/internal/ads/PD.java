package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class PD {

    /* renamed from: h, reason: collision with root package name */
    public static final PD f9703h;

    /* renamed from: a, reason: collision with root package name */
    public final int f9704a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9705b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9706c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f9707d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9708f;
    public int g;

    static {
        int i6 = -1;
        f9703h = new PD(null, 1, 2, 3, i6, i6);
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
    }

    public /* synthetic */ PD(byte[] bArr, int i6, int i7, int i8, int i9, int i10) {
        this.f9704a = i6;
        this.f9705b = i7;
        this.f9706c = i8;
        this.f9707d = bArr;
        this.e = i9;
        this.f9708f = i10;
    }

    public static int a(int i6) {
        if (i6 == 1) {
            return 1;
        }
        if (i6 != 9) {
            return (i6 == 4 || i6 == 5 || i6 == 6 || i6 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int b(int i6) {
        if (i6 == 1) {
            return 3;
        }
        if (i6 == 4) {
            return 10;
        }
        if (i6 == 13) {
            return 2;
        }
        if (i6 == 16) {
            return 6;
        }
        if (i6 != 18) {
            return (i6 == 6 || i6 == 7) ? 3 : -1;
        }
        return 7;
    }

    public static boolean d(PD pd) {
        if (pd == null) {
            return true;
        }
        int i6 = pd.f9704a;
        if (i6 != -1 && i6 != 1 && i6 != 2) {
            return false;
        }
        int i7 = pd.f9705b;
        if (i7 != -1 && i7 != 2) {
            return false;
        }
        int i8 = pd.f9706c;
        if ((i8 != -1 && i8 != 3) || pd.f9707d != null) {
            return false;
        }
        int i9 = pd.f9708f;
        if (i9 != -1 && i9 != 8) {
            return false;
        }
        int i10 = pd.e;
        return i10 == -1 || i10 == 8;
    }

    public static String e(int i6) {
        if (i6 != -1) {
            if (i6 != 1) {
                if (i6 != 2) {
                    return Up.j(i6, "Undefined color range ");
                }
                return "Limited range";
            }
            return "Full range";
        }
        return "Unset color range";
    }

    public static String f(int i6) {
        if (i6 != -1) {
            if (i6 != 6) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        return Up.j(i6, "Undefined color space ");
                    }
                    return "BT601";
                }
                return "BT709";
            }
            return "BT2020";
        }
        return "Unset color space";
    }

    public static String g(int i6) {
        if (i6 != -1) {
            if (i6 != 10) {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 != 6) {
                                if (i6 != 7) {
                                    return Up.j(i6, "Undefined color transfer ");
                                }
                                return "HLG";
                            }
                            return "ST2084 PQ";
                        }
                        return "SDR SMPTE 170M";
                    }
                    return "sRGB";
                }
                return "Linear";
            }
            return "Gamma 2.2";
        }
        return "Unset color transfer";
    }

    public final boolean c() {
        return (this.f9704a == -1 || this.f9705b == -1 || this.f9706c == -1) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && PD.class == obj.getClass()) {
            PD pd = (PD) obj;
            if (this.f9704a == pd.f9704a && this.f9705b == pd.f9705b && this.f9706c == pd.f9706c && Arrays.equals(this.f9707d, pd.f9707d) && this.e == pd.e && this.f9708f == pd.f9708f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6 = this.g;
        if (i6 == 0) {
            int hashCode = ((((Arrays.hashCode(this.f9707d) + ((((((this.f9704a + 527) * 31) + this.f9705b) * 31) + this.f9706c) * 31)) * 31) + this.e) * 31) + this.f9708f;
            this.g = hashCode;
            return hashCode;
        }
        return i6;
    }

    public final String toString() {
        String str;
        boolean z5;
        String f6 = f(this.f9704a);
        String e = e(this.f9705b);
        String g = g(this.f9706c);
        String str2 = "NA";
        int i6 = this.e;
        if (i6 == -1) {
            str = "NA";
        } else {
            str = i6 + "bit Luma";
        }
        int i7 = this.f9708f;
        if (i7 != -1) {
            str2 = i7 + "bit Chroma";
        }
        if (this.f9707d != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        return "ColorInfo(" + f6 + ", " + e + ", " + g + ", " + z5 + ", " + str + ", " + str2 + ")";
    }
}
