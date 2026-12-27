package com.google.android.gms.internal.ads;

import android.media.AudioTrack;

/* renamed from: com.google.android.gms.internal.ads.hE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0731hE {

    /* renamed from: a, reason: collision with root package name */
    public final C1245t3 f12357a;

    /* renamed from: b, reason: collision with root package name */
    public int f12358b;

    /* renamed from: c, reason: collision with root package name */
    public long f12359c;

    /* renamed from: d, reason: collision with root package name */
    public long f12360d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public long f12361f;

    public C0731hE(AudioTrack audioTrack) {
        this.f12357a = new C1245t3(audioTrack);
        a(0);
    }

    public final void a(int i6) {
        this.f12358b = i6;
        long j6 = 10000;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2 && i6 != 3) {
                    j6 = 500000;
                } else {
                    j6 = 10000000;
                }
            } else {
                this.f12360d = 10000L;
                return;
            }
        } else {
            this.e = 0L;
            this.f12361f = -1L;
            this.f12359c = System.nanoTime() / 1000;
        }
        this.f12360d = j6;
    }
}
