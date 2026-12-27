package com.google.android.material.snackbar;

import O.S;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.renderscript.R;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* renamed from: k, reason: collision with root package name */
    public TextView f16293k;

    /* renamed from: l, reason: collision with root package name */
    public Button f16294l;

    /* renamed from: m, reason: collision with root package name */
    public int f16295m;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final boolean a(int i6, int i7, int i8) {
        boolean z5;
        if (i6 != getOrientation()) {
            setOrientation(i6);
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.f16293k.getPaddingTop() == i7 && this.f16293k.getPaddingBottom() == i8) {
            return z5;
        }
        TextView textView = this.f16293k;
        WeakHashMap weakHashMap = S.f2213a;
        if (textView.isPaddingRelative()) {
            textView.setPaddingRelative(textView.getPaddingStart(), i7, textView.getPaddingEnd(), i8);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i7, textView.getPaddingRight(), i8);
        return true;
    }

    public Button getActionView() {
        return this.f16294l;
    }

    public TextView getMessageView() {
        return this.f16293k;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f16293k = (TextView) findViewById(R.id.snackbar_text);
        this.f16294l = (Button) findViewById(R.id.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        boolean z5;
        super.onMeasure(i6, i7);
        if (getOrientation() != 1) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
            if (this.f16293k.getLayout().getLineCount() > 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5 && this.f16295m > 0 && this.f16294l.getMeasuredWidth() > this.f16295m) {
                if (!a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
                    return;
                }
            } else {
                if (!z5) {
                    dimensionPixelSize = dimensionPixelSize2;
                }
                if (!a(0, dimensionPixelSize, dimensionPixelSize)) {
                    return;
                }
            }
            super.onMeasure(i6, i7);
        }
    }

    public void setMaxInlineActionWidth(int i6) {
        this.f16295m = i6;
    }
}
