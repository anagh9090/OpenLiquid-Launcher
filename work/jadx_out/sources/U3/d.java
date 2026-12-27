package U3;

import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* loaded from: classes.dex */
public final class d implements GLSurfaceView.EGLWindowSurfaceFactory {
    /* JADX WARN: Can't wrap try/catch for region: R(9:3|4|5|7|(2:16|13)|9|10|12|13) */
    @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
        EGLSurface eGLSurface = null;
        while (eGLSurface == null) {
            try {
                eGLSurface = egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (Throwable unused) {
                if (eGLSurface != null) {
                }
            }
            if (eGLSurface != null) {
            }
            Thread.sleep(10L);
        }
        return eGLSurface;
    }

    @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
    public final void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
        egl10.eglDestroySurface(eGLDisplay, eGLSurface);
    }
}
