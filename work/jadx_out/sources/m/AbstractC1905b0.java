package m;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.ScaleDrawable;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;

/* renamed from: m.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1905b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f22487a = {R.attr.state_checked};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f22488b = new int[0];

    /* renamed from: c, reason: collision with root package name */
    public static final Rect f22489c = new Rect();

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(Drawable drawable) {
        if (drawable instanceof DrawableContainer) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState instanceof DrawableContainer.DrawableContainerState) {
                for (Drawable drawable2 : ((DrawableContainer.DrawableContainerState) constantState).getChildren()) {
                    if (!a(drawable2)) {
                        return false;
                    }
                }
                return true;
            }
            return true;
        }
        if (drawable instanceof I.c) {
            return a(((I.d) ((I.c) drawable)).f1521p);
        }
        if (drawable instanceof C1907c0) {
            return a(((C1907c0) drawable).f22492k);
        }
        if (drawable instanceof ScaleDrawable) {
            return a(((ScaleDrawable) drawable).getDrawable());
        }
        return true;
    }

    public static void b(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i6 = Build.VERSION.SDK_INT;
        int[] iArr = f22487a;
        int[] iArr2 = f22488b;
        if (i6 == 21 && "android.graphics.drawable.VectorDrawable".equals(name)) {
            int[] state = drawable.getState();
            if (state != null && state.length != 0) {
                drawable.setState(iArr2);
            } else {
                drawable.setState(iArr);
            }
            drawable.setState(state);
            return;
        }
        if (i6 >= 29 && i6 < 31 && "android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            int[] state2 = drawable.getState();
            if (state2 != null && state2.length != 0) {
                drawable.setState(iArr2);
            } else {
                drawable.setState(iArr);
            }
            drawable.setState(state2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Rect c(Drawable drawable) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            Insets a6 = AbstractC1903a0.a(drawable);
            i6 = a6.left;
            i7 = a6.top;
            i8 = a6.right;
            i9 = a6.bottom;
            return new Rect(i6, i7, i8, i9);
        }
        boolean z5 = drawable instanceof I.c;
        Drawable drawable2 = drawable;
        if (z5) {
            drawable2 = ((I.d) ((I.c) drawable)).f1521p;
        }
        if (i10 < 29) {
            if (Z.f22480a) {
                try {
                    Object invoke = Z.f22481b.invoke(drawable2, null);
                    if (invoke != null) {
                        return new Rect(Z.f22482c.getInt(invoke), Z.f22483d.getInt(invoke), Z.e.getInt(invoke), Z.f22484f.getInt(invoke));
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
        } else {
            boolean z6 = Z.f22480a;
        }
        return f22489c;
    }

    public static PorterDuff.Mode d(int i6, PorterDuff.Mode mode) {
        if (i6 != 3) {
            if (i6 != 5) {
                if (i6 != 9) {
                    switch (i6) {
                        case 14:
                            return PorterDuff.Mode.MULTIPLY;
                        case 15:
                            return PorterDuff.Mode.SCREEN;
                        case 16:
                            return PorterDuff.Mode.ADD;
                        default:
                            return mode;
                    }
                }
                return PorterDuff.Mode.SRC_ATOP;
            }
            return PorterDuff.Mode.SRC_IN;
        }
        return PorterDuff.Mode.SRC_OVER;
    }
}
