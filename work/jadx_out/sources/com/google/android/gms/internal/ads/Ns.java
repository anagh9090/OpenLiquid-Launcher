package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.provider.Settings;
import android.util.SparseArray;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class Ns implements InterfaceC0837jr {

    /* renamed from: p, reason: collision with root package name */
    public static final Object f9507p = new Object();

    /* renamed from: k, reason: collision with root package name */
    public boolean f9508k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f9509l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f9510m;

    /* renamed from: n, reason: collision with root package name */
    public Object f9511n;

    /* renamed from: o, reason: collision with root package name */
    public Object f9512o;

    public /* synthetic */ Ns(M.f fVar, boolean z5, ArrayList arrayList, C1292u6 c1292u6, EnumC1512z6 enumC1512z6) {
        this.f9509l = fVar;
        this.f9508k = z5;
        this.f9510m = arrayList;
        this.f9511n = c1292u6;
        this.f9512o = enumC1512z6;
    }

    public static Ns a(Qr qr, Sr sr, Tr tr, Tr tr2, boolean z5) {
        if (tr != Tr.f10349n) {
            Qr qr2 = Qr.f9903l;
            Tr tr3 = Tr.f10347l;
            if (qr == qr2 && tr == tr3) {
                throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
            }
            if (sr == Sr.f10246l && tr == tr3) {
                throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
            }
            return new Ns(qr, sr, tr, tr2, z5);
        }
        throw new IllegalArgumentException("Impression owner is none");
    }

    public static String e(C1247t5 c1247t5) {
        C1291u5 A5 = C1335v5.A();
        String F4 = c1247t5.y().F();
        A5.e();
        C1335v5.G((C1335v5) A5.f8546l, F4);
        String E5 = c1247t5.y().E();
        A5.e();
        C1335v5.I((C1335v5) A5.f8546l, E5);
        long x2 = c1247t5.y().x();
        A5.e();
        C1335v5.K((C1335v5) A5.f8546l, x2);
        long z5 = c1247t5.y().z();
        A5.e();
        C1335v5.H((C1335v5) A5.f8546l, z5);
        long y5 = c1247t5.y().y();
        A5.e();
        C1335v5.J((C1335v5) A5.f8546l, y5);
        return a2.b.a(((C1335v5) A5.b()).d());
    }

    public boolean b(C1247t5 c1247t5) {
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (f9507p) {
            try {
                if (!L.b0(new File(d(c1247t5.y().F()), "pcbc"), c1247t5.z().c())) {
                    f(4020, currentTimeMillis);
                    return false;
                }
                String e = e(c1247t5);
                SharedPreferences.Editor edit = ((SharedPreferences) this.f9510m).edit();
                edit.putString("LATMTD".concat(String.valueOf((String) this.f9511n)), e);
                boolean commit = edit.commit();
                if (commit) {
                    f(5015, currentTimeMillis);
                } else {
                    f(4021, currentTimeMillis);
                }
                return commit;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean c(C1247t5 c1247t5, C1110q c1110q) {
        boolean z5;
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (f9507p) {
            try {
                C1335v5 g = g(1);
                String F4 = c1247t5.y().F();
                if (g != null && g.F().equals(F4)) {
                    f(4014, currentTimeMillis);
                    return false;
                }
                long currentTimeMillis2 = System.currentTimeMillis();
                File d6 = d(F4);
                if (d6.exists()) {
                    String str = "1";
                    if (true != d6.isDirectory()) {
                        str = "0";
                    }
                    String str2 = "1";
                    if (true != d6.isFile()) {
                        str2 = "0";
                    }
                    ((Ds) this.f9512o).g(4023, currentTimeMillis2, "d:" + str + ",f:" + str2);
                    f(4015, currentTimeMillis2);
                } else if (!d6.mkdirs()) {
                    String str3 = "1";
                    if (true != d6.canWrite()) {
                        str3 = "0";
                    }
                    ((Ds) this.f9512o).g(4024, currentTimeMillis2, "cw:".concat(str3));
                    f(4015, currentTimeMillis2);
                    return false;
                }
                File d7 = d(F4);
                File file = new File(d7, "pcam.jar");
                File file2 = new File(d7, "pcbc");
                if (!L.b0(file, c1247t5.A().c())) {
                    f(4016, currentTimeMillis);
                    return false;
                }
                if (!L.b0(file2, c1247t5.z().c())) {
                    f(4017, currentTimeMillis);
                    return false;
                }
                if (c1110q != null) {
                    try {
                        z5 = C1110q.o(file);
                    } catch (GeneralSecurityException unused) {
                        z5 = false;
                    }
                    if (!z5) {
                        f(4018, currentTimeMillis);
                        L.W(d7);
                        return false;
                    }
                }
                String e = e(c1247t5);
                long currentTimeMillis3 = System.currentTimeMillis();
                String string = ((SharedPreferences) this.f9510m).getString("LATMTD".concat(String.valueOf((String) this.f9511n)), null);
                SharedPreferences.Editor edit = ((SharedPreferences) this.f9510m).edit();
                edit.putString("LATMTD".concat(String.valueOf((String) this.f9511n)), e);
                if (string != null) {
                    edit.putString("FBAMTD".concat(String.valueOf((String) this.f9511n)), string);
                }
                if (!edit.commit()) {
                    f(4019, currentTimeMillis3);
                    return false;
                }
                HashSet hashSet = new HashSet();
                C1335v5 g5 = g(1);
                if (g5 != null) {
                    hashSet.add(g5.F());
                }
                C1335v5 g6 = g(2);
                if (g6 != null) {
                    hashSet.add(g6.F());
                }
                for (File file3 : new File(((Context) this.f9509l).getDir("pccache", 0), (String) this.f9511n).listFiles()) {
                    if (!hashSet.contains(file3.getName())) {
                        L.W(file3);
                    }
                }
                f(5014, currentTimeMillis);
                return true;
            } finally {
            }
        }
    }

    public File d(String str) {
        return new File(new File(((Context) this.f9509l).getDir("pccache", 0), (String) this.f9511n), str);
    }

    public void f(int i6, long j6) {
        ((Ds) this.f9512o).e(i6, j6);
    }

    public C1335v5 g(int i6) {
        String string;
        CA b2;
        String str = (String) this.f9511n;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f9510m;
        if (i6 == 1) {
            string = sharedPreferences.getString("LATMTD".concat(String.valueOf(str)), null);
        } else {
            string = sharedPreferences.getString("FBAMTD".concat(String.valueOf(str)), null);
        }
        if (string != null) {
            long currentTimeMillis = System.currentTimeMillis();
            try {
                byte[] i7 = a2.b.i(string);
                C1208sA s4 = AbstractC1296uA.s(i7, 0, i7.length);
                if (this.f9508k) {
                    CA ca = CA.f7448a;
                    C0772iB c0772iB = C0772iB.f12463c;
                    b2 = CA.f7449b;
                } else {
                    b2 = CA.b();
                }
                return C1335v5.D(s4, b2);
            } catch (TA unused) {
            } catch (NullPointerException unused2) {
                f(2029, currentTimeMillis);
            } catch (RuntimeException unused3) {
                f(2032, currentTimeMillis);
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0837jr
    public Object k(Object obj) {
        int i6;
        long j6;
        int i7;
        M.f fVar = (M.f) this.f9509l;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        if (!((com.google.android.gms.ads.internal.util.H) ((Nm) fVar.f2089l).f6135k).r()) {
            EnumC1512z6 enumC1512z6 = (EnumC1512z6) this.f9512o;
            C1292u6 c1292u6 = (C1292u6) this.f9511n;
            ArrayList arrayList = (ArrayList) this.f9510m;
            boolean z5 = this.f9508k;
            Nm nm = (Nm) fVar.f2089l;
            SparseArray sparseArray = Nm.f9486r;
            C1380w6 M5 = C1424x6.M();
            M5.e();
            C1424x6.B((C1424x6) M5.f8546l, arrayList);
            int i8 = 1;
            if (Settings.Global.getInt(nm.f9487m.getContentResolver(), "airplane_mode_on", 0) != 0) {
                i6 = 2;
            } else {
                i6 = 1;
            }
            M5.e();
            C1424x6.E((C1424x6) M5.f8546l, i6);
            A1.r rVar = A1.r.f67A;
            int v5 = rVar.e.v(nm.f9487m, nm.f9489o);
            M5.e();
            C1424x6.F((C1424x6) M5.f8546l, v5);
            Km km = nm.f9490p;
            synchronized (km.f9102h) {
                j6 = km.f9099c;
            }
            M5.e();
            C1424x6.z((C1424x6) M5.f8546l, j6);
            long b2 = nm.f9490p.b();
            M5.e();
            C1424x6.A((C1424x6) M5.f8546l, b2);
            int a6 = nm.f9490p.a();
            M5.e();
            C1424x6.G((C1424x6) M5.f8546l, a6);
            M5.e();
            C1424x6.I((C1424x6) M5.f8546l, enumC1512z6);
            M5.e();
            C1424x6.C((C1424x6) M5.f8546l, c1292u6);
            int i9 = nm.f9491q;
            M5.e();
            C1424x6.H((C1424x6) M5.f8546l, i9);
            if (z5) {
                i7 = 2;
            } else {
                i7 = 1;
            }
            M5.e();
            C1424x6.y((C1424x6) M5.f8546l, i7);
            long d6 = nm.f9490p.d();
            M5.e();
            C1424x6.J((C1424x6) M5.f8546l, d6);
            rVar.f75j.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            M5.e();
            C1424x6.x((C1424x6) M5.f8546l, currentTimeMillis);
            if (Settings.Global.getInt(nm.f9487m.getContentResolver(), "wifi_on", 0) != 0) {
                i8 = 2;
            }
            M5.e();
            C1424x6.D((C1424x6) M5.f8546l, i8);
            byte[] d7 = ((C1424x6) M5.b()).d();
            sQLiteDatabase.execSQL("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = 'completed_requests'");
            if (!z5) {
                sQLiteDatabase.execSQL("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = 'failed_requests'");
            }
            K.C(sQLiteDatabase, ((Nm) fVar.f2089l).f9490p.d(), d7);
            return null;
        }
        return null;
    }

    public Ns(Context context, int i6, Ds ds, boolean z5) {
        this.f9508k = false;
        this.f9509l = context;
        this.f9511n = Integer.toString(i6 - 1);
        this.f9510m = context.getSharedPreferences("pcvmspf", 0);
        this.f9512o = ds;
        this.f9508k = z5;
    }

    public Ns(Context context, C0628f c0628f) {
        this.f9509l = context.getApplicationContext();
        this.f9510m = c0628f;
    }

    public Ns(Qr qr, Sr sr, Tr tr, Tr tr2, boolean z5) {
        this.f9511n = qr;
        this.f9512o = sr;
        this.f9509l = tr;
        this.f9510m = tr2;
        this.f9508k = z5;
    }

    public Ns(Context context) {
        this.f9509l = context;
        this.f9510m = UD.f10401c;
    }
}
