package com.luutinhit.launcher6;

import android.content.ComponentName;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Patterns;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.HashMap;
import u3.C2157a;

/* renamed from: com.luutinhit.launcher6.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1582i implements InterfaceC1590k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18307a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1594l f18308b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f18309c;

    public /* synthetic */ C1582i(C1594l c1594l, Object obj, int i6) {
        this.f18307a = i6;
        this.f18308b = c1594l;
        this.f18309c = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x01c9, code lost:
    
        if (r7 != null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x01cb, code lost:
    
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x01dd, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x01da, code lost:
    
        if (r7 == null) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02a3 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v20, types: [u3.a, java.lang.Object] */
    @Override // com.luutinhit.launcher6.InterfaceC1590k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long a(XmlResourceParser xmlResourceParser) {
        int i6;
        String string;
        String str;
        String str2;
        int i7;
        String str3;
        String str4;
        String str5;
        Cursor cursor;
        Cursor cursor2;
        ArrayList arrayList;
        int i8;
        String str6;
        String str7;
        ComponentName componentName;
        ActivityInfo activityInfo;
        int i9;
        Intent b2;
        Resources resources;
        Drawable drawable;
        switch (this.f18307a) {
            case 0:
                int d6 = C1594l.d(xmlResourceParser, "title");
                String e = C1594l.e(xmlResourceParser, "option");
                C1594l c1594l = this.f18308b;
                c1594l.getClass();
                PackageManager packageManager = c1594l.f18426b;
                if (!TextUtils.isEmpty(e)) {
                    i6 = Integer.valueOf(e).intValue();
                } else {
                    i6 = 0;
                }
                Context context = c1594l.f18429f;
                if (d6 != 0) {
                    string = c1594l.f18427c.getString(d6);
                } else {
                    string = context.getResources().getString(R.string.folder_name);
                }
                ContentValues contentValues = c1594l.f18430h;
                contentValues.put("title", string);
                contentValues.put("itemType", (Integer) 2);
                contentValues.put("spanX", (Integer) 1);
                contentValues.put("spanY", (Integer) 1);
                InterfaceC1586j interfaceC1586j = c1594l.f18425a;
                String str8 = "_id";
                contentValues.put("_id", Long.valueOf(interfaceC1586j.generateNewItemId()));
                contentValues.put("options", Integer.valueOf(i6));
                long insertAndCheck = interfaceC1586j.insertAndCheck(c1594l.f18435m, contentValues);
                if (insertAndCheck < 0) {
                    return -1L;
                }
                String e4 = C1594l.e(xmlResourceParser, "folderType");
                ArrayList arrayList2 = new ArrayList();
                if (!TextUtils.isEmpty(e4)) {
                    switch (u.f.b(8)[Integer.valueOf(e4).intValue()]) {
                        case 1:
                            str5 = "LearnOffice";
                            break;
                        case 2:
                            str5 = "Game";
                            break;
                        case 3:
                            str5 = "NewsReading";
                            break;
                        case 4:
                            str5 = "ChatCommunication";
                            break;
                        case 5:
                            str5 = "LifeAmusement";
                            break;
                        case 6:
                            str5 = "AudioVideo";
                            break;
                        case 7:
                            str5 = "Theme";
                            break;
                        case 8:
                            str5 = "SystemTools";
                            break;
                        default:
                            throw null;
                    }
                    str = null;
                    try {
                        cursor2 = context.getContentResolver().query(AbstractC1673y2.f19633a, null, "appType=? AND item_type=? ", new String[]{str5, String.valueOf(1)}, null);
                        try {
                            try {
                                arrayList = new ArrayList();
                            } catch (Exception e6) {
                                e = e6;
                                e.printStackTrace();
                                break;
                            }
                        } catch (Throwable th) {
                            th = th;
                            cursor = cursor2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    } catch (Exception e7) {
                        e = e7;
                        cursor2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = null;
                        if (cursor != null) {
                        }
                        throw th;
                    }
                    if (cursor2 != null && cursor2.getCount() > 0) {
                        while (cursor2.moveToNext()) {
                            ?? obj = new Object();
                            cursor2.getString(cursor2.getColumnIndexOrThrow("appType"));
                            obj.f24287a = cursor2.getString(cursor2.getColumnIndexOrThrow("packageName"));
                            obj.f24288b = cursor2.getString(cursor2.getColumnIndexOrThrow("className"));
                            cursor2.getString(cursor2.getColumnIndexOrThrow("title"));
                            cursor2.getInt(cursor2.getColumnIndexOrThrow("item_type"));
                            arrayList.add(obj);
                        }
                        cursor2.close();
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        int size = arrayList.size();
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj2 = arrayList.get(i10);
                            int i11 = i10 + 1;
                            C2157a c2157a = (C2157a) obj2;
                            ArrayList arrayList3 = arrayList;
                            ContentValues contentValues2 = new ContentValues();
                            long generateNewItemId = interfaceC1586j.generateNewItemId();
                            int i12 = size;
                            contentValues2.put(str8, Long.valueOf(generateNewItemId));
                            contentValues2.put("container", Long.valueOf(insertAndCheck));
                            String str9 = c2157a.f24287a;
                            String str10 = c2157a.f24288b;
                            if (!TextUtils.isEmpty(str9) && !TextUtils.isEmpty(str10)) {
                                i8 = i11;
                                try {
                                    componentName = new ComponentName(str9, str10);
                                    str7 = str9;
                                    try {
                                        activityInfo = packageManager.getActivityInfo(componentName, 0);
                                    } catch (PackageManager.NameNotFoundException unused) {
                                        try {
                                            componentName = new ComponentName(packageManager.currentToCanonicalPackageNames(new String[]{str7})[0], str10);
                                            activityInfo = packageManager.getActivityInfo(componentName, 0);
                                            str6 = str8;
                                            Intent intent = new Intent("android.intent.action.MAIN");
                                            intent.addCategory("android.intent.category.LAUNCHER");
                                            intent.setFlags(270532608);
                                            intent.setComponent(componentName);
                                            contentValues2.put("intent", intent.toUri(0));
                                            contentValues2.put("title", activityInfo.loadLabel(packageManager).toString());
                                            contentValues2.put("itemType", (Integer) 0);
                                            contentValues2.put("spanX", (Integer) 1);
                                            contentValues2.put("spanY", (Integer) 1);
                                        } catch (PackageManager.NameNotFoundException unused2) {
                                            str6 = str8;
                                            interfaceC1586j.insertAndCheck(c1594l.f18435m, contentValues2);
                                            if (generateNewItemId < 0) {
                                            }
                                            arrayList = arrayList3;
                                            size = i12;
                                            i10 = i8;
                                            str8 = str6;
                                        }
                                        interfaceC1586j.insertAndCheck(c1594l.f18435m, contentValues2);
                                        if (generateNewItemId < 0) {
                                        }
                                        arrayList = arrayList3;
                                        size = i12;
                                        i10 = i8;
                                        str8 = str6;
                                    }
                                } catch (PackageManager.NameNotFoundException unused3) {
                                    str7 = str9;
                                }
                                str6 = str8;
                                try {
                                    Intent intent2 = new Intent("android.intent.action.MAIN");
                                    intent2.addCategory("android.intent.category.LAUNCHER");
                                    intent2.setFlags(270532608);
                                    intent2.setComponent(componentName);
                                    contentValues2.put("intent", intent2.toUri(0));
                                    contentValues2.put("title", activityInfo.loadLabel(packageManager).toString());
                                    contentValues2.put("itemType", (Integer) 0);
                                    contentValues2.put("spanX", (Integer) 1);
                                    contentValues2.put("spanY", (Integer) 1);
                                } catch (PackageManager.NameNotFoundException unused4) {
                                    interfaceC1586j.insertAndCheck(c1594l.f18435m, contentValues2);
                                    if (generateNewItemId < 0) {
                                    }
                                    arrayList = arrayList3;
                                    size = i12;
                                    i10 = i8;
                                    str8 = str6;
                                }
                            } else {
                                i8 = i11;
                                str6 = str8;
                            }
                            interfaceC1586j.insertAndCheck(c1594l.f18435m, contentValues2);
                            if (generateNewItemId < 0) {
                                arrayList2.add(Long.valueOf(generateNewItemId));
                            }
                            arrayList = arrayList3;
                            size = i12;
                            i10 = i8;
                            str8 = str6;
                        }
                    }
                } else {
                    str = null;
                }
                ContentValues contentValues3 = new ContentValues(contentValues);
                int depth = xmlResourceParser.getDepth();
                int i13 = 0;
                while (true) {
                    int next = xmlResourceParser.next();
                    if (next == 3) {
                        if (xmlResourceParser.getDepth() > depth) {
                            str2 = str;
                            i7 = 2;
                        } else {
                            if (arrayList2.size() < 2) {
                                Uri a6 = AbstractC1677z2.a(insertAndCheck);
                                if (a6.getPathSegments().size() == 1) {
                                    str4 = a6.getPathSegments().get(0);
                                    str3 = str;
                                } else if (a6.getPathSegments().size() == 2) {
                                    if (TextUtils.isEmpty(str)) {
                                        String str11 = a6.getPathSegments().get(0);
                                        str3 = "_id=" + ContentUris.parseId(a6);
                                        str4 = str11;
                                    } else {
                                        throw new UnsupportedOperationException(Up.k(a6, "WHERE clause not supported: "));
                                    }
                                } else {
                                    throw new IllegalArgumentException(Up.k(a6, "Invalid URI: "));
                                }
                                c1594l.f18435m.delete(str4, str3, str);
                                if (arrayList2.size() == 1) {
                                    ContentValues contentValues4 = new ContentValues();
                                    contentValues4.put("container", contentValues3.getAsInteger("container"));
                                    contentValues4.put("screen", contentValues3.getAsInteger("screen"));
                                    contentValues4.put("cellX", contentValues3.getAsInteger("cellX"));
                                    contentValues4.put("cellY", contentValues3.getAsInteger("cellY"));
                                    long longValue = ((Long) arrayList2.get(0)).longValue();
                                    c1594l.f18435m.update("favorites", contentValues4, Up.m("_id=", longValue), null);
                                    insertAndCheck = longValue;
                                } else {
                                    insertAndCheck = -1;
                                }
                            }
                            return insertAndCheck;
                        }
                    } else {
                        str2 = str;
                        i7 = 2;
                    }
                    if (next == i7) {
                        contentValues.clear();
                        contentValues.put("container", Long.valueOf(insertAndCheck));
                        contentValues.put("rank", Integer.valueOf(i13));
                        InterfaceC1590k interfaceC1590k = (InterfaceC1590k) ((HashMap) this.f18309c).get(xmlResourceParser.getName());
                        if (interfaceC1590k != null) {
                            long a7 = interfaceC1590k.a(xmlResourceParser);
                            if (a7 >= 0) {
                                arrayList2.add(Long.valueOf(a7));
                                i13++;
                            }
                        } else {
                            throw new RuntimeException("Invalid folder item " + xmlResourceParser.getName());
                        }
                    }
                    str = str2;
                }
                break;
            default:
                int d7 = C1594l.d(xmlResourceParser, "title");
                int d8 = C1594l.d(xmlResourceParser, "icon");
                String e8 = C1594l.e(xmlResourceParser, "option");
                C1594l c1594l2 = this.f18308b;
                c1594l2.getClass();
                if (!TextUtils.isEmpty(e8)) {
                    i9 = Integer.valueOf(e8).intValue();
                } else {
                    i9 = 0;
                }
                if (d7 != 0 && d8 != 0 && (b2 = b(xmlResourceParser)) != null && (drawable = (resources = (Resources) this.f18309c).getDrawable(d8)) != null) {
                    Bitmap i14 = f3.i(drawable, c1594l2.f18429f);
                    ContentValues contentValues5 = c1594l2.f18430h;
                    if (i14 != null) {
                        contentValues5.put("icon", f3.s(i14));
                    }
                    contentValues5.put("iconType", (Integer) 0);
                    contentValues5.put("iconPackage", resources.getResourcePackageName(d8));
                    contentValues5.put("iconResource", resources.getResourceName(d8));
                    contentValues5.put("options", Integer.valueOf(i9));
                    b2.setFlags(270532608);
                    return c1594l2.a(c1594l2.f18427c.getString(d7), b2, 1);
                }
                return -1L;
        }
    }

    public Intent b(XmlResourceParser xmlResourceParser) {
        String e = C1594l.e(xmlResourceParser, "url");
        if (TextUtils.isEmpty(e) || !Patterns.WEB_URL.matcher(e).matches()) {
            return null;
        }
        return new Intent("android.intent.action.VIEW", (Uri) null).setData(Uri.parse(e));
    }
}
