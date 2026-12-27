package d1;

import android.content.res.Resources;
import android.net.Uri;
import g1.C1755d;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class z implements t, l1.a {

    /* renamed from: k, reason: collision with root package name */
    public final Resources f21105k;

    public /* synthetic */ z(Resources resources) {
        this.f21105k = resources;
    }

    @Override // l1.a
    public Z0.z e(Z0.z zVar, X0.i iVar) {
        if (zVar == null) {
            return null;
        }
        return new C1755d(this.f21105k, zVar);
    }

    @Override // d1.t
    public s w(y yVar) {
        return new C1709c(this.f21105k, yVar.b(Uri.class, InputStream.class));
    }
}
