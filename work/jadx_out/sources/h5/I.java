package h5;

import android.os.Build;
import f1.AbstractC1736a;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class I {

    /* renamed from: c, reason: collision with root package name */
    public static final I f21710c;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f21711a;

    /* renamed from: b, reason: collision with root package name */
    public final Constructor f21712b;

    static {
        I i6;
        boolean z5 = true;
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            if (Build.VERSION.SDK_INT < 24) {
                z5 = false;
            }
            i6 = new I(z5);
        } else {
            i6 = new I(true);
        }
        f21710c = i6;
    }

    public I(boolean z5) {
        this.f21711a = z5;
        Constructor constructor = null;
        if (z5) {
            try {
                constructor = AbstractC1736a.l().getDeclaredConstructor(Class.class, Integer.TYPE);
                constructor.setAccessible(true);
            } catch (NoClassDefFoundError | NoSuchMethodException unused) {
            }
        }
        this.f21712b = constructor;
    }

    public Executor a() {
        return null;
    }

    public Object b(Method method, Class cls, Object obj, Object... objArr) {
        MethodHandles.Lookup lookup;
        MethodHandle unreflectSpecial;
        MethodHandle bindTo;
        Object invokeWithArguments;
        Constructor constructor = this.f21712b;
        if (constructor == null) {
            lookup = MethodHandles.lookup();
        } else {
            lookup = AbstractC1736a.r(constructor.newInstance(cls, -1));
        }
        unreflectSpecial = lookup.unreflectSpecial(method, cls);
        bindTo = unreflectSpecial.bindTo(obj);
        invokeWithArguments = bindTo.invokeWithArguments(objArr);
        return invokeWithArguments;
    }
}
