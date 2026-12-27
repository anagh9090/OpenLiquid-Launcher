package com.google.android.gms.internal.ads;

import android.view.Surface;

/* renamed from: com.google.android.gms.internal.ads.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0672g {
    public static void a(Surface surface, float f6) {
        int i6;
        if (f6 == 0.0f) {
            i6 = 0;
        } else {
            i6 = 1;
        }
        try {
            surface.setFrameRate(f6, i6);
        } catch (IllegalStateException e) {
            AbstractC0821jb.s("Failed to call Surface.setFrameRate", e);
        }
    }
}
