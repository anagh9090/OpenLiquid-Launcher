package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class HA implements Cloneable {

    /* renamed from: k, reason: collision with root package name */
    public final JA f8545k;

    /* renamed from: l, reason: collision with root package name */
    public JA f8546l;

    public HA(JA ja) {
        this.f8545k = ja;
        if (!ja.s()) {
            this.f8546l = ja.n();
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    public final void a(byte[] bArr, CA ca) {
        int length = bArr.length;
        e();
        try {
            C0772iB.f12463c.a(this.f8546l.getClass()).c(this.f8546l, bArr, 0, length, new C0413a2(ca));
        } catch (TA e) {
            throw e;
        } catch (IOException e4) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e4);
        } catch (IndexOutOfBoundsException unused) {
            throw TA.e();
        }
    }

    public final JA b() {
        JA d6 = d();
        d6.getClass();
        if (JA.r(d6, true)) {
            return d6;
        }
        throw new C1209sB();
    }

    public final Object clone() {
        HA ha = (HA) this.f8545k.u(5, null);
        ha.f8546l = d();
        return ha;
    }

    public final JA d() {
        if (!this.f8546l.s()) {
            return this.f8546l;
        }
        JA ja = this.f8546l;
        ja.getClass();
        C0772iB.f12463c.a(ja.getClass()).b(ja);
        ja.k();
        return this.f8546l;
    }

    public final void e() {
        if (!this.f8546l.s()) {
            JA n2 = this.f8545k.n();
            C0772iB.f12463c.a(n2.getClass()).f(n2, this.f8546l);
            this.f8546l = n2;
        }
    }
}
