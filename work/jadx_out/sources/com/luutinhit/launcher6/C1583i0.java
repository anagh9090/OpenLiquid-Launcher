package com.luutinhit.launcher6;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import com.google.android.gms.internal.ads.Up;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import l3.C1893f;
import m3.C1953a;
import m3.C1954b;
import t3.SharedPreferencesOnSharedPreferenceChangeListenerC2135e;

/* renamed from: com.luutinhit.launcher6.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1583i0 {

    /* renamed from: d, reason: collision with root package name */
    public RenderNode f18335d;
    public RenderNode e;

    /* renamed from: f, reason: collision with root package name */
    public RenderNode f18336f;
    public RenderNode g;

    /* renamed from: h, reason: collision with root package name */
    public RenderNode f18337h;

    /* renamed from: i, reason: collision with root package name */
    public RenderNode f18338i;

    /* renamed from: j, reason: collision with root package name */
    public RenderNode f18339j;

    /* renamed from: k, reason: collision with root package name */
    public RenderNode f18340k;

    /* renamed from: l, reason: collision with root package name */
    public Bitmap f18341l;

    /* renamed from: m, reason: collision with root package name */
    public Paint f18342m;

    /* renamed from: n, reason: collision with root package name */
    public Paint f18343n;

    /* renamed from: a, reason: collision with root package name */
    public final RenderNode f18332a = a5.a.b();

    /* renamed from: b, reason: collision with root package name */
    public final RenderNode f18333b = a5.a.v();

    /* renamed from: c, reason: collision with root package name */
    public final RenderNode f18334c = AbstractC1579h0.c();

    /* renamed from: o, reason: collision with root package name */
    public boolean f18344o = false;

    /* renamed from: p, reason: collision with root package name */
    public final Paint f18345p = new Paint(2);

    /* renamed from: q, reason: collision with root package name */
    public final Matrix f18346q = new Matrix();

    /* renamed from: r, reason: collision with root package name */
    public final int[] f18347r = new int[2];

    /* renamed from: s, reason: collision with root package name */
    public final View[] f18348s = new View[8];

    /* renamed from: t, reason: collision with root package name */
    public int f18349t = -1;

    /* renamed from: u, reason: collision with root package name */
    public int f18350u = -1;

    /* renamed from: v, reason: collision with root package name */
    public long f18351v = 0;

    /* renamed from: w, reason: collision with root package name */
    public long f18352w = -1;

    /* renamed from: x, reason: collision with root package name */
    public long f18353x = -1;

    /* renamed from: y, reason: collision with root package name */
    public float f18354y = 0.0f;

    /* renamed from: z, reason: collision with root package name */
    public float f18355z = -1.0f;

    /* renamed from: A, reason: collision with root package name */
    public int f18310A = -1;

    /* renamed from: B, reason: collision with root package name */
    public int f18311B = -1;

    /* renamed from: C, reason: collision with root package name */
    public boolean f18312C = false;

    /* renamed from: D, reason: collision with root package name */
    public boolean f18313D = true;

    /* renamed from: E, reason: collision with root package name */
    public boolean f18314E = false;

    /* renamed from: F, reason: collision with root package name */
    public boolean f18315F = false;

    /* renamed from: G, reason: collision with root package name */
    public boolean f18316G = false;

    /* renamed from: H, reason: collision with root package name */
    public boolean f18317H = false;

    /* renamed from: I, reason: collision with root package name */
    public long f18318I = 0;

    /* renamed from: J, reason: collision with root package name */
    public long f18319J = -1;

    /* renamed from: K, reason: collision with root package name */
    public long f18320K = -1;

    /* renamed from: L, reason: collision with root package name */
    public float f18321L = 0.0f;

    /* renamed from: M, reason: collision with root package name */
    public boolean f18322M = true;

    /* renamed from: N, reason: collision with root package name */
    public boolean f18323N = false;

    /* renamed from: O, reason: collision with root package name */
    public boolean f18324O = false;

    /* renamed from: P, reason: collision with root package name */
    public boolean f18325P = false;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f18326Q = false;

    /* renamed from: R, reason: collision with root package name */
    public long f18327R = 0;

    /* renamed from: S, reason: collision with root package name */
    public long f18328S = -1;

    /* renamed from: T, reason: collision with root package name */
    public long f18329T = -1;

    /* renamed from: U, reason: collision with root package name */
    public int f18330U = -1;

    /* renamed from: V, reason: collision with root package name */
    public int f18331V = -1;

    public final void a() {
        c();
        this.f18312C = false;
        this.f18313D = true;
        this.f18352w = -1L;
        this.f18353x = -1L;
        this.f18354y = 0.0f;
        this.f18310A = -1;
        this.f18311B = -1;
        this.f18332a.discardDisplayList();
        if (this.f18315F) {
            this.f18333b.setUseCompositingLayer(false, null);
            this.f18315F = false;
        }
        if (this.f18314E) {
            this.f18333b.setRenderEffect(null);
            this.f18314E = false;
        }
        this.f18333b.setAlpha(1.0f);
        this.f18333b.discardDisplayList();
        if (this.f18317H) {
            this.f18334c.setUseCompositingLayer(false, null);
            this.f18317H = false;
        }
        if (this.f18316G) {
            this.f18334c.setRenderEffect(null);
            this.f18316G = false;
        }
        this.f18334c.setAlpha(1.0f);
        this.f18334c.discardDisplayList();
        b();
        if (Build.VERSION.SDK_INT >= 33) {
            C1953a[] c1953aArr = C1954b.f22716r1;
            for (int i6 = 0; i6 < 2; i6++) {
                c1953aArr[i6].a();
            }
        }
    }

    public final void b() {
        RenderNode renderNode;
        RenderNode renderNode2;
        this.f18322M = true;
        this.f18319J = -1L;
        this.f18320K = -1L;
        this.f18321L = 0.0f;
        this.f18328S = -1L;
        this.f18329T = -1L;
        this.f18330U = -1;
        this.f18331V = -1;
        if (Build.VERSION.SDK_INT >= 33 && (renderNode = this.g) != null) {
            C1953a[] c1953aArr = C1954b.f22716r1;
            for (int i6 = 0; i6 < 2; i6++) {
                C1953a c1953a = c1953aArr[i6];
                WeakReference weakReference = c1953a.f22701b;
                if (weakReference != null) {
                    renderNode2 = AbstractC1588j1.c(weakReference.get());
                } else {
                    renderNode2 = null;
                }
                if (renderNode2 == renderNode || (renderNode2 == null && c1953a.f22700a != null)) {
                    c1953a.a();
                }
            }
        }
        RenderNode renderNode3 = this.f18335d;
        if (renderNode3 != null) {
            renderNode3.discardDisplayList();
        }
        RenderNode renderNode4 = this.e;
        if (renderNode4 != null) {
            if (this.f18324O) {
                renderNode4.setUseCompositingLayer(false, null);
                this.f18324O = false;
            }
            if (this.f18323N) {
                this.e.setRenderEffect(null);
                this.f18323N = false;
            }
            this.e.setAlpha(1.0f);
            this.e.discardDisplayList();
        }
        RenderNode renderNode5 = this.f18336f;
        if (renderNode5 != null) {
            if (this.f18326Q) {
                renderNode5.setUseCompositingLayer(false, null);
                this.f18326Q = false;
            }
            if (this.f18325P) {
                this.f18336f.setRenderEffect(null);
                this.f18325P = false;
            }
            this.f18336f.setAlpha(1.0f);
            this.f18336f.discardDisplayList();
        }
        RenderNode renderNode6 = this.g;
        if (renderNode6 != null) {
            renderNode6.discardDisplayList();
        }
    }

    public final void c() {
        this.f18344o = false;
        RenderNode renderNode = this.f18338i;
        if (renderNode != null) {
            renderNode.setRenderEffect(null);
            this.f18338i.setAlpha(0.0f);
            this.f18338i.discardDisplayList();
            this.f18338i = null;
        }
        RenderNode renderNode2 = this.f18339j;
        if (renderNode2 != null) {
            renderNode2.setAlpha(0.0f);
            this.f18339j.setClipToOutline(false);
            this.f18339j.discardDisplayList();
            this.f18339j = null;
        }
        RenderNode renderNode3 = this.f18337h;
        if (renderNode3 != null) {
            renderNode3.setUseCompositingLayer(false, null);
            this.f18337h.setRenderEffect(null);
            this.f18337h.setAlpha(0.0f);
            this.f18337h.discardDisplayList();
            this.f18337h = null;
        }
        RenderNode renderNode4 = this.f18340k;
        if (renderNode4 != null) {
            renderNode4.setAlpha(0.0f);
            this.f18340k.discardDisplayList();
            this.f18340k = null;
        }
        Bitmap bitmap = this.f18341l;
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                this.f18341l.recycle();
            }
            this.f18341l = null;
        }
        Paint paint = this.f18342m;
        if (paint != null) {
            paint.setShader(null);
            this.f18342m = null;
        }
        this.f18343n = null;
        this.f18333b.setAlpha(1.0f);
        this.f18334c.setAlpha(1.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0006, code lost:
    
        if (r7 == false) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(RenderNode renderNode, RenderNode renderNode2, int i6, int i7, float f6, float f7, boolean z5, int i8, boolean z6, boolean z7) {
        RecordingCanvas beginRecording;
        boolean z8;
        boolean z9;
        RenderEffect e;
        Shader.TileMode tileMode;
        boolean hasDisplayList;
        if (!z5) {
            hasDisplayList = renderNode.hasDisplayList();
        }
        beginRecording = renderNode.beginRecording(i6, i7);
        try {
            beginRecording.scale(f6, f7);
            beginRecording.drawRenderNode(renderNode2);
            if (z6) {
                if (z7) {
                    z8 = this.f18325P;
                } else {
                    z8 = this.f18323N;
                }
            } else if (z7) {
                z8 = this.f18316G;
            } else {
                z8 = this.f18314E;
            }
            if (!z8) {
                if (z6) {
                    SparseArray sparseArray = w3.E.e;
                    tileMode = Shader.TileMode.DECAL;
                    e = w3.E.e(sparseArray, i8, 0.5f, tileMode);
                } else {
                    e = w3.E.e(w3.E.f24562d, i8, 0.5f, Shader.TileMode.CLAMP);
                }
                renderNode.setRenderEffect(e);
                if (z6) {
                    if (z7) {
                        this.f18325P = true;
                    } else {
                        this.f18323N = true;
                    }
                } else if (z7) {
                    this.f18316G = true;
                } else {
                    this.f18314E = true;
                }
            }
            if (z6) {
                if (z7) {
                    z9 = this.f18326Q;
                } else {
                    z9 = this.f18324O;
                }
            } else if (z7) {
                z9 = this.f18317H;
            } else {
                z9 = this.f18315F;
            }
            if (!z9) {
                renderNode.setUseCompositingLayer(true, null);
                if (z6) {
                    if (z7) {
                        this.f18326Q = true;
                        return;
                    } else {
                        this.f18324O = true;
                        return;
                    }
                }
                if (z7) {
                    this.f18317H = true;
                } else {
                    this.f18315F = true;
                }
            }
        } finally {
            renderNode.endRecording();
        }
    }

    public final boolean e() {
        boolean hasDisplayList;
        if (this.f18312C) {
            hasDisplayList = this.f18332a.hasDisplayList();
            if (hasDisplayList) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean f(DragLayer dragLayer, Canvas canvas, int i6, int i7, int i8, boolean z5, boolean z6) {
        int i9;
        int i10;
        float f6;
        RenderNode renderNode;
        RecordingCanvas beginRecording;
        RecordingCanvas beginRecording2;
        float f7;
        float f8;
        float f9;
        RenderEffect createRuntimeShaderEffect;
        RecordingCanvas beginRecording3;
        boolean hasDisplayList;
        RenderEffect createBlurEffect;
        RecordingCanvas beginRecording4;
        Launcher launcher;
        Launcher launcher2;
        Launcher launcher3;
        boolean hasDisplayList2;
        int i11 = i6;
        int i12 = i7;
        float f10 = i11;
        int d6 = Up.d(2, f10, 0.5f);
        float f11 = i12;
        int d7 = Up.d(2, f11, 0.5f);
        float f12 = d6;
        float f13 = f12 / f10;
        float f14 = d7;
        float f15 = f14 / f11;
        float f16 = f10 / f12;
        float f17 = f11 / f14;
        if (this.f18349t == i11 && this.f18350u == i12) {
            i9 = d6;
            i10 = d7;
        } else {
            this.f18349t = i11;
            this.f18350u = i12;
            this.f18332a.setPosition(0, 0, i11, i12);
            this.f18332a.setClipToBounds(false);
            this.f18333b.setPosition(0, 0, d6, d7);
            this.f18333b.setClipToBounds(false);
            this.f18334c.setPosition(0, 0, d6, d7);
            this.f18334c.setClipToBounds(false);
            i9 = d6;
            i10 = d7;
            this.f18352w = -1L;
            this.f18353x = -1L;
        }
        this.f18344o = true;
        if (i8 == 0 && z5) {
            g(dragLayer, i11, i12);
            d(this.f18333b, this.f18332a, i9, i10, f13, f15, true, 6, false, false);
            this.f18352w = this.f18351v;
            this.f18333b.setAlpha(0.004f);
            canvas.save();
            canvas.scale(f16, f17);
            canvas.drawRenderNode(this.f18333b);
            canvas.restore();
            return true;
        }
        int i13 = i9;
        int i14 = i10;
        if (i8 == 1 && z5) {
            hasDisplayList2 = this.f18332a.hasDisplayList();
            if (!hasDisplayList2) {
                g(dragLayer, i11, i12);
            }
            d(this.f18334c, this.f18332a, i13, i14, f13, f15, true, 24, false, true);
            this.f18353x = this.f18351v;
            this.f18334c.setAlpha(0.004f);
            canvas.save();
            canvas.scale(f16, f17);
            canvas.drawRenderNode(this.f18334c);
            canvas.restore();
            canvas.drawColor(16777216);
            if (z6 && Build.VERSION.SDK_INT >= 33) {
                return true;
            }
        } else {
            if (i8 == 2 && z6 && Build.VERSION.SDK_INT >= 33) {
                hasDisplayList = this.f18332a.hasDisplayList();
                if (!hasDisplayList) {
                    g(dragLayer, i11, i12);
                }
                float f18 = dragLayer.getResources().getDisplayMetrics().density * 5.5f * 0.5f;
                if (this.f18337h == null) {
                    this.f18337h = AbstractC1579h0.r();
                }
                this.f18337h.setPosition(0, 0, i13, i14);
                this.f18337h.setClipToBounds(true);
                this.f18337h.setUseCompositingLayer(true, null);
                RenderNode renderNode2 = this.f18337h;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                createBlurEffect = RenderEffect.createBlurEffect(f18, f18, Shader.TileMode.CLAMP);
                renderNode2.setRenderEffect(createBlurEffect);
                beginRecording4 = this.f18337h.beginRecording(i13, i14);
                try {
                    beginRecording4.scale(f13, f15);
                    launcher = dragLayer.mLauncher;
                    if (launcher != null) {
                        launcher2 = dragLayer.mLauncher;
                        if (launcher2.getBlurWallpaperProvider() != null) {
                            launcher3 = dragLayer.mLauncher;
                            C1893f blurWallpaperProvider = launcher3.getBlurWallpaperProvider();
                            Bitmap i15 = blurWallpaperProvider.i();
                            if (!i15.isRecycled()) {
                                int width = i15.getWidth();
                                int height = i15.getHeight();
                                if (blurWallpaperProvider.m() > 0) {
                                    i11 = blurWallpaperProvider.m();
                                }
                                if (blurWallpaperProvider.l() > 0) {
                                    i12 = blurWallpaperProvider.l();
                                }
                                if (width > 0 && height > 0) {
                                    dragLayer.getLocationOnScreen(this.f18347r);
                                    BitmapShader bitmapShader = new BitmapShader(i15, tileMode, tileMode);
                                    bitmapShader.setFilterMode(2);
                                    this.f18346q.reset();
                                    this.f18346q.setScale(i11 / width, i12 / height);
                                    this.f18346q.postTranslate(blurWallpaperProvider.f22320l - this.f18347r[0], blurWallpaperProvider.f22321m - this.f18347r[1]);
                                    bitmapShader.setLocalMatrix(this.f18346q);
                                    if (this.f18342m == null) {
                                        this.f18342m = new Paint(2);
                                    }
                                    this.f18342m.setShader(bitmapShader);
                                    beginRecording4.drawRect(0.0f, 0.0f, f10, f11, this.f18342m);
                                }
                            }
                        }
                    }
                    beginRecording4.drawRenderNode(this.f18332a);
                    this.f18337h.endRecording();
                    this.f18337h.setAlpha(0.004f);
                    canvas.save();
                    canvas.scale(f16, f17);
                    canvas.drawRenderNode(this.f18337h);
                    canvas.restore();
                    return true;
                } catch (Throwable th) {
                    this.f18337h.endRecording();
                    throw th;
                }
            }
            if (i8 == 3 && z6 && Build.VERSION.SDK_INT >= 33) {
                RenderNode renderNode3 = this.f18337h;
                if (renderNode3 != null) {
                    renderNode3.setAlpha(1.0f);
                    RenderNode renderNode4 = this.f18337h;
                    ExecutorService executorService = m3.l.f22899a;
                    String j6 = m3.n.j();
                    if (j6 != null && !j6.isEmpty()) {
                        RuntimeShader b2 = m3.l.b();
                        float f19 = 210;
                        float f20 = f19 * 0.5f;
                        float f21 = 0.35f * f20;
                        float f22 = f20 - f21;
                        b2.setFloatUniform("uGeom", f20, f20, f22, f22);
                        b2.setFloatUniform("uGrad", f22, f22, f21, 0.25f / Math.max(1.0f, f19));
                        b2.setFloatUniform("uOptics", 0.0625f, -12.0f, 0.5f, 0.0f);
                        b2.setFloatUniform("uHighlight", 0.707f, 0.707f, 1.0f, 0.0f);
                        b2.setFloatUniform("uOverlay", 0.0f, 0.0f, 0.0f, 0.0f);
                        AbstractC1588j1.j();
                        renderNode = AbstractC1588j1.d("OverlayWarmupLiveGlassOutline");
                        renderNode.setPosition(0, 0, 210, 210);
                        renderNode.setClipToBounds(true);
                        createRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(b2, "content");
                        renderNode.setRenderEffect(createRuntimeShaderEffect);
                        beginRecording3 = renderNode.beginRecording(210, 210);
                        try {
                            beginRecording3.scale(2.0f, 2.0f);
                            beginRecording3.translate(-12.0f, -12.0f);
                            beginRecording3.drawRenderNode(renderNode4);
                        } finally {
                            renderNode.endRecording();
                        }
                    } else {
                        renderNode = null;
                    }
                    this.f18338i = renderNode;
                    Bitmap bitmap = this.f18341l;
                    if (bitmap == null || bitmap.isRecycled()) {
                        Bitmap createBitmap = Bitmap.createBitmap(8, 8, Bitmap.Config.ARGB_8888);
                        this.f18341l = createBitmap;
                        createBitmap.eraseColor(-1);
                    }
                    if (this.f18343n == null) {
                        this.f18343n = new Paint(2);
                    }
                    if (this.f18340k == null) {
                        this.f18340k = AbstractC1579h0.t();
                    }
                    this.f18340k.setPosition(0, 0, 210, 210);
                    beginRecording = this.f18340k.beginRecording(210, 210);
                    try {
                        Paint paint = new Paint(1);
                        paint.setColor(50331647);
                        beginRecording.drawRoundRect(0.0f, 0.0f, 128.0f, 128.0f, 20.0f, 20.0f, paint);
                        Paint paint2 = new Paint(3);
                        paint2.setColorFilter(new PorterDuffColorFilter(50331647, PorterDuff.Mode.SRC_IN));
                        beginRecording.drawBitmap(this.f18341l, (Rect) null, new RectF(32.0f, 32.0f, 52.0f, 52.0f), paint2);
                        paint.setTypeface(w3.m0.a(dragLayer.getContext(), "fonts/TextMedium.otf"));
                        paint.setTextSize(24.0f);
                        paint.setColor(50331647);
                        beginRecording.drawText("Edit Home", 24.0f, 48.0f, paint);
                        this.f18340k.endRecording();
                        if (this.f18339j == null) {
                            this.f18339j = AbstractC1579h0.v();
                        }
                        this.f18339j.setPosition(0, 0, 210, 210);
                        Outline outline = new Outline();
                        outline.setRoundRect(0, 0, 210, 210, 48.0f);
                        this.f18339j.setOutline(outline);
                        this.f18339j.setClipToOutline(true);
                        beginRecording2 = this.f18339j.beginRecording(210, 210);
                        try {
                            RenderNode renderNode5 = this.f18338i;
                            if (renderNode5 != null) {
                                beginRecording2.drawRenderNode(renderNode5);
                            }
                            beginRecording2.drawBitmap(this.f18341l, (Rect) null, new RectF(24.0f, 24.0f, 134.0f, 134.0f), this.f18343n);
                            this.f18339j.endRecording();
                            if (i11 > 210) {
                                f7 = 210.0f;
                            } else {
                                f7 = 0.0f;
                            }
                            if (i12 > 210) {
                                f8 = 210.0f;
                            } else {
                                f8 = 0.0f;
                            }
                            RenderNode renderNode6 = this.f18338i;
                            if (renderNode6 != null) {
                                renderNode6.setAlpha(0.004f);
                                canvas.save();
                                canvas.scale(0.68f, 0.78f);
                                canvas.drawRenderNode(this.f18338i);
                                canvas.restore();
                                canvas.save();
                                f9 = 0.0f;
                                canvas.translate(f7, 0.0f);
                                canvas.drawRenderNode(this.f18338i);
                                canvas.restore();
                            } else {
                                f9 = 0.0f;
                            }
                            this.f18340k.setAlpha(0.004f);
                            canvas.save();
                            canvas.translate(f9, f8);
                            canvas.drawRenderNode(this.f18340k);
                            canvas.restore();
                            return true;
                        } catch (Throwable th2) {
                            this.f18339j.endRecording();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        this.f18340k.endRecording();
                        throw th3;
                    }
                }
            } else if (i8 == 4 && z6 && Build.VERSION.SDK_INT >= 33) {
                if (this.f18339j != null) {
                    RenderNode renderNode7 = this.f18338i;
                    if (renderNode7 != null) {
                        renderNode7.setAlpha(1.0f);
                    }
                    this.f18339j.setHasOverlappingRendering(false);
                    this.f18339j.setAlpha(0.004f);
                    if (i11 > 210) {
                        f6 = 210.0f;
                    } else {
                        f6 = 0.0f;
                    }
                    canvas.save();
                    canvas.scale(0.68f, 0.78f);
                    canvas.drawRenderNode(this.f18339j);
                    canvas.restore();
                    canvas.save();
                    canvas.translate(f6, 0.0f);
                    canvas.drawRenderNode(this.f18339j);
                    canvas.restore();
                    return true;
                }
            } else if (i8 == 5 && z6 && Build.VERSION.SDK_INT >= 33) {
                RenderNode renderNode8 = this.f18338i;
                if (renderNode8 != null) {
                    renderNode8.setAlpha(1.0f);
                }
                RenderNode renderNode9 = this.f18340k;
                if (renderNode9 != null) {
                    renderNode9.setAlpha(1.0f);
                }
                RenderNode renderNode10 = this.f18339j;
                if (renderNode10 != null) {
                    renderNode10.setHasOverlappingRendering(true);
                    this.f18339j.setAlpha(1.0f);
                }
                int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, 210.0f, 210.0f, 1);
                RenderNode renderNode11 = this.f18338i;
                if (renderNode11 != null) {
                    canvas.drawRenderNode(renderNode11);
                }
                RenderNode renderNode12 = this.f18340k;
                if (renderNode12 != null) {
                    canvas.drawRenderNode(renderNode12);
                }
                RenderNode renderNode13 = this.f18339j;
                if (renderNode13 != null) {
                    canvas.drawRenderNode(renderNode13);
                    canvas.save();
                    canvas.scale(0.68f, 0.78f);
                    canvas.drawRenderNode(this.f18339j);
                    canvas.restore();
                }
                canvas.restoreToCount(saveLayerAlpha);
            }
        }
        return false;
    }

    public final void g(DragLayer dragLayer, int i6, int i7) {
        RecordingCanvas beginRecording;
        View view;
        int childCount = dragLayer.getChildCount();
        long drawingTime = dragLayer.getDrawingTime();
        dragLayer.mIsRecordingBackdrop = true;
        beginRecording = this.f18332a.beginRecording(i6, i7);
        for (int i8 = 0; i8 < childCount; i8++) {
            try {
                View childAt = dragLayer.getChildAt(dragLayer.getChildDrawingOrder(childCount, i8));
                if (childAt != null && !(childAt instanceof Folder) && !(childAt instanceof SharedPreferencesOnSharedPreferenceChangeListenerC2135e) && !(childAt instanceof C1632o0)) {
                    view = dragLayer.mOverlayView;
                    if (childAt != view) {
                        if (!(childAt instanceof BlurScreenLayout)) {
                            if (!(childAt instanceof BlurWallpaperBackground)) {
                                if (childAt.getVisibility() != 0 && childAt.getAnimation() == null) {
                                }
                                dragLayer.drawChildForBackdrop(beginRecording, childAt, drawingTime);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                this.f18332a.endRecording();
                dragLayer.mIsRecordingBackdrop = false;
                throw th;
            }
        }
        this.f18332a.endRecording();
        dragLayer.mIsRecordingBackdrop = false;
        this.f18312C = true;
        this.f18313D = false;
        this.f18351v++;
    }

    public final boolean h(float f6) {
        float f7 = this.f18321L;
        float max = Math.max(0.0f, Math.min(1.0f, f6));
        this.f18321L = max;
        if (Math.abs(max - f7) < 0.002f) {
            if (max != 0.0f || f7 == 0.0f) {
                if (max != 1.0f || f7 == 1.0f) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final boolean i(float f6) {
        float f7 = this.f18354y;
        float max = Math.max(0.0f, Math.min(1.0f, f6));
        this.f18354y = max;
        if (Math.abs(max - f7) < 0.002f) {
            if (max != 0.0f || f7 == 0.0f) {
                if (max != 1.0f || f7 == 1.0f) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }
}
