package g1;

import a1.InterfaceC0151a;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* renamed from: g1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1755d implements Z0.z, Z0.v {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f21443k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final Object f21444l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f21445m;

    public C1755d(InterfaceC0151a interfaceC0151a, Bitmap bitmap) {
        s1.f.c(bitmap, "Bitmap must not be null");
        this.f21444l = bitmap;
        s1.f.c(interfaceC0151a, "BitmapPool must not be null");
        this.f21445m = interfaceC0151a;
    }

    public static C1755d b(InterfaceC0151a interfaceC0151a, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new C1755d(interfaceC0151a, bitmap);
    }

    @Override // Z0.v
    public final void a() {
        switch (this.f21443k) {
            case 0:
                ((Bitmap) this.f21444l).prepareToDraw();
                return;
            default:
                Z0.z zVar = (Z0.z) this.f21445m;
                if (zVar instanceof Z0.v) {
                    ((Z0.v) zVar).a();
                    return;
                }
                return;
        }
    }

    @Override // Z0.z
    public final int c() {
        switch (this.f21443k) {
            case 0:
                return s1.m.c((Bitmap) this.f21444l);
            default:
                return ((Z0.z) this.f21445m).c();
        }
    }

    @Override // Z0.z
    public final Class d() {
        switch (this.f21443k) {
            case 0:
                return Bitmap.class;
            default:
                return BitmapDrawable.class;
        }
    }

    @Override // Z0.z
    public final void e() {
        switch (this.f21443k) {
            case 0:
                ((InterfaceC0151a) this.f21445m).c((Bitmap) this.f21444l);
                return;
            default:
                ((Z0.z) this.f21445m).e();
                return;
        }
    }

    @Override // Z0.z
    public final Object get() {
        switch (this.f21443k) {
            case 0:
                return (Bitmap) this.f21444l;
            default:
                return new BitmapDrawable((Resources) this.f21444l, (Bitmap) ((Z0.z) this.f21445m).get());
        }
    }

    public C1755d(Resources resources, Z0.z zVar) {
        s1.f.c(resources, "Argument must not be null");
        this.f21444l = resources;
        s1.f.c(zVar, "Argument must not be null");
        this.f21445m = zVar;
    }
}
