package com.luutinhit.launcher6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import l3.C1893f;
import l3.InterfaceC1892e;

/* loaded from: classes.dex */
public class BlurWallpaperBackground extends AppCompatImageView implements InterfaceC1892e, InterfaceC1564d1 {

    /* renamed from: n, reason: collision with root package name */
    public final C1893f f16560n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f16561o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f16562p;

    /* renamed from: q, reason: collision with root package name */
    public Bitmap f16563q;

    /* renamed from: r, reason: collision with root package name */
    public final Matrix f16564r;

    /* renamed from: s, reason: collision with root package name */
    public final int[] f16565s;

    public BlurWallpaperBackground(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f16562p = false;
        this.f16564r = new Matrix();
        this.f16565s = new int[2];
        setScaleType(ImageView.ScaleType.MATRIX);
        setPadding(0, 0, 0, 0);
        setAlpha(0.0f);
        setWillNotDraw(false);
        if (context instanceof Launcher) {
            C1893f blurWallpaperProvider = ((Launcher) context).getBlurWallpaperProvider();
            this.f16560n = blurWallpaperProvider;
            if (blurWallpaperProvider != null) {
                if (!this.f16562p && blurWallpaperProvider != null) {
                    blurWallpaperProvider.b(this);
                    this.f16562p = true;
                }
                d();
            }
        }
    }

    @Override // l3.InterfaceC1892e
    public final void a() {
        d();
    }

    public final void c() {
        Bitmap bitmap;
        int i6;
        if (this.f16560n != null && (bitmap = this.f16563q) != null && !bitmap.isRecycled()) {
            int width = this.f16563q.getWidth();
            int height = this.f16563q.getHeight();
            if (width > 0 && height > 0) {
                int m5 = this.f16560n.m();
                int l2 = this.f16560n.l();
                if (m5 <= 0) {
                    m5 = getWidth();
                }
                if (l2 <= 0) {
                    l2 = getHeight();
                }
                if (m5 > 0 && l2 > 0) {
                    int i7 = 0;
                    if (isAttachedToWindow()) {
                        getLocationOnScreen(this.f16565s);
                        int[] iArr = this.f16565s;
                        i7 = iArr[0];
                        i6 = iArr[1];
                    } else {
                        i6 = 0;
                    }
                    this.f16564r.reset();
                    this.f16564r.setScale(m5 / width, l2 / height);
                    this.f16564r.postTranslate(this.f16560n.f22320l - i7, this.f16560n.f22321m - i6);
                    setImageMatrix(this.f16564r);
                }
            }
        }
    }

    public final void d() {
        Bitmap bitmap;
        if (this.f16560n == null) {
            return;
        }
        boolean z5 = Launcher.isUseLiquidGlass;
        this.f16561o = z5;
        if (z5) {
            bitmap = this.f16560n.i();
        } else {
            bitmap = this.f16560n.g;
        }
        this.f16563q = bitmap;
        setImageBitmap(bitmap);
        c();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // l3.InterfaceC1892e
    public final void j() {
        c();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        C1893f c1893f;
        super.onAttachedToWindow();
        if (!this.f16562p && (c1893f = this.f16560n) != null) {
            c1893f.b(this);
            this.f16562p = true;
        }
        c();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        C1893f c1893f;
        if (this.f16562p && (c1893f = this.f16560n) != null) {
            c1893f.u(this);
            this.f16562p = false;
        }
        if (getLayerType() != 0) {
            setLayerType(0, null);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        if (z5) {
            c();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        c();
    }

    @Override // l3.InterfaceC1892e
    public final void q() {
        d();
    }

    @Override // android.view.View
    public void setAlpha(float f6) {
        if (f6 > 0.0f && (this.f16561o != Launcher.isUseLiquidGlass || getDrawable() == null)) {
            d();
        } else if (f6 > 0.0f && getAlpha() <= 0.0f) {
            c();
        }
        if (getAlpha() == f6) {
            return;
        }
        super.setAlpha(f6);
    }

    @Override // com.luutinhit.launcher6.InterfaceC1564d1
    public void setInsets(Rect rect) {
    }

    public void setUseTransparency(boolean z5) {
    }
}
