package com.google.android.gms.internal.ads;

import B1.InterfaceC0034o0;
import B1.InterfaceC0039r0;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.renderscript.R;
import d2.InterfaceC1722a;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import u1.C2148d;
import u1.C2150f;
import u1.C2153i;

/* loaded from: classes.dex */
public final class Vl extends AbstractBinderC1423x5 implements InterfaceC0034o0 {

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f10701k;

    /* renamed from: l, reason: collision with root package name */
    public final Context f10702l;

    /* renamed from: m, reason: collision with root package name */
    public final WeakReference f10703m;

    /* renamed from: n, reason: collision with root package name */
    public final Ql f10704n;

    /* renamed from: o, reason: collision with root package name */
    public final C0250Ad f10705o;

    /* renamed from: p, reason: collision with root package name */
    public Pl f10706p;

    public Vl(Context context, WeakReference weakReference, Ql ql, C0250Ad c0250Ad) {
        super("com.google.android.gms.ads.internal.client.IOutOfContextTester");
        this.f10701k = new HashMap();
        this.f10702l = context;
        this.f10703m = weakReference;
        this.f10704n = ql;
        this.f10705o = c0250Ad;
    }

    public static C2148d J3() {
        Bundle bundle = new Bundle();
        bundle.putString("request_origin", "inspector_ooct");
        androidx.media.j jVar = new androidx.media.j(22);
        jVar.n(bundle);
        return new C2148d(jVar);
    }

    public static String K3(Object obj) {
        InterfaceC0039r0 interfaceC0039r0;
        u1.m mVar;
        InterfaceC0039r0 interfaceC0039r02;
        if (obj instanceof C2153i) {
            mVar = ((C2153i) obj).f24276f;
        } else {
            InterfaceC0039r0 interfaceC0039r03 = null;
            if (obj instanceof V5) {
                V5 v5 = (V5) obj;
                v5.getClass();
                try {
                    interfaceC0039r03 = v5.f10513a.c();
                } catch (RemoteException e) {
                    E1.k.i("#007 Could not call remote method.", e);
                }
                mVar = new u1.m(interfaceC0039r03);
            } else if (obj instanceof F1.a) {
                Q9 q9 = (Q9) ((F1.a) obj);
                q9.getClass();
                try {
                    B1.J j6 = q9.f9831c;
                    if (j6 != null) {
                        interfaceC0039r03 = j6.k();
                    }
                } catch (RemoteException e4) {
                    E1.k.i("#007 Could not call remote method.", e4);
                }
                mVar = new u1.m(interfaceC0039r03);
            } else if (obj instanceof C0328Mc) {
                C0328Mc c0328Mc = (C0328Mc) obj;
                c0328Mc.getClass();
                try {
                    InterfaceC0270Dc interfaceC0270Dc = c0328Mc.f9331a;
                    if (interfaceC0270Dc != null) {
                        interfaceC0039r03 = interfaceC0270Dc.f();
                    }
                } catch (RemoteException e6) {
                    E1.k.i("#007 Could not call remote method.", e6);
                }
                mVar = new u1.m(interfaceC0039r03);
            } else if (obj instanceof C0358Rc) {
                C0358Rc c0358Rc = (C0358Rc) obj;
                c0358Rc.getClass();
                try {
                    InterfaceC0270Dc interfaceC0270Dc2 = c0358Rc.f9983a;
                    if (interfaceC0270Dc2 != null) {
                        interfaceC0039r03 = interfaceC0270Dc2.f();
                    }
                } catch (RemoteException e7) {
                    E1.k.i("#007 Could not call remote method.", e7);
                }
                mVar = new u1.m(interfaceC0039r03);
            } else if (obj instanceof C2150f) {
                mVar = ((C2150f) obj).getResponseInfo();
            } else if (obj instanceof J1.c) {
                C1304ub c1304ub = (C1304ub) ((J1.c) obj);
                c1304ub.getClass();
                try {
                    interfaceC0039r0 = c1304ub.f14786a.h();
                } catch (RemoteException unused) {
                    E1.k.f();
                    interfaceC0039r0 = null;
                }
                if (interfaceC0039r0 != null) {
                    mVar = new u1.m(interfaceC0039r0);
                } else {
                    mVar = null;
                }
            } else {
                return "";
            }
        }
        if (mVar != null && (interfaceC0039r02 = mVar.f24279a) != null) {
            try {
                return interfaceC0039r02.g();
            } catch (RemoteException unused2) {
                return "";
            }
        }
        return "";
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            String readString = parcel.readString();
            InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
            InterfaceC1722a A23 = d2.b.A2(parcel.readStrongBinder());
            AbstractC1467y5.b(parcel);
            G1(readString, A22, A23);
            parcel2.writeNoException();
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v9, types: [android.widget.FrameLayout, android.view.View, J1.b] */
    @Override // B1.InterfaceC0034o0
    public final void G1(String str, InterfaceC1722a interfaceC1722a, InterfaceC1722a interfaceC1722a2) {
        String string;
        String str2;
        String string2;
        String str3;
        String string3;
        Context context = (Context) d2.b.U2(interfaceC1722a);
        ViewGroup viewGroup = (ViewGroup) d2.b.U2(interfaceC1722a2);
        if (context != null && viewGroup != null) {
            HashMap hashMap = this.f10701k;
            Object obj = hashMap.get(str);
            if (obj != null) {
                hashMap.remove(str);
            }
            if (obj instanceof C2150f) {
                C2150f c2150f = (C2150f) obj;
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setTag("layout");
                L.f0(linearLayout, -1, -1);
                linearLayout.setGravity(17);
                linearLayout.addView(c2150f);
                c2150f.setTag("ad_view");
                viewGroup.addView(linearLayout);
                return;
            }
            if (obj instanceof J1.c) {
                J1.c cVar = (J1.c) obj;
                J1.e eVar = new J1.e(context);
                eVar.setTag("ad_view_tag");
                L.f0(eVar, -1, -1);
                viewGroup.addView(eVar);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setTag("layout_tag");
                linearLayout2.setOrientation(1);
                L.f0(linearLayout2, -1, -1);
                linearLayout2.setBackgroundColor(-1);
                eVar.addView(linearLayout2);
                Resources b2 = A1.r.f67A.g.b();
                if (b2 == null) {
                    string = "Headline";
                } else {
                    string = b2.getString(R.string.native_headline);
                }
                linearLayout2.addView(L.Z(context, string, android.R.style.TextAppearance.Small, -9210245, 0.0f, "headline_header_tag"));
                C1304ub c1304ub = (C1304ub) cVar;
                c1304ub.getClass();
                InterfaceC0420a9 interfaceC0420a9 = c1304ub.f14786a;
                String str4 = null;
                try {
                    str2 = interfaceC0420a9.u();
                } catch (RemoteException unused) {
                    E1.k.f();
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = "";
                }
                TextView Z5 = L.Z(context, str2, android.R.style.TextAppearance.Medium, -16777216, 12.0f, "headline_tag");
                eVar.setHeadlineView(Z5);
                linearLayout2.addView(Z5);
                if (b2 == null) {
                    string2 = "Body";
                } else {
                    string2 = b2.getString(R.string.native_body);
                }
                linearLayout2.addView(L.Z(context, string2, android.R.style.TextAppearance.Small, -9210245, 0.0f, "body_header_tag"));
                try {
                    str4 = interfaceC0420a9.n();
                } catch (RemoteException unused2) {
                    E1.k.f();
                }
                if (str4 == null) {
                    str3 = "";
                } else {
                    str3 = str4;
                }
                TextView Z6 = L.Z(context, str3, android.R.style.TextAppearance.Medium, -16777216, 12.0f, "body_tag");
                eVar.setBodyView(Z6);
                linearLayout2.addView(Z6);
                if (b2 == null) {
                    string3 = "Media View";
                } else {
                    string3 = b2.getString(R.string.native_media_view);
                }
                linearLayout2.addView(L.Z(context, string3, android.R.style.TextAppearance.Small, -9210245, 0.0f, "media_view_header_tag"));
                ?? frameLayout = new FrameLayout(context);
                frameLayout.setTag("media_view_tag");
                eVar.setMediaView(frameLayout);
                linearLayout2.addView(frameLayout);
                eVar.setNativeAd(cVar);
            }
        }
    }

    public final synchronized void G3(String str, Object obj, String str2) {
        this.f10701k.put(str, obj);
        L3(K3(obj), str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038 A[Catch: all -> 0x0049, TryCatch #2 {all -> 0x0049, blocks: (B:3:0x0001, B:5:0x0007, B:8:0x0010, B:14:0x001e, B:16:0x0026, B:18:0x0038, B:20:0x003c, B:22:0x0040, B:24:0x0044, B:27:0x0051, B:29:0x005c, B:31:0x005e, B:36:0x006c, B:37:0x0073, B:39:0x0077, B:42:0x007e, B:44:0x0082, B:49:0x008d, B:52:0x009a, B:53:0x00a1, B:55:0x00a5, B:60:0x00b0, B:63:0x00bd, B:64:0x00c4, B:66:0x00d2, B:68:0x00d6, B:70:0x00da, B:73:0x004c), top: B:2:0x0001, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005c A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #2 {all -> 0x0049, blocks: (B:3:0x0001, B:5:0x0007, B:8:0x0010, B:14:0x001e, B:16:0x0026, B:18:0x0038, B:20:0x003c, B:22:0x0040, B:24:0x0044, B:27:0x0051, B:29:0x005c, B:31:0x005e, B:36:0x006c, B:37:0x0073, B:39:0x0077, B:42:0x007e, B:44:0x0082, B:49:0x008d, B:52:0x009a, B:53:0x00a1, B:55:0x00a5, B:60:0x00b0, B:63:0x00bd, B:64:0x00c4, B:66:0x00d2, B:68:0x00d6, B:70:0x00da, B:73:0x004c), top: B:2:0x0001, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073 A[Catch: all -> 0x0049, TRY_ENTER, TryCatch #2 {all -> 0x0049, blocks: (B:3:0x0001, B:5:0x0007, B:8:0x0010, B:14:0x001e, B:16:0x0026, B:18:0x0038, B:20:0x003c, B:22:0x0040, B:24:0x0044, B:27:0x0051, B:29:0x005c, B:31:0x005e, B:36:0x006c, B:37:0x0073, B:39:0x0077, B:42:0x007e, B:44:0x0082, B:49:0x008d, B:52:0x009a, B:53:0x00a1, B:55:0x00a5, B:60:0x00b0, B:63:0x00bd, B:64:0x00c4, B:66:0x00d2, B:68:0x00d6, B:70:0x00da, B:73:0x004c), top: B:2:0x0001, inners: #0, #1, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void H3(String str, String str2) {
        Ql ql;
        C0354Qe c0354Qe;
        Activity activity;
        Object obj;
        C1161r7 c1161r7;
        B1.r rVar;
        try {
            ql = this.f10704n;
            c0354Qe = ql.f9877n;
        } finally {
        }
        if (c0354Qe != null && !c0354Qe.f9850k.N()) {
            activity = ql.f9877n.f9850k.f10184k.f11478a;
            if (activity != null && (obj = this.f10701k.get(str)) != null) {
                c1161r7 = AbstractC1293u7.x8;
                rVar = B1.r.f441d;
                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                    if (!(obj instanceof V5)) {
                        if (!(obj instanceof F1.a)) {
                            if (!(obj instanceof C0328Mc)) {
                                if (!(obj instanceof C0358Rc)) {
                                }
                                M3(K3(obj), str2);
                                if (obj instanceof V5) {
                                    V5 v5 = (V5) obj;
                                    try {
                                        v5.f10513a.t0(new d2.b(activity), v5.f10514b);
                                    } catch (RemoteException e) {
                                        E1.k.i("#007 Could not call remote method.", e);
                                    }
                                    return;
                                }
                                if (obj instanceof F1.a) {
                                    ((F1.a) obj).c(activity);
                                    return;
                                }
                                if (obj instanceof C0328Mc) {
                                    C0328Mc c0328Mc = (C0328Mc) obj;
                                    BinderC0352Qc binderC0352Qc = c0328Mc.f9333c;
                                    binderC0352Qc.getClass();
                                    InterfaceC0270Dc interfaceC0270Dc = c0328Mc.f9331a;
                                    if (interfaceC0270Dc != null) {
                                        try {
                                            interfaceC0270Dc.Z0(binderC0352Qc);
                                            interfaceC0270Dc.Y(new d2.b(activity));
                                        } catch (RemoteException e4) {
                                            E1.k.i("#007 Could not call remote method.", e4);
                                        }
                                    }
                                    return;
                                }
                                if (obj instanceof C0358Rc) {
                                    C0358Rc c0358Rc = (C0358Rc) obj;
                                    BinderC0352Qc binderC0352Qc2 = c0358Rc.f9985c;
                                    binderC0352Qc2.getClass();
                                    InterfaceC0270Dc interfaceC0270Dc2 = c0358Rc.f9983a;
                                    if (interfaceC0270Dc2 != null) {
                                        try {
                                            interfaceC0270Dc2.Z0(binderC0352Qc2);
                                            interfaceC0270Dc2.Y(new d2.b(activity));
                                        } catch (RemoteException e6) {
                                            E1.k.i("#007 Could not call remote method.", e6);
                                        }
                                    }
                                    return;
                                }
                                if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && ((obj instanceof C2150f) || (obj instanceof J1.c))) {
                                    Intent intent = new Intent();
                                    Context I32 = I3();
                                    intent.setClassName(I32, "com.google.android.gms.ads.OutOfContextTestingActivity");
                                    intent.putExtra("adUnit", str);
                                    com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                                    com.google.android.gms.ads.internal.util.J.p(I32, intent);
                                    return;
                                }
                            }
                        }
                    }
                }
                this.f10701k.remove(str);
                M3(K3(obj), str2);
                if (obj instanceof V5) {
                }
            }
        }
        activity = null;
        if (activity != null) {
            c1161r7 = AbstractC1293u7.x8;
            rVar = B1.r.f441d;
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            }
            this.f10701k.remove(str);
            M3(K3(obj), str2);
            if (obj instanceof V5) {
            }
        }
    }

    public final Context I3() {
        Context context = (Context) this.f10703m.get();
        if (context == null) {
            return this.f10702l;
        }
        return context;
    }

    public final synchronized void L3(String str, String str2) {
        try {
            C0264Cd a6 = this.f10706p.a(str);
            C0339Ob c0339Ob = new C0339Ob(this, str2, 20, false);
            a6.a(new Rv(0, a6, c0339Ob), this.f10705o);
        } catch (NullPointerException e) {
            A1.r.f67A.g.i("OutOfContextTester.setAdAsOutOfContext", e);
            this.f10704n.b(str2);
        }
    }

    public final synchronized void M3(String str, String str2) {
        try {
            C0264Cd a6 = this.f10706p.a(str);
            C1049oj c1049oj = new C1049oj(this, str2, 19, false);
            a6.a(new Rv(0, a6, c1049oj), this.f10705o);
        } catch (NullPointerException e) {
            A1.r.f67A.g.i("OutOfContextTester.setAdAsShown", e);
            this.f10704n.b(str2);
        }
    }
}
