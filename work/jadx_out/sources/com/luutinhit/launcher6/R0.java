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
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;

/* loaded from: classes.dex */
public abstract class R0 extends InsertAbleFrameLayout {

    /* renamed from: k, reason: collision with root package name */
    public final Paint f17315k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f17316l;

    /* renamed from: m, reason: collision with root package name */
    public int f17317m;

    /* renamed from: n, reason: collision with root package name */
    public View f17318n;

    public R0(Context context) {
        super(context, null);
        Paint paint = new Paint(1);
        this.f17315k = paint;
        paint.setColor(-16777216);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            new Handler(Looper.getMainLooper()).post(new RunnableC1648s1(1, this, canvas));
            return;
        }
        if (this.f17316l) {
            int width = getWidth();
            synchronized (canvas) {
                try {
                    try {
                        canvas.drawRect(width - this.f17317m, 0.0f, width, getHeight(), this.f17315k);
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
            this.f17316l = z5;
            this.f17317m = rect.right;
            if (!z5) {
                rect2 = new Rect(0, rect.top, 0, rect.bottom);
            } else {
                rect2 = rect;
            }
            setInsets(rect2);
            view = this.f17318n;
            if (view != null && this.f17316l) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                i6 = marginLayoutParams.leftMargin;
                i7 = rect.left;
                if (i6 == i7 || marginLayoutParams.rightMargin != rect.right) {
                    marginLayoutParams.leftMargin = i7;
                    marginLayoutParams.rightMargin = rect.right;
                    this.f17318n.setLayoutParams(marginLayoutParams);
                }
            }
            return true;
        }
        z5 = false;
        this.f17316l = z5;
        this.f17317m = rect.right;
        if (!z5) {
        }
        setInsets(rect2);
        view = this.f17318n;
        if (view != null) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            i6 = marginLayoutParams.leftMargin;
            i7 = rect.left;
            if (i6 == i7) {
            }
            marginLayoutParams.leftMargin = i7;
            marginLayoutParams.rightMargin = rect.right;
            this.f17318n.setLayoutParams(marginLayoutParams);
        }
        return true;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        if (getChildCount() > 0) {
            this.f17318n = getChildAt(0);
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
