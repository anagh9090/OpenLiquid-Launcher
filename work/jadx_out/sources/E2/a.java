package E2;

import I2.C;
import O.S;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.support.v4.media.session.i;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.renderscript.R;
import e5.b;
import java.util.WeakHashMap;
import r0.AbstractC2055J;
import s2.AbstractC2111a;

/* loaded from: classes.dex */
public final class a extends AbstractC2055J {

    /* renamed from: k, reason: collision with root package name */
    public Drawable f1078k;

    /* renamed from: l, reason: collision with root package name */
    public int f1079l;

    /* renamed from: m, reason: collision with root package name */
    public int f1080m;

    /* renamed from: n, reason: collision with root package name */
    public final int f1081n;

    /* renamed from: o, reason: collision with root package name */
    public int f1082o;

    /* renamed from: p, reason: collision with root package name */
    public final int f1083p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f1084q;

    /* renamed from: r, reason: collision with root package name */
    public final Rect f1085r = new Rect();

    public a(Context context) {
        TypedArray g = C.g(context, null, AbstractC2111a.f24021r, R.attr.materialDividerStyle, R.style.Widget_MaterialComponents_MaterialDivider, new int[0]);
        this.f1080m = b.v(context, g, 0).getDefaultColor();
        this.f1079l = g.getDimensionPixelSize(3, context.getResources().getDimensionPixelSize(R.dimen.material_divider_thickness));
        this.f1082o = g.getDimensionPixelOffset(2, 0);
        this.f1083p = g.getDimensionPixelOffset(1, 0);
        this.f1084q = g.getBoolean(4, true);
        g.recycle();
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        this.f1078k = shapeDrawable;
        int i6 = this.f1080m;
        this.f1080m = i6;
        Drawable R5 = i.R(shapeDrawable);
        this.f1078k = R5;
        R5.setTint(i6);
        this.f1081n = 1;
    }

    @Override // r0.AbstractC2055J
    public final void f(Rect rect, View view, RecyclerView recyclerView) {
        rect.set(0, 0, 0, 0);
        if (this.f1081n == 1) {
            rect.bottom = this.f1078k.getIntrinsicHeight() + this.f1079l;
        } else {
            rect.right = this.f1078k.getIntrinsicWidth() + this.f1079l;
        }
    }

    @Override // r0.AbstractC2055J
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        int height;
        int i6;
        int width;
        int i7;
        boolean z5;
        int i8;
        if (recyclerView.getLayoutManager() == null) {
            return;
        }
        int i9 = this.f1081n;
        int i10 = this.f1083p;
        Rect rect = this.f1085r;
        int i11 = 0;
        if (i9 == 1) {
            canvas.save();
            if (recyclerView.getClipToPadding()) {
                i7 = recyclerView.getPaddingLeft();
                width = recyclerView.getWidth() - recyclerView.getPaddingRight();
                canvas.clipRect(i7, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
            } else {
                width = recyclerView.getWidth();
                i7 = 0;
            }
            WeakHashMap weakHashMap = S.f2213a;
            if (recyclerView.getLayoutDirection() == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                i8 = i10;
            } else {
                i8 = this.f1082o;
            }
            int i12 = i7 + i8;
            if (z5) {
                i10 = this.f1082o;
            }
            int i13 = width - i10;
            int childCount = recyclerView.getChildCount();
            if (!this.f1084q) {
                childCount--;
            }
            while (i11 < childCount) {
                View childAt = recyclerView.getChildAt(i11);
                RecyclerView.T(childAt, rect);
                int round = Math.round(childAt.getTranslationY()) + rect.bottom;
                this.f1078k.setBounds(i12, (round - this.f1078k.getIntrinsicHeight()) - this.f1079l, i13, round);
                this.f1078k.draw(canvas);
                i11++;
            }
            canvas.restore();
            return;
        }
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            i6 = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), i6, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
        } else {
            height = recyclerView.getHeight();
            i6 = 0;
        }
        int i14 = i6 + this.f1082o;
        int i15 = height - i10;
        int childCount2 = recyclerView.getChildCount();
        while (i11 < childCount2) {
            View childAt2 = recyclerView.getChildAt(i11);
            recyclerView.getLayoutManager().getClass();
            RecyclerView.T(childAt2, rect);
            int round2 = Math.round(childAt2.getTranslationX()) + rect.right;
            this.f1078k.setBounds((round2 - this.f1078k.getIntrinsicWidth()) - this.f1079l, i14, round2, i15);
            this.f1078k.draw(canvas);
            i11++;
        }
        canvas.restore();
    }
}
