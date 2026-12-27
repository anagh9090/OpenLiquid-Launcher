package M0;

import J0.n;
import K0.m;
import Q0.i;
import R0.f;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class d implements K0.c {

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f2096o = 0;

    /* renamed from: k, reason: collision with root package name */
    public final Context f2097k;

    /* renamed from: l, reason: collision with root package name */
    public final JobScheduler f2098l;

    /* renamed from: m, reason: collision with root package name */
    public final m f2099m;

    /* renamed from: n, reason: collision with root package name */
    public final c f2100n;

    static {
        n.e("SystemJobScheduler");
    }

    public d(Context context, m mVar) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        c cVar = new c(context);
        this.f2097k = context;
        this.f2099m = mVar;
        this.f2098l = jobScheduler;
        this.f2100n = cVar;
    }

    public static void a(JobScheduler jobScheduler, int i6) {
        try {
            jobScheduler.cancel(i6);
        } catch (Throwable th) {
            n c6 = n.c();
            String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i6));
            c6.b(th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0013 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList d(Context context, JobScheduler jobScheduler, String str) {
        String string;
        ArrayList e = e(context, jobScheduler);
        if (e == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        int size = e.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = e.get(i6);
            i6++;
            JobInfo jobInfo = (JobInfo) obj;
            PersistableBundle extras = jobInfo.getExtras();
            if (extras != null) {
                if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                    string = extras.getString("EXTRA_WORK_SPEC_ID");
                    if (!str.equals(string)) {
                        arrayList.add(Integer.valueOf(jobInfo.getId()));
                    }
                }
            }
            string = null;
            if (!str.equals(string)) {
            }
        }
        return arrayList;
    }

    public static ArrayList e(Context context, JobScheduler jobScheduler) {
        List<JobInfo> list;
        try {
            list = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            n.c().b(th);
            list = null;
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : list) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    @Override // K0.c
    public final void b(String str) {
        Context context = this.f2097k;
        JobScheduler jobScheduler = this.f2098l;
        ArrayList d6 = d(context, jobScheduler, str);
        if (d6 != null && !d6.isEmpty()) {
            int size = d6.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = d6.get(i6);
                i6++;
                a(jobScheduler, ((Integer) obj).intValue());
            }
            this.f2099m.f1846m.q().H(str);
        }
    }

    @Override // K0.c
    public final void c(i... iVarArr) {
        int x2;
        ArrayList d6;
        int x5;
        m mVar = this.f2099m;
        WorkDatabase workDatabase = mVar.f1846m;
        f fVar = new f(0, workDatabase);
        for (i iVar : iVarArr) {
            workDatabase.c();
            try {
                i h6 = workDatabase.t().h(iVar.f2676a);
                if (h6 == null) {
                    n.c().f(new Throwable[0]);
                    workDatabase.m();
                } else if (h6.f2677b != 1) {
                    n.c().f(new Throwable[0]);
                    workDatabase.m();
                } else {
                    Q0.d y5 = workDatabase.q().y(iVar.f2676a);
                    if (y5 != null) {
                        x2 = y5.f2669b;
                    } else {
                        mVar.f1845l.getClass();
                        x2 = fVar.x(mVar.f1845l.g);
                    }
                    if (y5 == null) {
                        mVar.f1846m.q().z(new Q0.d(iVar.f2676a, x2));
                    }
                    g(iVar, x2);
                    if (Build.VERSION.SDK_INT == 23 && (d6 = d(this.f2097k, this.f2098l, iVar.f2676a)) != null) {
                        int indexOf = d6.indexOf(Integer.valueOf(x2));
                        if (indexOf >= 0) {
                            d6.remove(indexOf);
                        }
                        if (!d6.isEmpty()) {
                            x5 = ((Integer) d6.get(0)).intValue();
                        } else {
                            mVar.f1845l.getClass();
                            x5 = fVar.x(mVar.f1845l.g);
                        }
                        g(iVar, x5);
                    }
                    workDatabase.m();
                }
            } finally {
                workDatabase.j();
            }
        }
    }

    @Override // K0.c
    public final boolean f() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x006f, code lost:
    
        if (r10 < 26) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(i iVar, int i6) {
        int i7;
        int i8;
        boolean z5;
        int i9;
        int i10;
        JobScheduler jobScheduler = this.f2098l;
        c cVar = this.f2100n;
        cVar.getClass();
        J0.c cVar2 = iVar.f2683j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", iVar.f2676a);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", iVar.c());
        JobInfo.Builder extras = new JobInfo.Builder(i6, cVar.f2095a).setRequiresCharging(cVar2.f1753b).setRequiresDeviceIdle(cVar2.f1754c).setExtras(persistableBundle);
        int i11 = cVar2.f1752a;
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 30 && i11 == 6) {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        } else {
            int a6 = u.f.a(i11);
            if (a6 != 0) {
                if (a6 != 1) {
                    if (a6 != 2) {
                        if (a6 != 3) {
                            i7 = 4;
                            if (a6 == 4) {
                            }
                            int i13 = c.f2094b;
                            n.c().a(new Throwable[0]);
                        } else {
                            if (i12 >= 24) {
                                i7 = 3;
                            }
                            int i132 = c.f2094b;
                            n.c().a(new Throwable[0]);
                        }
                    } else {
                        i7 = 2;
                    }
                }
                i7 = 1;
            } else {
                i7 = 0;
            }
            extras.setRequiredNetworkType(i7);
        }
        if (!cVar2.f1754c) {
            if (iVar.f2685l == 2) {
                i10 = 0;
            } else {
                i10 = 1;
            }
            i8 = 2;
            extras.setBackoffCriteria(iVar.f2686m, i10);
        } else {
            i8 = 2;
        }
        long max = Math.max(iVar.a() - System.currentTimeMillis(), 0L);
        if (i12 <= 28) {
            extras.setMinimumLatency(max);
        } else if (max > 0) {
            extras.setMinimumLatency(max);
        } else if (!iVar.f2690q) {
            extras.setImportantWhileForeground(true);
        }
        if (i12 >= 24 && cVar2.f1757h.f1760a.size() > 0) {
            Iterator it = cVar2.f1757h.f1760a.iterator();
            while (it.hasNext()) {
                J0.d dVar = (J0.d) it.next();
                boolean z6 = dVar.f1759b;
                B2.a.l();
                extras.addTriggerContentUri(B2.a.b(dVar.f1758a, z6 ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(cVar2.f1756f);
            extras.setTriggerContentMaxDelay(cVar2.g);
        }
        extras.setPersisted(false);
        if (Build.VERSION.SDK_INT >= 26) {
            extras.setRequiresBatteryNotLow(cVar2.f1755d);
            extras.setRequiresStorageNotLow(cVar2.e);
        }
        if (iVar.f2684k > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (K.a.a() && iVar.f2690q && !z5) {
            extras.setExpedited(true);
        }
        JobInfo build = extras.build();
        n.c().a(new Throwable[0]);
        try {
            if (jobScheduler.schedule(build) == 0) {
                n.c().f(new Throwable[0]);
                if (iVar.f2690q && iVar.f2691r == 1) {
                    iVar.f2690q = false;
                    n.c().a(new Throwable[0]);
                    g(iVar, i6);
                }
            }
        } catch (IllegalStateException e) {
            ArrayList e4 = e(this.f2097k, jobScheduler);
            if (e4 != null) {
                i9 = e4.size();
            } else {
                i9 = 0;
            }
            Locale locale = Locale.getDefault();
            Integer valueOf = Integer.valueOf(i9);
            m mVar = this.f2099m;
            Integer valueOf2 = Integer.valueOf(mVar.f1846m.t().d().size());
            J0.b bVar = mVar.f1845l;
            int i14 = Build.VERSION.SDK_INT;
            int i15 = bVar.f1750h;
            if (i14 == 23) {
                i15 /= i8;
            }
            Integer valueOf3 = Integer.valueOf(i15);
            Object[] objArr = new Object[3];
            objArr[0] = valueOf;
            objArr[1] = valueOf2;
            objArr[i8] = valueOf3;
            String format = String.format(locale, "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", objArr);
            n.c().b(new Throwable[0]);
            throw new IllegalStateException(format, e);
        } catch (Throwable th) {
            n c6 = n.c();
            iVar.toString();
            c6.b(th);
        }
    }
}
