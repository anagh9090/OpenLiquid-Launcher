package g1;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import java.io.File;

/* loaded from: classes.dex */
public final class z implements Z0.z {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21490k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f21491l;

    public /* synthetic */ z(int i6, Object obj) {
        this.f21490k = i6;
        this.f21491l = obj;
    }

    @Override // Z0.z
    public final int c() {
        int intrinsicWidth;
        int intrinsicHeight;
        switch (this.f21490k) {
            case 0:
                return s1.m.c((Bitmap) this.f21491l);
            case 1:
                return ((byte[]) this.f21491l).length;
            case 2:
                intrinsicWidth = ((AnimatedImageDrawable) this.f21491l).getIntrinsicWidth();
                intrinsicHeight = ((AnimatedImageDrawable) this.f21491l).getIntrinsicHeight();
                return s1.m.d(Bitmap.Config.ARGB_8888) * intrinsicHeight * intrinsicWidth * 2;
            default:
                return 1;
        }
    }

    @Override // Z0.z
    public final Class d() {
        switch (this.f21490k) {
            case 0:
                return Bitmap.class;
            case 1:
                return byte[].class;
            case 2:
                return Drawable.class;
            default:
                return ((File) this.f21491l).getClass();
        }
    }

    @Override // Z0.z
    public final void e() {
        switch (this.f21490k) {
            case 0:
            case 1:
                return;
            case 2:
                ((AnimatedImageDrawable) this.f21491l).stop();
                ((AnimatedImageDrawable) this.f21491l).clearAnimationCallbacks();
                return;
            default:
                return;
        }
    }

    @Override // Z0.z
    public final Object get() {
        switch (this.f21490k) {
            case 0:
                return (Bitmap) this.f21491l;
            case 1:
                return (byte[]) this.f21491l;
            case 2:
                return (AnimatedImageDrawable) this.f21491l;
            default:
                return (File) this.f21491l;
        }
    }

    public z(byte[] bArr) {
        this.f21490k = 1;
        s1.f.c(bArr, "Argument must not be null");
        this.f21491l = bArr;
    }

    public z(File file) {
        this.f21490k = 3;
        s1.f.c(file, "Argument must not be null");
        this.f21491l = file;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void f() {
    }
}
