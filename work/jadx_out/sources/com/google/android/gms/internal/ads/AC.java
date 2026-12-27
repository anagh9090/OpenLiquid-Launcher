package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class AC extends AbstractC1386wC {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f7169b = 0;

    static {
        C1518zC.a(Collections.EMPTY_MAP);
    }

    public static C1103pt a(int i6) {
        return new C1103pt(i6);
    }

    @Override // com.google.android.gms.internal.ads.CC
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Map e() {
        Map map = this.f15124a;
        LinkedHashMap w5 = At.w(map.size());
        for (Map.Entry entry : map.entrySet()) {
            w5.put(entry.getKey(), ((CC) entry.getValue()).e());
        }
        return Collections.unmodifiableMap(w5);
    }
}
