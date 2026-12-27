package com.google.android.gms.internal.ads;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class UA extends InputStream {

    /* renamed from: k, reason: collision with root package name */
    public Iterator f10390k;

    /* renamed from: l, reason: collision with root package name */
    public ByteBuffer f10391l;

    /* renamed from: m, reason: collision with root package name */
    public int f10392m;

    /* renamed from: n, reason: collision with root package name */
    public int f10393n;

    /* renamed from: o, reason: collision with root package name */
    public int f10394o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f10395p;

    /* renamed from: q, reason: collision with root package name */
    public byte[] f10396q;

    /* renamed from: r, reason: collision with root package name */
    public int f10397r;

    /* renamed from: s, reason: collision with root package name */
    public long f10398s;

    public final void a(int i6) {
        int i7 = this.f10394o + i6;
        this.f10394o = i7;
        if (i7 == this.f10391l.limit()) {
            c();
        }
    }

    public final boolean c() {
        this.f10393n++;
        Iterator it = this.f10390k;
        if (!it.hasNext()) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) it.next();
        this.f10391l = byteBuffer;
        this.f10394o = byteBuffer.position();
        if (this.f10391l.hasArray()) {
            this.f10395p = true;
            this.f10396q = this.f10391l.array();
            this.f10397r = this.f10391l.arrayOffset();
        } else {
            this.f10395p = false;
            this.f10398s = AbstractC1473yB.f(this.f10391l);
            this.f10396q = null;
        }
        return true;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f10393n == this.f10392m) {
            return -1;
        }
        if (this.f10395p) {
            int i6 = this.f10396q[this.f10394o + this.f10397r] & 255;
            a(1);
            return i6;
        }
        int R02 = AbstractC1473yB.f15519c.R0(this.f10394o + this.f10398s) & 255;
        a(1);
        return R02;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i6, int i7) {
        if (this.f10393n == this.f10392m) {
            return -1;
        }
        int limit = this.f10391l.limit();
        int i8 = this.f10394o;
        int i9 = limit - i8;
        if (i7 > i9) {
            i7 = i9;
        }
        if (this.f10395p) {
            System.arraycopy(this.f10396q, i8 + this.f10397r, bArr, i6, i7);
            a(i7);
            return i7;
        }
        int position = this.f10391l.position();
        this.f10391l.position(this.f10394o);
        this.f10391l.get(bArr, i6, i7);
        this.f10391l.position(position);
        a(i7);
        return i7;
    }
}
