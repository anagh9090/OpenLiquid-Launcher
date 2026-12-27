package androidx.work.impl.foreground;

import B3.g;
import J0.n;
import K0.m;
import P0.a;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleService;
import java.util.UUID;

/* loaded from: classes.dex */
public class SystemForegroundService extends LifecycleService {

    /* renamed from: l, reason: collision with root package name */
    public Handler f6662l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6663m;

    /* renamed from: n, reason: collision with root package name */
    public a f6664n;

    /* renamed from: o, reason: collision with root package name */
    public NotificationManager f6665o;

    static {
        n.e("SystemFgService");
    }

    public final void b() {
        this.f6662l = new Handler(Looper.getMainLooper());
        this.f6665o = (NotificationManager) getApplicationContext().getSystemService("notification");
        a aVar = new a(getApplicationContext());
        this.f6664n = aVar;
        if (aVar.f2394s != null) {
            n.c().b(new Throwable[0]);
        } else {
            aVar.f2394s = this;
        }
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        b();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f6664n.g();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i6, int i7) {
        super.onStartCommand(intent, i6, i7);
        if (this.f6663m) {
            n.c().d(new Throwable[0]);
            this.f6664n.g();
            b();
            this.f6663m = false;
        }
        if (intent != null) {
            a aVar = this.f6664n;
            aVar.getClass();
            String action = intent.getAction();
            boolean equals = "ACTION_START_FOREGROUND".equals(action);
            int i8 = a.f2385t;
            m mVar = aVar.f2386k;
            if (equals) {
                n c6 = n.c();
                String.format("Started foreground service %s", intent);
                c6.d(new Throwable[0]);
                aVar.f2387l.o(new g(aVar, mVar.f1846m, intent.getStringExtra("KEY_WORKSPEC_ID"), 9));
                aVar.f(intent);
                return 3;
            }
            if ("ACTION_NOTIFY".equals(action)) {
                aVar.f(intent);
                return 3;
            }
            if ("ACTION_CANCEL_WORK".equals(action)) {
                n c7 = n.c();
                String.format("Stopping foreground work for %s", intent);
                c7.d(new Throwable[0]);
                String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
                if (stringExtra != null && !TextUtils.isEmpty(stringExtra)) {
                    UUID fromString = UUID.fromString(stringExtra);
                    mVar.getClass();
                    mVar.f1847n.o(new R0.a(mVar, fromString));
                    return 3;
                }
                return 3;
            }
            if ("ACTION_STOP_FOREGROUND".equals(action)) {
                n.c().d(new Throwable[0]);
                SystemForegroundService systemForegroundService = aVar.f2394s;
                if (systemForegroundService != null) {
                    systemForegroundService.f6663m = true;
                    n.c().a(new Throwable[0]);
                    if (Build.VERSION.SDK_INT >= 26) {
                        systemForegroundService.stopForeground(true);
                    }
                    systemForegroundService.stopSelf();
                    return 3;
                }
                return 3;
            }
            return 3;
        }
        return 3;
    }
}
