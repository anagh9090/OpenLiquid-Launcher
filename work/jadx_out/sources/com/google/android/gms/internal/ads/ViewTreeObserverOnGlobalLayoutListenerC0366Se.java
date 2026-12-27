package com.google.android.gms.internal.ads;

import B1.C0035p;
import B1.InterfaceC0005a;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Se */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC0366Se extends WebView implements DownloadListener, ViewTreeObserver.OnGlobalLayoutListener, InterfaceC0306Ie {

    /* renamed from: l0 */
    public static final /* synthetic */ int f10151l0 = 0;

    /* renamed from: A */
    public C0485bn f10152A;

    /* renamed from: B */
    public I2.F f10153B;

    /* renamed from: C */
    public final String f10154C;

    /* renamed from: D */
    public boolean f10155D;

    /* renamed from: E */
    public boolean f10156E;

    /* renamed from: F */
    public boolean f10157F;

    /* renamed from: G */
    public boolean f10158G;

    /* renamed from: H */
    public Boolean f10159H;

    /* renamed from: I */
    public boolean f10160I;

    /* renamed from: J */
    public final String f10161J;

    /* renamed from: K */
    public BinderC0378Ue f10162K;

    /* renamed from: L */
    public boolean f10163L;

    /* renamed from: M */
    public boolean f10164M;

    /* renamed from: N */
    public InterfaceC1075p8 f10165N;

    /* renamed from: O */
    public ViewTreeObserverOnGlobalLayoutListenerC1225sk f10166O;

    /* renamed from: P */
    public T5 f10167P;

    /* renamed from: Q */
    public int f10168Q;

    /* renamed from: R */
    public int f10169R;

    /* renamed from: S */
    public C1425x7 f10170S;

    /* renamed from: T */
    public final C1425x7 f10171T;

    /* renamed from: U */
    public C1425x7 f10172U;

    /* renamed from: V */
    public final C1049oj f10173V;

    /* renamed from: W */
    public int f10174W;

    /* renamed from: a0 */
    public D1.b f10175a0;

    /* renamed from: b0 */
    public boolean f10176b0;

    /* renamed from: c0 */
    public final com.google.android.gms.ads.internal.util.D f10177c0;

    /* renamed from: d0 */
    public int f10178d0;

    /* renamed from: e0 */
    public int f10179e0;
    public int f0;

    /* renamed from: g0 */
    public int f10180g0;

    /* renamed from: h0 */
    public HashMap f10181h0;

    /* renamed from: i0 */
    public final WindowManager f10182i0;

    /* renamed from: j0 */
    public final C1073p6 f10183j0;

    /* renamed from: k */
    public final C0477bf f10184k;

    /* renamed from: k0 */
    public boolean f10185k0;

    /* renamed from: l */
    public final L4 f10186l;

    /* renamed from: m */
    public final Jq f10187m;

    /* renamed from: n */
    public final F7 f10188n;

    /* renamed from: o */
    public final E1.a f10189o;

    /* renamed from: p */
    public Yi f10190p;

    /* renamed from: q */
    public final m2.h f10191q;

    /* renamed from: r */
    public final DisplayMetrics f10192r;

    /* renamed from: s */
    public final float f10193s;

    /* renamed from: t */
    public C1539zq f10194t;

    /* renamed from: u */
    public Bq f10195u;

    /* renamed from: v */
    public boolean f10196v;

    /* renamed from: w */
    public boolean f10197w;

    /* renamed from: x */
    public C0390We f10198x;

    /* renamed from: y */
    public D1.b f10199y;

    /* renamed from: z */
    public C0528cn f10200z;

    public ViewTreeObserverOnGlobalLayoutListenerC0366Se(C0477bf c0477bf, I2.F f6, String str, boolean z5, L4 l42, F7 f7, E1.a aVar, Yi yi, m2.h hVar, C1073p6 c1073p6, C1539zq c1539zq, Bq bq, Jq jq) {
        super(c0477bf);
        Bq bq2;
        String str2;
        Q0.j c6;
        this.f10196v = false;
        this.f10197w = false;
        this.f10160I = true;
        this.f10161J = "";
        this.f10178d0 = -1;
        this.f10179e0 = -1;
        this.f0 = -1;
        this.f10180g0 = -1;
        this.f10184k = c0477bf;
        this.f10153B = f6;
        this.f10154C = str;
        this.f10157F = z5;
        this.f10186l = l42;
        this.f10187m = jq;
        this.f10188n = f7;
        this.f10189o = aVar;
        this.f10190p = yi;
        this.f10191q = hVar;
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        this.f10182i0 = windowManager;
        com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        this.f10192r = displayMetrics;
        this.f10193s = displayMetrics.density;
        this.f10183j0 = c1073p6;
        this.f10194t = c1539zq;
        this.f10195u = bq;
        this.f10177c0 = new com.google.android.gms.ads.internal.util.D(c0477bf.f11478a, this, this);
        this.f10185k0 = false;
        setBackgroundColor(0);
        WebSettings settings = getSettings();
        settings.setAllowFileAccess(false);
        try {
            settings.setJavaScriptEnabled(true);
        } catch (NullPointerException unused) {
            E1.k.f();
        }
        settings.setSavePassword(false);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        C1161r7 c1161r7 = AbstractC1293u7.Ga;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            settings.setMixedContentMode(1);
        } else {
            settings.setMixedContentMode(2);
        }
        A1.r rVar2 = A1.r.f67A;
        settings.setUserAgentString(rVar2.f70c.w(c0477bf, aVar.f1050k));
        Context context = getContext();
        com.bumptech.glide.d.l0(context, new K1.p(2, settings, context));
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMediaPlaybackRequiresUserGesture(false);
        setDownloadListener(this);
        s0();
        addJavascriptInterface(new C0384Ve(this, new O4(22, this)), "googleAdsJsInterface");
        removeJavascriptInterface("accessibility");
        removeJavascriptInterface("accessibilityTraversal");
        C1049oj c1049oj = this.f10173V;
        if (c1049oj != null && (c6 = rVar2.g.c()) != null) {
            ((ArrayBlockingQueue) c6.f2692a).offer((C1513z7) c1049oj.f13420m);
        }
        C1513z7 c1513z7 = new C1513z7(this.f10154C);
        C1049oj c1049oj2 = new C1049oj(c1513z7);
        this.f10173V = c1049oj2;
        synchronized (c1513z7.f15746c) {
        }
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14446G1)).booleanValue() && (bq2 = this.f10195u) != null && (str2 = bq2.f7398b) != null) {
            c1513z7.b("gqi", str2);
        }
        C1425x7 d6 = C1513z7.d();
        this.f10171T = d6;
        ((HashMap) c1049oj2.f13419l).put("native:view_create", d6);
        this.f10172U = null;
        this.f10170S = null;
        if (E1.g.f1067m == null) {
            E1.g.f1067m = new E1.g();
        }
        E1.g gVar = E1.g.f1067m;
        gVar.getClass();
        com.google.android.gms.ads.internal.util.E.k("Updating user agent.");
        String defaultUserAgent = WebSettings.getDefaultUserAgent(c0477bf);
        if (!defaultUserAgent.equals(gVar.f1069l)) {
            if (T1.i.a(c0477bf) == null) {
                c0477bf.getSharedPreferences("admob_user_agent", 0).edit().putString("user_agent", WebSettings.getDefaultUserAgent(c0477bf)).apply();
            }
            gVar.f1069l = defaultUserAgent;
        }
        com.google.android.gms.ads.internal.util.E.k("User agent is updated.");
        rVar2.g.f15161j.incrementAndGet();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized T5 A() {
        return this.f10167P;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized boolean A0() {
        return this.f10168Q > 0;
    }

    @Override // A1.k
    public final synchronized void B() {
        Yi yi = this.f10190p;
        if (yi != null) {
            yi.B();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void B0(InterfaceC1075p8 interfaceC1075p8) {
        this.f10165N = interfaceC1075p8;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void C(D1.c cVar, boolean z5, boolean z6) {
        this.f10198x.t0(cVar, z5, z6);
    }

    @Override // com.google.android.gms.internal.ads.E5
    public final void C0(D5 d52) {
        boolean z5;
        synchronized (this) {
            z5 = d52.f7601j;
            this.f10163L = z5;
        }
        G0(z5);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void D(boolean z5) {
        this.f10160I = z5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final boolean D0() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void E(C1539zq c1539zq, Bq bq) {
        this.f10194t = c1539zq;
        this.f10195u = bq;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized String E0() {
        return this.f10154C;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void F(int i6, boolean z5, boolean z6) {
        boolean z7;
        InterfaceC0005a interfaceC0005a;
        Ri ri;
        Vm vm;
        InterfaceC0005a interfaceC0005a2;
        Ri ri2;
        int i7;
        boolean z8;
        C0390We c0390We = this.f10198x;
        C0354Qe c0354Qe = c0390We.f10820k;
        boolean O5 = C0390We.O(c0354Qe.f9850k.p0(), c0354Qe);
        boolean z9 = false;
        boolean z10 = true;
        if (O5 || !z6) {
            z7 = O5;
        } else {
            z7 = O5;
            z10 = false;
        }
        if (z7) {
            interfaceC0005a = null;
        } else {
            interfaceC0005a = c0390We.f10824o;
        }
        boolean z11 = z10;
        D1.j jVar = c0390We.f10825p;
        D1.a aVar = c0390We.f10808D;
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = c0354Qe.f9850k;
        E1.a aVar2 = viewTreeObserverOnGlobalLayoutListenerC0366Se.f10189o;
        if (z11) {
            ri = null;
        } else {
            ri = c0390We.f10830u;
        }
        C1539zq c1539zq = viewTreeObserverOnGlobalLayoutListenerC0366Se.f10194t;
        if (c1539zq != null) {
            z9 = c1539zq.f15957i0;
        }
        if (z9) {
            vm = c0390We.f10818N;
            i7 = i6;
            ri2 = ri;
            z8 = z5;
            interfaceC0005a2 = interfaceC0005a;
        } else {
            vm = null;
            interfaceC0005a2 = interfaceC0005a;
            ri2 = ri;
            i7 = i6;
            z8 = z5;
        }
        c0390We.z0(new AdOverlayInfoParcel(interfaceC0005a2, jVar, aVar, c0354Qe, z8, i7, aVar2, ri2, vm));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void F0(int i6) {
        this.f10174W = i6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized D1.b G() {
        return this.f10175a0;
    }

    public final void G0(boolean z5) {
        String str;
        HashMap hashMap = new HashMap();
        if (true != z5) {
            str = "0";
        } else {
            str = "1";
        }
        hashMap.put("isVisible", str);
        a("onAdVisibilityChanged", hashMap);
    }

    public final synchronized void H(String str) {
        if (!N()) {
            evaluateJavascript(str, null);
        } else {
            E1.k.h("#004 The webview is destroyed. Ignoring action.");
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void H0(boolean z5) {
        D1.b bVar;
        int i6 = this.f10168Q;
        int i7 = 1;
        if (true != z5) {
            i7 = -1;
        }
        int i8 = i6 + i7;
        this.f10168Q = i8;
        if (i8 <= 0 && (bVar = this.f10199y) != null) {
            bVar.n1();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void I(int i6) {
        D1.b bVar = this.f10199y;
        if (bVar != null) {
            bVar.G3(i6);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void I0(ViewTreeObserverOnGlobalLayoutListenerC1225sk viewTreeObserverOnGlobalLayoutListenerC1225sk) {
        this.f10166O = viewTreeObserverOnGlobalLayoutListenerC1225sk;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final /* synthetic */ C0390We J() {
        return this.f10198x;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void J0(C0528cn c0528cn) {
        this.f10200z = c0528cn;
    }

    public final void K(String str) {
        if (r() == null) {
            synchronized (this) {
                Boolean f6 = A1.r.f67A.g.f();
                this.f10159H = f6;
                if (f6 == null) {
                    try {
                        evaluateJavascript("(function(){})()", null);
                        k0(Boolean.TRUE);
                    } catch (IllegalStateException unused) {
                        k0(Boolean.FALSE);
                    }
                }
            }
        }
        if (r().booleanValue()) {
            H(str);
        } else {
            f0("javascript:".concat(str));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void K0(String str, InterfaceC0944m9 interfaceC0944m9) {
        C0390We c0390We = this.f10198x;
        if (c0390We != null) {
            c0390We.a(str, interfaceC0944m9);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final View L() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void L0(String str, String str2) {
        C0390We c0390We = this.f10198x;
        C0354Qe c0354Qe = c0390We.f10820k;
        c0390We.z0(new AdOverlayInfoParcel(c0354Qe, c0354Qe.f9850k.f10189o, str, str2, c0390We.f10818N));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void M(C0485bn c0485bn) {
        this.f10152A = c0485bn;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final ArrayList M0() {
        return new ArrayList();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized boolean N() {
        return this.f10156E;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void N0(boolean z5) {
        D1.b bVar = this.f10199y;
        if (bVar != null) {
            bVar.M3(this.f10198x.l(), z5);
        } else {
            this.f10155D = z5;
        }
    }

    public final /* synthetic */ void O(String str, ValueCallback valueCallback) {
        super.evaluateJavascript(str, valueCallback);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void O0(D1.b bVar) {
        this.f10175a0 = bVar;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized I2.F P() {
        return this.f10153B;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void P0(I2.F f6) {
        this.f10153B = f6;
        requestLayout();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void Q(boolean z5, int i6, String str, boolean z6, boolean z7) {
        boolean z8;
        InterfaceC0005a interfaceC0005a;
        C0318Ke c0318Ke;
        Ri ri;
        Vm vm;
        int i7;
        boolean z9;
        E1.a aVar;
        String str2;
        C0390We c0390We = this.f10198x;
        C0354Qe c0354Qe = c0390We.f10820k;
        boolean p02 = c0354Qe.f9850k.p0();
        boolean O5 = C0390We.O(p02, c0354Qe);
        boolean z10 = true;
        if (O5 || !z6) {
            z8 = p02;
        } else {
            z8 = p02;
            z10 = false;
        }
        if (O5) {
            interfaceC0005a = null;
        } else {
            interfaceC0005a = c0390We.f10824o;
        }
        if (z8) {
            c0318Ke = null;
        } else {
            c0318Ke = new C0318Ke(c0354Qe, c0390We.f10825p);
        }
        boolean z11 = z10;
        InterfaceC0638f9 interfaceC0638f9 = c0390We.f10828s;
        C0318Ke c0318Ke2 = c0318Ke;
        boolean z12 = false;
        InterfaceC0682g9 interfaceC0682g9 = c0390We.f10829t;
        D1.a aVar2 = c0390We.f10808D;
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = c0354Qe.f9850k;
        E1.a aVar3 = viewTreeObserverOnGlobalLayoutListenerC0366Se.f10189o;
        if (z11) {
            ri = null;
        } else {
            ri = c0390We.f10830u;
        }
        C1539zq c1539zq = viewTreeObserverOnGlobalLayoutListenerC0366Se.f10194t;
        if (c1539zq != null) {
            z12 = c1539zq.f15957i0;
        }
        if (z12) {
            vm = c0390We.f10818N;
            str2 = str;
            z9 = z7;
            aVar = aVar3;
            i7 = i6;
        } else {
            vm = null;
            i7 = i6;
            z9 = z7;
            aVar = aVar3;
            str2 = str;
        }
        c0390We.z0(new AdOverlayInfoParcel(interfaceC0005a, c0318Ke2, interfaceC0638f9, interfaceC0682g9, aVar2, c0354Qe, z5, i7, str2, aVar, ri, vm, z9));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized boolean Q0() {
        return this.f10160I;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized InterfaceC1075p8 R() {
        return this.f10165N;
    }

    public final synchronized void R0() {
        try {
            if (this.f10158G) {
                setLayerType(0, null);
            }
            this.f10158G = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final Jq S() {
        return this.f10187m;
    }

    public final synchronized void S0() {
        try {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.na)).booleanValue()) {
                com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0342Oe(this, 1));
            } else {
                super.loadUrl("about:blank");
            }
        } catch (Throwable th) {
            A1.r.f67A.g.i("AdWebViewImpl.loadUrlUnsafe", th);
            E1.k.j(5);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final W2.a T() {
        F7 f7 = this.f10188n;
        if (f7 == null) {
            return Tv.f10353l;
        }
        return (Ov) At.a0(Ov.r(Tv.f10353l), ((Long) U7.f10383c.t()).longValue(), TimeUnit.MILLISECONDS, f7.f8152c);
    }

    public final synchronized void T0() {
        try {
            HashMap hashMap = this.f10181h0;
            if (hashMap != null) {
                Iterator it = hashMap.values().iterator();
                while (it.hasNext()) {
                    ((AbstractC1088pe) it.next()).g();
                }
            }
            this.f10181h0 = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final /* synthetic */ void U(String str) {
        super.loadUrl(str);
    }

    public final synchronized String U0() {
        return this.f10161J;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void V() {
        setBackgroundColor(0);
    }

    public final synchronized AbstractC1088pe V0(String str) {
        HashMap hashMap = this.f10181h0;
        if (hashMap == null) {
            return null;
        }
        return (AbstractC1088pe) hashMap.get(str);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized C0485bn W() {
        return this.f10152A;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void X(long j6, boolean z5) {
        String str;
        HashMap hashMap = new HashMap(2);
        if (true != z5) {
            str = "0";
        } else {
            str = "1";
        }
        hashMap.put("success", str);
        hashMap.put("duration", Long.toString(j6));
        a("onCacheAccessComplete", hashMap);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void Y(Context context) {
        C0477bf c0477bf = this.f10184k;
        c0477bf.setBaseContext(context);
        this.f10177c0.f6963f = c0477bf.f11478a;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized D1.b Z() {
        return this.f10199y;
    }

    @Override // com.google.android.gms.internal.ads.R9
    public final void a(String str, Map map) {
        try {
            b(str, C0035p.f435f.f436a.h(map));
        } catch (JSONException unused) {
            E1.k.h("Could not convert parameters to JSON.");
        }
    }

    public final /* synthetic */ void a0() {
        super.loadUrl("about:blank");
    }

    @Override // com.google.android.gms.internal.ads.R9
    public final void b(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String jSONObject2 = jSONObject.toString();
        StringBuilder sb = new StringBuilder("(window.AFMA_ReceiveMessage || function() {})('");
        sb.append(str);
        sb.append("',");
        sb.append(jSONObject2);
        sb.append(");");
        E1.k.d("Dispatching AFMA event: ".concat(sb.toString()));
        K(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void b0() {
        if (this.f10170S == null) {
            C1049oj c1049oj = this.f10173V;
            L.s((C1513z7) c1049oj.f13420m, this.f10171T, "aes2");
            C1425x7 d6 = C1513z7.d();
            this.f10170S = d6;
            ((HashMap) c1049oj.f13419l).put("native:view_show", d6);
        }
        HashMap hashMap = new HashMap(1);
        hashMap.put("version", this.f10189o.f1050k);
        a("onshow", hashMap);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized int c() {
        return this.f10174W;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void c0() {
        ViewTreeObserverOnGlobalLayoutListenerC1225sk viewTreeObserverOnGlobalLayoutListenerC1225sk = this.f10166O;
        if (viewTreeObserverOnGlobalLayoutListenerC1225sk != null) {
            com.google.android.gms.ads.internal.util.J.f6997l.post(new G4(27, viewTreeObserverOnGlobalLayoutListenerC1225sk));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final Activity d() {
        return this.f10184k.f11478a;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized boolean d0() {
        return this.f10155D;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0041 A[Catch: all -> 0x0059, TryCatch #0 {all -> 0x0059, blocks: (B:3:0x0001, B:6:0x001b, B:9:0x004a, B:11:0x004e, B:12:0x005b, B:17:0x0074, B:19:0x0093, B:22:0x00a2, B:25:0x0028, B:27:0x002c, B:32:0x0041, B:33:0x0048, B:34:0x0033, B:36:0x0039, B:37:0x0006, B:39:0x0010), top: B:2:0x0001 }] */
    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.InterfaceC0306Ie
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void destroy() {
        Q0.j c6;
        View decorView;
        ViewTreeObserver viewTreeObserver;
        try {
            C1049oj c1049oj = this.f10173V;
            if (c1049oj != null && (c6 = A1.r.f67A.g.c()) != null) {
                ((ArrayBlockingQueue) c6.f2692a).offer((C1513z7) c1049oj.f13420m);
            }
            com.google.android.gms.ads.internal.util.D d6 = this.f10177c0;
            d6.f6961c = false;
            Activity activity = (Activity) d6.f6963f;
            if (activity != null && d6.f6959a) {
                Window window = activity.getWindow();
                if (window != null && (decorView = window.getDecorView()) != null) {
                    viewTreeObserver = decorView.getViewTreeObserver();
                    if (viewTreeObserver != null) {
                        viewTreeObserver.removeOnGlobalLayoutListener((ViewTreeObserverOnGlobalLayoutListenerC0366Se) d6.e);
                    }
                    d6.f6959a = false;
                }
                viewTreeObserver = null;
                if (viewTreeObserver != null) {
                }
                d6.f6959a = false;
            }
            D1.b bVar = this.f10199y;
            if (bVar != null) {
                bVar.b();
                this.f10199y.o();
                this.f10199y = null;
            }
            this.f10200z = null;
            this.f10152A = null;
            this.f10198x.n0();
            this.f10167P = null;
            this.f10190p = null;
            setOnClickListener(null);
            setOnTouchListener(null);
            if (this.f10156E) {
                return;
            }
            A1.r.f67A.f90y.c(this);
            T0();
            this.f10156E = true;
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.P9)).booleanValue()) {
                com.google.android.gms.ads.internal.util.E.k("Initiating WebView self destruct sequence in 3...");
                com.google.android.gms.ads.internal.util.E.k("Loading blank page in WebView, 2...");
                S0();
            } else {
                com.google.android.gms.ads.internal.util.E.k("Destroying the WebView immediately...");
                p();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized C0528cn e0() {
        return this.f10200z;
    }

    @Override // android.webkit.WebView
    public final synchronized void evaluateJavascript(String str, ValueCallback valueCallback) {
        if (N()) {
            E1.k.i("#004 The webview is destroyed. Ignoring action.", null);
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
                return;
            }
            return;
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Q9)).booleanValue() && Looper.getMainLooper().getThread() != Thread.currentThread()) {
            AbstractC0257Bd.e.a(new RunnableC1022o(this, str, valueCallback, 4));
        } else {
            super.evaluateJavascript(str, valueCallback);
        }
    }

    public final synchronized void f0(String str) {
        if (!N()) {
            loadUrl(str);
        } else {
            E1.k.h("#004 The webview is destroyed. Ignoring action.");
        }
    }

    public final void finalize() {
        try {
            synchronized (this) {
                try {
                    if (!this.f10156E) {
                        this.f10198x.n0();
                        A1.r.f67A.f90y.c(this);
                        T0();
                        t0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } finally {
            super.finalize();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final int g() {
        return getMeasuredWidth();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final L4 g0() {
        return this.f10186l;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final int h() {
        return getMeasuredHeight();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final Context h0() {
        return this.f10184k.f11480c;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final m2.h i() {
        return this.f10191q;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final Bq i0() {
        return this.f10195u;
    }

    @Override // A1.k
    public final synchronized void j() {
        Yi yi = this.f10190p;
        if (yi != null) {
            yi.j();
        }
    }

    @Override // com.google.android.gms.internal.ads.Ri
    public final void j0() {
        C0390We c0390We = this.f10198x;
        if (c0390We != null) {
            c0390We.j0();
        }
    }

    public final void k0(Boolean bool) {
        synchronized (this) {
            this.f10159H = bool;
        }
        A1.r.f67A.g.k(bool);
    }

    @Override // com.google.android.gms.internal.ads.W9
    public final void l(String str, JSONObject jSONObject) {
        r0(str, jSONObject.toString());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void l0(String str, InterfaceC0944m9 interfaceC0944m9) {
        C0390We c0390We = this.f10198x;
        if (c0390We != null) {
            synchronized (c0390We.f10823n) {
                try {
                    List list = (List) c0390We.f10822m.get(str);
                    if (list == null) {
                        return;
                    }
                    list.remove(interfaceC0944m9);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void loadData(String str, String str2, String str3) {
        if (!N()) {
            super.loadData(str, str2, str3);
        } else {
            E1.k.h("#004 The webview is destroyed. Ignoring action.");
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        try {
            try {
                if (!N()) {
                    super.loadDataWithBaseURL(str, str2, str3, str4, str5);
                } else {
                    E1.k.h("#004 The webview is destroyed. Ignoring action.");
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void loadUrl(String str) {
        if (!N()) {
            try {
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.na)).booleanValue()) {
                    com.google.android.gms.ads.internal.util.J.f6997l.post(new Rv(16, this, str));
                    return;
                } else {
                    super.loadUrl(str);
                    return;
                }
            } catch (Throwable th) {
                A1.r.f67A.g.i("AdWebViewImpl.loadUrl", th);
                E1.k.j(5);
                return;
            }
        }
        E1.k.h("#004 The webview is destroyed. Ignoring action.");
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final E1.a m() {
        return this.f10189o;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final WebView m0() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final C0431ad n() {
        return null;
    }

    public final boolean n0() {
        int i6;
        int i7;
        boolean z5 = false;
        if (this.f10198x.l() || this.f10198x.p()) {
            E1.f fVar = C0035p.f435f.f436a;
            DisplayMetrics displayMetrics = this.f10192r;
            int round = Math.round(displayMetrics.widthPixels / displayMetrics.density);
            int round2 = Math.round(displayMetrics.heightPixels / displayMetrics.density);
            Activity activity = this.f10184k.f11478a;
            if (activity != null && activity.getWindow() != null) {
                com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                int[] m5 = com.google.android.gms.ads.internal.util.J.m(activity);
                i6 = Math.round(m5[0] / displayMetrics.density);
                i7 = Math.round(m5[1] / displayMetrics.density);
            } else {
                i6 = round;
                i7 = round2;
            }
            int i8 = this.f10179e0;
            if (i8 != round || this.f10178d0 != round2 || this.f0 != i6 || this.f10180g0 != i7) {
                if (i8 != round || this.f10178d0 != round2) {
                    z5 = true;
                }
                this.f10179e0 = round;
                this.f10178d0 = round2;
                this.f0 = i6;
                this.f10180g0 = i7;
                new C0339Ob(8, this, "").r(round, round2, i6, i7, displayMetrics.density, this.f10182i0.getDefaultDisplay().getRotation());
                return z5;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final C1049oj o() {
        return this.f10173V;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void o0(boolean z5) {
        String str;
        try {
            boolean z6 = this.f10157F;
            this.f10157F = z5;
            s0();
            if (z5 != z6) {
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14461J)).booleanValue()) {
                    if (!this.f10153B.b()) {
                    }
                }
                if (true != z5) {
                    str = "default";
                } else {
                    str = "expanded";
                }
                try {
                    b("onStateChanged", new JSONObject().put("state", str));
                } catch (JSONException unused) {
                    E1.k.f();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final synchronized void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            boolean z5 = true;
            if (!N()) {
                com.google.android.gms.ads.internal.util.D d6 = this.f10177c0;
                d6.f6960b = true;
                if (d6.f6961c) {
                    d6.f();
                }
            }
            if (this.f10185k0) {
                onResume();
                this.f10185k0 = false;
            }
            boolean z6 = this.f10163L;
            C0390We c0390We = this.f10198x;
            if (c0390We != null && c0390We.p()) {
                if (!this.f10164M) {
                    this.f10198x.U();
                    this.f10198x.a0();
                    this.f10164M = true;
                }
                n0();
            } else {
                z5 = z6;
            }
            G0(z5);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x0008, B:8:0x0013, B:10:0x0017, B:15:0x002c, B:16:0x0033, B:17:0x001e, B:19:0x0024, B:20:0x0038, B:22:0x003f, B:24:0x0043, B:26:0x0049, B:28:0x004f, B:30:0x0059, B:31:0x0065), top: B:2:0x0001 }] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDetachedFromWindow() {
        C0390We c0390We;
        View decorView;
        ViewTreeObserver viewTreeObserver;
        synchronized (this) {
            try {
                if (!N()) {
                    com.google.android.gms.ads.internal.util.D d6 = this.f10177c0;
                    d6.f6960b = false;
                    Activity activity = (Activity) d6.f6963f;
                    if (activity != null && d6.f6959a) {
                        Window window = activity.getWindow();
                        if (window != null && (decorView = window.getDecorView()) != null) {
                            viewTreeObserver = decorView.getViewTreeObserver();
                            if (viewTreeObserver != null) {
                                viewTreeObserver.removeOnGlobalLayoutListener((ViewTreeObserverOnGlobalLayoutListenerC0366Se) d6.e);
                            }
                            d6.f6959a = false;
                        }
                        viewTreeObserver = null;
                        if (viewTreeObserver != null) {
                        }
                        d6.f6959a = false;
                    }
                }
                super.onDetachedFromWindow();
                if (this.f10164M && (c0390We = this.f10198x) != null && c0390We.p() && getViewTreeObserver() != null && getViewTreeObserver().isAlive()) {
                    this.f10198x.U();
                    this.f10198x.a0();
                    this.f10164M = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        G0(false);
    }

    @Override // android.webkit.DownloadListener
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j6) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse(str), str4);
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.ba)).booleanValue() && getContext() != null) {
                intent.setPackage(getContext().getPackageName());
            }
            com.google.android.gms.ads.internal.util.J j7 = A1.r.f67A.f70c;
            com.google.android.gms.ads.internal.util.J.p(getContext(), intent);
        } catch (ActivityNotFoundException e) {
            E1.k.d("Couldn't find an Activity to view url/mimetype: " + str + " / " + str4);
            A1.r.f67A.g.i("AdWebViewImpl.onDownloadStart: ".concat(String.valueOf(str)), e);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (!N()) {
            if (Build.VERSION.SDK_INT == 21 && canvas.isHardwareAccelerated() && !isAttachedToWindow()) {
                return;
            }
            super.onDraw(canvas);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float axisValue = motionEvent.getAxisValue(9);
        float axisValue2 = motionEvent.getAxisValue(10);
        if (motionEvent.getActionMasked() == 8) {
            if (axisValue <= 0.0f || canScrollVertically(-1)) {
                if (axisValue >= 0.0f || canScrollVertically(1)) {
                    if (axisValue2 <= 0.0f || canScrollHorizontally(-1)) {
                        if (axisValue2 < 0.0f && !canScrollHorizontally(1)) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean n02 = n0();
        D1.b Z5 = Z();
        if (Z5 != null && n02 && Z5.f843w) {
            Z5.f843w = false;
            Z5.f834n.b0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01ad A[Catch: all -> 0x000f, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000a, B:10:0x0012, B:12:0x0018, B:14:0x001c, B:19:0x0027, B:24:0x002f, B:26:0x0041, B:29:0x0046, B:31:0x004d, B:34:0x0057, B:37:0x005c, B:40:0x006e, B:41:0x0087, B:45:0x0076, B:48:0x007b, B:54:0x0097, B:56:0x00a9, B:59:0x00ae, B:61:0x00cb, B:62:0x00d4, B:65:0x00d0, B:66:0x00d9, B:68:0x00df, B:71:0x00ea, B:78:0x0110, B:80:0x0117, B:83:0x011e, B:85:0x0130, B:87:0x013e, B:90:0x014b, B:94:0x0150, B:96:0x0196, B:97:0x0199, B:99:0x01a0, B:104:0x01ad, B:106:0x01b3, B:107:0x01b6, B:109:0x01ba, B:110:0x01c3, B:116:0x01ce), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0130 A[Catch: all -> 0x000f, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000a, B:10:0x0012, B:12:0x0018, B:14:0x001c, B:19:0x0027, B:24:0x002f, B:26:0x0041, B:29:0x0046, B:31:0x004d, B:34:0x0057, B:37:0x005c, B:40:0x006e, B:41:0x0087, B:45:0x0076, B:48:0x007b, B:54:0x0097, B:56:0x00a9, B:59:0x00ae, B:61:0x00cb, B:62:0x00d4, B:65:0x00d0, B:66:0x00d9, B:68:0x00df, B:71:0x00ea, B:78:0x0110, B:80:0x0117, B:83:0x011e, B:85:0x0130, B:87:0x013e, B:90:0x014b, B:94:0x0150, B:96:0x0196, B:97:0x0199, B:99:0x01a0, B:104:0x01ad, B:106:0x01b3, B:107:0x01b6, B:109:0x01ba, B:110:0x01c3, B:116:0x01ce), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0150 A[Catch: all -> 0x000f, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000a, B:10:0x0012, B:12:0x0018, B:14:0x001c, B:19:0x0027, B:24:0x002f, B:26:0x0041, B:29:0x0046, B:31:0x004d, B:34:0x0057, B:37:0x005c, B:40:0x006e, B:41:0x0087, B:45:0x0076, B:48:0x007b, B:54:0x0097, B:56:0x00a9, B:59:0x00ae, B:61:0x00cb, B:62:0x00d4, B:65:0x00d0, B:66:0x00d9, B:68:0x00df, B:71:0x00ea, B:78:0x0110, B:80:0x0117, B:83:0x011e, B:85:0x0130, B:87:0x013e, B:90:0x014b, B:94:0x0150, B:96:0x0196, B:97:0x0199, B:99:0x01a0, B:104:0x01ad, B:106:0x01b3, B:107:0x01b6, B:109:0x01ba, B:110:0x01c3, B:116:0x01ce), top: B:3:0x0003 }] */
    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void onMeasure(int i6, int i7) {
        I2.F f6;
        int i8;
        int i9;
        I2.F f7;
        boolean z5;
        boolean z6;
        int size;
        float f8;
        int i10;
        int i11;
        int i12 = 0;
        if (N()) {
            setMeasuredDimension(0, 0);
            return;
        }
        if (!isInEditMode() && !this.f10157F && (i8 = (f6 = this.f10153B).f1553a) != 0) {
            if (i8 == 5) {
                super.onMeasure(i6, i7);
                return;
            }
            if (i8 == 4) {
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14689w3)).booleanValue()) {
                    super.onMeasure(i6, i7);
                    return;
                }
                BinderC0378Ue u4 = u();
                if (u4 != null) {
                    f8 = u4.a();
                } else {
                    f8 = 0.0f;
                }
                if (f8 == 0.0f) {
                    super.onMeasure(i6, i7);
                    return;
                }
                int size2 = View.MeasureSpec.getSize(i6);
                int size3 = View.MeasureSpec.getSize(i7);
                float f9 = size3 * f8;
                int i13 = (int) (size2 / f8);
                if (size3 == 0) {
                    if (i13 != 0) {
                        i11 = (int) (i13 * f8);
                        i12 = size2;
                        i10 = i13;
                        setMeasuredDimension(Math.min(i11, i12), Math.min(i13, i10));
                        return;
                    }
                    size3 = 0;
                }
                int i14 = (int) f9;
                if (size2 == 0) {
                    if (i14 != 0) {
                        i13 = (int) (i14 / f8);
                        i10 = size3;
                        i11 = i14;
                        i12 = i11;
                        setMeasuredDimension(Math.min(i11, i12), Math.min(i13, i10));
                        return;
                    }
                } else {
                    i12 = size2;
                }
                i10 = size3;
                i11 = i14;
                setMeasuredDimension(Math.min(i11, i12), Math.min(i13, i10));
                return;
            }
            if (i8 == 2) {
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14420B3)).booleanValue()) {
                    super.onMeasure(i6, i7);
                    return;
                }
                K0("/contentHeight", new C0594e9(6, this));
                K("(function() {  var height = -1;  if (document.body) {    height = document.body.offsetHeight;  } else if (document.documentElement) {    height = document.documentElement.offsetHeight;  }  var url = 'gmsg://mobileads.google.com/contentHeight?';  url += 'height=' + height;  try {    window.googleAdsJsInterface.notify(url);  } catch (e) {    var frame = document.getElementById('afma-notify-fluid');    if (!frame) {      frame = document.createElement('IFRAME');      frame.id = 'afma-notify-fluid';      frame.style.display = 'none';      var body = document.body || document.documentElement;      body.appendChild(frame);    }    frame.src = url;  }})();");
                float f10 = this.f10192r.density;
                int size4 = View.MeasureSpec.getSize(i6);
                int i15 = this.f10169R;
                if (i15 != -1) {
                    size = (int) (i15 * f10);
                } else {
                    size = View.MeasureSpec.getSize(i7);
                }
                setMeasuredDimension(size4, size);
                return;
            }
            if (f6.b()) {
                DisplayMetrics displayMetrics = this.f10192r;
                setMeasuredDimension(displayMetrics.widthPixels, displayMetrics.heightPixels);
                return;
            }
            int mode = View.MeasureSpec.getMode(i6);
            int size5 = View.MeasureSpec.getSize(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            int size6 = View.MeasureSpec.getSize(i7);
            int i16 = Integer.MAX_VALUE;
            if (mode != Integer.MIN_VALUE && mode != 1073741824) {
                i9 = Integer.MAX_VALUE;
                if (mode2 != Integer.MIN_VALUE || mode2 == 1073741824) {
                    i16 = size6;
                }
                f7 = this.f10153B;
                if (f7.f1555c <= i9 || f7.f1554b > i16) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14493O4)).booleanValue()) {
                    float f11 = this.f10153B.f1555c;
                    float f12 = this.f10193s;
                    if (f11 / f12 <= i9 / f12 && r6.f1554b / f12 <= i16 / f12) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z5 &= z6;
                }
                if (!z5) {
                    I2.F f13 = this.f10153B;
                    float f14 = f13.f1555c;
                    float f15 = this.f10193s;
                    E1.k.h("Not enough space to show ad. Needs " + ((int) (f14 / f15)) + "x" + ((int) (f13.f1554b / f15)) + " dp, but only has " + ((int) (size5 / f15)) + "x" + ((int) (size6 / f15)) + " dp.");
                    if (getVisibility() != 8) {
                        setVisibility(4);
                    }
                    setMeasuredDimension(0, 0);
                    if (!this.f10196v) {
                        this.f10183j0.b(10001);
                        this.f10196v = true;
                        return;
                    }
                    return;
                }
                if (getVisibility() != 8) {
                    setVisibility(0);
                }
                if (!this.f10197w) {
                    this.f10183j0.b(10002);
                    this.f10197w = true;
                }
                I2.F f16 = this.f10153B;
                setMeasuredDimension(f16.f1555c, f16.f1554b);
                return;
            }
            i9 = size5;
            if (mode2 != Integer.MIN_VALUE) {
            }
            i16 = size6;
            f7 = this.f10153B;
            if (f7.f1555c <= i9) {
            }
            z5 = true;
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14493O4)).booleanValue()) {
            }
            if (!z5) {
            }
        }
        super.onMeasure(i6, i7);
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void onPause() {
        if (!N()) {
            try {
                super.onPause();
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Bb)).booleanValue() && e5.b.A("MUTE_AUDIO")) {
                    E1.k.d("Muting webview");
                    int i6 = H0.c.f1434a;
                    if (I0.m.f1541d.b()) {
                        I0.n.f1542a.createWebView(this).setAudioMuted(true);
                        return;
                    }
                    throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                }
            } catch (Exception e) {
                E1.k.f();
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Eb)).booleanValue()) {
                    A1.r.f67A.g.i("AdWebViewImpl.onPause", e);
                }
            }
        }
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void onResume() {
        if (!N()) {
            try {
                super.onResume();
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Bb)).booleanValue() && e5.b.A("MUTE_AUDIO")) {
                    E1.k.d("Unmuting webview");
                    int i6 = H0.c.f1434a;
                    if (I0.m.f1541d.b()) {
                        I0.n.f1542a.createWebView(this).setAudioMuted(false);
                        return;
                    }
                    throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                }
            } catch (Exception e) {
                E1.k.f();
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Eb)).booleanValue()) {
                    A1.r.f67A.g.i("AdWebViewImpl.onResume", e);
                }
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f10198x.p() && !this.f10198x.k()) {
            synchronized (this) {
                try {
                    InterfaceC1075p8 interfaceC1075p8 = this.f10165N;
                    if (interfaceC1075p8 != null) {
                        interfaceC1075p8.r(motionEvent);
                    }
                } finally {
                }
            }
        } else {
            L4 l42 = this.f10186l;
            if (l42 != null) {
                l42.f9146b.a(motionEvent);
            }
            F7 f7 = this.f10188n;
            if (f7 != null) {
                if (motionEvent.getAction() == 1 && motionEvent.getEventTime() > f7.f8150a.getEventTime()) {
                    f7.f8150a = MotionEvent.obtain(motionEvent);
                } else if (motionEvent.getAction() == 0 && motionEvent.getEventTime() > f7.f8151b.getEventTime()) {
                    f7.f8151b = MotionEvent.obtain(motionEvent);
                }
            }
        }
        if (N()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final synchronized void p() {
        com.google.android.gms.ads.internal.util.E.k("Destroying WebView!");
        t0();
        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0342Oe(this, 2));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized boolean p0() {
        return this.f10157F;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final C1539zq q() {
        return this.f10194t;
    }

    public final synchronized void q0(String str, String str2) {
        Throwable th;
        String str3;
        try {
            try {
                if (!N()) {
                    String str4 = (String) B1.r.f441d.f444c.a(AbstractC1293u7.f14455I);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        try {
                            jSONObject.put("version", str4);
                            jSONObject.put("sdk", "Google Mobile Ads");
                            jSONObject.put("sdkVersion", "12.4.51-000");
                            str3 = "<script>Object.defineProperty(window,'MRAID_ENV',{get:function(){return " + jSONObject.toString() + "}});</script>";
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    } catch (JSONException unused) {
                        E1.k.j(5);
                        str3 = null;
                    }
                    super.loadDataWithBaseURL(str, AbstractC0396Xe.b(str2, str3), "text/html", "UTF-8", null);
                    return;
                }
                E1.k.h("#004 The webview is destroyed. Ignoring action.");
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    public final synchronized Boolean r() {
        return this.f10159H;
    }

    public final void r0(String str, String str2) {
        K(str + "(" + str2 + ");");
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized String s() {
        Bq bq = this.f10195u;
        if (bq == null) {
            return null;
        }
        return bq.f7398b;
    }

    public final synchronized void s0() {
        C1539zq c1539zq = this.f10194t;
        if (c1539zq != null && c1539zq.f15965m0) {
            E1.k.d("Disabling hardware acceleration on an overlay.");
            z0();
            return;
        }
        if (!this.f10157F && !this.f10153B.b()) {
            E1.k.d("Enabling hardware acceleration on an AdView.");
            R0();
            return;
        }
        E1.k.d("Enabling hardware acceleration on an overlay.");
        R0();
    }

    @Override // android.webkit.WebView, com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof C0390We) {
            this.f10198x = (C0390We) webViewClient;
        }
    }

    @Override // android.webkit.WebView
    public final void stopLoading() {
        if (N()) {
            return;
        }
        try {
            super.stopLoading();
        } catch (Exception unused) {
            E1.k.f();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void t() {
        D1.b Z5 = Z();
        if (Z5 != null) {
            Z5.f842v.f859l = true;
        }
    }

    public final synchronized void t0() {
        if (!this.f10176b0) {
            this.f10176b0 = true;
            A1.r.f67A.g.f15161j.decrementAndGet();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized BinderC0378Ue u() {
        return this.f10162K;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void u0(boolean z5, int i6, String str, String str2, boolean z6) {
        boolean z7;
        InterfaceC0005a interfaceC0005a;
        C0318Ke c0318Ke;
        Ri ri;
        Vm vm;
        boolean z8;
        int i7;
        String str3;
        String str4;
        C0390We c0390We = this.f10198x;
        C0354Qe c0354Qe = c0390We.f10820k;
        boolean p02 = c0354Qe.f9850k.p0();
        boolean O5 = C0390We.O(p02, c0354Qe);
        boolean z9 = true;
        if (O5 || !z6) {
            z7 = p02;
        } else {
            z7 = p02;
            z9 = false;
        }
        if (O5) {
            interfaceC0005a = null;
        } else {
            interfaceC0005a = c0390We.f10824o;
        }
        if (z7) {
            c0318Ke = null;
        } else {
            c0318Ke = new C0318Ke(c0354Qe, c0390We.f10825p);
        }
        boolean z10 = z9;
        InterfaceC0638f9 interfaceC0638f9 = c0390We.f10828s;
        C0318Ke c0318Ke2 = c0318Ke;
        boolean z11 = false;
        InterfaceC0682g9 interfaceC0682g9 = c0390We.f10829t;
        D1.a aVar = c0390We.f10808D;
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = c0354Qe.f9850k;
        E1.a aVar2 = viewTreeObserverOnGlobalLayoutListenerC0366Se.f10189o;
        if (z10) {
            ri = null;
        } else {
            ri = c0390We.f10830u;
        }
        C1539zq c1539zq = viewTreeObserverOnGlobalLayoutListenerC0366Se.f10194t;
        if (c1539zq != null) {
            z11 = c1539zq.f15957i0;
        }
        if (z11) {
            vm = c0390We.f10818N;
            i7 = i6;
            str4 = str;
            str3 = str2;
            z8 = z5;
        } else {
            vm = null;
            z8 = z5;
            i7 = i6;
            str3 = str2;
            str4 = str;
        }
        c0390We.z0(new AdOverlayInfoParcel(interfaceC0005a, c0318Ke2, interfaceC0638f9, interfaceC0682g9, aVar, c0354Qe, z8, i7, str4, str3, aVar2, ri, vm));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void v(BinderC0378Ue binderC0378Ue) {
        if (this.f10162K != null) {
            E1.k.e("Attempt to create multiple AdWebViewVideoControllers.");
        } else {
            this.f10162K = binderC0378Ue;
        }
    }

    @Override // com.google.android.gms.internal.ads.Ri
    public final void v0() {
        C0390We c0390We = this.f10198x;
        if (c0390We != null) {
            c0390We.v0();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void w0(int i6) {
        C1425x7 c1425x7 = this.f10171T;
        C1049oj c1049oj = this.f10173V;
        if (i6 == 0) {
            L.s((C1513z7) c1049oj.f13420m, c1425x7, "aebb2");
        }
        L.s((C1513z7) c1049oj.f13420m, c1425x7, "aeh2");
        c1049oj.getClass();
        ((C1513z7) c1049oj.f13420m).b("close_type", String.valueOf(i6));
        HashMap hashMap = new HashMap(2);
        hashMap.put("closetype", String.valueOf(i6));
        hashMap.put("version", this.f10189o.f1050k);
        a("onhide", hashMap);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void x(int i6) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void x0(D1.b bVar) {
        this.f10199y = bVar;
    }

    @Override // B1.InterfaceC0005a
    public final void y() {
        C0390We c0390We = this.f10198x;
        if (c0390We != null) {
            c0390We.y();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void y0(String str, AbstractC1088pe abstractC1088pe) {
        try {
            if (this.f10181h0 == null) {
                this.f10181h0 = new HashMap();
            }
            this.f10181h0.put(str, abstractC1088pe);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final synchronized void z(boolean z5) {
        if (z5) {
            try {
                setBackgroundColor(0);
            } catch (Throwable th) {
                throw th;
            }
        }
        D1.b bVar = this.f10199y;
        if (bVar != null) {
            if (z5) {
                bVar.f842v.setBackgroundColor(0);
            } else {
                bVar.f842v.setBackgroundColor(-16777216);
            }
        }
    }

    public final synchronized void z0() {
        try {
            if (!this.f10158G) {
                setLayerType(1, null);
            }
            this.f10158G = true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
