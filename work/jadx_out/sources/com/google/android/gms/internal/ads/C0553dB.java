package com.google.android.gms.internal.ads;

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.ads.dB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0553dB implements InterfaceC1122qB {

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f11761k = new int[0];

    /* renamed from: l, reason: collision with root package name */
    public static final Unsafe f11762l = AbstractC1473yB.j();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f11763a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f11764b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11765c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11766d;
    public final AbstractC0901lA e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f11767f;
    public final int[] g;

    /* renamed from: h, reason: collision with root package name */
    public final int f11768h;

    /* renamed from: i, reason: collision with root package name */
    public final int f11769i;

    /* renamed from: j, reason: collision with root package name */
    public final C1110q f11770j;

    public C0553dB(int[] iArr, Object[] objArr, int i6, int i7, AbstractC0901lA abstractC0901lA, int[] iArr2, int i8, int i9, C1110q c1110q, Gy gy) {
        this.f11763a = iArr;
        this.f11764b = objArr;
        this.f11765c = i6;
        this.f11766d = i7;
        this.f11767f = abstractC0901lA instanceof JA;
        this.g = iArr2;
        this.f11768h = i8;
        this.f11769i = i9;
        this.f11770j = c1110q;
        this.e = abstractC0901lA;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0276  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0553dB B(C0858kB c0858kB, C1110q c1110q, Gy gy) {
        int i6;
        int charAt;
        int i7;
        int[] iArr;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        char charAt2;
        int i14;
        char charAt3;
        int i15;
        char charAt4;
        int i16;
        char charAt5;
        int i17;
        char charAt6;
        int i18;
        char charAt7;
        int i19;
        char charAt8;
        int i20;
        char charAt9;
        int i21;
        int i22;
        int i23;
        Object[] objArr;
        int i24;
        int i25;
        int i26;
        String str;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        Field m5;
        int i34;
        char charAt10;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        Object obj;
        Field m6;
        Object obj2;
        Field m7;
        int i44;
        char charAt11;
        int i45;
        int i46;
        char charAt12;
        int i47;
        char charAt13;
        int i48;
        char charAt14;
        if (c0858kB instanceof C0858kB) {
            String str2 = c0858kB.f12763b;
            int length = str2.length();
            char c6 = 55296;
            if (str2.charAt(0) >= 55296) {
                int i49 = 1;
                while (true) {
                    i6 = i49 + 1;
                    if (str2.charAt(i49) < 55296) {
                        break;
                    }
                    i49 = i6;
                }
            } else {
                i6 = 1;
            }
            int i50 = i6 + 1;
            int charAt15 = str2.charAt(i6);
            if (charAt15 >= 55296) {
                int i51 = charAt15 & 8191;
                int i52 = 13;
                while (true) {
                    i48 = i50 + 1;
                    charAt14 = str2.charAt(i50);
                    if (charAt14 < 55296) {
                        break;
                    }
                    i51 |= (charAt14 & 8191) << i52;
                    i52 += 13;
                    i50 = i48;
                }
                charAt15 = i51 | (charAt14 << i52);
                i50 = i48;
            }
            if (charAt15 == 0) {
                iArr = f11761k;
                i7 = 0;
                i9 = 0;
                i11 = 0;
                charAt = 0;
                i8 = 0;
                i10 = 0;
                i12 = 0;
            } else {
                int i53 = i50 + 1;
                int charAt16 = str2.charAt(i50);
                if (charAt16 >= 55296) {
                    int i54 = charAt16 & 8191;
                    int i55 = 13;
                    while (true) {
                        i20 = i53 + 1;
                        charAt9 = str2.charAt(i53);
                        if (charAt9 < 55296) {
                            break;
                        }
                        i54 |= (charAt9 & 8191) << i55;
                        i55 += 13;
                        i53 = i20;
                    }
                    charAt16 = i54 | (charAt9 << i55);
                    i53 = i20;
                }
                int i56 = i53 + 1;
                int charAt17 = str2.charAt(i53);
                if (charAt17 >= 55296) {
                    int i57 = charAt17 & 8191;
                    int i58 = 13;
                    while (true) {
                        i19 = i56 + 1;
                        charAt8 = str2.charAt(i56);
                        if (charAt8 < 55296) {
                            break;
                        }
                        i57 |= (charAt8 & 8191) << i58;
                        i58 += 13;
                        i56 = i19;
                    }
                    charAt17 = i57 | (charAt8 << i58);
                    i56 = i19;
                }
                int i59 = i56 + 1;
                int charAt18 = str2.charAt(i56);
                if (charAt18 >= 55296) {
                    int i60 = charAt18 & 8191;
                    int i61 = 13;
                    while (true) {
                        i18 = i59 + 1;
                        charAt7 = str2.charAt(i59);
                        if (charAt7 < 55296) {
                            break;
                        }
                        i60 |= (charAt7 & 8191) << i61;
                        i61 += 13;
                        i59 = i18;
                    }
                    charAt18 = i60 | (charAt7 << i61);
                    i59 = i18;
                }
                int i62 = i59 + 1;
                int charAt19 = str2.charAt(i59);
                if (charAt19 >= 55296) {
                    int i63 = charAt19 & 8191;
                    int i64 = 13;
                    while (true) {
                        i17 = i62 + 1;
                        charAt6 = str2.charAt(i62);
                        if (charAt6 < 55296) {
                            break;
                        }
                        i63 |= (charAt6 & 8191) << i64;
                        i64 += 13;
                        i62 = i17;
                    }
                    charAt19 = i63 | (charAt6 << i64);
                    i62 = i17;
                }
                int i65 = i62 + 1;
                charAt = str2.charAt(i62);
                if (charAt >= 55296) {
                    int i66 = charAt & 8191;
                    int i67 = 13;
                    while (true) {
                        i16 = i65 + 1;
                        charAt5 = str2.charAt(i65);
                        if (charAt5 < 55296) {
                            break;
                        }
                        i66 |= (charAt5 & 8191) << i67;
                        i67 += 13;
                        i65 = i16;
                    }
                    charAt = i66 | (charAt5 << i67);
                    i65 = i16;
                }
                int i68 = i65 + 1;
                int charAt20 = str2.charAt(i65);
                if (charAt20 >= 55296) {
                    int i69 = charAt20 & 8191;
                    int i70 = 13;
                    while (true) {
                        i15 = i68 + 1;
                        charAt4 = str2.charAt(i68);
                        if (charAt4 < 55296) {
                            break;
                        }
                        i69 |= (charAt4 & 8191) << i70;
                        i70 += 13;
                        i68 = i15;
                    }
                    charAt20 = i69 | (charAt4 << i70);
                    i68 = i15;
                }
                int i71 = i68 + 1;
                int charAt21 = str2.charAt(i68);
                if (charAt21 >= 55296) {
                    int i72 = charAt21 & 8191;
                    int i73 = 13;
                    while (true) {
                        i14 = i71 + 1;
                        charAt3 = str2.charAt(i71);
                        if (charAt3 < 55296) {
                            break;
                        }
                        i72 |= (charAt3 & 8191) << i73;
                        i73 += 13;
                        i71 = i14;
                    }
                    charAt21 = i72 | (charAt3 << i73);
                    i71 = i14;
                }
                int i74 = i71 + 1;
                int charAt22 = str2.charAt(i71);
                if (charAt22 >= 55296) {
                    int i75 = charAt22 & 8191;
                    int i76 = 13;
                    while (true) {
                        i13 = i74 + 1;
                        charAt2 = str2.charAt(i74);
                        if (charAt2 < 55296) {
                            break;
                        }
                        i75 |= (charAt2 & 8191) << i76;
                        i76 += 13;
                        i74 = i13;
                    }
                    charAt22 = i75 | (charAt2 << i76);
                    i74 = i13;
                }
                int i77 = charAt16 + charAt16 + charAt17;
                i7 = charAt16;
                i50 = i74;
                iArr = new int[charAt22 + charAt20 + charAt21];
                int i78 = charAt20;
                i8 = charAt18;
                i9 = i78;
                i10 = charAt19;
                i11 = i77;
                i12 = charAt22;
            }
            Unsafe unsafe = f11762l;
            Class<?> cls = c0858kB.f12762a.getClass();
            int i79 = i12 + i9;
            int i80 = charAt + charAt;
            int[] iArr2 = new int[charAt * 3];
            Object[] objArr2 = new Object[i80];
            int i81 = i79;
            int i82 = i12;
            int i83 = 0;
            int i84 = 0;
            while (i50 < length) {
                int i85 = i50 + 1;
                int charAt23 = str2.charAt(i50);
                if (charAt23 >= c6) {
                    int i86 = charAt23 & 8191;
                    int i87 = i85;
                    int i88 = 13;
                    while (true) {
                        i47 = i87 + 1;
                        charAt13 = str2.charAt(i87);
                        if (charAt13 < c6) {
                            break;
                        }
                        i86 |= (charAt13 & 8191) << i88;
                        i88 += 13;
                        i87 = i47;
                    }
                    charAt23 = i86 | (charAt13 << i88);
                    i21 = i47;
                } else {
                    i21 = i85;
                }
                int i89 = i21 + 1;
                int charAt24 = str2.charAt(i21);
                if (charAt24 >= c6) {
                    int i90 = charAt24 & 8191;
                    int i91 = i89;
                    int i92 = 13;
                    while (true) {
                        i46 = i91 + 1;
                        charAt12 = str2.charAt(i91);
                        i22 = length;
                        if (charAt12 < 55296) {
                            break;
                        }
                        i90 |= (charAt12 & 8191) << i92;
                        i92 += 13;
                        i91 = i46;
                        length = i22;
                    }
                    charAt24 = i90 | (charAt12 << i92);
                    i23 = i46;
                } else {
                    i22 = length;
                    i23 = i89;
                }
                if ((charAt24 & 1024) != 0) {
                    iArr[i83] = i84;
                    i83++;
                }
                int i93 = charAt24 & 255;
                int i94 = charAt23;
                int i95 = charAt24 & 2048;
                Object[] objArr3 = c0858kB.f12764c;
                if (i93 >= 51) {
                    int i96 = i23 + 1;
                    int charAt25 = str2.charAt(i23);
                    if (charAt25 >= 55296) {
                        int i97 = charAt25 & 8191;
                        int i98 = i96;
                        int i99 = 13;
                        while (true) {
                            i44 = i98 + 1;
                            charAt11 = str2.charAt(i98);
                            i45 = i97;
                            if (charAt11 < 55296) {
                                break;
                            }
                            i97 = i45 | ((charAt11 & 8191) << i99);
                            i99 += 13;
                            i98 = i44;
                        }
                        charAt25 = i45 | (charAt11 << i99);
                        i41 = i44;
                    } else {
                        i41 = i96;
                    }
                    int i100 = charAt25;
                    int i101 = i93 - 51;
                    i30 = i41;
                    if (i101 != 9 && i101 != 17) {
                        if (i101 == 12) {
                            if (c0858kB.a() != 1 && i95 == 0) {
                                i43 = 0;
                                int i102 = i100 + i100;
                                obj = objArr3[i102];
                                int i103 = i43;
                                if (obj instanceof Field) {
                                    m6 = (Field) obj;
                                } else {
                                    m6 = m(cls, (String) obj);
                                    objArr3[i102] = m6;
                                }
                                int i104 = i7;
                                objArr = objArr2;
                                int objectFieldOffset = (int) unsafe.objectFieldOffset(m6);
                                int i105 = i102 + 1;
                                obj2 = objArr3[i105];
                                if (obj2 instanceof Field) {
                                    m7 = (Field) obj2;
                                } else {
                                    m7 = m(cls, (String) obj2);
                                    objArr3[i105] = m7;
                                }
                                str = str2;
                                i31 = i103;
                                i28 = 0;
                                i24 = i104;
                                i32 = (int) unsafe.objectFieldOffset(m7);
                                i33 = objectFieldOffset;
                            } else {
                                i42 = i11 + 1;
                                int i106 = i84 / 3;
                                objArr2[i106 + i106 + 1] = objArr3[i11];
                            }
                        }
                        i43 = i95;
                        int i1022 = i100 + i100;
                        obj = objArr3[i1022];
                        int i1032 = i43;
                        if (obj instanceof Field) {
                        }
                        int i1042 = i7;
                        objArr = objArr2;
                        int objectFieldOffset2 = (int) unsafe.objectFieldOffset(m6);
                        int i1052 = i1022 + 1;
                        obj2 = objArr3[i1052];
                        if (obj2 instanceof Field) {
                        }
                        str = str2;
                        i31 = i1032;
                        i28 = 0;
                        i24 = i1042;
                        i32 = (int) unsafe.objectFieldOffset(m7);
                        i33 = objectFieldOffset2;
                    } else {
                        i42 = i11 + 1;
                        int i107 = i84 / 3;
                        objArr2[i107 + i107 + 1] = objArr3[i11];
                    }
                    i11 = i42;
                    i43 = i95;
                    int i10222 = i100 + i100;
                    obj = objArr3[i10222];
                    int i10322 = i43;
                    if (obj instanceof Field) {
                    }
                    int i10422 = i7;
                    objArr = objArr2;
                    int objectFieldOffset22 = (int) unsafe.objectFieldOffset(m6);
                    int i10522 = i10222 + 1;
                    obj2 = objArr3[i10522];
                    if (obj2 instanceof Field) {
                    }
                    str = str2;
                    i31 = i10322;
                    i28 = 0;
                    i24 = i10422;
                    i32 = (int) unsafe.objectFieldOffset(m7);
                    i33 = objectFieldOffset22;
                } else {
                    int i108 = i7;
                    objArr = objArr2;
                    int i109 = i11 + 1;
                    Field m8 = m(cls, (String) objArr3[i11]);
                    i24 = i108;
                    if (i93 == 9 || i93 == 17) {
                        i25 = i109;
                        int i110 = i84 / 3;
                        objArr[i110 + i110 + 1] = m8.getType();
                    } else {
                        if (i93 != 27) {
                            if (i93 == 49) {
                                i37 = i11 + 2;
                                i35 = i109;
                                i36 = 1;
                            } else {
                                if (i93 != 12 && i93 != 30 && i93 != 44) {
                                    if (i93 == 50) {
                                        int i111 = i11 + 2;
                                        int i112 = i82 + 1;
                                        iArr[i82] = i84;
                                        int i113 = i84 / 3;
                                        int i114 = i113 + i113;
                                        objArr[i114] = objArr3[i109];
                                        if (i95 != 0) {
                                            objArr[i114 + 1] = objArr3[i111];
                                            i26 = i95;
                                            i82 = i112;
                                            i25 = i11 + 3;
                                            int objectFieldOffset3 = (int) unsafe.objectFieldOffset(m8);
                                            if ((charAt24 & 4096) == 0 && i93 <= 17) {
                                                i27 = i23 + 1;
                                                int charAt26 = str2.charAt(i23);
                                                if (charAt26 >= 55296) {
                                                    int i115 = charAt26 & 8191;
                                                    int i116 = 13;
                                                    while (true) {
                                                        i34 = i27 + 1;
                                                        charAt10 = str2.charAt(i27);
                                                        if (charAt10 < 55296) {
                                                            break;
                                                        }
                                                        i115 |= (charAt10 & 8191) << i116;
                                                        i116 += 13;
                                                        i27 = i34;
                                                    }
                                                    charAt26 = i115 | (charAt10 << i116);
                                                    i27 = i34;
                                                }
                                                int i117 = (charAt26 / 32) + i24 + i24;
                                                Object obj3 = objArr3[i117];
                                                str = str2;
                                                if (obj3 instanceof Field) {
                                                    m5 = (Field) obj3;
                                                } else {
                                                    m5 = m(cls, (String) obj3);
                                                    objArr3[i117] = m5;
                                                }
                                                int i118 = charAt26;
                                                i29 = (int) unsafe.objectFieldOffset(m5);
                                                i28 = i118 % 32;
                                            } else {
                                                str = str2;
                                                i27 = i23;
                                                i28 = 0;
                                                i29 = 1048575;
                                            }
                                            if (i93 < 18 && i93 <= 49) {
                                                iArr[i81] = objectFieldOffset3;
                                                i30 = i27;
                                                i81++;
                                            } else {
                                                i30 = i27;
                                            }
                                            i11 = i25;
                                            i31 = i26;
                                            i32 = i29;
                                            i33 = objectFieldOffset3;
                                        } else {
                                            i82 = i112;
                                            i25 = i111;
                                        }
                                    } else {
                                        i25 = i109;
                                    }
                                } else {
                                    i25 = i109;
                                    if (c0858kB.a() == 1 || i95 != 0) {
                                        i37 = i11 + 2;
                                        int i119 = i84 / 3;
                                        objArr[i119 + i119 + 1] = objArr3[i25];
                                        i25 = i37;
                                    }
                                }
                                i26 = 0;
                                int objectFieldOffset32 = (int) unsafe.objectFieldOffset(m8);
                                if ((charAt24 & 4096) == 0) {
                                }
                                str = str2;
                                i27 = i23;
                                i28 = 0;
                                i29 = 1048575;
                                if (i93 < 18) {
                                }
                                i30 = i27;
                                i11 = i25;
                                i31 = i26;
                                i32 = i29;
                                i33 = objectFieldOffset32;
                            }
                        } else {
                            i35 = i109;
                            i36 = 1;
                            i37 = i11 + 2;
                        }
                        int i120 = i84 / 3;
                        objArr[i120 + i120 + i36] = objArr3[i35];
                        i25 = i37;
                    }
                    i26 = i95;
                    int objectFieldOffset322 = (int) unsafe.objectFieldOffset(m8);
                    if ((charAt24 & 4096) == 0) {
                    }
                    str = str2;
                    i27 = i23;
                    i28 = 0;
                    i29 = 1048575;
                    if (i93 < 18) {
                    }
                    i30 = i27;
                    i11 = i25;
                    i31 = i26;
                    i32 = i29;
                    i33 = objectFieldOffset322;
                }
                int i121 = i84 + 1;
                iArr2[i84] = i94;
                int i122 = i84 + 2;
                int i123 = i28;
                if ((charAt24 & 512) != 0) {
                    i38 = 536870912;
                } else {
                    i38 = 0;
                }
                if ((charAt24 & 256) != 0) {
                    i39 = 268435456;
                } else {
                    i39 = 0;
                }
                if (i31 != 0) {
                    i40 = Integer.MIN_VALUE;
                } else {
                    i40 = 0;
                }
                iArr2[i121] = i38 | i39 | i40 | (i93 << 20) | i33;
                i84 += 3;
                iArr2[i122] = (i123 << 20) | i32;
                length = i22;
                i7 = i24;
                str2 = str;
                i50 = i30;
                objArr2 = objArr;
                c6 = 55296;
            }
            return new C0553dB(iArr2, objArr2, i8, i10, c0858kB.f12762a, iArr, i12, i79, c1110q, gy);
        }
        c0858kB.getClass();
        throw new ClassCastException();
    }

    public static int C(long j6, Object obj) {
        return ((Integer) AbstractC1473yB.i(j6, obj)).intValue();
    }

    public static int E(int i6) {
        return (i6 >>> 20) & 255;
    }

    public static long G(long j6, Object obj) {
        return ((Long) AbstractC1473yB.i(j6, obj)).longValue();
    }

    public static Field m(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static void n(Object obj) {
        if (y(obj)) {
        } else {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    public static boolean y(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof JA) {
            return ((JA) obj).s();
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0cd9, code lost:
    
        r0 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0d18, code lost:
    
        if (r0 == 1048575) goto L523;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0d1a, code lost:
    
        r27.putInt(r9, r0, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0d20, code lost:
    
        r1 = r33.f11768h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0d26, code lost:
    
        if (r1 >= r33.f11769i) goto L635;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0d28, code lost:
    
        J(r33.g[r1], r9, r36);
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0d34, code lost:
    
        if (r10 != 0) goto L532;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0d36, code lost:
    
        if (r4 != r5) goto L530;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0d3d, code lost:
    
        throw com.google.android.gms.internal.ads.TA.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0d42, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0d3e, code lost:
    
        if (r4 > r5) goto L535;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0d40, code lost:
    
        if (r15 != r10) goto L535;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0d47, code lost:
    
        throw com.google.android.gms.internal.ads.TA.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:622:0x0358, code lost:
    
        r6 = r9;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:159:0x04c7. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x0a82. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:521:0x00b6. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:172:0x09fd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0a0e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0cb4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0cca A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A(Object obj, byte[] bArr, int i6, int i7, int i8, C0413a2 c0413a2) {
        int i9;
        Unsafe unsafe;
        int i10;
        Object obj2;
        Object obj3;
        int D5;
        int i11;
        int i12;
        C1253tB c1253tB;
        int i13;
        byte[] bArr2;
        int i14;
        int i15;
        int i16;
        C0413a2 c0413a22;
        int i17;
        int i18;
        int i19;
        Unsafe unsafe2;
        Object obj4;
        int i20;
        byte[] bArr3;
        Unsafe unsafe3;
        Object obj5;
        byte[] bArr4;
        C0413a2 c0413a23;
        int i21;
        int i22;
        Unsafe unsafe4;
        byte[] bArr5;
        C0413a2 c0413a24;
        int i23;
        int c6;
        Unsafe unsafe5;
        int i24;
        byte[] bArr6;
        byte[] bArr7;
        int i25;
        int i26;
        byte[] bArr8;
        int i27;
        int i28;
        int i29;
        int P5;
        int i30;
        int i31;
        byte[] bArr9;
        C0413a2 c0413a25;
        int i32;
        QA qa;
        int T5;
        byte[] bArr10;
        int i33;
        int i34;
        int i35;
        int P6;
        int i36;
        int i37;
        int i38;
        C1253tB c1253tB2;
        byte[] bArr11;
        int i39;
        C1253tB c1253tB3;
        int c7;
        int P7;
        C0553dB c0553dB = this;
        Object obj6 = obj;
        byte[] bArr12 = bArr;
        int i40 = i7;
        C0413a2 c0413a26 = c0413a2;
        n(obj6);
        Unsafe unsafe6 = f11762l;
        int i41 = i6;
        int i42 = -1;
        int i43 = 0;
        int i44 = 1048575;
        int i45 = 0;
        int i46 = 0;
        while (true) {
            int i47 = 1048575;
            while (true) {
                if (i41 < i40) {
                    int i48 = i41 + 1;
                    int i49 = bArr12[i41];
                    if (i49 < 0) {
                        i48 = At.S(i49, i48, c0413a26, bArr12);
                        i49 = c0413a26.f11289l;
                    }
                    int i50 = i48;
                    i46 = i49;
                    obj2 = null;
                    int i51 = i46 >>> 3;
                    int i52 = c0553dB.f11766d;
                    int i53 = c0553dB.f11765c;
                    if (i51 > i42) {
                        D5 = (i51 < i53 || i51 > i52) ? -1 : c0553dB.D(i51, i43 / 3);
                    } else {
                        D5 = (i51 < i53 || i51 > i52) ? -1 : c0553dB.D(i51, 0);
                    }
                    i11 = D5;
                    C1253tB c1253tB4 = C1253tB.f14231f;
                    if (i11 != -1) {
                        int i54 = i46 & 7;
                        int[] iArr = c0553dB.f11763a;
                        int i55 = iArr[i11 + 1];
                        int E5 = E(i55);
                        long j6 = i55 & i47;
                        if (E5 > 17) {
                            Object obj7 = obj6;
                            Unsafe unsafe7 = unsafe6;
                            int i56 = i45;
                            if (E5 != 27) {
                                if (E5 > 49) {
                                    c1253tB = c1253tB4;
                                    i13 = i46;
                                    i24 = i50;
                                    i10 = i44;
                                    obj3 = obj7;
                                    i14 = i51;
                                    c0413a26 = c0413a2;
                                    unsafe5 = unsafe7;
                                    bArr6 = bArr;
                                    if (E5 != 50) {
                                        Unsafe unsafe8 = f11762l;
                                        long j7 = iArr[i11 + 2] & 1048575;
                                        switch (E5) {
                                            case 51:
                                                bArr2 = bArr;
                                                i36 = i11;
                                                i37 = i24;
                                                unsafe = unsafe5;
                                                if (i54 == 1) {
                                                    i38 = i37 + 8;
                                                    unsafe8.putObject(obj3, j6, Double.valueOf(Double.longBitsToDouble(At.Y(i37, bArr2))));
                                                    unsafe8.putInt(obj3, j7, i14);
                                                    if (i38 != i37) {
                                                        i9 = i8;
                                                        i12 = i38;
                                                        i11 = i36;
                                                        i45 = i56;
                                                        break;
                                                    } else {
                                                        i40 = i7;
                                                        bArr12 = bArr2;
                                                        obj6 = obj3;
                                                        i42 = i14;
                                                        i45 = i56;
                                                        i44 = i10;
                                                        unsafe6 = unsafe;
                                                        i47 = 1048575;
                                                        i41 = i38;
                                                        i46 = i13;
                                                        i43 = i36;
                                                        c0553dB = this;
                                                    }
                                                }
                                                i38 = i37;
                                                if (i38 != i37) {
                                                }
                                            case 52:
                                                bArr2 = bArr;
                                                i36 = i11;
                                                i37 = i24;
                                                unsafe = unsafe5;
                                                if (i54 == 5) {
                                                    i38 = i37 + 4;
                                                    unsafe8.putObject(obj3, j6, Float.valueOf(Float.intBitsToFloat(At.p(i37, bArr2))));
                                                    unsafe8.putInt(obj3, j7, i14);
                                                    if (i38 != i37) {
                                                    }
                                                }
                                                i38 = i37;
                                                if (i38 != i37) {
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                bArr2 = bArr;
                                                i36 = i11;
                                                i37 = i24;
                                                unsafe = unsafe5;
                                                if (i54 == 0) {
                                                    i38 = At.U(bArr2, i37, c0413a26);
                                                    unsafe8.putObject(obj3, j6, Long.valueOf(c0413a26.f11290m));
                                                    unsafe8.putInt(obj3, j7, i14);
                                                    if (i38 != i37) {
                                                    }
                                                }
                                                i38 = i37;
                                                if (i38 != i37) {
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                bArr2 = bArr;
                                                i36 = i11;
                                                i37 = i24;
                                                unsafe = unsafe5;
                                                if (i54 == 0) {
                                                    i38 = At.P(bArr2, i37, c0413a26);
                                                    unsafe8.putObject(obj3, j6, Integer.valueOf(c0413a26.f11289l));
                                                    unsafe8.putInt(obj3, j7, i14);
                                                    if (i38 != i37) {
                                                    }
                                                }
                                                i38 = i37;
                                                if (i38 != i37) {
                                                }
                                                break;
                                            case 56:
                                            case 65:
                                                bArr2 = bArr;
                                                i36 = i11;
                                                i37 = i24;
                                                unsafe = unsafe5;
                                                if (i54 == 1) {
                                                    i38 = i37 + 8;
                                                    unsafe8.putObject(obj3, j6, Long.valueOf(At.Y(i37, bArr2)));
                                                    unsafe8.putInt(obj3, j7, i14);
                                                    if (i38 != i37) {
                                                    }
                                                }
                                                i38 = i37;
                                                if (i38 != i37) {
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                bArr2 = bArr;
                                                i36 = i11;
                                                i37 = i24;
                                                unsafe = unsafe5;
                                                if (i54 == 5) {
                                                    i38 = i37 + 4;
                                                    unsafe8.putObject(obj3, j6, Integer.valueOf(At.p(i37, bArr2)));
                                                    unsafe8.putInt(obj3, j7, i14);
                                                    if (i38 != i37) {
                                                    }
                                                }
                                                i38 = i37;
                                                if (i38 != i37) {
                                                }
                                                break;
                                            case 58:
                                                bArr2 = bArr;
                                                i36 = i11;
                                                i37 = i24;
                                                unsafe = unsafe5;
                                                c1253tB2 = c1253tB;
                                                if (i54 == 0) {
                                                    i38 = At.U(bArr2, i37, c0413a26);
                                                    c1253tB = c1253tB2;
                                                    unsafe8.putObject(obj3, j6, Boolean.valueOf(c0413a26.f11290m != 0));
                                                    unsafe8.putInt(obj3, j7, i14);
                                                    if (i38 != i37) {
                                                    }
                                                }
                                                c1253tB = c1253tB2;
                                                i38 = i37;
                                                if (i38 != i37) {
                                                }
                                                break;
                                            case 59:
                                                bArr2 = bArr;
                                                i36 = i11;
                                                i37 = i24;
                                                unsafe = unsafe5;
                                                c1253tB2 = c1253tB;
                                                if (i54 == 2) {
                                                    int P8 = At.P(bArr2, i37, c0413a26);
                                                    int i57 = c0413a26.f11289l;
                                                    if (i57 == 0) {
                                                        unsafe8.putObject(obj3, j6, "");
                                                    } else {
                                                        int i58 = P8 + i57;
                                                        if ((i55 & 536870912) != 0 && !BB.d(bArr2, P8, i58)) {
                                                            throw TA.b();
                                                        }
                                                        unsafe8.putObject(obj3, j6, new String(bArr2, P8, i57, RA.f9955a));
                                                        P8 = i58;
                                                    }
                                                    unsafe8.putInt(obj3, j7, i14);
                                                    i38 = P8;
                                                    c1253tB = c1253tB2;
                                                    if (i38 != i37) {
                                                    }
                                                }
                                                c1253tB = c1253tB2;
                                                i38 = i37;
                                                if (i38 != i37) {
                                                }
                                                break;
                                            case 60:
                                                unsafe = unsafe5;
                                                if (i54 == 2) {
                                                    Object l2 = c0553dB.l(i14, i11, obj3);
                                                    int W3 = At.W(l2, c0553dB.I(i11), bArr, i24, i7, c0413a26);
                                                    bArr2 = bArr;
                                                    c0553dB.u(obj3, i14, l2, i11);
                                                    i38 = W3;
                                                    c1253tB = c1253tB;
                                                    i36 = i11;
                                                    i37 = i24;
                                                    if (i38 != i37) {
                                                    }
                                                } else {
                                                    bArr2 = bArr;
                                                    c1253tB = c1253tB;
                                                    i36 = i11;
                                                    i37 = i24;
                                                    i38 = i37;
                                                    if (i38 != i37) {
                                                    }
                                                }
                                                break;
                                            case 61:
                                                bArr11 = bArr;
                                                i39 = i24;
                                                unsafe = unsafe5;
                                                c1253tB3 = c1253tB;
                                                if (i54 == 2) {
                                                    c7 = At.c(bArr11, i39, c0413a26);
                                                    unsafe8.putObject(obj3, j6, c0413a26.f11291n);
                                                    unsafe8.putInt(obj3, j7, i14);
                                                    i38 = c7;
                                                    c1253tB = c1253tB3;
                                                    i36 = i11;
                                                    i37 = i39;
                                                    bArr2 = bArr11;
                                                    if (i38 != i37) {
                                                    }
                                                } else {
                                                    c1253tB = c1253tB3;
                                                    i36 = i11;
                                                    i37 = i39;
                                                    bArr2 = bArr11;
                                                    i38 = i37;
                                                    if (i38 != i37) {
                                                    }
                                                }
                                                break;
                                            case 63:
                                                bArr11 = bArr;
                                                i39 = i24;
                                                unsafe = unsafe5;
                                                if (i54 == 0) {
                                                    c7 = At.P(bArr11, i39, c0413a26);
                                                    int i59 = c0413a26.f11289l;
                                                    MA H5 = c0553dB.H(i11);
                                                    if (H5 != null && !H5.b(i59)) {
                                                        JA ja = (JA) obj3;
                                                        C1253tB c1253tB5 = ja.zzt;
                                                        c1253tB3 = c1253tB;
                                                        if (c1253tB5 == c1253tB3) {
                                                            c1253tB5 = C1253tB.b();
                                                            ja.zzt = c1253tB5;
                                                        }
                                                        c1253tB5.c(i13, Long.valueOf(i59));
                                                    } else {
                                                        c1253tB3 = c1253tB;
                                                        unsafe8.putObject(obj3, j6, Integer.valueOf(i59));
                                                        unsafe8.putInt(obj3, j7, i14);
                                                    }
                                                    i38 = c7;
                                                    c1253tB = c1253tB3;
                                                    i36 = i11;
                                                    i37 = i39;
                                                    bArr2 = bArr11;
                                                    if (i38 != i37) {
                                                    }
                                                }
                                                i36 = i11;
                                                i37 = i39;
                                                bArr2 = bArr11;
                                                i38 = i37;
                                                if (i38 != i37) {
                                                }
                                                break;
                                            case 66:
                                                bArr11 = bArr;
                                                i39 = i24;
                                                unsafe = unsafe5;
                                                if (i54 == 0) {
                                                    P7 = At.P(bArr11, i39, c0413a26);
                                                    unsafe8.putObject(obj3, j6, Integer.valueOf(AbstractC1370vx.c(c0413a26.f11289l)));
                                                    unsafe8.putInt(obj3, j7, i14);
                                                    i38 = P7;
                                                    i36 = i11;
                                                    i37 = i39;
                                                    bArr2 = bArr11;
                                                    if (i38 != i37) {
                                                    }
                                                }
                                                i36 = i11;
                                                i37 = i39;
                                                bArr2 = bArr11;
                                                i38 = i37;
                                                if (i38 != i37) {
                                                }
                                                break;
                                            case 67:
                                                bArr11 = bArr;
                                                i39 = i24;
                                                if (i54 == 0) {
                                                    P7 = At.U(bArr11, i39, c0413a26);
                                                    unsafe = unsafe5;
                                                    unsafe8.putObject(obj3, j6, Long.valueOf(AbstractC1370vx.d(c0413a26.f11290m)));
                                                    unsafe8.putInt(obj3, j7, i14);
                                                    i38 = P7;
                                                    i36 = i11;
                                                    i37 = i39;
                                                    bArr2 = bArr11;
                                                    if (i38 != i37) {
                                                    }
                                                } else {
                                                    unsafe = unsafe5;
                                                    i36 = i11;
                                                    i37 = i39;
                                                    bArr2 = bArr11;
                                                    i38 = i37;
                                                    if (i38 != i37) {
                                                    }
                                                }
                                                break;
                                            case 68:
                                                if (i54 == 3) {
                                                    Object l5 = c0553dB.l(i14, i11, obj3);
                                                    i39 = i24;
                                                    int A5 = ((C0553dB) c0553dB.I(i11)).A(l5, bArr, i39, i7, (i13 & (-8)) | 4, c0413a26);
                                                    bArr11 = bArr;
                                                    c0413a26 = c0413a26;
                                                    c0413a26.f11291n = l5;
                                                    c0553dB.u(obj3, i14, l5, i11);
                                                    i38 = A5;
                                                    unsafe = unsafe5;
                                                    i36 = i11;
                                                    i37 = i39;
                                                    bArr2 = bArr11;
                                                    if (i38 != i37) {
                                                    }
                                                }
                                                break;
                                            default:
                                                bArr2 = bArr;
                                                i36 = i11;
                                                i37 = i24;
                                                unsafe = unsafe5;
                                                i38 = i37;
                                                if (i38 != i37) {
                                                }
                                                break;
                                        }
                                    } else {
                                        if (i54 == 2) {
                                            Unsafe unsafe9 = f11762l;
                                            Object K5 = c0553dB.K(i11);
                                            Object object = unsafe9.getObject(obj3, j6);
                                            if (!((ZA) object).f11139k) {
                                                ZA a6 = ZA.f11138l.a();
                                                Gy.f(a6, object);
                                                unsafe9.putObject(obj3, j6, a6);
                                            }
                                            K5.getClass();
                                            throw new ClassCastException();
                                        }
                                        i9 = i8;
                                        bArr2 = bArr6;
                                        i45 = i56;
                                        i12 = i24;
                                        unsafe = unsafe5;
                                    }
                                } else {
                                    unsafe = unsafe7;
                                    long j8 = i55;
                                    Unsafe unsafe10 = f11762l;
                                    QA qa2 = (QA) unsafe10.getObject(obj7, j6);
                                    if (!((AbstractC0945mA) qa2).f13095k) {
                                        int size = qa2.size();
                                        qa2 = qa2.a(size == 0 ? 10 : size + size);
                                        unsafe10.putObject(obj7, j6, qa2);
                                    }
                                    switch (E5) {
                                        case 18:
                                        case 35:
                                            c1253tB = c1253tB4;
                                            i13 = i46;
                                            bArr7 = bArr;
                                            i25 = i7;
                                            i26 = i50;
                                            i10 = i44;
                                            QA qa3 = qa2;
                                            obj3 = obj7;
                                            i14 = i51;
                                            c0413a26 = c0413a2;
                                            if (i54 != 2) {
                                                if (i54 == 1) {
                                                    if (qa3 == null) {
                                                        Double.longBitsToDouble(At.Y(i26, bArr7));
                                                        throw null;
                                                    }
                                                    throw new ClassCastException();
                                                }
                                                i41 = i26;
                                                if (i41 == i26) {
                                                }
                                            } else if (qa3 == null) {
                                                i41 = At.P(bArr7, i26, c0413a26);
                                                int i60 = c0413a26.f11289l + i41;
                                                if (i41 < i60) {
                                                    Double.longBitsToDouble(At.Y(i41, bArr7));
                                                    throw null;
                                                }
                                                if (i41 != i60) {
                                                    throw TA.e();
                                                }
                                                if (i41 == i26) {
                                                    i9 = i8;
                                                    i12 = i41;
                                                    i45 = i56;
                                                    bArr2 = bArr7;
                                                    break;
                                                } else {
                                                    i40 = i25;
                                                    bArr12 = bArr7;
                                                    obj6 = obj3;
                                                    i42 = i14;
                                                    i45 = i56;
                                                    i44 = i10;
                                                    unsafe6 = unsafe;
                                                    i47 = 1048575;
                                                    i46 = i13;
                                                    i43 = i11;
                                                }
                                            } else {
                                                throw new ClassCastException();
                                            }
                                        case 19:
                                        case 36:
                                            c1253tB = c1253tB4;
                                            i13 = i46;
                                            bArr7 = bArr;
                                            i25 = i7;
                                            i26 = i50;
                                            i10 = i44;
                                            QA qa4 = qa2;
                                            obj3 = obj7;
                                            i14 = i51;
                                            c0413a26 = c0413a2;
                                            if (i54 != 2) {
                                                if (i54 == 5) {
                                                    if (qa4 == null) {
                                                        Float.intBitsToFloat(At.p(i26, bArr7));
                                                        throw null;
                                                    }
                                                    throw new ClassCastException();
                                                }
                                                i41 = i26;
                                                if (i41 == i26) {
                                                }
                                            } else if (qa4 == null) {
                                                i41 = At.P(bArr7, i26, c0413a26);
                                                int i61 = c0413a26.f11289l + i41;
                                                if (i41 < i61) {
                                                    Float.intBitsToFloat(At.p(i41, bArr7));
                                                    throw null;
                                                }
                                                if (i41 != i61) {
                                                    throw TA.e();
                                                }
                                                if (i41 == i26) {
                                                }
                                            } else {
                                                throw new ClassCastException();
                                            }
                                            break;
                                        case 20:
                                        case C0898l7.zzm /* 21 */:
                                        case 37:
                                        case 38:
                                            c1253tB = c1253tB4;
                                            i13 = i46;
                                            bArr7 = bArr;
                                            i25 = i7;
                                            i26 = i50;
                                            i10 = i44;
                                            QA qa5 = qa2;
                                            obj3 = obj7;
                                            i14 = i51;
                                            c0413a26 = c0413a2;
                                            if (i54 == 2) {
                                                YA ya = (YA) qa5;
                                                i41 = At.P(bArr7, i26, c0413a26);
                                                int i62 = c0413a26.f11289l + i41;
                                                while (i41 < i62) {
                                                    i41 = At.U(bArr7, i41, c0413a26);
                                                    ya.e(c0413a26.f11290m);
                                                }
                                                if (i41 != i62) {
                                                    throw TA.e();
                                                }
                                            } else {
                                                if (i54 == 0) {
                                                    YA ya2 = (YA) qa5;
                                                    i41 = At.U(bArr7, i26, c0413a26);
                                                    ya2.e(c0413a26.f11290m);
                                                    while (i41 < i25) {
                                                        int P9 = At.P(bArr7, i41, c0413a26);
                                                        if (i13 == c0413a26.f11289l) {
                                                            i41 = At.U(bArr7, P9, c0413a26);
                                                            ya2.e(c0413a26.f11290m);
                                                        }
                                                    }
                                                }
                                                i41 = i26;
                                            }
                                            if (i41 == i26) {
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            bArr8 = bArr;
                                            i27 = i7;
                                            i28 = i50;
                                            i10 = i44;
                                            obj3 = obj7;
                                            i14 = i51;
                                            i29 = i46;
                                            c0413a26 = c0413a2;
                                            c1253tB = c1253tB4;
                                            if (i54 == 2) {
                                                KA ka = (KA) qa2;
                                                P5 = At.P(bArr8, i28, c0413a26);
                                                int i63 = c0413a26.f11289l + P5;
                                                while (P5 < i63) {
                                                    P5 = At.P(bArr8, P5, c0413a26);
                                                    ka.e(c0413a26.f11289l);
                                                }
                                                if (P5 != i63) {
                                                    throw TA.e();
                                                }
                                                int i64 = i27;
                                                i41 = P5;
                                                i25 = i64;
                                                bArr7 = bArr8;
                                                i26 = i28;
                                                i13 = i29;
                                                if (i41 == i26) {
                                                }
                                            } else {
                                                if (i54 == 0) {
                                                    bArr7 = bArr8;
                                                    i26 = i28;
                                                    i13 = i29;
                                                    i25 = i27;
                                                    i41 = At.T(i29, bArr7, i26, i27, qa2, c0413a26);
                                                    if (i41 == i26) {
                                                    }
                                                }
                                                bArr7 = bArr8;
                                                i25 = i27;
                                                i26 = i28;
                                                i13 = i29;
                                                i41 = i26;
                                                if (i41 == i26) {
                                                }
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            bArr8 = bArr;
                                            i27 = i7;
                                            i28 = i50;
                                            i10 = i44;
                                            obj3 = obj7;
                                            i14 = i51;
                                            i29 = i46;
                                            c0413a26 = c0413a2;
                                            c1253tB = c1253tB4;
                                            if (i54 == 2) {
                                                YA ya3 = (YA) qa2;
                                                P5 = At.P(bArr8, i28, c0413a26);
                                                int i65 = c0413a26.f11289l + P5;
                                                while (P5 < i65) {
                                                    ya3.e(At.Y(P5, bArr8));
                                                    P5 += 8;
                                                }
                                                if (P5 != i65) {
                                                    throw TA.e();
                                                }
                                            } else {
                                                if (i54 == 1) {
                                                    P5 = i28 + 8;
                                                    YA ya4 = (YA) qa2;
                                                    ya4.e(At.Y(i28, bArr8));
                                                    while (P5 < i27) {
                                                        int P10 = At.P(bArr8, P5, c0413a26);
                                                        if (i29 == c0413a26.f11289l) {
                                                            ya4.e(At.Y(P10, bArr8));
                                                            P5 = P10 + 8;
                                                        }
                                                    }
                                                }
                                                bArr7 = bArr8;
                                                i25 = i27;
                                                i26 = i28;
                                                i13 = i29;
                                                i41 = i26;
                                                if (i41 == i26) {
                                                }
                                            }
                                            int i642 = i27;
                                            i41 = P5;
                                            i25 = i642;
                                            bArr7 = bArr8;
                                            i26 = i28;
                                            i13 = i29;
                                            if (i41 == i26) {
                                            }
                                            break;
                                        case 24:
                                        case 31:
                                        case 41:
                                        case 45:
                                            bArr8 = bArr;
                                            i27 = i7;
                                            i28 = i50;
                                            i10 = i44;
                                            obj3 = obj7;
                                            i14 = i51;
                                            i29 = i46;
                                            c0413a26 = c0413a2;
                                            c1253tB = c1253tB4;
                                            if (i54 == 2) {
                                                KA ka2 = (KA) qa2;
                                                P5 = At.P(bArr8, i28, c0413a26);
                                                int i66 = c0413a26.f11289l + P5;
                                                while (P5 < i66) {
                                                    ka2.e(At.p(P5, bArr8));
                                                    P5 += 4;
                                                }
                                                if (P5 != i66) {
                                                    throw TA.e();
                                                }
                                            } else {
                                                if (i54 == 5) {
                                                    P5 = i28 + 4;
                                                    KA ka3 = (KA) qa2;
                                                    ka3.e(At.p(i28, bArr8));
                                                    while (P5 < i27) {
                                                        int P11 = At.P(bArr8, P5, c0413a26);
                                                        if (i29 == c0413a26.f11289l) {
                                                            ka3.e(At.p(P11, bArr8));
                                                            P5 = P11 + 4;
                                                        }
                                                    }
                                                }
                                                bArr7 = bArr8;
                                                i25 = i27;
                                                i26 = i28;
                                                i13 = i29;
                                                i41 = i26;
                                                if (i41 == i26) {
                                                }
                                            }
                                            int i6422 = i27;
                                            i41 = P5;
                                            i25 = i6422;
                                            bArr7 = bArr8;
                                            i26 = i28;
                                            i13 = i29;
                                            if (i41 == i26) {
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            bArr8 = bArr;
                                            i27 = i7;
                                            i28 = i50;
                                            i10 = i44;
                                            obj3 = obj7;
                                            i14 = i51;
                                            i29 = i46;
                                            c0413a26 = c0413a2;
                                            c1253tB = c1253tB4;
                                            if (i54 != 2) {
                                                if (i54 == 0) {
                                                    if (qa2 == null) {
                                                        At.U(bArr8, i28, c0413a26);
                                                        throw null;
                                                    }
                                                    throw new ClassCastException();
                                                }
                                                bArr7 = bArr8;
                                                i25 = i27;
                                                i26 = i28;
                                                i13 = i29;
                                                i41 = i26;
                                                if (i41 == i26) {
                                                }
                                            } else if (qa2 == null) {
                                                P5 = At.P(bArr8, i28, c0413a26);
                                                int i67 = c0413a26.f11289l + P5;
                                                if (P5 < i67) {
                                                    At.U(bArr8, P5, c0413a26);
                                                    throw null;
                                                }
                                                if (P5 != i67) {
                                                    throw TA.e();
                                                }
                                                int i64222 = i27;
                                                i41 = P5;
                                                i25 = i64222;
                                                bArr7 = bArr8;
                                                i26 = i28;
                                                i13 = i29;
                                                if (i41 == i26) {
                                                }
                                            } else {
                                                throw new ClassCastException();
                                            }
                                            break;
                                        case 26:
                                            bArr8 = bArr;
                                            i27 = i7;
                                            i28 = i50;
                                            i10 = i44;
                                            obj3 = obj7;
                                            i14 = i51;
                                            i29 = i46;
                                            c0413a26 = c0413a2;
                                            c1253tB = c1253tB4;
                                            if (i54 == 2) {
                                                if ((j8 & 536870912) == 0) {
                                                    P5 = At.P(bArr8, i28, c0413a26);
                                                    int i68 = c0413a26.f11289l;
                                                    if (i68 < 0) {
                                                        throw TA.c();
                                                    }
                                                    if (i68 == 0) {
                                                        qa2.add("");
                                                    } else {
                                                        qa2.add(new String(bArr8, P5, i68, RA.f9955a));
                                                        P5 += i68;
                                                    }
                                                    while (P5 < i27) {
                                                        int P12 = At.P(bArr8, P5, c0413a26);
                                                        if (i29 == c0413a26.f11289l) {
                                                            P5 = At.P(bArr8, P12, c0413a26);
                                                            int i69 = c0413a26.f11289l;
                                                            if (i69 < 0) {
                                                                throw TA.c();
                                                            }
                                                            if (i69 == 0) {
                                                                qa2.add("");
                                                            } else {
                                                                qa2.add(new String(bArr8, P5, i69, RA.f9955a));
                                                                P5 += i69;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    P5 = At.P(bArr8, i28, c0413a26);
                                                    int i70 = c0413a26.f11289l;
                                                    if (i70 < 0) {
                                                        throw TA.c();
                                                    }
                                                    if (i70 == 0) {
                                                        qa2.add("");
                                                    } else {
                                                        int i71 = P5 + i70;
                                                        if (BB.d(bArr8, P5, i71)) {
                                                            qa2.add(new String(bArr8, P5, i70, RA.f9955a));
                                                            P5 = i71;
                                                        } else {
                                                            throw TA.b();
                                                        }
                                                    }
                                                    while (P5 < i27) {
                                                        int P13 = At.P(bArr8, P5, c0413a26);
                                                        if (i29 == c0413a26.f11289l) {
                                                            P5 = At.P(bArr8, P13, c0413a26);
                                                            int i72 = c0413a26.f11289l;
                                                            if (i72 < 0) {
                                                                throw TA.c();
                                                            }
                                                            if (i72 == 0) {
                                                                qa2.add("");
                                                            } else {
                                                                int i73 = P5 + i72;
                                                                if (BB.d(bArr8, P5, i73)) {
                                                                    qa2.add(new String(bArr8, P5, i72, RA.f9955a));
                                                                    P5 = i73;
                                                                } else {
                                                                    throw TA.b();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                int i642222 = i27;
                                                i41 = P5;
                                                i25 = i642222;
                                                bArr7 = bArr8;
                                                i26 = i28;
                                                i13 = i29;
                                                if (i41 == i26) {
                                                }
                                            }
                                            bArr7 = bArr8;
                                            i25 = i27;
                                            i26 = i28;
                                            i13 = i29;
                                            i41 = i26;
                                            if (i41 == i26) {
                                            }
                                            break;
                                        case 27:
                                            i28 = i50;
                                            i10 = i44;
                                            QA qa6 = qa2;
                                            i14 = i51;
                                            i29 = i46;
                                            c1253tB = c1253tB4;
                                            if (i54 == 2) {
                                                obj3 = obj;
                                                i13 = i29;
                                                bArr7 = bArr;
                                                i26 = i28;
                                                c0413a26 = c0413a2;
                                                i41 = At.H(c0553dB.I(i11), i29, bArr, i28, i7, qa6, c0413a2);
                                                i25 = i7;
                                                if (i41 == i26) {
                                                }
                                            } else {
                                                obj3 = obj;
                                                bArr7 = bArr;
                                                i25 = i7;
                                                c0413a26 = c0413a2;
                                                i26 = i28;
                                                i13 = i29;
                                                i41 = i26;
                                                if (i41 == i26) {
                                                }
                                            }
                                            break;
                                        case 28:
                                            i30 = i50;
                                            i10 = i44;
                                            QA qa7 = qa2;
                                            i14 = i51;
                                            i31 = i46;
                                            bArr9 = bArr;
                                            c0413a25 = c0413a2;
                                            c1253tB = c1253tB4;
                                            i32 = i7;
                                            if (i54 == 2) {
                                                int P14 = At.P(bArr9, i30, c0413a25);
                                                int i74 = c0413a25.f11289l;
                                                if (i74 >= 0) {
                                                    if (i74 > bArr9.length - P14) {
                                                        throw TA.e();
                                                    }
                                                    if (i74 == 0) {
                                                        qa7.add(AbstractC1296uA.f14710l);
                                                    } else {
                                                        qa7.add(AbstractC1296uA.s(bArr9, P14, i74));
                                                        P14 += i74;
                                                    }
                                                    while (P14 < i32) {
                                                        int P15 = At.P(bArr9, P14, c0413a25);
                                                        if (i31 == c0413a25.f11289l) {
                                                            P14 = At.P(bArr9, P15, c0413a25);
                                                            int i75 = c0413a25.f11289l;
                                                            if (i75 >= 0) {
                                                                if (i75 > bArr9.length - P14) {
                                                                    throw TA.e();
                                                                }
                                                                if (i75 == 0) {
                                                                    qa7.add(AbstractC1296uA.f14710l);
                                                                } else {
                                                                    qa7.add(AbstractC1296uA.s(bArr9, P14, i75));
                                                                    P14 += i75;
                                                                }
                                                            } else {
                                                                throw TA.c();
                                                            }
                                                        } else {
                                                            i41 = P14;
                                                            i25 = i32;
                                                            bArr7 = bArr9;
                                                            c0413a26 = c0413a25;
                                                            i26 = i30;
                                                            i13 = i31;
                                                            obj3 = obj;
                                                            if (i41 == i26) {
                                                            }
                                                        }
                                                    }
                                                    i41 = P14;
                                                    i25 = i32;
                                                    bArr7 = bArr9;
                                                    c0413a26 = c0413a25;
                                                    i26 = i30;
                                                    i13 = i31;
                                                    obj3 = obj;
                                                    if (i41 == i26) {
                                                    }
                                                } else {
                                                    throw TA.c();
                                                }
                                            } else {
                                                i25 = i32;
                                                bArr7 = bArr9;
                                                c0413a26 = c0413a25;
                                                i26 = i30;
                                                i13 = i31;
                                                obj3 = obj;
                                                i41 = i26;
                                                if (i41 == i26) {
                                                }
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            i10 = i44;
                                            i31 = i46;
                                            c1253tB = c1253tB4;
                                            c0413a26 = c0413a2;
                                            if (i54 == 2) {
                                                KA ka4 = (KA) qa2;
                                                int P16 = At.P(bArr, i50, c0413a26);
                                                int i76 = c0413a26.f11289l + P16;
                                                while (P16 < i76) {
                                                    P16 = At.P(bArr, P16, c0413a26);
                                                    ka4.e(c0413a26.f11289l);
                                                }
                                                if (P16 != i76) {
                                                    throw TA.e();
                                                }
                                                T5 = P16;
                                                i32 = i7;
                                                i30 = i50;
                                                qa = qa2;
                                                bArr9 = bArr;
                                            } else if (i54 == 0) {
                                                qa = qa2;
                                                T5 = At.T(i31, bArr, i50, i7, qa, c0413a26);
                                                bArr9 = bArr;
                                                i30 = i50;
                                                i32 = i7;
                                            } else {
                                                i14 = i51;
                                                bArr7 = bArr;
                                                i25 = i7;
                                                i26 = i50;
                                                i13 = i31;
                                                obj3 = obj;
                                                i41 = i26;
                                                if (i41 == i26) {
                                                }
                                            }
                                            c0413a25 = c0413a26;
                                            AbstractC1165rB.r(obj7, i51, qa, c0553dB.H(i11), null, c0553dB.f11770j);
                                            i14 = i51;
                                            i41 = T5;
                                            i25 = i32;
                                            bArr7 = bArr9;
                                            c0413a26 = c0413a25;
                                            i26 = i30;
                                            i13 = i31;
                                            obj3 = obj;
                                            if (i41 == i26) {
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            bArr10 = bArr;
                                            i33 = i7;
                                            i10 = i44;
                                            i34 = i46;
                                            i35 = i50;
                                            c1253tB = c1253tB4;
                                            c0413a26 = c0413a2;
                                            if (i54 == 2) {
                                                KA ka5 = (KA) qa2;
                                                P6 = At.P(bArr10, i35, c0413a26);
                                                int i77 = c0413a26.f11289l + P6;
                                                while (P6 < i77) {
                                                    P6 = At.P(bArr10, P6, c0413a26);
                                                    ka5.e(AbstractC1370vx.c(c0413a26.f11289l));
                                                }
                                                if (P6 != i77) {
                                                    throw TA.e();
                                                }
                                            } else {
                                                if (i54 == 0) {
                                                    KA ka6 = (KA) qa2;
                                                    P6 = At.P(bArr10, i35, c0413a26);
                                                    ka6.e(AbstractC1370vx.c(c0413a26.f11289l));
                                                    while (P6 < i33) {
                                                        int P17 = At.P(bArr10, P6, c0413a26);
                                                        if (i34 == c0413a26.f11289l) {
                                                            P6 = At.P(bArr10, P17, c0413a26);
                                                            ka6.e(AbstractC1370vx.c(c0413a26.f11289l));
                                                        }
                                                    }
                                                }
                                                bArr7 = bArr10;
                                                i25 = i33;
                                                i26 = i35;
                                                i13 = i34;
                                                obj3 = obj7;
                                                i14 = i51;
                                                i41 = i26;
                                                if (i41 == i26) {
                                                }
                                            }
                                            i41 = P6;
                                            bArr7 = bArr10;
                                            i25 = i33;
                                            i26 = i35;
                                            i13 = i34;
                                            obj3 = obj7;
                                            i14 = i51;
                                            if (i41 == i26) {
                                            }
                                            break;
                                        case 34:
                                        case 48:
                                            bArr10 = bArr;
                                            i33 = i7;
                                            i10 = i44;
                                            i34 = i46;
                                            i35 = i50;
                                            c0413a26 = c0413a2;
                                            if (i54 == 2) {
                                                YA ya5 = (YA) qa2;
                                                P6 = At.P(bArr10, i35, c0413a26);
                                                int i78 = c0413a26.f11289l + P6;
                                                while (P6 < i78) {
                                                    P6 = At.U(bArr10, P6, c0413a26);
                                                    ya5.e(AbstractC1370vx.d(c0413a26.f11290m));
                                                    c1253tB4 = c1253tB4;
                                                }
                                                c1253tB = c1253tB4;
                                                if (P6 != i78) {
                                                    throw TA.e();
                                                }
                                            } else {
                                                c1253tB = c1253tB4;
                                                if (i54 == 0) {
                                                    YA ya6 = (YA) qa2;
                                                    P6 = At.U(bArr10, i35, c0413a26);
                                                    ya6.e(AbstractC1370vx.d(c0413a26.f11290m));
                                                    while (P6 < i33) {
                                                        int P18 = At.P(bArr10, P6, c0413a26);
                                                        if (i34 == c0413a26.f11289l) {
                                                            P6 = At.U(bArr10, P18, c0413a26);
                                                            ya6.e(AbstractC1370vx.d(c0413a26.f11290m));
                                                        }
                                                    }
                                                }
                                                bArr7 = bArr10;
                                                i25 = i33;
                                                i26 = i35;
                                                i13 = i34;
                                                obj3 = obj7;
                                                i14 = i51;
                                                i41 = i26;
                                                if (i41 == i26) {
                                                }
                                            }
                                            i41 = P6;
                                            bArr7 = bArr10;
                                            i25 = i33;
                                            i26 = i35;
                                            i13 = i34;
                                            obj3 = obj7;
                                            i14 = i51;
                                            if (i41 == i26) {
                                            }
                                            break;
                                        default:
                                            if (i54 == 3) {
                                                int i79 = (i46 & (-8)) | 4;
                                                InterfaceC1122qB I5 = c0553dB.I(i11);
                                                JA a7 = I5.a();
                                                int i80 = i50;
                                                C0553dB c0553dB2 = (C0553dB) I5;
                                                i34 = i46;
                                                int A6 = c0553dB2.A(a7, bArr, i80, i7, i79, c0413a2);
                                                C0553dB c0553dB3 = c0553dB2;
                                                int i81 = i79;
                                                c0413a26 = c0413a2;
                                                c0413a26.f11291n = a7;
                                                I5.b(a7);
                                                c0413a26.f11291n = a7;
                                                qa2.add(a7);
                                                int i82 = A6;
                                                while (true) {
                                                    if (i82 < i7) {
                                                        int i83 = i80;
                                                        int P19 = At.P(bArr, i82, c0413a26);
                                                        int i84 = i81;
                                                        if (i34 == c0413a26.f11289l) {
                                                            JA a8 = I5.a();
                                                            C0553dB c0553dB4 = c0553dB3;
                                                            C0413a2 c0413a27 = c0413a26;
                                                            int A7 = c0553dB4.A(a8, bArr, P19, i7, i84, c0413a27);
                                                            c0553dB3 = c0553dB4;
                                                            i81 = i84;
                                                            c0413a26 = c0413a27;
                                                            c0413a26.f11291n = a8;
                                                            I5.b(a8);
                                                            c0413a26.f11291n = a8;
                                                            qa2.add(a8);
                                                            i82 = A7;
                                                            i80 = i83;
                                                            i44 = i44;
                                                        } else {
                                                            i10 = i44;
                                                            i35 = i83;
                                                        }
                                                    } else {
                                                        i10 = i44;
                                                        i35 = i80;
                                                    }
                                                }
                                                i41 = i82;
                                                bArr7 = bArr;
                                                i25 = i7;
                                                c1253tB = c1253tB4;
                                                i26 = i35;
                                                i13 = i34;
                                                obj3 = obj7;
                                                i14 = i51;
                                                if (i41 == i26) {
                                                }
                                            } else {
                                                i10 = i44;
                                                c1253tB = c1253tB4;
                                                i13 = i46;
                                                bArr7 = bArr;
                                                i25 = i7;
                                                i26 = i50;
                                                obj3 = obj7;
                                                i14 = i51;
                                                c0413a26 = c0413a2;
                                                i41 = i26;
                                                if (i41 == i26) {
                                                }
                                            }
                                            break;
                                    }
                                }
                            } else if (i54 == 2) {
                                QA qa8 = (QA) unsafe7.getObject(obj7, j6);
                                if (!((AbstractC0945mA) qa8).f13095k) {
                                    int size2 = qa8.size();
                                    qa8 = qa8.a(size2 == 0 ? 10 : size2 + size2);
                                    unsafe7.putObject(obj7, j6, qa8);
                                }
                                QA qa9 = qa8;
                                bArr12 = bArr;
                                i40 = i7;
                                i41 = At.H(c0553dB.I(i11), i46, bArr12, i50, i40, qa9, c0413a2);
                                c0413a26 = c0413a2;
                                i43 = i11;
                                obj6 = obj;
                                i42 = i51;
                                i45 = i56;
                                i47 = 1048575;
                                i46 = i46;
                                unsafe6 = unsafe7;
                            } else {
                                c0413a26 = c0413a2;
                                unsafe5 = unsafe7;
                                i10 = i44;
                                obj3 = obj7;
                                i14 = i51;
                                i24 = i50;
                                bArr6 = bArr;
                                c1253tB = c1253tB4;
                                i13 = i46;
                                i9 = i8;
                                bArr2 = bArr6;
                                i45 = i56;
                                i12 = i24;
                                unsafe = unsafe5;
                            }
                        } else {
                            int i85 = iArr[i11 + 2];
                            int i86 = 1 << (i85 >>> 20);
                            int i87 = i85 & i47;
                            if (i87 != i44) {
                                int i88 = 1048575;
                                i15 = i11;
                                if (i44 != 1048575) {
                                    unsafe6.putInt(obj6, i44, i45);
                                    i88 = 1048575;
                                }
                                int i89 = i87 == i88 ? 0 : unsafe6.getInt(obj6, i87);
                                i16 = i87;
                                i45 = i89;
                            } else {
                                i15 = i11;
                                i16 = i44;
                            }
                            switch (E5) {
                                case 0:
                                    c0413a22 = c0413a2;
                                    i18 = i45;
                                    i19 = i50;
                                    i11 = i15;
                                    i17 = i16;
                                    i20 = i51;
                                    bArr3 = bArr;
                                    unsafe2 = unsafe6;
                                    if (i54 == 1) {
                                        i45 = i18 | i86;
                                        AbstractC1473yB.f15519c.a1(obj6, j6, Double.longBitsToDouble(At.Y(i19, bArr3)));
                                        i40 = i7;
                                        obj6 = obj6;
                                        i41 = i19 + 8;
                                        break;
                                    }
                                    obj4 = obj6;
                                    i9 = i8;
                                    i12 = i19;
                                    c1253tB = c1253tB4;
                                    c0413a26 = c0413a22;
                                    unsafe = unsafe2;
                                    bArr2 = bArr3;
                                    i13 = i46;
                                    i14 = i20;
                                    i45 = i18;
                                    i10 = i17;
                                    obj3 = obj4;
                                    break;
                                case 1:
                                    c0413a22 = c0413a2;
                                    i18 = i45;
                                    i19 = i50;
                                    i11 = i15;
                                    i17 = i16;
                                    i20 = i51;
                                    bArr3 = bArr;
                                    unsafe2 = unsafe6;
                                    if (i54 == 5) {
                                        i45 = i18 | i86;
                                        AbstractC1473yB.f15519c.b1(obj6, j6, Float.intBitsToFloat(At.p(i19, bArr3)));
                                        i40 = i7;
                                        i41 = i19 + 4;
                                        break;
                                    }
                                    obj4 = obj6;
                                    i9 = i8;
                                    i12 = i19;
                                    c1253tB = c1253tB4;
                                    c0413a26 = c0413a22;
                                    unsafe = unsafe2;
                                    bArr2 = bArr3;
                                    i13 = i46;
                                    i14 = i20;
                                    i45 = i18;
                                    i10 = i17;
                                    obj3 = obj4;
                                    break;
                                case 2:
                                case 3:
                                    c0413a22 = c0413a2;
                                    i18 = i45;
                                    i19 = i50;
                                    i11 = i15;
                                    i17 = i16;
                                    i20 = i51;
                                    bArr3 = bArr;
                                    if (i54 == 0) {
                                        i45 = i18 | i86;
                                        int U5 = At.U(bArr3, i19, c0413a22);
                                        unsafe6.putLong(obj6, j6, c0413a22.f11290m);
                                        i40 = i7;
                                        i41 = U5;
                                        break;
                                    }
                                    unsafe2 = unsafe6;
                                    obj4 = obj6;
                                    i9 = i8;
                                    i12 = i19;
                                    c1253tB = c1253tB4;
                                    c0413a26 = c0413a22;
                                    unsafe = unsafe2;
                                    bArr2 = bArr3;
                                    i13 = i46;
                                    i14 = i20;
                                    i45 = i18;
                                    i10 = i17;
                                    obj3 = obj4;
                                    break;
                                case 4:
                                case 11:
                                    c0413a22 = c0413a2;
                                    i18 = i45;
                                    i19 = i50;
                                    i11 = i15;
                                    i17 = i16;
                                    i20 = i51;
                                    bArr3 = bArr;
                                    if (i54 != 0) {
                                        unsafe2 = unsafe6;
                                        obj4 = obj6;
                                        i9 = i8;
                                        i12 = i19;
                                        c1253tB = c1253tB4;
                                        c0413a26 = c0413a22;
                                        unsafe = unsafe2;
                                        bArr2 = bArr3;
                                        i13 = i46;
                                        i14 = i20;
                                        i45 = i18;
                                        i10 = i17;
                                        obj3 = obj4;
                                        break;
                                    } else {
                                        i45 = i18 | i86;
                                        int P20 = At.P(bArr3, i19, c0413a22);
                                        unsafe6.putInt(obj6, j6, c0413a22.f11289l);
                                        i41 = P20;
                                        c0413a26 = c0413a22;
                                        i43 = i11;
                                        bArr12 = bArr3;
                                        i42 = i20;
                                        i44 = i17;
                                        i47 = 1048575;
                                        i40 = i7;
                                    }
                                case 5:
                                case 14:
                                    Unsafe unsafe11 = unsafe6;
                                    Object obj8 = obj6;
                                    i18 = i45;
                                    i19 = i50;
                                    i11 = i15;
                                    i20 = i51;
                                    i17 = i16;
                                    if (i54 != 1) {
                                        c0413a22 = c0413a2;
                                        bArr3 = bArr;
                                        obj4 = obj8;
                                        unsafe2 = unsafe11;
                                        i9 = i8;
                                        i12 = i19;
                                        c1253tB = c1253tB4;
                                        c0413a26 = c0413a22;
                                        unsafe = unsafe2;
                                        bArr2 = bArr3;
                                        i13 = i46;
                                        i14 = i20;
                                        i45 = i18;
                                        i10 = i17;
                                        obj3 = obj4;
                                        break;
                                    } else {
                                        bArr3 = bArr;
                                        unsafe6 = unsafe11;
                                        c0413a22 = c0413a2;
                                        obj6 = obj8;
                                        unsafe6.putLong(obj6, j6, At.Y(i19, bArr));
                                        i40 = i7;
                                        i41 = i19 + 8;
                                        i45 = i18 | i86;
                                        break;
                                    }
                                case 6:
                                case 13:
                                    unsafe3 = unsafe6;
                                    obj5 = obj6;
                                    i18 = i45;
                                    i19 = i50;
                                    i11 = i15;
                                    bArr4 = bArr;
                                    c0413a23 = c0413a2;
                                    i20 = i51;
                                    i17 = i16;
                                    if (i54 != 5) {
                                        bArr3 = bArr4;
                                        unsafe2 = unsafe3;
                                        obj4 = obj5;
                                        c0413a22 = c0413a23;
                                        i9 = i8;
                                        i12 = i19;
                                        c1253tB = c1253tB4;
                                        c0413a26 = c0413a22;
                                        unsafe = unsafe2;
                                        bArr2 = bArr3;
                                        i13 = i46;
                                        i14 = i20;
                                        i45 = i18;
                                        i10 = i17;
                                        obj3 = obj4;
                                        break;
                                    } else {
                                        unsafe3.putInt(obj5, j6, At.p(i19, bArr4));
                                        bArr12 = bArr4;
                                        unsafe6 = unsafe3;
                                        i41 = i19 + 4;
                                        c0413a26 = c0413a23;
                                        i45 = i18 | i86;
                                        obj6 = obj5;
                                        i43 = i11;
                                        i42 = i20;
                                        i44 = i17;
                                        i47 = 1048575;
                                        i40 = i7;
                                    }
                                case 7:
                                    unsafe3 = unsafe6;
                                    obj5 = obj6;
                                    i18 = i45;
                                    i19 = i50;
                                    i11 = i15;
                                    bArr4 = bArr;
                                    c0413a23 = c0413a2;
                                    i20 = i51;
                                    i17 = i16;
                                    if (i54 != 0) {
                                        bArr3 = bArr4;
                                        unsafe2 = unsafe3;
                                        obj4 = obj5;
                                        c0413a22 = c0413a23;
                                        i9 = i8;
                                        i12 = i19;
                                        c1253tB = c1253tB4;
                                        c0413a26 = c0413a22;
                                        unsafe = unsafe2;
                                        bArr2 = bArr3;
                                        i13 = i46;
                                        i14 = i20;
                                        i45 = i18;
                                        i10 = i17;
                                        obj3 = obj4;
                                        break;
                                    } else {
                                        int i90 = i18 | i86;
                                        int U6 = At.U(bArr4, i19, c0413a23);
                                        AbstractC1473yB.f15519c.Y0(obj5, j6, c0413a23.f11290m != 0);
                                        c0413a26 = c0413a23;
                                        i45 = i90;
                                        obj6 = obj5;
                                        i43 = i11;
                                        i42 = i20;
                                        i44 = i17;
                                        i47 = 1048575;
                                        bArr12 = bArr4;
                                        unsafe6 = unsafe3;
                                        i41 = U6;
                                        i40 = i7;
                                    }
                                case 8:
                                    unsafe3 = unsafe6;
                                    obj5 = obj6;
                                    i18 = i45;
                                    i19 = i50;
                                    i11 = i15;
                                    bArr4 = bArr;
                                    c0413a23 = c0413a2;
                                    i20 = i51;
                                    i17 = i16;
                                    if (i54 == 2) {
                                        if ((i55 & 536870912) != 0) {
                                            i22 = At.P(bArr4, i19, c0413a23);
                                            int i91 = c0413a23.f11289l;
                                            if (i91 < 0) {
                                                throw TA.c();
                                            }
                                            i21 = i18 | i86;
                                            if (i91 == 0) {
                                                c0413a23.f11291n = "";
                                            } else {
                                                BB.f7295a.getClass();
                                                c0413a23.f11291n = Gy.g(bArr4, i22, i91);
                                                i22 += i91;
                                            }
                                        } else {
                                            int i92 = i18 | i86;
                                            int P21 = At.P(bArr4, i19, c0413a23);
                                            int i93 = c0413a23.f11289l;
                                            if (i93 < 0) {
                                                throw TA.c();
                                            }
                                            if (i93 == 0) {
                                                c0413a23.f11291n = "";
                                            } else {
                                                c0413a23.f11291n = new String(bArr4, P21, i93, RA.f9955a);
                                                P21 += i93;
                                            }
                                            i21 = i92;
                                            i22 = P21;
                                        }
                                        unsafe3.putObject(obj5, j6, c0413a23.f11291n);
                                        int i94 = i22;
                                        bArr12 = bArr4;
                                        unsafe6 = unsafe3;
                                        i41 = i94;
                                        i40 = i7;
                                        c0413a26 = c0413a23;
                                        i45 = i21;
                                        obj6 = obj5;
                                        i43 = i11;
                                        break;
                                    }
                                    bArr3 = bArr4;
                                    unsafe2 = unsafe3;
                                    obj4 = obj5;
                                    c0413a22 = c0413a23;
                                    i9 = i8;
                                    i12 = i19;
                                    c1253tB = c1253tB4;
                                    c0413a26 = c0413a22;
                                    unsafe = unsafe2;
                                    bArr2 = bArr3;
                                    i13 = i46;
                                    i14 = i20;
                                    i45 = i18;
                                    i10 = i17;
                                    obj3 = obj4;
                                    break;
                                case 9:
                                    Object obj9 = obj6;
                                    Unsafe unsafe12 = unsafe6;
                                    i18 = i45;
                                    i19 = i50;
                                    i11 = i15;
                                    i20 = i51;
                                    if (i54 != 2) {
                                        bArr3 = bArr;
                                        obj4 = obj9;
                                        i17 = i16;
                                        c0413a22 = c0413a2;
                                        unsafe2 = unsafe12;
                                        i9 = i8;
                                        i12 = i19;
                                        c1253tB = c1253tB4;
                                        c0413a26 = c0413a22;
                                        unsafe = unsafe2;
                                        bArr2 = bArr3;
                                        i13 = i46;
                                        i14 = i20;
                                        i45 = i18;
                                        i10 = i17;
                                        obj3 = obj4;
                                        break;
                                    } else {
                                        i45 = i18 | i86;
                                        Object k5 = c0553dB.k(i11, obj9);
                                        c0413a26 = c0413a2;
                                        i40 = i7;
                                        i41 = At.W(k5, c0553dB.I(i11), bArr, i19, i40, c0413a26);
                                        c0553dB.t(i11, obj9, k5);
                                        bArr12 = bArr;
                                        unsafe6 = unsafe12;
                                        obj6 = obj9;
                                        i44 = i16;
                                        i43 = i11;
                                        i42 = i20;
                                        break;
                                    }
                                case 10:
                                    Object obj10 = obj6;
                                    unsafe4 = unsafe6;
                                    obj4 = obj10;
                                    bArr5 = bArr;
                                    c0413a24 = c0413a2;
                                    i18 = i45;
                                    i19 = i50;
                                    i11 = i15;
                                    i20 = i51;
                                    if (i54 != 2) {
                                        bArr3 = bArr5;
                                        i17 = i16;
                                        unsafe2 = unsafe4;
                                        c0413a22 = c0413a24;
                                        i9 = i8;
                                        i12 = i19;
                                        c1253tB = c1253tB4;
                                        c0413a26 = c0413a22;
                                        unsafe = unsafe2;
                                        bArr2 = bArr3;
                                        i13 = i46;
                                        i14 = i20;
                                        i45 = i18;
                                        i10 = i17;
                                        obj3 = obj4;
                                        break;
                                    } else {
                                        i23 = i18 | i86;
                                        c6 = At.c(bArr5, i19, c0413a24);
                                        unsafe4.putObject(obj4, j6, c0413a24.f11291n);
                                        Unsafe unsafe13 = unsafe4;
                                        obj6 = obj4;
                                        unsafe6 = unsafe13;
                                        i45 = i23;
                                        c0413a26 = c0413a24;
                                        i41 = c6;
                                        bArr12 = bArr5;
                                        i44 = i16;
                                        i43 = i11;
                                        i42 = i20;
                                        i47 = 1048575;
                                        i40 = i7;
                                    }
                                case 12:
                                    Object obj11 = obj6;
                                    unsafe4 = unsafe6;
                                    obj4 = obj11;
                                    bArr5 = bArr;
                                    c0413a24 = c0413a2;
                                    i18 = i45;
                                    i19 = i50;
                                    i11 = i15;
                                    i20 = i51;
                                    if (i54 != 0) {
                                        bArr3 = bArr5;
                                        i17 = i16;
                                        unsafe2 = unsafe4;
                                        c0413a22 = c0413a24;
                                        i9 = i8;
                                        i12 = i19;
                                        c1253tB = c1253tB4;
                                        c0413a26 = c0413a22;
                                        unsafe = unsafe2;
                                        bArr2 = bArr3;
                                        i13 = i46;
                                        i14 = i20;
                                        i45 = i18;
                                        i10 = i17;
                                        obj3 = obj4;
                                        break;
                                    } else {
                                        c6 = At.P(bArr5, i19, c0413a24);
                                        int i95 = c0413a24.f11289l;
                                        MA H6 = c0553dB.H(i11);
                                        if ((i55 & Integer.MIN_VALUE) != 0 && H6 != null && !H6.b(i95)) {
                                            JA ja2 = (JA) obj4;
                                            C1253tB c1253tB6 = ja2.zzt;
                                            if (c1253tB6 == c1253tB4) {
                                                c1253tB6 = C1253tB.b();
                                                ja2.zzt = c1253tB6;
                                            }
                                            c1253tB6.c(i46, Long.valueOf(i95));
                                            obj6 = obj4;
                                            unsafe6 = unsafe4;
                                            c0413a26 = c0413a24;
                                            i41 = c6;
                                            bArr12 = bArr5;
                                            i44 = i16;
                                            i43 = i11;
                                            i42 = i20;
                                            i45 = i18;
                                            i47 = 1048575;
                                            i40 = i7;
                                        } else {
                                            i23 = i18 | i86;
                                            unsafe4.putInt(obj4, j6, i95);
                                            Unsafe unsafe132 = unsafe4;
                                            obj6 = obj4;
                                            unsafe6 = unsafe132;
                                            i45 = i23;
                                            c0413a26 = c0413a24;
                                            i41 = c6;
                                            bArr12 = bArr5;
                                            i44 = i16;
                                            i43 = i11;
                                            i42 = i20;
                                            i47 = 1048575;
                                            i40 = i7;
                                        }
                                    }
                                case 15:
                                    Object obj12 = obj6;
                                    unsafe4 = unsafe6;
                                    obj4 = obj12;
                                    bArr5 = bArr;
                                    c0413a24 = c0413a2;
                                    i18 = i45;
                                    i19 = i50;
                                    i11 = i15;
                                    i20 = i51;
                                    if (i54 != 0) {
                                        bArr3 = bArr5;
                                        i17 = i16;
                                        unsafe2 = unsafe4;
                                        c0413a22 = c0413a24;
                                        i9 = i8;
                                        i12 = i19;
                                        c1253tB = c1253tB4;
                                        c0413a26 = c0413a22;
                                        unsafe = unsafe2;
                                        bArr2 = bArr3;
                                        i13 = i46;
                                        i14 = i20;
                                        i45 = i18;
                                        i10 = i17;
                                        obj3 = obj4;
                                        break;
                                    } else {
                                        i23 = i18 | i86;
                                        c6 = At.P(bArr5, i19, c0413a24);
                                        unsafe4.putInt(obj4, j6, AbstractC1370vx.c(c0413a24.f11289l));
                                        Unsafe unsafe1322 = unsafe4;
                                        obj6 = obj4;
                                        unsafe6 = unsafe1322;
                                        i45 = i23;
                                        c0413a26 = c0413a24;
                                        i41 = c6;
                                        bArr12 = bArr5;
                                        i44 = i16;
                                        i43 = i11;
                                        i42 = i20;
                                        i47 = 1048575;
                                        i40 = i7;
                                    }
                                case 16:
                                    c0413a24 = c0413a2;
                                    i19 = i50;
                                    i11 = i15;
                                    if (i54 != 0) {
                                        Object obj13 = obj6;
                                        Unsafe unsafe14 = unsafe6;
                                        obj4 = obj13;
                                        i17 = i16;
                                        i20 = i51;
                                        i18 = i45;
                                        unsafe2 = unsafe14;
                                        bArr3 = bArr;
                                        c0413a22 = c0413a24;
                                        i9 = i8;
                                        i12 = i19;
                                        c1253tB = c1253tB4;
                                        c0413a26 = c0413a22;
                                        unsafe = unsafe2;
                                        bArr2 = bArr3;
                                        i13 = i46;
                                        i14 = i20;
                                        i45 = i18;
                                        i10 = i17;
                                        obj3 = obj4;
                                        break;
                                    } else {
                                        i45 |= i86;
                                        int U7 = At.U(bArr, i19, c0413a24);
                                        unsafe6.putLong(obj6, j6, AbstractC1370vx.d(c0413a24.f11290m));
                                        obj6 = obj6;
                                        unsafe6 = unsafe6;
                                        i40 = i7;
                                        c0413a26 = c0413a2;
                                        i41 = U7;
                                        bArr12 = bArr;
                                        i44 = i16;
                                        i43 = i11;
                                        i42 = i51;
                                        break;
                                    }
                                default:
                                    if (i54 != 3) {
                                        i11 = i15;
                                        c0413a22 = c0413a2;
                                        i17 = i16;
                                        i18 = i45;
                                        i19 = i50;
                                        unsafe2 = unsafe6;
                                        obj4 = obj6;
                                        i20 = i51;
                                        bArr3 = bArr;
                                        i9 = i8;
                                        i12 = i19;
                                        c1253tB = c1253tB4;
                                        c0413a26 = c0413a22;
                                        unsafe = unsafe2;
                                        bArr2 = bArr3;
                                        i13 = i46;
                                        i14 = i20;
                                        i45 = i18;
                                        i10 = i17;
                                        obj3 = obj4;
                                        break;
                                    } else {
                                        i45 |= i86;
                                        int i96 = i15;
                                        Object k6 = c0553dB.k(i96, obj6);
                                        int A8 = ((C0553dB) c0553dB.I(i96)).A(k6, bArr, i50, i7, (i51 << 3) | 4, c0413a2);
                                        c0413a2.f11291n = k6;
                                        c0553dB.t(i96, obj6, k6);
                                        i40 = i7;
                                        c0413a26 = c0413a2;
                                        i43 = i96;
                                        i42 = i51;
                                        i47 = 1048575;
                                        i41 = A8;
                                        bArr12 = bArr;
                                        i44 = i16;
                                    }
                            }
                        }
                    } else {
                        i9 = i8;
                        unsafe = unsafe6;
                        i12 = i50;
                        c1253tB = c1253tB4;
                        i10 = i44;
                        i13 = i46;
                        i11 = 0;
                        bArr2 = bArr;
                        obj3 = obj6;
                        i14 = i51;
                    }
                    if (i13 != i9 || i9 == 0) {
                        JA ja3 = (JA) obj3;
                        C1253tB c1253tB7 = ja3.zzt;
                        if (c1253tB7 == c1253tB) {
                            c1253tB7 = C1253tB.b();
                            ja3.zzt = c1253tB7;
                        }
                        C1253tB c1253tB8 = c1253tB7;
                        int i97 = i13;
                        int M5 = At.M(i97, bArr2, i12, i7, c1253tB8, c0413a26);
                        i40 = i7;
                        bArr12 = bArr;
                        c0413a26 = c0413a2;
                        i41 = M5;
                        obj6 = obj3;
                        i43 = i11;
                        i42 = i14;
                        i44 = i10;
                        i47 = 1048575;
                        c0553dB = this;
                        i46 = i97;
                        unsafe6 = unsafe;
                    } else {
                        i40 = i7;
                        i41 = i12;
                        i46 = i13;
                    }
                } else {
                    i9 = i8;
                    unsafe = unsafe6;
                    i10 = i44;
                    obj2 = null;
                    obj3 = obj6;
                }
            }
            c0413a26 = c0413a22;
            unsafe6 = unsafe2;
            i43 = i11;
            bArr12 = bArr3;
            i42 = i20;
            i44 = i17;
        }
    }

    public final int D(int i6, int i7) {
        int[] iArr = this.f11763a;
        int length = (iArr.length / 3) - 1;
        while (i7 <= length) {
            int i8 = (length + i7) >>> 1;
            int i9 = i8 * 3;
            int i10 = iArr[i9];
            if (i6 == i10) {
                return i9;
            }
            if (i6 < i10) {
                length = i8 - 1;
            } else {
                i7 = i8 + 1;
            }
        }
        return -1;
    }

    public final int F(int i6) {
        return this.f11763a[i6 + 1];
    }

    public final MA H(int i6) {
        int i7 = i6 / 3;
        return (MA) this.f11764b[i7 + i7 + 1];
    }

    public final InterfaceC1122qB I(int i6) {
        int i7 = i6 / 3;
        int i8 = i7 + i7;
        Object[] objArr = this.f11764b;
        InterfaceC1122qB interfaceC1122qB = (InterfaceC1122qB) objArr[i8];
        if (interfaceC1122qB != null) {
            return interfaceC1122qB;
        }
        InterfaceC1122qB a6 = C0772iB.f12463c.a((Class) objArr[i8 + 1]);
        objArr[i8] = a6;
        return a6;
    }

    public final void J(int i6, Object obj, Object obj2) {
        int i7 = this.f11763a[i6];
        Object i8 = AbstractC1473yB.i(F(i6) & 1048575, obj);
        if (i8 == null || H(i6) == null) {
            return;
        }
        K(i6).getClass();
        throw new ClassCastException();
    }

    public final Object K(int i6) {
        int i7 = i6 / 3;
        return this.f11764b[i7 + i7];
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final JA a() {
        return ((JA) this.e).n();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final void b(Object obj) {
        if (y(obj)) {
            if (obj instanceof JA) {
                JA ja = (JA) obj;
                ja.f(Integer.MAX_VALUE);
                ja.zzq = 0;
                ja.k();
            }
            int i6 = 0;
            while (true) {
                int[] iArr = this.f11763a;
                if (i6 < iArr.length) {
                    int F4 = F(i6);
                    int i7 = 1048575 & F4;
                    int E5 = E(F4);
                    long j6 = i7;
                    if (E5 != 9) {
                        if (E5 != 60 && E5 != 68) {
                            switch (E5) {
                                case 18:
                                case 19:
                                case 20:
                                case C0898l7.zzm /* 21 */:
                                case 22:
                                case 23:
                                case 24:
                                case 25:
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                case 33:
                                case 34:
                                case 35:
                                case 36:
                                case 37:
                                case 38:
                                case 39:
                                case 40:
                                case 41:
                                case 42:
                                case 43:
                                case 44:
                                case 45:
                                case 46:
                                case 47:
                                case 48:
                                case 49:
                                    AbstractC0945mA abstractC0945mA = (AbstractC0945mA) ((QA) AbstractC1473yB.i(j6, obj));
                                    if (!abstractC0945mA.f13095k) {
                                        break;
                                    } else {
                                        abstractC0945mA.f13095k = false;
                                        break;
                                    }
                                case 50:
                                    Unsafe unsafe = f11762l;
                                    Object object = unsafe.getObject(obj, j6);
                                    if (object == null) {
                                        break;
                                    } else {
                                        ((ZA) object).f11139k = false;
                                        unsafe.putObject(obj, j6, object);
                                        break;
                                    }
                            }
                        } else if (z(iArr[i6], i6, obj)) {
                            I(i6).b(f11762l.getObject(obj, j6));
                        }
                        i6 += 3;
                    }
                    if (w(i6, obj)) {
                        I(i6).b(f11762l.getObject(obj, j6));
                    }
                    i6 += 3;
                } else {
                    this.f11770j.getClass();
                    C1253tB c1253tB = ((JA) obj).zzt;
                    if (c1253tB.e) {
                        c1253tB.e = false;
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final void c(Object obj, byte[] bArr, int i6, int i7, C0413a2 c0413a2) {
        A(obj, bArr, i6, i7, 0, c0413a2);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final void d(java.lang.Object r23, com.google.android.gms.internal.ads.Im r24, com.google.android.gms.internal.ads.CA r25) {
        /*
            Method dump skipped, instructions count: 1892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C0553dB.d(java.lang.Object, com.google.android.gms.internal.ads.Im, com.google.android.gms.internal.ads.CA):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x01eb, code lost:
    
        if (r2 != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d9, code lost:
    
        if (r2 != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00db, code lost:
    
        r6 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00dd, code lost:
    
        r1 = r6 + r1;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x001e. Please report as an issue. */
    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(JA ja) {
        int i6;
        long doubleToLongBits;
        int i7;
        int floatToIntBits;
        int i8;
        int i9;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int[] iArr = this.f11763a;
            if (i10 < iArr.length) {
                int F4 = F(i10);
                int i12 = 1048575 & F4;
                int E5 = E(F4);
                int i13 = iArr[i10];
                long j6 = i12;
                int i14 = 1237;
                int i15 = 37;
                switch (E5) {
                    case 0:
                        i6 = i11 * 53;
                        doubleToLongBits = Double.doubleToLongBits(AbstractC1473yB.f15519c.U0(j6, ja));
                        Charset charset = RA.f9955a;
                        i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    case 1:
                        i7 = i11 * 53;
                        floatToIntBits = Float.floatToIntBits(AbstractC1473yB.f15519c.V0(j6, ja));
                        i11 = floatToIntBits + i7;
                        break;
                    case 2:
                        i6 = i11 * 53;
                        doubleToLongBits = AbstractC1473yB.g(j6, ja);
                        Charset charset2 = RA.f9955a;
                        i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    case 3:
                        i6 = i11 * 53;
                        doubleToLongBits = AbstractC1473yB.g(j6, ja);
                        Charset charset3 = RA.f9955a;
                        i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    case 4:
                        i7 = i11 * 53;
                        floatToIntBits = AbstractC1473yB.e(j6, ja);
                        i11 = floatToIntBits + i7;
                        break;
                    case 5:
                        i6 = i11 * 53;
                        doubleToLongBits = AbstractC1473yB.g(j6, ja);
                        Charset charset4 = RA.f9955a;
                        i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    case 6:
                        i7 = i11 * 53;
                        floatToIntBits = AbstractC1473yB.e(j6, ja);
                        i11 = floatToIntBits + i7;
                        break;
                    case 7:
                        i8 = i11 * 53;
                        boolean c12 = AbstractC1473yB.f15519c.c1(j6, ja);
                        Charset charset5 = RA.f9955a;
                        break;
                    case 8:
                        i7 = i11 * 53;
                        floatToIntBits = ((String) AbstractC1473yB.i(j6, ja)).hashCode();
                        i11 = floatToIntBits + i7;
                        break;
                    case 9:
                        i9 = i11 * 53;
                        Object i16 = AbstractC1473yB.i(j6, ja);
                        if (i16 != null) {
                            i15 = i16.hashCode();
                        }
                        i11 = i9 + i15;
                        break;
                    case 10:
                        i7 = i11 * 53;
                        floatToIntBits = AbstractC1473yB.i(j6, ja).hashCode();
                        i11 = floatToIntBits + i7;
                        break;
                    case 11:
                        i7 = i11 * 53;
                        floatToIntBits = AbstractC1473yB.e(j6, ja);
                        i11 = floatToIntBits + i7;
                        break;
                    case 12:
                        i7 = i11 * 53;
                        floatToIntBits = AbstractC1473yB.e(j6, ja);
                        i11 = floatToIntBits + i7;
                        break;
                    case 13:
                        i7 = i11 * 53;
                        floatToIntBits = AbstractC1473yB.e(j6, ja);
                        i11 = floatToIntBits + i7;
                        break;
                    case 14:
                        i6 = i11 * 53;
                        doubleToLongBits = AbstractC1473yB.g(j6, ja);
                        Charset charset6 = RA.f9955a;
                        i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    case 15:
                        i7 = i11 * 53;
                        floatToIntBits = AbstractC1473yB.e(j6, ja);
                        i11 = floatToIntBits + i7;
                        break;
                    case 16:
                        i6 = i11 * 53;
                        doubleToLongBits = AbstractC1473yB.g(j6, ja);
                        Charset charset7 = RA.f9955a;
                        i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    case 17:
                        i9 = i11 * 53;
                        Object i17 = AbstractC1473yB.i(j6, ja);
                        if (i17 != null) {
                            i15 = i17.hashCode();
                        }
                        i11 = i9 + i15;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case C0898l7.zzm /* 21 */:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        i7 = i11 * 53;
                        floatToIntBits = AbstractC1473yB.i(j6, ja).hashCode();
                        i11 = floatToIntBits + i7;
                        break;
                    case 50:
                        i7 = i11 * 53;
                        floatToIntBits = AbstractC1473yB.i(j6, ja).hashCode();
                        i11 = floatToIntBits + i7;
                        break;
                    case 51:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i6 = i11 * 53;
                            doubleToLongBits = Double.doubleToLongBits(((Double) AbstractC1473yB.i(j6, ja)).doubleValue());
                            Charset charset8 = RA.f9955a;
                            i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                            break;
                        }
                    case 52:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = Float.floatToIntBits(((Float) AbstractC1473yB.i(j6, ja)).floatValue());
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 53:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i6 = i11 * 53;
                            doubleToLongBits = G(j6, ja);
                            Charset charset9 = RA.f9955a;
                            i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                            break;
                        }
                    case 54:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i6 = i11 * 53;
                            doubleToLongBits = G(j6, ja);
                            Charset charset10 = RA.f9955a;
                            i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                            break;
                        }
                    case 55:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = C(j6, ja);
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 56:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i6 = i11 * 53;
                            doubleToLongBits = G(j6, ja);
                            Charset charset11 = RA.f9955a;
                            i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                            break;
                        }
                    case 57:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = C(j6, ja);
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 58:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i8 = i11 * 53;
                            boolean booleanValue = ((Boolean) AbstractC1473yB.i(j6, ja)).booleanValue();
                            Charset charset12 = RA.f9955a;
                            break;
                        }
                    case 59:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = ((String) AbstractC1473yB.i(j6, ja)).hashCode();
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 60:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = AbstractC1473yB.i(j6, ja).hashCode();
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 61:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = AbstractC1473yB.i(j6, ja).hashCode();
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 62:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = C(j6, ja);
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 63:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = C(j6, ja);
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 64:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = C(j6, ja);
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 65:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i6 = i11 * 53;
                            doubleToLongBits = G(j6, ja);
                            Charset charset13 = RA.f9955a;
                            i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                            break;
                        }
                    case 66:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = C(j6, ja);
                            i11 = floatToIntBits + i7;
                            break;
                        }
                    case 67:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i6 = i11 * 53;
                            doubleToLongBits = G(j6, ja);
                            Charset charset14 = RA.f9955a;
                            i11 = i6 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                            break;
                        }
                    case 68:
                        if (!z(i13, i10, ja)) {
                            break;
                        } else {
                            i7 = i11 * 53;
                            floatToIntBits = AbstractC1473yB.i(j6, ja).hashCode();
                            i11 = floatToIntBits + i7;
                            break;
                        }
                }
                i10 += 3;
            } else {
                return ja.zzt.hashCode() + (i11 * 53);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final void f(Object obj, Object obj2) {
        Object obj3;
        n(obj);
        obj2.getClass();
        int i6 = 0;
        while (true) {
            int[] iArr = this.f11763a;
            if (i6 < iArr.length) {
                int F4 = F(i6);
                int i7 = 1048575 & F4;
                int E5 = E(F4);
                int i8 = iArr[i6];
                long j6 = i7;
                switch (E5) {
                    case 0:
                        if (w(i6, obj2)) {
                            AbstractC1429xB abstractC1429xB = AbstractC1473yB.f15519c;
                            obj3 = obj;
                            abstractC1429xB.a1(obj3, j6, abstractC1429xB.U0(j6, obj2));
                            r(i6, obj3);
                            break;
                        }
                        break;
                    case 1:
                        if (w(i6, obj2)) {
                            AbstractC1429xB abstractC1429xB2 = AbstractC1473yB.f15519c;
                            abstractC1429xB2.b1(obj, j6, abstractC1429xB2.V0(j6, obj2));
                            r(i6, obj);
                            break;
                        }
                        break;
                    case 2:
                        if (w(i6, obj2)) {
                            AbstractC1473yB.m(obj, j6, AbstractC1473yB.g(j6, obj2));
                            r(i6, obj);
                            break;
                        }
                        break;
                    case 3:
                        if (w(i6, obj2)) {
                            AbstractC1473yB.m(obj, j6, AbstractC1473yB.g(j6, obj2));
                            r(i6, obj);
                            break;
                        }
                        break;
                    case 4:
                        if (w(i6, obj2)) {
                            AbstractC1473yB.l(j6, obj, AbstractC1473yB.e(j6, obj2));
                            r(i6, obj);
                            break;
                        }
                        break;
                    case 5:
                        if (w(i6, obj2)) {
                            AbstractC1473yB.m(obj, j6, AbstractC1473yB.g(j6, obj2));
                            r(i6, obj);
                            break;
                        }
                        break;
                    case 6:
                        if (w(i6, obj2)) {
                            AbstractC1473yB.l(j6, obj, AbstractC1473yB.e(j6, obj2));
                            r(i6, obj);
                            break;
                        }
                        break;
                    case 7:
                        if (w(i6, obj2)) {
                            AbstractC1429xB abstractC1429xB3 = AbstractC1473yB.f15519c;
                            abstractC1429xB3.Y0(obj, j6, abstractC1429xB3.c1(j6, obj2));
                            r(i6, obj);
                            break;
                        }
                        break;
                    case 8:
                        if (w(i6, obj2)) {
                            AbstractC1473yB.n(obj, j6, AbstractC1473yB.i(j6, obj2));
                            r(i6, obj);
                            break;
                        }
                        break;
                    case 9:
                        o(i6, obj, obj2);
                        break;
                    case 10:
                        if (w(i6, obj2)) {
                            AbstractC1473yB.n(obj, j6, AbstractC1473yB.i(j6, obj2));
                            r(i6, obj);
                            break;
                        }
                        break;
                    case 11:
                        if (w(i6, obj2)) {
                            AbstractC1473yB.l(j6, obj, AbstractC1473yB.e(j6, obj2));
                            r(i6, obj);
                            break;
                        }
                        break;
                    case 12:
                        if (w(i6, obj2)) {
                            AbstractC1473yB.l(j6, obj, AbstractC1473yB.e(j6, obj2));
                            r(i6, obj);
                            break;
                        }
                        break;
                    case 13:
                        if (w(i6, obj2)) {
                            AbstractC1473yB.l(j6, obj, AbstractC1473yB.e(j6, obj2));
                            r(i6, obj);
                            break;
                        }
                        break;
                    case 14:
                        if (w(i6, obj2)) {
                            AbstractC1473yB.m(obj, j6, AbstractC1473yB.g(j6, obj2));
                            r(i6, obj);
                            break;
                        }
                        break;
                    case 15:
                        if (w(i6, obj2)) {
                            AbstractC1473yB.l(j6, obj, AbstractC1473yB.e(j6, obj2));
                            r(i6, obj);
                            break;
                        }
                        break;
                    case 16:
                        if (w(i6, obj2)) {
                            AbstractC1473yB.m(obj, j6, AbstractC1473yB.g(j6, obj2));
                            r(i6, obj);
                            break;
                        }
                        break;
                    case 17:
                        o(i6, obj, obj2);
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case C0898l7.zzm /* 21 */:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        QA qa = (QA) AbstractC1473yB.i(j6, obj);
                        QA qa2 = (QA) AbstractC1473yB.i(j6, obj2);
                        int size = qa.size();
                        int size2 = qa2.size();
                        if (size > 0 && size2 > 0) {
                            if (!((AbstractC0945mA) qa).f13095k) {
                                qa = qa.a(size2 + size);
                            }
                            qa.addAll(qa2);
                        }
                        if (size > 0) {
                            qa2 = qa;
                        }
                        AbstractC1473yB.n(obj, j6, qa2);
                        break;
                    case 50:
                        C1110q c1110q = AbstractC1165rB.f13937a;
                        AbstractC1473yB.n(obj, j6, Gy.f(AbstractC1473yB.i(j6, obj), AbstractC1473yB.i(j6, obj2)));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        if (z(i8, i6, obj2)) {
                            AbstractC1473yB.n(obj, j6, AbstractC1473yB.i(j6, obj2));
                            s(i8, i6, obj);
                            break;
                        }
                        break;
                    case 60:
                        p(i6, obj, obj2);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (z(i8, i6, obj2)) {
                            AbstractC1473yB.n(obj, j6, AbstractC1473yB.i(j6, obj2));
                            s(i8, i6, obj);
                            break;
                        }
                        break;
                    case 68:
                        p(i6, obj, obj2);
                        break;
                }
                obj3 = obj;
                i6 += 3;
                obj = obj3;
            } else {
                AbstractC1165rB.s(obj, obj2);
                return;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x004e. Please report as an issue. */
    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final int g(JA ja) {
        int i6;
        int Z5;
        int a02;
        int i7;
        int i8;
        int a6;
        int Z6;
        int size;
        int q5;
        int Z7;
        int Z8;
        int Z9;
        int i9;
        int Z10;
        int a03;
        C0553dB c0553dB = this;
        JA ja2 = ja;
        Unsafe unsafe = f11762l;
        int i10 = 1048575;
        int i11 = 0;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = c0553dB.f11763a;
            if (i11 < iArr.length) {
                int F4 = c0553dB.F(i11);
                int E5 = E(F4);
                int i15 = iArr[i11];
                int i16 = iArr[i11 + 2];
                int i17 = i16 & i10;
                if (E5 <= 17) {
                    if (i17 != i12) {
                        if (i17 == i10) {
                            i13 = 0;
                        } else {
                            i13 = unsafe.getInt(ja2, i17);
                        }
                        i12 = i17;
                    }
                    i6 = 1 << (i16 >>> 20);
                } else {
                    i6 = 0;
                }
                int i18 = F4 & i10;
                if (E5 >= EA.f7882l.f7886k) {
                    EA.f7883m.getClass();
                }
                long j6 = i18;
                switch (E5) {
                    case 0:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            i14 = Up.e(i15 << 3, 8, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 1:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            i14 = Up.e(i15 << 3, 4, i14);
                        }
                        ja2 = ja;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 2:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            long j7 = unsafe.getLong(ja2, j6);
                            Z5 = AA.Z(i15 << 3);
                            a02 = AA.a0(j7);
                            i7 = a02 + Z5;
                            i14 += i7;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        } else {
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                    case 3:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            long j8 = unsafe.getLong(ja2, j6);
                            Z5 = AA.Z(i15 << 3);
                            a02 = AA.a0(j8);
                            i7 = a02 + Z5;
                            i14 += i7;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        } else {
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                    case 4:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            long j9 = unsafe.getInt(ja2, j6);
                            Z5 = AA.Z(i15 << 3);
                            a02 = AA.a0(j9);
                            i7 = a02 + Z5;
                            i14 += i7;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        } else {
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                    case 5:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            i14 = Up.e(i15 << 3, 8, i14);
                        }
                        ja2 = ja;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 6:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            i14 = Up.e(i15 << 3, 4, i14);
                        }
                        ja2 = ja;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 7:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            i14 = Up.e(i15 << 3, 1, i14);
                        }
                        ja2 = ja;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 8:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            int i19 = i15 << 3;
                            Object object = unsafe.getObject(ja2, j6);
                            if (object instanceof AbstractC1296uA) {
                                int Z11 = AA.Z(i19);
                                int h6 = ((AbstractC1296uA) object).h();
                                i14 = Up.f(h6, h6, Z11, i14);
                            } else {
                                Z5 = AA.Z(i19);
                                a02 = AA.Y((String) object);
                                i7 = a02 + Z5;
                                i14 += i7;
                            }
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 9:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            Object object2 = unsafe.getObject(ja2, j6);
                            InterfaceC1122qB I5 = c0553dB.I(i11);
                            C1110q c1110q = AbstractC1165rB.f13937a;
                            int Z12 = AA.Z(i15 << 3);
                            int a7 = ((AbstractC0901lA) object2).a(I5);
                            i14 = Up.f(a7, a7, Z12, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 10:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            AbstractC1296uA abstractC1296uA = (AbstractC1296uA) unsafe.getObject(ja2, j6);
                            int Z13 = AA.Z(i15 << 3);
                            int h7 = abstractC1296uA.h();
                            i14 = Up.f(h7, h7, Z13, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 11:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            i14 = Up.e(unsafe.getInt(ja2, j6), AA.Z(i15 << 3), i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 12:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            long j10 = unsafe.getInt(ja2, j6);
                            Z5 = AA.Z(i15 << 3);
                            a02 = AA.a0(j10);
                            i7 = a02 + Z5;
                            i14 += i7;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        } else {
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                    case 13:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            i14 = Up.e(i15 << 3, 4, i14);
                        }
                        ja2 = ja;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 14:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            i14 = Up.e(i15 << 3, 8, i14);
                        }
                        ja2 = ja;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 15:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            int i20 = unsafe.getInt(ja2, j6);
                            i14 = Up.e((i20 >> 31) ^ (i20 + i20), AA.Z(i15 << 3), i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 16:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            long j11 = unsafe.getLong(ja2, j6);
                            Z5 = AA.Z(i15 << 3);
                            a02 = AA.a0((j11 >> 63) ^ (j11 + j11));
                            i7 = a02 + Z5;
                            i14 += i7;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        } else {
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                    case 17:
                        if (c0553dB.x(ja2, i11, i12, i13, i6)) {
                            AbstractC0901lA abstractC0901lA = (AbstractC0901lA) unsafe.getObject(ja2, j6);
                            InterfaceC1122qB I6 = c0553dB.I(i11);
                            int Z14 = AA.Z(i15 << 3);
                            i8 = Z14 + Z14;
                            a6 = abstractC0901lA.a(I6);
                            i7 = a6 + i8;
                            i14 += i7;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        } else {
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                    case 18:
                        i7 = AbstractC1165rB.k(i15, (List) unsafe.getObject(ja2, j6));
                        i14 += i7;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 19:
                        i7 = AbstractC1165rB.j(i15, (List) unsafe.getObject(ja2, j6));
                        i14 += i7;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 20:
                        List list = (List) unsafe.getObject(ja2, j6);
                        C1110q c1110q2 = AbstractC1165rB.f13937a;
                        if (list.size() != 0) {
                            Z6 = (AA.Z(i15 << 3) * list.size()) + AbstractC1165rB.m(list);
                            i14 += Z6;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                        Z6 = 0;
                        i14 += Z6;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case C0898l7.zzm /* 21 */:
                        List list2 = (List) unsafe.getObject(ja2, j6);
                        C1110q c1110q3 = AbstractC1165rB.f13937a;
                        size = list2.size();
                        if (size != 0) {
                            q5 = AbstractC1165rB.q(list2);
                            Z7 = AA.Z(i15 << 3);
                            Z8 = (Z7 * size) + q5;
                            i14 += Z8;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                        Z8 = 0;
                        i14 += Z8;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 22:
                        List list3 = (List) unsafe.getObject(ja2, j6);
                        C1110q c1110q4 = AbstractC1165rB.f13937a;
                        size = list3.size();
                        if (size != 0) {
                            q5 = AbstractC1165rB.l(list3);
                            Z7 = AA.Z(i15 << 3);
                            Z8 = (Z7 * size) + q5;
                            i14 += Z8;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                        Z8 = 0;
                        i14 += Z8;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 23:
                        i7 = AbstractC1165rB.k(i15, (List) unsafe.getObject(ja2, j6));
                        i14 += i7;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 24:
                        i7 = AbstractC1165rB.j(i15, (List) unsafe.getObject(ja2, j6));
                        i14 += i7;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 25:
                        List list4 = (List) unsafe.getObject(ja2, j6);
                        C1110q c1110q5 = AbstractC1165rB.f13937a;
                        int size2 = list4.size();
                        if (size2 != 0) {
                            Z6 = (AA.Z(i15 << 3) + 1) * size2;
                            i14 += Z6;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                        Z6 = 0;
                        i14 += Z6;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 26:
                        List list5 = (List) unsafe.getObject(ja2, j6);
                        C1110q c1110q6 = AbstractC1165rB.f13937a;
                        int size3 = list5.size();
                        if (size3 != 0) {
                            Z8 = AA.Z(i15 << 3) * size3;
                            if (list5 instanceof WA) {
                                WA wa = (WA) list5;
                                for (int i21 = 0; i21 < size3; i21++) {
                                    Object f6 = wa.f();
                                    if (f6 instanceof AbstractC1296uA) {
                                        int h8 = ((AbstractC1296uA) f6).h();
                                        Z8 = Up.e(h8, h8, Z8);
                                    } else {
                                        Z8 = AA.Y((String) f6) + Z8;
                                    }
                                }
                            } else {
                                for (int i22 = 0; i22 < size3; i22++) {
                                    Object obj = list5.get(i22);
                                    if (obj instanceof AbstractC1296uA) {
                                        int h9 = ((AbstractC1296uA) obj).h();
                                        Z8 = Up.e(h9, h9, Z8);
                                    } else {
                                        Z8 = AA.Y((String) obj) + Z8;
                                    }
                                }
                            }
                            i14 += Z8;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                        Z8 = 0;
                        i14 += Z8;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 27:
                        List list6 = (List) unsafe.getObject(ja2, j6);
                        InterfaceC1122qB I7 = c0553dB.I(i11);
                        C1110q c1110q7 = AbstractC1165rB.f13937a;
                        int size4 = list6.size();
                        if (size4 == 0) {
                            Z9 = 0;
                        } else {
                            Z9 = AA.Z(i15 << 3) * size4;
                            for (int i23 = 0; i23 < size4; i23++) {
                                int a8 = ((AbstractC0901lA) list6.get(i23)).a(I7);
                                Z9 = Up.e(a8, a8, Z9);
                            }
                        }
                        i14 += Z9;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 28:
                        List list7 = (List) unsafe.getObject(ja2, j6);
                        C1110q c1110q8 = AbstractC1165rB.f13937a;
                        int size5 = list7.size();
                        if (size5 != 0) {
                            Z8 = AA.Z(i15 << 3) * size5;
                            for (int i24 = 0; i24 < list7.size(); i24++) {
                                int h10 = ((AbstractC1296uA) list7.get(i24)).h();
                                Z8 = Up.e(h10, h10, Z8);
                            }
                            i14 += Z8;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                        Z8 = 0;
                        i14 += Z8;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 29:
                        List list8 = (List) unsafe.getObject(ja2, j6);
                        C1110q c1110q9 = AbstractC1165rB.f13937a;
                        size = list8.size();
                        if (size != 0) {
                            q5 = AbstractC1165rB.p(list8);
                            Z7 = AA.Z(i15 << 3);
                            Z8 = (Z7 * size) + q5;
                            i14 += Z8;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                        Z8 = 0;
                        i14 += Z8;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 30:
                        List list9 = (List) unsafe.getObject(ja2, j6);
                        C1110q c1110q10 = AbstractC1165rB.f13937a;
                        size = list9.size();
                        if (size != 0) {
                            q5 = AbstractC1165rB.i(list9);
                            Z7 = AA.Z(i15 << 3);
                            Z8 = (Z7 * size) + q5;
                            i14 += Z8;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                        Z8 = 0;
                        i14 += Z8;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 31:
                        i7 = AbstractC1165rB.j(i15, (List) unsafe.getObject(ja2, j6));
                        i14 += i7;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 32:
                        i7 = AbstractC1165rB.k(i15, (List) unsafe.getObject(ja2, j6));
                        i14 += i7;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 33:
                        List list10 = (List) unsafe.getObject(ja2, j6);
                        C1110q c1110q11 = AbstractC1165rB.f13937a;
                        size = list10.size();
                        if (size != 0) {
                            q5 = AbstractC1165rB.n(list10);
                            Z7 = AA.Z(i15 << 3);
                            Z8 = (Z7 * size) + q5;
                            i14 += Z8;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                        Z8 = 0;
                        i14 += Z8;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 34:
                        List list11 = (List) unsafe.getObject(ja2, j6);
                        C1110q c1110q12 = AbstractC1165rB.f13937a;
                        size = list11.size();
                        if (size != 0) {
                            q5 = AbstractC1165rB.o(list11);
                            Z7 = AA.Z(i15 << 3);
                            Z8 = (Z7 * size) + q5;
                            i14 += Z8;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                        Z8 = 0;
                        i14 += Z8;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 35:
                        List list12 = (List) unsafe.getObject(ja2, j6);
                        C1110q c1110q13 = AbstractC1165rB.f13937a;
                        int size6 = list12.size() * 8;
                        if (size6 > 0) {
                            i14 = Up.f(size6, AA.Z(i15 << 3), size6, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 36:
                        List list13 = (List) unsafe.getObject(ja2, j6);
                        C1110q c1110q14 = AbstractC1165rB.f13937a;
                        int size7 = list13.size() * 4;
                        if (size7 > 0) {
                            i14 = Up.f(size7, AA.Z(i15 << 3), size7, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 37:
                        int m5 = AbstractC1165rB.m((List) unsafe.getObject(ja2, j6));
                        if (m5 > 0) {
                            i14 = Up.f(m5, AA.Z(i15 << 3), m5, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 38:
                        int q6 = AbstractC1165rB.q((List) unsafe.getObject(ja2, j6));
                        if (q6 > 0) {
                            i14 = Up.f(q6, AA.Z(i15 << 3), q6, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 39:
                        int l2 = AbstractC1165rB.l((List) unsafe.getObject(ja2, j6));
                        if (l2 > 0) {
                            i14 = Up.f(l2, AA.Z(i15 << 3), l2, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 40:
                        List list14 = (List) unsafe.getObject(ja2, j6);
                        C1110q c1110q15 = AbstractC1165rB.f13937a;
                        int size8 = list14.size() * 8;
                        if (size8 > 0) {
                            i14 = Up.f(size8, AA.Z(i15 << 3), size8, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 41:
                        List list15 = (List) unsafe.getObject(ja2, j6);
                        C1110q c1110q16 = AbstractC1165rB.f13937a;
                        int size9 = list15.size() * 4;
                        if (size9 > 0) {
                            i14 = Up.f(size9, AA.Z(i15 << 3), size9, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 42:
                        List list16 = (List) unsafe.getObject(ja2, j6);
                        C1110q c1110q17 = AbstractC1165rB.f13937a;
                        int size10 = list16.size();
                        if (size10 > 0) {
                            i14 = Up.f(size10, AA.Z(i15 << 3), size10, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 43:
                        int p5 = AbstractC1165rB.p((List) unsafe.getObject(ja2, j6));
                        if (p5 > 0) {
                            i14 = Up.f(p5, AA.Z(i15 << 3), p5, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 44:
                        int i25 = AbstractC1165rB.i((List) unsafe.getObject(ja2, j6));
                        if (i25 > 0) {
                            i14 = Up.f(i25, AA.Z(i15 << 3), i25, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 45:
                        List list17 = (List) unsafe.getObject(ja2, j6);
                        C1110q c1110q18 = AbstractC1165rB.f13937a;
                        int size11 = list17.size() * 4;
                        if (size11 > 0) {
                            i14 = Up.f(size11, AA.Z(i15 << 3), size11, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 46:
                        List list18 = (List) unsafe.getObject(ja2, j6);
                        C1110q c1110q19 = AbstractC1165rB.f13937a;
                        int size12 = list18.size() * 8;
                        if (size12 > 0) {
                            i14 = Up.f(size12, AA.Z(i15 << 3), size12, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 47:
                        int n2 = AbstractC1165rB.n((List) unsafe.getObject(ja2, j6));
                        if (n2 > 0) {
                            i14 = Up.f(n2, AA.Z(i15 << 3), n2, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 48:
                        int o5 = AbstractC1165rB.o((List) unsafe.getObject(ja2, j6));
                        if (o5 > 0) {
                            i14 = Up.f(o5, AA.Z(i15 << 3), o5, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 49:
                        List list19 = (List) unsafe.getObject(ja2, j6);
                        InterfaceC1122qB I8 = c0553dB.I(i11);
                        C1110q c1110q20 = AbstractC1165rB.f13937a;
                        int size13 = list19.size();
                        if (size13 == 0) {
                            i9 = 0;
                        } else {
                            i9 = 0;
                            for (int i26 = 0; i26 < size13; i26++) {
                                AbstractC0901lA abstractC0901lA2 = (AbstractC0901lA) list19.get(i26);
                                int Z15 = AA.Z(i15 << 3);
                                i9 += abstractC0901lA2.a(I8) + Z15 + Z15;
                            }
                        }
                        i14 += i9;
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 50:
                        ZA za = (ZA) unsafe.getObject(ja2, j6);
                        if (c0553dB.K(i11) == null) {
                            if (za.isEmpty()) {
                                continue;
                            } else {
                                Iterator it = za.entrySet().iterator();
                                if (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    entry.getKey();
                                    entry.getValue();
                                    throw null;
                                }
                            }
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        } else {
                            throw new ClassCastException();
                        }
                    case 51:
                        if (c0553dB.z(i15, i11, ja2)) {
                            i14 = Up.e(i15 << 3, 8, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 52:
                        if (c0553dB.z(i15, i11, ja2)) {
                            i14 = Up.e(i15 << 3, 4, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 53:
                        if (c0553dB.z(i15, i11, ja2)) {
                            long G4 = G(j6, ja2);
                            Z10 = AA.Z(i15 << 3);
                            a03 = AA.a0(G4);
                            i14 += a03 + Z10;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        } else {
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                    case 54:
                        if (c0553dB.z(i15, i11, ja2)) {
                            long G5 = G(j6, ja2);
                            Z10 = AA.Z(i15 << 3);
                            a03 = AA.a0(G5);
                            i14 += a03 + Z10;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        } else {
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                    case 55:
                        if (c0553dB.z(i15, i11, ja2)) {
                            long C2 = C(j6, ja2);
                            Z10 = AA.Z(i15 << 3);
                            a03 = AA.a0(C2);
                            i14 += a03 + Z10;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        } else {
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                    case 56:
                        if (c0553dB.z(i15, i11, ja2)) {
                            i14 = Up.e(i15 << 3, 8, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 57:
                        if (c0553dB.z(i15, i11, ja2)) {
                            i14 = Up.e(i15 << 3, 4, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 58:
                        if (c0553dB.z(i15, i11, ja2)) {
                            i14 = Up.e(i15 << 3, 1, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 59:
                        if (c0553dB.z(i15, i11, ja2)) {
                            int i27 = i15 << 3;
                            Object object3 = unsafe.getObject(ja2, j6);
                            if (object3 instanceof AbstractC1296uA) {
                                int Z16 = AA.Z(i27);
                                int h11 = ((AbstractC1296uA) object3).h();
                                i14 = Up.f(h11, h11, Z16, i14);
                            } else {
                                Z10 = AA.Z(i27);
                                a03 = AA.Y((String) object3);
                                i14 += a03 + Z10;
                            }
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 60:
                        if (c0553dB.z(i15, i11, ja2)) {
                            Object object4 = unsafe.getObject(ja2, j6);
                            InterfaceC1122qB I9 = c0553dB.I(i11);
                            C1110q c1110q21 = AbstractC1165rB.f13937a;
                            int Z17 = AA.Z(i15 << 3);
                            int a9 = ((AbstractC0901lA) object4).a(I9);
                            i14 = Up.f(a9, a9, Z17, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 61:
                        if (c0553dB.z(i15, i11, ja2)) {
                            AbstractC1296uA abstractC1296uA2 = (AbstractC1296uA) unsafe.getObject(ja2, j6);
                            int Z18 = AA.Z(i15 << 3);
                            int h12 = abstractC1296uA2.h();
                            i14 = Up.f(h12, h12, Z18, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 62:
                        if (c0553dB.z(i15, i11, ja2)) {
                            i14 = Up.e(C(j6, ja2), AA.Z(i15 << 3), i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 63:
                        if (c0553dB.z(i15, i11, ja2)) {
                            long C5 = C(j6, ja2);
                            Z10 = AA.Z(i15 << 3);
                            a03 = AA.a0(C5);
                            i14 += a03 + Z10;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        } else {
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                    case 64:
                        if (c0553dB.z(i15, i11, ja2)) {
                            i14 = Up.e(i15 << 3, 4, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 65:
                        if (c0553dB.z(i15, i11, ja2)) {
                            i14 = Up.e(i15 << 3, 8, i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 66:
                        if (c0553dB.z(i15, i11, ja2)) {
                            int C6 = C(j6, ja2);
                            i14 = Up.e((C6 >> 31) ^ (C6 + C6), AA.Z(i15 << 3), i14);
                        }
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                    case 67:
                        if (c0553dB.z(i15, i11, ja2)) {
                            long G6 = G(j6, ja2);
                            Z10 = AA.Z(i15 << 3);
                            a03 = AA.a0((G6 >> 63) ^ (G6 + G6));
                            i14 += a03 + Z10;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        } else {
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                    case 68:
                        if (c0553dB.z(i15, i11, ja2)) {
                            AbstractC0901lA abstractC0901lA3 = (AbstractC0901lA) unsafe.getObject(ja2, j6);
                            InterfaceC1122qB I10 = c0553dB.I(i11);
                            int Z19 = AA.Z(i15 << 3);
                            i8 = Z19 + Z19;
                            a6 = abstractC0901lA3.a(I10);
                            i7 = a6 + i8;
                            i14 += i7;
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        } else {
                            i11 += 3;
                            i10 = 1048575;
                            c0553dB = this;
                        }
                    default:
                        i11 += 3;
                        i10 = 1048575;
                        c0553dB = this;
                }
            } else {
                return ja2.zzt.a() + i14;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0042. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r7v25 */
    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final void h(Object obj, Cl cl) {
        int i6;
        C0553dB c0553dB = this;
        ?? r7 = 1;
        Unsafe unsafe = f11762l;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 1048575;
        int i10 = 0;
        while (true) {
            int[] iArr = c0553dB.f11763a;
            if (i8 < iArr.length) {
                int F4 = c0553dB.F(i8);
                int E5 = E(F4);
                int i11 = iArr[i8];
                if (E5 <= 17) {
                    int i12 = iArr[i8 + 2];
                    int i13 = i12 & i7;
                    if (i13 != i9) {
                        if (i13 == i7) {
                            i10 = 0;
                        } else {
                            i10 = unsafe.getInt(obj, i13);
                        }
                        i9 = i13;
                    }
                    i6 = r7 << (i12 >>> 20);
                } else {
                    i6 = 0;
                }
                long j6 = F4 & i7;
                switch (E5) {
                    case 0:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            ((AA) cl.f7545l).h0(i11, Double.doubleToRawLongBits(AbstractC1473yB.f15519c.U0(j6, obj)));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 1:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            ((AA) cl.f7545l).f0(i11, Float.floatToRawIntBits(AbstractC1473yB.f15519c.V0(j6, obj)));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 2:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            ((AA) cl.f7545l).q0(i11, unsafe.getLong(obj, j6));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 3:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            ((AA) cl.f7545l).q0(i11, unsafe.getLong(obj, j6));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 4:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            ((AA) cl.f7545l).j0(i11, unsafe.getInt(obj, j6));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 5:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            ((AA) cl.f7545l).h0(i11, unsafe.getLong(obj, j6));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 6:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            ((AA) cl.f7545l).f0(i11, unsafe.getInt(obj, j6));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 7:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            ((AA) cl.f7545l).d0(i11, AbstractC1473yB.f15519c.c1(j6, obj));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 8:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            Object object = unsafe.getObject(obj, j6);
                            if (object instanceof String) {
                                ((AA) cl.f7545l).m0(i11, (String) object);
                            } else {
                                ((AA) cl.f7545l).e0(i11, (AbstractC1296uA) object);
                            }
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 9:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            Object object2 = unsafe.getObject(obj, j6);
                            InterfaceC1122qB I5 = c0553dB.I(i8);
                            cl.getClass();
                            ((AA) cl.f7545l).l0(i11, (AbstractC0901lA) object2, I5);
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 10:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            ((AA) cl.f7545l).e0(i11, (AbstractC1296uA) unsafe.getObject(obj, j6));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 11:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            ((AA) cl.f7545l).o0(i11, unsafe.getInt(obj, j6));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 12:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            ((AA) cl.f7545l).j0(i11, unsafe.getInt(obj, j6));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 13:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            ((AA) cl.f7545l).f0(i11, unsafe.getInt(obj, j6));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 14:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            ((AA) cl.f7545l).h0(i11, unsafe.getLong(obj, j6));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 15:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            int i14 = unsafe.getInt(obj, j6);
                            ((AA) cl.f7545l).o0(i11, (i14 >> 31) ^ (i14 + i14));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 16:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            long j7 = unsafe.getLong(obj, j6);
                            ((AA) cl.f7545l).q0(i11, (j7 + j7) ^ (j7 >> 63));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 17:
                        if (c0553dB.x(obj, i8, i9, i10, i6)) {
                            cl.x(i11, unsafe.getObject(obj, j6), c0553dB.I(i8));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 18:
                        AbstractC1165rB.u(iArr[i8], (List) unsafe.getObject(obj, j6), cl, false);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 19:
                        AbstractC1165rB.y(iArr[i8], (List) unsafe.getObject(obj, j6), cl, false);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 20:
                        AbstractC1165rB.a(iArr[i8], (List) unsafe.getObject(obj, j6), cl, false);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case C0898l7.zzm /* 21 */:
                        AbstractC1165rB.g(iArr[i8], (List) unsafe.getObject(obj, j6), cl, false);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 22:
                        AbstractC1165rB.z(iArr[i8], (List) unsafe.getObject(obj, j6), cl, false);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 23:
                        AbstractC1165rB.x(iArr[i8], (List) unsafe.getObject(obj, j6), cl, false);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 24:
                        AbstractC1165rB.w(iArr[i8], (List) unsafe.getObject(obj, j6), cl, false);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 25:
                        AbstractC1165rB.t(iArr[i8], (List) unsafe.getObject(obj, j6), cl, false);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 26:
                        int i15 = iArr[i8];
                        List list = (List) unsafe.getObject(obj, j6);
                        C1110q c1110q = AbstractC1165rB.f13937a;
                        if (list != null && !list.isEmpty()) {
                            cl.getClass();
                            boolean z5 = list instanceof WA;
                            AA aa = (AA) cl.f7545l;
                            if (z5) {
                                WA wa = (WA) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object f6 = wa.f();
                                    if (f6 instanceof String) {
                                        aa.m0(i15, (String) f6);
                                    } else {
                                        aa.e0(i15, (AbstractC1296uA) f6);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    aa.m0(i15, (String) list.get(i17));
                                }
                                i8 += 3;
                                r7 = 1;
                                i7 = 1048575;
                                c0553dB = this;
                            }
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                        break;
                    case 27:
                        int i18 = iArr[i8];
                        List list2 = (List) unsafe.getObject(obj, j6);
                        InterfaceC1122qB I6 = c0553dB.I(i8);
                        C1110q c1110q2 = AbstractC1165rB.f13937a;
                        if (list2 != null && !list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19 += r7) {
                                Object obj2 = list2.get(i19);
                                cl.getClass();
                                ((AA) cl.f7545l).l0(i18, (AbstractC0901lA) obj2, I6);
                            }
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                        break;
                    case 28:
                        int i20 = iArr[i8];
                        List list3 = (List) unsafe.getObject(obj, j6);
                        C1110q c1110q3 = AbstractC1165rB.f13937a;
                        if (list3 != null && !list3.isEmpty()) {
                            cl.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21 += r7) {
                                ((AA) cl.f7545l).e0(i20, (AbstractC1296uA) list3.get(i21));
                            }
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                        break;
                    case 29:
                        AbstractC1165rB.f(iArr[i8], (List) unsafe.getObject(obj, j6), cl, false);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 30:
                        AbstractC1165rB.v(iArr[i8], (List) unsafe.getObject(obj, j6), cl, false);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 31:
                        AbstractC1165rB.b(iArr[i8], (List) unsafe.getObject(obj, j6), cl, false);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 32:
                        AbstractC1165rB.c(iArr[i8], (List) unsafe.getObject(obj, j6), cl, false);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 33:
                        AbstractC1165rB.d(iArr[i8], (List) unsafe.getObject(obj, j6), cl, false);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 34:
                        AbstractC1165rB.e(iArr[i8], (List) unsafe.getObject(obj, j6), cl, false);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 35:
                        AbstractC1165rB.u(iArr[i8], (List) unsafe.getObject(obj, j6), cl, r7);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 36:
                        AbstractC1165rB.y(iArr[i8], (List) unsafe.getObject(obj, j6), cl, r7);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 37:
                        AbstractC1165rB.a(iArr[i8], (List) unsafe.getObject(obj, j6), cl, r7);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 38:
                        AbstractC1165rB.g(iArr[i8], (List) unsafe.getObject(obj, j6), cl, r7);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 39:
                        AbstractC1165rB.z(iArr[i8], (List) unsafe.getObject(obj, j6), cl, r7);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 40:
                        AbstractC1165rB.x(iArr[i8], (List) unsafe.getObject(obj, j6), cl, r7);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 41:
                        AbstractC1165rB.w(iArr[i8], (List) unsafe.getObject(obj, j6), cl, r7);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 42:
                        AbstractC1165rB.t(iArr[i8], (List) unsafe.getObject(obj, j6), cl, r7);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 43:
                        AbstractC1165rB.f(iArr[i8], (List) unsafe.getObject(obj, j6), cl, r7);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 44:
                        AbstractC1165rB.v(iArr[i8], (List) unsafe.getObject(obj, j6), cl, r7);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 45:
                        AbstractC1165rB.b(iArr[i8], (List) unsafe.getObject(obj, j6), cl, r7);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 46:
                        AbstractC1165rB.c(iArr[i8], (List) unsafe.getObject(obj, j6), cl, r7);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 47:
                        AbstractC1165rB.d(iArr[i8], (List) unsafe.getObject(obj, j6), cl, r7);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 48:
                        AbstractC1165rB.e(iArr[i8], (List) unsafe.getObject(obj, j6), cl, r7);
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 49:
                        int i22 = iArr[i8];
                        List list4 = (List) unsafe.getObject(obj, j6);
                        InterfaceC1122qB I7 = c0553dB.I(i8);
                        C1110q c1110q4 = AbstractC1165rB.f13937a;
                        if (list4 != null && !list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23 += r7) {
                                cl.x(i22, list4.get(i23), I7);
                            }
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                        break;
                    case 50:
                        if (unsafe.getObject(obj, j6) != null) {
                            c0553dB.K(i8).getClass();
                            throw new ClassCastException();
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 51:
                        if (c0553dB.z(i11, i8, obj)) {
                            ((AA) cl.f7545l).h0(i11, Double.doubleToRawLongBits(((Double) AbstractC1473yB.i(j6, obj)).doubleValue()));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 52:
                        if (c0553dB.z(i11, i8, obj)) {
                            ((AA) cl.f7545l).f0(i11, Float.floatToRawIntBits(((Float) AbstractC1473yB.i(j6, obj)).floatValue()));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 53:
                        if (c0553dB.z(i11, i8, obj)) {
                            ((AA) cl.f7545l).q0(i11, G(j6, obj));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 54:
                        if (c0553dB.z(i11, i8, obj)) {
                            ((AA) cl.f7545l).q0(i11, G(j6, obj));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 55:
                        if (c0553dB.z(i11, i8, obj)) {
                            ((AA) cl.f7545l).j0(i11, C(j6, obj));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 56:
                        if (c0553dB.z(i11, i8, obj)) {
                            ((AA) cl.f7545l).h0(i11, G(j6, obj));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 57:
                        if (c0553dB.z(i11, i8, obj)) {
                            ((AA) cl.f7545l).f0(i11, C(j6, obj));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 58:
                        if (c0553dB.z(i11, i8, obj)) {
                            ((AA) cl.f7545l).d0(i11, ((Boolean) AbstractC1473yB.i(j6, obj)).booleanValue());
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 59:
                        if (c0553dB.z(i11, i8, obj)) {
                            Object object3 = unsafe.getObject(obj, j6);
                            if (object3 instanceof String) {
                                ((AA) cl.f7545l).m0(i11, (String) object3);
                            } else {
                                ((AA) cl.f7545l).e0(i11, (AbstractC1296uA) object3);
                            }
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 60:
                        if (c0553dB.z(i11, i8, obj)) {
                            Object object4 = unsafe.getObject(obj, j6);
                            InterfaceC1122qB I8 = c0553dB.I(i8);
                            cl.getClass();
                            ((AA) cl.f7545l).l0(i11, (AbstractC0901lA) object4, I8);
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 61:
                        if (c0553dB.z(i11, i8, obj)) {
                            ((AA) cl.f7545l).e0(i11, (AbstractC1296uA) unsafe.getObject(obj, j6));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 62:
                        if (c0553dB.z(i11, i8, obj)) {
                            ((AA) cl.f7545l).o0(i11, C(j6, obj));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 63:
                        if (c0553dB.z(i11, i8, obj)) {
                            ((AA) cl.f7545l).j0(i11, C(j6, obj));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 64:
                        if (c0553dB.z(i11, i8, obj)) {
                            ((AA) cl.f7545l).f0(i11, C(j6, obj));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 65:
                        if (c0553dB.z(i11, i8, obj)) {
                            ((AA) cl.f7545l).h0(i11, G(j6, obj));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 66:
                        if (c0553dB.z(i11, i8, obj)) {
                            int C2 = C(j6, obj);
                            ((AA) cl.f7545l).o0(i11, (C2 >> 31) ^ (C2 + C2));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 67:
                        if (c0553dB.z(i11, i8, obj)) {
                            long G4 = G(j6, obj);
                            ((AA) cl.f7545l).q0(i11, (G4 + G4) ^ (G4 >> 63));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    case 68:
                        if (c0553dB.z(i11, i8, obj)) {
                            cl.x(i11, unsafe.getObject(obj, j6), c0553dB.I(i8));
                        }
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                    default:
                        i8 += 3;
                        r7 = 1;
                        i7 = 1048575;
                        c0553dB = this;
                }
            } else {
                ((JA) obj).zzt.d(cl);
                return;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    public final boolean i(Object obj) {
        int i6;
        int i7;
        int i8;
        int i9 = 1048575;
        int i10 = 0;
        int i11 = 0;
        while (i11 < this.f11768h) {
            int i12 = this.g[i11];
            int[] iArr = this.f11763a;
            int i13 = iArr[i12];
            int F4 = F(i12);
            int i14 = iArr[i12 + 2];
            int i15 = i14 & 1048575;
            int i16 = 1 << (i14 >>> 20);
            if (i15 != i9) {
                if (i15 != 1048575) {
                    i10 = f11762l.getInt(obj, i15);
                }
                i7 = i12;
                i8 = i10;
                i6 = i15;
            } else {
                int i17 = i10;
                i6 = i9;
                i7 = i12;
                i8 = i17;
            }
            if ((268435456 & F4) == 0 || x(obj, i7, i6, i8, i16)) {
                int E5 = E(F4);
                if (E5 != 9 && E5 != 17) {
                    if (E5 != 27) {
                        if (E5 != 60 && E5 != 68) {
                            if (E5 != 49) {
                                if (E5 == 50 && !((ZA) AbstractC1473yB.i(F4 & 1048575, obj)).isEmpty()) {
                                    K(i7).getClass();
                                    throw new ClassCastException();
                                }
                            }
                        } else if (z(i13, i7, obj) && !I(i7).i(AbstractC1473yB.i(F4 & 1048575, obj))) {
                        }
                        i11++;
                        i9 = i6;
                        i10 = i8;
                    }
                    List list = (List) AbstractC1473yB.i(F4 & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC1122qB I5 = I(i7);
                        for (int i18 = 0; i18 < list.size(); i18++) {
                            if (I5.i(list.get(i18))) {
                            }
                        }
                    }
                    i11++;
                    i9 = i6;
                    i10 = i8;
                } else {
                    if (x(obj, i7, i6, i8, i16) && !I(i7).i(AbstractC1473yB.i(F4 & 1048575, obj))) {
                    }
                    i11++;
                    i9 = i6;
                    i10 = i8;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0015. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01c7 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.InterfaceC1122qB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(JA ja, JA ja2) {
        boolean h6;
        int i6 = 0;
        while (true) {
            int[] iArr = this.f11763a;
            if (i6 < iArr.length) {
                int F4 = F(i6);
                long j6 = F4 & 1048575;
                switch (E(F4)) {
                    case 0:
                        if (!v(ja, ja2, i6)) {
                            break;
                        } else {
                            AbstractC1429xB abstractC1429xB = AbstractC1473yB.f15519c;
                            if (Double.doubleToLongBits(abstractC1429xB.U0(j6, ja)) != Double.doubleToLongBits(abstractC1429xB.U0(j6, ja2))) {
                                break;
                            } else {
                                i6 += 3;
                            }
                        }
                    case 1:
                        if (!v(ja, ja2, i6)) {
                            break;
                        } else {
                            AbstractC1429xB abstractC1429xB2 = AbstractC1473yB.f15519c;
                            if (Float.floatToIntBits(abstractC1429xB2.V0(j6, ja)) != Float.floatToIntBits(abstractC1429xB2.V0(j6, ja2))) {
                                break;
                            } else {
                                i6 += 3;
                            }
                        }
                    case 2:
                        if (v(ja, ja2, i6) && AbstractC1473yB.g(j6, ja) == AbstractC1473yB.g(j6, ja2)) {
                            i6 += 3;
                        }
                        break;
                    case 3:
                        if (v(ja, ja2, i6) && AbstractC1473yB.g(j6, ja) == AbstractC1473yB.g(j6, ja2)) {
                            i6 += 3;
                        }
                        break;
                    case 4:
                        if (v(ja, ja2, i6) && AbstractC1473yB.e(j6, ja) == AbstractC1473yB.e(j6, ja2)) {
                            i6 += 3;
                        }
                        break;
                    case 5:
                        if (v(ja, ja2, i6) && AbstractC1473yB.g(j6, ja) == AbstractC1473yB.g(j6, ja2)) {
                            i6 += 3;
                        }
                        break;
                    case 6:
                        if (v(ja, ja2, i6) && AbstractC1473yB.e(j6, ja) == AbstractC1473yB.e(j6, ja2)) {
                            i6 += 3;
                        }
                        break;
                    case 7:
                        if (!v(ja, ja2, i6)) {
                            break;
                        } else {
                            AbstractC1429xB abstractC1429xB3 = AbstractC1473yB.f15519c;
                            if (abstractC1429xB3.c1(j6, ja) != abstractC1429xB3.c1(j6, ja2)) {
                                break;
                            } else {
                                i6 += 3;
                            }
                        }
                    case 8:
                        if (v(ja, ja2, i6) && AbstractC1165rB.h(AbstractC1473yB.i(j6, ja), AbstractC1473yB.i(j6, ja2))) {
                            i6 += 3;
                        }
                        break;
                    case 9:
                        if (v(ja, ja2, i6) && AbstractC1165rB.h(AbstractC1473yB.i(j6, ja), AbstractC1473yB.i(j6, ja2))) {
                            i6 += 3;
                        }
                        break;
                    case 10:
                        if (v(ja, ja2, i6) && AbstractC1165rB.h(AbstractC1473yB.i(j6, ja), AbstractC1473yB.i(j6, ja2))) {
                            i6 += 3;
                        }
                        break;
                    case 11:
                        if (v(ja, ja2, i6) && AbstractC1473yB.e(j6, ja) == AbstractC1473yB.e(j6, ja2)) {
                            i6 += 3;
                        }
                        break;
                    case 12:
                        if (v(ja, ja2, i6) && AbstractC1473yB.e(j6, ja) == AbstractC1473yB.e(j6, ja2)) {
                            i6 += 3;
                        }
                        break;
                    case 13:
                        if (v(ja, ja2, i6) && AbstractC1473yB.e(j6, ja) == AbstractC1473yB.e(j6, ja2)) {
                            i6 += 3;
                        }
                        break;
                    case 14:
                        if (v(ja, ja2, i6) && AbstractC1473yB.g(j6, ja) == AbstractC1473yB.g(j6, ja2)) {
                            i6 += 3;
                        }
                        break;
                    case 15:
                        if (v(ja, ja2, i6) && AbstractC1473yB.e(j6, ja) == AbstractC1473yB.e(j6, ja2)) {
                            i6 += 3;
                        }
                        break;
                    case 16:
                        if (v(ja, ja2, i6) && AbstractC1473yB.g(j6, ja) == AbstractC1473yB.g(j6, ja2)) {
                            i6 += 3;
                        }
                        break;
                    case 17:
                        if (v(ja, ja2, i6) && AbstractC1165rB.h(AbstractC1473yB.i(j6, ja), AbstractC1473yB.i(j6, ja2))) {
                            i6 += 3;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case C0898l7.zzm /* 21 */:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        h6 = AbstractC1165rB.h(AbstractC1473yB.i(j6, ja), AbstractC1473yB.i(j6, ja2));
                        if (h6) {
                            break;
                        } else {
                            i6 += 3;
                        }
                    case 50:
                        h6 = AbstractC1165rB.h(AbstractC1473yB.i(j6, ja), AbstractC1473yB.i(j6, ja2));
                        if (h6) {
                        }
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j7 = iArr[i6 + 2] & 1048575;
                        if (AbstractC1473yB.e(j7, ja) == AbstractC1473yB.e(j7, ja2) && AbstractC1165rB.h(AbstractC1473yB.i(j6, ja), AbstractC1473yB.i(j6, ja2))) {
                            i6 += 3;
                        }
                        break;
                    default:
                        i6 += 3;
                }
            } else if (ja.zzt.equals(ja2.zzt)) {
                return true;
            }
        }
        return false;
    }

    public final Object k(int i6, Object obj) {
        InterfaceC1122qB I5 = I(i6);
        int F4 = F(i6) & 1048575;
        if (!w(i6, obj)) {
            return I5.a();
        }
        Object object = f11762l.getObject(obj, F4);
        if (y(object)) {
            return object;
        }
        JA a6 = I5.a();
        if (object != null) {
            I5.f(a6, object);
        }
        return a6;
    }

    public final Object l(int i6, int i7, Object obj) {
        InterfaceC1122qB I5 = I(i7);
        if (!z(i6, i7, obj)) {
            return I5.a();
        }
        Object object = f11762l.getObject(obj, F(i7) & 1048575);
        if (y(object)) {
            return object;
        }
        JA a6 = I5.a();
        if (object != null) {
            I5.f(a6, object);
        }
        return a6;
    }

    public final void o(int i6, Object obj, Object obj2) {
        if (!w(i6, obj2)) {
            return;
        }
        int F4 = F(i6) & 1048575;
        Unsafe unsafe = f11762l;
        long j6 = F4;
        Object object = unsafe.getObject(obj2, j6);
        if (object != null) {
            InterfaceC1122qB I5 = I(i6);
            if (!w(i6, obj)) {
                if (!y(object)) {
                    unsafe.putObject(obj, j6, object);
                } else {
                    JA a6 = I5.a();
                    I5.f(a6, object);
                    unsafe.putObject(obj, j6, a6);
                }
                r(i6, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j6);
            if (!y(object2)) {
                JA a7 = I5.a();
                I5.f(a7, object2);
                unsafe.putObject(obj, j6, a7);
                object2 = a7;
            }
            I5.f(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.f11763a[i6] + " is present but null: " + obj2.toString());
    }

    public final void p(int i6, Object obj, Object obj2) {
        int[] iArr = this.f11763a;
        int i7 = iArr[i6];
        if (!z(i7, i6, obj2)) {
            return;
        }
        int F4 = F(i6) & 1048575;
        Unsafe unsafe = f11762l;
        long j6 = F4;
        Object object = unsafe.getObject(obj2, j6);
        if (object != null) {
            InterfaceC1122qB I5 = I(i6);
            if (!z(i7, i6, obj)) {
                if (!y(object)) {
                    unsafe.putObject(obj, j6, object);
                } else {
                    JA a6 = I5.a();
                    I5.f(a6, object);
                    unsafe.putObject(obj, j6, a6);
                }
                s(i7, i6, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j6);
            if (!y(object2)) {
                JA a7 = I5.a();
                I5.f(a7, object2);
                unsafe.putObject(obj, j6, a7);
                object2 = a7;
            }
            I5.f(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + iArr[i6] + " is present but null: " + obj2.toString());
    }

    public final void q(Object obj, int i6, Im im) {
        boolean z5;
        if ((536870912 & i6) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        long j6 = i6 & 1048575;
        if (z5) {
            im.s(2);
            AbstractC1473yB.n(obj, j6, ((AbstractC1370vx) im.f8765d).A());
        } else if (this.f11767f) {
            im.s(2);
            AbstractC1473yB.n(obj, j6, ((AbstractC1370vx) im.f8765d).z());
        } else {
            AbstractC1473yB.n(obj, j6, im.z());
        }
    }

    public final void r(int i6, Object obj) {
        int i7 = this.f11763a[i6 + 2];
        long j6 = 1048575 & i7;
        if (j6 == 1048575) {
            return;
        }
        AbstractC1473yB.l(j6, obj, (1 << (i7 >>> 20)) | AbstractC1473yB.e(j6, obj));
    }

    public final void s(int i6, int i7, Object obj) {
        AbstractC1473yB.l(this.f11763a[i7 + 2] & 1048575, obj, i6);
    }

    public final void t(int i6, Object obj, Object obj2) {
        f11762l.putObject(obj, F(i6) & 1048575, obj2);
        r(i6, obj);
    }

    public final void u(Object obj, int i6, Object obj2, int i7) {
        f11762l.putObject(obj, F(i7) & 1048575, obj2);
        s(i6, i7, obj);
    }

    public final boolean v(JA ja, JA ja2, int i6) {
        if (w(i6, ja) == w(i6, ja2)) {
            return true;
        }
        return false;
    }

    public final boolean w(int i6, Object obj) {
        int i7 = this.f11763a[i6 + 2];
        long j6 = i7 & 1048575;
        if (j6 == 1048575) {
            int F4 = F(i6);
            long j7 = F4 & 1048575;
            switch (E(F4)) {
                case 0:
                    if (Double.doubleToRawLongBits(AbstractC1473yB.f15519c.U0(j7, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(AbstractC1473yB.f15519c.V0(j7, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (AbstractC1473yB.g(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (AbstractC1473yB.g(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (AbstractC1473yB.e(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (AbstractC1473yB.g(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (AbstractC1473yB.e(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return AbstractC1473yB.f15519c.c1(j7, obj);
                case 8:
                    Object i8 = AbstractC1473yB.i(j7, obj);
                    if (i8 instanceof String) {
                        if (((String) i8).isEmpty()) {
                            return false;
                        }
                    } else if (i8 instanceof AbstractC1296uA) {
                        if (AbstractC1296uA.f14710l.equals(i8)) {
                            return false;
                        }
                    } else {
                        throw new IllegalArgumentException();
                    }
                    break;
                case 9:
                    if (AbstractC1473yB.i(j7, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (AbstractC1296uA.f14710l.equals(AbstractC1473yB.i(j7, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (AbstractC1473yB.e(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (AbstractC1473yB.e(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (AbstractC1473yB.e(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (AbstractC1473yB.g(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (AbstractC1473yB.e(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (AbstractC1473yB.g(j7, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (AbstractC1473yB.i(j7, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i7 >>> 20)) & AbstractC1473yB.e(j6, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean x(Object obj, int i6, int i7, int i8, int i9) {
        if (i7 == 1048575) {
            return w(i6, obj);
        }
        if ((i8 & i9) != 0) {
            return true;
        }
        return false;
    }

    public final boolean z(int i6, int i7, Object obj) {
        if (AbstractC1473yB.e(this.f11763a[i7 + 2] & 1048575, obj) == i6) {
            return true;
        }
        return false;
    }
}
