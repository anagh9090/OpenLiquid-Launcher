package com.luutinhit.launcher6;

import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import com.luutinhit.launcher6.leftpage.widgets.PhotoWidget;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class AppWidgetsRestoredReceiver extends BroadcastReceiver {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a6  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onReceive(Context context, Intent intent) {
        AppWidgetProviderInfo appWidgetInfo;
        boolean z5;
        int i6;
        ContentValues contentValues;
        String[] strArr;
        Uri uri;
        ComponentName componentName;
        if ("android.appwidget.action.APPWIDGET_HOST_RESTORED".equals(intent.getAction())) {
            int[] intArrayExtra = intent.getIntArrayExtra("appWidgetOldIds");
            int[] intArrayExtra2 = intent.getIntArrayExtra("appWidgetIds");
            if (intArrayExtra2 != null && intArrayExtra != null && intArrayExtra.length == intArrayExtra2.length) {
                ContentResolver contentResolver = context.getContentResolver();
                ArrayList arrayList = new ArrayList();
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
                for (int i7 = 0; i7 < intArrayExtra.length; i7++) {
                    int i8 = intArrayExtra[i7];
                    int i9 = intArrayExtra2[i7];
                    int i10 = PhotoWidget.f18762k1;
                    String str = null;
                    String string = e5.b.x(context).getString("appwidget_" + i8, null);
                    if (!PhotoWidget.M0(context, string)) {
                        string = PhotoWidget.K0(context);
                        if (string != null) {
                            PhotoWidget.S0(i8, context, string);
                        }
                        if (str != null) {
                            PhotoWidget.S0(intArrayExtra2[i7], context, str);
                        }
                        appWidgetInfo = appWidgetManager.getAppWidgetInfo(intArrayExtra2[i7]);
                        if (appWidgetInfo == null && (componentName = appWidgetInfo.provider) != null && (componentName.getClassName().contains("Picture") || appWidgetInfo.provider.getClassName().contains("Photo"))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (!LauncherModel.r(appWidgetInfo)) {
                            if (z5 && (str != null || PhotoWidget.K0(context) != null)) {
                                i6 = 0;
                            } else {
                                i6 = 4;
                            }
                        } else {
                            i6 = 2;
                        }
                        contentValues = new ContentValues();
                        contentValues.put("appWidgetId", Integer.valueOf(intArrayExtra2[i7]));
                        contentValues.put("restored", Integer.valueOf(i6));
                        strArr = new String[]{Integer.toString(intArrayExtra[i7])};
                        uri = AbstractC1677z2.f19645a;
                        if (contentResolver.update(uri, contentValues, "appWidgetId=? and (restored & 1) = 1", strArr) != 0) {
                            Cursor query = contentResolver.query(uri, new String[]{"appWidgetId"}, "appWidgetId=?", strArr, null);
                            try {
                                if (!query.moveToFirst()) {
                                    arrayList.add(Integer.valueOf(intArrayExtra2[i7]));
                                }
                                query.close();
                            } catch (Throwable th) {
                                query.close();
                                throw th;
                            }
                        }
                    }
                    str = string;
                    if (str != null) {
                    }
                    appWidgetInfo = appWidgetManager.getAppWidgetInfo(intArrayExtra2[i7]);
                    if (appWidgetInfo == null) {
                    }
                    z5 = false;
                    if (!LauncherModel.r(appWidgetInfo)) {
                    }
                    contentValues = new ContentValues();
                    contentValues.put("appWidgetId", Integer.valueOf(intArrayExtra2[i7]));
                    contentValues.put("restored", Integer.valueOf(i6));
                    strArr = new String[]{Integer.toString(intArrayExtra[i7])};
                    uri = AbstractC1677z2.f19645a;
                    if (contentResolver.update(uri, contentValues, "appWidgetId=? and (restored & 1) = 1", strArr) != 0) {
                    }
                }
                if (!arrayList.isEmpty()) {
                    new AsyncTaskC1574g(0, arrayList, new AppWidgetHost(context, 1024)).executeOnExecutor(f3.f18262o, new Void[0]);
                }
                T1 t12 = T1.f17364j;
                if (t12 != null) {
                    LauncherModel launcherModel = t12.f17365a;
                    launcherModel.y(false);
                    InterfaceC1597l2 m5 = launcherModel.m();
                    if (m5 != null && !m5.setLoadOnResume()) {
                        launcherModel.C(-1001, 0);
                    }
                }
            }
        }
    }
}
