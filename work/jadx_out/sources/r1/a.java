package r1;

import X0.f;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import s1.m;

/* loaded from: classes.dex */
public final class a implements f {

    /* renamed from: b, reason: collision with root package name */
    public final int f23881b;

    /* renamed from: c, reason: collision with root package name */
    public final f f23882c;

    public a(int i6, f fVar) {
        this.f23881b = i6;
        this.f23882c = fVar;
    }

    @Override // X0.f
    public final void a(MessageDigest messageDigest) {
        this.f23882c.a(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f23881b).array());
    }

    @Override // X0.f
    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f23881b == aVar.f23881b && this.f23882c.equals(aVar.f23882c)) {
                return true;
            }
        }
        return false;
    }

    @Override // X0.f
    public final int hashCode() {
        return m.h(this.f23881b, this.f23882c);
    }
}
