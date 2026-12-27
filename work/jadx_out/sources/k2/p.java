package k2;

import W1.w;
import android.app.Activity;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class p extends o {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f22043o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Activity f22044p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ q f22045q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, Activity activity, int i6) {
        super(qVar.f22046k, true);
        this.f22043o = i6;
        switch (i6) {
            case 1:
                this.f22045q = qVar;
                this.f22044p = activity;
                super(qVar.f22046k, true);
                return;
            case 2:
                this.f22045q = qVar;
                this.f22044p = activity;
                super(qVar.f22046k, true);
                return;
            case 3:
                this.f22045q = qVar;
                this.f22044p = activity;
                super(qVar.f22046k, true);
                return;
            case 4:
                this.f22045q = qVar;
                this.f22044p = activity;
                super(qVar.f22046k, true);
                return;
            default:
                this.f22045q = qVar;
                this.f22044p = activity;
                return;
        }
    }

    @Override // k2.o
    public final void a() {
        switch (this.f22043o) {
            case 0:
                e eVar = this.f22045q.f22046k.f22053h;
                w.e(eVar);
                d2.b bVar = new d2.b(this.f22044p);
                long j6 = this.f22040l;
                C1866c c1866c = (C1866c) eVar;
                Parcel O5 = c1866c.O();
                AbstractC1864a.b(O5, bVar);
                O5.writeLong(j6);
                c1866c.Q(O5, 25);
                return;
            case 1:
                e eVar2 = this.f22045q.f22046k.f22053h;
                w.e(eVar2);
                d2.b bVar2 = new d2.b(this.f22044p);
                long j7 = this.f22040l;
                C1866c c1866c2 = (C1866c) eVar2;
                Parcel O6 = c1866c2.O();
                AbstractC1864a.b(O6, bVar2);
                O6.writeLong(j7);
                c1866c2.Q(O6, 30);
                return;
            case 2:
                e eVar3 = this.f22045q.f22046k.f22053h;
                w.e(eVar3);
                d2.b bVar3 = new d2.b(this.f22044p);
                long j8 = this.f22040l;
                C1866c c1866c3 = (C1866c) eVar3;
                Parcel O7 = c1866c3.O();
                AbstractC1864a.b(O7, bVar3);
                O7.writeLong(j8);
                c1866c3.Q(O7, 29);
                return;
            case 3:
                e eVar4 = this.f22045q.f22046k.f22053h;
                w.e(eVar4);
                d2.b bVar4 = new d2.b(this.f22044p);
                long j9 = this.f22040l;
                C1866c c1866c4 = (C1866c) eVar4;
                Parcel O8 = c1866c4.O();
                AbstractC1864a.b(O8, bVar4);
                O8.writeLong(j9);
                c1866c4.Q(O8, 26);
                return;
            default:
                e eVar5 = this.f22045q.f22046k.f22053h;
                w.e(eVar5);
                d2.b bVar5 = new d2.b(this.f22044p);
                long j10 = this.f22040l;
                C1866c c1866c5 = (C1866c) eVar5;
                Parcel O9 = c1866c5.O();
                AbstractC1864a.b(O9, bVar5);
                O9.writeLong(j10);
                c1866c5.Q(O9, 28);
                return;
        }
    }
}
