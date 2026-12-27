package com.google.android.material.internal;

import E0.e;
import G.n;
import I2.AbstractC0062f;
import O.S;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.support.v4.media.session.i;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bumptech.glide.d;
import e5.b;
import java.util.WeakHashMap;
import l.m;
import l.x;
import m.C1917h0;

/* loaded from: classes.dex */
public class NavigationMenuItemView extends AbstractC0062f implements x {

    /* renamed from: P, reason: collision with root package name */
    public static final int[] f16267P = {R.attr.state_checked};

    /* renamed from: F, reason: collision with root package name */
    public int f16268F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f16269G;

    /* renamed from: H, reason: collision with root package name */
    public boolean f16270H;

    /* renamed from: I, reason: collision with root package name */
    public final CheckedTextView f16271I;

    /* renamed from: J, reason: collision with root package name */
    public FrameLayout f16272J;

    /* renamed from: K, reason: collision with root package name */
    public m f16273K;

    /* renamed from: L, reason: collision with root package name */
    public ColorStateList f16274L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f16275M;

    /* renamed from: N, reason: collision with root package name */
    public Drawable f16276N;

    /* renamed from: O, reason: collision with root package name */
    public final e f16277O;

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e eVar = new e(2, this);
        this.f16277O = eVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.google.android.renderscript.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.google.android.renderscript.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.google.android.renderscript.R.id.design_menu_item_text);
        this.f16271I = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        S.p(checkedTextView, eVar);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f16272J == null) {
                this.f16272J = (FrameLayout) ((ViewStub) findViewById(com.google.android.renderscript.R.id.design_menu_item_action_area_stub)).inflate();
            }
            this.f16272J.removeAllViews();
            this.f16272J.addView(view);
        }
    }

    @Override // l.x
    public final void e(m mVar) {
        int i6;
        StateListDrawable stateListDrawable;
        this.f16273K = mVar;
        int i7 = mVar.f22221k;
        if (i7 > 0) {
            setId(i7);
        }
        if (mVar.isVisible()) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        setVisibility(i6);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(com.google.android.renderscript.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(f16267P, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap weakHashMap = S.f2213a;
            setBackground(stateListDrawable);
        }
        setCheckable(mVar.isCheckable());
        setChecked(mVar.isChecked());
        setEnabled(mVar.isEnabled());
        setTitle(mVar.f22225o);
        setIcon(mVar.getIcon());
        setActionView(mVar.getActionView());
        setContentDescription(mVar.f22208A);
        b.P(this, mVar.f22209B);
        m mVar2 = this.f16273K;
        CharSequence charSequence = mVar2.f22225o;
        CheckedTextView checkedTextView = this.f16271I;
        if (charSequence == null && mVar2.getIcon() == null && this.f16273K.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.f16272J;
            if (frameLayout != null) {
                C1917h0 c1917h0 = (C1917h0) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) c1917h0).width = -1;
                this.f16272J.setLayoutParams(c1917h0);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.f16272J;
        if (frameLayout2 != null) {
            C1917h0 c1917h02 = (C1917h0) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) c1917h02).width = -2;
            this.f16272J.setLayoutParams(c1917h02);
        }
    }

    @Override // l.x
    public m getItemData() {
        return this.f16273K;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i6) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i6 + 1);
        m mVar = this.f16273K;
        if (mVar != null && mVar.isCheckable() && this.f16273K.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f16267P);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z5) {
        refreshDrawableState();
        if (this.f16270H != z5) {
            this.f16270H = z5;
            this.f16277O.r(this.f16271I, 2048);
        }
    }

    public void setChecked(boolean z5) {
        refreshDrawableState();
        this.f16271I.setChecked(z5);
    }

    public void setHorizontalPadding(int i6) {
        setPadding(i6, getPaddingTop(), i6, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f16275M) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = i.R(drawable).mutate();
                drawable.setTintList(this.f16274L);
            }
            int i6 = this.f16268F;
            drawable.setBounds(0, 0, i6, i6);
        } else if (this.f16269G) {
            if (this.f16276N == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = n.f1239a;
                Drawable drawable2 = resources.getDrawable(com.google.android.renderscript.R.drawable.navigation_empty_icon, theme);
                this.f16276N = drawable2;
                if (drawable2 != null) {
                    int i7 = this.f16268F;
                    drawable2.setBounds(0, 0, i7, i7);
                }
            }
            drawable = this.f16276N;
        }
        this.f16271I.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i6) {
        this.f16271I.setCompoundDrawablePadding(i6);
    }

    public void setIconSize(int i6) {
        this.f16268F = i6;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        boolean z5;
        this.f16274L = colorStateList;
        if (colorStateList != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f16275M = z5;
        m mVar = this.f16273K;
        if (mVar != null) {
            setIcon(mVar.getIcon());
        }
    }

    public void setMaxLines(int i6) {
        this.f16271I.setMaxLines(i6);
    }

    public void setNeedsEmptyIcon(boolean z5) {
        this.f16269G = z5;
    }

    public void setTextAppearance(int i6) {
        d.S(this.f16271I, i6);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f16271I.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f16271I.setText(charSequence);
    }
}
