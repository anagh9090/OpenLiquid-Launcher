package w3;

import android.R;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import r0.AbstractC2055J;
import r0.C2058M;

/* loaded from: classes.dex */
public final class N extends AbstractC2055J {

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f24673l = {R.attr.listDivider};

    /* renamed from: k, reason: collision with root package name */
    public Drawable f24674k;

    @Override // r0.AbstractC2055J
    public final void h(Canvas canvas, RecyclerView recyclerView) {
        recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        for (int i6 = 1; i6 < recyclerView.getChildCount() - 1; i6++) {
            ViewGroup viewGroup = (ViewGroup) recyclerView.getChildAt(i6);
            View childAt = viewGroup.getChildAt(1);
            if (childAt instanceof TextView) {
                int left = childAt.getLeft();
                int bottom = viewGroup.getBottom() + ((ViewGroup.MarginLayoutParams) ((C2058M) viewGroup.getLayoutParams())).bottomMargin;
                Drawable drawable = this.f24674k;
                drawable.setBounds(left, bottom, width, drawable.getIntrinsicHeight() + bottom);
                drawable.draw(canvas);
            }
        }
    }
}
