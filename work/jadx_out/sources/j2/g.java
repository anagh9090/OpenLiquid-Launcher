package j2;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import i2.AbstractBinderC1824a;

/* loaded from: classes.dex */
public final class g extends AbstractBinderC1824a {

    /* renamed from: l, reason: collision with root package name */
    public m2.g f21874l;

    @Override // i2.AbstractBinderC1824a
    public final boolean v2(Parcel parcel, int i6) {
        boolean z5 = false;
        if (i6 != 1) {
            return false;
        }
        m2.e eVar = (m2.e) j.a(parcel, m2.e.CREATOR);
        m2.g gVar = this.f21874l;
        gVar.getClass();
        Status status = eVar.f22677k;
        if (status.f7100k <= 0) {
            z5 = true;
        }
        r2.g gVar2 = gVar.f22685k;
        if (z5) {
            gVar2.b(new Object());
        } else if (status.f7102m != null) {
            gVar2.a(new U1.d(status));
        } else {
            gVar2.a(new U1.d(status));
        }
        this.f21874l = null;
        return true;
    }
}
