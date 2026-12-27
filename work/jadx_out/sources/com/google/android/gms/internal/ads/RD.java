package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;

/* loaded from: classes.dex */
public abstract class RD {
    public static int a(int i6, int i7, C0946mB c0946mB) {
        boolean isDirectPlaybackSupported;
        for (int i8 = 10; i8 > 0; i8--) {
            int o5 = AbstractC1230sp.o(i8);
            if (o5 != 0) {
                isDirectPlaybackSupported = AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i6).setSampleRate(i7).setChannelMask(o5).build(), (AudioAttributes) c0946mB.a().f7545l);
                if (isDirectPlaybackSupported) {
                    return i8;
                }
            }
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.ou, com.google.android.gms.internal.ads.lu] */
    public static AbstractC1191ru b(C0946mB c0946mB) {
        boolean isDirectPlaybackSupported;
        ?? abstractC0928lu = new AbstractC0928lu(4);
        Nu nu = UD.e;
        Lu lu = nu.f9518l;
        if (lu == null) {
            Lu lu2 = new Lu(nu, new Mu(0, nu.f9522p, nu.f9521o));
            nu.f9518l = lu2;
            lu = lu2;
        }
        Wu h6 = lu.h();
        while (h6.hasNext()) {
            Integer num = (Integer) h6.next();
            int intValue = num.intValue();
            if (AbstractC1230sp.f14158a >= AbstractC1230sp.n(intValue)) {
                isDirectPlaybackSupported = AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(48000).build(), (AudioAttributes) c0946mB.a().f7545l);
                if (isDirectPlaybackSupported) {
                    abstractC0928lu.a(num);
                }
            }
        }
        abstractC0928lu.a(2);
        return abstractC0928lu.f();
    }
}
