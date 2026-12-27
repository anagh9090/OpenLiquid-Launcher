package com.luutinhit.launcher6.leftpage.widgets;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.f3;
import java.util.Calendar;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class D {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f18611a = new ConcurrentHashMap();

    public static C a(Context context) {
        String str;
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, 14);
        if (Launcher.isUseLiquidGlass) {
            str = "glass";
        } else {
            str = "blue";
        }
        return new C(context.getApplicationContext().getString(R.string.widget_countdown_default_title), calendar.get(1), calendar.get(2), calendar.get(5), false, "star", str);
    }

    public static Calendar b(int i6, int i7, int i8) {
        Calendar calendar = Calendar.getInstance();
        c(calendar);
        calendar.set(1, i6);
        calendar.set(2, Math.max(0, Math.min(11, i7)));
        calendar.set(5, Math.max(1, Math.min(calendar.getActualMaximum(5), i8)));
        return calendar;
    }

    public static void c(Calendar calendar) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
    }

    public static void d(Context context, int i6) {
        if (context != null && i6 > 0) {
            f18611a.remove(Integer.valueOf(i6));
            f3.f18262o.execute(new A(context.getApplicationContext(), i6, 0));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ef, code lost:
    
        if (r7.equals("glass") == false) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C e(Context context, int i6) {
        C a6;
        char c6;
        String str;
        String optString;
        String str2;
        char c7 = 4;
        if (i6 <= 0) {
            return a(context);
        }
        ConcurrentHashMap concurrentHashMap = f18611a;
        C c8 = (C) concurrentHashMap.get(Integer.valueOf(i6));
        if (c8 != null) {
            return c8;
        }
        Context applicationContext = context.getApplicationContext();
        String string = applicationContext.getSharedPreferences("countdown_widget_prefs", 0).getString("countdown_data_" + i6, null);
        if (TextUtils.isEmpty(string)) {
            a6 = a(applicationContext);
        } else {
            try {
                JSONObject jSONObject = new JSONObject(string);
                C a7 = a(applicationContext);
                String optString2 = jSONObject.optString("title", a7.f18553a);
                int optInt = jSONObject.optInt("year", a7.f18554b);
                int optInt2 = jSONObject.optInt("month", a7.f18555c);
                int optInt3 = jSONObject.optInt("day", a7.f18556d);
                boolean optBoolean = jSONObject.optBoolean("repeatYearly", false);
                String optString3 = jSONObject.optString("iconKey", "star");
                if (optString3 != null) {
                    switch (optString3.hashCode()) {
                        case -178324674:
                            if (optString3.equals("calendar")) {
                                c6 = 0;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 3045944:
                            if (optString3.equals("cake")) {
                                c6 = 1;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 3540562:
                            if (optString3.equals("star")) {
                                c6 = 2;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 99151942:
                            if (optString3.equals("heart")) {
                                c6 = 3;
                                break;
                            }
                            c6 = 65535;
                            break;
                        case 106748508:
                            if (optString3.equals("plane")) {
                                c6 = 4;
                                break;
                            }
                            c6 = 65535;
                            break;
                        default:
                            c6 = 65535;
                            break;
                    }
                    switch (c6) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                            str = optString3;
                            break;
                    }
                    optString = jSONObject.optString("themeKey", a7.g);
                    if (optString != null) {
                        switch (optString.hashCode()) {
                            case 3027034:
                                if (optString.equals("blue")) {
                                    c7 = 0;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 3075958:
                                if (optString.equals("dark")) {
                                    c7 = 1;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 3441014:
                                if (optString.equals("pink")) {
                                    c7 = 2;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 92926179:
                                if (optString.equals("amber")) {
                                    c7 = 3;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            case 98436988:
                                break;
                            case 98619139:
                                if (optString.equals("green")) {
                                    c7 = 5;
                                    break;
                                }
                                c7 = 65535;
                                break;
                            default:
                                c7 = 65535;
                                break;
                        }
                        switch (c7) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                                str2 = optString;
                                break;
                        }
                        a6 = new C(optString2, optInt, optInt2, optInt3, optBoolean, str, str2);
                    }
                    str2 = "blue";
                    a6 = new C(optString2, optInt, optInt2, optInt3, optBoolean, str, str2);
                }
                str = "star";
                optString = jSONObject.optString("themeKey", a7.g);
                if (optString != null) {
                }
                str2 = "blue";
                a6 = new C(optString2, optInt, optInt2, optInt3, optBoolean, str, str2);
            } catch (Throwable unused) {
                a6 = a(applicationContext);
            }
        }
        concurrentHashMap.put(Integer.valueOf(i6), a6);
        return a6;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int f(String str) {
        char c6;
        switch (str.hashCode()) {
            case -178324674:
                if (str.equals("calendar")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 3045944:
                if (str.equals("cake")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case 3540562:
                if (str.equals("star")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case 99151942:
                if (str.equals("heart")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case 106748508:
                if (str.equals("plane")) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        if (c6 != 0) {
            if (c6 != 1) {
                if (c6 != 2) {
                    if (c6 != 3) {
                        return R.drawable.ic_widget_star_event;
                    }
                    return R.drawable.ic_widget_calendar_badge;
                }
                return R.drawable.ic_widget_plane;
            }
            return R.drawable.ic_widget_cake;
        }
        return R.drawable.ic_widget_heart;
    }
}
