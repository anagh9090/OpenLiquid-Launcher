package com.luutinhit.launcher6;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Parcelable;
import android.os.PowerManager;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.util.CustomIconView;
import g3.AbstractViewOnClickListenerC1768a;
import g3.C1769b;
import g3.C1773f;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Stack;

/* loaded from: classes.dex */
public class CellLayout extends ViewGroup implements J2 {

    /* renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ int f16624e0 = 0;

    /* renamed from: A, reason: collision with root package name */
    public final ArrayList f16625A;

    /* renamed from: B, reason: collision with root package name */
    public final int[] f16626B;

    /* renamed from: C, reason: collision with root package name */
    public float f16627C;

    /* renamed from: D, reason: collision with root package name */
    public final TransitionDrawable f16628D;

    /* renamed from: E, reason: collision with root package name */
    public final int f16629E;

    /* renamed from: F, reason: collision with root package name */
    public final int f16630F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f16631G;

    /* renamed from: H, reason: collision with root package name */
    public final HashMap f16632H;

    /* renamed from: I, reason: collision with root package name */
    public final HashMap f16633I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f16634J;

    /* renamed from: K, reason: collision with root package name */
    public final int[] f16635K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f16636L;

    /* renamed from: M, reason: collision with root package name */
    public final V2 f16637M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f16638N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f16639O;

    /* renamed from: P, reason: collision with root package name */
    public final float f16640P;

    /* renamed from: Q, reason: collision with root package name */
    public final float f16641Q;

    /* renamed from: R, reason: collision with root package name */
    public final ArrayList f16642R;

    /* renamed from: S, reason: collision with root package name */
    public final Rect f16643S;

    /* renamed from: T, reason: collision with root package name */
    public final int[] f16644T;

    /* renamed from: U, reason: collision with root package name */
    public final int[] f16645U;

    /* renamed from: V, reason: collision with root package name */
    public final Rect f16646V;

    /* renamed from: W, reason: collision with root package name */
    public AbstractViewOnClickListenerC1768a f16647W;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f16648a0;

    /* renamed from: b0, reason: collision with root package name */
    public final C1555b0 f16649b0;

    /* renamed from: c0, reason: collision with root package name */
    public final Stack f16650c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f16651d0;

    /* renamed from: k, reason: collision with root package name */
    public final Launcher f16652k;

    /* renamed from: l, reason: collision with root package name */
    public int f16653l;

    /* renamed from: m, reason: collision with root package name */
    public int f16654m;

    /* renamed from: n, reason: collision with root package name */
    public int f16655n;

    /* renamed from: o, reason: collision with root package name */
    public int f16656o;

    /* renamed from: p, reason: collision with root package name */
    public int f16657p;

    /* renamed from: q, reason: collision with root package name */
    public int f16658q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f16659r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f16660s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f16661t;

    /* renamed from: u, reason: collision with root package name */
    public final int[] f16662u;

    /* renamed from: v, reason: collision with root package name */
    public final int[] f16663v;

    /* renamed from: w, reason: collision with root package name */
    public boolean[][] f16664w;

    /* renamed from: x, reason: collision with root package name */
    public boolean[][] f16665x;

    /* renamed from: y, reason: collision with root package name */
    public View.OnTouchListener f16666y;

    /* renamed from: z, reason: collision with root package name */
    public final Z2 f16667z;

    static {
        new Paint();
    }

    public CellLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f16659r = false;
        this.f16660s = true;
        this.f16661t = true;
        this.f16662u = new int[2];
        this.f16663v = new int[2];
        this.f16625A = new ArrayList();
        this.f16626B = new int[]{-1, -1};
        this.f16629E = -1;
        this.f16630F = -1;
        this.f16631G = false;
        this.f16632H = new HashMap();
        this.f16633I = new HashMap();
        this.f16634J = false;
        this.f16635K = new int[2];
        this.f16636L = false;
        this.f16638N = false;
        this.f16639O = true;
        this.f16640P = 1.0f;
        this.f16642R = new ArrayList();
        this.f16643S = new Rect();
        this.f16644T = new int[2];
        this.f16645U = r3;
        this.f16646V = new Rect();
        this.f16648a0 = false;
        this.f16650c0 = new Stack();
        this.f16651d0 = -1;
        setWillNotDraw(false);
        setClipToPadding(false);
        setClipChildren(false);
        Launcher launcher = (Launcher) context;
        this.f16652k = launcher;
        C1555b0 deviceProfile = launcher.getDeviceProfile();
        this.f16649b0 = deviceProfile;
        this.f16654m = -1;
        this.f16653l = -1;
        this.f16656o = -1;
        this.f16655n = -1;
        C1576g1 c1576g1 = deviceProfile.f17796a;
        int i6 = c1576g1.f18280d;
        this.f16657p = i6;
        int i7 = c1576g1.f18279c;
        this.f16658q = i7;
        int[] iArr = {i6, i7};
        Class cls = Boolean.TYPE;
        this.f16664w = (boolean[][]) Array.newInstance((Class<?>) cls, iArr);
        this.f16665x = (boolean[][]) Array.newInstance((Class<?>) cls, this.f16657p, this.f16658q);
        int[] iArr2 = {-100, -100};
        setAlwaysDrawnWithCacheEnabled(false);
        this.f16640P = deviceProfile.f17790U / deviceProfile.f17776G;
        TransitionDrawable transitionDrawable = (TransitionDrawable) context.getDrawable(R.drawable.bg_screenpanel);
        this.f16628D = transitionDrawable;
        if (transitionDrawable != null) {
            transitionDrawable.setCallback(this);
            transitionDrawable.setAlpha((int) (this.f16627C * 255.0f));
        }
        this.f16641Q = deviceProfile.f17776G * 0.12f;
        V2 v22 = new V2(context);
        this.f16637M = v22;
        v22.o(this.f16653l, this.f16654m, this.f16657p, this.f16658q);
        this.f16667z = new Z2(this);
        this.f16639O = w3.P.f24692b.f24677b;
        addView(v22);
    }

    public static void j(float f6, float f7, int[] iArr) {
        double atan = Math.atan(f7 / f6);
        iArr[0] = 0;
        iArr[1] = 0;
        if (Math.abs(Math.cos(atan)) > 0.5d) {
            iArr[0] = (int) Math.signum(f6);
        }
        if (Math.abs(Math.sin(atan)) > 0.5d) {
            iArr[1] = (int) Math.signum(f7);
        }
    }

    private void setUseTempCoords(boolean z5) {
        V2 v22 = this.f16637M;
        int childCount = v22.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            ((L) v22.getChildAt(i6).getLayoutParams()).e = z5;
        }
    }

    public final void A(boolean z5) {
        BubbleTextView bubbleTextView;
        CustomIconView customIconView;
        boolean z6;
        if (this.f16651d0 != z5) {
            this.f16651d0 = z5 ? 1 : 0;
            int childCount = this.f16637M.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = this.f16637M.getChildAt(i6);
                if (childAt instanceof FolderIcon) {
                    FolderIcon folderIcon = (FolderIcon) childAt;
                    folderIcon.f16900e1 = z5;
                    if (Launcher.isUseLiquidGlass) {
                        folderIcon.invalidate();
                    }
                } else if ((childAt instanceof BubbleTextView) && (customIconView = (bubbleTextView = (BubbleTextView) childAt).f16588g1) != null && customIconView.f19219o) {
                    CustomIconView iconView = bubbleTextView.getIconView();
                    if (z5 && iconView.f19219o && iconView.f19220p && iconView.isShown()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (iconView.f19216A != z6) {
                        iconView.f19216A = z6;
                        com.google.android.gms.ads.internal.util.G g = iconView.f19217B;
                        iconView.removeCallbacks(g);
                        if (iconView.f19216A) {
                            iconView.postDelayed(g, 1000L);
                        }
                    }
                }
            }
        }
    }

    public final int[] B(int i6, int i7, int i8, int i9, int i10, int i11, View view, int[] iArr, int[] iArr2, int i12) {
        int[] iArr3;
        int i13;
        int i14;
        char c6;
        boolean z5;
        Objects.toString(view);
        CellLayout cellLayout = this;
        int[] r5 = cellLayout.r(i6, i7, i10, i11, i10, i11, false, iArr, null);
        if (iArr2 == null) {
            iArr3 = new int[2];
        } else {
            iArr3 = iArr2;
        }
        int[] iArr4 = cellLayout.f16645U;
        int[] iArr5 = cellLayout.f16644T;
        if ((i12 == 2 || i12 == 3 || i12 == 4) && (i13 = iArr4[0]) != -100) {
            iArr5[0] = i13;
            iArr5[1] = iArr4[1];
            if (i12 == 2 || i12 == 3) {
                iArr4[0] = -100;
                iArr4[1] = -100;
            }
            i14 = i10;
            c6 = 1;
        } else {
            Objects.toString(view);
            int[] iArr6 = new int[2];
            c6 = 1;
            cellLayout.r(i6, i7, i10, i11, i10, i11, false, iArr6, null);
            Rect rect = new Rect();
            cellLayout = this;
            cellLayout.F(iArr6[0], iArr6[1], i10, i11, rect);
            rect.offset(i6 - rect.centerX(), i7 - rect.centerY());
            Rect rect2 = new Rect();
            cellLayout.u(iArr6[0], iArr6[1], i10, i11, view, rect2, cellLayout.f16642R);
            i14 = i10;
            int width = rect2.width();
            int height = rect2.height();
            cellLayout.F(rect2.left, rect2.top, rect2.width(), rect2.height(), rect2);
            int centerX = (rect2.centerX() - i6) / i14;
            int centerY = (rect2.centerY() - i7) / i11;
            int i15 = cellLayout.f16657p;
            if (width == i15 || i14 == i15) {
                centerX = 0;
            }
            int i16 = cellLayout.f16658q;
            if (height == i16 || i11 == i16) {
                centerY = 0;
            }
            if (centerX == 0 && centerY == 0) {
                iArr5[0] = 1;
                iArr5[1] = 0;
            } else {
                j(centerX, centerY, iArr5);
            }
            iArr4[0] = iArr5[0];
            iArr4[1] = iArr5[1];
        }
        K s4 = cellLayout.s(i6, i7, i8, i9, i14, i11, cellLayout.f16644T, view, true, new K(cellLayout));
        K k5 = new K(cellLayout);
        Objects.toString(view);
        Objects.toString(k5);
        int[] iArr7 = new int[2];
        int[] iArr8 = new int[2];
        cellLayout.r(i6, i7, i8, i9, i10, i11, true, iArr7, iArr8);
        if (iArr7[0] >= 0 && iArr7[c6] >= 0) {
            cellLayout.k(k5);
            k5.f17081f = iArr7[0];
            k5.g = iArr7[c6];
            k5.f17082h = iArr8[0];
            k5.f17083i = iArr8[c6];
            k5.e = true;
        } else {
            k5.e = false;
        }
        if (!s4.e || s4.f17082h * s4.f17083i < k5.f17082h * k5.f17083i) {
            if (k5.e) {
                s4 = k5;
            } else {
                s4 = null;
            }
        }
        if (i12 == 0) {
            if (s4 != null) {
                cellLayout.f(s4, view, 0);
                r5[0] = s4.f17081f;
                r5[1] = s4.g;
                iArr3[0] = s4.f17082h;
                iArr3[1] = s4.f17083i;
                return r5;
            }
            iArr3[1] = -1;
            iArr3[0] = -1;
            r5[1] = -1;
            r5[0] = -1;
            return r5;
        }
        boolean z6 = true;
        boolean z7 = false;
        cellLayout.setUseTempCoords(true);
        if (s4 != null) {
            r5[0] = s4.f17081f;
            r5[1] = s4.g;
            iArr3[0] = s4.f17082h;
            iArr3[1] = s4.f17083i;
            if (i12 == 1 || i12 == 2 || i12 == 3) {
                cellLayout.l(s4, view);
                cellLayout.setItemPlacementDirty(true);
                if (i12 == 2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                cellLayout.d(s4, view, z5);
                if (i12 != 2 && i12 != 3) {
                    cellLayout.f(s4, view, 1);
                } else {
                    cellLayout.h();
                    cellLayout.i();
                    z7 = false;
                    cellLayout.setItemPlacementDirty(false);
                }
            }
            z7 = false;
        } else {
            iArr3[1] = -1;
            iArr3[0] = -1;
            r5[1] = -1;
            r5[0] = -1;
            z6 = false;
        }
        if (i12 == 2 || !z6) {
            cellLayout.setUseTempCoords(z7);
        }
        cellLayout.f16637M.requestLayout();
        return r5;
    }

    public final void C(int i6, int i7, int[] iArr) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int i8 = (i6 - paddingLeft) / this.f16653l;
        iArr[0] = i8;
        int i9 = (i7 - paddingTop) / this.f16654m;
        iArr[1] = i9;
        int i10 = this.f16657p;
        int i11 = this.f16658q;
        if (i8 < 0) {
            iArr[0] = 0;
        }
        if (iArr[0] >= i10) {
            iArr[0] = i10 - 1;
        }
        if (i9 < 0) {
            iArr[1] = 0;
        }
        if (iArr[1] >= i11) {
            iArr[1] = i11 - 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x019d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean D(ArrayList arrayList, Rect rect, int[] iArr, View view, K k5) {
        int i6;
        int i7;
        HashMap hashMap;
        HashMap hashMap2;
        boolean z5;
        HashMap hashMap3;
        ArrayList arrayList2;
        int i8;
        int i9;
        int[] iArr2;
        ArrayList arrayList3;
        int[] iArr3;
        CellLayout cellLayout = this;
        Objects.toString(arrayList);
        Objects.toString(rect);
        Objects.toString(view);
        Objects.toString(k5);
        O o5 = new O(cellLayout, arrayList, k5);
        Rect b2 = o5.b();
        int i10 = iArr[0];
        int i11 = 3;
        int i12 = 2;
        int i13 = 1;
        if (i10 < 0) {
            i6 = b2.right - rect.left;
            i7 = 0;
        } else if (i10 > 0) {
            i6 = rect.right - b2.left;
            i7 = 2;
        } else if (iArr[1] < 0) {
            i6 = b2.bottom - rect.top;
            i7 = 1;
        } else {
            i6 = rect.bottom - b2.top;
            i7 = 3;
        }
        if (i6 <= 0) {
            return false;
        }
        int i14 = 0;
        for (int size = arrayList.size(); i14 < size; size = size) {
            int i15 = i14 + 1;
            I i16 = (I) k5.f17077a.get((View) arrayList.get(i14));
            cellLayout.y(i16.f17049a, i16.f17050b, i16.f17051c, i16.f17052d, cellLayout.f16665x, false);
            i14 = i15;
        }
        HashMap hashMap4 = k5.f17077a;
        Iterator it = hashMap4.keySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            hashMap = k5.f17078b;
            if (!hasNext) {
                break;
            }
            View view2 = (View) it.next();
            I i17 = (I) hashMap4.get(view2);
            I i18 = (I) hashMap.get(view2);
            i17.getClass();
            Objects.toString(i18);
            i18.f17049a = i17.f17049a;
            i18.f17050b = i17.f17050b;
            i18.f17051c = i17.f17051c;
            i18.f17052d = i17.f17052d;
        }
        N n2 = o5.f17200m;
        n2.f17184k = i7;
        Collections.sort(o5.f17191b.f17079c, n2);
        boolean z6 = false;
        while (true) {
            hashMap2 = k5.f17077a;
            if (i6 <= 0 || z6) {
                break;
            }
            ArrayList arrayList4 = k5.f17079c;
            int size2 = arrayList4.size();
            int i19 = 0;
            while (true) {
                if (i19 >= size2) {
                    break;
                }
                int i20 = i19 + 1;
                View view3 = (View) arrayList4.get(i19);
                if (!o5.f17190a.contains(view3) && view3 != view) {
                    Objects.toString(view3);
                    I i21 = (I) o5.f17191b.f17077a.get(view3);
                    if (i7 != 0) {
                        if (i7 != i13) {
                            if (i7 != i12) {
                                boolean z7 = o5.f17198k;
                                iArr3 = o5.g;
                                if (z7) {
                                    o5.a(iArr3, i11);
                                }
                            } else {
                                boolean z8 = o5.f17196i;
                                iArr3 = o5.e;
                                if (z8) {
                                    o5.a(iArr3, i12);
                                }
                            }
                            iArr2 = iArr3;
                            i9 = 1;
                        } else {
                            boolean z9 = o5.f17197j;
                            int[] iArr4 = o5.f17194f;
                            if (z9) {
                                i9 = 1;
                                o5.a(iArr4, 1);
                            } else {
                                i9 = 1;
                            }
                            iArr2 = iArr4;
                        }
                    } else {
                        i9 = 1;
                        boolean z10 = o5.f17195h;
                        iArr2 = o5.f17193d;
                        if (z10) {
                            o5.a(iArr2, 0);
                            if (i7 == 0) {
                                if (i7 != i9) {
                                    if (i7 != i12) {
                                        if (i7 == 3) {
                                            for (int i22 = i21.f17049a; i22 < i21.f17049a + i21.f17051c; i22++) {
                                                if (iArr2[i22] == i21.f17050b) {
                                                    arrayList3 = arrayList4;
                                                }
                                            }
                                        }
                                    } else {
                                        for (int i23 = i21.f17050b; i23 < i21.f17050b + i21.f17052d; i23++) {
                                            if (iArr2[i23] == i21.f17049a) {
                                                arrayList3 = arrayList4;
                                            }
                                        }
                                    }
                                } else {
                                    int i24 = i21.f17049a;
                                    while (i24 < i21.f17049a + i21.f17051c) {
                                        arrayList3 = arrayList4;
                                        if (iArr2[i24] != i21.f17050b + i21.f17052d) {
                                            i24++;
                                            arrayList4 = arrayList3;
                                        }
                                    }
                                }
                                hashMap2 = hashMap3;
                                arrayList4 = arrayList2;
                                size2 = i8;
                                i19 = i20;
                                i11 = 3;
                                i12 = 2;
                                i13 = 1;
                            } else {
                                arrayList3 = arrayList4;
                                for (int i25 = i21.f17050b; i25 < i21.f17050b + i21.f17052d; i25++) {
                                    if (iArr2[i25] != i21.f17049a + i21.f17051c) {
                                    }
                                }
                                arrayList2 = arrayList3;
                                hashMap3 = hashMap2;
                                i8 = size2;
                                hashMap2 = hashMap3;
                                arrayList4 = arrayList2;
                                size2 = i8;
                                i19 = i20;
                                i11 = 3;
                                i12 = 2;
                                i13 = 1;
                            }
                            if (((L) view3.getLayoutParams()).f17106j) {
                                z6 = true;
                                break;
                            }
                            Objects.toString(view3);
                            o5.f17190a.add(view3);
                            o5.c();
                            I i26 = (I) hashMap2.get(view3);
                            arrayList2 = arrayList3;
                            i8 = size2;
                            hashMap3 = hashMap2;
                            cellLayout.y(i26.f17049a, i26.f17050b, i26.f17051c, i26.f17052d, cellLayout.f16665x, false);
                            hashMap2 = hashMap3;
                            arrayList4 = arrayList2;
                            size2 = i8;
                            i19 = i20;
                            i11 = 3;
                            i12 = 2;
                            i13 = 1;
                        }
                    }
                    if (i7 == 0) {
                    }
                    if (((L) view3.getLayoutParams()).f17106j) {
                    }
                }
                hashMap3 = hashMap2;
                arrayList2 = arrayList4;
                i8 = size2;
                hashMap2 = hashMap3;
                arrayList4 = arrayList2;
                size2 = i8;
                i19 = i20;
                i11 = 3;
                i12 = 2;
                i13 = 1;
            }
            i6--;
            ArrayList arrayList5 = o5.f17190a;
            int size3 = arrayList5.size();
            int i27 = 0;
            while (i27 < size3) {
                Object obj = arrayList5.get(i27);
                i27++;
                I i28 = (I) o5.f17191b.f17077a.get((View) obj);
                if (i7 == 0) {
                    i28.f17049a--;
                } else if (i7 == 1) {
                    i28.f17050b--;
                } else if (i7 != 2) {
                    i28.f17050b++;
                } else {
                    i28.f17049a++;
                }
            }
            o5.c();
            i11 = 3;
            i12 = 2;
            i13 = 1;
        }
        Rect b6 = o5.b();
        if (!z6 && b6.left >= 0 && b6.right <= cellLayout.f16657p && b6.top >= 0 && b6.bottom <= cellLayout.f16658q) {
            z5 = true;
        } else {
            for (View view4 : hashMap.keySet()) {
                I i29 = (I) hashMap.get(view4);
                I i30 = (I) hashMap2.get(view4);
                i29.getClass();
                Objects.toString(i30);
                i30.f17049a = i29.f17049a;
                i30.f17050b = i29.f17050b;
                i30.f17051c = i29.f17051c;
                i30.f17052d = i29.f17052d;
            }
            z5 = false;
        }
        ArrayList arrayList6 = o5.f17190a;
        int size4 = arrayList6.size();
        int i31 = 0;
        while (i31 < size4) {
            int i32 = i31 + 1;
            I i33 = (I) hashMap2.get((View) arrayList6.get(i31));
            cellLayout.y(i33.f17049a, i33.f17050b, i33.f17051c, i33.f17052d, cellLayout.f16665x, true);
            cellLayout = this;
            i31 = i32;
        }
        return z5;
    }

    public final void E(int i6, int i7, int i8, int i9, int[] iArr) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int i10 = this.f16653l;
        iArr[0] = ((i8 * i10) / 2) + (i6 * i10) + paddingLeft;
        int i11 = this.f16654m;
        iArr[1] = (((i9 * i11) / 2) + ((i7 * i11) + paddingTop)) - (i11 / 4);
    }

    public final void F(int i6, int i7, int i8, int i9, Rect rect) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int i10 = this.f16653l;
        int i11 = (i6 * i10) + paddingLeft;
        int i12 = this.f16654m;
        int i13 = (i7 * i12) + paddingTop;
        rect.set(i11, i13, (i8 * i10) + i11, (i9 * i12) + i13);
    }

    public final void G() {
        i();
        if (this.f16634J) {
            V2 v22 = this.f16637M;
            int childCount = v22.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = v22.getChildAt(i6);
                L l2 = (L) childAt.getLayoutParams();
                int i7 = l2.f17101c;
                int i8 = l2.f17099a;
                if (i7 != i8 || l2.f17102d != l2.f17100b) {
                    l2.f17101c = i8;
                    int i9 = l2.f17100b;
                    l2.f17102d = i9;
                    c(childAt, i8, i9, 150, 0, false, false);
                }
            }
            setItemPlacementDirty(false);
        }
    }

    public final void H(int i6, int i7) {
        this.f16657p = i6;
        this.f16658q = i7;
        int[] iArr = {i6, i7};
        Class cls = Boolean.TYPE;
        this.f16664w = (boolean[][]) Array.newInstance((Class<?>) cls, iArr);
        this.f16665x = (boolean[][]) Array.newInstance((Class<?>) cls, this.f16657p, this.f16658q);
        this.f16650c0.clear();
        this.f16637M.o(this.f16653l, this.f16654m, this.f16657p, this.f16658q);
        requestLayout();
    }

    public final void I(M0 m02) {
        Objects.toString(m02);
        this.f16625A.add(m02);
        Launcher launcher = this.f16652k;
        if (launcher != null && launcher.isShaking()) {
            View e = this.f16637M.e(m02.f17173a, m02.f17174b);
            if (e != null) {
                e.clearAnimation();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e0, code lost:
    
        if (r8 != false) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e7 A[Catch: all -> 0x00eb, TRY_LEAVE, TryCatch #0 {all -> 0x00eb, blocks: (B:6:0x0009, B:8:0x000e, B:10:0x0015, B:13:0x001c, B:14:0x0035, B:16:0x0047, B:18:0x004d, B:20:0x0051, B:22:0x0057, B:24:0x005b, B:25:0x005d, B:27:0x0061, B:28:0x0063, B:30:0x006a, B:32:0x0073, B:34:0x007e, B:37:0x008f, B:40:0x0096, B:41:0x0098, B:44:0x009f, B:46:0x00a7, B:47:0x00af, B:49:0x009d, B:51:0x00c5, B:53:0x00ce, B:55:0x00d2, B:57:0x00d9, B:63:0x00e7, B:66:0x00e2, B:68:0x0020, B:70:0x0024, B:72:0x002b, B:75:0x0032), top: B:5:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(View view, int i6, int i7, L l2, boolean z5) {
        boolean z6;
        int i8;
        boolean z7;
        float f6;
        int i9;
        boolean z8;
        Objects.toString(view);
        Objects.toString(l2);
        if (view != null) {
            try {
                if (view instanceof BubbleTextView) {
                    BubbleTextView bubbleTextView = (BubbleTextView) view;
                    if (!this.f16638N && this.f16639O) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    bubbleTextView.setTextVisibility(z8);
                } else if (view instanceof FolderIcon) {
                    FolderIcon folderIcon = (FolderIcon) view;
                    if (!this.f16638N && this.f16639O) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    folderIcon.setTextVisible(z6);
                }
                view.setScaleX(getChildrenScale());
                view.setScaleY(getChildrenScale());
                int i10 = l2.f17099a;
                if (i10 >= 0) {
                    int i11 = this.f16657p;
                    if (i10 <= i11 - 1 && (i8 = l2.f17100b) >= 0) {
                        int i12 = this.f16658q;
                        if (i8 <= i12 - 1) {
                            if (l2.f17103f < 0) {
                                l2.f17103f = i11;
                            }
                            if (l2.g < 0) {
                                l2.g = i12;
                            }
                            view.setId(i7);
                            if (view instanceof C1553a2) {
                                if (((C1553a2) view).getLauncherAppWidgetProviderInfo() != null && ((C1553a2) view).getLauncherAppWidgetProviderInfo().f17850l > 1 && ((C1553a2) view).getLauncherAppWidgetProviderInfo().f17851m > 1) {
                                    f6 = 0.66f;
                                } else {
                                    f6 = 1.0f;
                                }
                                int i13 = this.f16654m;
                                C1555b0 c1555b0 = this.f16649b0;
                                if (i13 <= 0) {
                                    i13 = c1555b0.f17781L;
                                }
                                int i14 = this.f16653l;
                                if (i14 <= 0) {
                                    i14 = c1555b0.f17780K;
                                }
                                int i15 = (int) (c1555b0.f17774E * f6);
                                if (i14 > 0) {
                                    i9 = Math.max(0, i14 / 4);
                                } else {
                                    i9 = i15;
                                }
                                int min = Math.min(i15, i9);
                                ((ViewGroup.MarginLayoutParams) l2).rightMargin = min;
                                ((ViewGroup.MarginLayoutParams) l2).leftMargin = min;
                                ((ViewGroup.MarginLayoutParams) l2).topMargin = Math.max(0, (i13 - c1555b0.f17776G) - c1555b0.f17778I);
                                ((ViewGroup.MarginLayoutParams) l2).bottomMargin = 0;
                            }
                            this.f16637M.addView(view, i6, l2);
                            if (!(view instanceof FolderIcon)) {
                                if (view instanceof BubbleTextView) {
                                    CustomIconView customIconView = ((BubbleTextView) view).f16588g1;
                                    if (customIconView != null && customIconView.f19219o) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                }
                                if (z5) {
                                    w(view);
                                }
                                return true;
                            }
                            this.f16651d0 = -1;
                            if (z5) {
                            }
                            return true;
                        }
                    }
                }
            } catch (Throwable unused) {
                post(new D3.j(1));
            }
        }
        return false;
    }

    public final boolean b(View view, int i6, int i7, int i8, int i9) {
        Objects.toString(view);
        V2 shortcutsAndWidgets = getShortcutsAndWidgets();
        boolean[][] zArr = this.f16664w;
        if (shortcutsAndWidgets.indexOfChild(view) == -1) {
            return false;
        }
        L l2 = (L) view.getLayoutParams();
        AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) view.getTag();
        HashMap hashMap = this.f16632H;
        if (hashMap.containsKey(l2)) {
            ((Animator) hashMap.get(l2)).cancel();
            hashMap.remove(l2);
        }
        int i10 = l2.f17107k;
        int i11 = l2.f17108l;
        zArr[l2.f17099a][l2.f17100b] = false;
        zArr[i6][i7] = true;
        l2.f17104h = true;
        l2.e = false;
        abstractC1584i1.f18361o = i6;
        l2.f17099a = i6;
        abstractC1584i1.f18362p = i7;
        l2.f17100b = i7;
        shortcutsAndWidgets.setupLp(l2);
        l2.f17104h = false;
        int i12 = l2.f17107k;
        int i13 = l2.f17108l;
        l2.f17107k = i10;
        l2.f17108l = i11;
        if (i10 == i12 && i11 == i13) {
            l2.f17104h = true;
            return true;
        }
        ValueAnimator b2 = S1.b(0.0f, 1.0f);
        b2.setDuration(i8);
        hashMap.put(l2, b2);
        b2.addUpdateListener(new G(l2, i10, i12, i11, i13, view, 1));
        b2.addListener(new H(this, l2, view, 1));
        b2.setStartDelay(i9);
        b2.start();
        return true;
    }

    public final boolean c(View view, int i6, int i7, int i8, int i9, boolean z5, boolean z6) {
        Objects.toString(view);
        V2 shortcutsAndWidgets = getShortcutsAndWidgets();
        boolean[][] zArr = this.f16664w;
        if (!z5) {
            zArr = this.f16665x;
        }
        if (shortcutsAndWidgets.indexOfChild(view) == -1) {
            return false;
        }
        L l2 = (L) view.getLayoutParams();
        AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) view.getTag();
        HashMap hashMap = this.f16632H;
        if (hashMap.containsKey(l2)) {
            ((Animator) hashMap.get(l2)).cancel();
            hashMap.remove(l2);
        }
        int i10 = l2.f17107k;
        int i11 = l2.f17108l;
        if (z6) {
            zArr[l2.f17099a][l2.f17100b] = false;
            zArr[i6][i7] = true;
        }
        l2.f17104h = true;
        if (z5) {
            abstractC1584i1.f18361o = i6;
            l2.f17099a = i6;
            abstractC1584i1.f18362p = i7;
            l2.f17100b = i7;
        } else {
            l2.f17101c = i6;
            l2.f17102d = i7;
        }
        shortcutsAndWidgets.setupLp(l2);
        l2.f17104h = false;
        int i12 = l2.f17107k;
        int i13 = l2.f17108l;
        l2.f17107k = i10;
        l2.f17108l = i11;
        if (i10 == i12 && i11 == i13) {
            l2.f17104h = true;
            return true;
        }
        ValueAnimator b2 = S1.b(0.0f, 1.0f);
        b2.setDuration(i8);
        hashMap.put(l2, b2);
        b2.addUpdateListener(new G(l2, i10, i12, i11, i13, view, 0));
        b2.addListener(new H(this, l2, view, 0));
        b2.setStartDelay(i9);
        b2.start();
        return true;
    }

    @Override // android.view.View
    public final void cancelLongPress() {
        super.cancelLongPress();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            getChildAt(i6).cancelLongPress();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Objects.toString(layoutParams);
        return layoutParams instanceof L;
    }

    public final void d(K k5, View view, boolean z5) {
        I i6;
        boolean[][] zArr;
        Objects.toString(k5);
        Objects.toString(view);
        boolean[][] zArr2 = this.f16665x;
        for (int i7 = 0; i7 < this.f16657p; i7++) {
            for (int i8 = 0; i8 < this.f16658q; i8++) {
                zArr2[i7][i8] = false;
            }
        }
        V2 v22 = this.f16637M;
        int childCount = v22.getChildCount();
        int i9 = 0;
        while (i9 < childCount) {
            View childAt = v22.getChildAt(i9);
            if (childAt == view || (i6 = (I) k5.f17077a.get(childAt)) == null) {
                zArr = zArr2;
            } else {
                c(childAt, i6.f17049a, i6.f17050b, 150, 0, false, false);
                zArr = zArr2;
                y(i6.f17049a, i6.f17050b, i6.f17051c, i6.f17052d, zArr, true);
            }
            i9++;
            zArr2 = zArr;
        }
        boolean[][] zArr3 = zArr2;
        if (z5) {
            y(k5.f17081f, k5.g, k5.f17082h, k5.f17083i, zArr3, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        Objects.toString(motionEvent);
        if ((this.f16648a0 && this.f16647W.v(motionEvent)) || super.dispatchHoverEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Objects.toString(sparseArray);
        try {
            if (this.f16661t) {
                Objects.toString(sparseArray);
                Parcelable parcelable = (Parcelable) sparseArray.get(R.id.cell_layout_jail_id);
                if (parcelable instanceof w3.Z) {
                    sparseArray = (w3.Z) parcelable;
                } else {
                    sparseArray = new SparseArray();
                }
            }
            super.dispatchRestoreInstanceState(sparseArray);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        SparseArray<Parcelable> sparseArray2;
        Objects.toString(sparseArray);
        if (this.f16661t) {
            Objects.toString(sparseArray);
            Parcelable parcelable = (Parcelable) sparseArray.get(R.id.cell_layout_jail_id);
            if (parcelable instanceof w3.Z) {
                sparseArray2 = (w3.Z) parcelable;
            } else {
                sparseArray2 = new SparseArray<>();
            }
            super.dispatchSaveInstanceState(sparseArray2);
            sparseArray.put(R.id.cell_layout_jail_id, sparseArray2);
            return;
        }
        super.dispatchSaveInstanceState(sparseArray);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f9, code lost:
    
        if ((r4 instanceof com.luutinhit.launcher6.C1553a2) != false) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(C1576g1 c1576g1, boolean z5) {
        int i6;
        V2 v22;
        Launcher launcher;
        int i7;
        int i8;
        int i9;
        int i10;
        Objects.toString(c1576g1);
        V2 shortcutsAndWidgets = getShortcutsAndWidgets();
        if (shortcutsAndWidgets != null) {
            shortcutsAndWidgets.getChildCount();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            int i11 = c1576g1.f18279c;
            int i12 = c1576g1.f18280d;
            int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i11, i12);
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (true) {
                i6 = c1576g1.f18279c;
                v22 = this.f16637M;
                if (i13 >= i6) {
                    break;
                }
                for (int i16 = 0; i16 < i12; i16++) {
                    View e = v22.e(i16, i13);
                    if (e != null) {
                        iArr[i13][i16] = 1;
                        if (e.getTag() instanceof AbstractC1584i1) {
                            if (e instanceof C1553a2) {
                                if (!hashMap2.containsValue(e)) {
                                    hashMap2.put(Integer.valueOf(i15), e);
                                    i15++;
                                }
                            } else {
                                hashMap.put(Integer.valueOf(i14), e);
                                i14++;
                            }
                        }
                    }
                }
                i13++;
            }
            float f6 = 30.0f;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            while (true) {
                int i20 = -100;
                launcher = this.f16652k;
                if (i18 >= i6) {
                    break;
                }
                float f7 = f6;
                int i21 = i17;
                int i22 = i19;
                int i23 = 0;
                while (i23 < i12) {
                    if (i21 < hashMap.size()) {
                        View e4 = v22.e(i23, i18);
                        if (e4 == null) {
                            View view = (View) hashMap.get(Integer.valueOf(i21));
                            Object tag = view.getTag();
                            if (tag instanceof AbstractC1584i1) {
                                AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) tag;
                                if (i23 != abstractC1584i1.f18361o || i18 != abstractC1584i1.f18362p) {
                                    i8 = i21;
                                    if (z5) {
                                        i10 = 150;
                                    } else {
                                        i10 = 0;
                                    }
                                    if (b(view, i23, i18, i10, i22)) {
                                        if (z5) {
                                            i22 = (int) (i22 + f7);
                                            f7 *= 0.9f;
                                        }
                                        i9 = i23;
                                        LauncherModel.t(this.f16652k, abstractC1584i1, i20, launcher.getWorkspace().R0(this), abstractC1584i1.f18361o, abstractC1584i1.f18362p, abstractC1584i1.f18363q, abstractC1584i1.f18364r);
                                    }
                                    i9 = i23;
                                }
                            }
                            i8 = i21;
                            i9 = i23;
                        } else {
                            i8 = i21;
                            i9 = i23;
                        }
                        i21 = i8 + 1;
                        i23 = i9 + 1;
                        i20 = -100;
                    } else {
                        i8 = i21;
                        i9 = i23;
                    }
                    i21 = i8;
                    i23 = i9 + 1;
                    i20 = -100;
                }
                i18++;
                i19 = i22;
                i17 = i21;
                f6 = f7;
            }
            float f8 = f6;
            int i24 = i19;
            for (int i25 = 0; i25 < hashMap2.size(); i25++) {
                View view2 = (View) hashMap2.get(Integer.valueOf(i25));
                if (view2 != null) {
                    Object tag2 = view2.getTag();
                    if (tag2 instanceof AbstractC1584i1) {
                        AbstractC1584i1 abstractC1584i12 = (AbstractC1584i1) tag2;
                        int i26 = abstractC1584i12.f18361o;
                        int i27 = abstractC1584i12.f18362p;
                        int i28 = 0;
                        while (true) {
                            if (i28 >= abstractC1584i12.f18361o) {
                                break;
                            }
                            int i29 = abstractC1584i12.f18364r;
                            for (int i30 = i27; i30 < i27 + i29; i30++) {
                                if (v22.e(i28, i30) != null) {
                                    break;
                                }
                            }
                            i26 = i28;
                            break;
                            i28++;
                        }
                        int i31 = 0;
                        while (true) {
                            if (i31 >= abstractC1584i12.f18362p) {
                                break;
                            }
                            int i32 = abstractC1584i12.f18363q;
                            for (int i33 = i26; i33 < i26 + i32; i33++) {
                                if (v22.e(i33, i31) != null) {
                                    break;
                                }
                            }
                            i27 = i31;
                            break;
                            i31++;
                        }
                        if (i26 != abstractC1584i12.f18361o || i27 != abstractC1584i12.f18362p) {
                            if (z5) {
                                i7 = 150;
                            } else {
                                i7 = 0;
                            }
                            if (b(view2, i26, i27, i7, i24)) {
                                if (z5) {
                                    i24 = (int) (i24 + f8);
                                    f8 *= 0.9f;
                                }
                                LauncherModel.t(this.f16652k, abstractC1584i12, -100, launcher.getWorkspace().R0(this), abstractC1584i12.f18361o, abstractC1584i12.f18362p, abstractC1584i12.f18363q, abstractC1584i12.f18364r);
                            }
                        }
                    }
                }
            }
        }
    }

    public final void f(K k5, View view, int i6) {
        boolean z5;
        int i7;
        long j6;
        ArrayList arrayList;
        Objects.toString(k5);
        Objects.toString(view);
        V2 v22 = this.f16637M;
        int childCount = v22.getChildCount();
        int i8 = 0;
        while (i8 < childCount) {
            View childAt = v22.getChildAt(i8);
            if (childAt != view) {
                I i9 = (I) k5.f17077a.get(childAt);
                if (i6 == 0 && (arrayList = k5.f17080d) != null && !arrayList.contains(childAt)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                L l2 = (L) childAt.getLayoutParams();
                if (i9 != null && !z5) {
                    i7 = i8;
                    M m5 = new M(this, childAt, i6, l2.f17099a, l2.f17100b, i9.f17049a, i9.f17050b, i9.f17051c, i9.f17052d);
                    HashMap hashMap = this.f16633I;
                    View view2 = m5.f17158a;
                    boolean containsKey = hashMap.containsKey(view2);
                    float f6 = m5.f17160c;
                    float f7 = m5.f17159b;
                    if (containsKey) {
                        Animator animator = ((M) hashMap.get(view2)).f17165j;
                        if (animator != null) {
                            animator.cancel();
                        }
                        hashMap.remove(view2);
                        if (f7 == 0.0f && f6 == 0.0f) {
                            m5.a();
                            i8 = i7 + 1;
                        }
                    }
                    if (f7 != 0.0f || f6 != 0.0f) {
                        ValueAnimator b2 = S1.b(0.0f, 1.0f);
                        m5.f17165j = b2;
                        Context context = getContext();
                        Rect rect = f3.f18250a;
                        PowerManager powerManager = (PowerManager) context.getSystemService("power");
                        if (powerManager == null || !f3.f18258k || !powerManager.isPowerSaveMode()) {
                            b2.setRepeatMode(2);
                            b2.setRepeatCount(-1);
                        }
                        if (m5.f17163h == 0) {
                            j6 = 350;
                        } else {
                            j6 = 300;
                        }
                        b2.setDuration(j6);
                        b2.setStartDelay((int) (Math.random() * 60.0d));
                        b2.addUpdateListener(new C1566e(3, m5));
                        b2.addListener(new B0.l(7, m5));
                        hashMap.put(view2, m5);
                        b2.start();
                    }
                    i8 = i7 + 1;
                }
            }
            i7 = i8;
            i8 = i7 + 1;
        }
    }

    public final void g(int i6, int i7, int i8, int i9, Rect rect) {
        int i10 = this.f16653l;
        int i11 = this.f16654m;
        int i12 = i8 * i10;
        int i13 = i9 * i11;
        int paddingLeft = (i10 * i6) + getPaddingLeft();
        int paddingTop = (i11 * i7) + getPaddingTop();
        rect.set(paddingLeft, paddingTop, i12 + paddingLeft, i13 + paddingTop);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, com.luutinhit.launcher6.L] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Objects.toString(attributeSet);
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
        marginLayoutParams.f17104h = true;
        marginLayoutParams.f17105i = false;
        marginLayoutParams.f17106j = true;
        marginLayoutParams.f17103f = 1;
        marginLayoutParams.g = 1;
        return marginLayoutParams;
    }

    public float getBackgroundAlpha() {
        return this.f16627C;
    }

    public int getCellHeight() {
        return this.f16654m;
    }

    public int getCellWidth() {
        return this.f16653l;
    }

    public float getChildrenScale() {
        if (this.f16638N) {
            return this.f16640P;
        }
        return 1.0f;
    }

    public int getCountX() {
        return this.f16657p;
    }

    public int getCountY() {
        return this.f16658q;
    }

    public int getDesiredHeight() {
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int i6 = this.f16658q;
        int i7 = (this.f16654m * i6) + paddingBottom;
        Math.max(i6 - 1, 0);
        return i7;
    }

    public int getDesiredWidth() {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int i6 = this.f16657p;
        int i7 = (this.f16653l * i6) + paddingRight;
        Math.max(i6 - 1, 0);
        return i7;
    }

    public int getHeightGap() {
        return 0;
    }

    public boolean getIsDragOverlapping() {
        return this.f16631G;
    }

    public V2 getShortcutsAndWidgets() {
        return this.f16637M;
    }

    public int getUnusedHorizontalSpace() {
        return ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - (this.f16657p * this.f16653l);
    }

    public int getWidthGap() {
        return 0;
    }

    public final void h() {
        int i6;
        for (int i7 = 0; i7 < this.f16657p; i7++) {
            int i8 = this.f16658q;
            if (i8 >= 0) {
                System.arraycopy(this.f16665x[i7], 0, this.f16664w[i7], 0, i8);
            }
        }
        V2 v22 = this.f16637M;
        int childCount = v22.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = v22.getChildAt(i9);
            L l2 = (L) childAt.getLayoutParams();
            AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) childAt.getTag();
            if (abstractC1584i1 != null) {
                int i10 = abstractC1584i1.f18361o;
                int i11 = l2.f17101c;
                if (i10 != i11 || abstractC1584i1.f18362p != l2.f17102d || abstractC1584i1.f18363q != l2.f17103f || abstractC1584i1.f18364r != l2.g) {
                    abstractC1584i1.f18370x = true;
                }
                l2.f17099a = i11;
                abstractC1584i1.f18361o = i11;
                int i12 = l2.f17102d;
                l2.f17100b = i12;
                abstractC1584i1.f18362p = i12;
                abstractC1584i1.f18363q = l2.f17103f;
                abstractC1584i1.f18364r = l2.g;
            }
        }
        Workspace workspace = this.f16652k.getWorkspace();
        workspace.getClass();
        Objects.toString(this);
        int childCount2 = getShortcutsAndWidgets().getChildCount();
        long R02 = workspace.R0(this);
        if (workspace.f17487b1.isHotseatLayout(this)) {
            R02 = -1;
            i6 = -101;
        } else {
            i6 = -100;
        }
        long j6 = R02;
        for (int i13 = 0; i13 < childCount2; i13++) {
            AbstractC1584i1 abstractC1584i12 = (AbstractC1584i1) getShortcutsAndWidgets().getChildAt(i13).getTag();
            if (abstractC1584i12 != null && abstractC1584i12.f18370x) {
                abstractC1584i12.f18370x = false;
                LauncherModel.t(workspace.f17487b1, abstractC1584i12, i6, j6, abstractC1584i12.f18361o, abstractC1584i12.f18362p, abstractC1584i12.f18363q, abstractC1584i12.f18364r);
            }
        }
    }

    public final void i() {
        HashMap hashMap = this.f16633I;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((M) it.next()).a();
        }
        hashMap.clear();
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, com.luutinhit.launcher6.I] */
    public final void k(K k5) {
        Objects.toString(k5);
        V2 v22 = this.f16637M;
        int childCount = v22.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = v22.getChildAt(i6);
            L l2 = (L) childAt.getLayoutParams();
            int i7 = l2.f17099a;
            int i8 = l2.f17100b;
            int i9 = l2.f17103f;
            int i10 = l2.g;
            ?? obj = new Object();
            obj.f17049a = i7;
            obj.f17050b = i8;
            obj.f17051c = i9;
            obj.f17052d = i10;
            Objects.toString(childAt);
            Objects.toString(obj);
            k5.f17077a.put(childAt, obj);
            k5.f17078b.put(childAt, new Object());
            k5.f17079c.add(childAt);
        }
    }

    public final void l(K k5, View view) {
        Objects.toString(k5);
        Objects.toString(view);
        for (int i6 = 0; i6 < this.f16657p; i6++) {
            for (int i7 = 0; i7 < this.f16658q; i7++) {
                this.f16665x[i6][i7] = false;
            }
        }
        V2 v22 = this.f16637M;
        int childCount = v22.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = v22.getChildAt(i8);
            if (childAt != view) {
                L l2 = (L) childAt.getLayoutParams();
                I i9 = (I) k5.f17077a.get(childAt);
                if (i9 != null) {
                    int i10 = i9.f17049a;
                    l2.f17101c = i10;
                    int i11 = i9.f17050b;
                    l2.f17102d = i11;
                    int i12 = i9.f17051c;
                    l2.f17103f = i12;
                    int i13 = i9.f17052d;
                    l2.g = i13;
                    y(i10, i11, i12, i13, this.f16665x, true);
                }
            }
        }
        y(k5.f17081f, k5.g, k5.f17082h, k5.f17083i, this.f16665x, true);
    }

    public final boolean m(int i6, int i7, int i8, int i9, View view, int[] iArr, boolean z5) {
        Objects.toString(view);
        int[] iArr2 = new int[2];
        E(i6, i7, i8, i9, iArr2);
        K s4 = s(iArr2[0], iArr2[1], i8, i9, i8, i9, iArr, view, true, new K(this));
        setUseTempCoords(true);
        if (s4 != null && s4.e) {
            l(s4, view);
            setItemPlacementDirty(true);
            d(s4, view, z5);
            if (z5) {
                h();
                i();
                setItemPlacementDirty(false);
            } else {
                f(s4, view, 1);
            }
            this.f16637M.requestLayout();
        }
        return s4.e;
    }

    public final void n(int i6, boolean z5) {
        this.f16648a0 = z5;
        if (!z5) {
            O.S.p(this, null);
            setImportantForAccessibility(2);
            getShortcutsAndWidgets().setImportantForAccessibility(2);
            setOnClickListener(this.f16652k);
        } else {
            if (i6 == 2 && !(this.f16647W instanceof C1773f)) {
                this.f16647W = new AbstractViewOnClickListenerC1768a(this);
            } else if (i6 == 1 && !(this.f16647W instanceof C1769b)) {
                this.f16647W = new C1769b(this);
            }
            O.S.p(this, this.f16647W);
            setImportantForAccessibility(1);
            getShortcutsAndWidgets().setImportantForAccessibility(1);
            setOnClickListener(this.f16647W);
        }
        if (getParent() != null) {
            getParent().notifySubtreeAccessibilityStateChanged(this, this, 1);
        }
    }

    public final void o(boolean z5) {
        int i6;
        if (z5 && !Launcher.isUseLiquidGlass && !w3.M.K() && (!com.luutinhit.launcher6.leftpage.widgets.r.f18955j || this.f16637M.f17398J <= 0)) {
            i6 = 2;
        } else {
            i6 = 0;
        }
        V2 v22 = this.f16637M;
        if (v22.getLayerType() != i6) {
            S1.e(i6, v22);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        View view;
        if (this.f16660s) {
            if (this.f16627C > 0.0f) {
                this.f16628D.draw(canvas);
            }
            int i6 = 0;
            while (true) {
                ArrayList arrayList = this.f16625A;
                if (i6 < arrayList.size()) {
                    M0 m02 = (M0) arrayList.get(i6);
                    float f6 = m02.f17176d;
                    int i7 = m02.f17173a;
                    int i8 = m02.f17174b;
                    int paddingLeft = getPaddingLeft();
                    int paddingTop = getPaddingTop();
                    int i9 = (this.f16653l * i7) + paddingLeft;
                    int[] iArr = this.f16663v;
                    iArr[0] = i9;
                    iArr[1] = (this.f16654m * i8) + paddingTop;
                    View e = this.f16637M.e(m02.f17173a, m02.f17174b);
                    if (e != null) {
                        int i10 = (this.f16653l / 2) + iArr[0];
                        int i11 = iArr[1] + this.f16654m;
                        C1555b0 c1555b0 = this.f16649b0;
                        int i12 = (i11 - (c1555b0.f17776G / 2)) - c1555b0.f17778I;
                        if (e instanceof BubbleTextView) {
                            view = ((BubbleTextView) e).getIconView();
                        } else if (e instanceof FolderIcon) {
                            view = ((FolderIcon) e).getIconView();
                        } else {
                            view = null;
                        }
                        if (view != null) {
                            i10 = view.getLeft() + iArr[0] + (c1555b0.f17776G / 2);
                            i12 = (c1555b0.f17776G / 2) + view.getTop() + iArr[1];
                        }
                        int childrenScale = (int) (getChildrenScale() * m02.f17176d);
                        canvas.save();
                        float f7 = childrenScale;
                        float f8 = f7 / 2.0f;
                        canvas.translate(i10 - f8, i12 - f8);
                        M0.f17167h.set(0.0f, 0.0f, f7, f7);
                        canvas.drawPath(com.luutinhit.launcher6.ioslauncher.j.e(f7, f7), M0.f17168i);
                        canvas.restore();
                    }
                    i6++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f16648a0) {
            View.OnTouchListener onTouchListener = this.f16666y;
            if (onTouchListener == null || !onTouchListener.onTouch(this, motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        boolean z6;
        int i10;
        V2 v22 = this.f16637M;
        if (v22.getChildCount() > 0 && ((L) v22.getChildAt(0).getLayoutParams()).f17105i) {
            z6 = true;
        } else {
            z6 = false;
        }
        int paddingLeft = getPaddingLeft();
        if (z6) {
            v22.layout(0, 0, i8 - i6, i9 - i7);
            return;
        }
        int ceil = paddingLeft + ((int) Math.ceil(getUnusedHorizontalSpace() / 2.0f));
        int paddingTop = getPaddingTop();
        if (getParent() instanceof Workspace) {
            if (this.f16649b0.f17807h && (i10 = (int) (r1.f17773D - (((this.f16654m - r1.f17776G) - r1.f17778I) - (r1.f17771B * 0.68d)))) > paddingTop) {
                paddingTop = i10;
            }
            setPadding(getPaddingLeft(), paddingTop, getPaddingRight(), getPaddingBottom());
        }
        v22.layout(ceil, paddingTop, (ceil + i8) - i6, (paddingTop + i9) - i7);
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        int paddingRight = size - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = size2 - (getPaddingBottom() + getPaddingTop());
        int i8 = this.f16655n;
        V2 v22 = this.f16637M;
        if (i8 < 0 || this.f16656o < 0) {
            int i9 = this.f16657p;
            int i10 = paddingRight / i9;
            int i11 = this.f16658q;
            int i12 = paddingBottom / i11;
            if (i10 != this.f16653l || i12 != this.f16654m) {
                this.f16653l = i10;
                this.f16654m = i12;
                v22.o(i10, i12, i9, i11);
            }
        }
        int i13 = this.f16630F;
        int i14 = this.f16629E;
        if (i14 > 0 && i13 > 0) {
            paddingBottom = i13;
            paddingRight = i14;
        } else if (mode == 0 || mode2 == 0) {
            throw new RuntimeException("CellLayout cannot have UNSPECIFIED dimensions");
        }
        boolean z5 = false;
        if (v22.getChildCount() > 0 && ((L) v22.getChildAt(0).getLayoutParams()).f17105i) {
            z5 = true;
        }
        if (z5) {
            paddingRight = size;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingRight, 1073741824);
        if (z5) {
            paddingBottom = size2;
        }
        v22.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824));
        int measuredWidth = v22.getMeasuredWidth();
        int measuredHeight = v22.getMeasuredHeight();
        if (i14 > 0 && i13 > 0) {
            setMeasuredDimension(measuredWidth, measuredHeight);
        } else {
            setMeasuredDimension(size, size2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        TransitionDrawable transitionDrawable = this.f16628D;
        Rect rect = this.f16646V;
        transitionDrawable.getPadding(rect);
        transitionDrawable.setBounds(-rect.left, -rect.top, i6 + rect.right, i7 + rect.bottom);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if ((this.f16652k.mWorkspace.d1() && this.f16667z.a(motionEvent)) || onTouchEvent) {
            return true;
        }
        return false;
    }

    public final boolean p(int i6, int i7, int[] iArr) {
        int i8;
        int i9 = this.f16657p - (i6 - 1);
        int i10 = this.f16658q - (i7 - 1);
        boolean z5 = false;
        for (int i11 = 0; i11 < i10 && !z5; i11++) {
            int i12 = 0;
            while (true) {
                if (i12 < i9) {
                    for (int i13 = 0; i13 < i6; i13++) {
                        for (int i14 = 0; i14 < i7; i14++) {
                            i8 = i12 + i13;
                            if (this.f16664w[i8][i11 + i14]) {
                                break;
                            }
                        }
                    }
                    z5 = true;
                    if (iArr != null) {
                        iArr[0] = i12;
                        iArr[1] = i11;
                    }
                }
                i12 = i8 + 1;
            }
        }
        return z5;
    }

    public final void q(int i6, int i7, int i8, int i9, int[] iArr, boolean[][] zArr, boolean[][] zArr2, int[] iArr2) {
        int[] iArr3;
        if (iArr2 != null) {
            iArr3 = iArr2;
        } else {
            iArr3 = new int[2];
        }
        int i10 = this.f16657p;
        int i11 = this.f16658q;
        int i12 = Integer.MIN_VALUE;
        float f6 = Float.MAX_VALUE;
        for (int i13 = 0; i13 < i11 - (i9 - 1); i13++) {
            for (int i14 = 0; i14 < i10 - (i8 - 1); i14++) {
                for (int i15 = 0; i15 < i8; i15++) {
                    for (int i16 = 0; i16 < i9; i16++) {
                        if (zArr[i14 + i15][i13 + i16] && (zArr2 == null || zArr2[i15][i16])) {
                            break;
                        }
                    }
                }
                int i17 = i14 - i6;
                int i18 = i13 - i7;
                int i19 = i12;
                float hypot = (float) Math.hypot(i17, i18);
                int[] iArr4 = this.f16662u;
                j(i17, i18, iArr4);
                int i20 = (iArr[1] * iArr4[1]) + (iArr[0] * iArr4[0]);
                if (Float.compare(hypot, f6) >= 0) {
                    i12 = i19;
                    if (Float.compare(hypot, f6) == 0) {
                        if (i20 <= i12) {
                        }
                    }
                }
                iArr3[0] = i14;
                iArr3[1] = i13;
                f6 = hypot;
                i12 = i20;
            }
        }
        if (f6 == Float.MAX_VALUE) {
            iArr3[0] = -1;
            iArr3[1] = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[] r(int i6, int i7, int i8, int i9, int i10, int i11, boolean z5, int[] iArr, int[] iArr2) {
        int[] iArr3;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z6;
        int i18;
        int i19;
        Stack stack;
        boolean z7;
        boolean z8;
        int i20;
        int i21;
        boolean z9;
        int i22;
        int i23;
        boolean z10;
        boolean z11;
        CellLayout cellLayout = this;
        Stack stack2 = cellLayout.f16650c0;
        if (stack2.isEmpty()) {
            for (int i24 = 0; i24 < cellLayout.f16657p * cellLayout.f16658q; i24++) {
                stack2.push(new Rect());
            }
        }
        int i25 = (int) (i6 - (((i10 - 1) * cellLayout.f16653l) / 2.0f));
        int i26 = (int) (i7 - (((i11 - 1) * cellLayout.f16654m) / 2.0f));
        if (iArr != null) {
            iArr3 = iArr;
        } else {
            iArr3 = new int[2];
        }
        Rect rect = new Rect(-1, -1, -1, -1);
        Stack stack3 = new Stack();
        int i27 = cellLayout.f16657p;
        int i28 = cellLayout.f16658q;
        if (i8 > 0 && i9 > 0 && i10 > 0 && i11 > 0 && i10 >= i8 && i11 >= i9) {
            Stack stack4 = stack3;
            double d6 = Double.MAX_VALUE;
            int i29 = 0;
            while (i29 < i28 - (i9 - 1)) {
                int i30 = 0;
                while (i30 < i27 - (i8 - 1)) {
                    if (z5) {
                        int i31 = 0;
                        while (i31 < i8) {
                            int i32 = i30;
                            int i33 = 0;
                            while (i33 < i9) {
                                int i34 = i33;
                                if (cellLayout.f16664w[i32 + i31][i29 + i34]) {
                                    i19 = i29;
                                    i17 = i27;
                                    i16 = i28;
                                    stack = stack4;
                                    i18 = i32;
                                    break;
                                }
                                i33 = i34 + 1;
                            }
                            i31++;
                            i30 = i32;
                        }
                        i12 = i30;
                        if (i8 >= i10) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (i9 >= i11) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        boolean z12 = z7;
                        i13 = i29;
                        int i35 = i8;
                        int i36 = i9;
                        boolean z13 = true;
                        while (true) {
                            if (z12 && z8) {
                                break;
                            }
                            if (z13 && !z12) {
                                i21 = i27;
                                int i37 = 0;
                                while (true) {
                                    i20 = i36;
                                    if (i37 < i36) {
                                        int i38 = i12 + i35;
                                        int i39 = i37;
                                        if (i38 > i21 - 1 || cellLayout.f16664w[i38][i13 + i39]) {
                                            break;
                                        }
                                        i37 = i39 + 1;
                                        i36 = i20;
                                    } else {
                                        z9 = z12;
                                        break;
                                    }
                                }
                                z9 = true;
                                if (!z9) {
                                    i35++;
                                }
                            } else {
                                i20 = i36;
                                i21 = i27;
                                if (!z8) {
                                    int i40 = 0;
                                    while (i40 < i35) {
                                        int i41 = i13 + i20;
                                        int i42 = i40;
                                        if (i41 <= i28 - 1 && !cellLayout.f16664w[i12 + i42][i41]) {
                                            i40 = i42 + 1;
                                        } else {
                                            z8 = true;
                                            break;
                                        }
                                    }
                                    if (!z8) {
                                        i22 = i35;
                                        i23 = i20 + 1;
                                        z9 = z12;
                                        if (i22 < i10) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        boolean z14 = z9 | z10;
                                        if (i23 < i11) {
                                            z11 = true;
                                        } else {
                                            z11 = false;
                                        }
                                        z8 |= z11;
                                        z13 = !z13;
                                        z12 = z14;
                                        i36 = i23;
                                        i35 = i22;
                                        i27 = i21;
                                    }
                                }
                                z9 = z12;
                            }
                            i22 = i35;
                            i23 = i20;
                            if (i22 < i10) {
                            }
                            boolean z142 = z9 | z10;
                            if (i23 < i11) {
                            }
                            z8 |= z11;
                            z13 = !z13;
                            z12 = z142;
                            i36 = i23;
                            i35 = i22;
                            i27 = i21;
                        }
                        i14 = i36;
                        i15 = i35;
                    } else {
                        i12 = i30;
                        i13 = i29;
                        i14 = -1;
                        i15 = -1;
                    }
                    int i43 = i27;
                    Stack stack5 = stack4;
                    i16 = i28;
                    int i44 = i12;
                    int i45 = i13;
                    i17 = i43;
                    cellLayout.E(i44, i45, 1, 1, cellLayout.f16662u);
                    Rect rect2 = (Rect) stack2.pop();
                    rect2.set(i44, i45, i44 + i15, i45 + i14);
                    Iterator it = stack5.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((Rect) it.next()).contains(rect2)) {
                                z6 = true;
                                break;
                            }
                        } else {
                            z6 = false;
                            break;
                        }
                    }
                    stack5.push(rect2);
                    i18 = i44;
                    i19 = i45;
                    stack = stack5;
                    boolean z15 = z6;
                    double hypot = Math.hypot(r5[0] - i25, r5[1] - i26);
                    if ((hypot <= d6 && !z15) || rect2.contains(rect)) {
                        iArr3[0] = i18;
                        iArr3[1] = i19;
                        if (iArr2 != null) {
                            iArr2[0] = i15;
                            iArr2[1] = i14;
                        }
                        rect.set(rect2);
                        d6 = hypot;
                    }
                    i30 = i18 + 1;
                    cellLayout = this;
                    i29 = i19;
                    i27 = i17;
                    i28 = i16;
                    stack4 = stack;
                }
                i29++;
                cellLayout = this;
            }
            Stack stack6 = stack4;
            if (d6 == Double.MAX_VALUE) {
                iArr3[0] = -1;
                iArr3[1] = -1;
            }
            Objects.toString(stack6);
            while (!stack6.isEmpty()) {
                stack2.push((Rect) stack6.pop());
            }
            int i46 = iArr3[0];
            int i47 = iArr3[1];
        }
        return iArr3;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        for (int i6 = 0; i6 < this.f16657p; i6++) {
            for (int i7 = 0; i7 < this.f16658q; i7++) {
                this.f16664w[i6][i7] = false;
            }
        }
        this.f16637M.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        V2 v22 = this.f16637M;
        if (v22.getChildCount() > 0) {
            for (int i6 = 0; i6 < this.f16657p; i6++) {
                for (int i7 = 0; i7 < this.f16658q; i7++) {
                    this.f16664w[i6][i7] = false;
                }
            }
            v22.removeAllViewsInLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        Objects.toString(view);
        x(view);
        this.f16637M.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i6) {
        V2 v22 = this.f16637M;
        x(v22.getChildAt(i6));
        v22.removeViewAt(i6);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        Objects.toString(view);
        x(view);
        this.f16637M.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i6, int i7) {
        int i8 = i6;
        while (true) {
            int i9 = i6 + i7;
            V2 v22 = this.f16637M;
            if (i8 < i9) {
                x(v22.getChildAt(i8));
                i8++;
            } else {
                v22.removeViews(i6, i7);
                return;
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i6, int i7) {
        int i8 = i6;
        while (true) {
            int i9 = i6 + i7;
            V2 v22 = this.f16637M;
            if (i8 < i9) {
                x(v22.getChildAt(i8));
                i8++;
            } else {
                v22.removeViewsInLayout(i6, i7);
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c9, code lost:
    
        r9 = r29;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0205  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final K s(int i6, int i7, int i8, int i9, int i10, int i11, int[] iArr, View view, boolean z5, K k5) {
        int[] iArr2;
        int i12;
        boolean z6;
        HashMap hashMap;
        CellLayout cellLayout;
        ArrayList arrayList;
        int size;
        char c6;
        Rect rect;
        boolean z7;
        int i13;
        boolean z8;
        int i14;
        I i15;
        Objects.toString(view);
        Objects.toString(k5);
        k(k5);
        boolean[][] zArr = this.f16665x;
        for (int i16 = 0; i16 < this.f16657p; i16++) {
            int i17 = this.f16658q;
            if (i17 >= 0) {
                System.arraycopy(this.f16664w[i16], 0, zArr[i16], 0, i17);
            }
        }
        int[] r5 = r(i6, i7, i10, i11, i10, i11, false, new int[2], null);
        int i18 = r5[0];
        int i19 = r5[1];
        Objects.toString(view);
        Objects.toString(k5);
        if (i18 < 0 || i19 < 0) {
            iArr2 = r5;
            i12 = i11;
        } else {
            ArrayList arrayList2 = this.f16642R;
            arrayList2.clear();
            int i20 = i18 + i10;
            int i21 = i19 + i11;
            Rect rect2 = this.f16643S;
            rect2.set(i18, i19, i20, i21);
            if (view != null && (i15 = (I) k5.f17077a.get(view)) != null) {
                i15.f17049a = i18;
                i15.f17050b = i19;
            }
            Rect rect3 = new Rect(i18, i19, i20, i21);
            Rect rect4 = new Rect();
            Iterator it = k5.f17077a.keySet().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                HashMap hashMap2 = k5.f17077a;
                if (hasNext) {
                    View view2 = (View) it.next();
                    if (view2 != view) {
                        I i22 = (I) hashMap2.get(view2);
                        L l2 = (L) view2.getLayoutParams();
                        int i23 = i22.f17049a;
                        int i24 = i22.f17050b;
                        Iterator it2 = it;
                        rect4.set(i23, i24, i22.f17051c + i23, i22.f17052d + i24);
                        if (Rect.intersects(rect3, rect4)) {
                            if (!l2.f17106j) {
                                iArr2 = r5;
                                z6 = false;
                                break;
                            }
                            arrayList2.add(view2);
                        }
                        it = it2;
                    }
                } else {
                    k5.f17080d = new ArrayList(arrayList2);
                    Objects.toString(arrayList2);
                    Rect rect5 = this.f16643S;
                    Objects.toString(rect5);
                    Objects.toString(view);
                    Objects.toString(k5);
                    if (Math.abs(iArr[1]) + Math.abs(iArr[0]) > 1) {
                        int i25 = iArr[1];
                        iArr[1] = 0;
                        hashMap = hashMap2;
                        if (!D(arrayList2, rect5, iArr, view, k5)) {
                            iArr[1] = i25;
                            int i26 = iArr[0];
                            iArr[0] = 0;
                            if (!D(arrayList2, rect5, iArr, view, k5)) {
                                iArr[0] = i26;
                                iArr[0] = i26 * (-1);
                                int i27 = iArr[1] * (-1);
                                iArr[1] = i27;
                                iArr[1] = 0;
                                if (!D(arrayList2, rect5, iArr, view, k5)) {
                                    iArr[1] = i27;
                                    int i28 = iArr[0];
                                    iArr[0] = 0;
                                    if (!D(arrayList2, rect5, iArr, view, k5)) {
                                        iArr[0] = i28;
                                        iArr[0] = i28 * (-1);
                                        iArr[1] = iArr[1] * (-1);
                                        cellLayout = this;
                                        arrayList = arrayList2;
                                        Objects.toString(arrayList);
                                        Objects.toString(rect2);
                                        Objects.toString(view);
                                        Objects.toString(k5);
                                        size = arrayList.size();
                                        int[] iArr3 = cellLayout.f16663v;
                                        if (size != 0) {
                                            rect = rect2;
                                            iArr2 = r5;
                                            z7 = true;
                                            c6 = 1;
                                            i12 = i11;
                                        } else {
                                            int size2 = arrayList.size();
                                            Rect rect6 = null;
                                            int i29 = 0;
                                            while (i29 < size2) {
                                                Object obj = arrayList.get(i29);
                                                i29++;
                                                I i30 = (I) hashMap.get((View) obj);
                                                if (rect6 == null) {
                                                    int i31 = i30.f17049a;
                                                    int i32 = i30.f17050b;
                                                    rect6 = new Rect(i31, i32, i30.f17051c + i31, i30.f17052d + i32);
                                                } else {
                                                    int i33 = i30.f17049a;
                                                    int i34 = i30.f17050b;
                                                    rect6.union(i33, i34, i30.f17051c + i33, i30.f17052d + i34);
                                                }
                                            }
                                            int size3 = arrayList.size();
                                            int i35 = 0;
                                            while (i35 < size3) {
                                                int i36 = i35 + 1;
                                                I i37 = (I) hashMap.get((View) arrayList.get(i35));
                                                cellLayout.y(i37.f17049a, i37.f17050b, i37.f17051c, i37.f17052d, cellLayout.f16665x, false);
                                                cellLayout = this;
                                                i35 = i36;
                                            }
                                            c6 = 1;
                                            boolean[][] zArr2 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, rect6.width(), rect6.height());
                                            int i38 = rect6.top;
                                            int i39 = rect6.left;
                                            int i40 = 0;
                                            for (int size4 = arrayList.size(); i40 < size4; size4 = size4) {
                                                int i41 = i40 + 1;
                                                I i42 = (I) hashMap.get((View) arrayList.get(i40));
                                                y(i42.f17049a - i39, i42.f17050b - i38, i42.f17051c, i42.f17052d, zArr2, true);
                                                i40 = i41;
                                                i39 = i39;
                                            }
                                            cellLayout = this;
                                            boolean[][] zArr3 = cellLayout.f16665x;
                                            Objects.toString(rect2);
                                            cellLayout.y(rect2.left, rect2.top, rect2.width(), rect2.height(), zArr3, true);
                                            rect = rect2;
                                            iArr2 = r5;
                                            i12 = i11;
                                            cellLayout.q(rect6.left, rect6.top, rect6.width(), rect6.height(), iArr, cellLayout.f16665x, zArr2, cellLayout.f16663v);
                                            int i43 = iArr3[0];
                                            if (i43 >= 0 && (i13 = iArr3[1]) >= 0) {
                                                int i44 = i43 - rect6.left;
                                                int i45 = i13 - rect6.top;
                                                int size5 = arrayList.size();
                                                int i46 = 0;
                                                while (i46 < size5) {
                                                    Object obj2 = arrayList.get(i46);
                                                    i46++;
                                                    I i47 = (I) hashMap.get((View) obj2);
                                                    i47.f17049a += i44;
                                                    i47.f17050b += i45;
                                                }
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            int size6 = arrayList.size();
                                            int i48 = 0;
                                            while (i48 < size6) {
                                                int i49 = i48 + 1;
                                                I i50 = (I) hashMap.get((View) arrayList.get(i48));
                                                cellLayout.y(i50.f17049a, i50.f17050b, i50.f17051c, i50.f17052d, cellLayout.f16665x, true);
                                                i48 = i49;
                                            }
                                        }
                                        if (!z7) {
                                            int size7 = arrayList.size();
                                            int i51 = 0;
                                            while (i51 < size7) {
                                                int i52 = i51 + 1;
                                                View view3 = (View) arrayList.get(i51);
                                                Objects.toString(view3);
                                                Objects.toString(rect);
                                                Objects.toString(k5);
                                                I i53 = (I) hashMap.get(view3);
                                                cellLayout.y(i53.f17049a, i53.f17050b, i53.f17051c, i53.f17052d, cellLayout.f16665x, false);
                                                boolean[][] zArr4 = cellLayout.f16665x;
                                                Objects.toString(rect);
                                                Rect rect7 = rect;
                                                cellLayout.y(rect7.left, rect7.top, rect7.width(), rect7.height(), zArr4, true);
                                                rect = rect7;
                                                HashMap hashMap3 = hashMap;
                                                cellLayout.q(i53.f17049a, i53.f17050b, i53.f17051c, i53.f17052d, iArr, cellLayout.f16665x, null, cellLayout.f16663v);
                                                int i54 = iArr3[0];
                                                if (i54 >= 0 && (i14 = iArr3[c6]) >= 0) {
                                                    i53.f17049a = i54;
                                                    i53.f17050b = i14;
                                                    z8 = true;
                                                } else {
                                                    z8 = false;
                                                }
                                                cellLayout.y(i53.f17049a, i53.f17050b, i53.f17051c, i53.f17052d, cellLayout.f16665x, true);
                                                if (z8) {
                                                    cellLayout = this;
                                                    i51 = i52;
                                                    hashMap = hashMap3;
                                                }
                                            }
                                        }
                                        z6 = true;
                                    }
                                }
                            }
                        }
                        iArr2 = r5;
                        z6 = true;
                    } else {
                        hashMap = hashMap2;
                        if (!D(arrayList2, rect5, iArr, view, k5)) {
                            iArr[0] = iArr[0] * (-1);
                            iArr[1] = iArr[1] * (-1);
                            if (!D(arrayList2, rect5, iArr, view, k5)) {
                                int i55 = iArr[0] * (-1);
                                iArr[0] = i55;
                                int i56 = iArr[1] * (-1);
                                iArr[1] = i56;
                                iArr[1] = i55;
                                iArr[0] = i56;
                                if (!D(arrayList2, rect5, iArr, view, k5)) {
                                    iArr[0] = iArr[0] * (-1);
                                    iArr[1] = iArr[1] * (-1);
                                    cellLayout = this;
                                    arrayList = arrayList2;
                                    if (!cellLayout.D(arrayList2, rect5, iArr, view, k5)) {
                                        int i57 = iArr[0] * (-1);
                                        iArr[0] = i57;
                                        int i58 = iArr[1] * (-1);
                                        iArr[1] = i58;
                                        iArr[1] = i57;
                                        iArr[0] = i58;
                                        Objects.toString(arrayList);
                                        Objects.toString(rect2);
                                        Objects.toString(view);
                                        Objects.toString(k5);
                                        size = arrayList.size();
                                        int[] iArr32 = cellLayout.f16663v;
                                        if (size != 0) {
                                        }
                                        if (!z7) {
                                        }
                                        z6 = true;
                                    }
                                    iArr2 = r5;
                                    z6 = true;
                                }
                            }
                        }
                        iArr2 = r5;
                        z6 = true;
                    }
                }
            }
        }
        z6 = false;
        if (!z6) {
            if (i10 <= i8 || (i9 != i12 && !z5)) {
                int i59 = i12;
                if (i59 > i9) {
                    return s(i6, i7, i8, i9, i10, i59 - 1, iArr, view, true, k5);
                }
                k5.e = false;
                return k5;
            }
            return s(i6, i7, i8, i9, i10 - 1, i11, iArr, view, false, k5);
        }
        k5.e = true;
        k5.f17081f = iArr2[0];
        k5.g = iArr2[1];
        k5.f17082h = i10;
        k5.f17083i = i12;
        return k5;
    }

    public void setBackgroundAlpha(float f6) {
        if (this.f16627C != f6) {
            this.f16627C = f6;
            this.f16628D.setAlpha((int) (f6 * 255.0f));
        }
    }

    @Override // android.view.ViewGroup
    public void setChildrenDrawingCacheEnabled(boolean z5) {
        this.f16637M.setChildrenDrawingCacheEnabled(z5);
    }

    @Override // android.view.ViewGroup
    public void setChildrenDrawnWithCacheEnabled(boolean z5) {
        this.f16637M.setChildrenDrawnWithCacheEnabled(z5);
    }

    public void setDropPending(boolean z5) {
        this.f16659r = z5;
    }

    public void setInvertIfRtl(boolean z5) {
        this.f16637M.setInvertIfRtl(z5);
    }

    public void setIsDragOverlapping(boolean z5) {
        if (this.f16631G != z5) {
            this.f16631G = z5;
            TransitionDrawable transitionDrawable = this.f16628D;
            if (z5) {
                transitionDrawable.startTransition(120);
            } else if (this.f16627C > 0.0f) {
                transitionDrawable.reverseTransition(120);
            } else {
                transitionDrawable.resetTransition();
            }
            invalidate();
        }
    }

    public void setIsHotseat(boolean z5) {
        this.f16638N = z5;
        this.f16637M.setIsHotseat(z5);
    }

    public void setIsShaking(boolean z5) {
        this.f16637M.setIsShaking(z5);
    }

    public void setItemPlacementDirty(boolean z5) {
        this.f16634J = z5;
    }

    public void setOnInterceptTouchListener(View.OnTouchListener onTouchListener) {
        Objects.toString(onTouchListener);
        this.f16666y = onTouchListener;
    }

    public void setShortcutAndWidgetAlpha(float f6) {
        this.f16637M.setAlpha(f6);
    }

    public void setShowIconLabels(boolean z5) {
        V2 v22;
        if (this.f16639O != z5) {
            this.f16639O = z5;
            if (!this.f16638N && (v22 = this.f16637M) != null) {
                int childCount = v22.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = v22.getChildAt(i6);
                    if (childAt instanceof BubbleTextView) {
                        ((BubbleTextView) childAt).setTextVisibility(z5);
                    } else if (childAt instanceof FolderIcon) {
                        ((FolderIcon) childAt).setTextVisible(z5);
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final float t(float f6, float f7, int[] iArr) {
        E(iArr[0], iArr[1], 1, 1, this.f16662u);
        return (float) Math.hypot(f6 - r6[0], f7 - r6[1]);
    }

    public final void u(int i6, int i7, int i8, int i9, View view, Rect rect, ArrayList arrayList) {
        Objects.toString(view);
        Objects.toString(rect);
        Objects.toString(arrayList);
        if (rect != null) {
            rect.set(i6, i7, i6 + i8, i7 + i9);
        }
        arrayList.clear();
        Rect rect2 = new Rect(i6, i7, i8 + i6, i9 + i7);
        Rect rect3 = new Rect();
        V2 v22 = this.f16637M;
        int childCount = v22.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = v22.getChildAt(i10);
            if (childAt != view) {
                L l2 = (L) childAt.getLayoutParams();
                int i11 = l2.f17099a;
                int i12 = l2.f17100b;
                rect3.set(i11, i12, l2.f17103f + i11, l2.g + i12);
                if (Rect.intersects(rect2, rect3)) {
                    this.f16642R.add(childAt);
                    if (rect != null) {
                        rect.union(rect3);
                    }
                }
            }
        }
    }

    public final boolean v(int i6, int i7, int i8, int i9) {
        int i10 = (i8 + i6) - 1;
        int i11 = (i9 + i7) - 1;
        if (i6 < 0 || i7 < 0 || i10 >= this.f16657p || i11 >= this.f16658q) {
            return false;
        }
        while (i6 <= i10) {
            for (int i12 = i7; i12 <= i11; i12++) {
                if (this.f16664w[i6][i12]) {
                    return false;
                }
            }
            i6++;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Objects.toString(drawable);
        if (!super.verifyDrawable(drawable)) {
            if (!this.f16660s || drawable != this.f16628D) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void w(View view) {
        Objects.toString(view);
        if (view != null && view.getParent() == this.f16637M) {
            L l2 = (L) view.getLayoutParams();
            y(l2.f17099a, l2.f17100b, l2.f17103f, l2.g, this.f16664w, true);
        }
    }

    public final void x(View view) {
        Objects.toString(view);
        if (view != null && view.getParent() == this.f16637M) {
            L l2 = (L) view.getLayoutParams();
            y(l2.f17099a, l2.f17100b, l2.f17103f, l2.g, this.f16664w, false);
        }
    }

    public final void y(int i6, int i7, int i8, int i9, boolean[][] zArr, boolean z5) {
        if (i6 >= 0 && i7 >= 0) {
            for (int i10 = i6; i10 < i6 + i8 && i10 < this.f16657p; i10++) {
                for (int i11 = i7; i11 < i7 + i9 && i11 < this.f16658q; i11++) {
                    zArr[i10][i11] = z5;
                }
            }
        }
    }

    public final void z(View view) {
        Objects.toString(view);
        if (view != null) {
            boolean z5 = true;
            ((L) view.getLayoutParams()).f17109m = true;
            view.requestLayout();
            w(view);
            if (view instanceof FolderIcon) {
                FolderIcon folderIcon = (FolderIcon) view;
                if (Launcher.isUseLiquidGlass && this.f16638N) {
                    z5 = false;
                }
                folderIcon.setVisibilityGlassBackground(z5);
            }
            if (this.f16652k.isShaking()) {
                if (view instanceof BubbleTextView) {
                    ((BubbleTextView) view).s0();
                } else if (view instanceof C1553a2) {
                    ((C1553a2) view).f();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, com.luutinhit.launcher6.L] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Objects.toString(layoutParams);
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.f17104h = true;
        marginLayoutParams.f17105i = false;
        marginLayoutParams.f17106j = true;
        marginLayoutParams.f17103f = 1;
        marginLayoutParams.g = 1;
        return marginLayoutParams;
    }
}
