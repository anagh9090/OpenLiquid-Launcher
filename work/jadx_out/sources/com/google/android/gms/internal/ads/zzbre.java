package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;

/* loaded from: classes.dex */
public final class zzbre implements MediationInterstitialAdapter {

    /* renamed from: a, reason: collision with root package name */
    public Activity f16016a;

    /* renamed from: b, reason: collision with root package name */
    public G1.j f16017b;

    /* renamed from: c, reason: collision with root package name */
    public Uri f16018c;

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onDestroy() {
        E1.k.d("Destroying AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onPause() {
        E1.k.d("Pausing AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public final void onResume() {
        E1.k.d("Resuming AdMobCustomTabsAdapter adapter.");
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void requestInterstitialAd(Context context, G1.j jVar, Bundle bundle, G1.d dVar, Bundle bundle2) {
        this.f16017b = jVar;
        if (jVar == null) {
            E1.k.h("Listener not set for mediation. Returning.");
            return;
        }
        if (context instanceof Activity) {
            if (!C7.a(context)) {
                E1.k.h("Default browser does not support custom tabs. Bailing out.");
                ((Qq) this.f16017b).e();
                return;
            }
            String string = bundle.getString("tab_url");
            if (TextUtils.isEmpty(string)) {
                E1.k.h("The tab_url retrieved from mediation metadata is empty. Bailing out.");
                ((Qq) this.f16017b).e();
                return;
            }
            this.f16016a = (Activity) context;
            this.f16018c = Uri.parse(string);
            Qq qq = (Qq) this.f16017b;
            qq.getClass();
            W1.w.b("#008 Must be called on the main UI thread.");
            E1.k.d("Adapter called onAdLoaded.");
            try {
                ((InterfaceC0282Fa) qq.f9900l).n();
                return;
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
                return;
            }
        }
        E1.k.h("AdMobCustomTabs can only work with Activity context. Bailing out.");
        ((Qq) this.f16017b).e();
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public final void showInterstitial() {
        Intent intent = new Intent("android.intent.action.VIEW");
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
        intent.putExtras(new Bundle());
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        intent.setData(this.f16018c);
        com.google.android.gms.ads.internal.util.J.f6997l.post(new Rv(this, new AdOverlayInfoParcel(new D1.c(intent, null), null, new C0953mb(this), null, new E1.a(0, 0, false, false), null, null), 9, false));
        A1.r rVar = A1.r.f67A;
        C1350vd c1350vd = rVar.g.f15163l;
        c1350vd.getClass();
        rVar.f75j.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (c1350vd.f14972a) {
            try {
                if (c1350vd.f14974c == 3) {
                    if (c1350vd.f14973b + ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.p5)).longValue() <= currentTimeMillis) {
                        c1350vd.f14974c = 1;
                    }
                }
            } finally {
            }
        }
        rVar.f75j.getClass();
        long currentTimeMillis2 = System.currentTimeMillis();
        synchronized (c1350vd.f14972a) {
            try {
                if (c1350vd.f14974c != 2) {
                    return;
                }
                c1350vd.f14974c = 3;
                if (c1350vd.f14974c == 3) {
                    c1350vd.f14973b = currentTimeMillis2;
                }
            } finally {
            }
        }
    }
}
