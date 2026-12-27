package androidx.work.impl.constraints.trackers;

import J0.n;
import android.content.Intent;
import android.content.IntentFilter;

/* loaded from: classes.dex */
public final class g extends c {
    static {
        n.e("StorageNotLowTracker");
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public final Object a() {
        Intent registerReceiver = this.f6649b.registerReceiver(null, f());
        if (registerReceiver != null && registerReceiver.getAction() != null) {
            String action = registerReceiver.getAction();
            action.getClass();
            if (!action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                if (!action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                    return null;
                }
                return Boolean.TRUE;
            }
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }

    @Override // androidx.work.impl.constraints.trackers.c
    public final IntentFilter f() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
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
            if (!action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                if (!action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                    return;
                }
                c(Boolean.TRUE);
                return;
            }
            c(Boolean.FALSE);
        }
    }
}
