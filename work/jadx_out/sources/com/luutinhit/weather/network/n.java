package com.luutinhit.weather.network;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.location.Location;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.renderscript.R;
import com.google.gson.reflect.TypeToken;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.leftpage.widgets.RunnableC1600c;
import com.luutinhit.launcherios.LauncherIOSApplication;
import com.luutinhit.weather.model.openweathermodel.CurrentResponse;
import com.luutinhit.weather.model.openweathermodel.Daily;
import com.luutinhit.weather.model.openweathermodel.DailyResponse;
import com.luutinhit.weather.model.openweathermodel.Hourly;
import com.luutinhit.weather.model.openweathermodel.HourlyResponse;
import com.luutinhit.weather.model.openweathermodel.Main;
import com.luutinhit.weather.model.openweathermodel.Temp;
import com.luutinhit.weather.model.openweathermodel.Weather;
import d4.AbstractC1725a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import m3.C1956d;
import w3.k0;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: b, reason: collision with root package name */
    public static volatile boolean f20968b = false;

    /* renamed from: c, reason: collision with root package name */
    public static volatile boolean f20969c = false;

    /* renamed from: d, reason: collision with root package name */
    public static volatile int f20970d = -1;
    public static volatile int e = -1;

    /* renamed from: f, reason: collision with root package name */
    public static volatile String f20971f;

    /* renamed from: n, reason: collision with root package name */
    public static CurrentResponse f20978n;

    /* renamed from: o, reason: collision with root package name */
    public static String f20979o;

    /* renamed from: p, reason: collision with root package name */
    public static String f20980p;

    /* renamed from: q, reason: collision with root package name */
    public static HourlyResponse f20981q;

    /* renamed from: r, reason: collision with root package name */
    public static String f20982r;

    /* renamed from: s, reason: collision with root package name */
    public static String f20983s;

    /* renamed from: t, reason: collision with root package name */
    public static DailyResponse f20984t;

    /* renamed from: u, reason: collision with root package name */
    public static String f20985u;

    /* renamed from: v, reason: collision with root package name */
    public static String f20986v;

    /* renamed from: w, reason: collision with root package name */
    public static String f20987w;

    /* renamed from: x, reason: collision with root package name */
    public static volatile String f20988x;

    /* renamed from: a, reason: collision with root package name */
    public static final Object f20967a = new Object();
    public static final AtomicBoolean g = new AtomicBoolean(false);

    /* renamed from: h, reason: collision with root package name */
    public static final ExecutorService f20972h = Executors.newSingleThreadExecutor(new com.luutinhit.launcher6.appslibrary.b(4));

    /* renamed from: i, reason: collision with root package name */
    public static final List f20973i = Arrays.asList("af", "al", "ar", "az", "bg", "ca", "cz", "da", "de", "el", "en", "eu", "fa", "fi", "fr", "gl", "he", "hi", "hr", "hu", "id", "it", "ja", "kr", "la", "lt", "mk", "no", "nl", "pl", "pt", "pt_br", "ro", "ru", "sv", "se", "sk", "sl", "sp", "es", "sr", "th", "tr", "ua", "uk", "vi", "zh_cn", "zh_tw", "zu");

    /* renamed from: j, reason: collision with root package name */
    public static final D1.m f20974j = new D1.m(2);

    /* renamed from: k, reason: collision with root package name */
    public static final J4.b f20975k = new J4.b(13);

    /* renamed from: l, reason: collision with root package name */
    public static final ThreadLocal f20976l = new ThreadLocal();

    /* renamed from: m, reason: collision with root package name */
    public static final Object f20977m = new Object();

    /* renamed from: y, reason: collision with root package name */
    public static final Object f20989y = new Object();

    /* renamed from: z, reason: collision with root package name */
    public static volatile String f20990z = "";

    /* renamed from: A, reason: collision with root package name */
    public static volatile long f20960A = 0;

    /* renamed from: B, reason: collision with root package name */
    public static final Object f20961B = new Object();

    /* renamed from: C, reason: collision with root package name */
    public static final AtomicBoolean f20962C = new AtomicBoolean(false);

    /* renamed from: D, reason: collision with root package name */
    public static volatile boolean f20963D = false;

    /* renamed from: E, reason: collision with root package name */
    public static final Object f20964E = new Object();

    /* renamed from: F, reason: collision with root package name */
    public static final ArrayList f20965F = new ArrayList();

    /* renamed from: G, reason: collision with root package name */
    public static final ExecutorService f20966G = Executors.newSingleThreadExecutor(new com.luutinhit.launcher6.appslibrary.b(5));

    public static Object A(File file, Class cls) {
        synchronized (f20961B) {
            if (!file.exists() || !file.isFile() || file.length() == 0) {
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream, StandardCharsets.UTF_8);
                    try {
                        BufferedReader bufferedReader = new BufferedReader(inputStreamReader, 4096);
                        try {
                            D1.m mVar = f20974j;
                            mVar.getClass();
                            Object cast = Z2.d.j(cls).cast(mVar.d(bufferedReader, TypeToken.get(cls)));
                            bufferedReader.close();
                            inputStreamReader.close();
                            fileInputStream.close();
                            return cast;
                        } finally {
                        }
                    } catch (Throwable th) {
                        try {
                            inputStreamReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                file.getName();
                th5.getMessage();
                return null;
            }
        }
    }

    public static void B(LauncherIOSApplication launcherIOSApplication) {
        final Context applicationContext = launcherIOSApplication.getApplicationContext();
        if (!LauncherIOSApplication.b(applicationContext)) {
            AtomicBoolean atomicBoolean = g;
            if (atomicBoolean.compareAndSet(false, true)) {
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("com.luutinhit.launcherios.ACTION_WEATHER_CACHE_UPDATED");
                    intentFilter.addAction("com.luutinhit.launcherios.ACTION_WEATHER_CONFIG_CHANGED");
                    android.support.v4.media.session.i.D(applicationContext, new BroadcastReceiver() { // from class: com.luutinhit.weather.network.WeatherCacheManager$2
                        @Override // android.content.BroadcastReceiver
                        public final void onReceive(Context context, Intent intent) {
                            if (intent != null) {
                                String action = intent.getAction();
                                boolean equals = "com.luutinhit.launcherios.ACTION_WEATHER_CACHE_UPDATED".equals(action);
                                Context context2 = applicationContext;
                                if (equals) {
                                    n.z(context2, intent);
                                    return;
                                }
                                if ("com.luutinhit.launcherios.ACTION_WEATHER_CONFIG_CHANGED".equals(action)) {
                                    String stringExtra = intent.getStringExtra("extra_pref_key");
                                    String stringExtra2 = intent.getStringExtra("extra_pref_value");
                                    if (!TextUtils.isEmpty(stringExtra) && stringExtra2 != null) {
                                        e5.b.x(context2).edit().putString(stringExtra, stringExtra2).apply();
                                    }
                                }
                            }
                        }
                    }, intentFilter, null, 4);
                } catch (Throwable th) {
                    atomicBoolean.set(false);
                    th.getMessage();
                }
            }
        }
    }

    public static int C(int i6, int i7) {
        return (i6 == R.drawable.ic_tornado || i6 == R.drawable.ic_thunderstorm || i6 == R.drawable.ic_hurricane || i6 == R.drawable.ic_snow_sleet || i6 == R.drawable.ic_drizzle || i6 == R.drawable.ic_weather_rain || i6 == R.drawable.ic_heavy_rain || i6 == R.drawable.ic_blowing_snow || i6 == R.drawable.ic_snow || i6 == R.drawable.ic_scattered_snow || i6 == R.drawable.ic_frigid_temps || i6 == R.drawable.ic_hail || i6 == R.drawable.ic_fog || i6 == R.drawable.ic_weather_smoke || i6 == R.drawable.ic_haze || i6 == R.drawable.ic_dust || i6 == R.drawable.ic_hot || i6 == R.drawable.ic_wind || i6 == R.drawable.ic_sunny || i6 == R.drawable.ic_clear_night || i6 == R.drawable.ic_partly_sunny || i6 == R.drawable.ic_partly_cloudy_night || i6 == R.drawable.ic_cloudy) ? i6 : i7;
    }

    public static void D(Context context, Runnable runnable) {
        if (!f20963D) {
            synchronized (f20964E) {
                try {
                    if (!f20963D) {
                        f20965F.add(runnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!f20962C.compareAndSet(false, true)) {
                return;
            }
            f20966G.execute(new RunnableC1600c(context.getApplicationContext(), 1));
        }
    }

    public static double E(double d6) {
        if (!Double.isNaN(d6) && !Double.isInfinite(d6)) {
            return Math.round(d6 * 20.0d) / 20.0d;
        }
        return 0.0d;
    }

    public static void F(Context context, String str, C1956d c1956d, String str2, String str3, double d6, double d7) {
        String name;
        double d8;
        double d9;
        double d10;
        HourlyResponse hourlyResponse;
        DailyResponse dailyResponse;
        long j6;
        long j7;
        double d11;
        long j8;
        boolean z5;
        boolean z6;
        Context applicationContext = context.getApplicationContext();
        long currentTimeMillis = System.currentTimeMillis();
        CurrentResponse currentResponse = (CurrentResponse) c1956d.f22832l;
        HourlyResponse hourlyResponse2 = (HourlyResponse) c1956d.f22833m;
        DailyResponse dailyResponse2 = (DailyResponse) c1956d.f22834n;
        if (!TextUtils.isEmpty(str)) {
            name = str;
        } else {
            name = currentResponse.getName();
        }
        synchronized (f20977m) {
            try {
                f20978n = currentResponse;
                f20979o = str2;
                f20980p = str3;
                if (hourlyResponse2 != null) {
                    f20981q = hourlyResponse2;
                    f20982r = str2;
                    f20983s = str3;
                }
                if (dailyResponse2 != null) {
                    f20984t = dailyResponse2;
                    f20985u = str2;
                    f20986v = str3;
                }
                if (!TextUtils.isEmpty(name)) {
                    f20987w = name;
                }
                f20988x = (String) c1956d.f22835o;
            } catch (Throwable th) {
                throw th;
            }
        }
        D1.m mVar = f20974j;
        N(applicationContext, "current_weather.json", mVar.g(currentResponse));
        if (hourlyResponse2 != null) {
            N(applicationContext, "hourly_weather.json", mVar.g(hourlyResponse2));
        }
        if (dailyResponse2 != null) {
            N(applicationContext, "daily_weather.json", mVar.g(dailyResponse2));
        }
        SharedPreferences o5 = o(applicationContext);
        SharedPreferences.Editor remove = o5.edit().putLong("ts_current", currentTimeMillis).putString("unit_current", str2).putString("lang_current", str3).putString("cached_provider", (String) c1956d.f22835o).putInt("cache_schema_version", 3).putLong("cache_version", o5.getLong("cache_version", 0L) + 1).putLong("last_fetch_start_ms", 0L).remove("last_fetch_key");
        if (hourlyResponse2 != null) {
            remove.putLong("ts_hourly", currentTimeMillis).putString("unit_hourly", str2).putString("lang_hourly", str3);
        }
        if (dailyResponse2 != null) {
            remove.putLong("ts_daily", currentTimeMillis).putString("unit_daily", str2).putString("lang_daily", str3);
        }
        if (!TextUtils.isEmpty(name)) {
            remove.putString("cached_city", name).putString("cached_city_lang", str3);
        }
        if (d6 == 0.0d && d7 == 0.0d && currentResponse.getCoord() != null) {
            d8 = currentResponse.getCoord().getLat();
            d9 = 0.0d;
            d10 = currentResponse.getCoord().getLon();
        } else {
            d8 = d6;
            d9 = 0.0d;
            d10 = d7;
        }
        if (d8 == d9 && d10 == d9) {
            j6 = currentTimeMillis;
            hourlyResponse = hourlyResponse2;
            dailyResponse = dailyResponse2;
        } else {
            long doubleToRawLongBits = Double.doubleToRawLongBits(d8);
            hourlyResponse = hourlyResponse2;
            dailyResponse = dailyResponse2;
            long doubleToRawLongBits2 = Double.doubleToRawLongBits(d10);
            j6 = currentTimeMillis;
            remove.putLong("cached_weather_lat", doubleToRawLongBits).putLong("cached_weather_lon", doubleToRawLongBits2).putString("cached_coord_key", b(d8, d10));
            if (!TextUtils.isEmpty(name)) {
                remove.putLong("cached_city_lat", doubleToRawLongBits).putLong("cached_city_lon", doubleToRawLongBits2).putInt("cached_city_schema", 2);
            }
        }
        if (currentResponse.getSys() != null) {
            long sunrise = currentResponse.getSys().getSunrise();
            long sunset = currentResponse.getSys().getSunset();
            if (sunrise > 0 && sunset > 0) {
                remove.putLong("cached_sunrise_ms", sunrise).putLong("cached_sunset_ms", sunset);
                c(sunrise, sunset);
            }
            double d12 = d8;
            j8 = sunset;
            d11 = d12;
            j7 = sunrise;
        } else {
            j7 = 0;
            d11 = d8;
            j8 = 0;
        }
        remove.apply();
        I(applicationContext, name, currentResponse, str2);
        HourlyResponse hourlyResponse3 = hourlyResponse;
        if (hourlyResponse != null) {
            K(applicationContext, hourlyResponse3);
        }
        DailyResponse dailyResponse3 = dailyResponse;
        if (dailyResponse != null) {
            J(applicationContext, dailyResponse3);
        }
        String str4 = (String) c1956d.f22835o;
        long j9 = j7;
        if (hourlyResponse3 != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        String str5 = name;
        double d13 = d10;
        if (dailyResponse3 != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        y(applicationContext, "BUNDLE", str2, str3, str5, j6, d11, d13, j9, j8, str4, z5, z6);
    }

    public static void G(Context context, String str, double d6, double d7, String str2) {
        if (!TextUtils.isEmpty(str)) {
            Context applicationContext = context.getApplicationContext();
            synchronized (f20977m) {
                f20987w = str;
            }
            SharedPreferences o5 = o(applicationContext);
            boolean equals = str.equals(o5.getString("cached_city", ""));
            SharedPreferences.Editor putString = o5.edit().putString("cached_city", str).putString("cached_city_lang", str2);
            if (d6 != 0.0d || d7 != 0.0d) {
                putString.putLong("cached_city_lat", Double.doubleToRawLongBits(d6)).putLong("cached_city_lon", Double.doubleToRawLongBits(d7)).putInt("cached_city_schema", 2).putLong("cached_lat", Double.doubleToRawLongBits(d6)).putLong("cached_lon", Double.doubleToRawLongBits(d7));
            }
            if (!equals) {
                putString.putLong("cache_version", o5.getLong("cache_version", 0L) + 1);
            }
            putString.apply();
            try {
                e5.b.x(applicationContext).edit().putString("city", str).apply();
            } catch (Throwable unused) {
            }
            if (!equals) {
                y(applicationContext, "CURRENT", o5.getString("unit_current", k(applicationContext)), str2, str, o5.getLong("ts_current", System.currentTimeMillis()), d6, d7, 0L, 0L, null, false, false);
            }
        }
    }

    public static void H(Context context, double d6, double d7) {
        if (d6 != 0.0d || d7 != 0.0d) {
            Context applicationContext = context.getApplicationContext();
            o(applicationContext).edit().putLong("cached_lat", Double.doubleToRawLongBits(d6)).putLong("cached_lon", Double.doubleToRawLongBits(d7)).putLong("cached_loc_ts", System.currentTimeMillis()).apply();
            try {
                SharedPreferences x2 = e5.b.x(applicationContext);
                String valueOf = String.valueOf(d6);
                valueOf.getClass();
                x2.edit().putString("current_lat_location", valueOf).apply();
                SharedPreferences x5 = e5.b.x(applicationContext);
                String valueOf2 = String.valueOf(d7);
                valueOf2.getClass();
                x5.edit().putString("current_lon_location", valueOf2).apply();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public static void I(Context context, String str, CurrentResponse currentResponse, String str2) {
        String str3;
        try {
            k0 k0Var = new k0(context);
            if (!TextUtils.isEmpty(str)) {
                k0Var.i("city", str);
            }
            List<Weather> weather = currentResponse.getWeather();
            if (weather != null && !weather.isEmpty() && weather.get(0) != null) {
                Weather weather2 = weather.get(0);
                k0Var.i("weather_state", weather2.getDescription());
                k0Var.h(weather2.getId(), "current_weather_code");
                if (weather2.getIcon() != null) {
                    str3 = weather2.getIcon();
                } else {
                    str3 = "";
                }
                k0Var.i("current_weather_icon", str3);
                k0Var.f24797a.edit().remove("current_drawable_id").apply();
            }
            Main main = currentResponse.getMain();
            if (main != null) {
                k0Var.i("humidity", context.getString(R.string.humidity_value, main.getHumidity()));
                k0Var.i("current_temp", main.getTemp() + String.valueOf((char) 176));
                k0Var.i("feels_like", main.getFeelsLike() + String.valueOf((char) 176));
            }
            k0Var.i("CURRENT_DAY", String.valueOf(currentResponse.getDt()));
            k0Var.i("weather_cache_unit", str2);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static void J(Context context, DailyResponse dailyResponse) {
        Temp temp;
        try {
            List<Daily> list = dailyResponse.getList();
            if (list != null && !list.isEmpty() && list.get(0) != null && (temp = list.get(0).getTemp()) != null) {
                SharedPreferences x2 = e5.b.x(context);
                String str = temp.getMin() + String.valueOf((char) 176);
                str.getClass();
                x2.edit().putString("current_temp_low", str).apply();
                String str2 = temp.getMax() + String.valueOf((char) 176);
                str2.getClass();
                x2.edit().putString("current_temp_high", str2).apply();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static void K(Context context, HourlyResponse hourlyResponse) {
        int i6;
        int i7;
        try {
            List<Hourly> list = hourlyResponse.getList();
            if (list != null && !list.isEmpty()) {
                int min = Math.min(list.size(), 6);
                ArrayList arrayList = new ArrayList(min);
                ArrayList arrayList2 = new ArrayList(min);
                ArrayList arrayList3 = new ArrayList(min);
                ArrayList arrayList4 = new ArrayList(min);
                SimpleDateFormat r5 = r();
                for (int i8 = 0; i8 < min; i8++) {
                    Hourly hourly = list.get(i8);
                    if (hourly != null) {
                        arrayList.add(r5.format(Long.valueOf(hourly.getDt())));
                        Main main = hourly.getMain();
                        StringBuilder sb = new StringBuilder();
                        if (main != null) {
                            i6 = main.getTemp();
                        } else {
                            i6 = 0;
                        }
                        sb.append(i6);
                        sb.append(String.valueOf((char) 176));
                        arrayList2.add(sb.toString());
                        List<Weather> weather = hourly.getWeather();
                        String str = "";
                        if (weather != null && !weather.isEmpty() && weather.get(0) != null) {
                            i7 = weather.get(0).getId();
                            if (weather.get(0).getIcon() != null) {
                                str = weather.get(0).getIcon();
                            }
                        } else {
                            i7 = 803;
                        }
                        arrayList3.add(Integer.valueOf(i7));
                        arrayList4.add(str);
                    }
                }
                if (!arrayList.isEmpty()) {
                    k0 k0Var = new k0(context);
                    SharedPreferences sharedPreferences = k0Var.f24797a;
                    k0Var.j("daily_weather_day", arrayList);
                    k0Var.j("daily_weather_temp_low", arrayList2);
                    sharedPreferences.edit().putString("hourly_weather_codes", TextUtils.join("‚‗‚", (Integer[]) arrayList3.toArray(new Integer[0]))).apply();
                    k0Var.j("hourly_weather_icons", arrayList4);
                    sharedPreferences.edit().remove("daily_weather_drawable_id").apply();
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static void L(int i6) {
        if (i6 < 60 && i6 != 15) {
            return;
        }
        synchronized (f20977m) {
            f20981q = null;
            f20984t = null;
        }
    }

    public static boolean M(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        synchronized (f20989y) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (str.equals(f20990z) && f20960A > 0 && elapsedRealtime - f20960A >= 0 && elapsedRealtime - f20960A < 5000) {
                return false;
            }
            try {
                SharedPreferences o5 = o(applicationContext);
                long currentTimeMillis = System.currentTimeMillis();
                long j6 = o5.getLong("last_fetch_start_ms", 0L);
                if (str.equals(o5.getString("last_fetch_key", "")) && j6 > 0) {
                    long j7 = currentTimeMillis - j6;
                    if (j7 >= 0 && j7 < 5000) {
                        return false;
                    }
                }
                o5.edit().putLong("last_fetch_start_ms", currentTimeMillis).putString("last_fetch_key", str).apply();
            } catch (Throwable unused) {
            }
            f20990z = str;
            f20960A = elapsedRealtime;
            try {
                Intent intent = new Intent("com.luutinhit.launcherios.ACTION_WEATHER_CACHE_UPDATED");
                intent.setPackage(applicationContext.getPackageName());
                intent.putExtra("extra_weather_source_process", LauncherIOSApplication.a(applicationContext));
                intent.putExtra("extra_weather_fetch_claim_only", true);
                intent.putExtra("extra_weather_flight_key", str);
                applicationContext.sendBroadcast(intent);
            } catch (Throwable unused2) {
            }
            return true;
        }
    }

    public static void N(Context context, String str, String str2) {
        if (str2 != null) {
            synchronized (f20961B) {
                File filesDir = context.getFilesDir();
                File file = new File(filesDir, str);
                File file2 = new File(filesDir, str.concat(".tmp"));
                byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        fileOutputStream.write(bytes);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        if (file2.renameTo(file)) {
                            return;
                        }
                        try {
                            FileOutputStream openFileOutput = context.openFileOutput(str, 0);
                            try {
                                openFileOutput.write(bytes);
                                openFileOutput.close();
                            } finally {
                            }
                        } catch (Throwable th) {
                            try {
                                th.getMessage();
                            } finally {
                                file2.delete();
                            }
                        }
                    } finally {
                    }
                } catch (Throwable th2) {
                    th2.getMessage();
                }
            }
        }
    }

    public static void a(Context context, long j6, long j7, long j8) {
        try {
            Context applicationContext = context.getApplicationContext();
            Intent intent = new Intent("com.luutinhit.launcherios.ACTION_WEATHER_CACHE_UPDATED");
            intent.setPackage(applicationContext.getPackageName());
            intent.putExtra("extra_weather_source_process", LauncherIOSApplication.a(applicationContext));
            intent.putExtra("extra_weather_cooldown_only", true);
            intent.putExtra("extra_weather_cb_global", j6);
            intent.putExtra("extra_weather_cb_vc", j7);
            intent.putExtra("extra_weather_cb_owm", j8);
            applicationContext.sendBroadcast(intent);
        } catch (Throwable unused) {
        }
    }

    public static String b(double d6, double d7) {
        return String.format(Locale.US, "%.2f,%.2f", Double.valueOf(E(d6)), Double.valueOf(E(d7)));
    }

    public static void c(long j6, long j7) {
        if (j6 > 0 && j7 > 0) {
            try {
                TimeZone timeZone = TimeZone.getDefault();
                Calendar calendar = Calendar.getInstance(timeZone);
                calendar.setTimeInMillis(j6);
                int i6 = (calendar.get(11) * 60) + calendar.get(12);
                calendar.setTimeInMillis(j7);
                int i7 = (calendar.get(11) * 60) + calendar.get(12);
                if (i6 > 0 && i7 > i6) {
                    synchronized (f20967a) {
                        f20970d = i6;
                        e = i7;
                        f20971f = timeZone.getID();
                        f20969c = true;
                        f20968b = true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void d(Context context, String str) {
        synchronized (f20989y) {
            if (str.equals(f20990z)) {
                f20990z = "";
                f20960A = 0L;
            }
            try {
                SharedPreferences o5 = o(context.getApplicationContext());
                if (str.equals(o5.getString("last_fetch_key", ""))) {
                    o5.edit().putLong("last_fetch_start_ms", 0L).remove("last_fetch_key").apply();
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static String e() {
        String language = Locale.getDefault().getLanguage();
        if (f20973i.contains(language)) {
            return language;
        }
        return "en";
    }

    public static long f(Context context) {
        return o(context).getLong("cache_version", 0L);
    }

    public static String g(Context context) {
        Object obj = f20977m;
        synchronized (obj) {
            try {
                if (!TextUtils.isEmpty(f20987w)) {
                    return f20987w;
                }
                Context applicationContext = context.getApplicationContext();
                String string = o(applicationContext).getString("cached_city", "");
                if (TextUtils.isEmpty(string)) {
                    string = e5.b.x(applicationContext).getString("city", "");
                }
                if (!TextUtils.isEmpty(string)) {
                    synchronized (obj) {
                        f20987w = string;
                    }
                    return string;
                }
                return string;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static CurrentResponse h(Context context, String str, String str2) {
        Context applicationContext = context.getApplicationContext();
        if (str == null) {
            k(applicationContext);
        }
        if (str2 == null) {
            e();
        }
        Object obj = f20977m;
        synchronized (obj) {
            try {
                CurrentResponse currentResponse = f20978n;
                if (currentResponse != null) {
                    return currentResponse;
                }
                CurrentResponse currentResponse2 = (CurrentResponse) A(new File(applicationContext.getFilesDir(), "current_weather.json"), CurrentResponse.class);
                if (currentResponse2 != null && currentResponse2.getMain() == null && (currentResponse2.getWeather() == null || currentResponse2.getWeather().isEmpty())) {
                    currentResponse2 = null;
                }
                if (currentResponse2 != null) {
                    SharedPreferences sharedPreferences = applicationContext.getApplicationContext().getSharedPreferences("weather_shared_cache_meta", 0);
                    synchronized (obj) {
                        f20978n = currentResponse2;
                        f20979o = sharedPreferences.getString("unit_current", "");
                        f20980p = sharedPreferences.getString("lang_current", "");
                    }
                    return currentResponse2;
                }
                return currentResponse2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static DailyResponse i(Context context, String str, String str2) {
        Context applicationContext = context.getApplicationContext();
        if (str == null) {
            k(applicationContext);
        }
        if (str2 == null) {
            e();
        }
        Object obj = f20977m;
        synchronized (obj) {
            try {
                DailyResponse dailyResponse = f20984t;
                if (dailyResponse != null) {
                    return dailyResponse;
                }
                DailyResponse dailyResponse2 = (DailyResponse) A(new File(applicationContext.getFilesDir(), "daily_weather.json"), DailyResponse.class);
                if (dailyResponse2 != null) {
                    SharedPreferences sharedPreferences = applicationContext.getApplicationContext().getSharedPreferences("weather_shared_cache_meta", 0);
                    synchronized (obj) {
                        f20984t = dailyResponse2;
                        f20985u = sharedPreferences.getString("unit_daily", "");
                        f20986v = sharedPreferences.getString("lang_daily", "");
                    }
                    return dailyResponse2;
                }
                return dailyResponse2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static HourlyResponse j(Context context, String str, String str2) {
        Context applicationContext = context.getApplicationContext();
        if (str == null) {
            k(applicationContext);
        }
        if (str2 == null) {
            e();
        }
        Object obj = f20977m;
        synchronized (obj) {
            try {
                HourlyResponse hourlyResponse = f20981q;
                if (hourlyResponse != null) {
                    return hourlyResponse;
                }
                HourlyResponse hourlyResponse2 = (HourlyResponse) A(new File(applicationContext.getFilesDir(), "hourly_weather.json"), HourlyResponse.class);
                if (hourlyResponse2 != null) {
                    SharedPreferences sharedPreferences = applicationContext.getApplicationContext().getSharedPreferences("weather_shared_cache_meta", 0);
                    synchronized (obj) {
                        f20981q = hourlyResponse2;
                        f20982r = sharedPreferences.getString("unit_hourly", "");
                        f20983s = sharedPreferences.getString("lang_hourly", "");
                    }
                    return hourlyResponse2;
                }
                return hourlyResponse2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String k(Context context) {
        if (v(context)) {
            return "C";
        }
        return "F";
    }

    public static long l(Context context) {
        long j6;
        SharedPreferences e4;
        long p5 = p(context);
        long j7 = AbstractC1725a.g;
        long j8 = 0;
        if (j7 < 0) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                j7 = 0;
            } else {
                synchronized (AbstractC1725a.f21115a) {
                    if (AbstractC1725a.g >= 0) {
                        j6 = AbstractC1725a.g;
                    } else {
                        try {
                            e4 = AbstractC1725a.e(context);
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                        if (e4.contains("device_refresh_jitter_ms")) {
                            j6 = Math.max(0L, Math.min(900000L, e4.getLong("device_refresh_jitter_ms", 0L)));
                            AbstractC1725a.g = j6;
                        } else {
                            j8 = (long) (AbstractC1725a.f21116b.nextDouble() * 900000.0d);
                            e4.edit().putLong("device_refresh_jitter_ms", j8).apply();
                            j6 = j8;
                            AbstractC1725a.g = j6;
                        }
                    }
                }
                j7 = j6;
            }
        }
        return p5 + j7;
    }

    public static m m(Context context) {
        HourlyResponse hourlyResponse;
        DailyResponse dailyResponse;
        synchronized (f20977m) {
            CurrentResponse currentResponse = f20978n;
            if (currentResponse != null && (hourlyResponse = f20981q) != null && (dailyResponse = f20984t) != null) {
                String str = f20987w;
                String str2 = f20979o;
                String str3 = f20980p;
                if (str2 != null && str2.equals(f20982r) && str2.equals(f20985u) && str3 != null && str3.equals(f20983s) && str3.equals(f20986v)) {
                    Context applicationContext = context.getApplicationContext();
                    String k5 = k(applicationContext);
                    String e4 = e();
                    if (k5.equals(str2) && e4.equals(str3)) {
                        long l2 = l(applicationContext);
                        if (t(applicationContext, 1, k5, e4, l2, 0.0d, 0.0d) && t(applicationContext, 2, k5, e4, l2, 0.0d, 0.0d) && t(applicationContext, 3, k5, e4, l2, 0.0d, 0.0d)) {
                            return new m(str, currentResponse, hourlyResponse, dailyResponse, true, f(applicationContext), f20988x);
                        }
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
    }

    public static double[] n(Context context) {
        String str;
        double d6;
        double d7;
        Context applicationContext = context.getApplicationContext();
        SharedPreferences o5 = o(applicationContext);
        if (o5.contains("cached_lat") && o5.contains("cached_lon")) {
            double longBitsToDouble = Double.longBitsToDouble(o5.getLong("cached_lat", 0L));
            double longBitsToDouble2 = Double.longBitsToDouble(o5.getLong("cached_lon", 0L));
            if (longBitsToDouble != 0.0d || longBitsToDouble2 != 0.0d) {
                return new double[]{longBitsToDouble, longBitsToDouble2};
            }
        }
        if (o5.contains("cached_city_lat") && o5.contains("cached_city_lon")) {
            double longBitsToDouble3 = Double.longBitsToDouble(o5.getLong("cached_city_lat", 0L));
            double longBitsToDouble4 = Double.longBitsToDouble(o5.getLong("cached_city_lon", 0L));
            if (longBitsToDouble3 != 0.0d || longBitsToDouble4 != 0.0d) {
                return new double[]{longBitsToDouble3, longBitsToDouble4};
            }
        }
        try {
            SharedPreferences x2 = e5.b.x(applicationContext);
            try {
                d6 = Double.parseDouble(x2.getString("current_lat_location", ""));
            } catch (NumberFormatException unused) {
                d6 = 0.0d;
            }
            try {
                d7 = Double.parseDouble(x2.getString("current_lon_location", ""));
            } catch (NumberFormatException unused2) {
                d7 = 0.0d;
            }
            if (d6 != 0.0d || d7 != 0.0d) {
                return new double[]{d6, d7};
            }
        } catch (Throwable unused3) {
        }
        synchronized (f20977m) {
            try {
                CurrentResponse currentResponse = f20978n;
                if (currentResponse != null && currentResponse.getCoord() != null) {
                    double lat = f20978n.getCoord().getLat();
                    double lon = f20978n.getCoord().getLon();
                    if (lat != 0.0d || lon != 0.0d) {
                        return new double[]{lat, lon};
                    }
                }
                if (v(applicationContext)) {
                    str = "C";
                } else {
                    str = "F";
                }
                CurrentResponse h6 = h(applicationContext, str, e());
                if (h6 != null && h6.getCoord() != null) {
                    double lat2 = h6.getCoord().getLat();
                    double lon2 = h6.getCoord().getLon();
                    if (lat2 != 0.0d || lon2 != 0.0d) {
                        return new double[]{lat2, lon2};
                    }
                    return null;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static SharedPreferences o(Context context) {
        return context.getApplicationContext().getSharedPreferences("weather_shared_cache_meta", 0);
    }

    public static long p(Context context) {
        int i6 = 1;
        try {
            i6 = Math.max(1, Integer.parseInt(e5.b.x(context.getApplicationContext()).getString("preference_auto_refresh", "1")));
        } catch (Throwable th) {
            th.getMessage();
        }
        return i6 * 3600000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int q(int i6, String str) {
        char c6;
        switch (i6) {
            case 36:
                return R.drawable.ic_hot;
            case 200:
            case 201:
            case 202:
            case 210:
            case 211:
            case 221:
            case 230:
            case 231:
                return R.drawable.ic_thunderstorm;
            case 212:
            case 232:
                return R.drawable.ic_hurricane;
            case Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT /* 300 */:
            case 301:
            case 302:
            case 310:
            case 311:
            case 312:
            case 313:
            case 314:
            case 321:
                return R.drawable.ic_drizzle;
            case 500:
            case 501:
                return R.drawable.ic_weather_rain;
            case 502:
            case 503:
            case 504:
                return R.drawable.ic_heavy_rain;
            case 511:
                return R.drawable.ic_frigid_temps;
            case 520:
            case 521:
            case 522:
            case 531:
            case 771:
                return R.drawable.ic_hail;
            case 600:
            case 601:
            case 602:
                return R.drawable.ic_blowing_snow;
            case 611:
            case 612:
            case 613:
                return R.drawable.ic_snow_sleet;
            case 615:
            case 616:
                return R.drawable.ic_snow;
            case 620:
            case 621:
            case 622:
                return R.drawable.ic_scattered_snow;
            case 701:
            case 741:
                return R.drawable.ic_fog;
            case 711:
                return R.drawable.ic_weather_smoke;
            case 721:
            case 762:
                return R.drawable.ic_haze;
            case 731:
            case 761:
                return R.drawable.ic_dust;
            case 751:
                return R.drawable.ic_wind;
            case 781:
                return R.drawable.ic_tornado;
            case 800:
            case 801:
            case 802:
            case 803:
            case 804:
                if (str != null) {
                    switch (str.hashCode()) {
                        case 47747:
                            if (str.equals("01d")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 47757:
                            if (str.equals("01n")) {
                                c6 = 1;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 47778:
                            if (str.equals("02d")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 47788:
                            if (str.equals("02n")) {
                                c6 = 3;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 47809:
                            if (str.equals("03d")) {
                                c6 = 4;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 47819:
                            if (str.equals("03n")) {
                                c6 = 5;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 47840:
                            if (str.equals("04d")) {
                                c6 = 6;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 47850:
                            if (str.equals("04n")) {
                                c6 = 7;
                                break;
                            }
                            c6 = 65535;
                            break;
                        default:
                            c6 = 65535;
                            break;
                    }
                    if (c6 != 0) {
                        if (c6 != 1) {
                            if (c6 != 2) {
                                if (c6 == 3) {
                                    return R.drawable.ic_partly_cloudy_night;
                                }
                            } else {
                                return R.drawable.ic_partly_sunny;
                            }
                        } else {
                            return R.drawable.ic_clear_night;
                        }
                    } else {
                        return R.drawable.ic_sunny;
                    }
                }
                return R.drawable.ic_cloudy;
            default:
                return R.drawable.ic_cloudy;
        }
    }

    public static SimpleDateFormat r() {
        Locale locale = Locale.getDefault();
        ThreadLocal threadLocal = f20976l;
        Locale locale2 = (Locale) threadLocal.get();
        J4.b bVar = f20975k;
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) bVar.get();
        if (simpleDateFormat != null && locale.equals(locale2)) {
            return simpleDateFormat;
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("HH", locale);
        bVar.set(simpleDateFormat2);
        threadLocal.set(locale);
        return simpleDateFormat2;
    }

    public static void s() {
        synchronized (f20967a) {
            f20968b = false;
            f20969c = false;
            f20970d = -1;
            e = -1;
            f20971f = null;
        }
    }

    public static boolean t(Context context, int i6, String str, String str2, long j6, double d6, double d7) {
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z5;
        Context applicationContext = context.getApplicationContext();
        SharedPreferences o5 = o(applicationContext);
        long p5 = p(applicationContext);
        long l2 = l(applicationContext);
        if (j6 < p5) {
            l2 = Math.max(1L, j6);
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (((d6 != 0.0d || d7 != 0.0d) && !u(applicationContext, d6, d7)) || (i6 == 1 && o5.getInt("cached_city_schema", 0) < 2)) {
            return false;
        }
        int a6 = u.f.a(i6);
        if (a6 != 0) {
            if (a6 != 1) {
                str3 = "ts_daily";
                str4 = "unit_daily";
                str5 = "lang_daily";
                str6 = "daily_weather.json";
            } else {
                str3 = "ts_hourly";
                str4 = "unit_hourly";
                str5 = "lang_hourly";
                str6 = "hourly_weather.json";
            }
        } else {
            str3 = "ts_current";
            str4 = "unit_current";
            str5 = "lang_current";
            str6 = "current_weather.json";
        }
        long j7 = o5.getLong(str3, 0L);
        String string = o5.getString(str4, "");
        String string2 = o5.getString(str5, "");
        if (j7 > 0) {
            if (!str.equals(string)) {
                return false;
            }
            if (!TextUtils.isEmpty(string2) && !str2.equals(string2)) {
                return false;
            }
            long j8 = currentTimeMillis - j7;
            if (j8 < 0 || j8 >= l2) {
                return false;
            }
            synchronized (f20977m) {
                try {
                    int a7 = u.f.a(i6);
                    if (a7 != 0) {
                        if (a7 != 1) {
                            if (f20984t == null || !str.equals(f20985u) || (!TextUtils.isEmpty(f20986v) && !str2.equals(f20986v))) {
                                z5 = false;
                            }
                            z5 = true;
                        } else if (f20981q != null && str.equals(f20982r) && (TextUtils.isEmpty(f20983s) || str2.equals(f20983s))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    } else if (f20978n != null && str.equals(f20979o) && (TextUtils.isEmpty(f20980p) || str2.equals(f20980p))) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } finally {
                }
            }
            if (!z5) {
                File file = new File(applicationContext.getFilesDir(), str6);
                if (!file.exists() || !file.isFile() || file.length() <= 0) {
                    return false;
                }
            }
        } else {
            if (!str.equals(e5.b.x(applicationContext).getString("weather_cache_unit", ""))) {
                return false;
            }
            File file2 = new File(applicationContext.getFilesDir(), str6);
            if (!file2.exists() || !file2.isFile() || file2.length() == 0) {
                return false;
            }
            long lastModified = file2.lastModified();
            if (lastModified <= 0 || currentTimeMillis - lastModified >= l2) {
                return false;
            }
        }
        return true;
    }

    public static boolean u(Context context, double d6, double d7) {
        double d8;
        double d9;
        CurrentResponse h6;
        if (d6 != 0.0d || d7 != 0.0d) {
            Context applicationContext = context.getApplicationContext();
            SharedPreferences o5 = o(applicationContext);
            String string = o5.getString("cached_coord_key", "");
            if (TextUtils.isEmpty(string)) {
                if (o5.contains("cached_weather_lat") && o5.contains("cached_weather_lon")) {
                    d8 = Double.longBitsToDouble(o5.getLong("cached_weather_lat", 0L));
                    d9 = Double.longBitsToDouble(o5.getLong("cached_weather_lon", 0L));
                } else if (Looper.myLooper() != Looper.getMainLooper() && (h6 = h(applicationContext, null, null)) != null && h6.getCoord() != null) {
                    double lat = h6.getCoord().getLat();
                    double lon = h6.getCoord().getLon();
                    if (lat == 0.0d && lon == 0.0d) {
                        d8 = lat;
                        d9 = lon;
                    } else {
                        String b2 = b(lat, lon);
                        o5.edit().putLong("cached_weather_lat", Double.doubleToRawLongBits(lat)).putLong("cached_weather_lon", Double.doubleToRawLongBits(lon)).putString("cached_coord_key", b2).apply();
                        return b2.equals(b(d6, d7));
                    }
                } else {
                    d8 = 0.0d;
                    d9 = 0.0d;
                }
                if (d8 == 0.0d && d9 == 0.0d) {
                    return true;
                }
                string = b(d8, d9);
            }
            return string.equals(b(d6, d7));
        }
        return true;
    }

    public static boolean v(Context context) {
        try {
            return "1".equals(e5.b.x(context.getApplicationContext()).getString("preference_unit", "1"));
        } catch (Throwable th) {
            th.getMessage();
            return true;
        }
    }

    public static boolean w(Context context, double d6, double d7) {
        double d8;
        double d9;
        CurrentResponse h6;
        if (d6 != 0.0d || d7 != 0.0d) {
            Context applicationContext = context.getApplicationContext();
            SharedPreferences o5 = o(applicationContext);
            if (o5.contains("cached_weather_lat") && o5.contains("cached_weather_lon")) {
                double longBitsToDouble = Double.longBitsToDouble(o5.getLong("cached_weather_lat", 0L));
                d9 = Double.longBitsToDouble(o5.getLong("cached_weather_lon", 0L));
                d8 = longBitsToDouble;
            } else if (Looper.myLooper() != Looper.getMainLooper() && (h6 = h(applicationContext, null, null)) != null && h6.getCoord() != null) {
                double lat = h6.getCoord().getLat();
                double lon = h6.getCoord().getLon();
                if (lat != 0.0d || lon != 0.0d) {
                    o5.edit().putLong("cached_weather_lat", Double.doubleToRawLongBits(lat)).putLong("cached_weather_lon", Double.doubleToRawLongBits(lon)).apply();
                }
                d8 = lat;
                d9 = lon;
            } else {
                d8 = 0.0d;
                d9 = 0.0d;
            }
            if (d8 != 0.0d || d9 != 0.0d) {
                float[] fArr = new float[1];
                Location.distanceBetween(d6, d7, d8, d9, fArr);
                if (fArr[0] > 2000.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static m x(Context context) {
        boolean z5;
        String str;
        DailyResponse dailyResponse;
        String str2;
        Context applicationContext = context.getApplicationContext();
        String k5 = k(applicationContext);
        String e4 = e();
        String g5 = g(applicationContext);
        CurrentResponse h6 = h(applicationContext, k5, e4);
        HourlyResponse j6 = j(applicationContext, k5, e4);
        DailyResponse i6 = i(applicationContext, k5, e4);
        long l2 = l(applicationContext);
        if (t(applicationContext, 1, k5, e4, l2, 0.0d, 0.0d) && t(applicationContext, 2, k5, e4, l2, 0.0d, 0.0d) && t(applicationContext, 3, k5, e4, l2, 0.0d, 0.0d) && h6 != null && j6 != null && i6 != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        long f6 = f(applicationContext);
        String str3 = f20988x;
        if (TextUtils.isEmpty(str3)) {
            Context applicationContext2 = applicationContext.getApplicationContext();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                try {
                    str3 = o(applicationContext2).getString("cached_provider", "");
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(str3)) {
                    f20988x = str3;
                } else {
                    File file = new File(applicationContext2.getFilesDir(), "current_weather.json");
                    if (file.exists() && file.length() > 0) {
                        f20988x = "open_weather";
                        str = g5;
                        dailyResponse = i6;
                        str2 = "open_weather";
                        return new m(str, h6, j6, dailyResponse, z5, f6, str2);
                    }
                }
            }
            dailyResponse = i6;
            str2 = "visual_crossing";
            str = g5;
            return new m(str, h6, j6, dailyResponse, z5, f6, str2);
        }
        str = g5;
        dailyResponse = i6;
        str2 = str3;
        return new m(str, h6, j6, dailyResponse, z5, f6, str2);
    }

    public static void y(Context context, String str, String str2, String str3, String str4, long j6, double d6, double d7, long j7, long j8, String str5, boolean z5, boolean z6) {
        try {
            Intent intent = new Intent("com.luutinhit.launcherios.ACTION_WEATHER_CACHE_UPDATED");
            intent.setPackage(context.getPackageName());
            intent.putExtra("extra_weather_source_process", LauncherIOSApplication.a(context));
            intent.putExtra("extra_weather_endpoint", str);
            intent.putExtra("extra_weather_unit", str2);
            intent.putExtra("extra_weather_lang", str3);
            if (!TextUtils.isEmpty(str4)) {
                intent.putExtra("extra_weather_city", str4);
            }
            intent.putExtra("extra_weather_ts", j6);
            if (d6 != 0.0d || d7 != 0.0d) {
                intent.putExtra("extra_weather_lat", d6);
                intent.putExtra("extra_weather_lon", d7);
            }
            if (j7 > 0 && j8 > 0) {
                intent.putExtra("extra_weather_sunrise_ms", j7);
                intent.putExtra("extra_weather_sunset_ms", j8);
            }
            if (!TextUtils.isEmpty(str5)) {
                intent.putExtra("extra_weather_provider", str5);
            }
            intent.putExtra("extra_has_hourly", z5);
            intent.putExtra("extra_has_daily", z6);
            AbstractC1725a.d(context);
            intent.putExtra("extra_weather_cb_global", AbstractC1725a.f21118d);
            AbstractC1725a.d(context);
            intent.putExtra("extra_weather_cb_vc", AbstractC1725a.e);
            AbstractC1725a.d(context);
            intent.putExtra("extra_weather_cb_owm", AbstractC1725a.f21119f);
            context.sendBroadcast(intent);
        } catch (Throwable unused) {
        }
    }

    public static void z(Context context, Intent intent) {
        final Context applicationContext = context.getApplicationContext();
        String stringExtra = intent.getStringExtra("extra_weather_source_process");
        String a6 = LauncherIOSApplication.a(applicationContext);
        if (TextUtils.isEmpty(stringExtra) || !stringExtra.equals(a6)) {
            if (intent.getBooleanExtra("extra_weather_fetch_claim_only", false)) {
                String stringExtra2 = intent.getStringExtra("extra_weather_flight_key");
                if (!TextUtils.isEmpty(stringExtra2)) {
                    synchronized (f20989y) {
                        f20990z = stringExtra2;
                        f20960A = SystemClock.elapsedRealtime();
                    }
                    return;
                }
                return;
            }
            final long longExtra = intent.getLongExtra("extra_weather_cb_global", 0L);
            final long longExtra2 = intent.getLongExtra("extra_weather_cb_vc", 0L);
            final long longExtra3 = intent.getLongExtra("extra_weather_cb_owm", 0L);
            if (intent.getBooleanExtra("extra_weather_cooldown_only", false)) {
                f20972h.execute(new Runnable() { // from class: com.luutinhit.weather.network.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC1725a.a(applicationContext, longExtra, longExtra2, longExtra3);
                    }
                });
                return;
            }
            final String stringExtra3 = intent.getStringExtra("extra_weather_endpoint");
            final String stringExtra4 = intent.getStringExtra("extra_weather_unit");
            final String stringExtra5 = intent.getStringExtra("extra_weather_lang");
            final String stringExtra6 = intent.getStringExtra("extra_weather_city");
            final String stringExtra7 = intent.getStringExtra("extra_weather_provider");
            final boolean booleanExtra = intent.getBooleanExtra("extra_has_hourly", false);
            final boolean booleanExtra2 = intent.getBooleanExtra("extra_has_daily", false);
            final long longExtra4 = intent.getLongExtra("extra_weather_ts", System.currentTimeMillis());
            final double doubleExtra = intent.getDoubleExtra("extra_weather_lat", 0.0d);
            final double doubleExtra2 = intent.getDoubleExtra("extra_weather_lon", 0.0d);
            final long longExtra5 = intent.getLongExtra("extra_weather_sunrise_ms", 0L);
            final long longExtra6 = intent.getLongExtra("extra_weather_sunset_ms", 0L);
            if ("BUNDLE".equals(stringExtra3) || "CURRENT".equals(stringExtra3)) {
                synchronized (f20989y) {
                    f20990z = "";
                    f20960A = 0L;
                }
            }
            synchronized (f20977m) {
                try {
                    if (!TextUtils.isEmpty(stringExtra7)) {
                        f20988x = stringExtra7;
                    }
                    if ("BUNDLE".equals(stringExtra3)) {
                        f20978n = null;
                        if (booleanExtra) {
                            f20981q = null;
                        }
                        if (booleanExtra2) {
                            f20984t = null;
                        }
                        if (!TextUtils.isEmpty(stringExtra6)) {
                            f20987w = stringExtra6;
                        }
                    } else if ("CURRENT".equals(stringExtra3)) {
                        f20978n = null;
                        if (!TextUtils.isEmpty(stringExtra6)) {
                            f20987w = stringExtra6;
                        }
                    } else if ("HOURLY".equals(stringExtra3)) {
                        f20981q = null;
                    } else if ("DAILY".equals(stringExtra3)) {
                        f20984t = null;
                    } else {
                        f20978n = null;
                        f20981q = null;
                        f20984t = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (longExtra5 > 0 && longExtra6 > 0) {
                c(longExtra5, longExtra6);
            } else if ("CURRENT".equals(stringExtra3) || "BUNDLE".equals(stringExtra3)) {
                s();
            }
            f20972h.execute(new Runnable() { // from class: com.luutinhit.weather.network.l
                @Override // java.lang.Runnable
                public final void run() {
                    double d6;
                    int i6;
                    Context context2;
                    String str;
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    DailyResponse i7;
                    DailyResponse i8;
                    HourlyResponse j6;
                    Context context3 = applicationContext;
                    long j7 = longExtra;
                    long j8 = longExtra2;
                    long j9 = longExtra3;
                    String str6 = stringExtra7;
                    String str7 = stringExtra3;
                    try {
                        AbstractC1725a.a(context3, j7, j8, j9);
                        SharedPreferences o5 = n.o(context3);
                        SharedPreferences.Editor putLong = o5.edit().putLong("cache_version", o5.getLong("cache_version", 0L) + 1);
                        if (!TextUtils.isEmpty(str6)) {
                            putLong.putString("cached_provider", str6);
                        }
                        double d7 = doubleExtra;
                        double d8 = doubleExtra2;
                        long j10 = longExtra4;
                        int i9 = (d7 > 0.0d ? 1 : (d7 == 0.0d ? 0 : -1));
                        if (i9 == 0 && d8 == 0.0d) {
                            context2 = context3;
                            d6 = 0.0d;
                            i6 = i9;
                        } else {
                            long doubleToRawLongBits = Double.doubleToRawLongBits(d7);
                            long doubleToRawLongBits2 = Double.doubleToRawLongBits(d8);
                            d6 = 0.0d;
                            i6 = i9;
                            context2 = context3;
                            putLong.putLong("cached_weather_lat", doubleToRawLongBits).putLong("cached_weather_lon", doubleToRawLongBits2).putString("cached_coord_key", n.b(d7, d8)).putLong("cached_lat", doubleToRawLongBits).putLong("cached_lon", doubleToRawLongBits2).putLong("cached_loc_ts", j10);
                        }
                        boolean equals = "BUNDLE".equals(str7);
                        String str8 = stringExtra4;
                        String str9 = stringExtra5;
                        boolean z5 = booleanExtra;
                        boolean z6 = booleanExtra2;
                        long j11 = longExtra5;
                        long j12 = longExtra6;
                        String str10 = stringExtra6;
                        if (!equals) {
                            str = "CURRENT";
                            str2 = str7;
                            if (!str.equals(str2)) {
                                str3 = "HOURLY";
                                str4 = str10;
                                if (!str3.equals(str2)) {
                                    str5 = "DAILY";
                                    if (str5.equals(str2)) {
                                        putLong.putLong("ts_daily", j10);
                                        if (str8 != null) {
                                            putLong.putString("unit_daily", str8);
                                        }
                                        if (str9 != null) {
                                            putLong.putString("lang_daily", str9);
                                        }
                                    }
                                } else {
                                    putLong.putLong("ts_hourly", j10);
                                    if (str8 != null) {
                                        putLong.putString("unit_hourly", str8);
                                    }
                                    if (str9 != null) {
                                        putLong.putString("lang_hourly", str9);
                                    }
                                    str5 = "DAILY";
                                }
                            } else {
                                putLong.putLong("ts_current", j10);
                                if (j11 > 0 && j12 > 0) {
                                    putLong.putLong("cached_sunrise_ms", j11).putLong("cached_sunset_ms", j12);
                                }
                                if (str8 != null) {
                                    putLong.putString("unit_current", str8);
                                }
                                if (str9 != null) {
                                    putLong.putString("lang_current", str9);
                                }
                                if (!TextUtils.isEmpty(str10)) {
                                    str4 = str10;
                                    putLong.putString("cached_city", str4);
                                    if (str9 != null) {
                                        putLong.putString("cached_city_lang", str9);
                                    }
                                    if (i6 == 0) {
                                        if (d8 != d6) {
                                        }
                                    }
                                    putLong.putLong("cached_city_lat", Double.doubleToRawLongBits(d7)).putLong("cached_city_lon", Double.doubleToRawLongBits(d8)).putInt("cached_city_schema", 2);
                                } else {
                                    str4 = str10;
                                }
                                str5 = "DAILY";
                                str3 = "HOURLY";
                            }
                        } else {
                            putLong.putLong("ts_current", j10).putInt("cache_schema_version", 3).putLong("last_fetch_start_ms", 0L).remove("last_fetch_key");
                            if (str8 != null) {
                                putLong.putString("unit_current", str8);
                            }
                            if (str9 != null) {
                                putLong.putString("lang_current", str9);
                            }
                            if (z5) {
                                putLong.putLong("ts_hourly", j10);
                                if (str8 != null) {
                                    putLong.putString("unit_hourly", str8);
                                }
                                if (str9 != null) {
                                    putLong.putString("lang_hourly", str9);
                                }
                            }
                            if (z6) {
                                putLong.putLong("ts_daily", j10);
                                if (str8 != null) {
                                    putLong.putString("unit_daily", str8);
                                }
                                if (str9 != null) {
                                    putLong.putString("lang_daily", str9);
                                }
                            }
                            if (j11 > 0 && j12 > 0) {
                                putLong.putLong("cached_sunrise_ms", j11).putLong("cached_sunset_ms", j12);
                            }
                            if (TextUtils.isEmpty(str10)) {
                                str5 = "DAILY";
                                str3 = "HOURLY";
                                str2 = str7;
                                str = "CURRENT";
                                str4 = str10;
                            } else {
                                str4 = str10;
                                putLong.putString("cached_city", str4);
                                if (str9 != null) {
                                    putLong.putString("cached_city_lang", str9);
                                }
                                if (i6 == 0) {
                                    if (d8 != d6) {
                                    }
                                    str5 = "DAILY";
                                    str3 = "HOURLY";
                                    str2 = str7;
                                    str = "CURRENT";
                                }
                                putLong.putLong("cached_city_lat", Double.doubleToRawLongBits(d7)).putLong("cached_city_lon", Double.doubleToRawLongBits(d8)).putInt("cached_city_schema", 2);
                                str5 = "DAILY";
                                str3 = "HOURLY";
                                str2 = str7;
                                str = "CURRENT";
                            }
                        }
                        putLong.apply();
                        boolean b2 = LauncherIOSApplication.b(context2);
                        boolean hasListeners = OpenWeather.getInstance().hasListeners();
                        if (b2 || hasListeners) {
                            if (b2 && (i6 != 0 || d8 != d6)) {
                                SharedPreferences x2 = e5.b.x(context2);
                                String valueOf = String.valueOf(d7);
                                valueOf.getClass();
                                x2.edit().putString("current_lat_location", valueOf).apply();
                                String valueOf2 = String.valueOf(d8);
                                valueOf2.getClass();
                                x2.edit().putString("current_lon_location", valueOf2).apply();
                            }
                            if (TextUtils.isEmpty(str8)) {
                                str8 = n.k(context2);
                            }
                            if (TextUtils.isEmpty(str9)) {
                                str9 = n.e();
                            }
                            if ("BUNDLE".equals(str2)) {
                                Context context4 = context2;
                                CurrentResponse h6 = n.h(context4, str8, str9);
                                if (TextUtils.isEmpty(str4)) {
                                    if (h6 != null) {
                                        str4 = h6.getName();
                                    } else {
                                        str4 = n.g(context4);
                                    }
                                }
                                if (h6 != null) {
                                    if (b2) {
                                        n.I(context4, str4, h6, str8);
                                    }
                                    if (OpenWeather.getInstance().hasListeners()) {
                                        OpenWeather.getInstance().notifyCrossProcessCurrent(str4, h6);
                                    }
                                }
                                if (z5 && (j6 = n.j(context4, str8, str9)) != null) {
                                    if (b2) {
                                        n.K(context4, j6);
                                    }
                                    if (OpenWeather.getInstance().hasListeners()) {
                                        OpenWeather.getInstance().notifyCrossProcessHourly(str4, j6);
                                    }
                                }
                                if (z6 && (i8 = n.i(context4, str8, str9)) != null) {
                                    if (b2) {
                                        n.J(context4, i8);
                                    }
                                    if (OpenWeather.getInstance().hasListeners()) {
                                        OpenWeather.getInstance().notifyCrossProcessDaily(str4, i8);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            Context context5 = context2;
                            if (str.equals(str2)) {
                                CurrentResponse h7 = n.h(context5, str8, str9);
                                if (h7 != null) {
                                    if (TextUtils.isEmpty(str4)) {
                                        str4 = h7.getName();
                                    }
                                    if (b2) {
                                        n.I(context5, str4, h7, str8);
                                    }
                                    if (OpenWeather.getInstance().hasListeners()) {
                                        OpenWeather.getInstance().notifyCrossProcessCurrent(str4, h7);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (str3.equals(str2)) {
                                HourlyResponse j13 = n.j(context5, str8, str9);
                                if (j13 != null) {
                                    if (b2) {
                                        n.K(context5, j13);
                                    }
                                    if (OpenWeather.getInstance().hasListeners()) {
                                        OpenWeather.getInstance().notifyCrossProcessHourly(n.g(context5), j13);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (str5.equals(str2) && (i7 = n.i(context5, str8, str9)) != null) {
                                if (b2) {
                                    n.J(context5, i7);
                                }
                                if (OpenWeather.getInstance().hasListeners()) {
                                    OpenWeather.getInstance().notifyCrossProcessDaily(n.g(context5), i7);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th2.getMessage();
                    }
                }
            });
        }
    }
}
