package androidx.work.impl.background.systemalarm;

import J0.n;
import K0.m;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    static {
        n.e("RescheduleReceiver");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        n c6 = n.c();
        String.format("Received intent %s", intent);
        c6.a(new Throwable[0]);
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                m Z5 = m.Z(context);
                BroadcastReceiver.PendingResult goAsync = goAsync();
                synchronized (m.f1843v) {
                    try {
                        Z5.f1852s = goAsync;
                        if (Z5.f1851r) {
                            goAsync.finish();
                            Z5.f1852s = null;
                        }
                    } finally {
                    }
                }
                return;
            } catch (IllegalStateException e) {
                n.c().b(e);
                return;
            }
        }
        int i6 = b.f6608n;
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_RESCHEDULE");
        context.startService(intent2);
    }
}
