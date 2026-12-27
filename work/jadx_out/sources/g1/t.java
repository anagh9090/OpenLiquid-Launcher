package g1;

import a1.C0156f;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;
import s1.C2110a;

/* loaded from: classes.dex */
public final class t implements X0.e {
    @Override // X0.e
    public final ImageHeaderParser$ImageType a(ByteBuffer byteBuffer) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // X0.e
    public final int b(ByteBuffer byteBuffer, C0156f c0156f) {
        AtomicReference atomicReference = s1.b.f23977a;
        return d(new C2110a(byteBuffer), c0156f);
    }

    @Override // X0.e
    public final ImageHeaderParser$ImageType c(InputStream inputStream) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // X0.e
    public final int d(InputStream inputStream, C0156f c0156f) {
        int c6 = new a0.g(inputStream).c();
        if (c6 == 0) {
            return -1;
        }
        return c6;
    }
}
