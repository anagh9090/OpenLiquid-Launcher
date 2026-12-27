package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.yE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1476yE extends AbstractC0915lh {

    /* renamed from: i, reason: collision with root package name */
    public static final int f15531i = Float.floatToIntBits(Float.NaN);

    public static void n(int i6, ByteBuffer byteBuffer) {
        int floatToIntBits = Float.floatToIntBits((float) (i6 * 4.656612875245797E-10d));
        if (floatToIntBits == f15531i) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public final void b(ByteBuffer byteBuffer) {
        ByteBuffer i6;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i7 = limit - position;
        int i8 = this.f12967b.f8740c;
        if (i8 != 21) {
            if (i8 != 22) {
                if (i8 != 1342177280) {
                    if (i8 == 1610612736) {
                        i6 = i(i7);
                        while (position < limit) {
                            int i9 = byteBuffer.get(position + 3) & 255;
                            int i10 = (byteBuffer.get(position + 2) & 255) << 8;
                            n(i9 | i10 | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position) & 255) << 24), i6);
                            position += 4;
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    i6 = i((i7 / 3) * 4);
                    while (position < limit) {
                        n(((byteBuffer.get(position + 2) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position) & 255) << 24), i6);
                        position += 3;
                    }
                }
            } else {
                i6 = i(i7);
                while (position < limit) {
                    int i11 = byteBuffer.get(position) & 255;
                    int i12 = (byteBuffer.get(position + 1) & 255) << 8;
                    n(i11 | i12 | ((byteBuffer.get(position + 2) & 255) << 16) | ((byteBuffer.get(position + 3) & 255) << 24), i6);
                    position += 4;
                }
            }
        } else {
            i6 = i((i7 / 3) * 4);
            while (position < limit) {
                n(((byteBuffer.get(position) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position + 2) & 255) << 24), i6);
                position += 3;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        i6.flip();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0915lh
    public final Ig d(Ig ig) {
        int i6 = AbstractC1230sp.f14158a;
        int i7 = ig.f8740c;
        if (i7 != 21 && i7 != 1342177280 && i7 != 22 && i7 != 1610612736) {
            if (i7 == 4) {
                return Ig.e;
            }
            throw new Vg(ig);
        }
        return new Ig(ig.f8738a, ig.f8739b, 4);
    }
}
