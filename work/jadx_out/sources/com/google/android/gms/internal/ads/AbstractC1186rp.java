package com.google.android.gms.internal.ads;

import android.app.ActivityOptions;
import android.app.WallpaperManager;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.MediaDrmResetException;
import android.view.View;
import android.view.WindowInsets;
import com.luutinhit.launcher6.Launcher;

/* renamed from: com.google.android.gms.internal.ads.rp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1186rp {
    public static /* bridge */ /* synthetic */ boolean A(Throwable th) {
        return th instanceof MediaDrmResetException;
    }

    public static /* bridge */ /* synthetic */ ActivityOptions g(View view, int i6, int i7) {
        return ActivityOptions.makeClipRevealAnimation(view, 0, 0, i6, i7);
    }

    public static /* bridge */ /* synthetic */ AudioDeviceInfo h(Object obj) {
        return (AudioDeviceInfo) obj;
    }

    public static /* synthetic */ AudioTrack.Builder i() {
        return new AudioTrack.Builder();
    }

    public static /* bridge */ /* synthetic */ WindowInsets o(View view) {
        return view.getRootWindowInsets();
    }

    public static /* bridge */ /* synthetic */ Object q(Launcher launcher) {
        return launcher.getSystemService(WallpaperManager.class);
    }

    public static /* synthetic */ void r() {
    }
}
