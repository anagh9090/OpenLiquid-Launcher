package androidx.work.impl.background.systemalarm;

import J0.n;
import R0.l;
import android.content.Intent;
import android.os.PowerManager;
import androidx.lifecycle.LifecycleService;
import java.util.HashMap;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SystemAlarmService extends LifecycleService {

    /* renamed from: l, reason: collision with root package name */
    public g f6605l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6606m;

    static {
        n.e("SystemAlarmService");
    }

    public final void b() {
        this.f6606m = true;
        n.c().a(new Throwable[0]);
        WeakHashMap weakHashMap = l.f2881a;
        HashMap hashMap = new HashMap();
        WeakHashMap weakHashMap2 = l.f2881a;
        synchronized (weakHashMap2) {
            hashMap.putAll(weakHashMap2);
        }
        for (PowerManager.WakeLock wakeLock : hashMap.keySet()) {
            if (wakeLock != null && wakeLock.isHeld()) {
                String.format("WakeLock held for %s", hashMap.get(wakeLock));
                n c6 = n.c();
                WeakHashMap weakHashMap3 = l.f2881a;
                c6.f(new Throwable[0]);
            }
        }
        stopSelf();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        g gVar = new g(this);
        this.f6605l = gVar;
        if (gVar.f6641t != null) {
            n.c().b(new Throwable[0]);
        } else {
            gVar.f6641t = this;
        }
        this.f6606m = false;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f6606m = true;
        this.f6605l.e();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i6, int i7) {
        super.onStartCommand(intent, i6, i7);
        if (this.f6606m) {
            n.c().d(new Throwable[0]);
            this.f6605l.e();
            g gVar = new g(this);
            this.f6605l = gVar;
            if (gVar.f6641t != null) {
                n.c().b(new Throwable[0]);
            } else {
                gVar.f6641t = this;
            }
            this.f6606m = false;
        }
        if (intent != null) {
            this.f6605l.b(i7, intent);
            return 3;
        }
        return 3;
    }
}
