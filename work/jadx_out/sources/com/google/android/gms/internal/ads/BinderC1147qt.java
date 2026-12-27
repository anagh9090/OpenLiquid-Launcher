package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.ads.qt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1147qt extends AbstractBinderC1423x5 {

    /* renamed from: k, reason: collision with root package name */
    public final I0.j f13902k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1190rt f13903l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC1147qt(C1190rt c1190rt, I0.j jVar) {
        super("com.google.android.play.core.lmd.protocol.ILmdOverlayServiceListener");
        this.f13903l = c1190rt;
        this.f13902k = jVar;
    }

    @Override // com.google.android.gms.internal.ads.AbstractBinderC1423x5
    public final boolean F3(int i6, Parcel parcel, Parcel parcel2) {
        C0363Sb c0363Sb;
        if (i6 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) AbstractC1467y5.a(parcel, Bundle.CREATOR);
        AbstractC1467y5.b(parcel);
        int i7 = bundle.getInt("statusCode", 8150);
        String string = bundle.getString("sessionToken");
        if (string == null) {
            string = null;
        }
        this.f13902k.l(new C0971mt(i7, string));
        if (i7 == 8157 && (c0363Sb = this.f13903l.f14029a) != null) {
            C1190rt.f14027c.d("unbind LMD display overlay service", new Object[0]);
            c0363Sb.m(new RunnableC0746hm(14, c0363Sb));
        }
        return true;
    }
}
