package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import v.C2162e;
import w.C2173a;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public w.f f5567a = new w.f();

    /* renamed from: b, reason: collision with root package name */
    public w.f f5568b = new w.f();

    /* renamed from: c, reason: collision with root package name */
    public androidx.constraintlayout.widget.p f5569c = null;

    /* renamed from: d, reason: collision with root package name */
    public androidx.constraintlayout.widget.p f5570d = null;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f5571f;
    public final /* synthetic */ MotionLayout g;

    public u(MotionLayout motionLayout) {
        this.g = motionLayout;
    }

    /* JADX WARN: Type inference failed for: r5v8, types: [w.g, w.i] */
    public static void c(w.f fVar, w.f fVar2) {
        w.e eVar;
        ArrayList arrayList = fVar.f24515t0;
        HashMap hashMap = new HashMap();
        hashMap.put(fVar, fVar2);
        fVar2.f24515t0.clear();
        fVar2.f(fVar, hashMap);
        int size = arrayList.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            w.e eVar2 = (w.e) obj;
            if (eVar2 instanceof C2173a) {
                eVar = new C2173a();
            } else if (eVar2 instanceof w.h) {
                eVar = new w.h();
            } else if (eVar2 instanceof w.g) {
                ?? iVar = new w.i();
                iVar.f24522v0 = new ArrayList();
                eVar = iVar;
            } else if (eVar2 instanceof w.k) {
                eVar = new w.i();
            } else if (eVar2 instanceof w.i) {
                eVar = new w.i();
            } else {
                eVar = new w.e();
            }
            fVar2.f24515t0.add(eVar);
            w.e eVar3 = eVar.f24452U;
            if (eVar3 != null) {
                ((w.f) eVar3).f24515t0.remove(eVar);
                eVar.C();
            }
            eVar.f24452U = fVar2;
            hashMap.put(eVar2, eVar);
        }
        int size2 = arrayList.size();
        while (i6 < size2) {
            Object obj2 = arrayList.get(i6);
            i6++;
            w.e eVar4 = (w.e) obj2;
            ((w.e) hashMap.get(eVar4)).f(eVar4, hashMap);
        }
    }

    public static w.e d(w.f fVar, View view) {
        if (fVar.f24468g0 == view) {
            return fVar;
        }
        ArrayList arrayList = fVar.f24515t0;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            w.e eVar = (w.e) arrayList.get(i6);
            if (eVar.f24468g0 == view) {
                return eVar;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0237 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        int[] iArr;
        boolean z5;
        int i6;
        int i7;
        int i8;
        Interpolator loadInterpolator;
        MotionLayout motionLayout = this.g;
        int childCount = motionLayout.getChildCount();
        motionLayout.mFrameArrayList.clear();
        SparseArray sparseArray = new SparseArray();
        int[] iArr2 = new int[childCount];
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = motionLayout.getChildAt(i9);
            p pVar = new p(childAt);
            int id = childAt.getId();
            iArr2[i9] = id;
            sparseArray.put(id, pVar);
            motionLayout.mFrameArrayList.put(childAt, pVar);
        }
        int i10 = 0;
        while (i10 < childCount) {
            View childAt2 = motionLayout.getChildAt(i10);
            p pVar2 = motionLayout.mFrameArrayList.get(childAt2);
            if (pVar2 == null) {
                iArr = iArr2;
                i8 = i10;
            } else {
                androidx.constraintlayout.widget.p pVar3 = this.f5569c;
                n nVar = pVar2.f5530h;
                A a6 = pVar2.f5529f;
                if (pVar3 != null) {
                    w.e d6 = d(this.f5567a, childAt2);
                    if (d6 != null) {
                        Rect access$2000 = MotionLayout.access$2000(motionLayout, d6);
                        androidx.constraintlayout.widget.p pVar4 = this.f5569c;
                        int width = motionLayout.getWidth();
                        int height = motionLayout.getHeight();
                        int i11 = pVar4.f5818d;
                        if (i11 != 0) {
                            p.g(access$2000, pVar2.f5525a, i11, width, height);
                        }
                        a6.f5307m = 0.0f;
                        a6.f5308n = 0.0f;
                        pVar2.f(a6);
                        iArr = iArr2;
                        a6.d(access$2000.left, access$2000.top, access$2000.width(), access$2000.height());
                        androidx.constraintlayout.widget.k j6 = pVar4.j(pVar2.f5527c);
                        a6.a(j6);
                        androidx.constraintlayout.widget.m mVar = j6.f5714d;
                        pVar2.f5534l = mVar.g;
                        nVar.d(access$2000, pVar4, i11, pVar2.f5527c);
                        pVar2.f5519C = j6.f5715f.f5806i;
                        pVar2.f5521E = mVar.f5791j;
                        pVar2.f5522F = mVar.f5790i;
                        Context context = pVar2.f5526b.getContext();
                        int i12 = mVar.f5793l;
                        String str = mVar.f5792k;
                        int i13 = mVar.f5794m;
                        if (i12 != -2) {
                            if (i12 != -1) {
                                if (i12 != 0) {
                                    if (i12 != 1) {
                                        if (i12 != 2) {
                                            if (i12 != 4) {
                                                if (i12 != 5) {
                                                    loadInterpolator = null;
                                                } else {
                                                    loadInterpolator = new OvershootInterpolator();
                                                }
                                            } else {
                                                loadInterpolator = new BounceInterpolator();
                                            }
                                        } else {
                                            loadInterpolator = new DecelerateInterpolator();
                                        }
                                    } else {
                                        loadInterpolator = new AccelerateInterpolator();
                                    }
                                } else {
                                    loadInterpolator = new AccelerateDecelerateInterpolator();
                                }
                            } else {
                                loadInterpolator = new o(C2162e.c(str), 0);
                            }
                        } else {
                            loadInterpolator = AnimationUtils.loadInterpolator(context, i13);
                        }
                        pVar2.f5523G = loadInterpolator;
                    } else {
                        iArr = iArr2;
                        if (motionLayout.mDebugPath != 0) {
                            com.bumptech.glide.d.t();
                            com.bumptech.glide.d.v(childAt2);
                            childAt2.getClass();
                        }
                    }
                } else {
                    iArr = iArr2;
                    z5 = motionLayout.mInRotation;
                    if (z5) {
                        y.l lVar = motionLayout.mPreRotate.get(childAt2);
                        int i14 = motionLayout.mRotatMode;
                        i6 = motionLayout.mPreRotateWidth;
                        i7 = motionLayout.mPreRotateHeight;
                        a6.f5307m = 0.0f;
                        a6.f5308n = 0.0f;
                        Rect rect = new Rect();
                        if (i14 != 1) {
                            if (i14 != 2) {
                                i8 = i10;
                            } else {
                                int i15 = lVar.f25094b;
                                int i16 = lVar.f25096d;
                                i8 = i10;
                                int i17 = lVar.f25095c;
                                int i18 = lVar.e;
                                int i19 = i7 - (((i16 - i15) + (i17 + i18)) / 2);
                                rect.left = i19;
                                int i20 = ((i15 + i16) - (i18 - i17)) / 2;
                                rect.top = i20;
                                rect.right = (i16 - i15) + i19;
                                rect.bottom = (i18 - i17) + i20;
                            }
                        } else {
                            i8 = i10;
                            int i21 = lVar.f25094b;
                            int i22 = lVar.f25096d;
                            int i23 = i21 + i22;
                            int i24 = lVar.f25095c;
                            int i25 = lVar.e;
                            int i26 = ((i24 + i25) - (i22 - i21)) / 2;
                            rect.left = i26;
                            int i27 = i6 - (((i25 - i24) + i23) / 2);
                            rect.top = i27;
                            rect.right = (i22 - i21) + i26;
                            rect.bottom = (i25 - i24) + i27;
                        }
                        a6.d(rect.left, rect.top, rect.width(), rect.height());
                        float f6 = lVar.f25093a;
                        nVar.getClass();
                        rect.width();
                        rect.height();
                        nVar.b(childAt2);
                        nVar.f5509u = Float.NaN;
                        nVar.f5510v = Float.NaN;
                        if (i14 != 1) {
                            if (i14 == 2) {
                                nVar.f5505q = f6 + 90.0f;
                            }
                        } else {
                            nVar.f5505q = f6 - 90.0f;
                        }
                        if (this.f5570d != null) {
                            w.e d7 = d(this.f5568b, childAt2);
                            if (d7 != null) {
                                Rect access$20002 = MotionLayout.access$2000(motionLayout, d7);
                                androidx.constraintlayout.widget.p pVar5 = this.f5570d;
                                int width2 = motionLayout.getWidth();
                                int height2 = motionLayout.getHeight();
                                int i28 = pVar5.f5818d;
                                if (i28 != 0) {
                                    p.g(access$20002, pVar2.f5525a, i28, width2, height2);
                                    access$20002 = pVar2.f5525a;
                                }
                                A a7 = pVar2.g;
                                a7.f5307m = 1.0f;
                                a7.f5308n = 1.0f;
                                pVar2.f(a7);
                                a7.d(access$20002.left, access$20002.top, access$20002.width(), access$20002.height());
                                a7.a(pVar5.j(pVar2.f5527c));
                                pVar2.f5531i.d(access$20002, pVar5, i28, pVar2.f5527c);
                            } else if (motionLayout.mDebugPath != 0) {
                                com.bumptech.glide.d.t();
                                com.bumptech.glide.d.v(childAt2);
                                childAt2.getClass();
                            }
                        }
                    }
                }
                i8 = i10;
                if (this.f5570d != null) {
                }
            }
            i10 = i8 + 1;
            iArr2 = iArr;
        }
        int[] iArr3 = iArr2;
        for (int i29 = 0; i29 < childCount; i29++) {
            p pVar6 = (p) sparseArray.get(iArr3[i29]);
            int i30 = pVar6.f5529f.f5315u;
            if (i30 != -1) {
                p pVar7 = (p) sparseArray.get(i30);
                pVar6.f5529f.f(pVar7, pVar7.f5529f);
                pVar6.g.f(pVar7, pVar7.g);
            }
        }
    }

    public final void b(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        MotionLayout motionLayout = this.g;
        int optimizationLevel = motionLayout.getOptimizationLevel();
        if (motionLayout.mCurrentState == motionLayout.getStartState()) {
            w.f fVar = this.f5568b;
            androidx.constraintlayout.widget.p pVar = this.f5570d;
            if (pVar != null && pVar.f5818d != 0) {
                i11 = i7;
            } else {
                i11 = i6;
            }
            if (pVar != null && pVar.f5818d != 0) {
                i12 = i6;
            } else {
                i12 = i7;
            }
            motionLayout.resolveSystem(fVar, optimizationLevel, i11, i12);
            androidx.constraintlayout.widget.p pVar2 = this.f5569c;
            if (pVar2 != null) {
                w.f fVar2 = this.f5567a;
                int i14 = pVar2.f5818d;
                if (i14 == 0) {
                    i13 = i6;
                } else {
                    i13 = i7;
                }
                if (i14 == 0) {
                    i6 = i7;
                }
                motionLayout.resolveSystem(fVar2, optimizationLevel, i13, i6);
                return;
            }
            return;
        }
        androidx.constraintlayout.widget.p pVar3 = this.f5569c;
        if (pVar3 != null) {
            w.f fVar3 = this.f5567a;
            int i15 = pVar3.f5818d;
            if (i15 == 0) {
                i9 = i6;
            } else {
                i9 = i7;
            }
            if (i15 == 0) {
                i10 = i7;
            } else {
                i10 = i6;
            }
            motionLayout.resolveSystem(fVar3, optimizationLevel, i9, i10);
        }
        w.f fVar4 = this.f5568b;
        androidx.constraintlayout.widget.p pVar4 = this.f5570d;
        if (pVar4 != null && pVar4.f5818d != 0) {
            i8 = i7;
        } else {
            i8 = i6;
        }
        if (pVar4 == null || pVar4.f5818d == 0) {
            i6 = i7;
        }
        motionLayout.resolveSystem(fVar4, optimizationLevel, i8, i6);
    }

    public final void e(androidx.constraintlayout.widget.p pVar, androidx.constraintlayout.widget.p pVar2) {
        w.f fVar;
        w.f fVar2;
        w.f fVar3;
        w.f fVar4;
        boolean isRtl;
        boolean isRtl2;
        this.f5569c = pVar;
        this.f5570d = pVar2;
        this.f5567a = new w.f();
        this.f5568b = new w.f();
        w.f fVar5 = this.f5567a;
        MotionLayout motionLayout = this.g;
        fVar = ((ConstraintLayout) motionLayout).mLayoutWidget;
        androidx.constraintlayout.widget.e eVar = fVar.f24519x0;
        fVar5.f24519x0 = eVar;
        fVar5.f24517v0.f24962f = eVar;
        w.f fVar6 = this.f5568b;
        fVar2 = ((ConstraintLayout) motionLayout).mLayoutWidget;
        androidx.constraintlayout.widget.e eVar2 = fVar2.f24519x0;
        fVar6.f24519x0 = eVar2;
        fVar6.f24517v0.f24962f = eVar2;
        this.f5567a.f24515t0.clear();
        this.f5568b.f24515t0.clear();
        fVar3 = ((ConstraintLayout) motionLayout).mLayoutWidget;
        c(fVar3, this.f5567a);
        fVar4 = ((ConstraintLayout) motionLayout).mLayoutWidget;
        c(fVar4, this.f5568b);
        if (motionLayout.mTransitionLastPosition > 0.5d) {
            if (pVar != null) {
                g(this.f5567a, pVar);
            }
            g(this.f5568b, pVar2);
        } else {
            g(this.f5568b, pVar2);
            if (pVar != null) {
                g(this.f5567a, pVar);
            }
        }
        w.f fVar7 = this.f5567a;
        isRtl = motionLayout.isRtl();
        fVar7.f24520y0 = isRtl;
        w.f fVar8 = this.f5567a;
        fVar8.f24516u0.e(fVar8);
        w.f fVar9 = this.f5568b;
        isRtl2 = motionLayout.isRtl();
        fVar9.f24520y0 = isRtl2;
        w.f fVar10 = this.f5568b;
        fVar10.f24516u0.e(fVar10);
        ViewGroup.LayoutParams layoutParams = motionLayout.getLayoutParams();
        if (layoutParams != null) {
            int i6 = layoutParams.width;
            w.d dVar = w.d.f24428l;
            if (i6 == -2) {
                this.f5567a.K(dVar);
                this.f5568b.K(dVar);
            }
            if (layoutParams.height == -2) {
                this.f5567a.L(dVar);
                this.f5568b.L(dVar);
            }
        }
    }

    public final void f() {
        int i6;
        int i7;
        boolean z5;
        w.f fVar;
        boolean z6;
        MotionLayout motionLayout = this.g;
        i6 = motionLayout.mLastWidthMeasureSpec;
        i7 = motionLayout.mLastHeightMeasureSpec;
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        motionLayout.mWidthMeasureMode = mode;
        motionLayout.mHeightMeasureMode = mode2;
        b(i6, i7);
        boolean z7 = true;
        if (!(motionLayout.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
            b(i6, i7);
            motionLayout.mStartWrapWidth = this.f5567a.q();
            motionLayout.mStartWrapHeight = this.f5567a.k();
            motionLayout.mEndWrapWidth = this.f5568b.q();
            int k5 = this.f5568b.k();
            motionLayout.mEndWrapHeight = k5;
            if (motionLayout.mStartWrapWidth == motionLayout.mEndWrapWidth && motionLayout.mStartWrapHeight == k5) {
                z5 = false;
            } else {
                z5 = true;
            }
            motionLayout.mMeasureDuringTransition = z5;
        }
        int i8 = motionLayout.mStartWrapWidth;
        int i9 = motionLayout.mStartWrapHeight;
        int i10 = motionLayout.mWidthMeasureMode;
        if (i10 == Integer.MIN_VALUE || i10 == 0) {
            i8 = (int) ((motionLayout.mPostInterpolationPosition * (motionLayout.mEndWrapWidth - i8)) + i8);
        }
        int i11 = motionLayout.mHeightMeasureMode;
        if (i11 == Integer.MIN_VALUE || i11 == 0) {
            i9 = (int) ((motionLayout.mPostInterpolationPosition * (motionLayout.mEndWrapHeight - i9)) + i9);
        }
        w.f fVar2 = this.f5567a;
        if (!fVar2.f24507H0 && !this.f5568b.f24507H0) {
            fVar = fVar2;
            z6 = false;
        } else {
            fVar = fVar2;
            z6 = true;
        }
        if (!fVar.f24508I0 && !this.f5568b.f24508I0) {
            z7 = false;
        }
        motionLayout.resolveMeasuredDimension(i6, i7, i8, i9, z6, z7);
        MotionLayout.access$1400(motionLayout);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(w.f fVar, androidx.constraintlayout.widget.p pVar) {
        MotionLayout motionLayout;
        w.e eVar;
        androidx.constraintlayout.widget.k kVar;
        Object obj;
        androidx.constraintlayout.widget.k kVar2;
        SparseArray sparseArray = new SparseArray();
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d(-2, -2);
        sparseArray.clear();
        sparseArray.put(0, fVar);
        MotionLayout motionLayout2 = this.g;
        sparseArray.put(motionLayout2.getId(), fVar);
        if (pVar != null && pVar.f5818d != 0) {
            motionLayout2.resolveSystem(this.f5568b, motionLayout2.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(motionLayout2.getHeight(), 1073741824), View.MeasureSpec.makeMeasureSpec(motionLayout2.getWidth(), 1073741824));
        }
        ArrayList arrayList = fVar.f24515t0;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj2 = arrayList.get(i6);
            i6++;
            w.e eVar2 = (w.e) obj2;
            eVar2.f24472i0 = true;
            sparseArray.put(eVar2.f24468g0.getId(), eVar2);
        }
        ArrayList arrayList2 = fVar.f24515t0;
        int size2 = arrayList2.size();
        int i7 = 0;
        while (i7 < size2) {
            int i8 = i7 + 1;
            w.e eVar3 = (w.e) arrayList2.get(i7);
            View view = eVar3.f24468g0;
            int id = view.getId();
            HashMap hashMap = pVar.g;
            if (hashMap.containsKey(Integer.valueOf(id)) && (kVar2 = (androidx.constraintlayout.widget.k) hashMap.get(Integer.valueOf(id))) != null) {
                kVar2.b(dVar);
            }
            eVar3.M(pVar.j(view.getId()).e.f5748c);
            eVar3.J(pVar.j(view.getId()).e.f5750d);
            if (view instanceof androidx.constraintlayout.widget.b) {
                androidx.constraintlayout.widget.b bVar = (androidx.constraintlayout.widget.b) view;
                int id2 = bVar.getId();
                HashMap hashMap2 = pVar.g;
                if (hashMap2.containsKey(Integer.valueOf(id2)) && (kVar = (androidx.constraintlayout.widget.k) hashMap2.get(Integer.valueOf(id2))) != null && (eVar3 instanceof w.i)) {
                    w.i iVar = (w.i) eVar3;
                    Barrier barrier = (Barrier) bVar;
                    androidx.constraintlayout.widget.l lVar = kVar.e;
                    int[] iArr = lVar.f5760j0;
                    if (iArr != null) {
                        barrier.setReferencedIds(iArr);
                    } else {
                        String str = lVar.f5762k0;
                        if (str != null) {
                            if (str.length() > 0) {
                                String[] split = lVar.f5762k0.split(",");
                                int[] iArr2 = new int[split.length];
                                motionLayout = motionLayout2;
                                eVar = eVar3;
                                int i9 = 0;
                                for (String str2 : split) {
                                    int e = barrier.e(str2.trim());
                                    if (e != 0) {
                                        iArr2[i9] = e;
                                        i9++;
                                    }
                                }
                                if (i9 != split.length) {
                                    iArr2 = Arrays.copyOf(iArr2, i9);
                                }
                                lVar.f5760j0 = iArr2;
                                obj = null;
                                iVar.f24530u0 = 0;
                                Arrays.fill(iVar.f24529t0, obj);
                                if (lVar.f5760j0 != null) {
                                    int i10 = 0;
                                    while (true) {
                                        int[] iArr3 = lVar.f5760j0;
                                        if (i10 >= iArr3.length) {
                                            break;
                                        }
                                        w.e eVar4 = (w.e) sparseArray.get(iArr3[i10]);
                                        if (eVar4 != null) {
                                            iVar.P(eVar4);
                                        }
                                        i10++;
                                    }
                                }
                                if (iVar instanceof C2173a) {
                                    C2173a c2173a = (C2173a) iVar;
                                    barrier.h(c2173a, lVar.f5754g0, ((w.f) iVar.f24452U).f24520y0);
                                    c2173a.f24402w0 = lVar.f5770o0;
                                    c2173a.f24403x0 = lVar.f5756h0;
                                }
                            } else {
                                motionLayout = motionLayout2;
                                eVar = eVar3;
                                obj = null;
                                lVar.f5760j0 = null;
                                iVar.f24530u0 = 0;
                                Arrays.fill(iVar.f24529t0, obj);
                                if (lVar.f5760j0 != null) {
                                }
                                if (iVar instanceof C2173a) {
                                }
                            }
                        }
                    }
                    motionLayout = motionLayout2;
                    eVar = eVar3;
                    obj = null;
                    iVar.f24530u0 = 0;
                    Arrays.fill(iVar.f24529t0, obj);
                    if (lVar.f5760j0 != null) {
                    }
                    if (iVar instanceof C2173a) {
                    }
                } else {
                    motionLayout = motionLayout2;
                    eVar = eVar3;
                }
                if (view instanceof Barrier) {
                    ((Barrier) view).f();
                }
            } else {
                motionLayout = motionLayout2;
                eVar = eVar3;
            }
            dVar.resolveLayoutDirection(motionLayout.getLayoutDirection());
            motionLayout2 = motionLayout;
            w.e eVar5 = eVar;
            motionLayout2.applyConstraintsFromLayoutParams(false, view, eVar5, dVar, sparseArray);
            if (pVar.j(view.getId()).f5713c.f5797c == 1) {
                eVar5.f24470h0 = view.getVisibility();
            } else {
                eVar5.f24470h0 = pVar.j(view.getId()).f5713c.f5796b;
            }
            i7 = i8;
        }
        ArrayList arrayList3 = fVar.f24515t0;
        int size3 = arrayList3.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj3 = arrayList3.get(i11);
            i11++;
            w.e eVar6 = (w.e) obj3;
            if (eVar6 instanceof w.l) {
                androidx.constraintlayout.widget.b bVar2 = (androidx.constraintlayout.widget.b) eVar6.f24468g0;
                w.i iVar2 = (w.i) eVar6;
                bVar2.getClass();
                iVar2.f24530u0 = 0;
                Arrays.fill(iVar2.f24529t0, (Object) null);
                for (int i12 = 0; i12 < bVar2.f5610l; i12++) {
                    iVar2.P((w.e) sparseArray.get(bVar2.f5609k[i12]));
                }
                w.l lVar2 = (w.l) iVar2;
                for (int i13 = 0; i13 < lVar2.f24530u0; i13++) {
                    w.e eVar7 = lVar2.f24529t0[i13];
                    if (eVar7 != null) {
                        eVar7.f24437F = true;
                    }
                }
            }
        }
    }
}
