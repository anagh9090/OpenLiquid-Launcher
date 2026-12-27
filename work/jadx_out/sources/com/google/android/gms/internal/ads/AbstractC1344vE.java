package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioTrack;

/* renamed from: com.google.android.gms.internal.ads.vE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1344vE {
    public static void a(InterfaceC0687gE interfaceC0687gE, Object obj) {
        YD yd;
        AudioDeviceInfo h6 = AbstractC1186rp.h(obj);
        C1300uE c1300uE = (C1300uE) interfaceC0687gE;
        if (h6 == null) {
            yd = null;
        } else {
            c1300uE.getClass();
            yd = new YD(h6);
        }
        c1300uE.f14743R = yd;
        C0363Sb c0363Sb = c1300uE.f14768s;
        if (c0363Sb != null) {
            c0363Sb.i(h6);
        }
        AudioTrack audioTrack = c1300uE.f14766q;
        if (audioTrack != null) {
            AbstractC0949mE.a(audioTrack, c1300uE.f14743R);
        }
    }
}
