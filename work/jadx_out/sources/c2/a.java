package c2;

import B1.C0035p;
import D.c;
import D.v;
import E3.h;
import G.n;
import I0.e;
import I4.d;
import P3.k;
import P3.l;
import a0.g;
import android.app.Activity;
import android.app.KeyguardManager;
import android.app.WallpaperManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.p;
import com.google.android.gms.ads.internal.util.E;
import com.google.android.gms.ads.internal.util.J;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.gms.internal.ads.C1454xt;
import com.google.android.gms.internal.ads.C1539zq;
import com.google.android.gms.internal.ads.Cl;
import com.google.android.gms.internal.ads.Jt;
import com.google.android.gms.internal.ads.Kt;
import com.google.android.gms.internal.ads.SharedPreferencesOnSharedPreferenceChangeListenerC1249t7;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.Toolkit;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.U0;
import com.luutinhit.launcher6.X0;
import com.luutinhit.launcher6.compat.f;
import com.luutinhit.launcher6.compat.j;
import com.luutinhit.launcher6.compat.q;
import com.luutinhit.launcher6.compat.r;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.activity.BaseActivity;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import k0.AbstractC1854a;
import l3.C1893f;
import m.C1895A;
import m.C1935q0;
import org.json.JSONException;
import org.json.JSONObject;
import w3.AbstractC2180b;
import w3.C2179a;
import w3.G;
import w3.M;
import y4.InterfaceC2260f;
import y4.InterfaceC2261g;
import y4.i;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static Context f6717a;

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f6718b;

    /* renamed from: c, reason: collision with root package name */
    public static Method f6719c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f6720d;
    public static Field e;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f6721f;
    public static Field g;

    /* renamed from: h, reason: collision with root package name */
    public static boolean f6722h;

    /* renamed from: i, reason: collision with root package name */
    public static Class f6723i;

    /* renamed from: j, reason: collision with root package name */
    public static boolean f6724j;

    /* renamed from: k, reason: collision with root package name */
    public static Field f6725k;

    /* renamed from: l, reason: collision with root package name */
    public static boolean f6726l;

    /* renamed from: m, reason: collision with root package name */
    public static Field f6727m;

    /* renamed from: n, reason: collision with root package name */
    public static boolean f6728n;

    public static boolean D(int i6, Rect rect, Rect rect2) {
        if (i6 != 17) {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 == 130) {
                        int i7 = rect.top;
                        int i8 = rect2.top;
                        if ((i7 < i8 || rect.bottom <= i8) && rect.bottom < rect2.bottom) {
                            return true;
                        }
                        return false;
                    }
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                int i9 = rect.left;
                int i10 = rect2.left;
                if ((i9 < i10 || rect.right <= i10) && rect.right < rect2.right) {
                    return true;
                }
                return false;
            }
            int i11 = rect.bottom;
            int i12 = rect2.bottom;
            if ((i11 > i12 || rect.top >= i12) && rect.top > rect2.top) {
                return true;
            }
            return false;
        }
        int i13 = rect.right;
        int i14 = rect2.right;
        if ((i13 > i14 || rect.left >= i14) && rect.left > rect2.left) {
            return true;
        }
        return false;
    }

    public static boolean E(String str, Set set) {
        if (set != null && !set.isEmpty()) {
            if (!set.contains(str)) {
                ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                if (unflattenFromString != null) {
                    if (set.contains(unflattenFromString.getPackageName()) || set.contains(unflattenFromString.flattenToShortString())) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static synchronized boolean F(Context context) {
        Boolean bool;
        synchronized (a.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = f6717a;
            if (context2 != null && (bool = f6718b) != null && context2 == applicationContext) {
                return bool.booleanValue();
            }
            f6718b = null;
            if (a2.b.e()) {
                f6718b = Boolean.valueOf(p.v(applicationContext.getPackageManager()));
            } else {
                try {
                    context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                    f6718b = Boolean.TRUE;
                } catch (ClassNotFoundException unused) {
                    f6718b = Boolean.FALSE;
                }
            }
            f6717a = applicationContext;
            return f6718b.booleanValue();
        }
    }

    public static ArrayList G(Context context, int i6) {
        ArrayList H5 = H(context, i6);
        if (H5 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(H5.size());
        for (int i7 = 0; i7 < H5.size(); i7++) {
            J3.a aVar = (J3.a) H5.get(i7);
            arrayList.add(new h(i7, aVar.f1795c, aVar.f1796d, aVar.f1794b));
        }
        return arrayList;
    }

    public static ArrayList H(Context context, int i6) {
        X0 x02;
        if (context == null) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            q b2 = q.b();
            long f6 = r.e(applicationContext).f(b2);
            List b6 = j.c(applicationContext).b(null, b2);
            SharedPreferences u4 = f3.u(applicationContext);
            T1 t12 = T1.f17364j;
            if (t12 != null) {
                x02 = t12.f17366b;
            } else {
                x02 = null;
            }
            if (x02 != null && b6 != null && !b6.isEmpty()) {
                return N(b6, b2, f6, u4, x02);
            }
            return M(applicationContext, b6, b2, f6, u4, i6);
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public static Bitmap I(Context context, int i6) {
        Drawable drawable;
        Bitmap bitmap;
        Bitmap j6;
        int max = Math.max(64, i6);
        try {
            File o5 = C1893f.o(context);
            if (o5 != null && o5.exists() && o5.length() > 0 && (j6 = j(o5, max)) != null) {
                if (!j6.isRecycled()) {
                    return j6;
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
        try {
            WallpaperManager wallpaperManager = WallpaperManager.getInstance(context);
            if (wallpaperManager != null) {
                drawable = wallpaperManager.getDrawable();
            } else {
                drawable = null;
            }
            if ((drawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null && !bitmap.isRecycled()) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                return k(bitmap, max, false);
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
        return L(context, "sunset_liquid", Math.round(max * 0.45f), max, Bitmap.Config.ARGB_8888);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0076, code lost:
    
        if (r13 != null) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap J(Context context, Uri uri, int i6) {
        Throwable th;
        Bitmap bitmap;
        if (uri != null) {
            ContentResolver contentResolver = context.getContentResolver();
            int max = Math.max(64, i6);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                InputStream openInputStream = contentResolver.openInputStream(uri);
                if (openInputStream == null) {
                    if (openInputStream != null) {
                        openInputStream.close();
                        return null;
                    }
                } else {
                    try {
                        BitmapFactory.decodeStream(openInputStream, null, options);
                        openInputStream.close();
                        if (options.outWidth > 0 && options.outHeight > 0) {
                            BitmapFactory.Options options2 = new BitmapFactory.Options();
                            options2.inSampleSize = d(options.outWidth, options.outHeight, max);
                            options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                            InputStream openInputStream2 = contentResolver.openInputStream(uri);
                            if (openInputStream2 == null) {
                                if (openInputStream2 != null) {
                                    openInputStream2.close();
                                    return null;
                                }
                            } else {
                                try {
                                    bitmap = BitmapFactory.decodeStream(openInputStream2, null, options2);
                                    try {
                                        openInputStream2.close();
                                        if (bitmap != null && !bitmap.isRecycled()) {
                                            int i7 = 0;
                                            if (Build.VERSION.SDK_INT >= 24) {
                                                try {
                                                    openInputStream2 = contentResolver.openInputStream(uri);
                                                    if (openInputStream2 != null) {
                                                        try {
                                                            int c6 = new g(openInputStream2).c();
                                                            if (c6 == 6) {
                                                                openInputStream2.close();
                                                                i7 = 90;
                                                            } else if (c6 == 3) {
                                                                openInputStream2.close();
                                                                i7 = 180;
                                                            } else if (c6 == 8) {
                                                                openInputStream2.close();
                                                                i7 = 270;
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    openInputStream2.close();
                                                } catch (Throwable unused) {
                                                }
                                            }
                                            Bitmap.Config config = Bitmap.Config.ARGB_8888;
                                            Bitmap k5 = k(bitmap, max, true);
                                            if (i7 != 0 && !k5.isRecycled()) {
                                                Matrix matrix = new Matrix();
                                                matrix.postRotate(i7);
                                                Bitmap createBitmap = Bitmap.createBitmap(k5, 0, 0, k5.getWidth(), k5.getHeight(), matrix, true);
                                                if (createBitmap != k5) {
                                                    k5.recycle();
                                                }
                                                return createBitmap;
                                            }
                                            return k5;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        th.getMessage();
                                        if (bitmap != null) {
                                            bitmap.recycle();
                                        }
                                        return null;
                                    }
                                } finally {
                                    try {
                                        openInputStream2.close();
                                        throw th;
                                    } catch (Throwable th3) {
                                        th.addSuppressed(th3);
                                    }
                                }
                            }
                        }
                    } finally {
                        try {
                            openInputStream.close();
                            throw th;
                        } catch (Throwable th4) {
                            th.addSuppressed(th4);
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                bitmap = null;
                th.getMessage();
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                return null;
            }
        }
        return null;
    }

    public static Bitmap K(Context context, String str) {
        int i6;
        l c6 = P3.g.c(str);
        if (c6 != null && !c6.c()) {
            ConcurrentHashMap concurrentHashMap = k.f2532a;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            Bitmap h6 = k.h(context, c6, 0, config);
            if (h6 != null && !h6.isRecycled()) {
                return h6;
            }
            return L(context, str, 1080, 1920, config);
        }
        l c7 = P3.g.c(str);
        if (c7 == null || (i6 = c7.f2540f) == 0) {
            l c8 = P3.g.c("sunset_liquid");
            if (c8 == null) {
                c8 = (l) P3.g.f2520a.get(0);
            }
            i6 = c8.f2540f;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = false;
            options.inPreferredConfig = Bitmap.Config.ARGB_8888;
            return BitmapFactory.decodeResource(context.getResources(), i6, options);
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public static Bitmap L(Context context, String str, int i6, int i7, Bitmap.Config config) {
        int i8;
        Bitmap i9;
        int i10;
        int i11;
        int max = Math.max(16, i6);
        int max2 = Math.max(16, i7);
        l c6 = P3.g.c(str);
        if (c6 != null) {
            if (c6.c()) {
                i9 = i(context, c6.f2540f, Math.max(max, max2), config);
            } else {
                i9 = k.h(context, c6, Math.max(max, max2), config);
            }
        } else {
            l c7 = P3.g.c(str);
            if (c7 == null || (i8 = c7.f2540f) == 0) {
                l c8 = P3.g.c("sunset_liquid");
                if (c8 == null) {
                    c8 = (l) P3.g.f2520a.get(0);
                }
                i8 = c8.f2540f;
            }
            i9 = i(context, i8, Math.max(max, max2), config);
        }
        if (i9 != null && !i9.isRecycled()) {
            Bitmap h6 = h(i9, max, max2, config);
            if (h6 != i9 && !i9.isRecycled()) {
                i9.recycle();
            }
            return h6;
        }
        Bitmap createBitmap = Bitmap.createBitmap(max, max2, config);
        Canvas canvas = new Canvas(createBitmap);
        if (c6 != null) {
            i10 = c6.f2557x;
        } else {
            i10 = -14142126;
        }
        if (c6 != null) {
            i11 = c6.f2558y;
        } else {
            i11 = -15460316;
        }
        Paint paint = new Paint(5);
        float f6 = max;
        float f7 = max2;
        paint.setShader(new LinearGradient(0.0f, 0.0f, f6 * 0.4f, f7, new int[]{i10, i11}, (float[]) null, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, 0.0f, f6, f7, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x024e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01ac A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014e A[Catch: all -> 0x00d5, TryCatch #9 {all -> 0x00d5, blocks: (B:33:0x0099, B:34:0x00ad, B:36:0x00b3, B:39:0x00b9, B:42:0x00c1, B:45:0x00c8, B:47:0x00ce, B:50:0x00d9, B:52:0x00df, B:55:0x00ff, B:57:0x0105, B:59:0x010d, B:61:0x0113, B:67:0x0123, B:69:0x0129, B:72:0x012d, B:79:0x014e, B:82:0x0154, B:85:0x0160, B:86:0x0165, B:87:0x0139, B:89:0x013f, B:91:0x0147), top: B:32:0x0099, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0154 A[Catch: all -> 0x00d5, TryCatch #9 {all -> 0x00d5, blocks: (B:33:0x0099, B:34:0x00ad, B:36:0x00b3, B:39:0x00b9, B:42:0x00c1, B:45:0x00c8, B:47:0x00ce, B:50:0x00d9, B:52:0x00df, B:55:0x00ff, B:57:0x0105, B:59:0x010d, B:61:0x0113, B:67:0x0123, B:69:0x0129, B:72:0x012d, B:79:0x014e, B:82:0x0154, B:85:0x0160, B:86:0x0165, B:87:0x0139, B:89:0x013f, B:91:0x0147), top: B:32:0x0099, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList M(Context context, List list, q qVar, long j6, SharedPreferences sharedPreferences, int i6) {
        Bitmap bitmap;
        String string;
        int i7;
        Bitmap bitmap2;
        Bitmap bitmap3;
        int i8;
        byte[] blob;
        Bitmap decodeByteArray;
        Bitmap createScaledBitmap;
        f fVar;
        HashMap hashMap = new HashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                f fVar2 = (f) it.next();
                if (fVar2 != null && fVar2.b() != null) {
                    hashMap.put(fVar2.b().flattenToString(), fVar2);
                }
            }
        }
        ArrayList arrayList = new ArrayList(Math.max(hashMap.size(), 16));
        HashSet hashSet = new HashSet(Math.max(hashMap.size(), 16));
        File databasePath = context.getDatabasePath("app_icons.db");
        if (databasePath != null && databasePath.exists() && !TextUtils.isEmpty(databasePath.getPath())) {
            try {
                SQLiteDatabase openDatabase = SQLiteDatabase.openDatabase(databasePath.getPath(), null, 1);
                try {
                    Cursor query = openDatabase.query("icons", new String[]{"_id", "icon", "label", "componentName", "data2"}, "profileId = ? AND componentName IS NOT NULL AND componentName NOT LIKE ?", new String[]{Long.toString(j6), "%."}, null, null, "(customIcon > 0) DESC, (iconName IS NOT NULL AND iconName != '') DESC, data2 DESC, history DESC, _id DESC");
                    if (query != null) {
                        try {
                            int columnIndexOrThrow = query.getColumnIndexOrThrow("_id");
                            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("icon");
                            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("label");
                            int columnIndexOrThrow4 = query.getColumnIndexOrThrow("componentName");
                            int columnIndexOrThrow5 = query.getColumnIndexOrThrow("data2");
                            while (query.moveToNext()) {
                                String string2 = query.getString(columnIndexOrThrow4);
                                if (string2 != null && !string2.endsWith(".") && !hashSet.contains(string2) && (hashMap.isEmpty() || hashMap.containsKey(string2))) {
                                    String string3 = query.getString(columnIndexOrThrow3);
                                    if (sharedPreferences != null) {
                                        i8 = columnIndexOrThrow4;
                                        String string4 = sharedPreferences.getString("custom_label_" + string2, null);
                                        if (!TextUtils.isEmpty(string4)) {
                                            string3 = string4;
                                        }
                                    } else {
                                        i8 = columnIndexOrThrow4;
                                    }
                                    if (TextUtils.isEmpty(string3) && (fVar = (f) hashMap.get(string2)) != null && fVar.e() != null) {
                                        string3 = fVar.e().toString();
                                    }
                                    String str = string3;
                                    if (str != null && (blob = query.getBlob(columnIndexOrThrow2)) != null && blob.length != 0 && (decodeByteArray = BitmapFactory.decodeByteArray(blob, 0, blob.length)) != null) {
                                        if (i6 > 0 && (decodeByteArray.getWidth() != i6 || decodeByteArray.getHeight() != i6)) {
                                            createScaledBitmap = Bitmap.createScaledBitmap(decodeByteArray, i6, i6, true);
                                            if (createScaledBitmap != decodeByteArray) {
                                                decodeByteArray.recycle();
                                            }
                                            if (createScaledBitmap == null) {
                                                int i9 = query.getInt(columnIndexOrThrow);
                                                int i10 = query.getInt(columnIndexOrThrow5);
                                                if (i10 == 0 && sharedPreferences != null) {
                                                    i10 = sharedPreferences.getInt(string2, 0);
                                                }
                                                hashSet.add(string2);
                                                arrayList.add(new J3.a(i9, createScaledBitmap, str, string2, i10));
                                            }
                                        }
                                        createScaledBitmap = decodeByteArray;
                                        if (createScaledBitmap != decodeByteArray) {
                                        }
                                        if (createScaledBitmap == null) {
                                        }
                                    }
                                    columnIndexOrThrow4 = i8;
                                }
                            }
                        } finally {
                        }
                    }
                    if (query != null) {
                        query.close();
                    }
                    openDatabase.close();
                } finally {
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        if (!hashMap.isEmpty()) {
            for (Map.Entry entry : hashMap.entrySet()) {
                String str2 = (String) entry.getKey();
                if (!hashSet.contains(str2)) {
                    f fVar3 = (f) entry.getValue();
                    if (sharedPreferences != null) {
                        try {
                            bitmap = null;
                            try {
                                string = sharedPreferences.getString("custom_label_" + str2, null);
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                        }
                    } else {
                        bitmap = null;
                        string = null;
                    }
                    try {
                        if (TextUtils.isEmpty(string)) {
                            CharSequence e4 = fVar3.e();
                            if (e4 != null) {
                                string = e4.toString();
                            } else {
                                string = fVar3.b().getPackageName();
                            }
                        }
                        String str3 = string;
                        if (sharedPreferences != null) {
                            try {
                                i7 = sharedPreferences.getInt(str2, 0);
                            } catch (Throwable unused3) {
                            }
                        } else {
                            i7 = 0;
                        }
                        try {
                            Drawable d6 = fVar3.d(320);
                            if (d6 != null) {
                                try {
                                    bitmap2 = f3.j(d6, qVar, context);
                                } catch (Throwable unused4) {
                                }
                            } else {
                                bitmap2 = bitmap;
                            }
                            if (bitmap2 != null) {
                                if (i6 > 0) {
                                    try {
                                        if (bitmap2.getWidth() != i6 || bitmap2.getHeight() != i6) {
                                            try {
                                                bitmap2 = Bitmap.createScaledBitmap(bitmap2, i6, i6, true);
                                                bitmap3 = bitmap2;
                                                if (bitmap3 == null) {
                                                    hashSet.add(str2);
                                                    arrayList.add(new J3.a(0, bitmap3, str3, str2, i7));
                                                }
                                            } catch (Throwable unused5) {
                                            }
                                        }
                                    } catch (Throwable unused6) {
                                    }
                                }
                                bitmap3 = bitmap2;
                                if (bitmap3 == null) {
                                }
                            }
                        } catch (Throwable unused7) {
                        }
                    } catch (Throwable unused8) {
                    }
                }
            }
        }
        Collections.sort(arrayList, new D3.f(7));
        return arrayList;
    }

    public static ArrayList N(List list, q qVar, long j6, SharedPreferences sharedPreferences, X0 x02) {
        int i6;
        String str;
        int i7;
        String packageName;
        HashMap N5 = x02.N(j6);
        ArrayList arrayList = new ArrayList(list.size());
        HashSet hashSet = new HashSet(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            if (fVar != null && fVar.b() != null) {
                ComponentName b2 = fVar.b();
                String flattenToString = b2.flattenToString();
                if (!flattenToString.endsWith(".") && hashSet.add(flattenToString)) {
                    U0 u02 = (U0) N5.get(flattenToString);
                    if (u02 != null) {
                        i6 = u02.f17373a;
                    } else {
                        i6 = 0;
                    }
                    if (u02 != null) {
                        str = u02.f17374b;
                    } else {
                        str = null;
                    }
                    if (sharedPreferences != null) {
                        String string = sharedPreferences.getString("custom_label_".concat(flattenToString), null);
                        if (!TextUtils.isEmpty(string)) {
                            str = string;
                        }
                    }
                    if (TextUtils.isEmpty(str)) {
                        CharSequence e4 = fVar.e();
                        if (e4 != null) {
                            packageName = e4.toString();
                        } else {
                            packageName = b2.getPackageName();
                        }
                        str = packageName;
                    }
                    String str2 = str;
                    if (u02 != null) {
                        i7 = u02.f17375c;
                    } else {
                        i7 = 0;
                    }
                    if (i7 == 0 && sharedPreferences != null) {
                        i7 = sharedPreferences.getInt(flattenToString, 0);
                    }
                    int i8 = i7;
                    Bitmap u4 = x02.u(b2, qVar);
                    if (u4 == null) {
                        u4 = x02.w(fVar);
                    }
                    if (u4 != null) {
                        arrayList.add(new J3.a(i6, u4, str2, flattenToString, i8));
                    }
                }
            }
        }
        Collections.sort(arrayList, new D3.f(7));
        return arrayList;
    }

    public static int O(int i6, Rect rect, Rect rect2) {
        int i7;
        int i8;
        if (i6 != 17) {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 == 130) {
                        i7 = rect2.top;
                        i8 = rect.bottom;
                    } else {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                } else {
                    i7 = rect2.left;
                    i8 = rect.right;
                }
            } else {
                i7 = rect.top;
                i8 = rect2.bottom;
            }
        } else {
            i7 = rect.left;
            i8 = rect2.right;
        }
        return Math.max(0, i7 - i8);
    }

    public static Typeface P(Configuration configuration, Typeface typeface) {
        int weight;
        Typeface create;
        if (Build.VERSION.SDK_INT >= 31 && M0.b.b(configuration) != Integer.MAX_VALUE && M0.b.b(configuration) != 0) {
            weight = typeface.getWeight();
            int b2 = M0.b.b(configuration) + weight;
            if (b2 < 1) {
                b2 = 1;
            } else if (b2 > 1000) {
                b2 = 1000;
            }
            create = Typeface.create(typeface, b2, typeface.isItalic());
            return create;
        }
        return null;
    }

    public static int Q(int i6, Rect rect, Rect rect2) {
        if (i6 != 17) {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }

    public static y4.h R(InterfaceC2260f interfaceC2260f, InterfaceC2261g interfaceC2261g) {
        d.e(interfaceC2261g, "key");
        if (d.a(interfaceC2260f.getKey(), interfaceC2261g)) {
            return i.f25139k;
        }
        return interfaceC2260f;
    }

    public static void S(BaseActivity baseActivity) {
        Intent t5 = t(baseActivity);
        if (t5 != null) {
            baseActivity.navigateUpTo(t5);
            return;
        }
        throw new IllegalArgumentException("Activity " + baseActivity.getClass().getSimpleName() + " does not have a parent activity name specified. (Did you forget to add the android.support.PARENT_ACTIVITY <meta-data>  element in your manifest?)");
    }

    public static boolean T(String str) {
        if (!str.equals("GET") && !str.equals("HEAD")) {
            return true;
        }
        return false;
    }

    public static y4.h U(InterfaceC2260f interfaceC2260f, y4.h hVar) {
        d.e(hVar, "context");
        return android.support.v4.media.session.i.A(interfaceC2260f, hVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        if (r9.bottom <= r11.top) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        if (r8 == 17) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r8 != 66) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        r10 = O(r8, r9, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r8 == 17) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r8 == 33) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
    
        if (r8 == 66) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r8 != 130) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        r8 = r11.bottom;
        r9 = r9.bottom;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        if (r10 >= java.lang.Math.max(1, r8 - r9)) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        throw new java.lang.IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005f, code lost:
    
        r8 = r11.right;
        r9 = r9.right;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0064, code lost:
    
        r8 = r9.top;
        r9 = r11.top;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0069, code lost:
    
        r8 = r9.left;
        r9 = r11.left;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0032, code lost:
    
        if (r9.right <= r11.left) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0039, code lost:
    
        if (r9.top >= r11.bottom) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0040, code lost:
    
        if (r9.left >= r11.right) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(int i6, Rect rect, Rect rect2, Rect rect3) {
        boolean b2 = b(i6, rect, rect2);
        if (!b(i6, rect, rect3) && b2) {
            if (i6 != 17) {
                if (i6 != 33) {
                    if (i6 != 66) {
                        if (i6 != 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static void a0(C1895A c1895a, boolean z5) {
        if (Build.VERSION.SDK_INT >= 23) {
            c.r(c1895a, z5);
            return;
        }
        if (!f6721f) {
            try {
                Field declaredField = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f6721f = true;
        }
        Field field = e;
        if (field != null) {
            try {
                field.set(c1895a, Boolean.valueOf(z5));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public static boolean b(int i6, Rect rect, Rect rect2) {
        if (i6 != 17) {
            if (i6 != 33) {
                if (i6 != 66) {
                    if (i6 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            if (rect2.right >= rect.left && rect2.left <= rect.right) {
                return true;
            }
            return false;
        }
        if (rect2.bottom >= rect.top && rect2.top <= rect.bottom) {
            return true;
        }
        return false;
    }

    public static Bitmap c(Bitmap bitmap, int i6) {
        boolean z5;
        Bitmap bitmap2;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap k5 = k(bitmap, 360, false);
        if (k5 != bitmap) {
            z5 = true;
        } else {
            z5 = false;
        }
        int max = Math.max(0, Math.min(25, i6));
        if (max == 0) {
            if (z5) {
                return k5;
            }
            return k5.copy(config, false);
        }
        if (k5.getConfig() != config) {
            Bitmap copy = k5.copy(config, true);
            if (z5 && !k5.isRecycled()) {
                k5.recycle();
            }
            k5 = copy;
            z5 = true;
        }
        try {
            bitmap2 = Toolkit.INSTANCE.blur(k5, max);
        } catch (Throwable unused) {
            try {
                Bitmap copy2 = k5.copy(Bitmap.Config.ARGB_8888, true);
                if (copy2 != null) {
                    bitmap2 = com.bumptech.glide.d.O(copy2, copy2.getWidth(), copy2.getHeight(), max);
                }
            } catch (Throwable th) {
                th.getMessage();
            }
            bitmap2 = null;
        }
        if (bitmap2 != null && bitmap2 != k5 && z5 && !k5.isRecycled()) {
            k5.recycle();
        }
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            return bitmap2;
        }
        return k5;
    }

    public static void c0(PopupWindow popupWindow, int i6) {
        if (Build.VERSION.SDK_INT >= 23) {
            c.s(popupWindow, i6);
            return;
        }
        if (!f6720d) {
            try {
                Method declaredMethod = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
                f6719c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception unused) {
            }
            f6720d = true;
        }
        Method method = f6719c;
        if (method != null) {
            try {
                method.invoke(popupWindow, Integer.valueOf(i6));
            } catch (Exception unused2) {
            }
        }
    }

    public static int d(int i6, int i7, int i8) {
        int i9 = 1;
        while (Math.max(i6, i7) / i9 > i8 * 2) {
            i9 *= 2;
        }
        return Math.max(1, i9);
    }

    public static WindowManager.LayoutParams e0() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 0, 0, -2);
        layoutParams.flags = ((Integer) B1.r.f441d.f444c.a(AbstractC1293u7.h7)).intValue();
        layoutParams.type = 2;
        layoutParams.gravity = 8388659;
        return layoutParams;
    }

    public static JSONObject f0(String str, Context context, Point point, Point point2) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        try {
            jSONObject = new JSONObject();
        } catch (Exception unused) {
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            try {
                int i6 = point2.x;
                C0035p c0035p = C0035p.f435f;
                E1.f fVar = c0035p.f436a;
                E1.f fVar2 = c0035p.f436a;
                jSONObject3.put("x", fVar.e(context, i6));
                jSONObject3.put("y", fVar2.e(context, point2.y));
                jSONObject3.put("start_x", fVar2.e(context, point.x));
                jSONObject3.put("start_y", fVar2.e(context, point.y));
                jSONObject2 = jSONObject3;
            } catch (JSONException unused2) {
                E1.k.f();
            }
            jSONObject.put("click_point", jSONObject2);
            jSONObject.put("asset_id", str);
            return jSONObject;
        } catch (Exception unused3) {
            jSONObject2 = jSONObject;
            E1.k.f();
            return jSONObject2;
        }
    }

    public static JSONObject g0(Context context, Map map, Map map2, View view, ImageView.ScaleType scaleType) {
        String str;
        int[] iArr;
        JSONObject jSONObject;
        boolean z5;
        String str2 = "ad_view";
        JSONObject jSONObject2 = new JSONObject();
        if (map != null && view != null) {
            int i6 = 2;
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                View view2 = (View) ((WeakReference) entry.getValue()).get();
                if (view2 != null) {
                    int[] iArr3 = new int[i6];
                    view2.getLocationOnScreen(iArr3);
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = new JSONObject();
                    Iterator it2 = it;
                    try {
                        int measuredWidth = view2.getMeasuredWidth();
                        iArr = iArr2;
                        try {
                            C0035p c0035p = C0035p.f435f;
                            E1.f fVar = c0035p.f436a;
                            E1.f fVar2 = c0035p.f436a;
                            jSONObject4.put("width", fVar.e(context, measuredWidth));
                            jSONObject4.put("height", fVar2.e(context, view2.getMeasuredHeight()));
                            jSONObject4.put("x", fVar2.e(context, iArr3[0] - iArr[0]));
                            jSONObject4.put("y", fVar2.e(context, iArr3[1] - iArr[1]));
                            jSONObject4.put("relative_to", str2);
                            jSONObject3.put("frame", jSONObject4);
                            Rect rect = new Rect();
                            if (view2.getLocalVisibleRect(rect)) {
                                jSONObject = m0(context, rect);
                            } else {
                                jSONObject = new JSONObject();
                                jSONObject.put("width", 0);
                                jSONObject.put("height", 0);
                                jSONObject.put("x", fVar2.e(context, iArr3[0] - iArr[0]));
                                jSONObject.put("y", fVar2.e(context, iArr3[1] - iArr[1]));
                                jSONObject.put("relative_to", str2);
                            }
                            jSONObject3.put("visible_bounds", jSONObject);
                            if (((String) entry.getKey()).equals("3010")) {
                                C1161r7 c1161r7 = AbstractC1293u7.c7;
                                B1.r rVar = B1.r.f441d;
                                SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
                                SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t72 = rVar.f444c;
                                if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r7)).booleanValue()) {
                                    jSONObject3.put("mediaview_graphics_matrix", view2.getMatrix().toShortString());
                                }
                                if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t72.a(AbstractC1293u7.d7)).booleanValue()) {
                                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                                    jSONObject3.put("view_width_layout_type", n0(layoutParams.width) - 1);
                                    jSONObject3.put("view_height_layout_type", n0(layoutParams.height) - 1);
                                }
                                if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t72.a(AbstractC1293u7.e7)).booleanValue()) {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(Integer.valueOf(view2.getId()));
                                    for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                        arrayList.add(Integer.valueOf(((View) parent).getId()));
                                    }
                                    jSONObject3.put("view_path", TextUtils.join("/", arrayList));
                                }
                                if (scaleType != null) {
                                    jSONObject3.put("mediaview_scale_type", scaleType.ordinal());
                                }
                            }
                            if (view2 instanceof TextView) {
                                TextView textView = (TextView) view2;
                                jSONObject3.put("text_color", textView.getCurrentTextColor());
                                str = str2;
                                try {
                                    jSONObject3.put("font_size", textView.getTextSize());
                                    jSONObject3.put("text", textView.getText());
                                } catch (JSONException unused) {
                                    E1.k.h("Unable to get asset views information");
                                    it = it2;
                                    str2 = str;
                                    iArr2 = iArr;
                                    i6 = 2;
                                }
                            } else {
                                str = str2;
                            }
                            if (map2 != null && map2.containsKey(entry.getKey()) && view2.isClickable()) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            jSONObject3.put("is_clickable", z5);
                            jSONObject2.put((String) entry.getKey(), jSONObject3);
                        } catch (JSONException unused2) {
                            str = str2;
                        }
                    } catch (JSONException unused3) {
                        str = str2;
                        iArr = iArr2;
                    }
                    it = it2;
                    str2 = str;
                    iArr2 = iArr;
                    i6 = 2;
                }
            }
        }
        return jSONObject2;
    }

    public static Bitmap h(Bitmap bitmap, int i6, int i7, Bitmap.Config config) {
        int max = Math.max(16, i6);
        int max2 = Math.max(16, i7);
        if (bitmap.getWidth() == max && bitmap.getHeight() == max2 && bitmap.getConfig() == config) {
            return bitmap;
        }
        Bitmap createBitmap = Bitmap.createBitmap(max, max2, config);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(7);
        float f6 = max;
        float f7 = max2;
        float max3 = Math.max(f6 / bitmap.getWidth(), f7 / bitmap.getHeight());
        float j6 = AbstractC1854a.j(bitmap.getWidth(), max3, f6, 0.5f);
        float j7 = AbstractC1854a.j(bitmap.getHeight(), max3, f7, 0.5f);
        Matrix matrix = new Matrix();
        matrix.setScale(max3, max3);
        matrix.postTranslate(j6, j7);
        canvas.drawBitmap(bitmap, matrix, paint);
        canvas.setBitmap(null);
        return createBitmap;
    }

    public static JSONObject h0(Context context, View view) {
        KeyguardManager keyguardManager;
        JSONObject jSONObject = new JSONObject();
        if (view != null) {
            try {
                J j6 = A1.r.f67A.f70c;
                jSONObject.put("can_show_on_lock_screen", J.C(view));
                boolean z5 = false;
                if (context != null) {
                    Object systemService = context.getSystemService("keyguard");
                    if (systemService != null && (systemService instanceof KeyguardManager)) {
                        keyguardManager = (KeyguardManager) systemService;
                    } else {
                        keyguardManager = null;
                    }
                    if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
                        z5 = true;
                    }
                }
                jSONObject.put("is_keyguard_locked", z5);
                return jSONObject;
            } catch (JSONException unused) {
                E1.k.h("Unable to get lock screen information");
            }
        }
        return jSONObject;
    }

    public static Bitmap i(Context context, int i6, int i7, Bitmap.Config config) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            options.inScaled = false;
            BitmapFactory.decodeResource(context.getResources(), i6, options);
            if (options.outWidth > 0 && options.outHeight > 0) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inScaled = false;
                options2.inSampleSize = d(options.outWidth, options.outHeight, i7);
                options2.inPreferredConfig = config;
                return BitmapFactory.decodeResource(context.getResources(), i6, options2);
            }
            return null;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    public static JSONObject i0(View view) {
        int positionForView;
        JSONObject jSONObject = new JSONObject();
        if (view != null) {
            try {
                boolean z5 = true;
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.b7)).booleanValue()) {
                    J j6 = A1.r.f67A.f70c;
                    ViewParent parent = view.getParent();
                    while (parent != null && !(parent instanceof ScrollView)) {
                        parent = parent.getParent();
                    }
                    if (parent == null) {
                        z5 = false;
                    }
                    jSONObject.put("contained_in_scroll_view", z5);
                    return jSONObject;
                }
                J j7 = A1.r.f67A.f70c;
                ViewParent parent2 = view.getParent();
                while (parent2 != null && !(parent2 instanceof AdapterView)) {
                    parent2 = parent2.getParent();
                }
                if (parent2 == null) {
                    positionForView = -1;
                } else {
                    positionForView = ((AdapterView) parent2).getPositionForView(view);
                }
                if (positionForView == -1) {
                    z5 = false;
                }
                jSONObject.put("contained_in_scroll_view", z5);
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    public static Bitmap j(File file, int i6) {
        Bitmap bitmap;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                BitmapFactory.decodeStream(fileInputStream, null, options);
                fileInputStream.close();
                if (options.outWidth > 0 && options.outHeight > 0) {
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inSampleSize = d(options.outWidth, options.outHeight, i6);
                    options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    fileInputStream = new FileInputStream(file);
                    try {
                        bitmap = BitmapFactory.decodeStream(fileInputStream, null, options2);
                        try {
                            fileInputStream.close();
                            if (bitmap != null && !bitmap.isRecycled()) {
                                return k(bitmap, i6, true);
                            }
                        } catch (Throwable unused) {
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                            return null;
                        }
                    } finally {
                    }
                }
            } finally {
            }
        } catch (Throwable unused2) {
            bitmap = null;
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:3|(9:4|5|(5:8|9|10|11|6)|52|53|54|55|(1:57)(1:60)|58)|14|(7:47|48|17|18|19|20|(8:22|(6:26|27|(2:29|(1:31)(1:40))(1:41)|32|33|(2:35|36))|42|27|(0)(0)|32|33|(0))(8:43|(6:45|27|(0)(0)|32|33|(0))|42|27|(0)(0)|32|33|(0)))|16|17|18|19|20|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0145, code lost:
    
        E1.k.f();
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x015a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0140 A[Catch: JSONException -> 0x0145, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0145, blocks: (B:19:0x010c, B:31:0x0137, B:40:0x013b, B:41:0x0140), top: B:18:0x010c }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject j0(Context context, View view) {
        ViewParent parent;
        String str;
        int hashCode;
        char c6;
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        if (view != null) {
            try {
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int[] iArr2 = {view.getMeasuredWidth(), view.getMeasuredHeight()};
                for (ViewParent parent2 = view.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                    ViewGroup viewGroup = (ViewGroup) parent2;
                    try {
                        iArr2[0] = Math.min(viewGroup.getMeasuredWidth(), iArr2[0]);
                        iArr2[1] = Math.min(viewGroup.getMeasuredHeight(), iArr2[1]);
                    } catch (Exception unused) {
                        E1.k.h("Unable to get native ad view bounding box");
                        parent = view.getParent();
                        if (parent != null) {
                        }
                        str = "";
                        hashCode = str.hashCode();
                        if (hashCode != -2066603854) {
                        }
                    }
                }
                JSONObject jSONObject3 = new JSONObject();
                int measuredWidth = view.getMeasuredWidth();
                C0035p c0035p = C0035p.f435f;
                E1.f fVar = c0035p.f436a;
                E1.f fVar2 = c0035p.f436a;
                jSONObject3.put("width", fVar.e(context, measuredWidth));
                jSONObject3.put("height", fVar2.e(context, view.getMeasuredHeight()));
                jSONObject3.put("x", fVar2.e(context, iArr[0]));
                jSONObject3.put("y", fVar2.e(context, iArr[1]));
                jSONObject3.put("maximum_visible_width", fVar2.e(context, iArr2[0]));
                jSONObject3.put("maximum_visible_height", fVar2.e(context, iArr2[1]));
                jSONObject3.put("relative_to", "window");
                jSONObject2.put("frame", jSONObject3);
                Rect rect = new Rect();
                if (view.getGlobalVisibleRect(rect)) {
                    jSONObject = m0(context, rect);
                } else {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("width", 0);
                    jSONObject4.put("height", 0);
                    jSONObject4.put("x", fVar2.e(context, iArr[0]));
                    jSONObject4.put("y", fVar2.e(context, iArr[1]));
                    jSONObject4.put("relative_to", "window");
                    jSONObject = jSONObject4;
                }
                jSONObject2.put("visible_bounds", jSONObject);
            } catch (Exception unused2) {
            }
            parent = view.getParent();
            if (parent != null) {
                try {
                    str = (String) parent.getClass().getMethod("getTemplateTypeName", null).invoke(parent, null);
                } catch (IllegalAccessException | SecurityException | InvocationTargetException unused3) {
                    E1.k.f();
                } catch (NoSuchMethodException unused4) {
                }
                hashCode = str.hashCode();
                if (hashCode != -2066603854) {
                    if (hashCode == 2019754500 && str.equals("medium_template")) {
                        c6 = 1;
                        if (c6 == 0) {
                            if (c6 != 1) {
                                jSONObject2.put("native_template_type", 0);
                            } else {
                                jSONObject2.put("native_template_type", 2);
                            }
                        } else {
                            jSONObject2.put("native_template_type", 1);
                        }
                        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.d7)).booleanValue()) {
                            try {
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                jSONObject2.put("view_width_layout_type", n0(layoutParams.width) - 1);
                                jSONObject2.put("view_height_layout_type", n0(layoutParams.height) - 1);
                            } catch (Exception unused5) {
                                E.k("Unable to get native ad view layout types");
                            }
                        }
                    }
                    c6 = 65535;
                    if (c6 == 0) {
                    }
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.d7)).booleanValue()) {
                    }
                } else {
                    if (str.equals("small_template")) {
                        c6 = 0;
                        if (c6 == 0) {
                        }
                        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.d7)).booleanValue()) {
                        }
                    }
                    c6 = 65535;
                    if (c6 == 0) {
                    }
                    if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.d7)).booleanValue()) {
                    }
                }
            }
            str = "";
            hashCode = str.hashCode();
            if (hashCode != -2066603854) {
            }
        }
        return jSONObject2;
    }

    public static Bitmap k(Bitmap bitmap, int i6, boolean z5) {
        float f6;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int max = Math.max(width, height);
        if (max <= i6 && bitmap.getConfig() == config) {
            return bitmap;
        }
        if (max > i6) {
            f6 = i6 / max;
        } else {
            f6 = 1.0f;
        }
        int d6 = Up.d(1, width, f6);
        int d7 = Up.d(1, height, f6);
        Bitmap createBitmap = Bitmap.createBitmap(d6, d7, config);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(bitmap, (Rect) null, new RectF(0.0f, 0.0f, d6, d7), new Paint(7));
        canvas.setBitmap(null);
        if (z5 && bitmap != createBitmap && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    public static boolean k0(Context context, C1539zq c1539zq) {
        Jt jt;
        if (c1539zq.f15930N) {
            C1161r7 c1161r7 = AbstractC1293u7.f7;
            B1.r rVar = B1.r.f441d;
            boolean booleanValue = ((Boolean) rVar.f444c.a(c1161r7)).booleanValue();
            SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
            if (booleanValue) {
                return ((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.i7)).booleanValue();
            }
            String str = (String) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(AbstractC1293u7.g7);
            if (!str.isEmpty() && context != null) {
                String packageName = context.getPackageName();
                Cl q5 = Cl.q(new C1454xt(';'));
                Iterator m5 = ((Kt) q5.f7545l).m(q5, str);
                do {
                    jt = (Jt) m5;
                    if (!jt.hasNext()) {
                        return false;
                    }
                } while (!((String) jt.next()).equals(packageName));
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void l(Canvas canvas, float f6, float f7, float f8, float f9, Path path, Bitmap bitmap, l lVar, boolean z5, int i6, BitmapShader bitmapShader, Bitmap bitmap2, float f10, float f11, float f12, float f13, Matrix matrix, Paint paint, Paint paint2, Paint paint3, Rect rect, RectF rectF) {
        Canvas canvas2;
        float f14;
        float f15;
        Canvas canvas3;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        int save = canvas.save();
        canvas.translate(f6, f7);
        canvas.clipPath(path);
        int i7 = lVar.f2541h;
        if (i7 == 3 || i7 == 2) {
            if (bitmapShader != null && bitmap2 != null && !bitmap2.isRecycled()) {
                matrix.setScale(f12 / Math.max(1.0f, bitmap2.getWidth()), f13 / Math.max(1.0f, bitmap2.getHeight()));
                matrix.postTranslate(f10 - f6, f11 - f7);
                bitmapShader.setLocalMatrix(matrix);
                paint.setShader(bitmapShader);
                canvas.drawRect(0.0f, 0.0f, f8, f8, paint);
                paint.setShader(null);
            }
            if (i6 != 0) {
                paint.setColor(i6);
                canvas.drawRect(0.0f, 0.0f, f8, f8, paint);
            }
            if (i7 == 2) {
                int i8 = lVar.f2549p;
                paint.setColor(M.G(i8));
                canvas.drawRect(0.0f, 0.0f, f8, f8, paint);
                canvas2 = canvas;
                f14 = f8;
                Bitmap A5 = AbstractC2180b.p(bitmap) ? M.A(bitmap) : null;
                if (A5 != null && !A5.isRecycled()) {
                    C2179a l2 = AbstractC2180b.l(bitmap);
                    paint2.setColorFilter(M.C(i8, l2 != null && l2.b()));
                    rect.set(0, 0, A5.getWidth(), A5.getHeight());
                    rectF.set(0.0f, 0.0f, f14, f14);
                    canvas2.drawBitmap(A5, rect, rectF, paint2);
                } else {
                    paint2.setColorFilter(M.q(bitmap, i8));
                    rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                    rectF.set(0.0f, 0.0f, f14, f14);
                    canvas2.drawBitmap(bitmap, rect, rectF, paint2);
                }
            } else {
                canvas2 = canvas;
                f14 = f8;
                Bitmap v5 = AbstractC2180b.p(bitmap) ? M.v(bitmap, z5) : null;
                if (v5 == null || v5.isRecycled()) {
                    v5 = bitmap;
                }
                paint2.setColorFilter(null);
                rect.set(0, 0, v5.getWidth(), v5.getHeight());
                f15 = 0.0f;
                rectF.set(0.0f, 0.0f, f14, f14);
                canvas2.drawBitmap(v5, rect, rectF, paint2);
                if (lVar.f2552s <= 0) {
                    rectF.set(f15, f15, f14, f14);
                    int identityHashCode = System.identityHashCode(bitmap) ^ Math.round((29.0f * f7) + (13.0f * f6));
                    int i9 = lVar.f2552s;
                    Canvas canvas4 = canvas2;
                    G.d(canvas4, rectF, i9, f9, G.r(i9, i7), identityHashCode);
                    canvas3 = canvas4;
                } else {
                    canvas3 = canvas2;
                }
                canvas3.restoreToCount(save);
                if (lVar.f2542i != 0) {
                    if (i7 == 3 || i7 == 2) {
                        int save2 = canvas3.save();
                        canvas.translate(f6, f7);
                        canvas3.drawPath(path, paint3);
                        canvas3.restoreToCount(save2);
                        return;
                    }
                    return;
                }
                return;
            }
        } else {
            if (i7 == 0) {
                Bitmap r5 = M.r(bitmap);
                if (r5 == null || r5.isRecycled()) {
                    r5 = bitmap;
                }
                paint2.setColorFilter(null);
                rect.set(0, 0, r5.getWidth(), r5.getHeight());
                rectF.set(0.0f, 0.0f, f8, f8);
                canvas.drawBitmap(r5, rect, rectF, paint2);
            } else {
                paint2.setColorFilter(null);
                rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                rectF.set(0.0f, 0.0f, f8, f8);
                canvas.drawBitmap(bitmap, rect, rectF, paint2);
            }
            f14 = f8;
            canvas2 = canvas;
        }
        f15 = 0.0f;
        if (lVar.f2552s <= 0) {
        }
        canvas3.restoreToCount(save);
        if (lVar.f2542i != 0) {
        }
    }

    public static boolean l0(int i6) {
        C1161r7 c1161r7 = AbstractC1293u7.f14581d3;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            if (!((Boolean) rVar.f444c.a(AbstractC1293u7.f14587e3)).booleanValue() && i6 > 15299999) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static InvocationHandler m() {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT >= 28) {
            classLoader = e.b();
        } else {
            try {
                Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", null);
                declaredMethod.setAccessible(true);
                classLoader = declaredMethod.invoke(null, null).getClass().getClassLoader();
            } catch (IllegalAccessException e4) {
                throw new RuntimeException(e4);
            } catch (NoSuchMethodException e6) {
                throw new RuntimeException(e6);
            } catch (InvocationTargetException e7) {
                throw new RuntimeException(e7);
            }
        }
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static JSONObject m0(Context context, Rect rect) {
        JSONObject jSONObject = new JSONObject();
        int i6 = rect.right - rect.left;
        C0035p c0035p = C0035p.f435f;
        jSONObject.put("width", c0035p.f436a.e(context, i6));
        int i7 = rect.bottom - rect.top;
        E1.f fVar = c0035p.f436a;
        jSONObject.put("height", fVar.e(context, i7));
        jSONObject.put("x", fVar.e(context, rect.left));
        jSONObject.put("y", fVar.e(context, rect.top));
        jSONObject.put("relative_to", "self");
        return jSONObject;
    }

    public static void n(Object obj) {
        LongSparseArray longSparseArray;
        if (!f6724j) {
            try {
                f6723i = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException unused) {
            }
            f6724j = true;
        }
        Class cls = f6723i;
        if (cls != null) {
            if (!f6726l) {
                try {
                    Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                    f6725k = declaredField;
                    declaredField.setAccessible(true);
                } catch (NoSuchFieldException unused2) {
                }
                f6726l = true;
            }
            Field field = f6725k;
            if (field != null) {
                try {
                    longSparseArray = (LongSparseArray) field.get(obj);
                } catch (IllegalAccessException unused3) {
                    longSparseArray = null;
                }
                if (longSparseArray != null) {
                    longSparseArray.clear();
                }
            }
        }
    }

    public static int n0(int i6) {
        if (i6 != -2) {
            if (i6 != -1) {
                return 2;
            }
            return 3;
        }
        return 4;
    }

    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, v.c, c2.a] */
    /* JADX WARN: Type inference failed for: r9v4, types: [v.h, java.lang.Object, c2.a] */
    public static a o(int i6, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i6 = 2;
        }
        if (i6 != 0) {
            if (i6 != 2) {
                ?? obj = new Object();
                int length = dArr2[0].length;
                obj.f24322q = new double[length];
                obj.f24320o = dArr;
                obj.f24321p = dArr2;
                if (length > 2) {
                    double d6 = 0.0d;
                    int i7 = 0;
                    while (true) {
                        double d7 = d6;
                        if (i7 >= dArr.length) {
                            break;
                        }
                        double d8 = dArr2[i7][0];
                        if (i7 > 0) {
                            Math.hypot(d8 - d6, d8 - d7);
                        }
                        i7++;
                        d6 = d8;
                    }
                }
                return obj;
            }
            double d9 = dArr[0];
            double[] dArr3 = dArr2[0];
            ?? obj2 = new Object();
            obj2.f24308o = d9;
            obj2.f24309p = dArr3;
            return obj2;
        }
        return new v.i(dArr, dArr2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0046, code lost:
    
        if (r5.f1233c == r8.hashCode()) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList p(Context context, int i6) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        G.j jVar;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        G.k kVar = new G.k(resources, theme);
        synchronized (n.f1241c) {
            try {
                SparseArray sparseArray = (SparseArray) n.f1240b.get(kVar);
                colorStateList = null;
                if (sparseArray != null && sparseArray.size() > 0 && (jVar = (G.j) sparseArray.get(i6)) != null) {
                    if (jVar.f1232b.equals(resources.getConfiguration())) {
                        if (theme == null) {
                            if (jVar.f1233c != 0) {
                            }
                            colorStateList2 = jVar.f1231a;
                        }
                        if (theme != null) {
                        }
                    }
                    sparseArray.remove(i6);
                }
                colorStateList2 = null;
            } finally {
            }
        }
        if (colorStateList2 != null) {
            return colorStateList2;
        }
        ThreadLocal threadLocal = n.f1239a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i6, typedValue, true);
        int i7 = typedValue.type;
        if (i7 < 28 || i7 > 31) {
            try {
                colorStateList = G.c.a(resources, resources.getXml(i6), theme);
            } catch (Exception unused) {
            }
        }
        if (colorStateList != null) {
            n.a(kVar, i6, colorStateList, theme);
            return colorStateList;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            return G.i.a(i6, theme, resources);
        }
        return resources.getColorStateList(i6);
    }

    public static Drawable q(Context context, int i6) {
        return C1935q0.d().g(context, i6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001b. Please report as an issue. */
    public static final Class r(M4.b bVar) {
        d.e(bVar, "<this>");
        Class a6 = ((I4.a) bVar).a();
        if (a6.isPrimitive()) {
            String name = a6.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return a6;
    }

    public static K.e s(Configuration configuration) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 24) {
            return new K.e(new K.h(v.d(configuration)));
        }
        Locale[] localeArr = {configuration.locale};
        if (i6 >= 24) {
            int i7 = K.e.f1804b;
            return new K.e(new K.h(v.b(localeArr)));
        }
        return new K.e(new K.f(localeArr));
    }

    public static Intent t(AppCompatActivity appCompatActivity) {
        Intent parentActivityIntent = appCompatActivity.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String v5 = v(appCompatActivity, appCompatActivity.getComponentName());
            if (v5 != null) {
                ComponentName componentName = new ComponentName(appCompatActivity, v5);
                try {
                    if (v(appCompatActivity, componentName) == null) {
                        return Intent.makeMainActivity(componentName);
                    }
                    return new Intent().setComponent(componentName);
                } catch (PackageManager.NameNotFoundException unused) {
                    return null;
                }
            }
            return null;
        } catch (PackageManager.NameNotFoundException e4) {
            throw new IllegalArgumentException(e4);
        }
    }

    public static Intent u(AppCompatActivity appCompatActivity, ComponentName componentName) {
        String v5 = v(appCompatActivity, componentName);
        if (v5 == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), v5);
        if (v(appCompatActivity, componentName2) == null) {
            return Intent.makeMainActivity(componentName2);
        }
        return new Intent().setComponent(componentName2);
    }

    public static String v(Activity activity, ComponentName componentName) {
        int i6;
        String string;
        PackageManager packageManager = activity.getPackageManager();
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 29) {
            i6 = 269222528;
        } else if (i7 >= 24) {
            i6 = 787072;
        } else {
            i6 = 640;
        }
        ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, i6);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) == '.') {
            return activity.getPackageName() + string;
        }
        return string;
    }

    public abstract void A(double d6, double[] dArr);

    public abstract double[] B();

    public abstract void C();

    public abstract void V(String str);

    public abstract void W(t.f fVar, t.f fVar2);

    public abstract void X(t.f fVar, Thread thread);

    public abstract void b0();

    public abstract void d0();

    public abstract boolean e(t.g gVar, t.c cVar, t.c cVar2);

    public abstract boolean f(t.g gVar, Object obj, Object obj2);

    public abstract boolean g(t.g gVar, t.f fVar, t.f fVar2);

    public abstract double w(double d6);

    public abstract void x(double d6, double[] dArr);

    public abstract void y(double d6, float[] fArr);

    public abstract double z(double d6);

    public void Y(boolean z5) {
    }

    public void Z(boolean z5) {
    }
}
