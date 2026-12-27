package i1;

import Z0.v;
import Z0.z;
import a1.C0156f;
import a1.InterfaceC0151a;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.o;
import g2.g;
import k1.C1857b;
import k1.C1859d;
import k1.C1861f;
import s1.f;

/* loaded from: classes.dex */
public final class c implements z, v {

    /* renamed from: k, reason: collision with root package name */
    public final Drawable f21836k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f21837l;

    public c(Drawable drawable, int i6) {
        this.f21837l = i6;
        f.c(drawable, "Argument must not be null");
        this.f21836k = drawable;
    }

    @Override // Z0.v
    public void a() {
        switch (this.f21837l) {
            case 1:
                ((C1861f) ((C1857b) this.f21836k).f21962k.f671b).f21986l.prepareToDraw();
                return;
            default:
                Drawable drawable = this.f21836k;
                if (drawable instanceof BitmapDrawable) {
                    ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
                    return;
                } else {
                    if (drawable instanceof C1857b) {
                        ((C1861f) ((C1857b) drawable).f21962k.f671b).f21986l.prepareToDraw();
                        return;
                    }
                    return;
                }
        }
    }

    @Override // Z0.z
    public final int c() {
        switch (this.f21837l) {
            case 0:
                Drawable drawable = this.f21836k;
                return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
            default:
                C1861f c1861f = (C1861f) ((C1857b) this.f21836k).f21962k.f671b;
                W0.d dVar = c1861f.f21977a;
                return (dVar.f3804j.length * 4) + dVar.f3800d.limit() + dVar.f3803i.length + c1861f.f21988n;
        }
    }

    @Override // Z0.z
    public final Class d() {
        switch (this.f21837l) {
            case 0:
                return this.f21836k.getClass();
            default:
                return C1857b.class;
        }
    }

    @Override // Z0.z
    public final void e() {
        C0156f c0156f;
        C0156f c0156f2;
        C0156f c0156f3;
        switch (this.f21837l) {
            case 0:
                return;
            default:
                C1857b c1857b = (C1857b) this.f21836k;
                c1857b.stop();
                c1857b.f21965n = true;
                C1861f c1861f = (C1861f) c1857b.f21962k.f671b;
                c1861f.f21979c.clear();
                Bitmap bitmap = c1861f.f21986l;
                if (bitmap != null) {
                    c1861f.e.c(bitmap);
                    c1861f.f21986l = null;
                }
                c1861f.f21981f = false;
                C1859d c1859d = c1861f.f21983i;
                o oVar = c1861f.f21980d;
                if (c1859d != null) {
                    oVar.o(c1859d);
                    c1861f.f21983i = null;
                }
                C1859d c1859d2 = c1861f.f21985k;
                if (c1859d2 != null) {
                    oVar.o(c1859d2);
                    c1861f.f21985k = null;
                }
                C1859d c1859d3 = c1861f.f21987m;
                if (c1859d3 != null) {
                    oVar.o(c1859d3);
                    c1861f.f21987m = null;
                }
                W0.d dVar = c1861f.f21977a;
                dVar.f3806l = null;
                byte[] bArr = dVar.f3803i;
                g gVar = dVar.f3799c;
                if (bArr != null && (c0156f3 = (C0156f) gVar.f21505m) != null) {
                    c0156f3.h(bArr);
                }
                int[] iArr = dVar.f3804j;
                if (iArr != null && (c0156f2 = (C0156f) gVar.f21505m) != null) {
                    c0156f2.h(iArr);
                }
                Bitmap bitmap2 = dVar.f3807m;
                if (bitmap2 != null) {
                    ((InterfaceC0151a) gVar.f21504l).c(bitmap2);
                }
                dVar.f3807m = null;
                dVar.f3800d = null;
                dVar.f3813s = null;
                byte[] bArr2 = dVar.e;
                if (bArr2 != null && (c0156f = (C0156f) gVar.f21505m) != null) {
                    c0156f.h(bArr2);
                }
                c1861f.f21984j = true;
                return;
        }
    }

    @Override // Z0.z
    public final Object get() {
        Drawable drawable = this.f21836k;
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return drawable;
        }
        return constantState.newDrawable();
    }

    private final void b() {
    }
}
