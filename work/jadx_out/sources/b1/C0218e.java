package b1;

import Z0.m;
import Z0.z;
import com.google.android.gms.ads.internal.util.x;

/* renamed from: b1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0218e extends x {

    /* renamed from: n, reason: collision with root package name */
    public m f6682n;

    @Override // com.google.android.gms.ads.internal.util.x
    public final int d(Object obj) {
        z zVar = (z) obj;
        if (zVar == null) {
            return 1;
        }
        return zVar.c();
    }

    @Override // com.google.android.gms.ads.internal.util.x
    public final void e(Object obj, Object obj2) {
        z zVar = (z) obj2;
        m mVar = this.f6682n;
        if (mVar != null && zVar != null) {
            mVar.e.c(zVar, true);
        }
    }

    public final void j(int i6) {
        long j6;
        if (i6 >= 40) {
            g(0L);
        } else {
            if (i6 < 20 && i6 != 15) {
                return;
            }
            synchronized (this) {
                j6 = this.f7071k;
            }
            g(j6 / 2);
        }
    }
}
