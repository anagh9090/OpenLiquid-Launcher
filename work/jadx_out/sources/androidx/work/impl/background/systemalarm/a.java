package androidx.work.impl.background.systemalarm;

import J0.n;
import K0.m;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.WorkDatabase;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f6607a = 0;

    static {
        n.e("Alarms");
    }

    public static void a(int i6, Context context, String str) {
        int i7;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        Intent b2 = b.b(context, str);
        if (Build.VERSION.SDK_INT >= 23) {
            i7 = 603979776;
        } else {
            i7 = 536870912;
        }
        PendingIntent service = PendingIntent.getService(context, i6, b2, i7);
        if (service != null && alarmManager != null) {
            n.c().a(new Throwable[0]);
            alarmManager.cancel(service);
        }
    }

    public static void b(Context context, m mVar, String str, long j6) {
        int i6;
        WorkDatabase workDatabase = mVar.f1846m;
        g2.e q5 = workDatabase.q();
        Q0.d y5 = q5.y(str);
        if (y5 != null) {
            a(y5.f2669b, context, str);
            c(context, str, y5.f2669b, j6);
            return;
        }
        synchronized (R0.f.class) {
            workDatabase.c();
            try {
                Long E5 = workDatabase.p().E("next_alarm_manager_id");
                int i7 = 0;
                if (E5 != null) {
                    i6 = E5.intValue();
                } else {
                    i6 = 0;
                }
                if (i6 != Integer.MAX_VALUE) {
                    i7 = i6 + 1;
                }
                workDatabase.p().K(new Q0.c("next_alarm_manager_id", i7));
                workDatabase.m();
                workDatabase.j();
            } catch (Throwable th) {
                workDatabase.j();
                throw th;
            }
        }
        q5.z(new Q0.d(str, i6));
        c(context, str, i6, j6);
    }

    public static void c(Context context, String str, int i6, long j6) {
        int i7;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (Build.VERSION.SDK_INT >= 23) {
            i7 = 201326592;
        } else {
            i7 = 134217728;
        }
        PendingIntent service = PendingIntent.getService(context, i6, b.b(context, str), i7);
        if (alarmManager != null) {
            alarmManager.setExact(0, j6, service);
        }
    }
}
