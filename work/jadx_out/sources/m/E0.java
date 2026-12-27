package m;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import f.AbstractC1735a;

/* loaded from: classes.dex */
public abstract class E0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f22371a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f22372b = {-16842910};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f22373c = {R.attr.state_focused};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f22374d = {R.attr.state_pressed};
    public static final int[] e = {R.attr.state_checked};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f22375f = new int[0];
    public static final int[] g = new int[1];

    public static void a(Context context, View view) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(AbstractC1735a.f21336k);
        try {
            if (!obtainStyledAttributes.hasValue(117)) {
                view.getClass().toString();
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int b(Context context, int i6) {
        ColorStateList d6 = d(context, i6);
        if (d6 != null && d6.isStateful()) {
            return d6.getColorForState(f22372b, d6.getDefaultColor());
        }
        ThreadLocal threadLocal = f22371a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f6 = typedValue.getFloat();
        return H.a.i(c(context, i6), Math.round(Color.alpha(r4) * f6));
    }

    public static int c(Context context, int i6) {
        int[] iArr = g;
        iArr[0] = i6;
        g2.e C2 = g2.e.C(context, null, iArr);
        try {
            return ((TypedArray) C2.f21498m).getColor(0, 0);
        } finally {
            C2.G();
        }
    }

    public static ColorStateList d(Context context, int i6) {
        int[] iArr = g;
        iArr[0] = i6;
        g2.e C2 = g2.e.C(context, null, iArr);
        try {
            return C2.s(0);
        } finally {
            C2.G();
        }
    }
}
