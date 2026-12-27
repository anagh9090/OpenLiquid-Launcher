package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Qe, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0354Qe extends FrameLayout implements InterfaceC0306Ie {

    /* renamed from: k, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC0366Se f9850k;

    /* renamed from: l, reason: collision with root package name */
    public final C0431ad f9851l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f9852m;

    public C0354Qe(ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se) {
        super(viewTreeObserverOnGlobalLayoutListenerC0366Se.getContext());
        this.f9852m = new AtomicBoolean();
        this.f9850k = viewTreeObserverOnGlobalLayoutListenerC0366Se;
        this.f9851l = new C0431ad(viewTreeObserverOnGlobalLayoutListenerC0366Se.f10184k.f11480c, this, this);
        addView(viewTreeObserverOnGlobalLayoutListenerC0366Se);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final T5 A() {
        return this.f9850k.A();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final boolean A0() {
        return this.f9850k.A0();
    }

    @Override // A1.k
    public final void B() {
        this.f9850k.B();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void B0(InterfaceC1075p8 interfaceC1075p8) {
        this.f9850k.B0(interfaceC1075p8);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void C(D1.c cVar, boolean z5, boolean z6) {
        this.f9850k.C(cVar, z5, z6);
    }

    @Override // com.google.android.gms.internal.ads.E5
    public final void C0(D5 d52) {
        this.f9850k.C0(d52);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void D(boolean z5) {
        this.f9850k.D(z5);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final boolean D0() {
        return this.f9852m.get();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void E(C1539zq c1539zq, Bq bq) {
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = this.f9850k;
        viewTreeObserverOnGlobalLayoutListenerC0366Se.f10194t = c1539zq;
        viewTreeObserverOnGlobalLayoutListenerC0366Se.f10195u = bq;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final String E0() {
        return this.f9850k.E0();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void F(int i6, boolean z5, boolean z6) {
        this.f9850k.F(i6, z5, z6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void F0(int i6) {
        this.f9850k.F0(i6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final D1.b G() {
        return this.f9850k.G();
    }

    public final void H(String str, String str2) {
        this.f9850k.q0(str, str2);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void H0(boolean z5) {
        this.f9850k.H0(z5);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void I(int i6) {
        this.f9850k.I(i6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void I0(ViewTreeObserverOnGlobalLayoutListenerC1225sk viewTreeObserverOnGlobalLayoutListenerC1225sk) {
        this.f9850k.I0(viewTreeObserverOnGlobalLayoutListenerC1225sk);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final C0390We J() {
        return this.f9850k.f10198x;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void J0(C0528cn c0528cn) {
        this.f9850k.J0(c0528cn);
    }

    public final void K() {
        String str;
        C0528cn e02;
        C0485bn W3;
        TextView textView = new TextView(getContext());
        A1.r rVar = A1.r.f67A;
        com.google.android.gms.ads.internal.util.J j6 = rVar.f70c;
        Resources b2 = rVar.g.b();
        if (b2 != null) {
            str = b2.getString(R.string.s7);
        } else {
            str = "Test Ad";
        }
        textView.setText(str);
        textView.setTextSize(15.0f);
        textView.setTextColor(-1);
        textView.setPadding(5, 0, 5, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-12303292);
        gradientDrawable.setCornerRadius(8.0f);
        textView.setBackground(gradientDrawable);
        addView(textView, new FrameLayout.LayoutParams(-2, -2, 49));
        bringChildToFront(textView);
        C1161r7 c1161r7 = AbstractC1293u7.f14426C4;
        B1.r rVar2 = B1.r.f441d;
        boolean booleanValue = ((Boolean) rVar2.f444c.a(c1161r7)).booleanValue();
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = this.f9850k;
        if (booleanValue && (W3 = viewTreeObserverOnGlobalLayoutListenerC0366Se.W()) != null) {
            synchronized (W3) {
                C0431ad c0431ad = W3.e;
                if (c0431ad != null) {
                    rVar.f87v.getClass();
                    Si.o(new Ym(1, c0431ad, textView));
                    return;
                }
                return;
            }
        }
        if (((Boolean) rVar2.f444c.a(AbstractC1293u7.f14421B4)).booleanValue() && (e02 = viewTreeObserverOnGlobalLayoutListenerC0366Se.e0()) != null && ((Or) e02.f11654b.f12588q) == Or.f9659l) {
            Si si = rVar.f87v;
            Pr pr = e02.f11653a;
            si.getClass();
            Si.o(new Wm(pr, textView, 0));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void K0(String str, InterfaceC0944m9 interfaceC0944m9) {
        this.f9850k.K0(str, interfaceC0944m9);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final View L() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void L0(String str, String str2) {
        this.f9850k.L0(str, str2);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void M(C0485bn c0485bn) {
        this.f9850k.M(c0485bn);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final ArrayList M0() {
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt != this.f9850k) {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final boolean N() {
        return this.f9850k.N();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void N0(boolean z5) {
        this.f9850k.N0(z5);
    }

    public final void O(T5 t5) {
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = this.f9850k;
        synchronized (viewTreeObserverOnGlobalLayoutListenerC0366Se) {
            viewTreeObserverOnGlobalLayoutListenerC0366Se.f10167P = t5;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void O0(D1.b bVar) {
        this.f9850k.O0(bVar);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final I2.F P() {
        return this.f9850k.P();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void P0(I2.F f6) {
        this.f9850k.P0(f6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void Q(boolean z5, int i6, String str, boolean z6, boolean z7) {
        this.f9850k.Q(z5, i6, str, z6, z7);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final boolean Q0() {
        return this.f9850k.Q0();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final InterfaceC1075p8 R() {
        return this.f9850k.R();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final Jq S() {
        return this.f9850k.f10187m;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final W2.a T() {
        return this.f9850k.T();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void V() {
        setBackgroundColor(0);
        this.f9850k.setBackgroundColor(0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final C0485bn W() {
        return this.f9850k.W();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void X(long j6, boolean z5) {
        this.f9850k.X(j6, z5);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void Y(Context context) {
        this.f9850k.Y(context);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final D1.b Z() {
        return this.f9850k.Z();
    }

    @Override // com.google.android.gms.internal.ads.R9
    public final void a(String str, Map map) {
        this.f9850k.a(str, map);
    }

    @Override // com.google.android.gms.internal.ads.R9
    public final void b(String str, JSONObject jSONObject) {
        this.f9850k.b(str, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void b0() {
        this.f9850k.b0();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final int c() {
        return this.f9850k.c();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void c0() {
        this.f9850k.c0();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final boolean canGoBack() {
        return this.f9850k.canGoBack();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final Activity d() {
        return this.f9850k.f10184k.f11478a;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final boolean d0() {
        return this.f9850k.d0();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void destroy() {
        C0485bn W3;
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = this.f9850k;
        C0528cn e02 = viewTreeObserverOnGlobalLayoutListenerC0366Se.e0();
        if (e02 != null) {
            com.google.android.gms.ads.internal.util.F f6 = com.google.android.gms.ads.internal.util.J.f6997l;
            f6.post(new G4(16, e02));
            f6.postDelayed(new RunnableC0342Oe(viewTreeObserverOnGlobalLayoutListenerC0366Se, 0), ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.f14415A4)).intValue());
        } else if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14426C4)).booleanValue() && (W3 = viewTreeObserverOnGlobalLayoutListenerC0366Se.W()) != null) {
            com.google.android.gms.ads.internal.util.J.f6997l.post(new Rv(15, this, W3));
        } else {
            viewTreeObserverOnGlobalLayoutListenerC0366Se.destroy();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final C0528cn e0() {
        return this.f9850k.e0();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final int g() {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14694x3)).booleanValue()) {
            return this.f9850k.getMeasuredWidth();
        }
        return getMeasuredWidth();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final L4 g0() {
        return this.f9850k.f10186l;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void goBack() {
        this.f9850k.goBack();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final int h() {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14694x3)).booleanValue()) {
            return this.f9850k.getMeasuredHeight();
        }
        return getMeasuredHeight();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final Context h0() {
        return this.f9850k.f10184k.f11480c;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final m2.h i() {
        return this.f9850k.f10191q;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final Bq i0() {
        return this.f9850k.f10195u;
    }

    @Override // A1.k
    public final void j() {
        this.f9850k.j();
    }

    @Override // com.google.android.gms.internal.ads.Ri
    public final void j0() {
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = this.f9850k;
        if (viewTreeObserverOnGlobalLayoutListenerC0366Se != null) {
            viewTreeObserverOnGlobalLayoutListenerC0366Se.j0();
        }
    }

    @Override // com.google.android.gms.internal.ads.W9
    public final void l(String str, JSONObject jSONObject) {
        this.f9850k.r0(str, jSONObject.toString());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void l0(String str, InterfaceC0944m9 interfaceC0944m9) {
        this.f9850k.l0(str, interfaceC0944m9);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void loadData(String str, String str2, String str3) {
        this.f9850k.loadData(str, "text/html", str3);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        this.f9850k.loadDataWithBaseURL(str, str2, "text/html", "UTF-8", null);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void loadUrl(String str) {
        this.f9850k.loadUrl(str);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final E1.a m() {
        return this.f9850k.f10189o;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final WebView m0() {
        return this.f9850k;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final C0431ad n() {
        return this.f9851l;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final C1049oj o() {
        return this.f9850k.f10173V;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void o0(boolean z5) {
        this.f9850k.o0(z5);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void onPause() {
        AbstractC0329Md abstractC0329Md;
        C0431ad c0431ad = this.f9851l;
        c0431ad.getClass();
        W1.w.b("onPause must be called from the UI thread.");
        C0347Pd c0347Pd = (C0347Pd) c0431ad.f11335o;
        if (c0347Pd != null && (abstractC0329Md = c0347Pd.f9724q) != null) {
            abstractC0329Md.s();
        }
        this.f9850k.onPause();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void onResume() {
        this.f9850k.onResume();
    }

    public final void p() {
        C0431ad c0431ad = this.f9851l;
        c0431ad.getClass();
        W1.w.b("onDestroy must be called from the UI thread.");
        C0347Pd c0347Pd = (C0347Pd) c0431ad.f11335o;
        if (c0347Pd != null) {
            c0347Pd.f9722o.a();
            AbstractC0329Md abstractC0329Md = c0347Pd.f9724q;
            if (abstractC0329Md != null) {
                abstractC0329Md.x();
            }
            c0347Pd.b();
            ((C0354Qe) c0431ad.f11334n).removeView((C0347Pd) c0431ad.f11335o);
            c0431ad.f11335o = null;
        }
        this.f9850k.p();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final boolean p0() {
        return this.f9850k.p0();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final C1539zq q() {
        return this.f9850k.f10194t;
    }

    public final void r() {
        float f6;
        HashMap hashMap = new HashMap(3);
        A1.r rVar = A1.r.f67A;
        hashMap.put("app_muted", String.valueOf(rVar.f73h.d()));
        hashMap.put("app_volume", String.valueOf(rVar.f73h.a()));
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = this.f9850k;
        AudioManager audioManager = (AudioManager) viewTreeObserverOnGlobalLayoutListenerC0366Se.getContext().getSystemService("audio");
        if (audioManager != null) {
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            int streamVolume = audioManager.getStreamVolume(3);
            if (streamMaxVolume != 0) {
                f6 = streamVolume / streamMaxVolume;
                hashMap.put("device_volume", String.valueOf(f6));
                viewTreeObserverOnGlobalLayoutListenerC0366Se.a("volume", hashMap);
            }
        }
        f6 = 0.0f;
        hashMap.put("device_volume", String.valueOf(f6));
        viewTreeObserverOnGlobalLayoutListenerC0366Se.a("volume", hashMap);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final String s() {
        return this.f9850k.s();
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        this.f9850k.setOnClickListener(onClickListener);
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f9850k.setOnTouchListener(onTouchListener);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f9850k.setWebChromeClient(webChromeClient);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void setWebViewClient(WebViewClient webViewClient) {
        this.f9850k.setWebViewClient(webViewClient);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void t() {
        this.f9850k.t();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final BinderC0378Ue u() {
        return this.f9850k.u();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void u0(boolean z5, int i6, String str, String str2, boolean z6) {
        this.f9850k.u0(z5, i6, str, str2, z6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void v(BinderC0378Ue binderC0378Ue) {
        this.f9850k.v(binderC0378Ue);
    }

    @Override // com.google.android.gms.internal.ads.Ri
    public final void v0() {
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = this.f9850k;
        if (viewTreeObserverOnGlobalLayoutListenerC0366Se != null) {
            viewTreeObserverOnGlobalLayoutListenerC0366Se.v0();
        }
    }

    public final void w(boolean z5) {
        this.f9850k.f10198x.f10816L = z5;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void w0(int i6) {
        this.f9850k.w0(i6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void x(int i6) {
        C0347Pd c0347Pd = (C0347Pd) this.f9851l.f11335o;
        if (c0347Pd != null) {
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14702z)).booleanValue()) {
                c0347Pd.f9719l.setBackgroundColor(i6);
                c0347Pd.f9720m.setBackgroundColor(i6);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void x0(D1.b bVar) {
        this.f9850k.x0(bVar);
    }

    @Override // B1.InterfaceC0005a
    public final void y() {
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = this.f9850k;
        if (viewTreeObserverOnGlobalLayoutListenerC0366Se != null) {
            viewTreeObserverOnGlobalLayoutListenerC0366Se.y();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void y0(String str, AbstractC1088pe abstractC1088pe) {
        this.f9850k.y0(str, abstractC1088pe);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0306Ie
    public final void z(boolean z5) {
        this.f9850k.z(z5);
    }
}
