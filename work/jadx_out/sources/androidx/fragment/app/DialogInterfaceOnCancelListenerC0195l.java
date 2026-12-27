package androidx.fragment.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import k0.AbstractC1854a;

/* renamed from: androidx.fragment.app.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC0195l extends o implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: c0, reason: collision with root package name */
    public final DialogInterfaceOnCancelListenerC0192i f6146c0;

    /* renamed from: d0, reason: collision with root package name */
    public final DialogInterfaceOnDismissListenerC0193j f6147d0;

    /* renamed from: e0, reason: collision with root package name */
    public int f6148e0;
    public int f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f6149g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f6150h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f6151i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f6152j0;

    /* renamed from: k0, reason: collision with root package name */
    public final R0.f f6153k0;

    /* renamed from: l0, reason: collision with root package name */
    public Dialog f6154l0;

    /* renamed from: m0, reason: collision with root package name */
    public boolean f6155m0;

    /* renamed from: n0, reason: collision with root package name */
    public boolean f6156n0;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f6157o0;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f6158p0;

    public DialogInterfaceOnCancelListenerC0195l() {
        new A3.h(24, this);
        this.f6146c0 = new DialogInterfaceOnCancelListenerC0192i(0, this);
        this.f6147d0 = new DialogInterfaceOnDismissListenerC0193j(this);
        this.f6148e0 = 0;
        this.f0 = 0;
        this.f6149g0 = true;
        this.f6150h0 = true;
        this.f6151i0 = -1;
        this.f6153k0 = new R0.f(27, this);
        this.f6158p0 = false;
    }

    @Override // androidx.fragment.app.o
    public final void A() {
        this.f6183N = true;
        if (!this.f6157o0 && !this.f6156n0) {
            this.f6156n0 = true;
        }
        R0.f fVar = this.f6153k0;
        androidx.lifecycle.x xVar = this.f6194Y;
        xVar.getClass();
        androidx.lifecycle.x.a("removeObserver");
        androidx.lifecycle.w wVar = (androidx.lifecycle.w) xVar.f6305b.d(fVar);
        if (wVar == null) {
            return;
        }
        wVar.c();
        wVar.b(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046 A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:10:0x0018, B:12:0x0024, B:18:0x003c, B:20:0x0046, B:21:0x0050, B:23:0x002e, B:25:0x0034, B:26:0x0039, B:27:0x0068), top: B:9:0x0018 }] */
    @Override // androidx.fragment.app.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LayoutInflater B(Bundle bundle) {
        Context m5;
        LayoutInflater B5 = super.B(bundle);
        boolean z5 = this.f6150h0;
        if (z5 && !this.f6152j0) {
            if (z5 && !this.f6158p0) {
                try {
                    this.f6152j0 = true;
                    Dialog U5 = U();
                    this.f6154l0 = U5;
                    if (this.f6150h0) {
                        int i6 = this.f6148e0;
                        if (i6 != 1 && i6 != 2) {
                            if (i6 == 3) {
                                Window window = U5.getWindow();
                                if (window != null) {
                                    window.addFlags(24);
                                }
                            } else {
                                m5 = m();
                                if (AbstractC1854a.v(m5)) {
                                    this.f6154l0.setOwnerActivity((Activity) m5);
                                }
                                this.f6154l0.setCancelable(this.f6149g0);
                                this.f6154l0.setOnCancelListener(this.f6146c0);
                                this.f6154l0.setOnDismissListener(this.f6147d0);
                                this.f6158p0 = true;
                            }
                        }
                        U5.requestWindowFeature(1);
                        m5 = m();
                        if (AbstractC1854a.v(m5)) {
                        }
                        this.f6154l0.setCancelable(this.f6149g0);
                        this.f6154l0.setOnCancelListener(this.f6146c0);
                        this.f6154l0.setOnDismissListener(this.f6147d0);
                        this.f6158p0 = true;
                    } else {
                        this.f6154l0 = null;
                    }
                    this.f6152j0 = false;
                } catch (Throwable th) {
                    this.f6152j0 = false;
                    throw th;
                }
            }
            if (B.A(2)) {
                toString();
            }
            Dialog dialog = this.f6154l0;
            if (dialog != null) {
                return B5.cloneInContext(dialog.getContext());
            }
        } else if (B.A(2)) {
            toString();
        }
        return B5;
    }

    @Override // androidx.fragment.app.o
    public void D(Bundle bundle) {
        Dialog dialog = this.f6154l0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i6 = this.f6148e0;
        if (i6 != 0) {
            bundle.putInt("android:style", i6);
        }
        int i7 = this.f0;
        if (i7 != 0) {
            bundle.putInt("android:theme", i7);
        }
        boolean z5 = this.f6149g0;
        if (!z5) {
            bundle.putBoolean("android:cancelable", z5);
        }
        boolean z6 = this.f6150h0;
        if (!z6) {
            bundle.putBoolean("android:showsDialog", z6);
        }
        int i8 = this.f6151i0;
        if (i8 != -1) {
            bundle.putInt("android:backStackId", i8);
        }
    }

    @Override // androidx.fragment.app.o
    public void E() {
        this.f6183N = true;
        Dialog dialog = this.f6154l0;
        if (dialog != null) {
            this.f6155m0 = false;
            dialog.show();
            View decorView = this.f6154l0.getWindow().getDecorView();
            I4.d.e(decorView, "<this>");
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // androidx.fragment.app.o
    public void F() {
        this.f6183N = true;
        Dialog dialog = this.f6154l0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.o
    public final void H(Bundle bundle) {
        Bundle bundle2;
        this.f6183N = true;
        if (this.f6154l0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.f6154l0.onRestoreInstanceState(bundle2);
        }
    }

    @Override // androidx.fragment.app.o
    public final void I(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.I(layoutInflater, viewGroup, bundle);
        if (this.f6185P == null && this.f6154l0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.f6154l0.onRestoreInstanceState(bundle2);
        }
    }

    public Dialog U() {
        if (B.A(3)) {
            toString();
        }
        return new Dialog(N(), this.f0);
    }

    @Override // androidx.fragment.app.o
    public final r g() {
        return new C0194k(this, new C0196m(this));
    }

    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (!this.f6155m0) {
            if (B.A(3)) {
                toString();
            }
            if (!this.f6156n0) {
                this.f6156n0 = true;
                this.f6157o0 = false;
                Dialog dialog = this.f6154l0;
                if (dialog != null) {
                    dialog.setOnDismissListener(null);
                    this.f6154l0.dismiss();
                }
                this.f6155m0 = true;
                if (this.f6151i0 >= 0) {
                    B o5 = o();
                    int i6 = this.f6151i0;
                    if (i6 >= 0) {
                        o5.r(new A(o5, i6), false);
                        this.f6151i0 = -1;
                        return;
                    }
                    throw new IllegalArgumentException(Up.j(i6, "Bad id: "));
                }
                C0184a c0184a = new C0184a(o());
                B b2 = this.f6172C;
                if (b2 != null && b2 != c0184a.f6107p) {
                    throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
                }
                c0184a.b(new I(3, this));
                c0184a.d(true);
            }
        }
    }

    @Override // androidx.fragment.app.o
    public final void v(FragmentActivity fragmentActivity) {
        super.v(fragmentActivity);
        this.f6194Y.d(this.f6153k0);
        if (!this.f6157o0) {
            this.f6156n0 = false;
        }
    }

    @Override // androidx.fragment.app.o
    public void w(Bundle bundle) {
        boolean z5;
        super.w(bundle);
        new Handler();
        if (this.f6177H == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f6150h0 = z5;
        if (bundle != null) {
            this.f6148e0 = bundle.getInt("android:style", 0);
            this.f0 = bundle.getInt("android:theme", 0);
            this.f6149g0 = bundle.getBoolean("android:cancelable", true);
            this.f6150h0 = bundle.getBoolean("android:showsDialog", this.f6150h0);
            this.f6151i0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.o
    public final void z() {
        this.f6183N = true;
        Dialog dialog = this.f6154l0;
        if (dialog != null) {
            this.f6155m0 = true;
            dialog.setOnDismissListener(null);
            this.f6154l0.dismiss();
            if (!this.f6156n0) {
                onDismiss(this.f6154l0);
            }
            this.f6154l0 = null;
            this.f6158p0 = false;
        }
    }
}
