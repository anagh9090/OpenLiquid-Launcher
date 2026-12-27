package androidx.media;

import android.os.Messenger;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f6328a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public Object f6329b;

    /* renamed from: c, reason: collision with root package name */
    public Messenger f6330c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat f6331d;

    public b(MediaBrowserServiceCompat mediaBrowserServiceCompat) {
        this.f6331d = mediaBrowserServiceCompat;
    }

    public void a() {
        MediaBrowserServiceCompatApi21$MediaBrowserServiceAdaptor mediaBrowserServiceCompatApi21$MediaBrowserServiceAdaptor = new MediaBrowserServiceCompatApi21$MediaBrowserServiceAdaptor(this.f6331d, this);
        this.f6329b = mediaBrowserServiceCompatApi21$MediaBrowserServiceAdaptor;
        mediaBrowserServiceCompatApi21$MediaBrowserServiceAdaptor.onCreate();
    }
}
