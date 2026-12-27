package s3;

import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.ContentProviderOperation;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.database.Cursor;
import android.graphics.Point;
import android.net.Uri;
import android.text.TextUtils;
import android.util.LongSparseArray;
import com.google.android.gms.internal.ads.Up;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.AbstractC1677z2;
import com.luutinhit.launcher6.B2;
import com.luutinhit.launcher6.C1561c2;
import com.luutinhit.launcher6.C1576g1;
import com.luutinhit.launcher6.LauncherModel;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.compat.j;
import com.luutinhit.launcher6.f3;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: s3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2116e {

    /* renamed from: q, reason: collision with root package name */
    public static final boolean f24041q = f3.f18254f;

    /* renamed from: a, reason: collision with root package name */
    public final Context f24042a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f24043b;

    /* renamed from: c, reason: collision with root package name */
    public final ContentValues f24044c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f24045d;
    public final ArrayList e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f24046f;
    public final HashSet g;

    /* renamed from: h, reason: collision with root package name */
    public final int f24047h;

    /* renamed from: i, reason: collision with root package name */
    public final int f24048i;

    /* renamed from: j, reason: collision with root package name */
    public final int f24049j;

    /* renamed from: k, reason: collision with root package name */
    public final int f24050k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f24051l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f24052m;

    /* renamed from: n, reason: collision with root package name */
    public final int f24053n;

    /* renamed from: o, reason: collision with root package name */
    public final int f24054o;

    /* renamed from: p, reason: collision with root package name */
    public final int f24055p;

    public C2116e(Context context, C1576g1 c1576g1, HashSet hashSet, HashMap hashMap, Point point, Point point2) {
        HashMap hashMap2 = new HashMap();
        this.f24043b = hashMap2;
        this.f24044c = new ContentValues();
        this.f24045d = new ArrayList();
        this.e = new ArrayList();
        this.f24046f = new ArrayList();
        this.f24042a = context;
        this.g = hashSet;
        hashMap2.putAll(hashMap);
        int i6 = point.x;
        this.f24047h = i6;
        int i7 = point.y;
        this.f24048i = i7;
        int i8 = point2.x;
        this.f24049j = i8;
        int i9 = point2.y;
        this.f24050k = i9;
        this.f24051l = i8 < i6;
        this.f24052m = i9 < i7;
        this.f24055p = -1;
        this.f24054o = -1;
        this.f24053n = -1;
    }

    public static boolean a(C2116e c2116e, boolean[][] zArr, int i6, int i7, int i8, int i9) {
        if (i6 + i8 <= c2116e.f24049j && i7 + i9 <= c2116e.f24050k) {
            for (int i10 = 0; i10 < i8; i10++) {
                for (int i11 = 0; i11 < i9; i11++) {
                    if (!zArr[i10 + i6][i11 + i7]) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [s3.c, com.luutinhit.launcher6.i1, java.lang.Object] */
    public static ArrayList c(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            C2114c c2114c = (C2114c) obj;
            c2114c.getClass();
            ?? abstractC1584i1 = new AbstractC1584i1();
            abstractC1584i1.a(c2114c);
            abstractC1584i1.f24035B = c2114c.f24035B;
            abstractC1584i1.f18365s = c2114c.f18365s;
            abstractC1584i1.f18366t = c2114c.f18366t;
            arrayList2.add(abstractC1584i1);
        }
        return arrayList2;
    }

    public static String e(int i6, int i7) {
        Locale locale = Locale.ENGLISH;
        return i6 + "," + i7;
    }

    public static void f(boolean[][] zArr, C2114c c2114c, boolean z5) {
        for (int i6 = c2114c.f18361o; i6 < c2114c.f18361o + c2114c.f18363q; i6++) {
            for (int i7 = c2114c.f18362p; i7 < c2114c.f18362p + c2114c.f18364r; i7++) {
                zArr[i6][i7] = z5;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00bc A[Catch: all -> 0x005f, Exception -> 0x0062, TryCatch #1 {Exception -> 0x0062, blocks: (B:9:0x003c, B:10:0x004d, B:12:0x0053, B:14:0x0066, B:16:0x0083, B:20:0x00a5, B:23:0x00bc, B:26:0x0114, B:57:0x008c), top: B:8:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01ac A[Catch: all -> 0x005f, Exception -> 0x01fa, TryCatch #0 {Exception -> 0x01fa, blocks: (B:28:0x0123, B:29:0x012d, B:31:0x0133, B:35:0x0153, B:39:0x017d, B:43:0x01ac, B:46:0x01c4, B:47:0x01cb, B:51:0x0185, B:52:0x01a5), top: B:21:0x00ba }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean g(Context context) {
        boolean h6;
        Point point;
        Point j6;
        boolean z5;
        SharedPreferences u4 = f3.u(context);
        C1576g1 c1576g1 = T1.b().e;
        String e = e(c1576g1.f18280d, c1576g1.f18279c);
        String e4 = e(c1576g1.f18285k, c1576g1.f18286l);
        if (e.equals(u4.getString("migration_src_workspace_size", "")) && e4.equals(u4.getString("migration_src_hotseat_size", ""))) {
            return true;
        }
        System.currentTimeMillis();
        try {
            try {
                HashSet hashSet = new HashSet();
                Iterator<PackageInfo> it = context.getPackageManager().getInstalledPackages(0).iterator();
                while (it.hasNext()) {
                    hashSet.add(it.next().packageName);
                }
                hashSet.addAll(j.d(context).j().keySet());
                Point j7 = j(u4.getString("migration_src_hotseat_size", e4));
                try {
                    if (j7.x == c1576g1.f18285k && j7.y == c1576g1.f18286l) {
                        h6 = false;
                        point = new Point(c1576g1.f18280d, c1576g1.f18279c);
                        j6 = j(u4.getString("migration_src_workspace_size", e));
                        if (point.equals(j6)) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(new Point(3, 2));
                            arrayList.add(new Point(3, 3));
                            arrayList.add(new Point(4, 3));
                            arrayList.add(new Point(4, 4));
                            arrayList.add(new Point(5, 5));
                            arrayList.add(new Point(6, 5));
                            arrayList.add(new Point(6, 6));
                            arrayList.add(new Point(7, 7));
                            int indexOf = arrayList.indexOf(j6);
                            int indexOf2 = arrayList.indexOf(point);
                            if (indexOf > -1 && indexOf2 > -1) {
                                HashMap hashMap = new HashMap();
                                Context context2 = context;
                                Iterator<String> it2 = context2.getSharedPreferences("com.luutinhit.launcher6.prefs", 0).getStringSet("migration_widget_min_size", Collections.EMPTY_SET).iterator();
                                while (it2.hasNext()) {
                                    String[] split = it2.next().split("#");
                                    hashMap.put(split[0], j(split[1]));
                                }
                                z5 = true;
                                int i6 = indexOf;
                                while (indexOf2 < i6) {
                                    Point point2 = (Point) arrayList.get(i6 - 1);
                                    int i7 = indexOf2;
                                    HashMap hashMap2 = hashMap;
                                    ArrayList arrayList2 = arrayList;
                                    if (new C2116e(context2, T1.b().e, hashSet, hashMap2, (Point) arrayList.get(i6), point2).i()) {
                                        h6 = true;
                                    }
                                    i6--;
                                    context2 = context;
                                    arrayList = arrayList2;
                                    hashMap = hashMap2;
                                    indexOf2 = i7;
                                }
                            } else {
                                throw new Exception("Unable to migrate grid size from " + j6 + " to " + point);
                            }
                        } else {
                            z5 = true;
                        }
                        if (h6) {
                            Cursor query = context.getContentResolver().query(AbstractC1677z2.f19645a, null, null, null, null);
                            boolean moveToNext = query.moveToNext();
                            query.close();
                            if (!moveToNext) {
                                throw new Exception("Removed every thing during grid resize");
                            }
                        }
                        return z5;
                    }
                    if (point.equals(j6)) {
                    }
                    if (h6) {
                    }
                    return z5;
                } catch (Exception unused) {
                    System.currentTimeMillis();
                    u4.edit().putString("migration_src_workspace_size", e).putString("migration_src_hotseat_size", e4).remove("migration_widget_min_size").apply();
                    return false;
                }
                h6 = new C2116e(context, T1.b().e, hashSet, j7.x, c1576g1.f18285k, c1576g1.f18286l).h();
                point = new Point(c1576g1.f18280d, c1576g1.f18279c);
                j6 = j(u4.getString("migration_src_workspace_size", e));
            } catch (Exception unused2) {
            }
        } finally {
            System.currentTimeMillis();
            u4.edit().putString("migration_src_workspace_size", e).putString("migration_src_hotseat_size", e4).remove("migration_widget_min_size").apply();
        }
    }

    public static Point j(String str) {
        String[] split = str.split(",");
        return new Point(Integer.parseInt(split[0]), Integer.parseInt(split[1]));
    }

    public final boolean b() {
        ArrayList<ContentProviderOperation> arrayList = this.e;
        boolean isEmpty = arrayList.isEmpty();
        Context context = this.f24042a;
        if (!isEmpty) {
            context.getContentResolver().applyBatch("com.luutinhit.launcherios.settings", arrayList);
        }
        ArrayList arrayList2 = this.f24045d;
        if (!arrayList2.isEmpty()) {
            TextUtils.join(", ", arrayList2);
            context.getContentResolver().delete(AbstractC1677z2.f19645a, f3.e(arrayList2), null);
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            return false;
        }
        return true;
    }

    public final int d(long j6) {
        Cursor query = this.f24042a.getContentResolver().query(AbstractC1677z2.f19645a, new String[]{"_id", "intent"}, Up.m("container = ", j6), null, null, null);
        int i6 = 0;
        while (query.moveToNext()) {
            try {
                l(query.getString(1));
                i6++;
            } catch (Exception unused) {
                this.f24045d.add(Long.valueOf(query.getLong(0)));
            }
        }
        query.close();
        return i6;
    }

    /* JADX WARN: Type inference failed for: r6v6, types: [s3.c, com.luutinhit.launcher6.i1, java.lang.Object] */
    public final boolean h() {
        float f6;
        Cursor query = this.f24042a.getContentResolver().query(AbstractC1677z2.f19645a, new String[]{"_id", "itemType", "intent", "screen"}, "container = -101", null, null, null);
        int columnIndexOrThrow = query.getColumnIndexOrThrow("_id");
        int columnIndexOrThrow2 = query.getColumnIndexOrThrow("itemType");
        int columnIndexOrThrow3 = query.getColumnIndexOrThrow("intent");
        int columnIndexOrThrow4 = query.getColumnIndexOrThrow("screen");
        ArrayList arrayList = new ArrayList();
        while (true) {
            boolean moveToNext = query.moveToNext();
            ArrayList arrayList2 = this.f24045d;
            if (moveToNext) {
                ?? abstractC1584i1 = new AbstractC1584i1();
                abstractC1584i1.f18357k = query.getLong(columnIndexOrThrow);
                abstractC1584i1.f18358l = query.getInt(columnIndexOrThrow2);
                long j6 = query.getLong(columnIndexOrThrow4);
                abstractC1584i1.f18360n = j6;
                if (j6 >= this.f24053n) {
                    arrayList2.add(Long.valueOf(abstractC1584i1.f18357k));
                } else {
                    try {
                        int i6 = abstractC1584i1.f18358l;
                        if (i6 != 0 && i6 != 1) {
                            if (i6 == 2) {
                                int d6 = d(abstractC1584i1.f18357k);
                                if (d6 != 0) {
                                    abstractC1584i1.f24035B = d6 * 0.5f;
                                } else {
                                    throw new Exception("Folder is empty");
                                }
                            } else {
                                throw new Exception("Invalid item type");
                            }
                        } else {
                            l(query.getString(columnIndexOrThrow3));
                            if (abstractC1584i1.f18358l == 1) {
                                f6 = 1.0f;
                            } else {
                                f6 = 0.8f;
                            }
                            abstractC1584i1.f24035B = f6;
                        }
                        arrayList.add(abstractC1584i1);
                    } catch (Exception unused) {
                        arrayList2.add(Long.valueOf(abstractC1584i1.f18357k));
                    }
                }
            } else {
                query.close();
                int i7 = this.f24054o - 1;
                while (true) {
                    int i8 = 0;
                    if (arrayList.size() <= i7) {
                        break;
                    }
                    C2114c c2114c = (C2114c) arrayList.get(arrayList.size() / 2);
                    int size = arrayList.size();
                    while (i8 < size) {
                        Object obj = arrayList.get(i8);
                        i8++;
                        C2114c c2114c2 = (C2114c) obj;
                        if (c2114c2.f24035B < c2114c.f24035B) {
                            c2114c = c2114c2;
                        }
                    }
                    arrayList2.add(Long.valueOf(c2114c.f18357k));
                    arrayList.remove(c2114c);
                }
                int size2 = arrayList.size();
                int i9 = 0;
                int i10 = 0;
                while (i10 < size2) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    C2114c c2114c3 = (C2114c) obj2;
                    long j7 = i9;
                    if (c2114c3.f18360n != j7) {
                        c2114c3.f18360n = j7;
                        c2114c3.f18361o = i9;
                        c2114c3.f18362p = 0;
                        k(c2114c3);
                    }
                    int i11 = i9 + 1;
                    if (i11 == this.f24055p) {
                        i9 += 2;
                    } else {
                        i9 = i11;
                    }
                }
                return b();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x018c, code lost:
    
        throw new java.lang.Exception("Widget can't be resized down to fit the grid");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v17, types: [s3.c, com.luutinhit.launcher6.i1, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i() {
        int i6;
        int i7;
        Class cls;
        char c6;
        boolean z5;
        int i8;
        int i9;
        int i10;
        int i11;
        float f6;
        int i12;
        int i13;
        Point point;
        int i14 = 1;
        Context context = this.f24042a;
        ArrayList s4 = LauncherModel.s(context);
        if (!s4.isEmpty()) {
            int size = s4.size();
            int i15 = 0;
            loop0: while (true) {
                ArrayList arrayList = this.f24046f;
                Class cls2 = Boolean.TYPE;
                int i16 = this.f24049j;
                int i17 = this.f24050k;
                if (i15 < size) {
                    Object obj = s4.get(i15);
                    int i18 = i15 + i14;
                    Long l2 = (Long) obj;
                    Class cls3 = cls2;
                    long longValue = l2.longValue();
                    Cursor query = context.getContentResolver().query(AbstractC1677z2.f19645a, new String[]{"_id", "itemType", "cellX", "cellY", "spanX", "spanY", "intent", "appWidgetProvider", "appWidgetId"}, Up.m("container = -100 AND screen = ", longValue), null, null, null);
                    int columnIndexOrThrow = query.getColumnIndexOrThrow("_id");
                    char c7 = 0;
                    int columnIndexOrThrow2 = query.getColumnIndexOrThrow("itemType");
                    int columnIndexOrThrow3 = query.getColumnIndexOrThrow("cellX");
                    int columnIndexOrThrow4 = query.getColumnIndexOrThrow("cellY");
                    Context context2 = context;
                    int columnIndexOrThrow5 = query.getColumnIndexOrThrow("spanX");
                    int i19 = size;
                    int columnIndexOrThrow6 = query.getColumnIndexOrThrow("spanY");
                    int columnIndexOrThrow7 = query.getColumnIndexOrThrow("intent");
                    int columnIndexOrThrow8 = query.getColumnIndexOrThrow("appWidgetProvider");
                    ArrayList arrayList2 = s4;
                    int columnIndexOrThrow9 = query.getColumnIndexOrThrow("appWidgetId");
                    ArrayList arrayList3 = new ArrayList();
                    while (query.moveToNext()) {
                        ArrayList arrayList4 = arrayList3;
                        ?? abstractC1584i1 = new AbstractC1584i1();
                        int i20 = i16;
                        int i21 = i17;
                        abstractC1584i1.f18357k = query.getLong(columnIndexOrThrow);
                        abstractC1584i1.f18358l = query.getInt(columnIndexOrThrow2);
                        abstractC1584i1.f18361o = query.getInt(columnIndexOrThrow3);
                        abstractC1584i1.f18362p = query.getInt(columnIndexOrThrow4);
                        abstractC1584i1.f18363q = query.getInt(columnIndexOrThrow5);
                        abstractC1584i1.f18364r = query.getInt(columnIndexOrThrow6);
                        abstractC1584i1.f18360n = longValue;
                        try {
                            int i22 = abstractC1584i1.f18358l;
                            if (i22 != 0 && i22 != 1) {
                                if (i22 != 2) {
                                    try {
                                        if (i22 == 4) {
                                            String string = query.getString(columnIndexOrThrow8);
                                            i7 = columnIndexOrThrow2;
                                            try {
                                                if (this.g.contains(ComponentName.unflattenFromString(string).getPackageName())) {
                                                    try {
                                                        abstractC1584i1.f24035B = Math.max(2.0f, abstractC1584i1.f18363q * 0.6f * abstractC1584i1.f18364r);
                                                        C1561c2 g = com.luutinhit.launcher6.compat.c.f(context2).g(query.getInt(columnIndexOrThrow9));
                                                        if (g == null) {
                                                            point = (Point) this.f24043b.get(string);
                                                            i6 = columnIndexOrThrow3;
                                                        } else {
                                                            try {
                                                                int i23 = ((AppWidgetProviderInfo) g).resizeMode;
                                                                if ((i23 & 1) != 0) {
                                                                    i6 = columnIndexOrThrow3;
                                                                    try {
                                                                        i12 = g.f17852n;
                                                                    } catch (Exception unused) {
                                                                        columnIndexOrThrow3 = i20;
                                                                        i22 = i21;
                                                                        i20 = columnIndexOrThrow3;
                                                                        this.f24045d.add(Long.valueOf(abstractC1584i1.f18357k));
                                                                        i17 = i22;
                                                                        arrayList3 = arrayList4;
                                                                        i16 = i20;
                                                                        columnIndexOrThrow2 = i7;
                                                                        columnIndexOrThrow3 = i6;
                                                                    }
                                                                } else {
                                                                    i6 = columnIndexOrThrow3;
                                                                    i12 = -1;
                                                                }
                                                                if ((i23 & 2) != 0) {
                                                                    i13 = g.f17853o;
                                                                } else {
                                                                    i13 = -1;
                                                                }
                                                                point = new Point(i12, i13);
                                                            } catch (Exception unused2) {
                                                                i6 = columnIndexOrThrow3;
                                                            }
                                                        }
                                                        if (point != null) {
                                                            try {
                                                                int i24 = point.x;
                                                                if (i24 <= 0) {
                                                                    i24 = abstractC1584i1.f18363q;
                                                                }
                                                                abstractC1584i1.f18365s = i24;
                                                                int i25 = point.y;
                                                                if (i25 <= 0) {
                                                                    i25 = abstractC1584i1.f18364r;
                                                                }
                                                                abstractC1584i1.f18366t = i25;
                                                            } catch (Exception unused3) {
                                                                i22 = i21;
                                                                this.f24045d.add(Long.valueOf(abstractC1584i1.f18357k));
                                                                i17 = i22;
                                                                arrayList3 = arrayList4;
                                                                i16 = i20;
                                                                columnIndexOrThrow2 = i7;
                                                                columnIndexOrThrow3 = i6;
                                                            }
                                                        } else {
                                                            abstractC1584i1.f18366t = 2;
                                                            abstractC1584i1.f18365s = 2;
                                                        }
                                                        columnIndexOrThrow3 = i20;
                                                        if (abstractC1584i1.f18365s > columnIndexOrThrow3) {
                                                            break loop0;
                                                        }
                                                        try {
                                                            i22 = i21;
                                                            if (abstractC1584i1.f18366t > i22) {
                                                                break loop0;
                                                            }
                                                            i20 = columnIndexOrThrow3;
                                                        } catch (Exception unused4) {
                                                            i22 = i21;
                                                            i20 = columnIndexOrThrow3;
                                                            this.f24045d.add(Long.valueOf(abstractC1584i1.f18357k));
                                                            i17 = i22;
                                                            arrayList3 = arrayList4;
                                                            i16 = i20;
                                                            columnIndexOrThrow2 = i7;
                                                            columnIndexOrThrow3 = i6;
                                                        }
                                                    } catch (Exception unused5) {
                                                        i6 = columnIndexOrThrow3;
                                                        i22 = i21;
                                                        this.f24045d.add(Long.valueOf(abstractC1584i1.f18357k));
                                                        i17 = i22;
                                                        arrayList3 = arrayList4;
                                                        i16 = i20;
                                                        columnIndexOrThrow2 = i7;
                                                        columnIndexOrThrow3 = i6;
                                                    }
                                                } else {
                                                    throw new Exception("Package not available");
                                                }
                                            } catch (Exception unused6) {
                                                i6 = columnIndexOrThrow3;
                                            }
                                        } else {
                                            throw new Exception("Invalid item type");
                                        }
                                    } catch (Exception unused7) {
                                    }
                                } else {
                                    i7 = columnIndexOrThrow2;
                                    i6 = columnIndexOrThrow3;
                                    i22 = i21;
                                    try {
                                        int d6 = d(abstractC1584i1.f18357k);
                                        if (d6 != 0) {
                                            abstractC1584i1.f24035B = d6 * 0.5f;
                                        } else {
                                            throw new Exception("Folder is empty");
                                            break loop0;
                                        }
                                    } catch (Exception unused8) {
                                        this.f24045d.add(Long.valueOf(abstractC1584i1.f18357k));
                                        i17 = i22;
                                        arrayList3 = arrayList4;
                                        i16 = i20;
                                        columnIndexOrThrow2 = i7;
                                        columnIndexOrThrow3 = i6;
                                    }
                                }
                            } else {
                                i7 = columnIndexOrThrow2;
                                i6 = columnIndexOrThrow3;
                                i22 = i21;
                                l(query.getString(columnIndexOrThrow7));
                                if (abstractC1584i1.f18358l == 1) {
                                    f6 = 1.0f;
                                } else {
                                    f6 = 0.8f;
                                }
                                abstractC1584i1.f24035B = f6;
                            }
                            arrayList4.add(abstractC1584i1);
                            arrayList3 = arrayList4;
                            i17 = i22;
                        } catch (Exception unused9) {
                            i7 = columnIndexOrThrow2;
                        }
                        i16 = i20;
                        columnIndexOrThrow2 = i7;
                        columnIndexOrThrow3 = i6;
                    }
                    ArrayList arrayList5 = arrayList3;
                    int i26 = i16;
                    int i27 = i17;
                    query.close();
                    float f7 = Float.MAX_VALUE;
                    ArrayList arrayList6 = null;
                    int i28 = 2139095039;
                    int i29 = 0;
                    int i30 = Integer.MAX_VALUE;
                    int i31 = Integer.MAX_VALUE;
                    while (true) {
                        if (i29 < this.f24047h) {
                            int i32 = 0;
                            f7 = f7;
                            while (true) {
                                int i33 = this.f24048i;
                                z5 = this.f24051l;
                                if (i32 < i33) {
                                    ArrayList c8 = c(arrayList5);
                                    int[] iArr = new int[2];
                                    iArr[1] = i27;
                                    iArr[c7] = i26;
                                    cls = cls3;
                                    boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) cls, iArr);
                                    if (z5) {
                                        i9 = i29;
                                    } else {
                                        i9 = Integer.MAX_VALUE;
                                    }
                                    float f8 = f7;
                                    boolean z6 = this.f24052m;
                                    i7 = z6 ? 1 : 0;
                                    if (z6) {
                                        i10 = i32;
                                    } else {
                                        i10 = Integer.MAX_VALUE;
                                    }
                                    i6 = i28;
                                    ArrayList arrayList7 = new ArrayList();
                                    ArrayList arrayList8 = arrayList6;
                                    ArrayList arrayList9 = new ArrayList();
                                    i8 = i29;
                                    int size2 = c8.size();
                                    int i34 = i30;
                                    int i35 = 0;
                                    while (i35 < size2) {
                                        Object obj2 = c8.get(i35);
                                        int i36 = i35 + 1;
                                        int i37 = size2;
                                        C2114c c2114c = (C2114c) obj2;
                                        int i38 = c2114c.f18361o;
                                        int i39 = i31;
                                        if (i38 <= i9 && c2114c.f18363q + i38 > i9) {
                                            i11 = i32;
                                        } else {
                                            int i40 = c2114c.f18362p;
                                            i11 = i32;
                                            if (i40 > i10 || c2114c.f18364r + i40 <= i10) {
                                                if (i38 > i9) {
                                                    c2114c.f18361o = i38 - 1;
                                                }
                                                if (i40 > i10) {
                                                    c2114c.f18362p = i40 - 1;
                                                }
                                                arrayList7.add(c2114c);
                                                f(zArr, c2114c, true);
                                                i35 = i36;
                                                size2 = i37;
                                                i31 = i39;
                                                i32 = i11;
                                            }
                                        }
                                        arrayList9.add(c2114c);
                                        int i41 = c2114c.f18361o;
                                        if (i41 >= i9) {
                                            c2114c.f18361o = i41 - 1;
                                        }
                                        int i42 = c2114c.f18362p;
                                        if (i42 >= i10) {
                                            c2114c.f18362p = i42 - 1;
                                        }
                                        i35 = i36;
                                        size2 = i37;
                                        i31 = i39;
                                        i32 = i11;
                                    }
                                    int i43 = i31;
                                    int i44 = i32;
                                    C2115d c2115d = new C2115d(this, zArr, arrayList9, false);
                                    c2115d.a(0, 0.0f, 0.0f, new ArrayList());
                                    arrayList7.addAll(c2115d.f24040f);
                                    c6 = 1;
                                    float[] fArr = {c2115d.f24039d, c2115d.e};
                                    char c9 = fArr[0];
                                    if (c9 >= f8 && (c9 != f8 || fArr[1] >= i6)) {
                                        f7 = f8;
                                        i28 = i6;
                                        arrayList6 = arrayList8;
                                        i30 = i34;
                                        i31 = i43;
                                    } else {
                                        char c10 = fArr[1];
                                        if (z5) {
                                            i30 = i8;
                                        } else {
                                            i30 = i34;
                                        }
                                        if (i7 != 0) {
                                            i31 = i44;
                                        } else {
                                            i31 = i43;
                                        }
                                        arrayList6 = arrayList7;
                                        i28 = c10;
                                        f7 = c9;
                                    }
                                    if (i7 == 0) {
                                        break;
                                    }
                                    i32 = i44 + 1;
                                    cls3 = cls;
                                    i29 = i8;
                                    c7 = 0;
                                    f7 = f7;
                                } else {
                                    i6 = i28;
                                    i8 = i29;
                                    cls = cls3;
                                    c6 = 1;
                                    break;
                                }
                            }
                            if (!z5) {
                                break;
                            }
                            i29 = i8 + 1;
                            cls3 = cls;
                            c7 = 0;
                            f7 = f7;
                        } else {
                            cls = cls3;
                            c6 = 1;
                            break;
                        }
                    }
                    Integer valueOf = Integer.valueOf(i31);
                    Integer valueOf2 = Integer.valueOf(i30);
                    Object[] objArr = new Object[3];
                    objArr[0] = valueOf;
                    objArr[c6] = valueOf2;
                    objArr[2] = l2;
                    String.format("Removing row %d, column %d on screen %d", objArr);
                    LongSparseArray longSparseArray = new LongSparseArray();
                    ArrayList c11 = c(arrayList5);
                    int size3 = c11.size();
                    int i45 = 0;
                    while (i45 < size3) {
                        Object obj3 = c11.get(i45);
                        i45++;
                        C2114c c2114c2 = (C2114c) obj3;
                        longSparseArray.put(c2114c2.f18357k, c2114c2);
                    }
                    int size4 = arrayList6.size();
                    int i46 = 0;
                    while (i46 < size4) {
                        Object obj4 = arrayList6.get(i46);
                        i46++;
                        C2114c c2114c3 = (C2114c) obj4;
                        C2114c c2114c4 = (C2114c) longSparseArray.get(c2114c3.f18357k);
                        longSparseArray.remove(c2114c3.f18357k);
                        if (c2114c4.f18361o != c2114c3.f18361o || c2114c4.f18362p != c2114c3.f18362p || c2114c4.f18363q != c2114c3.f18363q || c2114c4.f18364r != c2114c3.f18364r || c2114c4.f18360n != c2114c3.f18360n) {
                            k(c2114c3);
                        }
                    }
                    for (int i47 = 0; i47 < longSparseArray.size(); i47++) {
                        arrayList.add((C2114c) longSparseArray.valueAt(i47));
                    }
                    if (!arrayList.isEmpty() && f7 == 0.0f) {
                        boolean[][] zArr2 = (boolean[][]) Array.newInstance((Class<?>) cls, i26, i27);
                        int size5 = arrayList6.size();
                        int i48 = 0;
                        while (i48 < size5) {
                            Object obj5 = arrayList6.get(i48);
                            i48++;
                            f(zArr2, (C2114c) obj5, true);
                        }
                        C2115d c2115d2 = new C2115d(this, zArr2, c(arrayList), true);
                        c2115d2.a(0, 0.0f, 0.0f, new ArrayList());
                        if (c2115d2.f24039d == 0.0f) {
                            ArrayList arrayList10 = c2115d2.f24040f;
                            int size6 = arrayList10.size();
                            int i49 = 0;
                            while (i49 < size6) {
                                Object obj6 = arrayList10.get(i49);
                                i49++;
                                C2114c c2114c5 = (C2114c) obj6;
                                c2114c5.f18360n = longValue;
                                k(c2114c5);
                            }
                            arrayList.clear();
                        }
                    }
                    context = context2;
                    size = i19;
                    i15 = i18;
                    s4 = arrayList2;
                    i14 = 1;
                } else {
                    ArrayList arrayList11 = s4;
                    if (!arrayList.isEmpty()) {
                        LongSparseArray longSparseArray2 = new LongSparseArray();
                        int size7 = arrayList.size();
                        int i50 = 0;
                        while (i50 < size7) {
                            Object obj7 = arrayList.get(i50);
                            i50++;
                            C2114c c2114c6 = (C2114c) obj7;
                            longSparseArray2.put(c2114c6.f18357k, c2114c6);
                        }
                        while (true) {
                            C2115d c2115d3 = new C2115d(this, (boolean[][]) Array.newInstance((Class<?>) cls2, i16, i17), c(arrayList), true);
                            c2115d3.a(0, 0.0f, 0.0f, new ArrayList());
                            if (c2115d3.f24040f.size() > 0) {
                                long y5 = T1.e().f17150l.y();
                                ArrayList arrayList12 = arrayList11;
                                arrayList12.add(Long.valueOf(y5));
                                ArrayList arrayList13 = c2115d3.f24040f;
                                int size8 = arrayList13.size();
                                int i51 = 0;
                                while (i51 < size8) {
                                    Object obj8 = arrayList13.get(i51);
                                    i51++;
                                    C2114c c2114c7 = (C2114c) obj8;
                                    int i52 = size8;
                                    if (arrayList.remove(longSparseArray2.get(c2114c7.f18357k))) {
                                        c2114c7.f18360n = y5;
                                        k(c2114c7);
                                        size8 = i52;
                                    } else {
                                        throw new Exception("Unable to find matching items");
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    Uri uri = B2.f16490a;
                                    ArrayList arrayList14 = this.e;
                                    arrayList14.add(ContentProviderOperation.newDelete(uri).build());
                                    int size9 = arrayList12.size();
                                    for (int i53 = 0; i53 < size9; i53++) {
                                        ContentValues contentValues = new ContentValues();
                                        Long l5 = (Long) arrayList12.get(i53);
                                        l5.getClass();
                                        contentValues.put("_id", l5);
                                        contentValues.put("screenRank", Integer.valueOf(i53));
                                        arrayList14.add(ContentProviderOperation.newInsert(uri).withValues(contentValues).build());
                                    }
                                } else {
                                    arrayList11 = arrayList12;
                                }
                            } else {
                                throw new Exception("None of the items can be placed on an empty screen");
                            }
                        }
                    }
                    return b();
                }
            }
        } else {
            throw new Exception("Unable to get workspace screens");
        }
    }

    public final void k(C2114c c2114c) {
        ContentValues contentValues = this.f24044c;
        contentValues.clear();
        contentValues.put("screen", Long.valueOf(c2114c.f18360n));
        contentValues.put("cellX", Integer.valueOf(c2114c.f18361o));
        contentValues.put("cellY", Integer.valueOf(c2114c.f18362p));
        contentValues.put("spanX", Integer.valueOf(c2114c.f18363q));
        contentValues.put("spanY", Integer.valueOf(c2114c.f18364r));
        this.e.add(ContentProviderOperation.newUpdate(AbstractC1677z2.a(c2114c.f18357k)).withValues(contentValues).build());
    }

    public final void l(String str) {
        Intent parseUri = Intent.parseUri(str, 0);
        ComponentName component = parseUri.getComponent();
        HashSet hashSet = this.g;
        if (component != null) {
            if (!hashSet.contains(parseUri.getComponent().getPackageName())) {
                throw new Exception("Package not available");
            }
        } else if (parseUri.getPackage() != null && !hashSet.contains(parseUri.getPackage())) {
            throw new Exception("Package not available");
        }
    }

    public C2116e(Context context, C1576g1 c1576g1, HashSet hashSet, int i6, int i7, int i8) {
        this.f24043b = new HashMap();
        this.f24044c = new ContentValues();
        this.f24045d = new ArrayList();
        this.e = new ArrayList();
        this.f24046f = new ArrayList();
        this.f24042a = context;
        this.g = hashSet;
        this.f24053n = i6;
        this.f24054o = i7;
        this.f24055p = i8;
        this.f24050k = -1;
        this.f24049j = -1;
        this.f24048i = -1;
        this.f24047h = -1;
        this.f24052m = false;
        this.f24051l = false;
    }
}
