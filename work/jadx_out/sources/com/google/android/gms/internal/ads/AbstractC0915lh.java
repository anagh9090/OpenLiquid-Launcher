package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: com.google.android.gms.internal.ads.lh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0915lh implements InterfaceC0609eh {

    /* renamed from: b, reason: collision with root package name */
    public Ig f12967b;

    /* renamed from: c, reason: collision with root package name */
    public Ig f12968c;

    /* renamed from: d, reason: collision with root package name */
    public Ig f12969d;
    public Ig e;

    /* renamed from: f, reason: collision with root package name */
    public ByteBuffer f12970f;
    public ByteBuffer g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f12971h;

    public AbstractC0915lh() {
        ByteBuffer byteBuffer = InterfaceC0609eh.f12033a;
        this.f12970f = byteBuffer;
        this.g = byteBuffer;
        Ig ig = Ig.e;
        this.f12969d = ig;
        this.e = ig;
        this.f12967b = ig;
        this.f12968c = ig;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public final Ig a(Ig ig) {
        this.f12969d = ig;
        this.e = d(ig);
        if (h()) {
            return this.e;
        }
        return Ig.e;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public final void c() {
        f();
        this.f12970f = InterfaceC0609eh.f12033a;
        Ig ig = Ig.e;
        this.f12969d = ig;
        this.e = ig;
        this.f12967b = ig;
        this.f12968c = ig;
        m();
    }

    public abstract Ig d(Ig ig);

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public ByteBuffer e() {
        ByteBuffer byteBuffer = this.g;
        this.g = InterfaceC0609eh.f12033a;
        return byteBuffer;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public final void f() {
        this.g = InterfaceC0609eh.f12033a;
        this.f12971h = false;
        this.f12967b = this.f12969d;
        this.f12968c = this.e;
        k();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public boolean g() {
        return this.f12971h && this.g == InterfaceC0609eh.f12033a;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public boolean h() {
        if (this.e != Ig.e) {
            return true;
        }
        return false;
    }

    public final ByteBuffer i(int i6) {
        if (this.f12970f.capacity() < i6) {
            this.f12970f = ByteBuffer.allocateDirect(i6).order(ByteOrder.nativeOrder());
        } else {
            this.f12970f.clear();
        }
        ByteBuffer byteBuffer = this.f12970f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0609eh
    public final void j() {
        this.f12971h = true;
        l();
    }

    public void k() {
    }

    public void l() {
    }

    public void m() {
    }
}
