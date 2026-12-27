package X3;

import android.view.View;
import com.luutinhit.weather.WeatherCitiesActivity;

/* loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f4055k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ e f4056l;

    public b(e eVar, c cVar) {
        this.f4056l = eVar;
        this.f4055k = cVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        WeatherCitiesActivity weatherCitiesActivity = this.f4056l.f4067r;
        int j6 = this.f4055k.j();
        e eVar = weatherCitiesActivity.f20812I;
        eVar.f4065p.remove(j6);
        eVar.h(j6);
    }
}
