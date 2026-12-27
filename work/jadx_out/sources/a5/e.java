package a5;

import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public class e extends j {

    /* renamed from: c, reason: collision with root package name */
    public final Class f4696c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f4697d;
    public final Method e;

    /* renamed from: f, reason: collision with root package name */
    public final Method f4698f;
    public final Method g;

    /* renamed from: h, reason: collision with root package name */
    public final A4.f f4699h;

    public e(Class cls, Method method, Method method2, Method method3, Method method4) {
        Method method5;
        Method method6;
        Method method7 = null;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method8 = cls2.getMethod("get", null);
            method6 = cls2.getMethod("open", String.class);
            method5 = cls2.getMethod("warnIfOpen", null);
            method7 = method8;
        } catch (Exception unused) {
            method5 = null;
            method6 = null;
        }
        this.f4699h = new A4.f(method7, method6, method5);
        this.f4696c = cls;
        this.f4697d = method;
        this.e = method2;
        this.f4698f = method3;
        this.g = method4;
    }

    public static boolean o(String str, Class cls, Object obj) {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
        } catch (NoSuchMethodException unused) {
            try {
                return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", null).invoke(obj, null)).booleanValue();
            } catch (NoSuchMethodException unused2) {
                return true;
            }
        }
    }

    @Override // a5.j
    public final com.bumptech.glide.e c(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new c(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.c(x509TrustManager);
        }
    }

    @Override // a5.j
    public final c5.d d(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new d(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.d(x509TrustManager);
        }
    }

    @Override // a5.j
    public void g(SSLSocket sSLSocket, String str, List list) {
        if (!this.f4696c.isInstance(sSLSocket)) {
            return;
        }
        if (str != null) {
            try {
                this.f4697d.invoke(sSLSocket, Boolean.TRUE);
                this.e.invoke(sSLSocket, str);
            } catch (IllegalAccessException e) {
                e = e;
                throw new AssertionError(e);
            } catch (InvocationTargetException e4) {
                e = e4;
                throw new AssertionError(e);
            }
        }
        this.g.invoke(sSLSocket, j.e(list));
    }

    @Override // a5.j
    public final void h(Socket socket, InetSocketAddress inetSocketAddress, int i6) {
        try {
            socket.connect(inetSocketAddress, i6);
        } catch (AssertionError e) {
            if (U4.b.m(e)) {
                throw new IOException(e);
            }
            throw e;
        } catch (ClassCastException e4) {
            if (Build.VERSION.SDK_INT == 26) {
                throw new IOException("Exception in connect", e4);
            }
            throw e4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0004, code lost:
    
        if (android.os.Build.VERSION.SDK_INT < 22) goto L16;
     */
    @Override // a5.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SSLContext i() {
        try {
            return SSLContext.getInstance("TLSv1.2");
        } catch (NoSuchAlgorithmException unused) {
            try {
                return SSLContext.getInstance("TLS");
            } catch (NoSuchAlgorithmException e) {
                throw new IllegalStateException("No TLS provider", e);
            }
        }
    }

    @Override // a5.j
    public String j(SSLSocket sSLSocket) {
        if (this.f4696c.isInstance(sSLSocket)) {
            try {
                byte[] bArr = (byte[]) this.f4698f.invoke(sSLSocket, null);
                if (bArr != null) {
                    return new String(bArr, StandardCharsets.UTF_8);
                }
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new AssertionError(e);
            }
        }
        return null;
    }

    @Override // a5.j
    public final Object k() {
        A4.f fVar = this.f4699h;
        Method method = fVar.f168a;
        if (method != null) {
            try {
                Object invoke = method.invoke(null, null);
                fVar.f169b.invoke(invoke, "response.body().close()");
                return invoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // a5.j
    public final boolean l(String str) {
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return o(str, cls, cls.getMethod("getInstance", null).invoke(null, null));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return true;
        } catch (IllegalAccessException e) {
            e = e;
            throw new AssertionError("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e4) {
            e = e4;
            throw new AssertionError("unable to determine cleartext support", e);
        } catch (InvocationTargetException e6) {
            e = e6;
            throw new AssertionError("unable to determine cleartext support", e);
        }
    }

    @Override // a5.j
    public final void m(int i6, String str, Throwable th) {
        int min;
        int i7 = 5;
        if (i6 != 5) {
            i7 = 3;
        }
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        int length = str.length();
        int i8 = 0;
        while (i8 < length) {
            int indexOf = str.indexOf(10, i8);
            if (indexOf == -1) {
                indexOf = length;
            }
            while (true) {
                min = Math.min(indexOf, i8 + 4000);
                Log.println(i7, "OkHttp", str.substring(i8, min));
                if (min >= indexOf) {
                    break;
                } else {
                    i8 = min;
                }
            }
            i8 = min + 1;
        }
    }

    @Override // a5.j
    public final void n(Object obj, String str) {
        A4.f fVar = this.f4699h;
        fVar.getClass();
        if (obj != null) {
            try {
                fVar.f170c.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        m(5, str, null);
    }
}
