package androidx.lifecycle;

import com.google.android.gms.internal.ads.Up;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f6297a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f6298b = new HashMap();

    public static void a(Constructor constructor, q qVar) {
        try {
            I4.d.d(constructor.newInstance(qVar), "{\n            constructo…tance(`object`)\n        }");
            throw new ClassCastException();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e4) {
            throw new RuntimeException(e4);
        } catch (InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }

    public static final String b(String str) {
        StringBuilder sb = new StringBuilder();
        int i6 = 0;
        int indexOf = str.indexOf(".", 0);
        if (indexOf >= 0) {
            int length = str.length();
            if (length >= 0) {
                StringBuilder sb2 = new StringBuilder(length);
                do {
                    sb2.append((CharSequence) str, i6, indexOf);
                    sb2.append("_");
                    i6 = indexOf + 1;
                    if (indexOf >= str.length()) {
                        break;
                    }
                    indexOf = str.indexOf(".", i6);
                } while (indexOf > 0);
                sb2.append((CharSequence) str, i6, str.length());
                str = sb2.toString();
                I4.d.d(str, "toString(...)");
            } else {
                throw new OutOfMemoryError();
            }
        }
        return Up.q(sb, str, "_LifecycleAdapter");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int c(Class cls) {
        Constructor constructor;
        boolean z5;
        boolean z6;
        boolean z7;
        String str;
        int i6 = 1;
        HashMap hashMap = f6297a;
        Integer num = (Integer) hashMap.get(cls);
        if (num != null) {
            return num.intValue();
        }
        if (cls.getCanonicalName() != null) {
            ArrayList arrayList = null;
            try {
                Package r42 = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                if (r42 != null) {
                    str = r42.getName();
                } else {
                    str = "";
                }
                I4.d.d(str, "fullPackage");
                if (str.length() != 0) {
                    I4.d.d(canonicalName, "name");
                    canonicalName = canonicalName.substring(str.length() + 1);
                    I4.d.d(canonicalName, "this as java.lang.String).substring(startIndex)");
                }
                I4.d.d(canonicalName, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
                String b2 = b(canonicalName);
                if (str.length() != 0) {
                    b2 = str + '.' + b2;
                }
                constructor = Class.forName(b2).getDeclaredConstructor(cls);
                if (!constructor.isAccessible()) {
                    constructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                constructor = null;
            } catch (NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
            HashMap hashMap2 = f6298b;
            if (constructor != null) {
                List singletonList = Collections.singletonList(constructor);
                I4.d.d(singletonList, "singletonList(...)");
                hashMap2.put(cls, singletonList);
            } else {
                C0200c c0200c = C0200c.f6277c;
                HashMap hashMap3 = c0200c.f6279b;
                Boolean bool = (Boolean) hashMap3.get(cls);
                if (bool != null) {
                    z5 = bool.booleanValue();
                } else {
                    try {
                        Method[] declaredMethods = cls.getDeclaredMethods();
                        int length = declaredMethods.length;
                        int i7 = 0;
                        while (true) {
                            if (i7 < length) {
                                if (((y) declaredMethods[i7].getAnnotation(y.class)) != null) {
                                    c0200c.a(cls, declaredMethods);
                                    z5 = true;
                                    break;
                                }
                                i7++;
                            } else {
                                hashMap3.put(cls, Boolean.FALSE);
                                z5 = false;
                                break;
                            }
                        }
                    } catch (NoClassDefFoundError e4) {
                        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e4);
                    }
                }
                if (!z5) {
                    Class superclass = cls.getSuperclass();
                    if (superclass != null && q.class.isAssignableFrom(superclass)) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        I4.d.d(superclass, "superclass");
                        if (c(superclass) != 1) {
                            Object obj = hashMap2.get(superclass);
                            I4.d.b(obj);
                            arrayList = new ArrayList((Collection) obj);
                        }
                    }
                    Class<?>[] interfaces = cls.getInterfaces();
                    I4.d.d(interfaces, "klass.interfaces");
                    int length2 = interfaces.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 < length2) {
                            Class<?> cls2 = interfaces[i8];
                            if (cls2 != null && q.class.isAssignableFrom(cls2)) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (z7) {
                                I4.d.d(cls2, "intrface");
                                if (c(cls2) == 1) {
                                    break;
                                }
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Object obj2 = hashMap2.get(cls2);
                                I4.d.b(obj2);
                                arrayList.addAll((Collection) obj2);
                            }
                            i8++;
                        } else if (arrayList != null) {
                            hashMap2.put(cls, arrayList);
                        }
                    }
                }
            }
            i6 = 2;
        }
        hashMap.put(cls, Integer.valueOf(i6));
        return i6;
    }
}
