package androidx.fragment.app;

import O.S;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AndroidRuntimeException;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.EnumC0209l;
import androidx.lifecycle.EnumC0210m;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import e0.C1726a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.UUID;
import java.util.WeakHashMap;
import k0.AbstractC1854a;
import r.C2045k;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public final m2.h f6071a;

    /* renamed from: b, reason: collision with root package name */
    public final g2.e f6072b;

    /* renamed from: c, reason: collision with root package name */
    public final o f6073c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6074d = false;
    public int e = -1;

    public H(m2.h hVar, g2.e eVar, o oVar) {
        this.f6071a = hVar;
        this.f6072b = eVar;
        this.f6073c = oVar;
    }

    public final void a() {
        boolean A5 = B.A(3);
        o oVar = this.f6073c;
        if (A5) {
            Objects.toString(oVar);
        }
        Bundle bundle = oVar.f6198l;
        oVar.f6174E.F();
        oVar.f6197k = 3;
        oVar.f6183N = true;
        if (B.A(3)) {
            oVar.toString();
        }
        View view = oVar.f6185P;
        if (view != null) {
            Bundle bundle2 = oVar.f6198l;
            SparseArray<Parcelable> sparseArray = oVar.f6199m;
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
                oVar.f6199m = null;
            }
            if (oVar.f6185P != null) {
                oVar.f6193X.f6083m.d(oVar.f6200n);
                oVar.f6200n = null;
            }
            oVar.f6183N = false;
            oVar.H(bundle2);
            if (oVar.f6183N) {
                if (oVar.f6185P != null) {
                    oVar.f6193X.b(EnumC0209l.ON_CREATE);
                }
            } else {
                throw new AndroidRuntimeException("Fragment " + oVar + " did not call through to super.onViewStateRestored()");
            }
        }
        oVar.f6198l = null;
        B b2 = oVar.f6174E;
        b2.f6030y = false;
        b2.f6031z = false;
        b2.f6006F.f6043h = false;
        b2.p(4);
        this.f6071a.u(false);
    }

    public final void b() {
        View view;
        View view2;
        g2.e eVar = this.f6072b;
        eVar.getClass();
        o oVar = this.f6073c;
        ViewGroup viewGroup = oVar.f6184O;
        int i6 = -1;
        if (viewGroup != null) {
            ArrayList arrayList = (ArrayList) eVar.f21497l;
            int indexOf = arrayList.indexOf(oVar);
            int i7 = indexOf - 1;
            while (true) {
                if (i7 < 0) {
                    while (true) {
                        indexOf++;
                        if (indexOf >= arrayList.size()) {
                            break;
                        }
                        o oVar2 = (o) arrayList.get(indexOf);
                        if (oVar2.f6184O == viewGroup && (view = oVar2.f6185P) != null) {
                            i6 = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    o oVar3 = (o) arrayList.get(i7);
                    if (oVar3.f6184O == viewGroup && (view2 = oVar3.f6185P) != null) {
                        i6 = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i7--;
                }
            }
        }
        oVar.f6184O.addView(oVar.f6185P, i6);
    }

    public final void c() {
        boolean A5 = B.A(3);
        o oVar = this.f6073c;
        if (A5) {
            Objects.toString(oVar);
        }
        o oVar2 = oVar.f6204r;
        g2.e eVar = this.f6072b;
        H h6 = null;
        if (oVar2 != null) {
            H h7 = (H) ((HashMap) eVar.f21498m).get(oVar2.f6202p);
            if (h7 != null) {
                oVar.f6205s = oVar.f6204r.f6202p;
                oVar.f6204r = null;
                h6 = h7;
            } else {
                throw new IllegalStateException("Fragment " + oVar + " declared target fragment " + oVar.f6204r + " that does not belong to this FragmentManager!");
            }
        } else {
            String str = oVar.f6205s;
            if (str != null && (h6 = (H) ((HashMap) eVar.f21498m).get(str)) == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(oVar);
                sb.append(" declared target fragment ");
                throw new IllegalStateException(Up.q(sb, oVar.f6205s, " that does not belong to this FragmentManager!"));
            }
        }
        if (h6 != null) {
            h6.k();
        }
        B b2 = oVar.f6172C;
        oVar.f6173D = b2.f6019n;
        oVar.f6175F = b2.f6021p;
        m2.h hVar = this.f6071a;
        hVar.D(false);
        ArrayList arrayList = oVar.f6196a0;
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            arrayList.clear();
            oVar.f6174E.b(oVar.f6173D, oVar.g(), oVar);
            oVar.f6197k = 0;
            oVar.f6183N = false;
            oVar.v(oVar.f6173D.f6214l);
            if (oVar.f6183N) {
                Iterator it2 = oVar.f6172C.f6017l.iterator();
                while (it2.hasNext()) {
                    ((E) it2.next()).b();
                }
                B b6 = oVar.f6174E;
                b6.f6030y = false;
                b6.f6031z = false;
                b6.f6006F.f6043h = false;
                b6.p(0);
                hVar.v(false);
                return;
            }
            throw new AndroidRuntimeException("Fragment " + oVar + " did not call through to super.onAttach()");
        }
        throw AbstractC1854a.m(it);
    }

    public final int d() {
        int i6;
        M m5;
        o oVar = this.f6073c;
        if (oVar.f6172C == null) {
            return oVar.f6197k;
        }
        int i7 = this.e;
        int ordinal = oVar.f6191V.ordinal();
        int i8 = 0;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        i7 = Math.min(i7, -1);
                    }
                } else {
                    i7 = Math.min(i7, 5);
                }
            } else {
                i7 = Math.min(i7, 1);
            }
        } else {
            i7 = Math.min(i7, 0);
        }
        if (oVar.f6210x) {
            if (oVar.f6211y) {
                i7 = Math.max(this.e, 2);
                View view = oVar.f6185P;
                if (view != null && view.getParent() == null) {
                    i7 = Math.min(i7, 2);
                }
            } else {
                i7 = this.e < 4 ? Math.min(i7, oVar.f6197k) : Math.min(i7, 1);
            }
        }
        if (!oVar.f6208v) {
            i7 = Math.min(i7, 1);
        }
        ViewGroup viewGroup = oVar.f6184O;
        if (viewGroup != null) {
            C0191h f6 = C0191h.f(viewGroup, oVar.o().z());
            f6.getClass();
            M d6 = f6.d(oVar);
            if (d6 != null) {
                i6 = d6.f6089b;
            } else {
                i6 = 0;
            }
            ArrayList arrayList = f6.f6139c;
            int size = arrayList.size();
            while (true) {
                if (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    m5 = (M) obj;
                    if (m5.f6090c.equals(oVar) && !m5.f6092f) {
                        break;
                    }
                } else {
                    m5 = null;
                    break;
                }
            }
            if (m5 != null && (i6 == 0 || i6 == 1)) {
                i8 = m5.f6089b;
            } else {
                i8 = i6;
            }
        }
        if (i8 == 2) {
            i7 = Math.min(i7, 6);
        } else if (i8 == 3) {
            i7 = Math.max(i7, 3);
        } else if (oVar.f6209w) {
            if (oVar.f6171B > 0) {
                i7 = Math.min(i7, 1);
            } else {
                i7 = Math.min(i7, -1);
            }
        }
        if (oVar.f6186Q && oVar.f6197k < 5) {
            i7 = Math.min(i7, 4);
        }
        if (B.A(2)) {
            Objects.toString(oVar);
        }
        return i7;
    }

    public final void e() {
        boolean A5 = B.A(3);
        final o oVar = this.f6073c;
        if (A5) {
            Objects.toString(oVar);
        }
        if (!oVar.f6190U) {
            m2.h hVar = this.f6071a;
            hVar.F(false);
            Bundle bundle = oVar.f6198l;
            oVar.f6174E.F();
            oVar.f6197k = 1;
            oVar.f6183N = false;
            oVar.f6192W.a(new androidx.lifecycle.p() { // from class: androidx.fragment.app.Fragment$5
                @Override // androidx.lifecycle.p
                public final void a(androidx.lifecycle.r rVar, EnumC0209l enumC0209l) {
                    View view;
                    if (enumC0209l == EnumC0209l.ON_STOP && (view = o.this.f6185P) != null) {
                        view.cancelPendingInputEvents();
                    }
                }
            });
            oVar.f6195Z.d(bundle);
            oVar.w(bundle);
            oVar.f6190U = true;
            if (oVar.f6183N) {
                oVar.f6192W.d(EnumC0209l.ON_CREATE);
                hVar.w(false);
                return;
            } else {
                throw new AndroidRuntimeException("Fragment " + oVar + " did not call through to super.onCreate()");
            }
        }
        oVar.P(oVar.f6198l);
        oVar.f6197k = 1;
    }

    public final void f() {
        String str;
        o oVar = this.f6073c;
        if (oVar.f6210x) {
            return;
        }
        if (B.A(3)) {
            Objects.toString(oVar);
        }
        LayoutInflater B5 = oVar.B(oVar.f6198l);
        ViewGroup viewGroup = oVar.f6184O;
        if (viewGroup == null) {
            int i6 = oVar.f6177H;
            if (i6 != 0) {
                if (i6 != -1) {
                    viewGroup = (ViewGroup) oVar.f6172C.f6020o.c(i6);
                    if (viewGroup == null && !oVar.f6212z) {
                        try {
                            str = oVar.p().getResourceName(oVar.f6177H);
                        } catch (Resources.NotFoundException unused) {
                            str = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(oVar.f6177H) + " (" + str + ") for fragment " + oVar);
                    }
                } else {
                    throw new IllegalArgumentException("Cannot create fragment " + oVar + " for a container view with no id");
                }
            } else {
                viewGroup = null;
            }
        }
        oVar.f6184O = viewGroup;
        oVar.I(B5, viewGroup, oVar.f6198l);
        View view = oVar.f6185P;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            oVar.f6185P.setTag(R.id.fragment_container_view_tag, oVar);
            if (viewGroup != null) {
                b();
            }
            if (oVar.f6179J) {
                oVar.f6185P.setVisibility(8);
            }
            View view2 = oVar.f6185P;
            WeakHashMap weakHashMap = S.f2213a;
            if (view2.isAttachedToWindow()) {
                O.G.c(oVar.f6185P);
            } else {
                View view3 = oVar.f6185P;
                view3.addOnAttachStateChangeListener(new T2.m(1, view3));
            }
            oVar.G(oVar.f6185P);
            oVar.f6174E.p(2);
            this.f6071a.L(false);
            int visibility = oVar.f6185P.getVisibility();
            oVar.j().f6167j = oVar.f6185P.getAlpha();
            if (oVar.f6184O != null && visibility == 0) {
                View findFocus = oVar.f6185P.findFocus();
                if (findFocus != null) {
                    oVar.j().f6168k = findFocus;
                    if (B.A(2)) {
                        findFocus.toString();
                        Objects.toString(oVar);
                    }
                }
                oVar.f6185P.setAlpha(0.0f);
            }
        }
        oVar.f6197k = 2;
    }

    public final void g() {
        boolean z5;
        boolean z6;
        boolean z7;
        o p5;
        boolean A5 = B.A(3);
        o oVar = this.f6073c;
        if (A5) {
            Objects.toString(oVar);
        }
        int i6 = 0;
        boolean z8 = true;
        if (oVar.f6209w && oVar.f6171B <= 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        g2.e eVar = this.f6072b;
        if (!z5) {
            D d6 = (D) eVar.f21499n;
            if (d6.f6040c.containsKey(oVar.f6202p) && d6.f6042f) {
                z7 = d6.g;
            } else {
                z7 = true;
            }
            if (!z7) {
                String str = oVar.f6205s;
                if (str != null && (p5 = eVar.p(str)) != null && p5.f6181L) {
                    oVar.f6204r = p5;
                }
                oVar.f6197k = 0;
                return;
            }
        }
        p pVar = oVar.f6173D;
        if (pVar != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6) {
            z8 = ((D) eVar.f21499n).g;
        } else {
            FragmentActivity fragmentActivity = pVar.f6214l;
            if (AbstractC1854a.v(fragmentActivity)) {
                z8 = true ^ fragmentActivity.isChangingConfigurations();
            }
        }
        if (z5 || z8) {
            D d7 = (D) eVar.f21499n;
            d7.getClass();
            if (B.A(3)) {
                Objects.toString(oVar);
            }
            HashMap hashMap = d7.f6041d;
            D d8 = (D) hashMap.get(oVar.f6202p);
            if (d8 != null) {
                d8.a();
                hashMap.remove(oVar.f6202p);
            }
            HashMap hashMap2 = d7.e;
            androidx.lifecycle.M m5 = (androidx.lifecycle.M) hashMap2.get(oVar.f6202p);
            if (m5 != null) {
                m5.a();
                hashMap2.remove(oVar.f6202p);
            }
        }
        oVar.f6174E.k();
        oVar.f6192W.d(EnumC0209l.ON_DESTROY);
        oVar.f6197k = 0;
        oVar.f6183N = false;
        oVar.f6190U = false;
        oVar.y();
        if (oVar.f6183N) {
            this.f6071a.x(false);
            ArrayList r5 = eVar.r();
            int size = r5.size();
            while (i6 < size) {
                Object obj = r5.get(i6);
                i6++;
                H h6 = (H) obj;
                if (h6 != null) {
                    String str2 = oVar.f6202p;
                    o oVar2 = h6.f6073c;
                    if (str2.equals(oVar2.f6205s)) {
                        oVar2.f6204r = oVar;
                        oVar2.f6205s = null;
                    }
                }
            }
            String str3 = oVar.f6205s;
            if (str3 != null) {
                oVar.f6204r = eVar.p(str3);
            }
            eVar.B(this);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + oVar + " did not call through to super.onDestroy()");
    }

    public final void h() {
        View view;
        boolean A5 = B.A(3);
        o oVar = this.f6073c;
        if (A5) {
            Objects.toString(oVar);
        }
        ViewGroup viewGroup = oVar.f6184O;
        if (viewGroup != null && (view = oVar.f6185P) != null) {
            viewGroup.removeView(view);
        }
        oVar.f6174E.p(1);
        if (oVar.f6185P != null) {
            J j6 = oVar.f6193X;
            j6.c();
            if (j6.f6082l.f6293c.compareTo(EnumC0210m.f6284m) >= 0) {
                oVar.f6193X.b(EnumC0209l.ON_DESTROY);
            }
        }
        oVar.f6197k = 1;
        oVar.f6183N = false;
        oVar.z();
        if (oVar.f6183N) {
            C2045k c2045k = ((C1726a) new m2.h(oVar, oVar.t()).f22688m).f21261c;
            if (c2045k.f23578m <= 0) {
                oVar.f6170A = false;
                this.f6071a.M(false);
                oVar.f6184O = null;
                oVar.f6185P = null;
                oVar.f6193X = null;
                oVar.f6194Y.e(null);
                oVar.f6211y = false;
                return;
            }
            c2045k.f23577l[0].getClass();
            throw new ClassCastException();
        }
        throw new AndroidRuntimeException("Fragment " + oVar + " did not call through to super.onDestroyView()");
    }

    public final void i() {
        boolean z5;
        boolean A5 = B.A(3);
        o oVar = this.f6073c;
        if (A5) {
            Objects.toString(oVar);
        }
        oVar.f6197k = -1;
        oVar.f6183N = false;
        oVar.A();
        if (oVar.f6183N) {
            B b2 = oVar.f6174E;
            if (!b2.f6001A) {
                b2.k();
                oVar.f6174E = new B();
            }
            this.f6071a.z(false);
            oVar.f6197k = -1;
            oVar.f6173D = null;
            oVar.f6175F = null;
            oVar.f6172C = null;
            if (!oVar.f6209w || oVar.f6171B > 0) {
                D d6 = (D) this.f6072b.f21499n;
                if (d6.f6040c.containsKey(oVar.f6202p) && d6.f6042f) {
                    z5 = d6.g;
                } else {
                    z5 = true;
                }
                if (!z5) {
                    return;
                }
            }
            if (B.A(3)) {
                Objects.toString(oVar);
            }
            oVar.f6192W = new androidx.lifecycle.t(oVar);
            oVar.f6195Z = new com.bumptech.glide.manager.w(oVar);
            oVar.f6202p = UUID.randomUUID().toString();
            oVar.f6208v = false;
            oVar.f6209w = false;
            oVar.f6210x = false;
            oVar.f6211y = false;
            oVar.f6212z = false;
            oVar.f6171B = 0;
            oVar.f6172C = null;
            oVar.f6174E = new B();
            oVar.f6173D = null;
            oVar.f6176G = 0;
            oVar.f6177H = 0;
            oVar.f6178I = null;
            oVar.f6179J = false;
            oVar.f6180K = false;
            return;
        }
        throw new AndroidRuntimeException("Fragment " + oVar + " did not call through to super.onDetach()");
    }

    public final void j() {
        o oVar = this.f6073c;
        if (oVar.f6210x && oVar.f6211y && !oVar.f6170A) {
            if (B.A(3)) {
                Objects.toString(oVar);
            }
            oVar.I(oVar.B(oVar.f6198l), null, oVar.f6198l);
            View view = oVar.f6185P;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                oVar.f6185P.setTag(R.id.fragment_container_view_tag, oVar);
                if (oVar.f6179J) {
                    oVar.f6185P.setVisibility(8);
                }
                oVar.G(oVar.f6185P);
                oVar.f6174E.p(2);
                this.f6071a.L(false);
                oVar.f6197k = 2;
            }
        }
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z5 = this.f6074d;
        o oVar = this.f6073c;
        if (z5) {
            if (B.A(2)) {
                Objects.toString(oVar);
                return;
            }
            return;
        }
        try {
            this.f6074d = true;
            while (true) {
                int d6 = d();
                int i6 = oVar.f6197k;
                if (d6 != i6) {
                    if (d6 > i6) {
                        switch (i6 + 1) {
                            case 0:
                                c();
                                break;
                            case 1:
                                e();
                                break;
                            case 2:
                                j();
                                f();
                                break;
                            case 3:
                                a();
                                break;
                            case 4:
                                if (oVar.f6185P != null && (viewGroup2 = oVar.f6184O) != null) {
                                    C0191h f6 = C0191h.f(viewGroup2, oVar.o().z());
                                    int b2 = AbstractC1854a.b(oVar.f6185P.getVisibility());
                                    f6.getClass();
                                    if (B.A(2)) {
                                        Objects.toString(oVar);
                                    }
                                    f6.a(b2, 2, this);
                                }
                                oVar.f6197k = 4;
                                break;
                            case 5:
                                p();
                                break;
                            case 6:
                                oVar.f6197k = 6;
                                break;
                            case 7:
                                n();
                                break;
                        }
                    } else {
                        switch (i6 - 1) {
                            case -1:
                                i();
                                break;
                            case 0:
                                g();
                                break;
                            case 1:
                                h();
                                oVar.f6197k = 1;
                                break;
                            case 2:
                                oVar.f6211y = false;
                                oVar.f6197k = 2;
                                break;
                            case 3:
                                if (B.A(3)) {
                                    Objects.toString(oVar);
                                }
                                if (oVar.f6185P != null && oVar.f6199m == null) {
                                    o();
                                }
                                if (oVar.f6185P != null && (viewGroup3 = oVar.f6184O) != null) {
                                    C0191h f7 = C0191h.f(viewGroup3, oVar.o().z());
                                    f7.getClass();
                                    if (B.A(2)) {
                                        Objects.toString(oVar);
                                    }
                                    f7.a(1, 3, this);
                                }
                                oVar.f6197k = 3;
                                break;
                            case 4:
                                q();
                                break;
                            case 5:
                                oVar.f6197k = 5;
                                break;
                            case 6:
                                l();
                                break;
                        }
                    }
                } else {
                    if (oVar.f6189T) {
                        if (oVar.f6185P != null && (viewGroup = oVar.f6184O) != null) {
                            C0191h f8 = C0191h.f(viewGroup, oVar.o().z());
                            if (oVar.f6179J) {
                                f8.getClass();
                                if (B.A(2)) {
                                    Objects.toString(oVar);
                                }
                                f8.a(3, 1, this);
                            } else {
                                f8.getClass();
                                if (B.A(2)) {
                                    Objects.toString(oVar);
                                }
                                f8.a(2, 1, this);
                            }
                        }
                        B b6 = oVar.f6172C;
                        if (b6 != null && oVar.f6208v && B.B(oVar)) {
                            b6.f6029x = true;
                        }
                        oVar.f6189T = false;
                    }
                    this.f6074d = false;
                    return;
                }
            }
        } catch (Throwable th) {
            this.f6074d = false;
            throw th;
        }
    }

    public final void l() {
        boolean A5 = B.A(3);
        o oVar = this.f6073c;
        if (A5) {
            Objects.toString(oVar);
        }
        oVar.f6174E.p(5);
        if (oVar.f6185P != null) {
            oVar.f6193X.b(EnumC0209l.ON_PAUSE);
        }
        oVar.f6192W.d(EnumC0209l.ON_PAUSE);
        oVar.f6197k = 6;
        oVar.f6183N = true;
        this.f6071a.B(false);
    }

    public final void m(ClassLoader classLoader) {
        o oVar = this.f6073c;
        Bundle bundle = oVar.f6198l;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            oVar.f6199m = oVar.f6198l.getSparseParcelableArray("android:view_state");
            oVar.f6200n = oVar.f6198l.getBundle("android:view_registry_state");
            oVar.f6205s = oVar.f6198l.getString("android:target_state");
            if (oVar.f6205s != null) {
                oVar.f6206t = oVar.f6198l.getInt("android:target_req_state", 0);
            }
            Boolean bool = oVar.f6201o;
            if (bool != null) {
                oVar.f6187R = bool.booleanValue();
                oVar.f6201o = null;
            } else {
                oVar.f6187R = oVar.f6198l.getBoolean("android:user_visible_hint", true);
            }
            if (!oVar.f6187R) {
                oVar.f6186Q = true;
            }
        }
    }

    public final void n() {
        View view;
        boolean A5 = B.A(3);
        o oVar = this.f6073c;
        if (A5) {
            Objects.toString(oVar);
        }
        C0197n c0197n = oVar.f6188S;
        if (c0197n == null) {
            view = null;
        } else {
            view = c0197n.f6168k;
        }
        if (view != null) {
            if (view != oVar.f6185P) {
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent != oVar.f6185P) {
                    }
                }
            }
            view.requestFocus();
            if (B.A(2)) {
                view.toString();
                Objects.toString(oVar);
                Objects.toString(oVar.f6185P.findFocus());
            }
        }
        oVar.j().f6168k = null;
        oVar.f6174E.F();
        oVar.f6174E.t(true);
        oVar.f6197k = 7;
        oVar.f6183N = false;
        oVar.C();
        if (oVar.f6183N) {
            androidx.lifecycle.t tVar = oVar.f6192W;
            EnumC0209l enumC0209l = EnumC0209l.ON_RESUME;
            tVar.d(enumC0209l);
            if (oVar.f6185P != null) {
                oVar.f6193X.f6082l.d(enumC0209l);
            }
            B b2 = oVar.f6174E;
            b2.f6030y = false;
            b2.f6031z = false;
            b2.f6006F.f6043h = false;
            b2.p(7);
            this.f6071a.H(false);
            oVar.f6198l = null;
            oVar.f6199m = null;
            oVar.f6200n = null;
            return;
        }
        throw new AndroidRuntimeException("Fragment " + oVar + " did not call through to super.onResume()");
    }

    public final void o() {
        o oVar = this.f6073c;
        if (oVar.f6185P != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            oVar.f6185P.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                oVar.f6199m = sparseArray;
            }
            Bundle bundle = new Bundle();
            oVar.f6193X.f6083m.e(bundle);
            if (!bundle.isEmpty()) {
                oVar.f6200n = bundle;
            }
        }
    }

    public final void p() {
        boolean A5 = B.A(3);
        o oVar = this.f6073c;
        if (A5) {
            Objects.toString(oVar);
        }
        oVar.f6174E.F();
        oVar.f6174E.t(true);
        oVar.f6197k = 5;
        oVar.f6183N = false;
        oVar.E();
        if (oVar.f6183N) {
            androidx.lifecycle.t tVar = oVar.f6192W;
            EnumC0209l enumC0209l = EnumC0209l.ON_START;
            tVar.d(enumC0209l);
            if (oVar.f6185P != null) {
                oVar.f6193X.f6082l.d(enumC0209l);
            }
            B b2 = oVar.f6174E;
            b2.f6030y = false;
            b2.f6031z = false;
            b2.f6006F.f6043h = false;
            b2.p(5);
            this.f6071a.J(false);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + oVar + " did not call through to super.onStart()");
    }

    public final void q() {
        boolean A5 = B.A(3);
        o oVar = this.f6073c;
        if (A5) {
            Objects.toString(oVar);
        }
        B b2 = oVar.f6174E;
        b2.f6031z = true;
        b2.f6006F.f6043h = true;
        b2.p(4);
        if (oVar.f6185P != null) {
            oVar.f6193X.b(EnumC0209l.ON_STOP);
        }
        oVar.f6192W.d(EnumC0209l.ON_STOP);
        oVar.f6197k = 4;
        oVar.f6183N = false;
        oVar.F();
        if (oVar.f6183N) {
            this.f6071a.K(false);
            return;
        }
        throw new AndroidRuntimeException("Fragment " + oVar + " did not call through to super.onStop()");
    }

    public H(m2.h hVar, g2.e eVar, ClassLoader classLoader, v vVar, G g) {
        this.f6071a = hVar;
        this.f6072b = eVar;
        o a6 = vVar.a(g.f6058k);
        this.f6073c = a6;
        Bundle bundle = g.f6067t;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        a6.R(bundle);
        a6.f6202p = g.f6059l;
        a6.f6210x = g.f6060m;
        a6.f6212z = true;
        a6.f6176G = g.f6061n;
        a6.f6177H = g.f6062o;
        a6.f6178I = g.f6063p;
        a6.f6181L = g.f6064q;
        a6.f6209w = g.f6065r;
        a6.f6180K = g.f6066s;
        a6.f6179J = g.f6068u;
        a6.f6191V = EnumC0210m.values()[g.f6069v];
        Bundle bundle2 = g.f6070w;
        if (bundle2 != null) {
            a6.f6198l = bundle2;
        } else {
            a6.f6198l = new Bundle();
        }
        if (B.A(2)) {
            Objects.toString(a6);
        }
    }

    public H(m2.h hVar, g2.e eVar, o oVar, G g) {
        this.f6071a = hVar;
        this.f6072b = eVar;
        this.f6073c = oVar;
        oVar.f6199m = null;
        oVar.f6200n = null;
        oVar.f6171B = 0;
        oVar.f6211y = false;
        oVar.f6208v = false;
        o oVar2 = oVar.f6204r;
        oVar.f6205s = oVar2 != null ? oVar2.f6202p : null;
        oVar.f6204r = null;
        Bundle bundle = g.f6070w;
        if (bundle != null) {
            oVar.f6198l = bundle;
        } else {
            oVar.f6198l = new Bundle();
        }
    }
}
