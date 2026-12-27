package U3;

import android.view.SurfaceHolder;
import com.luutinhit.wallpaper.livewallpaper.LiveWallpaperRenderer;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public final class f extends Thread {

    /* renamed from: A, reason: collision with root package name */
    public final LiveWallpaperRenderer f3561A;

    /* renamed from: B, reason: collision with root package name */
    public e f3562B;

    /* renamed from: l, reason: collision with root package name */
    public SurfaceHolder f3564l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3565m;

    /* renamed from: n, reason: collision with root package name */
    public f f3566n;

    /* renamed from: o, reason: collision with root package name */
    public final a f3567o;

    /* renamed from: p, reason: collision with root package name */
    public final c f3568p;

    /* renamed from: q, reason: collision with root package name */
    public final d f3569q;

    /* renamed from: s, reason: collision with root package name */
    public boolean f3571s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3572t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f3573u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f3574v;

    /* renamed from: w, reason: collision with root package name */
    public int f3575w;

    /* renamed from: x, reason: collision with root package name */
    public int f3576x;

    /* renamed from: y, reason: collision with root package name */
    public int f3577y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f3578z;

    /* renamed from: k, reason: collision with root package name */
    public final R0.f f3563k = new R0.f(18, this);

    /* renamed from: r, reason: collision with root package name */
    public boolean f3570r = true;

    public f(LiveWallpaperRenderer liveWallpaperRenderer, a aVar, c cVar, d dVar) {
        new ArrayList();
        this.f3565m = false;
        this.f3575w = 0;
        this.f3576x = 0;
        this.f3578z = true;
        this.f3577y = 1;
        this.f3561A = liveWallpaperRenderer;
        this.f3567o = aVar;
        this.f3568p = cVar;
        this.f3569q = dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0087, code lost:
    
        r10 = r11.f3570r;
        r11.f3570r = false;
        r11.f3578z = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008d, code lost:
    
        if (r7 == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0091, code lost:
    
        if (r11.f3573u == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0093, code lost:
    
        r11.f3573u = false;
        r11.f3563k.notifyAll();
        r10 = true;
     */
    /* JADX WARN: Type inference failed for: r0v0, types: [U3.e, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z5;
        int i6;
        int i7;
        boolean z6;
        a aVar = this.f3567o;
        c cVar = this.f3568p;
        d dVar = this.f3569q;
        ?? obj = new Object();
        obj.f3559f = aVar;
        obj.g = cVar;
        obj.f3560h = dVar;
        this.f3562B = obj;
        GL10 gl10 = null;
        boolean z7 = true;
        boolean z8 = true;
        while (!b()) {
            try {
                synchronized (this.f3563k) {
                    z5 = false;
                    while (true) {
                        try {
                            if (this.f3571s) {
                                c();
                            }
                            if (!this.f3572t) {
                                if (!this.f3573u) {
                                    c();
                                    this.f3573u = true;
                                    this.f3563k.notifyAll();
                                }
                            } else if (!this.f3574v && this.f3563k.H(this)) {
                                this.f3574v = true;
                                this.f3562B.c();
                                this.f3578z = true;
                                z5 = true;
                            }
                            if (this.f3565m) {
                                synchronized (this.f3563k) {
                                    c();
                                    this.f3562B.b();
                                }
                                return;
                            } else if (this.f3571s || !(r7 = this.f3572t) || !this.f3574v || (i6 = this.f3575w) <= 0 || (i7 = this.f3576x) <= 0 || (!this.f3578z && this.f3577y != 1)) {
                                this.f3563k.wait();
                            }
                        } finally {
                        }
                    }
                }
                if (z5) {
                    z7 = true;
                    z6 = true;
                }
                if (z6) {
                    gl10 = (GL10) this.f3562B.a(this.f3564l);
                    z8 = true;
                }
                if (z7) {
                    this.f3561A.onSurfaceCreated(gl10, (EGLConfig) this.f3562B.f3555a);
                    z7 = false;
                }
                if (z8) {
                    this.f3561A.onSurfaceChanged(gl10, i6, i7);
                    z8 = false;
                }
                if (i6 > 0 && i7 > 0) {
                    this.f3561A.onDrawFrame(gl10);
                    e eVar = this.f3562B;
                    ((EGL10) eVar.f3556b).eglSwapBuffers((EGLDisplay) eVar.f3557c, (EGLSurface) eVar.f3558d);
                    ((EGL10) eVar.f3556b).eglGetError();
                    Thread.sleep(10L);
                }
            } catch (Throwable th) {
                synchronized (this.f3563k) {
                    c();
                    this.f3562B.b();
                    throw th;
                }
            }
        }
        synchronized (this.f3563k) {
            c();
            this.f3562B.b();
        }
    }

    public final boolean b() {
        boolean z5;
        synchronized (this.f3563k) {
            z5 = this.f3565m;
        }
        return z5;
    }

    public final void c() {
        EGLSurface eGLSurface;
        if (this.f3574v) {
            this.f3574v = false;
            e eVar = this.f3562B;
            EGLSurface eGLSurface2 = (EGLSurface) eVar.f3558d;
            if (eGLSurface2 != null && eGLSurface2 != (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                ((EGL10) eVar.f3556b).eglMakeCurrent((EGLDisplay) eVar.f3557c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
                EGL10 egl10 = (EGL10) eVar.f3556b;
                EGLDisplay eGLDisplay = (EGLDisplay) eVar.f3557c;
                EGLSurface eGLSurface3 = (EGLSurface) eVar.f3558d;
                ((d) eVar.f3560h).getClass();
                egl10.eglDestroySurface(eGLDisplay, eGLSurface3);
                eVar.f3558d = null;
            }
            R0.f fVar = this.f3563k;
            synchronized (fVar) {
                f fVar2 = (f) fVar.f2873l;
                if (fVar2.f3566n == this) {
                    fVar2.f3566n = null;
                }
                fVar.notifyAll();
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        R0.f fVar = this.f3563k;
        setName("GLThread " + getId());
        try {
            a();
            fVar.F(this);
        } catch (Throwable unused) {
            fVar.F(this);
        }
    }
}
