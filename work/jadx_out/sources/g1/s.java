package g1;

import a1.InterfaceC0151a;
import android.content.Context;
import android.graphics.drawable.Drawable;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class s implements X0.m {

    /* renamed from: b, reason: collision with root package name */
    public final X0.m f21473b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f21474c;

    public s(X0.m mVar, boolean z5) {
        this.f21473b = mVar;
        this.f21474c = z5;
    }

    @Override // X0.f
    public final void a(MessageDigest messageDigest) {
        this.f21473b.a(messageDigest);
    }

    @Override // X0.m
    public final Z0.z b(Context context, Z0.z zVar, int i6, int i7) {
        InterfaceC0151a interfaceC0151a = com.bumptech.glide.c.b(context).f6755k;
        Drawable drawable = (Drawable) zVar.get();
        C1755d a6 = r.a(interfaceC0151a, drawable, i6, i7);
        if (a6 == null) {
            if (!this.f21474c) {
                return zVar;
            }
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
        Z0.z b2 = this.f21473b.b(context, a6, i6, i7);
        if (b2.equals(a6)) {
            b2.e();
            return zVar;
        }
        return new C1755d(context.getResources(), b2);
    }

    @Override // X0.f
    public final boolean equals(Object obj) {
        if (obj instanceof s) {
            return this.f21473b.equals(((s) obj).f21473b);
        }
        return false;
    }

    @Override // X0.f
    public final int hashCode() {
        return this.f21473b.hashCode();
    }
}
