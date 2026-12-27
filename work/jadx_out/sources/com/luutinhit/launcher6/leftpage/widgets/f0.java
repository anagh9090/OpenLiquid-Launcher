package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.UriPermission;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.net.Uri;
import com.google.android.gms.internal.ads.Up;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class f0 extends SQLiteOpenHelper {

    /* renamed from: m, reason: collision with root package name */
    public static volatile f0 f18861m;

    /* renamed from: k, reason: collision with root package name */
    public final Set f18862k;

    /* renamed from: l, reason: collision with root package name */
    public final ConcurrentHashMap f18863l;

    public f0(Context context) {
        super(context.getApplicationContext(), "photo_widget_uris.db", (SQLiteDatabase.CursorFactory) null, 1);
        this.f18862k = Collections.newSetFromMap(new ConcurrentHashMap());
        this.f18863l = new ConcurrentHashMap();
    }

    public static f0 c(Context context) {
        f0 f0Var;
        f0 f0Var2 = f18861m;
        if (f0Var2 == null) {
            synchronized (f0.class) {
                try {
                    f0Var = f18861m;
                    if (f0Var == null) {
                        f0Var = new f0(context);
                        f18861m = f0Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return f0Var;
        }
        return f0Var2;
    }

    public final ArrayList a(int i6) {
        ArrayList arrayList = new ArrayList();
        if (i6 > 0) {
            try {
                Cursor rawQuery = getReadableDatabase().rawQuery("SELECT uri FROM widget_photos ORDER BY RANDOM() LIMIT ?", new String[]{String.valueOf(i6)});
                while (rawQuery.moveToNext()) {
                    try {
                        String string = rawQuery.getString(0);
                        if (string != null && !string.isEmpty()) {
                            arrayList.add(string);
                        }
                    } finally {
                    }
                }
                rawQuery.close();
                return arrayList;
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    public final int g(int i6) {
        Cursor rawQuery;
        if (i6 <= 0) {
            return 0;
        }
        try {
            rawQuery = getReadableDatabase().rawQuery("SELECT photo_count FROM widget_meta WHERE widget_id = ?", new String[]{String.valueOf(i6)});
            try {
            } finally {
            }
        } catch (Exception unused) {
        }
        if (rawQuery.moveToFirst()) {
            int i7 = rawQuery.getInt(0);
            rawQuery.close();
            return i7;
        }
        rawQuery.close();
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(Context context, int i6) {
        boolean z5;
        String str;
        boolean z6;
        boolean z7;
        Set<String> stringSet;
        String string;
        int i7;
        if (i6 > 0) {
            Integer valueOf = Integer.valueOf(i6);
            Set set = this.f18862k;
            if (!set.contains(valueOf)) {
                Context applicationContext = context.getApplicationContext();
                SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("photo_widget_prefs", 0);
                SharedPreferences x2 = e5.b.x(applicationContext);
                if (g(i6) > 0) {
                    if (sharedPreferences.contains("selected_photo_uris_" + i6)) {
                        sharedPreferences.edit().remove("selected_photo_uris_" + i6).apply();
                    }
                    if (x2.contains("appwidget_" + i6)) {
                        x2.edit().remove("appwidget_" + i6).apply();
                    }
                    set.add(Integer.valueOf(i6));
                    return;
                }
                String j6 = Up.j(i6, "selected_photo_uris_");
                String j7 = Up.j(i6, "appwidget_");
                LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                Set<String> stringSet2 = sharedPreferences.getStringSet(j6, null);
                boolean z8 = true;
                if (stringSet2 != null && !stringSet2.isEmpty()) {
                    linkedHashSet.addAll(new ArrayList(stringSet2));
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (linkedHashSet.isEmpty()) {
                    int i8 = PhotoWidget.f18762k1;
                    if (i6 > 1000000) {
                        i7 = i6 - 1000000;
                    } else {
                        i7 = -1;
                    }
                    if (i7 > 0) {
                        str = Up.j(i7, "selected_photo_uris_");
                        Set<String> stringSet3 = sharedPreferences.getStringSet(str, null);
                        if (stringSet3 != null && !stringSet3.isEmpty()) {
                            linkedHashSet.addAll(new ArrayList(stringSet3));
                            z6 = true;
                            if (!linkedHashSet.isEmpty() && (string = x2.getString(j7, null)) != null && !string.isEmpty()) {
                                linkedHashSet.add(string);
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (!linkedHashSet.isEmpty() && (stringSet = sharedPreferences.getStringSet("selected_photo_uris", null)) != null && !stringSet.isEmpty()) {
                                linkedHashSet.addAll(new ArrayList(stringSet));
                            } else {
                                z8 = false;
                            }
                            if (!linkedHashSet.isEmpty()) {
                                ArrayList arrayList = new ArrayList(linkedHashSet.size());
                                for (String str2 : linkedHashSet) {
                                    if (str2 != null && !str2.isEmpty()) {
                                        arrayList.add(str2);
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    p(i6, arrayList);
                                    if (z5 || z6 || z8) {
                                        SharedPreferences.Editor edit = sharedPreferences.edit();
                                        if (z5) {
                                            edit.remove(j6);
                                        }
                                        if (z6) {
                                            edit.remove(str);
                                        }
                                        if (z8) {
                                            edit.remove("selected_photo_uris");
                                        }
                                        edit.apply();
                                    }
                                    if (z7) {
                                        x2.edit().remove(j7).apply();
                                    }
                                }
                            }
                            set.add(Integer.valueOf(i6));
                        }
                        z6 = false;
                        if (!linkedHashSet.isEmpty()) {
                        }
                        z7 = false;
                        if (!linkedHashSet.isEmpty()) {
                        }
                        z8 = false;
                        if (!linkedHashSet.isEmpty()) {
                        }
                        set.add(Integer.valueOf(i6));
                    }
                }
                str = null;
                z6 = false;
                if (!linkedHashSet.isEmpty()) {
                }
                z7 = false;
                if (!linkedHashSet.isEmpty()) {
                }
                z8 = false;
                if (!linkedHashSet.isEmpty()) {
                }
                set.add(Integer.valueOf(i6));
            }
        }
    }

    public final void l(Context context) {
        boolean z5;
        Cursor rawQuery;
        try {
            List<UriPermission> persistedUriPermissions = context.getContentResolver().getPersistedUriPermissions();
            if (!persistedUriPermissions.isEmpty()) {
                Iterator<UriPermission> it = persistedUriPermissions.iterator();
                while (it.hasNext()) {
                    Uri uri = it.next().getUri();
                    if (uri != null) {
                        try {
                            rawQuery = getReadableDatabase().rawQuery("SELECT 1 FROM widget_photos WHERE uri = ? LIMIT 1", new String[]{uri.toString()});
                        } catch (Exception unused) {
                            z5 = true;
                        }
                        try {
                            z5 = rawQuery.moveToFirst();
                            rawQuery.close();
                            if (!z5) {
                                try {
                                    context.getContentResolver().releasePersistableUriPermission(uri, 1);
                                } catch (Throwable unused2) {
                                }
                            }
                        } catch (Throwable th) {
                            if (rawQuery != null) {
                                try {
                                    rawQuery.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                            break;
                        }
                    }
                }
            }
        } catch (Throwable unused3) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        super.onConfigure(sQLiteDatabase);
        sQLiteDatabase.enableWriteAheadLogging();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS widget_photos (widget_id INTEGER NOT NULL, idx INTEGER NOT NULL, uri TEXT NOT NULL, PRIMARY KEY (widget_id, idx))");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS widget_meta (widget_id INTEGER PRIMARY KEY, photo_count INTEGER NOT NULL)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS idx_widget_photos_uri ON widget_photos (uri)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
    }

    public final void p(int i6, ArrayList arrayList) {
        if (i6 <= 0) {
            return;
        }
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            String valueOf = String.valueOf(i6);
            writableDatabase.delete("widget_photos", "widget_id = ?", new String[]{valueOf});
            writableDatabase.delete("widget_meta", "widget_id = ?", new String[]{valueOf});
            if (!arrayList.isEmpty()) {
                SQLiteStatement compileStatement = writableDatabase.compileStatement("INSERT INTO widget_photos (widget_id, idx, uri) VALUES (?, ?, ?)");
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    try {
                        compileStatement.clearBindings();
                        compileStatement.bindLong(1, i6);
                        compileStatement.bindLong(2, i7);
                        compileStatement.bindString(3, (String) arrayList.get(i7));
                        compileStatement.executeInsert();
                    } finally {
                    }
                }
                compileStatement.close();
                compileStatement = writableDatabase.compileStatement("INSERT INTO widget_meta (widget_id, photo_count) VALUES (?, ?)");
                try {
                    compileStatement.bindLong(1, i6);
                    compileStatement.bindLong(2, arrayList.size());
                    compileStatement.executeInsert();
                    compileStatement.close();
                } finally {
                }
            }
            writableDatabase.setTransactionSuccessful();
            this.f18862k.add(Integer.valueOf(i6));
            boolean isEmpty = arrayList.isEmpty();
            ConcurrentHashMap concurrentHashMap = this.f18863l;
            if (isEmpty) {
                concurrentHashMap.remove(Integer.valueOf(i6));
            } else if (!arrayList.contains(concurrentHashMap.get(Integer.valueOf(i6)))) {
                concurrentHashMap.remove(Integer.valueOf(i6));
            }
            writableDatabase.endTransaction();
        } catch (Throwable th) {
            writableDatabase.endTransaction();
            throw th;
        }
    }
}
