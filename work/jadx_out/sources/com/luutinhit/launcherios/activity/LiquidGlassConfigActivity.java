package com.luutinhit.launcherios.activity;

import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.LruCache;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.widget.NestedScrollView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcherios.customsettings.SwitchView;
import com.luutinhit.launcherios.customui.ColorSeekBar;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import l3.C1893f;
import w3.j0;

/* loaded from: classes.dex */
public class LiquidGlassConfigActivity extends BaseActivity {

    /* renamed from: r1, reason: collision with root package name */
    public static final /* synthetic */ int f19805r1 = 0;

    /* renamed from: A0, reason: collision with root package name */
    public SwitchView f19806A0;

    /* renamed from: B0, reason: collision with root package name */
    public AppCompatSeekBar f19807B0;

    /* renamed from: C0, reason: collision with root package name */
    public AppCompatSeekBar f19808C0;

    /* renamed from: D0, reason: collision with root package name */
    public AppCompatSeekBar f19809D0;

    /* renamed from: E0, reason: collision with root package name */
    public AppCompatSeekBar f19810E0;

    /* renamed from: F0, reason: collision with root package name */
    public AppCompatSeekBar f19811F0;

    /* renamed from: G0, reason: collision with root package name */
    public ColorSeekBar f19812G0;

    /* renamed from: H0, reason: collision with root package name */
    public SharedPreferences f19813H0;

    /* renamed from: J0, reason: collision with root package name */
    public w3.C f19815J0;

    /* renamed from: K, reason: collision with root package name */
    public View f19816K;

    /* renamed from: L, reason: collision with root package name */
    public LinearLayoutRound f19818L;

    /* renamed from: M, reason: collision with root package name */
    public LinearLayoutRound f19820M;

    /* renamed from: N, reason: collision with root package name */
    public LinearLayoutRound f19822N;

    /* renamed from: O, reason: collision with root package name */
    public LinearLayoutRound f19824O;

    /* renamed from: P, reason: collision with root package name */
    public LinearLayoutRound f19826P;

    /* renamed from: P0, reason: collision with root package name */
    public int f19827P0;

    /* renamed from: Q, reason: collision with root package name */
    public View f19828Q;

    /* renamed from: Q0, reason: collision with root package name */
    public int f19829Q0;

    /* renamed from: R, reason: collision with root package name */
    public View f19830R;

    /* renamed from: R0, reason: collision with root package name */
    public GradientDrawable f19831R0;

    /* renamed from: S, reason: collision with root package name */
    public TextView f19832S;

    /* renamed from: T, reason: collision with root package name */
    public TextView f19834T;

    /* renamed from: U, reason: collision with root package name */
    public TextView f19836U;

    /* renamed from: V, reason: collision with root package name */
    public TextView f19837V;

    /* renamed from: V0, reason: collision with root package name */
    public int f19838V0;

    /* renamed from: W, reason: collision with root package name */
    public SwitchView f19839W;

    /* renamed from: W0, reason: collision with root package name */
    public int f19840W0;

    /* renamed from: X, reason: collision with root package name */
    public TextView f19841X;

    /* renamed from: Y, reason: collision with root package name */
    public TextView f19843Y;

    /* renamed from: Y0, reason: collision with root package name */
    public volatile Bitmap f19844Y0;

    /* renamed from: Z, reason: collision with root package name */
    public TextView f19845Z;

    /* renamed from: a0, reason: collision with root package name */
    public TextView f19847a0;

    /* renamed from: a1, reason: collision with root package name */
    public Bitmap f19848a1;

    /* renamed from: b0, reason: collision with root package name */
    public TextView f19849b0;

    /* renamed from: c0, reason: collision with root package name */
    public TextView f19851c0;

    /* renamed from: d0, reason: collision with root package name */
    public TextView f19853d0;

    /* renamed from: e0, reason: collision with root package name */
    public TextView f19855e0;
    public TextView f0;

    /* renamed from: g0, reason: collision with root package name */
    public TextView f19858g0;

    /* renamed from: h0, reason: collision with root package name */
    public TextView f19860h0;

    /* renamed from: i0, reason: collision with root package name */
    public View f19861i0;

    /* renamed from: j0, reason: collision with root package name */
    public TextView f19863j0;
    public Bitmap j1;

    /* renamed from: k0, reason: collision with root package name */
    public SwitchView f19864k0;

    /* renamed from: l0, reason: collision with root package name */
    public TextView f19866l0;

    /* renamed from: m0, reason: collision with root package name */
    public TextView f19868m0;

    /* renamed from: n0, reason: collision with root package name */
    public TextView f19869n0;

    /* renamed from: o0, reason: collision with root package name */
    public TextView f19871o0;

    /* renamed from: p0, reason: collision with root package name */
    public TextView f19873p0;

    /* renamed from: q0, reason: collision with root package name */
    public TextView f19875q0;

    /* renamed from: r0, reason: collision with root package name */
    public TextView f19877r0;

    /* renamed from: s0, reason: collision with root package name */
    public TextView f19878s0;

    /* renamed from: t0, reason: collision with root package name */
    public TextView f19879t0;

    /* renamed from: u0, reason: collision with root package name */
    public ImageView f19880u0;

    /* renamed from: v0, reason: collision with root package name */
    public ImageView f19881v0;

    /* renamed from: w0, reason: collision with root package name */
    public ImageView f19882w0;

    /* renamed from: x0, reason: collision with root package name */
    public LiquidGlassView f19883x0;

    /* renamed from: y0, reason: collision with root package name */
    public NestedScrollView f19884y0;

    /* renamed from: z0, reason: collision with root package name */
    public View f19885z0;

    /* renamed from: I0, reason: collision with root package name */
    public boolean f19814I0 = false;

    /* renamed from: K0, reason: collision with root package name */
    public boolean f19817K0 = false;

    /* renamed from: L0, reason: collision with root package name */
    public boolean f19819L0 = false;

    /* renamed from: M0, reason: collision with root package name */
    public boolean f19821M0 = false;

    /* renamed from: N0, reason: collision with root package name */
    public boolean f19823N0 = false;

    /* renamed from: O0, reason: collision with root package name */
    public int f19825O0 = -1;

    /* renamed from: S0, reason: collision with root package name */
    public final int[] f19833S0 = new int[2];

    /* renamed from: T0, reason: collision with root package name */
    public int f19835T0 = -1;
    public int U0 = -1;

    /* renamed from: X0, reason: collision with root package name */
    public final Object f19842X0 = new Object();

    /* renamed from: Z0, reason: collision with root package name */
    public final LruCache f19846Z0 = new LruCache(5);

    /* renamed from: b1, reason: collision with root package name */
    public final ExecutorService f19850b1 = Executors.newSingleThreadExecutor(new com.luutinhit.launcher6.appslibrary.b(1));

    /* renamed from: c1, reason: collision with root package name */
    public final Handler f19852c1 = new Handler(Looper.getMainLooper());

    /* renamed from: d1, reason: collision with root package name */
    public final AtomicBoolean f19854d1 = new AtomicBoolean(false);

    /* renamed from: e1, reason: collision with root package name */
    public volatile int f19856e1 = -1;

    /* renamed from: f1, reason: collision with root package name */
    public volatile boolean f19857f1 = false;

    /* renamed from: g1, reason: collision with root package name */
    public int f19859g1 = -1;
    public int h1 = -1;

    /* renamed from: i1, reason: collision with root package name */
    public Bitmap f19862i1 = null;

    /* renamed from: k1, reason: collision with root package name */
    public final Canvas f19865k1 = new Canvas();

    /* renamed from: l1, reason: collision with root package name */
    public final Paint f19867l1 = new Paint(2);
    public final Rect m1 = new Rect();

    /* renamed from: n1, reason: collision with root package name */
    public final Rect f19870n1 = new Rect();

    /* renamed from: o1, reason: collision with root package name */
    public final w f19872o1 = new w(this, 0);

    /* renamed from: p1, reason: collision with root package name */
    public final v f19874p1 = new v(this, 1);

    /* renamed from: q1, reason: collision with root package name */
    public final com.google.android.gms.ads.internal.util.G f19876q1 = new com.google.android.gms.ads.internal.util.G(4, this);

    public final void L(Bitmap bitmap) {
        if (!this.f19857f1 && bitmap != null && !bitmap.isRecycled()) {
            this.f19884y0.getLocationOnScreen(this.f19833S0);
            int scrollX = this.f19884y0.getScrollX();
            int scrollY = this.f19884y0.getScrollY();
            LiquidGlassView liquidGlassView = this.f19883x0;
            int[] iArr = this.f19833S0;
            liquidGlassView.R(bitmap, iArr[0] - scrollX, iArr[1] - scrollY, false, this.f19838V0, this.f19840W0);
        }
    }

    public final void M() {
        float f6;
        float max;
        int i6;
        float f7;
        if (this.f19883x0 == null) {
            return;
        }
        int progress = this.f19808C0.getProgress();
        int progress2 = this.f19809D0.getProgress();
        int progress3 = this.f19810E0.getProgress();
        int progress4 = this.f19811F0.getProgress();
        float f8 = 0.3f;
        if (progress == 50) {
            max = 0.3f;
        } else {
            if (progress < 50) {
                f6 = ((progress / 50.0f) * 0.65f) + 0.35f;
            } else {
                f6 = (((progress - 50) / 50.0f) * 0.65f) + 1.0f;
            }
            max = Math.max(0.02f, Math.min(0.65f, f6 * 0.3f));
        }
        if (progress2 != 62) {
            if (progress2 < 62) {
                f7 = ((progress2 / 62.0f) * 0.65f) + 0.35f;
            } else {
                f7 = (((progress2 - 62) / 38.0f) * 0.55f) + 1.0f;
            }
            f8 = Math.max(0.02f, Math.min(0.75f, 0.3f * f7));
        }
        this.f19883x0.setRefractionHeightFraction(max);
        this.f19883x0.setRefractionAmountFraction(f8);
        this.f19883x0.setHighlightAngle(progress3);
        if (this.f19806A0.f20204r && progress4 > 0) {
            i6 = w3.P.d(this.f19825O0, progress4);
        } else {
            i6 = 0;
        }
        this.f19883x0.setExplicitOverlayColor(i6);
        this.f19883x0.invalidate();
    }

    public final boolean N() {
        View view;
        Bitmap bitmap;
        if (this.f19884y0 != null && (view = this.f19885z0) != null && this.f19883x0 != null) {
            int width = view.getWidth();
            int height = this.f19885z0.getHeight();
            int width2 = this.f19883x0.getWidth();
            int height2 = this.f19883x0.getHeight();
            if (width > 0 && height > 0 && width2 > 0 && height2 > 0) {
                if (width == this.f19835T0 && height == this.U0 && this.f19844Y0 != null && !this.f19844Y0.isRecycled()) {
                    Bitmap bitmap2 = this.f19848a1;
                    if (bitmap2 != null && !bitmap2.isRecycled()) {
                        L(this.f19848a1);
                    }
                    return true;
                }
                this.f19835T0 = width;
                this.U0 = height;
                this.f19838V0 = width;
                this.f19840W0 = height;
                float f6 = width;
                float f7 = 1.0f;
                if (f6 * 1.0f > 2048.0f || height * 1.0f > 2048.0f) {
                    f7 = Math.min(1.0f, Math.min(2048.0f / f6, 2048.0f / height));
                }
                int d6 = Up.d(1, f6, f7);
                float f8 = height;
                int d7 = Up.d(1, f8, f7);
                this.f19859g1 = -1;
                this.f19856e1 = -1;
                this.f19848a1 = null;
                this.f19883x0.setBackdropBitmap(null);
                try {
                    Bitmap createBitmap = Bitmap.createBitmap(d6, d7, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawColor(this.f19827P0);
                    canvas.save();
                    canvas.scale(d6 / f6, d7 / f8);
                    this.f19885z0.draw(canvas);
                    canvas.restore();
                    synchronized (this.f19842X0) {
                        bitmap = this.f19844Y0;
                        this.f19844Y0 = createBitmap;
                    }
                    if (bitmap != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    this.f19846Z0.evictAll();
                    return true;
                } catch (OutOfMemoryError e) {
                    e.getMessage();
                }
            }
        }
        return false;
    }

    public final void O() {
        boolean z5;
        int i6;
        int progress = this.f19811F0.getProgress();
        if (this.f19806A0.f20204r && progress > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f19819L0 = true;
        SharedPreferences.Editor edit = this.f19813H0.edit();
        if (z5) {
            i6 = this.f19825O0;
        } else {
            i6 = -1;
        }
        SharedPreferences.Editor putInt = edit.putInt("preference_glass_overlay_color", i6);
        if (!z5) {
            progress = 0;
        }
        putInt.putInt("preference_glass_overlay_alpha", progress).apply();
    }

    public final void P(TextView textView, boolean z5) {
        if (textView == null) {
            return;
        }
        float dimension = getResources().getDimension(R.dimen.liquid_glass_warning_radius);
        int max = Math.max(1, Math.round(getResources().getDisplayMetrics().density));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dimension);
        if (z5) {
            gradientDrawable.setColor(956281600);
            gradientDrawable.setStroke(max, -2130717361);
            textView.setTextColor(-8062);
        } else {
            gradientDrawable.setColor(654291712);
            gradientDrawable.setStroke(max, -1711965184);
            textView.setTextColor(-5084672);
        }
        textView.setBackground(gradientDrawable);
    }

    public final void R() {
        SwitchView switchView;
        SwitchView switchView2;
        if (this.f19814I0 && !this.f19857f1 && (switchView = this.f19806A0) != null && switchView.f20204r && (switchView2 = this.f19864k0) != null && switchView2.f20204r) {
            if (this.f19815J0 == null) {
                this.f19815J0 = new w3.C(getApplicationContext(), new v(this, 0));
            }
            w3.C c6 = this.f19815J0;
            c6.f24555h = w3.C.c(this.f19810E0.getProgress());
            c6.g = true;
            this.f19815J0.e();
            return;
        }
        w3.C c7 = this.f19815J0;
        if (c7 != null) {
            c7.f();
        }
    }

    public final void S(boolean z5) {
        boolean z6;
        int i6 = 0;
        if (this.f19814I0 && this.f19806A0.f20204r && z5) {
            z6 = true;
        } else {
            z6 = false;
        }
        TextView textView = this.f19869n0;
        if (!z6) {
            i6 = 8;
        }
        textView.setVisibility(i6);
    }

    public final void T(int i6) {
        int max;
        int max2;
        Bitmap bitmap;
        if (!this.f19857f1 && this.f19844Y0 != null && !this.f19844Y0.isRecycled()) {
            if (i6 == 0) {
                max = 1;
            } else {
                max = Math.max(1, Math.round(((i6 / 100.0f) * 5.0f) + 1.0f));
            }
            if (i6 == 0) {
                max2 = 0;
            } else {
                max2 = Math.max(1, Math.round((i6 / 100.0f) * 10.0f));
            }
            int i7 = max2 | (max << 8);
            if (i7 != this.f19859g1 || (bitmap = this.f19848a1) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = (Bitmap) this.f19846Z0.get(Integer.valueOf(i7));
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    this.f19856e1 = i7;
                    if (!this.f19857f1 && !bitmap2.isRecycled()) {
                        this.f19859g1 = i7;
                        this.f19848a1 = bitmap2;
                        L(bitmap2);
                        return;
                    }
                    return;
                }
                this.f19856e1 = i7;
                if (this.f19854d1.compareAndSet(false, true)) {
                    this.f19850b1.execute(this.f19876q1);
                }
            }
        }
    }

    public final void U(boolean z5) {
        float f6;
        boolean z6;
        boolean z7;
        float f7;
        int i6;
        float f8;
        float f9 = 1.0f;
        if (z5) {
            f6 = 1.0f;
        } else {
            f6 = 0.5f;
        }
        this.f19830R.setAlpha(f6);
        this.f19830R.setEnabled(z5);
        this.f19839W.setEnabled(z5);
        V(this.f19839W.f20204r);
        this.f19820M.setAlpha(f6);
        this.f19807B0.setEnabled(z5);
        this.f19822N.setAlpha(f6);
        this.f19808C0.setEnabled(z5);
        this.f19809D0.setEnabled(z5);
        W(this.f19808C0.getProgress(), this.f19809D0.getProgress());
        this.f19824O.setAlpha(f6);
        this.f19810E0.setEnabled(z5);
        SwitchView switchView = this.f19864k0;
        if (z5 && this.f19814I0) {
            z6 = true;
        } else {
            z6 = false;
        }
        switchView.setEnabled(z6);
        if (this.f19814I0 && z5 && this.f19864k0.f20204r) {
            z7 = true;
        } else {
            z7 = false;
        }
        AppCompatSeekBar appCompatSeekBar = this.f19810E0;
        if (z7) {
            f7 = 0.55f;
        } else {
            f7 = 1.0f;
        }
        appCompatSeekBar.setAlpha(f7);
        S(this.f19864k0.f20204r);
        this.f19826P.setAlpha(f6);
        this.f19811F0.setEnabled(z5);
        this.f19812G0.setEnabled(z5);
        ColorSeekBar colorSeekBar = this.f19812G0;
        if (!z5) {
            f9 = 0.45f;
        }
        colorSeekBar.setAlpha(f9);
        TextView textView = this.f19877r0;
        if (z5) {
            i6 = 8;
        } else {
            i6 = 0;
        }
        textView.setVisibility(i6);
        if (z5) {
            this.f19883x0.setBackground(null);
            this.f19883x0.setGlassEnabled(true);
            M();
            if (N()) {
                T(this.f19807B0.getProgress());
                return;
            }
            return;
        }
        this.f19859g1 = -1;
        this.f19856e1 = -1;
        this.f19848a1 = null;
        this.f19883x0.setGlassEnabled(false);
        LiquidGlassView liquidGlassView = this.f19883x0;
        if (this.f19831R0 == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.f19831R0 = gradientDrawable;
            gradientDrawable.setShape(0);
        }
        this.f19831R0.setColor(this.f19829Q0);
        int height = this.f19883x0.getHeight();
        if (height > 0) {
            f8 = height * 0.5f;
        } else {
            f8 = 32.5f * getResources().getDisplayMetrics().density;
        }
        this.f19831R0.setCornerRadius(f8);
        liquidGlassView.setBackground(this.f19831R0);
    }

    public final void V(boolean z5) {
        boolean z6;
        int i6 = 0;
        if (this.f19806A0.f20204r && z5) {
            z6 = true;
        } else {
            z6 = false;
        }
        TextView textView = this.f19837V;
        if (!z6) {
            i6 = 8;
        }
        textView.setVisibility(i6);
    }

    public final void W(int i6, int i7) {
        boolean z5;
        int i8 = 0;
        if (this.f19806A0.f20204r && (i6 > 75 || i7 > 75)) {
            z5 = true;
        } else {
            z5 = false;
        }
        TextView textView = this.f19860h0;
        if (!z5) {
            i8 = 8;
        }
        textView.setVisibility(i8);
    }

    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean L5;
        boolean z5;
        super.onCreate(bundle);
        setContentView(R.layout.activity_liquid_glass_config);
        K(R.string.liquid_glass);
        this.f19813H0 = e5.b.x(this);
        this.f19814I0 = w3.C.b(this);
        this.f19816K = findViewById(R.id.root_layout);
        this.f19818L = (LinearLayoutRound) findViewById(R.id.card_liquid_glass_toggle);
        this.f19820M = (LinearLayoutRound) findViewById(R.id.custom_liquid_glass_effect);
        this.f19822N = (LinearLayoutRound) findViewById(R.id.card_refraction);
        this.f19824O = (LinearLayoutRound) findViewById(R.id.card_highlight_angle);
        this.f19826P = (LinearLayoutRound) findViewById(R.id.card_color_overlay);
        this.f19828Q = findViewById(R.id.divider_realtime_liquid_glass);
        this.f19830R = findViewById(R.id.row_realtime_liquid_glass);
        this.f19832S = (TextView) findViewById(R.id.tv_enable_liquid_glass);
        this.f19834T = (TextView) findViewById(R.id.tv_realtime_liquid_glass);
        this.f19836U = (TextView) findViewById(R.id.tv_realtime_liquid_glass_summary);
        this.f19837V = (TextView) findViewById(R.id.tv_realtime_perf_warning);
        this.f19839W = (SwitchView) findViewById(R.id.switch_realtime_liquid_glass);
        this.f19841X = (TextView) findViewById(R.id.tv_section_blur_strength);
        this.f19843Y = (TextView) findViewById(R.id.tv_section_refraction);
        this.f19845Z = (TextView) findViewById(R.id.tv_section_highlight_angle);
        this.f19847a0 = (TextView) findViewById(R.id.tv_section_color_overlay);
        this.f19849b0 = (TextView) findViewById(R.id.tv_blur_strength_label);
        this.f19851c0 = (TextView) findViewById(R.id.tv_blur_strength_value);
        this.f19853d0 = (TextView) findViewById(R.id.tv_refraction_height_label);
        this.f19855e0 = (TextView) findViewById(R.id.tv_refraction_height_value);
        this.f0 = (TextView) findViewById(R.id.tv_refraction_amount_label);
        this.f19858g0 = (TextView) findViewById(R.id.tv_refraction_amount_value);
        this.f19860h0 = (TextView) findViewById(R.id.tv_refraction_perf_warning);
        this.f19861i0 = findViewById(R.id.row_auto_tilt);
        this.f19863j0 = (TextView) findViewById(R.id.tv_auto_tilt_label);
        this.f19864k0 = (SwitchView) findViewById(R.id.switch_auto_tilt);
        this.f19866l0 = (TextView) findViewById(R.id.tv_highlight_angle_label);
        this.f19868m0 = (TextView) findViewById(R.id.tv_highlight_angle_value);
        this.f19869n0 = (TextView) findViewById(R.id.tv_auto_tilt_perf_warning);
        this.f19871o0 = (TextView) findViewById(R.id.tv_overlay_alpha_label);
        this.f19873p0 = (TextView) findViewById(R.id.tv_overlay_alpha_value);
        this.f19875q0 = (TextView) findViewById(R.id.tv_overlay_color_label);
        this.f19877r0 = (TextView) findViewById(R.id.tv_overlay_hint);
        this.f19878s0 = (TextView) findViewById(R.id.sample_text_view);
        this.f19879t0 = (TextView) findViewById(R.id.tv_search_hint);
        this.f19880u0 = (ImageView) findViewById(R.id.sample_ic_search);
        this.f19881v0 = (ImageView) findViewById(R.id.iv_layers_min);
        this.f19882w0 = (ImageView) findViewById(R.id.iv_layers_max);
        this.f19884y0 = (NestedScrollView) findViewById(R.id.sample_scroll_view);
        this.f19885z0 = findViewById(R.id.sample_scroll_content);
        this.f19883x0 = (LiquidGlassView) findViewById(R.id.sample_search_view);
        this.f19806A0 = (SwitchView) findViewById(R.id.switch_enable_liquid_glass);
        this.f19807B0 = (AppCompatSeekBar) findViewById(R.id.liquid_glass_change);
        this.f19808C0 = (AppCompatSeekBar) findViewById(R.id.seek_refraction_height);
        this.f19809D0 = (AppCompatSeekBar) findViewById(R.id.seek_refraction_amount);
        this.f19810E0 = (AppCompatSeekBar) findViewById(R.id.seek_highlight_angle);
        this.f19811F0 = (AppCompatSeekBar) findViewById(R.id.seek_overlay_alpha);
        ColorSeekBar colorSeekBar = (ColorSeekBar) findViewById(R.id.overlay_color_seekbar);
        this.f19812G0 = colorSeekBar;
        colorSeekBar.setColorSeeds(R.array.theme_studio_vivid_color_spectrum);
        this.f19812G0.setShowAlphaBar(false);
        this.f19812G0.setBarHeight(6.0f);
        this.f19812G0.setBarMargin(4.0f);
        View view = this.f19861i0;
        if (this.f19814I0) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        view.setVisibility(i6);
        this.f19884y0.setOutlineProvider(new y(getResources().getDimension(R.dimen.weather_config_card_radius)));
        this.f19884y0.setClipToOutline(true);
        boolean F4 = com.bumptech.glide.d.F(this);
        H(this.f19816K, !F4);
        I(F4);
        if (F4) {
            i7 = R.color.activity_background_dark;
        } else {
            i7 = R.color.activity_background;
        }
        int l2 = android.support.v4.media.session.i.l(this, i7);
        if (F4) {
            i8 = R.color.weather_config_card_dark;
        } else {
            i8 = R.color.weather_config_card_light;
        }
        int l5 = android.support.v4.media.session.i.l(this, i8);
        if (F4) {
            i9 = R.color.weather_config_text_primary_dark;
        } else {
            i9 = R.color.weather_config_text_primary_light;
        }
        int l6 = android.support.v4.media.session.i.l(this, i9);
        if (F4) {
            i10 = R.color.weather_config_text_secondary_dark;
        } else {
            i10 = R.color.weather_config_text_secondary_light;
        }
        int l7 = android.support.v4.media.session.i.l(this, i10);
        if (F4) {
            i11 = R.color.weather_config_section_text_dark;
        } else {
            i11 = R.color.weather_config_section_text_light;
        }
        int l8 = android.support.v4.media.session.i.l(this, i11);
        if (F4) {
            i12 = R.color.liquid_glass_sample_text_dark;
        } else {
            i12 = R.color.liquid_glass_sample_text_light;
        }
        int l9 = android.support.v4.media.session.i.l(this, i12);
        this.f19827P0 = l5;
        if (F4) {
            i13 = R.color.liquid_glass_disabled_pill_dark;
        } else {
            i13 = R.color.liquid_glass_disabled_pill_light;
        }
        this.f19829Q0 = android.support.v4.media.session.i.l(this, i13);
        this.f19816K.setBackgroundColor(l2);
        this.f19818L.setDarkModeBackgroundColor(l5);
        this.f19820M.setDarkModeBackgroundColor(l5);
        this.f19822N.setDarkModeBackgroundColor(l5);
        this.f19824O.setDarkModeBackgroundColor(l5);
        this.f19826P.setDarkModeBackgroundColor(l5);
        this.f19884y0.setBackgroundColor(l5);
        this.f19885z0.setBackgroundColor(l5);
        this.f19878s0.setTextColor(l9);
        if (F4) {
            i14 = R.color.weather_config_divider_dark;
        } else {
            i14 = R.color.weather_config_divider_light;
        }
        this.f19828Q.setBackgroundColor(android.support.v4.media.session.i.l(this, i14));
        this.f19832S.setTextColor(l6);
        this.f19834T.setTextColor(l6);
        this.f19836U.setTextColor(l7);
        this.f19841X.setTextColor(l8);
        this.f19843Y.setTextColor(l8);
        this.f19845Z.setTextColor(l8);
        this.f19847a0.setTextColor(l8);
        this.f19849b0.setTextColor(l6);
        this.f19851c0.setTextColor(l7);
        this.f19853d0.setTextColor(l6);
        this.f19855e0.setTextColor(l7);
        this.f0.setTextColor(l6);
        this.f19858g0.setTextColor(l7);
        this.f19863j0.setTextColor(l6);
        this.f19866l0.setTextColor(l6);
        this.f19868m0.setTextColor(l7);
        this.f19871o0.setTextColor(l6);
        this.f19873p0.setTextColor(l7);
        this.f19875q0.setTextColor(l6);
        TextView textView = this.f19877r0;
        if (F4) {
            i15 = -855646078;
        } else {
            i15 = -5084672;
        }
        textView.setTextColor(i15);
        this.f19879t0.setTextColor(l7);
        P(this.f19837V, F4);
        P(this.f19860h0, F4);
        P(this.f19869n0, F4);
        ColorStateList valueOf = ColorStateList.valueOf(l6);
        android.support.v4.media.session.i.H(this.f19881v0, valueOf);
        android.support.v4.media.session.i.H(this.f19882w0, valueOf);
        android.support.v4.media.session.i.H(this.f19880u0, ColorStateList.valueOf(l7));
        this.f19806A0.setDarkMode(F4);
        this.f19839W.setDarkMode(F4);
        this.f19864k0.setDarkMode(F4);
        com.bumptech.glide.d.e0(this.f19807B0, F4);
        com.bumptech.glide.d.e0(this.f19808C0, F4);
        com.bumptech.glide.d.e0(this.f19809D0, F4);
        com.bumptech.glide.d.e0(this.f19810E0, F4);
        com.bumptech.glide.d.e0(this.f19811F0, F4);
        w3.P.h(this);
        int max = Math.max(0, Math.min(100, this.f19813H0.getInt("preference_liquid_glass_progress", 0)));
        if (this.f19813H0.contains("preference_liquid_glass")) {
            L5 = this.f19813H0.getBoolean("preference_liquid_glass", false);
        } else {
            L5 = com.bumptech.glide.e.L(this);
        }
        int max2 = Math.max(0, Math.min(100, this.f19813H0.getInt("preference_glass_refraction_height", 50)));
        int max3 = Math.max(0, Math.min(100, this.f19813H0.getInt("preference_glass_refraction", 62)));
        int max4 = Math.max(0, Math.min(360, this.f19813H0.getInt("preference_glass_highlight_angle", 45)));
        if (this.f19814I0 && this.f19813H0.getBoolean("preference_glass_highlight_auto_sensor", false)) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean M5 = com.bumptech.glide.e.M(this);
        if (this.f19813H0.contains("preference_realtime_liquid_glass")) {
            M5 = this.f19813H0.getBoolean("preference_realtime_liquid_glass", M5);
        }
        this.f19825O0 = this.f19813H0.getInt("preference_glass_overlay_color", -1) | (-16777216);
        int max5 = Math.max(0, Math.min(100, this.f19813H0.getInt("preference_glass_overlay_alpha", 0)));
        this.f19823N0 = L5;
        this.f19806A0.setChecked(L5);
        this.f19839W.setChecked(M5);
        this.f19807B0.setProgress(max);
        this.f19808C0.setProgress(max2);
        this.f19809D0.setProgress(max3);
        this.f19810E0.setProgress(max4);
        this.f19864k0.setChecked(z5);
        this.f19811F0.setProgress(max5);
        this.f19817K0 = true;
        this.f19812G0.setColor(this.f19825O0);
        this.f19817K0 = false;
        this.f19851c0.setText(max + "%");
        this.f19855e0.setText(max2 + "%");
        this.f19858g0.setText(max3 + "%");
        this.f19868m0.setText(max4 + "°");
        this.f19873p0.setText(max5 + "%");
        V(M5);
        W(max2, max3);
        S(z5);
        this.f19883x0.setGlassEnabled(L5);
        this.f19883x0.setIgnoreGlobalToggle(true);
        M();
        U(L5);
        final int i16 = 0;
        findViewById(R.id.row_enable_liquid_glass).setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcherios.activity.x

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ LiquidGlassConfigActivity f20096l;

            {
                this.f20096l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i16) {
                    case 0:
                        this.f20096l.f19806A0.c(!r2.f20204r);
                        return;
                    case 1:
                        LiquidGlassConfigActivity liquidGlassConfigActivity = this.f20096l;
                        if (liquidGlassConfigActivity.f19806A0.f20204r) {
                            liquidGlassConfigActivity.f19839W.c(!r2.f20204r);
                            return;
                        }
                        return;
                    default:
                        LiquidGlassConfigActivity liquidGlassConfigActivity2 = this.f20096l;
                        if (liquidGlassConfigActivity2.f19814I0 && liquidGlassConfigActivity2.f19806A0.f20204r) {
                            liquidGlassConfigActivity2.f19864k0.c(!r2.f20204r);
                            return;
                        }
                        return;
                }
            }
        });
        final int i17 = 1;
        this.f19830R.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcherios.activity.x

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ LiquidGlassConfigActivity f20096l;

            {
                this.f20096l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i17) {
                    case 0:
                        this.f20096l.f19806A0.c(!r2.f20204r);
                        return;
                    case 1:
                        LiquidGlassConfigActivity liquidGlassConfigActivity = this.f20096l;
                        if (liquidGlassConfigActivity.f19806A0.f20204r) {
                            liquidGlassConfigActivity.f19839W.c(!r2.f20204r);
                            return;
                        }
                        return;
                    default:
                        LiquidGlassConfigActivity liquidGlassConfigActivity2 = this.f20096l;
                        if (liquidGlassConfigActivity2.f19814I0 && liquidGlassConfigActivity2.f19806A0.f20204r) {
                            liquidGlassConfigActivity2.f19864k0.c(!r2.f20204r);
                            return;
                        }
                        return;
                }
            }
        });
        final int i18 = 2;
        this.f19861i0.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcherios.activity.x

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ LiquidGlassConfigActivity f20096l;

            {
                this.f20096l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i18) {
                    case 0:
                        this.f20096l.f19806A0.c(!r2.f20204r);
                        return;
                    case 1:
                        LiquidGlassConfigActivity liquidGlassConfigActivity = this.f20096l;
                        if (liquidGlassConfigActivity.f19806A0.f20204r) {
                            liquidGlassConfigActivity.f19839W.c(!r2.f20204r);
                            return;
                        }
                        return;
                    default:
                        LiquidGlassConfigActivity liquidGlassConfigActivity2 = this.f20096l;
                        if (liquidGlassConfigActivity2.f19814I0 && liquidGlassConfigActivity2.f19806A0.f20204r) {
                            liquidGlassConfigActivity2.f19864k0.c(!r2.f20204r);
                            return;
                        }
                        return;
                }
            }
        });
        NestedScrollView nestedScrollView = this.f19884y0;
        w wVar = this.f19872o1;
        nestedScrollView.addOnLayoutChangeListener(wVar);
        this.f19885z0.addOnLayoutChangeListener(wVar);
        this.f19883x0.addOnLayoutChangeListener(wVar);
        this.f19884y0.setOnScrollChangeListener(this.f19874p1);
        this.f19806A0.setOnSwitchChangeListener(new v(this, i18));
        this.f19839W.setOnSwitchChangeListener(new v(this, 3));
        this.f19807B0.setOnSeekBarChangeListener(new z(this, 0));
        this.f19808C0.setOnSeekBarChangeListener(new z(this, 1));
        this.f19809D0.setOnSeekBarChangeListener(new z(this, 2));
        this.f19864k0.setOnSwitchChangeListener(new v(this, 4));
        this.f19810E0.setOnSeekBarChangeListener(new z(this, 3));
        this.f19811F0.setOnSeekBarChangeListener(new z(this, 4));
        this.f19812G0.setOnColorChangeListener(new v(this, 5));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.f19857f1 = true;
        w3.C c6 = this.f19815J0;
        if (c6 != null) {
            c6.f();
            this.f19815J0 = null;
        }
        this.f19852c1.removeCallbacksAndMessages(null);
        this.f19848a1 = null;
        NestedScrollView nestedScrollView = this.f19884y0;
        if (nestedScrollView != null) {
            nestedScrollView.removeOnLayoutChangeListener(this.f19872o1);
            this.f19884y0.setOnScrollChangeListener((R.h) null);
        }
        View view = this.f19885z0;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.f19872o1);
        }
        LiquidGlassView liquidGlassView = this.f19883x0;
        if (liquidGlassView != null) {
            liquidGlassView.removeOnLayoutChangeListener(this.f19872o1);
            this.f19883x0.M();
        }
        ArrayList arrayList = new ArrayList(this.f19846Z0.snapshot().values());
        this.f19846Z0.evictAll();
        try {
            this.f19850b1.execute(new B3.t(12, this, arrayList));
        } catch (Throwable unused) {
        }
        this.f19850b1.shutdown();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        boolean z5;
        boolean z6;
        boolean z7;
        int i6;
        int i7;
        boolean z8;
        super.onPause();
        w3.C c6 = this.f19815J0;
        if (c6 != null) {
            c6.f();
        }
        boolean z9 = this.f19823N0;
        SwitchView switchView = this.f19806A0;
        boolean z10 = true;
        if (switchView != null && switchView.f20204r) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z9 != z5) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!this.f19819L0 && !z6) {
            return;
        }
        boolean z11 = this.f19821M0;
        this.f19819L0 = false;
        this.f19821M0 = false;
        if (switchView != null && switchView.f20204r) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.f19823N0 = z7;
        Bundle bundle = new Bundle(11);
        bundle.putBoolean("preference_liquid_glass", z7);
        if (z7) {
            bundle.putInt("preference_glass_style", 0);
        } else {
            bundle.putBoolean("preference_weather_widget_liquid_glass", false);
            bundle.putInt("preference_glass_style", 1);
            if (this.f19813H0.getInt("color_icon_style", 1) == 3) {
                bundle.putInt("color_icon_style", 1);
            }
        }
        SwitchView switchView2 = this.f19839W;
        if (switchView2 != null) {
            bundle.putBoolean("preference_realtime_liquid_glass", switchView2.f20204r);
        }
        AppCompatSeekBar appCompatSeekBar = this.f19807B0;
        if (appCompatSeekBar != null) {
            bundle.putInt("preference_liquid_glass_progress", appCompatSeekBar.getProgress());
        }
        AppCompatSeekBar appCompatSeekBar2 = this.f19808C0;
        if (appCompatSeekBar2 != null) {
            bundle.putInt("preference_glass_refraction_height", appCompatSeekBar2.getProgress());
        }
        AppCompatSeekBar appCompatSeekBar3 = this.f19809D0;
        if (appCompatSeekBar3 != null) {
            bundle.putInt("preference_glass_refraction", appCompatSeekBar3.getProgress());
        }
        AppCompatSeekBar appCompatSeekBar4 = this.f19810E0;
        if (appCompatSeekBar4 != null) {
            int progress = appCompatSeekBar4.getProgress();
            bundle.putInt("preference_glass_highlight_angle", progress);
            if (z11) {
                C1893f.f22309A = SystemClock.uptimeMillis();
                this.f19813H0.edit().putInt("preference_glass_highlight_angle", progress).putBoolean("preference_glass_highlight_auto_sensor", false).apply();
            }
        }
        SwitchView switchView3 = this.f19864k0;
        if (switchView3 != null) {
            if (this.f19814I0 && switchView3.f20204r) {
                z8 = true;
            } else {
                z8 = false;
            }
            bundle.putBoolean("preference_glass_highlight_auto_sensor", z8);
        }
        AppCompatSeekBar appCompatSeekBar5 = this.f19811F0;
        if (appCompatSeekBar5 != null) {
            i6 = appCompatSeekBar5.getProgress();
        } else {
            i6 = 0;
        }
        if (!z7 || i6 <= 0) {
            z10 = false;
        }
        if (z10) {
            i7 = this.f19825O0;
        } else {
            i7 = -1;
        }
        bundle.putInt("preference_glass_overlay_color", i7);
        if (!z10) {
            i6 = 0;
        }
        bundle.putInt("preference_glass_overlay_alpha", i6);
        w3.P.i(getApplicationContext());
        j0.c(getApplicationContext(), bundle, z11, false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        R();
    }
}
