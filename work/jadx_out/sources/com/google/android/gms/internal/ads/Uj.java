package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes.dex */
public final class Uj {

    /* renamed from: a, reason: collision with root package name */
    public final Rk f10459a;

    /* renamed from: b, reason: collision with root package name */
    public final Dk f10460b;

    /* renamed from: c, reason: collision with root package name */
    public final C1134qg f10461c;

    /* renamed from: d, reason: collision with root package name */
    public final C1180rj f10462d;

    public Uj(Rk rk, Dk dk, C1134qg c1134qg, C1180rj c1180rj) {
        this.f10459a = rk;
        this.f10460b = dk;
        this.f10461c = c1134qg;
        this.f10462d = c1180rj;
    }

    public final View a() {
        C0354Qe a6 = this.f10459a.a(B1.Y0.c(), null, null);
        a6.setVisibility(8);
        final int i6 = 0;
        a6.K0("/sendMessageToSdk", new InterfaceC0944m9(this) { // from class: com.google.android.gms.internal.ads.Tj

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ Uj f10324l;

            {
                this.f10324l = this;
            }

            @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
            public final void f(Object obj, Map map) {
                switch (i6) {
                    case 0:
                        this.f10324l.f10460b.b(map);
                        return;
                    case 1:
                        this.f10324l.f10462d.z();
                        return;
                    case 2:
                        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
                        interfaceC0306Ie.J().f10826q = new C0339Ob(17, this.f10324l, map);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (TextUtils.isEmpty(str2)) {
                            interfaceC0306Ie.loadData(str, "text/html", "UTF-8");
                            return;
                        } else {
                            interfaceC0306Ie.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                            return;
                        }
                    case 3:
                        Uj uj = this.f10324l;
                        uj.getClass();
                        E1.k.g("Showing native ads overlay.");
                        ((InterfaceC0306Ie) obj).L().setVisibility(0);
                        uj.f10461c.f13846p = true;
                        return;
                    default:
                        Uj uj2 = this.f10324l;
                        uj2.getClass();
                        E1.k.g("Hiding native ads overlay.");
                        ((InterfaceC0306Ie) obj).L().setVisibility(8);
                        uj2.f10461c.f13846p = false;
                        return;
                }
            }
        });
        final int i7 = 1;
        a6.K0("/adMuted", new InterfaceC0944m9(this) { // from class: com.google.android.gms.internal.ads.Tj

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ Uj f10324l;

            {
                this.f10324l = this;
            }

            @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
            public final void f(Object obj, Map map) {
                switch (i7) {
                    case 0:
                        this.f10324l.f10460b.b(map);
                        return;
                    case 1:
                        this.f10324l.f10462d.z();
                        return;
                    case 2:
                        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
                        interfaceC0306Ie.J().f10826q = new C0339Ob(17, this.f10324l, map);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (TextUtils.isEmpty(str2)) {
                            interfaceC0306Ie.loadData(str, "text/html", "UTF-8");
                            return;
                        } else {
                            interfaceC0306Ie.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                            return;
                        }
                    case 3:
                        Uj uj = this.f10324l;
                        uj.getClass();
                        E1.k.g("Showing native ads overlay.");
                        ((InterfaceC0306Ie) obj).L().setVisibility(0);
                        uj.f10461c.f13846p = true;
                        return;
                    default:
                        Uj uj2 = this.f10324l;
                        uj2.getClass();
                        E1.k.g("Hiding native ads overlay.");
                        ((InterfaceC0306Ie) obj).L().setVisibility(8);
                        uj2.f10461c.f13846p = false;
                        return;
                }
            }
        });
        WeakReference weakReference = new WeakReference(a6);
        final int i8 = 2;
        InterfaceC0944m9 interfaceC0944m9 = new InterfaceC0944m9(this) { // from class: com.google.android.gms.internal.ads.Tj

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ Uj f10324l;

            {
                this.f10324l = this;
            }

            @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
            public final void f(Object obj, Map map) {
                switch (i8) {
                    case 0:
                        this.f10324l.f10460b.b(map);
                        return;
                    case 1:
                        this.f10324l.f10462d.z();
                        return;
                    case 2:
                        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
                        interfaceC0306Ie.J().f10826q = new C0339Ob(17, this.f10324l, map);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (TextUtils.isEmpty(str2)) {
                            interfaceC0306Ie.loadData(str, "text/html", "UTF-8");
                            return;
                        } else {
                            interfaceC0306Ie.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                            return;
                        }
                    case 3:
                        Uj uj = this.f10324l;
                        uj.getClass();
                        E1.k.g("Showing native ads overlay.");
                        ((InterfaceC0306Ie) obj).L().setVisibility(0);
                        uj.f10461c.f13846p = true;
                        return;
                    default:
                        Uj uj2 = this.f10324l;
                        uj2.getClass();
                        E1.k.g("Hiding native ads overlay.");
                        ((InterfaceC0306Ie) obj).L().setVisibility(8);
                        uj2.f10461c.f13846p = false;
                        return;
                }
            }
        };
        Dk dk = this.f10460b;
        dk.c("/loadHtml", new Ck(dk, weakReference, "/loadHtml", interfaceC0944m9));
        final int i9 = 3;
        dk.c("/showOverlay", new Ck(dk, new WeakReference(a6), "/showOverlay", new InterfaceC0944m9(this) { // from class: com.google.android.gms.internal.ads.Tj

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ Uj f10324l;

            {
                this.f10324l = this;
            }

            @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
            public final void f(Object obj, Map map) {
                switch (i9) {
                    case 0:
                        this.f10324l.f10460b.b(map);
                        return;
                    case 1:
                        this.f10324l.f10462d.z();
                        return;
                    case 2:
                        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
                        interfaceC0306Ie.J().f10826q = new C0339Ob(17, this.f10324l, map);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (TextUtils.isEmpty(str2)) {
                            interfaceC0306Ie.loadData(str, "text/html", "UTF-8");
                            return;
                        } else {
                            interfaceC0306Ie.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                            return;
                        }
                    case 3:
                        Uj uj = this.f10324l;
                        uj.getClass();
                        E1.k.g("Showing native ads overlay.");
                        ((InterfaceC0306Ie) obj).L().setVisibility(0);
                        uj.f10461c.f13846p = true;
                        return;
                    default:
                        Uj uj2 = this.f10324l;
                        uj2.getClass();
                        E1.k.g("Hiding native ads overlay.");
                        ((InterfaceC0306Ie) obj).L().setVisibility(8);
                        uj2.f10461c.f13846p = false;
                        return;
                }
            }
        }));
        final int i10 = 4;
        dk.c("/hideOverlay", new Ck(dk, new WeakReference(a6), "/hideOverlay", new InterfaceC0944m9(this) { // from class: com.google.android.gms.internal.ads.Tj

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ Uj f10324l;

            {
                this.f10324l = this;
            }

            @Override // com.google.android.gms.internal.ads.InterfaceC0944m9
            public final void f(Object obj, Map map) {
                switch (i10) {
                    case 0:
                        this.f10324l.f10460b.b(map);
                        return;
                    case 1:
                        this.f10324l.f10462d.z();
                        return;
                    case 2:
                        InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) obj;
                        interfaceC0306Ie.J().f10826q = new C0339Ob(17, this.f10324l, map);
                        String str = (String) map.get("overlayHtml");
                        String str2 = (String) map.get("baseUrl");
                        if (TextUtils.isEmpty(str2)) {
                            interfaceC0306Ie.loadData(str, "text/html", "UTF-8");
                            return;
                        } else {
                            interfaceC0306Ie.loadDataWithBaseURL(str2, str, "text/html", "UTF-8", null);
                            return;
                        }
                    case 3:
                        Uj uj = this.f10324l;
                        uj.getClass();
                        E1.k.g("Showing native ads overlay.");
                        ((InterfaceC0306Ie) obj).L().setVisibility(0);
                        uj.f10461c.f13846p = true;
                        return;
                    default:
                        Uj uj2 = this.f10324l;
                        uj2.getClass();
                        E1.k.g("Hiding native ads overlay.");
                        ((InterfaceC0306Ie) obj).L().setVisibility(8);
                        uj2.f10461c.f13846p = false;
                        return;
                }
            }
        }));
        return a6;
    }
}
