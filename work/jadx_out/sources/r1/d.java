package r1;

import X0.f;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class d implements f {

    /* renamed from: b, reason: collision with root package name */
    public final Object f23885b;

    public d(Object obj) {
        s1.f.c(obj, "Argument must not be null");
        this.f23885b = obj;
    }

    @Override // X0.f
    public final void a(MessageDigest messageDigest) {
        messageDigest.update(this.f23885b.toString().getBytes(f.f4038a));
    }

    @Override // X0.f
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f23885b.equals(((d) obj).f23885b);
        }
        return false;
    }

    @Override // X0.f
    public final int hashCode() {
        return this.f23885b.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.f23885b + '}';
    }
}
