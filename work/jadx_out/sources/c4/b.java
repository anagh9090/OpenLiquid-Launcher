package c4;

import com.luutinhit.weather.network.visualcrossing.VisualCrossingWeather;
import h4.InterfaceC1795b;
import java.util.List;

/* loaded from: classes.dex */
public final class b implements f4.b {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ double f6739k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ double f6740l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ VisualCrossingWeather f6741m;

    public b(VisualCrossingWeather visualCrossingWeather, double d6, double d7) {
        this.f6741m = visualCrossingWeather;
        this.f6739k = d6;
        this.f6740l = d7;
    }

    @Override // f4.b
    public final void a(Object obj) {
        this.f6741m.requestAllWeatherInfo((List) obj, this.f6739k, this.f6740l);
    }

    @Override // f4.b
    public final void d() {
    }

    @Override // f4.b
    public final void c(InterfaceC1795b interfaceC1795b) {
    }

    @Override // f4.b
    public final void onError(Throwable th) {
    }
}
