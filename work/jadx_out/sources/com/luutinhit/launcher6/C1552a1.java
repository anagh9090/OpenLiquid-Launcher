package com.luutinhit.launcher6;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* renamed from: com.luutinhit.launcher6.a1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1552a1 extends FrameLayout.LayoutParams {

    /* renamed from: a, reason: collision with root package name */
    public boolean f17549a;

    public C1552a1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17549a = false;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.luutinhit.launcherios.g.f20316o);
        this.f17549a = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
    }

    public C1552a1(int i6, int i7) {
        super(i6, i7);
        this.f17549a = false;
    }

    public C1552a1(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f17549a = false;
    }
}
