package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;

/* renamed from: com.google.android.gms.internal.ads.kE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0861kE {
    /* JADX WARN: Type inference failed for: r0v2, types: [Z0.h, java.lang.Object] */
    public static ZD a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z5) {
        boolean isOffloadedPlaybackSupported;
        isOffloadedPlaybackSupported = AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes);
        if (!isOffloadedPlaybackSupported) {
            return ZD.f11186d;
        }
        ?? obj = new Object();
        obj.f4221a = true;
        obj.f4223c = z5;
        return obj.b();
    }
}
