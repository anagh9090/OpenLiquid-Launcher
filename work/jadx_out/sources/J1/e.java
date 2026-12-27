package J1;

import B1.C0027l;
import B1.C0031n;
import B1.C0035p;
import B1.r;
import E1.k;
import I0.j;
import R0.f;
import android.content.Context;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C1304ub;
import com.google.android.gms.internal.ads.C8;
import d2.InterfaceC1722a;

/* loaded from: classes.dex */
public final class e extends FrameLayout {

    /* renamed from: k, reason: collision with root package name */
    public final FrameLayout f1791k;

    /* renamed from: l, reason: collision with root package name */
    public final C8 f1792l;

    public e(Context context) {
        super(context);
        C8 c8;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout);
        this.f1791k = frameLayout;
        if (isInEditMode()) {
            c8 = null;
        } else {
            C0031n c0031n = C0035p.f435f.f437b;
            Context context2 = frameLayout.getContext();
            c0031n.getClass();
            c8 = (C8) new C0027l(c0031n, this, frameLayout, context2).d(context2, false);
        }
        this.f1792l = c8;
    }

    public final View a(String str) {
        C8 c8 = this.f1792l;
        if (c8 != null) {
            try {
                InterfaceC1722a E5 = c8.E(str);
                if (E5 != null) {
                    return (View) d2.b.U2(E5);
                }
                return null;
            } catch (RemoteException unused) {
                k.f();
                return null;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i6, layoutParams);
        super.bringChildToFront(this.f1791k);
    }

    public final void b(View view, String str) {
        C8 c8 = this.f1792l;
        if (c8 == null) {
            return;
        }
        try {
            c8.z0(new d2.b(view), str);
        } catch (RemoteException unused) {
            k.f();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void bringChildToFront(View view) {
        super.bringChildToFront(view);
        FrameLayout frameLayout = this.f1791k;
        if (frameLayout != view) {
            super.bringChildToFront(frameLayout);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C8 c8 = this.f1792l;
        if (c8 != null) {
            if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.Ba)).booleanValue()) {
                try {
                    c8.z2(new d2.b(motionEvent));
                } catch (RemoteException unused) {
                    k.f();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public a getAdChoicesView() {
        a("3011");
        return null;
    }

    public final View getAdvertiserView() {
        return a("3005");
    }

    public final View getBodyView() {
        return a("3004");
    }

    public final View getCallToActionView() {
        return a("3002");
    }

    public final View getHeadlineView() {
        return a("3001");
    }

    public final View getIconView() {
        return a("3003");
    }

    public final View getImageView() {
        return a("3008");
    }

    public final b getMediaView() {
        View a6 = a("3010");
        if (a6 instanceof b) {
            return (b) a6;
        }
        if (a6 != null) {
            k.d("View is not an instance of MediaView");
            return null;
        }
        return null;
    }

    public final View getPriceView() {
        return a("3007");
    }

    public final View getStarRatingView() {
        return a("3009");
    }

    public final View getStoreView() {
        return a("3006");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i6) {
        super.onVisibilityChanged(view, i6);
        C8 c8 = this.f1792l;
        if (c8 == null) {
            return;
        }
        try {
            c8.H1(new d2.b(view), i6);
        } catch (RemoteException unused) {
            k.f();
        }
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        super.removeAllViews();
        addView(this.f1791k);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.f1791k == view) {
            return;
        }
        super.removeView(view);
    }

    public void setAdChoicesView(a aVar) {
        b(aVar, "3011");
    }

    public final void setAdvertiserView(View view) {
        b(view, "3005");
    }

    public final void setBodyView(View view) {
        b(view, "3004");
    }

    public final void setCallToActionView(View view) {
        b(view, "3002");
    }

    public final void setClickConfirmingView(View view) {
        C8 c8 = this.f1792l;
        if (c8 == null) {
            return;
        }
        try {
            c8.d2(new d2.b(view));
        } catch (RemoteException unused) {
            k.f();
        }
    }

    public final void setHeadlineView(View view) {
        b(view, "3001");
    }

    public final void setIconView(View view) {
        b(view, "3003");
    }

    public final void setImageView(View view) {
        b(view, "3008");
    }

    public final void setMediaView(b bVar) {
        C8 c8;
        b(bVar, "3010");
        if (bVar == null) {
            return;
        }
        j jVar = new j(8, this);
        synchronized (bVar) {
            bVar.f1782n = jVar;
            if (bVar.f1779k && (c8 = this.f1792l) != null) {
                try {
                    c8.Q0(null);
                } catch (RemoteException unused) {
                    k.f();
                }
            }
        }
        bVar.a(new f(8, this));
    }

    public void setNativeAd(c cVar) {
        InterfaceC1722a interfaceC1722a;
        C8 c8 = this.f1792l;
        if (c8 != null) {
            try {
                C1304ub c1304ub = (C1304ub) cVar;
                c1304ub.getClass();
                try {
                    interfaceC1722a = c1304ub.f14786a.o();
                } catch (RemoteException unused) {
                    k.f();
                    interfaceC1722a = null;
                }
                c8.N1(interfaceC1722a);
            } catch (RemoteException unused2) {
                k.f();
            }
        }
    }

    public final void setPriceView(View view) {
        b(view, "3007");
    }

    public final void setStarRatingView(View view) {
        b(view, "3009");
    }

    public final void setStoreView(View view) {
        b(view, "3006");
    }
}
