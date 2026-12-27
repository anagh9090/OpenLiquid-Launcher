package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.FastBitmapDrawable;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.core.LiquidGlassView;
import java.util.Objects;
import w3.AbstractC2180b;

/* renamed from: com.luutinhit.launcher6.leftpage.widgets.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1603f extends LiquidGlassView {

    /* renamed from: P0, reason: collision with root package name */
    public final ImageView f18856P0;

    /* renamed from: Q0, reason: collision with root package name */
    public final Rect f18857Q0;

    /* renamed from: R0, reason: collision with root package name */
    public boolean f18858R0;

    /* renamed from: S0, reason: collision with root package name */
    public int f18859S0;

    /* renamed from: T0, reason: collision with root package name */
    public int f18860T0;
    public final Rect U0;

    public C1603f(Context context) {
        super(context, null);
        this.f18857Q0 = new Rect();
        this.f18858R0 = false;
        this.f18859S0 = -1;
        this.f18860T0 = 0;
        this.U0 = new Rect();
        ImageView imageView = new ImageView(context);
        this.f18856P0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        addView(imageView, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int i6 = w3.P.f24692b.f24690q;
        if (i6 > 0 && i6 <= 8 && this.f18856P0.getDrawable() != null && getWidth() > 0 && getHeight() > 0) {
            this.U0.set(0, 0, getWidth(), getHeight());
            int identityHashCode = System.identityHashCode(this.f18856P0.getDrawable()) ^ System.identityHashCode(this);
            Rect rect = this.U0;
            int i7 = w3.G.f24578a;
            int i8 = w3.P.f24692b.f24690q;
            if (i8 > 0) {
                w3.G.e(canvas, rect, i8, 255, identityHashCode);
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView
    public final boolean getDefaultGlassEnabled() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0133, code lost:
    
        if (r10 != null) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0102, code lost:
    
        if (r10.isRecycled() == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0122, code lost:
    
        if (r10 != null) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i0(Bitmap bitmap, boolean z5, boolean z6) {
        Bitmap bitmap2;
        Drawable drawable;
        Launcher l2;
        Bitmap v5;
        ColorMatrixColorFilter colorMatrixColorFilter;
        int i6;
        if (bitmap != null && !bitmap.isRecycled()) {
            int u4 = w3.M.u();
            ColorMatrixColorFilter colorMatrixColorFilter2 = null;
            boolean z7 = true;
            boolean z8 = false;
            if (z5) {
                SparseArray sparseArray = BubbleTextView.f16569x1;
                if (AbstractC2180b.q() && w3.M.K() && AbstractC2180b.p(bitmap) && (l2 = w3.j0.l(getContext())) != null && l2.getLiquidGlassBackdropManager() != null) {
                    if (u4 == 2) {
                        v5 = w3.M.A(bitmap);
                        colorMatrixColorFilter = w3.M.D(bitmap);
                        i6 = w3.M.G(w3.M.f24667u);
                    } else {
                        v5 = w3.M.v(bitmap, z6);
                        colorMatrixColorFilter = null;
                        i6 = 0;
                    }
                    if (v5 != null && !v5.isRecycled()) {
                        setIgnoreGlobalToggle(true);
                        setFollowGlobalGlassStyleWhenIgnored(true);
                        int i7 = com.luutinhit.launcher6.ioslauncher.j.e;
                        if (!this.f18858R0 || this.f18859S0 != i7) {
                            BubbleTextView.n0(this);
                            this.f18858R0 = true;
                            this.f18859S0 = i7;
                        }
                        if (getBackdropManager() == null) {
                            setBackdropManager(l2.getLiquidGlassBackdropManager());
                        }
                        if (this.f18860T0 != i6) {
                            z8 = true;
                        }
                        this.f18860T0 = i6;
                        setGlassEnabled(true);
                        ImageView imageView = this.f18856P0;
                        Drawable drawable2 = imageView.getDrawable();
                        if (!(drawable2 instanceof BitmapDrawable) || ((BitmapDrawable) drawable2).getBitmap() != v5) {
                            imageView.setImageBitmap(v5);
                        }
                        if (!Objects.equals(imageView.getColorFilter(), colorMatrixColorFilter)) {
                            imageView.setColorFilter(colorMatrixColorFilter);
                        }
                        if (z8) {
                            invalidate();
                        }
                        if (isAttachedToWindow()) {
                            b0();
                            return;
                        }
                        return;
                    }
                }
            }
            if (this.f18860T0 != 0) {
                this.f18860T0 = 0;
                invalidate();
            }
            setGlassEnabled(false);
            setFollowGlobalGlassStyleWhenIgnored(false);
            setIgnoreGlobalToggle(false);
            ImageView imageView2 = this.f18856P0;
            if (imageView2 != null) {
                if (bitmap.isRecycled()) {
                    if (imageView2.getDrawable() != null) {
                        imageView2.setImageDrawable(null);
                    }
                    if (imageView2.getColorFilter() != null) {
                        imageView2.setColorFilter((ColorFilter) null);
                        return;
                    }
                    return;
                }
                int u5 = w3.M.u();
                if (u5 == 0) {
                    Bitmap r5 = w3.M.r(bitmap);
                    if (r5 != null) {
                        bitmap = r5;
                    }
                    if (Launcher.isUseLiquidGlass) {
                        bitmap2 = FastBitmapDrawable.e(bitmap);
                        if (bitmap2 != null) {
                        }
                    }
                    drawable = imageView2.getDrawable();
                    if ((drawable instanceof BitmapDrawable) || ((BitmapDrawable) drawable).getBitmap() != bitmap) {
                        imageView2.setImageBitmap(bitmap);
                    }
                    if (Objects.equals(imageView2.getColorFilter(), colorMatrixColorFilter2)) {
                        imageView2.setColorFilter(colorMatrixColorFilter2);
                        return;
                    }
                    return;
                }
                if (u5 == 3 && AbstractC2180b.q()) {
                    Context context = imageView2.getContext();
                    if (!(context instanceof Launcher) || !((Launcher) context).isDarkMode) {
                        z7 = false;
                    }
                    bitmap2 = w3.M.w(bitmap, z7);
                } else {
                    if (u5 == 2 && AbstractC2180b.q()) {
                        bitmap2 = w3.M.F(bitmap, w3.M.f24667u);
                    } else {
                        if (u5 != 1 || !Launcher.isUseLiquidGlass || (bitmap2 = FastBitmapDrawable.e(bitmap)) == null || bitmap2.isRecycled()) {
                            bitmap2 = bitmap;
                        }
                        colorMatrixColorFilter2 = w3.M.p(bitmap);
                    }
                    bitmap = bitmap2;
                    drawable = imageView2.getDrawable();
                    if (drawable instanceof BitmapDrawable) {
                    }
                    imageView2.setImageBitmap(bitmap);
                    if (Objects.equals(imageView2.getColorFilter(), colorMatrixColorFilter2)) {
                    }
                }
            }
        } else {
            j0();
        }
    }

    public final void j0() {
        this.f18860T0 = 0;
        setGlassEnabled(false);
        setFollowGlobalGlassStyleWhenIgnored(false);
        setIgnoreGlobalToggle(false);
        ImageView imageView = this.f18856P0;
        if (imageView.getDrawable() != null) {
            imageView.setImageDrawable(null);
        }
        if (imageView.getColorFilter() != null) {
            imageView.setColorFilter((ColorFilter) null);
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f18860T0 != 0 && B()) {
            Rect rect = this.f18857Q0;
            if (rect.width() > 0) {
                w3.M.k(canvas, rect, this.f18860T0);
            }
        }
    }

    @Override // com.luutinhit.launcher6.core.LiquidGlassView, android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        this.f18857Q0.set(0, 0, i6, i7);
    }
}
