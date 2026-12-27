package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.kg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0870kg implements InterfaceC0944m9 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f12807k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C0914lg f12808l;

    public /* synthetic */ C0870kg(C0914lg c0914lg, int i6) {
        this.f12807k = i6;
        this.f12808l = c0914lg;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
    public final void f(Object obj, Map map) {
        switch (this.f12807k) {
            case 0:
                if (map != null) {
                    String str = (String) map.get("hashCode");
                    if (!TextUtils.isEmpty(str)) {
                        C0914lg c0914lg = this.f12808l;
                        if (str.equals(c0914lg.f12962a)) {
                            c0914lg.f12964c.execute(new G4(17, this));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                if (map != null) {
                    String str2 = (String) map.get("hashCode");
                    if (!TextUtils.isEmpty(str2)) {
                        C0914lg c0914lg2 = this.f12808l;
                        if (str2.equals(c0914lg2.f12962a)) {
                            c0914lg2.f12964c.execute(new G4(18, this));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
