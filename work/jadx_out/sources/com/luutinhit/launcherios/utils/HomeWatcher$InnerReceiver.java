package com.luutinhit.launcherios.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
class HomeWatcher$InnerReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            String action = intent.getAction();
            if (action != null && action.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS") && intent.getStringExtra("reason") != null) {
                throw null;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
