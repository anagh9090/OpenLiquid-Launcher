package androidx.work.impl.constraints.trackers;

import J0.n;
import android.content.Intent;
import android.content.IntentFilter;

/* loaded from: classes.dex */
public final class b extends c {
    static {
        n.e("BatteryNotLowTracker");
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public final Object a() {
        Intent registerReceiver = this.f6649b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        boolean z5 = false;
        if (registerReceiver == null) {
            n.c().b(new Throwable[0]);
            return null;
        }
        float intExtra = registerReceiver.getIntExtra("level", -1) / registerReceiver.getIntExtra("scale", -1);
        if (registerReceiver.getIntExtra("status", -1) == 1 || intExtra > 0.15f) {
            z5 = true;
        }
        return Boolean.valueOf(z5);
    }

    @Override // androidx.work.impl.constraints.trackers.c
    public final IntentFilter f() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        return intentFilter;
    }

    @Override // androidx.work.impl.constraints.trackers.c
    public final void g(Intent intent) {
        if (intent.getAction() != null) {
            n c6 = n.c();
            intent.getAction();
            c6.a(new Throwable[0]);
            String action = intent.getAction();
            action.getClass();
            if (!action.equals("android.intent.action.BATTERY_OKAY")) {
                if (!action.equals("android.intent.action.BATTERY_LOW")) {
                    return;
                }
                c(Boolean.FALSE);
                return;
            }
            c(Boolean.TRUE);
        }
    }
}
