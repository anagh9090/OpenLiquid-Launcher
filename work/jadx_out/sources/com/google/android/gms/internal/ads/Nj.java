package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import d2.InterfaceC1722a;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Nj extends B8 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Yj {

    /* renamed from: z, reason: collision with root package name */
    public static final Iu f9469z;

    /* renamed from: l, reason: collision with root package name */
    public final String f9470l;

    /* renamed from: n, reason: collision with root package name */
    public FrameLayout f9472n;

    /* renamed from: o, reason: collision with root package name */
    public FrameLayout f9473o;

    /* renamed from: p, reason: collision with root package name */
    public final C0250Ad f9474p;

    /* renamed from: q, reason: collision with root package name */
    public View f9475q;

    /* renamed from: s, reason: collision with root package name */
    public Cj f9477s;

    /* renamed from: t, reason: collision with root package name */
    public F5 f9478t;

    /* renamed from: v, reason: collision with root package name */
    public InterfaceC1382w8 f9480v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f9481w;

    /* renamed from: y, reason: collision with root package name */
    public GestureDetector f9483y;

    /* renamed from: m, reason: collision with root package name */
    public HashMap f9471m = new HashMap();

    /* renamed from: u, reason: collision with root package name */
    public InterfaceC1722a f9479u = null;

    /* renamed from: x, reason: collision with root package name */
    public boolean f9482x = false;

    /* renamed from: r, reason: collision with root package name */
    public final int f9476r = 242402000;

    static {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        Object[] objArr = {"2011", "1009", "3010"};
        Ct.A(3, objArr);
        f9469z = AbstractC1191ru.l(3, objArr);
    }

    public Nj(FrameLayout frameLayout, FrameLayout frameLayout2) {
        String str;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2 = null;
        this.f9472n = frameLayout;
        this.f9473o = frameLayout2;
        String canonicalName = frameLayout.getClass().getCanonicalName();
        if ("com.google.android.gms.ads.formats.NativeContentAdView".equals(canonicalName)) {
            str = "1007";
        } else if ("com.google.android.gms.ads.formats.NativeAppInstallAdView".equals(canonicalName)) {
            str = "2009";
        } else {
            "com.google.android.gms.ads.formats.UnifiedNativeAdView".equals(canonicalName);
            str = "3012";
        }
        this.f9470l = str;
        C0515ca c0515ca = A1.r.f67A.f91z;
        ViewTreeObserverOnGlobalLayoutListenerC0299Hd viewTreeObserverOnGlobalLayoutListenerC0299Hd = new ViewTreeObserverOnGlobalLayoutListenerC0299Hd(frameLayout, this);
        View view = (View) ((WeakReference) viewTreeObserverOnGlobalLayoutListenerC0299Hd.f15282k).get();
        ViewTreeObserver viewTreeObserver3 = (view == null || (viewTreeObserver3 = view.getViewTreeObserver()) == null || !viewTreeObserver3.isAlive()) ? null : viewTreeObserver3;
        if (viewTreeObserver3 != null) {
            viewTreeObserverOnGlobalLayoutListenerC0299Hd.i1(viewTreeObserver3);
        }
        ViewTreeObserverOnScrollChangedListenerC0305Id viewTreeObserverOnScrollChangedListenerC0305Id = new ViewTreeObserverOnScrollChangedListenerC0305Id(frameLayout, this);
        View view2 = (View) ((WeakReference) viewTreeObserverOnScrollChangedListenerC0305Id.f15282k).get();
        if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            viewTreeObserver2 = viewTreeObserver;
        }
        if (viewTreeObserver2 != null) {
            viewTreeObserverOnScrollChangedListenerC0305Id.i1(viewTreeObserver2);
        }
        this.f9474p = AbstractC0257Bd.e;
        this.f9478t = new F5(this.f9472n.getContext(), this.f9472n);
        frameLayout.setOnTouchListener(this);
        frameLayout.setOnClickListener(this);
    }

    @Override // com.google.android.gms.internal.ads.C8
    public final synchronized InterfaceC1722a E(String str) {
        return new d2.b(Q(str));
    }

    public final synchronized void G3(String str) {
        DisplayMetrics displayMetrics;
        try {
            View frameLayout = new FrameLayout(this.f9473o.getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            Context context = this.f9473o.getContext();
            frameLayout.setClickable(false);
            frameLayout.setFocusable(false);
            if (!TextUtils.isEmpty(str)) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                Resources resources = context.getResources();
                if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                    try {
                        byte[] decode = Base64.decode(str, 0);
                        BitmapDrawable bitmapDrawable = new BitmapDrawable(BitmapFactory.decodeByteArray(decode, 0, decode.length));
                        bitmapDrawable.setTargetDensity(displayMetrics.densityDpi);
                        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                        bitmapDrawable.setTileModeXY(tileMode, tileMode);
                        frameLayout.setBackground(bitmapDrawable);
                    } catch (IllegalArgumentException unused) {
                        E1.k.j(5);
                    }
                }
            }
            this.f9473o.addView(frameLayout);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.C8
    public final synchronized void H1(d2.b bVar, int i6) {
    }

    public final synchronized void H3() {
        this.f9474p.execute(new G4(26, this));
    }

    public final synchronized void I3() {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Ba)).booleanValue() && this.f9477s.q() != 0) {
            this.f9483y = new GestureDetector(this.f9472n.getContext(), new Qj(this.f9477s, this));
        }
    }

    @Override // com.google.android.gms.internal.ads.C8
    public final synchronized void N1(InterfaceC1722a interfaceC1722a) {
        if (this.f9482x) {
            return;
        }
        Object U22 = d2.b.U2(interfaceC1722a);
        if (!(U22 instanceof Cj)) {
            E1.k.h("Not an instance of native engine. This is most likely a transient error");
            return;
        }
        Cj cj = this.f9477s;
        if (cj != null) {
            cj.l(this);
        }
        H3();
        Cj cj2 = (Cj) U22;
        this.f9477s = cj2;
        cj2.k(this);
        this.f9477s.g(this.f9472n);
        Cj cj3 = this.f9477s;
        FrameLayout frameLayout = this.f9473o;
        C0528cn T5 = cj3.f7523k.T();
        if (cj3.f7526n.c() && T5 != null && frameLayout != null) {
            Si si = A1.r.f67A.f87v;
            Pr pr = T5.f11653a;
            si.getClass();
            Si.o(new Wm(pr, frameLayout, 0));
        }
        if (this.f9481w) {
            this.f9477s.f7518C.b(this.f9480v);
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14706z3)).booleanValue() && !TextUtils.isEmpty(this.f9477s.f7526n.b())) {
            G3(this.f9477s.f7526n.b());
        }
        I3();
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final synchronized View Q(String str) {
        WeakReference weakReference;
        if (!this.f9482x && (weakReference = (WeakReference) this.f9471m.get(str)) != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.C8
    public final synchronized void Q0(InterfaceC1382w8 interfaceC1382w8) {
        if (!this.f9482x) {
            this.f9481w = true;
            this.f9480v = interfaceC1382w8;
            Cj cj = this.f9477s;
            if (cj != null) {
                cj.f7518C.b(interfaceC1382w8);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final /* synthetic */ View c() {
        return this.f9472n;
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final F5 d() {
        return this.f9478t;
    }

    @Override // com.google.android.gms.internal.ads.C8
    public final synchronized void d2(InterfaceC1722a interfaceC1722a) {
        this.f9477s.j((View) d2.b.U2(interfaceC1722a));
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final FrameLayout g() {
        return this.f9473o;
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final InterfaceC1722a i() {
        return this.f9479u;
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final synchronized String k() {
        return this.f9470l;
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final synchronized Map l() {
        return this.f9471m;
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final synchronized Map m() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final synchronized JSONObject n() {
        Cj cj = this.f9477s;
        if (cj != null) {
            return cj.z(this.f9472n, l(), o());
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final synchronized Map o() {
        return this.f9471m;
    }

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View view) {
        Cj cj = this.f9477s;
        if (cj != null && cj.m()) {
            this.f9477s.B();
            this.f9477s.c(view, this.f9472n, l(), o(), false);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        Cj cj = this.f9477s;
        if (cj != null) {
            FrameLayout frameLayout = this.f9472n;
            cj.b(frameLayout, l(), o(), Cj.n(frameLayout));
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        Cj cj = this.f9477s;
        if (cj != null) {
            FrameLayout frameLayout = this.f9472n;
            cj.b(frameLayout, l(), o(), Cj.n(frameLayout));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        Cj cj = this.f9477s;
        if (cj != null) {
            cj.h(view, motionEvent, this.f9472n);
            if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Ba)).booleanValue() && this.f9483y != null && this.f9477s.q() != 0) {
                this.f9483y.onTouchEvent(motionEvent);
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final synchronized JSONObject p() {
        Cj cj = this.f9477s;
        if (cj != null) {
            return cj.A(this.f9472n, l(), o());
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.C8
    public final synchronized void p0(InterfaceC1722a interfaceC1722a) {
        if (this.f9482x) {
            return;
        }
        this.f9479u = interfaceC1722a;
    }

    @Override // com.google.android.gms.internal.ads.C8
    public final synchronized void r() {
        try {
            if (this.f9482x) {
                return;
            }
            Cj cj = this.f9477s;
            if (cj != null) {
                cj.l(this);
                this.f9477s = null;
            }
            this.f9471m.clear();
            this.f9472n.removeAllViews();
            this.f9473o.removeAllViews();
            this.f9471m = null;
            this.f9472n = null;
            this.f9473o = null;
            this.f9475q = null;
            this.f9478t = null;
            this.f9482x = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final synchronized void s2(View view, String str) {
        if (!this.f9482x) {
            if (view == null) {
                this.f9471m.remove(str);
                return;
            }
            this.f9471m.put(str, new WeakReference(view));
            if (!"1098".equals(str) && !"3011".equals(str)) {
                if (c2.a.l0(this.f9476r)) {
                    view.setOnTouchListener(this);
                }
                view.setClickable(true);
                view.setOnClickListener(this);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.C8
    public final synchronized void z0(InterfaceC1722a interfaceC1722a, String str) {
        s2((View) d2.b.U2(interfaceC1722a), str);
    }

    @Override // com.google.android.gms.internal.ads.C8
    public final void z2(InterfaceC1722a interfaceC1722a) {
        onTouch(this.f9472n, (MotionEvent) d2.b.U2(interfaceC1722a));
    }
}
