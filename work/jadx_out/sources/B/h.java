package B;

import G0.m;
import I2.C0058b;
import I2.v;
import T2.B;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import m.A0;
import m.L0;
import r0.X;
import y2.C2252a;
import z2.C2268b;

/* loaded from: classes.dex */
public final class h implements Parcelable.ClassLoaderCreator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f191a;

    public /* synthetic */ h(int i6) {
        this.f191a = i6;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View$BaseSavedState, G0.m, java.lang.Object] */
    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f191a) {
            case 0:
                return new i(parcel, classLoader);
            case 1:
                return new E0.h(parcel, classLoader);
            case 2:
                if (Build.VERSION.SDK_INT >= 24) {
                    return new m(parcel, classLoader);
                }
                ?? baseSavedState = new View.BaseSavedState(parcel);
                baseSavedState.f1272k = parcel.readInt();
                baseSavedState.f1273l = parcel.readInt();
                baseSavedState.f1274m = parcel.readParcelable(null);
                return baseSavedState;
            case 3:
                return new C0058b(parcel, classLoader);
            case 4:
                return new v(parcel, classLoader);
            case 5:
                return new K2.c(parcel, classLoader);
            case 6:
                return new R2.a(parcel, classLoader);
            case 7:
                return new B(parcel, classLoader);
            case 8:
                if (parcel.readParcelable(classLoader) == null) {
                    return U.b.f3532l;
                }
                throw new IllegalStateException("superState must be null");
            case 9:
                return new androidx.drawerlayout.widget.f(parcel, classLoader);
            case 10:
                return new A0(parcel, classLoader);
            case 11:
                return new L0(parcel, classLoader);
            case 12:
                return new X(parcel, classLoader);
            case 13:
                return new C2252a(parcel, classLoader);
            default:
                return new C2268b(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i6) {
        switch (this.f191a) {
            case 0:
                return new i[i6];
            case 1:
                return new E0.h[i6];
            case 2:
                return new m[i6];
            case 3:
                return new C0058b[i6];
            case 4:
                return new v[i6];
            case 5:
                return new K2.c[i6];
            case 6:
                return new R2.a[i6];
            case 7:
                return new B[i6];
            case 8:
                return new U.b[i6];
            case 9:
                return new androidx.drawerlayout.widget.f[i6];
            case 10:
                return new A0[i6];
            case 11:
                return new L0[i6];
            case 12:
                return new X[i6];
            case 13:
                return new C2252a[i6];
            default:
                return new C2268b[i6];
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View$BaseSavedState, G0.m, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f191a) {
            case 0:
                return new i(parcel, null);
            case 1:
                return new E0.h(parcel, null);
            case 2:
                if (Build.VERSION.SDK_INT >= 24) {
                    return new m(parcel, null);
                }
                ?? baseSavedState = new View.BaseSavedState(parcel);
                baseSavedState.f1272k = parcel.readInt();
                baseSavedState.f1273l = parcel.readInt();
                baseSavedState.f1274m = parcel.readParcelable(null);
                return baseSavedState;
            case 3:
                return new C0058b(parcel, null);
            case 4:
                return new v(parcel, null);
            case 5:
                return new K2.c(parcel, null);
            case 6:
                return new R2.a(parcel, null);
            case 7:
                return new B(parcel, null);
            case 8:
                if (parcel.readParcelable(null) == null) {
                    return U.b.f3532l;
                }
                throw new IllegalStateException("superState must be null");
            case 9:
                return new androidx.drawerlayout.widget.f(parcel, null);
            case 10:
                return new A0(parcel, null);
            case 11:
                return new L0(parcel, null);
            case 12:
                return new X(parcel, null);
            case 13:
                return new C2252a(parcel, null);
            default:
                return new C2268b(parcel, null);
        }
    }
}
