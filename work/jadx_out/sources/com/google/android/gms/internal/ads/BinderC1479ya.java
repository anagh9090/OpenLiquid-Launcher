package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.mediation.customevent.CustomEventAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;

/* renamed from: com.google.android.gms.internal.ads.ya, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1479ya extends AbstractBinderC1423x5 implements InterfaceC0247Aa {
    public BinderC1479ya() {
        super("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.ads.Aa, com.google.android.gms.internal.ads.w5] */
    public static InterfaceC0247Aa G3(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
        if (queryLocalInterface instanceof InterfaceC0247Aa) {
            return (InterfaceC0247Aa) queryLocalInterface;
        }
        return new AbstractC1379w5(iBinder, "com.google.android.gms.ads.internal.mediation.client.IAdapterCreator", 0);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0247Aa
    public final InterfaceC0691gb B(String str) {
        return new BinderC0865kb((RtbAdapter) Class.forName(str, false, AbstractC0821jb.class.getClassLoader()).getDeclaredConstructor(null).newInstance(null));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0247Aa
    public final InterfaceC0261Ca E(String str) {
        try {
            try {
                Class<?> cls = Class.forName(str, false, BinderC1479ya.class.getClassLoader());
                if (G1.e.class.isAssignableFrom(cls)) {
                    return new BinderC0350Qa((G1.e) cls.getDeclaredConstructor(null).newInstance(null));
                }
                if (G1.a.class.isAssignableFrom(cls)) {
                    return new BinderC0350Qa((G1.a) cls.getDeclaredConstructor(null).newInstance(null));
                }
                E1.k.h("Could not instantiate mediation adapter: " + str + " (not a valid adapter).");
                throw new RemoteException();
            } catch (Throwable unused) {
                E1.k.j(5);
                throw new RemoteException();
            }
        } catch (Throwable unused2) {
            E1.k.d("Reflection failed, retrying using direct instantiation");
            if ("com.google.ads.mediation.admob.AdMobAdapter".equals(str)) {
                return new BinderC0350Qa(new AdMobAdapter());
            }
            if ("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str)) {
                return new BinderC0350Qa(new CustomEventAdapter());
            }
            throw new RemoteException();
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        return false;
                    }
                    String readString = parcel.readString();
                    AbstractC1467y5.b(parcel);
                    boolean H5 = H(readString);
                    parcel2.writeNoException();
                    parcel2.writeInt(H5 ? 1 : 0);
                    return true;
                }
                String readString2 = parcel.readString();
                AbstractC1467y5.b(parcel);
                InterfaceC0691gb B5 = B(readString2);
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, B5);
                return true;
            }
            String readString3 = parcel.readString();
            AbstractC1467y5.b(parcel);
            boolean a02 = a0(readString3);
            parcel2.writeNoException();
            parcel2.writeInt(a02 ? 1 : 0);
            return true;
        }
        String readString4 = parcel.readString();
        AbstractC1467y5.b(parcel);
        InterfaceC0261Ca E5 = E(readString4);
        parcel2.writeNoException();
        AbstractC1467y5.e(parcel2, E5);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0247Aa
    public final boolean H(String str) {
        try {
            return G1.a.class.isAssignableFrom(Class.forName(str, false, BinderC1479ya.class.getClassLoader()));
        } catch (Throwable unused) {
            E1.k.h("Could not load custom event implementation class as Adapter: " + str + ", assuming old custom event implementation.");
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0247Aa
    public final boolean a0(String str) {
        try {
            return H1.a.class.isAssignableFrom(Class.forName(str, false, BinderC1479ya.class.getClassLoader()));
        } catch (Throwable unused) {
            E1.k.h("Could not load custom event implementation class: " + str + ", trying Adapter implementation class.");
            return false;
        }
    }
}
