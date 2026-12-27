package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* renamed from: com.google.android.gms.internal.ads.pn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1097pn implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13695a;

    /* renamed from: b, reason: collision with root package name */
    public final C1430xC f13696b;

    /* renamed from: c, reason: collision with root package name */
    public final C0957mf f13697c;

    /* renamed from: d, reason: collision with root package name */
    public final Ah f13698d;
    public final C1430xC e;

    /* renamed from: f, reason: collision with root package name */
    public final C1518zC f13699f;
    public final C1430xC g;

    /* renamed from: h, reason: collision with root package name */
    public final C1430xC f13700h;

    public /* synthetic */ C1097pn(C1430xC c1430xC, C0957mf c0957mf, Ah ah, C1430xC c1430xC2, C1518zC c1518zC, C1430xC c1430xC3, C1430xC c1430xC4, int i6) {
        this.f13695a = i6;
        this.f13696b = c1430xC;
        this.f13697c = c0957mf;
        this.f13698d = ah;
        this.e = c1430xC2;
        this.f13699f = c1518zC;
        this.g = c1430xC3;
        this.f13700h = c1430xC4;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f13695a) {
            case 0:
                return new C1053on((C1440xf) this.f13699f.f15760a, (Context) this.f13696b.e(), (Executor) this.e.e(), (Rk) this.g.e(), this.f13698d.a(), this.f13697c.a(), new C1076p9(), (Vm) this.f13700h.e());
            case 1:
                return new Dn((Context) this.f13696b.e(), this.f13697c.a(), this.f13698d.a(), (Executor) this.e.e(), (C0273Df) this.f13699f.f15760a, (Rk) this.g.e(), new C1076p9(), (Vm) this.f13700h.e());
            default:
                return new Dn((Context) this.f13696b.e(), this.f13697c.a(), this.f13698d.a(), (Executor) this.e.e(), (C0294Gf) this.f13699f.f15760a, (Rk) this.g.e(), new C1076p9(), (Vm) this.f13700h.e());
        }
    }

    public C1097pn(C1518zC c1518zC, C1430xC c1430xC, C1430xC c1430xC2, C1430xC c1430xC3, Ah ah, C0957mf c0957mf, C1430xC c1430xC4) {
        this.f13695a = 0;
        this.f13699f = c1518zC;
        this.f13696b = c1430xC;
        this.e = c1430xC2;
        this.g = c1430xC3;
        this.f13698d = ah;
        this.f13697c = c0957mf;
        this.f13700h = c1430xC4;
    }
}
