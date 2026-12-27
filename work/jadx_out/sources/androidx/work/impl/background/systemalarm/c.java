package androidx.work.impl.background.systemalarm;

import J0.n;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.ConstraintProxy;

/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Intent f6612k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f6613l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ BroadcastReceiver.PendingResult f6614m;

    public c(BroadcastReceiver.PendingResult pendingResult, Context context, Intent intent) {
        this.f6612k = intent;
        this.f6613l = context;
        this.f6614m = pendingResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BroadcastReceiver.PendingResult pendingResult = this.f6614m;
        Context context = this.f6613l;
        Intent intent = this.f6612k;
        try {
            boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
            boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
            boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
            boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
            n c6 = n.c();
            int i6 = ConstraintProxyUpdateReceiver.f6604a;
            c6.a(new Throwable[0]);
            R0.g.a(context, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
            R0.g.a(context, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
            R0.g.a(context, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
            R0.g.a(context, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
        } finally {
            pendingResult.finish();
        }
    }
}
