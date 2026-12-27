package g1;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.io.File;

/* renamed from: g1.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1748A implements X0.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21428a;

    public /* synthetic */ C1748A(int i6) {
        this.f21428a = i6;
    }

    @Override // X0.k
    public final Z0.z a(Object obj, int i6, int i7, X0.i iVar) {
        switch (this.f21428a) {
            case 0:
                return new z(0, (Bitmap) obj);
            case 1:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new i1.c(drawable, 0);
                }
                return null;
            default:
                return new z((File) obj);
        }
    }

    @Override // X0.k
    public final /* bridge */ /* synthetic */ boolean b(Object obj, X0.i iVar) {
        switch (this.f21428a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return true;
        }
    }
}
