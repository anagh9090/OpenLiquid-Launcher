package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class C0 implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7432a;

    public /* synthetic */ C0(int i6) {
        this.f7432a = i6;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f7432a) {
            case 0:
                return new D0(parcel);
            case 1:
                return new E0(parcel);
            case 2:
                return new F0(parcel);
            case 3:
                return new G0(parcel);
            case 4:
                return new H0(parcel);
            case 5:
                return new I0(parcel);
            case 6:
                return new J0(parcel);
            case 7:
                return new K0(parcel);
            case 8:
                return new L0(parcel);
            case 9:
                return new M0(parcel);
            case 10:
                return new Q0(parcel);
            case 11:
                return new R0(parcel);
            case 12:
                return new S0(parcel);
            case 13:
                String readString = parcel.readString();
                readString.getClass();
                String readString2 = parcel.readString();
                String[] createStringArray = parcel.createStringArray();
                createStringArray.getClass();
                return new T0(readString, readString2, AbstractC1191ru.n(createStringArray));
            case 14:
                return new U0(parcel);
            case 15:
                return new V0(parcel);
            case 16:
                ArrayList arrayList = new ArrayList();
                parcel.readList(arrayList, W0.class.getClassLoader());
                return new X0(arrayList);
            case 17:
                return new W0(parcel.readInt(), parcel.readLong(), parcel.readLong());
            case 18:
                return new Y0(parcel);
            case 19:
                return new F0(parcel);
            case 20:
                int U5 = e5.b.U(parcel);
                long j6 = 0;
                ParcelFileDescriptor parcelFileDescriptor = null;
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                while (parcel.dataPosition() < U5) {
                    int readInt = parcel.readInt();
                    char c6 = (char) readInt;
                    if (c6 != 2) {
                        if (c6 != 3) {
                            if (c6 != 4) {
                                if (c6 != 5) {
                                    if (c6 != 6) {
                                        e5.b.Q(parcel, readInt);
                                    } else {
                                        z7 = e5.b.G(parcel, readInt);
                                    }
                                } else {
                                    j6 = e5.b.J(parcel, readInt);
                                }
                            } else {
                                z6 = e5.b.G(parcel, readInt);
                            }
                        } else {
                            z5 = e5.b.G(parcel, readInt);
                        }
                    } else {
                        parcelFileDescriptor = (ParcelFileDescriptor) e5.b.j(parcel, readInt, ParcelFileDescriptor.CREATOR);
                    }
                }
                e5.b.s(parcel, U5);
                return new C0723h6(parcelFileDescriptor, z5, z6, j6, z7);
            case C0898l7.zzm /* 21 */:
                int U6 = e5.b.U(parcel);
                String str = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                Bundle bundle = null;
                String str5 = null;
                long j7 = 0;
                long j8 = 0;
                boolean z8 = false;
                int i6 = 0;
                while (parcel.dataPosition() < U6) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            str = e5.b.k(parcel, readInt2);
                            break;
                        case 3:
                            j7 = e5.b.J(parcel, readInt2);
                            break;
                        case 4:
                            str2 = e5.b.k(parcel, readInt2);
                            break;
                        case 5:
                            str3 = e5.b.k(parcel, readInt2);
                            break;
                        case 6:
                            str4 = e5.b.k(parcel, readInt2);
                            break;
                        case 7:
                            bundle = e5.b.g(parcel, readInt2);
                            break;
                        case '\b':
                            z8 = e5.b.G(parcel, readInt2);
                            break;
                        case '\t':
                            j8 = e5.b.J(parcel, readInt2);
                            break;
                        case '\n':
                            str5 = e5.b.k(parcel, readInt2);
                            break;
                        case 11:
                            i6 = e5.b.I(parcel, readInt2);
                            break;
                        default:
                            e5.b.Q(parcel, readInt2);
                            break;
                    }
                }
                e5.b.s(parcel, U6);
                return new C0809j6(str, j7, str2, str3, str4, bundle, z8, j8, str5, i6);
            case 22:
                int U7 = e5.b.U(parcel);
                B1.S0 s02 = null;
                int i7 = 0;
                boolean z9 = false;
                int i8 = 0;
                boolean z10 = false;
                int i9 = 0;
                boolean z11 = false;
                int i10 = 0;
                int i11 = 0;
                boolean z12 = false;
                int i12 = 0;
                while (parcel.dataPosition() < U7) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 1:
                            i7 = e5.b.I(parcel, readInt3);
                            break;
                        case 2:
                            z9 = e5.b.G(parcel, readInt3);
                            break;
                        case 3:
                            i8 = e5.b.I(parcel, readInt3);
                            break;
                        case 4:
                            z10 = e5.b.G(parcel, readInt3);
                            break;
                        case 5:
                            i9 = e5.b.I(parcel, readInt3);
                            break;
                        case 6:
                            s02 = (B1.S0) e5.b.j(parcel, readInt3, B1.S0.CREATOR);
                            break;
                        case 7:
                            z11 = e5.b.G(parcel, readInt3);
                            break;
                        case '\b':
                            i10 = e5.b.I(parcel, readInt3);
                            break;
                        case '\t':
                            i11 = e5.b.I(parcel, readInt3);
                            break;
                        case '\n':
                            z12 = e5.b.G(parcel, readInt3);
                            break;
                        case 11:
                            i12 = e5.b.I(parcel, readInt3);
                            break;
                        default:
                            e5.b.Q(parcel, readInt3);
                            break;
                    }
                }
                e5.b.s(parcel, U7);
                return new C1119q8(i7, z9, i8, z10, i9, s02, z11, i10, i11, z12, i12);
            case 23:
                return new C1471y9(parcel);
            case 24:
                int U8 = e5.b.U(parcel);
                String str6 = null;
                String[] strArr = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < U8) {
                    int readInt4 = parcel.readInt();
                    char c7 = (char) readInt4;
                    if (c7 != 1) {
                        if (c7 != 2) {
                            if (c7 != 3) {
                                e5.b.Q(parcel, readInt4);
                            } else {
                                strArr2 = e5.b.l(parcel, readInt4);
                            }
                        } else {
                            strArr = e5.b.l(parcel, readInt4);
                        }
                    } else {
                        str6 = e5.b.k(parcel, readInt4);
                    }
                }
                e5.b.s(parcel, U8);
                return new C1515z9(str6, strArr, strArr2);
            case 25:
                int U9 = e5.b.U(parcel);
                long j9 = 0;
                String str7 = null;
                byte[] bArr = null;
                String[] strArr3 = null;
                String[] strArr4 = null;
                boolean z13 = false;
                int i13 = 0;
                boolean z14 = false;
                while (parcel.dataPosition() < U9) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            z13 = e5.b.G(parcel, readInt5);
                            break;
                        case 2:
                            str7 = e5.b.k(parcel, readInt5);
                            break;
                        case 3:
                            i13 = e5.b.I(parcel, readInt5);
                            break;
                        case 4:
                            bArr = e5.b.h(parcel, readInt5);
                            break;
                        case 5:
                            strArr3 = e5.b.l(parcel, readInt5);
                            break;
                        case 6:
                            strArr4 = e5.b.l(parcel, readInt5);
                            break;
                        case 7:
                            z14 = e5.b.G(parcel, readInt5);
                            break;
                        case '\b':
                            j9 = e5.b.J(parcel, readInt5);
                            break;
                        default:
                            e5.b.Q(parcel, readInt5);
                            break;
                    }
                }
                e5.b.s(parcel, U9);
                return new A9(z13, str7, i13, bArr, strArr3, strArr4, z14, j9);
            case 26:
                int U10 = e5.b.U(parcel);
                String str8 = null;
                String str9 = null;
                boolean z15 = false;
                int i14 = 0;
                while (parcel.dataPosition() < U10) {
                    int readInt6 = parcel.readInt();
                    char c8 = (char) readInt6;
                    if (c8 != 1) {
                        if (c8 != 2) {
                            if (c8 != 3) {
                                if (c8 != 4) {
                                    e5.b.Q(parcel, readInt6);
                                } else {
                                    str9 = e5.b.k(parcel, readInt6);
                                }
                            } else {
                                i14 = e5.b.I(parcel, readInt6);
                            }
                        } else {
                            z15 = e5.b.G(parcel, readInt6);
                        }
                    } else {
                        str8 = e5.b.k(parcel, readInt6);
                    }
                }
                e5.b.s(parcel, U10);
                return new F9(str8, i14, str9, z15);
            case 27:
                int U11 = e5.b.U(parcel);
                String str10 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < U11) {
                    int readInt7 = parcel.readInt();
                    char c9 = (char) readInt7;
                    if (c9 != 1) {
                        if (c9 != 2) {
                            e5.b.Q(parcel, readInt7);
                        } else {
                            bundle2 = e5.b.g(parcel, readInt7);
                        }
                    } else {
                        str10 = e5.b.k(parcel, readInt7);
                    }
                }
                e5.b.s(parcel, U11);
                return new K9(str10, bundle2);
            case 28:
                int U12 = e5.b.U(parcel);
                int i15 = 0;
                String str11 = null;
                int i16 = 0;
                int i17 = 0;
                while (parcel.dataPosition() < U12) {
                    int readInt8 = parcel.readInt();
                    char c10 = (char) readInt8;
                    if (c10 != 1) {
                        if (c10 != 2) {
                            if (c10 != 3) {
                                if (c10 != 1000) {
                                    e5.b.Q(parcel, readInt8);
                                } else {
                                    i15 = e5.b.I(parcel, readInt8);
                                }
                            } else {
                                i17 = e5.b.I(parcel, readInt8);
                            }
                        } else {
                            str11 = e5.b.k(parcel, readInt8);
                        }
                    } else {
                        i16 = e5.b.I(parcel, readInt8);
                    }
                }
                e5.b.s(parcel, U12);
                return new L9(i15, i16, i17, str11);
            default:
                int U13 = e5.b.U(parcel);
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                while (parcel.dataPosition() < U13) {
                    int readInt9 = parcel.readInt();
                    char c11 = (char) readInt9;
                    if (c11 != 1) {
                        if (c11 != 2) {
                            if (c11 != 3) {
                                e5.b.Q(parcel, readInt9);
                            } else {
                                i20 = e5.b.I(parcel, readInt9);
                            }
                        } else {
                            i19 = e5.b.I(parcel, readInt9);
                        }
                    } else {
                        i18 = e5.b.I(parcel, readInt9);
                    }
                }
                e5.b.s(parcel, U13);
                return new C0909lb(i18, i19, i20);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        switch (this.f7432a) {
            case 0:
                return new D0[i6];
            case 1:
                return new E0[i6];
            case 2:
                return new F0[i6];
            case 3:
                return new G0[i6];
            case 4:
                return new H0[i6];
            case 5:
                return new I0[i6];
            case 6:
                return new J0[i6];
            case 7:
                return new K0[i6];
            case 8:
                return new L0[i6];
            case 9:
                return new M0[i6];
            case 10:
                return new Q0[i6];
            case 11:
                return new R0[i6];
            case 12:
                return new S0[i6];
            case 13:
                return new T0[i6];
            case 14:
                return new U0[i6];
            case 15:
                return new V0[i6];
            case 16:
                return new X0[i6];
            case 17:
                return new W0[i6];
            case 18:
                return new Y0[i6];
            case 19:
                return new Z0[i6];
            case 20:
                return new C0723h6[i6];
            case C0898l7.zzm /* 21 */:
                return new C0809j6[i6];
            case 22:
                return new C1119q8[i6];
            case 23:
                return new C1471y9[i6];
            case 24:
                return new C1515z9[i6];
            case 25:
                return new A9[i6];
            case 26:
                return new F9[i6];
            case 27:
                return new K9[i6];
            case 28:
                return new L9[i6];
            default:
                return new C0909lb[i6];
        }
    }
}
