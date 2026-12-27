package com.google.android.gms.internal.ads;

import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final /* synthetic */ class GD implements Ul, InterfaceC0426aF {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ A0 f8312k;

    @Override // com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public int mo1k(Object obj) {
        OE oe = (OE) obj;
        Pattern pattern = AbstractC0470bF.f11464a;
        oe.getClass();
        A0 a02 = this.f8312k;
        String str = a02.f7130m;
        String str2 = oe.f9578b;
        return ((str2.equals(str) || str2.equals(AbstractC0470bF.b(a02))) && oe.i(a02, false)) ? 1 : 0;
    }

    public /* synthetic */ GD(DD dd, A0 a02, LC lc) {
        this.f8312k = a02;
    }

    @Override // com.google.android.gms.internal.ads.Ul
    /* renamed from: k */
    public void mo1k(Object obj) {
        ((ED) obj).d(this.f8312k);
    }
}
