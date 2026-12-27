package g1;

import android.media.MediaDataSource;
import java.nio.ByteBuffer;

/* renamed from: g1.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1749B extends MediaDataSource implements AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f21429k;

    public C1749B(ByteBuffer byteBuffer) {
        this.f21429k = byteBuffer;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return this.f21429k.limit();
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j6, byte[] bArr, int i6, int i7) {
        if (j6 >= this.f21429k.limit()) {
            return -1;
        }
        this.f21429k.position((int) j6);
        int min = Math.min(i7, this.f21429k.remaining());
        this.f21429k.get(bArr, i6, min);
        return min;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
