package androidx.work.impl.constraints.trackers;

import J0.n;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.google.android.gms.internal.ads.C1394wd;
import com.google.android.gms.internal.ads.O4;
import com.luutinhit.launcherios.activity.T;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import java.util.Objects;
import s1.m;

/* loaded from: classes.dex */
public final class e extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6652a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6653b;

    public /* synthetic */ e(int i6, Object obj) {
        this.f6652a = i6;
        this.f6653b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        switch (this.f6652a) {
            case 1:
                m.f().post(new A1.g(this, true, 2));
                return;
            case 2:
            default:
                super.onAvailable(network);
                return;
            case 3:
                ((C1394wd) this.f6653b).f15166o.set(true);
                return;
            case 4:
                if (!((WallpaperActivity) this.f6653b).f20014x0) {
                    WallpaperActivity wallpaperActivity = (WallpaperActivity) this.f6653b;
                    if (!wallpaperActivity.f20013w0) {
                        wallpaperActivity.f20004n0.post(new T(4, this));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.f6652a) {
            case 0:
                n c6 = n.c();
                int i6 = f.f6654j;
                Objects.toString(networkCapabilities);
                c6.a(new Throwable[0]);
                f fVar = (f) this.f6653b;
                fVar.c(fVar.f());
                return;
            case 1:
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                return;
            case 2:
                synchronized (O4.class) {
                    ((O4) this.f6653b).f9559l = networkCapabilities;
                }
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        boolean z5 = false;
        switch (this.f6652a) {
            case 0:
                n c6 = n.c();
                int i6 = f.f6654j;
                c6.a(new Throwable[0]);
                f fVar = (f) this.f6653b;
                fVar.c(fVar.f());
                return;
            case 1:
                m.f().post(new A1.g(this, z5, 2));
                return;
            case 2:
                synchronized (O4.class) {
                    ((O4) this.f6653b).f9559l = null;
                }
                return;
            case 3:
                ((C1394wd) this.f6653b).f15166o.set(false);
                return;
            default:
                super.onLost(network);
                return;
        }
    }
}
