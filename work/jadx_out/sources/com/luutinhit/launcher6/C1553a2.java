package com.luutinhit.launcher6;

import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.AsyncTask;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RemoteViews;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.util.DeleteCircleView;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;
import m3.InterfaceC1961i;

/* renamed from: com.luutinhit.launcher6.a2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1553a2 extends AppWidgetHostView implements InterfaceC1591k0, InterfaceC1961i {

    /* renamed from: A, reason: collision with root package name */
    public boolean f17550A;

    /* renamed from: B, reason: collision with root package name */
    public float f17551B;

    /* renamed from: C, reason: collision with root package name */
    public int[] f17552C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f17553D;

    /* renamed from: E, reason: collision with root package name */
    public final ObjectAnimator f17554E;

    /* renamed from: F, reason: collision with root package name */
    public final ObjectAnimator f17555F;

    /* renamed from: G, reason: collision with root package name */
    public final PropertyValuesHolder f17556G;

    /* renamed from: H, reason: collision with root package name */
    public final PropertyValuesHolder f17557H;

    /* renamed from: I, reason: collision with root package name */
    public LiquidGlassView f17558I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f17559J;

    /* renamed from: K, reason: collision with root package name */
    public final Y1 f17560K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f17561L;

    /* renamed from: k, reason: collision with root package name */
    public final LayoutInflater f17562k;

    /* renamed from: l, reason: collision with root package name */
    public final V1.l f17563l;

    /* renamed from: m, reason: collision with root package name */
    public final Z2 f17564m;

    /* renamed from: n, reason: collision with root package name */
    public final Launcher f17565n;

    /* renamed from: o, reason: collision with root package name */
    public final C1555b0 f17566o;

    /* renamed from: p, reason: collision with root package name */
    public int f17567p;

    /* renamed from: q, reason: collision with root package name */
    public final DragLayer f17568q;

    /* renamed from: r, reason: collision with root package name */
    public final DeleteCircleView f17569r;

    /* renamed from: s, reason: collision with root package name */
    public final TextViewCustomFont f17570s;

    /* renamed from: t, reason: collision with root package name */
    public int f17571t;

    /* renamed from: u, reason: collision with root package name */
    public int f17572u;

    /* renamed from: v, reason: collision with root package name */
    public float f17573v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f17574w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f17575x;

    /* renamed from: y, reason: collision with root package name */
    public String f17576y;

    /* renamed from: z, reason: collision with root package name */
    public final Path f17577z;

    public C1553a2(Context context) {
        super(context);
        this.f17577z = new Path();
        this.f17550A = false;
        this.f17553D = false;
        this.f17559J = false;
        this.f17560K = new Y1(this, 0);
        this.f17561L = false;
        Launcher launcher = (Launcher) context;
        this.f17565n = launcher;
        this.f17566o = launcher.getDeviceProfile();
        q();
        this.f17570s = new TextViewCustomFont(context);
        this.f17569r = new DeleteCircleView(getContext(), null);
        this.f17551B = C1555b0.h(context);
        this.f17571t = launcher.mDeviceProfile.f17778I;
        this.f17563l = new V1.l(this);
        this.f17564m = new Z2(this);
        this.f17562k = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f17568q = ((Launcher) context).getDragLayer();
        setAccessibilityDelegate(T1.b().f17369f);
        if (Build.VERSION.SDK_INT >= 26) {
            setExecutor(f3.f18262o);
        } else {
            try {
                AppWidgetHostView.class.getMethod("setExecutor", Executor.class).invoke(this, f3.f18262o);
            } catch (Throwable unused) {
            }
        }
        ObjectAnimator c6 = S1.c(this, PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.98f, 1.05f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.98f, 1.05f));
        c6.addListener(new B0.l(10, this));
        c6.setDuration(368L);
        this.f17554E = c6;
        this.f17556G = PropertyValuesHolder.ofFloat("scaleX", 1.0f, 1.0f);
        PropertyValuesHolder ofFloat = PropertyValuesHolder.ofFloat("scaleY", 1.0f, 1.0f);
        this.f17557H = ofFloat;
        ObjectAnimator c7 = S1.c(this, this.f17556G, ofFloat);
        c7.addListener(new AnimatorListenerAdapter());
        c7.setDuration(268L);
        this.f17555F = c7;
        setClipToPadding(false);
        setClipChildren(false);
        setClipToOutline(false);
        this.f17568q.setClipChildren(false);
        this.f17568q.setClipToPadding(false);
        this.f17568q.setClipToOutline(false);
        setLayoutParams(new DragLayer.LayoutParams(-2, -2));
        TextViewCustomFont textViewCustomFont = this.f17570s;
        textViewCustomFont.setTextSize(1, 11.0f);
        textViewCustomFont.setTextAlignment(4);
        textViewCustomFont.setTextColor(this.f17565n.mIconTextColor);
        textViewCustomFont.setSingleLine();
        textViewCustomFont.setEllipsize(TextUtils.TruncateAt.END);
        textViewCustomFont.setShadowLayer(10.0f, 0.0f, 0.0f, 1291845632);
        addView(textViewCustomFont, 0, new FrameLayout.LayoutParams(-1, -2, 80));
        textViewCustomFont.measure(0, 0);
        if (textViewCustomFont.getMeasuredHeight() > 0) {
            this.f17571t = textViewCustomFont.getMeasuredHeight();
        }
    }

    public static LiquidGlassView b(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof LiquidGlassView) {
            return (LiquidGlassView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                LiquidGlassView b2 = b(viewGroup.getChildAt(i6));
                if (b2 != null) {
                    return b2;
                }
            }
        }
        return null;
    }

    private int getLabelStorageId() {
        Object tag = getTag();
        if (tag instanceof C1557b2) {
            C1557b2 c1557b2 = (C1557b2) tag;
            if (c1557b2.g()) {
                long j6 = c1557b2.f18357k;
                if (j6 > 0) {
                    return (int) j6;
                }
            } else {
                int i6 = c1557b2.f17833B;
                if (i6 > 0) {
                    return i6;
                }
            }
        }
        return getAppWidgetId();
    }

    private int[] getLocationIconViewOnScreen() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        return iArr;
    }

    public final void a() {
        PropertyValuesHolder propertyValuesHolder = this.f17557H;
        PropertyValuesHolder propertyValuesHolder2 = this.f17556G;
        ObjectAnimator objectAnimator = this.f17555F;
        removeCallbacks(this.f17560K);
        ObjectAnimator objectAnimator2 = this.f17554E;
        if (objectAnimator2 != null && objectAnimator2.isRunning()) {
            objectAnimator2.cancel();
        }
        boolean z5 = this.f17553D;
        this.f17553D = false;
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        if (Math.abs(scaleX - 1.0f) < 0.001f && Math.abs(scaleY - 1.0f) < 0.001f) {
            if (z5) {
                setScaleX(1.0f);
                setScaleY(1.0f);
                return;
            }
            return;
        }
        if (objectAnimator != null && propertyValuesHolder2 != null && propertyValuesHolder != null) {
            if (objectAnimator.isRunning()) {
                objectAnimator.cancel();
            }
            propertyValuesHolder2.setFloatValues(scaleX, 1.0f);
            propertyValuesHolder.setFloatValues(scaleY, 1.0f);
            objectAnimator.start();
            return;
        }
        setScaleX(1.0f);
        setScaleY(1.0f);
    }

    @Override // android.view.View
    public final void cancelLongPress() {
        super.cancelLongPress();
        this.f17563l.c();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void clearChildFocus(View view) {
        super.clearChildFocus(view);
        setSelected(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.f17574w && keyEvent.getKeyCode() == 111 && keyEvent.getAction() == 1) {
            this.f17574w = false;
            requestFocus();
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.appwidget.AppWidgetHostView, android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        try {
            super.dispatchRestoreInstanceState(sparseArray);
        } catch (Throwable unused) {
        }
    }

    @Override // android.appwidget.AppWidgetHostView, android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        Launcher launcher = this.f17565n;
        Y1 y12 = this.f17560K;
        if (action != 0) {
            if (action == 1 || action == 3) {
                removeCallbacks(y12);
                if (!launcher.showingFloatingMenu) {
                    a();
                }
            }
        } else {
            launcher.isShaking();
            if (!launcher.isShaking()) {
                removeCallbacks(y12);
                this.f17553D = false;
                this.f17552C = getLocationIconViewOnScreen();
                postDelayed(y12, ViewConfiguration.getTapTimeout() + 200);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchUnhandledMove(View view, int i6) {
        return this.f17574w;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.f17561L) {
            return;
        }
        super.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j6) {
        if (this.f17550A && !(view instanceof TextViewCustomFont) && !(view instanceof DeleteCircleView)) {
            canvas.save();
            int i6 = Build.VERSION.SDK_INT;
            Path path = this.f17577z;
            if (i6 >= 26) {
                canvas.clipOutPath(path);
            } else {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
            }
            boolean drawChild = super.drawChild(canvas, view, j6);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j6);
    }

    public boolean e() {
        if (this.f17567p != this.f17565n.getResources().getConfiguration().orientation) {
            return true;
        }
        return false;
    }

    public final void f() {
        DeleteCircleView deleteCircleView = this.f17569r;
        Objects.toString(deleteCircleView);
        if (deleteCircleView != null) {
            post(new X1(this, 1));
        }
    }

    @Override // android.appwidget.AppWidgetHostView
    public int getAppWidgetId() {
        int appWidgetId = super.getAppWidgetId();
        if (appWidgetId == -100 || appWidgetId <= 0) {
            Object tag = getTag();
            if (tag instanceof C1557b2) {
                long j6 = ((C1557b2) tag).f18357k;
                if (j6 > 0) {
                    return (int) j6;
                }
                return appWidgetId;
            }
            return appWidgetId;
        }
        return appWidgetId;
    }

    @Override // android.appwidget.AppWidgetHostView
    public AppWidgetProviderInfo getAppWidgetInfo() {
        AppWidgetProviderInfo appWidgetInfo = super.getAppWidgetInfo();
        if (appWidgetInfo != null && !(appWidgetInfo instanceof C1561c2)) {
            throw new IllegalStateException("Launcher widget must have LauncherAppWidgetProviderInfo");
        }
        return appWidgetInfo;
    }

    @Override // android.view.ViewGroup
    public int getDescendantFocusability() {
        if (this.f17574w) {
            return 131072;
        }
        return 393216;
    }

    @Override // android.appwidget.AppWidgetHostView
    public View getErrorView() {
        return this.f17562k.inflate(R.layout.appwidget_error, (ViewGroup) this, false);
    }

    public String getKey() {
        return this.f17576y;
    }

    public CharSequence getLabel() {
        return this.f17570s.getText();
    }

    public C1561c2 getLauncherAppWidgetProviderInfo() {
        return (C1561c2) getAppWidgetInfo();
    }

    public int[] getLocationWidget() {
        int[] iArr = this.f17552C;
        if (iArr != null) {
            return iArr;
        }
        return getLocationIconViewOnScreen();
    }

    public final void h(boolean z5) {
        int i6;
        if (z5) {
            i6 = 0;
        } else {
            i6 = 4;
        }
        TextViewCustomFont textViewCustomFont = this.f17570s;
        if (textViewCustomFont.getVisibility() != i6) {
            textViewCustomFont.setVisibility(i6);
        }
    }

    public final void j(int i6, int i7) {
        float f6;
        float f7 = i7 - this.f17571t;
        Path path = this.f17577z;
        if (i6 > 0 && f7 > 0.0f) {
            path.reset();
            float f8 = i6;
            float f9 = this.f17551B;
            if (f8 > 0.0f && f7 > 0.0f) {
                float max = Math.max(0.0f, f9);
                float min = Math.min(f8, f7);
                float f10 = max * 2.0f;
                float f11 = 1.0f;
                if (f10 > min) {
                    f6 = 1.0f - (Math.min(1.0f, ((f10 / min) - 0.5f) / 0.4f) * 0.13877845f);
                } else {
                    f6 = 1.0f;
                }
                if (f10 / min > 0.6f) {
                    f11 = 1.0f + (Math.min(1.0f, ((max / (min / 2.0f)) - 0.6f) / 0.3f) * 0.042454004f);
                }
                float f12 = max / 100.0f;
                float f13 = 83.62f * f12 * f11;
                float f14 = f12 * 67.45f;
                float f15 = f12 * 51.16f;
                float f16 = f12 * 34.86f;
                float f17 = f12 * 22.07f;
                float f18 = f12 * 13.36f;
                float f19 = 4.64f * f12;
                float f20 = f12 * 128.19f * f6;
                float f21 = f8 / 2.0f;
                path.moveTo(f21, 0.0f);
                float f22 = f8 - f20;
                path.lineTo(Math.max(f21, f22), 0.0f);
                float f23 = f8 - f13;
                float f24 = f8 - f14;
                float f25 = f8 - f15;
                path.cubicTo(f23, 0.0f, f24, f19, f25, f18);
                float f26 = f8 - f16;
                float f27 = f8 - f17;
                float f28 = f8 - f18;
                path.cubicTo(f26, f17, f27, f16, f28, f15);
                float f29 = f8 - f19;
                float f30 = f7 / 2.0f;
                path.cubicTo(f29, f14, f8, f13, f8, Math.min(f30, f20));
                float f31 = f7 - f20;
                path.lineTo(f8, Math.max(f30, f31));
                float f32 = f7 - f13;
                float f33 = f7 - f14;
                float f34 = f7 - f15;
                path.cubicTo(f8, f32, f29, f33, f28, f34);
                float f35 = f7 - f16;
                float f36 = f7 - f17;
                float f37 = f7 - f18;
                path.cubicTo(f27, f35, f26, f36, f25, f37);
                float f38 = f7 - f19;
                path.cubicTo(f24, f38, f23, f7, Math.max(f21, f22), f7);
                path.lineTo(Math.min(f21, f20), f7);
                path.cubicTo(f13, f7, f14, f38, f15, f37);
                path = path;
                path.cubicTo(f16, f36, f17, f35, f18, f34);
                path.cubicTo(f19, f33, 0.0f, f32, 0.0f, Math.max(f30, f31));
                path.lineTo(0.0f, Math.min(f30, f20));
                path.cubicTo(0.0f, f13, f19, f14, f18, f15);
                path.cubicTo(f17, f16, f16, f17, f15, f18);
                path.cubicTo(f14, f19, f13, 0.0f, Math.min(f21, f20), 0.0f);
                path.close();
            }
            if (!path.isEmpty()) {
                path.setFillType(Path.FillType.INVERSE_WINDING);
                this.f17550A = true;
                return;
            }
        }
        path.reset();
        this.f17550A = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f17573v = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        post(new X1(this, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f17560K);
        ObjectAnimator objectAnimator = this.f17554E;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.f17554E.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f17555F;
        if (objectAnimator2 != null && objectAnimator2.isRunning()) {
            this.f17555F.cancel();
        }
        this.f17553D = false;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z5, int i6, Rect rect) {
        if (z5) {
            this.f17574w = false;
            setSelected(false);
        }
        super.onFocusChanged(z5, i6, rect);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x004f, code lost:
    
        if (r5 != 3) goto L43;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        V1.l lVar = this.f17563l;
        Launcher launcher = this.f17565n;
        Y1 y12 = this.f17560K;
        if (action == 0) {
            lVar.c();
            removeCallbacks(y12);
            if (!launcher.showingFloatingMenu) {
                a();
            }
        }
        if (lVar.f3710b) {
            lVar.c();
            removeCallbacks(y12);
            if (!launcher.showingFloatingMenu) {
                a();
                return true;
            }
        } else {
            Z2 z22 = this.f17564m;
            if (z22.a(motionEvent)) {
                lVar.c();
                removeCallbacks(y12);
                if (!launcher.showingFloatingMenu) {
                    a();
                }
            } else {
                int action2 = motionEvent.getAction();
                if (action2 != 0) {
                    if (action2 != 1) {
                        if (action2 == 2) {
                            if (!f3.C(this, motionEvent.getX(), motionEvent.getY(), this.f17573v)) {
                                lVar.c();
                                removeCallbacks(y12);
                                if (!launcher.showingFloatingMenu) {
                                    a();
                                    return false;
                                }
                            }
                        }
                    }
                    lVar.c();
                    removeCallbacks(y12);
                    if (!launcher.showingFloatingMenu) {
                        a();
                        return false;
                    }
                } else {
                    if (!z22.f17541a) {
                        lVar.e();
                    }
                    this.f17568q.setTouchCompleteListener(this);
                    launcher.isShaking();
                    if (!launcher.isShaking()) {
                        removeCallbacks(y12);
                        this.f17553D = false;
                        this.f17552C = getLocationIconViewOnScreen();
                        postDelayed(y12, ViewConfiguration.getTapTimeout() + 200);
                    }
                }
                return false;
            }
        }
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (!this.f17574w && i6 == 66) {
            keyEvent.startTracking();
            return true;
        }
        return super.onKeyDown(i6, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i6, KeyEvent keyEvent) {
        if (keyEvent.isTracking() && !this.f17574w && i6 == 66) {
            this.f17574w = true;
            ArrayList<View> focusables = getFocusables(2);
            focusables.remove(this);
            int size = focusables.size();
            if (size != 0) {
                if (size == 1) {
                    Object tag = getTag();
                    if (tag instanceof AbstractC1584i1) {
                        AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) tag;
                        if (abstractC1584i1.f18363q == 1 && abstractC1584i1.f18364r == 1) {
                            focusables.get(0).performClick();
                            this.f17574w = false;
                            return true;
                        }
                    }
                }
                focusables.get(0).requestFocus();
                return true;
            }
            this.f17574w = false;
        }
        return super.onKeyUp(i6, keyEvent);
    }

    @Override // android.appwidget.AppWidgetHostView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        try {
            super.onLayout(z5, i6, i7, i8, i9);
        } catch (RuntimeException unused) {
            if (!this.f17575x) {
                post(new Y1(this, 1));
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i6, int i7, int i8, int i9) {
        Launcher launcher = this.f17565n;
        super.onSizeChanged(i6, i7, i8, i9);
        View childAt = getChildAt(1);
        try {
            AppWidgetProviderInfo appWidgetInfo = getAppWidgetInfo();
            TextViewCustomFont textViewCustomFont = this.f17570s;
            if (appWidgetInfo != null && getAppWidgetInfo().provider != null && getAppWidgetInfo().provider.getPackageName() != null && getAppWidgetInfo().provider.getPackageName().equals(launcher.getPackageName())) {
                Objects.toString(textViewCustomFont.getText());
            } else {
                childAt.setPadding(0, 0, 0, 0);
                Drawable background = childAt.getBackground();
                if (background == null && (childAt instanceof ViewGroup)) {
                    View childAt2 = ((ViewGroup) childAt).getChildAt(0);
                    Objects.toString(textViewCustomFont.getText());
                    Objects.toString(childAt2);
                    if (childAt2 != null && (background = childAt2.getBackground()) == null && (childAt2 instanceof ImageView)) {
                        background = ((ImageView) childAt2).getDrawable();
                    }
                }
                Objects.toString(textViewCustomFont.getText());
                Objects.toString(background);
                if (background instanceof ColorDrawable) {
                    childAt.setBackgroundColor(((ColorDrawable) background).getColor());
                } else if (background instanceof GradientDrawable) {
                    Bitmap n2 = f3.n((GradientDrawable) background);
                    Objects.toString(textViewCustomFont.getText());
                    Objects.toString(n2);
                    if (n2 != null) {
                        androidx.emoji2.text.m mVar = new androidx.emoji2.text.m(n2);
                        new AsyncTaskC1574g(mVar, new W1(this, childAt, 0)).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, (Bitmap) mVar.f5979d);
                    }
                } else if (background instanceof BitmapDrawable) {
                    androidx.emoji2.text.m mVar2 = new androidx.emoji2.text.m(((BitmapDrawable) background).getBitmap());
                    new AsyncTaskC1574g(mVar2, new W1(this, childAt, 1)).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, (Bitmap) mVar2.f5979d);
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        C1555b0 c1555b0 = this.f17566o;
        if (i6 <= c1555b0.f17780K && i7 <= c1555b0.f17781L) {
            this.f17551B = launcher.getResources().getDimensionPixelSize(R.dimen.icon_round_corner);
        }
        j(i6, i7);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        Launcher launcher = this.f17565n;
        Y1 y12 = this.f17560K;
        V1.l lVar = this.f17563l;
        if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    return false;
                }
            } else {
                if (!f3.C(this, motionEvent.getX(), motionEvent.getY(), this.f17573v)) {
                    lVar.c();
                    removeCallbacks(y12);
                    if (!launcher.showingFloatingMenu) {
                        a();
                        return false;
                    }
                    return false;
                }
                return false;
            }
        }
        lVar.c();
        removeCallbacks(y12);
        if (!launcher.showingFloatingMenu) {
            a();
            return false;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        this.f17559J = false;
        this.f17558I = null;
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f17559J = false;
        this.f17558I = null;
    }

    @Override // android.appwidget.AppWidgetHostView
    public final void prepareView(View view) {
        Objects.toString(view);
        if (view != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            layoutParams.width = -1;
            layoutParams.height = -1;
            layoutParams.setMargins(0, 0, 0, this.f17572u);
            layoutParams.gravity = 119;
            view.setLayoutParams(layoutParams);
        }
    }

    public final void q() {
        this.f17567p = this.f17565n.getResources().getConfiguration().orientation;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        boolean z5;
        super.requestChildFocus(view, view2);
        if (this.f17574w && view2 != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        setSelected(z5);
        if (view2 != null) {
            view2.setFocusableInTouchMode(false);
        }
    }

    @Override // android.appwidget.AppWidgetHostView
    public final void setAppWidget(int i6, AppWidgetProviderInfo appWidgetProviderInfo) {
        boolean z5;
        String str;
        super.setAppWidget(i6, appWidgetProviderInfo);
        if (((appWidgetProviderInfo instanceof C1561c2) && ((C1561c2) appWidgetProviderInfo).f17849k) || i6 == -100) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f17575x = z5;
        int labelStorageId = getLabelStorageId();
        StringBuilder sb = new StringBuilder();
        if (this.f17575x) {
            str = "widget_custom_";
        } else {
            str = "widget_";
        }
        sb.append(str);
        sb.append(labelStorageId);
        this.f17576y = sb.toString();
        Launcher launcher = this.f17565n;
        w3.k0 tinyDB = launcher.getTinyDB();
        boolean z6 = this.f17575x;
        String str2 = null;
        if (labelStorageId <= 0) {
            tinyDB.getClass();
        } else {
            str2 = tinyDB.f24797a.getString(w3.k0.a(labelStorageId, z6), null);
        }
        TextViewCustomFont textViewCustomFont = this.f17570s;
        if (str2 != null) {
            if (!TextUtils.equals(textViewCustomFont.getText(), str2)) {
                textViewCustomFont.setText(str2);
            }
        } else if (appWidgetProviderInfo != null) {
            String str3 = appWidgetProviderInfo.label;
            if (str3 == null) {
                if (f3.f18258k) {
                    str3 = appWidgetProviderInfo.loadLabel(launcher.getPackageManager());
                } else {
                    str3 = "";
                }
            }
            if (!TextUtils.equals(textViewCustomFont.getText(), str3)) {
                textViewCustomFont.setText(str3);
            }
        }
        int measuredHeight = textViewCustomFont.getMeasuredHeight();
        if (measuredHeight > 0 && measuredHeight != this.f17571t) {
            this.f17571t = measuredHeight;
            if (getWidth() > 0 && getHeight() > 0) {
                j(getWidth(), getHeight());
            }
        }
        this.f17572u = this.f17571t;
    }

    public void setLabel(CharSequence charSequence) {
        boolean z5;
        if (charSequence != null) {
            String trim = charSequence.toString().trim();
            TextViewCustomFont textViewCustomFont = this.f17570s;
            if (!TextUtils.equals(textViewCustomFont.getText(), trim)) {
                textViewCustomFont.setText(trim);
            }
            if (textViewCustomFont.getVisibility() != 0) {
                textViewCustomFont.setVisibility(0);
            }
            w3.k0 tinyDB = this.f17565n.getTinyDB();
            Object tag = getTag();
            if (tag instanceof C1557b2) {
                z5 = ((C1557b2) tag).g();
            } else {
                z5 = this.f17575x;
            }
            int labelStorageId = getLabelStorageId();
            tinyDB.getClass();
            if (labelStorageId <= 0) {
                return;
            }
            String a6 = w3.k0.a(labelStorageId, z5);
            SharedPreferences.Editor edit = tinyDB.f24797a.edit();
            if (trim == null) {
                trim = "";
            }
            edit.putString(a6, trim).apply();
        }
    }

    @Override // android.view.View
    public void setScaleX(float f6) {
        if (!Float.isNaN(f6) && !Float.isInfinite(f6)) {
            super.setScaleX(f6);
        }
    }

    @Override // android.view.View
    public void setScaleY(float f6) {
        if (!Float.isNaN(f6) && !Float.isInfinite(f6)) {
            super.setScaleY(f6);
        }
    }

    @Override // m3.InterfaceC1961i
    public void setSuppressDrawForCapture(boolean z5) {
        this.f17561L = z5;
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        String str;
        super.setTag(obj);
        if (obj instanceof C1557b2) {
            this.f17575x = ((C1557b2) obj).g();
            int labelStorageId = getLabelStorageId();
            if (labelStorageId > 0) {
                StringBuilder sb = new StringBuilder();
                if (this.f17575x) {
                    str = "widget_custom_";
                } else {
                    str = "widget_";
                }
                sb.append(str);
                sb.append(labelStorageId);
                this.f17576y = sb.toString();
                w3.k0 tinyDB = this.f17565n.getTinyDB();
                boolean z5 = this.f17575x;
                String str2 = null;
                if (labelStorageId <= 0) {
                    tinyDB.getClass();
                } else {
                    str2 = tinyDB.f24797a.getString(w3.k0.a(labelStorageId, z5), null);
                }
                if (str2 != null) {
                    TextViewCustomFont textViewCustomFont = this.f17570s;
                    if (!TextUtils.equals(textViewCustomFont.getText(), str2)) {
                        textViewCustomFont.setText(str2);
                    }
                }
            }
        }
    }

    public void setTextColor(int i6) {
        this.f17570s.setTextColor(i6);
    }

    @Override // android.appwidget.AppWidgetHostView
    public final void updateAppWidget(RemoteViews remoteViews) {
        try {
            q();
            setPadding(0, 0, 0, 0);
            super.updateAppWidget(remoteViews);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
