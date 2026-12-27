package a0;

import android.media.MediaDataSource;
import java.io.IOException;

/* renamed from: a0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0150a extends MediaDataSource implements AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public long f4519k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f f4520l;

    public C0150a(f fVar) {
        this.f4520l = fVar;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j6, byte[] bArr, int i6, int i7) {
        if (i7 == 0) {
            return 0;
        }
        if (j6 < 0) {
            return -1;
        }
        try {
            long j7 = this.f4519k;
            if (j7 != j6) {
                if (j7 >= 0 && j6 >= j7 + this.f4520l.f4521k.available()) {
                    return -1;
                }
                this.f4520l.c(j6);
                this.f4519k = j6;
            }
            if (i7 > this.f4520l.f4521k.available()) {
                i7 = this.f4520l.f4521k.available();
            }
            int read = this.f4520l.read(bArr, i6, i7);
            if (read >= 0) {
                this.f4519k += read;
                return read;
            }
        } catch (IOException unused) {
        }
        this.f4519k = -1L;
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
