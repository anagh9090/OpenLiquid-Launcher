package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import android.webkit.WebView;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.internal.ads.mj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0961mj implements Eh, Hi {

    /* renamed from: k, reason: collision with root package name */
    public final C0475bd f13149k;

    /* renamed from: l, reason: collision with root package name */
    public final Context f13150l;

    /* renamed from: m, reason: collision with root package name */
    public final C0562dd f13151m;

    /* renamed from: n, reason: collision with root package name */
    public final WebView f13152n;

    /* renamed from: o, reason: collision with root package name */
    public String f13153o;

    /* renamed from: p, reason: collision with root package name */
    public final EnumC1117q6 f13154p;

    public C0961mj(C0475bd c0475bd, Context context, C0562dd c0562dd, WebView webView, EnumC1117q6 enumC1117q6) {
        this.f13149k = c0475bd;
        this.f13150l = context;
        this.f13151m = c0562dd;
        this.f13152n = webView;
        this.f13154p = enumC1117q6;
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void a() {
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void c() {
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void f() {
        this.f13149k.a(false);
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void j(BinderC1130qc binderC1130qc, String str, String str2) {
        Context context = this.f13150l;
        C0562dd c0562dd = this.f13151m;
        if (c0562dd.g(context)) {
            try {
                c0562dd.f(context, c0562dd.a(context), this.f13149k.f11473m, binderC1130qc.f13831k, binderC1130qc.f13832l);
            } catch (RemoteException unused) {
                E1.k.j(5);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Hi
    public final void k() {
    }

    @Override // com.google.android.gms.internal.ads.Hi
    public final void l() {
        String str;
        EnumC1117q6 enumC1117q6 = EnumC1117q6.APP_OPEN;
        EnumC1117q6 enumC1117q62 = this.f13154p;
        if (enumC1117q62 == enumC1117q6) {
            return;
        }
        C0562dd c0562dd = this.f13151m;
        Context context = this.f13150l;
        String str2 = "";
        if (c0562dd.g(context)) {
            AtomicReference atomicReference = c0562dd.f11843f;
            if (c0562dd.n(context, "com.google.android.gms.measurement.AppMeasurement", atomicReference, true)) {
                try {
                    String str3 = (String) c0562dd.j(context, "getCurrentScreenName").invoke(atomicReference.get(), null);
                    if (str3 == null) {
                        str3 = (String) c0562dd.j(context, "getCurrentScreenClass").invoke(atomicReference.get(), null);
                    }
                    if (str3 != null) {
                        str2 = str3;
                    }
                } catch (Exception unused) {
                    c0562dd.m("getCurrentScreenName", false);
                }
            }
        }
        this.f13153o = str2;
        String valueOf = String.valueOf(str2);
        if (enumC1117q62 == EnumC1117q6.REWARD_BASED_VIDEO_AD) {
            str = "/Rewarded";
        } else {
            str = "/Interstitial";
        }
        this.f13153o = valueOf.concat(str);
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void r() {
        WebView webView = this.f13152n;
        if (webView != null && this.f13153o != null) {
            Context context = webView.getContext();
            String str = this.f13153o;
            C0562dd c0562dd = this.f13151m;
            if (c0562dd.g(context) && (context instanceof Activity)) {
                AtomicReference atomicReference = c0562dd.g;
                if (c0562dd.n(context, "com.google.firebase.analytics.FirebaseAnalytics", atomicReference, false)) {
                    ConcurrentHashMap concurrentHashMap = c0562dd.f11844h;
                    Method method = (Method) concurrentHashMap.get("setCurrentScreen");
                    if (method == null) {
                        try {
                            method = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod("setCurrentScreen", Activity.class, String.class, String.class);
                            concurrentHashMap.put("setCurrentScreen", method);
                        } catch (Exception unused) {
                            c0562dd.m("setCurrentScreen", false);
                            method = null;
                        }
                    }
                    try {
                        method.invoke(atomicReference.get(), (Activity) context, str, context.getPackageName());
                    } catch (Exception unused2) {
                        c0562dd.m("setCurrentScreen", false);
                    }
                }
            }
        }
        this.f13149k.a(true);
    }

    @Override // com.google.android.gms.internal.ads.Eh
    public final void b() {
    }
}
