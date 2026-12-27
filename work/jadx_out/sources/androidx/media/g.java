package androidx.media;

import android.os.IBinder;
import android.os.Messenger;

/* loaded from: classes.dex */
public final class g implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6339k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ I0.j f6340l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ f5.h f6341m;

    public /* synthetic */ g(f5.h hVar, I0.j jVar, int i6) {
        this.f6339k = i6;
        this.f6341m = hVar;
        this.f6340l = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6339k) {
            case 0:
                a aVar = (a) ((MediaBrowserServiceCompat) this.f6341m.f21401l).f6321l.remove(((Messenger) this.f6340l.f1536l).getBinder());
                if (aVar != null) {
                    ((Messenger) aVar.f6325b.f1536l).getBinder().unlinkToDeath(aVar, 0);
                    return;
                }
                return;
            default:
                IBinder binder = ((Messenger) this.f6340l.f1536l).getBinder();
                a aVar2 = (a) ((MediaBrowserServiceCompat) this.f6341m.f21401l).f6321l.remove(binder);
                if (aVar2 != null) {
                    binder.unlinkToDeath(aVar2, 0);
                    return;
                }
                return;
        }
    }
}
