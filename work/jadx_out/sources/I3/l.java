package I3;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.Location;
import android.widget.TextView;
import com.luutinhit.launcherios.activity.WeatherConfigActivity;
import m2.C1949a;
import t4.AbstractC2142f;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements r, r2.b {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f1710k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f1711l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f1712m;

    public /* synthetic */ l(Object obj, Object obj2, Object obj3) {
        this.f1710k = obj;
        this.f1711l = obj2;
        this.f1712m = obj3;
    }

    @Override // I3.r
    public void b(int i6) {
        String str = ((String[]) this.f1711l)[i6];
        String str2 = ((String[]) this.f1712m)[i6];
        l lVar = (l) this.f1710k;
        lVar.getClass();
        int i7 = WeatherConfigActivity.f0;
        WeatherConfigActivity weatherConfigActivity = (WeatherConfigActivity) lVar.f1710k;
        weatherConfigActivity.getClass();
        ((TextView) lVar.f1711l).setText(str);
        SharedPreferences.Editor edit = weatherConfigActivity.f20019K.edit();
        String str3 = (String) lVar.f1712m;
        edit.putString(str3, str2).apply();
        Intent intent = new Intent("com.luutinhit.launcherios.ACTION_WEATHER_CONFIG_CHANGED");
        intent.setPackage(weatherConfigActivity.getPackageName());
        intent.putExtra("extra_pref_key", str3);
        intent.putExtra("extra_pref_value", str2);
        weatherConfigActivity.sendBroadcast(intent);
    }

    @Override // r2.b
    public void d(r2.l lVar) {
        Location location;
        com.luutinhit.weather.network.j jVar = (com.luutinhit.weather.network.j) this.f1710k;
        Context context = (Context) this.f1711l;
        C1949a c1949a = (C1949a) this.f1712m;
        if (jVar.f20931j.get()) {
            return;
        }
        if (lVar.f()) {
            location = (Location) lVar.d();
        } else {
            location = null;
        }
        if (location != null) {
            com.luutinhit.weather.network.j.f20923n = location;
        }
        if (com.luutinhit.weather.network.j.g(location, 600000L)) {
            System.currentTimeMillis();
            location.getTime();
            jVar.a(location, null);
            return;
        }
        AbstractC2142f.f24195b.b(new D3.n(jVar, context, c1949a, 10));
    }
}
