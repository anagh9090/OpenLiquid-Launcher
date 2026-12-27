package android.support.v4.media.session;

import W1.C0141f;
import android.content.Intent;
import android.location.Location;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.view.View;
import androidx.fragment.app.C;
import androidx.fragment.app.C0185b;
import androidx.fragment.app.G;
import androidx.fragment.app.y;
import com.google.android.gms.ads.internal.util.C0245n;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.material.datepicker.q;
import java.util.ArrayList;
import java.util.List;
import m.C1920j;
import m.K;
import m2.C1951c;
import m2.m;
import m2.n;
import q2.C2027b;

/* loaded from: classes.dex */
public final class h implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4769a;

    public /* synthetic */ h(int i6) {
        this.f4769a = i6;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [com.google.android.gms.location.LocationAvailability, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17, types: [com.google.android.gms.location.LocationRequest, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2, types: [c.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v11, types: [c.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.support.v4.media.session.ParcelableVolumeInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v35, types: [m.j, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v36, types: [android.view.View$BaseSavedState, java.lang.Object, m.K] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, androidx.fragment.app.y] */
    /* JADX WARN: Type inference failed for: r1v9, types: [androidx.fragment.app.C, java.lang.Object] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        long j6 = Long.MAX_VALUE;
        long j7 = 0;
        int i6 = 0;
        int i7 = 0;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        c.b bVar = null;
        ArrayList arrayList = null;
        Intent intent = null;
        Status status = null;
        ArrayList arrayList2 = null;
        n[] nVarArr = null;
        Status status2 = null;
        String str = null;
        switch (this.f4769a) {
            case 0:
                ?? obj = new Object();
                obj.f4738k = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
                return obj;
            case 1:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null);
            case 2:
                ?? obj2 = new Object();
                obj2.f4741k = parcel.readInt();
                obj2.f4743m = parcel.readInt();
                obj2.f4744n = parcel.readInt();
                obj2.f4745o = parcel.readInt();
                obj2.f4742l = parcel.readInt();
                return obj2;
            case 3:
                return new PlaybackStateCompat(parcel);
            case 4:
                return new androidx.activity.result.a(parcel);
            case 5:
                return new androidx.activity.result.g(parcel);
            case 6:
                return new C0185b(parcel);
            case 7:
                ?? obj3 = new Object();
                obj3.f6234k = parcel.readString();
                obj3.f6235l = parcel.readInt();
                return obj3;
            case 8:
                ?? obj4 = new Object();
                obj4.f6036o = null;
                obj4.f6037p = new ArrayList();
                obj4.f6038q = new ArrayList();
                obj4.f6032k = parcel.createTypedArrayList(G.CREATOR);
                obj4.f6033l = parcel.createStringArrayList();
                obj4.f6034m = (C0185b[]) parcel.createTypedArray(C0185b.CREATOR);
                obj4.f6035n = parcel.readInt();
                obj4.f6036o = parcel.readString();
                obj4.f6037p = parcel.createStringArrayList();
                obj4.f6038q = parcel.createTypedArrayList(Bundle.CREATOR);
                obj4.f6039r = parcel.createTypedArrayList(y.CREATOR);
                return obj4;
            case 9:
                return new G(parcel);
            case 10:
                ?? obj5 = new Object();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i8 = c.c.f6700l;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(c.b.f6699f);
                    if (queryLocalInterface != null && (queryLocalInterface instanceof c.b)) {
                        bVar = (c.b) queryLocalInterface;
                    } else {
                        ?? obj6 = new Object();
                        obj6.f6698k = readStrongBinder;
                        bVar = obj6;
                    }
                }
                obj5.f6702k = bVar;
                return obj5;
            case 11:
                int U5 = e5.b.U(parcel);
                while (parcel.dataPosition() < U5) {
                    int readInt = parcel.readInt();
                    char c6 = (char) readInt;
                    if (c6 != 1) {
                        if (c6 != 2) {
                            e5.b.Q(parcel, readInt);
                        } else {
                            i6 = e5.b.I(parcel, readInt);
                        }
                    } else {
                        str = e5.b.k(parcel, readInt);
                    }
                }
                e5.b.s(parcel, U5);
                return new C0245n(str, i6);
            case 12:
                return new com.google.android.material.datepicker.b((q) parcel.readParcelable(q.class.getClassLoader()), (q) parcel.readParcelable(q.class.getClassLoader()), (com.google.android.material.datepicker.d) parcel.readParcelable(com.google.android.material.datepicker.d.class.getClassLoader()), (q) parcel.readParcelable(q.class.getClassLoader()));
            case 13:
                return new com.google.android.material.datepicker.d(parcel.readLong());
            case 14:
                return q.c(parcel.readInt(), parcel.readInt());
            case 15:
                int U6 = e5.b.U(parcel);
                while (parcel.dataPosition() < U6) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        e5.b.Q(parcel, readInt2);
                    } else {
                        status2 = (Status) e5.b.j(parcel, readInt2, Status.CREATOR);
                    }
                }
                e5.b.s(parcel, U6);
                return new j2.a(status2);
            case 16:
                int U7 = e5.b.U(parcel);
                long j8 = Long.MAX_VALUE;
                List list = j2.i.f21877v;
                LocationRequest locationRequest = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                boolean z8 = false;
                boolean z9 = false;
                boolean z10 = false;
                boolean z11 = false;
                boolean z12 = false;
                while (parcel.dataPosition() < U7) {
                    int readInt3 = parcel.readInt();
                    char c7 = (char) readInt3;
                    if (c7 != 1) {
                        switch (c7) {
                            case 5:
                                list = e5.b.o(parcel, readInt3, C0141f.CREATOR);
                                break;
                            case 6:
                                str2 = e5.b.k(parcel, readInt3);
                                break;
                            case 7:
                                z8 = e5.b.G(parcel, readInt3);
                                break;
                            case '\b':
                                z9 = e5.b.G(parcel, readInt3);
                                break;
                            case '\t':
                                z10 = e5.b.G(parcel, readInt3);
                                break;
                            case '\n':
                                str3 = e5.b.k(parcel, readInt3);
                                break;
                            case 11:
                                z11 = e5.b.G(parcel, readInt3);
                                break;
                            case '\f':
                                z12 = e5.b.G(parcel, readInt3);
                                break;
                            case '\r':
                                str4 = e5.b.k(parcel, readInt3);
                                break;
                            case 14:
                                j8 = e5.b.J(parcel, readInt3);
                                break;
                            default:
                                e5.b.Q(parcel, readInt3);
                                break;
                        }
                    } else {
                        locationRequest = (LocationRequest) e5.b.j(parcel, readInt3, LocationRequest.CREATOR);
                    }
                }
                e5.b.s(parcel, U7);
                return new j2.i(locationRequest, list, str2, z8, z9, z10, str3, z11, z12, str4, j8);
            case 17:
                int U8 = e5.b.U(parcel);
                long j9 = 0;
                long j10 = 0;
                String str5 = null;
                String str6 = null;
                String str7 = null;
                Bundle bundle = null;
                String str8 = null;
                boolean z13 = false;
                while (parcel.dataPosition() < U8) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 1:
                            j9 = e5.b.J(parcel, readInt4);
                            break;
                        case 2:
                            j10 = e5.b.J(parcel, readInt4);
                            break;
                        case 3:
                            z13 = e5.b.G(parcel, readInt4);
                            break;
                        case 4:
                            str5 = e5.b.k(parcel, readInt4);
                            break;
                        case 5:
                            str6 = e5.b.k(parcel, readInt4);
                            break;
                        case 6:
                            str7 = e5.b.k(parcel, readInt4);
                            break;
                        case 7:
                            bundle = e5.b.g(parcel, readInt4);
                            break;
                        case '\b':
                            str8 = e5.b.k(parcel, readInt4);
                            break;
                        default:
                            e5.b.Q(parcel, readInt4);
                            break;
                    }
                }
                e5.b.s(parcel, U8);
                return new k2.f(j9, j10, z13, str5, str6, str7, bundle, str8);
            case 18:
                ?? obj7 = new Object();
                obj7.f22526k = parcel.readInt();
                return obj7;
            case 19:
                ?? baseSavedState = new View.BaseSavedState(parcel);
                if (parcel.readByte() != 0) {
                    z7 = true;
                }
                baseSavedState.f22398k = z7;
                return baseSavedState;
            case 20:
                int U9 = e5.b.U(parcel);
                int i9 = 1000;
                int i10 = 1;
                int i11 = 1;
                while (parcel.dataPosition() < U9) {
                    int readInt5 = parcel.readInt();
                    char c8 = (char) readInt5;
                    if (c8 != 1) {
                        if (c8 != 2) {
                            if (c8 != 3) {
                                if (c8 != 4) {
                                    if (c8 != 5) {
                                        e5.b.Q(parcel, readInt5);
                                    } else {
                                        nVarArr = (n[]) e5.b.n(parcel, readInt5, n.CREATOR);
                                    }
                                } else {
                                    i9 = e5.b.I(parcel, readInt5);
                                }
                            } else {
                                j7 = e5.b.J(parcel, readInt5);
                            }
                        } else {
                            i11 = e5.b.I(parcel, readInt5);
                        }
                    } else {
                        i10 = e5.b.I(parcel, readInt5);
                    }
                }
                e5.b.s(parcel, U9);
                ?? obj8 = new Object();
                obj8.f16025n = i9;
                obj8.f16022k = i10;
                obj8.f16023l = i11;
                obj8.f16024m = j7;
                obj8.f16026o = nVarArr;
                return obj8;
            case C0898l7.zzm /* 21 */:
                int U10 = e5.b.U(parcel);
                int i12 = 102;
                long j11 = 3600000;
                long j12 = 600000;
                boolean z14 = false;
                int i13 = Integer.MAX_VALUE;
                float f6 = 0.0f;
                while (parcel.dataPosition() < U10) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 1:
                            i12 = e5.b.I(parcel, readInt6);
                            break;
                        case 2:
                            j11 = e5.b.J(parcel, readInt6);
                            break;
                        case 3:
                            j12 = e5.b.J(parcel, readInt6);
                            break;
                        case 4:
                            z6 = e5.b.G(parcel, readInt6);
                            break;
                        case 5:
                            j6 = e5.b.J(parcel, readInt6);
                            break;
                        case 6:
                            i13 = e5.b.I(parcel, readInt6);
                            break;
                        case 7:
                            e5.b.W(parcel, readInt6, 4);
                            f6 = parcel.readFloat();
                            break;
                        case '\b':
                            j7 = e5.b.J(parcel, readInt6);
                            break;
                        case '\t':
                            z14 = e5.b.G(parcel, readInt6);
                            break;
                        default:
                            e5.b.Q(parcel, readInt6);
                            break;
                    }
                }
                e5.b.s(parcel, U10);
                ?? obj9 = new Object();
                obj9.f16027k = i12;
                obj9.f16028l = j11;
                obj9.f16029m = j12;
                obj9.f16030n = z6;
                obj9.f16031o = j6;
                obj9.f16032p = i13;
                obj9.f16033q = f6;
                obj9.f16034r = j7;
                obj9.f16035s = z14;
                return obj9;
            case 22:
                int U11 = e5.b.U(parcel);
                List list2 = LocationResult.f16036l;
                while (parcel.dataPosition() < U11) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        e5.b.Q(parcel, readInt7);
                    } else {
                        list2 = e5.b.o(parcel, readInt7, Location.CREATOR);
                    }
                }
                e5.b.s(parcel, U11);
                return new LocationResult(list2);
            case 23:
                int U12 = e5.b.U(parcel);
                String str9 = "";
                String str10 = "";
                String str11 = str10;
                while (parcel.dataPosition() < U12) {
                    int readInt8 = parcel.readInt();
                    char c9 = (char) readInt8;
                    if (c9 != 1) {
                        if (c9 != 2) {
                            if (c9 != 5) {
                                e5.b.Q(parcel, readInt8);
                            } else {
                                str9 = e5.b.k(parcel, readInt8);
                            }
                        } else {
                            str11 = e5.b.k(parcel, readInt8);
                        }
                    } else {
                        str10 = e5.b.k(parcel, readInt8);
                    }
                }
                e5.b.s(parcel, U12);
                return new m(str9, str10, str11);
            case 24:
                int U13 = e5.b.U(parcel);
                m mVar = null;
                boolean z15 = false;
                while (parcel.dataPosition() < U13) {
                    int readInt9 = parcel.readInt();
                    char c10 = (char) readInt9;
                    if (c10 != 1) {
                        if (c10 != 2) {
                            if (c10 != 3) {
                                if (c10 != 5) {
                                    e5.b.Q(parcel, readInt9);
                                } else {
                                    mVar = (m) e5.b.j(parcel, readInt9, m.CREATOR);
                                }
                            } else {
                                z15 = e5.b.G(parcel, readInt9);
                            }
                        } else {
                            z5 = e5.b.G(parcel, readInt9);
                        }
                    } else {
                        arrayList2 = e5.b.o(parcel, readInt9, LocationRequest.CREATOR);
                    }
                }
                e5.b.s(parcel, U13);
                return new C1951c(arrayList2, z5, z15, mVar);
            case 25:
                int U14 = e5.b.U(parcel);
                m2.f fVar = null;
                while (parcel.dataPosition() < U14) {
                    int readInt10 = parcel.readInt();
                    char c11 = (char) readInt10;
                    if (c11 != 1) {
                        if (c11 != 2) {
                            e5.b.Q(parcel, readInt10);
                        } else {
                            fVar = (m2.f) e5.b.j(parcel, readInt10, m2.f.CREATOR);
                        }
                    } else {
                        status = (Status) e5.b.j(parcel, readInt10, Status.CREATOR);
                    }
                }
                e5.b.s(parcel, U14);
                return new m2.e(status, fVar);
            case 26:
                int U15 = e5.b.U(parcel);
                boolean z16 = false;
                boolean z17 = false;
                boolean z18 = false;
                boolean z19 = false;
                boolean z20 = false;
                boolean z21 = false;
                while (parcel.dataPosition() < U15) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 1:
                            z16 = e5.b.G(parcel, readInt11);
                            break;
                        case 2:
                            z17 = e5.b.G(parcel, readInt11);
                            break;
                        case 3:
                            z18 = e5.b.G(parcel, readInt11);
                            break;
                        case 4:
                            z19 = e5.b.G(parcel, readInt11);
                            break;
                        case 5:
                            z20 = e5.b.G(parcel, readInt11);
                            break;
                        case 6:
                            z21 = e5.b.G(parcel, readInt11);
                            break;
                        default:
                            e5.b.Q(parcel, readInt11);
                            break;
                    }
                }
                e5.b.s(parcel, U15);
                return new m2.f(z16, z17, z18, z19, z20, z21);
            case 27:
                int U16 = e5.b.U(parcel);
                long j13 = -1;
                long j14 = -1;
                int i14 = 1;
                int i15 = 1;
                while (parcel.dataPosition() < U16) {
                    int readInt12 = parcel.readInt();
                    char c12 = (char) readInt12;
                    if (c12 != 1) {
                        if (c12 != 2) {
                            if (c12 != 3) {
                                if (c12 != 4) {
                                    e5.b.Q(parcel, readInt12);
                                } else {
                                    j14 = e5.b.J(parcel, readInt12);
                                }
                            } else {
                                j13 = e5.b.J(parcel, readInt12);
                            }
                        } else {
                            i15 = e5.b.I(parcel, readInt12);
                        }
                    } else {
                        i14 = e5.b.I(parcel, readInt12);
                    }
                }
                e5.b.s(parcel, U16);
                return new n(i14, i15, j13, j14);
            case 28:
                int U17 = e5.b.U(parcel);
                int i16 = 0;
                while (parcel.dataPosition() < U17) {
                    int readInt13 = parcel.readInt();
                    char c13 = (char) readInt13;
                    if (c13 != 1) {
                        if (c13 != 2) {
                            if (c13 != 3) {
                                e5.b.Q(parcel, readInt13);
                            } else {
                                intent = (Intent) e5.b.j(parcel, readInt13, Intent.CREATOR);
                            }
                        } else {
                            i16 = e5.b.I(parcel, readInt13);
                        }
                    } else {
                        i7 = e5.b.I(parcel, readInt13);
                    }
                }
                e5.b.s(parcel, U17);
                return new C2027b(i7, i16, intent);
            default:
                int U18 = e5.b.U(parcel);
                String str12 = null;
                while (parcel.dataPosition() < U18) {
                    int readInt14 = parcel.readInt();
                    char c14 = (char) readInt14;
                    if (c14 != 1) {
                        if (c14 != 2) {
                            e5.b.Q(parcel, readInt14);
                        } else {
                            str12 = e5.b.k(parcel, readInt14);
                        }
                    } else {
                        arrayList = e5.b.m(parcel, readInt14);
                    }
                }
                e5.b.s(parcel, U18);
                return new q2.d(str12, arrayList);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i6) {
        switch (this.f4769a) {
            case 0:
                return new MediaSessionCompat$ResultReceiverWrapper[i6];
            case 1:
                return new MediaSessionCompat$Token[i6];
            case 2:
                return new ParcelableVolumeInfo[i6];
            case 3:
                return new PlaybackStateCompat[i6];
            case 4:
                return new androidx.activity.result.a[i6];
            case 5:
                return new androidx.activity.result.g[i6];
            case 6:
                return new C0185b[i6];
            case 7:
                return new y[i6];
            case 8:
                return new C[i6];
            case 9:
                return new G[i6];
            case 10:
                return new c.d[i6];
            case 11:
                return new C0245n[i6];
            case 12:
                return new com.google.android.material.datepicker.b[i6];
            case 13:
                return new com.google.android.material.datepicker.d[i6];
            case 14:
                return new q[i6];
            case 15:
                return new j2.a[i6];
            case 16:
                return new j2.i[i6];
            case 17:
                return new k2.f[i6];
            case 18:
                return new C1920j[i6];
            case 19:
                return new K[i6];
            case 20:
                return new LocationAvailability[i6];
            case C0898l7.zzm /* 21 */:
                return new LocationRequest[i6];
            case 22:
                return new LocationResult[i6];
            case 23:
                return new m[i6];
            case 24:
                return new C1951c[i6];
            case 25:
                return new m2.e[i6];
            case 26:
                return new m2.f[i6];
            case 27:
                return new n[i6];
            case 28:
                return new C2027b[i6];
            default:
                return new q2.d[i6];
        }
    }
}
