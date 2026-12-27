package D;

import android.app.job.JobParameters;
import android.app.job.JobWorkItem;
import android.content.Intent;

/* loaded from: classes.dex */
public final class m implements k {

    /* renamed from: a, reason: collision with root package name */
    public final JobWorkItem f782a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f783b;

    public m(n nVar, JobWorkItem jobWorkItem) {
        this.f783b = nVar;
        this.f782a = jobWorkItem;
    }

    @Override // D.k
    public final void a() {
        synchronized (this.f783b.f785b) {
            try {
                JobParameters jobParameters = this.f783b.f786c;
                if (jobParameters != null) {
                    jobParameters.completeWork(this.f782a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // D.k
    public final Intent getIntent() {
        Intent intent;
        intent = this.f782a.getIntent();
        return intent;
    }
}
