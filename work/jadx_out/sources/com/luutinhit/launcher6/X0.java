package com.luutinhit.launcher6;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.Im;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.Stack;
import s3.C2117f;
import w3.AbstractC2180b;
import w3.C2179a;
import w3.C2191m;

/* loaded from: classes.dex */
public final class X0 {

    /* renamed from: w, reason: collision with root package name */
    public static final Object f17512w = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final com.luutinhit.launcher6.compat.r f17514b;

    /* renamed from: c, reason: collision with root package name */
    public final V0 f17515c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f17516d;

    /* renamed from: h, reason: collision with root package name */
    public final Context f17518h;

    /* renamed from: i, reason: collision with root package name */
    public final PackageManager f17519i;

    /* renamed from: j, reason: collision with root package name */
    public final com.luutinhit.launcher6.compat.j f17520j;

    /* renamed from: k, reason: collision with root package name */
    public final SharedPreferences f17521k;

    /* renamed from: m, reason: collision with root package name */
    public final int f17523m;

    /* renamed from: n, reason: collision with root package name */
    public final int f17524n;

    /* renamed from: o, reason: collision with root package name */
    public final int f17525o;

    /* renamed from: p, reason: collision with root package name */
    public final BitmapFactory.Options f17526p;

    /* renamed from: s, reason: collision with root package name */
    public String f17529s;

    /* renamed from: t, reason: collision with root package name */
    public Bitmap f17530t;

    /* renamed from: u, reason: collision with root package name */
    public Canvas f17531u;

    /* renamed from: v, reason: collision with root package name */
    public Paint f17532v;

    /* renamed from: a, reason: collision with root package name */
    public final H2 f17513a = new H2();
    public final HashMap e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f17517f = new HashMap();
    public final HashMap g = new HashMap();

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f17522l = new HashMap(50);

    /* renamed from: q, reason: collision with root package name */
    public final Rect f17527q = new Rect();

    /* renamed from: r, reason: collision with root package name */
    public final Rect f17528r = new Rect();

    public X0(Context context, C1576g1 c1576g1) {
        this.f17518h = context;
        this.f17519i = context.getPackageManager();
        this.f17514b = com.luutinhit.launcher6.compat.r.e(context);
        this.f17520j = com.luutinhit.launcher6.compat.j.c(context);
        Rect rect = f3.f18250a;
        this.f17521k = context.getSharedPreferences("com.luutinhit.launcher6.prefs", 0);
        this.f17523m = c1576g1.f18283i;
        this.f17515c = new V0(context, c1576g1.f18282h);
        this.f17516d = new Handler(LauncherModel.f17119A.getLooper());
        this.f17524n = context.getResources().getColor(R.color.quantum_panel_bg_color);
        this.f17525o = context.getResources().getColor(R.color.quantum_panel_bg_color_dark);
        BitmapFactory.Options options = new BitmapFactory.Options();
        this.f17526p = options;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        X();
    }

    public static void M(ContentValues contentValues) {
        contentValues.put("customIcon", (Integer) 0);
        contentValues.putNull("iconName");
        contentValues.put("data1", (Integer) 0);
        contentValues.put("lastUpdated", (Integer) 0);
        contentValues.put("version", (Integer) 0);
        contentValues.put("data3", (Integer) 0);
        contentValues.putNull("data4");
    }

    public static ContentValues g() {
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("history", Long.valueOf(System.currentTimeMillis()));
        return contentValues;
    }

    public static C2191m x(String str, com.luutinhit.launcher6.compat.q qVar) {
        return new C2191m(new ComponentName(str, Up.n(str, ".")), qVar);
    }

    public final synchronized void A(W2 w22, ComponentName componentName, com.luutinhit.launcher6.compat.f fVar, com.luutinhit.launcher6.compat.q qVar, boolean z5, boolean z6) {
        boolean z7;
        T0 e = e(componentName, fVar, qVar, z5, z6);
        Bitmap bitmap = e.f17357a;
        if (bitmap == null) {
            bitmap = m(qVar);
        }
        w22.f17433G = bitmap;
        w22.f18371y = f3.J(e.f17360d);
        if (this.g.get(qVar) == e.f17357a) {
            z7 = true;
        } else {
            z7 = false;
        }
        w22.f17430D = z7;
        w22.f17431E = e.f17361f;
    }

    public final synchronized void B(W2 w22, Intent intent, com.luutinhit.launcher6.compat.q qVar, boolean z5) {
        Throwable th;
        try {
            try {
                ComponentName component = intent.getComponent();
                if (component == null) {
                    try {
                        w22.f17433G = m(qVar);
                        w22.f18371y = "";
                        w22.f17430D = true;
                        w22.f17431E = false;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    A(w22, component, this.f17520j.g(intent, qVar), qVar, true, z5);
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final synchronized void C(String str, com.luutinhit.launcher6.compat.q qVar, boolean z5, C2117f c2117f) {
        T0 o5 = o(str, qVar, z5);
        Bitmap bitmap = o5.f17357a;
        if (bitmap == null) {
            bitmap = m(qVar);
        }
        c2117f.f24056B = bitmap;
        c2117f.f18371y = f3.J(o5.f17360d);
        c2117f.f24057C = o5.f17361f;
        c2117f.f18372z = o5.e;
    }

    public final synchronized void D() {
        this.f17522l.clear();
        this.f17530t = null;
        this.f17531u = null;
        this.f17532v = null;
        AbstractC2180b.d();
        X();
        try {
            ContentValues contentValues = new ContentValues(5);
            contentValues.put("lastUpdated", (Integer) 0);
            contentValues.put("version", (Integer) 0);
            contentValues.put("system_state", "");
            contentValues.put("data3", (Integer) 0);
            contentValues.putNull("data4");
            this.f17515c.j(contentValues, null, null);
            ContentValues contentValues2 = new ContentValues(2);
            contentValues2.putNull("icon");
            contentValues2.putNull("icon_low_res");
            this.f17515c.j(contentValues2, "customIcon = 0 OR data1 IN (0, -1, 1)", null);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final boolean E(int i6, String str) {
        HashMap hashMap = this.e;
        Integer num = (Integer) hashMap.get(str);
        if (num != null && num.intValue() == i6) {
            return true;
        }
        if (!hashMap.containsValue(Integer.valueOf(i6))) {
            hashMap.put(str, Integer.valueOf(i6));
            return true;
        }
        return false;
    }

    public final boolean F(int i6, String str) {
        if (TextUtils.isEmpty(str) || "__system_default__".equals(str) || i6 == 2 || str.startsWith("/") || ((i6 != 1 && i6 != 0) || y(str) != 0)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0072, code lost:
    
        if (r3 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0078, code lost:
    
        if (r3 == null) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean G(String str, com.luutinhit.launcher6.compat.q qVar) {
        Cursor cursor = null;
        try {
            long f6 = this.f17514b.f(qVar);
            V0 v02 = this.f17515c;
            String[] strArr = {"customIcon", "iconName", "data1"};
            String[] strArr2 = {str.concat("/%"), Long.toString(f6)};
            v02.getClass();
            try {
                cursor = ((com.luutinhit.weather.g) v02.f23787c).getReadableDatabase().query((String) v02.f23786b, strArr, "componentName LIKE ? AND profileId = ? AND (customIcon > 0 OR (iconName IS NOT NULL AND iconName != ''))", strArr2, null, null, null, null);
            } catch (Throwable unused) {
            }
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    int i6 = cursor.getInt(0);
                    String string = cursor.getString(1);
                    if (!F(cursor.getInt(2), string) && (i6 > 0 || !TextUtils.isEmpty(string))) {
                        cursor.close();
                        return true;
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public final Drawable H(com.luutinhit.launcher6.compat.f fVar) {
        Drawable drawable;
        int identifier;
        int i6 = this.f17523m;
        try {
            drawable = fVar.d(i6);
        } catch (Throwable unused) {
            drawable = null;
        }
        if (drawable != null && !AbstractC2180b.n(drawable)) {
            return drawable;
        }
        ApplicationInfo a6 = fVar.a();
        if (a6 != null && a6.icon != 0) {
            try {
                Resources resourcesForApplication = this.f17519i.getResourcesForApplication(a6);
                int i7 = a6.icon;
                String resourceEntryName = resourcesForApplication.getResourceEntryName(i7);
                if (resourceEntryName != null && resourceEntryName.endsWith("_round") && (identifier = resourcesForApplication.getIdentifier(resourceEntryName.substring(0, resourceEntryName.length() - 6), resourcesForApplication.getResourceTypeName(a6.icon), resourcesForApplication.getResourcePackageName(a6.icon))) != 0) {
                    i7 = identifier;
                }
                if (i7 != 0) {
                    Drawable drawableForDensity = resourcesForApplication.getDrawableForDensity(i7, i6, null);
                    if (drawableForDensity != null) {
                        if (!AbstractC2180b.n(drawableForDensity)) {
                            return drawableForDensity;
                        }
                    }
                    if (drawable == null) {
                        drawable = drawableForDensity;
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        if (drawable == null) {
            return p();
        }
        return drawable;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ContentValues I(Bitmap bitmap, String str, int i6, int i7, int i8, String str2, int i9, int i10, Bitmap bitmap2) {
        byte[] bArr;
        ContentValues contentValues = new ContentValues();
        contentValues.put("icon", f3.s(bitmap));
        contentValues.put("label", str);
        contentValues.put("system_state", this.f17529s);
        contentValues.put("customIcon", Integer.valueOf(i7));
        try {
        } catch (Throwable th) {
            th.getMessage();
        }
        if (i7 > 0) {
            if (i9 != -1 && i8 != -1) {
                if (i9 == 1 && i8 > 0) {
                    contentValues.put("data1", (Integer) 1);
                    contentValues.put("iconName", this.f17518h.getResources().getResourceEntryName(i8));
                } else {
                    if (i9 == 2) {
                        if (!TextUtils.isEmpty(str2)) {
                            contentValues.put("data1", (Integer) 2);
                            contentValues.put("iconName", str2);
                        }
                    }
                    if (AbstractC2180b.q() && (16777216 & i10) != 0) {
                        contentValues.put("data3", Integer.valueOf(i10));
                        if ((33554432 & i10) == 0) {
                            bArr = AbstractC2180b.e(bitmap2);
                        } else {
                            bArr = null;
                        }
                        if (bArr == null) {
                            contentValues.put("data4", bArr);
                        } else {
                            contentValues.putNull("data4");
                        }
                    }
                    if (i6 != 0) {
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, Math.max(1, bitmap.getWidth() / 5), Math.max(1, bitmap.getHeight() / 5), true);
                        contentValues.put("icon_low_res", f3.s(createScaledBitmap));
                        if (createScaledBitmap != bitmap) {
                            createScaledBitmap.recycle();
                        }
                    } else {
                        synchronized (this) {
                            try {
                                int max = Math.max(1, bitmap.getWidth() / 5);
                                int max2 = Math.max(1, bitmap.getHeight() / 5);
                                Bitmap bitmap3 = this.f17530t;
                                if (bitmap3 != null) {
                                    if (bitmap3.getWidth() == max) {
                                        if (this.f17530t.getHeight() != max2) {
                                        }
                                        this.f17531u.drawColor(i6);
                                        this.f17527q.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                                        this.f17528r.set(0, 0, this.f17530t.getWidth(), this.f17530t.getHeight());
                                        this.f17531u.drawBitmap(bitmap, this.f17527q, this.f17528r, this.f17532v);
                                        contentValues.put("icon_low_res", f3.s(this.f17530t));
                                    }
                                }
                                this.f17530t = Bitmap.createBitmap(max, max2, Bitmap.Config.RGB_565);
                                this.f17531u = new Canvas(this.f17530t);
                                this.f17532v = new Paint(3);
                                this.f17531u.drawColor(i6);
                                this.f17527q.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                                this.f17528r.set(0, 0, this.f17530t.getWidth(), this.f17530t.getHeight());
                                this.f17531u.drawBitmap(bitmap, this.f17527q, this.f17528r, this.f17532v);
                                contentValues.put("icon_low_res", f3.s(this.f17530t));
                            } finally {
                            }
                        }
                    }
                    return contentValues;
                }
            } else {
                contentValues.put("data1", (Integer) (-1));
                contentValues.put("iconName", "__system_default__");
            }
        } else {
            contentValues.put("data1", (Integer) 0);
            contentValues.putNull("iconName");
        }
        if (AbstractC2180b.q()) {
            contentValues.put("data3", Integer.valueOf(i10));
            if ((33554432 & i10) == 0) {
            }
            if (bArr == null) {
            }
        }
        if (i6 != 0) {
        }
        return contentValues;
    }

    public final boolean J(C2191m c2191m, T0 t02, boolean z5) {
        boolean z6;
        String str;
        String[] strArr;
        BitmapFactory.Options options;
        Bitmap bitmap;
        String str2;
        ComponentName componentName = c2191m.f24799a;
        com.luutinhit.launcher6.compat.r rVar = this.f17514b;
        V0 v02 = this.f17515c;
        boolean z7 = false;
        if (!z5 && AbstractC2180b.q()) {
            z6 = true;
        } else {
            z6 = false;
        }
        Cursor cursor = null;
        r11 = null;
        Bitmap bitmap2 = null;
        Cursor cursor2 = null;
        try {
            if (z6) {
                strArr = new String[]{"icon", "label", "data1", "iconName", "data3", "data4"};
            } else {
                if (z5) {
                    str = "icon_low_res";
                } else {
                    str = "icon";
                }
                strArr = new String[]{str, "label", "data1", "iconName"};
            }
            com.luutinhit.launcher6.compat.q qVar = c2191m.f24800b;
            Cursor i6 = v02.i("componentName = ? AND profileId = ?", strArr, new String[]{componentName.flattenToString(), Long.toString(rVar.f(qVar))});
            if (i6 != null) {
                try {
                    if (i6.moveToNext()) {
                        if (F(i6.getInt(2), i6.getString(3))) {
                            t02.f17357a = null;
                            i6.close();
                            return true;
                        }
                        if (z5) {
                            options = this.f17526p;
                        } else {
                            options = null;
                        }
                        try {
                            byte[] blob = i6.getBlob(0);
                            bitmap = BitmapFactory.decodeByteArray(blob, 0, blob.length, options);
                        } catch (Throwable unused) {
                            bitmap = null;
                        }
                        t02.f17357a = bitmap;
                        t02.f17361f = z5;
                        String string = i6.getString(1);
                        t02.f17360d = string;
                        if (string == null) {
                            Context context = this.f17518h;
                            String packageName = componentName.getPackageName();
                            Rect rect = f3.f18250a;
                            try {
                                PackageManager packageManager = context.getPackageManager();
                                str2 = (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 128));
                            } catch (Throwable unused2) {
                                str2 = "";
                            }
                            t02.f17360d = str2;
                            t02.e = "";
                        } else {
                            t02.e = rVar.b(string, qVar);
                        }
                        if (z6 && t02.f17357a != null) {
                            int i7 = i6.getInt(4);
                            if ((16777216 & i7) != 0) {
                                if ((33554432 & i7) != 0 && i6.getType(5) == 4) {
                                    bitmap2 = AbstractC2180b.f(i6.getBlob(5));
                                }
                                t02.f17358b = i7;
                                t02.f17359c = bitmap2;
                                AbstractC2180b.r(t02.f17357a, new C2179a(bitmap2, i7, w3.M.J(componentName)));
                            }
                        }
                        Bitmap bitmap3 = t02.f17357a;
                        if (bitmap3 == null || (!z5 && bitmap3.getWidth() != v02.f17382d)) {
                            z7 = true;
                        }
                        i6.close();
                        return z7;
                    }
                } catch (SQLiteException unused3) {
                    cursor2 = i6;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    return true;
                } catch (Throwable th) {
                    th = th;
                    cursor = i6;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (i6 != null) {
                i6.close();
                return true;
            }
        } catch (SQLiteException unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
        return true;
    }

    public final void K(ComponentName componentName, Bitmap bitmap, String str, long j6, C1576g1 c1576g1) {
        String str2;
        try {
            this.f17518h.getPackageManager().getActivityIcon(componentName);
        } catch (PackageManager.NameNotFoundException unused) {
            String l2 = l(componentName);
            if (l2 != null) {
                str2 = l2;
            } else {
                str2 = str;
            }
            if (str2 != null) {
                int i6 = c1576g1.f18282h;
                ContentValues I5 = I(Bitmap.createScaledBitmap(bitmap, i6, i6, true), str2, 0, 0, 0, null, 0, 0, null);
                String flattenToString = componentName.flattenToString();
                I5.put("componentName", flattenToString);
                I5.put("profileId", Long.valueOf(j6));
                int i7 = 0;
                try {
                    i7 = this.f17521k.getInt(componentName.flattenToString(), 0);
                } catch (Throwable unused2) {
                }
                if (i7 > 0) {
                    I5.put("data2", Integer.valueOf(i7));
                }
                this.f17515c.k(I5, g(), new String[]{flattenToString, Long.toString(j6)});
            }
        }
    }

    public final void L(ContentValues contentValues, ComponentName componentName, PackageInfo packageInfo, long j6) {
        contentValues.put("componentName", componentName.flattenToString());
        contentValues.put("profileId", Long.valueOf(j6));
        contentValues.put("lastUpdated", Long.valueOf(packageInfo.lastUpdateTime));
        contentValues.put("version", Integer.valueOf(packageInfo.versionCode));
        int i6 = 0;
        try {
            i6 = this.f17521k.getInt(componentName.flattenToString(), 0);
        } catch (Throwable unused) {
        }
        if (i6 > 0) {
            contentValues.put("data2", Integer.valueOf(i6));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        if (r2 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006a, code lost:
    
        if (r2 == null) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized HashMap N(long j6) {
        HashMap hashMap;
        hashMap = new HashMap();
        Cursor cursor = null;
        try {
            cursor = this.f17515c.i("profileId = ? AND componentName IS NOT NULL AND componentName NOT LIKE ?", new String[]{"_id", "componentName", "label", "data2", "history"}, new String[]{Long.toString(j6), "%."});
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    String string = cursor.getString(1);
                    if (string != null && !string.endsWith(".")) {
                        hashMap.put(string, new U0(cursor.getInt(0), cursor.getInt(3), cursor.getLong(4), cursor.getString(2)));
                    }
                }
            }
        } catch (Throwable th) {
            try {
                th.getMessage();
            } finally {
            }
        }
        return hashMap;
    }

    public final synchronized void O(ComponentName componentName, com.luutinhit.launcher6.compat.q qVar) {
        this.f17522l.remove(new C2191m(componentName, qVar));
        this.e.remove(componentName.getPackageName());
    }

    public final void P(String str, com.luutinhit.launcher6.compat.q qVar) {
        HashSet hashSet = new HashSet();
        HashMap hashMap = this.f17522l;
        for (C2191m c2191m : hashMap.keySet()) {
            if (c2191m.f24799a.getPackageName().equals(str) && c2191m.f24800b.equals(qVar)) {
                hashSet.add(c2191m);
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            C2191m c2191m2 = (C2191m) it.next();
            if (c2191m2 != null) {
                hashMap.remove(c2191m2);
                ComponentName componentName = c2191m2.f24799a;
                if (componentName != null) {
                    this.e.remove(componentName.getPackageName());
                }
            }
        }
    }

    public final void Q(String str, com.luutinhit.launcher6.compat.q qVar) {
        HashSet hashSet = new HashSet();
        HashMap hashMap = this.f17522l;
        for (C2191m c2191m : hashMap.keySet()) {
            if (c2191m.f24799a.flattenToString().equals(str) && c2191m.f24800b.equals(qVar)) {
                hashSet.add(c2191m);
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            C2191m c2191m2 = (C2191m) it.next();
            if (c2191m2 != null) {
                hashMap.remove(c2191m2);
                ComponentName componentName = c2191m2.f24799a;
                if (componentName != null) {
                    this.e.remove(componentName.getPackageName());
                }
            }
        }
    }

    public final synchronized void R(String str, com.luutinhit.launcher6.compat.q qVar) {
        P(str, qVar);
        long f6 = this.f17514b.f(qVar);
        this.f17515c.b("componentName LIKE ? AND profileId = ?", new String[]{str + "/%", Long.toString(f6)});
    }

    public final synchronized void S(int i6) {
        try {
            if (this.f17530t != null) {
                this.f17530t = null;
                this.f17531u = null;
                this.f17532v = null;
            }
            if (i6 == 15 || i6 >= 60) {
                this.f17522l.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ContentValues T(com.luutinhit.launcher6.compat.f fVar, boolean z5, Im im) {
        T0 t02;
        Im k5;
        int v5;
        int i6;
        CharSequence l2;
        Bitmap bitmap;
        Bitmap bitmap2;
        ComponentName b2 = fVar.b();
        C2191m c2191m = new C2191m(b2, fVar.f());
        HashMap hashMap = this.f17522l;
        V0 v02 = this.f17515c;
        Drawable drawable = null;
        if (z5 || (t02 = (T0) hashMap.get(c2191m)) == null || t02.f17361f || (bitmap2 = t02.f17357a) == null || bitmap2.getWidth() != v02.f17382d || t02.f17357a.getHeight() != v02.f17382d || (AbstractC2180b.q() && (t02.f17358b & 16777216) == 0)) {
            t02 = null;
        }
        if (im != null) {
            k5 = im;
        } else {
            k5 = k(c2191m);
        }
        int i7 = k5.f8763b;
        int i8 = k5.f8764c;
        if (t02 == null) {
            t02 = new T0();
            if (im == null && i8 > 0 && i7 != -1 && i7 != 1) {
                bitmap = j(c2191m);
            } else {
                bitmap = null;
            }
            if (bitmap != null && bitmap.getWidth() == v02.f17382d) {
                t02.f17357a = bitmap;
            } else {
                Context context = this.f17518h;
                if (i7 == -1) {
                    drawable = H(fVar);
                    t02.f17357a = f3.j(drawable, fVar.f(), context);
                } else {
                    if (i7 == 1) {
                        k5.f8762a = v(c2191m, k5.f8762a, String.valueOf(fVar.e()), fVar.a());
                    }
                    Drawable n2 = n(k5);
                    if (n2 != null) {
                        t02.f17357a = f3.j(n2, fVar.f(), context);
                        drawable = n2;
                    } else if (bitmap != null) {
                        int i9 = v02.f17382d;
                        t02.f17357a = Bitmap.createScaledBitmap(bitmap, i9, i9, true);
                    } else {
                        drawable = H(fVar);
                        t02.f17357a = f3.j(drawable, fVar.f(), context);
                        i8 = 0;
                    }
                }
                i8 = 1;
            }
            if (drawable != null) {
                i(t02, drawable, b2);
            }
        } else if (i8 == 0 && i7 == 1 && k5.f8762a == 0 && (v5 = v(c2191m, 0, String.valueOf(fVar.e()), fVar.a())) > 0) {
            k5.f8762a = v5;
            i6 = 1;
            l2 = l(b2);
            if (l2 == null) {
                l2 = fVar.e();
            }
            t02.f17360d = l2;
            t02.e = this.f17514b.b(l2, fVar.f());
            hashMap.put(new C2191m(fVar.b(), fVar.f()), t02);
            return I(t02.f17357a, t02.f17360d.toString(), this.f17524n, i6, k5.f8762a, (String) k5.f8765d, k5.f8763b, t02.f17358b, t02.f17359c);
        }
        i6 = i8;
        l2 = l(b2);
        if (l2 == null) {
        }
        t02.f17360d = l2;
        t02.e = this.f17514b.b(l2, fVar.f());
        hashMap.put(new C2191m(fVar.b(), fVar.f()), t02);
        return I(t02.f17357a, t02.f17360d.toString(), this.f17524n, i6, k5.f8762a, (String) k5.f8765d, k5.f8763b, t02.f17358b, t02.f17359c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x04eb, code lost:
    
        if (r7 != null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x04f2, code lost:
    
        if (r9.isEmpty() != false) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x04f4, code lost:
    
        r6.b(com.luutinhit.launcher6.f3.e(r9), null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0500, code lost:
    
        if (r46.isEmpty() == false) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0506, code lost:
    
        if (r10.isEmpty() != false) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0509, code lost:
    
        r2 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0525, code lost:
    
        if (r14 == null) goto L254;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x052b, code lost:
    
        if (r14.isEmpty() != false) goto L254;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x052d, code lost:
    
        r4 = r20;
        r5 = r22;
        r4.postAtTime(new com.luutinhit.launcher6.E0(r49, r2, r14), r5, android.os.SystemClock.uptimeMillis() + 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0545, code lost:
    
        r7 = r4;
        r8 = r5;
        r10 = r16;
        r9 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0541, code lost:
    
        r4 = r20;
        r5 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x050c, code lost:
    
        r5 = new java.util.Stack();
        r5.addAll(r46.values());
        r2 = r18;
        new com.luutinhit.launcher6.W0(r49, r2, r33, r5, r10).a();
     */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0368 A[Catch: all -> 0x035c, TryCatch #14 {all -> 0x035c, blocks: (B:159:0x0364, B:161:0x0368, B:163:0x036f, B:165:0x0377, B:169:0x0381, B:174:0x0392, B:154:0x0351), top: B:158:0x0364 }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03f0 A[Catch: all -> 0x03a3, TryCatch #2 {all -> 0x03a3, blocks: (B:178:0x039f, B:191:0x03e8, B:193:0x03f0, B:201:0x0408, B:204:0x0436, B:219:0x042e), top: B:177:0x039f }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void U(HashSet hashSet) {
        com.luutinhit.launcher6.compat.q qVar;
        List b2;
        Set set;
        long j6;
        Stack stack;
        HashMap hashMap;
        HashMap hashMap2;
        Handler handler;
        Object obj;
        V0 v02;
        Cursor cursor;
        String[] strArr;
        int columnIndex;
        int columnIndex2;
        Stack stack2;
        int columnIndex3;
        int columnIndex4;
        Stack stack3;
        int columnIndex5;
        HashMap hashMap3;
        int columnIndex6;
        String str;
        int columnIndex7;
        String str2;
        int columnIndex8;
        String str3;
        int i6;
        Set set2;
        int i7;
        int i8;
        ComponentName componentName;
        long j7;
        int i9;
        String str4;
        int i10;
        int i11;
        String str5;
        int i12;
        V0 v03;
        boolean z5;
        String str6;
        String str7;
        boolean z6;
        boolean z7;
        Stack stack4;
        Iterator it;
        Handler handler2 = this.f17516d;
        Object obj2 = f17512w;
        handler2.removeCallbacksAndMessages(obj2);
        X();
        com.luutinhit.launcher6.compat.r rVar = this.f17514b;
        Iterator it2 = rVar.i().iterator();
        while (it2.hasNext() && (b2 = this.f17520j.b(null, (qVar = (com.luutinhit.launcher6.compat.q) it2.next()))) != null && !b2.isEmpty()) {
            if (com.luutinhit.launcher6.compat.q.b().equals(qVar)) {
                set = hashSet;
            } else {
                set = Collections.EMPTY_SET;
            }
            V0 v04 = this.f17515c;
            long f6 = rVar.f(qVar);
            PackageManager packageManager = this.f17518h.getPackageManager();
            HashMap hashMap4 = new HashMap();
            com.luutinhit.launcher6.compat.r rVar2 = rVar;
            for (Iterator<PackageInfo> it3 = packageManager.getInstalledPackages(8192).iterator(); it3.hasNext(); it3 = it3) {
                PackageInfo next = it3.next();
                hashMap4.put(next.packageName, next);
            }
            HashMap hashMap5 = new HashMap(b2.size());
            Iterator it4 = b2.iterator();
            while (it4.hasNext()) {
                Iterator it5 = it4;
                com.luutinhit.launcher6.compat.f fVar = (com.luutinhit.launcher6.compat.f) it4.next();
                if (fVar != null && fVar.b() != null) {
                    it = it2;
                    hashMap5.put(fVar.b(), fVar);
                } else {
                    it = it2;
                }
                it2 = it;
                it4 = it5;
            }
            Iterator it6 = it2;
            HashSet hashSet2 = new HashSet();
            Stack stack5 = new Stack();
            if (AbstractC2180b.q()) {
                stack = new Stack();
                j6 = f6;
            } else {
                j6 = f6;
                stack = null;
            }
            try {
                if (AbstractC2180b.q()) {
                    strArr = new String[]{"_id", "componentName", "lastUpdated", "version", "system_state", "customIcon", "iconName", "data1", "data3"};
                } else {
                    strArr = new String[]{"_id", "componentName", "lastUpdated", "version", "system_state", "customIcon", "iconName", "data1"};
                }
                handler = handler2;
                try {
                    obj = obj2;
                } catch (Throwable th) {
                    th = th;
                    hashMap = hashMap4;
                    hashMap2 = hashMap5;
                    obj = obj2;
                    v02 = v04;
                    cursor = null;
                    try {
                        th.getMessage();
                    } finally {
                        if (cursor != null) {
                            cursor.close();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                hashMap = hashMap4;
                hashMap2 = hashMap5;
                handler = handler2;
            }
            try {
                cursor = v04.i("profileId = ? ", strArr, new String[]{Long.toString(j6)});
            } catch (Throwable th3) {
                th = th3;
                hashMap = hashMap4;
                hashMap2 = hashMap5;
                v02 = v04;
                cursor = null;
                th.getMessage();
            }
            if (cursor != null) {
                try {
                    columnIndex = cursor.getColumnIndex("componentName");
                    columnIndex2 = cursor.getColumnIndex("lastUpdated");
                    stack2 = stack;
                    try {
                        columnIndex3 = cursor.getColumnIndex("version");
                        columnIndex4 = cursor.getColumnIndex("_id");
                        stack3 = stack5;
                        try {
                            columnIndex5 = cursor.getColumnIndex("system_state");
                            hashMap3 = hashMap5;
                            try {
                                columnIndex6 = cursor.getColumnIndex("customIcon");
                                str = "system_state";
                                columnIndex7 = cursor.getColumnIndex("iconName");
                                str2 = "version";
                                columnIndex8 = cursor.getColumnIndex("data1");
                                str3 = "lastUpdated";
                                if (AbstractC2180b.q()) {
                                    i6 = cursor.getColumnIndex("data3");
                                } else {
                                    i6 = -1;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                hashMap = hashMap4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            hashMap = hashMap4;
                            hashMap2 = hashMap5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        hashMap = hashMap4;
                        hashMap2 = hashMap5;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    hashMap = hashMap4;
                    hashMap2 = hashMap5;
                    v02 = v04;
                }
                while (cursor.moveToNext()) {
                    if (columnIndex >= 0) {
                        if (columnIndex4 >= 0) {
                            int i13 = cursor.getInt(columnIndex4);
                            int i14 = columnIndex4;
                            String string = cursor.getString(columnIndex);
                            if (string != null) {
                                i8 = columnIndex;
                                componentName = ComponentName.unflattenFromString(string);
                            } else {
                                i8 = columnIndex;
                                componentName = null;
                            }
                            if (componentName == null) {
                                hashSet2.add(Integer.valueOf(i13));
                                columnIndex4 = i14;
                                columnIndex = i8;
                            } else {
                                int i15 = i6;
                                PackageInfo packageInfo = (PackageInfo) hashMap4.get(componentName.getPackageName());
                                if (packageInfo == null) {
                                    if (!set.contains(componentName.getPackageName())) {
                                        O(componentName, qVar);
                                        hashSet2.add(Integer.valueOf(i13));
                                    }
                                    columnIndex4 = i14;
                                    columnIndex = i8;
                                    i6 = i15;
                                } else {
                                    hashMap = hashMap4;
                                    try {
                                    } catch (Throwable th8) {
                                        th = th8;
                                        v02 = v04;
                                        stack = stack2;
                                        stack5 = stack3;
                                        hashMap2 = hashMap3;
                                        th.getMessage();
                                    }
                                    if ((packageInfo.applicationInfo.flags & 16777216) != 0) {
                                        columnIndex4 = i14;
                                        columnIndex = i8;
                                        i6 = i15;
                                        hashMap4 = hashMap;
                                    } else {
                                        if (columnIndex2 >= 0) {
                                            j7 = cursor.getLong(columnIndex2);
                                        } else {
                                            j7 = 0;
                                        }
                                        if (columnIndex3 >= 0) {
                                            i9 = cursor.getInt(columnIndex3);
                                        } else {
                                            i9 = 0;
                                        }
                                        if (columnIndex5 >= 0) {
                                            set2 = set;
                                            str4 = cursor.getString(columnIndex5);
                                        } else {
                                            set2 = set;
                                            str4 = null;
                                        }
                                        if (columnIndex6 >= 0) {
                                            i10 = cursor.getInt(columnIndex6);
                                        } else {
                                            i10 = 0;
                                        }
                                        if (columnIndex7 >= 0) {
                                            i11 = columnIndex6;
                                            str5 = cursor.getString(columnIndex7);
                                        } else {
                                            i11 = columnIndex6;
                                            str5 = null;
                                        }
                                        if (columnIndex8 >= 0) {
                                            i7 = columnIndex7;
                                            i12 = cursor.getInt(columnIndex8);
                                        } else {
                                            i7 = columnIndex7;
                                            i12 = 0;
                                        }
                                        boolean F4 = F(i12, str5);
                                        int i16 = columnIndex5;
                                        if (string.endsWith(".")) {
                                            if (F4) {
                                                O(componentName, qVar);
                                                ContentValues contentValues = new ContentValues();
                                                M(contentValues);
                                                v04.j(contentValues, "_id = ?", new String[]{Integer.toString(i13)});
                                            } else if (i9 != packageInfo.versionCode || j7 != packageInfo.lastUpdateTime || !TextUtils.equals(this.f17529s, str4)) {
                                                ContentValues contentValues2 = new ContentValues();
                                                String str8 = str3;
                                                contentValues2.put(str8, Long.valueOf(packageInfo.lastUpdateTime));
                                                String str9 = str2;
                                                contentValues2.put(str9, Integer.valueOf(packageInfo.versionCode));
                                                String str10 = str;
                                                contentValues2.put(str10, this.f17529s);
                                                v04.j(contentValues2, "_id = ?", new String[]{Integer.toString(i13)});
                                                str2 = str9;
                                                str3 = str8;
                                                str = str10;
                                            }
                                            columnIndex4 = i14;
                                            columnIndex = i8;
                                            i6 = i15;
                                            hashMap4 = hashMap;
                                            set = set2;
                                            columnIndex6 = i11;
                                            columnIndex7 = i7;
                                            columnIndex5 = i16;
                                        } else {
                                            String str11 = str;
                                            int i17 = columnIndex8;
                                            HashMap hashMap6 = hashMap3;
                                            int i18 = columnIndex3;
                                            String str12 = str2;
                                            int i19 = columnIndex2;
                                            String str13 = str3;
                                            try {
                                                hashMap2 = hashMap6;
                                                try {
                                                    com.luutinhit.launcher6.compat.f fVar2 = (com.luutinhit.launcher6.compat.f) hashMap6.remove(componentName);
                                                    if (F4) {
                                                        try {
                                                            O(componentName, qVar);
                                                            if (fVar2 == null) {
                                                                hashSet2.add(Integer.valueOf(i13));
                                                                str = str11;
                                                                columnIndex8 = i17;
                                                            } else {
                                                                ContentValues contentValues3 = new ContentValues();
                                                                M(contentValues3);
                                                                v04.j(contentValues3, "_id = ?", new String[]{Integer.toString(i13)});
                                                                stack4 = stack3;
                                                                try {
                                                                    stack4.add(fVar2);
                                                                    str = str11;
                                                                    columnIndex8 = i17;
                                                                    stack3 = stack4;
                                                                } catch (Throwable th9) {
                                                                    th = th9;
                                                                    stack5 = stack4;
                                                                    v02 = v04;
                                                                    stack = stack2;
                                                                    th.getMessage();
                                                                }
                                                            }
                                                            str3 = str13;
                                                            columnIndex2 = i19;
                                                            columnIndex4 = i14;
                                                            columnIndex = i8;
                                                            i6 = i15;
                                                            hashMap4 = hashMap;
                                                            set = set2;
                                                            columnIndex6 = i11;
                                                            columnIndex7 = i7;
                                                            columnIndex5 = i16;
                                                            str2 = str12;
                                                            columnIndex3 = i18;
                                                            hashMap3 = hashMap2;
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                            stack4 = stack3;
                                                        }
                                                    } else {
                                                        stack5 = stack3;
                                                        try {
                                                            if (i10 == 0) {
                                                                try {
                                                                    if (TextUtils.isEmpty(str5)) {
                                                                        v03 = v04;
                                                                        z5 = true;
                                                                        if (i9 == packageInfo.versionCode) {
                                                                            str6 = str12;
                                                                            if (j7 == packageInfo.lastUpdateTime && TextUtils.equals(this.f17529s, str4)) {
                                                                                if (AbstractC2180b.q() && fVar2 != null && i15 >= 0) {
                                                                                    if ((cursor.getInt(i15) & 16777216) == 0) {
                                                                                        z7 = true;
                                                                                    } else {
                                                                                        z7 = false;
                                                                                    }
                                                                                    if (z7) {
                                                                                        if (z5) {
                                                                                            O(componentName, qVar);
                                                                                            stack5.add(fVar2);
                                                                                        } else if (stack2 != null) {
                                                                                            stack = stack2;
                                                                                            try {
                                                                                                stack.add(fVar2);
                                                                                                str = str11;
                                                                                                columnIndex8 = i17;
                                                                                                str3 = str13;
                                                                                                stack3 = stack5;
                                                                                                i6 = i15;
                                                                                                stack2 = stack;
                                                                                                columnIndex3 = i18;
                                                                                                columnIndex2 = i19;
                                                                                                columnIndex4 = i14;
                                                                                                columnIndex = i8;
                                                                                            } catch (Throwable th11) {
                                                                                                th = th11;
                                                                                                v02 = v03;
                                                                                                th.getMessage();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    stack = stack2;
                                                                                    str = str11;
                                                                                    columnIndex8 = i17;
                                                                                    str3 = str13;
                                                                                    stack3 = stack5;
                                                                                    i6 = i15;
                                                                                    stack2 = stack;
                                                                                    columnIndex3 = i18;
                                                                                    columnIndex2 = i19;
                                                                                    columnIndex4 = i14;
                                                                                    columnIndex = i8;
                                                                                } else {
                                                                                    str = str11;
                                                                                    columnIndex8 = i17;
                                                                                    str3 = str13;
                                                                                    stack3 = stack5;
                                                                                    columnIndex3 = i18;
                                                                                    columnIndex2 = i19;
                                                                                    columnIndex4 = i14;
                                                                                    columnIndex = i8;
                                                                                    i6 = i15;
                                                                                }
                                                                                hashMap4 = hashMap;
                                                                                set = set2;
                                                                                v04 = v03;
                                                                                columnIndex6 = i11;
                                                                                columnIndex5 = i16;
                                                                                hashMap3 = hashMap2;
                                                                                str2 = str6;
                                                                                columnIndex7 = i7;
                                                                            }
                                                                        } else {
                                                                            str6 = str12;
                                                                        }
                                                                        stack = stack2;
                                                                        int i20 = i9;
                                                                        boolean equals = TextUtils.equals(this.f17529s, str4);
                                                                        if (fVar2 == null) {
                                                                            O(componentName, qVar);
                                                                            hashSet2.add(Integer.valueOf(i13));
                                                                            str7 = str6;
                                                                            v02 = v03;
                                                                        } else if (!z5 && j7 > 0 && i20 > 0 && equals) {
                                                                            ContentValues contentValues4 = new ContentValues();
                                                                            contentValues4.put(str13, Long.valueOf(packageInfo.lastUpdateTime));
                                                                            str7 = str6;
                                                                            contentValues4.put(str7, Integer.valueOf(packageInfo.versionCode));
                                                                            contentValues4.put(str11, this.f17529s);
                                                                            String l2 = l(componentName);
                                                                            if (l2 == null) {
                                                                                l2 = fVar2.e().toString();
                                                                            }
                                                                            contentValues4.put("label", l2);
                                                                            v02 = v03;
                                                                            try {
                                                                                v02.j(contentValues4, "_id = ?", new String[]{Integer.toString(i13)});
                                                                                if (stack != null && i15 >= 0) {
                                                                                    if ((cursor.getInt(i15) & 16777216) == 0) {
                                                                                        z6 = true;
                                                                                    } else {
                                                                                        z6 = false;
                                                                                    }
                                                                                    if (z6) {
                                                                                        stack.add(fVar2);
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th12) {
                                                                                th = th12;
                                                                            }
                                                                        } else {
                                                                            str7 = str6;
                                                                            v02 = v03;
                                                                            if (z5 || !equals || j7 == 0 || i20 == 0) {
                                                                                O(componentName, qVar);
                                                                            }
                                                                            stack5.add(fVar2);
                                                                        }
                                                                        str = str11;
                                                                        columnIndex8 = i17;
                                                                        str3 = str13;
                                                                        stack3 = stack5;
                                                                        i6 = i15;
                                                                        stack2 = stack;
                                                                        columnIndex3 = i18;
                                                                        columnIndex2 = i19;
                                                                        columnIndex4 = i14;
                                                                        columnIndex = i8;
                                                                        hashMap4 = hashMap;
                                                                        columnIndex6 = i11;
                                                                        columnIndex5 = i16;
                                                                        hashMap3 = hashMap2;
                                                                        str2 = str7;
                                                                    }
                                                                } catch (Throwable th13) {
                                                                    th = th13;
                                                                }
                                                            }
                                                            if (i12 != -1 && !"__system_default__".equals(str5)) {
                                                                z5 = false;
                                                                if (i9 == packageInfo.versionCode) {
                                                                }
                                                                stack = stack2;
                                                                int i202 = i9;
                                                                boolean equals2 = TextUtils.equals(this.f17529s, str4);
                                                                if (fVar2 == null) {
                                                                }
                                                                str = str11;
                                                                columnIndex8 = i17;
                                                                str3 = str13;
                                                                stack3 = stack5;
                                                                i6 = i15;
                                                                stack2 = stack;
                                                                columnIndex3 = i18;
                                                                columnIndex2 = i19;
                                                                columnIndex4 = i14;
                                                                columnIndex = i8;
                                                                hashMap4 = hashMap;
                                                                columnIndex6 = i11;
                                                                columnIndex5 = i16;
                                                                hashMap3 = hashMap2;
                                                                str2 = str7;
                                                            }
                                                            if (i9 == packageInfo.versionCode) {
                                                            }
                                                            stack = stack2;
                                                            int i2022 = i9;
                                                            boolean equals22 = TextUtils.equals(this.f17529s, str4);
                                                            if (fVar2 == null) {
                                                            }
                                                            str = str11;
                                                            columnIndex8 = i17;
                                                            str3 = str13;
                                                            stack3 = stack5;
                                                            i6 = i15;
                                                            stack2 = stack;
                                                            columnIndex3 = i18;
                                                            columnIndex2 = i19;
                                                            columnIndex4 = i14;
                                                            columnIndex = i8;
                                                            hashMap4 = hashMap;
                                                            columnIndex6 = i11;
                                                            columnIndex5 = i16;
                                                            hashMap3 = hashMap2;
                                                            str2 = str7;
                                                        } catch (Throwable th14) {
                                                            th = th14;
                                                            stack = stack2;
                                                        }
                                                        v03 = v04;
                                                        z5 = true;
                                                    }
                                                } catch (Throwable th15) {
                                                    th = th15;
                                                    v02 = v04;
                                                    stack = stack2;
                                                    stack5 = stack3;
                                                    th.getMessage();
                                                }
                                            } catch (Throwable th16) {
                                                th = th16;
                                                v02 = v04;
                                                hashMap2 = hashMap6;
                                                stack = stack2;
                                                stack5 = stack3;
                                                th.getMessage();
                                            }
                                            v02 = v04;
                                            stack = stack2;
                                            th.getMessage();
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        set2 = set;
                        i7 = columnIndex7;
                        v02 = v04;
                        str = str;
                        columnIndex8 = columnIndex8;
                    }
                    v04 = v02;
                    set = set2;
                    columnIndex7 = i7;
                }
                stack = stack2;
                stack5 = stack3;
                hashMap2 = hashMap3;
            } else {
                hashMap2 = hashMap5;
            }
            hashMap = hashMap4;
            v02 = v04;
        }
    }

    public final synchronized void V(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("history", Long.valueOf(System.currentTimeMillis()));
        this.f17515c.j(contentValues, "componentName = ?", new String[]{str});
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0114 A[Catch: all -> 0x0109, NameNotFoundException -> 0x02b7, DONT_GENERATE, TRY_ENTER, TryCatch #8 {NameNotFoundException -> 0x02b7, blocks: (B:4:0x0007, B:124:0x0114, B:12:0x0117, B:14:0x0121, B:15:0x0127, B:17:0x013b, B:18:0x013f, B:20:0x0145, B:27:0x014d, B:30:0x0154, B:32:0x0169, B:35:0x0179, B:37:0x01a3, B:38:0x01ac, B:41:0x01c8, B:45:0x0174, B:46:0x01d9, B:48:0x01fe, B:54:0x022b, B:56:0x0236, B:57:0x023b, B:59:0x0245, B:61:0x0255, B:62:0x0276, B:63:0x0259, B:64:0x0281, B:65:0x0285, B:67:0x028b, B:70:0x0299, B:73:0x029f, B:128:0x02b1, B:129:0x02b4, B:11:0x0105), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0121 A[Catch: all -> 0x0109, NameNotFoundException -> 0x02b7, TryCatch #8 {NameNotFoundException -> 0x02b7, blocks: (B:4:0x0007, B:124:0x0114, B:12:0x0117, B:14:0x0121, B:15:0x0127, B:17:0x013b, B:18:0x013f, B:20:0x0145, B:27:0x014d, B:30:0x0154, B:32:0x0169, B:35:0x0179, B:37:0x01a3, B:38:0x01ac, B:41:0x01c8, B:45:0x0174, B:46:0x01d9, B:48:0x01fe, B:54:0x022b, B:56:0x0236, B:57:0x023b, B:59:0x0245, B:61:0x0255, B:62:0x0276, B:63:0x0259, B:64:0x0281, B:65:0x0285, B:67:0x028b, B:70:0x0299, B:73:0x029f, B:128:0x02b1, B:129:0x02b4, B:11:0x0105), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x013b A[Catch: all -> 0x0109, NameNotFoundException -> 0x02b7, TryCatch #8 {NameNotFoundException -> 0x02b7, blocks: (B:4:0x0007, B:124:0x0114, B:12:0x0117, B:14:0x0121, B:15:0x0127, B:17:0x013b, B:18:0x013f, B:20:0x0145, B:27:0x014d, B:30:0x0154, B:32:0x0169, B:35:0x0179, B:37:0x01a3, B:38:0x01ac, B:41:0x01c8, B:45:0x0174, B:46:0x01d9, B:48:0x01fe, B:54:0x022b, B:56:0x0236, B:57:0x023b, B:59:0x0245, B:61:0x0255, B:62:0x0276, B:63:0x0259, B:64:0x0281, B:65:0x0285, B:67:0x028b, B:70:0x0299, B:73:0x029f, B:128:0x02b1, B:129:0x02b4, B:11:0x0105), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0236 A[Catch: all -> 0x0109, NameNotFoundException -> 0x02b7, TryCatch #8 {NameNotFoundException -> 0x02b7, blocks: (B:4:0x0007, B:124:0x0114, B:12:0x0117, B:14:0x0121, B:15:0x0127, B:17:0x013b, B:18:0x013f, B:20:0x0145, B:27:0x014d, B:30:0x0154, B:32:0x0169, B:35:0x0179, B:37:0x01a3, B:38:0x01ac, B:41:0x01c8, B:45:0x0174, B:46:0x01d9, B:48:0x01fe, B:54:0x022b, B:56:0x0236, B:57:0x023b, B:59:0x0245, B:61:0x0255, B:62:0x0276, B:63:0x0259, B:64:0x0281, B:65:0x0285, B:67:0x028b, B:70:0x0299, B:73:0x029f, B:128:0x02b1, B:129:0x02b4, B:11:0x0105), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0245 A[Catch: all -> 0x0109, NameNotFoundException -> 0x02b7, TryCatch #8 {NameNotFoundException -> 0x02b7, blocks: (B:4:0x0007, B:124:0x0114, B:12:0x0117, B:14:0x0121, B:15:0x0127, B:17:0x013b, B:18:0x013f, B:20:0x0145, B:27:0x014d, B:30:0x0154, B:32:0x0169, B:35:0x0179, B:37:0x01a3, B:38:0x01ac, B:41:0x01c8, B:45:0x0174, B:46:0x01d9, B:48:0x01fe, B:54:0x022b, B:56:0x0236, B:57:0x023b, B:59:0x0245, B:61:0x0255, B:62:0x0276, B:63:0x0259, B:64:0x0281, B:65:0x0285, B:67:0x028b, B:70:0x0299, B:73:0x029f, B:128:0x02b1, B:129:0x02b4, B:11:0x0105), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x028b A[Catch: all -> 0x0109, NameNotFoundException -> 0x02b7, TryCatch #8 {NameNotFoundException -> 0x02b7, blocks: (B:4:0x0007, B:124:0x0114, B:12:0x0117, B:14:0x0121, B:15:0x0127, B:17:0x013b, B:18:0x013f, B:20:0x0145, B:27:0x014d, B:30:0x0154, B:32:0x0169, B:35:0x0179, B:37:0x01a3, B:38:0x01ac, B:41:0x01c8, B:45:0x0174, B:46:0x01d9, B:48:0x01fe, B:54:0x022b, B:56:0x0236, B:57:0x023b, B:59:0x0245, B:61:0x0255, B:62:0x0276, B:63:0x0259, B:64:0x0281, B:65:0x0285, B:67:0x028b, B:70:0x0299, B:73:0x029f, B:128:0x02b1, B:129:0x02b4, B:11:0x0105), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void W(String str, com.luutinhit.launcher6.compat.q qVar) {
        Cursor cursor;
        boolean z5;
        List b2;
        int i6;
        ArrayList arrayList;
        String str2;
        HashSet hashSet;
        Iterator it;
        HashSet hashSet2;
        HashSet hashSet3;
        ArrayList arrayList2;
        String string;
        int i7;
        Cursor cursor2;
        int i8;
        String str3;
        int i9;
        try {
            PackageInfo packageInfo = this.f17519i.getPackageInfo(str, 8192);
            long f6 = this.f17514b.f(qVar);
            String l2 = Long.toString(f6);
            String str4 = str + "/" + str + ".";
            HashSet hashSet4 = new HashSet();
            HashSet hashSet5 = new HashSet();
            try {
                cursor = this.f17515c.i("componentName LIKE ? AND profileId = ?", new String[]{"componentName", "customIcon", "iconName", "data1"}, new String[]{str + "/%", l2});
                if (cursor != null) {
                    try {
                        int columnIndex = cursor.getColumnIndex("componentName");
                        int columnIndex2 = cursor.getColumnIndex("customIcon");
                        int columnIndex3 = cursor.getColumnIndex("iconName");
                        int columnIndex4 = cursor.getColumnIndex("data1");
                        z5 = false;
                        while (cursor.moveToNext()) {
                            try {
                                if (columnIndex >= 0) {
                                    try {
                                        string = cursor.getString(columnIndex);
                                    } catch (Throwable th) {
                                        th = th;
                                        try {
                                            th.getMessage();
                                            b2 = this.f17520j.b(str, qVar);
                                            if (b2 == null) {
                                            }
                                            HashSet hashSet6 = new HashSet(i6);
                                            arrayList = new ArrayList();
                                            ArrayList arrayList3 = new ArrayList();
                                            ArrayList arrayList4 = new ArrayList();
                                            if (b2 != null) {
                                            }
                                            ArrayList arrayList5 = arrayList4;
                                            str2 = str4;
                                            hashSet = hashSet5;
                                            if (!arrayList.isEmpty()) {
                                            }
                                            if (hashSet.contains(str2)) {
                                            }
                                            it = hashSet.iterator();
                                            while (it.hasNext()) {
                                            }
                                        } finally {
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                        }
                                    }
                                } else {
                                    string = null;
                                }
                                if (TextUtils.isEmpty(string)) {
                                    i7 = columnIndex;
                                    cursor2 = cursor;
                                } else {
                                    String str5 = string;
                                    hashSet5.add(str5);
                                    if (columnIndex2 >= 0) {
                                        i8 = cursor.getInt(columnIndex2);
                                    } else {
                                        i8 = 0;
                                    }
                                    if (columnIndex3 >= 0) {
                                        i7 = columnIndex;
                                        str3 = cursor.getString(columnIndex3);
                                    } else {
                                        i7 = columnIndex;
                                        str3 = null;
                                    }
                                    if (columnIndex4 >= 0) {
                                        cursor2 = cursor;
                                        i9 = cursor.getInt(columnIndex4);
                                    } else {
                                        cursor2 = cursor;
                                        i9 = 0;
                                    }
                                    try {
                                        if (F(i9, str3)) {
                                            if (str4.equals(str5)) {
                                                columnIndex = i7;
                                                cursor = cursor2;
                                                z5 = true;
                                            }
                                        } else if (i8 > 0 || !TextUtils.isEmpty(str3)) {
                                            hashSet4.add(str5);
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        cursor = cursor2;
                                        th.getMessage();
                                        b2 = this.f17520j.b(str, qVar);
                                        if (b2 == null) {
                                        }
                                        HashSet hashSet62 = new HashSet(i6);
                                        arrayList = new ArrayList();
                                        ArrayList arrayList32 = new ArrayList();
                                        ArrayList arrayList42 = new ArrayList();
                                        if (b2 != null) {
                                        }
                                        ArrayList arrayList52 = arrayList42;
                                        str2 = str4;
                                        hashSet = hashSet5;
                                        if (!arrayList.isEmpty()) {
                                        }
                                        if (hashSet.contains(str2)) {
                                        }
                                        it = hashSet.iterator();
                                        while (it.hasNext()) {
                                        }
                                    }
                                }
                                columnIndex = i7;
                                cursor = cursor2;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        z5 = false;
                        th.getMessage();
                        b2 = this.f17520j.b(str, qVar);
                        if (b2 == null) {
                        }
                        HashSet hashSet622 = new HashSet(i6);
                        arrayList = new ArrayList();
                        ArrayList arrayList322 = new ArrayList();
                        ArrayList arrayList422 = new ArrayList();
                        if (b2 != null) {
                        }
                        ArrayList arrayList522 = arrayList422;
                        str2 = str4;
                        hashSet = hashSet5;
                        if (!arrayList.isEmpty()) {
                        }
                        if (hashSet.contains(str2)) {
                        }
                        it = hashSet.iterator();
                        while (it.hasNext()) {
                        }
                    }
                } else {
                    z5 = false;
                }
                Cursor cursor3 = cursor;
                if (cursor3 != null) {
                    cursor3.close();
                }
            } catch (Throwable th5) {
                th = th5;
                cursor = null;
            }
            b2 = this.f17520j.b(str, qVar);
            if (b2 == null) {
                i6 = b2.size();
            } else {
                i6 = 0;
            }
            HashSet hashSet6222 = new HashSet(i6);
            arrayList = new ArrayList();
            ArrayList arrayList3222 = new ArrayList();
            ArrayList arrayList4222 = new ArrayList();
            if (b2 != null) {
                Iterator it2 = b2.iterator();
                while (it2.hasNext()) {
                    com.luutinhit.launcher6.compat.f fVar = (com.luutinhit.launcher6.compat.f) it2.next();
                    if (fVar != null && fVar.b() != null) {
                        Iterator it3 = it2;
                        ComponentName b6 = fVar.b();
                        String str6 = str4;
                        String flattenToString = b6.flattenToString();
                        hashSet6222.add(flattenToString);
                        if (hashSet4.contains(flattenToString)) {
                            CharSequence l5 = l(b6);
                            if (l5 == null) {
                                l5 = fVar.e();
                            }
                            CharSequence charSequence = l5;
                            ArrayList arrayList6 = arrayList4222;
                            ContentValues contentValues = new ContentValues();
                            long j6 = f6;
                            hashSet2 = hashSet4;
                            hashSet3 = hashSet5;
                            contentValues.put("lastUpdated", Long.valueOf(packageInfo.lastUpdateTime));
                            contentValues.put("version", Integer.valueOf(packageInfo.versionCode));
                            contentValues.put("system_state", this.f17529s);
                            if (charSequence != null) {
                                contentValues.put("label", charSequence.toString());
                            }
                            this.f17515c.j(contentValues, "componentName = ? AND profileId = ?", new String[]{flattenToString, l2});
                            T0 t02 = (T0) this.f17522l.get(new C2191m(b6, qVar));
                            if (t02 != null && charSequence != null) {
                                t02.f17360d = charSequence;
                                t02.e = this.f17514b.b(charSequence, qVar);
                            }
                            arrayList2 = arrayList6;
                            f6 = j6;
                        } else {
                            ArrayList arrayList7 = arrayList4222;
                            long j7 = f6;
                            hashSet2 = hashSet4;
                            hashSet3 = hashSet5;
                            this.f17522l.remove(new C2191m(b6, qVar));
                            this.e.remove(str);
                            ContentValues T5 = T(fVar, true, null);
                            if (T5.get("label") != null) {
                                arrayList2 = arrayList7;
                                f6 = j7;
                                L(T5, b6, packageInfo, f6);
                                arrayList.add(T5);
                                arrayList3222.add(g());
                                arrayList2.add(new String[]{flattenToString, l2});
                            } else {
                                arrayList2 = arrayList7;
                                f6 = j7;
                            }
                        }
                        arrayList4222 = arrayList2;
                        it2 = it3;
                        str4 = str6;
                        hashSet4 = hashSet2;
                        hashSet5 = hashSet3;
                    }
                }
            }
            ArrayList arrayList5222 = arrayList4222;
            str2 = str4;
            hashSet = hashSet5;
            if (!arrayList.isEmpty()) {
                this.f17515c.l(arrayList, arrayList3222, arrayList5222);
            }
            if (hashSet.contains(str2)) {
                this.f17522l.remove(x(str, qVar));
                ContentValues contentValues2 = new ContentValues();
                if (z5) {
                    M(contentValues2);
                } else {
                    contentValues2.put("lastUpdated", Long.valueOf(packageInfo.lastUpdateTime));
                    contentValues2.put("version", Integer.valueOf(packageInfo.versionCode));
                    contentValues2.put("system_state", this.f17529s);
                }
                this.f17515c.j(contentValues2, "componentName = ? AND profileId = ?", new String[]{str2, l2});
            }
            it = hashSet.iterator();
            while (it.hasNext()) {
                String str7 = (String) it.next();
                if (!str7.endsWith(".") && !hashSet6222.contains(str7)) {
                    Q(str7, qVar);
                    this.f17515c.b("componentName = ? AND profileId = ?", new String[]{str7, l2});
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public final void X() {
        com.luutinhit.launcher6.ioslauncher.j.d(this.f17518h);
        int i6 = com.luutinhit.launcher6.ioslauncher.j.f18401d;
        if (i6 == 45) {
            this.f17529s = Locale.getDefault().toString();
            return;
        }
        this.f17529s = Locale.getDefault().toString() + "_p" + i6;
    }

    public final synchronized void a(String str, com.luutinhit.launcher6.compat.q qVar, int i6) {
        long f6;
        ContentValues contentValues;
        try {
            try {
                SharedPreferences.Editor edit = this.f17521k.edit();
                edit.putInt(str, i6);
                edit.apply();
            } catch (Throwable th) {
                th.getMessage();
            }
            f6 = this.f17514b.f(qVar);
            contentValues = new ContentValues();
            contentValues.put("data2", Integer.valueOf(i6));
        } catch (Throwable th2) {
            th = th2;
            th.getMessage();
        }
        if (this.f17515c.j(contentValues, "componentName = ? AND profileId = ?", new String[]{str, Long.toString(f6)}) <= 0) {
            ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
            if (unflattenFromString != null) {
                try {
                    h(unflattenFromString, str, qVar, f6);
                } catch (Throwable th3) {
                    th = th3;
                    th.getMessage();
                }
            }
        }
    }

    public final synchronized void b(String str, com.luutinhit.launcher6.compat.q qVar, String str2) {
        Throwable th;
        long f6;
        int j6;
        ComponentName unflattenFromString;
        try {
            try {
                SharedPreferences.Editor edit = this.f17521k.edit();
                edit.putString("custom_label_" + str, str2);
                edit.apply();
            } catch (Throwable th2) {
                th2.getMessage();
            }
            f6 = this.f17514b.f(qVar);
            ContentValues contentValues = new ContentValues();
            contentValues.put("label", str2);
            j6 = this.f17515c.j(contentValues, "componentName = ? AND profileId = ?", new String[]{str, Long.toString(f6)});
            unflattenFromString = ComponentName.unflattenFromString(str);
        } catch (Throwable th3) {
            th = th3;
            th = th;
            th.getMessage();
        }
        if (unflattenFromString != null) {
            T0 t02 = (T0) this.f17522l.get(new C2191m(unflattenFromString, qVar));
            if (t02 != null) {
                try {
                    t02.f17360d = str2;
                    t02.e = this.f17514b.b(str2, qVar);
                } catch (Throwable th4) {
                    th = th4;
                    th.getMessage();
                }
            }
            if (j6 <= 0) {
                try {
                    h(unflattenFromString, str, qVar, f6);
                } catch (Throwable th5) {
                    th = th5;
                    th = th;
                    th.getMessage();
                }
            }
        }
    }

    public final void c(ContentValues contentValues, ComponentName componentName, PackageInfo packageInfo, long j6) {
        if (contentValues.get("label") != null) {
            L(contentValues, componentName, packageInfo, j6);
            this.f17515c.k(contentValues, g(), new String[]{componentName.flattenToString(), Long.toString(j6)});
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(com.luutinhit.launcher6.compat.f fVar, PackageInfo packageInfo, long j6, int i6, String str, int i7) {
        int i8;
        int i9;
        int i10;
        Drawable drawable;
        ComponentName b2 = fVar.b();
        C2191m c2191m = new C2191m(b2, fVar.f());
        int i11 = 1;
        if (i7 != -1 && (i7 != 1 || i6 != -1)) {
            i10 = i6;
            i8 = i7;
            i9 = 0;
        } else {
            i8 = -1;
            i9 = 1;
            i10 = -1;
        }
        HashMap hashMap = this.f17522l;
        T0 t02 = new T0();
        Context context = this.f17518h;
        if (i8 == -1) {
            drawable = H(fVar);
            t02.f17357a = f3.j(drawable, fVar.f(), context);
            i11 = i9;
        } else {
            Drawable drawable2 = null;
            if (i7 == 1) {
                int v5 = v(c2191m, i6, String.valueOf(fVar.e()), fVar.a());
                if (v5 > 0) {
                    drawable2 = context.getDrawable(v5);
                }
                drawable = drawable2;
                if (drawable != null) {
                    t02.f17357a = f3.j(drawable, fVar.f(), context);
                } else {
                    drawable = H(fVar);
                    t02.f17357a = f3.j(drawable, fVar.f(), context);
                    i11 = 0;
                }
            } else {
                if (i7 == 2) {
                    if (!TextUtils.isEmpty(str)) {
                        drawable2 = Drawable.createFromPath(str);
                    }
                }
                drawable = drawable2;
                if (drawable != null) {
                }
            }
            drawable = drawable2;
            if (drawable != null) {
            }
        }
        i(t02, drawable, b2);
        CharSequence l2 = l(b2);
        if (l2 == null) {
            l2 = fVar.e();
        }
        t02.f17360d = l2;
        t02.e = this.f17514b.b(l2, fVar.f());
        hashMap.put(new C2191m(fVar.b(), fVar.f()), t02);
        c(I(t02.f17357a, t02.f17360d.toString(), this.f17524n, i11, i10, str, i8, t02.f17358b, t02.f17359c), fVar.b(), packageInfo, j6);
    }

    public final T0 e(ComponentName componentName, com.luutinhit.launcher6.compat.f fVar, com.luutinhit.launcher6.compat.q qVar, boolean z5, boolean z6) {
        Bitmap bitmap;
        C2191m c2191m = new C2191m(componentName, qVar);
        HashMap hashMap = this.f17522l;
        T0 t02 = (T0) hashMap.get(c2191m);
        if (t02 != null && (!t02.f17361f || z6)) {
            return t02;
        }
        T0 t03 = new T0();
        hashMap.put(c2191m, t03);
        if (J(c2191m, t03, z6)) {
            if (fVar != null) {
                Drawable drawable = null;
                if (!z6) {
                    bitmap = t03.f17357a;
                } else {
                    bitmap = null;
                }
                Im k5 = k(c2191m);
                try {
                    int i6 = k5.f8763b;
                    Context context = this.f17518h;
                    if (i6 == -1) {
                        drawable = H(fVar);
                        t03.f17357a = f3.j(drawable, fVar.f(), context);
                    } else {
                        if (i6 == 1) {
                            k5.f8762a = v(c2191m, k5.f8762a, String.valueOf(fVar.e()), fVar.a());
                        }
                        Drawable n2 = n(k5);
                        if (n2 != null) {
                            t03.f17357a = f3.j(n2, fVar.f(), context);
                            drawable = n2;
                        } else {
                            if (bitmap == null) {
                                if (z6 && k5.f8764c > 0) {
                                    bitmap = j(c2191m);
                                } else {
                                    bitmap = null;
                                }
                            }
                            if (bitmap != null) {
                                int width = bitmap.getWidth();
                                int i7 = this.f17515c.f17382d;
                                if (width != i7) {
                                    bitmap = Bitmap.createScaledBitmap(bitmap, i7, i7, true);
                                }
                                t03.f17357a = bitmap;
                            } else {
                                drawable = H(fVar);
                                t03.f17357a = f3.j(drawable, fVar.f(), context);
                            }
                        }
                    }
                    if (drawable != null) {
                        i(t03, drawable, componentName);
                    }
                } catch (Throwable th) {
                    Objects.toString(componentName);
                    th.getMessage();
                    t03.f17357a = m(qVar);
                }
            } else {
                if (z5) {
                    T0 o5 = o(componentName.getPackageName(), qVar, false);
                    t03.f17357a = o5.f17357a;
                    t03.f17360d = o5.f17360d;
                    t03.e = o5.e;
                }
                if (t03.f17357a == null) {
                    t03.f17357a = m(qVar);
                }
            }
        }
        if (TextUtils.isEmpty(t03.f17360d) && fVar != null) {
            CharSequence e = fVar.e();
            t03.f17360d = e;
            t03.e = this.f17514b.b(e, qVar);
        }
        String l2 = l(componentName);
        if (l2 != null) {
            t03.f17360d = l2;
        }
        return t03;
    }

    public final synchronized void f(String str, com.luutinhit.launcher6.compat.q qVar, int i6, String str2, int i7) {
        Q(str, qVar);
        try {
            ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
            if (unflattenFromString != null) {
                String packageName = unflattenFromString.getPackageName();
                PackageInfo packageInfo = this.f17519i.getPackageInfo(packageName, 8192);
                long f6 = this.f17514b.f(qVar);
                for (com.luutinhit.launcher6.compat.f fVar : this.f17520j.b(packageName, qVar)) {
                    if (fVar != null && fVar.b() != null && str.equals(fVar.b().flattenToString())) {
                        d(fVar, packageInfo, f6, i6, str2, i7);
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public final void h(ComponentName componentName, String str, com.luutinhit.launcher6.compat.q qVar, long j6) {
        try {
            String packageName = componentName.getPackageName();
            PackageInfo packageInfo = this.f17519i.getPackageInfo(packageName, 8192);
            for (com.luutinhit.launcher6.compat.f fVar : this.f17520j.b(packageName, qVar)) {
                if (fVar != null && fVar.b() != null && str.equals(fVar.b().flattenToString())) {
                    c(T(fVar, false, null), fVar.b(), packageInfo, j6);
                    return;
                }
                j6 = j6;
            }
        } catch (Throwable unused) {
        }
    }

    public final void i(T0 t02, Drawable drawable, ComponentName componentName) {
        Bitmap bitmap;
        C2179a h6;
        if (AbstractC2180b.q() && (bitmap = t02.f17357a) != null && (h6 = AbstractC2180b.h(drawable, bitmap, this.f17515c.f17382d)) != null) {
            int i6 = h6.f24719a;
            t02.f17358b = i6;
            Bitmap bitmap2 = h6.f24720b;
            t02.f17359c = bitmap2;
            boolean J2 = w3.M.J(componentName);
            Bitmap bitmap3 = t02.f17357a;
            if (h6.f24721c != J2) {
                h6 = new C2179a(bitmap2, i6, J2);
            }
            AbstractC2180b.r(bitmap3, h6);
        }
    }

    public final Bitmap j(C2191m c2191m) {
        Cursor cursor;
        Bitmap bitmap = null;
        try {
            cursor = this.f17515c.i("componentName = ? AND profileId = ? AND customIcon > 0", new String[]{"icon"}, new String[]{c2191m.f24799a.flattenToString(), Long.toString(this.f17514b.f(c2191m.f24800b))});
            if (cursor != null) {
                try {
                    if (cursor.moveToNext()) {
                        try {
                            byte[] blob = cursor.getBlob(0);
                            bitmap = BitmapFactory.decodeByteArray(blob, 0, blob.length, null);
                        } catch (Throwable unused) {
                        }
                        cursor.close();
                        return bitmap;
                    }
                } catch (Throwable unused2) {
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                }
            }
            if (cursor != null) {
                cursor.close();
                return null;
            }
        } catch (Throwable unused3) {
            cursor = null;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b4, code lost:
    
        if (r13 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x00ac, code lost:
    
        if (r13 != null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x00ae, code lost:
    
        r13.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x00bc, code lost:
    
        return new com.google.android.gms.internal.ads.Im(0, 1, 0, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Im k(C2191m c2191m) {
        Cursor cursor;
        try {
            cursor = this.f17515c.i("componentName = ? AND profileId = ?", new String[]{"customIcon", "iconName", "data1"}, new String[]{c2191m.f24799a.flattenToString(), Long.toString(this.f17514b.f(c2191m.f24800b))});
            if (cursor != null) {
                try {
                    if (cursor.moveToNext()) {
                        int i6 = cursor.getInt(cursor.getColumnIndexOrThrow("customIcon"));
                        String string = cursor.getString(cursor.getColumnIndexOrThrow("iconName"));
                        int i7 = cursor.getInt(cursor.getColumnIndexOrThrow("data1"));
                        if (i7 != -1 && !"__system_default__".equals(string)) {
                            if (!TextUtils.isEmpty(string)) {
                                if (i7 != 2 && !string.startsWith("/")) {
                                    if (i7 == 1 || i7 == 0) {
                                        int y5 = y(string);
                                        if (y5 > 0) {
                                            Im im = new Im(y5, 1, Math.max(i6, 1), null);
                                            cursor.close();
                                            return im;
                                        }
                                        Im im2 = new Im(0, 1, 0, null);
                                        cursor.close();
                                        return im2;
                                    }
                                }
                                Im im3 = new Im(0, 2, Math.max(i6, 1), string);
                                cursor.close();
                                return im3;
                            }
                            if (i6 > 0) {
                                Im im4 = new Im(0, 1, i6, null);
                                cursor.close();
                                return im4;
                            }
                        }
                        Im im5 = new Im(-1, -1, 1, null);
                        cursor.close();
                        return im5;
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
            cursor = null;
        }
    }

    public final String l(ComponentName componentName) {
        try {
            return this.f17521k.getString("custom_label_" + componentName.flattenToString(), null);
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public final synchronized Bitmap m(com.luutinhit.launcher6.compat.q qVar) {
        try {
            if (!this.g.containsKey(qVar)) {
                this.g.put(qVar, f3.j(p(), qVar, this.f17518h));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Bitmap) this.g.get(qVar);
    }

    public final Drawable n(Im im) {
        int i6;
        try {
            int i7 = im.f8763b;
            if (i7 == 2) {
                String str = (String) im.f8765d;
                try {
                    if (TextUtils.isEmpty(str)) {
                        return null;
                    }
                    return Drawable.createFromPath(str);
                } catch (Throwable unused) {
                    return null;
                }
            }
            if (i7 != 1 || (i6 = im.f8762a) <= 0) {
                return null;
            }
            return this.f17518h.getDrawable(i6);
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final T0 o(String str, com.luutinhit.launcher6.compat.q qVar, boolean z5) {
        int i6;
        Drawable drawable;
        com.luutinhit.launcher6.compat.r rVar = this.f17514b;
        PackageManager packageManager = this.f17519i;
        C2191m x2 = x(str, qVar);
        ComponentName componentName = x2.f24799a;
        HashMap hashMap = this.f17522l;
        T0 t02 = (T0) hashMap.get(x2);
        if (t02 != null && (!t02.f17361f || z5)) {
            return t02;
        }
        T0 t03 = new T0();
        if (J(x2, t03, z5)) {
            try {
                if (com.luutinhit.launcher6.compat.q.b().equals(qVar)) {
                    i6 = 0;
                } else {
                    i6 = 8192;
                }
                PackageInfo packageInfo = packageManager.getPackageInfo(str, i6);
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                if (applicationInfo != null) {
                    Im k5 = k(x2);
                    int i7 = k5.f8764c;
                    int i8 = k5.f8763b;
                    Context context = this.f17518h;
                    int i9 = 1;
                    if (i8 == -1) {
                        drawable = applicationInfo.loadIcon(packageManager);
                        t03.f17357a = f3.j(drawable, qVar, context);
                    } else {
                        if (i8 == 1) {
                            k5.f8762a = v(x2, k5.f8762a, String.valueOf(applicationInfo.loadLabel(packageManager)), applicationInfo);
                        }
                        Drawable n2 = n(k5);
                        if (n2 != null) {
                            t03.f17357a = f3.j(n2, qVar, context);
                            drawable = n2;
                        } else {
                            Drawable loadIcon = applicationInfo.loadIcon(packageManager);
                            t03.f17357a = f3.j(loadIcon, qVar, context);
                            drawable = loadIcon;
                            i9 = i7;
                        }
                    }
                    i(t03, drawable, componentName);
                    CharSequence loadLabel = applicationInfo.loadLabel(packageManager);
                    t03.f17360d = loadLabel;
                    t03.e = rVar.b(loadLabel, qVar);
                    t03.f17361f = false;
                    String l2 = l(componentName);
                    if (l2 == null) {
                        l2 = t03.f17360d.toString();
                    }
                    t03.f17360d = l2;
                    c(I(t03.f17357a, l2.toString(), this.f17525o, i9, k5.f8762a, (String) k5.f8765d, k5.f8763b, t03.f17358b, t03.f17359c), x2.f24799a, packageInfo, rVar.f(qVar));
                } else {
                    throw new PackageManager.NameNotFoundException("ApplicationInfo is null");
                }
            } catch (PackageManager.NameNotFoundException unused) {
                return t03;
            }
        }
        hashMap.put(x2, t03);
        return t03;
    }

    public final Drawable p() {
        int i6;
        Resources system = Resources.getSystem();
        if (f3.f18253d) {
            i6 = android.R.drawable.sym_def_app_icon;
        } else {
            i6 = android.R.mipmap.sym_def_app_icon;
        }
        return q(i6, system);
    }

    public final Drawable q(int i6, Resources resources) {
        Drawable drawable;
        try {
            drawable = resources.getDrawableForDensity(i6, this.f17523m);
        } catch (Resources.NotFoundException unused) {
            drawable = null;
        }
        if (drawable == null) {
            return p();
        }
        return drawable;
    }

    public final Drawable r(int i6, String str) {
        Resources resources;
        try {
            resources = this.f17519i.getResourcesForApplication(str);
        } catch (PackageManager.NameNotFoundException unused) {
            resources = null;
        }
        if (resources != null && i6 != 0) {
            return q(i6, resources);
        }
        return p();
    }

    public final Drawable s(ActivityInfo activityInfo) {
        Resources resources;
        int iconResource;
        try {
            resources = this.f17519i.getResourcesForApplication(activityInfo.applicationInfo);
        } catch (PackageManager.NameNotFoundException unused) {
            resources = null;
        }
        if (resources != null && (iconResource = activityInfo.getIconResource()) != 0) {
            return q(iconResource, resources);
        }
        return p();
    }

    public final synchronized Bitmap t(Intent intent, com.luutinhit.launcher6.compat.q qVar) {
        Throwable th;
        try {
            try {
                ComponentName component = intent.getComponent();
                if (component == null) {
                    try {
                        return m(qVar);
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                return e(component, this.f17520j.g(intent, qVar), qVar, true, false).f17357a;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    public final synchronized Bitmap u(ComponentName componentName, com.luutinhit.launcher6.compat.q qVar) {
        Bitmap bitmap;
        if (componentName == null) {
            return null;
        }
        T0 t02 = (T0) this.f17522l.get(new C2191m(componentName, qVar));
        if (t02 == null || t02.f17361f || (bitmap = t02.f17357a) == null || bitmap.isRecycled()) {
            return null;
        }
        return t02.f17357a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:214:0x004b, code lost:
    
        if ((r21.flags & 1) != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0220, code lost:
    
        if (E(com.google.android.renderscript.R.drawable.new_email_icon, r0) != false) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x022f, code lost:
    
        if (E(com.google.android.renderscript.R.drawable.new_music_icon, r0) != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x023e, code lost:
    
        if (E(com.google.android.renderscript.R.drawable.new_safari_icon, r0) != false) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x024d, code lost:
    
        if (E(com.google.android.renderscript.R.drawable.new_notes_icon, r0) != false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x025c, code lost:
    
        if (E(com.google.android.renderscript.R.drawable.new_calculator_icon, r0) != false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x026b, code lost:
    
        if (E(com.google.android.renderscript.R.drawable.new_voice_memos_icon, r0) != false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0288, code lost:
    
        if (E(com.google.android.renderscript.R.drawable.new_camera_icon, r0) != false) goto L187;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0293 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0297 A[Catch: all -> 0x00a3, TryCatch #1 {all -> 0x00a3, blocks: (B:98:0x0070, B:100:0x0078, B:104:0x0082, B:106:0x008a, B:108:0x0092, B:110:0x009a, B:113:0x00a6, B:116:0x00b0, B:118:0x00b8, B:122:0x00c2, B:124:0x00ca, B:126:0x00d2, B:128:0x00d8, B:130:0x00de, B:134:0x00e9, B:136:0x00f1, B:139:0x00f9, B:141:0x0101, B:144:0x010b, B:146:0x0111, B:149:0x011b, B:152:0x0125, B:154:0x012b, B:156:0x0133, B:158:0x013b, B:160:0x0143, B:162:0x014b, B:164:0x0153, B:166:0x0159, B:168:0x0161, B:171:0x0169, B:173:0x016f, B:176:0x0177, B:178:0x017f, B:181:0x0187, B:183:0x018f, B:186:0x0197, B:188:0x019f, B:190:0x01a7, B:192:0x01af, B:194:0x01b7, B:197:0x01bf, B:199:0x01c7, B:201:0x01cf, B:203:0x01d7, B:206:0x01df, B:19:0x01f1, B:21:0x01f9, B:24:0x0203, B:26:0x020b, B:29:0x0214, B:31:0x021c, B:34:0x028b, B:37:0x0297, B:39:0x029f, B:41:0x02a7, B:43:0x02af, B:47:0x02b8, B:49:0x02c0, B:62:0x0223, B:64:0x022b, B:67:0x0232, B:69:0x023a, B:72:0x0241, B:74:0x0249, B:77:0x0250, B:79:0x0258, B:82:0x025f, B:84:0x0267, B:87:0x026e, B:89:0x0274, B:91:0x027a, B:94:0x0284), top: B:97:0x0070 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int v(C2191m c2191m, int i6, String str, ApplicationInfo applicationInfo) {
        int i7;
        boolean z5;
        Objects.toString(c2191m);
        if (i6 == -1) {
            return -1;
        }
        if (i6 == 0) {
            try {
                ComponentName componentName = c2191m.f24799a;
                String flattenToString = componentName.flattenToString();
                String packageName = componentName.getPackageName();
                if (packageName.equals(this.f17518h.getPackageName()) || packageName.contains("launcherios") || packageName.contains("luutinhit")) {
                    return 0;
                }
                String lowerCase = flattenToString.toLowerCase(Locale.ROOT);
                if (applicationInfo != null) {
                    try {
                        z5 = true;
                    } catch (Throwable unused) {
                    }
                }
                z5 = false;
                i7 = 0;
                if (z5) {
                    try {
                        if (!lowerCase.contains("dialer") && !lowerCase.contains("dialtacts")) {
                            if (lowerCase.contains("gmail") || (!lowerCase.contains("mms") && !lowerCase.contains("messaging") && !lowerCase.contains("conversations"))) {
                                if (!lowerCase.contains("contacts") && !lowerCase.contains("socialphonebook")) {
                                    if (!lowerCase.contains("google") && lowerCase.contains("settings") && !lowerCase.contains("intelligence") && !lowerCase.contains("provider")) {
                                        if (E(R.drawable.new_settings_icon, packageName)) {
                                            return R.drawable.new_settings_icon;
                                        }
                                    } else if (lowerCase.contains("email")) {
                                        if (E(R.drawable.new_email_icon, packageName)) {
                                            return R.drawable.new_email_icon;
                                        }
                                    } else {
                                        if (!lowerCase.contains("gallery") && !lowerCase.contains("album")) {
                                            if (lowerCase.contains("vending")) {
                                                if (E(R.drawable.new_store_icon, packageName)) {
                                                    return R.drawable.new_store_icon;
                                                }
                                            } else if (lowerCase.contains("browser") && !lowerCase.contains("vending") && !lowerCase.contains("com.sonyericsson.video") && !lowerCase.contains("com.mobisystems.files") && !lowerCase.contains("com.dropbox.android") && !lowerCase.contains("com.miui.player") && !lowerCase.contains("com.lge.music") && !str.contains("music") && !str.contains("file")) {
                                                if (E(R.drawable.new_safari_icon, packageName)) {
                                                    return R.drawable.new_safari_icon;
                                                }
                                            } else if (lowerCase.contains("music")) {
                                                if (E(R.drawable.new_music_icon, packageName)) {
                                                    return R.drawable.new_music_icon;
                                                }
                                            } else if (lowerCase.contains("calculator")) {
                                                if (E(R.drawable.new_calculator_icon, packageName)) {
                                                    return R.drawable.new_calculator_icon;
                                                }
                                            } else if (lowerCase.contains("camera")) {
                                                if (E(R.drawable.new_camera_icon, packageName)) {
                                                    return R.drawable.new_camera_icon;
                                                }
                                            } else if (!lowerCase.contains("voice") && ((lowerCase.contains("memo") || lowerCase.contains("note")) && !lowerCase.contains("com.sony.playmemories.mobile"))) {
                                                if (E(R.drawable.new_notes_icon, packageName)) {
                                                    return R.drawable.new_notes_icon;
                                                }
                                            } else if ((lowerCase.contains("voicenote") || lowerCase.contains("record")) && !lowerCase.contains("screenrecorder") && E(R.drawable.new_voice_memos_icon, packageName)) {
                                                return R.drawable.new_voice_memos_icon;
                                            }
                                        }
                                        if (E(R.drawable.new_photos_icon, packageName)) {
                                            return R.drawable.new_photos_icon;
                                        }
                                    }
                                }
                                return R.drawable.new_contact_icon;
                            }
                            if (E(R.drawable.new_message_icon, packageName)) {
                                return R.drawable.new_message_icon;
                            }
                        }
                        return R.drawable.new_call_icon;
                    } catch (Throwable th) {
                        th = th;
                        th.getMessage();
                        return i7;
                    }
                }
                if (!lowerCase.contains("com.sec.android.app.camera") && !lowerCase.contains("com.samsung.android.camera")) {
                    if (!lowerCase.contains("com.android.settings") && !lowerCase.contains("com.samsung.android.settings")) {
                        if (!lowerCase.contains("com.samsung.android.email")) {
                            if (!lowerCase.contains("com.sec.android.app.music")) {
                                if (!lowerCase.contains("com.sec.android.app.sbrowser")) {
                                    if (!lowerCase.contains("com.samsung.android.app.notes")) {
                                        if (!lowerCase.contains("com.sec.android.app.popupcalculator")) {
                                            if (lowerCase.contains("com.sec.android.app.voicenote")) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (!lowerCase.contains("com.google.android.apps.tachyon")) {
                            return R.drawable.new_face_time_icon;
                        }
                        if (!lowerCase.contains("com.google.android.apps.nbu.files") && !lowerCase.contains("com.sec.android.app.myfiles") && !lowerCase.contains("com.mi.android.globalfileexplorer") && !lowerCase.contains("com.asus.filemanager")) {
                            if (!lowerCase.contains("com.google.android.apps.magazines")) {
                                if (!lowerCase.contains("com.microsoft.amp.apps.bingnews")) {
                                    return 0;
                                }
                                return R.drawable.new_news_icon;
                            }
                            return R.drawable.new_news_icon;
                        }
                        return R.drawable.new_file_icon;
                    }
                    if (!lowerCase.contains("intelligence") && !lowerCase.contains("provider") && E(R.drawable.new_settings_icon, packageName)) {
                        return R.drawable.new_settings_icon;
                    }
                    if (!lowerCase.contains("com.google.android.apps.tachyon")) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                i7 = 0;
            }
        } else {
            if (i6 > 0) {
                return i6;
            }
            return 0;
        }
    }

    public final synchronized Bitmap w(com.luutinhit.launcher6.compat.f fVar) {
        try {
            try {
                if (fVar.b() == null) {
                    return null;
                }
                com.luutinhit.launcher6.compat.q f6 = fVar.f();
                Bitmap bitmap = e(fVar.b(), fVar, f6, false, false).f17357a;
                if (bitmap == null) {
                    bitmap = m(f6);
                }
                return bitmap;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final int y(String str) {
        int i6 = 0;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        synchronized (this.f17517f) {
            try {
                Integer num = (Integer) this.f17517f.get(str);
                if (num != null) {
                    return num.intValue();
                }
                try {
                    int identifier = this.f17518h.getResources().getIdentifier(str, "drawable", this.f17518h.getPackageName());
                    if (identifier == 0) {
                        identifier = this.f17518h.getResources().getIdentifier(str, "mipmap", this.f17518h.getPackageName());
                    }
                    i6 = identifier;
                } catch (Throwable unused) {
                }
                synchronized (this.f17517f) {
                    this.f17517f.put(str, Integer.valueOf(i6));
                }
                return i6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void z(C1558c c1558c, com.luutinhit.launcher6.compat.f fVar) {
        Throwable th;
        com.luutinhit.launcher6.compat.q f6;
        try {
            if (fVar == null) {
                try {
                    f6 = c1558c.f18356A;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } else {
                try {
                    f6 = fVar.f();
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            }
            com.luutinhit.launcher6.compat.q qVar = f6;
            T0 e = e(c1558c.f17842E, fVar, qVar, false, false);
            c1558c.f18371y = f3.J(e.f17360d);
            Bitmap bitmap = e.f17357a;
            if (bitmap == null) {
                bitmap = m(qVar);
            }
            c1558c.f17840C = bitmap;
            c1558c.f18372z = e.e;
            c1558c.f17841D = e.f17361f;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
