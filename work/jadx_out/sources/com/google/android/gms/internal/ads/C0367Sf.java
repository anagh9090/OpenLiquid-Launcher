package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.Sf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0367Sf implements InterfaceC0343Of {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10201a;

    /* renamed from: b, reason: collision with root package name */
    public final Pl f10202b;

    public /* synthetic */ C0367Sf(Pl pl, int i6) {
        this.f10201a = i6;
        this.f10202b = pl;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0343Of
    public final void a(HashMap hashMap) {
        char c6;
        switch (this.f10201a) {
            case 0:
                String str = (String) hashMap.get("gesture");
                if (!TextUtils.isEmpty(str)) {
                    int hashCode = str.hashCode();
                    if (hashCode != 97520651) {
                        if (hashCode == 109399814 && str.equals("shake")) {
                            c6 = 0;
                        }
                        c6 = 65535;
                    } else {
                        if (str.equals("flick")) {
                            c6 = 1;
                        }
                        c6 = 65535;
                    }
                    Pl pl = this.f10202b;
                    if (c6 != 0) {
                        if (c6 != 1) {
                            pl.k(Ml.f9353k, true);
                            return;
                        } else {
                            pl.k(Ml.f9355m, true);
                            return;
                        }
                    }
                    pl.k(Ml.f9354l, true);
                    return;
                }
                return;
            default:
                String str2 = (String) hashMap.get("test_mode_enabled");
                if (!TextUtils.isEmpty(str2)) {
                    this.f10202b.e(str2.equals("true"));
                    return;
                }
                return;
        }
    }
}
