package com.luutinhit.launcherios.activity;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.widget.NestedScrollView;
import com.luutinhit.launcher6.core.LiquidGlassView;

/* loaded from: classes.dex */
public final /* synthetic */ class v implements w3.B, R.h, H3.g, I3.e {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20091k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ LiquidGlassConfigActivity f20092l;

    public /* synthetic */ v(LiquidGlassConfigActivity liquidGlassConfigActivity, int i6) {
        this.f20091k = i6;
        this.f20092l = liquidGlassConfigActivity;
    }

    @Override // w3.B
    public void a(float f6) {
        LiquidGlassConfigActivity liquidGlassConfigActivity = this.f20092l;
        if (!liquidGlassConfigActivity.f19857f1) {
            int round = Math.round(f6) % 360;
            if (round < 0) {
                round += 360;
            }
            liquidGlassConfigActivity.f19810E0.setProgress(round);
            liquidGlassConfigActivity.f19868m0.setText(round + "°");
            LiquidGlassView liquidGlassView = liquidGlassConfigActivity.f19883x0;
            if (liquidGlassView != null && liquidGlassView.B()) {
                liquidGlassConfigActivity.f19883x0.setHighlightAngle(round);
            }
        }
    }

    @Override // H3.g
    public void b(boolean z5) {
        float f6;
        switch (this.f20091k) {
            case 2:
                LiquidGlassConfigActivity liquidGlassConfigActivity = this.f20092l;
                liquidGlassConfigActivity.f19819L0 = true;
                liquidGlassConfigActivity.U(z5);
                SharedPreferences.Editor putBoolean = liquidGlassConfigActivity.f19813H0.edit().putBoolean("preference_liquid_glass", z5);
                if (z5) {
                    putBoolean.putInt("preference_glass_style", 0);
                } else {
                    com.luutinhit.launcher6.leftpage.widgets.r.j(false);
                    putBoolean.putBoolean("preference_weather_widget_liquid_glass", false);
                    putBoolean.putInt("preference_glass_style", 1);
                    if (liquidGlassConfigActivity.f19813H0.getInt("color_icon_style", 1) == 3) {
                        putBoolean.putInt("color_icon_style", 1);
                    }
                }
                putBoolean.apply();
                liquidGlassConfigActivity.R();
                return;
            case 3:
                LiquidGlassConfigActivity liquidGlassConfigActivity2 = this.f20092l;
                liquidGlassConfigActivity2.f19819L0 = true;
                liquidGlassConfigActivity2.V(z5);
                liquidGlassConfigActivity2.f19813H0.edit().putBoolean("preference_realtime_liquid_glass", z5).apply();
                return;
            default:
                LiquidGlassConfigActivity liquidGlassConfigActivity3 = this.f20092l;
                if (liquidGlassConfigActivity3.f19814I0) {
                    liquidGlassConfigActivity3.f19819L0 = true;
                    AppCompatSeekBar appCompatSeekBar = liquidGlassConfigActivity3.f19810E0;
                    if (z5) {
                        f6 = 0.55f;
                    } else {
                        f6 = 1.0f;
                    }
                    appCompatSeekBar.setAlpha(f6);
                    liquidGlassConfigActivity3.S(z5);
                    liquidGlassConfigActivity3.f19813H0.edit().putBoolean("preference_glass_highlight_auto_sensor", z5).apply();
                    liquidGlassConfigActivity3.R();
                    return;
                }
                return;
        }
    }

    @Override // R.h
    public void c(NestedScrollView nestedScrollView, int i6, int i7, int i8) {
        Bitmap bitmap;
        LiquidGlassConfigActivity liquidGlassConfigActivity = this.f20092l;
        if (!liquidGlassConfigActivity.f19857f1 && liquidGlassConfigActivity.f19806A0.f20204r && (bitmap = liquidGlassConfigActivity.f19848a1) != null && !bitmap.isRecycled() && liquidGlassConfigActivity.f19838V0 > 0 && liquidGlassConfigActivity.f19840W0 > 0) {
            liquidGlassConfigActivity.f19884y0.getLocationOnScreen(liquidGlassConfigActivity.f19833S0);
            LiquidGlassView liquidGlassView = liquidGlassConfigActivity.f19883x0;
            int[] iArr = liquidGlassConfigActivity.f19833S0;
            liquidGlassView.R(bitmap, iArr[0] - i6, iArr[1] - i7, false, liquidGlassConfigActivity.f19838V0, liquidGlassConfigActivity.f19840W0);
        }
    }

    @Override // I3.e
    public void d(int i6, int i7, int i8) {
        LiquidGlassConfigActivity liquidGlassConfigActivity = this.f20092l;
        if (!liquidGlassConfigActivity.f19817K0 && liquidGlassConfigActivity.f19806A0.f20204r) {
            liquidGlassConfigActivity.f19825O0 = (-16777216) | i8;
            if (liquidGlassConfigActivity.f19811F0.getProgress() == 0) {
                liquidGlassConfigActivity.f19811F0.setProgress(20);
                liquidGlassConfigActivity.f19873p0.setText("20%");
            }
            liquidGlassConfigActivity.M();
            liquidGlassConfigActivity.O();
        }
    }
}
