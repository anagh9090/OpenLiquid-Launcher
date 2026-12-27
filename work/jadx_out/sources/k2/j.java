package k2;

import W1.w;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class j extends o {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f22022o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f22023p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ r f22024q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(r rVar, String str, int i6) {
        super(rVar, true);
        this.f22022o = i6;
        this.f22024q = rVar;
        this.f22023p = str;
    }

    @Override // k2.o
    public final void a() {
        switch (this.f22022o) {
            case 0:
                e eVar = this.f22024q.f22053h;
                w.e(eVar);
                String str = this.f22023p;
                long j6 = this.f22040l;
                C1866c c1866c = (C1866c) eVar;
                Parcel O5 = c1866c.O();
                O5.writeString(str);
                O5.writeLong(j6);
                c1866c.Q(O5, 23);
                return;
            default:
                e eVar2 = this.f22024q.f22053h;
                w.e(eVar2);
                String str2 = this.f22023p;
                long j7 = this.f22040l;
                C1866c c1866c2 = (C1866c) eVar2;
                Parcel O6 = c1866c2.O();
                O6.writeString(str2);
                O6.writeLong(j7);
                c1866c2.Q(O6, 24);
                return;
        }
    }
}
