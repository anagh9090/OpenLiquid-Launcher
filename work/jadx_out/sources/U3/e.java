package U3;

import B1.C0031n;
import android.net.NetworkCapabilities;
import android.view.SurfaceHolder;
import com.google.android.gms.internal.ads.C0547d5;
import com.google.android.gms.internal.ads.C1115q4;
import com.google.android.gms.internal.ads.C1233ss;
import com.google.android.gms.internal.ads.C1373w;
import com.google.android.gms.internal.ads.C1409ws;
import com.google.android.gms.internal.ads.C1453xs;
import com.google.android.gms.internal.ads.O4;
import com.google.android.gms.internal.ads.zzavi;
import java.util.HashMap;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import r2.l;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public Object f3555a;

    /* renamed from: b, reason: collision with root package name */
    public Object f3556b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3557c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3558d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public Object f3559f;
    public Object g;

    /* renamed from: h, reason: collision with root package name */
    public Object f3560h;

    public GL a(SurfaceHolder surfaceHolder) {
        EGLSurface eGLSurface = (EGLSurface) this.f3558d;
        d dVar = (d) this.f3560h;
        EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
        if (eGLSurface != null && eGLSurface != eGLSurface2) {
            ((EGL10) this.f3556b).eglMakeCurrent((EGLDisplay) this.f3557c, eGLSurface2, eGLSurface2, EGL10.EGL_NO_CONTEXT);
            EGL10 egl10 = (EGL10) this.f3556b;
            EGLDisplay eGLDisplay = (EGLDisplay) this.f3557c;
            EGLSurface eGLSurface3 = (EGLSurface) this.f3558d;
            dVar.getClass();
            egl10.eglDestroySurface(eGLDisplay, eGLSurface3);
        }
        EGLSurface createWindowSurface = dVar.createWindowSurface((EGL10) this.f3556b, (EGLDisplay) this.f3557c, (EGLConfig) this.f3555a, surfaceHolder);
        this.f3558d = createWindowSurface;
        if (createWindowSurface != eGLSurface2) {
            if (((EGL10) this.f3556b).eglMakeCurrent((EGLDisplay) this.f3557c, createWindowSurface, createWindowSurface, (EGLContext) this.e)) {
                return ((EGLContext) this.e).getGL();
            }
            throw new RuntimeException("eglMakeCurrent failed.");
        }
        throw new RuntimeException("createWindowSurface failed");
    }

    public void b() {
        EGLContext eGLContext = (EGLContext) this.e;
        if (eGLContext != null) {
            EGL10 egl10 = (EGL10) this.f3556b;
            EGLDisplay eGLDisplay = (EGLDisplay) this.f3557c;
            ((c) this.g).getClass();
            egl10.eglDestroyContext(eGLDisplay, eGLContext);
            this.e = null;
        }
        EGLDisplay eGLDisplay2 = (EGLDisplay) this.f3557c;
        if (eGLDisplay2 != null) {
            ((EGL10) this.f3556b).eglTerminate(eGLDisplay2);
            this.f3557c = null;
        }
    }

    public void c() {
        if (((EGL10) this.f3556b) == null) {
            this.f3556b = (EGL10) EGLContext.getEGL();
        }
        if (((EGLDisplay) this.f3557c) == null) {
            this.f3557c = ((EGL10) this.f3556b).eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        }
        if (((EGLConfig) this.f3555a) == null) {
            ((EGL10) this.f3556b).eglInitialize((EGLDisplay) this.f3557c, new int[2]);
            this.f3555a = ((a) this.f3559f).chooseConfig((EGL10) this.f3556b, (EGLDisplay) this.f3557c);
        }
        if (((EGLContext) this.e) == null) {
            EGLContext createContext = ((c) this.g).createContext((EGL10) this.f3556b, (EGLDisplay) this.f3557c, (EGLConfig) this.f3555a);
            this.e = createContext;
            if (createContext == null || createContext == EGL10.EGL_NO_CONTEXT) {
                throw new RuntimeException("createContext failed");
            }
        }
        this.f3558d = null;
    }

    public HashMap d() {
        long j6;
        long j7;
        HashMap e = e();
        l lVar = (l) ((C0031n) this.f3556b).f432o;
        C1115q4 c1115q4 = C1409ws.f15239a;
        if (lVar.f()) {
            c1115q4 = (C1115q4) lVar.d();
        }
        e.put("gai", Boolean.valueOf(((C1233ss) this.f3555a).f14171b));
        e.put("did", c1115q4.u0());
        e.put("dst", Integer.valueOf(c1115q4.j0() - 1));
        e.put("doo", Boolean.valueOf(c1115q4.g0()));
        O4 o42 = (O4) this.e;
        if (o42 != null) {
            synchronized (O4.class) {
                try {
                    NetworkCapabilities networkCapabilities = (NetworkCapabilities) o42.f9559l;
                    if (networkCapabilities != null) {
                        if (networkCapabilities.hasTransport(4)) {
                            j7 = 2;
                        } else if (((NetworkCapabilities) o42.f9559l).hasTransport(1)) {
                            j7 = 1;
                        } else if (((NetworkCapabilities) o42.f9559l).hasTransport(0)) {
                            j7 = 0;
                        }
                    }
                    j7 = -1;
                } finally {
                }
            }
            e.put("nt", Long.valueOf(j7));
        }
        C0547d5 c0547d5 = (C0547d5) this.f3559f;
        if (c0547d5 != null) {
            if (c0547d5.f11755d) {
                j6 = c0547d5.f11753b - c0547d5.f11752a;
            } else {
                j6 = -1;
            }
            e.put("vs", Long.valueOf(j6));
            C0547d5 c0547d52 = (C0547d5) this.f3559f;
            long j8 = c0547d52.f11754c;
            c0547d52.f11754c = -1L;
            e.put("vf", Long.valueOf(j8));
        }
        return e;
    }

    public HashMap e() {
        HashMap hashMap = new HashMap();
        l lVar = (l) ((C0031n) this.f3556b).f433p;
        C1115q4 c1115q4 = C1453xs.f15460a;
        if (lVar.f()) {
            c1115q4 = (C1115q4) lVar.d();
        }
        C1233ss c1233ss = (C1233ss) this.f3555a;
        hashMap.put("v", c1233ss.f14170a);
        hashMap.put("gms", Boolean.valueOf(c1233ss.f14172c));
        hashMap.put("int", c1115q4.v0());
        hashMap.put("up", Boolean.valueOf(((zzavi) this.f3558d).f16013a));
        hashMap.put("t", new Throwable());
        C1373w c1373w = (C1373w) this.g;
        if (c1373w != null) {
            hashMap.put("tcq", Long.valueOf(c1373w.f15085a));
            hashMap.put("tpq", Long.valueOf(c1373w.f15086b));
            hashMap.put("tcv", Long.valueOf(c1373w.f15087c));
            hashMap.put("tpv", Long.valueOf(c1373w.f15088d));
            hashMap.put("tchv", Long.valueOf(c1373w.e));
            hashMap.put("tphv", Long.valueOf(c1373w.f15089f));
            hashMap.put("tcc", Long.valueOf(c1373w.g));
            hashMap.put("tpc", Long.valueOf(c1373w.f15090h));
        }
        return hashMap;
    }
}
