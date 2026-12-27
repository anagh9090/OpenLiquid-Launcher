package com.luutinhit.launcher6;

import android.appwidget.AppWidgetHost;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.Up;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: com.luutinhit.launcher6.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1594l {

    /* renamed from: n, reason: collision with root package name */
    public static final String f18424n;

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1586j f18425a;

    /* renamed from: b, reason: collision with root package name */
    public final PackageManager f18426b;

    /* renamed from: c, reason: collision with root package name */
    public final Resources f18427c;

    /* renamed from: d, reason: collision with root package name */
    public final int f18428d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f18429f;
    public final AppWidgetHost g;

    /* renamed from: i, reason: collision with root package name */
    public final int f18431i;

    /* renamed from: j, reason: collision with root package name */
    public final int f18432j;

    /* renamed from: k, reason: collision with root package name */
    public final int f18433k;

    /* renamed from: m, reason: collision with root package name */
    public SQLiteDatabase f18435m;

    /* renamed from: l, reason: collision with root package name */
    public final long[] f18434l = new long[2];

    /* renamed from: h, reason: collision with root package name */
    public final ContentValues f18430h = new ContentValues();

    static {
        Uri uri = AbstractC1677z2.f19645a;
        f18424n = "hotseat";
    }

    public C1594l(Context context, AppWidgetHost appWidgetHost, InterfaceC1586j interfaceC1586j, Resources resources, int i6, String str) {
        this.f18429f = context;
        this.g = appWidgetHost;
        this.f18425a = interfaceC1586j;
        this.f18426b = context.getPackageManager();
        this.e = str;
        this.f18427c = resources;
        this.f18428d = i6;
        C1576g1 c1576g1 = T1.b().e;
        this.f18431i = c1576g1.f18286l;
        this.f18432j = c1576g1.f18279c;
        this.f18433k = c1576g1.f18280d;
    }

    public static final void b(XmlResourceParser xmlResourceParser, String str) {
        int next;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            if (xmlResourceParser.getName().equals(str)) {
                return;
            }
            throw new XmlPullParserException("Unexpected start tag: found " + xmlResourceParser.getName() + ", expected " + str);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static C1594l c(Context context, String str, Resources resources, AppWidgetHost appWidgetHost, InterfaceC1586j interfaceC1586j) {
        C1576g1 c1576g1 = T1.b().e;
        Locale locale = Locale.ENGLISH;
        int i6 = c1576g1.f18280d;
        int i7 = c1576g1.f18279c;
        int i8 = c1576g1.f18285k;
        StringBuilder r5 = Up.r("default_layout_", i6, "x", i7, "_h");
        r5.append(i8);
        int identifier = resources.getIdentifier(r5.toString(), "xml", str);
        if (identifier == 0) {
            identifier = resources.getIdentifier(Up.i(c1576g1.f18280d, c1576g1.f18279c, "default_layout_", "x"), "xml", str);
        }
        if (identifier == 0) {
            identifier = resources.getIdentifier("default_layout", "xml", str);
        }
        int i9 = identifier;
        if (i9 == 0) {
            return null;
        }
        return new C1594l(context, appWidgetHost, interfaceC1586j, resources, i9, "workspace");
    }

    public static int d(XmlResourceParser xmlResourceParser, String str) {
        int attributeResourceValue = xmlResourceParser.getAttributeResourceValue("http://schemas.android.com/apk/res-auto/com.luutinhit.launcher6", str, 0);
        if (attributeResourceValue == 0) {
            return xmlResourceParser.getAttributeResourceValue(null, str, 0);
        }
        return attributeResourceValue;
    }

    public static String e(XmlResourceParser xmlResourceParser, String str) {
        String attributeValue = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res-auto/com.luutinhit.launcher6", str);
        if (attributeValue == null) {
            return xmlResourceParser.getAttributeValue(null, str);
        }
        return attributeValue;
    }

    public long a(String str, Intent intent, int i6) {
        InterfaceC1586j interfaceC1586j = this.f18425a;
        long generateNewItemId = interfaceC1586j.generateNewItemId();
        String uri = intent.toUri(0);
        ContentValues contentValues = this.f18430h;
        contentValues.put("intent", uri);
        contentValues.put("title", str);
        contentValues.put("itemType", Integer.valueOf(i6));
        contentValues.put("spanX", (Integer) 1);
        contentValues.put("spanY", (Integer) 1);
        contentValues.put("_id", Long.valueOf(generateNewItemId));
        if (interfaceC1586j.insertAndCheck(this.f18435m, contentValues) < 0) {
            return -1L;
        }
        return generateNewItemId;
    }

    public HashMap f() {
        HashMap hashMap = new HashMap();
        hashMap.put("appicon", new C1578h(this, 0));
        hashMap.put("autoinstall", new C1578h(this, 2));
        hashMap.put("shortcut", new C1582i(this, this.f18427c, 1));
        return hashMap;
    }

    public HashMap g() {
        HashMap hashMap = new HashMap();
        hashMap.put("appicon", new C1578h(this, 0));
        hashMap.put("autoinstall", new C1578h(this, 2));
        hashMap.put("folder", new C1582i(this, f(), 0));
        hashMap.put("appwidget", new C1578h(this, 1));
        hashMap.put("shortcut", new C1582i(this, this.f18427c, 1));
        return hashMap;
    }

    public void h(XmlResourceParser xmlResourceParser, long[] jArr) {
        if (f18424n.equals(e(xmlResourceParser, "container"))) {
            jArr[0] = -101;
            long parseLong = Long.parseLong(e(xmlResourceParser, "rank"));
            if (parseLong >= this.f18431i) {
                parseLong++;
            }
            jArr[1] = parseLong;
            return;
        }
        jArr[0] = -100;
        jArr[1] = Long.parseLong(e(xmlResourceParser, "screen"));
    }

    public final int i(int i6, ArrayList arrayList) {
        int parseInt;
        int parseInt2;
        XmlResourceParser xml = this.f18427c.getXml(i6);
        b(xml, this.e);
        int depth = xml.getDepth();
        HashMap g = g();
        int i7 = 0;
        while (true) {
            int next = xml.next();
            if (next == 3 && xml.getDepth() <= depth) {
                break;
            }
            int i8 = 1;
            if (next == 1) {
                break;
            }
            if (next == 2) {
                long[] jArr = this.f18434l;
                ContentValues contentValues = this.f18430h;
                if ("include".equals(xml.getName())) {
                    int d6 = d(xml, "workspace");
                    if (d6 != 0) {
                        i8 = i(d6, arrayList);
                    }
                    i8 = 0;
                } else {
                    contentValues.clear();
                    h(xml, jArr);
                    long j6 = jArr[0];
                    long j7 = jArr[1];
                    contentValues.put("container", Long.valueOf(j6));
                    contentValues.put("screen", Long.valueOf(j7));
                    String e = e(xml, "x");
                    int i9 = this.f18433k;
                    if (!TextUtils.isEmpty(e) && (parseInt2 = Integer.parseInt(e)) < 0) {
                        e = Integer.toString(i9 + parseInt2);
                    }
                    contentValues.put("cellX", e);
                    String e4 = e(xml, "y");
                    int i10 = this.f18432j;
                    if (!TextUtils.isEmpty(e4) && (parseInt = Integer.parseInt(e4)) < 0) {
                        e4 = Integer.toString(i10 + parseInt);
                    }
                    contentValues.put("cellY", e4);
                    InterfaceC1590k interfaceC1590k = (InterfaceC1590k) g.get(xml.getName());
                    if (interfaceC1590k == null) {
                        xml.getName();
                    } else if (interfaceC1590k.a(xml) >= 0) {
                        if (!arrayList.contains(Long.valueOf(j7)) && j6 == -100) {
                            arrayList.add(Long.valueOf(j7));
                        }
                    }
                    i8 = 0;
                }
                i7 += i8;
            }
        }
        return i7;
    }
}
