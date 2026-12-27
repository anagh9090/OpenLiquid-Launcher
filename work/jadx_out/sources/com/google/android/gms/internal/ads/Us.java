package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public abstract class Us {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f10477a = 0;

    static {
        byte b2 = (byte) (((byte) (0 | 1)) | 2);
        if (b2 == 3) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if ((b2 & 1) == 0) {
            sb.append(" hasDifferentDmaOwner");
        }
        if ((b2 & 2) == 0) {
            sb.append(" skipChecks");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
