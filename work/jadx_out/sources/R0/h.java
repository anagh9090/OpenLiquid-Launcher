package R0;

import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.media.session.MediaSessionManager;

/* loaded from: classes.dex */
public abstract /* synthetic */ class h {
    public static /* bridge */ /* synthetic */ ImageDecoder.Source f(Object obj) {
        return (ImageDecoder.Source) obj;
    }

    public static /* bridge */ /* synthetic */ AnimatedImageDrawable i(Drawable drawable) {
        return (AnimatedImageDrawable) drawable;
    }

    public static /* synthetic */ MediaSessionManager.RemoteUserInfo k(String str, int i6, int i7) {
        return new MediaSessionManager.RemoteUserInfo(str, i6, i7);
    }

    public static /* bridge */ /* synthetic */ void x(Object obj) {
    }

    public static /* bridge */ /* synthetic */ boolean y(Drawable drawable) {
        return drawable instanceof AnimatedImageDrawable;
    }
}
