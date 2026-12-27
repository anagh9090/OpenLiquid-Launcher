package O;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public abstract class I {
    public static void a(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public static p0 b(View view, p0 p0Var, Rect rect) {
        WindowInsets g = p0Var.g();
        if (g != null) {
            return p0.h(view.computeSystemWindowInsets(g, rect), view);
        }
        rect.setEmpty();
        return p0Var;
    }

    public static ColorStateList c(View view) {
        return view.getBackgroundTintList();
    }

    public static PorterDuff.Mode d(View view) {
        return view.getBackgroundTintMode();
    }

    public static float e(View view) {
        return view.getElevation();
    }

    public static p0 f(View view) {
        e0 a0Var;
        if (Z.f2231d && view.isAttachedToWindow()) {
            try {
                Object obj = Z.f2228a.get(view.getRootView());
                if (obj != null) {
                    Rect rect = (Rect) Z.f2229b.get(obj);
                    Rect rect2 = (Rect) Z.f2230c.get(obj);
                    if (rect != null && rect2 != null) {
                        int i6 = Build.VERSION.SDK_INT;
                        if (i6 >= 34) {
                            a0Var = new d0();
                        } else if (i6 >= 30) {
                            a0Var = new c0();
                        } else if (i6 >= 29) {
                            a0Var = new b0();
                        } else {
                            a0Var = new a0();
                        }
                        a0Var.c(H.b.a(rect.left, rect.top, rect.right, rect.bottom));
                        a0Var.d(H.b.a(rect2.left, rect2.top, rect2.right, rect2.bottom));
                        p0 b2 = a0Var.b();
                        b2.f2283a.p(b2);
                        b2.f2283a.d(view.getRootView());
                        return b2;
                    }
                    return null;
                }
                return null;
            } catch (IllegalAccessException e) {
                e.getMessage();
                return null;
            }
        }
        return null;
    }

    public static String g(View view) {
        return view.getTransitionName();
    }

    public static float h(View view) {
        return view.getZ();
    }

    public static boolean i(View view) {
        return view.isNestedScrollingEnabled();
    }

    public static void j(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    public static void k(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    public static void l(View view, float f6) {
        view.setElevation(f6);
    }

    public static void m(View view, InterfaceC0084q interfaceC0084q) {
        H h6;
        if (interfaceC0084q != null) {
            h6 = new H(view, interfaceC0084q);
        } else {
            h6 = null;
        }
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, h6);
        }
        if (view.getTag(R.id.tag_compat_insets_dispatch) != null) {
            return;
        }
        if (h6 != null) {
            view.setOnApplyWindowInsetsListener(h6);
        } else {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        }
    }

    public static void n(View view) {
        view.stopNestedScroll();
    }
}
