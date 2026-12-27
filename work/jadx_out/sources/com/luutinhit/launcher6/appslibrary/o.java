package com.luutinhit.launcher6.appslibrary;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.luutinhit.launcher6.leftpage.SlidingUpWidgetsAppStyle;
import java.lang.ref.WeakReference;
import java.util.Objects;
import o3.ViewOnClickListenerC1988d;

/* loaded from: classes.dex */
public final class o extends V.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17750a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17751b;

    public /* synthetic */ o(int i6, Object obj) {
        this.f17750a = i6;
        this.f17751b = obj;
    }

    @Override // V.d
    public final int a(int i6, View view) {
        View view2;
        int i7;
        View view3;
        int i8;
        View view4;
        View view5;
        int i9;
        int i10;
        switch (this.f17750a) {
            case 0:
                s sVar = (s) this.f17751b;
                view2 = sVar.mAppsLibrary;
                if (view == view2) {
                    Objects.toString(view);
                    if (sVar.isLayoutRtlSupport()) {
                        int width = sVar.getWidth();
                        int paddingRight = sVar.getPaddingRight();
                        view3 = sVar.mAppsLibrary;
                        int width2 = width - (view3.getWidth() + paddingRight);
                        i8 = sVar.mRange;
                        return Math.max(Math.min(i6, width2), width2 - i8);
                    }
                    int paddingLeft = sVar.getPaddingLeft();
                    i7 = sVar.mRange;
                    return Math.min(Math.max(i6, paddingLeft), i7 + paddingLeft);
                }
                return i6;
            case 1:
                s sVar2 = (s) this.f17751b;
                view4 = sVar2.mLeftPage;
                if (view == view4) {
                    Objects.toString(view);
                    if (sVar2.isLayoutRtlSupport()) {
                        int paddingLeft2 = sVar2.getPaddingLeft();
                        i10 = sVar2.mRange;
                        return Math.min(Math.max(i6, paddingLeft2), i10 + paddingLeft2);
                    }
                    int width3 = sVar2.getWidth();
                    int paddingRight2 = sVar2.getPaddingRight();
                    view5 = sVar2.mLeftPage;
                    int width4 = width3 - (view5.getWidth() + paddingRight2);
                    i9 = sVar2.mRange;
                    return Math.max(Math.min(i6, width4), width4 - i9);
                }
                return i6;
            default:
                return view.getLeft();
        }
    }

    @Override // V.d
    public int b(View view, int i6) {
        int i7;
        switch (this.f17750a) {
            case 2:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f17751b;
                int x2 = bottomSheetBehavior.x();
                if (bottomSheetBehavior.f16062G) {
                    i7 = bottomSheetBehavior.f16072Q;
                } else {
                    i7 = bottomSheetBehavior.f16060E;
                }
                if (i6 < x2) {
                    return x2;
                }
                if (i6 > i7) {
                    return i7;
                }
                return i6;
            default:
                return super.b(view, i6);
        }
    }

    @Override // V.d
    public int c(View view) {
        int i6;
        int i7;
        switch (this.f17750a) {
            case 0:
                i6 = ((s) this.f17751b).mWidth;
                return i6;
            case 1:
                Objects.toString(view);
                i7 = ((s) this.f17751b).mWidth;
                return i7;
            default:
                return super.c(view);
        }
    }

    @Override // V.d
    public int d() {
        switch (this.f17750a) {
            case 2:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f17751b;
                if (bottomSheetBehavior.f16062G) {
                    return bottomSheetBehavior.f16072Q;
                }
                return bottomSheetBehavior.f16060E;
            default:
                return super.d();
        }
    }

    @Override // V.d
    public void h(int i6) {
        switch (this.f17750a) {
            case 2:
                if (i6 == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f17751b;
                    if (bottomSheetBehavior.f16064I) {
                        bottomSheetBehavior.B(1);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // V.d
    public final void i(View view, int i6, int i7) {
        View view2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        View view3;
        View view4;
        int i13;
        int i14;
        View view5;
        int i15;
        int i16;
        int i17;
        int i18;
        View view6;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        View view7;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        View view8;
        View view9;
        int i29;
        int i30;
        View view10;
        int i31;
        int i32;
        int i33;
        int i34;
        View view11;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int unused;
        int unused2;
        int unused3;
        int unused4;
        switch (this.f17750a) {
            case 0:
                Objects.toString(view);
                s sVar = (s) this.f17751b;
                if (sVar.isLayoutRtlSupport()) {
                    view6 = sVar.mAppsLibrary;
                    if (view == view6) {
                        sVar.mLeftOfAppsLibrary = i6;
                    } else {
                        i19 = sVar.mLeftOfAppsLibrary;
                        sVar.mLeftOfAppsLibrary = i19 - i6;
                    }
                    i20 = sVar.mLeftOfAppsLibrary;
                    if (i20 > 0) {
                        sVar.mLeftOfAppsLibrary = 0;
                    } else {
                        i21 = sVar.mLeftOfAppsLibrary;
                        i22 = sVar.mRange;
                        if (i21 < (-i22)) {
                            i23 = sVar.mRange;
                            sVar.mLeftOfAppsLibrary = -i23;
                        }
                    }
                } else {
                    view2 = sVar.mAppsLibrary;
                    if (view == view2) {
                        sVar.mLeftOfAppsLibrary = i6;
                    } else {
                        i8 = sVar.mLeftOfAppsLibrary;
                        sVar.mLeftOfAppsLibrary = i8 + i6;
                    }
                    i9 = sVar.mLeftOfAppsLibrary;
                    if (i9 < 0) {
                        sVar.mLeftOfAppsLibrary = 0;
                    } else {
                        i10 = sVar.mLeftOfAppsLibrary;
                        i11 = sVar.mRange;
                        if (i10 > i11) {
                            i12 = sVar.mRange;
                            sVar.mLeftOfAppsLibrary = i12;
                        }
                    }
                }
                unused3 = sVar.mLeftOfAppsLibrary;
                view3 = sVar.mDragLayer;
                if (view == view3) {
                    view4 = sVar.mDragLayer;
                    i13 = sVar.mWidth;
                    i14 = sVar.mHeight;
                    view4.layout(0, 0, i13, i14);
                    view5 = sVar.mAppsLibrary;
                    i15 = sVar.mLeftOfAppsLibrary;
                    i16 = sVar.mLeftOfAppsLibrary;
                    i17 = sVar.mWidth;
                    int i40 = i17 + i16;
                    i18 = sVar.mHeight;
                    view5.layout(i15, 0, i40, i18);
                }
                unused4 = sVar.mLeftOfAppsLibrary;
                return;
            case 1:
                Objects.toString(view);
                s sVar2 = (s) this.f17751b;
                if (sVar2.isLayoutRtlSupport()) {
                    view11 = sVar2.mLeftPage;
                    if (view == view11) {
                        sVar2.mLeftOfLeftPage = i6;
                    } else {
                        i35 = sVar2.mLeftOfLeftPage;
                        sVar2.mLeftOfLeftPage = i35 + i6;
                    }
                    i36 = sVar2.mLeftOfLeftPage;
                    if (i36 < 0) {
                        sVar2.mLeftOfLeftPage = 0;
                    } else {
                        i37 = sVar2.mLeftOfLeftPage;
                        i38 = sVar2.mRange;
                        if (i37 > i38) {
                            i39 = sVar2.mRange;
                            sVar2.mLeftOfLeftPage = i39;
                        }
                    }
                } else {
                    view7 = sVar2.mLeftPage;
                    if (view == view7) {
                        sVar2.mLeftOfLeftPage = i6;
                    } else {
                        i24 = sVar2.mLeftOfLeftPage;
                        sVar2.mLeftOfLeftPage = i24 - i6;
                    }
                    i25 = sVar2.mLeftOfLeftPage;
                    if (i25 > 0) {
                        sVar2.mLeftOfLeftPage = 0;
                    } else {
                        i26 = sVar2.mLeftOfLeftPage;
                        i27 = sVar2.mRange;
                        if (i26 < (-i27)) {
                            i28 = sVar2.mRange;
                            sVar2.mLeftOfLeftPage = -i28;
                        }
                    }
                }
                unused = sVar2.mLeftOfLeftPage;
                view8 = sVar2.mDragLayer;
                if (view == view8) {
                    view9 = sVar2.mDragLayer;
                    i29 = sVar2.mWidth;
                    i30 = sVar2.mHeight;
                    view9.layout(0, 0, i29, i30);
                    view10 = sVar2.mLeftPage;
                    i31 = sVar2.mLeftOfLeftPage;
                    i32 = sVar2.mLeftOfLeftPage;
                    i33 = sVar2.mWidth;
                    int i41 = i33 + i32;
                    i34 = sVar2.mHeight;
                    view10.layout(i31, 0, i41, i34);
                }
                unused2 = sVar2.mLeftOfLeftPage;
                return;
            default:
                ((BottomSheetBehavior) this.f17751b).u(i7);
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        if (r11 > r2.f16058C) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0072, code lost:
    
        if (java.lang.Math.abs(r10.getTop() - r2.x()) < java.lang.Math.abs(r10.getTop() - r2.f16058C)) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bd, code lost:
    
        if (java.lang.Math.abs(r11 - r2.f16057B) < java.lang.Math.abs(r11 - r2.f16060E)) goto L8;
     */
    @Override // V.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(View view, float f6, float f7) {
        View view2;
        View view3;
        int i6;
        int i7;
        int i8;
        int i9;
        View view4;
        View view5;
        int i10;
        int i11;
        int i12;
        int i13;
        View view6;
        View view7;
        int i14;
        int i15;
        int i16;
        int i17;
        View view8;
        View view9;
        int i18;
        int i19;
        int i20;
        int i21;
        switch (this.f17750a) {
            case 0:
                Objects.toString(view);
                s sVar = (s) this.f17751b;
                if (sVar.isLayoutRtlSupport()) {
                    if (f6 < 0.0f) {
                        sVar.closeAppsLibrary();
                        return;
                    }
                    if (f6 <= 0.0f) {
                        view4 = sVar.mAppsLibrary;
                        if (view == view4) {
                            i12 = sVar.mLeftOfAppsLibrary;
                            double abs = Math.abs(i12);
                            i13 = sVar.mRange;
                            if (abs < i13 * 0.7d) {
                                sVar.closeAppsLibrary();
                                return;
                            }
                        }
                        view5 = sVar.mDragLayer;
                        if (view == view5) {
                            i10 = sVar.mLeftOfAppsLibrary;
                            double abs2 = Math.abs(i10);
                            i11 = sVar.mRange;
                            if (abs2 < i11 * 0.3d) {
                                sVar.closeAppsLibrary();
                                return;
                            }
                        }
                        sVar.openAppsLibrary();
                        return;
                    }
                    sVar.openAppsLibrary();
                    return;
                }
                if (f6 > 0.0f) {
                    sVar.closeAppsLibrary();
                    return;
                }
                if (f6 >= 0.0f) {
                    view2 = sVar.mAppsLibrary;
                    if (view == view2) {
                        i8 = sVar.mLeftOfAppsLibrary;
                        double d6 = i8;
                        i9 = sVar.mRange;
                        if (d6 > i9 * 0.3d) {
                            sVar.closeAppsLibrary();
                            return;
                        }
                    }
                    view3 = sVar.mDragLayer;
                    if (view == view3) {
                        i6 = sVar.mLeftOfAppsLibrary;
                        double d7 = i6;
                        i7 = sVar.mRange;
                        if (d7 > i7 * 0.7d) {
                            sVar.closeAppsLibrary();
                            return;
                        }
                    }
                    sVar.openAppsLibrary();
                    return;
                }
                sVar.openAppsLibrary();
                return;
            case 1:
                Objects.toString(view);
                s sVar2 = (s) this.f17751b;
                if (sVar2.isLayoutRtlSupport()) {
                    if (f6 > 0.0f) {
                        sVar2.closeLeftPage();
                        return;
                    }
                    if (f6 >= 0.0f) {
                        view8 = sVar2.mLeftPage;
                        if (view == view8) {
                            i20 = sVar2.mLeftOfLeftPage;
                            double d8 = i20;
                            i21 = sVar2.mRange;
                            if (d8 > i21 * 0.3d) {
                                sVar2.closeLeftPage();
                                return;
                            }
                        }
                        view9 = sVar2.mDragLayer;
                        if (view == view9) {
                            i18 = sVar2.mLeftOfLeftPage;
                            double d9 = i18;
                            i19 = sVar2.mRange;
                            if (d9 > i19 * 0.7d) {
                                sVar2.closeLeftPage();
                                return;
                            }
                        }
                        sVar2.openLeftPage();
                        return;
                    }
                    sVar2.openLeftPage();
                    return;
                }
                if (f6 < 0.0f) {
                    sVar2.closeLeftPage();
                    return;
                }
                if (f6 <= 0.0f) {
                    view6 = sVar2.mLeftPage;
                    if (view == view6) {
                        i16 = sVar2.mLeftOfLeftPage;
                        double abs3 = Math.abs(i16);
                        i17 = sVar2.mRange;
                        if (abs3 < i17 * 0.7d) {
                            sVar2.closeLeftPage();
                            return;
                        }
                    }
                    view7 = sVar2.mDragLayer;
                    if (view == view7) {
                        i14 = sVar2.mLeftOfLeftPage;
                        double abs4 = Math.abs(i14);
                        i15 = sVar2.mRange;
                        if (abs4 < i15 * 0.3d) {
                            sVar2.closeLeftPage();
                            return;
                        }
                    }
                    sVar2.openLeftPage();
                    return;
                }
                sVar2.openLeftPage();
                return;
            default:
                int i22 = 6;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f17751b;
                if (f7 < 0.0f) {
                    if (!bottomSheetBehavior.f16084b) {
                        int top = view.getTop();
                        System.currentTimeMillis();
                        bottomSheetBehavior.getClass();
                        break;
                    }
                    i22 = 3;
                    bottomSheetBehavior.getClass();
                    bottomSheetBehavior.D(i22, view, true);
                    return;
                }
                if (bottomSheetBehavior.f16062G && bottomSheetBehavior.C(view, f7)) {
                    if (Math.abs(f6) >= Math.abs(f7) || f7 <= 500.0f) {
                        if (view.getTop() <= (bottomSheetBehavior.x() + bottomSheetBehavior.f16072Q) / 2) {
                            if (!bottomSheetBehavior.f16084b) {
                                break;
                            }
                            i22 = 3;
                            bottomSheetBehavior.getClass();
                            bottomSheetBehavior.D(i22, view, true);
                            return;
                        }
                    }
                    i22 = 5;
                    bottomSheetBehavior.getClass();
                    bottomSheetBehavior.D(i22, view, true);
                    return;
                }
                if (f7 != 0.0f && Math.abs(f6) <= Math.abs(f7)) {
                    if (!bottomSheetBehavior.f16084b) {
                        int top2 = view.getTop();
                        if (Math.abs(top2 - bottomSheetBehavior.f16058C) < Math.abs(top2 - bottomSheetBehavior.f16060E)) {
                            bottomSheetBehavior.getClass();
                        }
                    }
                    i22 = 4;
                } else {
                    int top3 = view.getTop();
                    if (bottomSheetBehavior.f16084b) {
                        break;
                    } else {
                        int i23 = bottomSheetBehavior.f16058C;
                        if (top3 < i23) {
                            if (top3 >= Math.abs(top3 - bottomSheetBehavior.f16060E)) {
                                bottomSheetBehavior.getClass();
                            }
                            i22 = 3;
                        } else {
                            if (Math.abs(top3 - i23) < Math.abs(top3 - bottomSheetBehavior.f16060E)) {
                                bottomSheetBehavior.getClass();
                            }
                            i22 = 4;
                        }
                    }
                }
                bottomSheetBehavior.getClass();
                bottomSheetBehavior.D(i22, view, true);
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        if (r5.canScrollVertically(-1) != false) goto L27;
     */
    @Override // V.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(int i6, View view) {
        View view2;
        View view3;
        View view4;
        View view5;
        View view6;
        switch (this.f17750a) {
            case 0:
                view2 = ((s) this.f17751b).mAppsLibrary;
                if (view == view2) {
                    return true;
                }
                return false;
            case 1:
                Objects.toString(view);
                s sVar = (s) this.f17751b;
                view3 = sVar.mLeftPage;
                if (view == view3) {
                    view4 = sVar.mLeftPage;
                    if (view4 instanceof ViewOnClickListenerC1988d) {
                        view5 = sVar.mLeftPage;
                        SlidingUpWidgetsAppStyle slidingUpWidgetsAppStyle = ((ViewOnClickListenerC1988d) view5).f23334s;
                        if (slidingUpWidgetsAppStyle == null || slidingUpWidgetsAppStyle.getPanelState() != A3.e.f99k) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f17751b;
                int i7 = bottomSheetBehavior.f16065J;
                if (i7 != 1 && !bottomSheetBehavior.f16079X) {
                    if (i7 == 3 && bottomSheetBehavior.f16077V == i6) {
                        WeakReference weakReference = bottomSheetBehavior.f16074S;
                        if (weakReference != null) {
                            view6 = (View) weakReference.get();
                        } else {
                            view6 = null;
                        }
                        if (view6 != null) {
                            break;
                        }
                    }
                    System.currentTimeMillis();
                    WeakReference weakReference2 = bottomSheetBehavior.f16073R;
                    if (weakReference2 != null && weakReference2.get() == view) {
                        return true;
                    }
                }
                return false;
        }
    }
}
