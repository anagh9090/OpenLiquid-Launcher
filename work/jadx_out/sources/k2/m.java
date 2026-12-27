package k2;

import W1.w;
import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class m extends o {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f22033o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f22034p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f22035q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f22036r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(r rVar, Object obj, BinderC1865b binderC1865b, int i6) {
        super(rVar, true);
        this.f22033o = i6;
        this.f22035q = rVar;
        this.f22036r = obj;
        this.f22034p = binderC1865b;
    }

    @Override // k2.o
    public final void a() {
        Bundle bundle;
        switch (this.f22033o) {
            case 0:
                e eVar = ((r) this.f22035q).f22053h;
                w.e(eVar);
                Bundle bundle2 = (Bundle) this.f22036r;
                BinderC1865b binderC1865b = (BinderC1865b) this.f22034p;
                long j6 = this.f22039k;
                C1866c c1866c = (C1866c) eVar;
                Parcel O5 = c1866c.O();
                AbstractC1864a.a(O5, bundle2);
                AbstractC1864a.b(O5, binderC1865b);
                O5.writeLong(j6);
                c1866c.Q(O5, 32);
                return;
            case 1:
                e eVar2 = ((r) this.f22035q).f22053h;
                w.e(eVar2);
                String str = (String) this.f22036r;
                BinderC1865b binderC1865b2 = (BinderC1865b) this.f22034p;
                C1866c c1866c2 = (C1866c) eVar2;
                Parcel O6 = c1866c2.O();
                O6.writeString(str);
                AbstractC1864a.b(O6, binderC1865b2);
                c1866c2.Q(O6, 6);
                return;
            case 2:
                if (((Bundle) this.f22036r) != null) {
                    bundle = new Bundle();
                    if (((Bundle) this.f22036r).containsKey("com.google.app_measurement.screen_service")) {
                        Object obj = ((Bundle) this.f22036r).get("com.google.app_measurement.screen_service");
                        if (obj instanceof Bundle) {
                            bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                        }
                    }
                } else {
                    bundle = null;
                }
                e eVar3 = ((q) this.f22035q).f22046k.f22053h;
                w.e(eVar3);
                d2.b bVar = new d2.b((Activity) this.f22034p);
                long j7 = this.f22040l;
                C1866c c1866c3 = (C1866c) eVar3;
                Parcel O7 = c1866c3.O();
                AbstractC1864a.b(O7, bVar);
                AbstractC1864a.a(O7, bundle);
                O7.writeLong(j7);
                c1866c3.Q(O7, 27);
                return;
            default:
                e eVar4 = ((q) this.f22035q).f22046k.f22053h;
                w.e(eVar4);
                d2.b bVar2 = new d2.b((Activity) this.f22036r);
                BinderC1865b binderC1865b3 = (BinderC1865b) this.f22034p;
                long j8 = this.f22040l;
                C1866c c1866c4 = (C1866c) eVar4;
                Parcel O8 = c1866c4.O();
                AbstractC1864a.b(O8, bVar2);
                AbstractC1864a.b(O8, binderC1865b3);
                O8.writeLong(j8);
                c1866c4.Q(O8, 31);
                return;
        }
    }

    @Override // k2.o
    public void b() {
        switch (this.f22033o) {
            case 0:
                ((BinderC1865b) this.f22034p).U2(null);
                return;
            case 1:
                ((BinderC1865b) this.f22034p).U2(null);
                return;
            default:
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar, Activity activity, BinderC1865b binderC1865b) {
        super(qVar.f22046k, true);
        this.f22033o = 3;
        this.f22035q = qVar;
        this.f22036r = activity;
        this.f22034p = binderC1865b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar, Bundle bundle, Activity activity) {
        super(qVar.f22046k, true);
        this.f22033o = 2;
        this.f22035q = qVar;
        this.f22036r = bundle;
        this.f22034p = activity;
    }
}
