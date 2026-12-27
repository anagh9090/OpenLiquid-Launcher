package com.luutinhit.launcher6.leftpage.widgets;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.U0;
import com.luutinhit.launcher6.X0;
import com.luutinhit.launcher6.f3;
import com.luutinhit.weather.WeatherFragment;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import w3.AbstractC2185g;
import w3.C2182d;
import w3.C2183e;
import w3.C2184f;

/* renamed from: com.luutinhit.launcher6.leftpage.widgets.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC1601d implements Callable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18846k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Context f18847l;

    public /* synthetic */ CallableC1601d(Context context, int i6) {
        this.f18846k = i6;
        this.f18847l = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:189:0x0331, code lost:
    
        if (r3.contains(r10) != false) goto L291;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0185 A[Catch: all -> 0x010c, TryCatch #5 {all -> 0x010c, blocks: (B:28:0x0087, B:30:0x00af, B:34:0x00b9, B:36:0x00bf, B:37:0x00e3, B:39:0x00e9, B:46:0x00f3, B:49:0x00fa, B:51:0x0104, B:56:0x010f, B:58:0x0119, B:60:0x011f, B:63:0x0126, B:65:0x0130, B:67:0x0136, B:70:0x015d, B:72:0x0163, B:74:0x0169, B:79:0x0179, B:81:0x0185, B:84:0x0194, B:86:0x01a3, B:89:0x01ad, B:91:0x01b6, B:92:0x01bd, B:94:0x01d5, B:96:0x01de, B:97:0x01e5, B:118:0x0209, B:120:0x021a, B:122:0x022c, B:124:0x0238, B:127:0x0240, B:135:0x0251, B:137:0x0260, B:139:0x0266, B:142:0x0272, B:144:0x0278, B:145:0x0285, B:147:0x028b, B:149:0x0293, B:151:0x0299, B:158:0x02b2, B:165:0x0383, B:249:0x0391, B:248:0x038e, B:252:0x0392, B:255:0x039c, B:257:0x03a2, B:258:0x03a6, B:260:0x03ac, B:264:0x03bd, B:267:0x03c4, B:269:0x03ca, B:272:0x03d5, B:275:0x03df, B:278:0x03e5, B:160:0x02c8, B:214:0x037a, B:213:0x0377, B:164:0x0380, B:209:0x0372, B:244:0x0389), top: B:27:0x0087, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0194 A[Catch: all -> 0x010c, TryCatch #5 {all -> 0x010c, blocks: (B:28:0x0087, B:30:0x00af, B:34:0x00b9, B:36:0x00bf, B:37:0x00e3, B:39:0x00e9, B:46:0x00f3, B:49:0x00fa, B:51:0x0104, B:56:0x010f, B:58:0x0119, B:60:0x011f, B:63:0x0126, B:65:0x0130, B:67:0x0136, B:70:0x015d, B:72:0x0163, B:74:0x0169, B:79:0x0179, B:81:0x0185, B:84:0x0194, B:86:0x01a3, B:89:0x01ad, B:91:0x01b6, B:92:0x01bd, B:94:0x01d5, B:96:0x01de, B:97:0x01e5, B:118:0x0209, B:120:0x021a, B:122:0x022c, B:124:0x0238, B:127:0x0240, B:135:0x0251, B:137:0x0260, B:139:0x0266, B:142:0x0272, B:144:0x0278, B:145:0x0285, B:147:0x028b, B:149:0x0293, B:151:0x0299, B:158:0x02b2, B:165:0x0383, B:249:0x0391, B:248:0x038e, B:252:0x0392, B:255:0x039c, B:257:0x03a2, B:258:0x03a6, B:260:0x03ac, B:264:0x03bd, B:267:0x03c4, B:269:0x03ca, B:272:0x03d5, B:275:0x03df, B:278:0x03e5, B:160:0x02c8, B:214:0x037a, B:213:0x0377, B:164:0x0380, B:209:0x0372, B:244:0x0389), top: B:27:0x0087, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a3 A[Catch: all -> 0x010c, TryCatch #5 {all -> 0x010c, blocks: (B:28:0x0087, B:30:0x00af, B:34:0x00b9, B:36:0x00bf, B:37:0x00e3, B:39:0x00e9, B:46:0x00f3, B:49:0x00fa, B:51:0x0104, B:56:0x010f, B:58:0x0119, B:60:0x011f, B:63:0x0126, B:65:0x0130, B:67:0x0136, B:70:0x015d, B:72:0x0163, B:74:0x0169, B:79:0x0179, B:81:0x0185, B:84:0x0194, B:86:0x01a3, B:89:0x01ad, B:91:0x01b6, B:92:0x01bd, B:94:0x01d5, B:96:0x01de, B:97:0x01e5, B:118:0x0209, B:120:0x021a, B:122:0x022c, B:124:0x0238, B:127:0x0240, B:135:0x0251, B:137:0x0260, B:139:0x0266, B:142:0x0272, B:144:0x0278, B:145:0x0285, B:147:0x028b, B:149:0x0293, B:151:0x0299, B:158:0x02b2, B:165:0x0383, B:249:0x0391, B:248:0x038e, B:252:0x0392, B:255:0x039c, B:257:0x03a2, B:258:0x03a6, B:260:0x03ac, B:264:0x03bd, B:267:0x03c4, B:269:0x03ca, B:272:0x03d5, B:275:0x03df, B:278:0x03e5, B:160:0x02c8, B:214:0x037a, B:213:0x0377, B:164:0x0380, B:209:0x0372, B:244:0x0389), top: B:27:0x0087, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ad A[Catch: all -> 0x010c, TryCatch #5 {all -> 0x010c, blocks: (B:28:0x0087, B:30:0x00af, B:34:0x00b9, B:36:0x00bf, B:37:0x00e3, B:39:0x00e9, B:46:0x00f3, B:49:0x00fa, B:51:0x0104, B:56:0x010f, B:58:0x0119, B:60:0x011f, B:63:0x0126, B:65:0x0130, B:67:0x0136, B:70:0x015d, B:72:0x0163, B:74:0x0169, B:79:0x0179, B:81:0x0185, B:84:0x0194, B:86:0x01a3, B:89:0x01ad, B:91:0x01b6, B:92:0x01bd, B:94:0x01d5, B:96:0x01de, B:97:0x01e5, B:118:0x0209, B:120:0x021a, B:122:0x022c, B:124:0x0238, B:127:0x0240, B:135:0x0251, B:137:0x0260, B:139:0x0266, B:142:0x0272, B:144:0x0278, B:145:0x0285, B:147:0x028b, B:149:0x0293, B:151:0x0299, B:158:0x02b2, B:165:0x0383, B:249:0x0391, B:248:0x038e, B:252:0x0392, B:255:0x039c, B:257:0x03a2, B:258:0x03a6, B:260:0x03ac, B:264:0x03bd, B:267:0x03c4, B:269:0x03ca, B:272:0x03d5, B:275:0x03df, B:278:0x03e5, B:160:0x02c8, B:214:0x037a, B:213:0x0377, B:164:0x0380, B:209:0x0372, B:244:0x0389), top: B:27:0x0087, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b6 A[Catch: all -> 0x010c, TryCatch #5 {all -> 0x010c, blocks: (B:28:0x0087, B:30:0x00af, B:34:0x00b9, B:36:0x00bf, B:37:0x00e3, B:39:0x00e9, B:46:0x00f3, B:49:0x00fa, B:51:0x0104, B:56:0x010f, B:58:0x0119, B:60:0x011f, B:63:0x0126, B:65:0x0130, B:67:0x0136, B:70:0x015d, B:72:0x0163, B:74:0x0169, B:79:0x0179, B:81:0x0185, B:84:0x0194, B:86:0x01a3, B:89:0x01ad, B:91:0x01b6, B:92:0x01bd, B:94:0x01d5, B:96:0x01de, B:97:0x01e5, B:118:0x0209, B:120:0x021a, B:122:0x022c, B:124:0x0238, B:127:0x0240, B:135:0x0251, B:137:0x0260, B:139:0x0266, B:142:0x0272, B:144:0x0278, B:145:0x0285, B:147:0x028b, B:149:0x0293, B:151:0x0299, B:158:0x02b2, B:165:0x0383, B:249:0x0391, B:248:0x038e, B:252:0x0392, B:255:0x039c, B:257:0x03a2, B:258:0x03a6, B:260:0x03ac, B:264:0x03bd, B:267:0x03c4, B:269:0x03ca, B:272:0x03d5, B:275:0x03df, B:278:0x03e5, B:160:0x02c8, B:214:0x037a, B:213:0x0377, B:164:0x0380, B:209:0x0372, B:244:0x0389), top: B:27:0x0087, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d5 A[Catch: all -> 0x010c, TryCatch #5 {all -> 0x010c, blocks: (B:28:0x0087, B:30:0x00af, B:34:0x00b9, B:36:0x00bf, B:37:0x00e3, B:39:0x00e9, B:46:0x00f3, B:49:0x00fa, B:51:0x0104, B:56:0x010f, B:58:0x0119, B:60:0x011f, B:63:0x0126, B:65:0x0130, B:67:0x0136, B:70:0x015d, B:72:0x0163, B:74:0x0169, B:79:0x0179, B:81:0x0185, B:84:0x0194, B:86:0x01a3, B:89:0x01ad, B:91:0x01b6, B:92:0x01bd, B:94:0x01d5, B:96:0x01de, B:97:0x01e5, B:118:0x0209, B:120:0x021a, B:122:0x022c, B:124:0x0238, B:127:0x0240, B:135:0x0251, B:137:0x0260, B:139:0x0266, B:142:0x0272, B:144:0x0278, B:145:0x0285, B:147:0x028b, B:149:0x0293, B:151:0x0299, B:158:0x02b2, B:165:0x0383, B:249:0x0391, B:248:0x038e, B:252:0x0392, B:255:0x039c, B:257:0x03a2, B:258:0x03a6, B:260:0x03ac, B:264:0x03bd, B:267:0x03c4, B:269:0x03ca, B:272:0x03d5, B:275:0x03df, B:278:0x03e5, B:160:0x02c8, B:214:0x037a, B:213:0x0377, B:164:0x0380, B:209:0x0372, B:244:0x0389), top: B:27:0x0087, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01de A[Catch: all -> 0x010c, TryCatch #5 {all -> 0x010c, blocks: (B:28:0x0087, B:30:0x00af, B:34:0x00b9, B:36:0x00bf, B:37:0x00e3, B:39:0x00e9, B:46:0x00f3, B:49:0x00fa, B:51:0x0104, B:56:0x010f, B:58:0x0119, B:60:0x011f, B:63:0x0126, B:65:0x0130, B:67:0x0136, B:70:0x015d, B:72:0x0163, B:74:0x0169, B:79:0x0179, B:81:0x0185, B:84:0x0194, B:86:0x01a3, B:89:0x01ad, B:91:0x01b6, B:92:0x01bd, B:94:0x01d5, B:96:0x01de, B:97:0x01e5, B:118:0x0209, B:120:0x021a, B:122:0x022c, B:124:0x0238, B:127:0x0240, B:135:0x0251, B:137:0x0260, B:139:0x0266, B:142:0x0272, B:144:0x0278, B:145:0x0285, B:147:0x028b, B:149:0x0293, B:151:0x0299, B:158:0x02b2, B:165:0x0383, B:249:0x0391, B:248:0x038e, B:252:0x0392, B:255:0x039c, B:257:0x03a2, B:258:0x03a6, B:260:0x03ac, B:264:0x03bd, B:267:0x03c4, B:269:0x03ca, B:272:0x03d5, B:275:0x03df, B:278:0x03e5, B:160:0x02c8, B:214:0x037a, B:213:0x0377, B:164:0x0380, B:209:0x0372, B:244:0x0389), top: B:27:0x0087, inners: #4, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e3  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        X0 x02;
        Bitmap bitmap;
        String packageName;
        File file;
        HashSet hashSet;
        Cursor cursor;
        ComponentName unflattenFromString;
        File file2;
        String str;
        String str2;
        HashMap hashMap;
        String str3;
        C2183e c2183e;
        C2182d c2182d;
        HashSet hashSet2;
        Iterator it;
        long j6;
        double d6;
        long j7;
        long j8;
        long j9;
        int i6;
        boolean z5 = false;
        switch (this.f18846k) {
            case 0:
                Handler handler = AppSuggestionsWidget.f18478l1;
                ArrayList arrayList = new ArrayList();
                Context applicationContext = this.f18847l.getApplicationContext();
                try {
                    com.luutinhit.launcher6.compat.q b2 = com.luutinhit.launcher6.compat.q.b();
                    long f6 = com.luutinhit.launcher6.compat.r.e(applicationContext).f(b2);
                    List<com.luutinhit.launcher6.compat.f> b6 = com.luutinhit.launcher6.compat.j.c(applicationContext).b(null, b2);
                    Set<String> combinedHiddenAndProtectedApps = Launcher.getCombinedHiddenAndProtectedApps(new w3.k0(applicationContext));
                    String packageName2 = applicationContext.getPackageName();
                    T1 t12 = T1.f17364j;
                    if (t12 != null) {
                        x02 = t12.f17366b;
                    } else {
                        x02 = null;
                    }
                    if (x02 != null && b6 != null && !b6.isEmpty()) {
                        HashMap N5 = x02.N(f6);
                        C2184f c6 = AbstractC2185g.c(applicationContext);
                        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("com.luutinhit.launcher6.prefs", 0);
                        ArrayList arrayList2 = new ArrayList(b6.size());
                        HashSet hashSet3 = new HashSet(b6.size());
                        Iterator it2 = b6.iterator();
                        while (it2.hasNext()) {
                            com.luutinhit.launcher6.compat.f fVar = (com.luutinhit.launcher6.compat.f) it2.next();
                            if (fVar != null && fVar.b() != null) {
                                ComponentName b7 = fVar.b();
                                String packageName3 = b7.getPackageName();
                                if (packageName2 == null || !packageName2.equals(packageName3)) {
                                    String flattenToString = b7.flattenToString();
                                    if (!flattenToString.endsWith(".") && hashSet3.add(flattenToString)) {
                                        if (!c2.a.E(flattenToString, combinedHiddenAndProtectedApps)) {
                                            U0 u02 = (U0) N5.get(flattenToString);
                                            if (u02 != null) {
                                                str = u02.f17374b;
                                            } else {
                                                str = null;
                                            }
                                            if (sharedPreferences != null) {
                                                str2 = str;
                                                StringBuilder sb = new StringBuilder();
                                                hashMap = N5;
                                                sb.append("custom_label_");
                                                sb.append(flattenToString);
                                                str3 = sharedPreferences.getString(sb.toString(), null);
                                                if (!TextUtils.isEmpty(str3)) {
                                                    if (TextUtils.isEmpty(str3) && fVar.e() != null) {
                                                        str3 = fVar.e().toString();
                                                    }
                                                    if (str3 == null) {
                                                        if (packageName3 != null) {
                                                            str3 = packageName3;
                                                        } else {
                                                            str3 = "";
                                                        }
                                                    }
                                                    String str4 = str3;
                                                    c2183e = (C2183e) c6.f24765a.get(flattenToString);
                                                    if (packageName3 == null) {
                                                        c2182d = (C2182d) c6.f24766b.get(packageName3);
                                                    } else {
                                                        c2182d = null;
                                                    }
                                                    if (c2183e == null) {
                                                        hashSet2 = hashSet3;
                                                        it = it2;
                                                        j6 = c2183e.f24754a;
                                                    } else {
                                                        hashSet2 = hashSet3;
                                                        it = it2;
                                                        j6 = 0;
                                                    }
                                                    if (c2183e == null) {
                                                        d6 = c2183e.f24755b;
                                                    } else {
                                                        d6 = 0.0d;
                                                    }
                                                    double d7 = d6;
                                                    if (c2182d == null) {
                                                        j7 = c2182d.f24750a;
                                                    } else {
                                                        j7 = 0;
                                                    }
                                                    if (c2182d == null) {
                                                        j8 = c2182d.f24751b;
                                                    } else {
                                                        j8 = 0;
                                                    }
                                                    double a6 = AbstractC2185g.a(j6, d7, j7, j8, c6.f24767c);
                                                    long j10 = j6;
                                                    HashSet hashSet4 = hashSet2;
                                                    C2184f c2184f = c6;
                                                    long max = Math.max(j10, j7);
                                                    if (u02 == null) {
                                                        j9 = u02.f17376d;
                                                    } else {
                                                        j9 = 0;
                                                    }
                                                    if (u02 == null) {
                                                        i6 = u02.f17373a;
                                                    } else {
                                                        i6 = 0;
                                                    }
                                                    arrayList2.add(new com.luutinhit.launcherios.utils.a(fVar, flattenToString, str4, a6, max, j9, i6));
                                                    N5 = hashMap;
                                                    it2 = it;
                                                    c6 = c2184f;
                                                    hashSet3 = hashSet4;
                                                }
                                            } else {
                                                str2 = str;
                                                hashMap = N5;
                                            }
                                            str3 = str2;
                                            if (TextUtils.isEmpty(str3)) {
                                                str3 = fVar.e().toString();
                                            }
                                            if (str3 == null) {
                                            }
                                            String str42 = str3;
                                            c2183e = (C2183e) c6.f24765a.get(flattenToString);
                                            if (packageName3 == null) {
                                            }
                                            if (c2183e == null) {
                                            }
                                            if (c2183e == null) {
                                            }
                                            double d72 = d6;
                                            if (c2182d == null) {
                                            }
                                            if (c2182d == null) {
                                            }
                                            double a62 = AbstractC2185g.a(j6, d72, j7, j8, c6.f24767c);
                                            long j102 = j6;
                                            HashSet hashSet42 = hashSet2;
                                            C2184f c2184f2 = c6;
                                            long max2 = Math.max(j102, j7);
                                            if (u02 == null) {
                                            }
                                            if (u02 == null) {
                                            }
                                            arrayList2.add(new com.luutinhit.launcherios.utils.a(fVar, flattenToString, str42, a62, max2, j9, i6));
                                            N5 = hashMap;
                                            it2 = it;
                                            c6 = c2184f2;
                                            hashSet3 = hashSet42;
                                        }
                                    }
                                }
                            }
                        }
                        Collections.sort(arrayList2, new D3.f(8));
                        int size = arrayList2.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj = arrayList2.get(i7);
                            i7++;
                            com.luutinhit.launcherios.utils.a aVar = (com.luutinhit.launcherios.utils.a) obj;
                            if (arrayList.size() < 8) {
                                Bitmap u4 = x02.u(aVar.f20668a.b(), b2);
                                if (u4 == null) {
                                    u4 = x02.w(aVar.f20668a);
                                }
                                if (u4 != null) {
                                    arrayList.add(new E3.h(arrayList.size(), aVar.f20670c, aVar.f20669b, u4));
                                }
                            }
                        }
                    } else {
                        File databasePath = applicationContext.getDatabasePath("app_icons.db");
                        HashSet hashSet5 = new HashSet(8);
                        if (databasePath != null && databasePath.exists() && !TextUtils.isEmpty(databasePath.getPath())) {
                            if (b6 != null && !b6.isEmpty()) {
                                hashSet = new HashSet(b6.size());
                                for (com.luutinhit.launcher6.compat.f fVar2 : b6) {
                                    if (fVar2 != null && fVar2.b() != null) {
                                        file2 = databasePath;
                                        hashSet.add(fVar2.b().flattenToString());
                                    } else {
                                        file2 = databasePath;
                                    }
                                    databasePath = file2;
                                }
                                file = databasePath;
                            } else {
                                file = databasePath;
                                hashSet = null;
                            }
                            String num = Integer.toString(Math.max(24, 24));
                            SQLiteDatabase openDatabase = SQLiteDatabase.openDatabase(file.getPath(), null, 1);
                            try {
                                Cursor query = openDatabase.query("icons", new String[]{"componentName", "label", "icon"}, "profileId = ? AND componentName IS NOT NULL AND componentName NOT LIKE ?", new String[]{Long.toString(f6), "%."}, null, null, "history DESC, (customIcon > 0) DESC, _id DESC", num);
                                if (query != null) {
                                    try {
                                        int columnIndexOrThrow = query.getColumnIndexOrThrow("componentName");
                                        int columnIndexOrThrow2 = query.getColumnIndexOrThrow("label");
                                        int columnIndexOrThrow3 = query.getColumnIndexOrThrow("icon");
                                        while (query.moveToNext() && arrayList.size() < 8) {
                                            String string = query.getString(columnIndexOrThrow);
                                            if (string != null && !string.endsWith(".") && !hashSet5.contains(string) && ((unflattenFromString = ComponentName.unflattenFromString(string)) == null || packageName2 == null || !packageName2.equals(unflattenFromString.getPackageName()))) {
                                                if (!c2.a.E(string, combinedHiddenAndProtectedApps)) {
                                                    String string2 = query.getString(columnIndexOrThrow2);
                                                    byte[] blob = query.getBlob(columnIndexOrThrow3);
                                                    if (blob != null) {
                                                        cursor = query;
                                                        try {
                                                            if (blob.length == 0) {
                                                                query = cursor;
                                                            } else {
                                                                HashSet hashSet6 = hashSet;
                                                                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(blob, 0, blob.length);
                                                                if (decodeByteArray != null) {
                                                                    hashSet5.add(string);
                                                                    arrayList.add(new E3.h(arrayList.size(), string2, string, decodeByteArray));
                                                                }
                                                                query = cursor;
                                                                hashSet = hashSet6;
                                                            }
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            Throwable th2 = th;
                                                            try {
                                                                cursor.close();
                                                                throw th2;
                                                            } catch (Throwable th3) {
                                                                th2.addSuppressed(th3);
                                                                throw th2;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        cursor = query;
                                    }
                                }
                                Cursor cursor2 = query;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                openDatabase.close();
                            } finally {
                            }
                        }
                        if (arrayList.size() < 8 && b6 != null && !b6.isEmpty()) {
                            for (com.luutinhit.launcher6.compat.f fVar3 : b6) {
                                if (arrayList.size() < 8) {
                                    if (fVar3 != null && fVar3.b() != null) {
                                        ComponentName b8 = fVar3.b();
                                        if (packageName2 == null || !packageName2.equals(b8.getPackageName())) {
                                            String flattenToString2 = b8.flattenToString();
                                            if (!flattenToString2.endsWith(".") && !hashSet5.contains(flattenToString2) && !c2.a.E(flattenToString2, combinedHiddenAndProtectedApps)) {
                                                try {
                                                    Drawable d8 = fVar3.d(320);
                                                    if (d8 != null) {
                                                        bitmap = f3.j(d8, b2, applicationContext);
                                                    } else {
                                                        bitmap = null;
                                                    }
                                                    if (bitmap != null) {
                                                        CharSequence e = fVar3.e();
                                                        if (e != null) {
                                                            packageName = e.toString();
                                                        } else {
                                                            packageName = b8.getPackageName();
                                                        }
                                                        hashSet5.add(flattenToString2);
                                                        arrayList.add(new E3.h(arrayList.size(), packageName, flattenToString2, bitmap));
                                                    }
                                                } catch (Throwable unused) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th5) {
                    th5.getMessage();
                }
                return arrayList;
            case 1:
                J4.b bVar = WeatherFragment.f20814Y0;
                Context context = this.f18847l;
                String k5 = com.luutinhit.weather.network.n.k(context);
                String e4 = com.luutinhit.weather.network.n.e();
                long l2 = com.luutinhit.weather.network.n.l(context);
                if ((!com.luutinhit.weather.network.n.t(context, 1, k5, e4, l2, 0.0d, 0.0d) || !com.luutinhit.weather.network.n.t(context, 2, k5, e4, l2, 0.0d, 0.0d) || !com.luutinhit.weather.network.n.t(context, 3, k5, e4, l2, 0.0d, 0.0d)) && com.luutinhit.weather.network.n.n(context) != null) {
                    z5 = true;
                }
                return Boolean.valueOf(z5);
            default:
                J4.b bVar2 = WeatherFragment.f20814Y0;
                Context context2 = this.f18847l;
                String k6 = com.luutinhit.weather.network.n.k(context2);
                String e6 = com.luutinhit.weather.network.n.e();
                long l5 = com.luutinhit.weather.network.n.l(context2);
                if ((!com.luutinhit.weather.network.n.t(context2, 1, k6, e6, l5, 0.0d, 0.0d) || !com.luutinhit.weather.network.n.t(context2, 2, k6, e6, l5, 0.0d, 0.0d) || !com.luutinhit.weather.network.n.t(context2, 3, k6, e6, l5, 0.0d, 0.0d)) && com.luutinhit.weather.network.n.n(context2) != null) {
                    z5 = true;
                }
                return Boolean.valueOf(z5);
        }
    }
}
