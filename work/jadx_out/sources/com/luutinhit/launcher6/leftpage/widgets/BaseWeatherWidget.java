package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.RunnableC1674z;
import com.luutinhit.weather.WeatherActivity;
import com.luutinhit.weather.model.openweathermodel.CurrentResponse;
import com.luutinhit.weather.model.openweathermodel.DailyResponse;
import com.luutinhit.weather.model.openweathermodel.HourlyResponse;
import com.luutinhit.weather.network.OpenWeather;
import java.util.Calendar;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class BaseWeatherWidget extends D3.d implements SharedPreferences.OnSharedPreferenceChangeListener, View.OnClickListener, com.luutinhit.weather.network.o {

    /* renamed from: y1, reason: collision with root package name */
    public static final /* synthetic */ int f18502y1 = 0;

    /* renamed from: b1, reason: collision with root package name */
    public final Context f18503b1;

    /* renamed from: c1, reason: collision with root package name */
    public final View f18504c1;

    /* renamed from: d1, reason: collision with root package name */
    public final TextView f18505d1;

    /* renamed from: e1, reason: collision with root package name */
    public final TextView f18506e1;

    /* renamed from: f1, reason: collision with root package name */
    public final TextView f18507f1;

    /* renamed from: g1, reason: collision with root package name */
    public final TextView f18508g1;
    public final ImageView h1;

    /* renamed from: i1, reason: collision with root package name */
    public final ConstraintLayout f18509i1;
    public final ViewStub j1;

    /* renamed from: k1, reason: collision with root package name */
    public LinearLayout f18510k1;

    /* renamed from: l1, reason: collision with root package name */
    public boolean f18511l1;
    public final w3.k0 m1;

    /* renamed from: n1, reason: collision with root package name */
    public final OpenWeather f18512n1;

    /* renamed from: o1, reason: collision with root package name */
    public long f18513o1;

    /* renamed from: p1, reason: collision with root package name */
    public boolean f18514p1;

    /* renamed from: q1, reason: collision with root package name */
    public final int f18515q1;

    /* renamed from: r1, reason: collision with root package name */
    public View.OnClickListener f18516r1;

    /* renamed from: s1, reason: collision with root package name */
    public ViewOnLongClickListenerC1598a f18517s1;

    /* renamed from: t1, reason: collision with root package name */
    public int f18518t1;

    /* renamed from: u1, reason: collision with root package name */
    public boolean f18519u1;

    /* renamed from: v1, reason: collision with root package name */
    public boolean f18520v1;
    public boolean w1;

    /* renamed from: x1, reason: collision with root package name */
    public final int f18521x1;

    public BaseWeatherWidget(Context context, AttributeSet attributeSet, int i6, int i7, int i8) {
        super(context, attributeSet, i6);
        this.f18511l1 = false;
        this.f18512n1 = OpenWeather.getInstance(5000, true);
        this.f18513o1 = -1L;
        this.f18514p1 = false;
        this.f18518t1 = -1;
        this.f18519u1 = false;
        this.f18520v1 = false;
        this.w1 = false;
        this.f18521x1 = i7;
        setIgnoreGlobalToggle(true);
        setGlassEnabled(false);
        this.f18503b1 = context;
        this.f18504c1 = LayoutInflater.from(context).inflate(i8, (ViewGroup) this, true);
        Launcher l2 = w3.j0.l(context);
        if (l2 != null) {
            this.f897P0 = l2;
            this.m1 = l2.getTinyDB();
        } else if (context instanceof Launcher) {
            Launcher launcher = (Launcher) context;
            this.f897P0 = launcher;
            this.m1 = launcher.getTinyDB();
        }
        if (this.m1 == null) {
            this.m1 = new w3.k0(context);
        }
        this.f18515q1 = getDefaultWidgetPadding();
        com.luutinhit.weather.network.n.v(this.f18503b1);
        com.luutinhit.weather.network.n.p(this.f18503b1);
        this.f18505d1 = (TextView) this.f18504c1.findViewById(R.id.current_temperature);
        this.f18506e1 = (TextView) this.f18504c1.findViewById(R.id.temperature_range);
        this.f18507f1 = (TextView) this.f18504c1.findViewById(R.id.city_name);
        this.f18508g1 = (TextView) this.f18504c1.findViewById(R.id.weather_state);
        this.h1 = (ImageView) this.f18504c1.findViewById(R.id.weather_icon);
        this.f18509i1 = (ConstraintLayout) this.f18504c1.findViewById(R.id.weather_info);
        this.j1 = (ViewStub) this.f18504c1.findViewById(R.id.stub_location_permission);
        setOnClickListener(this);
    }

    @Override // D3.d
    public final void C0() {
        if (!q0()) {
            r.k(this, this.f897P0, false, this.f18509i1, this.f18510k1);
            L();
            L0();
            if (B()) {
                G();
            }
        }
    }

    public final void I0() {
        boolean z5;
        boolean z6;
        int i6;
        View findViewById;
        if (com.luutinhit.weather.network.n.f(this.f18503b1) != this.f18513o1) {
            K0();
        }
        LinearLayout linearLayout = this.f18510k1;
        boolean z7 = true;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (w3.j0.y(this.f18503b1)) {
            LinearLayout linearLayout2 = this.f18510k1;
            if (linearLayout2 != null && linearLayout2.getVisibility() != 8) {
                this.f18510k1.setVisibility(8);
            }
            if (this.f18509i1.getVisibility() != 0) {
                this.f18509i1.setVisibility(0);
            }
            if (z5 && B()) {
                G();
            }
            if (!q0()) {
                getOpenWeather();
                return;
            }
            return;
        }
        LinearLayout linearLayout3 = this.f18510k1;
        if (linearLayout3 == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        ViewStub viewStub = this.j1;
        ViewOnLongClickListenerC1598a viewOnLongClickListenerC1598a = this.f18517s1;
        if (linearLayout3 == null) {
            linearLayout3 = null;
            if (viewStub != null && viewStub.getParent() != null) {
                View inflate = viewStub.inflate();
                if ((inflate instanceof LinearLayout) && (findViewById = (linearLayout3 = (LinearLayout) inflate).findViewById(R.id.button_request_location_permission)) != null) {
                    findViewById.setOnClickListener(this);
                    if (viewOnLongClickListenerC1598a != null) {
                        findViewById.setOnLongClickListener(viewOnLongClickListenerC1598a);
                    }
                }
            }
        }
        this.f18510k1 = linearLayout3;
        if (linearLayout3 != null) {
            if (z6) {
                float x02 = x0(this.f18521x1, linearLayout3, false, this.f18515q1);
                boolean B5 = B();
                Context context = this.f18503b1;
                if (!Launcher.isUseLiquidGlass || B5 || r.f(context)) {
                    z7 = false;
                }
                if (B5) {
                    i6 = 0;
                } else {
                    int i7 = Calendar.getInstance().get(11);
                    if (i7 > 6 && i7 < 18) {
                        i6 = R.drawable.weather_background_default_round;
                    } else {
                        i6 = R.drawable.weather_background_clear_night_round;
                    }
                }
                LinearLayout linearLayout4 = this.f18510k1;
                if (B5) {
                    x02 = 0.0f;
                }
                r.b(linearLayout4, B5, z7, i6, x02);
            }
            if (this.f18510k1.getVisibility() != 0) {
                this.f18510k1.setVisibility(0);
            }
        }
        if (this.f18509i1.getVisibility() != 4) {
            this.f18509i1.setVisibility(4);
        }
        if (!z5 && B()) {
            G();
        }
    }

    public void J0() {
    }

    public final void K0() {
        try {
            if (this.m1 != null) {
                this.f18513o1 = com.luutinhit.weather.network.n.f(this.f18503b1);
                r.i(this.m1, this.f18508g1, this.h1, this.f18505d1, this.f18507f1, this.f18506e1);
                J0();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void L0() {
        boolean z5;
        ConstraintLayout constraintLayout = this.f18509i1;
        if (constraintLayout != null) {
            int i6 = this.f18515q1;
            int i7 = this.f18521x1;
            int i8 = 0;
            float x02 = x0(i7, constraintLayout, false, i6);
            LinearLayout linearLayout = this.f18510k1;
            if (linearLayout != null) {
                x0(i7, linearLayout, false, this.f18515q1);
            }
            boolean B5 = B();
            Context context = this.f18503b1;
            if (Launcher.isUseLiquidGlass && !B5 && !r.f(context)) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!B5) {
                int i9 = Calendar.getInstance().get(11);
                if (i9 > 6 && i9 < 18) {
                    i8 = R.drawable.weather_background_default_round;
                } else {
                    i8 = R.drawable.weather_background_clear_night_round;
                }
            }
            if (B5) {
                x02 = 0.0f;
            }
            if (!this.f18519u1 || this.f18518t1 != i8 || this.f18520v1 != B5 || this.w1 != z5) {
                this.f18519u1 = true;
                this.f18518t1 = i8;
                this.f18520v1 = B5;
                this.w1 = z5;
                r.b(this.f18509i1, B5, z5, i8, x02);
                LinearLayout linearLayout2 = this.f18510k1;
                if (linearLayout2 != null) {
                    r.b(linearLayout2, B5, z5, i8, x02);
                }
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final void S(int i6, int i7) {
        super.S(i6 - Math.round(getGlassLeft()), i7 - Math.round(getGlassTop()));
    }

    @Override // com.luutinhit.weather.network.o
    public final void f(String str, CurrentResponse currentResponse, Throwable th) {
        try {
            if (this.f18514p1) {
                try {
                    postOnAnimation(new RunnableC1674z(this, currentResponse, th, str, 3));
                } catch (Throwable th2) {
                    th = th2;
                    th.getMessage();
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassHeight() {
        View view = this.f18509i1;
        View view2 = this.f18510k1;
        int glassHeight = super.getGlassHeight();
        if (view2 != null && view2.getVisibility() == 0) {
            view = view2;
        }
        if (view != null && view.getHeight() > 0) {
            return view.getHeight();
        }
        return glassHeight;
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassLeft() {
        View view = this.f18509i1;
        View view2 = this.f18510k1;
        if (view2 != null && view2.getVisibility() == 0) {
            view = view2;
        }
        if (view != null) {
            return view.getLeft();
        }
        return 0.0f;
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public float getGlassTop() {
        View view = this.f18509i1;
        View view2 = this.f18510k1;
        if (view2 != null && view2.getVisibility() == 0) {
            view = view2;
        }
        if (view != null) {
            return view.getTop();
        }
        return 0.0f;
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView
    public int getGlassWidth() {
        View view = this.f18509i1;
        View view2 = this.f18510k1;
        int glassWidth = super.getGlassWidth();
        if (view2 != null && view2.getVisibility() == 0) {
            view = view2;
        }
        if (view != null && view.getWidth() > 0) {
            return view.getWidth();
        }
        return glassWidth;
    }

    public void getOpenWeather() {
        com.luutinhit.weather.network.d dVar;
        if (!q0() && w3.j0.y(this.f18503b1)) {
            if (com.luutinhit.weather.network.n.v(this.f18503b1)) {
                dVar = com.luutinhit.weather.network.d.f20909l;
            } else {
                dVar = com.luutinhit.weather.network.d.f20908k;
            }
            OpenWeather openWeather = this.f18512n1;
            openWeather.setUnit(dVar);
            openWeather.requestWeather(this.f18503b1, false, this);
        }
    }

    @Override // com.luutinhit.weather.network.o
    public final void h(DailyResponse dailyResponse) {
        if (!this.f18514p1) {
            return;
        }
        postOnAnimation(new B3.t(8, this, dailyResponse));
    }

    @Override // D3.y
    public final void j0(boolean z5) {
        if (!q0()) {
            if (!z5) {
                if (B()) {
                    b0();
                }
            } else {
                r.k(this, this.f897P0, false, this.f18509i1, this.f18510k1);
                L0();
                I0();
                if (B()) {
                    b0();
                }
            }
        }
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f18514p1 = true;
        F0();
        r.k(this, this.f897P0, q0(), this.f18509i1, this.f18510k1);
        if (!q0()) {
            w3.k0 k0Var = this.m1;
            if (k0Var != null) {
                k0Var.k(this);
            }
            this.f18512n1.registerListener(this);
        }
        L0();
        I0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Objects.toString(view);
        if (view.getId() == R.id.button_request_location_permission) {
            Launcher launcher = this.f897P0;
            if (launcher == null) {
                launcher = w3.j0.l(this.f18503b1);
            }
            if (launcher == null) {
                Context context = this.f18503b1;
                if (context instanceof Launcher) {
                    launcher = (Launcher) context;
                }
            }
            if (launcher != null) {
                w3.j0.C(launcher);
                return;
            }
            return;
        }
        if (q0()) {
            View.OnClickListener onClickListener = this.f18516r1;
            if (onClickListener != null && onClickListener != this) {
                onClickListener.onClick(this);
                return;
            }
            return;
        }
        Launcher l2 = w3.j0.l(getContext());
        if (l2 != null && !l2.isShaking()) {
            Intent intent = new Intent(this.f18503b1, (Class<?>) WeatherActivity.class);
            if (this.f18511l1) {
                intent.putExtra("have_history", true);
            }
            intent.addFlags(268435456);
            this.f18503b1.startActivity(intent);
        }
    }

    @Override // D3.d, com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.f18514p1 = false;
        w3.k0 k0Var = this.m1;
        if (k0Var != null) {
            k0Var.l(this);
        }
        this.f18512n1.unregisterListener(this);
        super.onDetachedFromWindow();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (!q0()) {
            if ((!B() || getBackdropManager() == null) && r.f(this.f18503b1) && r.k(this, this.f897P0, false, this.f18509i1, this.f18510k1)) {
                L0();
                G();
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        s0(this.f18521x1, i6, i7);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (str != null && !q0()) {
            char c6 = 65535;
            switch (str.hashCode()) {
                case -557865368:
                    if (str.equals("preference_unit")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case 145869477:
                    if (str.equals("preference_weather_widget_liquid_glass")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case 721068335:
                    if (str.equals("preference_auto_refresh")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case 1101356957:
                    if (str.equals("preference_liquid_glass")) {
                        c6 = 3;
                        break;
                    }
                    break;
            }
            switch (c6) {
                case 0:
                    com.luutinhit.weather.network.n.v(this.f18503b1);
                    if (this.f18514p1) {
                        getOpenWeather();
                        return;
                    }
                    return;
                case 1:
                    r.j(sharedPreferences.getBoolean("preference_weather_widget_liquid_glass", false));
                    r.k(this, this.f897P0, false, this.f18509i1, this.f18510k1);
                    L0();
                    if (B()) {
                        G();
                        return;
                    }
                    return;
                case 2:
                    com.luutinhit.weather.network.n.p(this.f18503b1);
                    if (this.f18514p1) {
                        getOpenWeather();
                        return;
                    }
                    return;
                case 3:
                    boolean z5 = sharedPreferences.getBoolean("preference_liquid_glass", com.bumptech.glide.e.L(getContext()));
                    Launcher.isUseLiquidGlass = z5;
                    if (!z5) {
                        r.j(false);
                    }
                    r.k(this, this.f897P0, false, this.f18509i1, this.f18510k1);
                    L0();
                    if (B()) {
                        G();
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
        if (i6 == 0 && this.f18514p1 && !q0()) {
            if (com.luutinhit.weather.network.n.f(this.f18503b1) != this.f18513o1) {
                K0();
            }
            if (w3.j0.y(this.f18503b1)) {
                LinearLayout linearLayout = this.f18510k1;
                if (linearLayout != null && linearLayout.getVisibility() == 0) {
                    I0();
                } else {
                    getOpenWeather();
                }
            }
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (onClickListener != this) {
            this.f18516r1 = onClickListener;
        }
        super.setOnClickListener(this);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        ViewOnLongClickListenerC1598a viewOnLongClickListenerC1598a;
        View findViewById;
        super.setOnLongClickListener(onLongClickListener);
        if (onLongClickListener != null) {
            viewOnLongClickListenerC1598a = new ViewOnLongClickListenerC1598a(this, onLongClickListener, 1);
        } else {
            viewOnLongClickListenerC1598a = null;
        }
        this.f18517s1 = viewOnLongClickListenerC1598a;
        LinearLayout linearLayout = this.f18510k1;
        if (linearLayout != null && (findViewById = linearLayout.findViewById(R.id.button_request_location_permission)) != null) {
            findViewById.setOnLongClickListener(this.f18517s1);
        }
    }

    @Override // com.luutinhit.weather.network.o
    public void e(HourlyResponse hourlyResponse) {
    }
}
