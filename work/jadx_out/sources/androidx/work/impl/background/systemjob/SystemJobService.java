package androidx.work.impl.background.systemjob;

import J0.n;
import K0.a;
import K0.m;
import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import g2.e;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public class SystemJobService extends JobService implements a {

    /* renamed from: k, reason: collision with root package name */
    public m f6643k;

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f6644l = new HashMap();

    static {
        n.e("SystemJobService");
    }

    @Override // K0.a
    public final void a(String str, boolean z5) {
        JobParameters jobParameters;
        n.c().a(new Throwable[0]);
        synchronized (this.f6644l) {
            jobParameters = (JobParameters) this.f6644l.remove(str);
        }
        if (jobParameters != null) {
            jobFinished(jobParameters, z5);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            m Z5 = m.Z(getApplicationContext());
            this.f6643k = Z5;
            Z5.f1849p.b(this);
        } catch (IllegalStateException unused) {
            if (Application.class.equals(getApplication().getClass())) {
                n.c().f(new Throwable[0]);
                return;
            }
            throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        m mVar = this.f6643k;
        if (mVar != null) {
            mVar.f1849p.f(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    @Override // android.app.job.JobService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onStartJob(JobParameters jobParameters) {
        String str;
        Uri[] triggeredContentUris;
        String[] triggeredContentAuthorities;
        Network network;
        String[] triggeredContentAuthorities2;
        Uri[] triggeredContentUris2;
        PersistableBundle extras;
        if (this.f6643k == null) {
            n.c().a(new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        e eVar = null;
        try {
            extras = jobParameters.getExtras();
        } catch (NullPointerException unused) {
        }
        if (extras != null && extras.containsKey("EXTRA_WORK_SPEC_ID")) {
            str = extras.getString("EXTRA_WORK_SPEC_ID");
            if (!TextUtils.isEmpty(str)) {
                n.c().b(new Throwable[0]);
                return false;
            }
            synchronized (this.f6644l) {
                try {
                    if (this.f6644l.containsKey(str)) {
                        n.c().a(new Throwable[0]);
                        return false;
                    }
                    n.c().a(new Throwable[0]);
                    this.f6644l.put(str, jobParameters);
                    int i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 24) {
                        eVar = new e(3);
                        triggeredContentUris = jobParameters.getTriggeredContentUris();
                        if (triggeredContentUris != null) {
                            triggeredContentUris2 = jobParameters.getTriggeredContentUris();
                            eVar.f21498m = Arrays.asList(triggeredContentUris2);
                        }
                        triggeredContentAuthorities = jobParameters.getTriggeredContentAuthorities();
                        if (triggeredContentAuthorities != null) {
                            triggeredContentAuthorities2 = jobParameters.getTriggeredContentAuthorities();
                            eVar.f21497l = Arrays.asList(triggeredContentAuthorities2);
                        }
                        if (i6 >= 28) {
                            network = jobParameters.getNetwork();
                            eVar.f21499n = network;
                        }
                    }
                    this.f6643k.d0(str, eVar);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        str = null;
        if (!TextUtils.isEmpty(str)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    @Override // android.app.job.JobService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onStopJob(JobParameters jobParameters) {
        String str;
        PersistableBundle extras;
        if (this.f6643k == null) {
            n.c().a(new Throwable[0]);
            return true;
        }
        try {
            extras = jobParameters.getExtras();
        } catch (NullPointerException unused) {
        }
        if (extras != null && extras.containsKey("EXTRA_WORK_SPEC_ID")) {
            str = extras.getString("EXTRA_WORK_SPEC_ID");
            if (!TextUtils.isEmpty(str)) {
                n.c().b(new Throwable[0]);
                return false;
            }
            n.c().a(new Throwable[0]);
            synchronized (this.f6644l) {
                this.f6644l.remove(str);
            }
            this.f6643k.e0(str);
            return !this.f6643k.f1849p.d(str);
        }
        str = null;
        if (!TextUtils.isEmpty(str)) {
        }
    }
}
