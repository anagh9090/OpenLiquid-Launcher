package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0200c {

    /* renamed from: c, reason: collision with root package name */
    public static final C0200c f6277c = new C0200c();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f6278a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f6279b = new HashMap();

    public static void b(HashMap hashMap, C0199b c0199b, EnumC0209l enumC0209l, Class cls) {
        EnumC0209l enumC0209l2 = (EnumC0209l) hashMap.get(c0199b);
        if (enumC0209l2 != null && enumC0209l != enumC0209l2) {
            throw new IllegalArgumentException("Method " + c0199b.f6276b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC0209l2 + ", new value " + enumC0209l);
        }
        if (enumC0209l2 == null) {
            hashMap.put(c0199b, enumC0209l);
        }
    }

    public final C0198a a(Class cls, Method[] methodArr) {
        int i6;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.f6278a;
        if (superclass != null) {
            C0198a c0198a = (C0198a) hashMap2.get(superclass);
            if (c0198a == null) {
                c0198a = a(superclass, null);
            }
            hashMap.putAll(c0198a.f6274b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C0198a c0198a2 = (C0198a) hashMap2.get(cls2);
            if (c0198a2 == null) {
                c0198a2 = a(cls2, null);
            }
            for (Map.Entry entry : c0198a2.f6274b.entrySet()) {
                b(hashMap, (C0199b) entry.getKey(), (EnumC0209l) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z5 = false;
        for (Method method : methodArr) {
            y yVar = (y) method.getAnnotation(y.class);
            if (yVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (r.class.isAssignableFrom(parameterTypes[0])) {
                        i6 = 1;
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                } else {
                    i6 = 0;
                }
                EnumC0209l value = yVar.value();
                if (parameterTypes.length > 1) {
                    if (EnumC0209l.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == EnumC0209l.ON_ANY) {
                            i6 = 2;
                        } else {
                            throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                        }
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new C0199b(i6, method), value, cls);
                    z5 = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        C0198a c0198a3 = new C0198a(hashMap);
        hashMap2.put(cls, c0198a3);
        this.f6279b.put(cls, Boolean.valueOf(z5));
        return c0198a3;
    }
}
