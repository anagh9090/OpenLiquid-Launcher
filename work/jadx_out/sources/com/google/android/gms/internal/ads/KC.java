package com.google.android.gms.internal.ads;

import java.util.Locale;

/* loaded from: classes.dex */
public final class KC {

    /* renamed from: a, reason: collision with root package name */
    public int f9047a;

    /* renamed from: b, reason: collision with root package name */
    public int f9048b;

    /* renamed from: c, reason: collision with root package name */
    public int f9049c;

    /* renamed from: d, reason: collision with root package name */
    public int f9050d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f9051f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f9052h;

    /* renamed from: i, reason: collision with root package name */
    public int f9053i;

    /* renamed from: j, reason: collision with root package name */
    public int f9054j;

    /* renamed from: k, reason: collision with root package name */
    public long f9055k;

    /* renamed from: l, reason: collision with root package name */
    public int f9056l;

    public final String toString() {
        int i6 = this.f9047a;
        int i7 = this.f9048b;
        int i8 = this.f9049c;
        int i9 = this.f9050d;
        int i10 = this.e;
        int i11 = this.f9051f;
        int i12 = this.g;
        int i13 = this.f9052h;
        int i14 = this.f9053i;
        int i15 = this.f9054j;
        long j6 = this.f9055k;
        int i16 = this.f9056l;
        Locale locale = Locale.US;
        StringBuilder r5 = Up.r("DecoderCounters {\n decoderInits=", i6, ",\n decoderReleases=", i7, "\n queuedInputBuffers=");
        r5.append(i8);
        r5.append("\n skippedInputBuffers=");
        r5.append(i9);
        r5.append("\n renderedOutputBuffers=");
        r5.append(i10);
        r5.append("\n skippedOutputBuffers=");
        r5.append(i11);
        r5.append("\n droppedBuffers=");
        r5.append(i12);
        r5.append("\n droppedInputBuffers=");
        r5.append(i13);
        r5.append("\n maxConsecutiveDroppedBuffers=");
        r5.append(i14);
        r5.append("\n droppedToKeyframeEvents=");
        r5.append(i15);
        r5.append("\n totalVideoFrameProcessingOffsetUs=");
        r5.append(j6);
        r5.append("\n videoFrameProcessingOffsetCount=");
        r5.append(i16);
        r5.append("\n}");
        return r5.toString();
    }
}
