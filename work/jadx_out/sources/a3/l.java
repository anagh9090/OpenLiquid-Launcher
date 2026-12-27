package a3;

import P4.C0104l;
import c3.AbstractC0230c;
import e3.C1732a;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class l extends j {
    public static final HashMap e;

    /* renamed from: b, reason: collision with root package name */
    public final Constructor f4641b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f4642c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f4643d;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(Byte.TYPE, (byte) 0);
        hashMap.put(Short.TYPE, (short) 0);
        hashMap.put(Integer.TYPE, 0);
        hashMap.put(Long.TYPE, 0L);
        hashMap.put(Float.TYPE, Float.valueOf(0.0f));
        hashMap.put(Double.TYPE, Double.valueOf(0.0d));
        hashMap.put(Character.TYPE, (char) 0);
        hashMap.put(Boolean.TYPE, Boolean.FALSE);
        e = hashMap;
    }

    public l(Class cls, LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        this.f4643d = new HashMap();
        com.bumptech.glide.d dVar = AbstractC0230c.f6734a;
        Constructor s4 = dVar.s(cls);
        this.f4641b = s4;
        AbstractC0230c.e(s4);
        String[] w5 = dVar.w(cls);
        for (int i6 = 0; i6 < w5.length; i6++) {
            this.f4643d.put(w5[i6], Integer.valueOf(i6));
        }
        Class<?>[] parameterTypes = this.f4641b.getParameterTypes();
        this.f4642c = new Object[parameterTypes.length];
        for (int i7 = 0; i7 < parameterTypes.length; i7++) {
            this.f4642c[i7] = e.get(parameterTypes[i7]);
        }
    }

    @Override // a3.j
    public final Object c() {
        return (Object[]) this.f4642c.clone();
    }

    @Override // a3.j
    public final Object d(Object obj) {
        Object[] objArr = (Object[]) obj;
        Constructor constructor = this.f4641b;
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException e4) {
            com.bumptech.glide.d dVar = AbstractC0230c.f6734a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e4);
        } catch (IllegalArgumentException e6) {
            e = e6;
            throw new RuntimeException("Failed to invoke constructor '" + AbstractC0230c.b(constructor) + "' with args " + Arrays.toString(objArr), e);
        } catch (InstantiationException e7) {
            e = e7;
            throw new RuntimeException("Failed to invoke constructor '" + AbstractC0230c.b(constructor) + "' with args " + Arrays.toString(objArr), e);
        } catch (InvocationTargetException e8) {
            throw new RuntimeException("Failed to invoke constructor '" + AbstractC0230c.b(constructor) + "' with args " + Arrays.toString(objArr), e8.getCause());
        }
    }

    @Override // a3.j
    public final void e(Object obj, C1732a c1732a, C0171i c0171i) {
        Object[] objArr = (Object[]) obj;
        HashMap hashMap = this.f4643d;
        String str = c0171i.f4631c;
        Integer num = (Integer) hashMap.get(str);
        if (num != null) {
            int intValue = num.intValue();
            Object a6 = c0171i.f4634h.a(c1732a);
            if (a6 == null && c0171i.f4637k) {
                StringBuilder p5 = AbstractC1854a.p("null is not allowed as value for record component '", str, "' of primitive type; at path ");
                p5.append(c1732a.z(false));
                throw new C0104l(p5.toString(), 2);
            }
            objArr[intValue] = a6;
            return;
        }
        throw new IllegalStateException("Could not find the index in the constructor '" + AbstractC0230c.b(this.f4641b) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
    }
}
