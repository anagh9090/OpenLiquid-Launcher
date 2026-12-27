package D;

import android.content.Intent;
import androidx.core.app.JobIntentService;

/* loaded from: classes.dex */
public final class j implements k {

    /* renamed from: a, reason: collision with root package name */
    public final Intent f779a;

    /* renamed from: b, reason: collision with root package name */
    public final int f780b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JobIntentService f781c;

    public j(JobIntentService jobIntentService, Intent intent, int i6) {
        this.f781c = jobIntentService;
        this.f779a = intent;
        this.f780b = i6;
    }

    @Override // D.k
    public final void a() {
        this.f781c.stopSelf(this.f780b);
    }

    @Override // D.k
    public final Intent getIntent() {
        return this.f779a;
    }
}
