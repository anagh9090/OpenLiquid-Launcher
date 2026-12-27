package D1;

import B1.InterfaceC0005a;
import B1.r;
import I2.F;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import android.widget.Toolbar;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.E;
import com.google.android.gms.ads.internal.util.J;
import com.google.android.gms.internal.ads.AbstractBinderC0255Bb;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0354Qe;
import com.google.android.gms.internal.ads.C0390We;
import com.google.android.gms.internal.ads.C0431ad;
import com.google.android.gms.internal.ads.C0485bn;
import com.google.android.gms.internal.ads.C0515ca;
import com.google.android.gms.internal.ads.C0528cn;
import com.google.android.gms.internal.ads.C0805j2;
import com.google.android.gms.internal.ads.C1073p6;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.gms.internal.ads.InterfaceC0306Ie;
import com.google.android.gms.internal.ads.InterfaceC0638f9;
import com.google.android.gms.internal.ads.InterfaceC1392wb;
import com.google.android.gms.internal.ads.Lh;
import com.google.android.gms.internal.ads.Or;
import com.google.android.gms.internal.ads.Pm;
import com.google.android.gms.internal.ads.Pr;
import com.google.android.gms.internal.ads.Ri;
import com.google.android.gms.internal.ads.SharedPreferencesOnSharedPreferenceChangeListenerC1249t7;
import com.google.android.gms.internal.ads.Si;
import com.google.android.gms.internal.ads.Wm;
import com.google.android.gms.internal.ads.Ym;
import com.google.android.renderscript.R;
import d2.InterfaceC1722a;
import java.util.Collections;
import java.util.concurrent.ScheduledFuture;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b extends AbstractBinderC0255Bb {

    /* renamed from: I, reason: collision with root package name */
    public static final int f823I = Color.argb(0, 0, 0, 0);

    /* renamed from: A, reason: collision with root package name */
    public boolean f824A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f825B;

    /* renamed from: F, reason: collision with root package name */
    public Toolbar f829F;

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f831H;

    /* renamed from: l, reason: collision with root package name */
    public final Activity f832l;

    /* renamed from: m, reason: collision with root package name */
    public AdOverlayInfoParcel f833m;

    /* renamed from: n, reason: collision with root package name */
    public InterfaceC0306Ie f834n;

    /* renamed from: o, reason: collision with root package name */
    public g f835o;

    /* renamed from: p, reason: collision with root package name */
    public l f836p;

    /* renamed from: r, reason: collision with root package name */
    public FrameLayout f838r;

    /* renamed from: s, reason: collision with root package name */
    public WebChromeClient.CustomViewCallback f839s;

    /* renamed from: v, reason: collision with root package name */
    public f f842v;

    /* renamed from: z, reason: collision with root package name */
    public A3.h f846z;

    /* renamed from: q, reason: collision with root package name */
    public boolean f837q = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f840t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f841u = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f843w = false;

    /* renamed from: G, reason: collision with root package name */
    public int f830G = 1;

    /* renamed from: x, reason: collision with root package name */
    public final Object f844x = new Object();

    /* renamed from: y, reason: collision with root package name */
    public final d f845y = new d(this);

    /* renamed from: C, reason: collision with root package name */
    public boolean f826C = false;

    /* renamed from: D, reason: collision with root package name */
    public boolean f827D = false;

    /* renamed from: E, reason: collision with root package name */
    public boolean f828E = true;

    public b(Activity activity, int i6) {
        this.f831H = i6;
        this.f832l = activity;
    }

    public static final void K3(View view, C0528cn c0528cn) {
        if (c0528cn != null && view != null) {
            if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.f14421B4)).booleanValue()) {
                C0805j2 c0805j2 = c0528cn.f11654b;
                if (((Or) c0805j2.f12588q) == Or.f9659l) {
                    return;
                }
            }
            Si si = A1.r.f67A.f87v;
            Pr pr = c0528cn.f11653a;
            si.getClass();
            Si.g(pr, view);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void A() {
        j jVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f833m;
        if (adOverlayInfoParcel != null && (jVar = adOverlayInfoParcel.f6935m) != null) {
            jVar.d3();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009a A[Catch: e -> 0x003e, TryCatch #0 {e -> 0x003e, blocks: (B:13:0x0020, B:15:0x002e, B:17:0x0032, B:19:0x0038, B:20:0x0041, B:21:0x004c, B:23:0x0057, B:24:0x0059, B:26:0x0061, B:27:0x006f, B:29:0x0076, B:32:0x0083, B:34:0x0087, B:36:0x008c, B:38:0x009a, B:40:0x009e, B:42:0x00a4, B:48:0x00ac, B:51:0x00b0, B:53:0x00b1, B:55:0x00b7, B:56:0x00ba, B:58:0x00c0, B:60:0x00c4, B:61:0x00c7, B:63:0x00cd, B:64:0x00d0, B:71:0x00ff, B:73:0x0103, B:74:0x010a, B:75:0x010b, B:77:0x010f, B:79:0x011c, B:81:0x007d, B:83:0x0081, B:84:0x0096, B:85:0x0120, B:86:0x0127, B:44:0x00a5, B:46:0x00a9), top: B:12:0x0020, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011c A[Catch: e -> 0x003e, TryCatch #0 {e -> 0x003e, blocks: (B:13:0x0020, B:15:0x002e, B:17:0x0032, B:19:0x0038, B:20:0x0041, B:21:0x004c, B:23:0x0057, B:24:0x0059, B:26:0x0061, B:27:0x006f, B:29:0x0076, B:32:0x0083, B:34:0x0087, B:36:0x008c, B:38:0x009a, B:40:0x009e, B:42:0x00a4, B:48:0x00ac, B:51:0x00b0, B:53:0x00b1, B:55:0x00b7, B:56:0x00ba, B:58:0x00c0, B:60:0x00c4, B:61:0x00c7, B:63:0x00cd, B:64:0x00d0, B:71:0x00ff, B:73:0x0103, B:74:0x010a, B:75:0x010b, B:77:0x010f, B:79:0x011c, B:81:0x007d, B:83:0x0081, B:84:0x0096, B:85:0x0120, B:86:0x0127, B:44:0x00a5, B:46:0x00a9), top: B:12:0x0020, inners: #1 }] */
    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void E0(Bundle bundle) {
        boolean z5;
        AdOverlayInfoParcel b2;
        int i6;
        switch (this.f831H) {
            case 4:
                E.k("AdOverlayParcel is null or does not contain valid overlay type.");
                this.f830G = 4;
                this.f832l.finish();
                return;
            default:
                if (!this.f825B) {
                    this.f832l.requestWindowFeature(1);
                }
                if (bundle != null && bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.f840t = z5;
                try {
                    b2 = AdOverlayInfoParcel.b(this.f832l.getIntent());
                    this.f833m = b2;
                } catch (e e) {
                    E1.k.h(e.getMessage());
                    this.f830G = 4;
                    this.f832l.finish();
                    return;
                }
                if (b2 != null) {
                    if (b2.f6932G) {
                        if (Build.VERSION.SDK_INT >= 28) {
                            this.f832l.setShowWhenLocked(true);
                        } else {
                            this.f832l.getWindow().addFlags(524288);
                        }
                    }
                    if (this.f833m.f6945w.f1052m > 7500000) {
                        this.f830G = 4;
                    }
                    if (this.f832l.getIntent() != null) {
                        this.f828E = this.f832l.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true);
                    }
                    AdOverlayInfoParcel adOverlayInfoParcel = this.f833m;
                    A1.i iVar = adOverlayInfoParcel.f6947y;
                    if (iVar != null) {
                        boolean z6 = iVar.f34k;
                        this.f841u = z6;
                        if (z6) {
                            if (adOverlayInfoParcel.f6943u != 5 && iVar.f39p != -1) {
                                new h(0, this).e();
                            }
                        }
                        if (bundle == null) {
                            if (this.f828E) {
                                Lh lh = this.f833m.f6929D;
                                if (lh != null) {
                                    synchronized (lh) {
                                        ScheduledFuture scheduledFuture = lh.f9215n;
                                        if (scheduledFuture != null) {
                                            scheduledFuture.cancel(true);
                                        }
                                    }
                                }
                                j jVar = this.f833m.f6935m;
                                if (jVar != null) {
                                    jVar.f0();
                                }
                            }
                            AdOverlayInfoParcel adOverlayInfoParcel2 = this.f833m;
                            if (adOverlayInfoParcel2.f6943u != 1) {
                                InterfaceC0005a interfaceC0005a = adOverlayInfoParcel2.f6934l;
                                if (interfaceC0005a != null) {
                                    interfaceC0005a.y();
                                }
                                Ri ri = this.f833m.f6930E;
                                if (ri != null) {
                                    ri.j0();
                                }
                            }
                        }
                        Activity activity = this.f832l;
                        AdOverlayInfoParcel adOverlayInfoParcel3 = this.f833m;
                        f fVar = new f(activity, adOverlayInfoParcel3.f6946x, adOverlayInfoParcel3.f6945w.f1050k, adOverlayInfoParcel3.f6928C);
                        this.f842v = fVar;
                        fVar.setId(1000);
                        A1.r.f67A.e.A(this.f832l);
                        AdOverlayInfoParcel adOverlayInfoParcel4 = this.f833m;
                        i6 = adOverlayInfoParcel4.f6943u;
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 != 3) {
                                    if (i6 == 5) {
                                        H3(false);
                                        return;
                                    }
                                    throw new Exception("Could not determine ad overlay type.");
                                }
                                H3(true);
                                return;
                            }
                            this.f835o = new g(adOverlayInfoParcel4.f6936n);
                            H3(false);
                            return;
                        }
                        H3(false);
                        return;
                    }
                    if (adOverlayInfoParcel.f6943u == 5) {
                        this.f841u = true;
                        if (adOverlayInfoParcel.f6943u != 5) {
                            new h(0, this).e();
                        }
                        if (bundle == null) {
                        }
                        Activity activity2 = this.f832l;
                        AdOverlayInfoParcel adOverlayInfoParcel32 = this.f833m;
                        f fVar2 = new f(activity2, adOverlayInfoParcel32.f6946x, adOverlayInfoParcel32.f6945w.f1050k, adOverlayInfoParcel32.f6928C);
                        this.f842v = fVar2;
                        fVar2.setId(1000);
                        A1.r.f67A.e.A(this.f832l);
                        AdOverlayInfoParcel adOverlayInfoParcel42 = this.f833m;
                        i6 = adOverlayInfoParcel42.f6943u;
                        if (i6 != 1) {
                        }
                    } else {
                        this.f841u = false;
                        if (bundle == null) {
                        }
                        Activity activity22 = this.f832l;
                        AdOverlayInfoParcel adOverlayInfoParcel322 = this.f833m;
                        f fVar22 = new f(activity22, adOverlayInfoParcel322.f6946x, adOverlayInfoParcel322.f6945w.f1050k, adOverlayInfoParcel322.f6928C);
                        this.f842v = fVar22;
                        fVar22.setId(1000);
                        A1.r.f67A.e.A(this.f832l);
                        AdOverlayInfoParcel adOverlayInfoParcel422 = this.f833m;
                        i6 = adOverlayInfoParcel422.f6943u;
                        if (i6 != 1) {
                        }
                    }
                    E1.k.h(e.getMessage());
                    this.f830G = 4;
                    this.f832l.finish();
                    return;
                }
                throw new Exception("Could not get info for ad overlay.");
        }
    }

    public final void G3(int i6) {
        int i7;
        Activity activity = this.f832l;
        int i8 = activity.getApplicationInfo().targetSdkVersion;
        C1161r7 c1161r7 = AbstractC1293u7.q5;
        r rVar = r.f441d;
        if (i8 >= ((Integer) rVar.f444c.a(c1161r7)).intValue()) {
            int i9 = activity.getApplicationInfo().targetSdkVersion;
            C1161r7 c1161r72 = AbstractC1293u7.r5;
            SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
            if (i9 <= ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).intValue() && (i7 = Build.VERSION.SDK_INT) >= ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.s5)).intValue() && i7 <= ((Integer) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.t5)).intValue()) {
                return;
            }
        }
        try {
            activity.setRequestedOrientation(i6);
        } catch (Throwable th) {
            A1.r.f67A.g.h("AdOverlay.setRequestedOrientation", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H3(boolean z5) {
        C0390We c0390We;
        boolean z6;
        boolean z7;
        F f6;
        String str;
        m2.h hVar;
        boolean z8;
        InterfaceC0306Ie interfaceC0306Ie;
        AdOverlayInfoParcel adOverlayInfoParcel;
        boolean z9 = this.f825B;
        Activity activity = this.f832l;
        if (!z9) {
            activity.requestWindowFeature(1);
        }
        Window window = activity.getWindow();
        if (window != null) {
            InterfaceC0306Ie interfaceC0306Ie2 = this.f833m.f6936n;
            A1.a aVar = null;
            if (interfaceC0306Ie2 != null) {
                c0390We = interfaceC0306Ie2.J();
            } else {
                c0390We = null;
            }
            if (c0390We != null && c0390We.l()) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.f843w = false;
            if (z6) {
                int i6 = this.f833m.f6942t;
                if (i6 == 6) {
                    if (activity.getResources().getConfiguration().orientation == 1) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    this.f843w = z7;
                } else if (i6 == 7) {
                    if (activity.getResources().getConfiguration().orientation == 2) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    this.f843w = z7;
                }
                E1.k.d("Delay onShow to next orientation change: " + z7);
                G3(this.f833m.f6942t);
                window.setFlags(16777216, 16777216);
                E1.k.d("Hardware acceleration on the AdActivity window enabled.");
                if (this.f841u) {
                    this.f842v.setBackgroundColor(-16777216);
                } else {
                    this.f842v.setBackgroundColor(f823I);
                }
                activity.setContentView(this.f842v);
                this.f825B = true;
                if (!z5) {
                    try {
                        C0515ca c0515ca = A1.r.f67A.f71d;
                        Activity activity2 = this.f832l;
                        InterfaceC0306Ie interfaceC0306Ie3 = this.f833m.f6936n;
                        if (interfaceC0306Ie3 != null) {
                            f6 = interfaceC0306Ie3.P();
                        } else {
                            f6 = null;
                        }
                        InterfaceC0306Ie interfaceC0306Ie4 = this.f833m.f6936n;
                        if (interfaceC0306Ie4 != null) {
                            str = interfaceC0306Ie4.E0();
                        } else {
                            str = null;
                        }
                        AdOverlayInfoParcel adOverlayInfoParcel2 = this.f833m;
                        E1.a aVar2 = adOverlayInfoParcel2.f6945w;
                        InterfaceC0306Ie interfaceC0306Ie5 = adOverlayInfoParcel2.f6936n;
                        if (interfaceC0306Ie5 != null) {
                            hVar = interfaceC0306Ie5.i();
                        } else {
                            hVar = null;
                        }
                        C0354Qe f7 = C0515ca.f(aVar2, f6, activity2, null, new C1073p6(), null, null, null, null, null, null, str, hVar, true, z6);
                        z8 = z6;
                        this.f834n = f7;
                        C0390We c0390We2 = f7.f9850k.f10198x;
                        AdOverlayInfoParcel adOverlayInfoParcel3 = this.f833m;
                        InterfaceC0638f9 interfaceC0638f9 = adOverlayInfoParcel3.f6948z;
                        InterfaceC0306Ie interfaceC0306Ie6 = adOverlayInfoParcel3.f6936n;
                        if (interfaceC0306Ie6 != null) {
                            aVar = interfaceC0306Ie6.J().f10810F;
                        }
                        c0390We2.r(null, interfaceC0638f9, null, adOverlayInfoParcel3.f6937o, adOverlayInfoParcel3.f6941s, true, null, aVar, null, null, null, null, null, null, null, null, null, null, null);
                        this.f834n.J().f10826q = new f5.h(3, this);
                        AdOverlayInfoParcel adOverlayInfoParcel4 = this.f833m;
                        String str2 = adOverlayInfoParcel4.f6944v;
                        if (str2 != null) {
                            this.f834n.loadUrl(str2);
                        } else {
                            String str3 = adOverlayInfoParcel4.f6940r;
                            if (str3 != null) {
                                this.f834n.loadDataWithBaseURL(adOverlayInfoParcel4.f6938p, str3, "text/html", "UTF-8", null);
                            } else {
                                throw new Exception("No URL or HTML to display in ad overlay.");
                            }
                        }
                        InterfaceC0306Ie interfaceC0306Ie7 = this.f833m.f6936n;
                        if (interfaceC0306Ie7 != null) {
                            interfaceC0306Ie7.O0(this);
                        }
                    } catch (Exception e) {
                        E1.k.f();
                        throw new Exception("Could not obtain webview for the overlay.", e);
                    }
                } else {
                    z8 = z6;
                    InterfaceC0306Ie interfaceC0306Ie8 = this.f833m.f6936n;
                    this.f834n = interfaceC0306Ie8;
                    interfaceC0306Ie8.Y(activity);
                }
                if (this.f833m.f6932G) {
                    CookieManager.getInstance().setAcceptThirdPartyCookies(this.f834n.m0(), false);
                }
                this.f834n.x0(this);
                interfaceC0306Ie = this.f833m.f6936n;
                if (interfaceC0306Ie != null) {
                    K3(this.f842v, interfaceC0306Ie.e0());
                }
                if (this.f833m.f6943u != 5) {
                    ViewParent parent = this.f834n.getParent();
                    if (parent != null && (parent instanceof ViewGroup)) {
                        ((ViewGroup) parent).removeView(this.f834n.L());
                    }
                    if (this.f841u) {
                        this.f834n.V();
                    }
                    if (this.f833m.f6932G && Build.VERSION.SDK_INT >= 24) {
                        Toolbar toolbar = new Toolbar(activity);
                        this.f829F = toolbar;
                        toolbar.setId(View.generateViewId());
                        this.f834n.L().setId(View.generateViewId());
                        this.f829F.setBackgroundColor(-12303292);
                        this.f829F.setVisibility(0);
                        this.f829F.setNavigationIcon(A1.r.f67A.g.b().getDrawable(R.drawable.admob_close_button_white_cross));
                        this.f829F.setNavigationOnClickListener(this.f845y);
                        this.f829F.setTitleMarginStart(0);
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                        layoutParams.addRule(10);
                        this.f842v.addView(this.f829F, layoutParams);
                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                        layoutParams2.addRule(3, this.f829F.getId());
                        layoutParams2.addRule(12);
                        this.f842v.addView(this.f834n.L(), layoutParams2);
                        I3(this.f829F);
                    } else {
                        this.f842v.addView(this.f834n.L(), -1, -1);
                    }
                }
                if (!z5 && !this.f843w) {
                    this.f834n.b0();
                }
                adOverlayInfoParcel = this.f833m;
                if (adOverlayInfoParcel.f6943u == 5) {
                    L3(z8);
                    if (this.f834n.d0()) {
                        M3(z8, true);
                        return;
                    }
                    return;
                }
                Pm pm = new Pm(activity, this, adOverlayInfoParcel.f6926A, adOverlayInfoParcel.f6927B);
                if (adOverlayInfoParcel != null) {
                    try {
                        InterfaceC1392wb interfaceC1392wb = adOverlayInfoParcel.f6931F;
                        if (interfaceC1392wb != null) {
                            interfaceC1392wb.q0(new d2.b(pm));
                            return;
                        }
                    } catch (e | RemoteException e4) {
                        throw new Exception(e4.getMessage(), e4);
                    }
                }
                throw new Exception("noioou");
            }
            z7 = false;
            E1.k.d("Delay onShow to next orientation change: " + z7);
            G3(this.f833m.f6942t);
            window.setFlags(16777216, 16777216);
            E1.k.d("Hardware acceleration on the AdActivity window enabled.");
            if (this.f841u) {
            }
            activity.setContentView(this.f842v);
            this.f825B = true;
            if (!z5) {
            }
            if (this.f833m.f6932G) {
            }
            this.f834n.x0(this);
            interfaceC0306Ie = this.f833m.f6936n;
            if (interfaceC0306Ie != null) {
            }
            if (this.f833m.f6943u != 5) {
            }
            if (!z5) {
                this.f834n.b0();
            }
            adOverlayInfoParcel = this.f833m;
            if (adOverlayInfoParcel.f6943u == 5) {
            }
        } else {
            throw new Exception("Invalid activity, no window available.");
        }
    }

    public final void I3(View view) {
        C0528cn e02;
        C0485bn W3;
        C1161r7 c1161r7 = AbstractC1293u7.f14426C4;
        r rVar = r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && (W3 = this.f834n.W()) != null) {
            synchronized (W3) {
                C0431ad c0431ad = W3.e;
                if (c0431ad != null) {
                    A1.r.f67A.f87v.getClass();
                    Si.o(new Ym(1, c0431ad, view));
                    return;
                }
                return;
            }
        }
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14421B4)).booleanValue() && (e02 = this.f834n.e0()) != null && ((Or) e02.f11654b.f12588q) == Or.f9659l) {
            Si si = A1.r.f67A.f87v;
            Pr pr = e02.f11653a;
            si.getClass();
            Si.o(new Wm(pr, view, 0));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0031, code lost:
    
        if (((java.lang.Boolean) B1.r.f441d.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14692x0)).booleanValue() != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0048, code lost:
    
        if (((java.lang.Boolean) B1.r.f441d.f444c.a(com.google.android.gms.internal.ads.AbstractC1293u7.f14687w0)).booleanValue() != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J3(Configuration configuration) {
        boolean z5;
        A1.i iVar;
        int i6;
        A1.i iVar2;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f833m;
        boolean z6 = true;
        boolean z7 = false;
        if (adOverlayInfoParcel != null && (iVar2 = adOverlayInfoParcel.f6947y) != null && iVar2.f35l) {
            z5 = true;
        } else {
            z5 = false;
        }
        com.bumptech.glide.manager.e eVar = A1.r.f67A.e;
        Activity activity = this.f832l;
        boolean q5 = eVar.q(activity, configuration);
        if (this.f841u && !z5) {
        }
        if (q5) {
        }
        AdOverlayInfoParcel adOverlayInfoParcel2 = this.f833m;
        if (adOverlayInfoParcel2 != null && (iVar = adOverlayInfoParcel2.f6947y) != null && iVar.f40q) {
            z7 = true;
        }
        Window window = activity.getWindow();
        if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.f14529V0)).booleanValue()) {
            View decorView = window.getDecorView();
            if (z6) {
                if (z7) {
                    i6 = 5894;
                } else {
                    i6 = 5380;
                }
            } else {
                i6 = 256;
            }
            decorView.setSystemUiVisibility(i6);
            return;
        }
        if (z6) {
            window.addFlags(1024);
            window.clearFlags(2048);
            if (z7) {
                window.getDecorView().setSystemUiVisibility(4098);
                return;
            }
            return;
        }
        window.addFlags(2048);
        window.clearFlags(1024);
    }

    public final void L() {
        AdOverlayInfoParcel adOverlayInfoParcel;
        j jVar;
        if (this.f832l.isFinishing() && !this.f826C) {
            this.f826C = true;
            InterfaceC0306Ie interfaceC0306Ie = this.f834n;
            if (interfaceC0306Ie != null) {
                interfaceC0306Ie.w0(this.f830G - 1);
                synchronized (this.f844x) {
                    try {
                        if (!this.f824A && this.f834n.A0()) {
                            C1161r7 c1161r7 = AbstractC1293u7.f14639n4;
                            r rVar = r.f441d;
                            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && !this.f827D && (adOverlayInfoParcel = this.f833m) != null && (jVar = adOverlayInfoParcel.f6935m) != null) {
                                jVar.O();
                            }
                            A3.h hVar = new A3.h(6, this);
                            this.f846z = hVar;
                            J.f6997l.postDelayed(hVar, ((Long) rVar.f444c.a(AbstractC1293u7.f14490O0)).longValue());
                            return;
                        }
                    } finally {
                    }
                }
            }
            r();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void L2(int i6, String[] strArr, int[] iArr) {
        b bVar;
        if (i6 == 12345) {
            Activity activity = this.f832l;
            if (activity != null) {
                AdOverlayInfoParcel adOverlayInfoParcel = this.f833m;
                if (adOverlayInfoParcel.f6943u == 5) {
                    bVar = this;
                } else {
                    bVar = null;
                }
                try {
                    adOverlayInfoParcel.f6931F.g2(strArr, iArr, new d2.b(new Pm(activity, bVar, null, null)));
                    return;
                } catch (RemoteException unused) {
                    return;
                }
            }
            throw new NullPointerException("Null activity");
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [D1.k, java.lang.Object] */
    public final void L3(boolean z5) {
        boolean z6;
        int i6;
        int i7;
        if (this.f833m.f6932G) {
            return;
        }
        C1161r7 c1161r7 = AbstractC1293u7.s4;
        r rVar = r.f441d;
        int intValue = ((Integer) rVar.f444c.a(c1161r7)).intValue();
        int i8 = 0;
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14507R0)).booleanValue() || z5) {
            z6 = true;
        } else {
            z6 = false;
        }
        ?? obj = new Object();
        obj.f866a = 0;
        obj.f867b = 0;
        obj.f868c = 0;
        obj.f869d = 50;
        if (true != z6) {
            i6 = 0;
        } else {
            i6 = intValue;
        }
        obj.f866a = i6;
        if (true != z6) {
            i8 = intValue;
        }
        obj.f867b = i8;
        obj.f868c = intValue;
        this.f836p = new l(this.f832l, obj, this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        if (true != z6) {
            i7 = 9;
        } else {
            i7 = 11;
        }
        layoutParams.addRule(i7);
        M3(z5, this.f833m.f6939q);
        this.f842v.addView(this.f836p, layoutParams);
        I3(this.f836p);
    }

    public final void M3(boolean z5, boolean z6) {
        boolean z7;
        boolean z8;
        AdOverlayInfoParcel adOverlayInfoParcel;
        A1.i iVar;
        AdOverlayInfoParcel adOverlayInfoParcel2;
        A1.i iVar2;
        C1161r7 c1161r7 = AbstractC1293u7.f14495P0;
        r rVar = r.f441d;
        boolean z9 = true;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue() && (adOverlayInfoParcel2 = this.f833m) != null && (iVar2 = adOverlayInfoParcel2.f6947y) != null && iVar2.f41r) {
            z7 = true;
        } else {
            z7 = false;
        }
        C1161r7 c1161r72 = AbstractC1293u7.f14501Q0;
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue() && (adOverlayInfoParcel = this.f833m) != null && (iVar = adOverlayInfoParcel.f6947y) != null && iVar.f42s) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (z5 && z6 && z7 && !z8) {
            InterfaceC0306Ie interfaceC0306Ie = this.f834n;
            try {
                JSONObject put = new JSONObject().put("message", "Custom close has been disabled for interstitial ads in this ad slot.").put("action", "useCustomClose");
                if (interfaceC0306Ie != null) {
                    interfaceC0306Ie.b("onError", put);
                }
            } catch (JSONException unused) {
                E1.k.f();
            }
        }
        l lVar = this.f836p;
        if (lVar != null) {
            if (!z8 && (!z6 || z7)) {
                z9 = false;
            }
            ImageButton imageButton = lVar.f870k;
            if (z9) {
                imageButton.setVisibility(8);
                if (((Long) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.f14518T0)).longValue() > 0) {
                    imageButton.animate().cancel();
                    imageButton.clearAnimation();
                    return;
                }
                return;
            }
            imageButton.setVisibility(0);
        }
    }

    public final void b() {
        this.f830G = 3;
        Activity activity = this.f832l;
        activity.finish();
        AdOverlayInfoParcel adOverlayInfoParcel = this.f833m;
        if (adOverlayInfoParcel != null && adOverlayInfoParcel.f6943u == 5) {
            activity.overridePendingTransition(0, 0);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void d() {
        this.f830G = 1;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void f1(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.f840t);
    }

    public final void h() {
        AdOverlayInfoParcel adOverlayInfoParcel = this.f833m;
        if (adOverlayInfoParcel != null && this.f837q) {
            G3(adOverlayInfoParcel.f6942t);
        }
        if (this.f838r != null) {
            this.f832l.setContentView(this.f842v);
            this.f825B = true;
            this.f838r.removeAllViews();
            this.f838r = null;
        }
        WebChromeClient.CustomViewCallback customViewCallback = this.f839s;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
            this.f839s = null;
        }
        this.f837q = false;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void n() {
        j jVar;
        h();
        AdOverlayInfoParcel adOverlayInfoParcel = this.f833m;
        if (adOverlayInfoParcel != null && (jVar = adOverlayInfoParcel.f6935m) != null) {
            jVar.w3();
        }
        if (!((Boolean) r.f441d.f444c.a(AbstractC1293u7.f14651p4)).booleanValue() && this.f834n != null && (!this.f832l.isFinishing() || this.f835o == null)) {
            this.f834n.onPause();
        }
        L();
    }

    public final void n1() {
        synchronized (this.f844x) {
            try {
                this.f824A = true;
                A3.h hVar = this.f846z;
                if (hVar != null) {
                    com.google.android.gms.ads.internal.util.F f6 = J.f6997l;
                    f6.removeCallbacks(hVar);
                    f6.post(this.f846z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void o() {
        InterfaceC0306Ie interfaceC0306Ie = this.f834n;
        if (interfaceC0306Ie != null) {
            try {
                this.f842v.removeView(interfaceC0306Ie.L());
            } catch (NullPointerException unused) {
            }
        }
        L();
    }

    public final void r() {
        InterfaceC0306Ie interfaceC0306Ie;
        j jVar;
        if (!this.f827D) {
            this.f827D = true;
            InterfaceC0306Ie interfaceC0306Ie2 = this.f834n;
            if (interfaceC0306Ie2 != null) {
                this.f842v.removeView(interfaceC0306Ie2.L());
                g gVar = this.f835o;
                if (gVar != null) {
                    this.f834n.Y((Context) gVar.e);
                    this.f834n.o0(false);
                    if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.Gb)).booleanValue() && this.f834n.getParent() != null) {
                        ((ViewGroup) this.f834n.getParent()).removeView(this.f834n.L());
                    }
                    ViewGroup viewGroup = (ViewGroup) this.f835o.f863d;
                    View L5 = this.f834n.L();
                    g gVar2 = this.f835o;
                    viewGroup.addView(L5, gVar2.f861b, (ViewGroup.LayoutParams) gVar2.f862c);
                    this.f835o = null;
                } else {
                    Activity activity = this.f832l;
                    if (activity.getApplicationContext() != null) {
                        this.f834n.Y(activity.getApplicationContext());
                    }
                }
                this.f834n = null;
            }
            AdOverlayInfoParcel adOverlayInfoParcel = this.f833m;
            if (adOverlayInfoParcel != null && (jVar = adOverlayInfoParcel.f6935m) != null) {
                jVar.U2(this.f830G);
            }
            AdOverlayInfoParcel adOverlayInfoParcel2 = this.f833m;
            if (adOverlayInfoParcel2 != null && (interfaceC0306Ie = adOverlayInfoParcel2.f6936n) != null) {
                K3(this.f833m.f6936n.L(), interfaceC0306Ie.e0());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void s() {
        j jVar;
        AdOverlayInfoParcel adOverlayInfoParcel = this.f833m;
        if (adOverlayInfoParcel != null && (jVar = adOverlayInfoParcel.f6935m) != null) {
            jVar.v2();
        }
        J3(this.f832l.getResources().getConfiguration());
        if (!((Boolean) r.f441d.f444c.a(AbstractC1293u7.f14651p4)).booleanValue()) {
            InterfaceC0306Ie interfaceC0306Ie = this.f834n;
            if (interfaceC0306Ie != null && !interfaceC0306Ie.N()) {
                this.f834n.onResume();
            } else {
                E1.k.h("The webview does not exist. Ignoring action.");
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void t() {
        if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.f14651p4)).booleanValue() && this.f834n != null && (!this.f832l.isFinishing() || this.f835o == null)) {
            this.f834n.onPause();
        }
        L();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final boolean t2() {
        this.f830G = 1;
        if (this.f834n == null) {
            return true;
        }
        if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.Y7)).booleanValue() && this.f834n.canGoBack()) {
            this.f834n.goBack();
            return false;
        }
        boolean Q02 = this.f834n.Q0();
        if (!Q02) {
            this.f834n.a("onbackblocked", Collections.EMPTY_MAP);
        }
        return Q02;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void w() {
        if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.f14651p4)).booleanValue()) {
            InterfaceC0306Ie interfaceC0306Ie = this.f834n;
            if (interfaceC0306Ie != null && !interfaceC0306Ie.N()) {
                this.f834n.onResume();
            } else {
                E1.k.h("The webview does not exist. Ignoring action.");
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void x0(InterfaceC1722a interfaceC1722a) {
        J3((Configuration) d2.b.U2(interfaceC1722a));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void z() {
        this.f825B = true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void u() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0262Cb
    public final void c2(int i6, int i7, Intent intent) {
    }
}
