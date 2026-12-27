package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class Y4 extends L {

    /* renamed from: c, reason: collision with root package name */
    public final Long f11014c;

    /* renamed from: d, reason: collision with root package name */
    public final Long f11015d;
    public final Long e;

    /* renamed from: f, reason: collision with root package name */
    public final Long f11016f;
    public final Long g;

    /* renamed from: h, reason: collision with root package name */
    public final Long f11017h;

    /* renamed from: i, reason: collision with root package name */
    public final Long f11018i;

    /* renamed from: j, reason: collision with root package name */
    public final Long f11019j;

    /* renamed from: k, reason: collision with root package name */
    public final Long f11020k;

    /* renamed from: l, reason: collision with root package name */
    public final Long f11021l;

    /* renamed from: m, reason: collision with root package name */
    public final Long f11022m;

    public Y4(String str) {
        HashMap m5 = L.m(str);
        if (m5 != null) {
            this.f11014c = (Long) m5.get(0);
            this.f11015d = (Long) m5.get(1);
            this.e = (Long) m5.get(2);
            this.f11016f = (Long) m5.get(3);
            this.g = (Long) m5.get(4);
            this.f11017h = (Long) m5.get(5);
            this.f11018i = (Long) m5.get(6);
            this.f11019j = (Long) m5.get(7);
            this.f11020k = (Long) m5.get(8);
            this.f11021l = (Long) m5.get(9);
            this.f11022m = (Long) m5.get(10);
        }
    }

    @Override // com.google.android.gms.internal.ads.L
    public final HashMap G() {
        HashMap hashMap = new HashMap();
        hashMap.put(0, this.f11014c);
        hashMap.put(1, this.f11015d);
        hashMap.put(2, this.e);
        hashMap.put(3, this.f11016f);
        hashMap.put(4, this.g);
        hashMap.put(5, this.f11017h);
        hashMap.put(6, this.f11018i);
        hashMap.put(7, this.f11019j);
        hashMap.put(8, this.f11020k);
        hashMap.put(9, this.f11021l);
        hashMap.put(10, this.f11022m);
        return hashMap;
    }
}
