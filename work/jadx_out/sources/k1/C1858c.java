package k1;

import X0.m;
import Z0.z;
import android.content.Context;
import android.graphics.Bitmap;
import g1.C1755d;
import java.security.MessageDigest;

/* renamed from: k1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1858c implements m {

    /* renamed from: b, reason: collision with root package name */
    public final m f21972b;

    public C1858c(m mVar) {
        s1.f.c(mVar, "Argument must not be null");
        this.f21972b = mVar;
    }

    @Override // X0.f
    public final void a(MessageDigest messageDigest) {
        this.f21972b.a(messageDigest);
    }

    @Override // X0.m
    public final z b(Context context, z zVar, int i6, int i7) {
        C1857b c1857b = (C1857b) zVar.get();
        z c1755d = new C1755d(com.bumptech.glide.c.b(context).f6755k, ((C1861f) c1857b.f21962k.f671b).f21986l);
        m mVar = this.f21972b;
        z b2 = mVar.b(context, c1755d, i6, i7);
        if (!c1755d.equals(b2)) {
            c1755d.e();
        }
        ((C1861f) c1857b.f21962k.f671b).c(mVar, (Bitmap) b2.get());
        return zVar;
    }

    @Override // X0.f
    public final boolean equals(Object obj) {
        if (obj instanceof C1858c) {
            return this.f21972b.equals(((C1858c) obj).f21972b);
        }
        return false;
    }

    @Override // X0.f
    public final int hashCode() {
        return this.f21972b.hashCode();
    }
}
