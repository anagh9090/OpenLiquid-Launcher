package w3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.core.LiquidGlassView;
import java.lang.ref.WeakReference;

/* renamed from: w3.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC2202y extends FrameLayout implements ViewTreeObserver.OnGlobalLayoutListener, SurfaceHolder.Callback2, InterfaceC2199v {

    /* renamed from: D, reason: collision with root package name */
    public static int f24911D;

    /* renamed from: A, reason: collision with root package name */
    public boolean f24912A;

    /* renamed from: B, reason: collision with root package name */
    public final RunnableC2201x f24913B;

    /* renamed from: C, reason: collision with root package name */
    public final RunnableC2201x f24914C;

    /* renamed from: k, reason: collision with root package name */
    public final int f24915k;

    /* renamed from: l, reason: collision with root package name */
    public final SurfaceView f24916l;

    /* renamed from: m, reason: collision with root package name */
    public final RectF f24917m;

    /* renamed from: n, reason: collision with root package name */
    public final Rect f24918n;

    /* renamed from: o, reason: collision with root package name */
    public final Rect f24919o;

    /* renamed from: p, reason: collision with root package name */
    public final int[] f24920p;

    /* renamed from: q, reason: collision with root package name */
    public final Paint f24921q;

    /* renamed from: r, reason: collision with root package name */
    public View f24922r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f24923s;

    /* renamed from: t, reason: collision with root package name */
    public float f24924t;

    /* renamed from: u, reason: collision with root package name */
    public C2200w f24925u;

    /* renamed from: v, reason: collision with root package name */
    public WindowManager f24926v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f24927w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f24928x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f24929y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f24930z;

    /* JADX WARN: Type inference failed for: r0v10, types: [w3.x] */
    /* JADX WARN: Type inference failed for: r0v9, types: [w3.x] */
    public ViewTreeObserverOnGlobalLayoutListenerC2202y(Context context) {
        super(context);
        int i6 = f24911D + 1;
        f24911D = i6;
        this.f24915k = i6;
        this.f24917m = new RectF();
        this.f24918n = new Rect();
        this.f24919o = new Rect();
        this.f24920p = new int[2];
        this.f24921q = new Paint(3);
        this.f24924t = 1.0f;
        final int i7 = 0;
        this.f24913B = new Runnable(this) { // from class: w3.x

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC2202y f24910l;

            {
                this.f24910l = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i7) {
                    case 0:
                        this.f24910l.g();
                        return;
                    default:
                        ViewTreeObserverOnGlobalLayoutListenerC2202y viewTreeObserverOnGlobalLayoutListenerC2202y = this.f24910l;
                        if (!viewTreeObserverOnGlobalLayoutListenerC2202y.f24930z && !viewTreeObserverOnGlobalLayoutListenerC2202y.f24912A) {
                            viewTreeObserverOnGlobalLayoutListenerC2202y.f24928x = true;
                            viewTreeObserverOnGlobalLayoutListenerC2202y.removeCallbacks(viewTreeObserverOnGlobalLayoutListenerC2202y.f24914C);
                            viewTreeObserverOnGlobalLayoutListenerC2202y.f();
                            return;
                        }
                        return;
                }
            }
        };
        final int i8 = 1;
        this.f24914C = new Runnable(this) { // from class: w3.x

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC2202y f24910l;

            {
                this.f24910l = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i8) {
                    case 0:
                        this.f24910l.g();
                        return;
                    default:
                        ViewTreeObserverOnGlobalLayoutListenerC2202y viewTreeObserverOnGlobalLayoutListenerC2202y = this.f24910l;
                        if (!viewTreeObserverOnGlobalLayoutListenerC2202y.f24930z && !viewTreeObserverOnGlobalLayoutListenerC2202y.f24912A) {
                            viewTreeObserverOnGlobalLayoutListenerC2202y.f24928x = true;
                            viewTreeObserverOnGlobalLayoutListenerC2202y.removeCallbacks(viewTreeObserverOnGlobalLayoutListenerC2202y.f24914C);
                            viewTreeObserverOnGlobalLayoutListenerC2202y.f();
                            return;
                        }
                        return;
                }
            }
        };
        setImportantForAccessibility(4);
        SurfaceView surfaceView = new SurfaceView(context);
        this.f24916l = surfaceView;
        surfaceView.setZOrderOnTop(true);
        surfaceView.getHolder().setFormat(-3);
        surfaceView.getHolder().addCallback(this);
        addView(surfaceView, new FrameLayout.LayoutParams(1, 1));
    }

    public static void c(Canvas canvas, LiquidGlassView liquidGlassView, int i6, int i7) {
        int width = liquidGlassView.getWidth();
        int height = liquidGlassView.getHeight();
        boolean z5 = liquidGlassView instanceof BubbleTextView;
        if (z5) {
            BubbleTextView bubbleTextView = (BubbleTextView) liquidGlassView;
            if (bubbleTextView.getIconView() != null && bubbleTextView.getIconView().getWidth() > 0) {
                width = bubbleTextView.getIconView().getWidth();
            }
        }
        if (z5) {
            BubbleTextView bubbleTextView2 = (BubbleTextView) liquidGlassView;
            if (bubbleTextView2.getIconView() != null && bubbleTextView2.getIconView().getHeight() > 0) {
                height = bubbleTextView2.getIconView().getHeight();
            }
        }
        if (width > 0 && height > 0 && (width != i6 || height != i7)) {
            int save = canvas.save();
            canvas.scale(i6 / width, i7 / height);
            liquidGlassView.t(canvas);
            canvas.restoreToCount(save);
            return;
        }
        liquidGlassView.t(canvas);
    }

    public final void a() {
        View view = this.f24922r;
        RectF rectF = this.f24917m;
        if (view != null && view.isAttachedToWindow()) {
            View view2 = this.f24922r;
            int[] iArr = this.f24920p;
            view2.getLocationOnScreen(iArr);
            float scaleX = this.f24922r.getScaleX() * this.f24922r.getWidth();
            float scaleY = this.f24922r.getScaleY() * this.f24922r.getHeight();
            if (scaleX > 0.0f && scaleY > 0.0f) {
                int i6 = iArr[0];
                int i7 = iArr[1];
                rectF.set(i6, i7, i6 + scaleX, i7 + scaleY);
                return;
            }
            rectF.setEmpty();
            return;
        }
        rectF.setEmpty();
    }

    public final void b(Canvas canvas, Drawable drawable, ColorFilter colorFilter, int i6, int i7) {
        Bitmap bitmap;
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (colorFilter != null && (bitmap = bitmapDrawable.getBitmap()) != null && !bitmap.isRecycled()) {
                Paint paint = this.f24921q;
                paint.setColorFilter(colorFilter);
                canvas.drawBitmap(bitmap, (Rect) null, this.f24918n, paint);
                paint.setColorFilter(null);
                return;
            }
        }
        Rect bounds = drawable.getBounds();
        Rect rect = this.f24919o;
        rect.set(bounds);
        drawable.setBounds(0, 0, i6, i7);
        drawable.draw(canvas);
        drawable.setBounds(rect);
    }

    public final void d() {
        SurfaceHolder holder;
        Canvas canvas;
        if (!this.f24930z && !this.f24912A && this.f24922r != null && (holder = this.f24916l.getHolder()) != null && holder.getSurface() != null && holder.getSurface().isValid()) {
            try {
                try {
                    canvas = holder.lockHardwareCanvas();
                } catch (Throwable unused) {
                    this.f24929y = true;
                    canvas = null;
                }
            } catch (Throwable unused2) {
                canvas = holder.lockCanvas();
            }
            if (canvas == null) {
                if (this.f24929y) {
                    this.f24925u = null;
                    f();
                    return;
                }
                return;
            }
            try {
                try {
                    canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    e(canvas, this.f24922r);
                } finally {
                    try {
                        holder.unlockCanvasAndPost(canvas);
                    } catch (Throwable unused3) {
                        this.f24929y = true;
                    }
                }
            } catch (Throwable unused4) {
                this.f24929y = true;
            }
            if (this.f24929y) {
                this.f24925u = null;
                f();
            }
        }
    }

    public final void e(Canvas canvas, View view) {
        Canvas canvas2;
        Drawable background;
        Drawable background2;
        float f6;
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        if (width > 0 && height > 0) {
            this.f24918n.set(0, 0, width, height);
            ViewParent parent = view.getParent();
            if (parent instanceof BubbleTextView) {
                BubbleTextView bubbleTextView = (BubbleTextView) parent;
                c(canvas, bubbleTextView, width, height);
                Drawable icon = bubbleTextView.getIcon();
                if (icon == null) {
                    icon = view.getBackground();
                }
                Drawable drawable = icon;
                if (drawable != null) {
                    b(canvas, drawable, null, width, height);
                    return;
                }
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                if (view instanceof LiquidGlassView) {
                    LiquidGlassView liquidGlassView = (LiquidGlassView) view;
                    c(canvas2, liquidGlassView, width, height);
                    if (liquidGlassView.B() && M.u() == 2) {
                        M.k(canvas2, this.f24918n, M.G(M.f24667u));
                    }
                    if (liquidGlassView.getChildCount() > 0) {
                        View childAt = liquidGlassView.getChildAt(0);
                        if (childAt instanceof ImageView) {
                            ImageView imageView = (ImageView) childAt;
                            if (imageView.getDrawable() != null) {
                                background2 = imageView.getDrawable();
                            } else {
                                background2 = imageView.getBackground();
                            }
                            Drawable drawable2 = background2;
                            if (drawable2 != null) {
                                b(canvas2, drawable2, imageView.getColorFilter(), width, height);
                                return;
                            }
                        }
                    }
                } else if (view instanceof ImageView) {
                    ImageView imageView2 = (ImageView) view;
                    if (imageView2.getDrawable() != null) {
                        background = imageView2.getDrawable();
                    } else {
                        background = imageView2.getBackground();
                    }
                    Drawable drawable3 = background;
                    if (drawable3 != null) {
                        b(canvas2, drawable3, imageView2.getColorFilter(), width, height);
                        return;
                    }
                }
            }
            float alpha = view.getAlpha();
            float f7 = 1.0f;
            if (alpha != 1.0f) {
                view.setAlpha(1.0f);
            }
            int save = canvas2.save();
            try {
                if (view.getWidth() > 0) {
                    f6 = width / view.getWidth();
                } else {
                    f6 = 1.0f;
                }
                if (view.getHeight() > 0) {
                    f7 = height / view.getHeight();
                }
                canvas2.scale(f6, f7);
                view.draw(canvas2);
                canvas2.restoreToCount(save);
                if (alpha != 1.0f) {
                    view.setAlpha(alpha);
                }
            } catch (Throwable th) {
                canvas2.restoreToCount(save);
                if (alpha != 1.0f) {
                    view.setAlpha(alpha);
                }
                throw th;
            }
        }
    }

    public final void f() {
        if ((this.f24928x || this.f24929y) && !this.f24930z && !this.f24912A) {
            this.f24930z = true;
            h();
            this.f24925u = null;
            C2198u c2198u = C2200w.f24906c;
            if (c2198u.f24905l.get() == this) {
                c2198u.f24905l.clear();
            }
            postOnAnimation(this.f24913B);
        }
    }

    public final void g() {
        WindowManager windowManager;
        if (this.f24912A) {
            return;
        }
        this.f24912A = true;
        removeCallbacks(this.f24913B);
        removeCallbacks(this.f24914C);
        h();
        C2198u c2198u = C2200w.f24906c;
        if (c2198u.f24905l.get() == this) {
            c2198u.f24905l.clear();
        }
        this.f24925u = null;
        this.f24922r = null;
        this.f24916l.getHolder().removeCallback(this);
        if (this.f24927w && (windowManager = this.f24926v) != null) {
            this.f24927w = false;
            try {
                windowManager.removeViewImmediate(this);
            } catch (Throwable unused) {
            }
        } else if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).removeView(this);
        }
        this.f24926v = null;
    }

    public int getSessionId() {
        return this.f24915k;
    }

    public final void h() {
        View view = this.f24922r;
        if (view != null && this.f24923s) {
            float alpha = view.getAlpha();
            float f6 = this.f24924t;
            if (alpha != f6) {
                this.f24922r.setAlpha(f6);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
    
        r1 = r6.f24916l.getSurfaceControl();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        SurfaceControl surfaceControl;
        boolean isValid;
        if (this.f24925u != null) {
            RectF rectF = this.f24917m;
            if (!rectF.isEmpty() && !this.f24930z && !this.f24912A && surfaceControl != null) {
                isValid = surfaceControl.isValid();
                if (isValid) {
                    C2200w c2200w = this.f24925u;
                    c2200w.getClass();
                    Bundle bundle = new Bundle(3);
                    bundle.putParcelable("gesture_nav_contract_icon_position", new RectF(rectF));
                    bundle.putParcelable("gesture_nav_contract_surface_control", surfaceControl);
                    C2198u c2198u = C2200w.f24906c;
                    if (c2198u.f24904k == null) {
                        c2198u.f24904k = new Messenger(new Handler(Looper.getMainLooper(), c2198u));
                    }
                    c2198u.f24905l = new WeakReference(this);
                    Message obtain = Message.obtain();
                    obtain.what = 0;
                    obtain.arg1 = getSessionId();
                    obtain.replyTo = c2198u.f24904k;
                    bundle.putParcelable("gesture_nav_contract_finish_callback", obtain);
                    Message obtain2 = Message.obtain();
                    obtain2.copyFrom(c2200w.f24908b);
                    obtain2.setData(bundle);
                    try {
                        obtain2.replyTo.send(obtain2);
                    } catch (RemoteException | RuntimeException unused) {
                    }
                }
            }
        }
    }

    public final void j() {
        View view;
        if (!this.f24930z && !this.f24912A && (view = this.f24922r) != null && view.isAttachedToWindow()) {
            RectF rectF = this.f24917m;
            float f6 = rectF.left;
            float f7 = rectF.top;
            float f8 = rectF.right;
            float f9 = rectF.bottom;
            a();
            if (!rectF.isEmpty()) {
                if (Math.abs(f6 - rectF.left) > 0.5f || Math.abs(f7 - rectF.top) > 0.5f || Math.abs(f8 - rectF.right) > 0.5f || Math.abs(f9 - rectF.bottom) > 0.5f) {
                    i();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        if (getViewTreeObserver().isAlive()) {
            getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
        h();
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        j();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f24912A) {
            this.f24930z = true;
            g();
            return false;
        }
        return false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i6, int i7, int i8) {
        d();
        i();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        d();
        i();
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
        d();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }
}
