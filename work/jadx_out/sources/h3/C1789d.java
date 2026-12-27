package h3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import r0.AbstractC2055J;
import r0.C2078m;

/* renamed from: h3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1789d extends AbstractC2055J {

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f21636k = new HashMap();

    /* renamed from: l, reason: collision with root package name */
    public final Rect f21637l = new Rect();

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C1791f f21638m;

    public C1789d(C1791f c1791f) {
        this.f21638m = c1791f;
    }

    @Override // r0.AbstractC2055J
    public final void g(Canvas canvas, RecyclerView recyclerView) {
        boolean z5;
        int i6;
        boolean z6;
        int i7;
        int q5;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        C1789d c1789d = this;
        RecyclerView recyclerView2 = recyclerView;
        C1791f c1791f = c1789d.f21638m;
        c1791f.f21647p.getClass();
        if (c1791f.f21642C != 0) {
            ArrayList arrayList = c1791f.f21647p.e;
            int i13 = c1791f.f21655x;
            if (i13 > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            int childCount = recyclerView2.getChildCount();
            int i14 = 0;
            boolean z7 = false;
            int i15 = 0;
            int i16 = 0;
            while (i14 < childCount) {
                View childAt = recyclerView2.getChildAt(i14);
                C1790e c1790e = (C1790e) recyclerView2.R(childAt);
                if (!((C2078m) childAt.getLayoutParams()).f23611a.w() && c1790e != null && (q5 = c1790e.q()) >= 0 && q5 < arrayList.size()) {
                    int i17 = ((C1793h) arrayList.get(c1790e.q())).f21659b;
                    Rect rect = c1791f.f21653v;
                    if (i17 == 2 && !z7) {
                        float height = childAt.getHeight() + childAt.getTop() + c1791f.f21641B;
                        canvas.drawLine(rect.left, height, recyclerView2.getWidth() - rect.right, height, c1791f.f21640A);
                        i6 = i13;
                        z6 = z5;
                        i7 = childCount;
                        z7 = true;
                        i14++;
                        c1789d = this;
                        recyclerView2 = recyclerView;
                        z5 = z6;
                        childCount = i7;
                        i13 = i6;
                    } else if (z5) {
                        int q6 = c1790e.q();
                        if (((C1793h) arrayList.get(q6)).f21659b == 1 && (i14 == 0 || ((C1793h) arrayList.get(q6 - 1)).f21659b == 0)) {
                            int paddingTop = childAt.getPaddingTop() * 2;
                            int q7 = c1790e.q();
                            C1793h c1793h = (C1793h) arrayList.get(q7);
                            k kVar = c1793h.f21660c;
                            String str = c1793h.f21661d;
                            int i18 = c1793h.e;
                            int i19 = i15;
                            int i20 = q7;
                            int i21 = i16;
                            String str2 = str;
                            z6 = z5;
                            while (true) {
                                if (i18 < kVar.f21666a) {
                                    C1793h c1793h2 = (C1793h) arrayList.get(i20);
                                    i7 = childCount;
                                    String str3 = c1793h2.f21661d;
                                    if (c1793h2.f21660c != kVar) {
                                        break;
                                    }
                                    if (i18 > c1793h.e && str3.equals(str2)) {
                                        i11 = paddingTop;
                                        i8 = i18;
                                        i12 = i13;
                                        i9 = i14;
                                    } else {
                                        HashMap hashMap = c1789d.f21636k;
                                        PointF pointF = (PointF) hashMap.get(str3);
                                        i8 = i18;
                                        Paint paint = c1791f.f21657z;
                                        if (pointF == null) {
                                            i9 = i14;
                                            paint.getTextBounds(str3, 0, str3.length(), c1789d.f21637l);
                                            pointF = new PointF(paint.measureText(str3), r9.height());
                                            hashMap.put(str3, pointF);
                                        } else {
                                            i9 = i14;
                                        }
                                        int i22 = (int) (paddingTop + pointF.y);
                                        if (c1791f.f21654w) {
                                            i10 = (recyclerView.getWidth() - rect.left) - i13;
                                        } else {
                                            i10 = rect.left;
                                        }
                                        i11 = paddingTop;
                                        int i23 = i10 + ((int) ((i13 - pointF.x) / 2.0f));
                                        int top = childAt.getTop() + i22;
                                        int i24 = ((C1793h) arrayList.get(i20)).e;
                                        i12 = i13;
                                        int size = arrayList.size() - 1;
                                        int i25 = c1791f.f21642C;
                                        if (str3.equals(((C1793h) arrayList.get(Math.min(size, (i20 + i25) - (i24 % i25)))).f21661d)) {
                                            top = Math.max(i22, top);
                                        }
                                        if (i19 > 0 && top <= i21 + i19) {
                                            top = (i21 - top) + i19 + top;
                                        }
                                        canvas.drawText(str3, i23, top, paint);
                                        i19 = (int) (pointF.y + c1791f.f21656y);
                                        i21 = top;
                                        str2 = str3;
                                    }
                                    i18 = i8 + 1;
                                    i20++;
                                    c1789d = this;
                                    childCount = i7;
                                    i14 = i9;
                                    paddingTop = i11;
                                    i13 = i12;
                                } else {
                                    i7 = childCount;
                                    break;
                                }
                            }
                            i6 = i13;
                            i14 = (kVar.f21666a - c1793h.e) + i14;
                            i15 = i19;
                            i16 = i21;
                            i14++;
                            c1789d = this;
                            recyclerView2 = recyclerView;
                            z5 = z6;
                            childCount = i7;
                            i13 = i6;
                        }
                    }
                }
                i6 = i13;
                z6 = z5;
                i7 = childCount;
                i14 = i14;
                i14++;
                c1789d = this;
                recyclerView2 = recyclerView;
                z5 = z6;
                childCount = i7;
                i13 = i6;
            }
        }
    }

    @Override // r0.AbstractC2055J
    public final void f(Rect rect, View view, RecyclerView recyclerView) {
    }
}
