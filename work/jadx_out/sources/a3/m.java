package a3;

import com.google.gson.reflect.TypeToken;
import e3.C1732a;
import e3.C1733b;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.security.AccessController;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class m extends X2.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4644a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4645b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4646c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f4647d;

    public m(D1.m mVar, X2.j jVar, Type type) {
        this.f4644a = 0;
        this.f4645b = mVar;
        this.f4646c = jVar;
        this.f4647d = type;
    }

    @Override // X2.j
    public final Object a(C1732a c1732a) {
        switch (this.f4644a) {
            case 0:
                return ((X2.j) this.f4646c).a(c1732a);
            default:
                if (c1732a.N() == 9) {
                    c1732a.J();
                    return null;
                }
                String L5 = c1732a.L();
                Enum r02 = (Enum) ((HashMap) this.f4645b).get(L5);
                if (r02 == null) {
                    return (Enum) ((HashMap) this.f4646c).get(L5);
                }
                return r02;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x005f, code lost:
    
        if ((r1 instanceof a3.j) != false) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.reflect.Type] */
    @Override // X2.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(C1733b c1733b, Object obj) {
        Class<?> cls;
        String str;
        switch (this.f4644a) {
            case 0:
                ?? r02 = (Type) this.f4647d;
                if (obj != null && ((r02 instanceof Class) || (r02 instanceof TypeVariable))) {
                    cls = obj.getClass();
                } else {
                    cls = r02;
                }
                X2.j jVar = (X2.j) this.f4646c;
                if (cls != r02) {
                    X2.j e = ((D1.m) this.f4645b).e(TypeToken.get((Type) cls));
                    if (e instanceof j) {
                        X2.j jVar2 = jVar;
                        while (jVar2 instanceof X2.c) {
                            X2.j jVar3 = ((X2.c) jVar2).f4049a;
                            if (jVar3 != null) {
                                if (jVar3 == jVar2) {
                                    break;
                                } else {
                                    jVar2 = jVar3;
                                }
                            } else {
                                throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
                            }
                        }
                    }
                    jVar = e;
                }
                jVar.b(c1733b, obj);
                return;
            default:
                Enum r6 = (Enum) obj;
                if (r6 == null) {
                    str = null;
                } else {
                    str = (String) ((HashMap) this.f4647d).get(r6);
                }
                c1733b.G(str);
                return;
        }
    }

    public m(Class cls) {
        this.f4644a = 1;
        this.f4645b = new HashMap();
        this.f4646c = new HashMap();
        this.f4647d = new HashMap();
        try {
            for (Field field : (Field[]) AccessController.doPrivileged(new p(cls))) {
                Enum r42 = (Enum) field.get(null);
                String name = r42.name();
                String str = r42.toString();
                Y2.b bVar = (Y2.b) field.getAnnotation(Y2.b.class);
                if (bVar != null) {
                    name = bVar.value();
                    for (String str2 : bVar.alternate()) {
                        ((HashMap) this.f4645b).put(str2, r42);
                    }
                }
                ((HashMap) this.f4645b).put(name, r42);
                ((HashMap) this.f4646c).put(str, r42);
                ((HashMap) this.f4647d).put(r42, name);
            }
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        }
    }
}
