package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes.dex */
public final class Ck implements InterfaceC0944m9 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7539k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final Object f7540l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f7541m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f7542n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f7543o;

    public /* synthetic */ Ck(Ri ri, C0521cg c0521cg, Nr nr, Qm qm) {
        this.f7540l = ri;
        this.f7541m = c0521cg;
        this.f7542n = nr;
        this.f7543o = qm;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
    public final void f(Object obj, Map map) {
        switch (this.f7539k) {
            case 0:
                Object obj2 = ((WeakReference) this.f7540l).get();
                if (obj2 == null) {
                    ((Dk) this.f7543o).d((String) this.f7541m, this);
                    return;
                } else {
                    ((InterfaceC0944m9) this.f7542n).f(obj2, map);
                    return;
                }
            default:
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
                AbstractC0900l9.b(map, (Ri) this.f7540l);
                String str = (String) map.get("u");
                if (str == null) {
                    E1.k.h("URL missing from click GMSG.");
                    return;
                }
                W2.a a6 = AbstractC0900l9.a(interfaceC0306Ie, str);
                androidx.work.impl.constraints.trackers.h hVar = new androidx.work.impl.constraints.trackers.h(interfaceC0306Ie, (C0521cg) this.f7541m, (Nr) this.f7542n, (Qm) this.f7543o);
                a6.a(new Rv(0, a6, hVar), AbstractC0257Bd.f7309a);
                return;
        }
    }

    public /* synthetic */ Ck(Dk dk, WeakReference weakReference, String str, InterfaceC0944m9 interfaceC0944m9) {
        this.f7543o = dk;
        this.f7540l = weakReference;
        this.f7541m = str;
        this.f7542n = interfaceC0944m9;
    }
}
