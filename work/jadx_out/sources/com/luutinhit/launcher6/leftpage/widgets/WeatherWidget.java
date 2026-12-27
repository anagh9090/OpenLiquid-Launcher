package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.renderscript.R;
import com.luutinhit.weather.model.openweathermodel.Hourly;
import com.luutinhit.weather.model.openweathermodel.HourlyResponse;
import com.luutinhit.weather.model.openweathermodel.Main;
import com.luutinhit.weather.model.openweathermodel.Weather;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class WeatherWidget extends BaseWeatherWidget {

    /* renamed from: A1, reason: collision with root package name */
    public static final /* synthetic */ int f18799A1 = 0;

    /* renamed from: z1, reason: collision with root package name */
    public final X3.k f18800z1;

    public WeatherWidget(Context context) {
        this(context, null);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [com.luutinhit.launcher6.leftpage.widgets.l, java.lang.Object] */
    private void setListHourlyForecast(List<Hourly> list) {
        int i6;
        if (list != null && !list.isEmpty() && this.f18514p1) {
            SimpleDateFormat r5 = com.luutinhit.weather.network.n.r();
            int min = Math.min(list.size(), 6);
            ArrayList arrayList = new ArrayList(min);
            for (int i7 = 0; i7 < min; i7++) {
                Hourly hourly = list.get(i7);
                if (hourly != null) {
                    ?? obj = new Object();
                    obj.f18902a = r5.format(Long.valueOf(hourly.getDt()));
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
            if (!arrayList.isEmpty() && this.f18800z1 != null) {
                postOnAnimation(new g0(this, arrayList, 1));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r10v0, types: [com.luutinhit.launcher6.leftpage.widgets.l, java.lang.Object] */
    @Override // com.luutinhit.launcher6.leftpage.widgets.BaseWeatherWidget
    public final void J0() {
        ArrayList c6;
        Context context;
        String str;
        w3.k0 k0Var = this.m1;
        if (k0Var != null && this.f18800z1 != null) {
            ArrayList e = k0Var.e("daily_weather_day");
            ArrayList e4 = this.m1.e("daily_weather_temp_low");
            ArrayList c7 = this.m1.c("hourly_weather_codes");
            ArrayList e6 = this.m1.e("hourly_weather_icons");
            boolean isEmpty = c7.isEmpty();
            if (!isEmpty) {
                c6 = null;
            } else {
                c6 = this.m1.c("daily_weather_drawable_id");
            }
            if (!e.isEmpty()) {
                if (!TextUtils.isEmpty((CharSequence) e.get(0))) {
                    int min = Math.min(6, Math.min(e.size(), e4.size()));
                    if (!isEmpty) {
                        min = Math.min(min, c7.size());
                    } else if (c6 != null && !c6.isEmpty()) {
                        min = Math.min(min, c6.size());
                    }
                    ArrayList arrayList = new ArrayList(min);
                    for (int i6 = 0; i6 < min; i6++) {
                        ?? obj = new Object();
                        obj.f18902a = (String) e.get(i6);
                        obj.f18903b = (String) e4.get(i6);
                        if (!isEmpty) {
                            if (i6 < e6.size()) {
                                str = (String) e6.get(i6);
                            } else {
                                str = null;
                            }
                            obj.f18904c = com.luutinhit.weather.network.n.q(((Integer) c7.get(i6)).intValue(), str);
                        } else if (c6 != null && i6 < c6.size()) {
                            obj.f18904c = com.luutinhit.weather.network.n.C(((Integer) c6.get(i6)).intValue(), R.drawable.ic_cloudy);
                        } else {
                            obj.f18904c = R.drawable.ic_cloudy;
                        }
                        arrayList.add(obj);
                    }
                    postOnAnimation(new g0(this, arrayList, 0));
                }
            }
            if (isEmpty && (context = this.f18503b1) != null) {
                com.luutinhit.weather.network.n.D(context, new h0(this, 0));
            }
        }
    }

    @Override // com.luutinhit.launcher6.leftpage.widgets.BaseWeatherWidget, com.luutinhit.weather.network.o
    public final void e(HourlyResponse hourlyResponse) {
        if (this.f18514p1 && hourlyResponse != null) {
            this.f18513o1 = com.luutinhit.weather.network.n.f(this.f18503b1);
            List<Hourly> list = hourlyResponse.getList();
            if (list != null && !list.isEmpty()) {
                setListHourlyForecast(list);
            }
        }
    }

    public WeatherWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WeatherWidget(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6, 2, R.layout.weather_widget);
        RecyclerView recyclerView = (RecyclerView) this.f18504c1.findViewById(R.id.forecast_list);
        recyclerView.setLayoutManager(new GridLayoutManager(6, 0));
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemAnimator(null);
        X3.k kVar = new X3.k(this.f18503b1);
        this.f18800z1 = kVar;
        recyclerView.setAdapter(kVar);
        K0();
    }
}
