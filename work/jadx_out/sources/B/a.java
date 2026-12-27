package B;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RenderNode;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ RenderNode B() {
        return new RenderNode("DigitalClockForeground");
    }

    public static /* synthetic */ RenderNode c() {
        return new RenderNode("AnalogClockDialStatic");
    }

    public static /* synthetic */ WindowInsets.Builder d() {
        return new WindowInsets.Builder();
    }

    public static /* synthetic */ WindowInsets.Builder e(WindowInsets windowInsets) {
        return new WindowInsets.Builder(windowInsets);
    }

    public static /* bridge */ /* synthetic */ String i(Context context) {
        return context.getOpPackageName();
    }

    public static /* bridge */ /* synthetic */ void o(ViewGroup viewGroup, boolean z5) {
        viewGroup.suppressLayout(z5);
    }

    public static /* bridge */ /* synthetic */ void q(CoordinatorLayout coordinatorLayout, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray) {
        coordinatorLayout.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, R.attr.coordinatorLayoutStyle, 0);
    }

    public static /* synthetic */ RenderNode w() {
        return new RenderNode("AnalogClockForeground");
    }
}
