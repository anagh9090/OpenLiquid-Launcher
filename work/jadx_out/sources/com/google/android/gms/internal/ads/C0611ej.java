package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.ej, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0611ej implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12034a;

    /* renamed from: b, reason: collision with root package name */
    public final C0339Ob f12035b;

    /* renamed from: c, reason: collision with root package name */
    public final C1430xC f12036c;

    public /* synthetic */ C0611ej(C0339Ob c0339Ob, C1430xC c1430xC, int i6) {
        this.f12034a = i6;
        this.f12035b = c0339Ob;
        this.f12036c = c1430xC;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f12034a) {
            case 0:
                Set o5 = this.f12035b.o((C1266th) this.f12036c.e());
                Ct.C(o5);
                return o5;
            default:
                return new Oi(new C0253Ag(1, (C0354Qe) this.f12035b.f9614m), (Executor) this.f12036c.e());
        }
    }
}
