package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.Yf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0403Yf implements InterfaceC0343Of {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11054a;

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.H f11055b = A1.r.f67A.g.d();

    public C0403Yf(Context context) {
        this.f11054a = context;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0343Of
    public final void a(HashMap hashMap) {
        String str;
        if (!hashMap.isEmpty() && (str = (String) hashMap.get("gad_idless")) != null) {
            boolean parseBoolean = Boolean.parseBoolean(str);
            this.f11055b.h(parseBoolean);
            if (parseBoolean) {
                e5.b.X(this.f11054a);
            }
        }
    }
}
