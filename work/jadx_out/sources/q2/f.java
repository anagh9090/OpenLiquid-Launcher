package q2;

import W1.s;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import java.util.Locale;
import r0.C2088w;
import r0.k0;
import r0.l0;
import v2.C2170b;
import w3.Z;
import x1.C2231a;

/* loaded from: classes.dex */
public final class f implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23485a;

    /* JADX WARN: Type inference failed for: r0v2, types: [r0.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [r0.k0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [r0.l0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [v2.b, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean z5;
        boolean z6;
        switch (this.f23485a) {
            case 0:
                int U5 = e5.b.U(parcel);
                int i6 = 0;
                T1.b bVar = null;
                s sVar = null;
                while (parcel.dataPosition() < U5) {
                    int readInt = parcel.readInt();
                    char c6 = (char) readInt;
                    if (c6 != 1) {
                        if (c6 != 2) {
                            if (c6 != 3) {
                                e5.b.Q(parcel, readInt);
                            } else {
                                sVar = (s) e5.b.j(parcel, readInt, s.CREATOR);
                            }
                        } else {
                            bVar = (T1.b) e5.b.j(parcel, readInt, T1.b.CREATOR);
                        }
                    } else {
                        i6 = e5.b.I(parcel, readInt);
                    }
                }
                e5.b.s(parcel, U5);
                return new e(i6, bVar, sVar);
            case 1:
                ?? obj = new Object();
                obj.f23863k = parcel.readInt();
                obj.f23864l = parcel.readInt();
                boolean z7 = true;
                if (parcel.readInt() != 1) {
                    z7 = false;
                }
                obj.f23865m = z7;
                return obj;
            case 2:
                ?? obj2 = new Object();
                obj2.f23770k = parcel.readInt();
                obj2.f23771l = parcel.readInt();
                boolean z8 = true;
                if (parcel.readInt() != 1) {
                    z8 = false;
                }
                obj2.f23773n = z8;
                int readInt2 = parcel.readInt();
                if (readInt2 > 0) {
                    int[] iArr = new int[readInt2];
                    obj2.f23772m = iArr;
                    parcel.readIntArray(iArr);
                }
                return obj2;
            case 3:
                ?? obj3 = new Object();
                obj3.f23774k = parcel.readInt();
                obj3.f23775l = parcel.readInt();
                int readInt3 = parcel.readInt();
                obj3.f23776m = readInt3;
                if (readInt3 > 0) {
                    int[] iArr2 = new int[readInt3];
                    obj3.f23777n = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int readInt4 = parcel.readInt();
                obj3.f23778o = readInt4;
                if (readInt4 > 0) {
                    int[] iArr3 = new int[readInt4];
                    obj3.f23779p = iArr3;
                    parcel.readIntArray(iArr3);
                }
                boolean z9 = false;
                if (parcel.readInt() == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                obj3.f23781r = z5;
                if (parcel.readInt() == 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                obj3.f23782s = z6;
                if (parcel.readInt() == 1) {
                    z9 = true;
                }
                obj3.f23783t = z9;
                obj3.f23780q = parcel.readArrayList(k0.class.getClassLoader());
                return obj3;
            case 4:
                ?? obj4 = new Object();
                obj4.f24367n = 255;
                obj4.f24368o = -2;
                obj4.f24369p = -2;
                obj4.f24375v = Boolean.TRUE;
                obj4.f24364k = parcel.readInt();
                obj4.f24365l = (Integer) parcel.readSerializable();
                obj4.f24366m = (Integer) parcel.readSerializable();
                obj4.f24367n = parcel.readInt();
                obj4.f24368o = parcel.readInt();
                obj4.f24369p = parcel.readInt();
                obj4.f24371r = parcel.readString();
                obj4.f24372s = parcel.readInt();
                obj4.f24374u = (Integer) parcel.readSerializable();
                obj4.f24376w = (Integer) parcel.readSerializable();
                obj4.f24377x = (Integer) parcel.readSerializable();
                obj4.f24378y = (Integer) parcel.readSerializable();
                obj4.f24379z = (Integer) parcel.readSerializable();
                obj4.f24362A = (Integer) parcel.readSerializable();
                obj4.f24363B = (Integer) parcel.readSerializable();
                obj4.f24375v = (Boolean) parcel.readSerializable();
                obj4.f24370q = (Locale) parcel.readSerializable();
                return obj4;
            case 5:
                SparseArray sparseArray = new SparseArray();
                ClassLoader classLoader = Z.class.getClassLoader();
                int readInt5 = parcel.readInt();
                for (int i7 = 0; i7 < readInt5; i7++) {
                    try {
                        sparseArray.put(parcel.readInt(), parcel.readParcelable(classLoader));
                    } catch (Throwable unused) {
                    }
                }
                return sparseArray;
            case 6:
                int U6 = e5.b.U(parcel);
                IBinder iBinder = null;
                boolean z10 = false;
                while (parcel.dataPosition() < U6) {
                    int readInt6 = parcel.readInt();
                    char c7 = (char) readInt6;
                    if (c7 != 1) {
                        if (c7 != 2) {
                            e5.b.Q(parcel, readInt6);
                        } else {
                            iBinder = e5.b.H(parcel, readInt6);
                        }
                    } else {
                        z10 = e5.b.G(parcel, readInt6);
                    }
                }
                e5.b.s(parcel, U6);
                return new C2231a(z10, iBinder);
            default:
                int U7 = e5.b.U(parcel);
                IBinder iBinder2 = null;
                IBinder iBinder3 = null;
                boolean z11 = false;
                while (parcel.dataPosition() < U7) {
                    int readInt7 = parcel.readInt();
                    char c8 = (char) readInt7;
                    if (c8 != 1) {
                        if (c8 != 2) {
                            if (c8 != 3) {
                                e5.b.Q(parcel, readInt7);
                            } else {
                                iBinder3 = e5.b.H(parcel, readInt7);
                            }
                        } else {
                            iBinder2 = e5.b.H(parcel, readInt7);
                        }
                    } else {
                        z11 = e5.b.G(parcel, readInt7);
                    }
                }
                e5.b.s(parcel, U7);
                return new x1.d(z11, iBinder2, iBinder3);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i6) {
        switch (this.f23485a) {
            case 0:
                return new e[i6];
            case 1:
                return new C2088w[i6];
            case 2:
                return new k0[i6];
            case 3:
                return new l0[i6];
            case 4:
                return new C2170b[i6];
            case 5:
                return new Z[i6];
            case 6:
                return new C2231a[i6];
            default:
                return new x1.d[i6];
        }
    }
}
