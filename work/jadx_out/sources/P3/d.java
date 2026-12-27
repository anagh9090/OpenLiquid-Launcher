package P3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.LongSparseArray;
import com.luutinhit.launcher6.AbstractC1677z2;
import com.luutinhit.launcher6.B2;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import w3.AbstractC2180b;
import w3.C2179a;
import w3.M;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f2511a = new ArrayList(12);

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f2512b = new ArrayList(4);

    /* renamed from: c, reason: collision with root package name */
    public int f2513c = 3;

    public static c a(Context context, a aVar, int i6, int i7, LongSparseArray longSparseArray, SQLiteDatabase sQLiteDatabase, boolean z5, HashMap hashMap) {
        if (aVar.f2496b == 2) {
            List list = (List) longSparseArray.get(aVar.f2495a);
            if (list != null && !list.isEmpty()) {
                Collections.sort(list, new D3.f(4));
                int min = Math.min(4, list.size());
                Bitmap[] bitmapArr = new Bitmap[min];
                int i8 = 0;
                for (int i9 = 0; i9 < min; i9++) {
                    g2.g c6 = c(context, (a) list.get(i9), sQLiteDatabase, z5, hashMap);
                    if (c6 != null) {
                        bitmapArr[i9] = (Bitmap) c6.f21504l;
                        i8++;
                    }
                }
                if (i8 != 0) {
                    return new c(1, i6, i7, aVar.g, null, bitmapArr);
                }
                return null;
            }
            return null;
        }
        g2.g c7 = c(context, aVar, sQLiteDatabase, z5, hashMap);
        if (c7 == null) {
            return null;
        }
        String str = aVar.g;
        if (TextUtils.isEmpty(str) && (str = (String) c7.f21505m) == null) {
            str = "";
        }
        return new c(0, i6, i7, str, (Bitmap) c7.f21504l, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:1|(1:2)|(3:221|222|(19:224|225|5|6|7|8|(4:198|199|(5:202|(1:204)(1:207)|205|206|200)|208)|(1:11)|12|(3:70|71|(1:73)(15:74|75|76|77|(3:78|79|(16:81|82|(1:84)(1:121)|(1:120)(1:88)|89|(1:91)(1:119)|(2:93|(9:95|96|(1:98)(1:116)|99|100|(1:102)(2:106|(1:108)(2:109|(5:111|(1:113)|114|115|105)))|103|104|105))(1:118)|117|96|(0)(0)|99|100|(0)(0)|103|104|105)(1:131))|132|133|134|(6:139|140|141|(2:143|144)(1:146)|145|135)|148|(6:153|(1:155)(1:162)|156|(2:158|159)(1:161)|160|149)|164|(2:169|(6:171|172|173|(2:175|17)|19|(5:27|28|29|(1:31)(2:33|(6:38|(7:45|(3:54|55|(1:57))|47|(1:49)(1:53)|50|51|52)|60|61|52|34))|32)(1:25))(9:179|180|(2:182|183)|(2:21|23)|27|28|29|(0)(0)|32))|188|(0)(0)))|(2:66|67)|(2:16|17)|19|(0)|27|28|29|(0)(0)|32))|4|5|6|7|8|(0)|(0)|12|(0)|(0)|(0)|19|(0)|27|28|29|(0)(0)|32|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(22:1|2|(3:221|222|(19:224|225|5|6|7|8|(4:198|199|(5:202|(1:204)(1:207)|205|206|200)|208)|(1:11)|12|(3:70|71|(1:73)(15:74|75|76|77|(3:78|79|(16:81|82|(1:84)(1:121)|(1:120)(1:88)|89|(1:91)(1:119)|(2:93|(9:95|96|(1:98)(1:116)|99|100|(1:102)(2:106|(1:108)(2:109|(5:111|(1:113)|114|115|105)))|103|104|105))(1:118)|117|96|(0)(0)|99|100|(0)(0)|103|104|105)(1:131))|132|133|134|(6:139|140|141|(2:143|144)(1:146)|145|135)|148|(6:153|(1:155)(1:162)|156|(2:158|159)(1:161)|160|149)|164|(2:169|(6:171|172|173|(2:175|17)|19|(5:27|28|29|(1:31)(2:33|(6:38|(7:45|(3:54|55|(1:57))|47|(1:49)(1:53)|50|51|52)|60|61|52|34))|32)(1:25))(9:179|180|(2:182|183)|(2:21|23)|27|28|29|(0)(0)|32))|188|(0)(0)))|(2:66|67)|(2:16|17)|19|(0)|27|28|29|(0)(0)|32))|4|5|6|7|8|(0)|(0)|12|(0)|(0)|(0)|19|(0)|27|28|29|(0)(0)|32|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x02bc, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x019d A[Catch: all -> 0x012b, TryCatch #6 {all -> 0x012b, blocks: (B:82:0x0104, B:84:0x0124, B:86:0x0136, B:88:0x013c, B:91:0x0148, B:93:0x0153, B:95:0x015e, B:96:0x016b, B:98:0x0178, B:100:0x0190, B:102:0x019d, B:108:0x01a9, B:111:0x01b1, B:113:0x01bb, B:114:0x01c4, B:116:0x0181), top: B:81:0x0104 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0181 A[Catch: all -> 0x012b, TryCatch #6 {all -> 0x012b, blocks: (B:82:0x0104, B:84:0x0124, B:86:0x0136, B:88:0x013c, B:91:0x0148, B:93:0x0153, B:95:0x015e, B:96:0x016b, B:98:0x0178, B:100:0x0190, B:102:0x019d, B:108:0x01a9, B:111:0x01b1, B:113:0x01bb, B:114:0x01c4, B:116:0x0181), top: B:81:0x0104 }] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x007c A[Catch: all -> 0x007f, TRY_LEAVE, TryCatch #16 {all -> 0x007f, blocks: (B:8:0x0034, B:11:0x007c, B:218:0x0079, B:217:0x0076, B:199:0x0049, B:200:0x0052, B:202:0x0058, B:204:0x005e, B:205:0x0067, B:213:0x0071), top: B:7:0x0034, inners: #1, #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02c7 A[Catch: all -> 0x029c, TRY_ENTER, TRY_LEAVE, TryCatch #14 {all -> 0x029c, blocks: (B:126:0x02c7, B:175:0x0298, B:16:0x02b8), top: B:2:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x02b8 A[Catch: all -> 0x029c, TRY_ENTER, TRY_LEAVE, TryCatch #14 {all -> 0x029c, blocks: (B:126:0x02c7, B:175:0x0298, B:16:0x02b8), top: B:2:0x0015 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x028e A[Catch: all -> 0x023a, TRY_LEAVE, TryCatch #13 {all -> 0x023a, blocks: (B:71:0x00a9, B:74:0x00b1, B:141:0x0230, B:143:0x0236, B:145:0x023d, B:149:0x0254, B:151:0x025a, B:153:0x0260, B:156:0x026d, B:158:0x0274, B:160:0x0277, B:162:0x026b, B:164:0x027a, B:166:0x0280, B:171:0x028e), top: B:70:0x00a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x029f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x030b A[Catch: all -> 0x03b3, TryCatch #8 {all -> 0x03b3, blocks: (B:29:0x02ed, B:33:0x030b, B:34:0x0315, B:38:0x031f, B:40:0x0329, B:42:0x0336, B:45:0x033d, B:47:0x0374, B:49:0x0380, B:53:0x0397), top: B:28:0x02ed }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0178 A[Catch: all -> 0x012b, TryCatch #6 {all -> 0x012b, blocks: (B:82:0x0104, B:84:0x0124, B:86:0x0136, B:88:0x013c, B:91:0x0148, B:93:0x0153, B:95:0x015e, B:96:0x016b, B:98:0x0178, B:100:0x0190, B:102:0x019d, B:108:0x01a9, B:111:0x01b1, B:113:0x01bb, B:114:0x01c4, B:116:0x0181), top: B:81:0x0104 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static d b(Context context) {
        d dVar;
        List<ResolveInfo> queryIntentActivities;
        Drawable loadIcon;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z5;
        int i6;
        String str;
        String str2;
        int i7;
        int i8;
        byte[] bArr;
        Integer num;
        long j6;
        int min;
        LongSparseArray longSparseArray;
        Cursor query;
        int i9;
        Context applicationContext = context.getApplicationContext();
        M.l(applicationContext);
        com.luutinhit.launcher6.ioslauncher.j.d(applicationContext);
        File databasePath = applicationContext.getDatabasePath("app_icons.db");
        if (databasePath != null) {
            try {
            } catch (Throwable unused) {
                cursor = null;
                sQLiteDatabase = null;
                if (cursor != null) {
                }
                if (sQLiteDatabase != null) {
                }
                dVar = null;
                if (dVar == null) {
                }
                Context applicationContext2 = applicationContext.getApplicationContext();
                M.l(applicationContext2);
                com.luutinhit.launcher6.ioslauncher.j.d(applicationContext2);
                d dVar2 = new d();
                PackageManager packageManager = applicationContext2.getPackageManager();
                Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
                intent.addCategory("android.intent.category.LAUNCHER");
                queryIntentActivities = packageManager.queryIntentActivities(intent, 0);
                if (!queryIntentActivities.isEmpty()) {
                }
                return dVar2;
            }
            if (databasePath.exists()) {
                sQLiteDatabase = SQLiteDatabase.openDatabase(databasePath.getPath(), null, 17);
                LongSparseArray longSparseArray2 = new LongSparseArray();
                query = applicationContext.getContentResolver().query(B2.f16490a, new String[]{"_id", "screenRank"}, null, null, "screenRank ASC");
                if (query != null) {
                    try {
                        int columnIndex = query.getColumnIndex("_id");
                        int columnIndex2 = query.getColumnIndex("screenRank");
                        int i10 = 0;
                        while (query.moveToNext()) {
                            long j7 = query.getLong(columnIndex);
                            if (columnIndex2 >= 0) {
                                i9 = query.getInt(columnIndex2);
                            } else {
                                i9 = i10;
                            }
                            longSparseArray2.put(j7, Integer.valueOf(i9));
                            i10++;
                        }
                    } finally {
                    }
                }
                if (query != null) {
                    query.close();
                }
                cursor = applicationContext.getContentResolver().query(AbstractC1677z2.f19645a, new String[]{"_id", "title", "intent", "container", "screen", "cellX", "cellY", "itemType", "rank", "icon"}, "itemType IN (0,1,2)", null, null);
                if (cursor != null) {
                    if (cursor.getCount() != 0) {
                        int columnIndex3 = cursor.getColumnIndex("_id");
                        int columnIndex4 = cursor.getColumnIndex("title");
                        int columnIndex5 = cursor.getColumnIndex("intent");
                        int columnIndex6 = cursor.getColumnIndex("container");
                        int columnIndex7 = cursor.getColumnIndex("screen");
                        int columnIndex8 = cursor.getColumnIndex("cellX");
                        int columnIndex9 = cursor.getColumnIndex("cellY");
                        int columnIndex10 = cursor.getColumnIndex("itemType");
                        int columnIndex11 = cursor.getColumnIndex("rank");
                        int columnIndex12 = cursor.getColumnIndex("icon");
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        Context context2 = applicationContext;
                        try {
                            LongSparseArray longSparseArray3 = new LongSparseArray();
                            while (true) {
                                sQLiteDatabase2 = sQLiteDatabase;
                                if (!cursor.moveToNext()) {
                                    break;
                                }
                                try {
                                    long j8 = cursor.getLong(columnIndex3);
                                    int i11 = cursor.getInt(columnIndex10);
                                    LongSparseArray longSparseArray4 = longSparseArray3;
                                    int i12 = columnIndex3;
                                    long j9 = cursor.getLong(columnIndex6);
                                    int i13 = columnIndex6;
                                    long j10 = cursor.getLong(columnIndex7);
                                    int i14 = cursor.getInt(columnIndex8);
                                    int i15 = cursor.getInt(columnIndex9);
                                    if (columnIndex11 >= 0) {
                                        i6 = cursor.getInt(columnIndex11);
                                    } else {
                                        i6 = i14;
                                    }
                                    if (columnIndex4 >= 0 && cursor.getString(columnIndex4) != null) {
                                        str = cursor.getString(columnIndex4);
                                    } else {
                                        str = "";
                                    }
                                    String str3 = str;
                                    if (columnIndex5 >= 0) {
                                        str2 = cursor.getString(columnIndex5);
                                    } else {
                                        str2 = null;
                                    }
                                    if (columnIndex12 >= 0) {
                                        i7 = columnIndex4;
                                        i8 = columnIndex5;
                                        if (cursor.getType(columnIndex12) == 4) {
                                            bArr = cursor.getBlob(columnIndex12);
                                            num = (Integer) longSparseArray2.get(j10);
                                            LongSparseArray longSparseArray5 = longSparseArray2;
                                            if (num == null) {
                                                min = num.intValue();
                                                j6 = 0;
                                            } else {
                                                j6 = 0;
                                                min = (int) Math.min(2147483647L, Math.max(0L, j10));
                                            }
                                            a aVar = new a(j8, i11, min, i14, i15, i6, str3, str2, bArr);
                                            if (j9 != -100) {
                                                arrayList3.add(aVar);
                                            } else if (j9 == -101) {
                                                arrayList4.add(aVar);
                                            } else if (j9 > j6) {
                                                longSparseArray = longSparseArray4;
                                                List list = (List) longSparseArray.get(j9);
                                                if (list == null) {
                                                    list = new ArrayList(4);
                                                    longSparseArray.put(j9, list);
                                                }
                                                list.add(aVar);
                                                longSparseArray3 = longSparseArray;
                                                longSparseArray2 = longSparseArray5;
                                                columnIndex3 = i12;
                                                sQLiteDatabase = sQLiteDatabase2;
                                                columnIndex6 = i13;
                                                columnIndex4 = i7;
                                                columnIndex5 = i8;
                                            }
                                            longSparseArray = longSparseArray4;
                                            longSparseArray3 = longSparseArray;
                                            longSparseArray2 = longSparseArray5;
                                            columnIndex3 = i12;
                                            sQLiteDatabase = sQLiteDatabase2;
                                            columnIndex6 = i13;
                                            columnIndex4 = i7;
                                            columnIndex5 = i8;
                                        }
                                    } else {
                                        i7 = columnIndex4;
                                        i8 = columnIndex5;
                                    }
                                    bArr = null;
                                    num = (Integer) longSparseArray2.get(j10);
                                    LongSparseArray longSparseArray52 = longSparseArray2;
                                    if (num == null) {
                                    }
                                    a aVar2 = new a(j8, i11, min, i14, i15, i6, str3, str2, bArr);
                                    if (j9 != -100) {
                                    }
                                    longSparseArray = longSparseArray4;
                                    longSparseArray3 = longSparseArray;
                                    longSparseArray2 = longSparseArray52;
                                    columnIndex3 = i12;
                                    sQLiteDatabase = sQLiteDatabase2;
                                    columnIndex6 = i13;
                                    columnIndex4 = i7;
                                    columnIndex5 = i8;
                                } catch (Throwable unused2) {
                                    applicationContext = context2;
                                    sQLiteDatabase = sQLiteDatabase2;
                                    if (cursor != null) {
                                    }
                                    if (sQLiteDatabase != null) {
                                    }
                                    dVar = null;
                                    if (dVar == null) {
                                    }
                                    Context applicationContext22 = applicationContext.getApplicationContext();
                                    M.l(applicationContext22);
                                    com.luutinhit.launcher6.ioslauncher.j.d(applicationContext22);
                                    d dVar22 = new d();
                                    PackageManager packageManager2 = applicationContext22.getPackageManager();
                                    Intent intent2 = new Intent("android.intent.action.MAIN", (Uri) null);
                                    intent2.addCategory("android.intent.category.LAUNCHER");
                                    queryIntentActivities = packageManager2.queryIntentActivities(intent2, 0);
                                    if (!queryIntentActivities.isEmpty()) {
                                    }
                                    return dVar22;
                                }
                            }
                            LongSparseArray longSparseArray6 = longSparseArray3;
                            LongSparseArray longSparseArray7 = longSparseArray2;
                            try {
                                Collections.sort(arrayList3, new D3.f(2));
                                Collections.sort(arrayList4, new D3.f(3));
                                dVar = new d();
                                arrayList = dVar.f2511a;
                                arrayList2 = dVar.f2512b;
                                dVar.f2513c = Math.max(1, longSparseArray7.size());
                                boolean q5 = AbstractC2180b.q();
                                HashMap hashMap = new HashMap(24);
                                int i16 = 0;
                                while (i16 < arrayList3.size() && arrayList.size() < 12) {
                                    a aVar3 = (a) arrayList3.get(i16);
                                    int size = arrayList.size();
                                    int i17 = size % 4;
                                    int i18 = size / 4;
                                    LongSparseArray longSparseArray8 = longSparseArray6;
                                    SQLiteDatabase sQLiteDatabase3 = sQLiteDatabase2;
                                    Context context3 = context2;
                                    c a6 = a(context3, aVar3, i17, i18, longSparseArray8, sQLiteDatabase3, q5, hashMap);
                                    if (a6 != null) {
                                        arrayList.add(a6);
                                    }
                                    i16++;
                                    context2 = context3;
                                    longSparseArray6 = longSparseArray8;
                                    sQLiteDatabase2 = sQLiteDatabase3;
                                }
                                LongSparseArray longSparseArray9 = longSparseArray6;
                                applicationContext = context2;
                                sQLiteDatabase = sQLiteDatabase2;
                                for (int i19 = 0; i19 < arrayList4.size() && arrayList2.size() < 4; i19++) {
                                    a aVar4 = (a) arrayList4.get(i19);
                                    int i20 = aVar4.f2499f;
                                    if (i20 < 0) {
                                        i20 = aVar4.f2498d;
                                    }
                                    c a7 = a(applicationContext, aVar4, i20, 0, longSparseArray9, sQLiteDatabase, q5, hashMap);
                                    if (a7 != null) {
                                        arrayList2.add(a7);
                                    }
                                }
                            } catch (Throwable unused3) {
                                applicationContext = context2;
                                sQLiteDatabase = sQLiteDatabase2;
                                if (cursor != null) {
                                    try {
                                        cursor.close();
                                    } catch (Throwable unused4) {
                                    }
                                }
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.close();
                                }
                                dVar = null;
                                if (dVar == null) {
                                }
                                Context applicationContext222 = applicationContext.getApplicationContext();
                                M.l(applicationContext222);
                                com.luutinhit.launcher6.ioslauncher.j.d(applicationContext222);
                                d dVar222 = new d();
                                PackageManager packageManager22 = applicationContext222.getPackageManager();
                                Intent intent22 = new Intent("android.intent.action.MAIN", (Uri) null);
                                intent22.addCategory("android.intent.category.LAUNCHER");
                                queryIntentActivities = packageManager22.queryIntentActivities(intent22, 0);
                                if (!queryIntentActivities.isEmpty()) {
                                }
                                return dVar222;
                            }
                        } catch (Throwable unused5) {
                            applicationContext = context2;
                        }
                        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                            z5 = false;
                            if (z5) {
                                dVar.e();
                                try {
                                    cursor.close();
                                } catch (Throwable unused6) {
                                }
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.close();
                                }
                                dVar = null;
                                if (dVar == null && (!dVar.f2511a.isEmpty() || !dVar.f2512b.isEmpty())) {
                                    return dVar;
                                }
                                Context applicationContext2222 = applicationContext.getApplicationContext();
                                M.l(applicationContext2222);
                                com.luutinhit.launcher6.ioslauncher.j.d(applicationContext2222);
                                d dVar2222 = new d();
                                PackageManager packageManager222 = applicationContext2222.getPackageManager();
                                Intent intent222 = new Intent("android.intent.action.MAIN", (Uri) null);
                                intent222.addCategory("android.intent.category.LAUNCHER");
                                queryIntentActivities = packageManager222.queryIntentActivities(intent222, 0);
                                if (!queryIntentActivities.isEmpty()) {
                                    String packageName = applicationContext2222.getPackageName();
                                    boolean q6 = AbstractC2180b.q();
                                    int i21 = 0;
                                    for (int i22 = 0; i22 < queryIntentActivities.size() && i21 < 16; i22++) {
                                        ResolveInfo resolveInfo = queryIntentActivities.get(i22);
                                        ActivityInfo activityInfo = resolveInfo.activityInfo;
                                        if (activityInfo != null && !packageName.equals(activityInfo.packageName) && (loadIcon = resolveInfo.loadIcon(packageManager222)) != null) {
                                            Bitmap createBitmap = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
                                            Canvas canvas = new Canvas(createBitmap);
                                            loadIcon.setBounds(0, 0, 96, 96);
                                            loadIcon.draw(canvas);
                                            if (q6) {
                                                try {
                                                    ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                                                    ComponentName componentName = new ComponentName(activityInfo2.packageName, activityInfo2.name);
                                                    C2179a h6 = AbstractC2180b.h(loadIcon, createBitmap, 96);
                                                    if (h6 != null) {
                                                        AbstractC2180b.r(createBitmap, new C2179a(h6.f24720b, h6.f24719a, M.J(componentName)));
                                                    }
                                                } catch (Throwable unused7) {
                                                }
                                            }
                                            String charSequence = resolveInfo.loadLabel(packageManager222).toString();
                                            if (i21 < 12) {
                                                dVar2222.f2511a.add(new c(0, i21 % 4, i21 / 4, charSequence, createBitmap, null));
                                            } else {
                                                dVar2222.f2512b.add(new c(0, i21 - 12, 0, charSequence, createBitmap, null));
                                            }
                                            i21++;
                                        }
                                    }
                                }
                                return dVar2222;
                            }
                            try {
                                cursor.close();
                            } catch (Throwable unused8) {
                            }
                            if (sQLiteDatabase != null) {
                                try {
                                    sQLiteDatabase.close();
                                } catch (Throwable unused9) {
                                }
                            }
                            if (dVar == null) {
                            }
                            Context applicationContext22222 = applicationContext.getApplicationContext();
                            M.l(applicationContext22222);
                            com.luutinhit.launcher6.ioslauncher.j.d(applicationContext22222);
                            d dVar22222 = new d();
                            PackageManager packageManager2222 = applicationContext22222.getPackageManager();
                            Intent intent2222 = new Intent("android.intent.action.MAIN", (Uri) null);
                            intent2222.addCategory("android.intent.category.LAUNCHER");
                            queryIntentActivities = packageManager2222.queryIntentActivities(intent2222, 0);
                            if (!queryIntentActivities.isEmpty()) {
                            }
                            return dVar22222;
                        }
                        z5 = true;
                        if (z5) {
                        }
                    }
                }
                if (cursor != null) {
                    try {
                        cursor.close();
                    } catch (Throwable unused10) {
                    }
                }
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.close();
                }
                dVar = null;
                if (dVar == null) {
                }
                Context applicationContext222222 = applicationContext.getApplicationContext();
                M.l(applicationContext222222);
                com.luutinhit.launcher6.ioslauncher.j.d(applicationContext222222);
                d dVar222222 = new d();
                PackageManager packageManager22222 = applicationContext222222.getPackageManager();
                Intent intent22222 = new Intent("android.intent.action.MAIN", (Uri) null);
                intent22222.addCategory("android.intent.category.LAUNCHER");
                queryIntentActivities = packageManager22222.queryIntentActivities(intent22222, 0);
                if (!queryIntentActivities.isEmpty()) {
                }
                return dVar222222;
            }
        }
        sQLiteDatabase = null;
        LongSparseArray longSparseArray22 = new LongSparseArray();
        query = applicationContext.getContentResolver().query(B2.f16490a, new String[]{"_id", "screenRank"}, null, null, "screenRank ASC");
        if (query != null) {
        }
        if (query != null) {
        }
        cursor = applicationContext.getContentResolver().query(AbstractC1677z2.f19645a, new String[]{"_id", "title", "intent", "container", "screen", "cellX", "cellY", "itemType", "rank", "icon"}, "itemType IN (0,1,2)", null, null);
        if (cursor != null) {
        }
        if (cursor != null) {
        }
        if (sQLiteDatabase != null) {
        }
        dVar = null;
        if (dVar == null) {
        }
        Context applicationContext2222222 = applicationContext.getApplicationContext();
        M.l(applicationContext2222222);
        com.luutinhit.launcher6.ioslauncher.j.d(applicationContext2222222);
        d dVar2222222 = new d();
        PackageManager packageManager222222 = applicationContext2222222.getPackageManager();
        Intent intent222222 = new Intent("android.intent.action.MAIN", (Uri) null);
        intent222222.addCategory("android.intent.category.LAUNCHER");
        queryIntentActivities = packageManager222222.queryIntentActivities(intent222222, 0);
        if (!queryIntentActivities.isEmpty()) {
        }
        return dVar2222222;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static g2.g c(Context context, a aVar, SQLiteDatabase sQLiteDatabase, boolean z5, HashMap hashMap) {
        Intent parseUri;
        ComponentName component;
        b bVar;
        Bitmap bitmap;
        String str;
        Drawable drawable;
        byte[] bArr;
        byte[] bArr2;
        String[] strArr;
        Cursor query;
        byte[] bArr3;
        byte[] bArr4;
        int i6;
        byte[] bArr5;
        String str2 = aVar.f2500h;
        Bitmap bitmap2 = null;
        if (!TextUtils.isEmpty(str2)) {
            try {
                parseUri = Intent.parseUri(str2, 0);
            } catch (Throwable unused) {
            }
            if (parseUri != null) {
                component = parseUri.getComponent();
                if (component == null && sQLiteDatabase != null) {
                    String flattenToString = component.flattenToString();
                    if (hashMap.containsKey(flattenToString)) {
                        bVar = (b) hashMap.get(flattenToString);
                    } else {
                        if (z5) {
                            strArr = new String[]{"icon", "label", "data3", "data4"};
                        } else {
                            strArr = new String[]{"icon", "label"};
                        }
                        try {
                            query = sQLiteDatabase.query("icons", strArr, "componentName = ?", new String[]{flattenToString}, null, null, "profileId ASC", "1");
                        } catch (Throwable unused2) {
                            if (z5) {
                                try {
                                    query = sQLiteDatabase.query("icons", new String[]{"icon", "label"}, "componentName = ?", new String[]{flattenToString}, null, null, "profileId ASC", "1");
                                    try {
                                        if (query.moveToFirst()) {
                                            if (query.getType(0) == 4) {
                                                bArr3 = query.getBlob(0);
                                            } else {
                                                bArr3 = null;
                                            }
                                            b bVar2 = new b(bArr3, query.getString(1), 0, null);
                                            query.close();
                                            bVar = bVar2;
                                        } else {
                                            query.close();
                                        }
                                    } finally {
                                    }
                                } catch (Throwable unused3) {
                                }
                            }
                        }
                        try {
                            if (query.moveToFirst()) {
                                if (query.getType(0) == 4) {
                                    bArr4 = query.getBlob(0);
                                } else {
                                    bArr4 = null;
                                }
                                String string = query.getString(1);
                                if (z5 && query.getColumnCount() > 2) {
                                    i6 = query.getInt(2);
                                } else {
                                    i6 = 0;
                                }
                                if (z5 && query.getColumnCount() > 3 && query.getType(3) == 4) {
                                    bArr5 = query.getBlob(3);
                                } else {
                                    bArr5 = null;
                                }
                                b bVar3 = new b(bArr4, string, i6, bArr5);
                                query.close();
                                bVar = bVar3;
                                hashMap.put(flattenToString, bVar);
                            } else {
                                query.close();
                                bVar = null;
                                hashMap.put(flattenToString, bVar);
                            }
                        } finally {
                            if (query != null) {
                                try {
                                    query.close();
                                    throw th;
                                } catch (Throwable th) {
                                    th.addSuppressed(th);
                                }
                            }
                            throw th;
                        }
                    }
                } else {
                    bVar = null;
                }
                if (bVar == null) {
                    byte[] bArr6 = bVar.f2502a;
                    if (bArr6 != null && bArr6.length != 0) {
                        try {
                            bitmap = BitmapFactory.decodeByteArray(bArr6, 0, bArr6.length);
                        } catch (Throwable unused4) {
                        }
                        str = bVar.f2503b;
                    }
                    bitmap = null;
                    str = bVar.f2503b;
                } else {
                    bitmap = null;
                    str = null;
                }
                if (bitmap == null && (bArr2 = aVar.f2501i) != null && bArr2.length > 0) {
                    if (bArr2.length != 0) {
                        try {
                            bitmap = BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length);
                        } catch (Throwable unused5) {
                        }
                    }
                    bitmap = null;
                }
                if (bitmap == null && component != null) {
                    try {
                        drawable = context.getPackageManager().getActivityIcon(component);
                        try {
                            Bitmap createBitmap = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            drawable.setBounds(0, 0, 96, 96);
                            drawable.draw(canvas);
                            bitmap = createBitmap;
                        } catch (Throwable unused6) {
                        }
                    } catch (Throwable unused7) {
                    }
                    if (bitmap != null) {
                        return null;
                    }
                    if (z5) {
                        try {
                            boolean J2 = M.J(component);
                            if (bVar != null) {
                                int i7 = bVar.f2504c;
                                if ((16777216 & i7) != 0) {
                                    if ((33554432 & i7) != 0 && (bArr = bVar.f2505d) != null && bArr.length > 0) {
                                        bitmap2 = AbstractC2180b.f(bArr);
                                    }
                                    AbstractC2180b.r(bitmap, new C2179a(bitmap2, i7, J2));
                                }
                            }
                            if (component != null) {
                                if (drawable == null) {
                                    drawable = context.getPackageManager().getActivityIcon(component);
                                }
                                C2179a h6 = AbstractC2180b.h(drawable, bitmap, Math.max(bitmap.getWidth(), bitmap.getHeight()));
                                if (h6 != null) {
                                    AbstractC2180b.r(bitmap, new C2179a(h6.f24720b, h6.f24719a, J2));
                                }
                            }
                        } catch (Throwable unused8) {
                        }
                    }
                    return new g2.g(4, bitmap, str);
                }
                drawable = null;
                if (bitmap != null) {
                }
            }
        }
        component = null;
        if (component == null) {
        }
        bVar = null;
        if (bVar == null) {
        }
        if (bitmap == null) {
            if (bArr2.length != 0) {
            }
            bitmap = null;
        }
        if (bitmap == null) {
            drawable = context.getPackageManager().getActivityIcon(component);
            Bitmap createBitmap2 = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            drawable.setBounds(0, 0, 96, 96);
            drawable.draw(canvas2);
            bitmap = createBitmap2;
            if (bitmap != null) {
            }
        }
        drawable = null;
        if (bitmap != null) {
        }
    }

    public static void d(ArrayList arrayList) {
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            c cVar = (c) arrayList.get(i6);
            cVar.getClass();
            Bitmap bitmap = cVar.e;
            if (bitmap != null) {
                if (AbstractC2180b.q()) {
                    synchronized (AbstractC2180b.f24722a) {
                        AbstractC2180b.f24723b.remove(bitmap);
                    }
                }
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
            Bitmap[] bitmapArr = cVar.f2510f;
            if (bitmapArr != null) {
                for (Bitmap bitmap2 : bitmapArr) {
                    if (bitmap2 != null) {
                        AbstractC2180b.v(bitmap2);
                        if (!bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                    }
                }
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.f2511a;
        d(arrayList);
        ArrayList arrayList2 = this.f2512b;
        d(arrayList2);
        arrayList.clear();
        arrayList2.clear();
    }
}
