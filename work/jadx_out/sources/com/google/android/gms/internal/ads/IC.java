package com.google.android.gms.internal.ads;

import android.media.AudioManager;
import android.os.Handler;

/* loaded from: classes.dex */
public final class IC implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f8713a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JC f8714b;

    public IC(JC jc, Handler handler) {
        this.f8714b = jc;
        this.f8713a = handler;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i6) {
        this.f8713a.post(new G0.n(i6, 8, this));
    }
}
