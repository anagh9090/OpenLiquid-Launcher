package Y4;

import T4.r;
import d5.q;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class c extends a {

    /* renamed from: n, reason: collision with root package name */
    public final r f4134n;

    /* renamed from: o, reason: collision with root package name */
    public long f4135o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f4136p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ g f4137q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, r rVar) {
        super(gVar);
        this.f4137q = gVar;
        this.f4135o = -1L;
        this.f4136p = true;
        this.f4134n = rVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z5;
        if (this.f4129l) {
            return;
        }
        if (this.f4136p) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            try {
                z5 = U4.b.p(this, 100);
            } catch (IOException unused) {
                z5 = false;
            }
            if (!z5) {
                this.f4137q.f4145b.i();
                a();
            }
        }
        this.f4129l = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x006c, code lost:
    
        if (r9 == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0082, code lost:
    
        throw new java.lang.NumberFormatException(java.lang.String.format("Expected leading [0-9a-fA-F] character but was %#x", java.lang.Byte.valueOf(r6)));
     */
    @Override // Y4.a, d5.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m(d5.f fVar, long j6) {
        d5.f fVar2;
        long j7;
        if (!this.f4129l) {
            long j8 = -1;
            if (!this.f4136p) {
                return -1L;
            }
            long j9 = this.f4135o;
            g gVar = this.f4137q;
            if (j9 != 0 && j9 != -1) {
                j7 = -1;
            } else {
                if (j9 != -1) {
                    gVar.f4146c.z(Long.MAX_VALUE);
                }
                try {
                    q qVar = gVar.f4146c;
                    qVar.B(1L);
                    int i6 = 0;
                    while (true) {
                        int i7 = i6 + 1;
                        boolean A5 = qVar.A(i7);
                        fVar2 = qVar.f21243k;
                        if (A5) {
                            j7 = j8;
                            byte A6 = fVar2.A(i6);
                            if ((A6 < 48 || A6 > 57) && ((A6 < 97 || A6 > 102) && (A6 < 65 || A6 > 70))) {
                                break;
                            }
                            j8 = j7;
                            i6 = i7;
                        } else {
                            j7 = j8;
                            break;
                        }
                    }
                    this.f4135o = fVar2.E();
                    String trim = gVar.f4146c.z(Long.MAX_VALUE).trim();
                    if (this.f4135o >= 0 && (trim.isEmpty() || trim.startsWith(";"))) {
                        if (this.f4135o == 0) {
                            this.f4136p = false;
                            X4.d.d(gVar.f4144a.f3512r, this.f4134n, gVar.k());
                            a();
                        }
                        if (!this.f4136p) {
                            return j7;
                        }
                    } else {
                        throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f4135o + trim + "\"");
                    }
                } catch (NumberFormatException e) {
                    throw new ProtocolException(e.getMessage());
                }
            }
            long m5 = super.m(fVar, Math.min(8192L, this.f4135o));
            if (m5 != j7) {
                this.f4135o -= m5;
                return m5;
            }
            gVar.f4145b.i();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            a();
            throw protocolException;
        }
        throw new IllegalStateException("closed");
    }
}
