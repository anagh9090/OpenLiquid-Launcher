package K0;

import android.content.Context;
import android.content.SharedPreferences;
import t0.AbstractC2121a;
import x0.C2223c;

/* loaded from: classes.dex */
public final class i extends AbstractC2121a {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1831c = 1;

    /* renamed from: d, reason: collision with root package name */
    public final Context f1832d;

    public i(Context context, int i6, int i7) {
        super(i6, i7);
        this.f1832d = context;
    }

    @Override // t0.AbstractC2121a
    public final void a(C2223c c2223c) {
        Context context = this.f1832d;
        switch (this.f1831c) {
            case 0:
                if (this.f24101b >= 10) {
                    c2223c.p(new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    context.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                c2223c.l("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j6 = 0;
                    long j7 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    if (sharedPreferences.getBoolean("reschedule_needed", false)) {
                        j6 = 1;
                    }
                    c2223c.a();
                    try {
                        c2223c.p(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j7)});
                        c2223c.p(new Object[]{"reschedule_needed", Long.valueOf(j6)});
                        sharedPreferences.edit().clear().apply();
                        c2223c.C();
                    } finally {
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i6 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i7 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    c2223c.a();
                    try {
                        c2223c.p(new Object[]{"next_job_scheduler_id", Integer.valueOf(i6)});
                        c2223c.p(new Object[]{"next_alarm_manager_id", Integer.valueOf(i7)});
                        sharedPreferences2.edit().clear().apply();
                        c2223c.C();
                        return;
                    } finally {
                    }
                }
                return;
        }
    }

    public i(Context context) {
        super(9, 10);
        this.f1832d = context;
    }
}
