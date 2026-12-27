package com.luutinhit.launcher6;

import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.XmlResourceParser;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.renderscript.R;

/* renamed from: com.luutinhit.launcher6.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1578h implements InterfaceC1590k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18303a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1594l f18304b;

    public /* synthetic */ C1578h(C1594l c1594l, int i6) {
        this.f18303a = i6;
        this.f18304b = c1594l;
    }

    @Override // com.luutinhit.launcher6.InterfaceC1590k
    public final long a(XmlResourceParser xmlResourceParser) {
        ComponentName componentName;
        ActivityInfo activityInfo;
        switch (this.f18303a) {
            case 0:
                C1594l c1594l = this.f18304b;
                String e = C1594l.e(xmlResourceParser, "packageName");
                String e4 = C1594l.e(xmlResourceParser, "className");
                if (!TextUtils.isEmpty(e) && !TextUtils.isEmpty(e4)) {
                    try {
                        try {
                            componentName = new ComponentName(e, e4);
                            activityInfo = c1594l.f18426b.getActivityInfo(componentName, 0);
                        } catch (PackageManager.NameNotFoundException unused) {
                            componentName = new ComponentName(c1594l.f18426b.currentToCanonicalPackageNames(new String[]{e})[0], e4);
                            activityInfo = c1594l.f18426b.getActivityInfo(componentName, 0);
                        }
                        return c1594l.a(activityInfo.loadLabel(c1594l.f18426b).toString(), new Intent("android.intent.action.MAIN", (Uri) null).addCategory("android.intent.category.LAUNCHER").setComponent(componentName).setFlags(270532608), 0);
                    } catch (PackageManager.NameNotFoundException unused2) {
                        return -1L;
                    }
                }
                return b(xmlResourceParser);
            case 1:
                C1594l c1594l2 = this.f18304b;
                String e6 = C1594l.e(xmlResourceParser, "packageName");
                String e7 = C1594l.e(xmlResourceParser, "className");
                long j6 = -1;
                if (!TextUtils.isEmpty(e6) && !TextUtils.isEmpty(e7)) {
                    ComponentName componentName2 = new ComponentName(e6, e7);
                    try {
                        c1594l2.f18426b.getReceiverInfo(componentName2, 0);
                    } catch (Exception unused3) {
                        componentName2 = new ComponentName(c1594l2.f18426b.currentToCanonicalPackageNames(new String[]{e6})[0], e7);
                        try {
                            c1594l2.f18426b.getReceiverInfo(componentName2, 0);
                        } catch (RuntimeException | Exception unused4) {
                        }
                    }
                    ContentValues contentValues = c1594l2.f18430h;
                    InterfaceC1586j interfaceC1586j = c1594l2.f18425a;
                    contentValues.put("spanX", C1594l.e(xmlResourceParser, "spanX"));
                    String e8 = C1594l.e(xmlResourceParser, "spanY");
                    ContentValues contentValues2 = c1594l2.f18430h;
                    contentValues2.put("spanY", e8);
                    Bundle bundle = new Bundle();
                    int depth = xmlResourceParser.getDepth();
                    while (true) {
                        int next = xmlResourceParser.next();
                        if (next == 3 && xmlResourceParser.getDepth() <= depth) {
                            Context context = c1594l2.f18429f;
                            AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
                            AppWidgetHost appWidgetHost = c1594l2.g;
                            int allocateAppWidgetId = appWidgetHost.allocateAppWidgetId();
                            if (!appWidgetManager.bindAppWidgetIdIfAllowed(allocateAppWidgetId, componentName2)) {
                                componentName2.toString();
                            } else {
                                contentValues2.put("itemType", (Integer) 4);
                                contentValues2.put("appWidgetId", Integer.valueOf(allocateAppWidgetId));
                                contentValues2.put("appWidgetProvider", componentName2.flattenToString());
                                contentValues2.put("_id", Long.valueOf(interfaceC1586j.generateNewItemId()));
                                j6 = interfaceC1586j.insertAndCheck(c1594l2.f18435m, contentValues2);
                                if (j6 < 0) {
                                    appWidgetHost.deleteAppWidgetId(allocateAppWidgetId);
                                } else if (!bundle.isEmpty()) {
                                    Intent intent = new Intent("com.android.launcher.action.APPWIDGET_DEFAULT_WORKSPACE_CONFIGURE");
                                    intent.setComponent(componentName2);
                                    intent.putExtras(bundle);
                                    intent.putExtra("appWidgetId", allocateAppWidgetId);
                                    context.sendBroadcast(intent);
                                }
                            }
                        } else if (next == 2) {
                            if ("extra".equals(xmlResourceParser.getName())) {
                                String e9 = C1594l.e(xmlResourceParser, "key");
                                String e10 = C1594l.e(xmlResourceParser, "value");
                                if (e9 != null && e10 != null) {
                                    bundle.putString(e9, e10);
                                }
                            } else {
                                throw new RuntimeException("Widgets can contain only extras");
                            }
                        }
                    }
                    throw new RuntimeException("Widget extras must have a key and value");
                }
                return j6;
            default:
                String e11 = C1594l.e(xmlResourceParser, "packageName");
                String e12 = C1594l.e(xmlResourceParser, "className");
                if (!TextUtils.isEmpty(e11) && !TextUtils.isEmpty(e12)) {
                    C1594l c1594l3 = this.f18304b;
                    c1594l3.f18430h.put("restored", (Integer) 2);
                    return c1594l3.a(c1594l3.f18429f.getString(R.string.package_state_unknown), new Intent("android.intent.action.MAIN", (Uri) null).addCategory("android.intent.category.LAUNCHER").setComponent(new ComponentName(e11, e12)).setFlags(270532608), 0);
                }
                return -1L;
        }
    }

    public long b(XmlResourceParser xmlResourceParser) {
        return -1L;
    }
}
