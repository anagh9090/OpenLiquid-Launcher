package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

/* loaded from: classes.dex */
public final class SE extends Exception {

    /* renamed from: k, reason: collision with root package name */
    public final String f10111k;

    /* renamed from: l, reason: collision with root package name */
    public final OE f10112l;

    /* renamed from: m, reason: collision with root package name */
    public final String f10113m;

    public SE(A0 a02, YE ye, int i6) {
        this("Decoder init failed: [" + i6 + "], " + a02.toString(), ye, a02.f7130m, null, Up.j(Math.abs(i6), "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_neg_"));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public SE(A0 a02, Exception exc, OE oe) {
        this(r4, exc, a02.f7130m, oe, exc instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) exc).getDiagnosticInfo() : null);
        String str = "Decoder init failed: " + oe.f9577a + ", " + a02.toString();
        int i6 = AbstractC1230sp.f14158a;
    }

    public SE(String str, Throwable th, String str2, OE oe, String str3) {
        super(str, th);
        this.f10111k = str2;
        this.f10112l = oe;
        this.f10113m = str3;
    }
}
