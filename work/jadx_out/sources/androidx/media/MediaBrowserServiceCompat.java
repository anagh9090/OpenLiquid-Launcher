package androidx.media;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.service.media.MediaBrowserService;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import r.C2039e;
import r.C2044j;

/* loaded from: classes.dex */
public abstract class MediaBrowserServiceCompat extends Service {

    /* renamed from: k, reason: collision with root package name */
    public b f6320k;

    /* renamed from: l, reason: collision with root package name */
    public final C2039e f6321l = new C2044j(0);

    /* renamed from: m, reason: collision with root package name */
    public final androidx.appcompat.app.e f6322m = new androidx.appcompat.app.e(this);

    static {
        Log.isLoggable("MBServiceCompat", 3);
    }

    public abstract c2.a a();

    public abstract void b();

    @Override // android.app.Service
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return ((MediaBrowserService) this.f6320k.f6329b).onBind(intent);
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 28) {
            this.f6320k = new d(this);
        } else if (i6 >= 26) {
            this.f6320k = new d(this);
        } else if (i6 >= 23) {
            this.f6320k = new c(this);
        } else {
            this.f6320k = new b(this);
        }
        this.f6320k.a();
    }
}
