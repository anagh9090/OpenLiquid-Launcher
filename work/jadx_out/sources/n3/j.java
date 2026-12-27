package n3;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.ads.internal.util.G;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.BlurScreenLayout;
import com.luutinhit.launcher6.C1555b0;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.Folder;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.S1;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcherios.activity.WallpaperActivity;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import d1.C1708b;
import k0.AbstractC1854a;
import m3.C1963k;
import m3.InterfaceC1961i;
import t3.C2136f;
import w3.P;
import w3.a0;
import w3.k0;

/* loaded from: classes.dex */
public final class j extends LiquidGlassView implements SharedPreferences.OnSharedPreferenceChangeListener, InterfaceC1961i {

    /* renamed from: A1, reason: collision with root package name */
    public float f23148A1;

    /* renamed from: B1, reason: collision with root package name */
    public float f23149B1;

    /* renamed from: C1, reason: collision with root package name */
    public View f23150C1;

    /* renamed from: D1, reason: collision with root package name */
    public boolean f23151D1;

    /* renamed from: E1, reason: collision with root package name */
    public boolean f23152E1;

    /* renamed from: F1, reason: collision with root package name */
    public boolean f23153F1;

    /* renamed from: G1, reason: collision with root package name */
    public int f23154G1;

    /* renamed from: H1, reason: collision with root package name */
    public int f23155H1;

    /* renamed from: I1, reason: collision with root package name */
    public int f23156I1;

    /* renamed from: J1, reason: collision with root package name */
    public int f23157J1;

    /* renamed from: K1, reason: collision with root package name */
    public ColorStateList f23158K1;
    public int L1;

    /* renamed from: M1, reason: collision with root package name */
    public int f23159M1;

    /* renamed from: N1, reason: collision with root package name */
    public int f23160N1;
    public boolean O1;

    /* renamed from: P0, reason: collision with root package name */
    public boolean f23161P0;

    /* renamed from: P1, reason: collision with root package name */
    public float f23162P1;

    /* renamed from: Q0, reason: collision with root package name */
    public final Launcher f23163Q0;

    /* renamed from: Q1, reason: collision with root package name */
    public float f23164Q1;

    /* renamed from: R0, reason: collision with root package name */
    public final k0 f23165R0;
    public float R1;

    /* renamed from: S0, reason: collision with root package name */
    public int f23166S0;

    /* renamed from: S1, reason: collision with root package name */
    public float f23167S1;

    /* renamed from: T0, reason: collision with root package name */
    public final int f23168T0;

    /* renamed from: T1, reason: collision with root package name */
    public float f23169T1;
    public int U0;

    /* renamed from: U1, reason: collision with root package name */
    public int f23170U1;

    /* renamed from: V0, reason: collision with root package name */
    public final int f23171V0;

    /* renamed from: V1, reason: collision with root package name */
    public int f23172V1;

    /* renamed from: W0, reason: collision with root package name */
    public int f23173W0;

    /* renamed from: W1, reason: collision with root package name */
    public final int[] f23174W1;

    /* renamed from: X0, reason: collision with root package name */
    public final float f23175X0;

    /* renamed from: X1, reason: collision with root package name */
    public final int[] f23176X1;

    /* renamed from: Y0, reason: collision with root package name */
    public final float f23177Y0;

    /* renamed from: Y1, reason: collision with root package name */
    public boolean f23178Y1;

    /* renamed from: Z0, reason: collision with root package name */
    public boolean f23179Z0;

    /* renamed from: Z1, reason: collision with root package name */
    public C1963k f23180Z1;

    /* renamed from: a1, reason: collision with root package name */
    public boolean f23181a1;

    /* renamed from: a2, reason: collision with root package name */
    public final G f23182a2;

    /* renamed from: b1, reason: collision with root package name */
    public final g f23183b1;
    public final B3.o b2;

    /* renamed from: c1, reason: collision with root package name */
    public final C2136f f23184c1;

    /* renamed from: c2, reason: collision with root package name */
    public final C1708b f23185c2;

    /* renamed from: d1, reason: collision with root package name */
    public final C2136f f23186d1;

    /* renamed from: d2, reason: collision with root package name */
    public i f23187d2;

    /* renamed from: e1, reason: collision with root package name */
    public final C2136f f23188e1;

    /* renamed from: f1, reason: collision with root package name */
    public final C2136f f23189f1;

    /* renamed from: g1, reason: collision with root package name */
    public GradientDrawable f23190g1;
    public ValueAnimator h1;

    /* renamed from: i1, reason: collision with root package name */
    public final d f23191i1;
    public final float j1;

    /* renamed from: k1, reason: collision with root package name */
    public boolean f23192k1;

    /* renamed from: l1, reason: collision with root package name */
    public boolean f23193l1;
    public boolean m1;

    /* renamed from: n1, reason: collision with root package name */
    public com.luutinhit.launcherios.themestudio.n f23194n1;

    /* renamed from: o1, reason: collision with root package name */
    public float f23195o1;

    /* renamed from: p1, reason: collision with root package name */
    public float f23196p1;

    /* renamed from: q1, reason: collision with root package name */
    public float f23197q1;

    /* renamed from: r1, reason: collision with root package name */
    public boolean f23198r1;

    /* renamed from: s1, reason: collision with root package name */
    public float f23199s1;

    /* renamed from: t1, reason: collision with root package name */
    public float f23200t1;

    /* renamed from: u1, reason: collision with root package name */
    public float f23201u1;

    /* renamed from: v1, reason: collision with root package name */
    public boolean f23202v1;
    public boolean w1;

    /* renamed from: x1, reason: collision with root package name */
    public boolean f23203x1;

    /* renamed from: y1, reason: collision with root package name */
    public boolean f23204y1;

    /* renamed from: z1, reason: collision with root package name */
    public float f23205z1;

    /* JADX WARN: Type inference failed for: r12v2, types: [android.widget.LinearLayout, n3.g] */
    public j(Launcher launcher, int i6, int i7) {
        super(launcher, null);
        float h6;
        this.f23161P0 = false;
        this.f23177Y0 = 1.0f;
        this.f23179Z0 = false;
        this.f23181a1 = false;
        this.f23191i1 = new d(this, 1);
        this.j1 = 0.0f;
        this.f23192k1 = false;
        this.f23193l1 = true;
        this.m1 = false;
        this.f23195o1 = 0.24f;
        this.f23196p1 = 0.22f;
        this.f23197q1 = 1.0f;
        this.f23198r1 = false;
        this.f23199s1 = -1.0f;
        this.f23200t1 = -1.0f;
        this.f23201u1 = 0.0f;
        ViewOutlineProvider cVar = new B2.c(6, this);
        this.f23202v1 = false;
        this.w1 = false;
        this.f23203x1 = true;
        this.f23204y1 = false;
        this.f23205z1 = 0.0f;
        this.f23148A1 = 0.0f;
        this.f23149B1 = 0.0f;
        this.f23151D1 = false;
        this.f23152E1 = false;
        this.f23153F1 = true;
        this.L1 = -1;
        this.O1 = true;
        this.f23162P1 = 48.0f;
        this.f23170U1 = 0;
        this.f23172V1 = 0;
        this.f23174W1 = new int[2];
        this.f23176X1 = new int[2];
        this.f23178Y1 = false;
        this.f23182a2 = new G(10, this);
        this.b2 = new B3.o(this, 5);
        this.f23185c2 = new C1708b(12, this);
        this.f23171V0 = i6;
        this.f23173W0 = i7;
        this.f23163Q0 = launcher;
        this.f23165R0 = launcher.getTinyDB();
        this.f23179Z0 = launcher.isDarkMode;
        float f6 = getResources().getDisplayMetrics().density;
        this.f23177Y0 = f6;
        this.j1 = 5.5f * f6;
        if (launcher.getDeviceProfile() != null) {
            h6 = launcher.getDeviceProfile().f17800c;
        } else {
            h6 = C1555b0.h(launcher);
        }
        this.f23175X0 = h6;
        this.f23201u1 = h6;
        if (launcher.getDeviceProfile() != null) {
            this.U0 = launcher.getDeviceProfile().f();
            this.f23166S0 = launcher.getDeviceProfile().f17776G;
        } else {
            this.U0 = getResources().getDisplayMetrics().widthPixels;
            this.f23166S0 = getResources().getDimensionPixelSize(R.dimen.app_icon_size);
        }
        this.f23168T0 = Math.max(this.f23166S0 / 6, (int) (f6 * 12.0f));
        setFocusable(true);
        setFocusableInTouchMode(true);
        setClickable(true);
        setFollowGlobalGlassStyleWhenIgnored(true);
        setCornerRadius(h6);
        setRefractionHeightFraction(0.24f);
        setRefractionAmountFraction(0.22f);
        setDepthEffect(0.9f);
        setChromaticAberration(0.35f);
        setStrokeWidthPx(launcher.getResources().getDimension(R.dimen.icon_glass_stroke_width));
        setOutlineProvider(cVar);
        setClipToOutline(true);
        DragLayer.LayoutParams layoutParams = new DragLayer.LayoutParams(i6, i7);
        layoutParams.f16730d = true;
        ((FrameLayout.LayoutParams) layoutParams).gravity = 8388659;
        setLayoutParams(layoutParams);
        ?? linearLayout = new LinearLayout(launcher);
        this.f23183b1 = linearLayout;
        linearLayout.setOrientation(1);
        this.f23183b1.setClipChildren(false);
        this.f23183b1.setClipToPadding(false);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, getResources().getDimensionPixelSize(R.dimen.shortcut_info_item_height));
        C2136f c2136f = new C2136f(launcher, this.f23179Z0, false);
        this.f23184c1 = c2136f;
        c2136f.setId(R.id.add_widget_menu);
        this.f23184c1.setText(R.string.add_widget);
        this.f23184c1.setIcon(R.drawable.ic_widget);
        final int i8 = 0;
        this.f23184c1.setOnClickListener(new View.OnClickListener(this) { // from class: n3.f

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ j f23144l;

            {
                this.f23144l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i8) {
                    case 0:
                        j jVar = this.f23144l;
                        jVar.r0();
                        jVar.postOnAnimation(new d(jVar, 0));
                        return;
                    case 1:
                        j jVar2 = this.f23144l;
                        i iVar = jVar2.f23187d2;
                        if (iVar != null) {
                            iVar.onCloseEditMenu();
                        }
                        jVar2.q0();
                        Launcher launcher2 = jVar2.f23163Q0;
                        if (launcher2 != null) {
                            launcher2.cancelShakingAnimation();
                            launcher2.openCustomizeColorAppStyle();
                            return;
                        }
                        return;
                    case 2:
                        j jVar3 = this.f23144l;
                        i iVar2 = jVar3.f23187d2;
                        if (iVar2 != null) {
                            iVar2.onCloseEditMenu();
                        }
                        jVar3.q0();
                        Launcher launcher3 = jVar3.f23163Q0;
                        if (launcher3 != null) {
                            launcher3.cancelShakingAnimation();
                            try {
                                launcher3.startActivity(new Intent(launcher3, (Class<?>) WallpaperActivity.class));
                                launcher3.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                                return;
                            } catch (Throwable th) {
                                th.getMessage();
                                return;
                            }
                        }
                        return;
                    default:
                        j jVar4 = this.f23144l;
                        i iVar3 = jVar4.f23187d2;
                        if (iVar3 != null) {
                            iVar3.onCloseEditMenu();
                        }
                        jVar4.q0();
                        Launcher launcher4 = jVar4.f23163Q0;
                        if (launcher4 != null) {
                            launcher4.cancelShakingAnimation();
                            try {
                                Intent intent = new Intent(launcher4, (Class<?>) ThemeStudioActivity.class);
                                intent.putExtra("extra_launch_source", "edit_menu");
                                launcher4.startActivity(intent);
                                launcher4.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                                return;
                            } catch (Throwable th2) {
                                th2.getMessage();
                                return;
                            }
                        }
                        return;
                }
            }
        });
        this.f23183b1.addView(this.f23184c1, layoutParams2);
        C2136f c2136f2 = new C2136f(launcher, this.f23179Z0, false);
        this.f23186d1 = c2136f2;
        c2136f2.setId(R.id.customize_color_icon_menu);
        this.f23186d1.setText(R.string.customize);
        this.f23186d1.setIcon(R.drawable.ic_customize_palette);
        final int i9 = 1;
        this.f23186d1.setOnClickListener(new View.OnClickListener(this) { // from class: n3.f

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ j f23144l;

            {
                this.f23144l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i9) {
                    case 0:
                        j jVar = this.f23144l;
                        jVar.r0();
                        jVar.postOnAnimation(new d(jVar, 0));
                        return;
                    case 1:
                        j jVar2 = this.f23144l;
                        i iVar = jVar2.f23187d2;
                        if (iVar != null) {
                            iVar.onCloseEditMenu();
                        }
                        jVar2.q0();
                        Launcher launcher2 = jVar2.f23163Q0;
                        if (launcher2 != null) {
                            launcher2.cancelShakingAnimation();
                            launcher2.openCustomizeColorAppStyle();
                            return;
                        }
                        return;
                    case 2:
                        j jVar3 = this.f23144l;
                        i iVar2 = jVar3.f23187d2;
                        if (iVar2 != null) {
                            iVar2.onCloseEditMenu();
                        }
                        jVar3.q0();
                        Launcher launcher3 = jVar3.f23163Q0;
                        if (launcher3 != null) {
                            launcher3.cancelShakingAnimation();
                            try {
                                launcher3.startActivity(new Intent(launcher3, (Class<?>) WallpaperActivity.class));
                                launcher3.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                                return;
                            } catch (Throwable th) {
                                th.getMessage();
                                return;
                            }
                        }
                        return;
                    default:
                        j jVar4 = this.f23144l;
                        i iVar3 = jVar4.f23187d2;
                        if (iVar3 != null) {
                            iVar3.onCloseEditMenu();
                        }
                        jVar4.q0();
                        Launcher launcher4 = jVar4.f23163Q0;
                        if (launcher4 != null) {
                            launcher4.cancelShakingAnimation();
                            try {
                                Intent intent = new Intent(launcher4, (Class<?>) ThemeStudioActivity.class);
                                intent.putExtra("extra_launch_source", "edit_menu");
                                launcher4.startActivity(intent);
                                launcher4.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                                return;
                            } catch (Throwable th2) {
                                th2.getMessage();
                                return;
                            }
                        }
                        return;
                }
            }
        });
        this.f23183b1.addView(this.f23186d1, layoutParams2);
        C2136f c2136f3 = new C2136f(launcher, this.f23179Z0, false);
        this.f23189f1 = c2136f3;
        c2136f3.setId(R.id.edit_wallpaper_menu);
        this.f23189f1.setText(R.string.wallpaper_button_text);
        this.f23189f1.setIcon(R.drawable.ic_edit_wallpaper);
        final int i10 = 2;
        this.f23189f1.setOnClickListener(new View.OnClickListener(this) { // from class: n3.f

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ j f23144l;

            {
                this.f23144l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        j jVar = this.f23144l;
                        jVar.r0();
                        jVar.postOnAnimation(new d(jVar, 0));
                        return;
                    case 1:
                        j jVar2 = this.f23144l;
                        i iVar = jVar2.f23187d2;
                        if (iVar != null) {
                            iVar.onCloseEditMenu();
                        }
                        jVar2.q0();
                        Launcher launcher2 = jVar2.f23163Q0;
                        if (launcher2 != null) {
                            launcher2.cancelShakingAnimation();
                            launcher2.openCustomizeColorAppStyle();
                            return;
                        }
                        return;
                    case 2:
                        j jVar3 = this.f23144l;
                        i iVar2 = jVar3.f23187d2;
                        if (iVar2 != null) {
                            iVar2.onCloseEditMenu();
                        }
                        jVar3.q0();
                        Launcher launcher3 = jVar3.f23163Q0;
                        if (launcher3 != null) {
                            launcher3.cancelShakingAnimation();
                            try {
                                launcher3.startActivity(new Intent(launcher3, (Class<?>) WallpaperActivity.class));
                                launcher3.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                                return;
                            } catch (Throwable th) {
                                th.getMessage();
                                return;
                            }
                        }
                        return;
                    default:
                        j jVar4 = this.f23144l;
                        i iVar3 = jVar4.f23187d2;
                        if (iVar3 != null) {
                            iVar3.onCloseEditMenu();
                        }
                        jVar4.q0();
                        Launcher launcher4 = jVar4.f23163Q0;
                        if (launcher4 != null) {
                            launcher4.cancelShakingAnimation();
                            try {
                                Intent intent = new Intent(launcher4, (Class<?>) ThemeStudioActivity.class);
                                intent.putExtra("extra_launch_source", "edit_menu");
                                launcher4.startActivity(intent);
                                launcher4.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                                return;
                            } catch (Throwable th2) {
                                th2.getMessage();
                                return;
                            }
                        }
                        return;
                }
            }
        });
        this.f23183b1.addView(this.f23189f1, layoutParams2);
        C2136f c2136f4 = new C2136f(launcher, this.f23179Z0, false);
        this.f23188e1 = c2136f4;
        c2136f4.setId(R.id.edit_theme_studio_menu);
        this.f23188e1.setText(R.string.theme_studio);
        this.f23188e1.setIcon(R.drawable.ic_edit_theme_studio);
        final int i11 = 3;
        this.f23188e1.setOnClickListener(new View.OnClickListener(this) { // from class: n3.f

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ j f23144l;

            {
                this.f23144l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i11) {
                    case 0:
                        j jVar = this.f23144l;
                        jVar.r0();
                        jVar.postOnAnimation(new d(jVar, 0));
                        return;
                    case 1:
                        j jVar2 = this.f23144l;
                        i iVar = jVar2.f23187d2;
                        if (iVar != null) {
                            iVar.onCloseEditMenu();
                        }
                        jVar2.q0();
                        Launcher launcher2 = jVar2.f23163Q0;
                        if (launcher2 != null) {
                            launcher2.cancelShakingAnimation();
                            launcher2.openCustomizeColorAppStyle();
                            return;
                        }
                        return;
                    case 2:
                        j jVar3 = this.f23144l;
                        i iVar2 = jVar3.f23187d2;
                        if (iVar2 != null) {
                            iVar2.onCloseEditMenu();
                        }
                        jVar3.q0();
                        Launcher launcher3 = jVar3.f23163Q0;
                        if (launcher3 != null) {
                            launcher3.cancelShakingAnimation();
                            try {
                                launcher3.startActivity(new Intent(launcher3, (Class<?>) WallpaperActivity.class));
                                launcher3.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                                return;
                            } catch (Throwable th) {
                                th.getMessage();
                                return;
                            }
                        }
                        return;
                    default:
                        j jVar4 = this.f23144l;
                        i iVar3 = jVar4.f23187d2;
                        if (iVar3 != null) {
                            iVar3.onCloseEditMenu();
                        }
                        jVar4.q0();
                        Launcher launcher4 = jVar4.f23163Q0;
                        if (launcher4 != null) {
                            launcher4.cancelShakingAnimation();
                            try {
                                Intent intent = new Intent(launcher4, (Class<?>) ThemeStudioActivity.class);
                                intent.putExtra("extra_launch_source", "edit_menu");
                                launcher4.startActivity(intent);
                                launcher4.overridePendingTransition(R.anim.right_to_left, R.anim.right_to_left_exit);
                                return;
                            } catch (Throwable th2) {
                                th2.getMessage();
                                return;
                            }
                        }
                        return;
                }
            }
        });
        this.f23183b1.addView(this.f23188e1, layoutParams2);
        addView(this.f23183b1, new FrameLayout.LayoutParams(-1, -2));
        m0();
    }

    public static void i0(j jVar, ValueAnimator valueAnimator) {
        float z02;
        float f6;
        jVar.getClass();
        float f7 = 0.0f;
        float max = Math.max(0.0f, Math.min(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
        if (max < 0.27f) {
            jVar.f23202v1 = false;
            jVar.f23205z1 = 0.0f;
            jVar.f23193l1 = false;
            if (jVar.getVisibility() != 0) {
                jVar.setVisibility(0);
            }
            if (jVar.getAlpha() != 0.0f) {
                jVar.setAlpha(0.0f);
            }
            if (jVar.f23150C1 != null) {
                if (max <= 0.1f) {
                    f6 = (((float) Math.sin((max / 0.1f) * 3.141592653589793d * 0.5d)) * 0.100000024f) + 1.0f;
                    z02 = 1.0f;
                } else {
                    float y02 = y0((max - 0.1f) / Math.max(1.0E-4f, 0.17000002f), 1.85f);
                    z02 = 1.0f - z0(0.0f, 0.55f, y02);
                    f7 = y02;
                    f6 = ((-0.100000024f) * y02) + 1.1f;
                }
                if (jVar.f23150C1.getVisibility() != 0) {
                    jVar.f23150C1.setVisibility(0);
                }
                if (jVar.f23150C1.getAlpha() != 1.0f) {
                    jVar.f23150C1.setAlpha(1.0f);
                }
                jVar.setAnchorContentAlpha(z02);
                jVar.k0(f7, f6);
                return;
            }
            return;
        }
        jVar.f23202v1 = true;
        jVar.u0();
        float max2 = (max - 0.27f) / Math.max(1.0E-4f, 0.73f);
        float y03 = 1.0f - y0(1.0f - max2, 2.8f);
        jVar.f23205z1 = y03;
        if (max2 > 0.45f && max2 < 1.0f) {
            float sin = (float) Math.sin(((max2 - 0.45f) / 0.55f) * 3.141592653589793d);
            f7 = 0.035f * sin * sin;
        }
        float f8 = y03 + f7;
        float y04 = y0(y03, 1.14f) + f7;
        if (jVar.getVisibility() != 0) {
            jVar.setVisibility(0);
        }
        if (jVar.getAlpha() != 1.0f) {
            jVar.setAlpha(1.0f);
        }
        jVar.l0(y03, y04, f8);
    }

    public static void j0(j jVar, ValueAnimator valueAnimator) {
        jVar.getClass();
        float f6 = 1.0f;
        float max = Math.max(0.0f, Math.min(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
        boolean v02 = jVar.v0();
        if (!jVar.f23203x1) {
            jVar.f23193l1 = false;
            if (jVar.getAlpha() != 0.0f) {
                jVar.setAlpha(0.0f);
            }
            if (jVar.getVisibility() != 4) {
                jVar.setVisibility(4);
            }
            View view = jVar.f23150C1;
            if (view != null) {
                if (!v02) {
                    if (view.getVisibility() != 8) {
                        jVar.f23150C1.setVisibility(8);
                        return;
                    }
                    return;
                }
                float y02 = (1.0f - (1.0f - y0(1.0f - max, 2.8f))) * jVar.f23149B1;
                float z02 = 1.0f - z0(0.0f, 0.65f, y02);
                if (jVar.f23150C1.getVisibility() != 0) {
                    jVar.f23150C1.setVisibility(0);
                }
                if (jVar.f23150C1.getAlpha() != 1.0f) {
                    jVar.f23150C1.setAlpha(1.0f);
                }
                jVar.f23150C1.setClickable(jVar.f23153F1);
                jVar.setAnchorContentAlpha(z02);
                jVar.k0(y02, 1.0f);
                return;
            }
            return;
        }
        if (max < 0.4f) {
            jVar.f23202v1 = true;
            jVar.u0();
            float f7 = max / 0.4f;
            float max2 = Math.max(0.0f, Math.min(1.0f, 1.0f - (((0.3f * f7) * f7) + (0.7f * f7))));
            jVar.f23205z1 = max2;
            float y03 = y0(max2, 1.14f);
            if (jVar.getVisibility() != 0) {
                jVar.setVisibility(0);
            }
            if (!v02) {
                f6 = z0(0.0f, 0.25f, max2);
            }
            if (jVar.getAlpha() != f6) {
                jVar.setAlpha(f6);
            }
            jVar.l0(max2, y03, max2);
            return;
        }
        jVar.f23202v1 = false;
        jVar.f23205z1 = 0.0f;
        jVar.f23193l1 = false;
        if (jVar.getAlpha() != 0.0f) {
            jVar.setAlpha(0.0f);
        }
        if (jVar.getVisibility() != 4) {
            jVar.setVisibility(4);
        }
        if (!jVar.f23204y1) {
            jVar.f23204y1 = true;
            jVar.p0();
        }
        View view2 = jVar.f23150C1;
        if (view2 != null) {
            if (!v02) {
                if (view2.getVisibility() != 8) {
                    jVar.f23150C1.setVisibility(8);
                    return;
                }
                return;
            }
            float y04 = 1.0f - y0(1.0f - ((max - 0.4f) / Math.max(1.0E-4f, 0.6f)), 2.8f);
            float max3 = Math.max(0.0f, Math.min(1.0f, 1.0f - y04));
            float z03 = z0(0.16f, 0.72f, y04);
            if (jVar.f23150C1.getVisibility() != 0) {
                jVar.f23150C1.setVisibility(0);
            }
            if (jVar.f23150C1.getAlpha() != 1.0f) {
                jVar.f23150C1.setAlpha(1.0f);
            }
            jVar.f23150C1.setClickable(jVar.f23153F1);
            jVar.setAnchorContentAlpha(z03);
            jVar.k0(max3, 1.0f);
        }
    }

    private void setAnchorContentAlpha(float f6) {
        ColorStateList colorStateList;
        if (this.f23150C1 != null) {
            float max = Math.max(0.0f, Math.min(1.0f, f6));
            View view = this.f23150C1;
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    viewGroup.getChildAt(i6).setAlpha(max);
                }
                return;
            }
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                if (max >= 0.995f && (colorStateList = this.f23158K1) != null) {
                    textView.setTextColor(colorStateList);
                } else {
                    textView.setTextColor((Math.round(Color.alpha(this.L1) * max) << 24) | (this.L1 & 16777215));
                }
            }
        }
    }

    public static float y0(float f6, float f7) {
        if (f6 <= 0.0f) {
            return 0.0f;
        }
        if (f6 >= 1.0f) {
            return 1.0f;
        }
        return (float) Math.pow(f6, f7);
    }

    public static float z0(float f6, float f7, float f8) {
        float max = Math.max(0.0f, Math.min(1.0f, (f8 - f6) / (f7 - f6)));
        return AbstractC1854a.j(max, 2.0f, 3.0f, max * max);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final boolean E() {
        return false;
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!this.f23193l1) {
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void draw(Canvas canvas) {
        if (this.f23178Y1) {
            return;
        }
        super.draw(canvas);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f23193l1;
    }

    public final void k0(float f6, float f7) {
        float f8;
        int i6;
        int i7;
        if (this.f23150C1 != null) {
            float max = Math.max(0.0f, Math.min(1.0f, f6));
            this.f23148A1 = max;
            if (this.f23151D1) {
                int i8 = this.f23156I1;
                int i9 = this.f23154G1;
                float f9 = i8 - i9;
                int i10 = this.f23157J1;
                int i11 = this.f23155H1;
                float f10 = i10 - i11;
                if (max <= 0.001f) {
                    i7 = Math.max(4, i8 - i9);
                    f8 = 1.0f;
                    i6 = Math.max(4, i10 - i11);
                    this.f23152E1 = false;
                } else {
                    f8 = 1.0f;
                    float f11 = (i9 + i8) * 0.5f;
                    int max2 = Math.max(4, Math.round(((this.f23162P1 - f9) * y0(max, 0.84f)) + f9));
                    int max3 = Math.max(4, Math.round(((this.f23162P1 - f10) * max) + f10));
                    int round = Math.round(f11 - (max2 * 0.5f));
                    i11 = Math.round(((i11 + i10) * 0.5f) - (max3 * 0.5f));
                    i8 = round + max2;
                    i10 = i11 + max3;
                    this.f23152E1 = true;
                    i6 = max3;
                    i7 = max2;
                    i9 = round;
                }
                if (this.f23150C1.getLeft() != i9 || this.f23150C1.getTop() != i11 || this.f23150C1.getRight() != i8 || this.f23150C1.getBottom() != i10) {
                    this.f23150C1.layout(i9, i11, i8, i10);
                }
                float f12 = i7;
                float f13 = f12 * 0.5f;
                this.f23150C1.setPivotX(f13);
                float f14 = i6;
                float f15 = f14 * 0.5f;
                this.f23150C1.setPivotY(f15);
                View view = this.f23150C1;
                if (view instanceof LiquidGlassView) {
                    LiquidGlassView liquidGlassView = (LiquidGlassView) view;
                    if (liquidGlassView.B()) {
                        if (max <= 0.001f && Math.abs(f7 - f8) <= 0.001f) {
                            liquidGlassView.q();
                        } else {
                            int[] iArr = this.f23174W1;
                            float f16 = (f9 - f12) * 0.5f;
                            float f17 = f8 - f7;
                            liquidGlassView.c0((f13 * f17) + f16 + this.f23159M1 + iArr[0], (f15 * f17) + ((f10 - f14) * 0.5f) + this.f23160N1 + iArr[1], f7, f7);
                        }
                    }
                }
            }
            if (this.f23150C1.getScaleX() != f7) {
                this.f23150C1.setScaleX(f7);
            }
            if (this.f23150C1.getScaleY() != f7) {
                this.f23150C1.setScaleY(f7);
            }
            this.f23150C1.invalidate();
            Object parent = this.f23150C1.getParent();
            if (parent instanceof View) {
                ((View) parent).invalidate();
            }
        }
    }

    public final void l0(float f6, float f7, float f8) {
        int i6;
        boolean z5;
        boolean z6;
        int i7 = this.f23171V0;
        if (i7 > 0 && (i6 = this.f23173W0) > 0) {
            int i8 = this.f23170U1;
            int i9 = this.f23172V1;
            float f9 = i9;
            float f10 = i9 + i6;
            float f11 = this.f23164Q1;
            float a6 = a0.a(i8, f11, f7, f11);
            float f12 = this.R1;
            float a7 = a0.a(f9, f12, f8, f12);
            float f13 = this.f23167S1;
            float a8 = a0.a(i8 + i7, f13, f7, f13);
            float f14 = this.f23169T1;
            float a9 = a0.a(f10, f14, f8, f14);
            float max = Math.max(4.0f, a8 - a6);
            float max2 = Math.max(4.0f, a9 - a7);
            float f15 = i7;
            float max3 = Math.max(0.05f, max / f15);
            float max4 = Math.max(0.05f, max2 / this.f23173W0);
            setPivotX(0.0f);
            setPivotY(0.0f);
            setScaleX(max3);
            setScaleY(max4);
            setTranslationX(a6 - this.f23170U1);
            setTranslationY(a7 - this.f23172V1);
            float min = Math.min(max, max2) * 0.5f;
            float c6 = m3.n.c(Math.min(min, Math.max(0.0f, ((this.f23175X0 - min) * z0(0.28f, 0.9f, f6)) + min)), max3, max4, f15, this.f23173W0);
            float d6 = m3.n.d(this.f23197q1, max3, max4, 1.65f);
            boolean z7 = true;
            if (Math.abs(c6 - this.f23199s1) > 0.5f) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (Math.abs(d6 - this.f23200t1) > 0.25f) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z5) {
                this.f23201u1 = c6;
                invalidateOutline();
            }
            if (B()) {
                int[] iArr = this.f23174W1;
                float f16 = iArr[0] + a6;
                float f17 = iArr[1] + a7;
                if (!z5 && !z6) {
                    c0(f16, f17, max3, max4);
                } else {
                    this.f23199s1 = c6;
                    this.f23200t1 = d6;
                    T(c6, this.f23195o1, this.f23196p1, d6);
                    Y(f16, f17, max3, max4);
                }
            } else {
                if (z5) {
                    this.f23199s1 = c6;
                    if (getBackground() == null) {
                        setCornerRadius(c6);
                    } else {
                        GradientDrawable gradientDrawable = this.f23190g1;
                        if (gradientDrawable != null) {
                            gradientDrawable.setCornerRadius(c6);
                            this.f23190g1.setBounds(0, 0, i7, this.f23173W0);
                        }
                    }
                }
                invalidate();
            }
            float z02 = z0(0.26f, 0.86f, f6);
            if (z02 <= 0.002f) {
                z7 = false;
            }
            this.f23193l1 = z7;
            g gVar = this.f23183b1;
            if (gVar != null) {
                if (z7) {
                    float a10 = (m3.n.a(f7, 0.0f, 1.03f) * 0.22f) + 0.78f;
                    this.f23183b1.setScaleX(a10 / max3);
                    this.f23183b1.setScaleY(a10 / max4);
                    if (this.f23183b1.getAlpha() != z02) {
                        this.f23183b1.setAlpha(z02);
                        return;
                    }
                    return;
                }
                if (gVar.getAlpha() != 0.0f) {
                    this.f23183b1.setAlpha(0.0f);
                }
            }
        }
    }

    public final void m0() {
        int i6;
        int i7;
        Launcher launcher;
        int max;
        int i8;
        float f6 = 0.0f;
        if (Launcher.isUseLiquidGlass) {
            setFollowGlobalGlassStyleWhenIgnored(true);
            setGlassEnabled(true);
            setCornerRadius(this.f23175X0);
            setBackdropManager(null);
            setBackground(null);
            setElevation(0.0f);
            L();
            if (this.f23180Z1 != null && (launcher = this.f23163Q0) != null && launcher.getDragLayer() != null) {
                DragLayer dragLayer = this.f23163Q0.getDragLayer();
                Launcher launcher2 = this.f23163Q0;
                if (launcher2 != null && launcher2.getBlurWallpaperProvider() != null) {
                    f6 = launcher2.getBlurWallpaperProvider().j();
                }
                this.f23180Z1.f22881i = w0();
                if (dragLayer.getWidth() > 0 && dragLayer.getHeight() > 0) {
                    C1963k c1963k = this.f23180Z1;
                    int width = dragLayer.getWidth();
                    int height = dragLayer.getHeight();
                    if (f6 <= 0.5f) {
                        i8 = Math.max(2, (int) Math.ceil(Math.min(width, height) / 420.0f));
                    } else {
                        i8 = 4;
                    }
                    c1963k.getClass();
                    c1963k.f22869F = Math.max(1, Math.min(8, i8));
                }
                C1963k c1963k2 = this.f23180Z1;
                if (f6 <= 0.5f) {
                    max = 0;
                } else {
                    max = Math.max(1, Math.min(25, Math.round(f6 / 4.0f)));
                }
                c1963k2.getClass();
                c1963k2.f22868E = Math.max(0, Math.min(25, max));
                if (this.f23161P0 && B()) {
                    this.f23180Z1.c();
                }
            }
        } else {
            setGlassEnabled(false);
            setCornerRadius(this.f23175X0);
            if (this.f23190g1 == null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                this.f23190g1 = gradientDrawable;
                gradientDrawable.setShape(0);
            }
            this.f23190g1.setCornerRadius(this.f23175X0);
            Context context = getContext();
            if (this.f23179Z0) {
                i6 = R.color.edit_menu_bg_dark;
            } else {
                i6 = R.color.edit_menu_bg_light;
            }
            int l2 = android.support.v4.media.session.i.l(context, i6);
            if (this.f23179Z0) {
                i7 = 654311423;
            } else {
                i7 = 369098752;
            }
            this.f23190g1.setColor(l2);
            this.f23190g1.setStroke(Math.max(1, Math.round(this.f23177Y0 * 0.5f)), i7);
            setBackground(this.f23190g1);
            if (Build.VERSION.SDK_INT >= 31) {
                f6 = this.f23177Y0 * 10.0f;
            }
            setElevation(f6);
        }
        C2136f c2136f = this.f23184c1;
        if (c2136f != null) {
            c2136f.setDarkMode(this.f23179Z0);
        }
        C2136f c2136f2 = this.f23186d1;
        if (c2136f2 != null) {
            c2136f2.setDarkMode(this.f23179Z0);
        }
        C2136f c2136f3 = this.f23188e1;
        if (c2136f3 != null) {
            c2136f3.setDarkMode(this.f23179Z0);
        }
        C2136f c2136f4 = this.f23189f1;
        if (c2136f4 != null) {
            c2136f4.setDarkMode(this.f23179Z0);
        }
        if (!this.f23192k1) {
            this.f23201u1 = this.f23175X0;
            invalidateOutline();
        }
        invalidate();
    }

    public final void n0() {
        if (this.f23192k1) {
            return;
        }
        this.f23192k1 = true;
        this.f23195o1 = getRefractionHeightFraction();
        this.f23196p1 = getRefractionAmountFraction();
        this.f23197q1 = getStrokeWidthPx();
        this.f23198r1 = true;
        this.f23199s1 = -1.0f;
        this.f23200t1 = -1.0f;
    }

    public final void o0() {
        com.luutinhit.launcherios.themestudio.n nVar = this.f23194n1;
        if (nVar != null) {
            removeCallbacks(nVar);
            this.f23194n1 = null;
        }
        ValueAnimator valueAnimator = this.h1;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h1.cancel();
            this.h1 = null;
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        k0 k0Var = this.f23165R0;
        if (k0Var != null && !this.f23181a1) {
            k0Var.k(this);
            this.f23181a1 = true;
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f23191i1);
        k0 k0Var = this.f23165R0;
        if (k0Var != null && this.f23181a1) {
            k0Var.l(this);
            this.f23181a1 = false;
        }
        o0();
        this.f23202v1 = false;
        this.w1 = false;
        this.f23204y1 = false;
        t0();
        this.f23193l1 = true;
        g gVar = this.f23183b1;
        if (gVar != null) {
            gVar.setScaleX(1.0f);
            this.f23183b1.setScaleY(1.0f);
            this.f23183b1.setAlpha(1.0f);
        }
        x0();
        p0();
        super.onDetachedFromWindow();
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10;
        g gVar = this.f23183b1;
        if (gVar != null && gVar.getVisibility() != 8) {
            int measuredWidth = this.f23183b1.getMeasuredWidth();
            int measuredHeight = this.f23183b1.getMeasuredHeight();
            int i11 = i8 - i6;
            if (this.O1) {
                i10 = 0;
            } else {
                i10 = i11 - measuredWidth;
            }
            this.f23183b1.layout(i10, 0, measuredWidth + i10, measuredHeight);
        }
        Z(z5);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        int size = View.MeasureSpec.getSize(i6);
        int mode = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i7);
        int i8 = this.f23171V0;
        if (i8 <= 0) {
            i8 = size;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.shortcut_info_item_height) * 4;
        this.f23173W0 = dimensionPixelSize;
        g gVar = this.f23183b1;
        if (gVar != null && gVar.getVisibility() != 8) {
            this.f23183b1.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(dimensionPixelSize, 1073741824));
        }
        if (mode != 1073741824) {
            size = View.resolveSize(i8, i6);
        }
        if (mode2 != 1073741824) {
            size2 = View.resolveSize(dimensionPixelSize, i7);
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        k0 k0Var;
        if ("dark_mode".equals(str) && (k0Var = this.f23165R0) != null) {
            setDarkMode(k0Var.b("dark_mode"));
        }
    }

    public final void p0() {
        DragLayer dragLayer;
        removeCallbacks(this.f23182a2);
        C1963k c1963k = this.f23180Z1;
        Folder folder = null;
        if (c1963k != null) {
            c1963k.a();
            this.f23180Z1 = null;
        }
        setLiveBackdropSource(null);
        q();
        if (getBackdropManager() != null) {
            setBackdropManager(null);
        }
        setBackdropBitmap(null);
        Launcher launcher = this.f23163Q0;
        if (launcher != null && (dragLayer = launcher.getDragLayer()) != null && dragLayer.isBackdropTarget(this)) {
            if (launcher.getWorkspace() != null) {
                folder = launcher.getWorkspace().getOpenFolder();
            }
            if (folder != null && folder.isAttachedToWindow()) {
                folder.a0();
            }
            if (dragLayer.isBackdropTarget(this)) {
                dragLayer.setOverlayBackdropCapture(this, null, true, false, null);
            }
        }
    }

    public final void q0() {
        try {
            removeCallbacks(this.f23191i1);
            o0();
            this.f23202v1 = false;
            this.w1 = false;
            this.f23203x1 = true;
            this.f23204y1 = false;
            this.f23205z1 = 0.0f;
            this.f23148A1 = 0.0f;
            x0();
            this.f23150C1 = null;
            setMotionLodEnabled(false);
            t0();
            this.f23193l1 = true;
            g gVar = this.f23183b1;
            if (gVar != null) {
                gVar.setScaleX(1.0f);
                this.f23183b1.setScaleY(1.0f);
                this.f23183b1.setAlpha(1.0f);
            }
            p0();
            Launcher launcher = this.f23163Q0;
            if (launcher != null && launcher.getDragLayer() != null && getParent() != null) {
                launcher.getDragLayer().removeView(this);
            }
            setVisibility(0);
            setAlpha(1.0f);
            this.f23161P0 = false;
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void r0() {
        long max;
        ValueAnimator valueAnimator;
        int i6 = 1;
        try {
            removeCallbacks(this.f23191i1);
            i iVar = this.f23187d2;
            if (iVar != null) {
                iVar.onCloseEditMenu();
            }
            View view = this.f23150C1;
            if (view != null) {
                view.animate().cancel();
            }
            if (!this.f23161P0 && getParent() == null) {
                x0();
                return;
            }
            if (!this.w1 || (valueAnimator = this.h1) == null || !valueAnimator.isRunning()) {
                o0();
                Launcher launcher = this.f23163Q0;
                if (launcher != null && launcher.getDragLayer() != null) {
                    launcher.getDragLayer().getLocationOnScreen(this.f23174W1);
                }
                boolean B5 = B();
                boolean z5 = !B5;
                if (!B5) {
                    S1.e(2, this);
                } else {
                    setMotionLodEnabled(true);
                }
                n0();
                this.w1 = true;
                this.f23204y1 = false;
                float f6 = 0.0f;
                if (this.f23202v1) {
                    this.f23203x1 = true;
                    f6 = 0.4f * Math.max(0.0f, Math.min(1.0f, 1.0f - this.f23205z1));
                    max = Math.max(1L, Math.round((1.0f - f6) * 500.0f));
                } else {
                    this.f23203x1 = false;
                    this.f23149B1 = this.f23148A1;
                    max = Math.max(1L, Math.round(Math.max(0.25f, r3) * 300.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f6, 1.0f);
                ofFloat.setDuration(max);
                ofFloat.setInterpolator(null);
                ofFloat.addUpdateListener(new e(this, 0));
                ofFloat.addListener(new h(this, z5, i6));
                this.h1 = ofFloat;
                ofFloat.start();
            }
        } catch (Throwable th) {
            th.getMessage();
            q0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s0(int i6, int i7) {
        float f6;
        int i8;
        int max;
        int width;
        int height;
        Bitmap bitmap;
        C1963k c1963k;
        View view;
        View[] viewArr;
        this.f23170U1 = i6;
        this.f23172V1 = i7;
        m0();
        Launcher launcher = this.f23163Q0;
        if (launcher != null) {
            DragLayer dragLayer = launcher.getDragLayer();
            if (dragLayer != null) {
                dragLayer.getLocationOnScreen(this.f23174W1);
            }
            if (Launcher.isUseLiquidGlass) {
                setBackdropManager(null);
                if (B()) {
                    if (!P.f()) {
                        setLiveBackdropSource(null);
                        C1963k c1963k2 = this.f23180Z1;
                        if (c1963k2 != null) {
                            c1963k2.a();
                            this.f23180Z1 = null;
                        }
                        if (this.f23163Q0.getLiquidGlassBackdropManager() != null) {
                            setBackdropManager(this.f23163Q0.getLiquidGlassBackdropManager());
                            return;
                        }
                        return;
                    }
                    if (Build.VERSION.SDK_INT >= 33 && dragLayer != null) {
                        dragLayer.setOverlayBackdropCapture(this, null, false, true, this.b2);
                        setLiveBackdropSource(this.f23185c2);
                        return;
                    }
                    if (dragLayer != null && dragLayer.getWidth() > 0 && dragLayer.getHeight() > 0) {
                        Launcher launcher2 = this.f23163Q0;
                        if (launcher2 != null && launcher2.getBlurWallpaperProvider() != null) {
                            f6 = launcher2.getBlurWallpaperProvider().j();
                        } else {
                            f6 = 0.0f;
                        }
                        int width2 = dragLayer.getWidth();
                        int height2 = dragLayer.getHeight();
                        if (f6 <= 0.5f) {
                            i8 = Math.max(2, (int) Math.ceil(Math.min(width2, height2) / 420.0f));
                        } else {
                            i8 = 4;
                        }
                        if (f6 <= 0.5f) {
                            max = 0;
                        } else {
                            max = Math.max(1, Math.min(25, Math.round(f6 / 4.0f)));
                        }
                        Bitmap w02 = w0();
                        Bitmap m5 = BlurScreenLayout.m(dragLayer, this, this.f23150C1, w02, f6);
                        if (m5 != null && !m5.isRecycled()) {
                            int[] iArr = this.f23174W1;
                            R(m5, iArr[0], iArr[1], true, dragLayer.getWidth(), dragLayer.getHeight());
                        } else if (w02 != null && !w02.isRecycled()) {
                            if (this.f23163Q0.getBlurWallpaperProvider() != null) {
                                width = this.f23163Q0.getBlurWallpaperProvider().m();
                            } else {
                                width = dragLayer.getWidth();
                            }
                            int i9 = width;
                            if (this.f23163Q0.getBlurWallpaperProvider() != null) {
                                height = this.f23163Q0.getBlurWallpaperProvider().l();
                            } else {
                                height = dragLayer.getHeight();
                            }
                            int i10 = height;
                            bitmap = w02;
                            R(bitmap, 0, 0, false, i9, i10);
                            c1963k = this.f23180Z1;
                            if (c1963k != null) {
                                c1963k.a();
                                this.f23180Z1 = null;
                            }
                            view = this.f23150C1;
                            if (view == null) {
                                viewArr = new View[]{this, view};
                            } else {
                                viewArr = new View[]{this};
                            }
                            C1963k c1963k3 = new C1963k(this, dragLayer, bitmap, viewArr);
                            this.f23180Z1 = c1963k3;
                            c1963k3.f22867D = true;
                            c1963k3.f22869F = Math.max(1, Math.min(8, i8));
                            C1963k c1963k4 = this.f23180Z1;
                            c1963k4.getClass();
                            c1963k4.f22868E = Math.max(0, Math.min(25, max));
                            removeCallbacks(this.f23182a2);
                            postDelayed(this.f23182a2, 50L);
                        }
                        bitmap = w02;
                        c1963k = this.f23180Z1;
                        if (c1963k != null) {
                        }
                        view = this.f23150C1;
                        if (view == null) {
                        }
                        C1963k c1963k32 = new C1963k(this, dragLayer, bitmap, viewArr);
                        this.f23180Z1 = c1963k32;
                        c1963k32.f22867D = true;
                        c1963k32.f22869F = Math.max(1, Math.min(8, i8));
                        C1963k c1963k42 = this.f23180Z1;
                        c1963k42.getClass();
                        c1963k42.f22868E = Math.max(0, Math.min(25, max));
                        removeCallbacks(this.f23182a2);
                        postDelayed(this.f23182a2, 50L);
                    }
                }
            }
        }
    }

    public void setDarkMode(boolean z5) {
        if (this.f23179Z0 == z5) {
            m0();
        } else {
            this.f23179Z0 = z5;
            m0();
        }
    }

    public void setOnListenerEditMenu(i iVar) {
        this.f23187d2 = iVar;
    }

    @Override // m3.InterfaceC1961i
    public void setSuppressDrawForCapture(boolean z5) {
        this.f23178Y1 = z5;
    }

    public final void t0() {
        int i6;
        this.f23192k1 = false;
        this.f23199s1 = -1.0f;
        this.f23200t1 = -1.0f;
        setPivotX(0.0f);
        setPivotY(0.0f);
        setScaleX(1.0f);
        setScaleY(1.0f);
        setTranslationX(0.0f);
        setTranslationY(0.0f);
        float f6 = this.f23175X0;
        this.f23201u1 = f6;
        invalidateOutline();
        if (B()) {
            if (this.f23198r1) {
                T(f6, this.f23195o1, this.f23196p1, this.f23197q1);
                return;
            } else {
                setCornerRadius(f6);
                return;
            }
        }
        GradientDrawable gradientDrawable = this.f23190g1;
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadius(f6);
            int i7 = this.f23171V0;
            if (i7 > 0 && (i6 = this.f23173W0) > 0) {
                this.f23190g1.setBounds(0, 0, i7, i6);
            }
        }
    }

    public final void u0() {
        if (this.f23150C1 != null) {
            if (!v0()) {
                if (this.f23150C1.getVisibility() != 8) {
                    this.f23150C1.setVisibility(8);
                }
                if (this.f23150C1.isClickable()) {
                    this.f23150C1.setClickable(false);
                    return;
                }
                return;
            }
            if (this.f23150C1.getVisibility() != 0) {
                this.f23150C1.setVisibility(0);
            }
            if (this.f23150C1.getAlpha() != 0.0f) {
                this.f23150C1.setAlpha(0.0f);
            }
            if (this.f23150C1.isClickable()) {
                this.f23150C1.setClickable(false);
            }
        }
    }

    public final boolean v0() {
        Launcher launcher = this.f23163Q0;
        if (launcher != null && !launcher.isShaking()) {
            return false;
        }
        return true;
    }

    public final Bitmap w0() {
        Launcher launcher = this.f23163Q0;
        if (launcher == null) {
            return null;
        }
        Bitmap blurGlassWallpaper = launcher.getBlurGlassWallpaper();
        if (blurGlassWallpaper != null && !blurGlassWallpaper.isRecycled()) {
            return blurGlassWallpaper;
        }
        if (this.f23163Q0.getBlurWallpaperProvider() == null) {
            return null;
        }
        return this.f23163Q0.getBlurWallpaperProvider().g;
    }

    public final void x0() {
        View view = this.f23150C1;
        if (view != null) {
            view.animate().cancel();
            int i6 = 0;
            if (this.f23151D1 && this.f23152E1) {
                this.f23150C1.layout(this.f23154G1, this.f23155H1, this.f23156I1, this.f23157J1);
                this.f23150C1.setPivotX((this.f23156I1 - this.f23154G1) * 0.5f);
                this.f23150C1.setPivotY((this.f23157J1 - this.f23155H1) * 0.5f);
                this.f23152E1 = false;
            }
            View view2 = this.f23150C1;
            if (view2 instanceof LiquidGlassView) {
                ((LiquidGlassView) view2).q();
            }
            this.f23151D1 = false;
            this.f23150C1.setClickable(this.f23153F1);
            setAnchorContentAlpha(1.0f);
            this.f23158K1 = null;
            if (!v0()) {
                i6 = 8;
            }
            if (this.f23150C1.getVisibility() != i6) {
                this.f23150C1.setVisibility(i6);
            }
            if (this.f23150C1.getAlpha() != 1.0f) {
                this.f23150C1.setAlpha(1.0f);
            }
            if (this.f23150C1.getScaleX() != 1.0f) {
                this.f23150C1.setScaleX(1.0f);
            }
            if (this.f23150C1.getScaleY() != 1.0f) {
                this.f23150C1.setScaleY(1.0f);
            }
            if (this.f23150C1.getTranslationX() != 0.0f) {
                this.f23150C1.setTranslationX(0.0f);
            }
            if (this.f23150C1.getTranslationY() != 0.0f) {
                this.f23150C1.setTranslationY(0.0f);
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final boolean z() {
        return false;
    }
}
