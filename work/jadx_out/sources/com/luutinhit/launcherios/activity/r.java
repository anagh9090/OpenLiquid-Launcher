package com.luutinhit.launcherios.activity;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.Im;
import com.luutinhit.launcher6.LauncherModel;
import com.luutinhit.launcher6.T0;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.X0;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import w3.C2191m;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f20080k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ IconChangeActivity f20081l;

    public /* synthetic */ r(IconChangeActivity iconChangeActivity, int i6) {
        this.f20080k = i6;
        this.f20081l = iconChangeActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x00e8 A[Catch: all -> 0x00d6, TryCatch #1 {all -> 0x00d6, blocks: (B:160:0x00c0, B:161:0x00dc, B:163:0x00e8, B:164:0x00f4), top: B:159:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0123 A[Catch: all -> 0x0117, DONT_GENERATE, TRY_ENTER, TryCatch #3 {, blocks: (B:12:0x002a, B:174:0x0123, B:20:0x0126, B:22:0x012c, B:35:0x0137, B:38:0x018f, B:41:0x0197, B:42:0x01a8, B:44:0x01ae, B:46:0x01ba, B:47:0x01d1, B:49:0x01d7, B:52:0x01f4, B:54:0x0209, B:55:0x0217, B:57:0x021c, B:58:0x0220, B:60:0x0226, B:63:0x022e, B:66:0x0234, B:72:0x0240, B:74:0x0248, B:75:0x0250, B:76:0x0255, B:78:0x025b, B:100:0x0269, B:102:0x026f, B:104:0x027d, B:105:0x02c2, B:80:0x02d2, B:83:0x02e9, B:85:0x0305, B:86:0x0328, B:88:0x0337, B:90:0x033b, B:91:0x033e, B:116:0x0358, B:118:0x0360, B:142:0x018c, B:178:0x0394, B:179:0x0397, B:19:0x0113, B:172:0x011e, B:121:0x0143, B:122:0x0164, B:124:0x016a, B:127:0x0176, B:130:0x0181, B:133:0x0187), top: B:11:0x002a, inners: #0, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x012c A[Catch: all -> 0x0117, TRY_LEAVE, TryCatch #3 {, blocks: (B:12:0x002a, B:174:0x0123, B:20:0x0126, B:22:0x012c, B:35:0x0137, B:38:0x018f, B:41:0x0197, B:42:0x01a8, B:44:0x01ae, B:46:0x01ba, B:47:0x01d1, B:49:0x01d7, B:52:0x01f4, B:54:0x0209, B:55:0x0217, B:57:0x021c, B:58:0x0220, B:60:0x0226, B:63:0x022e, B:66:0x0234, B:72:0x0240, B:74:0x0248, B:75:0x0250, B:76:0x0255, B:78:0x025b, B:100:0x0269, B:102:0x026f, B:104:0x027d, B:105:0x02c2, B:80:0x02d2, B:83:0x02e9, B:85:0x0305, B:86:0x0328, B:88:0x0337, B:90:0x033b, B:91:0x033e, B:116:0x0358, B:118:0x0360, B:142:0x018c, B:178:0x0394, B:179:0x0397, B:19:0x0113, B:172:0x011e, B:121:0x0143, B:122:0x0164, B:124:0x016a, B:127:0x0176, B:130:0x0181, B:133:0x0187), top: B:11:0x002a, inners: #0, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0195 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0197 A[Catch: all -> 0x0117, TRY_ENTER, TryCatch #3 {, blocks: (B:12:0x002a, B:174:0x0123, B:20:0x0126, B:22:0x012c, B:35:0x0137, B:38:0x018f, B:41:0x0197, B:42:0x01a8, B:44:0x01ae, B:46:0x01ba, B:47:0x01d1, B:49:0x01d7, B:52:0x01f4, B:54:0x0209, B:55:0x0217, B:57:0x021c, B:58:0x0220, B:60:0x0226, B:63:0x022e, B:66:0x0234, B:72:0x0240, B:74:0x0248, B:75:0x0250, B:76:0x0255, B:78:0x025b, B:100:0x0269, B:102:0x026f, B:104:0x027d, B:105:0x02c2, B:80:0x02d2, B:83:0x02e9, B:85:0x0305, B:86:0x0328, B:88:0x0337, B:90:0x033b, B:91:0x033e, B:116:0x0358, B:118:0x0360, B:142:0x018c, B:178:0x0394, B:179:0x0397, B:19:0x0113, B:172:0x011e, B:121:0x0143, B:122:0x0164, B:124:0x016a, B:127:0x0176, B:130:0x0181, B:133:0x0187), top: B:11:0x002a, inners: #0, #6 }] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        HashMap hashMap;
        HashSet hashSet;
        Cursor cursor;
        HashMap hashMap2;
        long j6;
        int i6;
        PackageInfo packageInfo;
        HashMap hashMap3;
        com.luutinhit.launcher6.compat.q qVar;
        String str;
        long j7;
        com.luutinhit.launcher6.compat.q qVar2;
        String str2;
        Bitmap bitmap;
        Cursor cursor2;
        int i7;
        HashSet hashSet2;
        switch (this.f20080k) {
            case 0:
                int i8 = IconChangeActivity.f19777W;
                IconChangeActivity iconChangeActivity = this.f20081l;
                iconChangeActivity.getClass();
                Thread.currentThread().getName();
                return c2.a.H(iconChangeActivity.f19778K, iconChangeActivity.f19783P);
            default:
                IconChangeActivity iconChangeActivity2 = this.f20081l;
                int i9 = IconChangeActivity.f19777W;
                T1 t12 = T1.f17364j;
                if (t12 == null) {
                    Context context = iconChangeActivity2.f19778K;
                    Context context2 = T1.f17363i;
                    if (context2 != null) {
                        Objects.toString(context2);
                        Objects.toString(context);
                    }
                    T1.f17363i = context.getApplicationContext();
                    t12 = T1.b();
                }
                LauncherModel launcherModel = t12.f17365a;
                X0 x02 = launcherModel.f17144x;
                synchronized (x02) {
                    HashMap hashMap4 = new HashMap();
                    hashMap = new HashMap();
                    HashMap hashMap5 = new HashMap();
                    HashSet hashSet3 = new HashSet();
                    try {
                        cursor = x02.f17515c.i("customIcon > 0 OR (iconName IS NOT NULL AND iconName != '')", new String[]{"componentName", "profileId", "iconName", "data1"}, null);
                        if (cursor != null) {
                            try {
                                int columnIndexOrThrow = cursor.getColumnIndexOrThrow("componentName");
                                int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("profileId");
                                int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("iconName");
                                int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("data1");
                                while (cursor.moveToNext()) {
                                    String string = cursor.getString(columnIndexOrThrow);
                                    long j8 = cursor.getLong(columnIndexOrThrow2);
                                    String string2 = cursor.getString(columnIndexOrThrow3);
                                    int i10 = columnIndexOrThrow;
                                    int i11 = cursor.getInt(columnIndexOrThrow4);
                                    if (!TextUtils.isEmpty(string2)) {
                                        cursor2 = cursor;
                                        if (i11 != 2) {
                                            try {
                                                if (string2.startsWith("/")) {
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                hashSet = hashSet3;
                                                cursor = cursor2;
                                                try {
                                                    th.getMessage();
                                                    if (hashMap5.isEmpty()) {
                                                    }
                                                    x02.e.clear();
                                                    if (!hashSet.isEmpty()) {
                                                    }
                                                    if (!hashMap5.isEmpty()) {
                                                    }
                                                } finally {
                                                    if (cursor != null) {
                                                        cursor.close();
                                                    }
                                                }
                                            }
                                        }
                                        hashSet3.add(string2);
                                    } else {
                                        cursor2 = cursor;
                                    }
                                    if (!TextUtils.isEmpty(string)) {
                                        ComponentName unflattenFromString = ComponentName.unflattenFromString(string);
                                        com.luutinhit.launcher6.compat.q h6 = x02.f17514b.h(j8);
                                        if (unflattenFromString != null) {
                                            String packageName = unflattenFromString.getPackageName();
                                            if (h6 != null) {
                                                hashSet = hashSet3;
                                                try {
                                                    i7 = columnIndexOrThrow2;
                                                    x02.f17522l.remove(new C2191m(unflattenFromString, h6));
                                                    x02.f17522l.remove(X0.x(packageName, h6));
                                                    hashSet2 = (HashSet) hashMap5.get(Long.valueOf(j8));
                                                    if (hashSet2 == null) {
                                                        hashSet2 = new HashSet();
                                                        hashMap5.put(Long.valueOf(j8), hashSet2);
                                                    }
                                                    hashSet2.add(string);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    cursor = cursor2;
                                                    th.getMessage();
                                                    if (hashMap5.isEmpty()) {
                                                    }
                                                    x02.e.clear();
                                                    if (!hashSet.isEmpty()) {
                                                    }
                                                    if (!hashMap5.isEmpty()) {
                                                    }
                                                }
                                            }
                                        }
                                        hashSet = hashSet3;
                                        i7 = columnIndexOrThrow2;
                                        hashSet2 = (HashSet) hashMap5.get(Long.valueOf(j8));
                                        if (hashSet2 == null) {
                                        }
                                        hashSet2.add(string);
                                    } else {
                                        hashSet = hashSet3;
                                        i7 = columnIndexOrThrow2;
                                    }
                                    columnIndexOrThrow = i10;
                                    cursor = cursor2;
                                    hashSet3 = hashSet;
                                    columnIndexOrThrow2 = i7;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                hashSet = hashSet3;
                            }
                        }
                        hashSet = hashSet3;
                        Cursor cursor3 = cursor;
                        if (cursor3 != null) {
                            cursor3.close();
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        hashSet = hashSet3;
                        cursor = null;
                    }
                    if (hashMap5.isEmpty() || !hashSet.isEmpty()) {
                        x02.e.clear();
                        if (!hashSet.isEmpty()) {
                            try {
                                String str3 = x02.f17518h.getDir("image", 0).getAbsolutePath() + File.separator;
                                Iterator it = hashSet.iterator();
                                while (it.hasNext()) {
                                    String str4 = (String) it.next();
                                    if (str4.startsWith(str3)) {
                                        File file = new File(str4);
                                        if (file.exists() && file.isFile()) {
                                            file.delete();
                                        }
                                    }
                                }
                            } catch (Throwable th5) {
                                th5.getMessage();
                            }
                        }
                        if (!hashMap5.isEmpty()) {
                            HashMap hashMap6 = new HashMap();
                            for (PackageInfo packageInfo2 : x02.f17519i.getInstalledPackages(8192)) {
                                hashMap6.put(packageInfo2.packageName, packageInfo2);
                            }
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it2 = hashMap5.entrySet().iterator();
                            while (it2.hasNext()) {
                                Map.Entry entry = (Map.Entry) it2.next();
                                long longValue = ((Long) entry.getKey()).longValue();
                                String l2 = Long.toString(longValue);
                                com.luutinhit.launcher6.compat.q h7 = x02.f17514b.h(longValue);
                                if (h7 != null) {
                                    HashSet hashSet4 = (HashSet) entry.getValue();
                                    int i12 = 0;
                                    List<com.luutinhit.launcher6.compat.f> b2 = x02.f17520j.b(null, h7);
                                    if (b2 != null) {
                                        i6 = b2.size();
                                        j6 = longValue;
                                    } else {
                                        j6 = longValue;
                                        i6 = 0;
                                    }
                                    HashMap hashMap7 = new HashMap(i6);
                                    if (b2 != null) {
                                        for (com.luutinhit.launcher6.compat.f fVar : b2) {
                                            if (fVar != null && fVar.b() != null) {
                                                hashMap7.put(fVar.b().flattenToString(), fVar);
                                            }
                                        }
                                    }
                                    HashSet hashSet5 = (HashSet) hashMap4.get(h7);
                                    if (hashSet5 == null) {
                                        hashSet5 = new HashSet();
                                        hashMap4.put(h7, hashSet5);
                                    }
                                    HashSet hashSet6 = hashSet5;
                                    Iterator it3 = hashSet4.iterator();
                                    while (it3.hasNext()) {
                                        String str5 = (String) it3.next();
                                        com.luutinhit.launcher6.compat.f fVar2 = (com.luutinhit.launcher6.compat.f) hashMap7.get(str5);
                                        if (fVar2 == null) {
                                            ComponentName unflattenFromString2 = ComponentName.unflattenFromString(str5);
                                            if (unflattenFromString2 != null) {
                                                packageInfo = (PackageInfo) hashMap6.get(unflattenFromString2.getPackageName());
                                            } else {
                                                packageInfo = null;
                                            }
                                            if (packageInfo != null) {
                                                ContentValues contentValues = new ContentValues();
                                                hashMap3 = hashMap7;
                                                qVar = h7;
                                                contentValues.put("customIcon", Integer.valueOf(i12));
                                                contentValues.putNull("iconName");
                                                contentValues.put("data1", Integer.valueOf(i12));
                                                contentValues.put("lastUpdated", Integer.valueOf(i12));
                                                contentValues.put("version", Integer.valueOf(i12));
                                                arrayList.add(contentValues);
                                                arrayList2.add(null);
                                                arrayList3.add(new String[]{str5, l2});
                                            } else {
                                                hashMap3 = hashMap7;
                                                qVar = h7;
                                                x02.f17515c.b("componentName = ? AND profileId = ?", new String[]{str5, l2});
                                            }
                                        } else {
                                            hashMap3 = hashMap7;
                                            String str6 = l2;
                                            qVar = h7;
                                            ComponentName b6 = fVar2.b();
                                            PackageInfo packageInfo3 = (PackageInfo) hashMap6.get(b6.getPackageName());
                                            if (packageInfo3 == null) {
                                                l2 = str6;
                                            } else {
                                                HashMap hashMap8 = hashMap6;
                                                HashMap hashMap9 = hashMap4;
                                                Iterator it4 = it2;
                                                ContentValues T5 = x02.T(fVar2, true, new Im(0, 1, 0, null));
                                                if (T5.get("label") != null) {
                                                    str = str5;
                                                    j7 = j6;
                                                    qVar2 = qVar;
                                                    str2 = str6;
                                                    x02.L(T5, b6, packageInfo3, j7);
                                                    arrayList.add(T5);
                                                    arrayList2.add(X0.g());
                                                    arrayList3.add(new String[]{str, str2});
                                                } else {
                                                    str = str5;
                                                    j7 = j6;
                                                    qVar2 = qVar;
                                                    str2 = str6;
                                                }
                                                T0 t02 = (T0) x02.f17522l.get(new C2191m(b6, qVar2));
                                                if (t02 != null && (bitmap = t02.f17357a) != null) {
                                                    hashMap.put(str, bitmap);
                                                }
                                                hashSet6.add(b6.getPackageName());
                                                l2 = str2;
                                                j6 = j7;
                                                h7 = qVar2;
                                                it2 = it4;
                                                hashMap7 = hashMap3;
                                                hashMap6 = hashMap8;
                                                hashMap4 = hashMap9;
                                                i12 = 0;
                                            }
                                        }
                                        hashMap7 = hashMap3;
                                        h7 = qVar;
                                    }
                                }
                            }
                            hashMap2 = hashMap4;
                            if (!arrayList.isEmpty()) {
                                x02.f17515c.l(arrayList, arrayList2, arrayList3);
                            }
                        }
                    }
                    hashMap2 = hashMap4;
                }
                if (!hashMap2.isEmpty()) {
                    for (Map.Entry entry2 : hashMap2.entrySet()) {
                        launcherModel.v((HashSet) entry2.getValue(), (com.luutinhit.launcher6.compat.q) entry2.getKey());
                    }
                }
                return hashMap;
        }
    }
}
