package com.luutinhit.launcher6;

import B1.C0031n;
import android.appwidget.AppWidgetProviderInfo;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.Pair;
import com.google.android.gms.internal.ads.Bl;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import s3.C2119h;

/* loaded from: classes.dex */
public class LauncherModel extends BroadcastReceiver implements com.luutinhit.launcher6.compat.i {

    /* renamed from: A, reason: collision with root package name */
    public static final HandlerThread f17119A;

    /* renamed from: B, reason: collision with root package name */
    public static final Handler f17120B;

    /* renamed from: C, reason: collision with root package name */
    public static final ArrayList f17121C;

    /* renamed from: D, reason: collision with root package name */
    public static final ArrayList f17122D;

    /* renamed from: E, reason: collision with root package name */
    public static final Object f17123E;

    /* renamed from: F, reason: collision with root package name */
    public static final w3.Q f17124F;

    /* renamed from: G, reason: collision with root package name */
    public static final ArrayList f17125G;

    /* renamed from: H, reason: collision with root package name */
    public static final ArrayList f17126H;

    /* renamed from: I, reason: collision with root package name */
    public static final w3.Q f17127I;

    /* renamed from: J, reason: collision with root package name */
    public static final ArrayList f17128J;

    /* renamed from: K, reason: collision with root package name */
    public static volatile Set f17129K;

    /* renamed from: L, reason: collision with root package name */
    public static final HashMap f17130L;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f17131k;

    /* renamed from: l, reason: collision with root package name */
    public final T1 f17132l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f17133m = new Object();

    /* renamed from: n, reason: collision with root package name */
    public final P2 f17134n;

    /* renamed from: o, reason: collision with root package name */
    public RunnableC1645r2 f17135o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f17136p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f17137q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f17138r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f17139s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f17140t;

    /* renamed from: u, reason: collision with root package name */
    public WeakReference f17141u;

    /* renamed from: v, reason: collision with root package name */
    public final C0031n f17142v;

    /* renamed from: w, reason: collision with root package name */
    public final C2119h f17143w;

    /* renamed from: x, reason: collision with root package name */
    public final X0 f17144x;

    /* renamed from: y, reason: collision with root package name */
    public final com.luutinhit.launcher6.compat.j f17145y;

    /* renamed from: z, reason: collision with root package name */
    public final com.luutinhit.launcher6.compat.r f17146z;

    /* loaded from: classes.dex */
    public class AppsAvailabilityCheck extends BroadcastReceiver {
        public AppsAvailabilityCheck() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Objects.toString(context);
            Objects.toString(intent);
            synchronized (LauncherModel.f17123E) {
                try {
                    LauncherModel.this.f17132l.getClass();
                    com.luutinhit.launcher6.compat.j c6 = com.luutinhit.launcher6.compat.j.c(T1.f17363i);
                    PackageManager packageManager = context.getPackageManager();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (Map.Entry entry : LauncherModel.f17130L.entrySet()) {
                        com.luutinhit.launcher6.compat.q qVar = (com.luutinhit.launcher6.compat.q) entry.getKey();
                        arrayList.clear();
                        arrayList2.clear();
                        Iterator it = ((HashSet) entry.getValue()).iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            if (!c6.f(str, qVar)) {
                                if (w3.j0.r(packageManager, str, 8192)) {
                                    arrayList2.add(str);
                                } else {
                                    Launcher.addDumpLog("LauncherModel", "Package not found: " + str, true);
                                    arrayList.add(str);
                                }
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            LauncherModel launcherModel = LauncherModel.this;
                            RunnableC1657u2 runnableC1657u2 = new RunnableC1657u2(launcherModel, 3, (String[]) arrayList.toArray(new String[0]), qVar);
                            launcherModel.getClass();
                            LauncherModel.h(runnableC1657u2);
                        }
                        if (!arrayList2.isEmpty()) {
                            LauncherModel launcherModel2 = LauncherModel.this;
                            RunnableC1657u2 runnableC1657u22 = new RunnableC1657u2(launcherModel2, 4, (String[]) arrayList2.toArray(new String[0]), qVar);
                            launcherModel2.getClass();
                            LauncherModel.h(runnableC1657u22);
                        }
                    }
                    LauncherModel.f17130L.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [w3.Q, android.util.LongSparseArray] */
    /* JADX WARN: Type inference failed for: r0v8, types: [w3.Q, android.util.LongSparseArray] */
    static {
        HandlerThread handlerThread = new HandlerThread("launcher-loader");
        f17119A = handlerThread;
        handlerThread.start();
        f17120B = new Handler(handlerThread.getLooper());
        f17121C = new ArrayList();
        f17122D = new ArrayList();
        f17123E = new Object();
        f17124F = new LongSparseArray();
        f17125G = new ArrayList();
        f17126H = new ArrayList();
        f17127I = new LongSparseArray();
        f17128J = new ArrayList();
        f17130L = new HashMap();
    }

    public LauncherModel(T1 t12, X0 x02) {
        P2 p22 = new P2();
        p22.f17276l = new LinkedList();
        Looper.myQueue();
        p22.f17277m = new HandlerC1551a0(p22);
        this.f17134n = p22;
        t12.getClass();
        Context context = T1.f17363i;
        String authority = Uri.parse(context.getString(R.string.old_launcher_provider_uri)).getAuthority();
        boolean z5 = false;
        ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.android.launcher2.settings", 0);
        ProviderInfo resolveContentProvider2 = context.getPackageManager().resolveContentProvider(authority, 0);
        if (resolveContentProvider != null && resolveContentProvider2 != null) {
            z5 = true;
        }
        this.f17131k = z5;
        this.f17132l = t12;
        C0031n c0031n = new C0031n(18);
        c0031n.f429l = new ArrayList(42);
        c0031n.f430m = new ArrayList(42);
        c0031n.f431n = new ArrayList();
        c0031n.f432o = new ArrayList();
        c0031n.f433p = x02;
        this.f17142v = c0031n;
        this.f17143w = new C2119h(context, x02);
        this.f17144x = x02;
        this.f17145y = com.luutinhit.launcher6.compat.j.c(context);
        this.f17146z = com.luutinhit.launcher6.compat.r.e(context);
    }

    public static void A(Runnable runnable) {
        Objects.toString(runnable);
        if (f17119A.getThreadId() == Process.myTid()) {
            runnable.run();
        } else {
            f17120B.post(runnable);
        }
    }

    public static boolean B(Intent intent, com.luutinhit.launcher6.compat.q qVar) {
        String uri;
        String uri2;
        Objects.toString(intent);
        Objects.toString(qVar);
        if (intent == null) {
            return false;
        }
        WeakReference weakReference = T1.f17362h;
        if (intent.getComponent() != null) {
            String packageName = intent.getComponent().getPackageName();
            if (intent.getPackage() != null) {
                uri = intent.toUri(0);
                uri2 = new Intent(intent).setPackage(null).toUri(0);
            } else {
                uri = new Intent(intent).setPackage(packageName).toUri(0);
                uri2 = intent.toUri(0);
            }
        } else {
            uri = intent.toUri(0);
            uri2 = intent.toUri(0);
        }
        synchronized (f17123E) {
            try {
                w3.Q q5 = f17124F;
                q5.getClass();
                int i6 = 0;
                while (i6 < q5.size()) {
                    int i7 = i6 + 1;
                    AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) q5.valueAt(i6);
                    if (abstractC1584i1 instanceof W2) {
                        W2 w22 = (W2) abstractC1584i1;
                        Intent intent2 = w22.f17438L;
                        if (intent2 == null) {
                            intent2 = w22.f17428B;
                        }
                        if (intent2 != null && w22.f18356A.equals(qVar)) {
                            if (intent2.filterEquals(intent)) {
                                return true;
                            }
                            intent2.setSourceBounds(intent.getSourceBounds());
                            String uri3 = intent2.toUri(0);
                            if (!uri.equals(uri3) && !uri2.equals(uri3)) {
                                if (Objects.equals(intent.getComponent(), intent2.getComponent()) && Integer.valueOf(intent.getFlags()).equals(Integer.valueOf(intent2.getFlags())) && Objects.equals(intent.getAction(), intent2.getAction()) && Objects.equals(intent.getCategories(), intent2.getCategories())) {
                                    return true;
                                }
                            }
                            return true;
                        }
                    }
                    i6 = i7;
                }
                return false;
            } finally {
            }
        }
    }

    public static void F(long j6, AbstractC1584i1 abstractC1584i1, StackTraceElement[] stackTraceElementArr) {
        Objects.toString(abstractC1584i1);
        synchronized (f17123E) {
            try {
                e(j6, abstractC1584i1, stackTraceElementArr);
                long j7 = abstractC1584i1.f18359m;
                if (j7 != -100 && j7 != -101 && !f17127I.e(j7)) {
                    abstractC1584i1.toString();
                }
                AbstractC1584i1 abstractC1584i12 = (AbstractC1584i1) f17124F.get(j6);
                if (abstractC1584i12 != null) {
                    long j8 = abstractC1584i12.f18359m;
                    if (j8 == -100 || j8 == -101) {
                        int i6 = abstractC1584i12.f18358l;
                        if (i6 == 0 || i6 == 1 || i6 == 2) {
                            ArrayList arrayList = f17125G;
                            if (!arrayList.contains(abstractC1584i12)) {
                                arrayList.add(abstractC1584i12);
                            }
                        }
                    }
                }
                f17125G.remove(abstractC1584i12);
            } finally {
            }
        }
    }

    public static void G(Context context, AbstractC1584i1 abstractC1584i1) {
        Objects.toString(context);
        Objects.toString(abstractC1584i1);
        ContentValues contentValues = new ContentValues();
        abstractC1584i1.d(context, contentValues);
        H(context, contentValues, abstractC1584i1);
    }

    public static void H(Context context, ContentValues contentValues, AbstractC1584i1 abstractC1584i1) {
        Objects.toString(context);
        Objects.toString(contentValues);
        Objects.toString(abstractC1584i1);
        long j6 = abstractC1584i1.f18357k;
        A(new Bl(context.getContentResolver(), AbstractC1677z2.a(j6), contentValues, abstractC1584i1, j6, new Throwable().getStackTrace(), 1));
    }

    public static void I(Context context, ArrayList arrayList) {
        Objects.toString(context);
        Objects.toString(arrayList);
        ArrayList arrayList2 = new ArrayList(arrayList);
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = B2.f16490a;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((Long) it.next()).longValue() < 0) {
                it.remove();
            }
        }
        A(new B3.g(uri, arrayList2, contentResolver, 15, false));
    }

    public static void a(Context context, String[] strArr, com.luutinhit.launcher6.compat.q qVar) {
        if (context != null && strArr != null && strArr.length != 0) {
            if (qVar == null || qVar.equals(com.luutinhit.launcher6.compat.q.b())) {
                w3.k0 k0Var = new w3.k0(context.getApplicationContext());
                boolean x2 = x(k0Var, "list_hidden_apps", strArr);
                boolean x5 = x(k0Var, "list_protected_apps", strArr);
                if (x2 || x5) {
                    f17129K = Launcher.getCombinedHiddenAndProtectedApps(k0Var);
                    AppSuggestionsWidget.Q0();
                }
            }
        }
    }

    public static void c(Context context, AbstractC1584i1 abstractC1584i1, long j6, long j7, int i6, int i7) {
        Objects.toString(context);
        Objects.toString(abstractC1584i1);
        abstractC1584i1.f18359m = j6;
        abstractC1584i1.f18361o = i6;
        abstractC1584i1.f18362p = i7;
        if ((context instanceof Launcher) && j7 < 0 && j6 == -101) {
            ((Launcher) context).getHotseat().getClass();
            abstractC1584i1.f18360n = i6;
        } else {
            abstractC1584i1.f18360n = j7;
        }
        ContentValues contentValues = new ContentValues();
        ContentResolver contentResolver = context.getContentResolver();
        abstractC1584i1.d(context, contentValues);
        long generateNewItemId = T1.e().f17150l.generateNewItemId();
        abstractC1584i1.f18357k = generateNewItemId;
        contentValues.put("_id", Long.valueOf(generateNewItemId));
        A(new F1.c(contentResolver, contentValues, abstractC1584i1, new Throwable().getStackTrace(), 14));
    }

    public static void d(Context context, AbstractC1584i1 abstractC1584i1, long j6, long j7, int i6, int i7) {
        Objects.toString(context);
        Objects.toString(abstractC1584i1);
        if (abstractC1584i1.f18359m == -1) {
            c(context, abstractC1584i1, j6, j7, i6, i7);
        } else {
            u(context, abstractC1584i1, j6, j7, i6, i7);
        }
    }

    public static void e(long j6, AbstractC1584i1 abstractC1584i1, StackTraceElement[] stackTraceElementArr) {
        String str;
        Objects.toString(abstractC1584i1);
        AbstractC1584i1 abstractC1584i12 = (AbstractC1584i1) f17124F.get(j6);
        if (abstractC1584i12 != null && abstractC1584i1 != abstractC1584i12) {
            if (abstractC1584i12 instanceof W2) {
                W2 w22 = (W2) abstractC1584i12;
                if (abstractC1584i1 instanceof W2) {
                    W2 w23 = (W2) abstractC1584i1;
                    if (w22.f18371y.toString().equals(w23.f18371y.toString()) && w22.f17428B.filterEquals(w23.f17428B) && w22.f18357k == w23.f18357k && w22.f18358l == w23.f18358l && w22.f18359m == w23.f18359m && w22.f18360n == w23.f18360n && w22.f18361o == w23.f18361o && w22.f18362p == w23.f18362p && w22.f18363q == w23.f18363q && w22.f18364r == w23.f18364r) {
                        return;
                    }
                }
            }
            StringBuilder sb = new StringBuilder("item: ");
            if (abstractC1584i1 != null) {
                str = abstractC1584i1.toString();
            } else {
                str = "null";
            }
            sb.append(str);
            sb.append("modelItem: ");
            sb.append(abstractC1584i12.toString());
            sb.append("Error: ItemInfo passed to checkItemInfo doesn't match original");
            RuntimeException runtimeException = new RuntimeException(sb.toString());
            if (stackTraceElementArr != null) {
                runtimeException.setStackTrace(stackTraceElementArr);
                throw runtimeException;
            }
            throw runtimeException;
        }
    }

    public static void f(Context context, AbstractC1584i1 abstractC1584i1) {
        Objects.toString(context);
        Objects.toString(abstractC1584i1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(abstractC1584i1);
        g(context, arrayList);
    }

    public static void g(Context context, ArrayList arrayList) {
        Objects.toString(context);
        Objects.toString(arrayList);
        A(new RunnableC1672y1(arrayList, context.getContentResolver(), 12, false));
    }

    public static void h(RunnableC1657u2 runnableC1657u2) {
        Objects.toString(runnableC1657u2);
        f17120B.post(runnableC1657u2);
    }

    public static ArrayList i(Iterable iterable, InterfaceC1630n2 interfaceC1630n2) {
        C1557b2 c1557b2;
        ComponentName componentName;
        Objects.toString(iterable);
        Objects.toString(interfaceC1630n2);
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) it.next();
            if (abstractC1584i1 instanceof W2) {
                W2 w22 = (W2) abstractC1584i1;
                ComponentName g = w22.g();
                if (g != null && interfaceC1630n2.g(null, w22, g)) {
                    hashSet.add(w22);
                }
            } else if (abstractC1584i1 instanceof P0) {
                P0 p02 = (P0) abstractC1584i1;
                if (p02.f17265B != null) {
                    int i6 = 0;
                    while (true) {
                        ArrayList arrayList = p02.f17265B;
                        if (i6 < arrayList.size()) {
                            W2 w23 = (W2) arrayList.get(i6);
                            ComponentName g5 = w23.g();
                            if (g5 != null && interfaceC1630n2.g(p02, w23, g5)) {
                                hashSet.add(w23);
                            }
                            i6++;
                        }
                    }
                }
            } else if ((abstractC1584i1 instanceof C1557b2) && (componentName = (c1557b2 = (C1557b2) abstractC1584i1).f17834C) != null && interfaceC1630n2.g(null, c1557b2, componentName)) {
                hashSet.add(c1557b2);
            }
        }
        return new ArrayList(hashSet);
    }

    public static boolean j(ArrayList arrayList, int[] iArr) {
        Objects.toString(arrayList);
        C1576g1 c1576g1 = T1.b().e;
        int i6 = c1576g1.f18280d;
        int i7 = c1576g1.f18279c;
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, i6, i7);
        if (arrayList != null) {
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) obj;
                int i9 = abstractC1584i1.f18361o;
                int i10 = abstractC1584i1.f18363q + i9;
                int i11 = abstractC1584i1.f18362p + abstractC1584i1.f18364r;
                while (i9 >= 0 && i9 < i10 && i9 < i6) {
                    for (int i12 = abstractC1584i1.f18362p; i12 >= 0 && i12 < i11 && i12 < i7; i12++) {
                        zArr[i9][i12] = true;
                    }
                    i9++;
                }
            }
        }
        Rect rect = f3.f18250a;
        int i13 = 0;
        while (true) {
            int i14 = i13 + 1;
            if (i14 > i7) {
                return false;
            }
            int i15 = 0;
            while (true) {
                int i16 = i15 + 1;
                if (i16 <= i6) {
                    boolean z5 = !zArr[i15][i13];
                    for (int i17 = i15; i17 < i16; i17++) {
                        for (int i18 = i13; i18 < i14; i18++) {
                            if (z5 && !zArr[i17][i18]) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (!z5) {
                                break;
                            }
                        }
                    }
                    if (z5) {
                        iArr[0] = i15;
                        iArr[1] = i13;
                        return true;
                    }
                    i15 = i16;
                }
            }
            i13 = i14;
        }
    }

    public static Pair k(Context context, ArrayList arrayList, ArrayList arrayList2) {
        boolean z5;
        long j6;
        boolean z6 = true;
        Objects.toString(context);
        Objects.toString(arrayList);
        Objects.toString(arrayList2);
        LongSparseArray longSparseArray = new LongSparseArray();
        WeakReference weakReference = T1.f17362h;
        synchronized (f17123E) {
            try {
                w3.Q q5 = f17124F;
                q5.getClass();
                z5 = false;
                int i6 = 0;
                while (i6 < q5.size()) {
                    int i7 = i6 + 1;
                    AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) q5.valueAt(i6);
                    if (abstractC1584i1.f18359m == -100) {
                        ArrayList arrayList3 = (ArrayList) longSparseArray.get(abstractC1584i1.f18360n);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            longSparseArray.put(abstractC1584i1.f18360n, arrayList3);
                        }
                        arrayList3.add(abstractC1584i1);
                    }
                    i6 = i7;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int[] iArr = new int[2];
        int size = arrayList.size();
        int i8 = !arrayList.isEmpty();
        if (i8 < size) {
            long longValue = ((Long) arrayList.get(i8)).longValue();
            z5 = j((ArrayList) longSparseArray.get(longValue), iArr);
            j6 = longValue;
        } else {
            j6 = 0;
        }
        if (!z5) {
            for (int i9 = 1; i9 < size; i9++) {
                j6 = ((Long) arrayList.get(i9)).longValue();
                if (j((ArrayList) longSparseArray.get(j6), iArr)) {
                    break;
                }
            }
        }
        z6 = z5;
        if (!z6) {
            j6 = T1.e().f17150l.y();
            arrayList.add(Long.valueOf(j6));
            arrayList2.add(Long.valueOf(j6));
            if (!j((ArrayList) longSparseArray.get(j6), iArr)) {
                throw new RuntimeException("Can't find space to add the item");
            }
        }
        return Pair.create(Long.valueOf(j6), iArr);
    }

    public static Intent n(String str) {
        return new Intent("android.intent.action.VIEW").setData(new Uri.Builder().scheme("market").authority("details").appendQueryParameter("id", str).build());
    }

    public static Intent p(Cursor cursor, Context context, Intent intent) {
        Objects.toString(cursor);
        Objects.toString(context);
        Objects.toString(intent);
        return n(intent.getComponent().getPackageName());
    }

    public static boolean r(AppWidgetProviderInfo appWidgetProviderInfo) {
        ComponentName componentName;
        Objects.toString(appWidgetProviderInfo);
        if (appWidgetProviderInfo != null && (componentName = appWidgetProviderInfo.provider) != null && componentName.getPackageName() != null) {
            return true;
        }
        return false;
    }

    public static ArrayList s(Context context) {
        Objects.toString(context);
        Cursor query = context.getContentResolver().query(B2.f16490a, null, null, null, "screenRank");
        ArrayList arrayList = new ArrayList();
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("_id");
            while (query.moveToNext()) {
                try {
                    arrayList.add(Long.valueOf(query.getLong(columnIndexOrThrow)));
                } catch (Exception e) {
                    Launcher.addDumpLog("LauncherModel", "Desktop items loading interrupted - invalid screens: " + e, true);
                }
            }
            query.close();
            return arrayList;
        } catch (Throwable th) {
            if (query != null) {
                query.close();
            }
            throw th;
        }
    }

    public static void t(Context context, AbstractC1584i1 abstractC1584i1, long j6, long j7, int i6, int i7, int i8, int i9) {
        Objects.toString(context);
        Objects.toString(abstractC1584i1);
        abstractC1584i1.f18359m = j6;
        abstractC1584i1.f18361o = i6;
        abstractC1584i1.f18362p = i7;
        abstractC1584i1.f18363q = i8;
        abstractC1584i1.f18364r = i9;
        if ((context instanceof Launcher) && j7 < 0 && j6 == -101) {
            ((Launcher) context).getHotseat().getClass();
            abstractC1584i1.f18360n = i6;
        } else {
            abstractC1584i1.f18360n = j7;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("container", Long.valueOf(abstractC1584i1.f18359m));
        contentValues.put("cellX", Integer.valueOf(abstractC1584i1.f18361o));
        contentValues.put("cellY", Integer.valueOf(abstractC1584i1.f18362p));
        contentValues.put("rank", Integer.valueOf(abstractC1584i1.f18367u));
        contentValues.put("spanX", Integer.valueOf(abstractC1584i1.f18363q));
        contentValues.put("spanY", Integer.valueOf(abstractC1584i1.f18364r));
        contentValues.put("screen", Long.valueOf(abstractC1584i1.f18360n));
        H(context, contentValues, abstractC1584i1);
    }

    public static void u(Context context, AbstractC1584i1 abstractC1584i1, long j6, long j7, int i6, int i7) {
        Objects.toString(context);
        Objects.toString(abstractC1584i1);
        abstractC1584i1.f18359m = j6;
        abstractC1584i1.f18361o = i6;
        abstractC1584i1.f18362p = i7;
        if ((context instanceof Launcher) && j7 < 0 && j6 == -101) {
            ((Launcher) context).getHotseat().getClass();
            abstractC1584i1.f18360n = i6;
        } else {
            abstractC1584i1.f18360n = j7;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("container", Long.valueOf(abstractC1584i1.f18359m));
        contentValues.put("cellX", Integer.valueOf(abstractC1584i1.f18361o));
        contentValues.put("cellY", Integer.valueOf(abstractC1584i1.f18362p));
        contentValues.put("rank", Integer.valueOf(abstractC1584i1.f18367u));
        contentValues.put("screen", Long.valueOf(abstractC1584i1.f18360n));
        H(context, contentValues, abstractC1584i1);
    }

    public static boolean w(w3.k0 k0Var, String str, PackageManager packageManager, HashSet hashSet) {
        String str2;
        ArrayList e = k0Var.e(str);
        if (!e.isEmpty()) {
            ArrayList arrayList = new ArrayList(e.size());
            boolean z5 = false;
            boolean z6 = false;
            for (int i6 = 0; i6 < e.size(); i6++) {
                String str3 = (String) e.get(i6);
                if (TextUtils.isEmpty(str3)) {
                    z6 = true;
                } else {
                    ComponentName unflattenFromString = ComponentName.unflattenFromString(str3);
                    if (unflattenFromString != null) {
                        str2 = unflattenFromString.getPackageName();
                    } else {
                        str2 = str3;
                    }
                    if (hashSet.contains(str2)) {
                        arrayList.add(str3);
                    } else {
                        try {
                            packageManager.getPackageInfo(str2, 0);
                            arrayList.add(str3);
                        } catch (PackageManager.NameNotFoundException unused) {
                            if (w3.j0.r(packageManager, str2, 8192)) {
                                arrayList.add(str3);
                            } else {
                                z5 = true;
                            }
                        } catch (Throwable unused2) {
                            arrayList.add(str3);
                        }
                    }
                }
            }
            if (z5 || (z6 && e.size() > 1)) {
                k0Var.j(str, arrayList);
                return true;
            }
        }
        return false;
    }

    public static boolean x(w3.k0 k0Var, String str, String[] strArr) {
        String str2;
        ArrayList e = k0Var.e(str);
        if (!e.isEmpty()) {
            ArrayList arrayList = new ArrayList(e.size());
            boolean z5 = false;
            boolean z6 = false;
            for (int i6 = 0; i6 < e.size(); i6++) {
                String str3 = (String) e.get(i6);
                if (TextUtils.isEmpty(str3)) {
                    z6 = true;
                } else {
                    ComponentName unflattenFromString = ComponentName.unflattenFromString(str3);
                    if (unflattenFromString != null) {
                        str2 = unflattenFromString.getPackageName();
                    } else {
                        str2 = str3;
                    }
                    int length = strArr.length;
                    int i7 = 0;
                    while (true) {
                        if (i7 < length) {
                            if (str2.equals(strArr[i7])) {
                                z5 = true;
                                break;
                            }
                            i7++;
                        } else {
                            arrayList.add(str3);
                            break;
                        }
                    }
                }
            }
            if (z5 || (z6 && e.size() > 1)) {
                k0Var.j(str, arrayList);
                return true;
            }
        }
        return false;
    }

    public final void C(int i6, int i7) {
        InstallShortcutReceiver.f17063c = true;
        synchronized (this.f17133m) {
            try {
                ArrayList arrayList = f17121C;
                synchronized (arrayList) {
                    arrayList.clear();
                }
                WeakReference weakReference = this.f17141u;
                if (weakReference != null && weakReference.get() != null) {
                    RunnableC1645r2 runnableC1645r2 = this.f17135o;
                    if (runnableC1645r2 != null) {
                        runnableC1645r2.m();
                    }
                    this.f17132l.getClass();
                    RunnableC1645r2 runnableC1645r22 = new RunnableC1645r2(this, T1.f17363i, i7);
                    this.f17135o = runnableC1645r22;
                    if (i6 != -1001 && this.f17139s && this.f17138r && !this.f17136p) {
                        runnableC1645r22.l(i6);
                    } else {
                        f17119A.setPriority(5);
                        f17120B.post(this.f17135o);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void D() {
        if (f17119A.getThreadId() != Process.myTid()) {
            ArrayList arrayList = f17121C;
            synchronized (arrayList) {
                arrayList.clear();
            }
            this.f17134n.a();
            E();
            return;
        }
        throw new RuntimeException("Expected unbindLauncherItemInfos() to be called from the main thread");
    }

    public final void E() {
        ArrayList arrayList;
        synchronized (f17123E) {
            arrayList = new ArrayList(f17125G);
            arrayList.addAll(f17126H);
        }
        z(new RunnableC1562d(9, arrayList));
    }

    public final void b(Context context, ArrayList arrayList) {
        Objects.toString(context);
        Objects.toString(arrayList);
        InterfaceC1597l2 m5 = m();
        if (arrayList.isEmpty()) {
            return;
        }
        A(new F1.c(this, arrayList, context, m5));
    }

    public final W2 l(Intent intent, com.luutinhit.launcher6.compat.q qVar, Context context, Cursor cursor, int i6, int i7, boolean z5) {
        Objects.toString(intent);
        Objects.toString(qVar);
        Objects.toString(context);
        Objects.toString(cursor);
        ComponentName component = intent.getComponent();
        if (component == null) {
            return null;
        }
        Intent intent2 = new Intent(intent.getAction(), (Uri) null);
        intent2.addCategory("android.intent.category.LAUNCHER");
        intent2.setComponent(component);
        com.luutinhit.launcher6.compat.f g = this.f17145y.g(intent2, qVar);
        if (g == null && !z5) {
            component.toString();
            return null;
        }
        W2 w22 = new W2();
        this.f17144x.A(w22, component, g, qVar, false, false);
        X0 x02 = this.f17144x;
        if (w22.f17433G == null) {
            w22.i(x02);
        }
        if (x02.g.get(qVar) == w22.f17433G && cursor != null) {
            Bitmap h6 = f3.h(cursor, i6, context);
            if (h6 == null) {
                h6 = x02.m(qVar);
            }
            w22.f17433G = h6;
        }
        if (g != null && w3.j0.t(g.a())) {
            w22.f17434H = 4;
        }
        if (TextUtils.isEmpty(w22.f18371y) && cursor != null) {
            w22.f18371y = f3.J(cursor.getString(i7));
        }
        if (w22.f18371y == null) {
            w22.f18371y = component.getClassName();
        }
        w22.f18358l = 0;
        w22.f18356A = qVar;
        w22.f18372z = this.f17146z.b(w22.f18371y, qVar);
        if (g != null) {
            w22.f17437K = C1558c.g(g);
        }
        return w22;
    }

    public final InterfaceC1597l2 m() {
        WeakReference weakReference = this.f17141u;
        if (weakReference != null) {
            return (InterfaceC1597l2) weakReference.get();
        }
        return null;
    }

    public final W2 o(Cursor cursor, int i6, Intent intent, int i7, int i8, D1.k kVar, Context context) {
        Objects.toString(cursor);
        Objects.toString(intent);
        Objects.toString(kVar);
        Objects.toString(context);
        W2 w22 = new W2();
        w22.f18356A = com.luutinhit.launcher6.compat.q.b();
        Bitmap a6 = kVar.a(cursor, w22, context);
        if (a6 == null) {
            this.f17144x.B(w22, intent, w22.f18356A, false);
        } else {
            w22.f17433G = a6;
        }
        if ((i7 & 1) != 0) {
            String string = cursor.getString(i6);
            if (!TextUtils.isEmpty(string)) {
                w22.f18371y = f3.J(string);
            }
        } else if ((i7 & 2) != 0) {
            if (TextUtils.isEmpty(w22.f18371y)) {
                w22.f18371y = f3.J(cursor.getString(i6));
            }
        } else {
            throw new InvalidParameterException(Up.j(i7, "Invalid restoreType "));
        }
        w22.f18372z = this.f17146z.b(w22.f18371y, w22.f18356A);
        w22.f18358l = i8;
        w22.f17438L = intent;
        w22.f17435I = i7;
        return w22;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        UserHandle userHandle;
        String[] strArr;
        ComponentName unflattenFromString;
        ComponentName unflattenFromString2;
        ComponentName unflattenFromString3;
        HashSet hashSet;
        ComponentName g;
        Objects.toString(context);
        Objects.toString(intent);
        if (intent != null) {
            String action = intent.getAction();
            if ("android.intent.action.LOCALE_CHANGED".equals(action)) {
                y(true);
                InterfaceC1597l2 m5 = m();
                if (m5 != null && !m5.setLoadOnResume()) {
                    C(-1001, 0);
                    return;
                }
                return;
            }
            if (!"android.intent.action.MANAGED_PROFILE_ADDED".equals(action) && !"android.intent.action.MANAGED_PROFILE_REMOVED".equals(action) && !"android.intent.action.PROFILE_ADDED".equals(action) && !"android.intent.action.PROFILE_REMOVED".equals(action)) {
                com.luutinhit.launcher6.compat.q qVar = null;
                HashSet hashSet2 = null;
                qVar = null;
                if (!"android.intent.action.MANAGED_PROFILE_AVAILABLE".equals(action) && !"android.intent.action.MANAGED_PROFILE_UNAVAILABLE".equals(action) && !"android.intent.action.PROFILE_AVAILABLE".equals(action) && !"android.intent.action.PROFILE_UNAVAILABLE".equals(action)) {
                    if ("com.luutinhit.launcherios.ACTION_HIDDEN_APPS_IN_WORKSPACE".equals(action)) {
                        com.luutinhit.launcher6.compat.q b2 = com.luutinhit.launcher6.compat.q.b();
                        String[] stringArrayExtra = intent.getStringArrayExtra("HIDDEN_APPS_UPDATED");
                        String[] stringArrayExtra2 = intent.getStringArrayExtra("HIDDEN_APPS_REMOVED");
                        if (stringArrayExtra != null) {
                            hashSet = new HashSet(Arrays.asList(stringArrayExtra));
                        } else {
                            hashSet = null;
                        }
                        if (stringArrayExtra2 != null) {
                            hashSet2 = new HashSet(Arrays.asList(stringArrayExtra2));
                        }
                        Objects.toString(hashSet);
                        Objects.toString(hashSet2);
                        Objects.toString(b2);
                        InterfaceC1597l2 m6 = m();
                        ArrayList arrayList = new ArrayList();
                        int i6 = 0;
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        synchronized (f17123E) {
                            try {
                                ArrayList arrayList4 = f17125G;
                                arrayList4.size();
                                ((ArrayList) this.f17142v.f429l).size();
                                int size = arrayList4.size();
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj = arrayList4.get(i7);
                                    i7++;
                                    AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) obj;
                                    Objects.toString(abstractC1584i1);
                                    if (abstractC1584i1 instanceof W2) {
                                        W2 w22 = (W2) abstractC1584i1;
                                        if (b2.equals(abstractC1584i1.f18356A) && abstractC1584i1.f18358l == 0 && (g = w22.g()) != null && hashSet2 != null && hashSet2.contains(g.flattenToString())) {
                                            w22.i(this.f17144x);
                                            arrayList3.add(w22);
                                        }
                                    }
                                }
                                ArrayList arrayList5 = (ArrayList) this.f17142v.f429l;
                                int size2 = arrayList5.size();
                                while (i6 < size2) {
                                    Object obj2 = arrayList5.get(i6);
                                    i6++;
                                    W2 i8 = ((C1558c) obj2).i();
                                    ComponentName g5 = i8.g();
                                    if (g5 != null && hashSet != null && hashSet.contains(g5.flattenToString())) {
                                        i8.i(this.f17144x);
                                        arrayList2.add(i8);
                                    }
                                }
                                this.f17142v.o(hashSet, b2, arrayList);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        arrayList2.size();
                        arrayList3.size();
                        if (!arrayList2.isEmpty() || !arrayList3.isEmpty()) {
                            this.f17134n.d(new R0.o((Object) this, (Object) m6, (Serializable) arrayList2, (Object) arrayList3, (Object) b2, 6));
                        }
                        if (!arrayList.isEmpty()) {
                            this.f17134n.d(new RunnableC1593k2(this, m6, arrayList, 0));
                            return;
                        }
                        return;
                    }
                    if ("com.luutinhit.launcherios.ACTION_RELOAD_ICON".equals(action)) {
                        String stringExtra = intent.getStringExtra("EXTRA_COMPONENT_NAME");
                        int intExtra = intent.getIntExtra("EXTRA_ICON_ID", 0);
                        String stringExtra2 = intent.getStringExtra("EXTRA_ICON_PATH");
                        if (!TextUtils.isEmpty(stringExtra2)) {
                            if (stringExtra != null && (unflattenFromString3 = ComponentName.unflattenFromString(stringExtra)) != null) {
                                h(new RunnableC1657u2(this, new String[]{unflattenFromString3.getPackageName()}, stringExtra, com.luutinhit.launcher6.compat.q.b(), 0, stringExtra2, 2));
                                return;
                            }
                        } else if (stringExtra != null && (unflattenFromString2 = ComponentName.unflattenFromString(stringExtra)) != null) {
                            h(new RunnableC1657u2(this, new String[]{unflattenFromString2.getPackageName()}, stringExtra, com.luutinhit.launcher6.compat.q.b(), intExtra, null, 1));
                            return;
                        }
                    } else if ("com.luutinhit.launcherios.ACTION_UPDATE_LABEL".equals(action)) {
                        String stringExtra3 = intent.getStringExtra("EXTRA_COMPONENT_NAME");
                        String stringExtra4 = intent.getStringExtra("EXTRA_APP_LABEL");
                        if (!TextUtils.isEmpty(stringExtra3) && !TextUtils.isEmpty(stringExtra4) && (unflattenFromString = ComponentName.unflattenFromString(stringExtra3)) != null) {
                            h(new RunnableC1657u2(this, new String[]{unflattenFromString.getPackageName()}, stringExtra3, com.luutinhit.launcher6.compat.q.b(), stringExtra4));
                            return;
                        }
                    } else if ("com.luutinhit.launcherios.ACTION_UPDATE_CATEGORY".equals(action)) {
                        String stringExtra5 = intent.getStringExtra("EXTRA_COMPONENT_NAME");
                        int intExtra2 = intent.getIntExtra("EXTRA_APP_CATEGORY", 0);
                        if (!TextUtils.isEmpty(stringExtra5) && intExtra2 >= 0) {
                            ComponentName unflattenFromString4 = ComponentName.unflattenFromString(stringExtra5);
                            if (unflattenFromString4 != null) {
                                strArr = new String[]{unflattenFromString4.getPackageName()};
                            } else {
                                strArr = new String[0];
                            }
                            h(new RunnableC1657u2(this, strArr, stringExtra5, com.luutinhit.launcher6.compat.q.b(), intExtra2, true));
                            return;
                        }
                    }
                    return;
                }
                if (f3.f18258k && (userHandle = (UserHandle) intent.getParcelableExtra("android.intent.extra.USER")) != null) {
                    qVar = com.luutinhit.launcher6.compat.q.a(userHandle);
                }
                if (qVar != null) {
                    h(new RunnableC1657u2(this, 7, new String[0], qVar));
                    return;
                }
                return;
            }
            com.luutinhit.launcher6.compat.r.e(context).a();
            y(true);
            InterfaceC1597l2 m7 = m();
            if (m7 != null && !m7.setLoadOnResume()) {
                C(-1001, 0);
            }
        }
    }

    public final W2 q(Cursor cursor, Context context, int i6, D1.k kVar) {
        Objects.toString(cursor);
        Objects.toString(context);
        Objects.toString(kVar);
        W2 w22 = new W2();
        w22.f18356A = com.luutinhit.launcher6.compat.q.b();
        w22.f18358l = 1;
        w22.f18371y = f3.J(cursor.getString(i6));
        Bitmap a6 = kVar.a(cursor, w22, context);
        if (a6 == null) {
            a6 = this.f17144x.m(w22.f18356A);
            w22.f17430D = true;
        }
        w22.f17433G = a6;
        return w22;
    }

    public final void v(HashSet hashSet, com.luutinhit.launcher6.compat.q qVar) {
        Throwable th;
        LauncherModel launcherModel;
        ComponentName g;
        Objects.toString(hashSet);
        Objects.toString(qVar);
        InterfaceC1597l2 m5 = m();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        synchronized (f17123E) {
            try {
                w3.Q q5 = f17124F;
                q5.getClass();
                int i6 = 0;
                while (i6 < q5.size()) {
                    int i7 = i6 + 1;
                    try {
                        AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) q5.valueAt(i6);
                        if (abstractC1584i1 instanceof W2) {
                            W2 w22 = (W2) abstractC1584i1;
                            if (qVar.equals(abstractC1584i1.f18356A) && abstractC1584i1.f18358l == 0 && (g = w22.g()) != null && hashSet.contains(g.getPackageName())) {
                                w22.i(this.f17144x);
                                arrayList2.add(w22);
                            }
                        }
                        i6 = i7;
                    } catch (Throwable th2) {
                        th = th2;
                        while (true) {
                            try {
                                break;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                            th = th3;
                        }
                        throw th;
                    }
                }
                this.f17142v.o(hashSet, qVar, arrayList);
                if (!arrayList2.isEmpty()) {
                    P2 p22 = this.f17134n;
                    F1.c cVar = new F1.c(this, m5, arrayList2, qVar, 10, false);
                    launcherModel = this;
                    p22.d(cVar);
                } else {
                    launcherModel = this;
                }
                if (!arrayList.isEmpty()) {
                    launcherModel.f17134n.d(new RunnableC1593k2(this, m5, arrayList, 1));
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    public final void y(boolean z5) {
        synchronized (this.f17133m) {
            try {
                RunnableC1645r2 runnableC1645r2 = this.f17135o;
                if (runnableC1645r2 != null) {
                    runnableC1645r2.m();
                }
                if (z5) {
                    this.f17139s = false;
                }
                this.f17138r = false;
                this.f17140t = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(Runnable runnable) {
        Objects.toString(runnable);
        if (f17119A.getThreadId() == Process.myTid()) {
            this.f17134n.d(runnable);
        } else {
            runnable.run();
        }
    }
}
