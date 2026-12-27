package com.luutinhit.launcherios.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.customsettings.SwitchView;
import w3.j0;

/* loaded from: classes.dex */
public class UtilitiesActivity extends BaseActivity implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: u0, reason: collision with root package name */
    public static final /* synthetic */ int f19935u0 = 0;

    /* renamed from: K, reason: collision with root package name */
    public SharedPreferences f19936K;

    /* renamed from: L, reason: collision with root package name */
    public View f19937L;

    /* renamed from: M, reason: collision with root package name */
    public LinearLayoutRound f19938M;

    /* renamed from: N, reason: collision with root package name */
    public LinearLayoutRound f19939N;

    /* renamed from: O, reason: collision with root package name */
    public LinearLayoutRound f19940O;

    /* renamed from: P, reason: collision with root package name */
    public LinearLayoutRound f19941P;

    /* renamed from: Q, reason: collision with root package name */
    public LinearLayoutRound f19942Q;

    /* renamed from: R, reason: collision with root package name */
    public SwitchView f19943R;

    /* renamed from: S, reason: collision with root package name */
    public SwitchView f19944S;

    /* renamed from: T, reason: collision with root package name */
    public SwitchView f19945T;

    /* renamed from: U, reason: collision with root package name */
    public SwitchView f19946U;

    /* renamed from: V, reason: collision with root package name */
    public View f19947V;

    /* renamed from: W, reason: collision with root package name */
    public View f19948W;

    /* renamed from: X, reason: collision with root package name */
    public View f19949X;

    /* renamed from: Y, reason: collision with root package name */
    public View f19950Y;

    /* renamed from: Z, reason: collision with root package name */
    public View f19951Z;

    /* renamed from: a0, reason: collision with root package name */
    public TextView f19952a0;

    /* renamed from: b0, reason: collision with root package name */
    public TextView f19953b0;

    /* renamed from: c0, reason: collision with root package name */
    public TextView f19954c0;

    /* renamed from: d0, reason: collision with root package name */
    public TextView f19955d0;

    /* renamed from: e0, reason: collision with root package name */
    public TextView f19956e0;
    public TextView f0;

    /* renamed from: g0, reason: collision with root package name */
    public TextView f19957g0;

    /* renamed from: h0, reason: collision with root package name */
    public TextView f19958h0;

    /* renamed from: i0, reason: collision with root package name */
    public TextView f19959i0;

    /* renamed from: j0, reason: collision with root package name */
    public AppCompatImageView f19960j0;

    /* renamed from: k0, reason: collision with root package name */
    public AppCompatSeekBar f19961k0;

    /* renamed from: l0, reason: collision with root package name */
    public AppCompatImageView f19962l0;

    /* renamed from: m0, reason: collision with root package name */
    public float f19963m0;

    /* renamed from: n0, reason: collision with root package name */
    public float f19964n0;

    /* renamed from: o0, reason: collision with root package name */
    public float f19965o0;

    /* renamed from: p0, reason: collision with root package name */
    public float f19966p0;

    /* renamed from: q0, reason: collision with root package name */
    public int f19967q0;

    /* renamed from: r0, reason: collision with root package name */
    public int f19968r0;

    /* renamed from: s0, reason: collision with root package name */
    public AppCompatImageView f19969s0;

    /* renamed from: t0, reason: collision with root package name */
    public AppCompatImageView f19970t0;

    public final void L(boolean z5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        H(this.f19937L, !z5);
        I(z5);
        if (z5) {
            i6 = R.color.activity_background_dark;
        } else {
            i6 = R.color.activity_background;
        }
        int l2 = android.support.v4.media.session.i.l(this, i6);
        if (z5) {
            i7 = R.color.weather_config_card_dark;
        } else {
            i7 = R.color.weather_config_card_light;
        }
        int l5 = android.support.v4.media.session.i.l(this, i7);
        if (z5) {
            i8 = R.color.weather_config_text_primary_dark;
        } else {
            i8 = R.color.weather_config_text_primary_light;
        }
        int l6 = android.support.v4.media.session.i.l(this, i8);
        if (z5) {
            i9 = R.color.weather_config_text_secondary_dark;
        } else {
            i9 = R.color.weather_config_text_secondary_light;
        }
        int l7 = android.support.v4.media.session.i.l(this, i9);
        if (z5) {
            i10 = R.color.weather_config_section_text_dark;
        } else {
            i10 = R.color.weather_config_section_text_light;
        }
        int l8 = android.support.v4.media.session.i.l(this, i10);
        if (z5) {
            i11 = R.color.weather_config_divider_dark;
        } else {
            i11 = R.color.weather_config_divider_light;
        }
        int l9 = android.support.v4.media.session.i.l(this, i11);
        this.f19937L.setBackgroundColor(l2);
        this.f19938M.setDarkModeBackgroundColor(l5);
        this.f19939N.setDarkModeBackgroundColor(l5);
        this.f19940O.setDarkModeBackgroundColor(l5);
        this.f19952a0.setTextColor(l6);
        this.f19953b0.setTextColor(l6);
        this.f19954c0.setTextColor(l6);
        this.f19955d0.setTextColor(l6);
        this.f19956e0.setTextColor(l6);
        this.f0.setTextColor(l8);
        this.f19957g0.setTextColor(l8);
        this.f19948W.setBackgroundColor(l9);
        this.f19949X.setBackgroundColor(l9);
        this.f19950Y.setBackgroundColor(l9);
        this.f19951Z.setBackgroundColor(l9);
        android.support.v4.media.session.i.H(this.f19960j0, ColorStateList.valueOf(l7));
        this.f19943R.setDarkMode(z5);
        this.f19946U.setDarkMode(z5);
        this.f19944S.setDarkMode(z5);
        this.f19945T.setDarkMode(z5);
        com.bumptech.glide.d.e0(this.f19961k0, z5);
        N(this.f19967q0, z5);
    }

    public final void M(String str, boolean z5) {
        try {
            SharedPreferences.Editor edit = this.f19936K.edit();
            edit.putBoolean(str, z5);
            edit.apply();
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void N(int i6, boolean z5) {
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z6;
        int i11;
        int i12;
        int i13;
        int i14;
        if (z5) {
            i7 = R.color.smooth_dialog_choice_selected_bg_dark;
        } else {
            i7 = R.color.smooth_dialog_choice_selected_bg_light;
        }
        int l2 = android.support.v4.media.session.i.l(this, i7);
        if (z5) {
            i8 = R.color.smooth_dialog_input_bg_dark;
        } else {
            i8 = R.color.smooth_dialog_input_bg_light;
        }
        int l5 = android.support.v4.media.session.i.l(this, i8);
        if (z5) {
            i9 = R.color.smooth_dialog_accent_dark;
        } else {
            i9 = R.color.smooth_dialog_accent_light;
        }
        int l6 = android.support.v4.media.session.i.l(this, i9);
        if (z5) {
            i10 = R.color.weather_config_text_secondary_dark;
        } else {
            i10 = R.color.weather_config_text_secondary_light;
        }
        int l7 = android.support.v4.media.session.i.l(this, i10);
        boolean z7 = false;
        if (i6 == 5) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (i6 == 6) {
            z7 = true;
        }
        LinearLayoutRound linearLayoutRound = this.f19941P;
        if (z6) {
            i11 = l2;
        } else {
            i11 = l5;
        }
        linearLayoutRound.setDarkModeBackgroundColor(i11);
        AppCompatImageView appCompatImageView = this.f19969s0;
        if (z6) {
            i12 = l6;
        } else {
            i12 = l7;
        }
        appCompatImageView.setColorFilter(i12);
        TextView textView = this.f19958h0;
        if (z6) {
            i13 = l6;
        } else {
            i13 = l7;
        }
        textView.setTextColor(i13);
        LinearLayoutRound linearLayoutRound2 = this.f19942Q;
        if (!z7) {
            l2 = l5;
        }
        linearLayoutRound2.setDarkModeBackgroundColor(l2);
        AppCompatImageView appCompatImageView2 = this.f19970t0;
        if (z7) {
            i14 = l6;
        } else {
            i14 = l7;
        }
        appCompatImageView2.setColorFilter(i14);
        TextView textView2 = this.f19959i0;
        if (!z7) {
            l6 = l7;
        }
        textView2.setTextColor(l6);
    }

    public final void O(float f6) {
        AppCompatImageView appCompatImageView = this.f19962l0;
        if (appCompatImageView != null) {
            ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
            int i6 = (int) ((this.f19963m0 / 4.0f) * f6);
            layoutParams.height = i6;
            layoutParams.width = i6;
            this.f19962l0.setLayoutParams(layoutParams);
            this.f19962l0.invalidate();
        }
    }

    public void onClick(View view) {
        if (view != null) {
            int id = view.getId();
            if (id != R.id.item_dark_mode && id != R.id.dark_mode) {
                if (id != R.id.item_padding_bottom && id != R.id.padding_bottom) {
                    if (id == R.id.item_auto_rearrange) {
                        this.f19945T.c(!r5.f20204r);
                        return;
                    }
                    if (id == R.id.item_iphone_8_style) {
                        this.f19946U.c(!r5.f20204r);
                        return;
                    }
                    if (id != R.id.card_grid_5x4 && id != R.id.layout_5x4) {
                        if (id != R.id.card_grid_6x4 && id != R.id.layout_6x4) {
                            if (id == R.id.item_navigation_bar) {
                                try {
                                    startActivity(new Intent(this, (Class<?>) StatusBarAndNotificationActivity.class));
                                    overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                                    return;
                                } catch (Throwable th) {
                                    Toast.makeText(this, "StartActivity " + StatusBarAndNotificationActivity.class.getName() + "  Error: " + th.getMessage(), 1).show();
                                    return;
                                }
                            }
                            return;
                        }
                        this.f19936K.edit().putInt("use_grid_size", 6).apply();
                        this.f19967q0 = 6;
                        N(6, this.f19943R.f20204r);
                        return;
                    }
                    this.f19936K.edit().putInt("use_grid_size", 5).apply();
                    this.f19967q0 = 5;
                    N(5, this.f19943R.f20204r);
                    return;
                }
                this.f19944S.c(!r5.f20204r);
                return;
            }
            this.f19943R.c(!r5.f20204r);
        }
    }

    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_utilities);
        K(R.string.layout);
        this.f19936K = e5.b.x(this);
        this.f19937L = findViewById(R.id.root_layout);
        this.f19938M = (LinearLayoutRound) findViewById(R.id.card_utilities_general);
        this.f19939N = (LinearLayoutRound) findViewById(R.id.layout_icon_size);
        this.f19940O = (LinearLayoutRound) findViewById(R.id.layout_screen_grid);
        this.f19941P = (LinearLayoutRound) findViewById(R.id.card_grid_5x4);
        this.f19942Q = (LinearLayoutRound) findViewById(R.id.card_grid_6x4);
        this.f19947V = findViewById(R.id.item_navigation_bar);
        this.f19948W = findViewById(R.id.divider_util_1);
        this.f19949X = findViewById(R.id.divider_util_2);
        this.f19950Y = findViewById(R.id.divider_util_3);
        this.f19951Z = findViewById(R.id.divider_util_4);
        this.f19952a0 = (TextView) findViewById(R.id.tv_dark_mode_title);
        this.f19953b0 = (TextView) findViewById(R.id.tv_iphone_8_style_title);
        this.f19954c0 = (TextView) findViewById(R.id.tv_padding_bottom_title);
        this.f19955d0 = (TextView) findViewById(R.id.tv_auto_rearrange_title);
        this.f19956e0 = (TextView) findViewById(R.id.tv_navigation_bar_title);
        this.f0 = (TextView) findViewById(R.id.text_icon_size);
        this.f19957g0 = (TextView) findViewById(R.id.text_layout_size);
        this.f19958h0 = (TextView) findViewById(R.id.text_5x4);
        this.f19959i0 = (TextView) findViewById(R.id.text_6x4);
        this.f19960j0 = (AppCompatImageView) findViewById(R.id.iv_navigation_bar_arrow);
        this.f19943R = (SwitchView) findViewById(R.id.dark_mode);
        this.f19944S = (SwitchView) findViewById(R.id.padding_bottom);
        this.f19945T = (SwitchView) findViewById(R.id.auto_rearrange);
        this.f19946U = (SwitchView) findViewById(R.id.iphone_8_style);
        this.f19961k0 = (AppCompatSeekBar) findViewById(R.id.seekbar_icon_size);
        this.f19962l0 = (AppCompatImageView) findViewById(R.id.icon_size_demo);
        this.f19969s0 = (AppCompatImageView) findViewById(R.id.layout_5x4);
        this.f19970t0 = (AppCompatImageView) findViewById(R.id.layout_6x4);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.f19964n0 == this.f19966p0 && this.f19967q0 == this.f19968r0) {
            return;
        }
        Bundle bundle = new Bundle(3);
        float f6 = this.f19964n0;
        if (f6 != this.f19966p0) {
            bundle.putFloat("icon_padding_edge", f6);
            AppCompatSeekBar appCompatSeekBar = this.f19961k0;
            if (appCompatSeekBar != null) {
                bundle.putInt("icon_padding_edge_progress", appCompatSeekBar.getProgress());
            }
        }
        int i6 = this.f19967q0;
        if (i6 != this.f19968r0) {
            bundle.putInt("use_grid_size", i6);
        }
        this.f19966p0 = this.f19964n0;
        this.f19968r0 = this.f19967q0;
        j0.c(getApplicationContext(), bundle, false, true);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i6, boolean z5) {
        if (z5) {
            float k5 = j0.k(this, i6);
            this.f19964n0 = k5;
            O(k5);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:1|(2:2|3)|(17:5|(3:10|(1:12)|(1:14))|17|18|19|20|21|22|23|24|25|26|(1:28)(1:36)|29|(1:31)(1:35)|32|33)|43|17|18|19|20|21|22|23|24|25|26|(0)(0)|29|(0)(0)|32|33) */
    /* JADX WARN: Can't wrap try/catch for region: R(20:1|2|3|(17:5|(3:10|(1:12)|(1:14))|17|18|19|20|21|22|23|24|25|26|(1:28)(1:36)|29|(1:31)(1:35)|32|33)|43|17|18|19|20|21|22|23|24|25|26|(0)(0)|29|(0)(0)|32|33) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0063, code lost:
    
        if (getResources().getBoolean(r0) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ca, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b0, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0096, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0116  */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onStart() {
        float f6;
        super.onStart();
        if (f3.f18259l) {
            Point point = new Point();
            Point point2 = new Point();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            point.x = displayMetrics.widthPixels;
            point.y = displayMetrics.heightPixels;
            getWindowManager().getDefaultDisplay().getSize(point2);
            if (point.y <= point2.y && point.x <= point2.x) {
                int identifier = getResources().getIdentifier("config_showNavigationBar", "bool", "android");
                if (identifier > 0) {
                    getResources().getBoolean(identifier);
                }
                if (identifier > 0) {
                }
            }
            boolean F4 = com.bumptech.glide.d.F(this);
            this.f19943R.setChecked(F4);
            L(F4);
            final int i6 = 0;
            this.f19943R.setOnSwitchChangeListener(new H3.g(this) { // from class: com.luutinhit.launcherios.activity.F

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ UtilitiesActivity f19750l;

                {
                    this.f19750l = this;
                }

                @Override // H3.g
                public final void b(boolean z5) {
                    int i7;
                    UtilitiesActivity utilitiesActivity = this.f19750l;
                    switch (i6) {
                        case 0:
                            int i8 = UtilitiesActivity.f19935u0;
                            utilitiesActivity.M("dark_mode", z5);
                            utilitiesActivity.L(z5);
                            Intent intent = new Intent("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
                            intent.setPackage(utilitiesActivity.getPackageName());
                            intent.putExtra("dark_mode", z5);
                            utilitiesActivity.sendBroadcast(intent);
                            j0.b(utilitiesActivity.getApplicationContext(), "dark_mode", z5, true);
                            return;
                        case 1:
                            int i9 = UtilitiesActivity.f19935u0;
                            utilitiesActivity.M("marginHotseat", z5);
                            j0.b(utilitiesActivity.getApplicationContext(), "marginHotseat", z5, true);
                            return;
                        case 2:
                            int i10 = UtilitiesActivity.f19935u0;
                            utilitiesActivity.M("auto_rearrange", z5);
                            j0.b(utilitiesActivity.getApplicationContext(), "auto_rearrange", z5, false);
                            return;
                        default:
                            SharedPreferences.Editor edit = utilitiesActivity.f19936K.edit();
                            edit.putBoolean("iphone_8_style", z5);
                            if (z5) {
                                i7 = 2;
                            } else {
                                i7 = 1;
                            }
                            Bundle bundle = new Bundle(i7);
                            bundle.putBoolean("iphone_8_style", z5);
                            if (z5) {
                                edit.putBoolean("preference_dock_hidden", false);
                                bundle.putBoolean("preference_dock_hidden", false);
                            }
                            edit.apply();
                            j0.c(utilitiesActivity.getApplicationContext(), bundle, false, true);
                            return;
                    }
                }
            });
            SwitchView switchView = this.f19944S;
            boolean z5 = this.f19936K.getBoolean("marginHotseat", false);
            switchView.setChecked(z5);
            final int i7 = 1;
            this.f19944S.setOnSwitchChangeListener(new H3.g(this) { // from class: com.luutinhit.launcherios.activity.F

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ UtilitiesActivity f19750l;

                {
                    this.f19750l = this;
                }

                @Override // H3.g
                public final void b(boolean z52) {
                    int i72;
                    UtilitiesActivity utilitiesActivity = this.f19750l;
                    switch (i7) {
                        case 0:
                            int i8 = UtilitiesActivity.f19935u0;
                            utilitiesActivity.M("dark_mode", z52);
                            utilitiesActivity.L(z52);
                            Intent intent = new Intent("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
                            intent.setPackage(utilitiesActivity.getPackageName());
                            intent.putExtra("dark_mode", z52);
                            utilitiesActivity.sendBroadcast(intent);
                            j0.b(utilitiesActivity.getApplicationContext(), "dark_mode", z52, true);
                            return;
                        case 1:
                            int i9 = UtilitiesActivity.f19935u0;
                            utilitiesActivity.M("marginHotseat", z52);
                            j0.b(utilitiesActivity.getApplicationContext(), "marginHotseat", z52, true);
                            return;
                        case 2:
                            int i10 = UtilitiesActivity.f19935u0;
                            utilitiesActivity.M("auto_rearrange", z52);
                            j0.b(utilitiesActivity.getApplicationContext(), "auto_rearrange", z52, false);
                            return;
                        default:
                            SharedPreferences.Editor edit = utilitiesActivity.f19936K.edit();
                            edit.putBoolean("iphone_8_style", z52);
                            if (z52) {
                                i72 = 2;
                            } else {
                                i72 = 1;
                            }
                            Bundle bundle = new Bundle(i72);
                            bundle.putBoolean("iphone_8_style", z52);
                            if (z52) {
                                edit.putBoolean("preference_dock_hidden", false);
                                bundle.putBoolean("preference_dock_hidden", false);
                            }
                            edit.apply();
                            j0.c(utilitiesActivity.getApplicationContext(), bundle, false, true);
                            return;
                    }
                }
            });
            SwitchView switchView2 = this.f19945T;
            boolean z6 = this.f19936K.getBoolean("auto_rearrange", false);
            switchView2.setChecked(z6);
            final int i8 = 2;
            this.f19945T.setOnSwitchChangeListener(new H3.g(this) { // from class: com.luutinhit.launcherios.activity.F

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ UtilitiesActivity f19750l;

                {
                    this.f19750l = this;
                }

                @Override // H3.g
                public final void b(boolean z52) {
                    int i72;
                    UtilitiesActivity utilitiesActivity = this.f19750l;
                    switch (i8) {
                        case 0:
                            int i82 = UtilitiesActivity.f19935u0;
                            utilitiesActivity.M("dark_mode", z52);
                            utilitiesActivity.L(z52);
                            Intent intent = new Intent("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
                            intent.setPackage(utilitiesActivity.getPackageName());
                            intent.putExtra("dark_mode", z52);
                            utilitiesActivity.sendBroadcast(intent);
                            j0.b(utilitiesActivity.getApplicationContext(), "dark_mode", z52, true);
                            return;
                        case 1:
                            int i9 = UtilitiesActivity.f19935u0;
                            utilitiesActivity.M("marginHotseat", z52);
                            j0.b(utilitiesActivity.getApplicationContext(), "marginHotseat", z52, true);
                            return;
                        case 2:
                            int i10 = UtilitiesActivity.f19935u0;
                            utilitiesActivity.M("auto_rearrange", z52);
                            j0.b(utilitiesActivity.getApplicationContext(), "auto_rearrange", z52, false);
                            return;
                        default:
                            SharedPreferences.Editor edit = utilitiesActivity.f19936K.edit();
                            edit.putBoolean("iphone_8_style", z52);
                            if (z52) {
                                i72 = 2;
                            } else {
                                i72 = 1;
                            }
                            Bundle bundle = new Bundle(i72);
                            bundle.putBoolean("iphone_8_style", z52);
                            if (z52) {
                                edit.putBoolean("preference_dock_hidden", false);
                                bundle.putBoolean("preference_dock_hidden", false);
                            }
                            edit.apply();
                            j0.c(utilitiesActivity.getApplicationContext(), bundle, false, true);
                            return;
                    }
                }
            });
            SwitchView switchView3 = this.f19946U;
            boolean z7 = this.f19936K.getBoolean("iphone_8_style", false);
            switchView3.setChecked(z7);
            final int i9 = 3;
            this.f19946U.setOnSwitchChangeListener(new H3.g(this) { // from class: com.luutinhit.launcherios.activity.F

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ UtilitiesActivity f19750l;

                {
                    this.f19750l = this;
                }

                @Override // H3.g
                public final void b(boolean z52) {
                    int i72;
                    UtilitiesActivity utilitiesActivity = this.f19750l;
                    switch (i9) {
                        case 0:
                            int i82 = UtilitiesActivity.f19935u0;
                            utilitiesActivity.M("dark_mode", z52);
                            utilitiesActivity.L(z52);
                            Intent intent = new Intent("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
                            intent.setPackage(utilitiesActivity.getPackageName());
                            intent.putExtra("dark_mode", z52);
                            utilitiesActivity.sendBroadcast(intent);
                            j0.b(utilitiesActivity.getApplicationContext(), "dark_mode", z52, true);
                            return;
                        case 1:
                            int i92 = UtilitiesActivity.f19935u0;
                            utilitiesActivity.M("marginHotseat", z52);
                            j0.b(utilitiesActivity.getApplicationContext(), "marginHotseat", z52, true);
                            return;
                        case 2:
                            int i10 = UtilitiesActivity.f19935u0;
                            utilitiesActivity.M("auto_rearrange", z52);
                            j0.b(utilitiesActivity.getApplicationContext(), "auto_rearrange", z52, false);
                            return;
                        default:
                            SharedPreferences.Editor edit = utilitiesActivity.f19936K.edit();
                            edit.putBoolean("iphone_8_style", z52);
                            if (z52) {
                                i72 = 2;
                            } else {
                                i72 = 1;
                            }
                            Bundle bundle = new Bundle(i72);
                            bundle.putBoolean("iphone_8_style", z52);
                            if (z52) {
                                edit.putBoolean("preference_dock_hidden", false);
                                bundle.putBoolean("preference_dock_hidden", false);
                            }
                            edit.apply();
                            j0.c(utilitiesActivity.getApplicationContext(), bundle, false, true);
                            return;
                    }
                }
            });
            int i10 = this.f19936K.getInt("use_grid_size", 0);
            this.f19968r0 = i10;
            this.f19967q0 = i10;
            N(i10, F4);
            Display defaultDisplay = ((WindowManager) getSystemService("window")).getDefaultDisplay();
            defaultDisplay.getMetrics(new DisplayMetrics());
            defaultDisplay.getCurrentSizeRange(new Point(), new Point());
            Point point3 = new Point();
            if (!f3.f18260m) {
                defaultDisplay.getRealSize(point3);
            } else {
                defaultDisplay.getSize(point3);
            }
            this.f19963m0 = Math.min(Math.min(point3.x, point3.y), Math.max(point3.x, point3.y));
            Resources resources = getResources();
            TypedValue typedValue = new TypedValue();
            resources.getValue(R.dimen.icon_padding_percent, typedValue, true);
            float f7 = typedValue.getFloat();
            this.f19965o0 = f7;
            f6 = this.f19936K.getFloat("icon_padding_edge", f7);
            this.f19964n0 = f6;
            if (f6 != 0.0f) {
                this.f19964n0 = this.f19965o0;
            } else {
                this.f19936K.getInt("icon_padding_edge_progress", 10);
                this.f19961k0.setProgress(this.f19936K.getInt("icon_padding_edge_progress", 10));
            }
            float f8 = this.f19964n0;
            this.f19966p0 = f8;
            O(f8);
            this.f19961k0.setOnSeekBarChangeListener(this);
        }
        this.f19947V.setVisibility(8);
        this.f19951Z.setVisibility(8);
        boolean F42 = com.bumptech.glide.d.F(this);
        this.f19943R.setChecked(F42);
        L(F42);
        final int i62 = 0;
        this.f19943R.setOnSwitchChangeListener(new H3.g(this) { // from class: com.luutinhit.launcherios.activity.F

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ UtilitiesActivity f19750l;

            {
                this.f19750l = this;
            }

            @Override // H3.g
            public final void b(boolean z52) {
                int i72;
                UtilitiesActivity utilitiesActivity = this.f19750l;
                switch (i62) {
                    case 0:
                        int i82 = UtilitiesActivity.f19935u0;
                        utilitiesActivity.M("dark_mode", z52);
                        utilitiesActivity.L(z52);
                        Intent intent = new Intent("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
                        intent.setPackage(utilitiesActivity.getPackageName());
                        intent.putExtra("dark_mode", z52);
                        utilitiesActivity.sendBroadcast(intent);
                        j0.b(utilitiesActivity.getApplicationContext(), "dark_mode", z52, true);
                        return;
                    case 1:
                        int i92 = UtilitiesActivity.f19935u0;
                        utilitiesActivity.M("marginHotseat", z52);
                        j0.b(utilitiesActivity.getApplicationContext(), "marginHotseat", z52, true);
                        return;
                    case 2:
                        int i102 = UtilitiesActivity.f19935u0;
                        utilitiesActivity.M("auto_rearrange", z52);
                        j0.b(utilitiesActivity.getApplicationContext(), "auto_rearrange", z52, false);
                        return;
                    default:
                        SharedPreferences.Editor edit = utilitiesActivity.f19936K.edit();
                        edit.putBoolean("iphone_8_style", z52);
                        if (z52) {
                            i72 = 2;
                        } else {
                            i72 = 1;
                        }
                        Bundle bundle = new Bundle(i72);
                        bundle.putBoolean("iphone_8_style", z52);
                        if (z52) {
                            edit.putBoolean("preference_dock_hidden", false);
                            bundle.putBoolean("preference_dock_hidden", false);
                        }
                        edit.apply();
                        j0.c(utilitiesActivity.getApplicationContext(), bundle, false, true);
                        return;
                }
            }
        });
        SwitchView switchView4 = this.f19944S;
        boolean z52 = this.f19936K.getBoolean("marginHotseat", false);
        switchView4.setChecked(z52);
        final int i72 = 1;
        this.f19944S.setOnSwitchChangeListener(new H3.g(this) { // from class: com.luutinhit.launcherios.activity.F

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ UtilitiesActivity f19750l;

            {
                this.f19750l = this;
            }

            @Override // H3.g
            public final void b(boolean z522) {
                int i722;
                UtilitiesActivity utilitiesActivity = this.f19750l;
                switch (i72) {
                    case 0:
                        int i82 = UtilitiesActivity.f19935u0;
                        utilitiesActivity.M("dark_mode", z522);
                        utilitiesActivity.L(z522);
                        Intent intent = new Intent("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
                        intent.setPackage(utilitiesActivity.getPackageName());
                        intent.putExtra("dark_mode", z522);
                        utilitiesActivity.sendBroadcast(intent);
                        j0.b(utilitiesActivity.getApplicationContext(), "dark_mode", z522, true);
                        return;
                    case 1:
                        int i92 = UtilitiesActivity.f19935u0;
                        utilitiesActivity.M("marginHotseat", z522);
                        j0.b(utilitiesActivity.getApplicationContext(), "marginHotseat", z522, true);
                        return;
                    case 2:
                        int i102 = UtilitiesActivity.f19935u0;
                        utilitiesActivity.M("auto_rearrange", z522);
                        j0.b(utilitiesActivity.getApplicationContext(), "auto_rearrange", z522, false);
                        return;
                    default:
                        SharedPreferences.Editor edit = utilitiesActivity.f19936K.edit();
                        edit.putBoolean("iphone_8_style", z522);
                        if (z522) {
                            i722 = 2;
                        } else {
                            i722 = 1;
                        }
                        Bundle bundle = new Bundle(i722);
                        bundle.putBoolean("iphone_8_style", z522);
                        if (z522) {
                            edit.putBoolean("preference_dock_hidden", false);
                            bundle.putBoolean("preference_dock_hidden", false);
                        }
                        edit.apply();
                        j0.c(utilitiesActivity.getApplicationContext(), bundle, false, true);
                        return;
                }
            }
        });
        SwitchView switchView22 = this.f19945T;
        boolean z62 = this.f19936K.getBoolean("auto_rearrange", false);
        switchView22.setChecked(z62);
        final int i82 = 2;
        this.f19945T.setOnSwitchChangeListener(new H3.g(this) { // from class: com.luutinhit.launcherios.activity.F

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ UtilitiesActivity f19750l;

            {
                this.f19750l = this;
            }

            @Override // H3.g
            public final void b(boolean z522) {
                int i722;
                UtilitiesActivity utilitiesActivity = this.f19750l;
                switch (i82) {
                    case 0:
                        int i822 = UtilitiesActivity.f19935u0;
                        utilitiesActivity.M("dark_mode", z522);
                        utilitiesActivity.L(z522);
                        Intent intent = new Intent("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
                        intent.setPackage(utilitiesActivity.getPackageName());
                        intent.putExtra("dark_mode", z522);
                        utilitiesActivity.sendBroadcast(intent);
                        j0.b(utilitiesActivity.getApplicationContext(), "dark_mode", z522, true);
                        return;
                    case 1:
                        int i92 = UtilitiesActivity.f19935u0;
                        utilitiesActivity.M("marginHotseat", z522);
                        j0.b(utilitiesActivity.getApplicationContext(), "marginHotseat", z522, true);
                        return;
                    case 2:
                        int i102 = UtilitiesActivity.f19935u0;
                        utilitiesActivity.M("auto_rearrange", z522);
                        j0.b(utilitiesActivity.getApplicationContext(), "auto_rearrange", z522, false);
                        return;
                    default:
                        SharedPreferences.Editor edit = utilitiesActivity.f19936K.edit();
                        edit.putBoolean("iphone_8_style", z522);
                        if (z522) {
                            i722 = 2;
                        } else {
                            i722 = 1;
                        }
                        Bundle bundle = new Bundle(i722);
                        bundle.putBoolean("iphone_8_style", z522);
                        if (z522) {
                            edit.putBoolean("preference_dock_hidden", false);
                            bundle.putBoolean("preference_dock_hidden", false);
                        }
                        edit.apply();
                        j0.c(utilitiesActivity.getApplicationContext(), bundle, false, true);
                        return;
                }
            }
        });
        SwitchView switchView32 = this.f19946U;
        boolean z72 = this.f19936K.getBoolean("iphone_8_style", false);
        switchView32.setChecked(z72);
        final int i92 = 3;
        this.f19946U.setOnSwitchChangeListener(new H3.g(this) { // from class: com.luutinhit.launcherios.activity.F

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ UtilitiesActivity f19750l;

            {
                this.f19750l = this;
            }

            @Override // H3.g
            public final void b(boolean z522) {
                int i722;
                UtilitiesActivity utilitiesActivity = this.f19750l;
                switch (i92) {
                    case 0:
                        int i822 = UtilitiesActivity.f19935u0;
                        utilitiesActivity.M("dark_mode", z522);
                        utilitiesActivity.L(z522);
                        Intent intent = new Intent("com.luutinhit.launcherios.ACTION_DARK_MODE_CHANGED");
                        intent.setPackage(utilitiesActivity.getPackageName());
                        intent.putExtra("dark_mode", z522);
                        utilitiesActivity.sendBroadcast(intent);
                        j0.b(utilitiesActivity.getApplicationContext(), "dark_mode", z522, true);
                        return;
                    case 1:
                        int i922 = UtilitiesActivity.f19935u0;
                        utilitiesActivity.M("marginHotseat", z522);
                        j0.b(utilitiesActivity.getApplicationContext(), "marginHotseat", z522, true);
                        return;
                    case 2:
                        int i102 = UtilitiesActivity.f19935u0;
                        utilitiesActivity.M("auto_rearrange", z522);
                        j0.b(utilitiesActivity.getApplicationContext(), "auto_rearrange", z522, false);
                        return;
                    default:
                        SharedPreferences.Editor edit = utilitiesActivity.f19936K.edit();
                        edit.putBoolean("iphone_8_style", z522);
                        if (z522) {
                            i722 = 2;
                        } else {
                            i722 = 1;
                        }
                        Bundle bundle = new Bundle(i722);
                        bundle.putBoolean("iphone_8_style", z522);
                        if (z522) {
                            edit.putBoolean("preference_dock_hidden", false);
                            bundle.putBoolean("preference_dock_hidden", false);
                        }
                        edit.apply();
                        j0.c(utilitiesActivity.getApplicationContext(), bundle, false, true);
                        return;
                }
            }
        });
        int i102 = this.f19936K.getInt("use_grid_size", 0);
        this.f19968r0 = i102;
        this.f19967q0 = i102;
        N(i102, F42);
        Display defaultDisplay2 = ((WindowManager) getSystemService("window")).getDefaultDisplay();
        defaultDisplay2.getMetrics(new DisplayMetrics());
        defaultDisplay2.getCurrentSizeRange(new Point(), new Point());
        Point point32 = new Point();
        if (!f3.f18260m) {
        }
        this.f19963m0 = Math.min(Math.min(point32.x, point32.y), Math.max(point32.x, point32.y));
        Resources resources2 = getResources();
        TypedValue typedValue2 = new TypedValue();
        resources2.getValue(R.dimen.icon_padding_percent, typedValue2, true);
        float f72 = typedValue2.getFloat();
        this.f19965o0 = f72;
        f6 = this.f19936K.getFloat("icon_padding_edge", f72);
        this.f19964n0 = f6;
        if (f6 != 0.0f) {
        }
        float f82 = this.f19964n0;
        this.f19966p0 = f82;
        O(f82);
        this.f19961k0.setOnSeekBarChangeListener(this);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        SharedPreferences.Editor edit = this.f19936K.edit();
        int e = j0.e(seekBar.getProgress(), 0, 20);
        float k5 = j0.k(this, e);
        edit.putInt("icon_padding_edge_progress", e);
        edit.putFloat("icon_padding_edge", k5);
        edit.apply();
    }
}
