package M;

import V1.k;
import Z0.z;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseBooleanArray;
import com.google.android.gms.ads.internal.util.H;
import com.google.android.gms.internal.ads.A6;
import com.google.android.gms.internal.ads.C0854k7;
import com.google.android.gms.internal.ads.C0898l7;
import com.google.android.gms.internal.ads.C1049oj;
import com.google.android.gms.internal.ads.C1073p6;
import com.google.android.gms.internal.ads.C1248t6;
import com.google.android.gms.internal.ads.C1292u6;
import com.google.android.gms.internal.ads.C1424x6;
import com.google.android.gms.internal.ads.C1468y6;
import com.google.android.gms.internal.ads.Cl;
import com.google.android.gms.internal.ads.EnumC0462b7;
import com.google.android.gms.internal.ads.EnumC1512z6;
import com.google.android.gms.internal.ads.G6;
import com.google.android.gms.internal.ads.H6;
import com.google.android.gms.internal.ads.InterfaceC0837jr;
import com.google.android.gms.internal.ads.K;
import com.google.android.gms.internal.ads.Nm;
import com.google.android.gms.internal.ads.Ns;
import com.google.android.gms.internal.ads.Qq;
import com.google.android.gms.internal.ads.Qv;
import com.google.android.gms.internal.ads.TA;
import com.google.android.gms.internal.ads.r;
import j2.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import m2.C1949a;
import m2.i;

/* loaded from: classes.dex */
public final class f implements Qv, InterfaceC0837jr, k {

    /* renamed from: k, reason: collision with root package name */
    public boolean f2088k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f2089l;

    public /* synthetic */ f(Object obj, boolean z5) {
        this.f2088k = z5;
        this.f2089l = obj;
    }

    @Override // V1.k
    public void D(Object obj, Object obj2) {
        h hVar = (h) obj;
        r2.g gVar = (r2.g) obj2;
        if (this.f2088k) {
            i iVar = new i(gVar);
            try {
                V1.g gVar2 = (V1.g) ((V1.i) this.f2089l).f3708c;
                if (gVar2 != null) {
                    hVar.C(gVar2, iVar);
                }
            } catch (RuntimeException e) {
                gVar.c(e);
            }
        }
    }

    public boolean a() {
        return this.f2088k;
    }

    public boolean b(CharSequence charSequence, int i6) {
        if (charSequence != null && i6 >= 0 && charSequence.length() - i6 >= 0) {
            if (((e) this.f2089l) == null) {
                return a();
            }
            char c6 = 2;
            for (int i7 = 0; i7 < i6 && c6 == 2; i7++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i7));
                f fVar = g.f2090a;
                if (directionality != 0) {
                    if (directionality != 1 && directionality != 2) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                break;
                            case 16:
                            case 17:
                                break;
                            default:
                                c6 = 2;
                                break;
                        }
                    }
                    c6 = 0;
                }
                c6 = 1;
            }
            if (c6 == 0) {
                return true;
            }
            if (c6 == 1) {
                return false;
            }
            return a();
        }
        throw new IllegalArgumentException();
    }

    public synchronized void c(z zVar, boolean z5) {
        try {
            if (!this.f2088k && !z5) {
                this.f2088k = true;
                zVar.e();
                this.f2088k = false;
            }
            ((Handler) this.f2089l).obtainMessage(1, zVar).sendToTarget();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void d(int i6) {
        K.W(!this.f2088k);
        ((SparseBooleanArray) this.f2089l).append(i6, true);
    }

    public r e() {
        K.W(!this.f2088k);
        this.f2088k = true;
        return new r((SparseBooleanArray) this.f2089l);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0837jr
    public Object k(Object obj) {
        long j6;
        int i6;
        Qq qq = (Qq) this.f2089l;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        if (this.f2088k) {
            ((Context) qq.f9900l).deleteDatabase("OfflineUpload.db");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Cursor query = sQLiteDatabase.query("offline_signal_contents", new String[]{"serialized_proto_data"}, null, null, null, null, null);
        while (query.moveToNext()) {
            try {
                arrayList.add(C1424x6.N(query.getBlob(query.getColumnIndexOrThrow("serialized_proto_data"))));
            } catch (TA e) {
                E1.k.e("Unable to deserialize proto from offline signals database:");
                E1.k.e(e.getMessage());
            }
        }
        query.close();
        Context context = (Context) qq.f9900l;
        C1468y6 F4 = A6.F();
        String packageName = context.getPackageName();
        F4.e();
        A6.B((A6) F4.f8546l, packageName);
        String str = Build.MODEL;
        F4.e();
        A6.C((A6) F4.f8546l);
        int c6 = K.c(sQLiteDatabase, 0);
        F4.e();
        A6.y((A6) F4.f8546l, c6);
        F4.e();
        A6.x((A6) F4.f8546l, arrayList);
        int c7 = K.c(sQLiteDatabase, 1);
        F4.e();
        A6.z((A6) F4.f8546l, c7);
        int c8 = K.c(sQLiteDatabase, 3);
        F4.e();
        A6.E((A6) F4.f8546l, c8);
        A1.r.f67A.f75j.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        F4.e();
        A6.A((A6) F4.f8546l, currentTimeMillis);
        Cursor Y5 = K.Y(sQLiteDatabase, 2);
        if (Y5.getCount() > 0) {
            Y5.moveToNext();
            j6 = Y5.getLong(Y5.getColumnIndexOrThrow("value"));
        } else {
            j6 = 0;
        }
        Y5.close();
        F4.e();
        A6.D((A6) F4.f8546l, j6);
        A6 a6 = (A6) F4.b();
        int size = arrayList.size();
        long j7 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            C1424x6 c1424x6 = (C1424x6) arrayList.get(i7);
            if (c1424x6.L() == 2 && c1424x6.K() > j7) {
                j7 = c1424x6.K();
            }
        }
        if (j7 != 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("value", Long.valueOf(j7));
            sQLiteDatabase.update("offline_signal_statistics", contentValues, "statistic_name = 'last_successful_request_time'", null);
        }
        C1073p6 c1073p6 = (C1073p6) qq.f9901m;
        synchronized (c1073p6) {
            if (c1073p6.f13515c) {
                try {
                    C0854k7 c0854k7 = c1073p6.f13514b;
                    c0854k7.e();
                    C0898l7.E((C0898l7) c0854k7.f8546l, a6);
                } catch (NullPointerException e4) {
                    A1.r.f67A.g.i("AdMobClearcutLogger.modify", e4);
                }
            }
        }
        E1.a aVar = (E1.a) qq.f9902n;
        G6 y5 = H6.y();
        int i8 = aVar.f1051l;
        y5.e();
        H6.z((H6) y5.f8546l, i8);
        int i9 = ((E1.a) qq.f9902n).f1052m;
        y5.e();
        H6.A((H6) y5.f8546l, i9);
        if (true != ((E1.a) qq.f9902n).f1053n) {
            i6 = 2;
        } else {
            i6 = 0;
        }
        y5.e();
        H6.x((H6) y5.f8546l, i6);
        ((C1073p6) qq.f9901m).a(new Cl(5, (H6) y5.b()));
        ((C1073p6) qq.f9901m).b(10004);
        sQLiteDatabase.delete("offline_signal_contents", null, null);
        K.c0(sQLiteDatabase, "failed_requests");
        K.c0(sQLiteDatabase, "total_requests");
        K.c0(sQLiteDatabase, "completed_requests");
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0096, code lost:
    
        if (r2.equals("banner") != false) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b4 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6l(Object obj) {
        List list;
        List asList;
        ArrayList arrayList;
        Iterator it;
        EnumC0462b7 enumC0462b7;
        Bundle bundle = (Bundle) obj;
        Nm nm = (Nm) this.f2089l;
        if (((H) nm.f6135k).r()) {
            return;
        }
        Object obj2 = bundle.get("ad_types");
        if (obj2 instanceof List) {
            asList = (List) obj2;
        } else if (obj2 instanceof String[]) {
            asList = Arrays.asList((String[]) obj2);
        } else {
            list = Collections.EMPTY_LIST;
            arrayList = new ArrayList();
            it = list.iterator();
            while (true) {
                int i6 = 3;
                char c6 = 0;
                if (!it.hasNext()) {
                    String str = (String) it.next();
                    switch (str.hashCode()) {
                        case -1396342996:
                            break;
                        case -1052618729:
                            if (str.equals("native")) {
                                c6 = 2;
                                break;
                            }
                            break;
                        case -239580146:
                            if (str.equals("rewarded")) {
                                c6 = 3;
                                break;
                            }
                            break;
                        case 604727084:
                            if (str.equals("interstitial")) {
                                c6 = 1;
                                break;
                            }
                            break;
                    }
                    c6 = 65535;
                    if (c6 != 0) {
                        if (c6 != 1) {
                            if (c6 != 2) {
                                if (c6 != 3) {
                                    enumC0462b7 = EnumC0462b7.AD_FORMAT_TYPE_UNSPECIFIED;
                                } else {
                                    enumC0462b7 = EnumC0462b7.REWARD_BASED_VIDEO_AD;
                                }
                            } else {
                                enumC0462b7 = EnumC0462b7.NATIVE_APP_INSTALL;
                            }
                        } else {
                            enumC0462b7 = EnumC0462b7.INTERSTITIAL;
                        }
                    } else {
                        enumC0462b7 = EnumC0462b7.BANNER;
                    }
                    arrayList.add(enumC0462b7);
                } else {
                    EnumC1512z6 enumC1512z6 = (EnumC1512z6) Nm.f9486r.get(K.g("network", K.g("device", bundle)).getInt("active_network_state", -1), EnumC1512z6.UNSPECIFIED);
                    C1248t6 x2 = C1292u6.x();
                    int i7 = bundle.getInt("cnt", -2);
                    int i8 = bundle.getInt("gnt", 0);
                    if (i7 == -1) {
                        nm.f9491q = 2;
                    } else {
                        nm.f9491q = 1;
                        if (i7 != 0) {
                            if (i7 != 1) {
                                x2.e();
                                C1292u6.y((C1292u6) x2.f8546l, 1);
                            } else {
                                x2.e();
                                C1292u6.y((C1292u6) x2.f8546l, 3);
                            }
                        } else {
                            x2.e();
                            C1292u6.y((C1292u6) x2.f8546l, 2);
                        }
                        switch (i8) {
                            case 1:
                            case 2:
                            case 4:
                            case 7:
                            case 11:
                            case 16:
                                i6 = 2;
                                break;
                            case 3:
                            case 5:
                            case 6:
                            case 8:
                            case 9:
                            case 10:
                            case 12:
                            case 14:
                            case 15:
                            case 17:
                                break;
                            case 13:
                                i6 = 4;
                                break;
                            default:
                                i6 = 1;
                                break;
                        }
                        x2.e();
                        C1292u6.z((C1292u6) x2.f8546l, i6);
                    }
                    ((C1049oj) nm.f6136l).i(new Ns(this, this.f2088k, arrayList, (C1292u6) x2.b(), enumC1512z6));
                    return;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(asList.size());
        for (Object obj3 : asList) {
            if (obj3 instanceof String) {
                arrayList2.add((String) obj3);
            }
        }
        list = Collections.unmodifiableList(arrayList2);
        arrayList = new ArrayList();
        it = list.iterator();
        while (true) {
            int i62 = 3;
            char c62 = 0;
            if (!it.hasNext()) {
            }
            arrayList.add(enumC0462b7);
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public void w(Throwable th) {
        E1.k.e("Failed to get signals bundle");
    }

    public f(C1949a c1949a, V1.i iVar) {
        this.f2089l = iVar;
        this.f2088k = true;
    }

    public f(int i6) {
        switch (i6) {
            case 4:
                this.f2089l = new SparseBooleanArray();
                return;
            default:
                this.f2089l = new Handler(Looper.getMainLooper(), new K3.c(1));
                return;
        }
    }

    public f(e eVar, boolean z5) {
        this.f2089l = eVar;
        this.f2088k = z5;
    }
}
