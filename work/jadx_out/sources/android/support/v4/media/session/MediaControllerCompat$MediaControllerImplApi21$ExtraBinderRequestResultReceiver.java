package android.support.v4.media.session;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver extends ResultReceiver {

    /* renamed from: k, reason: collision with root package name */
    public WeakReference f4735k;

    /* JADX WARN: Type inference failed for: r3v3, types: [android.support.v4.media.session.a, java.lang.Object] */
    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i6, Bundle bundle) {
        c cVar;
        e eVar = (e) this.f4735k.get();
        if (eVar != null && bundle != null) {
            synchronized (eVar.f4766b) {
                MediaSessionCompat$Token mediaSessionCompat$Token = eVar.e;
                IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                int i7 = b.f4762k;
                if (binder == null) {
                    cVar = null;
                } else {
                    IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                    if (queryLocalInterface != null && (queryLocalInterface instanceof c)) {
                        cVar = (c) queryLocalInterface;
                    } else {
                        ?? obj = new Object();
                        obj.f4761k = binder;
                        cVar = obj;
                    }
                }
                mediaSessionCompat$Token.f4740l = cVar;
                MediaSessionCompat$Token mediaSessionCompat$Token2 = eVar.e;
                bundle.getBundle("android.support.v4.media.session.SESSION_TOKEN2_BUNDLE");
                mediaSessionCompat$Token2.getClass();
                eVar.a();
            }
        }
    }
}
