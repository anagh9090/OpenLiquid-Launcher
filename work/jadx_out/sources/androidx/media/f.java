package androidx.media;

import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6333k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ I0.j f6334l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f6335m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f6336n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f6337o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ f5.h f6338p;

    public /* synthetic */ f(f5.h hVar, I0.j jVar, String str, int i6, int i7, Bundle bundle, int i8) {
        this.f6333k = i8;
        this.f6338p = hVar;
        this.f6334l = jVar;
        this.f6335m = str;
        this.f6336n = i6;
        this.f6337o = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6333k) {
            case 0:
                Messenger messenger = (Messenger) this.f6334l.f1536l;
                IBinder binder = messenger.getBinder();
                f5.h hVar = this.f6338p;
                ((MediaBrowserServiceCompat) hVar.f21401l).f6321l.remove(binder);
                new HashMap();
                int i6 = Build.VERSION.SDK_INT;
                String str = this.f6335m;
                if (i6 >= 28) {
                    R0.h.k(str, this.f6336n, this.f6337o);
                }
                ((MediaBrowserServiceCompat) hVar.f21401l).a();
                try {
                    Message obtain = Message.obtain();
                    obtain.what = 2;
                    obtain.arg1 = 2;
                    obtain.setData(null);
                    messenger.send(obtain);
                    return;
                } catch (RemoteException unused) {
                    return;
                }
            default:
                I0.j jVar = this.f6334l;
                IBinder binder2 = ((Messenger) jVar.f1536l).getBinder();
                f5.h hVar2 = this.f6338p;
                ((MediaBrowserServiceCompat) hVar2.f21401l).f6321l.remove(binder2);
                MediaBrowserServiceCompat mediaBrowserServiceCompat = (MediaBrowserServiceCompat) hVar2.f21401l;
                a aVar = new a(mediaBrowserServiceCompat, this.f6335m, this.f6336n, this.f6337o, jVar);
                mediaBrowserServiceCompat.f6321l.put(binder2, aVar);
                try {
                    binder2.linkToDeath(aVar, 0);
                    return;
                } catch (RemoteException unused2) {
                    return;
                }
        }
    }
}
