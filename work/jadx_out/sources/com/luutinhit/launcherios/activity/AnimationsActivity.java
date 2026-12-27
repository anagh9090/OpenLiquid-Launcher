package com.luutinhit.launcherios.activity;

import android.app.WallpaperManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcherios.customsettings.SwitchView;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class AnimationsActivity extends BaseActivity {

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ int f19667Y = 0;

    /* renamed from: K, reason: collision with root package name */
    public SharedPreferences f19668K;

    /* renamed from: L, reason: collision with root package name */
    public View f19669L;

    /* renamed from: M, reason: collision with root package name */
    public LinearLayoutRound f19670M;

    /* renamed from: N, reason: collision with root package name */
    public TextView f19671N;

    /* renamed from: O, reason: collision with root package name */
    public TextView f19672O;

    /* renamed from: P, reason: collision with root package name */
    public TextView f19673P;

    /* renamed from: Q, reason: collision with root package name */
    public View f19674Q;

    /* renamed from: R, reason: collision with root package name */
    public View f19675R;

    /* renamed from: S, reason: collision with root package name */
    public SwitchView f19676S;

    /* renamed from: T, reason: collision with root package name */
    public SwitchView f19677T;

    /* renamed from: U, reason: collision with root package name */
    public SwitchView f19678U;

    /* renamed from: V, reason: collision with root package name */
    public WallpaperManager f19679V;

    /* renamed from: W, reason: collision with root package name */
    public final ExecutorService f19680W = Executors.newSingleThreadExecutor();

    /* renamed from: X, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.G f19681X = new com.google.android.gms.ads.internal.util.G(3, this);

    public final void L(String str, boolean z5) {
        try {
            SharedPreferences.Editor edit = this.f19668K.edit();
            edit.putBoolean(str, z5);
            edit.apply();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void onClick(View view) {
        if (view != null) {
            int id = view.getId();
            if (id != R.id.item_unlock_animations && id != R.id.unlock_animation) {
                if (id != R.id.item_parallax_zoom_animation && id != R.id.parallax_zoom_wallpaper_animations) {
                    if (id == R.id.item_open_close_animations || id == R.id.open_close_app_animation) {
                        this.f19677T.c(!r2.f20204r);
                        return;
                    }
                    return;
                }
                this.f19678U.c(!r2.f20204r);
                return;
            }
            this.f19676S.c(!r2.f20204r);
        }
    }

    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z5;
        Sensor sensor;
        int i6;
        int i7;
        int i8;
        int i9;
        super.onCreate(bundle);
        setContentView(R.layout.activity_animations);
        this.f19669L = findViewById(R.id.root_layout);
        this.f19670M = (LinearLayoutRound) findViewById(R.id.card_animations);
        this.f19671N = (TextView) findViewById(R.id.tv_unlock_anim_title);
        this.f19672O = (TextView) findViewById(R.id.tv_open_close_anim_title);
        this.f19673P = (TextView) findViewById(R.id.tv_parallax_zoom_title);
        this.f19674Q = findViewById(R.id.divider_anim_1);
        this.f19675R = findViewById(R.id.divider_anim_2);
        K(R.string.animations);
        this.f19668K = e5.b.x(this);
        this.f19679V = WallpaperManager.getInstance(this);
        SwitchView switchView = (SwitchView) findViewById(R.id.unlock_animation);
        this.f19676S = switchView;
        boolean z6 = true;
        try {
            z5 = this.f19668K.getBoolean("unlock_animation", true);
        } catch (Throwable unused) {
            z5 = true;
        }
        switchView.setChecked(z5);
        final int i10 = 0;
        this.f19676S.setOnSwitchChangeListener(new H3.g(this) { // from class: com.luutinhit.launcherios.activity.a

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ AnimationsActivity f20041l;

            {
                this.f20041l = this;
            }

            @Override // H3.g
            public final void b(boolean z7) {
                AnimationsActivity animationsActivity = this.f20041l;
                switch (i10) {
                    case 0:
                        int i11 = AnimationsActivity.f19667Y;
                        animationsActivity.L("unlock_animation", z7);
                        return;
                    case 1:
                        int i12 = AnimationsActivity.f19667Y;
                        animationsActivity.L("open_close_animation", z7);
                        return;
                    default:
                        int i13 = AnimationsActivity.f19667Y;
                        animationsActivity.L("parallax_zoom_animations", z7);
                        if (z7) {
                            animationsActivity.f19678U.postDelayed(animationsActivity.f19681X, 200L);
                            return;
                        }
                        ExecutorService executorService = animationsActivity.f19680W;
                        if (!executorService.isShutdown()) {
                            Context applicationContext = animationsActivity.getApplicationContext();
                            WallpaperManager wallpaperManager = animationsActivity.f19679V;
                            if (wallpaperManager == null) {
                                wallpaperManager = WallpaperManager.getInstance(applicationContext);
                            }
                            try {
                                executorService.execute(new B3.t(11, applicationContext, wallpaperManager));
                                return;
                            } catch (Throwable th) {
                                th.getMessage();
                                return;
                            }
                        }
                        return;
                }
            }
        });
        SwitchView switchView2 = (SwitchView) findViewById(R.id.open_close_app_animation);
        this.f19677T = switchView2;
        try {
            z6 = this.f19668K.getBoolean("open_close_animation", true);
        } catch (Throwable unused2) {
        }
        switchView2.setChecked(z6);
        final int i11 = 1;
        this.f19677T.setOnSwitchChangeListener(new H3.g(this) { // from class: com.luutinhit.launcherios.activity.a

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ AnimationsActivity f20041l;

            {
                this.f20041l = this;
            }

            @Override // H3.g
            public final void b(boolean z7) {
                AnimationsActivity animationsActivity = this.f20041l;
                switch (i11) {
                    case 0:
                        int i112 = AnimationsActivity.f19667Y;
                        animationsActivity.L("unlock_animation", z7);
                        return;
                    case 1:
                        int i12 = AnimationsActivity.f19667Y;
                        animationsActivity.L("open_close_animation", z7);
                        return;
                    default:
                        int i13 = AnimationsActivity.f19667Y;
                        animationsActivity.L("parallax_zoom_animations", z7);
                        if (z7) {
                            animationsActivity.f19678U.postDelayed(animationsActivity.f19681X, 200L);
                            return;
                        }
                        ExecutorService executorService = animationsActivity.f19680W;
                        if (!executorService.isShutdown()) {
                            Context applicationContext = animationsActivity.getApplicationContext();
                            WallpaperManager wallpaperManager = animationsActivity.f19679V;
                            if (wallpaperManager == null) {
                                wallpaperManager = WallpaperManager.getInstance(applicationContext);
                            }
                            try {
                                executorService.execute(new B3.t(11, applicationContext, wallpaperManager));
                                return;
                            } catch (Throwable th) {
                                th.getMessage();
                                return;
                            }
                        }
                        return;
                }
            }
        });
        SensorManager sensorManager = (SensorManager) getSystemService("sensor");
        if (sensorManager != null) {
            sensor = sensorManager.getDefaultSensor(11);
        } else {
            sensor = null;
        }
        if (sensor == null && !this.f19668K.contains("parallax_zoom_animations")) {
            findViewById(R.id.item_parallax_zoom_animation).setVisibility(8);
            this.f19675R.setVisibility(8);
        }
        SwitchView switchView3 = (SwitchView) findViewById(R.id.parallax_zoom_wallpaper_animations);
        this.f19678U = switchView3;
        final int i12 = 2;
        switchView3.setOnSwitchChangeListener(new H3.g(this) { // from class: com.luutinhit.launcherios.activity.a

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ AnimationsActivity f20041l;

            {
                this.f20041l = this;
            }

            @Override // H3.g
            public final void b(boolean z7) {
                AnimationsActivity animationsActivity = this.f20041l;
                switch (i12) {
                    case 0:
                        int i112 = AnimationsActivity.f19667Y;
                        animationsActivity.L("unlock_animation", z7);
                        return;
                    case 1:
                        int i122 = AnimationsActivity.f19667Y;
                        animationsActivity.L("open_close_animation", z7);
                        return;
                    default:
                        int i13 = AnimationsActivity.f19667Y;
                        animationsActivity.L("parallax_zoom_animations", z7);
                        if (z7) {
                            animationsActivity.f19678U.postDelayed(animationsActivity.f19681X, 200L);
                            return;
                        }
                        ExecutorService executorService = animationsActivity.f19680W;
                        if (!executorService.isShutdown()) {
                            Context applicationContext = animationsActivity.getApplicationContext();
                            WallpaperManager wallpaperManager = animationsActivity.f19679V;
                            if (wallpaperManager == null) {
                                wallpaperManager = WallpaperManager.getInstance(applicationContext);
                            }
                            try {
                                executorService.execute(new B3.t(11, applicationContext, wallpaperManager));
                                return;
                            } catch (Throwable th) {
                                th.getMessage();
                                return;
                            }
                        }
                        return;
                }
            }
        });
        boolean F4 = com.bumptech.glide.d.F(this);
        H(this.f19669L, !F4);
        I(F4);
        if (F4) {
            i6 = R.color.activity_background_dark;
        } else {
            i6 = R.color.activity_background;
        }
        int l2 = android.support.v4.media.session.i.l(this, i6);
        if (F4) {
            i7 = R.color.weather_config_card_dark;
        } else {
            i7 = R.color.weather_config_card_light;
        }
        int l5 = android.support.v4.media.session.i.l(this, i7);
        if (F4) {
            i8 = R.color.weather_config_text_primary_dark;
        } else {
            i8 = R.color.weather_config_text_primary_light;
        }
        int l6 = android.support.v4.media.session.i.l(this, i8);
        if (F4) {
            i9 = R.color.weather_config_divider_dark;
        } else {
            i9 = R.color.weather_config_divider_light;
        }
        int l7 = android.support.v4.media.session.i.l(this, i9);
        this.f19669L.setBackgroundColor(l2);
        this.f19670M.setDarkModeBackgroundColor(l5);
        this.f19671N.setTextColor(l6);
        this.f19672O.setTextColor(l6);
        this.f19673P.setTextColor(l6);
        this.f19674Q.setBackgroundColor(l7);
        this.f19675R.setBackgroundColor(l7);
        this.f19676S.setDarkMode(F4);
        this.f19677T.setDarkMode(F4);
        this.f19678U.setDarkMode(F4);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        ExecutorService executorService = this.f19680W;
        SwitchView switchView = this.f19678U;
        if (switchView != null) {
            switchView.removeCallbacks(this.f19681X);
        }
        try {
            executorService.shutdown();
            if (!executorService.awaitTermination(1L, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException unused) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        boolean z5;
        super.onResume();
        WallpaperManager wallpaperManager = this.f19679V;
        if (wallpaperManager != null && wallpaperManager.getWallpaperInfo() != null && getPackageName().equalsIgnoreCase(this.f19679V.getWallpaperInfo().getPackageName())) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f19678U.setChecked(z5);
        L("parallax_zoom_animations", z5);
    }
}
