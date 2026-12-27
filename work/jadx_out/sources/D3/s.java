package D3;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import android.widget.ArrayAdapter;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1553a2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.leftpage.widgets.AnalogClockWidget_2x2;
import com.luutinhit.launcher6.leftpage.widgets.DigitalClockWidget_2x2;
import com.luutinhit.launcher6.widget.view.AnalogClockView;
import com.luutinhit.launcher6.widget.view.DigitalClockView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import m3.C1957e;
import o3.ViewOnClickListenerC1988d;
import w3.F;

/* loaded from: classes.dex */
public final class s extends FrameLayout {

    /* renamed from: o0, reason: collision with root package name */
    public static final PathInterpolator f953o0 = new PathInterpolator(0.22f, 1.0f, 0.36f, 1.0f);

    /* renamed from: p0, reason: collision with root package name */
    public static final PathInterpolator f954p0 = new PathInterpolator(0.32f, 0.0f, 0.2f, 1.0f);

    /* renamed from: q0, reason: collision with root package name */
    public static final int[] f955q0 = new int[2];

    /* renamed from: r0, reason: collision with root package name */
    public static int f956r0 = 0;

    /* renamed from: s0, reason: collision with root package name */
    public static int f957s0 = 0;

    /* renamed from: t0, reason: collision with root package name */
    public static volatile List f958t0 = null;

    /* renamed from: u0, reason: collision with root package name */
    public static final Object f959u0 = new Object();

    /* renamed from: v0, reason: collision with root package name */
    public static volatile boolean f960v0 = false;

    /* renamed from: A, reason: collision with root package name */
    public final AnalogClockWidget_2x2 f961A;

    /* renamed from: B, reason: collision with root package name */
    public final Spinner f962B;

    /* renamed from: C, reason: collision with root package name */
    public int f963C;

    /* renamed from: D, reason: collision with root package name */
    public final ArrayList f964D;

    /* renamed from: E, reason: collision with root package name */
    public int[] f965E;

    /* renamed from: F, reason: collision with root package name */
    public ValueAnimator f966F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f967G;

    /* renamed from: H, reason: collision with root package name */
    public F f968H;

    /* renamed from: I, reason: collision with root package name */
    public float f969I;

    /* renamed from: J, reason: collision with root package name */
    public float f970J;

    /* renamed from: K, reason: collision with root package name */
    public float f971K;

    /* renamed from: L, reason: collision with root package name */
    public float f972L;

    /* renamed from: M, reason: collision with root package name */
    public float f973M;

    /* renamed from: N, reason: collision with root package name */
    public int f974N;

    /* renamed from: O, reason: collision with root package name */
    public int f975O;

    /* renamed from: P, reason: collision with root package name */
    public int f976P;

    /* renamed from: Q, reason: collision with root package name */
    public int f977Q;

    /* renamed from: R, reason: collision with root package name */
    public float f978R;

    /* renamed from: S, reason: collision with root package name */
    public float f979S;

    /* renamed from: T, reason: collision with root package name */
    public float f980T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f981U;

    /* renamed from: V, reason: collision with root package name */
    public final int f982V;

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f983W;

    /* renamed from: a0, reason: collision with root package name */
    public ArrayAdapter f984a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f985b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f986c0;

    /* renamed from: d0, reason: collision with root package name */
    public List f987d0;

    /* renamed from: e0, reason: collision with root package name */
    public String f988e0;
    public String f0;

    /* renamed from: g0, reason: collision with root package name */
    public n3.c f989g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f990h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f991i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f992j0;

    /* renamed from: k, reason: collision with root package name */
    public final int[] f993k;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f994k0;

    /* renamed from: l, reason: collision with root package name */
    public final int[] f995l;

    /* renamed from: l0, reason: collision with root package name */
    public int f996l0;

    /* renamed from: m, reason: collision with root package name */
    public Launcher f997m;

    /* renamed from: m0, reason: collision with root package name */
    public boolean f998m0;

    /* renamed from: n, reason: collision with root package name */
    public View f999n;

    /* renamed from: n0, reason: collision with root package name */
    public View f1000n0;

    /* renamed from: o, reason: collision with root package name */
    public DigitalClockWidget_2x2 f1001o;

    /* renamed from: p, reason: collision with root package name */
    public AnalogClockWidget_2x2 f1002p;

    /* renamed from: q, reason: collision with root package name */
    public DigitalClockView f1003q;

    /* renamed from: r, reason: collision with root package name */
    public AnalogClockView f1004r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f1005s;

    /* renamed from: t, reason: collision with root package name */
    public int f1006t;

    /* renamed from: u, reason: collision with root package name */
    public ViewGroup f1007u;

    /* renamed from: v, reason: collision with root package name */
    public final LiquidGlassView f1008v;

    /* renamed from: w, reason: collision with root package name */
    public final LinearLayoutRound f1009w;

    /* renamed from: x, reason: collision with root package name */
    public final DigitalClockWidget_2x2 f1010x;

    /* renamed from: y, reason: collision with root package name */
    public final AnalogClockWidget_2x2 f1011y;

    /* renamed from: z, reason: collision with root package name */
    public final DigitalClockWidget_2x2 f1012z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View$OnClickListener, java.lang.Object] */
    public s(Launcher launcher) {
        super(launcher, null, 0);
        this.f993k = new int[2];
        this.f995l = new int[2];
        this.f1005s = false;
        this.f1006t = 0;
        this.f963C = 0;
        this.f964D = new ArrayList();
        this.f967G = false;
        this.f969I = 0.0f;
        this.f970J = 0.0f;
        this.f971K = 0.0f;
        this.f972L = 0.0f;
        this.f973M = 0.0f;
        this.f974N = 0;
        this.f975O = 0;
        this.f976P = 0;
        this.f977Q = 0;
        this.f978R = 1.0f;
        this.f983W = new ArrayList();
        this.f985b0 = 0;
        this.f986c0 = false;
        this.f987d0 = null;
        this.f988e0 = null;
        this.f0 = null;
        this.f990h0 = 0;
        this.f991i0 = false;
        this.f992j0 = false;
        this.f994k0 = false;
        this.f996l0 = -1;
        this.f998m0 = false;
        this.f1000n0 = null;
        this.f997m = launcher;
        this.f968H = new F(this.f997m, this);
        this.f982V = ViewConfiguration.get(launcher).getScaledTouchSlop();
        setClickable(true);
        setFocusable(true);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        setClipToPadding(false);
        DigitalClockWidget_2x2 digitalClockWidget_2x2 = new DigitalClockWidget_2x2(launcher);
        this.f1012z = digitalClockWidget_2x2;
        digitalClockWidget_2x2.setOverlayCloneMode(true);
        this.f1012z.setLayoutParams(new FrameLayout.LayoutParams(0, 0, 17));
        this.f1012z.setVisibility(4);
        this.f1012z.setClickable(false);
        this.f1012z.setFocusable(false);
        addView(this.f1012z);
        AnalogClockWidget_2x2 analogClockWidget_2x2 = new AnalogClockWidget_2x2(launcher);
        this.f961A = analogClockWidget_2x2;
        analogClockWidget_2x2.setOverlayCloneMode(true);
        this.f961A.setLayoutParams(new FrameLayout.LayoutParams(0, 0, 17));
        this.f961A.setVisibility(4);
        this.f961A.setClickable(false);
        this.f961A.setFocusable(false);
        addView(this.f961A);
        LayoutInflater.from(launcher).inflate(R.layout.activity_digital_clock_configure, (ViewGroup) this, true);
        this.f1008v = (LiquidGlassView) findViewById(R.id.dialog_card_container);
        this.f1009w = (LinearLayoutRound) findViewById(R.id.dialog_card_content);
        this.f1010x = (DigitalClockWidget_2x2) findViewById(R.id.preview_digital_clock);
        this.f1011y = (AnalogClockWidget_2x2) findViewById(R.id.preview_analog_clock);
        this.f962B = (Spinner) findViewById(R.id.spinner_city);
        DigitalClockWidget_2x2 digitalClockWidget_2x22 = this.f1010x;
        if (digitalClockWidget_2x22 != null) {
            digitalClockWidget_2x22.setOverlayCloneMode(true);
            this.f1010x.setClickable(false);
            this.f1010x.setFocusable(false);
        }
        AnalogClockWidget_2x2 analogClockWidget_2x22 = this.f1011y;
        if (analogClockWidget_2x22 != null) {
            analogClockWidget_2x22.setOverlayCloneMode(true);
            this.f1011y.setClickable(false);
            this.f1011y.setFocusable(false);
        }
        this.f965E = getResources().getIntArray(R.array.digital_clock_palette_colors);
        LiquidGlassView liquidGlassView = this.f1008v;
        if (liquidGlassView != null) {
            liquidGlassView.setSnowflakesEnabled(false);
            this.f1008v.setClickable(true);
            this.f1008v.setOnClickListener(new Object());
        }
        if (f958t0 == null && !f960v0) {
            synchronized (f959u0) {
                if (f958t0 == null && !f960v0) {
                    f960v0 = true;
                    new Thread(new j(0), "TiOS-WorldTzPrewarm").start();
                }
            }
        }
    }

    public static ArrayList d() {
        char c6;
        String format;
        String upperCase;
        String[] availableIDs = TimeZone.getAvailableIDs();
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList(availableIDs.length);
        int i6 = 0;
        for (String str : availableIDs) {
            if (str.contains("/") && !str.startsWith("Etc/") && !str.startsWith("SystemV/")) {
                int offset = TimeZone.getTimeZone(str).getOffset(currentTimeMillis);
                int i7 = offset / 3600000;
                int abs = Math.abs((offset / 60000) % 60);
                if (offset == 0) {
                    format = "GMT+00:00";
                } else {
                    if (offset >= 0) {
                        c6 = '+';
                    } else {
                        c6 = '-';
                    }
                    format = String.format(Locale.US, "GMT%c%02d:%02d", Character.valueOf(c6), Integer.valueOf(Math.abs(i7)), Integer.valueOf(abs));
                }
                String replace = str.substring(str.lastIndexOf(47) + 1).replace('_', ' ');
                if (replace.length() >= 11) {
                    upperCase = replace.substring(0, 11).toUpperCase(Locale.US);
                } else {
                    upperCase = replace.toUpperCase(Locale.US);
                }
                Locale locale = Locale.US;
                arrayList.add(new q(upperCase, "(" + format + ") " + replace, str, offset));
            }
        }
        Collections.sort(arrayList, new f(i6));
        return arrayList;
    }

    private View getActiveFrontFlipWidget() {
        if (this.f1005s) {
            return this.f961A;
        }
        return this.f1012z;
    }

    private View getActivePreviewWidget() {
        if (this.f1005s) {
            return this.f1011y;
        }
        return this.f1010x;
    }

    private LiquidGlassView getActiveSourceGlassWidget() {
        if (this.f1005s) {
            return this.f1002p;
        }
        return this.f1001o;
    }

    private View getActiveSourceWidget() {
        View view;
        if (this.f1005s) {
            view = this.f1002p;
        } else {
            view = this.f1001o;
        }
        if (view != null && view.getWidth() > 0 && view.getHeight() > 0) {
            return view;
        }
        return this.f999n;
    }

    public static List<q> getCachedOrBuildWorldTimezones() {
        List<q> list;
        List<q> list2 = f958t0;
        if (list2 != null) {
            return list2;
        }
        List unmodifiableList = Collections.unmodifiableList(d());
        synchronized (f959u0) {
            try {
                if (f958t0 == null) {
                    f958t0 = unmodifiableList;
                }
                list = f958t0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return list;
    }

    public static AnalogClockWidget_2x2 h(View view) {
        if (view instanceof AnalogClockWidget_2x2) {
            return (AnalogClockWidget_2x2) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                AnalogClockWidget_2x2 h6 = h(viewGroup.getChildAt(i6));
                if (h6 != null) {
                    return h6;
                }
            }
            return null;
        }
        return null;
    }

    public static DigitalClockWidget_2x2 i(View view) {
        if (view instanceof DigitalClockWidget_2x2) {
            return (DigitalClockWidget_2x2) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                DigitalClockWidget_2x2 i7 = i(viewGroup.getChildAt(i6));
                if (i7 != null) {
                    return i7;
                }
            }
            return null;
        }
        return null;
    }

    private void setupColorPalette(boolean z5) {
        float f6;
        LinearLayout linearLayout;
        int i6;
        View childAt;
        ViewGroup.LayoutParams layoutParams;
        LiquidGlassView liquidGlassView;
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.palette_row_1);
        LinearLayout linearLayout3 = (LinearLayout) findViewById(R.id.palette_row_2);
        if (linearLayout2 != null && linearLayout3 != null) {
            int[] iArr = this.f965E;
            if (iArr == null || iArr.length == 0) {
                this.f965E = getResources().getIntArray(R.array.digital_clock_palette_colors);
            }
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.color_dot_spacing);
            int width = linearLayout2.getWidth();
            if (width <= 0 && (liquidGlassView = this.f1008v) != null && liquidGlassView.getWidth() > 0) {
                width = this.f1008v.getWidth() - getResources().getDimensionPixelSize(R.dimen.digital_clock_card_padding);
            }
            if (width <= 0) {
                width = getResources().getDisplayMetrics().widthPixels - getResources().getDimensionPixelSize(R.dimen.digital_clock_card_margin);
            }
            int i7 = width / 8;
            int max = Math.max(getResources().getDimensionPixelSize(R.dimen.digital_clock_min_dot_size), (int) ((i7 - dimensionPixelSize) / 1.2f));
            int i8 = (int) (max * 1.35f);
            boolean z6 = this.f994k0;
            ArrayList arrayList = this.f964D;
            int i9 = 0;
            if (z6 && arrayList.size() == this.f965E.length) {
                if (this.f998m0 != z5) {
                    this.f998m0 = z5;
                    View view = this.f1000n0;
                    if (view != null) {
                        view.setBackground(new r(getContext(), z5));
                    }
                }
                if (width != this.f996l0 && width > 0) {
                    this.f996l0 = width;
                    while (i9 < this.f965E.length) {
                        if (i9 < 8) {
                            linearLayout = linearLayout2;
                        } else {
                            linearLayout = linearLayout3;
                        }
                        if (i9 < 8) {
                            i6 = i9;
                        } else {
                            i6 = i9 - 8;
                        }
                        if (i6 < linearLayout.getChildCount() && (layoutParams = (childAt = linearLayout.getChildAt(i6)).getLayoutParams()) != null && (layoutParams.width != i7 || layoutParams.height != i8)) {
                            layoutParams.width = i7;
                            layoutParams.height = i8;
                            childAt.setLayoutParams(layoutParams);
                        }
                        View view2 = (View) arrayList.get(i9);
                        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                        if (layoutParams2 != null && (layoutParams2.width != max || layoutParams2.height != max)) {
                            layoutParams2.width = max;
                            layoutParams2.height = max;
                            view2.setLayoutParams(layoutParams2);
                        }
                        i9++;
                    }
                    return;
                }
                return;
            }
            linearLayout2.removeAllViews();
            linearLayout3.removeAllViews();
            arrayList.clear();
            this.f1000n0 = null;
            while (true) {
                int[] iArr2 = this.f965E;
                if (i9 < iArr2.length) {
                    int i10 = iArr2[i9];
                    FrameLayout frameLayout = new FrameLayout(getContext());
                    frameLayout.setLayoutParams(new LinearLayout.LayoutParams(i7, i8));
                    View view3 = new View(getContext());
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(max, max);
                    layoutParams3.gravity = 17;
                    view3.setLayoutParams(layoutParams3);
                    if (i10 == 0) {
                        this.f1000n0 = view3;
                        view3.setBackground(new r(getContext(), z5));
                    } else {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(1);
                        gradientDrawable.setColor(i10);
                        if (i10 == -1) {
                            gradientDrawable.setStroke((int) (getResources().getDisplayMetrics().density * 1.0f), android.support.v4.media.session.i.l(getContext(), R.color.digital_clock_stroke_light));
                        }
                        view3.setBackground(gradientDrawable);
                    }
                    if (i10 == this.f963C) {
                        f6 = 1.2f;
                    } else {
                        f6 = 1.0f;
                    }
                    view3.setScaleX(f6);
                    view3.setScaleY(f6);
                    arrayList.add(view3);
                    frameLayout.setOnClickListener(new g(i10, 0, this));
                    frameLayout.addView(view3);
                    if (i9 < 8) {
                        linearLayout2.addView(frameLayout);
                    } else {
                        linearLayout3.addView(frameLayout);
                    }
                    i9++;
                } else {
                    this.f994k0 = true;
                    this.f996l0 = width;
                    this.f998m0 = z5;
                    return;
                }
            }
        }
    }

    public final void a(float f6, long j6, PathInterpolator pathInterpolator, Runnable runnable) {
        int i6 = 0;
        ValueAnimator valueAnimator = this.f966F;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f966F.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f969I, f6);
        this.f966F = ofFloat;
        ofFloat.setDuration(j6);
        this.f966F.setInterpolator(pathInterpolator);
        this.f966F.addUpdateListener(new k(i6, this));
        this.f966F.addListener(new p(this, f6, runnable));
        this.f966F.start();
    }

    public final void b(float f6) {
        int i6;
        float max = Math.max(0.0f, Math.min(1.0f, f6));
        this.f969I = max;
        F f7 = this.f968H;
        if (f7 != null) {
            f7.b(max);
        }
        if (this.f1008v != null) {
            View activeFrontFlipWidget = getActiveFrontFlipWidget();
            int i7 = this.f974N;
            if (i7 > 0 && (i6 = this.f975O) > 0 && activeFrontFlipWidget != null) {
                float f8 = this.f969I;
                float f9 = 1.0f - f8;
                float f10 = this.f970J * f9;
                float f11 = this.f971K * f9;
                float f12 = this.f972L * f9;
                float f13 = this.f973M * f9;
                float f14 = (4.0f * f8 * f9 * 0.06f) + 1.0f;
                float f15 = (((this.f976P - i7) * f8) + i7) * f14;
                float f16 = (((this.f977Q - i6) * f8) + i6) * f14;
                float f17 = f8 * 180.0f;
                if (f8 < 0.5f) {
                    if (this.f1008v.getVisibility() != 4) {
                        this.f1008v.setVisibility(4);
                        this.f1008v.setTranslationX(0.0f);
                        this.f1008v.setTranslationY(0.0f);
                        this.f1008v.setScaleX(1.0f);
                        this.f1008v.setScaleY(1.0f);
                        this.f1008v.setRotationY(0.0f);
                    }
                    if (activeFrontFlipWidget.getVisibility() != 0) {
                        activeFrontFlipWidget.setVisibility(0);
                    }
                    activeFrontFlipWidget.setTranslationX(f10);
                    activeFrontFlipWidget.setTranslationY(f11);
                    activeFrontFlipWidget.setScaleX(f15 / this.f974N);
                    activeFrontFlipWidget.setScaleY(f16 / this.f975O);
                    activeFrontFlipWidget.setRotationY(this.f978R * f17);
                    if (activeFrontFlipWidget instanceof LiquidGlassView) {
                        LiquidGlassView liquidGlassView = (LiquidGlassView) activeFrontFlipWidget;
                        if (liquidGlassView.B()) {
                            liquidGlassView.b0();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (activeFrontFlipWidget.getVisibility() != 4) {
                    activeFrontFlipWidget.setVisibility(4);
                    activeFrontFlipWidget.setTranslationX(0.0f);
                    activeFrontFlipWidget.setTranslationY(0.0f);
                    activeFrontFlipWidget.setScaleX(1.0f);
                    activeFrontFlipWidget.setScaleY(1.0f);
                    activeFrontFlipWidget.setRotationY(0.0f);
                }
                if (this.f1008v.getVisibility() != 0) {
                    this.f1008v.setVisibility(0);
                }
                this.f1008v.setTranslationX(f12);
                this.f1008v.setTranslationY(f13);
                this.f1008v.setScaleX(f15 / Math.max(1, this.f976P));
                this.f1008v.setScaleY(f16 / Math.max(1, this.f977Q));
                this.f1008v.setRotationY((f17 - 180.0f) * this.f978R);
                if (this.f1008v.B()) {
                    this.f1008v.b0();
                }
                View activePreviewWidget = getActivePreviewWidget();
                if (activePreviewWidget instanceof LiquidGlassView) {
                    LiquidGlassView liquidGlassView2 = (LiquidGlassView) activePreviewWidget;
                    if (liquidGlassView2.B()) {
                        liquidGlassView2.b0();
                        return;
                    }
                    return;
                }
                return;
            }
            this.f1008v.setVisibility(0);
            float f18 = this.f969I;
            float f19 = (1.0f - f18) * (-90.0f);
            float f20 = (f18 * 0.15f) + 0.85f;
            this.f1008v.setRotationY(f19);
            this.f1008v.setScaleX(f20);
            this.f1008v.setScaleY(f20);
            this.f1008v.setAlpha(this.f969I);
        }
    }

    public final void c(String str, String str2, List list) {
        if (list == null) {
            return;
        }
        this.f986c0 = true;
        try {
            String string = getResources().getString(R.string.digital_clock_default_city_code);
            String string2 = getResources().getString(R.string.digital_clock_current_location);
            int rawOffset = TimeZone.getDefault().getRawOffset();
            ArrayList arrayList = this.f983W;
            arrayList.clear();
            arrayList.add(new q(string, string2, string, rawOffset));
            arrayList.addAll(list);
            ArrayAdapter arrayAdapter = this.f984a0;
            if (arrayAdapter != null) {
                arrayAdapter.notifyDataSetChanged();
            }
            int i6 = 0;
            while (true) {
                if (i6 < arrayList.size()) {
                    q qVar = (q) arrayList.get(i6);
                    if (qVar.f947c.equalsIgnoreCase(str) || qVar.f945a.equalsIgnoreCase(str2)) {
                        break;
                    } else {
                        i6++;
                    }
                } else {
                    i6 = 0;
                    break;
                }
            }
            Spinner spinner = this.f962B;
            if (spinner != null) {
                spinner.setSelection(i6, false);
            }
            this.f986c0 = false;
        } catch (Throwable th) {
            this.f986c0 = false;
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1 && !this.f967G) {
            g();
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        requestDisallowInterceptTouchEvent(true);
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    public final void e(View view, int[] iArr, int[] iArr2) {
        float f6;
        Workspace workspace;
        Launcher launcher;
        if (!l() && (launcher = this.f997m) != null && launcher.getWorkspace() != null) {
            f6 = this.f997m.getWorkspace().getScaleX();
        } else {
            f6 = 1.0f;
        }
        if (f6 <= 0.01f) {
            f6 = 1.0f;
        }
        int[] iArr3 = new int[2];
        view.getLocationOnScreen(iArr3);
        if (Math.abs(f6 - 1.0f) < 0.01f) {
            iArr[0] = iArr3[0];
            iArr[1] = iArr3[1];
            iArr2[0] = view.getWidth();
            iArr2[1] = view.getHeight();
            return;
        }
        Launcher launcher2 = this.f997m;
        if (launcher2 != null) {
            workspace = launcher2.getWorkspace();
        } else {
            workspace = null;
        }
        if (workspace != null && workspace.getWidth() > 0 && workspace.getHeight() > 0) {
            workspace.getLocationOnScreen(new int[2]);
            float width = (workspace.getWidth() * 0.5f) + r2[0];
            float height = (workspace.getHeight() * 0.5f) + r2[1];
            float f7 = ((iArr3[1] - height) / f6) + height;
            float width2 = view.getWidth() / f6;
            iArr[0] = Math.round(((iArr3[0] - width) / f6) + width);
            iArr[1] = Math.round(f7);
            iArr2[0] = Math.round(width2);
            iArr2[1] = Math.round(view.getHeight() / f6);
            return;
        }
        iArr[0] = iArr3[0];
        iArr[1] = iArr3[1];
        iArr2[0] = view.getWidth();
        iArr2[1] = view.getHeight();
    }

    public final void f() {
        ValueAnimator valueAnimator = this.f966F;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f966F.cancel();
        }
        this.f967G = false;
        this.f985b0++;
        this.f987d0 = null;
        this.f988e0 = null;
        this.f0 = null;
        this.f983W.clear();
        ArrayAdapter arrayAdapter = this.f984a0;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
        n();
        F f6 = this.f968H;
        if (f6 != null) {
            f6.e();
        }
        LiquidGlassView liquidGlassView = this.f1008v;
        if (liquidGlassView != null) {
            liquidGlassView.q();
            this.f1008v.setTranslationX(0.0f);
            this.f1008v.setTranslationY(0.0f);
            this.f1008v.setScaleX(1.0f);
            this.f1008v.setScaleY(1.0f);
            this.f1008v.setRotationY(0.0f);
        }
        DigitalClockWidget_2x2 digitalClockWidget_2x2 = this.f1001o;
        if (digitalClockWidget_2x2 != null) {
            digitalClockWidget_2x2.q();
        }
        AnalogClockWidget_2x2 analogClockWidget_2x2 = this.f1002p;
        if (analogClockWidget_2x2 != null) {
            analogClockWidget_2x2.q();
        }
        DigitalClockWidget_2x2 digitalClockWidget_2x22 = this.f1012z;
        if (digitalClockWidget_2x22 != null) {
            digitalClockWidget_2x22.q();
            this.f1012z.setTranslationX(0.0f);
            this.f1012z.setTranslationY(0.0f);
            this.f1012z.setScaleX(1.0f);
            this.f1012z.setScaleY(1.0f);
            this.f1012z.setRotationY(0.0f);
        }
        AnalogClockWidget_2x2 analogClockWidget_2x22 = this.f961A;
        if (analogClockWidget_2x22 != null) {
            analogClockWidget_2x22.q();
            this.f961A.setTranslationX(0.0f);
            this.f961A.setTranslationY(0.0f);
            this.f961A.setScaleX(1.0f);
            this.f961A.setScaleY(1.0f);
            this.f961A.setRotationY(0.0f);
        }
        ViewGroup viewGroup = this.f1007u;
        if (viewGroup != null) {
            viewGroup.removeView(this);
            return;
        }
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
        }
    }

    public final void g() {
        if (this.f967G) {
            return;
        }
        this.f967G = true;
        ValueAnimator valueAnimator = this.f966F;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f966F.cancel();
        }
        LiquidGlassView activeSourceGlassWidget = getActiveSourceGlassWidget();
        if (activeSourceGlassWidget != null && activeSourceGlassWidget.f17900G0) {
            Launcher launcher = this.f997m;
            if (launcher != null && launcher.getLiquidGlassBackdropManager() != null) {
                activeSourceGlassWidget.setBackdropManager(this.f997m.getLiquidGlassBackdropManager());
            }
            activeSourceGlassWidget.q();
        }
        View activeFrontFlipWidget = getActiveFrontFlipWidget();
        if (activeFrontFlipWidget instanceof LiquidGlassView) {
            ((LiquidGlassView) activeFrontFlipWidget).q();
        }
        View activePreviewWidget = getActivePreviewWidget();
        if (activePreviewWidget instanceof LiquidGlassView) {
            ((LiquidGlassView) activePreviewWidget).q();
        }
        F f6 = this.f968H;
        if (f6 != null) {
            f6.j(false);
        }
        a(0.0f, 400L, f954p0, new e(this, 0));
    }

    public F getDepthBlurHelper() {
        return this.f968H;
    }

    public final void j(String str, String str2) {
        char c6;
        String format;
        String str3;
        this.f983W.clear();
        String string = getResources().getString(R.string.digital_clock_default_city_code);
        this.f983W.add(new q(string, getResources().getString(R.string.digital_clock_current_location), string, TimeZone.getDefault().getRawOffset()));
        List list = f958t0;
        if (list != null) {
            this.f983W.addAll(list);
            return;
        }
        q qVar = null;
        if (str != null && !str.isEmpty() && !str.equalsIgnoreCase("LOCAL") && !str.equals(getResources().getString(R.string.digital_clock_default_city_code))) {
            try {
                int offset = TimeZone.getTimeZone(str).getOffset(System.currentTimeMillis());
                int i6 = offset / 3600000;
                int abs = Math.abs((offset / 60000) % 60);
                if (offset == 0) {
                    format = "GMT+00:00";
                } else {
                    Locale locale = Locale.US;
                    if (offset >= 0) {
                        c6 = '+';
                    } else {
                        c6 = '-';
                    }
                    format = String.format(locale, "GMT%c%02d:%02d", Character.valueOf(c6), Integer.valueOf(Math.abs(i6)), Integer.valueOf(abs));
                }
                if (str.contains("/")) {
                    str3 = str.substring(str.lastIndexOf(47) + 1).replace('_', ' ');
                } else {
                    str3 = str;
                }
                if (str2 == null || str2.isEmpty()) {
                    if (str3.length() >= 11) {
                        str2 = str3.substring(0, 11).toUpperCase(Locale.US);
                    } else {
                        str2 = str3.toUpperCase(Locale.US);
                    }
                }
                Locale locale2 = Locale.US;
                qVar = new q(str2, "(" + format + ") " + str3, str, offset);
            } catch (Throwable unused) {
            }
        }
        if (qVar != null && !qVar.f947c.equalsIgnoreCase(string)) {
            this.f983W.add(qVar);
        }
    }

    public final void k() {
        boolean z5;
        boolean z6;
        int i6;
        LiquidGlassView liquidGlassView;
        int i7;
        int i8;
        Launcher launcher = this.f997m;
        if (launcher != null) {
            z5 = launcher.isDarkMode;
        } else if ((getResources().getConfiguration().uiMode & 48) == 32) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.f997m != null && Launcher.isUseLiquidGlass) {
            z6 = true;
        } else {
            z6 = false;
        }
        View findViewById = findViewById(R.id.timezone_container);
        int l2 = android.support.v4.media.session.i.l(getContext(), R.color.digital_clock_container_dark);
        int l5 = android.support.v4.media.session.i.l(getContext(), R.color.digital_clock_container_light);
        int l6 = android.support.v4.media.session.i.l(getContext(), R.color.digital_clock_card_light);
        if (z6 && (liquidGlassView = this.f1008v) != null) {
            liquidGlassView.setGlassEnabled(true);
            Bitmap bitmap = null;
            this.f1008v.setBackdropManager(null);
            LinearLayoutRound linearLayoutRound = this.f1009w;
            if (linearLayoutRound != null) {
                linearLayoutRound.setBackgroundColor(0);
            }
            Launcher launcher2 = this.f997m;
            if (launcher2 != null) {
                bitmap = launcher2.getBlurGlassWallpaper();
            }
            Bitmap bitmap2 = bitmap;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                if (this.f997m.getBlurWallpaperProvider() != null) {
                    i7 = this.f997m.getBlurWallpaperProvider().m();
                } else {
                    i7 = 0;
                }
                if (this.f997m.getBlurWallpaperProvider() != null) {
                    i8 = this.f997m.getBlurWallpaperProvider().l();
                } else {
                    i8 = 0;
                }
                this.f1008v.R(bitmap2, 0, 0, false, i7, i8);
            }
        } else {
            LiquidGlassView liquidGlassView2 = this.f1008v;
            if (liquidGlassView2 != null) {
                liquidGlassView2.setGlassEnabled(false);
            }
            if (this.f1009w != null) {
                Context context = getContext();
                if (z5) {
                    i6 = R.color.folder_color_dark;
                } else {
                    i6 = R.color.folder_color;
                }
                this.f1009w.setBackgroundColor(android.support.v4.media.session.i.l(context, i6));
            }
        }
        if (findViewById != null) {
            if (z5) {
                l5 = l2;
            }
            findViewById.setBackgroundColor(l5);
        }
        ArrayAdapter arrayAdapter = this.f984a0;
        if (arrayAdapter == null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(getContext(), R.layout.spinner_timezone_item, this.f983W);
            this.f984a0 = arrayAdapter2;
            arrayAdapter2.setDropDownViewResource(R.layout.spinner_timezone_dropdown_item);
            this.f962B.setAdapter((SpinnerAdapter) this.f984a0);
        } else {
            arrayAdapter.notifyDataSetChanged();
        }
        if (!z5) {
            l2 = l6;
        }
        if (!this.f991i0 || this.f990h0 != l2 || this.f989g0 == null) {
            n3.c cVar = new n3.c(l2, getResources().getDimensionPixelSize(R.dimen.digital_clock_card_radius));
            this.f989g0 = cVar;
            this.f990h0 = l2;
            this.f991i0 = true;
            this.f962B.setPopupBackgroundDrawable(cVar);
            this.f962B.setDropDownVerticalOffset(getResources().getDimensionPixelSize(R.dimen.digital_clock_popup_offset));
        }
        if (!this.f992j0) {
            this.f992j0 = true;
            this.f962B.setOnItemSelectedListener(new m(0, this));
            View findViewById2 = findViewById(R.id.btn_save_widget);
            if (findViewById2 != null) {
                findViewById2.setOnClickListener(new C3.b(1, this));
            }
        }
        setupColorPalette(z5);
    }

    public final boolean l() {
        Object obj;
        Launcher launcher = this.f997m;
        if (launcher != null && launcher.isOpeningLeftPage()) {
            return true;
        }
        View view = this.f999n;
        if (view == null) {
            return false;
        }
        while (view != null) {
            if ((view instanceof ViewOnClickListenerC1988d) || view.getClass().getName().contains("leftpage") || view.getClass().getName().contains("LeftPage")) {
                return true;
            }
            if (view.getParent() instanceof View) {
                obj = view.getParent();
            } else {
                obj = null;
            }
            view = (View) obj;
        }
        return false;
    }

    public final void m() {
        ArrayList arrayList;
        q qVar;
        boolean z5;
        String str;
        boolean z6;
        boolean z7;
        float f6;
        Context context = getContext();
        Context context2 = this.f997m;
        if (context2 == null) {
            context2 = context;
        }
        SharedPreferences x2 = e5.b.x(context2);
        String string = context.getString(R.string.digital_clock_default_city_code);
        int l2 = android.support.v4.media.session.i.l(context, R.color.digital_clock_default_text_color);
        boolean z8 = false;
        if (this.f1005s) {
            AnalogClockWidget_2x2 analogClockWidget_2x2 = this.f1002p;
            if (analogClockWidget_2x2 != null) {
                if (!analogClockWidget_2x2.f17900G0) {
                    if (analogClockWidget_2x2.getClockView() != null && this.f1002p.getClockView().f19487o) {
                        l2 = this.f1002p.getClockView().getCustomColor();
                    }
                }
                l2 = 0;
            }
        } else {
            DigitalClockWidget_2x2 digitalClockWidget_2x2 = this.f1001o;
            if (digitalClockWidget_2x2 != null) {
                if (!digitalClockWidget_2x2.f17900G0) {
                    if (digitalClockWidget_2x2.getClockView() != null && this.f1001o.getClockView().f19564o) {
                        l2 = this.f1001o.getClockView().getCustomColor();
                    }
                }
                l2 = 0;
            }
        }
        String string2 = x2.getString("digital_clock_city_code_" + this.f1006t, string);
        String string3 = x2.getString("digital_clock_timezone_id_" + this.f1006t, string);
        if (x2.contains("digital_clock_color_theme_" + this.f1006t)) {
            l2 = x2.getInt("digital_clock_color_theme_" + this.f1006t, l2);
        }
        int i6 = 0;
        while (true) {
            arrayList = this.f983W;
            if (i6 < arrayList.size()) {
                q qVar2 = (q) arrayList.get(i6);
                if (qVar2.f947c.equalsIgnoreCase(string3) || qVar2.f945a.equalsIgnoreCase(string2)) {
                    break;
                } else {
                    i6++;
                }
            } else {
                i6 = 0;
                break;
            }
        }
        Spinner spinner = this.f962B;
        if (spinner != null) {
            spinner.setSelection(i6, false);
        }
        this.f963C = l2;
        if (this.f965E != null) {
            for (int i7 = 0; i7 < this.f965E.length; i7++) {
                ArrayList arrayList2 = this.f964D;
                if (i7 < arrayList2.size()) {
                    View view = (View) arrayList2.get(i7);
                    view.animate().cancel();
                    if (this.f965E[i7] == this.f963C) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    float f7 = 1.0f;
                    if (z7) {
                        f6 = 1.2f;
                    } else {
                        f6 = 1.0f;
                    }
                    view.setScaleX(f6);
                    if (z7) {
                        f7 = 1.2f;
                    }
                    view.setScaleY(f7);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            qVar = (q) arrayList.get(Math.max(0, Math.min(i6, arrayList.size() - 1)));
        } else {
            qVar = null;
        }
        if (qVar != null) {
            string2 = qVar.f945a;
        }
        if (qVar != null) {
            string3 = qVar.f947c;
        }
        if (!string.equalsIgnoreCase(string2) && !string.equalsIgnoreCase(string3)) {
            z5 = false;
        } else {
            z5 = true;
        }
        String id = TimeZone.getDefault().getID();
        if (z5) {
            T1.j jVar = DigitalClockView.f19513p0;
            str = T1.j.m(id);
        } else {
            str = string2;
        }
        if (z5) {
            Typeface typeface = AnalogClockView.f19426Q0;
            string2 = com.bumptech.glide.d.q(id);
        }
        if (z5) {
            string3 = id;
        }
        DigitalClockWidget_2x2 digitalClockWidget_2x22 = this.f1010x;
        if (digitalClockWidget_2x22 != null) {
            int i8 = this.f963C;
            DigitalClockView digitalClockView = digitalClockWidget_2x22.f18613b1;
            if (digitalClockView != null) {
                digitalClockView.d(i8, str, string3);
            }
            if (i8 == 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            digitalClockWidget_2x22.setLiquidGlassEnabled(z6);
            digitalClockWidget_2x22.h1 = true;
        }
        AnalogClockWidget_2x2 analogClockWidget_2x22 = this.f1011y;
        if (analogClockWidget_2x22 != null) {
            int i9 = this.f963C;
            AnalogClockView analogClockView = analogClockWidget_2x22.f18467b1;
            if (analogClockView != null) {
                analogClockView.e(i9, string2, string3);
            }
            if (i9 == 0) {
                z8 = true;
            }
            analogClockWidget_2x22.setLiquidGlassEnabled(z8);
            analogClockWidget_2x22.h1 = true;
        }
        p();
    }

    public final void n() {
        View view = this.f999n;
        if (view != null) {
            view.animate().cancel();
            this.f999n.setRotationY(0.0f);
            this.f999n.setScaleX(1.0f);
            this.f999n.setScaleY(1.0f);
            this.f999n.setTranslationX(0.0f);
            this.f999n.setTranslationY(0.0f);
            this.f999n.setAlpha(1.0f);
            this.f999n.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:260:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:305:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(Launcher launcher, View view, int i6, ViewGroup viewGroup) {
        View view2;
        boolean z5;
        DigitalClockView digitalClockView;
        AnalogClockView analogClockView;
        Launcher launcher2;
        DigitalClockWidget_2x2 digitalClockWidget_2x2;
        AnalogClockWidget_2x2 analogClockWidget_2x2;
        DigitalClockWidget_2x2 digitalClockWidget_2x22;
        AnalogClockWidget_2x2 analogClockWidget_2x22;
        boolean z6;
        View view3;
        DigitalClockView digitalClockView2;
        int i7;
        LiquidGlassView liquidGlassView;
        DigitalClockWidget_2x2 digitalClockWidget_2x23;
        AnalogClockWidget_2x2 analogClockWidget_2x23;
        Context context;
        DigitalClockWidget_2x2 digitalClockWidget_2x24;
        DigitalClockWidget_2x2 digitalClockWidget_2x25;
        char c6;
        float f6;
        View[] viewArr;
        View dragLayer;
        int i8;
        int i9;
        int[] iArr;
        Bitmap bitmap;
        final Bitmap bitmap2;
        ViewOnClickListenerC1988d viewOnClickListenerC1988d;
        AnalogClockWidget_2x2 analogClockWidget_2x24;
        AnalogClockWidget_2x2 analogClockWidget_2x25;
        Launcher launcher3;
        int[] iArr2;
        int i10;
        AnalogClockView analogClockView2;
        int i11;
        DigitalClockWidget_2x2 digitalClockWidget_2x26;
        AnalogClockWidget_2x2 analogClockWidget_2x26;
        DigitalClockWidget_2x2 digitalClockWidget_2x27;
        AnalogClockWidget_2x2 analogClockWidget_2x27;
        int i12 = 1;
        this.f997m = launcher;
        if (view == null) {
            view2 = null;
        } else {
            View view4 = view;
            while (true) {
                if (view4 != null) {
                    if (view4 instanceof C1553a2) {
                        view2 = (C1553a2) view4;
                        break;
                    }
                    Object parent = view4.getParent();
                    if (parent instanceof View) {
                        view4 = (View) parent;
                    } else {
                        view4 = null;
                    }
                } else {
                    view2 = view;
                    break;
                }
            }
        }
        this.f999n = view2;
        if (this.f968H == null && this.f997m != null) {
            this.f968H = new F(this.f997m, this);
        }
        F f7 = this.f968H;
        if (f7 != null) {
            f7.f24566c = this.f999n;
        }
        View view5 = this.f999n;
        if (view5 instanceof C1553a2) {
            C1553a2 c1553a2 = (C1553a2) view5;
            c1553a2.cancelLongPress();
            c1553a2.removeCallbacks(c1553a2.f17560K);
            ObjectAnimator objectAnimator = c1553a2.f17554E;
            if (objectAnimator != null && objectAnimator.isRunning()) {
                c1553a2.f17554E.cancel();
            }
            ObjectAnimator objectAnimator2 = c1553a2.f17555F;
            if (objectAnimator2 != null && objectAnimator2.isRunning()) {
                c1553a2.f17555F.cancel();
            }
            c1553a2.f17553D = false;
            c1553a2.setScaleX(1.0f);
            c1553a2.setScaleY(1.0f);
        } else if (view5 != null) {
            view5.animate().cancel();
            this.f999n.setScaleX(1.0f);
            this.f999n.setScaleY(1.0f);
        }
        DigitalClockWidget_2x2 i13 = i(this.f999n);
        AnalogClockWidget_2x2 h6 = h(this.f999n);
        this.f1001o = i13;
        this.f1002p = h6;
        try {
            if (h6 == null) {
                View view6 = this.f999n;
                if (!(view6 instanceof AnalogClockWidget_2x2) && !(view6 instanceof AnalogClockView)) {
                    z5 = false;
                    this.f1005s = z5;
                    if (i13 == null) {
                        digitalClockView = i13.getClockView();
                    } else {
                        digitalClockView = null;
                    }
                    this.f1003q = digitalClockView;
                    if (h6 == null) {
                        analogClockView = h6.getClockView();
                    } else {
                        View view7 = this.f999n;
                        if (view7 instanceof AnalogClockView) {
                            analogClockView = (AnalogClockView) view7;
                        } else {
                            analogClockView = null;
                        }
                    }
                    this.f1004r = analogClockView;
                    this.f1006t = i6;
                    if (i6 <= 0 && i13 != null) {
                        this.f1006t = i13.getWidgetId();
                    }
                    if (this.f1006t <= 0 && h6 != null) {
                        this.f1006t = h6.getWidgetId();
                    }
                    if (this.f1006t <= 0) {
                        View view8 = this.f999n;
                        if (view8 instanceof C1553a2) {
                            this.f1006t = ((C1553a2) view8).getAppWidgetId();
                        }
                    }
                    launcher2 = this.f997m;
                    if (launcher2 != null && launcher2.getLiquidGlassBackdropManager() != null) {
                        C1957e liquidGlassBackdropManager = this.f997m.getLiquidGlassBackdropManager();
                        digitalClockWidget_2x26 = this.f1012z;
                        if (digitalClockWidget_2x26 != null) {
                            digitalClockWidget_2x26.setBackdropManager(liquidGlassBackdropManager);
                        }
                        analogClockWidget_2x26 = this.f961A;
                        if (analogClockWidget_2x26 != null) {
                            analogClockWidget_2x26.setBackdropManager(liquidGlassBackdropManager);
                        }
                        digitalClockWidget_2x27 = this.f1010x;
                        if (digitalClockWidget_2x27 != null) {
                            digitalClockWidget_2x27.setBackdropManager(liquidGlassBackdropManager);
                        }
                        analogClockWidget_2x27 = this.f1011y;
                        if (analogClockWidget_2x27 != null) {
                            analogClockWidget_2x27.setBackdropManager(liquidGlassBackdropManager);
                        }
                    }
                    digitalClockWidget_2x2 = this.f1010x;
                    int i14 = 8;
                    if (digitalClockWidget_2x2 != null) {
                        digitalClockWidget_2x2.setOverlayCloneMode(true);
                        DigitalClockWidget_2x2 digitalClockWidget_2x28 = this.f1010x;
                        if (this.f1005s) {
                            i11 = 8;
                        } else {
                            i11 = 0;
                        }
                        digitalClockWidget_2x28.setVisibility(i11);
                    }
                    analogClockWidget_2x2 = this.f1011y;
                    if (analogClockWidget_2x2 != null) {
                        analogClockWidget_2x2.setOverlayCloneMode(true);
                        AnalogClockWidget_2x2 analogClockWidget_2x28 = this.f1011y;
                        if (this.f1005s) {
                            i14 = 0;
                        }
                        analogClockWidget_2x28.setVisibility(i14);
                    }
                    digitalClockWidget_2x22 = this.f1012z;
                    if (digitalClockWidget_2x22 != null) {
                        digitalClockWidget_2x22.setOverlayCloneMode(true);
                        this.f1012z.setVisibility(4);
                    }
                    analogClockWidget_2x22 = this.f961A;
                    if (analogClockWidget_2x22 != null) {
                        analogClockWidget_2x22.setOverlayCloneMode(true);
                        this.f961A.setVisibility(4);
                    }
                    z6 = this.f1005s;
                    if (!z6 && (analogClockView2 = this.f1004r) != null) {
                        int[] savedHomescreenLocation = analogClockView2.getSavedHomescreenLocation();
                        int i15 = savedHomescreenLocation[0];
                        if (i15 == 0 && savedHomescreenLocation[1] == 0) {
                            this.f1004r.getLocationOnScreen(this.f993k);
                            AnalogClockView analogClockView3 = this.f1004r;
                            int[] iArr3 = this.f993k;
                            int i16 = iArr3[0];
                            int i17 = iArr3[1];
                            int[] iArr4 = analogClockView3.f19495s;
                            iArr4[0] = i16;
                            iArr4[1] = i17;
                            analogClockView3.f19497t = true;
                        } else {
                            int[] iArr5 = this.f993k;
                            iArr5[0] = i15;
                            iArr5[1] = savedHomescreenLocation[1];
                        }
                    } else if (z6 && (digitalClockView2 = this.f1003q) != null) {
                        int[] savedHomescreenLocation2 = digitalClockView2.getSavedHomescreenLocation();
                        int i18 = savedHomescreenLocation2[0];
                        if (i18 == 0 && savedHomescreenLocation2[1] == 0) {
                            this.f1003q.getLocationOnScreen(this.f993k);
                            DigitalClockView digitalClockView3 = this.f1003q;
                            int[] iArr6 = this.f993k;
                            int i19 = iArr6[0];
                            int i20 = iArr6[1];
                            int[] iArr7 = digitalClockView3.f19569s;
                            iArr7[0] = i19;
                            iArr7[1] = i20;
                            digitalClockView3.f19570t = true;
                        } else {
                            int[] iArr8 = this.f993k;
                            iArr8[0] = i18;
                            iArr8[1] = savedHomescreenLocation2[1];
                        }
                    } else {
                        view3 = this.f999n;
                        if (view3 == null) {
                            view3.getLocationOnScreen(this.f993k);
                        } else {
                            int[] iArr9 = this.f993k;
                            iArr9[0] = 0;
                            iArr9[1] = 0;
                        }
                    }
                    i7 = getResources().getDisplayMetrics().widthPixels;
                    int i21 = getResources().getDisplayMetrics().heightPixels;
                    if (f956r0 != i7 && f957s0 == i21 && ((i10 = (iArr2 = f955q0)[0]) != 0 || iArr2[1] != 0)) {
                        int[] iArr10 = this.f995l;
                        iArr10[0] = i10;
                        iArr10[1] = iArr2[1];
                    } else {
                        int[] iArr11 = this.f995l;
                        iArr11[0] = 0;
                        iArr11[1] = 0;
                    }
                    this.f1007u = viewGroup;
                    this.f967G = false;
                    this.f969I = 0.0f;
                    this.f970J = 0.0f;
                    this.f971K = 0.0f;
                    this.f972L = 0.0f;
                    this.f973M = 0.0f;
                    liquidGlassView = this.f1008v;
                    if (liquidGlassView != null) {
                        liquidGlassView.setTranslationX(0.0f);
                        this.f1008v.setTranslationY(0.0f);
                        this.f1008v.setScaleX(1.0f);
                        this.f1008v.setScaleY(1.0f);
                        this.f1008v.setRotationY(0.0f);
                        this.f1008v.setAlpha(1.0f);
                        this.f1008v.q();
                    }
                    digitalClockWidget_2x23 = this.f1012z;
                    if (digitalClockWidget_2x23 != null) {
                        digitalClockWidget_2x23.setTranslationX(0.0f);
                        this.f1012z.setTranslationY(0.0f);
                        this.f1012z.setScaleX(1.0f);
                        this.f1012z.setScaleY(1.0f);
                        this.f1012z.setRotationY(0.0f);
                        this.f1012z.setAlpha(1.0f);
                        this.f1012z.q();
                    }
                    analogClockWidget_2x23 = this.f961A;
                    if (analogClockWidget_2x23 != null) {
                        analogClockWidget_2x23.setTranslationX(0.0f);
                        this.f961A.setTranslationY(0.0f);
                        this.f961A.setScaleX(1.0f);
                        this.f961A.setScaleY(1.0f);
                        this.f961A.setRotationY(0.0f);
                        this.f961A.setAlpha(1.0f);
                        this.f961A.q();
                    }
                    if (l() && (launcher3 = this.f997m) != null) {
                        launcher3.showBlurWallpaperBackground(1.0f);
                    }
                    context = this.f997m;
                    if (context == null) {
                        context = getContext();
                    }
                    SharedPreferences x2 = e5.b.x(context);
                    String string = getResources().getString(R.string.digital_clock_default_city_code);
                    String string2 = x2.getString("digital_clock_city_code_" + this.f1006t, string);
                    String string3 = x2.getString("digital_clock_timezone_id_" + this.f1006t, string);
                    this.f987d0 = null;
                    this.f988e0 = null;
                    this.f0 = null;
                    this.f986c0 = true;
                    j(string3, string2);
                    k();
                    m();
                    this.f986c0 = false;
                    if (f958t0 == null) {
                        int i22 = this.f985b0 + 1;
                        this.f985b0 = i22;
                        new Thread(new i(this, i22, string3, string2, 0), "TiOS-WorldTzLoader").start();
                    }
                    if (!this.f1005s) {
                        AnalogClockWidget_2x2 analogClockWidget_2x29 = this.f961A;
                        if (analogClockWidget_2x29 != null && (analogClockWidget_2x25 = this.f1002p) != null) {
                            analogClockWidget_2x29.J0(analogClockWidget_2x25);
                        } else if (analogClockWidget_2x29 != null && (analogClockWidget_2x24 = this.f1011y) != null) {
                            analogClockWidget_2x29.J0(analogClockWidget_2x24);
                        }
                    } else {
                        DigitalClockWidget_2x2 digitalClockWidget_2x29 = this.f1012z;
                        if (digitalClockWidget_2x29 != null && (digitalClockWidget_2x25 = this.f1001o) != null) {
                            digitalClockWidget_2x29.J0(digitalClockWidget_2x25);
                        } else if (digitalClockWidget_2x29 != null && (digitalClockWidget_2x24 = this.f1010x) != null) {
                            digitalClockWidget_2x29.J0(digitalClockWidget_2x24);
                        }
                    }
                    if (this.f1007u == null) {
                        if (getParent() != null) {
                            ((ViewGroup) getParent()).removeView(this);
                        }
                        this.f1007u.addView(this, new FrameLayout.LayoutParams(-1, -1));
                        bringToFront();
                        if (this.f997m != null && Launcher.isUseLiquidGlass && this.f1008v != null) {
                            final Bitmap blurGlassWallpaper = this.f997m.getBlurGlassWallpaper();
                            View view9 = this.f999n;
                            if (view9 != null) {
                                viewArr = new View[]{this, view9};
                            } else {
                                viewArr = new View[]{this};
                            }
                            if (l() && (viewOnClickListenerC1988d = this.f997m.leftPage) != null && viewOnClickListenerC1988d.getWidth() > 0) {
                                dragLayer = this.f997m.leftPage;
                            } else {
                                dragLayer = this.f997m.getDragLayer();
                            }
                            LiquidGlassView liquidGlassView2 = this.f1008v;
                            this.f997m.getWindow();
                            ExecutorService executorService = m3.l.f22899a;
                            if (liquidGlassView2 != null) {
                                if (dragLayer != null && dragLayer.getWidth() > 0) {
                                    i8 = dragLayer.getWidth();
                                } else {
                                    i8 = 0;
                                }
                                if (dragLayer != null && dragLayer.getHeight() > 0) {
                                    i9 = dragLayer.getHeight();
                                } else {
                                    i9 = 0;
                                }
                                if (blurGlassWallpaper != null && !blurGlassWallpaper.isRecycled()) {
                                    liquidGlassView2.R(blurGlassWallpaper, 0, 0, false, i8, i9);
                                }
                                if (dragLayer != null && i8 > 0 && i9 > 0) {
                                    final int max = Math.max(1, i8 / 4);
                                    final int max2 = Math.max(1, i9 / 4);
                                    final WeakReference weakReference = new WeakReference(liquidGlassView2);
                                    if (viewArr.length > 0) {
                                        iArr = new int[viewArr.length];
                                        for (int i23 = 0; i23 < viewArr.length; i23++) {
                                            View view10 = viewArr[i23];
                                            if (view10 != null) {
                                                iArr[i23] = view10.getVisibility();
                                                view10.setVisibility(4);
                                            }
                                        }
                                    } else {
                                        iArr = null;
                                    }
                                    try {
                                        bitmap = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                                        try {
                                            Canvas canvas = new Canvas(bitmap);
                                            c6 = 0;
                                            try {
                                                canvas.scale(max / dragLayer.getWidth(), max2 / dragLayer.getHeight());
                                                dragLayer.draw(canvas);
                                            } catch (Throwable unused) {
                                                if (bitmap != null) {
                                                    try {
                                                        if (!bitmap.isRecycled()) {
                                                            bitmap.recycle();
                                                            bitmap = null;
                                                        }
                                                    } finally {
                                                        if (iArr != null) {
                                                            for (int i24 = 0; i24 < viewArr.length; i24++) {
                                                                View view11 = viewArr[i24];
                                                                if (view11 != null) {
                                                                    view11.setVisibility(iArr[i24]);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                if (iArr != null) {
                                                    for (int i25 = 0; i25 < viewArr.length; i25++) {
                                                        View view12 = viewArr[i25];
                                                        if (view12 != null) {
                                                            view12.setVisibility(iArr[i25]);
                                                        }
                                                    }
                                                }
                                                bitmap2 = bitmap;
                                                if (bitmap2 != null) {
                                                }
                                                if (this.f997m != null) {
                                                }
                                            }
                                        } catch (Throwable unused2) {
                                            c6 = 0;
                                        }
                                    } catch (Throwable unused3) {
                                        c6 = 0;
                                        bitmap = null;
                                    }
                                    bitmap2 = bitmap;
                                    if (bitmap2 != null) {
                                        final int i26 = i9;
                                        final int i27 = i8;
                                        m3.l.f22899a.execute(new Runnable() { // from class: m3.f
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                Bitmap bitmap3;
                                                Bitmap bitmap4 = blurGlassWallpaper;
                                                Bitmap bitmap5 = bitmap2;
                                                try {
                                                    bitmap3 = l.a(bitmap4, bitmap5, max, max2);
                                                    if (!bitmap5.isRecycled()) {
                                                        bitmap5.recycle();
                                                    }
                                                } catch (Throwable unused4) {
                                                    if (!bitmap5.isRecycled()) {
                                                        bitmap5.recycle();
                                                    }
                                                    bitmap3 = null;
                                                }
                                                Bitmap bitmap6 = bitmap3;
                                                Handler handler = l.f22900b;
                                                if (bitmap6 != null) {
                                                    handler.post(new com.luutinhit.launcherios.themestudio.c(weakReference, bitmap6, i27, i26, 1));
                                                }
                                            }
                                        });
                                    }
                                    if (this.f997m != null && this.f1008v != null) {
                                        F f8 = this.f968H;
                                        if (f8 != null) {
                                            f8.f24566c = this.f999n;
                                        }
                                        float f9 = getResources().getDisplayMetrics().density;
                                        float f10 = 12000.0f * f9;
                                        this.f1008v.setCameraDistance(f10);
                                        View activeFrontFlipWidget = getActiveFrontFlipWidget();
                                        if (activeFrontFlipWidget != null) {
                                            activeFrontFlipWidget.setCameraDistance(f10);
                                        }
                                        View activePreviewWidget = getActivePreviewWidget();
                                        View activeSourceWidget = getActiveSourceWidget();
                                        if (activeSourceWidget == null || activeSourceWidget.getWidth() <= 0 || activeSourceWidget.getHeight() <= 0) {
                                            activeSourceWidget = this.f999n;
                                        }
                                        if (activeSourceWidget != null && activeSourceWidget.getWidth() > 0 && activeSourceWidget.getHeight() > 0) {
                                            int[] iArr12 = new int[2];
                                            int[] iArr13 = new int[2];
                                            e(activeSourceWidget, iArr12, iArr13);
                                            this.f974N = iArr13[c6];
                                            this.f975O = iArr13[1];
                                            int i28 = iArr12[c6];
                                            int[] iArr14 = this.f993k;
                                            iArr14[c6] = i28;
                                            iArr14[1] = iArr12[1];
                                            int i29 = iArr12[c6];
                                            int i30 = iArr12[1];
                                            if (this.f1005s) {
                                                AnalogClockView analogClockView4 = this.f1004r;
                                                if (analogClockView4 != null) {
                                                    int[] iArr15 = analogClockView4.f19495s;
                                                    iArr15[c6] = i29;
                                                    iArr15[1] = i30;
                                                    analogClockView4.f19497t = true;
                                                }
                                            } else {
                                                DigitalClockView digitalClockView4 = this.f1003q;
                                                if (digitalClockView4 != null) {
                                                    int[] iArr16 = digitalClockView4.f19569s;
                                                    iArr16[c6] = i29;
                                                    iArr16[1] = i30;
                                                    digitalClockView4.f19570t = true;
                                                }
                                            }
                                            if (activeFrontFlipWidget != null) {
                                                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) activeFrontFlipWidget.getLayoutParams();
                                                int i31 = layoutParams.width;
                                                int i32 = this.f974N;
                                                if (i31 != i32 || layoutParams.height != this.f975O || layoutParams.gravity != 17) {
                                                    layoutParams.width = i32;
                                                    layoutParams.height = this.f975O;
                                                    layoutParams.gravity = 17;
                                                    activeFrontFlipWidget.setLayoutParams(layoutParams);
                                                }
                                                activeFrontFlipWidget.setPivotX(this.f974N * 0.5f);
                                                activeFrontFlipWidget.setPivotY(this.f975O * 0.5f);
                                                activeFrontFlipWidget.setTranslationX(0.0f);
                                                activeFrontFlipWidget.setTranslationY(0.0f);
                                                f6 = 1.0f;
                                                activeFrontFlipWidget.setScaleX(1.0f);
                                                activeFrontFlipWidget.setScaleY(1.0f);
                                                activeFrontFlipWidget.setRotationY(0.0f);
                                                activeFrontFlipWidget.setVisibility(4);
                                            } else {
                                                f6 = 1.0f;
                                            }
                                            this.f1008v.setTranslationX(0.0f);
                                            this.f1008v.setTranslationY(0.0f);
                                            this.f1008v.setScaleX(f6);
                                            this.f1008v.setScaleY(f6);
                                            this.f1008v.setRotationY(0.0f);
                                            this.f1008v.setVisibility(4);
                                            setBackgroundColor(0);
                                            getViewTreeObserver().addOnPreDrawListener(new o(this, f9, activeFrontFlipWidget, activeSourceWidget, iArr12, iArr13, activePreviewWidget));
                                            return;
                                        }
                                        this.f974N = 0;
                                        this.f975O = 0;
                                        LiquidGlassView liquidGlassView3 = this.f1008v;
                                        if (liquidGlassView3 != null && liquidGlassView3.B()) {
                                            int[] iArr17 = new int[2];
                                            this.f1008v.getLocationOnScreen(iArr17);
                                            this.f1008v.S(iArr17[0], iArr17[1]);
                                        }
                                        F f11 = this.f968H;
                                        if (f11 != null) {
                                            f11.f24566c = this.f999n;
                                            f11.j(true);
                                        }
                                        b(0.5f);
                                        a(1.0f, 538L, f953o0, new e(this, i12));
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        c6 = 0;
                        if (this.f997m != null) {
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
            }
            j(string3, string2);
            k();
            m();
            this.f986c0 = false;
            if (f958t0 == null) {
            }
            if (!this.f1005s) {
            }
            if (this.f1007u == null) {
            }
        } catch (Throwable th) {
            this.f986c0 = false;
            throw th;
        }
        z5 = true;
        this.f1005s = z5;
        if (i13 == null) {
        }
        this.f1003q = digitalClockView;
        if (h6 == null) {
        }
        this.f1004r = analogClockView;
        this.f1006t = i6;
        if (i6 <= 0) {
            this.f1006t = i13.getWidgetId();
        }
        if (this.f1006t <= 0) {
            this.f1006t = h6.getWidgetId();
        }
        if (this.f1006t <= 0) {
        }
        launcher2 = this.f997m;
        if (launcher2 != null) {
            C1957e liquidGlassBackdropManager2 = this.f997m.getLiquidGlassBackdropManager();
            digitalClockWidget_2x26 = this.f1012z;
            if (digitalClockWidget_2x26 != null) {
            }
            analogClockWidget_2x26 = this.f961A;
            if (analogClockWidget_2x26 != null) {
            }
            digitalClockWidget_2x27 = this.f1010x;
            if (digitalClockWidget_2x27 != null) {
            }
            analogClockWidget_2x27 = this.f1011y;
            if (analogClockWidget_2x27 != null) {
            }
        }
        digitalClockWidget_2x2 = this.f1010x;
        int i142 = 8;
        if (digitalClockWidget_2x2 != null) {
        }
        analogClockWidget_2x2 = this.f1011y;
        if (analogClockWidget_2x2 != null) {
        }
        digitalClockWidget_2x22 = this.f1012z;
        if (digitalClockWidget_2x22 != null) {
        }
        analogClockWidget_2x22 = this.f961A;
        if (analogClockWidget_2x22 != null) {
        }
        z6 = this.f1005s;
        if (!z6) {
        }
        if (z6) {
        }
        view3 = this.f999n;
        if (view3 == null) {
        }
        i7 = getResources().getDisplayMetrics().widthPixels;
        int i212 = getResources().getDisplayMetrics().heightPixels;
        if (f956r0 != i7) {
        }
        int[] iArr112 = this.f995l;
        iArr112[0] = 0;
        iArr112[1] = 0;
        this.f1007u = viewGroup;
        this.f967G = false;
        this.f969I = 0.0f;
        this.f970J = 0.0f;
        this.f971K = 0.0f;
        this.f972L = 0.0f;
        this.f973M = 0.0f;
        liquidGlassView = this.f1008v;
        if (liquidGlassView != null) {
        }
        digitalClockWidget_2x23 = this.f1012z;
        if (digitalClockWidget_2x23 != null) {
        }
        analogClockWidget_2x23 = this.f961A;
        if (analogClockWidget_2x23 != null) {
        }
        if (l()) {
            launcher3.showBlurWallpaperBackground(1.0f);
        }
        context = this.f997m;
        if (context == null) {
        }
        SharedPreferences x22 = e5.b.x(context);
        String string4 = getResources().getString(R.string.digital_clock_default_city_code);
        String string22 = x22.getString("digital_clock_city_code_" + this.f1006t, string4);
        String string32 = x22.getString("digital_clock_timezone_id_" + this.f1006t, string4);
        this.f987d0 = null;
        this.f988e0 = null;
        this.f0 = null;
        this.f986c0 = true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f967G) {
            ValueAnimator valueAnimator = this.f966F;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            return true;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ValueAnimator valueAnimator;
        LiquidGlassView liquidGlassView;
        if (!this.f967G && ((valueAnimator = this.f966F) == null || !valueAnimator.isRunning())) {
            float x2 = motionEvent.getX();
            float y5 = motionEvent.getY();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 3) {
                            this.f981U = false;
                            return true;
                        }
                    } else if (Math.hypot(x2 - this.f979S, y5 - this.f980T) > this.f982V) {
                        this.f981U = true;
                        return true;
                    }
                } else {
                    if (!this.f981U && (liquidGlassView = this.f1008v) != null) {
                        int[] iArr = new int[2];
                        liquidGlassView.getLocationOnScreen(iArr);
                        int i6 = iArr[0];
                        Rect rect = new Rect(i6, iArr[1], this.f1008v.getWidth() + i6, this.f1008v.getHeight() + iArr[1]);
                        int[] iArr2 = new int[2];
                        getLocationOnScreen(iArr2);
                        if (!rect.contains(((int) x2) + iArr2[0], ((int) y5) + iArr2[1])) {
                            g();
                            return true;
                        }
                    }
                    this.f981U = false;
                    return true;
                }
            } else {
                this.f979S = x2;
                this.f980T = y5;
                this.f981U = false;
            }
        }
        return true;
    }

    public final void p() {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8 = false;
        if (this.f963C == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.f997m != null && Launcher.isUseLiquidGlass) {
            z6 = true;
        } else {
            z6 = false;
        }
        LiquidGlassView liquidGlassView = this.f1008v;
        if (liquidGlassView != null) {
            liquidGlassView.setGlassEnabled(z6);
        }
        DigitalClockWidget_2x2 digitalClockWidget_2x2 = this.f1010x;
        if (digitalClockWidget_2x2 != null) {
            if (!this.f1005s && z5) {
                z7 = true;
            } else {
                z7 = false;
            }
            digitalClockWidget_2x2.setLiquidGlassEnabled(z7);
        }
        AnalogClockWidget_2x2 analogClockWidget_2x2 = this.f1011y;
        if (analogClockWidget_2x2 != null) {
            if (this.f1005s && z5) {
                z8 = true;
            }
            analogClockWidget_2x2.setLiquidGlassEnabled(z8);
        }
    }
}
