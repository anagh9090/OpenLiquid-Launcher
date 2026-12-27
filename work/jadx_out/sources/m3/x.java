package m3;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: c, reason: collision with root package name */
    public static volatile x f22993c;

    /* renamed from: a, reason: collision with root package name */
    public int f22994a = 0;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f22995b = false;

    public static synchronized x b() {
        x xVar;
        synchronized (x.class) {
            try {
                if (f22993c == null) {
                    f22993c = new x();
                }
                xVar = f22993c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xVar;
    }

    public final void a() {
        if (this.f22995b && this.f22994a != 0) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.f22994a);
        }
    }

    public final boolean c() {
        if (this.f22995b && this.f22994a != 0) {
            return true;
        }
        return false;
    }

    public final synchronized void d() {
        try {
            C1956d b2 = C1956d.b();
            if (b2.c()) {
                b2.d();
                int i6 = this.f22994a;
                if (i6 != 0) {
                    GLES20.glDeleteTextures(1, new int[]{i6}, 0);
                    this.f22994a = 0;
                }
            }
            this.f22995b = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                if (!bitmap.isRecycled()) {
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    if (width > 0 && height > 0) {
                        C1956d b2 = C1956d.b();
                        if (!b2.c()) {
                            return;
                        }
                        b2.d();
                        if (this.f22994a == 0) {
                            int[] iArr = new int[1];
                            GLES20.glGenTextures(1, iArr, 0);
                            this.f22994a = iArr[0];
                        }
                        GLES20.glBindTexture(3553, this.f22994a);
                        GLES20.glTexParameteri(3553, 10241, 9729);
                        GLES20.glTexParameteri(3553, 10240, 9729);
                        GLES20.glTexParameteri(3553, 10242, 33071);
                        GLES20.glTexParameteri(3553, 10243, 33071);
                        GLUtils.texImage2D(3553, 0, bitmap, 0);
                        this.f22995b = true;
                    }
                }
            } finally {
            }
        }
    }
}
