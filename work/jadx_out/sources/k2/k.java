package k2;

import W1.w;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class k extends o {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f22025o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ BinderC1865b f22026p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ r f22027q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(r rVar, BinderC1865b binderC1865b, int i6) {
        super(rVar, true);
        this.f22025o = i6;
        this.f22027q = rVar;
        this.f22026p = binderC1865b;
    }

    @Override // k2.o
    public final void a() {
        switch (this.f22025o) {
            case 0:
                e eVar = this.f22027q.f22053h;
                w.e(eVar);
                BinderC1865b binderC1865b = this.f22026p;
                C1866c c1866c = (C1866c) eVar;
                Parcel O5 = c1866c.O();
                AbstractC1864a.b(O5, binderC1865b);
                c1866c.Q(O5, 21);
                return;
            case 1:
                e eVar2 = this.f22027q.f22053h;
                w.e(eVar2);
                BinderC1865b binderC1865b2 = this.f22026p;
                C1866c c1866c2 = (C1866c) eVar2;
                Parcel O6 = c1866c2.O();
                AbstractC1864a.b(O6, binderC1865b2);
                c1866c2.Q(O6, 19);
                return;
            case 2:
                e eVar3 = this.f22027q.f22053h;
                w.e(eVar3);
                BinderC1865b binderC1865b3 = this.f22026p;
                C1866c c1866c3 = (C1866c) eVar3;
                Parcel O7 = c1866c3.O();
                AbstractC1864a.b(O7, binderC1865b3);
                c1866c3.Q(O7, 22);
                return;
            case 3:
                e eVar4 = this.f22027q.f22053h;
                w.e(eVar4);
                BinderC1865b binderC1865b4 = this.f22026p;
                C1866c c1866c4 = (C1866c) eVar4;
                Parcel O8 = c1866c4.O();
                AbstractC1864a.b(O8, binderC1865b4);
                c1866c4.Q(O8, 16);
                return;
            default:
                e eVar5 = this.f22027q.f22053h;
                w.e(eVar5);
                BinderC1865b binderC1865b5 = this.f22026p;
                C1866c c1866c5 = (C1866c) eVar5;
                Parcel O9 = c1866c5.O();
                AbstractC1864a.b(O9, binderC1865b5);
                c1866c5.Q(O9, 17);
                return;
        }
    }

    @Override // k2.o
    public final void b() {
        switch (this.f22025o) {
            case 0:
                this.f22026p.U2(null);
                return;
            case 1:
                this.f22026p.U2(null);
                return;
            case 2:
                this.f22026p.U2(null);
                return;
            case 3:
                this.f22026p.U2(null);
                return;
            default:
                this.f22026p.U2(null);
                return;
        }
    }
}
