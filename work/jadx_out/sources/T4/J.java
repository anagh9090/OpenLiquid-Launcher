package T4;

import java.io.Closeable;

/* loaded from: classes.dex */
public abstract class J implements Closeable, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public I f3358k;

    public abstract long a();

    public abstract t c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        U4.b.c(g());
    }

    public abstract d5.h g();
}
