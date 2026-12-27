package com.google.android.gms.internal.ads;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.internal.ads.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1022o implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13324k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f13325l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f13326m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f13327n;

    public RunnableC1022o(TextureViewSurfaceTextureListenerC0323Ld textureViewSurfaceTextureListenerC0323Ld, String str, String str2) {
        this.f13324k = 3;
        this.f13325l = str;
        this.f13326m = str2;
        this.f13327n = textureViewSurfaceTextureListenerC0323Ld;
    }

    /* JADX WARN: Type inference failed for: r3v29, types: [com.google.android.gms.internal.ads.AF, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        J3 j32;
        int i6 = 0;
        switch (this.f13324k) {
            case 0:
                C1066p c1066p = (C1066p) this.f13325l;
                c1066p.getClass();
                int i7 = AbstractC1230sp.f14158a;
                HD hd = c1066p.f13486b.f10780k.f11141A;
                DD l2 = hd.l();
                hd.i(l2, 1017, new GD(l2, (A0) this.f13326m, (LC) this.f13327n));
                return;
            case 1:
                ((I3) this.f13325l).l();
                V0.b bVar = (V0.b) this.f13326m;
                K3 k32 = (K3) bVar.f3639n;
                if (k32 == null) {
                    ((I3) this.f13325l).e(bVar.f3637l);
                } else {
                    I3 i32 = (I3) this.f13325l;
                    synchronized (i32.f8695o) {
                        j32 = i32.f8696p;
                    }
                    j32.f(k32);
                }
                if (((V0.b) this.f13326m).f3636k) {
                    ((I3) this.f13325l).d("intermediate-response");
                } else {
                    ((I3) this.f13325l).f("done");
                }
                Rv rv = (Rv) this.f13327n;
                if (rv != null) {
                    rv.run();
                    return;
                }
                return;
            case 2:
                M5 m5 = (M5) this.f13325l;
                WebView webView = (WebView) this.f13326m;
                if (webView.getSettings().getJavaScriptEnabled()) {
                    try {
                        webView.evaluateJavascript("(function() { return  {text:document.body.innerText}})();", m5);
                        return;
                    } catch (Throwable unused) {
                        m5.onReceiveValue("");
                        return;
                    }
                }
                return;
            case 3:
                C0347Pd c0347Pd = ((TextureViewSurfaceTextureListenerC0323Ld) this.f13327n).f9184z;
                if (c0347Pd != null) {
                    c0347Pd.c("error", "what", (String) this.f13325l, "extra", (String) this.f13326m);
                    return;
                }
                return;
            case 4:
                ((ViewTreeObserverOnGlobalLayoutListenerC0366Se) this.f13325l).O((String) this.f13326m, (ValueCallback) this.f13327n);
                return;
            case 5:
                ContentValues contentValues = new ContentValues();
                contentValues.put("event_state", (Integer) 1);
                String[] strArr = {(String) this.f13326m};
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) this.f13325l;
                sQLiteDatabase.update("offline_buffered_pings", contentValues, "gws_query_id = ?", strArr);
                Qm.g(sQLiteDatabase, (E1.m) this.f13327n);
                return;
            case 6:
                C1360vn c1360vn = (C1360vn) this.f13325l;
                W2.a a02 = At.a0(((C1360vn) c1360vn.f15036c).a((Eq) this.f13326m, (C1539zq) this.f13327n), r3.f15934R, TimeUnit.SECONDS, (ScheduledExecutorService) c1360vn.f15038f);
                a02.a(new Rv(i6, a02, new Cl(6, c1360vn)), (C0250Ad) c1360vn.f15037d);
                return;
            case 7:
                Nr nr = (Nr) this.f13325l;
                InterfaceC1320ur j6 = K.j(nr.f9503a, 14);
                j6.d();
                j6.g(nr.f9505c.e((String) this.f13326m));
                RunnableC1496yr runnableC1496yr = (RunnableC1496yr) this.f13327n;
                if (runnableC1496yr == null) {
                    nr.f9506d.b(j6.o());
                    return;
                } else {
                    runnableC1496yr.a(j6);
                    runnableC1496yr.h();
                    return;
                }
            case 8:
                C0927lt c0927lt = (C0927lt) this.f13326m;
                I0.j jVar = (I0.j) this.f13327n;
                C1190rt c1190rt = (C1190rt) this.f13325l;
                String str = c1190rt.f14030b;
                try {
                    C0363Sb c0363Sb = c1190rt.f14029a;
                    if (c0363Sb != null) {
                        InterfaceC0753ht interfaceC0753ht = (InterfaceC0753ht) c0363Sb.f10137t;
                        if (interfaceC0753ht != null) {
                            Bundle bundle = new Bundle();
                            bundle.putBinder("windowToken", c0927lt.f13041a);
                            bundle.putString("adFieldEnifd", c0927lt.f13045f);
                            bundle.putInt("layoutGravity", c0927lt.f13043c);
                            bundle.putFloat("layoutVerticalMargin", c0927lt.f13044d);
                            bundle.putInt("displayMode", 0);
                            bundle.putInt("triggerMode", 0);
                            bundle.putInt("windowWidthPx", c0927lt.e);
                            bundle.putString("deeplinkUrl", null);
                            bundle.putBoolean("stableSessionToken", true);
                            bundle.putString("callerPackage", str);
                            String str2 = c0927lt.f13042b;
                            if (str2 != null) {
                                bundle.putString("appId", str2);
                            }
                            interfaceC0753ht.R1(str, bundle, new BinderC1147qt(c1190rt, jVar));
                            return;
                        }
                        return;
                    }
                    throw null;
                } catch (RemoteException e) {
                    C1190rt.f14027c.c(e, "show overlay display from: %s", str);
                    return;
                }
            case 9:
                C0839jt c0839jt = (C0839jt) this.f13326m;
                I0.j jVar2 = (I0.j) this.f13327n;
                C1190rt c1190rt2 = (C1190rt) this.f13325l;
                String str3 = c1190rt2.f14030b;
                try {
                    C0363Sb c0363Sb2 = c1190rt2.f14029a;
                    if (c0363Sb2 != null) {
                        InterfaceC0753ht interfaceC0753ht2 = (InterfaceC0753ht) c0363Sb2.f10137t;
                        if (interfaceC0753ht2 != null) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("sessionToken", c0839jt.f12716a);
                            bundle2.putString("callerPackage", str3);
                            bundle2.putString("appId", c0839jt.f12717b);
                            interfaceC0753ht2.j3(bundle2, new BinderC1147qt(c1190rt2, jVar2));
                            return;
                        }
                        return;
                    }
                    throw null;
                } catch (RemoteException e4) {
                    C1190rt.f14027c.c(e4, "dismiss overlay display from: %s", str3);
                    return;
                }
            case 10:
                C0948mD c0948mD = (C0948mD) this.f13325l;
                c0948mD.getClass();
                Iu f6 = ((C1060ou) this.f13326m).f();
                HD hd2 = c0948mD.f13100c;
                BD bd = hd2.f8553q;
                bd.getClass();
                C0679g6 c0679g6 = hd2.f8550n;
                c0679g6.getClass();
                c0679g6.f12239l = AbstractC1191ru.m(f6);
                if (!f6.isEmpty()) {
                    c0679g6.f12242o = (C1389wF) f6.get(0);
                    C1389wF c1389wF = (C1389wF) this.f13327n;
                    c1389wF.getClass();
                    c0679g6.f12243p = c1389wF;
                }
                if (((C1389wF) c0679g6.f12241n) == null) {
                    c0679g6.f12241n = C0679g6.w(bd, (AbstractC1191ru) c0679g6.f12239l, (C1389wF) c0679g6.f12242o, (C0292Gd) c0679g6.f12238k);
                }
                c0679g6.z(bd.e1());
                return;
            case 11:
                HD hd3 = (HD) ((P2.m) ((C1064oy) this.f13325l).f13484l).f2471i;
                Pair pair = (Pair) this.f13326m;
                hd3.c(((Integer) pair.first).intValue(), (C1389wF) pair.second, (C1257tF) this.f13327n);
                return;
            case 12:
                C1066p c1066p2 = (C1066p) this.f13325l;
                c1066p2.getClass();
                int i8 = AbstractC1230sp.f14158a;
                HD hd4 = c1066p2.f13486b.f10780k.f11141A;
                DD l5 = hd4.l();
                hd4.i(l5, 1009, new C1103pt(l5, (A0) this.f13326m, (LC) this.f13327n));
                return;
            default:
                this.f13326m.c(0, (C1389wF) ((C1064oy) this.f13325l).f13483k, (C1257tF) this.f13327n);
                return;
        }
    }

    public /* synthetic */ RunnableC1022o(Object obj, Object obj2, Object obj3, int i6) {
        this.f13324k = i6;
        this.f13325l = obj;
        this.f13326m = obj2;
        this.f13327n = obj3;
    }

    public RunnableC1022o(N5 n5, J5 j52, WebView webView, boolean z5) {
        this.f13324k = 2;
        this.f13326m = webView;
        this.f13327n = n5;
        this.f13325l = new M5(this, j52, webView, z5);
    }
}
