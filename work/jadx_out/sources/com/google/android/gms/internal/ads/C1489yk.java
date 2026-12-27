package com.google.android.gms.internal.ads;

import B1.InterfaceC0005a;
import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.yk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1489yk implements InterfaceC0005a, InterfaceC0638f9, D1.j, InterfaceC0682g9, D1.a {

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC0005a f15621k;

    /* renamed from: l, reason: collision with root package name */
    public InterfaceC0638f9 f15622l;

    /* renamed from: m, reason: collision with root package name */
    public D1.j f15623m;

    /* renamed from: n, reason: collision with root package name */
    public InterfaceC0682g9 f15624n;

    /* renamed from: o, reason: collision with root package name */
    public D1.a f15625o;

    @Override // com.google.android.gms.internal.ads.InterfaceC0638f9
    public final synchronized void K(String str, Bundle bundle) {
        InterfaceC0638f9 interfaceC0638f9 = this.f15622l;
        if (interfaceC0638f9 != null) {
            interfaceC0638f9.K(str, bundle);
        }
    }

    @Override // D1.j
    public final synchronized void O() {
        D1.j jVar = this.f15623m;
        if (jVar != null) {
            jVar.O();
        }
    }

    @Override // D1.j
    public final synchronized void U2(int i6) {
        D1.j jVar = this.f15623m;
        if (jVar != null) {
            jVar.U2(i6);
        }
    }

    public final synchronized void a(InterfaceC0005a interfaceC0005a, InterfaceC0638f9 interfaceC0638f9, D1.j jVar, InterfaceC0682g9 interfaceC0682g9, D1.a aVar) {
        this.f15621k = interfaceC0005a;
        this.f15622l = interfaceC0638f9;
        this.f15623m = jVar;
        this.f15624n = interfaceC0682g9;
        this.f15625o = aVar;
    }

    @Override // D1.j
    public final synchronized void d3() {
        D1.j jVar = this.f15623m;
        if (jVar != null) {
            jVar.d3();
        }
    }

    @Override // D1.j
    public final synchronized void f0() {
        D1.j jVar = this.f15623m;
        if (jVar != null) {
            jVar.f0();
        }
    }

    @Override // D1.a
    public final synchronized void h() {
        D1.a aVar = this.f15625o;
        if (aVar != null) {
            aVar.h();
        }
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC0682g9
    public final synchronized void j(String str, String str2) {
        InterfaceC0682g9 interfaceC0682g9 = this.f15624n;
        if (interfaceC0682g9 != null) {
            interfaceC0682g9.j(str, str2);
        }
    }

    @Override // D1.j
    public final synchronized void v2() {
        D1.j jVar = this.f15623m;
        if (jVar != null) {
            jVar.v2();
        }
    }

    @Override // D1.j
    public final synchronized void w3() {
        D1.j jVar = this.f15623m;
        if (jVar != null) {
            jVar.w3();
        }
    }

    @Override // B1.InterfaceC0005a
    public final synchronized void y() {
        InterfaceC0005a interfaceC0005a = this.f15621k;
        if (interfaceC0005a != null) {
            interfaceC0005a.y();
        }
    }
}
