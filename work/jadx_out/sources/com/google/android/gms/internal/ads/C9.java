package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import d2.InterfaceC1722a;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import k2.BinderC1865b;

/* loaded from: classes.dex */
public final class C9 extends AbstractBinderC1423x5 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7446k = 1;

    /* renamed from: l, reason: collision with root package name */
    public final Object f7447l;

    public C9(androidx.media.j jVar) {
        super("com.google.android.gms.ads.measurement.IAppMeasurementProxy");
        this.f7447l = jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.os.Parcel] */
    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        boolean z5;
        ?? r14;
        int intValue;
        long longValue;
        Object obj = this.f7447l;
        switch (this.f7446k) {
            case 0:
                if (i6 == 1) {
                    ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) AbstractC1467y5.a(parcel, ParcelFileDescriptor.CREATOR);
                    AbstractC1467y5.b(parcel);
                    ((C0264Cd) obj).b(parcelFileDescriptor);
                    return true;
                }
                return false;
            default:
                Object obj2 = null;
                Activity activity = null;
                androidx.media.j jVar = (androidx.media.j) obj;
                switch (i6) {
                    case 1:
                        Bundle bundle = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                        AbstractC1467y5.b(parcel);
                        k2.r rVar = (k2.r) jVar.f6352l;
                        rVar.getClass();
                        rVar.b(new k2.m(rVar, bundle, new BinderC1865b(), 0));
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        Bundle bundle2 = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                        AbstractC1467y5.b(parcel);
                        k2.r rVar2 = (k2.r) jVar.f6352l;
                        rVar2.getClass();
                        BinderC1865b binderC1865b = new BinderC1865b();
                        rVar2.b(new k2.m(rVar2, bundle2, binderC1865b, 0));
                        Bundle A22 = binderC1865b.A2(5000L);
                        parcel2.writeNoException();
                        AbstractC1467y5.d(parcel2, A22);
                        return true;
                    case 3:
                        String readString = parcel.readString();
                        String readString2 = parcel.readString();
                        Bundle bundle3 = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                        AbstractC1467y5.b(parcel);
                        k2.r rVar3 = (k2.r) jVar.f6352l;
                        rVar3.getClass();
                        rVar3.b(new k2.h(rVar3, readString, readString2, bundle3, 1));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        String readString3 = parcel.readString();
                        String readString4 = parcel.readString();
                        InterfaceC1722a A23 = d2.b.A2(parcel.readStrongBinder());
                        AbstractC1467y5.b(parcel);
                        if (A23 != null) {
                            obj2 = d2.b.U2(A23);
                        }
                        k2.r rVar4 = (k2.r) jVar.f6352l;
                        rVar4.getClass();
                        rVar4.b(new k2.i(rVar4, readString3, readString4, obj2, 3));
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        String readString5 = parcel.readString();
                        String readString6 = parcel.readString();
                        ClassLoader classLoader = AbstractC1467y5.f15509a;
                        if (parcel.readInt() != 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        AbstractC1467y5.b(parcel);
                        k2.r rVar5 = (k2.r) jVar.f6352l;
                        rVar5.getClass();
                        BinderC1865b binderC1865b2 = new BinderC1865b();
                        rVar5.b(new k2.l(rVar5, readString5, readString6, z5, binderC1865b2));
                        Bundle A24 = binderC1865b2.A2(5000L);
                        if (A24 != null && A24.size() != 0) {
                            r14 = new HashMap(A24.size());
                            for (String str : A24.keySet()) {
                                Object obj3 = A24.get(str);
                                if ((obj3 instanceof Double) || (obj3 instanceof Long) || (obj3 instanceof String)) {
                                    r14.put(str, obj3);
                                }
                            }
                        } else {
                            r14 = Collections.EMPTY_MAP;
                        }
                        parcel2.writeNoException();
                        parcel2.writeMap(r14);
                        return true;
                    case 6:
                        String readString7 = parcel.readString();
                        AbstractC1467y5.b(parcel);
                        k2.r rVar6 = (k2.r) jVar.f6352l;
                        rVar6.getClass();
                        BinderC1865b binderC1865b3 = new BinderC1865b();
                        rVar6.b(new k2.m(rVar6, readString7, binderC1865b3, 1));
                        Integer num = (Integer) BinderC1865b.d3(binderC1865b3.A2(10000L), Integer.class);
                        if (num == null) {
                            intValue = 25;
                        } else {
                            intValue = num.intValue();
                        }
                        parcel2.writeNoException();
                        parcel2.writeInt(intValue);
                        return true;
                    case 7:
                        Bundle bundle4 = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                        AbstractC1467y5.b(parcel);
                        k2.r rVar7 = (k2.r) jVar.f6352l;
                        rVar7.getClass();
                        rVar7.b(new k2.g(rVar7, bundle4, 0));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        String readString8 = parcel.readString();
                        String readString9 = parcel.readString();
                        Bundle bundle5 = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                        AbstractC1467y5.b(parcel);
                        k2.r rVar8 = (k2.r) jVar.f6352l;
                        rVar8.getClass();
                        rVar8.b(new k2.h(rVar8, readString8, readString9, bundle5, 0));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        String readString10 = parcel.readString();
                        String readString11 = parcel.readString();
                        AbstractC1467y5.b(parcel);
                        k2.r rVar9 = (k2.r) jVar.f6352l;
                        rVar9.getClass();
                        BinderC1865b binderC1865b4 = new BinderC1865b();
                        rVar9.b(new k2.i(rVar9, readString10, readString11, binderC1865b4, 0));
                        List list = (List) BinderC1865b.d3(binderC1865b4.A2(5000L), List.class);
                        if (list == null) {
                            list = Collections.EMPTY_LIST;
                        }
                        parcel2.writeNoException();
                        parcel2.writeList(list);
                        return true;
                    case 10:
                        k2.r rVar10 = (k2.r) jVar.f6352l;
                        rVar10.getClass();
                        BinderC1865b binderC1865b5 = new BinderC1865b();
                        rVar10.b(new k2.k(rVar10, binderC1865b5, 1));
                        String str2 = (String) BinderC1865b.d3(binderC1865b5.A2(50L), String.class);
                        parcel2.writeNoException();
                        parcel2.writeString(str2);
                        return true;
                    case 11:
                        k2.r rVar11 = (k2.r) jVar.f6352l;
                        rVar11.getClass();
                        BinderC1865b binderC1865b6 = new BinderC1865b();
                        rVar11.b(new k2.k(rVar11, binderC1865b6, 0));
                        String str3 = (String) BinderC1865b.d3(binderC1865b6.A2(500L), String.class);
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    case 12:
                        k2.r rVar12 = (k2.r) jVar.f6352l;
                        rVar12.getClass();
                        BinderC1865b binderC1865b7 = new BinderC1865b();
                        rVar12.b(new k2.k(rVar12, binderC1865b7, 2));
                        Long l2 = (Long) BinderC1865b.d3(binderC1865b7.A2(500L), Long.class);
                        if (l2 == null) {
                            long nanoTime = System.nanoTime();
                            rVar12.f22049b.getClass();
                            long nextLong = new Random(nanoTime ^ System.currentTimeMillis()).nextLong();
                            int i7 = rVar12.e + 1;
                            rVar12.e = i7;
                            longValue = nextLong + i7;
                        } else {
                            longValue = l2.longValue();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(longValue);
                        return true;
                    case 13:
                        String readString12 = parcel.readString();
                        AbstractC1467y5.b(parcel);
                        k2.r rVar13 = (k2.r) jVar.f6352l;
                        rVar13.getClass();
                        rVar13.b(new k2.j(rVar13, readString12, 0));
                        parcel2.writeNoException();
                        return true;
                    case 14:
                        String readString13 = parcel.readString();
                        AbstractC1467y5.b(parcel);
                        k2.r rVar14 = (k2.r) jVar.f6352l;
                        rVar14.getClass();
                        rVar14.b(new k2.j(rVar14, readString13, 1));
                        parcel2.writeNoException();
                        return true;
                    case 15:
                        InterfaceC1722a A25 = d2.b.A2(parcel.readStrongBinder());
                        String readString14 = parcel.readString();
                        String readString15 = parcel.readString();
                        AbstractC1467y5.b(parcel);
                        if (A25 != null) {
                            activity = (Activity) d2.b.U2(A25);
                        }
                        k2.r rVar15 = (k2.r) jVar.f6352l;
                        rVar15.getClass();
                        rVar15.b(new k2.i(rVar15, activity, readString14, readString15));
                        parcel2.writeNoException();
                        return true;
                    case 16:
                        k2.r rVar16 = (k2.r) jVar.f6352l;
                        rVar16.getClass();
                        BinderC1865b binderC1865b8 = new BinderC1865b();
                        rVar16.b(new k2.k(rVar16, binderC1865b8, 3));
                        String str4 = (String) BinderC1865b.d3(binderC1865b8.A2(500L), String.class);
                        parcel2.writeNoException();
                        parcel2.writeString(str4);
                        return true;
                    case 17:
                        k2.r rVar17 = (k2.r) jVar.f6352l;
                        rVar17.getClass();
                        BinderC1865b binderC1865b9 = new BinderC1865b();
                        rVar17.b(new k2.k(rVar17, binderC1865b9, 4));
                        String str5 = (String) BinderC1865b.d3(binderC1865b9.A2(500L), String.class);
                        parcel2.writeNoException();
                        parcel2.writeString(str5);
                        return true;
                    case 18:
                        String str6 = ((k2.r) jVar.f6352l).g;
                        parcel2.writeNoException();
                        parcel2.writeString(str6);
                        return true;
                    case 19:
                        Bundle bundle6 = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
                        AbstractC1467y5.b(parcel);
                        k2.r rVar18 = (k2.r) jVar.f6352l;
                        rVar18.getClass();
                        rVar18.b(new k2.g(rVar18, bundle6, 1));
                        parcel2.writeNoException();
                        return true;
                    default:
                        return false;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9(C0264Cd c0264Cd) {
        super("com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheCallback");
        this.f7447l = c0264Cd;
    }
}
