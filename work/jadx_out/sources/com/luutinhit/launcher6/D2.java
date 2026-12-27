package com.luutinhit.launcher6;

import android.animation.ValueAnimator;
import android.app.ActivityOptions;
import android.content.ComponentName;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.util.AppTransitionOverlayView;
import com.luutinhit.launcher6.util.CustomIconView;
import java.lang.ref.WeakReference;
import java.util.Objects;
import k0.AbstractC1854a;
import w3.C2200w;
import w3.ViewTreeObserverOnGlobalLayoutListenerC2202y;

/* loaded from: classes.dex */
public final class D2 {

    /* renamed from: D, reason: collision with root package name */
    public static final LinearInterpolator f16675D = new LinearInterpolator();

    /* renamed from: A, reason: collision with root package name */
    public C2200w f16676A;

    /* renamed from: B, reason: collision with root package name */
    public ViewTreeObserverOnGlobalLayoutListenerC2202y f16677B;

    /* renamed from: a, reason: collision with root package name */
    public final Launcher f16679a;

    /* renamed from: b, reason: collision with root package name */
    public AppTransitionOverlayView f16680b;

    /* renamed from: h, reason: collision with root package name */
    public WeakReference f16684h;

    /* renamed from: i, reason: collision with root package name */
    public WeakReference f16685i;

    /* renamed from: j, reason: collision with root package name */
    public WeakReference f16686j;

    /* renamed from: k, reason: collision with root package name */
    public ComponentName f16687k;

    /* renamed from: l, reason: collision with root package name */
    public Bitmap f16688l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f16689m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f16690n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f16691o;

    /* renamed from: p, reason: collision with root package name */
    public ValueAnimator f16692p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f16693q;

    /* renamed from: s, reason: collision with root package name */
    public float f16695s;

    /* renamed from: t, reason: collision with root package name */
    public float f16696t;

    /* renamed from: u, reason: collision with root package name */
    public float f16697u;

    /* renamed from: v, reason: collision with root package name */
    public float f16698v;

    /* renamed from: w, reason: collision with root package name */
    public float f16699w;

    /* renamed from: x, reason: collision with root package name */
    public float f16700x;

    /* renamed from: y, reason: collision with root package name */
    public float f16701y;

    /* renamed from: z, reason: collision with root package name */
    public float f16702z;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f16681c = new int[2];

    /* renamed from: d, reason: collision with root package name */
    public final int[] f16682d = new int[2];
    public final Rect e = new Rect();

    /* renamed from: f, reason: collision with root package name */
    public final Rect f16683f = new Rect();
    public final Paint g = new Paint(3);

    /* renamed from: r, reason: collision with root package name */
    public long f16694r = 0;

    /* renamed from: C, reason: collision with root package name */
    public final RunnableC1668x1 f16678C = new RunnableC1668x1(6, this);

    public D2(Launcher launcher) {
        this.f16679a = launcher;
    }

    public static void g(Canvas canvas, LiquidGlassView liquidGlassView, int i6, int i7, int i8, int i9) {
        if (i6 > 0 && i7 > 0 && (i6 != i8 || i7 != i9)) {
            int save = canvas.save();
            canvas.scale(i8 / i6, i9 / i7);
            liquidGlassView.t(canvas);
            canvas.restoreToCount(save);
            return;
        }
        liquidGlassView.t(canvas);
    }

    public static CustomIconView j(V2 v22, ComponentName componentName, DragLayer dragLayer, int[] iArr) {
        ComponentName componentName2;
        if (v22 != null && componentName != null) {
            int childCount = v22.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = v22.getChildAt(i6);
                if (childAt instanceof BubbleTextView) {
                    BubbleTextView bubbleTextView = (BubbleTextView) childAt;
                    Object tag = childAt.getTag();
                    if (tag instanceof W2) {
                        componentName2 = ((W2) tag).g();
                    } else if (tag instanceof C1558c) {
                        componentName2 = ((C1558c) tag).f17842E;
                    } else {
                        componentName2 = null;
                    }
                    if (componentName.equals(componentName2)) {
                        CustomIconView iconView = bubbleTextView.getIconView();
                        if (m(dragLayer, iconView, iArr)) {
                            return iconView;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    public static boolean m(DragLayer dragLayer, View view, int[] iArr) {
        if (view != null && view.isAttachedToWindow() && view.isShown()) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width > 0 && height > 0) {
                float locationInDragLayer = dragLayer.getLocationInDragLayer(view, iArr);
                if (locationInDragLayer > 0.1f) {
                    int round = Math.round(width * locationInDragLayer);
                    int round2 = Math.round(height * locationInDragLayer);
                    int width2 = dragLayer.getWidth();
                    int height2 = dragLayer.getHeight();
                    int i6 = (round / 2) + iArr[0];
                    int i7 = (round2 / 2) + iArr[1];
                    if (i6 >= 0 && i6 <= width2 && i7 >= 0 && i7 <= height2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void a() {
        ViewTreeObserverOnGlobalLayoutListenerC2202y viewTreeObserverOnGlobalLayoutListenerC2202y = this.f16677B;
        this.f16677B = null;
        if (Build.VERSION.SDK_INT >= 30 && AbstractC1854a.v(viewTreeObserverOnGlobalLayoutListenerC2202y) && !viewTreeObserverOnGlobalLayoutListenerC2202y.f24912A) {
            viewTreeObserverOnGlobalLayoutListenerC2202y.f24930z = true;
            viewTreeObserverOnGlobalLayoutListenerC2202y.g();
        }
    }

    public final ActivityOptions b(View view, Bitmap bitmap) {
        Bitmap bitmap2;
        if (view != null && view.isAttachedToWindow() && view.getWidth() > 0 && view.getHeight() > 0) {
            try {
                bitmap2 = e(view, bitmap);
                if (bitmap2 != null) {
                    try {
                        if (!bitmap2.isRecycled()) {
                            ActivityOptions makeThumbnailScaleUpAnimation = ActivityOptions.makeThumbnailScaleUpAnimation(view, bitmap2, 0, 0);
                            if (Build.VERSION.SDK_INT >= 33) {
                                makeThumbnailScaleUpAnimation.setSplashScreenStyle(1);
                                return makeThumbnailScaleUpAnimation;
                            }
                            return makeThumbnailScaleUpAnimation;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                        th.getMessage();
                        return null;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bitmap2 = null;
            }
        }
        return null;
    }

    public final void c() {
        DragLayer dragLayer;
        Launcher launcher = this.f16679a;
        if (launcher != null) {
            dragLayer = launcher.getDragLayer();
        } else {
            dragLayer = null;
        }
        if (dragLayer != null) {
            dragLayer.removeCallbacks(this.f16678C);
        }
        this.f16690n = false;
        if (this.f16693q) {
            this.f16693q = false;
            ValueAnimator valueAnimator = this.f16692p;
            if (valueAnimator != null && (valueAnimator.isRunning() || this.f16692p.isStarted())) {
                this.f16692p.cancel();
            }
            k();
            return;
        }
        p();
        AppTransitionOverlayView appTransitionOverlayView = this.f16680b;
        if (appTransitionOverlayView != null) {
            appTransitionOverlayView.resetAndHide();
        }
    }

    public final void d() {
        this.f16689m = false;
        this.f16690n = false;
        this.f16684h = null;
        this.f16685i = null;
        this.f16687k = null;
        this.f16688l = null;
    }

    public final Bitmap e(View view, Bitmap bitmap) {
        float f6;
        Drawable drawable;
        Drawable background;
        int width = view.getWidth();
        int height = view.getHeight();
        if (width > 0 && height > 0) {
            int max = Math.max(width, height);
            if (max > 96) {
                f6 = 96.0f / max;
            } else {
                f6 = 1.0f;
            }
            int d6 = Up.d(1, width, f6);
            int d7 = Up.d(1, height, f6);
            Bitmap createBitmap = Bitmap.createBitmap(d6, d7, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            this.e.set(0, 0, d6, d7);
            ViewParent parent = view.getParent();
            if (parent instanceof BubbleTextView) {
                BubbleTextView bubbleTextView = (BubbleTextView) parent;
                g(canvas, bubbleTextView, width, height, d6, d7);
                Drawable icon = bubbleTextView.getIcon();
                if (icon == null) {
                    icon = view.getBackground();
                }
                if (icon != null) {
                    f(canvas, icon, null, d6, d7);
                    return createBitmap;
                }
            } else if (view instanceof LiquidGlassView) {
                LiquidGlassView liquidGlassView = (LiquidGlassView) view;
                g(canvas, liquidGlassView, width, height, d6, d7);
                if (liquidGlassView.B() && w3.M.u() == 2) {
                    w3.M.k(canvas, this.e, w3.M.G(w3.M.f24667u));
                }
                if (liquidGlassView.getChildCount() > 0) {
                    View childAt = liquidGlassView.getChildAt(0);
                    if (childAt instanceof ImageView) {
                        ImageView imageView = (ImageView) childAt;
                        if (imageView.getDrawable() != null) {
                            background = imageView.getDrawable();
                        } else {
                            background = imageView.getBackground();
                        }
                        if (background != null) {
                            f(canvas, background, imageView.getColorFilter(), d6, d7);
                            return createBitmap;
                        }
                    }
                }
                canvas = canvas;
            } else if (view instanceof ImageView) {
                ImageView imageView2 = (ImageView) view;
                if (imageView2.getBackground() != null) {
                    drawable = imageView2.getBackground();
                } else {
                    drawable = imageView2.getDrawable();
                }
                if (drawable != null) {
                    f(canvas, drawable, imageView2.getColorFilter(), d6, d7);
                    return createBitmap;
                }
            }
            Canvas canvas2 = canvas;
            if (bitmap != null && !bitmap.isRecycled()) {
                Bitmap t5 = w3.M.t(bitmap);
                if (t5 == null || t5.isRecycled()) {
                    t5 = bitmap;
                }
                this.g.setColorFilter(w3.M.p(bitmap));
                canvas2.drawBitmap(t5, (Rect) null, this.e, this.g);
                this.g.setColorFilter(null);
                return createBitmap;
            }
            createBitmap.recycle();
        }
        return null;
    }

    public final void f(Canvas canvas, Drawable drawable, ColorFilter colorFilter, int i6, int i7) {
        Bitmap bitmap;
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (colorFilter != null && (bitmap = bitmapDrawable.getBitmap()) != null && !bitmap.isRecycled()) {
                Paint paint = this.g;
                paint.setColorFilter(colorFilter);
                canvas.drawBitmap(bitmap, (Rect) null, this.e, paint);
                paint.setColorFilter(null);
                return;
            }
        }
        Rect bounds = drawable.getBounds();
        Rect rect = this.f16683f;
        rect.set(bounds);
        drawable.setBounds(0, 0, i6, i7);
        drawable.draw(canvas);
        drawable.setBounds(rect);
    }

    public final void h(DragLayer dragLayer) {
        DragLayer.LayoutParams layoutParams;
        if (this.f16680b == null) {
            Launcher launcher = this.f16679a;
            ViewStub viewStub = (ViewStub) launcher.findViewById(R.id.stub_expanded_image_anim);
            if (viewStub != null) {
                this.f16680b = (AppTransitionOverlayView) viewStub.inflate().findViewById(R.id.expanded_image_anim);
            } else {
                this.f16680b = (AppTransitionOverlayView) launcher.findViewById(R.id.expanded_image_anim);
            }
        }
        if (this.f16680b != null && dragLayer != null) {
            int width = dragLayer.getWidth();
            int height = dragLayer.getHeight();
            ViewGroup.LayoutParams layoutParams2 = this.f16680b.getLayoutParams();
            boolean z5 = layoutParams2 instanceof DragLayer.LayoutParams;
            if (!z5 || !((DragLayer.LayoutParams) layoutParams2).f17549a || layoutParams2.width != -1 || layoutParams2.height != -1 || ((width > 0 && this.f16680b.getWidth() != width) || (height > 0 && this.f16680b.getHeight() != height))) {
                if (z5) {
                    layoutParams = (DragLayer.LayoutParams) layoutParams2;
                } else {
                    layoutParams = new DragLayer.LayoutParams(-1, -1);
                }
                ((FrameLayout.LayoutParams) layoutParams).width = -1;
                ((FrameLayout.LayoutParams) layoutParams).height = -1;
                layoutParams.f16730d = false;
                layoutParams.f17549a = true;
                ((FrameLayout.LayoutParams) layoutParams).leftMargin = 0;
                ((FrameLayout.LayoutParams) layoutParams).topMargin = 0;
                ((FrameLayout.LayoutParams) layoutParams).rightMargin = 0;
                ((FrameLayout.LayoutParams) layoutParams).bottomMargin = 0;
                this.f16680b.setLayoutParams(layoutParams);
                if (width > 0 && height > 0) {
                    this.f16680b.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(height, 1073741824));
                    this.f16680b.layout(0, 0, width, height);
                }
            }
            int childCount = dragLayer.getChildCount();
            if (childCount > 0) {
                View childAt = dragLayer.getChildAt(childCount - 1);
                AppTransitionOverlayView appTransitionOverlayView = this.f16680b;
                if (childAt != appTransitionOverlayView) {
                    appTransitionOverlayView.bringToFront();
                }
            }
        }
    }

    public final void i() {
        ValueAnimator valueAnimator = this.f16692p;
        if (valueAnimator != null) {
            if (!valueAnimator.isRunning() && !this.f16692p.isStarted()) {
                return;
            }
            this.f16692p.cancel();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f16692p = ofFloat;
        ofFloat.setInterpolator(f16675D);
        this.f16692p.addUpdateListener(new C2(0, this));
        this.f16692p.addListener(new B0.l(11, this));
    }

    public final void k() {
        try {
            this.f16690n = false;
            p();
            int[] iArr = this.f16681c;
            iArr[0] = 0;
            iArr[1] = 0;
            AppTransitionOverlayView appTransitionOverlayView = this.f16680b;
            if (appTransitionOverlayView != null) {
                appTransitionOverlayView.resetAndHide();
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final boolean l() {
        if (Build.VERSION.SDK_INT >= 30) {
            ViewTreeObserverOnGlobalLayoutListenerC2202y viewTreeObserverOnGlobalLayoutListenerC2202y = this.f16677B;
            if (AbstractC1854a.v(viewTreeObserverOnGlobalLayoutListenerC2202y) && viewTreeObserverOnGlobalLayoutListenerC2202y.f24912A) {
                this.f16677B = null;
            }
        }
        if (this.f16677B == null && this.f16676A == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c A[Catch: all -> 0x0028, TryCatch #0 {all -> 0x0028, blocks: (B:3:0x0009, B:7:0x0011, B:9:0x001f, B:12:0x0031, B:14:0x0035, B:16:0x0039, B:18:0x003f, B:20:0x0047, B:21:0x004e, B:24:0x005c, B:27:0x0088, B:30:0x009d, B:32:0x00c6, B:43:0x0102, B:45:0x012e, B:46:0x0139, B:54:0x002b), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012e A[Catch: all -> 0x0028, TryCatch #0 {all -> 0x0028, blocks: (B:3:0x0009, B:7:0x0011, B:9:0x001f, B:12:0x0031, B:14:0x0035, B:16:0x0039, B:18:0x003f, B:20:0x0047, B:21:0x004e, B:24:0x005c, B:27:0x0088, B:30:0x009d, B:32:0x00c6, B:43:0x0102, B:45:0x012e, B:46:0x0139, B:54:0x002b), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n(DragLayer dragLayer) {
        View o5;
        boolean z5;
        float f6;
        float f7;
        float f8;
        Launcher launcher;
        ValueAnimator valueAnimator;
        int[] iArr = this.f16682d;
        int[] iArr2 = this.f16681c;
        try {
            if (this.f16689m && dragLayer != null) {
                this.f16689m = false;
                Bitmap bitmap = this.f16688l;
                if (dragLayer.getScaleX() == 1.0f) {
                    if (dragLayer.getScaleY() != 1.0f) {
                    }
                    if (this.f16693q && (valueAnimator = this.f16692p) != null && (valueAnimator.isRunning() || this.f16692p.isStarted())) {
                        this.f16693q = false;
                        this.f16692p.cancel();
                    }
                    p();
                    o5 = o(dragLayer, iArr2);
                    d();
                    if (o5 == null) {
                        float locationInDragLayer = dragLayer.getLocationInDragLayer(o5, iArr2);
                        int max = Math.max(1, Math.round(o5.getWidth() * locationInDragLayer));
                        int max2 = Math.max(1, Math.round(o5.getHeight() * locationInDragLayer));
                        h(dragLayer);
                        if (this.f16680b != null) {
                            o5.getLocationOnScreen(iArr);
                            if (this.f16680b.bindTransitionVisual(this.f16679a, o5, bitmap, this.f16691o, max, max2, iArr[0], iArr[1])) {
                                float width = dragLayer.getWidth();
                                float height = dragLayer.getHeight();
                                float f9 = iArr2[0];
                                this.f16695s = f9;
                                float f10 = iArr2[1];
                                this.f16696t = f10;
                                this.f16697u = f9 + max;
                                this.f16698v = f10 + max2;
                                if (SystemClock.uptimeMillis() - this.f16694r <= 1200 && (launcher = this.f16679a) != null) {
                                    if (Settings.Secure.getInt(launcher.getContentResolver(), "navigation_mode", 0) == 2) {
                                        z5 = true;
                                        float f11 = width * 0.5f;
                                        if (!z5) {
                                            f6 = width * 0.36f;
                                            f7 = 0.29f * height;
                                            f8 = height * 0.6f;
                                        } else {
                                            f6 = width * 0.44f;
                                            f7 = 0.42f * height;
                                            f8 = height * 0.5f;
                                        }
                                        float f12 = f6 * 0.5f;
                                        float f13 = f11 - f12;
                                        this.f16699w = f13;
                                        float f14 = f7 * 0.5f;
                                        float f15 = f8 - f14;
                                        this.f16700x = f15;
                                        float f16 = f11 + f12;
                                        this.f16701y = f16;
                                        float f17 = f8 + f14;
                                        this.f16702z = f17;
                                        this.f16680b.updateFrame(f13, f15, f16, f17, 0.8f, 1.42f);
                                        this.f16680b.setVisibility(0);
                                        if (this.f16691o) {
                                            this.f16686j = new WeakReference(o5);
                                            o5.setAlpha(0.0f);
                                        }
                                        this.f16690n = true;
                                        return true;
                                    }
                                }
                                z5 = false;
                                float f112 = width * 0.5f;
                                if (!z5) {
                                }
                                float f122 = f6 * 0.5f;
                                float f132 = f112 - f122;
                                this.f16699w = f132;
                                float f142 = f7 * 0.5f;
                                float f152 = f8 - f142;
                                this.f16700x = f152;
                                float f162 = f112 + f122;
                                this.f16701y = f162;
                                float f172 = f8 + f142;
                                this.f16702z = f172;
                                this.f16680b.updateFrame(f132, f152, f162, f172, 0.8f, 1.42f);
                                this.f16680b.setVisibility(0);
                                if (this.f16691o) {
                                }
                                this.f16690n = true;
                                return true;
                            }
                        }
                    }
                }
                dragLayer.setScaleX(1.0f);
                dragLayer.setScaleY(1.0f);
                if (this.f16693q) {
                    this.f16693q = false;
                    this.f16692p.cancel();
                }
                p();
                o5 = o(dragLayer, iArr2);
                d();
                if (o5 == null) {
                }
            }
            return false;
        } catch (Throwable th) {
            this.f16690n = false;
            p();
            th.getMessage();
            return false;
        }
    }

    public final View o(DragLayer dragLayer, int[] iArr) {
        View view;
        View view2;
        int currentPage;
        CustomIconView j6;
        CustomIconView j7;
        this.f16691o = false;
        WeakReference weakReference = this.f16684h;
        if (weakReference != null) {
            view = (View) weakReference.get();
        } else {
            view = null;
        }
        if (m(dragLayer, view, iArr)) {
            this.f16691o = true;
            return view;
        }
        WeakReference weakReference2 = this.f16685i;
        if (weakReference2 != null) {
            view2 = (View) weakReference2.get();
        } else {
            view2 = null;
        }
        if (m(dragLayer, view2, iArr)) {
            this.f16691o = false;
            return view2;
        }
        if (this.f16687k != null) {
            Launcher launcher = this.f16679a;
            Hotseat hotseat = launcher.getHotseat();
            if (hotseat != null && hotseat.getLayout() != null && (j7 = j(hotseat.getLayout().getShortcutsAndWidgets(), this.f16687k, dragLayer, iArr)) != null) {
                this.f16691o = true;
                return j7;
            }
            Workspace workspace = launcher.getWorkspace();
            if (workspace != null && (currentPage = workspace.getCurrentPage()) >= 0 && currentPage < workspace.getChildCount()) {
                View childAt = workspace.getChildAt(currentPage);
                if ((childAt instanceof CellLayout) && (j6 = j(((CellLayout) childAt).getShortcutsAndWidgets(), this.f16687k, dragLayer, iArr)) != null) {
                    this.f16691o = true;
                    return j6;
                }
            }
        }
        return null;
    }

    public final void p() {
        WeakReference weakReference = this.f16686j;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (view != null && view.getAlpha() != 1.0f) {
                view.setAlpha(1.0f);
            }
            this.f16686j = null;
        }
    }

    public final void q(View view, Bitmap bitmap, ComponentName componentName, View view2) {
        boolean z5;
        WeakReference weakReference;
        WeakReference weakReference2;
        c();
        if (bitmap != null && !bitmap.isRecycled()) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (view == null && !z5) {
            d();
            return;
        }
        if (view != null) {
            weakReference = new WeakReference(view);
        } else {
            weakReference = null;
        }
        this.f16684h = weakReference;
        if (view2 != null) {
            weakReference2 = new WeakReference(view2);
        } else {
            weakReference2 = null;
        }
        this.f16685i = weakReference2;
        this.f16687k = componentName;
        if (!z5) {
            bitmap = null;
        }
        this.f16688l = bitmap;
        this.f16689m = true;
    }

    public final void r(Q1 q12, t3 t3Var, t3 t3Var2, Runnable runnable) {
        Objects.toString(q12);
        Objects.toString(t3Var);
        Objects.toString(t3Var2);
        Objects.toString(runnable);
        if (q12 != Q1.f17309m && q12 != Q1.f17310n) {
            Objects.toString(t3Var);
            Objects.toString(t3Var2);
            Objects.toString(runnable);
            this.f16679a.closeWidgetView(true);
        }
    }
}
