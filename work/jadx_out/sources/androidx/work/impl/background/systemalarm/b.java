package androidx.work.impl.background.systemalarm;

import J0.n;
import K0.m;
import Q0.i;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import k0.AbstractC1854a;

/* loaded from: classes.dex */
public final class b implements K0.a {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f6608n = 0;

    /* renamed from: k, reason: collision with root package name */
    public final Context f6609k;

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f6610l = new HashMap();

    /* renamed from: m, reason: collision with root package name */
    public final Object f6611m = new Object();

    static {
        n.e("CommandHandler");
    }

    public b(Context context) {
        this.f6609k = context;
    }

    public static Intent b(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent c(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    @Override // K0.a
    public final void a(String str, boolean z5) {
        synchronized (this.f6611m) {
            try {
                K0.a aVar = (K0.a) this.f6610l.remove(str);
                if (aVar != null) {
                    aVar.a(str, z5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d() {
        boolean z5;
        synchronized (this.f6611m) {
            z5 = !this.f6610l.isEmpty();
        }
        return z5;
    }

    public final void e(Intent intent, int i6, g gVar) {
        boolean z5;
        int i7 = 4;
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            n c6 = n.c();
            String.format("Handling constraints changed %s", intent);
            c6.a(new Throwable[0]);
            d dVar = new d(this.f6609k, i6, gVar);
            ArrayList d6 = gVar.f6636o.f1846m.t().d();
            int i8 = ConstraintProxy.f6603a;
            int size = d6.size();
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = false;
            int i9 = 0;
            while (i9 < size) {
                Object obj = d6.get(i9);
                i9++;
                J0.c cVar = ((i) obj).f2683j;
                z6 |= cVar.f1755d;
                z7 |= cVar.f1753b;
                z8 |= cVar.e;
                if (cVar.f1752a != 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z9 |= z5;
                if (z6 && z7 && z8 && z9) {
                    break;
                }
            }
            int i10 = ConstraintProxyUpdateReceiver.f6604a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            Context context = dVar.f6616a;
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z6).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z7).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z8).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z9);
            context.sendBroadcast(intent2);
            N0.c cVar2 = dVar.f6618c;
            cVar2.c(d6);
            ArrayList arrayList = new ArrayList(d6.size());
            long currentTimeMillis = System.currentTimeMillis();
            int size2 = d6.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj2 = d6.get(i11);
                i11++;
                i iVar = (i) obj2;
                String str = iVar.f2676a;
                if (currentTimeMillis >= iVar.a() && (!iVar.b() || cVar2.a(str))) {
                    arrayList.add(iVar);
                }
            }
            int size3 = arrayList.size();
            int i12 = 0;
            while (i12 < size3) {
                Object obj3 = arrayList.get(i12);
                i12++;
                Intent b2 = b(context, ((i) obj3).f2676a);
                int i13 = d.f6615d;
                n.c().a(new Throwable[0]);
                gVar.f(new D.b(gVar, b2, dVar.f6617b, i7));
            }
            cVar2.d();
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            n c7 = n.c();
            String.format("Handling reschedule %s, %s", intent, Integer.valueOf(i6));
            c7.a(new Throwable[0]);
            gVar.f6636o.c0();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras != null && !extras.isEmpty() && extras.get(strArr[0]) != null) {
            if ("ACTION_SCHEDULE_WORK".equals(action)) {
                String string = intent.getExtras().getString("KEY_WORKSPEC_ID");
                n.c().a(new Throwable[0]);
                WorkDatabase workDatabase = gVar.f6636o.f1846m;
                workDatabase.c();
                try {
                    i h6 = workDatabase.t().h(string);
                    if (h6 == null) {
                        n.c().f(new Throwable[0]);
                        return;
                    }
                    if (AbstractC1854a.d(h6.f2677b)) {
                        n.c().f(new Throwable[0]);
                        return;
                    }
                    long a6 = h6.a();
                    boolean b6 = h6.b();
                    Context context2 = this.f6609k;
                    m mVar = gVar.f6636o;
                    if (!b6) {
                        n.c().a(new Throwable[0]);
                        a.b(context2, mVar, string, a6);
                    } else {
                        n.c().a(new Throwable[0]);
                        a.b(context2, mVar, string, a6);
                        Intent intent3 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                        intent3.setAction("ACTION_CONSTRAINTS_CHANGED");
                        gVar.f(new D.b(gVar, intent3, i6, i7));
                    }
                    workDatabase.m();
                    return;
                } finally {
                    workDatabase.j();
                }
            }
            if ("ACTION_DELAY_MET".equals(action)) {
                Bundle extras2 = intent.getExtras();
                synchronized (this.f6611m) {
                    try {
                        String string2 = extras2.getString("KEY_WORKSPEC_ID");
                        n.c().a(new Throwable[0]);
                        if (!this.f6610l.containsKey(string2)) {
                            e eVar = new e(this.f6609k, i6, string2, gVar);
                            this.f6610l.put(string2, eVar);
                            eVar.c();
                        } else {
                            n.c().a(new Throwable[0]);
                        }
                    } finally {
                    }
                }
                return;
            }
            if ("ACTION_STOP_WORK".equals(action)) {
                String string3 = intent.getExtras().getString("KEY_WORKSPEC_ID");
                n.c().a(new Throwable[0]);
                gVar.f6636o.e0(string3);
                int i14 = a.f6607a;
                g2.e q5 = gVar.f6636o.f1846m.q();
                Q0.d y5 = q5.y(string3);
                if (y5 != null) {
                    a.a(y5.f2669b, this.f6609k, string3);
                    n.c().a(new Throwable[0]);
                    q5.H(string3);
                }
                gVar.a(string3, false);
                return;
            }
            if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
                Bundle extras3 = intent.getExtras();
                String string4 = extras3.getString("KEY_WORKSPEC_ID");
                boolean z10 = extras3.getBoolean("KEY_NEEDS_RESCHEDULE");
                n c8 = n.c();
                String.format("Handling onExecutionCompleted %s, %s", intent, Integer.valueOf(i6));
                c8.a(new Throwable[0]);
                a(string4, z10);
                return;
            }
            n c9 = n.c();
            String.format("Ignoring intent %s", intent);
            c9.f(new Throwable[0]);
            return;
        }
        n.c().b(new Throwable[0]);
    }
}
