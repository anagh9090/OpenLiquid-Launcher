package com.luutinhit.launcher6;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.PixelCopy;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.google.android.renderscript.R;
import com.google.android.renderscript.Toolkit;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import m3.InterfaceC1961i;

/* loaded from: classes.dex */
public class BlurScreenLayout extends InsertAbleFrameLayout implements InterfaceC1961i {

    /* renamed from: T */
    public static Boolean f16524T;

    /* renamed from: A */
    public float f16525A;

    /* renamed from: B */
    public float f16526B;

    /* renamed from: C */
    public float f16527C;

    /* renamed from: D */
    public float f16528D;

    /* renamed from: E */
    public float f16529E;

    /* renamed from: F */
    public float f16530F;

    /* renamed from: G */
    public int f16531G;

    /* renamed from: H */
    public final ViewTreeObserverOnPreDrawListenerC1635p f16532H;

    /* renamed from: I */
    public volatile int f16533I;

    /* renamed from: J */
    public boolean f16534J;

    /* renamed from: K */
    public volatile float f16535K;

    /* renamed from: L */
    public boolean f16536L;

    /* renamed from: M */
    public float f16537M;

    /* renamed from: N */
    public int f16538N;

    /* renamed from: O */
    public float f16539O;

    /* renamed from: P */
    public boolean f16540P;

    /* renamed from: Q */
    public boolean f16541Q;

    /* renamed from: R */
    public ValueAnimator f16542R;

    /* renamed from: S */
    public WeakReference f16543S;

    /* renamed from: k */
    public boolean f16544k;

    /* renamed from: l */
    public final Paint f16545l;

    /* renamed from: m */
    public final Handler f16546m;

    /* renamed from: n */
    public final Handler f16547n;

    /* renamed from: o */
    public final float f16548o;

    /* renamed from: p */
    public boolean f16549p;

    /* renamed from: q */
    public int f16550q;

    /* renamed from: r */
    public View f16551r;

    /* renamed from: s */
    public final Launcher f16552s;

    /* renamed from: t */
    public BitmapDrawable f16553t;

    /* renamed from: u */
    public View f16554u;

    /* renamed from: v */
    public boolean f16555v;

    /* renamed from: w */
    public final int[] f16556w;

    /* renamed from: x */
    public final int[] f16557x;

    /* renamed from: y */
    public float f16558y;

    /* renamed from: z */
    public float f16559z;

    /* JADX WARN: Type inference failed for: r1v1, types: [com.luutinhit.launcher6.p] */
    public BlurScreenLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Launcher launcher;
        this.f16544k = false;
        this.f16556w = new int[2];
        this.f16557x = new int[2];
        this.f16558y = Float.NaN;
        this.f16559z = Float.NaN;
        this.f16525A = Float.NaN;
        this.f16526B = Float.NaN;
        this.f16527C = Float.NaN;
        this.f16528D = Float.NaN;
        this.f16529E = Float.NaN;
        this.f16530F = Float.NaN;
        this.f16531G = -1;
        this.f16532H = new ViewTreeObserver.OnPreDrawListener() { // from class: com.luutinhit.launcher6.p
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                Launcher launcher2;
                DragLayer dragLayer;
                BlurScreenLayout blurScreenLayout = BlurScreenLayout.this;
                View view = blurScreenLayout.f16554u;
                if (view != null) {
                    boolean z5 = false;
                    if (view.isAttachedToWindow() && (launcher2 = blurScreenLayout.f16552s) != null && (dragLayer = launcher2.getDragLayer()) != null) {
                        Object parent = blurScreenLayout.f16554u.getParent();
                        if (parent instanceof View) {
                            int[] iArr = blurScreenLayout.f16556w;
                            dragLayer.getLocationInDragLayer((View) parent, iArr);
                            int[] iArr2 = blurScreenLayout.f16557x;
                            dragLayer.getLocationInDragLayer(blurScreenLayout, iArr2);
                            float left = ((blurScreenLayout.f16554u.getLeft() + iArr[0]) - blurScreenLayout.f16554u.getScrollX()) - iArr2[0];
                            float top = ((blurScreenLayout.f16554u.getTop() + iArr[1]) - blurScreenLayout.f16554u.getScrollY()) - iArr2[1];
                            float scaleX = blurScreenLayout.f16554u.getScaleX();
                            float scaleY = blurScreenLayout.f16554u.getScaleY();
                            float translationX = blurScreenLayout.f16554u.getTranslationX();
                            float translationY = blurScreenLayout.f16554u.getTranslationY();
                            float rotation = blurScreenLayout.f16554u.getRotation();
                            float alpha = blurScreenLayout.f16554u.getAlpha();
                            int visibility = blurScreenLayout.f16554u.getVisibility();
                            if (blurScreenLayout.f16554u.isDirty() || Float.compare(left, blurScreenLayout.f16558y) != 0 || Float.compare(top, blurScreenLayout.f16559z) != 0 || Float.compare(scaleX, blurScreenLayout.f16525A) != 0 || Float.compare(scaleY, blurScreenLayout.f16526B) != 0 || Float.compare(translationX, blurScreenLayout.f16527C) != 0 || Float.compare(translationY, blurScreenLayout.f16528D) != 0 || Float.compare(rotation, blurScreenLayout.f16529E) != 0 || Float.compare(alpha, blurScreenLayout.f16530F) != 0 || visibility != blurScreenLayout.f16531G) {
                                z5 = true;
                            }
                            if (z5) {
                                blurScreenLayout.f16558y = left;
                                blurScreenLayout.f16559z = top;
                                blurScreenLayout.f16525A = scaleX;
                                blurScreenLayout.f16526B = scaleY;
                                blurScreenLayout.f16527C = translationX;
                                blurScreenLayout.f16528D = translationY;
                                blurScreenLayout.f16529E = rotation;
                                blurScreenLayout.f16530F = alpha;
                                blurScreenLayout.f16531G = visibility;
                            }
                        }
                    }
                    if (z5) {
                        blurScreenLayout.invalidate();
                    }
                }
                return true;
            }
        };
        this.f16535K = -1.0f;
        this.f16536L = false;
        this.f16537M = 0.0f;
        this.f16538N = -1;
        this.f16539O = -1.0f;
        this.f16540P = false;
        this.f16541Q = false;
        while (context instanceof ContextWrapper) {
            if (context instanceof Launcher) {
                launcher = (Launcher) context;
                break;
            }
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext == context) {
                break;
            } else {
                context = baseContext;
            }
        }
        if (context instanceof Launcher) {
            launcher = (Launcher) context;
        } else {
            launcher = null;
        }
        this.f16552s = launcher;
        this.f16547n = new Handler(Looper.getMainLooper());
        this.f16546m = new Handler(LauncherModel.f17119A.getLooper());
        Paint paint = new Paint(1);
        this.f16545l = paint;
        paint.setColor(-16777216);
        paint.setStyle(Paint.Style.FILL);
        this.f16548o = 1.0f / Math.max(1, getResources().getInteger(R.integer.down_sample_factor));
    }

    public static void I(ArrayList arrayList, Bitmap bitmap) {
        if (bitmap != null && !arrayList.contains(bitmap)) {
            arrayList.add(bitmap);
        }
    }

    public static /* synthetic */ void a(BlurScreenLayout blurScreenLayout) {
        blurScreenLayout.setTargetApp(null);
        blurScreenLayout.B(2);
    }

    public static /* synthetic */ void b(BlurScreenLayout blurScreenLayout) {
        blurScreenLayout.s();
        blurScreenLayout.l();
        blurScreenLayout.animate().cancel();
        blurScreenLayout.setTargetApp(null);
        if (blurScreenLayout.getBackground() != null) {
            blurScreenLayout.setBackground(null);
        }
        blurScreenLayout.setAlpha(1.0f);
        blurScreenLayout.f16540P = false;
        if (!blurScreenLayout.f16536L) {
            blurScreenLayout.f16536L = true;
            blurScreenLayout.f16537M = 0.0f;
            blurScreenLayout.f16535K = 0.0f;
            blurScreenLayout.p();
            blurScreenLayout.D();
            return;
        }
        blurScreenLayout.f16535K = blurScreenLayout.f16537M;
    }

    public static void c(BlurScreenLayout blurScreenLayout, FrameLayout frameLayout, C1592k1 c1592k1, View view) {
        DragLayer dragLayer = blurScreenLayout.f16552s.getDragLayer();
        blurScreenLayout.setTargetApp(frameLayout);
        if (blurScreenLayout.k(2)) {
            if (Build.VERSION.SDK_INT < 33 && Launcher.isUseLiquidGlass && w3.P.f() && dragLayer != null && dragLayer.getWidth() > 0 && dragLayer.getHeight() > 0) {
                int width = dragLayer.getWidth();
                int height = dragLayer.getHeight();
                boolean z5 = blurScreenLayout.f16544k;
                blurScreenLayout.f16544k = true;
                try {
                    Bitmap m5 = m(dragLayer, frameLayout, view, blurScreenLayout.C(), -1.0f);
                    blurScreenLayout.f16544k = z5;
                    if (v(m5)) {
                        Launcher.j(c1592k1.f18418k, m5, width, height);
                    } else {
                        z(m5);
                    }
                } catch (Throwable th) {
                    blurScreenLayout.f16544k = z5;
                    throw th;
                }
            }
            blurScreenLayout.B(2);
            return;
        }
        if (dragLayer != null && dragLayer.getWidth() > 0 && dragLayer.getHeight() > 0) {
            int i6 = blurScreenLayout.f16533I + 1;
            blurScreenLayout.f16533I = i6;
            blurScreenLayout.f16534J = true;
            int width2 = dragLayer.getWidth();
            int height2 = dragLayer.getHeight();
            Bitmap o5 = blurScreenLayout.o(dragLayer, view);
            if (!v(o5)) {
                z(o5);
                blurScreenLayout.f16534J = false;
                blurScreenLayout.B(2);
                return;
            }
            C c6 = new C(o5, 8, width2, height2);
            if (Launcher.isUseLiquidGlass && w3.P.f()) {
                Bitmap j6 = blurScreenLayout.j(i6, c6, blurScreenLayout.C());
                if (v(j6)) {
                    Launcher.j(c1592k1.f18418k, j6, width2, height2);
                } else {
                    z(j6);
                }
            }
            if (!blurScreenLayout.f16546m.post(new RunnableC1658v(blurScreenLayout, i6, c6, 0))) {
                z(o5);
                blurScreenLayout.f16534J = false;
                return;
            }
            return;
        }
        blurScreenLayout.B(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a1 A[Catch: all -> 0x00c9, TRY_LEAVE, TryCatch #4 {all -> 0x00c9, blocks: (B:20:0x0096, B:22:0x00a1), top: B:19:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0176 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m(DragLayer dragLayer, FrameLayout frameLayout, View view, Bitmap bitmap, float f6) {
        int max;
        int i6;
        int i7;
        boolean z5;
        int i8;
        boolean z6;
        boolean z7;
        Bitmap bitmap2;
        Bitmap bitmap3;
        boolean z8;
        boolean z9;
        Bitmap O5;
        Bitmap bitmap4;
        boolean z10;
        int width = dragLayer.getWidth();
        int height = dragLayer.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        boolean z11 = true;
        if (f6 < 0.0f) {
            i6 = 8;
            max = 3;
        } else if (f6 <= 0.5f) {
            i6 = Math.max(2, (int) Math.ceil(Math.min(width, height) / 420.0f));
            max = 0;
        } else {
            max = Math.max(1, Math.min(25, Math.round(f6 / 4.0f)));
            i6 = 4;
        }
        int max2 = Math.max(2, width / i6);
        int max3 = Math.max(2, height / i6);
        try {
            try {
                if (frameLayout != 0) {
                    if (frameLayout instanceof InterfaceC1961i) {
                        ((InterfaceC1961i) frameLayout).setSuppressDrawForCapture(true);
                        i7 = 0;
                        z5 = true;
                        if (view == 0 && view != frameLayout) {
                            if (view instanceof InterfaceC1961i) {
                                ((InterfaceC1961i) view).setSuppressDrawForCapture(true);
                                i8 = 0;
                                bitmap3 = Bitmap.createBitmap(max2, max3, Bitmap.Config.ARGB_8888);
                                Canvas canvas = new Canvas(bitmap3);
                                if (v(bitmap)) {
                                    z6 = z11;
                                    try {
                                        z7 = z5;
                                        try {
                                            canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new RectF(0.0f, 0.0f, max2, max3), (Paint) null);
                                        } catch (Throwable th) {
                                            th = th;
                                            bitmap2 = null;
                                            try {
                                                th.getMessage();
                                                z(bitmap2);
                                                if (max > 0 && bitmap3 != bitmap2) {
                                                    z(bitmap3);
                                                }
                                                if (frameLayout != 0) {
                                                    if (z7) {
                                                        z9 = false;
                                                        ((InterfaceC1961i) frameLayout).setSuppressDrawForCapture(false);
                                                    } else {
                                                        z9 = false;
                                                        frameLayout.setVisibility(i7);
                                                    }
                                                } else {
                                                    z9 = false;
                                                }
                                                if (view != 0 && view != frameLayout) {
                                                    if (z6) {
                                                        ((InterfaceC1961i) view).setSuppressDrawForCapture(z9);
                                                        return null;
                                                    }
                                                    view.setVisibility(i8);
                                                    return null;
                                                }
                                            } finally {
                                                if (max > 0 && bitmap3 != bitmap2) {
                                                    z(bitmap3);
                                                }
                                                if (frameLayout != 0) {
                                                    if (z7) {
                                                        z8 = false;
                                                        ((InterfaceC1961i) frameLayout).setSuppressDrawForCapture(false);
                                                    } else {
                                                        z8 = false;
                                                        frameLayout.setVisibility(i7);
                                                    }
                                                } else {
                                                    z8 = false;
                                                }
                                                if (view != 0 && view != frameLayout) {
                                                    if (z6) {
                                                        ((InterfaceC1961i) view).setSuppressDrawForCapture(z8);
                                                    } else {
                                                        view.setVisibility(i8);
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z7 = z5;
                                        bitmap2 = null;
                                        th.getMessage();
                                        z(bitmap2);
                                        if (max > 0) {
                                            z(bitmap3);
                                        }
                                        if (frameLayout != 0) {
                                        }
                                        return view != 0 ? null : null;
                                    }
                                } else {
                                    z6 = z11;
                                    z7 = z5;
                                }
                                canvas.scale(max2 / width, max3 / height);
                                dragLayer.draw(canvas);
                                if (max <= 0) {
                                    if (max > 0 && bitmap3 != null) {
                                        z(bitmap3);
                                    }
                                    if (frameLayout != 0) {
                                        if (z7) {
                                            z10 = false;
                                            ((InterfaceC1961i) frameLayout).setSuppressDrawForCapture(false);
                                        } else {
                                            z10 = false;
                                            frameLayout.setVisibility(i7);
                                        }
                                    } else {
                                        z10 = false;
                                    }
                                    if (view != 0 && view != frameLayout) {
                                        if (z6) {
                                            ((InterfaceC1961i) view).setSuppressDrawForCapture(z10);
                                            return bitmap3;
                                        }
                                        view.setVisibility(i8);
                                    }
                                    return bitmap3;
                                }
                                try {
                                    O5 = Toolkit.INSTANCE.blur(bitmap3, max);
                                } catch (Throwable unused) {
                                    O5 = com.bumptech.glide.d.O(bitmap3, max2, max3, max);
                                }
                                bitmap2 = O5;
                                try {
                                    if (v(bitmap2)) {
                                        bitmap4 = bitmap2;
                                    } else {
                                        bitmap4 = null;
                                    }
                                    return bitmap4;
                                } catch (Throwable th3) {
                                    th = th3;
                                    th.getMessage();
                                    z(bitmap2);
                                    if (max > 0) {
                                    }
                                    if (frameLayout != 0) {
                                    }
                                    if (view != 0) {
                                    }
                                }
                            } else {
                                int visibility = view.getVisibility();
                                view.setVisibility(4);
                                i8 = visibility;
                            }
                        } else {
                            i8 = 0;
                        }
                        z11 = false;
                        bitmap3 = Bitmap.createBitmap(max2, max3, Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmap3);
                        if (v(bitmap)) {
                        }
                        canvas2.scale(max2 / width, max3 / height);
                        dragLayer.draw(canvas2);
                        if (max <= 0) {
                        }
                    } else {
                        i7 = frameLayout.getVisibility();
                        frameLayout.setVisibility(4);
                    }
                } else {
                    i7 = 0;
                }
                Canvas canvas22 = new Canvas(bitmap3);
                if (v(bitmap)) {
                }
                canvas22.scale(max2 / width, max3 / height);
                dragLayer.draw(canvas22);
                if (max <= 0) {
                }
            } catch (Throwable th4) {
                th = th4;
                z6 = z11;
            }
            bitmap3 = Bitmap.createBitmap(max2, max3, Bitmap.Config.ARGB_8888);
        } catch (Throwable th5) {
            th = th5;
            z6 = z11;
            z7 = z5;
            bitmap2 = null;
            bitmap3 = null;
        }
        z5 = false;
        if (view == 0) {
        }
        i8 = 0;
        z11 = false;
    }

    public static Bitmap q(Bitmap bitmap) {
        Bitmap.Config config;
        if (!v(bitmap)) {
            return null;
        }
        try {
            Bitmap.Config config2 = bitmap.getConfig();
            if (config2 != null) {
                if (Build.VERSION.SDK_INT >= 26) {
                    config = Bitmap.Config.HARDWARE;
                    if (config2 == config) {
                    }
                }
                if (config2 == Bitmap.Config.ALPHA_8) {
                }
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), config2);
                new Canvas(createBitmap).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                return createBitmap;
            }
            config2 = Bitmap.Config.ARGB_8888;
            Bitmap createBitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), config2);
            new Canvas(createBitmap2).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            return createBitmap2;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    private void setTargetApp(View view) {
        View view2 = this.f16554u;
        if (view2 != view) {
            ViewTreeObserverOnPreDrawListenerC1635p viewTreeObserverOnPreDrawListenerC1635p = this.f16532H;
            if (view2 != null && this.f16555v) {
                getViewTreeObserver().removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC1635p);
                this.f16555v = false;
            }
            this.f16554u = view;
            this.f16558y = Float.NaN;
            this.f16559z = Float.NaN;
            this.f16525A = Float.NaN;
            this.f16526B = Float.NaN;
            this.f16527C = Float.NaN;
            this.f16528D = Float.NaN;
            this.f16529E = Float.NaN;
            this.f16530F = Float.NaN;
            this.f16531G = -1;
            if (view != null && isAttachedToWindow()) {
                getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC1635p);
                this.f16555v = true;
            }
            invalidate();
        }
    }

    public static boolean u() {
        RenderEffect createBlurEffect;
        boolean z5 = false;
        if (Build.VERSION.SDK_INT < 31) {
            return false;
        }
        if (f16524T == null) {
            try {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                createBlurEffect = RenderEffect.createBlurEffect(1.0f, 1.0f, Shader.TileMode.CLAMP);
                if (createBlurEffect != null) {
                    z5 = true;
                }
            } catch (Throwable unused) {
            }
            f16524T = Boolean.valueOf(z5);
        }
        return f16524T.booleanValue();
    }

    public static boolean v(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            return true;
        }
        return false;
    }

    public static Bitmap x(Bitmap bitmap, Bitmap bitmap2) {
        Bitmap.Config config = Bitmap.Config.RGB_565;
        Bitmap bitmap3 = null;
        if (!v(bitmap)) {
            if (v(bitmap2)) {
                return q(bitmap2);
            }
        } else {
            if (!v(bitmap2)) {
                return q(bitmap);
            }
            int width = bitmap2.getWidth();
            int height = bitmap2.getHeight();
            if (width > 0 && height > 0) {
                if (config == null) {
                    try {
                        config = Bitmap.Config.ARGB_8888;
                    } catch (Throwable th) {
                        th = th;
                        th.getMessage();
                        z(bitmap3);
                        return q(bitmap2);
                    }
                }
                Bitmap createBitmap = Bitmap.createBitmap(width, height, config);
                try {
                    Canvas canvas = new Canvas(createBitmap);
                    canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new RectF(0.0f, 0.0f, width, height), (Paint) null);
                    canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                    return createBitmap;
                } catch (Throwable th2) {
                    th = th2;
                    bitmap3 = createBitmap;
                    th.getMessage();
                    z(bitmap3);
                    return q(bitmap2);
                }
            }
        }
        return null;
    }

    public static int y(float f6) {
        if (f6 <= 0.015f) {
            return 0;
        }
        return Math.min(24, Math.round(m3.n.b(f6) * 24.0f * 0.5f) * 2);
    }

    public static void z(Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    public final void A(boolean z5) {
        BlurScreenLayout blurScreenLayout;
        View view;
        if (z5) {
            s();
        }
        l();
        if (this.f16536L) {
            Launcher launcher = this.f16552s;
            if (launcher != null) {
                blurScreenLayout = launcher.getBlurBackground();
            } else {
                blurScreenLayout = null;
            }
            if (blurScreenLayout != null && blurScreenLayout != this && blurScreenLayout.f16536L && this.f16552s.isOpeningFolder()) {
                DragLayer dragLayer = this.f16552s.getDragLayer();
                if (dragLayer != null && dragLayer.hasOverlayUnderlyingFolder()) {
                    dragLayer.setOverlayFolderBlurProgress(0.0f);
                }
                WeakReference weakReference = this.f16543S;
                if (weakReference != null) {
                    view = (View) weakReference.get();
                } else {
                    view = null;
                }
                if (view != null && u()) {
                    SparseArray sparseArray = w3.E.f24559a;
                    view.setRenderEffect(null);
                }
                this.f16543S = null;
                this.f16538N = 0;
                this.f16539O = 0.0f;
            } else {
                p();
                D();
            }
            this.f16536L = false;
            this.f16537M = 0.0f;
            this.f16540P = false;
        }
        animate().cancel();
        this.f16553t = null;
        this.f16535K = -1.0f;
        setTargetApp(null);
        setBackground(null);
    }

    /* JADX WARN: Type inference failed for: r15v4, types: [com.luutinhit.launcher6.B] */
    public final void B(int i6) {
        boolean z5;
        Window window;
        int i7;
        Handler handler;
        float max;
        BlurScreenLayout blurBackground;
        int i8 = 1;
        Launcher launcher = this.f16552s;
        if (launcher != null) {
            if (launcher.isOpeningFolder() && this.f16552s.showingFloatingMenu) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (k(i6)) {
                if (this.f16552s != null) {
                    s();
                    l();
                    if (getBackground() != null) {
                        setBackground(null);
                    }
                    this.f16536L = true;
                    this.f16540P = z5;
                    animate().cancel();
                    if (this.f16554u != null) {
                        setWillNotDraw(false);
                    }
                    setAlpha(1.0f);
                    float f6 = 0.0f;
                    if (this.f16535K >= 0.0f) {
                        g(this.f16535K);
                        return;
                    }
                    DragLayer dragLayer = this.f16552s.getDragLayer();
                    if (z5 && dragLayer != null && dragLayer.isFolderBackdropCaptureEnabled() && dragLayer.hasOverlayUnderlyingFolder()) {
                        max = Math.max(0.05f, dragLayer.getOverlayFolderBlurProgress());
                    } else {
                        if (z5 && (blurBackground = this.f16552s.getBlurBackground()) != null && blurBackground != this && blurBackground.f16536L) {
                            f6 = blurBackground.getRenderEffectProgress();
                        }
                        max = Math.max(Math.max(0.05f, this.f16537M), f6);
                    }
                    g(max);
                    if (max >= 0.999f) {
                        g(1.0f);
                        return;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.f16542R = ofFloat;
                    ofFloat.setDuration(268L);
                    ofFloat.setInterpolator(new DecelerateInterpolator());
                    ofFloat.addUpdateListener(new C1639q(this, max, 1.0f - max, 0));
                    ofFloat.addListener(new H2.c(i8, this));
                    ofFloat.start();
                }
            } else {
                int i9 = this.f16533I + 1;
                this.f16533I = i9;
                this.f16534J = true;
                DragLayer dragLayer2 = this.f16552s.getDragLayer();
                if (dragLayer2 != null && dragLayer2.getWidth() > 0 && dragLayer2.getHeight() > 0) {
                    if (i9 == this.f16533I) {
                        int width = dragLayer2.getWidth();
                        int height = dragLayer2.getHeight();
                        Bitmap o5 = o(dragLayer2, null);
                        if (v(o5)) {
                            G(i9, i6, new C(o5, 8, width, height), z5);
                            return;
                        }
                        z(o5);
                        if (Build.VERSION.SDK_INT >= 26 && (window = this.f16552s.getWindow()) != null && dragLayer2.isAttachedToWindow()) {
                            int width2 = dragLayer2.getWidth();
                            int height2 = dragLayer2.getHeight();
                            if (width2 > 0 && height2 > 0) {
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                    int[] iArr = new int[2];
                                    dragLayer2.getLocationInWindow(iArr);
                                    int i10 = iArr[0];
                                    int i11 = iArr[1];
                                    Rect rect = new Rect(i10, i11, i10 + width2, i11 + height2);
                                    try {
                                        handler = this.f16547n;
                                        i7 = i6;
                                    } catch (Throwable th) {
                                        th = th;
                                        i7 = i6;
                                    }
                                    try {
                                        final C1654u c1654u = new C1654u(this, i9, createBitmap, i7, z5, width2, height2, dragLayer2);
                                        try {
                                            PixelCopy.request(window, rect, createBitmap, (PixelCopy.OnPixelCopyFinishedListener) new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.luutinhit.launcher6.B
                                                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                                                public final void onPixelCopyFinished(int i12) {
                                                    boolean z6;
                                                    C1654u c1654u2 = C1654u.this;
                                                    if (i12 == 0) {
                                                        z6 = true;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    c1654u2.a(z6);
                                                }
                                            }, handler);
                                            return;
                                        } catch (Throwable th2) {
                                            th2.getMessage();
                                            c1654u.a(false);
                                            return;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        z(createBitmap);
                                        th.getMessage();
                                        n(dragLayer2, i9, i7, z5);
                                        return;
                                    }
                                } catch (Throwable th4) {
                                    th4.getMessage();
                                    n(dragLayer2, i9, i6, z5);
                                    return;
                                }
                            }
                            n(dragLayer2, i9, i6, z5);
                            return;
                        }
                        n(dragLayer2, i9, i6, z5);
                    }
                } else {
                    this.f16534J = false;
                }
            }
        }
    }

    public final Bitmap C() {
        Launcher launcher = this.f16552s;
        if (launcher == null) {
            return null;
        }
        Bitmap blurGlassWallpaper = launcher.getBlurGlassWallpaper();
        if (v(blurGlassWallpaper)) {
            return blurGlassWallpaper;
        }
        if (this.f16552s.getBlurWallpaperProvider() == null) {
            return null;
        }
        return this.f16552s.getBlurWallpaperProvider().g;
    }

    public final void D() {
        boolean z5;
        float f6;
        Launcher launcher = this.f16552s;
        if (launcher == null) {
            return;
        }
        if (!launcher.isOpeningLeftPage() && !launcher.isOpeningAppsLibrary()) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        launcher.showBlurWallpaperBackground(f6);
    }

    public final void E(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.f16547n.post(runnable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean F(FolderIcon folderIcon, Bitmap bitmap, A0 a02) {
        float f6;
        Launcher launcher = this.f16552s;
        if (launcher != null) {
            DragLayer dragLayer = launcher.getDragLayer();
            boolean z5 = true;
            if (k(2)) {
                E(new RunnableC1666x(this, 0));
                if (a02 != null && w3.P.f() && dragLayer != null && dragLayer.getWidth() > 0 && dragLayer.getHeight() > 0) {
                    int width = dragLayer.getWidth();
                    int height = dragLayer.getHeight();
                    Bitmap o5 = o(dragLayer, folderIcon);
                    if (v(o5)) {
                        Bitmap j6 = j(this.f16533I, new C(o5, 8, width, height), bitmap);
                        z(o5);
                        if (v(j6)) {
                            a02.a(j6, width, height);
                            return true;
                        }
                        z(j6);
                        return false;
                    }
                    z(o5);
                }
            } else {
                if (dragLayer != null && dragLayer.getWidth() > 0 && dragLayer.getHeight() > 0) {
                    if (getBackground() != null) {
                        f6 = m3.n.b(getAlpha());
                    } else {
                        f6 = 0.0f;
                    }
                    this.f16535K = f6;
                    animate().cancel();
                    setAlpha(f6);
                    setTargetApp(null);
                    int i6 = this.f16533I + 1;
                    this.f16533I = i6;
                    this.f16534J = true;
                    int width2 = dragLayer.getWidth();
                    int height2 = dragLayer.getHeight();
                    Bitmap o6 = o(dragLayer, folderIcon);
                    if (!v(o6)) {
                        z(o6);
                        this.f16534J = false;
                        this.f16535K = -1.0f;
                        E(new RunnableC1666x(this, 2));
                        return false;
                    }
                    C c6 = new C(o6, 8, width2, height2);
                    if (a02 != null && w3.P.f()) {
                        Bitmap j7 = j(i6, c6, bitmap);
                        if (v(j7)) {
                            a02.a(j7, width2, height2);
                            if (!this.f16546m.post(new RunnableC1658v(this, i6, c6, 1))) {
                                z(o6);
                                this.f16534J = false;
                            }
                            return z5;
                        }
                        z(j7);
                    }
                    z5 = false;
                    if (!this.f16546m.post(new RunnableC1658v(this, i6, c6, 1))) {
                    }
                    return z5;
                }
                this.f16535K = -1.0f;
                E(new RunnableC1666x(this, 2));
                return false;
            }
        }
        return false;
    }

    public final void G(int i6, int i7, C c6, boolean z5) {
        if (i6 != this.f16533I) {
            z(c6.f16614a);
        } else if (!this.f16546m.post(new RunnableC1650t(this, i6, c6, i7, z5))) {
            z(c6.f16614a);
            this.f16534J = false;
        }
    }

    public final void H() {
        Launcher launcher;
        DragLayer dragLayer;
        if (this.f16536L && u() && (launcher = this.f16552s) != null && (dragLayer = launcher.getDragLayer()) != null && dragLayer.isFolderBackdropCaptureEnabled()) {
            this.f16538N = -1;
            this.f16539O = -1.0f;
            g(this.f16537M);
        }
    }

    public final void d(Bitmap bitmap, int i6) {
        float f6;
        if (!v(bitmap)) {
            z(bitmap);
            if (i6 == this.f16533I) {
                this.f16534J = false;
                return;
            }
            return;
        }
        if (i6 == this.f16533I && this.f16552s != null) {
            this.f16534J = false;
            this.f16553t = new BitmapDrawable(getResources(), bitmap);
            if (!this.f16552s.isOpeningFloatingMenu() && !this.f16552s.isOpeningFolder()) {
                f6 = getAlpha();
            } else {
                f6 = 0.0f;
            }
            animate().cancel();
            setAlpha(f6);
            setBackground(this.f16553t);
            if (this.f16535K >= 0.0f) {
                setAlpha(this.f16535K);
                return;
            }
            long round = Math.round((1.0f - m3.n.b(f6)) * 268.0f);
            if (round > 0) {
                animate().alpha(1.0f).setDuration(round).setInterpolator(new DecelerateInterpolator()).start();
                return;
            } else {
                setAlpha(1.0f);
                return;
            }
        }
        z(bitmap);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        Launcher launcher;
        DragLayer dragLayer;
        super.dispatchDraw(canvas);
        if (this.f16549p && this.f16550q > 0) {
            canvas2 = canvas;
            canvas2.drawRect(Math.max(0, getWidth() - this.f16550q), 0.0f, getWidth(), getHeight(), this.f16545l);
        } else {
            canvas2 = canvas;
        }
        View view = this.f16554u;
        if (view != null && view.isAttachedToWindow() && (launcher = this.f16552s) != null && this.f16554u != null && launcher != null && (dragLayer = launcher.getDragLayer()) != null) {
            Object parent = this.f16554u.getParent();
            if (parent instanceof View) {
                int[] iArr = this.f16556w;
                dragLayer.getLocationInDragLayer((View) parent, iArr);
                int[] iArr2 = this.f16557x;
                dragLayer.getLocationInDragLayer(this, iArr2);
                float left = ((this.f16554u.getLeft() + iArr[0]) - this.f16554u.getScrollX()) - iArr2[0];
                float top = ((this.f16554u.getTop() + iArr[1]) - this.f16554u.getScrollY()) - iArr2[1];
                int save = canvas2.save();
                canvas2.translate(left, top);
                canvas2.concat(this.f16554u.getMatrix());
                View view2 = this.f16554u;
                if (view2 instanceof BubbleTextView) {
                    BubbleTextView bubbleTextView = (BubbleTextView) view2;
                    bubbleTextView.setSuppressNameDraw(true);
                    try {
                        bubbleTextView.draw(canvas2);
                    } finally {
                        bubbleTextView.setSuppressNameDraw(false);
                    }
                } else {
                    view2.draw(canvas2);
                }
                canvas2.restoreToCount(save);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.f16544k) {
            return;
        }
        super.draw(canvas);
    }

    public final void e(float f6) {
        l();
        animate().cancel();
        if (this.f16536L) {
            g(f6);
        } else {
            if (getBackground() == null && !this.f16534J) {
                return;
            }
            setAlpha(f6);
        }
    }

    public final void f(float f6) {
        this.f16535K = f6;
        if (k(2)) {
            l();
            animate().cancel();
            if (getBackground() != null) {
                setBackground(null);
            }
            setAlpha(1.0f);
            this.f16536L = true;
            this.f16540P = false;
            g(f6);
            return;
        }
        animate().cancel();
        setAlpha(f6);
        if (f6 > 0.001f && getVisibility() != 0) {
            setVisibility(0);
        }
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        ActivityManager activityManager;
        boolean z5;
        Rect rect2;
        boolean z6 = f3.f18255h;
        if (z6) {
            activityManager = (ActivityManager) getContext().getSystemService("activity");
        } else {
            activityManager = null;
        }
        if (rect.right > 0 && (!z6 || (activityManager != null && activityManager.isLowRamDevice()))) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f16549p = z5;
        this.f16550q = rect.right;
        if (z5) {
            rect2 = new Rect(0, rect.top, 0, rect.bottom);
        } else {
            rect2 = new Rect(rect);
        }
        setInsets(rect2);
        View view = this.f16551r;
        if (view != null && this.f16549p) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int i6 = marginLayoutParams.leftMargin;
                int i7 = rect.left;
                if (i6 != i7 || marginLayoutParams.rightMargin != rect.right) {
                    marginLayoutParams.leftMargin = i7;
                    marginLayoutParams.rightMargin = rect.right;
                    this.f16551r.setLayoutParams(marginLayoutParams);
                }
            }
        }
        return true;
    }

    public final void g(float f6) {
        boolean z5;
        boolean z6;
        Bitmap bitmap;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        BlurWallpaperBackground blurWallpaperBackground;
        Folder folder;
        View view;
        View view2;
        float f7;
        RenderEffect e;
        View view3;
        boolean z11;
        if (u() && this.f16552s != null) {
            float b2 = m3.n.b(f6);
            this.f16537M = b2;
            DragLayer dragLayer = this.f16552s.getDragLayer();
            boolean z12 = true;
            if (this.f16540P && dragLayer != null && dragLayer.isFolderBackdropCaptureEnabled() && dragLayer.hasOverlayUnderlyingFolder()) {
                WeakReference weakReference = this.f16543S;
                if (weakReference != null) {
                    view3 = (View) weakReference.get();
                } else {
                    view3 = null;
                }
                if (view3 != null) {
                    SparseArray sparseArray = w3.E.f24559a;
                    view3.setRenderEffect(null);
                    this.f16543S = null;
                }
                if (b2 <= 0.012f) {
                    this.f16538N = 0;
                    this.f16539O = 0.0f;
                    dragLayer.setOverlayFolderBlurProgress(0.0f);
                    return;
                }
                int y5 = y(b2);
                if (y5 != this.f16538N) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (b2 < 0.999f || this.f16539O >= 0.999f) {
                    z12 = false;
                }
                if (Math.abs(b2 - this.f16539O) >= 0.003f || z11 || z12) {
                    this.f16538N = y5;
                    this.f16539O = b2;
                    dragLayer.setOverlayFolderBlurProgress(b2);
                    return;
                }
                return;
            }
            if (b2 <= 0.012f) {
                if (this.f16538N != 0 || this.f16539O > 0.0f || this.f16541Q) {
                    p();
                    D();
                    return;
                }
                return;
            }
            int y6 = y(b2);
            if (!this.f16552s.isOpeningLeftPage() && !this.f16552s.isOpeningAppsLibrary()) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (dragLayer != null && dragLayer.isFolderBackdropCaptureEnabled() && (!this.f16540P || dragLayer.isBackdropTargetFloatingMenu())) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (this.f16552s.getBlurWallpaperProvider() != null) {
                bitmap = this.f16552s.getBlurWallpaperProvider().g;
            } else {
                bitmap = null;
            }
            if (z6 && !z5 && bitmap != null && !bitmap.isRecycled()) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (y6 != this.f16538N) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (b2 >= 0.999f && this.f16539O < 0.999f) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (Math.abs(b2 - this.f16539O) >= 0.003f) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z7) {
                Launcher launcher = this.f16552s;
                if (z5) {
                    f7 = 1.0f;
                } else {
                    f7 = b2;
                }
                launcher.showBlurWallpaperBackground(f7);
                BlurWallpaperBackground blurWallpaperBackground2 = this.f16552s.mBlurWallpaperBackground;
                if (blurWallpaperBackground2 != null) {
                    if (z5) {
                        if (z8) {
                            if (y6 > 0) {
                                w3.E.a(y6, blurWallpaperBackground2);
                                this.f16541Q = true;
                            } else {
                                SparseArray sparseArray2 = w3.E.f24559a;
                                blurWallpaperBackground2.setRenderEffect(null);
                                this.f16541Q = false;
                            }
                        }
                    } else if (!this.f16541Q) {
                        if (Launcher.isUseLiquidGlass) {
                            BlurWallpaperBackground blurWallpaperBackground3 = this.f16552s.mBlurWallpaperBackground;
                            SparseArray sparseArray3 = w3.E.f24559a;
                            if (blurWallpaperBackground3 != null && (e = w3.E.e(w3.E.f24561c, 24, 1.0f, Shader.TileMode.CLAMP)) != null) {
                                blurWallpaperBackground3.setRenderEffect(e);
                            }
                        }
                        this.f16541Q = true;
                    }
                }
            } else {
                if (this.f16541Q && (blurWallpaperBackground = this.f16552s.mBlurWallpaperBackground) != null) {
                    SparseArray sparseArray4 = w3.E.f24559a;
                    blurWallpaperBackground.setRenderEffect(null);
                    this.f16541Q = false;
                }
                this.f16552s.showBlurWallpaperBackground(0.0f);
            }
            if (z6) {
                if (z8) {
                    w3.E.c(this.f16552s.getWorkspace());
                    w3.E.c(this.f16552s.getHotseat());
                    w3.E.c(this.f16552s.findViewById(R.id.page_indicator));
                    WeakReference weakReference2 = this.f16543S;
                    if (weakReference2 != null) {
                        view2 = (View) weakReference2.get();
                    } else {
                        view2 = null;
                    }
                    if (view2 != null) {
                        view2.setRenderEffect(null);
                        this.f16543S = null;
                    }
                }
                if (z10 || z8 || z9) {
                    this.f16538N = y6;
                    this.f16539O = b2;
                    dragLayer.setFolderScreenBlurProgress(b2);
                    return;
                }
                return;
            }
            if (z8 || z9) {
                this.f16538N = y6;
                if (z8) {
                    Workspace workspace = this.f16552s.getWorkspace();
                    Hotseat hotseat = this.f16552s.getHotseat();
                    View findViewById = this.f16552s.findViewById(R.id.page_indicator);
                    if (this.f16540P && workspace != null) {
                        folder = workspace.getOpenFolder();
                    } else {
                        folder = null;
                    }
                    if (folder != null) {
                        this.f16543S = new WeakReference(folder);
                    } else {
                        WeakReference weakReference3 = this.f16543S;
                        if (weakReference3 != null) {
                            view = (View) weakReference3.get();
                        } else {
                            view = null;
                        }
                        if (view != null) {
                            SparseArray sparseArray5 = w3.E.f24559a;
                            view.setRenderEffect(null);
                            this.f16543S = null;
                        }
                    }
                    if (y6 == 0) {
                        w3.E.c(workspace);
                        w3.E.c(hotseat);
                        w3.E.c(findViewById);
                        if (folder != null) {
                            folder.setRenderEffect(null);
                            return;
                        }
                        return;
                    }
                    w3.E.a(y6, workspace);
                    w3.E.b(y6, hotseat);
                    w3.E.b(y6, findViewById);
                    if (folder != null) {
                        w3.E.b(y6, folder);
                    }
                }
            }
        }
    }

    public float getRenderEffectProgress() {
        return this.f16537M;
    }

    public final void h(float f6) {
        if (k(0)) {
            this.f16535K = f6;
            l();
            if (f6 <= 0.001f) {
                A(true);
                return;
            }
            if (getBackground() != null) {
                setBackground(null);
            }
            setAlpha(1.0f);
            this.f16536L = true;
            this.f16540P = false;
            g(f6);
            return;
        }
        this.f16535K = f6;
        animate().cancel();
        if (f6 == 0.0f) {
            A(true);
            return;
        }
        setAlpha(f6);
        if (getBackground() == null && !this.f16534J && this.f16552s != null) {
            setTargetApp(null);
            B(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ef A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap i(int i6, int i7, C c6, boolean z5) {
        Bitmap bitmap;
        float f6;
        Bitmap bitmap2;
        ArrayList arrayList = new ArrayList(5);
        I(arrayList, c6.f16614a);
        int i8 = 0;
        try {
        } catch (Throwable th) {
            th = th;
            bitmap = null;
            try {
                th.getMessage();
                if (!v(bitmap)) {
                }
            } finally {
                int size = arrayList.size();
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    Bitmap bitmap3 = (Bitmap) obj;
                    if (bitmap3 != bitmap) {
                        z(bitmap3);
                    }
                }
            }
        }
        if (i6 != this.f16533I) {
            int size2 = arrayList.size();
            while (i8 < size2) {
                Object obj2 = arrayList.get(i8);
                i8++;
                Bitmap bitmap4 = (Bitmap) obj2;
                if (bitmap4 != null) {
                    z(bitmap4);
                }
            }
        } else {
            Bitmap bitmap5 = c6.f16614a;
            if (c6.f16615b >= 4) {
                int max = Math.max(2, bitmap5.getWidth() / 2);
                int max2 = Math.max(2, bitmap5.getHeight() / 2);
                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap5, max, max2, true);
                I(arrayList, createScaledBitmap);
                try {
                    bitmap = Toolkit.INSTANCE.blur(createScaledBitmap, 7);
                } catch (Throwable unused) {
                    bitmap = com.bumptech.glide.d.O(createScaledBitmap, max, max2, 7.0f);
                }
            } else {
                if (i7 == 0) {
                    f6 = 0.05f;
                } else {
                    f6 = this.f16548o;
                }
                bitmap = f3.b(bitmap5, f6);
            }
            if (!v(bitmap)) {
                bitmap = null;
            } else {
                I(arrayList, bitmap);
            }
            if (i6 != this.f16533I) {
                int size3 = arrayList.size();
                while (i8 < size3) {
                    Object obj3 = arrayList.get(i8);
                    i8++;
                    Bitmap bitmap6 = (Bitmap) obj3;
                    if (bitmap6 != null) {
                        z(bitmap6);
                    }
                }
            } else {
                if (i7 != 1 && !z5) {
                    try {
                    } catch (Throwable th2) {
                        th2.getMessage();
                    }
                    try {
                        if (this.f16552s.getBlurWallpaperProvider() != null) {
                            bitmap2 = this.f16552s.getBlurWallpaperProvider().g;
                            if (!v(bitmap2) && (bitmap2 = w()) != null) {
                                I(arrayList, bitmap2);
                            }
                            if (bitmap2 == null && bitmap != null) {
                                Bitmap.Config config = Bitmap.Config.RGB_565;
                                bitmap = x(bitmap2, bitmap);
                                I(arrayList, bitmap);
                            } else if (bitmap == null) {
                                if (bitmap2 != null) {
                                    bitmap = q(bitmap2);
                                    I(arrayList, bitmap);
                                } else {
                                    bitmap = null;
                                }
                            }
                        }
                        if (bitmap2 == null) {
                        }
                        if (bitmap == null) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th.getMessage();
                        if (!v(bitmap)) {
                        }
                    }
                    bitmap2 = null;
                    if (!v(bitmap2)) {
                        I(arrayList, bitmap2);
                    }
                }
                int size4 = arrayList.size();
                while (i8 < size4) {
                    Object obj4 = arrayList.get(i8);
                    i8++;
                    Bitmap bitmap7 = (Bitmap) obj4;
                    if (bitmap7 != bitmap) {
                        z(bitmap7);
                    }
                }
                if (!v(bitmap)) {
                    return null;
                }
                return bitmap;
            }
        }
        return null;
    }

    public final Bitmap j(int i6, C c6, Bitmap bitmap) {
        Bitmap bitmap2;
        Bitmap bitmap3;
        Bitmap O5;
        Bitmap bitmap4 = null;
        if (i6 == this.f16533I && v(c6.f16614a)) {
            Bitmap bitmap5 = c6.f16614a;
            int width = bitmap5.getWidth();
            int height = bitmap5.getHeight();
            try {
                bitmap3 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                try {
                    Canvas canvas = new Canvas(bitmap3);
                    if (v(bitmap)) {
                        canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new RectF(0.0f, 0.0f, width, height), (Paint) null);
                    }
                    canvas.drawBitmap(bitmap5, 0.0f, 0.0f, (Paint) null);
                    if (i6 != this.f16533I) {
                        if (bitmap3 != null) {
                            z(bitmap3);
                            return null;
                        }
                    } else {
                        try {
                            O5 = Toolkit.INSTANCE.blur(bitmap3, 3);
                        } catch (Throwable unused) {
                            O5 = com.bumptech.glide.d.O(bitmap3, width, height, 3.0f);
                        }
                        try {
                            if (v(O5)) {
                                bitmap4 = O5;
                            }
                            if (bitmap3 != O5) {
                                z(bitmap3);
                            }
                            return bitmap4;
                        } catch (Throwable th) {
                            bitmap2 = O5;
                            th = th;
                            try {
                                th.getMessage();
                                z(bitmap2);
                                return null;
                            } finally {
                                if (bitmap3 != bitmap2) {
                                    z(bitmap3);
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bitmap2 = null;
                }
            } catch (Throwable th3) {
                th = th3;
                bitmap2 = null;
                bitmap3 = null;
            }
        }
        return null;
    }

    public final boolean k(int i6) {
        Launcher launcher;
        DragLayer dragLayer;
        if (u() && (launcher = this.f16552s) != null && i6 != 1 && (dragLayer = launcher.getDragLayer()) != null && dragLayer.isHardwareAccelerated()) {
            return true;
        }
        return false;
    }

    public final void l() {
        ValueAnimator valueAnimator = this.f16542R;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f16542R = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(DragLayer dragLayer, int i6, int i7, boolean z5) {
        Bitmap bitmap;
        if (i6 != this.f16533I) {
            return;
        }
        View view = null;
        try {
        } catch (Throwable th) {
            th.getMessage();
        }
        if (this.f16552s.getDragController() != null) {
            this.f16552s.getDragController().getClass();
            bitmap = C1563d0.i(dragLayer);
            if (!v(bitmap)) {
                G(i6, i7, new C(bitmap, 1, dragLayer.getWidth(), dragLayer.getHeight()), z5);
                return;
            }
            z(bitmap);
            if (this.f16552s.getWindow() != null) {
                view = this.f16552s.getWindow().getDecorView();
            }
            if (view != null && view.getWidth() > 0 && view.getHeight() > 0) {
                try {
                    view.setDrawingCacheEnabled(true);
                    view.buildDrawingCache();
                    Bitmap drawingCache = view.getDrawingCache();
                    if (v(drawingCache)) {
                        G(i6, i7, new C(Bitmap.createBitmap(drawingCache), 1, view.getWidth(), view.getHeight()), z5);
                        return;
                    }
                } catch (Throwable th2) {
                    try {
                        th2.getMessage();
                    } finally {
                        view.setDrawingCacheEnabled(false);
                        view.destroyDrawingCache();
                    }
                }
            }
            this.f16534J = false;
            return;
        }
        bitmap = null;
        if (!v(bitmap)) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0081 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008e A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap o(DragLayer dragLayer, View view) {
        int i6;
        boolean z5;
        int i7;
        Bitmap bitmap;
        int width = dragLayer.getWidth();
        int height = dragLayer.getHeight();
        if (width > 0 && height > 0) {
            boolean z6 = true;
            int max = Math.max(2, width / Math.max(1, 8));
            int max2 = Math.max(2, height / Math.max(1, 8));
            boolean z7 = this.f16544k;
            this.f16544k = true;
            View view2 = this.f16554u;
            try {
                try {
                    if (view2 != 0) {
                        if (view2 instanceof InterfaceC1961i) {
                            ((InterfaceC1961i) view2).setSuppressDrawForCapture(true);
                            i6 = 0;
                            z5 = true;
                            if (view == 0) {
                                if (view instanceof InterfaceC1961i) {
                                    ((InterfaceC1961i) view).setSuppressDrawForCapture(true);
                                } else {
                                    int visibility = view.getVisibility();
                                    view.setVisibility(4);
                                    i7 = visibility;
                                    z6 = false;
                                    bitmap = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                                    Canvas canvas = new Canvas(bitmap);
                                    canvas.scale(max / width, max2 / height);
                                    dragLayer.draw(canvas);
                                    if (view != 0) {
                                        if (z6) {
                                            return bitmap;
                                        }
                                    }
                                    return bitmap;
                                }
                            } else {
                                z6 = false;
                            }
                            i7 = 0;
                            bitmap = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                            Canvas canvas2 = new Canvas(bitmap);
                            canvas2.scale(max / width, max2 / height);
                            dragLayer.draw(canvas2);
                            return bitmap;
                        }
                        i6 = view2.getVisibility();
                        this.f16554u.setVisibility(4);
                    } else {
                        i6 = 0;
                    }
                    Canvas canvas22 = new Canvas(bitmap);
                    canvas22.scale(max / width, max2 / height);
                    dragLayer.draw(canvas22);
                    return bitmap;
                } catch (Throwable th) {
                    th = th;
                    try {
                        th.getMessage();
                        z(bitmap);
                        this.f16544k = z7;
                        View view3 = this.f16554u;
                        if (view3 != 0) {
                            if (z5) {
                                ((InterfaceC1961i) view3).setSuppressDrawForCapture(false);
                            } else {
                                view3.setVisibility(i6);
                            }
                        }
                        if (view != 0) {
                            if (z6) {
                                ((InterfaceC1961i) view).setSuppressDrawForCapture(false);
                            } else {
                                view.setVisibility(i7);
                            }
                        }
                        return null;
                    } finally {
                        this.f16544k = z7;
                        View view4 = this.f16554u;
                        if (view4 != 0) {
                            if (z5) {
                                ((InterfaceC1961i) view4).setSuppressDrawForCapture(false);
                            } else {
                                view4.setVisibility(i6);
                            }
                        }
                        if (view != 0) {
                            if (z6) {
                                ((InterfaceC1961i) view).setSuppressDrawForCapture(false);
                            } else {
                                view.setVisibility(i7);
                            }
                        }
                    }
                }
                bitmap = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
            } catch (Throwable th2) {
                th = th2;
                bitmap = null;
            }
            z5 = false;
            if (view == 0) {
            }
            i7 = 0;
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f16554u != null && !this.f16555v) {
            getViewTreeObserver().addOnPreDrawListener(this.f16532H);
            this.f16555v = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f16555v) {
            getViewTreeObserver().removeOnPreDrawListener(this.f16532H);
            this.f16555v = false;
        }
        ValueAnimator valueAnimator = this.f16542R;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f16542R = null;
        }
        if (this.f16536L) {
            A(false);
        }
        this.f16558y = Float.NaN;
        this.f16559z = Float.NaN;
        this.f16525A = Float.NaN;
        this.f16526B = Float.NaN;
        this.f16527C = Float.NaN;
        this.f16528D = Float.NaN;
        this.f16529E = Float.NaN;
        this.f16530F = Float.NaN;
        this.f16531G = -1;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() > 0) {
            this.f16551r = getChildAt(0);
        }
    }

    public final void p() {
        Launcher launcher;
        View view;
        this.f16538N = 0;
        this.f16539O = 0.0f;
        this.f16541Q = false;
        if (u() && (launcher = this.f16552s) != null) {
            DragLayer dragLayer = launcher.getDragLayer();
            if (dragLayer != null) {
                dragLayer.setFolderScreenBlurProgress(0.0f);
            }
            w3.E.c(launcher.mBlurWallpaperBackground);
            w3.E.c(launcher.getWorkspace());
            w3.E.c(launcher.getHotseat());
            w3.E.c(launcher.findViewById(R.id.page_indicator));
            WeakReference weakReference = this.f16543S;
            if (weakReference != null) {
                view = (View) weakReference.get();
            } else {
                view = null;
            }
            if (view != null) {
                view.setRenderEffect(null);
            }
            this.f16543S = null;
        }
    }

    public final void r(int i6, boolean z5) {
        E(new RunnableC1670y(this, i6, z5, 0));
    }

    public final void s() {
        this.f16533I++;
        this.f16534J = false;
        this.f16546m.removeCallbacksAndMessages(null);
    }

    public void setFloatingCloseProgress(float f6) {
        float b2 = m3.n.b(f6);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            e(b2);
        } else {
            this.f16547n.post(new RunnableC1662w(this, b2, 0));
        }
    }

    public void setFolderBlurProgress(float f6) {
        float b2 = m3.n.b(f6);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            f(b2);
        } else {
            this.f16547n.post(new RunnableC1662w(this, b2, 2));
        }
    }

    @Override // m3.InterfaceC1961i
    public void setSuppressDrawForCapture(boolean z5) {
        this.f16544k = z5;
    }

    public final boolean t() {
        if (!this.f16536L && !this.f16534J && getBackground() == null) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0041 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap w() {
        FileInputStream fileInputStream;
        Bitmap bitmap;
        Launcher launcher = this.f16552s;
        try {
            fileInputStream = new FileInputStream(new File(launcher.getDir("image", 0), "blur"));
            try {
                bitmap = BitmapFactory.decodeStream(fileInputStream);
                try {
                    fileInputStream.close();
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                th = th;
                try {
                    th.getMessage();
                    if (launcher != null) {
                        launcher.getBlurWallpaperProvider().y();
                    }
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    bitmap = null;
                    if (!v(bitmap)) {
                    }
                } catch (Throwable th2) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable unused3) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
        if (!v(bitmap)) {
            return bitmap;
        }
        z(bitmap);
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            return BitmapFactory.decodeResource(getResources(), R.drawable.blur_default, options);
        } catch (Throwable th4) {
            th4.getMessage();
            return null;
        }
    }
}
