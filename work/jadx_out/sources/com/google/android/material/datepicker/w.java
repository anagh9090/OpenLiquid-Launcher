package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import r0.C2089x;

/* loaded from: classes.dex */
public final class w extends C2089x {

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f16243p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(Context context, int i6) {
        super(context);
        this.f16243p = i6;
    }

    @Override // r0.C2089x
    public final float b(DisplayMetrics displayMetrics) {
        switch (this.f16243p) {
            case 0:
                return 100.0f / displayMetrics.densityDpi;
            default:
                return 80.0f / displayMetrics.densityDpi;
        }
    }
}
