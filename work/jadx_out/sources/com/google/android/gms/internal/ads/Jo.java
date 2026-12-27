package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class Jo implements Fp {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8934a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8935b;

    public /* synthetic */ Jo(int i6, boolean z5) {
        this.f8934a = i6;
        this.f8935b = z5;
    }

    @Override // com.google.android.gms.internal.ads.Fp
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        String str;
        switch (this.f8934a) {
            case 0:
                Bundle bundle = (Bundle) obj;
                if (true != this.f8935b) {
                    str = "0";
                } else {
                    str = "1";
                }
                bundle.putString("adid_p", str);
                return;
            case 1:
                ((Bundle) obj).putBoolean("ibrr", this.f8935b);
                return;
            default:
                ((Bundle) obj).putBoolean("is_gbid", this.f8935b);
                return;
        }
    }
}
