package L2;

import android.R;
import android.content.res.ColorStateList;
import e5.b;
import m.C1897C;

/* loaded from: classes.dex */
public final class a extends C1897C {

    /* renamed from: q, reason: collision with root package name */
    public static final int[][] f2055q = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: o, reason: collision with root package name */
    public ColorStateList f2056o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2057p;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f2056o == null) {
            int t5 = b.t(com.google.android.renderscript.R.attr.colorControlActivated, this);
            int t6 = b.t(com.google.android.renderscript.R.attr.colorOnSurface, this);
            int t7 = b.t(com.google.android.renderscript.R.attr.colorSurface, this);
            this.f2056o = new ColorStateList(f2055q, new int[]{b.C(t7, 1.0f, t5), b.C(t7, 0.54f, t6), b.C(t7, 0.38f, t6), b.C(t7, 0.38f, t6)});
        }
        return this.f2056o;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f2057p && getButtonTintList() == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z5) {
        this.f2057p = z5;
        if (z5) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }
}
