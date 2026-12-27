package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.qC, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1123qC implements W3 {

    /* renamed from: r, reason: collision with root package name */
    public static final Ct f13790r = Ct.w(AbstractC1123qC.class);

    /* renamed from: k, reason: collision with root package name */
    public final String f13791k;

    /* renamed from: n, reason: collision with root package name */
    public ByteBuffer f13794n;

    /* renamed from: o, reason: collision with root package name */
    public long f13795o;

    /* renamed from: q, reason: collision with root package name */
    public C0650fe f13797q;

    /* renamed from: p, reason: collision with root package name */
    public long f13796p = -1;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13793m = true;

    /* renamed from: l, reason: collision with root package name */
    public boolean f13792l = true;

    public AbstractC1123qC(String str) {
        this.f13791k = str;
    }

    @Override // com.google.android.gms.internal.ads.W3
    public final void a(C0650fe c0650fe, ByteBuffer byteBuffer, long j6, U3 u32) {
        this.f13795o = c0650fe.c();
        byteBuffer.remaining();
        this.f13796p = j6;
        this.f13797q = c0650fe;
        c0650fe.f12124k.position((int) (c0650fe.c() + j6));
        this.f13793m = false;
        this.f13792l = false;
        d();
    }

    public final synchronized void b() {
        String str;
        try {
            if (!this.f13793m) {
                try {
                    Ct ct = f13790r;
                    String str2 = this.f13791k;
                    if (str2.length() != 0) {
                        str = "mem mapping ".concat(str2);
                    } else {
                        str = new String("mem mapping ");
                    }
                    ct.o(str);
                    C0650fe c0650fe = this.f13797q;
                    long j6 = this.f13795o;
                    long j7 = this.f13796p;
                    int i6 = (int) j6;
                    ByteBuffer byteBuffer = c0650fe.f12124k;
                    int position = byteBuffer.position();
                    byteBuffer.position(i6);
                    ByteBuffer slice = byteBuffer.slice();
                    slice.limit((int) j7);
                    byteBuffer.position(position);
                    this.f13794n = slice;
                    this.f13793m = true;
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract void c(ByteBuffer byteBuffer);

    public final synchronized void d() {
        String str;
        try {
            b();
            Ct ct = f13790r;
            String str2 = this.f13791k;
            if (str2.length() != 0) {
                str = "parsing details of ".concat(str2);
            } else {
                str = new String("parsing details of ");
            }
            ct.o(str);
            ByteBuffer byteBuffer = this.f13794n;
            if (byteBuffer != null) {
                this.f13792l = true;
                byteBuffer.rewind();
                c(byteBuffer);
                if (byteBuffer.remaining() > 0) {
                    byteBuffer.slice();
                }
                this.f13794n = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
