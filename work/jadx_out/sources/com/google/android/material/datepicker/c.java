package com.google.android.material.datepicker;

import O.I;
import O.S;
import T4.C0128i;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import d1.C1708b;
import f.AbstractC1735a;
import java.util.ArrayList;
import java.util.WeakHashMap;
import m.AbstractC1905b0;
import m.C1944x;
import r0.C2066a;
import s2.AbstractC2111a;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public int f16171a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f16172b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f16173c;

    /* renamed from: d, reason: collision with root package name */
    public Object f16174d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public Object f16175f;

    public c(View view) {
        this.f16171a = -1;
        this.f16172b = view;
        this.f16173c = C1944x.a();
    }

    public static c e(Context context, int i6) {
        boolean z5;
        if (i6 != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        com.bumptech.glide.d.g("Cannot create a CalendarItemStyle with a styleResId of 0", z5);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i6, AbstractC2111a.f24019p);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(0, 0), obtainStyledAttributes.getDimensionPixelOffset(2, 0), obtainStyledAttributes.getDimensionPixelOffset(1, 0), obtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList v5 = e5.b.v(context, obtainStyledAttributes, 4);
        ColorStateList v6 = e5.b.v(context, obtainStyledAttributes, 9);
        ColorStateList v7 = e5.b.v(context, obtainStyledAttributes, 7);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        P2.k a6 = P2.k.a(context, obtainStyledAttributes.getResourceId(5, 0), obtainStyledAttributes.getResourceId(6, 0), new P2.a(0)).a();
        obtainStyledAttributes.recycle();
        return new c(v5, v6, v7, dimensionPixelSize, a6, rect);
    }

    public void a() {
        View view = (View) this.f16172b;
        Drawable background = view.getBackground();
        if (background != null) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 <= 21 ? i6 == 21 : ((C0128i) this.f16174d) != null) {
                if (((C0128i) this.f16175f) == null) {
                    this.f16175f = new Object();
                }
                C0128i c0128i = (C0128i) this.f16175f;
                c0128i.f3415c = null;
                c0128i.f3414b = false;
                c0128i.f3416d = null;
                c0128i.f3413a = false;
                WeakHashMap weakHashMap = S.f2213a;
                ColorStateList c6 = I.c(view);
                if (c6 != null) {
                    c0128i.f3414b = true;
                    c0128i.f3415c = c6;
                }
                PorterDuff.Mode d6 = I.d(view);
                if (d6 != null) {
                    c0128i.f3413a = true;
                    c0128i.f3416d = d6;
                }
                if (c0128i.f3414b || c0128i.f3413a) {
                    C1944x.e(background, c0128i, view.getDrawableState());
                    return;
                }
            }
            C0128i c0128i2 = (C0128i) this.e;
            if (c0128i2 != null) {
                C1944x.e(background, c0128i2, view.getDrawableState());
                return;
            }
            C0128i c0128i3 = (C0128i) this.f16174d;
            if (c0128i3 != null) {
                C1944x.e(background, c0128i3, view.getDrawableState());
            }
        }
    }

    public boolean b(int i6) {
        ArrayList arrayList = (ArrayList) this.f16174d;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            C2066a c2066a = (C2066a) arrayList.get(i7);
            int i8 = c2066a.f23635a;
            if (i8 == 8) {
                if (h(c2066a.f23638d, i7 + 1) == i6) {
                    return true;
                }
            } else {
                if (i8 == 1) {
                    int i9 = c2066a.f23636b;
                    int i10 = c2066a.f23638d + i9;
                    while (i9 < i10) {
                        if (h(i9, i7 + 1) == i6) {
                            return true;
                        }
                        i9++;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public void c() {
        ArrayList arrayList = (ArrayList) this.f16174d;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((C1708b) this.e).c((C2066a) arrayList.get(i6));
        }
        r(arrayList);
        this.f16171a = 0;
    }

    public void d() {
        c();
        ArrayList arrayList = (ArrayList) this.f16173c;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            C2066a c2066a = (C2066a) arrayList.get(i6);
            int i7 = c2066a.f23635a;
            C1708b c1708b = (C1708b) this.e;
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 4) {
                        if (i7 == 8) {
                            c1708b.c(c2066a);
                            c1708b.H(c2066a.f23636b, c2066a.f23638d);
                        }
                    } else {
                        c1708b.c(c2066a);
                        c1708b.e(c2066a.f23636b, c2066a.f23638d, c2066a.f23637c);
                    }
                } else {
                    c1708b.c(c2066a);
                    int i8 = c2066a.f23636b;
                    int i9 = c2066a.f23638d;
                    RecyclerView recyclerView = (RecyclerView) c1708b.f21053l;
                    recyclerView.a0(i8, i9, true);
                    recyclerView.f6464u0 = true;
                    recyclerView.f6458r0.f23641c += i9;
                }
            } else {
                c1708b.c(c2066a);
                c1708b.g(c2066a.f23636b, c2066a.f23638d);
            }
        }
        r(arrayList);
        this.f16171a = 0;
    }

    public void f(C2066a c2066a) {
        int i6;
        int i7 = c2066a.f23635a;
        if (i7 != 1 && i7 != 8) {
            int v5 = v(c2066a.f23636b, i7);
            int i8 = c2066a.f23636b;
            int i9 = c2066a.f23635a;
            if (i9 != 2) {
                if (i9 == 4) {
                    i6 = 1;
                } else {
                    throw new IllegalArgumentException("op should be remove or update." + c2066a);
                }
            } else {
                i6 = 0;
            }
            int i10 = 1;
            for (int i11 = 1; i11 < c2066a.f23638d; i11++) {
                int v6 = v((i6 * i11) + c2066a.f23636b, c2066a.f23635a);
                int i12 = c2066a.f23635a;
                if (i12 == 2 ? v6 == v5 : !(i12 != 4 || v6 != v5 + 1)) {
                    i10++;
                } else {
                    C2066a m5 = m(c2066a.f23637c, i12, v5, i10);
                    g(m5, i8);
                    m5.f23637c = null;
                    ((N.b) this.f16172b).c(m5);
                    if (c2066a.f23635a == 4) {
                        i8 += i10;
                    }
                    v5 = v6;
                    i10 = 1;
                }
            }
            Object obj = c2066a.f23637c;
            c2066a.f23637c = null;
            ((N.b) this.f16172b).c(c2066a);
            if (i10 > 0) {
                C2066a m6 = m(obj, c2066a.f23635a, v5, i10);
                g(m6, i8);
                m6.f23637c = null;
                ((N.b) this.f16172b).c(m6);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("should not dispatch add or move for pre layout");
    }

    public void g(C2066a c2066a, int i6) {
        C1708b c1708b = (C1708b) this.e;
        c1708b.c(c2066a);
        int i7 = c2066a.f23635a;
        if (i7 != 2) {
            if (i7 == 4) {
                c1708b.e(i6, c2066a.f23638d, c2066a.f23637c);
                return;
            }
            throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
        }
        int i8 = c2066a.f23638d;
        RecyclerView recyclerView = (RecyclerView) c1708b.f21053l;
        recyclerView.a0(i6, i8, true);
        recyclerView.f6464u0 = true;
        recyclerView.f6458r0.f23641c += i8;
    }

    public int h(int i6, int i7) {
        ArrayList arrayList = (ArrayList) this.f16174d;
        int size = arrayList.size();
        while (i7 < size) {
            C2066a c2066a = (C2066a) arrayList.get(i7);
            int i8 = c2066a.f23635a;
            if (i8 == 8) {
                int i9 = c2066a.f23636b;
                if (i9 == i6) {
                    i6 = c2066a.f23638d;
                } else {
                    if (i9 < i6) {
                        i6--;
                    }
                    if (c2066a.f23638d <= i6) {
                        i6++;
                    }
                }
            } else {
                int i10 = c2066a.f23636b;
                if (i10 > i6) {
                    continue;
                } else if (i8 == 2) {
                    int i11 = c2066a.f23638d;
                    if (i6 < i10 + i11) {
                        return -1;
                    }
                    i6 -= i11;
                } else if (i8 == 1) {
                    i6 += c2066a.f23638d;
                }
            }
            i7++;
        }
        return i6;
    }

    public ColorStateList i() {
        C0128i c0128i = (C0128i) this.e;
        if (c0128i != null) {
            return (ColorStateList) c0128i.f3415c;
        }
        return null;
    }

    public PorterDuff.Mode j() {
        C0128i c0128i = (C0128i) this.e;
        if (c0128i != null) {
            return (PorterDuff.Mode) c0128i.f3416d;
        }
        return null;
    }

    public boolean k() {
        if (((ArrayList) this.f16173c).size() > 0) {
            return true;
        }
        return false;
    }

    public void l(AttributeSet attributeSet, int i6) {
        ColorStateList i7;
        View view = (View) this.f16172b;
        Context context = view.getContext();
        int[] iArr = AbstractC1735a.f21326B;
        g2.e E5 = g2.e.E(context, attributeSet, iArr, i6);
        TypedArray typedArray = (TypedArray) E5.f21498m;
        View view2 = (View) this.f16172b;
        S.o(view2, view2.getContext(), iArr, attributeSet, (TypedArray) E5.f21498m, i6);
        boolean z5 = false;
        try {
            if (typedArray.hasValue(0)) {
                this.f16171a = typedArray.getResourceId(0, -1);
                C1944x c1944x = (C1944x) this.f16173c;
                Context context2 = view.getContext();
                int i8 = this.f16171a;
                synchronized (c1944x) {
                    i7 = c1944x.f22658a.i(context2, i8);
                }
                if (i7 != null) {
                    s(i7);
                }
            }
            if (typedArray.hasValue(1)) {
                S.r(view, E5.s(1));
            }
            if (typedArray.hasValue(2)) {
                PorterDuff.Mode d6 = AbstractC1905b0.d(typedArray.getInt(2, -1), null);
                int i9 = Build.VERSION.SDK_INT;
                I.k(view, d6);
                if (i9 == 21) {
                    Drawable background = view.getBackground();
                    if (I.c(view) != null || I.d(view) != null) {
                        z5 = true;
                    }
                    if (background != null && z5) {
                        if (background.isStateful()) {
                            background.setState(view.getDrawableState());
                        }
                        view.setBackground(background);
                    }
                }
            }
            E5.G();
        } catch (Throwable th) {
            E5.G();
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [r0.a, java.lang.Object] */
    public C2066a m(Object obj, int i6, int i7, int i8) {
        C2066a c2066a = (C2066a) ((N.b) this.f16172b).a();
        if (c2066a == null) {
            ?? obj2 = new Object();
            obj2.f23635a = i6;
            obj2.f23636b = i7;
            obj2.f23638d = i8;
            obj2.f23637c = obj;
            return obj2;
        }
        c2066a.f23635a = i6;
        c2066a.f23636b = i7;
        c2066a.f23638d = i8;
        c2066a.f23637c = obj;
        return c2066a;
    }

    public void n() {
        this.f16171a = -1;
        s(null);
        a();
    }

    public void o(int i6) {
        ColorStateList colorStateList;
        this.f16171a = i6;
        C1944x c1944x = (C1944x) this.f16173c;
        if (c1944x != null) {
            Context context = ((View) this.f16172b).getContext();
            synchronized (c1944x) {
                colorStateList = c1944x.f22658a.i(context, i6);
            }
        } else {
            colorStateList = null;
        }
        s(colorStateList);
        a();
    }

    public void p(C2066a c2066a) {
        ((ArrayList) this.f16174d).add(c2066a);
        int i6 = c2066a.f23635a;
        C1708b c1708b = (C1708b) this.e;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 4) {
                    if (i6 == 8) {
                        c1708b.H(c2066a.f23636b, c2066a.f23638d);
                        return;
                    } else {
                        throw new IllegalArgumentException("Unknown update op type for " + c2066a);
                    }
                }
                c1708b.e(c2066a.f23636b, c2066a.f23638d, c2066a.f23637c);
                return;
            }
            int i7 = c2066a.f23636b;
            int i8 = c2066a.f23638d;
            RecyclerView recyclerView = (RecyclerView) c1708b.f21053l;
            recyclerView.a0(i7, i8, false);
            recyclerView.f6464u0 = true;
            return;
        }
        c1708b.g(c2066a.f23636b, c2066a.f23638d);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x000d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0121 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void q() {
        char c6;
        boolean z5;
        char c7;
        C2066a m5;
        int i6;
        int i7;
        C2066a m6;
        boolean z6;
        boolean z7;
        C2066a m7;
        int i8;
        ArrayList arrayList = (ArrayList) this.f16173c;
        C1708b c1708b = (C1708b) this.f16175f;
        c1708b.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z8 = false;
            while (true) {
                c6 = 65535;
                if (size >= 0) {
                    if (((C2066a) arrayList.get(size)).f23635a == 8) {
                        if (z8) {
                            break;
                        }
                    } else {
                        z8 = true;
                    }
                    size--;
                } else {
                    size = -1;
                    break;
                }
            }
            if (size == -1) {
                break;
            }
            int i9 = size + 1;
            C2066a c2066a = (C2066a) arrayList.get(size);
            C2066a c2066a2 = (C2066a) arrayList.get(i9);
            int i10 = c2066a2.f23635a;
            if (i10 != 1) {
                c cVar = (c) c1708b.f21053l;
                if (i10 != 2) {
                    if (i10 == 4) {
                        int i11 = c2066a.f23638d;
                        int i12 = c2066a2.f23636b;
                        if (i11 < i12) {
                            c2066a2.f23636b = i12 - 1;
                        } else {
                            int i13 = c2066a2.f23638d;
                            if (i11 < i12 + i13) {
                                c2066a2.f23638d = i13 - 1;
                                m5 = cVar.m(c2066a2.f23637c, 4, c2066a.f23636b, 1);
                                i6 = c2066a.f23636b;
                                i7 = c2066a2.f23636b;
                                if (i6 > i7) {
                                    c2066a2.f23636b = i7 + 1;
                                } else {
                                    int i14 = i7 + c2066a2.f23638d;
                                    if (i6 < i14) {
                                        int i15 = i14 - i6;
                                        m6 = cVar.m(c2066a2.f23637c, 4, i6 + 1, i15);
                                        c2066a2.f23638d -= i15;
                                        arrayList.set(i9, c2066a);
                                        if (c2066a2.f23638d > 0) {
                                            arrayList.set(size, c2066a2);
                                        } else {
                                            arrayList.remove(size);
                                            cVar.getClass();
                                            c2066a2.f23637c = null;
                                            ((N.b) cVar.f16172b).c(c2066a2);
                                        }
                                        if (m5 != null) {
                                            arrayList.add(size, m5);
                                        }
                                        if (m6 != null) {
                                            arrayList.add(size, m6);
                                        }
                                    }
                                }
                                m6 = null;
                                arrayList.set(i9, c2066a);
                                if (c2066a2.f23638d > 0) {
                                }
                                if (m5 != null) {
                                }
                                if (m6 != null) {
                                }
                            }
                        }
                        m5 = null;
                        i6 = c2066a.f23636b;
                        i7 = c2066a2.f23636b;
                        if (i6 > i7) {
                        }
                        m6 = null;
                        arrayList.set(i9, c2066a);
                        if (c2066a2.f23638d > 0) {
                        }
                        if (m5 != null) {
                        }
                        if (m6 != null) {
                        }
                    }
                } else {
                    int i16 = c2066a.f23636b;
                    int i17 = c2066a.f23638d;
                    if (i16 < i17) {
                        if (c2066a2.f23636b == i16 && c2066a2.f23638d == i17 - i16) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z7 = false;
                    } else {
                        if (c2066a2.f23636b == i17 + 1 && c2066a2.f23638d == i16 - i17) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z7 = true;
                    }
                    int i18 = c2066a2.f23636b;
                    if (i17 < i18) {
                        c2066a2.f23636b = i18 - 1;
                    } else {
                        int i19 = c2066a2.f23638d;
                        if (i17 < i18 + i19) {
                            c2066a2.f23638d = i19 - 1;
                            c2066a.f23635a = 2;
                            c2066a.f23638d = 1;
                            if (c2066a2.f23638d == 0) {
                                arrayList.remove(i9);
                                cVar.getClass();
                                c2066a2.f23637c = null;
                                ((N.b) cVar.f16172b).c(c2066a2);
                            }
                        }
                    }
                    int i20 = c2066a.f23636b;
                    int i21 = c2066a2.f23636b;
                    if (i20 <= i21) {
                        c2066a2.f23636b = i21 + 1;
                    } else {
                        int i22 = i21 + c2066a2.f23638d;
                        if (i20 < i22) {
                            m7 = cVar.m(null, 2, i20 + 1, i22 - i20);
                            c2066a2.f23638d = c2066a.f23636b - c2066a2.f23636b;
                            if (!z6) {
                                arrayList.set(size, c2066a2);
                                arrayList.remove(i9);
                                cVar.getClass();
                                c2066a.f23637c = null;
                                ((N.b) cVar.f16172b).c(c2066a);
                            } else {
                                if (z7) {
                                    if (m7 != null) {
                                        int i23 = c2066a.f23636b;
                                        if (i23 > m7.f23636b) {
                                            c2066a.f23636b = i23 - m7.f23638d;
                                        }
                                        int i24 = c2066a.f23638d;
                                        if (i24 > m7.f23636b) {
                                            c2066a.f23638d = i24 - m7.f23638d;
                                        }
                                    }
                                    int i25 = c2066a.f23636b;
                                    if (i25 > c2066a2.f23636b) {
                                        c2066a.f23636b = i25 - c2066a2.f23638d;
                                    }
                                    int i26 = c2066a.f23638d;
                                    if (i26 > c2066a2.f23636b) {
                                        c2066a.f23638d = i26 - c2066a2.f23638d;
                                    }
                                } else {
                                    if (m7 != null) {
                                        int i27 = c2066a.f23636b;
                                        if (i27 >= m7.f23636b) {
                                            c2066a.f23636b = i27 - m7.f23638d;
                                        }
                                        int i28 = c2066a.f23638d;
                                        if (i28 >= m7.f23636b) {
                                            c2066a.f23638d = i28 - m7.f23638d;
                                        }
                                    }
                                    int i29 = c2066a.f23636b;
                                    if (i29 >= c2066a2.f23636b) {
                                        c2066a.f23636b = i29 - c2066a2.f23638d;
                                    }
                                    int i30 = c2066a.f23638d;
                                    if (i30 >= c2066a2.f23636b) {
                                        c2066a.f23638d = i30 - c2066a2.f23638d;
                                    }
                                }
                                arrayList.set(size, c2066a2);
                                if (c2066a.f23636b != c2066a.f23638d) {
                                    arrayList.set(i9, c2066a);
                                } else {
                                    arrayList.remove(i9);
                                }
                                if (m7 != null) {
                                    arrayList.add(size, m7);
                                }
                            }
                        }
                    }
                    m7 = null;
                    if (!z6) {
                    }
                }
            } else {
                int i31 = c2066a.f23638d;
                int i32 = c2066a2.f23636b;
                if (i31 < i32) {
                    i8 = -1;
                } else {
                    i8 = 0;
                }
                int i33 = c2066a.f23636b;
                if (i33 < i32) {
                    i8++;
                }
                if (i32 <= i33) {
                    c2066a.f23636b = i33 + c2066a2.f23638d;
                }
                int i34 = c2066a2.f23636b;
                if (i34 <= i31) {
                    c2066a.f23638d = i31 + c2066a2.f23638d;
                }
                c2066a2.f23636b = i34 + i8;
                arrayList.set(size, c2066a2);
                arrayList.set(i9, c2066a);
            }
        }
        int size2 = arrayList.size();
        int i35 = 0;
        while (i35 < size2) {
            C2066a c2066a3 = (C2066a) arrayList.get(i35);
            int i36 = c2066a3.f23635a;
            if (i36 != 1) {
                C1708b c1708b2 = (C1708b) this.e;
                if (i36 != 2) {
                    if (i36 != 4) {
                        if (i36 == 8) {
                            p(c2066a3);
                        }
                    } else {
                        int i37 = c2066a3.f23636b;
                        int i38 = c2066a3.f23638d + i37;
                        int i39 = i37;
                        int i40 = 0;
                        while (i37 < i38) {
                            if (c1708b2.d(i37) == null && !b(i37)) {
                                if (c6 == 1) {
                                    p(m(c2066a3.f23637c, 4, i39, i40));
                                    i39 = i37;
                                    i40 = 0;
                                }
                                c6 = 0;
                            } else {
                                if (c6 == 0) {
                                    f(m(c2066a3.f23637c, 4, i39, i40));
                                    i39 = i37;
                                    i40 = 0;
                                }
                                c6 = 1;
                            }
                            i40++;
                            i37++;
                        }
                        if (i40 != c2066a3.f23638d) {
                            Object obj = c2066a3.f23637c;
                            c2066a3.f23637c = null;
                            ((N.b) this.f16172b).c(c2066a3);
                            c2066a3 = m(obj, 4, i39, i40);
                        }
                        if (c6 == 0) {
                            f(c2066a3);
                        } else {
                            p(c2066a3);
                        }
                    }
                } else {
                    int i41 = c2066a3.f23636b;
                    int i42 = c2066a3.f23638d + i41;
                    int i43 = i41;
                    int i44 = 0;
                    char c8 = 65535;
                    while (i43 < i42) {
                        if (c1708b2.d(i43) == null && !b(i43)) {
                            if (c8 == 1) {
                                p(m(null, 2, i41, i44));
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            c7 = 0;
                        } else {
                            if (c8 == 0) {
                                f(m(null, 2, i41, i44));
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            c7 = 1;
                        }
                        if (z5) {
                            i43 -= i44;
                            i42 -= i44;
                            i44 = 1;
                        } else {
                            i44++;
                        }
                        i43++;
                        c8 = c7;
                    }
                    if (i44 != c2066a3.f23638d) {
                        c2066a3.f23637c = null;
                        ((N.b) this.f16172b).c(c2066a3);
                        c2066a3 = m(null, 2, i41, i44);
                    }
                    if (c8 == 0) {
                        f(c2066a3);
                    } else {
                        p(c2066a3);
                    }
                }
            } else {
                p(c2066a3);
            }
            i35++;
            c6 = 65535;
        }
        arrayList.clear();
    }

    public void r(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            C2066a c2066a = (C2066a) arrayList.get(i6);
            c2066a.f23637c = null;
            ((N.b) this.f16172b).c(c2066a);
        }
        arrayList.clear();
    }

    public void s(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((C0128i) this.f16174d) == null) {
                this.f16174d = new Object();
            }
            C0128i c0128i = (C0128i) this.f16174d;
            c0128i.f3415c = colorStateList;
            c0128i.f3414b = true;
        } else {
            this.f16174d = null;
        }
        a();
    }

    public void t(ColorStateList colorStateList) {
        if (((C0128i) this.e) == null) {
            this.e = new Object();
        }
        C0128i c0128i = (C0128i) this.e;
        c0128i.f3415c = colorStateList;
        c0128i.f3414b = true;
        a();
    }

    public void u(PorterDuff.Mode mode) {
        if (((C0128i) this.e) == null) {
            this.e = new Object();
        }
        C0128i c0128i = (C0128i) this.e;
        c0128i.f3416d = mode;
        c0128i.f3413a = true;
        a();
    }

    public int v(int i6, int i7) {
        int i8;
        int i9;
        ArrayList arrayList = (ArrayList) this.f16174d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C2066a c2066a = (C2066a) arrayList.get(size);
            int i10 = c2066a.f23635a;
            if (i10 == 8) {
                int i11 = c2066a.f23636b;
                int i12 = c2066a.f23638d;
                if (i11 < i12) {
                    i9 = i11;
                    i8 = i12;
                } else {
                    i8 = i11;
                    i9 = i12;
                }
                if (i6 >= i9 && i6 <= i8) {
                    if (i9 == i11) {
                        if (i7 == 1) {
                            c2066a.f23638d = i12 + 1;
                        } else if (i7 == 2) {
                            c2066a.f23638d = i12 - 1;
                        }
                        i6++;
                    } else {
                        if (i7 == 1) {
                            c2066a.f23636b = i11 + 1;
                        } else if (i7 == 2) {
                            c2066a.f23636b = i11 - 1;
                        }
                        i6--;
                    }
                } else if (i6 < i11) {
                    if (i7 == 1) {
                        c2066a.f23636b = i11 + 1;
                        c2066a.f23638d = i12 + 1;
                    } else if (i7 == 2) {
                        c2066a.f23636b = i11 - 1;
                        c2066a.f23638d = i12 - 1;
                    }
                }
            } else {
                int i13 = c2066a.f23636b;
                if (i13 <= i6) {
                    if (i10 == 1) {
                        i6 -= c2066a.f23638d;
                    } else if (i10 == 2) {
                        i6 += c2066a.f23638d;
                    }
                } else if (i7 == 1) {
                    c2066a.f23636b = i13 + 1;
                } else if (i7 == 2) {
                    c2066a.f23636b = i13 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            C2066a c2066a2 = (C2066a) arrayList.get(size2);
            if (c2066a2.f23635a == 8) {
                int i14 = c2066a2.f23638d;
                if (i14 == c2066a2.f23636b || i14 < 0) {
                    arrayList.remove(size2);
                    c2066a2.f23637c = null;
                    ((N.b) this.f16172b).c(c2066a2);
                }
            } else if (c2066a2.f23638d <= 0) {
                arrayList.remove(size2);
                c2066a2.f23637c = null;
                ((N.b) this.f16172b).c(c2066a2);
            }
        }
        return i6;
    }

    public c(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i6, P2.k kVar, Rect rect) {
        com.bumptech.glide.d.h(rect.left);
        com.bumptech.glide.d.h(rect.top);
        com.bumptech.glide.d.h(rect.right);
        com.bumptech.glide.d.h(rect.bottom);
        this.f16172b = rect;
        this.f16173c = colorStateList2;
        this.f16174d = colorStateList;
        this.e = colorStateList3;
        this.f16171a = i6;
        this.f16175f = kVar;
    }

    public c(C1708b c1708b) {
        this.f16172b = new N.b(30);
        this.f16173c = new ArrayList();
        this.f16174d = new ArrayList();
        this.f16171a = 0;
        this.e = c1708b;
        this.f16175f = new C1708b(14, this);
    }
}
