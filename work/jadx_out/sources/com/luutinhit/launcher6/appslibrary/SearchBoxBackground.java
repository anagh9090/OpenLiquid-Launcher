package com.luutinhit.launcher6.appslibrary;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.renderscript.R;
import n3.AbstractC1972a;

/* loaded from: classes.dex */
public class SearchBoxBackground extends AbstractC1972a {
    public SearchBoxBackground(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setCornerRadiusFraction(1.0f);
        setRefractionHeightFraction(0.45f);
        setRefractionAmountFraction(0.45f);
        setDepthEffect(0.85f);
        setChromaticAberration(0.55f);
        setStrokeWidthPx(context.getResources().getDimension(R.dimen.icon_glass_stroke_width));
    }
}
