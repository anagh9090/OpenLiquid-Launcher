package Q3;

import B3.w;
import android.graphics.Typeface;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcherios.customui.ColorSeekBar;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import com.luutinhit.launcherios.themestudio.ui.GlassSurfaceView;
import com.luutinhit.launcherios.themestudio.ui.SmoothClipFrameLayout;
import java.util.ArrayList;
import m3.C1957e;
import w3.AbstractC2180b;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final ThemeStudioActivity f2803a;

    /* renamed from: b, reason: collision with root package name */
    public final P3.n f2804b;

    /* renamed from: c, reason: collision with root package name */
    public final com.luutinhit.launcherios.themestudio.k f2805c;

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f2806d;
    public final ArrayList e;

    /* renamed from: f, reason: collision with root package name */
    public final SmoothClipFrameLayout[] f2807f;
    public final ImageView[] g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView[] f2808h;

    /* renamed from: i, reason: collision with root package name */
    public final R3.g[] f2809i;

    /* renamed from: j, reason: collision with root package name */
    public final ImageView[] f2810j;

    /* renamed from: k, reason: collision with root package name */
    public final View[] f2811k;

    /* renamed from: l, reason: collision with root package name */
    public final LinearLayout f2812l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f2813m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f2814n;

    /* renamed from: o, reason: collision with root package name */
    public final R3.g f2815o;

    /* renamed from: p, reason: collision with root package name */
    public final R3.g f2816p;

    /* renamed from: q, reason: collision with root package name */
    public final ColorSeekBar f2817q;

    /* renamed from: r, reason: collision with root package name */
    public final R3.b f2818r;

    /* renamed from: s, reason: collision with root package name */
    public final R3.b f2819s;

    /* renamed from: t, reason: collision with root package name */
    public final float f2820t;

    /* renamed from: u, reason: collision with root package name */
    public final float f2821u;

    /* renamed from: v, reason: collision with root package name */
    public final int f2822v;

    /* renamed from: w, reason: collision with root package name */
    public final int f2823w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f2824x;

    /* renamed from: y, reason: collision with root package name */
    public static final String[] f2801y = {"sunset_liquid", "ocean_deep", "pastel_aurora"};

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f2802z = {1, 0, 3, 2};

    /* renamed from: A, reason: collision with root package name */
    public static final int[] f2800A = {R.string.customize_style_default, R.string.customize_style_dark, R.string.customize_style_glass, R.string.customize_style_tinted};

    public n(ThemeStudioActivity themeStudioActivity, P3.n nVar, C1957e c1957e, com.luutinhit.launcherios.themestudio.k kVar) {
        int i6;
        float f6;
        int i7;
        ArrayList arrayList = new ArrayList(5);
        this.e = arrayList;
        int i8 = 3;
        this.f2807f = new SmoothClipFrameLayout[3];
        this.g = new ImageView[3];
        this.f2808h = new ImageView[3];
        this.f2809i = new R3.g[4];
        this.f2810j = new ImageView[4];
        this.f2811k = new View[4];
        this.f2803a = themeStudioActivity;
        this.f2804b = nVar;
        this.f2805c = kVar;
        SparseArray sparseArray = BubbleTextView.f16569x1;
        this.f2824x = AbstractC2180b.q();
        this.f2806d = com.bumptech.glide.e.B(themeStudioActivity);
        float f7 = themeStudioActivity.getResources().getDisplayMetrics().density;
        this.f2820t = Math.max(2.0f, f7 * 2.0f);
        this.f2821u = Math.max(1.0f, f7 * 0.9f);
        this.f2822v = android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_glass_selected_border);
        this.f2823w = android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_thumb_border_inactive);
        GlassSurfaceView m5 = com.bumptech.glide.e.m(themeStudioActivity, c1957e, arrayList, false);
        LinearLayout n2 = com.bumptech.glide.e.n(themeStudioActivity);
        n2.addView(com.bumptech.glide.e.o(themeStudioActivity, R.drawable.ic_edit_wallpaper, R.string.theme_studio_background));
        LinearLayout linearLayout = new LinearLayout(themeStudioActivity);
        linearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = com.bumptech.glide.e.D(themeStudioActivity, 8.0f);
        linearLayout.setLayoutParams(layoutParams);
        int D5 = com.bumptech.glide.e.D(themeStudioActivity, 5.0f);
        int D6 = com.bumptech.glide.e.D(themeStudioActivity, 34.0f);
        float D7 = com.bumptech.glide.e.D(themeStudioActivity, 8.0f);
        int i9 = 0;
        while (true) {
            i6 = this.f2823w;
            f6 = this.f2821u;
            if (i9 >= i8) {
                break;
            }
            String str = f2801y[i9];
            SmoothClipFrameLayout smoothClipFrameLayout = new SmoothClipFrameLayout(themeStudioActivity, null);
            smoothClipFrameLayout.setCornerRadiusPx(D7);
            smoothClipFrameLayout.b(i6, f6);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, D6, 1.0f);
            layoutParams2.rightMargin = D5;
            smoothClipFrameLayout.setLayoutParams(layoutParams2);
            smoothClipFrameLayout.setClickable(true);
            smoothClipFrameLayout.setOnClickListener(new w(9, this, str));
            ImageView imageView = new ImageView(themeStudioActivity);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            smoothClipFrameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
            ImageView q5 = com.bumptech.glide.e.q(themeStudioActivity);
            smoothClipFrameLayout.addView(q5);
            this.f2807f[i9] = smoothClipFrameLayout;
            this.g[i9] = imageView;
            this.f2808h[i9] = q5;
            linearLayout.addView(smoothClipFrameLayout);
            i9++;
            i8 = 3;
        }
        FrameLayout frameLayout = new FrameLayout(themeStudioActivity);
        final int i10 = 0;
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(0, D6, 1.0f));
        R3.g gVar = new R3.g(D7);
        gVar.a(822083583);
        gVar.c(i6, f6);
        frameLayout.setBackground(gVar);
        frameLayout.setClickable(true);
        frameLayout.setOnClickListener(new View.OnClickListener(this) { // from class: Q3.m

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ n f2799l;

            {
                this.f2799l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        this.f2799l.f2805c.run();
                        return;
                    case 1:
                        n nVar2 = this.f2799l;
                        P3.n nVar3 = nVar2.f2804b;
                        if (nVar3.g) {
                            nVar3.g = false;
                            nVar3.d();
                            nVar3.f(2);
                        }
                        nVar2.c(nVar3);
                        return;
                    default:
                        n nVar4 = this.f2799l;
                        P3.n nVar5 = nVar4.f2804b;
                        if (!nVar5.g) {
                            nVar5.g = true;
                            nVar5.d();
                            nVar5.f(2);
                        }
                        nVar4.c(nVar5);
                        return;
                }
            }
        });
        ImageView imageView2 = new ImageView(themeStudioActivity);
        imageView2.setImageResource(R.drawable.ic_ts_plus);
        int D8 = com.bumptech.glide.e.D(themeStudioActivity, 16.0f);
        frameLayout.addView(imageView2, new FrameLayout.LayoutParams(D8, D8, 17));
        linearLayout.addView(frameLayout);
        n2.addView(linearLayout);
        m5.addView(n2);
        this.f2806d.addView(m5);
        GlassSurfaceView m6 = com.bumptech.glide.e.m(themeStudioActivity, c1957e, this.e, true);
        LinearLayout n5 = com.bumptech.glide.e.n(themeStudioActivity);
        n5.addView(com.bumptech.glide.e.o(themeStudioActivity, R.drawable.ic_customize_palette, R.string.theme_studio_style));
        LinearLayout linearLayout2 = new LinearLayout(themeStudioActivity);
        linearLayout2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = com.bumptech.glide.e.D(themeStudioActivity, 8.0f);
        linearLayout2.setLayoutParams(layoutParams3);
        int D9 = com.bumptech.glide.e.D(themeStudioActivity, 5.0f);
        int D10 = com.bumptech.glide.e.D(themeStudioActivity, 34.0f);
        int i11 = 0;
        while (i11 < 4) {
            int i12 = f2802z[i11];
            LinearLayout linearLayout3 = new LinearLayout(themeStudioActivity);
            linearLayout3.setOrientation(1);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            if (i11 < 3) {
                layoutParams4.rightMargin = D9;
            }
            linearLayout3.setLayoutParams(layoutParams4);
            linearLayout3.setClickable(true);
            linearLayout3.setOnClickListener(new D3.g(i12, 1, this));
            FrameLayout frameLayout2 = new FrameLayout(themeStudioActivity);
            frameLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, D10));
            R3.g gVar2 = new R3.g(com.bumptech.glide.e.D(themeStudioActivity, 9.0f));
            if (i12 != 0) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        i7 = D9;
                        gVar2.b(new int[]{-29637, -2547860, -13944160});
                    } else {
                        i7 = D9;
                        gVar2.b(new int[]{-1426063361, 1149609215});
                    }
                } else {
                    i7 = D9;
                    gVar2.b(new int[]{-25973, -8676097});
                }
            } else {
                i7 = D9;
                gVar2.b(new int[]{-12698044, -15066594});
            }
            frameLayout2.setBackground(gVar2);
            R3.g z5 = com.bumptech.glide.e.z(themeStudioActivity, 9.0f);
            View view = new View(themeStudioActivity);
            view.setBackground(z5);
            frameLayout2.addView(view, new FrameLayout.LayoutParams(-1, -1));
            ImageView q6 = com.bumptech.glide.e.q(themeStudioActivity);
            frameLayout2.addView(q6);
            linearLayout3.addView(frameLayout2);
            linearLayout3.addView(com.bumptech.glide.e.C(themeStudioActivity, f2800A[i11]));
            if (i12 == 3 && !this.f2824x) {
                linearLayout3.setVisibility(8);
            }
            this.f2811k[i11] = linearLayout3;
            this.f2809i[i11] = z5;
            this.f2810j[i11] = q6;
            linearLayout2.addView(linearLayout3);
            i11++;
            D9 = i7;
        }
        n5.addView(linearLayout2);
        LinearLayout linearLayout4 = new LinearLayout(themeStudioActivity);
        this.f2812l = linearLayout4;
        linearLayout4.setOrientation(0);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, com.bumptech.glide.e.D(themeStudioActivity, 26.0f));
        layoutParams5.topMargin = com.bumptech.glide.e.D(themeStudioActivity, 7.0f);
        this.f2812l.setLayoutParams(layoutParams5);
        float D11 = com.bumptech.glide.e.D(themeStudioActivity, 8.0f);
        this.f2815o = new R3.g(D11);
        this.f2816p = new R3.g(D11);
        this.f2813m = a(themeStudioActivity, R.string.customize_dark_mode_always, this.f2815o);
        this.f2814n = a(themeStudioActivity, R.string.customize_dark_mode_auto, this.f2816p);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(0, -1, 1.0f);
        layoutParams6.rightMargin = com.bumptech.glide.e.D(themeStudioActivity, 4.0f);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -1, 1.0f);
        final int i13 = 1;
        this.f2813m.setOnClickListener(new View.OnClickListener(this) { // from class: Q3.m

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ n f2799l;

            {
                this.f2799l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i13) {
                    case 0:
                        this.f2799l.f2805c.run();
                        return;
                    case 1:
                        n nVar2 = this.f2799l;
                        P3.n nVar3 = nVar2.f2804b;
                        if (nVar3.g) {
                            nVar3.g = false;
                            nVar3.d();
                            nVar3.f(2);
                        }
                        nVar2.c(nVar3);
                        return;
                    default:
                        n nVar4 = this.f2799l;
                        P3.n nVar5 = nVar4.f2804b;
                        if (!nVar5.g) {
                            nVar5.g = true;
                            nVar5.d();
                            nVar5.f(2);
                        }
                        nVar4.c(nVar5);
                        return;
                }
            }
        });
        final int i14 = 2;
        this.f2814n.setOnClickListener(new View.OnClickListener(this) { // from class: Q3.m

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ n f2799l;

            {
                this.f2799l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i14) {
                    case 0:
                        this.f2799l.f2805c.run();
                        return;
                    case 1:
                        n nVar2 = this.f2799l;
                        P3.n nVar3 = nVar2.f2804b;
                        if (nVar3.g) {
                            nVar3.g = false;
                            nVar3.d();
                            nVar3.f(2);
                        }
                        nVar2.c(nVar3);
                        return;
                    default:
                        n nVar4 = this.f2799l;
                        P3.n nVar5 = nVar4.f2804b;
                        if (!nVar5.g) {
                            nVar5.g = true;
                            nVar5.d();
                            nVar5.f(2);
                        }
                        nVar4.c(nVar5);
                        return;
                }
            }
        });
        this.f2812l.addView(this.f2813m, layoutParams6);
        this.f2812l.addView(this.f2814n, layoutParams7);
        this.f2812l.setVisibility(8);
        n5.addView(this.f2812l);
        ColorSeekBar colorSeekBar = new ColorSeekBar(themeStudioActivity);
        this.f2817q = colorSeekBar;
        colorSeekBar.setColorSeeds(R.array.customize_tint_spectrum);
        this.f2817q.setShowAlphaBar(true);
        this.f2817q.setBarHeight(6.0f);
        this.f2817q.setBarMargin(8.0f);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-1, com.bumptech.glide.e.D(themeStudioActivity, 64.0f));
        layoutParams8.topMargin = com.bumptech.glide.e.D(themeStudioActivity, 6.0f);
        this.f2817q.setLayoutParams(layoutParams8);
        this.f2817q.setOnColorChangeListener(new l(this, 2));
        this.f2817q.setVisibility(8);
        n5.addView(this.f2817q);
        m6.addView(n5);
        this.f2806d.addView(m6);
        GlassSurfaceView m7 = com.bumptech.glide.e.m(themeStudioActivity, c1957e, this.e, true);
        LinearLayout n6 = com.bumptech.glide.e.n(themeStudioActivity);
        m2.h p5 = com.bumptech.glide.e.p(themeStudioActivity, R.drawable.ic_ts_blur, R.string.theme_studio_blur, Up.p(new StringBuilder(), nVar.f2572k, "%"));
        n6.addView((LinearLayout) p5.f22687l);
        R3.b y5 = com.bumptech.glide.e.y(themeStudioActivity, 0, 100, nVar.f2572k, "%");
        this.f2818r = y5;
        y5.a((TextView) p5.f22688m);
        y5.setOnValueChangedListener(new l(this, 0));
        n6.addView(y5);
        m7.addView(n6);
        this.f2806d.addView(m7);
        GlassSurfaceView m8 = com.bumptech.glide.e.m(themeStudioActivity, c1957e, this.e, true);
        LinearLayout n7 = com.bumptech.glide.e.n(themeStudioActivity);
        m2.h p6 = com.bumptech.glide.e.p(themeStudioActivity, R.drawable.ic_ts_corner, R.string.theme_studio_corner_radius, Up.p(new StringBuilder(), nVar.f2573l, "%"));
        n7.addView((LinearLayout) p6.f22687l);
        R3.b y6 = com.bumptech.glide.e.y(themeStudioActivity, 0, 100, nVar.f2573l, "%");
        this.f2819s = y6;
        y6.a((TextView) p6.f22688m);
        y6.setOnValueChangedListener(new l(this, 1));
        n7.addView(y6);
        m8.addView(n7);
        this.f2806d.addView(m8);
        b(nVar);
    }

    public static TextView a(ThemeStudioActivity themeStudioActivity, int i6, R3.g gVar) {
        TextView textView = new TextView(themeStudioActivity);
        textView.setText(i6);
        textView.setGravity(17);
        textView.setSingleLine(true);
        textView.setIncludeFontPadding(false);
        textView.setTextSize(2, 10.5f);
        textView.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        textView.setBackground(gVar);
        textView.setClickable(true);
        return textView;
    }

    public final void b(P3.n nVar) {
        boolean z5;
        int i6;
        float f6;
        int i7;
        int i8 = 0;
        while (true) {
            boolean z6 = true;
            int i9 = 8;
            if (i8 >= 3) {
                break;
            }
            if (nVar.f2567d != null || !f2801y[i8].equals(nVar.f2566c)) {
                z6 = false;
            }
            SmoothClipFrameLayout smoothClipFrameLayout = this.f2807f[i8];
            if (z6) {
                f6 = this.f2820t;
            } else {
                f6 = this.f2821u;
            }
            if (z6) {
                i7 = this.f2822v;
            } else {
                i7 = this.f2823w;
            }
            smoothClipFrameLayout.b(i7, f6);
            ImageView imageView = this.f2808h[i8];
            if (z6) {
                i9 = 0;
            }
            imageView.setVisibility(i9);
            i8++;
        }
        for (int i10 = 0; i10 < 4; i10++) {
            if (nVar.f2568f == f2802z[i10]) {
                z5 = true;
            } else {
                z5 = false;
            }
            com.bumptech.glide.e.X(this.f2803a, this.f2809i[i10], z5);
            ImageView imageView2 = this.f2810j[i10];
            if (z5) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            imageView2.setVisibility(i6);
        }
        c(nVar);
        this.f2818r.b(nVar.f2572k);
        this.f2819s.b(nVar.f2573l);
    }

    public final void c(P3.n nVar) {
        boolean z5;
        int i6;
        int i7;
        int i8;
        int i9 = nVar.f2568f;
        boolean z6 = true;
        int i10 = 0;
        if (i9 == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (i9 != 2) {
            z6 = false;
        }
        LinearLayout linearLayout = this.f2812l;
        if (z5) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        linearLayout.setVisibility(i6);
        if (z5) {
            boolean z7 = nVar.g;
            R3.g gVar = this.f2815o;
            int i11 = 654311423;
            if (!z7) {
                i7 = -218103809;
            } else {
                i7 = 654311423;
            }
            gVar.a(i7);
            TextView textView = this.f2813m;
            int i12 = -1;
            if (!z7) {
                i8 = -15592936;
            } else {
                i8 = -1;
            }
            textView.setTextColor(i8);
            R3.g gVar2 = this.f2816p;
            if (z7) {
                i11 = -218103809;
            }
            gVar2.a(i11);
            TextView textView2 = this.f2814n;
            if (z7) {
                i12 = -15592936;
            }
            textView2.setTextColor(i12);
        }
        ColorSeekBar colorSeekBar = this.f2817q;
        if (!z6) {
            i10 = 8;
        }
        colorSeekBar.setVisibility(i10);
        if (z6) {
            this.f2817q.j(nVar.f2570i, nVar.f2571j);
        }
    }
}
