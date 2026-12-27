package androidx.media;

import android.service.media.MediaBrowserService;

/* loaded from: classes.dex */
class MediaBrowserServiceCompatApi23$MediaBrowserServiceAdaptor extends MediaBrowserServiceCompatApi21$MediaBrowserServiceAdaptor {
    @Override // android.service.media.MediaBrowserService
    public final void onLoadItem(String str, MediaBrowserService.Result result) {
        c cVar = (c) this.f6323k;
        j jVar = new j(0, result);
        MediaBrowserServiceCompat mediaBrowserServiceCompat = cVar.e;
        ((MediaBrowserService.Result) jVar.f6352l).sendResult(null);
    }
}
