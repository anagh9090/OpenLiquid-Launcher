package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.Spanned;

/* loaded from: classes.dex */
public abstract class Di {

    /* renamed from: a, reason: collision with root package name */
    public static final String f7777a = Integer.toString(0, 36);

    /* renamed from: b, reason: collision with root package name */
    public static final String f7778b = Integer.toString(1, 36);

    /* renamed from: c, reason: collision with root package name */
    public static final String f7779c = Integer.toString(2, 36);

    /* renamed from: d, reason: collision with root package name */
    public static final String f7780d = Integer.toString(3, 36);
    public static final String e = Integer.toString(4, 36);

    public static Bundle a(Spanned spanned, Object obj, int i6, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f7777a, spanned.getSpanStart(obj));
        bundle2.putInt(f7778b, spanned.getSpanEnd(obj));
        bundle2.putInt(f7779c, spanned.getSpanFlags(obj));
        bundle2.putInt(f7780d, i6);
        if (bundle != null) {
            bundle2.putBundle(e, bundle);
        }
        return bundle2;
    }
}
