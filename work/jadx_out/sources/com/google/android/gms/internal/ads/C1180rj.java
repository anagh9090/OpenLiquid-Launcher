package com.google.android.gms.internal.ads;

import B1.C0010c0;
import B1.C0035p;
import B1.InterfaceC0014e0;
import a2.C0162a;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.rj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1180rj implements Jj {

    /* renamed from: C, reason: collision with root package name */
    public C0010c0 f13979C;

    /* renamed from: a, reason: collision with root package name */
    public final Context f13980a;

    /* renamed from: b, reason: collision with root package name */
    public final Kj f13981b;

    /* renamed from: c, reason: collision with root package name */
    public final JSONObject f13982c;

    /* renamed from: d, reason: collision with root package name */
    public final Dk f13983d;
    public final Gj e;

    /* renamed from: f, reason: collision with root package name */
    public final L4 f13984f;
    public final Nh g;

    /* renamed from: h, reason: collision with root package name */
    public final Ch f13985h;

    /* renamed from: i, reason: collision with root package name */
    public final Qi f13986i;

    /* renamed from: j, reason: collision with root package name */
    public final C1539zq f13987j;

    /* renamed from: k, reason: collision with root package name */
    public final E1.a f13988k;

    /* renamed from: l, reason: collision with root package name */
    public final Iq f13989l;

    /* renamed from: m, reason: collision with root package name */
    public final C1046og f13990m;

    /* renamed from: n, reason: collision with root package name */
    public final Rj f13991n;

    /* renamed from: o, reason: collision with root package name */
    public final C0162a f13992o;

    /* renamed from: p, reason: collision with root package name */
    public final Pi f13993p;

    /* renamed from: q, reason: collision with root package name */
    public final Nr f13994q;

    /* renamed from: r, reason: collision with root package name */
    public final Uk f13995r;

    /* renamed from: s, reason: collision with root package name */
    public final RunnableC1496yr f13996s;

    /* renamed from: t, reason: collision with root package name */
    public final Vm f13997t;

    /* renamed from: v, reason: collision with root package name */
    public boolean f13999v;

    /* renamed from: u, reason: collision with root package name */
    public boolean f13998u = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f14000w = false;

    /* renamed from: x, reason: collision with root package name */
    public boolean f14001x = false;

    /* renamed from: y, reason: collision with root package name */
    public Point f14002y = new Point();

    /* renamed from: z, reason: collision with root package name */
    public Point f14003z = new Point();

    /* renamed from: A, reason: collision with root package name */
    public long f13977A = 0;

    /* renamed from: B, reason: collision with root package name */
    public long f13978B = 0;

    public C1180rj(Context context, Kj kj, JSONObject jSONObject, Dk dk, Gj gj, L4 l42, Nh nh, Ch ch, Qi qi, C1539zq c1539zq, E1.a aVar, Iq iq, C1046og c1046og, Rj rj, C0162a c0162a, Pi pi, Nr nr, RunnableC1496yr runnableC1496yr, Vm vm, Uk uk) {
        this.f13980a = context;
        this.f13981b = kj;
        this.f13982c = jSONObject;
        this.f13983d = dk;
        this.e = gj;
        this.f13984f = l42;
        this.g = nh;
        this.f13985h = ch;
        this.f13986i = qi;
        this.f13987j = c1539zq;
        this.f13988k = aVar;
        this.f13989l = iq;
        this.f13990m = c1046og;
        this.f13991n = rj;
        this.f13992o = c0162a;
        this.f13993p = pi;
        this.f13994q = nr;
        this.f13996s = runnableC1496yr;
        this.f13997t = vm;
        this.f13995r = uk;
    }

    public final void A(View view, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, String str, JSONObject jSONObject5, JSONObject jSONObject6, boolean z5, boolean z6) {
        boolean z7;
        boolean z8;
        List list;
        boolean z9;
        String str2;
        C0162a c0162a = this.f13992o;
        Kj kj = this.f13981b;
        JSONObject jSONObject7 = this.f13982c;
        Gj gj = this.e;
        try {
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("ad", jSONObject7);
            jSONObject8.put("asset_view_signal", jSONObject2);
            jSONObject8.put("ad_view_signal", jSONObject);
            jSONObject8.put("click_signal", jSONObject5);
            jSONObject8.put("scroll_view_signal", jSONObject3);
            jSONObject8.put("lock_screen_signal", jSONObject4);
            boolean z10 = false;
            if (((N8) kj.g.get(gj.a())) != null) {
                z7 = true;
            } else {
                z7 = false;
            }
            jSONObject8.put("has_custom_click_handler", z7);
            jSONObject8.put("provided_signals", jSONObject6);
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("asset_id", str);
            jSONObject9.put("template", gj.D());
            jSONObject9.put("view_aware_api_used", z5);
            C1119q8 c1119q8 = this.f13989l.f8780i;
            if (c1119q8 != null && c1119q8.f13778q) {
                z8 = true;
            } else {
                z8 = false;
            }
            jSONObject9.put("custom_mute_requested", z8);
            synchronized (gj) {
                list = gj.f8442f;
            }
            if (!list.isEmpty() && gj.K() != null) {
                z9 = true;
            } else {
                z9 = false;
            }
            jSONObject9.put("custom_mute_enabled", z9);
            if (this.f13991n.f9994m != null && jSONObject7.optBoolean("custom_one_point_five_click_enabled", false)) {
                jSONObject9.put("custom_one_point_five_click_eligible", true);
            }
            c0162a.getClass();
            jSONObject9.put("timestamp", System.currentTimeMillis());
            if (this.f14001x && this.f13982c.optBoolean("allow_custom_click_gesture", false)) {
                jSONObject9.put("custom_click_gesture_eligible", true);
            }
            if (z6) {
                jSONObject9.put("is_custom_click_gesture", true);
            }
            if (((N8) kj.g.get(gj.a())) != null) {
                z10 = true;
            }
            jSONObject9.put("has_custom_click_handler", z10);
            String str3 = null;
            try {
                JSONObject optJSONObject = jSONObject7.optJSONObject("tracking_urls_and_actions");
                if (optJSONObject == null) {
                    optJSONObject = new JSONObject();
                }
                str2 = this.f13984f.f9146b.g(this.f13980a, optJSONObject.optString("click_string"), view);
            } catch (Exception unused) {
                E1.k.f();
                str2 = null;
            }
            jSONObject9.put("click_signals", str2);
            C1161r7 c1161r7 = AbstractC1293u7.e4;
            B1.r rVar = B1.r.f441d;
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                jSONObject9.put("open_chrome_custom_tab", true);
            }
            if (((Boolean) rVar.f444c.a(AbstractC1293u7.M7)).booleanValue() && a2.b.f()) {
                jSONObject9.put("try_fallback_for_deep_link", true);
            }
            if (((Boolean) rVar.f444c.a(AbstractC1293u7.N7)).booleanValue() && a2.b.f()) {
                jSONObject9.put("in_app_link_handling_for_android_11_enabled", true);
            }
            jSONObject8.put("click", jSONObject9);
            JSONObject jSONObject10 = new JSONObject();
            c0162a.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            jSONObject10.put("time_from_last_touch_down", currentTimeMillis - this.f13977A);
            jSONObject10.put("time_from_last_touch", currentTimeMillis - this.f13978B);
            jSONObject8.put("touch_signal", jSONObject10);
            if (this.f13987j.f15957i0) {
                JSONObject jSONObject11 = (JSONObject) jSONObject7.get("tracking_urls_and_actions");
                if (jSONObject11 != null) {
                    str3 = jSONObject11.getString("gws_query_id");
                }
                if (str3 != null) {
                    this.f13997t.H3(str3, gj);
                }
            }
            L.n(this.f13983d.a("google.afma.nativeAds.handleClick", jSONObject8), "Error during performing handleClick");
        } catch (JSONException unused2) {
            E1.k.f();
        }
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final boolean C() {
        return this.f13982c.optBoolean("allow_custom_click_gesture", false);
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final boolean I() {
        if (b() != 0) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Ba)).booleanValue()) {
                return this.f13989l.f8780i.f13781t;
            }
            return true;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void M(String str) {
        A(null, null, null, null, null, str, null, null, false, false);
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void a(Bundle bundle) {
        if (bundle == null) {
            E1.k.d("Touch event data is null. No touch event is reported.");
            return;
        }
        if (!w("touch_reporting")) {
            E1.k.e("The ad slot cannot handle external touch events. You must be in the allow list to be able to report your touch events.");
            return;
        }
        this.f13984f.f9146b.f((int) bundle.getFloat("x"), (int) bundle.getFloat("y"), bundle.getInt("duration_ms"));
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final int b() {
        Iq iq = this.f13989l;
        if (iq.f8780i != null) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Ba)).booleanValue()) {
                return iq.f8780i.f13780s;
            }
            return 0;
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void c(View view, MotionEvent motionEvent) {
        int[] iArr = new int[2];
        if (view != null) {
            view.getLocationOnScreen(iArr);
        }
        this.f14002y = new Point(((int) motionEvent.getRawX()) - iArr[0], ((int) motionEvent.getRawY()) - iArr[1]);
        this.f13992o.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        this.f13978B = currentTimeMillis;
        if (motionEvent.getAction() == 0) {
            this.f13995r.f10463a = motionEvent;
            this.f13977A = currentTimeMillis;
            this.f14003z = this.f14002y;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        Point point = this.f14002y;
        obtain.setLocation(point.x, point.y);
        this.f13984f.f9146b.a(obtain);
        obtain.recycle();
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void d() {
        Dk dk = this.f13983d;
        synchronized (dk) {
            C1544zv c1544zv = dk.f7808m;
            if (c1544zv == null) {
                return;
            }
            Si si = new Si(7, (byte) 0);
            c1544zv.a(new Rv(0, c1544zv, si), dk.e);
            dk.f7808m = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final JSONObject e(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        Context context = this.f13980a;
        JSONObject g02 = c2.a.g0(context, map, map2, view, scaleType);
        JSONObject j02 = c2.a.j0(context, view);
        JSONObject i02 = c2.a.i0(view);
        JSONObject h02 = c2.a.h0(context, view);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("asset_view_signal", g02);
            jSONObject.put("ad_view_signal", j02);
            jSONObject.put("scroll_view_signal", i02);
            jSONObject.put("lock_screen_signal", h02);
            return jSONObject;
        } catch (JSONException unused) {
            E1.k.f();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0028  */
    @Override // com.google.android.gms.internal.ads.Jj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(View view, View view2, Map map, Map map2, boolean z5, ImageView.ScaleType scaleType, int i6) {
        boolean z6;
        boolean z7;
        JSONObject jSONObject;
        JSONObject jSONObject2 = this.f13982c;
        if (jSONObject2.optBoolean("allow_sdk_custom_click_gesture", false)) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Ba)).booleanValue()) {
                z6 = true;
                if (!z6) {
                    if (!this.f14001x) {
                        E1.k.d("Custom click reporting failed. enableCustomClickGesture is not set.");
                        return;
                    } else if (!jSONObject2.optBoolean("allow_custom_click_gesture", false)) {
                        E1.k.d("Custom click reporting failed. Ad unit id not in the allow list.");
                        return;
                    }
                }
                Context context = this.f13980a;
                JSONObject g02 = c2.a.g0(context, map, map2, view2, scaleType);
                JSONObject j02 = c2.a.j0(context, view2);
                JSONObject i02 = c2.a.i0(view2);
                z7 = z6;
                JSONObject h02 = c2.a.h0(context, view2);
                String v5 = v(view, map);
                JSONObject f0 = c2.a.f0(v5, context, this.f14003z, this.f14002y);
                if (z7) {
                    try {
                        Point point = this.f14003z;
                        Point point2 = this.f14002y;
                        try {
                            jSONObject = new JSONObject();
                            try {
                                JSONObject jSONObject3 = new JSONObject();
                                JSONObject jSONObject4 = new JSONObject();
                                if (point != null) {
                                    jSONObject3.put("x", point.x);
                                    jSONObject3.put("y", point.y);
                                }
                                if (point2 != null) {
                                    jSONObject4.put("x", point2.x);
                                    jSONObject4.put("y", point2.y);
                                }
                                jSONObject.put("start_point", jSONObject3);
                                jSONObject.put("end_point", jSONObject4);
                                jSONObject.put("duration_ms", i6);
                            } catch (Exception unused) {
                                E1.k.f();
                                jSONObject2.put("custom_click_gesture_signal", jSONObject);
                                A(view2, j02, g02, i02, h02, v5, f0, null, z5, true);
                            }
                        } catch (Exception unused2) {
                            jSONObject = null;
                        }
                        jSONObject2.put("custom_click_gesture_signal", jSONObject);
                    } catch (JSONException e) {
                        E1.k.f();
                        A1.r.f67A.g.i("FirstPartyNativeAdCore.performCustomClickGesture", e);
                    }
                }
                A(view2, j02, g02, i02, h02, v5, f0, null, z5, true);
            }
        }
        z6 = false;
        if (!z6) {
        }
        Context context2 = this.f13980a;
        JSONObject g022 = c2.a.g0(context2, map, map2, view2, scaleType);
        JSONObject j022 = c2.a.j0(context2, view2);
        JSONObject i022 = c2.a.i0(view2);
        z7 = z6;
        JSONObject h022 = c2.a.h0(context2, view2);
        String v52 = v(view, map);
        JSONObject f02 = c2.a.f0(v52, context2, this.f14003z, this.f14002y);
        if (z7) {
        }
        A(view2, j022, g022, i022, h022, v52, f02, null, z5, true);
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void g() {
        View view;
        if (this.f13982c.optBoolean("custom_one_point_five_click_enabled", false)) {
            Rj rj = this.f13991n;
            if (rj.f9994m != null && rj.f9997p != null) {
                rj.f9996o = null;
                rj.f9997p = null;
                WeakReference weakReference = rj.f9998q;
                if (weakReference != null && (view = (View) weakReference.get()) != null) {
                    view.setClickable(false);
                    view.setOnClickListener(null);
                    rj.f9998q = null;
                }
                try {
                    X8 x8 = rj.f9994m;
                    x8.s2(x8.Q(), 2);
                } catch (RemoteException e) {
                    E1.k.i("#007 Could not call remote method.", e);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void h(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        Context context = this.f13980a;
        y(c2.a.j0(context, view), c2.a.g0(context, map, map2, view, scaleType), c2.a.i0(view), c2.a.h0(context, view), u(view), null, c2.a.k0(context, this.f13987j));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    @Override // com.google.android.gms.internal.ads.Jj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Bundle bundle) {
        JSONObject g;
        if (!w("impression_reporting")) {
            E1.k.e("The ad slot cannot handle external impression events. You must be in the allow list to be able to report your impression events.");
            return false;
        }
        E1.f fVar = C0035p.f435f.f436a;
        fVar.getClass();
        String str = null;
        if (bundle != null) {
            try {
                g = fVar.g(bundle);
            } catch (JSONException unused) {
                E1.k.f();
            }
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.xa)).booleanValue()) {
                str = u(null);
            }
            return y(null, null, null, null, str, g, false);
        }
        g = null;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.xa)).booleanValue()) {
        }
        return y(null, null, null, null, str, g, false);
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void j(InterfaceC0014e0 interfaceC0014e0) {
        B1.F0 f0;
        try {
            if (this.f14000w) {
                return;
            }
            RunnableC1496yr runnableC1496yr = this.f13996s;
            Nr nr = this.f13994q;
            if (interfaceC0014e0 == null) {
                Gj gj = this.e;
                synchronized (gj) {
                    f0 = gj.g;
                }
                if (f0 != null) {
                    this.f14000w = true;
                    nr.a(gj.K().f315l, runnableC1496yr);
                    z();
                    return;
                }
            }
            this.f14000w = true;
            nr.a(interfaceC0014e0.c(), runnableC1496yr);
            z();
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void k(View view) {
        if (!this.f13982c.optBoolean("custom_one_point_five_click_enabled", false)) {
            E1.k.h("setClickConfirmingView: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
        } else {
            if (view == null) {
                return;
            }
            Rj rj = this.f13991n;
            view.setOnClickListener(rj);
            view.setClickable(true);
            rj.f9998q = new WeakReference(view);
        }
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void l(X8 x8) {
        if (!this.f13982c.optBoolean("custom_one_point_five_click_enabled", false)) {
            E1.k.h("setUnconfirmedClickListener: Your account need to be in the allow list to use this feature.\nContact your account manager for more information.");
            return;
        }
        Rj rj = this.f13991n;
        rj.f9994m = x8;
        C0812j9 c0812j9 = rj.f9995n;
        Dk dk = rj.f9992k;
        if (c0812j9 != null) {
            dk.d("/unconfirmedClick", c0812j9);
        }
        C0812j9 c0812j92 = new C0812j9(3, rj, x8);
        rj.f9995n = c0812j92;
        dk.c("/unconfirmedClick", c0812j92);
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void m(View view, Map map, Map map2, Yj yj, Yj yj2) {
        this.f14002y = new Point();
        this.f14003z = new Point();
        if (!this.f13999v) {
            this.f13993p.i1(view);
            this.f13999v = true;
        }
        view.setOnTouchListener(yj);
        view.setClickable(true);
        view.setOnClickListener(yj2);
        C1046og c1046og = this.f13990m;
        c1046og.getClass();
        c1046og.f13409t = new WeakReference(this);
        boolean l02 = c2.a.l0(this.f13988k.f1052m);
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                View view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (view2 != null) {
                    if (l02) {
                        view2.setOnTouchListener(yj);
                    }
                    view2.setClickable(true);
                    view2.setOnClickListener(yj2);
                }
            }
        }
        if (map2 != null) {
            Iterator it2 = map2.entrySet().iterator();
            while (it2.hasNext()) {
                View view3 = (View) ((WeakReference) ((Map.Entry) it2.next()).getValue()).get();
                if (view3 != null) {
                    if (l02) {
                        view3.setOnTouchListener(yj);
                    }
                    view3.setClickable(false);
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void n(View view) {
        this.f14002y = new Point();
        this.f14003z = new Point();
        if (view != null) {
            Pi pi = this.f13993p;
            synchronized (pi) {
                if (pi.f9737m.containsKey(view)) {
                    ((F5) pi.f9737m.get(view)).f8147v.remove(pi);
                    pi.f9737m.remove(view);
                }
            }
        }
        this.f13999v = false;
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void o(C0010c0 c0010c0) {
        this.f13979C = c0010c0;
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void p() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ad", this.f13982c);
            L.n(this.f13983d.a("google.afma.nativeAds.handleDownloadedImpression", jSONObject), "Error during performing handleDownloadedImpression");
        } catch (JSONException unused) {
            E1.k.f();
        }
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final JSONObject q(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        JSONObject e = e(view, map, map2, scaleType);
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.f14001x && this.f13982c.optBoolean("allow_custom_click_gesture", false)) {
                jSONObject.put("custom_click_gesture_eligible", true);
            }
            if (e != null) {
                jSONObject.put("nas", e);
                return jSONObject;
            }
        } catch (JSONException unused) {
            E1.k.f();
        }
        return jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void r(View view, View view2, Map map, Map map2, boolean z5, ImageView.ScaleType scaleType) {
        View view3;
        Context context = this.f13980a;
        JSONObject g02 = c2.a.g0(context, map, map2, view2, scaleType);
        JSONObject j02 = c2.a.j0(context, view2);
        JSONObject i02 = c2.a.i0(view2);
        JSONObject h02 = c2.a.h0(context, view2);
        String v5 = v(view, map);
        JSONObject f0 = c2.a.f0(v5, context, this.f14003z, this.f14002y);
        if (true == ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14633m3)).booleanValue()) {
            view3 = view2;
        } else {
            view3 = view;
        }
        A(view3, j02, g02, i02, h02, v5, f0, null, z5, false);
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void s() {
        y(null, null, null, null, null, null, false);
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void t(Bundle bundle) {
        String str;
        if (bundle == null) {
            E1.k.d("Click data is null. No click is reported.");
            return;
        }
        if (!w("click_reporting")) {
            E1.k.e("The ad slot cannot handle external click events. You must be part of the allow list to be able to report your click events.");
            return;
        }
        Bundle bundle2 = bundle.getBundle("click_signal");
        JSONObject jSONObject = null;
        if (bundle2 != null) {
            str = bundle2.getString("asset_id");
        } else {
            str = null;
        }
        E1.f fVar = C0035p.f435f.f436a;
        fVar.getClass();
        try {
            jSONObject = fVar.g(bundle);
        } catch (JSONException unused) {
            E1.k.f();
        }
        A(null, null, null, null, null, str, null, jSONObject, false, false);
    }

    public final String u(View view) {
        if (!((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14592f3)).booleanValue()) {
            return null;
        }
        try {
            return this.f13984f.f9146b.d(this.f13980a, view, null);
        } catch (Exception unused) {
            E1.k.e("Exception getting data.");
            return null;
        }
    }

    public final String v(View view, Map map) {
        if (map != null && view != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (view.equals((View) ((WeakReference) entry.getValue()).get())) {
                    return (String) entry.getKey();
                }
            }
        }
        int D5 = this.e.D();
        if (D5 != 1) {
            if (D5 != 2) {
                if (D5 != 6) {
                    return null;
                }
                return "3099";
            }
            return "2099";
        }
        return "1099";
    }

    public final boolean w(String str) {
        JSONObject optJSONObject = this.f13982c.optJSONObject("allow_pub_event_reporting");
        if (optJSONObject == null || !optJSONObject.optBoolean(str, false)) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.Jj
    public final void x() {
        this.f14001x = true;
    }

    public final boolean y(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, String str, JSONObject jSONObject5, boolean z5) {
        Context context = this.f13980a;
        try {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("ad", this.f13982c);
            jSONObject6.put("asset_view_signal", jSONObject2);
            jSONObject6.put("ad_view_signal", jSONObject);
            jSONObject6.put("scroll_view_signal", jSONObject3);
            jSONObject6.put("lock_screen_signal", jSONObject4);
            jSONObject6.put("provided_signals", jSONObject5);
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14592f3)).booleanValue()) {
                jSONObject6.put("view_signals", str);
            }
            jSONObject6.put("policy_validator_enabled", z5);
            JSONObject jSONObject7 = new JSONObject();
            com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            try {
                int i6 = displayMetrics.widthPixels;
                C0035p c0035p = C0035p.f435f;
                jSONObject7.put("width", c0035p.f436a.e(context, i6));
                jSONObject7.put("height", c0035p.f436a.e(context, displayMetrics.heightPixels));
            } catch (JSONException unused) {
                jSONObject7 = null;
            }
            jSONObject6.put("screen", jSONObject7);
            boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.I7)).booleanValue();
            Dk dk = this.f13983d;
            if (booleanValue) {
                dk.c("/clickRecorded", new C1137qj(this, 1));
            } else {
                dk.c("/logScionEvent", new C1137qj(this, 0));
            }
            dk.c("/nativeImpression", new C1137qj(this, 2));
            L.n(dk.a("google.afma.nativeAds.handleImpression", jSONObject6), "Error during performing handleImpression");
            if (!this.f13998u) {
                this.f13998u = A1.r.f67A.f78m.l(context, this.f13988k.f1050k, this.f13987j.f15919C.toString(), this.f13989l.f8778f);
                return true;
            }
            return true;
        } catch (JSONException unused2) {
            E1.k.f();
            return false;
        }
    }

    public final void z() {
        try {
            C0010c0 c0010c0 = this.f13979C;
            if (c0010c0 != null) {
                c0010c0.s2(c0010c0.Q(), 1);
            }
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }
}
