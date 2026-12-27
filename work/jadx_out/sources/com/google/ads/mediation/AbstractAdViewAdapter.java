package com.google.ads.mediation;

import B1.B0;
import B1.C0035p;
import B1.C0051x0;
import B1.F;
import B1.InterfaceC0045u0;
import B1.J;
import B1.S0;
import B1.T0;
import B1.r;
import E1.f;
import E1.k;
import G1.l;
import G1.n;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import androidx.media.j;
import com.google.android.gms.ads.mediation.MediationBannerAdapter;
import com.google.android.gms.ads.mediation.MediationInterstitialAdapter;
import com.google.android.gms.ads.mediation.MediationNativeAdapter;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.BinderC0464b9;
import com.google.android.gms.internal.ads.BinderC0507c9;
import com.google.android.gms.internal.ads.BinderC0551d9;
import com.google.android.gms.internal.ads.C0362Sa;
import com.google.android.gms.internal.ads.C1119q8;
import com.google.android.gms.internal.ads.Q9;
import com.google.android.gms.internal.ads.Qq;
import com.google.android.gms.internal.ads.T7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import m2.h;
import u1.C2146b;
import u1.C2147c;
import u1.C2148d;
import u1.C2149e;
import u1.C2150f;
import u1.o;

/* loaded from: classes.dex */
public abstract class AbstractAdViewAdapter implements MediationBannerAdapter, MediationInterstitialAdapter, MediationNativeAdapter {
    public static final String AD_UNIT_ID_PARAMETER = "pubid";
    private C2147c adLoader;
    protected C2150f mAdView;
    protected F1.a mInterstitialAd;

    public C2148d buildAdRequest(Context context, G1.d dVar, Bundle bundle, Bundle bundle2) {
        j jVar = new j(22);
        Set c6 = dVar.c();
        C0051x0 c0051x0 = (C0051x0) jVar.f6352l;
        if (c6 != null) {
            Iterator it = c6.iterator();
            while (it.hasNext()) {
                c0051x0.f447a.add((String) it.next());
            }
        }
        if (dVar.b()) {
            f fVar = C0035p.f435f.f436a;
            c0051x0.f450d.add(f.o(context));
        }
        if (dVar.d() != -1) {
            int i6 = 1;
            if (dVar.d() != 1) {
                i6 = 0;
            }
            c0051x0.f452h = i6;
        }
        c0051x0.f453i = dVar.a();
        jVar.n(buildExtrasBundle(bundle, bundle2));
        return new C2148d(jVar);
    }

    public abstract Bundle buildExtrasBundle(Bundle bundle, Bundle bundle2);

    public String getAdUnitId(Bundle bundle) {
        return bundle.getString(AD_UNIT_ID_PARAMETER);
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public View getBannerView() {
        return this.mAdView;
    }

    public F1.a getInterstitialAd() {
        return this.mInterstitialAd;
    }

    public InterfaceC0045u0 getVideoController() {
        InterfaceC0045u0 interfaceC0045u0;
        C2150f c2150f = this.mAdView;
        if (c2150f != null) {
            h hVar = (h) c2150f.f24275k.f296c;
            synchronized (hVar.f22687l) {
                interfaceC0045u0 = (InterfaceC0045u0) hVar.f22688m;
            }
            return interfaceC0045u0;
        }
        return null;
    }

    public C2146b newAdLoader(Context context, String str) {
        return new C2146b(context, str);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:3|(2:5|(2:7|8))|9|10|11|(1:13)|8) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        E1.k.i("#007 Could not call remote method.", r0);
     */
    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, G1.e, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDestroy() {
        C2150f c2150f = this.mAdView;
        if (c2150f != null) {
            AbstractC1293u7.a(c2150f.getContext());
            if (((Boolean) T7.e.t()).booleanValue()) {
                if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.fa)).booleanValue()) {
                    E1.c.f1058b.execute(new o(c2150f, 1));
                    this.mAdView = null;
                }
            }
            B0 b02 = c2150f.f24275k;
            b02.getClass();
            J j6 = (J) b02.f300i;
            if (j6 != null) {
                j6.z();
            }
            this.mAdView = null;
        }
        if (this.mInterstitialAd != null) {
            this.mInterstitialAd = null;
        }
        if (this.adLoader != null) {
            this.adLoader = null;
        }
    }

    public void onImmersiveModeUpdated(boolean z5) {
        F1.a aVar = this.mInterstitialAd;
        if (aVar != null) {
            try {
                J j6 = ((Q9) aVar).f9831c;
                if (j6 != null) {
                    j6.Y1(z5);
                }
            } catch (RemoteException e) {
                k.i("#007 Could not call remote method.", e);
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, G1.e, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onPause() {
        C2150f c2150f = this.mAdView;
        if (c2150f != null) {
            AbstractC1293u7.a(c2150f.getContext());
            if (((Boolean) T7.g.t()).booleanValue()) {
                if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.ga)).booleanValue()) {
                    E1.c.f1058b.execute(new o(c2150f, 2));
                    return;
                }
            }
            B0 b02 = c2150f.f24275k;
            b02.getClass();
            try {
                J j6 = (J) b02.f300i;
                if (j6 != null) {
                    j6.l1();
                }
            } catch (RemoteException e) {
                k.i("#007 Could not call remote method.", e);
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter, G1.e, com.google.android.gms.ads.mediation.MediationInterstitialAdapter, com.google.android.gms.ads.mediation.MediationNativeAdapter
    public void onResume() {
        C2150f c2150f = this.mAdView;
        if (c2150f != null) {
            AbstractC1293u7.a(c2150f.getContext());
            if (((Boolean) T7.f10284h.t()).booleanValue()) {
                if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.ea)).booleanValue()) {
                    E1.c.f1058b.execute(new o(c2150f, 0));
                    return;
                }
            }
            B0 b02 = c2150f.f24275k;
            b02.getClass();
            try {
                J j6 = (J) b02.f300i;
                if (j6 != null) {
                    j6.C();
                }
            } catch (RemoteException e) {
                k.i("#007 Could not call remote method.", e);
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.MediationBannerAdapter
    public void requestBannerAd(Context context, G1.h hVar, Bundle bundle, C2149e c2149e, G1.d dVar, Bundle bundle2) {
        C2150f c2150f = new C2150f(context);
        this.mAdView = c2150f;
        c2150f.setAdSize(new C2149e(c2149e.f24268a, c2149e.f24269b));
        this.mAdView.setAdUnitId(getAdUnitId(bundle));
        this.mAdView.setAdListener(new b(this, hVar));
        this.mAdView.a(buildAdRequest(context, dVar, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void requestInterstitialAd(Context context, G1.j jVar, Bundle bundle, G1.d dVar, Bundle bundle2) {
        F1.a.a(context, getAdUnitId(bundle), buildAdRequest(context, dVar, bundle2, bundle), new c(this, jVar));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:1|(2:2|3)|4|(1:6)(4:81|(3:(2:(1:85)|86)|87|(1:89))|90|86)|(2:7|8)|9|(1:11)(4:63|(3:(2:(4:67|(2:(1:(1:73))|70)|69|70)|74)|75|(1:77))|78|74)|12|13|14|(4:15|16|(1:18)(1:58)|19)|20|(2:53|54)|22|(3:24|(11:27|(1:29)(1:43)|30|31|32|34|(1:36)(1:40)|37|38|39|25)|44)|45|46|47|48|49|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0193, code lost:
    
        E1.k.f();
        r5 = new u1.C2147c(r4, new B1.J0(new B1.E()));
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0130 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v4, types: [B1.E, B1.K0] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, J1.d] */
    @Override // com.google.android.gms.ads.mediation.MediationNativeAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void requestNativeAd(Context context, l lVar, Bundle bundle, n nVar, Bundle bundle2) {
        x1.c cVar;
        J1.d dVar;
        int i6;
        ArrayList arrayList;
        d dVar2;
        BinderC0464b9 binderC0464b9;
        boolean z5;
        boolean z6;
        int i7;
        S0 s02;
        d dVar3 = new d(this, lVar);
        C2146b newAdLoader = newAdLoader(context, bundle.getString(AD_UNIT_ID_PARAMETER));
        newAdLoader.getClass();
        F f6 = newAdLoader.f24261b;
        try {
            f6.S2(new T0(dVar3));
        } catch (RemoteException unused) {
            k.j(5);
        }
        C0362Sa c0362Sa = (C0362Sa) nVar;
        c0362Sa.getClass();
        x1.c cVar2 = new x1.c();
        int i8 = 3;
        C1119q8 c1119q8 = c0362Sa.f10121d;
        if (c1119q8 == null) {
            cVar = new x1.c(cVar2);
        } else {
            int i9 = c1119q8.f13772k;
            if (i9 != 2) {
                if (i9 != 3) {
                    if (i9 == 4) {
                        cVar2.g = c1119q8.f13778q;
                        cVar2.f25022c = c1119q8.f13779r;
                    }
                    cVar2.f25020a = c1119q8.f13773l;
                    cVar2.f25021b = c1119q8.f13774m;
                    cVar2.f25023d = c1119q8.f13775n;
                    cVar = new x1.c(cVar2);
                }
                S0 s03 = c1119q8.f13777p;
                if (s03 != null) {
                    cVar2.f25024f = new Z0.h(s03);
                }
            }
            cVar2.e = c1119q8.f13776o;
            cVar2.f25020a = c1119q8.f13773l;
            cVar2.f25021b = c1119q8.f13774m;
            cVar2.f25023d = c1119q8.f13775n;
            cVar = new x1.c(cVar2);
        }
        try {
            f6.h3(new C1119q8(cVar));
        } catch (RemoteException unused2) {
            k.j(5);
        }
        ?? obj = new Object();
        obj.f1784a = false;
        obj.f1785b = 0;
        obj.f1786c = false;
        obj.f1787d = 1;
        obj.f1788f = false;
        obj.g = false;
        obj.f1789h = 0;
        obj.f1790i = 1;
        C1119q8 c1119q82 = c0362Sa.f10121d;
        if (c1119q82 == null) {
            dVar = new J1.d(obj);
        } else {
            int i10 = c1119q82.f13772k;
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        obj.f1788f = c1119q82.f13778q;
                        obj.f1785b = c1119q82.f13779r;
                        obj.g = c1119q82.f13781t;
                        obj.f1789h = c1119q82.f13780s;
                        int i11 = c1119q82.f13782u;
                        if (i11 != 0) {
                            if (i11 != 2) {
                                if (i11 == 1) {
                                    i8 = 2;
                                }
                            }
                            obj.f1790i = i8;
                        }
                        i8 = 1;
                        obj.f1790i = i8;
                    }
                    obj.f1784a = c1119q82.f13773l;
                    obj.f1786c = c1119q82.f13775n;
                    dVar = new J1.d(obj);
                }
                S0 s04 = c1119q82.f13777p;
                if (s04 != null) {
                    obj.e = new Z0.h(s04);
                }
            }
            obj.f1787d = c1119q82.f13776o;
            obj.f1784a = c1119q82.f13773l;
            obj.f1786c = c1119q82.f13775n;
            dVar = new J1.d(obj);
        }
        try {
            z5 = dVar.f1784a;
            z6 = dVar.f1786c;
            i7 = dVar.f1787d;
            i6 = 5;
        } catch (RemoteException unused3) {
            i6 = 5;
        }
        try {
            Z0.h hVar = dVar.e;
            if (hVar != null) {
                s02 = new S0(hVar);
            } else {
                s02 = null;
            }
            f6.h3(new C1119q8(4, z5, -1, z6, i7, s02, dVar.f1788f, dVar.f1785b, dVar.f1789h, dVar.g, dVar.f1790i - 1));
        } catch (RemoteException unused4) {
            k.j(i6);
            arrayList = c0362Sa.e;
            if (arrayList.contains("6")) {
            }
            if (arrayList.contains("3")) {
            }
            Context context2 = newAdLoader.f24260a;
            C2147c c2147c = new C2147c(context2, f6.a());
            this.adLoader = c2147c;
            c2147c.a(buildAdRequest(context, nVar, bundle2, bundle));
        }
        arrayList = c0362Sa.e;
        if (arrayList.contains("6")) {
            try {
                f6.H2(new BinderC0551d9(0, dVar3));
            } catch (RemoteException unused5) {
                k.j(i6);
            }
        }
        if (arrayList.contains("3")) {
            HashMap hashMap = c0362Sa.g;
            for (String str : hashMap.keySet()) {
                if (true != ((Boolean) hashMap.get(str)).booleanValue()) {
                    dVar2 = null;
                } else {
                    dVar2 = dVar3;
                }
                Qq qq = new Qq(7, dVar3, dVar2);
                try {
                    BinderC0507c9 binderC0507c9 = new BinderC0507c9(qq);
                    if (dVar2 == null) {
                        binderC0464b9 = null;
                    } else {
                        binderC0464b9 = new BinderC0464b9(qq);
                    }
                    f6.g3(str, binderC0507c9, binderC0464b9);
                } catch (RemoteException unused6) {
                    k.j(i6);
                }
            }
        }
        Context context22 = newAdLoader.f24260a;
        C2147c c2147c2 = new C2147c(context22, f6.a());
        this.adLoader = c2147c2;
        c2147c2.a(buildAdRequest(context, nVar, bundle2, bundle));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAdapter
    public void showInterstitial() {
        F1.a aVar = this.mInterstitialAd;
        if (aVar != null) {
            aVar.c(null);
        }
    }
}
