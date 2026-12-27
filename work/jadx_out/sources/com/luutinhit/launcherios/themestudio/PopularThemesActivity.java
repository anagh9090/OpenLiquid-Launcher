package com.luutinhit.launcherios.themestudio;

import B3.s;
import B3.t;
import B3.w;
import O.G;
import O.I;
import O.S;
import O.q0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.u;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.leftpage.widgets.p0;
import com.luutinhit.launcherios.themestudio.ui.GlassSurfaceView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import m3.C1957e;

/* loaded from: classes.dex */
public class PopularThemesActivity extends AppCompatActivity {

    /* renamed from: k0, reason: collision with root package name */
    public static final /* synthetic */ int f20371k0 = 0;

    /* renamed from: K, reason: collision with root package name */
    public C1957e f20376K;

    /* renamed from: L, reason: collision with root package name */
    public P3.d f20377L;

    /* renamed from: M, reason: collision with root package name */
    public Bitmap f20378M;

    /* renamed from: N, reason: collision with root package name */
    public ImageView f20379N;

    /* renamed from: O, reason: collision with root package name */
    public View f20380O;

    /* renamed from: P, reason: collision with root package name */
    public View f20381P;

    /* renamed from: Q, reason: collision with root package name */
    public GlassSurfaceView f20382Q;

    /* renamed from: R, reason: collision with root package name */
    public GlassSurfaceView f20383R;

    /* renamed from: S, reason: collision with root package name */
    public GlassSurfaceView f20384S;

    /* renamed from: T, reason: collision with root package name */
    public TextView f20385T;

    /* renamed from: U, reason: collision with root package name */
    public EditText f20386U;

    /* renamed from: V, reason: collision with root package name */
    public ImageView f20387V;

    /* renamed from: W, reason: collision with root package name */
    public HorizontalScrollView f20388W;

    /* renamed from: X, reason: collision with root package name */
    public LinearLayout f20389X;

    /* renamed from: Y, reason: collision with root package name */
    public RecyclerView f20390Y;

    /* renamed from: Z, reason: collision with root package name */
    public TextView f20391Z;

    /* renamed from: c0, reason: collision with root package name */
    public O3.e f20394c0;

    /* renamed from: d0, reason: collision with root package name */
    public ArrayList f20395d0;

    /* renamed from: j0, reason: collision with root package name */
    public Q3.j f20400j0;

    /* renamed from: G, reason: collision with root package name */
    public final ExecutorService f20372G = Executors.newSingleThreadExecutor(new com.luutinhit.launcher6.appslibrary.b(2));

    /* renamed from: H, reason: collision with root package name */
    public final Handler f20373H = new Handler(Looper.getMainLooper());

    /* renamed from: I, reason: collision with root package name */
    public final ArrayList f20374I = new ArrayList(6);

    /* renamed from: J, reason: collision with root package name */
    public final ArrayList f20375J = new ArrayList(6);

    /* renamed from: a0, reason: collision with root package name */
    public int f20392a0 = 0;

    /* renamed from: b0, reason: collision with root package name */
    public int f20393b0 = 0;

    /* renamed from: e0, reason: collision with root package name */
    public String f20396e0 = "sunset_liquid";
    public String f0 = "all";

    /* renamed from: g0, reason: collision with root package name */
    public String f20397g0 = "";

    /* renamed from: h0, reason: collision with root package name */
    public boolean f20398h0 = false;

    /* renamed from: i0, reason: collision with root package name */
    public volatile boolean f20399i0 = false;

    public final void F() {
        int i6;
        ArrayList b2 = P3.g.b(this, this.f0, this.f20397g0, this.f20396e0);
        O3.e eVar = this.f20394c0;
        ArrayList arrayList = eVar.f2353o;
        arrayList.clear();
        arrayList.addAll(b2);
        eVar.f();
        TextView textView = this.f20391Z;
        if (b2.isEmpty()) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        textView.setVisibility(i6);
    }

    public final void G(boolean z5) {
        EditText editText;
        this.f20398h0 = z5;
        if (z5) {
            this.f20385T.setVisibility(8);
            this.f20384S.setVisibility(0);
            this.f20384S.b0();
            this.f20387V.setImageResource(R.drawable.ic_remove);
            this.f20386U.requestFocus();
            InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(this.f20386U, 1);
                return;
            }
            return;
        }
        InputMethodManager inputMethodManager2 = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager2 != null && (editText = this.f20386U) != null) {
            inputMethodManager2.hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
        this.f20386U.setText("");
        this.f20397g0 = "";
        this.f20384S.setVisibility(8);
        this.f20385T.setVisibility(0);
        this.f20387V.setImageResource(R.drawable.ic_search);
        F();
    }

    public final void H() {
        int l2 = android.support.v4.media.session.i.l(this, R.color.pt_cat_active_bg);
        int l5 = android.support.v4.media.session.i.l(this, R.color.pt_cat_active_text);
        int l6 = android.support.v4.media.session.i.l(this, R.color.pt_cat_inactive_text);
        float f6 = getResources().getDisplayMetrics().density;
        for (int i6 = 0; i6 < this.f20395d0.size(); i6++) {
            boolean equals = this.f0.equals(((P3.f) this.f20395d0.get(i6)).f2517a);
            GlassSurfaceView glassSurfaceView = (GlassSurfaceView) this.f20374I.get(i6);
            TextView textView = (TextView) this.f20375J.get(i6);
            if (equals) {
                glassSurfaceView.setGlassEnabled(false);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(100.0f * f6);
                gradientDrawable.setColor(l2);
                glassSurfaceView.setBackground(gradientDrawable);
                textView.setTextColor(l5);
            } else {
                glassSurfaceView.setBackground(null);
                glassSurfaceView.setGlassEnabled(true);
                glassSurfaceView.setBackdropManager(this.f20376K);
                glassSurfaceView.b0();
                textView.setTextColor(l6);
            }
        }
    }

    public final void I() {
        float f6 = getResources().getDisplayMetrics().density;
        int round = Math.round(14.0f * f6);
        int height = this.f20381P.getHeight();
        if (height <= 0) {
            height = this.f20393b0 + Math.round(118.0f * f6);
        }
        int round2 = Math.round(4.0f * f6) + height;
        int round3 = Math.round(f6 * 24.0f) + this.f20392a0;
        if (this.f20390Y.getPaddingTop() == round2 && this.f20390Y.getPaddingBottom() == round3) {
            return;
        }
        this.f20390Y.setPadding(round, round2, round, round3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r8v13 */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        q0 q0Var;
        String str;
        float f6;
        final int i6 = 1;
        super.onCreate(bundle);
        ?? r8 = 0;
        android.support.v4.media.session.i.G(getWindow(), false);
        Window window = getWindow();
        f5.h hVar = new f5.h(getWindow().getDecorView());
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 35) {
            q0Var = new q0(window, hVar, 1);
        } else if (i7 >= 30) {
            q0Var = new q0(window, hVar, 1);
        } else if (i7 >= 26) {
            q0Var = new q0(window, hVar, 0);
        } else if (i7 >= 23) {
            q0Var = new q0(window, hVar, 0);
        } else {
            q0Var = new q0(window, hVar, 0);
        }
        q0Var.Z(false);
        q0Var.Y(false);
        setContentView(R.layout.activity_popular_themes);
        String stringExtra = getIntent().getStringExtra("extra_active_theme_id");
        if (stringExtra != null && !stringExtra.isEmpty()) {
            this.f20396e0 = stringExtra;
        }
        this.f20376K = new C1957e(true);
        P3.k.d(this);
        this.f20379N = (ImageView) findViewById(R.id.pt_bg_backdrop);
        this.f20380O = findViewById(R.id.pt_content_root);
        this.f20381P = findViewById(R.id.pt_header_chrome);
        this.f20382Q = (GlassSurfaceView) findViewById(R.id.pt_btn_back);
        this.f20383R = (GlassSurfaceView) findViewById(R.id.pt_btn_search);
        this.f20384S = (GlassSurfaceView) findViewById(R.id.pt_search_container);
        this.f20385T = (TextView) findViewById(R.id.pt_title);
        this.f20386U = (EditText) findViewById(R.id.pt_search_input);
        this.f20387V = (ImageView) findViewById(R.id.pt_btn_search_icon);
        this.f20388W = (HorizontalScrollView) findViewById(R.id.pt_categories_scroll);
        this.f20389X = (LinearLayout) findViewById(R.id.pt_categories_row);
        this.f20390Y = (RecyclerView) findViewById(R.id.pt_themes_grid);
        this.f20391Z = (TextView) findViewById(R.id.pt_empty_text);
        this.f20381P.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.luutinhit.launcherios.themestudio.e
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
                int i16 = PopularThemesActivity.f20371k0;
                PopularThemesActivity.this.I();
            }
        });
        this.f20382Q.setCircleMode(true);
        this.f20382Q.setTactilePressEnabled(true);
        this.f20382Q.setBackdropManager(this.f20376K);
        this.f20383R.setCircleMode(true);
        this.f20383R.setTactilePressEnabled(true);
        this.f20383R.setBackdropManager(this.f20376K);
        android.support.v4.media.session.i.I(this.f20387V, PorterDuff.Mode.SRC_IN);
        android.support.v4.media.session.i.H(this.f20387V, ColorStateList.valueOf(-1));
        this.f20384S.setPillMode(true);
        this.f20384S.setBackdropManager(this.f20376K);
        float f7 = getResources().getDisplayMetrics().density;
        int round = Math.round(14.0f * f7);
        int round2 = Math.round(f7 * 10.0f);
        View view = this.f20380O;
        p0 p0Var = new p0(this, round, round2);
        WeakHashMap weakHashMap = S.f2213a;
        I.m(view, p0Var);
        G.c(this.f20380O);
        ArrayList arrayList = P3.g.f2520a;
        int i8 = Calendar.getInstance().get(2) + 1;
        ArrayList arrayList2 = new ArrayList(8);
        AttributeSet attributeSet = null;
        arrayList2.add(new P3.f(R.string.popular_themes_cat_all, "all", null));
        arrayList2.add(new P3.f(R.string.popular_themes_cat_new, "new", "✨"));
        if (i8 != 1 && i8 != 2) {
            arrayList2.add(new P3.f(R.string.popular_themes_cat_christmas, "christmas", "🎄"));
            arrayList2.add(new P3.f(R.string.popular_themes_cat_lunar_new_year, "lunar_new_year", "🏮"));
        } else {
            arrayList2.add(new P3.f(R.string.popular_themes_cat_lunar_new_year, "lunar_new_year", "🏮"));
            arrayList2.add(new P3.f(R.string.popular_themes_cat_christmas, "christmas", "🎄"));
        }
        arrayList2.add(new P3.f(R.string.popular_themes_cat_nature, "nature", "🌿"));
        arrayList2.add(new P3.f(R.string.popular_themes_cat_seasons, "seasons", "🌸"));
        arrayList2.add(new P3.f(R.string.popular_themes_cat_liquid, "liquid", null));
        arrayList2.add(new P3.f(R.string.popular_themes_cat_dark, "dark", null));
        this.f20395d0 = arrayList2;
        this.f20389X.removeAllViews();
        ArrayList arrayList3 = this.f20374I;
        arrayList3.clear();
        ArrayList arrayList4 = this.f20375J;
        arrayList4.clear();
        float f8 = getResources().getDisplayMetrics().density;
        int round3 = Math.round(38.0f * f8);
        int round4 = Math.round(8.0f * f8);
        int round5 = Math.round(f8 * 16.0f);
        int i9 = 0;
        while (i9 < this.f20395d0.size()) {
            P3.f fVar = (P3.f) this.f20395d0.get(i9);
            GlassSurfaceView glassSurfaceView = new GlassSurfaceView(this, attributeSet);
            glassSurfaceView.setPillMode(true);
            glassSurfaceView.setTactilePressEnabled(true);
            glassSurfaceView.setBackdropManager(this.f20376K);
            glassSurfaceView.setClickable(true);
            glassSurfaceView.setFocusable(true);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, round3);
            if (i9 < this.f20395d0.size() - 1) {
                layoutParams.rightMargin = round4;
            }
            glassSurfaceView.setLayoutParams(layoutParams);
            glassSurfaceView.setPadding(round5, r8, round5, r8);
            TextView textView = new TextView(this);
            String string = getString(fVar.f2518b);
            String str2 = fVar.f2519c;
            if (str2 != null) {
                str = Up.o(str2, " ", string);
            } else {
                str = string;
            }
            textView.setText(str);
            textView.setGravity(17);
            textView.setIncludeFontPadding(r8);
            textView.setLineSpacing(0.0f, 0.92f);
            if (string.contains("\n")) {
                f6 = 11.5f;
            } else {
                f6 = 13.5f;
            }
            textView.setTextSize(2, f6);
            textView.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
            glassSurfaceView.addView(textView, new FrameLayout.LayoutParams(-2, -2, 17));
            glassSurfaceView.setOnClickListener(new w(13, this, fVar));
            arrayList3.add(glassSurfaceView);
            arrayList4.add(textView);
            this.f20389X.addView(glassSurfaceView);
            i9++;
            r8 = 0;
            attributeSet = null;
        }
        this.f20400j0 = new Q3.j(i6, this);
        this.f20388W.getViewTreeObserver().addOnScrollChangedListener(this.f20400j0);
        H();
        this.f20394c0 = new O3.e(this, P3.g.b(this, this.f0, this.f20397g0, this.f20396e0), this.f20396e0, this.f20372G, new B3.o(this, 4));
        this.f20390Y.setLayoutManager(new GridLayoutManager(2));
        this.f20390Y.l(new f(Math.round(getResources().getDisplayMetrics().density * 12.0f)));
        this.f20390Y.setItemAnimator(null);
        this.f20390Y.setAdapter(this.f20394c0);
        t tVar = new t(15, this, getApplicationContext());
        ExecutorService executorService = this.f20372G;
        executorService.execute(tVar);
        final int i10 = 0;
        this.f20382Q.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcherios.themestudio.b

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ PopularThemesActivity f20462l;

            {
                this.f20462l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PopularThemesActivity popularThemesActivity = this.f20462l;
                switch (i10) {
                    case 0:
                        int i11 = PopularThemesActivity.f20371k0;
                        if (popularThemesActivity.f20398h0) {
                            popularThemesActivity.G(false);
                            return;
                        } else {
                            popularThemesActivity.finish();
                            popularThemesActivity.overridePendingTransition(R.anim.left_to_right_enter, R.anim.left_to_right);
                            return;
                        }
                    default:
                        popularThemesActivity.G(!popularThemesActivity.f20398h0);
                        return;
                }
            }
        });
        this.f20383R.setOnClickListener(new View.OnClickListener(this) { // from class: com.luutinhit.launcherios.themestudio.b

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ PopularThemesActivity f20462l;

            {
                this.f20462l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PopularThemesActivity popularThemesActivity = this.f20462l;
                switch (i6) {
                    case 0:
                        int i11 = PopularThemesActivity.f20371k0;
                        if (popularThemesActivity.f20398h0) {
                            popularThemesActivity.G(false);
                            return;
                        } else {
                            popularThemesActivity.finish();
                            popularThemesActivity.overridePendingTransition(R.anim.left_to_right_enter, R.anim.left_to_right);
                            return;
                        }
                    default:
                        popularThemesActivity.G(!popularThemesActivity.f20398h0);
                        return;
                }
            }
        });
        this.f20386U.addTextChangedListener(new s(6, this));
        this.f4782q.a(this, new u(this, 2));
        final Context applicationContext = getApplicationContext();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            if (getWindowManager() != null && getWindowManager().getDefaultDisplay() != null) {
                getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            }
        } catch (Throwable unused) {
        }
        int i11 = displayMetrics.widthPixels;
        if (i11 <= 0) {
            i11 = getResources().getDisplayMetrics().widthPixels;
        }
        final int i12 = i11;
        int i13 = displayMetrics.heightPixels;
        if (i13 <= 0) {
            i13 = getResources().getDisplayMetrics().heightPixels;
        }
        final int i14 = i13;
        final int max = Math.max(140, Math.round((i12 / Math.max(1.0f, i14)) * 360.0f));
        executorService.execute(new Runnable() { // from class: com.luutinhit.launcherios.themestudio.d
            @Override // java.lang.Runnable
            public final void run() {
                PopularThemesActivity popularThemesActivity = PopularThemesActivity.this;
                Context context = applicationContext;
                int i15 = max;
                int i16 = i12;
                int i17 = i14;
                if (popularThemesActivity.f20399i0) {
                    return;
                }
                Bitmap I5 = c2.a.I(context, 360);
                Bitmap h6 = c2.a.h(I5, i15, 360, Bitmap.Config.ARGB_8888);
                if (h6 != I5 && !I5.isRecycled()) {
                    I5.recycle();
                }
                Bitmap c6 = c2.a.c(h6, 18);
                if (h6 != c6 && !h6.isRecycled()) {
                    h6.recycle();
                }
                popularThemesActivity.f20373H.post(new c(popularThemesActivity, c6, i16, i17, 0));
            }
        });
        P3.k.k(getApplicationContext(), new a(this, 0));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        this.f20399i0 = true;
        this.f20373H.removeCallbacksAndMessages(null);
        HorizontalScrollView horizontalScrollView = this.f20388W;
        if (horizontalScrollView != null && this.f20400j0 != null) {
            if (horizontalScrollView.getViewTreeObserver().isAlive()) {
                this.f20388W.getViewTreeObserver().removeOnScrollChangedListener(this.f20400j0);
            }
            this.f20400j0 = null;
        }
        ImageView imageView = this.f20379N;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        GlassSurfaceView glassSurfaceView = this.f20382Q;
        if (glassSurfaceView != null) {
            glassSurfaceView.M();
        }
        GlassSurfaceView glassSurfaceView2 = this.f20383R;
        if (glassSurfaceView2 != null) {
            glassSurfaceView2.M();
        }
        GlassSurfaceView glassSurfaceView3 = this.f20384S;
        if (glassSurfaceView3 != null) {
            glassSurfaceView3.M();
        }
        for (int i6 = 0; i6 < this.f20374I.size(); i6++) {
            ((GlassSurfaceView) this.f20374I.get(i6)).M();
        }
        this.f20374I.clear();
        RecyclerView recyclerView = this.f20390Y;
        if (recyclerView != null) {
            recyclerView.setAdapter(null);
        }
        O3.e eVar = this.f20394c0;
        if (eVar != null) {
            eVar.f2351G = true;
            eVar.f2360v++;
            eVar.f2359u.clear();
            eVar.f2354p = null;
            eVar.f2356r.removeCallbacksAndMessages(null);
            eVar.f2358t.evictAll();
        }
        C1957e c1957e = this.f20376K;
        if (c1957e != null) {
            c1957e.e(true);
            this.f20376K = null;
        }
        P3.d dVar = this.f20377L;
        this.f20377L = null;
        if (dVar != null && !this.f20372G.isShutdown()) {
            try {
                this.f20372G.execute(new B3.l(15, dVar));
            } catch (Throwable unused) {
            }
            this.f20372G.shutdown();
        } else {
            this.f20372G.shutdownNow();
        }
        Bitmap bitmap = this.f20378M;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f20378M.recycle();
            this.f20378M = null;
        }
        super.onDestroy();
    }
}
