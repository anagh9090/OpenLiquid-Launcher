package i1;

import X0.i;
import X0.k;
import Z0.z;
import a1.C0156f;
import android.graphics.ImageDecoder;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import e2.e;
import g2.g;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* renamed from: i1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1822a implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21834a;

    /* renamed from: b, reason: collision with root package name */
    public final g f21835b;

    public /* synthetic */ C1822a(g gVar, int i6) {
        this.f21834a = i6;
        this.f21835b = gVar;
    }

    @Override // X0.k
    public final z a(Object obj, int i6, int i7, i iVar) {
        ImageDecoder.Source createSource;
        ImageDecoder.Source createSource2;
        switch (this.f21834a) {
            case 0:
                createSource = ImageDecoder.createSource((ByteBuffer) obj);
                return g.A(createSource, i6, i7, iVar);
            default:
                createSource2 = ImageDecoder.createSource(s1.b.b((InputStream) obj));
                return g.A(createSource2, i6, i7, iVar);
        }
    }

    @Override // X0.k
    public final boolean b(Object obj, i iVar) {
        switch (this.f21834a) {
            case 0:
                ImageHeaderParser$ImageType z5 = e.z((ArrayList) this.f21835b.f21504l, (ByteBuffer) obj);
                if (z5 != ImageHeaderParser$ImageType.ANIMATED_WEBP && (Build.VERSION.SDK_INT < 31 || z5 != ImageHeaderParser$ImageType.ANIMATED_AVIF)) {
                    return false;
                }
                return true;
            default:
                g gVar = this.f21835b;
                ImageHeaderParser$ImageType y5 = e.y((ArrayList) gVar.f21504l, (InputStream) obj, (C0156f) gVar.f21505m);
                if (y5 != ImageHeaderParser$ImageType.ANIMATED_WEBP && (Build.VERSION.SDK_INT < 31 || y5 != ImageHeaderParser$ImageType.ANIMATED_AVIF)) {
                    return false;
                }
                return true;
        }
    }
}
