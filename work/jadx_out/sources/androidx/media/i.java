package androidx.media;

import android.os.Bundle;
import android.os.Messenger;

/* loaded from: classes.dex */
public final class i implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6347k = 1;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ I0.j f6348l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c.d f6349m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ f5.h f6350n;

    public i(f5.h hVar, I0.j jVar, String str, c.d dVar) {
        this.f6350n = hVar;
        this.f6348l = jVar;
        this.f6349m = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6347k) {
            case 0:
                if (((a) ((MediaBrowserServiceCompat) this.f6350n.f21401l).f6321l.get(((Messenger) this.f6348l.f1536l).getBinder())) != null) {
                    c.d dVar = this.f6349m;
                    if ((2 & 2) != 0) {
                        dVar.c(-1, null);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("media_item", null);
                    dVar.c(0, bundle);
                    return;
                }
                return;
            default:
                if (((a) ((MediaBrowserServiceCompat) this.f6350n.f21401l).f6321l.get(((Messenger) this.f6348l.f1536l).getBinder())) != null) {
                    this.f6349m.c(-1, null);
                    return;
                }
                return;
        }
    }

    public i(f5.h hVar, I0.j jVar, String str, Bundle bundle, c.d dVar) {
        this.f6350n = hVar;
        this.f6348l = jVar;
        this.f6349m = dVar;
    }
}
