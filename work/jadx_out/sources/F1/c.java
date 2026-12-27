package F1;

import B1.r;
import J0.g;
import J0.n;
import K1.y;
import Q0.i;
import R0.q;
import S0.k;
import android.content.ComponentName;
import android.content.ContentProviderOperation;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Pair;
import android.view.View;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.bumptech.glide.manager.w;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.C0328Mc;
import com.google.android.gms.internal.ads.C0358Rc;
import com.google.android.gms.internal.ads.C0363Sb;
import com.google.android.gms.internal.ads.C0521cg;
import com.google.android.gms.internal.ads.C0723h6;
import com.google.android.gms.internal.ads.C0747hn;
import com.google.android.gms.internal.ads.C0767i6;
import com.google.android.gms.internal.ads.C0788il;
import com.google.android.gms.internal.ads.C0809j6;
import com.google.android.gms.internal.ads.C0853k6;
import com.google.android.gms.internal.ads.C0897l6;
import com.google.android.gms.internal.ads.C0941m6;
import com.google.android.gms.internal.ads.C0985n6;
import com.google.android.gms.internal.ads.C1539zq;
import com.google.android.gms.internal.ads.Eq;
import com.google.android.gms.internal.ads.Nr;
import com.google.android.gms.internal.ads.Q9;
import com.google.android.gms.internal.ads.Qq;
import com.google.android.gms.internal.ads.Rl;
import com.google.android.gms.internal.ads.Zn;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.AbstractC1677z2;
import com.luutinhit.launcher6.C1553a2;
import com.luutinhit.launcher6.C1557b2;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.C1636p0;
import com.luutinhit.launcher6.CellLayout;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.InterfaceC1597l2;
import com.luutinhit.launcher6.InterfaceC1624m0;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.LauncherModel;
import com.luutinhit.launcher6.P0;
import com.luutinhit.launcher6.RunnableC1562d;
import com.luutinhit.launcher6.RunnableC1657u2;
import com.luutinhit.launcher6.UninstallDropTarget;
import com.luutinhit.launcher6.ViewOnClickListenerC1585i2;
import com.luutinhit.launcher6.W2;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.launcher6.b3;
import com.luutinhit.launcher6.compat.j;
import com.luutinhit.launcherios.activity.u;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import java.util.UUID;
import l.C1877d;
import l.MenuC1884k;
import l.ViewOnKeyListenerC1878e;
import l.m;
import m3.C1956d;
import q3.C2030b;
import u1.C2148d;
import w3.Q;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1194k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1195l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f1196m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f1197n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f1198o;

    public /* synthetic */ c(Qq qq, Throwable th, Nr nr, String str) {
        this.f1194k = 6;
        this.f1195l = qq;
        this.f1197n = th;
        this.f1198o = nr;
        this.f1196m = str;
    }

    private final void a() {
        ((ContentResolver) this.f1195l).insert(AbstractC1677z2.f19645a, (ContentValues) this.f1196m);
        synchronized (LauncherModel.f17123E) {
            try {
                AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) this.f1197n;
                LauncherModel.e(abstractC1584i1.f18357k, abstractC1584i1, (StackTraceElement[]) this.f1198o);
                Q q5 = LauncherModel.f17124F;
                AbstractC1584i1 abstractC1584i12 = (AbstractC1584i1) this.f1197n;
                q5.put(abstractC1584i12.f18357k, abstractC1584i12);
                AbstractC1584i1 abstractC1584i13 = (AbstractC1584i1) this.f1197n;
                int i6 = abstractC1584i13.f18358l;
                if (i6 != 0 && i6 != 1) {
                    if (i6 != 2) {
                        if (i6 == 4 || i6 == 5) {
                            LauncherModel.f17126H.add((C1557b2) abstractC1584i13);
                        }
                    } else {
                        LauncherModel.f17127I.put(abstractC1584i13.f18357k, (P0) abstractC1584i13);
                    }
                }
                AbstractC1584i1 abstractC1584i14 = (AbstractC1584i1) this.f1197n;
                long j6 = abstractC1584i14.f18359m;
                if (j6 != -100 && j6 != -101) {
                    if (!LauncherModel.f17127I.e(j6)) {
                        Objects.toString((AbstractC1584i1) this.f1197n);
                    }
                }
                ArrayList arrayList = LauncherModel.f17125G;
                if (arrayList != null && !arrayList.contains(abstractC1584i14)) {
                    arrayList.add((AbstractC1584i1) this.f1197n);
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        i h6;
        C0723h6 c0723h6;
        int i6 = 0;
        switch (this.f1194k) {
            case 0:
                Context context = (Context) this.f1195l;
                try {
                    new Q9(context, (String) this.f1196m).d(((C2148d) this.f1197n).f24264a, (b) this.f1198o);
                    return;
                } catch (IllegalStateException e) {
                    C0363Sb.b(context).c("InterstitialAd.load", e);
                    return;
                }
            case 1:
                y yVar = (y) this.f1195l;
                C0788il c0788il = (C0788il) this.f1196m;
                yVar.f(c0788il, (ArrayDeque) this.f1197n, "to");
                yVar.f(c0788il, (ArrayDeque) this.f1198o, "of");
                return;
            case 2:
                Context context2 = (Context) this.f1195l;
                try {
                    new C0328Mc(context2, (String) this.f1196m).b(((C2148d) this.f1197n).f24264a, (Rl) this.f1198o);
                    return;
                } catch (IllegalStateException e4) {
                    C0363Sb.b(context2).c("RewardedAd.load", e4);
                    return;
                }
            case 3:
                Context context3 = (Context) this.f1195l;
                try {
                    new C0358Rc(context3, (String) this.f1196m).b(((C2148d) this.f1197n).f24264a, (Rl) this.f1198o);
                    return;
                } catch (IllegalStateException e6) {
                    C0363Sb.b(context3).c("RewardedInterstitialAd.load", e6);
                    return;
                }
            case 4:
                k kVar = (k) this.f1197n;
                UUID uuid = (UUID) this.f1195l;
                String uuid2 = uuid.toString();
                n c6 = n.c();
                int i7 = q.f2901c;
                uuid.toString();
                g gVar = (g) this.f1196m;
                Objects.toString(gVar);
                c6.a(new Throwable[0]);
                q qVar = (q) this.f1198o;
                WorkDatabase workDatabase = qVar.f2902a;
                WorkDatabase workDatabase2 = qVar.f2902a;
                workDatabase.c();
                try {
                    h6 = workDatabase2.t().h(uuid2);
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                if (h6 != null) {
                    if (h6.f2677b == 2) {
                        Q0.g gVar2 = new Q0.g(uuid2, gVar);
                        C1956d s4 = workDatabase2.s();
                        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) s4.f22832l;
                        workDatabase_Impl.b();
                        workDatabase_Impl.c();
                        try {
                            ((Q0.b) s4.f22833m).e(gVar2);
                            workDatabase_Impl.m();
                            workDatabase_Impl.j();
                        } catch (Throwable th) {
                            workDatabase_Impl.j();
                            throw th;
                        }
                    } else {
                        n.c().f(new Throwable[0]);
                    }
                    kVar.j(null);
                    workDatabase2.m();
                    return;
                }
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            case 5:
                Qq qq = (Qq) this.f1195l;
                C0767i6 c0767i6 = (C0767i6) this.f1196m;
                C0897l6 c0897l6 = (C0897l6) this.f1198o;
                try {
                    C0853k6 c0853k6 = (C0853k6) c0767i6.u();
                    boolean C2 = c0767i6.C();
                    C0809j6 c0809j6 = (C0809j6) this.f1197n;
                    if (C2) {
                        Parcel Q5 = c0853k6.Q();
                        AbstractC1467y5.c(Q5, c0809j6);
                        Parcel f0 = c0853k6.f0(Q5, 2);
                        c0723h6 = (C0723h6) AbstractC1467y5.a(f0, C0723h6.CREATOR);
                        f0.recycle();
                    } else {
                        Parcel Q6 = c0853k6.Q();
                        AbstractC1467y5.c(Q6, c0809j6);
                        Parcel f02 = c0853k6.f0(Q6, 1);
                        c0723h6 = (C0723h6) AbstractC1467y5.a(f02, C0723h6.CREATOR);
                        f02.recycle();
                    }
                    if (!c0723h6.e()) {
                        c0897l6.c(new RuntimeException("No entry contents."));
                        w.r((w) qq.f9902n);
                        return;
                    }
                    C0941m6 c0941m6 = new C0941m6(qq, c0723h6.c());
                    int read = c0941m6.read();
                    if (read != -1) {
                        c0941m6.unread(read);
                        c0897l6.b(new C0985n6(c0941m6, c0723h6.d(), c0723h6.g(), c0723h6.b(), c0723h6.f()));
                        return;
                    }
                    throw new IOException("Unable to read from cache.");
                } catch (RemoteException e7) {
                    e = e7;
                    E1.k.f();
                    c0897l6.c(e);
                    w.r((w) qq.f9902n);
                    return;
                } catch (IOException e8) {
                    e = e8;
                    E1.k.f();
                    c0897l6.c(e);
                    w.r((w) qq.f9902n);
                    return;
                }
            case 6:
                boolean booleanValue = ((Boolean) r.f441d.f444c.a(AbstractC1293u7.r9)).booleanValue();
                Qq qq2 = (Qq) this.f1195l;
                Throwable th2 = (Throwable) this.f1197n;
                if (booleanValue) {
                    C0521cg c0521cg = (C0521cg) qq2.f9902n;
                    c0521cg.f11629i = C0363Sb.f(c0521cg.f11623a);
                    ((C0521cg) qq2.f9902n).f11629i.c("AttributionReporting.registerSourceAndPingClickUrl", th2);
                } else {
                    C0521cg c0521cg2 = (C0521cg) qq2.f9902n;
                    c0521cg2.f11628h = C0363Sb.b(c0521cg2.f11623a);
                    ((C0521cg) qq2.f9902n).f11628h.c("AttributionReportingSampled.registerSourceAndPingClickUrl", th2);
                }
                ((Nr) this.f1198o).a((String) this.f1196m, null);
                return;
            case 7:
                Object obj = ((C2030b) this.f1195l).f23490n;
                Zn.c((Eq) this.f1196m, (C1539zq) this.f1197n, (C0747hn) this.f1198o);
                return;
            case 8:
                ((Launcher) this.f1198o).bindWorkspaceComponentsRemoved((HashSet) this.f1195l, (HashSet) this.f1196m, (com.luutinhit.launcher6.compat.q) this.f1197n);
                return;
            case 9:
                ((View) this.f1195l).setVisibility(8);
                ViewOnClickListenerC1585i2 viewOnClickListenerC1585i2 = (ViewOnClickListenerC1585i2) this.f1198o;
                viewOnClickListenerC1585i2.f18373k.getSharedPrefs().edit().putBoolean((String) this.f1196m, true).apply();
                viewOnClickListenerC1585i2.f18375m = false;
                RunnableC1562d runnableC1562d = (RunnableC1562d) this.f1197n;
                if (runnableC1562d != null) {
                    runnableC1562d.run();
                    return;
                }
                return;
            case 10:
                InterfaceC1597l2 m5 = ((LauncherModel) this.f1198o).m();
                if (m5 != null && ((InterfaceC1597l2) this.f1195l) == m5) {
                    m5.bindShortcutsChanged((ArrayList) this.f1196m, new ArrayList(), (com.luutinhit.launcher6.compat.q) this.f1197n);
                    return;
                }
                return;
            case 11:
                int i8 = 0;
                c cVar = (c) this.f1198o;
                InterfaceC1597l2 m6 = ((LauncherModel) cVar.f1198o).m();
                InterfaceC1597l2 interfaceC1597l2 = (InterfaceC1597l2) cVar.f1197n;
                if (interfaceC1597l2 == m6 && m6 != null) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = (ArrayList) this.f1195l;
                    if (!arrayList3.isEmpty()) {
                        long j6 = ((AbstractC1584i1) arrayList3.get(arrayList3.size() - 1)).f18360n;
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj2 = arrayList3.get(i9);
                            i9++;
                            AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) obj2;
                            if (abstractC1584i1.f18360n == j6) {
                                arrayList.add(abstractC1584i1);
                            } else {
                                arrayList2.add(abstractC1584i1);
                            }
                        }
                    }
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = (ArrayList) this.f1196m;
                    int size2 = arrayList5.size();
                    while (i8 < size2) {
                        Object obj3 = arrayList5.get(i8);
                        i8++;
                        AbstractC1584i1 abstractC1584i12 = (AbstractC1584i1) obj3;
                        if (abstractC1584i12 instanceof C1558c) {
                            arrayList4.add((C1558c) abstractC1584i12);
                        }
                    }
                    interfaceC1597l2.bindAppsAdded((ArrayList) this.f1197n, arrayList2, arrayList, arrayList4);
                    return;
                }
                return;
            case 12:
                try {
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList((ArrayList) this.f1196m);
                    ArrayList s5 = LauncherModel.s((Context) this.f1195l);
                    synchronized (LauncherModel.f17123E) {
                        try {
                            int size3 = arrayList8.size();
                            int i10 = 0;
                            while (i10 < size3) {
                                Object obj4 = arrayList8.get(i10);
                                i10++;
                                AbstractC1584i1 abstractC1584i13 = (AbstractC1584i1) obj4;
                                if (LauncherModel.f17129K != null) {
                                    if (abstractC1584i13 != null) {
                                        if (abstractC1584i13.b() != null) {
                                            if (abstractC1584i13.b().getComponent() != null) {
                                                com.luutinhit.launcher6.compat.q qVar2 = abstractC1584i13.f18356A;
                                                if (qVar2 != null && !qVar2.equals(com.luutinhit.launcher6.compat.q.b())) {
                                                }
                                                if (LauncherModel.f17129K.contains(abstractC1584i13.b().getComponent().flattenToString())) {
                                                }
                                            }
                                        }
                                    }
                                }
                                if (abstractC1584i13 != null) {
                                    LauncherModel launcherModel = (LauncherModel) this.f1198o;
                                    Intent b2 = abstractC1584i13.b();
                                    com.luutinhit.launcher6.compat.q qVar3 = abstractC1584i13.f18356A;
                                    launcherModel.getClass();
                                    if (LauncherModel.B(b2, qVar3)) {
                                    }
                                }
                                LauncherModel launcherModel2 = (LauncherModel) this.f1198o;
                                Context context4 = (Context) this.f1195l;
                                launcherModel2.getClass();
                                Pair k5 = LauncherModel.k(context4, s5, arrayList7);
                                long longValue = ((Long) k5.first).longValue();
                                int[] iArr = (int[]) k5.second;
                                if (!(abstractC1584i13 instanceof W2) && !(abstractC1584i13 instanceof P0)) {
                                    if (abstractC1584i13 instanceof C1558c) {
                                        abstractC1584i13 = ((C1558c) abstractC1584i13).i();
                                    } else {
                                        throw new RuntimeException("Unexpected info type");
                                    }
                                }
                                AbstractC1584i1 abstractC1584i14 = abstractC1584i13;
                                LauncherModel.c((Context) this.f1195l, abstractC1584i14, -100L, longValue, iArr[0], iArr[1]);
                                arrayList6.add(abstractC1584i14);
                            }
                        } finally {
                        }
                    }
                    LauncherModel launcherModel3 = (LauncherModel) this.f1198o;
                    Context context5 = (Context) this.f1195l;
                    launcherModel3.getClass();
                    LauncherModel.I(context5, s5);
                    if (!arrayList6.isEmpty()) {
                        ((LauncherModel) this.f1198o).z(new c(this, arrayList6, arrayList8, arrayList7, 11, false));
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    th3.getMessage();
                    return;
                }
            case 13:
                ArrayList<ContentProviderOperation> arrayList9 = new ArrayList<>();
                ArrayList arrayList10 = (ArrayList) this.f1195l;
                int size4 = arrayList10.size();
                while (i6 < size4) {
                    AbstractC1584i1 abstractC1584i15 = (AbstractC1584i1) arrayList10.get(i6);
                    long j7 = abstractC1584i15.f18357k;
                    arrayList9.add(ContentProviderOperation.newUpdate(AbstractC1677z2.a(j7)).withValues((ContentValues) ((ArrayList) this.f1196m).get(i6)).build());
                    LauncherModel.F(j7, abstractC1584i15, (StackTraceElement[]) this.f1197n);
                    i6++;
                }
                try {
                    ((ContentResolver) this.f1198o).applyBatch("com.luutinhit.launcherios.settings", arrayList9);
                    return;
                } catch (Exception e9) {
                    e9.printStackTrace();
                    return;
                }
            case 14:
                a();
                return;
            case 15:
                RunnableC1657u2 runnableC1657u2 = (RunnableC1657u2) this.f1198o;
                InterfaceC1597l2 m7 = runnableC1657u2.f19178u.m();
                InterfaceC1597l2 interfaceC1597l22 = (InterfaceC1597l2) this.f1195l;
                if (interfaceC1597l22 == m7 && m7 != null) {
                    interfaceC1597l22.bindShortcutsChanged((ArrayList) this.f1196m, (ArrayList) this.f1197n, runnableC1657u2.f19177t);
                    return;
                }
                return;
            case 16:
                RunnableC1657u2 runnableC1657u22 = (RunnableC1657u2) this.f1198o;
                InterfaceC1597l2 m8 = runnableC1657u22.f19178u.m();
                InterfaceC1597l2 interfaceC1597l23 = (InterfaceC1597l2) this.f1195l;
                if (interfaceC1597l23 == m8 && m8 != null) {
                    interfaceC1597l23.bindWorkspaceComponentsRemoved((HashSet) this.f1196m, (HashSet) this.f1197n, runnableC1657u22.f19177t);
                    return;
                }
                return;
            case 17:
                if (j.c(((UninstallDropTarget) this.f1198o).getContext()).b(((ComponentName) ((Pair) this.f1195l).first).getPackageName(), (com.luutinhit.launcher6.compat.q) this.f1196m).size() > 0) {
                    i6 = 1;
                }
                boolean z5 = i6 ^ 1;
                InterfaceC1624m0 interfaceC1624m0 = ((C1636p0) this.f1197n).f19059h;
                int i11 = UninstallDropTarget.f17380x;
                if (interfaceC1624m0 instanceof b3) {
                    ((b3) interfaceC1624m0).w(z5);
                    return;
                }
                return;
            case 18:
                DragLayer dragLayer = ((Workspace) this.f1198o).f17487b1.getDragLayer();
                if (dragLayer != null) {
                    dragLayer.addResizeFrame((AbstractC1584i1) this.f1195l, (C1553a2) this.f1196m, (CellLayout) this.f1197n);
                    return;
                }
                return;
            case 19:
                C1877d c1877d = (C1877d) this.f1195l;
                if (c1877d != null) {
                    u uVar = (u) this.f1198o;
                    ((ViewOnKeyListenerC1878e) uVar.f20090l).f22150J = true;
                    c1877d.f22139b.c(false);
                    ((ViewOnKeyListenerC1878e) uVar.f20090l).f22150J = false;
                }
                m mVar = (m) this.f1196m;
                if (mVar.isEnabled() && mVar.hasSubMenu()) {
                    ((MenuC1884k) this.f1197n).q(mVar, null, 4);
                    return;
                }
                return;
            default:
                Context context6 = (Context) this.f1195l;
                try {
                    new T4.q(context6, (String) this.f1196m, ((C2148d) this.f1197n).f24264a, (Rl) this.f1198o).c();
                    return;
                } catch (IllegalStateException e10) {
                    C0363Sb.b(context6).c("AppOpenAd.load", e10);
                    return;
                }
        }
    }

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, Object obj4, int i6) {
        this.f1194k = i6;
        this.f1195l = obj;
        this.f1196m = obj2;
        this.f1197n = obj3;
        this.f1198o = obj4;
    }

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, Object obj4, int i6, boolean z5) {
        this.f1194k = i6;
        this.f1198o = obj;
        this.f1195l = obj2;
        this.f1196m = obj3;
        this.f1197n = obj4;
    }

    public c(LauncherModel launcherModel, ArrayList arrayList, Context context, InterfaceC1597l2 interfaceC1597l2) {
        this.f1194k = 12;
        this.f1198o = launcherModel;
        this.f1196m = arrayList;
        this.f1195l = context;
        this.f1197n = interfaceC1597l2;
    }
}
