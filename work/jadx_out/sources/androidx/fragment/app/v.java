package androidx.fragment.app;

import P4.C0104l;
import java.lang.reflect.InvocationTargetException;
import k0.AbstractC1854a;
import r.C2044j;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: b, reason: collision with root package name */
    public static final C2044j f6230b = new C2044j(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B f6231a;

    public v(B b2) {
        this.f6231a = b2;
    }

    public static Class b(ClassLoader classLoader, String str) {
        C2044j c2044j = f6230b;
        C2044j c2044j2 = (C2044j) c2044j.get(classLoader);
        if (c2044j2 == null) {
            c2044j2 = new C2044j(0);
            c2044j.put(classLoader, c2044j2);
        }
        Class cls = (Class) c2044j2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            c2044j2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new C0104l(3, AbstractC1854a.o("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e4) {
            throw new C0104l(3, AbstractC1854a.o("Unable to instantiate fragment ", str, ": make sure class name exists"), e4);
        }
    }

    public final o a(String str) {
        try {
            return (o) c(this.f6231a.f6019n.f6214l.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new C0104l(3, AbstractC1854a.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e4) {
            throw new C0104l(3, AbstractC1854a.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e4);
        } catch (NoSuchMethodException e6) {
            throw new C0104l(3, AbstractC1854a.o("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e6);
        } catch (InvocationTargetException e7) {
            throw new C0104l(3, AbstractC1854a.o("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e7);
        }
    }
}
