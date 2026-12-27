package P2;

import android.os.Bundle;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0679g6;
import com.google.android.gms.internal.ads.C0925lr;
import com.google.android.gms.internal.ads.C1188rr;
import com.google.android.gms.internal.ads.C1443xi;
import com.google.android.gms.internal.ads.CallableC1398wh;
import com.google.android.gms.internal.ads.EnumC1057or;
import com.google.android.gms.internal.ads.Hp;
import com.google.android.gms.internal.ads.InterfaceC1342vC;
import com.google.android.gms.internal.ads.Iq;
import java.util.Collections;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public Object f2443a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public Object f2444b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public Object f2445c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public Object f2446d = new Object();
    public Object e = new a(0.0f);

    /* renamed from: f, reason: collision with root package name */
    public Object f2447f = new a(0.0f);
    public Object g = new a(0.0f);

    /* renamed from: h, reason: collision with root package name */
    public Object f2448h = new a(0.0f);

    /* renamed from: i, reason: collision with root package name */
    public Object f2449i = new e(0);

    /* renamed from: j, reason: collision with root package name */
    public Object f2450j = new e(0);

    /* renamed from: k, reason: collision with root package name */
    public Object f2451k = new e(0);

    /* renamed from: l, reason: collision with root package name */
    public Object f2452l = new e(0);

    public static void b(e2.e eVar) {
        if (eVar instanceof i) {
            return;
        }
        boolean z5 = eVar instanceof d;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, P2.k] */
    public k a() {
        ?? obj = new Object();
        obj.f2454a = (e2.e) this.f2443a;
        obj.f2455b = (e2.e) this.f2444b;
        obj.f2456c = (e2.e) this.f2445c;
        obj.f2457d = (e2.e) this.f2446d;
        obj.e = (c) this.e;
        obj.f2458f = (c) this.f2447f;
        obj.g = (c) this.g;
        obj.f2459h = (c) this.f2448h;
        obj.f2460i = (e) this.f2449i;
        obj.f2461j = (e) this.f2450j;
        obj.f2462k = (e) this.f2451k;
        obj.f2463l = (e) this.f2452l;
        return obj;
    }

    public C0925lr c() {
        int i6 = 0;
        Bundle bundle = new Bundle();
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14513S1)).booleanValue()) {
            Bundle bundle2 = ((Iq) this.f2451k).f8790s;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            bundle.putBoolean("ls", false);
        }
        ((C1443xi) this.f2452l).f();
        C0925lr a6 = new C0679g6((C1188rr) this.f2443a, EnumC1057or.f13456l, null, C1188rr.f14022d, Collections.EMPTY_LIST, ((Hp) this.f2449i).a(new Bundle(), bundle)).a();
        return ((C1188rr) this.f2443a).a(EnumC1057or.f13457m, a6, (W2.a) ((InterfaceC1342vC) this.g).e()).m(new CallableC1398wh(this, a6, bundle, i6)).a();
    }
}
