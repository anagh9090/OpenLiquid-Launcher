package androidx.work.impl.constraints.trackers;

import J0.n;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* loaded from: classes.dex */
public abstract class c extends d {
    public final BroadcastReceiver g;

    static {
        n.e("BrdcstRcvrCnstrntTrckr");
    }

    public c(Context context, T0.a aVar) {
        super(context, aVar);
        this.g = new BroadcastReceiver() { // from class: androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if (intent != null) {
                    c.this.g(intent);
                }
            }
        };
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public final void d() {
        n c6 = n.c();
        getClass().getSimpleName().concat(": registering receiver");
        c6.a(new Throwable[0]);
        this.f6649b.registerReceiver(this.g, f());
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public final void e() {
        n c6 = n.c();
        getClass().getSimpleName().concat(": unregistering receiver");
        c6.a(new Throwable[0]);
        this.f6649b.unregisterReceiver(this.g);
    }

    public abstract IntentFilter f();

    public abstract void g(Intent intent);
}
