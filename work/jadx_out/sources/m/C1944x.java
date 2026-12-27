package m;

import T4.C0128i;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* renamed from: m.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1944x {

    /* renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f22656b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    public static C1944x f22657c;

    /* renamed from: a, reason: collision with root package name */
    public C1935q0 f22658a;

    public static synchronized C1944x a() {
        C1944x c1944x;
        synchronized (C1944x.class) {
            try {
                if (f22657c == null) {
                    d();
                }
                c1944x = f22657c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1944x;
    }

    public static synchronized PorterDuffColorFilter c(int i6, PorterDuff.Mode mode) {
        PorterDuffColorFilter h6;
        synchronized (C1944x.class) {
            h6 = C1935q0.h(i6, mode);
        }
        return h6;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [m.x, java.lang.Object] */
    public static synchronized void d() {
        synchronized (C1944x.class) {
            if (f22657c == null) {
                ?? obj = new Object();
                f22657c = obj;
                obj.f22658a = C1935q0.d();
                f22657c.f22658a.m(new A1.p());
            }
        }
    }

    public static void e(Drawable drawable, C0128i c0128i, int[] iArr) {
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        PorterDuff.Mode mode2 = C1935q0.f22606h;
        if (!AbstractC1905b0.a(drawable) || drawable.mutate() == drawable) {
            boolean z5 = c0128i.f3414b;
            if (!z5 && !c0128i.f3413a) {
                drawable.clearColorFilter();
            } else {
                PorterDuffColorFilter porterDuffColorFilter = null;
                if (z5) {
                    colorStateList = (ColorStateList) c0128i.f3415c;
                } else {
                    colorStateList = null;
                }
                if (c0128i.f3413a) {
                    mode = (PorterDuff.Mode) c0128i.f3416d;
                } else {
                    mode = C1935q0.f22606h;
                }
                if (colorStateList != null && mode != null) {
                    porterDuffColorFilter = C1935q0.h(colorStateList.getColorForState(iArr, 0), mode);
                }
                drawable.setColorFilter(porterDuffColorFilter);
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
            }
        }
    }

    public final synchronized Drawable b(Context context, int i6) {
        return this.f22658a.g(context, i6);
    }
}
