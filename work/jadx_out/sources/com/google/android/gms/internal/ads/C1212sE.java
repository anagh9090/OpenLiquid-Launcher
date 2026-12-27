package com.google.android.gms.internal.ads;

import android.media.AudioTrack;

/* renamed from: com.google.android.gms.internal.ads.sE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1212sE extends AudioTrack.StreamEventCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1256tE f14081a;

    public C1212sE(C1256tE c1256tE) {
        this.f14081a = c1256tE;
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public final void onDataRequest(AudioTrack audioTrack, int i6) {
        audioTrack.equals(this.f14081a.f14258c.f14766q);
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public final void onPresentationEnded(AudioTrack audioTrack) {
        if (!audioTrack.equals(this.f14081a.f14258c.f14766q)) {
            return;
        }
        this.f14081a.f14258c.f14739N = true;
    }

    @Override // android.media.AudioTrack.StreamEventCallback
    public final void onTearDown(AudioTrack audioTrack) {
        audioTrack.equals(this.f14081a.f14258c.f14766q);
    }
}
