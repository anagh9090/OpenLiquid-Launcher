package com.luutinhit.weather;

import B3.t;
import O.C0075h;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.o;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.manager.w;
import com.google.android.gms.internal.ads.Up;
import com.google.android.gms.location.LocationRequest;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.leftpage.widgets.CallableC1601d;
import com.luutinhit.launcher6.util.InfoProvided;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import com.luutinhit.launcherios.activity.u;
import com.luutinhit.weather.model.openweathermodel.Clouds;
import com.luutinhit.weather.model.openweathermodel.CurrentResponse;
import com.luutinhit.weather.model.openweathermodel.Daily;
import com.luutinhit.weather.model.openweathermodel.DailyResponse;
import com.luutinhit.weather.model.openweathermodel.Hourly;
import com.luutinhit.weather.model.openweathermodel.HourlyResponse;
import com.luutinhit.weather.model.openweathermodel.Main;
import com.luutinhit.weather.model.openweathermodel.Temp;
import com.luutinhit.weather.model.openweathermodel.Weather;
import com.luutinhit.weather.model.openweathermodel.Wind;
import com.luutinhit.weather.network.OpenWeather;
import com.luutinhit.weather.network.visualcrossing.VisualCrossingWeather;
import com.luutinhit.weather.utils.SunriseSunsetView;
import com.luutinhit.weather.utils.WindCompassView;
import h4.C1794a;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import m2.AbstractC1950b;
import m2.C1951c;
import m4.C1964a;
import o4.RunnableC1991b;
import p4.C2018a;
import p4.C2019b;
import t4.AbstractC2142f;
import w3.j0;
import w3.k0;

/* loaded from: classes.dex */
public class WeatherFragment extends o implements com.luutinhit.weather.network.o, c4.f, SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: Y0, reason: collision with root package name */
    public static final J4.b f20814Y0 = new J4.b(11);

    /* renamed from: Z0, reason: collision with root package name */
    public static final J4.b f20815Z0 = new J4.b(12);

    /* renamed from: A0, reason: collision with root package name */
    public RecyclerView f20816A0;

    /* renamed from: B0, reason: collision with root package name */
    public RecyclerView f20817B0;

    /* renamed from: C0, reason: collision with root package name */
    public X3.k f20818C0;

    /* renamed from: D0, reason: collision with root package name */
    public X3.i f20819D0;

    /* renamed from: E0, reason: collision with root package name */
    public k0 f20820E0;

    /* renamed from: F0, reason: collision with root package name */
    public SharedPreferences f20821F0;

    /* renamed from: H0, reason: collision with root package name */
    public LocationManager f20823H0;

    /* renamed from: M0, reason: collision with root package name */
    public final C1794a f20828M0;

    /* renamed from: N0, reason: collision with root package name */
    public final Handler f20829N0;

    /* renamed from: O0, reason: collision with root package name */
    public final Calendar f20830O0;

    /* renamed from: P0, reason: collision with root package name */
    public volatile boolean f20831P0;

    /* renamed from: Q0, reason: collision with root package name */
    public boolean f20832Q0;

    /* renamed from: R0, reason: collision with root package name */
    public boolean f20833R0;

    /* renamed from: S0, reason: collision with root package name */
    public boolean f20834S0;

    /* renamed from: T0, reason: collision with root package name */
    public int f20835T0;
    public Boolean U0;

    /* renamed from: V0, reason: collision with root package name */
    public long f20836V0;

    /* renamed from: W0, reason: collision with root package name */
    public boolean f20837W0;

    /* renamed from: X0, reason: collision with root package name */
    public final BroadcastReceiver f20838X0;

    /* renamed from: c0, reason: collision with root package name */
    public Context f20839c0;

    /* renamed from: d0, reason: collision with root package name */
    public View f20840d0;

    /* renamed from: e0, reason: collision with root package name */
    public TextViewCustomFont f20841e0;
    public TextViewCustomFont f0;

    /* renamed from: g0, reason: collision with root package name */
    public TextViewCustomFont f20842g0;

    /* renamed from: h0, reason: collision with root package name */
    public TextViewCustomFont f20843h0;

    /* renamed from: i0, reason: collision with root package name */
    public TextViewCustomFont f20844i0;

    /* renamed from: j0, reason: collision with root package name */
    public TextViewCustomFont f20845j0;

    /* renamed from: k0, reason: collision with root package name */
    public TextViewCustomFont f20846k0;

    /* renamed from: l0, reason: collision with root package name */
    public TextViewCustomFont f20847l0;

    /* renamed from: m0, reason: collision with root package name */
    public TextViewCustomFont f20848m0;

    /* renamed from: n0, reason: collision with root package name */
    public TextViewCustomFont f20849n0;

    /* renamed from: o0, reason: collision with root package name */
    public TextViewCustomFont f20850o0;

    /* renamed from: p0, reason: collision with root package name */
    public TextViewCustomFont f20851p0;

    /* renamed from: q0, reason: collision with root package name */
    public TextViewCustomFont f20852q0;

    /* renamed from: r0, reason: collision with root package name */
    public TextViewCustomFont f20853r0;

    /* renamed from: s0, reason: collision with root package name */
    public TextViewCustomFont f20854s0;

    /* renamed from: t0, reason: collision with root package name */
    public TextViewCustomFont f20855t0;

    /* renamed from: u0, reason: collision with root package name */
    public TextViewCustomFont f20856u0;

    /* renamed from: v0, reason: collision with root package name */
    public InfoProvided f20857v0;

    /* renamed from: w0, reason: collision with root package name */
    public AppCompatImageView f20858w0;

    /* renamed from: x0, reason: collision with root package name */
    public WindCompassView f20859x0;

    /* renamed from: y0, reason: collision with root package name */
    public SunriseSunsetView f20860y0;

    /* renamed from: z0, reason: collision with root package name */
    public AppCompatSeekBar f20861z0;

    /* renamed from: G0, reason: collision with root package name */
    public boolean f20822G0 = true;

    /* renamed from: I0, reason: collision with root package name */
    public long f20824I0 = -1;

    /* renamed from: J0, reason: collision with root package name */
    public boolean f20825J0 = false;

    /* renamed from: K0, reason: collision with root package name */
    public boolean f20826K0 = false;

    /* renamed from: L0, reason: collision with root package name */
    public final OpenWeather f20827L0 = OpenWeather.getInstance(5000, true);

    public WeatherFragment() {
        VisualCrossingWeather.getInstance(5000, true);
        this.f20828M0 = new C1794a(0);
        this.f20829N0 = new Handler(Looper.getMainLooper());
        this.f20830O0 = Calendar.getInstance();
        this.f20831P0 = false;
        this.f20832Q0 = false;
        this.f20833R0 = false;
        this.f20834S0 = false;
        this.f20835T0 = Integer.MIN_VALUE;
        this.U0 = null;
        this.f20836V0 = 0L;
        this.f20838X0 = new BroadcastReceiver() { // from class: com.luutinhit.weather.WeatherFragment.3
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                SharedPreferences sharedPreferences;
                if (intent != null && "com.luutinhit.launcherios.ACTION_WEATHER_CONFIG_CHANGED".equals(intent.getAction())) {
                    String stringExtra = intent.getStringExtra("extra_pref_key");
                    String stringExtra2 = intent.getStringExtra("extra_pref_value");
                    if (!TextUtils.isEmpty(stringExtra) && stringExtra2 != null && (sharedPreferences = WeatherFragment.this.f20821F0) != null) {
                        sharedPreferences.edit().putString(stringExtra, stringExtra2).apply();
                    }
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [com.luutinhit.launcher6.leftpage.widgets.k, java.lang.Object] */
    public static k Y(List list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            int i6 = 0;
            int i7 = Integer.MAX_VALUE;
            int i8 = Integer.MIN_VALUE;
            for (int i9 = 0; i9 < size; i9++) {
                Daily daily = (Daily) list.get(i9);
                if (daily != null && daily.getTemp() != null) {
                    ?? obj = new Object();
                    obj.f18897a = daily.getDt();
                    obj.f18900d = daily.getTemp().getMin();
                    obj.f18899c = daily.getTemp().getMax();
                    obj.e = daily.getClouds();
                    List<Weather> weather = daily.getWeather();
                    if (weather != null && !weather.isEmpty() && weather.get(0) != null) {
                        Weather weather2 = weather.get(0);
                        obj.f18898b = com.luutinhit.weather.network.n.q(weather2.getId(), weather2.getIcon());
                    } else {
                        obj.f18898b = R.drawable.ic_cloudy;
                    }
                    arrayList.add(obj);
                    int i10 = obj.f18900d;
                    if (i10 < i7) {
                        i7 = i10;
                    }
                    int i11 = obj.f18899c;
                    if (i11 > i8) {
                        i8 = i11;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                if (i7 == Integer.MAX_VALUE) {
                    i7 = 0;
                }
                if (i8 != Integer.MIN_VALUE) {
                    i6 = i8;
                }
                return new k(arrayList, i7, i6);
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [com.luutinhit.launcher6.leftpage.widgets.l, java.lang.Object] */
    public static l Z(String str, List list) {
        String str2;
        int i6;
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            m mVar = (m) f20815Z0.get();
            for (int i7 = 0; i7 < size; i7++) {
                Hourly hourly = (Hourly) list.get(i7);
                if (hourly != null) {
                    ?? obj = new Object();
                    if (i7 == 0) {
                        str2 = str;
                    } else if (mVar != null) {
                        str2 = mVar.a(hourly.getDt());
                    } else {
                        str2 = "";
                    }
                    obj.f18902a = str2;
                    Main main = hourly.getMain();
                    StringBuilder sb = new StringBuilder();
                    if (main != null) {
                        i6 = main.getTemp();
                    } else {
                        i6 = 0;
                    }
                    sb.append(i6);
                    sb.append(String.valueOf((char) 176));
                    obj.f18903b = sb.toString();
                    List<Weather> weather = hourly.getWeather();
                    if (weather != null && !weather.isEmpty() && weather.get(0) != null) {
                        Weather weather2 = weather.get(0);
                        obj.f18904c = com.luutinhit.weather.network.n.q(weather2.getId(), weather2.getIcon());
                    } else {
                        obj.f18904c = R.drawable.ic_cloudy;
                    }
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                return new l(arrayList);
            }
            return null;
        }
        return null;
    }

    public static n a0(com.luutinhit.weather.network.m mVar, String str) {
        l lVar;
        boolean z5;
        HourlyResponse hourlyResponse = mVar.f20957c;
        k kVar = null;
        if (hourlyResponse != null) {
            lVar = Z(str, hourlyResponse.getList());
        } else {
            lVar = null;
        }
        DailyResponse dailyResponse = mVar.f20958d;
        if (dailyResponse != null) {
            kVar = Y(dailyResponse.getList());
        }
        k kVar2 = kVar;
        if (mVar.e && mVar.f20956b != null && lVar != null && kVar2 != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        return new n(mVar.f20955a, mVar.f20956b, lVar, mVar.f20958d, kVar2, z5, mVar.f20959f, mVar.g);
    }

    public static boolean e0(Double d6) {
        if (d6 != null && !d6.isNaN() && !d6.isInfinite()) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.o
    public final void C() {
        this.f6183N = true;
        if (this.f20839c0 != null && g0()) {
            boolean v5 = com.luutinhit.weather.network.n.v(this.f20839c0);
            long f6 = com.luutinhit.weather.network.n.f(this.f20839c0);
            if (v5 != this.f20822G0) {
                this.f20822G0 = v5;
                this.f20832Q0 = false;
                this.f20833R0 = false;
                this.f20834S0 = false;
                j0();
            } else if (f6 != this.f20824I0) {
                this.f20832Q0 = false;
                this.f20833R0 = false;
                this.f20834S0 = false;
                j0();
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - this.f20836V0 >= 3000) {
                this.f20836V0 = elapsedRealtime;
                i0();
            }
        }
    }

    @Override // androidx.fragment.app.o
    public final void G(View view) {
        Context context = this.f20839c0;
        if (context != null) {
            this.f20822G0 = com.luutinhit.weather.network.n.v(context);
            if (!this.f20837W0) {
                android.support.v4.media.session.i.D(this.f20839c0, this.f20838X0, new IntentFilter("com.luutinhit.launcherios.ACTION_WEATHER_CONFIG_CHANGED"), null, 4);
                this.f20837W0 = true;
            }
        }
        SharedPreferences sharedPreferences = this.f20821F0;
        if (sharedPreferences != null) {
            sharedPreferences.registerOnSharedPreferenceChangeListener(this);
        }
        this.f20827L0.registerListener(this);
        j0();
    }

    public final void U(WeatherActivity weatherActivity, int i6, long j6, long j7, boolean z5) {
        boolean z6;
        float f6;
        boolean z7;
        Boolean bool;
        if (this.f20835T0 == i6 && (bool = this.U0) != null) {
            z6 = z5;
            if (bool.booleanValue() == z6) {
                return;
            }
        } else {
            z6 = z5;
        }
        this.f20835T0 = i6;
        this.U0 = Boolean.valueOf(z6);
        if (!weatherActivity.isFinishing() && !weatherActivity.isDestroyed() && weatherActivity.f20792N != null) {
            Calendar calendar = Calendar.getInstance();
            int i7 = calendar.get(11);
            calendar.setTimeInMillis(j6);
            int i8 = calendar.get(11);
            calendar.setTimeInMillis(j7);
            int i9 = calendar.get(11) - i8;
            if (i9 > 0) {
                f6 = (i7 - i8) / i9;
            } else if (i7 > 6 && i7 < 18) {
                f6 = 0.5f;
            } else {
                f6 = -1.0f;
            }
            if (f6 >= 0.0f && f6 <= 1.0f) {
                z7 = false;
            } else {
                z7 = true;
            }
            weatherActivity.V();
            int[] iArr = weatherActivity.f20806b0;
            int[] iArr2 = weatherActivity.f20805a0;
            int[] iArr3 = weatherActivity.f20807c0;
            if (z7) {
                switch (i6) {
                    case 200:
                        weatherActivity.W(9);
                        weatherActivity.L(8, true, iArr3);
                        weatherActivity.T(3, true);
                        weatherActivity.N(50);
                        return;
                    case 201:
                    case 202:
                        weatherActivity.W(9);
                        weatherActivity.L(10, true, iArr3);
                        weatherActivity.T(5, true);
                        weatherActivity.N(150);
                        return;
                    case 210:
                    case 211:
                    case 212:
                        weatherActivity.W(8);
                        weatherActivity.L(8, true, iArr3);
                        weatherActivity.T(5, true);
                        return;
                    case 221:
                        weatherActivity.W(8);
                        weatherActivity.W(8);
                        weatherActivity.L(6, true, iArr3);
                        weatherActivity.T(2, true);
                        return;
                    case 230:
                        weatherActivity.W(9);
                        weatherActivity.L(6, true, iArr3);
                        weatherActivity.T(3, true);
                        weatherActivity.M(60);
                        return;
                    case 231:
                    case 232:
                        weatherActivity.W(9);
                        weatherActivity.L(10, true, iArr3);
                        weatherActivity.T(5, true);
                        weatherActivity.M(100);
                        return;
                    case Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT /* 300 */:
                        weatherActivity.W(10);
                        weatherActivity.L(6, true, iArr3);
                        weatherActivity.M(60);
                        return;
                    case 301:
                    case 302:
                        weatherActivity.W(11);
                        weatherActivity.L(10, true, iArr3);
                        weatherActivity.M(100);
                        return;
                    case 310:
                        weatherActivity.W(10);
                        weatherActivity.L(6, true, iArr3);
                        weatherActivity.M(50);
                        weatherActivity.N(50);
                        return;
                    case 311:
                    case 312:
                    case 313:
                    case 314:
                    case 321:
                        weatherActivity.W(11);
                        weatherActivity.L(8, true, iArr3);
                        weatherActivity.M(100);
                        weatherActivity.N(50);
                        return;
                    case 500:
                    case 501:
                    case 520:
                        weatherActivity.W(10);
                        weatherActivity.L(6, true, iArr3);
                        weatherActivity.N(60);
                        return;
                    case 502:
                    case 503:
                    case 521:
                        weatherActivity.W(11);
                        weatherActivity.L(10, true, iArr3);
                        weatherActivity.N(100);
                        return;
                    case 504:
                    case 522:
                    case 531:
                        weatherActivity.W(3);
                        weatherActivity.L(8, true, iArr3);
                        weatherActivity.N(150);
                        return;
                    case 511:
                        weatherActivity.W(3);
                        weatherActivity.L(8, false, iArr3);
                        weatherActivity.N(50);
                        weatherActivity.P(50);
                        return;
                    case 600:
                        weatherActivity.W(5);
                        weatherActivity.L(5, false, iArr2);
                        weatherActivity.P(50);
                        return;
                    case 601:
                    case 602:
                        weatherActivity.W(5);
                        weatherActivity.L(5, false, iArr2);
                        weatherActivity.P(100);
                        return;
                    case 611:
                    case 612:
                    case 613:
                        weatherActivity.W(5);
                        weatherActivity.L(5, false, iArr2);
                        weatherActivity.O(80);
                        return;
                    case 615:
                        weatherActivity.W(5);
                        weatherActivity.L(5, false, iArr2);
                        weatherActivity.P(50);
                        weatherActivity.N(30);
                        return;
                    case 616:
                    case 620:
                    case 621:
                    case 622:
                        weatherActivity.W(3);
                        weatherActivity.L(5, false, iArr2);
                        weatherActivity.P(80);
                        weatherActivity.N(80);
                        return;
                    case 701:
                    case 711:
                    case 721:
                    case 731:
                    case 741:
                    case 751:
                    case 761:
                    case 762:
                        weatherActivity.W(2);
                        weatherActivity.L(6, true, iArr2);
                        return;
                    case 771:
                        weatherActivity.W(5);
                        weatherActivity.L(6, false, iArr2);
                        weatherActivity.O(60);
                        return;
                    case 781:
                        weatherActivity.W(8);
                        weatherActivity.L(6, true, iArr2);
                        weatherActivity.T(3, false);
                        return;
                    case 800:
                        weatherActivity.W(1);
                        weatherActivity.R();
                        return;
                    case 801:
                        weatherActivity.W(12);
                        weatherActivity.L(2, false, iArr);
                        weatherActivity.R();
                        return;
                    case 802:
                        weatherActivity.W(12);
                        weatherActivity.L(3, false, iArr);
                        weatherActivity.R();
                        return;
                    case 803:
                        weatherActivity.W(12);
                        weatherActivity.L(5, false, iArr2);
                        weatherActivity.R();
                        return;
                    case 804:
                        weatherActivity.W(12);
                        weatherActivity.L(8, true, iArr2);
                        return;
                    default:
                        return;
                }
            }
            switch (i6) {
                case 200:
                    weatherActivity.W(9);
                    weatherActivity.L(8, true, iArr3);
                    weatherActivity.T(3, true);
                    weatherActivity.N(50);
                    return;
                case 201:
                case 202:
                    weatherActivity.W(9);
                    weatherActivity.L(10, true, iArr3);
                    weatherActivity.T(5, true);
                    weatherActivity.N(150);
                    return;
                case 210:
                case 211:
                case 212:
                    weatherActivity.W(8);
                    weatherActivity.L(8, true, iArr3);
                    weatherActivity.T(5, true);
                    return;
                case 221:
                    weatherActivity.W(8);
                    weatherActivity.W(8);
                    weatherActivity.L(6, true, iArr3);
                    weatherActivity.T(2, true);
                    return;
                case 230:
                    weatherActivity.W(9);
                    weatherActivity.L(6, true, iArr3);
                    weatherActivity.T(3, true);
                    weatherActivity.M(60);
                    return;
                case 231:
                case 232:
                    weatherActivity.W(9);
                    weatherActivity.L(10, true, iArr3);
                    weatherActivity.T(5, true);
                    weatherActivity.M(100);
                    return;
                case Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT /* 300 */:
                    weatherActivity.W(10);
                    weatherActivity.L(6, true, iArr3);
                    weatherActivity.M(60);
                    return;
                case 301:
                case 302:
                    weatherActivity.W(11);
                    weatherActivity.L(10, true, iArr3);
                    weatherActivity.M(100);
                    return;
                case 310:
                    weatherActivity.W(10);
                    weatherActivity.L(6, true, iArr3);
                    weatherActivity.M(50);
                    weatherActivity.N(50);
                    return;
                case 311:
                case 312:
                case 313:
                case 314:
                case 321:
                    weatherActivity.W(11);
                    weatherActivity.L(8, true, iArr3);
                    weatherActivity.M(100);
                    weatherActivity.N(50);
                    return;
                case 500:
                case 501:
                case 520:
                    weatherActivity.W(10);
                    weatherActivity.L(6, true, iArr3);
                    weatherActivity.N(60);
                    return;
                case 502:
                case 503:
                case 521:
                    weatherActivity.W(11);
                    weatherActivity.L(10, true, iArr3);
                    weatherActivity.N(100);
                    return;
                case 504:
                case 522:
                case 531:
                    weatherActivity.W(3);
                    weatherActivity.L(8, true, iArr3);
                    weatherActivity.N(150);
                    return;
                case 511:
                    weatherActivity.W(3);
                    weatherActivity.L(8, false, iArr3);
                    weatherActivity.N(50);
                    weatherActivity.P(50);
                    return;
                case 600:
                    weatherActivity.W(5);
                    weatherActivity.L(5, false, iArr2);
                    weatherActivity.P(50);
                    return;
                case 601:
                case 602:
                    weatherActivity.W(5);
                    weatherActivity.L(5, false, iArr2);
                    weatherActivity.P(100);
                    return;
                case 611:
                case 612:
                case 613:
                    weatherActivity.W(5);
                    weatherActivity.L(5, false, iArr2);
                    weatherActivity.O(80);
                    return;
                case 615:
                    weatherActivity.W(5);
                    weatherActivity.L(5, false, iArr2);
                    weatherActivity.P(50);
                    weatherActivity.N(30);
                    return;
                case 616:
                case 620:
                case 621:
                case 622:
                    weatherActivity.W(3);
                    weatherActivity.L(5, false, iArr2);
                    weatherActivity.P(80);
                    weatherActivity.N(80);
                    return;
                case 701:
                case 711:
                case 721:
                case 731:
                case 741:
                case 751:
                case 761:
                case 762:
                    weatherActivity.W(2);
                    weatherActivity.L(6, true, iArr2);
                    return;
                case 771:
                    weatherActivity.W(5);
                    weatherActivity.L(6, false, iArr2);
                    weatherActivity.O(60);
                    return;
                case 781:
                    weatherActivity.W(8);
                    weatherActivity.L(6, true, iArr2);
                    weatherActivity.T(3, false);
                    return;
                case 800:
                    weatherActivity.W(0);
                    weatherActivity.S(f6);
                    return;
                case 801:
                    weatherActivity.W(13);
                    weatherActivity.S(f6);
                    weatherActivity.L(2, false, iArr);
                    return;
                case 802:
                    weatherActivity.W(13);
                    weatherActivity.S(f6);
                    weatherActivity.L(3, false, iArr);
                    return;
                case 803:
                    weatherActivity.W(14);
                    weatherActivity.S(f6);
                    weatherActivity.L(5, false, iArr2);
                    return;
                case 804:
                    weatherActivity.W(15);
                    weatherActivity.L(8, true, iArr2);
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b8 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:4:0x000b, B:7:0x0043, B:9:0x004a, B:11:0x0053, B:13:0x005d, B:17:0x0080, B:24:0x00b8, B:27:0x00cb, B:29:0x00d6, B:32:0x00e1, B:34:0x00e7, B:36:0x00f1, B:38:0x00f9, B:39:0x010a, B:41:0x0115, B:43:0x019e, B:45:0x01bc, B:46:0x01c2, B:48:0x01d3, B:49:0x01f6, B:51:0x0253, B:52:0x0268, B:53:0x0260, B:57:0x01e5, B:61:0x0299, B:62:0x029c, B:64:0x02ac, B:65:0x02c8, B:67:0x02ef, B:80:0x00ac, B:88:0x0028, B:90:0x0032, B:92:0x003c), top: B:3:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d6 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:4:0x000b, B:7:0x0043, B:9:0x004a, B:11:0x0053, B:13:0x005d, B:17:0x0080, B:24:0x00b8, B:27:0x00cb, B:29:0x00d6, B:32:0x00e1, B:34:0x00e7, B:36:0x00f1, B:38:0x00f9, B:39:0x010a, B:41:0x0115, B:43:0x019e, B:45:0x01bc, B:46:0x01c2, B:48:0x01d3, B:49:0x01f6, B:51:0x0253, B:52:0x0268, B:53:0x0260, B:57:0x01e5, B:61:0x0299, B:62:0x029c, B:64:0x02ac, B:65:0x02c8, B:67:0x02ef, B:80:0x00ac, B:88:0x0028, B:90:0x0032, B:92:0x003c), top: B:3:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e1 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:4:0x000b, B:7:0x0043, B:9:0x004a, B:11:0x0053, B:13:0x005d, B:17:0x0080, B:24:0x00b8, B:27:0x00cb, B:29:0x00d6, B:32:0x00e1, B:34:0x00e7, B:36:0x00f1, B:38:0x00f9, B:39:0x010a, B:41:0x0115, B:43:0x019e, B:45:0x01bc, B:46:0x01c2, B:48:0x01d3, B:49:0x01f6, B:51:0x0253, B:52:0x0268, B:53:0x0260, B:57:0x01e5, B:61:0x0299, B:62:0x029c, B:64:0x02ac, B:65:0x02c8, B:67:0x02ef, B:80:0x00ac, B:88:0x0028, B:90:0x0032, B:92:0x003c), top: B:3:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x019e A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:4:0x000b, B:7:0x0043, B:9:0x004a, B:11:0x0053, B:13:0x005d, B:17:0x0080, B:24:0x00b8, B:27:0x00cb, B:29:0x00d6, B:32:0x00e1, B:34:0x00e7, B:36:0x00f1, B:38:0x00f9, B:39:0x010a, B:41:0x0115, B:43:0x019e, B:45:0x01bc, B:46:0x01c2, B:48:0x01d3, B:49:0x01f6, B:51:0x0253, B:52:0x0268, B:53:0x0260, B:57:0x01e5, B:61:0x0299, B:62:0x029c, B:64:0x02ac, B:65:0x02c8, B:67:0x02ef, B:80:0x00ac, B:88:0x0028, B:90:0x0032, B:92:0x003c), top: B:3:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0299 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:4:0x000b, B:7:0x0043, B:9:0x004a, B:11:0x0053, B:13:0x005d, B:17:0x0080, B:24:0x00b8, B:27:0x00cb, B:29:0x00d6, B:32:0x00e1, B:34:0x00e7, B:36:0x00f1, B:38:0x00f9, B:39:0x010a, B:41:0x0115, B:43:0x019e, B:45:0x01bc, B:46:0x01c2, B:48:0x01d3, B:49:0x01f6, B:51:0x0253, B:52:0x0268, B:53:0x0260, B:57:0x01e5, B:61:0x0299, B:62:0x029c, B:64:0x02ac, B:65:0x02c8, B:67:0x02ef, B:80:0x00ac, B:88:0x0028, B:90:0x0032, B:92:0x003c), top: B:3:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02ac A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:4:0x000b, B:7:0x0043, B:9:0x004a, B:11:0x0053, B:13:0x005d, B:17:0x0080, B:24:0x00b8, B:27:0x00cb, B:29:0x00d6, B:32:0x00e1, B:34:0x00e7, B:36:0x00f1, B:38:0x00f9, B:39:0x010a, B:41:0x0115, B:43:0x019e, B:45:0x01bc, B:46:0x01c2, B:48:0x01d3, B:49:0x01f6, B:51:0x0253, B:52:0x0268, B:53:0x0260, B:57:0x01e5, B:61:0x0299, B:62:0x029c, B:64:0x02ac, B:65:0x02c8, B:67:0x02ef, B:80:0x00ac, B:88:0x0028, B:90:0x0032, B:92:0x003c), top: B:3:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02ef A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #0 {all -> 0x0037, blocks: (B:4:0x000b, B:7:0x0043, B:9:0x004a, B:11:0x0053, B:13:0x005d, B:17:0x0080, B:24:0x00b8, B:27:0x00cb, B:29:0x00d6, B:32:0x00e1, B:34:0x00e7, B:36:0x00f1, B:38:0x00f9, B:39:0x010a, B:41:0x0115, B:43:0x019e, B:45:0x01bc, B:46:0x01c2, B:48:0x01d3, B:49:0x01f6, B:51:0x0253, B:52:0x0268, B:53:0x0260, B:57:0x01e5, B:61:0x0299, B:62:0x029c, B:64:0x02ac, B:65:0x02c8, B:67:0x02ef, B:80:0x00ac, B:88:0x0028, B:90:0x0032, B:92:0x003c), top: B:3:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V(String str, CurrentResponse currentResponse) {
        String str2;
        long j6;
        long j7;
        char c6;
        boolean z5;
        int i6;
        int i7;
        long j8;
        long j9;
        char c7;
        String str3;
        InfoProvided infoProvided;
        int i8;
        String valueOf;
        Weather weather;
        double d6;
        if (g0()) {
            try {
                CurrentResponse.Sys sys = currentResponse.getSys();
                Main main = currentResponse.getMain();
                Wind wind = currentResponse.getWind();
                Clouds clouds = currentResponse.getClouds();
                List<Weather> weather2 = currentResponse.getWeather();
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                } else if (!TextUtils.isEmpty(currentResponse.getName())) {
                    str2 = currentResponse.getName();
                } else if (sys != null) {
                    str2 = sys.getCountry();
                } else {
                    str2 = "";
                }
                this.f20841e0.setText(str2);
                if (sys != null) {
                    j6 = sys.getSunrise();
                } else {
                    j6 = 0;
                }
                if (sys != null) {
                    j7 = sys.getSunset();
                } else {
                    j7 = 0;
                }
                long currentTimeMillis = System.currentTimeMillis();
                Calendar calendar = this.f20830O0;
                calendar.setTimeInMillis(currentTimeMillis);
                int i9 = calendar.get(12) + (calendar.get(11) * 60);
                if (j6 > 0 && j7 > 0) {
                    calendar.setTimeInMillis(j6);
                    c6 = 1;
                    int i10 = calendar.get(12) + (calendar.get(11) * 60);
                    calendar.setTimeInMillis(j7);
                    int i11 = calendar.get(12) + (calendar.get(11) * 60);
                    if (i11 > i10) {
                        if (i9 >= i10) {
                            if (i9 > i11) {
                            }
                            z5 = false;
                            if (wind == null) {
                                double speed = wind.getSpeed();
                                if (this.f20822G0) {
                                    d6 = 3.6d;
                                } else {
                                    d6 = 1.609344d;
                                }
                                i6 = (int) Math.round(speed * d6);
                            } else {
                                i6 = 0;
                            }
                            if (wind == null) {
                                i7 = wind.getDeg();
                            } else {
                                i7 = 0;
                            }
                            if (weather2 == null && !weather2.isEmpty() && (weather = weather2.get(0)) != null) {
                                FragmentActivity d7 = d();
                                if (d7 instanceof WeatherActivity) {
                                    int id = weather.getId();
                                    currentResponse.getDt();
                                    j8 = j6;
                                    j9 = j7;
                                    U((WeatherActivity) d7, id, j8, j9, z5);
                                } else {
                                    j8 = j6;
                                    j9 = j7;
                                }
                                String description = weather.getDescription();
                                this.f0.setText(description);
                                if (main != null) {
                                    int temp = main.getTemp();
                                    this.f20845j0.setText(temp + String.valueOf((char) 176) + " | " + description);
                                    TextViewCustomFont textViewCustomFont = this.f20844i0;
                                    String valueOf2 = String.valueOf(i7);
                                    String valueOf3 = String.valueOf(i6);
                                    c7 = 0;
                                    String str4 = main.getTempMax() + String.valueOf((char) 176);
                                    String str5 = main.getTempMin() + String.valueOf((char) 176);
                                    Object[] objArr = new Object[5];
                                    objArr[0] = description;
                                    objArr[c6] = valueOf2;
                                    objArr[2] = valueOf3;
                                    objArr[3] = str4;
                                    objArr[4] = str5;
                                    textViewCustomFont.setText(p().getString(R.string.weather_details, objArr));
                                    if (main != null) {
                                        this.f20842g0.setText(main.getTemp() + String.valueOf((char) 176));
                                        if (clouds != null) {
                                            i8 = clouds.getAll();
                                        } else {
                                            i8 = 0;
                                        }
                                        int temp2 = main.getTemp();
                                        Double uvIndex = currentResponse.getUvIndex();
                                        float f6 = 0.0f;
                                        if (e0(uvIndex)) {
                                            f6 = Math.max(0.0f, Math.min(12.0f, uvIndex.floatValue()));
                                        } else if (!z5) {
                                            if (temp2 > 0) {
                                                f6 = Math.max(0.0f, Math.min(12.0f, 5.0f - (i8 / temp2)));
                                            } else {
                                                f6 = 1.0f;
                                            }
                                        }
                                        this.f20846k0.setText(String.valueOf((int) f6));
                                        this.f20847l0.setText(d0(f6));
                                        this.f20861z0.setProgress(Math.round(f6));
                                        this.f20852q0.setText(main.getFeelsLike() + String.valueOf((char) 176));
                                        String humidity = main.getHumidity();
                                        this.f20853r0.setText(humidity + "%");
                                        Double dewPoint = main.getDewPoint();
                                        if (e0(dewPoint)) {
                                            valueOf = String.valueOf(Math.round(dewPoint.doubleValue()));
                                        } else {
                                            valueOf = String.valueOf(main.getTempMin());
                                        }
                                        TextViewCustomFont textViewCustomFont2 = this.f20854s0;
                                        Object[] objArr2 = new Object[1];
                                        objArr2[c7] = valueOf;
                                        textViewCustomFont2.setText(p().getString(R.string.the_dew_point_is_right_now, objArr2));
                                        this.f20856u0.setText(main.getPressure() + " hPa");
                                    }
                                    if (sys != null) {
                                        l0(j8, j9);
                                    }
                                    WindCompassView windCompassView = this.f20859x0;
                                    windCompassView.f21022C = i6;
                                    windCompassView.f21023D = i7;
                                    windCompassView.invalidate();
                                    if (currentResponse.getRain() != null) {
                                        str3 = currentResponse.getRain().get1h() + "mm";
                                    } else {
                                        str3 = "0mm";
                                    }
                                    this.f20851p0.setText(str3);
                                    this.f20855t0.setText((((float) currentResponse.getVisibility()) / 1000.0f) + " km");
                                    infoProvided = this.f20857v0;
                                    if (infoProvided != null) {
                                        infoProvided.setWeatherProvider(com.luutinhit.weather.network.n.f20988x);
                                        return;
                                    }
                                    return;
                                }
                            } else {
                                j8 = j6;
                                j9 = j7;
                            }
                            c7 = 0;
                            if (main != null) {
                            }
                            if (sys != null) {
                            }
                            WindCompassView windCompassView2 = this.f20859x0;
                            windCompassView2.f21022C = i6;
                            windCompassView2.f21023D = i7;
                            windCompassView2.invalidate();
                            if (currentResponse.getRain() != null) {
                            }
                            this.f20851p0.setText(str3);
                            this.f20855t0.setText((((float) currentResponse.getVisibility()) / 1000.0f) + " km");
                            infoProvided = this.f20857v0;
                            if (infoProvided != null) {
                            }
                        }
                        z5 = true;
                        if (wind == null) {
                        }
                        if (wind == null) {
                        }
                        if (weather2 == null) {
                        }
                        j8 = j6;
                        j9 = j7;
                        c7 = 0;
                        if (main != null) {
                        }
                        if (sys != null) {
                        }
                        WindCompassView windCompassView22 = this.f20859x0;
                        windCompassView22.f21022C = i6;
                        windCompassView22.f21023D = i7;
                        windCompassView22.invalidate();
                        if (currentResponse.getRain() != null) {
                        }
                        this.f20851p0.setText(str3);
                        this.f20855t0.setText((((float) currentResponse.getVisibility()) / 1000.0f) + " km");
                        infoProvided = this.f20857v0;
                        if (infoProvided != null) {
                        }
                    }
                } else {
                    c6 = 1;
                }
                int i12 = i9 / 60;
                if (i12 > 6) {
                    if (i12 >= 18) {
                    }
                    z5 = false;
                    if (wind == null) {
                    }
                    if (wind == null) {
                    }
                    if (weather2 == null) {
                    }
                    j8 = j6;
                    j9 = j7;
                    c7 = 0;
                    if (main != null) {
                    }
                    if (sys != null) {
                    }
                    WindCompassView windCompassView222 = this.f20859x0;
                    windCompassView222.f21022C = i6;
                    windCompassView222.f21023D = i7;
                    windCompassView222.invalidate();
                    if (currentResponse.getRain() != null) {
                    }
                    this.f20851p0.setText(str3);
                    this.f20855t0.setText((((float) currentResponse.getVisibility()) / 1000.0f) + " km");
                    infoProvided = this.f20857v0;
                    if (infoProvided != null) {
                    }
                }
                z5 = true;
                if (wind == null) {
                }
                if (wind == null) {
                }
                if (weather2 == null) {
                }
                j8 = j6;
                j9 = j7;
                c7 = 0;
                if (main != null) {
                }
                if (sys != null) {
                }
                WindCompassView windCompassView2222 = this.f20859x0;
                windCompassView2222.f21022C = i6;
                windCompassView2222.f21023D = i7;
                windCompassView2222.invalidate();
                if (currentResponse.getRain() != null) {
                }
                this.f20851p0.setText(str3);
                this.f20855t0.setText((((float) currentResponse.getVisibility()) / 1000.0f) + " km");
                infoProvided = this.f20857v0;
                if (infoProvided != null) {
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public final void W(DailyResponse dailyResponse, k kVar) {
        X3.i iVar;
        Temp temp;
        if (g0() && (iVar = this.f20819D0) != null) {
            ArrayList arrayList = kVar.f20889a;
            if (iVar.f4075q == null) {
                iVar.f4075q = new ArrayList();
            }
            iVar.f4075q.clear();
            iVar.f4075q.addAll(arrayList);
            iVar.f4073o = kVar.f20890b;
            iVar.f4074p = kVar.f20891c;
            iVar.f();
            List<Daily> list = dailyResponse.getList();
            if (list != null && !list.isEmpty() && list.get(0) != null && (temp = list.get(0).getTemp()) != null) {
                this.f20843h0.setText("H:" + temp.getMax() + "° L:" + temp.getMin() + (char) 176);
            }
        }
    }

    public final void X(n nVar) {
        k kVar;
        X3.k kVar2;
        this.f20824I0 = nVar.f20900f;
        InfoProvided infoProvided = this.f20857v0;
        CurrentResponse currentResponse = nVar.f20897b;
        if (infoProvided != null && currentResponse != null) {
            infoProvided.setWeatherProvider(nVar.g);
        }
        if (currentResponse != null && !this.f20832Q0) {
            V(nVar.f20896a, currentResponse);
        }
        l lVar = nVar.f20898c;
        if (lVar != null && !this.f20833R0 && g0() && (kVar2 = this.f20818C0) != null) {
            kVar2.s(lVar.f20892a, true);
        }
        DailyResponse dailyResponse = nVar.f20899d;
        if (dailyResponse != null && (kVar = nVar.e) != null && !this.f20834S0) {
            W(dailyResponse, kVar);
        }
    }

    public final boolean b0() {
        FragmentActivity d6 = d();
        if (d6 != null && !d6.isFinishing() && !d6.isDestroyed()) {
            try {
                LocationRequest locationRequest = new LocationRequest();
                locationRequest.f16035s = true;
                LocationRequest.c(10000L);
                locationRequest.f16028l = 10000L;
                if (!locationRequest.f16030n) {
                    locationRequest.f16029m = (long) (10000 / 6.0d);
                }
                LocationRequest.c(5000L);
                locationRequest.f16030n = true;
                locationRequest.f16029m = 5000L;
                locationRequest.b(104);
                ArrayList arrayList = new ArrayList();
                arrayList.add(locationRequest);
                U1.f fVar = new U1.f(d6, d6, AbstractC1950b.f22669a, U1.b.f3534a, U1.e.f3536b);
                C1951c c1951c = new C1951c(arrayList, false, false, null);
                V1.l b2 = V1.l.b();
                b2.f3712d = new u(12, c1951c);
                b2.f3711c = 2426;
                r2.l b6 = fVar.b(0, b2.a());
                C0075h c0075h = new C0075h(10);
                b6.getClass();
                w wVar = b6.f23896b;
                T0.b bVar = r2.h.f23887a;
                r2.i iVar = new r2.i(bVar, c0075h);
                wVar.h(iVar);
                r2.k.i(d6).j(iVar);
                b6.l();
                r2.i iVar2 = new r2.i(bVar, new h(this, 4));
                wVar.h(iVar2);
                r2.k.i(d6).j(iVar2);
                b6.l();
                return true;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return false;
    }

    public final void c0() {
        com.luutinhit.weather.network.d dVar;
        Context context = this.f20839c0;
        if (context != null) {
            boolean v5 = com.luutinhit.weather.network.n.v(context);
            this.f20822G0 = v5;
            if (v5) {
                dVar = com.luutinhit.weather.network.d.f20909l;
            } else {
                dVar = com.luutinhit.weather.network.d.f20908k;
            }
            OpenWeather openWeather = this.f20827L0;
            openWeather.setUnit(dVar);
            openWeather.requestWeather(this.f20839c0, false, this);
        }
    }

    public final String d0(double d6) {
        if (d6 < 3.0d) {
            return q(R.string.low);
        }
        if (d6 < 6.0d) {
            return q(R.string.medium);
        }
        if (d6 < 8.0d) {
            return q(R.string.high);
        }
        if (d6 < 11.0d) {
            return q(R.string.very_high);
        }
        return q(R.string.danger);
    }

    @Override // com.luutinhit.weather.network.o
    public final void e(HourlyResponse hourlyResponse) {
        List<Hourly> list;
        if (hourlyResponse != null && this.f20839c0 != null && (list = hourlyResponse.getList()) != null && !list.isEmpty()) {
            this.f20833R0 = true;
            this.f20824I0 = com.luutinhit.weather.network.n.f(this.f20839c0);
            C2019b P5 = new C2018a(new B3.m(6, list, this.f20839c0.getString(R.string.now))).P(AbstractC2142f.f24194a);
            g4.e a6 = g4.b.a();
            C1964a c1964a = new C1964a(new h(this, 3), new C0075h(9), 1);
            try {
                P5.N(new RunnableC1991b(c1964a, a6, 1));
                this.f20828M0.a(c1964a);
            } catch (NullPointerException e) {
                throw e;
            } catch (Throwable th) {
                throw Up.h(th, "subscribeActual failed", th);
            }
        }
    }

    @Override // com.luutinhit.weather.network.o
    public final void f(String str, CurrentResponse currentResponse, Throwable th) {
        Context context;
        if (th != null) {
            th.getMessage();
        }
        if (currentResponse != null && th == null && (context = this.f20839c0) != null) {
            this.f20832Q0 = true;
            this.f20824I0 = com.luutinhit.weather.network.n.f(context);
            k0(new D3.n(this, str, currentResponse, 9));
        }
    }

    public final boolean f0() {
        boolean z5;
        boolean z6;
        LocationManager locationManager = this.f20823H0;
        if (locationManager == null) {
            return false;
        }
        try {
            z5 = locationManager.isProviderEnabled("gps");
        } catch (Throwable unused) {
            z5 = false;
        }
        try {
            z6 = this.f20823H0.isProviderEnabled("network");
        } catch (Throwable unused2) {
            z6 = false;
        }
        if (!z5 && !z6) {
            return false;
        }
        return true;
    }

    public final boolean g0() {
        if (!this.f20831P0 && this.f6173D != null && this.f6208v && this.f20841e0 != null && m() != null) {
            return true;
        }
        return false;
    }

    @Override // com.luutinhit.weather.network.o
    public final void h(DailyResponse dailyResponse) {
        List<Daily> list;
        if (dailyResponse != null && this.f20839c0 != null && (list = dailyResponse.getList()) != null && !list.isEmpty()) {
            this.f20834S0 = true;
            this.f20824I0 = com.luutinhit.weather.network.n.f(this.f20839c0);
            C2019b P5 = new C2018a(new com.luutinhit.launcher6.appslibrary.k(2, list)).P(AbstractC2142f.f24194a);
            g4.e a6 = g4.b.a();
            C1964a c1964a = new C1964a(new com.luutinhit.launcher6.appslibrary.m(this, dailyResponse), new C0075h(8), 1);
            try {
                P5.N(new RunnableC1991b(c1964a, a6, 1));
                this.f20828M0.a(c1964a);
            } catch (NullPointerException e) {
                throw e;
            } catch (Throwable th) {
                throw Up.h(th, "subscribeActual failed", th);
            }
        }
    }

    public final void h0() {
        Context context = this.f20839c0;
        if (context != null) {
            boolean y5 = j0.y(context);
            C1794a c1794a = this.f20828M0;
            if (y5) {
                Context context2 = this.f20839c0;
                if (context2 == null) {
                    return;
                }
                C2019b P5 = new C2018a(new i(this, context2, 0)).P(AbstractC2142f.f24195b);
                g4.e a6 = g4.b.a();
                C1964a c1964a = new C1964a(new j(this, context2, 0), new C0075h(7), 1);
                try {
                    P5.N(new RunnableC1991b(c1964a, a6, 1));
                    c1794a.a(c1964a);
                    return;
                } catch (NullPointerException e) {
                    throw e;
                } catch (Throwable th) {
                    throw Up.h(th, "subscribeActual failed", th);
                }
            }
            C2019b P6 = new C2018a(new CallableC1601d(context, 1)).P(AbstractC2142f.f24195b);
            g4.e a7 = g4.b.a();
            C1964a c1964a2 = new C1964a(new h(this, 5), new C0075h(11), 1);
            try {
                P6.N(new RunnableC1991b(c1964a2, a7, 1));
                c1794a.a(c1964a2);
            } catch (NullPointerException e4) {
                throw e4;
            } catch (Throwable th2) {
                throw Up.h(th2, "subscribeActual failed", th2);
            }
        }
    }

    public final void i0() {
        Context context = this.f20839c0;
        if (context == null) {
            return;
        }
        boolean y5 = j0.y(context);
        C1794a c1794a = this.f20828M0;
        if (y5) {
            C2019b P5 = new C2018a(new i(this, context, 1)).P(AbstractC2142f.f24195b);
            g4.e a6 = g4.b.a();
            C1964a c1964a = new C1964a(new j(this, context, 1), new C0075h(12), 1);
            try {
                P5.N(new RunnableC1991b(c1964a, a6, 1));
                c1794a.a(c1964a);
                return;
            } catch (NullPointerException e) {
                throw e;
            } catch (Throwable th) {
                throw Up.h(th, "subscribeActual failed", th);
            }
        }
        C2019b P6 = new C2018a(new CallableC1601d(context, 2)).P(AbstractC2142f.f24195b);
        g4.e a7 = g4.b.a();
        C1964a c1964a2 = new C1964a(new h(this, 6), new C0075h(13), 1);
        try {
            P6.N(new RunnableC1991b(c1964a2, a7, 1));
            c1794a.a(c1964a2);
        } catch (NullPointerException e4) {
            throw e4;
        } catch (Throwable th2) {
            throw Up.h(th2, "subscribeActual failed", th2);
        }
    }

    public final void j0() {
        Context context = this.f20839c0;
        if (context == null) {
            return;
        }
        String string = context.getString(R.string.now);
        com.luutinhit.weather.network.m m5 = com.luutinhit.weather.network.n.m(context);
        C1794a c1794a = this.f20828M0;
        if (m5 != null) {
            c1794a.a(new C2019b(new C2018a(new B3.m(4, m5, string)).P(AbstractC2142f.f24194a), g4.b.a(), 0).M(new h(this, 0), new C0075h(6)));
        } else {
            c1794a.a(new C2019b(new C2018a(new B3.m(5, context, string)).P(AbstractC2142f.f24195b), g4.b.a(), 0).M(new h(this, 1), new h(this, 2)));
        }
    }

    public final void k0(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            if (g0()) {
                runnable.run();
                return;
            }
            return;
        }
        this.f20829N0.post(new t(21, this, runnable));
    }

    public final void l0(long j6, long j7) {
        float f6;
        String str;
        if (!g0()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        Calendar calendar = this.f20830O0;
        calendar.setTimeInMillis(currentTimeMillis);
        int i6 = calendar.get(12) + (calendar.get(11) * 60);
        calendar.setTimeInMillis(j6);
        int i7 = calendar.get(12) + (calendar.get(11) * 60);
        calendar.setTimeInMillis(j7);
        int i8 = (calendar.get(12) + (calendar.get(11) * 60)) - i7;
        if (i8 > 0) {
            f6 = (i6 - i7) / i8;
        } else {
            f6 = -1.0f;
        }
        m mVar = (m) f20814Y0.get();
        String str2 = "";
        if (mVar == null) {
            str = "";
        } else {
            str = mVar.a(j6);
        }
        if (mVar != null) {
            str2 = mVar.a(j7);
        }
        if (f6 >= 0.0f && f6 <= 1.0f) {
            this.f20858w0.setImageResource(R.drawable.ic_weather_sunset);
            this.f20850o0.setText(R.string.sunset);
            this.f20849n0.setText(str2);
            this.f20848m0.setText(q(R.string.sunrise) + ": " + str);
        } else {
            this.f20858w0.setImageResource(R.drawable.ic_weather_sunrise);
            this.f20850o0.setText(R.string.sunrise);
            this.f20849n0.setText(str);
            this.f20848m0.setText(q(R.string.sunset) + ": " + str2);
        }
        this.f20860y0.setSunriseSunsetTime(f6);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str != null && this.f20839c0 != null && g0()) {
            if ("preference_unit".equals(str)) {
                this.f20822G0 = com.luutinhit.weather.network.n.v(this.f20839c0);
                this.f20832Q0 = false;
                this.f20833R0 = false;
                this.f20834S0 = false;
                if (this.f6197k >= 7) {
                    h0();
                    return;
                }
                return;
            }
            if ("preference_auto_refresh".equals(str) && this.f6197k >= 7) {
                h0();
            }
        }
    }

    @Override // androidx.fragment.app.o
    public final void v(FragmentActivity fragmentActivity) {
        super.v(fragmentActivity);
        Context applicationContext = fragmentActivity.getApplicationContext();
        this.f20839c0 = applicationContext;
        this.f20820E0 = new k0(applicationContext);
        this.f20821F0 = e5.b.x(this.f20839c0);
        this.f20823H0 = (LocationManager) this.f20839c0.getSystemService("location");
    }

    @Override // androidx.fragment.app.o
    public final View x(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        Context m5;
        this.f20831P0 = false;
        if (this.f20839c0 == null && (m5 = m()) != null) {
            Context applicationContext = m5.getApplicationContext();
            this.f20839c0 = applicationContext;
            this.f20820E0 = new k0(applicationContext);
            this.f20821F0 = e5.b.x(this.f20839c0);
            this.f20823H0 = (LocationManager) this.f20839c0.getSystemService("location");
        }
        View inflate = layoutInflater.inflate(R.layout.fragment_weather, viewGroup, false);
        this.f20840d0 = inflate;
        this.f20841e0 = (TextViewCustomFont) inflate.findViewById(R.id.city_name);
        this.f0 = (TextViewCustomFont) this.f20840d0.findViewById(R.id.weather_state);
        this.f20842g0 = (TextViewCustomFont) this.f20840d0.findViewById(R.id.current_temperature);
        this.f20843h0 = (TextViewCustomFont) this.f20840d0.findViewById(R.id.max_temperature);
        this.f20844i0 = (TextViewCustomFont) this.f20840d0.findViewById(R.id.weather_details);
        this.f20845j0 = (TextViewCustomFont) this.f20840d0.findViewById(R.id.temp_and_state);
        this.f20846k0 = (TextViewCustomFont) this.f20840d0.findViewById(R.id.uv_index);
        this.f20847l0 = (TextViewCustomFont) this.f20840d0.findViewById(R.id.uv_index_text);
        this.f20861z0 = (AppCompatSeekBar) this.f20840d0.findViewById(R.id.uv_seekbar);
        this.f20848m0 = (TextViewCustomFont) this.f20840d0.findViewById(R.id.sunrise);
        this.f20849n0 = (TextViewCustomFont) this.f20840d0.findViewById(R.id.sunset);
        this.f20858w0 = (AppCompatImageView) this.f20840d0.findViewById(R.id.icon_sunrise_sunset);
        this.f20850o0 = (TextViewCustomFont) this.f20840d0.findViewById(R.id.title_sunrise_sunset);
        this.f20860y0 = (SunriseSunsetView) this.f20840d0.findViewById(R.id.sunrise_sunset_view);
        this.f20859x0 = (WindCompassView) this.f20840d0.findViewById(R.id.compass_wind_view);
        this.f20851p0 = (TextViewCustomFont) this.f20840d0.findViewById(R.id.rain_volume);
        this.f20852q0 = (TextViewCustomFont) this.f20840d0.findViewById(R.id.feels_like);
        this.f20853r0 = (TextViewCustomFont) this.f20840d0.findViewById(R.id.humidity);
        this.f20854s0 = (TextViewCustomFont) this.f20840d0.findViewById(R.id.dew_point);
        this.f20855t0 = (TextViewCustomFont) this.f20840d0.findViewById(R.id.visibility);
        this.f20856u0 = (TextViewCustomFont) this.f20840d0.findViewById(R.id.pressure);
        this.f20857v0 = (InfoProvided) this.f20840d0.findViewById(R.id.weather_info_provided);
        Context context = this.f20840d0.getContext();
        RecyclerView recyclerView = (RecyclerView) this.f20840d0.findViewById(R.id.hour_forecast);
        this.f20816A0 = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(0));
        this.f20816A0.setHasFixedSize(true);
        this.f20816A0.setItemAnimator(null);
        this.f20816A0.setItemViewCacheSize(12);
        RecyclerView recyclerView2 = (RecyclerView) this.f20840d0.findViewById(R.id.daily_forecast);
        this.f20817B0 = recyclerView2;
        recyclerView2.setLayoutManager(new LinearLayoutManager(1));
        this.f20817B0.setNestedScrollingEnabled(false);
        this.f20817B0.setItemAnimator(null);
        X3.k kVar = new X3.k(context);
        this.f20818C0 = kVar;
        this.f20816A0.setAdapter(kVar);
        X3.i iVar = new X3.i(context);
        this.f20819D0 = iVar;
        this.f20817B0.setAdapter(iVar);
        return this.f20840d0;
    }

    @Override // androidx.fragment.app.o
    public final void z() {
        Context context;
        this.f20831P0 = true;
        if (this.f20837W0 && (context = this.f20839c0) != null) {
            try {
                context.unregisterReceiver(this.f20838X0);
            } catch (Throwable unused) {
            }
            this.f20837W0 = false;
        }
        SharedPreferences sharedPreferences = this.f20821F0;
        if (sharedPreferences != null) {
            sharedPreferences.unregisterOnSharedPreferenceChangeListener(this);
        }
        this.f20827L0.unregisterListener(this);
        this.f20828M0.d();
        this.f20829N0.removeCallbacksAndMessages(null);
        RecyclerView recyclerView = this.f20816A0;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
        RecyclerView recyclerView2 = this.f20817B0;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(null);
        }
        this.f20818C0 = null;
        this.f20819D0 = null;
        this.f20816A0 = null;
        this.f20817B0 = null;
        this.f20840d0 = null;
        this.f20841e0 = null;
        this.f0 = null;
        this.f20842g0 = null;
        this.f20843h0 = null;
        this.f20844i0 = null;
        this.f20845j0 = null;
        this.f20846k0 = null;
        this.f20847l0 = null;
        this.f20861z0 = null;
        this.f20848m0 = null;
        this.f20849n0 = null;
        this.f20858w0 = null;
        this.f20850o0 = null;
        this.f20860y0 = null;
        this.f20859x0 = null;
        this.f20851p0 = null;
        this.f20852q0 = null;
        this.f20853r0 = null;
        this.f20854s0 = null;
        this.f20855t0 = null;
        this.f20856u0 = null;
        this.f20857v0 = null;
        this.f20835T0 = Integer.MIN_VALUE;
        this.U0 = null;
        this.f6183N = true;
    }
}
