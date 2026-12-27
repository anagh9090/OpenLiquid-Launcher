package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashSet;

/* renamed from: com.google.android.gms.internal.ads.vh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1354vh implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15016a;

    /* renamed from: b, reason: collision with root package name */
    public final C0435ah f15017b;

    /* renamed from: c, reason: collision with root package name */
    public final C1430xC f15018c;

    public C1354vh(C0435ah c0435ah, C1430xC c1430xC) {
        this.f15016a = 1;
        this.f15017b = c0435ah;
        this.f15018c = c1430xC;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f15016a) {
            case 0:
                return new C1310uh(this.f15017b.a());
            case 1:
                return new Ui(this.f15017b.a(), (Nr) this.f15018c.e());
            case 2:
                return new Pi((Context) this.f15018c.e(), new HashSet(), this.f15017b.a());
            default:
                return new Ik((Sh) this.f15018c.e(), this.f15017b.a());
        }
    }

    public /* synthetic */ C1354vh(C1430xC c1430xC, C0435ah c0435ah, int i6) {
        this.f15016a = i6;
        this.f15018c = c1430xC;
        this.f15017b = c0435ah;
    }
}
