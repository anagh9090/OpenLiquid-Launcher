package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;

/* renamed from: com.google.android.gms.internal.ads.rE */
/* loaded from: classes.dex */
public final class C1168rE {

    /* renamed from: a */
    public final AudioTrack f13948a;

    /* renamed from: b */
    public final C0363Sb f13949b;

    /* renamed from: c */
    public C1125qE f13950c = new AudioRouting.OnRoutingChangedListener() { // from class: com.google.android.gms.internal.ads.qE
        @Override // android.media.AudioRouting.OnRoutingChangedListener
        public final void onRoutingChanged(AudioRouting audioRouting) {
            C1168rE.a(C1168rE.this, audioRouting);
        }
    };

    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.android.gms.internal.ads.qE] */
    public C1168rE(AudioTrack audioTrack, C0363Sb c0363Sb) {
        this.f13948a = audioTrack;
        this.f13949b = c0363Sb;
        audioTrack.addOnRoutingChangedListener(this.f13950c, new Handler(Looper.myLooper()));
    }

    public static /* synthetic */ void a(C1168rE c1168rE, AudioRouting audioRouting) {
        c1168rE.c(audioRouting);
    }

    public void c(AudioRouting audioRouting) {
        AudioDeviceInfo routedDevice;
        AudioDeviceInfo routedDevice2;
        if (this.f13950c != null) {
            routedDevice = audioRouting.getRoutedDevice();
            if (routedDevice != null) {
                C0363Sb c0363Sb = this.f13949b;
                routedDevice2 = audioRouting.getRoutedDevice();
                c0363Sb.i(routedDevice2);
            }
        }
    }

    public void b() {
        C1125qE c1125qE = this.f13950c;
        c1125qE.getClass();
        this.f13948a.removeOnRoutingChangedListener(c1125qE);
        this.f13950c = null;
    }
}
