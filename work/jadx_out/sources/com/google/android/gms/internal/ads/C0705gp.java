package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* renamed from: com.google.android.gms.internal.ads.gp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0705gp implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12287a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f12288b;

    public /* synthetic */ C0705gp(Integer num, int i6) {
        this.f12287a = i6;
        this.f12288b = num;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        switch (this.f12287a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                Integer num = this.f12288b;
                if (num != null) {
                    bundle.putInt("aos", num.intValue());
                    return;
                }
                return;
            default:
                Bundle bundle2 = (Bundle) obj;
                Integer num2 = this.f12288b;
                if (num2 != null) {
                    bundle2.putInt("dspct", Math.min(num2.intValue(), 20));
                    return;
                }
                return;
        }
    }
}
