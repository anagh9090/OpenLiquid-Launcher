package k2;

import W1.w;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class l extends o {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f22028o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f22029p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f22030q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ BinderC1865b f22031r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ r f22032s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(r rVar, String str, String str2, boolean z5, BinderC1865b binderC1865b) {
        super(rVar, true);
        this.f22032s = rVar;
        this.f22028o = str;
        this.f22029p = str2;
        this.f22030q = z5;
        this.f22031r = binderC1865b;
    }

    @Override // k2.o
    public final void a() {
        e eVar = this.f22032s.f22053h;
        w.e(eVar);
        String str = this.f22028o;
        String str2 = this.f22029p;
        boolean z5 = this.f22030q;
        BinderC1865b binderC1865b = this.f22031r;
        C1866c c1866c = (C1866c) eVar;
        Parcel O5 = c1866c.O();
        O5.writeString(str);
        O5.writeString(str2);
        int i6 = AbstractC1864a.f21996a;
        O5.writeInt(z5 ? 1 : 0);
        AbstractC1864a.b(O5, binderC1865b);
        c1866c.Q(O5, 5);
    }

    @Override // k2.o
    public final void b() {
        this.f22031r.U2(null);
    }
}
