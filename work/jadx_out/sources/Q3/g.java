package Q3;

import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.customui.ColorSeekBar;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import com.luutinhit.launcherios.themestudio.ui.GlassSurfaceView;
import java.util.ArrayList;
import m3.C1957e;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final ThemeStudioActivity f2761a;

    /* renamed from: b, reason: collision with root package name */
    public final P3.n f2762b;

    /* renamed from: c, reason: collision with root package name */
    public final LinearLayout f2763c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f2764d;
    public final GlassSurfaceView e;

    /* renamed from: f, reason: collision with root package name */
    public final R3.b f2765f;
    public final ColorSeekBar g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f2766h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2767i;

    /* renamed from: j, reason: collision with root package name */
    public final R3.b f2768j;

    /* renamed from: k, reason: collision with root package name */
    public final R3.f f2769k;

    /* renamed from: l, reason: collision with root package name */
    public final GlassSurfaceView f2770l;

    /* renamed from: m, reason: collision with root package name */
    public final R3.b f2771m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f2772n;

    /* renamed from: o, reason: collision with root package name */
    public final GradientDrawable f2773o;

    /* renamed from: p, reason: collision with root package name */
    public final ColorSeekBar f2774p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2775q;

    public g(ThemeStudioActivity themeStudioActivity, P3.n nVar, C1957e c1957e) {
        ArrayList arrayList = new ArrayList(5);
        this.f2764d = arrayList;
        this.f2767i = false;
        this.f2775q = false;
        this.f2761a = themeStudioActivity;
        this.f2762b = nVar;
        LinearLayout B5 = com.bumptech.glide.e.B(themeStudioActivity);
        this.f2763c = B5;
        GlassSurfaceView m5 = com.bumptech.glide.e.m(themeStudioActivity, c1957e, arrayList, false);
        this.e = m5;
        LinearLayout n2 = com.bumptech.glide.e.n(themeStudioActivity);
        n2.addView(com.bumptech.glide.e.o(themeStudioActivity, R.drawable.ic_customize_palette, R.string.theme_studio_color_overlay));
        m2.h A5 = com.bumptech.glide.e.A(themeStudioActivity, R.string.theme_studio_overlay_alpha, nVar.f2575n + "%");
        n2.addView((LinearLayout) A5.f22687l);
        R3.b y5 = com.bumptech.glide.e.y(themeStudioActivity, 0, 100, nVar.f2575n, "%");
        this.f2765f = y5;
        y5.a((TextView) A5.f22688m);
        y5.setOnValueChangedListener(new f(this, 0));
        n2.addView(y5);
        TextView textView = new TextView(themeStudioActivity);
        textView.setText(R.string.theme_studio_overlay_color);
        textView.setTextColor(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_text_secondary));
        textView.setTextSize(2, 11.0f);
        Typeface typeface = Typeface.DEFAULT;
        textView.setTypeface(Typeface.create(typeface, 1));
        textView.setIncludeFontPadding(false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = com.bumptech.glide.e.D(themeStudioActivity, 4.0f);
        textView.setLayoutParams(layoutParams);
        n2.addView(textView);
        ColorSeekBar a6 = a(themeStudioActivity);
        this.g = a6;
        a6.setOnColorChangeListener(new f(this, 1));
        n2.addView(a6);
        TextView textView2 = new TextView(themeStudioActivity);
        this.f2766h = textView2;
        textView2.setText(R.string.theme_studio_overlay_hint);
        textView2.setTextColor(-855646078);
        textView2.setTextSize(2, 9.5f);
        textView2.setIncludeFontPadding(false);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = com.bumptech.glide.e.D(themeStudioActivity, 3.0f);
        textView2.setLayoutParams(layoutParams2);
        n2.addView(textView2);
        m5.addView(n2);
        B5.addView(m5);
        GlassSurfaceView m6 = com.bumptech.glide.e.m(themeStudioActivity, c1957e, arrayList, true);
        LinearLayout n5 = com.bumptech.glide.e.n(themeStudioActivity);
        m2.h p5 = com.bumptech.glide.e.p(themeStudioActivity, R.drawable.ic_ts_icon_size, R.string.theme_studio_icon_size, Up.p(new StringBuilder(), nVar.f2577p, "%"));
        n5.addView((LinearLayout) p5.f22687l);
        R3.b y6 = com.bumptech.glide.e.y(themeStudioActivity, 80, 130, nVar.f2577p, "%");
        this.f2768j = y6;
        y6.a((TextView) p5.f22688m);
        y6.setOnValueChangedListener(new f(this, 2));
        n5.addView(y6);
        m6.addView(n5);
        B5.addView(m6);
        GlassSurfaceView m7 = com.bumptech.glide.e.m(themeStudioActivity, c1957e, arrayList, true);
        LinearLayout linearLayout = new LinearLayout(themeStudioActivity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        linearLayout.setPadding(0, com.bumptech.glide.e.D(themeStudioActivity, 2.0f), 0, com.bumptech.glide.e.D(themeStudioActivity, 2.0f));
        TextView textView3 = new TextView(themeStudioActivity);
        textView3.setText(R.string.theme_studio_aa_badge);
        textView3.setTextColor(-1);
        textView3.setTextSize(2, 14.0f);
        textView3.setTypeface(Typeface.create(typeface, 1));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.rightMargin = com.bumptech.glide.e.D(themeStudioActivity, 8.0f);
        linearLayout.addView(textView3, layoutParams3);
        TextView textView4 = new TextView(themeStudioActivity);
        textView4.setText(R.string.theme_studio_show_labels);
        textView4.setTextColor(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_text_primary));
        textView4.setTextSize(0, themeStudioActivity.getResources().getDimension(R.dimen.ts_card_title_size));
        textView4.setTypeface(Typeface.create(typeface, 1));
        textView4.setMaxLines(2);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams4.rightMargin = com.bumptech.glide.e.D(themeStudioActivity, 6.0f);
        linearLayout.addView(textView4, layoutParams4);
        R3.f fVar = new R3.f(themeStudioActivity);
        this.f2769k = fVar;
        fVar.setAccentColor(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_toggle_on_blue));
        fVar.a(nVar.f2578q, false);
        fVar.setOnCheckedChangeListener(new f(this, 3));
        linearLayout.addView(fVar);
        m7.addView(linearLayout);
        B5.addView(m7);
        GlassSurfaceView m8 = com.bumptech.glide.e.m(themeStudioActivity, c1957e, arrayList, true);
        this.f2770l = m8;
        LinearLayout n6 = com.bumptech.glide.e.n(themeStudioActivity);
        m2.h p6 = com.bumptech.glide.e.p(themeStudioActivity, R.drawable.ic_ts_label_size, R.string.theme_studio_label_size, Up.p(new StringBuilder(), nVar.f2579r, "%"));
        n6.addView((LinearLayout) p6.f22687l);
        R3.b y7 = com.bumptech.glide.e.y(themeStudioActivity, 80, 120, nVar.f2579r, "%");
        this.f2771m = y7;
        y7.a((TextView) p6.f22688m);
        y7.setOnValueChangedListener(new f(this, 4));
        n6.addView(y7);
        LinearLayout linearLayout2 = new LinearLayout(themeStudioActivity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams5.topMargin = com.bumptech.glide.e.D(themeStudioActivity, 5.0f);
        linearLayout2.setLayoutParams(layoutParams5);
        TextView textView5 = new TextView(themeStudioActivity);
        textView5.setText(R.string.theme_studio_label_color);
        textView5.setTextColor(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_text_secondary));
        textView5.setTextSize(2, 11.0f);
        textView5.setTypeface(Typeface.create(typeface, 1));
        textView5.setIncludeFontPadding(false);
        textView5.setSingleLine(true);
        linearLayout2.addView(textView5, new LinearLayout.LayoutParams(0, -2, 1.0f));
        TextView textView6 = new TextView(themeStudioActivity);
        this.f2772n = textView6;
        textView6.setText(R.string.theme_studio_auto);
        textView6.setTextSize(2, 9.5f);
        textView6.setTypeface(Typeface.create(typeface, 1));
        textView6.setGravity(17);
        textView6.setIncludeFontPadding(false);
        textView6.setSingleLine(true);
        int D5 = com.bumptech.glide.e.D(themeStudioActivity, 9.0f);
        int D6 = com.bumptech.glide.e.D(themeStudioActivity, 3.5f);
        textView6.setPadding(D5, D6, D5, D6);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f2773o = gradientDrawable;
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(com.bumptech.glide.e.D(themeStudioActivity, 100.0f));
        textView6.setBackground(gradientDrawable);
        textView6.setClickable(true);
        textView6.setFocusable(true);
        textView6.setOnClickListener(new C3.b(6, this));
        linearLayout2.addView(textView6, new LinearLayout.LayoutParams(-2, -2));
        n6.addView(linearLayout2);
        ColorSeekBar a7 = a(themeStudioActivity);
        this.f2774p = a7;
        a7.setOnColorChangeListener(new f(this, 5));
        n6.addView(a7);
        m8.addView(n6);
        B5.addView(m8);
        b(nVar);
    }

    public static ColorSeekBar a(ThemeStudioActivity themeStudioActivity) {
        ColorSeekBar colorSeekBar = new ColorSeekBar(themeStudioActivity);
        colorSeekBar.setColorSeeds(R.array.theme_studio_vivid_color_spectrum);
        colorSeekBar.setShowAlphaBar(false);
        colorSeekBar.setBarHeight(6.0f);
        colorSeekBar.setBarMargin(4.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, com.bumptech.glide.e.D(themeStudioActivity, 28.0f));
        layoutParams.topMargin = com.bumptech.glide.e.D(themeStudioActivity, 2.0f);
        colorSeekBar.setLayoutParams(layoutParams);
        return colorSeekBar;
    }

    public final void b(P3.n nVar) {
        boolean z5;
        float f6;
        int i6;
        if (nVar.f2582u != 0 && nVar.f2568f != 3) {
            z5 = false;
        } else {
            z5 = true;
        }
        R3.b bVar = this.f2765f;
        bVar.setEnabled(z5);
        ColorSeekBar colorSeekBar = this.g;
        colorSeekBar.setEnabled(z5);
        float f7 = 0.45f;
        float f8 = 1.0f;
        if (z5) {
            f6 = 1.0f;
        } else {
            f6 = 0.45f;
        }
        colorSeekBar.setAlpha(f6);
        if (z5) {
            f7 = 1.0f;
        }
        bVar.setAlpha(f7);
        if (!z5) {
            f8 = 0.62f;
        }
        this.e.setAlpha(f8);
        if (z5) {
            i6 = 8;
        } else {
            i6 = 0;
        }
        this.f2766h.setVisibility(i6);
        bVar.b(nVar.f2575n);
        this.f2767i = true;
        try {
            colorSeekBar.setColor(nVar.f2574m | (-16777216));
        } catch (Throwable unused) {
        }
        this.f2767i = false;
        this.f2768j.b(nVar.f2577p);
        this.f2769k.a(nVar.f2578q, false);
        this.f2771m.b(nVar.f2579r);
        c(nVar.f2580s);
        this.f2775q = true;
        try {
            this.f2774p.setColor((-16777216) | nVar.f2581t);
        } catch (Throwable unused2) {
        }
        this.f2775q = false;
        d(nVar.f2578q, nVar.f2580s);
    }

    public final void c(boolean z5) {
        TextView textView = this.f2772n;
        GradientDrawable gradientDrawable = this.f2773o;
        ThemeStudioActivity themeStudioActivity = this.f2761a;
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

    public final void d(boolean z5, boolean z6) {
        float f6;
        this.f2771m.setEnabled(z5);
        this.f2772n.setEnabled(z5);
        ColorSeekBar colorSeekBar = this.f2774p;
        colorSeekBar.setEnabled(z5);
        float f7 = 1.0f;
        if (!z5) {
            f6 = 0.35f;
        } else if (z6) {
            f6 = 0.58f;
        } else {
            f6 = 1.0f;
        }
        colorSeekBar.setAlpha(f6);
        if (!z5) {
            f7 = 0.52f;
        }
        this.f2770l.setAlpha(f7);
    }
}
