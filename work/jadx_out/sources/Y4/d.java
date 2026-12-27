package Y4;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class d extends a {

    /* renamed from: n, reason: collision with root package name */
    public long f4138n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ g f4139o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, long j6) {
        super(gVar);
        this.f4139o = gVar;
        this.f4138n = j6;
        if (j6 == 0) {
            a();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z5;
        if (this.f4129l) {
            return;
        }
        if (this.f4138n != 0) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            try {
                z5 = U4.b.p(this, 100);
            } catch (IOException unused) {
                z5 = false;
            }
            if (!z5) {
                this.f4139o.f4145b.i();
                a();
            }
        }
        this.f4129l = true;
    }

    @Override // Y4.a, d5.v
    public final long m(d5.f fVar, long j6) {
        if (!this.f4129l) {
            long j7 = this.f4138n;
            if (j7 == 0) {
                return -1L;
            }
            long m5 = super.m(fVar, Math.min(j7, 8192L));
            if (m5 != -1) {
                long j8 = this.f4138n - m5;
                this.f4138n = j8;
                if (j8 == 0) {
                    a();
                }
                return m5;
            }
            this.f4139o.f4145b.i();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a();
            throw protocolException;
        }
        throw new IllegalStateException("closed");
    }
}
