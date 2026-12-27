package com.google.android.material.appbar;

import B.j;
import I2.C;
import O.I;
import O.S;
import P2.g;
import U2.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.i;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.renderscript.R;
import e5.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import s2.AbstractC2111a;

/* loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* renamed from: g0, reason: collision with root package name */
    public static final ImageView.ScaleType[] f16043g0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: b0, reason: collision with root package name */
    public Integer f16044b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f16045c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f16046d0;

    /* renamed from: e0, reason: collision with root package name */
    public ImageView.ScaleType f16047e0;
    public Boolean f0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        super(a.a(context, attributeSet, R.attr.toolbarStyle, R.style.Widget_MaterialComponents_Toolbar), attributeSet, 0);
        Context context2 = getContext();
        TypedArray g = C.g(context2, attributeSet, AbstractC2111a.f24026w, R.attr.toolbarStyle, R.style.Widget_MaterialComponents_Toolbar, new int[0]);
        if (g.hasValue(2)) {
            setNavigationIconTint(g.getColor(2, -1));
        }
        this.f16045c0 = g.getBoolean(4, false);
        this.f16046d0 = g.getBoolean(3, false);
        int i6 = g.getInt(1, -1);
        if (i6 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f16043g0;
            if (i6 < scaleTypeArr.length) {
                this.f16047e0 = scaleTypeArr[i6];
            }
        }
        if (g.hasValue(0)) {
            this.f0 = Boolean.valueOf(g.getBoolean(0, false));
        }
        g.recycle();
        Drawable background = getBackground();
        if (background != null && !(background instanceof ColorDrawable)) {
            return;
        }
        g gVar = new g();
        gVar.k(ColorStateList.valueOf(background != null ? ((ColorDrawable) background).getColor() : 0));
        gVar.i(context2);
        WeakHashMap weakHashMap = S.f2213a;
        gVar.j(I.e(this));
        setBackground(gVar);
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f16047e0;
    }

    public Integer getNavigationIconTint() {
        return this.f16044b0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof g) {
            b.O(this, (g) background);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        TextView textView;
        TextView textView2;
        ImageView imageView;
        Drawable drawable;
        super.onLayout(z5, i6, i7, i8, i9);
        int i10 = 0;
        ImageView imageView2 = null;
        if (this.f16045c0 || this.f16046d0) {
            ArrayList e = C.e(this, getTitle());
            boolean isEmpty = e.isEmpty();
            j jVar = C.f1550c;
            if (isEmpty) {
                textView = null;
            } else {
                textView = (TextView) Collections.min(e, jVar);
            }
            ArrayList e4 = C.e(this, getSubtitle());
            if (e4.isEmpty()) {
                textView2 = null;
            } else {
                textView2 = (TextView) Collections.max(e4, jVar);
            }
            if (textView != null || textView2 != null) {
                int measuredWidth = getMeasuredWidth();
                int i11 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i12 = 0; i12 < getChildCount(); i12++) {
                    View childAt = getChildAt(i12);
                    if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                        if (childAt.getRight() < i11 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i11 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.f16045c0 && textView != null) {
                    t(textView, pair);
                }
                if (this.f16046d0 && textView2 != null) {
                    t(textView2, pair);
                }
            }
        }
        Drawable logo = getLogo();
        if (logo != null) {
            while (true) {
                if (i10 >= getChildCount()) {
                    break;
                }
                View childAt2 = getChildAt(i10);
                if ((childAt2 instanceof ImageView) && (drawable = (imageView = (ImageView) childAt2).getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = imageView;
                    break;
                }
                i10++;
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.f0;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f16047e0;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        Drawable background = getBackground();
        if (background instanceof g) {
            ((g) background).j(f6);
        }
    }

    public void setLogoAdjustViewBounds(boolean z5) {
        Boolean bool = this.f0;
        if (bool != null && bool.booleanValue() == z5) {
            return;
        }
        this.f0 = Boolean.valueOf(z5);
        requestLayout();
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f16047e0 != scaleType) {
            this.f16047e0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.f16044b0 != null) {
            drawable = i.R(drawable.mutate());
            drawable.setTint(this.f16044b0.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i6) {
        this.f16044b0 = Integer.valueOf(i6);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z5) {
        if (this.f16046d0 != z5) {
            this.f16046d0 = z5;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z5) {
        if (this.f16045c0 != z5) {
            this.f16045c0 = z5;
            requestLayout();
        }
    }

    public final void t(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i6 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i7 = measuredWidth2 + i6;
        int max = Math.max(Math.max(((Integer) pair.first).intValue() - i6, 0), Math.max(i7 - ((Integer) pair.second).intValue(), 0));
        if (max > 0) {
            i6 += max;
            i7 -= max;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i7 - i6, 1073741824), textView.getMeasuredHeightAndState());
        }
        textView.layout(i6, textView.getTop(), i7, textView.getBottom());
    }
}
