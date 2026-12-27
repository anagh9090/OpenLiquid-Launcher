package g1;

import a1.InterfaceC0151a;
import android.graphics.Bitmap;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class u extends AbstractC1756e {

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f21475b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(X0.f.f4038a);

    @Override // X0.f
    public final void a(MessageDigest messageDigest) {
        messageDigest.update(f21475b);
    }

    @Override // g1.AbstractC1756e
    public final Bitmap c(InterfaceC0151a interfaceC0151a, Bitmap bitmap, int i6, int i7) {
        return y.b(interfaceC0151a, bitmap, i6, i7);
    }

    @Override // X0.f
    public final boolean equals(Object obj) {
        return obj instanceof u;
    }

    @Override // X0.f
    public final int hashCode() {
        return 1572326941;
    }
}
