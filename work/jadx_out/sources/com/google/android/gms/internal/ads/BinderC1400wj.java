package com.google.android.gms.internal.ads;

import B1.InterfaceC0045u0;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import d2.InterfaceC1722a;

/* renamed from: com.google.android.gms.internal.ads.wj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1400wj extends AbstractBinderC1423x5 implements InterfaceC1382w8 {

    /* renamed from: k, reason: collision with root package name */
    public final Gj f15193k;

    /* renamed from: l, reason: collision with root package name */
    public InterfaceC1722a f15194l;

    public BinderC1400wj(Gj gj) {
        super("com.google.android.gms.ads.internal.formats.client.IMediaContent");
        this.f15193k = gj;
    }

    public static float G3(InterfaceC1722a interfaceC1722a) {
        Drawable drawable;
        if (interfaceC1722a != null && (drawable = (Drawable) d2.b.U2(interfaceC1722a)) != null && drawable.getIntrinsicWidth() != -1 && drawable.getIntrinsicHeight() != -1) {
            return drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight();
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.google.android.gms.internal.ads.w5] */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        float f6;
        Q8 abstractC1379w5;
        InterfaceC0306Ie interfaceC0306Ie;
        float f7 = 0.0f;
        int i7 = 0;
        switch (i6) {
            case 2:
                Gj gj = this.f15193k;
                if (gj.C() != 0.0f) {
                    f7 = gj.C();
                } else if (gj.J() != null) {
                    try {
                        f7 = gj.J().a();
                    } catch (RemoteException unused) {
                        E1.k.f();
                    }
                } else {
                    InterfaceC1722a interfaceC1722a = this.f15194l;
                    if (interfaceC1722a != null) {
                        f7 = G3(interfaceC1722a);
                    } else {
                        InterfaceC1470y8 M5 = gj.M();
                        if (M5 != null) {
                            if (M5.j() != -1 && M5.f() != -1) {
                                f6 = M5.j() / M5.f();
                            } else {
                                f6 = 0.0f;
                            }
                            f7 = f6 == 0.0f ? G3(M5.c()) : f6;
                        }
                    }
                }
                parcel2.writeNoException();
                parcel2.writeFloat(f7);
                return true;
            case 3:
                InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                AbstractC1467y5.b(parcel);
                this.f15194l = A22;
                parcel2.writeNoException();
                return true;
            case 4:
                InterfaceC1722a d6 = d();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, d6);
                return true;
            case 5:
                Gj gj2 = this.f15193k;
                if (gj2.J() != null) {
                    f7 = gj2.J().h();
                }
                parcel2.writeNoException();
                parcel2.writeFloat(f7);
                return true;
            case 6:
                Gj gj3 = this.f15193k;
                if (gj3.J() != null) {
                    f7 = gj3.J().c();
                }
                parcel2.writeNoException();
                parcel2.writeFloat(f7);
                return true;
            case 7:
                InterfaceC0045u0 J2 = this.f15193k.J();
                parcel2.writeNoException();
                AbstractC1467y5.e(parcel2, J2);
                return true;
            case 8:
                if (this.f15193k.J() != null) {
                    i7 = 1;
                }
                parcel2.writeNoException();
                ClassLoader classLoader = AbstractC1467y5.f15509a;
                parcel2.writeInt(i7);
                return true;
            case 9:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder == null) {
                    abstractC1379w5 = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IOnMediaContentChangedListener");
                    if (queryLocalInterface instanceof Q8) {
                        abstractC1379w5 = (Q8) queryLocalInterface;
                    } else {
                        abstractC1379w5 = new AbstractC1379w5(readStrongBinder, "com.google.android.gms.ads.internal.formats.client.IOnMediaContentChangedListener", 0);
                    }
                }
                AbstractC1467y5.b(parcel);
                H3(abstractC1379w5);
                parcel2.writeNoException();
                return true;
            case 10:
                Gj gj4 = this.f15193k;
                synchronized (gj4) {
                    interfaceC0306Ie = gj4.f8445j;
                }
                if (interfaceC0306Ie != null) {
                    i7 = 1;
                }
                parcel2.writeNoException();
                ClassLoader classLoader2 = AbstractC1467y5.f15509a;
                parcel2.writeInt(i7);
                return true;
            default:
                return false;
        }
    }

    public final void H3(Q8 q8) {
        if (this.f15193k.J() instanceof BinderC0378Ue) {
            BinderC0378Ue binderC0378Ue = (BinderC0378Ue) this.f15193k.J();
            synchronized (binderC0378Ue.f10441l) {
                binderC0378Ue.f10453x = q8;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1382w8
    public final InterfaceC1722a d() {
        InterfaceC1722a interfaceC1722a = this.f15194l;
        if (interfaceC1722a != null) {
            return interfaceC1722a;
        }
        InterfaceC1470y8 M5 = this.f15193k.M();
        if (M5 == null) {
            return null;
        }
        return M5.c();
    }
}
