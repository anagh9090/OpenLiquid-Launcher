package h3;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class m extends o {

    /* renamed from: b, reason: collision with root package name */
    public final View f21684b;

    /* renamed from: c, reason: collision with root package name */
    public final float f21685c;

    public m(View view) {
        Resources resources = view.getContext().getResources();
        this.f21685c = resources.getDimension(R.dimen.all_apps_header_scroll_to_elevation);
        View view2 = new View(view.getContext());
        this.f21684b = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{503316480, 0}));
        view2.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, resources.getDimensionPixelSize(R.dimen.all_apps_header_shadow_height));
        layoutParams.topMargin = ((FrameLayout.LayoutParams) view.getLayoutParams()).height;
        ((ViewGroup) view.getParent()).addView(view2, layoutParams);
    }

    @Override // h3.o
    public final void c(int i6) {
        float f6 = this.f21685c;
        this.f21684b.setAlpha(Math.min(i6, f6) / f6);
    }

    @Override // h3.o
    public final void d(Rect rect) {
        View view = this.f21684b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.leftMargin = rect.left;
        layoutParams.rightMargin = rect.right;
        view.requestLayout();
    }
}
