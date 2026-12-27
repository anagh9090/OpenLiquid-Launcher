package androidx.browser.trusted;

import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.support.v4.media.session.d;
import java.util.Locale;
import q.InterfaceC2020a;

/* loaded from: classes.dex */
public abstract class TrustedWebActivityService extends Service {

    /* renamed from: k, reason: collision with root package name */
    public NotificationManager f5300k;

    /* renamed from: l, reason: collision with root package name */
    public int f5301l = -1;

    /* renamed from: m, reason: collision with root package name */
    public final d f5302m = new d(this);

    public static String a(String str) {
        return str.toLowerCase(Locale.ROOT).replace(' ', '_') + "_channel_id";
    }

    public abstract InterfaceC2020a b();

    public final int c() {
        try {
            Bundle bundle = getPackageManager().getServiceInfo(new ComponentName(this, getClass()), 128).metaData;
            if (bundle == null) {
                return -1;
            }
            return bundle.getInt("android.support.customtabs.trusted.SMALL_ICON", -1);
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f5302m;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.f5300k = (NotificationManager) getSystemService("notification");
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        this.f5301l = -1;
        return super.onUnbind(intent);
    }
}
