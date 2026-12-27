package P0;

import android.app.Notification;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;

/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f2395k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Notification f2396l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f2397m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ SystemForegroundService f2398n;

    public b(SystemForegroundService systemForegroundService, int i6, Notification notification, int i7) {
        this.f2398n = systemForegroundService;
        this.f2395k = i6;
        this.f2396l = notification;
        this.f2397m = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i6 = Build.VERSION.SDK_INT;
        Notification notification = this.f2396l;
        int i7 = this.f2395k;
        SystemForegroundService systemForegroundService = this.f2398n;
        if (i6 >= 29) {
            systemForegroundService.startForeground(i7, notification, this.f2397m);
        } else {
            systemForegroundService.startForeground(i7, notification);
        }
    }
}
