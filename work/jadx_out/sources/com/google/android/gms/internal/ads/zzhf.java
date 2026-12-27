package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;

/* loaded from: classes.dex */
final class zzhf extends BroadcastReceiver implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final Handler f16020k;

    public zzhf(HC hc, Handler handler, GC gc) {
        this.f16020k = handler;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.f16020k.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}
