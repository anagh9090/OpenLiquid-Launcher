package com.google.android.gms.ads.internal.util;

import android.content.Context;

/* loaded from: classes.dex */
public final class w extends D.u {

    /* renamed from: l, reason: collision with root package name */
    public final E1.m f7069l;

    /* renamed from: m, reason: collision with root package name */
    public final String f7070m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context, String str, String str2) {
        super(2);
        String w5 = A1.r.f67A.f70c.w(context, str);
        this.f7069l = new E1.m(w5);
        this.f7070m = str2;
    }

    @Override // D.u
    public final void d() {
        this.f7069l.e(this.f7070m);
    }
}
