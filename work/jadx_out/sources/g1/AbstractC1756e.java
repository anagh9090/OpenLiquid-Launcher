package g1;

import a1.InterfaceC0151a;
import android.content.Context;
import android.graphics.Bitmap;

/* renamed from: g1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1756e implements X0.m {
    @Override // X0.m
    public final Z0.z b(Context context, Z0.z zVar, int i6, int i7) {
        if (s1.m.i(i6, i7)) {
            InterfaceC0151a interfaceC0151a = com.bumptech.glide.c.b(context).f6755k;
            Bitmap bitmap = (Bitmap) zVar.get();
            if (i6 == Integer.MIN_VALUE) {
                i6 = bitmap.getWidth();
            }
            if (i7 == Integer.MIN_VALUE) {
                i7 = bitmap.getHeight();
            }
            Bitmap c6 = c(interfaceC0151a, bitmap, i6, i7);
            if (bitmap.equals(c6)) {
                return zVar;
            }
            return C1755d.b(interfaceC0151a, c6);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i6 + " or height: " + i7 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }

    public abstract Bitmap c(InterfaceC0151a interfaceC0151a, Bitmap bitmap, int i6, int i7);
}
