package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import java.lang.reflect.Constructor;
import m.C1897C;
import m.C1942v;
import m.P;
import r.C2044j;

/* loaded from: classes.dex */
public class x {

    /* renamed from: b, reason: collision with root package name */
    public static final Class[] f5004b = {Context.class, AttributeSet.class};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f5005c = {R.attr.onClick};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f5006d = {R.attr.accessibilityHeading};
    public static final int[] e = {R.attr.accessibilityPaneTitle};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f5007f = {R.attr.screenReaderFocusable};
    public static final String[] g = {"android.widget.", "android.view.", "android.webkit."};

    /* renamed from: h, reason: collision with root package name */
    public static final C2044j f5008h = new C2044j(0);

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f5009a = new Object[2];

    public C1942v a(Context context, AttributeSet attributeSet) {
        return new C1942v(context, attributeSet);
    }

    public AppCompatButton b(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    public AppCompatCheckBox c(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    public C1897C d(Context context, AttributeSet attributeSet) {
        return new C1897C(context, attributeSet);
    }

    public P e(Context context, AttributeSet attributeSet) {
        return new P(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        String concat;
        C2044j c2044j = f5008h;
        Constructor constructor = (Constructor) c2044j.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    concat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                concat = str;
            }
            constructor = Class.forName(concat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f5004b);
            c2044j.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f5009a);
    }
}
