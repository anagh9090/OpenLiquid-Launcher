package h5;

import T4.InterfaceC0124e;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.util.Map;
import k0.AbstractC1854a;
import y4.InterfaceC2257c;

/* renamed from: h5.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1809m {

    /* renamed from: a, reason: collision with root package name */
    public final L f21783a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0124e f21784b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1806j f21785c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f21786d;
    public final InterfaceC1801e e;

    public C1809m(L l2, InterfaceC0124e interfaceC0124e, InterfaceC1806j interfaceC1806j, InterfaceC1801e interfaceC1801e, int i6) {
        this.f21786d = i6;
        this.f21783a = l2;
        this.f21784b = interfaceC0124e;
        this.f21785c = interfaceC1806j;
        this.e = interfaceC1801e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x01ed, code lost:
    
        throw h5.U.k(r10, r9, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x0888, code lost:
    
        throw h5.U.k(r10, r9, "@Body parameters cannot be used with form or multi-part encoding.", new java.lang.Object[0]);
     */
    /* JADX WARN: Removed duplicated region for block: B:140:0x08e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1809m a(A1.p pVar, Method method) {
        Method method2;
        Type genericReturnType;
        boolean z5;
        boolean z6;
        U u4;
        Annotation[][] annotationArr;
        int i6;
        int i7;
        U[] uArr;
        boolean z7;
        String str;
        U u5;
        U c6;
        w wVar;
        U e;
        String str2;
        int i8 = -1;
        K k5 = new K(pVar, method);
        Annotation[] annotationArr2 = k5.f21728c;
        int length = annotationArr2.length;
        int i9 = 0;
        loop0: while (true) {
            method2 = k5.f21727b;
            String str3 = "HEAD";
            if (i9 < length) {
                Annotation annotation = annotationArr2[i9];
                if (annotation instanceof j5.b) {
                    k5.b("DELETE", ((j5.b) annotation).value(), false);
                } else if (annotation instanceof j5.f) {
                    k5.b("GET", ((j5.f) annotation).value(), false);
                } else if (annotation instanceof j5.g) {
                    k5.b("HEAD", ((j5.g) annotation).value(), false);
                } else if (annotation instanceof j5.n) {
                    k5.b("PATCH", ((j5.n) annotation).value(), true);
                } else if (annotation instanceof j5.o) {
                    k5.b("POST", ((j5.o) annotation).value(), true);
                } else if (annotation instanceof j5.p) {
                    k5.b("PUT", ((j5.p) annotation).value(), true);
                } else if (annotation instanceof j5.m) {
                    k5.b("OPTIONS", ((j5.m) annotation).value(), false);
                } else if (annotation instanceof j5.h) {
                    j5.h hVar = (j5.h) annotation;
                    k5.b(hVar.method(), hVar.path(), hVar.hasBody());
                } else {
                    if (annotation instanceof j5.k) {
                        String[] value = ((j5.k) annotation).value();
                        if (value.length != 0) {
                            T4.o oVar = new T4.o(0);
                            int length2 = value.length;
                            int i10 = 0;
                            while (i10 < length2) {
                                str2 = value[i10];
                                int indexOf = str2.indexOf(58);
                                if (indexOf == i8 || indexOf == 0 || indexOf == str2.length() - 1) {
                                    break loop0;
                                }
                                String substring = str2.substring(0, indexOf);
                                String trim = str2.substring(indexOf + 1).trim();
                                if ("Content-Type".equalsIgnoreCase(substring)) {
                                    try {
                                        k5.f21743t = T4.t.a(trim);
                                    } catch (IllegalArgumentException e4) {
                                        throw U.j(method2, e4, "Malformed content type: %s", trim);
                                    }
                                } else {
                                    T4.p.a(substring);
                                    T4.p.b(trim, substring);
                                    oVar.a(substring, trim);
                                }
                                i10++;
                                i8 = -1;
                            }
                            k5.f21742s = new T4.p(oVar);
                        } else {
                            throw U.j(method2, null, "@Headers annotation is empty.", new Object[0]);
                        }
                    } else if (annotation instanceof j5.l) {
                        if (!k5.f21739p) {
                            k5.f21740q = true;
                        } else {
                            throw U.j(method2, null, "Only one encoding annotation is allowed.", new Object[0]);
                        }
                    } else if (!(annotation instanceof j5.e)) {
                        continue;
                    } else if (!k5.f21740q) {
                        k5.f21739p = true;
                    } else {
                        throw U.j(method2, null, "Only one encoding annotation is allowed.", new Object[0]);
                    }
                    i9++;
                    i8 = -1;
                }
                i9++;
                i8 = -1;
            } else {
                if (k5.f21737n != null) {
                    if (!k5.f21738o) {
                        if (!k5.f21740q) {
                            if (k5.f21739p) {
                                throw U.j(method2, null, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                            }
                        } else {
                            throw U.j(method2, null, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                        }
                    }
                    Annotation[][] annotationArr3 = k5.f21729d;
                    int length3 = annotationArr3.length;
                    k5.f21745v = new U[length3];
                    int i11 = length3 - 1;
                    int i12 = 0;
                    loop2: while (i12 < length3) {
                        U[] uArr2 = k5.f21745v;
                        Type type = k5.e[i12];
                        Annotation[] annotationArr4 = annotationArr3[i12];
                        if (i12 == i11) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (annotationArr4 != null) {
                            int length4 = annotationArr4.length;
                            int i13 = 0;
                            u4 = null;
                            while (true) {
                                annotationArr = annotationArr3;
                                if (i13 >= length4) {
                                    break;
                                }
                                Annotation annotation2 = annotationArr4[i13];
                                int i14 = length3;
                                int i15 = length4;
                                if (annotation2 instanceof j5.y) {
                                    k5.c(i12, type);
                                    if (!k5.f21736m) {
                                        if (!k5.f21732i) {
                                            if (!k5.f21733j) {
                                                if (!k5.f21734k) {
                                                    if (!k5.f21735l) {
                                                        if (k5.f21741r == null) {
                                                            k5.f21736m = true;
                                                            if (type == T4.r.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                                                                u5 = new B(method2, i12, 2);
                                                                i6 = i13;
                                                            }
                                                        } else {
                                                            throw U.k(method2, i12, "@Url cannot be used with @%s URL", k5.f21737n);
                                                        }
                                                    } else {
                                                        throw U.k(method2, i12, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                                                    }
                                                } else {
                                                    throw U.k(method2, i12, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                                                }
                                            } else {
                                                throw U.k(method2, i12, "A @Url parameter must not come after a @Query.", new Object[0]);
                                            }
                                        } else {
                                            throw U.k(method2, i12, "@Path parameters may not be used with @Url.", new Object[0]);
                                        }
                                    } else {
                                        throw U.k(method2, i12, "Multiple @Url method annotations found.", new Object[0]);
                                    }
                                } else {
                                    i6 = i13;
                                    boolean z8 = annotation2 instanceof j5.s;
                                    A1.p pVar2 = k5.f21726a;
                                    if (z8) {
                                        k5.c(i12, type);
                                        if (!k5.f21733j) {
                                            if (!k5.f21734k) {
                                                if (!k5.f21735l) {
                                                    if (!k5.f21736m) {
                                                        if (k5.f21741r != null) {
                                                            k5.f21732i = true;
                                                            j5.s sVar = (j5.s) annotation2;
                                                            String value2 = sVar.value();
                                                            if (K.f21725y.matcher(value2).matches()) {
                                                                if (k5.f21744u.contains(value2)) {
                                                                    pVar2.k(type, annotationArr4);
                                                                    u5 = new D(method2, i12, value2, sVar.encoded());
                                                                } else {
                                                                    throw U.k(method2, i12, "URL \"%s\" does not contain \"{%s}\".", k5.f21741r, value2);
                                                                }
                                                            } else {
                                                                throw U.k(method2, i12, "@Path parameter name must match %s. Found: %s", K.f21724x.pattern(), value2);
                                                            }
                                                        } else {
                                                            throw U.k(method2, i12, "@Path can only be used with relative url on @%s", k5.f21737n);
                                                        }
                                                    } else {
                                                        throw U.k(method2, i12, "@Path parameters may not be used with @Url.", new Object[0]);
                                                    }
                                                } else {
                                                    throw U.k(method2, i12, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                                                }
                                            } else {
                                                throw U.k(method2, i12, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                                            }
                                        } else {
                                            throw U.k(method2, i12, "A @Path parameter must not come after a @Query.", new Object[0]);
                                        }
                                    } else {
                                        i7 = i11;
                                        uArr = uArr2;
                                        if (annotation2 instanceof j5.t) {
                                            k5.c(i12, type);
                                            j5.t tVar = (j5.t) annotation2;
                                            String value3 = tVar.value();
                                            boolean encoded = tVar.encoded();
                                            z7 = z6;
                                            Class f6 = U.f(type);
                                            k5.f21733j = true;
                                            if (Iterable.class.isAssignableFrom(f6)) {
                                                if (type instanceof ParameterizedType) {
                                                    pVar2.k(U.e(0, (ParameterizedType) type), annotationArr4);
                                                    u5 = new w(new y(1, value3, encoded), 0);
                                                } else {
                                                    throw U.k(method2, i12, f6.getSimpleName() + " must include generic type (e.g., " + f6.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                            } else if (f6.isArray()) {
                                                pVar2.k(K.a(f6.getComponentType()), annotationArr4);
                                                e = new w(new y(1, value3, encoded), 1);
                                                u5 = e;
                                            } else {
                                                pVar2.k(type, annotationArr4);
                                                u5 = new y(1, value3, encoded);
                                            }
                                            str = str3;
                                        } else {
                                            z7 = z6;
                                            if (annotation2 instanceof j5.v) {
                                                k5.c(i12, type);
                                                boolean encoded2 = ((j5.v) annotation2).encoded();
                                                Class f7 = U.f(type);
                                                k5.f21734k = true;
                                                if (Iterable.class.isAssignableFrom(f7)) {
                                                    if (type instanceof ParameterizedType) {
                                                        pVar2.k(U.e(0, (ParameterizedType) type), annotationArr4);
                                                        u5 = new w(new E(encoded2), 0);
                                                    } else {
                                                        throw U.k(method2, i12, f7.getSimpleName() + " must include generic type (e.g., " + f7.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                } else if (f7.isArray()) {
                                                    pVar2.k(K.a(f7.getComponentType()), annotationArr4);
                                                    u5 = new w(new E(encoded2), 1);
                                                } else {
                                                    pVar2.k(type, annotationArr4);
                                                    e = new E(encoded2);
                                                    u5 = e;
                                                }
                                            } else if (annotation2 instanceof j5.u) {
                                                k5.c(i12, type);
                                                Class f8 = U.f(type);
                                                k5.f21735l = true;
                                                if (Map.class.isAssignableFrom(f8)) {
                                                    Type g = U.g(type, f8);
                                                    if (g instanceof ParameterizedType) {
                                                        ParameterizedType parameterizedType = (ParameterizedType) g;
                                                        Type e6 = U.e(0, parameterizedType);
                                                        if (String.class == e6) {
                                                            pVar2.k(U.e(1, parameterizedType), annotationArr4);
                                                            u5 = new z(method2, i12, ((j5.u) annotation2).encoded(), 1);
                                                        } else {
                                                            throw U.k(method2, i12, "@QueryMap keys must be of type String: " + e6, new Object[0]);
                                                        }
                                                    } else {
                                                        throw U.k(method2, i12, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                } else {
                                                    throw U.k(method2, i12, "@QueryMap parameter type must be Map.", new Object[0]);
                                                }
                                            } else {
                                                str = str3;
                                                if (annotation2 instanceof j5.i) {
                                                    k5.c(i12, type);
                                                    String value4 = ((j5.i) annotation2).value();
                                                    Class f9 = U.f(type);
                                                    if (Iterable.class.isAssignableFrom(f9)) {
                                                        if (type instanceof ParameterizedType) {
                                                            pVar2.k(U.e(0, (ParameterizedType) type), annotationArr4);
                                                            u5 = new w(new A(value4), 0);
                                                        } else {
                                                            throw U.k(method2, i12, f9.getSimpleName() + " must include generic type (e.g., " + f9.getSimpleName() + "<String>)", new Object[0]);
                                                        }
                                                    } else if (f9.isArray()) {
                                                        pVar2.k(K.a(f9.getComponentType()), annotationArr4);
                                                        u5 = new w(new A(value4), 1);
                                                    } else {
                                                        pVar2.k(type, annotationArr4);
                                                        c6 = new A(value4);
                                                        u5 = c6;
                                                    }
                                                } else if (annotation2 instanceof j5.j) {
                                                    if (type == T4.p.class) {
                                                        u5 = new B(method2, i12, 1);
                                                    } else {
                                                        k5.c(i12, type);
                                                        Class f10 = U.f(type);
                                                        if (Map.class.isAssignableFrom(f10)) {
                                                            Type g5 = U.g(type, f10);
                                                            if (g5 instanceof ParameterizedType) {
                                                                ParameterizedType parameterizedType2 = (ParameterizedType) g5;
                                                                Type e7 = U.e(0, parameterizedType2);
                                                                if (String.class == e7) {
                                                                    pVar2.k(U.e(1, parameterizedType2), annotationArr4);
                                                                    u5 = new B(method2, i12, 0);
                                                                } else {
                                                                    throw U.k(method2, i12, "@HeaderMap keys must be of type String: " + e7, new Object[0]);
                                                                }
                                                            } else {
                                                                throw U.k(method2, i12, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                            }
                                                        } else {
                                                            throw U.k(method2, i12, "@HeaderMap parameter type must be Map.", new Object[0]);
                                                        }
                                                    }
                                                } else if (annotation2 instanceof j5.c) {
                                                    k5.c(i12, type);
                                                    if (k5.f21739p) {
                                                        j5.c cVar = (j5.c) annotation2;
                                                        String value5 = cVar.value();
                                                        boolean encoded3 = cVar.encoded();
                                                        k5.f21730f = true;
                                                        Class f11 = U.f(type);
                                                        if (Iterable.class.isAssignableFrom(f11)) {
                                                            if (type instanceof ParameterizedType) {
                                                                pVar2.k(U.e(0, (ParameterizedType) type), annotationArr4);
                                                                u5 = new w(new y(0, value5, encoded3), 0);
                                                            } else {
                                                                throw U.k(method2, i12, f11.getSimpleName() + " must include generic type (e.g., " + f11.getSimpleName() + "<String>)", new Object[0]);
                                                            }
                                                        } else if (f11.isArray()) {
                                                            pVar2.k(K.a(f11.getComponentType()), annotationArr4);
                                                            u5 = new w(new y(0, value5, encoded3), 1);
                                                        } else {
                                                            pVar2.k(type, annotationArr4);
                                                            u5 = new y(0, value5, encoded3);
                                                        }
                                                    } else {
                                                        throw U.k(method2, i12, "@Field parameters can only be used with form encoding.", new Object[0]);
                                                    }
                                                } else if (annotation2 instanceof j5.d) {
                                                    k5.c(i12, type);
                                                    if (k5.f21739p) {
                                                        Class f12 = U.f(type);
                                                        if (Map.class.isAssignableFrom(f12)) {
                                                            Type g6 = U.g(type, f12);
                                                            if (g6 instanceof ParameterizedType) {
                                                                ParameterizedType parameterizedType3 = (ParameterizedType) g6;
                                                                Type e8 = U.e(0, parameterizedType3);
                                                                if (String.class == e8) {
                                                                    pVar2.k(U.e(1, parameterizedType3), annotationArr4);
                                                                    k5.f21730f = true;
                                                                    u5 = new z(method2, i12, ((j5.d) annotation2).encoded(), 0);
                                                                } else {
                                                                    throw U.k(method2, i12, "@FieldMap keys must be of type String: " + e8, new Object[0]);
                                                                }
                                                            } else {
                                                                throw U.k(method2, i12, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                            }
                                                        } else {
                                                            throw U.k(method2, i12, "@FieldMap parameter type must be Map.", new Object[0]);
                                                        }
                                                    } else {
                                                        throw U.k(method2, i12, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                                    }
                                                } else if (annotation2 instanceof j5.q) {
                                                    k5.c(i12, type);
                                                    if (k5.f21740q) {
                                                        j5.q qVar = (j5.q) annotation2;
                                                        k5.g = true;
                                                        String value6 = qVar.value();
                                                        Class f13 = U.f(type);
                                                        if (value6.isEmpty()) {
                                                            boolean isAssignableFrom = Iterable.class.isAssignableFrom(f13);
                                                            c6 = F.f21708b;
                                                            if (isAssignableFrom) {
                                                                if (type instanceof ParameterizedType) {
                                                                    if (T4.u.class.isAssignableFrom(U.f(U.e(0, (ParameterizedType) type)))) {
                                                                        u5 = new w(c6, 0);
                                                                    } else {
                                                                        throw U.k(method2, i12, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                                    }
                                                                } else {
                                                                    throw U.k(method2, i12, f13.getSimpleName() + " must include generic type (e.g., " + f13.getSimpleName() + "<String>)", new Object[0]);
                                                                }
                                                            } else if (f13.isArray()) {
                                                                if (T4.u.class.isAssignableFrom(f13.getComponentType())) {
                                                                    u5 = new w(c6, 1);
                                                                } else {
                                                                    throw U.k(method2, i12, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                                }
                                                            } else {
                                                                if (!T4.u.class.isAssignableFrom(f13)) {
                                                                    throw U.k(method2, i12, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                                }
                                                                u5 = c6;
                                                            }
                                                        } else {
                                                            T4.p f14 = T4.p.f("Content-Disposition", AbstractC1854a.o("form-data; name=\"", value6, "\""), "Content-Transfer-Encoding", qVar.encoding());
                                                            if (Iterable.class.isAssignableFrom(f13)) {
                                                                if (type instanceof ParameterizedType) {
                                                                    Type e9 = U.e(0, (ParameterizedType) type);
                                                                    if (!T4.u.class.isAssignableFrom(U.f(e9))) {
                                                                        wVar = new w(new C(method2, i12, f14, pVar2.h(e9, annotationArr4, annotationArr2)), 0);
                                                                    } else {
                                                                        throw U.k(method2, i12, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                                    }
                                                                } else {
                                                                    throw U.k(method2, i12, f13.getSimpleName() + " must include generic type (e.g., " + f13.getSimpleName() + "<String>)", new Object[0]);
                                                                }
                                                            } else if (f13.isArray()) {
                                                                Class a6 = K.a(f13.getComponentType());
                                                                if (!T4.u.class.isAssignableFrom(a6)) {
                                                                    wVar = new w(new C(method2, i12, f14, pVar2.h(a6, annotationArr4, annotationArr2)), 1);
                                                                } else {
                                                                    throw U.k(method2, i12, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                                }
                                                            } else if (!T4.u.class.isAssignableFrom(f13)) {
                                                                c6 = new C(method2, i12, f14, pVar2.h(type, annotationArr4, annotationArr2));
                                                                u5 = c6;
                                                            } else {
                                                                throw U.k(method2, i12, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                            }
                                                            u5 = wVar;
                                                        }
                                                    } else {
                                                        throw U.k(method2, i12, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                                    }
                                                } else if (annotation2 instanceof j5.r) {
                                                    k5.c(i12, type);
                                                    if (k5.f21740q) {
                                                        k5.g = true;
                                                        Class f15 = U.f(type);
                                                        if (Map.class.isAssignableFrom(f15)) {
                                                            Type g7 = U.g(type, f15);
                                                            if (g7 instanceof ParameterizedType) {
                                                                ParameterizedType parameterizedType4 = (ParameterizedType) g7;
                                                                Type e10 = U.e(0, parameterizedType4);
                                                                if (String.class == e10) {
                                                                    Type e11 = U.e(1, parameterizedType4);
                                                                    if (!T4.u.class.isAssignableFrom(U.f(e11))) {
                                                                        u5 = new C(method2, i12, pVar2.h(e11, annotationArr4, annotationArr2), ((j5.r) annotation2).encoding());
                                                                    } else {
                                                                        throw U.k(method2, i12, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                                                    }
                                                                } else {
                                                                    throw U.k(method2, i12, "@PartMap keys must be of type String: " + e10, new Object[0]);
                                                                }
                                                            } else {
                                                                throw U.k(method2, i12, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                            }
                                                        } else {
                                                            throw U.k(method2, i12, "@PartMap parameter type must be Map.", new Object[0]);
                                                        }
                                                    } else {
                                                        throw U.k(method2, i12, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                                    }
                                                } else if (annotation2 instanceof j5.a) {
                                                    k5.c(i12, type);
                                                    if (k5.f21739p || k5.f21740q) {
                                                        break loop2;
                                                    }
                                                    if (!k5.f21731h) {
                                                        try {
                                                            InterfaceC1806j h6 = pVar2.h(type, annotationArr4, annotationArr2);
                                                            k5.f21731h = true;
                                                            u5 = new x(method2, i12, h6);
                                                        } catch (RuntimeException e12) {
                                                            throw U.l(method2, e12, i12, "Unable to create @Body converter for %s", type);
                                                        }
                                                    } else {
                                                        throw U.k(method2, i12, "Multiple @Body method annotations found.", new Object[0]);
                                                    }
                                                } else if (annotation2 instanceof j5.x) {
                                                    k5.c(i12, type);
                                                    Class f16 = U.f(type);
                                                    for (int i16 = i12 - 1; i16 >= 0; i16--) {
                                                        U u6 = k5.f21745v[i16];
                                                        if ((u6 instanceof G) && ((G) u6).f21709b.equals(f16)) {
                                                            throw U.k(method2, i12, "@Tag type " + f16.getName() + " is duplicate of parameter #" + (i16 + 1) + " and would always overwrite its value.", new Object[0]);
                                                        }
                                                    }
                                                    u5 = new G(f16);
                                                } else {
                                                    u5 = null;
                                                }
                                            }
                                            str = str3;
                                        }
                                        if (u5 != null) {
                                            if (u4 == null) {
                                                u4 = u5;
                                            } else {
                                                throw U.k(method2, i12, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                            }
                                        }
                                        i13 = i6 + 1;
                                        annotationArr3 = annotationArr;
                                        length3 = i14;
                                        length4 = i15;
                                        z6 = z7;
                                        i11 = i7;
                                        uArr2 = uArr;
                                        str3 = str;
                                    }
                                }
                                i7 = i11;
                                str = str3;
                                uArr = uArr2;
                                z7 = z6;
                                if (u5 != null) {
                                }
                                i13 = i6 + 1;
                                annotationArr3 = annotationArr;
                                length3 = i14;
                                length4 = i15;
                                z6 = z7;
                                i11 = i7;
                                uArr2 = uArr;
                                str3 = str;
                            }
                        } else {
                            u4 = null;
                            annotationArr = annotationArr3;
                        }
                        int i17 = length3;
                        int i18 = i11;
                        String str4 = str3;
                        U[] uArr3 = uArr2;
                        boolean z9 = z6;
                        if (u4 == null) {
                            if (z9) {
                                try {
                                    if (U.f(type) == InterfaceC2257c.class) {
                                        k5.f21746w = true;
                                        u4 = null;
                                    }
                                } catch (NoClassDefFoundError unused) {
                                }
                            }
                            throw U.k(method2, i12, "No Retrofit annotation found.", new Object[0]);
                        }
                        uArr3[i12] = u4;
                        i12++;
                        annotationArr3 = annotationArr;
                        length3 = i17;
                        i11 = i18;
                        str3 = str4;
                    }
                    String str5 = str3;
                    if (k5.f21741r == null && !k5.f21736m) {
                        throw U.j(method2, null, "Missing either @%s URL or @Url parameter.", k5.f21737n);
                    }
                    boolean z10 = k5.f21739p;
                    if (!z10 && !k5.f21740q && !k5.f21738o && k5.f21731h) {
                        throw U.j(method2, null, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                    }
                    if (z10 && !k5.f21730f) {
                        throw U.j(method2, null, "Form-encoded method must contain at least one @Field.", new Object[0]);
                    }
                    if (k5.f21740q && !k5.g) {
                        throw U.j(method2, null, "Multipart method must contain at least one @Part.", new Object[0]);
                    }
                    L l2 = new L(k5);
                    Type genericReturnType2 = method.getGenericReturnType();
                    if (!U.h(genericReturnType2)) {
                        if (genericReturnType2 != Void.TYPE) {
                            Annotation[] annotations = method.getAnnotations();
                            boolean z11 = l2.f21755k;
                            if (z11) {
                                Type type2 = ((ParameterizedType) method.getGenericParameterTypes()[r4.length - 1]).getActualTypeArguments()[0];
                                if (type2 instanceof WildcardType) {
                                    type2 = ((WildcardType) type2).getLowerBounds()[0];
                                }
                                if (U.f(type2) == M.class && (type2 instanceof ParameterizedType)) {
                                    type2 = U.e(0, (ParameterizedType) type2);
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                genericReturnType = new S(null, InterfaceC1799c.class, type2);
                                if (!U.i(annotations, O.class)) {
                                    Annotation[] annotationArr5 = new Annotation[annotations.length + 1];
                                    annotationArr5[0] = P.f21762a;
                                    System.arraycopy(annotations, 0, annotationArr5, 1, annotations.length);
                                    annotations = annotationArr5;
                                }
                            } else {
                                genericReturnType = method.getGenericReturnType();
                                z5 = false;
                            }
                            try {
                                InterfaceC1801e b2 = pVar.b(genericReturnType, annotations);
                                Type s4 = b2.s();
                                if (s4 != T4.G.class) {
                                    if (s4 != M.class) {
                                        if (l2.f21749c.equals(str5) && !Void.class.equals(s4)) {
                                            throw U.j(method, null, "HEAD method must use Void as response type.", new Object[0]);
                                        }
                                        try {
                                            InterfaceC1806j i19 = pVar.i(s4, method.getAnnotations());
                                            InterfaceC0124e interfaceC0124e = (InterfaceC0124e) pVar.f52k;
                                            if (!z11) {
                                                return new C1809m(l2, interfaceC0124e, i19, b2, 0);
                                            }
                                            if (z5) {
                                                return new C1809m(l2, interfaceC0124e, i19, b2, 2);
                                            }
                                            return new C1809m(l2, interfaceC0124e, i19, b2, 1);
                                        } catch (RuntimeException e13) {
                                            throw U.j(method, e13, "Unable to create converter for %s", s4);
                                        }
                                    }
                                    throw U.j(method, null, "Response must include generic type (e.g., Response<String>)", new Object[0]);
                                }
                                throw U.j(method, null, "'" + U.f(s4).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
                            } catch (RuntimeException e14) {
                                throw U.j(method, e14, "Unable to create call adapter for %s", genericReturnType);
                            }
                        }
                        throw U.j(method, null, "Service methods cannot return void.", new Object[0]);
                    }
                    throw U.j(method, null, "Method return type must not include a type variable or wildcard: %s", genericReturnType2);
                }
                throw U.j(method2, null, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
        }
        throw U.j(method2, null, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str2);
    }
}
