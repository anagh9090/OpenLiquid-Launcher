package k2;

import W1.w;
import android.os.Bundle;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class h extends o {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f22012o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f22013p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f22014q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Bundle f22015r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ r f22016s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(r rVar, String str, String str2, Bundle bundle, int i6) {
        super(rVar, true);
        this.f22012o = i6;
        this.f22016s = rVar;
        this.f22013p = str;
        this.f22014q = str2;
        this.f22015r = bundle;
    }

    @Override // k2.o
    public final void a() {
        switch (this.f22012o) {
            case 0:
                e eVar = this.f22016s.f22053h;
                w.e(eVar);
                String str = this.f22013p;
                String str2 = this.f22014q;
                Bundle bundle = this.f22015r;
                C1866c c1866c = (C1866c) eVar;
                Parcel O5 = c1866c.O();
                O5.writeString(str);
                O5.writeString(str2);
                AbstractC1864a.a(O5, bundle);
                c1866c.Q(O5, 9);
                return;
            default:
                long j6 = this.f22039k;
                e eVar2 = this.f22016s.f22053h;
                w.e(eVar2);
                String str3 = this.f22013p;
                String str4 = this.f22014q;
                Bundle bundle2 = this.f22015r;
                C1866c c1866c2 = (C1866c) eVar2;
                Parcel O6 = c1866c2.O();
                O6.writeString(str3);
                O6.writeString(str4);
                AbstractC1864a.a(O6, bundle2);
                O6.writeInt(1);
                O6.writeInt(1);
                O6.writeLong(j6);
                c1866c2.Q(O6, 2);
                return;
        }
    }
}
