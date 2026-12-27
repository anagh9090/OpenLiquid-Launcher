package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* loaded from: classes.dex */
final class zzavv extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewOnAttachStateChangeListenerC0460b5 f16014a;

    public zzavv(ViewOnAttachStateChangeListenerC0460b5 viewOnAttachStateChangeListenerC0460b5) {
        this.f16014a = viewOnAttachStateChangeListenerC0460b5;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Handler handler = ViewOnAttachStateChangeListenerC0460b5.f11423w;
        this.f16014a.c();
    }
}
