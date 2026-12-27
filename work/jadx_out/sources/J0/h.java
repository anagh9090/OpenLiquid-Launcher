package J0;

import android.app.Notification;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f1764a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1765b;

    /* renamed from: c, reason: collision with root package name */
    public final Notification f1766c;

    public h(int i6, Notification notification, int i7) {
        this.f1764a = i6;
        this.f1766c = notification;
        this.f1765b = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f1764a != hVar.f1764a || this.f1765b != hVar.f1765b) {
            return false;
        }
        return this.f1766c.equals(hVar.f1766c);
    }

    public final int hashCode() {
        return this.f1766c.hashCode() + (((this.f1764a * 31) + this.f1765b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f1764a + ", mForegroundServiceType=" + this.f1765b + ", mNotification=" + this.f1766c + '}';
    }
}
