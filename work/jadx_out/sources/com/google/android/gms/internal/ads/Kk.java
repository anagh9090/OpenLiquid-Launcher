package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* loaded from: classes.dex */
public final class Kk extends C0339Ob {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f9091o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Kk(InterfaceC0786ij interfaceC0786ij, C0354Qe c0354Qe, int i6) {
        super(15, interfaceC0786ij, c0354Qe);
        this.f9091o = i6;
    }

    @Override // com.google.android.gms.internal.ads.C0339Ob
    public Set o(C1266th c1266th) {
        switch (this.f9091o) {
            case 1:
                return Collections.EMPTY_SET;
            default:
                return super.o(c1266th);
        }
    }

    @Override // com.google.android.gms.internal.ads.C0339Ob
    public Set p(C1266th c1266th) {
        switch (this.f9091o) {
            case 1:
                return Collections.EMPTY_SET;
            default:
                return super.p(c1266th);
        }
    }
}
