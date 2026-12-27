package androidx.work.impl.constraints.trackers;

import J0.n;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;

/* loaded from: classes.dex */
public final class a extends c {
    static {
        n.e("BatteryChrgTracker");
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public final Object a() {
        int intExtra;
        Intent registerReceiver = this.f6649b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        boolean z5 = false;
        if (registerReceiver == null) {
            n.c().b(new Throwable[0]);
            return null;
        }
        if (Build.VERSION.SDK_INT < 23 ? registerReceiver.getIntExtra("plugged", 0) != 0 : !((intExtra = registerReceiver.getIntExtra("status", -1)) != 2 && intExtra != 5)) {
            z5 = true;
        }
        return Boolean.valueOf(z5);
    }

    @Override // androidx.work.impl.constraints.trackers.c
    public final IntentFilter f() {
        IntentFilter intentFilter = new IntentFilter();
        if (Build.VERSION.SDK_INT >= 23) {
            intentFilter.addAction("android.os.action.CHARGING");
            intentFilter.addAction("android.os.action.DISCHARGING");
            return intentFilter;
        }
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        return intentFilter;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0047, code lost:
    
        if (r4.equals("android.intent.action.ACTION_POWER_DISCONNECTED") == false) goto L7;
     */
    @Override // androidx.work.impl.constraints.trackers.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(Intent intent) {
        char c6 = 0;
        String action = intent.getAction();
        if (action != null) {
            n c7 = n.c();
            "Received ".concat(action);
            c7.a(new Throwable[0]);
            switch (action.hashCode()) {
                case -1886648615:
                    break;
                case -54942926:
                    if (action.equals("android.os.action.DISCHARGING")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 948344062:
                    if (action.equals("android.os.action.CHARGING")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1019184907:
                    if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
                case 0:
                    c(Boolean.FALSE);
                    return;
                case 1:
                    c(Boolean.FALSE);
                    return;
                case 2:
                    c(Boolean.TRUE);
                    return;
                case 3:
                    c(Boolean.TRUE);
                    return;
                default:
                    return;
            }
        }
    }
}
