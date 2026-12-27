package O;

import android.view.View;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public abstract class Z {

    /* renamed from: a, reason: collision with root package name */
    public static final Field f2228a;

    /* renamed from: b, reason: collision with root package name */
    public static final Field f2229b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f2230c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f2231d;

    static {
        try {
            Field declaredField = View.class.getDeclaredField("mAttachInfo");
            f2228a = declaredField;
            declaredField.setAccessible(true);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            Field declaredField2 = cls.getDeclaredField("mStableInsets");
            f2229b = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = cls.getDeclaredField("mContentInsets");
            f2230c = declaredField3;
            declaredField3.setAccessible(true);
            f2231d = true;
        } catch (ReflectiveOperationException e) {
            e.getMessage();
        }
    }
}
