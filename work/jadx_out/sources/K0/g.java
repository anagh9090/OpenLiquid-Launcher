package K0;

import androidx.work.impl.WorkDatabase;
import x0.C2223c;

/* loaded from: classes.dex */
public final class g {
    public static void a(C2223c c2223c) {
        c2223c.a();
        try {
            int i6 = WorkDatabase.f6594l;
            c2223c.l("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < " + (System.currentTimeMillis() - WorkDatabase.f6593k) + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
            c2223c.C();
        } finally {
            c2223c.j();
        }
    }
}
