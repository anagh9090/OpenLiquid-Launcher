package com.luutinhit.launcher6;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONStringer;

/* renamed from: com.luutinhit.launcher6.e1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1568e1 {

    /* renamed from: a, reason: collision with root package name */
    public final com.luutinhit.launcher6.compat.f f18016a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f18017b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f18018c;

    /* renamed from: d, reason: collision with root package name */
    public final Intent f18019d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final com.luutinhit.launcher6.compat.q f18020f;

    public C1568e1(Context context, Intent intent) {
        this.f18017b = intent;
        this.f18018c = context;
        this.f18019d = (Intent) intent.getParcelableExtra("android.intent.extra.shortcut.INTENT");
        this.e = intent.getStringExtra("android.intent.extra.shortcut.NAME");
        this.f18020f = com.luutinhit.launcher6.compat.q.b();
        this.f18016a = null;
    }

    public final String a() {
        com.luutinhit.launcher6.compat.f fVar = this.f18016a;
        Context context = this.f18018c;
        Intent intent = this.f18019d;
        if (fVar != null) {
            try {
                return new JSONStringer().object().key("intent.launch").value(intent.toUri(0)).key("isAppShortcut").value(true).key("userHandle").value(com.luutinhit.launcher6.compat.r.e(context).f(this.f18020f)).endObject().toString();
            } catch (JSONException e) {
                e.toString();
                return null;
            }
        }
        if (intent.getAction() == null) {
            intent.setAction("android.intent.action.VIEW");
        } else if (intent.getAction().equals("android.intent.action.MAIN") && intent.getCategories() != null && intent.getCategories().contains("android.intent.category.LAUNCHER")) {
            intent.addFlags(270532608);
        }
        Object obj = InstallShortcutReceiver.f17061a;
        CharSequence charSequence = this.e;
        if (charSequence == null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                charSequence = packageManager.getActivityInfo(intent.getComponent(), 0).loadLabel(packageManager);
            } catch (PackageManager.NameNotFoundException unused) {
                charSequence = "";
            }
        }
        String charSequence2 = charSequence.toString();
        Intent intent2 = this.f18017b;
        Bitmap bitmap = (Bitmap) intent2.getParcelableExtra("android.intent.extra.shortcut.ICON");
        Intent.ShortcutIconResource shortcutIconResource = (Intent.ShortcutIconResource) intent2.getParcelableExtra("android.intent.extra.shortcut.ICON_RESOURCE");
        try {
            JSONStringer value = new JSONStringer().object().key("intent.launch").value(intent.toUri(0)).key("name").value(charSequence2);
            if (bitmap != null) {
                byte[] s4 = f3.s(bitmap);
                value = value.key("icon").value(Base64.encodeToString(s4, 0, s4.length, 0));
            }
            if (shortcutIconResource != null) {
                value = value.key("iconResource").value(shortcutIconResource.resourceName).key("iconResourcePackage").value(shortcutIconResource.packageName);
            }
            return value.endObject().toString();
        } catch (JSONException e4) {
            e4.toString();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final W2 b() {
        Intent.ShortcutIconResource shortcutIconResource;
        Bitmap g;
        Context context = this.f18018c;
        com.luutinhit.launcher6.compat.f fVar = this.f18016a;
        if (fVar != null) {
            return W2.f(fVar, context);
        }
        LauncherModel launcherModel = T1.b().f17365a;
        launcherModel.getClass();
        Objects.toString(context);
        Intent intent = this.f18017b;
        Objects.toString(intent);
        Intent intent2 = (Intent) intent.getParcelableExtra("android.intent.extra.shortcut.INTENT");
        String stringExtra = intent.getStringExtra("android.intent.extra.shortcut.NAME");
        Parcelable parcelableExtra = intent.getParcelableExtra("android.intent.extra.shortcut.ICON");
        Bitmap bitmap = null;
        Intent.ShortcutIconResource shortcutIconResource2 = null;
        if (intent2 == null) {
            return null;
        }
        if (parcelableExtra instanceof Bitmap) {
            g = f3.f(context, (Bitmap) parcelableExtra);
        } else {
            Parcelable parcelableExtra2 = intent.getParcelableExtra("android.intent.extra.shortcut.ICON_RESOURCE");
            if (parcelableExtra2 instanceof Intent.ShortcutIconResource) {
                shortcutIconResource2 = (Intent.ShortcutIconResource) parcelableExtra2;
                g = f3.g(context, shortcutIconResource2.packageName, shortcutIconResource2.resourceName);
            } else {
                shortcutIconResource = null;
                W2 w22 = new W2();
                com.luutinhit.launcher6.compat.q b2 = com.luutinhit.launcher6.compat.q.b();
                w22.f18356A = b2;
                if (bitmap == null) {
                    bitmap = launcherModel.f17144x.m(b2);
                    w22.f17430D = true;
                }
                w22.f17433G = f3.t(context, bitmap);
                String J2 = f3.J(stringExtra);
                w22.f18371y = J2;
                w22.f18372z = launcherModel.f17146z.b(J2, w22.f18356A);
                w22.f17428B = intent2;
                w22.f17429C = true;
                w22.f17432F = shortcutIconResource;
                w22.toString();
                Objects.toString(w22.f17432F);
                return w22;
            }
        }
        Intent.ShortcutIconResource shortcutIconResource3 = shortcutIconResource2;
        bitmap = g;
        shortcutIconResource = shortcutIconResource3;
        W2 w222 = new W2();
        com.luutinhit.launcher6.compat.q b22 = com.luutinhit.launcher6.compat.q.b();
        w222.f18356A = b22;
        if (bitmap == null) {
        }
        w222.f17433G = f3.t(context, bitmap);
        String J22 = f3.J(stringExtra);
        w222.f18371y = J22;
        w222.f18372z = launcherModel.f17146z.b(J22, w222.f18356A);
        w222.f17428B = intent2;
        w222.f17429C = true;
        w222.f17432F = shortcutIconResource;
        w222.toString();
        Objects.toString(w222.f17432F);
        return w222;
    }

    public C1568e1(com.luutinhit.launcher6.compat.f fVar, Context context) {
        this.f18017b = null;
        this.f18018c = context;
        this.f18016a = fVar;
        com.luutinhit.launcher6.compat.q f6 = fVar.f();
        this.f18020f = f6;
        this.f18019d = C1558c.h(context, fVar, f6);
        this.e = fVar.e().toString();
    }
}
