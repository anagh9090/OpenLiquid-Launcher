package j2;

import android.os.Parcel;
import com.google.android.gms.location.LocationResult;
import com.luutinhit.launcherios.activity.u;
import i2.AbstractBinderC1824a;
import m2.l;

/* loaded from: classes.dex */
public final class f extends AbstractBinderC1824a implements l {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f21872m = 0;

    /* renamed from: l, reason: collision with root package name */
    public final V1.i f21873l;

    public f(V1.i iVar) {
        super("com.google.android.gms.location.ILocationCallback", 1);
        this.f21873l = iVar;
    }

    public final synchronized void f() {
        V1.i iVar = this.f21873l;
        iVar.f3707b = null;
        iVar.f3708c = null;
    }

    @Override // i2.AbstractBinderC1824a
    public final boolean v2(Parcel parcel, int i6) {
        V1.i iVar = this.f21873l;
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            com.bumptech.glide.manager.e eVar = new com.bumptech.glide.manager.e(15);
            iVar.getClass();
            ((T0.b) iVar.f3706a).execute(new A1.d(21, iVar, eVar));
            return true;
        }
        u uVar = new u(9, (LocationResult) j.a(parcel, LocationResult.CREATOR));
        iVar.getClass();
        ((T0.b) iVar.f3706a).execute(new A1.d(21, iVar, uVar));
        return true;
    }
}
