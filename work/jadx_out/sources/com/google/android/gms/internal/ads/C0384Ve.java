package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;

/* renamed from: com.google.android.gms.internal.ads.Ve, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0384Ve {

    /* renamed from: a, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC0366Se f10689a;

    /* renamed from: b, reason: collision with root package name */
    public final O4 f10690b;

    public C0384Ve(ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se, O4 o42) {
        this.f10690b = o42;
        this.f10689a = viewTreeObserverOnGlobalLayoutListenerC0366Se;
    }

    @JavascriptInterface
    public String getClickSignals(String str) {
        if (TextUtils.isEmpty(str)) {
            com.google.android.gms.ads.internal.util.E.k("Click string is empty, not proceeding.");
            return "";
        }
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = this.f10689a;
        L4 l42 = viewTreeObserverOnGlobalLayoutListenerC0366Se.f10186l;
        if (l42 == null) {
            com.google.android.gms.ads.internal.util.E.k("Signal utils is empty, ignoring.");
            return "";
        }
        J4 j42 = l42.f9146b;
        if (j42 == null) {
            com.google.android.gms.ads.internal.util.E.k("Signals object is empty, ignoring.");
            return "";
        }
        if (viewTreeObserverOnGlobalLayoutListenerC0366Se.getContext() == null) {
            com.google.android.gms.ads.internal.util.E.k("Context is null, ignoring.");
            return "";
        }
        return j42.h(viewTreeObserverOnGlobalLayoutListenerC0366Se.getContext(), str, viewTreeObserverOnGlobalLayoutListenerC0366Se, viewTreeObserverOnGlobalLayoutListenerC0366Se.f10184k.f11478a);
    }

    @JavascriptInterface
    public String getViewSignals() {
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = this.f10689a;
        L4 l42 = viewTreeObserverOnGlobalLayoutListenerC0366Se.f10186l;
        if (l42 == null) {
            com.google.android.gms.ads.internal.util.E.k("Signal utils is empty, ignoring.");
            return "";
        }
        J4 j42 = l42.f9146b;
        if (j42 == null) {
            com.google.android.gms.ads.internal.util.E.k("Signals object is empty, ignoring.");
            return "";
        }
        if (viewTreeObserverOnGlobalLayoutListenerC0366Se.getContext() == null) {
            com.google.android.gms.ads.internal.util.E.k("Context is null, ignoring.");
            return "";
        }
        return j42.d(viewTreeObserverOnGlobalLayoutListenerC0366Se.getContext(), viewTreeObserverOnGlobalLayoutListenerC0366Se, viewTreeObserverOnGlobalLayoutListenerC0366Se.f10184k.f11478a);
    }

    @JavascriptInterface
    public void notify(String str) {
        if (TextUtils.isEmpty(str)) {
            E1.k.h("URL is empty, ignoring message");
        } else {
            com.google.android.gms.ads.internal.util.J.f6997l.post(new Rv(18, this, str));
        }
    }
}
