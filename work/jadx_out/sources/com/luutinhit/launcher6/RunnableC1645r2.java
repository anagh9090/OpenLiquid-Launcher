package com.luutinhit.launcher6;

import B1.C0031n;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.util.LongSparseArray;
import com.google.android.gms.internal.ads.C0846k;
import com.google.android.gms.internal.ads.RunnableC0868ke;
import com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* renamed from: com.luutinhit.launcher6.r2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1645r2 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public Context f19099k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f19100l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f19101m;

    /* renamed from: n, reason: collision with root package name */
    public int f19102n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ LauncherModel f19103o;

    public RunnableC1645r2(LauncherModel launcherModel, Context context, int i6) {
        this.f19103o = launcherModel;
        this.f19099k = context;
        this.f19102n = i6;
    }

    public static void e() {
        synchronized (LauncherModel.f17123E) {
            LauncherModel.f17125G.clear();
            LauncherModel.f17126H.clear();
            LauncherModel.f17127I.clear();
            LauncherModel.f17124F.clear();
            LauncherModel.f17128J.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [w3.Q, java.lang.Object, android.util.LongSparseArray] */
    /* JADX WARN: Type inference failed for: r14v1, types: [w3.Q, java.lang.Object, android.util.LongSparseArray] */
    public final void a(int i6) {
        boolean z5;
        long longValue;
        ArrayList arrayList;
        ArrayList arrayList2;
        w3.Q q5;
        SystemClock.uptimeMillis();
        InterfaceC1597l2 interfaceC1597l2 = (InterfaceC1597l2) this.f19103o.f17141u.get();
        if (interfaceC1597l2 == null) {
            return;
        }
        synchronized (LauncherModel.f17123E) {
            try {
                try {
                    ArrayList arrayList3 = LauncherModel.f17125G;
                    ArrayList arrayList4 = new ArrayList(arrayList3.size());
                    arrayList4.addAll(arrayList3);
                    ArrayList arrayList5 = LauncherModel.f17126H;
                    ArrayList arrayList6 = new ArrayList(arrayList5.size());
                    arrayList6.addAll(arrayList5);
                    ArrayList arrayList7 = LauncherModel.f17128J;
                    ArrayList arrayList8 = new ArrayList(arrayList7.size());
                    arrayList8.addAll(arrayList7);
                    w3.Q d6 = LauncherModel.f17127I.d();
                    w3.Q d7 = LauncherModel.f17124F.d();
                    int i7 = -1001;
                    int i8 = i6;
                    if (i8 != -1001) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (!z5) {
                        i8 = interfaceC1597l2.getCurrentWorkspaceScreen();
                    }
                    if (i8 < arrayList8.size()) {
                        i7 = i8;
                    }
                    if (i7 < 0) {
                        longValue = -1;
                    } else {
                        longValue = ((Long) arrayList8.get(i7)).longValue();
                    }
                    this.f19103o.E();
                    ArrayList arrayList9 = new ArrayList();
                    ArrayList arrayList10 = new ArrayList();
                    int i9 = i7;
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ?? longSparseArray = new LongSparseArray();
                    boolean z6 = z5;
                    ?? longSparseArray2 = new LongSparseArray();
                    Objects.toString(arrayList4);
                    Objects.toString(arrayList9);
                    Objects.toString(arrayList10);
                    arrayList4.size();
                    Iterator it = arrayList4.iterator();
                    while (it.hasNext()) {
                        if (((AbstractC1584i1) it.next()) == null) {
                            it.remove();
                        }
                    }
                    HashSet hashSet = new HashSet();
                    Collections.sort(arrayList4, new B.j(7));
                    int size = arrayList4.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList4.get(i10);
                        int i11 = i10 + 1;
                        ArrayList arrayList13 = arrayList4;
                        AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) obj;
                        int i12 = size;
                        long j6 = abstractC1584i1.f18359m;
                        if (j6 == -100) {
                            if (abstractC1584i1.f18360n == longValue) {
                                arrayList9.add(abstractC1584i1);
                                hashSet.add(Long.valueOf(abstractC1584i1.f18357k));
                            } else {
                                arrayList10.add(abstractC1584i1);
                            }
                        } else if (j6 == -101) {
                            arrayList9.add(abstractC1584i1);
                            hashSet.add(Long.valueOf(abstractC1584i1.f18357k));
                        } else if (hashSet.contains(Long.valueOf(j6))) {
                            arrayList9.add(abstractC1584i1);
                            hashSet.add(Long.valueOf(abstractC1584i1.f18357k));
                        } else {
                            arrayList10.add(abstractC1584i1);
                        }
                        size = i12;
                        arrayList4 = arrayList13;
                        i10 = i11;
                    }
                    int size2 = arrayList6.size();
                    int i13 = 0;
                    while (i13 < size2) {
                        Object obj2 = arrayList6.get(i13);
                        i13++;
                        C1557b2 c1557b2 = (C1557b2) obj2;
                        if (c1557b2 != null) {
                            int i14 = size2;
                            if (c1557b2.f18359m == -100 && c1557b2.f18360n == longValue) {
                                arrayList11.add(c1557b2);
                            } else {
                                arrayList12.add(c1557b2);
                            }
                            size2 = i14;
                            i13 = i13;
                        }
                    }
                    Objects.toString(d7);
                    Objects.toString(d6);
                    Objects.toString(longSparseArray);
                    Objects.toString(longSparseArray2);
                    int size3 = d6.size();
                    int i15 = 0;
                    while (i15 < size3) {
                        long keyAt = d6.keyAt(i15);
                        P0 p02 = (P0) d6.valueAt(i15);
                        int i16 = size3;
                        AbstractC1584i1 abstractC1584i12 = (AbstractC1584i1) d7.get(keyAt);
                        if (abstractC1584i12 == null || p02 == null) {
                            arrayList2 = arrayList11;
                            q5 = d6;
                        } else {
                            arrayList2 = arrayList11;
                            q5 = d6;
                            if (abstractC1584i12.f18359m == -100 && abstractC1584i12.f18360n == longValue) {
                                longSparseArray.put(keyAt, p02);
                            } else {
                                longSparseArray2.put(keyAt, p02);
                            }
                        }
                        i15++;
                        size3 = i16;
                        d6 = q5;
                        arrayList11 = arrayList2;
                    }
                    Objects.toString(arrayList9);
                    Collections.sort(arrayList9, new C1638p2(T1.b().e));
                    this.f19103o.z(new RunnableC1642q2(this, interfaceC1597l2, arrayList8, arrayList9, arrayList11, longSparseArray, z6, i9));
                    ArrayList arrayList14 = LauncherModel.f17121C;
                    synchronized (arrayList14) {
                        arrayList14.clear();
                    }
                    Objects.toString(arrayList10);
                    Collections.sort(arrayList10, new C1638p2(T1.b().e));
                    if (z6) {
                        arrayList = arrayList14;
                    } else {
                        arrayList = null;
                    }
                    b(interfaceC1597l2, arrayList10, arrayList12, longSparseArray2, arrayList);
                    RunnableC1672y1 runnableC1672y1 = new RunnableC1672y1(18, this, interfaceC1597l2);
                    if (z6) {
                        synchronized (arrayList14) {
                            arrayList14.add(runnableC1672y1);
                        }
                    } else {
                        this.f19103o.z(runnableC1672y1);
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    public final void b(InterfaceC1597l2 interfaceC1597l2, ArrayList arrayList, ArrayList arrayList2, w3.Q q5, ArrayList arrayList3) {
        boolean z5;
        int i6;
        Objects.toString(interfaceC1597l2);
        Objects.toString(arrayList);
        Objects.toString(q5);
        Objects.toString(arrayList3);
        arrayList.size();
        if (arrayList3 != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            int i8 = i7 + 6;
            if (i8 <= size) {
                i6 = 6;
            } else {
                i6 = size - i7;
            }
            RunnableC0868ke runnableC0868ke = new RunnableC0868ke(this, interfaceC1597l2, arrayList, i7, i6, 1);
            if (z5) {
                synchronized (arrayList3) {
                    arrayList3.add(runnableC0868ke);
                }
            } else {
                this.f19103o.z(runnableC0868ke);
            }
            i7 = i8;
        }
        if (q5.size() > 0) {
            B3.g gVar = new B3.g(this, interfaceC1597l2, q5, 18);
            if (z5) {
                synchronized (arrayList3) {
                    arrayList3.add(gVar);
                }
            } else {
                this.f19103o.z(gVar);
            }
        }
        int size2 = arrayList2.size();
        for (int i9 = 0; i9 < size2; i9++) {
            B3.g gVar2 = new B3.g(this, interfaceC1597l2, (C1557b2) arrayList2.get(i9), 19);
            if (z5) {
                arrayList3.add(gVar2);
            } else {
                this.f19103o.z(gVar2);
            }
        }
    }

    public final boolean c(w3.Q q5, AbstractC1584i1 abstractC1584i1, ArrayList arrayList) {
        int i6;
        Objects.toString(q5);
        Objects.toString(abstractC1584i1);
        Objects.toString(arrayList);
        C1576g1 c1576g1 = T1.b().e;
        int i7 = c1576g1.f18280d;
        int i8 = c1576g1.f18279c;
        long j6 = abstractC1584i1.f18360n;
        long j7 = abstractC1584i1.f18359m;
        if (j7 == -101) {
            WeakReference weakReference = this.f19103o.f17141u;
            if (weakReference != null && !((InterfaceC1597l2) weakReference.get()).isAllAppsButtonRank((int) abstractC1584i1.f18360n)) {
                AbstractC1584i1[][] abstractC1584i1Arr = (AbstractC1584i1[][]) q5.get(-101L);
                long j8 = abstractC1584i1.f18360n;
                int i9 = c1576g1.f18285k;
                if (j8 >= i9) {
                    abstractC1584i1.toString();
                    return false;
                }
                if (abstractC1584i1Arr != null) {
                    AbstractC1584i1[] abstractC1584i1Arr2 = abstractC1584i1Arr[(int) j8];
                    if (abstractC1584i1Arr2[0] != null) {
                        abstractC1584i1.toString();
                        Objects.toString(((AbstractC1584i1[][]) q5.get(-101L))[(int) abstractC1584i1.f18360n][0]);
                        return false;
                    }
                    abstractC1584i1Arr2[0] = abstractC1584i1;
                    return true;
                }
                AbstractC1584i1[][] abstractC1584i1Arr3 = (AbstractC1584i1[][]) Array.newInstance((Class<?>) AbstractC1584i1.class, i9, 1);
                abstractC1584i1Arr3[(int) abstractC1584i1.f18360n][0] = abstractC1584i1;
                q5.put(-101L, abstractC1584i1Arr3);
                return true;
            }
            abstractC1584i1.toString();
            return false;
        }
        if (j7 == -100) {
            if (!arrayList.contains(Long.valueOf(j6))) {
                return false;
            }
            if (!q5.e(abstractC1584i1.f18360n)) {
                q5.put(abstractC1584i1.f18360n, (AbstractC1584i1[][]) Array.newInstance((Class<?>) AbstractC1584i1.class, i7 + 1, i8 + 1));
            }
            AbstractC1584i1[][] abstractC1584i1Arr4 = (AbstractC1584i1[][]) q5.get(abstractC1584i1.f18360n);
            if ((abstractC1584i1.f18359m != -100 || abstractC1584i1.f18361o >= 0) && (i6 = abstractC1584i1.f18362p) >= 0) {
                int i10 = abstractC1584i1.f18361o;
                if (abstractC1584i1.f18363q + i10 <= i7 && i6 + abstractC1584i1.f18364r <= i8) {
                    while (true) {
                        int i11 = abstractC1584i1.f18361o;
                        if (i10 < abstractC1584i1.f18363q + i11) {
                            for (int i12 = abstractC1584i1.f18362p; i12 < abstractC1584i1.f18362p + abstractC1584i1.f18364r; i12++) {
                                if (abstractC1584i1Arr4[i10][i12] != null) {
                                    abstractC1584i1.toString();
                                    Objects.toString(abstractC1584i1Arr4[i10][i12]);
                                    return false;
                                }
                            }
                            i10++;
                        } else {
                            while (i11 < abstractC1584i1.f18361o + abstractC1584i1.f18363q) {
                                for (int i13 = abstractC1584i1.f18362p; i13 < abstractC1584i1.f18362p + abstractC1584i1.f18364r; i13++) {
                                    abstractC1584i1Arr4[i11][i13] = abstractC1584i1;
                                }
                                i11++;
                            }
                        }
                    }
                }
            }
            abstractC1584i1.toString();
            return false;
        }
        return true;
    }

    public final void d() {
        synchronized (this.f19103o.f17133m) {
            try {
                LauncherModel launcherModel = this.f19103o;
                if (launcherModel.f17135o == this) {
                    launcherModel.f17135o = null;
                }
                launcherModel.f17136p = false;
                launcherModel.f17137q = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f19099k = null;
    }

    public final void f() {
        HashSet hashSet;
        boolean isEmpty;
        Context context;
        int i6;
        ApplicationInfo a6;
        Thread.currentThread().getName();
        Looper.myLooper();
        Looper.getMainLooper();
        PackageManager packageManager = this.f19099k.getPackageManager();
        InterfaceC1597l2 interfaceC1597l2 = (InterfaceC1597l2) this.f19103o.f17141u.get();
        if (interfaceC1597l2 == null) {
            return;
        }
        List<com.luutinhit.launcher6.compat.q> i7 = this.f19103o.f17146z.i();
        com.luutinhit.launcher6.compat.q b2 = com.luutinhit.launcher6.compat.q.b();
        Set set = LauncherModel.f17129K;
        String str = null;
        if (set != null && !set.isEmpty()) {
            hashSet = new HashSet();
        } else {
            hashSet = null;
        }
        C0031n c0031n = this.f19103o.f17142v;
        ((ArrayList) c0031n.f429l).clear();
        ((ArrayList) c0031n.f430m).clear();
        ((ArrayList) c0031n.f431n).clear();
        ((ArrayList) c0031n.f432o).clear();
        for (com.luutinhit.launcher6.compat.q qVar : i7) {
            boolean equals = qVar.equals(b2);
            List b6 = this.f19103o.f17145y.b(str, qVar);
            if (b6 != null && !b6.isEmpty()) {
                boolean j6 = this.f19103o.f17146z.j(qVar);
                int i8 = 0;
                int i9 = 0;
                while (i9 < b6.size()) {
                    com.luutinhit.launcher6.compat.f fVar = (com.luutinhit.launcher6.compat.f) b6.get(i9);
                    try {
                        a6 = fVar.a();
                    } catch (Throwable unused) {
                    }
                    if (a6 != null && a6.sourceDir != null) {
                        if ((a6.flags & 8388608) == 0) {
                            Objects.toString(fVar.b());
                        } else {
                            if (equals) {
                                packageManager.getApplicationInfo(a6.packageName, i8);
                                if (hashSet != null) {
                                    hashSet.add(a6.packageName);
                                }
                            }
                            LauncherModel launcherModel = this.f19103o;
                            try {
                                i6 = i9;
                                try {
                                    launcherModel.f17142v.a(new C1558c(this.f19099k, fVar, qVar, launcherModel.f17144x, j6));
                                } catch (Throwable unused2) {
                                }
                            } catch (Throwable unused3) {
                                i6 = i9;
                            }
                            i9 = i6 + 1;
                            i8 = 0;
                        }
                    }
                    i6 = i9;
                    i9 = i6 + 1;
                    i8 = 0;
                }
                C0846k c6 = C0846k.c(this.f19099k, qVar);
                if (c6 != null) {
                    this.f19103o.z(new RunnableC1672y1(17, this, new RunnableC1672y1(c6, b6, 16, false)));
                }
                str = null;
            }
        }
        if (hashSet != null && !hashSet.isEmpty()) {
            synchronized (LauncherModel.f17123E) {
                isEmpty = LauncherModel.f17130L.isEmpty();
            }
            if (isEmpty && (context = this.f19099k) != null && LauncherModel.f17129K != null && !LauncherModel.f17129K.isEmpty()) {
                Context applicationContext = context.getApplicationContext();
                w3.k0 k0Var = new w3.k0(applicationContext);
                PackageManager packageManager2 = applicationContext.getPackageManager();
                boolean w5 = LauncherModel.w(k0Var, "list_hidden_apps", packageManager2, hashSet);
                boolean w6 = LauncherModel.w(k0Var, "list_protected_apps", packageManager2, hashSet);
                if (w5 || w6) {
                    LauncherModel.f17129K = Launcher.getCombinedHiddenAndProtectedApps(k0Var);
                    AppSuggestionsWidget.Q0();
                }
            }
        }
        C0031n c0031n2 = this.f19103o.f17142v;
        ArrayList arrayList = (ArrayList) c0031n2.f430m;
        c0031n2.f430m = new ArrayList();
        this.f19103o.f17134n.d(new RunnableC1634o2(this, interfaceC1597l2, arrayList, 1));
        C0846k.e(this.f19099k, i7);
    }

    public final void g() {
        if (!this.f19103o.f17139s) {
            f();
            synchronized (this) {
                try {
                    if (this.f19101m) {
                        return;
                    }
                    o();
                    synchronized (this) {
                        try {
                            if (this.f19101m) {
                                return;
                            }
                            this.f19103o.f17139s = true;
                            return;
                        } finally {
                        }
                    }
                } finally {
                }
            }
        }
        k();
    }

    public final void h() {
        if (!this.f19103o.f17139s) {
            g();
        }
        if (!this.f19103o.f17140t) {
            ArrayList arrayList = new ArrayList();
            synchronized (LauncherModel.f17123E) {
                try {
                    ArrayList arrayList2 = (ArrayList) this.f19103o.f17142v.f429l;
                    int size = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList2.get(i6);
                        i6++;
                        C1558c c1558c = (C1558c) obj;
                        LauncherModel launcherModel = this.f19103o;
                        ComponentName componentName = c1558c.f17842E;
                        com.luutinhit.launcher6.compat.q qVar = c1558c.f18356A;
                        launcherModel.getClass();
                        Objects.toString(componentName);
                        Objects.toString(qVar);
                        if (LauncherModel.i(LauncherModel.f17124F, new P2(5, componentName, qVar)).isEmpty()) {
                            arrayList.add(c1558c);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!arrayList.isEmpty()) {
                this.f19103o.b(this.f19099k, arrayList);
                this.f19103o.f17140t = true;
            }
        }
    }

    public final void i() {
        this.f19100l = true;
        if (!this.f19103o.f17138r) {
            j();
            synchronized (this) {
                try {
                    if (this.f19101m) {
                        return;
                    } else {
                        this.f19103o.f17138r = true;
                    }
                } finally {
                }
            }
        }
        a(-1);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void j() {
        /*
            Method dump skipped, instructions count: 5110
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luutinhit.launcher6.RunnableC1645r2.j():void");
    }

    public final void k() {
        LauncherModel launcherModel = this.f19103o;
        InterfaceC1597l2 interfaceC1597l2 = (InterfaceC1597l2) launcherModel.f17141u.get();
        if (interfaceC1597l2 == null) {
            return;
        }
        RunnableC1634o2 runnableC1634o2 = new RunnableC1634o2(this, interfaceC1597l2, (ArrayList) ((ArrayList) launcherModel.f17142v.f429l).clone(), 0);
        if (LauncherModel.f17119A.getThreadId() != Process.myTid()) {
            runnableC1634o2.run();
        } else {
            launcherModel.f17134n.d(runnableC1634o2);
        }
    }

    public final void l(int i6) {
        LauncherModel launcherModel;
        if (i6 != -1001) {
            LauncherModel launcherModel2 = this.f19103o;
            if (launcherModel2.f17139s && launcherModel2.f17138r) {
                synchronized (launcherModel2.f17133m) {
                    launcherModel = this.f19103o;
                    if (launcherModel.f17136p) {
                        throw new RuntimeException("Error! Background loading is already running");
                    }
                }
                launcherModel.f17134n.b();
                a(i6);
                k();
                return;
            }
            throw new RuntimeException("Expecting AllApps and Workspace to be loaded");
        }
        throw new RuntimeException("Should not call runBindSynchronousPage() without valid page index");
    }

    public final void m() {
        synchronized (this) {
            this.f19101m = true;
            notify();
        }
    }

    public final InterfaceC1597l2 n(InterfaceC1597l2 interfaceC1597l2) {
        Objects.toString(interfaceC1597l2);
        synchronized (this.f19103o.f17133m) {
            try {
                if (this.f19101m) {
                    return null;
                }
                WeakReference weakReference = this.f19103o.f17141u;
                if (weakReference == null) {
                    return null;
                }
                InterfaceC1597l2 interfaceC1597l22 = (InterfaceC1597l2) weakReference.get();
                if (interfaceC1597l22 != interfaceC1597l2) {
                    return null;
                }
                if (interfaceC1597l22 == null) {
                    return null;
                }
                return interfaceC1597l22;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o() {
        try {
            HashSet hashSet = new HashSet();
            synchronized (LauncherModel.f17123E) {
                try {
                    w3.Q q5 = LauncherModel.f17124F;
                    q5.getClass();
                    int i6 = 0;
                    while (i6 < q5.size()) {
                        int i7 = i6 + 1;
                        AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) q5.valueAt(i6);
                        if (abstractC1584i1 instanceof W2) {
                            W2 w22 = (W2) abstractC1584i1;
                            if (w22.h(3) && w22.g() != null) {
                                hashSet.add(w22.g().getPackageName());
                            }
                        } else if (abstractC1584i1 instanceof C1557b2) {
                            C1557b2 c1557b2 = (C1557b2) abstractC1584i1;
                            if (c1557b2.f(2)) {
                                hashSet.add(c1557b2.f17834C.getPackageName());
                            }
                        }
                        i6 = i7;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            hashSet.toString();
            this.f19103o.f17144x.U(hashSet);
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    public final void p(long j6, ContentValues contentValues) {
        Objects.toString(contentValues);
        this.f19099k.getContentResolver().update(AbstractC1677z2.f19645a, contentValues, "_id= ?", new String[]{Long.toString(j6)});
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread.currentThread().getName();
        Looper.myLooper();
        Looper.getMainLooper();
        synchronized (this.f19103o.f17133m) {
            try {
                if (this.f19101m) {
                    return;
                }
                this.f19103o.f17136p = true;
                i();
                if (this.f19101m) {
                    d();
                    return;
                }
                Handler handler = AbstractC1626m2.f19000a;
                if (Looper.myLooper() != Looper.getMainLooper()) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    AbstractC1626m2.f19000a.post(new RunnableC1668x1(5, countDownLatch));
                    try {
                        countDownLatch.await();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                    if (this.f19101m) {
                        d();
                        return;
                    }
                    Thread.currentThread().getName();
                    Looper.myLooper();
                    Looper.getMainLooper();
                    g();
                    if (T1.b().e.f18278b) {
                        h();
                    }
                    d();
                    return;
                }
                throw new IllegalStateException("waitForMainThreadIdle() must be called from worker thread");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
