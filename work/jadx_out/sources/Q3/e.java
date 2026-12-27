package Q3;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import com.luutinhit.launcherios.themestudio.ui.GlassSurfaceView;
import java.util.ArrayList;
import m3.C1957e;
import m3.w;
import w3.C;
import w3.G;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: B, reason: collision with root package name */
    public static final int[] f2730B = {0, 1, 2};

    /* renamed from: C, reason: collision with root package name */
    public static final int[] f2731C = {R.string.theme_studio_glass_liquid, R.string.theme_studio_glass_blur, R.string.theme_studio_glass_transparent};

    /* renamed from: D, reason: collision with root package name */
    public static final int[] f2732D = {0, 1, 2, 3, 4, 5, 6, 7, 8};

    /* renamed from: E, reason: collision with root package name */
    public static final int[] f2733E = {R.string.theme_studio_effect_none, R.string.theme_studio_effect_snow, R.string.theme_studio_effect_glossy, R.string.theme_studio_effect_santa, R.string.theme_studio_effect_lunar, R.string.theme_studio_effect_autumn, R.string.theme_studio_effect_rain, R.string.theme_studio_effect_neon, R.string.theme_studio_effect_halloween};

    /* renamed from: A, reason: collision with root package name */
    public boolean f2734A;

    /* renamed from: a, reason: collision with root package name */
    public final ThemeStudioActivity f2735a;

    /* renamed from: b, reason: collision with root package name */
    public final P3.n f2736b;

    /* renamed from: c, reason: collision with root package name */
    public final LinearLayout f2737c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f2738d;
    public final R3.g[] e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView[] f2739f;
    public final R3.g[] g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView[] f2740h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView[] f2741i;

    /* renamed from: j, reason: collision with root package name */
    public final Bitmap[] f2742j;

    /* renamed from: k, reason: collision with root package name */
    public final GlassSurfaceView f2743k;

    /* renamed from: l, reason: collision with root package name */
    public final R3.b f2744l;

    /* renamed from: m, reason: collision with root package name */
    public final GlassSurfaceView f2745m;

    /* renamed from: n, reason: collision with root package name */
    public final R3.b f2746n;

    /* renamed from: o, reason: collision with root package name */
    public final R3.b f2747o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f2748p;

    /* renamed from: q, reason: collision with root package name */
    public final GlassSurfaceView f2749q;

    /* renamed from: r, reason: collision with root package name */
    public final R3.b f2750r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f2751s;

    /* renamed from: t, reason: collision with root package name */
    public final LinearLayout f2752t;

    /* renamed from: u, reason: collision with root package name */
    public final TextView f2753u;

    /* renamed from: v, reason: collision with root package name */
    public final GradientDrawable f2754v;

    /* renamed from: w, reason: collision with root package name */
    public final TextView f2755w;

    /* renamed from: x, reason: collision with root package name */
    public ValueAnimator f2756x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f2757y;

    /* renamed from: z, reason: collision with root package name */
    public ValueAnimator f2758z;

    public e(ThemeStudioActivity themeStudioActivity, P3.n nVar, C1957e c1957e) {
        int i6;
        int i7 = 1;
        ArrayList arrayList = new ArrayList(6);
        this.f2738d = arrayList;
        int i8 = 3;
        this.e = new R3.g[3];
        this.f2739f = new ImageView[3];
        this.g = new R3.g[9];
        this.f2740h = new ImageView[9];
        this.f2741i = new ImageView[9];
        this.f2742j = new Bitmap[9];
        final int i9 = 0;
        this.f2757y = false;
        this.f2734A = false;
        this.f2735a = themeStudioActivity;
        this.f2736b = nVar;
        this.f2751s = C.b(themeStudioActivity);
        this.f2737c = com.bumptech.glide.e.B(themeStudioActivity);
        GlassSurfaceView m5 = com.bumptech.glide.e.m(themeStudioActivity, c1957e, arrayList, false);
        LinearLayout n2 = com.bumptech.glide.e.n(themeStudioActivity);
        n2.addView(com.bumptech.glide.e.o(themeStudioActivity, R.drawable.ic_ts_layers, R.string.theme_studio_glass_style));
        LinearLayout linearLayout = new LinearLayout(themeStudioActivity);
        linearLayout.setOrientation(0);
        int i10 = -2;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = com.bumptech.glide.e.D(themeStudioActivity, 8.0f);
        linearLayout.setLayoutParams(layoutParams);
        int D5 = com.bumptech.glide.e.D(themeStudioActivity, 5.0f);
        int D6 = com.bumptech.glide.e.D(themeStudioActivity, 38.0f);
        float D7 = com.bumptech.glide.e.D(themeStudioActivity, 10.0f);
        int i11 = 0;
        while (i11 < i8) {
            final int i12 = f2730B[i11];
            LinearLayout linearLayout2 = new LinearLayout(themeStudioActivity);
            linearLayout2.setOrientation(i7);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i9, i10, 1.0f);
            if (i11 < 2) {
                layoutParams2.rightMargin = D5;
            }
            linearLayout2.setLayoutParams(layoutParams2);
            linearLayout2.setClickable(true);
            linearLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: Q3.c

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ e f2725l;

                {
                    this.f2725l = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    boolean z5;
                    switch (i9) {
                        case 0:
                            e eVar = this.f2725l;
                            P3.n nVar2 = eVar.f2736b;
                            int i13 = nVar2.f2582u;
                            int i14 = i12;
                            boolean z6 = false;
                            if (i13 != i14) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (i14 != 0 && nVar2.f2568f == 3) {
                                z6 = true;
                            }
                            if (z5 || z6) {
                                nVar2.f2582u = i14;
                                if (z6) {
                                    nVar2.f2568f = 1;
                                }
                                nVar2.d();
                                nVar2.f(6);
                            }
                            eVar.c(nVar2);
                            return;
                        default:
                            e eVar2 = this.f2725l;
                            P3.n nVar3 = eVar2.f2736b;
                            nVar3.getClass();
                            int i15 = i12;
                            int b2 = P3.n.b(i15, 0, 8);
                            if (nVar3.f2576o != b2) {
                                nVar3.f2576o = b2;
                                nVar3.d();
                                nVar3.f(2);
                            }
                            eVar2.b(i15);
                            return;
                    }
                }
            });
            FrameLayout frameLayout = new FrameLayout(themeStudioActivity);
            frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, D6));
            R3.g gVar = new R3.g(D7);
            if (i12 == 0) {
                gVar.b(new int[]{-855638017, 2012516273, 1719372799});
            } else if (i12 == 1) {
                gVar.b(new int[]{-1998199318, 1722853576});
            } else {
                gVar.b(new int[]{956301311, 385875967});
            }
            frameLayout.setBackground(gVar);
            R3.g z5 = com.bumptech.glide.e.z(themeStudioActivity, 10.0f);
            View view = new View(themeStudioActivity);
            view.setBackground(z5);
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            ImageView q5 = com.bumptech.glide.e.q(themeStudioActivity);
            frameLayout.addView(q5);
            linearLayout2.addView(frameLayout);
            TextView C2 = com.bumptech.glide.e.C(themeStudioActivity, f2731C[i11]);
            C2.setTextSize(2, 8.4f);
            linearLayout2.addView(C2);
            this.e[i11] = z5;
            this.f2739f[i11] = q5;
            linearLayout.addView(linearLayout2);
            i11++;
            i7 = 1;
            i8 = 3;
            i9 = 0;
            i10 = -2;
        }
        n2.addView(linearLayout);
        m5.addView(n2);
        this.f2737c.addView(m5);
        ViewGroup m6 = com.bumptech.glide.e.m(themeStudioActivity, c1957e, this.f2738d, true);
        ViewGroup n5 = com.bumptech.glide.e.n(themeStudioActivity);
        n5.addView(com.bumptech.glide.e.o(themeStudioActivity, R.drawable.ic_edit_theme_studio, R.string.theme_studio_icon_effect));
        LinearLayout linearLayout3 = new LinearLayout(themeStudioActivity);
        linearLayout3.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = com.bumptech.glide.e.D(themeStudioActivity, 8.0f);
        linearLayout3.setLayoutParams(layoutParams3);
        int D8 = com.bumptech.glide.e.D(themeStudioActivity, 5.0f);
        int D9 = com.bumptech.glide.e.D(themeStudioActivity, 6.0f);
        int D10 = com.bumptech.glide.e.D(themeStudioActivity, 40.0f);
        int D11 = com.bumptech.glide.e.D(themeStudioActivity, 3.0f);
        int max = Math.max(64, com.bumptech.glide.e.D(themeStudioActivity, 34.0f));
        float D12 = com.bumptech.glide.e.D(themeStudioActivity, 10.0f);
        int i13 = 0;
        while (i13 < 3) {
            LinearLayout linearLayout4 = new LinearLayout(themeStudioActivity);
            linearLayout4.setOrientation(0);
            int i14 = i13;
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
            if (i14 > 0) {
                layoutParams4.topMargin = D9;
            }
            linearLayout4.setLayoutParams(layoutParams4);
            int i15 = 0;
            while (i15 < 3) {
                int i16 = (i14 * 3) + i15;
                final int i17 = f2732D[i16];
                int i18 = D9;
                LinearLayout linearLayout5 = new LinearLayout(themeStudioActivity);
                linearLayout5.setOrientation(1);
                ViewGroup viewGroup = m6;
                ViewGroup viewGroup2 = n5;
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                if (i15 < 2) {
                    layoutParams5.rightMargin = D8;
                }
                linearLayout5.setLayoutParams(layoutParams5);
                final int i19 = 1;
                linearLayout5.setClickable(true);
                linearLayout5.setFocusable(true);
                linearLayout5.setOnClickListener(new View.OnClickListener(this) { // from class: Q3.c

                    /* renamed from: l, reason: collision with root package name */
                    public final /* synthetic */ e f2725l;

                    {
                        this.f2725l = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        boolean z52;
                        switch (i19) {
                            case 0:
                                e eVar = this.f2725l;
                                P3.n nVar2 = eVar.f2736b;
                                int i132 = nVar2.f2582u;
                                int i142 = i17;
                                boolean z6 = false;
                                if (i132 != i142) {
                                    z52 = true;
                                } else {
                                    z52 = false;
                                }
                                if (i142 != 0 && nVar2.f2568f == 3) {
                                    z6 = true;
                                }
                                if (z52 || z6) {
                                    nVar2.f2582u = i142;
                                    if (z6) {
                                        nVar2.f2568f = 1;
                                    }
                                    nVar2.d();
                                    nVar2.f(6);
                                }
                                eVar.c(nVar2);
                                return;
                            default:
                                e eVar2 = this.f2725l;
                                P3.n nVar3 = eVar2.f2736b;
                                nVar3.getClass();
                                int i152 = i17;
                                int b2 = P3.n.b(i152, 0, 8);
                                if (nVar3.f2576o != b2) {
                                    nVar3.f2576o = b2;
                                    nVar3.d();
                                    nVar3.f(2);
                                }
                                eVar2.b(i152);
                                return;
                        }
                    }
                });
                FrameLayout frameLayout2 = new FrameLayout(themeStudioActivity);
                frameLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, D10));
                R3.g gVar2 = new R3.g(D12);
                gVar2.a(705565214);
                frameLayout2.setBackground(gVar2);
                ImageView imageView = new ImageView(themeStudioActivity);
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setPadding(D11, D11, D11, D11);
                int i20 = G.f24578a;
                int max2 = Math.max(48, max);
                Bitmap createBitmap = Bitmap.createBitmap(max2, max2, Bitmap.Config.ARGB_8888);
                int i21 = D8;
                Canvas canvas = new Canvas(createBitmap);
                float f6 = max2;
                float f7 = f6 * 0.08f;
                float f8 = f6 - (2.0f * f7);
                float f9 = f8 * 0.225f;
                Path path = new Path();
                float f10 = f7 + f8;
                w.b(path, f7, f7, f10, f10, f9, f9);
                int i22 = i15;
                int i23 = D10;
                Paint paint = new Paint(1);
                int i24 = D11;
                int i25 = max;
                paint.setShader(new LinearGradient(f7, f7, f10, f10, new int[]{-9735192, -11709756}, (float[]) null, Shader.TileMode.CLAMP));
                canvas.drawPath(path, paint);
                if (i17 > 0) {
                    G.d(canvas, new RectF(f7, f7, f10, f10), i17, 0.45f, 255, 0);
                }
                canvas.setBitmap(null);
                this.f2742j[i16] = createBitmap;
                this.f2741i[i16] = imageView;
                imageView.setImageBitmap(createBitmap);
                frameLayout2.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
                R3.g z6 = com.bumptech.glide.e.z(themeStudioActivity, 10.0f);
                View view2 = new View(themeStudioActivity);
                view2.setBackground(z6);
                frameLayout2.addView(view2, new FrameLayout.LayoutParams(-1, -1));
                ImageView q6 = com.bumptech.glide.e.q(themeStudioActivity);
                frameLayout2.addView(q6);
                linearLayout5.addView(frameLayout2);
                TextView C5 = com.bumptech.glide.e.C(themeStudioActivity, f2733E[i16]);
                C5.setTextSize(2, 8.0f);
                C5.setSingleLine(true);
                C5.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout5.addView(C5);
                this.g[i16] = z6;
                this.f2740h[i16] = q6;
                linearLayout4.addView(linearLayout5);
                i15 = i22 + 1;
                D9 = i18;
                m6 = viewGroup;
                n5 = viewGroup2;
                D8 = i21;
                max = i25;
                D10 = i23;
                D11 = i24;
            }
            linearLayout3.addView(linearLayout4);
            i13 = i14 + 1;
            n5 = n5;
        }
        ViewGroup viewGroup3 = m6;
        ViewGroup viewGroup4 = n5;
        viewGroup4.addView(linearLayout3);
        viewGroup3.addView(viewGroup4);
        this.f2737c.addView(viewGroup3);
        GlassSurfaceView m7 = com.bumptech.glide.e.m(themeStudioActivity, c1957e, this.f2738d, true);
        this.f2743k = m7;
        LinearLayout n6 = com.bumptech.glide.e.n(themeStudioActivity);
        m2.h p5 = com.bumptech.glide.e.p(themeStudioActivity, R.drawable.ic_ts_blur, R.string.theme_studio_blur_strength, Up.p(new StringBuilder(), nVar.f2583v, "%"));
        n6.addView((LinearLayout) p5.f22687l);
        final int i26 = 0;
        R3.b y5 = com.bumptech.glide.e.y(themeStudioActivity, 0, 100, nVar.f2583v, "%");
        this.f2744l = y5;
        y5.a((TextView) p5.f22688m);
        y5.setOnValueChangedListener(new R3.a(this) { // from class: Q3.b

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ e f2723l;

            {
                this.f2723l = this;
            }

            @Override // R3.a
            public final void b(int i27, boolean z7) {
                switch (i26) {
                    case 0:
                        e eVar = this.f2723l;
                        if (z7) {
                            P3.n nVar2 = eVar.f2736b;
                            nVar2.getClass();
                            int b2 = P3.n.b(i27, 0, 100);
                            if (nVar2.f2583v != b2) {
                                nVar2.f2583v = b2;
                                nVar2.d();
                                nVar2.f(4);
                                return;
                            }
                            return;
                        }
                        eVar.getClass();
                        return;
                    case 1:
                        e eVar2 = this.f2723l;
                        if (z7) {
                            P3.n nVar3 = eVar2.f2736b;
                            nVar3.getClass();
                            int b6 = P3.n.b(i27, 0, 100);
                            if (nVar3.f2584w != b6) {
                                nVar3.f2584w = b6;
                                nVar3.d();
                                nVar3.f(4);
                            }
                            eVar2.g(nVar3, true);
                            return;
                        }
                        eVar2.getClass();
                        return;
                    case 2:
                        e eVar3 = this.f2723l;
                        if (z7) {
                            P3.n nVar4 = eVar3.f2736b;
                            nVar4.getClass();
                            int b7 = P3.n.b(i27, 0, 100);
                            if (nVar4.f2585x != b7) {
                                nVar4.f2585x = b7;
                                nVar4.d();
                                nVar4.f(4);
                            }
                            eVar3.g(nVar4, true);
                            return;
                        }
                        eVar3.getClass();
                        return;
                    default:
                        e eVar4 = this.f2723l;
                        if (z7) {
                            P3.n nVar5 = eVar4.f2736b;
                            nVar5.g(i27);
                            if (eVar4.f2751s) {
                                eVar4.d(false);
                                eVar4.f2750r.setAlpha(1.0f);
                                eVar4.e(nVar5, true);
                                return;
                            }
                            return;
                        }
                        eVar4.getClass();
                        return;
                }
            }
        });
        n6.addView(y5);
        m7.addView(n6);
        this.f2737c.addView(m7);
        GlassSurfaceView m8 = com.bumptech.glide.e.m(themeStudioActivity, c1957e, this.f2738d, true);
        this.f2745m = m8;
        LinearLayout n7 = com.bumptech.glide.e.n(themeStudioActivity);
        n7.addView(com.bumptech.glide.e.o(themeStudioActivity, R.drawable.ic_ts_refraction, R.string.theme_studio_refraction));
        m2.h A5 = com.bumptech.glide.e.A(themeStudioActivity, R.string.theme_studio_refraction_height, nVar.f2584w + "%");
        n7.addView((LinearLayout) A5.f22687l);
        R3.b y6 = com.bumptech.glide.e.y(themeStudioActivity, 0, 100, nVar.f2584w, "%");
        this.f2746n = y6;
        y6.a((TextView) A5.f22688m);
        final int i27 = 1;
        y6.setOnValueChangedListener(new R3.a(this) { // from class: Q3.b

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ e f2723l;

            {
                this.f2723l = this;
            }

            @Override // R3.a
            public final void b(int i272, boolean z7) {
                switch (i27) {
                    case 0:
                        e eVar = this.f2723l;
                        if (z7) {
                            P3.n nVar2 = eVar.f2736b;
                            nVar2.getClass();
                            int b2 = P3.n.b(i272, 0, 100);
                            if (nVar2.f2583v != b2) {
                                nVar2.f2583v = b2;
                                nVar2.d();
                                nVar2.f(4);
                                return;
                            }
                            return;
                        }
                        eVar.getClass();
                        return;
                    case 1:
                        e eVar2 = this.f2723l;
                        if (z7) {
                            P3.n nVar3 = eVar2.f2736b;
                            nVar3.getClass();
                            int b6 = P3.n.b(i272, 0, 100);
                            if (nVar3.f2584w != b6) {
                                nVar3.f2584w = b6;
                                nVar3.d();
                                nVar3.f(4);
                            }
                            eVar2.g(nVar3, true);
                            return;
                        }
                        eVar2.getClass();
                        return;
                    case 2:
                        e eVar3 = this.f2723l;
                        if (z7) {
                            P3.n nVar4 = eVar3.f2736b;
                            nVar4.getClass();
                            int b7 = P3.n.b(i272, 0, 100);
                            if (nVar4.f2585x != b7) {
                                nVar4.f2585x = b7;
                                nVar4.d();
                                nVar4.f(4);
                            }
                            eVar3.g(nVar4, true);
                            return;
                        }
                        eVar3.getClass();
                        return;
                    default:
                        e eVar4 = this.f2723l;
                        if (z7) {
                            P3.n nVar5 = eVar4.f2736b;
                            nVar5.g(i272);
                            if (eVar4.f2751s) {
                                eVar4.d(false);
                                eVar4.f2750r.setAlpha(1.0f);
                                eVar4.e(nVar5, true);
                                return;
                            }
                            return;
                        }
                        eVar4.getClass();
                        return;
                }
            }
        });
        n7.addView(y6);
        m2.h A6 = com.bumptech.glide.e.A(themeStudioActivity, R.string.theme_studio_refraction_amount, nVar.f2585x + "%");
        n7.addView((LinearLayout) A6.f22687l);
        R3.b y7 = com.bumptech.glide.e.y(themeStudioActivity, 0, 100, nVar.f2585x, "%");
        this.f2747o = y7;
        y7.a((TextView) A6.f22688m);
        final int i28 = 2;
        y7.setOnValueChangedListener(new R3.a(this) { // from class: Q3.b

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ e f2723l;

            {
                this.f2723l = this;
            }

            @Override // R3.a
            public final void b(int i272, boolean z7) {
                switch (i28) {
                    case 0:
                        e eVar = this.f2723l;
                        if (z7) {
                            P3.n nVar2 = eVar.f2736b;
                            nVar2.getClass();
                            int b2 = P3.n.b(i272, 0, 100);
                            if (nVar2.f2583v != b2) {
                                nVar2.f2583v = b2;
                                nVar2.d();
                                nVar2.f(4);
                                return;
                            }
                            return;
                        }
                        eVar.getClass();
                        return;
                    case 1:
                        e eVar2 = this.f2723l;
                        if (z7) {
                            P3.n nVar3 = eVar2.f2736b;
                            nVar3.getClass();
                            int b6 = P3.n.b(i272, 0, 100);
                            if (nVar3.f2584w != b6) {
                                nVar3.f2584w = b6;
                                nVar3.d();
                                nVar3.f(4);
                            }
                            eVar2.g(nVar3, true);
                            return;
                        }
                        eVar2.getClass();
                        return;
                    case 2:
                        e eVar3 = this.f2723l;
                        if (z7) {
                            P3.n nVar4 = eVar3.f2736b;
                            nVar4.getClass();
                            int b7 = P3.n.b(i272, 0, 100);
                            if (nVar4.f2585x != b7) {
                                nVar4.f2585x = b7;
                                nVar4.d();
                                nVar4.f(4);
                            }
                            eVar3.g(nVar4, true);
                            return;
                        }
                        eVar3.getClass();
                        return;
                    default:
                        e eVar4 = this.f2723l;
                        if (z7) {
                            P3.n nVar5 = eVar4.f2736b;
                            nVar5.g(i272);
                            if (eVar4.f2751s) {
                                eVar4.d(false);
                                eVar4.f2750r.setAlpha(1.0f);
                                eVar4.e(nVar5, true);
                                return;
                            }
                            return;
                        }
                        eVar4.getClass();
                        return;
                }
            }
        });
        n7.addView(y7);
        TextView a6 = a(themeStudioActivity, R.string.theme_studio_refraction_perf_warning);
        this.f2748p = a6;
        n7.addView(a6);
        m8.addView(n7);
        this.f2737c.addView(m8);
        GlassSurfaceView m9 = com.bumptech.glide.e.m(themeStudioActivity, c1957e, this.f2738d, true);
        this.f2749q = m9;
        LinearLayout n8 = com.bumptech.glide.e.n(themeStudioActivity);
        m2.h p6 = com.bumptech.glide.e.p(themeStudioActivity, R.drawable.ic_ts_highlight, R.string.theme_studio_highlight_angle, Up.p(new StringBuilder(), nVar.f2586y, "°"));
        n8.addView((LinearLayout) p6.f22687l);
        LinearLayout linearLayout6 = new LinearLayout(themeStudioActivity);
        this.f2752t = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setGravity(16);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams6.topMargin = com.bumptech.glide.e.D(themeStudioActivity, 6.0f);
        linearLayout6.setLayoutParams(layoutParams6);
        TextView textView = new TextView(themeStudioActivity);
        textView.setText(R.string.theme_studio_highlight_auto_sensor);
        textView.setTextColor(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_text_secondary));
        textView.setTextSize(2, 11.0f);
        Typeface typeface = Typeface.DEFAULT;
        textView.setTypeface(Typeface.create(typeface, 1));
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        linearLayout6.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView2 = new TextView(themeStudioActivity);
        this.f2753u = textView2;
        textView2.setText(R.string.theme_studio_auto);
        textView2.setTextSize(2, 9.5f);
        textView2.setTypeface(Typeface.create(typeface, 1));
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setSingleLine(true);
        int D13 = com.bumptech.glide.e.D(themeStudioActivity, 9.0f);
        int D14 = com.bumptech.glide.e.D(themeStudioActivity, 3.5f);
        textView2.setPadding(D13, D14, D13, D14);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f2754v = gradientDrawable;
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(com.bumptech.glide.e.D(themeStudioActivity, 100.0f));
        textView2.setBackground(gradientDrawable);
        textView2.setClickable(true);
        textView2.setFocusable(true);
        linearLayout6.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
        if (this.f2751s) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        linearLayout6.setVisibility(i6);
        n8.addView(linearLayout6);
        R3.b y8 = com.bumptech.glide.e.y(themeStudioActivity, 0, 360, nVar.f2586y, "°");
        this.f2750r = y8;
        y8.a((TextView) p6.f22688m);
        TextView a7 = a(themeStudioActivity, R.string.theme_studio_auto_tilt_perf_warning);
        this.f2755w = a7;
        textView2.setOnClickListener(new C3.b(5, this));
        final int i29 = 3;
        y8.setOnValueChangedListener(new R3.a(this) { // from class: Q3.b

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ e f2723l;

            {
                this.f2723l = this;
            }

            @Override // R3.a
            public final void b(int i272, boolean z7) {
                switch (i29) {
                    case 0:
                        e eVar = this.f2723l;
                        if (z7) {
                            P3.n nVar2 = eVar.f2736b;
                            nVar2.getClass();
                            int b2 = P3.n.b(i272, 0, 100);
                            if (nVar2.f2583v != b2) {
                                nVar2.f2583v = b2;
                                nVar2.d();
                                nVar2.f(4);
                                return;
                            }
                            return;
                        }
                        eVar.getClass();
                        return;
                    case 1:
                        e eVar2 = this.f2723l;
                        if (z7) {
                            P3.n nVar3 = eVar2.f2736b;
                            nVar3.getClass();
                            int b6 = P3.n.b(i272, 0, 100);
                            if (nVar3.f2584w != b6) {
                                nVar3.f2584w = b6;
                                nVar3.d();
                                nVar3.f(4);
                            }
                            eVar2.g(nVar3, true);
                            return;
                        }
                        eVar2.getClass();
                        return;
                    case 2:
                        e eVar3 = this.f2723l;
                        if (z7) {
                            P3.n nVar4 = eVar3.f2736b;
                            nVar4.getClass();
                            int b7 = P3.n.b(i272, 0, 100);
                            if (nVar4.f2585x != b7) {
                                nVar4.f2585x = b7;
                                nVar4.d();
                                nVar4.f(4);
                            }
                            eVar3.g(nVar4, true);
                            return;
                        }
                        eVar3.getClass();
                        return;
                    default:
                        e eVar4 = this.f2723l;
                        if (z7) {
                            P3.n nVar5 = eVar4.f2736b;
                            nVar5.g(i272);
                            if (eVar4.f2751s) {
                                eVar4.d(false);
                                eVar4.f2750r.setAlpha(1.0f);
                                eVar4.e(nVar5, true);
                                return;
                            }
                            return;
                        }
                        eVar4.getClass();
                        return;
                }
            }
        });
        n8.addView(y8);
        n8.addView(a7);
        m9.addView(n8);
        this.f2737c.addView(m9);
        c(nVar);
    }

    public static TextView a(ThemeStudioActivity themeStudioActivity, int i6) {
        TextView textView = new TextView(themeStudioActivity);
        textView.setText(i6);
        textView.setTextColor(-8062);
        textView.setTextSize(2, 9.5f);
        textView.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        textView.setIncludeFontPadding(false);
        int D5 = com.bumptech.glide.e.D(themeStudioActivity, 8.0f);
        int D6 = com.bumptech.glide.e.D(themeStudioActivity, 4.0f);
        textView.setPadding(D5, D6, D5, D6);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(com.bumptech.glide.e.D(themeStudioActivity, 8.0f));
        gradientDrawable.setColor(956281600);
        gradientDrawable.setStroke(Math.max(1, com.bumptech.glide.e.D(themeStudioActivity, 0.8f)), -2130717361);
        textView.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = com.bumptech.glide.e.D(themeStudioActivity, 5.0f);
        textView.setLayoutParams(layoutParams);
        textView.setVisibility(8);
        return textView;
    }

    public final void b(int i6) {
        boolean z5;
        int i7;
        for (int i8 = 0; i8 < 9; i8++) {
            if (f2732D[i8] == i6) {
                z5 = true;
            } else {
                z5 = false;
            }
            com.bumptech.glide.e.X(this.f2735a, this.g[i8], z5);
            ImageView imageView = this.f2740h[i8];
            if (z5) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            imageView.setVisibility(i7);
        }
    }

    public final void c(P3.n nVar) {
        boolean z5;
        boolean z6;
        boolean z7;
        float f6;
        float f7;
        int i6 = 0;
        while (true) {
            z5 = true;
            int i7 = 8;
            if (i6 >= 3) {
                break;
            }
            if (nVar.f2582u != f2730B[i6]) {
                z5 = false;
            }
            com.bumptech.glide.e.X(this.f2735a, this.e[i6], z5);
            ImageView imageView = this.f2739f[i6];
            if (z5) {
                i7 = 0;
            }
            imageView.setVisibility(i7);
            i6++;
        }
        b(nVar.f2576o);
        int i8 = nVar.f2582u;
        if (i8 == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (i8 == 2) {
            z7 = true;
        } else {
            z7 = false;
        }
        float f8 = 0.5f;
        float f9 = 1.0f;
        if (z7) {
            f6 = 0.5f;
        } else {
            f6 = 1.0f;
        }
        this.f2743k.setAlpha(f6);
        R3.b bVar = this.f2744l;
        bVar.setEnabled(!z7);
        bVar.b(nVar.f2583v);
        if (z6) {
            f7 = 1.0f;
        } else {
            f7 = 0.5f;
        }
        this.f2745m.setAlpha(f7);
        R3.b bVar2 = this.f2746n;
        bVar2.setEnabled(z6);
        R3.b bVar3 = this.f2747o;
        bVar3.setEnabled(z6);
        bVar2.b(nVar.f2584w);
        bVar3.b(nVar.f2585x);
        g(nVar, false);
        if (z6) {
            f8 = 1.0f;
        }
        this.f2749q.setAlpha(f8);
        R3.b bVar4 = this.f2750r;
        bVar4.setEnabled(z6);
        boolean z8 = this.f2751s;
        if (!z8 || !z6 || !nVar.f2587z) {
            z5 = false;
        }
        LinearLayout linearLayout = this.f2752t;
        if (z8) {
            linearLayout.setVisibility(0);
            this.f2753u.setEnabled(z6);
            d(nVar.f2587z);
            if (z5) {
                f9 = 0.55f;
            }
            bVar4.setAlpha(f9);
        } else {
            linearLayout.setVisibility(8);
            bVar4.setAlpha(1.0f);
        }
        e(nVar, false);
        bVar4.b(nVar.f2586y);
    }

    public final void d(boolean z5) {
        TextView textView = this.f2753u;
        GradientDrawable gradientDrawable = this.f2754v;
        ThemeStudioActivity themeStudioActivity = this.f2735a;
        if (z5) {
            gradientDrawable.setColor(-251658241);
            gradientDrawable.setStroke(0, 0);
            textView.setTextColor(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_text_active_dark));
        } else {
            gradientDrawable.setColor(687865855);
            gradientDrawable.setStroke(Math.max(1, com.bumptech.glide.e.D(themeStudioActivity, 0.85f)), 1728053247);
            textView.setTextColor(-1);
        }
    }

    public final void e(P3.n nVar, boolean z5) {
        boolean z6;
        int i6;
        float f6;
        int i7 = 1;
        int i8 = 0;
        if (this.f2751s && nVar.f2582u == 0 && nVar.f2587z) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (this.f2734A == z6 && this.f2758z == null) {
            return;
        }
        this.f2734A = z6;
        ValueAnimator valueAnimator = this.f2758z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f2758z = null;
        }
        TextView textView = this.f2755w;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        float f7 = 1.0f;
        float f8 = 0.0f;
        if (z5) {
            GlassSurfaceView glassSurfaceView = this.f2749q;
            if (glassSurfaceView.getWidth() > 0) {
                textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, (glassSurfaceView.getWidth() - glassSurfaceView.getPaddingLeft()) - glassSurfaceView.getPaddingRight()), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                int max = Math.max(1, textView.getMeasuredHeight());
                if (textView.getVisibility() == 0) {
                    i6 = Math.max(0, textView.getHeight());
                } else {
                    i6 = 0;
                }
                if (!z6) {
                    max = 0;
                }
                if (textView.getVisibility() == 0) {
                    f6 = textView.getAlpha();
                } else {
                    f6 = 0.0f;
                }
                if (z6) {
                    f8 = 1.0f;
                }
                if (z6) {
                    if (layoutParams != null) {
                        layoutParams.height = i6;
                        textView.setLayoutParams(layoutParams);
                    }
                    textView.setAlpha(f6);
                    textView.setVisibility(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setDuration(220L);
                ofFloat.setInterpolator(new DecelerateInterpolator(2.0f));
                ofFloat.addUpdateListener(new a(this, i6, max, f6, f8, 0));
                ofFloat.addListener(new d(this, z6, i7));
                this.f2758z = ofFloat;
                ofFloat.start();
                return;
            }
        }
        if (layoutParams != null) {
            layoutParams.height = -2;
            textView.setLayoutParams(layoutParams);
        }
        if (!z6) {
            f7 = 0.0f;
        }
        textView.setAlpha(f7);
        if (!z6) {
            i8 = 8;
        }
        textView.setVisibility(i8);
        this.f2737c.post(new B3.l(i7, this));
    }

    public final void f() {
        com.bumptech.glide.e.W(this.f2738d);
    }

    public final void g(P3.n nVar, boolean z5) {
        boolean z6;
        int i6;
        int i7;
        float f6;
        float f7;
        int i8 = 1;
        int i9 = 0;
        if (nVar.f2582u == 0 && (nVar.f2584w > 50 || nVar.f2585x > 62)) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (this.f2757y == z6 && this.f2756x == null) {
            return;
        }
        this.f2757y = z6;
        ValueAnimator valueAnimator = this.f2756x;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f2756x = null;
        }
        TextView textView = this.f2748p;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        float f8 = 1.0f;
        if (z5) {
            GlassSurfaceView glassSurfaceView = this.f2745m;
            if (glassSurfaceView.getWidth() > 0) {
                textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, (glassSurfaceView.getWidth() - glassSurfaceView.getPaddingLeft()) - glassSurfaceView.getPaddingRight()), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                int max = Math.max(1, textView.getMeasuredHeight());
                if (textView.getVisibility() == 0) {
                    i6 = Math.max(0, textView.getHeight());
                } else {
                    i6 = 0;
                }
                if (z6) {
                    i7 = max;
                } else {
                    i7 = 0;
                }
                if (textView.getVisibility() == 0) {
                    f6 = textView.getAlpha();
                } else {
                    f6 = 0.0f;
                }
                if (z6) {
                    f7 = 1.0f;
                } else {
                    f7 = 0.0f;
                }
                if (z6) {
                    if (layoutParams != null) {
                        layoutParams.height = i6;
                        textView.setLayoutParams(layoutParams);
                    }
                    textView.setAlpha(f6);
                    textView.setVisibility(0);
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setDuration(220L);
                ofFloat.setInterpolator(new DecelerateInterpolator(2.0f));
                ofFloat.addUpdateListener(new a(this, i6, i7, f6, f7, 1));
                ofFloat.addListener(new d(this, z6, i9));
                this.f2756x = ofFloat;
                ofFloat.start();
                return;
            }
        }
        if (layoutParams != null) {
            layoutParams.height = -2;
            textView.setLayoutParams(layoutParams);
        }
        if (!z6) {
            f8 = 0.0f;
        }
        textView.setAlpha(f8);
        if (!z6) {
            i9 = 8;
        }
        textView.setVisibility(i9);
        this.f2737c.post(new B3.l(i8, this));
    }
}
