package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.Date;

/* loaded from: classes.dex */
public final class Y3 extends AbstractC1123qC {

    /* renamed from: A, reason: collision with root package name */
    public long f11005A;

    /* renamed from: s, reason: collision with root package name */
    public int f11006s;

    /* renamed from: t, reason: collision with root package name */
    public Date f11007t;

    /* renamed from: u, reason: collision with root package name */
    public Date f11008u;

    /* renamed from: v, reason: collision with root package name */
    public long f11009v;

    /* renamed from: w, reason: collision with root package name */
    public long f11010w;

    /* renamed from: x, reason: collision with root package name */
    public double f11011x;

    /* renamed from: y, reason: collision with root package name */
    public float f11012y;

    /* renamed from: z, reason: collision with root package name */
    public C1298uC f11013z;

    @Override // com.google.android.gms.internal.ads.AbstractC1123qC
    public final void c(ByteBuffer byteBuffer) {
        int i6 = byteBuffer.get();
        if (i6 < 0) {
            i6 += 256;
        }
        this.f11006s = i6;
        byteBuffer.get();
        byteBuffer.get();
        byteBuffer.get();
        if (!this.f13792l) {
            d();
        }
        if (this.f11006s == 1) {
            this.f11007t = At.i(L.d0(byteBuffer));
            this.f11008u = At.i(L.d0(byteBuffer));
            this.f11009v = L.Y(byteBuffer);
            this.f11010w = L.d0(byteBuffer);
        } else {
            this.f11007t = At.i(L.Y(byteBuffer));
            this.f11008u = At.i(L.Y(byteBuffer));
            this.f11009v = L.Y(byteBuffer);
            this.f11010w = L.Y(byteBuffer);
        }
        this.f11011x = L.w(byteBuffer);
        byteBuffer.get(new byte[2]);
        this.f11012y = ((short) ((r1[1] & 255) | ((short) (65280 & (r1[0] << 8))))) / 256.0f;
        byteBuffer.get();
        byteBuffer.get();
        L.Y(byteBuffer);
        L.Y(byteBuffer);
        this.f11013z = new C1298uC(L.w(byteBuffer), L.w(byteBuffer), L.w(byteBuffer), L.w(byteBuffer), L.a(byteBuffer), L.a(byteBuffer), L.a(byteBuffer), L.w(byteBuffer), L.w(byteBuffer));
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        this.f11005A = L.Y(byteBuffer);
    }

    public final String toString() {
        return "MovieHeaderBox[creationTime=" + this.f11007t + ";modificationTime=" + this.f11008u + ";timescale=" + this.f11009v + ";duration=" + this.f11010w + ";rate=" + this.f11011x + ";volume=" + this.f11012y + ";matrix=" + this.f11013z + ";nextTrackId=" + this.f11005A + "]";
    }
}
