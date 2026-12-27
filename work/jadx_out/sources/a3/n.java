package a3;

import P4.C0104l;
import c3.AbstractC0230c;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class n implements X2.k {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f4648k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f4649l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f4650m;

    public /* synthetic */ n(Class cls, X2.j jVar, int i6) {
        this.f4648k = i6;
        this.f4649l = cls;
        this.f4650m = jVar;
    }

    @Override // X2.k
    public final X2.j a(D1.m mVar, TypeToken typeToken) {
        switch (this.f4648k) {
            case 0:
                if (typeToken.getRawType() == ((Class) this.f4649l)) {
                    return (X2.j) this.f4650m;
                }
                return null;
            case 1:
                Class<?> rawType = typeToken.getRawType();
                if (!((Class) this.f4649l).isAssignableFrom(rawType)) {
                    return null;
                }
                return new C0164b(this, rawType);
            default:
                Class rawType2 = typeToken.getRawType();
                if (!Object.class.isAssignableFrom(rawType2)) {
                    return null;
                }
                List list = Collections.EMPTY_LIST;
                Z2.d.e();
                if (AbstractC0230c.f6734a.H(rawType2)) {
                    return new l(rawType2, b(mVar, typeToken, rawType2, true));
                }
                return new k(((P2.e) this.f4649l).i(typeToken), b(mVar, typeToken, rawType2, false));
        }
    }

    public LinkedHashMap b(D1.m mVar, TypeToken typeToken, Class cls, boolean z5) {
        Method method;
        Field[] fieldArr;
        List list;
        int i6;
        int i7;
        C0171i c0171i;
        boolean z6;
        int i8;
        Method method2;
        boolean z7;
        X2.j jVar;
        boolean z8;
        n nVar = this;
        D1.m mVar2 = mVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls.isInterface()) {
            TypeToken typeToken2 = typeToken;
            Class cls2 = cls;
            while (cls2 != Object.class) {
                Field[] declaredFields = cls2.getDeclaredFields();
                if (cls2 != cls && declaredFields.length > 0) {
                    List list2 = Collections.EMPTY_LIST;
                    Z2.d.e();
                }
                int length = declaredFields.length;
                boolean z9 = false;
                int i9 = 0;
                while (i9 < length) {
                    int i10 = length;
                    Field field = declaredFields[i9];
                    boolean c6 = nVar.c(field, true);
                    boolean c7 = nVar.c(field, z9);
                    if (!c6 && !c7) {
                        fieldArr = declaredFields;
                        i6 = i9;
                        i7 = i10;
                    } else {
                        if (z5) {
                            if (Modifier.isStatic(field.getModifiers())) {
                                method = null;
                                c7 = false;
                            } else {
                                method = AbstractC0230c.f6734a.r(cls2, field);
                                AbstractC0230c.e(method);
                                if (method.getAnnotation(Y2.b.class) != null && field.getAnnotation(Y2.b.class) == null) {
                                    throw new C0104l(AbstractC1854a.o("@SerializedName on ", AbstractC0230c.d(method, z9), " is not supported"), 2);
                                }
                            }
                        } else {
                            method = null;
                        }
                        if (method == null) {
                            AbstractC0230c.e(field);
                        }
                        fieldArr = declaredFields;
                        Type h6 = Z2.d.h(typeToken2.getType(), cls2, field.getGenericType(), new HashMap());
                        Y2.b bVar = (Y2.b) field.getAnnotation(Y2.b.class);
                        if (bVar == null) {
                            list = Collections.singletonList(field.getName());
                        } else {
                            String value = bVar.value();
                            String[] alternate = bVar.alternate();
                            if (alternate.length == 0) {
                                list = Collections.singletonList(value);
                            } else {
                                ArrayList arrayList = new ArrayList(alternate.length + 1);
                                arrayList.add(value);
                                Collections.addAll(arrayList, alternate);
                                list = arrayList;
                            }
                        }
                        int size = list.size();
                        C0171i c0171i2 = null;
                        int i11 = 0;
                        while (i11 < size) {
                            String str = (String) list.get(i11);
                            if (i11 != 0) {
                                c6 = false;
                            }
                            int i12 = i9;
                            boolean z10 = c7;
                            TypeToken<?> typeToken3 = TypeToken.get(h6);
                            Class<? super Object> rawType = typeToken3.getRawType();
                            if (rawType != null && rawType.isPrimitive()) {
                                c0171i = c0171i2;
                                z6 = true;
                            } else {
                                c0171i = c0171i2;
                                z6 = false;
                            }
                            int modifiers = field.getModifiers();
                            if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) {
                                i8 = i10;
                                method2 = method;
                                z7 = true;
                            } else {
                                i8 = i10;
                                method2 = method;
                                z7 = false;
                            }
                            List list3 = list;
                            Y2.a aVar = (Y2.a) field.getAnnotation(Y2.a.class);
                            if (aVar != null) {
                                jVar = C0165c.b((P2.e) nVar.f4649l, mVar2, typeToken3, aVar);
                            } else {
                                jVar = null;
                            }
                            int i13 = i11;
                            if (jVar != null) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            if (jVar == null) {
                                jVar = mVar2.e(typeToken3);
                            }
                            C0171i c0171i3 = c0171i;
                            int i14 = size;
                            boolean z11 = c6;
                            c0171i2 = (C0171i) linkedHashMap.put(str, new C0171i(str, field, z11, z10, method2, z8, jVar, mVar2, typeToken3, z6, z7));
                            if (c0171i3 != null) {
                                c0171i2 = c0171i3;
                            }
                            i11 = i13 + 1;
                            nVar = this;
                            mVar2 = mVar;
                            c6 = z11;
                            c7 = z10;
                            method = method2;
                            i9 = i12;
                            size = i14;
                            i10 = i8;
                            list = list3;
                        }
                        i6 = i9;
                        i7 = i10;
                        C0171i c0171i4 = c0171i2;
                        if (c0171i4 != null) {
                            throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + c0171i4.f4629a + "'; conflict is caused by fields " + AbstractC0230c.c(c0171i4.f4630b) + " and " + AbstractC0230c.c(field));
                        }
                    }
                    i9 = i6 + 1;
                    nVar = this;
                    mVar2 = mVar;
                    declaredFields = fieldArr;
                    length = i7;
                    z9 = false;
                }
                typeToken2 = TypeToken.get(Z2.d.h(typeToken2.getType(), cls2, cls2.getGenericSuperclass(), new HashMap()));
                cls2 = typeToken2.getRawType();
                nVar = this;
                mVar2 = mVar;
            }
        }
        return linkedHashMap;
    }

    public boolean c(Field field, boolean z5) {
        List list;
        Class<?> type = field.getType();
        Z2.g gVar = (Z2.g) this.f4650m;
        gVar.getClass();
        if (!Z2.g.d(type)) {
            gVar.b(z5);
            if ((field.getModifiers() & 136) == 0 && !field.isSynthetic() && !Z2.g.d(field.getType())) {
                if (z5) {
                    list = gVar.f4348k;
                } else {
                    list = gVar.f4349l;
                }
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    if (it.hasNext()) {
                        throw AbstractC1854a.m(it);
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public String toString() {
        switch (this.f4648k) {
            case 0:
                return "Factory[type=" + ((Class) this.f4649l).getName() + ",adapter=" + ((X2.j) this.f4650m) + "]";
            case 1:
                return "Factory[typeHierarchy=" + ((Class) this.f4649l).getName() + ",adapter=" + ((X2.j) this.f4650m) + "]";
            default:
                return super.toString();
        }
    }

    public n(P2.e eVar, Z2.g gVar, C0165c c0165c) {
        this.f4648k = 2;
        List list = Collections.EMPTY_LIST;
        this.f4649l = eVar;
        this.f4650m = gVar;
    }
}
