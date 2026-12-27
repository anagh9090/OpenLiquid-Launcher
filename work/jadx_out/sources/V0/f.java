package V0;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class f implements Closeable, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final FileInputStream f3660k;

    /* renamed from: l, reason: collision with root package name */
    public final Charset f3661l;

    /* renamed from: m, reason: collision with root package name */
    public byte[] f3662m;

    /* renamed from: n, reason: collision with root package name */
    public int f3663n;

    /* renamed from: o, reason: collision with root package name */
    public int f3664o;

    public f(FileInputStream fileInputStream, Charset charset) {
        if (charset != null) {
            if (charset.equals(g.f3665a)) {
                this.f3660k = fileInputStream;
                this.f3661l = charset;
                this.f3662m = new byte[8192];
                return;
            }
            throw new IllegalArgumentException("Unsupported encoding");
        }
        throw null;
    }

    public final String a() {
        int i6;
        synchronized (this.f3660k) {
            try {
                byte[] bArr = this.f3662m;
                if (bArr != null) {
                    if (this.f3663n >= this.f3664o) {
                        int read = this.f3660k.read(bArr, 0, bArr.length);
                        if (read != -1) {
                            this.f3663n = 0;
                            this.f3664o = read;
                        } else {
                            throw new EOFException();
                        }
                    }
                    for (int i7 = this.f3663n; i7 != this.f3664o; i7++) {
                        byte[] bArr2 = this.f3662m;
                        if (bArr2[i7] == 10) {
                            int i8 = this.f3663n;
                            if (i7 != i8) {
                                i6 = i7 - 1;
                                if (bArr2[i6] == 13) {
                                    String str = new String(bArr2, i8, i6 - i8, this.f3661l.name());
                                    this.f3663n = i7 + 1;
                                    return str;
                                }
                            }
                            i6 = i7;
                            String str2 = new String(bArr2, i8, i6 - i8, this.f3661l.name());
                            this.f3663n = i7 + 1;
                            return str2;
                        }
                    }
                    e eVar = new e(this, (this.f3664o - this.f3663n) + 80);
                    while (true) {
                        byte[] bArr3 = this.f3662m;
                        int i9 = this.f3663n;
                        eVar.write(bArr3, i9, this.f3664o - i9);
                        this.f3664o = -1;
                        byte[] bArr4 = this.f3662m;
                        int read2 = this.f3660k.read(bArr4, 0, bArr4.length);
                        if (read2 != -1) {
                            this.f3663n = 0;
                            this.f3664o = read2;
                            for (int i10 = 0; i10 != this.f3664o; i10++) {
                                byte[] bArr5 = this.f3662m;
                                if (bArr5[i10] == 10) {
                                    int i11 = this.f3663n;
                                    if (i10 != i11) {
                                        eVar.write(bArr5, i11, i10 - i11);
                                    }
                                    this.f3663n = i10 + 1;
                                    return eVar.toString();
                                }
                            }
                        } else {
                            throw new EOFException();
                        }
                    }
                } else {
                    throw new IOException("LineReader is closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f3660k) {
            try {
                if (this.f3662m != null) {
                    this.f3662m = null;
                    this.f3660k.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
