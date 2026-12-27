package m;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.google.android.renderscript.R;

/* loaded from: classes.dex */
public final class J extends C1923k0 implements L {

    /* renamed from: M, reason: collision with root package name */
    public CharSequence f22391M;

    /* renamed from: N, reason: collision with root package name */
    public H f22392N;

    /* renamed from: O, reason: collision with root package name */
    public final Rect f22393O;

    /* renamed from: P, reason: collision with root package name */
    public int f22394P;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ M f22395Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(M m5, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.f22395Q = m5;
        this.f22393O = new Rect();
        this.f22579y = m5;
        this.f22563H = true;
        this.f22564I.setFocusable(true);
        this.f22580z = new T2.u(1, this);
    }

    @Override // m.L
    public final void e(CharSequence charSequence) {
        this.f22391M = charSequence;
    }

    @Override // m.L
    public final void i(int i6) {
        this.f22394P = i6;
    }

    @Override // m.L
    public final void l(int i6, int i7) {
        ViewTreeObserver viewTreeObserver;
        C1895A c1895a = this.f22564I;
        boolean isShowing = c1895a.isShowing();
        s();
        this.f22564I.setInputMethodMode(2);
        c();
        C1909d0 c1909d0 = this.f22567m;
        c1909d0.setChoiceMode(1);
        c1909d0.setTextDirection(i6);
        c1909d0.setTextAlignment(i7);
        M m5 = this.f22395Q;
        int selectedItemPosition = m5.getSelectedItemPosition();
        C1909d0 c1909d02 = this.f22567m;
        if (c1895a.isShowing() && c1909d02 != null) {
            c1909d02.setListSelectionHidden(false);
            c1909d02.setSelection(selectedItemPosition);
            if (c1909d02.getChoiceMode() != 0) {
                c1909d02.setItemChecked(selectedItemPosition, true);
            }
        }
        if (!isShowing && (viewTreeObserver = m5.getViewTreeObserver()) != null) {
            K2.a aVar = new K2.a(5, this);
            viewTreeObserver.addOnGlobalLayoutListener(aVar);
            this.f22564I.setOnDismissListener(new I(this, aVar));
        }
    }

    @Override // m.L
    public final CharSequence n() {
        return this.f22391M;
    }

    @Override // m.C1923k0, m.L
    public final void o(ListAdapter listAdapter) {
        super.o(listAdapter);
        this.f22392N = (H) listAdapter;
    }

    public final void s() {
        int i6;
        int i7;
        C1895A c1895a = this.f22564I;
        Drawable background = c1895a.getBackground();
        M m5 = this.f22395Q;
        if (background != null) {
            background.getPadding(m5.f22409r);
            boolean a6 = T0.a(m5);
            Rect rect = m5.f22409r;
            if (a6) {
                i6 = rect.right;
            } else {
                i6 = -rect.left;
            }
        } else {
            Rect rect2 = m5.f22409r;
            rect2.right = 0;
            rect2.left = 0;
            i6 = 0;
        }
        int paddingLeft = m5.getPaddingLeft();
        int paddingRight = m5.getPaddingRight();
        int width = m5.getWidth();
        int i8 = m5.f22408q;
        if (i8 == -2) {
            int a7 = m5.a(this.f22392N, c1895a.getBackground());
            int i9 = m5.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = m5.f22409r;
            int i10 = (i9 - rect3.left) - rect3.right;
            if (a7 > i10) {
                a7 = i10;
            }
            r(Math.max(a7, (width - paddingLeft) - paddingRight));
        } else if (i8 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i8);
        }
        if (T0.a(m5)) {
            i7 = (((width - paddingRight) - this.f22569o) - this.f22394P) + i6;
        } else {
            i7 = paddingLeft + this.f22394P + i6;
        }
        this.f22570p = i7;
    }
}
