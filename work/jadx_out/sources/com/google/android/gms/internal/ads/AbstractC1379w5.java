package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.w5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1379w5 implements IInterface {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f15109k;

    /* renamed from: l, reason: collision with root package name */
    public final IBinder f15110l;

    /* renamed from: m, reason: collision with root package name */
    public final String f15111m;

    public /* synthetic */ AbstractC1379w5(IBinder iBinder, String str, int i6) {
        this.f15109k = i6;
        this.f15110l = iBinder;
        this.f15111m = str;
    }

    public Parcel A2(Parcel parcel, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f15110l.transact(i6, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e) {
                obtain.recycle();
                throw e;
            }
        } finally {
            parcel.recycle();
        }
    }

    public Parcel O(Parcel parcel, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f15110l.transact(i6, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e) {
                obtain.recycle();
                throw e;
            }
        } finally {
            parcel.recycle();
        }
    }

    public Parcel Q() {
        switch (this.f15109k) {
            case 0:
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(this.f15111m);
                return obtain;
            default:
                Parcel obtain2 = Parcel.obtain();
                obtain2.writeInterfaceToken(this.f15111m);
                return obtain2;
        }
    }

    public void U2(Parcel parcel, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f15110l.transact(i6, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        switch (this.f15109k) {
            case 0:
                return this.f15110l;
            case 1:
                return this.f15110l;
            case 2:
                return this.f15110l;
            default:
                return this.f15110l;
        }
    }

    public Parcel f0(Parcel parcel, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            try {
                this.f15110l.transact(i6, parcel, obtain, 0);
                obtain.readException();
                return obtain;
            } catch (RuntimeException e) {
                obtain.recycle();
                throw e;
            }
        } finally {
            parcel.recycle();
        }
    }

    public void s2(Parcel parcel, int i6) {
        Parcel obtain = Parcel.obtain();
        try {
            this.f15110l.transact(i6, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    public void v2(Parcel parcel, int i6) {
        try {
            this.f15110l.transact(i6, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
