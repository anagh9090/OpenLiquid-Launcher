package com.google.android.gms.ads.internal.util;

import B1.C0035p;
import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebSettings;
import com.google.android.gms.internal.ads.AbstractC1173rc;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.AbstractC1379w5;
import com.google.android.gms.internal.ads.At;
import com.google.android.gms.internal.ads.Bq;
import com.google.android.gms.internal.ads.C1161r7;
import com.google.android.gms.internal.ads.C1454xt;
import com.google.android.gms.internal.ads.C1539zq;
import com.google.android.gms.internal.ads.C7;
import com.google.android.gms.internal.ads.Cl;
import com.google.android.gms.internal.ads.FC;
import com.google.android.gms.internal.ads.InterfaceC0306Ie;
import com.google.android.gms.internal.ads.Jt;
import com.google.android.gms.internal.ads.Kt;
import com.google.android.gms.internal.ads.SharedPreferencesOnSharedPreferenceChangeListenerC1249t7;
import com.google.android.gms.internal.ads.Tk;
import com.google.android.gms.internal.ads.Up;
import com.google.android.gms.internal.ads.Xs;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: l, reason: collision with root package name */
    public static final F f6997l = new Xs(Looper.getMainLooper(), 0);
    public String g;

    /* renamed from: h, reason: collision with root package name */
    public volatile String f7003h;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f6998a = new AtomicReference(null);

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f6999b = new AtomicReference(null);

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReference f7000c = new AtomicReference(new Bundle());

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f7001d = new AtomicBoolean();
    public boolean e = true;

    /* renamed from: f, reason: collision with root package name */
    public final Object f7002f = new Object();

    /* renamed from: i, reason: collision with root package name */
    public boolean f7004i = false;

    /* renamed from: j, reason: collision with root package name */
    public boolean f7005j = false;

    /* renamed from: k, reason: collision with root package name */
    public final ExecutorService f7006k = Executors.newSingleThreadExecutor();

    /* JADX WARN: Type inference failed for: r0v11, types: [com.google.android.gms.internal.ads.C7, java.lang.Object] */
    public static int B(Context context, Uri uri) {
        int i6;
        String g;
        if (context == null) {
            E.k("Trying to open chrome custom tab on a null context");
            return 3;
        }
        if (!(context instanceof Activity)) {
            E.k("Chrome Custom Tabs can only work with Activity context.");
            i6 = 2;
        } else {
            i6 = 0;
        }
        C1161r7 c1161r7 = AbstractC1293u7.f14575c4;
        B1.r rVar = B1.r.f441d;
        Boolean bool = (Boolean) rVar.f444c.a(c1161r7);
        C1161r7 c1161r72 = AbstractC1293u7.f14582d4;
        SharedPreferencesOnSharedPreferenceChangeListenerC1249t7 sharedPreferencesOnSharedPreferenceChangeListenerC1249t7 = rVar.f444c;
        if (true == bool.equals(sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72))) {
            i6 = 9;
        }
        if (i6 != 0) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            context.startActivity(intent);
            return i6;
        }
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r7)).booleanValue()) {
            ?? obj = new Object();
            obj.f7445d = new g2.e((C7) obj, context, uri);
            Activity activity = (Activity) context;
            if (obj.f7443b == null && (g = At.g(activity)) != null) {
                FC fc = new FC(obj);
                obj.f7444c = fc;
                fc.f8157a = activity.getApplicationContext();
                Intent intent2 = new Intent("android.support.customtabs.action.CustomTabsService");
                if (!TextUtils.isEmpty(g)) {
                    intent2.setPackage(g);
                }
                activity.bindService(intent2, fc, 33);
            }
        }
        if (((Boolean) sharedPreferencesOnSharedPreferenceChangeListenerC1249t7.a(c1161r72)).booleanValue()) {
            Intent intent3 = new Intent("android.intent.action.VIEW");
            if (!intent3.hasExtra("android.support.customtabs.extra.SESSION")) {
                Bundle bundle = new Bundle();
                bundle.putBinder("android.support.customtabs.extra.SESSION", null);
                intent3.putExtras(bundle);
            }
            intent3.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
            intent3.putExtras(new Bundle());
            intent3.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
            intent3.setPackage(At.g(context));
            intent3.setData(uri);
            context.startActivity(intent3, null);
            return 5;
        }
        return 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0016 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean C(View view) {
        Activity activity;
        View rootView = view.getRootView();
        WindowManager.LayoutParams layoutParams = null;
        if (rootView != null) {
            Context context = rootView.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
                if (activity != null) {
                    return false;
                }
                Window window = activity.getWindow();
                if (window != null) {
                    layoutParams = window.getAttributes();
                }
                if (layoutParams == null || (layoutParams.flags & 524288) == 0) {
                    return false;
                }
                return true;
            }
        }
        activity = null;
        if (activity != null) {
        }
    }

    public static final void D(Context context, Intent intent) {
        Bundle bundle;
        if (intent == null) {
            return;
        }
        if (intent.getExtras() != null) {
            bundle = intent.getExtras();
        } else {
            bundle = new Bundle();
        }
        bundle.putBinder("android.support.customtabs.extra.SESSION", null);
        bundle.putString("com.android.browser.application_id", context.getPackageName());
        intent.putExtras(bundle);
    }

    public static final String E(Context context) {
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        return s(r(context));
    }

    public static final String F() {
        StringBuilder sb = new StringBuilder(256);
        sb.append("Mozilla/5.0 (Linux; U; Android");
        String str = Build.VERSION.RELEASE;
        if (str != null) {
            sb.append(" ");
            sb.append(str);
        }
        sb.append("; ");
        sb.append(Locale.getDefault());
        String str2 = Build.DEVICE;
        if (str2 != null) {
            sb.append("; ");
            sb.append(str2);
            String str3 = Build.DISPLAY;
            if (str3 != null) {
                sb.append(" Build/");
                sb.append(str3);
            }
        }
        sb.append(") AppleWebKit/533 Version/4.0 Safari/533");
        return sb.toString();
    }

    public static final String G() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        if (str2.startsWith(str)) {
            return str2;
        }
        return Up.o(str, " ", str2);
    }

    public static final HashMap H(String str) {
        HashMap hashMap = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                HashSet hashSet = new HashSet();
                JSONArray optJSONArray = jSONObject.optJSONArray(next);
                if (optJSONArray != null) {
                    for (int i6 = 0; i6 < optJSONArray.length(); i6++) {
                        String optString = optJSONArray.optString(i6);
                        if (optString != null) {
                            hashSet.add(optString);
                        }
                    }
                    hashMap.put(next, hashSet);
                }
            }
            return hashMap;
        } catch (JSONException e) {
            A1.r.f67A.g.i("AdUtil.getMapOfFileNamesToKeysFromJsonString", e);
            return hashMap;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.view.ViewParent] */
    public static final long I(View view) {
        float f6;
        float f7 = Float.MAX_VALUE;
        do {
            f6 = 0.0f;
            if (!(view instanceof View)) {
                break;
            }
            View view2 = (View) view;
            f7 = Math.min(f7, view2.getAlpha());
            view = view2.getParent();
        } while (f7 > 0.0f);
        if (f7 >= 0.0f) {
            f6 = f7;
        }
        return Math.round(f6 * 100.0f);
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.google.android.gms.internal.ads.w5, com.google.android.gms.ads.internal.util.v] */
    public static final v J(Context context) {
        try {
            Object newInstance = context.getClassLoader().loadClass("com.google.android.gms.ads.internal.util.WorkManagerUtil").getDeclaredConstructor(null).newInstance(null);
            if (!(newInstance instanceof IBinder)) {
                E1.k.e("Instantiated WorkManagerUtil not instance of IBinder.");
                return null;
            }
            IBinder iBinder = (IBinder) newInstance;
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
            if (queryLocalInterface instanceof v) {
                return (v) queryLocalInterface;
            }
            return new AbstractC1379w5(iBinder, "com.google.android.gms.ads.internal.util.IWorkManagerUtil", 0);
        } catch (Exception e) {
            A1.r.f67A.g.i("Failed to instantiate WorkManagerUtil", e);
            return null;
        }
    }

    public static final boolean a(Context context, String str) {
        int i6 = AbstractC1173rc.f13958a;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        if (c2.b.a(context).f1829l.getPackageManager().checkPermission(str, context.getPackageName()) == 0) {
            return true;
        }
        return false;
    }

    public static final boolean b(Context context) {
        boolean z5;
        try {
            if (a2.b.g == null) {
                if (a2.b.f() && context.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE")) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                a2.b.g = Boolean.valueOf(z5);
            }
            return a2.b.g.booleanValue();
        } catch (NoSuchMethodError unused) {
            return false;
        }
    }

    public static final boolean c(String str) {
        if (E1.j.c()) {
            C1161r7 c1161r7 = AbstractC1293u7.f14685v4;
            B1.r rVar = B1.r.f441d;
            if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
                String str2 = (String) rVar.f444c.a(AbstractC1293u7.f14695x4);
                if (!str2.isEmpty()) {
                    for (String str3 : str2.split(";")) {
                        if (str3.equals(str)) {
                            break;
                        }
                    }
                }
                String str4 = (String) B1.r.f441d.f444c.a(AbstractC1293u7.f14690w4);
                if (!str4.isEmpty()) {
                    for (String str5 : str4.split(";")) {
                        if (str5.equals(str)) {
                            return true;
                        }
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean d(Context context) {
        try {
            context.getClassLoader().loadClass("com.google.android.gms.ads.internal.ClientApi");
            return false;
        } catch (ClassNotFoundException unused) {
            return true;
        } catch (Throwable th) {
            E1.k.f();
            A1.r.f67A.g.i("AdUtil.isLiteSdk", th);
            return false;
        }
    }

    public static final boolean e(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        PowerManager powerManager;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (activityManager == null || keyguardManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (Process.myPid() == runningAppProcessInfo.pid) {
                    if (runningAppProcessInfo.importance == 100 && !keyguardManager.inKeyguardRestrictedInputMode() && (powerManager = (PowerManager) context.getSystemService("power")) != null) {
                        if (powerManager.isScreenOn()) {
                            return false;
                        }
                        return true;
                    }
                    return true;
                }
            }
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    public static final boolean f(Context context) {
        try {
            Bundle r5 = r(context);
            String string = r5.getString("com.google.android.gms.ads.INTEGRATION_MANAGER");
            if (TextUtils.isEmpty(s(r5))) {
                if (!TextUtils.isEmpty(string)) {
                    return true;
                }
            }
        } catch (RemoteException unused) {
        }
        return false;
    }

    public static final boolean g(Context context) {
        Window window;
        if ((context instanceof Activity) && (window = ((Activity) context).getWindow()) != null && window.getDecorView() != null) {
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            window.getDecorView().getGlobalVisibleRect(rect, null);
            window.getDecorView().getWindowVisibleDisplayFrame(rect2);
            if (rect.bottom != 0 && rect2.bottom != 0 && rect.top == rect2.top) {
                return true;
            }
        }
        return false;
    }

    public static final void h(int i6, View view) {
        String str;
        int i7;
        int i8;
        int i9;
        String str2;
        C1539zq q5;
        Bq i02;
        View view2 = view;
        int[] iArr = new int[2];
        Rect rect = new Rect();
        try {
            String packageName = view2.getContext().getPackageName();
            if (view2 instanceof Tk) {
                view2 = ((Tk) view2).getChildAt(0);
            }
            if (view2 instanceof J1.e) {
                str = "NATIVE";
                i7 = 1;
            } else {
                str = "UNKNOWN";
                i7 = 0;
            }
            if (view2.getLocalVisibleRect(rect)) {
                i9 = rect.width();
                i8 = rect.height();
            } else {
                i8 = 0;
                i9 = 0;
            }
            J j6 = A1.r.f67A.f70c;
            long I5 = I(view2);
            view2.getLocationOnScreen(iArr);
            int i10 = iArr[0];
            int i11 = iArr[1];
            String str3 = "none";
            if (!(view2 instanceof InterfaceC0306Ie) || (i02 = ((InterfaceC0306Ie) view2).i0()) == null) {
                str2 = "none";
            } else {
                str2 = i02.f7398b;
                view2.setContentDescription(str2 + ":" + view2.hashCode());
            }
            if ((view2 instanceof InterfaceC0306Ie) && (q5 = ((InterfaceC0306Ie) view2).q()) != null) {
                str = C1539zq.a(q5.f15945b);
                i7 = q5.e;
                str3 = q5.f15921E;
            }
            Locale locale = Locale.US;
            E1.k.g("<Ad hashCode=" + view2.hashCode() + ", package=" + packageName + ", adNetCls=" + str3 + ", gwsQueryId=" + str2 + ", format=" + str + ", impType=" + i7 + ", class=" + view2.getClass().getName() + ", x=" + i10 + ", y=" + i11 + ", width=" + view2.getWidth() + ", height=" + view2.getHeight() + ", vWidth=" + i9 + ", vHeight=" + i8 + ", alpha=" + I5 + ", state=" + Integer.toString(i6, 2) + ">");
        } catch (Exception unused) {
            E1.k.f();
        }
    }

    public static final AlertDialog.Builder i(Context context) {
        com.bumptech.glide.manager.e eVar = A1.r.f67A.e;
        return new AlertDialog.Builder(context, R.style.Theme.Material.Dialog.Alert);
    }

    public static final void j(Context context, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            new w(context, str, (String) obj).e();
        }
    }

    public static final int k(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            E1.k.h("Could not parse value:".concat(e.toString()));
            return 0;
        }
    }

    public static final HashMap l(Uri uri) {
        if (uri == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            if (!TextUtils.isEmpty(str)) {
                hashMap.put(str, uri.getQueryParameter(str));
            }
        }
        return hashMap;
    }

    public static final int[] m(Activity activity) {
        View findViewById;
        Window window = activity.getWindow();
        if (window != null && (findViewById = window.findViewById(R.id.content)) != null) {
            return new int[]{findViewById.getWidth(), findViewById.getHeight()};
        }
        return new int[]{0, 0};
    }

    public static final int[] n(Activity activity) {
        int[] iArr;
        View findViewById;
        Window window = activity.getWindow();
        if (window != null && (findViewById = window.findViewById(R.id.content)) != null) {
            iArr = new int[]{findViewById.getTop(), findViewById.getBottom()};
        } else {
            iArr = new int[]{0, 0};
        }
        C0035p c0035p = C0035p.f435f;
        return new int[]{c0035p.f436a.e(activity, iArr[0]), c0035p.f436a.e(activity, iArr[1])};
    }

    public static final boolean o(View view, PowerManager powerManager, KeyguardManager keyguardManager) {
        boolean z5;
        if (A1.r.f67A.f70c.e || keyguardManager == null || !keyguardManager.inKeyguardRestrictedInputMode() || C(view)) {
            z5 = true;
        } else {
            z5 = false;
        }
        long I5 = I(view);
        if (view.getVisibility() == 0 && view.isShown() && ((powerManager == null || powerManager.isScreenOn()) && z5)) {
            C1161r7 c1161r7 = AbstractC1293u7.f14572c1;
            B1.r rVar = B1.r.f441d;
            if (!((Boolean) rVar.f444c.a(c1161r7)).booleanValue() || view.getLocalVisibleRect(new Rect()) || view.getGlobalVisibleRect(new Rect())) {
                C1161r7 c1161r72 = AbstractC1293u7.F9;
                if (!((Boolean) rVar.f444c.a(c1161r72)).booleanValue() || I5 >= ((Integer) r6.a(AbstractC1293u7.H9)).intValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void p(Context context, Intent intent) {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Z9)).booleanValue()) {
            try {
                try {
                    context.startActivity(intent);
                    return;
                } catch (Throwable unused) {
                    intent.addFlags(268435456);
                    context.startActivity(intent);
                    return;
                }
            } catch (SecurityException e) {
                E1.k.j(5);
                A1.r.f67A.g.i("AdUtil.startActivityWithUnknownContext", e);
                return;
            }
        }
        try {
            context.startActivity(intent);
        } catch (Throwable unused2) {
            intent.addFlags(268435456);
            context.startActivity(intent);
        }
    }

    public static final void q(Context context, Uri uri) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            Bundle bundle = new Bundle();
            intent.putExtras(bundle);
            D(context, intent);
            bundle.putString("com.android.browser.application_id", context.getPackageName());
            context.startActivity(intent);
            E1.k.d("Opening " + uri.toString() + " in a new browser.");
        } catch (ActivityNotFoundException unused) {
            E1.k.f();
        }
    }

    public static Bundle r(Context context) {
        try {
            return c2.b.a(context).b(128, context.getPackageName()).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            E.l();
            return null;
        }
    }

    public static String s(Bundle bundle) {
        if (bundle != null) {
            String string = bundle.getString("com.google.android.gms.ads.APPLICATION_ID");
            if (!TextUtils.isEmpty(string)) {
                if (string.matches("^ca-app-pub-[0-9]{16}~[0-9]{10}$") || string.matches("^/\\d+~.+$")) {
                    return string;
                }
                return "";
            }
            return "";
        }
        return "";
    }

    public static int t(int i6) {
        if (i6 >= 5000) {
            return i6;
        }
        if (i6 > 0) {
            E1.k.h("HTTP timeout too low: " + i6 + " milliseconds. Reverting to default timeout: 60000 milliseconds.");
            return 60000;
        }
        return 60000;
    }

    public static boolean u(String str, AtomicReference atomicReference, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Pattern pattern = (Pattern) atomicReference.get();
            if (pattern == null || !str2.equals(pattern.pattern())) {
                pattern = Pattern.compile(str2);
                atomicReference.set(pattern);
            }
            return pattern.matcher(str).matches();
        } catch (PatternSyntaxException unused) {
            return false;
        }
    }

    public static final String v(Context context, String str) {
        String str2;
        if (str != null) {
            try {
                if (E1.g.f1067m == null) {
                    E1.g.f1067m = new E1.g();
                }
                E1.g gVar = E1.g.f1067m;
                if (TextUtils.isEmpty(gVar.f1069l)) {
                    gVar.f1069l = (String) com.bumptech.glide.d.l0(context, new K1.p(1, T1.i.a(context), context));
                }
                str2 = gVar.f1069l;
            } catch (Exception unused) {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = WebSettings.getDefaultUserAgent(context);
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = F();
            }
            String o5 = Up.o(str2, " (Mobile; ", str);
            try {
                if (c2.b.a(context).f()) {
                    o5 = o5 + ";aia";
                }
            } catch (Exception e) {
                A1.r.f67A.g.i("AdUtil.getUserAgent", e);
            }
            return o5.concat(")");
        }
        return F();
    }

    public static ArrayList x() {
        C1161r7 c1161r7 = AbstractC1293u7.f14557a;
        ArrayList z5 = B1.r.f441d.f442a.z();
        ArrayList arrayList = new ArrayList();
        int size = z5.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = z5.get(i6);
            i6++;
            String str = (String) obj;
            Cl q5 = Cl.q(new C1454xt(','));
            str.getClass();
            Iterator m5 = ((Kt) q5.f7545l).m(q5, str);
            while (true) {
                Jt jt = (Jt) m5;
                if (jt.hasNext()) {
                    try {
                        arrayList.add(Long.valueOf((String) jt.next()));
                    } catch (NumberFormatException unused) {
                        E.k("Experiment ID is not a number");
                    }
                }
            }
        }
        return arrayList;
    }

    public final void A(Context context) {
        if (this.f7004i) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        AbstractC1293u7.a(context);
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Y9)).booleanValue() && Build.VERSION.SDK_INT >= 33) {
            context.getApplicationContext().registerReceiver(new zzs(this), intentFilter, 4);
        } else {
            context.getApplicationContext().registerReceiver(new zzs(this), intentFilter);
        }
        this.f7004i = true;
    }

    public final String w(Context context, String str) {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.ma)).booleanValue()) {
            if (this.f7003h != null) {
                return this.f7003h;
            }
            this.f7003h = v(context, str);
            return this.f7003h;
        }
        synchronized (this.f7002f) {
            try {
                String str2 = this.g;
                if (str2 != null) {
                    return str2;
                }
                String v5 = v(context, str);
                this.g = v5;
                return v5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void y(Context context, String str, HttpURLConnection httpURLConnection, int i6) {
        int t5 = t(i6);
        E1.k.g("HTTP timeout: " + t5 + " milliseconds.");
        httpURLConnection.setConnectTimeout(t5);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setReadTimeout(t5);
        if (TextUtils.isEmpty(httpURLConnection.getRequestProperty("User-Agent"))) {
            httpURLConnection.setRequestProperty("User-Agent", w(context, str));
        }
        httpURLConnection.setUseCaches(false);
    }

    public final void z(Context context) {
        if (this.f7005j) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.ads.intent.DEBUG_LOGGING_ENABLEMENT_CHANGED");
        AbstractC1293u7.a(context);
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.Y9)).booleanValue() && Build.VERSION.SDK_INT >= 33) {
            context.getApplicationContext().registerReceiver(new BroadcastReceiver(), intentFilter, 4);
        } else {
            context.getApplicationContext().registerReceiver(new BroadcastReceiver(), intentFilter);
        }
        this.f7005j = true;
    }
}
