package com.google.android.material.tabs;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import g2.e;
import s2.AbstractC2111a;

/* loaded from: classes.dex */
public class TabItem extends View {

    /* renamed from: k, reason: collision with root package name */
    public final CharSequence f16296k;

    /* renamed from: l, reason: collision with root package name */
    public final Drawable f16297l;

    /* renamed from: m, reason: collision with root package name */
    public final int f16298m;

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e C2 = e.C(context, attributeSet, AbstractC2111a.f24000D);
        TypedArray typedArray = (TypedArray) C2.f21498m;
        this.f16296k = typedArray.getText(2);
        this.f16297l = C2.t(0);
        this.f16298m = typedArray.getResourceId(1, 0);
        C2.G();
    }
}
