package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioTrack;

/* renamed from: com.google.android.gms.internal.ads.mE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0949mE {
    public static void a(AudioTrack audioTrack, YD yd) {
        AudioDeviceInfo audioDeviceInfo;
        if (yd == null) {
            audioDeviceInfo = null;
        } else {
            audioDeviceInfo = yd.f11037a;
        }
        audioTrack.setPreferredDevice(audioDeviceInfo);
    }
}
