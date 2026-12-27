package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

/* renamed from: com.google.android.gms.internal.ads.nB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0990nB {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f13234a;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f13235b;

    /* renamed from: c, reason: collision with root package name */
    public int f13236c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f13237d;
    public int[] e;

    /* renamed from: f, reason: collision with root package name */
    public int f13238f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f13239h;

    /* renamed from: i, reason: collision with root package name */
    public final MediaCodec.CryptoInfo f13240i;

    /* renamed from: j, reason: collision with root package name */
    public final C0620es f13241j;

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, com.google.android.gms.internal.ads.es] */
    public C0990nB() {
        C0620es c0620es;
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.f13240i = cryptoInfo;
        if (AbstractC1230sp.f14158a >= 24) {
            ?? obj = new Object();
            obj.f12061k = cryptoInfo;
            obj.f12062l = Kp.f();
            c0620es = obj;
        } else {
            c0620es = null;
        }
        this.f13241j = c0620es;
    }
}
