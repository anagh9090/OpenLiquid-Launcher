package T4;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* loaded from: classes.dex */
public final class I extends Reader implements AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final d5.h f3354k;

    /* renamed from: l, reason: collision with root package name */
    public final Charset f3355l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3356m;

    /* renamed from: n, reason: collision with root package name */
    public InputStreamReader f3357n;

    public I(d5.h hVar, Charset charset) {
        this.f3354k = hVar;
        this.f3355l = charset;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f3356m = true;
        InputStreamReader inputStreamReader = this.f3357n;
        if (inputStreamReader != null) {
            inputStreamReader.close();
        } else {
            this.f3354k.close();
        }
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i6, int i7) {
        Charset charset;
        if (!this.f3356m) {
            InputStreamReader inputStreamReader = this.f3357n;
            if (inputStreamReader == null) {
                d5.o oVar = U4.b.e;
                d5.h hVar = this.f3354k;
                int x2 = hVar.x(oVar);
                if (x2 != -1) {
                    if (x2 != 0) {
                        if (x2 != 1) {
                            if (x2 != 2) {
                                if (x2 != 3) {
                                    if (x2 == 4) {
                                        charset = U4.b.g;
                                    } else {
                                        throw new AssertionError();
                                    }
                                } else {
                                    charset = U4.b.f3590f;
                                }
                            } else {
                                charset = StandardCharsets.UTF_16LE;
                            }
                        } else {
                            charset = StandardCharsets.UTF_16BE;
                        }
                    } else {
                        charset = StandardCharsets.UTF_8;
                    }
                } else {
                    charset = this.f3355l;
                }
                InputStreamReader inputStreamReader2 = new InputStreamReader(hVar.w(), charset);
                this.f3357n = inputStreamReader2;
                inputStreamReader = inputStreamReader2;
            }
            return inputStreamReader.read(cArr, i6, i7);
        }
        throw new IOException("Stream closed");
    }
}
