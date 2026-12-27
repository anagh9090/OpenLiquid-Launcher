package androidx.media;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Messenger;
import android.service.media.MediaBrowserService;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class MediaBrowserServiceCompatApi21$MediaBrowserServiceAdaptor extends MediaBrowserService {

    /* renamed from: k, reason: collision with root package name */
    public final b f6323k;

    public MediaBrowserServiceCompatApi21$MediaBrowserServiceAdaptor(Context context, b bVar) {
        attachBaseContext(context);
        this.f6323k = bVar;
    }

    @Override // android.service.media.MediaBrowserService
    public final MediaBrowserService.BrowserRoot onGetRoot(String str, int i6, Bundle bundle) {
        Bundle bundle2;
        android.support.v4.media.session.i.k(bundle);
        if (bundle == null) {
            bundle2 = null;
        } else {
            bundle2 = new Bundle(bundle);
        }
        b bVar = this.f6323k;
        MediaBrowserServiceCompat mediaBrowserServiceCompat = bVar.f6331d;
        if (bundle2 != null && bundle2.getInt("extra_client_version", 0) != 0) {
            bundle2.remove("extra_client_version");
            bVar.f6330c = new Messenger(mediaBrowserServiceCompat.f6322m);
            Bundle bundle3 = new Bundle();
            bundle3.putInt("extra_service_version", 2);
            bundle3.putBinder("extra_messenger", bVar.f6330c.getBinder());
            bVar.f6328a.add(bundle3);
        }
        new HashMap();
        if (Build.VERSION.SDK_INT >= 28) {
            R0.h.k(str, -1, i6);
        }
        mediaBrowserServiceCompat.a();
        return null;
    }

    @Override // android.service.media.MediaBrowserService
    public final void onLoadChildren(String str, MediaBrowserService.Result result) {
        b bVar = this.f6323k;
        bVar.getClass();
        bVar.f6331d.b();
    }
}
