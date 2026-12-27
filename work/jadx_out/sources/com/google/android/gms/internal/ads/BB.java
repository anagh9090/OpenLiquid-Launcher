package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public abstract class BB {

    /* renamed from: a, reason: collision with root package name */
    public static final Gy f7295a;

    static {
        if (AbstractC1473yB.e && AbstractC1473yB.f15520d) {
            int i6 = AbstractC0989nA.f13233a;
        }
        f7295a = new Gy(13);
    }

    public static int a(byte[] bArr, int i6, int i7) {
        int i8 = i7 - i6;
        byte b2 = bArr[i6 - 1];
        if (i8 != 0) {
            if (i8 != 1) {
                if (i8 == 2) {
                    byte b6 = bArr[i6];
                    byte b7 = bArr[i6 + 1];
                    if (b2 > -12 || b6 > -65 || b7 > -65) {
                        return -1;
                    }
                    return (b7 << 16) ^ ((b6 << 8) ^ b2);
                }
                throw new AssertionError();
            }
            byte b8 = bArr[i6];
            if (b2 > -12 || b8 > -65) {
                return -1;
            }
            return (b8 << 8) ^ b2;
        }
        if (b2 > -12) {
            return -1;
        }
        return b2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        return r10 + r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(String str, byte[] bArr, int i6, int i7) {
        int i8;
        int i9;
        int i10;
        char charAt;
        int length = str.length();
        int i11 = 0;
        while (true) {
            i8 = i6 + i7;
            if (i11 >= length || (i10 = i11 + i6) >= i8 || (charAt = str.charAt(i11)) >= 128) {
                break;
            }
            bArr[i10] = (byte) charAt;
            i11++;
        }
        int i12 = i6 + i11;
        while (i11 < length) {
            char charAt2 = str.charAt(i11);
            if (charAt2 < 128 && i12 < i8) {
                bArr[i12] = (byte) charAt2;
                i12++;
            } else if (charAt2 < 2048 && i12 <= i8 - 2) {
                bArr[i12] = (byte) ((charAt2 >>> 6) | 960);
                bArr[i12 + 1] = (byte) ((charAt2 & '?') | 128);
                i12 += 2;
            } else if ((charAt2 < 55296 || charAt2 > 57343) && i12 <= i8 - 3) {
                bArr[i12] = (byte) ((charAt2 >>> '\f') | 480);
                bArr[i12 + 1] = (byte) (((charAt2 >>> 6) & 63) | 128);
                bArr[i12 + 2] = (byte) ((charAt2 & '?') | 128);
                i12 += 3;
            } else {
                if (i12 <= i8 - 4) {
                    int i13 = i11 + 1;
                    if (i13 != str.length()) {
                        char charAt3 = str.charAt(i13);
                        if (Character.isSurrogatePair(charAt2, charAt3)) {
                            int i14 = i12 + 3;
                            int codePoint = Character.toCodePoint(charAt2, charAt3);
                            bArr[i12] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i12 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            bArr[i12 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i12 += 4;
                            bArr[i14] = (byte) ((codePoint & 63) | 128);
                            i11 = i13;
                        } else {
                            i11 = i13;
                        }
                    }
                    throw new AB(i11 - 1, length);
                }
                if (charAt2 >= 55296 && charAt2 <= 57343 && ((i9 = i11 + 1) == str.length() || !Character.isSurrogatePair(charAt2, str.charAt(i9)))) {
                    throw new AB(i11, length);
                }
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + i12);
            }
            i11++;
        }
        return i12;
    }

    public static int c(String str) {
        int length = str.length();
        int i6 = 0;
        int i7 = 0;
        while (i7 < length && str.charAt(i7) < 128) {
            i7++;
        }
        int i8 = length;
        while (true) {
            if (i7 >= length) {
                break;
            }
            char charAt = str.charAt(i7);
            if (charAt < 2048) {
                i8 += (127 - charAt) >>> 31;
                i7++;
            } else {
                int length2 = str.length();
                while (i7 < length2) {
                    char charAt2 = str.charAt(i7);
                    if (charAt2 < 2048) {
                        i6 += (127 - charAt2) >>> 31;
                    } else {
                        i6 += 2;
                        if (charAt2 >= 55296 && charAt2 <= 57343) {
                            if (Character.codePointAt(str, i7) >= 65536) {
                                i7++;
                            } else {
                                throw new AB(i7, length2);
                            }
                        }
                    }
                    i7++;
                }
                i8 += i6;
            }
        }
        if (i8 >= length) {
            return i8;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (i8 + 4294967296L));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean d(byte[] bArr, int i6, int i7) {
        int i8;
        f7295a.getClass();
        while (i6 < i7 && bArr[i6] >= 0) {
            i6++;
        }
        if (i6 < i7) {
            while (i6 < i7) {
                int i9 = i6 + 1;
                i8 = bArr[i6];
                if (i8 < 0) {
                    if (i8 < -32) {
                        if (i9 >= i7) {
                            break;
                        }
                        if (i8 >= -62) {
                            i6 += 2;
                            if (bArr[i9] > -65) {
                            }
                        }
                        i8 = -1;
                        break;
                    }
                    if (i8 < -16) {
                        if (i9 >= i7 - 1) {
                            i8 = a(bArr, i9, i7);
                            break;
                        }
                        int i10 = i6 + 2;
                        char c6 = bArr[i9];
                        if (c6 <= -65 && ((i8 != -32 || c6 >= -96) && (i8 != -19 || c6 < -96))) {
                            i6 += 3;
                            if (bArr[i10] > -65) {
                            }
                        }
                        i8 = -1;
                        break;
                    }
                    if (i9 >= i7 - 2) {
                        i8 = a(bArr, i9, i7);
                        break;
                    }
                    int i11 = i6 + 2;
                    int i12 = bArr[i9];
                    if (i12 <= -65) {
                        if ((((i12 + 112) + (i8 << 28)) >> 30) == 0) {
                            int i13 = i6 + 3;
                            if (bArr[i11] <= -65) {
                                i6 += 4;
                                if (bArr[i13] > -65) {
                                }
                            }
                        }
                    }
                    i8 = -1;
                    break;
                }
                i6 = i9;
            }
        }
        i8 = 0;
        if (i8 != 0) {
            return false;
        }
        return true;
    }
}
