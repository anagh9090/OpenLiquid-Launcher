package com.luutinhit.launcher6;

import android.appwidget.AppWidgetHost;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import com.google.android.gms.internal.ads.C0846k;
import com.google.android.gms.internal.ads.C0898l7;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import k0.AbstractC1854a;

/* renamed from: com.luutinhit.launcher6.v2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1661v2 extends SQLiteOpenHelper implements InterfaceC1586j {

    /* renamed from: k, reason: collision with root package name */
    public final Context f19339k;

    /* renamed from: l, reason: collision with root package name */
    public final AppWidgetHost f19340l;

    /* renamed from: m, reason: collision with root package name */
    public long f19341m;

    /* renamed from: n, reason: collision with root package name */
    public long f19342n;

    /* renamed from: o, reason: collision with root package name */
    public Launcher f19343o;

    public C1661v2(Context context) {
        super(context, "launcher.db", (SQLiteDatabase.CursorFactory) null, 26);
        this.f19341m = -1L;
        this.f19342n = -1L;
        this.f19339k = context;
        this.f19340l = new AppWidgetHost(context, 1024);
        if (!A("favorites") || !A("workspaceScreens")) {
            c(getWritableDatabase(), true);
            j(getWritableDatabase(), true);
            a(getWritableDatabase());
        }
        if (this.f19341m == -1) {
            this.f19341m = LauncherProvider.e(getWritableDatabase(), "favorites");
        }
        if (this.f19342n == -1) {
            this.f19342n = LauncherProvider.e(getWritableDatabase(), "workspaceScreens");
        }
    }

    public static boolean B(SQLiteDatabase sQLiteDatabase, boolean z5) {
        sQLiteDatabase.beginTransaction();
        if (z5) {
            try {
                try {
                    sQLiteDatabase.execSQL("ALTER TABLE favorites ADD COLUMN rank INTEGER NOT NULL DEFAULT 0;");
                } catch (SQLException e) {
                    e.getMessage();
                    sQLiteDatabase.endTransaction();
                    return false;
                }
            } catch (Throwable th) {
                sQLiteDatabase.endTransaction();
                throw th;
            }
        }
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT container, MAX(cellX) FROM favorites WHERE container IN (SELECT _id FROM favorites WHERE itemType = ?) GROUP BY container;", new String[]{Integer.toString(2)});
        while (rawQuery.moveToNext()) {
            sQLiteDatabase.execSQL("UPDATE favorites SET rank=cellX+(cellY*?) WHERE container=? AND cellX IS NOT NULL AND cellY IS NOT NULL;", new Object[]{Long.valueOf(rawQuery.getLong(1) + 1), Long.valueOf(rawQuery.getLong(0))});
        }
        rawQuery.close();
        sQLiteDatabase.setTransactionSuccessful();
        sQLiteDatabase.endTransaction();
        return true;
    }

    public static void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE  IF NOT EXISTS appType (_id INTEGER PRIMARY KEY AUTOINCREMENT,appType TEXT,packageName TEXT,className TEXT,title TEXT,modified INTEGER NOT NULL DEFAULT 0,item_type INTEGER NOT NULL DEFAULT 0);");
    }

    public static boolean g(SQLiteDatabase sQLiteDatabase, String str, long j6) {
        sQLiteDatabase.beginTransaction();
        try {
            try {
                sQLiteDatabase.execSQL("ALTER TABLE favorites ADD COLUMN " + str + " INTEGER NOT NULL DEFAULT " + j6 + ";");
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
                return true;
            } catch (SQLException e) {
                e.getMessage();
                sQLiteDatabase.endTransaction();
                return false;
            }
        } catch (Throwable th) {
            sQLiteDatabase.endTransaction();
            throw th;
        }
    }

    public static void j(SQLiteDatabase sQLiteDatabase, boolean z5) {
        String str;
        if (z5) {
            str = " IF NOT EXISTS ";
        } else {
            str = "";
        }
        sQLiteDatabase.execSQL("CREATE TABLE " + str + "workspaceScreens (_id INTEGER PRIMARY KEY,screenRank INTEGER,modified INTEGER NOT NULL DEFAULT 0);");
    }

    public final boolean A(String str) {
        boolean z5 = false;
        try {
            Cursor query = getReadableDatabase().query(true, "sqlite_master", new String[]{"tbl_name"}, "tbl_name = ?", new String[]{str}, null, null, null, null, null);
            if (query.getCount() > 0) {
                z5 = true;
            }
            query.close();
            return z5;
        } catch (Throwable th) {
            th.getMessage();
            return z5;
        }
    }

    public final void c(SQLiteDatabase sQLiteDatabase, boolean z5) {
        String str;
        if (z5) {
            str = " IF NOT EXISTS ";
        } else {
            str = "";
        }
        StringBuilder p5 = AbstractC1854a.p("CREATE TABLE ", str, "favorites (_id INTEGER PRIMARY KEY,title TEXT,intent TEXT,container INTEGER,screen INTEGER,cellX INTEGER,cellY INTEGER,spanX INTEGER,spanY INTEGER,itemType INTEGER,appWidgetId INTEGER NOT NULL DEFAULT -1,isShortcut INTEGER,iconType INTEGER,iconPackage TEXT,iconResource TEXT,icon BLOB,uri TEXT,displayMode INTEGER,appWidgetProvider TEXT,modified INTEGER NOT NULL DEFAULT 0,restored INTEGER NOT NULL DEFAULT 0,profileId INTEGER DEFAULT ");
        p5.append(com.luutinhit.launcher6.compat.r.e(this.f19339k).f(com.luutinhit.launcher6.compat.q.b()));
        p5.append(",rank INTEGER NOT NULL DEFAULT 0,options INTEGER NOT NULL DEFAULT 0);");
        sQLiteDatabase.execSQL(p5.toString());
    }

    @Override // com.luutinhit.launcher6.InterfaceC1586j
    public final long generateNewItemId() {
        long j6 = this.f19341m;
        if (j6 >= 0) {
            long j7 = j6 + 1;
            this.f19341m = j7;
            return j7;
        }
        throw new RuntimeException("Error: max item id was not initialized");
    }

    @Override // com.luutinhit.launcher6.InterfaceC1586j
    public final long insertAndCheck(SQLiteDatabase sQLiteDatabase, ContentValues contentValues) {
        return LauncherProvider.b(this, sQLiteDatabase, "favorites", contentValues);
    }

    public final void l(SQLiteDatabase sQLiteDatabase) {
        SQLiteStatement sQLiteStatement;
        SQLiteStatement sQLiteStatement2;
        sQLiteDatabase.beginTransaction();
        Cursor cursor = null;
        r3 = null;
        SQLiteStatement sQLiteStatement3 = null;
        Cursor cursor2 = null;
        try {
            Cursor query = sQLiteDatabase.query("favorites", new String[]{"_id", "intent"}, "itemType=1 AND profileId=" + com.luutinhit.launcher6.compat.r.e(this.f19339k).f(com.luutinhit.launcher6.compat.q.b()), null, null, null, null);
            try {
                sQLiteStatement3 = sQLiteDatabase.compileStatement("UPDATE favorites SET itemType=0 WHERE _id=?");
                int columnIndexOrThrow = query.getColumnIndexOrThrow("_id");
                int columnIndexOrThrow2 = query.getColumnIndexOrThrow("intent");
                while (query.moveToNext()) {
                    try {
                        if (f3.y(Intent.parseUri(query.getString(columnIndexOrThrow2), 0))) {
                            sQLiteStatement3.bindLong(1, query.getLong(columnIndexOrThrow));
                            sQLiteStatement3.executeUpdateDelete();
                        }
                    } catch (URISyntaxException unused) {
                    }
                }
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
                query.close();
                if (sQLiteStatement3 != null) {
                    sQLiteStatement3.close();
                }
            } catch (SQLException unused2) {
                sQLiteStatement2 = sQLiteStatement3;
                cursor2 = query;
                sQLiteDatabase.endTransaction();
                if (cursor2 != null) {
                    cursor2.close();
                }
                if (sQLiteStatement2 != null) {
                    sQLiteStatement2.close();
                }
            } catch (Throwable th) {
                th = th;
                sQLiteStatement = sQLiteStatement3;
                cursor = query;
                sQLiteDatabase.endTransaction();
                if (cursor != null) {
                    cursor.close();
                }
                if (sQLiteStatement != null) {
                    sQLiteStatement.close();
                }
                throw th;
            }
        } catch (SQLException unused3) {
            sQLiteStatement2 = null;
        } catch (Throwable th2) {
            th = th2;
            sQLiteStatement = null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.f19341m = 1L;
        this.f19342n = 0L;
        c(sQLiteDatabase, false);
        j(sQLiteDatabase, false);
        a(sQLiteDatabase);
        AppWidgetHost appWidgetHost = this.f19340l;
        if (appWidgetHost != null) {
            appWidgetHost.deleteHost();
            new H2().execute(new RunnableC1562d(10, this));
        }
        this.f19341m = LauncherProvider.e(sQLiteDatabase, "favorites");
        Context context = this.f19339k;
        f3.u(context).edit().putBoolean("EMPTY_DATABASE_CREATED", true).apply();
        C0846k.e(context, Collections.EMPTY_LIST);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
        p(sQLiteDatabase);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x003d, code lost:
    
        if (g(r19, "restored", 0) == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        if (g(r19, "profileId", com.luutinhit.launcher6.compat.r.e(r11).f(com.luutinhit.launcher6.compat.q.b())) == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0076, code lost:
    
        if (B(r19, true) == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x010a, code lost:
    
        if (g(r19, "options", 0) != false) goto L47;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000b. Please report as an issue. */
    @Override // android.database.sqlite.SQLiteOpenHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
        SharedPreferences sharedPreferences = null;
        Context context = this.f19339k;
        switch (i6) {
            case 12:
                this.f19342n = 0L;
                j(sQLiteDatabase, false);
            case 13:
                sQLiteDatabase.beginTransaction();
                try {
                    sQLiteDatabase.execSQL("ALTER TABLE favorites ADD COLUMN appWidgetProvider TEXT;");
                    sQLiteDatabase.setTransactionSuccessful();
                    sQLiteDatabase.endTransaction();
                    sQLiteDatabase.beginTransaction();
                    try {
                        sQLiteDatabase.execSQL("ALTER TABLE favorites ADD COLUMN modified INTEGER NOT NULL DEFAULT 0;");
                        sQLiteDatabase.execSQL("ALTER TABLE workspaceScreens ADD COLUMN modified INTEGER NOT NULL DEFAULT 0;");
                        sQLiteDatabase.setTransactionSuccessful();
                        break;
                    } catch (SQLException e) {
                        e.getMessage();
                        break;
                    } finally {
                    }
                } catch (SQLException e4) {
                    e4.getMessage();
                    break;
                } finally {
                }
            case 14:
                sQLiteDatabase.beginTransaction();
                sQLiteDatabase.execSQL("ALTER TABLE favorites ADD COLUMN modified INTEGER NOT NULL DEFAULT 0;");
                sQLiteDatabase.execSQL("ALTER TABLE workspaceScreens ADD COLUMN modified INTEGER NOT NULL DEFAULT 0;");
                sQLiteDatabase.setTransactionSuccessful();
                break;
            case 15:
                break;
            case 16:
                f3.u(context).edit().putBoolean("cling_gel.workspace.dismissed", true).apply();
            case 17:
            case 18:
                sQLiteDatabase.execSQL("DELETE FROM favorites WHERE screen NOT IN (SELECT _id FROM workspaceScreens) AND container = -100");
                sQLiteDatabase.execSQL("DELETE FROM favorites WHERE container <> -100 AND container <> -101 AND container NOT IN (SELECT _id FROM favorites WHERE itemType = 2)");
            case 19:
                break;
            case 20:
                break;
            case C0898l7.zzm /* 21 */:
                sQLiteDatabase.beginTransaction();
                try {
                    try {
                        Cursor query = sQLiteDatabase.query("workspaceScreens", new String[]{"_id"}, null, null, null, null, "screenRank");
                        ArrayList arrayList = new ArrayList();
                        long j6 = 0;
                        while (query.moveToNext()) {
                            try {
                                long j7 = query.getLong(0);
                                Long valueOf = Long.valueOf(j7);
                                if (!arrayList.contains(valueOf)) {
                                    arrayList.add(valueOf);
                                    j6 = Math.max(j6, j7);
                                }
                            } catch (Throwable th) {
                                query.close();
                                throw th;
                            }
                        }
                        query.close();
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS workspaceScreens");
                        j(sQLiteDatabase, false);
                        int size = arrayList.size();
                        for (int i8 = 0; i8 < size; i8++) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("_id", (Long) arrayList.get(i8));
                            contentValues.put("screenRank", Integer.valueOf(i8));
                            int i9 = LauncherProvider.f17148m;
                            contentValues.put("modified", Long.valueOf(System.currentTimeMillis()));
                            sQLiteDatabase.insertOrThrow("workspaceScreens", null, contentValues);
                        }
                        sQLiteDatabase.setTransactionSuccessful();
                        this.f19342n = j6;
                        break;
                    } catch (SQLException e6) {
                        e6.getMessage();
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            case 22:
                break;
            case 23:
            case 24:
                com.luutinhit.launcher6.compat.r e7 = com.luutinhit.launcher6.compat.r.e(context);
                com.luutinhit.launcher6.compat.q b2 = com.luutinhit.launcher6.compat.q.b();
                for (com.luutinhit.launcher6.compat.q qVar : e7.i()) {
                    if (!b2.equals(qVar)) {
                        if (sharedPreferences == null) {
                            sharedPreferences = context.getSharedPreferences("com.luutinhit.launcher6.managedusers.prefs", 0);
                        }
                        String str = "user_folder_" + e7.f(qVar);
                        if (!sharedPreferences.contains(str)) {
                            sharedPreferences.edit().putLong(str, -1L).apply();
                        }
                    }
                }
            case 25:
                l(sQLiteDatabase);
                return;
            case 26:
                return;
            default:
                p(sQLiteDatabase);
                return;
        }
    }

    public final void p(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS favorites");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS workspaceScreens");
        onCreate(sQLiteDatabase);
    }

    public final long y() {
        long j6 = this.f19342n;
        if (j6 >= 0) {
            long j7 = j6 + 1;
            this.f19342n = j7;
            return j7;
        }
        throw new RuntimeException("Error: max screen id was not initialized");
    }

    public final int z(SQLiteDatabase sQLiteDatabase, C1594l c1594l) {
        int i6;
        ArrayList arrayList = new ArrayList();
        c1594l.f18435m = sQLiteDatabase;
        try {
            i6 = c1594l.i(c1594l.f18428d, arrayList);
        } catch (Exception unused) {
            i6 = -1;
        }
        Collections.sort(arrayList);
        ContentValues contentValues = new ContentValues();
        int size = arrayList.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            contentValues.clear();
            contentValues.put("_id", (Long) obj);
            contentValues.put("screenRank", Integer.valueOf(i7));
            if (LauncherProvider.b(this, sQLiteDatabase, "workspaceScreens", contentValues) >= 0) {
                i7++;
            } else {
                throw new RuntimeException("Failed initialize screen tablefrom default layout");
            }
        }
        this.f19341m = LauncherProvider.e(sQLiteDatabase, "favorites");
        this.f19342n = LauncherProvider.e(sQLiteDatabase, "workspaceScreens");
        return i6;
    }
}
