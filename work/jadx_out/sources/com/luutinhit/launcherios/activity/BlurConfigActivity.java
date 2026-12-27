package com.luutinhit.launcherios.activity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcherios.customsettings.SwitchView;
import w3.j0;

/* loaded from: classes.dex */
public class BlurConfigActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: K, reason: collision with root package name */
    public SharedPreferences f19695K;

    /* renamed from: L, reason: collision with root package name */
    public View f19696L;

    /* renamed from: M, reason: collision with root package name */
    public LinearLayoutRound f19697M;

    /* renamed from: N, reason: collision with root package name */
    public TextView f19698N;

    /* renamed from: O, reason: collision with root package name */
    public TextView f19699O;

    /* renamed from: P, reason: collision with root package name */
    public TextView f19700P;

    /* renamed from: Q, reason: collision with root package name */
    public TextView f19701Q;

    /* renamed from: R, reason: collision with root package name */
    public SwitchView f19702R;

    /* renamed from: S, reason: collision with root package name */
    public SwitchView f19703S;

    /* renamed from: T, reason: collision with root package name */
    public SwitchView f19704T;

    /* renamed from: U, reason: collision with root package name */
    public SwitchView f19705U;

    /* renamed from: V, reason: collision with root package name */
    public View f19706V;

    /* renamed from: W, reason: collision with root package name */
    public View f19707W;

    /* renamed from: X, reason: collision with root package name */
    public View f19708X;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.row_blur_dock) {
            this.f19702R.c(!r2.f20204r);
            return;
        }
        if (id == R.id.row_blur_folder) {
            this.f19703S.c(!r2.f20204r);
        } else if (id == R.id.row_blur_widget) {
            this.f19704T.c(!r2.f20204r);
        } else if (id == R.id.row_blur_search) {
            this.f19705U.c(!r2.f20204r);
        }
    }

    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i6;
        int i7;
        int i8;
        int i9;
        super.onCreate(bundle);
        setContentView(R.layout.activity_blur_config);
        this.f19695K = e5.b.x(this);
        this.f19696L = findViewById(R.id.root_layout);
        this.f19697M = (LinearLayoutRound) findViewById(R.id.card_blur_config);
        this.f19698N = (TextView) findViewById(R.id.tv_blur_dock_title);
        this.f19699O = (TextView) findViewById(R.id.tv_blur_folder_title);
        this.f19700P = (TextView) findViewById(R.id.tv_blur_widget_title);
        this.f19701Q = (TextView) findViewById(R.id.tv_blur_search_title);
        this.f19702R = (SwitchView) findViewById(R.id.switch_blur_dock);
        this.f19703S = (SwitchView) findViewById(R.id.switch_blur_folder);
        this.f19704T = (SwitchView) findViewById(R.id.switch_blur_widget);
        this.f19705U = (SwitchView) findViewById(R.id.switch_blur_search);
        this.f19706V = findViewById(R.id.divider_blur_1);
        this.f19707W = findViewById(R.id.divider_blur_2);
        this.f19708X = findViewById(R.id.divider_blur_3);
        K(R.string.blur_effect);
        boolean F4 = com.bumptech.glide.d.F(this);
        H(this.f19696L, !F4);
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
        this.f19696L.setBackgroundColor(l2);
        this.f19697M.setDarkModeBackgroundColor(l5);
        this.f19698N.setTextColor(l6);
        this.f19699O.setTextColor(l6);
        this.f19700P.setTextColor(l6);
        this.f19701Q.setTextColor(l6);
        this.f19706V.setBackgroundColor(l7);
        this.f19707W.setBackgroundColor(l7);
        this.f19708X.setBackgroundColor(l7);
        this.f19702R.setDarkMode(F4);
        this.f19703S.setDarkMode(F4);
        this.f19704T.setDarkMode(F4);
        this.f19705U.setDarkMode(F4);
        this.f19702R.setChecked(this.f19695K.getBoolean("preference_blur_dock", true));
        this.f19703S.setChecked(this.f19695K.getBoolean("preference_blur_folder", true));
        this.f19704T.setChecked(this.f19695K.getBoolean("preference_blur_widget", true));
        this.f19705U.setChecked(this.f19695K.getBoolean("preference_blur_search", true));
        findViewById(R.id.row_blur_dock).setOnClickListener(this);
        findViewById(R.id.row_blur_folder).setOnClickListener(this);
        findViewById(R.id.row_blur_widget).setOnClickListener(this);
        findViewById(R.id.row_blur_search).setOnClickListener(this);
        final int i10 = 0;
        this.f19702R.setOnSwitchChangeListener(new H3.g(this) { // from class: com.luutinhit.launcherios.activity.h

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ BlurConfigActivity f20056l;

            {
                this.f20056l = this;
            }

            @Override // H3.g
            public final void b(boolean z5) {
                switch (i10) {
                    case 0:
                        BlurConfigActivity blurConfigActivity = this.f20056l;
                        blurConfigActivity.f19695K.edit().putBoolean("preference_blur_dock", z5).apply();
                        j0.b(blurConfigActivity.getApplicationContext(), "preference_blur_dock", z5, false);
                        return;
                    case 1:
                        BlurConfigActivity blurConfigActivity2 = this.f20056l;
                        blurConfigActivity2.f19695K.edit().putBoolean("preference_blur_folder", z5).apply();
                        j0.b(blurConfigActivity2.getApplicationContext(), "preference_blur_folder", z5, false);
                        return;
                    case 2:
                        BlurConfigActivity blurConfigActivity3 = this.f20056l;
                        blurConfigActivity3.f19695K.edit().putBoolean("preference_blur_widget", z5).apply();
                        j0.b(blurConfigActivity3.getApplicationContext(), "preference_blur_widget", z5, false);
                        return;
                    default:
                        BlurConfigActivity blurConfigActivity4 = this.f20056l;
                        blurConfigActivity4.f19695K.edit().putBoolean("preference_blur_search", z5).apply();
                        j0.b(blurConfigActivity4.getApplicationContext(), "preference_blur_search", z5, false);
                        return;
                }
            }
        });
        final int i11 = 1;
        this.f19703S.setOnSwitchChangeListener(new H3.g(this) { // from class: com.luutinhit.launcherios.activity.h

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ BlurConfigActivity f20056l;

            {
                this.f20056l = this;
            }

            @Override // H3.g
            public final void b(boolean z5) {
                switch (i11) {
                    case 0:
                        BlurConfigActivity blurConfigActivity = this.f20056l;
                        blurConfigActivity.f19695K.edit().putBoolean("preference_blur_dock", z5).apply();
                        j0.b(blurConfigActivity.getApplicationContext(), "preference_blur_dock", z5, false);
                        return;
                    case 1:
                        BlurConfigActivity blurConfigActivity2 = this.f20056l;
                        blurConfigActivity2.f19695K.edit().putBoolean("preference_blur_folder", z5).apply();
                        j0.b(blurConfigActivity2.getApplicationContext(), "preference_blur_folder", z5, false);
                        return;
                    case 2:
                        BlurConfigActivity blurConfigActivity3 = this.f20056l;
                        blurConfigActivity3.f19695K.edit().putBoolean("preference_blur_widget", z5).apply();
                        j0.b(blurConfigActivity3.getApplicationContext(), "preference_blur_widget", z5, false);
                        return;
                    default:
                        BlurConfigActivity blurConfigActivity4 = this.f20056l;
                        blurConfigActivity4.f19695K.edit().putBoolean("preference_blur_search", z5).apply();
                        j0.b(blurConfigActivity4.getApplicationContext(), "preference_blur_search", z5, false);
                        return;
                }
            }
        });
        final int i12 = 2;
        this.f19704T.setOnSwitchChangeListener(new H3.g(this) { // from class: com.luutinhit.launcherios.activity.h

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ BlurConfigActivity f20056l;

            {
                this.f20056l = this;
            }

            @Override // H3.g
            public final void b(boolean z5) {
                switch (i12) {
                    case 0:
                        BlurConfigActivity blurConfigActivity = this.f20056l;
                        blurConfigActivity.f19695K.edit().putBoolean("preference_blur_dock", z5).apply();
                        j0.b(blurConfigActivity.getApplicationContext(), "preference_blur_dock", z5, false);
                        return;
                    case 1:
                        BlurConfigActivity blurConfigActivity2 = this.f20056l;
                        blurConfigActivity2.f19695K.edit().putBoolean("preference_blur_folder", z5).apply();
                        j0.b(blurConfigActivity2.getApplicationContext(), "preference_blur_folder", z5, false);
                        return;
                    case 2:
                        BlurConfigActivity blurConfigActivity3 = this.f20056l;
                        blurConfigActivity3.f19695K.edit().putBoolean("preference_blur_widget", z5).apply();
                        j0.b(blurConfigActivity3.getApplicationContext(), "preference_blur_widget", z5, false);
                        return;
                    default:
                        BlurConfigActivity blurConfigActivity4 = this.f20056l;
                        blurConfigActivity4.f19695K.edit().putBoolean("preference_blur_search", z5).apply();
                        j0.b(blurConfigActivity4.getApplicationContext(), "preference_blur_search", z5, false);
                        return;
                }
            }
        });
        final int i13 = 3;
        this.f19705U.setOnSwitchChangeListener(new H3.g(this) { // from class: com.luutinhit.launcherios.activity.h

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ BlurConfigActivity f20056l;

            {
                this.f20056l = this;
            }

            @Override // H3.g
            public final void b(boolean z5) {
                switch (i13) {
                    case 0:
                        BlurConfigActivity blurConfigActivity = this.f20056l;
                        blurConfigActivity.f19695K.edit().putBoolean("preference_blur_dock", z5).apply();
                        j0.b(blurConfigActivity.getApplicationContext(), "preference_blur_dock", z5, false);
                        return;
                    case 1:
                        BlurConfigActivity blurConfigActivity2 = this.f20056l;
                        blurConfigActivity2.f19695K.edit().putBoolean("preference_blur_folder", z5).apply();
                        j0.b(blurConfigActivity2.getApplicationContext(), "preference_blur_folder", z5, false);
                        return;
                    case 2:
                        BlurConfigActivity blurConfigActivity3 = this.f20056l;
                        blurConfigActivity3.f19695K.edit().putBoolean("preference_blur_widget", z5).apply();
                        j0.b(blurConfigActivity3.getApplicationContext(), "preference_blur_widget", z5, false);
                        return;
                    default:
                        BlurConfigActivity blurConfigActivity4 = this.f20056l;
                        blurConfigActivity4.f19695K.edit().putBoolean("preference_blur_search", z5).apply();
                        j0.b(blurConfigActivity4.getApplicationContext(), "preference_blur_search", z5, false);
                        return;
                }
            }
        });
    }
}
