package com.luutinhit.launcher6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.HandlerThread;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes.dex */
public class InstallShortcutReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f17061a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static volatile boolean f17062b = true;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f17063c = false;

    public static C1568e1 a(Context context, Intent intent) {
        boolean z5;
        Parcelable parcelableExtra;
        C1568e1 c1568e1;
        Intent intent2;
        ResolveInfo resolveActivity;
        Parcelable parcelableExtra2 = intent.getParcelableExtra("android.intent.extra.shortcut.INTENT");
        if (parcelableExtra2 != null && !Intent.class.isInstance(parcelableExtra2)) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z5 || ((parcelableExtra = intent.getParcelableExtra("android.intent.extra.shortcut.ICON_RESOURCE")) != null && !Intent.ShortcutIconResource.class.isInstance(parcelableExtra))) {
            return null;
        }
        Parcelable parcelableExtra3 = intent.getParcelableExtra("android.intent.extra.shortcut.ICON");
        if ((parcelableExtra3 == null || Bitmap.class.isInstance(parcelableExtra3)) && (intent2 = (c1568e1 = new C1568e1(context, intent)).f18019d) != null && c1568e1.e != null) {
            if (f3.y(intent2)) {
                if (c1568e1.f18020f.equals(com.luutinhit.launcher6.compat.q.b()) && (resolveActivity = context.getPackageManager().resolveActivity(intent2, 0)) != null) {
                    return new C1568e1(new com.luutinhit.launcher6.compat.g(context, resolveActivity), context);
                }
            }
            return c1568e1;
        }
        return null;
    }

    public static C1568e1 b(Context context, String str) {
        com.luutinhit.launcher6.compat.f g;
        try {
            JSONObject jSONObject = (JSONObject) new JSONTokener(str).nextValue();
            Intent parseUri = Intent.parseUri(jSONObject.getString("intent.launch"), 0);
            if (jSONObject.optBoolean("isAppShortcut")) {
                com.luutinhit.launcher6.compat.q h6 = com.luutinhit.launcher6.compat.r.e(context).h(jSONObject.getLong("userHandle"));
                if (h6 == null || (g = com.luutinhit.launcher6.compat.j.c(context).g(parseUri, h6)) == null) {
                    return null;
                }
                return new C1568e1(g, context);
            }
            Intent intent = new Intent();
            intent.putExtra("android.intent.extra.shortcut.INTENT", parseUri);
            intent.putExtra("android.intent.extra.shortcut.NAME", jSONObject.getString("name"));
            String optString = jSONObject.optString("icon");
            String optString2 = jSONObject.optString("iconResource");
            String optString3 = jSONObject.optString("iconResourcePackage");
            if (optString != null && !optString.isEmpty()) {
                byte[] decode = Base64.decode(optString, 0);
                intent.putExtra("android.intent.extra.shortcut.ICON", BitmapFactory.decodeByteArray(decode, 0, decode.length));
            } else if (optString2 != null && !optString2.isEmpty()) {
                Intent.ShortcutIconResource shortcutIconResource = new Intent.ShortcutIconResource();
                shortcutIconResource.resourceName = optString2;
                shortcutIconResource.packageName = optString3;
                intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", shortcutIconResource);
            }
            return new C1568e1(context, intent);
        } catch (URISyntaxException e) {
            e = e;
            e.toString();
            return null;
        } catch (JSONException e4) {
            e = e4;
            e.toString();
            return null;
        }
    }

    public static void c(Context context) {
        ArrayList arrayList;
        boolean f6;
        SharedPreferences u4 = f3.u(context);
        synchronized (f17061a) {
            try {
                Set<String> stringSet = u4.getStringSet("apps_to_install", null);
                if (stringSet == null) {
                    arrayList = new ArrayList();
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<String> it = stringSet.iterator();
                    while (it.hasNext()) {
                        C1568e1 b2 = b(context, it.next());
                        if (b2 != null) {
                            arrayList2.add(b2);
                        }
                    }
                    u4.edit().putStringSet("apps_to_install", new HashSet()).apply();
                    arrayList = arrayList2;
                }
            } finally {
            }
        }
        f17062b = false;
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            ArrayList arrayList3 = new ArrayList();
            while (it2.hasNext()) {
                C1568e1 c1568e1 = (C1568e1) it2.next();
                Intent intent = c1568e1.f18019d;
                String str = intent.getPackage();
                if (str == null) {
                    if (intent.getComponent() == null) {
                        str = null;
                    } else {
                        str = intent.getComponent().getPackageName();
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    com.luutinhit.launcher6.compat.q b6 = com.luutinhit.launcher6.compat.q.b();
                    HandlerThread handlerThread = LauncherModel.f17119A;
                    Objects.toString(context);
                    Objects.toString(b6);
                    if (str == null) {
                        f6 = false;
                    } else {
                        f6 = com.luutinhit.launcher6.compat.j.c(context).f(str, b6);
                    }
                    if (!f6) {
                    }
                }
                arrayList3.add(c1568e1.b());
            }
            if (!arrayList3.isEmpty()) {
                T1.b().f17365a.b(context, arrayList3);
            }
        }
    }

    public static void d(Context context, HashSet hashSet, com.luutinhit.launcher6.compat.q qVar) {
        if (hashSet.isEmpty()) {
            return;
        }
        SharedPreferences u4 = f3.u(context);
        synchronized (f17061a) {
            try {
                Set<String> stringSet = u4.getStringSet("apps_to_install", null);
                if (stringSet != null) {
                    HashSet hashSet2 = new HashSet(stringSet);
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        C1568e1 b2 = b(context, (String) it.next());
                        if (b2 != null) {
                            Intent intent = b2.f18019d;
                            String str = intent.getPackage();
                            if (str == null) {
                                if (intent.getComponent() == null) {
                                    str = null;
                                } else {
                                    str = intent.getComponent().getPackageName();
                                }
                            }
                            if (hashSet.contains(str) && qVar.equals(b2.f18020f)) {
                            }
                        }
                        it.remove();
                    }
                    u4.edit().putStringSet("apps_to_install", hashSet2).apply();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C1568e1 a6;
        boolean z5;
        HashSet hashSet;
        if ("com.android.launcher.action.INSTALL_SHORTCUT".equals(intent.getAction()) && (a6 = a(context, intent)) != null) {
            boolean z6 = false;
            if (a6.f18016a != null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (!z5 && !w3.j0.p(context, a6.f18019d, null)) {
                a6.f18019d.toUri(0);
                return;
            }
            if (T1.b().f17365a.m() == null) {
                z6 = true;
            }
            SharedPreferences u4 = f3.u(context);
            synchronized (f17061a) {
                try {
                    f17062b = true;
                    String a7 = a6.a();
                    if (a7 != null) {
                        Set<String> stringSet = u4.getStringSet("apps_to_install", null);
                        if (stringSet == null) {
                            hashSet = new HashSet(1);
                        } else {
                            hashSet = new HashSet(stringSet);
                        }
                        hashSet.add(a7);
                        u4.edit().putStringSet("apps_to_install", hashSet).apply();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!f17063c && !z6) {
                c(context);
            }
        }
    }
}
