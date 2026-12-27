package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzol extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0363Sb f16021a;

    public /* synthetic */ zzol(C0363Sb c0363Sb) {
        this.f16021a = c0363Sb;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (!isInitialStickyBroadcast()) {
            C0363Sb c0363Sb = this.f16021a;
            c0363Sb.j(UD.c(context, intent, (C0946mB) c0363Sb.f10136s, (YD) c0363Sb.f10135r));
        }
    }
}
