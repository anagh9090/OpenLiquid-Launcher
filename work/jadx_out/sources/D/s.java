package D;

import android.app.Notification;
import m3.C1956d;

/* loaded from: classes.dex */
public final class s extends u {

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f795l;

    @Override // D.u
    public final void a(C1956d c1956d) {
        new Notification.BigTextStyle((Notification.Builder) c1956d.f22833m).setBigContentTitle(null).bigText(this.f795l);
    }

    @Override // D.u
    public final String b() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }
}
