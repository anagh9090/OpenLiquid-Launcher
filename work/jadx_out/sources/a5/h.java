package a5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class h extends j {

    /* renamed from: c, reason: collision with root package name */
    public final Method f4703c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f4704d;
    public final Method e;

    /* renamed from: f, reason: collision with root package name */
    public final Class f4705f;
    public final Class g;

    public h(Method method, Method method2, Method method3, Class cls, Class cls2) {
        this.f4703c = method;
        this.f4704d = method2;
        this.e = method3;
        this.f4705f = cls;
        this.g = cls2;
    }

    @Override // a5.j
    public final void a(SSLSocket sSLSocket) {
        try {
            this.e.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError("failed to remove ALPN", e);
        }
    }

    @Override // a5.j
    public final void g(SSLSocket sSLSocket, String str, List list) {
        try {
            this.f4703c.invoke(null, sSLSocket, Proxy.newProxyInstance(j.class.getClassLoader(), new Class[]{this.f4705f, this.g}, new g(j.b(list))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError("failed to set ALPN", e);
        }
    }

    @Override // a5.j
    public final String j(SSLSocket sSLSocket) {
        try {
            g gVar = (g) Proxy.getInvocationHandler(this.f4704d.invoke(null, sSLSocket));
            boolean z5 = gVar.f4701b;
            if (!z5 && gVar.f4702c == null) {
                j.f4708a.m(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            }
            if (z5) {
                return null;
            }
            return gVar.f4702c;
        } catch (IllegalAccessException e) {
            e = e;
            throw new AssertionError("failed to get ALPN selected protocol", e);
        } catch (InvocationTargetException e4) {
            e = e4;
            throw new AssertionError("failed to get ALPN selected protocol", e);
        }
    }
}
