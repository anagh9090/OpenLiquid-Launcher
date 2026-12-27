package g1;

import a1.InterfaceC0151a;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import f1.C1738c;

/* renamed from: g1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1754c implements X0.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21441a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0151a f21442b;

    public C1754c() {
        this.f21441a = 0;
        this.f21442b = new P2.e(22);
    }

    @Override // X0.k
    public final Z0.z a(Object obj, int i6, int i7, X0.i iVar) {
        switch (this.f21441a) {
            case 0:
                return c(R0.h.f(obj), i6, i7, iVar);
            default:
                return C1755d.b(this.f21442b, ((W0.d) obj).b());
        }
    }

    @Override // X0.k
    public final /* bridge */ /* synthetic */ boolean b(Object obj, X0.i iVar) {
        switch (this.f21441a) {
            case 0:
                R0.h.x(obj);
                return true;
            default:
                return true;
        }
    }

    public C1755d c(ImageDecoder.Source source, int i6, int i7, X0.i iVar) {
        Bitmap decodeBitmap;
        decodeBitmap = ImageDecoder.decodeBitmap(source, new C1738c(i6, i7, iVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            decodeBitmap.getWidth();
            decodeBitmap.getHeight();
        }
        return new C1755d((P2.e) this.f21442b, decodeBitmap);
    }

    public C1754c(InterfaceC0151a interfaceC0151a) {
        this.f21441a = 1;
        this.f21442b = interfaceC0151a;
    }
}
