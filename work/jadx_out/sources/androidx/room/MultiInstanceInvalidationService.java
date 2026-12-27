package androidx.room;

import I4.d;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.util.LinkedHashMap;
import s0.BinderC2108j;
import s0.RemoteCallbackListC2109k;

/* loaded from: classes.dex */
public final class MultiInstanceInvalidationService extends Service {

    /* renamed from: k, reason: collision with root package name */
    public int f6499k;

    /* renamed from: l, reason: collision with root package name */
    public final LinkedHashMap f6500l = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final RemoteCallbackListC2109k f6501m = new RemoteCallbackListC2109k(this);

    /* renamed from: n, reason: collision with root package name */
    public final BinderC2108j f6502n = new BinderC2108j(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        d.e(intent, "intent");
        return this.f6502n;
    }
}
