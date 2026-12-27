package D;

import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.Intent;
import androidx.core.app.JobIntentService;

/* loaded from: classes.dex */
public final class n extends JobServiceEngine {

    /* renamed from: a, reason: collision with root package name */
    public final JobIntentService f784a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f785b;

    /* renamed from: c, reason: collision with root package name */
    public JobParameters f786c;

    public n(JobIntentService jobIntentService) {
        super(jobIntentService);
        this.f785b = new Object();
        this.f784a = jobIntentService;
    }

    public final m a() {
        JobWorkItem dequeueWork;
        Intent intent;
        synchronized (this.f785b) {
            JobParameters jobParameters = this.f786c;
            if (jobParameters != null) {
                dequeueWork = jobParameters.dequeueWork();
                if (dequeueWork != null) {
                    intent = dequeueWork.getIntent();
                    intent.setExtrasClassLoader(this.f784a.getClassLoader());
                    return new m(this, dequeueWork);
                }
                return null;
            }
            return null;
        }
    }

    @Override // android.app.job.JobServiceEngine
    public final boolean onStartJob(JobParameters jobParameters) {
        this.f786c = jobParameters;
        this.f784a.a(false);
        return true;
    }

    @Override // android.app.job.JobServiceEngine
    public final boolean onStopJob(JobParameters jobParameters) {
        A1.o oVar = this.f784a.f5878m;
        if (oVar != null) {
            oVar.cancel(false);
        }
        synchronized (this.f785b) {
            this.f786c = null;
        }
        return true;
    }
}
