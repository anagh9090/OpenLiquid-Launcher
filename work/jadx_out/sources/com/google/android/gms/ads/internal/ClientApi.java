package com.google.android.gms.ads.internal;

import A1.q;
import B1.F;
import B1.I;
import B1.InterfaceC0006a0;
import B1.InterfaceC0034o0;
import B1.J;
import B1.Q;
import B1.Y0;
import B1.r;
import D1.o;
import E1.a;
import K1.g;
import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.internal.ads.AbstractBinderC1423x5;
import com.google.android.gms.internal.ads.AbstractC0821jb;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.Ao;
import com.google.android.gms.internal.ads.BinderC0319Kf;
import com.google.android.gms.internal.ads.BinderC1270tl;
import com.google.android.gms.internal.ads.BinderC1405wo;
import com.google.android.gms.internal.ads.BinderC1407wq;
import com.google.android.gms.internal.ads.BinderC1451xq;
import com.google.android.gms.internal.ads.BinderC1479ya;
import com.google.android.gms.internal.ads.BinderC1493yo;
import com.google.android.gms.internal.ads.C0259Bf;
import com.google.android.gms.internal.ads.C0339Ob;
import com.google.android.gms.internal.ads.C0488bq;
import com.google.android.gms.internal.ads.C0565dg;
import com.google.android.gms.internal.ads.C0657fl;
import com.google.android.gms.internal.ads.C0875kl;
import com.google.android.gms.internal.ads.C0922lo;
import com.google.android.gms.internal.ads.C0957mf;
import com.google.android.gms.internal.ads.C1139ql;
import com.google.android.gms.internal.ads.C1308uf;
import com.google.android.gms.internal.ads.C1404wn;
import com.google.android.gms.internal.ads.C1427x9;
import com.google.android.gms.internal.ads.C1430xC;
import com.google.android.gms.internal.ads.C1518zC;
import com.google.android.gms.internal.ads.C8;
import com.google.android.gms.internal.ads.Ct;
import com.google.android.gms.internal.ads.Do;
import com.google.android.gms.internal.ads.GA;
import com.google.android.gms.internal.ads.InterfaceC0247Aa;
import com.google.android.gms.internal.ads.InterfaceC0262Cb;
import com.google.android.gms.internal.ads.InterfaceC0270Dc;
import com.google.android.gms.internal.ads.InterfaceC0911ld;
import com.google.android.gms.internal.ads.InterfaceC1392wb;
import com.google.android.gms.internal.ads.Mj;
import com.google.android.gms.internal.ads.Nj;
import com.google.android.gms.internal.ads.Vl;
import com.google.android.gms.internal.ads.Vm;
import com.google.android.gms.internal.ads.Zp;
import d2.InterfaceC1722a;
import d2.b;
import java.util.HashMap;

/* loaded from: classes.dex */
public class ClientApi extends AbstractBinderC1423x5 implements Q {
    public ClientApi() {
        super("com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // B1.Q
    public final InterfaceC0911ld A3(InterfaceC1722a interfaceC1722a, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        return (g) C1308uf.z((Context) b.U2(interfaceC1722a), interfaceC0247Aa, i6).f14807I.e();
    }

    @Override // B1.Q
    public final J B0(InterfaceC1722a interfaceC1722a, Y0 y02, String str, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        Context context = (Context) b.U2(interfaceC1722a);
        C1308uf z5 = C1308uf.z(context, interfaceC0247Aa, i6);
        str.getClass();
        context.getClass();
        C1518zC a6 = C1518zC.a(context);
        C1518zC a7 = C1518zC.a(str);
        C1308uf c1308uf = z5.f14827b;
        C1430xC c1430xC = c1308uf.f14843k0;
        C1404wn c1404wn = new C1404wn(a6, c1430xC, c1308uf.f14845l0, 4);
        C1430xC b2 = C1430xC.b(new C1139ql(c1430xC, 18));
        C1430xC c1430xC2 = c1308uf.f14829c;
        C1518zC c1518zC = c1308uf.f14862z;
        C0957mf c0957mf = c1308uf.f14840j;
        C1430xC b6 = C1430xC.b(new C0657fl(c1518zC, a6, a7, C1430xC.b(new C0565dg(a6, c1430xC2, c1518zC, c1404wn, b2, c0957mf)), b2, c0957mf, c1308uf.f14860x));
        if (i6 >= ((Integer) r.f441d.f444c.a(AbstractC1293u7.f14471K4)).intValue()) {
            return (Zp) b6.e();
        }
        return new I();
    }

    @Override // B1.Q
    public final C8 E3(InterfaceC1722a interfaceC1722a, InterfaceC1722a interfaceC1722a2) {
        return new Nj((FrameLayout) b.U2(interfaceC1722a), (FrameLayout) b.U2(interfaceC1722a2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.google.android.gms.internal.ads.w5] */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        C1427x9 c1427x9 = null;
        switch (i6) {
            case 1:
                InterfaceC1722a A22 = b.A2(parcel.readStrongBinder());
                Y0 y02 = (Y0) AbstractC1467y5.a(parcel, Y0.CREATOR);
                String readString = parcel.readString();
                InterfaceC0247Aa G32 = BinderC1479ya.G3(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                AbstractC1467y5.b(parcel);
                J i32 = i3(A22, y02, readString, G32, readInt);
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, i32);
                return true;
            case 2:
                InterfaceC1722a A23 = b.A2(parcel.readStrongBinder());
                Y0 y03 = (Y0) AbstractC1467y5.a(parcel, Y0.CREATOR);
                String readString2 = parcel.readString();
                InterfaceC0247Aa G33 = BinderC1479ya.G3(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                AbstractC1467y5.b(parcel);
                J m32 = m3(A23, y03, readString2, G33, readInt2);
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, m32);
                return true;
            case 3:
                InterfaceC1722a A24 = b.A2(parcel.readStrongBinder());
                String readString3 = parcel.readString();
                InterfaceC0247Aa G34 = BinderC1479ya.G3(parcel.readStrongBinder());
                int readInt3 = parcel.readInt();
                AbstractC1467y5.b(parcel);
                F a22 = a2(A24, readString3, G34, readInt3);
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, a22);
                return true;
            case 4:
                b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 5:
                InterfaceC1722a A25 = b.A2(parcel.readStrongBinder());
                InterfaceC1722a A26 = b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                C8 E32 = E3(A25, A26);
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, E32);
                return true;
            case 6:
                InterfaceC1722a A27 = b.A2(parcel.readStrongBinder());
                InterfaceC0247Aa G35 = BinderC1479ya.G3(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                AbstractC1467y5.b(parcel);
                Context context = (Context) b.U2(A27);
                C1308uf z5 = C1308uf.z(context, G35, readInt4);
                context.getClass();
                BinderC1451xq binderC1451xq = (BinderC1451xq) ((C1430xC) new C0339Ob(z5.f14827b, context, (String) null).f9613l).e();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, binderC1451xq);
                return true;
            case 7:
                b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                parcel2.writeNoException();
                parcel2.writeStrongBinder(null);
                return true;
            case 8:
                InterfaceC1722a A28 = b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                InterfaceC0262Cb Y5 = Y(A28);
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, Y5);
                return true;
            case 9:
                InterfaceC1722a A29 = b.A2(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                AbstractC1467y5.b(parcel);
                InterfaceC0006a0 X5 = X(A29, readInt5);
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, X5);
                return true;
            case 10:
                InterfaceC1722a A210 = b.A2(parcel.readStrongBinder());
                Y0 y04 = (Y0) AbstractC1467y5.a(parcel, Y0.CREATOR);
                String readString4 = parcel.readString();
                int readInt6 = parcel.readInt();
                AbstractC1467y5.b(parcel);
                J k12 = k1(A210, y04, readString4, readInt6);
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, k12);
                return true;
            case 11:
                InterfaceC1722a A211 = b.A2(parcel.readStrongBinder());
                InterfaceC1722a A212 = b.A2(parcel.readStrongBinder());
                InterfaceC1722a A213 = b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                Mj mj = new Mj((View) b.U2(A211), (HashMap) b.U2(A212), (HashMap) b.U2(A213));
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, mj);
                return true;
            case 12:
                InterfaceC1722a A214 = b.A2(parcel.readStrongBinder());
                String readString5 = parcel.readString();
                InterfaceC0247Aa G36 = BinderC1479ya.G3(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                AbstractC1467y5.b(parcel);
                InterfaceC0270Dc S12 = S1(A214, readString5, G36, readInt7);
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, S12);
                return true;
            case 13:
                InterfaceC1722a A215 = b.A2(parcel.readStrongBinder());
                Y0 y05 = (Y0) AbstractC1467y5.a(parcel, Y0.CREATOR);
                String readString6 = parcel.readString();
                InterfaceC0247Aa G37 = BinderC1479ya.G3(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                AbstractC1467y5.b(parcel);
                J B02 = B0(A215, y05, readString6, G37, readInt8);
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, B02);
                return true;
            case 14:
                InterfaceC1722a A216 = b.A2(parcel.readStrongBinder());
                InterfaceC0247Aa G38 = BinderC1479ya.G3(parcel.readStrongBinder());
                int readInt9 = parcel.readInt();
                AbstractC1467y5.b(parcel);
                InterfaceC0911ld A32 = A3(A216, G38, readInt9);
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, A32);
                return true;
            case 15:
                InterfaceC1722a A217 = b.A2(parcel.readStrongBinder());
                InterfaceC0247Aa G39 = BinderC1479ya.G3(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                AbstractC1467y5.b(parcel);
                InterfaceC1392wb P22 = P2(A217, G39, readInt10);
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, P22);
                return true;
            case 16:
                InterfaceC1722a A218 = b.A2(parcel.readStrongBinder());
                InterfaceC0247Aa G310 = BinderC1479ya.G3(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener");
                    if (queryLocalInterface instanceof C1427x9) {
                        c1427x9 = (C1427x9) queryLocalInterface;
                    } else {
                        c1427x9 = new AbstractC1379w5(readStrongBinder, "com.google.android.gms.ads.internal.h5.client.IH5AdsEventListener", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                Context context2 = (Context) b.U2(A218);
                C1308uf z6 = C1308uf.z(context2, G310, readInt11);
                context2.getClass();
                c1427x9.getClass();
                BinderC1270tl binderC1270tl = (BinderC1270tl) new C0259Bf(z6.f14827b, context2, c1427x9).e.e();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, binderC1270tl);
                return true;
            case 17:
                InterfaceC1722a A219 = b.A2(parcel.readStrongBinder());
                InterfaceC0247Aa G311 = BinderC1479ya.G3(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                AbstractC1467y5.b(parcel);
                InterfaceC0034o0 f32 = f3(A219, G311, readInt12);
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, f32);
                return true;
            default:
                return false;
        }
    }

    @Override // B1.Q
    public final InterfaceC1392wb P2(InterfaceC1722a interfaceC1722a, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        return (Vm) C1308uf.z((Context) b.U2(interfaceC1722a), interfaceC0247Aa, i6).f14804F.e();
    }

    @Override // B1.Q
    public final InterfaceC0270Dc S1(InterfaceC1722a interfaceC1722a, String str, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        Context context = (Context) b.U2(interfaceC1722a);
        C1308uf z5 = C1308uf.z(context, interfaceC0247Aa, i6);
        context.getClass();
        return (BinderC1407wq) ((C1430xC) new C0339Ob(z5.f14827b, context, str).f9614m).e();
    }

    @Override // B1.Q
    public final InterfaceC0006a0 X(InterfaceC1722a interfaceC1722a, int i6) {
        return (BinderC0319Kf) C1308uf.z((Context) b.U2(interfaceC1722a), null, i6).f14861y.e();
    }

    @Override // B1.Q
    public final InterfaceC0262Cb Y(InterfaceC1722a interfaceC1722a) {
        Activity activity = (Activity) b.U2(interfaceC1722a);
        AdOverlayInfoParcel b2 = AdOverlayInfoParcel.b(activity.getIntent());
        if (b2 == null) {
            return new D1.b(activity, 4);
        }
        int i6 = b2.f6943u;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 != 5) {
                            return new D1.b(activity, 4);
                        }
                        return new D1.b(activity, 0);
                    }
                    return new o(activity, b2);
                }
                return new D1.b(activity, 2);
            }
            return new D1.b(activity, 1);
        }
        return new D1.b(activity, 3);
    }

    @Override // B1.Q
    public final F a2(InterfaceC1722a interfaceC1722a, String str, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        Context context = (Context) b.U2(interfaceC1722a);
        return new BinderC1405wo(C1308uf.z(context, interfaceC0247Aa, i6), context, str);
    }

    @Override // B1.Q
    public final InterfaceC0034o0 f3(InterfaceC1722a interfaceC1722a, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        return (Vl) C1308uf.z((Context) b.U2(interfaceC1722a), interfaceC0247Aa, i6).f14856t.e();
    }

    @Override // B1.Q
    public final J i3(InterfaceC1722a interfaceC1722a, Y0 y02, String str, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        Context context = (Context) b.U2(interfaceC1722a);
        C1308uf z5 = C1308uf.z(context, interfaceC0247Aa, i6);
        context.getClass();
        y02.getClass();
        str.getClass();
        C1518zC a6 = C1518zC.a(context);
        C1518zC a7 = C1518zC.a(y02);
        C1308uf c1308uf = z5.f14827b;
        C1430xC b2 = C1430xC.b(new C1139ql(c1308uf.f14860x, 9));
        C0488bq c0488bq = (C0488bq) C1430xC.b(new C0657fl(a6, c1308uf.f14829c, a7, c1308uf.f14862z, b2, C1430xC.b(AbstractC0821jb.f12637C), C1430xC.b(GA.f8309x))).e();
        Ao ao = (Ao) b2.e();
        a aVar = c1308uf.f14825a.f12125a;
        Ct.C(aVar);
        return new BinderC1493yo(context, y02, str, c0488bq, ao, aVar, (C0875kl) c1308uf.f14860x.e());
    }

    @Override // B1.Q
    public final J k1(InterfaceC1722a interfaceC1722a, Y0 y02, String str, int i6) {
        return new q((Context) b.U2(interfaceC1722a), y02, str, new a(242402000, i6, true, false));
    }

    @Override // B1.Q
    public final J m3(InterfaceC1722a interfaceC1722a, Y0 y02, String str, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        Context context = (Context) b.U2(interfaceC1722a);
        C1308uf z5 = C1308uf.z(context, interfaceC0247Aa, i6);
        context.getClass();
        y02.getClass();
        str.getClass();
        return (Do) ((C1430xC) new C0922lo(z5.f14827b, context, str, y02).f13024l).e();
    }
}
