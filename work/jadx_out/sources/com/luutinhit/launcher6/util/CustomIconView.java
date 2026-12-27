package com.luutinhit.launcher6.util;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.gms.ads.internal.util.G;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.FastBitmapDrawable;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.g;
import l3.C1893f;
import l3.SharedPreferencesOnSharedPreferenceChangeListenerC1888a;
import w3.C2192n;
import w3.C2194p;

/* loaded from: classes.dex */
public class CustomIconView extends AppCompatImageView {

    /* renamed from: C, reason: collision with root package name */
    public static final /* synthetic */ int f19215C = 0;

    /* renamed from: A, reason: collision with root package name */
    public boolean f19216A;

    /* renamed from: B, reason: collision with root package name */
    public final G f19217B;

    /* renamed from: n, reason: collision with root package name */
    public final Context f19218n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f19219o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f19220p;

    /* renamed from: q, reason: collision with root package name */
    public final float f19221q;

    /* renamed from: r, reason: collision with root package name */
    public SharedPreferencesOnSharedPreferenceChangeListenerC1888a f19222r;

    /* renamed from: s, reason: collision with root package name */
    public final Rect f19223s;

    /* renamed from: t, reason: collision with root package name */
    public final int[] f19224t;

    /* renamed from: u, reason: collision with root package name */
    public int f19225u;

    /* renamed from: v, reason: collision with root package name */
    public int f19226v;

    /* renamed from: w, reason: collision with root package name */
    public final Path f19227w;

    /* renamed from: x, reason: collision with root package name */
    public final RectF f19228x;

    /* renamed from: y, reason: collision with root package name */
    public int f19229y;

    /* renamed from: z, reason: collision with root package name */
    public int f19230z;

    public CustomIconView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f19219o = false;
        this.f19220p = false;
        this.f19223s = new Rect();
        this.f19224t = new int[2];
        this.f19225u = -1;
        this.f19226v = -1;
        this.f19227w = new Path();
        this.f19228x = new RectF();
        this.f19229y = -1;
        this.f19230z = -1;
        this.f19216A = false;
        this.f19217B = new G(18, this);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f20311j);
            this.f19219o = obtainStyledAttributes.getBoolean(0, false);
            obtainStyledAttributes.recycle();
        }
        this.f19218n = context;
        this.f19221q = getResources().getDimensionPixelSize(R.dimen.icon_round_corner);
    }

    public static void e(Drawable drawable) {
        if (drawable instanceof FastBitmapDrawable) {
            ((FastBitmapDrawable) drawable).h();
            return;
        }
        if (drawable instanceof C2194p) {
            C2194p c2194p = (C2194p) drawable;
            if (c2194p.a()) {
                c2194p.invalidateSelf();
                return;
            }
            return;
        }
        if (drawable instanceof C2192n) {
            C2192n c2192n = (C2192n) drawable;
            if (c2192n.a()) {
                c2192n.invalidateSelf();
            }
        }
    }

    public final void c() {
        int i6;
        d();
        int[] iArr = this.f19224t;
        getLocationOnScreen(iArr);
        int width = getWidth();
        int height = getHeight();
        int i7 = iArr[0];
        if (i7 > (-width) && i7 < this.f19229y && (i6 = iArr[1]) > (-height) && i6 < this.f19230z) {
            if (i7 != this.f19225u || i6 != this.f19226v) {
                this.f19225u = i7;
                this.f19226v = i6;
                this.f19222r.d(i7, i6);
            }
        }
    }

    public final void d() {
        if (this.f19229y <= 0 || this.f19230z <= 0) {
            Context context = this.f19218n;
            if (context instanceof Launcher) {
                Launcher launcher = (Launcher) context;
                this.f19229y = launcher.getDeviceProfile().f();
                this.f19230z = launcher.getDeviceProfile().e();
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (!f3.f18261n && this.f19222r != null) {
            canvas.clipPath(this.f19227w);
        }
        super.draw(canvas);
    }

    public final void g() {
        try {
            Launcher launcher = (Launcher) this.f19218n;
            this.f19229y = launcher.getDeviceProfile().f();
            this.f19230z = launcher.getDeviceProfile().e();
            C1893f blurWallpaperProvider = launcher.getBlurWallpaperProvider();
            float dimensionPixelSize = launcher.getResources().getDimensionPixelSize(R.dimen.icon_round_corner);
            blurWallpaperProvider.getClass();
            SharedPreferencesOnSharedPreferenceChangeListenerC1888a sharedPreferencesOnSharedPreferenceChangeListenerC1888a = new SharedPreferencesOnSharedPreferenceChangeListenerC1888a(blurWallpaperProvider, dimensionPixelSize, 2);
            this.f19222r = sharedPreferencesOnSharedPreferenceChangeListenerC1888a;
            setBackground(sharedPreferencesOnSharedPreferenceChangeListenerC1888a);
            if (this.f19220p) {
                SharedPreferencesOnSharedPreferenceChangeListenerC1888a sharedPreferencesOnSharedPreferenceChangeListenerC1888a2 = this.f19222r;
                sharedPreferencesOnSharedPreferenceChangeListenerC1888a2.f22289p.b(sharedPreferencesOnSharedPreferenceChangeListenerC1888a2);
            }
            this.f19225u = Integer.MIN_VALUE;
            this.f19226v = Integer.MIN_VALUE;
            if (getWidth() > 0 && getHeight() > 0) {
                c();
            }
        } catch (Throwable unused) {
            setBackgroundResource(R.drawable.icon_folder_background);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f19220p = true;
        if (this.f19219o && isShown()) {
            this.f19216A = true;
            G g = this.f19217B;
            removeCallbacks(g);
            postDelayed(g, 1000L);
        }
        SharedPreferencesOnSharedPreferenceChangeListenerC1888a sharedPreferencesOnSharedPreferenceChangeListenerC1888a = this.f19222r;
        if (sharedPreferencesOnSharedPreferenceChangeListenerC1888a != null) {
            sharedPreferencesOnSharedPreferenceChangeListenerC1888a.f22289p.b(sharedPreferencesOnSharedPreferenceChangeListenerC1888a);
            if (getWidth() > 0 && getHeight() > 0) {
                c();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f19216A = false;
        this.f19220p = false;
        removeCallbacks(this.f19217B);
        SharedPreferencesOnSharedPreferenceChangeListenerC1888a sharedPreferencesOnSharedPreferenceChangeListenerC1888a = this.f19222r;
        if (sharedPreferencesOnSharedPreferenceChangeListenerC1888a != null) {
            sharedPreferencesOnSharedPreferenceChangeListenerC1888a.f22289p.u(sharedPreferencesOnSharedPreferenceChangeListenerC1888a);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        Rect rect = this.f19223s;
        super.onLayout(z5, i6, i7, i8, i9);
        if (z5) {
            try {
                if (this.f19222r != null) {
                    int width = getWidth();
                    int height = getHeight();
                    if (f3.f18261n) {
                        rect.set(0, 0, width, height);
                        setClipBounds(rect);
                    }
                    int[] iArr = this.f19224t;
                    if (iArr != null && iArr.length >= 2) {
                        d();
                        getLocationOnScreen(iArr);
                        int i10 = iArr[0];
                        int i11 = iArr[1];
                        int i12 = this.f19229y;
                        if (i12 > 0 && i10 >= i12) {
                            i10 %= i12;
                        }
                        int i13 = this.f19230z;
                        if (i13 > 0 && i11 >= i13) {
                            i11 %= i13;
                        }
                        if (this.f19225u != i10 || this.f19226v != i11) {
                            this.f19225u = i10;
                            this.f19226v = i11;
                            this.f19222r.d(i10, i11);
                        }
                    }
                    RectF rectF = this.f19228x;
                    rectF.set(0.0f, 0.0f, width, height);
                    Path path = this.f19227w;
                    path.reset();
                    float f6 = this.f19221q;
                    path.addRoundRect(rectF, f6, f6, Path.Direction.CW);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    @Override // android.view.View
    public void setAlpha(float f6) {
        boolean z5;
        boolean z6 = false;
        if (getAlpha() > 0.01f) {
            z5 = true;
        } else {
            z5 = false;
        }
        super.setAlpha(f6);
        if (getAlpha() > 0.01f) {
            z6 = true;
        }
        if (z5 != z6) {
            ViewParent parent = getParent();
            if (parent instanceof BubbleTextView) {
                BubbleTextView bubbleTextView = (BubbleTextView) parent;
                if (!bubbleTextView.willNotDraw()) {
                    bubbleTextView.invalidate();
                }
            }
        }
    }

    public void setClockView(boolean z5) {
        boolean z6;
        this.f19219o = z5;
        if (z5 && this.f19220p && isShown()) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (this.f19216A != z6) {
            this.f19216A = z6;
            G g = this.f19217B;
            removeCallbacks(g);
            if (this.f19216A) {
                postDelayed(g, 1000L);
            }
        }
    }

    public void setTint(int i6) {
        e(getBackground());
        e(getDrawable());
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i6) {
        int visibility = getVisibility();
        super.setVisibility(i6);
        if (visibility != i6) {
            ViewParent parent = getParent();
            if (parent instanceof BubbleTextView) {
                BubbleTextView bubbleTextView = (BubbleTextView) parent;
                if (!bubbleTextView.willNotDraw()) {
                    bubbleTextView.invalidate();
                }
            }
        }
    }
}
