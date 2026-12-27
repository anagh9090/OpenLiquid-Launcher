package R0;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import m3.C1956d;
import x0.C2230j;

/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: n, reason: collision with root package name */
    public static final long f2868n;

    /* renamed from: k, reason: collision with root package name */
    public final Context f2869k;

    /* renamed from: l, reason: collision with root package name */
    public final K0.m f2870l;

    /* renamed from: m, reason: collision with root package name */
    public int f2871m = 0;

    static {
        J0.n.e("ForceStopRunnable");
        f2868n = TimeUnit.DAYS.toMillis(3650L);
    }

    public e(Context context, K0.m mVar) {
        this.f2869k = context.getApplicationContext();
        this.f2870l = mVar;
    }

    public static void b(Context context) {
        int i6;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (K.a.a()) {
            i6 = 167772160;
        } else {
            i6 = 134217728;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i6);
        long currentTimeMillis = System.currentTimeMillis() + f2868n;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0095 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z5;
        WorkDatabase workDatabase;
        boolean z6;
        int i6;
        int i7;
        List historicalProcessExitReasons;
        int reason;
        int i8;
        String string;
        int i9 = Build.VERSION.SDK_INT;
        Context context = this.f2869k;
        K0.m mVar = this.f2870l;
        if (i9 >= 23) {
            int i10 = M0.d.f2096o;
            JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
            ArrayList e = M0.d.e(context, jobScheduler);
            g2.e q5 = mVar.f1846m.q();
            q5.getClass();
            s0.n g = s0.n.g(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) q5.f21497l;
            workDatabase_Impl.b();
            Cursor l2 = workDatabase_Impl.l(g);
            try {
                ArrayList arrayList = new ArrayList(l2.getCount());
                while (l2.moveToNext()) {
                    arrayList.add(l2.getString(0));
                }
                if (e != null) {
                    i8 = e.size();
                } else {
                    i8 = 0;
                }
                HashSet hashSet = new HashSet(i8);
                if (e != null && !e.isEmpty()) {
                    int size = e.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj = e.get(i11);
                        i11++;
                        JobInfo jobInfo = (JobInfo) obj;
                        PersistableBundle extras = jobInfo.getExtras();
                        if (extras != null) {
                            if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                                string = extras.getString("EXTRA_WORK_SPEC_ID");
                                if (TextUtils.isEmpty(string)) {
                                    hashSet.add(string);
                                } else {
                                    M0.d.a(jobScheduler, jobInfo.getId());
                                }
                            }
                        }
                        string = null;
                        if (TextUtils.isEmpty(string)) {
                        }
                    }
                }
                int size2 = arrayList.size();
                int i12 = 0;
                while (true) {
                    if (i12 < size2) {
                        Object obj2 = arrayList.get(i12);
                        i12++;
                        if (!hashSet.contains((String) obj2)) {
                            int i13 = M0.d.f2096o;
                            J0.n.c().a(new Throwable[0]);
                            z5 = true;
                            break;
                        }
                    } else {
                        z5 = false;
                        break;
                    }
                }
                if (z5) {
                    workDatabase = mVar.f1846m;
                    workDatabase.c();
                    try {
                        Q0.j t5 = workDatabase.t();
                        int size3 = arrayList.size();
                        int i14 = 0;
                        while (i14 < size3) {
                            Object obj3 = arrayList.get(i14);
                            i14++;
                            t5.i((String) obj3, -1L);
                        }
                        workDatabase.m();
                        workDatabase.j();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } finally {
                l2.close();
                g.j();
            }
        } else {
            z5 = false;
        }
        workDatabase = mVar.f1846m;
        Q0.j t6 = workDatabase.t();
        C1956d s4 = workDatabase.s();
        workDatabase.c();
        try {
            ArrayList c6 = t6.c();
            boolean isEmpty = c6.isEmpty();
            if (!isEmpty) {
                int size4 = c6.size();
                int i15 = 0;
                while (i15 < size4) {
                    Object obj4 = c6.get(i15);
                    i15++;
                    Q0.i iVar = (Q0.i) obj4;
                    t6.l(1, iVar.f2676a);
                    t6.i(iVar.f2676a, -1L);
                }
            }
            WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) s4.f22832l;
            workDatabase_Impl2.b();
            Q0.e eVar = (Q0.e) s4.f22835o;
            C2230j a6 = eVar.a();
            workDatabase_Impl2.c();
            try {
                a6.c();
                workDatabase_Impl2.m();
                workDatabase_Impl2.j();
                eVar.c(a6);
                workDatabase.m();
                workDatabase.j();
                if (isEmpty && !z5) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                Long E5 = ((WorkDatabase) mVar.f1850q.f21401l).p().E("reschedule_needed");
                if (E5 != null && E5.longValue() == 1) {
                    J0.n.c().a(new Throwable[0]);
                    mVar.c0();
                    f5.h hVar = mVar.f1850q;
                    hVar.getClass();
                    ((WorkDatabase) hVar.f21401l).p().K(new Q0.c("reschedule_needed", 0L));
                    return;
                }
                try {
                    if (K.a.a()) {
                        i7 = 570425344;
                    } else {
                        i7 = 536870912;
                    }
                    Intent intent = new Intent();
                    intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
                    intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i7);
                    if (Build.VERSION.SDK_INT >= 30) {
                        if (broadcast != null) {
                            broadcast.cancel();
                        }
                        historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                        if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                            for (int i16 = 0; i16 < historicalProcessExitReasons.size(); i16++) {
                                reason = I3.s.c(historicalProcessExitReasons.get(i16)).getReason();
                                if (reason == 10) {
                                    i6 = 0;
                                }
                            }
                        }
                        if (!z6) {
                            J0.n.c().a(new Throwable[0]);
                            K0.d.a(mVar.f1845l, mVar.f1846m, mVar.f1848o);
                            return;
                        }
                        return;
                    }
                    if (broadcast == null) {
                        b(context);
                        i6 = 0;
                    }
                    if (!z6) {
                    }
                } catch (IllegalArgumentException e4) {
                    e = e4;
                    i6 = 0;
                    J0.n.c().f(e);
                    J0.n.c().a(new Throwable[i6]);
                    mVar.c0();
                } catch (SecurityException e6) {
                    e = e6;
                    i6 = 0;
                    J0.n.c().f(e);
                    J0.n.c().a(new Throwable[i6]);
                    mVar.c0();
                }
                J0.n.c().a(new Throwable[i6]);
                mVar.c0();
            } catch (Throwable th2) {
                workDatabase_Impl2.j();
                eVar.c(a6);
                throw th2;
            }
        } finally {
            workDatabase.j();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean a6;
        K0.m mVar = this.f2870l;
        try {
            J0.b bVar = mVar.f1845l;
            bVar.getClass();
            boolean isEmpty = TextUtils.isEmpty(null);
            Context context = this.f2869k;
            if (isEmpty) {
                J0.n.c().a(new Throwable[0]);
                a6 = true;
            } else {
                a6 = i.a(context, bVar);
                J0.n.c().a(new Throwable[0]);
            }
            if (!a6) {
                return;
            }
            while (true) {
                K0.k.a(context);
                J0.n.c().a(new Throwable[0]);
                try {
                    a();
                    return;
                } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e) {
                    int i6 = this.f2871m + 1;
                    this.f2871m = i6;
                    if (i6 < 3) {
                        J0.n.c().a(e);
                        try {
                            Thread.sleep(this.f2871m * 300);
                        } catch (InterruptedException unused) {
                        }
                    } else {
                        J0.n.c().b(e);
                        IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e);
                        mVar.f1845l.getClass();
                        throw illegalStateException;
                    }
                }
            }
        } finally {
            mVar.b0();
        }
    }
}
