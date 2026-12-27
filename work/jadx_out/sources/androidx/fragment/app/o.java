package androidx.fragment.app;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.EnumC0210m;
import androidx.lifecycle.InterfaceC0205h;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import d0.C1698a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import v0.InterfaceC2166d;

/* loaded from: classes.dex */
public abstract class o implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.r, androidx.lifecycle.N, InterfaceC0205h, InterfaceC2166d {

    /* renamed from: b0, reason: collision with root package name */
    public static final Object f6169b0 = new Object();

    /* renamed from: A, reason: collision with root package name */
    public boolean f6170A;

    /* renamed from: B, reason: collision with root package name */
    public int f6171B;

    /* renamed from: C, reason: collision with root package name */
    public B f6172C;

    /* renamed from: D, reason: collision with root package name */
    public p f6173D;

    /* renamed from: F, reason: collision with root package name */
    public o f6175F;

    /* renamed from: G, reason: collision with root package name */
    public int f6176G;

    /* renamed from: H, reason: collision with root package name */
    public int f6177H;

    /* renamed from: I, reason: collision with root package name */
    public String f6178I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6179J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f6180K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f6181L;

    /* renamed from: N, reason: collision with root package name */
    public boolean f6183N;

    /* renamed from: O, reason: collision with root package name */
    public ViewGroup f6184O;

    /* renamed from: P, reason: collision with root package name */
    public View f6185P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f6186Q;

    /* renamed from: S, reason: collision with root package name */
    public C0197n f6188S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f6189T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f6190U;

    /* renamed from: W, reason: collision with root package name */
    public androidx.lifecycle.t f6192W;

    /* renamed from: X, reason: collision with root package name */
    public J f6193X;

    /* renamed from: Z, reason: collision with root package name */
    public com.bumptech.glide.manager.w f6195Z;

    /* renamed from: a0, reason: collision with root package name */
    public final ArrayList f6196a0;

    /* renamed from: l, reason: collision with root package name */
    public Bundle f6198l;

    /* renamed from: m, reason: collision with root package name */
    public SparseArray f6199m;

    /* renamed from: n, reason: collision with root package name */
    public Bundle f6200n;

    /* renamed from: o, reason: collision with root package name */
    public Boolean f6201o;

    /* renamed from: q, reason: collision with root package name */
    public Bundle f6203q;

    /* renamed from: r, reason: collision with root package name */
    public o f6204r;

    /* renamed from: t, reason: collision with root package name */
    public int f6206t;

    /* renamed from: v, reason: collision with root package name */
    public boolean f6208v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f6209w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f6210x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f6211y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f6212z;

    /* renamed from: k, reason: collision with root package name */
    public int f6197k = -1;

    /* renamed from: p, reason: collision with root package name */
    public String f6202p = UUID.randomUUID().toString();

    /* renamed from: s, reason: collision with root package name */
    public String f6205s = null;

    /* renamed from: u, reason: collision with root package name */
    public Boolean f6207u = null;

    /* renamed from: E, reason: collision with root package name */
    public B f6174E = new B();

    /* renamed from: M, reason: collision with root package name */
    public boolean f6182M = true;

    /* renamed from: R, reason: collision with root package name */
    public boolean f6187R = true;

    /* renamed from: V, reason: collision with root package name */
    public EnumC0210m f6191V = EnumC0210m.f6286o;

    /* renamed from: Y, reason: collision with root package name */
    public final androidx.lifecycle.x f6194Y = new androidx.lifecycle.x();

    public o() {
        new AtomicInteger();
        this.f6196a0 = new ArrayList();
        this.f6192W = new androidx.lifecycle.t(this);
        this.f6195Z = new com.bumptech.glide.manager.w(this);
    }

    public void A() {
        this.f6183N = true;
    }

    public LayoutInflater B(Bundle bundle) {
        p pVar = this.f6173D;
        if (pVar != null) {
            FragmentActivity fragmentActivity = pVar.f6217o;
            LayoutInflater cloneInContext = fragmentActivity.getLayoutInflater().cloneInContext(fragmentActivity);
            cloneInContext.setFactory2(this.f6174E.f6012f);
            return cloneInContext;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    public void C() {
        this.f6183N = true;
    }

    public void D(Bundle bundle) {
    }

    public void E() {
        this.f6183N = true;
    }

    public void F() {
        this.f6183N = true;
    }

    public void H(Bundle bundle) {
        this.f6183N = true;
    }

    public void I(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f6174E.F();
        this.f6170A = true;
        this.f6193X = new J(t());
        View x2 = x(layoutInflater, viewGroup);
        this.f6185P = x2;
        if (x2 != null) {
            this.f6193X.c();
            View view = this.f6185P;
            J j6 = this.f6193X;
            I4.d.e(view, "<this>");
            view.setTag(R.id.view_tree_lifecycle_owner, j6);
            View view2 = this.f6185P;
            J j7 = this.f6193X;
            I4.d.e(view2, "<this>");
            view2.setTag(R.id.view_tree_view_model_store_owner, j7);
            View view3 = this.f6185P;
            J j8 = this.f6193X;
            I4.d.e(view3, "<this>");
            view3.setTag(R.id.view_tree_saved_state_registry_owner, j8);
            this.f6194Y.e(this.f6193X);
            return;
        }
        if (this.f6193X.f6082l == null) {
            this.f6193X = null;
            return;
        }
        throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
    }

    public final void J() {
        this.f6183N = true;
        for (o oVar : this.f6174E.f6010c.w()) {
            if (oVar != null) {
                oVar.J();
            }
        }
    }

    public final void K() {
        for (o oVar : this.f6174E.f6010c.w()) {
            if (oVar != null) {
                oVar.K();
            }
        }
    }

    public final void L() {
        for (o oVar : this.f6174E.f6010c.w()) {
            if (oVar != null) {
                oVar.L();
            }
        }
    }

    public final FragmentActivity M() {
        FragmentActivity d6 = d();
        if (d6 != null) {
            return d6;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public final Context N() {
        Context m5 = m();
        if (m5 != null) {
            return m5;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    public final View O() {
        View view = this.f6185P;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    public final void P(Bundle bundle) {
        Parcelable parcelable;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.f6174E.K(parcelable);
            B b2 = this.f6174E;
            b2.f6030y = false;
            b2.f6031z = false;
            b2.f6006F.f6043h = false;
            b2.p(1);
        }
    }

    public final void Q(int i6, int i7, int i8, int i9) {
        if (this.f6188S == null && i6 == 0 && i7 == 0 && i8 == 0 && i9 == 0) {
            return;
        }
        j().f6161b = i6;
        j().f6162c = i7;
        j().f6163d = i8;
        j().e = i9;
    }

    public final void R(Bundle bundle) {
        B b2 = this.f6172C;
        if (b2 != null && (b2.f6030y || b2.f6031z)) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f6203q = bundle;
    }

    public final void S(boolean z5) {
        B b2;
        boolean z6 = false;
        if (!this.f6187R && z5 && this.f6197k < 5 && (b2 = this.f6172C) != null && this.f6173D != null && this.f6208v && this.f6190U) {
            H f6 = b2.f(this);
            o oVar = f6.f6073c;
            if (oVar.f6186Q) {
                if (b2.f6009b) {
                    b2.f6002B = true;
                } else {
                    oVar.f6186Q = false;
                    f6.k();
                }
            }
        }
        this.f6187R = z5;
        if (this.f6197k < 5 && !z5) {
            z6 = true;
        }
        this.f6186Q = z6;
        if (this.f6198l != null) {
            this.f6201o = Boolean.valueOf(z5);
        }
    }

    public final void T(Intent intent) {
        p pVar = this.f6173D;
        if (pVar != null) {
            pVar.f6214l.startActivity(intent, null);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Override // v0.InterfaceC2166d
    public final com.google.android.gms.ads.internal.util.D a() {
        return (com.google.android.gms.ads.internal.util.D) this.f6195Z.f6886l;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, androidx.fragment.app.y] */
    public final void b(Intent intent, int i6) {
        if (this.f6173D != null) {
            B o5 = o();
            if (o5.f6025t != null) {
                String str = this.f6202p;
                ?? obj = new Object();
                obj.f6234k = str;
                obj.f6235l = i6;
                o5.f6028w.addLast(obj);
                o5.f6025t.Y(intent);
                return;
            }
            p pVar = o5.f6019n;
            if (i6 == -1) {
                pVar.f6214l.startActivity(intent, null);
                return;
            } else {
                pVar.getClass();
                throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
            }
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public r g() {
        return new C0196m(this);
    }

    public void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        boolean z5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f6176G));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f6177H));
        printWriter.print(" mTag=");
        printWriter.println(this.f6178I);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f6197k);
        printWriter.print(" mWho=");
        printWriter.print(this.f6202p);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f6171B);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f6208v);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f6209w);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f6210x);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f6211y);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f6179J);
        printWriter.print(" mDetached=");
        printWriter.print(this.f6180K);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f6182M);
        printWriter.print(" mHasMenu=");
        int i13 = 0;
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f6181L);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f6187R);
        if (this.f6172C != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f6172C);
        }
        if (this.f6173D != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f6173D);
        }
        if (this.f6175F != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f6175F);
        }
        if (this.f6203q != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f6203q);
        }
        if (this.f6198l != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f6198l);
        }
        if (this.f6199m != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f6199m);
        }
        if (this.f6200n != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f6200n);
        }
        o oVar = this.f6204r;
        if (oVar == null) {
            B b2 = this.f6172C;
            if (b2 != null && (str2 = this.f6205s) != null) {
                oVar = b2.f6010c.p(str2);
            } else {
                oVar = null;
            }
        }
        if (oVar != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(oVar);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f6206t);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        C0197n c0197n = this.f6188S;
        if (c0197n == null) {
            z5 = false;
        } else {
            z5 = c0197n.f6160a;
        }
        printWriter.println(z5);
        C0197n c0197n2 = this.f6188S;
        if (c0197n2 == null) {
            i6 = 0;
        } else {
            i6 = c0197n2.f6161b;
        }
        if (i6 != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            C0197n c0197n3 = this.f6188S;
            if (c0197n3 == null) {
                i12 = 0;
            } else {
                i12 = c0197n3.f6161b;
            }
            printWriter.println(i12);
        }
        C0197n c0197n4 = this.f6188S;
        if (c0197n4 == null) {
            i7 = 0;
        } else {
            i7 = c0197n4.f6162c;
        }
        if (i7 != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            C0197n c0197n5 = this.f6188S;
            if (c0197n5 == null) {
                i11 = 0;
            } else {
                i11 = c0197n5.f6162c;
            }
            printWriter.println(i11);
        }
        C0197n c0197n6 = this.f6188S;
        if (c0197n6 == null) {
            i8 = 0;
        } else {
            i8 = c0197n6.f6163d;
        }
        if (i8 != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            C0197n c0197n7 = this.f6188S;
            if (c0197n7 == null) {
                i10 = 0;
            } else {
                i10 = c0197n7.f6163d;
            }
            printWriter.println(i10);
        }
        C0197n c0197n8 = this.f6188S;
        if (c0197n8 == null) {
            i9 = 0;
        } else {
            i9 = c0197n8.e;
        }
        if (i9 != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            C0197n c0197n9 = this.f6188S;
            if (c0197n9 != null) {
                i13 = c0197n9.e;
            }
            printWriter.println(i13);
        }
        if (this.f6184O != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f6184O);
        }
        if (this.f6185P != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f6185P);
        }
        if (m() != null) {
            new m2.h(this, t()).N(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f6174E + ":");
        this.f6174E.q(Up.n(str, "  "), fileDescriptor, printWriter, strArr);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.fragment.app.n, java.lang.Object] */
    public final C0197n j() {
        if (this.f6188S == null) {
            ?? obj = new Object();
            Object obj2 = f6169b0;
            obj.g = obj2;
            obj.f6165h = obj2;
            obj.f6166i = obj2;
            obj.f6167j = 1.0f;
            obj.f6168k = null;
            this.f6188S = obj;
        }
        return this.f6188S;
    }

    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final FragmentActivity d() {
        p pVar = this.f6173D;
        if (pVar == null) {
            return null;
        }
        return pVar.f6213k;
    }

    public final B l() {
        if (this.f6173D != null) {
            return this.f6174E;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public final Context m() {
        p pVar = this.f6173D;
        if (pVar == null) {
            return null;
        }
        return pVar.f6214l;
    }

    public final int n() {
        EnumC0210m enumC0210m = this.f6191V;
        if (enumC0210m != EnumC0210m.f6283l && this.f6175F != null) {
            return Math.min(enumC0210m.ordinal(), this.f6175F.n());
        }
        return enumC0210m.ordinal();
    }

    public final B o() {
        B b2 = this.f6172C;
        if (b2 != null) {
            return b2;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.f6183N = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        M().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f6183N = true;
    }

    public final Resources p() {
        return N().getResources();
    }

    public final String q(int i6) {
        return p().getString(i6);
    }

    public void r(int i6, int i7, Intent intent) {
        if (B.A(2)) {
            toString();
            Objects.toString(intent);
        }
    }

    @Override // androidx.lifecycle.InterfaceC0205h
    public final D.u s() {
        return C1698a.f21040l;
    }

    @Override // androidx.lifecycle.N
    public final androidx.lifecycle.M t() {
        if (this.f6172C != null) {
            if (n() != 1) {
                HashMap hashMap = this.f6172C.f6006F.e;
                androidx.lifecycle.M m5 = (androidx.lifecycle.M) hashMap.get(this.f6202p);
                if (m5 == null) {
                    androidx.lifecycle.M m6 = new androidx.lifecycle.M();
                    hashMap.put(this.f6202p, m6);
                    return m6;
                }
                return m5;
            }
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f6202p);
        if (this.f6176G != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f6176G));
        }
        if (this.f6178I != null) {
            sb.append(" tag=");
            sb.append(this.f6178I);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // androidx.lifecycle.r
    public final androidx.lifecycle.t u() {
        return this.f6192W;
    }

    public void v(FragmentActivity fragmentActivity) {
        FragmentActivity fragmentActivity2;
        this.f6183N = true;
        p pVar = this.f6173D;
        if (pVar == null) {
            fragmentActivity2 = null;
        } else {
            fragmentActivity2 = pVar.f6213k;
        }
        if (fragmentActivity2 != null) {
            this.f6183N = true;
        }
    }

    public void w(Bundle bundle) {
        this.f6183N = true;
        P(bundle);
        B b2 = this.f6174E;
        if (b2.f6018m >= 1) {
            return;
        }
        b2.f6030y = false;
        b2.f6031z = false;
        b2.f6006F.f6043h = false;
        b2.p(1);
    }

    public View x(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    public void y() {
        this.f6183N = true;
    }

    public void z() {
        this.f6183N = true;
    }

    public void G(View view) {
    }
}
