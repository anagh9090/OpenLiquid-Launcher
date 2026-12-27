package androidx.fragment.app;

import java.io.Writer;

/* loaded from: classes.dex */
public final class K extends Writer implements AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final StringBuilder f6084k = new StringBuilder(128);

    public final void a() {
        StringBuilder sb = this.f6084k;
        if (sb.length() > 0) {
            sb.toString();
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        a();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i6, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            char c6 = cArr[i6 + i8];
            if (c6 == '\n') {
                a();
            } else {
                this.f6084k.append(c6);
            }
        }
    }
}
