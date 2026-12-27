package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class V3 extends AbstractC1166rC {
    static {
        Ct.w(V3.class);
    }

    public V3(C0650fe c0650fe, C0694ge c0694ge) {
        ByteBuffer byteBuffer = c0650fe.f12124k;
        long limit = byteBuffer.limit();
        this.f13940l = c0650fe;
        this.f13942n = c0650fe.c();
        byteBuffer.position((int) (c0650fe.c() + limit));
        this.f13943o = c0650fe.c();
        this.f13939k = c0694ge;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1166rC, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // com.google.android.gms.internal.ads.AbstractC1166rC
    public final String toString() {
        String obj = this.f13940l.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(obj).length() + 7);
        sb.append("model(");
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
