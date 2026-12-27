package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IInterface;
import android.os.RemoteException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.un, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1316un implements InterfaceC0877kn {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14883a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f14884b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f14885c;

    public /* synthetic */ C1316un(Context context, Object obj, int i6) {
        this.f14883a = i6;
        this.f14884b = context;
        this.f14885c = obj;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0877kn
    public final Object a(Eq eq, C1539zq c1539zq, C0747hn c0747hn) {
        switch (this.f14883a) {
            case 0:
                Mn mn = new Mn(c1539zq, (InterfaceC0691gb) c0747hn.f12393b, 6);
                Qq qq = new Qq(eq, c1539zq, c0747hn.f12392a);
                C0339Ob c0339Ob = new C0339Ob(15, mn, (Object) null);
                J0.n nVar = new J0.n(c1539zq.f15944a0, 3);
                C1440xf c1440xf = (C1440xf) this.f14885c;
                C1440xf c1440xf2 = c1440xf.f15378d;
                C1352vf c1352vf = new C1352vf(c1440xf.f15375c, c1440xf2, qq, c0339Ob, nVar);
                C1430xC c1430xC = c1352vf.f15007w;
                mn.f9364n = (Nh) c1430xC.e();
                ((Bn) c0747hn.f12394c).H3(new BinderC0748ho((Ch) c1352vf.f14977A.e(), (Qi) c1352vf.f14979C.e(), (Nh) c1430xC.e(), (Sh) c1352vf.f15010z.e(), (Uh) c1352vf.f14980D.e(), (C1179ri) c1440xf2.f15384f1.e(), (C0480bi) c1352vf.f14981E.e(), (C0437aj) c1352vf.f14982F.e(), (C1092pi) c1352vf.f14983G.e(), (Lh) c1352vf.f14985I.e()));
                return c1352vf.f0();
            case 1:
                Mn mn2 = new Mn(c1539zq, (InterfaceC0691gb) c0747hn.f12393b, 2);
                C0266Cf a6 = ((C0273Df) this.f14885c).a(new Qq(eq, c1539zq, c0747hn.f12392a), new C0339Ob(15, mn2, (Object) null));
                C1430xC c1430xC2 = a6.f7505v;
                mn2.f9364n = (Nh) c1430xC2.e();
                ((Bn) c0747hn.f12394c).H3(new BinderC0748ho((Ch) a6.f7509z.e(), (Qi) a6.f7477C.e(), (Nh) c1430xC2.e(), (Sh) a6.f7508y.e(), (Uh) a6.f7478D.e(), (C1179ri) a6.e.f7739n1.e(), (C0480bi) a6.f7480F.e(), (C0437aj) a6.f7481G.e(), (C1092pi) a6.f7482H.e(), (Lh) a6.f7484J.e()));
                return a6.f0();
            default:
                Mn mn3 = new Mn(c1539zq, (InterfaceC0691gb) c0747hn.f12393b, 3);
                Qq qq2 = new Qq(eq, c1539zq, c0747hn.f12392a);
                Kk kk = new Kk(mn3, null, 0);
                C0294Gf c0294Gf = (C0294Gf) this.f14885c;
                C0294Gf c0294Gf2 = c0294Gf.f8393d;
                C0287Ff c0287Ff = new C0287Ff(c0294Gf.f8391c, c0294Gf2, qq2, kk);
                C1430xC c1430xC3 = c0287Ff.f8199v;
                mn3.f9364n = (Nh) c1430xC3.e();
                ((Bn) c0747hn.f12394c).H3(new BinderC0704go((Ch) c0287Ff.f8203z.e(), (Qi) c0287Ff.f8169B.e(), (Nh) c1430xC3.e(), (Sh) c0287Ff.f8202y.e(), (Uh) c0287Ff.f8170C.e(), (Lh) c0287Ff.f8176I.e(), (C1179ri) c0294Gf2.f8374S0.e(), (C0437aj) c0287Ff.f8173F.e(), (C0480bi) c0287Ff.f8172E.e(), (Vi) c0287Ff.f8178K.e(), (C1092pi) c0287Ff.f8174G.e()));
                return c0287Ff.f0();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0877kn
    public final void b(Eq eq, C1539zq c1539zq, C0747hn c0747hn) {
        switch (this.f14883a) {
            case 0:
                Object obj = c0747hn.f12393b;
                try {
                    ((InterfaceC0691gb) obj).R2(c1539zq.f15942Z);
                    ((InterfaceC0691gb) obj).O0(c1539zq.f15937U, c1539zq.f15982v.toString(), ((Iq) eq.f7932a.f11062l).f8777d, new d2.b(this.f14884b), new BinderC1272tn(c0747hn), (InterfaceC0282Fa) c0747hn.f12394c);
                    return;
                } catch (RemoteException e) {
                    com.google.android.gms.ads.internal.util.E.l();
                    throw new Exception(e);
                }
            case 1:
                Object obj2 = c0747hn.f12393b;
                try {
                    ((InterfaceC0691gb) obj2).R2(c1539zq.f15942Z);
                    ((InterfaceC0691gb) obj2).y1(c1539zq.f15937U, c1539zq.f15982v.toString(), ((Iq) eq.f7932a.f11062l).f8777d, new d2.b(this.f14884b), new Fn(c0747hn), (InterfaceC0282Fa) c0747hn.f12394c);
                    return;
                } catch (RemoteException e4) {
                    com.google.android.gms.ads.internal.util.E.l();
                    throw new Exception(e4);
                }
            default:
                Object obj3 = c0747hn.f12393b;
                try {
                    ((InterfaceC0691gb) obj3).R2(c1539zq.f15942Z);
                    Yi yi = eq.f7932a;
                    int i6 = ((Iq) yi.f11062l).f8786o.f1772l;
                    IInterface iInterface = c0747hn.f12394c;
                    Context context = this.f14884b;
                    JSONObject jSONObject = c1539zq.f15982v;
                    Iq iq = (Iq) yi.f11062l;
                    if (i6 == 3) {
                        ((InterfaceC0691gb) obj3).y0(c1539zq.f15937U, jSONObject.toString(), iq.f8777d, new d2.b(context), new BinderC0442ao(c0747hn), (InterfaceC0282Fa) iInterface);
                    } else {
                        ((InterfaceC0691gb) obj3).Z2(c1539zq.f15937U, jSONObject.toString(), iq.f8777d, new d2.b(context), new BinderC0442ao(c0747hn), (InterfaceC0282Fa) iInterface);
                    }
                    return;
                } catch (RemoteException unused) {
                    com.google.android.gms.ads.internal.util.E.l();
                    return;
                }
        }
    }
}
