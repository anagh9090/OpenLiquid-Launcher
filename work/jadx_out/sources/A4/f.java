package A4;

import android.os.Build;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public Method f168a;

    /* renamed from: b, reason: collision with root package name */
    public Method f169b;

    /* renamed from: c, reason: collision with root package name */
    public Method f170c;

    public /* synthetic */ f(Method method, Method method2, Method method3) {
        this.f168a = method;
        this.f169b = method2;
        this.f170c = method3;
    }

    public static void a() {
        if (Build.VERSION.SDK_INT < 29) {
        } else {
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }
    }
}
