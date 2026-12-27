package com.google.android.gms.internal.ads;

import android.os.Parcel;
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
public final class Mj extends AbstractBinderC1423x5 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Yj {

    /* renamed from: k, reason: collision with root package name */
    public final WeakReference f9346k;

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f9347l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap f9348m;

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f9349n;

    /* renamed from: o, reason: collision with root package name */
    public Cj f9350o;

    /* renamed from: p, reason: collision with root package name */
    public final F5 f9351p;

    public Mj(View view, HashMap hashMap, HashMap hashMap2) {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewHolderDelegate");
        ViewTreeObserver viewTreeObserver;
        this.f9347l = new HashMap();
        this.f9348m = new HashMap();
        this.f9349n = new HashMap();
        view.setOnTouchListener(this);
        view.setOnClickListener(this);
        C0515ca c0515ca = A1.r.f67A.f91z;
        ViewTreeObserverOnGlobalLayoutListenerC0299Hd viewTreeObserverOnGlobalLayoutListenerC0299Hd = new ViewTreeObserverOnGlobalLayoutListenerC0299Hd(view, this);
        View view2 = (View) ((WeakReference) viewTreeObserverOnGlobalLayoutListenerC0299Hd.f15282k).get();
        ViewTreeObserver viewTreeObserver2 = null;
        ViewTreeObserver viewTreeObserver3 = (view2 == null || (viewTreeObserver3 = view2.getViewTreeObserver()) == null || !viewTreeObserver3.isAlive()) ? null : viewTreeObserver3;
        if (viewTreeObserver3 != null) {
            viewTreeObserverOnGlobalLayoutListenerC0299Hd.i1(viewTreeObserver3);
        }
        ViewTreeObserverOnScrollChangedListenerC0305Id viewTreeObserverOnScrollChangedListenerC0305Id = new ViewTreeObserverOnScrollChangedListenerC0305Id(view, this);
        View view3 = (View) ((WeakReference) viewTreeObserverOnScrollChangedListenerC0305Id.f15282k).get();
        if (view3 != null && (viewTreeObserver = view3.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            viewTreeObserver2 = viewTreeObserver;
        }
        if (viewTreeObserver2 != null) {
            viewTreeObserverOnScrollChangedListenerC0305Id.i1(viewTreeObserver2);
        }
        this.f9346k = new WeakReference(view);
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            View view4 = (View) entry.getValue();
            if (view4 != null) {
                this.f9347l.put(str, new WeakReference(view4));
                if (!"1098".equals(str) && !"3011".equals(str)) {
                    view4.setOnTouchListener(this);
                    view4.setClickable(true);
                    view4.setOnClickListener(this);
                }
            }
        }
        this.f9349n.putAll(this.f9347l);
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            View view5 = (View) entry2.getValue();
            if (view5 != null) {
                this.f9348m.put((String) entry2.getKey(), new WeakReference(view5));
                view5.setOnTouchListener(this);
                view5.setClickable(false);
            }
        }
        this.f9349n.putAll(this.f9348m);
        this.f9351p = new F5(view.getContext(), view);
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return false;
                }
                InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                synchronized (this) {
                    try {
                        if (this.f9350o != null) {
                            Object U22 = d2.b.U2(A22);
                            if (!(U22 instanceof View)) {
                                E1.k.h("Calling NativeAdViewHolderNonagonDelegate.setClickConfirmingView with wrong wrapped object");
                            }
                            this.f9350o.j((View) U22);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                j();
            }
        } else {
            InterfaceC1722a A23 = d2.b.A2(parcel.readStrongBinder());
            AbstractC1467y5.b(parcel);
            G3(A23);
        }
        parcel2.writeNoException();
        return true;
    }

    public final synchronized void G3(InterfaceC1722a interfaceC1722a) {
        Object U22 = d2.b.U2(interfaceC1722a);
        if (!(U22 instanceof Cj)) {
            E1.k.h("Not an instance of InternalNativeAd. This is most likely a transient error");
            return;
        }
        Cj cj = this.f9350o;
        if (cj != null) {
            cj.l(this);
        }
        Cj cj2 = (Cj) U22;
        if (cj2.f7526n.d()) {
            this.f9350o = cj2;
            cj2.k(this);
            this.f9350o.g(c());
            return;
        }
        E1.k.e("Your account must be enabled to use this feature. Talk to your account manager to request this feature for your account.");
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final synchronized View Q(String str) {
        WeakReference weakReference = (WeakReference) this.f9349n.get(str);
        if (weakReference == null) {
            return null;
        }
        return (View) weakReference.get();
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final View c() {
        return (View) this.f9346k.get();
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final F5 d() {
        return this.f9351p;
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final FrameLayout g() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final synchronized InterfaceC1722a i() {
        return null;
    }

    public final synchronized void j() {
        Cj cj = this.f9350o;
        if (cj != null) {
            cj.l(this);
            this.f9350o = null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // com.google.android.gms.internal.ads.Yj
    public final synchronized String k() {
        return "1007";
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final synchronized Map l() {
        return this.f9349n;
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final synchronized Map m() {
        return this.f9348m;
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final synchronized JSONObject n() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final synchronized Map o() {
        return this.f9347l;
    }

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View view) {
        Cj cj = this.f9350o;
        if (cj != null) {
            cj.c(view, c(), l(), o(), true);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        Cj cj = this.f9350o;
        if (cj != null) {
            cj.b(c(), l(), o(), Cj.n(c()));
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        Cj cj = this.f9350o;
        if (cj != null) {
            cj.b(c(), l(), o(), Cj.n(c()));
        }
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View view, MotionEvent motionEvent) {
        Cj cj = this.f9350o;
        if (cj != null) {
            cj.h(view, motionEvent, c());
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final synchronized JSONObject p() {
        Cj cj = this.f9350o;
        if (cj != null) {
            return cj.A(c(), l(), o());
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.Yj
    public final synchronized void s2(View view, String str) {
        this.f9349n.put(str, new WeakReference(view));
        if (!"1098".equals(str) && !"3011".equals(str)) {
            this.f9347l.put(str, new WeakReference(view));
            view.setClickable(true);
            view.setOnClickListener(this);
            view.setOnTouchListener(this);
        }
    }
}
