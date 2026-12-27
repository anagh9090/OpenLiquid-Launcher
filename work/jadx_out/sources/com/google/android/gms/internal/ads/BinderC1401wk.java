package com.google.android.gms.internal.ads;

import B1.InterfaceC0045u0;
import android.content.Context;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import d2.InterfaceC1722a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import r.C2044j;

/* renamed from: com.google.android.gms.internal.ads.wk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1401wk extends AbstractBinderC1423x5 implements J8 {

    /* renamed from: k, reason: collision with root package name */
    public final Context f15195k;

    /* renamed from: l, reason: collision with root package name */
    public final Gj f15196l;

    /* renamed from: m, reason: collision with root package name */
    public Oj f15197m;

    /* renamed from: n, reason: collision with root package name */
    public Cj f15198n;

    public BinderC1401wk(Context context, Gj gj, Oj oj, Cj cj) {
        super("com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
        this.f15195k = context;
        this.f15196l = gj;
        this.f15197m = oj;
        this.f15198n = cj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v21, types: [java.util.Map, r.j] */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        String str;
        List<String> arrayList;
        Cj cj;
        InterfaceC1382w8 interfaceC1382w8 = null;
        int i7 = 0;
        switch (i6) {
            case 1:
                String readString = parcel.readString();
                AbstractC1467y5.b(parcel);
                String str2 = (String) this.f15196l.I().get(readString);
                parcel2.writeNoException();
                parcel2.writeString(str2);
                return true;
            case 2:
                String readString2 = parcel.readString();
                AbstractC1467y5.b(parcel);
                InterfaceC1470y8 interfaceC1470y8 = (InterfaceC1470y8) this.f15196l.H().get(readString2);
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, interfaceC1470y8);
                return true;
            case 3:
                Gj gj = this.f15196l;
                try {
                    C2044j H5 = gj.H();
                    C2044j I5 = gj.I();
                    String[] strArr = new String[H5.f23575m + I5.f23575m];
                    int i8 = 0;
                    for (int i9 = 0; i9 < H5.f23575m; i9++) {
                        strArr[i8] = (String) H5.f(i9);
                        i8++;
                    }
                    while (i7 < I5.f23575m) {
                        strArr[i8] = (String) I5.f(i7);
                        i8++;
                        i7++;
                    }
                    arrayList = Arrays.asList(strArr);
                } catch (NullPointerException e) {
                    A1.r.f67A.g.i("InternalNativeCustomTemplateAdShim.getAvailableAssetNames", e);
                    arrayList = new ArrayList<>();
                }
                parcel2.writeNoException();
                parcel2.writeStringList(arrayList);
                return true;
            case 4:
                String a6 = this.f15196l.a();
                parcel2.writeNoException();
                parcel2.writeString(a6);
                return true;
            case 5:
                String readString3 = parcel.readString();
                AbstractC1467y5.b(parcel);
                Cj cj2 = this.f15198n;
                if (cj2 != null) {
                    cj2.e(readString3);
                }
                parcel2.writeNoException();
                return true;
            case 6:
                n();
                parcel2.writeNoException();
                return true;
            case 7:
                InterfaceC0045u0 J2 = this.f15196l.J();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, J2);
                return true;
            case 8:
                Cj cj3 = this.f15198n;
                if (cj3 != null) {
                    cj3.x();
                }
                this.f15198n = null;
                this.f15197m = null;
                parcel2.writeNoException();
                return true;
            case 9:
                InterfaceC1722a g = g();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, g);
                return true;
            case 10:
                InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                boolean N5 = N(A22);
                parcel2.writeNoException();
                parcel2.writeInt(N5 ? 1 : 0);
                return true;
            case 11:
                parcel2.writeNoException();
                ClassLoader classLoader = AbstractC1467y5.f15509a;
                parcel2.writeStrongBinder(null);
                return true;
            case 12:
                Cj cj4 = this.f15198n;
                if (cj4 == null || cj4.f7526n.c()) {
                    Gj gj2 = this.f15196l;
                    if (gj2.Q() != null && gj2.R() == null) {
                        i7 = 1;
                    }
                }
                parcel2.writeNoException();
                ClassLoader classLoader2 = AbstractC1467y5.f15509a;
                parcel2.writeInt(i7);
                return true;
            case 13:
                Gj gj3 = this.f15196l;
                C0528cn T5 = gj3.T();
                if (T5 != null) {
                    Si si = A1.r.f67A.f87v;
                    Pr pr = T5.f11653a;
                    si.getClass();
                    Si.h(pr);
                    if (gj3.Q() != null) {
                        gj3.Q().a("onSdkLoaded", new C2044j(0));
                    }
                    i7 = 1;
                } else {
                    E1.k.h("Trying to start OMID session before creation.");
                }
                parcel2.writeNoException();
                ClassLoader classLoader3 = AbstractC1467y5.f15509a;
                parcel2.writeInt(i7);
                return true;
            case 14:
                InterfaceC1722a A23 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                Object U22 = d2.b.U2(A23);
                if ((U22 instanceof View) && this.f15196l.T() != null && (cj = this.f15198n) != null) {
                    cj.g((View) U22);
                }
                parcel2.writeNoException();
                return true;
            case 15:
                try {
                    Gj gj4 = this.f15196l;
                    synchronized (gj4) {
                        str = gj4.f8460y;
                    }
                    if (Objects.equals(str, "Google")) {
                        E1.k.h("Illegal argument specified for omid partner name.");
                    } else if (TextUtils.isEmpty(str)) {
                        E1.k.h("Not starting OMID session. OM partner name has not been configured.");
                    } else {
                        Cj cj5 = this.f15198n;
                        if (cj5 != null) {
                            cj5.y(str, false);
                        }
                    }
                } catch (NullPointerException e4) {
                    A1.r.f67A.g.i("InternalNativeCustomTemplateAdShim.initializeDisplayOpenMeasurement", e4);
                }
                parcel2.writeNoException();
                return true;
            case 16:
                try {
                    interfaceC1382w8 = this.f15198n.f7518C.a();
                } catch (NullPointerException e6) {
                    A1.r.f67A.g.i("InternalNativeCustomTemplateAdShim.getMediaContent", e6);
                }
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, interfaceC1382w8);
                return true;
            case 17:
                InterfaceC1722a A24 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                boolean U5 = U(A24);
                parcel2.writeNoException();
                parcel2.writeInt(U5 ? 1 : 0);
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.J8
    public final boolean N(InterfaceC1722a interfaceC1722a) {
        Oj oj;
        Object U22 = d2.b.U2(interfaceC1722a);
        if ((U22 instanceof ViewGroup) && (oj = this.f15197m) != null && oj.c((ViewGroup) U22, true)) {
            this.f15196l.R().B0(new Yi(3, this));
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.J8
    public final boolean U(InterfaceC1722a interfaceC1722a) {
        Oj oj;
        Object U22 = d2.b.U2(interfaceC1722a);
        if (!(U22 instanceof ViewGroup) || (oj = this.f15197m) == null || !oj.c((ViewGroup) U22, false)) {
            return false;
        }
        this.f15196l.P().B0(new Yi(3, this));
        return true;
    }

    @Override // com.google.android.gms.internal.ads.J8
    public final String d() {
        return this.f15196l.a();
    }

    @Override // com.google.android.gms.internal.ads.J8
    public final InterfaceC1722a g() {
        return new d2.b(this.f15195k);
    }

    public final void n() {
        Cj cj = this.f15198n;
        if (cj != null) {
            synchronized (cj) {
                if (cj.f7535w) {
                    return;
                }
                cj.f7524l.s();
            }
        }
    }
}
