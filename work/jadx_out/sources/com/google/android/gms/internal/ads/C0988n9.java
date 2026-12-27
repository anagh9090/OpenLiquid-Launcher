package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.n9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0988n9 implements InterfaceC0944m9 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13231k;

    /* renamed from: l, reason: collision with root package name */
    public final Pl f13232l;

    public C0988n9(Pl pl, int i6) {
        this.f13231k = i6;
        switch (i6) {
            case 1:
                W1.w.f(pl, "The Inspector Manager must not be null");
                this.f13232l = pl;
                return;
            default:
                W1.w.f(pl, "The Inspector Manager must not be null");
                this.f13232l = pl;
                return;
        }
    }

    private final void a(Object obj, Map map) {
        if (map != null && map.containsKey("persistentData") && !TextUtils.isEmpty((CharSequence) map.get("persistentData"))) {
            Pl pl = this.f13232l;
            String str = (String) map.get("persistentData");
            synchronized (pl) {
                pl.f9769x = str;
                A1.r.f67A.g.d().g(pl.f9769x);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
    public final void f(Object obj, Map map) {
        switch (this.f13231k) {
            case 0:
                a(obj, map);
                return;
            default:
                if (map != null && map.containsKey("extras")) {
                    long j6 = Long.MAX_VALUE;
                    if (map.containsKey("expires")) {
                        try {
                            j6 = Long.parseLong((String) map.get("expires"));
                        } catch (NumberFormatException unused) {
                        }
                    }
                    Pl pl = this.f13232l;
                    String str = (String) map.get("extras");
                    synchronized (pl) {
                        pl.f9760o = str;
                        pl.f9762q = j6;
                        pl.j();
                    }
                    return;
                }
                return;
        }
    }
}
