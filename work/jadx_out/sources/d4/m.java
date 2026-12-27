package d4;

import B3.t;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import b4.AbstractC0223b;
import c4.CallableC0231a;
import com.luutinhit.launcher6.RunnableC1674z;
import com.luutinhit.launcher6.f3;
import com.luutinhit.weather.model.openweathermodel.CurrentResponse;
import com.luutinhit.weather.model.openweathermodel.DailyResponse;
import com.luutinhit.weather.model.openweathermodel.HourlyResponse;
import com.luutinhit.weather.network.n;
import com.luutinhit.weather.network.o;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import m3.C1956d;
import o4.CallableC1990a;
import t4.AbstractC2142f;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: m, reason: collision with root package name */
    public static final m f21194m = new m();

    /* renamed from: a, reason: collision with root package name */
    public volatile com.luutinhit.weather.network.d f21195a = com.luutinhit.weather.network.d.f20909l;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f21196b = new Handler(Looper.getMainLooper());

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f21197c = new CopyOnWriteArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final Object f21198d = new Object();
    public boolean e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f21199f = false;
    public long g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f21200h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f21201i = "";

    /* renamed from: j, reason: collision with root package name */
    public long f21202j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f21203k = 0;

    /* renamed from: l, reason: collision with root package name */
    public volatile long f21204l = 0;

    public static String f(List list) {
        Address address;
        if (list != null && !list.isEmpty() && (address = (Address) list.get(0)) != null) {
            String locality = address.getLocality();
            String subAdminArea = address.getSubAdminArea();
            String adminArea = address.getAdminArea();
            if (TextUtils.isEmpty(locality)) {
                if (!TextUtils.isEmpty(subAdminArea)) {
                    locality = subAdminArea;
                } else {
                    locality = adminArea;
                }
            }
            if (!TextUtils.isEmpty(locality)) {
                return locality;
            }
            return null;
        }
        return null;
    }

    public final void a(String str, CurrentResponse currentResponse, HourlyResponse hourlyResponse, DailyResponse dailyResponse) {
        String name;
        if (currentResponse != null) {
            if (!TextUtils.isEmpty(str)) {
                name = str;
            } else {
                name = currentResponse.getName();
            }
            b(name, currentResponse, null);
        }
        Handler handler = this.f21196b;
        if (hourlyResponse != null) {
            handler.post(new t(this, str, hourlyResponse, 24));
        }
        if (dailyResponse != null) {
            handler.post(new t(this, str, dailyResponse, 22));
        }
    }

    public final void b(String str, CurrentResponse currentResponse, Throwable th) {
        this.f21196b.post(new RunnableC1674z(this, str, currentResponse, th, 5));
    }

    public final void c(o oVar, com.luutinhit.weather.network.m mVar) {
        this.f21196b.post(new t(25, mVar, oVar));
    }

    public final void d(Context context, o oVar) {
        com.luutinhit.weather.network.m x2 = n.x(context);
        if (x2.f20956b == null && x2.f20957c == null && x2.f20958d == null) {
            this.f21196b.post(new B3.l(19, oVar));
        } else {
            c(oVar, x2);
        }
    }

    public final void e(Context context, Throwable th) {
        com.luutinhit.weather.network.m x2 = n.x(context);
        DailyResponse dailyResponse = x2.f20958d;
        HourlyResponse hourlyResponse = x2.f20957c;
        CurrentResponse currentResponse = x2.f20956b;
        if (currentResponse == null && hourlyResponse == null && dailyResponse == null) {
            if (th == null) {
                th = new IllegalStateException("ConnectionFailed");
            }
            b(null, null, th);
            return;
        }
        a(x2.f20955a, currentResponse, hourlyResponse, dailyResponse);
    }

    /* JADX WARN: Code restructure failed: missing block: B:159:0x02bb, code lost:
    
        if (r0 == 401) goto L203;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02c2 A[Catch: all -> 0x029b, TryCatch #18 {all -> 0x029b, blocks: (B:165:0x0297, B:143:0x02c2, B:144:0x02c7, B:146:0x02cd, B:137:0x02a0, B:141:0x02ac, B:160:0x02bd), top: B:96:0x01f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02cd A[Catch: all -> 0x029b, TRY_LEAVE, TryCatch #18 {all -> 0x029b, blocks: (B:165:0x0297, B:143:0x02c2, B:144:0x02c7, B:146:0x02cd, B:137:0x02a0, B:141:0x02ac, B:160:0x02bd), top: B:96:0x01f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02fa A[Catch: all -> 0x02fe, TRY_LEAVE, TryCatch #20 {all -> 0x02fe, blocks: (B:177:0x02f1, B:179:0x02fa), top: B:176:0x02f1 }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x007b A[Catch: all -> 0x00a3, TryCatch #4 {all -> 0x00a3, blocks: (B:236:0x004c, B:238:0x0052, B:240:0x0063, B:244:0x007b, B:246:0x0083, B:248:0x0087, B:250:0x008b, B:253:0x0096, B:256:0x0094, B:12:0x00b1, B:13:0x00b7, B:33:0x00f3, B:35:0x00f9, B:37:0x0101, B:39:0x0105, B:43:0x0109, B:48:0x0120, B:86:0x01dc), top: B:235:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d6 A[Catch: all -> 0x01c1, TRY_LEAVE, TryCatch #1 {all -> 0x01c1, blocks: (B:199:0x01bb, B:81:0x01ca, B:85:0x01d6, B:194:0x01ec), top: B:59:0x0155 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f8 A[Catch: all -> 0x02df, TryCatch #21 {all -> 0x02df, blocks: (B:95:0x01f2, B:98:0x01f8, B:101:0x0206, B:103:0x0213), top: B:94:0x01f2 }] */
    /* JADX WARN: Type inference failed for: r14v0, types: [double] */
    /* JADX WARN: Type inference failed for: r20v0, types: [d4.m] */
    /* JADX WARN: Type inference failed for: r3v21, types: [long] */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(Context context, String str, double d6, double d7, boolean z5, boolean z6, String str2, String str3, int i6) {
        Context context2;
        boolean z7;
        Context context3;
        String str4;
        Context context4;
        Context context5;
        Context context6;
        boolean z8;
        String str5;
        b bVar;
        int i7;
        int i8;
        boolean z9;
        Context context7;
        Context context8;
        Context context9;
        boolean z10;
        String name;
        ?? r32;
        int i9;
        boolean z11;
        boolean z12;
        String name2;
        String str6 = "";
        try {
        } catch (Throwable th) {
            th = th;
            context2 = context;
        }
        if (!m(i6)) {
            h(i6);
            return;
        }
        ?? E5 = n.E(d6);
        double E6 = n.E(d7);
        String str7 = n.b(d6, d7) + "|" + str2 + "|" + str3;
        boolean z13 = true;
        if (!z5) {
            try {
                long l2 = n.l(context);
                str4 = str7;
                context4 = context;
                try {
                    if (n.t(context4, 1, str2, str3, l2, d6, d7) && n.t(context, 2, str2, str3, l2, d6, d7)) {
                        context6 = context;
                        if (n.t(context6, 3, str2, str3, l2, d6, d7)) {
                            z8 = true;
                            if (z8) {
                                com.luutinhit.weather.network.m x2 = n.x(context6);
                                if (x2.f20956b != null && x2.f20957c != null && x2.f20958d != null) {
                                    if (!TextUtils.isEmpty(str)) {
                                        str5 = str;
                                    } else {
                                        str5 = x2.f20955a;
                                    }
                                    a(str5, x2.f20956b, x2.f20957c, x2.f20958d);
                                    h(i6);
                                    return;
                                }
                            }
                        }
                    } else {
                        context6 = context;
                    }
                    z8 = false;
                    if (z8) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    context5 = context4;
                    str6 = str4;
                    context2 = context5;
                    z7 = false;
                    context3 = context2;
                    try {
                        th.getMessage();
                        if (m(i6)) {
                        }
                        if (z7) {
                        }
                        h(i6);
                    } catch (Throwable th3) {
                        if (z7 && !TextUtils.isEmpty(str6)) {
                            n.d(context3, str6);
                        }
                        h(i6);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                str4 = str7;
                context4 = context;
            }
        } else {
            str4 = str7;
            context6 = context;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (this.f21198d) {
            try {
                if (str4.equals(this.f21201i)) {
                    long j6 = elapsedRealtime - this.f21202j;
                    if (j6 >= 0) {
                        if (j6 < 5000) {
                            com.luutinhit.weather.network.m x5 = n.x(context6);
                            CurrentResponse currentResponse = x5.f20956b;
                            if (currentResponse == null) {
                                if (x5.f20957c == null) {
                                    if (x5.f20958d != null) {
                                    }
                                }
                            }
                            a(x5.f20955a, currentResponse, x5.f20957c, x5.f20958d);
                            h(i6);
                            return;
                        }
                    }
                }
                if (!n.M(context6, str4)) {
                    com.luutinhit.weather.network.m x6 = n.x(context6);
                    CurrentResponse currentResponse2 = x6.f20956b;
                    if (currentResponse2 != null || x6.f20957c != null || x6.f20958d != null) {
                        a(x6.f20955a, currentResponse2, x6.f20957c, x6.f20958d);
                    }
                    h(i6);
                    return;
                }
                try {
                    bVar = null;
                } catch (Throwable th5) {
                    th = th5;
                }
                if (AbstractC1725a.b(context6)) {
                    n.d(context6, str4);
                    e(context6, null);
                    h(i6);
                    return;
                }
                try {
                    AbstractC1725a.d(context6);
                    ?? currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis >= AbstractC1725a.f21118d) {
                        if (currentTimeMillis >= AbstractC1725a.e) {
                            i7 = 429;
                            try {
                                try {
                                    C1956d a6 = b4.c.a(E5, E6, str, z6);
                                    if (!m(i6)) {
                                        if (!TextUtils.isEmpty(str4)) {
                                            n.d(context6, str4);
                                        }
                                        h(i6);
                                        return;
                                    }
                                    if (!TextUtils.isEmpty(str)) {
                                        name2 = str;
                                    } else {
                                        name2 = ((CurrentResponse) a6.f22832l).getName();
                                    }
                                    i8 = 500;
                                    try {
                                        n.F(context6, name2, a6, str2, str3, d6, d7);
                                        String str8 = name2;
                                        try {
                                            n(str4);
                                            a(str8, (CurrentResponse) a6.f22832l, (HourlyResponse) a6.f22833m, (DailyResponse) a6.f22834n);
                                            h(i6);
                                            return;
                                        } catch (b e) {
                                            bVar = e;
                                            r32 = 0;
                                            bVar.getMessage();
                                            i9 = bVar.f21120k;
                                            if (i9 != 429) {
                                                z11 = true;
                                            } else {
                                                z11 = false;
                                            }
                                            if (!z11) {
                                                AbstractC1725a.f(context6);
                                                n.d(context6, str4);
                                                e(context6, bVar);
                                                h(i6);
                                                return;
                                            }
                                            if (i9 >= i8 && i9 < 600) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            if (z12) {
                                                AbstractC1725a.h(context6);
                                            }
                                            z9 = r32;
                                            context7 = r32;
                                            try {
                                                if (m(i6)) {
                                                }
                                                context7 = context6;
                                                if (z9) {
                                                }
                                                if (m(i6)) {
                                                }
                                                if (z9) {
                                                    n.d(context7, str4);
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                str6 = str4;
                                                z7 = z9;
                                                context3 = context7;
                                                th.getMessage();
                                                if (m(i6)) {
                                                }
                                                if (z7) {
                                                }
                                                h(i6);
                                            }
                                            h(i6);
                                        } catch (Throwable th7) {
                                            bVar = th7;
                                            r32 = 0;
                                            bVar.getMessage();
                                            z9 = r32;
                                            context7 = r32;
                                            if (m(i6)) {
                                            }
                                            context7 = context6;
                                            if (z9) {
                                            }
                                            if (m(i6)) {
                                            }
                                            if (z9) {
                                            }
                                            h(i6);
                                        }
                                    } catch (b e4) {
                                        e = e4;
                                        bVar = e;
                                        r32 = 1;
                                        bVar.getMessage();
                                        i9 = bVar.f21120k;
                                        if (i9 != 429) {
                                        }
                                        if (!z11) {
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        bVar = th;
                                        r32 = 1;
                                        bVar.getMessage();
                                        z9 = r32;
                                        context7 = r32;
                                        if (m(i6)) {
                                        }
                                        context7 = context6;
                                        if (z9) {
                                        }
                                        if (m(i6)) {
                                        }
                                        if (z9) {
                                        }
                                        h(i6);
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    context3 = context6;
                                    str6 = str4;
                                    z7 = E5;
                                    th.getMessage();
                                    if (m(i6)) {
                                        e(context3, th);
                                    }
                                    if (z7 && !TextUtils.isEmpty(str6)) {
                                        n.d(context3, str6);
                                    }
                                    h(i6);
                                }
                            } catch (b e6) {
                                e = e6;
                                i8 = 500;
                            } catch (Throwable th10) {
                                th = th10;
                                i8 = 500;
                            }
                        }
                    }
                    i7 = 429;
                    i8 = 500;
                    z9 = true;
                    context7 = currentTimeMillis;
                    try {
                        if (m(i6)) {
                            AbstractC1725a.d(context6);
                            if (System.currentTimeMillis() >= AbstractC1725a.f21118d) {
                                AbstractC1725a.d(context6);
                                long currentTimeMillis2 = System.currentTimeMillis();
                                if (currentTimeMillis2 >= AbstractC1725a.f21118d) {
                                    if (currentTimeMillis2 >= AbstractC1725a.f21119f) {
                                        try {
                                            C1956d a7 = AbstractC0223b.a(context6, d6, d7, z6, str3);
                                            if (!m(i6)) {
                                                if (z9 && !TextUtils.isEmpty(str4)) {
                                                    n.d(context6, str4);
                                                }
                                                h(i6);
                                                return;
                                            }
                                            if (!TextUtils.isEmpty(str)) {
                                                name = str;
                                            } else {
                                                name = ((CurrentResponse) a7.f22832l).getName();
                                            }
                                            n.F(context6, name, a7, str2, str3, d6, d7);
                                            String str9 = name;
                                            Context context10 = context6;
                                            try {
                                                n(str4);
                                                HourlyResponse hourlyResponse = (HourlyResponse) a7.f22833m;
                                                if (hourlyResponse == null) {
                                                    hourlyResponse = n.j(context10, str2, str3);
                                                }
                                                DailyResponse dailyResponse = (DailyResponse) a7.f22834n;
                                                if (dailyResponse == null) {
                                                    dailyResponse = n.i(context10, str2, str3);
                                                }
                                                a(str9, (CurrentResponse) a7.f22832l, hourlyResponse, dailyResponse);
                                                h(i6);
                                                return;
                                            } catch (b e7) {
                                                bVar = e7;
                                                z9 = false;
                                                context9 = context10;
                                                bVar.getMessage();
                                                int i10 = bVar.f21120k;
                                                if (i10 == i7) {
                                                    z10 = true;
                                                } else {
                                                    z10 = false;
                                                }
                                                if (z10) {
                                                    AbstractC1725a.f(context9);
                                                    context7 = context9;
                                                } else {
                                                    if (i10 < i8 || i10 >= 600) {
                                                        z13 = false;
                                                    }
                                                    if (!z13) {
                                                        context7 = context9;
                                                    }
                                                    AbstractC1725a.g(context9);
                                                    context7 = context9;
                                                }
                                                if (z9) {
                                                }
                                                if (m(i6)) {
                                                }
                                                if (z9) {
                                                }
                                                h(i6);
                                            } catch (Throwable th11) {
                                                bVar = th11;
                                                z9 = false;
                                                context8 = context10;
                                                bVar.getMessage();
                                                context7 = context8;
                                                if (z9) {
                                                }
                                                if (m(i6)) {
                                                }
                                                if (z9) {
                                                }
                                                h(i6);
                                            }
                                        } catch (b e8) {
                                            context9 = context6;
                                            bVar = e8;
                                        } catch (Throwable th12) {
                                            context8 = context6;
                                            bVar = th12;
                                        }
                                    }
                                }
                            }
                        }
                        context7 = context6;
                        if (z9) {
                            n.d(context7, str4);
                            z9 = false;
                        }
                        if (m(i6)) {
                            e(context7, bVar);
                        }
                        if (z9 && !TextUtils.isEmpty(str4)) {
                            n.d(context7, str4);
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        context7 = context6;
                    }
                } catch (Throwable th14) {
                    th = th14;
                    context3 = context6;
                    str6 = str4;
                    z7 = true;
                    th.getMessage();
                    if (m(i6)) {
                    }
                    if (z7) {
                        n.d(context3, str6);
                    }
                    h(i6);
                }
                h(i6);
            } catch (Throwable th15) {
                th = th15;
                context5 = context6;
                while (true) {
                    try {
                        try {
                            break;
                        } catch (Throwable th16) {
                            th = th16;
                            str6 = str4;
                            context2 = context5;
                            z7 = false;
                            context3 = context2;
                            th.getMessage();
                            if (m(i6)) {
                            }
                            if (z7) {
                            }
                            h(i6);
                        }
                    } catch (Throwable th17) {
                        th = th17;
                    }
                }
                throw th;
            }
        }
    }

    public final void h(int i6) {
        synchronized (this.f21198d) {
            try {
                if (i6 == this.f21203k) {
                    this.e = false;
                    this.f21199f = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(Context context, boolean z5, String str, String str2, int i6, com.luutinhit.weather.network.i iVar, boolean z6, boolean z7, o oVar) {
        String str3;
        Location d6;
        if (!m(i6)) {
            h(i6);
            return;
        }
        double[] n2 = n.n(context);
        char c6 = 2;
        if (n2 == null && (d6 = com.luutinhit.weather.network.j.d(context)) != null && (d6.getLatitude() != 0.0d || d6.getLongitude() != 0.0d)) {
            n2 = new double[]{d6.getLatitude(), d6.getLongitude()};
        }
        if (n2 != null) {
            if (z6) {
                j(context, n2[0], n2[1], z5, str, str2, i6, oVar);
                return;
            } else {
                p(context, n2[0], n2[1], z7, z5, str, str2, i6);
                return;
            }
        }
        com.luutinhit.weather.network.m x2 = n.x(context);
        DailyResponse dailyResponse = x2.f20958d;
        HourlyResponse hourlyResponse = x2.f20957c;
        CurrentResponse currentResponse = x2.f20956b;
        if (currentResponse == null && hourlyResponse == null && dailyResponse == null) {
            h(i6);
            if (iVar == com.luutinhit.weather.network.i.f20919k || iVar == com.luutinhit.weather.network.i.f20920l) {
                c6 = 4;
            }
            if (c6 != 1) {
                if (c6 != 2) {
                    if (c6 != 3) {
                        if (c6 != 4) {
                            if (c6 == 5) {
                                str3 = "Unknown";
                            } else {
                                throw null;
                            }
                        } else {
                            str3 = "NoLocationPermissionOrFunction";
                        }
                    } else {
                        str3 = "ParsingFailed";
                    }
                } else {
                    str3 = "NoLocationFound";
                }
            } else {
                str3 = "ConnectionFailed";
            }
            b(null, null, new IllegalStateException(str3));
            return;
        }
        if (oVar != null) {
            c(oVar, x2);
        } else {
            a(x2.f20955a, currentResponse, hourlyResponse, dailyResponse);
        }
        h(i6);
    }

    public final void j(Context context, double d6, double d7, boolean z5, String str, String str2, int i6, o oVar) {
        boolean z6;
        if (!m(i6)) {
            h(i6);
            return;
        }
        boolean w5 = n.w(context, d6, d7);
        boolean u4 = n.u(context, d6, d7);
        if (!w5 && u4 && n.t(context, 1, str, str2, 900000L, d6, d7) && n.t(context, 2, str, str2, 900000L, d6, d7) && n.t(context, 3, str, str2, 900000L, d6, d7)) {
            com.luutinhit.weather.network.m m5 = n.m(context);
            if (m5 == null) {
                m5 = n.x(context);
            }
            if (m5.f20956b != null && m5.f20957c != null && m5.f20958d != null) {
                synchronized (this.f21198d) {
                    z6 = this.f21199f;
                }
                if (z6) {
                    a(m5.f20955a, m5.f20956b, m5.f20957c, m5.f20958d);
                } else if (oVar != null) {
                    c(oVar, m5);
                }
                h(i6);
                return;
            }
        }
        p(context, d6, d7, true, z5, str, str2, i6);
    }

    public final boolean k() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f21197c;
        Iterator it = copyOnWriteArrayList.iterator();
        boolean z5 = false;
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference.get() == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                z5 = true;
            }
        }
        return z5;
    }

    public final boolean l(String str) {
        if (!this.e) {
            return false;
        }
        if (SystemClock.elapsedRealtime() - this.g >= 25000) {
            this.e = false;
            return false;
        }
        return str.equals(this.f21200h);
    }

    public final boolean m(int i6) {
        boolean z5;
        synchronized (this.f21198d) {
            if (i6 == this.f21203k) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        return z5;
    }

    public final void n(String str) {
        synchronized (this.f21198d) {
            this.f21201i = str;
            this.f21202j = SystemClock.elapsedRealtime();
        }
    }

    public final void o(o oVar) {
        if (oVar != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f21197c;
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                o oVar2 = (o) weakReference.get();
                if (oVar2 == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else if (oVar2 == oVar) {
                    return;
                }
            }
            copyOnWriteArrayList.add(new WeakReference(oVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(Context context, double d6, double d7, boolean z5, boolean z6, String str, String str2, int i6) {
        String str3;
        String str4;
        if (!m(i6)) {
            h(i6);
            return;
        }
        Object obj = n.f20967a;
        if (d6 != 0.0d || d7 != 0.0d) {
            SharedPreferences o5 = n.o(context.getApplicationContext());
            if (o5.getInt("cached_city_schema", 0) >= 2) {
                String string = o5.getString("cached_city", "");
                String string2 = o5.getString("cached_city_lang", "");
                str3 = str2;
                if (!TextUtils.isEmpty(string) && str3.equals(string2) && o5.contains("cached_city_lat") && o5.contains("cached_city_lon")) {
                    long j6 = o5.getLong("cached_city_lat", 0L);
                    long j7 = o5.getLong("cached_city_lon", 0L);
                    if (j6 != 0 || j7 != 0) {
                        double longBitsToDouble = Double.longBitsToDouble(j6);
                        double longBitsToDouble2 = Double.longBitsToDouble(j7);
                        if (longBitsToDouble != 0.0d || longBitsToDouble2 != 0.0d) {
                            float[] fArr = new float[1];
                            Location.distanceBetween(d6, d7, longBitsToDouble, longBitsToDouble2, fArr);
                            if (fArr[0] < 2000.0f) {
                                str4 = string;
                                if (!TextUtils.isEmpty(str4)) {
                                    g(context, str4, d6, d7, z5, z6, str, str3, i6);
                                    return;
                                }
                                try {
                                    if (!Geocoder.isPresent()) {
                                        g(context, null, d6, d7, z5, z6, str, str2, i6);
                                        return;
                                    }
                                    Geocoder geocoder = new Geocoder(context, Locale.getDefault());
                                    if (f3.f18256i) {
                                        Handler handler = this.f21196b;
                                        j jVar = new j(this, context, d6, d7, str2, z5, z6, str, i6);
                                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                                        t tVar = new t(26, atomicBoolean, jVar);
                                        handler.postDelayed(tVar, 4000L);
                                        try {
                                            geocoder.getFromLocation(d6, d7, 1, new l(handler, tVar, atomicBoolean, jVar));
                                            return;
                                        } catch (Throwable th) {
                                            handler.removeCallbacks(tVar);
                                            th.getMessage();
                                            if (atomicBoolean.compareAndSet(false, true)) {
                                                jVar.a(null);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    new CallableC1990a(new CallableC0231a(geocoder, d6, d7, 1)).T(AbstractC2142f.f24195b).R(new k(this, context, d6, d7, str2, z5, z6, str, i6));
                                    return;
                                } catch (Throwable th2) {
                                    th2.getMessage();
                                    g(context, null, d6, d7, z5, z6, str, str2, i6);
                                    return;
                                }
                            }
                        }
                    }
                }
                str4 = null;
                if (!TextUtils.isEmpty(str4)) {
                }
            }
        }
        str3 = str2;
        str4 = null;
        if (!TextUtils.isEmpty(str4)) {
        }
    }
}
