package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.qj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1137qj implements InterfaceC0944m9 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13868k;

    /* renamed from: l, reason: collision with root package name */
    public final WeakReference f13869l;

    public /* synthetic */ C1137qj(C1180rj c1180rj, int i6) {
        this.f13868k = i6;
        switch (i6) {
            case 1:
                this.f13869l = new WeakReference(c1180rj);
                return;
            case 2:
                this.f13869l = new WeakReference(c1180rj);
                return;
            default:
                this.f13869l = new WeakReference(c1180rj);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
    public final void f(Object obj, Map map) {
        switch (this.f13868k) {
            case 0:
                C1180rj c1180rj = (C1180rj) this.f13869l.get();
                if (c1180rj != null && "_ac".equals((String) map.get("eventName"))) {
                    c1180rj.f13985h.y();
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.O9)).booleanValue()) {
                        Qi qi = c1180rj.f13986i;
                        qi.j0();
                        if (!TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                            qi.v0();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                C1180rj c1180rj2 = (C1180rj) this.f13869l.get();
                if (c1180rj2 != null) {
                    c1180rj2.f13985h.y();
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.O9)).booleanValue()) {
                        Qi qi2 = c1180rj2.f13986i;
                        qi2.j0();
                        if (!TextUtils.isEmpty((CharSequence) map.get("sccg"))) {
                            qi2.v0();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                C1180rj c1180rj3 = (C1180rj) this.f13869l.get();
                if (c1180rj3 != null) {
                    c1180rj3.g.f();
                    return;
                }
                return;
        }
    }
}
