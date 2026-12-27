package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1330v0 extends AbstractC1429xB {

    /* renamed from: m, reason: collision with root package name */
    public long f14923m;

    /* renamed from: n, reason: collision with root package name */
    public long[] f14924n;

    /* renamed from: o, reason: collision with root package name */
    public long[] f14925o;

    public static Serializable i1(int i6, C0660fo c0660fo) {
        if (i6 != 0) {
            boolean z5 = true;
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 8) {
                            if (i6 != 10) {
                                if (i6 != 11) {
                                    return null;
                                }
                                Date date = new Date((long) Double.longBitsToDouble(c0660fo.B()));
                                c0660fo.j(2);
                                return date;
                            }
                            int x2 = c0660fo.x();
                            ArrayList arrayList = new ArrayList(x2);
                            for (int i7 = 0; i7 < x2; i7++) {
                                Serializable i12 = i1(c0660fo.u(), c0660fo);
                                if (i12 != null) {
                                    arrayList.add(i12);
                                }
                            }
                            return arrayList;
                        }
                        return k1(c0660fo);
                    }
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String j1 = j1(c0660fo);
                        int u4 = c0660fo.u();
                        if (u4 == 9) {
                            return hashMap;
                        }
                        Serializable i13 = i1(u4, c0660fo);
                        if (i13 != null) {
                            hashMap.put(j1, i13);
                        }
                    }
                } else {
                    return j1(c0660fo);
                }
            } else {
                if (c0660fo.u() != 1) {
                    z5 = false;
                }
                return Boolean.valueOf(z5);
            }
        } else {
            return Double.valueOf(Double.longBitsToDouble(c0660fo.B()));
        }
    }

    public static String j1(C0660fo c0660fo) {
        int y5 = c0660fo.y();
        int i6 = c0660fo.f12172b;
        c0660fo.j(y5);
        return new String(c0660fo.f12171a, i6, y5);
    }

    public static HashMap k1(C0660fo c0660fo) {
        int x2 = c0660fo.x();
        HashMap hashMap = new HashMap(x2);
        for (int i6 = 0; i6 < x2; i6++) {
            String j1 = j1(c0660fo);
            Serializable i12 = i1(c0660fo.u(), c0660fo);
            if (i12 != null) {
                hashMap.put(j1, i12);
            }
        }
        return hashMap;
    }
}
