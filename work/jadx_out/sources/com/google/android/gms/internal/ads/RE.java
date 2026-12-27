package com.google.android.gms.internal.ads;

import android.media.MediaFormat;
import android.media.metrics.LogSessionId;

/* loaded from: classes.dex */
public abstract class RE {
    public static void a(KE ke, OD od) {
        boolean equals;
        String stringId;
        LogSessionId unused;
        ND nd = od.f9575b;
        nd.getClass();
        LogSessionId logSessionId = nd.f9450a;
        unused = LogSessionId.LOG_SESSION_ID_NONE;
        equals = logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE);
        if (!equals) {
            MediaFormat mediaFormat = ke.f9058b;
            stringId = logSessionId.getStringId();
            mediaFormat.setString("log-session-id", stringId);
        }
    }
}
