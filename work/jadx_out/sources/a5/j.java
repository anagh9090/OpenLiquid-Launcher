package a5;

import T4.x;
import T4.y;
import android.os.Build;
import com.google.android.gms.internal.ads.Up;
import java.io.EOFException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.AccessControlException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f4708a;

    /* renamed from: b, reason: collision with root package name */
    public static final Logger f4709b;

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ae, code lost:
    
        if (r3 != null) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003b  */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [a5.j] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    static {
        String str;
        boolean equals;
        i iVar;
        ?? obj;
        f o5;
        int i6;
        Object obj2 = null;
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
                try {
                    try {
                        i6 = Build.VERSION.SDK_INT;
                    } catch (NoClassDefFoundError unused) {
                        i6 = 0;
                    }
                } catch (ReflectiveOperationException unused2) {
                }
                if (i6 >= 29) {
                    Class.forName("com.android.org.conscrypt.SSLParametersImpl");
                    obj = new e(null, null, null, null, null);
                    if (obj == 0) {
                        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
                            try {
                                Class.forName("com.android.org.conscrypt.SSLParametersImpl");
                                Class<?> cls = Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
                                try {
                                    obj2 = new e(cls, cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE), cls.getMethod("setHostname", String.class), cls.getMethod("getAlpnSelectedProtocol", null), cls.getMethod("setAlpnProtocols", byte[].class));
                                } catch (NoSuchMethodException unused3) {
                                    throw new IllegalStateException("Expected Android API level 21+ but was " + Build.VERSION.SDK_INT);
                                }
                            } catch (ClassNotFoundException unused4) {
                            }
                        }
                        if (obj2 == null) {
                            throw new NullPointerException("No platform found on Android");
                        }
                        obj = obj2;
                    }
                    f4708a = obj;
                    f4709b = Logger.getLogger(x.class.getName());
                }
            }
            obj = 0;
            if (obj == 0) {
            }
            f4708a = obj;
            f4709b = Logger.getLogger(x.class.getName());
        }
        byte[] bArr = U4.b.f3586a;
        try {
            str = System.getProperty("okhttp.platform");
        } catch (AccessControlException unused5) {
        }
        str = null;
        if ("conscrypt".equals(str)) {
            equals = true;
        } else {
            equals = "Conscrypt".equals(Security.getProviders()[0].getName());
        }
        if (equals && (o5 = f.o()) != null) {
            obj = o5;
        } else {
            try {
                iVar = new i(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", null));
            } catch (NoSuchMethodException unused6) {
                iVar = null;
            }
            if (iVar == null) {
                obj = iVar;
            } else {
                try {
                    Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                    obj2 = new h(cls2.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null)), cls2.getMethod("get", SSLSocket.class), cls2.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null));
                } catch (ClassNotFoundException | NoSuchMethodException unused7) {
                }
                if (obj2 == null) {
                    obj = new Object();
                }
                obj = obj2;
            }
        }
        f4708a = obj;
        f4709b = Logger.getLogger(x.class.getName());
        if (iVar == null) {
        }
        f4708a = obj;
        f4709b = Logger.getLogger(x.class.getName());
        if (obj2 == null) {
        }
        obj = obj2;
        f4708a = obj;
        f4709b = Logger.getLogger(x.class.getName());
    }

    public static ArrayList b(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            y yVar = (y) list.get(i6);
            if (yVar != y.f3521l) {
                arrayList.add(yVar.f3528k);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d5.f, java.lang.Object] */
    public static byte[] e(List list) {
        ?? obj = new Object();
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            y yVar = (y) list.get(i6);
            if (yVar != y.f3521l) {
                obj.O(yVar.f3528k.length());
                String str = yVar.f3528k;
                obj.S(str, 0, str.length());
            }
        }
        try {
            return obj.D(obj.f21220l);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public com.bumptech.glide.e c(X509TrustManager x509TrustManager) {
        return new c5.a(d(x509TrustManager));
    }

    public c5.d d(X509TrustManager x509TrustManager) {
        return new c5.b(x509TrustManager.getAcceptedIssuers());
    }

    public void h(Socket socket, InetSocketAddress inetSocketAddress, int i6) {
        socket.connect(inetSocketAddress, i6);
    }

    public SSLContext i() {
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No TLS provider", e);
        }
    }

    public String j(SSLSocket sSLSocket) {
        return null;
    }

    public Object k() {
        if (f4709b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public boolean l(String str) {
        return true;
    }

    public void m(int i6, String str, Throwable th) {
        Level level;
        if (i6 == 5) {
            level = Level.WARNING;
        } else {
            level = Level.INFO;
        }
        f4709b.log(level, str, th);
    }

    public void n(Object obj, String str) {
        if (obj == null) {
            str = Up.n(str, " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        m(5, str, (Throwable) obj);
    }

    public final String toString() {
        return getClass().getSimpleName();
    }

    public void a(SSLSocket sSLSocket) {
    }

    public void f(SSLSocketFactory sSLSocketFactory) {
    }

    public void g(SSLSocket sSLSocket, String str, List list) {
    }
}
