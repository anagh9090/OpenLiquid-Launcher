package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* renamed from: com.google.android.gms.internal.ads.iu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0796iu extends AbstractC0884ku {
    public static final AbstractC0884ku f(int i6) {
        return i6 < 0 ? AbstractC0884ku.f12853b : i6 > 0 ? AbstractC0884ku.f12854c : AbstractC0884ku.f12852a;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0884ku
    public final int a() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0884ku
    public final AbstractC0884ku b(int i6, int i7) {
        return f(i6 < i7 ? -1 : i6 > i7 ? 1 : 0);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0884ku
    public final AbstractC0884ku c(Object obj, Object obj2, Comparator comparator) {
        return f(comparator.compare(obj, obj2));
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0884ku
    public final AbstractC0884ku d(boolean z5, boolean z6) {
        int i6;
        if (z5 == z6) {
            i6 = 0;
        } else if (!z5) {
            i6 = -1;
        } else {
            i6 = 1;
        }
        return f(i6);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0884ku
    public final AbstractC0884ku e(boolean z5, boolean z6) {
        int i6;
        if (z6 == z5) {
            i6 = 0;
        } else if (!z6) {
            i6 = -1;
        } else {
            i6 = 1;
        }
        return f(i6);
    }
}
