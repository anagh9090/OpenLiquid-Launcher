package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Dk {

    /* renamed from: b, reason: collision with root package name */
    public final m2.h f7799b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f7800c;

    /* renamed from: d, reason: collision with root package name */
    public final C0875kl f7801d;
    public final Executor e;

    /* renamed from: f, reason: collision with root package name */
    public final L4 f7802f;
    public final E1.a g;

    /* renamed from: i, reason: collision with root package name */
    public final Qm f7804i;

    /* renamed from: j, reason: collision with root package name */
    public final Nr f7805j;

    /* renamed from: k, reason: collision with root package name */
    public final Vm f7806k;

    /* renamed from: l, reason: collision with root package name */
    public final Jq f7807l;

    /* renamed from: m, reason: collision with root package name */
    public C1544zv f7808m;

    /* renamed from: a, reason: collision with root package name */
    public final C1489yk f7798a = new Object();

    /* renamed from: h, reason: collision with root package name */
    public final C0812j9 f7803h = new C0812j9();

    /* JADX WARN: Type inference failed for: r0v5, types: [com.google.android.gms.internal.ads.yk, java.lang.Object] */
    public Dk(Bk bk) {
        this.f7800c = bk.f7368l;
        this.e = bk.f7371o;
        this.f7802f = bk.f7372p;
        this.g = bk.f7373q;
        this.f7799b = bk.f7367k;
        this.f7804i = bk.f7370n;
        this.f7805j = bk.f7374r;
        this.f7801d = bk.f7369m;
        this.f7806k = bk.f7375s;
        this.f7807l = bk.f7376t;
    }

    public final synchronized W2.a a(String str, JSONObject jSONObject) {
        C1544zv c1544zv = this.f7808m;
        if (c1544zv == null) {
            return Tv.f10353l;
        }
        return At.Z(c1544zv, new Yg(this, str, jSONObject, 1), this.e);
    }

    public final synchronized void b(Map map) {
        C1544zv c1544zv = this.f7808m;
        if (c1544zv == null) {
            return;
        }
        C0922lo c0922lo = new C0922lo(28, map);
        c1544zv.a(new Rv(0, c1544zv, c0922lo), this.e);
    }

    public final synchronized void c(String str, InterfaceC0944m9 interfaceC0944m9) {
        C1544zv c1544zv = this.f7808m;
        if (c1544zv == null) {
            return;
        }
        C1049oj c1049oj = new C1049oj(17, str, interfaceC0944m9);
        c1544zv.a(new Rv(0, c1544zv, c1049oj), this.e);
    }

    public final synchronized void d(String str, InterfaceC0944m9 interfaceC0944m9) {
        C1544zv c1544zv = this.f7808m;
        if (c1544zv == null) {
            return;
        }
        C0339Ob c0339Ob = new C0339Ob(19, str, interfaceC0944m9);
        c1544zv.a(new Rv(0, c1544zv, c0339Ob), this.e);
    }
}
