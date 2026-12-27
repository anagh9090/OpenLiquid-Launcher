package com.google.android.gms.internal.ads;

import android.view.View;
import m3.C1956d;

/* renamed from: com.google.android.gms.internal.ads.Bg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0260Bg implements InterfaceC1474yC {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7340a;

    /* renamed from: b, reason: collision with root package name */
    public final C1956d f7341b;

    public /* synthetic */ C0260Bg(C1956d c1956d, int i6) {
        this.f7340a = i6;
        this.f7341b = c1956d;
    }

    @Override // com.google.android.gms.internal.ads.CC
    public final Object e() {
        switch (this.f7340a) {
            case 0:
                View view = (View) this.f7341b.f22833m;
                Ct.C(view);
                return view;
            case 1:
                Aq aq = (Aq) this.f7341b.f22834n;
                Ct.C(aq);
                return aq;
            case 2:
                return (Rg) this.f7341b.f22832l;
            default:
                return (C0354Qe) this.f7341b.f22835o;
        }
    }
}
