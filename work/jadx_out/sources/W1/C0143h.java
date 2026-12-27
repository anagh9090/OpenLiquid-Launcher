package W1;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import i2.AbstractC1825b;

/* renamed from: W1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0143h extends X1.a {
    public static final Parcelable.Creator<C0143h> CREATOR = new A1.j(24);

    /* renamed from: y, reason: collision with root package name */
    public static final Scope[] f3870y = new Scope[0];

    /* renamed from: z, reason: collision with root package name */
    public static final T1.d[] f3871z = new T1.d[0];

    /* renamed from: k, reason: collision with root package name */
    public final int f3872k;

    /* renamed from: l, reason: collision with root package name */
    public final int f3873l;

    /* renamed from: m, reason: collision with root package name */
    public final int f3874m;

    /* renamed from: n, reason: collision with root package name */
    public String f3875n;

    /* renamed from: o, reason: collision with root package name */
    public IBinder f3876o;

    /* renamed from: p, reason: collision with root package name */
    public Scope[] f3877p;

    /* renamed from: q, reason: collision with root package name */
    public Bundle f3878q;

    /* renamed from: r, reason: collision with root package name */
    public Account f3879r;

    /* renamed from: s, reason: collision with root package name */
    public T1.d[] f3880s;

    /* renamed from: t, reason: collision with root package name */
    public T1.d[] f3881t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f3882u;

    /* renamed from: v, reason: collision with root package name */
    public final int f3883v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f3884w;

    /* renamed from: x, reason: collision with root package name */
    public final String f3885x;

    public C0143h(int i6, int i7, int i8, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, T1.d[] dVarArr, T1.d[] dVarArr2, boolean z5, int i9, boolean z6, String str2) {
        Scope[] scopeArr2;
        Bundle bundle2;
        T1.d[] dVarArr3;
        IInterface abstractC1379w5;
        if (scopeArr == null) {
            scopeArr2 = f3870y;
        } else {
            scopeArr2 = scopeArr;
        }
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = bundle;
        }
        T1.d[] dVarArr4 = f3871z;
        if (dVarArr == null) {
            dVarArr3 = dVarArr4;
        } else {
            dVarArr3 = dVarArr;
        }
        dVarArr4 = dVarArr2 != null ? dVarArr2 : dVarArr4;
        this.f3872k = i6;
        this.f3873l = i7;
        this.f3874m = i8;
        if ("com.google.android.gms".equals(str)) {
            this.f3875n = "com.google.android.gms";
        } else {
            this.f3875n = str;
        }
        if (i6 < 2) {
            Account account2 = null;
            if (iBinder != null) {
                int i10 = AbstractBinderC0136a.f3839l;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface instanceof j) {
                    abstractC1379w5 = (j) queryLocalInterface;
                } else {
                    abstractC1379w5 = new AbstractC1379w5(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 2);
                }
                if (abstractC1379w5 != null) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        I i11 = (I) abstractC1379w5;
                        Parcel O5 = i11.O(i11.Q(), 2);
                        Account account3 = (Account) AbstractC1825b.a(O5, Account.CREATOR);
                        O5.recycle();
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        throw th;
                    }
                }
            }
            this.f3879r = account2;
        } else {
            this.f3876o = iBinder;
            this.f3879r = account;
        }
        this.f3877p = scopeArr2;
        this.f3878q = bundle2;
        this.f3880s = dVarArr3;
        this.f3881t = dVarArr4;
        this.f3882u = z5;
        this.f3883v = i9;
        this.f3884w = z6;
        this.f3885x = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        A1.j.a(this, parcel, i6);
    }
}
