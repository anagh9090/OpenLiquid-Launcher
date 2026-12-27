package com.bumptech.glide.load;

import X0.d;

/* loaded from: classes.dex */
public enum ImageHeaderParser$ImageType {
    GIF(true),
    JPEG(false),
    RAW(false),
    PNG_A(true),
    PNG(false),
    WEBP_A(true),
    WEBP(false),
    ANIMATED_WEBP(true),
    AVIF(true),
    ANIMATED_AVIF(true),
    UNKNOWN(false);


    /* renamed from: k, reason: collision with root package name */
    public final boolean f6817k;

    ImageHeaderParser$ImageType(boolean z5) {
        this.f6817k = z5;
    }

    public boolean hasAlpha() {
        return this.f6817k;
    }

    public boolean isWebp() {
        int i6 = d.f4037a[ordinal()];
        if (i6 == 1 || i6 == 2 || i6 == 3) {
            return true;
        }
        return false;
    }
}
