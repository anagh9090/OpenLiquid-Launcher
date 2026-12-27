package com.bumptech.glide.load.data;

import a1.C0156f;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public final class c extends OutputStream implements AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final FileOutputStream f6824k;

    /* renamed from: l, reason: collision with root package name */
    public byte[] f6825l;

    /* renamed from: m, reason: collision with root package name */
    public final C0156f f6826m;

    /* renamed from: n, reason: collision with root package name */
    public int f6827n;

    public c(FileOutputStream fileOutputStream, C0156f c0156f) {
        this.f6824k = fileOutputStream;
        this.f6826m = c0156f;
        this.f6825l = (byte[]) c0156f.d(65536, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        FileOutputStream fileOutputStream = this.f6824k;
        try {
            flush();
            fileOutputStream.close();
            byte[] bArr = this.f6825l;
            if (bArr != null) {
                this.f6826m.h(bArr);
                this.f6825l = null;
            }
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        int i6 = this.f6827n;
        FileOutputStream fileOutputStream = this.f6824k;
        if (i6 > 0) {
            fileOutputStream.write(this.f6825l, 0, i6);
            this.f6827n = 0;
        }
        fileOutputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i6) {
        byte[] bArr = this.f6825l;
        int i7 = this.f6827n;
        int i8 = i7 + 1;
        this.f6827n = i8;
        bArr[i7] = (byte) i6;
        if (i8 != bArr.length || i8 <= 0) {
            return;
        }
        this.f6824k.write(bArr, 0, i8);
        this.f6827n = 0;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i6, int i7) {
        int i8 = 0;
        do {
            int i9 = i7 - i8;
            int i10 = i6 + i8;
            int i11 = this.f6827n;
            FileOutputStream fileOutputStream = this.f6824k;
            if (i11 == 0 && i9 >= this.f6825l.length) {
                fileOutputStream.write(bArr, i10, i9);
                return;
            }
            int min = Math.min(i9, this.f6825l.length - i11);
            System.arraycopy(bArr, i10, this.f6825l, this.f6827n, min);
            int i12 = this.f6827n + min;
            this.f6827n = i12;
            i8 += min;
            byte[] bArr2 = this.f6825l;
            if (i12 == bArr2.length && i12 > 0) {
                fileOutputStream.write(bArr2, 0, i12);
                this.f6827n = 0;
            }
        } while (i8 < i7);
    }
}
