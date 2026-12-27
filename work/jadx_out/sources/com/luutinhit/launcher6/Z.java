package com.luutinhit.launcher6;

import android.appwidget.AppWidgetHost;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import java.util.HashMap;

/* loaded from: classes.dex */
public class Z extends C1594l {
    public Z(Context context, AppWidgetHost appWidgetHost, InterfaceC1586j interfaceC1586j, Resources resources, int i6) {
        super(context, appWidgetHost, interfaceC1586j, resources, i6, "favorites");
    }

    @Override // com.luutinhit.launcher6.C1594l
    public final HashMap f() {
        HashMap hashMap = new HashMap();
        hashMap.put("favorite", new V(this));
        hashMap.put("shortcut", new C1582i(this, this.f18427c, 1));
        return hashMap;
    }

    @Override // com.luutinhit.launcher6.C1594l
    public final HashMap g() {
        HashMap hashMap = new HashMap();
        hashMap.put("favorite", new V(this));
        hashMap.put("appwidget", new C1578h(this, 1));
        hashMap.put("shortcut", new C1582i(this, this.f18427c, 1));
        hashMap.put("resolve", new X(this, 1));
        hashMap.put("folder", new W(this));
        hashMap.put("partner-folder", new X(this, 0));
        return hashMap;
    }

    @Override // com.luutinhit.launcher6.C1594l
    public final void h(XmlResourceParser xmlResourceParser, long[] jArr) {
        jArr[0] = -100;
        String e = C1594l.e(xmlResourceParser, "container");
        if (e != null) {
            jArr[0] = Long.valueOf(e).longValue();
        }
        jArr[1] = Long.parseLong(C1594l.e(xmlResourceParser, "screen"));
    }
}
