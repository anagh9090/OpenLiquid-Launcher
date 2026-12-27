package com.google.android.gms.internal.ads;

import B1.C0049w0;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.ads.Qb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0351Qb implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9837a;

    public /* synthetic */ C0351Qb(int i6) {
        this.f9837a = i6;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f9837a) {
            case 0:
                int U5 = e5.b.U(parcel);
                IBinder iBinder = null;
                IBinder iBinder2 = null;
                while (parcel.dataPosition() < U5) {
                    int readInt = parcel.readInt();
                    char c6 = (char) readInt;
                    if (c6 != 1) {
                        if (c6 != 2) {
                            e5.b.Q(parcel, readInt);
                        } else {
                            iBinder2 = e5.b.H(parcel, readInt);
                        }
                    } else {
                        iBinder = e5.b.H(parcel, readInt);
                    }
                }
                e5.b.s(parcel, U5);
                return new C0345Pb(iBinder, iBinder2);
            case 1:
                int U6 = e5.b.U(parcel);
                long j6 = 0;
                long j7 = 0;
                int i6 = 0;
                Bundle bundle = null;
                B1.V0 v02 = null;
                B1.Y0 y02 = null;
                String str = null;
                ApplicationInfo applicationInfo = null;
                PackageInfo packageInfo = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                E1.a aVar = null;
                Bundle bundle2 = null;
                int i7 = 0;
                ArrayList arrayList = null;
                Bundle bundle3 = null;
                boolean z5 = false;
                int i8 = 0;
                int i9 = 0;
                float f6 = 0.0f;
                String str5 = null;
                String str6 = null;
                ArrayList arrayList2 = null;
                String str7 = null;
                C1119q8 c1119q8 = null;
                ArrayList arrayList3 = null;
                String str8 = null;
                float f7 = 0.0f;
                boolean z6 = false;
                int i10 = 0;
                int i11 = 0;
                boolean z7 = false;
                String str9 = null;
                String str10 = null;
                boolean z8 = false;
                int i12 = 0;
                Bundle bundle4 = null;
                String str11 = null;
                C0049w0 c0049w0 = null;
                boolean z9 = false;
                Bundle bundle5 = null;
                String str12 = null;
                String str13 = null;
                String str14 = null;
                boolean z10 = false;
                ArrayList arrayList4 = null;
                String str15 = null;
                ArrayList arrayList5 = null;
                int i13 = 0;
                boolean z11 = false;
                boolean z12 = false;
                boolean z13 = false;
                ArrayList arrayList6 = null;
                String str16 = null;
                L9 l9 = null;
                String str17 = null;
                Bundle bundle6 = null;
                while (parcel.dataPosition() < U6) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 1:
                            i6 = e5.b.I(parcel, readInt2);
                            break;
                        case 2:
                            bundle = e5.b.g(parcel, readInt2);
                            break;
                        case 3:
                            v02 = (B1.V0) e5.b.j(parcel, readInt2, B1.V0.CREATOR);
                            break;
                        case 4:
                            y02 = (B1.Y0) e5.b.j(parcel, readInt2, B1.Y0.CREATOR);
                            break;
                        case 5:
                            str = e5.b.k(parcel, readInt2);
                            break;
                        case 6:
                            applicationInfo = (ApplicationInfo) e5.b.j(parcel, readInt2, ApplicationInfo.CREATOR);
                            break;
                        case 7:
                            packageInfo = (PackageInfo) e5.b.j(parcel, readInt2, PackageInfo.CREATOR);
                            break;
                        case '\b':
                            str2 = e5.b.k(parcel, readInt2);
                            break;
                        case '\t':
                            str3 = e5.b.k(parcel, readInt2);
                            break;
                        case '\n':
                            str4 = e5.b.k(parcel, readInt2);
                            break;
                        case 11:
                            aVar = (E1.a) e5.b.j(parcel, readInt2, E1.a.CREATOR);
                            break;
                        case '\f':
                            bundle2 = e5.b.g(parcel, readInt2);
                            break;
                        case '\r':
                            i7 = e5.b.I(parcel, readInt2);
                            break;
                        case 14:
                            arrayList = e5.b.m(parcel, readInt2);
                            break;
                        case 15:
                            bundle3 = e5.b.g(parcel, readInt2);
                            break;
                        case 16:
                            z5 = e5.b.G(parcel, readInt2);
                            break;
                        case 17:
                        case 22:
                        case 23:
                        case 24:
                        case ' ':
                        case '&':
                        case '>':
                        default:
                            e5.b.Q(parcel, readInt2);
                            break;
                        case 18:
                            i8 = e5.b.I(parcel, readInt2);
                            break;
                        case 19:
                            i9 = e5.b.I(parcel, readInt2);
                            break;
                        case 20:
                            e5.b.W(parcel, readInt2, 4);
                            f6 = parcel.readFloat();
                            break;
                        case C0898l7.zzm /* 21 */:
                            str5 = e5.b.k(parcel, readInt2);
                            break;
                        case 25:
                            j6 = e5.b.J(parcel, readInt2);
                            break;
                        case 26:
                            str6 = e5.b.k(parcel, readInt2);
                            break;
                        case 27:
                            arrayList2 = e5.b.m(parcel, readInt2);
                            break;
                        case 28:
                            str7 = e5.b.k(parcel, readInt2);
                            break;
                        case 29:
                            c1119q8 = (C1119q8) e5.b.j(parcel, readInt2, C1119q8.CREATOR);
                            break;
                        case 30:
                            arrayList3 = e5.b.m(parcel, readInt2);
                            break;
                        case 31:
                            j7 = e5.b.J(parcel, readInt2);
                            break;
                        case '!':
                            str8 = e5.b.k(parcel, readInt2);
                            break;
                        case '\"':
                            e5.b.W(parcel, readInt2, 4);
                            f7 = parcel.readFloat();
                            break;
                        case '#':
                            i10 = e5.b.I(parcel, readInt2);
                            break;
                        case '$':
                            i11 = e5.b.I(parcel, readInt2);
                            break;
                        case '%':
                            z7 = e5.b.G(parcel, readInt2);
                            break;
                        case '\'':
                            str9 = e5.b.k(parcel, readInt2);
                            break;
                        case '(':
                            z6 = e5.b.G(parcel, readInt2);
                            break;
                        case ')':
                            str10 = e5.b.k(parcel, readInt2);
                            break;
                        case '*':
                            z8 = e5.b.G(parcel, readInt2);
                            break;
                        case '+':
                            i12 = e5.b.I(parcel, readInt2);
                            break;
                        case ',':
                            bundle4 = e5.b.g(parcel, readInt2);
                            break;
                        case '-':
                            str11 = e5.b.k(parcel, readInt2);
                            break;
                        case '.':
                            c0049w0 = (C0049w0) e5.b.j(parcel, readInt2, C0049w0.CREATOR);
                            break;
                        case '/':
                            z9 = e5.b.G(parcel, readInt2);
                            break;
                        case '0':
                            bundle5 = e5.b.g(parcel, readInt2);
                            break;
                        case '1':
                            str12 = e5.b.k(parcel, readInt2);
                            break;
                        case '2':
                            str13 = e5.b.k(parcel, readInt2);
                            break;
                        case '3':
                            str14 = e5.b.k(parcel, readInt2);
                            break;
                        case '4':
                            z10 = e5.b.G(parcel, readInt2);
                            break;
                        case '5':
                            int K5 = e5.b.K(parcel, readInt2);
                            int dataPosition = parcel.dataPosition();
                            if (K5 == 0) {
                                arrayList4 = null;
                                break;
                            } else {
                                ArrayList arrayList7 = new ArrayList();
                                int readInt3 = parcel.readInt();
                                for (int i14 = 0; i14 < readInt3; i14++) {
                                    arrayList7.add(Integer.valueOf(parcel.readInt()));
                                }
                                parcel.setDataPosition(dataPosition + K5);
                                arrayList4 = arrayList7;
                                break;
                            }
                        case '6':
                            str15 = e5.b.k(parcel, readInt2);
                            break;
                        case '7':
                            arrayList5 = e5.b.m(parcel, readInt2);
                            break;
                        case '8':
                            i13 = e5.b.I(parcel, readInt2);
                            break;
                        case '9':
                            z11 = e5.b.G(parcel, readInt2);
                            break;
                        case ':':
                            z12 = e5.b.G(parcel, readInt2);
                            break;
                        case ';':
                            z13 = e5.b.G(parcel, readInt2);
                            break;
                        case '<':
                            arrayList6 = e5.b.m(parcel, readInt2);
                            break;
                        case '=':
                            str16 = e5.b.k(parcel, readInt2);
                            break;
                        case '?':
                            l9 = (L9) e5.b.j(parcel, readInt2, L9.CREATOR);
                            break;
                        case '@':
                            str17 = e5.b.k(parcel, readInt2);
                            break;
                        case 'A':
                            bundle6 = e5.b.g(parcel, readInt2);
                            break;
                    }
                }
                e5.b.s(parcel, U6);
                return new C0381Vb(i6, bundle, v02, y02, str, applicationInfo, packageInfo, str2, str3, str4, aVar, bundle2, i7, arrayList, bundle3, z5, i8, i9, f6, str5, j6, str6, arrayList2, str7, c1119q8, arrayList3, j7, str8, f7, z6, i10, i11, z7, str9, str10, z8, i12, bundle4, str11, c0049w0, z9, bundle5, str12, str13, str14, z10, arrayList4, str15, arrayList5, i13, z11, z12, z13, arrayList6, str16, l9, str17, bundle6);
            case 2:
                int U7 = e5.b.U(parcel);
                ApplicationInfo applicationInfo2 = null;
                String str18 = null;
                PackageInfo packageInfo2 = null;
                String str19 = null;
                String str20 = null;
                ArrayList arrayList8 = null;
                int i15 = 0;
                boolean z14 = false;
                boolean z15 = false;
                while (parcel.dataPosition() < U7) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 1:
                            applicationInfo2 = (ApplicationInfo) e5.b.j(parcel, readInt4, ApplicationInfo.CREATOR);
                            break;
                        case 2:
                            str18 = e5.b.k(parcel, readInt4);
                            break;
                        case 3:
                            packageInfo2 = (PackageInfo) e5.b.j(parcel, readInt4, PackageInfo.CREATOR);
                            break;
                        case 4:
                            str19 = e5.b.k(parcel, readInt4);
                            break;
                        case 5:
                            i15 = e5.b.I(parcel, readInt4);
                            break;
                        case 6:
                            str20 = e5.b.k(parcel, readInt4);
                            break;
                        case 7:
                            arrayList8 = e5.b.m(parcel, readInt4);
                            break;
                        case '\b':
                            z14 = e5.b.G(parcel, readInt4);
                            break;
                        case '\t':
                            z15 = e5.b.G(parcel, readInt4);
                            break;
                        default:
                            e5.b.Q(parcel, readInt4);
                            break;
                    }
                }
                e5.b.s(parcel, U7);
                return new C0393Xb(applicationInfo2, str18, packageInfo2, str19, i15, str20, arrayList8, z14, z15);
            case 3:
                int U8 = e5.b.U(parcel);
                ArrayList arrayList9 = null;
                boolean z16 = false;
                while (parcel.dataPosition() < U8) {
                    int readInt5 = parcel.readInt();
                    char c7 = (char) readInt5;
                    if (c7 != 2) {
                        if (c7 != 3) {
                            e5.b.Q(parcel, readInt5);
                        } else {
                            arrayList9 = e5.b.m(parcel, readInt5);
                        }
                    } else {
                        z16 = e5.b.G(parcel, readInt5);
                    }
                }
                e5.b.s(parcel, U8);
                return new C0399Yb(z16, arrayList9);
            case 4:
                int U9 = e5.b.U(parcel);
                String str21 = null;
                Bundle bundle7 = null;
                byte[] bArr = null;
                String str22 = null;
                String str23 = null;
                int i16 = 0;
                boolean z17 = false;
                while (parcel.dataPosition() < U9) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 1:
                            str21 = e5.b.k(parcel, readInt6);
                            break;
                        case 2:
                            i16 = e5.b.I(parcel, readInt6);
                            break;
                        case 3:
                            bundle7 = e5.b.g(parcel, readInt6);
                            break;
                        case 4:
                            bArr = e5.b.h(parcel, readInt6);
                            break;
                        case 5:
                            z17 = e5.b.G(parcel, readInt6);
                            break;
                        case 6:
                            str22 = e5.b.k(parcel, readInt6);
                            break;
                        case 7:
                            str23 = e5.b.k(parcel, readInt6);
                            break;
                        default:
                            e5.b.Q(parcel, readInt6);
                            break;
                    }
                }
                e5.b.s(parcel, U9);
                return new C0405Zb(str21, i16, bundle7, bArr, z17, str22, str23);
            case 5:
                int U10 = e5.b.U(parcel);
                Bundle bundle8 = null;
                E1.a aVar2 = null;
                ApplicationInfo applicationInfo3 = null;
                String str24 = null;
                ArrayList arrayList10 = null;
                PackageInfo packageInfo3 = null;
                String str25 = null;
                String str26 = null;
                Zq zq = null;
                String str27 = null;
                Bundle bundle9 = null;
                boolean z18 = false;
                boolean z19 = false;
                while (parcel.dataPosition() < U10) {
                    int readInt7 = parcel.readInt();
                    switch ((char) readInt7) {
                        case 1:
                            bundle8 = e5.b.g(parcel, readInt7);
                            break;
                        case 2:
                            aVar2 = (E1.a) e5.b.j(parcel, readInt7, E1.a.CREATOR);
                            break;
                        case 3:
                            applicationInfo3 = (ApplicationInfo) e5.b.j(parcel, readInt7, ApplicationInfo.CREATOR);
                            break;
                        case 4:
                            str24 = e5.b.k(parcel, readInt7);
                            break;
                        case 5:
                            arrayList10 = e5.b.m(parcel, readInt7);
                            break;
                        case 6:
                            packageInfo3 = (PackageInfo) e5.b.j(parcel, readInt7, PackageInfo.CREATOR);
                            break;
                        case 7:
                            str25 = e5.b.k(parcel, readInt7);
                            break;
                        case '\b':
                        default:
                            e5.b.Q(parcel, readInt7);
                            break;
                        case '\t':
                            str26 = e5.b.k(parcel, readInt7);
                            break;
                        case '\n':
                            zq = (Zq) e5.b.j(parcel, readInt7, Zq.CREATOR);
                            break;
                        case 11:
                            str27 = e5.b.k(parcel, readInt7);
                            break;
                        case '\f':
                            z18 = e5.b.G(parcel, readInt7);
                            break;
                        case '\r':
                            z19 = e5.b.G(parcel, readInt7);
                            break;
                        case 14:
                            bundle9 = e5.b.g(parcel, readInt7);
                            break;
                    }
                }
                e5.b.s(parcel, U10);
                return new C0910lc(bundle8, aVar2, applicationInfo3, str24, arrayList10, packageInfo3, str25, str26, zq, str27, z18, z19, bundle9);
            case 6:
                int U11 = e5.b.U(parcel);
                B1.V0 v03 = null;
                String str28 = null;
                while (parcel.dataPosition() < U11) {
                    int readInt8 = parcel.readInt();
                    char c8 = (char) readInt8;
                    if (c8 != 2) {
                        if (c8 != 3) {
                            e5.b.Q(parcel, readInt8);
                        } else {
                            str28 = e5.b.k(parcel, readInt8);
                        }
                    } else {
                        v03 = (B1.V0) e5.b.j(parcel, readInt8, B1.V0.CREATOR);
                    }
                }
                e5.b.s(parcel, U11);
                return new C1305uc(v03, str28);
            case 7:
                int U12 = e5.b.U(parcel);
                int i17 = 0;
                String str29 = null;
                while (parcel.dataPosition() < U12) {
                    int readInt9 = parcel.readInt();
                    char c9 = (char) readInt9;
                    if (c9 != 2) {
                        if (c9 != 3) {
                            e5.b.Q(parcel, readInt9);
                        } else {
                            i17 = e5.b.I(parcel, readInt9);
                        }
                    } else {
                        str29 = e5.b.k(parcel, readInt9);
                    }
                }
                e5.b.s(parcel, U12);
                return new C1481yc(str29, i17);
            case 8:
                int U13 = e5.b.U(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < U13) {
                    int readInt10 = parcel.readInt();
                    char c10 = (char) readInt10;
                    if (c10 != 1) {
                        if (c10 != 2) {
                            e5.b.Q(parcel, readInt10);
                        } else {
                            str31 = e5.b.k(parcel, readInt10);
                        }
                    } else {
                        str30 = e5.b.k(parcel, readInt10);
                    }
                }
                e5.b.s(parcel, U13);
                return new C0340Oc(str30, str31);
            case 9:
                int U14 = e5.b.U(parcel);
                String str32 = null;
                String str33 = null;
                ArrayList arrayList11 = null;
                ArrayList arrayList12 = null;
                boolean z20 = false;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                while (parcel.dataPosition() < U14) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            str32 = e5.b.k(parcel, readInt11);
                            break;
                        case 3:
                            str33 = e5.b.k(parcel, readInt11);
                            break;
                        case 4:
                            z20 = e5.b.G(parcel, readInt11);
                            break;
                        case 5:
                            z21 = e5.b.G(parcel, readInt11);
                            break;
                        case 6:
                            arrayList11 = e5.b.m(parcel, readInt11);
                            break;
                        case 7:
                            z22 = e5.b.G(parcel, readInt11);
                            break;
                        case '\b':
                            z23 = e5.b.G(parcel, readInt11);
                            break;
                        case '\t':
                            arrayList12 = e5.b.m(parcel, readInt11);
                            break;
                        default:
                            e5.b.Q(parcel, readInt11);
                            break;
                    }
                }
                e5.b.s(parcel, U14);
                return new C0370Tc(str32, str33, z20, z21, arrayList11, z22, z23, arrayList12);
            case 10:
                int U15 = e5.b.U(parcel);
                String str34 = null;
                String str35 = null;
                B1.Y0 y03 = null;
                B1.V0 v04 = null;
                while (parcel.dataPosition() < U15) {
                    int readInt12 = parcel.readInt();
                    char c11 = (char) readInt12;
                    if (c11 != 1) {
                        if (c11 != 2) {
                            if (c11 != 3) {
                                if (c11 != 4) {
                                    e5.b.Q(parcel, readInt12);
                                } else {
                                    v04 = (B1.V0) e5.b.j(parcel, readInt12, B1.V0.CREATOR);
                                }
                            } else {
                                y03 = (B1.Y0) e5.b.j(parcel, readInt12, B1.Y0.CREATOR);
                            }
                        } else {
                            str35 = e5.b.k(parcel, readInt12);
                        }
                    } else {
                        str34 = e5.b.k(parcel, readInt12);
                    }
                }
                e5.b.s(parcel, U15);
                return new C1087pd(str34, str35, y03, v04);
            case 11:
                return new Pp(parcel);
            case 12:
                return new Tp(parcel);
            case 13:
                return new C1144qq(parcel);
            case 14:
                int U16 = e5.b.U(parcel);
                String str36 = null;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                while (parcel.dataPosition() < U16) {
                    int readInt13 = parcel.readInt();
                    switch ((char) readInt13) {
                        case 1:
                            i18 = e5.b.I(parcel, readInt13);
                            break;
                        case 2:
                            i19 = e5.b.I(parcel, readInt13);
                            break;
                        case 3:
                            i20 = e5.b.I(parcel, readInt13);
                            break;
                        case 4:
                            i21 = e5.b.I(parcel, readInt13);
                            break;
                        case 5:
                            str36 = e5.b.k(parcel, readInt13);
                            break;
                        case 6:
                            i22 = e5.b.I(parcel, readInt13);
                            break;
                        case 7:
                            i23 = e5.b.I(parcel, readInt13);
                            break;
                        default:
                            e5.b.Q(parcel, readInt13);
                            break;
                    }
                }
                e5.b.s(parcel, U16);
                return new Zq(i18, i19, i20, i21, str36, i22, i23);
            case 15:
                int U17 = e5.b.U(parcel);
                byte[] bArr2 = null;
                int i24 = 0;
                while (parcel.dataPosition() < U17) {
                    int readInt14 = parcel.readInt();
                    char c12 = (char) readInt14;
                    if (c12 != 1) {
                        if (c12 != 2) {
                            e5.b.Q(parcel, readInt14);
                        } else {
                            bArr2 = e5.b.h(parcel, readInt14);
                        }
                    } else {
                        i24 = e5.b.I(parcel, readInt14);
                    }
                }
                e5.b.s(parcel, U17);
                return new Fs(i24, bArr2);
            case 16:
                int U18 = e5.b.U(parcel);
                String str37 = null;
                String str38 = null;
                int i25 = 0;
                while (parcel.dataPosition() < U18) {
                    int readInt15 = parcel.readInt();
                    char c13 = (char) readInt15;
                    if (c13 != 1) {
                        if (c13 != 2) {
                            if (c13 != 3) {
                                e5.b.Q(parcel, readInt15);
                            } else {
                                str38 = e5.b.k(parcel, readInt15);
                            }
                        } else {
                            str37 = e5.b.k(parcel, readInt15);
                        }
                    } else {
                        i25 = e5.b.I(parcel, readInt15);
                    }
                }
                e5.b.s(parcel, U18);
                return new Hs(i25, str37, str38);
            case 17:
                int U19 = e5.b.U(parcel);
                byte[] bArr3 = null;
                int i26 = 0;
                while (parcel.dataPosition() < U19) {
                    int readInt16 = parcel.readInt();
                    char c14 = (char) readInt16;
                    if (c14 != 1) {
                        if (c14 != 2) {
                            e5.b.Q(parcel, readInt16);
                        } else {
                            bArr3 = e5.b.h(parcel, readInt16);
                        }
                    } else {
                        i26 = e5.b.I(parcel, readInt16);
                    }
                }
                e5.b.s(parcel, U19);
                return new Is(i26, bArr3);
            case 18:
                int U20 = e5.b.U(parcel);
                String str39 = null;
                String str40 = null;
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                while (parcel.dataPosition() < U20) {
                    int readInt17 = parcel.readInt();
                    char c15 = (char) readInt17;
                    if (c15 != 1) {
                        if (c15 != 2) {
                            if (c15 != 3) {
                                if (c15 != 4) {
                                    if (c15 != 5) {
                                        e5.b.Q(parcel, readInt17);
                                    } else {
                                        i29 = e5.b.I(parcel, readInt17);
                                    }
                                } else {
                                    str40 = e5.b.k(parcel, readInt17);
                                }
                            } else {
                                str39 = e5.b.k(parcel, readInt17);
                            }
                        } else {
                            i28 = e5.b.I(parcel, readInt17);
                        }
                    } else {
                        i27 = e5.b.I(parcel, readInt17);
                    }
                }
                e5.b.s(parcel, U20);
                return new Ks(i27, i28, i29, str39, str40);
            case 19:
                int U21 = e5.b.U(parcel);
                int i30 = 0;
                byte[] bArr4 = null;
                int i31 = 0;
                while (parcel.dataPosition() < U21) {
                    int readInt18 = parcel.readInt();
                    char c16 = (char) readInt18;
                    if (c16 != 1) {
                        if (c16 != 2) {
                            if (c16 != 3) {
                                e5.b.Q(parcel, readInt18);
                            } else {
                                i31 = e5.b.I(parcel, readInt18);
                            }
                        } else {
                            bArr4 = e5.b.h(parcel, readInt18);
                        }
                    } else {
                        i30 = e5.b.I(parcel, readInt18);
                    }
                }
                e5.b.s(parcel, U21);
                return new Ms(bArr4, i30, i31);
            case 20:
                return new C0995nG(parcel);
            default:
                return new ZF(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        switch (this.f9837a) {
            case 0:
                return new C0345Pb[i6];
            case 1:
                return new C0381Vb[i6];
            case 2:
                return new C0393Xb[i6];
            case 3:
                return new C0399Yb[i6];
            case 4:
                return new C0405Zb[i6];
            case 5:
                return new C0910lc[i6];
            case 6:
                return new C1305uc[i6];
            case 7:
                return new C1481yc[i6];
            case 8:
                return new C0340Oc[i6];
            case 9:
                return new C0370Tc[i6];
            case 10:
                return new C1087pd[i6];
            case 11:
                return new Pp[i6];
            case 12:
                return new Tp[i6];
            case 13:
                return new C1144qq[i6];
            case 14:
                return new Zq[i6];
            case 15:
                return new Fs[i6];
            case 16:
                return new Hs[i6];
            case 17:
                return new Is[i6];
            case 18:
                return new Ks[i6];
            case 19:
                return new Ms[i6];
            case 20:
                return new C0995nG[i6];
            default:
                return new ZF[i6];
        }
    }
}
