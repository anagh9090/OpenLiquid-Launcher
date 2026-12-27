package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;

/* renamed from: com.google.android.gms.internal.ads.nE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0993nE {
    public static void a(AudioTrack audioTrack, OD od) {
        boolean equals;
        LogSessionId unused;
        ND nd = od.f9575b;
        nd.getClass();
        LogSessionId logSessionId = nd.f9450a;
        unused = LogSessionId.LOG_SESSION_ID_NONE;
        equals = logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE);
        if (!equals) {
            audioTrack.setLogSessionId(logSessionId);
        }
    }
}
