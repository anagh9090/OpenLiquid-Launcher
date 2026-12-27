package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IInterface;
import java.util.concurrent.Executor;
import org.json.JSONObject;
import q3.C2030b;

/* loaded from: classes.dex */
public final class Zn implements InterfaceC0877kn {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11228a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f11229b;

    /* renamed from: c, reason: collision with root package name */
    public final Executor f11230c;

    /* renamed from: d, reason: collision with root package name */
    public final C0294Gf f11231d;

    public /* synthetic */ Zn(Context context, Executor executor, C0294Gf c0294Gf, int i6) {
        this.f11228a = i6;
        this.f11229b = context;
        this.f11230c = executor;
        this.f11231d = c0294Gf;
    }

    public static final void c(Eq eq, C1539zq c1539zq, C0747hn c0747hn) {
        try {
            Rq rq = (Rq) c0747hn.f12393b;
            try {
                rq.f10023a.g1(((Iq) eq.f7932a.f11062l).f8777d, c1539zq.f15982v.toString());
            } catch (Throwable th) {
                throw new Exception(th);
            }
        } catch (Exception unused) {
            "Fail to load ad from adapter ".concat(String.valueOf(c0747hn.f12392a));
            E1.k.j(5);
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0877kn
    public final Object a(Eq eq, C1539zq c1539zq, C0747hn c0747hn) {
        switch (this.f11228a) {
            case 0:
                Qq qq = new Qq(eq, c1539zq, c0747hn.f12392a);
                Kk kk = new Kk(new C1448xn(c0747hn), null, 0);
                C0294Gf c0294Gf = this.f11231d;
                C0287Ff c0287Ff = new C0287Ff(c0294Gf.f8391c, c0294Gf.f8393d, qq, kk);
                ((Qh) c0287Ff.f8188k.e()).f1(new C0409Zf(0, (Rq) c0747hn.f12393b), this.f11230c);
                ((Bn) c0747hn.f12394c).H3((BinderC0486bo) c0287Ff.f8180M.e());
                return c0287Ff.f0();
            default:
                Qq qq2 = new Qq(eq, c1539zq, c0747hn.f12392a);
                Kk kk2 = new Kk(new C1184rn(c0747hn, 1), null, 0);
                C0294Gf c0294Gf2 = this.f11231d;
                C0287Ff c0287Ff2 = new C0287Ff(c0294Gf2.f8391c, c0294Gf2.f8393d, qq2, kk2);
                ((Qh) c0287Ff2.f8188k.e()).f1(new C0409Zf(0, (Rq) c0747hn.f12393b), this.f11230c);
                Sh sh = (Sh) c0287Ff2.f8202y.e();
                Ch ch = (Ch) c0287Ff2.f8203z.e();
                C0480bi c0480bi = (C0480bi) c0287Ff2.f8172E.e();
                Vi vi = (Vi) c0287Ff2.f8178K.e();
                Cn cn = (Cn) c0747hn.f12394c;
                BinderC0616eo binderC0616eo = new BinderC0616eo(c0480bi, ch, sh, vi);
                synchronized (cn) {
                    cn.f7551k = binderC0616eo;
                }
                return c0287Ff2.f0();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0877kn
    public final void b(Eq eq, C1539zq c1539zq, C0747hn c0747hn) {
        Exception exc;
        switch (this.f11228a) {
            case 0:
                try {
                    Iq iq = (Iq) eq.f7932a.f11062l;
                    int i6 = iq.f8786o.f1772l;
                    JSONObject jSONObject = c1539zq.f15982v;
                    IInterface iInterface = c0747hn.f12394c;
                    Object obj = c0747hn.f12393b;
                    Context context = this.f11229b;
                    B1.V0 v02 = iq.f8777d;
                    if (i6 == 3) {
                        Rq rq = (Rq) obj;
                        try {
                            rq.f10023a.W0(new d2.b(context), v02, jSONObject.toString(), (InterfaceC0282Fa) iInterface);
                            return;
                        } finally {
                        }
                    }
                    Rq rq2 = (Rq) obj;
                    try {
                        rq2.f10023a.d1(new d2.b(context), v02, jSONObject.toString(), (InterfaceC0282Fa) iInterface);
                        return;
                    } finally {
                    }
                } catch (Exception unused) {
                    "Fail to load ad from adapter ".concat(String.valueOf(c0747hn.f12392a));
                    E1.k.j(5);
                    return;
                }
                "Fail to load ad from adapter ".concat(String.valueOf(c0747hn.f12392a));
                E1.k.j(5);
                return;
            default:
                if (!((Rq) c0747hn.f12393b).a()) {
                    C2030b c2030b = new C2030b(this, eq, c1539zq, c0747hn);
                    Cn cn = (Cn) c0747hn.f12394c;
                    synchronized (cn) {
                        cn.f7553m = c2030b;
                    }
                    Object obj2 = c0747hn.f12393b;
                    Context context2 = this.f11229b;
                    Rq rq3 = (Rq) obj2;
                    Iq iq2 = (Iq) eq.f7932a.f11062l;
                    InterfaceC1437xc interfaceC1437xc = (InterfaceC1437xc) c0747hn.f12394c;
                    String jSONObject2 = c1539zq.f15982v.toString();
                    try {
                        rq3.f10023a.S0(new d2.b(context2), iq2.f8777d, interfaceC1437xc, jSONObject2);
                        return;
                    } finally {
                    }
                }
                c(eq, c1539zq, c0747hn);
                return;
        }
    }
}
