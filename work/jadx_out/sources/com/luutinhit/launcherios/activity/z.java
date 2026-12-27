package com.luutinhit.launcherios.activity;

import android.os.SystemClock;
import android.widget.SeekBar;
import com.luutinhit.launcherios.customsettings.SwitchView;
import l3.C1893f;

/* loaded from: classes.dex */
public final class z implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20098k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ LiquidGlassConfigActivity f20099l;

    public /* synthetic */ z(LiquidGlassConfigActivity liquidGlassConfigActivity, int i6) {
        this.f20098k = i6;
        this.f20099l = liquidGlassConfigActivity;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
        switch (this.f20098k) {
            case 0:
                LiquidGlassConfigActivity liquidGlassConfigActivity = this.f20099l;
                liquidGlassConfigActivity.f19851c0.setText(i6 + "%");
                if (z5 && liquidGlassConfigActivity.f19806A0.f20204r) {
                    liquidGlassConfigActivity.T(i6);
                    return;
                }
                return;
            case 1:
                LiquidGlassConfigActivity liquidGlassConfigActivity2 = this.f20099l;
                liquidGlassConfigActivity2.f19855e0.setText(i6 + "%");
                if (z5) {
                    liquidGlassConfigActivity2.W(i6, liquidGlassConfigActivity2.f19809D0.getProgress());
                    liquidGlassConfigActivity2.M();
                    return;
                }
                return;
            case 2:
                LiquidGlassConfigActivity liquidGlassConfigActivity3 = this.f20099l;
                liquidGlassConfigActivity3.f19858g0.setText(i6 + "%");
                if (z5) {
                    liquidGlassConfigActivity3.W(liquidGlassConfigActivity3.f19808C0.getProgress(), i6);
                    liquidGlassConfigActivity3.M();
                    return;
                }
                return;
            case 3:
                LiquidGlassConfigActivity liquidGlassConfigActivity4 = this.f20099l;
                liquidGlassConfigActivity4.f19868m0.setText(i6 + "°");
                if (z5) {
                    liquidGlassConfigActivity4.f19819L0 = true;
                    liquidGlassConfigActivity4.f19821M0 = true;
                    if (liquidGlassConfigActivity4.f19814I0) {
                        SwitchView switchView = liquidGlassConfigActivity4.f19864k0;
                        if (switchView.f20204r) {
                            switchView.setChecked(false);
                            liquidGlassConfigActivity4.f19810E0.setAlpha(1.0f);
                            liquidGlassConfigActivity4.S(false);
                            liquidGlassConfigActivity4.R();
                        }
                    }
                    liquidGlassConfigActivity4.M();
                    return;
                }
                return;
            default:
                LiquidGlassConfigActivity liquidGlassConfigActivity5 = this.f20099l;
                liquidGlassConfigActivity5.f19873p0.setText(i6 + "%");
                if (z5) {
                    liquidGlassConfigActivity5.M();
                    return;
                }
                return;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        int i6 = this.f20098k;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        switch (this.f20098k) {
            case 0:
                int progress = seekBar.getProgress();
                LiquidGlassConfigActivity liquidGlassConfigActivity = this.f20099l;
                liquidGlassConfigActivity.f19819L0 = true;
                liquidGlassConfigActivity.f19813H0.edit().putInt("preference_liquid_glass_progress", progress).apply();
                return;
            case 1:
                int progress2 = seekBar.getProgress();
                LiquidGlassConfigActivity liquidGlassConfigActivity2 = this.f20099l;
                liquidGlassConfigActivity2.f19819L0 = true;
                liquidGlassConfigActivity2.f19813H0.edit().putInt("preference_glass_refraction_height", progress2).apply();
                return;
            case 2:
                int progress3 = seekBar.getProgress();
                LiquidGlassConfigActivity liquidGlassConfigActivity3 = this.f20099l;
                liquidGlassConfigActivity3.f19819L0 = true;
                liquidGlassConfigActivity3.f19813H0.edit().putInt("preference_glass_refraction", progress3).apply();
                return;
            case 3:
                int progress4 = seekBar.getProgress();
                LiquidGlassConfigActivity liquidGlassConfigActivity4 = this.f20099l;
                liquidGlassConfigActivity4.f19819L0 = true;
                liquidGlassConfigActivity4.f19821M0 = true;
                C1893f.f22309A = SystemClock.uptimeMillis();
                liquidGlassConfigActivity4.f19813H0.edit().putInt("preference_glass_highlight_angle", progress4).putBoolean("preference_glass_highlight_auto_sensor", false).apply();
                return;
            default:
                int i6 = LiquidGlassConfigActivity.f19805r1;
                this.f20099l.O();
                return;
        }
    }

    private final void a(SeekBar seekBar) {
    }

    private final void b(SeekBar seekBar) {
    }

    private final void c(SeekBar seekBar) {
    }

    private final void d(SeekBar seekBar) {
    }

    private final void e(SeekBar seekBar) {
    }
}
