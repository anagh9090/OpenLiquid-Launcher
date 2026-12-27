package k2;

import W1.w;
import android.os.Bundle;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class g extends o {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f22009o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f22010p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ r f22011q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(r rVar, Bundle bundle, int i6) {
        super(rVar, true);
        this.f22009o = i6;
        this.f22011q = rVar;
        this.f22010p = bundle;
    }

    @Override // k2.o
    public final void a() {
        switch (this.f22009o) {
            case 0:
                e eVar = this.f22011q.f22053h;
                w.e(eVar);
                Bundle bundle = (Bundle) this.f22010p;
                long j6 = this.f22039k;
                C1866c c1866c = (C1866c) eVar;
                Parcel O5 = c1866c.O();
                AbstractC1864a.a(O5, bundle);
                O5.writeLong(j6);
                c1866c.Q(O5, 8);
                return;
            case 1:
                e eVar2 = this.f22011q.f22053h;
                w.e(eVar2);
                Bundle bundle2 = (Bundle) this.f22010p;
                long j7 = this.f22039k;
                C1866c c1866c2 = (C1866c) eVar2;
                Parcel O6 = c1866c2.O();
                AbstractC1864a.a(O6, bundle2);
                O6.writeLong(j7);
                c1866c2.Q(O6, 44);
                return;
            default:
                e eVar3 = this.f22011q.f22053h;
                w.e(eVar3);
                d2.b bVar = new d2.b((Exception) this.f22010p);
                d2.b bVar2 = new d2.b(null);
                d2.b bVar3 = new d2.b(null);
                C1866c c1866c3 = (C1866c) eVar3;
                Parcel O7 = c1866c3.O();
                O7.writeInt(5);
                O7.writeString("Error with data collection. Data lost.");
                AbstractC1864a.b(O7, bVar);
                AbstractC1864a.b(O7, bVar2);
                AbstractC1864a.b(O7, bVar3);
                c1866c3.Q(O7, 33);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(r rVar, Exception exc) {
        super(rVar, false);
        this.f22009o = 2;
        this.f22011q = rVar;
        this.f22010p = exc;
    }
}
