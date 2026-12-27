package androidx.work.impl.constraints.trackers;

import J0.n;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;

/* loaded from: classes.dex */
public final class f extends d {

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f6654j = 0;
    public final ConnectivityManager g;

    /* renamed from: h, reason: collision with root package name */
    public final e f6655h;

    /* renamed from: i, reason: collision with root package name */
    public final NetworkStateTracker$NetworkStateBroadcastReceiver f6656i;

    static {
        n.e("NetworkStateTracker");
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [androidx.work.impl.constraints.trackers.NetworkStateTracker$NetworkStateBroadcastReceiver] */
    public f(Context context, T0.a aVar) {
        super(context, aVar);
        this.g = (ConnectivityManager) this.f6649b.getSystemService("connectivity");
        if (Build.VERSION.SDK_INT >= 24) {
            this.f6655h = new e(0, this);
        } else {
            this.f6656i = new BroadcastReceiver() { // from class: androidx.work.impl.constraints.trackers.NetworkStateTracker$NetworkStateBroadcastReceiver
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context2, Intent intent) {
                    if (intent != null && intent.getAction() != null && intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                        n c6 = n.c();
                        int i6 = f.f6654j;
                        c6.a(new Throwable[0]);
                        f fVar = f.this;
                        fVar.c(fVar.f());
                    }
                }
            };
        }
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public final Object a() {
        return f();
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public final void d() {
        boolean z5;
        if (Build.VERSION.SDK_INT >= 24) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            try {
                n.c().a(new Throwable[0]);
                this.g.registerDefaultNetworkCallback(this.f6655h);
                return;
            } catch (IllegalArgumentException | SecurityException e) {
                n.c().b(e);
                return;
            }
        }
        n.c().a(new Throwable[0]);
        this.f6649b.registerReceiver(this.f6656i, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    @Override // androidx.work.impl.constraints.trackers.d
    public final void e() {
        boolean z5;
        if (Build.VERSION.SDK_INT >= 24) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            try {
                n.c().a(new Throwable[0]);
                this.g.unregisterNetworkCallback(this.f6655h);
                return;
            } catch (IllegalArgumentException | SecurityException e) {
                n.c().b(e);
                return;
            }
        }
        n.c().a(new Throwable[0]);
        this.f6649b.unregisterReceiver(this.f6656i);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [N0.a, java.lang.Object] */
    public final N0.a f() {
        boolean z5;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        boolean z6;
        ConnectivityManager connectivityManager = this.g;
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z7 = false;
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                activeNetwork = connectivityManager.getActiveNetwork();
                networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            } catch (SecurityException e) {
                n.c().b(e);
            }
            if (networkCapabilities != null) {
                if (networkCapabilities.hasCapability(16)) {
                    z6 = true;
                    boolean isActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
                    if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
                        z7 = true;
                    }
                    ?? obj = new Object();
                    obj.f2169a = z5;
                    obj.f2170b = z6;
                    obj.f2171c = isActiveNetworkMetered;
                    obj.f2172d = z7;
                    return obj;
                }
            }
        }
        z6 = false;
        boolean isActiveNetworkMetered2 = connectivityManager.isActiveNetworkMetered();
        if (activeNetworkInfo != null) {
            z7 = true;
        }
        ?? obj2 = new Object();
        obj2.f2169a = z5;
        obj2.f2170b = z6;
        obj2.f2171c = isActiveNetworkMetered2;
        obj2.f2172d = z7;
        return obj2;
    }
}
