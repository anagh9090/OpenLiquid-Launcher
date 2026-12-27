package R0;

import android.database.Cursor;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import x0.C2230j;

/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final K0.e f2866k;

    /* renamed from: l, reason: collision with root package name */
    public final m2.h f2867l = new m2.h(4);

    static {
        J0.n.e("EnqueueRunnable");
    }

    public d(K0.e eVar) {
        this.f2866k = eVar;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0157  */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.Object, Q0.h] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(K0.e eVar) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        WorkDatabase workDatabase;
        boolean z9;
        boolean z10;
        int i6;
        boolean z11;
        boolean z12 = false;
        String[] strArr = (String[]) K0.e.R(eVar).toArray(new String[0]);
        long currentTimeMillis = System.currentTimeMillis();
        K0.m mVar = eVar.f1823i;
        WorkDatabase workDatabase2 = mVar.f1846m;
        if (strArr != null && strArr.length > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            z6 = true;
            z7 = false;
            z8 = false;
            for (String str : strArr) {
                Q0.i h6 = workDatabase2.t().h(str);
                if (h6 == null) {
                    J0.n.c().b(new Throwable[0]);
                    break;
                }
                int i7 = h6.f2677b;
                if (i7 == 3) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z6 &= z11;
                if (i7 == 4) {
                    z8 = true;
                } else if (i7 == 6) {
                    z7 = true;
                }
            }
        } else {
            z6 = true;
            z7 = false;
            z8 = false;
        }
        boolean isEmpty = TextUtils.isEmpty(null);
        if (!isEmpty && !z5) {
            Q0.j t5 = workDatabase2.t();
            t5.getClass();
            s0.n g = s0.n.g(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
            g.h(1);
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) t5.f2692a;
            workDatabase_Impl.b();
            Cursor l2 = workDatabase_Impl.l(g);
            try {
                int G4 = com.bumptech.glide.e.G(l2, "id");
                int G5 = com.bumptech.glide.e.G(l2, "state");
                workDatabase = workDatabase2;
                ArrayList arrayList = new ArrayList(l2.getCount());
                while (l2.moveToNext()) {
                    ?? obj = new Object();
                    boolean z13 = isEmpty;
                    obj.f2674a = l2.getString(G4);
                    obj.f2675b = com.bumptech.glide.d.C(l2.getInt(G5));
                    arrayList.add(obj);
                    isEmpty = z13;
                }
                z9 = isEmpty;
                l2.close();
                g.j();
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj2 = arrayList.get(i8);
                        i8++;
                        int i9 = ((Q0.h) obj2).f2675b;
                        if (i9 == 1 || i9 == 2) {
                            z12 = false;
                            break;
                        }
                    }
                    new b(mVar, 1).run();
                    Q0.j t6 = workDatabase.t();
                    int size2 = arrayList.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        Object obj3 = arrayList.get(i10);
                        i10++;
                        String str2 = ((Q0.h) obj3).f2674a;
                        WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) t6.f2692a;
                        workDatabase_Impl2.b();
                        Q0.e eVar2 = (Q0.e) t6.f2694c;
                        Q0.j jVar = t6;
                        C2230j a6 = eVar2.a();
                        if (str2 == null) {
                            i6 = size2;
                            a6.h(1);
                        } else {
                            i6 = size2;
                            a6.f(1, str2);
                        }
                        workDatabase_Impl2.c();
                        try {
                            a6.c();
                            workDatabase_Impl2.m();
                            workDatabase_Impl2.j();
                            eVar2.c(a6);
                            t6 = jVar;
                            size2 = i6;
                        } catch (Throwable th) {
                            workDatabase_Impl2.j();
                            eVar2.c(a6);
                            throw th;
                        }
                    }
                    z10 = true;
                    boolean z14 = z10;
                    for (J0.o oVar : eVar.f1824j) {
                        Q0.i iVar = oVar.f1774b;
                        if (z5 && !z6) {
                            if (z8) {
                                iVar.f2677b = 4;
                            } else if (z7) {
                                iVar.f2677b = 6;
                            } else {
                                iVar.f2677b = 5;
                            }
                        } else if (!iVar.c()) {
                            iVar.f2687n = currentTimeMillis;
                        } else {
                            iVar.f2687n = 0L;
                        }
                        int i11 = Build.VERSION.SDK_INT;
                        if (i11 >= 23 && i11 <= 25) {
                            b(iVar);
                        } else if (i11 <= 22) {
                            try {
                                Class<?> cls = Class.forName("androidx.work.impl.background.gcm.GcmScheduler");
                                Iterator it = mVar.f1848o.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    if (cls.isAssignableFrom(((K0.c) it.next()).getClass())) {
                                        b(iVar);
                                        break;
                                    }
                                }
                            } catch (ClassNotFoundException unused) {
                            }
                        }
                        if (iVar.f2677b == 1) {
                            z14 = true;
                        }
                        Q0.j t7 = workDatabase.t();
                        WorkDatabase_Impl workDatabase_Impl3 = (WorkDatabase_Impl) t7.f2692a;
                        workDatabase_Impl3.b();
                        workDatabase_Impl3.c();
                        try {
                            ((Q0.b) t7.f2693b).e(iVar);
                            workDatabase_Impl3.m();
                            workDatabase_Impl3.j();
                            UUID uuid = oVar.f1773a;
                            if (z5) {
                                int length = strArr.length;
                                int i12 = 0;
                                while (i12 < length) {
                                    String[] strArr2 = strArr;
                                    long j6 = currentTimeMillis;
                                    Q0.a aVar = new Q0.a(uuid.toString(), strArr[i12]);
                                    m2.h o5 = workDatabase.o();
                                    workDatabase_Impl3 = (WorkDatabase_Impl) o5.f22687l;
                                    workDatabase_Impl3.b();
                                    workDatabase_Impl3.c();
                                    try {
                                        ((Q0.b) o5.f22688m).e(aVar);
                                        workDatabase_Impl3.m();
                                        workDatabase_Impl3.j();
                                        i12++;
                                        strArr = strArr2;
                                        currentTimeMillis = j6;
                                    } finally {
                                    }
                                }
                            }
                            String[] strArr3 = strArr;
                            long j7 = currentTimeMillis;
                            Iterator it2 = oVar.f1775c.iterator();
                            while (it2.hasNext()) {
                                String str3 = (String) it2.next();
                                g2.g u4 = workDatabase.u();
                                Q0.k kVar = new Q0.k(str3, uuid.toString());
                                workDatabase_Impl3 = (WorkDatabase_Impl) u4.f21504l;
                                workDatabase_Impl3.b();
                                workDatabase_Impl3.c();
                                try {
                                    ((Q0.b) u4.f21505m).e(kVar);
                                    workDatabase_Impl3.m();
                                    workDatabase_Impl3.j();
                                } finally {
                                }
                            }
                            if (!z9) {
                                m2.h r5 = workDatabase.r();
                                Q0.f fVar = new Q0.f(uuid.toString());
                                workDatabase_Impl3 = (WorkDatabase_Impl) r5.f22687l;
                                workDatabase_Impl3.b();
                                workDatabase_Impl3.c();
                                try {
                                    ((Q0.b) r5.f22688m).e(fVar);
                                    workDatabase_Impl3.m();
                                } finally {
                                }
                            }
                            strArr = strArr3;
                            currentTimeMillis = j7;
                        } finally {
                        }
                    }
                    z12 = z14;
                    eVar.f1827m = true;
                    return z12;
                }
            } catch (Throwable th2) {
                l2.close();
                g.j();
                throw th2;
            }
        } else {
            workDatabase = workDatabase2;
            z9 = isEmpty;
        }
        z10 = false;
        boolean z142 = z10;
        while (r6.hasNext()) {
        }
        z12 = z142;
        eVar.f1827m = true;
        return z12;
    }

    public static void b(Q0.i iVar) {
        J0.c cVar = iVar.f2683j;
        String str = iVar.f2678c;
        if (!str.equals(ConstraintTrackingWorker.class.getName())) {
            if (cVar.f1755d || cVar.e) {
                J0.f fVar = new J0.f(0);
                fVar.a(iVar.e.f1763a);
                fVar.f1761a.put("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
                iVar.f2678c = ConstraintTrackingWorker.class.getName();
                J0.g gVar = new J0.g(fVar.f1761a);
                J0.g.c(gVar);
                iVar.e = gVar;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.h hVar = this.f2867l;
        K0.e eVar = this.f2866k;
        try {
            if (!K0.e.Q(eVar, new HashSet())) {
                K0.m mVar = eVar.f1823i;
                WorkDatabase workDatabase = mVar.f1846m;
                workDatabase.c();
                try {
                    boolean a6 = a(eVar);
                    workDatabase.m();
                    if (a6) {
                        g.a(mVar.f1844k, RescheduleReceiver.class, true);
                        K0.d.a(mVar.f1845l, mVar.f1846m, mVar.f1848o);
                    }
                    hVar.e0(J0.s.f1776c);
                    return;
                } finally {
                    workDatabase.j();
                }
            }
            throw new IllegalStateException("WorkContinuation has cycles (" + eVar + ")");
        } catch (Throwable th) {
            hVar.e0(new J0.p(th));
        }
    }
}
