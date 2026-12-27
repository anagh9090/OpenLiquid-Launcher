package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class Nv implements Et {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9523k;

    @Override // com.google.android.gms.internal.ads.Et
    public final boolean k(Object obj) {
        switch (this.f9523k) {
            case 0:
                if (((Map.Entry) obj).getKey() != null) {
                    return true;
                }
                return false;
            default:
                if (((String) obj) != null) {
                    return true;
                }
                return false;
        }
    }
}
