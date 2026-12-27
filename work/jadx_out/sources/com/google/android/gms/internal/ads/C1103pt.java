package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.google.android.gms.internal.ads.pt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1103pt implements Kt, InterfaceC0595eA, InterfaceC0466bB, Lt, Ul, LE {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13714k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f13715l;

    public /* synthetic */ C1103pt(int i6, Object obj) {
        this.f13714k = i6;
        this.f13715l = obj;
    }

    public static C1103pt v(byte[] bArr) {
        return new C1103pt(4, C0857kA.a(bArr));
    }

    public static C1103pt x(int i6) {
        J4.b bVar = AbstractC0844jy.f12726a;
        byte[] bArr = new byte[i6];
        ((SecureRandom) AbstractC0844jy.f12726a.get()).nextBytes(bArr);
        return new C1103pt(4, C0857kA.a(bArr));
    }

    @Override // com.google.android.gms.internal.ads.LE
    public ByteBuffer a(int i6) {
        int i7 = AbstractC1230sp.f14158a;
        return ((MediaCodec) this.f13715l).getInputBuffer(i6);
    }

    @Override // com.google.android.gms.internal.ads.Lt
    /* renamed from: b */
    public Object mo5b() {
        switch (this.f13714k) {
            case 7:
                return (O4) this.f13715l;
            default:
                return (C0863kG) this.f13715l;
        }
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void c(int i6) {
        ((MediaCodec) this.f13715l).releaseOutputBuffer(i6, false);
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void d() {
        ((MediaCodec) this.f13715l).flush();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0595eA
    public Object e(String str) {
        return ((Gy) this.f13715l).d(str, null);
    }

    @Override // com.google.android.gms.internal.ads.LE
    public MediaFormat f() {
        return ((MediaCodec) this.f13715l).getOutputFormat();
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void g(int i6) {
        ((MediaCodec) this.f13715l).setVideoScalingMode(i6);
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void h(int i6, int i7, long j6, int i8) {
        ((MediaCodec) this.f13715l).queueInputBuffer(i6, 0, i7, j6, i8);
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void i(Bundle bundle) {
        ((MediaCodec) this.f13715l).setParameters(bundle);
    }

    @Override // com.google.android.gms.internal.ads.LE
    public /* synthetic */ boolean j(TE te) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public void mo1k(Object obj) {
        switch (this.f13714k) {
            case 9:
                HD hd = (HD) obj;
                C0309Jb c0309Jb = ((ZC) this.f13715l).f11155O;
                hd.i(hd.e(), 13, new Gy(29));
                return;
            case 10:
                HD hd2 = (HD) obj;
                C1265tg c1265tg = (C1265tg) this.f13715l;
                DD l2 = hd2.l();
                hd2.i(l2, 25, new Cl(l2, c1265tg));
                return;
            case 11:
            default:
                ((ED) obj).g((A0) this.f13715l);
                return;
            case 12:
                ((ED) obj).e((AbstractC0320La) this.f13715l);
                return;
            case 13:
                ((ED) obj).h((KC) this.f13715l);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void l() {
        ((MediaCodec) this.f13715l).release();
    }

    @Override // com.google.android.gms.internal.ads.Kt
    public /* synthetic */ Iterator m(Cl cl, CharSequence charSequence) {
        return new Ht(this, charSequence);
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void n(int i6, C0990nB c0990nB, long j6) {
        ((MediaCodec) this.f13715l).queueSecureInputBuffer(i6, 0, c0990nB.f13240i, j6, 0);
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void o(Surface surface) {
        ((MediaCodec) this.f13715l).setOutputSurface(surface);
    }

    @Override // com.google.android.gms.internal.ads.LE
    public int p(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = ((MediaCodec) this.f13715l).dequeueOutputBuffer(bufferInfo, 0L);
            if (dequeueOutputBuffer == -3) {
                int i6 = AbstractC1230sp.f14158a;
                dequeueOutputBuffer = -3;
            }
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // com.google.android.gms.internal.ads.LE
    public void q(int i6, long j6) {
        ((MediaCodec) this.f13715l).releaseOutputBuffer(i6, j6);
    }

    public void r(Exception exc) {
        AbstractC0821jb.s("Audio sink error", exc);
        C1066p c1066p = ((C1388wE) this.f13715l).f15132H0;
        Handler handler = c1066p.f13485a;
        if (handler != null) {
            handler.post(new RunnableC0425aE(c1066p, exc, 6));
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0466bB
    public C0858kB s(Class cls) {
        for (int i6 = 0; i6 < 2; i6++) {
            InterfaceC0466bB interfaceC0466bB = ((InterfaceC0466bB[]) this.f13715l)[i6];
            if (interfaceC0466bB.u(cls)) {
                return interfaceC0466bB.s(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    public void t(String str, CC cc) {
        Ct.n(cc, "provider");
        ((LinkedHashMap) this.f13715l).put(str, cc);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0466bB
    public boolean u(Class cls) {
        for (int i6 = 0; i6 < 2; i6++) {
            if (((InterfaceC0466bB[]) this.f13715l)[i6].u(cls)) {
                return true;
            }
        }
        return false;
    }

    public void w(String str, CC cc) {
        t(str, cc);
    }

    @Override // com.google.android.gms.internal.ads.LE
    public ByteBuffer y(int i6) {
        int i7 = AbstractC1230sp.f14158a;
        return ((MediaCodec) this.f13715l).getOutputBuffer(i6);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.ads.AC, com.google.android.gms.internal.ads.wC] */
    public AC z() {
        return new AbstractC1386wC((LinkedHashMap) this.f13715l);
    }

    public /* synthetic */ C1103pt(DD dd, A0 a02, LC lc) {
        this.f13714k = 14;
        this.f13715l = a02;
    }

    public /* synthetic */ C1103pt(DD dd, Object obj, int i6) {
        this.f13714k = i6;
        this.f13715l = obj;
    }

    @Override // com.google.android.gms.internal.ads.LE
    public int b() {
        return ((MediaCodec) this.f13715l).dequeueInputBuffer(0L);
    }

    public C1103pt() {
        this.f13714k = 19;
        this.f13715l = new CopyOnWriteArrayList();
    }

    public C1103pt(int i6) {
        this.f13714k = 6;
        this.f13715l = At.w(i6);
    }

    public /* synthetic */ C1103pt(MediaCodec mediaCodec) {
        this.f13714k = 17;
        this.f13715l = mediaCodec;
        int i6 = AbstractC1230sp.f14158a;
    }
}
