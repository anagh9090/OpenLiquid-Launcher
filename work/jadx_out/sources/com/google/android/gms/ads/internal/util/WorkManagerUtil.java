package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.os.Build;
import android.os.Parcel;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.ads.internal.offline.buffering.OfflineNotificationPoster;
import com.google.android.gms.ads.internal.offline.buffering.OfflinePingSender;
import com.google.android.gms.internal.ads.AbstractBinderC1423x5;
import com.google.android.gms.internal.ads.AbstractC1467y5;
import d2.InterfaceC1722a;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public class WorkManagerUtil extends AbstractBinderC1423x5 implements v {
    @UsedByReflection("This class must be instantiated reflectively so that the default class loader can be used.")
    public WorkManagerUtil() {
        super("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
    }

    public static void G3(Context context) {
        try {
            K0.m.a0(context.getApplicationContext(), new J0.b(new T1.j(8)));
        } catch (IllegalStateException unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return false;
                }
                InterfaceC1722a A22 = d2.b.A2(parcel.readStrongBinder());
                C1.a aVar = (C1.a) AbstractC1467y5.a(parcel, C1.a.CREATOR);
                AbstractC1467y5.b(parcel);
                boolean zzg = zzg(A22, aVar);
                parcel2.writeNoException();
                parcel2.writeInt(zzg ? 1 : 0);
                return true;
            }
            InterfaceC1722a A23 = d2.b.A2(parcel.readStrongBinder());
            AbstractC1467y5.b(parcel);
            zze(A23);
            parcel2.writeNoException();
            return true;
        }
        InterfaceC1722a A24 = d2.b.A2(parcel.readStrongBinder());
        String readString = parcel.readString();
        String readString2 = parcel.readString();
        AbstractC1467y5.b(parcel);
        boolean zzf = zzf(A24, readString, readString2);
        parcel2.writeNoException();
        parcel2.writeInt(zzf ? 1 : 0);
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [J0.c, java.lang.Object] */
    @Override // com.google.android.gms.ads.internal.util.v
    public final void zze(InterfaceC1722a interfaceC1722a) {
        Context context = (Context) d2.b.U2(interfaceC1722a);
        G3(context);
        try {
            K0.m Z5 = K0.m.Z(context);
            Z5.f1847n.o(new R0.b(Z5, 0));
            J0.e eVar = new J0.e();
            ?? obj = new Object();
            obj.f1752a = 1;
            obj.f1756f = -1L;
            obj.g = -1L;
            obj.f1757h = new J0.e();
            obj.f1753b = false;
            int i6 = Build.VERSION.SDK_INT;
            obj.f1754c = false;
            obj.f1752a = 2;
            obj.f1755d = false;
            obj.e = false;
            if (i6 >= 24) {
                obj.f1757h = eVar;
                obj.f1756f = -1L;
                obj.g = -1L;
            }
            g2.e eVar2 = new g2.e(OfflinePingSender.class);
            ((Q0.i) eVar2.f21498m).f2683j = obj;
            ((HashSet) eVar2.f21499n).add("offline_ping_sender_work");
            Z5.r(eVar2.l());
        } catch (IllegalStateException unused) {
            E1.k.j(5);
        }
    }

    @Override // com.google.android.gms.ads.internal.util.v
    public final boolean zzf(InterfaceC1722a interfaceC1722a, String str, String str2) {
        return zzg(interfaceC1722a, new C1.a(str, str2, ""));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [J0.c, java.lang.Object] */
    @Override // com.google.android.gms.ads.internal.util.v
    public final boolean zzg(InterfaceC1722a interfaceC1722a, C1.a aVar) {
        Context context = (Context) d2.b.U2(interfaceC1722a);
        G3(context);
        J0.e eVar = new J0.e();
        ?? obj = new Object();
        obj.f1752a = 1;
        obj.f1756f = -1L;
        obj.g = -1L;
        obj.f1757h = new J0.e();
        obj.f1753b = false;
        int i6 = Build.VERSION.SDK_INT;
        obj.f1754c = false;
        obj.f1752a = 2;
        obj.f1755d = false;
        obj.e = false;
        if (i6 >= 24) {
            obj.f1757h = eVar;
            obj.f1756f = -1L;
            obj.g = -1L;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("uri", aVar.f734k);
        hashMap.put("gws_query_id", aVar.f735l);
        hashMap.put("image_url", aVar.f736m);
        J0.g gVar = new J0.g(hashMap);
        J0.g.c(gVar);
        g2.e eVar2 = new g2.e(OfflineNotificationPoster.class);
        Q0.i iVar = (Q0.i) eVar2.f21498m;
        iVar.f2683j = obj;
        iVar.e = gVar;
        ((HashSet) eVar2.f21499n).add("offline_notification_work");
        try {
            K0.m.Z(context).r(eVar2.l());
            return true;
        } catch (IllegalStateException unused) {
            E1.k.j(5);
            return false;
        }
    }
}
