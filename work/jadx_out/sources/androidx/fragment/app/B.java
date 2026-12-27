package androidx.fragment.app;

import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.EnumC0210m;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import d0.C1698a;
import d0.C1699b;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: A, reason: collision with root package name */
    public boolean f6001A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f6002B;

    /* renamed from: C, reason: collision with root package name */
    public ArrayList f6003C;

    /* renamed from: D, reason: collision with root package name */
    public ArrayList f6004D;

    /* renamed from: E, reason: collision with root package name */
    public ArrayList f6005E;

    /* renamed from: F, reason: collision with root package name */
    public D f6006F;

    /* renamed from: G, reason: collision with root package name */
    public final A3.h f6007G;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6009b;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f6011d;
    public ArrayList e;
    public androidx.activity.g g;

    /* renamed from: k, reason: collision with root package name */
    public final m2.h f6016k;

    /* renamed from: l, reason: collision with root package name */
    public final CopyOnWriteArrayList f6017l;

    /* renamed from: m, reason: collision with root package name */
    public int f6018m;

    /* renamed from: n, reason: collision with root package name */
    public p f6019n;

    /* renamed from: o, reason: collision with root package name */
    public r f6020o;

    /* renamed from: p, reason: collision with root package name */
    public o f6021p;

    /* renamed from: q, reason: collision with root package name */
    public o f6022q;

    /* renamed from: r, reason: collision with root package name */
    public final v f6023r;

    /* renamed from: s, reason: collision with root package name */
    public final T1.j f6024s;

    /* renamed from: t, reason: collision with root package name */
    public androidx.activity.result.c f6025t;

    /* renamed from: u, reason: collision with root package name */
    public androidx.activity.result.c f6026u;

    /* renamed from: v, reason: collision with root package name */
    public androidx.activity.result.c f6027v;

    /* renamed from: w, reason: collision with root package name */
    public ArrayDeque f6028w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f6029x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f6030y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f6031z;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f6008a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final g2.e f6010c = new g2.e(16);

    /* renamed from: f, reason: collision with root package name */
    public final t f6012f = new t(this);

    /* renamed from: h, reason: collision with root package name */
    public final u f6013h = new u(this);

    /* renamed from: i, reason: collision with root package name */
    public final AtomicInteger f6014i = new AtomicInteger();

    /* renamed from: j, reason: collision with root package name */
    public final Map f6015j = Collections.synchronizedMap(new HashMap());

    public B() {
        Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        new P2.e(26, this);
        this.f6016k = new m2.h(this);
        this.f6017l = new CopyOnWriteArrayList();
        this.f6018m = -1;
        this.f6023r = new v(this);
        this.f6024s = new T1.j(26);
        this.f6028w = new ArrayDeque();
        this.f6007G = new A3.h(25, this);
    }

    public static boolean A(int i6) {
        if (Log.isLoggable("FragmentManager", i6)) {
            return true;
        }
        return false;
    }

    public static boolean B(o oVar) {
        oVar.getClass();
        g2.e eVar = oVar.f6174E.f6010c;
        eVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (H h6 : ((HashMap) eVar.f21498m).values()) {
            if (h6 != null) {
                arrayList.add(h6.f6073c);
            } else {
                arrayList.add(null);
            }
        }
        int size = arrayList.size();
        boolean z5 = false;
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            o oVar2 = (o) obj;
            if (oVar2 != null) {
                z5 = B(oVar2);
            }
            if (z5) {
                return true;
            }
        }
        return false;
    }

    public static boolean C(o oVar) {
        if (oVar != null) {
            if (oVar.f6182M) {
                if (oVar.f6172C == null || C(oVar.f6175F)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static boolean D(o oVar) {
        if (oVar != null) {
            B b2 = oVar.f6172C;
            if (oVar.equals(b2.f6022q) && D(b2.f6021p)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void E(int i6, boolean z5) {
        HashMap hashMap;
        p pVar;
        if (this.f6019n == null && i6 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z5 || i6 != this.f6018m) {
            this.f6018m = i6;
            g2.e eVar = this.f6010c;
            ArrayList arrayList = (ArrayList) eVar.f21497l;
            int size = arrayList.size();
            int i7 = 0;
            while (true) {
                hashMap = (HashMap) eVar.f21498m;
                if (i7 >= size) {
                    break;
                }
                Object obj = arrayList.get(i7);
                i7++;
                H h6 = (H) hashMap.get(((o) obj).f6202p);
                if (h6 != null) {
                    h6.k();
                }
            }
            for (H h7 : hashMap.values()) {
                if (h7 != null) {
                    h7.k();
                    o oVar = h7.f6073c;
                    if (oVar.f6209w && oVar.f6171B <= 0) {
                        eVar.B(h7);
                    }
                }
            }
            R();
            if (this.f6029x && (pVar = this.f6019n) != null && this.f6018m == 7) {
                pVar.f6217o.w();
                this.f6029x = false;
            }
        }
    }

    public final void F() {
        if (this.f6019n != null) {
            this.f6030y = false;
            this.f6031z = false;
            this.f6006F.f6043h = false;
            for (o oVar : this.f6010c.w()) {
                if (oVar != null) {
                    oVar.f6174E.F();
                }
            }
        }
    }

    public final boolean G() {
        t(false);
        s(true);
        o oVar = this.f6022q;
        if (oVar != null && oVar.l().G()) {
            return true;
        }
        boolean H5 = H(this.f6003C, this.f6004D, -1, 0);
        if (H5) {
            this.f6009b = true;
            try {
                J(this.f6003C, this.f6004D);
            } finally {
                d();
            }
        }
        S();
        if (this.f6002B) {
            this.f6002B = false;
            R();
        }
        ((HashMap) this.f6010c.f21498m).values().removeAll(Collections.singleton(null));
        return H5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0042, code lost:
    
        if ((r7 & 1) != 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        r0 = r0 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0046, code lost:
    
        if (r0 < 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        r7 = (androidx.fragment.app.C0184a) r3.f6011d.get(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
    
        if (r6 < 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        if (r6 != r7.f6109r) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean H(ArrayList arrayList, ArrayList arrayList2, int i6, int i7) {
        int i8;
        ArrayList arrayList3 = this.f6011d;
        if (arrayList3 != null) {
            if (i6 < 0 && (i7 & 1) == 0) {
                int size = arrayList3.size() - 1;
                if (size >= 0) {
                    arrayList.add(this.f6011d.remove(size));
                    arrayList2.add(Boolean.TRUE);
                    return true;
                }
                return false;
            }
            if (i6 >= 0) {
                i8 = arrayList3.size() - 1;
                while (i8 >= 0) {
                    C0184a c0184a = (C0184a) this.f6011d.get(i8);
                    if (i6 >= 0 && i6 == c0184a.f6109r) {
                        break;
                    }
                    i8--;
                }
                if (i8 < 0) {
                    return false;
                }
            } else {
                i8 = -1;
            }
            if (i8 == this.f6011d.size() - 1) {
                return false;
            }
            for (int size2 = this.f6011d.size() - 1; size2 > i8; size2--) {
                arrayList.add(this.f6011d.remove(size2));
                arrayList2.add(Boolean.TRUE);
            }
            return true;
        }
        return false;
    }

    public final void I(o oVar) {
        boolean z5;
        if (A(2)) {
            Objects.toString(oVar);
        }
        if (oVar.f6171B > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (oVar.f6180K && z5) {
            return;
        }
        g2.e eVar = this.f6010c;
        synchronized (((ArrayList) eVar.f21497l)) {
            ((ArrayList) eVar.f21497l).remove(oVar);
        }
        oVar.f6208v = false;
        if (B(oVar)) {
            this.f6029x = true;
        }
        oVar.f6209w = true;
        Q(oVar);
    }

    public final void J(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i6 = 0;
                int i7 = 0;
                while (i6 < size) {
                    if (!((C0184a) arrayList.get(i6)).f6106o) {
                        if (i7 != i6) {
                            u(arrayList, arrayList2, i7, i6);
                        }
                        i7 = i6 + 1;
                        if (((Boolean) arrayList2.get(i6)).booleanValue()) {
                            while (i7 < size && ((Boolean) arrayList2.get(i7)).booleanValue() && !((C0184a) arrayList.get(i7)).f6106o) {
                                i7++;
                            }
                        }
                        u(arrayList, arrayList2, i6, i7);
                        i6 = i7 - 1;
                    }
                    i6++;
                }
                if (i7 != size) {
                    u(arrayList, arrayList2, i7, size);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error with the back stack records");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, androidx.fragment.app.I] */
    public final void K(Parcelable parcelable) {
        int i6;
        m2.h hVar;
        boolean z5;
        H h6;
        if (parcelable != null) {
            C c6 = (C) parcelable;
            if (c6.f6032k == null) {
                return;
            }
            g2.e eVar = this.f6010c;
            ((HashMap) eVar.f21498m).clear();
            ArrayList arrayList = c6.f6032k;
            int size = arrayList.size();
            int i7 = 0;
            while (true) {
                i6 = 2;
                hVar = this.f6016k;
                if (i7 >= size) {
                    break;
                }
                Object obj = arrayList.get(i7);
                i7++;
                G g = (G) obj;
                if (g != null) {
                    o oVar = (o) this.f6006F.f6040c.get(g.f6059l);
                    if (oVar != null) {
                        if (A(2)) {
                            oVar.toString();
                        }
                        h6 = new H(hVar, eVar, oVar, g);
                    } else {
                        h6 = new H(this.f6016k, this.f6010c, this.f6019n.f6214l.getClassLoader(), y(), g);
                    }
                    o oVar2 = h6.f6073c;
                    oVar2.f6172C = this;
                    if (A(2)) {
                        oVar2.toString();
                    }
                    h6.m(this.f6019n.f6214l.getClassLoader());
                    eVar.A(h6);
                    h6.e = this.f6018m;
                }
            }
            D d6 = this.f6006F;
            d6.getClass();
            ArrayList arrayList2 = new ArrayList(d6.f6040c.values());
            int size2 = arrayList2.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj2 = arrayList2.get(i8);
                i8++;
                o oVar3 = (o) obj2;
                if (((HashMap) eVar.f21498m).get(oVar3.f6202p) != null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z5) {
                    if (A(2)) {
                        oVar3.toString();
                        Objects.toString(c6.f6032k);
                    }
                    this.f6006F.b(oVar3);
                    oVar3.f6172C = this;
                    H h7 = new H(hVar, eVar, oVar3);
                    h7.e = 1;
                    h7.k();
                    oVar3.f6209w = true;
                    h7.k();
                }
            }
            ArrayList arrayList3 = c6.f6033l;
            ((ArrayList) eVar.f21497l).clear();
            if (arrayList3 != null) {
                int size3 = arrayList3.size();
                int i9 = 0;
                while (i9 < size3) {
                    Object obj3 = arrayList3.get(i9);
                    i9++;
                    String str = (String) obj3;
                    o p5 = eVar.p(str);
                    if (p5 != null) {
                        if (A(2)) {
                            p5.toString();
                        }
                        eVar.i(p5);
                    } else {
                        throw new IllegalStateException(AbstractC1854a.o("No instantiated fragment for (", str, ")"));
                    }
                }
            }
            if (c6.f6034m != null) {
                this.f6011d = new ArrayList(c6.f6034m.length);
                int i10 = 0;
                while (true) {
                    C0185b[] c0185bArr = c6.f6034m;
                    if (i10 >= c0185bArr.length) {
                        break;
                    }
                    C0185b c0185b = c0185bArr[i10];
                    c0185b.getClass();
                    C0184a c0184a = new C0184a(this);
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        int[] iArr = c0185b.f6110k;
                        if (i11 >= iArr.length) {
                            break;
                        }
                        ?? obj4 = new Object();
                        int i13 = i11 + 1;
                        obj4.f6075a = iArr[i11];
                        if (A(i6)) {
                            c0184a.toString();
                            int i14 = iArr[i13];
                        }
                        String str2 = (String) c0185b.f6111l.get(i12);
                        if (str2 != null) {
                            obj4.f6076b = eVar.p(str2);
                        } else {
                            obj4.f6076b = null;
                        }
                        obj4.g = EnumC0210m.values()[c0185b.f6112m[i12]];
                        obj4.f6080h = EnumC0210m.values()[c0185b.f6113n[i12]];
                        int i15 = iArr[i13];
                        obj4.f6077c = i15;
                        int i16 = iArr[i11 + 2];
                        obj4.f6078d = i16;
                        int i17 = i11 + 4;
                        int i18 = iArr[i11 + 3];
                        obj4.e = i18;
                        i11 += 5;
                        int i19 = iArr[i17];
                        obj4.f6079f = i19;
                        c0184a.f6095b = i15;
                        c0184a.f6096c = i16;
                        c0184a.f6097d = i18;
                        c0184a.e = i19;
                        c0184a.b(obj4);
                        i12++;
                        i6 = 2;
                    }
                    c0184a.f6098f = c0185b.f6114o;
                    c0184a.f6099h = c0185b.f6115p;
                    c0184a.f6109r = c0185b.f6116q;
                    c0184a.g = true;
                    c0184a.f6100i = c0185b.f6117r;
                    c0184a.f6101j = c0185b.f6118s;
                    c0184a.f6102k = c0185b.f6119t;
                    c0184a.f6103l = c0185b.f6120u;
                    c0184a.f6104m = c0185b.f6121v;
                    c0184a.f6105n = c0185b.f6122w;
                    c0184a.f6106o = c0185b.f6123x;
                    c0184a.c(1);
                    if (A(2)) {
                        c0184a.toString();
                        PrintWriter printWriter = new PrintWriter(new K());
                        c0184a.f("  ", printWriter, false);
                        printWriter.close();
                    }
                    this.f6011d.add(c0184a);
                    i10++;
                    i6 = 2;
                }
            } else {
                this.f6011d = null;
            }
            this.f6014i.set(c6.f6035n);
            String str3 = c6.f6036o;
            if (str3 != null) {
                o p6 = eVar.p(str3);
                this.f6022q = p6;
                n(p6);
            }
            ArrayList arrayList4 = c6.f6037p;
            if (arrayList4 != null) {
                for (int i20 = 0; i20 < arrayList4.size(); i20++) {
                    Bundle bundle = (Bundle) c6.f6038q.get(i20);
                    bundle.setClassLoader(this.f6019n.f6214l.getClassLoader());
                    this.f6015j.put(arrayList4.get(i20), bundle);
                }
            }
            this.f6028w = new ArrayDeque(c6.f6039r);
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [androidx.fragment.app.C, java.lang.Object] */
    public final C L() {
        int i6;
        ArrayList arrayList;
        C0185b[] c0185bArr;
        int size;
        Iterator it = e().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C0191h c0191h = (C0191h) it.next();
            if (c0191h.e) {
                c0191h.e = false;
                c0191h.c();
            }
        }
        Iterator it2 = e().iterator();
        while (it2.hasNext()) {
            ((C0191h) it2.next()).e();
        }
        t(true);
        this.f6030y = true;
        this.f6006F.f6043h = true;
        g2.e eVar = this.f6010c;
        eVar.getClass();
        HashMap hashMap = (HashMap) eVar.f21498m;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it3 = hashMap.values().iterator();
        while (true) {
            Bundle bundle = null;
            if (!it3.hasNext()) {
                break;
            }
            H h6 = (H) it3.next();
            if (h6 != null) {
                o oVar = h6.f6073c;
                G g = new G(oVar);
                if (oVar.f6197k > -1 && g.f6070w == null) {
                    Bundle bundle2 = new Bundle();
                    oVar.D(bundle2);
                    oVar.f6195Z.e(bundle2);
                    C L5 = oVar.f6174E.L();
                    if (L5 != null) {
                        bundle2.putParcelable("android:support:fragments", L5);
                    }
                    h6.f6071a.I(false);
                    if (!bundle2.isEmpty()) {
                        bundle = bundle2;
                    }
                    if (oVar.f6185P != null) {
                        h6.o();
                    }
                    if (oVar.f6199m != null) {
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        bundle.putSparseParcelableArray("android:view_state", oVar.f6199m);
                    }
                    if (oVar.f6200n != null) {
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        bundle.putBundle("android:view_registry_state", oVar.f6200n);
                    }
                    if (!oVar.f6187R) {
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        bundle.putBoolean("android:user_visible_hint", oVar.f6187R);
                    }
                    g.f6070w = bundle;
                    if (oVar.f6205s != null) {
                        if (bundle == null) {
                            g.f6070w = new Bundle();
                        }
                        g.f6070w.putString("android:target_state", oVar.f6205s);
                        int i7 = oVar.f6206t;
                        if (i7 != 0) {
                            g.f6070w.putInt("android:target_req_state", i7);
                        }
                    }
                } else {
                    g.f6070w = oVar.f6198l;
                }
                arrayList2.add(g);
                if (A(2)) {
                    Objects.toString(oVar);
                    Objects.toString(g.f6070w);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            A(2);
            return null;
        }
        g2.e eVar2 = this.f6010c;
        synchronized (((ArrayList) eVar2.f21497l)) {
            try {
                if (((ArrayList) eVar2.f21497l).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) eVar2.f21497l).size());
                    ArrayList arrayList3 = (ArrayList) eVar2.f21497l;
                    int size2 = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        o oVar2 = (o) obj;
                        arrayList.add(oVar2.f6202p);
                        if (A(2)) {
                            oVar2.toString();
                        }
                    }
                }
            } finally {
            }
        }
        ArrayList arrayList4 = this.f6011d;
        if (arrayList4 != null && (size = arrayList4.size()) > 0) {
            c0185bArr = new C0185b[size];
            for (i6 = 0; i6 < size; i6++) {
                c0185bArr[i6] = new C0185b((C0184a) this.f6011d.get(i6));
                if (A(2)) {
                    Objects.toString(this.f6011d.get(i6));
                }
            }
        } else {
            c0185bArr = null;
        }
        ?? obj2 = new Object();
        obj2.f6036o = null;
        ArrayList arrayList5 = new ArrayList();
        obj2.f6037p = arrayList5;
        ArrayList arrayList6 = new ArrayList();
        obj2.f6038q = arrayList6;
        obj2.f6032k = arrayList2;
        obj2.f6033l = arrayList;
        obj2.f6034m = c0185bArr;
        obj2.f6035n = this.f6014i.get();
        o oVar3 = this.f6022q;
        if (oVar3 != null) {
            obj2.f6036o = oVar3.f6202p;
        }
        arrayList5.addAll(this.f6015j.keySet());
        arrayList6.addAll(this.f6015j.values());
        obj2.f6039r = new ArrayList(this.f6028w);
        return obj2;
    }

    public final void M() {
        synchronized (this.f6008a) {
            try {
                if (this.f6008a.size() == 1) {
                    this.f6019n.f6215m.removeCallbacks(this.f6007G);
                    this.f6019n.f6215m.post(this.f6007G);
                    S();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void N(o oVar, boolean z5) {
        ViewGroup x2 = x(oVar);
        if (x2 != null && (x2 instanceof FragmentContainerView)) {
            ((FragmentContainerView) x2).setDrawDisappearingViewsLast(!z5);
        }
    }

    public final void O(o oVar, EnumC0210m enumC0210m) {
        if (oVar.equals(this.f6010c.p(oVar.f6202p)) && (oVar.f6173D == null || oVar.f6172C == this)) {
            oVar.f6191V = enumC0210m;
            return;
        }
        throw new IllegalArgumentException("Fragment " + oVar + " is not an active fragment of FragmentManager " + this);
    }

    public final void P(o oVar) {
        if (oVar != null) {
            if (!oVar.equals(this.f6010c.p(oVar.f6202p)) || (oVar.f6173D != null && oVar.f6172C != this)) {
                throw new IllegalArgumentException("Fragment " + oVar + " is not an active fragment of FragmentManager " + this);
            }
        }
        o oVar2 = this.f6022q;
        this.f6022q = oVar;
        n(oVar2);
        n(this.f6022q);
    }

    public final void Q(o oVar) {
        int i6;
        int i7;
        int i8;
        int i9;
        ViewGroup x2 = x(oVar);
        if (x2 != null) {
            C0197n c0197n = oVar.f6188S;
            boolean z5 = false;
            if (c0197n == null) {
                i6 = 0;
            } else {
                i6 = c0197n.f6161b;
            }
            if (c0197n == null) {
                i7 = 0;
            } else {
                i7 = c0197n.f6162c;
            }
            int i10 = i7 + i6;
            if (c0197n == null) {
                i8 = 0;
            } else {
                i8 = c0197n.f6163d;
            }
            int i11 = i8 + i10;
            if (c0197n == null) {
                i9 = 0;
            } else {
                i9 = c0197n.e;
            }
            if (i9 + i11 > 0) {
                if (x2.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    x2.setTag(R.id.visible_removing_fragment_view_tag, oVar);
                }
                o oVar2 = (o) x2.getTag(R.id.visible_removing_fragment_view_tag);
                C0197n c0197n2 = oVar.f6188S;
                if (c0197n2 != null) {
                    z5 = c0197n2.f6160a;
                }
                if (oVar2.f6188S != null) {
                    oVar2.j().f6160a = z5;
                }
            }
        }
    }

    public final void R() {
        ArrayList r5 = this.f6010c.r();
        int size = r5.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = r5.get(i6);
            i6++;
            H h6 = (H) obj;
            o oVar = h6.f6073c;
            if (oVar.f6186Q) {
                if (this.f6009b) {
                    this.f6002B = true;
                } else {
                    oVar.f6186Q = false;
                    h6.k();
                }
            }
        }
    }

    public final void S() {
        int i6;
        synchronized (this.f6008a) {
            try {
                boolean z5 = true;
                if (!this.f6008a.isEmpty()) {
                    this.f6013h.f6226a = true;
                    return;
                }
                u uVar = this.f6013h;
                ArrayList arrayList = this.f6011d;
                if (arrayList != null) {
                    i6 = arrayList.size();
                } else {
                    i6 = 0;
                }
                if (i6 <= 0 || !D(this.f6021p)) {
                    z5 = false;
                }
                uVar.f6226a = z5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final H a(o oVar) {
        if (A(2)) {
            Objects.toString(oVar);
        }
        H f6 = f(oVar);
        oVar.f6172C = this;
        g2.e eVar = this.f6010c;
        eVar.A(f6);
        if (!oVar.f6180K) {
            eVar.i(oVar);
            oVar.f6209w = false;
            if (oVar.f6185P == null) {
                oVar.f6189T = false;
            }
            if (B(oVar)) {
                this.f6029x = true;
            }
        }
        return f6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(p pVar, r rVar, o oVar) {
        D d6;
        String str;
        p pVar2;
        if (this.f6019n == null) {
            this.f6019n = pVar;
            this.f6020o = rVar;
            this.f6021p = oVar;
            CopyOnWriteArrayList copyOnWriteArrayList = this.f6017l;
            if (oVar != 0) {
                copyOnWriteArrayList.add(new w(oVar));
            } else if (pVar != null) {
                copyOnWriteArrayList.add(pVar);
            }
            if (this.f6021p != null) {
                S();
            }
            if (pVar != null) {
                androidx.activity.g gVar = pVar.f6217o.f4782q;
                this.g = gVar;
                if (oVar != 0) {
                    pVar2 = oVar;
                } else {
                    pVar2 = pVar;
                }
                gVar.a(pVar2, this.f6013h);
            }
            boolean z5 = false;
            if (oVar != 0) {
                D d7 = oVar.f6172C.f6006F;
                HashMap hashMap = d7.f6041d;
                D d8 = (D) hashMap.get(oVar.f6202p);
                if (d8 == null) {
                    d8 = new D(d7.f6042f);
                    hashMap.put(oVar.f6202p, d8);
                }
                this.f6006F = d8;
            } else if (pVar != null) {
                androidx.lifecycle.M t5 = pVar.f6217o.t();
                I4.d.e(t5, "store");
                C1698a c1698a = C1698a.f21040l;
                I4.d.e(c1698a, "defaultCreationExtras");
                String canonicalName = D.class.getCanonicalName();
                if (canonicalName != null) {
                    String concat = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName);
                    I4.d.e(concat, "key");
                    LinkedHashMap linkedHashMap = t5.f6268a;
                    androidx.lifecycle.K k5 = (androidx.lifecycle.K) linkedHashMap.get(concat);
                    if (D.class.isInstance(k5)) {
                        I4.d.c(k5, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
                    } else {
                        ((LinkedHashMap) new C1699b(c1698a).f811k).put(androidx.lifecycle.L.f6266b, concat);
                        try {
                            d6 = new D(true);
                        } catch (AbstractMethodError unused) {
                            d6 = new D(true);
                        }
                        k5 = d6;
                        androidx.lifecycle.K k6 = (androidx.lifecycle.K) linkedHashMap.put(concat, k5);
                        if (k6 != null) {
                            k6.a();
                        }
                    }
                    this.f6006F = (D) k5;
                } else {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
            } else {
                this.f6006F = new D(false);
            }
            D d9 = this.f6006F;
            if (this.f6030y || this.f6031z) {
                z5 = true;
            }
            d9.f6043h = z5;
            this.f6010c.f21499n = d9;
            p pVar3 = this.f6019n;
            if (pVar3 != null) {
                FragmentActivity fragmentActivity = pVar3.f6217o;
                if (oVar != 0) {
                    str = Up.q(new StringBuilder(), oVar.f6202p, ":");
                } else {
                    str = "";
                }
                String str2 = "FragmentManager:" + str;
                String n2 = Up.n(str2, "StartActivityForResult");
                x xVar = new x(2);
                f5.h hVar = new f5.h(23, this);
                androidx.activity.d dVar = fragmentActivity.f4785t;
                this.f6025t = dVar.d(n2, xVar, hVar);
                this.f6026u = dVar.d(Up.n(str2, "StartIntentSenderForResult"), new x(0), new I0.j(22, this));
                this.f6027v = dVar.d(Up.n(str2, "RequestPermissions"), new x(1), new R0.f(28, this));
                return;
            }
            return;
        }
        throw new IllegalStateException("Already attached");
    }

    public final void c(o oVar) {
        if (A(2)) {
            Objects.toString(oVar);
        }
        if (oVar.f6180K) {
            oVar.f6180K = false;
            if (!oVar.f6208v) {
                this.f6010c.i(oVar);
                if (A(2)) {
                    oVar.toString();
                }
                if (B(oVar)) {
                    this.f6029x = true;
                }
            }
        }
    }

    public final void d() {
        this.f6009b = false;
        this.f6004D.clear();
        this.f6003C.clear();
    }

    public final HashSet e() {
        HashSet hashSet = new HashSet();
        ArrayList r5 = this.f6010c.r();
        int size = r5.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = r5.get(i6);
            i6++;
            ViewGroup viewGroup = ((H) obj).f6073c.f6184O;
            if (viewGroup != null) {
                hashSet.add(C0191h.f(viewGroup, z()));
            }
        }
        return hashSet;
    }

    public final H f(o oVar) {
        String str = oVar.f6202p;
        g2.e eVar = this.f6010c;
        H h6 = (H) ((HashMap) eVar.f21498m).get(str);
        if (h6 != null) {
            return h6;
        }
        H h7 = new H(this.f6016k, eVar, oVar);
        h7.m(this.f6019n.f6214l.getClassLoader());
        h7.e = this.f6018m;
        return h7;
    }

    public final void g(o oVar) {
        if (A(2)) {
            Objects.toString(oVar);
        }
        if (!oVar.f6180K) {
            oVar.f6180K = true;
            if (oVar.f6208v) {
                if (A(2)) {
                    oVar.toString();
                }
                g2.e eVar = this.f6010c;
                synchronized (((ArrayList) eVar.f21497l)) {
                    ((ArrayList) eVar.f21497l).remove(oVar);
                }
                oVar.f6208v = false;
                if (B(oVar)) {
                    this.f6029x = true;
                }
                Q(oVar);
            }
        }
    }

    public final void h() {
        for (o oVar : this.f6010c.w()) {
            if (oVar != null) {
                oVar.f6183N = true;
                oVar.f6174E.h();
            }
        }
    }

    public final boolean i() {
        boolean z5;
        if (this.f6018m >= 1) {
            for (o oVar : this.f6010c.w()) {
                if (oVar != null) {
                    if (!oVar.f6179J) {
                        z5 = oVar.f6174E.i();
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean j() {
        boolean z5;
        if (this.f6018m < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z6 = false;
        for (o oVar : this.f6010c.w()) {
            if (oVar != null && C(oVar)) {
                if (!oVar.f6179J) {
                    z5 = oVar.f6174E.j();
                } else {
                    z5 = false;
                }
                if (z5) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(oVar);
                    z6 = true;
                }
            }
        }
        if (this.e != null) {
            for (int i6 = 0; i6 < this.e.size(); i6++) {
                o oVar2 = (o) this.e.get(i6);
                if (arrayList == null || !arrayList.contains(oVar2)) {
                    oVar2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z6;
    }

    public final void k() {
        this.f6001A = true;
        t(true);
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((C0191h) it.next()).e();
        }
        p(-1);
        this.f6019n = null;
        this.f6020o = null;
        this.f6021p = null;
        if (this.g != null) {
            Iterator it2 = this.f6013h.f6227b.iterator();
            while (it2.hasNext()) {
                ((androidx.activity.a) it2.next()).cancel();
            }
            this.g = null;
        }
        androidx.activity.result.c cVar = this.f6025t;
        if (cVar != null) {
            cVar.f4819m.f(cVar.f4818l);
            androidx.activity.result.c cVar2 = this.f6026u;
            cVar2.f4819m.f(cVar2.f4818l);
            androidx.activity.result.c cVar3 = this.f6027v;
            cVar3.f4819m.f(cVar3.f4818l);
        }
    }

    public final boolean l() {
        boolean z5;
        if (this.f6018m >= 1) {
            for (o oVar : this.f6010c.w()) {
                if (oVar != null) {
                    if (!oVar.f6179J) {
                        z5 = oVar.f6174E.l();
                    } else {
                        z5 = false;
                    }
                    if (z5) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void m() {
        if (this.f6018m >= 1) {
            for (o oVar : this.f6010c.w()) {
                if (oVar != null && !oVar.f6179J) {
                    oVar.f6174E.m();
                }
            }
        }
    }

    public final void n(o oVar) {
        if (oVar != null) {
            if (oVar.equals(this.f6010c.p(oVar.f6202p))) {
                oVar.f6172C.getClass();
                boolean D5 = D(oVar);
                Boolean bool = oVar.f6207u;
                if (bool == null || bool.booleanValue() != D5) {
                    oVar.f6207u = Boolean.valueOf(D5);
                    B b2 = oVar.f6174E;
                    b2.S();
                    b2.n(b2.f6022q);
                }
            }
        }
    }

    public final boolean o() {
        boolean z5;
        boolean z6 = false;
        if (this.f6018m < 1) {
            return false;
        }
        for (o oVar : this.f6010c.w()) {
            if (oVar != null && C(oVar)) {
                if (!oVar.f6179J) {
                    z5 = oVar.f6174E.o();
                } else {
                    z5 = false;
                }
                if (z5) {
                    z6 = true;
                }
            }
        }
        return z6;
    }

    public final void p(int i6) {
        try {
            this.f6009b = true;
            for (H h6 : ((HashMap) this.f6010c.f21498m).values()) {
                if (h6 != null) {
                    h6.e = i6;
                }
            }
            E(i6, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((C0191h) it.next()).e();
            }
            this.f6009b = false;
            t(true);
        } catch (Throwable th) {
            this.f6009b = false;
            throw th;
        }
    }

    public final void q(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String n2 = Up.n(str, "    ");
        g2.e eVar = this.f6010c;
        eVar.getClass();
        String str2 = str + "    ";
        HashMap hashMap = (HashMap) eVar.f21498m;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (H h6 : hashMap.values()) {
                printWriter.print(str);
                if (h6 != null) {
                    o oVar = h6.f6073c;
                    printWriter.println(oVar);
                    oVar.i(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList arrayList = (ArrayList) eVar.f21497l;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i6 = 0; i6 < size3; i6++) {
                o oVar2 = (o) arrayList.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(oVar2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i7 = 0; i7 < size2; i7++) {
                o oVar3 = (o) this.e.get(i7);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i7);
                printWriter.print(": ");
                printWriter.println(oVar3.toString());
            }
        }
        ArrayList arrayList3 = this.f6011d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i8 = 0; i8 < size; i8++) {
                C0184a c0184a = (C0184a) this.f6011d.get(i8);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i8);
                printWriter.print(": ");
                printWriter.println(c0184a.toString());
                c0184a.f(n2, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f6014i.get());
        synchronized (this.f6008a) {
            try {
                int size4 = this.f6008a.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i9 = 0; i9 < size4; i9++) {
                        Object obj = (z) this.f6008a.get(i9);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i9);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f6019n);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f6020o);
        if (this.f6021p != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f6021p);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f6018m);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f6030y);
        printWriter.print(" mStopped=");
        printWriter.print(this.f6031z);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f6001A);
        if (this.f6029x) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f6029x);
        }
    }

    public final void r(z zVar, boolean z5) {
        if (!z5) {
            if (this.f6019n == null) {
                if (this.f6001A) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            if (this.f6030y || this.f6031z) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f6008a) {
            try {
                if (this.f6019n == null) {
                    if (z5) {
                    } else {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f6008a.add(zVar);
                    M();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s(boolean z5) {
        if (!this.f6009b) {
            if (this.f6019n == null) {
                if (this.f6001A) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            if (Looper.myLooper() == this.f6019n.f6215m.getLooper()) {
                if (!z5 && (this.f6030y || this.f6031z)) {
                    throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
                }
                if (this.f6003C == null) {
                    this.f6003C = new ArrayList();
                    this.f6004D = new ArrayList();
                }
                this.f6009b = false;
                return;
            }
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        throw new IllegalStateException("FragmentManager is already executing transactions");
    }

    public final boolean t(boolean z5) {
        boolean z6;
        s(z5);
        boolean z7 = false;
        while (true) {
            ArrayList arrayList = this.f6003C;
            ArrayList arrayList2 = this.f6004D;
            synchronized (this.f6008a) {
                try {
                    if (this.f6008a.isEmpty()) {
                        z6 = false;
                    } else {
                        int size = this.f6008a.size();
                        z6 = false;
                        for (int i6 = 0; i6 < size; i6++) {
                            z6 |= ((z) this.f6008a.get(i6)).a(arrayList, arrayList2);
                        }
                        this.f6008a.clear();
                        this.f6019n.f6215m.removeCallbacks(this.f6007G);
                    }
                } finally {
                }
            }
            if (!z6) {
                break;
            }
            z7 = true;
            this.f6009b = true;
            try {
                J(this.f6003C, this.f6004D);
            } finally {
                d();
            }
        }
        S();
        if (this.f6002B) {
            this.f6002B = false;
            R();
        }
        ((HashMap) this.f6010c.f21498m).values().removeAll(Collections.singleton(null));
        return z7;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        o oVar = this.f6021p;
        if (oVar != null) {
            sb.append(oVar.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f6021p)));
            sb.append("}");
        } else {
            p pVar = this.f6019n;
            if (pVar != null) {
                sb.append(pVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f6019n)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(ArrayList arrayList, ArrayList arrayList2, int i6, int i7) {
        ViewGroup viewGroup;
        boolean z5;
        int i8;
        boolean z6;
        int i9;
        int i10;
        boolean z7 = ((C0184a) arrayList.get(i6)).f6106o;
        ArrayList arrayList3 = this.f6005E;
        if (arrayList3 == null) {
            this.f6005E = new ArrayList();
        } else {
            arrayList3.clear();
        }
        ArrayList arrayList4 = this.f6005E;
        g2.e eVar = this.f6010c;
        arrayList4.addAll(eVar.w());
        o oVar = this.f6022q;
        int i11 = i6;
        boolean z8 = false;
        while (true) {
            int i12 = 1;
            if (i11 < i7) {
                C0184a c0184a = (C0184a) arrayList.get(i11);
                if (!((Boolean) arrayList2.get(i11)).booleanValue()) {
                    ArrayList arrayList5 = this.f6005E;
                    int i13 = 0;
                    while (true) {
                        ArrayList arrayList6 = c0184a.f6094a;
                        if (i13 < arrayList6.size()) {
                            I i14 = (I) arrayList6.get(i13);
                            int i15 = i14.f6075a;
                            if (i15 != i12) {
                                z6 = z7;
                                if (i15 != 2) {
                                    if (i15 != 3 && i15 != 6) {
                                        if (i15 != 7) {
                                            if (i15 == 8) {
                                                arrayList6.add(i13, new I(9, oVar));
                                                i13++;
                                                oVar = i14.f6076b;
                                            }
                                        }
                                    } else {
                                        arrayList5.remove(i14.f6076b);
                                        o oVar2 = i14.f6076b;
                                        if (oVar2 == oVar) {
                                            arrayList6.add(i13, new I(9, oVar2));
                                            i13++;
                                            i9 = i11;
                                            i10 = 1;
                                            oVar = null;
                                            i13 += i10;
                                            z7 = z6;
                                            i11 = i9;
                                            i12 = 1;
                                        }
                                    }
                                    i9 = i11;
                                    i10 = 1;
                                    i13 += i10;
                                    z7 = z6;
                                    i11 = i9;
                                    i12 = 1;
                                } else {
                                    o oVar3 = i14.f6076b;
                                    int i16 = oVar3.f6177H;
                                    int size = arrayList5.size() - 1;
                                    boolean z9 = false;
                                    while (size >= 0) {
                                        int i17 = size;
                                        o oVar4 = (o) arrayList5.get(size);
                                        int i18 = i11;
                                        if (oVar4.f6177H == i16) {
                                            if (oVar4 == oVar3) {
                                                z9 = true;
                                            } else {
                                                if (oVar4 == oVar) {
                                                    arrayList6.add(i13, new I(9, oVar4));
                                                    i13++;
                                                    oVar = null;
                                                }
                                                I i19 = new I(3, oVar4);
                                                i19.f6077c = i14.f6077c;
                                                i19.e = i14.e;
                                                i19.f6078d = i14.f6078d;
                                                i19.f6079f = i14.f6079f;
                                                arrayList6.add(i13, i19);
                                                arrayList5.remove(oVar4);
                                                i13++;
                                                oVar = oVar;
                                            }
                                        }
                                        size = i17 - 1;
                                        i11 = i18;
                                    }
                                    i9 = i11;
                                    if (z9) {
                                        arrayList6.remove(i13);
                                        i13--;
                                        i10 = 1;
                                        i13 += i10;
                                        z7 = z6;
                                        i11 = i9;
                                        i12 = 1;
                                    } else {
                                        i10 = 1;
                                        i14.f6075a = 1;
                                        arrayList5.add(oVar3);
                                        i13 += i10;
                                        z7 = z6;
                                        i11 = i9;
                                        i12 = 1;
                                    }
                                }
                            } else {
                                z6 = z7;
                            }
                            i9 = i11;
                            i10 = 1;
                            arrayList5.add(i14.f6076b);
                            i13 += i10;
                            z7 = z6;
                            i11 = i9;
                            i12 = 1;
                        } else {
                            z5 = z7;
                            i8 = i11;
                        }
                    }
                } else {
                    z5 = z7;
                    i8 = i11;
                    int i20 = 1;
                    ArrayList arrayList7 = this.f6005E;
                    ArrayList arrayList8 = c0184a.f6094a;
                    int size2 = arrayList8.size() - 1;
                    while (size2 >= 0) {
                        I i21 = (I) arrayList8.get(size2);
                        int i22 = i21.f6075a;
                        if (i22 != i20) {
                            if (i22 != 3) {
                                switch (i22) {
                                    case 8:
                                        oVar = null;
                                        break;
                                    case 9:
                                        oVar = i21.f6076b;
                                        break;
                                    case 10:
                                        i21.f6080h = i21.g;
                                        break;
                                }
                                size2--;
                                i20 = 1;
                            }
                            arrayList7.add(i21.f6076b);
                            size2--;
                            i20 = 1;
                        }
                        arrayList7.remove(i21.f6076b);
                        size2--;
                        i20 = 1;
                    }
                }
                if (!z8 && !c0184a.g) {
                    z8 = false;
                } else {
                    z8 = true;
                }
                i11 = i8 + 1;
                z7 = z5;
            } else {
                boolean z10 = z7;
                this.f6005E.clear();
                if (!z10 && this.f6018m >= 1) {
                    for (int i23 = i6; i23 < i7; i23++) {
                        ArrayList arrayList9 = ((C0184a) arrayList.get(i23)).f6094a;
                        int size3 = arrayList9.size();
                        int i24 = 0;
                        while (i24 < size3) {
                            Object obj = arrayList9.get(i24);
                            i24++;
                            o oVar5 = ((I) obj).f6076b;
                            if (oVar5 != null && oVar5.f6172C != null) {
                                eVar.A(f(oVar5));
                            }
                        }
                    }
                }
                for (int i25 = i6; i25 < i7; i25++) {
                    C0184a c0184a2 = (C0184a) arrayList.get(i25);
                    if (((Boolean) arrayList2.get(i25)).booleanValue()) {
                        c0184a2.c(-1);
                        ArrayList arrayList10 = c0184a2.f6094a;
                        for (int size4 = arrayList10.size() - 1; size4 >= 0; size4--) {
                            I i26 = (I) arrayList10.get(size4);
                            o oVar6 = i26.f6076b;
                            if (oVar6 != null) {
                                if (oVar6.f6188S != null) {
                                    oVar6.j().f6160a = true;
                                }
                                int i27 = c0184a2.f6098f;
                                int i28 = 8194;
                                if (i27 != 4097) {
                                    if (i27 != 4099) {
                                        if (i27 != 8194) {
                                            i28 = 0;
                                        } else {
                                            i28 = 4097;
                                        }
                                    } else {
                                        i28 = 4099;
                                    }
                                }
                                if (oVar6.f6188S != null || i28 != 0) {
                                    oVar6.j();
                                    oVar6.f6188S.f6164f = i28;
                                }
                                oVar6.j();
                                oVar6.f6188S.getClass();
                            }
                            int i29 = i26.f6075a;
                            B b2 = c0184a2.f6107p;
                            switch (i29) {
                                case 1:
                                    oVar6.Q(i26.f6077c, i26.f6078d, i26.e, i26.f6079f);
                                    b2.N(oVar6, true);
                                    b2.I(oVar6);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + i26.f6075a);
                                case 3:
                                    oVar6.Q(i26.f6077c, i26.f6078d, i26.e, i26.f6079f);
                                    b2.a(oVar6);
                                    break;
                                case 4:
                                    oVar6.Q(i26.f6077c, i26.f6078d, i26.e, i26.f6079f);
                                    b2.getClass();
                                    if (A(2)) {
                                        Objects.toString(oVar6);
                                    }
                                    if (oVar6.f6179J) {
                                        oVar6.f6179J = false;
                                        oVar6.f6189T = !oVar6.f6189T;
                                        break;
                                    } else {
                                        break;
                                    }
                                case 5:
                                    oVar6.Q(i26.f6077c, i26.f6078d, i26.e, i26.f6079f);
                                    b2.N(oVar6, true);
                                    if (A(2)) {
                                        Objects.toString(oVar6);
                                    }
                                    if (oVar6.f6179J) {
                                        break;
                                    } else {
                                        oVar6.f6179J = true;
                                        oVar6.f6189T = !oVar6.f6189T;
                                        b2.Q(oVar6);
                                        break;
                                    }
                                case 6:
                                    oVar6.Q(i26.f6077c, i26.f6078d, i26.e, i26.f6079f);
                                    b2.c(oVar6);
                                    break;
                                case 7:
                                    oVar6.Q(i26.f6077c, i26.f6078d, i26.e, i26.f6079f);
                                    b2.N(oVar6, true);
                                    b2.g(oVar6);
                                    break;
                                case 8:
                                    b2.P(null);
                                    break;
                                case 9:
                                    b2.P(oVar6);
                                    break;
                                case 10:
                                    b2.O(oVar6, i26.g);
                                    break;
                            }
                        }
                    } else {
                        c0184a2.c(1);
                        ArrayList arrayList11 = c0184a2.f6094a;
                        int size5 = arrayList11.size();
                        for (int i30 = 0; i30 < size5; i30++) {
                            I i31 = (I) arrayList11.get(i30);
                            o oVar7 = i31.f6076b;
                            if (oVar7 != null) {
                                if (oVar7.f6188S != null) {
                                    oVar7.j().f6160a = false;
                                }
                                int i32 = c0184a2.f6098f;
                                if (oVar7.f6188S != null || i32 != 0) {
                                    oVar7.j();
                                    oVar7.f6188S.f6164f = i32;
                                }
                                oVar7.j();
                                oVar7.f6188S.getClass();
                            }
                            int i33 = i31.f6075a;
                            B b6 = c0184a2.f6107p;
                            switch (i33) {
                                case 1:
                                    oVar7.Q(i31.f6077c, i31.f6078d, i31.e, i31.f6079f);
                                    b6.N(oVar7, false);
                                    b6.a(oVar7);
                                    break;
                                case 2:
                                default:
                                    throw new IllegalArgumentException("Unknown cmd: " + i31.f6075a);
                                case 3:
                                    oVar7.Q(i31.f6077c, i31.f6078d, i31.e, i31.f6079f);
                                    b6.I(oVar7);
                                    break;
                                case 4:
                                    oVar7.Q(i31.f6077c, i31.f6078d, i31.e, i31.f6079f);
                                    b6.getClass();
                                    if (A(2)) {
                                        Objects.toString(oVar7);
                                    }
                                    if (oVar7.f6179J) {
                                        break;
                                    } else {
                                        oVar7.f6179J = true;
                                        oVar7.f6189T = true ^ oVar7.f6189T;
                                        b6.Q(oVar7);
                                        break;
                                    }
                                case 5:
                                    oVar7.Q(i31.f6077c, i31.f6078d, i31.e, i31.f6079f);
                                    b6.N(oVar7, false);
                                    if (A(2)) {
                                        Objects.toString(oVar7);
                                    }
                                    if (oVar7.f6179J) {
                                        oVar7.f6179J = false;
                                        oVar7.f6189T = !oVar7.f6189T;
                                        break;
                                    } else {
                                        break;
                                    }
                                case 6:
                                    oVar7.Q(i31.f6077c, i31.f6078d, i31.e, i31.f6079f);
                                    b6.g(oVar7);
                                    break;
                                case 7:
                                    oVar7.Q(i31.f6077c, i31.f6078d, i31.e, i31.f6079f);
                                    b6.N(oVar7, false);
                                    b6.c(oVar7);
                                    break;
                                case 8:
                                    b6.P(oVar7);
                                    break;
                                case 9:
                                    b6.P(null);
                                    break;
                                case 10:
                                    b6.O(oVar7, i31.f6080h);
                                    break;
                            }
                        }
                    }
                }
                boolean booleanValue = ((Boolean) arrayList2.get(i7 - 1)).booleanValue();
                for (int i34 = i6; i34 < i7; i34++) {
                    C0184a c0184a3 = (C0184a) arrayList.get(i34);
                    if (booleanValue) {
                        for (int size6 = c0184a3.f6094a.size() - 1; size6 >= 0; size6--) {
                            o oVar8 = ((I) c0184a3.f6094a.get(size6)).f6076b;
                            if (oVar8 != null) {
                                f(oVar8).k();
                            }
                        }
                    } else {
                        ArrayList arrayList12 = c0184a3.f6094a;
                        int size7 = arrayList12.size();
                        int i35 = 0;
                        while (i35 < size7) {
                            Object obj2 = arrayList12.get(i35);
                            i35++;
                            o oVar9 = ((I) obj2).f6076b;
                            if (oVar9 != null) {
                                f(oVar9).k();
                            }
                        }
                    }
                }
                E(this.f6018m, true);
                HashSet hashSet = new HashSet();
                for (int i36 = i6; i36 < i7; i36++) {
                    ArrayList arrayList13 = ((C0184a) arrayList.get(i36)).f6094a;
                    int size8 = arrayList13.size();
                    int i37 = 0;
                    while (i37 < size8) {
                        Object obj3 = arrayList13.get(i37);
                        i37++;
                        o oVar10 = ((I) obj3).f6076b;
                        if (oVar10 != null && (viewGroup = oVar10.f6184O) != null) {
                            hashSet.add(C0191h.f(viewGroup, z()));
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    C0191h c0191h = (C0191h) it.next();
                    c0191h.f6140d = booleanValue;
                    synchronized (c0191h.f6138b) {
                        try {
                            c0191h.g();
                            c0191h.e = false;
                            int size9 = c0191h.f6138b.size() - 1;
                            while (true) {
                                if (size9 >= 0) {
                                    M m5 = (M) c0191h.f6138b.get(size9);
                                    int c6 = AbstractC1854a.c(m5.f6090c.f6185P);
                                    if (m5.f6088a == 2 && c6 != 2) {
                                        m5.f6090c.getClass();
                                        c0191h.e = false;
                                    } else {
                                        size9--;
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    c0191h.c();
                }
                for (int i38 = i6; i38 < i7; i38++) {
                    C0184a c0184a4 = (C0184a) arrayList.get(i38);
                    if (((Boolean) arrayList2.get(i38)).booleanValue() && c0184a4.f6109r >= 0) {
                        c0184a4.f6109r = -1;
                    }
                    c0184a4.getClass();
                }
                return;
            }
        }
    }

    public final o v(int i6) {
        g2.e eVar = this.f6010c;
        ArrayList arrayList = (ArrayList) eVar.f21497l;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            o oVar = (o) arrayList.get(size);
            if (oVar != null && oVar.f6176G == i6) {
                return oVar;
            }
        }
        for (H h6 : ((HashMap) eVar.f21498m).values()) {
            if (h6 != null) {
                o oVar2 = h6.f6073c;
                if (oVar2.f6176G == i6) {
                    return oVar2;
                }
            }
        }
        return null;
    }

    public final o w(String str) {
        g2.e eVar = this.f6010c;
        if (str != null) {
            ArrayList arrayList = (ArrayList) eVar.f21497l;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                o oVar = (o) arrayList.get(size);
                if (oVar != null && str.equals(oVar.f6178I)) {
                    return oVar;
                }
            }
        }
        if (str != null) {
            for (H h6 : ((HashMap) eVar.f21498m).values()) {
                if (h6 != null) {
                    o oVar2 = h6.f6073c;
                    if (str.equals(oVar2.f6178I)) {
                        return oVar2;
                    }
                }
            }
            return null;
        }
        eVar.getClass();
        return null;
    }

    public final ViewGroup x(o oVar) {
        ViewGroup viewGroup = oVar.f6184O;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (oVar.f6177H > 0 && this.f6020o.d()) {
            View c6 = this.f6020o.c(oVar.f6177H);
            if (c6 instanceof ViewGroup) {
                return (ViewGroup) c6;
            }
            return null;
        }
        return null;
    }

    public final v y() {
        o oVar = this.f6021p;
        if (oVar != null) {
            return oVar.f6172C.y();
        }
        return this.f6023r;
    }

    public final T1.j z() {
        o oVar = this.f6021p;
        if (oVar != null) {
            return oVar.f6172C.z();
        }
        return this.f6024s;
    }
}
