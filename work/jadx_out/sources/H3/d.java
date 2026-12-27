package H3;

import B3.l;
import com.luutinhit.launcherios.MainActivity;
import com.luutinhit.launcherios.customsettings.SettingsView;
import com.luutinhit.weather.WeatherActivity;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final /* synthetic */ class d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1508a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1509b;

    public /* synthetic */ d(int i6, Object obj) {
        this.f1508a = i6;
        this.f1509b = obj;
    }

    public final void a() {
        switch (this.f1508a) {
            case 0:
                SettingsView settingsView = (SettingsView) this.f1509b;
                MainActivity mainActivity = settingsView.f0;
                if (!settingsView.f20176k0 && mainActivity != null && !mainActivity.isFinishing() && !mainActivity.isDestroyed()) {
                    mainActivity.runOnUiThread(new c(settingsView, 2));
                    return;
                }
                return;
            default:
                int i6 = WeatherActivity.f20788g0;
                WeatherActivity weatherActivity = (WeatherActivity) ((WeakReference) this.f1509b).get();
                if (weatherActivity != null && !weatherActivity.isFinishing() && !weatherActivity.isDestroyed()) {
                    weatherActivity.runOnUiThread(new l(16, weatherActivity));
                    return;
                }
                return;
        }
    }
}
