package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.jE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0817jE extends AbstractC0915lh {

    /* renamed from: i, reason: collision with root package name */
    public int[] f12615i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f12616j;

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public final void b(ByteBuffer byteBuffer) {
        int[] iArr = this.f12616j;
        iArr.getClass();
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer i6 = i(((limit - position) / this.f12967b.f8741d) * this.f12968c.f8741d);
        while (position < limit) {
            for (int i7 : iArr) {
                i6.putShort(byteBuffer.getShort(i7 + i7 + position));
            }
            position += this.f12967b.f8741d;
        }
        byteBuffer.position(limit);
        i6.flip();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0915lh
    public final Ig d(Ig ig) {
        boolean z5;
        boolean z6;
        int[] iArr = this.f12615i;
        if (iArr == null) {
            return Ig.e;
        }
        if (ig.f8740c == 2) {
            int length = iArr.length;
            int i6 = ig.f8739b;
            if (i6 != length) {
                z5 = true;
            } else {
                z5 = false;
            }
            int i7 = 0;
            while (true) {
                int length2 = iArr.length;
                if (i7 < length2) {
                    int i8 = iArr[i7];
                    if (i8 < i6) {
                        if (i8 != i7) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z5 |= z6;
                        i7++;
                    } else {
                        throw new Vg(ig);
                    }
                } else {
                    if (z5) {
                        return new Ig(ig.f8738a, length2, 2);
                    }
                    return Ig.e;
                }
            }
        } else {
            throw new Vg(ig);
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0915lh
    public final void k() {
        this.f12616j = this.f12615i;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0915lh
    public final void m() {
        this.f12616j = null;
        this.f12615i = null;
    }
}
