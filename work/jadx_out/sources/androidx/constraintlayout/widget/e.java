package androidx.constraintlayout.widget;

import android.view.View;
import android.view.ViewGroup;
import x.C2216b;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f5682a;

    /* renamed from: b, reason: collision with root package name */
    public int f5683b;

    /* renamed from: c, reason: collision with root package name */
    public int f5684c;

    /* renamed from: d, reason: collision with root package name */
    public int f5685d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f5686f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ConstraintLayout f5687h;

    public e(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f5687h = constraintLayout;
        this.f5682a = constraintLayout2;
    }

    public static boolean a(int i6, int i7, int i8) {
        if (i6 != i7) {
            int mode = View.MeasureSpec.getMode(i6);
            int mode2 = View.MeasureSpec.getMode(i7);
            int size = View.MeasureSpec.getSize(i7);
            if (mode2 == 1073741824) {
                if ((mode == Integer.MIN_VALUE || mode == 0) && i8 == size) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d1 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(w.e eVar, C2216b c2216b) {
        int makeMeasureSpec;
        int i6;
        int ordinal;
        int makeMeasureSpec2;
        w.f fVar;
        w.d dVar;
        boolean z5;
        boolean z6;
        w.d dVar2;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        int baseline;
        int i7;
        int i8;
        ConstraintLayout constraintLayout;
        int i9;
        int i10;
        boolean z11;
        boolean z12;
        int i11;
        boolean z13;
        boolean z14;
        int i12;
        boolean z15;
        boolean z16;
        int i13;
        if (eVar != null) {
            if (eVar.f24470h0 == 8) {
                c2216b.e = 0;
                c2216b.f24952f = 0;
                c2216b.g = 0;
                return;
            }
            if (eVar.f24452U != null) {
                ConstraintLayout constraintLayout2 = this.f5687h;
                ConstraintLayout.access$000(constraintLayout2);
                w.d dVar3 = c2216b.f24948a;
                w.d dVar4 = c2216b.f24949b;
                int i14 = c2216b.f24950c;
                int i15 = c2216b.f24951d;
                int i16 = this.f5683b + this.f5684c;
                int i17 = this.f5685d;
                View view = eVar.f24468g0;
                int ordinal2 = dVar3.ordinal();
                w.c cVar = eVar.f24442K;
                w.c cVar2 = eVar.f24440I;
                if (ordinal2 != 0) {
                    if (ordinal2 != 1) {
                        if (ordinal2 != 2) {
                            if (ordinal2 != 3) {
                                i6 = 0;
                            } else {
                                int i18 = this.f5686f;
                                if (cVar2 != null) {
                                    i13 = cVar2.g;
                                } else {
                                    i13 = 0;
                                }
                                if (cVar != null) {
                                    i13 += cVar.g;
                                }
                                i6 = ViewGroup.getChildMeasureSpec(i18, i17 + i13, -1);
                            }
                            ordinal = dVar4.ordinal();
                            if (ordinal == 0) {
                                if (ordinal != 1) {
                                    if (ordinal != 2) {
                                        if (ordinal != 3) {
                                            makeMeasureSpec2 = 0;
                                        } else {
                                            int i19 = this.g;
                                            if (cVar2 != null) {
                                                i12 = eVar.f24441J.g;
                                            } else {
                                                i12 = 0;
                                            }
                                            if (cVar != null) {
                                                i12 += eVar.f24443L.g;
                                            }
                                            makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i19, i16 + i12, -1);
                                        }
                                    } else {
                                        makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i16, -2);
                                        if (eVar.f24491s == 1) {
                                            z13 = true;
                                        } else {
                                            z13 = false;
                                        }
                                        int i20 = c2216b.f24955j;
                                        if (i20 == 1 || i20 == 2) {
                                            if (view.getMeasuredWidth() == eVar.q()) {
                                                z14 = true;
                                            } else {
                                                z14 = false;
                                            }
                                            if (c2216b.f24955j == 2 || !z13 || ((z13 && z14) || eVar.B())) {
                                                makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.k(), 1073741824);
                                            }
                                        }
                                    }
                                } else {
                                    makeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i16, -2);
                                }
                            } else {
                                makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                            }
                            fVar = (w.f) eVar.f24452U;
                            if (fVar != null) {
                                i11 = constraintLayout2.mOptimizationLevel;
                                if (w.j.c(i11, 256) && view.getMeasuredWidth() == eVar.q() && view.getMeasuredWidth() < fVar.q() && view.getMeasuredHeight() == eVar.k() && view.getMeasuredHeight() < fVar.k() && view.getBaseline() == eVar.f24461b0 && !eVar.z() && a(eVar.f24438G, i6, eVar.q()) && a(eVar.f24439H, makeMeasureSpec2, eVar.k())) {
                                    c2216b.e = eVar.q();
                                    c2216b.f24952f = eVar.k();
                                    c2216b.g = eVar.f24461b0;
                                    return;
                                }
                            }
                            dVar = w.d.f24429m;
                            if (dVar3 != dVar) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (dVar4 != dVar) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            dVar2 = w.d.f24430n;
                            w.d dVar5 = w.d.f24427k;
                            if (dVar4 == dVar2 && dVar4 != dVar5) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (dVar3 == dVar2 && dVar3 != dVar5) {
                                z8 = false;
                            } else {
                                z8 = true;
                            }
                            if (!z5 && eVar.f24455X > 0.0f) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            if (!z6 && eVar.f24455X > 0.0f) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (view != null) {
                                return;
                            }
                            d dVar6 = (d) view.getLayoutParams();
                            int i21 = c2216b.f24955j;
                            if (i21 != 1 && i21 != 2 && z5 && eVar.f24489r == 0 && z6 && eVar.f24491s == 0) {
                                constraintLayout = constraintLayout2;
                                i8 = 0;
                                i10 = -1;
                                baseline = 0;
                                i7 = 0;
                            } else {
                                view.measure(i6, makeMeasureSpec2);
                                eVar.f24438G = i6;
                                eVar.f24439H = makeMeasureSpec2;
                                eVar.g = false;
                                int measuredWidth = view.getMeasuredWidth();
                                int measuredHeight = view.getMeasuredHeight();
                                baseline = view.getBaseline();
                                int i22 = eVar.f24494u;
                                if (i22 > 0) {
                                    i7 = Math.max(i22, measuredWidth);
                                } else {
                                    i7 = measuredWidth;
                                }
                                int i23 = eVar.f24495v;
                                if (i23 > 0) {
                                    i7 = Math.min(i23, i7);
                                }
                                int i24 = eVar.f24497x;
                                if (i24 > 0) {
                                    i8 = Math.max(i24, measuredHeight);
                                } else {
                                    i8 = measuredHeight;
                                }
                                constraintLayout = constraintLayout2;
                                int i25 = eVar.f24498y;
                                if (i25 > 0) {
                                    i8 = Math.min(i25, i8);
                                }
                                i9 = constraintLayout.mOptimizationLevel;
                                boolean z17 = z10;
                                if (!w.j.c(i9, 1)) {
                                    if (z9 && z7) {
                                        i7 = (int) ((i8 * eVar.f24455X) + 0.5f);
                                    } else if (z17 && z8) {
                                        i8 = (int) ((i7 / eVar.f24455X) + 0.5f);
                                    }
                                }
                                if (measuredWidth == i7 && measuredHeight == i8) {
                                    i10 = -1;
                                } else {
                                    if (measuredWidth != i7) {
                                        i6 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                                    }
                                    if (measuredHeight != i8) {
                                        makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                                    }
                                    view.measure(i6, makeMeasureSpec2);
                                    eVar.f24438G = i6;
                                    eVar.f24439H = makeMeasureSpec2;
                                    eVar.g = false;
                                    i7 = view.getMeasuredWidth();
                                    i8 = view.getMeasuredHeight();
                                    baseline = view.getBaseline();
                                    i10 = -1;
                                }
                            }
                            if (baseline != i10) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (i7 == c2216b.f24950c && i8 == c2216b.f24951d) {
                                z12 = false;
                            } else {
                                z12 = true;
                            }
                            c2216b.f24954i = z12;
                            if (dVar6.f5648c0) {
                                z11 = true;
                            }
                            if (z11 && baseline != -1 && eVar.f24461b0 != baseline) {
                                c2216b.f24954i = true;
                            }
                            c2216b.e = i7;
                            c2216b.f24952f = i8;
                            c2216b.f24953h = z11;
                            c2216b.g = baseline;
                            ConstraintLayout.access$000(constraintLayout);
                            return;
                        }
                        makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f5686f, i17, -2);
                        if (eVar.f24489r == 1) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        int i26 = c2216b.f24955j;
                        if (i26 == 1 || i26 == 2) {
                            if (view.getMeasuredHeight() == eVar.k()) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            if (c2216b.f24955j == 2 || !z15 || ((z15 && z16) || eVar.A())) {
                                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(eVar.q(), 1073741824);
                            }
                        }
                    } else {
                        makeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f5686f, i17, -2);
                    }
                } else {
                    makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
                }
                i6 = makeMeasureSpec;
                ordinal = dVar4.ordinal();
                if (ordinal == 0) {
                }
                fVar = (w.f) eVar.f24452U;
                if (fVar != null) {
                }
                dVar = w.d.f24429m;
                if (dVar3 != dVar) {
                }
                if (dVar4 != dVar) {
                }
                dVar2 = w.d.f24430n;
                w.d dVar52 = w.d.f24427k;
                if (dVar4 == dVar2) {
                }
                z7 = true;
                if (dVar3 == dVar2) {
                }
                z8 = true;
                if (!z5) {
                }
                z9 = false;
                if (!z6) {
                }
                z10 = false;
                if (view != null) {
                }
            }
        }
    }
}
