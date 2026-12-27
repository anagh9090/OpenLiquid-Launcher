package com.luutinhit.launcher6.leftpage.widgets;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;

/* loaded from: classes.dex */
public final class K extends MediaController.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N f18659a;

    public K(N n2) {
        this.f18659a = n2;
    }

    @Override // android.media.session.MediaController.Callback
    public final void onMetadataChanged(MediaMetadata mediaMetadata) {
        this.f18659a.n(true);
    }

    @Override // android.media.session.MediaController.Callback
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        this.f18659a.n(false);
    }

    @Override // android.media.session.MediaController.Callback
    public final void onSessionDestroyed() {
        this.f18659a.m();
    }
}
