package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.fe, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0650fe implements AutoCloseable, Closeable {

    /* renamed from: k, reason: collision with root package name */
    public final ByteBuffer f12124k;

    public C0650fe(ByteBuffer byteBuffer) {
        this.f12124k = byteBuffer.duplicate();
    }

    public final int a(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2 = this.f12124k;
        if (byteBuffer2.remaining() == 0 && byteBuffer.remaining() > 0) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), byteBuffer2.remaining());
        byte[] bArr = new byte[min];
        byteBuffer2.get(bArr);
        byteBuffer.put(bArr);
        return min;
    }

    public final long c() {
        return this.f12124k.position();
    }

    @Override // java.lang.AutoCloseable, java.io.Closeable
    public final void close() {
    }
}
