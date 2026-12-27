package com.google.android.gms.ads.internal.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
final class zzs extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J f7078a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean equals = "android.intent.action.USER_PRESENT".equals(intent.getAction());
        J j6 = this.f7078a;
        if (equals) {
            j6.e = true;
        } else if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
            j6.e = false;
        }
    }
}
