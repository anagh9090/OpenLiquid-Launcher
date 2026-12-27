package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.z4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1510z4 extends L {

    /* renamed from: c, reason: collision with root package name */
    public final String f15733c;

    /* renamed from: d, reason: collision with root package name */
    public final long f15734d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final String f15735f;
    public final String g;

    public C1510z4(String str) {
        String str2;
        String str3;
        String str4;
        this.f15733c = "E";
        this.f15734d = -1L;
        this.e = "E";
        this.f15735f = "E";
        this.g = "E";
        HashMap m5 = L.m(str);
        if (m5 != null) {
            if (m5.get(0) == null) {
                str2 = "E";
            } else {
                str2 = (String) m5.get(0);
            }
            this.f15733c = str2;
            this.f15734d = m5.get(1) != null ? ((Long) m5.get(1)).longValue() : -1L;
            if (m5.get(2) == null) {
                str3 = "E";
            } else {
                str3 = (String) m5.get(2);
            }
            this.e = str3;
            if (m5.get(3) == null) {
                str4 = "E";
            } else {
                str4 = (String) m5.get(3);
            }
            this.f15735f = str4;
            this.g = m5.get(4) != null ? (String) m5.get(4) : "E";
        }
    }

    @Override // com.google.android.gms.internal.ads.L
    public final HashMap G() {
        HashMap hashMap = new HashMap();
        hashMap.put(0, this.f15733c);
        hashMap.put(4, this.g);
        hashMap.put(3, this.f15735f);
        hashMap.put(2, this.e);
        hashMap.put(1, Long.valueOf(this.f15734d));
        return hashMap;
    }
}
