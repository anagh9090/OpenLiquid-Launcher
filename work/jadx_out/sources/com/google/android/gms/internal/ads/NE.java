package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

/* loaded from: classes.dex */
public class NE extends AbstractC1517zB {

    /* renamed from: k, reason: collision with root package name */
    public final int f9451k;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public NE(IllegalStateException illegalStateException, OE oe) {
        super("Decoder failed: ".concat(String.valueOf(r5)), illegalStateException);
        String str;
        int q5;
        if (oe == null) {
            str = null;
        } else {
            str = oe.f9577a;
        }
        int i6 = AbstractC1230sp.f14158a;
        boolean z5 = illegalStateException instanceof MediaCodec.CodecException;
        String diagnosticInfo = z5 ? ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo() : null;
        if (AbstractC1230sp.f14158a >= 23) {
            if (z5) {
                q5 = ((MediaCodec.CodecException) illegalStateException).getErrorCode();
            } else {
                q5 = 0;
            }
        } else {
            q5 = AbstractC1230sp.q(diagnosticInfo);
        }
        this.f9451k = q5;
    }
}
