package com.luutinhit.launcher6;

import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Rect;
import android.os.Parcel;
import java.lang.reflect.Field;

/* renamed from: com.luutinhit.launcher6.c2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1561c2 extends AppWidgetProviderInfo {

    /* renamed from: p, reason: collision with root package name */
    public static Field f17847p = null;

    /* renamed from: q, reason: collision with root package name */
    public static boolean f17848q = false;

    /* renamed from: k, reason: collision with root package name */
    public boolean f17849k = true;

    /* renamed from: l, reason: collision with root package name */
    public int f17850l;

    /* renamed from: m, reason: collision with root package name */
    public int f17851m;

    /* renamed from: n, reason: collision with root package name */
    public int f17852n;

    /* renamed from: o, reason: collision with root package name */
    public int f17853o;

    public C1561c2(Context context, S s4) {
        ((AppWidgetProviderInfo) this).provider = new ComponentName(context, ((T) s4).f17353a);
        T t5 = (T) s4;
        int i6 = t5.f17355c;
        ((AppWidgetProviderInfo) this).icon = i6;
        ((AppWidgetProviderInfo) this).label = t5.f17354b;
        ((AppWidgetProviderInfo) this).previewImage = i6;
        ((AppWidgetProviderInfo) this).initialLayout = t5.f17356d;
        ((AppWidgetProviderInfo) this).resizeMode = 3;
        b(this, context);
        int i7 = ((T) s4).e;
        this.f17850l = i7;
        this.f17851m = 2;
        this.f17852n = i7;
        this.f17853o = 2;
        if (i7 > 0) {
            return;
        }
        d();
    }

    public static void b(C1561c2 c1561c2, Context context) {
        ActivityInfo activityInfo;
        ActivityInfo receiverInfo;
        if (context != null) {
            try {
                if (!f17848q) {
                    f17848q = true;
                    try {
                        try {
                            f17847p = AppWidgetProviderInfo.class.getField("providerInfo");
                        } catch (NoSuchFieldException unused) {
                        }
                    } catch (NoSuchFieldException unused2) {
                        Field declaredField = AppWidgetProviderInfo.class.getDeclaredField("providerInfo");
                        declaredField.setAccessible(true);
                        f17847p = declaredField;
                    }
                }
                Field field = f17847p;
                if (field != null) {
                    ActivityInfo activityInfo2 = (ActivityInfo) field.get(c1561c2);
                    if (activityInfo2 == null) {
                        if (((AppWidgetProviderInfo) c1561c2).provider != null) {
                            try {
                                receiverInfo = context.getPackageManager().getReceiverInfo(((AppWidgetProviderInfo) c1561c2).provider, 0);
                            } catch (Exception unused3) {
                                activityInfo = new ActivityInfo();
                                activityInfo.packageName = ((AppWidgetProviderInfo) c1561c2).provider.getPackageName();
                                activityInfo.name = ((AppWidgetProviderInfo) c1561c2).provider.getClassName();
                                activityInfo.applicationInfo = context.getApplicationInfo();
                            }
                            field.set(c1561c2, receiverInfo);
                            return;
                        }
                        activityInfo = new ActivityInfo();
                        activityInfo.packageName = context.getPackageName();
                        activityInfo.name = "CustomWidget";
                        activityInfo.applicationInfo = context.getApplicationInfo();
                        receiverInfo = activityInfo;
                        field.set(c1561c2, receiverInfo);
                        return;
                    }
                    if (activityInfo2.applicationInfo == null) {
                        activityInfo2.applicationInfo = context.getApplicationInfo();
                    }
                }
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.luutinhit.launcher6.c2, android.appwidget.AppWidgetProviderInfo] */
    public static C1561c2 c(Context context, AppWidgetProviderInfo appWidgetProviderInfo) {
        if (appWidgetProviderInfo == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        appWidgetProviderInfo.writeToParcel(obtain, 0);
        obtain.setDataPosition(0);
        ?? appWidgetProviderInfo2 = new AppWidgetProviderInfo(obtain);
        appWidgetProviderInfo2.f17849k = false;
        appWidgetProviderInfo2.d();
        obtain.recycle();
        b(appWidgetProviderInfo2, context);
        if (((AppWidgetProviderInfo) appWidgetProviderInfo2).provider != null && ((context.getPackageName().equals(((AppWidgetProviderInfo) appWidgetProviderInfo2).provider.getPackageName()) || ((AppWidgetProviderInfo) appWidgetProviderInfo2).provider.getPackageName().startsWith("com.luutinhit.")) && Launcher.getCustomAppWidget(((AppWidgetProviderInfo) appWidgetProviderInfo2).provider.getClassName()) != null)) {
            appWidgetProviderInfo2.f17849k = true;
        }
        return appWidgetProviderInfo2;
    }

    public final void d() {
        char c6;
        ComponentName componentName = ((AppWidgetProviderInfo) this).provider;
        if (componentName != null) {
            try {
                componentName.getClassName();
                S customAppWidget = Launcher.getCustomAppWidget(((AppWidgetProviderInfo) this).provider.getClassName());
                if (customAppWidget != null) {
                    int i6 = ((T) customAppWidget).e;
                    this.f17850l = i6;
                    this.f17851m = 2;
                    this.f17852n = ((T) customAppWidget).e;
                    this.f17853o = 2;
                    if (i6 > 0) {
                        return;
                    }
                }
                String className = ((AppWidgetProviderInfo) this).provider.getClassName();
                switch (className.hashCode()) {
                    case -1897783304:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.CountdownWidget_2x2")) {
                            c6 = '\t';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1897781382:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.CountdownWidget_4x2")) {
                            c6 = 19;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1818516039:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.PhotoWidget_2x2")) {
                            c6 = 0;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1818514117:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.PhotoWidget_4x2")) {
                            c6 = 17;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1813187138:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.FavoriteContactWidget")) {
                            c6 = '\f';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1783722104:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.NotesWidget_2x2")) {
                            c6 = '\b';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1783720182:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.NotesWidget_4x2")) {
                            c6 = 18;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -1703628933:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.WeatherWidget_2x2")) {
                            c6 = 5;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -867950122:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.BatteryWidget_4x2")) {
                            c6 = 15;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -837232647:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.WorldClockWidget_4x2")) {
                            c6 = 20;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -630644475:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.AnalogClockWidget_2x2")) {
                            c6 = 4;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -529271700:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.CalendarWidget")) {
                            c6 = 16;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -478685159:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.CalendarWidget_2x2")) {
                            c6 = 6;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case -63196228:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget")) {
                            c6 = '\r';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 129486030:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.WeatherWidget")) {
                            c6 = 11;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 182715459:
                        if (className.equals("com.luutinhit.launcher6.widget.view.PictureWidget_2x2")) {
                            c6 = 1;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 664697061:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.BatteryWidget2x2")) {
                            c6 = 2;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 973444785:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.DigitalClockWidget_2x2")) {
                            c6 = 3;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1269788521:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget_2x2")) {
                            c6 = '\n';
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1761493484:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.MusicWidget_2x2")) {
                            c6 = 7;
                            break;
                        }
                        c6 = 65535;
                        break;
                    case 1761495406:
                        if (className.equals("com.luutinhit.launcher6.leftpage.widgets.MusicWidget_4x2")) {
                            c6 = 14;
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
                    case 5:
                    case 6:
                    case 7:
                    case '\b':
                    case '\t':
                    case '\n':
                        this.f17852n = 2;
                        this.f17850l = 2;
                        this.f17853o = 2;
                        this.f17851m = 2;
                        return;
                    case 11:
                    case '\f':
                    case '\r':
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                        this.f17852n = 4;
                        this.f17850l = 4;
                        this.f17853o = 2;
                        this.f17851m = 2;
                        return;
                    default:
                        C1555b0 c1555b0 = T1.b().e.f18292r;
                        float f6 = c1555b0.f17780K;
                        float f7 = c1555b0.f17781L;
                        Rect defaultPaddingForWidget = AppWidgetHostView.getDefaultPaddingForWidget(T1.f17363i, ((AppWidgetProviderInfo) this).provider, null);
                        this.f17850l = Math.max(1, (int) Math.ceil(((((AppWidgetProviderInfo) this).minWidth + defaultPaddingForWidget.left) + defaultPaddingForWidget.right) / f6));
                        int max = Math.max(1, (int) Math.ceil(((((AppWidgetProviderInfo) this).minHeight + defaultPaddingForWidget.top) + defaultPaddingForWidget.bottom) / f7));
                        this.f17851m = max;
                        int i7 = this.f17850l;
                        if (i7 == 1 && max > 1) {
                            i7 = 2;
                        }
                        this.f17850l = i7;
                        if (max == 1 && i7 > 1) {
                            max = 2;
                        }
                        this.f17851m = max;
                        this.f17852n = Math.max(1, (int) Math.ceil(((((AppWidgetProviderInfo) this).minResizeWidth + defaultPaddingForWidget.left) + defaultPaddingForWidget.right) / f6));
                        this.f17853o = Math.max(1, (int) Math.ceil(((((AppWidgetProviderInfo) this).minResizeHeight + defaultPaddingForWidget.top) + defaultPaddingForWidget.bottom) / f7));
                        ((AppWidgetProviderInfo) this).provider.toString();
                        return;
                }
            } catch (Throwable th) {
                th.getMessage();
                if (this.f17850l <= 0) {
                    this.f17850l = 2;
                }
                if (this.f17851m <= 0) {
                    this.f17851m = 2;
                }
                if (this.f17852n <= 0) {
                    this.f17852n = this.f17850l;
                }
                if (this.f17853o <= 0) {
                    this.f17853o = this.f17851m;
                }
            }
        }
    }
}
