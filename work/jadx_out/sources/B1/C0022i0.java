package B1;

import android.location.Location;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.ads.C0898l7;
import java.util.ArrayList;

/* renamed from: B1.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0022i0 implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f416a;

    public /* synthetic */ C0022i0(int i6) {
        this.f416a = i6;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f416a) {
            case 0:
                int U5 = e5.b.U(parcel);
                String str = null;
                String str2 = null;
                while (parcel.dataPosition() < U5) {
                    int readInt = parcel.readInt();
                    char c6 = (char) readInt;
                    if (c6 != 1) {
                        if (c6 != 2) {
                            e5.b.Q(parcel, readInt);
                        } else {
                            str2 = e5.b.k(parcel, readInt);
                        }
                    } else {
                        str = e5.b.k(parcel, readInt);
                    }
                }
                e5.b.s(parcel, U5);
                return new N(str, str2);
            case 1:
                int U6 = e5.b.U(parcel);
                int i6 = 0;
                while (parcel.dataPosition() < U6) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 2) {
                        e5.b.Q(parcel, readInt2);
                    } else {
                        i6 = e5.b.I(parcel, readInt2);
                    }
                }
                e5.b.s(parcel, U6);
                return new C0049w0(i6);
            case 2:
                int U7 = e5.b.U(parcel);
                String str3 = null;
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < U7) {
                    int readInt3 = parcel.readInt();
                    char c7 = (char) readInt3;
                    if (c7 != 1) {
                        if (c7 != 2) {
                            if (c7 != 3) {
                                e5.b.Q(parcel, readInt3);
                            } else {
                                str3 = e5.b.k(parcel, readInt3);
                            }
                        } else {
                            i8 = e5.b.I(parcel, readInt3);
                        }
                    } else {
                        i7 = e5.b.I(parcel, readInt3);
                    }
                }
                e5.b.s(parcel, U7);
                return new H0(str3, i7, i8);
            case 3:
                int U8 = e5.b.U(parcel);
                String str4 = null;
                String str5 = null;
                A0 a02 = null;
                IBinder iBinder = null;
                int i9 = 0;
                while (parcel.dataPosition() < U8) {
                    int readInt4 = parcel.readInt();
                    char c8 = (char) readInt4;
                    if (c8 != 1) {
                        if (c8 != 2) {
                            if (c8 != 3) {
                                if (c8 != 4) {
                                    if (c8 != 5) {
                                        e5.b.Q(parcel, readInt4);
                                    } else {
                                        iBinder = e5.b.H(parcel, readInt4);
                                    }
                                } else {
                                    a02 = (A0) e5.b.j(parcel, readInt4, A0.CREATOR);
                                }
                            } else {
                                str5 = e5.b.k(parcel, readInt4);
                            }
                        } else {
                            str4 = e5.b.k(parcel, readInt4);
                        }
                    } else {
                        i9 = e5.b.I(parcel, readInt4);
                    }
                }
                e5.b.s(parcel, U8);
                return new A0(i9, str4, str5, a02, iBinder);
            case 4:
                int U9 = e5.b.U(parcel);
                int i10 = 0;
                int i11 = 0;
                while (parcel.dataPosition() < U9) {
                    int readInt5 = parcel.readInt();
                    char c9 = (char) readInt5;
                    if (c9 != 1) {
                        if (c9 != 2) {
                            e5.b.Q(parcel, readInt5);
                        } else {
                            i11 = e5.b.I(parcel, readInt5);
                        }
                    } else {
                        i10 = e5.b.I(parcel, readInt5);
                    }
                }
                e5.b.s(parcel, U9);
                return new Q0(i10, i11);
            case 5:
                int U10 = e5.b.U(parcel);
                String str6 = null;
                while (parcel.dataPosition() < U10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 15) {
                        e5.b.Q(parcel, readInt6);
                    } else {
                        str6 = e5.b.k(parcel, readInt6);
                    }
                }
                e5.b.s(parcel, U10);
                return new R0(str6);
            case 6:
                int U11 = e5.b.U(parcel);
                boolean z5 = false;
                boolean z6 = false;
                boolean z7 = false;
                while (parcel.dataPosition() < U11) {
                    int readInt7 = parcel.readInt();
                    char c10 = (char) readInt7;
                    if (c10 != 2) {
                        if (c10 != 3) {
                            if (c10 != 4) {
                                e5.b.Q(parcel, readInt7);
                            } else {
                                z7 = e5.b.G(parcel, readInt7);
                            }
                        } else {
                            z6 = e5.b.G(parcel, readInt7);
                        }
                    } else {
                        z5 = e5.b.G(parcel, readInt7);
                    }
                }
                e5.b.s(parcel, U11);
                return new S0(z5, z6, z7);
            case 7:
                int U12 = e5.b.U(parcel);
                long j6 = 0;
                long j7 = 0;
                Bundle bundle = null;
                ArrayList arrayList = null;
                String str7 = null;
                R0 r02 = null;
                Location location = null;
                String str8 = null;
                Bundle bundle2 = null;
                Bundle bundle3 = null;
                ArrayList arrayList2 = null;
                String str9 = null;
                String str10 = null;
                N n2 = null;
                String str11 = null;
                ArrayList arrayList3 = null;
                String str12 = null;
                int i12 = 0;
                int i13 = 0;
                boolean z8 = false;
                int i14 = 0;
                boolean z9 = false;
                boolean z10 = false;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                while (parcel.dataPosition() < U12) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 1:
                            i12 = e5.b.I(parcel, readInt8);
                            break;
                        case 2:
                            j6 = e5.b.J(parcel, readInt8);
                            break;
                        case 3:
                            bundle = e5.b.g(parcel, readInt8);
                            break;
                        case 4:
                            i13 = e5.b.I(parcel, readInt8);
                            break;
                        case 5:
                            arrayList = e5.b.m(parcel, readInt8);
                            break;
                        case 6:
                            z8 = e5.b.G(parcel, readInt8);
                            break;
                        case 7:
                            i14 = e5.b.I(parcel, readInt8);
                            break;
                        case '\b':
                            z9 = e5.b.G(parcel, readInt8);
                            break;
                        case '\t':
                            str7 = e5.b.k(parcel, readInt8);
                            break;
                        case '\n':
                            r02 = (R0) e5.b.j(parcel, readInt8, R0.CREATOR);
                            break;
                        case 11:
                            location = (Location) e5.b.j(parcel, readInt8, Location.CREATOR);
                            break;
                        case '\f':
                            str8 = e5.b.k(parcel, readInt8);
                            break;
                        case '\r':
                            bundle2 = e5.b.g(parcel, readInt8);
                            break;
                        case 14:
                            bundle3 = e5.b.g(parcel, readInt8);
                            break;
                        case 15:
                            arrayList2 = e5.b.m(parcel, readInt8);
                            break;
                        case 16:
                            str9 = e5.b.k(parcel, readInt8);
                            break;
                        case 17:
                            str10 = e5.b.k(parcel, readInt8);
                            break;
                        case 18:
                            z10 = e5.b.G(parcel, readInt8);
                            break;
                        case 19:
                            n2 = (N) e5.b.j(parcel, readInt8, N.CREATOR);
                            break;
                        case 20:
                            i15 = e5.b.I(parcel, readInt8);
                            break;
                        case C0898l7.zzm /* 21 */:
                            str11 = e5.b.k(parcel, readInt8);
                            break;
                        case 22:
                            arrayList3 = e5.b.m(parcel, readInt8);
                            break;
                        case 23:
                            i16 = e5.b.I(parcel, readInt8);
                            break;
                        case 24:
                            str12 = e5.b.k(parcel, readInt8);
                            break;
                        case 25:
                            i17 = e5.b.I(parcel, readInt8);
                            break;
                        case 26:
                            j7 = e5.b.J(parcel, readInt8);
                            break;
                        default:
                            e5.b.Q(parcel, readInt8);
                            break;
                    }
                }
                e5.b.s(parcel, U12);
                return new V0(i12, j6, bundle, i13, arrayList, z8, i14, z9, str7, r02, location, str8, bundle2, bundle3, arrayList2, str9, str10, z10, n2, i15, str11, arrayList3, i16, str12, i17, j7);
            case 8:
                int U13 = e5.b.U(parcel);
                String str13 = null;
                Y0[] y0Arr = null;
                int i18 = 0;
                int i19 = 0;
                boolean z11 = false;
                int i20 = 0;
                int i21 = 0;
                boolean z12 = false;
                boolean z13 = false;
                boolean z14 = false;
                boolean z15 = false;
                boolean z16 = false;
                boolean z17 = false;
                boolean z18 = false;
                boolean z19 = false;
                while (parcel.dataPosition() < U13) {
                    int readInt9 = parcel.readInt();
                    switch ((char) readInt9) {
                        case 2:
                            str13 = e5.b.k(parcel, readInt9);
                            break;
                        case 3:
                            i18 = e5.b.I(parcel, readInt9);
                            break;
                        case 4:
                            i19 = e5.b.I(parcel, readInt9);
                            break;
                        case 5:
                            z11 = e5.b.G(parcel, readInt9);
                            break;
                        case 6:
                            i20 = e5.b.I(parcel, readInt9);
                            break;
                        case 7:
                            i21 = e5.b.I(parcel, readInt9);
                            break;
                        case '\b':
                            y0Arr = (Y0[]) e5.b.n(parcel, readInt9, Y0.CREATOR);
                            break;
                        case '\t':
                            z12 = e5.b.G(parcel, readInt9);
                            break;
                        case '\n':
                            z13 = e5.b.G(parcel, readInt9);
                            break;
                        case 11:
                            z14 = e5.b.G(parcel, readInt9);
                            break;
                        case '\f':
                            z15 = e5.b.G(parcel, readInt9);
                            break;
                        case '\r':
                            z16 = e5.b.G(parcel, readInt9);
                            break;
                        case 14:
                            z17 = e5.b.G(parcel, readInt9);
                            break;
                        case 15:
                            z18 = e5.b.G(parcel, readInt9);
                            break;
                        case 16:
                            z19 = e5.b.G(parcel, readInt9);
                            break;
                        default:
                            e5.b.Q(parcel, readInt9);
                            break;
                    }
                }
                e5.b.s(parcel, U13);
                return new Y0(str13, i18, i19, z11, i20, i21, y0Arr, z12, z13, z14, z15, z16, z17, z18, z19);
            case 9:
                int U14 = e5.b.U(parcel);
                long j8 = 0;
                String str14 = null;
                int i22 = 0;
                int i23 = 0;
                while (parcel.dataPosition() < U14) {
                    int readInt10 = parcel.readInt();
                    char c11 = (char) readInt10;
                    if (c11 != 1) {
                        if (c11 != 2) {
                            if (c11 != 3) {
                                if (c11 != 4) {
                                    e5.b.Q(parcel, readInt10);
                                } else {
                                    j8 = e5.b.J(parcel, readInt10);
                                }
                            } else {
                                str14 = e5.b.k(parcel, readInt10);
                            }
                        } else {
                            i23 = e5.b.I(parcel, readInt10);
                        }
                    } else {
                        i22 = e5.b.I(parcel, readInt10);
                    }
                }
                e5.b.s(parcel, U14);
                return new Z0(i22, i23, j8, str14);
            case 10:
                int U15 = e5.b.U(parcel);
                String str15 = null;
                A0 a03 = null;
                Bundle bundle4 = null;
                String str16 = null;
                String str17 = null;
                String str18 = null;
                String str19 = null;
                long j9 = 0;
                while (parcel.dataPosition() < U15) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 1:
                            str15 = e5.b.k(parcel, readInt11);
                            break;
                        case 2:
                            j9 = e5.b.J(parcel, readInt11);
                            break;
                        case 3:
                            a03 = (A0) e5.b.j(parcel, readInt11, A0.CREATOR);
                            break;
                        case 4:
                            bundle4 = e5.b.g(parcel, readInt11);
                            break;
                        case 5:
                            str16 = e5.b.k(parcel, readInt11);
                            break;
                        case 6:
                            str17 = e5.b.k(parcel, readInt11);
                            break;
                        case 7:
                            str18 = e5.b.k(parcel, readInt11);
                            break;
                        case '\b':
                            str19 = e5.b.k(parcel, readInt11);
                            break;
                        default:
                            e5.b.Q(parcel, readInt11);
                            break;
                    }
                }
                e5.b.s(parcel, U15);
                return new a1(str15, j9, a03, bundle4, str16, str17, str18, str19);
            default:
                int U16 = e5.b.U(parcel);
                int i24 = 0;
                while (parcel.dataPosition() < U16) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 2) {
                        e5.b.Q(parcel, readInt12);
                    } else {
                        i24 = e5.b.I(parcel, readInt12);
                    }
                }
                e5.b.s(parcel, U16);
                return new b1(i24);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        switch (this.f416a) {
            case 0:
                return new N[i6];
            case 1:
                return new C0049w0[i6];
            case 2:
                return new H0[i6];
            case 3:
                return new A0[i6];
            case 4:
                return new Q0[i6];
            case 5:
                return new R0[i6];
            case 6:
                return new S0[i6];
            case 7:
                return new V0[i6];
            case 8:
                return new Y0[i6];
            case 9:
                return new Z0[i6];
            case 10:
                return new a1[i6];
            default:
                return new b1[i6];
        }
    }
}
