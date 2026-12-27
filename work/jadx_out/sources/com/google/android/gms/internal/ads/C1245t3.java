package com.google.android.gms.internal.ads;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.ads.t3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1245t3 {

    /* renamed from: a, reason: collision with root package name */
    public long f14203a;

    /* renamed from: b, reason: collision with root package name */
    public long f14204b;

    /* renamed from: c, reason: collision with root package name */
    public long f14205c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f14206d;
    public final Object e;

    public /* synthetic */ C1245t3(ByteBuffer byteBuffer, long j6, long j7, long j8, ByteBuffer byteBuffer2) {
        this.f14206d = byteBuffer;
        this.f14203a = j6;
        this.f14204b = j7;
        this.f14205c = j8;
        this.e = byteBuffer2;
    }

    public C1245t3(AudioTrack audioTrack) {
        this.f14206d = audioTrack;
        this.e = new AudioTimestamp();
    }
}
