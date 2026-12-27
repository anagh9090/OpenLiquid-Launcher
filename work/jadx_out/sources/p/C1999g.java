package p;

import android.app.PendingIntent;
import android.os.IBinder;

/* renamed from: p.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1999g {

    /* renamed from: a, reason: collision with root package name */
    public final a.b f23389a;

    /* renamed from: b, reason: collision with root package name */
    public final PendingIntent f23390b;

    public C1999g(a.b bVar, PendingIntent pendingIntent) {
        if (bVar == null && pendingIntent == null) {
            throw new IllegalStateException("CustomTabsSessionToken must have either a session id or a callback (or both).");
        }
        this.f23389a = bVar;
        this.f23390b = pendingIntent;
    }

    public final boolean equals(Object obj) {
        boolean z5;
        if (obj instanceof C1999g) {
            C1999g c1999g = (C1999g) obj;
            PendingIntent pendingIntent = c1999g.f23390b;
            boolean z6 = true;
            PendingIntent pendingIntent2 = this.f23390b;
            if (pendingIntent2 == null) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (pendingIntent != null) {
                z6 = false;
            }
            if (z5 == z6) {
                if (pendingIntent2 != null) {
                    return pendingIntent2.equals(pendingIntent);
                }
                a.b bVar = this.f23389a;
                if (bVar != null) {
                    IBinder asBinder = bVar.asBinder();
                    a.b bVar2 = c1999g.f23389a;
                    if (bVar2 != null) {
                        return asBinder.equals(bVar2.asBinder());
                    }
                    throw new IllegalStateException("CustomTabSessionToken must have valid binder or pending session");
                }
                throw new IllegalStateException("CustomTabSessionToken must have valid binder or pending session");
            }
        }
        return false;
    }

    public final int hashCode() {
        PendingIntent pendingIntent = this.f23390b;
        if (pendingIntent != null) {
            return pendingIntent.hashCode();
        }
        a.b bVar = this.f23389a;
        if (bVar != null) {
            return bVar.asBinder().hashCode();
        }
        throw new IllegalStateException("CustomTabSessionToken must have valid binder or pending session");
    }
}
