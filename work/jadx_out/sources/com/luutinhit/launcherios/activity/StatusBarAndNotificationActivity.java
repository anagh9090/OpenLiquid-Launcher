package com.luutinhit.launcherios.activity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SmoothButton;

/* loaded from: classes.dex */
public class StatusBarAndNotificationActivity extends BaseActivity implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: K, reason: collision with root package name */
    public View f19924K;

    /* renamed from: L, reason: collision with root package name */
    public LinearLayoutRound f19925L;

    /* renamed from: M, reason: collision with root package name */
    public LinearLayoutRound f19926M;

    /* renamed from: N, reason: collision with root package name */
    public AppCompatImageView f19927N;

    /* renamed from: O, reason: collision with root package name */
    public AppCompatImageView f19928O;

    /* renamed from: P, reason: collision with root package name */
    public AppCompatCheckBox f19929P;

    /* renamed from: Q, reason: collision with root package name */
    public AppCompatCheckBox f19930Q;

    /* renamed from: R, reason: collision with root package name */
    public SmoothButton f19931R;

    /* renamed from: S, reason: collision with root package name */
    public SharedPreferences f19932S;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
        int i6;
        AppCompatImageView appCompatImageView = this.f19927N;
        int i7 = 4;
        if (z5) {
            i6 = 0;
        } else {
            i6 = 4;
        }
        appCompatImageView.setVisibility(i6);
        AppCompatImageView appCompatImageView2 = this.f19928O;
        if (!z5) {
            i7 = 0;
        }
        appCompatImageView2.setVisibility(i7);
    }

    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i6;
        int i7;
        super.onCreate(bundle);
        setContentView(R.layout.activity_status_bar_and_notification);
        K(R.string.hide_navigation_bar_on_home_screen);
        this.f19932S = e5.b.x(this);
        this.f19924K = findViewById(R.id.root_layout);
        this.f19925L = (LinearLayoutRound) findViewById(R.id.card_preview);
        this.f19926M = (LinearLayoutRound) findViewById(R.id.card_options);
        this.f19927N = (AppCompatImageView) findViewById(R.id.hide_navigation_image);
        this.f19928O = (AppCompatImageView) findViewById(R.id.show_navigation_image);
        this.f19929P = (AppCompatCheckBox) findViewById(R.id.hide_navigation_checkbox);
        this.f19930Q = (AppCompatCheckBox) findViewById(R.id.use_ios_status_bar_checkbox);
        this.f19931R = (SmoothButton) findViewById(R.id.confirm_button);
        boolean F4 = com.bumptech.glide.d.F(this);
        H(this.f19924K, !F4);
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
        this.f19924K.setBackgroundColor(l2);
        this.f19925L.setDarkModeBackgroundColor(l5);
        this.f19926M.setDarkModeBackgroundColor(l5);
        com.bumptech.glide.d.Y(this.f19929P, F4);
        com.bumptech.glide.d.Y(this.f19930Q, F4);
        com.bumptech.glide.d.d0(this.f19931R, F4);
        this.f19931R.setOnClickListener(new ViewOnClickListenerC1682e(this, 2));
        this.f19929P.setOnCheckedChangeListener(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        int i6;
        super.onStart();
        com.bumptech.glide.l r5 = com.bumptech.glide.c.c(this).d(this).r(Integer.valueOf(R.drawable.hide_navigation));
        Z0.k kVar = Z0.k.f4258b;
        ((com.bumptech.glide.l) r5.i(kVar)).S(this.f19927N);
        ((com.bumptech.glide.l) com.bumptech.glide.c.c(this).d(this).r(Integer.valueOf(R.drawable.show_navigation)).i(kVar)).S(this.f19928O);
        boolean z5 = true;
        try {
            z5 = this.f19932S.getBoolean("hide_navigation", true);
        } catch (Throwable unused) {
        }
        this.f19929P.setChecked(z5);
        AppCompatImageView appCompatImageView = this.f19927N;
        int i7 = 4;
        if (z5) {
            i6 = 0;
        } else {
            i6 = 4;
        }
        appCompatImageView.setVisibility(i6);
        AppCompatImageView appCompatImageView2 = this.f19928O;
        if (!z5) {
            i7 = 0;
        }
        appCompatImageView2.setVisibility(i7);
    }
}
