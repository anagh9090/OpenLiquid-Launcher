package androidx.media;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class h implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f6342k = 1;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ I0.j f6343l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ f5.h f6344m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f6345n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f6346o;

    public h(f5.h hVar, I0.j jVar, String str, IBinder iBinder) {
        this.f6344m = hVar;
        this.f6343l = jVar;
        this.f6345n = str;
        this.f6346o = iBinder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6342k) {
            case 0:
                IBinder binder = ((Messenger) this.f6343l.f1536l).getBinder();
                f5.h hVar = this.f6344m;
                a aVar = (a) ((MediaBrowserServiceCompat) hVar.f21401l).f6321l.get(binder);
                if (aVar != null) {
                    ((MediaBrowserServiceCompat) hVar.f21401l).getClass();
                    HashMap hashMap = aVar.f6326c;
                    String str = (String) this.f6345n;
                    IBinder iBinder = (IBinder) this.f6346o;
                    if (iBinder == null) {
                        hashMap.remove(str);
                        return;
                    }
                    List list = (List) hashMap.get(str);
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (iBinder == ((N.a) it.next()).f2164a) {
                                it.remove();
                            }
                        }
                        if (list.size() == 0) {
                            hashMap.remove(str);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                IBinder binder2 = ((Messenger) this.f6343l.f1536l).getBinder();
                f5.h hVar2 = this.f6344m;
                if (((a) ((MediaBrowserServiceCompat) hVar2.f21401l).f6321l.get(binder2)) == null) {
                    Objects.toString((Bundle) this.f6345n);
                    return;
                } else {
                    ((MediaBrowserServiceCompat) hVar2.f21401l).getClass();
                    ((c.d) this.f6346o).c(-1, null);
                    return;
                }
        }
    }

    public h(f5.h hVar, I0.j jVar, String str, Bundle bundle, c.d dVar) {
        this.f6344m = hVar;
        this.f6343l = jVar;
        this.f6345n = bundle;
        this.f6346o = dVar;
    }
}
