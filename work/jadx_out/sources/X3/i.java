package X3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.leftpage.widgets.C1608k;
import com.luutinhit.weather.utils.RangeSeekBar;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;
import r0.AbstractC2049D;
import r0.e0;

/* loaded from: classes.dex */
public final class i extends AbstractC2049D {

    /* renamed from: n, reason: collision with root package name */
    public final LayoutInflater f4072n;

    /* renamed from: o, reason: collision with root package name */
    public int f4073o;

    /* renamed from: p, reason: collision with root package name */
    public int f4074p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f4075q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public final SimpleDateFormat f4076r;

    public i(Context context) {
        new SimpleDateFormat("h:mm ", Locale.getDefault());
        this.f4076r = new SimpleDateFormat("EEE ", Locale.getDefault());
        this.f4072n = LayoutInflater.from(context);
    }

    @Override // r0.AbstractC2049D
    public final int c() {
        int size;
        this.f4075q.size();
        ArrayList arrayList = this.f4075q;
        if (arrayList == null) {
            size = 0;
        } else {
            size = arrayList.size();
        }
        return size + 1;
    }

    @Override // r0.AbstractC2049D
    public final int e(int i6) {
        if (i6 == 0) {
            return 10000;
        }
        return 0;
    }

    @Override // r0.AbstractC2049D
    public final void j(e0 e0Var, int i6) {
        if (i6 > 0) {
            h hVar = (h) e0Var;
            C1608k c1608k = (C1608k) this.f4075q.get(i6 - 1);
            hVar.f4068E.setText(this.f4076r.format(Long.valueOf(c1608k.f18897a)));
            hVar.f4070G.c(c1608k.f18900d, c1608k.f18899c, this.f4073o, this.f4074p);
            hVar.f4071H.setImageResource(c1608k.f18898b);
            hVar.f4069F.setText(String.format(Locale.getDefault(), "%d%s", Integer.valueOf(c1608k.e), "%"));
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [r0.e0, X3.h] */
    @Override // r0.AbstractC2049D
    public final e0 l(ViewGroup viewGroup, int i6) {
        LayoutInflater layoutInflater = this.f4072n;
        if (i6 == 10000) {
            return new e0(layoutInflater.inflate(R.layout.recycler_daily_forecast_header, viewGroup, false));
        }
        View inflate = layoutInflater.inflate(R.layout.recycler_daily_forecast, viewGroup, false);
        ?? e0Var = new e0(inflate);
        e0Var.f4068E = (TextView) inflate.findViewById(R.id.daily_week);
        e0Var.f4070G = (RangeSeekBar) inflate.findViewById(R.id.daily_temp_min_max);
        e0Var.f4071H = (ImageView) inflate.findViewById(R.id.daily_weather_state);
        e0Var.f4069F = (TextView) inflate.findViewById(R.id.daily_clouds_percent);
        return e0Var;
    }
}
