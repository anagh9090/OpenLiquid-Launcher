package b4;

import B1.C0031n;
import D1.m;
import T4.G;
import T4.w;
import T4.x;
import android.text.TextUtils;
import com.luutinhit.weather.model.openweathermodel.Clouds;
import com.luutinhit.weather.model.openweathermodel.Coord;
import com.luutinhit.weather.model.openweathermodel.CurrentResponse;
import com.luutinhit.weather.model.openweathermodel.Daily;
import com.luutinhit.weather.model.openweathermodel.DailyCity;
import com.luutinhit.weather.model.openweathermodel.DailyResponse;
import com.luutinhit.weather.model.openweathermodel.FeelsLike;
import com.luutinhit.weather.model.openweathermodel.Hourly;
import com.luutinhit.weather.model.openweathermodel.HourlyCity;
import com.luutinhit.weather.model.openweathermodel.HourlyResponse;
import com.luutinhit.weather.model.openweathermodel.Main;
import com.luutinhit.weather.model.openweathermodel.Rain;
import com.luutinhit.weather.model.openweathermodel.Temp;
import com.luutinhit.weather.model.openweathermodel.Wind;
import com.luutinhit.weather.model.visualcrossing.CurrentConditions;
import com.luutinhit.weather.model.visualcrossing.Day;
import com.luutinhit.weather.model.visualcrossing.Hour;
import com.luutinhit.weather.model.visualcrossing.VisualCrossingWeatherResponse;
import com.luutinhit.weather.network.n;
import com.luutinhit.weather.request.visualcrossing.VisualCrossingAPI;
import h5.M;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import m3.C1956d;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f6696a = new HashSet(Arrays.asList("ar", "bg", "cs", "da", "de", "el", "en", "es", "fa", "fi", "fr", "he", "hu", "id", "it", "ja", "ko", "nl", "pl", "pt", "ru", "sk", "sr", "sv", "tr", "uk", "vi", "zh"));

    /* renamed from: b, reason: collision with root package name */
    public static volatile VisualCrossingAPI f6697b;

    /* JADX WARN: Code restructure failed: missing block: B:434:0x01d9, code lost:
    
        if (b4.d.i(r7) == false) goto L109;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0773  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x077d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0756  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0a32 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0a33  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0a3b  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1956d a(double d6, double d7, String str, boolean z5) {
        String str2;
        VisualCrossingAPI visualCrossingAPI;
        M j6;
        boolean z6;
        Day day;
        long j7;
        Hour hour;
        double d8;
        double d9;
        String str3;
        int i6;
        Long l2;
        Long l5;
        Long l6;
        long j8;
        Long l7;
        Long l8;
        Long l9;
        Long l10;
        Double d10;
        Double d11;
        Double d12;
        Double d13;
        Double d14;
        Double d15;
        Double d16;
        double d17;
        double d18;
        Double d19;
        double d20;
        double d21;
        Double d22;
        Double d23;
        Double d24;
        Double d25;
        Double d26;
        Double d27;
        Double d28;
        Double d29;
        Double d30;
        Double d31;
        Double d32;
        Double d33;
        Double d34;
        Double d35;
        Double d36;
        Double d37;
        Double d38;
        Double d39;
        Double d40;
        Double d41;
        Double d42;
        Double d43;
        Double d44;
        Double d45;
        Double d46;
        Double d47;
        Double d48;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        double d49;
        double d50;
        double d51;
        String str12;
        HourlyResponse hourlyResponse;
        CurrentResponse currentResponse;
        DailyResponse dailyResponse;
        C1956d c1956d;
        DailyResponse dailyResponse2;
        CurrentResponse currentResponse2;
        int i7;
        double d52;
        int i8;
        double d53;
        double d54;
        ArrayList arrayList;
        List<Day> list;
        HourlyResponse hourlyResponse2;
        double d55;
        int i9;
        int i10;
        long j9;
        List<Hour> list2;
        int i11;
        int i12;
        boolean z7;
        boolean z8;
        int i13;
        int i14;
        long j10;
        Day day2;
        boolean z9;
        Double d56;
        double max;
        boolean h6;
        String str13;
        ArrayList arrayList2;
        Hour hour2;
        Long l11;
        Locale locale = Locale.US;
        String format = String.format(locale, "%.2f,%.2f", Double.valueOf(d6), Double.valueOf(d7));
        String language = Locale.getDefault().getLanguage();
        if (language != null) {
            String lowerCase = language.toLowerCase(locale);
            if ("in".equals(lowerCase)) {
                lowerCase = "id";
            } else if ("iw".equals(lowerCase)) {
                lowerCase = "he";
            } else if ("ji".equals(lowerCase)) {
                lowerCase = "en";
            }
            if (f6696a.contains(lowerCase)) {
                str2 = lowerCase;
                visualCrossingAPI = f6697b;
                if (visualCrossingAPI == null) {
                    synchronized (c.class) {
                        try {
                            visualCrossingAPI = f6697b;
                            if (visualCrossingAPI == null) {
                                x b2 = com.luutinhit.weather.network.c.b();
                                b2.getClass();
                                w wVar = new w(b2);
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                wVar.f3492v = U4.b.b(5L);
                                wVar.f3493w = U4.b.b(6L);
                                wVar.f3494x = U4.b.b(5L);
                                wVar.f3491u = U4.b.b(8L);
                                x xVar = new x(wVar);
                                C0031n c0031n = new C0031n(20);
                                c0031n.c("https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline/");
                                c0031n.f430m = xVar;
                                m mVar = n.f20974j;
                                if (mVar != null) {
                                    ((ArrayList) c0031n.f432o).add(new i5.a(mVar));
                                    visualCrossingAPI = (VisualCrossingAPI) c0031n.h().c(VisualCrossingAPI.class);
                                    f6697b = visualCrossingAPI;
                                } else {
                                    throw new NullPointerException("gson == null");
                                }
                            }
                        } finally {
                        }
                    }
                }
                j6 = visualCrossingAPI.getTimelineNext7Days(format, "metric", "days,hours,current", "icons2", "datetime,datetimeEpoch,temp,tempmax,tempmin,feelslike,dew,humidity,precip,precipprob,windspeed,winddir,pressure,visibility,cloudcover,uvindex,sunrise,sunriseEpoch,sunset,sunsetEpoch,conditions,icon", str2, "U88B98NSB7KJ8FA7TUYJESSZW").j();
                if (!j6.f21756a.c()) {
                    VisualCrossingWeatherResponse visualCrossingWeatherResponse = (VisualCrossingWeatherResponse) j6.f21757b;
                    if (visualCrossingWeatherResponse != null) {
                        List<Day> list3 = visualCrossingWeatherResponse.days;
                        CurrentConditions currentConditions = visualCrossingWeatherResponse.currentConditions;
                        if (list3 != null && !list3.isEmpty()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (currentConditions != null || z6) {
                            if (z6) {
                                day = list3.get(0);
                            } else {
                                day = null;
                            }
                            long currentTimeMillis = System.currentTimeMillis() / 1000;
                            if (currentConditions == null && day != null) {
                                List<Hour> list4 = day.hours;
                                if (list4 == null || list4.isEmpty()) {
                                    j7 = 0;
                                    hour2 = null;
                                } else {
                                    j7 = 0;
                                    int size = list4.size();
                                    long j11 = Long.MAX_VALUE;
                                    int i15 = 0;
                                    hour2 = null;
                                    while (i15 < size) {
                                        Hour hour3 = list4.get(i15);
                                        int i16 = size;
                                        if (hour3 != null && (l11 = hour3.datetimeEpoch) != null && l11.longValue() > 0) {
                                            long abs = Math.abs(hour3.datetimeEpoch.longValue() - currentTimeMillis);
                                            if (abs < j11) {
                                                hour2 = hour3;
                                                j11 = abs;
                                            }
                                        }
                                        i15++;
                                        size = i16;
                                    }
                                    if (hour2 == null) {
                                        hour2 = list4.get(0);
                                    }
                                }
                                hour = hour2;
                            } else {
                                j7 = 0;
                                hour = null;
                            }
                            double d57 = d.d(visualCrossingWeatherResponse.latitude, d6);
                            double d58 = d.d(visualCrossingWeatherResponse.longitude, d7);
                            if (d6 == 0.0d && d7 == 0.0d) {
                                d9 = d57;
                                d8 = d58;
                            } else {
                                d8 = d7;
                                d9 = d6;
                            }
                            if (!TextUtils.isEmpty(str)) {
                                str3 = str;
                            } else {
                                String str14 = visualCrossingWeatherResponse.resolvedAddress;
                                if (!TextUtils.isEmpty(str14) && !d.i(str14)) {
                                    int indexOf = str14.indexOf(44);
                                    if (indexOf > 0) {
                                        str14 = str14.substring(0, indexOf);
                                    }
                                    str3 = str14.trim();
                                    if (!TextUtils.isEmpty(str3)) {
                                    }
                                }
                                String str15 = visualCrossingWeatherResponse.timezone;
                                if (!TextUtils.isEmpty(str15)) {
                                    int lastIndexOf = str15.lastIndexOf(47);
                                    if (lastIndexOf >= 0 && (i6 = lastIndexOf + 1) < str15.length()) {
                                        str15 = str15.substring(i6);
                                    }
                                    str3 = str15.replace('_', ' ').trim();
                                } else {
                                    str3 = "";
                                }
                            }
                            long round = Math.round(d.d(visualCrossingWeatherResponse.tzoffset, 0.0d) * 3600.0d);
                            CurrentResponse currentResponse3 = new CurrentResponse();
                            boolean z10 = z6;
                            currentResponse3.setCod(200L);
                            currentResponse3.setName(str3);
                            currentResponse3.setTimezone(round);
                            Coord coord = new Coord();
                            coord.setLat(d9);
                            double d59 = d8;
                            coord.setLon(d59);
                            currentResponse3.setCoord(coord);
                            if (currentConditions != null) {
                                l2 = currentConditions.datetimeEpoch;
                            } else {
                                l2 = null;
                            }
                            if (hour != null) {
                                l5 = hour.datetimeEpoch;
                            } else {
                                l5 = null;
                            }
                            if (day != null) {
                                l6 = day.datetimeEpoch;
                            } else {
                                l6 = null;
                            }
                            if (l2 != null && l2.longValue() > j7) {
                                j8 = l2.longValue();
                            } else if (l5 != null && l5.longValue() > j7) {
                                j8 = l5.longValue();
                            } else if (l6 != null && l6.longValue() > j7) {
                                j8 = l6.longValue();
                            } else {
                                j8 = currentTimeMillis;
                            }
                            currentResponse3.setDt(j8);
                            if (currentConditions != null) {
                                l7 = currentConditions.sunriseEpoch;
                            } else {
                                l7 = null;
                            }
                            long j12 = j8;
                            if (day != null) {
                                l8 = day.sunriseEpoch;
                            } else {
                                l8 = null;
                            }
                            long f6 = d.f(l7, l8);
                            if (currentConditions != null) {
                                l9 = currentConditions.sunsetEpoch;
                            } else {
                                l9 = null;
                            }
                            long j13 = round;
                            if (day != null) {
                                l10 = day.sunsetEpoch;
                            } else {
                                l10 = null;
                            }
                            long f7 = d.f(l9, l10);
                            CurrentResponse.Sys sys = new CurrentResponse.Sys();
                            sys.setSunrise(f6);
                            sys.setSunset(f7);
                            currentResponse3.setSys(sys);
                            if (currentConditions != null) {
                                d10 = currentConditions.temp;
                            } else {
                                d10 = null;
                            }
                            if (hour != null) {
                                d11 = hour.temp;
                            } else {
                                d11 = null;
                            }
                            if (day != null) {
                                d12 = day.temp;
                            } else {
                                d12 = null;
                            }
                            double e = d.e(d10, d11, d12, 0.0d);
                            if (currentConditions != null) {
                                d13 = currentConditions.feelslike;
                            } else {
                                d13 = null;
                            }
                            if (hour != null) {
                                d14 = hour.feelslike;
                            } else {
                                d14 = null;
                            }
                            if (day != null) {
                                d15 = day.feelslike;
                            } else {
                                d15 = null;
                            }
                            double e4 = d.e(d13, d14, d15, e);
                            if (day != null) {
                                d16 = day.tempmax;
                            } else {
                                d16 = null;
                            }
                            if (d.g(d16)) {
                                d17 = d59;
                                d18 = d16.doubleValue();
                            } else {
                                d17 = d59;
                                d18 = e;
                            }
                            if (day != null) {
                                d19 = day.tempmin;
                            } else {
                                d19 = null;
                            }
                            if (d.g(d19)) {
                                d20 = d9;
                                d21 = d19.doubleValue();
                            } else {
                                d20 = d9;
                                d21 = e;
                            }
                            if (currentConditions != null) {
                                d22 = currentConditions.humidity;
                            } else {
                                d22 = null;
                            }
                            String str16 = str3;
                            if (hour != null) {
                                d23 = hour.humidity;
                            } else {
                                d23 = null;
                            }
                            List<Day> list5 = list3;
                            if (day != null) {
                                d24 = day.humidity;
                            } else {
                                d24 = null;
                            }
                            double d60 = d21;
                            double a6 = d.a(d.e(d22, d23, d24, 0.0d), 100.0d);
                            if (currentConditions != null) {
                                d25 = currentConditions.pressure;
                            } else {
                                d25 = null;
                            }
                            if (hour != null) {
                                d26 = hour.pressure;
                            } else {
                                d26 = null;
                            }
                            if (day != null) {
                                d27 = day.pressure;
                            } else {
                                d27 = null;
                            }
                            double max2 = Math.max(0.0d, d.e(d25, d26, d27, 0.0d));
                            if (currentConditions != null) {
                                d28 = currentConditions.dew;
                            } else {
                                d28 = null;
                            }
                            if (hour != null) {
                                d29 = hour.dew;
                            } else {
                                d29 = null;
                            }
                            if (day != null) {
                                d30 = day.dew;
                            } else {
                                d30 = null;
                            }
                            if (!d.g(d28)) {
                                if (d.g(d29)) {
                                    d28 = d29;
                                } else if (d.g(d30)) {
                                    d28 = d30;
                                } else {
                                    d28 = null;
                                }
                            }
                            Main main = new Main();
                            main.setTemp(Math.round(d.b(e, z5)));
                            main.setFeelsLike(Math.round(d.b(e4, z5)));
                            main.setTempMax(Math.round(d.b(d18, z5)));
                            main.setTempMin(Math.round(d.b(d60, z5)));
                            main.setHumidity((int) Math.round(a6));
                            main.setPressure(Math.round(max2));
                            if (d28 != null) {
                                main.setDewPoint(Double.valueOf(Math.round(d.b(d28.doubleValue(), z5))));
                            }
                            currentResponse3.setMain(main);
                            if (currentConditions != null) {
                                d31 = currentConditions.windspeed;
                            } else {
                                d31 = null;
                            }
                            if (hour != null) {
                                d32 = hour.windspeed;
                            } else {
                                d32 = null;
                            }
                            if (day != null) {
                                d33 = day.windspeed;
                            } else {
                                d33 = null;
                            }
                            double max3 = Math.max(0.0d, d.e(d31, d32, d33, 0.0d));
                            if (currentConditions != null) {
                                d34 = currentConditions.winddir;
                            } else {
                                d34 = null;
                            }
                            if (hour != null) {
                                d35 = hour.winddir;
                            } else {
                                d35 = null;
                            }
                            if (day != null) {
                                d36 = day.winddir;
                            } else {
                                d36 = null;
                            }
                            double e6 = d.e(d34, d35, d36, 0.0d);
                            Wind wind = new Wind();
                            wind.setSpeed(d.c(max3, z5));
                            wind.setDeg(d.k(e6));
                            currentResponse3.setWind(wind);
                            if (currentConditions != null) {
                                d37 = currentConditions.visibility;
                            } else {
                                d37 = null;
                            }
                            if (hour != null) {
                                d38 = hour.visibility;
                            } else {
                                d38 = null;
                            }
                            if (day != null) {
                                d39 = day.visibility;
                            } else {
                                d39 = null;
                            }
                            double max4 = Math.max(0.0d, d.e(d37, d38, d39, 0.0d));
                            double d61 = 1000.0d;
                            currentResponse3.setVisibility(Math.max(j7, Math.round(max4 * 1000.0d)));
                            if (currentConditions != null) {
                                d40 = currentConditions.precip;
                            } else {
                                d40 = null;
                            }
                            if (hour != null) {
                                d41 = hour.precip;
                            } else {
                                d41 = null;
                            }
                            if (day != null) {
                                d42 = day.precip;
                            } else {
                                d42 = null;
                            }
                            double max5 = Math.max(0.0d, d.e(d40, d41, d42, 0.0d));
                            double d62 = 10.0d;
                            if (max5 > 0.0d) {
                                Rain rain = new Rain();
                                rain.set1h(Math.round(max5 * 10.0d) / 10.0d);
                                currentResponse3.setRain(rain);
                            }
                            if (currentConditions != null) {
                                d43 = currentConditions.cloudcover;
                            } else {
                                d43 = null;
                            }
                            if (hour != null) {
                                d44 = hour.cloudcover;
                            } else {
                                d44 = null;
                            }
                            if (day != null) {
                                d45 = day.cloudcover;
                            } else {
                                d45 = null;
                            }
                            double a7 = d.a(d.e(d43, d44, d45, 0.0d), 100.0d);
                            Clouds clouds = new Clouds();
                            clouds.setAll((int) Math.round(a7));
                            currentResponse3.setClouds(clouds);
                            if (currentConditions != null) {
                                d46 = currentConditions.uvindex;
                            } else {
                                d46 = null;
                            }
                            if (hour != null) {
                                d47 = hour.uvindex;
                            } else {
                                d47 = null;
                            }
                            if (day != null) {
                                d48 = day.uvindex;
                            } else {
                                d48 = null;
                            }
                            if (!d.g(d46)) {
                                if (d.g(d47)) {
                                    d46 = d47;
                                } else if (d.g(d48)) {
                                    d46 = d48;
                                } else {
                                    d46 = null;
                                }
                            }
                            if (d46 != null) {
                                currentResponse3.setUvIndex(Double.valueOf(d.a(d46.doubleValue(), 12.0d)));
                            }
                            if (currentConditions != null) {
                                str4 = currentConditions.icon;
                            } else {
                                str4 = null;
                            }
                            if (hour != null) {
                                str5 = hour.icon;
                            } else {
                                str5 = null;
                            }
                            if (day != null) {
                                str6 = day.icon;
                            } else {
                                str6 = null;
                            }
                            if (!TextUtils.isEmpty(str4)) {
                                str7 = str4;
                            } else if (!TextUtils.isEmpty(str5)) {
                                str7 = str5;
                            } else if (!TextUtils.isEmpty(str6)) {
                                str7 = str6;
                            } else {
                                str7 = null;
                            }
                            if (currentConditions != null) {
                                str8 = currentConditions.conditions;
                            } else {
                                str8 = null;
                            }
                            if (hour != null) {
                                str9 = hour.conditions;
                            } else {
                                str9 = null;
                            }
                            if (day != null) {
                                str10 = day.conditions;
                            } else {
                                str10 = null;
                            }
                            if (!TextUtils.isEmpty(str8)) {
                                str11 = str8;
                            } else if (!TextUtils.isEmpty(str9)) {
                                str11 = str9;
                            } else if (!TextUtils.isEmpty(str10)) {
                                str11 = str10;
                            } else {
                                str11 = null;
                            }
                            currentResponse3.setWeather(Collections.singletonList(d.j(str7, str11, max5, a7, d.h(j12, f6, f7))));
                            if (z10) {
                                long j14 = currentTimeMillis - 3599;
                                ArrayList arrayList3 = new ArrayList(48);
                                ArrayList arrayList4 = new ArrayList(24);
                                int min = Math.min(list5.size(), 3);
                                int i17 = 0;
                                while (true) {
                                    if (i17 < min) {
                                        list = list5;
                                        Day day3 = list.get(i17);
                                        d49 = d62;
                                        if (day3 == null || (list2 = day3.hours) == null || list2.isEmpty()) {
                                            d55 = d61;
                                            arrayList = arrayList4;
                                            i9 = min;
                                            i10 = i17;
                                            j9 = j14;
                                        } else {
                                            d55 = d61;
                                            long j15 = 0;
                                            long l12 = d.l(0L, day3.sunriseEpoch);
                                            long l13 = d.l(0L, day3.sunsetEpoch);
                                            int size2 = day3.hours.size();
                                            int i18 = 0;
                                            while (i18 < size2) {
                                                Hour hour4 = day3.hours.get(i18);
                                                if (hour4 == null) {
                                                    i11 = size2;
                                                    i12 = i18;
                                                } else {
                                                    i11 = size2;
                                                    i12 = i18;
                                                    long l14 = d.l(j15, hour4.datetimeEpoch);
                                                    if (l14 > j15) {
                                                        if (arrayList3.size() < 48 && l14 >= j14) {
                                                            z7 = true;
                                                        } else {
                                                            z7 = false;
                                                        }
                                                        if (arrayList4.size() < 24 && i17 < 2) {
                                                            z8 = true;
                                                            if (!z7 || z8) {
                                                                Hourly hourly = new Hourly();
                                                                hourly.setDt(l14);
                                                                i13 = min;
                                                                i14 = i17;
                                                                j10 = j14;
                                                                day2 = day3;
                                                                double d63 = d.d(hour4.feelslike, d.d(hour4.temp, 0.0d));
                                                                ArrayList arrayList5 = arrayList4;
                                                                double a8 = d.a(d.d(hour4.humidity, 0.0d), 100.0d);
                                                                z9 = z7;
                                                                double max6 = Math.max(0.0d, d.d(hour4.pressure, 0.0d));
                                                                d56 = hour4.dew;
                                                                if (!d.g(d56)) {
                                                                    d56 = null;
                                                                }
                                                                Main main2 = new Main();
                                                                main2.setTemp(Math.round(d.b(r10, z5)));
                                                                main2.setFeelsLike(Math.round(d.b(d63, z5)));
                                                                main2.setTempMin(main2.getTemp());
                                                                main2.setTempMax(main2.getTemp());
                                                                main2.setHumidity((int) Math.round(a8));
                                                                main2.setPressure(Math.round(max6));
                                                                if (d56 != null) {
                                                                    main2.setDewPoint(Double.valueOf(Math.round(d.b(d56.doubleValue(), z5))));
                                                                }
                                                                hourly.setMain(main2);
                                                                double max7 = Math.max(0.0d, d.d(hour4.windspeed, 0.0d));
                                                                Wind wind2 = new Wind();
                                                                wind2.setSpeed(d.c(max7, z5));
                                                                wind2.setDeg(d.k(d.d(hour4.winddir, 0.0d)));
                                                                hourly.setWind(wind2);
                                                                double a9 = d.a(d.d(hour4.cloudcover, 0.0d), 100.0d);
                                                                Clouds clouds2 = new Clouds();
                                                                clouds2.setAll((int) Math.round(a9));
                                                                hourly.setClouds(clouds2);
                                                                max = Math.max(0.0d, d.d(hour4.precip, 0.0d));
                                                                if (max > 0.0d) {
                                                                    Rain rain2 = new Rain();
                                                                    rain2.set1h(Math.round(max * d49) / d49);
                                                                    hourly.setRain(rain2);
                                                                }
                                                                hourly.setVisibility(Math.max(0L, Math.round(Math.max(0.0d, d.d(hour4.visibility, 0.0d)) * d55)));
                                                                hourly.setPop(d.a(d.d(hour4.precipprob, 0.0d), 100.0d) / 100.0d);
                                                                h6 = d.h(l14, l12, l13);
                                                                Hourly.Sys sys2 = new Hourly.Sys();
                                                                if (!h6) {
                                                                    str13 = "n";
                                                                } else {
                                                                    str13 = "d";
                                                                }
                                                                sys2.setPod(str13);
                                                                hourly.setSys(sys2);
                                                                hourly.setWeather(Collections.singletonList(d.j(hour4.icon, hour4.conditions, max, a9, h6)));
                                                                if (z9) {
                                                                    arrayList3.add(hourly);
                                                                }
                                                                arrayList2 = arrayList5;
                                                                if (!z8) {
                                                                    arrayList2.add(hourly);
                                                                }
                                                                i18 = i12 + 1;
                                                                arrayList4 = arrayList2;
                                                                day3 = day2;
                                                                size2 = i11;
                                                                min = i13;
                                                                i17 = i14;
                                                                j14 = j10;
                                                                j15 = 0;
                                                            }
                                                        }
                                                        z8 = false;
                                                        if (!z7) {
                                                        }
                                                        Hourly hourly2 = new Hourly();
                                                        hourly2.setDt(l14);
                                                        i13 = min;
                                                        i14 = i17;
                                                        j10 = j14;
                                                        day2 = day3;
                                                        double d632 = d.d(hour4.feelslike, d.d(hour4.temp, 0.0d));
                                                        ArrayList arrayList52 = arrayList4;
                                                        double a82 = d.a(d.d(hour4.humidity, 0.0d), 100.0d);
                                                        z9 = z7;
                                                        double max62 = Math.max(0.0d, d.d(hour4.pressure, 0.0d));
                                                        d56 = hour4.dew;
                                                        if (!d.g(d56)) {
                                                        }
                                                        Main main22 = new Main();
                                                        main22.setTemp(Math.round(d.b(r10, z5)));
                                                        main22.setFeelsLike(Math.round(d.b(d632, z5)));
                                                        main22.setTempMin(main22.getTemp());
                                                        main22.setTempMax(main22.getTemp());
                                                        main22.setHumidity((int) Math.round(a82));
                                                        main22.setPressure(Math.round(max62));
                                                        if (d56 != null) {
                                                        }
                                                        hourly2.setMain(main22);
                                                        double max72 = Math.max(0.0d, d.d(hour4.windspeed, 0.0d));
                                                        Wind wind22 = new Wind();
                                                        wind22.setSpeed(d.c(max72, z5));
                                                        wind22.setDeg(d.k(d.d(hour4.winddir, 0.0d)));
                                                        hourly2.setWind(wind22);
                                                        double a92 = d.a(d.d(hour4.cloudcover, 0.0d), 100.0d);
                                                        Clouds clouds22 = new Clouds();
                                                        clouds22.setAll((int) Math.round(a92));
                                                        hourly2.setClouds(clouds22);
                                                        max = Math.max(0.0d, d.d(hour4.precip, 0.0d));
                                                        if (max > 0.0d) {
                                                        }
                                                        hourly2.setVisibility(Math.max(0L, Math.round(Math.max(0.0d, d.d(hour4.visibility, 0.0d)) * d55)));
                                                        hourly2.setPop(d.a(d.d(hour4.precipprob, 0.0d), 100.0d) / 100.0d);
                                                        h6 = d.h(l14, l12, l13);
                                                        Hourly.Sys sys22 = new Hourly.Sys();
                                                        if (!h6) {
                                                        }
                                                        sys22.setPod(str13);
                                                        hourly2.setSys(sys22);
                                                        hourly2.setWeather(Collections.singletonList(d.j(hour4.icon, hour4.conditions, max, a92, h6)));
                                                        if (z9) {
                                                        }
                                                        arrayList2 = arrayList52;
                                                        if (!z8) {
                                                        }
                                                        i18 = i12 + 1;
                                                        arrayList4 = arrayList2;
                                                        day3 = day2;
                                                        size2 = i11;
                                                        min = i13;
                                                        i17 = i14;
                                                        j14 = j10;
                                                        j15 = 0;
                                                    }
                                                }
                                                arrayList2 = arrayList4;
                                                i13 = min;
                                                i14 = i17;
                                                j10 = j14;
                                                day2 = day3;
                                                i18 = i12 + 1;
                                                arrayList4 = arrayList2;
                                                day3 = day2;
                                                size2 = i11;
                                                min = i13;
                                                i17 = i14;
                                                j14 = j10;
                                                j15 = 0;
                                            }
                                            arrayList = arrayList4;
                                            i9 = min;
                                            i10 = i17;
                                            j9 = j14;
                                            if (arrayList3.size() >= 48) {
                                                break;
                                            }
                                        }
                                        i17 = i10 + 1;
                                        arrayList4 = arrayList;
                                        list5 = list;
                                        d62 = d49;
                                        d61 = d55;
                                        min = i9;
                                        j14 = j9;
                                    } else {
                                        d49 = d62;
                                        arrayList = arrayList4;
                                        list = list5;
                                        break;
                                    }
                                }
                                if (arrayList3.isEmpty()) {
                                    arrayList3 = arrayList;
                                }
                                if (arrayList3.isEmpty()) {
                                    list5 = list;
                                    d50 = d17;
                                    d51 = d20;
                                    str12 = str16;
                                    hourlyResponse2 = null;
                                } else {
                                    hourlyResponse2 = new HourlyResponse();
                                    hourlyResponse2.setCod(200L);
                                    hourlyResponse2.setCnt(arrayList3.size());
                                    hourlyResponse2.setList(arrayList3);
                                    HourlyCity hourlyCity = new HourlyCity();
                                    str12 = str16;
                                    hourlyCity.setName(str12);
                                    Coord coord2 = new Coord();
                                    d51 = d20;
                                    coord2.setLat(d51);
                                    d50 = d17;
                                    coord2.setLon(d50);
                                    hourlyCity.setCoord(coord2);
                                    hourlyCity.setTimezone(j13);
                                    Day day4 = list.get(0);
                                    if (day4 != null) {
                                        j13 = j13;
                                        list5 = list;
                                        hourlyCity.setSunrise(d.l(0L, day4.sunriseEpoch));
                                        hourlyCity.setSunset(d.l(0L, day4.sunsetEpoch));
                                    } else {
                                        j13 = j13;
                                        list5 = list;
                                    }
                                    hourlyResponse2.setCity(hourlyCity);
                                }
                                hourlyResponse = hourlyResponse2;
                            } else {
                                d49 = 10.0d;
                                d50 = d17;
                                d51 = d20;
                                str12 = str16;
                                hourlyResponse = null;
                            }
                            if (z10) {
                                int min2 = Math.min(list5.size(), 8);
                                ArrayList arrayList6 = new ArrayList(min2);
                                int i19 = 0;
                                while (i19 < min2) {
                                    List<Day> list6 = list5;
                                    Day day5 = list6.get(i19);
                                    if (day5 == null) {
                                        i8 = min2;
                                        currentResponse2 = currentResponse3;
                                        i7 = i19;
                                        list5 = list6;
                                        d53 = d50;
                                    } else {
                                        Daily daily = new Daily();
                                        list5 = list6;
                                        daily.setDt(d.l((i19 * 86400) + currentTimeMillis, day5.datetimeEpoch));
                                        currentResponse2 = currentResponse3;
                                        daily.setSunrise(d.l(0L, day5.sunriseEpoch));
                                        daily.setSunset(d.l(0L, day5.sunsetEpoch));
                                        double d64 = d.d(day5.temp, 0.0d);
                                        double d65 = d.d(day5.tempmin, d64);
                                        double d66 = d.d(day5.tempmax, d64);
                                        i7 = i19;
                                        if (d66 < d65) {
                                            d52 = d65;
                                            d65 = d66;
                                        } else {
                                            d52 = d66;
                                        }
                                        i8 = min2;
                                        Temp temp = new Temp();
                                        d53 = d50;
                                        temp.setDay(Math.round(d.b(d64, z5)));
                                        temp.setMin(Math.round(d.b(d65, z5)));
                                        temp.setMax(Math.round(d.b(d52, z5)));
                                        temp.setMorn(temp.getMin());
                                        temp.setNight(temp.getMin());
                                        temp.setEve(temp.getDay());
                                        daily.setTemp(temp);
                                        double d67 = d.d(day5.feelslike, d64);
                                        FeelsLike feelsLike = new FeelsLike();
                                        double round2 = Math.round(d.b(d67, z5));
                                        feelsLike.setDay(round2);
                                        feelsLike.setNight(round2);
                                        feelsLike.setEve(round2);
                                        feelsLike.setMorn(round2);
                                        daily.setFeelsLike(feelsLike);
                                        daily.setPressure(Math.round(Math.max(0.0d, d.d(day5.pressure, 0.0d))));
                                        daily.setHumidity(Math.round(d.a(d.d(day5.humidity, 0.0d), 100.0d)));
                                        daily.setSpeed(d.c(Math.max(0.0d, d.d(day5.windspeed, 0.0d)), z5));
                                        daily.setDeg(d.k(d.d(day5.winddir, 0.0d)));
                                        double a10 = d.a(d.d(day5.precipprob, 0.0d), 100.0d);
                                        if (d.g(day5.cloudcover)) {
                                            d54 = d.a(day5.cloudcover.doubleValue(), 100.0d);
                                        } else {
                                            d54 = a10;
                                        }
                                        daily.setClouds((int) Math.round(d54));
                                        daily.setPop(a10 / 100.0d);
                                        double max8 = Math.max(0.0d, d.d(day5.precip, 0.0d));
                                        if (max8 > 0.0d) {
                                            daily.setRain(Double.valueOf(Math.round(max8 * d49) / d49));
                                        }
                                        daily.setWeather(Collections.singletonList(d.j(day5.icon, day5.conditions, max8, d54, false)));
                                        arrayList6.add(daily);
                                    }
                                    i19 = i7 + 1;
                                    currentResponse3 = currentResponse2;
                                    d50 = d53;
                                    min2 = i8;
                                }
                                currentResponse = currentResponse3;
                                double d68 = d50;
                                if (arrayList6.isEmpty()) {
                                    dailyResponse2 = null;
                                } else {
                                    dailyResponse2 = new DailyResponse();
                                    dailyResponse2.setCod("200");
                                    dailyResponse2.setCnt(arrayList6.size());
                                    dailyResponse2.setList(arrayList6);
                                    DailyCity dailyCity = new DailyCity();
                                    dailyCity.setName(str12);
                                    Coord coord3 = new Coord();
                                    coord3.setLat(d51);
                                    coord3.setLon(d68);
                                    dailyCity.setCoord(coord3);
                                    dailyCity.setTimezone(j13);
                                    dailyResponse2.setCity(dailyCity);
                                }
                                dailyResponse = dailyResponse2;
                            } else {
                                currentResponse = currentResponse3;
                                dailyResponse = null;
                            }
                            c1956d = new C1956d(currentResponse, hourlyResponse, dailyResponse, "visual_crossing", 11, false);
                            if (c1956d == null) {
                                return c1956d;
                            }
                            throw new IllegalStateException("Invalid Visual Crossing response payload");
                        }
                    }
                    c1956d = null;
                    if (c1956d == null) {
                    }
                } else {
                    G g = j6.f21756a;
                    throw new d4.b(g.f3339m, g.f3340n, "visual_crossing");
                }
            }
        }
        str2 = "en";
        visualCrossingAPI = f6697b;
        if (visualCrossingAPI == null) {
        }
        j6 = visualCrossingAPI.getTimelineNext7Days(format, "metric", "days,hours,current", "icons2", "datetime,datetimeEpoch,temp,tempmax,tempmin,feelslike,dew,humidity,precip,precipprob,windspeed,winddir,pressure,visibility,cloudcover,uvindex,sunrise,sunriseEpoch,sunset,sunsetEpoch,conditions,icon", str2, "U88B98NSB7KJ8FA7TUYJESSZW").j();
        if (!j6.f21756a.c()) {
        }
    }
}
