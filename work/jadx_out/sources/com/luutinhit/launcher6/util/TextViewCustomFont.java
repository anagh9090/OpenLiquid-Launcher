package com.luutinhit.launcher6.util;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import com.luutinhit.launcherios.g;
import m.P;
import w3.m0;

/* loaded from: classes.dex */
public class TextViewCustomFont extends P {
    public TextViewCustomFont(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        h(attributeSet);
    }

    public final void h(AttributeSet attributeSet) {
        String str = "fonts/TextMedium.otf";
        if (attributeSet != null) {
            try {
                TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, g.f20300G);
                try {
                    int i6 = obtainStyledAttributes.getInt(0, 0);
                    if (i6 != 1) {
                        if (i6 != 2) {
                            if (i6 == 3) {
                                str = "fonts/TextSemiBold.ttf";
                            }
                        } else {
                            str = "fonts/TextUltralight.otf";
                        }
                    } else {
                        str = "fonts/TextLight.otf";
                    }
                    obtainStyledAttributes.recycle();
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
            } catch (Exception unused) {
                setTypeface(Typeface.DEFAULT);
                return;
            }
        }
        setTypeface(m0.a(getContext(), str));
    }

    public TextViewCustomFont(Context context) {
        super(context, null);
        h(null);
    }
}
