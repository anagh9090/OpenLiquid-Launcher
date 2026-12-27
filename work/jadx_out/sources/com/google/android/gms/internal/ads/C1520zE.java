package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.zE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1520zE extends AbstractC0915lh {

    /* renamed from: i, reason: collision with root package name */
    public int f15762i;

    /* renamed from: j, reason: collision with root package name */
    public int f15763j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f15764k;

    /* renamed from: l, reason: collision with root package name */
    public int f15765l;

    /* renamed from: m, reason: collision with root package name */
    public byte[] f15766m;

    /* renamed from: n, reason: collision with root package name */
    public int f15767n;

    /* renamed from: o, reason: collision with root package name */
    public long f15768o;

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public final void b(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i6 = limit - position;
        if (i6 != 0) {
            int min = Math.min(i6, this.f15765l);
            this.f15768o += min / this.f12967b.f8741d;
            this.f15765l -= min;
            byteBuffer.position(position + min);
            if (this.f15765l <= 0) {
                int i7 = i6 - min;
                int length = (this.f15767n + i7) - this.f15766m.length;
                ByteBuffer i8 = i(length);
                int max = Math.max(0, Math.min(length, this.f15767n));
                i8.put(this.f15766m, 0, max);
                int max2 = Math.max(0, Math.min(length - max, i7));
                byteBuffer.limit(byteBuffer.position() + max2);
                i8.put(byteBuffer);
                byteBuffer.limit(limit);
                int i9 = i7 - max2;
                int i10 = this.f15767n - max;
                this.f15767n = i10;
                byte[] bArr = this.f15766m;
                System.arraycopy(bArr, max, bArr, 0, i10);
                byteBuffer.get(this.f15766m, this.f15767n, i9);
                this.f15767n += i9;
                i8.flip();
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0915lh
    public final Ig d(Ig ig) {
        if (ig.f8740c == 2) {
            this.f15764k = true;
            if (this.f15762i == 0 && this.f15763j == 0) {
                return Ig.e;
            }
            return ig;
        }
        throw new Vg(ig);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0915lh, com.google.android.gms.internal.ads.InterfaceC0609eh
    public final ByteBuffer e() {
        int i6;
        if (super.g() && (i6 = this.f15767n) > 0) {
            i(i6).put(this.f15766m, 0, this.f15767n).flip();
            this.f15767n = 0;
        }
        return super.e();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0915lh, com.google.android.gms.internal.ads.InterfaceC0609eh
    public final boolean g() {
        return super.g() && this.f15767n == 0;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0915lh
    public final void k() {
        if (this.f15764k) {
            this.f15764k = false;
            int i6 = this.f15763j;
            int i7 = this.f12967b.f8741d;
            this.f15766m = new byte[i6 * i7];
            this.f15765l = this.f15762i * i7;
        }
        this.f15767n = 0;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0915lh
    public final void l() {
        if (this.f15764k) {
            if (this.f15767n > 0) {
                this.f15768o += r0 / this.f12967b.f8741d;
            }
            this.f15767n = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0915lh
    public final void m() {
        this.f15766m = AbstractC1230sp.f14162f;
    }
}
