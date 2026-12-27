package com.google.android.gms.internal.ads;

import W1.InterfaceC0137b;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.SparseArray;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class Qq implements H, U1, InterfaceC0632f3, InterfaceC0137b, G1.h, G1.j, G1.l, Qv, InterfaceC1531zi, InterfaceC0402Ye, InterfaceC0837jr, InterfaceC0880kq {

    /* renamed from: o, reason: collision with root package name */
    public static Qq f9896o;

    /* renamed from: p, reason: collision with root package name */
    public static final C1114q3 f9897p;

    /* renamed from: q, reason: collision with root package name */
    public static final C1114q3 f9898q;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f9899k;

    /* renamed from: l, reason: collision with root package name */
    public Object f9900l;

    /* renamed from: m, reason: collision with root package name */
    public Object f9901m;

    /* renamed from: n, reason: collision with root package name */
    public Object f9902n;

    static {
        long j6 = -9223372036854775807L;
        f9897p = new C1114q3(2, j6);
        f9898q = new C1114q3(3, j6);
    }

    public /* synthetic */ Qq(int i6, Object obj, Object obj2) {
        this.f9899k = i6;
        this.f9900l = obj;
        this.f9901m = obj2;
    }

    public static Qq A(Context context) {
        synchronized (Qq.class) {
            try {
                Qq qq = f9896o;
                if (qq != null) {
                    return qq;
                }
                Context applicationContext = context.getApplicationContext();
                long longValue = ((Long) W7.f10778b.t()).longValue();
                B1.X x2 = null;
                if (longValue > 0 && longValue <= 242402501) {
                    try {
                        x2 = B1.W.asInterface((IBinder) applicationContext.getClassLoader().loadClass("com.google.android.gms.ads.internal.client.LiteSdkInfo").getConstructor(Context.class).newInstance(applicationContext));
                    } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
                        E1.k.f();
                    }
                }
                Qq qq2 = new Qq(applicationContext, x2);
                f9896o = qq2;
                return qq2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void B(B1.V0 v02, int i6) {
        this.f9902n = null;
        Go go = new Go(i6);
        Yi yi = new Yi(16, this);
        ((C0679g6) this.f9900l).h(v02, (String) this.f9901m, go, yi);
    }

    public synchronized void C(InterfaceC0489br interfaceC0489br, C0445ar c0445ar) {
        try {
            Vq vq = (Vq) ((ConcurrentHashMap) this.f9900l).get(interfaceC0489br);
            A1.r.f67A.f75j.getClass();
            c0445ar.f11365d = System.currentTimeMillis();
            if (vq == null) {
                Zq zq = (Zq) this.f9901m;
                Vq vq2 = new Vq(zq.f11250o, zq.f11251p * 1000);
                if (((ConcurrentHashMap) this.f9900l).size() == ((Zq) this.f9901m).f11249n) {
                    int i6 = ((Zq) this.f9901m).f11255t;
                    int i7 = i6 - 1;
                    InterfaceC0489br interfaceC0489br2 = null;
                    if (i6 != 0) {
                        long j6 = Long.MAX_VALUE;
                        if (i7 != 0) {
                            if (i7 != 1) {
                                if (i7 == 2) {
                                    int i8 = Integer.MAX_VALUE;
                                    for (Map.Entry entry : ((ConcurrentHashMap) this.f9900l).entrySet()) {
                                        if (((Vq) entry.getValue()).f10737d.f12555d < i8) {
                                            i8 = ((Vq) entry.getValue()).f10737d.f12555d;
                                            interfaceC0489br2 = (InterfaceC0489br) entry.getKey();
                                        }
                                    }
                                    if (interfaceC0489br2 != null) {
                                        ((ConcurrentHashMap) this.f9900l).remove(interfaceC0489br2);
                                    }
                                }
                            } else {
                                for (Map.Entry entry2 : ((ConcurrentHashMap) this.f9900l).entrySet()) {
                                    if (((Vq) entry2.getValue()).f10737d.f12554c < j6) {
                                        j6 = ((Vq) entry2.getValue()).f10737d.f12554c;
                                        interfaceC0489br2 = (InterfaceC0489br) entry2.getKey();
                                    }
                                }
                                if (interfaceC0489br2 != null) {
                                    ((ConcurrentHashMap) this.f9900l).remove(interfaceC0489br2);
                                }
                            }
                        } else {
                            for (Map.Entry entry3 : ((ConcurrentHashMap) this.f9900l).entrySet()) {
                                if (((Vq) entry3.getValue()).f10737d.f12552a < j6) {
                                    j6 = ((Vq) entry3.getValue()).f10737d.f12552a;
                                    interfaceC0489br2 = (InterfaceC0489br) entry3.getKey();
                                }
                            }
                            if (interfaceC0489br2 != null) {
                                ((ConcurrentHashMap) this.f9900l).remove(interfaceC0489br2);
                            }
                        }
                        Xq xq = (Xq) this.f9902n;
                        xq.f10969c++;
                        xq.f10967a.f10869l = true;
                    } else {
                        throw null;
                    }
                }
                ((ConcurrentHashMap) this.f9900l).put(interfaceC0489br, vq2);
                Xq xq2 = (Xq) this.f9902n;
                xq2.f10968b++;
                xq2.f10967a.f10868k = true;
                vq = vq2;
            }
            C0794ir c0794ir = vq.f10737d;
            c0794ir.getClass();
            A1.r.f67A.f75j.getClass();
            c0794ir.f12554c = System.currentTimeMillis();
            c0794ir.f12555d++;
            vq.a();
            LinkedList linkedList = vq.f10734a;
            if (linkedList.size() != vq.f10735b) {
                linkedList.add(c0445ar);
            }
            Xq xq3 = (Xq) this.f9902n;
            xq3.f10971f++;
            Wq wq = xq3.f10967a;
            Wq clone = wq.clone();
            wq.f10868k = false;
            wq.f10869l = false;
            C0751hr c0751hr = vq.f10737d.f12553b;
            C0751hr clone2 = c0751hr.clone();
            c0751hr.f12406k = false;
            c0751hr.f12407l = 0;
            O6 x2 = T6.x();
            M6 z5 = N6.z();
            z5.e();
            N6.A((N6) z5.f8546l);
            R6 z6 = S6.z();
            boolean z7 = clone.f10868k;
            z6.e();
            S6.A((S6) z6.f8546l, z7);
            boolean z8 = clone.f10869l;
            z6.e();
            S6.x((S6) z6.f8546l, z8);
            int i9 = clone2.f12407l;
            z6.e();
            S6.y((S6) z6.f8546l, i9);
            z5.e();
            N6.y((N6) z5.f8546l, (S6) z6.b());
            x2.e();
            T6.y((T6) x2.f8546l, (N6) z5.b());
            c0445ar.f11362a.e().f12137f.U((T6) x2.b());
            G();
        } catch (Throwable th) {
            throw th;
        }
    }

    public C0532cr D() {
        Iq h6 = ((InterfaceC1442xh) this.f9901m).h();
        Zq zq = (Zq) ((Qq) this.f9900l).f9901m;
        C1042oc a6 = new C0998nc(zq.f11246k).a();
        return new C0532cr(h6.f8777d, h6.f8778f, a6.f13387j, zq.f11252q, h6.f8781j);
    }

    public synchronized boolean E() {
        boolean z5;
        Zg zg = (Zg) ((C0679g6) this.f9900l).f12243p;
        if (zg != null) {
            if (zg.f11212c) {
                z5 = true;
            }
        }
        z5 = false;
        return z5;
    }

    public synchronized boolean F(InterfaceC0489br interfaceC0489br) {
        Vq vq = (Vq) ((ConcurrentHashMap) this.f9900l).get(interfaceC0489br);
        if (vq == null) {
            return true;
        }
        Zq zq = (Zq) this.f9901m;
        vq.a();
        if (vq.f10734a.size() < zq.f11250o) {
            return true;
        }
        return false;
    }

    public void G() {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.H5)).booleanValue()) {
            StringBuilder sb = new StringBuilder();
            Zq zq = (Zq) this.f9901m;
            sb.append(zq.f11248m);
            sb.append(" PoolCollection");
            StringBuilder sb2 = new StringBuilder("\n\tPool does not exist: ");
            Xq xq = (Xq) this.f9902n;
            sb2.append(xq.f10970d);
            sb2.append("\n\tNew pools created: ");
            sb2.append(xq.f10968b);
            sb2.append("\n\tPools removed: ");
            sb2.append(xq.f10969c);
            sb2.append("\n\tEntries added: ");
            sb2.append(xq.f10971f);
            sb2.append("\n\tNo entries retrieved: ");
            sb2.append(xq.e);
            sb2.append("\n");
            sb.append(sb2.toString());
            int i6 = 0;
            for (Map.Entry entry : ((ConcurrentHashMap) this.f9900l).entrySet()) {
                i6++;
                sb.append(i6);
                sb.append(". ");
                sb.append(entry.getValue());
                sb.append("#");
                sb.append(((InterfaceC0489br) entry.getKey()).hashCode());
                sb.append("    ");
                int i7 = 0;
                while (true) {
                    Vq vq = (Vq) entry.getValue();
                    vq.a();
                    if (i7 >= vq.f10734a.size()) {
                        break;
                    }
                    sb.append("[O]");
                    i7++;
                }
                Vq vq2 = (Vq) entry.getValue();
                vq2.a();
                for (int size = vq2.f10734a.size(); size < zq.f11250o; size++) {
                    sb.append("[ ]");
                }
                sb.append("\n");
                Vq vq3 = (Vq) entry.getValue();
                StringBuilder sb3 = new StringBuilder("Created: ");
                C0794ir c0794ir = vq3.f10737d;
                sb3.append(c0794ir.f12552a);
                sb3.append(" Last accessed: ");
                sb3.append(c0794ir.f12554c);
                sb3.append(" Accesses: ");
                sb3.append(c0794ir.f12555d);
                sb3.append("\nEntries retrieved: Valid: ");
                sb3.append(c0794ir.e);
                sb3.append(" Stale: ");
                sb3.append(c0794ir.f12556f);
                sb.append(sb3.toString());
                sb.append("\n");
            }
            while (i6 < zq.f11249n) {
                i6++;
                sb.append(i6);
                sb.append(".\n");
            }
            E1.k.d(sb.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void H(InterfaceC0247Aa interfaceC0247Aa) {
        InterfaceC0247Aa adapterCreator;
        boolean booleanValue = ((Boolean) W7.f10777a.t()).booleanValue();
        AtomicReference atomicReference = (AtomicReference) this.f9902n;
        if (booleanValue) {
            B1.X x2 = (B1.X) this.f9901m;
            if (x2 != null) {
                try {
                    adapterCreator = x2.getAdapterCreator();
                } catch (RemoteException unused) {
                }
                if (adapterCreator == null) {
                    adapterCreator = interfaceC0247Aa;
                }
                while (!atomicReference.compareAndSet(null, adapterCreator)) {
                    if (atomicReference.get() != null && atomicReference.get() != null) {
                        return;
                    }
                }
                return;
            }
            adapterCreator = null;
            if (adapterCreator == null) {
            }
            while (!atomicReference.compareAndSet(null, adapterCreator)) {
            }
            return;
        }
        while (!atomicReference.compareAndSet(null, interfaceC0247Aa)) {
            if (atomicReference.get() != null && atomicReference.get() != null) {
                return;
            }
        }
    }

    @Override // W1.InterfaceC0137b
    public void Q() {
        synchronized (((com.bumptech.glide.manager.w) this.f9902n).f6886l) {
            try {
                try {
                    com.bumptech.glide.manager.w wVar = (com.bumptech.glide.manager.w) this.f9902n;
                    if (wVar.f6887m) {
                        return;
                    }
                    wVar.f6887m = true;
                    C0767i6 c0767i6 = (C0767i6) wVar.f6888n;
                    if (c0767i6 == null) {
                        return;
                    }
                    W2.a a6 = AbstractC0257Bd.f7309a.a(new F1.c(this, c0767i6, (C0809j6) this.f9900l, (C0897l6) this.f9901m, 5));
                    C0897l6 c0897l6 = (C0897l6) this.f9901m;
                    c0897l6.f7474k.a(new Rv(c0897l6, a6, 5, false), AbstractC0257Bd.f7313f);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0632f3
    public void a(C1055op c1055op, H h6, C0850k3 c0850k3) {
        this.f9901m = c1055op;
        c0850k3.b();
        c0850k3.c();
        InterfaceC0455b0 r5 = h6.r(c0850k3.f12752c, 5);
        this.f9902n = r5;
        r5.c((A0) this.f9900l);
    }

    @Override // com.google.android.gms.internal.ads.U1
    public int b() {
        return ((long[]) this.f9902n).length;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0632f3
    public void c(C0660fo c0660fo) {
        long d6;
        long j6;
        K.w((C1055op) this.f9901m);
        int i6 = AbstractC1230sp.f14158a;
        C1055op c1055op = (C1055op) this.f9901m;
        synchronized (c1055op) {
            try {
                long j7 = c1055op.f13441c;
                if (j7 != -9223372036854775807L) {
                    d6 = j7 + c1055op.f13440b;
                } else {
                    d6 = c1055op.d();
                }
                j6 = d6;
            } finally {
            }
        }
        long e = ((C1055op) this.f9901m).e();
        if (j6 != -9223372036854775807L && e != -9223372036854775807L) {
            A0 a02 = (A0) this.f9900l;
            if (e != a02.f7134q) {
                S s4 = new S(a02);
                s4.f10056p = e;
                A0 a03 = new A0(s4);
                this.f9900l = a03;
                ((InterfaceC0455b0) this.f9902n).c(a03);
            }
            int n2 = c0660fo.n();
            ((InterfaceC0455b0) this.f9902n).f(n2, c0660fo);
            ((InterfaceC0455b0) this.f9902n).e(j6, 1, n2, 0, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.U1
    public ArrayList d(long j6) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i6 = 0;
        while (true) {
            List list = (List) this.f9900l;
            if (i6 >= list.size()) {
                break;
            }
            int i7 = i6 + i6;
            long[] jArr = (long[]) this.f9901m;
            if (jArr[i7] <= j6 && j6 < jArr[i7 + 1]) {
                A2 a22 = (A2) list.get(i6);
                C0916li c0916li = a22.f7148a;
                if (c0916li.e == -3.4028235E38f) {
                    arrayList2.add(a22);
                } else {
                    arrayList.add(c0916li);
                }
            }
            i6++;
        }
        Collections.sort(arrayList2, new B2(1));
        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
            C0916li c0916li2 = ((A2) arrayList2.get(i8)).f7148a;
            arrayList.add(new C0916li(c0916li2.f12990a, c0916li2.f12991b, c0916li2.f12992c, c0916li2.f12993d, (-1) - i8, 1, c0916li2.g, c0916li2.f12995h, c0916li2.f12996i, c0916li2.f12999l, c0916li2.f13000m, c0916li2.f12997j, c0916li2.f12998k, c0916li2.f13001n, c0916li2.f13002o));
        }
        return arrayList;
    }

    public void e() {
        W1.w.b("#008 Must be called on the main UI thread.");
        E1.k.d("Adapter called onAdFailedToLoad with error 0.");
        try {
            ((InterfaceC0282Fa) this.f9900l).y(0);
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }

    public void f(D1.g gVar) {
        W1.w.b("#008 Must be called on the main UI thread.");
        E1.k.d("Adapter called onAdFailedToLoad with error. ErrorCode: " + gVar.f861b + ". ErrorMessage: " + ((String) gVar.f862c) + ". ErrorDomain: " + ((String) gVar.f863d));
        try {
            ((InterfaceC0282Fa) this.f9900l).n2(gVar.d());
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0880kq
    public /* bridge */ /* synthetic */ W2.a g(C0339Ob c0339Ob, Yi yi) {
        return s(c0339Ob, yi, null);
    }

    public void h(D1.g gVar) {
        W1.w.b("#008 Must be called on the main UI thread.");
        E1.k.d("Adapter called onAdFailedToLoad with error. ErrorCode: " + gVar.f861b + ". ErrorMessage: " + ((String) gVar.f862c) + ". ErrorDomain: " + ((String) gVar.f863d));
        try {
            ((InterfaceC0282Fa) this.f9900l).n2(gVar.d());
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }

    public void i(D1.g gVar) {
        W1.w.b("#008 Must be called on the main UI thread.");
        E1.k.d("Adapter called onAdFailedToLoad with error. ErrorCode: " + gVar.f861b + ". ErrorMessage: " + ((String) gVar.f862c) + ". ErrorDomain: " + ((String) gVar.f863d));
        try {
            ((InterfaceC0282Fa) this.f9900l).n2(gVar.d());
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0880kq
    public /* bridge */ /* synthetic */ Object j() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0837jr
    public Object k(Object obj) {
        Qm qm = (Qm) this.f9900l;
        qm.getClass();
        qm.f9884l.execute(new RunnableC1022o((SQLiteDatabase) obj, (String) this.f9902n, (E1.m) this.f9901m, 5));
        return null;
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo6l(Object obj) {
        ((C0521cg) this.f9902n).e.a(new RunnableC0478bg((Nr) this.f9900l, (String) obj, 0));
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [com.google.android.gms.internal.ads.Bv, W2.a, com.google.android.gms.internal.ads.Kv] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.google.android.gms.internal.ads.Bv, W2.a, com.google.android.gms.internal.ads.Kv] */
    public C0679g6 m(Callable callable) {
        C1104pu c1104pu = AbstractC1191ru.f14031l;
        List list = (List) this.f9901m;
        list.getClass();
        AbstractC1191ru m5 = AbstractC1191ru.m(list);
        CallableC1118q7 callableC1118q7 = new CallableC1118q7(7);
        C0250Ad c0250Ad = AbstractC0257Bd.f7313f;
        ?? bv = new Bv(m5, true, false);
        bv.f9115z = new Jv(bv, callableC1118q7, c0250Ad);
        bv.v();
        C0250Ad c0250Ad2 = ((C1188rr) this.f9902n).f14023a;
        ?? bv2 = new Bv(m5, true, false);
        bv2.f9115z = new Jv(bv2, callable, c0250Ad2);
        bv2.v();
        return new C0679g6((C1188rr) this.f9902n, (EnumC1057or) this.f9900l, null, bv, (List) this.f9901m, bv2);
    }

    public synchronized String n() {
        String str;
        str = null;
        try {
            Bh bh = (Bh) this.f9902n;
            if (bh != null) {
                str = bh.f7342k;
            }
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
            return null;
        }
        return str;
    }

    public ArrayList o() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) this.f9901m;
        int size = arrayList2.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList2.get(i6);
            i6++;
            String str = (String) B1.r.f441d.f444c.a((C1161r7) obj);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        L.P(arrayList3, O3.m("gad:dynamite_module:experiment_id", ""));
        L.P(arrayList3, S7.f10091a);
        L.P(arrayList3, S7.f10092b);
        L.P(arrayList3, S7.f10093c);
        L.P(arrayList3, S7.f10094d);
        L.P(arrayList3, S7.e);
        L.P(arrayList3, S7.f10109u);
        L.P(arrayList3, S7.f10095f);
        L.P(arrayList3, S7.f10101m);
        L.P(arrayList3, S7.f10102n);
        L.P(arrayList3, S7.f10103o);
        L.P(arrayList3, S7.f10104p);
        L.P(arrayList3, S7.f10105q);
        L.P(arrayList3, S7.f10106r);
        L.P(arrayList3, S7.f10107s);
        L.P(arrayList3, S7.f10108t);
        L.P(arrayList3, S7.g);
        L.P(arrayList3, S7.f10096h);
        L.P(arrayList3, S7.f10097i);
        L.P(arrayList3, S7.f10098j);
        L.P(arrayList3, S7.f10099k);
        L.P(arrayList3, S7.f10100l);
        arrayList.addAll(arrayList3);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void p(Bq bq, C1539zq c1539zq, int i6, C0790in c0790in, long j6) {
        String str;
        C1049oj a6 = ((C0875kl) this.f9902n).a();
        a6.p("gqi", bq.f7398b);
        a6.p("aai", c1539zq.f15984w);
        a6.p("request_id", c1539zq.f15967n0);
        a6.p("ad_format", C1539zq.a(c1539zq.f15945b));
        a6.p("action", "adapter_status");
        a6.p("adapter_l", String.valueOf(j6));
        a6.p("sc", Integer.toString(i6));
        Vk vk = null;
        if (c0790in != null) {
            a6.p("arec", Integer.toString(c0790in.f12539l.f289k));
            String message = c0790in.getMessage();
            Pattern pattern = ((Nq) this.f9900l).f9502a;
            if (pattern != null && message != null) {
                Matcher matcher = pattern.matcher(message);
                if (matcher.find()) {
                    str = matcher.group();
                    if (str != null) {
                        a6.p("areec", str);
                    }
                }
            }
            str = null;
            if (str != null) {
            }
        }
        Iterator it = c1539zq.f15978t.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Vk a7 = ((Wk) this.f9901m).a((String) it.next());
            if (a7 != null) {
                vk = a7;
                break;
            }
        }
        if (vk != null) {
            a6.p("ancn", vk.f10697a);
            C0909lb c0909lb = vk.f10698b;
            if (c0909lb != null) {
                a6.p("adapter_v", c0909lb.toString());
            }
            C0909lb c0909lb2 = vk.f10699c;
            if (c0909lb2 != null) {
                a6.p("adapter_sv", c0909lb2.toString());
            }
        }
        a6.q();
    }

    @Override // com.google.android.gms.internal.ads.H
    public void q() {
        ((H) this.f9900l).q();
    }

    @Override // com.google.android.gms.internal.ads.H
    public InterfaceC0455b0 r(int i6, int i7) {
        H h6 = (H) this.f9900l;
        if (i7 != 3) {
            return h6.r(i6, i7);
        }
        SparseArray sparseArray = (SparseArray) this.f9902n;
        C0457b2 c0457b2 = (C0457b2) sparseArray.get(i6);
        if (c0457b2 != null) {
            return c0457b2;
        }
        C0457b2 c0457b22 = new C0457b2(h6.r(i6, 3), (W1) this.f9901m);
        sparseArray.put(i6, c0457b22);
        return c0457b22;
    }

    public W2.a s(C0339Ob c0339Ob, Yi yi, InterfaceC1442xh interfaceC1442xh) {
        W2.a Q5;
        W2.a I5;
        Qq qq = (Qq) this.f9900l;
        Wv wv = (Wv) this.f9901m;
        Qq qq2 = new Qq(qq, interfaceC1442xh, wv);
        C0750hq c0750hq = (C0750hq) qq2.f9902n;
        if (c0750hq == null) {
            if (!((Boolean) AbstractC0506c8.f11604a.t()).booleanValue()) {
                C0750hq c0750hq2 = new C0750hq(null, qq2.D());
                qq2.f9902n = c0750hq2;
                I5 = At.Q(c0750hq2);
            } else {
                C0653fh e = interfaceC1442xh.e();
                EnumC1057or enumC1057or = EnumC1057or.f13451G;
                C0925lr a6 = e.f12135c.b(e.f12139i.c(), enumC1057or).o(new C1215sa(3, e, (Zq) qq.f9901m)).a();
                a6.a(new Rv(0, a6, new C0922lo(20, e)), e.f12140j);
                I5 = At.I(At.X(Ov.r(a6), new C0706gq(qq2, 1), wv), C1008nm.class, new C0706gq(qq2, 0), wv);
            }
            Q5 = At.X(I5, new C1375w1(19), wv);
        } else {
            Q5 = At.Q(c0750hq);
        }
        return At.I(At.Z(Ov.r(Q5), new C1215sa(15, this, interfaceC1442xh), wv), Exception.class, new C1375w1(18), wv);
    }

    @Override // com.google.android.gms.internal.ads.H
    public void t(V v5) {
        ((H) this.f9900l).t(v5);
    }

    public Bq u() {
        return (Bq) ((Eq) this.f9900l).f7933b.f23488l;
    }

    @Override // com.google.android.gms.internal.ads.U1
    public long v(int i6) {
        boolean z5;
        boolean z6 = false;
        if (i6 >= 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        K.M(z5);
        long[] jArr = (long[]) this.f9902n;
        if (i6 < jArr.length) {
            z6 = true;
        }
        K.M(z6);
        return jArr[i6];
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        ((C0521cg) this.f9902n).e.a(new F1.c(this, th, (Nr) this.f9900l, (String) this.f9901m));
    }

    public synchronized String x() {
        String str;
        str = null;
        try {
            Bh bh = (Bh) this.f9902n;
            if (bh != null) {
                str = bh.f7342k;
            }
        } catch (RemoteException e) {
            E1.k.i("#007 Could not call remote method.", e);
            return null;
        }
        return str;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0402Ye
    public void y(String str, int i6, String str2, boolean z5) {
        switch (this.f9899k) {
            case 15:
                C1138qk c1138qk = (C1138qk) this.f9900l;
                c1138qk.getClass();
                boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14414A3)).booleanValue();
                C0897l6 c0897l6 = (C0897l6) this.f9902n;
                Iq iq = c1138qk.f13870a;
                InterfaceC0306Ie interfaceC0306Ie = (InterfaceC0306Ie) this.f9901m;
                if (booleanValue) {
                    if (z5) {
                        B1.S0 s02 = iq.f8774a;
                        if (s02 != null && interfaceC0306Ie.u() != null) {
                            interfaceC0306Ie.u().I3(s02);
                        }
                        c0897l6.d();
                        return;
                    }
                    c0897l6.c(new Xl(1, "Native Video WebView failed to load. Error code: " + i6 + ", Description: " + str + ", Failing URL: " + str2));
                    return;
                }
                B1.S0 s03 = iq.f8774a;
                if (s03 != null && interfaceC0306Ie.u() != null) {
                    interfaceC0306Ie.u().I3(s03);
                }
                c0897l6.d();
                return;
            default:
                C0897l6 c0897l62 = (C0897l6) this.f9902n;
                C1138qk c1138qk2 = (C1138qk) this.f9900l;
                if (z5) {
                    B1.S0 s04 = c1138qk2.f13870a.f8774a;
                    if (s04 != null) {
                        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = ((C0354Qe) this.f9901m).f9850k;
                        if (viewTreeObserverOnGlobalLayoutListenerC0366Se.u() != null) {
                            viewTreeObserverOnGlobalLayoutListenerC0366Se.u().I3(s04);
                        }
                    }
                    c0897l62.d();
                    return;
                }
                c1138qk2.getClass();
                c0897l62.c(new Xl(1, "Html video Web View failed to load. Error code: " + i6 + ", Description: " + str + ", Failing URL: " + str2));
                return;
        }
    }

    public ArrayList z() {
        ArrayList o5 = o();
        ArrayList arrayList = (ArrayList) this.f9902n;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            String str = (String) B1.r.f441d.f444c.a((C1161r7) obj);
            if (!TextUtils.isEmpty(str)) {
                o5.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        L.P(arrayList2, AbstractC0681g8.f12244a);
        o5.addAll(arrayList2);
        return o5;
    }

    public Qq(Context context, E1.a aVar, C1073p6 c1073p6, C1049oj c1049oj) {
        this.f9899k = 20;
        this.f9900l = context;
        this.f9902n = aVar;
        this.f9901m = c1073p6;
    }

    public Qq(InterfaceC0282Fa interfaceC0282Fa) {
        this.f9899k = 8;
        this.f9900l = interfaceC0282Fa;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1531zi, com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public void mo1k(Object obj) {
        ((Eh) obj).j((BinderC1130qc) this.f9900l, (String) this.f9901m, (String) this.f9902n);
    }

    public Qq(C0308Ja c0308Ja, C0302Ia c0302Ia, InterfaceC0326Ma interfaceC0326Ma) {
        this.f9899k = 13;
        this.f9901m = c0308Ja;
        this.f9902n = c0302Ia;
        this.f9900l = interfaceC0326Ma;
    }

    public Qq(Eq eq, C1539zq c1539zq, String str) {
        this.f9899k = 10;
        this.f9900l = eq;
        this.f9901m = c1539zq;
        this.f9902n = str == null ? "com.google.ads.mediation.admob.AdMobAdapter" : str;
    }

    public Qq(Qq qq, InterfaceC1442xh interfaceC1442xh, Wv wv) {
        this.f9899k = 26;
        this.f9900l = qq;
        this.f9901m = interfaceC1442xh;
    }

    public Qq(Qq qq, Wv wv) {
        this.f9899k = 25;
        this.f9902n = new Si(26, (byte) 0);
        this.f9900l = qq;
        this.f9901m = wv;
    }

    public /* synthetic */ Qq(Object obj, Object obj2, Object obj3, int i6) {
        this.f9899k = i6;
        this.f9900l = obj2;
        this.f9901m = obj3;
        this.f9902n = obj;
    }

    public /* synthetic */ Qq(Object obj, Object obj2, Object obj3, int i6, boolean z5) {
        this.f9899k = i6;
        this.f9900l = obj;
        this.f9901m = obj2;
        this.f9902n = obj3;
    }

    public Qq(int i6) {
        this.f9899k = i6;
        switch (i6) {
            case 6:
                this.f9900l = new ArrayList();
                this.f9901m = new ArrayList();
                this.f9902n = new ArrayList();
                return;
            case 29:
                this.f9901m = new ArrayDeque();
                this.f9902n = null;
                this.f9900l = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                return;
            default:
                int i7 = AbstractC1230sp.f14158a;
                this.f9900l = Executors.newSingleThreadExecutor(new ThreadFactoryC0518cd("ExoPlayer:Loader:ProgressiveMediaPeriod"));
                return;
        }
    }

    public Qq(Context context, B1.X x2) {
        this.f9899k = 0;
        this.f9902n = new AtomicReference();
        this.f9900l = context;
        this.f9901m = x2;
    }

    public Qq(H h6, W1 w1) {
        this.f9899k = 2;
        this.f9900l = h6;
        this.f9901m = w1;
        this.f9902n = new SparseArray();
    }

    public Qq(Kj kj, C0875kl c0875kl) {
        this.f9899k = 24;
        this.f9900l = kj;
        Ao ao = new Ao(c0875kl);
        this.f9901m = ao;
        this.f9902n = new Eo(ao, kj.e);
    }

    public Qq(Zq zq) {
        this.f9899k = 27;
        this.f9900l = new ConcurrentHashMap(zq.f11250o);
        this.f9901m = zq;
        this.f9902n = new Xq();
    }

    public Qq(String str) {
        this.f9899k = 4;
        S s4 = new S();
        s4.b(str);
        this.f9900l = new A0(s4);
    }

    public Qq(ArrayList arrayList) {
        this.f9899k = 3;
        this.f9900l = Collections.unmodifiableList(new ArrayList(arrayList));
        int size = arrayList.size();
        this.f9901m = new long[size + size];
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            A2 a22 = (A2) arrayList.get(i6);
            long[] jArr = (long[]) this.f9901m;
            int i7 = i6 + i6;
            jArr[i7] = a22.f7149b;
            jArr[i7 + 1] = a22.f7150c;
        }
        long[] jArr2 = (long[]) this.f9901m;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f9902n = copyOf;
        Arrays.sort(copyOf);
    }

    @Override // W1.InterfaceC0137b
    public void O(int i6) {
    }
}
