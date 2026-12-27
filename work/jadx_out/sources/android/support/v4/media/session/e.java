package android.support.v4.media.session;

import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.ResultReceiver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final MediaController f4765a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4766b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f4767c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f4768d = new HashMap();
    public final MediaSessionCompat$Token e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver, android.os.ResultReceiver] */
    public e(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.e = mediaSessionCompat$Token;
        MediaController mediaController = new MediaController(context, (MediaSession.Token) mediaSessionCompat$Token.f4739k);
        this.f4765a = mediaController;
        if (mediaSessionCompat$Token.f4740l == null) {
            ?? resultReceiver = new ResultReceiver(null);
            resultReceiver.f4735k = new WeakReference(this);
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, resultReceiver);
        }
    }

    public final void a() {
        if (this.e.f4740l == null) {
            return;
        }
        ArrayList arrayList = this.f4767c;
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            arrayList.clear();
        } else {
            if (it.next() == null) {
                this.f4768d.put(null, new d());
                throw null;
            }
            throw new ClassCastException();
        }
    }
}
