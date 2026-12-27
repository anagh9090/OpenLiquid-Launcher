package k2;

import W1.w;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.renderscript.R;
import e2.C1731a;

/* loaded from: classes.dex */
public final class i extends o {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f22017o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f22018p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f22019q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ r f22020r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f22021s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(r rVar, String str, Object obj, Object obj2, int i6) {
        super(rVar, true);
        this.f22017o = i6;
        this.f22020r = rVar;
        this.f22018p = str;
        this.f22019q = obj;
        this.f22021s = obj2;
    }

    @Override // k2.o
    public final void a() {
        boolean z5;
        String str;
        String str2;
        String str3;
        boolean z6;
        String packageName;
        e c1866c;
        switch (this.f22017o) {
            case 0:
                e eVar = this.f22020r.f22053h;
                w.e(eVar);
                String str4 = this.f22018p;
                String str5 = (String) this.f22019q;
                BinderC1865b binderC1865b = (BinderC1865b) this.f22021s;
                C1866c c1866c2 = (C1866c) eVar;
                Parcel O5 = c1866c2.O();
                O5.writeString(str4);
                O5.writeString(str5);
                AbstractC1864a.b(O5, binderC1865b);
                c1866c2.Q(O5, 10);
                return;
            case 1:
                e eVar2 = this.f22020r.f22053h;
                w.e(eVar2);
                d2.b bVar = new d2.b((Activity) this.f22021s);
                String str6 = this.f22018p;
                String str7 = (String) this.f22019q;
                long j6 = this.f22039k;
                C1866c c1866c3 = (C1866c) eVar2;
                Parcel O6 = c1866c3.O();
                AbstractC1864a.b(O6, bVar);
                O6.writeString(str6);
                O6.writeString(str7);
                O6.writeLong(j6);
                c1866c3.Q(O6, 15);
                return;
            case 2:
                try {
                    if (this.f22018p != null) {
                        try {
                            Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
                        } catch (ClassNotFoundException unused) {
                            z5 = true;
                        }
                    }
                    z5 = false;
                    e eVar3 = null;
                    if (z5) {
                        str3 = this.f22018p;
                        str2 = "am";
                        str = this.f22020r.f22048a;
                    } else {
                        str = null;
                        str2 = null;
                        str3 = null;
                    }
                    w.e((Context) this.f22019q);
                    r rVar = this.f22020r;
                    Context context = (Context) this.f22019q;
                    rVar.getClass();
                    try {
                        IBinder b2 = e2.d.c(context, e2.d.f21280c, "com.google.android.gms.measurement.dynamite").b("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService");
                        int i6 = d.f22000l;
                        if (b2 != null) {
                            IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
                            if (queryLocalInterface instanceof e) {
                                c1866c = (e) queryLocalInterface;
                            } else {
                                c1866c = new C1866c(b2);
                            }
                            eVar3 = c1866c;
                        }
                    } catch (C1731a e) {
                        rVar.a(e, true, false);
                    }
                    rVar.f22053h = eVar3;
                    if (this.f22020r.f22053h == null) {
                        String str8 = this.f22020r.f22048a;
                        return;
                    }
                    int a6 = e2.d.a((Context) this.f22019q, "com.google.android.gms.measurement.dynamite");
                    int d6 = e2.d.d((Context) this.f22019q, "com.google.android.gms.measurement.dynamite", false);
                    int max = Math.max(a6, d6);
                    if (d6 < a6) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    long j7 = max;
                    Bundle bundle = (Bundle) this.f22021s;
                    Context context2 = (Context) this.f22019q;
                    try {
                        packageName = context2.getResources().getResourcePackageName(R.string.common_google_play_services_unknown_issue);
                    } catch (Resources.NotFoundException unused2) {
                        packageName = context2.getPackageName();
                    }
                    f fVar = new f(61000L, j7, z6, str, str2, str3, bundle, packageName);
                    e eVar4 = this.f22020r.f22053h;
                    w.e(eVar4);
                    d2.b bVar2 = new d2.b((Context) this.f22019q);
                    long j8 = this.f22039k;
                    C1866c c1866c4 = (C1866c) eVar4;
                    Parcel O7 = c1866c4.O();
                    AbstractC1864a.b(O7, bVar2);
                    AbstractC1864a.a(O7, fVar);
                    O7.writeLong(j8);
                    c1866c4.Q(O7, 1);
                    return;
                } catch (Exception e4) {
                    this.f22020r.a(e4, true, false);
                    return;
                }
            default:
                e eVar5 = this.f22020r.f22053h;
                w.e(eVar5);
                String str9 = this.f22018p;
                String str10 = (String) this.f22019q;
                d2.b bVar3 = new d2.b(this.f22021s);
                long j9 = this.f22039k;
                C1866c c1866c5 = (C1866c) eVar5;
                Parcel O8 = c1866c5.O();
                O8.writeString(str9);
                O8.writeString(str10);
                AbstractC1864a.b(O8, bVar3);
                O8.writeInt(1);
                O8.writeLong(j9);
                c1866c5.Q(O8, 4);
                return;
        }
    }

    @Override // k2.o
    public void b() {
        switch (this.f22017o) {
            case 0:
                ((BinderC1865b) this.f22021s).U2(null);
                return;
            default:
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(r rVar, Activity activity, String str, String str2) {
        super(rVar, true);
        this.f22017o = 1;
        this.f22020r = rVar;
        this.f22021s = activity;
        this.f22018p = str;
        this.f22019q = str2;
    }
}
