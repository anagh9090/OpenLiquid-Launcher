package a;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import p.BinderC1995c;
import p.BinderC1997e;

/* loaded from: classes.dex */
public final class c implements d {

    /* renamed from: k, reason: collision with root package name */
    public IBinder f4518k;

    @Override // a.d
    public final boolean K0(b bVar, Uri uri) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
            obtain.writeStrongBinder((BinderC1995c) bVar);
            boolean z5 = true;
            if (uri != null) {
                obtain.writeInt(1);
                uri.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            if (!this.f4518k.transact(7, obtain, obtain2, 0)) {
                int i6 = BinderC1997e.f23385l;
            }
            obtain2.readException();
            if (obtain2.readInt() == 0) {
                z5 = false;
            }
            obtain2.recycle();
            obtain.recycle();
            return z5;
        } catch (Throwable th) {
            obtain2.recycle();
            obtain.recycle();
            throw th;
        }
    }

    @Override // a.d
    public final boolean X2(BinderC1995c binderC1995c) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
            obtain.writeStrongBinder(binderC1995c);
            boolean z5 = false;
            if (!this.f4518k.transact(3, obtain, obtain2, 0)) {
                int i6 = BinderC1997e.f23385l;
            }
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                z5 = true;
            }
            return z5;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f4518k;
    }

    @Override // a.d
    public final int e2(b bVar, String str, Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
            obtain.writeStrongBinder((BinderC1995c) bVar);
            obtain.writeString(str);
            obtain.writeInt(1);
            bundle.writeToParcel(obtain, 0);
            if (!this.f4518k.transact(8, obtain, obtain2, 0)) {
                int i6 = BinderC1997e.f23385l;
            }
            obtain2.readException();
            return obtain2.readInt();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // a.d
    public final boolean l3() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("android.support.customtabs.ICustomTabsService");
            obtain.writeLong(0L);
            boolean z5 = false;
            if (!this.f4518k.transact(2, obtain, obtain2, 0)) {
                int i6 = BinderC1997e.f23385l;
            }
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                z5 = true;
            }
            return z5;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
