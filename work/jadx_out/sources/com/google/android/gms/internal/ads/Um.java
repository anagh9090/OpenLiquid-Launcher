package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import android.webkit.WebView;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes.dex */
public final class Um extends TimerTask {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f10464k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Timer f10465l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f10466m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f10467n;

    public Um(AlertDialog alertDialog, Timer timer, D1.b bVar) {
        this.f10466m = alertDialog;
        this.f10465l = timer;
        this.f10467n = bVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        Timer timer = this.f10465l;
        Object obj = this.f10467n;
        Object obj2 = this.f10466m;
        switch (this.f10464k) {
            case 0:
                ((AlertDialog) obj2).dismiss();
                timer.cancel();
                D1.b bVar = (D1.b) obj;
                if (bVar != null) {
                    bVar.b();
                    return;
                }
                return;
            default:
                C0431ad c0431ad = (C0431ad) obj2;
                c0431ad.getClass();
                int i6 = H0.c.f1434a;
                if (I0.m.f1540c.b()) {
                    I0.n.f1542a.createWebView((WebView) c0431ad.f11333m).removeWebMessageListener("omidJsSessionService");
                    C0354Qe c0354Qe = ((C0348Pe) obj).f9734k;
                    com.google.android.gms.ads.internal.util.F f6 = com.google.android.gms.ads.internal.util.J.f6997l;
                    ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = c0354Qe.f9850k;
                    Objects.requireNonNull(viewTreeObserverOnGlobalLayoutListenerC0366Se);
                    f6.post(new RunnableC0342Oe(viewTreeObserverOnGlobalLayoutListenerC0366Se, 0));
                    timer.cancel();
                    return;
                }
                throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
        }
    }

    public Um(C0431ad c0431ad, C0348Pe c0348Pe, Timer timer) {
        this.f10467n = c0348Pe;
        this.f10465l = timer;
        this.f10466m = c0431ad;
    }
}
