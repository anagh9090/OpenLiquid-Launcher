package U2;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import k.C1847c;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f3547a = {R.attr.theme, com.google.android.renderscript.R.attr.theme};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f3548b = {com.google.android.renderscript.R.attr.materialThemeOverlay};

    public static Context a(Context context, AttributeSet attributeSet, int i6, int i7) {
        boolean z5;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3548b, i6, i7);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        if ((context instanceof C1847c) && ((C1847c) context).f21897a == resourceId) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (resourceId != 0 && !z5) {
            C1847c c1847c = new C1847c(context, resourceId);
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f3547a);
            int resourceId2 = obtainStyledAttributes2.getResourceId(0, 0);
            int resourceId3 = obtainStyledAttributes2.getResourceId(1, 0);
            obtainStyledAttributes2.recycle();
            if (resourceId2 == 0) {
                resourceId2 = resourceId3;
            }
            if (resourceId2 != 0) {
                c1847c.getTheme().applyStyle(resourceId2, true);
            }
            return c1847c;
        }
        return context;
    }
}
