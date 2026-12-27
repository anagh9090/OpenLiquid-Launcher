package com.luutinhit.weather.network.visualcrossing;

import B1.C0031n;
import D1.m;
import D3.n;
import T4.x;
import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.text.TextUtils;
import androidx.annotation.Keep;
import c4.CallableC0231a;
import c4.b;
import c4.d;
import c4.e;
import c4.f;
import com.google.gson.reflect.TypeToken;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.activity.u;
import com.luutinhit.weather.WeatherFragment;
import com.luutinhit.weather.model.visualcrossing.VisualCrossingWeatherResponse;
import com.luutinhit.weather.network.c;
import com.luutinhit.weather.network.h;
import com.luutinhit.weather.network.i;
import com.luutinhit.weather.network.j;
import com.luutinhit.weather.network.visualcrossing.VisualCrossingWeather;
import com.luutinhit.weather.request.visualcrossing.VisualCrossingAPI;
import d1.C1708b;
import g2.g;
import h5.InterfaceC1799c;
import i5.a;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import o4.CallableC1990a;
import o4.RunnableC1991b;
import t4.AbstractC2142f;
import w3.k0;

@Keep
/* loaded from: classes.dex */
public class VisualCrossingWeather implements h {
    private static final int DEFAULT_CONNECTION_TIMEOUT = 5000;
    private static final VisualCrossingWeather mInstance = new VisualCrossingWeather();
    private double lat;
    private double lon;
    private Context mContext;
    private k0 mTinyDB;
    private f mWeatherInfoResult;
    private final String TAG = "VisualCrossingWeather";
    private d mErrorType = null;
    private int mConnectionTimeout = DEFAULT_CONNECTION_TIMEOUT;
    private e mUnit = e.f6749k;
    private final List<String> mLanguageSupport = Arrays.asList("ar", "bg", "cs", "da", "de", "el", "en", "es", "fa", "fi", "fr", "he", "hu", "it", "ja", "ko", "nl", "pl", "pt", "ru", "sk", "sr", "sv", "tr", "uk", "vi", "zh");

    public static VisualCrossingWeather getInstance() {
        getInstance(DEFAULT_CONNECTION_TIMEOUT);
        return mInstance;
    }

    public static String read(Context context, String str) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.openFileInput(str)));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                } else {
                    return sb.toString();
                }
            }
        } catch (FileNotFoundException | IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [c4.c] */
    private void requestAllWeatherInfo(final double d6, final double d7) {
        VisualCrossingWeather visualCrossingWeather;
        Throwable th;
        try {
            Geocoder geocoder = new Geocoder(this.mContext, Locale.getDefault());
            if (f3.f18256i) {
                try {
                    geocoder.getFromLocation(d6, d7, 1, new Geocoder.GeocodeListener() { // from class: c4.c
                        @Override // android.location.Geocoder.GeocodeListener
                        public final void onGeocode(List list) {
                            VisualCrossingWeather.this.requestAllWeatherInfo(list, d6, d7);
                        }
                    });
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    visualCrossingWeather = this;
                    th.getMessage();
                    visualCrossingWeather.mWeatherInfoResult.getClass();
                }
            }
            try {
                visualCrossingWeather = this;
                try {
                    try {
                        new CallableC1990a(new CallableC0231a(geocoder, d6, d7, 0)).T(AbstractC2142f.f24195b).R(new RunnableC1991b(new b(this, d6, d7), g4.b.a(), 0));
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        th.getMessage();
                        visualCrossingWeather.mWeatherInfoResult.getClass();
                    }
                } catch (NullPointerException e) {
                    throw e;
                } catch (Throwable th4) {
                    com.bumptech.glide.d.h0(th4);
                    NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
                    nullPointerException.initCause(th4);
                    throw nullPointerException;
                }
            } catch (Throwable th5) {
                th = th5;
                visualCrossingWeather = this;
            }
        } catch (Throwable th6) {
            th = th6;
            visualCrossingWeather = this;
        }
    }

    private void requestCurrentWeatherInfo(String str, double d6, double d7) {
        String str2;
        String str3;
        Object d8;
        if (this.mLanguageSupport.contains(Locale.getDefault().getLanguage())) {
            str2 = Locale.getDefault().getLanguage();
        } else {
            str2 = "en";
        }
        String str4 = str2;
        if (isFileSaveOneHour(this.mContext, "current_visual_crossing_weather.json")) {
            m mVar = new m(2);
            String read = read(this.mContext, "current_visual_crossing_weather.json");
            TypeToken typeToken = TypeToken.get(VisualCrossingWeatherResponse.class);
            if (read == null) {
                d8 = null;
            } else {
                d8 = mVar.d(new StringReader(read), typeToken);
            }
            VisualCrossingWeatherResponse visualCrossingWeatherResponse = (VisualCrossingWeatherResponse) Z2.d.j(VisualCrossingWeatherResponse.class).cast(d8);
            WeatherFragment weatherFragment = (WeatherFragment) this.mWeatherInfoResult;
            weatherFragment.getClass();
            if (visualCrossingWeatherResponse != null) {
                weatherFragment.k0(new n(weatherFragment, str, visualCrossingWeatherResponse, 8));
                return;
            }
            return;
        }
        this.mContext.getPackageName();
        if (this.mUnit == e.f6749k) {
            str3 = "metric";
        } else {
            str3 = "imperial";
        }
        String str5 = str3;
        g gVar = new g(this, str, 16, false);
        u uVar = new u(5);
        uVar.f20090l = gVar;
        C0031n c0031n = new C0031n(20);
        c0031n.c("https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline/");
        x b2 = c.b();
        Objects.requireNonNull(b2, "client == null");
        c0031n.f430m = b2;
        ((ArrayList) c0031n.f432o).add(new a(new m(2)));
        InterfaceC1799c<VisualCrossingWeatherResponse> weatherData = ((VisualCrossingAPI) c0031n.h().c(VisualCrossingAPI.class)).getWeatherData(d6, d7, str5, str4, "2CAQ98KCZNT7S4J9TPPRB38V2");
        String str6 = weatherData.l().f3316a.f3459i;
        weatherData.g(new C1708b(4, uVar));
    }

    public boolean write(Context context, String str, String str2) {
        try {
            FileOutputStream openFileOutput = context.openFileOutput(str, 0);
            if (str2 != null) {
                openFileOutput.write(str2.getBytes());
            }
            openFileOutput.close();
            return true;
        } catch (FileNotFoundException | IOException unused) {
            return false;
        }
    }

    public e getUnit() {
        return this.mUnit;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:5|(12:10|11|12|13|14|15|16|17|18|(1:24)|25|(1:37)(2:29|(2:35|36)(1:33)))|43|11|12|13|14|15|16|17|18|(3:20|22|24)|25|(2:27|37)(1:38)) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0034, code lost:
    
        r3 = 0.0d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0028, code lost:
    
        r8 = 0.0d;
     */
    @Override // com.luutinhit.weather.network.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void gotLocation(Location location, i iVar) {
        double d6;
        double d7;
        double[] n2;
        try {
            Objects.toString(location);
            if (location == null) {
                if (iVar != i.f20919k && iVar != i.f20920l) {
                    this.mErrorType = d.f6746l;
                    d6 = Double.parseDouble(this.mTinyDB.f("current_lat_location"));
                    d7 = Double.parseDouble(this.mTinyDB.f("current_lon_location"));
                    if (d6 == 0.0d && d7 == 0.0d && (n2 = com.luutinhit.weather.network.n.n(this.mContext)) != null) {
                        d6 = n2[0];
                        d7 = n2[1];
                    }
                    if (d6 == this.lat && d7 != this.lon) {
                        if (d6 != 0.0d || d7 != 0.0d) {
                            requestAllWeatherInfo(d6, d7);
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.mErrorType = d.f6747m;
                d6 = Double.parseDouble(this.mTinyDB.f("current_lat_location"));
                d7 = Double.parseDouble(this.mTinyDB.f("current_lon_location"));
                if (d6 == 0.0d) {
                    d6 = n2[0];
                    d7 = n2[1];
                }
                if (d6 == this.lat) {
                    return;
                } else {
                    return;
                }
            }
            double latitude = location.getLatitude();
            double longitude = location.getLongitude();
            k0 k0Var = this.mTinyDB;
            k0Var.getClass();
            k0Var.i("current_lat_location", String.valueOf(latitude));
            k0 k0Var2 = this.mTinyDB;
            k0Var2.getClass();
            k0Var2.i("current_lon_location", String.valueOf(longitude));
            requestAllWeatherInfo(latitude, longitude);
        } catch (Throwable unused) {
            this.mWeatherInfoResult.getClass();
        }
    }

    public boolean isFilePresent(Context context, String str) {
        return new File(context.getFilesDir().getAbsolutePath() + "/" + str).exists();
    }

    public boolean isFileSaveOneHour(Context context, String str) {
        File file = new File(context.getFilesDir().getAbsolutePath() + "/" + str);
        int currentTimeMillis = (int) ((System.currentTimeMillis() - file.lastModified()) / 3600000);
        if (file.exists() && currentTimeMillis < 1) {
            return true;
        }
        return false;
    }

    public void queryWeatherByGPS(Context context, f fVar) {
        if (!c.c(context)) {
            this.mErrorType = d.f6745k;
            return;
        }
        this.mContext = context;
        this.mTinyDB = new k0(context);
        this.mWeatherInfoResult = fVar;
        new j().b(context, this);
    }

    public void setUnit(e eVar) {
        this.mUnit = eVar;
    }

    public static VisualCrossingWeather getInstance(int i6) {
        return getInstance(i6, false);
    }

    public static VisualCrossingWeather getInstance(int i6, boolean z5) {
        VisualCrossingWeather visualCrossingWeather = mInstance;
        visualCrossingWeather.mConnectionTimeout = i6;
        return visualCrossingWeather;
    }

    public void requestAllWeatherInfo(List<Address> list, double d6, double d7) {
        VisualCrossingWeather visualCrossingWeather;
        double d8;
        double d9;
        String str;
        if (list == null || list.size() <= 0) {
            return;
        }
        String locality = list.get(0).getLocality();
        String subAdminArea = list.get(0).getSubAdminArea();
        String adminArea = list.get(0).getAdminArea();
        list.get(0).getCountryName();
        if (TextUtils.isEmpty(locality)) {
            visualCrossingWeather = this;
            d8 = d6;
            d9 = d7;
            str = TextUtils.isEmpty(subAdminArea) ? adminArea : subAdminArea;
        } else {
            visualCrossingWeather = this;
            d8 = d6;
            d9 = d7;
            str = locality;
        }
        visualCrossingWeather.requestCurrentWeatherInfo(str, d8, d9);
    }
}
