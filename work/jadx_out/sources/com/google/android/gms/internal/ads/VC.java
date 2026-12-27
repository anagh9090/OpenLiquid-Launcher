package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackSession;

/* loaded from: classes.dex */
public abstract class VC {
    public static OD a(Context context, ZC zc, boolean z5, String str) {
        PlaybackSession createPlaybackSession;
        MD md;
        LogSessionId sessionId;
        LogSessionId logSessionId;
        MediaMetricsManager h6 = M0.b.h(context.getSystemService("media_metrics"));
        if (h6 != null) {
            createPlaybackSession = h6.createPlaybackSession();
            md = new MD(context, createPlaybackSession);
        } else {
            md = null;
        }
        if (md == null) {
            AbstractC0821jb.x("MediaMetricsService unavailable.");
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            return new OD(logSessionId, str);
        }
        if (z5) {
            zc.B1(md);
        }
        sessionId = md.f9312m.getSessionId();
        return new OD(sessionId, str);
    }
}
