package com.google.android.gms.internal.ads;

import u1.C2153i;

/* loaded from: classes.dex */
public final class Rl extends u1.p {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f10006c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f10007d;
    public final /* synthetic */ String e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Vl f10008f;

    public /* synthetic */ Rl(Vl vl, String str, String str2, int i6) {
        this.f10006c = i6;
        this.f10007d = str;
        this.e = str2;
        this.f10008f = vl;
    }

    @Override // u1.p
    public final void c(C2153i c2153i) {
        switch (this.f10006c) {
            case 0:
                this.f10008f.L3(Vl.K3(c2153i), this.e);
                return;
            case 1:
                this.f10008f.L3(Vl.K3(c2153i), this.e);
                return;
            default:
                this.f10008f.L3(Vl.K3(c2153i), this.e);
                return;
        }
    }

    @Override // u1.p
    public final /* bridge */ /* synthetic */ void f(Object obj) {
        switch (this.f10006c) {
            case 0:
                this.f10008f.G3(this.f10007d, (V5) obj, this.e);
                return;
            case 1:
                this.f10008f.G3(this.f10007d, (C0328Mc) obj, this.e);
                return;
            default:
                this.f10008f.G3(this.f10007d, (C0358Rc) obj, this.e);
                return;
        }
    }
}
