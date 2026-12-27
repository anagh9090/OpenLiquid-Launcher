package com.luutinhit.launcherios.activity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.customsettings.SwitchView;

/* loaded from: classes.dex */
public class ConfigDockActivity extends BaseActivity implements H3.g {

    /* renamed from: K, reason: collision with root package name */
    public SharedPreferences f19715K;

    /* renamed from: L, reason: collision with root package name */
    public View f19716L;

    /* renamed from: M, reason: collision with root package name */
    public LinearLayoutRound f19717M;

    /* renamed from: N, reason: collision with root package name */
    public TextView f19718N;

    /* renamed from: O, reason: collision with root package name */
    public SwitchView f19719O;

    @Override // H3.g
    public final void b(boolean z5) {
        try {
            SharedPreferences.Editor edit = this.f19715K.edit();
            edit.putBoolean("marginHotseat", z5);
            edit.apply();
        } catch (Throwable th) {
            th.getMessage();
        }
        f3.D(this);
    }

    public void onClick(View view) {
        this.f19719O.c(!r2.f20204r);
    }

    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i6;
        int i7;
        int i8;
        boolean z5;
        super.onCreate(bundle);
        setContentView(R.layout.activity_config_dock);
        this.f19716L = findViewById(R.id.root_layout);
        this.f19717M = (LinearLayoutRound) findViewById(R.id.card_dock_config);
        this.f19718N = (TextView) findViewById(R.id.tv_padding_bottom_title);
        this.f19719O = (SwitchView) findViewById(R.id.padding_bottom);
        K(R.string.dock_bar);
        boolean F4 = com.bumptech.glide.d.F(this);
        H(this.f19716L, !F4);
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
        this.f19716L.setBackgroundColor(l2);
        this.f19717M.setDarkModeBackgroundColor(l5);
        this.f19718N.setTextColor(l6);
        this.f19719O.setDarkMode(F4);
        SharedPreferences x2 = e5.b.x(this);
        this.f19715K = x2;
        SwitchView switchView = this.f19719O;
        try {
            z5 = x2.getBoolean("marginHotseat", false);
        } catch (Throwable unused) {
            z5 = true;
        }
        switchView.setChecked(z5);
        this.f19719O.setOnSwitchChangeListener(this);
    }
}
