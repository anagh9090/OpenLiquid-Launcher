package c4;

import android.location.Geocoder;
import com.luutinhit.weather.network.visualcrossing.VisualCrossingWeather;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* renamed from: c4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC0231a implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6735k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Geocoder f6736l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ double f6737m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ double f6738n;

    public /* synthetic */ CallableC0231a(Geocoder geocoder, double d6, double d7, int i6) {
        this.f6735k = i6;
        this.f6736l = geocoder;
        this.f6737m = d6;
        this.f6738n = d7;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f6735k) {
            case 0:
                return VisualCrossingWeather.a(this.f6736l, this.f6737m, this.f6738n);
            default:
                try {
                    return this.f6736l.getFromLocation(this.f6737m, this.f6738n, 1);
                } catch (Exception e) {
                    e.getMessage();
                    return new ArrayList();
                }
        }
    }
}
