package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.Xf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0397Xf implements InterfaceC0343Of {
    @Override // com.google.android.gms.internal.ads.InterfaceC0343Of
    public final void a(HashMap hashMap) {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.w9)).booleanValue() && !hashMap.isEmpty()) {
            String str = (String) hashMap.get("is_topics_ad_personalization_allowed");
            if (!TextUtils.isEmpty(str)) {
                A1.r.f67A.g.d().i(Boolean.parseBoolean(str));
            }
        }
    }
}
