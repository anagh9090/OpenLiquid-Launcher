package p;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.browser.customtabs.CustomTabsService;
import java.util.NoSuchElementException;

/* renamed from: p.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1997e extends Binder implements a.d {

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f23385l = 0;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ CustomTabsService f23386k;

    public BinderC1997e(CustomTabsService customTabsService) {
        this.f23386k = customTabsService;
        attachInterface(this, "android.support.customtabs.ICustomTabsService");
    }

    public static PendingIntent O(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("android.support.customtabs.extra.SESSION_ID");
        bundle.remove("android.support.customtabs.extra.SESSION_ID");
        return pendingIntent;
    }

    @Override // a.d
    public final boolean K0(a.b bVar, Uri uri) {
        if (bVar != null) {
            return this.f23386k.f();
        }
        throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
    }

    public final boolean Q(a.b bVar, PendingIntent pendingIntent) {
        final C1999g c1999g = new C1999g(bVar, pendingIntent);
        try {
            IBinder.DeathRecipient deathRecipient = new IBinder.DeathRecipient() { // from class: p.d
                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() {
                    IBinder asBinder;
                    BinderC1997e binderC1997e = BinderC1997e.this;
                    C1999g c1999g2 = c1999g;
                    CustomTabsService customTabsService = binderC1997e.f23386k;
                    customTabsService.getClass();
                    try {
                        synchronized (customTabsService.f5297k) {
                            try {
                                a.b bVar2 = c1999g2.f23389a;
                                if (bVar2 == null) {
                                    asBinder = null;
                                } else {
                                    asBinder = bVar2.asBinder();
                                }
                                if (asBinder == null) {
                                    return;
                                }
                                asBinder.unlinkToDeath((IBinder.DeathRecipient) customTabsService.f5297k.get(asBinder), 0);
                                customTabsService.f5297k.remove(asBinder);
                            } finally {
                            }
                        }
                    } catch (NoSuchElementException unused) {
                    }
                }
            };
            synchronized (this.f23386k.f5297k) {
                bVar.asBinder().linkToDeath(deathRecipient, 0);
                this.f23386k.f5297k.put(bVar.asBinder(), deathRecipient);
            }
            return this.f23386k.c();
        } catch (RemoteException unused) {
            return false;
        }
    }

    @Override // a.d
    public final boolean X2(BinderC1995c binderC1995c) {
        return Q(binderC1995c, null);
    }

    @Override // a.d
    public final int e2(a.b bVar, String str, Bundle bundle) {
        PendingIntent O5 = O(bundle);
        if (bVar == null && O5 == null) {
            throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
        }
        return this.f23386k.d();
    }

    @Override // a.d
    public final boolean l3() {
        return this.f23386k.i();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 != 1598968902) {
            CustomTabsService customTabsService = this.f23386k;
            Bundle bundle = null;
            Bundle bundle2 = null;
            Bundle bundle3 = null;
            Bundle bundle4 = null;
            Bundle bundle5 = null;
            Bundle bundle6 = null;
            Uri uri = null;
            Bundle bundle7 = null;
            switch (i6) {
                case 2:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    parcel.readLong();
                    boolean i8 = customTabsService.i();
                    parcel2.writeNoException();
                    parcel2.writeInt(i8 ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    boolean Q5 = Q(BinderC1995c.O(parcel.readStrongBinder()), null);
                    parcel2.writeNoException();
                    parcel2.writeInt(Q5 ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    a.b O5 = BinderC1995c.O(parcel.readStrongBinder());
                    if (parcel.readInt() != 0) {
                    }
                    if (parcel.readInt() != 0) {
                        bundle = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    parcel.createTypedArrayList(Bundle.CREATOR);
                    PendingIntent O6 = O(bundle);
                    if (O5 == null && O6 == null) {
                        throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
                    }
                    boolean b2 = customTabsService.b();
                    parcel2.writeNoException();
                    parcel2.writeInt(b2 ? 1 : 0);
                    return true;
                case 5:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    parcel.readString();
                    if (parcel.readInt() != 0) {
                    }
                    Bundle a6 = customTabsService.a();
                    parcel2.writeNoException();
                    if (a6 != null) {
                        parcel2.writeInt(1);
                        a6.writeToParcel(parcel2, 1);
                        return true;
                    }
                    parcel2.writeInt(0);
                    return true;
                case 6:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    a.b O7 = BinderC1995c.O(parcel.readStrongBinder());
                    if (parcel.readInt() != 0) {
                        bundle7 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    PendingIntent O8 = O(bundle7);
                    if (O7 == null && O8 == null) {
                        throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
                    }
                    boolean g = customTabsService.g();
                    parcel2.writeNoException();
                    parcel2.writeInt(g ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    a.b O9 = BinderC1995c.O(parcel.readStrongBinder());
                    if (parcel.readInt() != 0) {
                        uri = (Uri) Uri.CREATOR.createFromParcel(parcel);
                    }
                    boolean K02 = K0(O9, uri);
                    parcel2.writeNoException();
                    parcel2.writeInt(K02 ? 1 : 0);
                    return true;
                case 8:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    a.b O10 = BinderC1995c.O(parcel.readStrongBinder());
                    String readString = parcel.readString();
                    if (parcel.readInt() != 0) {
                        bundle6 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    int e22 = e2(O10, readString, bundle6);
                    parcel2.writeNoException();
                    parcel2.writeInt(e22);
                    return true;
                case 9:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    a.b O11 = BinderC1995c.O(parcel.readStrongBinder());
                    parcel.readInt();
                    if (parcel.readInt() != 0) {
                    }
                    if (parcel.readInt() != 0) {
                        bundle5 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    PendingIntent O12 = O(bundle5);
                    if (O11 == null && O12 == null) {
                        throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
                    }
                    boolean h6 = customTabsService.h();
                    parcel2.writeNoException();
                    parcel2.writeInt(h6 ? 1 : 0);
                    return true;
                case 10:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    a.b O13 = BinderC1995c.O(parcel.readStrongBinder());
                    if (parcel.readInt() != 0) {
                        bundle4 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    boolean Q6 = Q(O13, O(bundle4));
                    parcel2.writeNoException();
                    parcel2.writeInt(Q6 ? 1 : 0);
                    return true;
                case 11:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    a.b O14 = BinderC1995c.O(parcel.readStrongBinder());
                    if (parcel.readInt() != 0) {
                    }
                    if (parcel.readInt() != 0) {
                        bundle3 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    PendingIntent O15 = O(bundle3);
                    if (O14 == null && O15 == null) {
                        throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
                    }
                    boolean f6 = this.f23386k.f();
                    parcel2.writeNoException();
                    parcel2.writeInt(f6 ? 1 : 0);
                    return true;
                case 12:
                    parcel.enforceInterface("android.support.customtabs.ICustomTabsService");
                    a.b O16 = BinderC1995c.O(parcel.readStrongBinder());
                    if (parcel.readInt() != 0) {
                    }
                    parcel.readInt();
                    if (parcel.readInt() != 0) {
                        bundle2 = (Bundle) Bundle.CREATOR.createFromParcel(parcel);
                    }
                    PendingIntent O17 = O(bundle2);
                    if (O16 == null && O17 == null) {
                        throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
                    }
                    boolean e = customTabsService.e();
                    parcel2.writeNoException();
                    parcel2.writeInt(e ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i6, parcel, parcel2, i7);
            }
        }
        parcel2.writeString("android.support.customtabs.ICustomTabsService");
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
