package com.luutinhit.launcher6;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.DragLayer;
import java.util.WeakHashMap;

/* renamed from: com.luutinhit.launcher6.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnKeyListenerC1570f extends FrameLayout implements View.OnKeyListener {

    /* renamed from: S, reason: collision with root package name */
    public static final Rect f18197S = new Rect();

    /* renamed from: A, reason: collision with root package name */
    public boolean f18198A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f18199B;

    /* renamed from: C, reason: collision with root package name */
    public boolean f18200C;

    /* renamed from: D, reason: collision with root package name */
    public int f18201D;

    /* renamed from: E, reason: collision with root package name */
    public int f18202E;

    /* renamed from: F, reason: collision with root package name */
    public int f18203F;

    /* renamed from: G, reason: collision with root package name */
    public int f18204G;

    /* renamed from: H, reason: collision with root package name */
    public final int f18205H;

    /* renamed from: I, reason: collision with root package name */
    public int f18206I;

    /* renamed from: J, reason: collision with root package name */
    public int f18207J;

    /* renamed from: K, reason: collision with root package name */
    public final int f18208K;

    /* renamed from: L, reason: collision with root package name */
    public final int f18209L;

    /* renamed from: M, reason: collision with root package name */
    public int f18210M;

    /* renamed from: N, reason: collision with root package name */
    public int f18211N;

    /* renamed from: O, reason: collision with root package name */
    public int f18212O;

    /* renamed from: P, reason: collision with root package name */
    public int f18213P;

    /* renamed from: Q, reason: collision with root package name */
    public int f18214Q;

    /* renamed from: R, reason: collision with root package name */
    public int f18215R;

    /* renamed from: k, reason: collision with root package name */
    public final Launcher f18216k;

    /* renamed from: l, reason: collision with root package name */
    public final C1553a2 f18217l;

    /* renamed from: m, reason: collision with root package name */
    public final CellLayout f18218m;

    /* renamed from: n, reason: collision with root package name */
    public final DragLayer f18219n;

    /* renamed from: o, reason: collision with root package name */
    public final ImageView f18220o;

    /* renamed from: p, reason: collision with root package name */
    public final ImageView f18221p;

    /* renamed from: q, reason: collision with root package name */
    public final ImageView f18222q;

    /* renamed from: r, reason: collision with root package name */
    public final ImageView f18223r;

    /* renamed from: s, reason: collision with root package name */
    public final Rect f18224s;

    /* renamed from: t, reason: collision with root package name */
    public final int f18225t;

    /* renamed from: u, reason: collision with root package name */
    public final int f18226u;

    /* renamed from: v, reason: collision with root package name */
    public final int[] f18227v;

    /* renamed from: w, reason: collision with root package name */
    public final int[] f18228w;

    /* renamed from: x, reason: collision with root package name */
    public final int[] f18229x;

    /* renamed from: y, reason: collision with root package name */
    public final I2.D f18230y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f18231z;

    public ViewOnKeyListenerC1570f(Context context, C1553a2 c1553a2, CellLayout cellLayout, DragLayer dragLayer) {
        super(context);
        I2.D d6;
        this.f18227v = new int[2];
        this.f18228w = new int[2];
        this.f18229x = new int[2];
        this.f18214Q = 0;
        this.f18215R = 0;
        this.f18216k = (Launcher) context;
        this.f18218m = cellLayout;
        this.f18217l = c1553a2;
        C1561c2 c1561c2 = (C1561c2) c1553a2.getAppWidgetInfo();
        int i6 = ((AppWidgetProviderInfo) c1561c2).resizeMode;
        this.f18205H = i6;
        this.f18219n = dragLayer;
        this.f18208K = c1561c2.f17852n;
        this.f18209L = c1561c2.f17853o;
        if (((AccessibilityManager) getContext().getSystemService("accessibility")).isEnabled()) {
            d6 = new I2.D(1, this);
        } else {
            d6 = null;
        }
        this.f18230y = d6;
        setForeground(context.getDrawable(R.drawable.widget_resize_frame_new));
        setPadding(0, 0, 0, 0);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.widget_handle_margin);
        ImageView imageView = new ImageView(context);
        this.f18220o = imageView;
        imageView.setImageResource(R.drawable.ic_widget_resize_handle);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 19);
        layoutParams.leftMargin = dimensionPixelSize;
        addView(imageView, layoutParams);
        ImageView imageView2 = new ImageView(context);
        this.f18221p = imageView2;
        imageView2.setImageResource(R.drawable.ic_widget_resize_handle);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2, 21);
        layoutParams2.rightMargin = dimensionPixelSize;
        addView(imageView2, layoutParams2);
        ImageView imageView3 = new ImageView(context);
        this.f18222q = imageView3;
        imageView3.setImageResource(R.drawable.ic_widget_resize_handle);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2, 49);
        layoutParams3.topMargin = dimensionPixelSize;
        addView(imageView3, layoutParams3);
        ImageView imageView4 = new ImageView(context);
        this.f18223r = imageView4;
        imageView4.setImageResource(R.drawable.ic_widget_resize_handle);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2, 81);
        layoutParams4.bottomMargin = dimensionPixelSize;
        addView(imageView4, layoutParams4);
        if (!c1561c2.f17849k) {
            this.f18224s = AppWidgetHostView.getDefaultPaddingForWidget(context, c1553a2.getAppWidgetInfo().provider, null);
        } else {
            context.getResources();
            this.f18224s = new Rect(0, 0, 0, 0);
        }
        if (i6 == 1) {
            imageView3.setVisibility(8);
            imageView4.setVisibility(8);
        } else if (i6 == 2) {
            imageView.setVisibility(8);
            imageView2.setVisibility(8);
        }
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.resize_frame_background_padding);
        this.f18225t = dimensionPixelSize2;
        this.f18226u = dimensionPixelSize2 * 3;
        cellLayout.x(c1553a2);
        setOnKeyListener(this);
    }

    public static void a(Launcher launcher, int i6, int i7, Rect rect) {
        if (rect == null) {
            rect = new Rect();
        }
        Rect P02 = Workspace.P0(launcher, 0);
        Rect P03 = Workspace.P0(launcher, 1);
        float f6 = launcher.getResources().getDisplayMetrics().density;
        int i8 = P02.left;
        int i9 = P02.top;
        int i10 = i6 - 1;
        int i11 = (int) (((P02.right * i10) + (i8 * i6)) / f6);
        int i12 = i7 - 1;
        int i13 = (int) (((P02.bottom * i12) + (i9 * i7)) / f6);
        int i14 = P03.left;
        int i15 = P03.top;
        rect.set((int) (((i10 * P03.right) + (i6 * i14)) / f6), i13, i11, (int) (((i12 * P03.bottom) + (i7 * i15)) / f6));
    }

    public static void d(int i6, int i7, AppWidgetHostView appWidgetHostView, Launcher launcher) {
        Rect rect = f18197S;
        a(launcher, i6, i7, rect);
        appWidgetHostView.updateAppWidgetSize(null, rect.left, rect.top, rect.right, rect.bottom);
        appWidgetHostView.setPadding(0, 0, 0, 0);
    }

    public final void b(boolean z5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        CellLayout cellLayout = this.f18218m;
        int widthGap = cellLayout.getWidthGap() + cellLayout.getCellWidth();
        int heightGap = cellLayout.getHeightGap() + cellLayout.getCellHeight();
        int i16 = this.f18210M + this.f18212O;
        float f6 = ((i16 * 1.0f) / widthGap) - this.f18206I;
        float f7 = (((this.f18211N + this.f18213P) * 1.0f) / heightGap) - this.f18207J;
        int countX = cellLayout.getCountX();
        int countY = cellLayout.getCountY();
        if (Math.abs(f6) > 0.66f) {
            i6 = Math.round(f6);
        } else {
            i6 = 0;
        }
        if (Math.abs(f7) > 0.66f) {
            i7 = Math.round(f7);
        } else {
            i7 = 0;
        }
        if (z5 || i6 != 0 || i7 != 0) {
            C1553a2 c1553a2 = this.f18217l;
            L l2 = (L) c1553a2.getLayoutParams();
            int i17 = l2.f17103f;
            int i18 = l2.g;
            boolean z6 = l2.e;
            if (z6) {
                i8 = l2.f17101c;
            } else {
                i8 = l2.f17099a;
            }
            if (z6) {
                i9 = l2.f17102d;
            } else {
                i9 = l2.f17100b;
            }
            boolean z7 = this.f18231z;
            int i19 = this.f18208K;
            if (z7) {
                i10 = Math.min(l2.f17103f - i19, Math.max(-i8, i6));
                i6 = Math.max(-(l2.f17103f - i19), Math.min(i8, i6 * (-1)));
                i11 = -i6;
            } else if (this.f18198A) {
                i6 = Math.max(-(l2.f17103f - i19), Math.min(countX - (i8 + i17), i6));
                i11 = i6;
                i10 = 0;
            } else {
                i10 = 0;
                i11 = 0;
            }
            boolean z8 = this.f18199B;
            int i20 = this.f18209L;
            if (z8) {
                i13 = Math.min(l2.g - i20, Math.max(-i9, i7));
                i7 = Math.max(-(l2.g - i20), Math.min(i9, i7 * (-1)));
                i12 = -i7;
            } else {
                if (this.f18200C) {
                    i7 = Math.max(-(l2.g - i20), Math.min(countY - (i9 + i18), i7));
                    i12 = i7;
                } else {
                    i12 = 0;
                }
                i13 = 0;
            }
            int[] iArr = this.f18227v;
            iArr[0] = 0;
            iArr[1] = 0;
            boolean z9 = this.f18231z;
            if (z9 || this.f18198A) {
                i17 += i6;
                i8 += i10;
                if (i11 != 0) {
                    if (z9) {
                        i14 = -1;
                    } else {
                        i14 = 1;
                    }
                    iArr[0] = i14;
                }
            }
            int i21 = i17;
            int i22 = i8;
            boolean z10 = this.f18199B;
            if (z10 || this.f18200C) {
                i18 += i7;
                i9 += i13;
                if (i12 != 0) {
                    if (z10) {
                        i15 = -1;
                    } else {
                        i15 = 1;
                    }
                    iArr[1] = i15;
                }
            }
            int i23 = i18;
            int i24 = i9;
            if (!z5 && i12 == 0 && i11 == 0) {
                return;
            }
            int[] iArr2 = this.f18228w;
            if (z5) {
                iArr[0] = iArr2[0];
                iArr[1] = iArr2[1];
            } else {
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
            }
            if (this.f18218m.m(i22, i24, i21, i23, this.f18217l, iArr, z5)) {
                Launcher launcher = this.f18216k;
                I2.D d6 = this.f18230y;
                if (d6 != null && (l2.f17103f != i21 || l2.g != i23)) {
                    d6.a(launcher.getString(R.string.widget_resized, Integer.valueOf(i21), Integer.valueOf(i23)));
                }
                l2.f17101c = i22;
                l2.f17102d = i24;
                l2.f17103f = i21;
                l2.g = i23;
                this.f18207J += i12;
                this.f18206I += i11;
                if (!z5) {
                    d(i21, i23, c1553a2, launcher);
                }
            }
            c1553a2.requestLayout();
        }
    }

    public final void c(boolean z5) {
        DragLayer.LayoutParams layoutParams = (DragLayer.LayoutParams) getLayoutParams();
        C1553a2 c1553a2 = this.f18217l;
        int width = c1553a2.getWidth();
        int i6 = this.f18225t;
        int i7 = i6 * 2;
        Rect rect = this.f18224s;
        int i8 = ((width + i7) - rect.left) - rect.right;
        int height = ((c1553a2.getHeight() + i7) - rect.top) - rect.bottom;
        int left = c1553a2.getLeft();
        int[] iArr = this.f18229x;
        int i9 = 0;
        iArr[0] = left;
        iArr[1] = c1553a2.getTop();
        V2 shortcutsAndWidgets = this.f18218m.getShortcutsAndWidgets();
        DragLayer dragLayer = this.f18219n;
        dragLayer.getDescendantCoordRelativeToSelf(shortcutsAndWidgets, iArr);
        int i10 = (iArr[0] - i6) + rect.left;
        int i11 = (iArr[1] - i6) + rect.top;
        if (i11 < 0) {
            this.f18214Q = -i11;
        } else {
            this.f18214Q = 0;
        }
        int i12 = i11 + height;
        if (i12 > dragLayer.getHeight()) {
            this.f18215R = -(i12 - dragLayer.getHeight());
        } else {
            this.f18215R = 0;
        }
        ImageView imageView = this.f18223r;
        ImageView imageView2 = this.f18222q;
        ImageView imageView3 = this.f18221p;
        ImageView imageView4 = this.f18220o;
        if (!z5) {
            ((FrameLayout.LayoutParams) layoutParams).width = i8;
            ((FrameLayout.LayoutParams) layoutParams).height = height;
            layoutParams.f16728b = i10;
            layoutParams.f16729c = i11;
            imageView4.setAlpha(1.0f);
            imageView3.setAlpha(1.0f);
            imageView2.setAlpha(1.0f);
            imageView.setAlpha(1.0f);
            requestLayout();
        } else {
            PropertyValuesHolder[] propertyValuesHolderArr = {PropertyValuesHolder.ofInt("width", ((FrameLayout.LayoutParams) layoutParams).width, i8), PropertyValuesHolder.ofInt("height", ((FrameLayout.LayoutParams) layoutParams).height, height), PropertyValuesHolder.ofInt("x", layoutParams.f16728b, i10), PropertyValuesHolder.ofInt("y", layoutParams.f16729c, i11)};
            WeakHashMap weakHashMap = S1.f17335a;
            ObjectAnimator objectAnimator = new ObjectAnimator();
            objectAnimator.setTarget(layoutParams);
            objectAnimator.setValues(propertyValuesHolderArr);
            objectAnimator.addListener(S1.f17336b);
            new C1663w0(objectAnimator, this);
            ObjectAnimator a6 = S1.a(imageView4, "alpha", 1.0f);
            ObjectAnimator a7 = S1.a(imageView3, "alpha", 1.0f);
            ObjectAnimator a8 = S1.a(imageView2, "alpha", 1.0f);
            ObjectAnimator a9 = S1.a(imageView, "alpha", 1.0f);
            objectAnimator.addUpdateListener(new C1566e(i9, this));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.addListener(S1.f17336b);
            int i13 = this.f18205H;
            if (i13 == 2) {
                animatorSet.playTogether(objectAnimator, a8, a9);
            } else if (i13 == 1) {
                animatorSet.playTogether(objectAnimator, a6, a7);
            } else {
                animatorSet.playTogether(objectAnimator, a6, a7, a8, a9);
            }
            animatorSet.setDuration(150L);
            animatorSet.start();
        }
        setFocusableInTouchMode(true);
        requestFocus();
    }

    public final void e(int i6, int i7) {
        boolean z5 = this.f18231z;
        DragLayer dragLayer = this.f18219n;
        int i8 = this.f18226u;
        if (z5) {
            int max = Math.max(-this.f18203F, i6);
            this.f18210M = max;
            this.f18210M = Math.min(this.f18201D - (i8 * 2), max);
        } else if (this.f18198A) {
            int min = Math.min(dragLayer.getWidth() - (this.f18203F + this.f18201D), i6);
            this.f18210M = min;
            this.f18210M = Math.max((i8 * 2) + (-this.f18201D), min);
        }
        if (this.f18199B) {
            int max2 = Math.max(-this.f18204G, i7);
            this.f18211N = max2;
            this.f18211N = Math.min(this.f18202E - (i8 * 2), max2);
        } else if (this.f18200C) {
            int min2 = Math.min(dragLayer.getHeight() - (this.f18204G + this.f18202E), i7);
            this.f18211N = min2;
            this.f18211N = Math.max((i8 * 2) + (-this.f18202E), min2);
        }
        DragLayer.LayoutParams layoutParams = (DragLayer.LayoutParams) getLayoutParams();
        if (this.f18231z) {
            int i9 = this.f18203F;
            int i10 = this.f18210M;
            layoutParams.f16728b = i9 + i10;
            ((FrameLayout.LayoutParams) layoutParams).width = this.f18201D - i10;
        } else if (this.f18198A) {
            ((FrameLayout.LayoutParams) layoutParams).width = this.f18201D + this.f18210M;
        }
        if (this.f18199B) {
            int i11 = this.f18204G;
            int i12 = this.f18211N;
            layoutParams.f16729c = i11 + i12;
            ((FrameLayout.LayoutParams) layoutParams).height = this.f18202E - i12;
        } else if (this.f18200C) {
            ((FrameLayout.LayoutParams) layoutParams).height = this.f18202E + this.f18211N;
        }
        b(false);
        requestLayout();
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i6, KeyEvent keyEvent) {
        if (w3.j0.D(i6)) {
            this.f18219n.clearAllResizeFrames();
            this.f18217l.requestFocus();
            return true;
        }
        return false;
    }
}
