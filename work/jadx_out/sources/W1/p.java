package W1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.renderscript.R;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import r.C2044j;

/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final C2044j f3907a = new C2044j(0);

    /* renamed from: b, reason: collision with root package name */
    public static Locale f3908b;

    public static String a(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = c2.b.a(context).f1829l;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            if (TextUtils.isEmpty(str)) {
                return packageName;
            }
            return str;
        }
    }

    public static String b(Context context, int i6) {
        Resources resources = context.getResources();
        String a6 = a(context);
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 5) {
                        if (i6 != 7) {
                            if (i6 != 9) {
                                if (i6 != 20) {
                                    switch (i6) {
                                        case 16:
                                            return d(context, "common_google_play_services_api_unavailable_text", a6);
                                        case 17:
                                            return d(context, "common_google_play_services_sign_in_failed_text", a6);
                                        case 18:
                                            return resources.getString(R.string.common_google_play_services_updating_text, a6);
                                        default:
                                            return resources.getString(R.string.common_google_play_services_unknown_issue, a6);
                                    }
                                }
                                return d(context, "common_google_play_services_restricted_profile_text", a6);
                            }
                            return resources.getString(R.string.common_google_play_services_unsupported_text, a6);
                        }
                        return d(context, "common_google_play_services_network_error_text", a6);
                    }
                    return d(context, "common_google_play_services_invalid_account_text", a6);
                }
                return resources.getString(R.string.common_google_play_services_enable_text, a6);
            }
            if (a2.b.h(context)) {
                return resources.getString(R.string.common_google_play_services_wear_update_text);
            }
            return resources.getString(R.string.common_google_play_services_update_text, a6);
        }
        return resources.getString(R.string.common_google_play_services_install_text, a6);
    }

    public static String c(Context context, int i6) {
        Resources resources = context.getResources();
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 5) {
                        if (i6 != 7) {
                            if (i6 != 17) {
                                if (i6 != 20) {
                                    return null;
                                }
                                return e(context, "common_google_play_services_restricted_profile_title");
                            }
                            return e(context, "common_google_play_services_sign_in_failed_title");
                        }
                        return e(context, "common_google_play_services_network_error_title");
                    }
                    return e(context, "common_google_play_services_invalid_account_title");
                }
                return resources.getString(R.string.common_google_play_services_enable_title);
            }
            return resources.getString(R.string.common_google_play_services_update_title);
        }
        return resources.getString(R.string.common_google_play_services_install_title);
    }

    public static String d(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String e = e(context, str);
        if (e == null) {
            e = resources.getString(R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, e, str2);
    }

    public static String e(Context context, String str) {
        Resources resources;
        C2044j c2044j = f3907a;
        synchronized (c2044j) {
            try {
                Locale locale = c2.a.s(context.getResources().getConfiguration()).f1805a.get();
                if (!locale.equals(f3908b)) {
                    c2044j.clear();
                    f3908b = locale;
                }
                String str2 = (String) c2044j.get(str);
                if (str2 != null) {
                    return str2;
                }
                AtomicBoolean atomicBoolean = T1.i.f3192a;
                try {
                    resources = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
                } catch (PackageManager.NameNotFoundException unused) {
                    resources = null;
                }
                if (resources != null) {
                    int identifier = resources.getIdentifier(str, "string", "com.google.android.gms");
                    if (identifier == 0) {
                        if (str.length() != 0) {
                            "Missing resource: ".concat(str);
                        }
                    } else {
                        String string = resources.getString(identifier);
                        if (TextUtils.isEmpty(string)) {
                            if (str.length() != 0) {
                                "Got empty resource: ".concat(str);
                            }
                        } else {
                            f3907a.put(str, string);
                            return string;
                        }
                    }
                }
                return null;
            } finally {
            }
        }
    }
}
