package android.support.v4.media;

import A1.p;
import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.view.KeyEvent;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import m2.h;

/* loaded from: classes.dex */
public final class f extends MediaBrowser.ConnectionCallback {

    /* renamed from: a, reason: collision with root package name */
    public final R0.f f4734a;

    public f(R0.f fVar) {
        this.f4734a = fVar;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [android.support.v4.media.session.a, java.lang.Object] */
    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnected() {
        Context context;
        MediaSessionCompat$Token mediaSessionCompat$Token;
        android.support.v4.media.session.e eVar;
        MediaBrowser mediaBrowser;
        Bundle extras;
        android.support.v4.media.session.c cVar;
        MediaSessionCompat$Token mediaSessionCompat$Token2;
        boolean z5 = false;
        p pVar = (p) this.f4734a.f2873l;
        b bVar = (b) pVar.f53l;
        MediaSessionCompat$Token mediaSessionCompat$Token3 = null;
        if (bVar != null && (extras = (mediaBrowser = bVar.f4727b).getExtras()) != null) {
            extras.getInt("extra_service_version", 0);
            IBinder binder = extras.getBinder("extra_messenger");
            if (binder != null) {
                h hVar = new h(14, z5);
                hVar.f22687l = new Messenger(binder);
                hVar.f22688m = bVar.f4728c;
                bVar.f4730f = hVar;
                a aVar = bVar.f4729d;
                Messenger messenger = new Messenger(aVar);
                bVar.g = messenger;
                aVar.getClass();
                aVar.f4725b = new WeakReference(messenger);
                try {
                    h hVar2 = bVar.f4730f;
                    Context context2 = bVar.f4726a;
                    Messenger messenger2 = bVar.g;
                    hVar2.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putString("data_package_name", context2.getPackageName());
                    bundle.putBundle("data_root_hints", (Bundle) hVar2.f22688m);
                    hVar2.d0(6, bundle, messenger2);
                } catch (RemoteException unused) {
                }
            }
            IBinder binder2 = extras.getBinder("extra_session_binder");
            int i6 = android.support.v4.media.session.b.f4762k;
            if (binder2 == null) {
                cVar = null;
            } else {
                IInterface queryLocalInterface = binder2.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                if (queryLocalInterface != null && (queryLocalInterface instanceof android.support.v4.media.session.c)) {
                    cVar = (android.support.v4.media.session.c) queryLocalInterface;
                } else {
                    ?? obj = new Object();
                    obj.f4761k = binder2;
                    cVar = obj;
                }
            }
            if (cVar != null) {
                MediaSession.Token sessionToken = mediaBrowser.getSessionToken();
                if (sessionToken != null) {
                    mediaSessionCompat$Token2 = new MediaSessionCompat$Token(sessionToken, cVar);
                } else {
                    mediaSessionCompat$Token2 = null;
                }
                bVar.f4731h = mediaSessionCompat$Token2;
            }
        }
        try {
            context = (Context) pVar.f54m;
            b bVar2 = ((e) pVar.f57p).f4733a;
            if (bVar2.f4731h == null) {
                MediaSession.Token sessionToken2 = bVar2.f4727b.getSessionToken();
                if (sessionToken2 != null) {
                    mediaSessionCompat$Token3 = new MediaSessionCompat$Token(sessionToken2, null);
                }
                bVar2.f4731h = mediaSessionCompat$Token3;
            }
            mediaSessionCompat$Token = bVar2.f4731h;
            new HashSet();
        } catch (RemoteException unused2) {
        }
        if (mediaSessionCompat$Token != null) {
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 24) {
                eVar = new android.support.v4.media.session.e(context, mediaSessionCompat$Token);
            } else if (i7 >= 23) {
                eVar = new android.support.v4.media.session.e(context, mediaSessionCompat$Token);
            } else {
                eVar = new android.support.v4.media.session.e(context, mediaSessionCompat$Token);
            }
            KeyEvent keyEvent = (KeyEvent) ((Intent) pVar.f55n).getParcelableExtra("android.intent.extra.KEY_EVENT");
            if (keyEvent != null) {
                eVar.f4765a.dispatchMediaButtonEvent(keyEvent);
                pVar.e();
                return;
            }
            throw new IllegalArgumentException("KeyEvent may not be null");
        }
        throw new IllegalArgumentException("sessionToken must not be null");
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnectionFailed() {
        p pVar = (p) this.f4734a.f2873l;
        Object obj = pVar.f53l;
        pVar.e();
    }

    @Override // android.media.browse.MediaBrowser.ConnectionCallback
    public final void onConnectionSuspended() {
        p pVar = (p) this.f4734a.f2873l;
        b bVar = (b) pVar.f53l;
        if (bVar != null) {
            bVar.f4730f = null;
            bVar.g = null;
            bVar.f4731h = null;
            a aVar = bVar.f4729d;
            aVar.getClass();
            aVar.f4725b = new WeakReference(null);
        }
        pVar.e();
    }
}
