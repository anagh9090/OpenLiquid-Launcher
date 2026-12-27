package com.google.android.gms.ads.internal.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzq extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        synchronized (E1.j.f1072b) {
            E1.j.f1073c = false;
            E1.j.f1074d = false;
            E1.k.h("Ad debug logging enablement is out of date.");
        }
        com.bumptech.glide.e.Z(context);
    }
}
