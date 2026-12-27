package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import g2.e;

/* loaded from: classes.dex */
public class ActivityChooserView$InnerLayout extends LinearLayout {

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f5113k = {R.attr.background};

    public ActivityChooserView$InnerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e C2 = e.C(context, attributeSet, f5113k);
        setBackgroundDrawable(C2.t(0));
        C2.G();
    }
}
