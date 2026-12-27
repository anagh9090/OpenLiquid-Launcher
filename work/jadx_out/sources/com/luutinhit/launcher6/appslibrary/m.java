package com.luutinhit.launcher6.appslibrary;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.widget.Toast;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.weather.WeatherFragment;
import com.luutinhit.weather.model.openweathermodel.DailyResponse;
import j4.InterfaceC1844b;
import java.util.ArrayList;
import t3.SharedPreferencesOnSharedPreferenceChangeListenerC2135e;
import t4.AbstractC2142f;
import w3.k0;

/* loaded from: classes.dex */
public final /* synthetic */ class m implements u, InterfaceC1844b, r2.b, x {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f17716k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f17717l;

    public /* synthetic */ m(Object obj, Object obj2) {
        this.f17716k = obj;
        this.f17717l = obj2;
    }

    @Override // com.luutinhit.launcher6.appslibrary.x
    public void a() {
        String str = (String) this.f17717l;
        SharedPreferencesOnSharedPreferenceChangeListenerC2135e sharedPreferencesOnSharedPreferenceChangeListenerC2135e = (SharedPreferencesOnSharedPreferenceChangeListenerC2135e) this.f17716k;
        k0 k0Var = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24155R0;
        Launcher launcher = sharedPreferencesOnSharedPreferenceChangeListenerC2135e.f24154Q0;
        try {
            sharedPreferencesOnSharedPreferenceChangeListenerC2135e.m0();
            ArrayList e = k0Var.e("list_protected_apps");
            if (!e.contains(str)) {
                e.add(str);
                k0Var.j("list_protected_apps", e);
                Intent intent = new Intent("com.luutinhit.launcherios.ACTION_HIDDEN_APPS_IN_WORKSPACE");
                intent.putExtra("HIDDEN_APPS_UPDATED", new String[0]);
                intent.putExtra("HIDDEN_APPS_REMOVED", new String[]{str});
                intent.setPackage(launcher.getPackageName());
                launcher.sendBroadcast(intent);
                Toast.makeText(launcher, R.string.app_added_to_protect, 0).show();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // r2.b
    public void d(r2.l lVar) {
        Location location;
        com.luutinhit.weather.network.j jVar = (com.luutinhit.weather.network.j) this.f17716k;
        if (jVar.f20931j.get()) {
            return;
        }
        if (lVar.f()) {
            location = (Location) lVar.d();
        } else {
            location = null;
        }
        if (location != null) {
            location.getProvider();
            location.getAccuracy();
            jVar.a(location, null);
            return;
        }
        AbstractC2142f.f24195b.b(new com.luutinhit.weather.network.e(jVar, (Context) this.f17717l, 3));
    }

    @Override // j4.InterfaceC1844b
    public void f(Object obj) {
        com.luutinhit.weather.k kVar = (com.luutinhit.weather.k) obj;
        J4.b bVar = WeatherFragment.f20814Y0;
        WeatherFragment weatherFragment = (WeatherFragment) this.f17716k;
        if (weatherFragment.g0() && kVar != null) {
            weatherFragment.W((DailyResponse) this.f17717l, kVar);
        }
    }
}
