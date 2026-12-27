package u1;

import B1.B0;
import B1.C0035p;
import B1.C0055z0;
import B1.InterfaceC0005a;
import B1.InterfaceC0039r0;
import B1.J;
import B1.P0;
import B1.Y0;
import B1.r;
import W1.w;
import android.content.Context;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.I5;
import com.google.android.gms.internal.ads.T7;
import h5.RunnableC1812p;
import v1.InterfaceC2168b;

/* renamed from: u1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2152h extends ViewGroup {

    /* renamed from: k, reason: collision with root package name */
    public final B0 f24275k;

    public AbstractC2152h(Context context) {
        super(context);
        this.f24275k = new B0(this);
    }

    public final void a(C2148d c2148d) {
        w.b("#008 Must be called on the main UI thread.");
        AbstractC1293u7.a(getContext());
        if (((Boolean) T7.f10283f.t()).booleanValue()) {
            if (((Boolean) r.f441d.f444c.a(AbstractC1293u7.ia)).booleanValue()) {
                E1.c.f1058b.execute(new RunnableC1812p(10, this, c2148d));
                return;
            }
        }
        this.f24275k.e(c2148d.f24264a);
    }

    public AbstractC2145a getAdListener() {
        return (AbstractC2145a) this.f24275k.f298f;
    }

    public C2149e getAdSize() {
        Y0 h6;
        B0 b02 = this.f24275k;
        b02.getClass();
        try {
            J j6 = (J) b02.f300i;
            if (j6 != null && (h6 = j6.h()) != null) {
                return new C2149e(h6.f363k, h6.f367o, h6.f364l);
            }
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
        C2149e[] c2149eArr = (C2149e[]) b02.g;
        if (c2149eArr != null) {
            return c2149eArr[0];
        }
        return null;
    }

    public String getAdUnitId() {
        J j6;
        B0 b02 = this.f24275k;
        if (((String) b02.f301j) == null && (j6 = (J) b02.f300i) != null) {
            try {
                b02.f301j = j6.s();
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            }
        }
        return (String) b02.f301j;
    }

    public InterfaceC2155k getOnPaidEventListener() {
        this.f24275k.getClass();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m getResponseInfo() {
        InterfaceC0039r0 interfaceC0039r0;
        J j6;
        B0 b02 = this.f24275k;
        b02.getClass();
        try {
            j6 = (J) b02.f300i;
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
        if (j6 != null) {
            interfaceC0039r0 = j6.k();
            if (interfaceC0039r0 != null) {
                return null;
            }
            return new m(interfaceC0039r0);
        }
        interfaceC0039r0 = null;
        if (interfaceC0039r0 != null) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        View childAt = getChildAt(0);
        if (childAt != null && childAt.getVisibility() != 8) {
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            int i10 = ((i8 - i6) - measuredWidth) / 2;
            int i11 = ((i9 - i7) - measuredHeight) / 2;
            childAt.layout(i10, i11, measuredWidth + i10, measuredHeight + i11);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        C2149e c2149e;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12 = 0;
        View childAt = getChildAt(0);
        if (childAt != null && childAt.getVisibility() != 8) {
            measureChild(childAt, i6, i7);
            i12 = childAt.getMeasuredWidth();
            i8 = childAt.getMeasuredHeight();
        } else {
            try {
                c2149e = getAdSize();
            } catch (NullPointerException unused) {
                E1.k.f();
                c2149e = null;
            }
            if (c2149e != null) {
                Context context = getContext();
                int i13 = c2149e.f24268a;
                if (i13 != -3) {
                    if (i13 != -1) {
                        E1.f fVar = C0035p.f435f.f436a;
                        i9 = E1.f.n(context, i13);
                    } else {
                        i9 = context.getResources().getDisplayMetrics().widthPixels;
                    }
                } else {
                    i9 = -1;
                }
                int i14 = c2149e.f24269b;
                if (i14 != -4 && i14 != -3) {
                    if (i14 != -2) {
                        E1.f fVar2 = C0035p.f435f.f436a;
                        i10 = E1.f.n(context, i14);
                    } else {
                        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                        float f6 = displayMetrics.heightPixels;
                        float f7 = displayMetrics.density;
                        int i15 = (int) (f6 / f7);
                        if (i15 <= 400) {
                            i11 = 32;
                        } else if (i15 <= 720) {
                            i11 = 50;
                        } else {
                            i11 = 90;
                        }
                        i10 = (int) (i11 * f7);
                    }
                } else {
                    i10 = -1;
                }
                i8 = i10;
                i12 = i9;
            } else {
                i8 = 0;
            }
        }
        setMeasuredDimension(View.resolveSize(Math.max(i12, getSuggestedMinimumWidth()), i6), View.resolveSize(Math.max(i8, getSuggestedMinimumHeight()), i7));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdListener(AbstractC2145a abstractC2145a) {
        B0 b02 = this.f24275k;
        b02.f298f = abstractC2145a;
        C0055z0 c0055z0 = (C0055z0) b02.f297d;
        synchronized (c0055z0.f463k) {
            c0055z0.f464l = abstractC2145a;
        }
        if (abstractC2145a == 0) {
            this.f24275k.f(null);
            return;
        }
        if (abstractC2145a instanceof InterfaceC0005a) {
            this.f24275k.f((InterfaceC0005a) abstractC2145a);
        }
        if (abstractC2145a instanceof InterfaceC2168b) {
            B0 b03 = this.f24275k;
            InterfaceC2168b interfaceC2168b = (InterfaceC2168b) abstractC2145a;
            b03.getClass();
            try {
                b03.f299h = interfaceC2168b;
                J j6 = (J) b03.f300i;
                if (j6 != null) {
                    j6.D3(new I5(interfaceC2168b));
                }
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            }
        }
    }

    public void setAdSize(C2149e c2149e) {
        C2149e[] c2149eArr = {c2149e};
        B0 b02 = this.f24275k;
        if (((C2149e[]) b02.g) == null) {
            AbstractC2152h abstractC2152h = (AbstractC2152h) b02.f302k;
            b02.g = c2149eArr;
            try {
                J j6 = (J) b02.f300i;
                if (j6 != null) {
                    j6.u1(B0.a(abstractC2152h.getContext(), (C2149e[]) b02.g));
                }
            } catch (RemoteException e) {
                E1.k.i("#007 Could not call remote method.", e);
            }
            abstractC2152h.requestLayout();
            return;
        }
        throw new IllegalStateException("The ad size can only be set once on AdView.");
    }

    public void setAdUnitId(String str) {
        B0 b02 = this.f24275k;
        if (((String) b02.f301j) == null) {
            b02.f301j = str;
            return;
        }
        throw new IllegalStateException("The ad unit ID can only be set once on AdView.");
    }

    public void setOnPaidEventListener(InterfaceC2155k interfaceC2155k) {
        B0 b02 = this.f24275k;
        b02.getClass();
        try {
            J j6 = (J) b02.f300i;
            if (j6 != null) {
                j6.u0(new P0());
            }
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }
}
