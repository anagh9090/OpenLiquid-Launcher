package com.luutinhit.launcher6;

import android.animation.ObjectAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.luutinhit.launcherios.searchview.SearchViewLayout;

/* loaded from: classes.dex */
public class LauncherRootView extends InsertAbleFrameLayout {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f17151q = 0;

    /* renamed from: k, reason: collision with root package name */
    public final Paint f17152k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f17153l;

    /* renamed from: m, reason: collision with root package name */
    public int f17154m;

    /* renamed from: n, reason: collision with root package name */
    public View f17155n;

    /* renamed from: o, reason: collision with root package name */
    public final Launcher f17156o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f17157p;

    public LauncherRootView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (context instanceof Launcher) {
            this.f17156o = (Launcher) context;
        }
        Paint paint = new Paint(1);
        this.f17152k = paint;
        paint.setColor(-16777216);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            new Handler(Looper.getMainLooper()).post(new RunnableC1648s1(6, this, canvas));
            return;
        }
        if (this.f17153l) {
            int width = getWidth();
            synchronized (canvas) {
                try {
                    try {
                        canvas.drawRect(width - this.f17154m, 0.0f, width, getHeight(), this.f17152k);
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SearchViewLayout searchViewLayout;
        boolean z5;
        try {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.f17157p = false;
            }
            Launcher launcher = this.f17156o;
            if (launcher != null && launcher.pullDetector != null && !launcher.isWidgetConfigOverlayShowing() && !launcher.isCustomizeColorAppVisible() && !launcher.isOpeningEditMenu()) {
                if (!this.f17157p && launcher.isOnCustomContent()) {
                    if (actionMasked == 1 || actionMasked == 3) {
                        w3.W w5 = launcher.pullDetector;
                        w5.f24712j = true;
                        w5.f24708d = false;
                        w5.e = false;
                        w5.f24711i = 0.0f;
                        w5.f24717o = -1;
                    }
                }
                launcher.pullDetector.e(motionEvent);
                boolean z6 = this.f17157p;
                if (!z6) {
                    w3.W w6 = launcher.pullDetector;
                    if (w6.f24708d && (searchViewLayout = w6.f24715m) != null) {
                        if (searchViewLayout.f20355k == L3.f.f2063k) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            this.f17157p = true;
                            MotionEvent obtain = MotionEvent.obtain(motionEvent);
                            obtain.setAction(3);
                            try {
                                super.dispatchTouchEvent(obtain);
                                return true;
                            } finally {
                                obtain.recycle();
                            }
                        }
                    }
                }
                if (z6) {
                    if (actionMasked != 1 && actionMasked != 3) {
                        return true;
                    }
                    this.f17157p = false;
                    return true;
                }
            }
            return super.dispatchTouchEvent(motionEvent);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (((android.app.ActivityManager) r0).isLowRamDevice() != false) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean fitSystemWindows(Rect rect) {
        boolean z5;
        Rect rect2;
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i6;
        int i7;
        Object systemService;
        if (rect.right > 0) {
            if (f3.f18255h) {
                systemService = getContext().getSystemService((Class<Object>) ActivityManager.class);
            }
            z5 = true;
            this.f17153l = z5;
            this.f17154m = rect.right;
            if (!z5) {
                rect2 = new Rect(0, rect.top, 0, rect.bottom);
            } else {
                rect2 = rect;
            }
            setInsets(rect2);
            view = this.f17155n;
            if (view != null && this.f17153l) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                i6 = marginLayoutParams.leftMargin;
                i7 = rect.left;
                if (i6 == i7 || marginLayoutParams.rightMargin != rect.right) {
                    marginLayoutParams.leftMargin = i7;
                    marginLayoutParams.rightMargin = rect.right;
                    this.f17155n.setLayoutParams(marginLayoutParams);
                }
            }
            return true;
        }
        z5 = false;
        this.f17153l = z5;
        this.f17154m = rect.right;
        if (!z5) {
        }
        setInsets(rect2);
        view = this.f17155n;
        if (view != null) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            i6 = marginLayoutParams.leftMargin;
            i7 = rect.left;
            if (i6 == i7) {
            }
            marginLayoutParams.leftMargin = i7;
            marginLayoutParams.rightMargin = rect.right;
            this.f17155n.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        if (getChildCount() > 0) {
            this.f17155n = getChildAt(0);
        }
        super.onFinishInflate();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        super.setBackground(drawable);
        if (drawable != null) {
            ObjectAnimator duration = ObjectAnimator.ofInt(drawable, "alpha", 0, 255).setDuration(268L);
            duration.setInterpolator(new DecelerateInterpolator());
            duration.start();
        }
    }
}
