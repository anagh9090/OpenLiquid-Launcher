package a0;

import java.io.InputStream;

/* loaded from: classes.dex */
public final class f extends b {
    public f(byte[] bArr) {
        super(bArr);
        this.f4521k.mark(Integer.MAX_VALUE);
    }

    public final void c(long j6) {
        int i6 = this.f4522l;
        if (i6 > j6) {
            this.f4522l = 0;
            this.f4521k.reset();
        } else {
            j6 -= i6;
        }
        a((int) j6);
    }

    public f(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f4521k.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
