package androidx.appcompat.widget;

import I0.j;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.u;
import l.MenuC1884k;
import m.C1912f;
import m.C1922k;
import m.N0;
import m.W;
import m.X;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: k, reason: collision with root package name */
    public TypedValue f5136k;

    /* renamed from: l, reason: collision with root package name */
    public TypedValue f5137l;

    /* renamed from: m, reason: collision with root package name */
    public TypedValue f5138m;

    /* renamed from: n, reason: collision with root package name */
    public TypedValue f5139n;

    /* renamed from: o, reason: collision with root package name */
    public TypedValue f5140o;

    /* renamed from: p, reason: collision with root package name */
    public TypedValue f5141p;

    /* renamed from: q, reason: collision with root package name */
    public final Rect f5142q;

    /* renamed from: r, reason: collision with root package name */
    public W f5143r;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f5142q = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f5140o == null) {
            this.f5140o = new TypedValue();
        }
        return this.f5140o;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f5141p == null) {
            this.f5141p = new TypedValue();
        }
        return this.f5141p;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f5138m == null) {
            this.f5138m = new TypedValue();
        }
        return this.f5138m;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f5139n == null) {
            this.f5139n = new TypedValue();
        }
        return this.f5139n;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f5136k == null) {
            this.f5136k = new TypedValue();
        }
        return this.f5136k;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f5137l == null) {
            this.f5137l = new TypedValue();
        }
        return this.f5137l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        W w5 = this.f5143r;
        if (w5 != null) {
            w5.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C1922k c1922k;
        super.onDetachedFromWindow();
        W w5 = this.f5143r;
        if (w5 != null) {
            u uVar = (u) ((j) w5).f1536l;
            X x2 = uVar.f4993u;
            if (x2 != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) x2;
                actionBarOverlayLayout.e();
                ActionMenuView actionMenuView = ((N0) actionBarOverlayLayout.f5091o).f22416a.f5272k;
                if (actionMenuView != null && (c1922k = actionMenuView.f5106D) != null) {
                    c1922k.c();
                    C1912f c1912f = c1922k.f22532E;
                    if (c1912f != null && c1912f.b()) {
                        c1912f.f22254i.dismiss();
                    }
                }
            }
            if (uVar.f4998z != null) {
                uVar.f4987o.getDecorView().removeCallbacks(uVar.f4952A);
                if (uVar.f4998z.isShowing()) {
                    try {
                        uVar.f4998z.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                uVar.f4998z = null;
            }
            O.X x5 = uVar.f4953B;
            if (x5 != null) {
                x5.b();
            }
            MenuC1884k menuC1884k = uVar.t(0).f4939h;
            if (menuC1884k != null) {
                menuC1884k.c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i6, int i7) {
        boolean z5;
        int i8;
        boolean z6;
        int i9;
        int measuredWidth;
        TypedValue typedValue;
        int i10;
        int i11;
        float fraction;
        TypedValue typedValue2;
        int i12;
        int i13;
        float fraction2;
        TypedValue typedValue3;
        int i14;
        int i15;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z7 = true;
        if (displayMetrics.widthPixels < displayMetrics.heightPixels) {
            z5 = true;
        } else {
            z5 = false;
        }
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        Rect rect = this.f5142q;
        if (mode == Integer.MIN_VALUE) {
            if (z5) {
                typedValue3 = this.f5139n;
            } else {
                typedValue3 = this.f5138m;
            }
            if (typedValue3 != null && (i14 = typedValue3.type) != 0) {
                if (i14 == 5) {
                    fraction3 = typedValue3.getDimension(displayMetrics);
                } else if (i14 == 6) {
                    int i16 = displayMetrics.widthPixels;
                    fraction3 = typedValue3.getFraction(i16, i16);
                } else {
                    i15 = 0;
                    if (i15 > 0) {
                        i8 = View.MeasureSpec.makeMeasureSpec(Math.min(i15 - (rect.left + rect.right), View.MeasureSpec.getSize(i6)), 1073741824);
                        z6 = true;
                        if (mode2 == Integer.MIN_VALUE) {
                            if (z5) {
                                typedValue2 = this.f5140o;
                            } else {
                                typedValue2 = this.f5141p;
                            }
                            if (typedValue2 != null && (i12 = typedValue2.type) != 0) {
                                if (i12 == 5) {
                                    fraction2 = typedValue2.getDimension(displayMetrics);
                                } else if (i12 == 6) {
                                    int i17 = displayMetrics.heightPixels;
                                    fraction2 = typedValue2.getFraction(i17, i17);
                                } else {
                                    i13 = 0;
                                    if (i13 > 0) {
                                        i9 = View.MeasureSpec.makeMeasureSpec(Math.min(i13 - (rect.top + rect.bottom), View.MeasureSpec.getSize(i7)), 1073741824);
                                        super.onMeasure(i8, i9);
                                        measuredWidth = getMeasuredWidth();
                                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                                        if (!z6 && mode == Integer.MIN_VALUE) {
                                            if (!z5) {
                                                typedValue = this.f5137l;
                                            } else {
                                                typedValue = this.f5136k;
                                            }
                                            if (typedValue != null && (i10 = typedValue.type) != 0) {
                                                if (i10 != 5) {
                                                    fraction = typedValue.getDimension(displayMetrics);
                                                } else if (i10 == 6) {
                                                    int i18 = displayMetrics.widthPixels;
                                                    fraction = typedValue.getFraction(i18, i18);
                                                } else {
                                                    i11 = 0;
                                                    if (i11 > 0) {
                                                        i11 -= rect.left + rect.right;
                                                    }
                                                    if (measuredWidth < i11) {
                                                        makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
                                                        if (!z7) {
                                                            super.onMeasure(makeMeasureSpec, i9);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                }
                                                i11 = (int) fraction;
                                                if (i11 > 0) {
                                                }
                                                if (measuredWidth < i11) {
                                                }
                                            }
                                        }
                                        z7 = false;
                                        if (!z7) {
                                        }
                                    }
                                }
                                i13 = (int) fraction2;
                                if (i13 > 0) {
                                }
                            }
                        }
                        i9 = i7;
                        super.onMeasure(i8, i9);
                        measuredWidth = getMeasuredWidth();
                        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
                        if (!z6) {
                            if (!z5) {
                            }
                            if (typedValue != null) {
                                if (i10 != 5) {
                                }
                                i11 = (int) fraction;
                                if (i11 > 0) {
                                }
                                if (measuredWidth < i11) {
                                }
                            }
                        }
                        z7 = false;
                        if (!z7) {
                        }
                    }
                }
                i15 = (int) fraction3;
                if (i15 > 0) {
                }
            }
        }
        i8 = i6;
        z6 = false;
        if (mode2 == Integer.MIN_VALUE) {
        }
        i9 = i7;
        super.onMeasure(i8, i9);
        measuredWidth = getMeasuredWidth();
        int makeMeasureSpec22 = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (!z6) {
        }
        z7 = false;
        if (!z7) {
        }
    }

    public void setAttachListener(W w5) {
        this.f5143r = w5;
    }
}
