package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;

/* renamed from: com.google.android.gms.internal.ads.lE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0905lE {
    /* JADX WARN: Type inference failed for: r5v1, types: [Z0.h, java.lang.Object] */
    public static ZD a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z5) {
        int playbackOffloadSupport;
        playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        if (playbackOffloadSupport == 0) {
            return ZD.f11186d;
        }
        ?? obj = new Object();
        boolean z6 = false;
        if (AbstractC1230sp.f14158a > 32 && playbackOffloadSupport == 2) {
            z6 = true;
        }
        obj.f4221a = true;
        obj.f4222b = z6;
        obj.f4223c = z5;
        return obj.b();
    }
}
