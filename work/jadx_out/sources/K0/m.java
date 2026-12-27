package K0;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.background.systemjob.SystemJobService;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import x0.C2230j;

/* loaded from: classes.dex */
public final class m extends e5.b {

    /* renamed from: t, reason: collision with root package name */
    public static m f1841t;

    /* renamed from: u, reason: collision with root package name */
    public static m f1842u;

    /* renamed from: v, reason: collision with root package name */
    public static final Object f1843v;

    /* renamed from: k, reason: collision with root package name */
    public final Context f1844k;

    /* renamed from: l, reason: collision with root package name */
    public final J0.b f1845l;

    /* renamed from: m, reason: collision with root package name */
    public final WorkDatabase f1846m;

    /* renamed from: n, reason: collision with root package name */
    public final g2.e f1847n;

    /* renamed from: o, reason: collision with root package name */
    public final List f1848o;

    /* renamed from: p, reason: collision with root package name */
    public final b f1849p;

    /* renamed from: q, reason: collision with root package name */
    public final f5.h f1850q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f1851r;

    /* renamed from: s, reason: collision with root package name */
    public BroadcastReceiver.PendingResult f1852s;

    static {
        J0.n.e("WorkManagerImpl");
        f1841t = null;
        f1842u = null;
        f1843v = new Object();
    }

    public m(Context context, J0.b bVar, g2.e eVar) {
        s0.l p5;
        c cVar;
        boolean isDeviceProtectedStorage;
        int i6 = 0;
        boolean z5 = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        Context applicationContext = context.getApplicationContext();
        R0.j jVar = (R0.j) eVar.f21497l;
        int i7 = WorkDatabase.f6594l;
        c cVar2 = null;
        if (z5) {
            I4.d.e(applicationContext, "context");
            p5 = new s0.l(applicationContext, WorkDatabase.class, null);
            p5.f23947j = true;
        } else {
            String[] strArr = k.f1838a;
            p5 = e5.b.p(applicationContext, WorkDatabase.class, "androidx.work.workdb");
            p5.f23946i = new f(applicationContext, i6);
        }
        I4.d.e(jVar, "executor");
        p5.g = jVar;
        p5.f23943d.add(new Object());
        p5.a(j.f1833a);
        p5.a(new i(applicationContext, 2, 3));
        p5.a(j.f1834b);
        p5.a(j.f1835c);
        p5.a(new i(applicationContext, 5, 6));
        p5.a(j.f1836d);
        p5.a(j.e);
        p5.a(j.f1837f);
        p5.a(new i(applicationContext));
        p5.a(new i(applicationContext, 10, 11));
        p5.a(j.g);
        p5.f23949l = false;
        p5.f23950m = true;
        WorkDatabase workDatabase = (WorkDatabase) p5.b();
        Context applicationContext2 = context.getApplicationContext();
        J0.n nVar = new J0.n(bVar.f1749f, 0);
        synchronized (J0.n.class) {
            J0.n.f1770m = nVar;
        }
        int i8 = Build.VERSION.SDK_INT;
        int i9 = d.f1822a;
        if (i8 >= 23) {
            cVar = new M0.d(applicationContext2, this);
            R0.g.a(applicationContext2, SystemJobService.class, true);
            J0.n.c().a(new Throwable[0]);
        } else {
            try {
                c cVar3 = (c) Class.forName("androidx.work.impl.background.gcm.GcmScheduler").getConstructor(Context.class).newInstance(applicationContext2);
                J0.n.c().a(new Throwable[0]);
                cVar2 = cVar3;
            } catch (Throwable th) {
                J0.n.c().a(th);
            }
            if (cVar2 == null) {
                cVar = new androidx.work.impl.background.systemalarm.h(applicationContext2);
                R0.g.a(applicationContext2, SystemAlarmService.class, true);
                J0.n.c().a(new Throwable[0]);
            } else {
                cVar = cVar2;
            }
        }
        List asList = Arrays.asList(cVar, new L0.b(applicationContext2, bVar, eVar, this));
        b bVar2 = new b(context, bVar, eVar, workDatabase, asList);
        Context applicationContext3 = context.getApplicationContext();
        this.f1844k = applicationContext3;
        this.f1845l = bVar;
        this.f1847n = eVar;
        this.f1846m = workDatabase;
        this.f1848o = asList;
        this.f1849p = bVar2;
        this.f1850q = new f5.h(16, workDatabase);
        this.f1851r = false;
        if (Build.VERSION.SDK_INT >= 24) {
            isDeviceProtectedStorage = applicationContext3.isDeviceProtectedStorage();
            if (isDeviceProtectedStorage) {
                throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
            }
        }
        this.f1847n.o(new R0.e(applicationContext3, this));
    }

    public static m Y() {
        synchronized (f1843v) {
            try {
                m mVar = f1841t;
                if (mVar != null) {
                    return mVar;
                }
                return f1842u;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static m Z(Context context) {
        m Y5;
        synchronized (f1843v) {
            try {
                Y5 = Y();
                if (Y5 == null) {
                    context.getApplicationContext();
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Y5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
    
        r4 = r4.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        if (K0.m.f1842u != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        K0.m.f1842u = new K0.m(r4, r5, new g2.e(r5.f1746b));
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        K0.m.f1841t = K0.m.f1842u;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a0(Context context, J0.b bVar) {
        synchronized (f1843v) {
            try {
                m mVar = f1841t;
                if (mVar != null && f1842u != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
            } finally {
            }
        }
    }

    public final void b0() {
        synchronized (f1843v) {
            try {
                this.f1851r = true;
                BroadcastReceiver.PendingResult pendingResult = this.f1852s;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f1852s = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c0() {
        ArrayList e;
        WorkDatabase workDatabase = this.f1846m;
        if (Build.VERSION.SDK_INT >= 23) {
            Context context = this.f1844k;
            int i6 = M0.d.f2096o;
            JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
            if (jobScheduler != null && (e = M0.d.e(context, jobScheduler)) != null && !e.isEmpty()) {
                int size = e.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = e.get(i7);
                    i7++;
                    M0.d.a(jobScheduler, ((JobInfo) obj).getId());
                }
            }
        }
        Q0.j t5 = workDatabase.t();
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) t5.f2692a;
        workDatabase_Impl.b();
        Q0.e eVar = (Q0.e) t5.f2698i;
        C2230j a6 = eVar.a();
        workDatabase_Impl.c();
        try {
            a6.c();
            workDatabase_Impl.m();
            workDatabase_Impl.j();
            eVar.c(a6);
            d.a(this.f1845l, workDatabase, this.f1848o);
        } catch (Throwable th) {
            workDatabase_Impl.j();
            eVar.c(a6);
            throw th;
        }
    }

    public final void d0(String str, g2.e eVar) {
        g2.e eVar2 = this.f1847n;
        B3.g gVar = new B3.g(10);
        gVar.f558l = this;
        gVar.f559m = str;
        gVar.f560n = eVar;
        eVar2.o(gVar);
    }

    public final void e0(String str) {
        this.f1847n.o(new R0.k(this, str, false));
    }
}
