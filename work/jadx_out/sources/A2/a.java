package A2;

import I2.C;
import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.appcompat.widget.AppCompatCheckBox;
import e2.e;
import e5.b;

/* loaded from: classes.dex */
public final class a extends AppCompatCheckBox {

    /* renamed from: r, reason: collision with root package name */
    public static final int[][] f92r = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: o, reason: collision with root package name */
    public ColorStateList f93o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f94p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f95q;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f93o == null) {
            int t5 = b.t(com.google.android.renderscript.R.attr.colorControlActivated, this);
            int t6 = b.t(com.google.android.renderscript.R.attr.colorSurface, this);
            int t7 = b.t(com.google.android.renderscript.R.attr.colorOnSurface, this);
            this.f93o = new ColorStateList(f92r, new int[]{b.C(t6, 1.0f, t5), b.C(t6, 0.54f, t7), b.C(t6, 0.38f, t7), b.C(t6, 0.38f, t7)});
        }
        return this.f93o;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f94p && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable q5;
        int i6;
        if (this.f95q && TextUtils.isEmpty(getText()) && (q5 = e.q(this)) != null) {
            if (C.f(this)) {
                i6 = -1;
            } else {
                i6 = 1;
            }
            int width = ((getWidth() - q5.getIntrinsicWidth()) / 2) * i6;
            int save = canvas.save();
            canvas.translate(width, 0.0f);
            super.onDraw(canvas);
            canvas.restoreToCount(save);
            if (getBackground() != null) {
                Rect bounds = q5.getBounds();
                getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
                return;
            }
            return;
        }
        super.onDraw(canvas);
    }

    public void setCenterIfNoTextEnabled(boolean z5) {
        this.f95q = z5;
    }

    public void setUseMaterialThemeColors(boolean z5) {
        this.f94p = z5;
        if (z5) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }
}
