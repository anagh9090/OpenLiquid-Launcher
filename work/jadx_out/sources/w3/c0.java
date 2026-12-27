package w3;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.util.BlurSourceFrameLayout;
import com.luutinhit.launcher6.util.RealTimeBlurView;
import k0.AbstractC1854a;
import l3.C1893f;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f24730f;
    public BitmapShader g;

    /* renamed from: h, reason: collision with root package name */
    public Bitmap f24731h;

    /* renamed from: i, reason: collision with root package name */
    public BitmapShader f24732i;

    /* renamed from: j, reason: collision with root package name */
    public Object f24733j;

    /* renamed from: a, reason: collision with root package name */
    public final RenderNode f24726a = D.c();

    /* renamed from: b, reason: collision with root package name */
    public final Paint f24727b = new Paint(2);

    /* renamed from: c, reason: collision with root package name */
    public final Matrix f24728c = new Matrix();

    /* renamed from: d, reason: collision with root package name */
    public final Paint f24729d = new Paint(2);
    public final Matrix e = new Matrix();

    /* renamed from: k, reason: collision with root package name */
    public int f24734k = -1;

    /* renamed from: l, reason: collision with root package name */
    public int f24735l = -1;

    /* renamed from: m, reason: collision with root package name */
    public int f24736m = 1;

    /* renamed from: n, reason: collision with root package name */
    public int f24737n = 1;

    /* renamed from: o, reason: collision with root package name */
    public int f24738o = 0;

    /* renamed from: p, reason: collision with root package name */
    public float f24739p = -1.0f;

    /* renamed from: q, reason: collision with root package name */
    public int f24740q = -1;

    /* renamed from: r, reason: collision with root package name */
    public float f24741r = -1.0f;

    /* renamed from: s, reason: collision with root package name */
    public long f24742s = -1;

    /* renamed from: t, reason: collision with root package name */
    public float f24743t = Float.NaN;

    /* renamed from: u, reason: collision with root package name */
    public int f24744u = Integer.MIN_VALUE;

    /* renamed from: v, reason: collision with root package name */
    public float f24745v = Float.NaN;

    /* renamed from: w, reason: collision with root package name */
    public int f24746w = -1;

    /* renamed from: x, reason: collision with root package name */
    public int f24747x = -1;

    /* renamed from: y, reason: collision with root package name */
    public boolean f24748y = false;

    /* renamed from: z, reason: collision with root package name */
    public boolean f24749z = false;

    /* renamed from: A, reason: collision with root package name */
    public boolean f24725A = false;

    public static RenderEffect a(RenderEffect renderEffect, int i6, int i7, float f6) {
        RenderEffect createShaderEffect;
        RenderEffect createBlendModeEffect;
        BlendMode unused;
        float f7 = i7;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, f7, 0.0f, f7 * f6, 0, -16777216, tileMode);
        float f8 = i6;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, f8 / 12.0f, 0.0f, 0, -16777216, tileMode);
        LinearGradient linearGradient3 = new LinearGradient(f8, 0.0f, (11.0f * f8) / 12.0f, 0.0f, 0, -16777216, tileMode);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        createShaderEffect = RenderEffect.createShaderEffect(new ComposeShader(linearGradient, new ComposeShader(linearGradient2, linearGradient3, mode), mode));
        unused = BlendMode.DST_IN;
        createBlendModeEffect = RenderEffect.createBlendModeEffect(renderEffect, createShaderEffect, BlendMode.DST_IN);
        return createBlendModeEffect;
    }

    public final void b(RecordingCanvas recordingCanvas, View view, int i6, int i7, float f6, Bitmap bitmap, float f7) {
        C1893f c1893f;
        float f8;
        float f9;
        if (bitmap != null && !bitmap.isRecycled()) {
            if (this.f24730f != bitmap || this.g == null) {
                this.f24730f = bitmap;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                this.g = bitmapShader;
                if (Build.VERSION.SDK_INT >= 33) {
                    bitmapShader.setFilterMode(2);
                }
                this.f24727b.setShader(this.g);
            }
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width > 0 && height > 0) {
                Launcher k5 = C1893f.k();
                if (k5 != null) {
                    c1893f = k5.getBlurWallpaperProvider();
                } else {
                    c1893f = null;
                }
                if (c1893f != null && c1893f.m() > 0) {
                    f8 = c1893f.m();
                } else {
                    f8 = i6;
                }
                if (c1893f != null && c1893f.l() > 0) {
                    i7 = c1893f.l();
                }
                float f10 = i7;
                float f11 = 0.0f;
                if (c1893f != null) {
                    f9 = c1893f.f22320l;
                } else {
                    f9 = 0.0f;
                }
                if (c1893f != null) {
                    f11 = c1893f.f22321m;
                }
                this.f24728c.reset();
                this.f24728c.setScale(f8 / width, f10 / height);
                this.f24728c.postTranslate(f9 - f7, f11);
                this.g.setLocalMatrix(this.f24728c);
                recordingCanvas.drawRect(0.0f, 0.0f, i6, f6, this.f24727b);
                return;
            }
            return;
        }
        if (view != null) {
            Drawable background = view.getBackground();
            if (background instanceof ColorDrawable) {
                recordingCanvas.drawColor(((ColorDrawable) background).getColor());
            }
        }
    }

    public final RuntimeShader c(int i6, float f6, int i7) {
        RuntimeShader c6;
        try {
            if (AbstractC1854a.v(this.f24733j)) {
                c6 = P.d.b(this.f24733j);
            } else {
                String h6 = m3.n.h();
                if (h6 != null && !h6.isEmpty()) {
                    P.d.u();
                    c6 = P.d.c(h6);
                    this.f24733j = c6;
                }
                return null;
            }
            float f7 = i7;
            float f8 = i6;
            c6.setFloatUniform("uFade", f7, 1.0f / Math.max(1.0f, (1.0f - f6) * f7), f8, 12.0f / Math.max(1.0f, f8));
            return c6;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void d(int i6, float f6, int i7) {
        RenderEffect renderEffect;
        RenderEffect createOffsetEffect;
        RuntimeShader c6;
        this.f24734k = i6;
        this.f24735l = i7;
        this.f24741r = f6;
        this.f24736m = Math.max(1, i6);
        int max = Math.max(1, i7);
        this.f24737n = max;
        this.f24738o = 0;
        this.f24726a.setPosition(0, 0, this.f24736m, max);
        this.f24726a.setClipToBounds(true);
        if (Build.VERSION.SDK_INT >= 33 && RealTimeBlurView.b() && (c6 = c(this.f24736m, f6, this.f24737n)) != null) {
            renderEffect = RenderEffect.createRuntimeShaderEffect(c6, "content");
        } else {
            renderEffect = null;
        }
        if (renderEffect == null) {
            createOffsetEffect = RenderEffect.createOffsetEffect(0.0f, 0.0f);
            renderEffect = a(createOffsetEffect, this.f24736m, this.f24737n, f6);
        }
        this.f24726a.setRenderEffect(renderEffect);
        this.f24748y = true;
        this.f24749z = true;
    }

    public final void e(float f6, float f7, int i6, int i7, int i8) {
        RenderEffect createBlurEffect;
        RuntimeShader c6;
        RenderEffect createRuntimeShaderEffect;
        this.f24734k = i6;
        this.f24735l = i7;
        this.f24739p = f6;
        this.f24740q = i8;
        this.f24741r = f7;
        float max = Math.max(1.0f, Math.min(25.0f, ((f6 * 0.4f) + 0.6f) * Math.max(1, i8) * 0.65f));
        this.f24736m = Math.max(1, i6);
        this.f24737n = Math.max(1, i7);
        int max2 = Math.max(8, (int) Math.ceil(2.5f * max));
        this.f24738o = max2;
        this.f24726a.setPosition(0, 0, this.f24736m, this.f24737n + max2);
        this.f24726a.setClipToBounds(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        createBlurEffect = RenderEffect.createBlurEffect(max, max, Shader.TileMode.CLAMP);
        RenderEffect renderEffect = null;
        if (Build.VERSION.SDK_INT >= 33 && RealTimeBlurView.b() && (c6 = c(this.f24736m, f7, this.f24737n)) != null) {
            createRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(c6, "content");
            renderEffect = RenderEffect.createChainEffect(createRuntimeShaderEffect, createBlurEffect);
        }
        if (renderEffect == null) {
            renderEffect = a(createBlurEffect, this.f24736m, this.f24737n, f7);
        }
        this.f24726a.setRenderEffect(renderEffect);
        this.f24748y = false;
        this.f24749z = true;
    }

    public final void f(View view, int i6, int i7, Bitmap bitmap, Bitmap bitmap2, int i8, int i9, float f6, float f7) {
        RecordingCanvas beginRecording;
        float f8;
        float max;
        float f9;
        float min;
        float f10;
        float min2;
        int i10 = i7;
        float f11 = i6;
        float f12 = this.f24736m / f11;
        float f13 = i10;
        float f14 = this.f24737n / f13;
        if (view != null) {
            i10 = Math.max(i10, view.getHeight());
        }
        int i11 = i10;
        beginRecording = this.f24726a.beginRecording(this.f24736m, this.f24737n);
        try {
            beginRecording.scale(f12, f14);
            b(beginRecording, view, i6, i11, f13, bitmap, f7);
            int width = bitmap2.getWidth();
            int height = bitmap2.getHeight();
            if (width > 0 && height > 0 && i8 > 0 && i9 > 0) {
                Bitmap bitmap3 = this.f24731h;
                Paint paint = this.f24729d;
                if (bitmap3 == bitmap2) {
                    if (this.f24732i == null) {
                    }
                    f8 = (-f6) - 0;
                    max = Math.max(0.0f, f8);
                    f9 = i9;
                    min = Math.min(f13, f8 + f9);
                    f10 = i8;
                    min2 = Math.min(f11, f10);
                    if (min > max && min2 > 0.0f) {
                        Matrix matrix = this.e;
                        matrix.reset();
                        matrix.setScale(f10 / width, f9 / height);
                        matrix.postTranslate(0.0f, f8);
                        this.f24732i.setLocalMatrix(matrix);
                        beginRecording.drawRect(0.0f, max, min2, min, paint);
                    }
                }
                this.f24731h = bitmap2;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                this.f24732i = bitmapShader;
                if (Build.VERSION.SDK_INT >= 33) {
                    bitmapShader.setFilterMode(2);
                }
                paint.setShader(this.f24732i);
                f8 = (-f6) - 0;
                max = Math.max(0.0f, f8);
                f9 = i9;
                min = Math.min(f13, f8 + f9);
                f10 = i8;
                min2 = Math.min(f11, f10);
                if (min > max) {
                    Matrix matrix2 = this.e;
                    matrix2.reset();
                    matrix2.setScale(f10 / width, f9 / height);
                    matrix2.postTranslate(0.0f, f8);
                    this.f24732i.setLocalMatrix(matrix2);
                    beginRecording.drawRect(0.0f, max, min2, min, paint);
                }
            }
            this.f24726a.endRecording();
        } catch (Throwable th) {
            this.f24726a.endRecording();
            throw th;
        }
    }

    public final void g(BlurSourceFrameLayout blurSourceFrameLayout, RenderNode renderNode, int i6, int i7, int i8, int i9, Bitmap bitmap, float f6) {
        RecordingCanvas beginRecording;
        int i10 = this.f24737n;
        int i11 = this.f24738o;
        int i12 = i10 + i11;
        float f7 = this.f24736m / i6;
        float f8 = i7;
        float f9 = i10 / f8;
        float f10 = (i11 / f9) + f8;
        int max = Math.max(i7, blurSourceFrameLayout.getHeight());
        beginRecording = this.f24726a.beginRecording(this.f24736m, i12);
        try {
            beginRecording.scale(f7, f9);
            b(beginRecording, blurSourceFrameLayout, i6, max, f10, bitmap, f6);
            float left = blurSourceFrameLayout.getLeft() - i8;
            float top = blurSourceFrameLayout.getTop() - i9;
            if (left != 0.0f || top != 0.0f) {
                beginRecording.translate(left, top);
            }
            beginRecording.drawRenderNode(renderNode);
        } finally {
            this.f24726a.endRecording();
        }
    }

    public final void h() {
        this.f24726a.setRenderEffect(null);
        this.f24726a.discardDisplayList();
        this.f24749z = false;
        this.f24748y = false;
        this.f24730f = null;
        this.g = null;
        this.f24727b.setShader(null);
        this.f24731h = null;
        this.f24732i = null;
        this.f24729d.setShader(null);
        this.f24745v = Float.NaN;
        this.f24746w = -1;
        this.f24747x = -1;
        this.f24742s = -1L;
    }
}
