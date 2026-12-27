package com.luutinhit.launcher6;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.DragLayer;
import com.luutinhit.launcher6.core.LiquidGlassView;
import com.luutinhit.launcher6.util.CustomIconView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class H0 {

    /* renamed from: H, reason: collision with root package name */
    public ValueAnimator f16951H;

    /* renamed from: I, reason: collision with root package name */
    public G0 f16953I;

    /* renamed from: J, reason: collision with root package name */
    public RunnableC1668x1 f16955J;

    /* renamed from: M0, reason: collision with root package name */
    public ViewOutlineProvider f16962M0;

    /* renamed from: O0, reason: collision with root package name */
    public final /* synthetic */ Folder f16966O0;

    /* renamed from: c, reason: collision with root package name */
    public final float f16982c;

    /* renamed from: d, reason: collision with root package name */
    public final float f16984d;

    /* renamed from: a, reason: collision with root package name */
    public final PathInterpolator f16978a = new PathInterpolator(0.36f, 0.0f, 0.18f, 1.0f);

    /* renamed from: b, reason: collision with root package name */
    public final PathInterpolator f16980b = new PathInterpolator(0.24f, 0.0f, 0.32f, 1.0f);
    public final Rect e = new Rect();

    /* renamed from: f, reason: collision with root package name */
    public final int[] f16987f = new int[2];
    public final float[] g = new float[4];

    /* renamed from: h, reason: collision with root package name */
    public final ViewGroup[] f16989h = new ViewGroup[4];

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f16991i = new boolean[4];

    /* renamed from: j, reason: collision with root package name */
    public final boolean[] f16993j = new boolean[4];

    /* renamed from: k, reason: collision with root package name */
    public int f16995k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final ViewGroup[] f16997l = new ViewGroup[3];

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f16999m = new boolean[3];

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f17001n = new boolean[3];

    /* renamed from: o, reason: collision with root package name */
    public int f17003o = 0;

    /* renamed from: p, reason: collision with root package name */
    public BubbleTextView[] f17005p = new BubbleTextView[25];

    /* renamed from: q, reason: collision with root package name */
    public boolean[] f17007q = new boolean[25];

    /* renamed from: r, reason: collision with root package name */
    public float[] f17009r = new float[25];

    /* renamed from: s, reason: collision with root package name */
    public float[] f17011s = new float[25];

    /* renamed from: t, reason: collision with root package name */
    public float[] f17013t = new float[25];

    /* renamed from: u, reason: collision with root package name */
    public float[] f17015u = new float[25];

    /* renamed from: v, reason: collision with root package name */
    public float[] f17017v = new float[25];

    /* renamed from: w, reason: collision with root package name */
    public float[] f17019w = new float[25];

    /* renamed from: x, reason: collision with root package name */
    public float[] f17021x = new float[25];

    /* renamed from: y, reason: collision with root package name */
    public float[] f17023y = new float[25];

    /* renamed from: z, reason: collision with root package name */
    public float[] f17025z = new float[25];

    /* renamed from: A, reason: collision with root package name */
    public float[] f16937A = new float[25];

    /* renamed from: B, reason: collision with root package name */
    public float[] f16939B = new float[25];

    /* renamed from: C, reason: collision with root package name */
    public float[] f16941C = new float[25];

    /* renamed from: D, reason: collision with root package name */
    public float[] f16943D = new float[25];

    /* renamed from: E, reason: collision with root package name */
    public float[] f16945E = new float[25];

    /* renamed from: F, reason: collision with root package name */
    public int f16947F = 0;

    /* renamed from: G, reason: collision with root package name */
    public long f16949G = 0;

    /* renamed from: K, reason: collision with root package name */
    public boolean f16957K = false;

    /* renamed from: L, reason: collision with root package name */
    public boolean f16959L = false;

    /* renamed from: M, reason: collision with root package name */
    public boolean f16961M = false;

    /* renamed from: N, reason: collision with root package name */
    public boolean f16963N = false;

    /* renamed from: O, reason: collision with root package name */
    public boolean f16965O = false;

    /* renamed from: P, reason: collision with root package name */
    public boolean f16967P = false;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f16968Q = false;

    /* renamed from: R, reason: collision with root package name */
    public boolean f16969R = false;

    /* renamed from: S, reason: collision with root package name */
    public boolean f16970S = false;

    /* renamed from: T, reason: collision with root package name */
    public boolean f16971T = false;

    /* renamed from: U, reason: collision with root package name */
    public boolean f16972U = false;

    /* renamed from: V, reason: collision with root package name */
    public float f16973V = 0.0f;

    /* renamed from: W, reason: collision with root package name */
    public float f16974W = 0.11f;

    /* renamed from: X, reason: collision with root package name */
    public float f16975X = -1.0f;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f16976Y = false;

    /* renamed from: Z, reason: collision with root package name */
    public float f16977Z = 1.0f;

    /* renamed from: a0, reason: collision with root package name */
    public float f16979a0 = 0.0f;

    /* renamed from: b0, reason: collision with root package name */
    public float f16981b0 = 0.0f;

    /* renamed from: c0, reason: collision with root package name */
    public float f16983c0 = 1.0f;

    /* renamed from: d0, reason: collision with root package name */
    public float f16985d0 = 1.0f;

    /* renamed from: e0, reason: collision with root package name */
    public float f16986e0 = 0.5f;
    public float f0 = 0.5f;

    /* renamed from: g0, reason: collision with root package name */
    public float f16988g0 = 0.0f;

    /* renamed from: h0, reason: collision with root package name */
    public float f16990h0 = 0.0f;

    /* renamed from: i0, reason: collision with root package name */
    public float f16992i0 = 1.0f;

    /* renamed from: j0, reason: collision with root package name */
    public float f16994j0 = 1.0f;

    /* renamed from: k0, reason: collision with root package name */
    public float f16996k0 = 0.0f;

    /* renamed from: l0, reason: collision with root package name */
    public float f16998l0 = 0.0f;

    /* renamed from: m0, reason: collision with root package name */
    public float f17000m0 = 1.0f;

    /* renamed from: n0, reason: collision with root package name */
    public float f17002n0 = 1.0f;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f17004o0 = false;

    /* renamed from: p0, reason: collision with root package name */
    public float f17006p0 = 0.0f;

    /* renamed from: q0, reason: collision with root package name */
    public float f17008q0 = 0.0f;

    /* renamed from: r0, reason: collision with root package name */
    public float f17010r0 = -1.0f;

    /* renamed from: s0, reason: collision with root package name */
    public float f17012s0 = -1.0f;

    /* renamed from: t0, reason: collision with root package name */
    public float f17014t0 = 0.2f;

    /* renamed from: u0, reason: collision with root package name */
    public float f17016u0 = 0.2f;

    /* renamed from: v0, reason: collision with root package name */
    public float f17018v0 = 2.4f;

    /* renamed from: w0, reason: collision with root package name */
    public float f17020w0 = 0.0f;

    /* renamed from: x0, reason: collision with root package name */
    public float f17022x0 = 0.0f;

    /* renamed from: y0, reason: collision with root package name */
    public float f17024y0 = -1.0f;

    /* renamed from: z0, reason: collision with root package name */
    public float f17026z0 = -1.0f;

    /* renamed from: A0, reason: collision with root package name */
    public float f16938A0 = -1.0f;

    /* renamed from: B0, reason: collision with root package name */
    public boolean f16940B0 = false;

    /* renamed from: C0, reason: collision with root package name */
    public float f16942C0 = -1.0f;

    /* renamed from: D0, reason: collision with root package name */
    public float f16944D0 = 0.2f;

    /* renamed from: E0, reason: collision with root package name */
    public float f16946E0 = 0.2f;

    /* renamed from: F0, reason: collision with root package name */
    public float f16948F0 = 2.4f;

    /* renamed from: G0, reason: collision with root package name */
    public float f16950G0 = 0.0f;

    /* renamed from: H0, reason: collision with root package name */
    public float f16952H0 = 0.0f;

    /* renamed from: I0, reason: collision with root package name */
    public float f16954I0 = -1.0f;

    /* renamed from: J0, reason: collision with root package name */
    public float f16956J0 = -1.0f;

    /* renamed from: K0, reason: collision with root package name */
    public float f16958K0 = -1.0f;

    /* renamed from: L0, reason: collision with root package name */
    public boolean f16960L0 = false;

    /* renamed from: N0, reason: collision with root package name */
    public final B2.c f16964N0 = new B2.c(3, this);

    public H0(Folder folder, float f6, float f7) {
        this.f16966O0 = folder;
        this.f16982c = f6;
        this.f16984d = f7 * 34.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(float f6) {
        DragLayer dragLayer;
        boolean z5;
        float f7;
        float f8;
        float o5;
        boolean z6;
        FolderIcon folderIcon;
        float f9;
        float f10;
        boolean z7;
        float o6;
        boolean z8;
        float f11;
        float f12;
        boolean z9;
        boolean z10;
        int i6;
        int i7;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        boolean z11;
        boolean z12;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        int i8;
        TextView name;
        float f25;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        float f26;
        boolean z17;
        float b2 = m3.n.b(f6);
        this.f16973V = b2;
        s(b2, false);
        ViewParent parent = this.f16966O0.getParent();
        if (parent instanceof DragLayer) {
            dragLayer = (DragLayer) parent;
        } else {
            dragLayer = null;
        }
        float n2 = m3.n.n(this.f16988g0, this.f16996k0, b2);
        float n5 = m3.n.n(this.f16990h0, this.f16998l0, b2);
        float n6 = m3.n.n(this.f16992i0, this.f17000m0, b2);
        float n7 = m3.n.n(this.f16994j0, this.f17002n0, b2);
        float n8 = m3.n.n(this.f17020w0, this.f16950G0, b2);
        float n9 = m3.n.n(this.f17022x0, this.f16952H0, b2);
        float n10 = m3.n.n(this.f17014t0, this.f16944D0, b2);
        float n11 = m3.n.n(this.f17016u0, this.f16946E0, b2);
        if (this.f16966O0.f16874t != null && this.f16974W > 0.0f) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            f7 = Math.max(0.02f, this.f16974W - 0.038f);
        } else {
            f7 = 0.0f;
        }
        if (z5) {
            f8 = Math.min(0.35f, this.f16974W + 0.038f);
        } else {
            f8 = 0.0f;
        }
        if (z5) {
            if (b2 <= f7) {
                o5 = 0.0f;
            } else if (b2 < f8) {
                o5 = m3.n.o(f7, f8, b2);
            }
            if (!z5 && o5 < 0.999f) {
                z6 = true;
            } else {
                z6 = false;
            }
            folderIcon = this.f16966O0.f16874t;
            float f27 = f8;
            if (folderIcon == null) {
                if (z6) {
                    this.f16976Y = true;
                    float max = Math.max(0.05f, n6 / this.f16992i0);
                    float max2 = Math.max(0.05f, n7 / this.f16994j0);
                    float f28 = n2 - this.f16988g0;
                    float f29 = this.f16977Z;
                    float f30 = f28 / f29;
                    DragLayer dragLayer2 = dragLayer;
                    float f31 = (n5 - this.f16990h0) / f29;
                    f9 = n2;
                    if (this.f16966O0.f16874t.getVisibility() != 0) {
                        f10 = n5;
                        this.f16966O0.f16874t.setVisibility(0);
                    } else {
                        f10 = n5;
                    }
                    if (this.f16966O0.f16874t.getAlpha() != 1.0f) {
                        this.f16966O0.f16874t.setAlpha(1.0f);
                    }
                    this.f16966O0.f16874t.setPivotX(this.f16986e0);
                    this.f16966O0.f16874t.setPivotY(this.f0);
                    this.f16966O0.f16874t.setScaleX(max);
                    this.f16966O0.f16874t.setScaleY(max2);
                    this.f16966O0.f16874t.setTranslationX(f30);
                    this.f16966O0.f16874t.setTranslationY(f31);
                    BubbleTextView bubbleTextView = this.f16966O0.f16874t.f16892W0;
                    if (bubbleTextView != null && bubbleTextView.getName() != null) {
                        TextView name2 = this.f16966O0.f16874t.f16892W0.getName();
                        float o7 = 1.0f - m3.n.o(0.0f, Math.max(0.02f, f7 * 0.75f), b2);
                        name2.setAlpha(o7);
                        if (o7 <= 0.002f && this.f16967P) {
                            name2.setLayerType(0, null);
                            this.f16967P = false;
                        }
                    }
                    Folder folder = this.f16966O0;
                    FolderIcon folderIcon2 = folder.f16874t;
                    if (folderIcon2 != null && folderIcon2.B()) {
                        float f32 = this.f16977Z;
                        float f33 = max * f32;
                        float f34 = max2 * f32;
                        float c6 = m3.n.c(n8, f33, f34, this.f16983c0, this.f16985d0);
                        float max3 = Math.max(0.5f, n9 / Math.max(0.05f, (f33 + f34) * 0.5f));
                        if (Math.abs(c6 - this.f17024y0) > 0.5f || Math.abs(max3 - this.f17026z0) > 0.25f || Math.abs(n10 - this.f16938A0) > 0.005f) {
                            this.f17024y0 = c6;
                            this.f17026z0 = max3;
                            this.f16938A0 = n10;
                            folder.f16874t.T(c6, n10, n11, max3);
                            z17 = true;
                            if (!this.f16966O0.f16874t.B()) {
                                int[] iArr = this.f16987f;
                                float f35 = (iArr[0] + f9) - (this.f16983c0 * 0.5f);
                                float f36 = (iArr[1] + f10) - (this.f16985d0 * 0.5f);
                                float glassLeftPx = f35 - this.f16966O0.f16874t.getGlassLeftPx();
                                float glassTopPx = f36 - this.f16966O0.f16874t.getGlassTopPx();
                                float f37 = n6 / this.f16983c0;
                                float f38 = n7 / this.f16985d0;
                                if (z17) {
                                    this.f16966O0.f16874t.Y(glassLeftPx, glassTopPx, f37, f38);
                                } else {
                                    this.f16966O0.f16874t.c0(glassLeftPx, glassTopPx, f37, f38);
                                }
                            } else {
                                this.f16966O0.f16874t.q0(0.0f);
                            }
                            if (dragLayer2 != null) {
                                dragLayer2.invalidateExcludedIconOverlay();
                            }
                        }
                    }
                    z17 = false;
                    if (!this.f16966O0.f16874t.B()) {
                    }
                    if (dragLayer2 != null) {
                    }
                } else {
                    DragLayer dragLayer3 = dragLayer;
                    f9 = n2;
                    f10 = n5;
                    if (this.f16976Y || folderIcon.getVisibility() != 4) {
                        this.f16976Y = false;
                        this.f16966O0.f16874t.setAlpha(0.0f);
                        this.f16966O0.f16874t.setVisibility(4);
                        if (dragLayer3 != null) {
                            dragLayer3.invalidateExcludedIconOverlay();
                        }
                    }
                }
            } else {
                f9 = n2;
                f10 = n5;
            }
            if (o5 > 0.001f) {
                q(false);
                LiquidGlassView liquidGlassView = this.f16966O0.f16876v;
                if (liquidGlassView != null) {
                    f26 = 0.0f;
                    if (liquidGlassView.getAlpha() != 0.0f) {
                        this.f16966O0.f16876v.setAlpha(0.0f);
                    }
                } else {
                    f26 = 0.0f;
                }
                FolderPagedView folderPagedView = this.f16966O0.f16875u;
                if (folderPagedView != null && folderPagedView.getAlpha() != f26) {
                    this.f16966O0.f16875u.setAlpha(f26);
                }
                ExtendedEditText extendedEditText = this.f16966O0.f16840I;
                if (extendedEditText != null && extendedEditText.getAlpha() != f26) {
                    this.f16966O0.f16840I.setAlpha(f26);
                }
                View view = this.f16966O0.f16877w;
                if (view != null && view.getAlpha() != f26) {
                    this.f16966O0.f16877w.setAlpha(f26);
                    return;
                }
                return;
            }
            float max4 = Math.max(0.05f, n6 / this.f17000m0);
            float max5 = Math.max(0.05f, n7 / this.f17002n0);
            float f39 = f9 - this.f16996k0;
            float f40 = f10 - this.f16998l0;
            if (o5 > 0.001f && o5 < 0.999f) {
                z7 = true;
            } else {
                z7 = false;
            }
            q(z7);
            LiquidGlassView liquidGlassView2 = this.f16966O0.f16876v;
            if (liquidGlassView2 != null) {
                liquidGlassView2.setPivotX(this.f17000m0 * 0.5f);
                this.f16966O0.f16876v.setPivotY(this.f17002n0 * 0.5f);
                this.f16966O0.f16876v.setScaleX(max4);
                this.f16966O0.f16876v.setScaleY(max5);
                this.f16966O0.f16876v.setTranslationX(f39);
                this.f16966O0.f16876v.setTranslationY(f40);
                if (this.f16966O0.f16876v.getAlpha() != o5) {
                    this.f16966O0.f16876v.setAlpha(o5);
                }
                Folder folder2 = this.f16966O0;
                if (folder2.f16876v != null && this.f16940B0) {
                    float c7 = m3.n.c(n8, max4, max5, this.f17000m0, this.f17002n0);
                    float d6 = m3.n.d(n9, max4, max5, 1.45f);
                    if (Math.abs(c7 - this.f16954I0) > 0.5f) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (Math.abs(d6 - this.f16956J0) > 0.25f) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (Math.abs(n10 - this.f16958K0) > 0.005f) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (z14 || z15 || z16) {
                        this.f16954I0 = c7;
                        this.f16956J0 = d6;
                        this.f16958K0 = n10;
                        if (folder2.f16876v.B()) {
                            folder2.f16876v.T(c7, n10, n11, d6);
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z14) {
                            folder2.f16876v.invalidateOutline();
                        }
                        if (this.f16966O0.f16876v.B()) {
                            int[] iArr2 = this.f16987f;
                            float f41 = (iArr2[0] + f9) - (n6 * 0.5f);
                            float f42 = (iArr2[1] + f10) - (n7 * 0.5f);
                            if (z13) {
                                this.f16966O0.f16876v.Y(f41, f42, max4, max5);
                            } else {
                                this.f16966O0.f16876v.c0(f41, f42, max4, max5);
                            }
                        }
                    }
                }
                z13 = false;
                if (this.f16966O0.f16876v.B()) {
                }
            }
            FolderPagedView folderPagedView2 = this.f16966O0.f16875u;
            if (folderPagedView2 != null) {
                if (folderPagedView2.getAlpha() != 1.0f) {
                    this.f16966O0.f16875u.setAlpha(1.0f);
                }
                float b6 = m3.n.b((b2 - f27) / Math.max(0.01f, 1.0f - f27));
                if (this.f16947F > 0) {
                    float f43 = 1.0f - b6;
                    float o8 = m3.n.o(0.16f, 0.58f, b6);
                    float o9 = m3.n.o(0.06f, 0.36f, b6);
                    int[] iArr3 = this.f16987f;
                    float f44 = iArr3[0] + f9;
                    float f45 = iArr3[1] + f10;
                    float f46 = this.f17000m0 * 0.5f;
                    float f47 = this.f17002n0 * 0.5f;
                    int i9 = Build.VERSION.SDK_INT;
                    if (i9 >= 33 && Launcher.isUseLiquidGlass) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (i9 >= 33) {
                        f11 = f43;
                        f12 = max5;
                    } else {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        if (b6 > 0.01f && b6 < 0.999f) {
                            f11 = f43;
                            f12 = max5;
                            if (uptimeMillis - this.f16949G < 32) {
                                z9 = false;
                                if (o8 <= 0.002f) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z10 != this.f16968Q) {
                                    this.f16968Q = z10;
                                    if (z10) {
                                        i8 = 2;
                                    } else {
                                        i8 = 0;
                                    }
                                    boolean z18 = z10;
                                    int i10 = 0;
                                    while (i10 < this.f16947F) {
                                        BubbleTextView bubbleTextView2 = this.f17005p[i10];
                                        if (bubbleTextView2 == null || (name = bubbleTextView2.getName()) == null || (z18 && name.getVisibility() != 0)) {
                                            f25 = f12;
                                        } else {
                                            f25 = f12;
                                            name.setLayerType(i8, null);
                                        }
                                        i10++;
                                        f12 = f25;
                                    }
                                }
                                float f48 = f12;
                                i6 = 0;
                                while (i6 < this.f16947F) {
                                    BubbleTextView bubbleTextView3 = this.f17005p[i6];
                                    if (bubbleTextView3 == null) {
                                        f13 = b6;
                                        f18 = o8;
                                        i7 = i6;
                                    } else {
                                        if (this.f17007q[i6]) {
                                            float f49 = this.f17021x[i6] * f11;
                                            f17 = this.f17023y[i6] * f11;
                                            i7 = i6;
                                            float n12 = m3.n.n(this.f17025z[i7], 1.0f, b6);
                                            float n13 = m3.n.n(this.f16937A[i7], 1.0f, b6);
                                            if (bubbleTextView3.getAlpha() != 1.0f) {
                                                bubbleTextView3.setAlpha(1.0f);
                                            }
                                            f15 = f49;
                                            f13 = b6;
                                            f14 = n13;
                                            f16 = n12;
                                        } else {
                                            i7 = i6;
                                            if (bubbleTextView3.getAlpha() != o9) {
                                                bubbleTextView3.setAlpha(o9);
                                            }
                                            f13 = b6;
                                            f14 = 1.0f;
                                            f15 = 0.0f;
                                            f16 = 1.0f;
                                            f17 = 0.0f;
                                        }
                                        bubbleTextView3.setTranslationX(f15);
                                        bubbleTextView3.setTranslationY(f17);
                                        bubbleTextView3.setScaleX(f16);
                                        bubbleTextView3.setScaleY(f14);
                                        float f50 = f14;
                                        TextView name3 = bubbleTextView3.getName();
                                        if (name3 != null && name3.getAlpha() != o8) {
                                            name3.setAlpha(o8);
                                        }
                                        if (z9 && bubbleTextView3.B()) {
                                            float max6 = Math.max(0.05f, f16 * max4);
                                            f18 = o8;
                                            float max7 = Math.max(0.05f, f48 * f50);
                                            float f51 = this.f16943D[i7];
                                            if (f51 > 0.0f) {
                                                f19 = f15;
                                                float[] fArr = this.f16945E;
                                                if (fArr[i7] != f51) {
                                                    fArr[i7] = f51;
                                                    bubbleTextView3.setStrokeWidthPx(f51);
                                                    z11 = true;
                                                    float f52 = this.f17009r[i7] + f19;
                                                    z12 = z11;
                                                    float f53 = this.f17011s[i7] + f17;
                                                    float a6 = w3.a0.a(f52, f46, max4, f44);
                                                    f20 = f48;
                                                    float a7 = w3.a0.a(f53, f47, f20, f45);
                                                    if (!z8) {
                                                        f21 = a7;
                                                        f22 = 0.5f;
                                                        f23 = a6 - ((this.f17013t[i7] * max6) * 0.5f);
                                                        f24 = this.f17015u[i7] * max7;
                                                    } else {
                                                        f21 = a7;
                                                        f22 = 0.5f;
                                                        f23 = a6 - (this.f17013t[i7] * 0.5f);
                                                        f24 = this.f17015u[i7];
                                                    }
                                                    float f54 = f21 - (f24 * f22);
                                                    float f55 = f23 - this.f17017v[i7];
                                                    float f56 = f54 - this.f17019w[i7];
                                                    if (!z12) {
                                                        bubbleTextView3.Y(f55, f56, max6, max7);
                                                    } else {
                                                        bubbleTextView3.c0(f55, f56, max6, max7);
                                                    }
                                                    i6 = i7 + 1;
                                                    b6 = f13;
                                                    f48 = f20;
                                                    o8 = f18;
                                                }
                                            } else {
                                                f19 = f15;
                                            }
                                            z11 = false;
                                            float f522 = this.f17009r[i7] + f19;
                                            z12 = z11;
                                            float f532 = this.f17011s[i7] + f17;
                                            float a62 = w3.a0.a(f522, f46, max4, f44);
                                            f20 = f48;
                                            float a72 = w3.a0.a(f532, f47, f20, f45);
                                            if (!z8) {
                                            }
                                            float f542 = f21 - (f24 * f22);
                                            float f552 = f23 - this.f17017v[i7];
                                            float f562 = f542 - this.f17019w[i7];
                                            if (!z12) {
                                            }
                                            i6 = i7 + 1;
                                            b6 = f13;
                                            f48 = f20;
                                            o8 = f18;
                                        } else {
                                            f18 = o8;
                                        }
                                    }
                                    f20 = f48;
                                    i6 = i7 + 1;
                                    b6 = f13;
                                    f48 = f20;
                                    o8 = f18;
                                }
                            }
                        } else {
                            f11 = f43;
                            f12 = max5;
                        }
                        this.f16949G = uptimeMillis;
                    }
                    z9 = true;
                    if (o8 <= 0.002f) {
                    }
                    if (z10 != this.f16968Q) {
                    }
                    float f482 = f12;
                    i6 = 0;
                    while (i6 < this.f16947F) {
                    }
                }
            }
            if (this.f16963N) {
                o6 = m3.n.o(0.55f, 0.95f, b2);
            } else {
                o6 = m3.n.o(0.32f, 0.86f, b2);
            }
            ExtendedEditText extendedEditText2 = this.f16966O0.f16840I;
            if (extendedEditText2 != null) {
                extendedEditText2.setAlpha(o6);
                this.f16966O0.f16840I.setTranslationY((1.0f - o6) * this.f16982c);
            }
            View view2 = this.f16966O0.f16877w;
            if (view2 != null) {
                view2.setAlpha(o6);
                return;
            }
            return;
        }
        o5 = 1.0f;
        if (!z5) {
        }
        z6 = false;
        folderIcon = this.f16966O0.f16874t;
        float f272 = f8;
        if (folderIcon == null) {
        }
        if (o5 > 0.001f) {
        }
    }

    public final void b(DragLayer dragLayer) {
        if (dragLayer != null) {
            dragLayer.getLocationOnScreen(this.f16987f);
        }
        f(dragLayer);
        c();
        g(dragLayer);
        h();
        p(true);
        if (!this.f16970S && dragLayer != null) {
            this.f16970S = true;
            dragLayer.setFolderBackdropFrozen(true);
        }
        a(0.0f);
        if (!this.f16957K) {
            this.f16957K = true;
            RunnableC1668x1 runnableC1668x1 = new RunnableC1668x1(2, this);
            this.f16955J = runnableC1668x1;
            this.f16966O0.postOnAnimation(runnableC1668x1);
            return;
        }
        r(0.0f, 1.0f, 380L, this.f16978a);
    }

    public final void c() {
        Folder folder = this.f16966O0;
        LiquidGlassView liquidGlassView = folder.f16876v;
        if (liquidGlassView != null && !this.f16940B0) {
            this.f16940B0 = true;
            this.f16942C0 = liquidGlassView.getCornerRadiusFraction();
            this.f16950G0 = folder.f16876v.getCornerRadius();
            this.f16944D0 = folder.f16876v.getRefractionHeightFraction();
            this.f16946E0 = folder.f16876v.getRefractionAmountFraction();
            this.f16948F0 = folder.f16876v.getStrokeWidthPx();
            this.f16962M0 = folder.f16876v.getOutlineProvider();
            this.f16960L0 = folder.f16876v.getClipToOutline();
            this.f16954I0 = -1.0f;
            this.f16956J0 = -1.0f;
            this.f16958K0 = -1.0f;
            folder.f16876v.setOutlineProvider(this.f16964N0);
            folder.f16876v.setClipToOutline(true);
            if (folder.f16876v.B()) {
                folder.f16876v.setMotionLodEnabled(true);
            }
        }
    }

    public final void d() {
        ValueAnimator valueAnimator = this.f16951H;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f16959L = true;
            this.f16961M = true;
            this.f16951H.cancel();
        }
        this.f16951H = null;
        this.f16961M = false;
    }

    public final void e() {
        ExtendedEditText extendedEditText = this.f16966O0.f16840I;
        if (extendedEditText != null) {
            extendedEditText.animate().cancel();
        }
    }

    public final void f(DragLayer dragLayer) {
        int i6;
        Folder folder = this.f16966O0;
        FolderIcon folderIcon = folder.f16874t;
        if (folderIcon != null && !this.f17004o0) {
            this.f17004o0 = true;
            this.f17006p0 = folderIcon.getPivotX();
            this.f17008q0 = folder.f16874t.getPivotY();
            this.f17010r0 = folder.f16874t.getCornerRadiusFraction();
            this.f17012s0 = folder.f16874t.getCornerRadius();
            this.f17014t0 = folder.f16874t.getRefractionHeightFraction();
            this.f17016u0 = folder.f16874t.getRefractionAmountFraction();
            this.f17018v0 = folder.f16874t.getStrokeWidthPx();
            this.f17024y0 = -1.0f;
            this.f17026z0 = -1.0f;
            this.f16938A0 = -1.0f;
            BubbleTextView bubbleTextView = folder.f16874t.f16892W0;
            if (bubbleTextView != null && bubbleTextView.getName() != null) {
                TextView name = folder.f16874t.f16892W0.getName();
                if (name.getVisibility() == 0 && name.getAlpha() > 0.01f) {
                    name.setLayerType(2, null);
                    this.f16967P = true;
                }
            }
            if (folder.f16874t.B()) {
                folder.f16874t.setMotionLodEnabled(true);
            }
            this.f16995k = 0;
            ViewParent parent = folder.f16874t.getParent();
            while (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if (parent != dragLayer && (i6 = this.f16995k) < 4) {
                    this.f16989h[i6] = viewGroup;
                    this.f16991i[i6] = viewGroup.getClipChildren();
                    this.f16993j[this.f16995k] = viewGroup.getClipToPadding();
                    viewGroup.setClipChildren(false);
                    viewGroup.setClipToPadding(false);
                    this.f16995k++;
                    parent = viewGroup.getParent();
                } else {
                    return;
                }
            }
        }
    }

    public final void g(DragLayer dragLayer) {
        boolean z5;
        int desiredWidth;
        int desiredHeight;
        int left;
        int top;
        float paddingTop;
        int measuredWidth;
        Folder folder = this.f16966O0;
        LiquidGlassView liquidGlassView = folder.f16876v;
        boolean z6 = false;
        if (liquidGlassView != null && liquidGlassView.getWidth() > 0 && folder.f16876v.getHeight() > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            desiredWidth = folder.f16876v.getWidth();
        } else {
            desiredWidth = folder.f16875u.getDesiredWidth();
        }
        this.f17000m0 = Math.max(1.0f, desiredWidth);
        if (z5) {
            desiredHeight = folder.f16876v.getHeight();
        } else {
            desiredHeight = folder.f16875u.getDesiredHeight();
        }
        this.f17002n0 = Math.max(1.0f, desiredHeight);
        if (z5 && folder.isLaidOut()) {
            View view = folder.f16876v;
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (view != null && view != dragLayer) {
                f6 += view.getLeft();
                f7 += view.getTop();
                Object parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                } else {
                    view = null;
                }
            }
            this.f16996k0 = (this.f17000m0 * 0.5f) + f6;
            this.f16998l0 = (this.f17002n0 * 0.5f) + f7;
        } else {
            DragLayer.LayoutParams layoutParams = (DragLayer.LayoutParams) folder.getLayoutParams();
            if (layoutParams != null) {
                left = layoutParams.f16728b;
            } else {
                left = folder.getLeft();
            }
            if (layoutParams != null) {
                top = layoutParams.f16729c;
            } else {
                top = folder.getTop();
            }
            int dimensionPixelSize = folder.getResources().getDimensionPixelSize(R.dimen.folder_name_margin_bottom) + folder.f16840I.getMeasuredHeight();
            float paddingLeft = folder.getPaddingLeft();
            if (folder.indexOfChild(folder.f16876v) == 0) {
                paddingTop = folder.getPaddingTop();
            } else {
                paddingTop = folder.getPaddingTop() + dimensionPixelSize;
            }
            this.f16996k0 = (this.f17000m0 * 0.5f) + left + paddingLeft;
            this.f16998l0 = (this.f17002n0 * 0.5f) + top + paddingTop;
        }
        FolderIcon folderIcon = folder.f16874t;
        if (folderIcon == null) {
            this.f16977Z = 1.0f;
            this.f16992i0 = this.f17000m0 * 0.2f;
            this.f16994j0 = this.f17002n0 * 0.2f;
            this.f16988g0 = this.f16996k0;
            this.f16990h0 = this.f16998l0;
            this.f16974W = 0.0f;
            l();
            return;
        }
        float scaleX = folderIcon.getScaleX();
        float scaleY = folder.f16874t.getScaleY();
        float translationX = folder.f16874t.getTranslationX();
        float translationY = folder.f16874t.getTranslationY();
        if (scaleX != 1.0f || scaleY != 1.0f || translationX != 0.0f || translationY != 0.0f) {
            z6 = true;
        }
        if (z6) {
            folder.f16874t.setScaleX(1.0f);
            folder.f16874t.setScaleY(1.0f);
            folder.f16874t.setTranslationX(0.0f);
            folder.f16874t.setTranslationY(0.0f);
        }
        FolderIcon folderIcon2 = folder.f16874t;
        Rect rect = this.e;
        this.f16977Z = Math.max(0.05f, dragLayer.getDescendantRectRelativeToSelf(folderIcon2, rect));
        if (z6) {
            folder.f16874t.setScaleX(scaleX);
            folder.f16874t.setScaleY(scaleY);
            folder.f16874t.setTranslationX(translationX);
            folder.f16874t.setTranslationY(translationY);
        }
        float glassLeftPx = folder.f16874t.getGlassLeftPx();
        float glassTopPx = folder.f16874t.getGlassTopPx();
        int glassWidthPx = folder.f16874t.getGlassWidthPx();
        int glassHeightPx = folder.f16874t.getGlassHeightPx();
        if (glassWidthPx <= 0 || glassHeightPx <= 0) {
            glassWidthPx = folder.f16871q.getDeviceProfile().f17776G;
            if (folder.f16874t.getWidth() > 0) {
                measuredWidth = folder.f16874t.getWidth();
            } else {
                measuredWidth = folder.f16874t.getMeasuredWidth();
            }
            glassLeftPx = (measuredWidth - glassWidthPx) * 0.5f;
            glassTopPx = folder.f16874t.getPaddingTop();
            glassHeightPx = glassWidthPx;
        }
        this.f16979a0 = glassLeftPx;
        this.f16981b0 = glassTopPx;
        this.f16983c0 = Math.max(1.0f, glassWidthPx);
        float max = Math.max(1.0f, glassHeightPx);
        this.f16985d0 = max;
        float f8 = this.f16979a0;
        float f9 = this.f16983c0;
        this.f16986e0 = (f9 * 0.5f) + f8;
        this.f0 = (max * 0.5f) + this.f16981b0;
        this.f16992i0 = Math.max(1.0f, f9 * this.f16977Z);
        float max2 = Math.max(1.0f, this.f16985d0 * this.f16977Z);
        this.f16994j0 = max2;
        float f10 = rect.left;
        float f11 = this.f16979a0;
        float f12 = this.f16977Z;
        float f13 = (f11 * f12) + f10;
        float f14 = this.f16992i0;
        this.f16988g0 = (f14 * 0.5f) + f13;
        this.f16990h0 = (max2 * 0.5f) + (this.f16981b0 * f12) + rect.top;
        this.f16974W = m3.n.a((0.36f * f14) / Math.max(1.0f, this.f17000m0 - f14), 0.09f, 0.15f);
        l();
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        Launcher launcher;
        float paddingLeft;
        float paddingTop;
        int i6;
        int i7;
        ArrayList<View> arrayList;
        ArrayList<View> arrayList2;
        C1555b0 c1555b0;
        int i8;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        int i9;
        int i10;
        FolderIcon folderIcon;
        if (this.f16947F > 0 || this.f17003o > 0) {
            j(false);
        }
        Folder folder = this.f16966O0;
        FolderPagedView folderPagedView = folder.f16875u;
        if (folderPagedView != null && folder.f16876v != null && (launcher = folder.f16871q) != null) {
            int max = Math.max(0, folderPagedView.getNextPage());
            CellLayout cellLayout = (CellLayout) folder.f16875u.getChildAt(max);
            if (cellLayout != null && cellLayout.getShortcutsAndWidgets() != null) {
                V2 shortcutsAndWidgets = cellLayout.getShortcutsAndWidgets();
                o(folder.f16875u);
                o(cellLayout);
                o(shortcutsAndWidgets);
                if (cellLayout.getWidth() > 0 && shortcutsAndWidgets.getWidth() > 0) {
                    View view = shortcutsAndWidgets;
                    paddingLeft = 0.0f;
                    paddingTop = 0.0f;
                    while (view != folder.f16876v) {
                        paddingLeft += view.getLeft();
                        paddingTop += view.getTop();
                        Object parent = view.getParent();
                        if (!(parent instanceof View)) {
                            break;
                        }
                        view = (View) parent;
                        paddingLeft -= view.getScrollX();
                        paddingTop -= view.getScrollY();
                    }
                } else {
                    paddingLeft = cellLayout.getPaddingLeft() + folder.f16875u.getPaddingLeft() + folder.f16876v.getPaddingLeft();
                    paddingTop = cellLayout.getPaddingTop() + folder.f16875u.getPaddingTop() + folder.f16876v.getPaddingTop();
                }
                C1555b0 deviceProfile = launcher.getDeviceProfile();
                if (cellLayout.getCellWidth() > 0) {
                    i6 = cellLayout.getCellWidth();
                } else {
                    i6 = deviceProfile.f17783N;
                }
                if (cellLayout.getCellHeight() > 0) {
                    i7 = cellLayout.getCellHeight();
                } else {
                    i7 = deviceProfile.f17784O;
                }
                int widthGap = cellLayout.getWidthGap();
                int heightGap = cellLayout.getHeightGap();
                int max2 = Math.max(1, cellLayout.getCountX());
                boolean f17 = shortcutsAndWidgets.f();
                if (max == 0) {
                    arrayList = folder.getItemsInReadingOrder();
                } else {
                    arrayList = null;
                }
                int childCount = shortcutsAndWidgets.getChildCount();
                if (childCount > this.f17005p.length) {
                    this.f17005p = new BubbleTextView[childCount];
                    this.f17007q = new boolean[childCount];
                    this.f17009r = new float[childCount];
                    this.f17011s = new float[childCount];
                    this.f17013t = new float[childCount];
                    this.f17015u = new float[childCount];
                    this.f17017v = new float[childCount];
                    this.f17019w = new float[childCount];
                    this.f17021x = new float[childCount];
                    this.f17023y = new float[childCount];
                    this.f17025z = new float[childCount];
                    this.f16937A = new float[childCount];
                    this.f16939B = new float[childCount];
                    this.f16941C = new float[childCount];
                    this.f16943D = new float[childCount];
                    this.f16945E = new float[childCount];
                }
                int i11 = 0;
                while (i11 < childCount) {
                    View childAt = shortcutsAndWidgets.getChildAt(i11);
                    int i12 = childCount;
                    if (childAt instanceof BubbleTextView) {
                        BubbleTextView bubbleTextView = (BubbleTextView) childAt;
                        if (bubbleTextView.getWidth() > 0 && bubbleTextView.getHeight() > 0) {
                            float left = bubbleTextView.getLeft();
                            int i13 = max2;
                            f6 = bubbleTextView.getTop();
                            f7 = left;
                            i8 = i13;
                        } else {
                            ViewGroup.LayoutParams layoutParams = bubbleTextView.getLayoutParams();
                            i8 = max2;
                            if (layoutParams instanceof L) {
                                L l2 = (L) layoutParams;
                                int i14 = l2.f17099a;
                                if (f17) {
                                    i14 = (i8 - i14) - l2.f17103f;
                                }
                                float f18 = ((i6 + widthGap) * i14) + ((ViewGroup.MarginLayoutParams) l2).leftMargin;
                                f6 = ((i7 + heightGap) * l2.f17100b) + ((ViewGroup.MarginLayoutParams) l2).topMargin;
                                f7 = f18;
                            } else {
                                arrayList2 = arrayList;
                                c1555b0 = deviceProfile;
                            }
                        }
                        CustomIconView iconView = bubbleTextView.getIconView();
                        if (iconView != null && iconView.getWidth() > 0 && iconView.getHeight() > 0) {
                            f8 = f7;
                            View view2 = iconView;
                            f12 = 0.0f;
                            f13 = 0.0f;
                            while (view2 != null && view2 != bubbleTextView) {
                                f12 += r26.getLeft();
                                f13 += r26.getTop();
                                Object parent2 = view2.getParent();
                                float f19 = f6;
                                if (parent2 instanceof View) {
                                    view2 = (View) parent2;
                                } else {
                                    view2 = null;
                                }
                                f6 = f19;
                            }
                            f9 = f6;
                            f10 = iconView.getWidth();
                            f11 = iconView.getHeight();
                        } else {
                            f8 = f7;
                            f9 = f6;
                            f10 = 0.0f;
                            f11 = 0.0f;
                            f12 = 0.0f;
                            f13 = 0.0f;
                        }
                        if (f10 <= 0.0f || f11 <= 0.0f) {
                            f12 = bubbleTextView.getGlassLeftPx();
                            f13 = bubbleTextView.getGlassTopPx();
                            f10 = bubbleTextView.getGlassWidthPx();
                            f11 = bubbleTextView.getGlassHeightPx();
                        }
                        float f20 = f10;
                        if (f20 > 0.0f && f11 > 0.0f) {
                            f16 = f20;
                            f14 = 1.0f;
                        } else {
                            f11 = Math.max(1.0f, deviceProfile.f17776G);
                            if (bubbleTextView.getWidth() > 0) {
                                f14 = 1.0f;
                                f15 = bubbleTextView.getWidth();
                            } else {
                                f14 = 1.0f;
                                f15 = i6;
                            }
                            f12 = (f15 - f11) * 0.5f;
                            f13 = bubbleTextView.getPaddingTop();
                            f16 = f11;
                        }
                        float f21 = f16 * 0.5f;
                        float f22 = paddingLeft + f8 + f12 + f21;
                        float f23 = f11 * 0.5f;
                        float f24 = paddingTop + f9 + f13 + f23;
                        float f25 = f16;
                        int i15 = this.f16947F;
                        this.f17005p[i15] = bubbleTextView;
                        this.f17009r[i15] = f22;
                        this.f17011s[i15] = f24;
                        this.f17013t[i15] = f25;
                        this.f17015u[i15] = f11;
                        this.f17017v[i15] = bubbleTextView.getGlassLeftPx();
                        this.f17019w[i15] = bubbleTextView.getGlassTopPx();
                        this.f16939B[i15] = bubbleTextView.getPivotX();
                        this.f16941C[i15] = bubbleTextView.getPivotY();
                        this.f16943D[i15] = bubbleTextView.getStrokeWidthPx();
                        this.f16945E[i15] = -1.0f;
                        if (arrayList != null) {
                            i9 = arrayList.indexOf(bubbleTextView);
                        } else {
                            i9 = -1;
                        }
                        arrayList2 = arrayList;
                        if (i9 >= 0 && i9 < 9 && (folderIcon = folder.f16874t) != null && i9 >= 0) {
                            c1555b0 = deviceProfile;
                            if (i9 < 9) {
                                if (folderIcon.f16891V0.isEmpty()) {
                                    folderIcon.r0();
                                }
                                float glassWidth = folderIcon.getGlassWidth();
                                int i16 = i9;
                                float glassHeight = folderIcon.getGlassHeight();
                                if (glassWidth > 0.0f && glassHeight > 0.0f && M0.f17170k > 0 && M0.f17172m > 0) {
                                    if (folderIcon.f16895Z0 == 0 && folderIcon.f16896a1 == 0 && FolderIcon.f16883p1 > 0) {
                                        folderIcon.getWidth();
                                        folderIcon.j0();
                                    }
                                    float f26 = M0.f17172m / 3.0f;
                                    float f27 = f26 / M0.f17170k;
                                    int i17 = folderIcon.f16894Y0;
                                    if (i17 <= 0) {
                                        i17 = FolderIcon.f16883p1;
                                    }
                                    float f28 = i17 * f27;
                                    float f29 = FolderIcon.f16882o1;
                                    int i18 = i16 % 3;
                                    int i19 = i16 / 3;
                                    float f30 = f11;
                                    float f31 = f26 + f29;
                                    float f32 = (i18 * f31) + folderIcon.f16895Z0 + f29;
                                    float f33 = (f31 * i19) + folderIcon.f16896a1 + f29;
                                    float glassLeft = f32 - folderIcon.getGlassLeft();
                                    float glassTop = f33 - folderIcon.getGlassTop();
                                    float f34 = f28 * 0.5f;
                                    float f35 = (glassLeft + f34) / glassWidth;
                                    float[] fArr = this.g;
                                    fArr[0] = f35;
                                    float f36 = (glassTop + f34) / glassHeight;
                                    fArr[1] = f36;
                                    float f37 = f28 / glassWidth;
                                    fArr[2] = f37;
                                    float f38 = f28 / glassHeight;
                                    fArr[3] = f38;
                                    float f39 = this.f17000m0;
                                    float f40 = f35 * f39;
                                    float f41 = this.f17002n0;
                                    this.f17007q[i15] = true;
                                    this.f17021x[i15] = f40 - f22;
                                    this.f17023y[i15] = (f36 * f41) - f24;
                                    this.f17025z[i15] = Math.max(0.15f, (f37 * f39) / f25);
                                    this.f16937A[i15] = Math.max(0.15f, (f38 * f41) / f30);
                                    bubbleTextView.setPivotX(f12 + f21);
                                    bubbleTextView.setPivotY(f13 + f23);
                                    if (!bubbleTextView.B()) {
                                        if (Build.VERSION.SDK_INT >= 33 && w3.P.f()) {
                                            bubbleTextView.setLiveBackdropSource(folder.f16838G);
                                        }
                                        i10 = 1;
                                        bubbleTextView.setMotionLodEnabled(true);
                                    } else {
                                        i10 = 1;
                                    }
                                    this.f16947F += i10;
                                    i11++;
                                    childCount = i12;
                                    max2 = i8;
                                    arrayList = arrayList2;
                                    deviceProfile = c1555b0;
                                }
                            }
                        } else {
                            c1555b0 = deviceProfile;
                        }
                        this.f17007q[i15] = false;
                        this.f17021x[i15] = 0.0f;
                        this.f17023y[i15] = 0.0f;
                        this.f17025z[i15] = f14;
                        this.f16937A[i15] = f14;
                        bubbleTextView.setPivotX(f12 + f21);
                        bubbleTextView.setPivotY(f13 + f23);
                        if (!bubbleTextView.B()) {
                        }
                        this.f16947F += i10;
                        i11++;
                        childCount = i12;
                        max2 = i8;
                        arrayList = arrayList2;
                        deviceProfile = c1555b0;
                    } else {
                        arrayList2 = arrayList;
                        c1555b0 = deviceProfile;
                        i8 = max2;
                    }
                    i11++;
                    childCount = i12;
                    max2 = i8;
                    arrayList = arrayList2;
                    deviceProfile = c1555b0;
                }
            }
        }
    }

    public final void i() {
        DragLayer dragLayer;
        if (this.f16970S) {
            this.f16970S = false;
            Folder folder = this.f16966O0;
            ViewParent parent = folder.getParent();
            if (parent instanceof DragLayer) {
                dragLayer = (DragLayer) parent;
            } else {
                Launcher launcher = folder.f16871q;
                if (launcher != null) {
                    dragLayer = launcher.getDragLayer();
                } else {
                    dragLayer = null;
                }
            }
            if (dragLayer != null) {
                dragLayer.setFolderBackdropFrozen(false);
            }
        }
    }

    public final void j(boolean z5) {
        Folder folder;
        FolderPagedView folderPagedView;
        q(false);
        for (int i6 = 0; i6 < this.f17003o; i6++) {
            ViewGroup[] viewGroupArr = this.f16997l;
            ViewGroup viewGroup = viewGroupArr[i6];
            if (viewGroup != null) {
                viewGroup.setClipChildren(this.f16999m[i6]);
                viewGroup.setClipToPadding(this.f17001n[i6]);
                viewGroupArr[i6] = null;
            }
        }
        this.f17003o = 0;
        for (int i7 = 0; i7 < this.f16947F; i7++) {
            BubbleTextView bubbleTextView = this.f17005p[i7];
            if (bubbleTextView != null) {
                bubbleTextView.setPivotX(this.f16939B[i7]);
                bubbleTextView.setPivotY(this.f16941C[i7]);
                bubbleTextView.setTranslationX(0.0f);
                bubbleTextView.setTranslationY(0.0f);
                bubbleTextView.setScaleX(1.0f);
                bubbleTextView.setScaleY(1.0f);
                bubbleTextView.setAlpha(1.0f);
                TextView name = bubbleTextView.getName();
                if (name != null) {
                    name.setLayerType(0, null);
                    name.setAlpha(1.0f);
                }
                if (bubbleTextView.B()) {
                    float f6 = this.f16943D[i7];
                    if (f6 > 0.0f) {
                        bubbleTextView.setStrokeWidthPx(f6);
                    }
                    bubbleTextView.setMotionLodEnabled(false);
                    bubbleTextView.q();
                }
            }
            this.f17005p[i7] = null;
        }
        this.f16947F = 0;
        this.f16968Q = false;
        if (z5 && (folderPagedView = (folder = this.f16966O0).f16875u) != null) {
            int childCount = folderPagedView.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                CellLayout cellLayout = (CellLayout) folder.f16875u.getChildAt(i8);
                if (cellLayout != null && cellLayout.getShortcutsAndWidgets() != null) {
                    V2 shortcutsAndWidgets = cellLayout.getShortcutsAndWidgets();
                    int childCount2 = shortcutsAndWidgets.getChildCount();
                    for (int i9 = 0; i9 < childCount2; i9++) {
                        View childAt = shortcutsAndWidgets.getChildAt(i9);
                        if (childAt instanceof BubbleTextView) {
                            BubbleTextView bubbleTextView2 = (BubbleTextView) childAt;
                            bubbleTextView2.setMotionLodEnabled(false);
                            bubbleTextView2.q();
                        }
                    }
                }
            }
        }
    }

    public final void k() {
        G0 g02 = this.f16953I;
        Folder folder = this.f16966O0;
        if (g02 != null) {
            ViewTreeObserver viewTreeObserver = folder.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f16953I);
            }
            this.f16953I = null;
        }
        RunnableC1668x1 runnableC1668x1 = this.f16955J;
        if (runnableC1668x1 != null) {
            folder.removeCallbacks(runnableC1668x1);
            this.f16955J = null;
        }
    }

    public final void l() {
        float f6;
        float f7 = this.f16942C0;
        if (f7 >= 0.0f) {
            this.f16950G0 = Math.min(this.f17000m0, this.f17002n0) * 0.5f * f7;
        } else if (this.f16950G0 <= 0.0f) {
            this.f16950G0 = Math.min(this.f16984d, Math.min(this.f17000m0, this.f17002n0) * 0.14f);
        }
        this.f16952H0 = Math.max(0.5f, this.f16948F0);
        FolderIcon folderIcon = this.f16966O0.f16874t;
        if (folderIcon != null && folderIcon.B()) {
            float f8 = this.f17010r0;
            if (f8 >= 0.0f) {
                this.f17020w0 = Math.min(this.f16992i0, this.f16994j0) * 0.5f * f8;
            } else {
                this.f17020w0 = Math.max(0.0f, this.f17012s0) * this.f16977Z;
            }
            this.f17022x0 = Math.max(0.5f, this.f17018v0 * this.f16977Z);
            return;
        }
        float f9 = M0.f17169j;
        if (f9 > 0.0f) {
            f6 = this.f16977Z;
        } else {
            f9 = Math.min(this.f16992i0, this.f16994j0);
            f6 = 0.225f;
        }
        this.f17020w0 = f9 * f6;
        this.f17022x0 = this.f16952H0;
    }

    public final void m(boolean z5) {
        for (int i6 = 0; i6 < this.f16995k; i6++) {
            ViewGroup[] viewGroupArr = this.f16989h;
            ViewGroup viewGroup = viewGroupArr[i6];
            if (viewGroup != null) {
                viewGroup.setClipChildren(this.f16991i[i6]);
                viewGroup.setClipToPadding(this.f16993j[i6]);
                viewGroupArr[i6] = null;
            }
        }
        this.f16995k = 0;
        Folder folder = this.f16966O0;
        FolderIcon folderIcon = folder.f16874t;
        if (folderIcon != null) {
            if (this.f17004o0) {
                folderIcon.setPivotX(this.f17006p0);
                folder.f16874t.setPivotY(this.f17008q0);
                if (folder.f16874t.B()) {
                    folder.f16874t.setMotionLodEnabled(false);
                    folder.f16874t.T(Math.max(0.0f, this.f17012s0), this.f17014t0, this.f17016u0, this.f17018v0);
                    float f6 = this.f17010r0;
                    if (f6 >= 0.0f) {
                        folder.f16874t.setCornerRadiusFraction(f6);
                    }
                    folder.f16874t.q();
                }
            }
            folder.f16874t.setScaleX(1.0f);
            folder.f16874t.setScaleY(1.0f);
            folder.f16874t.setTranslationX(0.0f);
            folder.f16874t.setTranslationY(0.0f);
            BubbleTextView bubbleTextView = folder.f16874t.f16892W0;
            if (bubbleTextView != null && bubbleTextView.getName() != null) {
                TextView name = folder.f16874t.f16892W0.getName();
                if (this.f16967P) {
                    name.setLayerType(0, null);
                    this.f16967P = false;
                }
                name.setAlpha(1.0f);
            }
            if (z5) {
                folder.f16874t.setAlpha(1.0f);
                if (folder.f16874t.getVisibility() != 0) {
                    folder.f16874t.setVisibility(0);
                }
            }
        }
        this.f17004o0 = false;
        this.f17024y0 = -1.0f;
        this.f17026z0 = -1.0f;
        this.f16938A0 = -1.0f;
        this.f16976Y = false;
    }

    public final void n() {
        if (!this.f16940B0) {
            return;
        }
        this.f16940B0 = false;
        this.f16954I0 = -1.0f;
        this.f16956J0 = -1.0f;
        this.f16958K0 = -1.0f;
        Folder folder = this.f16966O0;
        LiquidGlassView liquidGlassView = folder.f16876v;
        if (liquidGlassView != null) {
            if (liquidGlassView.B()) {
                folder.f16876v.setMotionLodEnabled(false);
                folder.f16876v.T(Math.max(0.0f, this.f16950G0), this.f16944D0, this.f16946E0, this.f16948F0);
                float f6 = this.f16942C0;
                if (f6 >= 0.0f) {
                    folder.f16876v.setCornerRadiusFraction(f6);
                }
            }
            LiquidGlassView liquidGlassView2 = folder.f16876v;
            ViewOutlineProvider viewOutlineProvider = this.f16962M0;
            if (viewOutlineProvider == null) {
                viewOutlineProvider = ViewOutlineProvider.BACKGROUND;
            }
            liquidGlassView2.setOutlineProvider(viewOutlineProvider);
            folder.f16876v.setClipToOutline(this.f16960L0);
            folder.f16876v.invalidateOutline();
        }
        this.f16962M0 = null;
    }

    public final void o(ViewGroup viewGroup) {
        if (viewGroup != null) {
            int i6 = this.f17003o;
            ViewGroup[] viewGroupArr = this.f16997l;
            if (i6 < viewGroupArr.length) {
                viewGroupArr[i6] = viewGroup;
                this.f16999m[i6] = viewGroup.getClipChildren();
                this.f17001n[this.f17003o] = viewGroup.getClipToPadding();
                viewGroup.setClipChildren(false);
                viewGroup.setClipToPadding(false);
                this.f17003o++;
            }
        }
    }

    public final void p(boolean z5) {
        if (this.f16965O != z5) {
            this.f16965O = z5;
            if (!z5) {
                Folder folder = this.f16966O0;
                ExtendedEditText extendedEditText = folder.f16840I;
                if (extendedEditText != null) {
                    extendedEditText.setLayerType(0, null);
                }
                View view = folder.f16877w;
                if (view != null) {
                    view.setLayerType(0, null);
                }
                FolderPagedView folderPagedView = folder.f16875u;
                if (folderPagedView != null) {
                    folderPagedView.setLayerType(0, null);
                }
            }
        }
    }

    public final void q(boolean z5) {
        if (Build.VERSION.SDK_INT >= 24 && this.f16969R != z5) {
            this.f16969R = z5;
            boolean z6 = !z5;
            Folder folder = this.f16966O0;
            LiquidGlassView liquidGlassView = folder.f16876v;
            if (liquidGlassView != null) {
                liquidGlassView.forceHasOverlappingRendering(z6);
            }
            FolderPagedView folderPagedView = folder.f16875u;
            if (folderPagedView != null) {
                folderPagedView.forceHasOverlappingRendering(z6);
                FolderPagedView folderPagedView2 = folder.f16875u;
                CellLayout cellLayout = (CellLayout) folderPagedView2.getChildAt(Math.max(0, folderPagedView2.getNextPage()));
                if (cellLayout != null) {
                    cellLayout.forceHasOverlappingRendering(z6);
                    if (cellLayout.getShortcutsAndWidgets() != null) {
                        cellLayout.getShortcutsAndWidgets().forceHasOverlappingRendering(z6);
                    }
                }
            }
            for (int i6 = 0; i6 < this.f17003o; i6++) {
                ViewGroup viewGroup = this.f16997l[i6];
                if (viewGroup != null) {
                    viewGroup.forceHasOverlappingRendering(z6);
                }
            }
            for (int i7 = 0; i7 < this.f16947F; i7++) {
                BubbleTextView bubbleTextView = this.f17005p[i7];
                if (bubbleTextView != null) {
                    bubbleTextView.forceHasOverlappingRendering(z6);
                }
            }
        }
    }

    public final void r(float f6, float f7, long j6, PathInterpolator pathInterpolator) {
        d();
        this.f16959L = false;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f16951H = ofFloat;
        ofFloat.setDuration(j6);
        ofFloat.setInterpolator(pathInterpolator);
        ofFloat.addUpdateListener(new C1639q(this, f6, f7 - f6, 1));
        ofFloat.addListener(new B0.l(8, this));
        ofFloat.start();
    }

    public final void s(float f6, boolean z5) {
        Launcher launcher = this.f16966O0.f16871q;
        if (launcher != null) {
            float o5 = m3.n.o(0.0f, 0.88f, m3.n.b(f6));
            if (!z5 && Math.abs(o5 - this.f16975X) <= 0.002f) {
                return;
            }
            this.f16975X = o5;
            launcher.updateFolderBlurProgress(o5);
        }
    }
}
