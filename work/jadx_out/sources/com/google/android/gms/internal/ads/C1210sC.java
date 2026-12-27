package com.google.android.gms.internal.ads;

import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.android.gms.internal.ads.sC, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1210sC extends Ct {

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f14075l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f14076m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1210sC(String str, int i6) {
        super(19);
        this.f14075l = i6;
        switch (i6) {
            case 1:
                super(19);
                this.f14076m = Logger.getLogger(str);
                return;
            default:
                this.f14076m = str;
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.Ct
    public final void o(String str) {
        switch (this.f14075l) {
            case 0:
                new StringBuilder(String.valueOf(str).length() + String.valueOf((String) this.f14076m).length() + 1);
                return;
            default:
                ((Logger) this.f14076m).logp(Level.FINE, "com.googlecode.mp4parser.util.JuliLogger", "logDebug", str);
                return;
        }
    }
}
