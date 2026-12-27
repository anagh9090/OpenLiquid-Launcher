package g1;

import a1.InterfaceC0151a;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.security.MessageDigest;
import k0.AbstractC1854a;

/* renamed from: g1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1759h extends AbstractC1756e {

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f21450b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(X0.f.f4038a);

    @Override // X0.f
    public final void a(MessageDigest messageDigest) {
        messageDigest.update(f21450b);
    }

    @Override // g1.AbstractC1756e
    public final Bitmap c(InterfaceC0151a interfaceC0151a, Bitmap bitmap, int i6, int i7) {
        float width;
        float j6;
        Bitmap.Config config;
        Paint paint = y.f21488a;
        if (bitmap.getWidth() == i6 && bitmap.getHeight() == i7) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float f6 = 0.0f;
        if (bitmap.getWidth() * i7 > bitmap.getHeight() * i6) {
            width = i7 / bitmap.getHeight();
            f6 = AbstractC1854a.j(bitmap.getWidth(), width, i6, 0.5f);
            j6 = 0.0f;
        } else {
            width = i6 / bitmap.getWidth();
            j6 = AbstractC1854a.j(bitmap.getHeight(), width, i7, 0.5f);
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (f6 + 0.5f), (int) (j6 + 0.5f));
        if (bitmap.getConfig() != null) {
            config = bitmap.getConfig();
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap b2 = interfaceC0151a.b(i6, i7, config);
        b2.setHasAlpha(bitmap.hasAlpha());
        y.a(bitmap, b2, matrix);
        return b2;
    }

    @Override // X0.f
    public final boolean equals(Object obj) {
        return obj instanceof C1759h;
    }

    @Override // X0.f
    public final int hashCode() {
        return -599754482;
    }
}
