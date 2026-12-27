package p;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import com.google.android.gms.internal.ads.D7;
import h5.RunnableC1812p;

/* renamed from: p.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1995c extends Binder implements a.b {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f23380m = 0;

    /* renamed from: k, reason: collision with root package name */
    public final Handler f23381k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ D7 f23382l;

    public BinderC1995c(D7 d7) {
        this.f23382l = d7;
        attachInterface(this, "android.support.customtabs.ICustomTabsCallback");
        this.f23381k = new Handler(Looper.getMainLooper());
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [a.b, a.a, java.lang.Object] */
    public static a.b O(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsCallback");
        if (queryLocalInterface != null && (queryLocalInterface instanceof a.b)) {
            return (a.b) queryLocalInterface;
        }
        ?? obj = new Object();
        obj.f4517k = iBinder;
        return obj;
    }

    @Override // a.b
    public final void I2(String str, Bundle bundle) {
        if (this.f23382l == null) {
            return;
        }
        this.f23381k.post(new RunnableC1993a(this, str, bundle, 1));
    }

    @Override // a.b
    public final void V2(Bundle bundle) {
        if (this.f23382l == null) {
            return;
        }
        this.f23381k.post(new RunnableC1812p(this, bundle, 2, false));
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        Uri uri;
        boolean z5;
        Bundle bundle;
        if (i6 != 1598968902) {
            Bundle bundle2 = null;
            D7 d7 = this.f23382l;
            switch (i6) {
                case 2:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsCallback");
                    int readInt = parcel.readInt();
                    if (parcel.readInt() != 0) {
                        bundle2 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    if (d7 != null) {
                        this.f23381k.post(new D.b(this, readInt, bundle2, 6));
                    }
                    parcel2.writeNoException();
                    return true;
                case 3:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsCallback");
                    String readString = parcel.readString();
                    if (parcel.readInt() != 0) {
                        bundle2 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    if (d7 != null) {
                        this.f23381k.post(new RunnableC1993a(this, readString, bundle2, 0));
                    }
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsCallback");
                    if (parcel.readInt() != 0) {
                        bundle2 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    V2(bundle2);
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsCallback");
                    String readString2 = parcel.readString();
                    if (parcel.readInt() != 0) {
                        bundle2 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    I2(readString2, bundle2);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsCallback");
                    int readInt2 = parcel.readInt();
                    if (parcel.readInt() != 0) {
                        uri = (Uri) Uri.CREATOR.createFromParcel(parcel);
                    } else {
                        uri = null;
                    }
                    if (parcel.readInt() != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (parcel.readInt() != 0) {
                        bundle2 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    Bundle bundle3 = bundle2;
                    if (d7 != null) {
                        this.f23381k.post(new RunnableC1994b(this, readInt2, uri, z5, bundle3));
                    }
                    parcel2.writeNoException();
                    return true;
                case 7:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsCallback");
                    String readString3 = parcel.readString();
                    if (parcel.readInt() != 0) {
                        bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    } else {
                        bundle = null;
                    }
                    if (d7 != null) {
                        bundle2 = d7.b(readString3, bundle);
                    }
                    parcel2.writeNoException();
                    if (bundle2 != null) {
                        parcel2.writeInt(1);
                        bundle2.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                default:
                    return super.onTransact(i6, parcel, parcel2, i7);
            }
        }
        parcel2.writeString("android.support.customtabs.ICustomTabsCallback");
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
