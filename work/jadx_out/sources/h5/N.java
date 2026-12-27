package h5;

import P4.C0096d;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import y4.InterfaceC2257c;
import z4.EnumC2273a;

/* loaded from: classes.dex */
public final class N implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final I f21758a = I.f21710c;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f21759b = new Object[0];

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Class f21760c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A1.p f21761d;

    public N(A1.p pVar, Class cls) {
        this.f21761d = pVar;
        this.f21760c = cls;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        C1809m c1809m;
        boolean isDefault;
        if (method.getDeclaringClass() == Object.class) {
            return method.invoke(this, objArr);
        }
        if (objArr == null) {
            objArr = this.f21759b;
        }
        I i6 = this.f21758a;
        if (i6.f21711a) {
            isDefault = method.isDefault();
            if (isDefault) {
                return i6.b(method, this.f21760c, obj, objArr);
            }
        }
        A1.p pVar = this.f21761d;
        C1809m c1809m2 = (C1809m) ((ConcurrentHashMap) pVar.f54m).get(method);
        if (c1809m2 == null) {
            synchronized (((ConcurrentHashMap) pVar.f54m)) {
                try {
                    c1809m = (C1809m) ((ConcurrentHashMap) pVar.f54m).get(method);
                    if (c1809m == null) {
                        c1809m = C1809m.a(pVar, method);
                        ((ConcurrentHashMap) pVar.f54m).put(method, c1809m);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c1809m2 = c1809m;
        }
        C1816u c1816u = new C1816u(c1809m2.f21783a, objArr, c1809m2.f21784b, c1809m2.f21785c);
        switch (c1809m2.f21786d) {
            case 0:
                return c1809m2.e.C(c1816u);
            case 1:
                InterfaceC1799c interfaceC1799c = (InterfaceC1799c) c1809m2.e.C(c1816u);
                InterfaceC2257c interfaceC2257c = (InterfaceC2257c) objArr[objArr.length - 1];
                try {
                    C0096d c0096d = new C0096d(com.bumptech.glide.d.D(interfaceC2257c));
                    c0096d.o(new C1811o(interfaceC1799c, 0));
                    interfaceC1799c.g(new com.luutinhit.launcherios.activity.u(8, c0096d));
                    Object l2 = c0096d.l();
                    EnumC2273a enumC2273a = EnumC2273a.f25177k;
                    return l2;
                } catch (Exception e) {
                    return U.n(e, interfaceC2257c);
                }
            default:
                InterfaceC1799c interfaceC1799c2 = (InterfaceC1799c) c1809m2.e.C(c1816u);
                InterfaceC2257c interfaceC2257c2 = (InterfaceC2257c) objArr[objArr.length - 1];
                try {
                    C0096d c0096d2 = new C0096d(com.bumptech.glide.d.D(interfaceC2257c2));
                    c0096d2.o(new C1811o(interfaceC1799c2, 1));
                    interfaceC1799c2.g(new androidx.media.j(10, c0096d2));
                    Object l5 = c0096d2.l();
                    EnumC2273a enumC2273a2 = EnumC2273a.f25177k;
                    return l5;
                } catch (Exception e4) {
                    return U.n(e4, interfaceC2257c2);
                }
        }
    }
}
