package g2;

import android.content.Context;
import com.google.android.gms.common.api.Status;
import m2.h;
import r2.l;

/* loaded from: classes.dex */
public final class f extends U1.f implements Q1.a {

    /* renamed from: u, reason: collision with root package name */
    public static final h f21500u = new h("AppSet.API", new Y1.b(1), new P2.e(11));

    /* renamed from: s, reason: collision with root package name */
    public final Context f21501s;

    /* renamed from: t, reason: collision with root package name */
    public final T1.f f21502t;

    public f(Context context, T1.f fVar) {
        super(context, null, f21500u, U1.b.f3534a, U1.e.f3536b);
        this.f21501s = context;
        this.f21502t = fVar;
    }

    @Override // Q1.a
    public final l h() {
        if (this.f21502t.c(this.f21501s, 212800000) == 0) {
            V1.l b2 = V1.l.b();
            b2.f3709a = new T1.d[]{Q1.d.f2705a};
            b2.f3712d = new com.bumptech.glide.manager.e(this);
            b2.f3710b = false;
            b2.f3711c = 27601;
            return b(0, b2.a());
        }
        U1.d dVar = new U1.d(new Status(17, null, null, null));
        l lVar = new l();
        lVar.g(dVar);
        return lVar;
    }
}
