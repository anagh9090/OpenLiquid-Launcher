package b4;

import B1.C0031n;
import D1.m;
import T4.G;
import T4.w;
import T4.x;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import com.luutinhit.launcher6.f3;
import com.luutinhit.weather.model.openweathermodel.CurrentResponse;
import com.luutinhit.weather.model.openweathermodel.Daily;
import com.luutinhit.weather.model.openweathermodel.DailyCity;
import com.luutinhit.weather.model.openweathermodel.DailyResponse;
import com.luutinhit.weather.model.openweathermodel.Hourly;
import com.luutinhit.weather.model.openweathermodel.HourlyResponse;
import com.luutinhit.weather.model.openweathermodel.Main;
import com.luutinhit.weather.model.openweathermodel.Temp;
import com.luutinhit.weather.model.openweathermodel.Weather;
import com.luutinhit.weather.model.openweathermodel.Wind;
import com.luutinhit.weather.network.n;
import com.luutinhit.weather.request.openweatherrequest.WeatherService;
import d4.AbstractC1725a;
import f4.e;
import h5.InterfaceC1799c;
import h5.M;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import m3.C1956d;
import t4.AbstractC2142f;

/* renamed from: b4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0223b {

    /* renamed from: a, reason: collision with root package name */
    public static volatile WeatherService f6695a;

    public static C1956d a(Context context, double d6, double d7, boolean z5, String str) {
        String str2;
        String str3;
        CurrentResponse currentResponse;
        HourlyResponse hourlyResponse;
        DailyResponse dailyResponse;
        HourlyResponse hourlyResponse2;
        DailyResponse dailyResponse2;
        long j6;
        long j7;
        long j8;
        CurrentResponse currentResponse2;
        HourlyResponse hourlyResponse3;
        ArrayList arrayList;
        Calendar calendar;
        Iterator it;
        long j9;
        int i6;
        int i7;
        ArrayList arrayList2;
        Calendar calendar2;
        String str4;
        String packageName = context.getPackageName();
        Rect rect = f3.f18250a;
        if (!TextUtils.isEmpty(packageName) && packageName.equals("com.luutinhit.launcherios")) {
            str2 = "c2b4356399bad096b3c343b9b5f99a42";
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            Object obj = n.f20967a;
            if (z5) {
                str3 = "metric";
            } else {
                str3 = "imperial";
            }
            String str5 = str3;
            WeatherService weatherService = f6695a;
            if (weatherService == null) {
                synchronized (AbstractC0223b.class) {
                    try {
                        weatherService = f6695a;
                        if (weatherService == null) {
                            x b2 = com.luutinhit.weather.network.c.b();
                            b2.getClass();
                            w wVar = new w(b2);
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            wVar.f3492v = U4.b.b(4L);
                            wVar.f3493w = U4.b.b(5L);
                            wVar.f3494x = U4.b.b(4L);
                            wVar.f3491u = U4.b.b(6L);
                            x xVar = new x(wVar);
                            C0031n c0031n = new C0031n(20);
                            c0031n.c("https://api.openweathermap.org/");
                            c0031n.f430m = xVar;
                            m mVar = n.f20974j;
                            if (mVar != null) {
                                ((ArrayList) c0031n.f432o).add(new i5.a(mVar));
                                weatherService = (WeatherService) c0031n.h().c(WeatherService.class);
                                f6695a = weatherService;
                            } else {
                                throw new NullPointerException("gson == null");
                            }
                        }
                    } finally {
                    }
                }
            }
            WeatherService weatherService2 = weatherService;
            final InterfaceC1799c<CurrentResponse> currentWeatherData = weatherService2.getCurrentWeatherData(d6, d7, str5, str, str2);
            final InterfaceC1799c<HourlyResponse> freeForecastData = weatherService2.getFreeForecastData(d6, d7, str5, str, str2);
            final CountDownLatch countDownLatch = new CountDownLatch(2);
            final AtomicReference atomicReference = new AtomicReference();
            final AtomicReference atomicReference2 = new AtomicReference();
            final AtomicReference atomicReference3 = new AtomicReference();
            final AtomicReference atomicReference4 = new AtomicReference();
            e eVar = AbstractC2142f.f24195b;
            final int i8 = 0;
            eVar.b(new Runnable() { // from class: b4.a
                @Override // java.lang.Runnable
                public final void run() {
                    AtomicReference atomicReference5;
                    CountDownLatch countDownLatch2;
                    switch (i8) {
                        case 0:
                            AtomicReference atomicReference6 = atomicReference;
                            InterfaceC1799c interfaceC1799c = currentWeatherData;
                            atomicReference5 = atomicReference2;
                            countDownLatch2 = countDownLatch;
                            try {
                                atomicReference6.set(interfaceC1799c.j());
                            } finally {
                                try {
                                    atomicReference5.set(th);
                                    return;
                                } finally {
                                }
                            }
                            return;
                        default:
                            AtomicReference atomicReference7 = atomicReference;
                            InterfaceC1799c interfaceC1799c2 = currentWeatherData;
                            atomicReference5 = atomicReference2;
                            countDownLatch2 = countDownLatch;
                            try {
                                atomicReference7.set(interfaceC1799c2.j());
                            } finally {
                                try {
                                    return;
                                } finally {
                                }
                            }
                            return;
                    }
                }
            });
            final int i9 = 1;
            eVar.b(new Runnable() { // from class: b4.a
                @Override // java.lang.Runnable
                public final void run() {
                    AtomicReference atomicReference5;
                    CountDownLatch countDownLatch2;
                    switch (i9) {
                        case 0:
                            AtomicReference atomicReference6 = atomicReference3;
                            InterfaceC1799c interfaceC1799c = freeForecastData;
                            atomicReference5 = atomicReference4;
                            countDownLatch2 = countDownLatch;
                            try {
                                atomicReference6.set(interfaceC1799c.j());
                            } finally {
                                try {
                                    atomicReference5.set(th);
                                    return;
                                } finally {
                                }
                            }
                            return;
                        default:
                            AtomicReference atomicReference7 = atomicReference3;
                            InterfaceC1799c interfaceC1799c2 = freeForecastData;
                            atomicReference5 = atomicReference4;
                            countDownLatch2 = countDownLatch;
                            try {
                                atomicReference7.set(interfaceC1799c2.j());
                            } finally {
                                try {
                                    return;
                                } finally {
                                }
                            }
                            return;
                    }
                }
            });
            if (!countDownLatch.await(6000L, TimeUnit.MILLISECONDS)) {
                try {
                    currentWeatherData.cancel();
                } catch (Throwable unused) {
                }
                try {
                    freeForecastData.cancel();
                } catch (Throwable unused2) {
                }
            }
            Throwable th = (Throwable) atomicReference2.get();
            M m5 = (M) atomicReference.get();
            if (m5 == null) {
                if (!(th instanceof Exception)) {
                    if (th != null) {
                        str4 = th.getMessage();
                    } else {
                        str4 = "OpenWeather current request timed out";
                    }
                    throw new IllegalStateException(str4);
                }
                throw ((Exception) th);
            }
            if (m5.f21756a.c()) {
                CurrentResponse currentResponse3 = (CurrentResponse) m5.f21757b;
                if (currentResponse3 != null && currentResponse3.getMain() != null && currentResponse3.getWeather() != null && !currentResponse3.getWeather().isEmpty()) {
                    M m6 = (M) atomicReference3.get();
                    if (m6 != null) {
                        if (m6.f21756a.c()) {
                            HourlyResponse hourlyResponse4 = (HourlyResponse) m6.f21757b;
                            if (hourlyResponse4 != null && hourlyResponse4.getList() != null && !hourlyResponse4.getList().isEmpty()) {
                                List<Hourly> list = hourlyResponse4.getList();
                                if (list != null && !list.isEmpty()) {
                                    Calendar calendar3 = Calendar.getInstance(TimeZone.getDefault());
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    int size = list.size();
                                    int i10 = 0;
                                    int i11 = 0;
                                    while (true) {
                                        j6 = 0;
                                        if (i11 >= size) {
                                            break;
                                        }
                                        Hourly hourly = list.get(i11);
                                        if (hourly != null && hourly.getMain() != null) {
                                            long dt = hourly.getDt();
                                            if (dt > 0) {
                                                calendar3.setTimeInMillis(dt);
                                                int i12 = calendar3.get(6) + (calendar3.get(1) * 1000);
                                                List list2 = (List) linkedHashMap.get(Integer.valueOf(i12));
                                                if (list2 == null) {
                                                    list2 = new ArrayList(8);
                                                    linkedHashMap.put(Integer.valueOf(i12), list2);
                                                }
                                                list2.add(hourly);
                                            }
                                        }
                                        i11++;
                                    }
                                    if (!linkedHashMap.isEmpty()) {
                                        long j10 = 1000;
                                        if (currentResponse3.getSys() != null) {
                                            j7 = currentResponse3.getSys().getSunrise() / 1000;
                                        } else {
                                            j7 = 0;
                                        }
                                        if (currentResponse3.getSys() != null) {
                                            j8 = currentResponse3.getSys().getSunset() / 1000;
                                        } else {
                                            j8 = 0;
                                        }
                                        ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
                                        Iterator it2 = linkedHashMap.entrySet().iterator();
                                        int i13 = 0;
                                        while (it2.hasNext()) {
                                            List list3 = (List) ((Map.Entry) it2.next()).getValue();
                                            if (list3 == null || list3.isEmpty()) {
                                                currentResponse2 = currentResponse3;
                                                hourlyResponse3 = hourlyResponse4;
                                                arrayList = arrayList3;
                                                calendar = calendar3;
                                                it = it2;
                                                j9 = j6;
                                            } else {
                                                Hourly hourly2 = (Hourly) list3.get(list3.size() / 2);
                                                j9 = j6;
                                                long dt2 = ((Hourly) list3.get(i10)).getDt() / j10;
                                                int size2 = list3.size();
                                                long j11 = j9;
                                                hourlyResponse3 = hourlyResponse4;
                                                it = it2;
                                                double d8 = Double.POSITIVE_INFINITY;
                                                int i14 = 0;
                                                int i15 = Integer.MAX_VALUE;
                                                double d9 = 0.0d;
                                                int i16 = 0;
                                                double d10 = 0.0d;
                                                double d11 = 0.0d;
                                                double d12 = 0.0d;
                                                Calendar calendar4 = calendar3;
                                                double d13 = Double.NEGATIVE_INFINITY;
                                                Hourly hourly3 = hourly2;
                                                currentResponse2 = currentResponse3;
                                                int i17 = 0;
                                                long j12 = j11;
                                                while (i17 < size2) {
                                                    Hourly hourly4 = (Hourly) list3.get(i17);
                                                    Main main = hourly4.getMain();
                                                    if (main == null) {
                                                        i6 = i17;
                                                        i7 = size2;
                                                        arrayList2 = arrayList3;
                                                        calendar2 = calendar4;
                                                    } else {
                                                        i6 = i17;
                                                        i7 = size2;
                                                        arrayList2 = arrayList3;
                                                        double temp = main.getTemp();
                                                        if (temp < d8) {
                                                            d8 = temp;
                                                        }
                                                        if (temp > d13) {
                                                            d13 = temp;
                                                        }
                                                        d9 += temp;
                                                        if (hourly4.getPop() > d11) {
                                                            d11 = hourly4.getPop();
                                                        }
                                                        if (hourly4.getClouds() != null) {
                                                            d10 += hourly4.getClouds().getAll();
                                                        }
                                                        try {
                                                            j11 += Integer.parseInt(main.getHumidity());
                                                        } catch (Throwable unused3) {
                                                        }
                                                        j12 += main.getPressure();
                                                        Wind wind = hourly4.getWind();
                                                        if (wind != null) {
                                                            d12 = wind.getSpeed() + d12;
                                                            i14 += wind.getDeg();
                                                        }
                                                        calendar2 = calendar4;
                                                        calendar2.setTimeInMillis(hourly4.getDt());
                                                        int abs = Math.abs(calendar2.get(11) - 12);
                                                        if (abs < i15 && hourly4.getWeather() != null && !hourly4.getWeather().isEmpty()) {
                                                            i15 = abs;
                                                        } else {
                                                            hourly4 = hourly3;
                                                        }
                                                        i16++;
                                                        hourly3 = hourly4;
                                                    }
                                                    calendar4 = calendar2;
                                                    i17 = i6 + 1;
                                                    arrayList3 = arrayList2;
                                                    size2 = i7;
                                                }
                                                ArrayList arrayList4 = arrayList3;
                                                calendar = calendar4;
                                                if (i16 == 0 || Double.isNaN(d8) || Double.isInfinite(d8) || Double.isNaN(d13) || Double.isInfinite(d13)) {
                                                    arrayList = arrayList4;
                                                } else {
                                                    Daily daily = new Daily();
                                                    daily.setDt(dt2);
                                                    if (j7 > j9) {
                                                        daily.setSunrise((i13 * 86400) + j7);
                                                    }
                                                    if (j8 > j9) {
                                                        daily.setSunset((i13 * 86400) + j8);
                                                    }
                                                    Temp temp2 = new Temp();
                                                    temp2.setMin(d8);
                                                    temp2.setMax(d13);
                                                    double d14 = i16;
                                                    temp2.setDay(Math.round(d9 / d14));
                                                    temp2.setMorn(d8);
                                                    temp2.setNight(d8);
                                                    temp2.setEve(temp2.getDay());
                                                    daily.setTemp(temp2);
                                                    daily.setClouds((int) Math.round(d10 / d14));
                                                    daily.setPop(Math.max(0.0d, Math.min(1.0d, d11)));
                                                    daily.setHumidity(Math.round(j11 / d14));
                                                    daily.setPressure(Math.round(j12 / d14));
                                                    daily.setSpeed(d12 / d14);
                                                    daily.setDeg(Math.round(i14 / r9));
                                                    if (hourly3.getWeather() != null && !hourly3.getWeather().isEmpty()) {
                                                        Weather weather = hourly3.getWeather().get(0);
                                                        if (weather != null) {
                                                            Weather weather2 = new Weather();
                                                            weather2.setId(weather.getId());
                                                            weather2.setMain(weather.getMain());
                                                            weather2.setDescription(weather.getDescription());
                                                            weather2.setIcon(weather.getIcon());
                                                            daily.setWeather(Collections.singletonList(weather2));
                                                        }
                                                    }
                                                    arrayList = arrayList4;
                                                    arrayList.add(daily);
                                                    i13++;
                                                }
                                            }
                                            j6 = j9;
                                            calendar3 = calendar;
                                            arrayList3 = arrayList;
                                            currentResponse3 = currentResponse2;
                                            hourlyResponse4 = hourlyResponse3;
                                            it2 = it;
                                            i10 = 0;
                                            j10 = 1000;
                                        }
                                        currentResponse = currentResponse3;
                                        hourlyResponse2 = hourlyResponse4;
                                        ArrayList arrayList5 = arrayList3;
                                        if (!arrayList5.isEmpty()) {
                                            dailyResponse2 = new DailyResponse();
                                            dailyResponse2.setCod("200");
                                            dailyResponse2.setCnt(arrayList5.size());
                                            dailyResponse2.setList(arrayList5);
                                            DailyCity dailyCity = new DailyCity();
                                            dailyCity.setName(currentResponse.getName());
                                            dailyCity.setCoord(currentResponse.getCoord());
                                            dailyCity.setTimezone(currentResponse.getTimezone());
                                            dailyResponse2.setCity(dailyCity);
                                            dailyResponse = dailyResponse2;
                                            hourlyResponse = hourlyResponse2;
                                            return new C1956d(currentResponse, hourlyResponse, dailyResponse, "open_weather", 11, false);
                                        }
                                        dailyResponse2 = null;
                                        dailyResponse = dailyResponse2;
                                        hourlyResponse = hourlyResponse2;
                                        return new C1956d(currentResponse, hourlyResponse, dailyResponse, "open_weather", 11, false);
                                    }
                                }
                                currentResponse = currentResponse3;
                                hourlyResponse2 = hourlyResponse4;
                                dailyResponse2 = null;
                                dailyResponse = dailyResponse2;
                                hourlyResponse = hourlyResponse2;
                                return new C1956d(currentResponse, hourlyResponse, dailyResponse, "open_weather", 11, false);
                            }
                            currentResponse = currentResponse3;
                        } else {
                            currentResponse = currentResponse3;
                            int i18 = m6.f21756a.f3339m;
                            if (i18 == 429) {
                                AbstractC1725a.f(context);
                            } else if (i18 >= 500 || i18 == 401) {
                                AbstractC1725a.g(context);
                            }
                        }
                    } else {
                        currentResponse = currentResponse3;
                        if (atomicReference4.get() != null) {
                            ((Throwable) atomicReference4.get()).getMessage();
                        }
                    }
                    hourlyResponse = null;
                    dailyResponse = null;
                    return new C1956d(currentResponse, hourlyResponse, dailyResponse, "open_weather", 11, false);
                }
                throw new IllegalStateException("Invalid OpenWeather current payload");
            }
            G g = m5.f21756a;
            throw new d4.b(g.f3339m, g.f3340n, "open_weather");
        }
        throw new IllegalStateException("Missing OpenWeather API key");
    }
}
