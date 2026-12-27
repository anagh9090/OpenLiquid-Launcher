package androidx.emoji2.text;

import O.F;
import java.nio.ByteBuffer;
import m3.C1956d;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f5970d = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    public final int f5971a;

    /* renamed from: b, reason: collision with root package name */
    public final C1956d f5972b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f5973c = 0;

    public k(C1956d c1956d, int i6) {
        this.f5972b = c1956d;
        this.f5971a = i6;
    }

    public final int a(int i6) {
        Y.a b2 = b();
        int a6 = b2.a(16);
        if (a6 != 0) {
            ByteBuffer byteBuffer = (ByteBuffer) b2.f2205n;
            int i7 = a6 + b2.f2202k;
            return byteBuffer.getInt((i6 * 4) + byteBuffer.getInt(i7) + i7 + 4);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [O.F, java.lang.Object] */
    public final Y.a b() {
        ThreadLocal threadLocal = f5970d;
        Y.a aVar = (Y.a) threadLocal.get();
        Y.a aVar2 = aVar;
        if (aVar == null) {
            ?? f6 = new F();
            threadLocal.set(f6);
            aVar2 = f6;
        }
        Y.b bVar = (Y.b) this.f5972b.f22832l;
        int a6 = bVar.a(6);
        if (a6 != 0) {
            int i6 = a6 + bVar.f2202k;
            int i7 = (this.f5971a * 4) + ((ByteBuffer) bVar.f2205n).getInt(i6) + i6 + 4;
            int i8 = ((ByteBuffer) bVar.f2205n).getInt(i7) + i7;
            ByteBuffer byteBuffer = (ByteBuffer) bVar.f2205n;
            aVar2.f2205n = byteBuffer;
            if (byteBuffer != null) {
                aVar2.f2202k = i8;
                int i9 = i8 - byteBuffer.getInt(i8);
                aVar2.f2203l = i9;
                aVar2.f2204m = ((ByteBuffer) aVar2.f2205n).getShort(i9);
                return aVar2;
            }
            aVar2.f2202k = 0;
            aVar2.f2203l = 0;
            aVar2.f2204m = 0;
        }
        return aVar2;
    }

    public final String toString() {
        int i6;
        int i7;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        Y.a b2 = b();
        int a6 = b2.a(4);
        if (a6 != 0) {
            i6 = ((ByteBuffer) b2.f2205n).getInt(a6 + b2.f2202k);
        } else {
            i6 = 0;
        }
        sb.append(Integer.toHexString(i6));
        sb.append(", codepoints:");
        Y.a b6 = b();
        int a7 = b6.a(16);
        if (a7 != 0) {
            int i8 = a7 + b6.f2202k;
            i7 = ((ByteBuffer) b6.f2205n).getInt(((ByteBuffer) b6.f2205n).getInt(i8) + i8);
        } else {
            i7 = 0;
        }
        for (int i9 = 0; i9 < i7; i9++) {
            sb.append(Integer.toHexString(a(i9)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
