package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Bundle;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.cF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0513cF implements ME, InterfaceC0733hG {

    /* renamed from: k, reason: collision with root package name */
    public final Object f11616k;

    public /* synthetic */ C0513cF(Object obj) {
        this.f11616k = obj;
    }

    @Override // com.google.android.gms.internal.ads.ME
    public void a(Bundle bundle) {
        ((MediaCodec) this.f11616k).setParameters(bundle);
    }

    @Override // com.google.android.gms.internal.ads.ME
    public void b(int i6, int i7, long j6, int i8) {
        ((MediaCodec) this.f11616k).queueInputBuffer(i6, 0, i7, j6, i8);
    }

    @Override // com.google.android.gms.internal.ads.ME
    public void c(int i6, C0990nB c0990nB, long j6) {
        ((MediaCodec) this.f11616k).queueSecureInputBuffer(i6, 0, c0990nB.f13240i, j6, 0);
    }

    @Override // com.google.android.gms.internal.ads.ME
    public void e() {
    }

    @Override // com.google.android.gms.internal.ads.ME
    public void f() {
    }

    @Override // com.google.android.gms.internal.ads.ME
    public void g() {
    }

    @Override // com.google.android.gms.internal.ads.ME
    public void h() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0733hG
    public Iu i(int i6, C1219se c1219se, int[] iArr) {
        Object[] objArr = new Object[4];
        int i7 = 0;
        int i8 = 0;
        while (i7 < c1219se.f14104a) {
            int i9 = iArr[i7];
            int i10 = i6;
            C1219se c1219se2 = c1219se;
            C0471bG c0471bG = new C0471bG(i10, c1219se2, i7, (C0601eG) this.f11616k, i9);
            int i11 = i8 + 1;
            int length = objArr.length;
            if (length < i11) {
                objArr = Arrays.copyOf(objArr, AbstractC0928lu.d(length, i11));
            }
            objArr[i8] = c0471bG;
            i7++;
            i8 = i11;
            i6 = i10;
            c1219se = c1219se2;
        }
        return AbstractC1191ru.l(i8, objArr);
    }
}
