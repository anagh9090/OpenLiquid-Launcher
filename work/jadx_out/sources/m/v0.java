package m;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class v0 implements View.OnLayoutChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f22649k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f22650l;

    public /* synthetic */ v0(int i6, Object obj) {
        this.f22649k = i6;
        this.f22650l = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        switch (this.f22649k) {
            case 0:
                SearchView searchView = (SearchView) this.f22650l;
                View view2 = searchView.f5167H;
                if (view2.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.f5161B.getPaddingLeft();
                    Rect rect = new Rect();
                    boolean a6 = T0.a(searchView);
                    if (searchView.f5182W) {
                        i14 = resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width);
                    } else {
                        i14 = 0;
                    }
                    SearchView.SearchAutoComplete searchAutoComplete = searchView.f5198z;
                    searchAutoComplete.getDropDownBackground().getPadding(rect);
                    if (a6) {
                        i15 = -rect.left;
                    } else {
                        i15 = paddingLeft - (rect.left + i14);
                    }
                    searchAutoComplete.setDropDownHorizontalOffset(i15);
                    searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + i14) - paddingLeft);
                    return;
                }
                return;
            default:
                throw null;
        }
    }
}
