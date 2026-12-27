package g1;

import android.graphics.ImageDecoder;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: g1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1758g implements X0.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21448a;

    /* renamed from: b, reason: collision with root package name */
    public final C1754c f21449b;

    public C1758g(int i6) {
        this.f21448a = i6;
        switch (i6) {
            case 1:
                this.f21449b = new C1754c();
                return;
            default:
                this.f21449b = new C1754c();
                return;
        }
    }

    @Override // X0.k
    public final Z0.z a(Object obj, int i6, int i7, X0.i iVar) {
        ImageDecoder.Source createSource;
        ImageDecoder.Source createSource2;
        switch (this.f21448a) {
            case 0:
                createSource = ImageDecoder.createSource((ByteBuffer) obj);
                return this.f21449b.c(createSource, i6, i7, iVar);
            default:
                createSource2 = ImageDecoder.createSource(s1.b.b((InputStream) obj));
                return this.f21449b.c(createSource2, i6, i7, iVar);
        }
    }

    @Override // X0.k
    public final /* bridge */ /* synthetic */ boolean b(Object obj, X0.i iVar) {
        switch (this.f21448a) {
            case 0:
                return true;
            default:
                return true;
        }
    }
}
