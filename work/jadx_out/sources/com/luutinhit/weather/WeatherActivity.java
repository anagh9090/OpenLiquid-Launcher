package com.luutinhit.weather;

import B3.t;
import a4.C0172a;
import a4.C0173b;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.constraintlayout.widget.p;
import androidx.fragment.app.B;
import androidx.fragment.app.F;
import androidx.viewpager.widget.ViewPager;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.widget.IndicatorView;
import com.luutinhit.launcherios.activity.BaseActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Random;
import u1.C2148d;

/* loaded from: classes.dex */
public class WeatherActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: g0, reason: collision with root package name */
    public static final /* synthetic */ int f20788g0 = 0;

    /* renamed from: K, reason: collision with root package name */
    public Context f20789K;

    /* renamed from: L, reason: collision with root package name */
    public ViewPager f20790L;

    /* renamed from: M, reason: collision with root package name */
    public ImageView f20791M;

    /* renamed from: N, reason: collision with root package name */
    public ConstraintWeatherLayout f20792N;

    /* renamed from: O, reason: collision with root package name */
    public IndicatorView f20793O;

    /* renamed from: P, reason: collision with root package name */
    public ArrayList f20794P = new ArrayList();

    /* renamed from: Q, reason: collision with root package name */
    public WeatherFragment f20795Q;

    /* renamed from: R, reason: collision with root package name */
    public final ArrayList f20796R;

    /* renamed from: S, reason: collision with root package name */
    public Y3.b f20797S;

    /* renamed from: T, reason: collision with root package name */
    public Y3.b f20798T;

    /* renamed from: U, reason: collision with root package name */
    public Y3.b f20799U;

    /* renamed from: V, reason: collision with root package name */
    public Z3.b f20800V;

    /* renamed from: W, reason: collision with root package name */
    public ValueAnimator f20801W;

    /* renamed from: X, reason: collision with root package name */
    public final ArrayList f20802X;

    /* renamed from: Y, reason: collision with root package name */
    public int f20803Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f20804Z;

    /* renamed from: a0, reason: collision with root package name */
    public final int[] f20805a0;

    /* renamed from: b0, reason: collision with root package name */
    public final int[] f20806b0;

    /* renamed from: c0, reason: collision with root package name */
    public final int[] f20807c0;

    /* renamed from: d0, reason: collision with root package name */
    public final int[] f20808d0;

    /* renamed from: e0, reason: collision with root package name */
    public final Random f20809e0;
    public F1.a f0;

    public WeatherActivity() {
        new ArrayList();
        this.f20796R = new ArrayList();
        this.f20802X = new ArrayList();
        this.f20805a0 = new int[]{R.drawable.cloud_1, R.drawable.cloud_2, R.drawable.cloud_3, R.drawable.cloud_4, R.drawable.cloud_5, R.drawable.cloud_6, R.drawable.cloud_7, R.drawable.cloud_8, R.drawable.cloud_9, R.drawable.cloud_10, R.drawable.cloud_11, R.drawable.cloud_12, R.drawable.cloud_13, R.drawable.cloud_14};
        this.f20806b0 = new int[]{R.drawable.cloud_1, R.drawable.cloud_9, R.drawable.cloud_10};
        this.f20807c0 = new int[]{R.drawable.cloud_7, R.drawable.cloud_8, R.drawable.cloud_11, R.drawable.cloud_12, R.drawable.cloud_13, R.drawable.cloud_14};
        this.f20808d0 = new int[]{R.drawable.weather_lighting_1, R.drawable.weather_lighting_2, R.drawable.weather_lighting_3, R.drawable.weather_lighting_5, R.drawable.weather_lighting_6, R.drawable.weather_lighting_8};
        this.f20809e0 = new Random();
    }

    public final void L(int i6, boolean z5, int[] iArr) {
        for (int i7 = 0; i7 < i6; i7++) {
            ImageFilterView imageFilterView = new ImageFilterView(this);
            int generateViewId = View.generateViewId();
            imageFilterView.setId(generateViewId);
            Random random = this.f20809e0;
            imageFilterView.setImageResource(iArr[random.nextInt(iArr.length)]);
            if (z5) {
                imageFilterView.setAlpha(0.6f);
                imageFilterView.setContrast(0.9f);
                imageFilterView.setBrightness(0.6f);
                imageFilterView.setWarmth(1.0f);
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(2, 1.1f, 2, -1.1f, 2, (random.nextFloat() - 0.8f) / 3.0f, 2, (random.nextFloat() - 0.8f) / 3.0f);
            translateAnimation.setFillEnabled(true);
            translateAnimation.setFillAfter(true);
            translateAnimation.setStartOffset(i7 * 5000);
            translateAnimation.setDuration((random.nextInt(5) + 1) * 36000);
            translateAnimation.setInterpolator(new PathInterpolator(0.15f, 0.5f, 0.8f, 0.5f));
            translateAnimation.setRepeatCount(-1);
            if (random.nextBoolean()) {
                TranslateAnimation translateAnimation2 = new TranslateAnimation(2, 0.0f, 2, -1.1f, 2, (random.nextFloat() - 0.8f) / 3.0f, 2, (random.nextFloat() - 0.8f) / 3.0f);
                translateAnimation2.setDuration((random.nextInt(5) + 1) * 36000);
                translateAnimation2.setInterpolator(new PathInterpolator(0.15f, 0.5f, 0.8f, 0.5f));
                translateAnimation2.setAnimationListener(new e(imageFilterView, translateAnimation));
                imageFilterView.startAnimation(translateAnimation2);
            } else {
                imageFilterView.startAnimation(translateAnimation);
            }
            this.f20792N.addView(imageFilterView, 1);
            ArrayList arrayList = this.f20796R;
            arrayList.add(Integer.valueOf(generateViewId));
            arrayList.size();
        }
    }

    public final void M(int i6) {
        Y3.b bVar = (Y3.b) findViewById(R.id.weather_drizzle_effect);
        this.f20797S = bVar;
        if (bVar != null) {
            this.f20792N.removeView(bVar);
        } else {
            Y3.b bVar2 = new Y3.b(this);
            this.f20797S = bVar2;
            bVar2.setId(R.id.weather_drizzle_effect);
        }
        this.f20792N.addView(this.f20797S, 1);
        this.f20797S.post(new G0.n(i6, 12, this));
    }

    public final void N(int i6) {
        Y3.b bVar = (Y3.b) findViewById(R.id.weather_rain_effect);
        this.f20798T = bVar;
        if (bVar != null) {
            this.f20792N.removeView(bVar);
        } else {
            Y3.b bVar2 = new Y3.b(this);
            this.f20798T = bVar2;
            bVar2.setId(R.id.weather_rain_effect);
        }
        this.f20792N.addView(this.f20798T, 1);
        this.f20798T.post(new c(this, i6, 0));
    }

    public final void O(int i6) {
        Y3.b bVar = (Y3.b) findViewById(R.id.weather_sleet_effect);
        this.f20799U = bVar;
        if (bVar != null) {
            this.f20792N.removeView(bVar);
        } else {
            Y3.b bVar2 = new Y3.b(this);
            this.f20799U = bVar2;
            bVar2.setId(R.id.weather_sleet_effect);
        }
        this.f20792N.addView(this.f20799U, 1);
        this.f20799U.post(new c(this, i6, 2));
    }

    public final void P(int i6) {
        Z3.b bVar = (Z3.b) findViewById(R.id.weather_snow_effect);
        this.f20800V = bVar;
        if (bVar != null) {
            this.f20792N.removeView(bVar);
        } else {
            Z3.b bVar2 = new Z3.b(this);
            this.f20800V = bVar2;
            bVar2.setId(R.id.weather_snow_effect);
        }
        this.f20800V.post(new c(this, i6, 1));
        this.f20792N.addView(this.f20800V, 1);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, a4.b] */
    public final void R() {
        C0173b c0173b;
        C0173b c0173b2 = (C0173b) findViewById(R.id.weather_star_effect);
        if (c0173b2 != null) {
            this.f20792N.removeView(c0173b2);
            c0173b = c0173b2;
        } else {
            ?? view = new View(this);
            view.f4692k = new ArrayList();
            view.f4692k = new ArrayList();
            for (int i6 = 0; i6 < 100; i6++) {
                view.f4692k.add(new C0172a(view.getHeight(), view.getWidth()));
            }
            view.setId(R.id.weather_star_effect);
            c0173b = view;
        }
        this.f20792N.addView(c0173b, 1);
    }

    public final void S(float f6) {
        ImageFilterView imageFilterView = new ImageFilterView(this);
        imageFilterView.setId(R.id.weather_sun_effect);
        imageFilterView.setImageResource(R.drawable.sun_light);
        int i6 = this.f20803Y;
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d(i6, i6);
        this.f20792N.addView(imageFilterView, 1, dVar);
        p pVar = new p();
        pVar.e(this.f20792N);
        pVar.g(imageFilterView.getId(), 3, 3);
        pVar.g(imageFilterView.getId(), 2, 2);
        pVar.b(this.f20792N);
        float f7 = 0.5f - f6;
        if (f6 > 0.5f) {
            f6 = 1.0f - f6;
        }
        float f8 = this.f20803Y;
        ((ViewGroup.MarginLayoutParams) dVar).topMargin = (int) ((-f6) * f8);
        ((ViewGroup.MarginLayoutParams) dVar).rightMargin = (int) (f7 * f8);
        imageFilterView.startAnimation(AnimationUtils.loadAnimation(this.f20789K, R.anim.sun_rotate_anim));
    }

    public final void T(final int i6, final boolean z5) {
        ValueAnimator valueAnimator = this.f20801W;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f20801W = null;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(0, 100);
        ofInt.setDuration(5000L);
        ofInt.setRepeatCount(-1);
        ofInt.setInterpolator(new LinearInterpolator());
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.luutinhit.weather.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ImageView imageView;
                int i7 = 17;
                int i8 = 6;
                int i9 = 0;
                int i10 = WeatherActivity.f20788g0;
                WeatherActivity weatherActivity = WeatherActivity.this;
                if (!weatherActivity.isFinishing() && !weatherActivity.isDestroyed() && weatherActivity.f20792N != null) {
                    Random random = weatherActivity.f20809e0;
                    if (random.nextInt(10) == 0 && random.nextInt(100) < i6 && !weatherActivity.isFinishing() && !weatherActivity.isDestroyed() && weatherActivity.f20792N != null && (imageView = (ImageView) weatherActivity.findViewById(R.id.flash)) != null) {
                        imageView.setVisibility(0);
                        Resources resources = weatherActivity.getResources();
                        int[] iArr = weatherActivity.f20808d0;
                        int i11 = iArr[random.nextInt(iArr.length)];
                        ThreadLocal threadLocal = G.n.f1239a;
                        Drawable drawable = resources.getDrawable(i11, null);
                        if (drawable != null) {
                            ClipDrawable clipDrawable = new ClipDrawable(drawable, 48, 2);
                            ImageFilterView imageFilterView = new ImageFilterView(weatherActivity);
                            imageFilterView.setId(View.generateViewId());
                            imageFilterView.setImageDrawable(clipDrawable);
                            imageFilterView.setScaleX(random.nextFloat() + 1.0f);
                            imageFilterView.setRotation(random.nextInt(90));
                            imageFilterView.setContrast(2.0f);
                            ValueAnimator ofInt2 = ValueAnimator.ofInt(0, 10000);
                            ofInt2.setDuration(123L);
                            ofInt2.setInterpolator(new LinearInterpolator());
                            ofInt2.addUpdateListener(new D3.k(7, clipDrawable));
                            ofInt2.addListener(new B0.k(7, weatherActivity, ofInt2));
                            weatherActivity.f20802X.add(ofInt2);
                            boolean nextBoolean = random.nextBoolean();
                            boolean z6 = z5;
                            if (nextBoolean) {
                                imageView.animate().withLayer().alpha(0.0f).setDuration(0L).setStartDelay(0L).withEndAction(new a(imageView, i8)).start();
                                if (z6 && random.nextBoolean()) {
                                    imageFilterView.animate().withLayer().alpha(0.0f).setDuration(0L).setStartDelay(0L).withEndAction(new b(weatherActivity, imageFilterView, i8)).withStartAction(new B3.l(i7, ofInt2)).start();
                                    weatherActivity.f20792N.addView(imageFilterView, 1);
                                    return;
                                }
                                return;
                            }
                            imageView.animate().withLayer().alpha(0.0f).setDuration(0L).setStartDelay(0L).withEndAction(new a(imageView, i9)).start();
                            if (z6 && random.nextBoolean()) {
                                imageFilterView.animate().withLayer().alpha(0.0f).setDuration(0L).setStartDelay(0L).withEndAction(new b(weatherActivity, imageFilterView, i9)).withStartAction(new B3.l(i7, ofInt2)).start();
                                weatherActivity.f20792N.addView(imageFilterView, 1);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                valueAnimator2.cancel();
            }
        });
        this.f20801W = ofInt;
        ofInt.start();
    }

    public final void U(boolean z5) {
        if (!isFinishing() && !isDestroyed()) {
            try {
                Context context = this.f20789K;
                if (context == null) {
                    context = getApplicationContext();
                }
                F1.a.a(context, context.getString(R.string.ad_unit_id_weather), new C2148d(new androidx.media.j(22)), new f(this, z5));
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    public final void V() {
        ValueAnimator valueAnimator = this.f20801W;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f20801W = null;
        }
        ArrayList arrayList = this.f20802X;
        int i6 = 0;
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            int size = arrayList2.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList2.get(i7);
                i7++;
                ((ValueAnimator) obj).cancel();
            }
            arrayList.clear();
        }
        ImageView imageView = (ImageView) findViewById(R.id.flash);
        if (imageView != null) {
            imageView.animate().cancel();
            imageView.setVisibility(8);
        }
        ConstraintWeatherLayout constraintWeatherLayout = this.f20792N;
        ArrayList arrayList3 = this.f20796R;
        if (constraintWeatherLayout == null) {
            arrayList3.clear();
            return;
        }
        View findViewById = findViewById(R.id.weather_sun_effect);
        if (findViewById != null) {
            findViewById.clearAnimation();
            this.f20792N.removeView(findViewById);
        }
        View findViewById2 = findViewById(R.id.weather_rain_effect);
        if (findViewById2 != null) {
            findViewById2.clearAnimation();
            this.f20792N.removeView(findViewById2);
        }
        View findViewById3 = findViewById(R.id.weather_drizzle_effect);
        if (findViewById3 != null) {
            findViewById3.clearAnimation();
            this.f20792N.removeView(findViewById3);
        }
        View findViewById4 = findViewById(R.id.weather_sleet_effect);
        if (findViewById4 != null) {
            findViewById4.clearAnimation();
            this.f20792N.removeView(findViewById4);
        }
        View findViewById5 = findViewById(R.id.weather_snow_effect);
        if (findViewById5 != null) {
            findViewById5.clearAnimation();
            this.f20792N.removeView(findViewById5);
        }
        View findViewById6 = findViewById(R.id.weather_star_effect);
        if (findViewById6 != null) {
            findViewById6.clearAnimation();
            this.f20792N.removeView(findViewById6);
        }
        int size2 = arrayList3.size();
        while (i6 < size2) {
            Object obj2 = arrayList3.get(i6);
            i6++;
            View findViewById7 = findViewById(((Integer) obj2).intValue());
            if (findViewById7 != null) {
                findViewById7.clearAnimation();
                this.f20792N.removeView(findViewById7);
            }
        }
        this.f20792N.invalidate();
        arrayList3.clear();
    }

    public final void W(int i6) {
        if (this.f20792N.getBackground() == null) {
            this.f20792N.setBackground(R.drawable.weather_background_state);
        }
        this.f20792N.getBackground().setLevel(i6);
    }

    public final void X() {
        boolean z5;
        Objects.toString(this.f0);
        try {
            if (this.f0 != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5 && !isFinishing() && !isDestroyed()) {
                this.f0.c(this);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i6, int i7, Intent intent) {
        WeatherFragment weatherFragment;
        super.onActivityResult(i6, i7, intent);
        if (i6 == 33 && i7 == -1 && (weatherFragment = this.f20795Q) != null) {
            weatherFragment.i0();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.city_switch) {
            startActivity(new Intent(this, (Class<?>) WeatherCitiesActivity.class));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v22, types: [X3.f, androidx.fragment.app.F, E0.a] */
    @Override // com.luutinhit.launcherios.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Context applicationContext = getApplicationContext();
        this.f20789K = applicationContext;
        new Thread(new t(20, applicationContext, new WeakReference(this)), "WeatherAdsInit").start();
        setContentView(R.layout.activity_weather);
        Display defaultDisplay = getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        this.f20803Y = point.x;
        this.f20804Z = point.y;
        this.f20792N = (ConstraintWeatherLayout) findViewById(R.id.weather_background);
        this.f20790L = (ViewPager) findViewById(R.id.city_page);
        this.f20791M = (ImageView) findViewById(R.id.city_switch);
        this.f20793O = (IndicatorView) findViewById(R.id.indicator);
        H(this.f20792N, false);
        WeatherFragment weatherFragment = new WeatherFragment();
        this.f20795Q = weatherFragment;
        this.f20794P.add(weatherFragment);
        B B5 = B();
        ArrayList arrayList = this.f20794P;
        ?? f6 = new F(B5);
        f6.g = arrayList;
        this.f20790L.setAdapter(f6);
        this.f20790L.setOffscreenPageLimit(this.f20794P.size());
        this.f20793O.setUpWithViewPager(this.f20790L);
        this.f20791M.setOnClickListener(this);
        this.f20796R.clear();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        F1.a aVar = this.f0;
        if (aVar != null) {
            aVar.b(null);
            this.f0 = null;
        }
        try {
            V();
        } catch (Throwable unused) {
        }
        this.f20797S = null;
        this.f20798T = null;
        this.f20799U = null;
        this.f20800V = null;
        this.f20795Q = null;
        ViewPager viewPager = this.f20790L;
        if (viewPager != null) {
            viewPager.setAdapter(null);
            this.f20790L = null;
        }
        this.f20793O = null;
        this.f20792N = null;
        this.f20794P = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i6, strArr, iArr);
        if (i6 == 68) {
            try {
                HashMap hashMap = new HashMap();
                for (int i7 = 0; i7 < strArr.length; i7++) {
                    hashMap.put(strArr[i7], Integer.valueOf(iArr[i7]));
                }
                Integer num = 0;
                if (num.equals(hashMap.get("android.permission.ACCESS_FINE_LOCATION"))) {
                    WeatherFragment weatherFragment = this.f20795Q;
                    if (weatherFragment != null) {
                        weatherFragment.i0();
                        return;
                    }
                    return;
                }
                Toast.makeText(this, R.string.warning_location_permission, 1).show();
            } catch (Throwable unused) {
                Toast.makeText(this, R.string.warning_location_permission, 1).show();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        X();
    }
}
