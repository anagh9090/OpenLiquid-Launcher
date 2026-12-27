package com.bumptech.glide.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.util.Log;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class v implements t {

    /* renamed from: q, reason: collision with root package name */
    public static final Executor f6877q = AsyncTask.SERIAL_EXECUTOR;

    /* renamed from: k, reason: collision with root package name */
    public final Context f6878k;

    /* renamed from: l, reason: collision with root package name */
    public final s f6879l;

    /* renamed from: m, reason: collision with root package name */
    public final Z0.l f6880m;

    /* renamed from: n, reason: collision with root package name */
    public volatile boolean f6881n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f6882o;

    /* renamed from: p, reason: collision with root package name */
    public final BroadcastReceiver f6883p = new BroadcastReceiver() { // from class: com.bumptech.glide.manager.SingletonConnectivityReceiver$FrameworkConnectivityMonitorPreApi24$1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            v vVar = v.this;
            vVar.getClass();
            v.f6877q.execute(new u(vVar, 2));
        }
    };

    public v(Context context, Z0.l lVar, s sVar) {
        this.f6878k = context.getApplicationContext();
        this.f6880m = lVar;
        this.f6879l = sVar;
    }

    @Override // com.bumptech.glide.manager.t
    public final void a() {
        f6877q.execute(new u(this, 1));
    }

    @Override // com.bumptech.glide.manager.t
    public final boolean b() {
        f6877q.execute(new u(this, 0));
        return true;
    }

    public final boolean c() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f6880m.get()).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return false;
            }
            return true;
        } catch (RuntimeException unused) {
            Log.isLoggable("ConnectivityMonitor", 5);
            return true;
        }
    }
}
