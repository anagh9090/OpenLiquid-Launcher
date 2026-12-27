package X3;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.renderscript.R;
import r0.e0;

/* loaded from: classes.dex */
public final class j extends e0 {

    /* renamed from: E, reason: collision with root package name */
    public final TextView f4077E;

    /* renamed from: F, reason: collision with root package name */
    public final TextView f4078F;

    /* renamed from: G, reason: collision with root package name */
    public final ImageView f4079G;

    public j(k kVar, View view) {
        super(view);
        TextView textView = (TextView) view.findViewById(R.id.forecast_time);
        this.f4077E = textView;
        this.f4079G = (ImageView) view.findViewById(R.id.forecast_weather);
        TextView textView2 = (TextView) view.findViewById(R.id.forecast_temperature_min);
        this.f4078F = textView2;
        if (kVar.f4082p) {
            textView.setTextColor(-1);
            textView2.setTextColor(-1);
        }
    }
}
