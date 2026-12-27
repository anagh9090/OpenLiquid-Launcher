package s3;

import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.C1561c2;
import com.luutinhit.launcher6.C1576g1;
import com.luutinhit.launcher6.T1;
import com.luutinhit.launcher6.X0;
import com.luutinhit.launcher6.compat.q;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: s3.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2119h {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f24064a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f24065b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f24066c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f24067d;
    public final com.luutinhit.launcher6.compat.c e;

    /* renamed from: f, reason: collision with root package name */
    public final C2118g f24068f;
    public final X0 g;

    /* renamed from: h, reason: collision with root package name */
    public ArrayList f24069h;

    public C2119h(Context context, X0 x02) {
        this.e = com.luutinhit.launcher6.compat.c.f(context);
        this.f24068f = new C2118g(context);
        this.g = x02;
        this.f24064a = new ArrayList();
        this.f24065b = new ArrayList();
        this.f24066c = new HashMap();
        this.f24067d = new HashMap();
        this.f24069h = new ArrayList();
    }

    public final synchronized void a() {
        this.f24067d.clear();
        this.f24067d.putAll(this.f24066c);
        this.f24065b.clear();
        this.f24065b.addAll(this.f24064a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.luutinhit.launcher6.i1, java.lang.Object, s3.f] */
    public final void b(ArrayList arrayList) {
        ComponentName componentName;
        String str;
        q qVar;
        this.f24069h = arrayList;
        arrayList.size();
        HashMap hashMap = new HashMap();
        this.f24066c.clear();
        this.f24065b.clear();
        this.f24068f.f24061m.clear();
        C1576g1 c1576g1 = T1.b().e;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            if (obj instanceof C1561c2) {
                C1561c2 c1561c2 = (C1561c2) obj;
                int min = Math.min(c1561c2.f17850l, c1561c2.f17852n);
                int min2 = Math.min(c1561c2.f17851m, c1561c2.f17853o);
                if (min <= c1576g1.f18280d && min2 <= c1576g1.f18279c) {
                    componentName = ((AppWidgetProviderInfo) c1561c2).provider;
                    str = componentName.getPackageName();
                    qVar = this.e.h(c1561c2);
                } else {
                    String.format("Widget %s : (%d X %d) can't fit on this device", ((AppWidgetProviderInfo) c1561c2).provider, Integer.valueOf(min), Integer.valueOf(min2));
                }
            } else if (obj instanceof ResolveInfo) {
                ResolveInfo resolveInfo = (ResolveInfo) obj;
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                componentName = new ComponentName(activityInfo.packageName, activityInfo.name);
                str = resolveInfo.activityInfo.packageName;
                qVar = q.b();
            } else {
                componentName = null;
                str = "";
                qVar = null;
            }
            if (componentName != null && qVar != null) {
                ArrayList arrayList2 = (ArrayList) this.f24066c.get((C2117f) hashMap.get(str));
                if (arrayList2 != null) {
                    arrayList2.add(obj);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(obj);
                    ?? abstractC1584i1 = new AbstractC1584i1();
                    abstractC1584i1.f24058D = str;
                    this.g.C(str, qVar, true, abstractC1584i1);
                    this.f24066c.put(abstractC1584i1, arrayList3);
                    hashMap.put(str, abstractC1584i1);
                    this.f24064a.add(abstractC1584i1);
                }
            } else {
                obj.getClass().toString();
            }
        }
    }

    public final Object clone() {
        return new C2119h(this);
    }

    public C2119h(C2119h c2119h) {
        this.e = c2119h.e;
        this.f24064a = (ArrayList) c2119h.f24064a.clone();
        this.f24065b = (ArrayList) c2119h.f24064a.clone();
        this.f24066c = (HashMap) c2119h.f24066c.clone();
        this.f24067d = (HashMap) c2119h.f24066c.clone();
        this.f24068f = c2119h.f24068f;
        this.g = c2119h.g;
        this.f24069h = (ArrayList) c2119h.f24069h.clone();
    }
}
