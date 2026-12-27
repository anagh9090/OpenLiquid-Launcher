package Q3;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.renderscript.R;
import com.luutinhit.launcherios.themestudio.ThemeStudioActivity;
import com.luutinhit.launcherios.themestudio.ui.GlassSurfaceView;
import java.util.ArrayList;
import m3.C1957e;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f2783l = {5, 6};

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f2784m = {R.string.theme_studio_grid_5x4, R.string.theme_studio_grid_6x4};

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f2785n = {0, 1, 2};

    /* renamed from: o, reason: collision with root package name */
    public static final int[] f2786o = {R.string.theme_studio_dock_floating, R.string.theme_studio_dock_wide, R.string.theme_studio_dock_hidden};

    /* renamed from: a, reason: collision with root package name */
    public final P3.n f2787a;

    /* renamed from: b, reason: collision with root package name */
    public final LinearLayout f2788b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f2789c;

    /* renamed from: d, reason: collision with root package name */
    public final GlassSurfaceView[] f2790d;
    public final ImageView[] e;

    /* renamed from: f, reason: collision with root package name */
    public final GlassSurfaceView[] f2791f;
    public final ImageView[] g;

    /* renamed from: h, reason: collision with root package name */
    public final R3.f f2792h;

    /* renamed from: i, reason: collision with root package name */
    public final R3.f f2793i;

    /* renamed from: j, reason: collision with root package name */
    public HorizontalScrollView f2794j;

    /* renamed from: k, reason: collision with root package name */
    public j f2795k;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [int, boolean] */
    public k(ThemeStudioActivity themeStudioActivity, final P3.n nVar, C1957e c1957e) {
        ?? r5;
        int i6;
        AttributeSet attributeSet;
        int i7;
        ArrayList arrayList = new ArrayList(10);
        this.f2789c = arrayList;
        int i8 = 2;
        this.f2790d = new GlassSurfaceView[2];
        this.e = new ImageView[2];
        this.f2791f = new GlassSurfaceView[3];
        this.g = new ImageView[3];
        this.f2787a = nVar;
        this.f2788b = com.bumptech.glide.e.B(themeStudioActivity);
        int i9 = 0;
        GlassSurfaceView m5 = com.bumptech.glide.e.m(themeStudioActivity, c1957e, arrayList, false);
        LinearLayout n2 = com.bumptech.glide.e.n(themeStudioActivity);
        n2.addView(com.bumptech.glide.e.o(themeStudioActivity, R.drawable.ic_ts_grid, R.string.theme_studio_grid_size));
        LinearLayout linearLayout = new LinearLayout(themeStudioActivity);
        linearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = com.bumptech.glide.e.D(themeStudioActivity, 10.0f);
        linearLayout.setLayoutParams(layoutParams);
        int D5 = com.bumptech.glide.e.D(themeStudioActivity, 8.0f);
        int D6 = com.bumptech.glide.e.D(themeStudioActivity, 34.0f);
        int i10 = 0;
        while (true) {
            r5 = 1;
            i6 = R.dimen.ts_pill_radius;
            attributeSet = null;
            if (i10 >= i8) {
                break;
            }
            final int i11 = f2783l[i10];
            GlassSurfaceView glassSurfaceView = new GlassSurfaceView(themeStudioActivity, null);
            glassSurfaceView.setBackdropManager(c1957e);
            glassSurfaceView.setCornerRadiusPx(themeStudioActivity.getResources().getDimension(R.dimen.ts_pill_radius));
            glassSurfaceView.setTactilePressEnabled(true);
            glassSurfaceView.setClickable(true);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i9, D6, 1.0f);
            if (i10 == 0) {
                layoutParams2.rightMargin = D5;
            }
            glassSurfaceView.setLayoutParams(layoutParams2);
            final int i12 = 0;
            glassSurfaceView.setOnClickListener(new View.OnClickListener(this) { // from class: Q3.i

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ k f2779l;

                {
                    this.f2779l = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i12) {
                        case 0:
                            k kVar = this.f2779l;
                            P3.n nVar2 = kVar.f2787a;
                            nVar2.getClass();
                            int i13 = 6;
                            if (i11 != 6) {
                                i13 = 5;
                            }
                            if (nVar2.f2560A != i13) {
                                nVar2.f2560A = i13;
                                nVar2.f2565b = "";
                                nVar2.f(8);
                            }
                            kVar.b(nVar2);
                            return;
                        default:
                            k kVar2 = this.f2779l;
                            P3.n nVar3 = kVar2.f2787a;
                            int i14 = nVar3.f2561B;
                            int i15 = i11;
                            if (i14 != i15) {
                                nVar3.f2561B = i15;
                                nVar3.d();
                                nVar3.f(12);
                            }
                            kVar2.b(nVar3);
                            return;
                    }
                }
            });
            LinearLayout linearLayout2 = new LinearLayout(themeStudioActivity);
            linearLayout2.setOrientation(i9);
            linearLayout2.setGravity(17);
            linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            TextView textView = new TextView(themeStudioActivity);
            textView.setText(f2784m[i10]);
            textView.setTextColor(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_text_primary));
            textView.setTextSize(2, 12.5f);
            textView.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
            textView.setIncludeFontPadding(false);
            linearLayout2.addView(textView);
            ImageView imageView = new ImageView(themeStudioActivity);
            imageView.setImageResource(R.drawable.ic_widget_check);
            int D7 = com.bumptech.glide.e.D(themeStudioActivity, 2.0f);
            imageView.setPadding(D7, D7, D7, D7);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_thumb_check_bg));
            imageView.setBackground(gradientDrawable);
            android.support.v4.media.session.i.H(imageView, ColorStateList.valueOf(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_check_blue)));
            imageView.setVisibility(8);
            int D8 = com.bumptech.glide.e.D(themeStudioActivity, 14.0f);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(D8, D8);
            layoutParams3.leftMargin = com.bumptech.glide.e.D(themeStudioActivity, 5.0f);
            linearLayout2.addView(imageView, layoutParams3);
            glassSurfaceView.addView(linearLayout2);
            this.f2789c.add(glassSurfaceView);
            this.f2790d[i10] = glassSurfaceView;
            this.e[i10] = imageView;
            linearLayout.addView(glassSurfaceView);
            i10++;
            i8 = 2;
            i9 = 0;
        }
        n2.addView(linearLayout);
        m5.addView(n2);
        this.f2788b.addView(m5);
        GlassSurfaceView m6 = com.bumptech.glide.e.m(themeStudioActivity, c1957e, this.f2789c, true);
        LinearLayout n5 = com.bumptech.glide.e.n(themeStudioActivity);
        n5.addView(com.bumptech.glide.e.o(themeStudioActivity, R.drawable.ic_ts_dock, R.string.theme_studio_dock_style));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(themeStudioActivity);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setOverScrollMode(2);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = com.bumptech.glide.e.D(themeStudioActivity, 10.0f);
        horizontalScrollView.setLayoutParams(layoutParams4);
        LinearLayout linearLayout3 = new LinearLayout(themeStudioActivity);
        linearLayout3.setOrientation(0);
        horizontalScrollView.addView(linearLayout3);
        int D9 = com.bumptech.glide.e.D(themeStudioActivity, 6.0f);
        int i13 = 0;
        while (i13 < 3) {
            final int i14 = f2785n[i13];
            GlassSurfaceView glassSurfaceView2 = new GlassSurfaceView(themeStudioActivity, attributeSet);
            glassSurfaceView2.setBackdropManager(c1957e);
            glassSurfaceView2.setCornerRadiusPx(themeStudioActivity.getResources().getDimension(i6));
            glassSurfaceView2.setTactilePressEnabled(r5);
            glassSurfaceView2.setClickable(r5);
            if (i13 == 0) {
                i7 = 74;
            } else {
                i7 = 56;
            }
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(com.bumptech.glide.e.D(themeStudioActivity, i7), com.bumptech.glide.e.D(themeStudioActivity, 42.0f));
            if (i13 < 2) {
                layoutParams5.rightMargin = D9;
            }
            glassSurfaceView2.setLayoutParams(layoutParams5);
            final int i15 = 1;
            glassSurfaceView2.setOnClickListener(new View.OnClickListener(this) { // from class: Q3.i

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ k f2779l;

                {
                    this.f2779l = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i15) {
                        case 0:
                            k kVar = this.f2779l;
                            P3.n nVar2 = kVar.f2787a;
                            nVar2.getClass();
                            int i132 = 6;
                            if (i14 != 6) {
                                i132 = 5;
                            }
                            if (nVar2.f2560A != i132) {
                                nVar2.f2560A = i132;
                                nVar2.f2565b = "";
                                nVar2.f(8);
                            }
                            kVar.b(nVar2);
                            return;
                        default:
                            k kVar2 = this.f2779l;
                            P3.n nVar3 = kVar2.f2787a;
                            int i142 = nVar3.f2561B;
                            int i152 = i14;
                            if (i142 != i152) {
                                nVar3.f2561B = i152;
                                nVar3.d();
                                nVar3.f(12);
                            }
                            kVar2.b(nVar3);
                            return;
                    }
                }
            });
            FrameLayout frameLayout = new FrameLayout(themeStudioActivity);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            TextView textView2 = new TextView(themeStudioActivity);
            textView2.setText(f2786o[i13]);
            textView2.setTextColor(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_text_primary));
            textView2.setTextSize(2, 10.5f);
            textView2.setTypeface(Typeface.create(Typeface.DEFAULT, (int) r5));
            textView2.setGravity(17);
            textView2.setLineSpacing(0.0f, 0.95f);
            frameLayout.addView(textView2, new FrameLayout.LayoutParams(-1, -1, 17));
            ImageView q5 = com.bumptech.glide.e.q(themeStudioActivity);
            frameLayout.addView(q5);
            glassSurfaceView2.addView(frameLayout);
            this.f2789c.add(glassSurfaceView2);
            this.f2791f[i13] = glassSurfaceView2;
            this.g[i13] = q5;
            linearLayout3.addView(glassSurfaceView2);
            i13++;
            r5 = 1;
            attributeSet = null;
            i6 = R.dimen.ts_pill_radius;
        }
        this.f2794j = horizontalScrollView;
        this.f2795k = new j(0, this);
        horizontalScrollView.getViewTreeObserver().addOnScrollChangedListener(this.f2795k);
        n5.addView(horizontalScrollView);
        m6.addView(n5);
        this.f2788b.addView(m6);
        R3.f fVar = new R3.f(themeStudioActivity);
        this.f2792h = fVar;
        fVar.setAccentColor(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_toggle_on_mint));
        fVar.a(nVar.f2562C, false);
        final int i16 = 0;
        fVar.setOnCheckedChangeListener(new R3.e() { // from class: Q3.h
            @Override // R3.e
            public final void a(boolean z5) {
                switch (i16) {
                    case 0:
                        P3.n nVar2 = nVar;
                        if (nVar2.f2562C != z5) {
                            nVar2.f2562C = z5;
                            nVar2.f2565b = "";
                            nVar2.f(8);
                            return;
                        }
                        return;
                    default:
                        P3.n nVar3 = nVar;
                        if (nVar3.f2563D != z5) {
                            nVar3.f2563D = z5;
                            nVar3.f2565b = "";
                            nVar3.f(8);
                            return;
                        }
                        return;
                }
            }
        });
        this.f2788b.addView(a(themeStudioActivity, c1957e, R.drawable.ic_ts_tab_icons, R.string.theme_studio_apps_library, fVar));
        R3.f fVar2 = new R3.f(themeStudioActivity);
        this.f2793i = fVar2;
        fVar2.setAccentColor(android.support.v4.media.session.i.l(themeStudioActivity, R.color.ts_toggle_on_mint));
        fVar2.a(nVar.f2563D, false);
        final int i17 = 1;
        fVar2.setOnCheckedChangeListener(new R3.e() { // from class: Q3.h
            @Override // R3.e
            public final void a(boolean z5) {
                switch (i17) {
                    case 0:
                        P3.n nVar2 = nVar;
                        if (nVar2.f2562C != z5) {
                            nVar2.f2562C = z5;
                            nVar2.f2565b = "";
                            nVar2.f(8);
                            return;
                        }
                        return;
                    default:
                        P3.n nVar3 = nVar;
                        if (nVar3.f2563D != z5) {
                            nVar3.f2563D = z5;
                            nVar3.f2565b = "";
                            nVar3.f(8);
                            return;
                        }
                        return;
                }
            }
        });
        this.f2788b.addView(a(themeStudioActivity, c1957e, R.drawable.ic_ts_widgets_page, R.string.theme_studio_widgets_page, fVar2));
        b(nVar);
    }

    public final GlassSurfaceView a(ThemeStudioActivity themeStudioActivity, C1957e c1957e, int i6, int i7, R3.f fVar) {
        GlassSurfaceView m5 = com.bumptech.glide.e.m(themeStudioActivity, c1957e, this.f2789c, true);
        LinearLayout n2 = com.bumptech.glide.e.n(themeStudioActivity);
        n2.addView(com.bumptech.glide.e.o(themeStudioActivity, i6, i7));
        FrameLayout frameLayout = new FrameLayout(themeStudioActivity);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = com.bumptech.glide.e.D(themeStudioActivity, 10.0f);
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.addView(fVar, new FrameLayout.LayoutParams(-2, -2, 8388613));
        n2.addView(frameLayout);
        m5.addView(n2);
        return m5;
    }

    public final void b(P3.n nVar) {
        boolean z5;
        float f6;
        int i6;
        int i7 = 0;
        while (true) {
            int i8 = 8;
            float f7 = 1.0f;
            boolean z6 = true;
            if (i7 >= 2) {
                break;
            }
            if (nVar.f2560A != f2783l[i7]) {
                z6 = false;
            }
            GlassSurfaceView[] glassSurfaceViewArr = this.f2790d;
            glassSurfaceViewArr[i7].setSelectedHighlight(z6);
            GlassSurfaceView glassSurfaceView = glassSurfaceViewArr[i7];
            if (z6) {
                f7 = 1.8f;
            }
            glassSurfaceView.setStrokeWidthDp(f7);
            ImageView imageView = this.e[i7];
            if (z6) {
                i8 = 0;
            }
            imageView.setVisibility(i8);
            i7++;
        }
        for (int i9 = 0; i9 < 3; i9++) {
            if (nVar.f2561B == f2785n[i9]) {
                z5 = true;
            } else {
                z5 = false;
            }
            GlassSurfaceView[] glassSurfaceViewArr2 = this.f2791f;
            glassSurfaceViewArr2[i9].setSelectedHighlight(z5);
            GlassSurfaceView glassSurfaceView2 = glassSurfaceViewArr2[i9];
            if (z5) {
                f6 = 1.8f;
            } else {
                f6 = 1.0f;
            }
            glassSurfaceView2.setStrokeWidthDp(f6);
            ImageView imageView2 = this.g[i9];
            if (z5) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            imageView2.setVisibility(i6);
        }
        this.f2792h.a(nVar.f2562C, false);
        this.f2793i.a(nVar.f2563D, false);
    }
}
