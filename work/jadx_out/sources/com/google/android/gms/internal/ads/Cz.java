package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public final class Cz implements InterfaceC0447at {

    /* renamed from: k, reason: collision with root package name */
    public final InterfaceC0447at f7571k;

    /* renamed from: l, reason: collision with root package name */
    public Uri f7572l = Uri.EMPTY;

    public Cz(InterfaceC0447at interfaceC0447at) {
        this.f7571k = interfaceC0447at;
        Map map = Collections.EMPTY_MAP;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Map a() {
        return this.f7571k.a();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void b(Vz vz) {
        vz.getClass();
        this.f7571k.b(vz);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final long d(C1455xu c1455xu) {
        this.f7572l = c1455xu.f15463a;
        Map map = Collections.EMPTY_MAP;
        InterfaceC0447at interfaceC0447at = this.f7571k;
        long d6 = interfaceC0447at.d(c1455xu);
        Uri f6 = interfaceC0447at.f();
        f6.getClass();
        this.f7572l = f6;
        interfaceC0447at.a();
        return d6;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0469bE
    public final int e(byte[] bArr, int i6, int i7) {
        return this.f7571k.e(bArr, i6, i7);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final Uri f() {
        return this.f7571k.f();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0447at
    public final void j() {
        this.f7571k.j();
    }
}
