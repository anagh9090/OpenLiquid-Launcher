package com.luutinhit.launcher6;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import r0.AbstractC2079n;

/* loaded from: classes.dex */
public final class V0 extends AbstractC2079n {

    /* renamed from: d, reason: collision with root package name */
    public final int f17382d;
    public boolean e;

    public V0(Context context, int i6) {
        super(context, "app_icons.db", 655360 + i6, "icons");
        this.f17382d = i6;
    }

    public static void n(SQLiteDatabase sQLiteDatabase) {
        boolean z5;
        int i6;
        int i7 = 0;
        try {
            Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM sqlite_master WHERE type = 'index' AND name = ?", new String[]{"idx_icons_component_user_unique"});
            try {
                z5 = rawQuery.moveToFirst();
                try {
                    rawQuery.close();
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                if (rawQuery != null) {
                    try {
                        rawQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Throwable unused2) {
            z5 = false;
        }
        if (z5) {
            try {
                sQLiteDatabase.execSQL("DROP INDEX IF EXISTS idx_icons_component_user");
                return;
            } catch (Throwable unused3) {
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        String str = null;
        Cursor rawQuery2 = sQLiteDatabase.rawQuery("SELECT componentName, profileId FROM icons GROUP BY componentName, profileId HAVING COUNT(*) > 1", null);
        while (true) {
            try {
                i6 = 1;
                if (!rawQuery2.moveToNext()) {
                    break;
                }
                String string = rawQuery2.getString(0);
                if (string != null) {
                    arrayList.add(new Pair(string, Long.valueOf(rawQuery2.getLong(1))));
                }
            } finally {
                if (rawQuery2 != null) {
                    try {
                        rawQuery2.close();
                        throw th;
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                }
                throw th;
            }
        }
        rawQuery2.close();
        sQLiteDatabase.beginTransaction();
        try {
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                Pair pair = (Pair) obj;
                String str2 = (String) pair.first;
                String l2 = Long.toString(((Long) pair.second).longValue());
                ArrayList arrayList2 = new ArrayList();
                rawQuery2 = sQLiteDatabase.rawQuery("SELECT _id, data2, history, label FROM icons WHERE componentName = ? AND profileId = ? ORDER BY (customIcon > 0) DESC, (iconName IS NOT NULL AND iconName != '') DESC, data2 DESC, history DESC, _id DESC", new String[]{str2, l2});
                long j6 = 0;
                String str3 = str;
                String str4 = str3;
                long j7 = 0;
                int i9 = 0;
                int i10 = 0;
                long j8 = -1;
                while (rawQuery2.moveToNext()) {
                    try {
                        long j9 = rawQuery2.getLong(i7);
                        int i11 = rawQuery2.getInt(i6);
                        long j10 = rawQuery2.getLong(2);
                        String string2 = rawQuery2.getString(3);
                        if (j8 == -1) {
                            str3 = string2;
                            str4 = str3;
                            i9 = i11;
                            i10 = i9;
                            j8 = j9;
                            j6 = j10;
                            j7 = j6;
                        } else {
                            arrayList2.add(Long.valueOf(j9));
                            if (i10 <= 0 && i11 > 0) {
                                i10 = i11;
                            }
                            if (j10 > j7) {
                                j7 = j10;
                            }
                            if (TextUtils.isEmpty(str4) && !TextUtils.isEmpty(string2)) {
                                str4 = string2;
                            }
                        }
                        i7 = 0;
                        i6 = 1;
                    } finally {
                    }
                }
                rawQuery2.close();
                if (j8 != -1) {
                    ContentValues contentValues = new ContentValues();
                    if (i10 != i9) {
                        contentValues.put("data2", Integer.valueOf(i10));
                    }
                    if (j7 != j6) {
                        contentValues.put("history", Long.valueOf(j7));
                    }
                    if (str4 != null) {
                        String str5 = str4;
                        if (!str5.equals(str3)) {
                            contentValues.put("label", str5);
                        }
                    }
                    if (contentValues.size() > 0) {
                        sQLiteDatabase.update("icons", contentValues, "_id = ?", new String[]{Long.toString(j8)});
                    }
                    int size2 = arrayList2.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        Object obj2 = arrayList2.get(i12);
                        i12++;
                        sQLiteDatabase.delete("icons", "_id = ?", new String[]{Long.toString(((Long) obj2).longValue())});
                    }
                }
                i7 = 0;
                str = null;
                i6 = 1;
            }
            sQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS idx_icons_component_user_unique ON icons (componentName, profileId)");
            sQLiteDatabase.execSQL("DROP INDEX IF EXISTS idx_icons_component_user");
            sQLiteDatabase.setTransactionSuccessful();
            if (sQLiteDatabase.inTransaction()) {
                sQLiteDatabase.endTransaction();
            }
        } catch (Throwable th4) {
            if (sQLiteDatabase.inTransaction()) {
                sQLiteDatabase.endTransaction();
            }
            throw th4;
        }
    }

    @Override // r0.AbstractC2079n
    public final void a(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
        if ((i6 >> 16) == (i7 >> 16)) {
            try {
                sQLiteDatabase.execSQL("UPDATE icons SET lastUpdated = 0, version = 0");
                return;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        super.a(sQLiteDatabase, i6, i7);
    }

    @Override // r0.AbstractC2079n
    public final void g(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS icons (_id INTEGER PRIMARY KEY AUTOINCREMENT, componentName TEXT NOT NULL, profileId INTEGER NOT NULL, lastUpdated INTEGER NOT NULL DEFAULT 0, version INTEGER NOT NULL DEFAULT 0, icon BLOB, icon_low_res BLOB, label TEXT, system_state TEXT, history INTEGER NOT NULL DEFAULT 0,customIcon INTEGER NOT NULL DEFAULT 0,iconName TEXT, data1 INTEGER NOT NULL DEFAULT 0,data2 INTEGER NOT NULL DEFAULT 0,data3 INTEGER NOT NULL DEFAULT 0,data4 TEXT, data5 TEXT, data6 TEXT);");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS idx_icons_component_user_unique ON icons (componentName, profileId);");
    }

    @Override // r0.AbstractC2079n
    public final void h(SQLiteDatabase sQLiteDatabase) {
        if (!this.e && !sQLiteDatabase.isReadOnly()) {
            try {
                n(sQLiteDatabase);
                this.e = true;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }
}
