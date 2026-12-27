package androidx.work.impl.diagnostics;

import J0.n;
import K0.m;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import g2.e;

/* loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    static {
        n.e("DiagnosticsRcvr");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            n.c().a(new Throwable[0]);
            try {
                m.Z(context).r(new e(DiagnosticsWorker.class).l());
            } catch (IllegalStateException e) {
                n.c().b(e);
            }
        }
    }
}
