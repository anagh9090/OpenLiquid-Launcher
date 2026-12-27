package U3;

import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* loaded from: classes.dex */
public class a implements GLSurfaceView.EGLConfigChooser {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f3549a;

    /* renamed from: b, reason: collision with root package name */
    public int f3550b;

    /* renamed from: c, reason: collision with root package name */
    public int f3551c;

    /* renamed from: d, reason: collision with root package name */
    public int f3552d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f3553f;

    public a(int i6, int i7, int i8, int i9, int i10) {
        int[] iArr = {12324, i6, 12323, i7, 12322, i8, 12321, 0, 12325, i9, 12326, 0, 12344};
        if (i10 == 2) {
            int[] iArr2 = new int[15];
            System.arraycopy(iArr, 0, iArr2, 0, 12);
            iArr2[12] = 12352;
            iArr2[13] = 4;
            iArr2[14] = 12344;
            iArr = iArr2;
        }
        this.f3549a = iArr;
        this.f3553f = new int[1];
        this.f3550b = i6;
        this.f3551c = i7;
        this.f3552d = i8;
        this.e = i9;
    }

    public final int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i6) {
        int[] iArr = this.f3553f;
        if (!egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i6, iArr)) {
            return 0;
        }
        return iArr[0];
    }

    @Override // android.opengl.GLSurfaceView.EGLConfigChooser
    public final EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
        int[] iArr = new int[1];
        if (egl10.eglChooseConfig(eGLDisplay, this.f3549a, null, 0, iArr)) {
            int i6 = iArr[0];
            if (i6 > 0) {
                EGLConfig[] eGLConfigArr = new EGLConfig[i6];
                if (egl10.eglChooseConfig(eGLDisplay, this.f3549a, eGLConfigArr, i6, iArr)) {
                    EGLConfig eGLConfig = null;
                    int i7 = 1000;
                    for (int i8 = 0; i8 < i6; i8++) {
                        EGLConfig eGLConfig2 = eGLConfigArr[i8];
                        int a6 = a(egl10, eGLDisplay, eGLConfig2, 12325);
                        int a7 = a(egl10, eGLDisplay, eGLConfig2, 12326);
                        if (a6 >= this.e && a7 >= 0) {
                            int a8 = a(egl10, eGLDisplay, eGLConfig2, 12324);
                            int a9 = a(egl10, eGLDisplay, eGLConfig2, 12323);
                            int a10 = a(egl10, eGLDisplay, eGLConfig2, 12322);
                            int a11 = a(egl10, eGLDisplay, eGLConfig2, 12321);
                            int abs = Math.abs(a11) + Math.abs(a10 - this.f3552d) + Math.abs(a9 - this.f3551c) + Math.abs(a8 - this.f3550b);
                            if (abs < i7) {
                                eGLConfig = eGLConfig2;
                                i7 = abs;
                            }
                        }
                    }
                    if (eGLConfig != null) {
                        return eGLConfig;
                    }
                    throw new IllegalArgumentException("No config chosen");
                }
                throw new IllegalArgumentException("eglChooseConfig#2 failed");
            }
            throw new IllegalArgumentException("No configs match configSpec");
        }
        throw new IllegalArgumentException("eglChooseConfig failed");
    }
}
