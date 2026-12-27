package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class YB extends AbstractC1024o1 {

    /* renamed from: c, reason: collision with root package name */
    public A0 f11030c;

    /* renamed from: d, reason: collision with root package name */
    public final C0990nB f11031d = new C0990nB();
    public ByteBuffer e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f11032f;
    public long g;

    /* renamed from: h, reason: collision with root package name */
    public ByteBuffer f11033h;

    /* renamed from: i, reason: collision with root package name */
    public final int f11034i;

    static {
        G7.a("media3.decoder");
    }

    public YB(int i6) {
        this.f11034i = i6;
    }

    public void j() {
        this.f13330b = 0;
        ByteBuffer byteBuffer = this.e;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f11033h;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f11032f = false;
    }

    public final void k(int i6) {
        ByteBuffer byteBuffer = this.e;
        if (byteBuffer == null) {
            this.e = m(i6);
            return;
        }
        int capacity = byteBuffer.capacity();
        int position = byteBuffer.position();
        int i7 = i6 + position;
        if (capacity >= i7) {
            this.e = byteBuffer;
            return;
        }
        ByteBuffer m5 = m(i7);
        m5.order(byteBuffer.order());
        if (position > 0) {
            byteBuffer.flip();
            m5.put(byteBuffer);
        }
        this.e = m5;
    }

    public final void l() {
        ByteBuffer byteBuffer = this.e;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f11033h;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public final ByteBuffer m(int i6) {
        int capacity;
        int i7 = this.f11034i;
        if (i7 == 1) {
            return ByteBuffer.allocate(i6);
        }
        if (i7 == 2) {
            return ByteBuffer.allocateDirect(i6);
        }
        ByteBuffer byteBuffer = this.e;
        if (byteBuffer == null) {
            capacity = 0;
        } else {
            capacity = byteBuffer.capacity();
        }
        throw new IllegalStateException("Buffer too small (" + capacity + " < " + i6 + ")");
    }
}
