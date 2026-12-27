package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class JE extends YB {

    /* renamed from: j, reason: collision with root package name */
    public long f8860j;

    /* renamed from: k, reason: collision with root package name */
    public int f8861k;

    /* renamed from: l, reason: collision with root package name */
    public int f8862l;

    @Override // com.google.android.gms.internal.ads.YB
    public final void j() {
        super.j();
        this.f8861k = 0;
    }

    public final boolean n(YB yb) {
        ByteBuffer byteBuffer;
        K.M(!yb.g(1073741824));
        K.M(!yb.g(268435456));
        K.M(!yb.g(4));
        if (o()) {
            if (this.f8861k < this.f8862l) {
                ByteBuffer byteBuffer2 = yb.e;
                if (byteBuffer2 != null && (byteBuffer = this.e) != null) {
                    if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        }
        int i6 = this.f8861k;
        this.f8861k = i6 + 1;
        if (i6 == 0) {
            this.g = yb.g;
            if (yb.g(1)) {
                this.f13330b = 1;
            }
        }
        ByteBuffer byteBuffer3 = yb.e;
        if (byteBuffer3 != null) {
            k(byteBuffer3.remaining());
            this.e.put(byteBuffer3);
        }
        this.f8860j = yb.g;
        return true;
    }

    public final boolean o() {
        return this.f8861k > 0;
    }
}
