package com.luutinhit.launcherios.activity;

import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcherios.customsettings.SwitchView;

/* loaded from: classes.dex */
public class WeatherConfigActivity extends BaseActivity implements View.OnClickListener {
    public static final /* synthetic */ int f0 = 0;

    /* renamed from: K, reason: collision with root package name */
    public SharedPreferences f20019K;

    /* renamed from: L, reason: collision with root package name */
    public View f20020L;

    /* renamed from: M, reason: collision with root package name */
    public LinearLayoutRound f20021M;

    /* renamed from: N, reason: collision with root package name */
    public LinearLayoutRound f20022N;

    /* renamed from: O, reason: collision with root package name */
    public SwitchView f20023O;

    /* renamed from: P, reason: collision with root package name */
    public TextView f20024P;

    /* renamed from: Q, reason: collision with root package name */
    public TextView f20025Q;

    /* renamed from: R, reason: collision with root package name */
    public TextView f20026R;

    /* renamed from: S, reason: collision with root package name */
    public TextView f20027S;

    /* renamed from: T, reason: collision with root package name */
    public TextView f20028T;

    /* renamed from: U, reason: collision with root package name */
    public TextView f20029U;

    /* renamed from: V, reason: collision with root package name */
    public TextView f20030V;

    /* renamed from: W, reason: collision with root package name */
    public TextView f20031W;

    /* renamed from: X, reason: collision with root package name */
    public AppCompatImageView f20032X;

    /* renamed from: Y, reason: collision with root package name */
    public AppCompatImageView f20033Y;

    /* renamed from: Z, reason: collision with root package name */
    public View f20034Z;

    /* renamed from: a0, reason: collision with root package name */
    public String[] f20035a0;

    /* renamed from: b0, reason: collision with root package name */
    public String[] f20036b0;

    /* renamed from: c0, reason: collision with root package name */
    public String[] f20037c0;

    /* renamed from: d0, reason: collision with root package name */
    public String[] f20038d0;

    /* renamed from: e0, reason: collision with root package name */
    public androidx.appcompat.app.h f20039e0;

    public static String M(String str, String[] strArr, String[] strArr2) {
        int min = Math.min(strArr.length, strArr2.length);
        for (int i6 = 0; i6 < min; i6++) {
            if (TextUtils.equals(strArr2[i6], str)) {
                return strArr[i6];
            }
        }
        if (min > 0) {
            return strArr[0];
        }
        return "";
    }

    public final void L() {
        this.f20023O.setChecked(this.f20019K.getBoolean("preference_weather_widget_liquid_glass", false));
        this.f20029U.setText(M(this.f20019K.getString("preference_unit", "1"), this.f20035a0, this.f20036b0));
        this.f20031W.setText(M(this.f20019K.getString("preference_auto_refresh", "1"), this.f20037c0, this.f20038d0));
    }

    public final void N(int i6, int i7, int i8, String str, TextView textView) {
        int min;
        androidx.appcompat.app.h hVar = this.f20039e0;
        if (hVar != null && hVar.isShowing()) {
            this.f20039e0.dismiss();
        }
        androidx.appcompat.app.h hVar2 = null;
        this.f20039e0 = null;
        String[] stringArray = getResources().getStringArray(i7);
        String[] stringArray2 = getResources().getStringArray(i8);
        String string = this.f20019K.getString(str, "1");
        I3.l lVar = new I3.l(this, textView, str);
        if (!com.bumptech.glide.d.E(this) && (min = Math.min(stringArray.length, stringArray2.length)) != 0) {
            CharSequence[] charSequenceArr = new CharSequence[min];
            int i9 = -1;
            for (int i10 = 0; i10 < min; i10++) {
                charSequenceArr[i10] = stringArray[i10];
                if (i9 < 0 && TextUtils.equals(stringArray2[i10], string)) {
                    i9 = i10;
                }
            }
            hVar2 = com.bumptech.glide.d.d(this, i6, charSequenceArr, i9, new I3.l(lVar, stringArray, stringArray2));
        }
        this.f20039e0 = hVar2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.row_weather_widget_liquid_glass) {
            this.f20023O.c(!r14.f20204r);
        } else if (id == R.id.row_unit) {
            N(R.string.unit, R.array.unit_entry, R.array.unit_value, "preference_unit", this.f20029U);
        } else if (id == R.id.row_auto_refresh) {
            N(R.string.auto_refresh, R.array.auto_refresh_entry, R.array.auto_refresh_value, "preference_auto_refresh", this.f20031W);
        }
    }

    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        super.onCreate(bundle);
        setContentView(R.layout.activity_weather_config);
        this.f20019K = e5.b.x(this);
        this.f20020L = findViewById(R.id.root_layout);
        this.f20021M = (LinearLayoutRound) findViewById(R.id.card_widget_appearance);
        this.f20022N = (LinearLayoutRound) findViewById(R.id.card_weather_general);
        this.f20023O = (SwitchView) findViewById(R.id.switch_weather_widget_liquid_glass);
        this.f20024P = (TextView) findViewById(R.id.tv_section_widget);
        this.f20025Q = (TextView) findViewById(R.id.tv_section_general);
        this.f20026R = (TextView) findViewById(R.id.tv_liquid_glass_title);
        this.f20027S = (TextView) findViewById(R.id.tv_liquid_glass_desc);
        this.f20028T = (TextView) findViewById(R.id.tv_unit_title);
        this.f20029U = (TextView) findViewById(R.id.tv_unit_value);
        this.f20030V = (TextView) findViewById(R.id.tv_auto_refresh_title);
        this.f20031W = (TextView) findViewById(R.id.tv_auto_refresh_value);
        this.f20032X = (AppCompatImageView) findViewById(R.id.iv_unit_arrow);
        this.f20033Y = (AppCompatImageView) findViewById(R.id.iv_auto_refresh_arrow);
        this.f20034Z = findViewById(R.id.divider_general);
        this.f20035a0 = getResources().getStringArray(R.array.unit_entry);
        this.f20036b0 = getResources().getStringArray(R.array.unit_value);
        this.f20037c0 = getResources().getStringArray(R.array.auto_refresh_entry);
        this.f20038d0 = getResources().getStringArray(R.array.auto_refresh_value);
        K(R.string.weather);
        boolean F4 = com.bumptech.glide.d.F(this);
        H(this.f20020L, !F4);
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
            i9 = R.color.weather_config_text_secondary_dark;
        } else {
            i9 = R.color.weather_config_text_secondary_light;
        }
        int l7 = android.support.v4.media.session.i.l(this, i9);
        if (F4) {
            i10 = R.color.weather_config_section_text_dark;
        } else {
            i10 = R.color.weather_config_section_text_light;
        }
        int l8 = android.support.v4.media.session.i.l(this, i10);
        if (F4) {
            i11 = R.color.weather_config_divider_dark;
        } else {
            i11 = R.color.weather_config_divider_light;
        }
        int l9 = android.support.v4.media.session.i.l(this, i11);
        this.f20020L.setBackgroundColor(l2);
        this.f20021M.setDarkModeBackgroundColor(l5);
        this.f20022N.setDarkModeBackgroundColor(l5);
        this.f20024P.setTextColor(l8);
        this.f20025Q.setTextColor(l8);
        this.f20027S.setTextColor(l8);
        this.f20026R.setTextColor(l6);
        this.f20028T.setTextColor(l6);
        this.f20030V.setTextColor(l6);
        this.f20029U.setTextColor(l7);
        this.f20031W.setTextColor(l7);
        ColorStateList valueOf = ColorStateList.valueOf(l7);
        android.support.v4.media.session.i.H(this.f20032X, valueOf);
        android.support.v4.media.session.i.H(this.f20033Y, valueOf);
        this.f20034Z.setBackgroundColor(l9);
        L();
        findViewById(R.id.row_weather_widget_liquid_glass).setOnClickListener(this);
        findViewById(R.id.row_unit).setOnClickListener(this);
        findViewById(R.id.row_auto_refresh).setOnClickListener(this);
        this.f20023O.setOnSwitchChangeListener(new C1683f(this));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        androidx.appcompat.app.h hVar = this.f20039e0;
        if (hVar != null && hVar.isShowing()) {
            this.f20039e0.dismiss();
        }
        this.f20039e0 = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.f20019K != null && this.f20023O != null) {
            L();
        }
    }
}
