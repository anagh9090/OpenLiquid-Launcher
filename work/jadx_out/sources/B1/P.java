package B1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.A8;
import com.google.android.gms.internal.ads.AbstractBinderC0255Bb;
import com.google.android.gms.internal.ads.AbstractBinderC0263Cc;
import com.google.android.gms.internal.ads.AbstractBinderC0867kd;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import com.google.android.gms.internal.ads.B8;
import com.google.android.gms.internal.ads.C0248Ab;
import com.google.android.gms.internal.ads.C0256Bc;
import com.google.android.gms.internal.ads.C0823jd;
import com.google.android.gms.internal.ads.C1348vb;
import com.google.android.gms.internal.ads.C8;
import com.google.android.gms.internal.ads.InterfaceC0247Aa;
import com.google.android.gms.internal.ads.InterfaceC0262Cb;
import com.google.android.gms.internal.ads.InterfaceC0270Dc;
import com.google.android.gms.internal.ads.InterfaceC0911ld;
import com.google.android.gms.internal.ads.InterfaceC1392wb;
import com.google.android.gms.internal.ads.Vm;
import d2.InterfaceC1722a;

/* loaded from: classes.dex */
public final class P extends AbstractC1379w5 implements Q {
    @Override // B1.Q
    public final InterfaceC0911ld A3(InterfaceC1722a interfaceC1722a, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        InterfaceC0911ld c0823jd;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.e(Q5, interfaceC0247Aa);
        Q5.writeInt(242402000);
        Parcel f0 = f0(Q5, 14);
        IBinder readStrongBinder = f0.readStrongBinder();
        int i7 = AbstractBinderC0867kd.f12798k;
        if (readStrongBinder == null) {
            c0823jd = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGenerator");
            if (queryLocalInterface instanceof InterfaceC0911ld) {
                c0823jd = (InterfaceC0911ld) queryLocalInterface;
            } else {
                c0823jd = new C0823jd(readStrongBinder);
            }
        }
        f0.recycle();
        return c0823jd;
    }

    @Override // B1.Q
    public final J B0(InterfaceC1722a interfaceC1722a, Y0 y02, String str, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        J h6;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.c(Q5, y02);
        Q5.writeString(str);
        AbstractC1467y5.e(Q5, interfaceC0247Aa);
        Q5.writeInt(242402000);
        Parcel f0 = f0(Q5, 13);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            h6 = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            if (queryLocalInterface instanceof J) {
                h6 = (J) queryLocalInterface;
            } else {
                h6 = new H(readStrongBinder);
            }
        }
        f0.recycle();
        return h6;
    }

    @Override // B1.Q
    public final C8 E3(InterfaceC1722a interfaceC1722a, InterfaceC1722a interfaceC1722a2) {
        C8 a8;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.e(Q5, interfaceC1722a2);
        Parcel f0 = f0(Q5, 5);
        IBinder readStrongBinder = f0.readStrongBinder();
        int i6 = B8.f7294k;
        if (readStrongBinder == null) {
            a8 = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
            if (queryLocalInterface instanceof C8) {
                a8 = (C8) queryLocalInterface;
            } else {
                a8 = new A8(readStrongBinder);
            }
        }
        f0.recycle();
        return a8;
    }

    @Override // B1.Q
    public final InterfaceC1392wb P2(InterfaceC1722a interfaceC1722a, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        InterfaceC1392wb c1348vb;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.e(Q5, interfaceC0247Aa);
        Q5.writeInt(242402000);
        Parcel f0 = f0(Q5, 15);
        IBinder readStrongBinder = f0.readStrongBinder();
        int i7 = Vm.f10707r;
        if (readStrongBinder == null) {
            c1348vb = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
            if (queryLocalInterface instanceof InterfaceC1392wb) {
                c1348vb = (InterfaceC1392wb) queryLocalInterface;
            } else {
                c1348vb = new C1348vb(readStrongBinder);
            }
        }
        f0.recycle();
        return c1348vb;
    }

    @Override // B1.Q
    public final InterfaceC0270Dc S1(InterfaceC1722a interfaceC1722a, String str, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        InterfaceC0270Dc c0256Bc;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        Q5.writeString(str);
        AbstractC1467y5.e(Q5, interfaceC0247Aa);
        Q5.writeInt(242402000);
        Parcel f0 = f0(Q5, 12);
        IBinder readStrongBinder = f0.readStrongBinder();
        int i7 = AbstractBinderC0263Cc.f7473k;
        if (readStrongBinder == null) {
            c0256Bc = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
            if (queryLocalInterface instanceof InterfaceC0270Dc) {
                c0256Bc = (InterfaceC0270Dc) queryLocalInterface;
            } else {
                c0256Bc = new C0256Bc(readStrongBinder);
            }
        }
        f0.recycle();
        return c0256Bc;
    }

    @Override // B1.Q
    public final InterfaceC0006a0 X(InterfaceC1722a interfaceC1722a, int i6) {
        InterfaceC0006a0 y5;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        Q5.writeInt(242402000);
        Parcel f0 = f0(Q5, 9);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            y5 = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
            if (queryLocalInterface instanceof InterfaceC0006a0) {
                y5 = (InterfaceC0006a0) queryLocalInterface;
            } else {
                y5 = new Y(readStrongBinder);
            }
        }
        f0.recycle();
        return y5;
    }

    @Override // B1.Q
    public final InterfaceC0262Cb Y(InterfaceC1722a interfaceC1722a) {
        InterfaceC0262Cb c0248Ab;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        Parcel f0 = f0(Q5, 8);
        IBinder readStrongBinder = f0.readStrongBinder();
        int i6 = AbstractBinderC0255Bb.f7308k;
        if (readStrongBinder == null) {
            c0248Ab = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
            if (queryLocalInterface instanceof InterfaceC0262Cb) {
                c0248Ab = (InterfaceC0262Cb) queryLocalInterface;
            } else {
                c0248Ab = new C0248Ab(readStrongBinder);
            }
        }
        f0.recycle();
        return c0248Ab;
    }

    @Override // B1.Q
    public final F a2(InterfaceC1722a interfaceC1722a, String str, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        F d6;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        Q5.writeString(str);
        AbstractC1467y5.e(Q5, interfaceC0247Aa);
        Q5.writeInt(242402000);
        Parcel f0 = f0(Q5, 3);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            d6 = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            if (queryLocalInterface instanceof F) {
                d6 = (F) queryLocalInterface;
            } else {
                d6 = new D(readStrongBinder);
            }
        }
        f0.recycle();
        return d6;
    }

    @Override // B1.Q
    public final InterfaceC0034o0 f3(InterfaceC1722a interfaceC1722a, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        InterfaceC0034o0 c0032n0;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.e(Q5, interfaceC0247Aa);
        Q5.writeInt(242402000);
        Parcel f0 = f0(Q5, 17);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            c0032n0 = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTester");
            if (queryLocalInterface instanceof InterfaceC0034o0) {
                c0032n0 = (InterfaceC0034o0) queryLocalInterface;
            } else {
                c0032n0 = new C0032n0(readStrongBinder);
            }
        }
        f0.recycle();
        return c0032n0;
    }

    @Override // B1.Q
    public final J i3(InterfaceC1722a interfaceC1722a, Y0 y02, String str, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        J h6;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.c(Q5, y02);
        Q5.writeString(str);
        AbstractC1467y5.e(Q5, interfaceC0247Aa);
        Q5.writeInt(242402000);
        Parcel f0 = f0(Q5, 1);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            h6 = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            if (queryLocalInterface instanceof J) {
                h6 = (J) queryLocalInterface;
            } else {
                h6 = new H(readStrongBinder);
            }
        }
        f0.recycle();
        return h6;
    }

    @Override // B1.Q
    public final J k1(InterfaceC1722a interfaceC1722a, Y0 y02, String str, int i6) {
        J h6;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.c(Q5, y02);
        Q5.writeString(str);
        Q5.writeInt(242402000);
        Parcel f0 = f0(Q5, 10);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            h6 = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            if (queryLocalInterface instanceof J) {
                h6 = (J) queryLocalInterface;
            } else {
                h6 = new H(readStrongBinder);
            }
        }
        f0.recycle();
        return h6;
    }

    @Override // B1.Q
    public final J m3(InterfaceC1722a interfaceC1722a, Y0 y02, String str, InterfaceC0247Aa interfaceC0247Aa, int i6) {
        J h6;
        Parcel Q5 = Q();
        AbstractC1467y5.e(Q5, interfaceC1722a);
        AbstractC1467y5.c(Q5, y02);
        Q5.writeString(str);
        AbstractC1467y5.e(Q5, interfaceC0247Aa);
        Q5.writeInt(242402000);
        Parcel f0 = f0(Q5, 2);
        IBinder readStrongBinder = f0.readStrongBinder();
        if (readStrongBinder == null) {
            h6 = null;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            if (queryLocalInterface instanceof J) {
                h6 = (J) queryLocalInterface;
            } else {
                h6 = new H(readStrongBinder);
            }
        }
        f0.recycle();
        return h6;
    }
}
