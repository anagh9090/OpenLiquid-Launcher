package com.google.android.gms.internal.ads;

import B1.InterfaceC0045u0;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import d2.InterfaceC1722a;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.sk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1225sk extends AbstractBinderC1423x5 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, M9 {

    /* renamed from: k, reason: collision with root package name */
    public View f14145k;

    /* renamed from: l, reason: collision with root package name */
    public InterfaceC0045u0 f14146l;

    /* renamed from: m, reason: collision with root package name */
    public Cj f14147m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f14148n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f14149o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.google.android.gms.internal.ads.sk] */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.google.android.gms.internal.ads.x5, com.google.android.gms.internal.ads.O9] */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        Ej ej;
        InterfaceC0045u0 interfaceC0045u0 = null;
        r2 = null;
        r2 = null;
        InterfaceC1382w8 a6 = null;
        O9 o9 = null;
        if (i6 != 3) {
            if (i6 != 4) {
                if (i6 != 5) {
                    if (i6 != 6) {
                        if (i6 != 7) {
                            return false;
                        }
                        W1.w.b("#008 Must be called on the main UI thread.");
                        if (this.f14148n) {
                            E1.k.e("getVideoController: Instream ad should not be used after destroyed");
                        } else {
                            Cj cj = this.f14147m;
                            if (cj != null && (ej = cj.f7518C) != null) {
                                a6 = ej.a();
                            }
                        }
                        parcel2.writeNoException();
                        AbstractC1467y5.e(parcel2, a6);
                    } else {
                        InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                        AbstractC1467y5.b(parcel);
                        W1.w.b("#008 Must be called on the main UI thread.");
                        G3(A22, new AbstractBinderC1423x5("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback"));
                        parcel2.writeNoException();
                    }
                } else {
                    InterfaceC1722a A23 = d2.b.A2(parcel.readStrongBinder());
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
                        if (queryLocalInterface instanceof O9) {
                            o9 = (O9) queryLocalInterface;
                        } else {
                            o9 = new AbstractC1379w5(readStrongBinder, "com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback", 0);
                        }
                    }
                    AbstractC1467y5.b(parcel);
                    G3(A23, o9);
                    parcel2.writeNoException();
                }
            } else {
                W1.w.b("#008 Must be called on the main UI thread.");
                I3();
                Cj cj2 = this.f14147m;
                if (cj2 != null) {
                    cj2.x();
                }
                this.f14147m = null;
                this.f14145k = null;
                this.f14146l = null;
                this.f14148n = true;
                parcel2.writeNoException();
            }
        } else {
            W1.w.b("#008 Must be called on the main UI thread.");
            if (this.f14148n) {
                E1.k.e("getVideoController: Instream ad should not be used after destroyed");
            } else {
                interfaceC0045u0 = this.f14146l;
            }
            parcel2.writeNoException();
            AbstractC1467y5.e(parcel2, interfaceC0045u0);
        }
        return true;
    }

    public final void G3(InterfaceC1722a interfaceC1722a, O9 o9) {
        String str;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        W1.w.b("#008 Must be called on the main UI thread.");
        if (this.f14148n) {
            E1.k.e("Instream ad can not be shown after destroy().");
            try {
                o9.D(2);
                return;
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
                return;
            }
        }
        View view = this.f14145k;
        if (view != null && this.f14146l != null) {
            if (this.f14149o) {
                E1.k.e("Instream ad should not be used again.");
                try {
                    o9.D(1);
                    return;
                } catch (RemoteException e4) {
                    E1.k.i("#007 Could not call remote method.", e4);
                    return;
                }
            }
            this.f14149o = true;
            I3();
            ((ViewGroup) d2.b.U2(interfaceC1722a)).addView(this.f14145k, new ViewGroup.LayoutParams(-1, -1));
            C0515ca c0515ca = A1.r.f67A.f91z;
            ViewTreeObserverOnGlobalLayoutListenerC0299Hd viewTreeObserverOnGlobalLayoutListenerC0299Hd = new ViewTreeObserverOnGlobalLayoutListenerC0299Hd(this.f14145k, this);
            View view2 = (View) ((WeakReference) viewTreeObserverOnGlobalLayoutListenerC0299Hd.f15282k).get();
            ViewTreeObserver viewTreeObserver3 = null;
            if (view2 == null || (viewTreeObserver = view2.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
                viewTreeObserver = null;
            }
            if (viewTreeObserver != null) {
                viewTreeObserverOnGlobalLayoutListenerC0299Hd.i1(viewTreeObserver);
            }
            ViewTreeObserverOnScrollChangedListenerC0305Id viewTreeObserverOnScrollChangedListenerC0305Id = new ViewTreeObserverOnScrollChangedListenerC0305Id(this.f14145k, this);
            View view3 = (View) ((WeakReference) viewTreeObserverOnScrollChangedListenerC0305Id.f15282k).get();
            if (view3 != null && (viewTreeObserver2 = view3.getViewTreeObserver()) != null && viewTreeObserver2.isAlive()) {
                viewTreeObserver3 = viewTreeObserver2;
            }
            if (viewTreeObserver3 != null) {
                viewTreeObserverOnScrollChangedListenerC0305Id.i1(viewTreeObserver3);
            }
            H3();
            try {
                o9.c();
                return;
            } catch (RemoteException e6) {
                E1.k.i("#007 Could not call remote method.", e6);
                return;
            }
        }
        if (view == null) {
            str = "can not get video view.";
        } else {
            str = "can not get video controller.";
        }
        E1.k.e("Instream internal error: ".concat(str));
        try {
            o9.D(0);
        } catch (RemoteException e7) {
            E1.k.i("#007 Could not call remote method.", e7);
        }
    }

    public final void H3() {
        View view;
        Cj cj = this.f14147m;
        if (cj != null && (view = this.f14145k) != null) {
            Map map = Collections.EMPTY_MAP;
            cj.b(view, map, map, Cj.n(view));
        }
    }

    public final void I3() {
        View view = this.f14145k;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f14145k);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        H3();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        H3();
    }
}
