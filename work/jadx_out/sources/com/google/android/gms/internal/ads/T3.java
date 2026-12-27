package com.google.android.gms.internal.ads;

import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public final class T3 extends ByteArrayOutputStream implements AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final O3 f10278k;

    public T3(O3 o32, int i6) {
        this.f10278k = o32;
        ((ByteArrayOutputStream) this).buf = o32.i(Math.max(i6, 256));
    }

    public final void a(int i6) {
        int i7 = ((ByteArrayOutputStream) this).count;
        if (i7 + i6 <= ((ByteArrayOutputStream) this).buf.length) {
            return;
        }
        int i8 = i7 + i6;
        O3 o32 = this.f10278k;
        byte[] i9 = o32.i(i8 + i8);
        System.arraycopy(((ByteArrayOutputStream) this).buf, 0, i9, 0, ((ByteArrayOutputStream) this).count);
        o32.f(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = i9;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f10278k.f(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = null;
        super.close();
    }

    public final void finalize() {
        this.f10278k.f(((ByteArrayOutputStream) this).buf);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(int i6) {
        a(1);
        super.write(i6);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i6, int i7) {
        a(i7);
        super.write(bArr, i6, i7);
    }
}
