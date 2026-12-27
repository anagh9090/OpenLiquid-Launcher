package com.bumptech.glide.manager;

import android.content.IntentFilter;
import android.util.Log;

/* loaded from: classes.dex */
public final class u implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6875k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ v f6876l;

    public /* synthetic */ u(v vVar, int i6) {
        this.f6875k = i6;
        this.f6876l = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6875k) {
            case 0:
                v vVar = this.f6876l;
                vVar.f6881n = vVar.c();
                try {
                    v vVar2 = this.f6876l;
                    vVar2.f6878k.registerReceiver(vVar2.f6883p, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    this.f6876l.f6882o = true;
                    return;
                } catch (SecurityException unused) {
                    Log.isLoggable("ConnectivityMonitor", 5);
                    this.f6876l.f6882o = false;
                    return;
                }
            case 1:
                if (this.f6876l.f6882o) {
                    this.f6876l.f6882o = false;
                    v vVar3 = this.f6876l;
                    vVar3.f6878k.unregisterReceiver(vVar3.f6883p);
                    return;
                }
                return;
            default:
                boolean z5 = this.f6876l.f6881n;
                v vVar4 = this.f6876l;
                vVar4.f6881n = vVar4.c();
                if (z5 != this.f6876l.f6881n) {
                    if (Log.isLoggable("ConnectivityMonitor", 3)) {
                        boolean z6 = this.f6876l.f6881n;
                    }
                    v vVar5 = this.f6876l;
                    s1.m.f().post(new A1.g(vVar5, vVar5.f6881n, 3));
                    return;
                }
                return;
        }
    }
}
