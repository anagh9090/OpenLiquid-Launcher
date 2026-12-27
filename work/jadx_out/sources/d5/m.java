package d5;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* loaded from: classes.dex */
public final class m implements v, AutoCloseable {

    /* renamed from: k, reason: collision with root package name */
    public final q f21232k;

    /* renamed from: l, reason: collision with root package name */
    public final Inflater f21233l;

    /* renamed from: m, reason: collision with root package name */
    public int f21234m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f21235n;

    public m(q qVar, Inflater inflater) {
        this.f21232k = qVar;
        this.f21233l = inflater;
    }

    @Override // d5.v
    public final x b() {
        return this.f21232k.f21244l.b();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f21235n) {
            return;
        }
        this.f21233l.end();
        this.f21235n = true;
        this.f21232k.close();
    }

    @Override // d5.v
    public final long m(f fVar, long j6) {
        boolean z5;
        if (!this.f21235n) {
            do {
                Inflater inflater = this.f21233l;
                boolean needsInput = inflater.needsInput();
                q qVar = this.f21232k;
                z5 = false;
                if (needsInput) {
                    int i6 = this.f21234m;
                    if (i6 != 0) {
                        int remaining = i6 - inflater.getRemaining();
                        this.f21234m -= remaining;
                        qVar.C(remaining);
                    }
                    if (inflater.getRemaining() == 0) {
                        if (qVar.a()) {
                            z5 = true;
                        } else {
                            r rVar = qVar.f21243k.f21219k;
                            int i7 = rVar.f21248c;
                            int i8 = rVar.f21247b;
                            int i9 = i7 - i8;
                            this.f21234m = i9;
                            inflater.setInput(rVar.f21246a, i8, i9);
                        }
                    } else {
                        throw new IllegalStateException("?");
                    }
                }
                try {
                    r M5 = fVar.M(1);
                    int inflate = inflater.inflate(M5.f21246a, M5.f21248c, (int) Math.min(8192L, 8192 - M5.f21248c));
                    if (inflate > 0) {
                        M5.f21248c += inflate;
                        long j7 = inflate;
                        fVar.f21220l += j7;
                        return j7;
                    }
                    if (!inflater.finished() && !inflater.needsDictionary()) {
                    }
                    int i10 = this.f21234m;
                    if (i10 != 0) {
                        int remaining2 = i10 - inflater.getRemaining();
                        this.f21234m -= remaining2;
                        qVar.C(remaining2);
                    }
                    if (M5.f21247b == M5.f21248c) {
                        fVar.f21219k = M5.a();
                        s.a(M5);
                        return -1L;
                    }
                    return -1L;
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            } while (!z5);
            throw new EOFException("source exhausted prematurely");
        }
        throw new IllegalStateException("closed");
    }
}
