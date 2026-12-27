package g1;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* renamed from: g1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1761j implements InterfaceC1763l, X0.g {

    /* renamed from: k, reason: collision with root package name */
    public final ByteBuffer f21452k;

    public C1761j() {
        this.f21452k = ByteBuffer.allocate(4);
    }

    @Override // g1.InterfaceC1763l
    public long b(long j6) {
        ByteBuffer byteBuffer = this.f21452k;
        int min = (int) Math.min(byteBuffer.remaining(), j6);
        byteBuffer.position(byteBuffer.position() + min);
        return min;
    }

    @Override // X0.g
    public void d(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Integer num = (Integer) obj;
        if (num == null) {
            return;
        }
        messageDigest.update(bArr);
        synchronized (this.f21452k) {
            this.f21452k.position(0);
            messageDigest.update(this.f21452k.putInt(num.intValue()).array());
        }
    }

    @Override // g1.InterfaceC1763l
    public short m() {
        ByteBuffer byteBuffer = this.f21452k;
        if (byteBuffer.remaining() >= 1) {
            return (short) (byteBuffer.get() & 255);
        }
        throw new C1762k();
    }

    @Override // g1.InterfaceC1763l
    public int o() {
        return (m() << 8) | m();
    }

    @Override // g1.InterfaceC1763l
    public int s(int i6, byte[] bArr) {
        ByteBuffer byteBuffer = this.f21452k;
        int min = Math.min(i6, byteBuffer.remaining());
        if (min == 0) {
            return -1;
        }
        byteBuffer.get(bArr, 0, min);
        return min;
    }

    public C1761j(ByteBuffer byteBuffer) {
        this.f21452k = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }
}
