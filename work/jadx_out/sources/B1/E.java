package B1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.AbstractBinderC1423x5;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.C1119q8;
import com.google.android.gms.internal.ads.K8;
import com.google.android.gms.internal.ads.L8;
import com.google.android.gms.internal.ads.L9;
import com.google.android.gms.internal.ads.N8;
import com.google.android.gms.internal.ads.P8;
import com.google.android.gms.internal.ads.P9;
import com.google.android.gms.internal.ads.R8;
import com.google.android.gms.internal.ads.T8;
import x1.C2231a;

/* loaded from: classes.dex */
public abstract class E extends AbstractBinderC1423x5 implements F {
    public E() {
        super("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.google.android.gms.internal.ads.w5] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.android.gms.internal.ads.w5] */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        P8 p8;
        InterfaceC0050x interfaceC0050x = null;
        P9 p9 = null;
        T8 t8 = null;
        R8 r8 = null;
        S s4 = null;
        N8 n8 = null;
        L8 l8 = null;
        K8 k8 = null;
        switch (i6) {
            case 1:
                C a6 = a();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, a6);
                return true;
            case 2:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    if (queryLocalInterface instanceof InterfaceC0050x) {
                        interfaceC0050x = (InterfaceC0050x) queryLocalInterface;
                    } else {
                        interfaceC0050x = new C0046v(readStrongBinder);
                    }
                }
                AbstractC1467y5.b(parcel);
                S2(interfaceC0050x);
                parcel2.writeNoException();
                return true;
            case 3:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener");
                    if (queryLocalInterface2 instanceof K8) {
                        k8 = (K8) queryLocalInterface2;
                    } else {
                        k8 = new AbstractC1379w5(readStrongBinder2, "com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                w0(k8);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener");
                    if (queryLocalInterface3 instanceof L8) {
                        l8 = (L8) queryLocalInterface3;
                    } else {
                        l8 = new AbstractC1379w5(readStrongBinder3, "com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                T0(l8);
                parcel2.writeNoException();
                return true;
            case 5:
                String readString = parcel.readString();
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 == null) {
                    p8 = null;
                } else {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener");
                    if (queryLocalInterface4 instanceof P8) {
                        p8 = (P8) queryLocalInterface4;
                    } else {
                        p8 = new AbstractC1379w5(readStrongBinder4, "com.google.android.gms.ads.internal.formats.client.IOnCustomTemplateAdLoadedListener", 0);
                    }
                }
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener");
                    if (queryLocalInterface5 instanceof N8) {
                        n8 = (N8) queryLocalInterface5;
                    } else {
                        n8 = new AbstractC1379w5(readStrongBinder5, "com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                g3(readString, p8, n8);
                parcel2.writeNoException();
                return true;
            case 6:
                C1119q8 c1119q8 = (C1119q8) AbstractC1467y5.a(parcel, C1119q8.CREATOR);
                AbstractC1467y5.b(parcel);
                h3(c1119q8);
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    if (queryLocalInterface6 instanceof S) {
                        s4 = (S) queryLocalInterface6;
                    } else {
                        s4 = new S(readStrongBinder6);
                    }
                }
                AbstractC1467y5.b(parcel);
                J2(s4);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener");
                    if (queryLocalInterface7 instanceof R8) {
                        r8 = (R8) queryLocalInterface7;
                    } else {
                        r8 = new AbstractC1379w5(readStrongBinder7, "com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener", 0);
                    }
                }
                Y0 y02 = (Y0) AbstractC1467y5.a(parcel, Y0.CREATOR);
                AbstractC1467y5.b(parcel);
                i1(r8, y02);
                parcel2.writeNoException();
                return true;
            case 9:
                x1.d dVar = (x1.d) AbstractC1467y5.a(parcel, x1.d.CREATOR);
                AbstractC1467y5.b(parcel);
                j2(dVar);
                parcel2.writeNoException();
                return true;
            case 10:
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener");
                    if (queryLocalInterface8 instanceof T8) {
                        t8 = (T8) queryLocalInterface8;
                    } else {
                        t8 = new AbstractC1379w5(readStrongBinder8, "com.google.android.gms.ads.internal.formats.client.IOnUnifiedNativeAdLoadedListener", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                H2(t8);
                parcel2.writeNoException();
                return true;
            case 11:
            case 12:
            default:
                return false;
            case 13:
                L9 l9 = (L9) AbstractC1467y5.a(parcel, L9.CREATOR);
                AbstractC1467y5.b(parcel);
                z3(l9);
                parcel2.writeNoException();
                return true;
            case 14:
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.ads.internal.instream.client.IInstreamAdLoadCallback");
                    if (queryLocalInterface9 instanceof P9) {
                        p9 = (P9) queryLocalInterface9;
                    } else {
                        p9 = new AbstractC1379w5(readStrongBinder9, "com.google.android.gms.ads.internal.instream.client.IInstreamAdLoadCallback", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                J1(p9);
                parcel2.writeNoException();
                return true;
            case 15:
                C2231a c2231a = (C2231a) AbstractC1467y5.a(parcel, C2231a.CREATOR);
                AbstractC1467y5.b(parcel);
                E2(c2231a);
                parcel2.writeNoException();
                return true;
        }
    }
}
