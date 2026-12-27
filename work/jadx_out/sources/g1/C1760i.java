package g1;

import a1.InterfaceC0151a;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;

/* renamed from: g1.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1760i extends AbstractC1756e {

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f21451b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(X0.f.f4038a);

    @Override // X0.f
    public final void a(MessageDigest messageDigest) {
        messageDigest.update(f21451b);
    }

    @Override // g1.AbstractC1756e
    public final Bitmap c(InterfaceC0151a interfaceC0151a, Bitmap bitmap, int i6, int i7) {
        Paint paint = y.f21488a;
        if (bitmap.getWidth() <= i6 && bitmap.getHeight() <= i7) {
            Log.isLoggable("TransformationUtils", 2);
            return bitmap;
        }
        Log.isLoggable("TransformationUtils", 2);
        return y.b(interfaceC0151a, bitmap, i6, i7);
    }

    @Override // X0.f
    public final boolean equals(Object obj) {
        return obj instanceof C1760i;
    }

    @Override // X0.f
    public final int hashCode() {
        return -670243078;
    }
}
