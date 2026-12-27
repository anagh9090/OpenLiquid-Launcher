package androidx.media;

import android.os.Build;
import android.os.IBinder;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class a implements IBinder.DeathRecipient {

    /* renamed from: a, reason: collision with root package name */
    public final String f6324a;

    /* renamed from: b, reason: collision with root package name */
    public final I0.j f6325b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f6326c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaBrowserServiceCompat f6327d;

    public a(MediaBrowserServiceCompat mediaBrowserServiceCompat, String str, int i6, int i7, I0.j jVar) {
        this.f6327d = mediaBrowserServiceCompat;
        this.f6324a = str;
        if (Build.VERSION.SDK_INT >= 28) {
            R0.h.k(str, i6, i7);
        }
        this.f6325b = jVar;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        MediaBrowserServiceCompat mediaBrowserServiceCompat = this.f6327d;
        mediaBrowserServiceCompat.f6322m.post(new A3.h(27, this));
    }
}
