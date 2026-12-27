package H3;

import com.google.android.gms.ads.MobileAds;
import com.luutinhit.launcherios.customsettings.SettingsView;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1506k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ SettingsView f1507l;

    public /* synthetic */ c(SettingsView settingsView, int i6) {
        this.f1506k = i6;
        this.f1507l = settingsView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SettingsView settingsView = this.f1507l;
        switch (this.f1506k) {
            case 0:
                MobileAds.a(settingsView.f20172g0.getApplicationContext(), new d(0, settingsView));
                return;
            case 1:
                settingsView.f20174i0 = null;
                return;
            default:
                int i6 = SettingsView.f20171m0;
                settingsView.F();
                return;
        }
    }
}
