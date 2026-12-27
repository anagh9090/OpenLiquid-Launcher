package A4;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import y4.InterfaceC2257c;
import z4.EnumC2273a;

/* loaded from: classes.dex */
public abstract class a implements InterfaceC2257c, d, Serializable {

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC2257c f164k;

    public a(InterfaceC2257c interfaceC2257c) {
        this.f164k = interfaceC2257c;
    }

    public InterfaceC2257c a(Object obj, InterfaceC2257c interfaceC2257c) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    @Override // A4.d
    public final d c() {
        InterfaceC2257c interfaceC2257c = this.f164k;
        if (interfaceC2257c instanceof d) {
            return (d) interfaceC2257c;
        }
        return null;
    }

    @Override // y4.InterfaceC2257c
    public final void d(Object obj) {
        InterfaceC2257c interfaceC2257c = this;
        while (true) {
            a aVar = (a) interfaceC2257c;
            InterfaceC2257c interfaceC2257c2 = aVar.f164k;
            I4.d.b(interfaceC2257c2);
            try {
                obj = aVar.f(obj);
                if (obj == EnumC2273a.f25177k) {
                    return;
                }
            } catch (Throwable th) {
                obj = com.bumptech.glide.e.s(th);
            }
            aVar.g();
            if (interfaceC2257c2 instanceof a) {
                interfaceC2257c = interfaceC2257c2;
            } else {
                interfaceC2257c2.d(obj);
                return;
            }
        }
    }

    public abstract Object f(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.StackTraceElement] */
    public String toString() {
        int i6;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        String str2;
        Integer num;
        int i7;
        StringBuilder sb = new StringBuilder("Continuation at ");
        e eVar = (e) getClass().getAnnotation(e.class);
        String str3 = null;
        if (eVar != null && eVar.v() >= 1) {
            int i8 = -1;
            try {
                Field declaredField = getClass().getDeclaredField("label");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(this);
                if (obj instanceof Integer) {
                    num = (Integer) obj;
                } else {
                    num = null;
                }
                if (num != null) {
                    i7 = num.intValue();
                } else {
                    i7 = 0;
                }
                i6 = i7 - 1;
            } catch (Exception unused) {
                i6 = -1;
            }
            if (i6 >= 0) {
                i8 = eVar.l()[i6];
            }
            f fVar = g.f172b;
            f fVar2 = g.f171a;
            if (fVar == null) {
                try {
                    f fVar3 = new f(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                    g.f172b = fVar3;
                    fVar = fVar3;
                } catch (Exception unused2) {
                    g.f172b = fVar2;
                    fVar = fVar2;
                }
            }
            if (fVar != fVar2 && (method = fVar.f168a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = fVar.f169b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
                Method method3 = fVar.f170c;
                if (method3 != null) {
                    str2 = method3.invoke(invoke2, null);
                } else {
                    str2 = null;
                }
                if (str2 instanceof String) {
                    str3 = str2;
                }
            }
            if (str3 == null) {
                str = eVar.c();
            } else {
                str = str3 + '/' + eVar.c();
            }
            str3 = new StackTraceElement(str, eVar.m(), eVar.f(), i8);
        }
        if (str3 == null) {
            str3 = getClass().getName();
        }
        sb.append((Object) str3);
        return sb.toString();
    }

    public void g() {
    }
}
