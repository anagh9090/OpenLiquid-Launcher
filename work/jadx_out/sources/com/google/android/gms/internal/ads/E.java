package com.google.android.gms.internal.ads;

import java.io.EOFException;

/* loaded from: classes.dex */
public final class E implements InterfaceC0455b0 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f7850a = new byte[4096];

    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    public final void a(C0660fo c0660fo, int i6, int i7) {
        c0660fo.j(i6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    public final int b(InterfaceC0469bE interfaceC0469bE, int i6, boolean z5) {
        int e = interfaceC0469bE.e(this.f7850a, 0, Math.min(4096, i6));
        if (e == -1) {
            if (z5) {
                return -1;
            }
            throw new EOFException();
        }
        return e;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    public final void c(A0 a02) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    public final int d(InterfaceC0469bE interfaceC0469bE, int i6, boolean z5) {
        return b(interfaceC0469bE, i6, z5);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    public final void e(long j6, int i6, int i7, int i8, C0411a0 c0411a0) {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0455b0
    public final void f(int i6, C0660fo c0660fo) {
        c0660fo.j(i6);
    }
}
