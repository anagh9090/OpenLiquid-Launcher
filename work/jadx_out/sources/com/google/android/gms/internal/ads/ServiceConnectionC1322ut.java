package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* renamed from: com.google.android.gms.internal.ads.ut, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ServiceConnectionC1322ut implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0363Sb f14907a;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C0363Sb c0363Sb = this.f14907a;
        ((Gw) c0363Sb.f10131n).d("LmdServiceConnectionManager.onServiceConnected(%s)", componentName);
        c0363Sb.m(new Ym(12, this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C0363Sb c0363Sb = this.f14907a;
        ((Gw) c0363Sb.f10131n).d("LmdServiceConnectionManager.onServiceDisconnected(%s)", componentName);
        c0363Sb.m(new RunnableC0746hm(15, this));
    }
}
