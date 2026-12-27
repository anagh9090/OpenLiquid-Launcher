package com.luutinhit.launcher6;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class P extends View {

    /* renamed from: k, reason: collision with root package name */
    public final float f17264k;

    public P(Context context) {
        super(context);
        new Paint(2).setColor(-16777216);
        this.f17264k = getResources().getDimension(R.dimen.blur_size_click_shadow);
        getResources().getDimension(R.dimen.click_shadow_high_shift);
    }

    public int getExtraSize() {
        return (int) (this.f17264k * 3.0f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
