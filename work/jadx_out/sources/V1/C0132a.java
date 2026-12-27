package V1;

import com.google.android.gms.common.api.Status;
import r2.InterfaceC2092a;

/* renamed from: V1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0132a implements InterfaceC2092a {
    @Override // r2.InterfaceC2092a
    public Object p(r2.l lVar) {
        if (((Boolean) lVar.d()).booleanValue()) {
            return null;
        }
        throw new U1.d(new Status(13, "listener already unregistered", null, null));
    }
}
