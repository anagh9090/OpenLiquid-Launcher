package android.support.v4.media.session;

import D.w;
import D.z;
import E1.k;
import O.C0075h;
import P3.n;
import V1.o;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.InsetDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.Trace;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.JsonWriter;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.appcompat.app.p;
import com.google.android.gms.internal.ads.Cq;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.f3;
import com.luutinhit.launcherios.cropper.CropImageActivity;
import i4.C1837b;
import i4.C1838c;
import j4.InterfaceC1844b;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import k0.AbstractC1854a;
import l4.AbstractC1894a;
import m4.C1964a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p4.C2019b;
import r4.AbstractC2097b;
import w4.AbstractC2211h;
import x0.C2223c;
import x4.C2243c;

/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static long f4770a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static Method f4771b = null;

    /* renamed from: c, reason: collision with root package name */
    public static Method f4772c = null;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f4773d = false;
    public static Method e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f4774f = false;
    public static volatile boolean g = true;

    /* renamed from: h, reason: collision with root package name */
    public static volatile C0075h f4775h;

    public static y4.h A(y4.h hVar, y4.h hVar2) {
        I4.d.e(hVar2, "context");
        if (hVar2 == y4.i.f25139k) {
            return hVar;
        }
        return (y4.h) hVar2.l(hVar, new C0075h(15));
    }

    public static final List B(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        C2243c c2243c = new C2243c(10);
        while (cursor.moveToNext()) {
            int i6 = cursor.getInt(columnIndex);
            int i7 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            I4.d.d(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(columnIndex4);
            I4.d.d(string2, "cursor.getString(toColumnIndex)");
            c2243c.add(new u0.c(i6, i7, string, string2));
        }
        C2243c b2 = b(c2243c);
        I4.d.e(b2, "<this>");
        if (b2.c() <= 1) {
            return AbstractC2211h.r0(b2);
        }
        Object[] array = b2.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        List asList = Arrays.asList(array);
        I4.d.d(asList, "asList(...)");
        return asList;
    }

    public static final u0.d C(C2223c c2223c, String str, boolean z5) {
        String str2;
        Cursor A5 = c2223c.A("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = A5.getColumnIndex("seqno");
            int columnIndex2 = A5.getColumnIndex("cid");
            int columnIndex3 = A5.getColumnIndex("name");
            int columnIndex4 = A5.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (A5.moveToNext()) {
                    if (A5.getInt(columnIndex2) >= 0) {
                        int i6 = A5.getInt(columnIndex);
                        String string = A5.getString(columnIndex3);
                        if (A5.getInt(columnIndex4) > 0) {
                            str2 = "DESC";
                        } else {
                            str2 = "ASC";
                        }
                        Integer valueOf = Integer.valueOf(i6);
                        I4.d.d(string, "columnName");
                        treeMap.put(valueOf, string);
                        treeMap2.put(Integer.valueOf(i6), str2);
                    }
                }
                Collection values = treeMap.values();
                I4.d.d(values, "columnsMap.values");
                List r02 = AbstractC2211h.r0(values);
                Collection values2 = treeMap2.values();
                I4.d.d(values2, "ordersMap.values");
                u0.d dVar = new u0.d(str, z5, r02, AbstractC2211h.r0(values2));
                A5.close();
                return dVar;
            }
            A5.close();
            return null;
        } finally {
        }
    }

    public static Intent D(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler, int i6) {
        int i7 = i6 & 2;
        if (i7 == 0 && (i6 & 4) == 0) {
            throw new IllegalArgumentException("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
        }
        if (i7 != 0 && (i6 & 4) != 0) {
            throw new IllegalArgumentException("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 33) {
            return w.f(context, broadcastReceiver, intentFilter, handler, i6);
        }
        if (i8 >= 26) {
            return w.e(context, broadcastReceiver, intentFilter, handler, i6);
        }
        if ((i6 & 4) != 0) {
            return context.registerReceiver(broadcastReceiver, intentFilter, v(context), handler);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter, null, handler);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void E(Activity activity, String[] strArr, int i6) {
        String[] strArr2;
        HashSet hashSet = new HashSet();
        for (int i7 = 0; i7 < strArr.length; i7++) {
            if (!TextUtils.isEmpty(strArr[i7])) {
                if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i7], "android.permission.POST_NOTIFICATIONS")) {
                    hashSet.add(Integer.valueOf(i7));
                }
            } else {
                throw new IllegalArgumentException(Up.q(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
            }
        }
        int size = hashSet.size();
        if (size > 0) {
            strArr2 = new String[strArr.length - size];
        } else {
            strArr2 = strArr;
        }
        if (size > 0) {
            if (size != strArr.length) {
                int i8 = 0;
                for (int i9 = 0; i9 < strArr.length; i9++) {
                    if (!hashSet.contains(Integer.valueOf(i9))) {
                        strArr2[i8] = strArr[i9];
                        i8++;
                    }
                }
            } else {
                return;
            }
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (activity instanceof D.e) {
                ((D.e) activity).getClass();
            }
            D.c.k(activity, strArr, i6);
        } else if (activity instanceof D.d) {
            new Handler(Looper.getMainLooper()).post(new D.b(strArr2, activity, i6, 0));
        }
    }

    public static JSONObject F(n nVar, boolean z5) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("schemaVersion", 1);
        jSONObject.put("exportedAtMs", System.currentTimeMillis());
        jSONObject.put("hasWallpaper", z5);
        jSONObject.put("activeThemeId", nVar.f2565b);
        jSONObject.put("wallpaperPresetId", nVar.f2566c);
        jSONObject.put("iconStyle", nVar.f2568f);
        jSONObject.put("darkModeAuto", nVar.g);
        jSONObject.put("tintColor", nVar.f2569h);
        jSONObject.put("tintHuePos", nVar.f2570i);
        jSONObject.put("tintSatPos", nVar.f2571j);
        jSONObject.put("blurPercent", nVar.f2572k);
        jSONObject.put("cornerRadiusPercent", nVar.f2573l);
        jSONObject.put("glassOverlayColor", nVar.f2574m);
        jSONObject.put("glassOverlayAlphaPercent", nVar.f2575n);
        jSONObject.put("iconSeasonalOverlay", nVar.f2576o);
        jSONObject.put("iconSizePercent", nVar.f2577p);
        jSONObject.put("showLabels", nVar.f2578q);
        jSONObject.put("labelSizePercent", nVar.f2579r);
        jSONObject.put("labelColorAuto", nVar.f2580s);
        jSONObject.put("labelColor", nVar.f2581t);
        jSONObject.put("glassStyle", nVar.f2582u);
        jSONObject.put("blurStrengthPercent", nVar.f2583v);
        jSONObject.put("refractionHeightPercent", nVar.f2584w);
        jSONObject.put("refractionPercent", nVar.f2585x);
        jSONObject.put("highlightAngleDeg", nVar.f2586y);
        jSONObject.put("highlightAngleAutoSensor", nVar.f2587z);
        jSONObject.put("gridRows", nVar.f2560A);
        jSONObject.put("dockStyle", nVar.f2561B);
        jSONObject.put("appsLibraryEnabled", nVar.f2562C);
        jSONObject.put("widgetsPageEnabled", nVar.f2563D);
        return jSONObject;
    }

    public static void G(Window window, boolean z5) {
        int i6;
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 35) {
            I.a.e(window, z5);
            return;
        }
        if (i7 >= 30) {
            I.a.d(window, z5);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        if (z5) {
            i6 = systemUiVisibility & (-1793);
        } else {
            i6 = systemUiVisibility | 1792;
        }
        decorView.setSystemUiVisibility(i6);
    }

    public static void H(ImageView imageView, ColorStateList colorStateList) {
        Drawable drawable;
        int i6 = Build.VERSION.SDK_INT;
        imageView.setImageTintList(colorStateList);
        if (i6 == 21 && (drawable = imageView.getDrawable()) != null && imageView.getImageTintList() != null) {
            if (drawable.isStateful()) {
                drawable.setState(imageView.getDrawableState());
            }
            imageView.setImageDrawable(drawable);
        }
    }

    public static void I(ImageView imageView, PorterDuff.Mode mode) {
        Drawable drawable;
        int i6 = Build.VERSION.SDK_INT;
        imageView.setImageTintMode(mode);
        if (i6 == 21 && (drawable = imageView.getDrawable()) != null && imageView.getImageTintList() != null) {
            if (drawable.isStateful()) {
                drawable.setState(imageView.getDrawableState());
            }
            imageView.setImageDrawable(drawable);
        }
    }

    public static boolean J(Drawable drawable, int i6) {
        if (Build.VERSION.SDK_INT >= 23) {
            return D.c.q(drawable, i6);
        }
        if (!f4773d) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("setLayoutDirection", Integer.TYPE);
                f4772c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f4773d = true;
        }
        Method method = f4772c;
        if (method != null) {
            try {
                method.invoke(drawable, Integer.valueOf(i6));
                return true;
            } catch (Exception unused2) {
                f4772c = null;
            }
        }
        return false;
    }

    public static void K(Drawable drawable, int i6) {
        drawable.setTint(i6);
    }

    public static void L(CropImageActivity cropImageActivity) {
        Intent intent;
        String string = cropImageActivity.getString(R.string.pick_image);
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = cropImageActivity.getPackageManager();
        s(cropImageActivity);
        ArrayList o5 = o(packageManager, "android.intent.action.GET_CONTENT");
        if (o5.size() == 0) {
            o5 = o(packageManager, "android.intent.action.PICK");
        }
        o5.toString();
        arrayList.addAll(o5);
        if (arrayList.isEmpty()) {
            intent = new Intent();
        } else {
            intent = (Intent) arrayList.get(arrayList.size() - 1);
            arrayList.remove(arrayList.size() - 1);
        }
        Intent createChooser = Intent.createChooser(intent, string);
        Objects.toString(createChooser);
        createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[0]));
        cropImageActivity.startActivityForResult(createChooser, 200);
    }

    public static void Q(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unable to instantiate GlideModule implementation for " + cls, reflectiveOperationException);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable, I.d] */
    public static Drawable R(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 23 && !(drawable instanceof I.b)) {
            ?? drawable2 = new Drawable();
            drawable2.f1519n = drawable2.b();
            drawable2.g(drawable);
            if (I.d.f1515r == null) {
                try {
                    I.d.f1515r = Drawable.class.getDeclaredMethod("isProjected", null);
                } catch (Exception unused) {
                }
            }
            return drawable2;
        }
        return drawable;
    }

    public static void S(Parcel parcel, int i6, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int b02 = b0(parcel, i6);
        parcel.writeBundle(bundle);
        d0(parcel, b02);
    }

    public static void T(Parcel parcel, int i6, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int b02 = b0(parcel, i6);
        parcel.writeByteArray(bArr);
        d0(parcel, b02);
    }

    public static void U(Parcel parcel, int i6, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int b02 = b0(parcel, i6);
        parcel.writeStrongBinder(iBinder);
        d0(parcel, b02);
    }

    public static void V(Parcel parcel, int i6, Parcelable parcelable, int i7) {
        if (parcelable == null) {
            return;
        }
        int b02 = b0(parcel, i6);
        parcelable.writeToParcel(parcel, i7);
        d0(parcel, b02);
    }

    public static void W(Parcel parcel, int i6, String str) {
        if (str == null) {
            return;
        }
        int b02 = b0(parcel, i6);
        parcel.writeString(str);
        d0(parcel, b02);
    }

    public static void X(Parcel parcel, int i6, String[] strArr) {
        if (strArr == null) {
            return;
        }
        int b02 = b0(parcel, i6);
        parcel.writeStringArray(strArr);
        d0(parcel, b02);
    }

    public static void Y(Parcel parcel, int i6, List list) {
        if (list == null) {
            return;
        }
        int b02 = b0(parcel, i6);
        parcel.writeStringList(list);
        d0(parcel, b02);
    }

    public static void Z(Parcel parcel, int i6, Parcelable[] parcelableArr, int i7) {
        if (parcelableArr == null) {
            return;
        }
        int b02 = b0(parcel, i6);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i7);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        d0(parcel, b02);
    }

    public static void a(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }

    public static void a0(Parcel parcel, int i6, List list) {
        if (list == null) {
            return;
        }
        int b02 = b0(parcel, i6);
        int size = list.size();
        parcel.writeInt(size);
        for (int i7 = 0; i7 < size; i7++) {
            Parcelable parcelable = (Parcelable) list.get(i7);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int dataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int dataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int dataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(dataPosition);
                parcel.writeInt(dataPosition3 - dataPosition2);
                parcel.setDataPosition(dataPosition3);
            }
        }
        d0(parcel, b02);
    }

    public static C2243c b(C2243c c2243c) {
        c2243c.i();
        c2243c.f25053m = true;
        if (c2243c.f25052l > 0) {
            return c2243c;
        }
        return C2243c.f25050n;
    }

    public static int b0(Parcel parcel, int i6) {
        parcel.writeInt(i6 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static Bundle c0(JSONObject jSONObject) {
        Bundle bundle;
        String str;
        if (jSONObject == null) {
            return null;
        }
        Iterator<String> keys = jSONObject.keys();
        Bundle bundle2 = new Bundle();
        while (keys.hasNext()) {
            String next = keys.next();
            Object opt = jSONObject.opt(next);
            if (opt != null) {
                if (opt instanceof Boolean) {
                    bundle2.putBoolean(next, ((Boolean) opt).booleanValue());
                } else if (opt instanceof Double) {
                    bundle2.putDouble(next, ((Double) opt).doubleValue());
                } else if (opt instanceof Integer) {
                    bundle2.putInt(next, ((Integer) opt).intValue());
                } else if (opt instanceof Long) {
                    bundle2.putLong(next, ((Long) opt).longValue());
                } else if (opt instanceof String) {
                    bundle2.putString(next, (String) opt);
                } else if (opt instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) opt;
                    if (jSONArray.length() != 0) {
                        int length = jSONArray.length();
                        int i6 = 0;
                        Object obj = null;
                        for (int i7 = 0; obj == null && i7 < length; i7++) {
                            if (!jSONArray.isNull(i7)) {
                                obj = jSONArray.opt(i7);
                            } else {
                                obj = null;
                            }
                        }
                        if (obj == null) {
                            k.h("Expected JSONArray with at least 1 non-null element for key:".concat(String.valueOf(next)));
                        } else if (obj instanceof JSONObject) {
                            Bundle[] bundleArr = new Bundle[length];
                            while (i6 < length) {
                                if (!jSONArray.isNull(i6)) {
                                    bundle = c0(jSONArray.optJSONObject(i6));
                                } else {
                                    bundle = null;
                                }
                                bundleArr[i6] = bundle;
                                i6++;
                            }
                            bundle2.putParcelableArray(next, bundleArr);
                        } else if (obj instanceof Number) {
                            double[] dArr = new double[jSONArray.length()];
                            while (i6 < length) {
                                dArr[i6] = jSONArray.optDouble(i6);
                                i6++;
                            }
                            bundle2.putDoubleArray(next, dArr);
                        } else if (obj instanceof CharSequence) {
                            String[] strArr = new String[length];
                            while (i6 < length) {
                                if (!jSONArray.isNull(i6)) {
                                    str = jSONArray.optString(i6);
                                } else {
                                    str = null;
                                }
                                strArr[i6] = str;
                                i6++;
                            }
                            bundle2.putStringArray(next, strArr);
                        } else if (obj instanceof Boolean) {
                            boolean[] zArr = new boolean[length];
                            while (i6 < length) {
                                zArr[i6] = jSONArray.optBoolean(i6);
                                i6++;
                            }
                            bundle2.putBooleanArray(next, zArr);
                        } else {
                            k.h("JSONArray with unsupported type " + obj.getClass().getCanonicalName() + " for key:" + next);
                        }
                    }
                } else if (opt instanceof JSONObject) {
                    bundle2.putBundle(next, c0((JSONObject) opt));
                } else {
                    k.h("Unsupported type for key:".concat(String.valueOf(next)));
                }
            }
        }
        return bundle2;
    }

    public static void d0(Parcel parcel, int i6) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i6 - 4);
        parcel.writeInt(dataPosition - i6);
        parcel.setDataPosition(dataPosition);
    }

    public static f4.e e(Callable callable) {
        try {
            Object call = callable.call();
            AbstractC1894a.a(call, "Scheduler Callable result can't be null");
            return (f4.e) call;
        } catch (Throwable th) {
            throw AbstractC2097b.a(th);
        }
    }

    public static List e0(JSONArray jSONArray, ArrayList arrayList) {
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (jSONArray != null) {
            for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                arrayList.add(jSONArray.getString(i6));
            }
        }
        return arrayList;
    }

    public static int f(Context context, String str) {
        if (str != null) {
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
                if (new z(context).a()) {
                    return 0;
                }
                return -1;
            }
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        throw new NullPointerException("permission must be non-null");
    }

    public static void f0(Parcel parcel, int i6, int i7) {
        parcel.writeInt(i6 | (i7 << 16));
    }

    public static int g(int i6, int i7, int i8) {
        return Math.max(i7, Math.min(i8, i6));
    }

    public static ArrayList g0(JsonReader jsonReader) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(jsonReader.nextString());
        }
        jsonReader.endArray();
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void h(Drawable drawable) {
        DrawableContainer.DrawableContainerState drawableContainerState;
        if (Build.VERSION.SDK_INT >= 23) {
            drawable.clearColorFilter();
            return;
        }
        drawable.clearColorFilter();
        if (drawable instanceof InsetDrawable) {
            h(((InsetDrawable) drawable).getDrawable());
            return;
        }
        if (drawable instanceof I.c) {
            h(((I.d) ((I.c) drawable)).f1521p);
            return;
        }
        if ((drawable instanceof DrawableContainer) && (drawableContainerState = (DrawableContainer.DrawableContainerState) ((DrawableContainer) drawable).getConstantState()) != null) {
            int childCount = drawableContainerState.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                Drawable child = drawableContainerState.getChild(i6);
                if (child != null) {
                    h(child);
                }
            }
        }
    }

    public static JSONArray h0(JsonReader jsonReader) {
        JSONArray jSONArray = new JSONArray();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            JsonToken peek = jsonReader.peek();
            if (JsonToken.BEGIN_ARRAY.equals(peek)) {
                jSONArray.put(h0(jsonReader));
            } else if (JsonToken.BEGIN_OBJECT.equals(peek)) {
                jSONArray.put(j0(jsonReader));
            } else if (JsonToken.BOOLEAN.equals(peek)) {
                jSONArray.put(jsonReader.nextBoolean());
            } else if (JsonToken.NUMBER.equals(peek)) {
                jSONArray.put(jsonReader.nextDouble());
            } else if (JsonToken.STRING.equals(peek)) {
                jSONArray.put(jsonReader.nextString());
            } else {
                throw new IllegalStateException("unexpected json token: ".concat(String.valueOf(peek)));
            }
        }
        jsonReader.endArray();
        return jSONArray;
    }

    public static n i(JSONObject jSONObject) {
        n nVar = new n();
        nVar.f2565b = jSONObject.optString("activeThemeId", "");
        String str = "sunset_liquid";
        String optString = jSONObject.optString("wallpaperPresetId", "sunset_liquid");
        if (!TextUtils.isEmpty(optString)) {
            str = optString;
        }
        nVar.f2566c = str;
        nVar.f2567d = null;
        nVar.e = true;
        nVar.f2568f = g(jSONObject.optInt("iconStyle", 1), 0, 3);
        nVar.g = jSONObject.optBoolean("darkModeAuto", false);
        nVar.f2569h = jSONObject.optInt("tintColor", -10508056);
        nVar.f2570i = g(jSONObject.optInt("tintHuePos", 148), 0, 256);
        nVar.f2571j = g(jSONObject.optInt("tintSatPos", 88), 0, 255);
        nVar.f2572k = g(jSONObject.optInt("blurPercent", 70), 0, 100);
        nVar.f2573l = g(jSONObject.optInt("cornerRadiusPercent", 45), 0, 100);
        nVar.f2574m = jSONObject.optInt("glassOverlayColor", -1) | (-16777216);
        nVar.f2575n = g(jSONObject.optInt("glassOverlayAlphaPercent", 0), 0, 100);
        nVar.f2576o = g(jSONObject.optInt("iconSeasonalOverlay", 0), 0, 8);
        nVar.f2577p = g(jSONObject.optInt("iconSizePercent", 100), 80, 130);
        nVar.f2578q = jSONObject.optBoolean("showLabels", true);
        nVar.f2579r = g(jSONObject.optInt("labelSizePercent", 100), 80, 120);
        nVar.f2580s = jSONObject.optBoolean("labelColorAuto", true);
        nVar.f2581t = jSONObject.optInt("labelColor", -1) | (-16777216);
        int g5 = g(jSONObject.optInt("glassStyle", 0), 0, 2);
        nVar.f2582u = g5;
        if (g5 != 0 && nVar.f2568f == 3) {
            nVar.f2568f = 1;
        }
        nVar.f2583v = g(jSONObject.optInt("blurStrengthPercent", 0), 0, 100);
        nVar.f2584w = g(jSONObject.optInt("refractionHeightPercent", 50), 0, 100);
        nVar.f2585x = g(jSONObject.optInt("refractionPercent", 62), 0, 100);
        nVar.f2586y = g(jSONObject.optInt("highlightAngleDeg", 45), 0, 360);
        nVar.f2587z = jSONObject.optBoolean("highlightAngleAutoSensor", false);
        int i6 = 5;
        if (jSONObject.optInt("gridRows", 5) == 6) {
            i6 = 6;
        }
        nVar.f2560A = i6;
        nVar.f2561B = g(jSONObject.optInt("dockStyle", 0), 0, 2);
        nVar.f2562C = jSONObject.optBoolean("appsLibraryEnabled", true);
        nVar.f2563D = jSONObject.optBoolean("widgetsPageEnabled", true);
        return nVar;
    }

    public static JSONObject i0(String str, JSONObject jSONObject) {
        try {
            return jSONObject.getJSONObject(str);
        } catch (JSONException unused) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put(str, jSONObject2);
            return jSONObject2;
        }
    }

    public static void j(Canvas canvas, Drawable drawable, int i6, int i7) {
        AdaptiveIconDrawable h6 = p.h(drawable);
        float f6 = i6;
        float f7 = i7;
        Path e4 = com.luutinhit.launcher6.ioslauncher.j.e(f6, f7);
        canvas.save();
        if (!e4.isEmpty()) {
            canvas.clipPath(e4);
        }
        int round = Math.round(f6 * 0.25f);
        int round2 = Math.round(f7 * 0.25f);
        Drawable i8 = p.i(h6);
        Drawable C2 = p.C(h6);
        if (i8 == null || ((i8 instanceof ColorDrawable) && Color.alpha(((ColorDrawable) i8).getColor()) == 0)) {
            canvas.drawColor(-1);
        }
        if (i8 != null) {
            Rect rect = new Rect(i8.getBounds());
            i8.setBounds(-round, -round2, i6 + round, i7 + round2);
            i8.draw(canvas);
            i8.setBounds(rect);
        }
        if (C2 != null) {
            Rect rect2 = new Rect(C2.getBounds());
            C2.setBounds(-round, -round2, i6 + round, i7 + round2);
            C2.draw(canvas);
            C2.setBounds(rect2);
        }
        canvas.restore();
    }

    public static JSONObject j0(JsonReader jsonReader) {
        JSONObject jSONObject = new JSONObject();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            JsonToken peek = jsonReader.peek();
            if (JsonToken.BEGIN_ARRAY.equals(peek)) {
                jSONObject.put(nextName, h0(jsonReader));
            } else if (JsonToken.BEGIN_OBJECT.equals(peek)) {
                jSONObject.put(nextName, j0(jsonReader));
            } else if (JsonToken.BOOLEAN.equals(peek)) {
                jSONObject.put(nextName, jsonReader.nextBoolean());
            } else if (JsonToken.NUMBER.equals(peek)) {
                jSONObject.put(nextName, jsonReader.nextDouble());
            } else if (JsonToken.STRING.equals(peek)) {
                jSONObject.put(nextName, jsonReader.nextString());
            } else {
                throw new IllegalStateException("unexpected json token: ".concat(String.valueOf(peek)));
            }
        }
        jsonReader.endObject();
        return jSONObject;
    }

    public static void k(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(i.class.getClassLoader());
        }
    }

    public static void k0(JsonWriter jsonWriter, JSONArray jSONArray) {
        try {
            jsonWriter.beginArray();
            for (int i6 = 0; i6 < jSONArray.length(); i6++) {
                Object obj = jSONArray.get(i6);
                if (obj instanceof String) {
                    jsonWriter.value((String) obj);
                } else if (obj instanceof Number) {
                    jsonWriter.value((Number) obj);
                } else if (obj instanceof Boolean) {
                    jsonWriter.value(((Boolean) obj).booleanValue());
                } else if (obj instanceof JSONObject) {
                    l0(jsonWriter, (JSONObject) obj);
                } else if (obj instanceof JSONArray) {
                    k0(jsonWriter, (JSONArray) obj);
                } else {
                    throw new JSONException("unable to write field: " + String.valueOf(obj));
                }
            }
            jsonWriter.endArray();
        } catch (JSONException e4) {
            throw new IOException(e4);
        }
    }

    public static int l(Context context, int i6) {
        if (Build.VERSION.SDK_INT >= 23) {
            return D.c.d(context, i6);
        }
        return context.getResources().getColor(i6);
    }

    public static void l0(JsonWriter jsonWriter, JSONObject jSONObject) {
        try {
            jsonWriter.beginObject();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = jSONObject.get(next);
                if (obj instanceof String) {
                    jsonWriter.name(next).value((String) obj);
                } else if (obj instanceof Number) {
                    jsonWriter.name(next).value((Number) obj);
                } else if (obj instanceof Boolean) {
                    jsonWriter.name(next).value(((Boolean) obj).booleanValue());
                } else if (obj instanceof JSONObject) {
                    l0(jsonWriter.name(next), (JSONObject) obj);
                } else if (obj instanceof JSONArray) {
                    k0(jsonWriter.name(next), (JSONArray) obj);
                } else {
                    throw new JSONException("unable to write field: " + String.valueOf(obj));
                }
            }
            jsonWriter.endObject();
        } catch (JSONException e4) {
            throw new IOException(e4);
        }
    }

    public static float m(int i6, String[] strArr) {
        float parseFloat = Float.parseFloat(strArr[i6]);
        if (parseFloat >= 0.0f && parseFloat <= 1.0f) {
            return parseFloat;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + parseFloat);
    }

    public static String m0(Cq cq) {
        if (cq != null) {
            StringWriter stringWriter = new StringWriter();
            try {
                JsonWriter jsonWriter = new JsonWriter(stringWriter);
                o0(jsonWriter, cq);
                jsonWriter.close();
                return stringWriter.toString();
            } catch (IOException unused) {
                k.f();
                return null;
            }
        }
        return null;
    }

    public static Drawable n(Context context, Context context2, int i6, Resources.Theme theme) {
        try {
            if (g) {
                return u(context2, i6, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e4) {
            if (!context.getPackageName().equals(context2.getPackageName())) {
                return context2.getDrawable(i6);
            }
            throw e4;
        } catch (NoClassDefFoundError unused2) {
            g = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        Resources resources = context2.getResources();
        ThreadLocal threadLocal = G.n.f1239a;
        return resources.getDrawable(i6, theme);
    }

    public static JSONObject n0(JSONObject jSONObject, String[] strArr) {
        for (int i6 = 0; i6 < strArr.length - 1; i6 = 1) {
            if (jSONObject == null) {
                return null;
            }
            jSONObject = jSONObject.optJSONObject(strArr[0]);
        }
        return jSONObject;
    }

    public static ArrayList o(PackageManager packageManager, String str) {
        Intent intent;
        ArrayList arrayList = new ArrayList();
        if (str.equals("android.intent.action.GET_CONTENT")) {
            intent = new Intent(str);
        } else {
            intent = new Intent(str, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        }
        intent.setType("image/*");
        if (f3.g) {
            arrayList.add(intent);
            return arrayList;
        }
        int i6 = 0;
        for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent, 0)) {
            Intent intent2 = new Intent(intent);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
            intent2.setPackage(resolveInfo.activityInfo.packageName);
            arrayList.add(intent2);
        }
        int size = arrayList.size();
        while (true) {
            if (i6 >= size) {
                break;
            }
            Object obj = arrayList.get(i6);
            i6++;
            Intent intent3 = (Intent) obj;
            if (intent3.getComponent().getClassName().equals("com.android.documentsui.DocumentsActivity")) {
                arrayList.remove(intent3);
                break;
            }
        }
        return arrayList;
    }

    public static void o0(JsonWriter jsonWriter, Object obj) {
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return;
        }
        if (obj instanceof Boolean) {
            jsonWriter.value(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof String) {
            jsonWriter.value((String) obj);
            return;
        }
        if (obj instanceof Cq) {
            l0(jsonWriter, ((Cq) obj).f7562d);
            return;
        }
        if (obj instanceof Map) {
            jsonWriter.beginObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                if (key instanceof String) {
                    o0(jsonWriter.name((String) key), entry.getValue());
                }
            }
            jsonWriter.endObject();
            return;
        }
        if (obj instanceof List) {
            jsonWriter.beginArray();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                o0(jsonWriter, it.next());
            }
            jsonWriter.endArray();
            return;
        }
        jsonWriter.nullValue();
    }

    public static int p(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 23) {
            return D.c.f(drawable);
        }
        if (!f4774f) {
            try {
                Method declaredMethod = Drawable.class.getDeclaredMethod("getLayoutDirection", null);
                e = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f4774f = true;
        }
        Method method = e;
        if (method != null) {
            try {
                return ((Integer) method.invoke(drawable, null)).intValue();
            } catch (Exception unused2) {
                e = null;
                return 0;
            }
        }
        return 0;
    }

    public static boolean q(String str, String str2) {
        if (str.startsWith(str2.concat("(")) && str.endsWith(")")) {
            return true;
        }
        return false;
    }

    public static boolean r() {
        if (Build.VERSION.SDK_INT >= 29) {
            return A0.a.a();
        }
        try {
            if (f4771b == null) {
                f4770a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f4771b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f4771b.invoke(null, Long.valueOf(f4770a))).booleanValue();
        } catch (Exception e4) {
            if (!(e4 instanceof InvocationTargetException)) {
                return false;
            }
            Throwable cause = e4.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static boolean s(Activity activity) {
        int checkSelfPermission;
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                String[] strArr = activity.getPackageManager().getPackageInfo(activity.getPackageName(), 4096).requestedPermissions;
                if (strArr != null && strArr.length > 0) {
                    int length = strArr.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length) {
                            break;
                        }
                        if (strArr[i6].equalsIgnoreCase("android.permission.CAMERA")) {
                            checkSelfPermission = activity.checkSelfPermission("android.permission.CAMERA");
                            if (checkSelfPermission != 0) {
                                return true;
                            }
                        } else {
                            i6++;
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return false;
    }

    public static boolean t(CropImageActivity cropImageActivity, Uri uri) {
        int checkSelfPermission;
        if (Build.VERSION.SDK_INT >= 23) {
            checkSelfPermission = cropImageActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE");
            if (checkSelfPermission != 0) {
                try {
                    InputStream openInputStream = cropImageActivity.getContentResolver().openInputStream(uri);
                    if (openInputStream != null) {
                        openInputStream.close();
                        return false;
                    }
                    return false;
                } catch (Exception unused) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [k.c, android.content.ContextWrapper] */
    public static Drawable u(Context context, int i6, Resources.Theme theme) {
        if (theme != null) {
            ?? contextWrapper = new ContextWrapper(context);
            contextWrapper.f21898b = theme;
            contextWrapper.a(theme.getResources().getConfiguration());
            context = contextWrapper;
        }
        return c2.a.q(context, i6);
    }

    public static String v(Context context) {
        String str = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (com.bumptech.glide.e.e(context, str) != 0) {
            if (Build.VERSION.SDK_INT >= 29) {
                str = B.a.i(context) + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
                if (com.bumptech.glide.e.e(context, str) == 0) {
                    return str;
                }
            }
            throw new RuntimeException(AbstractC1854a.o("Permission ", str, " is required by your application to receive broadcasts, please add it to your manifest"));
        }
        return str;
    }

    public static void w(Throwable th) {
        C0075h c0075h = f4775h;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!(th instanceof C1838c) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof C1837b)) {
            th = new IllegalStateException("The exception could not be delivered to the consumer because it has already canceled/disposed the flow or the exception has nowhere to go to begin with. Further reading: https://github.com/ReactiveX/RxJava/wiki/What's-different-in-2.0#error-handling | " + th, th);
        }
        if (c0075h != null) {
            try {
                c0075h.f(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th2);
            }
        }
        th.printStackTrace();
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    public static void z(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                throw new RuntimeException("Expected instanceof GlideModule, but found: " + cls.getDeclaredConstructor(null).newInstance(null));
            } catch (IllegalAccessException e4) {
                Q(cls, e4);
                throw null;
            } catch (InstantiationException e6) {
                Q(cls, e6);
                throw null;
            } catch (NoSuchMethodException e7) {
                Q(cls, e7);
                throw null;
            } catch (InvocationTargetException e8) {
                Q(cls, e8);
                throw null;
            }
        } catch (ClassNotFoundException e9) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e9);
        }
    }

    public C1964a M(InterfaceC1844b interfaceC1844b, InterfaceC1844b interfaceC1844b2) {
        C1964a c1964a = new C1964a(interfaceC1844b, interfaceC1844b2, 1);
        N(c1964a);
        return c1964a;
    }

    public void N(f4.f fVar) {
        try {
            O(fVar);
        } catch (NullPointerException e4) {
            throw e4;
        } catch (Throwable th) {
            throw Up.h(th, "subscribeActual failed", th);
        }
    }

    public abstract void O(f4.f fVar);

    public C2019b P(f4.e eVar) {
        AbstractC1894a.a(eVar, "scheduler is null");
        return new C2019b(this, eVar, 1);
    }

    public U1.c c(Context context, Looper looper, A1.p pVar, Object obj, U1.g gVar, U1.h hVar) {
        return d(context, looper, pVar, obj, (o) gVar, (o) hVar);
    }

    public U1.c d(Context context, Looper looper, A1.p pVar, Object obj, o oVar, o oVar2) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }

    public abstract void x(int i6);

    public abstract void y(Typeface typeface, boolean z5);
}
