package H3;

import E1.k;
import G1.j;
import W1.w;
import android.os.RemoteException;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.android.gms.internal.ads.InterfaceC0282Fa;
import com.google.android.gms.internal.ads.Qq;
import com.luutinhit.launcherios.customsettings.SettingsView;
import com.luutinhit.weather.WeatherActivity;
import java.lang.ref.WeakReference;
import u1.p;

/* loaded from: classes.dex */
public final class e extends p {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1510c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final Object f1511d;

    public e(f fVar) {
        this.f1511d = fVar;
    }

    @Override // u1.p
    public void a() {
        switch (this.f1510c) {
            case 0:
                return;
            case 1:
            default:
                return;
            case 2:
                int i6 = WeatherActivity.f20788g0;
                return;
        }
    }

    @Override // u1.p
    public final void b() {
        Object obj = this.f1511d;
        switch (this.f1510c) {
            case 0:
                SettingsView settingsView = ((f) obj).f1512c;
                settingsView.f20177l0 = null;
                settingsView.F();
                return;
            case 1:
                Qq qq = (Qq) ((j) obj);
                qq.getClass();
                w.b("#008 Must be called on the main UI thread.");
                k.d("Adapter called onAdClosed.");
                try {
                    ((InterfaceC0282Fa) qq.f9900l).c();
                    return;
                } catch (RemoteException e) {
                    k.i("#007 Could not call remote method.", e);
                    return;
                }
            default:
                int i6 = WeatherActivity.f20788g0;
                WeatherActivity weatherActivity = (WeatherActivity) ((WeakReference) obj).get();
                if (weatherActivity != null) {
                    weatherActivity.f0 = null;
                    if (!weatherActivity.isFinishing() && !weatherActivity.isDestroyed()) {
                        weatherActivity.U(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // u1.p
    public void d() {
        Object obj = this.f1511d;
        switch (this.f1510c) {
            case 0:
                SettingsView settingsView = ((f) obj).f1512c;
                settingsView.f20177l0 = null;
                settingsView.F();
                return;
            case 1:
            default:
                return;
            case 2:
                int i6 = WeatherActivity.f20788g0;
                WeatherActivity weatherActivity = (WeatherActivity) ((WeakReference) obj).get();
                if (weatherActivity != null) {
                    weatherActivity.f0 = null;
                    if (!weatherActivity.isFinishing() && !weatherActivity.isDestroyed()) {
                        weatherActivity.U(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // u1.p
    public void e() {
        switch (this.f1510c) {
            case 0:
                return;
            case 1:
            default:
                return;
            case 2:
                int i6 = WeatherActivity.f20788g0;
                return;
        }
    }

    @Override // u1.p
    public final void g() {
        switch (this.f1510c) {
            case 0:
                return;
            case 1:
                Qq qq = (Qq) ((j) this.f1511d);
                qq.getClass();
                w.b("#008 Must be called on the main UI thread.");
                k.d("Adapter called onAdOpened.");
                try {
                    ((InterfaceC0282Fa) qq.f9900l).p();
                    return;
                } catch (RemoteException e) {
                    k.i("#007 Could not call remote method.", e);
                    return;
                }
            default:
                int i6 = WeatherActivity.f20788g0;
                return;
        }
    }

    public e(AbstractAdViewAdapter abstractAdViewAdapter, j jVar) {
        this.f1511d = jVar;
    }

    public e(WeatherActivity weatherActivity) {
        this.f1511d = new WeakReference(weatherActivity);
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void j() {
    }
}
