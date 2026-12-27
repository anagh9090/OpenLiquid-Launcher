package com.luutinhit.launcher6;

import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentProviderResult;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Process;
import android.os.StrictMode;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import java.lang.ref.WeakReference;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;

/* loaded from: classes.dex */
public class LauncherProvider extends ContentProvider {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f17148m = 0;

    /* renamed from: k, reason: collision with root package name */
    public Launcher f17149k;

    /* renamed from: l, reason: collision with root package name */
    public C1661v2 f17150l;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0097 A[Catch: all -> 0x00a5, TRY_LEAVE, TryCatch #1 {all -> 0x00a5, blocks: (B:16:0x004a, B:18:0x0052, B:73:0x005d, B:75:0x0063, B:77:0x0069, B:22:0x0074, B:24:0x007a, B:26:0x0091, B:28:0x0097, B:31:0x009f, B:32:0x00a8, B:34:0x00ae, B:38:0x00b4, B:40:0x00ba, B:42:0x00c0, B:46:0x00c7, B:49:0x00cd, B:52:0x00d3, B:55:0x00d9, B:58:0x00df, B:70:0x00e8, B:81:0x0070), top: B:15:0x004a, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long b(C1661v2 c1661v2, SQLiteDatabase sQLiteDatabase, String str, ContentValues contentValues) {
        Intent parseUri;
        ComponentName component;
        String flattenToString;
        Cursor query;
        String str2;
        ComponentName component2;
        if (contentValues != null) {
            if (!str.equals("appType")) {
                if (contentValues.containsKey("_id")) {
                    c1661v2.getClass();
                    long longValue = contentValues.getAsLong("_id").longValue();
                    if (str.equals("workspaceScreens")) {
                        c1661v2.f19342n = Math.max(longValue, c1661v2.f19342n);
                    } else {
                        c1661v2.f19341m = Math.max(longValue, c1661v2.f19341m);
                    }
                } else {
                    throw new RuntimeException("Error: attempting to add item without specifying an id");
                }
            }
            try {
                if (str.equals("favorites")) {
                    String asString = contentValues.getAsString("title");
                    String asString2 = contentValues.getAsString("intent");
                    if (asString2 != null) {
                        try {
                            parseUri = Intent.parseUri(asString2, 0);
                        } catch (URISyntaxException e) {
                            e.printStackTrace();
                        }
                        if (parseUri != null && (component = parseUri.getComponent()) != null) {
                            flattenToString = component.flattenToString();
                            if (!TextUtils.isEmpty(str) && (query = sQLiteDatabase.query(str, new String[]{"title", "intent"}, "itemType = ? AND title = ?", new String[]{"0", asString}, null, null, null)) != null) {
                                while (query.moveToNext()) {
                                    int columnIndex = query.getColumnIndex("title");
                                    String str3 = "";
                                    if (columnIndex < 0) {
                                        str2 = "";
                                    } else {
                                        str2 = query.getString(columnIndex);
                                    }
                                    int columnIndex2 = query.getColumnIndex("intent");
                                    if (columnIndex2 >= 0) {
                                        String string = query.getString(columnIndex2);
                                        if (string != null) {
                                            try {
                                                Intent parseUri2 = Intent.parseUri(string, 0);
                                                if (parseUri2 != null && (component2 = parseUri2.getComponent()) != null) {
                                                    str3 = component2.flattenToString();
                                                }
                                            } catch (URISyntaxException e4) {
                                                e4.printStackTrace();
                                            }
                                        }
                                        str3 = null;
                                    }
                                    if (flattenToString != null && !TextUtils.isEmpty(str3) && flattenToString.equals(str3) && !TextUtils.isEmpty(str2) && str2.equals(asString)) {
                                        return -1L;
                                    }
                                }
                                query.close();
                            }
                        }
                    }
                    flattenToString = null;
                    if (!TextUtils.isEmpty(str)) {
                        while (query.moveToNext()) {
                        }
                        query.close();
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
            return sQLiteDatabase.insert(str, null, contentValues);
        }
        throw new RuntimeException("Error: attempting to insert null values");
    }

    public static long e(SQLiteDatabase sQLiteDatabase, String str) {
        long j6;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT MAX(_id) FROM ".concat(str), null);
        if (rawQuery != null && rawQuery.moveToNext()) {
            j6 = rawQuery.getLong(0);
        } else {
            j6 = -1;
        }
        if (rawQuery != null) {
            rawQuery.close();
        }
        if (j6 != -1) {
            return j6;
        }
        throw new RuntimeException("Error: could not query max id in ".concat(str));
    }

    public static void i() {
        T1 t12;
        if (f3.f18255h && Binder.getCallingPid() != Process.myPid() && (t12 = T1.f17364j) != null) {
            LauncherModel launcherModel = t12.f17365a;
            launcherModel.y(false);
            InterfaceC1597l2 m5 = launcherModel.m();
            if (m5 != null && !m5.setLoadOnResume()) {
                launcherModel.C(-1001, 0);
            }
        }
    }

    public final synchronized void a() {
        C1661v2 c1661v2 = this.f17150l;
        c1661v2.p(c1661v2.getWritableDatabase());
    }

    @Override // android.content.ContentProvider
    public final ContentProviderResult[] applyBatch(ArrayList arrayList) {
        SQLiteDatabase writableDatabase = this.f17150l.getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            ContentProviderResult[] applyBatch = super.applyBatch(arrayList);
            writableDatabase.setTransactionSuccessful();
            i();
            return applyBatch;
        } finally {
            writableDatabase.endTransaction();
        }
    }

    @Override // android.content.ContentProvider
    public final int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        if (uri.getPathSegments().size() == 1) {
            String str = uri.getPathSegments().get(0);
            SQLiteDatabase writableDatabase = this.f17150l.getWritableDatabase();
            writableDatabase.beginTransaction();
            try {
                int length = contentValuesArr.length;
                for (int i6 = 0; i6 < length; i6++) {
                    contentValuesArr[i6].put("modified", Long.valueOf(System.currentTimeMillis()));
                    if (b(this.f17150l, writableDatabase, str, contentValuesArr[i6]) < 0) {
                        return 0;
                    }
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                h();
                i();
                return contentValuesArr.length;
            } finally {
                writableDatabase.endTransaction();
            }
        }
        throw new IllegalArgumentException(Up.k(uri, "Invalid URI: "));
    }

    public final void c() {
        C1661v2 c1661v2 = this.f17150l;
        c1661v2.p(c1661v2.getWritableDatabase());
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        if (Binder.getCallingUid() == Process.myUid()) {
            str.getClass();
            if (!str.equals("get_boolean_setting")) {
                if (!str.equals("set_boolean_setting")) {
                    return null;
                }
                boolean z5 = bundle.getBoolean("value");
                f3.u(getContext()).edit().putBoolean(str2, z5).apply();
                Launcher launcher = this.f17149k;
                if (launcher != null) {
                    launcher.onSettingsChanged(str2, z5);
                }
                if (bundle.getBoolean("notify_backup")) {
                    LauncherBackupAgentHelper.a(getContext());
                }
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("value", z5);
                return bundle2;
            }
            Bundle bundle3 = new Bundle();
            if ("pref_allowRotation".equals(str2)) {
                Context context = getContext();
                Rect rect = f3.f18250a;
                bundle3.putBoolean("value", f3.u(context).getBoolean("pref_allowRotation", C1555b0.j(context)));
                return bundle3;
            }
            bundle3.putBoolean("value", f3.u(getContext()).getBoolean(str2, bundle.getBoolean("default_value")));
            return bundle3;
        }
        return null;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        SQLiteDatabase writableDatabase = this.f17150l.getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            try {
                Cursor query = writableDatabase.query("favorites", new String[]{"_id"}, "itemType = 2 AND _id NOT IN (SELECT container FROM favorites)", null, null, null, null);
                while (query.moveToNext()) {
                    arrayList.add(Long.valueOf(query.getLong(0)));
                }
                query.close();
                if (arrayList.size() > 0) {
                    writableDatabase.delete("favorites", f3.e(arrayList), null);
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
                return arrayList;
            } catch (SQLException e) {
                e.getMessage();
                arrayList.clear();
                writableDatabase.endTransaction();
                return arrayList;
            }
        } catch (Throwable th) {
            writableDatabase.endTransaction();
            throw th;
        }
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        String str2;
        if (uri.getPathSegments().size() == 1) {
            str2 = uri.getPathSegments().get(0);
        } else if (uri.getPathSegments().size() == 2) {
            if (TextUtils.isEmpty(str)) {
                String str3 = uri.getPathSegments().get(0);
                strArr = null;
                str = "_id=" + ContentUris.parseId(uri);
                str2 = str3;
            } else {
                throw new UnsupportedOperationException(Up.k(uri, "WHERE clause not supported: "));
            }
        } else {
            throw new IllegalArgumentException(Up.k(uri, "Invalid URI: "));
        }
        int delete = this.f17150l.getWritableDatabase().delete(str2, str, strArr);
        if (delete > 0) {
            h();
        }
        i();
        return delete;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bd A[Catch: all -> 0x0072, TryCatch #1 {all -> 0x0072, blocks: (B:3:0x0001, B:5:0x0012, B:9:0x004d, B:13:0x0064, B:15:0x0077, B:17:0x0085, B:19:0x0097, B:21:0x00aa, B:25:0x00bd, B:26:0x00db, B:29:0x00ec, B:30:0x0115, B:32:0x0019, B:35:0x0030, B:38:0x0038), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004d A[Catch: all -> 0x0072, TRY_ENTER, TryCatch #1 {all -> 0x0072, blocks: (B:3:0x0001, B:5:0x0012, B:9:0x004d, B:13:0x0064, B:15:0x0077, B:17:0x0085, B:19:0x0097, B:21:0x00aa, B:25:0x00bd, B:26:0x00db, B:29:0x00ec, B:30:0x0115, B:32:0x0019, B:35:0x0030, B:38:0x0038), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void f() {
        String string;
        C1594l c6;
        C1661v2 c1661v2;
        P2 c7;
        Resources resources;
        int identifier;
        try {
            boolean z5 = false;
            if (f3.u(getContext()).getBoolean("EMPTY_DATABASE_CREATED", false)) {
                C1594l c1594l = null;
                if (f3.f18261n) {
                    Context context = getContext();
                    Bundle applicationRestrictions = ((UserManager) context.getSystemService("user")).getApplicationRestrictions(context.getPackageName());
                    if (applicationRestrictions != null && (string = applicationRestrictions.getString("workspace.configuration.package.name")) != null) {
                        try {
                            Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(string);
                            C1661v2 c1661v22 = this.f17150l;
                            c6 = C1594l.c(context, string, resourcesForApplication, c1661v22.f19340l, c1661v22);
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        if (c6 == null) {
                            Context context2 = getContext();
                            C1661v2 c1661v23 = this.f17150l;
                            AppWidgetHost appWidgetHost = c1661v23.f19340l;
                            String str = C1594l.f18424n;
                            Pair r5 = f3.r(context2.getPackageManager(), "android.autoinstalls.config.action.PLAY_AUTO_INSTALL");
                            if (r5 != null) {
                                c1594l = C1594l.c(context2, (String) r5.first, (Resources) r5.second, appWidgetHost, c1661v23);
                            }
                            c6 = c1594l;
                        }
                        if (c6 == null && (c7 = P2.c(getContext().getPackageManager())) != null && ((Resources) c7.f17277m).getIdentifier("partner_default_layout", "xml", (String) c7.f17276l) != 0 && (identifier = (resources = (Resources) c7.f17277m).getIdentifier("partner_default_layout", "xml", (String) c7.f17276l)) != 0) {
                            Context context3 = getContext();
                            C1661v2 c1661v24 = this.f17150l;
                            c6 = new Z(context3, c1661v24.f19340l, c1661v24, resources, identifier);
                        }
                        if (c6 != null) {
                            z5 = true;
                        }
                        if (c6 == null) {
                            int i6 = T1.b().e.f18290p;
                            Context context4 = getContext();
                            C1661v2 c1661v25 = this.f17150l;
                            c6 = new Z(context4, c1661v25.f19340l, c1661v25, getContext().getResources(), i6);
                        }
                        a();
                        c1661v2 = this.f17150l;
                        if (c1661v2.z(c1661v2.getWritableDatabase(), c6) <= 0 && z5) {
                            a();
                            C1661v2 c1661v26 = this.f17150l;
                            SQLiteDatabase writableDatabase = c1661v26.getWritableDatabase();
                            int i7 = T1.b().e.f18290p;
                            Context context5 = getContext();
                            C1661v2 c1661v27 = this.f17150l;
                            c1661v26.z(writableDatabase, new Z(context5, c1661v27.f19340l, c1661v27, getContext().getResources(), i7));
                        }
                        f3.u(getContext()).edit().remove("EMPTY_DATABASE_CREATED").apply();
                    }
                }
                c6 = null;
                if (c6 == null) {
                }
                if (c6 == null) {
                    Context context32 = getContext();
                    C1661v2 c1661v242 = this.f17150l;
                    c6 = new Z(context32, c1661v242.f19340l, c1661v242, resources, identifier);
                }
                if (c6 != null) {
                }
                if (c6 == null) {
                }
                a();
                c1661v2 = this.f17150l;
                if (c1661v2.z(c1661v2.getWritableDatabase(), c6) <= 0) {
                    a();
                    C1661v2 c1661v262 = this.f17150l;
                    SQLiteDatabase writableDatabase2 = c1661v262.getWritableDatabase();
                    int i72 = T1.b().e.f18290p;
                    Context context52 = getContext();
                    C1661v2 c1661v272 = this.f17150l;
                    c1661v262.z(writableDatabase2, new Z(context52, c1661v272.f19340l, c1661v272, getContext().getResources(), i72));
                }
                f3.u(getContext()).edit().remove("EMPTY_DATABASE_CREATED").apply();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0357 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:13:0x009f, B:15:0x00a5, B:16:0x0143, B:18:0x014b, B:24:0x0162, B:26:0x018d, B:28:0x0193, B:30:0x01b5, B:35:0x01d3, B:39:0x0205, B:40:0x020f, B:45:0x022e, B:46:0x0232, B:48:0x023c, B:50:0x0246, B:54:0x026d, B:57:0x027f, B:59:0x0298, B:60:0x02a0, B:61:0x02b4, B:63:0x0357, B:66:0x0366, B:67:0x0394, B:69:0x03a0, B:71:0x03a8, B:75:0x0267, B:78:0x02a6, B:82:0x01a4, B:89:0x03d1, B:91:0x03e8, B:93:0x03fa, B:95:0x0402, B:99:0x0408, B:101:0x041e, B:103:0x0427, B:109:0x0434, B:111:0x0449, B:113:0x0464, B:115:0x0481, B:116:0x0483, B:118:0x0487, B:124:0x048e, B:126:0x0496, B:142:0x04ba, B:146:0x04dc, B:147:0x04df, B:153:0x04d8, B:154:0x04e5, B:163:0x050a, B:170:0x051c, B:165:0x0525, B:166:0x0528, B:158:0x04eb, B:169:0x0519), top: B:12:0x009f, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0366 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:13:0x009f, B:15:0x00a5, B:16:0x0143, B:18:0x014b, B:24:0x0162, B:26:0x018d, B:28:0x0193, B:30:0x01b5, B:35:0x01d3, B:39:0x0205, B:40:0x020f, B:45:0x022e, B:46:0x0232, B:48:0x023c, B:50:0x0246, B:54:0x026d, B:57:0x027f, B:59:0x0298, B:60:0x02a0, B:61:0x02b4, B:63:0x0357, B:66:0x0366, B:67:0x0394, B:69:0x03a0, B:71:0x03a8, B:75:0x0267, B:78:0x02a6, B:82:0x01a4, B:89:0x03d1, B:91:0x03e8, B:93:0x03fa, B:95:0x0402, B:99:0x0408, B:101:0x041e, B:103:0x0427, B:109:0x0434, B:111:0x0449, B:113:0x0464, B:115:0x0481, B:116:0x0483, B:118:0x0487, B:124:0x048e, B:126:0x0496, B:142:0x04ba, B:146:0x04dc, B:147:0x04df, B:153:0x04d8, B:154:0x04e5, B:163:0x050a, B:170:0x051c, B:165:0x0525, B:166:0x0528, B:158:0x04eb, B:169:0x0519), top: B:12:0x009f, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03a0 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:13:0x009f, B:15:0x00a5, B:16:0x0143, B:18:0x014b, B:24:0x0162, B:26:0x018d, B:28:0x0193, B:30:0x01b5, B:35:0x01d3, B:39:0x0205, B:40:0x020f, B:45:0x022e, B:46:0x0232, B:48:0x023c, B:50:0x0246, B:54:0x026d, B:57:0x027f, B:59:0x0298, B:60:0x02a0, B:61:0x02b4, B:63:0x0357, B:66:0x0366, B:67:0x0394, B:69:0x03a0, B:71:0x03a8, B:75:0x0267, B:78:0x02a6, B:82:0x01a4, B:89:0x03d1, B:91:0x03e8, B:93:0x03fa, B:95:0x0402, B:99:0x0408, B:101:0x041e, B:103:0x0427, B:109:0x0434, B:111:0x0449, B:113:0x0464, B:115:0x0481, B:116:0x0483, B:118:0x0487, B:124:0x048e, B:126:0x0496, B:142:0x04ba, B:146:0x04dc, B:147:0x04df, B:153:0x04d8, B:154:0x04e5, B:163:0x050a, B:170:0x051c, B:165:0x0525, B:166:0x0528, B:158:0x04eb, B:169:0x0519), top: B:12:0x009f, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03a8 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:13:0x009f, B:15:0x00a5, B:16:0x0143, B:18:0x014b, B:24:0x0162, B:26:0x018d, B:28:0x0193, B:30:0x01b5, B:35:0x01d3, B:39:0x0205, B:40:0x020f, B:45:0x022e, B:46:0x0232, B:48:0x023c, B:50:0x0246, B:54:0x026d, B:57:0x027f, B:59:0x0298, B:60:0x02a0, B:61:0x02b4, B:63:0x0357, B:66:0x0366, B:67:0x0394, B:69:0x03a0, B:71:0x03a8, B:75:0x0267, B:78:0x02a6, B:82:0x01a4, B:89:0x03d1, B:91:0x03e8, B:93:0x03fa, B:95:0x0402, B:99:0x0408, B:101:0x041e, B:103:0x0427, B:109:0x0434, B:111:0x0449, B:113:0x0464, B:115:0x0481, B:116:0x0483, B:118:0x0487, B:124:0x048e, B:126:0x0496, B:142:0x04ba, B:146:0x04dc, B:147:0x04df, B:153:0x04d8, B:154:0x04e5, B:163:0x050a, B:170:0x051c, B:165:0x0525, B:166:0x0528, B:158:0x04eb, B:169:0x0519), top: B:12:0x009f, inners: #1, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0361  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 15 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        Cursor cursor;
        String str;
        SQLiteDatabase sQLiteDatabase;
        C1661v2 c1661v2;
        String str2;
        int i6;
        int i7;
        SparseArray sparseArray;
        int i8;
        SparseArray sparseArray2;
        int i9;
        int i10;
        int i11;
        com.luutinhit.launcher6.compat.q qVar;
        long j6;
        String str3;
        int i12;
        int i13;
        SparseArray sparseArray3;
        String str4;
        String str5;
        String str6;
        int i14;
        String str7;
        ArrayList arrayList;
        ArrayList arrayList2;
        Intent parseUri;
        ComponentName component;
        boolean e;
        C1661v2 c1661v22 = this.f17150l;
        SQLiteDatabase writableDatabase = c1661v22.getWritableDatabase();
        Uri parse = Uri.parse(getContext().getString(R.string.old_launcher_provider_uri));
        ContentResolver contentResolver = c1661v22.f19339k.getContentResolver();
        String str8 = "intent";
        C1661v2 c1661v23 = c1661v22;
        String str9 = "title";
        SQLiteDatabase sQLiteDatabase2 = writableDatabase;
        try {
            cursor = contentResolver.query(parse, null, null, null, "title ASC");
        } catch (Exception unused) {
            cursor = null;
        }
        if (cursor == null) {
            str = "favorites";
            sQLiteDatabase = sQLiteDatabase2;
            c1661v2 = c1661v23;
            str2 = "workspaceScreens";
            i6 = 0;
            i7 = 0;
        } else {
            try {
            } catch (Throwable th) {
                cursor.close();
                throw th;
            }
            if (cursor.getCount() <= 0) {
                str = "favorites";
                sQLiteDatabase = sQLiteDatabase2;
                c1661v2 = c1661v23;
                str2 = "workspaceScreens";
                i6 = 0;
                i7 = 0;
            } else {
                int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_id");
                int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(str8);
                String str10 = "workspaceScreens";
                int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow(str9);
                String str11 = "favorites";
                int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("iconType");
                String str12 = "iconType";
                int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow("icon");
                String str13 = "icon";
                int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow("iconPackage");
                String str14 = "iconPackage";
                int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow("iconResource");
                String str15 = "iconResource";
                int columnIndexOrThrow8 = cursor.getColumnIndexOrThrow("container");
                String str16 = "container";
                int columnIndexOrThrow9 = cursor.getColumnIndexOrThrow("itemType");
                String str17 = "itemType";
                int columnIndexOrThrow10 = cursor.getColumnIndexOrThrow("screen");
                String str18 = "screen";
                int i15 = columnIndexOrThrow7;
                int columnIndexOrThrow11 = cursor.getColumnIndexOrThrow("cellX");
                String str19 = "cellX";
                int i16 = columnIndexOrThrow6;
                int columnIndexOrThrow12 = cursor.getColumnIndexOrThrow("cellY");
                String str20 = "cellY";
                int i17 = columnIndexOrThrow5;
                String str21 = "uri";
                int columnIndexOrThrow13 = cursor.getColumnIndexOrThrow("uri");
                String str22 = "displayMode";
                int columnIndexOrThrow14 = cursor.getColumnIndexOrThrow("displayMode");
                int columnIndex = cursor.getColumnIndex("profileId");
                String str23 = "profileId";
                C1576g1 c1576g1 = T1.b().e;
                int i18 = columnIndexOrThrow4;
                int i19 = c1576g1.f18280d;
                int i20 = c1576g1.f18279c;
                int i21 = c1576g1.f18285k;
                C1576g1 c1576g12 = c1576g1;
                HashSet hashSet = new HashSet(cursor.getCount());
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                SparseArray sparseArray4 = new SparseArray();
                while (true) {
                    sparseArray = sparseArray4;
                    if (!cursor.moveToNext()) {
                        break;
                    }
                    int i22 = cursor.getInt(columnIndexOrThrow9);
                    int i23 = columnIndexOrThrow9;
                    String str24 = str9;
                    if (i22 != 0 && i22 != 1 && i22 != 2) {
                        sparseArray4 = sparseArray;
                        columnIndexOrThrow9 = i23;
                        str9 = str24;
                    } else {
                        int i24 = cursor.getInt(columnIndexOrThrow11);
                        int i25 = cursor.getInt(columnIndexOrThrow12);
                        int i26 = columnIndexOrThrow12;
                        int i27 = cursor.getInt(columnIndexOrThrow10);
                        int i28 = columnIndexOrThrow10;
                        int i29 = cursor.getInt(columnIndexOrThrow8);
                        int i30 = columnIndexOrThrow8;
                        String string = cursor.getString(columnIndexOrThrow2);
                        int i31 = columnIndexOrThrow2;
                        C1661v2 c1661v24 = c1661v23;
                        int i32 = columnIndexOrThrow11;
                        com.luutinhit.launcher6.compat.r e4 = com.luutinhit.launcher6.compat.r.e(c1661v24.f19339k);
                        String str25 = str8;
                        if (columnIndex != -1 && !cursor.isNull(columnIndex)) {
                            i11 = -1;
                            i10 = columnIndex;
                            j6 = cursor.getInt(columnIndex);
                            qVar = e4.h(j6);
                        } else {
                            i10 = columnIndex;
                            i11 = -1;
                            com.luutinhit.launcher6.compat.q b2 = com.luutinhit.launcher6.compat.q.b();
                            long f6 = e4.f(b2);
                            qVar = b2;
                            j6 = f6;
                        }
                        if (qVar == null) {
                            Launcher.addDumpLog("LauncherProvider", "skipping deleted user", true);
                        } else {
                            long j7 = j6;
                            StringBuilder sb = new StringBuilder();
                            sb.append("migrating \"");
                            sb.append(cursor.getString(columnIndexOrThrow3));
                            sb.append("\" (");
                            sb.append(i24);
                            sb.append(",");
                            sb.append(i25);
                            sb.append("@");
                            Uri uri = AbstractC1677z2.f19645a;
                            if (i29 != -101) {
                                if (i29 != -100) {
                                    str3 = String.valueOf(i29);
                                } else {
                                    str3 = "desktop";
                                }
                            } else {
                                str3 = "hotseat";
                            }
                            sb.append(str3);
                            sb.append("/");
                            sb.append(i27);
                            sb.append("): ");
                            sb.append(string);
                            Launcher.addDumpLog("LauncherProvider", sb.toString(), true);
                            if (i22 != 2) {
                                try {
                                    parseUri = Intent.parseUri(string, 0);
                                    component = parseUri.getComponent();
                                } catch (URISyntaxException unused2) {
                                    Launcher.addDumpLog("LauncherProvider", "skipping invalid intent uri", true);
                                }
                                if (TextUtils.isEmpty(string)) {
                                    Launcher.addDumpLog("LauncherProvider", "skipping empty intent", true);
                                } else {
                                    if (component != null) {
                                        i12 = i25;
                                        Context context = c1661v24.f19339k;
                                        HandlerThread handlerThread = LauncherModel.f17119A;
                                        Objects.toString(context);
                                        Objects.toString(component);
                                        Objects.toString(qVar);
                                        com.luutinhit.launcher6.compat.j c6 = com.luutinhit.launcher6.compat.j.c(context);
                                        i13 = i24;
                                        if (!c6.f(component.getPackageName(), qVar)) {
                                            e = false;
                                        } else {
                                            e = c6.e(component, qVar);
                                        }
                                        if (!e) {
                                            Launcher.addDumpLog("LauncherProvider", "skipping item whose component no longer exists.", true);
                                        }
                                    } else {
                                        i12 = i25;
                                        i13 = i24;
                                    }
                                    if (i29 == -100) {
                                        parseUri.setPackage(null);
                                        int flags = parseUri.getFlags();
                                        parseUri.setFlags(0);
                                        String uri2 = parseUri.toUri(0);
                                        parseUri.setFlags(flags);
                                        if (hashSet.contains(uri2)) {
                                            Launcher.addDumpLog("LauncherProvider", "skipping duplicate", true);
                                        } else {
                                            hashSet.add(uri2);
                                            ContentValues contentValues = new ContentValues(cursor.getColumnCount());
                                            contentValues.put("_id", Integer.valueOf(cursor.getInt(columnIndexOrThrow)));
                                            contentValues.put(str25, string);
                                            contentValues.put(str24, cursor.getString(columnIndexOrThrow3));
                                            int i33 = i18;
                                            String str26 = str12;
                                            contentValues.put(str26, Integer.valueOf(cursor.getInt(i33)));
                                            str12 = str26;
                                            int i34 = i17;
                                            i18 = i33;
                                            String str27 = str13;
                                            contentValues.put(str27, cursor.getBlob(i34));
                                            str13 = str27;
                                            int i35 = i16;
                                            String string2 = cursor.getString(i35);
                                            i16 = i35;
                                            String str28 = str14;
                                            contentValues.put(str28, string2);
                                            str14 = str28;
                                            int i36 = i15;
                                            String string3 = cursor.getString(i36);
                                            i15 = i36;
                                            String str29 = str15;
                                            contentValues.put(str29, string3);
                                            str15 = str29;
                                            String str30 = str17;
                                            contentValues.put(str30, Integer.valueOf(i22));
                                            str17 = str30;
                                            contentValues.put("appWidgetId", Integer.valueOf(i11));
                                            int i37 = columnIndexOrThrow13;
                                            String string4 = cursor.getString(i37);
                                            columnIndexOrThrow13 = i37;
                                            String str31 = str21;
                                            contentValues.put(str31, string4);
                                            int i38 = columnIndexOrThrow14;
                                            Integer valueOf = Integer.valueOf(cursor.getInt(i38));
                                            columnIndexOrThrow14 = i38;
                                            String str32 = str22;
                                            contentValues.put(str32, valueOf);
                                            str22 = str32;
                                            String str33 = str23;
                                            contentValues.put(str33, Long.valueOf(j7));
                                            if (i29 != -101) {
                                                sparseArray3 = sparseArray;
                                                sparseArray3.put(i27, contentValues);
                                            } else {
                                                sparseArray3 = sparseArray;
                                            }
                                            if (i29 == -100) {
                                                str23 = str33;
                                                str5 = str18;
                                                contentValues.put(str5, Integer.valueOf(i27));
                                                str4 = str25;
                                                str6 = str19;
                                                contentValues.put(str6, Integer.valueOf(i13));
                                                i14 = columnIndexOrThrow3;
                                                str7 = str20;
                                                contentValues.put(str7, Integer.valueOf(i12));
                                            } else {
                                                str23 = str33;
                                                str4 = str25;
                                                str5 = str18;
                                                str6 = str19;
                                                i14 = columnIndexOrThrow3;
                                                str7 = str20;
                                            }
                                            Integer valueOf2 = Integer.valueOf(i29);
                                            String str34 = str16;
                                            contentValues.put(str34, valueOf2);
                                            if (i22 == 2) {
                                                arrayList = arrayList3;
                                                arrayList.add(contentValues);
                                                arrayList2 = arrayList4;
                                            } else {
                                                arrayList = arrayList3;
                                                arrayList2 = arrayList4;
                                                arrayList2.add(contentValues);
                                            }
                                            arrayList3 = arrayList;
                                            str19 = str6;
                                            str20 = str7;
                                            arrayList4 = arrayList2;
                                            str16 = str34;
                                            str9 = str24;
                                            str21 = str31;
                                            columnIndexOrThrow3 = i14;
                                            columnIndexOrThrow12 = i26;
                                            columnIndexOrThrow10 = i28;
                                            columnIndexOrThrow8 = i30;
                                            str8 = str4;
                                            sparseArray4 = sparseArray3;
                                            str18 = str5;
                                            i17 = i34;
                                            columnIndexOrThrow11 = i32;
                                            columnIndexOrThrow9 = i23;
                                            columnIndex = i10;
                                            c1661v23 = c1661v24;
                                            columnIndexOrThrow2 = i31;
                                        }
                                    }
                                }
                            } else {
                                i12 = i25;
                                i13 = i24;
                            }
                            ContentValues contentValues2 = new ContentValues(cursor.getColumnCount());
                            contentValues2.put("_id", Integer.valueOf(cursor.getInt(columnIndexOrThrow)));
                            contentValues2.put(str25, string);
                            contentValues2.put(str24, cursor.getString(columnIndexOrThrow3));
                            int i332 = i18;
                            String str262 = str12;
                            contentValues2.put(str262, Integer.valueOf(cursor.getInt(i332)));
                            str12 = str262;
                            int i342 = i17;
                            i18 = i332;
                            String str272 = str13;
                            contentValues2.put(str272, cursor.getBlob(i342));
                            str13 = str272;
                            int i352 = i16;
                            String string22 = cursor.getString(i352);
                            i16 = i352;
                            String str282 = str14;
                            contentValues2.put(str282, string22);
                            str14 = str282;
                            int i362 = i15;
                            String string32 = cursor.getString(i362);
                            i15 = i362;
                            String str292 = str15;
                            contentValues2.put(str292, string32);
                            str15 = str292;
                            String str302 = str17;
                            contentValues2.put(str302, Integer.valueOf(i22));
                            str17 = str302;
                            contentValues2.put("appWidgetId", Integer.valueOf(i11));
                            int i372 = columnIndexOrThrow13;
                            String string42 = cursor.getString(i372);
                            columnIndexOrThrow13 = i372;
                            String str312 = str21;
                            contentValues2.put(str312, string42);
                            int i382 = columnIndexOrThrow14;
                            Integer valueOf3 = Integer.valueOf(cursor.getInt(i382));
                            columnIndexOrThrow14 = i382;
                            String str322 = str22;
                            contentValues2.put(str322, valueOf3);
                            str22 = str322;
                            String str332 = str23;
                            contentValues2.put(str332, Long.valueOf(j7));
                            if (i29 != -101) {
                            }
                            if (i29 == -100) {
                            }
                            Integer valueOf22 = Integer.valueOf(i29);
                            String str342 = str16;
                            contentValues2.put(str342, valueOf22);
                            if (i22 == 2) {
                            }
                            arrayList3 = arrayList;
                            str19 = str6;
                            str20 = str7;
                            arrayList4 = arrayList2;
                            str16 = str342;
                            str9 = str24;
                            str21 = str312;
                            columnIndexOrThrow3 = i14;
                            columnIndexOrThrow12 = i26;
                            columnIndexOrThrow10 = i28;
                            columnIndexOrThrow8 = i30;
                            str8 = str4;
                            sparseArray4 = sparseArray3;
                            str18 = str5;
                            i17 = i342;
                            columnIndexOrThrow11 = i32;
                            columnIndexOrThrow9 = i23;
                            columnIndex = i10;
                            c1661v23 = c1661v24;
                            columnIndexOrThrow2 = i31;
                        }
                        columnIndexOrThrow11 = i32;
                        sparseArray4 = sparseArray;
                        columnIndexOrThrow9 = i23;
                        str9 = str24;
                        columnIndexOrThrow12 = i26;
                        columnIndexOrThrow10 = i28;
                        columnIndexOrThrow8 = i30;
                        str8 = str25;
                        columnIndex = i10;
                        c1661v23 = c1661v24;
                        columnIndexOrThrow2 = i31;
                    }
                    cursor.close();
                    throw th;
                }
                c1661v2 = c1661v23;
                String str35 = str16;
                String str36 = str18;
                String str37 = str19;
                String str38 = str20;
                ArrayList arrayList5 = arrayList3;
                ArrayList arrayList6 = arrayList4;
                SparseArray sparseArray5 = sparseArray;
                int size = sparseArray5.size();
                int i39 = 0;
                while (i39 < size) {
                    int keyAt = sparseArray5.keyAt(i39);
                    ContentValues contentValues3 = (ContentValues) sparseArray5.valueAt(i39);
                    int i40 = size;
                    C1576g1 c1576g13 = c1576g12;
                    if (keyAt == c1576g13.f18286l) {
                        while (true) {
                            keyAt++;
                            i9 = i21;
                            if (keyAt < i9) {
                                if (sparseArray5.get(keyAt) == null) {
                                    sparseArray2 = sparseArray5;
                                    contentValues3.put(str36, Integer.valueOf(keyAt));
                                    break;
                                }
                                i21 = i9;
                            } else {
                                sparseArray2 = sparseArray5;
                                break;
                            }
                        }
                    } else {
                        sparseArray2 = sparseArray5;
                        i9 = i21;
                    }
                    if (keyAt >= i9) {
                        contentValues3.put(str35, (Integer) (-100));
                    }
                    i39++;
                    i21 = i9;
                    c1576g12 = c1576g13;
                    size = i40;
                    sparseArray5 = sparseArray2;
                }
                ArrayList arrayList7 = new ArrayList();
                arrayList7.addAll(arrayList6);
                arrayList7.addAll(arrayList5);
                int size2 = arrayList7.size();
                i6 = 0;
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                while (i43 < size2) {
                    Object obj = arrayList7.get(i43);
                    i43++;
                    ContentValues contentValues4 = (ContentValues) obj;
                    int i44 = size2;
                    if (contentValues4.getAsInteger(str35).intValue() == -100) {
                        contentValues4.put(str36, Integer.valueOf(i6));
                        contentValues4.put(str37, Integer.valueOf(i41));
                        contentValues4.put(str38, Integer.valueOf(i42));
                        i41 = (i41 + 1) % i19;
                        if (i41 == 0) {
                            i42++;
                        }
                        if (i42 == i20 - 1) {
                            i6 = (int) c1661v2.y();
                            i42 = 0;
                        }
                    }
                    size2 = i44;
                }
                if (arrayList7.size() > 0) {
                    sQLiteDatabase2.beginTransaction();
                    try {
                        int size3 = arrayList7.size();
                        i8 = 0;
                        int i45 = 0;
                        while (i45 < size3) {
                            Object obj2 = arrayList7.get(i45);
                            i45++;
                            ContentValues contentValues5 = (ContentValues) obj2;
                            if (contentValues5 != null) {
                                sQLiteDatabase = sQLiteDatabase2;
                                String str39 = str11;
                                try {
                                    if (b(c1661v2, sQLiteDatabase, str39, contentValues5) < 0) {
                                        break;
                                    }
                                    i8++;
                                    sQLiteDatabase2 = sQLiteDatabase;
                                    str11 = str39;
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                        }
                        sQLiteDatabase = sQLiteDatabase2;
                        str = str11;
                        sQLiteDatabase.setTransactionSuccessful();
                        sQLiteDatabase.endTransaction();
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteDatabase = sQLiteDatabase2;
                    }
                } else {
                    sQLiteDatabase = sQLiteDatabase2;
                    str = str11;
                    i8 = 0;
                }
                sQLiteDatabase.beginTransaction();
                int i46 = 0;
                while (i46 <= i6) {
                    try {
                        ContentValues contentValues6 = new ContentValues();
                        contentValues6.put("_id", Integer.valueOf(i46));
                        contentValues6.put("screenRank", Integer.valueOf(i46));
                        String str40 = str10;
                        if (b(c1661v2, sQLiteDatabase, str40, contentValues6) < 0) {
                            sQLiteDatabase.endTransaction();
                            cursor.close();
                            return;
                        } else {
                            i46++;
                            str10 = str40;
                        }
                    } finally {
                        sQLiteDatabase.endTransaction();
                    }
                }
                str2 = str10;
                sQLiteDatabase.setTransactionSuccessful();
                sQLiteDatabase.endTransaction();
                C1661v2.B(sQLiteDatabase, false);
                i7 = i8;
            }
            cursor.close();
        }
        Launcher.addDumpLog("LauncherProvider", "migrated " + i7 + " icons from Launcher2 into " + (i6 + 1) + " screens", true);
        f3.u(c1661v2.f19339k).edit().putBoolean("EMPTY_DATABASE_CREATED", false).commit();
        c1661v2.f19341m = e(sQLiteDatabase, str);
        c1661v2.f19342n = e(sQLiteDatabase, str2);
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        String str;
        String str2 = null;
        if (uri.getPathSegments().size() == 1) {
            str = uri.getPathSegments().get(0);
        } else if (uri.getPathSegments().size() == 2) {
            if (TextUtils.isEmpty(null)) {
                String str3 = uri.getPathSegments().get(0);
                str2 = "_id=" + ContentUris.parseId(uri);
                str = str3;
            } else {
                throw new UnsupportedOperationException(Up.k(uri, "WHERE clause not supported: "));
            }
        } else {
            throw new IllegalArgumentException(Up.k(uri, "Invalid URI: "));
        }
        if (TextUtils.isEmpty(str2)) {
            return "vnd.android.cursor.dir/" + str;
        }
        return "vnd.android.cursor.item/" + str;
    }

    public final void h() {
        LauncherBackupAgentHelper.a(getContext());
        Launcher launcher = this.f17149k;
        if (launcher != null) {
            launcher.onLauncherProviderChange();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0072, code lost:
    
        if (r12.bindAppWidgetIdIfAllowed(r14, r13) == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a1, code lost:
    
        if (r12 > 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e0, code lost:
    
        if (b(r6, r6.getWritableDatabase(), "workspaceScreens", r4) >= 0) goto L32;
     */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Uri insert(Uri uri, ContentValues contentValues) {
        int i6;
        if (uri.getPathSegments().size() == 1) {
            String str = uri.getPathSegments().get(0);
            if (Binder.getCallingPid() != Process.myPid()) {
                C1661v2 c1661v2 = this.f17150l;
                contentValues.put("_id", Long.valueOf(c1661v2.generateNewItemId()));
                Integer asInteger = contentValues.getAsInteger("itemType");
                if (asInteger != null && asInteger.intValue() == 4 && !contentValues.containsKey("appWidgetId")) {
                    AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(c1661v2.f19339k);
                    ComponentName unflattenFromString = ComponentName.unflattenFromString(contentValues.getAsString("appWidgetProvider"));
                    if (unflattenFromString != null) {
                        try {
                            int allocateAppWidgetId = c1661v2.f19340l.allocateAppWidgetId();
                            contentValues.put("appWidgetId", Integer.valueOf(allocateAppWidgetId));
                        } catch (RuntimeException unused) {
                        }
                    }
                    return null;
                }
                Long asLong = contentValues.getAsLong("screen");
                long longValue = asLong.longValue();
                Cursor rawQuery = c1661v2.getWritableDatabase().rawQuery("SELECT * FROM workspaceScreens WHERE _id = " + longValue, null);
                if (rawQuery != null) {
                    int count = rawQuery.getCount();
                    rawQuery.close();
                }
                Cursor rawQuery2 = c1661v2.getWritableDatabase().rawQuery("SELECT MAX(screenRank) FROM workspaceScreens", null);
                if (rawQuery2 != null && rawQuery2.moveToNext()) {
                    i6 = rawQuery2.getInt(0);
                } else {
                    i6 = -1;
                }
                if (rawQuery2 != null) {
                    rawQuery2.close();
                }
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("_id", asLong);
                contentValues2.put("screenRank", Integer.valueOf(i6 + 1));
            }
            SQLiteDatabase writableDatabase = this.f17150l.getWritableDatabase();
            contentValues.put("modified", Long.valueOf(System.currentTimeMillis()));
            long b2 = b(this.f17150l, writableDatabase, str, contentValues);
            if (b2 >= 0) {
                Uri withAppendedId = ContentUris.withAppendedId(uri, b2);
                h();
                if (f3.f18255h) {
                    i();
                    return withAppendedId;
                }
                T1 t12 = T1.f17364j;
                if (t12 != null && "true".equals(withAppendedId.getQueryParameter("isExternalAdd"))) {
                    LauncherModel launcherModel = t12.f17365a;
                    launcherModel.y(false);
                    InterfaceC1597l2 m5 = launcherModel.m();
                    if (m5 != null && !m5.setLoadOnResume()) {
                        launcherModel.C(-1001, 0);
                    }
                }
                String queryParameter = withAppendedId.getQueryParameter("notify");
                if (queryParameter != null && !"true".equals(queryParameter)) {
                    return withAppendedId;
                }
                getContext().getContentResolver().notifyChange(withAppendedId, null);
                return withAppendedId;
            }
            return null;
        }
        throw new IllegalArgumentException(Up.k(uri, "Invalid URI: "));
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context context = getContext();
        Context applicationContext = context.getApplicationContext();
        Context context2 = T1.f17363i;
        if (context2 != null) {
            Objects.toString(context2);
            Objects.toString(applicationContext);
        }
        T1.f17363i = applicationContext.getApplicationContext();
        T1.f17362h = new WeakReference(this);
        StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        this.f17150l = new C1661v2(context);
        StrictMode.setThreadPolicy(allowThreadDiskWrites);
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        String str3;
        if (uri.getPathSegments().size() == 1) {
            str3 = uri.getPathSegments().get(0);
        } else if (uri.getPathSegments().size() == 2) {
            if (TextUtils.isEmpty(str)) {
                str3 = uri.getPathSegments().get(0);
                str = "_id=" + ContentUris.parseId(uri);
                strArr2 = null;
            } else {
                throw new UnsupportedOperationException(Up.k(uri, "WHERE clause not supported: "));
            }
        } else {
            throw new IllegalArgumentException(Up.k(uri, "Invalid URI: "));
        }
        String str4 = str;
        String[] strArr3 = strArr2;
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables(str3);
        Cursor query = sQLiteQueryBuilder.query(this.f17150l.getWritableDatabase(), strArr, str4, strArr3, null, null, str2);
        query.setNotificationUri(getContext().getContentResolver(), uri);
        return query;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        String str2;
        if (uri.getPathSegments().size() == 1) {
            str2 = uri.getPathSegments().get(0);
        } else if (uri.getPathSegments().size() == 2) {
            if (TextUtils.isEmpty(str)) {
                String str3 = uri.getPathSegments().get(0);
                strArr = null;
                str = "_id=" + ContentUris.parseId(uri);
                str2 = str3;
            } else {
                throw new UnsupportedOperationException(Up.k(uri, "WHERE clause not supported: "));
            }
        } else {
            throw new IllegalArgumentException(Up.k(uri, "Invalid URI: "));
        }
        contentValues.put("modified", Long.valueOf(System.currentTimeMillis()));
        int update = this.f17150l.getWritableDatabase().update(str2, contentValues, str, strArr);
        if (update > 0) {
            h();
        }
        i();
        return update;
    }
}
