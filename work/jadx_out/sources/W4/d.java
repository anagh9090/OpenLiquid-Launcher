package W4;

import A1.r;
import T4.A;
import T4.C0120a;
import T4.C0131l;
import T4.K;
import android.content.Context;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.J;
import com.google.android.gms.internal.ads.At;
import com.google.android.gms.internal.ads.C0264Cd;
import com.google.android.gms.internal.ads.C0266Cf;
import com.google.android.gms.internal.ads.C0354Qe;
import com.google.android.gms.internal.ads.C0699gj;
import com.google.android.gms.internal.ads.C1076p9;
import com.google.android.gms.internal.ads.C1539zq;
import com.google.android.gms.internal.ads.Cq;
import com.google.android.gms.internal.ads.InterfaceC0786ij;
import com.google.android.gms.internal.ads.Iq;
import com.google.android.gms.internal.ads.Lh;
import com.google.android.gms.internal.ads.Vm;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class d implements InterfaceC0786ij {

    /* renamed from: k, reason: collision with root package name */
    public boolean f3950k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f3951l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f3952m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f3953n;

    /* renamed from: o, reason: collision with root package name */
    public final Object f3954o;

    /* renamed from: p, reason: collision with root package name */
    public Object f3955p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f3956q;

    /* renamed from: r, reason: collision with root package name */
    public Object f3957r;

    /* renamed from: s, reason: collision with root package name */
    public Object f3958s;

    public d(Context context, E1.a aVar, C0264Cd c0264Cd, C1539zq c1539zq, C0354Qe c0354Qe, Iq iq, boolean z5, C1076p9 c1076p9, Vm vm) {
        this.f3951l = context;
        this.f3952m = aVar;
        this.f3953n = c0264Cd;
        this.f3954o = c1539zq;
        this.f3955p = c0354Qe;
        this.f3956q = iq;
        this.f3957r = c1076p9;
        this.f3950k = z5;
        this.f3958s = vm;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0786ij
    public void a(boolean z5, Context context, Lh lh) {
        boolean z6;
        float f6;
        Vm vm;
        C0266Cf c0266Cf = (C0266Cf) At.c0((C0264Cd) this.f3953n);
        ((C0354Qe) this.f3955p).o0(true);
        C1076p9 c1076p9 = (C1076p9) this.f3957r;
        boolean z7 = this.f3950k;
        boolean z8 = false;
        if (z7) {
            z6 = c1076p9.c(false);
        } else {
            z6 = false;
        }
        J j6 = r.f67A.f70c;
        boolean g = J.g((Context) this.f3951l);
        if (z7) {
            synchronized (c1076p9) {
                z8 = c1076p9.f13517b;
            }
        }
        if (z7) {
            f6 = c1076p9.a();
        } else {
            f6 = 0.0f;
        }
        C1539zq c1539zq = (C1539zq) this.f3954o;
        A1.i iVar = new A1.i(z6, g, z8, f6, z5, c1539zq.f15931O, false);
        if (lh != null) {
            lh.c();
        }
        C0699gj c0699gj = (C0699gj) c0266Cf.f7485K.e();
        int i6 = c1539zq.f15933Q;
        Cq cq = c1539zq.f15976s;
        String str = cq.f7560b;
        if (c1539zq.f15957i0) {
            vm = (Vm) this.f3958s;
        } else {
            vm = null;
        }
        Vm vm2 = vm;
        P2.e.l(context, new AdOverlayInfoParcel(c0699gj, (C0354Qe) this.f3955p, i6, (E1.a) this.f3952m, c1539zq.f15918B, iVar, str, cq.f7559a, ((Iq) this.f3956q).f8778f, lh, vm2), true);
    }

    public e b(int i6, int i7, int i8, boolean z5) {
        boolean z6;
        e eVar;
        Socket socket;
        Socket socket2;
        e eVar2;
        K k5;
        boolean z7;
        boolean z8;
        ArrayList arrayList;
        e eVar3;
        S3.i iVar;
        synchronized (((f) this.f3953n)) {
            try {
                if (!((k) this.f3951l).d()) {
                    z6 = false;
                    this.f3950k = false;
                    k kVar = (k) this.f3951l;
                    eVar = kVar.f3994i;
                    socket = null;
                    if (eVar != null && eVar.f3966k) {
                        socket2 = kVar.g();
                    } else {
                        socket2 = null;
                    }
                    k kVar2 = (k) this.f3951l;
                    eVar2 = kVar2.f3994i;
                    if (eVar2 != null) {
                        eVar = null;
                    } else {
                        eVar2 = null;
                    }
                    if (eVar2 == null) {
                        if (((f) this.f3953n).d((C0120a) this.f3952m, kVar2, null, false)) {
                            eVar2 = ((k) this.f3951l).f3994i;
                            k5 = null;
                            z7 = true;
                        } else {
                            k5 = (K) this.f3958s;
                            if (k5 != null) {
                                this.f3958s = null;
                            } else if (e()) {
                                k5 = ((k) this.f3951l).f3994i.f3960c;
                            }
                            z7 = false;
                        }
                    }
                    k5 = null;
                    z7 = false;
                } else {
                    throw new IOException("Canceled");
                }
            } finally {
            }
        }
        U4.b.d(socket2);
        if (eVar != null) {
            ((C0131l) this.f3954o).getClass();
        }
        if (z7) {
            ((C0131l) this.f3954o).getClass();
        }
        if (eVar2 != null) {
            return eVar2;
        }
        if (k5 == null && ((iVar = (S3.i) this.f3955p) == null || iVar.f3108b >= iVar.f3107a.size())) {
            this.f3955p = ((h) this.f3956q).a();
            z8 = true;
        } else {
            z8 = false;
        }
        synchronized (((f) this.f3953n)) {
            try {
                if (!((k) this.f3951l).d()) {
                    if (z8) {
                        S3.i iVar2 = (S3.i) this.f3955p;
                        iVar2.getClass();
                        arrayList = new ArrayList(iVar2.f3107a);
                        if (((f) this.f3953n).d((C0120a) this.f3952m, (k) this.f3951l, arrayList, false)) {
                            eVar2 = ((k) this.f3951l).f3994i;
                            z7 = true;
                        }
                    } else {
                        arrayList = null;
                    }
                    if (!z7) {
                        if (k5 == null) {
                            S3.i iVar3 = (S3.i) this.f3955p;
                            if (iVar3.f3108b < iVar3.f3107a.size()) {
                                z6 = true;
                            }
                            if (z6) {
                                int i9 = iVar3.f3108b;
                                iVar3.f3108b = i9 + 1;
                                k5 = (K) iVar3.f3107a.get(i9);
                            } else {
                                throw new NoSuchElementException();
                            }
                        }
                        eVar2 = new e((f) this.f3953n, k5);
                        this.f3957r = eVar2;
                    }
                    eVar3 = eVar2;
                } else {
                    throw new IOException("Canceled");
                }
            } finally {
            }
        }
        if (z7) {
            ((C0131l) this.f3954o).getClass();
            return eVar3;
        }
        eVar3.c(i6, i7, i8, z5, (C0131l) this.f3954o);
        ((f) this.f3953n).e.s(eVar3.f3960c);
        synchronized (((f) this.f3953n)) {
            try {
                this.f3957r = null;
                if (((f) this.f3953n).d((C0120a) this.f3952m, (k) this.f3951l, arrayList, true)) {
                    eVar3.f3966k = true;
                    socket = eVar3.e;
                    eVar3 = ((k) this.f3951l).f3994i;
                    this.f3958s = k5;
                } else {
                    f fVar = (f) this.f3953n;
                    if (!fVar.f3977f) {
                        fVar.f3977f = true;
                        f.g.execute(fVar.f3975c);
                    }
                    fVar.f3976d.add(eVar3);
                    k kVar3 = (k) this.f3951l;
                    if (kVar3.f3994i == null) {
                        kVar3.f3994i = eVar3;
                        eVar3.f3971p.add(new j(kVar3, kVar3.f3992f));
                    } else {
                        throw new IllegalStateException();
                    }
                }
            } finally {
            }
        }
        U4.b.d(socket);
        ((C0131l) this.f3954o).getClass();
        return eVar3;
    }

    public e c(int i6, int i7, int i8, boolean z5, boolean z6) {
        boolean z7;
        while (true) {
            e b2 = b(i6, i7, i8, z5);
            synchronized (((f) this.f3953n)) {
                try {
                    if (b2.f3968m == 0) {
                        if (b2.f3963h != null) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (!z7) {
                            return b2;
                        }
                    }
                    if (!b2.g(z6)) {
                        b2.i();
                    } else {
                        return b2;
                    }
                } finally {
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
    
        if (r1 == false) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0058 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean d() {
        boolean z5;
        boolean z6;
        synchronized (((f) this.f3953n)) {
            try {
                boolean z7 = true;
                if (((K) this.f3958s) != null) {
                    return true;
                }
                if (e()) {
                    this.f3958s = ((k) this.f3951l).f3994i.f3960c;
                    return true;
                }
                S3.i iVar = (S3.i) this.f3955p;
                if (iVar != null) {
                    if (iVar.f3108b < iVar.f3107a.size()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                }
                h hVar = (h) this.f3956q;
                if (hVar.f3980a >= ((List) hVar.e).size() && ((ArrayList) hVar.g).isEmpty()) {
                    z5 = false;
                    if (z5) {
                        z7 = false;
                    }
                    return z7;
                }
                z5 = true;
                if (z5) {
                }
                return z7;
            } finally {
            }
        }
    }

    public boolean e() {
        e eVar = ((k) this.f3951l).f3994i;
        if (eVar != null && eVar.f3967l == 0 && U4.b.o(eVar.f3960c.f3359a.f3369a, ((C0120a) this.f3952m).f3369a)) {
            return true;
        }
        return false;
    }

    public void f() {
        synchronized (((f) this.f3953n)) {
            this.f3950k = true;
        }
    }

    public d() {
        this.f3951l = new HashMap();
        this.f3952m = new HashMap();
        this.f3953n = new HashMap();
        this.f3954o = new HashSet();
        this.f3955p = new HashSet();
        this.f3956q = new HashSet();
        this.f3957r = new HashMap();
        this.f3958s = new WeakHashMap();
    }

    public d(k kVar, f fVar, C0120a c0120a, A a6, C0131l c0131l) {
        this.f3951l = kVar;
        this.f3953n = fVar;
        this.f3952m = c0120a;
        this.f3954o = c0131l;
        this.f3956q = new h(c0120a, fVar.e, a6, c0131l);
    }
}
