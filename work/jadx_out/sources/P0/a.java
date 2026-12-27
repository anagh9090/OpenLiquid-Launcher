package P0;

import J0.h;
import J0.n;
import K0.m;
import N0.c;
import Q0.i;
import R0.k;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.foreground.SystemForegroundService;
import g2.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class a implements N0.b, K0.a {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f2385t = 0;

    /* renamed from: k, reason: collision with root package name */
    public final m f2386k;

    /* renamed from: l, reason: collision with root package name */
    public final e f2387l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f2388m = new Object();

    /* renamed from: n, reason: collision with root package name */
    public String f2389n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedHashMap f2390o;

    /* renamed from: p, reason: collision with root package name */
    public final HashMap f2391p;

    /* renamed from: q, reason: collision with root package name */
    public final HashSet f2392q;

    /* renamed from: r, reason: collision with root package name */
    public final c f2393r;

    /* renamed from: s, reason: collision with root package name */
    public SystemForegroundService f2394s;

    static {
        n.e("SystemFgDispatcher");
    }

    public a(Context context) {
        m Z5 = m.Z(context);
        this.f2386k = Z5;
        e eVar = Z5.f1847n;
        this.f2387l = eVar;
        this.f2389n = null;
        this.f2390o = new LinkedHashMap();
        this.f2392q = new HashSet();
        this.f2391p = new HashMap();
        this.f2393r = new c(context, eVar, this);
        Z5.f1849p.b(this);
    }

    public static Intent b(Context context, String str, h hVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", hVar.f1764a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", hVar.f1765b);
        intent.putExtra("KEY_NOTIFICATION", hVar.f1766c);
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent c(Context context, String str, h hVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", hVar.f1764a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", hVar.f1765b);
        intent.putExtra("KEY_NOTIFICATION", hVar.f1766c);
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    @Override // K0.a
    public final void a(String str, boolean z5) {
        boolean z6;
        Map.Entry entry;
        synchronized (this.f2388m) {
            try {
                i iVar = (i) this.f2391p.remove(str);
                if (iVar != null) {
                    z6 = this.f2392q.remove(iVar);
                } else {
                    z6 = false;
                }
                if (z6) {
                    this.f2393r.c(this.f2392q);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        h hVar = (h) this.f2390o.remove(str);
        if (str.equals(this.f2389n) && this.f2390o.size() > 0) {
            Iterator it = this.f2390o.entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f2389n = (String) entry.getKey();
            if (this.f2394s != null) {
                h hVar2 = (h) entry.getValue();
                SystemForegroundService systemForegroundService = this.f2394s;
                int i6 = hVar2.f1764a;
                int i7 = hVar2.f1765b;
                systemForegroundService.f6662l.post(new b(systemForegroundService, i6, hVar2.f1766c, i7));
                SystemForegroundService systemForegroundService2 = this.f2394s;
                systemForegroundService2.f6662l.post(new G0.n(hVar2.f1764a, 2, systemForegroundService2));
            }
        }
        SystemForegroundService systemForegroundService3 = this.f2394s;
        if (hVar != null && systemForegroundService3 != null) {
            n.c().a(new Throwable[0]);
            systemForegroundService3.f6662l.post(new G0.n(hVar.f1764a, 2, systemForegroundService3));
        }
    }

    @Override // N0.b
    public final void d(ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                n.c().a(new Throwable[0]);
                m mVar = this.f2386k;
                mVar.f1847n.o(new k(mVar, (String) obj, true));
            }
        }
    }

    public final void f(Intent intent) {
        int i6 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        n.c().a(new Throwable[0]);
        if (notification != null && this.f2394s != null) {
            h hVar = new h(intExtra, notification, intExtra2);
            LinkedHashMap linkedHashMap = this.f2390o;
            linkedHashMap.put(stringExtra, hVar);
            if (TextUtils.isEmpty(this.f2389n)) {
                this.f2389n = stringExtra;
                SystemForegroundService systemForegroundService = this.f2394s;
                systemForegroundService.f6662l.post(new b(systemForegroundService, intExtra, notification, intExtra2));
                return;
            }
            SystemForegroundService systemForegroundService2 = this.f2394s;
            systemForegroundService2.f6662l.post(new D.b(systemForegroundService2, intExtra, notification, 1));
            if (intExtra2 != 0 && Build.VERSION.SDK_INT >= 29) {
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    i6 |= ((h) ((Map.Entry) it.next()).getValue()).f1765b;
                }
                h hVar2 = (h) linkedHashMap.get(this.f2389n);
                if (hVar2 != null) {
                    SystemForegroundService systemForegroundService3 = this.f2394s;
                    systemForegroundService3.f6662l.post(new b(systemForegroundService3, hVar2.f1764a, hVar2.f1766c, i6));
                }
            }
        }
    }

    public final void g() {
        this.f2394s = null;
        synchronized (this.f2388m) {
            this.f2393r.d();
        }
        this.f2386k.f1849p.f(this);
    }

    @Override // N0.b
    public final void e(List list) {
    }
}
