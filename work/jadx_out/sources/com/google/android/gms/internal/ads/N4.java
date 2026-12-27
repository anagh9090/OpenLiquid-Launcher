package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class N4 extends L {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9420c = 0;

    /* renamed from: d, reason: collision with root package name */
    public Long f9421d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public Object f9422f;

    public /* synthetic */ N4() {
    }

    @Override // com.google.android.gms.internal.ads.L
    public final HashMap G() {
        switch (this.f9420c) {
            case 0:
                HashMap hashMap = new HashMap();
                hashMap.put(0, this.f9421d);
                hashMap.put(1, (Long) this.e);
                hashMap.put(2, (Long) this.f9422f);
                return hashMap;
            default:
                HashMap hashMap2 = new HashMap();
                hashMap2.put(0, this.f9421d);
                hashMap2.put(1, (Boolean) this.e);
                hashMap2.put(2, (Boolean) this.f9422f);
                return hashMap2;
        }
    }

    public N4(String str) {
        HashMap m5 = L.m(str);
        if (m5 != null) {
            this.f9421d = (Long) m5.get(0);
            this.e = (Boolean) m5.get(1);
            this.f9422f = (Boolean) m5.get(2);
        }
    }
}
