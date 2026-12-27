package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;

/* renamed from: com.google.android.gms.internal.ads.oE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1037oE {

    /* renamed from: a, reason: collision with root package name */
    public final A0 f13359a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13360b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13361c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13362d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f13363f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final int f13364h;

    /* renamed from: i, reason: collision with root package name */
    public final C0274Dg f13365i;

    public C1037oE(A0 a02, int i6, int i7, int i8, int i9, int i10, int i11, int i12, C0274Dg c0274Dg) {
        this.f13359a = a02;
        this.f13360b = i6;
        this.f13361c = i7;
        this.f13362d = i8;
        this.e = i9;
        this.f13363f = i10;
        this.g = i11;
        this.f13364h = i12;
        this.f13365i = c0274Dg;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AudioTrack a(C0946mB c0946mB, int i6) {
        boolean z5;
        AudioTrack audioTrack;
        boolean z6;
        AudioTrack.Builder audioAttributes;
        AudioTrack.Builder audioFormat;
        AudioTrack.Builder transferMode;
        AudioTrack.Builder bufferSizeInBytes;
        AudioTrack.Builder sessionId;
        boolean z7;
        AudioTrack.Builder offloadedPlayback;
        int i7 = this.f13361c;
        try {
            int i8 = AbstractC1230sp.f14158a;
            int i9 = this.g;
            int i10 = this.f13363f;
            int i11 = this.e;
            try {
                if (i8 >= 29) {
                    AudioFormat y5 = AbstractC1230sp.y(i11, i10, i9);
                    AudioAttributes audioAttributes2 = (AudioAttributes) c0946mB.a().f7545l;
                    AbstractC1186rp.r();
                    audioAttributes = AbstractC1186rp.i().setAudioAttributes(audioAttributes2);
                    audioFormat = audioAttributes.setAudioFormat(y5);
                    transferMode = audioFormat.setTransferMode(1);
                    bufferSizeInBytes = transferMode.setBufferSizeInBytes(this.f13364h);
                    sessionId = bufferSizeInBytes.setSessionId(i6);
                    if (i7 == 1) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    offloadedPlayback = sessionId.setOffloadedPlayback(z7);
                    audioTrack = offloadedPlayback.build();
                } else {
                    audioTrack = new AudioTrack((AudioAttributes) c0946mB.a().f7545l, AbstractC1230sp.y(i11, i10, i9), this.f13364h, 1, i6);
                }
                int state = audioTrack.getState();
                if (state == 1) {
                    return audioTrack;
                }
                try {
                    audioTrack.release();
                } catch (Exception unused) {
                }
                if (i7 == 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                throw new C0599eE(state, this.e, this.f13363f, this.f13364h, this.f13359a, z6, null);
            } catch (IllegalArgumentException e) {
                e = e;
                RuntimeException runtimeException = e;
                if (i7 != 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                throw new C0599eE(0, this.e, this.f13363f, this.f13364h, this.f13359a, z5, runtimeException);
            } catch (UnsupportedOperationException e4) {
                e = e4;
                RuntimeException runtimeException2 = e;
                if (i7 != 1) {
                }
                throw new C0599eE(0, this.e, this.f13363f, this.f13364h, this.f13359a, z5, runtimeException2);
            }
        } catch (IllegalArgumentException e6) {
            e = e6;
        } catch (UnsupportedOperationException e7) {
            e = e7;
        }
    }
}
