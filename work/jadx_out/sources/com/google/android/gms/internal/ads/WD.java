package com.google.android.gms.internal.ads;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* loaded from: classes.dex */
public final class WD extends AudioDeviceCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0363Sb f10781a;

    public /* synthetic */ WD(C0363Sb c0363Sb) {
        this.f10781a = c0363Sb;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        C0363Sb c0363Sb = this.f10781a;
        this.f10781a.j(UD.b(c0363Sb.f10128k, (C0946mB) c0363Sb.f10136s, (YD) c0363Sb.f10135r));
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        YD yd = (YD) this.f10781a.f10135r;
        int i6 = AbstractC1230sp.f14158a;
        int length = audioDeviceInfoArr.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                break;
            }
            if (AbstractC1230sp.c(audioDeviceInfoArr[i7], yd)) {
                this.f10781a.f10135r = null;
                break;
            }
            i7++;
        }
        C0363Sb c0363Sb = this.f10781a;
        c0363Sb.j(UD.b(c0363Sb.f10128k, (C0946mB) c0363Sb.f10136s, (YD) c0363Sb.f10135r));
    }
}
