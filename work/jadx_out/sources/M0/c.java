package M0;

import J0.n;
import android.content.ComponentName;
import android.content.Context;
import androidx.work.impl.background.systemjob.SystemJobService;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f2094b = 0;

    /* renamed from: a, reason: collision with root package name */
    public final ComponentName f2095a;

    static {
        n.e("SystemJobInfoConverter");
    }

    public c(Context context) {
        this.f2095a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }
}
